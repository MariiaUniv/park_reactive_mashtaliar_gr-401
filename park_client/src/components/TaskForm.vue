<template>
  <form class="card card-body mb-4" @submit.prevent="submit">
    <h5 class="mb-3"><i class="bi bi-plus-circle"></i> Нова вказівка</h5>
    <div class="row g-3">
      <div class="col-md-3">
        <label class="form-label">Лісник</label>
        <select v-model.number="form.foresterId" class="form-select" required>
          <option v-for="f in foresters" :key="f.id" :value="f.id">{{ f.firstName }} {{ f.lastName }}</option>
        </select>
      </div>
      <div class="col-md-3">
        <label class="form-label">Рослина</label>
        <select v-model.number="form.plantId" class="form-select" required>
          <option v-for="p in plants" :key="p.id" :value="p.id">{{ p.name }} ({{ p.zone }})</option>
        </select>
      </div>
      <div class="col-md-3">
        <label class="form-label">Дія</label>
        <select v-model="form.action" class="form-select" required>
          <option v-for="(text, key) in actions" :key="key" :value="key">{{ text }}</option>
        </select>
      </div>
      <div class="col-md-3">
        <label class="form-label">Термін</label>
        <input v-model="form.deadline" type="date" class="form-control" required>
      </div>
      <div class="col-12">
        <label class="form-label">Опис</label>
        <input v-model="form.description" class="form-control" placeholder="Що саме потрібно зробити" required>
      </div>
    </div>
    <div class="mt-3">
      <button class="btn btn-success" :disabled="saving">
        <i class="bi bi-send"></i> Видати вказівку
      </button>
    </div>
  </form>
</template>

<script>
import { ACTIONS } from '@/api/labels'

// Форма, через яку власник парку видає лісникові нову вказівку.
export default {
  name: 'TaskForm',
  props: {
    foresters: { type: Array, default: () => [] },
    plants: { type: Array, default: () => [] },
    saving: { type: Boolean, default: false }
  },
  emits: ['create'],
  data () {
    return {
      actions: ACTIONS,
      form: { foresterId: null, plantId: null, action: 'TREATMENT', deadline: '', description: '' }
    }
  },
  methods: {
    submit () {
      this.$emit('create', { ...this.form, ownerId: 1 })
      this.form.description = ''
    }
  }
}
</script>
