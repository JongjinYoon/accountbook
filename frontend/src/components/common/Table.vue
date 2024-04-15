<template>
  <br>
    <table class="table table-hover">
    <thead>
      <tr>
        <th scope="col" v-for="(item, index) in header" :key="index" :colspan="colspanArr[Number(index)]">{{ item.value }}</th>
      </tr>
    </thead>
    <tbody class="table-group-divider">
      <tr v-for="item in items" :key="item.id">
        <td v-for="(value, key) in item" :key="key" >{{ value }}</td>
      </tr>      
    </tbody>
  </table> 
</template>

<script lang="ts">
  export default { name: 'Table' }
</script>

<script setup lang="ts">
  import { computed, onMounted, ref, watch } from 'vue';
  import _ from 'lodash'

  interface item {
    [key: string]: number | string
  }

  const props = defineProps({
    list: Object,
    header: Object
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
    console.log("setViewList : ", props.list.length)
  }

  const colspanArr = computed(() => {
    const Arr = ref<string[]>([])

    for(let i in props.header) {
      //console.log(props.header[i].colspan)
      Arr.value[Number(i)] = props.header[i].colspan == undefined ? 1 : props.header[i].colspan
    }

    return Arr.value
  })

  watch (
    () => props.list,
    (list) => {
      if (list) { 
    console.log("table : ", list)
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
