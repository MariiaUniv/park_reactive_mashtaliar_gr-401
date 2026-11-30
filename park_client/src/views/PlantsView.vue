<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h2 class="page-title mb-0"><i class="bi bi-flower1"></i> Рослини</h2>
      <select v-model="condition" class="form-select w-auto" @change="load">
        <option value="">Усі стани</option>
        <option v-for="(c, key) in conditions" :key="key" :value="key">{{ c.text }}</option>
      </select>
    </div>

    <AlertMessage :text="error" @close="error = ''" />

    <div v-if="loading" class="text-center py-5"><div class="spinner-border text-success"></div></div>
    <div v-else class="row g-3">
      <div v-for="p in plants" :key="p.id" class="col-md-4 col-lg-3">
        <div class="card h-100 card-hover">
          <div class="card-body">
            <h5 class="card-title">{{ p.name }}</h5>
            <p class="card-text mb-1"><i class="bi bi-tag"></i> {{ kinds[p.kind] || p.kind }}</p>
            <p class="card-text mb-2"><i class="bi bi-geo-alt"></i> {{ p.zone }}</p>
            <StatusBadge :value="p.condition" :map="conditions" />
          </div>
        </div>
      </div>
      <p v-if="!plants.length" class="text-muted">Рослин з таким станом немає</p>
    </div>
  </div>
</template>

<script>
import api from '@/api/park'
import { errorText } from '@/api/http'
import { KINDS, CONDITIONS } from '@/api/labels'
import AlertMessage from '@/components/AlertMessage.vue'
import StatusBadge from '@/components/StatusBadge.vue'

export default {
  name: 'PlantsView',
  components: { AlertMessage, StatusBadge },
  data () {
    return { plants: [], condition: '', kinds: KINDS, conditions: CONDITIONS, loading: true, error: '' }
  },
  mounted () { this.load() },
  methods: {
    async load () {
      this.loading = true
      try {
        const res = this.condition ? await api.plantsByCondition(this.condition) : await api.plants()
        this.plants = res.data
      } catch (e) {
        this.error = errorText(e)
      } finally {
        this.loading = false
      }
    }
  }
}
</script>
