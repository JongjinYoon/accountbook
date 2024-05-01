<template>
  <br>
    <table class="table table-hover border">
    <thead>
      <tr>
        <th scope="col" class="text-center">
          <input class="form-check-input" type="checkbox" id="checkboxAll" :checked="isCheckAll" @click="setCheckBoxAll">
        </th>
        <th scope="col" v-for="(item, index) in header" :key="index" :colspan="colspanArr[Number(index)]">{{ item.value }}</th>
      </tr>
    </thead>
    <tbody v-if="props.rowCount == 0" class="table-group-divider">
      <tr>
        <td colspan="12" class="align-middle text-center">조회 된 데이터가 없습니다.</td>
      </tr>
    </tbody>
    <tbody v-else class="table-group-divider">      
      <tr v-for="(item, index) in items" :key="index">
        <td class="align-middle text-center" >
          <input class="form-check-input" 
                  type="checkbox" 
                  :id="'checkbox' + index"
                  :checked="isChecked[index]"
                  @click="setCheckBox(index)"
          >
        </td>
        <td v-for="(value, key) in item" :key="key" @click="routerLink(index)">{{ value }}</td>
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

  interface item {
    [key: string]: number | string | boolean
  }

  const props = defineProps({
    list: Array as PropType<item[]>,
    header: Object,
    searchParams: Array as PropType<string[]>,
    link: String,
    rowCount: Number
  })

  const emit = defineEmits([
    'setCheckBox'
  ])

  const router = useRouter();
  const items = ref<item[]>([])
  const keys = ref<string[]>([])
  const checkedlist = ref<item[]>([])
  const isCheckAll = ref(false)
  const isChecked = computed(() => {
    const Arr = ref<boolean[]>(Array(props.list.length).fill(false)) 
    return Arr.value
  })
  
  function setViewList() {
    keys.value.splice(0)
    items.value.splice(0)
    for(let i = 0; i < props.header.length; i++) {
      keys.value[i] = props.header[i].key 
    }
    
    for(let j = 0; j < props.list.length; j++) {
      items.value.push(_.pick(props.list[j], keys.value)) 
    }
  }

  function routerLink(index: number) {  
    console.log("list : ",props.list[index]) 
    console.log("searchParams : ", props.searchParams)  
    router.push({path: props.link, state: { searchParams: JSON.stringify(_.pick(props.list[index], props.searchParams))} } as RouteLocationRaw) 
  }

  function setCheckBox(index: number) {
    isChecked.value[index] = !isChecked.value[index]

    if(isChecked.value.every((value) => value === true)) isCheckAll.value = true
    else isCheckAll.value = false

    if(isChecked.value[index]) checkedlist.value[index] = props.list[index]
    else checkedlist.value[index] = {}
    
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

  const colspanArr = computed(() => {
    const Arr = ref<string[]>([])

    for(let i in props.header) {
      Arr.value[Number(i)] = props.header[i].colspan == undefined ? 1 : props.header[i].colspan
    }

    return Arr.value
  })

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

<!-- <script lang="ts">
  import { defineComponent } from 'vue'; 
  import _ from 'lodash'

  interface item {
    [key: string]: number | string
  }

  export default defineComponent({
    name: 'Table',    
    props: {
      viewList: Object,
      header: Object
    },
    data() {
      return {
      }
    },    
    setup(props) {
      const items:Array<item> = []
      const keys:any = []

      
      for(let i = 0; i < props.header.length; i++) {
        // eslint-disable-next-line
        keys[i] = props.header[i].key
      }

      for(let j = 0; j < props.viewList.length; j++) {
        items.push(_.pick(props.viewList[j], keys)) 
      }      
      return { items }
    },
    mounted() {
    }
  })
</script> -->
