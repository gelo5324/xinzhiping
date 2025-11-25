<template>
  <!-- 客户画像报表 -->
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text">车位统计-报表</div>
    </div>
     <div class="content">
        <One :list="topList" :loadingData="loadingData"></One>
        <Three :loadingData="loadingData" :leftList="leftList" @change="getList"></Three>
     </div>
  </div>
</template>

<script setup>

import router from '@/router'
import { isMobile } from '@/utils/utils'
import One from "./component/cwtjbb/one.vue"
import Three from "./component/cwtjbb/three.vue"
import { ref, onMounted, reactive } from 'vue'
import { shareProxy } from '../share/link/ShareProxy'
import one1  from "./json/cwtjbb/one1.json";
import one2  from "./json/cwtjbb/one2.json";
import one3  from "./json/cwtjbb/one3.json";
import quyuFilter  from "./json/cwtjbb/quyuFlter.json";
import xiangmuFilter  from "./json/cwtjbb/xiangmuFlter.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from './utils'

const loading = ref(false)
const loadingData = ref(true)
const mobile = ref(isMobile())
const topList=reactive([
  {name:"在管项目",num:"0",suffix:"个",color:"#1A9FFF"},
  {name:"车位",num:"0",suffix:"个",color:"#46C648"},
])
let leftList=reactive({
    header:[
        {key:'qy',name:"区域"},
        {key:'xm',name:"项目"},
        {key:'cwtj',name:"车位统计(0个)"},
        {key:'yjf',name:"已交付(0个)"},
        {key:'wjf',name:"未交付(0个)"},
        {key:'ghncq',name:"规划内产权(0个)",
          children:[
            {key:'dm',name:"地上(0个)"},
            {key:'dx',name:"地下(0个)"},
          ]
        },
        {key:'ghnfcq',name:"规划内非产权(0个)",
          children:[
            {key:'ghnfcq-dm',name:"地上(0个)"},
            {key:'ghnfcq-dx',name:"地下(0个)"},
            {key:'rghnfcq-f',name:"人防(0个)"},
          ]
        },
        {key:'ghw',name:"规划外(0个)",
          children:[
            {key:'ghw-dm',name:"地上(0个)"},
            {key:'ghw-dx',name:"地下(0个)"},
          ]
        },
    ],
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
const getList=(data)=>{
  loadingData.value = true

  console.log(data)

  const filter=[];
  if(data.selectQy.length){

    quyuFilter.value=[...new Set(data.selectQy.map(e=>e[0]))];
    xiangmuFilter.value=[...new Set(data.selectQy.map(e=>e[1]))];

    filter[0]=quyuFilter;
    filter[1]=xiangmuFilter;
  }
   
  one1.chartExtRequest.filter=filter
  one2.chartExtRequest.filter=filter
  one3.chartExtRequest.filter=filter
  getDataFilter(one1).then(res=>{
  console.log(res)
  topList[0].num=res.data.data[0].value||0;
  topList[1].num=res.data.data[1].value||0;

  getDataFilter(one2).then(res=>{
    console.log(res)
     const data=res.data.data;

     leftList.header=[
        {key:'qy',name:"区域"},
        {key:'xm',name:"项目"},
        {key:'cwtj',name:`车位统计(${data[0].value||0}个)`},
        {key:'yjf',name:`已交付(${data[1].value||0}个)`},
        {key:'wjf',name:`未交付(${data[2].value||0}个)`},
        {key:'ghncq',name:`规划内产权(${data[5].value||0}个)`,
          children:[
            {key:'dm',name:`地上(${data[3].value||0}个)`},
            {key:'dx',name:`地下(${data[4].value||0}个)`},
          ]
        },
        {key:'ghnfcq',name:`规划内非产权(${data[9].value||0}个)`,
          children:[
            {key:'ghnfcq-dm',name:`地上(${data[6].value||0}个)`},
            {key:'ghnfcq-dx',name:`地下(${data[7].value||0}个)`},
            {key:'rghnfcq-f',name:`人防(${data[8].value||0}个)`},
          ]
        },
        {key:'ghw',name:`规划外(${data[12].value||0}个)`,
          children:[
            {key:'ghw-dm',name:`地上(${data[10].value||0}个)`},
            {key:'ghw-dx',name:`地下(${data[11].value||0}个)`},
          ]
        },
    ]
        getDataFilter(one3).then(res=>{
        let dataObj= filterData({
          
                qy:"区域",
                xm:"项目",
                cwtj:"车位总数",
                yjf:"已交付车位",
                wjf:"未交付车位",
                dm:"产权车位-地上",
                dx:"产权车位-地下",
                ghncq:"规划内产权",
                'ghnfcq-dm':"非产权车位-地上",
                'ghnfcq-dx':"非产权车位-地下",
                'rghnfcq-f':"人防车位-地下",
                ghnfcq:"规划内非产权",
                'ghw-dm':"规划外车位-地上",
                'ghw-dx':"规划外车位-地下",
                ghw:"规划外车位"

        },res)
        console.log(dataObj)
        leftList.list=dataObj
        leftList.total=dataObj.length
        loadingData.value = false
      })
  })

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
  document.title = '车位统计报表'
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
  .ed-select-dropdown{
    max-width: 300px;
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