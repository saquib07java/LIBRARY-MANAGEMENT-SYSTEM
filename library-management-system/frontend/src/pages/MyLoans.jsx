import { useEffect,useState } from 'react'
import api from '../api'

export default function MyLoans(){
  const [rows,setRows]=useState([])
  const load=async()=>setRows((await api.get('/loans/me')).data)
  useEffect(()=>{load()},[])
  const act=async(id,a)=>{
    try{ await api.post(`/loans/${id}/${a}`); load() }
    catch(e){ alert(e.response?.data?.error || 'Action failed') }
  }
  return <div>
    <h1 className="mb-5 text-2xl font-bold">My loans</h1>
    <div className="space-y-4">{rows.map(({loan,outstandingFine})=>
      <div className="card" key={loan.id}>
        <h2 className="font-semibold">{loan.book.title}</h2>
        <p>Due: {loan.dueDate} · Status: {loan.status}</p>
        <p>Outstanding fine: ₹{outstandingFine}</p>
        {loan.status==='ACTIVE' && <div className="mt-3 flex gap-2">
          <button className="btn" onClick={()=>act(loan.id,'renew')}>Renew</button>
          <button className="rounded-lg border px-3 py-2" onClick={()=>act(loan.id,'return')}>Return</button>
        </div>}
      </div>)}</div>
  </div>
}
