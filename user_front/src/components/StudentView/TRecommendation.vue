<template>
    <div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else>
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
          </div>
          <n-button type="primary" @click="joinTeam(item)">加入群聊</n-button>
          <n-button type="primary" @click="comment(item)">评价</n-button>
          <n-button type="info" class="communicate" @click="communicate(item)">
           联系
          </n-button>
          </div>      
      </n-card>
      </div>

      <!-- 弹出评价框 -->
       <n-modal v-model:show="showCommentModal" preset="dialog" title="导师评价" style="width:700px">
            <template #default>
                <div class="comment-container">
                    <p>查看导师：<b>{{ currentTeacher?.cursor_name }}</b></p>

                    <!-- 历史评价列表 -->
                     <div v-if="loadingComments">加载评论中...</div>
                     <div v-else>
                        <div v-if="comments.length>0" class="comment-list">
                            <div v-for="(c,idx) in comments" :key="idx" class="comment-item">
                            <div class="comment-header">
                                <span class="comment-user">{{c.username}}</span>
                                <span class="comment-time">{{c.createTime}}</span>
                            </div>
                            <div class="comment-content">{{c.content}}</div>
                        </div>
                        </div>
                        <div v-else class="no-comment">
                        <p>暂无评价</p>
                        </div>
                     </div>

                     <div class="new-comment">
                        <n-input type="textarea" v-model:value="commentText" placeholder="请输入评价内容..." rows="4"></n-input>
                     </div>
                </div>
            </template>

            <template #action>
                <n-button @click="closeCommentModal">取消</n-button>
                <n-button type="primary" @click="submitComment">提交</n-button>
            </template>
      </n-modal>
    </div>
  </template>
  
  <script setup>
  import {ref,reactive, onMounted,inject, watch} from "vue"
 import {useRouter} from "vue-router"
 import SockJS from 'sockjs-client'
 import {Client} from "@stomp/stompjs"
 let stompClient=null
 let stompConnected=false;
 const router=useRouter()
  const axios=inject("axios")
  const items=ref([])
  const loading =ref(true)

  const myid=localStorage.getItem("id")
  const pageInfo=reactive({
      page:1,
      pagesize:10,
      count:null,
      pagecount:null
  })

//   弹窗控制
const showCommentModal=ref(false)
const currentTeacher=ref(null)
const comments=ref([])
const loadingComments=ref(false)
const commentText=ref("")

async function comment(item){
    currentTeacher.value=item
    commentText.value=""
    showCommentModal.value=true;

    loadingComments.value=true;
    
    try{
        const res=await axios.get(`/student/comments/${item.cursor_id}`,{
            timeout:30000
        })
        comments.value=res.data.data||[]
    }catch(err){
        console.log(err)
        comments.value=[]
    }finally{
        loadingComments.value=false;
    }
}

watch(showCommentModal,(val)=>{
    if(val && currentTeacher.value){
        connectWebSocket(currentTeacher.value.cursor_id);
    }else if(!val &&stompClient){
        stompClient.deactivate();
        stompClient=null
    }
})

const connectWebSocket=(teacherId)=>{
    return new Promise((resolve,reject)=>{
        if(stompClient&&stompClient.connected) return resolve(true);
    const token=localStorage.getItem("token")
    const socket=new SockJS("http://localhost:8080/ws")
    stompClient=new Client({
        webSocketFactory:()=>socket,
        connectHeaders:{
            Authorization:token
        },
        reconnectDelay:5000,
        debug:str=>console.log(str),
    })
    stompClient.onConnect=()=>{
            console.log("连接成功")
            stompConnected=true;
            stompClient.subscribe(`/topic/comments/${teacherId}`,(message)=>{
                const comment=JSON.parse(message.body)
                comments.value.unshift(comment)
            })
            resolve(true)
        },
        stompClient.onStompError=(frame)=>{
            console.error(frame.headers["message"]);
            reject(frame)
        },
        stompClient.onWebSocketClose=()=>{
            console.log("连接关闭")
            stompConnected=false;
        }
    stompClient.activate();
    })
}


function closeCommentModal(){
    showCommentModal.value=false;
}

async function submitComment(){
    if(!stompClient||!stompConnected){
        console.log("未连接")
        await connectWebSocket(currentTeacher.value.cursor_id);
        return;
    }
    if(!commentText.value.trim())return;
    const comment={
        teacherId:currentTeacher.value.cursor_id,
        userId:myid,
        content:commentText.value.trim(),
        username:currentTeacher.value.cursor_name,
    }
    stompClient.publish({
        destination:`/app/comment.send`,
        body:JSON.stringify(comment)
    })
    commentText.value="";
}




  
  //异步处理数据
  let gainInformation=async()=>{
      try{
          let res=await axios.post("/teacher/recommend",{
              page:1,
              pageSize:10
          },
          {timeout:30000}
      )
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
/* 单条评论样式优化 */
.comment-item {
  border-bottom: 1px solid #e5e5e5;
  padding: 10px 0;
  word-wrap: break-word;
}

.comment-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  color: #666;
  font-size: 14px;
  margin-bottom: 4px;
}

.comment-content {
  color: #333;
  font-size: 15px;
  line-height: 1.4;
}

/* 新增评论区域 */
.new-comment {
  margin-top: 10px;
}
  .comment-time{
    margin-left:20px;
    margin-right:20px;
  }
  .comment-list{
    /* 评论列表高度固定，内部滚动 */
    max-height:300px;
    overflow-y:auto;
    margin-bottom:10px;
  }
  .comment-container{
    display:flex;
    flex-direction:column;
    max-height:500px;
  }
  </style>