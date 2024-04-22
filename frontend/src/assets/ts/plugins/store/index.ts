import type { InjectionKey } from "vue";
import { createStore, useStore as baseUseStore, Store } from "vuex";
import createPersistedState from 'vuex-persistedstate';

export interface State {
    userId: number
    routeName: string
    upperMenuCode: string
    currentMenu: string
    form: Object
}

export const key: InjectionKey<Store<State>> = Symbol();
// vue 컴포넌트에서 store 내부의 state에 대한 타입을 추론하게 해준다.

export default createStore<State>({
  state() {
    return {
      userId: 0,
      routeName: 's',
      upperMenuCode: 'T01',
      currentMenu:'L11',
      form: {}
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
    setCurrentMenu(state, currentMenu: any) {
      state.currentMenu = currentMenu
    },
    setForm(state, form: Object): any {
      state.form = form
      return state.form
    }   
  },
  getters: {
    form: state => {
      return state.form
    }
  },
  plugins: [
    createPersistedState({
      paths: ['userId', 'currentMenu', 'upperMenuCode', 'form']
    })
  ]
});

export const useStore = () => {
  return baseUseStore(key);
};



 

  