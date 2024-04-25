<template>
  <div v-if="store.state.routeName == 'notFound'">
    <router-view name="error"></router-view>
  </div>
  <!-- 추후 로그인 페이지 쓸때 주석 여기 쓰면 됨-->
  <!-- <div v-else-if="store.state.routeName == 'login'" style="margin-top: 200px;">
    <router-view name="login"></router-view>
  </div> -->
  <div v-else>
    <TopMenu v-on:setMenuCode="setMenuCode"/>
    <div class="container-fluid">
      <div class="row">
        <SideMenu v-bind:upperMenuCode="upperMenuCode" v-on:setMenuCode="setMenuCode"/>      
        <main class="col-md-9 ms-sm-auto col-lg-10 px-md-5">
          <!-- <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom px-md-2">
            <h1 class="h3"></h1>
          </div> -->
          <router-view></router-view>
        </main>
      </div>
    </div>
  </div>    
</template>

<script lang="ts">
  import { defineComponent, watch } from 'vue';
  import { useStore } from "@/assets/ts/plugins/store";
  import { useRoute } from 'vue-router';
  import TopMenu from '@/layouts/TopMenu.vue';
  import SideMenu from './layouts/SideMenu.vue';
  import axios from 'axios';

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
        upperMenuCode: 'ROOT' as string
       }
    },
    methods: {
      setMenuCode(menuCode: string) {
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

  .main-container {
        background-color: #f5f8ff; /* 최상단 div 태그에 배경색 설정 */
        padding-top: 20px; /* 상단 여백 추가 */
        padding-bottom: 20px; /* 하단 여백 추가 */
    }

  .search-form {
      max-width: 800px;
      margin: 0 auto;
      padding: 20px;
      background-color: #f5f8ff; /* 검색 폼 배경색 */
      border-radius: 8px;
  }

  .input-style {
    font-family: 'Nanum Gothic', sans-serif !important;  /* 한글 끝글자 잘리면 키보드 설정의 Microsoft IME 활성화 하면 됨 */
  }

  .container {
    max-width: 800px;
  }

</style>
