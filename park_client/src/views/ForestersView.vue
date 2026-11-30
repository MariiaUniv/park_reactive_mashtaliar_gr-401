<template>
  <div>
    <h2 class="page-title mb-3"><i class="bi bi-people"></i> Лісники</h2>

    <AlertMessage :text="error" @close="error = ''" />
    <AlertMessage :text="success" type="success" @close="success = ''" />

    <form v-if="isAdmin" class="card card-body mb-4" @submit.prevent="add">
      <h5 class="mb-3"><i class="bi bi-person-plus"></i> Новий лісник</h5>
      <div class="row g-2">
        <div class="col-md-3"><input v-model="form.firstName" class="form-control" placeholder="Ім’я" required></div>
        <div class="col-md-3"><input v-model="form.lastName" class="form-control" placeholder="Прізвище" required></div>
        <div class="col-md-2"><input v-model="form.phone" class="form-control" placeholder="Телефон"></div>
        <div class="col-md-2"><input v-model="form.zone" class="form-control" placeholder="Ділянка"></div>
        <div class="col-md-2"><button class="btn btn-success w-100">Додати</button></div>
      </div>
    </form>

    <div v-if="loading" class="text-center py-5"><div class="spinner-border text-success"></div></div>
    <table v-else class="table table-hover bg-white shadow-sm align-middle">
      <thead><tr><th>№</th><th>Ім’я</th><th>Прізвище</th><th>Телефон</th><th>Ділянка</th><th v-if="isAdmin"></th></tr></thead>
      <tbody>
        <tr v-for="f in foresters" :key="f.id">
          <td>{{ f.id }}</td>
          <td>{{ f.firstName }}</td>
          <td>{{ f.lastName }}</td>
          <td>{{ f.phone }}</td>
          <td>{{ f.zone }}</td>
          <td v-if="isAdmin" class="text-end">
            <button class="btn btn-sm btn-outline-danger" @click="remove(f)"><i class="bi bi-trash"></i></button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import { mapState } from 'vuex'
import api from '@/api/park'
import { errorText } from '@/api/http'
import AlertMessage from '@/components/AlertMessage.vue'

export default {
  name: 'ForestersView',
  components: { AlertMessage },
  data () {
    return {
      foresters: [], loading: true, error: '', success: '',
      form: { firstName: '', lastName: '', phone: '', zone: '' }
    }
  },
  computed: { ...mapState('auth', ['isAdmin']) },
  mounted () { this.load() },
  methods: {
    async load () {
      this.loading = true
      try {
        this.foresters = (await api.foresters()).data
      } catch (e) {
        this.error = errorText(e)
      } finally {
        this.loading = false
      }
    },
    async add () {
      try {
        await api.addForester(this.form)
        this.success = 'Лісника додано'
        this.form = { firstName: '', lastName: '', phone: '', zone: '' }
        await this.load()
      } catch (e) {
        this.error = errorText(e)
      }
    },
    async remove (f) {
      if (!confirm('Видалити лісника ' + f.firstName + ' ' + f.lastName + '?')) return
      try {
        await api.deleteForester(f.id)
        this.success = 'Лісника видалено'
        await this.load()
      } catch (e) {
        // 409: у лісника є вказівки – сервер не дозволяє видалення
        this.error = e.response?.status === 409
          ? 'Неможливо видалити: у цього лісника є вказівки'
          : errorText(e)
      }
    }
  }
}
</script>
