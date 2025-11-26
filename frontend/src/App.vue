<script setup>
import { useAuthStore } from '@/stores/auth'
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'

const auth = useAuthStore()
const router = useRouter()

onMounted(() => {
  if (!auth.isLoggedIn && !router.currentRoute.value.path.includes('/login')) {
    router.push('/login')
  }
})
</script>

<template>
  <router-view />
</template>