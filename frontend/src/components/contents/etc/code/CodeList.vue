<template>
  <div class="main-container">
    <div class="container">
      <div class="row justify-content-start">
        <form class="search-form" @submit.prevent @keydown.enter="search"><!-- form 내부 input에서 enter누르면 검색 가능-->
          <div class="row mb-3 align-items-start">                
            <div class="col-md-3">
              <Select v-model="state.form.upperCode" 
                      :items="upperCodeList" 
                      :label="'코드분류'" 
                      :id="'upperCode'" 
                      :isAll="false" 
                      :required="true" 
                      :key="selectKey" 
                      @change="search"
              />
            </div>
            <div class="col-md-6">
              <Input v-model="state.form.codeName" 
                     :label="'코드명'" 
                     :type="'text'" 
                     :id="'codeName'" 
              />
            </div>
          </div>
          <div class="row justify-content-end">
            <div class="col-auto">
              <RouterButton :link="'/etc/registCode'" 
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
          </div>
        </form>
      </div>
    </div>
  </div>
  <div class="vh-75 w-100">
    <ParamTable :list="list"
                :link="'/etc/registCode'" 
                :searchParams="searchParams" 
                :header="header" 
                :rowCount="rowCount"
                :key="tableKey"                
                v-on:setCheckBox="setCheckBox"
    />
    <Pagination :items="items" 
                :key="pageKey"
                v-on:setViewList="setViewList" 
    />
  </div>
</template>
    
<script lang="ts">
  export default { name: 'CodeList' }
</script>

<script setup lang="ts">
  import { onMounted, reactive, ref } from 'vue';
  import Pagination from '@/components/common/Pagination.vue';
  import { getApi, postApi } from '@/assets/ts/plugins/axios';
  import common from '@/assets/ts/lib/common';
  import ParamTable from '@/components/common/elements/custom/ParamTable.vue';
  import Input from '@/components/common/elements/basic/Input.vue';
  import RouterButton from '@/components/common/elements/custom/router/RouterButton.vue';
  import Select from '@/components/common/elements/basic/Select.vue';

  interface Item {
    upperCodeName: string,
    lowerCodeName: string,
    code: string,
    codeName: string,
    owner: string,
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
      upperCode: "ROOT",
      codeName: "",
      code: ""
    }
  })
  
  const items = ref<Item[]>([])
  const list = ref<Item[]>([])
  const checkedlist = ref<Item[]>([])
  const header = ref<Header[]>([
    {key: "upperCode", value: "상위코드명"},
    {key: "code", value: "코드"},
    {key: "codeName", value: "코드명"},
    {key: "owner", value: "사용자"},
    {key: "useYn", value: "사용여부"}
  ])
  const tableKey = ref(0)
  const pageKey = ref(0)  
  const selectKey = ref(0)
  const rowCount = ref(0)
  const upperCodeList = ref<selectItem[]>([])
  const searchParams: Array<string> = ['upperCode', 'code']  

  function setViewList(viewList: Array<Item>) {
    list.value.splice(0)

    list.value = viewList

    list.value = common.setTable(header.value, list.value)

    tableKey.value = tableKey.value++
  }
  
  function setCheckBox(param: Array<Item>) {
    checkedlist.value = param
  }
  
  function search() {
    state.form = common.sessionStorageInit(state.form)

    getApi("/common/getCode", state.form).then((res) => {
      items.value.splice(0)

      items.value = res.data

      rowCount.value = items.value.length

      pageKey.value = pageKey.value++
    })
  }

  function getUpperCode() {
    getApi("/common/getUpperCode", { upperCode: "ROOT" }).then((res) => {
      for(let i = 0; i < res.data.length; i++) {
        const obj: selectItem = {
          label:"",
          value:""
        }

        obj.label = res.data[i].codeName

        obj.value = res.data[i].code

        upperCodeList.value.push(obj)
      }

      selectKey.value++
    })
  }

  function deleteAll() {
    console.log(checkedlist.value)
    postApi("/common/deleteAll", checkedlist.value).then(() => {
      getUpperCode()
      search()
    })
  }

  function reset() {
    state.form.upperCode = "ROOT"

    state.form.codeName = ""

    search()
  }

  onMounted(() => {
    getUpperCode()

    search()
  })

</script>

<style scoped>    
</style>
    