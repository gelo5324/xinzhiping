<template>
  <div class="body" v-if="loading" :class="{mobile:isMobile()}" >
     <div class="herder" v-if="!isMobile()">
        <div class="text">{{ title }}</div>
     </div>
     <DateCom v-if="!isMobile()"/>
     <div class="content" >
         <One></One>      
         <Two ></Two>   
     </div>
  
  </div>
</template>

<script setup>
import DateCom from './component/ljksgdzctj/date.vue'
import One from './component/ljksgdzctj/one.vue'
import Two from './component/ljksgdzctj/two.vue'
import router from '@/router'

import { isMobile} from '@/utils/utils'

import {ref,onMounted,watch,reactive} from 'vue'
import { getDataFilter } from '@/api/chart'
import { filterData } from './utils'
import { shareProxy } from '../share/link/ShareProxy'
const loading=ref(false)
const title='累计可售工抵资产统计'
const selectDate=ref("");

const changeDateSelect=(e)=>{
    console.log(e)
}
const optionsDate=reactive([])

let date=new Date()
let year=date.getFullYear()
let month=date.getMonth()+1
for (let index = 2024; index <= year; index++) {
  optionsDate.push({value:index+"",label:index+"年"})
}

const selectM=ref("");

const changeMSelect=(e)=>{
    console.log(e)
}
const optionsM=reactive([
  // {value:"M1",label:"M1"},
  // {value:"M2",label:"M2"}
])
for (let index = 1; index <= 12; index++) {
  optionsM.push({value:index<10?'0'+index:''+index,label:'M'+index})
}

window.addEventListener('resize', () => {
  if(isMobile())return;
  let screenWidth = window.innerWidth;
  let screenHeight = window.innerHeight;
  const s = Math.min(screenWidth / 1920, screenHeight / 1080); // 选择较小的比例，以防止超出视口
   let  rootFontSize = 10 * s ;
  document.documentElement.style.fontSize = rootFontSize + 'px';
});

onMounted(async ()=>{
  document.title=title
  console.log("onMounted")
  selectDate.value=year+'';
  selectM.value=month<10?'0'+month:''+month;
  if(isMobile()){
    let screenWidth = window.innerWidth;
    const s =screenWidth / 750; // 选择较小的比例，以防止超出视口
    // let  rootFontSize = 20 * s ;
    document.documentElement.style.fontSize =14 + 'px';
   let view= document.getElementById("viewport")
   view.content=`width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  }
    
    // 初始化页面时设置初始的根元素字体大小
    window.dispatchEvent(new Event('resize'));

    shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e=>{


  loading.value=true

  // getDataFilter(riqi).then(res=>{
  //   rqRatio= filterData(
  //       {
  //         v1: '当期开始时间',
  //         v2: '当期结束时间',
  //         v3: '下拉选Label',
  //         v4: '下拉选Value',
  //         v5: '同期开始时间',
  //         v6: '同期结束时间'
  //       },
  //       res
  //     )
  // })

})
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
</style>
<style lang="less" scoped>

html,body,.body{
  background-color: #001325;
  // height: 100%;
}
.herder{
  width: 100%;
  height: 7.4rem;
  background: url('./assets/fdc/header.svg') no-repeat;
  background-size: 100% 100%; 
  display: flex;
  justify-content: center;
  .text{
    width: 153.9rem;
  height: 7.3rem;
  // background: url('./assets/xdd/headerText.svg') no-repeat;
  background-size: 100% 100%; 
  // margin-top: 1.5rem;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 4.2rem;
  font-family: YouSheBiaoTiHei;
  background: linear-gradient(180deg, #FFFFFF 53.27%, #82b6f2 62.15%, #59a5ed 70.83%);
        -webkit-background-clip: text;
        background-clip: text;
        color:transparent;
  letter-spacing: .2rem;
  }
}
.body{
  position:relative;
  width: 100vw;
  height: 100vh;
  font-size: 1.2rem;
  color: white;
  background-image: url('./assets/xkt/bg-bom.svg'), url('./assets/xkt/bg-grid.svg');
  background-repeat: no-repeat, repeat;
  background-size: 100% auto, auto;
  background-position: bottom center, center;
}
 .bg{
  width: 100%;
  position: absolute;
  top:0;
  left:0;
 }
 .content{
  display: flex;
  padding:0 2vw;
  gap: 1rem;  
  flex-direction: column;
  margin-top: 2vh;
 }


 
.mobile{
  background: none;
  overflow-x: hidden;
  .content {
    padding: 0 2rem;
    margin-top: 2rem;
    padding-bottom: 5rem;
    gap: 2rem;
      :deep(.con){
        flex-direction: column;
        .left{
          height:auto;
          .right{
            width: 100%;
          }
        }
        .center-body{
          flex-direction: column;
          width: 100%;
          .chart-body{
            width: 100%;
          }
          .item-body{
            flex-direction: column;
            .oneItem{
              width: 100%;
              .xiangqing{
                width: 4rem;
                
              }
            }
          }
        }
      }
      :deep(.con2){
        .datecon{
          left: 2rem;
          top: 6rem;
          width: 90%;
        }
        .con-t1{
          margin-top: 4rem;
        }
    
        .con-t{
          flex-direction: column;
          .con-l{
            width: 100%;
          }
          .con-r{
            width: 100%;
          }
        }
    
      }
  }
}
</style>