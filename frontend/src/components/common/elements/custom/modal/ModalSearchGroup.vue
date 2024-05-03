<template>
    <div class="row justify-content-start">
        <form @submit.prevent @keydown.enter="$emit('searchModal')"><!-- form 내부 input에서 enter누르면 검색 가능-->
          <div class="row mb-3 align-items-start">
                <slot></slot>       
            <div class="col-md-3">
              <button class="btn btn-modal-search btn-outline-primary" @click="$emit('searchModal')">검색</button>
            </div>            
          </div>          
        </form>
      </div>
</template>

<script lang="ts">
  export default { name: 'ModalSearchGroup' }
</script>


<script setup lang="ts">
    const emit = defineEmits(['searchModal'])
</script>

<style scoped>
  .btn-modal-search {
    --bs-btn-padding-y: 0.25rem;
    --bs-btn-padding-x: 0.5rem;
    --bs-btn-border-radius: 0.844em;
  }
</style>