import mitt from 'mitt';

// 이벤트 이름과 매개변수 타입을 정의합니다.(매개변수가 없으면 void)
type Events = {
  modalControll: string // from App.vue
}

const emitter = mitt<Events>() // 제네릭 타입으로 이벤트 타입을 지정합니다.

export default emitter
