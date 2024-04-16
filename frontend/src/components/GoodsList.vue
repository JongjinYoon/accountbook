<template>
    <br>  
    <form class="d-flex" role="search" @submit.prevent>
      <div class="row g-3 align-items-center">
        <div class="col-auto me-2">
          <label for="goodsName" class="col-form-label">상품명</label>
        </div>
        <div class="col-auto me-2">
          <input type="text" id="goodsName" class="form-control" v-model="state.form.goodsName">
        </div>
        <div class="col-auto me-2">
          <label for="manufactureDate" class="col-form-label">제조연월</label>
        </div>
        <div class="col-auto me-2">
          <input type="text" id="manufactureDate" class="form-control me-2" v-model="state.form.manufactureDate">
        </div>
        <div class="col-auto me-2">
          <label for="texture" class="col-form-label">재질</label>
        </div>
        <div class="col-auto me-2">
          <input type="text" id="texture" class="form-control me-2" v-model="state.form.texture">
        </div>
        <div class="col-auto me-2">
          <label for="texture" class="col-form-label">재질</label>
        </div>
        <div class="col-auto me-2">
          <input type="text" id="texture" class="form-control me-2" v-model="state.form.texture">
        </div>        
      </div>
      <button class="btn btn-outline-success" @click="getData()">Search</button>
    </form>
    <br>
    <table class="table table-hover">
    <thead>
      <tr>
        <th scope="col" v-for="(item, index) in header" :key="index">{{ item.value }}</th>
      </tr>
    </thead>
    <tbody class="table-group-divider">
      <tr v-for="(item, index) in list" :key="index">
        <td v-for="(value, key) in item" :key="key" >{{ value }}</td>
      </tr>      
    </tbody>
  </table> 
    <Pagination v-if="isLoaded" :items="items" v-on:setViewList="setViewList" />
  </template>
  
  <script lang="ts">
    export default { name: 'mainContent' }
  </script>
  
  <script setup lang="ts">
    import { onMounted, reactive, ref } from 'vue';
    import Pagination from '@/components/common/Pagination.vue';
    import { getApi } from '@/assets/ts/plugins/axios';
    import common from '@/assets/ts/lib/common';
  
    interface Item {
      goodsName: string,
      manufactureDate: string,
      manufactureCountry: string,
      texture: string,
      parts: string,
      barcode: string,
      calculatePrice: string,
      businessCommission: string,
      salesPrice: string
    }
  
    interface Header {
      key: string,
      value: string
    }
  
    const state = reactive({
      form: {
        goodsName:"",
        manufactureDate:"",
        texture:""
      }
    })
    
    const items = ref<Item[]>([])
    const list = ref<Item[]>([])
    const header = ref<Header[]>([
      {key: "goodsName", value: "상품명"},
      {key: "manufactureDate", value: "제조연월"},
      {key: "manufactureCountry", value: "제조국"},
      {key: "texture", value: "재질"},
      {key: "parts", value: "구성(pcs)"},
      {key: "barcode", value: "바코드"},
      {key: "calculatePrice", value: "계산가"},
      {key: "businessCommission", value: "수수료"},
      {key: "salesPrice", value: "판매가"}
    ])
    const isLoaded = ref<boolean>(false)
  
    function setViewList(viewList: Array<Item>) {
      list.value.slice(0)
      list.value = viewList
      list.value = common.setTable(header.value, list.value)
    }  
  
    // function postData() {
    //   axios.post("/goods/regist").then((res) => {
    //     res.data
    //   })
    // }
    
    function getData() {
      getApi("/goods/getList", state.form).then((res) => {
        items.value.slice(0)
        items.value = res.data
        isLoaded.value = true
      })
    }
  
    onMounted(() => {
      getData()
    })
  
  </script>
  
  <style scoped>
  </style>
  