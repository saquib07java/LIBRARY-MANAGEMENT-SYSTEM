import { useEffect,useState } from 'react'
import api from '../api'

export default function Wishlist(){
  const [items,setItems]=useState([])
  const load=async()=>setItems((await api.get('/wishlist')).data)
  useEffect(()=>{load()},[])
  const remove=async id=>{await api.delete(`/wishlist/${id}`); load()}
  return <div>
    <h1 className="mb-5 text-2xl font-bold">Wishlist</h1>
    <div className="grid gap-4 md:grid-cols-2">
      {items.map(i=><div className="card" key={i.id}>
        <h2 className="font-semibold">{i.book.title}</h2>
        <p>{i.book.author}</p>
        <button className="mt-3 rounded-lg border px-3 py-2" onClick={()=>remove(i.book.id)}>Remove</button>
      </div>)}
    </div>
  </div>
}
