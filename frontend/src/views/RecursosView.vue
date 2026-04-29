<template>
  <div>
    <h2 class="fw-bold mb-4">Recursos</h2>

    <p v-if="store.error" class="alert alert-danger">{{ store.error }}</p>
    <p v-if="store.loading" class="text-muted">Cargando...</p>

    <div v-else class="row g-3 mb-5">
      <div
        v-for="recurso in store.recursos"
        :key="recurso.id"
        class="col-12 col-sm-6 col-md-4 col-lg-3"
      >
        <div
          class="card h-100 shadow-sm"
          :class="recurso.estado === 'LIBRE' ? 'border-success' : 'border-danger'"
        >
          <div
            class="card-header fw-bold"
            :class="recurso.estado === 'LIBRE' ? 'text-success' : 'text-danger'"
          >
            <i class="bi bi-circle-fill me-2" style="font-size: 0.6rem"></i>
            {{ recurso.nombre }}
          </div>

          <div class="card-body d-flex flex-column gap-2">
            <p class="mb-0 small text-muted">Tipo: {{ recurso.tipo }}</p>
            <p class="mb-0">
              Estado:
              <span class="badge" :class="recurso.estado === 'LIBRE' ? 'bg-success' : 'bg-danger'">
                {{ recurso.estado }}
              </span>
            </p>
            <p class="mb-0 fw-bold">
              ${{ recurso.precioPorHora }}<span class="text-muted fw-normal small">/hora</span>
            </p>

            <!-- Form actualizar precio -->
            <div v-if="mostrarFormActualizarPrecio[recurso.id]" class="d-flex gap-1 mt-1">
              <input
                v-model.number="nuevosPrecio[recurso.id]"
                type="number"
                class="form-control form-control-sm"
                placeholder="Nuevo precio"
              />
              <button class="btn btn-primary btn-sm" @click="cambiarPrecio(recurso.id)">
                <i class="bi bi-check-lg"></i>
              </button>
            </div>
          </div>

          <div class="card-footer d-flex flex-column gap-2">
            <button
              v-if="!getSesionDeRecurso(recurso.id)"
              class="btn btn-success btn-sm w-100"
              @click="iniciarJuego(recurso.id)"
            >
              <i class="bi bi-play-fill me-1"></i> Iniciar juego
            </button>
            <button
              v-else
              class="btn btn-warning btn-sm w-100"
              @click="verSesion(getSesionDeRecurso(recurso.id).id)"
            >
              <i class="bi bi-eye me-1"></i> Ver sesión en curso
            </button>

            <div class="d-flex gap-2">
              <button
                class="btn btn-outline-primary btn-sm flex-grow-1"
                @click="toggleForm(recurso.id)"
              >
                <i class="bi bi-currency-dollar me-1"></i>
                {{ mostrarFormActualizarPrecio[recurso.id] ? 'Cancelar' : 'Precio' }}
              </button>
              <button class="btn btn-outline-danger btn-sm" @click="eliminar(recurso.id)">
                <i class="bi bi-trash"></i>
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Formulario crear recurso -->
    <div class="card shadow-sm" style="max-width: 400px">
      <div class="card-header fw-bold">Agregar recurso</div>
      <div class="card-body">
        <form @submit.prevent="crear" class="d-flex flex-column gap-3">
          <input v-model="form.nombre" class="form-control" placeholder="Nombre" required />
          <select v-model="form.tipo" class="form-select" required>
            <option value="" disabled>Selecciona un tipo</option>
            <option value="BILLAR">Mesa de billar</option>
            <option value="BOLIRANA">Bolirana</option>
          </select>
          <input
            v-model="form.precioPorHora"
            class="form-control"
            placeholder="Precio por hora"
            type="number"
            required
          />
          <button type="submit" class="btn btn-success">
            <i class="bi bi-plus-lg me-1"></i> Crear recurso
          </button>
          <p v-if="store.errorFormulario" class="text-danger small mb-0">
            {{ store.errorFormulario }}
          </p>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { onMounted, reactive } from 'vue'
import { useRecursoStore } from '@/stores/recursoStrore'
import { useSesionStore } from '@/stores/sesionStore'
import { useRouter } from 'vue-router'
import { computed } from 'vue'

const store = useRecursoStore()
const sesion = useSesionStore()
const router = useRouter()

//Formulario reactivo
const form = reactive({
  nombre: '',
  tipo: '',
  precioPorHora: '',
})

//Al montar el componente, cargar los recursos
onMounted(() => {
  store.fetchRecursos()
  sesion.fetchSesionesActivas()
  console.log('recursos:', store.recursos)
  console.log('sesiones: ', sesion.sesionesActivas)
})

const getSesionDeRecurso = computed(() => {
  return (recursoId) => {
    return sesion.sesionesActivas.find((s) => s.recurso.id === recursoId)
  }
})

const nuevosPrecio = reactive({})

const mostrarFormActualizarPrecio = reactive({})

async function crear() {
  await store.addRecurso({ ...form })
  // Limpiar el formulario
  if (store.errorFormulario) {
    return
  }
  form.nombre = ''
  form.tipo = ''
  form.precioPorHora = ''
}

async function eliminar(id) {
  const confirmado = confirm('Estas seguro de que deseas eliminar este recurso?')
  if (!confirmado) return
  await store.removeRecurso(id)
}

async function cambiarPrecio(id) {
  const precio = nuevosPrecio[id]
  if (!precio || precio <= 0) return
  await store.updatePrice(id, precio)
  nuevosPrecio[id] = null
  mostrarFormActualizarPrecio[id] = false
}

async function iniciarJuego(id) {
  const response = await sesion.comenzarSesion(id)
  router.push({ name: 'sesion-detalle', params: { id: response.id } })
}

async function verSesion(id) {
  router.push({ name: 'sesion-detalle', params: { id } })
}

function toggleForm(id) {
  mostrarFormActualizarPrecio[id] = !mostrarFormActualizarPrecio[id]
}
</script>

<style scoped>
.card {
  transition: transform 0.1s;
}
.card:hover {
  transform: translateY(-2px);
}
</style>
