<template>
    <table class="table caption-top">
    <caption>List of users</caption>
    <thead>
      <tr>
        <th scope="col" v-for="(item, index) in header" :key="index">{{ item }}</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="item in items" :key="item.id">
        <th scope="row">{{ item.id }}</th>
        <td>{{ item.first_name }}</td>
        <td>{{ item.last_name }}</td>
      </tr>      
    </tbody>
  </table> 
</template>

<script lang="ts">
  import { defineComponent } from 'vue'; 

  interface item {
    [key: string]: number | string
  }

  export default defineComponent({
    name: 'Table',    
    props: {
      viewList: Object,
      header: Array,
      tableKey: Number // 부모 컴포넌트에서 넘어온 key
    },
    data() {
      return {
      }
    },    
    setup(props) { // 타입 지정을 위한 함수
      const items:Array<item> = []
        
      for(let i = 0; i < props.viewList.length; i++) {
        items.push(props.viewList[i])
      }
      
      return { items }
    },
    mounted() {
    }
  })
</script>
