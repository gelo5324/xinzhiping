<template>
  <div class="body" v-if="loading" :class="{mobile:isMobile()}" >
    <div class="herder"  v-if="!isMobile()">
      <div class="text"></div>
    </div>
    <Date  v-if="!isMobile()"/>
    <div class="content">
      <One :dateData="rqRatio"></One>      
      <Two :dateData="rqRatio"></Two>      
      <Three :dateData="rqRatio"></Three>      
    </div>
  </div>
</template>

<script  lang="ts" setup>
import Date from './component/xyj/date.vue'
import One from './component/xyj/one.vue'
import Two from './component/xyj/two.vue'
import Three from './component/xyj/three.vue'
import router from '@/router'
import riqi  from "./json/xyj/riqi.json";
import { isMobile} from '@/utils/utils'

import { ref, onMounted, watch } from 'vue'
import { shareProxy } from '../share/link/ShareProxy'
import { getDataFilter } from '@/api/chart'
import { filterData } from './utils'
const loading = ref(false)

window.addEventListener('resize', () => {
  if(isMobile())return;

  let screenWidth = window.innerWidth
  let screenHeight = window.innerHeight
  const s = Math.min(screenWidth / 1920, screenHeight / 1080) // 选择较小的比例，以防止超出视口
  let rootFontSize = 10 * s
  document.documentElement.style.fontSize = rootFontSize + 'px'
})
const rqRatio=ref(null);

onMounted(async () => {
  document.title = '鑫一家'
  console.log('onMounted')
  // 初始化页面时设置初始的根元素字体大小
  window.dispatchEvent(new Event('resize'))

  if(isMobile()){
    let screenWidth = window.innerWidth;
    const s =screenWidth / 750; // 选择较小的比例，以防止超出视口
    // let  rootFontSize = 20 * s ;
    document.documentElement.style.fontSize =14 + 'px';
   let view= document.getElementById("viewport")
   view.content=`width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  }

  shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
    console.log(rqRatio)

    getDataFilter(riqi).then(res=>{
      console.log(res)
    rqRatio.value= filterData(
        {
          v1: 'start_day_pay',
          v2: 'end_day_pay',
          v3: 'date_pay',
          v4: 'dateTypePay',
          v5: 'start_last_pay',
          v6: 'end_last_pay'
        },
 
        res
      )

      loading.value = true

  })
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
  background-color: #001325;
  height: 100%;
}
@font-face {
  font-family: YouSheBiaoTiHei;
  src: url('./assets/YouSheBiaoTiHei-2.ttf');
}
.ed-select__popper{
    border: 1px solid rgba(49, 151, 246, 1) !important;
    overflow: hidden;

}
.ed-select-dropdown__wrap{
  background: linear-gradient(180deg, #022F44 0%, #021E39 100%);
  border: none;



  .ed-select-dropdown__item{
    color: white;
    background: transparent;

  }
  .selected,.hover{
    color: rgba(49, 151, 246, 1);;

  }
}
</style>
<style lang="less" scoped>
html,
body,
.body {
  background-color: #001325;
  height: 100%;
}
.herder {
  width: 100%;
  height: 14.1rem;
  background: url('./assets/xyj/header.svg') no-repeat;
  background-size: 100% 100%;
  display: flex;
  justify-content: center;
  .text {
    width: 36.8rem;
    height: 5.3rem;
    background: url('./assets/xyj/headerText.svg') no-repeat;
    background-size: 100% 100%;
    margin-top: 2rem;
  }
}
.body {
  position: relative;
  background: url('./assets/xyj/bg.svg') no-repeat;
  background-size: 100% 100%;
  width: 100vw;
  height: 100vh;
}
.bg {
  width: 100%;
  position: absolute;
  top: 0;
  left: 0;
}
.content {
  display: flex;
  padding: 0 3rem;
  margin-top: -3rem;
  gap: 1.5rem;
  flex-direction: column;
}
.mobile{
  .content {
    padding: 0 2rem;
    margin-top: 2rem;
    padding-bottom: 5rem;

 :deep(.con){
  
    flex-direction: column;
    .left,.center,.right{
      width:calc(100%);
      .top-body{
        .top{
          gap: 2rem;
        }
      }
    }
    .left{
      .fill{
        .rztj-chart{
          width: 80%;
        }
      }
    }
    &:nth-child(3){
      .fill{
        height: 25vh;

      }
    }
  }
}
}
</style>