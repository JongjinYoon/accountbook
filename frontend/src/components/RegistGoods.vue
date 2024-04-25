<template>
  <div class="row g-5 mt-2">    
    <div class="col-md-7 col-lg-8">
      <form class="needs-validation" novalidate @submit.prevent>
        <div class="row g-3">
          <h4 class="mb-3">제품 정보</h4>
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
        <div class="my-3 row g-3">
          <h4 class="mb-3">제작 업체 정보</h4> 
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
        <div class="row g-3 my-3">
          <h4 class="mb-3">세부 디자인 항목</h4> 
          <div class="col-sm-12">
            <GridHeader :colCount="8" :colLabel="['번호', '사이즈', '재질', '수량', '개별단가', '구성수량', '제작업체', '제작사양']" />
            <div v-for="(item, index) in rowCount" class="row-grid row-cols-8">
              <div class="col text-center border border-secondary">
                {{ index + 1 }}
              </div>
              <div class="col text-center border border-secondary">
                <GridInput v-model="state.detailForm.size" 
                   :id="'size'" 
                   :required="true"
                />
              </div>
              <div class="col text-center border border-secondary">
                <GridSelect v-model="state.detailForm.texture" 
                        :items="textureList" 
                        :id="'texture'" 
                        :isAll="false" 
                        :required="true"
                        :key="selectKey"
                />
              </div>
              <div class="col text-center border border-secondary">
                <GridInput v-model="state.detailForm.detailCnt"
                   :id="'detailCnt'" 
                   :required="true"
                   :type="'number'"
                />
              </div>
              <div class="col text-center border border-secondary">
                <GridInput v-model="state.detailForm.eachPrice" 
                   :id="'eachPrice'" 
                   :required="true"
                />
              </div>
              <div class="col text-center border border-secondary">
                <GridInput v-model="state.detailForm.configCnt" 
                   :id="'configCnt'" 
                   :required="true"
                   :type="'number'"
                />
              </div>
              <div class="col text-center border border-secondary">
                <GridSelect v-model="state.detailForm.prodCompany" 
                        :items="prodCompanyList" 
                        :id="'prodCompany'" 
                        :isAll="false" 
                        :required="true"
                        :key="selectKey"
                />
              </div>
              <div class="col text-center border border-secondary">
                <GridInput v-model="state.detailForm.prodSpec" 
                   :id="'prodSpec'" 
                   :required="true"
                />
              </div>
            </div>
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
  export default { name: 'RegistGoods' }
</script>

<script setup lang="ts">
  import { getApi, postApi } from '@/assets/ts/plugins/axios';
  import Input from './common/Input.vue';
  import Select from './common/Select.vue';
  import GridHeader from './common/GridHeader.vue';
  import GridInput from './common/GridInput.vue';
  import GridSelect from './common/GridSelect.vue';
  import { computed, onMounted, reactive, ref } from 'vue';
  import { useRouter } from 'vue-router';
  import { useStore } from '@/assets/ts/plugins/store';
import common from '@/assets/ts/lib/common';

  interface selectItem {
    label: string,
    value: string
  }

  const router = useRouter()
  const store = useStore()

  const data = ref({})
  const state = reactive({
    masterForm: {
      goodsName: "",
      manufactureDate: "",
      barcode: "",
      itemCode: "I01",
      companyCode: "",
      designCnt: 0,
      goodsCnt: 0,
      totalProdCnt: computed(() => {
        return 0
      }),
      totalProdPrice: 0, 
      goodsPrice: 0,
    },
    detailForm: {
      size: "",
      texture: "",
      detailCnt: 0,
      eachPrice: "",
      configCnt: 0,
      prodCompany: "",
      prodSpec: ""
    }
  })

  const itemCodeList = ref<selectItem[]>([])
  const selectKey = ref(0)
  const readonly = ref(false)
  const rowCount = ref(5)

  function getItemCode() {
    getApi("/common/getItemCode").then((res) => {     
      itemCodeList.value = common.setSelectItems(res.data)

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
    
    getItemCode()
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
