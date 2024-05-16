<template>
  <div class="row g-5 mt-2">    
    <div class="col-md-7 col-lg-8">
      <h4 class="mb-3">메뉴등록</h4>
      <form class="needs-validation" novalidate @submit.prevent>
        <div class="row g-3">
          <div class="col-sm-6">
            <Select v-model="state.form.type" 
                    :items="typeList" 
                    :label="'메뉴분류'" 
                    :id="'upperCode'" 
                    :isAll="false" 
                    :required="true"
                    :readonly="readonly"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.form.code" 
                   :label="'코드'" 
                   :id="'code'" 
                   :placeholder="'ex) T01'" 
                   :required="true"
                   :readonly="readonly"
            />
          </div>
        </div>
        <div class="my-3 row g-3">
          <div class="col-sm-6">
            <Input v-model="state.form.codeName" 
                   :label="'코드명'" 
                   :id="'codeName'" 
                   :placeholder="'ex) 메모지'" 
                   :required="true"
            />
          </div>
          <div class="col-sm-6">  
            <Input v-model="state.form.sort" 
                   :label="'정렬순서'" 
                   :id="'sort'" 
                   :placeholder="'ex) 1'" 
                   :required="true" 
                   :type="'number'"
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
  export default { name: 'RegistMenu' }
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
    value: number
  }

  const router = useRouter()
  const store = useStore()

  const data = ref({})
  const state = reactive({
    form: {
      menuTbPk: "",
      type: 0,
      menuCode:"",
      upperMenuCode:"ROOT",
      menuName:"",
      useYn:"Y",
      link: ""
    }
  })

  const typeList = ref<selectItem[]>([
    {
      label: "대메뉴",
      value: 1
    },
    {
      label: "소메뉴",
      value: 2
    }
  ])
  const readonly = ref(false)

  function getUpperCode() {
    getApi("/etc/code/getUpperCode", { upperCode: "ROOT" }).then((res) => {
      upperCodeList.value = common.setSelectItems(res.data)
    })
  }

  function search() {
    getApi("/etc/code/getCodeDetail", data.value).then((res) => {
      state.form.upperCode = res.data.upperCode

      state.form.codeName = res.data.codeName

      state.form.code = res.data.code

      state.form.useYn = res.data.useYn

      state.form.sort = res.data.sort
    })
  }

  function save() {
    postApi("/etc/code/registCode", state.form)
  }

  function deleteData() {
    postApi("/etc/code/deleteCode", state.form).then(() => {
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