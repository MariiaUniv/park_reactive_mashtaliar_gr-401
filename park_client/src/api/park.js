import http from './http'

// Запити до REST API серверної частини (лабораторні роботи №4–5).
export default {
  // користувач і ролі
  me: () => http.get('/users'),
  users: () => http.get('/admin'),

  // лісники
  foresters: () => http.get('/api/foresters', { params: { start: 0, count: 100 } }),
  addForester: data => http.post('/api/foresters', data),
  deleteForester: id => http.delete('/api/foresters/' + id),

  // рослини
  plants: () => http.get('/api/plants', { params: { start: 0, count: 100 } }),
  plantsByCondition: condition => http.get('/api/plants/condition/' + condition),

  // вказівки
  tasks: () => http.get('/api/tasks', { params: { start: 0, count: 100 } }),
  addTask: data => http.post('/api/tasks', data),
  updateTask: (id, data) => http.put('/api/tasks/' + id, data),
  deleteTask: id => http.delete('/api/tasks/' + id)
}
