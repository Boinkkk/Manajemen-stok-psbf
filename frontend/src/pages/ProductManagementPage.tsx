import { useEffect, useState } from 'react'
import type { ReactNode } from 'react'
import {
  createBatch,
  createCategory,
  createProduct,
  createUnit,
  deleteBatch,
  deleteCategory,
  deleteProduct,
  deleteUnit,
  getBatches,
  getCategories,
  getProducts,
  getUnits,
  updateBatch,
  updateCategory,
  updateProduct,
  updateUnit,
  type Batch,
  type BatchPayload,
  type Category,
  type CategoryPayload,
  type Product,
  type ProductPayload,
  type SessionUser,
  type Unit,
  type UnitPayload,
} from '../lib/product'

type ProductManagementPageProps = {
  token: string
  user: SessionUser
  onLogout: () => void
}

const emptyCategory: CategoryPayload = { namaKategori: '', deskripsi: '' }
const emptyUnit: UnitPayload = { namaSatuan: '', singkatan: '' }
const emptyProduct: ProductPayload = {
  kategoriId: 0,
  satuanId: 0,
  kodeProduk: '',
  namaProduk: '',
  hargaSatuan: 0,
  stokTerkini: 0,
  stokMinimum: 0,
  deskripsi: '',
}
const emptyBatch: BatchPayload = {
  produkId: 0,
  nomorBatch: '',
  tanggalProduksi: '',
  tanggalExpired: '',
  keterangan: '',
}

export function ProductManagementPage({
  token,
  user,
  onLogout,
}: ProductManagementPageProps) {
  const [categories, setCategories] = useState<Category[]>([])
  const [units, setUnits] = useState<Unit[]>([])
  const [products, setProducts] = useState<Product[]>([])
  const [batches, setBatches] = useState<Batch[]>([])

  const [categoryForm, setCategoryForm] = useState(emptyCategory)
  const [unitForm, setUnitForm] = useState(emptyUnit)
  const [productForm, setProductForm] = useState(emptyProduct)
  const [batchForm, setBatchForm] = useState(emptyBatch)

  const [editingCategoryId, setEditingCategoryId] = useState<number | null>(null)
  const [editingUnitId, setEditingUnitId] = useState<number | null>(null)
  const [editingProductId, setEditingProductId] = useState<number | null>(null)
  const [editingBatchId, setEditingBatchId] = useState<number | null>(null)

  const [loading, setLoading] = useState(true)
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')

  const canMutate = user.role === 'Administrator' || user.role === 'Staf Gudang'
  const canDelete = user.role === 'Administrator'

  const loadAll = async () => {
    setLoading(true)
    setError('')

    try {
      const [categoryData, unitData, productData, batchData] = await Promise.all([
        getCategories(token),
        getUnits(token),
        getProducts(token),
        getBatches(token),
      ])

      setCategories(categoryData)
      setUnits(unitData)
      setProducts(productData)
      setBatches(batchData)

      setProductForm((current) => ({
        ...current,
        kategoriId: current.kategoriId || categoryData[0]?.id || 0,
        satuanId: current.satuanId || unitData[0]?.id || 0,
      }))

      setBatchForm((current) => ({
        ...current,
        produkId: current.produkId || productData[0]?.id || 0,
      }))
    } catch (err) {
      setError(
        err instanceof Error ? err.message : 'Data manajemen produk gagal dimuat.',
      )
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    void loadAll()
  }, [token])

  const handleError = (err: unknown) => {
    setMessage('')
    setError(err instanceof Error ? err.message : 'Terjadi kesalahan pada sistem.')
  }

  const handleSuccess = (nextMessage: string) => {
    setError('')
    setMessage(nextMessage)
  }

  const handleCategorySubmit = async () => {
    try {
      if (editingCategoryId) {
        await updateCategory(token, editingCategoryId, categoryForm)
        handleSuccess('Kategori berhasil diperbarui.')
      } else {
        await createCategory(token, categoryForm)
        handleSuccess('Kategori berhasil ditambahkan.')
      }

      setCategoryForm(emptyCategory)
      setEditingCategoryId(null)
      await loadAll()
    } catch (err) {
      handleError(err)
    }
  }

  const handleUnitSubmit = async () => {
    try {
      if (editingUnitId) {
        await updateUnit(token, editingUnitId, unitForm)
        handleSuccess('Satuan berhasil diperbarui.')
      } else {
        await createUnit(token, unitForm)
        handleSuccess('Satuan berhasil ditambahkan.')
      }

      setUnitForm(emptyUnit)
      setEditingUnitId(null)
      await loadAll()
    } catch (err) {
      handleError(err)
    }
  }

  const handleProductSubmit = async () => {
    try {
      if (editingProductId) {
        await updateProduct(token, editingProductId, productForm)
        handleSuccess('Produk berhasil diperbarui.')
      } else {
        await createProduct(token, productForm)
        handleSuccess('Produk berhasil ditambahkan.')
      }

      setProductForm({
        ...emptyProduct,
        kategoriId: categories[0]?.id || 0,
        satuanId: units[0]?.id || 0,
      })
      setEditingProductId(null)
      await loadAll()
    } catch (err) {
      handleError(err)
    }
  }

  const handleBatchSubmit = async () => {
    try {
      if (editingBatchId) {
        await updateBatch(token, editingBatchId, batchForm)
        handleSuccess('Batch berhasil diperbarui.')
      } else {
        await createBatch(token, batchForm)
        handleSuccess('Batch berhasil ditambahkan.')
      }

      setBatchForm({
        ...emptyBatch,
        produkId: products[0]?.id || 0,
      })
      setEditingBatchId(null)
      await loadAll()
    } catch (err) {
      handleError(err)
    }
  }

  return (
    <main className="min-h-screen px-4 py-6 sm:px-6 lg:px-8">
      <div className="mx-auto max-w-7xl space-y-6">
        <section className="rounded-[2rem] border border-white/60 bg-white/78 p-6 shadow-[0_30px_80px_rgba(23,33,43,0.12)] backdrop-blur">
          <div className="flex flex-col gap-4 lg:flex-row lg:items-center lg:justify-between">
            <div>
              <p className="text-sm font-semibold uppercase tracking-[0.22em] text-gold-500">
                Manajemen Data Produk
              </p>
              <h1 className="mt-3 font-serif text-4xl text-ink-950">
                Kelola kategori, satuan, produk, dan batch.
              </h1>
              <p className="mt-3 max-w-3xl text-sm leading-7 text-ink-700 sm:text-base">
                Halaman ini mengikuti skema database untuk `kategori`, `satuan`,
                `produk`, dan `batch`, sekaligus memakai JWT dari sesi login aktif.
              </p>
            </div>

            <div className="flex flex-wrap items-center gap-3">
              <div className="rounded-2xl border border-ink-900/10 bg-sand-50 px-4 py-3 text-sm text-ink-700">
                Login sebagai <strong>{user.namaLengkap}</strong> ({user.role})
              </div>
              <button
                type="button"
                onClick={onLogout}
                className="rounded-2xl bg-ink-950 px-4 py-3 text-sm font-semibold text-white transition hover:bg-ink-900"
              >
                Logout
              </button>
            </div>
          </div>

          {message ? (
            <div className="mt-5 rounded-2xl border border-emerald-500/20 bg-emerald-500/10 px-4 py-3 text-sm text-emerald-700">
              {message}
            </div>
          ) : null}

          {error ? (
            <div className="mt-5 rounded-2xl border border-rose-400/20 bg-rose-400/10 px-4 py-3 text-sm text-rose-700">
              {error}
            </div>
          ) : null}
        </section>

        <section className="grid gap-6 xl:grid-cols-2">
          <ManagementCard
            title="Kategori"
            subtitle="Kelola data kategori produk."
            disabled={!canMutate}
          >
            <div className="grid gap-3">
              <TextField
                label="Nama Kategori"
                value={categoryForm.namaKategori}
                onChange={(value) =>
                  setCategoryForm((current) => ({ ...current, namaKategori: value }))
                }
              />
              <TextAreaField
                label="Deskripsi"
                value={categoryForm.deskripsi}
                onChange={(value) =>
                  setCategoryForm((current) => ({ ...current, deskripsi: value }))
                }
              />
              <ActionRow
                canMutate={canMutate}
                submitLabel={editingCategoryId ? 'Update kategori' : 'Tambah kategori'}
                onSubmit={() => void handleCategorySubmit()}
                onCancel={() => {
                  setCategoryForm(emptyCategory)
                  setEditingCategoryId(null)
                }}
              />
            </div>

            <Table
              headers={['Nama', 'Deskripsi', 'Aksi']}
              loading={loading}
              rows={categories.map((category) => ({
                key: category.id,
                columns: [
                  category.namaKategori,
                  category.deskripsi || '-',
                  <ActionButtons
                    key={`category-${category.id}`}
                    canEdit={canMutate}
                    canDelete={canDelete}
                    onEdit={() => {
                      setCategoryForm({
                        namaKategori: category.namaKategori,
                        deskripsi: category.deskripsi || '',
                      })
                      setEditingCategoryId(category.id)
                    }}
                    onDelete={async () => {
                      try {
                        await deleteCategory(token, category.id)
                        handleSuccess('Kategori berhasil dihapus.')
                        await loadAll()
                      } catch (err) {
                        handleError(err)
                      }
                    }}
                  />,
                ],
              }))}
              emptyMessage="Belum ada kategori."
            />
          </ManagementCard>

          <ManagementCard
            title="Satuan"
            subtitle="Kelola satuan dan singkatan unit produk."
            disabled={!canMutate}
          >
            <div className="grid gap-3 sm:grid-cols-2">
              <TextField
                label="Nama Satuan"
                value={unitForm.namaSatuan}
                onChange={(value) =>
                  setUnitForm((current) => ({ ...current, namaSatuan: value }))
                }
              />
              <TextField
                label="Singkatan"
                value={unitForm.singkatan}
                onChange={(value) =>
                  setUnitForm((current) => ({ ...current, singkatan: value }))
                }
              />
            </div>

            <ActionRow
              canMutate={canMutate}
              submitLabel={editingUnitId ? 'Update satuan' : 'Tambah satuan'}
              onSubmit={() => void handleUnitSubmit()}
              onCancel={() => {
                setUnitForm(emptyUnit)
                setEditingUnitId(null)
              }}
            />

            <Table
              headers={['Nama', 'Singkatan', 'Aksi']}
              loading={loading}
              rows={units.map((unit) => ({
                key: unit.id,
                columns: [
                  unit.namaSatuan,
                  unit.singkatan,
                  <ActionButtons
                    key={`unit-${unit.id}`}
                    canEdit={canMutate}
                    canDelete={canDelete}
                    onEdit={() => {
                      setUnitForm({
                        namaSatuan: unit.namaSatuan,
                        singkatan: unit.singkatan,
                      })
                      setEditingUnitId(unit.id)
                    }}
                    onDelete={async () => {
                      try {
                        await deleteUnit(token, unit.id)
                        handleSuccess('Satuan berhasil dihapus.')
                        await loadAll()
                      } catch (err) {
                        handleError(err)
                      }
                    }}
                  />,
                ],
              }))}
              emptyMessage="Belum ada satuan."
            />
          </ManagementCard>
        </section>

        <section className="grid gap-6 xl:grid-cols-[1.2fr_0.8fr]">
          <ManagementCard
            title="Produk"
            subtitle="Simpan nama, kategori, satuan, harga, dan stok."
            disabled={!canMutate}
          >
            <div className="grid gap-3 md:grid-cols-2">
              <TextField
                label="Kode Produk"
                value={productForm.kodeProduk}
                onChange={(value) =>
                  setProductForm((current) => ({ ...current, kodeProduk: value }))
                }
              />
              <TextField
                label="Nama Produk"
                value={productForm.namaProduk}
                onChange={(value) =>
                  setProductForm((current) => ({ ...current, namaProduk: value }))
                }
              />
              <SelectField
                label="Kategori"
                value={String(productForm.kategoriId)}
                onChange={(value) =>
                  setProductForm((current) => ({
                    ...current,
                    kategoriId: Number(value),
                  }))
                }
                options={categories.map((category) => ({
                  value: String(category.id),
                  label: category.namaKategori,
                }))}
              />
              <SelectField
                label="Satuan"
                value={String(productForm.satuanId)}
                onChange={(value) =>
                  setProductForm((current) => ({
                    ...current,
                    satuanId: Number(value),
                  }))
                }
                options={units.map((unit) => ({
                  value: String(unit.id),
                  label: `${unit.namaSatuan} (${unit.singkatan})`,
                }))}
              />
              <NumberField
                label="Harga Satuan"
                step="0.01"
                value={productForm.hargaSatuan}
                onChange={(value) =>
                  setProductForm((current) => ({
                    ...current,
                    hargaSatuan: Number(value),
                  }))
                }
              />
              <NumberField
                label="Stok Terkini"
                value={productForm.stokTerkini}
                onChange={(value) =>
                  setProductForm((current) => ({
                    ...current,
                    stokTerkini: Number(value),
                  }))
                }
              />
              <NumberField
                label="Stok Minimum"
                value={productForm.stokMinimum}
                onChange={(value) =>
                  setProductForm((current) => ({
                    ...current,
                    stokMinimum: Number(value),
                  }))
                }
              />
              <div className="md:col-span-2">
                <TextAreaField
                  label="Deskripsi"
                  value={productForm.deskripsi}
                  onChange={(value) =>
                    setProductForm((current) => ({ ...current, deskripsi: value }))
                  }
                />
              </div>
            </div>

            <ActionRow
              canMutate={canMutate}
              submitLabel={editingProductId ? 'Update produk' : 'Tambah produk'}
              onSubmit={() => void handleProductSubmit()}
              onCancel={() => {
                setProductForm({
                  ...emptyProduct,
                  kategoriId: categories[0]?.id || 0,
                  satuanId: units[0]?.id || 0,
                })
                setEditingProductId(null)
              }}
            />

            <Table
              headers={['Kode', 'Nama', 'Kategori', 'Satuan', 'Harga', 'Stok', 'Aksi']}
              loading={loading}
              rows={products.map((product) => ({
                key: product.id,
                columns: [
                  product.kodeProduk,
                  product.namaProduk,
                  product.namaKategori,
                  product.singkatanSatuan,
                  formatCurrency(product.hargaSatuan),
                  `${product.stokTerkini} / min ${product.stokMinimum}`,
                  <ActionButtons
                    key={`product-${product.id}`}
                    canEdit={canMutate}
                    canDelete={canDelete}
                    onEdit={() => {
                      setProductForm({
                        kategoriId: product.kategoriId,
                        satuanId: product.satuanId,
                        kodeProduk: product.kodeProduk,
                        namaProduk: product.namaProduk,
                        hargaSatuan: Number(product.hargaSatuan),
                        stokTerkini: product.stokTerkini,
                        stokMinimum: product.stokMinimum,
                        deskripsi: product.deskripsi || '',
                      })
                      setEditingProductId(product.id)
                    }}
                    onDelete={async () => {
                      try {
                        await deleteProduct(token, product.id)
                        handleSuccess('Produk berhasil dihapus.')
                        await loadAll()
                      } catch (err) {
                        handleError(err)
                      }
                    }}
                  />,
                ],
              }))}
              emptyMessage="Belum ada produk."
            />
          </ManagementCard>

          <ManagementCard
            title="Batch"
            subtitle="Catat nomor batch dan tanggal kedaluwarsa."
            disabled={!canMutate}
          >
            <div className="grid gap-3">
              <SelectField
                label="Produk"
                value={String(batchForm.produkId)}
                onChange={(value) =>
                  setBatchForm((current) => ({
                    ...current,
                    produkId: Number(value),
                  }))
                }
                options={products.map((product) => ({
                  value: String(product.id),
                  label: `${product.kodeProduk} - ${product.namaProduk}`,
                }))}
              />
              <TextField
                label="Nomor Batch"
                value={batchForm.nomorBatch}
                onChange={(value) =>
                  setBatchForm((current) => ({ ...current, nomorBatch: value }))
                }
              />
              <DateField
                label="Tanggal Produksi"
                value={batchForm.tanggalProduksi}
                onChange={(value) =>
                  setBatchForm((current) => ({
                    ...current,
                    tanggalProduksi: value,
                  }))
                }
              />
              <DateField
                label="Tanggal Expired"
                value={batchForm.tanggalExpired}
                onChange={(value) =>
                  setBatchForm((current) => ({
                    ...current,
                    tanggalExpired: value,
                  }))
                }
              />
              <TextAreaField
                label="Keterangan"
                value={batchForm.keterangan}
                onChange={(value) =>
                  setBatchForm((current) => ({ ...current, keterangan: value }))
                }
              />
            </div>

            <ActionRow
              canMutate={canMutate}
              submitLabel={editingBatchId ? 'Update batch' : 'Tambah batch'}
              onSubmit={() => void handleBatchSubmit()}
              onCancel={() => {
                setBatchForm({
                  ...emptyBatch,
                  produkId: products[0]?.id || 0,
                })
                setEditingBatchId(null)
              }}
            />

            <Table
              headers={['Produk', 'Batch', 'Expired', 'Aksi']}
              loading={loading}
              rows={batches.map((batch) => ({
                key: batch.id,
                columns: [
                  batch.namaProduk,
                  batch.nomorBatch,
                  batch.tanggalExpired,
                  <ActionButtons
                    key={`batch-${batch.id}`}
                    canEdit={canMutate}
                    canDelete={canDelete}
                    onEdit={() => {
                      setBatchForm({
                        produkId: batch.produkId,
                        nomorBatch: batch.nomorBatch,
                        tanggalProduksi: batch.tanggalProduksi || '',
                        tanggalExpired: batch.tanggalExpired,
                        keterangan: batch.keterangan || '',
                      })
                      setEditingBatchId(batch.id)
                    }}
                    onDelete={async () => {
                      try {
                        await deleteBatch(token, batch.id)
                        handleSuccess('Batch berhasil dihapus.')
                        await loadAll()
                      } catch (err) {
                        handleError(err)
                      }
                    }}
                  />,
                ],
              }))}
              emptyMessage="Belum ada batch."
            />
          </ManagementCard>
        </section>
      </div>
    </main>
  )
}

function ManagementCard({
  title,
  subtitle,
  disabled,
  children,
}: {
  title: string
  subtitle: string
  disabled: boolean
  children: ReactNode
}) {
  return (
    <section className="rounded-[2rem] border border-white/60 bg-white/78 p-6 shadow-[0_24px_64px_rgba(23,33,43,0.1)] backdrop-blur">
      <div className="mb-5 flex items-start justify-between gap-4">
        <div>
          <h2 className="text-2xl font-semibold text-ink-950">{title}</h2>
          <p className="mt-1 text-sm text-ink-700">{subtitle}</p>
        </div>
        {!disabled ? (
          <span className="rounded-full bg-emerald-500/10 px-3 py-1 text-xs font-semibold uppercase tracking-[0.22em] text-emerald-500">
            Editable
          </span>
        ) : (
          <span className="rounded-full bg-sand-100 px-3 py-1 text-xs font-semibold uppercase tracking-[0.22em] text-ink-700">
            Read Only
          </span>
        )}
      </div>
      <div className="space-y-5">{children}</div>
    </section>
  )
}

function ActionRow({
  canMutate,
  submitLabel,
  onSubmit,
  onCancel,
}: {
  canMutate: boolean
  submitLabel: string
  onSubmit: () => void
  onCancel: () => void
}) {
  return (
    <div className="flex flex-wrap gap-3">
      <button
        type="button"
        disabled={!canMutate}
        onClick={onSubmit}
        className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 transition hover:bg-gold-400 disabled:cursor-not-allowed disabled:opacity-50"
      >
        {submitLabel}
      </button>
      <button
        type="button"
        disabled={!canMutate}
        onClick={onCancel}
        className="rounded-2xl border border-ink-900/10 px-4 py-3 text-sm font-semibold text-ink-700 transition hover:bg-sand-50 disabled:cursor-not-allowed disabled:opacity-50"
      >
        Reset
      </button>
    </div>
  )
}

function ActionButtons({
  canEdit,
  canDelete,
  onEdit,
  onDelete,
}: {
  canEdit: boolean
  canDelete: boolean
  onEdit: () => void
  onDelete: () => void
}) {
  return (
    <div className="flex gap-2">
      <button
        type="button"
        disabled={!canEdit}
        onClick={onEdit}
        className="rounded-xl border border-ink-900/10 px-3 py-2 text-xs font-semibold text-ink-700 disabled:cursor-not-allowed disabled:opacity-50"
      >
        Edit
      </button>
      <button
        type="button"
        disabled={!canDelete}
        onClick={onDelete}
        className="rounded-xl bg-rose-500/12 px-3 py-2 text-xs font-semibold text-rose-700 disabled:cursor-not-allowed disabled:opacity-50"
      >
        Hapus
      </button>
    </div>
  )
}

function Table({
  headers,
  rows,
  emptyMessage,
  loading,
}: {
  headers: string[]
  rows: Array<{ key: number; columns: ReactNode[] }>
  emptyMessage: string
  loading: boolean
}) {
  return (
    <div className="overflow-hidden rounded-2xl border border-ink-900/10">
      <div className="overflow-x-auto">
        <table className="min-w-full border-collapse text-sm">
          <thead className="bg-sand-50 text-left text-ink-700">
            <tr>
              {headers.map((header) => (
                <th key={header} className="px-4 py-3 font-semibold">
                  {header}
                </th>
              ))}
            </tr>
          </thead>
          <tbody className="bg-white">
            {loading ? (
              <tr>
                <td colSpan={headers.length} className="px-4 py-6 text-center text-ink-700">
                  Memuat data...
                </td>
              </tr>
            ) : rows.length === 0 ? (
              <tr>
                <td colSpan={headers.length} className="px-4 py-6 text-center text-ink-700">
                  {emptyMessage}
                </td>
              </tr>
            ) : (
              rows.map((row) => (
                <tr key={row.key} className="border-t border-ink-900/10 align-top">
                  {row.columns.map((column, index) => (
                    <td key={`${row.key}-${index}`} className="px-4 py-3 text-ink-900">
                      {column}
                    </td>
                  ))}
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </div>
  )
}

function TextField({
  label,
  value,
  onChange,
}: {
  label: string
  value: string
  onChange: (value: string) => void
}) {
  return (
    <label className="block">
      <span className="mb-2 block text-sm font-medium text-ink-700">{label}</span>
      <input
        type="text"
        value={value}
        onChange={(event) => onChange(event.target.value)}
        className="w-full rounded-2xl border border-ink-900/10 bg-white px-4 py-3 text-sm outline-none transition focus:border-gold-500"
      />
    </label>
  )
}

function TextAreaField({
  label,
  value,
  onChange,
}: {
  label: string
  value: string
  onChange: (value: string) => void
}) {
  return (
    <label className="block">
      <span className="mb-2 block text-sm font-medium text-ink-700">{label}</span>
      <textarea
        value={value}
        onChange={(event) => onChange(event.target.value)}
        rows={3}
        className="w-full rounded-2xl border border-ink-900/10 bg-white px-4 py-3 text-sm outline-none transition focus:border-gold-500"
      />
    </label>
  )
}

function SelectField({
  label,
  value,
  options,
  onChange,
}: {
  label: string
  value: string
  options: Array<{ value: string; label: string }>
  onChange: (value: string) => void
}) {
  return (
    <label className="block">
      <span className="mb-2 block text-sm font-medium text-ink-700">{label}</span>
      <select
        value={value}
        onChange={(event) => onChange(event.target.value)}
        className="w-full rounded-2xl border border-ink-900/10 bg-white px-4 py-3 text-sm outline-none transition focus:border-gold-500"
      >
        {options.map((option) => (
          <option key={option.value} value={option.value}>
            {option.label}
          </option>
        ))}
      </select>
    </label>
  )
}

function NumberField({
  label,
  value,
  onChange,
  step = '1',
}: {
  label: string
  value: number
  onChange: (value: string) => void
  step?: string
}) {
  return (
    <label className="block">
      <span className="mb-2 block text-sm font-medium text-ink-700">{label}</span>
      <input
        type="number"
        step={step}
        min="0"
        value={value}
        onChange={(event) => onChange(event.target.value)}
        className="w-full rounded-2xl border border-ink-900/10 bg-white px-4 py-3 text-sm outline-none transition focus:border-gold-500"
      />
    </label>
  )
}

function DateField({
  label,
  value,
  onChange,
}: {
  label: string
  value: string
  onChange: (value: string) => void
}) {
  return (
    <label className="block">
      <span className="mb-2 block text-sm font-medium text-ink-700">{label}</span>
      <input
        type="date"
        value={value}
        onChange={(event) => onChange(event.target.value)}
        className="w-full rounded-2xl border border-ink-900/10 bg-white px-4 py-3 text-sm outline-none transition focus:border-gold-500"
      />
    </label>
  )
}

function formatCurrency(value: string) {
  const amount = Number(value)

  if (Number.isNaN(amount)) {
    return value
  }

  return new Intl.NumberFormat('id-ID', {
    style: 'currency',
    currency: 'IDR',
    maximumFractionDigits: 2,
  }).format(amount)
}
