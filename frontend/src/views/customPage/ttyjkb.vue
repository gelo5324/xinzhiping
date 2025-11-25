  <template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text"></div>
      </div>
      <div class="datebody">

      <div class="btn">数据截止日期:</div>
      <el-date-picker
          v-model="valuePicker"
          type="date"
          placeholder="请选择日期"
          class="picker"
          :clearable="false"
          
          size='small'
        />
      </div>

      <!-- <DateD v-if="!mobile" /> -->
      <div class="content">
         <Top :date="valuePicker" v-if="!mobile"></Top>
         <div class="bottomCon">
             <Left :date="valuePicker"/>
             <Right :date="valuePicker"/>
             
         </div>
      </div>
    </div>
  </template>

  <script  lang="ts" setup>
  import Top from './component/ttyjkb/top.vue'
  import Left from './component/ttyjkb/left.vue'
  import Right from './component/ttyjkb/right.vue'
  
  import router from '@/router'
  import { isMobile } from '@/utils/utils'

  import { ref, onMounted, reactive } from 'vue'
  import { ProxyInfo, shareProxy } from '../share/link/ShareProxy'



  const loading = ref(false)
  const mobile = ref(isMobile())
  const valuePicker = ref(new Date());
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

    document.title = '投拓业绩看板'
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
    height: 13.3rem;
    background: url('./assets/ttyjkb/header.svg') no-repeat;
    background-size: 100% 100%;
    background-position: 0  -.3rem;
    display: flex;
    justify-content: center;
    .text {
      width: 34.8rem;
      height: 4.1rem;
      font-family: YouSheBiaoTiHei;
      // font-size: 4.4rem;
      // font-weight: 500;
      color: white;
      // text-align: center;
      background: url('./assets/ttyjkb/headerText.svg') no-repeat;
      background-size: 100% 100%;
      margin-top: 2rem;
    }
  }
  .body {
    position: relative;
    background: rgb(0, 10, 59);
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
    margin-top: -3rem;
    flex-direction: column;
    .bottomCon{
      display: flex;
      padding: 0 1vw;
      gap:2vw

    }
  }
  .datebody{
    position: absolute;
    top: 2rem;
    left: 10px;
    display: flex;
    align-items: center;
  }
  .btn{
    color: rgba(255, 255, 255, 1);
    font-size: 12px;
    padding: .4rem .8rem;
 
    box-sizing: border-box;
    // cursor: pointer;
    // box-shadow: 0px 0px 5px 0.5px rgba(29, 160, 255, 0.65) inset;
    // border: 1px solid rgba(0, 6, 144, 1);
    // &:hover{
    //   box-shadow: 0 0 0 1px #3370ff inset!important
    // }
  }
  :deep(.picker){

          border: 1px solid rgba(78, 158, 255, 0.8);  
          background:none;
          width: 100px;  
          .ed-input__wrapper{
            background:none;
            border:none;
            box-shadow: none;
            .ed-input__inner{
              color:white;
              border:none;
              box-shadow: none;

            }
            .ed-input__suffix{
              color:rgba(78, 158, 255, 0.8)
            }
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
 
    .datebody{
      top: -2rem;
      .btn{
        // font-size: 1.2rem;
      }
    }
    .content{
      flex-direction: column;
      padding: 4cap 2rem 0;
      background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);

      margin-top: 4rem;
      .bottomCon{
        flex-direction: column;
        gap:5rem;
        .left-container{
          height: 80rem;
          :deep(.oneCon){
            padding: 0 1rem;
            gap: 1rem;
            .textCon{
              width: 13rem;
            }
          }
        }
        .right-container{
          height: 80rem;
          padding-bottom:2rem;
          :deep(.oneCon){
            padding: 0 1rem;
            gap: 1rem;
            .textCon{
              width: 12rem;
            }
          }
          :deep(.chart-container){
           .chart{
            height: 22rem;
           }
          }
        }

      }
      
      
    }
  }
  </style>