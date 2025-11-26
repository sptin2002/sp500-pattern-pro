<script setup>
import { ref } from 'vue'
import axios from 'axios'
import { useAuthStore } from '@/stores/auth'
import { useRouter } from 'vue-router'

const auth = useAuthStore()
const router = useRouter()
const email = ref('')
const password = ref('')
const name = ref('')
const isRegister = ref(false)

const submit = async () => {
  try {
    const endpoint = isRegister.value ? '/api/auth/register' : '/api/auth/login'
    const payload = isRegister.value 
      ? { email: email.value, password: password.value, name: name.value }
      : { email: email.value, password::password.value }

    const res = await axios.post(endpoint, payload)
    auth.setToken(res.data.token)
    router.push('/dashboard')
  } catch (e) {
    alert('Login failed')
  }
}
</script>

<template>
  <div class="container mt-5">
    <div class="row justify-content-center">
      <div class="col-md-4">
        <div class="card">
          <div class="card-body">
            <h3>{{ isRegister ? 'Register' : 'Login' }}</h3>
            <form @submit.prevent="submit">
              <div class="mb-3">
                <input v-model="email" type="email" class="form-control" placeholder="Email" required />
              </div>
              <div class="mb-3" v-if="isRegister">
                <input v-model="name" type="text" class="form-control" placeholder="Name" required />
              </div>
              <div class="mb-3">
                <input v-model="password" type="password" class="form-control" placeholder="Password" required />
              </div>
              <button type="submit" class="btn btn-primary w-100">
                {{ isRegister ? 'Create Account' : 'Login' }}
              </button>
            </form>
            <p class="mt-3 text corridor">
              <a href="#" @click.prevent="isRegister = !isRegister">
                {{ isRegister ? 'Already have account? Login' : 'No account? Register' }}
              </a>
            </p>
            <hr>
            <div class="text-center">
              <button class="btn btn-outline-dark me-2">Google</button>
              <button class="btn btn-outline-dark me-2">Apple</button>
              <button class="btn btn-outline-primary">Facebook</button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>