<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text"></div>
    </div>
    <Date v-if="!mobile" />
    <div class="content" v-if="!mobile">
      <leftCon ></leftCon>
      <centerCon ></centerCon>
      <rightCon ></rightCon>
    </div>
    <div class="content" v-else>
      <centerCon ></centerCon>
      <leftCon ></leftCon>
      <rightCon ></rightCon>
    </div>
    

    <div class="bottom" v-if="!mobile"></div>
  </div>
</template>

<script  lang="ts" setup>
import Date from './component/cwtj/date.vue'
import leftCon from './component/cwtj/leftCon.vue'
import rightCon from './component/cwtj/rightCon.vue'
import centerCon from './component/cwtj/centerCon.vue'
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
  document.title = '1895货值-车位统计'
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
  background-color: #001325;
  height: 100%;

}
.herder {
  width: 100%;
  height: 10rem;
  background: url('./assets/cwtj/header.svg') no-repeat;
  background-size: 100% 100%;
  background-position: 0  -1.8rem;
  display: flex;
  justify-content: center;
  .text {
    width: 37.7rem;
    height: 5.7rem;
    font-family: YouSheBiaoTiHei;
    // font-size: 4.4rem;
    // font-weight: 500;
    color: white;
    // text-align: center;
    background: url('./assets/cwtj/headerText.svg') no-repeat;
    background-size: 100% 100%;
    margin-top: .5rem;
  }
}
.body {
  position: relative;
  background: url('./assets/cwtj/bg.svg') no-repeat;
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
  padding: 0 1vw;
  gap: 1vw;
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
.bottom{
  width: 100%;
  height: 5.3rem;
  background: url('./assets/cwtj/bottom.svg') no-repeat;
  background-size: 100% 100%;
  position: absolute;
  bottom: 0;
}
.isMobile {
  background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);
  :deep(.cascader){
    position: absolute;
    top: 6rem;
    left: 3rem;
  }
  .content{
    flex-direction: column;
    padding: 2rem 2rem 0;
    background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);

    .leftCon,.centerCon,.rightCon{
      width: 100%;
      :deep(.chart){
        width: 100%;
      }
    
    }
    
    .centerCon{
      :deep(.top){
        margin-top: 4rem;
        gap: 0;
        padding: 0;
        .item{
          transform: scale(.7);
          margin-left: -3rem;

          &:nth-child(2){
            margin-left: -3rem;
          }
          &:nth-child(3){
            margin-left: -6rem;
          }
    
        }
      }
      :deep(.chart){
        height: 40vh;
      }
      :deep(.tips){
        background: none;
        grid-template-columns: repeat(2, 1fr);
        .tip{
          margin: 0;
        }
      }
    
    }
  }
}
</style>