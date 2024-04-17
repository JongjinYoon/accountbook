<template>
  <div class="col-md-3">
    <label class="form-label">{{ props.label }}</label>
    <input :type="props.type" :id="props.id" class="form-control" v-model="data">
  </div>
</template>

<script lang="ts">
  export default { name: 'Input' }
</script>

<script setup lang="ts">
  import { defineModel } from 'vue';
  const data = defineModel()
  const props = defineProps({
    label:String,
    type:String,
    id:String
  })
</script>