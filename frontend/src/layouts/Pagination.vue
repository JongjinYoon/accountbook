<template>
  <nav aria-label="Page navigation example">
    <ul class="pagination justify-content-center">
      <li :class="{'page-item': true, 'disabled': preDisabled}">
        <a class="page-link" @click="goPre()" href="#" aria-label="Previous">
          <span aria-hidden="true">&laquo;</span>
        </a>
      </li>
      
      <li v-for="(paging, index) in splicePage" :key="index" :class="{ 'page-item': true, 'active': active == paging }"><a class="page-link" @click="goPage(startPage + index, paging)" href="#">{{ startPage + index }}</a></li>
      
      <li :class="{'page-item': true, 'disabled': nextDisabled}">
        <a class="page-link" @click="goNext()" href="#" aria-label="Next">
          <span aria-hidden="true">&raquo;</span>
        </a>
      </li>
    </ul>
  </nav>
</template>

<script lang="ts">
  import { defineComponent } from 'vue'; 
  export default defineComponent({
    name: 'Pagination',
    props: {
      itemCount: Number
    },
    setup(props) {      
      const totalPage: number = Math.ceil(props.itemCount/10)
      const splicePage: number = totalPage < 10 ? totalPage : 10
      const preDisabled: boolean = true
      const nextDisabled: boolean = totalPage < 10 ? true : false
      return { totalPage, splicePage,  preDisabled, nextDisabled }
    },    
    data() {
      return {
        startPage: 1 as number,
        active: 1 as number
      }
    },
    methods: {
      goPage(selectedPage: number, active: number) {
        this.active = active
        this.$emit('setViewList', selectedPage);
      },
      goPre() {
        if(this.startPage == 1) {
          this.preDisabled = true 
          return
        } 

        this.nextDisabled = false

        if(this.splicePage != 10) this.splicePage = 10

        this.startPage = this.startPage - 10  

        this.goPage(this.startPage, 1)
      },
      goNext() {
        this.preDisabled = false

        this.startPage = this.startPage + 10

        if(this.totalPage - this.startPage < 10 ) {
          this.splicePage = this.totalPage - this.startPage + 1
          this.nextDisabled = true
        }
        
        this.goPage(this.startPage, 1)
      },
    },
    mounted() {
      
    }
  })
</script>


<!-- script setup sample -->
<!-- <script setup lang="ts">
  import { defineProps, onMounted } from 'vue'  

  const props = defineProps({
    itemCount: Number,
  })

  interface page {
    startPage: number,
    pageArr: Array<number>,
    currentPage: number,
    totalPage: number,
    splicePage: number,
    active: boolean,
    preDisabled: boolean,
    nextDisabled: boolean
  }
  
  const pageData: page = {
    startPage: 1,
    pageArr: [],
    currentPage: 1,
    totalPage: props.itemCount,
    splicePage: 10,
    active: false,
    preDisabled: false,
    nextDisabled: true
  }

  function goPage(selectedPage: number) {
    pageData.currentPage = selectedPage
  }

  function goPre() {
    pageData.startPage = pageData.startPage - 10
    
    if(pageData.startPage == 1) pageData.preDisabled = !pageData.preDisabled
  }

  function goNext() {
    if(pageData.preDisabled) pageData.preDisabled = !pageData.preDisabled
    if(pageData.startPage == 1) !pageData.nextDisabled
  }

  const setPage = function(k: number) {
    for(let i = 0; i < 10; i++) {
      pageData.pageArr.push(i + k)
      console.log(pageData.pageArr[i]);
      
    }
  }

  onMounted(() => {
    setPage(11)
  }) 
</script> -->