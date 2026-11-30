<template>
  <span class="badge" :class="info.css">{{ info.text }}</span>
</template>

<script>
// Кольорова позначка для статусу вказівки або стану рослини.
export default {
  name: 'StatusBadge',
  props: {
    value: { type: String, required: true },
    map: { type: Object, required: true }
  },
  computed: {
    info () {
      return this.map[this.value] || { text: this.value, css: 'bg-secondary' }
    }
  }
}
</script>
