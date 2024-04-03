<template>   
  <table class="table caption-top">
    <caption>List of users</caption>
    <thead>
      <tr>
        <th scope="col">#</th>
        <th scope="col">First</th>
        <th scope="col">Last</th>
        <th scope="col">Handle</th>
      </tr>
    </thead>
    <tbody>
      <!-- <tr v-for="(item, index) in items">
        <th scope="row">1</th>
        <td>Mark</td>
        <td>Otto</td>
        <td>@mdo</td>
      </tr> -->
      <tr>
        <th scope="row">2</th>
        <td>Jacob</td>
        <td>Thornton</td>
        <td>@fat</td>
      </tr>
      <tr>
        <th scope="row">3</th>
        <td>Larry</td>
        <td>the Bird</td>
        <td>@twitter</td>
      </tr>
      <tr>
        <th scope="row">1</th>
        <td>Mark</td>
        <td>Otto</td>
        <td>@mdo</td>
      </tr>
      <tr>
        <th scope="row">2</th>
        <td>Jacob</td>
        <td>Thornton</td>
        <td>@fat</td>
      </tr>
      <tr>
        <th scope="row">3</th>
        <td>Larry</td>
        <td>the Bird</td>
        <td>@twitter</td>
      </tr>
      <tr>
        <th scope="row">1</th>
        <td>Mark</td>
        <td>Otto</td>
        <td>@mdo</td>
      </tr>
      <tr>
        <th scope="row">2</th>
        <td>Jacob</td>
        <td>Thornton</td>
        <td>@fat</td>
      </tr>
      <tr>
        <th scope="row">3</th>
        <td>Larry</td>
        <td>the Bird</td>
        <td>@twitter</td>
      </tr>
      <tr>
        <th scope="row">1</th>
        <td>Mark</td>
        <td>Otto</td>
        <td>@mdo</td>
      </tr>
      <tr>
        <th scope="row">2</th>
        <td>Jacob</td>
        <td>Thornton</td>
        <td>@fat</td>
      </tr>
      <tr>
        <th scope="row">3</th>
        <td>Larry</td>
        <td>the Bird</td>
        <td>@twitter</td>
      </tr>
      <tr>
        <th scope="row">1</th>
        <td>Mark</td>
        <td>Otto</td>
        <td>@mdo</td>
      </tr>
      <tr>
        <th scope="row">2</th>
        <td>Jacob</td>
        <td>Thornton</td>
        <td>@fat</td>
      </tr>
      <tr>
        <th scope="row">3</th>
        <td>Larry</td>
        <td>the Bird</td>
        <td>@twitter</td>
      </tr>
    </tbody>
  </table> 
  <Pagination v-bind:itemCount="items.length"/>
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
          { id: 21, first_name: 'yrty', last_name: 'qwewa' }
        ] as Array<item>
      }      
    }
  })
    // import { ref } from 'vue'
    
    // const upperMenuCode = ref('ROOT')

    // function setSideMenu(menuCode: string) { // eslint-disable-line no-unused-vars
    //     console.log(upperMenuCode.value)
    //     upperMenuCode.value = menuCode
    // }

</script>