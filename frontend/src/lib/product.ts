import { getApiBaseUrl, type LoginResponse } from './auth'

export type SessionUser = LoginResponse['user']

type CurrencyValue = string | number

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
  hargaSatuan: CurrencyValue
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

export type Supplier = {
  id: number
  kodeSupplier: string
  namaSupplier: string
  alamat: string | null
  telepon: string | null
  email: string | null
  kontakPerson: string | null
  createdAt: string
  updatedAt: string
}

export type SupplierTransaction = {
  id: number
  nomorTransaksi: string
  tanggalMasuk: string
  catatan: string | null
  penggunaId: number
  namaPengguna: string
  createdAt: string
}

export type Distributor = {
  id: number
  kodeDistributor: string
  namaDistributor: string
  alamat: string | null
  telepon: string | null
  email: string | null
  kontakPerson: string | null
  createdAt: string
  updatedAt: string
}

export type DistributorDistribution = {
  id: number
  nomorTransaksi: string
  tanggalKeluar: string
  catatan: string | null
  idOrder: number | null
  penggunaId: number
  namaPengguna: string
  createdAt: string
}

export type IncomingStockDetail = {
  id: number
  produkId: number
  kodeProduk: string
  namaProduk: string
  batchId: number
  nomorBatch: string
  jumlah: number
  hargaBeli: CurrencyValue
  subtotal: CurrencyValue
}

export type IncomingStock = {
  id: number
  supplierId: number
  kodeSupplier: string
  namaSupplier: string
  penggunaId: number
  namaPengguna: string
  nomorTransaksi: string
  tanggalMasuk: string
  catatan: string | null
  createdAt: string
  details: IncomingStockDetail[]
}

export type DistributionOrderDetail = {
  id: number
  produkId: number
  kodeProduk: string
  namaProduk: string
  jumlahDiminta: number
  jumlahDisetujui: number
  hargaSatuan: CurrencyValue
  subtotal: CurrencyValue
  catatan: string | null
}

export type DistributionOrder = {
  id: number
  distributorId: number
  kodeDistributor: string
  namaDistributor: string
  penggunaId: number
  namaPengguna: string
  nomorOrder: string
  tanggalOrder: string
  tanggalDiproses: string | null
  status: string
  catatan: string | null
  createdAt: string
  updatedAt: string
  details: DistributionOrderDetail[]
}

export type OutgoingStockDetail = {
  id: number
  produkId: number
  kodeProduk: string
  namaProduk: string
  batchId: number
  nomorBatch: string
  jumlah: number
  hargaJual: CurrencyValue
  subtotal: CurrencyValue
}

export type OutgoingStock = {
  id: number
  distributorId: number
  kodeDistributor: string
  namaDistributor: string
  penggunaId: number
  namaPengguna: string
  idOrder: number | null
  nomorTransaksi: string
  tanggalKeluar: string
  catatan: string | null
  createdAt: string
  details: OutgoingStockDetail[]
}

export type StockStatus = {
  produkId: number
  kodeProduk: string
  namaProduk: string
  namaKategori: string
  stokTerkini: number
  stokMinimum: number
  status: string
}

export type ExpiringBatch = {
  batchId: number
  nomorBatch: string
  tanggalExpired: string
  produkId: number
  kodeProduk: string
  namaProduk: string
  sisaHari: number
}

export type NotificationItem = {
  id: number
  produkId: number
  kodeProduk: string
  namaProduk: string
  jenis: string
  pesan: string
  status: string
  createdAt: string
}

export type DashboardSummary = {
  totalProduk: number
  totalSupplier: number
  totalDistributor: number
  totalTransaksiMasuk: number
  totalTransaksiKeluar: number
  totalOrderPending: number
  totalNotifikasiBelumDibaca: number
  lowStockProducts: StockStatus[]
  expiringBatches: ExpiringBatch[]
}

export type AuditTrailItem = {
  id: number
  penggunaId: number
  namaPengguna: string
  aksi: string
  modul: string
  dataLama: string | null
  dataBaru: string | null
  ipAddress: string | null
  waktuAksi: string
}

export type SearchResult = {
  products: Product[]
  incomingStocks: IncomingStock[]
  distributionOrders: DistributionOrder[]
  outgoingStocks: OutgoingStock[]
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

export type SupplierPayload = {
  kodeSupplier: string
  namaSupplier: string
  alamat: string
  telepon: string
  email: string
  kontakPerson: string
}

export type DistributorPayload = {
  kodeDistributor: string
  namaDistributor: string
  alamat: string
  telepon: string
  email: string
  kontakPerson: string
}

export type IncomingStockDetailPayload = {
  produkId: number
  batchId: number
  jumlah: number
  hargaBeli: number
}

export type IncomingStockPayload = {
  supplierId: number
  nomorTransaksi: string
  tanggalMasuk: string
  catatan: string
  details: IncomingStockDetailPayload[]
}

export type DistributionOrderDetailPayload = {
  produkId: number
  jumlahDiminta: number
  jumlahDisetujui?: number
  hargaSatuan: number
  catatan?: string
}

export type DistributionOrderPayload = {
  distributorId: number
  nomorOrder: string
  tanggalOrder: string
  catatan: string
  details: DistributionOrderDetailPayload[]
}

export type OrderApprovalPayload = {
  detailId: number
  jumlahDisetujui: number
  catatan?: string
}

export type DistributionOrderProcessPayload = {
  status: string
  tanggalDiproses?: string
  catatan?: string
  approvals?: OrderApprovalPayload[]
}

export type OutgoingStockDetailPayload = {
  produkId: number
  batchId: number
  jumlah: number
  hargaJual: number
}

export type OutgoingStockPayload = {
  distributorId: number
  idOrder?: number | null
  nomorTransaksi: string
  tanggalKeluar: string
  catatan: string
  details: OutgoingStockDetailPayload[]
}

export type SearchParams = {
  q?: string
  dateFrom?: string
  dateTo?: string
  kategoriId?: number
  supplierId?: number
  distributorId?: number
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
    | { error?: string; message?: string }
    | T
    | null

  if (!response.ok) {
    const errorPayload = raw as { error?: unknown; message?: unknown } | null
    const message =
      typeof raw === 'object' &&
      raw !== null &&
      (typeof errorPayload?.error === 'string' ||
        typeof errorPayload?.message === 'string')
        ? (errorPayload?.error as string) ||
          (errorPayload?.message as string) ||
          'Permintaan gagal diproses.'
        : 'Permintaan gagal diproses.'
    throw new Error(message)
  }

  return raw as T
}

async function apiDelete(path: string, token: string, fallbackMessage: string) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method: 'DELETE',
    headers: { Authorization: `Bearer ${token}` },
  })

  if (!response.ok) {
    const raw = (await response.json().catch(() => null)) as
      | { error?: string; message?: string }
      | null
    throw new Error(raw?.error || raw?.message || fallbackMessage)
  }
}

async function apiBinaryRequest(
  path: string,
  token: string,
  init?: RequestInit,
): Promise<Blob> {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...init,
    headers: {
      Authorization: `Bearer ${token}`,
      ...(init?.headers ?? {}),
    },
  })

  if (!response.ok) {
    const raw = (await response.json().catch(() => null)) as
      | { error?: string; message?: string }
      | null
    throw new Error(raw?.error || raw?.message || 'Gagal mengunduh laporan.')
  }

  return response.blob()
}

function buildQuery(
  params: Record<string, string | number | boolean | null | undefined>,
) {
  const searchParams = new URLSearchParams()

  for (const [key, value] of Object.entries(params)) {
    if (value === null || value === undefined || value === '') {
      continue
    }

    searchParams.set(key, String(value))
  }

  const query = searchParams.toString()
  return query ? `?${query}` : ''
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
  await apiDelete(`/api/categories/${id}`, token, 'Gagal menghapus kategori.')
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
  await apiDelete(`/api/units/${id}`, token, 'Gagal menghapus satuan.')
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
  await apiDelete(`/api/products/${id}`, token, 'Gagal menghapus produk.')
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
  await apiDelete(`/api/batches/${id}`, token, 'Gagal menghapus batch.')
}

export async function getSuppliers(token: string) {
  return apiRequest<Supplier[]>('/api/suppliers', token, { method: 'GET' })
}

export async function createSupplier(token: string, payload: SupplierPayload) {
  return apiRequest<Supplier>('/api/suppliers', token, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function updateSupplier(
  token: string,
  id: number,
  payload: SupplierPayload,
) {
  return apiRequest<Supplier>(`/api/suppliers/${id}`, token, {
    method: 'PUT',
    body: JSON.stringify(payload),
  })
}

export async function deleteSupplier(token: string, id: number) {
  await apiDelete(`/api/suppliers/${id}`, token, 'Gagal menghapus supplier.')
}

export async function getSupplierIncomingStockHistory(
  token: string,
  supplierId: number,
) {
  return apiRequest<SupplierTransaction[]>(
    `/api/suppliers/${supplierId}/incoming-stock-history`,
    token,
    { method: 'GET' },
  )
}

export async function getDistributors(token: string) {
  return apiRequest<Distributor[]>('/api/distributors', token, { method: 'GET' })
}

export async function createDistributor(
  token: string,
  payload: DistributorPayload,
) {
  return apiRequest<Distributor>('/api/distributors', token, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function updateDistributor(
  token: string,
  id: number,
  payload: DistributorPayload,
) {
  return apiRequest<Distributor>(`/api/distributors/${id}`, token, {
    method: 'PUT',
    body: JSON.stringify(payload),
  })
}

export async function deleteDistributor(token: string, id: number) {
  await apiDelete(`/api/distributors/${id}`, token, 'Gagal menghapus distributor.')
}

export async function getDistributorDistributionHistory(
  token: string,
  distributorId: number,
) {
  return apiRequest<DistributorDistribution[]>(
    `/api/distributors/${distributorId}/distribution-history`,
    token,
    { method: 'GET' },
  )
}

export async function getIncomingStocks(token: string) {
  return apiRequest<IncomingStock[]>('/api/incoming-stocks', token, {
    method: 'GET',
  })
}

export async function createIncomingStock(
  token: string,
  payload: IncomingStockPayload,
) {
  return apiRequest<IncomingStock>('/api/incoming-stocks', token, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function getDistributionOrders(token: string) {
  return apiRequest<DistributionOrder[]>('/api/distribution-orders', token, {
    method: 'GET',
  })
}

export async function createDistributionOrder(
  token: string,
  payload: DistributionOrderPayload,
) {
  return apiRequest<DistributionOrder>('/api/distribution-orders', token, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function processDistributionOrder(
  token: string,
  id: number,
  payload: DistributionOrderProcessPayload,
) {
  return apiRequest<DistributionOrder>(`/api/distribution-orders/${id}/process`, token, {
    method: 'PUT',
    body: JSON.stringify(payload),
  })
}

export async function getOutgoingStocks(token: string) {
  return apiRequest<OutgoingStock[]>('/api/outgoing-stocks', token, {
    method: 'GET',
  })
}

export async function createOutgoingStock(
  token: string,
  payload: OutgoingStockPayload,
) {
  return apiRequest<OutgoingStock>('/api/outgoing-stocks', token, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}

export async function createOutgoingStockFromOrder(token: string, orderId: number) {
  return apiRequest<OutgoingStock>(`/api/outgoing-stocks/from-order/${orderId}`, token, {
    method: 'POST',
  })
}

export async function getStockStatuses(
  token: string,
  options?: { lowOnly?: boolean; outOnly?: boolean },
) {
  const query = buildQuery({
    lowOnly: options?.lowOnly ?? false,
    outOnly: options?.outOnly ?? false,
  })
  return apiRequest<StockStatus[]>(`/api/monitoring/stock-status${query}`, token, {
    method: 'GET',
  })
}

export async function getExpiringBatches(
  token: string,
  options?: { days?: number },
) {
  const query = buildQuery({ days: options?.days ?? 30 })
  return apiRequest<ExpiringBatch[]>(`/api/monitoring/expiring-batches${query}`, token, {
    method: 'GET',
  })
}

export async function generateNotifications(
  token: string,
  options?: { days?: number },
) {
  const query = buildQuery({ days: options?.days ?? 30 })
  return apiRequest<{ generated: number }>(
    `/api/monitoring/notifications/generate${query}`,
    token,
    {
      method: 'POST',
    },
  )
}

export async function getMyNotifications(
  token: string,
  options?: { refresh?: boolean; days?: number },
) {
  const query = buildQuery({
    refresh: options?.refresh ?? false,
    days: options?.days ?? 30,
  })
  return apiRequest<NotificationItem[]>(`/api/notifications/mine${query}`, token, {
    method: 'GET',
  })
}

export async function getAllNotifications(
  token: string,
  options?: { refresh?: boolean; days?: number },
) {
  const query = buildQuery({
    refresh: options?.refresh ?? false,
    days: options?.days ?? 30,
  })
  return apiRequest<NotificationItem[]>(`/api/notifications${query}`, token, {
    method: 'GET',
  })
}

export async function markNotificationRead(token: string, id: number) {
  return apiRequest<NotificationItem>(`/api/notifications/${id}/read`, token, {
    method: 'PUT',
  })
}

export async function getDashboardSummary(
  token: string,
  options?: { expiringDays?: number },
) {
  const query = buildQuery({ expiringDays: options?.expiringDays ?? 30 })
  return apiRequest<DashboardSummary>(`/api/reports/dashboard${query}`, token, {
    method: 'GET',
  })
}

export async function getStockReport(
  token: string,
  params?: { kategoriId?: number; lowOnly?: boolean; outOnly?: boolean },
) {
  const query = buildQuery({
    kategoriId: params?.kategoriId,
    lowOnly: params?.lowOnly ?? false,
    outOnly: params?.outOnly ?? false,
  })
  return apiRequest<StockStatus[]>(`/api/reports/stocks${query}`, token, {
    method: 'GET',
  })
}

export async function getDistributionReport(
  token: string,
  params?: { dateFrom?: string; dateTo?: string; distributorId?: number },
) {
  const query = buildQuery({
    dateFrom: params?.dateFrom,
    dateTo: params?.dateTo,
    distributorId: params?.distributorId,
  })
  return apiRequest<OutgoingStock[]>(`/api/reports/distributions${query}`, token, {
    method: 'GET',
  })
}

export async function downloadStockReport(
  token: string,
  params?: {
    format?: 'excel' | 'pdf'
    kategoriId?: number
    lowOnly?: boolean
    outOnly?: boolean
  },
) {
  const query = buildQuery({
    format: params?.format ?? 'excel',
    kategoriId: params?.kategoriId,
    lowOnly: params?.lowOnly ?? false,
    outOnly: params?.outOnly ?? false,
  })
  return apiBinaryRequest(`/api/reports/stocks/export${query}`, token, {
    method: 'GET',
  })
}

export async function downloadDistributionReport(
  token: string,
  params?: {
    format?: 'excel' | 'pdf'
    dateFrom?: string
    dateTo?: string
    distributorId?: number
  },
) {
  const query = buildQuery({
    format: params?.format ?? 'excel',
    dateFrom: params?.dateFrom,
    dateTo: params?.dateTo,
    distributorId: params?.distributorId,
  })
  return apiBinaryRequest(`/api/reports/distributions/export${query}`, token, {
    method: 'GET',
  })
}

export async function getAuditTrails(
  token: string,
  params?: {
    modul?: string
    dateFrom?: string
    dateTo?: string
    penggunaId?: number
  },
) {
  const query = buildQuery({
    modul: params?.modul,
    dateFrom: params?.dateFrom,
    dateTo: params?.dateTo,
    penggunaId: params?.penggunaId,
  })
  return apiRequest<AuditTrailItem[]>(`/api/audit-trail${query}`, token, {
    method: 'GET',
  })
}

export async function searchData(token: string, params?: SearchParams) {
  const query = buildQuery({
    q: params?.q,
    dateFrom: params?.dateFrom,
    dateTo: params?.dateTo,
    kategoriId: params?.kategoriId,
    supplierId: params?.supplierId,
    distributorId: params?.distributorId,
  })
  return apiRequest<SearchResult>(`/api/search${query}`, token, {
    method: 'GET',
  })
}
