<template>
  <div>
    <h2 class="fw-bold mb-4">Productos</h2>

    <p v-if="store.error" class="alert alert-danger">{{ store.error }}</p>
    <p v-if="store.loading" class="text-muted">Cargando...</p>

    <div v-else class="row g-3 mb-4">
      <div
        v-for="producto in store.productos"
        :key="producto.id"
        class="col-6 col-sm-4 col-md-3 col-lg-2"
      >
        <div class="card h-100 shadow-sm text-center">
          <div class="card-body d-flex flex-column justify-content-center gap-2">
            <i class="bi bi-box-seam text-primary" style="font-size: 2rem"></i>
            <h6 class="card-title mb-0">{{ producto.nombre }}</h6>
            <p class="fw-bold text-success mb-0">${{ producto.precio }}</p>
          </div>
          <div class="card-footer">
            <button class="btn btn-outline-danger btn-sm w-100" @click="eliminar(producto.id)">
              <i class="bi bi-trash me-1"></i> Eliminar
            </button>
          </div>
        </div>
      </div>
    </div>

    <button class="btn btn-success mb-3" @click="crearNuevoProducto">
      <i class="bi bi-plus-lg me-1"></i>
      {{ mostrarForm ? 'Cancelar' : 'Agregar producto' }}
    </button>

    <div v-if="mostrarForm" class="card shadow-sm" style="max-width: 350px">
      <div class="card-header fw-bold">Nuevo producto</div>
      <div class="card-body">
        <form @submit.prevent="crear" class="d-flex flex-column gap-3">
          <input
            v-model="form.nombre"
            class="form-control"
            placeholder="Nombre del producto"
            required
          />
          <input
            v-model.number="form.precio"
            class="form-control"
            placeholder="Precio"
            type="number"
            required
          />
          <button type="submit" class="btn btn-primary">
            <i class="bi bi-check-lg me-1"></i> Crear producto
          </button>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useProductoStore } from '../stores/productoStore'
import { onMounted, reactive, ref } from 'vue'

const store = useProductoStore()
const mostrarForm = ref(false)

onMounted(() => {
  store.fetchProductos()
})

const form = reactive({
  nombre: '',
  precio: '',
})

async function crear() {
  await store.addProducto({ ...form })
  form.nombre = ''
  form.precio = ''
  mostrarForm.value = false
}

async function eliminar(id) {
  const confirmado = confirm('¿Estás seguro de que deseas eliminar este producto?')
  if (!confirmado) return
  await store.eliminarProducto(id)
}

function crearNuevoProducto() {
  mostrarForm.value = !mostrarForm.value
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
