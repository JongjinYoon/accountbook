import axiosInstance from "../axios"

interface item {
  [key: string]: number | string
}

export default {
    install(app: any) {
    },
    

    fn_getTest() {
      return "getTest"
    }
}