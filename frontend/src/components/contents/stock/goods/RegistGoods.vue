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
                   :readonly="readonly"
                   :required="true"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.masterForm.barcode" 
                   :label="'바코드'" 
                   :id="'barcode'" 
                   :required="true"
                   :readonly="true"
            />
          </div>
          <div class="col-sm-6">
            <Select v-model="state.masterForm.productCode" 
                    :items="productCodeList" 
                    :label="'제품구분'" 
                    :id="'productCode'" 
                    :isAll="false" 
                    :required="true"
                    :readonly="readonly"
                    @change="getBarcodeSeq"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.masterForm.goodsCode" 
                   :label="'상품코드'" 
                   :id="'goodsCode'" 
                   :required="true"
                   :readonly="true"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.masterForm.configPackage" 
                   :label="'구성패키지'" 
                   :id="'configPackage'" 
                   :required="true"
            />
          </div>
        </div>
        <hr class="my-3">
        <div class="my-3 row g-3 col-lg-8">
          <h4 class="mb-1">제작 업체 정보</h4> 
          <div class="col-sm-4">
            <Select v-model="state.masterForm.mainCompanyCode" 
                    :items="companyCodeList" 
                    :label="'메인업체'" 
                    :id="'mainCompanyCode'" 
                    :isAll="false" 
                    :required="true"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.designCnt" 
                   :label="'디자인 수'" 
                   :id="'designCnt'" 
                   :required="true"
                   :type="'number'"
                   :readonly="true"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.goodsCnt" 
                   :label="'제품 수량'" 
                   :id="'goodsCnt'" 
                   :required="true"
                   :type="'number'"
                   :readonly="true"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.totalProdCnt" 
                   :label="'총 제작 수량'" 
                   :id="'totalProdCnt'" 
                   :required="true"
                   :type="'number'"
                   :readonly="true"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.totalProdPrice" 
                   :label="'총 제작 단가'" 
                   :id="'totalProdPrice'" 
                   :required="true"
                   :type="'number'"
                   :readonly="true"
            />
          </div>
          <div class="col-sm-4">
            <Input v-model="state.masterForm.goodsPrice" 
                   :label="'제품 단가'" 
                   :id="'goodsPrice'" 
                   :required="true"
                   :type="'number'"
                   :readonly="true"
            />
          </div>
        </div>
        <hr class="my-3">
        <div class="my-3 row g-3">          
          <div class="row justify-content-between">
            <div class="col-auto">
              <h4 class="mb-1">세부 디자인 항목</h4> 
            </div>
            <!-- <div class="col-auto align-self-end">
              <div class="row">
              <div class="col-auto">
                <button class="w-10 btn btn-outline-primary rounded-pill" @click="addRow()">행추가</button>
              </div>
              <div class="col-auto">
                <button class="w-10 btn btn-outline-danger rounded-pill" @click="deleteRow()">행삭제</button>
              </div>
            </div>
            </div> -->
          </div>              
          <div class="col-sm-12">           
            <GridHeader :colCount="8" :gridHeader="gridHeader" />
            <div v-for="(item, index) in rowCount" :key="index" class="row-grid">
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
                <div class="col text-center border-bottom border-end border-secondary rounded-end">
                <DropdownInput v-model="state.detailForm[index].texture"  
                               :id="'textureCode'"
                               :items="textureCodeList"
                               :index="index"
                               :required="true"
                               @update="setTextureCode"
                />
              </div>
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridInput v-model="state.detailForm[index].detailCnt"
                           :id="'detailCnt'" 
                           :required="true"
                           :type="'number'"
                           :placeholder="'0'"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridInput v-model="state.detailForm[index].eachPrice" 
                           :id="'eachPrice'" 
                           :required="true"
                           :type="'number'"
                           :placeholder="'0'"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridInput v-model="state.detailForm[index].configCnt" 
                           :id="'configCnt'" 
                           :required="true"
                           :type="'number'"
                           :placeholder="'0'"
                />
              </div>
              <div class="col text-center border-bottom border-end border-secondary">
                <GridSelect v-model="state.detailForm[index].subCompanyCode" 
                            :items="companyCodeList" 
                            :id="'subCompanyCode'" 
                            :isAll="false" 
                            :required="true"
                />
              </div>
              <div class="col col text-center border-bottom border-end border-secondary">
                <DropdownInput v-model="state.detailForm[index].spec" 
                               :id="'spec'"
                               :items="specCodeList"
                               :index="index"
                               :required="true"
                               @update="setSpec"
                />
              </div>
              <div class="col-1 text-center border-bottom border-end border-secondary rounded-end">
                <button type="button" class="btn-close mt-2" aria-label="Close" @click="deleteRow(index)"></button>
              </div>
            </div>
            <div class="row-grid mt-2 row-cols-8 justify-content-center"><button class="btn btn-outline-success" data-bs-toggle="modal" data-bs-target="#searchModal" @click="searchModal">+</button></div>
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
  <SearchModal :id="'searchModal'" :title="'세부 디자인항목 조회'" @setData="addRow">
    <template v-slot:searchGroup>
      <ModalSearchGroup @searchModal="searchModal">      
        <div class="col-md-3">
          <ModalSelect v-model="state.modalForm.productCode" :items="productCodeList" :label="'제품구분'" :id="'productCode'" />
        </div>  
        <div class="col-md-3">
          <ModalSelect v-model="state.modalForm.subCompanyCode" :items="companyCodeList" :label="'제작업체'" :id="'subCompanyCode'" />
        </div>     
        <div class="col-md-3">
          <ModalInput v-model="state.modalForm.goodsCode" :type="'text'" :id="'goodsCode'" :placeholder="'상품코드'"/>
        </div>
      </ModalSearchGroup>
    </template>
    <template v-slot:table>
      <ModalTable :list="list"
                  :header="header" 
                  :rowCount="tableRowCount"
                  v-on:setCheckBox="setCheckBox"
      />
    </template>
  </SearchModal>
</template>

<script lang="ts">
  export default { name: 'RegistGoods' }
</script>

<script setup lang="ts">
  import { getApi, postApi } from '@/assets/ts/plugins/axios';
  import { onMounted, reactive, ref, watchEffect } from 'vue';
  import { useRouter } from 'vue-router';
  import { useStore } from '@/assets/ts/plugins/store';
  import Input from '@/components/common/elements/basic/Input.vue';
  import Select from '@/components/common/elements/basic/Select.vue';
  import GridHeader from '@/components/common/elements/custom/grid/GridHeader.vue';
  import GridInput from '@/components/common/elements/custom/grid/GridInput.vue';
  import GridSelect from '@/components/common/elements/custom/grid/GridSelect.vue';
  import DropdownInput from '@/components/common/elements/custom/DropdownInput.vue';
  import SearchModal from '@/components/common/elements/custom/modal/SearchModal.vue';
  import ModalInput from '@/components/common/elements/custom/modal/ModalInput.vue';
  import ModalSearchGroup from '@/components/common/elements/custom/modal/ModalSearchGroup.vue';
  import ModalSelect from '@/components/common/elements/custom/modal/ModalSelect.vue';
  import ModalTable from '@/components/common/elements/custom/modal/ModalTable.vue';
  import common from '@/assets/ts/lib/common';

  interface Item {
    goodsDetailCode: string,
    size: string,
    texture: string,
    detailCnt: number,
    eachPrice: number,
    configCnt: number,
    subCompanyCode: string,
    spec: string
  }

  interface Header {
    key: string,
    value: string
  }

  interface selectItem {
    label: string,
    value: string
  }

  interface gridHeaderItf {
    label: string,
    col?: string
  }

  const items = ref<Item[]>([])
  const list = ref<Item[]>([])
  const checkedlist = ref<Item[]>([])
  const router = useRouter()
  const store = useStore()
  const data = ref({})
  const rowCount = ref(0)
  const tableRowCount = ref(0)
  const today = new Date()
  const state = reactive({
    masterForm: {
      goodsName: "",
      manufactureDate: today.getFullYear() + "." + String(today.getMonth() + 1).padStart(2, '0'),
      barcode: 0,
      productCode: "P00",
      goodsCode: "",
      configPackage: "",
      mainCompanyCode: "C01",
      designCnt: rowCount.value,
      goodsCnt: 0,
      totalProdCnt: 0,
      totalProdPrice: 0, 
      goodsPrice: 0,
    },
    /* fill함수는 동일한 객체를 참조하기 때문에 배열의 모든 요소가 같은 반응성을 갖게됨 */
    detailForm: Array.from({ length: rowCount.value }, () => ({
      goodsDetailCode: "",
      size: "",
      texture: "",
      detailCnt: null as number,
      eachPrice: null as number,
      configCnt: null as number,
      subCompanyCode: "C01",
      productCode: "",
      spec: ""
    })),
    modalForm: {
      productCode: "",
      subCompanyCode: "",
      goodsCode: ""
    }
  })
  const header = ref<Header[]>([
    {key: "size", value: "사이즈"},
    {key: "texture", value: "재질"},
    {key: "detailCnt", value: "수량"},
    {key: "eachPrice", value: "개별단가"},
    {key: "configCnt", value: "구성수량"},
    {key: "subCompanyCodeName", value: "제작업체"},
    {key: "spec", value: "제작사양"}
  ])
  const gridHeader = ref<gridHeaderItf[]>([
    { label: '번호', col: "1" }, 
    { label: '사이즈'}, 
    { label: '재질'}, 
    { label: '수량'}, 
    { label: '개별단가'},
    { label: '구성수량'}, 
    { label: '제작업체'}, 
    { label: '제작사양'},
    { label: '삭제', col: "1" }
  ])
  const productCodeList = ref<selectItem[]>([])
  const companyCodeList = ref<selectItem[]>([])
  const textureCodeList = ref<selectItem[]>([])
  const specCodeList = ref<selectItem[]>([])
  const barcodeSeq = ref("")
  const readonly = ref(false)
  const isUpdate = ref(true) // update 초기값을 false로 해놓을 경우 search() 전에 watchEffect가 먼저 실행되어 바코드와 상품코드가 신규코드로 생성되어 초기값 true로 설정

  // 반응형 데이터의 값 변경 이벤트 발생 시 처리 로직
  watchEffect(() => {
    if(isUpdate.value) {
      state.masterForm.goodsCode = "M" + state.masterForm.manufactureDate.replace(/\./g, "") + state.masterForm.productCode + barcodeSeq.value // M + 제작일시 + 제품코드 + 바코드 끝 4자리

      state.masterForm.barcode = Number("8802112" + state.masterForm.productCode.slice(-2) + barcodeSeq.value)
    }    

    state.masterForm.designCnt = rowCount.value

    state.masterForm.goodsCnt = Math.floor(state.detailForm.reduce((total, item) => Math.min(total, item.detailCnt), Infinity)/2) // 최소수량 / 2에서 소수점 버림

    state.masterForm.totalProdPrice = state.detailForm.reduce((total, item) => total + item.eachPrice, 0) // 개별단가 합

    state.masterForm.goodsPrice = state.masterForm.totalProdPrice / state.masterForm.goodsCnt // 제품단가 = 총 제작 단가 / 제품 수량

    state.masterForm.totalProdCnt = state.detailForm.reduce((total, item) => total + item.detailCnt, 0)
  })

  function initComponent() {
    if(history.state.searchParams != null && history.state.searchParams != 'undefined') {    
      data.value = JSON.parse(history.state.searchParams)

      readonly.value = true

      search()
    }

    isUpdate.value = false
    
    getProductCode()

    getCompanyCode()

    getTextureCode()

    getSpec()

    getBarcodeSeq()
  }

  function getProductCode() {
    getApi("/etc/code/getUpperCode", { upperCode: "PRODUCT" }).then((res) => {     
      productCodeList.value = common.setSelectItems(res.data)
    })
  }

  function getCompanyCode() {
    getApi("/etc/code/getUpperCode", { upperCode: "COMPANY" }).then((res) => {     
      companyCodeList.value = common.setSelectItems(res.data)
    })
  }

  function getTextureCode() {
    getApi("/etc/code/getUpperCode", { upperCode: "TEXTURE" }).then((res) => {     
      textureCodeList.value = common.setSelectItems(res.data)
    })
  }

  function getSpec() {
    getApi("/etc/code/getUpperCode", { upperCode: "SPEC" }).then((res) => {     
      specCodeList.value = common.setSelectItems(res.data)
    })
  }

  function getBarcodeSeq() {
    getApi("/stock/goods/getBarcodeSeq", { productCode: state.masterForm.productCode }).then((res) => {     
      barcodeSeq.value = res.data
    })
  }

  function setViewList(viewList: Array<Item>) {
    list.value.splice(0)
    
    list.value = viewList
  }

  function setCheckBox(param: Array<Item>) {
    checkedlist.value = param
  }

  function setSpec(index: number, label: string) {
    state.detailForm[index].spec = label
  }

  function setTextureCode(index: number, label: string) {
    state.detailForm[index].texture = label
  }

  function addRow() {
    // state.detailForm.push({
    //   goodsDetailCode: "",
    //   size: "",
    //   texture: "T01",
    //   detailCnt: null,
    //   eachPrice: null,
    //   configCnt: null,
    //   subCompanyCode: "C01",
    //   productCode: "",
    //   spec: ""
    // })

    // rowCount.value++
  }

  function deleteRow(index: number) {
    postApi("/stock/goods/deleteRow", state.detailForm[index])

    state.detailForm.splice(index, 1)

    rowCount.value--
  }

  function search() {
    getApi("/stock/goods/getGoodsDetail", data.value).then((res) => {      
      state.masterForm = res.data.masterForm

      res.data.detailForm.forEach((element: any, index: number) => {
        state.detailForm[index] = element
      })
    })
  }

  function searchModal() {
    getApi("/stock/goods/getGoodsModal", state.modalForm).then((res) => {
        items.value.splice(0)
        
        items.value = res.data

        tableRowCount.value = items.value.length
      })
  }

  function save() {
    postApi("/stock/goods/regist", state)
  }

  function deleteData() {
    postApi("/stock/goods/deleteGoods", state.masterForm).then(() => {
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
