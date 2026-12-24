import { configureStore, createSlice } from '@reduxjs/toolkit'

const saved = JSON.parse(localStorage.getItem('user') || 'null')

const authSlice = createSlice({
  name: 'auth',
  initialState: { user: saved },
  reducers: {
    loggedIn(state, action) {
      state.user = action.payload
      localStorage.setItem('user', JSON.stringify(action.payload))
      localStorage.setItem('token', action.payload.token)
    },
    loggedOut(state) {
      state.user = null
      localStorage.removeItem('user')
      localStorage.removeItem('token')
    }
  }
})

export const { loggedIn, loggedOut } = authSlice.actions
export default configureStore({ reducer: { auth: authSlice.reducer } })
