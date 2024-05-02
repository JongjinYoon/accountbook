import axios, { AxiosInstance } from 'axios';
import lodash from '@/assets/ts/plugins/lodash';
import qs from "qs";

const axiosInstance = axios.create({
    baseURL: 'http://localhost:8080/',
    headers: {
        'Content-Type': 'application/json',
    },
});

// Add a request interceptor
axiosInstance.interceptors.request.use(function (config) {
    // Do something before request is sent
    return config;
  }, function (error) {
    if (error.response && error.response.status === 401) {
      alert("401")
    } else if (error.response && error.response.status === 404) {
      alert("404")
    } else if (error.response && error.response.status === 500) {
      alert("500")
    } else {
      alert("알 수 없는 오류")
    }
    return Promise.reject(error);
  });
  
  // Add a response interceptor
  axiosInstance.interceptors.response.use(function (response) {
    // Any status code that lie within the range of 2xx cause this function to trigger
    // Do something with response data
    response.data = lodash.methods.snakeToCamel(response.data)

    if(response.config.method == "post" && response.status == 200 && response.data == 'insert') alert("저장되었습니다.")

    if(response.config.method == "post" && response.status == 200 && response.data == 'delete') alert("삭제되었습니다.")
      
    return response;
  }, function (error) {
    if (error.response && error.response.status === 401) {
      alert("401")
    } else if (error.response && error.response.status === 404) {
      alert("404")
    } else if (error.response && error.response.status === 500) {
      alert("500")
    } else {
      alert("알 수 없는 오류")
    }
    return Promise.reject(error);
  });

  function getApi(url:string, params?:Object) {
    return axiosInstance.get(url, {
      params: params,
      paramsSerializer: params => {
      return qs.stringify(params, { arrayFormat : 'brackets' })
    }})
  }

  function postApi(url:string, param?: Object | Array<any> | string | number) {
    console.log(param)
    return axiosInstance.post(url, param)
  }


export default axiosInstance
export {
  getApi,
  postApi
}