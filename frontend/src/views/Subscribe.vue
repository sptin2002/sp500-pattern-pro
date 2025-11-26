<script setup>
import { loadStripe } from '@stripe/stripe-js'
import axios from 'axios'

const stripe = await loadStripe('pk_test_51...') // replace with your publishable key

const plans = [
  { name: '3 Months', plan: 'THREE_MONTHS', price: 'HKD 399' },
  { name: '6 Months', plan: 'SIX_MONTHS', price: 'HKD 699' },
  { name: '12 Months', plan: 'TWELVE_MONTHS', price: 'HKD 1,199' }
]

const checkout = async (plan) => {
  const { data } = await axios.post('/api/checkout/create', { plan })
  await stripe.redirectToCheckout({ sessionId: data.sessionId })
}
</script>

<template>
  <div class="container mt-5">
    <h1 class="text-center mb-5">Choose Your Plan</h1>
    <div class="row justify-content-center">
      <div v-for="p in plans" :key="p.plan" class="col-md-4">
        <div class="card text-center h-100">
          <div class="card-header"><strong>{{ p.name }}</strong></div>
          <div class="card-body">
            <h2>{{ p.price }}</h2>
            <ul class="list-unstyled mt-3">
              <li>✓ Full S&P 500 Patterns</li>
              <li>✓ TradingView Charts</li>
              <li>✓ Up to 20 Watchlist</li>
            </ul>
            <button @click="checkout(p.plan)" class="btn btn-primary mt-4">Select</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>