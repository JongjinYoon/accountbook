<template>
  <div class="main-container">
    <div class="container">
      <SearchGroup @search="search">
        <template v-slot:InputGroup>
          <div class="col-md-3">
            <Select v-model="state.form.upperMenuCode" 
                    :items="upperMenuCodeList" 
                    :label="'상위메뉴'" 
                    :id="'upperMenuCode'" 
                    :isAll="true" 
                    :required="true" 
                    @change="search"
            />
          </div>
          <div class="col-md-6">
            <Input v-model="state.form.menuName" 
                    :label="'메뉴명'" 
                    :type="'text'" 
                    :id="'menuName'" 
            />
          </div>
        </template>
        <template v-slot:ButtonGroup>
          <div class="col-auto">
            <RouterButton :link="'/etc/menu/registMenu'" 
                          :buttonName="'신규등록'" 
            />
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
        </template>
      </SearchGroup>
    </div>
  </div>
  <div class="vh-75 w-100">
    <Table :list="list"
                :link="'/etc/menu/registMenu'" 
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
  export default { name: 'MenuList' }
</script>

<script setup lang="ts">
  import { onMounted, reactive, ref } from 'vue';
  import Pagination from '@/components/common/Pagination.vue';
  import { getApi, postApi } from '@/assets/ts/plugins/axios';
  import common from '@/assets/ts/lib/common';
  import Table from '@/components/common/elements/basic/Table.vue';
  import Input from '@/components/common/elements/basic/Input.vue';
  import SearchGroup from '@/components/common/elements/custom/SearchGroup.vue';
  import RouterButton from '@/components/common/elements/custom/router/RouterButton.vue';
  import Select from '@/components/common/elements/basic/Select.vue';

  interface Item {
    menuTbPk: number,
    type: number,
    menuName: string,
    upperMenuCode: string,
    upperMenuCodeName: string,
    menuCode: string,
    link: string,
    userId: string,
    userName: string,
    useYn: string
  }

  interface selectItem {
    label: string,
    value: string
  }

  interface Header {
    key: string,
    value: string
  }

  const state = reactive({
    form: {
      upperMenuCode: "",
      menuName: ""
    }
  })
  
  const items = ref<Item[]>([])
  const list = ref<Item[]>([])
  const checkedlist = ref<Item[]>([])
  const header = ref<Header[]>([
    {key: "typeName", value: "메뉴타입"},
    {key: "menuName", value: "메뉴명"},
    {key: "upperMenuCode", value: "상위메뉴코드"},
    {key: "upperMenuCodeName", value: "상위메뉴명"},
    {key: "menuCode", value: "메뉴코드"},
    {key: "link", value: "링크"},
    {key: "useYn", value: "사용여부"},
    {key: "sort", value: "정렬순서"}
  ])
  const rowCount = ref(0)
  const upperMenuCodeList = ref<selectItem[]>([])
  const searchParams: Array<string> = ['menuTbPk']  

  function setViewList(viewList: Array<Item>) {
    list.value.splice(0)

    list.value = viewList
  }
  
  function setCheckBox(param: Array<Item>) {
    checkedlist.value = param
  }
  
  function search() {
    state.form = common.sessionStorageInit(state.form)

    getApi("/etc/menu/getMenuList", state.form).then((res) => {
      items.value.splice(0)

      items.value = res.data

      rowCount.value = items.value.length
    })
  }

  function getUpperMenuCode() {
    getApi("/etc/menu/getUpperMenuCode", { upperMenuCode: "ROOT" }).then((res) => {
      for(let i = 0; i < res.data.length; i++) {
        const obj: selectItem = {
          label:"",
          value:""
        }

        obj.label = res.data[i].menuName

        obj.value = res.data[i].menuCode

        upperMenuCodeList.value.push(obj)
      }
    })
  }

  function deleteAll() {
    postApi("/etc/menu/deleteAll", checkedlist.value).then(() => {
      getUpperMenuCode()
      search()
    })
  }

  function reset() {
    state.form = common.reset(state.form)

    search()
  }

  onMounted(() => {
    getUpperMenuCode()

    search()
  })

</script>
    