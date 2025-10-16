<template>
    <div class="login-card-container">
        <h2>{{LoginMethods}}登录</h2>
        <n-form ref="formRef" :model="model" :rules="rules">
            <n-form-item :path="fieldMap[LoginMethods]" :label="LoginMethods">
                <n-input v-model:value="model[fieldMap[LoginMethods]]"/>
            </n-form-item>
    
            <n-form-item path="password" label="密码" style="margin-bottom: 20px;">
                <n-input
                v-model:value="model.password"
                type="password"
                />
            </n-form-item>
    
            <n-button tertiary type="warning" style="margin-right: 30px;" @click="jumpTosignup">
                注册
            </n-button>
            <n-button tertiary type="warning" v-if="LoginMethods!='账号'" @click="LoginMethods='账号'">
                账号登陆
            </n-button>
            <n-button tertiary type="warning" v-if="LoginMethods!='手机号'" @click="LoginMethods='手机号'">
                手机号登陆
            </n-button>
            <n-button tertiary type="warning" v-if="LoginMethods!='邮箱'" @click="LoginMethods='邮箱'">
                邮箱登陆
            </n-button>
            <n-button type="success" @click="LogIn" style="float:right">
                提交
            </n-button>
        </n-form>
    </div>
    </template>
    <script setup>
    import {useRouter}from "vue-router"
    import {ref,reactive,inject} from "vue"
    
    
    const axios=inject("axios")
    const router=useRouter()
    const LoginMethods=ref("账号")
    const model=reactive({
        account:"",
        password:"",
        telephone:"",
        email:""
    })
    const fieldMap={
        "账号":"account",
        "手机号":"telephone",
        "邮箱":"email"
    }
    const rules=({
        account:{
            required:true,
            validator:(rule,value)=>{
                if(LoginMethods.value=="账号"){
                if(value.length<6){return new Error("账号长度不少于6位");}
                if(!value){return new Error("账号不能为空");}
                const hasNumber=/\d/.test(value);//数字
                const hasLetter=/[a-zA-Z]/.test(value);//字符
                if(!hasNumber){
                    return new Error("账号必须包含数字");
                }if(!hasLetter){
                    return new Error("账号必须包含字符");
                }
                console.log("----valid----")
                    console.log(hasNumber)
                    console.log(hasLetter)
                return hasNumber&&hasLetter
                }
            },
            trigger:['input','blur']
        },
        telephone:{
            required:true,
            validator:(rule,value)=>{
            if(LoginMethods.value=="手机号"){
                if(!value)return new Error("手机号不能为空");
                const hasNumber=/\d/.test(value);
                if(!hasNumber) return new Error("手机号必须包含数字");
                if(value.length!=11) return new Error("手机号长度必须为11位");
                return true;
                }
            },
            trigger:['input','blur']
        },
        email:{
            required:true,
            validator:(rule,value)=>{
                if(LoginMethods.value=="邮箱"){
                if(!value)return new Error("邮箱不能为空");
                const emailRegex=/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value);
                if(!emailRegex) return new Error("邮箱格式错误");
                return true;
                }
            },
            trigger:['input','blur']
        },
        password:{
            required:true,
            validator:(rule,value)=>{
                if(value.length<6){return new Error("密码长度不少于6位");}
                if(!value){return new Error("密码不能为空");}
                const hasNumber=/\d/.test(value);//数字
                const hasLetter=/[a-zA-Z]/.test(value);//字符
                if(!hasNumber){
                    return new Error("密码必须包含数字");
                }if(!hasLetter){
                    return new Error("密码必须包含字符");
                }
                console.log("----valid----")
                    console.log(hasNumber)
                    console.log(hasLetter)
                return hasNumber&&hasLetter
            },
            trigger:['input','blur']
        }
     })
    
     const LogIn=async()=>{
        let res=await axios.post("/auth/login",{
            [fieldMap[LoginMethods.value]]:model[fieldMap[LoginMethods.value]],//改成"LoginMethods.value":model.value1
            "password":model.password
        },{timeout:30000}).catch((err)=>{console.log(err)})
        console.log(res.data)
        if(res.data.code==200){
            localStorage.setItem("token",res.data.data.token)
            localStorage.setItem("id",res.data.data.id)  
            localStorage.setItem("role",res.data.data.role)
            if(res.data.data.role=="STUDENT"){
                router.push("/Scontent")
            }
            else if(res.data.data.role=="TEACHER"){
                router.push("/Tcontent")
            }
        }else if(res.data.code==400){
            alert(res.data.msg)
        }
     }
     const jumpTosignup=()=>{
        router.push({
            path:"/signup"
        })
     }
    
    </script>
    <style scoped>
.login-card-container{
    width:360px;
    margin:50px auto;
    padding:30px;
    border-radius:12px;
    box-shadow:0 4px 20px rgba(0,0,0,0.15);
    background-color:#fff;
}
    </style>