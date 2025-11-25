<template>
  <div class="body" v-if="loading" :class="{mobile:isMobile()}" >
     <div class="herder" v-if="!isMobile()">
        <div class="text">1895工抵货值-动态分析</div>
     </div> 

     <!-- <DateCom v-if="!isMobile()"/> -->
     <div class="content" >
      <div class="botton">
        <el-radio-group v-model="dateRatio" size="small" @change="change" class="radio">
      <el-radio-button label="0" >周</el-radio-button>
      <el-radio-button label="1">月</el-radio-button>
      <el-radio-button label="2" >年</el-radio-button>
      <el-radio-button label="3" >全部</el-radio-button>
    </el-radio-group>
   <div class="zdy">自定义：</div>
    <el-date-picker
        v-model="dateValue"
        type="daterange"
        range-separator="~"
        @change="changePicker"
        start-placeholder="开始时间"
        end-placeholder="结束时间"
        size="small" 
        class="picker"

      />
      </div>
  

         <One :date="dateDay" ></One>      
         <Two :date="dateDay" ></Two>   
         <Three :date="dateDay" ></Three>   
         <Four :date="dateDay" ></Four>   
     </div>
  
  </div>
</template>

<script setup>
// import DateCom from './component/xdd/date.vue'
import One from './component/gdzcdtfx/one.vue'
import Two from './component/gdzcdtfx/two.vue'
import Three from './component/gdzcdtfx/three.vue'
import Four from './component/gdzcdtfx/four.vue'
import router from '@/router'

import { isMobile} from '@/utils/utils'

import {ref,onMounted,watch} from 'vue'
import { getDataFilter } from '@/api/chart'
import { filterData,getWeekCurrentSub ,getMonthCurrentSub,getMonthCurrent,formatDate,getYearCurrent} from './utils'
import { shareProxy } from '../share/link/ShareProxy'

const currentDate = new Date();
const currentDay = currentDate.getDate();

const loading=ref(false)
let rqRatio=[]; 

const dateRatio=ref("0")
const dateDay=ref(null)
const change=(e)=>{
console.log(e)
 if(dateObjs[e]){
  dateValue.value=[new Date(dateObjs[e][0]+" 00:00:00"),new Date(dateObjs[e][1]+" 00:00:00")]

 }else{
  dateValue.value=''
 }

}

const weekDates=getWeekCurrentSub();
const monthDates =currentDay<8?getMonthCurrentSub():getMonthCurrent();
const yearDates =getYearCurrent();
const dateObjs=[weekDates,monthDates,yearDates]
console.log(dateObjs)
const dateValue=ref([new Date(weekDates[0]),new Date(weekDates[1])])
watch(()=>dateValue.value,()=>{
  console.log("immediate",dateValue.value)
  dateDay.value=[dateValue.value?dateValue.value[0].getTime():"",dateValue.value?dateValue.value[1].getTime():""]
  console.log("immediate")
},{immediate:true})
const changePicker=(e)=>{

  dateRatio.value=""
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
  
  document.title='1895工抵货值-动态分析'
  console.log("onMounted")

  if(isMobile()){
    let screenWidth = window.innerWidth;
    const s =screenWidth / 750; // 选择较小的比例，以防止超出视口
    // let  rootFontSize = 20 * s ;
    document.documentElement.style.fontSize =12 + 'px';
   let view= document.getElementById("viewport")
   view.content=`width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  }
    
  let dateD=new Date();
    const day11=dateD.getHours()<11;

    const currentDayOfWeek = dateD.getDay();

    const week2=currentDayOfWeek==1||currentDayOfWeek==2
    // 初始化页面时设置初始的根元素字体大小
    window.dispatchEvent(new Event('resize'));

    shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e=>{


  loading.value=true


})
window.addEventListener('popstate', (event) => {
      location.reload();
    })
})

</script>

<style lang="less">
.ed-loading-mask{
  background: rgba(0,0,0,0);
}
html,body,.body{
  background-color: white;
  // height: 100%;
}
@font-face {
  font-family:YouSheBiaoTiHei;
  src: url('./assets/YouSheBiaoTiHei-2.ttf');
}

</style>
<style lang="less" scoped>

html,body,.body{
  background-color: rgba(236, 238, 248, 1);
  // height: 100%;
}
.herder{
  width: 100%;
  height: 7.8rem;
  background: url('./assets/gdzcdtfx/header.svg') no-repeat;
  background-size: 100% 100%; 
  display: flex;
  justify-content: center;
  .text{
    width: 153.9rem;
  height: 7.3rem;
  // background: url('./assets/xdd/headerText.svg') no-repeat;
  background-size: 100% 100%; 
  // margin-top: 1.5rem;
  font-size: 4.2rem;
  // font-weight: bold;
  display: flex;
  align-items: center;
  justify-content: center;
  font-family: YouSheBiaoTiHei;
  color: white;
  font-family: YouSheBiaoTiHei;
  letter-spacing: .6rem;


  }
}
.body{
  position:relative;
  // background: url('./assets/xdd/bg.svg') no-repeat;
  background-size: 100% 100%; 
  width: 100vw;
  height: auto
}
 .bg{
  width: 100%;
  position: absolute;
  top:0;
  left:0;
 }
 .content{
  display: flex;
  padding:0 3rem;
  gap: 1rem;  
  flex-direction: column;
  // margin-top: 2rem;
  .zdy{
    font-size: 12px;
    line-height: 24px;
  }
  .botton{
    display: flex;
    margin-left: auto;
    // margin-top: 1rem;
    position: absolute;
    right:2rem;
    top:4rem;
    :deep(.ed-date-editor){
      // margin-left: 1rem;
      width: 25rem;

    }

  }
 }

.radio{
  margin-left: auto;
  margin-right: 1rem;
    //  position: absolute;
    //  top: 3rem;
    //  left: 3rem;
        // border: 1px solid rgba(49, 151, 246, 1);
        :deep(.ed-radio__label){
            color: rgba(42, 186, 255, 1);
            padding:  1rem;
            font-size: 1.6rem;
            box-sizing: border-box;
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            margin-right: 0;
            // border-left: 1px solid rgba(49, 151, 246, 1);
            height: 3rem;
            margin: 0 .6rem;
            box-sizing: border-box;
            background: url(./assets/xdd/radio.svg) no-repeat;
            background-size:100% 100% ;

            &:first-child{
                // border-left: 0px solid rgba(49, 251, 251, 1);

            }
        }
        :deep(.is-checked){
          // background: rgba(42, 186, 255, 0.3);
          // border: 1px solid rgba(42, 186, 255, 1);
          background: url(./assets/xdd/radio_checked.svg) no-repeat;
          background-size:100% 100% ;
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
        }
    }
    .mobile{
      .botton{
        position: absolute;
        top:2.5rem;
      }
  .content {
    padding:  2rem;
    // margin-top: 2rem;
    padding-bottom: 5rem;

    :deep(.con){
  
    flex-direction: column;
    .con-con{
      flex-direction: column;
      height: auto;
      gap:1rem;
      .right{
        height: 100%;
        .chart{
          position: relative;
        }
      }
  
      .left,.right,.center{
        width: 100%;
        height: auto;
        flex-direction: column;
      }
      .text-body{
        flex-direction: column;
        height: auto;
        gap: 1rem;

        .text-con{
          width: 100%;
        }
      }
      .center{
        flex-direction: column;
        gap: 1rem;
        .left{
          height: 18vh;
        }
      }
    }

  }
}
}
</style>