<template>
  <div class="login-wrapper d-flex align-items-center justify-content-center">
    <div class="card shadow-lg" style="width: 380px">
      <div class="card-body p-5">
        <div class="text-center mb-4">
          <i class="bi bi-circle-fill text-success" style="font-size: 2.5rem"></i>
          <h2 class="fw-bold mt-2">PoolManager</h2>
          <p class="text-muted small">Inicia sesión para continuar</p>
        </div>

        <form @submit.prevent="handleLogin">
          <div class="mb-3">
            <label class="form-label">Usuario</label>
            <input
              v-model="form.name"
              type="text"
              class="form-control"
              placeholder="Tu usuario"
              required
            />
          </div>
          <div class="mb-3">
            <label class="form-label">Contraseña</label>
            <input
              v-model="form.password"
              type="password"
              class="form-control"
              placeholder="Tu contraseña"
              required
            />
          </div>

          <p v-if="error" class="text-danger small">{{ error }}</p>

          <button type="submit" class="btn btn-success w-100 mt-2" :disabled="loading">
            <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
            {{ loading ? 'Iniciando sesión...' : 'Iniciar sesión' }}
          </button>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'

const authStore = useAuthStore()
const router = useRouter()
const error = ref(null)
const loading = ref(false)

const form = reactive({
  name: '',
  password: '',
})

async function handleLogin() {
  error.value = null
  loading.value = true
  try {
    await authStore.login({ ...form })
    router.push({ name: 'recursos' })
  } catch (e) {
    console.log(e)
    error.value = 'Usuario o contraseña incorrectos'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-wrapper {
  min-height: 100vh;
  background-color: #f5f7fa;
}
</style>
