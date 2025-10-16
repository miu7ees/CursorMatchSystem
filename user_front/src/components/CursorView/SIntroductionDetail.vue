<template>
    <div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else>
        <n-input placeholder="请输入查询的个人特点" v-model:value="searchText" style="width:900px;margin-left:40px;"></n-input>
        <button class="searchButton" @click="gainInformation">查询</button>
          <n-card v-for="item in items" :key="item.student_id" class="reccard" hoverable>
          <div class="recheader">       
              <span>{{item.introduction}}</span>
              <span class="cursorName">姓名：{{item.student_name}}</span>
          </div>
          
          <div class="recbody">
          <div style="margin-bottom:10px">

          </div>
              介绍：{{item.directions}}
          </div>
  
          <div class="recfooter">
          <div class="info">
              <span>学位：{{item.role}}</span>
              <span>地点：{{item.location}}</span>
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

  //异步处理数据
  let gainInformation=async()=>{
      try{
          let res=await axios.get("/search/student",{
            params:{
                ipage:pageInfo.page,
                pagesize:pageInfo.pagesize,
                directions:"",
                introduction:searchText.value
            },
            timeout:30000
          })
      console.log(res.data)
      const temp_rows=res.data.data.rows.map(row=>({
          ...row,
          student_name:row.name,
          directions:row.directions,
          introduction:row.introduction,
          location:row.location,
          student_id:row.id,
          role:row.srole,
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

  const communicate=(item)=>{
      router.push({
        path:"/Tcontact",
        query:{
            receiverId:item.user_id,
            studentId:item.student_id

        }
      })
  }
  
  onMounted(()=>{
  gainInformation()
  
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