import { createRouter, createWebHistory } from "vue-router"; 
import LoginView from '@/components/login/LoginView.vue'
import MainContent from '@/components/MainContent.vue';
import NotFoundView from '@/exception/NotFoundView.vue';
import GoodsList from '@/components/contents/stock/goods/GoodsList.vue';
import RegistGoods from '@/components/contents/stock/goods/RegistGoods.vue';
import RegistCode from "@/components/contents/etc/code/RegistCode.vue";
import CodeList from "@/components/contents/etc/code/CodeList.vue";
import MenuList from "@/components/contents/etc/menu/MenuList.vue";
import RegistMenu from "@/components/contents/etc/menu/RegistMenu.vue";
import CompanyList from "@/components/contents/etc/company/CompanyList.vue";
import RegistCompany from "@/components/contents/etc/company/RegistCompany.vue";

const router = createRouter({  
    history: createWebHistory(""),  
    routes: [
        {      
            path: "/login", // 추후 루트경로로 변경     
            name: "root",
            components: { 
                login: LoginView
            }    
        },
        {      
            path: "/home",      
            name: "home",      
            components: { 
                default: GoodsList
            },    
        },
        {      
            path: "/user/login",      
            name: "login",
            components: { 
                login: LoginView
            }    
        },
        {      
            path: "/",      // 로그인 페이지 활성화 하면 삭제
            name: "GoodsList1",      
            components: { 
                default: GoodsList
            },    
        },
        {      
            path: "/stock/goods/goodsList",      
            name: "goodsList",      
            components: { 
                default: GoodsList
            },    
        },
        {      
            path: "/stock/goods/registGoods",      
            name: "registGoods",    
            components: { 
                default: RegistGoods
            }   
        },
        {
            path: '/etc/code/registCode',
            name: 'registCode',
            components: { 
                default: RegistCode
            }
        },
        {
            path: '/etc/code/codeList',
            name: 'codeList',
            components: { 
                default: CodeList
            } 
        },
        {
            path: '/etc/menu/menuList',
            name: 'menuList',
            components: { 
                default: MenuList
            } 
        },
        {
            path: '/etc/menu/registMenu',
            name: 'registMenu',
            components: { 
                default: RegistMenu
            }
        },
        {
            path: '/etc/company/companyList',
            name: 'companyList',
            components: { 
                default: CompanyList
            } 
        },
        {
            path: '/etc/company/registCompany',
            name: 'registCompany',
            components: { 
                default: RegistCompany
            }
        },
        {
            path: '/:pathMatch(.*)*',
            name: 'notFound',
            components: { 
                error: NotFoundView
            } 
        },
    ],
}); 

export default router;
