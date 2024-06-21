<template>  
  <Transition name="modal">
    <div v-if="props.visible" class="modal-mask">
      <div class="modal-container">
        <div class="modal-header">
          <h3>알림</h3>
        </div>

        <div class="modal-body">
          <slot name="body">{{ props.msg }}</slot>
        </div>

        <div class="modal-footer">
          <slot name="footer">
            <button
              class="btn btn-secondary"
              @click="close()"
            >닫기</button>
          </slot>
        </div>
      </div>
    </div>
  </Transition>
</template>

<script lang="ts">
  export default { name: 'AlertModal' }
</script>

<script setup lang="ts">
  const emit = defineEmits(['close'])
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

  function close() {
    emit("close")
  }
</script>

<style scoped>
.modal-mask {
  position: fixed;
  z-index: 9998;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  transition: opacity 0.3s ease;
}

.modal-container {
  width: 500px; /* Increase the width to 500px */
  margin: auto;
  padding: 20px 30px;
  background-color: #fff;
  border-radius: 10px; /* Make the corners more rounded */
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.33);
  transition: all 0.3s ease;
}

.modal-header h3 {
  margin-top: 0;
  color: #42b983;
}

.modal-body {
  margin: 20px 0;
}

.modal-default-button {
  float: right;
}

.modal-enter-from {
  opacity: 0;
}

.modal-leave-to {
  opacity: 0;
}

.modal-enter-from .modal-container,
.modal-leave-to .modal-container {
  -webkit-transform: scale(1.1);
  transform: scale(1.1);
}
</style>
