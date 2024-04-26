<template>
  <!-- eslint-disable -->
  <div class="row-grid" :class="colCountClass">
    <div v-for="(item, index) in props.gridHeader" 
         :key="index" 
         class="text-center border-top border-end border-bottom border-secondary" 
         :class="gridHeaderClass[index], 
          { 'rounded-start border-start': index == 0, 
            'rounded-end': index == props.gridHeader.length-1 }"
    >
      {{ item.label }}
    </div>
  </div>
</template>

<script lang="ts">
  export default { name: 'GridHeader' }
</script>

<script setup lang="ts">
  /* eslint-disable */
  import { PropType, computed, ref } from 'vue';

  interface headerItf {
    label: string,
    col?: string
  }

  const props = defineProps({
    colCount: {
        type: Number,
        default: 0
    },
    gridHeader: {
        type: Array as PropType<headerItf[]>
    }
  })

  const colCountClass = computed(() => {
    return "row-cols-" + props.colCount
  })

  const gridHeaderClass = computed(() => {
    const temp = ref<string[]>([])

    for(let i = 0; i < props.gridHeader.length; i++) {        
        if(props.gridHeader[i].col != null && props.gridHeader[i].col != 'undefined' && props.gridHeader[i].col != '') {
            temp.value[i] = "col-" + props.gridHeader[i].col
        }            
        else temp.value[i] = "col"
    }

    return temp.value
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