import { createApp } from 'vue'
import App from '@/App.vue'
import router from '@/assets/ts/plugins/router'
import BootstrapVue3 from 'bootstrap-vue-3'
import store, { key } from "@/assets/ts/plugins/store"
import common from './assets/ts/lib/common'
import emitter from './assets/ts/plugins/emitter'
import '@/assets/bootstrap/bootstrap.css'
import '@/assets/bootstrap/bootstrap.min.css'

const app = createApp(App)

app.use(router) // router 설정

app.use(store, key) // Vuex 설정

app.use(BootstrapVue3) // bootstrap3 설정

app.provide('$common',common)

app.provide('$emitter',emitter)

app.mount('#app') // app mount
