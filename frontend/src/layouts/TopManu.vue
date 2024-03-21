<template>
    <header class="navbar navbar-dark sticky-top bg-dark flex-md-nowrap p-0 shadow">
        <a class="navbar-brand col-md- col-lg-2 me-0 px-3" href="#">21 °C</a>
        <nav class="navbar navbar-expand-lg bg-body-tertiary" style="width: 100%; background-color: #e3f2fd;">
            <div class="container-fluid">
                <div class="collapse navbar-collapse" id="navbarSupportedContent">
                    <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                        <li class="nav-item">
                        <a class="nav-link active" aria-current="page" href="#">매입관리</a>
                        </li>
                        <li class="nav-item">
                        <a class="nav-link" href="#">매출관리</a>
                        </li>
                        <li class="nav-item">
                        <a class="nav-link" href="#">재고관리</a>
                        </li>
                    </ul>
                    <form class="d-flex" role="search">
                        <input class="form-control me-2" type="search" placeholder="Search" aria-label="Search">
                        <button class="btn btn-outline-success" type="submit">Search</button>
                    </form>
                    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
                        <span class="navbar-toggler-icon"></span>
                    </button>
                </div>
            </div>
        </nav>
    </header>    
</template>

<script>
    export default {
        name: 'TopManu'
    }
</script>