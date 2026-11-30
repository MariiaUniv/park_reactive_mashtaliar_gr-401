import axios from 'axios'

// Модуль Vuex зберігає дані користувача, який увійшов у систему.
// Дані дублюються в sessionStorage, щоб вхід не зникав після оновлення сторінки.
const saved = JSON.parse(sessionStorage.getItem('park-auth') || 'null')

export default {
  namespaced: true,
  state: () => ({
    username: saved?.username || null,
    token: saved?.token || null,
    isAdmin: saved?.isAdmin || false
  }),
  getters: {
    isLoggedIn: state => !!state.token,
    roleName: state => (state.isAdmin ? 'Власник парку' : 'Лісник')
  },
  mutations: {
    setUser (state, { username, token, isAdmin }) {
      state.username = username
      state.token = token
      state.isAdmin = isAdmin
      sessionStorage.setItem('park-auth', JSON.stringify({ username, token, isAdmin }))
    },
    clear (state) {
      state.username = null
      state.token = null
      state.isAdmin = false
      sessionStorage.removeItem('park-auth')
    }
  },
  actions: {
    // Вхід: перевіряємо логін і пароль запитом до /users,
    // а роль власника – запитом до /admin (403 означає, що це лісник).
    async login ({ commit }, { username, password }) {
      const token = btoa(unescape(encodeURIComponent(username + ':' + password)))
      const headers = { Authorization: 'Basic ' + token, 'X-Requested-With': 'XMLHttpRequest' }
      await axios.get('/users', { headers })
      let isAdmin = false
      try {
        await axios.get('/admin', { headers })
        isAdmin = true
      } catch (e) {
        if (e.response?.status !== 403) throw e
      }
      commit('setUser', { username, token, isAdmin })
    },
    logout ({ commit }) {
      commit('clear')
    }
  }
}
