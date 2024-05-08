<template>
    <!-- Modal -->
    <div class="modal fade modal-lg" :id="props.id" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
        <div class="modal-header">
            <h5 class="modal-title" id="exampleModalLabel">{{ props.title }}</h5>
            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <slot name="searchGroup"></slot>
            <hr>
            <slot name="table"></slot>
            <slot name="pagination"></slot>
        </div>
        <div class="modal-footer">
            <button type="button" class="btn btn-primary" data-bs-dismiss="modal" @click="emit('setData')">저장</button>
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">닫기</button>
        </div>
        </div>
    </div>
    </div>
</template>

<script lang="ts">
  export default { name: 'SearchModal' }
</script>

<script setup lang="ts">
  //import { defineModel } from 'vue';
  //const data = defineModel()
  const emit = defineEmits(["setData"])
  const props = defineProps({
    id: { 
      type: String, 
      default: ""
    },
    title: { 
      type: String, 
      default: ""
    },
    label: { 
      type: String, 
      default: ""
    }
  })
</script>

