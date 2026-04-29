import { defineStore } from 'pinia'
import { ref } from 'vue'
import {
  getSesiones,
  getSesionesActivas,
  getSesionById,
  createSesion,
  finalizarSesion,
  deleteSesion,
} from '@/api/sesiones'

export const useSesionStore = defineStore('sesion', () => {
  const sesiones = ref([])
  const sesionesActivas = ref([])
  const sesionActual = ref(null)
  const loading = ref(false)
  const error = ref(null)

  async function fetchSesiones() {
    loading.value = true
    error.value = null
    try {
      const response = await getSesiones()
      sesiones.value = response.data
    } catch (e) {
      error.value = 'Error al cargar las sesiones'
    } finally {
      loading.value = false
    }
  }

  async function fetchSesionesActivas() {
    loading.value = true
    error.value = null
    try {
      const response = await getSesionesActivas()
      sesionesActivas.value = response.data
    } catch (e) {
      error.value = 'Error al cargar las sesiones activas'
    } finally {
      loading.value = false
    }
  }

  async function fetchSesionById(id) {
    loading.value = true
    try {
      const response = await getSesionById(id)
      sesionActual.value = response.data
    } catch (e) {
      error.value = 'Error al cargar la sesion'
    } finally {
      loading.value = false
    }
  }

  async function comenzarSesion(recursoId) {
    error.value = null
    try {
      const response = await createSesion({ recursoId })
      return response.data
    } catch (e) {
      error.value = 'Error al comenzar la partida'
    }
  }

  async function terminarSesion(id) {
    error.value = null
    try {
      await finalizarSesion(id)
      await fetchSesionesActivas()
    } catch (e) {
      error.value = 'Error al finalizar la sesion'
    }
  }

  async function removeSesion(id) {
    error.value = null
    try {
      await deleteSesion(id)
      await fetchSesiones()
    } catch (error) {
      error.value = 'Error al eliminar la sesion'
    }
  }

  return {
    sesiones,
    sesionesActivas,
    sesionActual,
    loading,
    error,
    fetchSesiones,
    fetchSesionesActivas,
    fetchSesionById,
    comenzarSesion,
    terminarSesion,
    removeSesion,
  }
})
