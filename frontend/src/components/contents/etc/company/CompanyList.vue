<template>
  <div class="main-container">
    <div class="container">
      <SearchGroup @search="search">
        <template v-slot:InputGroup>
          <div class="col-md-3">
            <Select v-model="state.form.comapnyType" 
                    :items="comapnyTypeList" 
                    :label="'업체분류'" 
                    :id="'comapnyType'"
                    :required="true" 
                    @change="search"
            />
          </div>
          <div class="col-md-6">
            <Input v-model="state.form.companyName" 
                    :label="'업체명'" 
                    :type="'text'" 
                    :id="'companyName'" 
            />
          </div>
        </template>
        <template v-slot:ButtonGroup>
          <div class="col-auto">
            <RouterButton :link="'/etc/company/registCompany'" 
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
                :link="'/etc/company/registCompany'" 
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
  export default { name: 'CompanyList' }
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
    companyCode: string,
    companyName: string,
    comapnyType: string,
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
      comapnyType: "",
      companyName: ""
    }
  })
  
  const items = ref<Item[]>([])
  const list = ref<Item[]>([])
  const checkedlist = ref<Item[]>([])
  const header = ref<Header[]>([
    {key: "companyName", value: "업체명"},
    {key: "comapnyTypeName", value: "업체분류"},
    {key: "useYn", value: "사용여부"}
  ])
  const rowCount = ref(0)
  const comapnyTypeList = ref<selectItem[]>([])
  const searchParams: Array<string> = ['companyCode']  

  function setViewList(viewList: Array<Item>) {
    list.value.splice(0)

    list.value = viewList

  }
  
  function setCheckBox(param: Array<Item>) {
    checkedlist.value = param
  }
  
  function search() {
    state.form = common.sessionStorageInit(state.form)

    getApi("/etc/company/getCompanyList", state.form).then((res) => {
      items.value.splice(0)

      items.value = res.data

      rowCount.value = items.value.length
    })
  }

  function getUpperCode() {
    getApi("/etc/code/getUpperCode", { upperCode: "COMPANY" }).then((res) => {
      for(let i = 0; i < res.data.length; i++) {
        const obj: selectItem = {
          label:"",
          value:""
        }

        obj.label = res.data[i].codeName

        obj.value = res.data[i].code

        comapnyTypeList.value.push(obj)
      }
    })
  }

  function deleteAll() {
    postApi("/etc/company/deleteAll", checkedlist.value).then(() => {
      getUpperCode()
      search()
    })
  }

  function reset() {
    state.form = common.reset(state.form)

    search()
  }

  onMounted(() => {
    getUpperCode()

    search()
  })

</script>
    