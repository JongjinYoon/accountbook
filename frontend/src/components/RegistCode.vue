<template>
  <div class="row g-5 mt-2">
    
    <div class="col-md-7 col-lg-8">
      <h4 class="mb-3">코드등록</h4>
      <form class="needs-validation" novalidate @submit.prevent>
        <div class="row g-3">
          <div class="col-sm-6">
            <Select v-model="state.form.upperCode" :label="'코드분류'" :id="'upperCode'" :isAll="false" :required="true"/>
          </div>
          <div class="col-sm-6">
            <Input v-model="state.form.code" :label="'코드'" :id="'code'" :placeholder="'ex) T01'" :required="true"/>
          </div>
        </div>
        <div class="my-3 row g-3">
          <div class="col-sm-6">
            <Input v-model="state.form.codeName" :label="'코드명'" :id="'codeName'" :placeholder="'ex) 메모지'" :required="true"/>
          </div>
          <div class="col-sm-6">  
            <div class="my-5">   
              <TwoRadio v-model="radioValue" :name="'useYn'" :label1="'사용'" :label2="'미사용'" />
            </div>   
          </div>  
        </div>
        <button class="w-10 btn btn-primary btn-lg" type="submit" @click="save()">저장</button>
      </form>
    </div>
  </div>
</template>

<script lang="ts">
  export default { name: 'RegistCode' }
</script>

<script setup lang="ts">
  import { postApi } from '@/assets/ts/plugins/axios';
  import Input from './common/Input.vue';
  import Select from './common/Select.vue';
  import TwoRadio from './common/TwoRadio.vue';
  import { reactive, ref } from 'vue';

  const state = reactive({
    form: {
      upperCode:"ROOT",
      codeName:"",
      code:"",
      useYn:""
    }
  })

  const radioValue = ref('Y')

  function save() {
    state.form.useYn = radioValue.value
    console.log(state.form)
    postApi("/common/registCode", state.form).then((res) => {
    })
  }
</script>

<style>
.container {
  max-width: 800px;
}
</style>