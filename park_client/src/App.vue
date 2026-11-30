<template>
  <NavBar />
  <main class="container py-4">
    <router-view />
  </main>
  <footer class="text-center text-muted small py-3">
    Система «Парк» · клієнтська частина на Vue 3
  </footer>
</template>

<script>
import NavBar from '@/components/NavBar.vue'

export default {
  name: 'App',
  components: { NavBar }
}
</script>
