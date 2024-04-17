<template>
  <button class="btn btn-outline-success">
    <router-link :to="props.link">{{ props.buttonName }}</router-link>
  </button>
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