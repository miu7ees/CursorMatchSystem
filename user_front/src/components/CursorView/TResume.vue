<template>
    <div>
      <div v-if="HasResume">
        <div class="ResumeCard">
        <div class="ResumeHeader">
          <h2>信息展示</h2>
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
          <strong>研究领域：</strong>{{ model.researchFieldsValue }}
        </div>
        <div class="ResumeItem">
          <strong>需求：</strong>{{ model.requirementValue }}
        </div>
        <div class="ResumeItem">
          <!-- 对应着院系：数据库中的id,传给后端的也是选择对应的id -->
          <strong>院系选择：</strong>{{ model.departmentNameValue }}
        </div>
        <div class="ResumeItem">
          <strong>身份：</strong>{{ model.selectRoleValue }}
        </div>
        <div class="ResumeItem">
          <strong>面向群体：</strong>{{ model.orientedPeopleValue }}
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
      <n-form-item label="研究领域" path="researchFieldsValue" style="width: 865px;">
        <n-input
          v-model:value="model.researchFieldsValue"
          placeholder="不超过300字..."
          type="textarea"
          :autosize="{
            minRows: 3,
            maxRows: 5,
          }"
        />
      </n-form-item>
      <n-form-item label="需求" path="requirementValue" style="width: 865px;">
        <n-input
          v-model:value="model.requirementValue"
          placeholder="不超过300字..."
          type="textarea"
          :autosize="{
            minRows: 3,
            maxRows: 5,
          }"
        />
      </n-form-item>
      <div style="display: flex;">
          <n-form-item label="院系选择" path="selectDepartmentValue" style="margin-right: 50px;">
        <n-select
          v-model:value="model.selectDepartmentValue"
          placeholder="院系选择"
          :options="departmentOptions"
          style="width: 300px;"
        />
      </n-form-item>
      <n-form-item label="身份" path="selectRoleValue" style="margin-right: 50px;">
        <n-select
          v-model:value="model.selectRoleValue"
          placeholder="身份"
          :options="roleOptions"
          style="width: 300px;"
        />
      </n-form-item>
      <n-form-item label="面向群体" path="orientedPeopleValue">
        <n-select model:value="model.orientedPeopleValue" 
        multiple
        :options="peopleOptions"
        placeholder="面向群体"
        style="width: 300px;"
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
      <n-form-item label="研究领域" path="researchFieldsValue" style="width: 865px;">
        <n-input
          v-model:value="model.researchFieldsValue"
          placeholder="不超过300字..."
          type="textarea"
          :autosize="{
            minRows: 3,
            maxRows: 5,
          }"
        />
      </n-form-item>
      <n-form-item label="需求" path="requirementValue" style="width: 865px;">
        <n-input
          v-model:value="model.requirementValue"
          placeholder="不超过300字..."
          type="textarea"
          :autosize="{
            minRows: 3,
            maxRows: 5,
          }"
        />
      </n-form-item>
      <div style="display: flex;">
          <n-form-item label="院系选择" path="selectDepartmentValue" style="margin-right: 50px;">
        <n-select
          v-model:value="model.selectDepartmentValue"
          placeholder="院系选择"
          :options="departmentOptions"
          style="width: 300px;"
        />
      </n-form-item>
      <n-form-item label="身份" path="selectRoleValue" style="margin-right: 50px;">
        <n-select
          v-model:value="model.selectRoleValue"
          placeholder="身份"
          :options="roleOptions"
          style="width: 300px;"
        />
      </n-form-item>
      <n-form-item label="面向群体" path="orientedPeopleValue">
        <n-select model:value="model.orientedPeopleValue" 
        multiple
        :options="peopleOptions"
        placeholder="面向群体"
        style="width: 300px;"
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
          selectRoleValue:"",
          selectDepartmentValue:"",
          departmentNameValue:"",
          requirementValue:"",
          researchFieldsValue:"",
          orientedPeopleValue:[]
      })
      // 定义select的选项
  const roleOptions = [
    { label: '讲师', value: '讲师' },
    { label: '副教授', value: '副教授' },
    { label: '教授', value: '教授' }
  ];

  const departmentOptions=[
    { label:'计算机科学与技术',value:1},
    {label:'语言文学',value:2},
    {label:'哲学',value:3},
    {label:'经济学',value:4},
    {label:'法学',value:5},
    {label:'历史学',value:6},
    {label:'数学',value:7},
    {label:'物理学',value:8},
    {label:'化学',value:9},
    {label:'生物学',value:10},
    {label:'心理学',value:11},
    {label:'电子科学与技术学',value:12},
    {label:'环境工程学',value:13},
    {label:'药学',value:14},
    {label:'软件工程学',value:15},
    {label:'农学',value:16},
    {label:'医学',value:17},
    {label:'军事学',value:18},
    {label:'管理学',value:19},
    {label:'艺术学',value:20},
    {label:'交叉学科',value:21},
    {label:'新闻学',value:22},
    {label:'统计学',value:23}
  ];

  const peopleOptions=[
    {label:"本科生",value:"本科生"},
    {label:"研究生",value:"研究生"},
    {label:"博士生",value:"博士生"},
    {label:"博士后",value:"博士后"}
  ]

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
          researchFieldsValue:{
            required: true,
            trigger: ['blur', 'input'],
            message: '请输入 研究领域'
          },
          requirementValue:{
            required: true,
            trigger: ['blur', 'input'],
            message: '请输入 招生需求'
          },
          selectRoleValue:{
            required: true,
            trigger: ['blur', 'change'],
            message: '请选择 身份'
          },
          selectDepartmentValue:{
            required: true,
            trigger: ['blur'],
            message: '请选择 院系'
          },
          orientedPeopleValue:{
            type: 'array',
            required: true,
            trigger: ['blur', 'change'],
            message: '请选择 面向群体'
          },
      }
  
  
  const submitStudentInfo=async()=>{
    const id=localStorage.getItem("id")
    let url="/teacher/resume/update"
    let res=await axios.post(url,{
      "id":Number(id),"requirement":model.requirementValue,
      "departmentId":model.selectDepartmentValue,"role":model.selectRoleValue,
      "location":model.inputLocationValue,"teacherName":model.inputNameValue,
      "researchFields":model.researchFieldsValue,"orientedPeople":model.orientedPeopleValue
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
  axios.get("/teacher/resume/show", {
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
      model.inputNameValue=response.data.data.teacherName;
      model.inputLocationValue=response.data.data.location;
      model.selectRoleValue=response.data.data.role;
      model.requirementValue=response.data.data.requirement
      model.orientedPeopleValue=response.data.data.orientedPeople
      model.departmentNameValue=response.data.data.departmentName
      model.researchFieldsValue=response.data.data.researchFields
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