<template>
  <label :for="props.id" class="form-label">{{ props.label }}</label>
  <select v-model="data" class="form-select" :id="props.id" :required="props.required">
      <option v-if="props.isAll" value="ALL">전체</option>
      <option v-for="(item, index) in props.items" :key="index" :value="item.value">{{ item.label }}</option>
  </select>
</template>

<script lang="ts">
  export default { name: 'Select' }
</script>

<script setup lang="ts">
  import { defineModel} from 'vue';

  const data = defineModel()

  const props = defineProps({
    label:String,
    id:String,
    name:String,
    required:{
      type: Boolean,
      default: false
    },
    isAll: {
      type: Boolean,
      default: true
    },
    items: Object
  })

</script>