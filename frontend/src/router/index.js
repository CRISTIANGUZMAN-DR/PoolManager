import { createRouter, createWebHistory } from 'vue-router'
import RecursosView from '@/views/RecursosView.vue'
import SesionesView from '@/views/SesionesView.vue'
import SesionDetalleView from '@/views/SesionDetalleView.vue'
import ProductosView from '@/views/ProductosView.vue'
import LoginView from '../views/LoginView.vue'
import { useAuthStore } from '@/stores/authStore'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'recursos',
      component: RecursosView,
    },
    {
      path: '/sesiones',
      name: 'sesiones',
      component: SesionesView,
    },
    {
      path: '/sesiones/:id',
      name: 'sesion-detalle',
      component: SesionDetalleView,
    },
    {
      path: '/productos',
      name: 'productos',
      component: ProductosView,
    },
    {
      path: '/login',
      name: 'login',
      component: LoginView,
    },
  ],
})

router.beforeEach((to, from, next) => {
  const authStore = useAuthStore()
  if (to.name !== 'login' && !authStore.isAuthenticated()) {
    // Si vas a cualquier ruta que no sea login y no estás autenticado → te manda al login
    next({ name: 'login' })
  } else if (to.name === 'login' && authStore.isAuthenticated()) {
    // Si ya estás autenticado e intentas ir al login → te manda a recursos
    next({ name: 'recursos' })
  } else {
    // En cualquier otro caso → deja pasar
    next()
  }
})

export default router
