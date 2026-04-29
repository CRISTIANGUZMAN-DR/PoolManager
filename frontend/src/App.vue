<template>
  <div class="w-100">
    <nav class="navbar navbar-expand navbar-dark shadow-sm w-100" style="background-color: #1a1a2e">
      <div class="container-fluid px-4">
        <RouterLink class="navbar-brand d-flex align-items-center gap-2" to="/">
          <i class="bi bi-circle-fill text-success" style="font-size: 1.4rem"></i>
          <span class="fw-bold fs-4">PoolManager</span>
        </RouterLink>

        <div class="navbar-nav flex-row gap-2 ms-auto">
          <RouterLink class="nav-link px-3" to="/" active-class="active">
            <i class="bi bi-grid-fill me-1"></i> Recursos
          </RouterLink>
          <RouterLink class="nav-link px-3" to="/sesiones" active-class="active">
            <i class="bi bi-play-circle-fill me-1"></i> Sesiones
          </RouterLink>
          <RouterLink class="nav-link px-3" to="/productos" active-class="active">
            <i class="bi bi-box-seam-fill me-1"></i> Productos
          </RouterLink>
          <button class="btn btn-outline-light btn-sm ms-3" @click="logout">
            <i class="bi bi-box-arrow-right me-1"></i> Cerrar sesión
          </button>
        </div>
      </div>
    </nav>

    <main class="container py-4">
      <RouterView />
    </main>
  </div>
</template>

<script setup>
import { useAuthStore } from './stores/authStore'
import { useRouter } from 'vue-router'

const authStore = useAuthStore()
const router = useRouter()

function logout() {
  authStore.logout()
  router.push({ name: 'login' })
}
</script>

<style>
body {
  background-color: #f5f7fa;
  margin: 0;
  padding: 0;
}

.nav-link {
  border-radius: 6px;
  transition: background-color 0.2s;
  color: rgba(255, 255, 255, 0.75) !important;
}

.nav-link:hover {
  background-color: rgba(255, 255, 255, 0.1);
  color: white !important;
}

.nav-link.active {
  background-color: rgba(255, 255, 255, 0.15);
  font-weight: 600;
  color: white !important;
}
</style>
