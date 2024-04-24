<template>
  <div class="row g-5 mt-2">    
    <div class="col-md-7 col-lg-8">
      <h4 class="mb-3">제품정보</h4>
      <form class="needs-validation" novalidate @submit.prevent>
        <div class="row g-3">
          <div class="col-sm-6">
            <Input v-model="state.form.goodsName" 
                   :label="'제품명'" 
                   :id="'goodsName'" 
                   :placeholder="'ex) 홈팩'" 
                   :required="true"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.form.manufactureDate" 
                   :label="'제작일시'" 
                   :id="'manufactureDate'" 
                   :placeholder="'ex) 2024.04'" 
                   :required="true"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.form.barcode" 
                   :label="'바코드'" 
                   :id="'barcode'" 
                   :required="true"
            />
          </div>
          <div class="col-sm-6">
            <Select v-model="state.form.itemCode" 
                    :items="itemCodeList" 
                    :label="'제품구분'" 
                    :id="'itemCode'" 
                    :isAll="false" 
                    :required="true"
                    :key="selectKey"
            />
          </div>
        </div>
        <h4 class="mb-3">제작업체정보</h4> 
        <div class="row g-3">
          <div class="col-sm-4">
            <Select v-model="state.form.companyCode" 
                    :items="companyCodeList" 
                    :label="'메인업체'" 
                    :id="'companyCode'" 
                    :isAll="false" 
                    :required="true"
                    :key="selectKey"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.form.designCnt" 
                   :label="'디자인 수'" 
                   :id="'designCnt'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.form.goodsCnt" 
                   :label="'제품 수량'" 
                   :id="'goodsCnt'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.form.totalProdCnt" 
                   :label="'총 제작 수량'" 
                   :id="'totalProdCnt'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.form.totalProdPrice" 
                   :label="'총 제작 단가'" 
                   :id="'totalProdPrice'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.form.goodsPrice" 
                   :label="'제품 단가'" 
                   :id="'goodsPrice'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
        </div>
          <div class="row justify-content-end">
            <div class="col-auto">
              <button class="w-10 btn btn-outline-primary" type="submit" @click="save()">저장</button>
            </div>
            <div class="col-auto">
              <button class="w-10 btn btn-outline-primary" type="submit" @click="deleteData()">삭제</button>
            </div>
            <div class="col-auto">
              <button class="w-10 btn btn-outline-primary" @click="back()">뒤로가기</button>
            </div>
          </div>
      </form>
    </div>
  </div>
</template>


<script lang="ts">
  export default { name: 'RegistCode' }
</script>

<script setup lang="ts">
  import { getApi, postApi } from '@/assets/ts/plugins/axios';
  import Input from './common/Input.vue';
  import Select from './common/Select.vue';
  import { computed, onMounted, reactive, ref } from 'vue';
  import { useRouter } from 'vue-router';
  import { useStore } from '@/assets/ts/plugins/store';

  interface selectItem {
    label: string,
    value: string
  }

  const router = useRouter()
  const store = useStore()

  const data = ref({})
  const state = reactive({
    form: {
      goodsName: "",
      manufactureDate: "",
      barcode: "",
      itemCode: "",
      companyCode: "",
      designCnt: 0,
      goodsCnt: 0,
      totalProdCnt: computed(() => {
        
      }),
      totalProdPrice: 0, 
      goodsPrice: 0,
    }
  })

  const upperCodeList = ref<selectItem[]>([])
  const selectKey = ref(0)
  const readonly = ref(false)

  function getUpperCode() {
    getApi("/common/getUpperCode").then((res) => {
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

  function search() {
    getApi("/common/getCodeDetail", data.value).then((res) => {
      state.form.upperCode = res.data.upperCode

      state.form.codeName = res.data.codeName

      state.form.code = res.data.code

      state.form.useYn = res.data.useYn

      state.form.sort = res.data.sort
    })
  }

  function save() {
    postApi("/common/registCode", state.form)
  }

  function deleteData() {
    postApi("/common/deleteCode", state.form).then(() => {
      back()
    })    
  }

  function back() {
    store.commit('setIsRouteBack', true)

    router.back()
  }

  onMounted(() => {
    if(history.state.searchParams != null && history.state.searchParams != 'undefined') {    
      data.value = JSON.parse(history.state.searchParams)

      readonly.value = true

      search()
    }
    
    getUpperCode()
  })
</script>

<style>

</style>
