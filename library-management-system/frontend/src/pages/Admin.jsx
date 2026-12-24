import { useEffect,useState } from 'react'
import api from '../api'

export default function Admin(){
  const [stats,setStats]=useState({})
  const [books,setBooks]=useState([])
  const [form,setForm]=useState({title:'',author:'',isbn:'',description:'',totalCopies:1,availableCopies:1})
  const load=async()=>{
    setStats((await api.get('/admin/stats')).data)
    setBooks((await api.get('/admin/books')).data)
  }
  useEffect(()=>{load()},[])
  const add=async e=>{
    e.preventDefault()
    await api.post('/admin/books',{...form,totalCopies:Number(form.totalCopies),availableCopies:Number(form.totalCopies)})
    setForm({title:'',author:'',isbn:'',description:'',totalCopies:1,availableCopies:1})
    load()
  }
  const del=async id=>{ await api.delete(`/admin/books/${id}`); load() }

  return <div className="space-y-8">
    <h1 className="text-2xl font-bold">Admin dashboard</h1>
    <div className="grid gap-3 sm:grid-cols-3 lg:grid-cols-6">
      {Object.entries(stats).map(([k,v])=><div className="card" key={k}><p className="text-sm text-slate-500">{k}</p><p className="text-2xl font-bold">{v}</p></div>)}
    </div>
    <form onSubmit={add} className="card grid gap-3 md:grid-cols-2">
      <h2 className="text-xl font-semibold md:col-span-2">Add book</h2>
      <input className="input" placeholder="Title" value={form.title} onChange={e=>setForm({...form,title:e.target.value})}/>
      <input className="input" placeholder="Author" value={form.author} onChange={e=>setForm({...form,author:e.target.value})}/>
      <input className="input" placeholder="ISBN" value={form.isbn} onChange={e=>setForm({...form,isbn:e.target.value})}/>
      <input className="input" type="number" min="1" placeholder="Copies" value={form.totalCopies} onChange={e=>setForm({...form,totalCopies:e.target.value})}/>
      <textarea className="input md:col-span-2" placeholder="Description" value={form.description} onChange={e=>setForm({...form,description:e.target.value})}/>
      <button className="btn md:col-span-2">Add book</button>
    </form>
    <div className="space-y-2">
      {books.map(b=><div className="card flex items-center justify-between" key={b.id}>
        <span>{b.title} — {b.author}</span>
        <button className="rounded-lg border px-3 py-2" onClick={()=>del(b.id)}>Delete</button>
      </div>)}
    </div>
  </div>
}
