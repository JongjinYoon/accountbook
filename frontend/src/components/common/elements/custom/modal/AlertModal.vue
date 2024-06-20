<template>
  <!-- Modal -->
  <div v-if="props.visible" class="modal fade" id="alertModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <h1 class="modal-title fs-5" id="exampleModalLabel">알림</h1>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
          {{ props.msg }}
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">닫기</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
  export default { name: 'AlertModal' }
</script>

<script setup lang="ts">
  const props = defineProps({
    msg: { 
      type: String, 
      default: ""
    },
    visible: {
      type: Boolean,
      default: false
    }
  })
</script>

