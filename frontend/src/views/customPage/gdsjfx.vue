<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text"></div>
    </div>
    <el-radio-group v-model="dateRatio" size="small" class="radio">
      <el-radio label="0">周</el-radio>
      <el-radio label="1">月</el-radio>
 
    </el-radio-group>
 
    <DateD v-if="!mobile" />
    <div class="content">
          <one :dateRatio="dateRatio"/>
          <two :dateRatio="dateRatio"/>
    </div>
  </div>
</template>

<script  lang="ts" setup>
import DateD from './component/rssjkb/date.vue'
import one from './component/gdsjfx/one.vue'
import two from './component/gdsjfx/two.vue'

import router from '@/router'
import { isMobile } from '@/utils/utils'

import { ref, onMounted, reactive } from 'vue'
import { ProxyInfo, shareProxy } from '../share/link/ShareProxy'

const loading = ref(false)
const mobile = ref(isMobile())
const pickerValue=ref(new Date())
const dateRatio=ref("0")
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

  document.title = '工单数据分析'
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
  background-color: #011431;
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

</style>
<style lang="less" scoped>
html,
body,
.body {
  background-color: #011431;
  height: 100%;


}
.radio{
  position: absolute;
  top: 3rem;
  left:4rem;
  display: flex;
  align-items: center;
  color:white;
  .ed-radio{
    margin-right: 8px;
  }
  :deep(.ed-radio__label){
    color:white;
    padding: 0 .8rem;
    font-size: 1.6rem;
  }
}
.herder {
  width: 100%;
  height: 7rem;
  background-size: 100% 100%;
  display: flex;
  justify-content: center;
  background: url('./assets/gdsjfx/header.svg') no-repeat;
  background-size: 100% 100%;
      margin-top: -.5rem;

  .text {
    width: 28.8rem;
    height: 6.5rem;
    font-family: YouSheBiaoTiHei;
    // font-size: 4.4rem;
    // font-weight: 500;
    color: white;
    // text-align: center;
    background: url('./assets/gdsjfx/headerText.svg') no-repeat;
    background-size: 100% 100%;
    margin-top: .5rem;
  }
}
.body {
  position: relative;
  width: 100vw;
  height: 100vh;
  background: url('./assets/gdsjfx/bg.svg') no-repeat;
  background-size: 100% 100%;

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
  flex-direction: column;
  // gap: 1vh;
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
  background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);

  .content{
    flex-direction: column;
    padding: 6rem 2rem 0;
    background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);
    .one{
      flex-direction: column;
      gap: 1rem;
      :deep(.item){
        width: 100%;
        .title{
          font-size: 3rem;
        }
      }

    }
    .two{
      flex-direction: column;
      gap: 1rem;
      :deep(.left),:deep(.right),:deep(.center){
        width: 100%;
      }
    }
  }
}
</style>