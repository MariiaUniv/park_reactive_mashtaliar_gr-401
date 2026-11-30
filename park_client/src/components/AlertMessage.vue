<template>
  <div v-if="text" class="alert d-flex justify-content-between align-items-center" :class="'alert-' + type">
    <span>{{ text }}</span>
    <button type="button" class="btn-close" @click="$emit('close')"></button>
  </div>
</template>

<script>
export default {
  name: 'AlertMessage',
  props: {
    text: { type: String, default: '' },
    type: { type: String, default: 'danger' }
  },
  emits: ['close']
}
</script>
