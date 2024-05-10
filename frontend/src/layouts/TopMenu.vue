<template>
    <svgIcon />
    <header class="navbar navbar-dark sticky-top bg-dark flex-md-nowrap p-0 shadow">
          <router-link class="navbar-brand col-md- col-lg-2 me-0 px-3" to="/home"> 
           <img src="../assets/logo.png" alt="logo" />
          </router-link>
        <nav class="navbar navbar-expand-lg bg-body-tertiary" style="width: 100%; background-color: #e3f2fd;">
            <div class="container-fluid">
                <div class="collapse navbar-collapse" id="navbarSupportedContent">
                    <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                        <li v-for = "(item, index) in items" :key="item.menuInfoPk" class="nav-item" @click="setSelected(index)">
                            <a class="fw-bolder" :class="{ 'nav-link': true, 'active': selected == index}" @click="setMenuCode(item.menuCode, item.menuName)" href="#">{{ item.menuName }}</a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>
    </header>    
</template>

<script lang="ts">
    import { defineComponent } from 'vue';
    import axios from "axios";
    import svgIcon from '@/layouts/svgIcon.vue'
    import store from '@/assets/ts/plugins/store';

    interface menu {
        menuInfoPk: number,
        type: number,
        menuName: String,
        upperMenuCode: String,
        menuCode: String,       
    }

    export default defineComponent({
        name: 'TopMenu',
        components: {
            svgIcon
        },
        emits: ['setMenuCode'],
        data() {
            return {
                items: [] as Array<menu>,
                selected: 0 as number
            }
        },
        methods: {
            setSelected(index: number) {
                this.selected = index
            },
            setMenuCode(menuCode: String, menuName: String) {
                store.commit('setUpperMenuName', menuName)
                store.commit('setCurrentMenuName', "")
                this.$emit('setMenuCode', menuCode)
            }
        },
        mounted() {
            axios.get("/main/menuList/menuInfo", { params: { type: 1 } }).then((res) => {
                this.items = res.data;
            })
        }
    })
</script>

<style scoped>
    .navbar-brand {
        /* padding-top: .75rem;
        padding-bottom: .75rem; */
        background-color: rgba(0, 0, 0, .25);
        box-shadow: inset -1px 0 0 rgba(0, 0, 0, .25);
    }

    .navbar .form-control {
        padding: .75rem 1rem;
    }

    img {
        width: 70px;
        height: 45px;
        object-fit: scale-down;
        object-position: center;
    }

    .navbar-dark .navbar-nav .nav-link {
        color: black;
    }
</style>