import { createRouter, createWebHistory } from "vue-router";
const router = createRouter({
    history: createWebHistory(""),
    routes: [
        {
            path: "/",
            name: "MainContent",
            component: () => import("../components/MainContent.vue"),
        },
    ],
});
export default router;
//# sourceMappingURL=index.js.map