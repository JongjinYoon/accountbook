import axiosInstance from "../plugins/axios"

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