import { createRouter, createWebHistory } from "vue-router"; 
import LoginView from '@/components/LoginView.vue';
import MainContent from '@/components/MainContent.vue';
import RegistGoods from '@/components/RegistGoods.vue';

const router = createRouter({  
    history: createWebHistory(""),  
    routes: [
        {      
            path: "/user/login",      
            name: "LoginView",
            components: { 
                default: LoginView
            }    
        },
        {      
            path: "/home",      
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
    ],
}); 

export default router;
