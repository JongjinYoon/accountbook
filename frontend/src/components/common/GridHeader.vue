<template>
  <div class="row-grid" :class="colCountClass">
    <div v-for="item in props.colLabel" class="col text-center border border-secondary">{{ item }}</div>
  </div>
</template>

<script lang="ts">
  export default { name: 'GridHeader' }
</script>

<script setup lang="ts">
import { PropType, computed } from 'vue';

  const props = defineProps({
    colCount: {
        type: Number,
        default: 0
    },
    colLabel: {
        type: Array as PropType<string[]>,
        default: []
    }
  })

  const colCountClass = computed(() => {
    return "row-cols-" + props.colCount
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