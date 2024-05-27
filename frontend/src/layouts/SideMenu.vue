<template>  
  <nav id="sidebarMenu" class="col-md-3 col-lg-2 d-md-block bg-light sidebar collapse">
    <div class="position-sticky pt-3" style="height: 100vh;">
      <div class="w-100 h-25 d-inline-block">
      <ul class="nav flex-column">
        <li v-for = "item in selectedMenu" :key="item.menuInfoPk" class="nav-item" @click="setSelected(item.sort)">
          <router-link :to="item.link" :class="{ 'fs-6': true, 'nav-link': true, 'active': store.state.activeMenu == item.sort}" @click="setStoreMenuCode(item)">
            <svg class="bi" style="vertical-align: baseline;"><use xlink:href="#list"/></svg>
            <span data-feather="{{ item.menuName }}"></span>
            {{ item.menuName }} 
          </router-link>
        </li>
      </ul>
      </div>
      <div class="accordion accordion-flush mt-3 w-100 h-25 d-inline-block border-top border-end border-1" id="accordionFlushExample">
        <div class="accordion-item">
          <h2 class="accordion-header" id="flush-headingOne">
            <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target="#flush-collapseOne" aria-expanded="false" aria-controls="flush-collapseOne" style="background-color: rgb(249, 249, 249);">
              <svg class="bi"><use xlink:href="#bookmarks"/></svg>
              즐겨찾는 메뉴
            </button>
          </h2>
          <div id="flush-collapseOne" class="accordion-collapse collapse" aria-labelledby="flush-headingOne" data-bs-parent="#accordionFlushExample">
            <div class="accordion-body" style="background-color: rgb(249, 249, 249);">
              <ul class="nav flex-column mb-auto">
                <li v-for = "item in favoriteMenuList" :key="item.favoriteMenuTbPk" class="nav-item">
                  <router-link :to="item.link" class="nav-link fs-6" @click="setStoreMenuCode(item)">
                    <svg class="bi" style="vertical-align: baseline;"><use xlink:href="#bookmark-star-fill"/></svg>
                    <span data-feather="{{ item.menuName }}"></span>
                    {{ item.menuName }}
                  </router-link>
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>      
    </div>
  </nav>
</template>

<script lang="ts">
  import { defineComponent } from 'vue';
  import { useStore } from '@/assets/ts/plugins/store';
  import { AxiosResponse } from 'axios';
  import { getApi } from '@/assets/ts/plugins/axios';
  
  interface menu {
    menuInfoPk: number,
    type: number,
    menuName: string,
    upperMenuCode: string,
    upperMenuCodeName: string,  
    menuCode: string,  
    link:string,
    sort: number 
  }

  interface favoriteMenu {
    favoriteMenuTbPk: number,
    userTbPk: number,
    userId: string,
    menuTbPk: string,
    upperMenuCode: string,
    upperMenuCodeName: string,   
    menuCode:string,
    menuName: string, 
    link: string,
    sort: number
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
          favoriteMenuList: [] as Array<favoriteMenu>
        }
    },
    props: {
      upperMenuCode: String,
      upperMenuName: String
    },
    watch: {
      /**
       * App.vue에서 설정한 upperMenuCode의 변경을 감지하여 변경된 대메뉴에 해당하는 소메뉴를 설정한다.
       */
      upperMenuCode: function() {
        this.setSelected(0)
        this.selectedMenu.splice(0)
        for(var key in this.menuList) {
          if(this.menuList[key].upperMenuCode == this.upperMenuCode){
            this.selectedMenu.push(this.menuList[key])
          }              
        }
      }
    },
    methods: {
        /**
         * 선택한 메뉴의 active 여부를 설정한다.
         * @param index 
         */
        setSelected(index: number) {
          this.store.commit('setActiveMenu', index)
        },
        /**
         * 선택된 대분류에 해당하는 소메뉴를 설정한다.
         * @param upperMenuCode 상위메뉴코드
         */
        setSelectedMenu(upperMenuCode: String) {
          this.selectedMenu.splice(0)
          for(var key in this.menuList) {
            if(this.menuList[key].upperMenuCode == upperMenuCode){
              this.selectedMenu.push(this.menuList[key])
            }              
          }
        },
        /**
         * 선택된 대메뉴와 소메뉴의 정보를 store에 저장한다.
         * @param upperMenuCode 상위메뉴코드
         * @param currentMenuCode 현재메뉴코드
         * @param menuName 현재메뉴이름
         * @param sort 정렬순서
         */
        setStoreMenuCode(item: menu | favoriteMenu) {
          this.store.commit('setUpperMenuCode', item.upperMenuCode)
          this.store.commit('setUpperMenuName', item.upperMenuCodeName)
          this.store.commit('setCurrentMenuCode', item.menuCode)
          this.store.commit('setCurrentMenuName', item.menuName)
          this.checkBookmark(item.upperMenuCode, item.menuCode)
          this.setSelected(item.sort)
          this.setSelectedMenu(item.upperMenuCode)
        },
        checkBookmark(upperMenuCode: String, currentMenuCode: String) {
          this.store.commit('setIsBookmark', false)
          this.favoriteMenuList.forEach(element => {
            if(element.upperMenuCode == upperMenuCode && element.menuCode == currentMenuCode) this.store.commit('setIsBookmark', true)
          })
        }
    },
    mounted() {
      getApi("/main/menuList/menuInfo", { upperManuCode: "", menuName: "", type: 2 }).then((res: AxiosResponse) => {          
        this.menuList = res.data
        this.setSelectedMenu(this.store.state.upperMenuCode)
      }),
      getApi("/main/menuList/favoriteMenuList", { userTbPk: 2, userId: "21dossi" }).then((res: AxiosResponse) => {          
        this.favoriteMenuList = res.data
      })
      // axios.get("/main/menuList/menuInfo", { params: { type: 2 } }).then((res: AxiosResponse) => {          
      //     this.menuList = res.data
      //     this.setSelectedMenu(this.store.state.upperMenuCode)
      // }),
      // axios.get("/main/menuList/favoriteMenuList", { params: { userTbPk: 2, userId: "21dossi" } }).then((res: AxiosResponse) => {          
      //     this.favoriteMenuList = res.data
      // })
    }
  })
</script>

<style scoped>
  .sidebar {
    position: fixed;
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
