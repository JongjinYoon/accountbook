<template>   
  <table class="table caption-top">
    <caption>List of users</caption>
    <thead>
      <tr>
        <th scope="col">id</th>
        <th scope="col">First</th>
        <th scope="col">Last</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="item in viewList" :key="item.id">
        <th scope="row">{{ item.id }}</th>
        <td>{{ item.first_name }}</td>
        <td>{{ item.last_name }}</td>
      </tr>      
    </tbody>
  </table> 
  <Pagination v-bind:itemCount="items.length" v-on:setViewList="setViewList" />
</template>

<script lang="ts">
  import { defineComponent } from 'vue';
  import Pagination from '@/layouts/Pagination.vue'

  interface item {
    id: number,
    first_name: string,
    last_name: string
  }

  export default defineComponent({
    name: 'mainContent',
    components: {
      Pagination
    },
    props: {
    },
    data() {
      return {
        items: [
          { id: 1, first_name: 'Fred', last_name: 'Flintstone' },
          { id: 2, first_name: 'Wilma', last_name: 'Flintstone' },
          { id: 3, first_name: 'Barney', last_name: 'Rubble' },
          { id: 4, first_name: 'Betty', last_name: 'Rubble' },
          { id: 5, first_name: 'Pebbles', last_name: 'Flintstone' },
          { id: 6, first_name: 'Bamm Bamm', last_name: 'Rubble' },
          { id: 7, first_name: 'The Great', last_name: 'Gazzoo' },
          { id: 8, first_name: 'Rockhead', last_name: 'Slate' },
          { id: 9, first_name: 'Pearl', last_name: 'Slaghoople' },
          { id: 10, first_name: 'qwer', last_name: 'tyui' },
          { id: 11, first_name: 'asdf', last_name: 'ewtt' },
          { id: 12, first_name: 'hghgf', last_name: 'gdf' },
          { id: 13, first_name: 'zxcx', last_name: 'AFFG' },
          { id: 14, first_name: 'rtyr', last_name: 'asAZ' },
          { id: 15, first_name: 'jjff', last_name: 'cxxv' },
          { id: 16, first_name: 'ertew', last_name: 'ertewr' },
          { id: 17, first_name: 'wqc', last_name: 'hfh' },
          { id: 18, first_name: 'wqewq', last_name: 'qe' },
          { id: 19, first_name: 'sad', last_name: 'asd' },
          { id: 20, first_name: 'feg', last_name: 'wewq' },
          { id: 21, first_name: 'yrty', last_name: 'qwewa' },
          { id: 22, first_name: 'hghgf', last_name: 'gdf' },
          { id: 23, first_name: 'zxcx', last_name: 'AFFG' },
          { id: 24, first_name: 'rtyr', last_name: 'asAZ' },
          { id: 25, first_name: 'jjff', last_name: 'cxxv' },
          { id: 26, first_name: 'ertew', last_name: 'ertewr' },
          { id: 27, first_name: 'wqc', last_name: 'hfh' },
          { id: 28, first_name: 'wqewq', last_name: 'qe' },
          { id: 29, first_name: 'sad', last_name: 'asd' },
          { id: 30, first_name: 'feg', last_name: 'wewq' },
          { id: 31, first_name: 'asdf', last_name: 'ewtt' },
          { id: 32, first_name: 'hghgf', last_name: 'gdf' },
          { id: 33, first_name: 'zxcx', last_name: 'AFFG' },
          { id: 34, first_name: 'rtyr', last_name: 'asAZ' },
          { id: 35, first_name: 'jjff', last_name: 'cxxv' },
          { id: 36, first_name: 'ertew', last_name: 'ertewr' },
          { id: 37, first_name: 'wqc', last_name: 'hfh' },
          { id: 38, first_name: 'wqewq', last_name: 'qe' },
          { id: 39, first_name: 'sad', last_name: 'asd' },
          { id: 40, first_name: 'feg', last_name: 'wewq' },
          { id: 41, first_name: 'yrty', last_name: 'qwewa' },
          { id: 42, first_name: 'yrty', last_name: 'qwewa' }
        ] as Array<item>,
        viewList: [] as Array<item>
      }      
    },
    methods: {
      setViewList(selectedPage: number) {
        this.viewList.splice(0)

        let lastPage = Math.ceil(this.items.length/10)
        
        if(selectedPage == lastPage) { // 마지막 페이지
          let index = Math.floor(this.items.length/10)*10
          let endArr = this.items.length

          for(index; index < endArr; index++) {
            this.viewList.push(this.items[index])
          }
        } else {
          for(let i = 10; i > 0; i--) {
          this.viewList.push(this.items[(selectedPage*10) - i])
          }    
        }

        return this.viewList
      }
    },
    mounted() {
      this.setViewList(1)
    }
  })

    // import { ref } from 'vue'
    
    // const upperMenuCode = ref('ROOT')

    // function setSideMenu(menuCode: string) { // eslint-disable-line no-unused-vars
    //     console.log(upperMenuCode.value)
    //     upperMenuCode.value = menuCode
    // }

</script>