import api from './axios'

export const getProductos = () => api.get('/products')
export const getProductoById = (id) => api.get(`/products/${id}`)
export const removeProducto = (id) => api.delete(`/products/${id}`)
export const crearProducto = (data) => api.post('/products', data)
