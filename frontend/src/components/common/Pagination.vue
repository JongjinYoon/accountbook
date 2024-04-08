<template>
  <nav aria-label="Page navigation example" class="fixed">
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
      items: Object,
      tableKey: Number // 부모 컴포넌트에서 넘어온 key
    },
    setup(props) {      
      const totalPage: number = Math.ceil(props.items.length/10)
      const splicePage: number = totalPage < 10 ? totalPage : 10 // 페이징 버튼 개수
      const preDisabled: boolean = true
      const nextDisabled: boolean = totalPage < 10 ? true : false
      
      return { totalPage, splicePage,  preDisabled, nextDisabled }
    },    
    data() {
      return {
        startPage: 1 as number,
        active: 1 as number,
        viewList: [] as Array<Object>
      }
    },
    methods: {
      goPage(selectedPage: number, active: number) {
        this.active = active // 버튼 색칠
        console.log("items : ", this.items)
        this.viewList.splice(0)

        let lastPage = Math.ceil(this.items.length/10)
        
        if(selectedPage == lastPage) { // 마지막 페이지
          let index = Math.floor(this.items.length/10)*10
          let endArr = this.items.length

          for(index; index < endArr; index++) {
            this.viewList.push(this.items[index])
          }
        } else {
          for(let i = 10; i > 0; i--) {
          this.viewList.push(this.items[(selectedPage*10) - i])
          }    
        }
        
        this.$emit('setViewList', this.viewList);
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
      }
    },
    mounted() {
      this.goPage(1, 1)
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