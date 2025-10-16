import {createRouter,createWebHashHistory} from "vue-router"

let routes=[
    {path:"/",component:()=>import("../components/StudentView/SContent.vue")},
    {path:"/login",component:()=>import("../components/UserLogin.vue")},
    {path:"/Scontent",component:()=>import("../components/StudentView/SContent.vue")},
    {path:"/signup",component:()=>import("../components/UserSignup.vue")},
    {path:"/Tcontent",component:()=>import("../components/CursorView/TContent.vue")},
    {path:"/SdirectionDetail",component:()=>import("../components/CursorView/SDirectionDetail.vue")},
    {path:"/SdirectionMenu",component:()=>import("../components/CursorView/SDirectionMenu.vue")},
    {path:"/SintroductionDetail",component:()=>import("../components/CursorView/SIntroductionDetail.vue")},
    {path:"/SintroductionMenu",component:()=>import("../components/CursorView/SIntroductionMenu.vue")},
    {path:"/Srecommendation",component:()=>import("../components/CursorView/SRecommendation.vue")},
    {path:"/Sresume",component:()=>import("../components/StudentView/SResume.vue")},
    {path:"/Tresume",component:()=>import("../components/CursorView/TResume.vue")},
    {path:"/TdepartmentDetail",component:()=>import("../components/StudentView/TDepartmentDetail.vue")},
    {path:"/TdepartmentMenu",component:()=>import("../components/StudentView/TDepartmentMenu.vue")},
    {path:"/TFieldsDetail",component:()=>import("../components/StudentView/TFieldsDetail.vue")},
    {path:"/TfieldsMenu",component:()=>import("../components/StudentView/TFieldsMenu.vue")},
    {path:"/Trecommendation",component:()=>import("../components/StudentView/TRecommendation.vue")},
    {path:"/Scontact",component:()=>import("../components/ContactPage.vue")},
    {path:"/Tcontact",component:()=>import("../components/TContactPage.vue")},
]

const router=createRouter({
    history:createWebHashHistory(),
    routes
})

export{router,routes}