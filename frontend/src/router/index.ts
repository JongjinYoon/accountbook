import { createRouter, createWebHistory } from "vue-router"; 

const router = createRouter({  
    history: createWebHistory(""),  
    routes: [
        {      
            path: "/",      
            name: "MainContent",      
            component: () => import("../components/MainContent.vue"),    
        },
        {      
            path: "/registGoods",      
            name: "RegistGoods",      
            component: () => import("../components/RegistGoods.vue"),    
        },
    ],
}); 

export default router;
