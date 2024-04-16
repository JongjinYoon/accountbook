<template>
  <div class="col-md-3">
    <label for="goodsName" class="form-label">상품명</label>
    <input type="text" class="form-control" id="goodsName" v-model="props.value.goodsName">
  </div>
</template>

<script lang="ts">
  export default { name: 'SearchInput' }
</script>

<script setup lang="ts">
  // eslint-disable-next-line
  const props = defineProps({
    value: Object,
  })


  console.log("value : " + props.value)
</script>