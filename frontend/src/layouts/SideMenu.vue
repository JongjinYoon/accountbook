<template>
    <nav id="sidebarMenu" class="col-md-3 col-lg-2 d-md-block bg-light sidebar collapse">
        <div class="position-sticky pt-3">
          <ul class="nav flex-column">
            <li v-for = "item in selectedMenu" :key="item.menu_code" class="nav-item">
                <a class="nav-link active" aria-current="page" href="#">{{ item.menu_name }}</a>
            </li>            
          </ul>
        </div>
      </nav>
</template>

<script lang="ts">
    export default {
        name: 'SideManu',
        data() {
            return {
                menuList: [], // left menu 전체
                selectedMenu: [] // top menu에 맞는 left menu
            }
        },
        props: ["upperMenuCode"],
        methods: {
        },
        watch: {
          /*
            TopMenu.vue로부터 받은 upperMenuCode의 변경을 감지하여 left menu 재구성
          */
          upperMenuCode: function() {
            this.selectedMenu.splice(0)
            for(var key in this.menuList) {
              if(this.menuList[key].upper_menu_code == this.upperMenuCode){
                this.selectedMenu.push(this.menuList[key])
              }              
            }
          }
        },
        mounted() {
            this.axios.get("/main/menuList/menuInfo", { params: { type: 2 } }).then((res) => {
                this.menuList = res.data
                this.$parent.setMenuCode('T01') // 초기 left menu 세팅
            })            
        }
    }
</script>