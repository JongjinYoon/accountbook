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
    console.log('request interceptor!!!!')
    return config;
  }, function (error) {
    // Do something with request error
    return Promise.reject(error);
  });
  
  // Add a response interceptor
  axiosInstance.interceptors.response.use(function (response) {
    // Any status code that lie within the range of 2xx cause this function to trigger
    // Do something with response data
    response.data = lodash.methods.snakeToCamel(response.data)
    console.log('response interceptor!!!!')
    return response;
  }, function (error) {
    // Any status codes that falls outside the range of 2xx cause this function to trigger
    // Do something with response error
    return Promise.reject(error);
  });

  function getApi(url:string, params:Object) {
    return axiosInstance.get(url, {
      params: params,
      paramsSerializer: params => {
      return qs.stringify(params, { arrayFormat : 'brackets' })
    }})
  }

  function postApi(url:string, param: Object | Array<any> | string | number) {
    return axiosInstance.post(url, param)
  }

export default axiosInstance
export {
  getApi,
  postApi
}