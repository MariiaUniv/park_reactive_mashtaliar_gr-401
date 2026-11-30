<template>
  <div class="text-center py-5">
    <h1 class="display-4 text-success">404</h1>
    <p class="lead">Такої сторінки в системі «Парк» немає.</p>
    <router-link to="/" class="btn btn-success">На головну</router-link>
  </div>
</template>

<script>
export default { name: 'NotFoundView' }
</script>
