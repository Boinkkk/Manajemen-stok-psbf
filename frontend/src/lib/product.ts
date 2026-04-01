import { getApiBaseUrl, type LoginResponse } from './auth'

export type SessionUser = LoginResponse['user']

export type Category = {
  id: number
  namaKategori: string
  deskripsi: string | null
  createdAt: string
  updatedAt: string
}

export type Unit = {
  id: number
  namaSatuan: string
  singkatan: string
  createdAt: string
  updatedAt: string
}

export type Product = {
  id: number
  kategoriId: number
  namaKategori: string
  satuanId: number
  namaSatuan: string
  singkatanSatuan: string
  kodeProduk: string
  namaProduk: string
  hargaSatuan: string
  stokTerkini: number
  stokMinimum: number
  deskripsi: string | null
  createdAt: string
  updatedAt: string
}

export type Batch = {
  id: number
  produkId: number
  kodeProduk: string
  namaProduk: string
  nomorBatch: string
  tanggalProduksi: string | null
  tanggalExpired: string
  keterangan: string | null
  createdAt: string
}

export type CategoryPayload = {
  namaKategori: string
  deskripsi: string
}

export type UnitPayload = {
  namaSatuan: string
  singkatan: string
}

export type ProductPayload = {
  kategoriId: number
  satuanId: number
  kodeProduk: string
  namaProduk: string
  hargaSatuan: number
  stokTerkini: number
  stokMinimum: number
  deskripsi: string
}

export type BatchPayload = {
  produkId: number
  nomorBatch: string
  tanggalProduksi: string
  tanggalExpired: string
  keterangan: string
}

const API_BASE_URL = getApiBaseUrl()

async function apiRequest<T>(
  path: string,
  token: string,
  init?: RequestInit,
): Promise<T> {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...init,
    headers: {
      'Content-Type': 'application/json',
      Authorization: `Bearer ${token}`,
      ...(init?.headers ?? {}),
    },
  })

  const raw = (await response.json().catch(() => null)) as
    | { error?: string }
    | T
    | null

  if (!response.ok) {
    const errorMessage =
      typeof raw === 'object' &&
      raw !== null &&
      'error' in raw &&
      typeof raw.error === 'string'
        ? raw.error
        : 'Permintaan gagal diproses.'

    throw new Error(errorMessage)
  }

  return raw as T
}

export async function getCategories(token: string) {
  return apiRequest<Category[]>('/api/categories', token, { method: 'GET' })
}

export async function createCategory(token: string, payload: CategoryPayload) {
  return apiRequest<Category>('/api/categories', token, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function updateCategory(
  token: string,
  id: number,
  payload: CategoryPayload,
) {
  return apiRequest<Category>(`/api/categories/${id}`, token, {
    method: 'PUT',
    body: JSON.stringify(payload),
  })
}

export async function deleteCategory(token: string, id: number) {
  await fetch(`${API_BASE_URL}/api/categories/${id}`, {
    method: 'DELETE',
    headers: { Authorization: `Bearer ${token}` },
  }).then(async (response) => {
    if (!response.ok) {
      const raw = (await response.json().catch(() => null)) as
        | { error?: string }
        | null
      throw new Error(raw?.error || 'Gagal menghapus kategori.')
    }
  })
}

export async function getUnits(token: string) {
  return apiRequest<Unit[]>('/api/units', token, { method: 'GET' })
}

export async function createUnit(token: string, payload: UnitPayload) {
  return apiRequest<Unit>('/api/units', token, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function updateUnit(token: string, id: number, payload: UnitPayload) {
  return apiRequest<Unit>(`/api/units/${id}`, token, {
    method: 'PUT',
    body: JSON.stringify(payload),
  })
}

export async function deleteUnit(token: string, id: number) {
  await fetch(`${API_BASE_URL}/api/units/${id}`, {
    method: 'DELETE',
    headers: { Authorization: `Bearer ${token}` },
  }).then(async (response) => {
    if (!response.ok) {
      const raw = (await response.json().catch(() => null)) as
        | { error?: string }
        | null
      throw new Error(raw?.error || 'Gagal menghapus satuan.')
    }
  })
}

export async function getProducts(token: string) {
  return apiRequest<Product[]>('/api/products', token, { method: 'GET' })
}

export async function createProduct(token: string, payload: ProductPayload) {
  return apiRequest<Product>('/api/products', token, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function updateProduct(
  token: string,
  id: number,
  payload: ProductPayload,
) {
  return apiRequest<Product>(`/api/products/${id}`, token, {
    method: 'PUT',
    body: JSON.stringify(payload),
  })
}

export async function deleteProduct(token: string, id: number) {
  await fetch(`${API_BASE_URL}/api/products/${id}`, {
    method: 'DELETE',
    headers: { Authorization: `Bearer ${token}` },
  }).then(async (response) => {
    if (!response.ok) {
      const raw = (await response.json().catch(() => null)) as
        | { error?: string }
        | null
      throw new Error(raw?.error || 'Gagal menghapus produk.')
    }
  })
}

export async function getBatches(token: string) {
  return apiRequest<Batch[]>('/api/batches', token, { method: 'GET' })
}

export async function createBatch(token: string, payload: BatchPayload) {
  return apiRequest<Batch>('/api/batches', token, {
    method: 'POST',
    body: JSON.stringify({
      ...payload,
      tanggalProduksi: payload.tanggalProduksi || null,
    }),
  })
}

export async function updateBatch(token: string, id: number, payload: BatchPayload) {
  return apiRequest<Batch>(`/api/batches/${id}`, token, {
    method: 'PUT',
    body: JSON.stringify({
      ...payload,
      tanggalProduksi: payload.tanggalProduksi || null,
    }),
  })
}

export async function deleteBatch(token: string, id: number) {
  await fetch(`${API_BASE_URL}/api/batches/${id}`, {
    method: 'DELETE',
    headers: { Authorization: `Bearer ${token}` },
  }).then(async (response) => {
    if (!response.ok) {
      const raw = (await response.json().catch(() => null)) as
        | { error?: string }
        | null
      throw new Error(raw?.error || 'Gagal menghapus batch.')
    }
  })
}
