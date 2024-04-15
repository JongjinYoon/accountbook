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
    </div>
    <button class="btn btn-outline-success" @click="getData()">Search</button>
  </form>
  <Table :list="list" :header="header" :key="currentPage" />
  <Pagination v-if="isLoaded" :items="items" v-on:setViewList="setViewList" />
</template>

<script lang="ts">
  export default { name: 'mainContent' }
</script>

<script setup lang="ts">
  import { onMounted, reactive, ref } from 'vue';
  import Pagination from '@/components/common/Pagination.vue';
  import Table from '@/components/common/Table.vue';
  import { getApi } from '@/assets/ts/plugins/axios';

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
    value: string,
    colspan?:number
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
  const currentPage = ref(0)

  function setViewList(viewList: Array<Item>, selectedPage: number) {
    list.value.slice(0)
    list.value = viewList
    console.log("main : ", list.value)
    currentPage.value = selectedPage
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

<!--option API-->
<!-- <script lang="ts">
  import { defineComponent, inject } from 'vue';
  import Pagination from '@/components/common/Pagination.vue';
  import Table from '@/components/common/Table.vue';
  import axios from 'axios';
  import test from './test.vue';

  interface item {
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

  interface header {
    key: string,
    value: string
  }
  
  export default defineComponent({
    name: 'mainContent',
    components: {
      Pagination,
      Table,
      test
    },
    data() {
      return {
        items: [] as Array<item>,
        viewList: [] as Array<item>,
        header: [
          {key: "goodsName", value: "상품명"},
          {key: "manufactureDate", value: "제조일자"},
          {key: "manufactureCountry", value: "제조국"},
          {key: "texture", value: "재질"},
          {key: "parts", value: "구성(pcs)"},
          {key: "barcode", value: "바코드"},
          {key: "calculatePrice", value: "계산가"},
          {key: "businessCommission", value: "수수료"},
          {key: "salesPrice", value: "판매가"}
        ] as Array<header>,
        tableKey: 0 as number, // 테이블 컴포넌트 리렌더링을 위한 키값 선언
        pageKey: 0 as number
      }      
    },
    methods: {
      setViewList(viewList: Array<item>) {
        this.viewList = viewList
        this.tableKey = this.tableKey + 1 // 키값을 변화시킴으로서 Table 컴포넌트 리렌더링
      },
      postData() {
        axios.post("/goods/regist").then((res) => {
          res.data
        })
      },
      getData() {
        axios.get("/goods/getList").then((res) => {
          this.items.splice(0)
          for(let i = 0; i < res.data.length; i++) {
            this.items.push(res.data[i])
          }
          this.pageKey = this.pageKey + 1 // 데이터 조회 후 키값을 변화시킴으로서 pagination.vue 컴포넌트 리렌더링(프로미스 콜백으로 데이터를 온전히 받아오면 리렌더링 해줘야 제대로 뜸 )
        })
      }
    },
    mounted() {
      this.getData()
    }
  })
</script> -->

