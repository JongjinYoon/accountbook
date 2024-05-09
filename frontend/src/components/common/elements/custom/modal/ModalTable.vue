<template>
      <table class="table table-hover border">
      <thead>
        <tr>
          <th scope="col" class="text-center">
            선택
          </th>
          <th scope="col" v-for="(item, index) in header" :key="index">{{ item.value }}</th>
        </tr>
      </thead>
      <tbody v-if="props.rowCount == 0" class="table-group-divider">
        <tr>
          <td colspan="12" class="align-middle text-center">조회 된 데이터가 없습니다.</td>
        </tr>
      </tbody>
      <tbody v-else class="table-group-divider" style="cursor:pointer;">      
        <tr v-for="(item, index) in items" :key="index">
          <td class="align-middle text-center" >
            <input class="form-check-input" 
                    type="checkbox" 
                    :id="'checkbox' + index"
                    :checked="isChecked[index]"
                    @click="setModalCheck(index)"
            >
          </td>
          <td v-for="(value, key) in item" :key="key">{{ value }}</td>
        </tr>      
      </tbody>
    </table> 
  </template>
  
  <script lang="ts">
    export default { name: 'ModalTable' }
  </script>
  
  <script setup lang="ts">
    import { PropType, computed, onMounted, ref, watch } from 'vue';
    import common from '@/assets/ts/lib/common';
  
    interface item {
      [key: string]: number | string | boolean
    }

    interface header {
      key: string,
      value: string
    }
  
    const props = defineProps({
      list: Array as PropType<item[]>,
      header: Array as PropType<header[]>,
      searchParams: Array as PropType<string[]>,
      link: String,
      rowCount: Number
    })
  
    const emit = defineEmits([
      'setModalCheck'
    ])
  
    const items = ref<item[]>([])
    const isChecked = computed(() => {
      const Arr = ref<boolean[]>(Array(props.list.length).fill(false)) 
      return Arr.value
    })
    
    function setViewList() {
      items.value = common.setTable(props.header, props.list)
    }
  
    function setModalCheck(index: number) {
      let checkedValue: item = {}
      for(let i = 0; i < isChecked.value.length; i++) {
        if(i == index) {
          isChecked.value[i] = !isChecked.value[i]
          isChecked.value[i] == true ? checkedValue = props.list[index] : checkedValue = null
        }
        else isChecked.value[i] = false
      }
      
      emit('setModalCheck', checkedValue)
    }
    
    watch (
      () => props.list,
  
      (list) => {
        if (list) { 
          setViewList()
        }
      },
      
      { immediate: true }
    )
    
    onMounted(() => {
      setViewList()
    })
  </script>
  