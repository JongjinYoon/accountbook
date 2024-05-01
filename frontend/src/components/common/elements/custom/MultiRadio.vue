<template>
  <div class="my-3">
    <div v-for="(item, index) in props.radioItems" :key="index" :class="{'form-check': true, 'form-check-inline': props.inline}">      
      <label class="form-check-label" :for="props.id + index">{{ item.label }}</label>
      <input type="radio" 
             :id="props.id + index" 
             :name="props.name" 
             class="form-check-input" 
             v-model="choiceValue" 
             :value="item.value" 
             required 
             :checked="item.checked" 
             @change="handleChange"
        >
    </div>
  </div>
</template>

<script lang="ts">
  export default { name: 'MultiRadio' }
</script>

<script setup lang="ts">
  import { defineModel } from 'vue';
  
  const choiceValue = defineModel()

  const props = defineProps({  
    radioItems: Object,
    id:{
      type: String,
      default: ""
    },
    name:{
      type: String,
      default: ""
    },
    inline:{
      type: Boolean,
      default: true
    }
  })

  const handleChange = (event: Event) => {
    const target = event.target as HTMLInputElement
    choiceValue.value = target.value
  };
</script>

<!-- sample -->
<!-- <template>
  <div class="my-3 row g-3">
    <RadioGroup :radioItems="radioItems" v-model="radioValue" :id="'use'" :name="'useYn'" />
  </div>
</template>

<script setup lang="ts">
  import MultiRadio from './common/MultiRadio.vue';
  import { ref } from 'vue';

  interface radioItem {
    label: String,
    value: String,
    checked?:Boolean
  }

  const radioItems = ref<Array<radioItem>>([
    {
      label: "사용",
      value: "Y",
      checked: true
    },
    {
      label: "미사용",
      value: "N"
    }
  ])

  const radioValue = ref('Y')

</script> -->