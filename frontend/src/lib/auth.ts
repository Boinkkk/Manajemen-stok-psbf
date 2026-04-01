export type LoginPayload = {
  username: string
  password: string
}

export type RegisterPayload = {
  namaLengkap: string
  username: string
  email: string
  password: string
  roleName: string
}

export type LoginResponse = {
  token: string
  tokenType: string
  expiresIn: number
  user: {
    id: number
    namaLengkap: string
    username: string
    email: string
    role: string
    status: string
  }
}

export type RoleOption = {
  id: number
  namaRole: string
  deskripsi: string
}

const API_BASE_URL =
  import.meta.env.VITE_API_BASE_URL?.trim() || 'http://localhost:8081'

async function parseResponse<T>(
  response: Response,
  fallbackMessage: string,
): Promise<T> {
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
        : fallbackMessage

    throw new Error(errorMessage)
  }

  return raw as T
}

export async function login(payload: LoginPayload): Promise<LoginResponse> {
  const response = await fetch(`${API_BASE_URL}/api/auth/login`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(payload),
  })

  return parseResponse<LoginResponse>(
    response,
    'Login gagal. Periksa kembali username dan password.',
  )
}

export async function register(
  payload: RegisterPayload,
): Promise<LoginResponse> {
  const response = await fetch(`${API_BASE_URL}/api/auth/register`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(payload),
  })

  return parseResponse<LoginResponse>(
    response,
    'Registrasi gagal. Silakan periksa data yang diisi.',
  )
}

export async function getRoles(): Promise<RoleOption[]> {
  const response = await fetch(`${API_BASE_URL}/api/auth/roles`, {
    headers: {
      Accept: 'application/json',
    },
  })

  return parseResponse<RoleOption[]>(
    response,
    'Daftar role tidak dapat dimuat.',
  )
}

export function getApiBaseUrl() {
  return API_BASE_URL
}
