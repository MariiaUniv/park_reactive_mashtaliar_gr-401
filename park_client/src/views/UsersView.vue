<template>
  <div>
    <h2 class="page-title mb-3"><i class="bi bi-shield-lock"></i> Користувачі системи</h2>
    <p class="text-muted">Сторінка доступна лише власникові парку (роль ROLE_Admin).</p>
    <AlertMessage :text="error" @close="error = ''" />
    <table class="table bg-white shadow-sm align-middle">
      <thead><tr><th>№</th><th>Логін</th><th>Ролі</th></tr></thead>
      <tbody>
        <tr v-for="u in users" :key="u.id">
          <td>{{ u.id }}</td>
          <td>{{ u.username }}</td>
          <td>
            <span v-for="r in u.roles" :key="r" class="badge me-1"
                  :class="r === 'ROLE_Admin' ? 'bg-danger' : 'bg-success'">{{ r }}</span>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import api from '@/api/park'
import { errorText } from '@/api/http'
import AlertMessage from '@/components/AlertMessage.vue'

export default {
  name: 'UsersView',
  components: { AlertMessage },
  data () {
    return { users: [], error: '' }
  },
  async mounted () {
    try {
      this.users = (await api.users()).data
    } catch (e) {
      this.error = errorText(e)
    }
  }
}
</script>
