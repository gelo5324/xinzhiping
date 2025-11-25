<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
        <div class="text"></div>
     </div>
      <div class="bg" v-if="!mobile"></div>
     <Date v-if="!mobile"/>
     <a @click="clickHandler" href="javascript:void(0)" ><div class="btn"></div></a>
     <a @click="clickHandler2"  href="javascript:void(0)" ><div class="btn2"></div></a>
     <div class="content">
         <One></One>
         <Two></Two>
     </div>
  </div>
</template>

<script  lang="ts" setup>
// import Bg from "./assets/bg2.svg"
import Date from './component2/date.vue'
import One from './component2/one.vue'
import Two from './component2/two.vue'
import Three from './component2/three.vue'
import { isMobile } from '@/utils/utils'
import router from '@/router'

import {ref,onMounted} from 'vue'
import { getData } from '@/api/chart'
import { ProxyInfo, shareProxy } from '../share/link/ShareProxy'
const loading=ref(false)
const mobile = ref(isMobile())
shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e=>{
  loading.value=true
})
const clickHandler=()=>{
  if(isMobile()){
    window.location.href = '/#/custom/gdzcdtfx/uQ8psM8I'
    location.reload()
    return
  }
  window.open('/#/custom/gdzcdtfx/uQ8psM8I')
}
const clickHandler2=()=>{
  if(isMobile()){
    window.location.href = '/mobile.html#/de-link/h8x2Qk6b'
    return
  }
  window.open('/#/de-link/h8x2Qk6b')
}
window.addEventListener('resize', () => {
  let screenWidth = window.innerWidth;
  let screenHeight = window.innerHeight;
  if (isMobile()) {
  } else {
    const s = Math.min(screenWidth / 1920, screenHeight / 1080); // 选择较小的比例，以防止超出视口
   let  rootFontSize = 10 * s ;
  document.documentElement.style.fontSize = rootFontSize + 'px';
  }
});

onMounted(async ()=>{
  document.title='1895工抵货值'
  if (isMobile()) {
    let screenWidth = window.innerWidth
    const s = screenWidth / 640 // 选择较小的比例，以防止超出视口
    // let  rootFontSize = 20 * s ;
    document.documentElement.style.fontSize = 14 + 'px'
    let view = document.getElementById('viewport')
    view.content = `width=640, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  }
  console.log("onMounted")
    // 初始化页面时设置初始的根元素字体大小
    window.dispatchEvent(new Event('resize'));
})

</script>

<style lang="less">

html,body,.body{
  background-color: #001325;
  height: 100%;
}
</style>
<style lang="less" scoped>

html,body,.body{
  background-color: #001325;
  height: 100%;
}

.body{
  position:relative;
  background: url('./assets/bg2.svg') no-repeat;
  background-size: 100% 100%; 
  width: 100vw;
  height: 100vh;
  min-width: 960px;
  min-height: 540px;
}
.herder{
  width: 87.6rem;
  height: 7.2rem;
  background: url('./assets/header.svg') no-repeat;
  background-size: 100% 100%;
  display: flex;
  position: absolute;
  top: 2.9rem;
  left: 50%;
  transform: translateX(-50%);
  justify-content: center;
  // .text{
  //   width: 153.9rem;
  // height: 7.3rem;
  // background: url('./assets/xdd/headerText.svg') no-repeat;
  // background-size: 100% 100%; 
  // // margin-top: 1.5rem;
  // }
}
 .bg{
  width: 100%;
  position: absolute;
  top:0;
  left:50%;
  transform: translateX(-50%);
  width: 75.6rem;
  height: 73.3rem;
  background: url('./assets/bg0.svg')no-repeat;
  background-size: 100% 100%;
  
 }
 .content{
  position: absolute;
  top:11%;
  left: 0;
  display: flex;
  padding: 0 3.5vw;
  flex-direction: column;
 }
 .btn{
  width: 17.4rem;
  height: 3.8rem;
  background: url('./assets/gdzcdtfx.svg') no-repeat;
  background-size: 100% 100%; 
  position: absolute;
  right: 26rem;
  top: 5.5vh;
 }
 .btn2{
  width: 13.8rem;
  height: 3.8rem;
  background: url('./assets/gdzchz.svg') no-repeat;
  background-size: 100% 100%; 
  position: absolute;
  right: 10rem;
  top: 5.5vh;
 }
//  @media screen and (min-height: 1080px){
//   .content{
//     top:11%;
//   }
//   }
.isMobile {
  background: none;
  min-width: auto;
  min-height: auto;
  .btn{
    top: 2rem;
    right: 17rem;

  }
  .btn2{
    top: 2rem;
    right: 2rem;

  }
  .content{
    width: 100%;
  }
  .card-body{
    flex-direction: column;
    height: auto;
    :deep(.left){
      width: 100%;
      height:40rem;
      background: none;
    }
    :deep(.right){
      width: 100%;
      height:50vh;
      margin-top: 3rem;
      background: none;
    }
    :deep(.center){
      width: 100%;
      .ljqk{
        margin-top: 3rem;
      }
      .one{
        margin-top: 3rem;
      }
    }
  }
  .two-body{
    flex-direction: column;
    height: auto;
    background: none;
    :deep(.left){
      width: 100%;
      height:50vh;
      // background: url('./assets/c1.png') no-repeat;
      background-size: 100% 100%;
      padding-left: 0rem;
      gap: 0;
      .down-t{
        margin-top: 3rem;
      }
      .pie-body{
        width: 100%;
      }
    }
    :deep(.right){
      width: 100%;
      height:50vh;
      padding: 0;
      padding-top: 7rem;
      .pie-body{
        width: 100%;
      }
      
    }
    :deep(.center){
      width: 100%;
      height:30rem;
      background: url('./assets/c2.png') no-repeat;
      background-size: 100% 100%;
      .xiangqing-a{
        margin-top: 0rem;
        margin-bottom: 4.5rem;
      }
      .down{
        margin-top:9rem;
        padding-left: 1.5rem;
        gap: 5rem;
        .text{
          width: 10rem;
          font-size: 1.4rem;
          .wy{
            font-size: 1rem;
          }
        }
      }
      
    }
  }
 


}
</style>