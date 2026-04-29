import api from './axios'

export const getSesiones = () => api.get('/sessions')
export const getSesionesActivas = () => api.get('sessions/activas')
export const getSesionById = (id) => api.get(`/sessions/${id}`)
export const createSesion = (data) => api.post('/sessions', data)
export const finalizarSesion = (id) => api.patch(`/sessions/${id}/finalizar`)
export const deleteSesion = (id) => api.delete(`sessions/${id}`)
