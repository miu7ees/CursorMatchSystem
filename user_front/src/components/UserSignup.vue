<template>
    <div v-if="statusChoose" class="status">
        <n-button type="info" @click="setSRole()" round style="width:300px;height:200px">我是学生</n-button>
        <n-button type="warning" @click="setTRole()" round style="width:300px;height:200px">我是教师</n-button>
    </div>
    <div v-else class="signup_card">
        <n-form ref="formRef" :model="model" :rules="rules">
            <n-form-item path="account" label="账号">
                <n-input v-model:value="model.account" />
            </n-form-item>
            <n-form-item path="password" label="密码">
                <n-input v-model:value="model.password" type="password"/>
            </n-form-item>
            <n-form-item path="confirmPassword" label="确认密码">
                <n-input v-model:value="model.confirmPassword" />
            </n-form-item>
            <n-form-item path="telephone" label="手机号">
                <n-input v-model:value="model.telephone" />
            </n-form-item>
            <n-form-item path="email" label="邮箱">
                <n-input v-model:value="model.email" />
            </n-form-item>
            <n-button tertiary type="warning" @click="jumpToLogin()">
                账号登陆
            </n-button>
            <n-button type="success" @click="SignUp" style="float:right">
                提交
            </n-button>
        </n-form>
    </div>
    </template>
    <script setup>
    import {ref,reactive,inject} from "vue"
    import {useRouter} from "vue-router"
    const router=useRouter()
    const statusChoose=ref(true)
    const axios=inject("axios")
    const role=ref("")
    const model=reactive({
        account:"",
        password:"",
        confirmPassword:"",
        telephone:"",
        email:""
    })
    const rules=({
        account:{
            required:true,
            validator:(rule,value)=>{
                if(value.length<6) return new Error("账号长度不少于6位")
                if(!value) return new Error("账号不能为空")
                const hasNumber=/\d/.test(value)
                const hasLetter=/[a-zA-Z]/.test(value)
                if(!hasNumber){
                    return new Error("账号必须包含数字");
                }if(!hasLetter){
                    return new Error("账号必须包含字符");
                }
                return hasNumber&&hasLetter
            },
            trigger:['input','blur']
        },
        password:{
            required:true,
            validator:(rule,value)=>{
                if(value.length<6) return new Error("密码长度不少于6位")
                if(!value) return new Error("密码不能为空")
                const hasNumber=/\d/.test(value)
                const hasLetter=/[a-zA-Z]/.test(value)
                if(!hasNumber){
                    return new Error("密码必须包含数字");
                }if(!hasLetter){
                    return new Error("密码必须包含字符");
                }
                return true
            },
            trigger:['input','blur']
        },
        confirmPassword:{
            required:true,
            validator:(rule,value)=>{
                if(value.length<6) return new Error("确认密码长度不少于6位")
                if(!value) return new Error("确认密码不能为空")
                const hasNumber=/\d/.test(value)
                const hasLetter=/[a-zA-Z]/.test(value)
                if(!hasNumber){
                    return new Error("密码必须包含数字");
                }if(!hasLetter){
                    return new Error("密码必须包含字符");
                }
                if(value!=model.password) return new Error("两次密码输入不一致")
                return true
            },
            trigger:['input','blur']
        },
        email:{
            required:false,
            validator:(rule,value)=>{
                if(value){
                    const emailRegex=/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value)
                    if(!emailRegex) return new Error("邮箱格式错误")
                }
                return true
            },
            trigger:['input']
        },
        telephone:{
            required:false,
            validator:(rule,value)=>{
                if(value){
                    if(value.length!=11)return new Error("号码长度错误")
                    const hasLetter=/[a-zA-Z]/.test(value)
                    if(hasLetter) return new Error("号码格式错误")
                }
                return true
            },
            trigger:['input']
        }
    })
    const setSRole=()=>{
        statusChoose.value=false
        role.value="学生"
     }
    const setTRole=()=>{
        statusChoose.value=false
        role.value="导师"
     }

    const SignUp=async()=>{
        if(model.confirmPassword!=model.password){
            alert("两次密码输入不一致")
            return
        }
        else{
        const res=await axios.post("/auth/signup",{
            account:model.account,
            password:model.password,
            role:role.value,
            telephone:model.telephone,
            email:model.email
        })
        console.log(res.data)
        if(res.data.code==200){
            router.push('/login');
        }else{
            alert(res.data.msg)
        }
    }
    }

    const jumpToLogin=()=>{
        router.push('/login');
    }
    </script>
    <style>
    .status{
        display: flex;
        justify-content: center;
        align-items: center;
        margin-top:200px;   
    }
    .signup_card{
    width:360px;
    margin:50px auto;
    padding:30px;
    border-radius:12px;
    box-shadow:0 4px 20px rgba(0,0,0,0.15);
    background-color:#fff;
    }
    </style>