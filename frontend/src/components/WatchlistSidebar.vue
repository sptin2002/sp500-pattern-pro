<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { useAuthStore } from '@/stores/auth'

const auth = useAuthStore()
const tickers = ref([])
const newTicker = ref('')

onMounted(async () => {
  const res = await axios.get('/api/watchlist')
  tickers.value = res.data
})

const addTicker = async () => {
  if (!newTicker.value) return
  try {
    await axios.post(`/api/watchlist/${newTicker.value.toUpperCase()}`)
    tickers.value.push(newTicker.value.toUpperCase())
    newTicker.value = ''
  } catch (e) {
    alert(e.response?.data?.message || 'Watchlist limit reached. Upgrade to Pro!')
  }
}

const removeTicker = async (ticker) => {
  await axios.delete(`/api/watchlist/${ticker}`)
  tickers.value = tickers.value.filter(t => t !== ticker)
}
</script>

<template>
  <div class="bg-light p-3 border-start">
    <h5>My Watchlist ({{ tickers.length }} / {{ tickers.length > 20 ? 80 : 20 }})</h5>
    <div class="input-group mb-3">
      <input v-model="newTicker" placeholder="e.g. AAPL" class="form-control form-control-sm" />
      <button @click="addTicker" class="btn btn-primary btn-sm">Add</button>
    </div>
    <ul class="list-group">
      <li v-for="t in tickers" :key="t" class="list-group-item d-flex justify-content-between align-items-center">
        {{ t }}
        <button @click="removeTicker(t)" class="btn btn-danger btn-sm">X</button>
      </li>
    </ul>
    <div v-if="tickers.length >= 20 && tickers.length < 80" class="mt-3">
      <router-link to="/subscribe" class="btn btn-warning btn-sm w-100">Upgrade to 80 Tickers (+HKD 99/mo)</router-link>
    </div>
  </div>
</template>