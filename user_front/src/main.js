import { createApp } from 'vue'
import App from './App.vue'

import {createPinia} from 'pinia'
import {router} from './routers/router'
import axios from 'axios'
import naive from 'naive-ui'

const app=createApp(App)
app.use(createPinia())
app.use(router)
app.use(naive)

axios.defaults.baseURL='http://localhost:8080'
axios.defaults.headers.common['Authorization']='Bearer '+localStorage.getItem('token')
axios.defaults.headers.post['Content-Type']='application/json'
axios.defaults.timeout=30000
app.provide('axios',axios)

//请求拦截器
axios.interceptors.request.use(
    config=>{
        const token=localStorage.getItem('token')
        if(token){
            config.headers['Authorization']='Bearer '+token
        }
        return config
    },
    error=>Promise.reject(error)
)
//响应拦截器
axios.interceptors.response.use(
    response=>response,
    error=>{
        if(error.response&&(error.response.status===401||error.response.status===403)){
            router.push('/login')
        }
        return Promise.reject(error)
    }
)

//路由守卫
router.beforeEach((to,from,next)=>{
    const token=localStorage.getItem('token')
    const page=to.query.page
    
    const needAuthPages=['TDepartmentDetail','TFieldsDetail','SResume','TResume','SDirectionDetail','SIntroductionDetail']

    if(needAuthPages.includes(page)&&!token){
       next('/login')
    }
    if(to.meta.requireAuth&&!token){
        next('/login')
    }else{
        next()
    }
})

app.mount('#app')
