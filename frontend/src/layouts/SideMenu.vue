<template>  
  <nav id="sidebarMenu" class="col-md-3 col-lg-2 d-md-block bg-light sidebar collapse">
    <div class="position-sticky pt-3" style="height: 100vh;">
      <div>
      <hr class="my-3">
      <ul class="nav flex-column">
        <li v-for = "(item, index) in selectedMenu" :key="item.menuInfoPk" class="nav-item" @click="setSelected(index)">
          <router-link :to="item.link" :aria-current="{'page': item.menuCode == store.state.currentMenu}" :class="{ 'nav-link': true, 'active': active == index}" @click="storeMenuCode(item.upperMenuCode ,item.menuCode)">
            <svg class="bi"><use xlink:href="#file-earmark"/></svg>
            <span data-feather="{{ item.menuName }}"></span>
            {{ item.menuName }} 
          </router-link>
        </li>
      </ul>
      </div>
      <div style="margin-top: 200px;">
      <hr class="my-3" sty>
      <ul class="nav flex-column mb-auto">
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center gap-2" href="#">
            <svg class="bi"><use xlink:href="#gear-wide-connected"/></svg>
              Settings
          </a>
        </li>
        <li class="nav-item">
          <a class="nav-link d-flex align-items-center gap-2" href="#">
            <svg class="bi"><use xlink:href="#door-closed"/></svg>
              <router-link v-if="store.state.userId == 0" to="/user/login">Login</router-link>
              <a v-else @click="logout()">Logout</a>
          </a>
        </li>
      </ul>
      </div>
    </div>
  </nav>
</template>

<style scoped>
  .sidebar {
    position: fixed;
    top: 10px;
    /* rtl:raw:
    right: 0;
    */
    /* rtl:remove */
    left: 0;
    z-index: 100; /* Behind the navbar */
    padding: 48px 0 0; /* Height of navbar */
    box-shadow: inset -1px 0 0 rgba(0, 0, 0, .1);
  }

  @media (min-width: 768px) {
    .sidebar .offcanvas-lg {
      position: -webkit-sticky;
      position: sticky;
      top: 48px;
    }
    .navbar-search { 
      display: block;
    }
  }

  .sidebar .nav-link {
    font-size: .875rem;
    font-weight: 500;
    border-radius: 5px 3px 3px 5px;
    color: black;
  }

  .sidebar .nav-link.active {
    font-size: .95rem;
    box-shadow: -1px 0px 10px 1px rgba(0, 0, 0, .1);
    background-color: rgb(203, 210, 214);
    border-radius: 5px 3px 3px 5px;
    color: #2470dc;
  }

  .sidebar-heading {
    font-size: .75rem;
  }
</style> 

<script lang="ts">
  import { defineComponent } from 'vue';
  import { useStore } from '@/assets/ts/plugins/store';
  import axios from 'axios'
  import { AxiosResponse } from 'axios';
  
  interface menu {
    menuInfoPk: number,
    type: number,
    menuName: String,
    upperMenuCode: String,
    menuCode: String,  
    link:string    
  }

  export default defineComponent({
    name: 'SideMenu',
    setup() {
      const store = useStore()

      return { store }
    },
    data() {
        return {
          menuList: [] as Array<menu>,
          selectedMenu: [] as Array<menu>,
          active: 0 as number
        }
    },
    props: {
      upperMenuCode: String
    },
    watch: {
      upperMenuCode: function() {
        this.selectedMenu.splice(0)
        for(var key in this.menuList) {
          if(this.menuList[key].upperMenuCode == this.upperMenuCode){
            this.selectedMenu.push(this.menuList[key])
          }              
        }
        this.active == 0
      }
    },
    methods: {
        setMenuCode(menuCode: String) {
            this.$emit('setMenuCode', menuCode); 
        },
        setSelected(index: number) {
          this.active = index
        },
        storeMenuCode(upperMenuCode: String, currentMenuCode: String) {
          this.store.commit('setUpperMenuCode', upperMenuCode)
          this.store.commit('setCurrentMenu', currentMenuCode)
        },
        logout() {
          // 추후 로그아웃 여부 alert 추가
          axios.post("/user/logout").then(() => {
            this.$router.push("/user/login")
          })
        }
    },
    mounted() {
        axios.get("/main/menuList/menuInfo", { params: { type: 2 } }).then((res: AxiosResponse) => {          
            this.menuList = res.data
            this.setMenuCode(this.store.state.upperMenuCode)
        })
    }
  })
</script>




<!-- <script setup lang="ts">
    import { onMounted, watch } from 'vue'
    import axios from "axios";

    interface menu {
      menu_info_pk: number,
      type: number,
      menu_name: String,
      upper_menu_code: String,
      menu_code: String,      
    }
    const props = defineProps({
      upperMenuCode: String
    })

    const menuList: Array<menu> = []     // left menu 전체
    const selectedMenu: Array<menu> = []  // top menu에 맞는 left menu
    
    watch(() => props.upperMenuCode, () => {
      selectedMenu.splice(0)
        for(var key in menuList) {
          if(menuList[key].upper_menu_code == props.upperMenuCode){
            selectedMenu.push(menuList[key])
          }              
        }
      })
    onMounted(() => {
      axios.get("/main/menuList/menuInfo", { params: { type: 2 } }).then((res) => {
        menuList.values = res.data
        //this.$parent.setMenuCode('T01') // 초기 left menu 세팅
        this.$emit('setMenuCode', 'T01'); 
      }) 
    })    
</script> -->
