import type { InjectionKey } from "vue";
import { createStore, useStore as baseUseStore, Store } from "vuex";
import createPersistedState from 'vuex-persistedstate';

interface code {
  upperCode: string,
  code: string,
  codeName: string
}

export interface State {
    userTbPk: number
    userId: string
    routeName: string
    activeMenu: number
    upperMenuCode: string
    upperMenuName: string
    currentMenuCode: string
    currentMenuName: string
    isRouteBack: boolean
    isBookmark: boolean
    commonCode: Array<code>
}

export const key: InjectionKey<Store<State>> = Symbol();
// vue 컴포넌트에서 store 내부의 state에 대한 타입을 추론하게 해준다.

export default createStore<State>({
  state() {
    return {
      userTbPk: 0,
      userId: "",
      routeName: 's',
      activeMenu: 0,
      upperMenuCode: 'T01',
      upperMenuName: '매입관리',
      currentMenuCode: 'L11',
      currentMenuName: '매입등록',
      isRouteBack: false,
      isBookmark: false,
      commonCode: []
    };
  },
  mutations: {
    setUserTbPk(state, userTbPk: number) {
      state.userTbPk = userTbPk;
    },
    setUserId(state, payload: string) {
      state.userId = payload;
    },
    setRouteName(state, routeName: any) {
      state.routeName = routeName
    },
    setUpperMenuCode(state, upperMenuCode: any) {
      state.upperMenuCode = upperMenuCode
    },
    setUpperMenuName(state, upperMenuName: any) {
      state.upperMenuName = upperMenuName
    },
    setCurrentMenuCode(state, currentMenuCode: any) {
      state.currentMenuCode = currentMenuCode
    },
    setCurrentMenuName(state, currentMenuName: any) {
      state.currentMenuName = currentMenuName
    },
    setIsRouteBack(state, isRouteBack: boolean): any {
      state.isRouteBack = isRouteBack
    },
    setIsBookmark(state, isBookmark: boolean): any {
      state.isBookmark = isBookmark
    },
    setActiveMenu(state, activeMenu: number): any {
      state.activeMenu = activeMenu
    },
    setCommonCode(state, commonCode: Array<code>): any {
      state.commonCode = commonCode
    }
  },
  getters: {
  },
  plugins: [
    createPersistedState({
      paths: ['userTbPk', 'userId', 'activeMenu', 'currentMenuCode','upperMenuName', 'upperMenuCode', 'currentMenuName', 'isBookmark', 'commonCode']
    })
  ]
});

export const useStore = () => {
  return baseUseStore(key);
};



 

  