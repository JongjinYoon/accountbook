<template>
  <div class="main-container">
    <div class="container">
      <div class="row justify-content-start">
        <form class="search-form" @submit.prevent @keydown.enter="getData"><!-- form 내부 input에서 enter누르면 검색 가능-->
          <div class="row mb-3 align-items-start">
            <div class="col-md-3">
              <label for="goodsName" class="form-label">상품명</label>
              <input type="text" class="form-control" id="goodsName" v-model="state.form.goodsName">
            </div>
            <div class="col-md-3">
              <label for="manufactureDate" class="form-label">제조연월</label>
              <input type="text" class="form-control" id="manufactureDate" v-model="state.form.manufactureDate">
            </div>
            <div class="col-md-3">
              <label for="texture" class="form-label">재질</label>
              <input type="text" class="form-control" id="texture" v-model="state.form.texture">
            </div>
            <SearchInput v-model="state" />
            <!-- <div class="col-md-3">
                <label for="category" class="form-label">카테고리</label>
                <select class="form-select" id="category">
                    <option value="">전체</option>
                    <option value="1">카테고리 1</option>
                    <option value="2">카테고리 2</option>
                    <option value="3">카테고리 3</option>
                </select>
            </div> -->
          </div>
          <div class="row justify-content-end">
            <div class="col-auto">
              <button class="btn btn-outline-success">
                <router-link to="/registGoods">신규등록</router-link>
              </button>
            </div>
            <div class="col-auto">
              <button class="btn btn-outline-success" @click="reset()">초기화</button>
            </div>
            <div class="col-auto">
              <button class="btn btn-outline-success" @click="getData()">검색</button>
            </div>
          </div>
        </form>
      </div>
    </div>
  </div>
  <div class="vh-75 w-100 p-3">
    <Table :list="list" :header="header" :key="tkey" />
    <Pagination :items="items" v-on:setViewList="setViewList" :key="tkey"/>
  </div>
  </template>
  
  <script lang="ts">
    export default { name: 'GoodsList' }
  </script>
  
  <script setup lang="ts">
    import { onMounted, reactive, ref } from 'vue';
    import Pagination from '@/components/common/Pagination.vue';
    import { getApi } from '@/assets/ts/plugins/axios';
    import common from '@/assets/ts/lib/common';
    import Table from '@/components/common/Table.vue';
    import SearchInput from './common/SearchInput.vue';
  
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
      },
      componentId: {
        goodsName:"goodsName",
        manufactureDate:"manufactureDate",
        texture:"texture"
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
    const tkey = ref(0)
    const pkey = ref(0)
  
    function setViewList(viewList: Array<Item>) {
      list.value.slice(0)
      list.value = viewList
      list.value = common.setTable(header.value, list.value)
      tkey.value = tkey.value++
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
        pkey.value = pkey.value++
      })
    }

    function reset() {
      state.form.goodsName = ""
      state.form.manufactureDate = ""
      state.form.texture = ""
      getData()
    }
  
    onMounted(() => {
      getData()
    })
  
  </script>
  
  <style scoped>    
  </style>
  