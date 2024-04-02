<template>
    <svgIcon />
    <TopMenu v-on:setMenuCode="setMenuCode"/>
    <div class="container-fluid">
      <div class="row">
        <SideMenu v-bind:upperMenuCode="upperMenuCode" v-on:setMenuCode="setMenuCode"/>      
        <main class="col-md-9 ms-sm-auto col-lg-10 px-md-5">
          <router-view></router-view>
        </main>
      </div>
    </div>
</template>

<script lang="ts">
  import { defineComponent } from 'vue';
  import TopMenu from './layouts/TopMenu.vue'
  import SideMenu from './layouts/SideMenu.vue'
  import svgIcon from './layouts/svgIcon.vue'
  import { useStore } from "@/store";

  export default defineComponent({
    name: 'App',
    setup() {
      const store = useStore()
      const userId = store.state.userId

      return { userId }
    },
    components: {
      TopMenu,
      SideMenu,
      svgIcon
    },
    data() {
      return {
        upperMenuCode: 'ROOT' as string
       }
    },
    methods: {
      setMenuCode(menuCode: string) { // eslint-disable-line no-unused-vars
        this.upperMenuCode = menuCode
      }
    },
    mounted() {
    },
    watch: {
      userId: function() {

      } 
    }
  });
  //const upperMenuCode = ref('ROOT')

  // function setSideMenu(menuCode: string) { // eslint-disable-line no-unused-vars
  //     console.log(upperMenuCode.value)
  //     upperMenuCode.value = menuCode
  // }
</script>

<style>
  .bi {
    display: inline-block;
    width: 1rem;
    height: 1rem;
  }

  a {
    text-decoration:none !important; color: white
  }

  body {
  font-size: .875rem;
  }

  .feather {
    width: 16px;
    height: 16px;
    vertical-align: text-bottom;
  }

</style>
