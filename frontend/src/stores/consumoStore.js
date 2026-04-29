import { defineStore } from 'pinia'
import { ref } from 'vue'
import {
  updateTotalConsumo,
  removeConsumo,
  getConsumos,
  getConsumoById,
  createConsumo,
} from '../api/consumos'

export const useConsumoStore = defineStore('consumo', () => {
  const error = ref(null)
  const loading = ref(false)
  const consumos = ref([])
  const consumoActual = ref(null)

  async function fetchConsumos() {
    error.value = null
    loading.value = true
    try {
      const response = await getConsumos()
      consumos.value = response.data
    } catch (e) {
      error.value = 'Error al cargar los consumos'
    } finally {
      loading.value = false
    }
  }

  async function fetchConsumoById(id) {
    error.value = null
    loading.value = true
    try {
      const response = await getConsumoById(id)
      consumoActual.value = response.data
    } catch (e) {
      error.value = 'Error al cargar el consumo'
    } finally {
      loading.value = false
    }
  }

  async function crearConsumo(data) {
    error.value = null
    try {
      const response = await createConsumo(data)
      await fetchConsumos()
    } catch (e) {
      error.value = e.response?.data?.message || 'Error al crear el consumo'
    }
  }

  async function actualizarTotalConsumo(id) {
    error.value = null
    try {
      const response = await updateTotalConsumo(id)
      consumoActual.value = response.data
    } catch (e) {
      error.value = e.response?.data?.message || 'Error al cargar los consumos'
    }
  }

  return {
    fetchConsumos,
    fetchConsumoById,
    crearConsumo,
    actualizarTotalConsumo,
    updateTotalConsumo,
  }
})
