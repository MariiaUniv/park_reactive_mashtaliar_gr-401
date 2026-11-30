const { defineConfig } = require('@vue/cli-service')

// Серверна частина (Spring Boot) працює на порту 8080.
// Dev-сервер Vue працює на 8081 і пересилає запити до API на 8080,
// тому браузер бачить одну адресу і CORS налаштовувати не потрібно.
const backend = {
  target: 'http://localhost:8080',
  changeOrigin: true,
  // прибираємо заголовок WWW-Authenticate, щоб браузер не показував
  // власне вікно входу – вхід виконує сторінка «Вхід» застосунку
  onProxyRes (proxyRes) {
    delete proxyRes.headers['www-authenticate']
  }
}

module.exports = defineConfig({
  transpileDependencies: true,
  devServer: {
    port: 8081,
    proxy: {
      '^/api': backend,
      '^/users$': backend,
      '^/admin$': backend
    }
  }
})
