import { useState } from 'react'
import { useDispatch } from 'react-redux'
import { useNavigate } from 'react-router-dom'
import api from '../api'
import { loggedIn } from '../store'

export default function Login() {
  const [form,setForm] = useState({email:'',password:''})
  const [error,setError] = useState('')
  const dispatch = useDispatch(), nav = useNavigate()

  const submit = async e => {
    e.preventDefault()
    try {
      const {data} = await api.post('/auth/login', form)
      dispatch(loggedIn(data)); nav('/')
    } catch (e) { setError(e.response?.data?.error || 'Login failed') }
  }

  return <form onSubmit={submit} className="card mx-auto max-w-md space-y-4">
    <h1 className="text-2xl font-bold">Login</h1>
    {error && <p className="text-red-600">{error}</p>}
    <input className="input" placeholder="Email" value={form.email} onChange={e=>setForm({...form,email:e.target.value})}/>
    <input className="input" type="password" placeholder="Password" value={form.password} onChange={e=>setForm({...form,password:e.target.value})}/>
    <button className="btn w-full">Login</button>
  </form>
}
