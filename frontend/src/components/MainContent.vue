<template>
    
    <div class="container-fluid">
        <div class="row"> 
        <main class="col-md-9 ms-sm-auto col-lg-10 px-md-4">
            <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
                <h1 class="h2">Test12345~!!!</h1>
                <!--<div class="btn-toolbar mb-2 mb-md-0">
                    <div class="btn-group me-2">
                    <button type="button" class="btn btn-sm btn-outline-secondary">Share</button>
                    <button type="button" class="btn btn-sm btn-outline-secondary">Export</button>
                    </div>
                    <button type="button" class="btn btn-sm btn-outline-secondary dropdown-toggle">
                    <span data-feather="calendar"></span>
                    This week
                    </button>
                </div>-->
            </div>

            <canvas class="my-4 w-100" id="myChart" width="900" height="380"></canvas>        
        </main>
        </div>
    </div>
</template>

<script>
    export default {
        name: 'MainContent',
        components: {

        },
        methods: {

        },
        setup() {
            // onMounted(function() {
            //     this.axios.get("/main/menuList/menuInfo").then((res) => {
            //         console.log(res);
            //     })
            // })            
        },
        mounted() {
            this.axios.get("/main/menuList/menuInfo", { params: { type: 2 } }).then((res) => {
                    console.log(res);
                })
        }
    }
</script>