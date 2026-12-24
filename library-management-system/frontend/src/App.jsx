import { Link, Navigate, Route, Routes } from 'react-router-dom'
import { useDispatch, useSelector } from 'react-redux'
import { loggedOut } from './store'
import Home from './pages/Home'
import Login from './pages/Login'
import Register from './pages/Register'
import MyLoans from './pages/MyLoans'
import Wishlist from './pages/Wishlist'
import Subscriptions from './pages/Subscriptions'
import Admin from './pages/Admin'

function Guard({ children, admin=false }) {
  const user = useSelector(s => s.auth.user)
  if (!user) return <Navigate to="/login" />
  if (admin && user.role !== 'ADMIN') return <Navigate to="/" />
  return children
}

export default function App() {
  const user = useSelector(s => s.auth.user)
  const dispatch = useDispatch()
  return (
    <>
      <header className="border-b bg-white">
        <div className="mx-auto flex max-w-6xl items-center gap-5 px-4 py-4">
          <Link className="font-bold text-xl" to="/">Library</Link>
          <Link to="/">Books</Link>
          {user && <Link to="/loans">My Loans</Link>}
          {user && <Link to="/wishlist">Wishlist</Link>}
          <Link to="/subscriptions">Plans</Link>
          {user?.role === 'ADMIN' && <Link to="/admin">Admin</Link>}
          <div className="ml-auto">
            {user ? (
              <button className="btn" onClick={() => dispatch(loggedOut())}>Logout</button>
            ) : (
              <div className="flex gap-3"><Link to="/login">Login</Link><Link to="/register">Register</Link></div>
            )}
          </div>
        </div>
      </header>
      <main className="mx-auto max-w-6xl px-4 py-8">
        <Routes>
          <Route path="/" element={<Home/>}/>
          <Route path="/login" element={<Login/>}/>
          <Route path="/register" element={<Register/>}/>
          <Route path="/loans" element={<Guard><MyLoans/></Guard>}/>
          <Route path="/wishlist" element={<Guard><Wishlist/></Guard>}/>
          <Route path="/subscriptions" element={<Subscriptions/>}/>
          <Route path="/admin" element={<Guard admin><Admin/></Guard>}/>
        </Routes>
      </main>
    </>
  )
}
