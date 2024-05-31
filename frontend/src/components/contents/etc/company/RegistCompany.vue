<template>
  <div class="row g-5 mt-2">    
    <div class="col-md-7 col-lg-8">
      <h4 class="mb-3">코드등록</h4>
      <form class="needs-validation" novalidate @submit.prevent>
        <div class="row g-3">
          <div class="col-sm-6">
            <Select v-model="state.form.companyType" 
                    :items="comapnyTypeList" 
                    :label="'업체분류'" 
                    :id="'companyType'" 
                    :isAll="false" 
                    :required="true"
                    :readonly="readonly"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.form.companyCode" 
                   :label="'업체코드'" 
                   :id="'companyCode'" 
                   :required="true"
                   :readonly="readonly"
            />
          </div>
        </div>
        <div class="my-3 row g-3">
          <div class="col-sm-6">
            <Input v-model="state.form.companyName" 
                   :label="'업체명'" 
                   :id="'companyName'" 
                   :required="true"
            />
          </div>
        </div>        
        <div class="row g-3">
          <div class="col-sm-6">
            <div class="my-5">   
              <Radio v-model="state.form.useYn" 
                        :name="'useYn'" 
                        :label1="'사용'" 
                        :label2="'미사용'" 
              />
            </div>
          </div>
        </div>
          <div class="row justify-content-end">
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
  export default { name: 'RegistCompany' }
</script>

<script setup lang="ts">
  import { getApi, postApi } from '@/assets/ts/plugins/axios';
  import Input from '@/components/common/elements/basic/Input.vue';
  import Select from '@/components/common/elements/basic/Select.vue';
  import Radio from '@/components/common/elements/basic/Radio.vue';
  import { onMounted, reactive, ref } from 'vue';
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
    form: {
      companyCode:"",
      companyName:"",
      companyType:"",
      useYn:"Y"
    }
  })
  
  const comapnyTypeList = ref<selectItem[]>([])
  const readonly = ref(false)

  function getUpperCode() {
    getApi("/etc/code/getUpperCode", { upperCode: "COMPANY" }).then((res) => {
      comapnyTypeList.value = common.setSelectItems(res.data)
    })
  }

  function search() {
    getApi("/etc/comapny/getComapnyDetail", data.value).then((res) => {
      state.form.companyCode = res.data.companyCode

      state.form.companyName = res.data.companyName

      state.form.companyType = res.data.companyType

      state.form.useYn = res.data.useYn

    })
  }

  function save() {
    postApi("/etc/comapny/registComapny", state.form)
  }

  function deleteData() {
    postApi("/etc/comapny/deleteComapny", state.form).then(() => {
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