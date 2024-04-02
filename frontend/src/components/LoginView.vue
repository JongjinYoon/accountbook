<template>
    <main class="form-signin">
        <form v-on:submit.prevent> <!-- preventDefault 대신 v-on:submit.prevent 작성해주면 새로고침 안됨-->
            <h1 class="h3 mb-3 fw-normal">Please sign in</h1>

            <div class="form-floating">
            <input type="id" class="form-control" id="floatingInput" placeholder="" v-model="state.form.userId">
            <label for="floatingInput">ID</label>
            </div>
            <div class="form-floating">
            <input type="password" class="form-control" id="floatingPassword" placeholder="Password" v-model="state.form.userPwd">
            <label for="floatingPassword">Password</label>
            </div>

            <!-- <div class="checkbox mb-3">
            <label>
                <input type="checkbox" value="remember-me"> Remember me
            </label>
            </div> -->
            <button class="w-100 btn btn-lg btn-primary" @click="submit()">Sign in</button>
        </form>
    </main>
</template>

<script lang="ts">
    import router from '@/router';
    import store from '@/store';
    import axios from 'axios';
    import { defineComponent, reactive } from 'vue';

    export default defineComponent({
        setup() {
            const state = reactive({
                form: {
                    userId:"",
                    userPwd:""
                }
            })

            const submit = () => {
                axios.post("/user/login", state.form).then((res) => {
                    callback(res.data)
                })
            }

            const callback = (data: number) => {  
                if(data > 0) {
                    store.commit('setUserId', data)
                    router.replace({path: "/home"})
                } else {
                    alert("로그인에 실패하였습니다.")
                }       
            }

            return { state, submit }
        },
        mounted() {
        },
        methods: {
        }
    })
</script>

<style>
.form-signin {
  width: 100%;
  max-width: 330px;
  padding: 15px;
  margin: auto;
}

.form-signin .checkbox {
  font-weight: 400;
}

.form-signin .form-floating:focus-within {
  z-index: 2;
}

.form-signin input[type="email"] {
  margin-bottom: -1px;
  border-bottom-right-radius: 0;
  border-bottom-left-radius: 0;
}

.form-signin input[type="password"] {
  margin-bottom: 10px;
  border-top-left-radius: 0;
  border-top-right-radius: 0;
}
</style>