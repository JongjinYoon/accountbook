<template>
    <table class="table caption-top table-hover table-bordered">
    <thead class="table-light">
      <tr>
        <th scope="col" v-for="(item, index) in header" :key="index" :colspan="colspanArr[Number(index)]">{{ item.value }}</th>
      </tr>
    </thead>
    <tbody>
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
  import { computed, onMounted, ref } from 'vue';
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
    for(let i = 0; i < props.header.length; i++) {
      keys.value[i] = props.header[i].key 
    }
    
    for(let j = 0; j < props.list.length; j++) {
      items.value.push(_.pick(props.list[j], keys.value)) 
    }
  }

  const colspanArr = computed(() => {
    const Arr = ref<string[]>([])
    for(let i in props.header) {
      //console.log(props.header[i].colspan)
      Arr.value[Number(i)] = props.header[i].colspan == undefined ? 1 : props.header[i].colspan
    }
    console.log(Arr.value)
    return Arr.value
  })
  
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
