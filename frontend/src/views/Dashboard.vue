<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import WatchlistSidebar from '@/components/WatchlistSidebar.vue'

const patterns = ref([])

onMounted(async () => {
  const res = await axios.get('/api/analysis/today')
  patterns.value = res.data
})
</script>

<template>
  <div class="container-fluid">
    <div class="row">
      <div class="col-md-9">
        <h2>Today’s Top Patterns</h2>
        <div class="row">
          <div v-for="p in patterns" :key="p.ticker" class="col-md-4 mb-4">
            <div class="card h-100">
              <div class="card-body">
                <h5>{{ p.ticker }} <span class="badge bg-success">{{ (p.confidence * 100).toFixed(0) }}%</span></h5>
                <p class="card-text">{{ p.patternName }}</p>
                <router-link :to="`/pattern/${p.ticker}`" class="btn btn-primary">View Chart</router-link>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="col-md-3">
        <WatchlistSidebar />
      </div>
    </div>
  </div>
</template>