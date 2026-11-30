<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h2 class="page-title mb-0"><i class="bi bi-clipboard-check"></i> Вказівки</h2>
      <div class="btn-group">
        <button v-for="f in filters" :key="f.key" class="btn btn-outline-success btn-sm"
                :class="{ active: filter === f.key }" @click="filter = f.key">{{ f.text }}</button>
      </div>
    </div>

    <AlertMessage :text="error" @close="error = ''" />
    <AlertMessage :text="success" type="success" @close="success = ''" />

    <TaskForm v-if="isAdmin" :foresters="foresters" :plants="plants" :saving="saving" @create="create" />

    <div v-if="loading" class="text-center py-5"><div class="spinner-border text-success"></div></div>
    <table v-else class="table table-hover bg-white shadow-sm align-middle">
      <thead>
        <tr><th>№</th><th>Дія</th><th>Рослина</th><th>Лісник</th><th>Опис</th><th>Термін</th><th>Статус</th><th></th></tr>
      </thead>
      <tbody>
        <tr v-for="t in shown" :key="t.id">
          <td>{{ t.id }}</td>
          <td>{{ actions[t.action] }}</td>
          <td>{{ plantName(t.plantId) }}</td>
          <td>{{ foresterName(t.foresterId) }}</td>
          <td>{{ t.description }}</td>
          <td class="text-nowrap">{{ t.deadline }}</td>
          <td><StatusBadge :value="t.status" :map="statuses" /></td>
          <td class="text-end text-nowrap">
            <button v-if="t.status === 'ASSIGNED'" class="btn btn-sm btn-outline-primary" @click="setStatus(t, 'REPORTED')">
              <i class="bi bi-check2"></i> Відзвітувати
            </button>
            <button v-if="isAdmin && t.status === 'REPORTED'" class="btn btn-sm btn-success" @click="setStatus(t, 'CONFIRMED')">
              <i class="bi bi-check2-all"></i> Підтвердити
            </button>
            <button v-if="isAdmin" class="btn btn-sm btn-outline-danger ms-1" title="Видалити" @click="remove(t)">
              <i class="bi bi-trash"></i>
            </button>
          </td>
        </tr>
        <tr v-if="!shown.length"><td colspan="8" class="text-center text-muted">Вказівок немає</td></tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import { mapState } from 'vuex'
import api from '@/api/park'
import { errorText } from '@/api/http'
import { ACTIONS, STATUSES } from '@/api/labels'
import AlertMessage from '@/components/AlertMessage.vue'
import StatusBadge from '@/components/StatusBadge.vue'
import TaskForm from '@/components/TaskForm.vue'

export default {
  name: 'TasksView',
  components: { AlertMessage, StatusBadge, TaskForm },
  data () {
    return {
      tasks: [], foresters: [], plants: [],
      actions: ACTIONS, statuses: STATUSES,
      filter: 'ALL',
      filters: [
        { key: 'ALL', text: 'Усі' },
        { key: 'ASSIGNED', text: 'Видані' },
        { key: 'REPORTED', text: 'Відзвітовані' },
        { key: 'CONFIRMED', text: 'Підтверджені' }
      ],
      loading: true, saving: false, error: '', success: ''
    }
  },
  computed: {
    ...mapState('auth', ['isAdmin']),
    shown () {
      return this.filter === 'ALL' ? this.tasks : this.tasks.filter(t => t.status === this.filter)
    }
  },
  mounted () { this.load() },
  methods: {
    async load () {
      this.loading = true
      try {
        const [t, f, p] = await Promise.all([api.tasks(), api.foresters(), api.plants()])
        this.tasks = t.data
        this.foresters = f.data
        this.plants = p.data
      } catch (e) {
        this.error = errorText(e)
      } finally {
        this.loading = false
      }
    },
    foresterName (id) {
      const f = this.foresters.find(x => x.id === id)
      return f ? f.firstName + ' ' + f.lastName : '—'
    },
    plantName (id) {
      const p = this.plants.find(x => x.id === id)
      return p ? p.name : '—'
    },
    async create (task) {
      this.saving = true
      try {
        await api.addTask(task)
        this.success = 'Вказівку видано лісникові'
        await this.load()
      } catch (e) {
        this.error = errorText(e)
      } finally {
        this.saving = false
      }
    },
    async setStatus (task, status) {
      try {
        await api.updateTask(task.id, { ...task, status })
        this.success = status === 'REPORTED' ? 'Звіт про виконання надіслано' : 'Виконання підтверджено'
        await this.load()
      } catch (e) {
        this.error = errorText(e)
      }
    },
    async remove (task) {
      if (!confirm('Видалити вказівку №' + task.id + '?')) return
      try {
        await api.deleteTask(task.id)
        this.success = 'Вказівку видалено'
        await this.load()
      } catch (e) {
        this.error = errorText(e)
      }
    }
  }
}
</script>
