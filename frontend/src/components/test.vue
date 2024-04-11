<template>
    <h1>11111</h1>
</template>
<script setup lang="ts">
import { AxiosResponse } from 'axios';
import { inject, onMounted } from 'vue';

   const axios: any = inject('$axios')
   //const common: any = inject('$common')

   function get() {
    axios.get("/goods/getList").then((res: AxiosResponse) => {
      res
        //console.log(res.data)
    })
   }
   onMounted(() => {
     //common.fn_test()
    get()
  }) 
</script>