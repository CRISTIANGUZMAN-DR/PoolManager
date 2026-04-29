import api from './axios'

const getConsumos = () => api.get('/consumos')
const getConsumoById = (id) => api.get(`/consumos/${id}`)
const createConsumo = (data) => api.post('/consumos', data)
const updateTotalConsumo = (id) => api.patch(`/consumos/${id}/total`)
const removeConsumo = (id) => api.delete(`/consumos/${id}`)

export { getConsumos, getConsumoById, createConsumo, updateTotalConsumo, removeConsumo }
