<template>
    <div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else>
          <n-card v-for="item in items" :key="item.student_id" class="reccard" hoverable>
          <div class="recheader">
              <span>{{item.directions}}</span>
              <span class="cursorName">姓名：{{item.student_name}}</span>
          </div>
          
          <div class="recbody">
          <div style="margin-bottom:10px">

          </div>
              介绍：{{item.introduction}}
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
  import { useRouter } from 'vue-router'
  const router = useRouter()
  const axios=inject("axios")
  const items=ref([])
  const loading =ref(true)
  const pageInfo=reactive({
      page:1,
      pagesize:10,
      count:null,
      pagecount:null
  })
  
  //异步处理数据
  let gainInformation=async()=>{
      try{
          let res=await axios.post("/student/recommend",{
              page:1,
              pageSize:10
          },
          {timeout:30000}
      )
      console.log(res.data)
      const temp_rows=res.data.data.rows.map(row=>({
          ...row,
          student_name:row.name,
          introduction:row.introduction,
          role:row.srole,
          directions:row.directions,
          location:row.location,
          student_id:row.id,
          user_id:row.userId
      }))
      console.log(temp_rows)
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