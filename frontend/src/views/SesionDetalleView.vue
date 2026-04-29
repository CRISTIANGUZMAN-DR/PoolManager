<template>
  <div v-if="store.sesionActual">
    <button class="btn btn-link ps-0 mb-3" @click="router.back()">
      <i class="bi bi-arrow-left me-1"></i> Volver
    </button>

    <h2 class="fw-bold mb-4">Sesión #{{ store.sesionActual.id }}</h2>

    <!-- Info de la sesión -->
    <div class="card shadow-sm mb-4">
      <div class="card-body">
        <div class="row g-3">
          <div class="col-6">
            <p class="text-muted mb-1 small">Recurso</p>
            <p class="fw-bold mb-0">{{ store.sesionActual.recurso.nombre }}</p>
          </div>
          <div class="col-6">
            <p class="text-muted mb-1 small">Estado</p>
            <span
              class="badge"
              :class="store.sesionActual.estado === 'INICIADA' ? 'bg-success' : 'bg-secondary'"
            >
              {{ store.sesionActual.estado }}
            </span>
          </div>
          <div class="col-6">
            <p class="text-muted mb-1 small">Inicio</p>
            <p class="mb-0">{{ formatFecha(store.sesionActual.horaInicio) }}</p>
          </div>
          <div class="col-6">
            <p class="text-muted mb-1 small">Fin</p>
            <p class="mb-0">
              {{ store.sesionActual.horaFin ? formatFecha(store.sesionActual.horaFin) : '—' }}
            </p>
          </div>
          <div class="col-12">
            <p class="text-muted mb-1 small">Total</p>
            <p class="fw-bold fs-4 text-success mb-0">${{ store.sesionActual.total }}</p>
          </div>
        </div>
      </div>
    </div>

    <!-- Consumos -->
    <div class="card shadow-sm mb-4">
      <div class="card-header d-flex justify-content-between align-items-center">
        <span class="fw-bold">Consumos</span>
        <button
          v-if="store.sesionActual.estado === 'INICIADA'"
          class="btn btn-success btn-sm"
          @click="agregarConsumo"
        >
          <i class="bi bi-plus-lg me-1"></i>
          {{ boolAddConsumo ? 'Cancelar' : 'Agregar consumo' }}
        </button>
      </div>

      <!-- Formulario agregar consumo -->
      <div
        v-if="boolAddConsumo && store.sesionActual.estado === 'INICIADA'"
        class="card-body border-bottom"
      >
        <form @submit.prevent="nuevoConsumo" class="row g-2 align-items-end">
          <div class="col-12 col-sm-5">
            <label class="form-label small">Producto</label>
            <select v-model="form.producto" class="form-select form-select-sm">
              <option value="" disabled>Selecciona un producto</option>
              <option
                v-for="producto in productosStore.productos"
                :key="producto.id"
                :value="producto.id"
              >
                {{ producto.nombre }}
              </option>
            </select>
          </div>
          <div class="col-12 col-sm-4">
            <label class="form-label small">Cantidad</label>
            <input
              v-model.number="form.cantidad"
              type="number"
              class="form-control form-control-sm"
              placeholder="Cantidad"
              min="1"
              required
            />
          </div>
          <div class="col-12 col-sm-3">
            <button type="submit" class="btn btn-primary btn-sm w-100">Agregar</button>
          </div>
        </form>
        <p v-if="errorFormConsumos" class="text-danger small mt-2 mb-0">
          {{ errorFormConsumos }}
        </p>
      </div>

      <div class="card-body">
        <p v-if="store.sesionActual.consumos.length === 0" class="text-muted mb-0">
          No hay consumos registrados
        </p>
        <ul v-else class="list-group list-group-flush">
          <li
            v-for="consumo in store.sesionActual.consumos"
            :key="consumo.id"
            class="list-group-item d-flex justify-content-between align-items-center px-0"
          >
            <div>
              <p class="mb-0 fw-bold">{{ consumo.product.nombre }}</p>
              <p class="mb-0 small text-muted">Cantidad: {{ consumo.cantidad }}</p>
            </div>
            <span class="badge bg-success">${{ consumo.total }}</span>
          </li>
        </ul>
      </div>
    </div>

    <!-- Botón finalizar -->
    <button
      v-if="store.sesionActual.estado === 'INICIADA'"
      class="btn btn-danger w-100"
      @click="finalizar"
    >
      <i class="bi bi-stop-circle me-2"></i> Finalizar sesión
    </button>
  </div>

  <p v-else-if="store.loading" class="text-muted">Cargando...</p>
  <p v-else class="alert alert-danger">{{ store.error }}</p>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useSesionStore } from '@/stores/sesionStore'
import { useProductoStore } from '@/stores/productoStore'
import { useConsumoStore } from '@/stores/consumoStore'

const store = useSesionStore()
const productosStore = useProductoStore()
const consumosStore = useConsumoStore()
const route = useRoute()
const router = useRouter()
const boolAddConsumo = ref(false)
const id = route.params.id
const errorFormConsumos = ref(null)

const form = reactive({
  cantidad: '',
  producto: '',
})

async function nuevoConsumo() {
  if (!form.producto) {
    errorFormConsumos.value = 'Debe seleccionar un producto'
    return
  }
  const data = {
    sesionId: id,
    productId: form.producto,
    cantidad: form.cantidad,
  }
  await consumosStore.crearConsumo(data)
  await store.fetchSesionById(id)
  form.cantidad = ''
  form.producto = ''
  boolAddConsumo.value = false
  errorFormConsumos.value = null
}

onMounted(() => {
  store.fetchSesionById(id)
  productosStore.fetchProductos()
})

async function finalizar() {
  const confirmado = confirm('¿Finalizar esta sesión?')
  if (!confirmado) return
  await store.terminarSesion(id)
  await store.fetchSesionById(id)
}

function formatFecha(fecha) {
  return new Date(fecha).toLocaleString('es-CO')
}

function agregarConsumo() {
  boolAddConsumo.value = !boolAddConsumo.value
}
</script>
