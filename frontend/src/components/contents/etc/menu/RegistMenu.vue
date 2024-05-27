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
                    :id="'type'" 
                    :isAll="false" 
                    :required="true"
            />
          </div>
          <div class="col-sm-6">
            <Input v-model="state.form.menuName" 
                   :label="'메뉴명'" 
                   :id="'menuName'" 
                   :placeholder="'ex) 상품등록'" 
                   :required="true"
            />
          </div>
        </div>
        <div class="my-3 row g-3">
          <div class="col-sm-6">
            <Select v-model="state.form.upperMenuCode" 
                    :items="upperMenuCodeList" 
                    :label="'상위메뉴'" 
                    :id="'upperMenuCode'" 
                    :isAll="false" 
                    :required="true"
            />
          </div>
          <div class="col-sm-6">  
            <Input v-model="state.form.menuCode" 
                   :label="'메뉴코드'" 
                   :id="'menuCode'" 
                   :placeholder="'ex) L31'" 
                   :required="true" 
            />               
          </div>  
        </div>        
        <div class="row g-3">
          <div class="col-sm-6">  
            <Input v-model="state.form.link" 
                   :label="'링크'" 
                   :id="'link'" 
                   :placeholder="'ex) /stock/goods/goodsList'" 
                   :required="true" 
            />               
          </div>
          <div class="col-sm-6">  
            <Input v-model="state.form.sort" 
                   :label="'정렬순서'" 
                   :id="'sort'" 
                   :required="true" 
            />               
          </div> 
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

  interface selectItem {
    label: string,
    value: number | string
  }

  const router = useRouter()
  const store = useStore()

  const data = ref({})
  const state = reactive({
    form: {
      menuTbPk: "",
      type: 1,
      menuCode:"",
      upperMenuCode:"ROOT",
      menuName:"",
      useYn:"Y",
      link: "",
      sort: 0
    }
  })
  const upperMenuCodeList = ref<selectItem[]>([])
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

  function search() {
    getApi("/etc/menu/getMenuDetail", data.value).then((res) => {
      state.form.menuTbPk = res.data.menuTbPk

      state.form.type = res.data.type

      state.form.menuCode = res.data.menuCode

      state.form.upperMenuCode = res.data.upperMenuCode

      state.form.menuName = res.data.menuName

      state.form.link = res.data.link

      state.form.useYn = res.data.useYn

      state.form.sort = res.data.sort
    })
  }
 
  function save() {
    postApi("/etc/menu/registMenu", state.form)
  }

  function deleteData() {
    postApi("/etc/menu/deleteMenu", state.form).then(() => {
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
    
    getUpperMenuCode()
  })
</script>

<style>

</style>