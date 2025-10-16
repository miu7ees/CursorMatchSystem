<template>
    <div>
      <div v-if="HasResume">
        <div class="ResumeCard">
        <div class="ResumeHeader">
          <h2>个人简历</h2>
          <n-button @click="UpdateResume=true;HasResume=false;">点击更新</n-button>
        </div>
        <div class="ResumeContent">
        <div class="ResumeItem">
          <strong>姓名：</strong>{{model.inputNameValue}}
        </div>
        <div class="ResumeItem">
          <strong>地点：</strong>{{ model.inputLocationValue }}
        </div>
        <div class="ResumeItem">
          <strong>自我介绍：</strong>{{ model.textareaValue }}
        </div>
        <div class="ResumeItem">
          <strong>身份：</strong>{{ model.selectValue }}
        </div>
        <div class="ResumeItem">
          <strong>感兴趣的方向：</strong>{{ model.multipleSelectValue }}
        </div>
      </div>
        </div>
      </div>
      <div v-else-if="!HasResume&&!UpdateResume">
        <div style="margin-top: 10px;margin-left: 30px;">
      <n-form
      ref="formRef"
      :model="model"
      :rules="rules"
      label-placement="left"
      label-width="auto"
      require-mark-placement="right-hanging"
      :size="size"
      :style="{
        maxWidth: '1100px',
      }"
    >
      <div style="display: flex;">
          <n-form-item label="姓名" path="inputNameValue" style="margin-right: 50px;">
        <n-input v-model:value="model.inputNameValue" placeholder="请输入姓名" style="width: 300px;"/>
      </n-form-item>
      <n-form-item label="地点" path="inputLocationValue" >
        <n-input v-model:value="model.inputLocationValue" placeholder="请输入地点" style="width: 300px;"/>
      </n-form-item>
      </div>
      <n-form-item label="自我介绍" path="textareaValue" style="width: 865px;">
        <n-input
          v-model:value="model.textareaValue"
          placeholder="不超过300字..."
          type="textarea"
          :autosize="{
            minRows: 3,
            maxRows: 5,
          }"
        />
      </n-form-item>
      <div style="display: flex;">
          <n-form-item label="身份" path="selectValue" style="margin-right: 50px;">
        <n-select
          v-model:value="model.selectValue"
          placeholder="身份选择"
          :options="generalOptions"
          style="width: 300px;"
        />
      </n-form-item>
      <n-form-item label="感兴趣的方向" path="multipleSelectValue">
        <n-input
          v-model:value="model.multipleSelectValue"
          placeholder="不超过300字..."
          type="textarea"
          :autosize="{
            minRows: 3,
            maxRows: 5,
          }"
        />
      </n-form-item>
      </div>
    </n-form>
    <n-button strong secondary type="info" style="float:right;margin-right: 220px;margin-top: 30px;" @click="submitStudentInfo">
        点击提交
      </n-button>
    </div>
      </div>
      <div v-if="UpdateResume">
        <div style="margin-top: 10px;margin-left: 30px;">
      <n-form
      ref="formRef"
      :model="model"
      :rules="rules"
      label-placement="left"
      label-width="auto"
      require-mark-placement="right-hanging"
      :size="size"
      :style="{
        maxWidth: '1100px',
      }"
    >
      <div style="display: flex;">
          <n-form-item label="姓名" path="inputNameValue" style="margin-right: 50px;">
        <n-input v-model:value="model.inputNameValue" placeholder="请输入姓名" style="width: 300px;"/>
      </n-form-item>
      <n-form-item label="地点" path="inputLocationValue" >
        <n-input v-model:value="model.inputLocationValue" placeholder="请输入地点" style="width: 300px;"/>
      </n-form-item>
      </div>
      <n-form-item label="自我介绍" path="textareaValue" style="width: 865px;">
        <n-input
          v-model:value="model.textareaValue"
          placeholder="不超过300字..."
          type="textarea"
          :autosize="{
            minRows: 3,
            maxRows: 5,
          }"
        />
      </n-form-item>
      <div style="display: flex;">
          <n-form-item label="身份" path="selectValue" style="margin-right: 50px;">
        <n-select
          v-model:value="model.selectValue"
          placeholder="身份选择"
          :options="generalOptions"
          style="width: 300px;"
        />
      </n-form-item>
      <n-form-item label="感兴趣的方向" path="multipleSelectValue">
        <n-input
          v-model:value="model.multipleSelectValue"
          placeholder="不超过300字..."
          type="textarea"
          :autosize="{
            minRows: 3,
            maxRows: 5,
          }"
        />
      </n-form-item>
      </div>
    </n-form>
    <n-button strong secondary type="info" style="float:right;margin-right: 220px;margin-top: 30px;" @click="submitStudentInfo">
        点击提交
      </n-button>
    </div>
      </div>
    </div>
  </template>
  
  <script setup>
  import {ref,inject, reactive,onMounted} from "vue"
  const axios=inject("axios")
  
  let HasResume=ref(false);
  let UpdateResume=ref(false);

  
      const model=reactive({
          inputNameValue:"",
          inputLocationValue:"",
          selectValue:"",
      textareaValue:"",
      multipleSelectValue:[]
      })
      // 定义select的选项
  const generalOptions = [
    { label: '本科生', value: '本科生' },
    { label: '研究生', value: '研究生' },
    { label: '博士生', value: '博士生' },
    { label: '博士后', value: '博士后' },

  ];
      const rules={
          inputNameValue:{
            required: true,
            trigger: ['blur', 'input'],
            message: '请输入 姓名'
          },
          inputLocationValue:{
            required: true,
            trigger: ['blur', 'input'],
            message: '请输入 地点'
          },
          inputEmailValue:{
              required:true,
              trigger:['blur','input'],
              message:'请输入 邮箱'
          },
          inputNumberValue:{
              required:true,
              trigger:['blur','input'],
              message:'请输入 电话号码'
          },
          textareaValue:{
            required: true,
            trigger: ['blur', 'input'],
            message: '请输入 简短的自我介绍'
          },
          selectValue:{
            required: true,
            trigger: ['blur', 'change'],
            message: '请选择 身份'
          },
          multipleSelectValue:{
            type: 'array',
            required: true,
            trigger: ['blur', 'change'],
            message: '请选择 感兴趣的方向'
          },
      }
  
  
  const submitStudentInfo=async()=>{
    const id=localStorage.getItem("id")
    let url="/student/resume/update"
    let res=await axios.post(url,{
      "id":Number(id),"introduction":model.textareaValue,
      "directions":model.multipleSelectValue,"srole":model.selectValue,
      "location":model.inputLocationValue,"name":model.inputNameValue,
    },{
        headers:{
            Authorization:`Bearer ${localStorage.getItem("token")}`
        },
        timeout:30000
    })
    console.log(res.data)
    UpdateResume.value=false;
    HasResume.value=true;
  }
  
  
  
  onMounted(()=>{
    const user_id=Number(localStorage.getItem("id"))
    console.log(user_id)
  // 正确传递查询参数
  axios.get("/student/resume/show", {
      params: {
        id: user_id
      },
        headers:{
            Authorization:`Bearer ${localStorage.getItem("token")}`
        }
    
    })
    .then(response => {
      console.log(response.data);
      if(response.data.code==200) HasResume.value=true;
      model.inputNameValue=response.data.data.name;
      model.inputLocationValue=response.data.data.location;
      model.selectValue=response.data.data.srole;
      model.textareaValue=response.data.data.introduction
      model.multipleSelectValue=response.data.data.directions
    })
    .catch(error => {
      console.error(error);
      
    });
  })
  </script>
  
  <style>
  .ResumeCard{
    width:800px;
    margin-left:100px;
    margin-top: 30px;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
  }
  .ResumeHeader{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:20px;
  }
  .ResumeHeader h2{
    font-size:24px;
    color:#333;
  }
  .ResumeItem{
    font-size:16px;
    margin-bottom:10px;
    color:#555;
  }
  .ResumeItem strong{
    color:#000;
  }
  .n-button{
    margin-top:20px;
  }
  </style>