<template>
  <br>
    <table class="table table-hover">
    <thead>
      <tr>
        <th scope="col" v-for="(item, index) in props.header" :key="index" :colspan="colspanArr[Number(index)]">{{ item.value }}</th>
      </tr>
    </thead>
    <tbody class="table-group-divider" style="cursor:pointer;">
      <tr v-for="(item, index) in items" :key="index" @click="routerLink(index)">
        <td v-for="(value, key) in item" :key="key">{{ value }}</td>
      </tr>      
    </tbody>
  </table> 
</template>

<script lang="ts">
  export default { name: 'ParamTable' }
</script>

<script setup lang="ts">
  import { PropType, computed, onMounted, ref, watch } from 'vue';
  import _ from 'lodash'
  import { useRouter , RouteLocationRaw } from 'vue-router';

  interface item {
    [key: string]: number | string
  }

  const props = defineProps({
    list: Object,
    header: Object,
    searchParams: Array as PropType<string[]>,
    link: String
  })

  const items = ref<item[]>([])
  const keys = ref<string[]>([])
  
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

  const router = useRouter();

  function routerLink(index: number) {    
    router.push({path: props.link, state: { searchParams: JSON.stringify(_.pick(props.list[index], props.searchParams))} } as RouteLocationRaw) 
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

