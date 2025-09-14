declare namespace API {
  type BaseResponseString = {
    code?: number
    data?: string
    message?: string
  }
}

// 声明 request 模块
declare module '@/request' {
  import { AxiosInstance } from 'axios'
  const request: AxiosInstance
  export default request
}
