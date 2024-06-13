<template>  
  <div class="btn-group">
    <input :type="props.type" 
           :id="props.id" 
           :name="props.name" 
           :class="props.inputClass"
           :placeholder="props.placeholder" 
           :required="props.required"
           :readonly="props.readonly"
           v-model="data" 
    >
    <button type="button" class="btn btn-outline-secondary-DropdownInput dropdown-toggle dropdown-toggle-split border border-0" data-bs-toggle="dropdown" aria-expanded="false">
        <span class="visually-hidden">Toggle Dropdown</span>
    </button>
    <ul class="dropdown-menu">
        <li v-for="(item, index) in items" :key="index" :value="item.value" class="dropdown-item" style="cursor:pointer;" @click="handleUpdate(item.label)">{{ item.label }}</li>
    </ul>
  </div>
</template>

<script lang="ts">
  export default { name: 'DropdownInput' }
</script>

<script setup lang="ts">
  import { defineModel, onMounted, ref } from 'vue';
  import common from '@/assets/ts/lib/common';
  import { getApi } from '@/assets/ts/plugins/axios';

  interface selectItem {
    label: string,
    value: string
  }
  
  const data = defineModel()
  const emit = defineEmits(["update"])
  const items = ref<selectItem[]>([])

  const props = defineProps({
    type: {
      type: String,
      default: "text"      
    },
    id:{
      type: String,
      default: ""
    },
    name:{
      type: String,
      default: ""
    },
    placeholder:{
      type: String,
      default: ""
    },
    required:{
      type: Boolean,
      default: false
    },
    readonly:{
      type: Boolean,
      default: false
    },
    inputClass: {
      type: String,
      default: "form-control input-style border border-0"
    },
    index: Number,
    code: String,
    link: {
      type: String,
      default: "/etc/code/getCode"
    }
  })

  const handleUpdate = (label: string) => {
    emit("update", props.index, label)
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

<style scoped>
  .btn-outline-secondary-DropdownInput {
    --bs-btn-color: #adb5bd;
    --bs-btn-border-color: #adb5bd;
    --bs-btn-focus-shadow-rgb: 173, 181, 189;
    --bs-btn-active-border-color: #adb5bd;
    --bs-btn-active-shadow: inset 0 3px 5px rgba(0, 0, 0, 0.125);
    --bs-btn-disabled-color: #adb5bd;
    --bs-btn-disabled-bg: transparent;
    --bs-btn-disabled-border-color: #adb5bd;
    --bs-gradient: none;
  }
</style>