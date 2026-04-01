import { useEffect, useState } from 'react'
import {
  createBatch,
  createCategory,
  createDistributor,
  createDistributionOrder,
  createIncomingStock,
  createOutgoingStock,
  createOutgoingStockFromOrder,
  createProduct,
  createSupplier,
  createUnit,
  downloadDistributionReport,
  downloadStockReport,
  generateNotifications,
  getAuditTrails,
  getBatches,
  getCategories,
  getDashboardSummary,
  getDistributionOrders,
  getDistributionReport,
  getDistributorDistributionHistory,
  getDistributors,
  getExpiringBatches,
  getIncomingStocks,
  getMyNotifications,
  getOutgoingStocks,
  getProducts,
  getStockReport,
  getStockStatuses,
  getSupplierIncomingStockHistory,
  getSuppliers,
  getUnits,
  markNotificationRead,
  processDistributionOrder,
  searchData,
  type AuditTrailItem,
  type Batch,
  type BatchPayload,
  type Category,
  type CategoryPayload,
  type DashboardSummary,
  type Distributor,
  type DistributionOrder,
  type DistributorPayload,
  type ExpiringBatch,
  type IncomingStock,
  type NotificationItem,
  type OutgoingStock,
  type Product,
  type ProductPayload,
  type SearchResult,
  type SessionUser,
  type StockStatus,
  type Supplier,
  type SupplierPayload,
  type SupplierTransaction,
  type Unit,
  type UnitPayload,
} from '../lib/product'

type ProductManagementPageProps = {
  token: string
  user: SessionUser
  onLogout: () => void
}

type Section =
  | 'suppliers'
  | 'distributors'
  | 'master-data'
  | 'products'
  | 'incoming-stock'
  | 'distribution-orders'
  | 'outgoing-stock'
  | 'monitoring'
  | 'reports-dashboard'
  | 'audit-history'
  | 'search-filter'

const sections: Array<{ key: Section; label: string }> = [
  { key: 'suppliers', label: 'Supplier / Produsen' },
  { key: 'distributors', label: 'Distributor / Agen' },
  { key: 'master-data', label: 'Kategori & Satuan' },
  { key: 'products', label: 'Produk & Batch' },
  { key: 'incoming-stock', label: 'Manajemen Stok Masuk' },
  { key: 'distribution-orders', label: 'Manajemen Order Distribusi' },
  { key: 'outgoing-stock', label: 'Manajemen Stok Keluar' },
  { key: 'monitoring', label: 'Monitoring & Notifikasi' },
  { key: 'reports-dashboard', label: 'Laporan & Dashboard' },
  { key: 'audit-history', label: 'Audit & Riwayat Aktivitas' },
  { key: 'search-filter', label: 'Pencarian & Filter Data' },
]

const emptySupplierPayload: SupplierPayload = {
  kodeSupplier: '',
  namaSupplier: '',
  alamat: '',
  telepon: '',
  email: '',
  kontakPerson: '',
}

const emptyDistributorPayload: DistributorPayload = {
  kodeDistributor: '',
  namaDistributor: '',
  alamat: '',
  telepon: '',
  email: '',
  kontakPerson: '',
}

const emptyCategoryPayload: CategoryPayload = {
  namaKategori: '',
  deskripsi: '',
}

const emptyUnitPayload: UnitPayload = {
  namaSatuan: '',
  singkatan: '',
}

const emptyProductPayload: ProductPayload = {
  kategoriId: 0,
  satuanId: 0,
  kodeProduk: '',
  namaProduk: '',
  hargaSatuan: 0,
  stokTerkini: 0,
  stokMinimum: 0,
  deskripsi: '',
}

const emptyBatchPayload: BatchPayload = {
  produkId: 0,
  nomorBatch: '',
  tanggalProduksi: '',
  tanggalExpired: '',
  keterangan: '',
}

function today() {
  return new Date().toISOString().slice(0, 10)
}

function downloadBlob(blob: Blob, filename: string) {
  const url = URL.createObjectURL(blob)
  const a = document.createElement('a')
  a.href = url
  a.download = filename
  document.body.appendChild(a)
  a.click()
  document.body.removeChild(a)
  URL.revokeObjectURL(url)
}

export function ProductManagementPage({ token, user, onLogout }: ProductManagementPageProps) {
  const [section, setSection] = useState<Section>('suppliers')
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [message, setMessage] = useState('')

  const [categories, setCategories] = useState<Category[]>([])
  const [units, setUnits] = useState<Unit[]>([])
  const [products, setProducts] = useState<Product[]>([])
  const [batches, setBatches] = useState<Batch[]>([])
  const [suppliers, setSuppliers] = useState<Supplier[]>([])
  const [distributors, setDistributors] = useState<Distributor[]>([])

  const [supplierForm, setSupplierForm] = useState<SupplierPayload>(emptySupplierPayload)
  const [distributorForm, setDistributorForm] = useState<DistributorPayload>(
    emptyDistributorPayload,
  )
  const [categoryForm, setCategoryForm] = useState<CategoryPayload>(emptyCategoryPayload)
  const [unitForm, setUnitForm] = useState<UnitPayload>(emptyUnitPayload)
  const [productForm, setProductForm] = useState<ProductPayload>(emptyProductPayload)
  const [batchForm, setBatchForm] = useState<BatchPayload>(emptyBatchPayload)

  const [supplierId, setSupplierId] = useState<number | null>(null)
  const [supplierHistory, setSupplierHistory] = useState<SupplierTransaction[]>([])
  const [distributorId, setDistributorId] = useState<number | null>(null)
  const [distributorHistory, setDistributorHistory] = useState<
    Array<{ nomorTransaksi: string; tanggalKeluar: string; namaPengguna: string }>
  >([])

  const [incomingStocks, setIncomingStocks] = useState<IncomingStock[]>([])
  const [orders, setOrders] = useState<DistributionOrder[]>([])
  const [outgoingStocks, setOutgoingStocks] = useState<OutgoingStock[]>([])

  const [stockStatus, setStockStatus] = useState<StockStatus[]>([])
  const [expiring, setExpiring] = useState<ExpiringBatch[]>([])
  const [notifications, setNotifications] = useState<NotificationItem[]>([])
  const [dashboard, setDashboard] = useState<DashboardSummary | null>(null)
  const [auditTrails, setAuditTrails] = useState<AuditTrailItem[]>([])
  const [searchResult, setSearchResult] = useState<SearchResult | null>(null)

  const [incomingForm, setIncomingForm] = useState({
    supplierId: 0,
    nomorTransaksi: '',
    tanggalMasuk: today(),
    catatan: '',
    details: [] as Array<{ produkId: number; batchId: number; jumlah: number; hargaBeli: number }>,
  })
  const [incomingDetail, setIncomingDetail] = useState({
    produkId: 0,
    batchId: 0,
    jumlah: 1,
    hargaBeli: 0,
  })

  const [orderForm, setOrderForm] = useState({
    distributorId: 0,
    nomorOrder: '',
    tanggalOrder: today(),
    catatan: '',
    details: [] as Array<{ produkId: number; jumlahDiminta: number; hargaSatuan: number; catatan?: string }>,
  })
  const [orderDetail, setOrderDetail] = useState({
    produkId: 0,
    jumlahDiminta: 1,
    hargaSatuan: 0,
    catatan: '',
  })

  const [outgoingForm, setOutgoingForm] = useState({
    distributorId: 0,
    idOrder: null as number | null,
    nomorTransaksi: '',
    tanggalKeluar: today(),
    catatan: '',
    details: [] as Array<{ produkId: number; batchId: number; jumlah: number; hargaJual: number }>,
  })
  const [outgoingDetail, setOutgoingDetail] = useState({
    produkId: 0,
    batchId: 0,
    jumlah: 1,
    hargaJual: 0,
  })

  const [auditFilter, setAuditFilter] = useState({ modul: '', dateFrom: '', dateTo: '' })
  const [searchFilter, setSearchFilter] = useState({
    q: '',
    dateFrom: '',
    dateTo: '',
    kategoriId: '',
    supplierId: '',
    distributorId: '',
  })
  const [reportFilter, setReportFilter] = useState({
    kategoriId: '',
    lowOnly: false,
    dateFrom: '',
    dateTo: '',
    distributorId: '',
  })
  const [stockReportRows, setStockReportRows] = useState<StockStatus[]>([])
  const [distributionReportRows, setDistributionReportRows] = useState<OutgoingStock[]>([])

  const canMutate = user.role === 'Administrator' || user.role === 'Staf Gudang'
  const canViewReports = user.role === 'Administrator' || user.role === 'Manajer'
  const canViewAudit = user.role === 'Administrator' || user.role === 'Manajer'

  const showError = (reason: unknown) => {
    setMessage('')
    setError(reason instanceof Error ? reason.message : 'Terjadi kesalahan.')
  }

  const showSuccess = (text: string) => {
    setError('')
    setMessage(text)
  }

  const loadData = async () => {
    setLoading(true)
    try {
      const [
        cat,
        uni,
        prod,
        bat,
        sup,
        dist,
        incoming,
        orderRows,
        outgoing,
        stockRows,
        expRows,
        notifRows,
      ] = await Promise.all([
        getCategories(token),
        getUnits(token),
        getProducts(token),
        getBatches(token),
        getSuppliers(token),
        getDistributors(token),
        getIncomingStocks(token),
        getDistributionOrders(token),
        getOutgoingStocks(token),
        getStockStatuses(token),
        getExpiringBatches(token),
        getMyNotifications(token),
      ])

      setCategories(cat)
      setUnits(uni)
      setProducts(prod)
      setBatches(bat)
      setSuppliers(sup)
      setDistributors(dist)
      setIncomingStocks(incoming)
      setOrders(orderRows)
      setOutgoingStocks(outgoing)
      setStockStatus(stockRows)
      setExpiring(expRows)
      setNotifications(notifRows)

      setSupplierId((current) => current ?? sup[0]?.id ?? null)
      setDistributorId((current) => current ?? dist[0]?.id ?? null)
      setIncomingForm((current) => ({ ...current, supplierId: current.supplierId || sup[0]?.id || 0 }))
      setIncomingDetail((current) => ({
        ...current,
        produkId: current.produkId || prod[0]?.id || 0,
        batchId: current.batchId || bat[0]?.id || 0,
      }))
      setOrderForm((current) => ({ ...current, distributorId: current.distributorId || dist[0]?.id || 0 }))
      setOrderDetail((current) => ({ ...current, produkId: current.produkId || prod[0]?.id || 0 }))
      setOutgoingForm((current) => ({ ...current, distributorId: current.distributorId || dist[0]?.id || 0 }))
      setOutgoingDetail((current) => ({
        ...current,
        produkId: current.produkId || prod[0]?.id || 0,
        batchId: current.batchId || bat[0]?.id || 0,
      }))
      setProductForm((current) => ({
        ...current,
        kategoriId: current.kategoriId || cat[0]?.id || 0,
        satuanId: current.satuanId || uni[0]?.id || 0,
      }))
      setBatchForm((current) => ({
        ...current,
        produkId: current.produkId || prod[0]?.id || 0,
      }))

      if (canViewReports) {
        const [dashboardRows, stockReport, distributionReport] = await Promise.all([
          getDashboardSummary(token),
          getStockReport(token),
          getDistributionReport(token),
        ])
        setDashboard(dashboardRows)
        setStockReportRows(stockReport)
        setDistributionReportRows(distributionReport)
      }
      if (canViewAudit) {
        setAuditTrails(await getAuditTrails(token))
      }
    } catch (reason) {
      showError(reason)
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    void loadData()
  }, [token])

  useEffect(() => {
    if (!supplierId) return
    void getSupplierIncomingStockHistory(token, supplierId)
      .then(setSupplierHistory)
      .catch(showError)
  }, [supplierId, token])

  useEffect(() => {
    if (!distributorId) return
    void getDistributorDistributionHistory(token, distributorId)
      .then(setDistributorHistory)
      .catch(showError)
  }, [distributorId, token])

  const submitSupplier = async () => {
    try {
      await createSupplier(token, supplierForm)
      showSuccess('Supplier berhasil ditambahkan.')
      setSupplierForm(emptySupplierPayload)
      await loadData()
    } catch (reason) {
      showError(reason)
    }
  }

  const submitDistributor = async () => {
    try {
      await createDistributor(token, distributorForm)
      showSuccess('Distributor berhasil ditambahkan.')
      setDistributorForm(emptyDistributorPayload)
      await loadData()
    } catch (reason) {
      showError(reason)
    }
  }

  const submitCategory = async () => {
    try {
      await createCategory(token, categoryForm)
      showSuccess('Kategori berhasil ditambahkan.')
      setCategoryForm(emptyCategoryPayload)
      await loadData()
    } catch (reason) {
      showError(reason)
    }
  }

  const submitUnit = async () => {
    try {
      await createUnit(token, unitForm)
      showSuccess('Satuan berhasil ditambahkan.')
      setUnitForm(emptyUnitPayload)
      await loadData()
    } catch (reason) {
      showError(reason)
    }
  }

  const submitProduct = async () => {
    try {
      await createProduct(token, productForm)
      showSuccess('Produk berhasil ditambahkan.')
      setProductForm((current) => ({
        ...emptyProductPayload,
        kategoriId: current.kategoriId || categories[0]?.id || 0,
        satuanId: current.satuanId || units[0]?.id || 0,
      }))
      await loadData()
    } catch (reason) {
      showError(reason)
    }
  }

  const submitBatch = async () => {
    try {
      await createBatch(token, batchForm)
      showSuccess('Batch berhasil ditambahkan.')
      setBatchForm((current) => ({
        ...emptyBatchPayload,
        produkId: current.produkId || products[0]?.id || 0,
      }))
      await loadData()
    } catch (reason) {
      showError(reason)
    }
  }

  return (
    <main className="min-h-screen px-4 py-6 sm:px-6 lg:px-8">
      <div className="mx-auto grid max-w-7xl gap-6 lg:grid-cols-[280px_minmax(0,1fr)]">
        <aside className="rounded-[2rem] border border-white/60 bg-ink-950 p-5 text-white shadow-[0_24px_64px_rgba(23,33,43,0.18)]">
          <h2 className="font-serif text-3xl">Modul Persediaan</h2>
          <nav className="mt-6 space-y-2">
            {sections.map((item) => (
              <button
                key={item.key}
                type="button"
                onClick={() => setSection(item.key)}
                className={`w-full rounded-2xl px-4 py-3 text-left text-sm font-semibold transition ${
                  section === item.key ? 'bg-gold-500 text-ink-950' : 'bg-white/5 text-white/78'
                }`}
              >
                {item.label}
              </button>
            ))}
          </nav>
          <div className="mt-8 rounded-2xl border border-white/10 bg-white/5 p-4 text-sm">
            <strong>{user.namaLengkap}</strong>
            <div>{user.role}</div>
          </div>
          <button
            type="button"
            onClick={onLogout}
            className="mt-4 w-full rounded-2xl border border-white/12 px-4 py-3 text-sm font-semibold"
          >
            Logout
          </button>
        </aside>

        <div className="space-y-6">
          <Card title={`Fitur Aktif: ${sections.find((item) => item.key === section)?.label ?? '-'}`}>
            <p className="text-sm text-ink-700">Semua fitur baru dapat diakses dari sidebar.</p>
            {message ? <Alert tone="success" text={message} /> : null}
            {error ? <Alert tone="error" text={error} /> : null}
          </Card>

          {section === 'suppliers' ? (
            <section className="grid gap-6 xl:grid-cols-2">
              <Card title="Tambah Supplier / Produsen">
                <div className="grid gap-3 md:grid-cols-2">
                  <Input
                    label="Kode Supplier"
                    value={supplierForm.kodeSupplier}
                    onChange={(value) =>
                      setSupplierForm((current) => ({ ...current, kodeSupplier: value }))
                    }
                  />
                  <Input
                    label="Nama Supplier"
                    value={supplierForm.namaSupplier}
                    onChange={(value) =>
                      setSupplierForm((current) => ({ ...current, namaSupplier: value }))
                    }
                  />
                  <Input
                    label="Telepon"
                    value={supplierForm.telepon}
                    onChange={(value) =>
                      setSupplierForm((current) => ({ ...current, telepon: value }))
                    }
                  />
                  <Input
                    label="Email"
                    value={supplierForm.email}
                    onChange={(value) =>
                      setSupplierForm((current) => ({ ...current, email: value }))
                    }
                  />
                  <Input
                    label="Kontak Person"
                    value={supplierForm.kontakPerson}
                    onChange={(value) =>
                      setSupplierForm((current) => ({ ...current, kontakPerson: value }))
                    }
                  />
                  <Input
                    label="Alamat"
                    value={supplierForm.alamat}
                    onChange={(value) =>
                      setSupplierForm((current) => ({ ...current, alamat: value }))
                    }
                  />
                </div>
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={() => void submitSupplier()}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Tambah Supplier
                </button>
              </Card>
              <Card title="Data Supplier">
                <Table
                  headers={['Kode', 'Nama', 'Telepon']}
                  loading={loading}
                  rows={suppliers.map((item) => [item.kodeSupplier, item.namaSupplier, item.telepon || '-'])}
                  emptyMessage="Belum ada data."
                />
              </Card>
              <Card title="Riwayat Stok Masuk Supplier">
                <Select
                  label="Supplier"
                  value={String(supplierId ?? '')}
                  onChange={(value) => setSupplierId(value ? Number(value) : null)}
                  options={suppliers.map((item) => ({
                    value: String(item.id),
                    label: `${item.kodeSupplier} - ${item.namaSupplier}`,
                  }))}
                />
                <Table
                  headers={['Nomor', 'Tanggal', 'Pengguna']}
                  loading={loading}
                  rows={supplierHistory.map((item) => [item.nomorTransaksi, item.tanggalMasuk, item.namaPengguna])}
                  emptyMessage="Belum ada riwayat."
                />
              </Card>
            </section>
          ) : null}

          {section === 'distributors' ? (
            <section className="grid gap-6 xl:grid-cols-2">
              <Card title="Tambah Distributor / Agen">
                <div className="grid gap-3 md:grid-cols-2">
                  <Input
                    label="Kode Distributor"
                    value={distributorForm.kodeDistributor}
                    onChange={(value) =>
                      setDistributorForm((current) => ({ ...current, kodeDistributor: value }))
                    }
                  />
                  <Input
                    label="Nama Distributor"
                    value={distributorForm.namaDistributor}
                    onChange={(value) =>
                      setDistributorForm((current) => ({ ...current, namaDistributor: value }))
                    }
                  />
                  <Input
                    label="Telepon"
                    value={distributorForm.telepon}
                    onChange={(value) =>
                      setDistributorForm((current) => ({ ...current, telepon: value }))
                    }
                  />
                  <Input
                    label="Email"
                    value={distributorForm.email}
                    onChange={(value) =>
                      setDistributorForm((current) => ({ ...current, email: value }))
                    }
                  />
                  <Input
                    label="Kontak Person"
                    value={distributorForm.kontakPerson}
                    onChange={(value) =>
                      setDistributorForm((current) => ({ ...current, kontakPerson: value }))
                    }
                  />
                  <Input
                    label="Alamat"
                    value={distributorForm.alamat}
                    onChange={(value) =>
                      setDistributorForm((current) => ({ ...current, alamat: value }))
                    }
                  />
                </div>
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={() => void submitDistributor()}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Tambah Distributor
                </button>
              </Card>
              <Card title="Data Distributor">
                <Table
                  headers={['Kode', 'Nama', 'Telepon']}
                  loading={loading}
                  rows={distributors.map((item) => [
                    item.kodeDistributor,
                    item.namaDistributor,
                    item.telepon || '-',
                  ])}
                  emptyMessage="Belum ada data."
                />
              </Card>
              <Card title="Riwayat Distribusi Distributor">
                <Select
                  label="Distributor"
                  value={String(distributorId ?? '')}
                  onChange={(value) => setDistributorId(value ? Number(value) : null)}
                  options={distributors.map((item) => ({
                    value: String(item.id),
                    label: `${item.kodeDistributor} - ${item.namaDistributor}`,
                  }))}
                />
                <Table
                  headers={['Nomor', 'Tanggal', 'Pengguna']}
                  loading={loading}
                  rows={distributorHistory.map((item) => [
                    item.nomorTransaksi,
                    item.tanggalKeluar,
                    item.namaPengguna,
                  ])}
                  emptyMessage="Belum ada riwayat."
                />
              </Card>
            </section>
          ) : null}

          {section === 'master-data' ? (
            <section className="grid gap-6 xl:grid-cols-2">
              <Card title="Tambah Kategori">
                <div className="grid gap-3">
                  <Input
                    label="Nama Kategori"
                    value={categoryForm.namaKategori}
                    onChange={(value) =>
                      setCategoryForm((current) => ({ ...current, namaKategori: value }))
                    }
                  />
                  <Input
                    label="Deskripsi"
                    value={categoryForm.deskripsi}
                    onChange={(value) =>
                      setCategoryForm((current) => ({ ...current, deskripsi: value }))
                    }
                  />
                </div>
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={() => void submitCategory()}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Tambah Kategori
                </button>
                <Table
                  headers={['Nama', 'Deskripsi']}
                  loading={loading}
                  rows={categories.map((item) => [item.namaKategori, item.deskripsi || '-'])}
                  emptyMessage="Belum ada kategori."
                />
              </Card>
              <Card title="Tambah Satuan">
                <div className="grid gap-3">
                  <Input
                    label="Nama Satuan"
                    value={unitForm.namaSatuan}
                    onChange={(value) =>
                      setUnitForm((current) => ({ ...current, namaSatuan: value }))
                    }
                  />
                  <Input
                    label="Singkatan"
                    value={unitForm.singkatan}
                    onChange={(value) =>
                      setUnitForm((current) => ({ ...current, singkatan: value }))
                    }
                  />
                </div>
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={() => void submitUnit()}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Tambah Satuan
                </button>
                <Table
                  headers={['Nama', 'Singkatan']}
                  loading={loading}
                  rows={units.map((item) => [item.namaSatuan, item.singkatan])}
                  emptyMessage="Belum ada satuan."
                />
              </Card>
            </section>
          ) : null}

          {section === 'products' ? (
            <section className="grid gap-6 xl:grid-cols-2">
              <Card title="Tambah Produk">
                <div className="grid gap-3 md:grid-cols-2">
                  <Select
                    label="Kategori"
                    value={String(productForm.kategoriId)}
                    onChange={(value) =>
                      setProductForm((current) => ({ ...current, kategoriId: Number(value) }))
                    }
                    options={categories.map((item) => ({
                      value: String(item.id),
                      label: item.namaKategori,
                    }))}
                  />
                  <Select
                    label="Satuan"
                    value={String(productForm.satuanId)}
                    onChange={(value) =>
                      setProductForm((current) => ({ ...current, satuanId: Number(value) }))
                    }
                    options={units.map((item) => ({
                      value: String(item.id),
                      label: `${item.namaSatuan} (${item.singkatan})`,
                    }))}
                  />
                  <Input
                    label="Kode Produk"
                    value={productForm.kodeProduk}
                    onChange={(value) =>
                      setProductForm((current) => ({ ...current, kodeProduk: value }))
                    }
                  />
                  <Input
                    label="Nama Produk"
                    value={productForm.namaProduk}
                    onChange={(value) =>
                      setProductForm((current) => ({ ...current, namaProduk: value }))
                    }
                  />
                  <NumberInput
                    label="Harga Satuan"
                    step="0.01"
                    value={productForm.hargaSatuan}
                    onChange={(value) =>
                      setProductForm((current) => ({ ...current, hargaSatuan: Number(value) }))
                    }
                  />
                  <NumberInput
                    label="Stok Terkini"
                    value={productForm.stokTerkini}
                    onChange={(value) =>
                      setProductForm((current) => ({ ...current, stokTerkini: Number(value) }))
                    }
                  />
                  <NumberInput
                    label="Stok Minimum"
                    value={productForm.stokMinimum}
                    onChange={(value) =>
                      setProductForm((current) => ({ ...current, stokMinimum: Number(value) }))
                    }
                  />
                  <Input
                    label="Deskripsi"
                    value={productForm.deskripsi}
                    onChange={(value) =>
                      setProductForm((current) => ({ ...current, deskripsi: value }))
                    }
                  />
                </div>
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={() => void submitProduct()}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Tambah Produk
                </button>
                <Table
                  headers={['Kode', 'Nama', 'Kategori', 'Stok']}
                  loading={loading}
                  rows={products.map((item) => [
                    item.kodeProduk,
                    item.namaProduk,
                    item.namaKategori,
                    `${item.stokTerkini} / min ${item.stokMinimum}`,
                  ])}
                  emptyMessage="Belum ada produk."
                />
              </Card>
              <Card title="Tambah Batch">
                <div className="grid gap-3">
                  <Select
                    label="Produk"
                    value={String(batchForm.produkId)}
                    onChange={(value) =>
                      setBatchForm((current) => ({ ...current, produkId: Number(value) }))
                    }
                    options={products.map((item) => ({
                      value: String(item.id),
                      label: `${item.kodeProduk} - ${item.namaProduk}`,
                    }))}
                  />
                  <Input
                    label="Nomor Batch"
                    value={batchForm.nomorBatch}
                    onChange={(value) =>
                      setBatchForm((current) => ({ ...current, nomorBatch: value }))
                    }
                  />
                  <DateInput
                    label="Tanggal Produksi"
                    value={batchForm.tanggalProduksi}
                    onChange={(value) =>
                      setBatchForm((current) => ({ ...current, tanggalProduksi: value }))
                    }
                  />
                  <DateInput
                    label="Tanggal Expired"
                    value={batchForm.tanggalExpired}
                    onChange={(value) =>
                      setBatchForm((current) => ({ ...current, tanggalExpired: value }))
                    }
                  />
                  <Input
                    label="Keterangan"
                    value={batchForm.keterangan}
                    onChange={(value) =>
                      setBatchForm((current) => ({ ...current, keterangan: value }))
                    }
                  />
                </div>
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={() => void submitBatch()}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Tambah Batch
                </button>
                <Table
                  headers={['Produk', 'Batch', 'Expired']}
                  loading={loading}
                  rows={batches.map((item) => [
                    item.namaProduk,
                    item.nomorBatch,
                    item.tanggalExpired,
                  ])}
                  emptyMessage="Belum ada batch."
                />
              </Card>
            </section>
          ) : null}

          {section === 'incoming-stock' ? (
            <section className="grid gap-6 xl:grid-cols-[1.1fr_0.9fr]">
              <Card title="Input Stok Masuk">
                <div className="grid gap-3 md:grid-cols-2">
                  <Select
                    label="Supplier"
                    value={String(incomingForm.supplierId)}
                    onChange={(value) =>
                      setIncomingForm((current) => ({ ...current, supplierId: Number(value) }))
                    }
                    options={suppliers.map((item) => ({
                      value: String(item.id),
                      label: `${item.kodeSupplier} - ${item.namaSupplier}`,
                    }))}
                  />
                  <Input
                    label="Nomor Transaksi"
                    value={incomingForm.nomorTransaksi}
                    onChange={(value) =>
                      setIncomingForm((current) => ({ ...current, nomorTransaksi: value }))
                    }
                  />
                  <DateInput
                    label="Tanggal Masuk"
                    value={incomingForm.tanggalMasuk}
                    onChange={(value) =>
                      setIncomingForm((current) => ({ ...current, tanggalMasuk: value }))
                    }
                  />
                  <Input
                    label="Catatan"
                    value={incomingForm.catatan}
                    onChange={(value) =>
                      setIncomingForm((current) => ({ ...current, catatan: value }))
                    }
                  />
                </div>
                <div className="grid gap-3 rounded-2xl border border-ink-900/10 bg-sand-50 p-4 md:grid-cols-4">
                  <Select
                    label="Produk"
                    value={String(incomingDetail.produkId)}
                    onChange={(value) =>
                      setIncomingDetail((current) => ({ ...current, produkId: Number(value) }))
                    }
                    options={products.map((item) => ({
                      value: String(item.id),
                      label: `${item.kodeProduk} - ${item.namaProduk}`,
                    }))}
                  />
                  <Select
                    label="Batch"
                    value={String(incomingDetail.batchId)}
                    onChange={(value) =>
                      setIncomingDetail((current) => ({ ...current, batchId: Number(value) }))
                    }
                    options={batches.map((item) => ({
                      value: String(item.id),
                      label: item.nomorBatch,
                    }))}
                  />
                  <NumberInput
                    label="Jumlah"
                    value={incomingDetail.jumlah}
                    onChange={(value) =>
                      setIncomingDetail((current) => ({ ...current, jumlah: Number(value) }))
                    }
                  />
                  <NumberInput
                    label="Harga Beli"
                    step="0.01"
                    value={incomingDetail.hargaBeli}
                    onChange={(value) =>
                      setIncomingDetail((current) => ({ ...current, hargaBeli: Number(value) }))
                    }
                  />
                  <button
                    type="button"
                    disabled={!canMutate}
                    onClick={() =>
                      setIncomingForm((current) => ({
                        ...current,
                        details: [...current.details, incomingDetail],
                      }))
                    }
                    className="rounded-xl border border-ink-900/10 px-3 py-2 text-xs font-semibold disabled:opacity-50"
                  >
                    Tambah Detail
                  </button>
                </div>
                <Table
                  headers={['Produk', 'Batch', 'Jumlah', 'Harga']}
                  loading={false}
                  rows={incomingForm.details.map((item) => [
                    products.find((p) => p.id === item.produkId)?.namaProduk || item.produkId,
                    batches.find((b) => b.id === item.batchId)?.nomorBatch || item.batchId,
                    item.jumlah,
                    item.hargaBeli,
                  ])}
                  emptyMessage="Detail belum ada."
                />
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={async () => {
                    if (!incomingForm.details.length) {
                      setError('Detail stok masuk minimal 1.')
                      return
                    }
                    try {
                      await createIncomingStock(token, incomingForm)
                      showSuccess('Stok masuk berhasil disimpan.')
                      setIncomingForm((current) => ({
                        ...current,
                        nomorTransaksi: '',
                        catatan: '',
                        details: [],
                      }))
                      await loadData()
                    } catch (reason) {
                      showError(reason)
                    }
                  }}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Simpan Stok Masuk
                </button>
              </Card>
              <Card title="Riwayat Stok Masuk">
                <Table
                  headers={['Nomor', 'Tanggal', 'Supplier', 'Detail']}
                  loading={loading}
                  rows={incomingStocks.map((item) => [
                    item.nomorTransaksi,
                    item.tanggalMasuk,
                    item.namaSupplier,
                    `${item.details.length} item`,
                  ])}
                  emptyMessage="Belum ada transaksi."
                />
              </Card>
            </section>
          ) : null}

          {section === 'distribution-orders' ? (
            <section className="grid gap-6 xl:grid-cols-[1.1fr_0.9fr]">
              <Card title="Input Order Distribusi">
                <div className="grid gap-3 md:grid-cols-2">
                  <Select
                    label="Distributor"
                    value={String(orderForm.distributorId)}
                    onChange={(value) =>
                      setOrderForm((current) => ({ ...current, distributorId: Number(value) }))
                    }
                    options={distributors.map((item) => ({
                      value: String(item.id),
                      label: `${item.kodeDistributor} - ${item.namaDistributor}`,
                    }))}
                  />
                  <Input
                    label="Nomor Order"
                    value={orderForm.nomorOrder}
                    onChange={(value) =>
                      setOrderForm((current) => ({ ...current, nomorOrder: value }))
                    }
                  />
                  <DateInput
                    label="Tanggal Order"
                    value={orderForm.tanggalOrder}
                    onChange={(value) =>
                      setOrderForm((current) => ({ ...current, tanggalOrder: value }))
                    }
                  />
                  <Input
                    label="Catatan"
                    value={orderForm.catatan}
                    onChange={(value) =>
                      setOrderForm((current) => ({ ...current, catatan: value }))
                    }
                  />
                </div>
                <div className="grid gap-3 rounded-2xl border border-ink-900/10 bg-sand-50 p-4 md:grid-cols-4">
                  <Select
                    label="Produk"
                    value={String(orderDetail.produkId)}
                    onChange={(value) =>
                      setOrderDetail((current) => ({ ...current, produkId: Number(value) }))
                    }
                    options={products.map((item) => ({
                      value: String(item.id),
                      label: `${item.kodeProduk} - ${item.namaProduk}`,
                    }))}
                  />
                  <NumberInput
                    label="Jumlah"
                    value={orderDetail.jumlahDiminta}
                    onChange={(value) =>
                      setOrderDetail((current) => ({ ...current, jumlahDiminta: Number(value) }))
                    }
                  />
                  <NumberInput
                    label="Harga"
                    step="0.01"
                    value={orderDetail.hargaSatuan}
                    onChange={(value) =>
                      setOrderDetail((current) => ({ ...current, hargaSatuan: Number(value) }))
                    }
                  />
                  <Input
                    label="Catatan"
                    value={orderDetail.catatan}
                    onChange={(value) =>
                      setOrderDetail((current) => ({ ...current, catatan: value }))
                    }
                  />
                  <button
                    type="button"
                    disabled={!canMutate}
                    onClick={() =>
                      setOrderForm((current) => ({
                        ...current,
                        details: [...current.details, orderDetail],
                      }))
                    }
                    className="rounded-xl border border-ink-900/10 px-3 py-2 text-xs font-semibold disabled:opacity-50"
                  >
                    Tambah Detail
                  </button>
                </div>
                <Table
                  headers={['Produk', 'Jumlah', 'Harga']}
                  loading={false}
                  rows={orderForm.details.map((item) => [
                    products.find((p) => p.id === item.produkId)?.namaProduk || item.produkId,
                    item.jumlahDiminta,
                    item.hargaSatuan,
                  ])}
                  emptyMessage="Detail belum ada."
                />
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={async () => {
                    if (!orderForm.details.length) {
                      setError('Detail order minimal 1.')
                      return
                    }
                    try {
                      await createDistributionOrder(token, orderForm)
                      showSuccess('Order distribusi berhasil disimpan.')
                      setOrderForm((current) => ({
                        ...current,
                        nomorOrder: '',
                        catatan: '',
                        details: [],
                      }))
                      await loadData()
                    } catch (reason) {
                      showError(reason)
                    }
                  }}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Simpan Order
                </button>
              </Card>
              <Card title="Daftar Order">
                <Table
                  headers={['Nomor', 'Tanggal', 'Distributor', 'Status']}
                  loading={loading}
                  rows={orders.map((item) => [
                    item.nomorOrder,
                    item.tanggalOrder,
                    item.namaDistributor,
                    item.status,
                  ])}
                  emptyMessage="Belum ada order."
                />
                <div className="space-y-2">
                  {orders.map((item) => (
                    <div key={item.id} className="flex flex-wrap items-center gap-2 rounded-xl border border-ink-900/10 p-3 text-sm">
                      <strong>{item.nomorOrder}</strong>
                      <button
                        type="button"
                        disabled={!canMutate || item.status !== 'pending'}
                        onClick={async () => {
                          try {
                            await processDistributionOrder(token, item.id, {
                              status: 'disetujui',
                              approvals: item.details.map((detail) => ({
                                detailId: detail.id,
                                jumlahDisetujui: detail.jumlahDiminta,
                              })),
                            })
                            showSuccess(`Order ${item.nomorOrder} disetujui.`)
                            await loadData()
                          } catch (reason) {
                            showError(reason)
                          }
                        }}
                        className="rounded-lg bg-emerald-500/12 px-3 py-2 text-xs font-semibold text-emerald-700 disabled:opacity-50"
                      >
                        Setujui
                      </button>
                      <button
                        type="button"
                        disabled={!canMutate || item.status !== 'pending'}
                        onClick={async () => {
                          try {
                            await processDistributionOrder(token, item.id, { status: 'ditolak' })
                            showSuccess(`Order ${item.nomorOrder} ditolak.`)
                            await loadData()
                          } catch (reason) {
                            showError(reason)
                          }
                        }}
                        className="rounded-lg bg-rose-500/12 px-3 py-2 text-xs font-semibold text-rose-700 disabled:opacity-50"
                      >
                        Tolak
                      </button>
                      <button
                        type="button"
                        disabled={!canMutate || item.status !== 'disetujui'}
                        onClick={async () => {
                          try {
                            await createOutgoingStockFromOrder(token, item.id)
                            showSuccess(`Order ${item.nomorOrder} dikonversi ke stok keluar.`)
                            await loadData()
                          } catch (reason) {
                            showError(reason)
                          }
                        }}
                        className="rounded-lg border border-gold-500/30 px-3 py-2 text-xs font-semibold text-gold-600 disabled:opacity-50"
                      >
                        Konversi
                      </button>
                    </div>
                  ))}
                </div>
              </Card>
            </section>
          ) : null}

          {section === 'outgoing-stock' ? (
            <section className="grid gap-6 xl:grid-cols-[1.1fr_0.9fr]">
              <Card title="Input Stok Keluar">
                <div className="grid gap-3 md:grid-cols-2">
                  <Select
                    label="Distributor"
                    value={String(outgoingForm.distributorId)}
                    onChange={(value) =>
                      setOutgoingForm((current) => ({
                        ...current,
                        distributorId: Number(value),
                      }))
                    }
                    options={distributors.map((item) => ({
                      value: String(item.id),
                      label: `${item.kodeDistributor} - ${item.namaDistributor}`,
                    }))}
                  />
                  <Select
                    label="Order (Opsional)"
                    value={String(outgoingForm.idOrder ?? '')}
                    onChange={(value) =>
                      setOutgoingForm((current) => ({
                        ...current,
                        idOrder: value ? Number(value) : null,
                      }))
                    }
                    options={[
                      { value: '', label: 'Tanpa order' },
                      ...orders
                        .filter((item) => item.status === 'disetujui')
                        .map((item) => ({
                          value: String(item.id),
                          label: item.nomorOrder,
                        })),
                    ]}
                  />
                  <Input
                    label="Nomor Transaksi"
                    value={outgoingForm.nomorTransaksi}
                    onChange={(value) =>
                      setOutgoingForm((current) => ({ ...current, nomorTransaksi: value }))
                    }
                  />
                  <DateInput
                    label="Tanggal Keluar"
                    value={outgoingForm.tanggalKeluar}
                    onChange={(value) =>
                      setOutgoingForm((current) => ({ ...current, tanggalKeluar: value }))
                    }
                  />
                </div>
                <Input
                  label="Catatan"
                  value={outgoingForm.catatan}
                  onChange={(value) =>
                    setOutgoingForm((current) => ({ ...current, catatan: value }))
                  }
                />
                <div className="grid gap-3 rounded-2xl border border-ink-900/10 bg-sand-50 p-4 md:grid-cols-4">
                  <Select
                    label="Produk"
                    value={String(outgoingDetail.produkId)}
                    onChange={(value) =>
                      setOutgoingDetail((current) => ({ ...current, produkId: Number(value) }))
                    }
                    options={products.map((item) => ({
                      value: String(item.id),
                      label: `${item.kodeProduk} - ${item.namaProduk}`,
                    }))}
                  />
                  <Select
                    label="Batch"
                    value={String(outgoingDetail.batchId)}
                    onChange={(value) =>
                      setOutgoingDetail((current) => ({ ...current, batchId: Number(value) }))
                    }
                    options={batches.map((item) => ({
                      value: String(item.id),
                      label: item.nomorBatch,
                    }))}
                  />
                  <NumberInput
                    label="Jumlah"
                    value={outgoingDetail.jumlah}
                    onChange={(value) =>
                      setOutgoingDetail((current) => ({ ...current, jumlah: Number(value) }))
                    }
                  />
                  <NumberInput
                    label="Harga Jual"
                    step="0.01"
                    value={outgoingDetail.hargaJual}
                    onChange={(value) =>
                      setOutgoingDetail((current) => ({ ...current, hargaJual: Number(value) }))
                    }
                  />
                  <button
                    type="button"
                    disabled={!canMutate}
                    onClick={() =>
                      setOutgoingForm((current) => ({
                        ...current,
                        details: [...current.details, outgoingDetail],
                      }))
                    }
                    className="rounded-xl border border-ink-900/10 px-3 py-2 text-xs font-semibold disabled:opacity-50"
                  >
                    Tambah Detail
                  </button>
                </div>
                <Table
                  headers={['Produk', 'Batch', 'Jumlah', 'Harga']}
                  loading={false}
                  rows={outgoingForm.details.map((item) => [
                    products.find((p) => p.id === item.produkId)?.namaProduk || item.produkId,
                    batches.find((b) => b.id === item.batchId)?.nomorBatch || item.batchId,
                    item.jumlah,
                    item.hargaJual,
                  ])}
                  emptyMessage="Detail belum ada."
                />
                <button
                  type="button"
                  disabled={!canMutate}
                  onClick={async () => {
                    if (!outgoingForm.details.length) {
                      setError('Detail stok keluar minimal 1.')
                      return
                    }
                    try {
                      await createOutgoingStock(token, outgoingForm)
                      showSuccess('Stok keluar berhasil disimpan.')
                      setOutgoingForm((current) => ({
                        ...current,
                        nomorTransaksi: '',
                        catatan: '',
                        details: [],
                      }))
                      await loadData()
                    } catch (reason) {
                      showError(reason)
                    }
                  }}
                  className="rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 disabled:opacity-50"
                >
                  Simpan Stok Keluar
                </button>
              </Card>
              <Card title="Riwayat Stok Keluar">
                <Table
                  headers={['Nomor', 'Tanggal', 'Distributor', 'Order', 'Detail']}
                  loading={loading}
                  rows={outgoingStocks.map((item) => [
                    item.nomorTransaksi,
                    item.tanggalKeluar,
                    item.namaDistributor,
                    item.idOrder ?? '-',
                    `${item.details.length} item`,
                  ])}
                  emptyMessage="Belum ada transaksi."
                />
              </Card>
            </section>
          ) : null}

          {section === 'monitoring' ? (
            <section className="grid gap-6 xl:grid-cols-2">
              <Card title="Monitoring Stok">
                <div className="flex flex-wrap gap-2">
                  <button
                    type="button"
                    onClick={async () => {
                      try {
                        const [stockRows, expRows, notifRows] = await Promise.all([
                          getStockStatuses(token),
                          getExpiringBatches(token),
                          getMyNotifications(token, { refresh: true }),
                        ])
                        setStockStatus(stockRows)
                        setExpiring(expRows)
                        setNotifications(notifRows)
                        showSuccess('Data monitoring diperbarui.')
                      } catch (reason) {
                        showError(reason)
                      }
                    }}
                    className="rounded-xl border border-ink-900/10 px-3 py-2 text-xs font-semibold"
                  >
                    Refresh Monitoring
                  </button>
                  <button
                    type="button"
                    disabled={!canMutate}
                    onClick={async () => {
                      try {
                        const result = await generateNotifications(token)
                        showSuccess(`Notifikasi baru: ${result.generated}`)
                      } catch (reason) {
                        showError(reason)
                      }
                    }}
                    className="rounded-xl bg-gold-500 px-3 py-2 text-xs font-semibold text-ink-950 disabled:opacity-50"
                  >
                    Generate Notifikasi
                  </button>
                </div>
                <Table
                  headers={['Produk', 'Kategori', 'Stok', 'Min', 'Status']}
                  loading={loading}
                  rows={stockStatus.map((item) => [
                    `${item.kodeProduk} - ${item.namaProduk}`,
                    item.namaKategori,
                    item.stokTerkini,
                    item.stokMinimum,
                    item.status,
                  ])}
                  emptyMessage="Belum ada data monitoring."
                />
              </Card>
              <Card title="Notifikasi & Batch Expired">
                <Table
                  headers={['Produk', 'Batch', 'Expired', 'Sisa Hari']}
                  loading={loading}
                  rows={expiring.map((item) => [
                    `${item.kodeProduk} - ${item.namaProduk}`,
                    item.nomorBatch,
                    item.tanggalExpired,
                    item.sisaHari,
                  ])}
                  emptyMessage="Tidak ada batch mendekati expired."
                />
                <Table
                  headers={['Jenis', 'Produk', 'Pesan', 'Status', 'Aksi']}
                  loading={loading}
                  rows={notifications.map((item) => [
                    item.jenis,
                    item.namaProduk,
                    item.pesan,
                    item.status,
                    <button
                      key={`notif-${item.id}`}
                      type="button"
                      disabled={item.status === 'dibaca'}
                      onClick={async () => {
                        try {
                          await markNotificationRead(token, item.id)
                          setNotifications(await getMyNotifications(token))
                        } catch (reason) {
                          showError(reason)
                        }
                      }}
                      className="rounded-lg border border-ink-900/10 px-3 py-2 text-xs font-semibold disabled:opacity-50"
                    >
                      Dibaca
                    </button>,
                  ])}
                  emptyMessage="Belum ada notifikasi."
                />
              </Card>
            </section>
          ) : null}

          {section === 'reports-dashboard' ? (
            <section className="space-y-6">
              <Card title="Dashboard">
                {!canViewReports ? (
                  <p className="text-sm text-ink-700">Role ini tidak memiliki akses laporan.</p>
                ) : (
                  <div className="grid gap-3 sm:grid-cols-2 xl:grid-cols-4">
                    <Metric title="Total Produk" value={dashboard?.totalProduk ?? 0} />
                    <Metric title="Total Supplier" value={dashboard?.totalSupplier ?? 0} />
                    <Metric title="Total Distributor" value={dashboard?.totalDistributor ?? 0} />
                    <Metric title="Order Pending" value={dashboard?.totalOrderPending ?? 0} />
                    <Metric title="Transaksi Masuk" value={dashboard?.totalTransaksiMasuk ?? 0} />
                    <Metric title="Transaksi Keluar" value={dashboard?.totalTransaksiKeluar ?? 0} />
                    <Metric title="Notif Belum Dibaca" value={dashboard?.totalNotifikasiBelumDibaca ?? 0} />
                  </div>
                )}
              </Card>
              {canViewReports ? (
                <section className="grid gap-6 xl:grid-cols-2">
                  <Card title="Filter Laporan">
                    <div className="grid gap-3 md:grid-cols-2">
                      <Select
                        label="Kategori"
                        value={reportFilter.kategoriId}
                        onChange={(value) =>
                          setReportFilter((current) => ({ ...current, kategoriId: value }))
                        }
                        options={[
                          { value: '', label: 'Semua kategori' },
                          ...categories.map((item) => ({
                            value: String(item.id),
                            label: item.namaKategori,
                          })),
                        ]}
                      />
                      <Select
                        label="Status Stok"
                        value={reportFilter.lowOnly ? '1' : '0'}
                        onChange={(value) =>
                          setReportFilter((current) => ({ ...current, lowOnly: value === '1' }))
                        }
                        options={[
                          { value: '0', label: 'Semua status' },
                          { value: '1', label: 'Stok minimum/habis' },
                        ]}
                      />
                      <DateInput
                        label="Tanggal Dari"
                        value={reportFilter.dateFrom}
                        onChange={(value) =>
                          setReportFilter((current) => ({ ...current, dateFrom: value }))
                        }
                      />
                      <DateInput
                        label="Tanggal Sampai"
                        value={reportFilter.dateTo}
                        onChange={(value) =>
                          setReportFilter((current) => ({ ...current, dateTo: value }))
                        }
                      />
                      <div className="md:col-span-2">
                        <Select
                          label="Distributor"
                          value={reportFilter.distributorId}
                          onChange={(value) =>
                            setReportFilter((current) => ({ ...current, distributorId: value }))
                          }
                          options={[
                            { value: '', label: 'Semua distributor' },
                            ...distributors.map((item) => ({
                              value: String(item.id),
                              label: `${item.kodeDistributor} - ${item.namaDistributor}`,
                            })),
                          ]}
                        />
                      </div>
                    </div>
                    <div className="flex flex-wrap gap-2">
                      <button
                        type="button"
                        onClick={async () => {
                          try {
                            const [stockRows, distRows] = await Promise.all([
                              getStockReport(token, {
                                kategoriId: reportFilter.kategoriId
                                  ? Number(reportFilter.kategoriId)
                                  : undefined,
                                lowOnly: reportFilter.lowOnly,
                              }),
                              getDistributionReport(token, {
                                dateFrom: reportFilter.dateFrom || undefined,
                                dateTo: reportFilter.dateTo || undefined,
                                distributorId: reportFilter.distributorId
                                  ? Number(reportFilter.distributorId)
                                  : undefined,
                              }),
                            ])
                            setStockReportRows(stockRows)
                            setDistributionReportRows(distRows)
                            showSuccess('Laporan berhasil dimuat.')
                          } catch (reason) {
                            showError(reason)
                          }
                        }}
                        className="rounded-xl bg-gold-500 px-3 py-2 text-xs font-semibold text-ink-950"
                      >
                        Muat Laporan
                      </button>
                      <button
                        type="button"
                        onClick={async () => {
                          try {
                            const blob = await downloadStockReport(token, {
                              format: 'excel',
                              kategoriId: reportFilter.kategoriId
                                ? Number(reportFilter.kategoriId)
                                : undefined,
                              lowOnly: reportFilter.lowOnly,
                            })
                            downloadBlob(blob, 'laporan-stok.csv')
                          } catch (reason) {
                            showError(reason)
                          }
                        }}
                        className="rounded-xl border border-ink-900/10 px-3 py-2 text-xs font-semibold"
                      >
                        Export Stok Excel
                      </button>
                      <button
                        type="button"
                        onClick={async () => {
                          try {
                            const blob = await downloadDistributionReport(token, {
                              format: 'pdf',
                              dateFrom: reportFilter.dateFrom || undefined,
                              dateTo: reportFilter.dateTo || undefined,
                              distributorId: reportFilter.distributorId
                                ? Number(reportFilter.distributorId)
                                : undefined,
                            })
                            downloadBlob(blob, 'laporan-distribusi.pdf')
                          } catch (reason) {
                            showError(reason)
                          }
                        }}
                        className="rounded-xl border border-ink-900/10 px-3 py-2 text-xs font-semibold"
                      >
                        Export Distribusi PDF
                      </button>
                    </div>
                  </Card>
                  <Card title="Hasil Laporan">
                    <Table
                      headers={['Produk', 'Stok', 'Min', 'Status']}
                      loading={loading}
                      rows={stockReportRows.map((item) => [
                        item.namaProduk,
                        item.stokTerkini,
                        item.stokMinimum,
                        item.status,
                      ])}
                      emptyMessage="Belum ada hasil stok."
                    />
                    <Table
                      headers={['Nomor', 'Tanggal', 'Distributor', 'Detail']}
                      loading={loading}
                      rows={distributionReportRows.map((item) => [
                        item.nomorTransaksi,
                        item.tanggalKeluar,
                        item.namaDistributor,
                        `${item.details.length} item`,
                      ])}
                      emptyMessage="Belum ada hasil distribusi."
                    />
                  </Card>
                </section>
              ) : null}
            </section>
          ) : null}

          {section === 'audit-history' ? (
            <Card title="Audit Trail">
              {!canViewAudit ? (
                <p className="text-sm text-ink-700">Role ini tidak memiliki akses audit.</p>
              ) : (
                <>
                  <div className="grid gap-3 md:grid-cols-3">
                    <Input
                      label="Modul"
                      value={auditFilter.modul}
                      onChange={(value) =>
                        setAuditFilter((current) => ({ ...current, modul: value }))
                      }
                    />
                    <DateInput
                      label="Tanggal Dari"
                      value={auditFilter.dateFrom}
                      onChange={(value) =>
                        setAuditFilter((current) => ({ ...current, dateFrom: value }))
                      }
                    />
                    <DateInput
                      label="Tanggal Sampai"
                      value={auditFilter.dateTo}
                      onChange={(value) =>
                        setAuditFilter((current) => ({ ...current, dateTo: value }))
                      }
                    />
                  </div>
                  <button
                    type="button"
                    onClick={async () => {
                      try {
                        setAuditTrails(await getAuditTrails(token, auditFilter))
                        showSuccess('Audit trail difilter.')
                      } catch (reason) {
                        showError(reason)
                      }
                    }}
                    className="rounded-xl bg-gold-500 px-3 py-2 text-xs font-semibold text-ink-950"
                  >
                    Terapkan Filter
                  </button>
                  <Table
                    headers={['Waktu', 'Pengguna', 'Modul', 'Aksi', 'IP']}
                    loading={loading}
                    rows={auditTrails.map((item) => [
                      item.waktuAksi,
                      item.namaPengguna,
                      item.modul,
                      item.aksi,
                      item.ipAddress || '-',
                    ])}
                    emptyMessage="Belum ada data audit."
                  />
                </>
              )}
            </Card>
          ) : null}

          {section === 'search-filter' ? (
            <Card title="Pencarian & Filter">
              <div className="grid gap-3 md:grid-cols-3">
                <Input
                  label="Kata Kunci"
                  value={searchFilter.q}
                  onChange={(value) =>
                    setSearchFilter((current) => ({ ...current, q: value }))
                  }
                />
                <DateInput
                  label="Tanggal Dari"
                  value={searchFilter.dateFrom}
                  onChange={(value) =>
                    setSearchFilter((current) => ({ ...current, dateFrom: value }))
                  }
                />
                <DateInput
                  label="Tanggal Sampai"
                  value={searchFilter.dateTo}
                  onChange={(value) =>
                    setSearchFilter((current) => ({ ...current, dateTo: value }))
                  }
                />
                <Select
                  label="Kategori"
                  value={searchFilter.kategoriId}
                  onChange={(value) =>
                    setSearchFilter((current) => ({ ...current, kategoriId: value }))
                  }
                  options={[
                    { value: '', label: 'Semua kategori' },
                    ...categories.map((item) => ({
                      value: String(item.id),
                      label: item.namaKategori,
                    })),
                  ]}
                />
                <Select
                  label="Supplier"
                  value={searchFilter.supplierId}
                  onChange={(value) =>
                    setSearchFilter((current) => ({ ...current, supplierId: value }))
                  }
                  options={[
                    { value: '', label: 'Semua supplier' },
                    ...suppliers.map((item) => ({
                      value: String(item.id),
                      label: item.namaSupplier,
                    })),
                  ]}
                />
                <Select
                  label="Distributor"
                  value={searchFilter.distributorId}
                  onChange={(value) =>
                    setSearchFilter((current) => ({ ...current, distributorId: value }))
                  }
                  options={[
                    { value: '', label: 'Semua distributor' },
                    ...distributors.map((item) => ({
                      value: String(item.id),
                      label: item.namaDistributor,
                    })),
                  ]}
                />
              </div>
              <button
                type="button"
                onClick={async () => {
                  try {
                    setSearchResult(
                      await searchData(token, {
                        q: searchFilter.q || undefined,
                        dateFrom: searchFilter.dateFrom || undefined,
                        dateTo: searchFilter.dateTo || undefined,
                        kategoriId: searchFilter.kategoriId
                          ? Number(searchFilter.kategoriId)
                          : undefined,
                        supplierId: searchFilter.supplierId
                          ? Number(searchFilter.supplierId)
                          : undefined,
                        distributorId: searchFilter.distributorId
                          ? Number(searchFilter.distributorId)
                          : undefined,
                      }),
                    )
                    showSuccess('Pencarian selesai.')
                  } catch (reason) {
                    showError(reason)
                  }
                }}
                className="rounded-xl bg-gold-500 px-3 py-2 text-xs font-semibold text-ink-950"
              >
                Jalankan Pencarian
              </button>
              <Table
                headers={['Tipe', 'Jumlah Hasil']}
                loading={false}
                rows={[
                  ['Produk', searchResult?.products.length ?? 0],
                  ['Stok Masuk', searchResult?.incomingStocks.length ?? 0],
                  ['Order Distribusi', searchResult?.distributionOrders.length ?? 0],
                  ['Stok Keluar', searchResult?.outgoingStocks.length ?? 0],
                ]}
                emptyMessage="Belum ada hasil."
              />
            </Card>
          ) : null}
        </div>
      </div>
    </main>
  )
}

function Card({ title, children }: { title: string; children: React.ReactNode }) {
  return (
    <section className="rounded-[2rem] border border-white/60 bg-white/78 p-6 shadow-[0_24px_64px_rgba(23,33,43,0.1)] backdrop-blur">
      <h2 className="mb-4 text-2xl font-semibold text-ink-950">{title}</h2>
      <div className="space-y-4">{children}</div>
    </section>
  )
}

function Alert({ tone, text }: { tone: 'success' | 'error'; text: string }) {
  const cls =
    tone === 'success'
      ? 'border-emerald-500/20 bg-emerald-500/10 text-emerald-700'
      : 'border-rose-400/20 bg-rose-400/10 text-rose-700'
  return <div className={`rounded-2xl border px-4 py-3 text-sm ${cls}`}>{text}</div>
}

function Metric({ title, value }: { title: string; value: number }) {
  return (
    <div className="rounded-2xl border border-ink-900/10 bg-sand-50 p-4">
      <p className="text-xs font-semibold uppercase tracking-[0.2em] text-ink-700">{title}</p>
      <p className="mt-2 text-2xl font-semibold text-ink-950">{value}</p>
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
  rows: Array<Array<React.ReactNode>>
  emptyMessage: string
  loading: boolean
}) {
  const pageSize = 10
  const [page, setPage] = useState(1)
  const totalPages = Math.max(1, Math.ceil(rows.length / pageSize))
  const startIndex = (page - 1) * pageSize
  const endIndex = Math.min(startIndex + pageSize, rows.length)
  const visibleRows = rows.slice(startIndex, endIndex)

  useEffect(() => {
    setPage(1)
  }, [rows.length, loading, headers.length])

  useEffect(() => {
    if (page > totalPages) {
      setPage(totalPages)
    }
  }, [page, totalPages])

  return (
    <div className="space-y-3">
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
              visibleRows.map((row, rowIndex) => (
                <tr key={`${startIndex + rowIndex}`} className="border-t border-ink-900/10">
                  {row.map((cell, cellIndex) => (
                    <td key={cellIndex} className="px-4 py-3 text-ink-900">
                      {cell}
                    </td>
                  ))}
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
      </div>
      {!loading && rows.length > 0 ? (
        <div className="flex items-center justify-between gap-2 text-xs text-ink-700">
          <span>
            Menampilkan {startIndex + 1}-{endIndex} dari {rows.length} data
          </span>
          <div className="flex items-center gap-2">
            <button
              type="button"
              onClick={() => setPage((current) => Math.max(1, current - 1))}
              disabled={page === 1}
              className="rounded-lg border border-ink-900/10 px-3 py-1.5 font-semibold disabled:opacity-50"
            >
              Sebelumnya
            </button>
            <span>
              Halaman {page} / {totalPages}
            </span>
            <button
              type="button"
              onClick={() => setPage((current) => Math.min(totalPages, current + 1))}
              disabled={page >= totalPages}
              className="rounded-lg border border-ink-900/10 px-3 py-1.5 font-semibold disabled:opacity-50"
            >
              Selanjutnya
            </button>
          </div>
        </div>
      ) : null}
    </div>
  )
}

function Input({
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

function Select({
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
        {options.map((item) => (
          <option key={`${item.value}-${item.label}`} value={item.value}>
            {item.label}
          </option>
        ))}
      </select>
    </label>
  )
}

function NumberInput({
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

function DateInput({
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
