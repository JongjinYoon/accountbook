<template>
  <div v-if="store.state.routeName == 'notFound'">
    <router-view name="error"></router-view>
  </div>
  <!-- 추후 로그인 페이지 쓸때 주석 여기 쓰면 됨-->
  <!-- <div v-else-if="store.state.routeName == 'login'" style="margin-top: 200px;">
    <router-view name="login"></router-view>
  </div> -->
  <div v-else>
    <TopMenu v-bind:resData="resData" v-on:setMenuCode="setMenuCode"/>
    <div class="container-fluid">
      <div class="row">
        <SideMenu v-bind:upperMenuCode="upperMenuCode" v-on:setMenuCode="setMenuCode"/>      
        <main class="col-md-9 ms-sm-auto col-lg-10 px-md-5">
          <router-view></router-view>
        </main>
      </div>
    </div>
  </div>    
</template>

<script lang="ts">
  import { defineComponent, watch } from 'vue';
  import { useStore } from "@/store";
  import { useRoute } from 'vue-router';
  import TopMenu from './layouts/TopMenu.vue'
  import SideMenu from './layouts/SideMenu.vue'
  import axios, { AxiosResponse } from 'axios';

  export default defineComponent({
    name: 'App',
    setup() {
      const store = useStore()

      const loginCheck = () => {
        axios.get("/user/check").then(({data}) => {
          store.commit("setUserId", data || 0)
        })
      }

      const route = useRoute();

      watch(route, () => { // 라우터로 인해 컴포넌트가 변할 경우 추적
        store.commit("setRouteName", route.name)
        loginCheck();
      })

      return { store }
    },
    components: {
      TopMenu,
      SideMenu
    },
    data() {
      return {
        upperMenuCode: 'ROOT' as string,
        resData: {} as AxiosResponse //axios data 전달 테스트용
       }
    },
    methods: {
      setMenuCode(menuCode: string) { // eslint-disable-line no-unused-vars
        this.upperMenuCode = menuCode
      }
    },
    mounted() {
      axios.get("/main/menuList/menuInfo", { params: { type: 2 } }).then((res: AxiosResponse) => {
            this.resData = res.data
            console.log(" App : ", this.resData)
            this.setMenuCode('T01')
        })//axios data 전달 테스트용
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
