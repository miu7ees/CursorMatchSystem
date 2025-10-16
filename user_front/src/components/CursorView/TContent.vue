<template>
    <div class="banner">
            学生面对面系统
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
            <component :is="currentComponent"/>
        </n-layout>
        <n-layout />
      </n-layout>
    </template>
    <script setup>
    import{h,ref,nextTick} from "vue"
    import{useRouter}from "vue-router"
    import TResume from "./TResume.vue"
    import SRecommendation from "./SRecommendation.vue"
    import SIntroductionMenu from "./SIntroductionMenu.vue"
    import SIntroductionDetail from "./SIntroductionDetail.vue"
    import SDirectionMenu from "./SDirectionMenu.vue"
    import SDirectionDetail from "./SDirectionDetail.vue"
    
    const router=useRouter()
    const collapsed=ref(true)
    function RenderIcon(path){
        // h函数生成虚拟Dom节点   h(tag, props, children)
        return ()=>h('img',{src:path,style:{width:'25px',height:'25px'}})
    }
    const menuOptions = [
      {
        whateverLabel: "推荐学生",
        whateverKey: "SRecommendation",
        icon:RenderIcon("/assets/推荐.png")
    
      },
      {
        whateverLabel: "方向分类查找",
        whateverKey: "DirectionMenu1111",
        icon:RenderIcon("/assets/院系.png"),
        disabled: false,
        whateverChildren: [
        {
            whateverLabel: "方向分类",
            whateverKey: "SDirectionMenu",
            icon:RenderIcon("/assets/分类.png")
        },
          {
            whateverLabel: "软件学院",
            whateverKey: "SDirectionDetail:software",
            icon:RenderIcon("/assets/笔记本.png")
          },
          {
            whateverLabel: "教育学部",
            whateverKey: "SDirectionDetail:education",
            icon:RenderIcon("/assets/教育学.png")
    
          },
          {
            whateverLabel: "心理学院",
            whateverKey: "SDirectionDetail:phychology",
            icon:RenderIcon("/assets/心理学.png")
    
          },
          {
            whateverLabel: "生物医学院",
            whateverKey: "SDirectionDetail:biomedicine",
            icon:RenderIcon("/assets/医学检验科.png")
    
          }
        ]
      },
      {
        whateverLabel: "学生介绍分类查找",
        whateverKey: "FieldsMenu1111",
        icon:RenderIcon("/assets/方向.png"),
        disabled: false,
        whateverChildren:[
            {
            whateverLabel: "学生介绍分类",
        whateverKey: "SIntroductionMenu",
        icon:RenderIcon("/assets/分类.png")
    
            },
            {
                whateverLabel:"算法",
                whateverKey:"SIntroductionDetail:algorithm"
            },
            {
                whateverLabel:"密码",
                whateverKey:"SIntroductionDetail:crypto"
            },
            {
                whateverLabel:"疾病研究",
                whateverKey:"SIntroductionDetail:disease"
            },
            {
                whateverLabel:"心理学研究",
                whateverKey:"SIntroductionDetail:depression"
            },
            {
                whateverLabel:"AI",
                whateverKey:"SIntroductionDetail:tutor"
            }
        ]
      },
      {
        whateverLabel: "个人简历",
        whateverKey: "TResume",
        icon:RenderIcon("/assets/数译_简历.png")
      }
    ];
    
    const currentComponent=ref(SRecommendation)
    
    const jumpTodetail=async(item)=>{
    const [key,value]=item.split(":")
    //key是字符串类型，vue无法对应组件，创建一个对象，将key字符串与对应的组件实例关联起来
    sessionStorage.setItem("directions_or_introduction_detail",item)
    const componentMap={
        SRecommendation,
        SDirectionDetail,
        SIntroductionDetail,
        TResume,
        SIntroductionMenu,
        SDirectionMenu
    }
    const component=componentMap[key];
    router.replace({path:"/Tcontent",query:{page:key,name:value||""}})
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
        background-color: rgb(231, 151, 255);
        font-size: 30px;
        line-height:70px;
        font-style: oblique;
        font-weight: 300;
        padding-left:30px
    }
    </style>