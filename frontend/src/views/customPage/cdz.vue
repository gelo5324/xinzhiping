<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text"></div>
    </div>
     <el-radio-group v-model="dateRatio" @change="dateChange" class="radio radioTop" >
                        <el-radio  label="3">近3日</el-radio>
                        <el-radio label="7">近7日</el-radio>
                        <el-radio  label="15">近15日</el-radio>
                    </el-radio-group>   
     <DateCom v-if="!isMobile()"/>
     <div class="content" >
         <One :date="dateRatio" ></One>
         <Title text="数据分析"></Title>      
         <Two :date="dateRatio" ></Two>   
         <Title text="设备运维分析"></Title>      
         <Three :date="dateRatio" ></Three>   

     </div>
  
  </div>
</template>

<script setup>
import DateCom from './component/cdz/date.vue'
import One from './component/cdz/one.vue'
import Title from './component/cdz/title.vue'
import Two from './component/cdz/two.vue'
import Three from './component/cdz/three.vue'
import riqi  from "./json/xsj/riqi.json";
import router from '@/router'

import { isMobile} from '@/utils/utils'
import {filterData,formatNumber2,formatNumber,getDateCurrentSub,getWeekCurrentSubCustom,getMonthCurrentSub} from './utils'

import {ref,onMounted,watch} from 'vue'
import { getDataFilter } from '@/api/chart'
import { shareProxy } from '../share/link/ShareProxy'
const loading=ref(false)

const dateDay=ref({});
let rqRatio=[]; 

const dateRatio=ref("3")

const mobile = ref(isMobile())



// const dateChange=(date)=>{
//   console.log(date)
//   dateDay.value=rqRatio.find(e=>e.v3==date)

//   console.log(dateDay)
// }
window.addEventListener('resize', () => {
  if(isMobile())return;
  let screenWidth = window.innerWidth;
  let screenHeight = window.innerHeight;
  const s = Math.min(screenWidth / 1920, screenHeight / 1080); // 选择较小的比例，以防止超出视口
   let  rootFontSize = 10 * s ;
  document.documentElement.style.fontSize = rootFontSize + 'px';
});



onMounted(async ()=>{
  document.title='充电桩运维'
  console.log("onMounted")

  if(isMobile()){
    let screenWidth = window.innerWidth;
    const s =screenWidth / 750; // 选择较小的比例，以防止超出视口
    // let  rootFontSize = 20 * s ;
    document.documentElement.style.fontSize =12 + 'px';
   let view= document.getElementById("viewport")
   view.content=`width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  }

    // 初始化页面时设置初始的根元素字体大小
    window.dispatchEvent(new Event('resize'));

    shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e=>{


  loading.value=true

//   getDataFilter(riqi).then(res=>{
//   console.log(res)
// rqRatio= filterData(
//   {
//       v1: 'start_day_count',
//       v2: 'end_day_count',
//       v3: 'date_count',
//       v4: 'dateTypeCoun',
//       v5: 'start_last_count',
//       v6: 'end_last_count'
//     },
//     res
//   )
//   let r= rqRatio.find(e=>e.v3=='日');
//     r.v1=getDateCurrentSub(1)
//     r.v2=getDateCurrentSub(1)
//     r.v5=getDateCurrentSub(2)
//     r.v6=getDateCurrentSub(2)

//     let dateD=new Date();

//     const currentDayOfWeek = dateD.getDay();
//     const currentDayOfDate = dateD.getDate();

//     const week1=currentDayOfWeek==2

//     let z= rqRatio.find(e=>e.v3=='周');
//     if(week1){
//       let d=getWeekCurrentSubCustom()
//       console.log(d)
//       z.v1=d[0]
//       z.v2=d[1]
//       z.v5=d[2]
//       z.v6=d[3]
//     }
  
//     // const month1=currentDayOfDate==1;
//     const month1=currentDayOfDate==1;

//     let y= rqRatio.find(e=>e.v3=='月');
//     if(month1){
//       let d=getMonthCurrentSub()
//       let d2=getMonthCurrentSub(new Date(d[0]))
//       console.log(d)
//       y.v1=d[0]
//       y.v2=d[1]
//       y.v5=d2[0]
//       y.v6=d2[1]
//     }

//     dateDay.value=rqRatio.find(e=>e.v3=='日')
    
//     console.log(rqRatio)
//   })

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
  height: 10.3rem;
  // background: url('./assets/xcd/header.svg') no-repeat;
  background-size: 100% 100%; 
  display: flex;
  justify-content: center;
  .text{
    width: 29rem;
  height: 3.8rem;
  background: url('./assets/cdz/headerText.svg') no-repeat;
  background-size: 100% 100%; 
  margin-top: 1.5rem;
  }
}
.body{
  position:relative;
  background: url('./assets/cdz/bg.svg') no-repeat;
  background-size: 100% 100%; 
  width: 100vw;
  height: 100vh;
}
 .bg{
  width: 100%;
  position: absolute;
  top:0;
  left:0;
 }
 .content{
  display: flex;
  padding:0 2.5vw;
  gap: 2rem;  
  flex-direction: column;
  // margin-top: 2rem;
 }

.radio{
     position: absolute;
     top: 22.5rem;
     right: 6rem;
        // border: 1px solid rgba(49, 151, 246, 1);
        :deep(.ed-radio__label){
            color: rgba(25, 82, 140, 1);
            padding: 0rem 1rem;
            font-size: 1.6rem;
            box-sizing: border-box;
            border: 1px solid rgba(25, 82, 140, 1);
            border-radius: 10rem;

            
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            margin-right: 0;
            // border-left: 1px solid rgba(49, 151, 246, 1);
            height: 2.4rem;
            margin: 0 .6rem;
            box-sizing: border-box;

            &:first-child{
                // border-left: 0px solid rgba(49, 251, 251, 1);

            }
        }
        :deep(.is-checked){
          // background: rgba(42, 186, 255, 0.3);
            .ed-radio__label{
              border: 1px solid rgba(42, 148, 255, 1);
                color: rgba(42, 148, 255, 1);;

            }
        }
    }
    .isMobile{
      background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);
      .content{
        padding: 2rem;
        .con{
          flex-direction: column;
          align-items: center;
          :deep(.one-body){
            width: 100%;
          }
          :deep(.botList){
            height: 30vh !important;
          }
          :deep(.left){
            width: 100%;
          }
          :deep(.center){
            width: 100%;
            .centerbg{
              .item{

                &:nth-child(1){
                  top: 24rem;
                  left: 8rem;
                }
                &:nth-child(2){
                  top: 24rem;
                  left: 45rem;
                }
                &:nth-child(3){
                  top: 33rem;
                  left: 1rem;
                }
                &:nth-child(4){
                  top: 37rem;
                  left: 17.5rem;
                }
                &:nth-child(5){
                  top: 37rem;
                  left: 36.5rem;
                }
                &:nth-child(6){
                  top: 33rem;
                  left: 52.5rem;
                }
              }
            }
          }
          :deep(.right){
            width: 100%;
          }
        }

      }
    }


</style>