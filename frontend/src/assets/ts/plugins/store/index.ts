import type { InjectionKey } from "vue";
import { createStore, useStore as baseUseStore, Store } from "vuex";
import createPersistedState from 'vuex-persistedstate';

export interface State {
    userId: number
    routeName: string
    upperMenuCode: string
    upperMenuName: string
    currentMenu: string
    currentMenuName: string
    isRouteBack: boolean
}

export const key: InjectionKey<Store<State>> = Symbol();
// vue 컴포넌트에서 store 내부의 state에 대한 타입을 추론하게 해준다.

export default createStore<State>({
  state() {
    return {
      userId: 0,
      routeName: 's',
      upperMenuCode: 'T01',
      upperMenuName: '매입관리',
      currentMenu: 'L11',
      currentMenuName: '매입등록',
      isRouteBack: false
    };
  },
  mutations: {
    setUserId(state, payload: number) {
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
    setCurrentMenu(state, currentMenu: any) {
      state.currentMenu = currentMenu
    },
    setCurrentMenuName(state, currentMenuName: any) {
      state.currentMenuName = currentMenuName
    },
    setIsRouteBack(state, isRouteBack: boolean): any {
      state.isRouteBack = isRouteBack
    }       
  },
  getters: {
  },
  plugins: [
    createPersistedState({
      paths: ['userId', 'currentMenu','upperMenuName', 'upperMenuCode', 'currentMenuName']
    })
  ]
});

export const useStore = () => {
  return baseUseStore(key);
};



 

  