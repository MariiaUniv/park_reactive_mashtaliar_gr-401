<template>
  <div>
    <div class="p-5 mb-4 rounded-3 text-white" style="background:linear-gradient(120deg,#2e6b30,#5a9a4c)">
      <h1 class="display-6 fw-bold"><i class="bi bi-tree-fill"></i> Система «Парк»</h1>
      <p class="fs-5 mb-0">
        Власник парку дає лісникам вказівки про висадку, лікування, художню обробку та знищення рослин.
        Лісник звітує про виконання, а власник переглядає результати і підтверджує виконання.
      </p>
    </div>

    <div v-if="isLoggedIn" class="alert alert-success">
      Ви увійшли як <b>{{ username }}</b> – {{ roleName }}.
    </div>
    <div v-else class="alert alert-secondary">
      Щоб працювати з вказівками, рослинами та лісниками, <router-link to="/login">увійдіть у систему</router-link>.
    </div>

    <div class="row g-4">
      <div v-for="c in cards" :key="c.to" class="col-md-4">
        <router-link :to="c.to" class="text-decoration-none text-dark">
          <div class="card h-100 card-hover">
            <div class="card-body">
              <h5 class="card-title"><i :class="'bi ' + c.icon + ' text-success'"></i> {{ c.title }}</h5>
              <p class="card-text text-muted">{{ c.text }}</p>
            </div>
          </div>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script>
import { mapState, mapGetters } from 'vuex'

export default {
  name: 'HomeView',
  data () {
    return {
      cards: [
        { to: '/tasks', icon: 'bi-clipboard-check', title: 'Вказівки', text: 'Видача вказівок лісникам, звіти про виконання та підтвердження власником.' },
        { to: '/plants', icon: 'bi-flower1', title: 'Рослини', text: 'Усі рослини парку з видом, ділянкою та станом. Пошук хворих рослин.' },
        { to: '/foresters', icon: 'bi-people', title: 'Лісники', text: 'Працівники парку та ділянки, за які вони відповідають.' }
      ]
    }
  },
  computed: {
    ...mapState('auth', ['username']),
    ...mapGetters('auth', ['isLoggedIn', 'roleName'])
  }
}
</script>
