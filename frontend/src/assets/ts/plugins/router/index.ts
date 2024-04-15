import { createRouter, createWebHistory } from "vue-router"; 
import LoginView from '@/components/LoginView.vue';
import MainContent from '@/components/MainContent.vue';
import GoodsList from '@/components/GoodsList.vue';
import RegistGoods from '@/components/RegistGoods.vue';
import NotFoundView from '@/exception/NotFoundView.vue';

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
            name: "GoodsList",      
            components: { 
                default: GoodsList
            },    
        },
        {      
            path: "/registGoods",      
            name: "registGoods",    
            components: { 
                default: RegistGoods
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
