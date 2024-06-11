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
      <option v-for="(item, index) in items" :key="index" :value="item.value">{{ item.label }}</option>
  </select>
</template>

<script lang="ts">
  export default { name: 'Select' }
</script>

<script setup lang="ts">
  import { defineModel, onMounted, ref } from 'vue';
  import common from '@/assets/ts/lib/common';
  import { getApi } from '@/assets/ts/plugins/axios';

  interface selectItem {
    label: string,
    value: string | number
  }

  const data = defineModel()
  const emit = defineEmits(["change"])
  const items = ref<selectItem[]>([])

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
    code: String,
    link: {
      type: String,
      default: "/etc/code/getCode"
    }
  })

  const handleChange = (event: Event) => {
    emit("change", event.target as HTMLInputElement)
  }  

  function getItems(code: string) {
    getApi(props.link, { upperCode: code }).then((res) => {
      items.value = common.setSelectItems(res.data)
      console.log(res.data)
    })
  }

  onMounted(() => {
    getItems(props.code)
  })
</script>