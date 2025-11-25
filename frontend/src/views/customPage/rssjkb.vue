<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text"></div>
    </div>
       <div class="d">
         <div class="dtext">数据截止日期</div>
             <el-date-picker
                                        v-model="pickerValue"
                                         placeholder="请选择"
                                         :clearable="false"
                                        size="small"
                                      /> 
     </div>
 
    <DateD v-if="!mobile" />
    <div class="content">
          <one :date="pickerValue"/>
          <two :date="pickerValue"/>
          <three :date="pickerValue"/>
    </div>
  </div>
</template>

<script  lang="ts" setup>
import DateD from './component/rssjkb/date.vue'
import one from './component/rssjkb/one.vue'
import two from './component/rssjkb/two.vue'
import three from './component/rssjkb/three.vue'

import router from '@/router'
import { isMobile } from '@/utils/utils'

import { ref, onMounted, reactive } from 'vue'
import { ProxyInfo, shareProxy } from '../share/link/ShareProxy'

const loading = ref(false)
const mobile = ref(isMobile())
const pickerValue=ref(new Date())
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

  document.title = '人事数据看板'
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
.d{
  display: flex;
  position: absolute;
  top: 2rem;
  left:2rem;
  align-items: center;
  .dtext{
    font-size: 1.4rem;
    color: #297FFA;
    margin-right: 1rem;

  }
  :deep(.ed-input__wrapper){
    background: none;
    border:none;
    box-shadow: 0 0 0 1px #297FFA inset;
 
  }
  :deep(.ed-icon){
    color: #297FFA;
  }
    :deep(.ed-input__inner){
    color:#297FFA;

    }
}
.herder {
  width: 100%;
  height: 13.3rem;
  background-size: 100% 100%;
  display: flex;
  justify-content: center;
  background: url('./assets/rssjkb/header.svg') no-repeat;
  background-size: 100% 100%;
      margin-top: -.5rem;

  .text {
    width: 39.7rem;
    height: 8.1rem;
    font-family: YouSheBiaoTiHei;
    // font-size: 4.4rem;
    // font-weight: 500;
    color: white;
    // text-align: center;
    background: url('./assets/rssjkb/headerText.svg') no-repeat;
    background-size: 100% 100%;
    margin-top: .5rem;
  }
}
.body {
  position: relative;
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
  flex-direction: column;
  gap: 2vh;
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
      // flex-direction: column;
      flex-wrap: wrap;
      gap: 1rem;
      :deep(.oneItem){
        width: 48%;
        .bot{
          gap:.5rem;
        }
        .item-bot{
          padding: 0 1rem;
        }
        .title2{
          font-size: 1.2rem;
        }
        .value,.value2{
          font-size: 1.6rem;
        }
      }
    }
    .two{
      flex-direction: column;
      :deep(.bg){
        width: 100%;
        .chartTable{
          grid-template-columns: repeat(4, 1fr);
          .twoItem{
            width: 100%;
          }
        }
      }
      :deep(.textBody){
        width: 100%;
        margin-top: 1rem;
      }
    }
      .three{
        flex-direction: column;
      :deep(.bg){
        width: 100%;
      }
      .chart{
        height: calc(35vh - 19rem);
      }
      :deep(.demo-tabs){
        width: 100%;
        // right: 1rem;
        .title{
          margin-top: 1rem;
        }
        .meigui-chart{
          width: 50%;
          .chart{
            width: 46vw;
          }
        }
        .xingbie-chart{
          padding: 0;
          width: 100%;
          .left{
            padding: 0 1rem;
            justify-content: center;
            .iconbody{
              gap:.5rem
            }
            .name{
              margin: 0;
            }
            .value{
              margin-left: 0;
            }
    

          }
          .chart{
              width: 28vw;
            }

        }
        .xueli-chart{
          width: 100%;
          .chart{
            width: 80vw;
          }
        }
      }
      :deep(.textBody){
        width: 100%;
        padding: .5rem 0;
        margin-top: .5rem;
        gap: .5rem;
        height: 11rem;
        .name{
          font-size: 1.2rem;
        }
        .vaules{
          gap:1rem;
        }
        .value{
          width: 10rem;
          padding: 0  .5rem;
        }
      }
      :deep(.gjgw){
        height: calc(33vh - 15rem);
      }
     :deep(.threeTextBody){
      .textItem{
        gap: .5rem;
        .text{
          font-size: 1rem;
        }
      }
     }
   
    }
  }
}
</style>