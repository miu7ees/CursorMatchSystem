<template>
    <div class="content">
      <label v-for="v in departmentList" :key="v.id" class="DepartmentAll">
        <button type="info" @click="jumpToDepartmentDetail(v.name)">{{v.name}}</button>
      </label>
    </div>
  </template>
  
  <script setup>
  import {ref,onMounted,inject} from "vue"
  const axios=inject("axios")
  const departmentList=ref([])
  const emit=defineEmits(["change-component"]);
  //获取数据库里的院系数据
  const initDepartment=async()=>{
    const res=await axios.get("/student/department/show")
    console.log(res.data)
    departmentList.value=res.data.data;
  }

  onMounted(()=>{
    initDepartment();
  })

  const jumpToDepartmentDetail=(departmentName)=>{
    const item="TDepartmentDetail:"+departmentName;
    sessionStorage.setItem("department_or_fields_detail",item)
    emit("change-component",item);//发送给父组件
    
  }

  </script>
  
  <style scoped>
  .DepartmentAll{
      justify-content:center;
  }
  Button{
      margin-left:40px;
      margin-top:15px;
      margin-bottom:15px;
      width:130px;
      height:50px;
      box-shadow:8px 5px 5px #888888;
      border-radius: 10px;
      background-color: rgb(102, 158, 255);
      color:white;
  
  }
  </style>