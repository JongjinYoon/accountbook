<template>
  <div :class="{'form-check': true, 'form-check-inline': props.inline}">      
    <label class="form-check-label" :for="props.id">{{ props.label1 }}</label>
    <input type="radio" :id="props.id" :name="props.name" class="form-check-input" v-model="choiceValue" value="Y" required checked @change="handleChange">
  </div>
  <div :class="{'form-check': true, 'form-check-inline': props.inline}">      
    <label class="form-check-label" :for="'un' + props.id">{{ props.label2 }}</label>
    <input type="radio" :id="'un' + props.id" :name="props.name" class="form-check-input" v-model="choiceValue" value="N" required @change="handleChange">
  </div>
</template>

<script lang="ts">
  export default { name: 'TwoRadio' }
</script>

<script setup lang="ts">
  import { defineModel } from 'vue';
  
  const choiceValue = defineModel()

  const props = defineProps({  
    radioItems: Object,
    id:{
      type: String,
      default: "use"
    },
    name:{
      type: String,
      default: ""
    },
    label1:{
      type: String,
      default: ""
    },
    label2:{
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