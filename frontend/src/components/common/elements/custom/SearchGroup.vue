<template>
    <div class="row justify-content-start">
        <form class="search-form" @submit.prevent @keydown.enter="emit('search')"><!-- form 내부 input에서 enter누르면 검색 가능-->
          <div class="row mb-3 align-items-start">
            <slot name="InputGroup"></slot>
          </div>
          <div class="row justify-content-end">
            <slot name="ButtonGroup"></slot>
          </div>
        </form>
      </div>
</template>

<script lang="ts">
  export default { name: 'SearchGroup' }
</script>


<script setup lang="ts">
    const emit = defineEmits(['search'])
</script>