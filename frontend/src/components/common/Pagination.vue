<template>
  <nav aria-label="Page navigation example" class="fixed">
    <ul class="pagination justify-content-center" :class="{ 'pagination-sm': props.isSmall}">
      <li :class="{'page-item': true, 'disabled': isPreDisabled}">
        <a class="page-link" @click="goPre()" style="cursor:pointer;" aria-label="Previous">
          <span aria-hidden="true">&laquo;</span>
        </a>
      </li>
      
      <li v-for="(paging, index) in splicePage" :key="index" :class="{ 'page-item': true, 'active': active == paging }">
        <a class="page-link" @click="goPage(startPage + index, paging)" style="cursor:pointer;">
          {{ startPage + index }}
        </a>
      </li>
      
      <li :class="{'page-item': true, 'disabled': isNextDisabled}">
        <a class="page-link" @click="goNext()" style="cursor:pointer;" aria-label="Next">
          <span aria-hidden="true">&raquo;</span>
        </a>
      </li>
    </ul>
  </nav>
</template>

<script lang="ts">
  export default { name : 'pagination'}
</script>

<script setup lang="ts">
  import { PropType, defineProps, onMounted, ref, watch } from 'vue' 

  const props = defineProps({
    items: Array as PropType<item[]>,
    isSmall: Boolean
  })

  const emit = defineEmits([
    'setViewList'
  ])

  interface item {
    [key: string]: any
  }

  const listCount       = ref(10)                                            // 한 페이지에 보일 데이터 개수(나중에 부모컴포넌트에서 전달받아서 페이지 뷰 세팅)
  const totalPage       = ref(Math.ceil(props.items.length/listCount.value) == 0 ? 1 : Math.ceil(props.items.length/listCount.value)) // 총 페이지 개수
  const splicePage      = ref(totalPage.value < 10 ? totalPage.value : 10)         // 페이징 버튼 개수
  const isPreDisabled   = ref(true)                                          // 앞으로 버튼 활성화 여부(true: 비활성화, false: 활성화)
  const isNextDisabled  = ref(totalPage.value < 11 ? true : false)           // 뒤로 버튼 활성화 여부 (true: 비활성화, false: 활성화)
  const startPage       = ref(1)                                             // 시작페이지
  const active          = ref(1)                                             // 활성화 페이지

  function setPage() {
    listCount.value = 10
    totalPage.value = Math.ceil(props.items.length/listCount.value) == 0 ? 1 : Math.ceil(props.items.length/listCount.value)
    splicePage.value = totalPage.value < 10 ? totalPage.value : 10
    isPreDisabled.value = true
    isNextDisabled.value = totalPage.value < 11 ? true : false
    startPage.value = 1
    active.value = 1    
  }

  function goPage(selectedPage: number, activePage: number) {
    active.value = activePage // 버튼 활성화
    const viewList: item[] = [] // 한 페이지에 보일 데이터 배열, 객체 요소는 변경되어도 반응성을 잃어버리기 때문에 함수 내에서 재선언
    
    let lastPage = Math.ceil(props.items.length/10)

    if(selectedPage == lastPage) { // 마지막 페이지
      let index = props.items.length%listCount.value == 0 ? props.items.length - listCount.value : Math.floor(props.items.length/listCount.value)*listCount.value // 이전페이지까지의 데이터 개수
      let endArr = props.items.length
      
      for(index; index < endArr; index++) {
        viewList.push(props.items[index])
      }
    } else {
      for(let i = listCount.value; i > 0; i--) {
        viewList.push(props.items[(selectedPage*listCount.value) - i])
      }    
    }
    
    emit('setViewList', viewList)
  }

  function goPre() {
    if(startPage.value == 1) {
      isPreDisabled.value = true 
      return
    } 

    isNextDisabled.value = false

    if(splicePage.value != 10) splicePage.value = 10

    startPage.value = startPage.value - 10  

    goPage(startPage.value, 1)
  }

  function goNext() {
    isPreDisabled.value = false

    startPage.value = startPage.value + 10

    if(totalPage.value - startPage.value < 10 ) {
      splicePage.value = totalPage.value - startPage.value + 1
      isNextDisabled.value = true
    }
    goPage(startPage.value, 1)
  }

  watch (
    () => props.items,
    (items) => {
      if (items) { 
        setPage()
        goPage(1, 1)
      }
    },
    { immediate: true }
  )

  onMounted(() => {
    goPage(1, 1)
  }) 
</script>

<!-- options API sample -->
<!-- <script lang="ts">
  import { defineComponent } from 'vue';

  interface item {
    [key: string]: any
  }

  export default defineComponent({
    name: 'Pagination',
    props: {
      items:Object,
    },
    setup(props) {
      const listCount: number = 10 // 한 페이지에 보일 데이터 개수(나중에 부모컴포넌트에서 전달받아서 페이지 뷰 세팅)
      const totalPage: number = Math.ceil(props.items.length/listCount) // 총 페이지 개수
      const splicePage: number = totalPage < 10 ? totalPage : 10 // 페이징 버튼 개수
      const preDisabled: boolean = true // 앞으로 버튼 활성화 여부(true: 비활성화, false: 활성화)
      const nextDisabled: boolean = totalPage < 11 ? true : false // 뒤로 버튼 활성화 여부 (true: 비활성화, false: 활성화)
      
      return { totalPage, splicePage,  preDisabled, nextDisabled, listCount }
    },    
    data() {
      return {
        startPage: 1 as number, // 시작페이지
        active: 1 as number, // 활성화 페이지
        viewList: [] as Array<item> // 한 페이지에 보일 데이터 배열
      }
    },
    methods: {
      goPage(selectedPage: number, active: number) {
        this.active = active // 버튼 색칠
        console.log(this.items)
        this.viewList.splice(0)

        let lastPage = Math.ceil(this.items.length/10)
        
        if(selectedPage == lastPage) { // 마지막 페이지
          let index = this.items.length%this.listCount == 0 ? this.items.length - this.listCount : Math.floor(this.items.length/this.listCount)*this.listCount // 데이터 개수 10의 배수 처리
          let endArr = this.items.length
          
          for(index; index < endArr; index++) {
            this.viewList.push(this.items[index])
          }
        } else {
          for(let i = this.listCount; i > 0; i--) {
            this.viewList.push(this.items[(selectedPage*this.listCount) - i])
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
</script> -->