import { useState } from 'react'
import { useDispatch } from 'react-redux'
import { useNavigate } from 'react-router-dom'
import api from '../api'
import { loggedIn } from '../store'

export default function Register() {
  const [form,setForm] = useState({name:'',email:'',password:''})
  const [error,setError] = useState('')
  const dispatch=useDispatch(), nav=useNavigate()

  const submit=async e=>{
    e.preventDefault()
    try {
      const {data}=await api.post('/auth/register', form)
      dispatch(loggedIn(data)); nav('/')
    } catch(e){ setError(typeof e.response?.data === 'string' ? e.response.data : 'Registration failed') }
  }

  return <form onSubmit={submit} className="card mx-auto max-w-md space-y-4">
    <h1 className="text-2xl font-bold">Create account</h1>
    {error && <p className="text-red-600">{error}</p>}
    <input className="input" placeholder="Name" onChange={e=>setForm({...form,name:e.target.value})}/>
    <input className="input" placeholder="Email" onChange={e=>setForm({...form,email:e.target.value})}/>
    <input className="input" type="password" placeholder="Password" onChange={e=>setForm({...form,password:e.target.value})}/>
    <button className="btn w-full">Register</button>
  </form>
}
