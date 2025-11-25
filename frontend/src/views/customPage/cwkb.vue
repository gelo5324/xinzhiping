<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text"></div>
    </div>
    <div class="btn" @click="zuixin" v-if="!is_sync">最新</div>
    <el-select
            v-model="selectDate"
            placeholder="全部"
            size="small"
            class="select"
            @change="changeDateSelect"
             v-if="!is_sync"
          >
            <el-option
              v-for="item in optionsDate"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>

    <DateD v-if="!mobile" />
    <div class="content">
      <leftCon  :date="selectDate"></leftCon>
      <centerCon  :date="selectDate"></centerCon>
      <rightCon :date="selectDate" ></rightCon>
    </div>

    <div class="bottom" v-if="!mobile"></div>
  </div>
</template>

<script  lang="ts" setup>
import DateD from './component/cwkb/date.vue'
import leftCon from './component/cwkb/leftCon.vue'
import rightCon from './component/cwkb/rightCon.vue'
import centerCon from './component/cwkb/centerCon.vue'
import router from '@/router'
import { isMobile } from '@/utils/utils'

import { ref, onMounted, reactive } from 'vue'
import { ProxyInfo, shareProxy } from '../share/link/ShareProxy'

let is_sync=ref(router.currentRoute.value.query.is_sync=='0');

const selectDate=ref("");
const changeDateSelect=(e)=>{
    console.log(e)
}
const loading = ref(false)
const mobile = ref(isMobile())
const optionsDate=reactive([
])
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
const zuixin=()=>{
  selectDate.value=optionsDate[optionsDate.length-1].value

}
onMounted(async () => {
  let date= new Date();
  let year = date.getFullYear();
  let month =date.getMonth()+1;
  for(let i=0;i<month;i++){
    optionsDate.push({value:year+"-"+(i+1).toString().padStart(2, "0")+'-01',label:year+"-"+(i+1).toString().padStart(2, "0")})

  }
  zuixin();
  document.title = '1895集团财务周看板'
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
  background-color: #001325;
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
  height: 10rem;
  background: url('./assets/cwkb/header.svg') no-repeat;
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
    background: url('./assets/cwkb/headerText.svg') no-repeat;
    background-size: 100% 100%;
    margin-top: .5rem;
  }
}
.body {
  position: relative;
  background: url('./assets/cwkb/bg.svg') no-repeat;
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
  gap: 2vw;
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
.bottom{
  width: 100%;
  height: 5.3rem;
  background: url('./assets/cwkb/bottom.svg') no-repeat;
  background-size: 100% 100%;
  position: absolute;
  bottom: 0;
}
.isMobile {
  background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);
  .btn{
    top: 2rem;
    left: 2rem;
  }
  .select{
    top: 2rem;
    left: 8rem;
  }
  .content{
    flex-direction: column;
    padding: 6rem 2rem 0;
    background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);

    .leftCon{
      width: 100%;
      height: 73rem;
      :deep(.item-body){
        padding: 0;
        
        .item,.text{
          transform: scale(.8);
        }
        .text{
          margin-left: -1rem;
        }
      }
    
    }
    .centerCon{
      width: 100%;
      height: 73rem;
      padding: 0 2rem;
      :deep(.bylj){
        .text-body{
          width: 35%;
          gap: 0rem;
          padding-top: 3rem;
          
        }
        .chart{
          width: 65%;
        }

      }
      :deep(.zjje){
        .text-body{
          width: 35%;
          gap: 0rem;
          padding-top: 0rem;
          .item{
            transform: scale(.7);
          }
        }
        .chart2{
          width: 65%;
        }
      }
   
    }
    .rightCon{
      width: 100%;
      :deep(.top){
        width: 100%;
        .item-body{
          .text{
            margin-left: -3rem;
            transform: scale(.9);

          }
          .item{
            transform: scale(.8);
          }
        }
      }
      :deep(.bottom){
        width: 100%;
      }

    }

  }
}
</style>