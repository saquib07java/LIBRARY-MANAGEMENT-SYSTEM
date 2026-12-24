import { useEffect, useState } from 'react'
import { useSelector } from 'react-redux'
import api from '../api'

export default function Home() {
  const [books,setBooks]=useState([])
  const [q,setQ]=useState('')
  const user=useSelector(s=>s.auth.user)
  const load=async()=>setBooks((await api.get('/books',{params:{q}})).data)
  useEffect(()=>{ load() },[])

  const action=async (type,id)=>{
    try{
      if(!user) return alert('Please login first')
      if(type==='borrow') await api.post(`/loans/borrow/${id}`)
      if(type==='reserve') await api.post(`/reservations/${id}`)
      if(type==='wish') await api.post(`/wishlist/${id}`)
      alert('Done')
      load()
    }catch(e){ alert(e.response?.data?.error || 'Request failed') }
  }

  return <>
    <div className="mb-6 flex gap-2">
      <input className="input" value={q} onChange={e=>setQ(e.target.value)} placeholder="Search title or author"/>
      <button className="btn" onClick={load}>Search</button>
    </div>
    <div className="grid gap-5 md:grid-cols-2 lg:grid-cols-3">
      {books.map(b=><article className="card" key={b.id}>
        <h2 className="text-xl font-semibold">{b.title}</h2>
        <p className="text-slate-600">{b.author}</p>
        <p className="my-3 text-sm">{b.description}</p>
        <p className="text-sm">Available: {b.availableCopies}/{b.totalCopies}</p>
        <div className="mt-4 flex flex-wrap gap-2">
          {b.availableCopies>0
            ? <button className="btn" onClick={()=>action('borrow',b.id)}>Borrow</button>
            : <button className="btn" onClick={()=>action('reserve',b.id)}>Reserve</button>}
          <button className="rounded-lg border px-3 py-2" onClick={()=>action('wish',b.id)}>Wishlist</button>
        </div>
      </article>)}
    </div>
  </>
}
