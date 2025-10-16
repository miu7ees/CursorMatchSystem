<template>
    <div class="banner">
            导师面对面系统
        </div>
        <n-layout has-sider>
        <n-layout-sider
          bordered
          collapse-mode="width"
          :collapsed-width="64"
          :width="240"
          :collapsed="collapsed"
          show-trigger
          @collapse="collapsed = true"
          @expand="collapsed = false"
        >
          <n-menu
            :collapsed="collapsed"
            :collapsed-width="64"
            :collapsed-icon-size="22"
            :options="menuOptions"
            key-field="whateverKey"
            label-field="whateverLabel"
            children-field="whateverChildren"
            @update:value="jumpTodetail"
          />
        </n-layout-sider>
        <n-layout style="width: 1000px;margin-top: 30px;">
            <!-- 内部展示切换 -->
            <component :is="currentComponent" @change-component="jumpTodetail"/>
        </n-layout>
        <n-layout />
      </n-layout>
    </template>
    <script setup>
    import{h,ref,nextTick} from "vue"
    import{useRouter}from "vue-router"
    import SResume from "./SResume.vue"
    import TDepartmentDetail from "./TDepartmentDetail.vue"
    import TFieldsDetail from "./TFieldsDetail.vue"
    import TRecommendation from "./TRecommendation.vue"
    import TDepartmentMenu from "./TDepartmentMenu.vue"
    import TFieldsMenu from "./TFieldsMenu.vue"
    import SMessages from "./SMessages.vue"
    
    const router=useRouter()
    const collapsed=ref(true)
    function RenderIcon(path){
        // h函数生成虚拟Dom节点   h(tag, props, children)
        return ()=>h('img',{src:path,style:{width:'25px',height:'25px'}})
    }
    const menuOptions = [
      {
        whateverLabel: "推荐导师",
        whateverKey: "TRecommendation",
        icon:RenderIcon("/assets/推荐.png")
    
      },
      {
        whateverLabel: "院系分类查找",
        whateverKey: "DepartmentMenu1111",
        icon:RenderIcon("/assets/院系.png"),
        disabled: false,
        whateverChildren: [
        {
            whateverLabel: "院系分类",
            whateverKey: "TDepartmentMenu",
            icon:RenderIcon("/assets/分类.png")
        },
          {
            whateverLabel: "软件学院",
            whateverKey: "TDepartmentDetail:software",
            icon:RenderIcon("/assets/笔记本.png")
          },
          {
            whateverLabel: "教育学部",
            whateverKey: "TDepartmentDetail:education",
            icon:RenderIcon("/assets/教育学.png")
    
          },
          {
            whateverLabel: "心理学院",
            whateverKey: "TDepartmentDetail:phychology",
            icon:RenderIcon("/assets/心理学.png")
    
          },
          {
            whateverLabel: "生物医学院",
            whateverKey: "TDepartmentDetail:biomedicine",
            icon:RenderIcon("/assets/医学检验科.png")
    
          }
        ]
      },
      {
        whateverLabel: "方向分类查找",
        whateverKey: "FieldsMenu1111",
        icon:RenderIcon("/assets/方向.png"),
        disabled: false,
        whateverChildren:[
            {
            whateverLabel: "方向分类",
        whateverKey: "TFieldsMenu",
        icon:RenderIcon("/assets/分类.png")
    
            },
            {
                whateverLabel:"算法方向",
                whateverKey:"TFieldsDetail:algorithm"
            },
            {
                whateverLabel:"密码方向",
                whateverKey:"TFieldsDetail:crypto"
            },
            {
                whateverLabel:"疾病研究方向",
                whateverKey:"TFieldsDetail:disease"
            },
            {
                whateverLabel:"抑郁心理学研究方向",
                whateverKey:"TFieldsDetail:depression"
            },
            {
                whateverLabel:"AI伴学方向",
                whateverKey:"TFieldsDetail:tutor"
            }
        ]
      },
      {
        whateverLabel: "个人简历",
        whateverKey: "SResume",
        icon:RenderIcon("/assets/数译_简历.png")
      },
      {
        wahteverLabel:"查询讯息",
        whateverKey:"SMessages",
        icon:RenderIcon("/assets/数译_简历.png")
      }
    ];
    
    const currentComponent=ref(TRecommendation)
    
    const jumpTodetail=async(item)=>{
    const [key,value]=item.split(":")
    //key是字符串类型，vue无法对应组件，创建一个对象，将key字符串与对应的组件实例关联起来
    sessionStorage.setItem("department_or_fields_detail",item)
    const componentMap={
        TRecommendation,
        TDepartmentDetail,
        TFieldsDetail,
        SResume,
        TDepartmentMenu,
        TFieldsMenu,
        SMessages
    }
    const component=componentMap[key];
    router.replace({path:"/Scontent",query:{page:key,name:value||""}})
    if(component){
        currentComponent.value=null;
        await nextTick()
        currentComponent.value=component;
    }
    }
    </script>
    <style scoped>
    .banner{
        height: 70px;
        background-color: rgb(69, 146, 255);
        font-size: 30px;
        line-height:70px;
        font-style: oblique;
        font-weight: 300;
        padding-left:30px
    }
    </style>