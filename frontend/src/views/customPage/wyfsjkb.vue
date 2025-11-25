<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text"></div>
    </div>
  
    <DateD v-if="!mobile" />
    <div class="content" v-if="!mobile">
      <leftCon  ></leftCon>
      <centerCon  ></centerCon>
      <rightCon  ></rightCon>
    
    </div>
      <div class="content" v-else>
       <centerCon  ></centerCon>

      <leftCon  ></leftCon>
      <rightCon  ></rightCon>
    
    </div>
  </div>
</template>

<script  lang="ts" setup>
import DateD from './component/wyfsjkb/date.vue'
import leftCon from './component/wyfsjkb/leftCon.vue'
import rightCon from './component/wyfsjkb/rightCon.vue'
import centerCon from './component/wyfsjkb/centerCon.vue'
import router from '@/router'
import { isMobile } from '@/utils/utils'

import { ref, onMounted, reactive } from 'vue'
import { ProxyInfo, shareProxy } from '../share/link/ShareProxy'

const loading = ref(false)
const mobile = ref(isMobile())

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

  document.title = '物业费数据看板'
  console.log('onMounted')
  if (isMobile()) {
    let screenWidth = window.innerWidth
    const s = screenWidth / 640 // 选择较小的比例，以防止超出视口
    // let  rootFontSize = 20 * s ;
    document.documentElement.style.fontSize = 14 + 'px'
    let view = document.getElementById('viewport')
    view.content = `width=640, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  }
  // 初始化页面时设置初始的根元素字体大小
  window.dispatchEvent(new Event('resize'))
})
</script>

<style lang="less">
.ed-loading-mask{
  background: rgba(0,0,0,0);
}
html,body,.body{
  background-color: #061029;
  // height: 100%;
}
@font-face {
  font-family:YouSheBiaoTiHei;
  src: url('./assets/YouSheBiaoTiHei-2.ttf');
}
.ed-select__popper{
    border: 1px solid rgba(63, 132, 255, 1) !important;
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
    color: rgba(63, 132, 255, 1);

  }
}
.ed-popper{
  max-width: 300px;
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
  height: 10.6rem;
  background-size: 100% 100%;
  display: flex;
  justify-content: center;
  .text {
    width: 110.9rem;
    height: 10.6rem;
    font-family: YouSheBiaoTiHei;
    // font-size: 4.4rem;
    // font-weight: 500;
    color: white;
    // text-align: center;
    background: url('./assets/wyfsjkb/headerText.svg') no-repeat;
    background-size: 100% 100%;
    margin-top: -2rem;
  }
}
.body {
  position: relative;
  background: url('./assets/wyfsjkb/bg.svg') no-repeat;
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
  padding: 0 2vw;
  gap: 0vw;
}
.btn{
  color: rgba(255, 255, 255, 0.8);
  font-size: 1.2rem;
  padding: .4rem .8rem;
  position: absolute;
  top: 4rem;
  left: 3.6rem;
  box-sizing: border-box;
  cursor: pointer;
  box-shadow: 0px 0px 5px 0.5px rgba(29, 160, 255, 0.65) inset;
  border: 1px solid rgba(0, 6, 144, 1);
  &:hover{
    box-shadow: 0 0 0 1px #3370ff inset!important
  }
}
.select{
        position: absolute;
        top: 4rem;
        left: 10rem;
        color: rgba(63, 132, 255, 1);
        :deep(.ed-input__wrapper){
            .ed-input__inner{
                color: rgba(63, 132, 255, 1);
                // line-height: 1rem;
                padding: 0;
                margin: 0;
                height: 2.5rem;
                width: 7rem;
            }
            border-radius: .2rem;
            box-sizing: border-box;
            box-shadow: 0px 0px 5px 0.5px rgba(29, 160, 255, 0.65) inset;
            border: 1px solid rgba(0, 6, 144, 1);
            background:none;
            font-size: 1.4rem;
            padding: 0 .8rem;
            margin: 0;
            .ed-select__caret{
              color: rgba(63, 132, 255, 1) !important;
            }
        }
        
    }

:deep(.cascader){
  position: absolute;
  top: 5rem;
  right: 10rem;
  z-index: 9;
  width: 300px;
  height: 32px;

  .ed-input{
    height: 32px;

  }
  .ed-input__wrapper{
    background: linear-gradient(0deg, rgba(41, 133, 182, 0.2) 0%, rgba(10, 59, 145, 0.2) 100%);
    box-shadow: 0 0 0 1px #4AACF980 inset;
  }
  .ed-tag{
    background: rgba(10, 59, 145, 0.5);
    max-width: 200px;
  }


}

.isMobile {

  .content{
    flex-direction: column;
   padding: 0;
   gap: 1rem;
    .centerCon{
      width: 100%;
      padding: 0;
      background-position:0 0;
      margin-top: -4rem;
      height: 69rem;
      :deep(.text){
        margin-top:20rem;
        font-size: 2.4rem;
      }
      :deep(.value){
        font-size: 4rem;
      }
      :deep(.chart-body){
        width:calc(100% - 4rem);
        height: 24rem;
        position: relative;
        bottom: auto;
        margin-top: 15rem;
        .text{
          margin-top: .5rem;
          left: 10rem;
          font-size: 2rem;
        }
        .chart{
          height: 18rem;
        }
      }
    
    }
    .leftCon{
        width:calc(100% - 4rem);
        height: 80rem;
      padding: 0;
      margin:0 auto;
      background: url(./assets/wyfsjkb/bg1.png) no-repeat;
      background-size: 100% 100%;
      
      :deep(.topTitle){
        font-size: 2rem;
        margin-right: 12rem;
        margin-top:-1rem;
      }
      :deep(.topCon){
        gap: 1rem;
        justify-content: center;
        margin-top: 3rem;
        margin-bottom: 1rem;
        .itemCon{
         width: calc(50% - 0rem);
         .botCon{
          width: 18rem;
         }
       
         
        }
      }
      :deep(.title){
        padding-left:0rem ;
                width: calc(100% - 4rem);

      }
      :deep(.list){
        width: calc(100% - 4rem);
        margin-bottom: 1rem;
      }
    }
    :deep(.toast){

    }
    :deep(.toast-body){
      height: 33rem;
      width: calc(100% - 1rem);
      padding: 0 2rem;
      .list{
        width: 100%;
        height: 20rem !important;
      }
      .text{
        font-size: 1.6rem;
        margin-top: 3rem;
      }
    }
    
  }
}
</style>