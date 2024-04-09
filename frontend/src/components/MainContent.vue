<template>
  <Table v-bind:viewList="viewList" v-bind:header="header" :key="tableKey" />
  <button @click="postData()"> sss </button>
  <Pagination v-bind:items="items" v-on:setViewList="setViewList" v-bind:key="pageKey" />
  <!-- <test /> -->
</template>

<script lang="ts">
  import { defineComponent } from 'vue';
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
</script>

