<template>
  <div class="main-container">
    <div class="container">
      <div class="row justify-content-start">
        <form class="search-form" @submit.prevent @keydown.enter="search"><!-- form 내부 input에서 enter누르면 검색 가능-->
          <div class="row mb-3 align-items-start">
            <div class="col-md-3">
              <Input v-model="state.form.goodsName" :label="'상품명'" :type="'text'" :id="'goodsName'" />
            </div>
            <div class="col-md-3">
              <Input v-model="state.form.manufactureDate" :label="'제조연월'"/>
            </div>
            <div class="col-md-3">
              <Input v-model="state.form.configPackage" :label="'재질'"/>
            </div>
          </div>
          <div class="row justify-content-end">
            <div class="col-auto">
              <RouterButton :link="'/stock/registGoods'" :buttonName="'신규등록'" />
            </div>
            <div class="col-auto">
              <button class="btn btn-outline-secondary" @click="reset()">초기화</button>
            </div>
            <div class="col-auto">
              <button class="btn btn-outline-danger" @click="deleteAll()">선택삭제</button>
            </div>
            <div class="col-auto">
              <button class="btn btn-outline-primary" @click="search()">검색</button>
            </div>
          </div>
        </form>
      </div>
    </div>
  </div>
  <div class="vh-75 w-100">
    <Table :list="list"
           :link="'/stock/registGoods'" 
           :searchParams="searchParams" 
           :header="header" 
           :rowCount="rowCount"
           v-on:setCheckBox="setCheckBox"
    />
    <Pagination :items="items" 
                v-on:setViewList="setViewList" 
    />
  </div>
  </template>
  
  <script lang="ts">
    export default { name: 'GoodsList' }
  </script>
  
  <script setup lang="ts">
    import { onMounted, reactive, ref } from 'vue';
    import { getApi, postApi } from '@/assets/ts/plugins/axios';
    import Pagination from '@/components/common/Pagination.vue';
    import common from '@/assets/ts/lib/common';
    import Table from '@/components/common/elements/basic/Table.vue';
    import Input from '@/components/common/elements/basic/Input.vue';
    import RouterButton from '@/components/common/elements/custom/router/RouterButton.vue';
  
    interface Item {
      goodsCode: string,
      goodsName: string,
      manufactureDate: string,
      productCodeName: string,
      configPackage: string,
      mainCompanyCodeName: string,
      designCnt: number,
      totalProdCnt: number,
      totalProdPrice: number
    }
  
    interface Header {
      key: string,
      value: string
    }
  
    const state = reactive({
      form: {
        goodsName:"",
        manufactureDate:"",
        configPackage:""
      }
    })
    
    const items = ref<Item[]>([])
    const list = ref<Item[]>([])
    const checkedlist = ref<Item[]>([])
    const header = ref<Header[]>([
      {key: "goodsName", value: "상품명"},
      {key: "manufactureDate", value: "제조연월"},
      {key: "productCodeName", value: "제품구분"},
      {key: "configPackage", value: "구성 패키지"},
      {key: "mainCompanyCodeName", value: "메인업체"},
      {key: "designCnt", value: "디자인 수"},
      {key: "totalProdCnt", value: "총 제작 수량"},
      {key: "totalProdPrice", value: "총 제작 단가"}
    ])
    const rowCount = ref(0)
    const searchParams: Array<string> = ['goodsCode']  
  
    function setViewList(viewList: Array<Item>) {
      list.value.splice(0)
      
      list.value = viewList
    }

    function setCheckBox(param: Array<Item>) {
      checkedlist.value = param
    }
    
    function search() {
      state.form = common.sessionStorageInit(state.form)

      getApi("/stock/goods/getList", state.form).then((res) => {
        items.value.splice(0)
        
        items.value = res.data

        rowCount.value = items.value.length
      })
    }

    function deleteAll() {
      postApi("/stock/goods/deleteAll", checkedlist.value).then(() => {
        search()
      })
    }

    function reset() {
      common.reset(state.form)
      
      search()
    }
  
    onMounted(() => {
      search()
    })
  
  </script>
  
  <style scoped>    
  </style>
  