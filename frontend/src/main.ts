import { createApp } from 'vue'
import App from '@/App.vue'
import router from '@/assets/ts/plugins/router'
import BootstrapVue3 from 'bootstrap-vue-3'
import store, { key } from "@/assets/ts/plugins/store";
import common from './assets/ts/lib/common'

// Optional, since every component import their Bootstrap functionality
// the following line is not necessary
// import 'bootstrap'

import 'bootstrap/dist/css/bootstrap.css'
import 'bootstrap-vue-3/dist/bootstrap-vue-3.css'

const app = createApp(App)

app.use(router) // router 설정

app.use(store, key) // Vuex 설정

app.use(BootstrapVue3) // bootstrap3 설정

app.provide('$common',common)

app.mount('#app') // app mount
