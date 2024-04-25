<template>
    <input :type="props.type" 
           :id="props.id" 
           :name="props.name" 
           :class="props.inputClass"
           :placeholder="props.placeholder" 
           :required="props.required"
           :readonly="props.readonly"
           v-model="data" 
    >
</template>

<script lang="ts">
  export default { name: 'GridInput' }
  /* 한글 끝글자 잘리면 키보드 설정의 Microsoft IME 활성화 하면 됨 */
</script>

<script setup lang="ts">
  import { defineModel } from 'vue';
  const data = defineModel()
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
    }
  })
</script>