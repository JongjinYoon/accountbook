<template>
    <label for="category" class="form-label">{{ props.label }}</label>
    <select class="form-select" :id="props.id">
        <option value="">전체</option>
        <option value="ROOT">ROOT</option>
    </select>
</template>

<script lang="ts">
  export default { name: 'Select' }
</script>

<script setup lang="ts">
  //import { defineModel } from 'vue';
  //const data = defineModel()
  const props = defineProps({
    label:String,
    id:String
  })
</script>