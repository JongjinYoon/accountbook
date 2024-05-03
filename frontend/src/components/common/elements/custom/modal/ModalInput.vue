<template>  
  <input :type="props.type" 
          :id="props.id" 
          :name="props.name" 
          class="form-control form-control-sm"
          :placeholder="props.placeholder" 
          v-model="data"
  >
</template>

<script lang="ts">
  export default { name: 'ModalInput' }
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
      type: String, Number,
      default: ""
    }
  })
</script>

