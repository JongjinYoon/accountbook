import type { InjectionKey } from "vue";
import { createStore, useStore as baseUseStore, Store } from "vuex";

export interface State {
    userId: number;
    routeName: string;
}

export const key: InjectionKey<Store<State>> = Symbol();
// vue 컴포넌트에서 store 내부의 state에 대한 타입을 추론하게 해준다.

export default createStore<State>({
  state() {
    return {
      userId: 0,
      routeName: 's'
    };
  },
  mutations: {
    setUserId(state, payload: number) {
      state.userId = payload;
    },
    setRouteName(state, routeName: any){
      state.routeName = routeName
    }
  },
});

export const useStore = () => {
  return baseUseStore(key);
};