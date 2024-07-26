<template>
  <br>
    <div class="d-flex justify-content-between align-items-center">
      <label>총 {{ props.rowCount }} 건</label>    
      <div class="btn-group">
        <button class="btn btn-outline-light dropdown-toggle" type="button" data-bs-toggle="dropdown" aria-expanded="false" style="color: black;">
          {{ sortLabel }}
        </button>
        <ul class="dropdown-menu">
          <li style="cursor:pointer;" @click="handleChange('기본순', '')">기본순</li>
          <li style="cursor:pointer;" @click="handleChange('등록순', 'createDate')">등록순</li>
        </ul>
      </div>
    </div>
    <table class="table table-hover border">
    <thead>
      <tr>
        <th scope="col" class="text-center">
          <input class="form-check-input" type="checkbox" id="checkboxAll" :checked="isCheckAll" @click="setCheckBoxAll">
        </th>
        <th scope="col" v-for="(item, index) in header" :key="index" >{{ item.value }}</th>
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
                  @click="setCheckBox(index)"
          >
        </td>
        <td v-for="(value, key) in item" :key="key" @click="routerLink(index)" >{{ value }}</td>
      </tr>      
    </tbody>
  </table> 
</template>

<script lang="ts">
  export default { name: 'Table' }
</script>

<script setup lang="ts">
  import { PropType, computed, onMounted, ref, watch } from 'vue';
  import _ from 'lodash'
  import { RouteLocationRaw, useRouter } from 'vue-router';
  import common from '@/assets/ts/lib/common';
  import store from '@/assets/ts/plugins/store';

  interface item {
    [key: string]: number | string | boolean
  }

  interface header {
    key: string,
    value: string
  }

  /**
   * list: Pagination에서 가져온 데이터
   * header: 테이블에 보여질 컬럼
   * searchParam: 상세조회에 사용될 각 row의 key 컬럼
   * link: 상세조회 route
   * rowCount: 총 데이터 건수 
   */
  const props = defineProps({
    list: Array as PropType<item[]>,
    header: Array as PropType<header[]>,
    searchParams: Array as PropType<string[]>,
    link: String,
    rowCount: Number
  })

  const emit = defineEmits([
    'setCheckBox',
    'sortChange'
  ])

  const sortLabel = ref("정렬순서")

  const router = useRouter();
  const items = ref<item[]>([])
  const checkedlist = ref<item[]>([])
  const isCheckAll = ref(false)
  const isChecked = computed(() => {
    const Arr = ref<boolean[]>(Array(props.list.length).fill(false)) 
    return Arr.value
  })
  
  function setViewList() {
    items.value = common.setTable(props.header, props.list)   
  }

  function routerLink(index: number) {
    router.push({path: props.link, state: { searchParams: JSON.stringify(_.pick(props.list[index], props.searchParams)), isDetailView: true} } as RouteLocationRaw) 
  }

  function setCheckBox(index: number) {
    isChecked.value[index] = !isChecked.value[index]

    if(isChecked.value.every((value) => value === true)) isCheckAll.value = true
    else isCheckAll.value = false

    if(isChecked.value[index]) checkedlist.value[index] = props.list[index]
    else checkedlist.value[index] = null
    
    emit('setCheckBox', checkedlist.value)
  }

  function setCheckBoxAll() {
    isCheckAll.value = !isCheckAll.value

    if(isCheckAll.value) {
      isChecked.value.fill(true)
      checkedlist.value = _.cloneDeep(props.list)
    } else {
      isChecked.value.fill(false)
      checkedlist.value.splice(0)
    }    

    emit('setCheckBox', checkedlist.value)
  }

  function handleChange(label: string, sortType: string) {
    sortLabel.value = label
    store.commit('setSortType', sortType)
    emit("sortChange")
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