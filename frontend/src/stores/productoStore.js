import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getProductos, getProductoById, crearProducto, removeProducto } from '@/api/productos'

export const useProductoStore = defineStore('producto', () => {
  const error = ref(null)
  const loading = ref(false)
  const productos = ref([])
  const productoActual = ref([])

  async function fetchProductos() {
    loading.value = true
    error.value = null
    try {
      const response = await getProductos()
      productos.value = response.data
    } catch (e) {
      error.value = 'Error al cargar los productos'
    } finally {
      loading.value = false
    }
  }

  async function fetchProductoById(id) {
    loading.value = true
    error.value = null
    try {
      const response = await getProductoById(id)
      productoActual.value = response.data
    } catch (e) {
      error.value = 'Error al cargar el producto'
    } finally {
      loading.value = false
    }
  }

  async function addProducto(data) {
    error.value = null
    try {
      await crearProducto(data)
      await fetchProductos()
    } catch (e) {
      error.value = 'Error al crear el producto'
    }
  }

  async function eliminarProducto(id) {
    error.value = null
    try {
      await removeProducto(id)
      await fetchProductos()
    } catch (e) {
      error.value = 'Error al eliminar el producto'
    }
  }

  return {
    error,
    loading,
    productos,
    productoActual,
    fetchProductos,
    fetchProductoById,
    eliminarProducto,
    addProducto,
  }
})
