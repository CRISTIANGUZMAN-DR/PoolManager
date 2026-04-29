import api from './axios'

export const getRecursos = () => api.get('/recursos')
export const getRecursoById = (id) => api.get(`/recursos/${id}`)
export const createRecurso = (data) => api.post('/recursos', data)
export const deleteRecurso = (id) => api.delete(`/recursos/${id}`)
export const changePrice = (id, price) =>
  api.patch(`/recursos/${id}`, null, {
    params: { price },
  })
export const filterRecursos = (params) => api.get('/recursos/filter', { params })
