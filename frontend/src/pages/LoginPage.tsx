import { useEffect, useState } from 'react'
import type { FormEvent } from 'react'
import {
  getRoles,
  login,
  register,
  type LoginResponse,
  type RoleOption,
} from '../lib/auth'

type AuthMode = 'login' | 'register'

type LoginFormState = {
  username: string
  password: string
}

type RegisterFormState = {
  namaLengkap: string
  username: string
  email: string
  password: string
  confirmPassword: string
  roleName: string
}

const loginInitialState: LoginFormState = {
  username: '',
  password: '',
}

const registerInitialState: RegisterFormState = {
  namaLengkap: '',
  username: '',
  email: '',
  password: '',
  confirmPassword: '',
  roleName: '',
}

type LoginPageProps = {
  onAuthenticated?: (session: LoginResponse) => void
}

export function LoginPage({ onAuthenticated }: LoginPageProps) {
  const [mode, setMode] = useState<AuthMode>('login')
  const [loginForm, setLoginForm] = useState<LoginFormState>(loginInitialState)
  const [registerForm, setRegisterForm] = useState<RegisterFormState>(
    registerInitialState,
  )
  const [loginErrors, setLoginErrors] = useState<Partial<LoginFormState>>({})
  const [registerErrors, setRegisterErrors] = useState<
    Partial<RegisterFormState>
  >({})
  const [serverError, setServerError] = useState('')
  const [isSubmitting, setIsSubmitting] = useState(false)
  const [session, setSession] = useState<LoginResponse | null>(null)
  const [roles, setRoles] = useState<RoleOption[]>([])
  const [isLoadingRoles, setIsLoadingRoles] = useState(true)

  useEffect(() => {
    let isMounted = true

    const loadRoles = async () => {
      try {
        const roleOptions = await getRoles()

        if (!isMounted) {
          return
        }

        setRoles(roleOptions)
        setRegisterForm((current) => ({
          ...current,
          roleName: current.roleName || roleOptions[0]?.namaRole || '',
        }))
      } catch (error) {
        if (!isMounted) {
          return
        }

        setServerError(
          error instanceof Error
            ? error.message
            : 'Daftar role tidak dapat dimuat.',
        )
      } finally {
        if (isMounted) {
          setIsLoadingRoles(false)
        }
      }
    }

    loadRoles()

    return () => {
      isMounted = false
    }
  }, [])

  const saveSession = (result: LoginResponse) => {
    localStorage.setItem('auth_token', result.token)
    localStorage.setItem('auth_user', JSON.stringify(result.user))
    setSession(result)
    onAuthenticated?.(result)
  }

  const handleLoginSubmit = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault()

    const nextErrors: Partial<LoginFormState> = {}

    if (!loginForm.username.trim()) {
      nextErrors.username = 'Username wajib diisi'
    }

    if (!loginForm.password.trim()) {
      nextErrors.password = 'Password wajib diisi'
    }

    setLoginErrors(nextErrors)
    setServerError('')

    if (Object.keys(nextErrors).length > 0) {
      return
    }

    setIsSubmitting(true)

    try {
      const result = await login({
        username: loginForm.username.trim(),
        password: loginForm.password,
      })

      saveSession(result)
    } catch (error) {
      setSession(null)
      setServerError(
        error instanceof Error
          ? error.message
          : 'Terjadi kesalahan saat menghubungi server.',
      )
    } finally {
      setIsSubmitting(false)
    }
  }

  const handleRegisterSubmit = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault()

    const nextErrors: Partial<RegisterFormState> = {}

    if (!registerForm.namaLengkap.trim()) {
      nextErrors.namaLengkap = 'Nama lengkap wajib diisi'
    }

    if (!registerForm.username.trim()) {
      nextErrors.username = 'Username wajib diisi'
    }

    if (!registerForm.email.trim()) {
      nextErrors.email = 'Email wajib diisi'
    }

    if (!registerForm.password.trim()) {
      nextErrors.password = 'Password wajib diisi'
    } else if (registerForm.password.length < 8) {
      nextErrors.password = 'Password minimal 8 karakter'
    }

    if (!registerForm.confirmPassword.trim()) {
      nextErrors.confirmPassword = 'Konfirmasi password wajib diisi'
    } else if (registerForm.confirmPassword !== registerForm.password) {
      nextErrors.confirmPassword = 'Konfirmasi password tidak cocok'
    }

    if (!registerForm.roleName) {
      nextErrors.roleName = 'Role wajib dipilih'
    }

    setRegisterErrors(nextErrors)
    setServerError('')

    if (Object.keys(nextErrors).length > 0) {
      return
    }

    setIsSubmitting(true)

    try {
      const result = await register({
        namaLengkap: registerForm.namaLengkap.trim(),
        username: registerForm.username.trim(),
        email: registerForm.email.trim(),
        password: registerForm.password,
        roleName: registerForm.roleName,
      })

      saveSession(result)
      setRegisterForm(registerInitialState)
    } catch (error) {
      setSession(null)
      setServerError(
        error instanceof Error
          ? error.message
          : 'Terjadi kesalahan saat menghubungi server.',
      )
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <main className="relative isolate min-h-screen overflow-hidden px-4 py-8 text-ink-900 sm:px-6 lg:px-8">
      <div className="absolute inset-0 -z-10 bg-[radial-gradient(circle_at_top,_rgba(200,143,44,0.14),_transparent_24%),radial-gradient(circle_at_bottom_right,_rgba(31,143,102,0.12),_transparent_20%)]" />

      <div className="mx-auto grid min-h-[calc(100vh-4rem)] max-w-7xl items-center gap-8 lg:grid-cols-[1.08fr_0.92fr]">
        <section className="relative overflow-hidden rounded-[2rem] border border-white/60 bg-white/72 p-8 shadow-[0_30px_80px_rgba(23,33,43,0.12)] backdrop-blur xl:p-12">
          <div className="absolute right-0 top-0 h-40 w-40 rounded-full bg-gold-400/15 blur-3xl" />
          <div className="absolute bottom-0 left-0 h-40 w-40 rounded-full bg-emerald-500/10 blur-3xl" />

          <div className="relative">
            <p className="mb-4 inline-flex rounded-full border border-gold-500/20 bg-gold-500/10 px-3 py-1 text-xs font-semibold uppercase tracking-[0.24em] text-gold-500">
              Sistem Manajemen Stok
            </p>
            <h1 className="max-w-xl font-serif text-5xl leading-none text-ink-950 sm:text-6xl">
              Registrasi akun dan akses aman dalam satu layar.
            </h1>
            <p className="mt-6 max-w-2xl text-base leading-7 text-ink-700 sm:text-lg">
              Pengguna baru dapat membuat akun dengan role yang tersedia, lalu
              langsung mendapatkan JWT untuk masuk ke alur kerja stok dan
              distribusi.
            </p>

            <div className="mt-10 grid gap-4 sm:grid-cols-3">
              {[
                ['BCrypt', 'Password disimpan dalam bentuk hash aman.'],
                ['JWT', 'Registrasi berhasil langsung menghasilkan token.'],
                ['Roles', 'Administrator, Staf Gudang, dan Manajer tersedia.'],
              ].map(([title, description]) => (
                <div
                  key={title}
                  className="rounded-2xl border border-ink-900/10 bg-sand-50/80 p-4"
                >
                  <p className="text-sm font-semibold uppercase tracking-[0.2em] text-ink-700">
                    {title}
                  </p>
                  <p className="mt-2 text-sm leading-6 text-ink-700">
                    {description}
                  </p>
                </div>
              ))}
            </div>
          </div>
        </section>

        <section className="rounded-[2rem] border border-ink-900/10 bg-ink-950 px-6 py-8 text-white shadow-[0_30px_80px_rgba(15,23,32,0.28)] sm:px-8 xl:px-10">
          <div className="mb-8 flex items-center justify-between gap-4">
            <div>
              <p className="text-sm uppercase tracking-[0.28em] text-white/55">
                Auth Center
              </p>
              <h2 className="mt-2 text-3xl font-semibold">
                {mode === 'login' ? 'Masuk ke sistem' : 'Buat akun baru'}
              </h2>
            </div>
            <div className="rounded-full border border-white/10 bg-white/5 px-3 py-2 text-xs text-white/70">
              JWT + RBAC
            </div>
          </div>

          <div className="mb-6 grid grid-cols-2 rounded-2xl border border-white/10 bg-white/5 p-1">
            <button
              type="button"
              onClick={() => {
                setMode('login')
                setServerError('')
              }}
              className={`rounded-xl px-4 py-3 text-sm font-semibold transition ${
                mode === 'login'
                  ? 'bg-gold-500 text-ink-950'
                  : 'text-white/70 hover:bg-white/5'
              }`}
            >
              Login
            </button>
            <button
              type="button"
              onClick={() => {
                setMode('register')
                setServerError('')
              }}
              className={`rounded-xl px-4 py-3 text-sm font-semibold transition ${
                mode === 'register'
                  ? 'bg-gold-500 text-ink-950'
                  : 'text-white/70 hover:bg-white/5'
              }`}
            >
              Registrasi
            </button>
          </div>

          {serverError ? (
            <div className="mb-5 rounded-2xl border border-rose-400/20 bg-rose-400/10 px-4 py-3 text-sm text-rose-100">
              {serverError}
            </div>
          ) : null}

          {session ? (
            <div className="mb-5 rounded-2xl border border-emerald-400/20 bg-emerald-400/10 px-4 py-3 text-sm text-emerald-100">
              Autentikasi berhasil untuk <strong>{session.user.namaLengkap}</strong>{' '}
              dengan role <strong>{session.user.role}</strong>.
            </div>
          ) : null}

          {mode === 'login' ? (
            <form className="space-y-5" onSubmit={handleLoginSubmit}>
              <AuthField
                id="login-username"
                label="Username"
                value={loginForm.username}
                placeholder="Masukkan username"
                onChange={(value) =>
                  setLoginForm((current) => ({ ...current, username: value }))
                }
                error={loginErrors.username}
              />

              <AuthField
                id="login-password"
                label="Password"
                type="password"
                value={loginForm.password}
                placeholder="Masukkan password"
                onChange={(value) =>
                  setLoginForm((current) => ({ ...current, password: value }))
                }
                error={loginErrors.password}
              />

              <button
                type="submit"
                disabled={isSubmitting}
                className="inline-flex w-full items-center justify-center rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 transition hover:bg-gold-400 disabled:cursor-not-allowed disabled:opacity-70"
              >
                {isSubmitting ? 'Memproses login...' : 'Masuk'}
              </button>
            </form>
          ) : (
            <form className="space-y-5" onSubmit={handleRegisterSubmit}>
              <AuthField
                id="register-nama"
                label="Nama Lengkap"
                value={registerForm.namaLengkap}
                placeholder="Masukkan nama lengkap"
                onChange={(value) =>
                  setRegisterForm((current) => ({
                    ...current,
                    namaLengkap: value,
                  }))
                }
                error={registerErrors.namaLengkap}
              />

              <AuthField
                id="register-username"
                label="Username"
                value={registerForm.username}
                placeholder="Buat username"
                onChange={(value) =>
                  setRegisterForm((current) => ({ ...current, username: value }))
                }
                error={registerErrors.username}
              />

              <AuthField
                id="register-email"
                label="Email"
                type="email"
                value={registerForm.email}
                placeholder="Masukkan email aktif"
                onChange={(value) =>
                  setRegisterForm((current) => ({ ...current, email: value }))
                }
                error={registerErrors.email}
              />

              <div>
                <label
                  className="mb-2 block text-sm font-medium text-white/80"
                  htmlFor="register-role"
                >
                  Role
                </label>
                <select
                  id="register-role"
                  value={registerForm.roleName}
                  onChange={(event) =>
                    setRegisterForm((current) => ({
                      ...current,
                      roleName: event.target.value,
                    }))
                  }
                  disabled={isLoadingRoles}
                  className="w-full rounded-2xl border border-white/10 bg-white/6 px-4 py-3 text-base text-white outline-none transition focus:border-gold-400 focus:bg-white/10 disabled:cursor-not-allowed disabled:opacity-70"
                >
                  {isLoadingRoles ? (
                    <option>Memuat role...</option>
                  ) : null}
                  {!isLoadingRoles && roles.length === 0 ? (
                    <option value="">Role tidak tersedia</option>
                  ) : null}
                  {roles.map((role) => (
                    <option key={role.id} value={role.namaRole} className="text-ink-950">
                      {role.namaRole}
                    </option>
                  ))}
                </select>
                {registerErrors.roleName ? (
                  <p className="mt-2 text-sm text-amber-300">
                    {registerErrors.roleName}
                  </p>
                ) : null}
              </div>

              <AuthField
                id="register-password"
                label="Password"
                type="password"
                value={registerForm.password}
                placeholder="Minimal 8 karakter"
                onChange={(value) =>
                  setRegisterForm((current) => ({ ...current, password: value }))
                }
                error={registerErrors.password}
              />

              <AuthField
                id="register-confirm-password"
                label="Konfirmasi Password"
                type="password"
                value={registerForm.confirmPassword}
                placeholder="Ulangi password"
                onChange={(value) =>
                  setRegisterForm((current) => ({
                    ...current,
                    confirmPassword: value,
                  }))
                }
                error={registerErrors.confirmPassword}
              />

              <button
                type="submit"
                disabled={isSubmitting || isLoadingRoles || roles.length === 0}
                className="inline-flex w-full items-center justify-center rounded-2xl bg-gold-500 px-4 py-3 text-sm font-semibold text-ink-950 transition hover:bg-gold-400 disabled:cursor-not-allowed disabled:opacity-70"
              >
                {isSubmitting ? 'Mendaftarkan akun...' : 'Buat akun'}
              </button>
            </form>
          )}

          <div className="mt-8 rounded-[1.5rem] border border-white/10 bg-white/5 p-5">
            <p className="text-xs uppercase tracking-[0.24em] text-white/45">
              API Target
            </p>
            <p className="mt-2 font-mono text-sm text-white/80">
              {import.meta.env.VITE_API_BASE_URL || 'http://localhost:8081'}
              {mode === 'login' ? '/api/auth/login' : '/api/auth/register'}
            </p>
            <p className="mt-4 text-sm leading-6 text-white/65">
              Role diambil langsung dari backend agar frontend tetap sinkron
              dengan data pada tabel
              <span className="mx-1 rounded bg-white/10 px-2 py-1 font-mono text-xs text-white">
                role
              </span>
              dan token JWT disimpan ke local storage setelah autentikasi sukses.
            </p>
          </div>
        </section>
      </div>
    </main>
  )
}

type AuthFieldProps = {
  id: string
  label: string
  value: string
  placeholder: string
  error?: string
  type?: 'text' | 'email' | 'password'
  onChange: (value: string) => void
}

function AuthField({
  id,
  label,
  value,
  placeholder,
  error,
  type = 'text',
  onChange,
}: AuthFieldProps) {
  return (
    <div>
      <label className="mb-2 block text-sm font-medium text-white/80" htmlFor={id}>
        {label}
      </label>
      <input
        id={id}
        type={type}
        autoComplete="off"
        value={value}
        onChange={(event) => onChange(event.target.value)}
        className="w-full rounded-2xl border border-white/10 bg-white/6 px-4 py-3 text-base text-white outline-none transition placeholder:text-white/35 focus:border-gold-400 focus:bg-white/10"
        placeholder={placeholder}
      />
      {error ? <p className="mt-2 text-sm text-amber-300">{error}</p> : null}
    </div>
  )
}
