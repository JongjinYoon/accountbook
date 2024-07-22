import mitt from 'mitt';

// 이벤트 이름과 핸들러 타입을 정의합니다.
type Events = {
  modalControll: string;
  // 다른 이벤트와 핸들러 타입을 추가할 수 있습니다.
};

const emitter = mitt<Events>(); // 제네릭 타입으로 이벤트 타입을 지정합니다.

export default emitter;
