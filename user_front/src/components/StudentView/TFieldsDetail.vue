<template>
    <div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else>
        <n-input placeholder="请输入查询的研究领域" v-model="searchText" style="width:900px;margin-left:40px;"></n-input>
        <button class="searchButton" @click="gainInformation">查询</button>
          <n-card v-for="item in items" :key="item.cursor_id" class="reccard" hoverable>
          <div class="recheader">       
              <span>{{item.research_fields}}</span>
              <span class="cursorName">导师：{{item.cursor_name}}</span>
          </div>
          
          <div class="recbody">
          <div style="margin-bottom:10px">
          {{item.department}}学院
          </div>
              要求：{{item.requirements}}
          </div>
  
          <div class="recfooter">
          <div class="info">
              <span>招生对象：{{item.oriented_people.join('/')}}</span>
              <span>地点：{{item.location}}</span>
              <span>职称：{{ item.trole }}</span>
          </div>
          <n-button type="info" class="communicate" @click="communicate(item)">
           联系
          </n-button>
          </div>
         
      </n-card>
      </div>
    </div>
  </template>
  
  <script setup>
  import {ref,reactive, onMounted,inject} from "vue"
  import {useRouter} from "vue-router"
  const router=useRouter()
  const axios=inject("axios")
  const items=ref([])
  const loading =ref(true)
  let searchText=ref("")
  const pageInfo=reactive({
      page:1,
      pagesize:10,
      count:null,
      pagecount:null
  })

  let requirement=ref(false);
  //异步处理数据
  let gainInformation=async()=>{
    if(requirement.value&&!searchText.value){
        alert("请输入查询的研究领域")
        return;
    }
      try{
          let res=await axios.get("/search/teacher",{
            params:{
                ipage:pageInfo.page,
                pagesize:pageInfo.pagesize,
                researchFields:searchText.value,
                requirement:""
            },
            timeout:30000
          })
      console.log(res.data)
      const temp_rows=res.data.data.rows.map(row=>({
          ...row,
          cursor_name:row.name,
          oriented_people:row.orientedPeople,
          requirements:row.requirement,
          research_fields:row.researchFields,
          department:row.departmentName,
          location:row.location,
          cursor_id:row.id,
          trole:row.trole,
          user_id:row.userId
      }))
      items.value=JSON.parse(JSON.stringify(temp_rows))
      pageInfo.count=res.data.data.count
      pageInfo.pagecount=Math.ceil(pageInfo.count/pageInfo.pagesize)
      }catch(error){console.error("数据加载失败",error)
      }finally{
          loading.value=false;
      }


  }
  function communicate(item){
    router.push({
        path:"/Scontact",
        query:{
            receiverId:item.user_id,
            teacher_id:item.cursor_id
        }
    })
  }
  
  onMounted(()=>{
  gainInformation()
  
  requirement.value=true;
  })
  </script>
  
  <style scoped>
  .reccard{
      width: 1050px;
      border-radius: 20px !important;
      margin-bottom: 10px;
      margin-left: 30px;
      margin-top:30px;
  }
  .searchButton{
    width:130px;
    height:30px;
    border-radius:8px;
    background-color: #6fabff;
  }
  .searchButton:hover{
    background-color: #ce8aff;
  }
  .recheader{
  display:flex;
  justify-content:space-between;
  align-items: center;
  font-size:25px;
  font-weight: 800;
  }
  .recheader .cursorName{
      font-size: 20px;
      margin-right: 10px;
  }
  .recfooter{
      display:flex;
      justify-content:space-between;
      align-items: center;
  }
  .recfooter .info{
      display:flex;
      gap:40px;
  }
  </style>