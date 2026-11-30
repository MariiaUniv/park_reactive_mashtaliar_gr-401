import { createRouter, createWebHistory } from 'vue-router'
import store from '@/store'
import HomeView from '@/views/HomeView.vue'

const routes = [
  { path: '/', name: 'home', component: HomeView, meta: { title: 'Головна' } },
  { path: '/login', name: 'login', component: () => import('@/views/LoginView.vue'), meta: { title: 'Вхід' } },
  { path: '/tasks', name: 'tasks', component: () => import('@/views/TasksView.vue'), meta: { title: 'Вказівки', requiresAuth: true } },
  { path: '/plants', name: 'plants', component: () => import('@/views/PlantsView.vue'), meta: { title: 'Рослини', requiresAuth: true } },
  { path: '/foresters', name: 'foresters', component: () => import('@/views/ForestersView.vue'), meta: { title: 'Лісники', requiresAuth: true } },
  { path: '/users-list', name: 'users', component: () => import('@/views/UsersView.vue'), meta: { title: 'Користувачі', requiresAuth: true, requiresAdmin: true } },
  { path: '/:pathMatch(.*)*', name: 'not-found', component: () => import('@/views/NotFoundView.vue'), meta: { title: 'Сторінку не знайдено' } }
]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes,
  linkActiveClass: 'active'
})

// Захист маршрутів: без входу – на сторінку «Вхід», без ролі власника – на головну.
router.beforeEach(to => {
  const loggedIn = store.getters['auth/isLoggedIn']
  if (to.meta.requiresAuth && !loggedIn) {
    return { name: 'login', query: { redirect: to.fullPath } }
  }
  if (to.meta.requiresAdmin && !store.state.auth.isAdmin) {
    return { name: 'home' }
  }
})

router.afterEach(to => {
  document.title = (to.meta.title ? to.meta.title + ' – ' : '') + 'Парк'
})

export default router
