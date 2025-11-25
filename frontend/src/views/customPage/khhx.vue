<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text"></div>
    </div>
    <Date v-if="!mobile" />
    <el-cascader :options="options" :props="props" size="large"  collapse-tags
      :max-collapse-tags="2"
      placeholder="选择项目"
      clearable
      v-model="projectModel"
       class="cascader"></el-cascader>
    <div class="content" v-if="!mobile">
      <leftCon :projectModel="projectModel" :nameObj="nameObj"></leftCon>
      <centerCon :projectModel="projectModel" :nameObj="nameObj"></centerCon>
      <rightCon :projectModel="projectModel"  :nameObj="nameObj"></rightCon>
    </div>
    <div class="content" v-else>
      <centerCon :projectModel="projectModel"  :nameObj="nameObj"></centerCon>
      <leftCon :projectModel="projectModel" :nameObj="nameObj"></leftCon>
      <rightCon :projectModel="projectModel"  :nameObj="nameObj"></rightCon>
    </div>
    <div class="bottom" v-if="!mobile"></div>
  </div>
</template>

<script  lang="ts" setup>
import Date from './component/khhx/date.vue'
import leftCon from './component/khhx/leftCon.vue'
import rightCon from './component/khhx/rightCon.vue'
import centerCon from './component/khhx/centerCon.vue'
import router from '@/router'
import { isMobile } from '@/utils/utils'

import { ref, onMounted, reactive } from 'vue'
import { getData } from '@/api/chart'
import { ProxyInfo, shareProxy } from '../share/link/ShareProxy'
import { project } from '@antv/l7'

import { regionTree } from '@/api/custom/khhx'


const loading = ref(false)
const mobile = ref(isMobile())
const projectModel=ref([])
const props = { multiple: true }
const nameObj=reactive({})
const options = ref([
  {
    value: 1,
    label: '东南',
    children: [
      {
        value: 2,
        label: '上海',
        children: [
          { value: 3, label: '普陀' },
          { value: 4, label: '黄埔' },
          { value: 5, label: '徐汇' }
        ]
      },
      {
        value: 7,
        label: '江苏',
        children: [
          { value: 8, label: '南京' },
          { value: 9, label: '苏州' },
          { value: 10, label: '无锡' }
        ]
      },
      {
        value: 12,
        label: '浙江',
        children: [
          { value: 13, label: '杭州' },
          { value: 14, label: '宁波' },
          { value: 15, label: '嘉兴' }
        ]
      }
    ]
  },
])
regionTree({}).then(res=>{
  console.log(res)
  res.data.forEach(e=>{
    e.label=e.labelName
    e.value=e.labelName
    e.subList.forEach(e=>{
      e.label=e.labelName
      e.value=e.labelName
      e.subList.forEach(e=>{
      e.label=e.labelName
      e.value=e.labelId
      nameObj[e.labelId]=e.labelName
      })
    e.children=e.subList

    })
    e.children=e.subList
  })
  options.value=res.data

})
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
  document.title = '客户画像分析'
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
  .ed-popper{
    background: #091c40 !important;
    box-shadow:none !important;
    border-color:#3370FF !important;
    .ed-cascader-node__label{
      color: white;
    }
    .ed-cascader-node{
      background: none !important;
    }
    .ed-cascader-menu{
      border-color:#3370FF !important;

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
  height: 11rem;
  background: url('./assets/khhx/header.png') no-repeat;
  background-size: 100% 100%;
  display: flex;
  justify-content: center;
  .text {
    width: 22.4rem;
    height: 3.5rem;
    font-family: YouSheBiaoTiHei;
    // font-size: 4.4rem;
    // font-weight: 500;
    color: white;
    // text-align: center;
    background: url('./assets/khhx/headerText.svg') no-repeat;
    background-size: 100% 100%;
    margin-top: 4.5rem;
  }
}
.body {
  position: relative;
  background: url('./assets/khhx/bg.svg') no-repeat;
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
  padding: 0 8rem;
  gap: 1rem;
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
  height: 4.5rem;
  background: url('./assets/khhx/bottom.png') no-repeat;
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
        .item{
          transform: scale(.8);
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