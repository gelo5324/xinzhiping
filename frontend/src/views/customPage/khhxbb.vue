<template>
  <!-- 客户画像报表 -->
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text">客户画像分析-报表</div>
    </div>
     <div class="content">
        <One :list="topList" :loadingData="loadingData"></One>
        <Three :loadingData="loadingData" :leftList="leftList" @change="getUserListData"></Three>
     </div>
  </div>
</template>

<script setup>

import router from '@/router'
import { isMobile } from '@/utils/utils'
import One from "./component/khhxbb/one.vue"
import Three from "./component/khhxbb/three.vue"
import { ref, onMounted, reactive } from 'vue'
import { getData } from '@/api/chart'
import { shareProxy } from '../share/link/ShareProxy'
import { getUserList } from '@/api/custom/khhx'


const loading = ref(false)
const loadingData = ref(true)
const mobile = ref(isMobile())
const topList=reactive([
  {name:"已打标签项目数",num:"0",suffix:"个",color:"#1A9FFF"},
  {name:"已打标签户数",num:"0",suffix:"户",color:"#46C648"},
])
let leftList=reactive({
    header:[
        {key:'userName',name:"客户姓名"},
        {key:'projectName',name:"关联项目"},
        {key:'houseName',name:"关联房屋"},
        {key:'labelList',name:"标签"},
    ],
    hbIndex:6,
    list:[
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
        // {khxm:"小鑫",lx:"业主",xb:"男",glxm:"鑫苑",glfw:"xxxxxxx",bq:"xxxxxx"},
    ]
   }
)

const getUserListData=(data={})=>{
  loadingData.value=true;
  getUserList(data).then(res=>{
    console.log(res)
    leftList.list=res.data.data;
    leftList.total=Number(res.data.total);
    loadingData.value=false;
    topList[0].num=res.data.projectQuantity
    topList[1].num=res.data.householdQuantity

  })
}

shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
  loading.value = true
})
window.addEventListener('resize', () => {
  let screenWidth = window.innerWidth
  let screenHeight = window.innerHeight
  if (isMobile()) {
  } else {
    const s = Math.min(screenWidth / 1920, screenHeight / 1080) // 选择较小的比例，以防止超出视口
    let rootFontSize = 10 * s
    document.documentElement.style.fontSize = rootFontSize + 'px'
  }
})
onMounted(async () => {
  document.title = '客户画像分析报表'
  console.log('onMounted')
  if (isMobile()) {
    let screenWidth = window.innerWidth
    const s = screenWidth / 750 // 选择较小的比例，以防止超出视口
    document.documentElement.style.fontSize = 16 + 'px'
    let view = document.getElementById('viewport')
    view.content = `width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  }
  window.dispatchEvent(new Event('resize'))
  window.addEventListener('popstate', (event) => {
      location.reload();
    })
})
</script>

<style lang="less">
.ed-loading-mask {
  background: rgba(0, 0, 0, 0);
}
html,
body,
.body {
  background-color: white;
  height: 100%;
}
@font-face {
  font-family: YouSheBiaoTiHei;
  src: url('./assets/YouSheBiaoTiHei-2.ttf');
}
.ed-cascader-panel{
    .ed-cascader-node{
    padding: 0 30px 0 20px;
    }
  }
</style>
<style lang="less" scoped>
html,
body,
.body {
  background-color: rgba(236, 238, 248, 1);
}
.herder {
  width: 100%;
  height: 8rem;
  background: url('./assets/khhxbb/header.svg') no-repeat;
  background-size: 100% 100%;
  display: flex;
  justify-content: center;
  .text {
    width: 45rem;
    height: 5rem;
    font-family: YouSheBiaoTiHei;
    font-size: 4.2rem;
    font-weight: 400;
    color: white;
    text-align: center;
    // background: url('./assets/xsj/herderText.svg') no-repeat;
    // background-size: 100% 100%;
    // margin-top: 2.5rem;
  }
}
.body {
  position: relative;
  // background: url('./assets/xsj/bg.svg') no-repeat;
  background-size: 100% 100%;
  width: 100vw;
  height: 100vh;

}

.content {
  display: flex;
  padding: 0 4rem 1.5rem 4rem;
  // gap: 2rem;
  margin-top: 2rem;
  flex-direction: column;
}
.isMobile {
  .content {
    margin-top: 0rem;
    padding:2rem 2rem 0;
    .one{
      width: 100%;
    }
    .center{
      padding-bottom: 0;
      :deep(.selectcon-body){
        flex-wrap: wrap;
        gap: 1rem;
        .zhankai{
          position: absolute;
          right: 0;
          bottom: -.7rem;
        }
        .name{
          min-width: 60px;
        }
       
      }
      :deep(.ed-collapse-item__header){
          align-items:flex-end;
          height: auto;
        }
    }

  }
}
</style>