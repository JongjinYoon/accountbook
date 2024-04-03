<template>
  <h1 v-show="startPage == 11">1111</h1>
  <nav aria-label="Page navigation example">
    <ul class="pagination justify-content-center">
      <li :class="{'page-item': true, 'disabled': preDisabled}">
        <a class="page-link" @click="goPre()" href="#" aria-label="Previous">
          <span aria-hidden="true">&laquo;</span>
        </a>
      </li>
      
      <li v-for="(startPage, index) in 10" :key="startPage" :class="{ 'page-item': true, 'active': active == index }"><a class="page-link" @click="goPage(startPage)" href="#">{{ startPage }}</a></li>

      <li :class="{'page-item': true, 'disabled': nextDisabled}">
        <a class="page-link" @click="goNext()" href="#" aria-label="Next">
          <span aria-hidden="true">&raquo;</span>
        </a>
      </li>
    </ul>
  </nav>
</template>

<script setup lang="ts">
  import { Ref, ref, defineProps, watch } from 'vue'
  // import { defineComponent } from 'vue'; 
  
  // export default defineComponent({
  //   name: 'Pagination',
  //   props: {
  //     itemCount: Number
  //   },    
  //   data() {
  //     return {
  //       startPage: 1 as number,
  //       currentPage: 1 as number,
  //       splitPage: 10 as number,
  //       totalPage: this.itemCount as number,
  //       endPage: 10 as number,
  //       active: 1 as number,
  //       preDisabled: false as boolean,
  //       nextDisabled: true as boolean
  //     }
  //   },
  //   methods: {
  //     goPage(currentPage: number) {
  //       this.currentPage = currentPage
  //     },
  //     goPre() {
  //       this.startPage = this.startPage - 10
  //       this.endPage = this.endPage - 10
  //       console.log("startPage : ",this.startPage)
  //       console.log("endPage : ",this.endPage)
        
  //       if(this.startPage == 1) !this.preDisabled
  //     },
  //     goNext() {
  //       !this.preDisabled

  //       this.startPage = this.startPage + 10

  //       if(this.totalPage - this.endPage > 10 ) {
  //         this.endPage = this.endPage + 10
  //       } else {
  //         this.endPage = this.totalPage
  //         !this.nextDisabled
  //       }
  //       console.log("startPage : ",this.startPage)
  //       console.log("endPage : ",this.endPage)        
  //     }
  //   },
  //   computed: {
  //     startPage: 1
  //   },
  //   mounted() {
  //     console.log(this.itemCount)
  //   }
  // })

  const props = defineProps({
    itemCount: Number,
  })
  
  const startPage: Ref<number> = ref(11)
  const currentPage: Ref<number> = ref(1)
  const splitPage: Ref<number> = ref(10)
  const totalPage: Ref<number> = ref(props.itemCount)
  const endPage: Ref<number> = ref(10)
  const active: Ref<number> = ref(1)
  const preDisabled: Ref<boolean> = ref(true)
  const nextDisabled: Ref<boolean> = ref(false)
    
  // function goPage(selectedPage: number) {
  //   currentPage.value = selectedPage
  // }

  // function goPre() {
  //   startPage.value = startPage.value - 10
  //   endPage.value = endPage.value - 10
  //   console.log("startPage : ",startPage.value)
  //   console.log("endPage : ",endPage.value)
    
  //   if(startPage.value == 1) preDisabled.value = !preDisabled.value
  // }

  // function goNext() {
  //   console.log("preDisabled : ",preDisabled.value)
  //   if(preDisabled.value) preDisabled.value = !preDisabled.value
  //   console.log("preDisabled1 : ",preDisabled.value)
  //   //startPage.value = startPage.value + 10
  //   //endPage.value = (totalPage.value - endPage.value > 10 ? endPage.value = endPage.value + 10 : totalPage.value)
  //   startPage.value = 11
  //   endPage.value = 20
  //   if(startPage.value == 1) !nextDisabled.value
  //   console.log("nextDisabled : ",nextDisabled.value)
  //   console.log("startPage : ",startPage.value)
  //   console.log("endPage : ",endPage.value)        
  // }

  // watch(startPage, () => {    
  //   currentPage.value = startPage.value
  //   console.log("currentPage : ", currentPage.value)
  // })


</script>