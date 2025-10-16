<template>
<div>
    <div v-for="(item,i) in items" :key="i" class="card" @click="communicate(item.user1Id,item.user2Id)">
        <!-- 根据是否已读决定右上角是否显示未读 -->
        <div class="cardContainer">
        <div v-show="item.isUnRead" class="flag"></div>
            <div>
        <div class="header"><b>{{item.name}}</b>:   {{item.description}}</div>
        <div class="content">{{ item.lastMessage }}</div>
        <div class="footer">{{ item.conversationTime }}</div>
            </div>
        </div>
        <!-- 显示全部的信息展示界面 -->
    </div>
</div>
</template>
<script setup>
import {reactive ,onMounted,inject,ref} from "vue"
import {useRouter} from "vue-router"
const router=useRouter()
const axios=inject("axios")
const items=ref([])

const pageInfo=reactive({
    page:1,
    pagesize:10
})

const communicate=async(r,f)=>{
    const MyId=Number(localStorage.getItem("id"));
    console.log("11111111111发送receiverId:"+MyId)
    let OtherId=0;
    if(r===MyId){
    OtherId=f;
    }else{
     OtherId=r;
    }
    console.log("111111111发送teacher_id:"+OtherId)

    const status=localStorage.getItem("role");
    console.log(status)
    if(status==="STUDENT"){
    let ress=await axios.get("/student/comments/TeacherProfile",{
        params:{
            UserId:OtherId
        }
    })
    console.log(ress.data.data)
    router.push({
        path:"/Scontact",
        query:{
            receiverId:OtherId,
            teacher_id:ress.data.data.id
        }
    })
}
    else{
        let ress=await axios.get("/teacher/comments/StudentProfile",{
            params:{
                UserId:OtherId
            }
        })
        console.log(ress.data.data)
        router.push({
        path:"/Tcontact",
        query:{
            receiverId:OtherId,
            studentId:ress.data.data.id
        }
    })
}
}

onMounted(async()=>{
    let res=await axios.get("/api/messages/getAllReadRecords",{
        params:{
            "userId":localStorage.getItem("id"),
            "page":pageInfo.page,
            "pagesize":pageInfo.pagesize
        },
        timeout:30000
    })
    console.log(res.data)
    if(res.data.code==200){
        let temp_rows=res.data.data.rows.map(row=>({
            ...row,
            user1Id:row.user1Id,
            user2Id:row.user2Id,
            conversationId:row.conversationId,
            name:row.name,
            conversationTime:row.conversationTime,
            description:row.description,
            lastMessage:row.lastMessage,
            isUnRead:row.isUnRead
        }))
        items.value=JSON.parse(JSON.stringify(temp_rows))
    }
})
</script>
<style scoped>
.card{
    position:relative;/*方便绝对定位*/
    margin:10px 20px;
    padding:12px 16px;
    border-bottom:1px solid #eee;
    cursor:pointer;
    transition:background-color 0.3s;    
}
.card :hover{
    background-color: rgb(211, 211, 211);
}
.header{
    font-size:18px;
    margin-bottom:4px;
}
.content{
    color:#969696;
    line-height:1.2;
    font-size:13px;
    margin-bottom:4px;
}
.flag{
   position:absolute;
   right:12px;
   top:12px;
   width:20px;
   height:20px;
    background-image:url("@/assets/未读.png");
    /* 保证比例缩放 */
    background-size:contain;
    background-repeat:no-repeat;
    background-position:center;

}
.cardContainer{
    display:flex;
    align-items:flex-start;
    position:relative;
}

</style>