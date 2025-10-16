<template>
<div class="chat-container">
    <button class="back-button" @click="goBack">返回</button>
    <div class="message-list" ref="messageList">
        <div v-for="msg in messages" :key="msg.id" class="message-row" :class="{'my-row':msg.senderId==senderId,'other-row':msg.senderId!=senderId}">
        <div :class="msg.senderId==senderId?'myMessage':'otherMessage'">{{msg.content}}</div>
        </div>
    </div>

    <textarea v-model="inputContent" type="text" @keyup.enter="sendMessage" class="input-message">
    </textarea>
    <button @click="showTemplate" class="send-button">显示模板</button>
    <button @click="sendMessage" class="show-template">发送</button>
</div>
</template>
<script setup>
import {ref,onMounted,onBeforeUnmount,inject,reactive,watch,nextTick} from "vue"
import {Client} from "@stomp/stompjs"
import {useRoute,useRouter} from "vue-router"
const axios=inject("axios")
const router=useRouter()
const route=useRoute()
const receiverId=Number(route.query.receiverId||0)
console.log("收到的receiverId:",receiverId)
const teacher_id=Number(route.query.teacher_id||0)
console.log("收到的teacher_id:",teacher_id)
const inputContent=ref("")
const senderId=Number(localStorage.getItem("id")||0)
const messages=ref([])
let conversationId=ref();

const messageList=ref(null)
let stompClient=null;
let Tmodel=reactive({
    TeacherName:"",
    ResearchFields:"",
    OrientedPeople:"",
    Requirement:"",
    DepartmentName:"",
    TLocation:"",
    Trole:""
})

let Smodel=reactive({
    StudentName:"",
    introduction:"",
    directions:"",
    SLocation:"",
    Srole:""
})

const goBack=()=>{
    if(window.history.length>1)
    router.back()//后退router.back()
    else{
        router.push("/")
    }
}

const GetTeacherProfile=async()=>{//获得教师的信息，当悬浮在教师聊天内容框时展示
    let res=await axios.get(`/student/findTeacherById/${teacher_id}`)
    console.log(res.data)
    if(res!=null){
        Tmodel.TeacherName=res.data.name;
        Tmodel.ResearchFields=res.data.researchFields;
        Tmodel.OrientedPeople=res.data.orientedPeople;
        Tmodel.Requirement=res.data.requirement;
        Tmodel.DepartmentName=res.data.departmentName;
        Tmodel.TLocation=res.data.location;
        Tmodel.Trole=res.data.trole;
    }
    console.log(Tmodel)
}

const GetMyProfile=async()=>{//悬浮在发送框时展示自己的信息
    let res=await axios.get("student/resume/show",{
        params:{
            id:senderId
        }
    })
    if(res.data.code==200){
        Smodel.StudentName=res.data.data.name;
        Smodel.introduction=res.data.data.introduction;
        Smodel.directions=res.data.data.directions;
        Smodel.SLocation=res.data.data.location;
        Smodel.Srole=res.data.data.srole;
    }
}

const scrollToBottom=async()=>{//动态移动保证信息始终展示最新的
    await nextTick();
    if(messageList.value){
        messageList.value.scrollTop=messageList.value.scrollHeight;//移动的距离为它的高度==》就是划到最底部
    }
}

watch(//监听：信息的长度发生变化
    ()=>messages.value.length,
    ()=>{
        scrollToBottom();//执行划到最底部
    }
)

const GetConversationId=async()=>{
    try{
    let res=await axios.get(`/api/messages/GetConversationId?senderId=${senderId}&receiverId=${receiverId}`)
    console.log(res.data)
    conversationId.value=res.data;
    if(conversationId.value){
        await  showConversation();//异步执行，如果已经存在对话，就先加载之前的对话内容
    }
    }catch(e){
        console.error(e);
    }
}


const showConversation=async()=>{
    let res=await axios.get(`/api/messages/conversation/${conversationId.value}`)
    console.log(res.data)
    messages.value=Array.isArray(res.data)?res.data:[];//Array.isArray(res.data)

    await scrollToBottom();//滑到底部

}

onMounted(async()=>{
    await GetConversationId();
    GetTeacherProfile();
    GetMyProfile();

    const token=localStorage.getItem("token");
    // const socket=new SockJS("http://localhost:8080/ws-chat")
    stompClient=new Client({
        brokerURL:"ws://localhost:8080/ws-chat",
        connectHeaders:{Authorization:token},
        debug:(str)=>console.log(str),
        reconnectDelay:5000
    });
    stompClient.onConnect=()=>{
        console.log("STOMP connected");  
    stompClient.subscribe(`/user/queue/messages`,(msg)=>{
        const body=JSON.parse(msg.body);
        console.log("body::::::::",body)
        if(body.conversationId==conversationId.value){
            messages.value.push(body);//这里没执行到需要测试！！
        }
    })
    if(!stompClient || !stompClient.connected){
    console.warn("STOMP not connected yet!");
    return;
}
}
    stompClient.activate();
});


const showTemplate=()=>{
    //随机从10个中挑选一个展示
    let s=Math.floor(Math.random()*10)+1
    switch (s){
        case 1:
            inputContent.value=`你好，我想咨询一下关于${Tmodel.ResearchFields}的问题。`;
            break;
        case 2:
            inputContent.value=`你好，我对${Tmodel.ResearchFields}方向感兴趣，我是${Smodel.SLocation}的${Smodel.Srole}，目前正在学习${Smodel.directions}相关的知识，请问老师有无招募学生的计划。`;
            break;
        case 3:
            inputContent.value=`老师好，我想咨询有关${Tmodel.ResearchFields}方向的问题。`;
            break;
        case 4:
            inputContent.value=`老师好，我是${Smodel.SLocation}的${Smodel.Srole}，目前正在研究${Smodel.directions}相关的知识，想问老师手上有无相关的项目或课程。`;
            break;
        case 5:
            inputContent.value=`老师好，我的自我介绍如下：${Smodel.introduction}，目前正在寻找研究生合适的导师，对老师的研究方向${Tmodel.ResearchFields}很感兴趣，想要和老师联系一下。`;
            break;
        case 6:
            inputContent.value=`老师好，我的研究方向如下：${Smodel.directions}，希望能够和老师就${Tmodel.ResearchFields}领域有所交流。`;
            break;
        case 7:
            inputContent.value=`你好，我想咨询一下关于${Tmodel.ResearchFields}的专业问题。`;
            break;
        case 8:
            inputContent.value=`你好，我想咨询一下关于${Tmodel.DepartmentName}领域的问题。`;
            break;
        case 9:
            inputContent.value=`你好，我想咨询一下关于${Tmodel.ResearchFields}方向的问题。`;
            break;
        case 10:
            inputContent.value=`你好，我想咨询一下关于${Tmodel.DepartmentName}专业的${Tmodel.ResearchFields}方向的相关问题。`;
            break;
    }
}

onBeforeUnmount(()=>{
    if(stompClient) stompClient.deactivate();
})

const sendMessage=async()=>{
    if(!inputContent.value.trim()||!stompClient||!stompClient.connected) return;

    const msg={
        conversationId:conversationId.value,
        senderId:senderId,
        receiverId:receiverId,
        content:inputContent.value.trim()
    };

    //发送消息到@MessageMapping("/chat.sendMessage")
    stompClient.publish({
        destination:"/app/chat.sendMessage",//已执行
        body:JSON.stringify(msg)
    });

    messages.value.push(msg);

    let res=await axios.post(`/api/messages/send`,{//同步发到数据库
        conversationId:conversationId.value,
        senderId:senderId,
        receiverId:receiverId,
        content:inputContent.value.trim()
    })
    inputContent.value="";
    console.log(res.data)
}
</script>
<style scoped>
.input-message{
    width:1000px;
    height:100px;
    position:fixed;
    bottom:20px;
    background-color: #e6e6e6;
    border-top:1px solid #ddd;
    z-index:1000;
    font-size:20px;

}
.send-button{
    position:fixed;
    bottom:20px;
    right:10px;
    height:50px;
    width:200px;
}
.back-button{
    position:fixed;
    top:20px;
    left:20px;
    height:40px;
    width:100px;
    background-color: #1890ff;
    color:white;
    border:#1890ff;
    border-radius:8px;
    cursor:pointer;
}
.back-button:hover{
    background-color: #40a9ff;
}
.show-template{
    position:fixed;
    bottom:70px;
    right:10px;
    height:50px;
    width:200px;
}
.chat-container{
    background-color: #eff4ff;
    display:flex;
    flex-direction:column;
    height:75vh;
    margin:20px 20px 0 20px
}
.message-list{
    flex:1;
    overflow-y:auto;
    padding:10px;
    background-color: #fafafa;
}
.message-row{
    display:flex;
    margin-top:10px;
}

.my-row{
    justify-content:flex-end;
}
.other-row{
    justify-content:flex-start;
}

.myMessage{
    /* 上、右、下、左 */
    margin-top:20px;
    border:2px solid #ddd;
    max-width:60%;
    display:inline-block;
    padding:8px 12px;
    border-radius:10px;
    background-color: #d2ffcd;
    overflow-wrap:break-word;
    /* 自动换行 */
}
.otherMessage{
    margin-top:20px;
    border:2px solid #ddd;
    max-width:60%;
    display:inline-block;
    padding:8px 12px;
    border-radius:0%;
    background-color: #e6f7ff;
    overflow-wrap:break-word;

}
</style>