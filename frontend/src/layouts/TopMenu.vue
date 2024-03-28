<template>
    <header class="navbar navbar-dark sticky-top bg-dark flex-md-nowrap p-0 shadow">
        <a class="navbar-brand col-md- col-lg-2 me-0 px-3" href="#">21 °C</a>
        <nav class="navbar navbar-expand-lg bg-body-tertiary" style="width: 100%; background-color: #e3f2fd;">
            <div class="container-fluid">
                <div class="collapse navbar-collapse" id="navbarSupportedContent">
                    <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                        <li v-for = "item in items" :key="item.menu_info_pk" class="nav-item">
                            <a class="nav-link active" aria-current="page" href="#" @click="setMenuCode(item.menu_code)">{{ item.menu_name }}</a>
                        </li>
                    </ul>
                    <form class="d-flex" role="search">
                        <input class="form-control me-2" type="search" placeholder="Search" aria-label="Search">
                        <button class="btn btn-outline-success" type="submit">Search</button>
                    </form>
                    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
                        <span class="navbar-toggler-icon"></span>
                    </button>
                </div>
            </div>
        </nav>
    </header>    
</template>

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
        name: 'TopMenu',
        data() {
            return {
                items: [] as Array<menu>
            }
        },
        methods: {
            setMenuCode(menuCode: String) {
                this.$emit('setMenuCode', menuCode); 
            }
        },
        mounted() {
            axios.get("/main/menuList/menuInfo", { params: { type: 1 } }).then((res) => {
                this.items = res.data;
            })
        }
    })
</script>