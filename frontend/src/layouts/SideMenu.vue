<template>
    <nav id="sidebarMenu" class="col-md-3 col-lg-2 d-md-block bg-light sidebar collapse">
        <div class="position-sticky pt-3">
          <ul class="nav flex-column">
            <li v-for = "item in selectedMenu" :key="item.menu_info_pk" class="nav-item">
                <a class="nav-link active" aria-current="page" href="#">{{ item.menu_name }}</a>
            </li>            
          </ul>
        </div>
      </nav>
</template>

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

<script lang="ts">
  import { defineComponent } from 'vue';
  import axios from "axios";
  
  interface menu {
    menu_info_pk: number,
    type: number,
    menu_name: String,
    upper_menu_code: String,
    menu_code: String,      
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
        console.log('222')
        this.selectedMenu.splice(0)
        for(var key in this.menuList) {
          if(this.menuList[key].upper_menu_code == this.upperMenuCode){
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