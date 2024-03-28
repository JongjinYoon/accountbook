<template>
  <TopMenu v-on:setMenuCode="setMenuCode"/>
  <SideMenu v-bind:upperMenuCode="upperMenuCode" v-on:setMenuCode="setMenuCode"/>
  <Router-view></Router-view>
</template>

<script lang="ts">
  import { defineComponent } from 'vue';
  import TopMenu from './layouts/TopMenu.vue'
  import SideMenu from './layouts/SideMenu.vue'

  export default defineComponent({
    name: 'App',
    components: {
      TopMenu,
      SideMenu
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
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
  margin-top: 60px;
}
</style>
