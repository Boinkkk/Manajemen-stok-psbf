import { useState } from 'react'
import { LoginPage } from './pages/LoginPage'
import { ProductManagementPage } from './pages/ProductManagementPage'
import type { SessionUser } from './lib/product'

function App() {
  const [token, setToken] = useState(() => localStorage.getItem('auth_token'))
  const [user, setUser] = useState<SessionUser | null>(() => {
    const raw = localStorage.getItem('auth_user')
    if (!raw) {
      return null
    }

    try {
      return JSON.parse(raw) as SessionUser
    } catch {
      return null
    }
  })

  if (!token || !user) {
    return (
      <LoginPage
        onAuthenticated={(session) => {
          setToken(session.token)
          setUser(session.user)
        }}
      />
    )
  }

  return (
    <ProductManagementPage
      token={token}
      user={user}
      onLogout={() => {
        localStorage.removeItem('auth_token')
        localStorage.removeItem('auth_user')
        setToken(null)
        setUser(null)
      }}
    />
  )
}

export default App
