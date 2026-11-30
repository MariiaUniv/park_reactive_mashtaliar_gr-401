<template>
  <div class="row justify-content-center">
    <div class="col-md-5">
      <div class="card shadow-sm">
        <div class="card-body p-4">
          <h3 class="page-title mb-3"><i class="bi bi-box-arrow-in-right"></i> Вхід</h3>
          <AlertMessage :text="error" @close="error = ''" />
          <form @submit.prevent="submit">
            <div class="mb-3">
              <label class="form-label">Логін</label>
              <input v-model="username" class="form-control" required autofocus>
            </div>
            <div class="mb-3">
              <label class="form-label">Пароль</label>
              <input v-model="password" type="password" class="form-control" required>
            </div>
            <button class="btn btn-success w-100" :disabled="loading">
              <span v-if="loading" class="spinner-border spinner-border-sm me-1"></span>
              Увійти
            </button>
          </form>
          <p class="text-muted small mt-3 mb-0">
            Тестові користувачі: <b>1111</b> – власник парку, <b>2222</b> – лісник (пароль збігається з логіном).
          </p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import AlertMessage from '@/components/AlertMessage.vue'

export default {
  name: 'LoginView',
  components: { AlertMessage },
  data () {
    return { username: '', password: '', error: '', loading: false }
  },
  methods: {
    async submit () {
      this.loading = true
      this.error = ''
      try {
        await this.$store.dispatch('auth/login', { username: this.username, password: this.password })
        this.$router.push(this.$route.query.redirect || '/')
      } catch (e) {
        this.error = e.response?.status === 401
          ? 'Неправильний логін або пароль'
          : 'Сервер недоступний. Перевірте, що Spring Boot запущено на порту 8080'
      } finally {
        this.loading = false
      }
    }
  }
}
</script>
