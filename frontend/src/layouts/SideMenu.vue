<template>
  <div class="sidebar border border-right col-md-3 col-lg-2 p-0 bg-body-tertiary" style="height: 100vh;">
    <div class="offcanvas-md offcanvas-end bg-body-tertiary" tabindex="-1" id="sidebarMenu" aria-labelledby="sidebarMenuLabel">
      <div class="offcanvas-header">
        <h5 class="offcanvas-title" id="sidebarMenuLabel">21 °C</h5>
          <button type="button" class="btn-close" data-bs-dismiss="offcanvas" data-bs-target="#sidebarMenu" aria-label="Close"></button>
      </div>

      <div class="offcanvas-body d-md-flex flex-column p-0 pt-lg-3 overflow-y-auto">
        <ul class="nav flex-column">
          <li v-for = "item in selectedMenu" :key="item.menuInfoPk" class="nav-item">
            <a class="nav-link active" aria-current="page" href="#">
              <svg class="bi"><use xlink:href="#file-earmark"/></svg>
              <router-link to="/registGoods"> {{ item.menuName }} </router-link>
            </a>
          </li>
        </ul>

        <hr class="my-3">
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
                  Sign out
              </a>
            </li>
          </ul>
      </div>
    </div>
  </div>
</template>

<style scoped>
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
  }

  .sidebar .nav-link.active {
    color: #2470dc;
  }

  .sidebar-heading {
    font-size: .75rem;
  }
</style> 

<script lang="ts">
  import { defineComponent } from 'vue';
  import axios from "axios";
  
  interface menu {
    menuInfoPk: number,
    type: number,
    menuName: String,
    upperMenuCode: String,
    menuCode: String,      
  }

  export default defineComponent({
    name: 'SideMenu',
    data() {
        return {
          menuList: [] as Array<menu>,
          selectedMenu: [] as Array<menu>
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
      }
    },
    methods: {
        setMenuCode(menuCode: String) {
            this.$emit('setMenuCode', menuCode); 
        }
    },
    mounted() {
        axios.get("/main/menuList/menuInfo", { params: { type: 2 } }).then((res) => {
            this.menuList = res.data;
            this.setMenuCode('T01')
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
