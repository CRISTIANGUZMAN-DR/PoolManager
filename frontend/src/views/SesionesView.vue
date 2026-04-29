<template>
  <div>
    <h2 class="mb-4 fw-bold">Historial de Sesiones</h2>

    <p v-if="store.error" class="alert alert-danger">{{ store.error }}</p>
    <p v-if="store.loading" class="text-muted">Cargando...</p>

    <div v-else class="row g-3">
      <div
        v-for="sesion in store.sesiones"
        :key="sesion.id"
        class="col-12 col-sm-6 col-md-4 col-lg-3"
      >
        <div
          class="card h-100 shadow-sm"
          :class="sesion.estado === 'INICIADA' ? 'border-success' : 'border-secondary'"
        >
          <div class="card-header fw-bold">
            {{ sesion.recurso.nombre }}
          </div>
          <div class="card-body d-flex flex-column gap-2">
            <p class="mb-0">
              Estado:
              <span
                class="badge"
                :class="sesion.estado === 'INICIADA' ? 'bg-success' : 'bg-secondary'"
              >
                {{ sesion.estado }}
              </span>
            </p>
            <p class="mb-0 small text-muted">Inicio: {{ formatFecha(sesion.horaInicio) }}</p>
            <p class="mb-0 small text-muted">
              Fin: {{ sesion.horaFin ? formatFecha(sesion.horaFin) : '—' }}
            </p>
            <p class="mb-0 fw-bold text-success">${{ sesion.total }}</p>
          </div>
          <div class="card-footer d-flex gap-2">
            <button class="btn btn-primary btn-sm flex-grow-1" @click="verDetalle(sesion.id)">
              <i class="bi bi-eye me-1"></i> Ver
            </button>
            <button class="btn btn-danger btn-sm" @click="eliminar(sesion.id)">
              <i class="bi bi-trash"></i>
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useSesionStore } from '@/stores/sesionStore'

const store = useSesionStore()
const router = useRouter()

onMounted(() => {
  store.fetchSesiones()
})

function verDetalle(id) {
  router.push({ name: 'sesion-detalle', params: { id } })
}

async function eliminar(id) {
  const confirmado = confirm('¿Estás seguro de que deseas eliminar esta sesión?')
  if (!confirmado) return
  await store.removeSesion(id)
}

function formatFecha(fecha) {
  return new Date(fecha).toLocaleString('es-CO')
}
</script>
