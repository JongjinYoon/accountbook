<template>
    <label class="form-label">{{ props.label }}</label>
    <input :type="props.type" :id="props.id" class="form-control" v-model="data" :placeholder="props.placeholder" :required="props.required">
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
    id:String,
    placeholder:String,
    required:Boolean,
  })
</script>