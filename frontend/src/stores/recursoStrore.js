import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getRecursos, createRecurso, deleteRecurso, changePrice } from '@/api/recursos'

export const useRecursoStore = defineStore('recurso', () => {
  //Definimos el estado inicial
  const recursos = ref([])
  const loading = ref(false)
  const error = ref(null)
  const errorFormulario = ref(null)

  //Acciones
  async function fetchRecursos() {
    loading.value = true
    error.value = null
    try {
      const response = await getRecursos()
      recursos.value = response.data
    } catch (e) {
      error.value = 'Error al cargar los recursos'
    } finally {
      loading.value = false
    }
  }

  async function addRecurso(data) {
    error.value = null
    try {
      await createRecurso(data)
      await fetchRecursos()
    } catch (e) {
      console.log('error capturado:', e.response?.data)
      errorFormulario.value = e.response?.data?.message || 'Error al crear el recurso'
    }
  }

  async function removeRecurso(id) {
    error.value = null
    try {
      await deleteRecurso(id)
      await fetchRecursos()
    } catch (e) {
      error.value = 'Error al eliminar el recurso'
    }
  }

  async function updatePrice(id, price) {
    error.value = null
    try {
      await changePrice(id, price)
      await fetchRecursos()
    } catch (e) {
      error.value = 'Error al actualizar el precio'
    }
  }

  return {
    recursos,
    loading,
    error,
    errorFormulario,
    fetchRecursos,
    addRecurso,
    removeRecurso,
    updatePrice,
  }
})
