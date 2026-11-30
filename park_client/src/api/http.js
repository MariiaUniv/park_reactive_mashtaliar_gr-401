import axios from 'axios'
import store from '@/store'

// Єдиний екземпляр axios для всіх запитів до серверної частини.
const http = axios.create({
  baseURL: '/',
  headers: { 'X-Requested-With': 'XMLHttpRequest' }
})

// Перед кожним запитом додаємо дані входу (Basic Auth) з Vuex.
http.interceptors.request.use(config => {
  const token = store.state.auth.token
  if (token) {
    config.headers.Authorization = 'Basic ' + token
  }
  return config
})

// Зрозумілий текст помилки для показу на сторінці.
export function errorText (e) {
  const status = e.response?.status
  if (status === 401) return 'Потрібно увійти в систему'
  if (status === 403) return 'Недостатньо прав для цієї дії'
  if (status === 404) return 'Запис не знайдено'
  if (status === 409) return e.response.data?.error || 'Порушено обмеження бази даних'
  if (!e.response) return 'Сервер недоступний. Перевірте, що Spring Boot запущено на порту 8080'
  return 'Помилка сервера (' + status + ')'
}

export default http
