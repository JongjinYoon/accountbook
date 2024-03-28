<template>
  <svgIcon />
  <TopMenu v-on:setMenuCode="setMenuCode"/>
  <div class="container-fluid">
    <div class="row">
      <SideMenu v-bind:upperMenuCode="upperMenuCode" v-on:setMenuCode="setMenuCode"/>
      <router-view></router-view>
    </div>
  </div>
</template>

<script lang="ts">
  import { defineComponent } from 'vue';
  import TopMenu from './layouts/TopMenu.vue'
  import SideMenu from './layouts/SideMenu.vue'
  import svgIcon from './layouts/svgIcon.vue'

  export default defineComponent({
    name: 'App',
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
</style>
