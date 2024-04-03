import { createRouter, createWebHistory } from "vue-router"; 
import LoginView from '@/components/LoginView.vue';
import MainContent from '@/components/MainContent.vue';
import RegistGoods from '@/components/RegistGoods.vue';
import NotFoundView from '@/exception/NotFoundView.vue'

const router = createRouter({  
    history: createWebHistory(""),  
    routes: [
        {      
            path: "/login", // 추후 루트경로로 변경     
            name: "root",
            components: { 
                loginComponent: LoginView
            }    
        },{      
            path: "/home",      
            name: "home",      
            components: { 
                default: MainContent
            },    
        },
        {      
            path: "/user/login",      
            name: "LoginView",
            components: { 
                loginComponent: LoginView
            }    
        },
        {      
            path: "/",      // 로그인 페이지 활성화 하면 삭제
            name: "MainContent",      
            components: { 
                default: MainContent
            },    
        },
        {      
            path: "/registGoods",      
            name: "RegistGoods",    
            components: { 
                default: RegistGoods
            }   
        },
        {
            path: '/:pathMatch(.*)*',
            name: 'not-found',
            components: { 
                error: NotFoundView
            } 
        },
    ],
}); 

export default router;
