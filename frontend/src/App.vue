<template>
  <TopMenu />
  <SideMenu />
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
  }
});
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
