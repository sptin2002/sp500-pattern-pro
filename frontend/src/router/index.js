// frontend/src/router/index.js
import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '@/views/Dashboard.vue'
import PatternDetail from '@/views/PatternDetail.vue'
import Subscribe from '@/views/Subscribe.vue'
import Login from '@/views/Login.vue'

const routes = [
  { path: '/', redirect: '/dashboard' },
  { path: '/dashboard', component: Dashboard },
  { path: '/pattern/:ticker', component: PatternDetail },
  { path: '/subscribe', component: Subscribe },
  { path: '/login', component: Login }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router