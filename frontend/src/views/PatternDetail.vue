<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const ticker = route.params.ticker
const pattern = ref(null)

onMounted(async () => {
  // Mock data for now – replace with real API later
  pattern.value = {
    ticker,
    patternName: 'Head and Shoulders',
    confidence: 0.87,
    entry: 182.5,
    target: 210,
    stop: 175
  }

  const script = document.createElement('script')
  script.src = 'https://s3.tradingview.com/tv.js'
  script.onload = () => {
    new TradingView.widget({
      container_id: "tvchart",
      symbol: `NASDAQ:${ticker}`,
      interval: "D",
      timezone: "Asia/Hong_Kong",
      theme: "light",
      style: "1",
      locale: "en",
      toolbar_bg: "#f1f3f6",
      enable_publishing: false,
      allow_symbol_change: true,
      autosize: true
    })
  }
  document.head.appendChild(script)
})
</script>

<template>
  <div class="container mt-4">
    <h2>{{ ticker }} – {{ pattern?.patternName }}</h2>
    <div class="alert alert-success">
      Confidence: <strong>{{ (pattern?.confidence * 100).toFixed(0) }}%</strong>
    </div>
    <div class="row">
      <div class="col-md-4">
        <ul class="list-group">
          <li class="list-group-item">Entry: ${{ pattern?.entry }}</li>
          <li class="list-group-item text-success">Target: ${{ pattern?.target }}</li>
          <li class="list-group-item text-danger">Stop: ${{ pattern?.stop }}</li>
        </ul>
      </div>
      <div class="col-md-8">
        <div id="tvchart" style="height: 600px;"></div>
      </div>
    </div>
  </div>
</template>