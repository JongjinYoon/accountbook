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
        <td v-for="(value, key) in item" :key="key">{{ value }}</td>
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
        items.push(props.viewList[i]) // 여기서 안보여줄 컬럼 빼기 or v-show 이용해서 어떻게 안보이게 해보기
      }
      
      console.log(items)
      return { items }
    },
    mounted() {
    }
  })
</script>
