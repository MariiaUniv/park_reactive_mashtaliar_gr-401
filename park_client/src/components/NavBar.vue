<template>
  <nav class="navbar navbar-expand-lg navbar-dark" style="background:#2e6b30">
    <div class="container">
      <router-link class="navbar-brand fw-bold" to="/">
        <i class="bi bi-tree-fill me-1"></i> Парк
      </router-link>
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainMenu">
        <span class="navbar-toggler-icon"></span>
      </button>

      <div id="mainMenu" class="collapse navbar-collapse">
        <ul class="navbar-nav me-auto">
          <li class="nav-item"><router-link class="nav-link" to="/" exact-active-class="active">Головна</router-link></li>
          <li class="nav-item"><router-link class="nav-link" to="/tasks">Вказівки</router-link></li>
          <li class="nav-item"><router-link class="nav-link" to="/plants">Рослини</router-link></li>
          <li class="nav-item"><router-link class="nav-link" to="/foresters">Лісники</router-link></li>
          <li v-if="isAdmin" class="nav-item"><router-link class="nav-link" to="/users-list">Користувачі</router-link></li>
        </ul>

        <div v-if="isLoggedIn" class="d-flex align-items-center text-white">
          <i class="bi bi-person-circle me-2"></i>
          <span class="me-3">{{ username }} <small class="opacity-75">({{ roleName }})</small></span>
          <button class="btn btn-outline-light btn-sm" @click="logout">Вийти</button>
        </div>
        <router-link v-else class="btn btn-light btn-sm" to="/login">
          <i class="bi bi-box-arrow-in-right"></i> Увійти
        </router-link>
      </div>
    </div>
  </nav>
</template>

<script>
import { mapState, mapGetters } from 'vuex'

export default {
  name: 'NavBar',
  computed: {
    ...mapState('auth', ['username', 'isAdmin']),
    ...mapGetters('auth', ['isLoggedIn', 'roleName'])
  },
  methods: {
    logout () {
      this.$store.dispatch('auth/logout')
      this.$router.push('/login')
    }
  }
}
</script>
