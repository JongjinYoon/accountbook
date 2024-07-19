<template>
  <div v-if="store.state.routeName == 'notFound'">
    <router-view name="error"></router-view>
  </div>
  <!-- 추후 로그인 페이지 쓸때 주석 여기 쓰면 됨-->
  <!-- <div v-else-if="store.state.routeName == 'login'" style="margin-top: 200px;">
    <router-view name="login"></router-view>
  </div> -->
  <div v-else>
    <TopMenu v-on:setTopMenu="setTopMenu"/>
    <div class="container-fluid vh-100" style="background-color: #F9F9F9">
      <div class="row">
        <SideMenu v-bind:upperMenuCode="upperMenuCode" v-bind:upperMenuName="upperMenuName" :key="key"/>      
        <main class="col-md-9 ms-sm-auto col-lg-10 px-md-5">
          <nav class="mt-5" style="--bs-breadcrumb-divider: url(&#34;data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='8' height='8'%3E%3Cpath d='M2.5 0L1 1.5 3.5 4 1 6.5 2.5 8l4-4-4-4z' fill='currentColor'/%3E%3C/svg%3E&#34;);" aria-label="breadcrumb">
            <ol class="breadcrumb">
              <li class="breadcrumb-item"><router-link to="/home">Home</router-link></li>              
              <li class="breadcrumb-item">{{ store.state.upperMenuName }}</li>
              <li class="breadcrumb-item active" aria-current="page">
                <a style="cursor:pointer;" @click="setBookmark()">
                  {{ store.state.currentMenuName }}
                  <svg class="bi" style="vertical-align: middle;">
                    <use v-if="store.state.isBookmark" xlink:href="#bookmark-star-fill"/>
                    <use v-else xlink:href="#bookmark-star"/>
                  </svg>
                </a>
              </li>
            </ol>
          </nav>
          <router-view :eventBus="eventBus"></router-view>
          <Teleport to="body">
            <AlertModal :msg="msg" :visible="modalVisible" @close="modalClose()"/>
          </Teleport>
        </main>
      </div>
      <div class="row mt-5"></div>
    </div>
  </div>    
</template>

<script lang="ts">
  import { defineComponent, ref, watch } from 'vue';
  import { useStore } from "@/assets/ts/plugins/store";
  import { useRoute } from 'vue-router';
  import TopMenu from '@/layouts/TopMenu.vue';
  import SideMenu from './layouts/SideMenu.vue';
  import axios from 'axios';
  import { postApi } from './assets/ts/plugins/axios';
  import AlertModal from '@/components/common/elements/custom/modal/AlertModal.vue';

  export default defineComponent({
    name: 'App',
    setup() {
      const store = useStore()
      
      const checkLogin = () => {
        axios.get("/user/check").then(({data}) => {
          store.commit("setUserId", data || 0)
        })
      }

      const route = useRoute();

      watch(route, () => { // 라우터로 인해 컴포넌트가 변할 경우 추적
        store.commit("setRouteName", route.name)
        checkLogin();
      })

      const msg = ref("")
      const modalVisible = ref(false)

      /**
       * 자식 컴포넌트에 공통적으로 사용 할 eventBus 구현
       */
      const eventBus = {
        showAlertModal: function (param: string) {
          msg.value = param
          modalVisible.value = true
        }
      }
      
      function modalClose() {
        modalVisible.value = false
      }

      return { store, eventBus, msg, modalVisible, modalClose }
    },
    components: {
      TopMenu,
      SideMenu,
      AlertModal
    },
    data() {
      return {
        upperMenuCode: 'ROOT' as string,
        upperMenuName: '' as string,
        key: 0 as number
       }
    },
    methods: {
      /**
       * TopMenu.vue에서 받아온 메뉴코드와 메뉴이름을 설정한다.
       * @param menuCode 대메뉴 코드
       * @param menuName 대메뉴 이름
       */
      setTopMenu(menuCode: string, menuName: string) {
        this.upperMenuCode = menuCode == "" ? this.store.state.upperMenuCode : menuCode
        this.upperMenuName = menuName == "" ? this.store.state.upperMenuName : menuName
      },
      setBookmark() {
        postApi('/main/bookmark/setBookmark', {
          userTbPk: 2, // this.store.state.userTbPk
          userId: "21dossi", // this.store.state.userId
          upperMenuCode: this.store.state.upperMenuCode,  
          menuCode: this.store.state.currentMenuCode,
        }).then(() => {
          this.store.commit('setIsBookmark', !this.store.state.isBookmark)
          this.key++
        })
      }
    }
  })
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
    background-color: #F9F9F9;
  }

  .feather {
    width: 16px;
    height: 16px;
    vertical-align: text-bottom;
  }

  .main-container {
        background-color: #c1c35917; /* 최상단 div 태그에 배경색 설정 */
        padding: 16px;
        border-radius: 30px;
    }

  .search-form {
      max-width: 800px;
      margin: 0 auto;
      padding: 20px;
      border-radius: 8px;
  }

  .input-style {
    font-family: 'Nanum Gothic', sans-serif !important;  /* 한글 끝글자 잘리면 키보드 설정의 Microsoft IME 활성화 하면 됨 */
  }

  .container {
    max-width: 800px;
  }

</style>
