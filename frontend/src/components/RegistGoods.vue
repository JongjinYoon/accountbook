<template>
  <div class="row g-5 mt-2 mb-5">    
    <div class="col-md-7 col-lg-12">
      <form class="needs-validation" novalidate @submit.prevent>
        <div class="mb-3 row g-3 col-lg-8">
          <h4 class="mb-1">제품 정보</h4>
          <div class="col-sm-6">
            <Input v-model="state.masterForm.goodsName" 
                   :label="'제품명'" 
                   :id="'goodsName'" 
                   :placeholder="'ex) 홈팩'" 
                   :required="true"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.masterForm.manufactureDate" 
                   :label="'제작일시'" 
                   :id="'manufactureDate'" 
                   :placeholder="'ex) 2024.04'" 
                   :required="true"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.masterForm.barcode" 
                   :label="'바코드'" 
                   :id="'barcode'" 
                   :required="true"
            />
          </div>
          <div class="col-sm-6">
            <Select v-model="state.masterForm.itemCode" 
                    :items="itemCodeList" 
                    :label="'제품구분'" 
                    :id="'itemCode'" 
                    :isAll="false" 
                    :required="true"
                    :key="selectKey"
            />
          </div>
        </div>
        <hr class="my-3">
        <div class="my-3 row g-3 col-lg-8">
          <h4 class="mb-1">제작 업체 정보</h4> 
          <div class="col-sm-4">
            <Select v-model="state.masterForm.companyCode" 
                    :items="companyCodeList" 
                    :label="'메인업체'" 
                    :id="'companyCode'" 
                    :isAll="false" 
                    :required="true"
                    :key="selectKey"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.designCnt" 
                   :label="'디자인 수'" 
                   :id="'designCnt'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.goodsCnt" 
                   :label="'제품 수량'" 
                   :id="'goodsCnt'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.totalProdCnt" 
                   :label="'총 제작 수량'" 
                   :id="'totalProdCnt'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.totalProdPrice" 
                   :label="'총 제작 단가'" 
                   :id="'totalProdPrice'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.goodsPrice" 
                   :label="'제품 단가'" 
                   :id="'goodsPrice'" 
                   :required="true"
                   :type="'number'"
            />
          </div>
        </div>
        <hr class="my-3">
        <div class="my-3 row g-3">          
          <div class="row justify-content-between">
            <div class="col-auto">
              <h4 class="mb-1">세부 디자인 항목</h4> 
            </div>
            <div class="col-auto align-self-end">
              <div class="row">
              <div class="col-auto">
                <button class="w-10 btn btn-outline-primary rounded-pill" @click="addRow()">행추가</button>
              </div>
              <div class="col-auto">
                <button class="w-10 btn btn-outline-danger rounded-pill" @click="deleteRow()">행삭제</button>
              </div>
            </div>
            </div>
          </div>
          <div class="col-sm-12">
            <GridHeader :colCount="8" :gridHeader="gridHeader" />
            <div v-for="(item, index) in rowCount" :key="index" class="row-grid row-cols-8">
              <div class="col-1 text-center border-bottom border-end border-start border-secondary rounded-start">
                {{ item }}
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridInput v-model="state.detailForm[index].size" 
                           :id="'size'" 
                           :required="true"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridSelect v-model="state.detailForm[index].textureCode" 
                            :items="textureCodeList" 
                            :id="'textureCode'" 
                            :isAll="false" 
                            :required="true"
                            :key="selectKey"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridInput v-model="state.detailForm[index].detailCnt"
                           :id="'detailCnt'" 
                           :required="true"
                           :type="'number'"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridInput v-model="state.detailForm[index].eachPrice" 
                           :id="'eachPrice'" 
                           :required="true"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridInput v-model="state.detailForm[index].configCnt" 
                           :id="'configCnt'" 
                           :required="true"
                           :type="'number'"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridSelect v-model="state.detailForm[index].prodCompanyCode" 
                            :items="companyCodeList" 
                            :id="'prodCompanyCode'" 
                            :isAll="false" 
                            :required="true"
                            :key="selectKey"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary rounded-end">
                <DropdownInput v-model="state.detailForm[index].specCode" 
                               :label="'제품사양'" 
                               :id="'specCode'"
                               :items="specCodeList"
                               :index="index"
                               :required="true"
                               @update="setSpecCode"
                />
              </div>
            </div>
          </div>
        </div>
        <div class="row mb-6 justify-content-end">
          <div class="col-auto">
            <button class="w-10 btn btn-outline-primary" type="submit" @click="save()">저장</button>
          </div>
          <div class="col-auto">
            <button class="w-10 btn btn-outline-danger" type="submit" @click="deleteData()">삭제</button>
          </div>
          <div class="col-auto">
            <button class="w-10 btn btn-outline-secondary" @click="back()">뒤로가기</button>
          </div>
        </div>
      </form>
    </div>
  </div>
</template>


<script lang="ts">
  export default { name: 'RegistGoods' }
</script>

<script setup lang="ts">
  import { getApi, postApi } from '@/assets/ts/plugins/axios';
  import { computed, onMounted, reactive, ref } from 'vue';
  import { useRouter } from 'vue-router';
  import { useStore } from '@/assets/ts/plugins/store';
  import Input from './common/Input.vue';
  import Select from './common/Select.vue';
  import GridHeader from './common/GridHeader.vue';
  import GridInput from './common/GridInput.vue';
  import GridSelect from './common/GridSelect.vue';
  import DropdownInput from './common/DropdownInput.vue';
  import common from '@/assets/ts/lib/common';

  interface selectItem {
    label: string,
    value: string
  }

  interface gridHeaderItf {
    label: string,
    col?: string
  }

  const router = useRouter()
  const store = useStore()
  const data = ref({})  
  const rowCount = ref(5)
  const state = reactive({
    masterForm: {
      goodsName: "",
      manufactureDate: "",
      barcode: "",
      itemCode: "I01",
      companyCode: "C01",
      designCnt: 0,
      goodsCnt: 0,
      totalProdCnt: computed(() => {
        return 0
      }),
      totalProdPrice: 0, 
      goodsPrice: 0,
    },
    // detailForm: Array(rowCount.value).fill({
    //               size: "",
    //               textureCode: "T01",
    //               detailCnt: 0,
    //               eachPrice: "",
    //               configCnt: 0,
    //               prodCompanyCode: "C01",
    //               specCode: "lll"
    //             }) /* fill함수는 동일한 객체를 참조하기 때문에 배열의 모든 요소가 같은 반응성을 갖게됨 */
    detailForm: Array.from({ length: rowCount.value }, () => ({
      size: "",
      textureCode: "T01",
      detailCnt: 0,
      eachPrice: "",
      configCnt: 0,
      prodCompanyCode: "C01",
      specCode: ""
    }))
  })
  const gridHeader = ref<gridHeaderItf[]>([
    { label: '번호', col: "1" }, 
    { label: '사이즈'}, 
    { label: '재질'}, 
    { label: '수량'}, 
    { label: '개별단가'},
    { label: '구성수량'}, 
    { label: '제작업체'}, 
    { label: '제작사양'}
  ])
  const itemCodeList = ref<selectItem[]>([])
  const companyCodeList = ref<selectItem[]>([])
  const textureCodeList = ref<selectItem[]>([])
  const specCodeList = ref<selectItem[]>([])
  const selectKey = ref(0)
  const readonly = ref(false)

  function initComponent() {
    if(history.state.searchParams != null && history.state.searchParams != 'undefined') {    
      data.value = JSON.parse(history.state.searchParams)

      readonly.value = true

      search()
    }
    
    getItemCode()

    getCompanyCode()

    getTextureCode()

    getSpecCode()
  }

  function getItemCode() {
    getApi("/common/getUpperCode", { upperCode: "ITEM" }).then((res) => {     
      itemCodeList.value = common.setSelectItems(res.data)

      selectKey.value++
    })
  }

  function getCompanyCode() {
    getApi("/common/getUpperCode", { upperCode: "COMPANY" }).then((res) => {     
      companyCodeList.value = common.setSelectItems(res.data)

      selectKey.value++
    })
  }

  function getTextureCode() {
    getApi("/common/getUpperCode", { upperCode: "TEXTURE" }).then((res) => {     
      textureCodeList.value = common.setSelectItems(res.data)

      selectKey.value++
    })
  }

  function getSpecCode() {
    getApi("/common/getUpperCode", { upperCode: "SPEC" }).then((res) => {     
      specCodeList.value = common.setSelectItems(res.data)

      selectKey.value++
    })
  }

  function setSpecCode(index: number, label: string) {
    console.log(index, " : ", label)
    state.detailForm[index].specCode = label
  }

  function addRow() {
    state.detailForm.push({
      size: "",
      textureCode: "T01",
      detailCnt: 0,
      eachPrice: "",
      configCnt: 0,
      prodCompanyCode: "C01",
      specCode: ""
    })

    rowCount.value++
  }

  function deleteRow() {
    state.detailForm.pop()

    rowCount.value--
  }

  function search() {
    getApi("/common/getCodeDetail", data.value).then((res) => {
      // state.form.upperCode = res.data.upperCode

      // state.form.codeName = res.data.codeName

      // state.form.code = res.data.code

      // state.form.useYn = res.data.useYn

      // state.form.sort = res.data.sort
    })
  }

  function save() {
    postApi("/common/registCode", state.masterForm)
  }

  function deleteData() {
    postApi("/common/deleteCode", state.masterForm).then(() => {
      back()
    })    
  }

  function back() {
    store.commit('setIsRouteBack', true)

    router.back()
  }

  onMounted(() => {
    initComponent()
  })
</script>

<style scoped>
  .row-grid {
    --bs-gutter-x: 1.5rem;
    --bs-gutter-y: 0;
    display: flex;
    flex-wrap: wrap;
    margin-top: calc(-1* var(--bs-gutter-y));
  }
</style>
