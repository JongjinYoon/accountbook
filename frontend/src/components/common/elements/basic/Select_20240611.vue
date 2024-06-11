<template>
  <label :for="props.id" class="form-label">{{ props.label }}</label>
  <select v-model="data" 
          class="form-select" 
          :id="props.id" 
          :required="props.required"          
          :readonly="props.readonly"
          :disabled="props.readonly" 
          @change="handleChange">
      <option v-if="props.isAll" value="">전체</option>
      <option v-for="(item, index) in props.items" :key="index" :value="item.value">{{ item.label }}</option>
  </select>
</template>

<script lang="ts">
  export default { name: 'Select' }
</script>

<script setup lang="ts">
  import { PropType, defineModel } from 'vue';

  interface selectItem {
    label: string,
    value: string | number
  }

  const data = defineModel()
  const emit = defineEmits(["change"])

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
    readonly:{
      type: Boolean,
      default: false
    },
    items: Array as PropType<selectItem[]>
  })

  const handleChange = (event: Event) => {
    emit("change", event.target as HTMLInputElement)
  }
</script>