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
    const student_id=Number(route.query.studentId||0)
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
    
    const GetStudentProfile=async()=>{
        let res=await axios.get(`/teacher/findStudentById/${student_id}`)
        console.log(res.data)
        if(res!=null){
            Smodel.StudentName=res.data.name;
            Smodel.introduction=res.data.introduction;
            Smodel.directions=res.data.directions;
            Smodel.SLocation=res.data.location;
            Smodel.Srole=res.data.srole;
        }
        console.log(Smodel)
    }
    
    const GetMyProfile=async()=>{
        let res=await axios.get("teacher/resume/show",{
            params:{
                id:senderId
            }
        })
        if(res.data.code==200){
            Tmodel.TeacherName=res.data.data.teacherName;
            Tmodel.ResearchFields=res.data.data.researchFields;
            Tmodel.OrientedPeople=res.data.data.orientedPeople;
            Tmodel.Requirement=res.data.data.requirement;
            Tmodel.DepartmentName=res.data.data.departmentName;
            Tmodel.TLocation=res.data.data.location;
            Tmodel.Trole=res.data.data.role;
        }
    }
    
    const scrollToBottom=async()=>{
        await nextTick();
        if(messageList.value){
            messageList.value.scrollTop=messageList.value.scrollHeight;
        }
    }
    
    watch(
        ()=>messages.value.length,
        ()=>{
            scrollToBottom();
        }
    )
    
    const GetConversationId=async()=>{
        try{
        let res=await axios.get(`/api/messages/GetConversationId?senderId=${receiverId}&receiverId=${senderId}`)
        console.log(res.data)
        conversationId.value=res.data;
        if(conversationId.value){
            await  showConversation();
        }
        }catch(e){
            console.error(e);
        }
    }
    
    
    const showConversation=async()=>{
        let res=await axios.get(`/api/messages/conversation/${conversationId.value}`)
        console.log(res.data)
        messages.value=Array.isArray(res.data)?res.data:[];
    
        await scrollToBottom();
    
    }
    
    onMounted(async()=>{
        await GetConversationId();
        GetStudentProfile();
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
                messages.value.push(body);
            }
        })
    
    }
        stompClient.activate();
    });
    
    
    const showTemplate=()=>{
        //随机从10个中挑选一个展示
        let s=Math.floor(Math.random()*10)+1
        switch (s){
            case 1:
                inputContent.value=`同学好，我想和你聊聊关于${Tmodel.ResearchFields}的问题。`;
                break;
            case 2:
                inputContent.value=`同学好，我目前在研究${Tmodel.ResearchFields}方向，我是${Tmodel.TLocation}的${Tmodel.Trole}，目前正在研究${Tmodel.researchFields}相关的知识，请问学生有无学习的计划。`;
                break;
            case 3:
                inputContent.value=`你好，我想聊聊有关${Tmodel.ResearchFields}方向的问题。`;
                break;
            case 4:
                inputContent.value=`你好，我是${Tmodel.TLocation}的${Tmodel.Trole}，目前正在研究${Tmodel.ResearchFields}相关的知识，想问老师手上有无相关的项目或课程。`;
                break;
            case 5:
                inputContent.value=`同学好，我的自我介绍如下：${Tmodel.ResearchFields}，目前正在寻找研究生合适的学生，对同学的研究方向${Smodel.directions}很感兴趣，想要和学生联系一下。`;
                break;
            case 6:
                inputContent.value=`你好，我的研究方向如下：${Tmodel.ResearchFields}，希望能够和同学就${Tmodel.ResearchFields}领域有所交流。`;
                break;
            case 7:
                inputContent.value=`你好，我想聊聊关于${Tmodel.ResearchFields}的专业问题。`;
                break;
            case 8:
                inputContent.value=`你好，我想聊聊关于${Tmodel.DepartmentName}领域的问题。`;
                break;
            case 9:
                inputContent.value=`你好，我想聊聊关于${Tmodel.ResearchFields}方向的问题。`;
                break;
            case 10:
                inputContent.value=`你好，我想聊聊关于${Tmodel.DepartmentName}专业的${Tmodel.ResearchFields}方向的相关问题。`;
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
            destination:"/app/chat.sendMessage",
            body:JSON.stringify(msg)
        });
    
        messages.value.push(msg);
    
        let res=await axios.post(`/api/messages/send`,{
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