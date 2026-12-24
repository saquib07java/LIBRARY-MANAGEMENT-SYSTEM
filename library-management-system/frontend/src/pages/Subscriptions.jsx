import { useEffect,useState } from 'react'
import { useSelector } from 'react-redux'
import api from '../api'

export default function Subscriptions(){
  const [plans,setPlans]=useState([])
  const user=useSelector(s=>s.auth.user)
  useEffect(()=>{ api.get('/subscriptions/plans').then(r=>setPlans(r.data)) },[])
  const subscribe=async id=>{
    if(!user) return alert('Login first')
    try{await api.post(`/subscriptions/${id}`); alert('Plan activated in development mode')}
    catch(e){alert(e.response?.data?.error || 'Failed')}
  }
  return <div>
    <h1 className="mb-5 text-2xl font-bold">Membership plans</h1>
    <div className="grid gap-5 md:grid-cols-2">
      {plans.map(p=><div className="card" key={p.id}>
        <h2 className="text-xl font-semibold">{p.name}</h2>
        <p>{p.durationDays} days · up to {p.maxActiveLoans} active loans</p>
        <p className="my-3 text-2xl font-bold">₹{p.price}</p>
        <button className="btn" onClick={()=>subscribe(p.id)}>Choose plan</button>
      </div>)}
    </div>
  </div>
}
