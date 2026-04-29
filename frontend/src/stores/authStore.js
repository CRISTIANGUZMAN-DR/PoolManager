import { defineStore } from 'pinia'
import { ref } from 'vue'
import api from '@/api/axios'

export const useAuthStore = defineStore('auth', () => {
  const token = ref(localStorage.getItem('token') || null)
  const username = ref(localStorage.getItem('username') || null)

  async function login(credentials) {
    console.log(credentials)
    const response = await api.post('/users/login', credentials)
    token.value = response.data.token
    username.value = credentials.name
    localStorage.setItem('token', token.value)
    localStorage.setItem('username', username.value)
  }

  function logout() {
    token.value = null
    username.value = null
    localStorage.removeItem('token')
    localStorage.removeItem('username')
  }

  const isAuthenticated = () => !!token.value

  return { token, username, login, logout, isAuthenticated }
})
