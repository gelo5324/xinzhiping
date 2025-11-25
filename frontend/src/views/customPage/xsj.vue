<template>
  <div class="body" v-if="loading" :class="{isMobile:mobile}">
     <div class="herder" v-if="!mobile">
        <div class="text"></div>
     </div>
     <Date v-if="!mobile"/>
     <div class="content">
       <leftCon></leftCon>
       <centerCon></centerCon>
       <rightCon></rightCon>
     </div>
  
  </div>
</template>

<script  lang="ts" setup>
import Date from './component/xsj/date.vue'
import leftCon from './component/xsj/leftCon.vue'
import rightCon from './component/xsj/rightCon.vue'
import centerCon from './component/xsj/centerCon.vue'
import router from '@/router'
import { isMobile} from '@/utils/utils'

import {ref,onMounted} from 'vue'
import { getData } from '@/api/chart'
import { ProxyInfo, shareProxy } from '../share/link/ShareProxy'
const loading=ref(false)
const mobile=ref(isMobile())
shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e=>{
  loading.value=true
})
window.addEventListener('resize', () => {
  let screenWidth = window.innerWidth;
  let screenHeight = window.innerHeight;
  if(isMobile()){
  //   const s =screenWidth / 750; // 选择较小的比例，以防止超出视口
  //   let  rootFontSize = 20 * s ;
  //   // document.documentElement.style.fontSize = rootFontSize + 'px';
  //  let view= document.getElementById("viewport")
  // //  view.content=`width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`

  }else{
    const s = Math.min(screenWidth / 1920, screenHeight / 1080); // 选择较小的比例，以防止超出视口
    let  rootFontSize = 10 * s ;
    document.documentElement.style.fontSize = rootFontSize + 'px';
  }

});

onMounted(async ()=>{
  document.title='鑫水机'
  console.log("onMounted")
  if(isMobile()){
    let screenWidth = window.innerWidth;
    const s =screenWidth / 750; // 选择较小的比例，以防止超出视口
    // let  rootFontSize = 20 * s ;
    document.documentElement.style.fontSize =16 + 'px';
   let view= document.getElementById("viewport")
   view.content=`width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  }
    // 初始化页面时设置初始的根元素字体大小
    window.dispatchEvent(new Event('resize'));
})

</script>

<style lang="less">
.ed-loading-mask{
  background: rgba(0,0,0,0);
}
html,body,.body{
  background-color: #001325;
  height: 100%;
}
@font-face {
  font-family: YouSheBiaoTiHei;
  src: url('./assets/YouSheBiaoTiHei-2.ttf');
}
</style>
<style lang="less" scoped>

html,body,.body{
  background-color: #001325;
  height: 100%;
}
.herder{
  width: 100%;
  height: 9.6rem;
  background: url('./assets/xsj/herder.svg') no-repeat;
  background-size: 100% 100%; 
  display: flex;
  justify-content: center;
  .text{
    width: 45rem;
  height: 5rem;
  background: url('./assets/xsj/herderText.svg') no-repeat;
  background-size: 100% 100%; 
  margin-top: 2.5rem;
  }
}
.body{
  position:relative;
  background: url('./assets/xsj/bg.svg') no-repeat;
  background-size: 100% 100%; 
  width: 100vw;
  height: 100vh;
  // min-width: 960px;
  // min-height: 540px;
}
 .bg{
  width: 100%;
  position: absolute;
  top:0;
  left:0;
 }
 .content{
  display: flex;
  padding: 0 4rem 1.5rem 4rem;
  gap: 3rem;  
 }
//  @media screen and (min-height: 1080px){
//   .content{
//     top:11%;
//   }
//   }
.isMobile{
  overflow-x: hidden;
  .content{
    flex-direction: column;
    padding: 0 2rem 1.5rem 2rem;
    gap: 0rem;  
  }
  .date{
    margin-top: 6rem;
  }
  .leftCon,.centerCon,.rightCon{
    width: calc(100vw - 4rem);
     :deep(.chart){
      width: calc(100vw - 4rem);

    }
  }
  // :deep(.textright){
  //   display: flex;
  //   flex-shrink: 0;
  // }
  .centerCon{

    :deep(.list-header){
        display: flex;
        flex-wrap: wrap;
        .select{
          flex-basis: 300px;
          margin:1rem 0;
          .ed-input{
            height: 3rem;
            font-size: 19px;

          }
        }
      }
    :deep(.ed-date-editor){
         margin:1rem;
         height: 3rem;
         .ed-range-input{
          font-size: 19px;
         }

      }
      :deep(.list){
        .ul{
        
          .li{
            width: 12vw;
             font-size: 1.2rem;
             &:first-child{
            width: 7vw;

             }
          &:nth-child(3){
            width: 7vw;

          }
          
          }
        }
      
      }
  }
  .rightCon{
    :deep(.njihua){
      // width: calc(100% - 4rem);
      width: 100%;
    }
  }

}
</style>