<template>
  <router-link :to="props.link">
    <button class="btn btn-outline-success">
      {{ props.buttonName }}
    </button>
  </router-link>
</template>

<script lang="ts">
  export default { name: 'RouterButton' }
</script>

<script setup lang="ts">
  const props = defineProps({
    link:String,
    buttonName:String
  })
</script>