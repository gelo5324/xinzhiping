<template>
  <div class="body" v-if="loading" :class="{mobile:isMobile()}" >
     <div class="herder" v-if="!isMobile()">
        <div class="text"></div>
     </div>
     <DateCom v-if="!isMobile()"/>
     <div class="content" >
         <One :date="dateDay"  @dateChange="dateChange"></One>      
         <Two :date="dateDay" ></Two>   
         <three :date="dateDay" ></three>   
     </div>
  
  </div>
</template>

<script setup>
import DateCom from './component/xzt/date.vue'
import One from './component/xzt/one.vue'
import Two from './component/xzt/two.vue'
import Three from './component/xzt/three.vue'
import riqi  from "./json/xsj/riqi.json";
import router from '@/router'

import { isMobile} from '@/utils/utils'

import {ref,onMounted,watch} from 'vue'
import { getDataFilter } from '@/api/chart'
import { filterData } from './utils'
import { shareProxy } from '../share/link/ShareProxy'
const loading=ref(false)

const dateDay=ref({});
let rqRatio=[]; 






const dateChange=(date)=>{
  console.log(date)
  dateDay.value=rqRatio.find(e=>e.v3==date)

  console.log(dateDay)
}
window.addEventListener('resize', () => {
  if(isMobile())return;
  let screenWidth = window.innerWidth;
  let screenHeight = window.innerHeight;
  const s = Math.min(screenWidth / 1920, screenHeight / 1080); // 选择较小的比例，以防止超出视口
   let  rootFontSize = 10 * s ;
  document.documentElement.style.fontSize = rootFontSize + 'px';
});

const  getDateCurrentSub=(sq)=>{
    const currentDate = new Date();

    const currentDay = currentDate.getDate();

    const previousDate = new Date(currentDate.getFullYear(), currentDate.getMonth(), currentDay - sq);

    const year = previousDate.getFullYear();
    const month = String(previousDate.getMonth() + 1).padStart(2, '0');
    const day = String(previousDate.getDate()).padStart(2, '0');

    const formattedPreviousDate = `${year}-${month}-${day}`;
     
    return formattedPreviousDate
}
const  getWeekCurrentSub=()=>{
      // 获取当前日期
const currentDate = new Date();

// 获取当前日期是星期几（0表示星期日，1表示星期一，以此类推）
const currentDayOfWeek = currentDate.getDay();

// 格式化日期为常用格式（年-月-日）
const formatDate = (date) => {
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
};

// 计算上一周的开始日期（周一）
const startOfLastWeek = new Date(currentDate.getTime() - ((currentDayOfWeek === 0? 6 : currentDayOfWeek - 1) + 7) * 24 * 60 * 60 * 1000);
// 计算上一周的结束日期（周日）
const endOfLastWeek = new Date(currentDate.getTime() - ((currentDayOfWeek === 0? 0 : currentDayOfWeek )) * 24 * 60 * 60 * 1000);

// 计算上上周的开始日期（周一）
const startOfTwoWeeksAgo = new Date(currentDate.getTime() - ((currentDayOfWeek === 0? 6 : currentDayOfWeek - 1) + 14) * 24 * 60 * 60 * 1000);
// 计算上上周的结束日期（周日）
const endOfTwoWeeksAgo = new Date(currentDate.getTime() - ((currentDayOfWeek === 0? 0 : currentDayOfWeek ) + 7) * 24 * 60 * 60 * 1000);

const startOfLastWeekFormatted = formatDate(startOfLastWeek);
const endOfLastWeekFormatted = formatDate(endOfLastWeek);
const startOfTwoWeeksAgoFormatted = formatDate(startOfTwoWeeksAgo);
const endOfTwoWeeksAgoFormatted = formatDate(endOfTwoWeeksAgo);

console.log("上一周的开始日期（周一）是：", startOfLastWeekFormatted);
console.log("上一周的结束日期（周日）是：", endOfLastWeekFormatted);
console.log("上上周的开始日期（周一）是：", startOfTwoWeeksAgoFormatted);
console.log("上上周的结束日期（周日）是：", endOfTwoWeeksAgoFormatted);


 
        return [startOfLastWeekFormatted,endOfLastWeekFormatted,startOfTwoWeeksAgoFormatted,endOfTwoWeeksAgoFormatted]
}
onMounted(async ()=>{
  document.title='鑫智停'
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

  getDataFilter(riqi).then(res=>{
  console.log(res)
rqRatio= filterData(
  {
      v1: 'start_day_count',
      v2: 'end_day_count',
      v3: 'date_count',
      v4: 'dateTypeCoun',
      v5: 'start_last_count',
      v6: 'end_last_count'
    },
    res
  )
  if(day11){
   let rq= rqRatio.find(e=>e.v3=='日')
   rq.v1=getDateCurrentSub(2);
   rq.v2=getDateCurrentSub(2);
   rq.v5=getDateCurrentSub(3);
   rq.v6=getDateCurrentSub(3);
  }else{
    let rq= rqRatio.find(e=>e.v3=='日')
    rq.v1=getDateCurrentSub(1);
   rq.v2=getDateCurrentSub(1);
   rq.v5=getDateCurrentSub(2);
   rq.v6=getDateCurrentSub(2);
  }
  if(currentDayOfWeek==1||(week2&&day11)){
    console.log(currentDayOfWeek,(week2&&day11))
    let rq= rqRatio.find(e=>e.v3=='周')
    let arr= getWeekCurrentSub();
    rq.v1=arr[0];
    rq.v2=arr[1];
    rq.v5=arr[2];
    rq.v6=arr[3];
  }
 

    dateDay.value=rqRatio.find(e=>e.v3=='日')
    
    console.log(rqRatio)
  })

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
    border: 1px solid #2CDFE8 !important;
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
    color: rgba(25, 254, 254, 1);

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
  height: 12.3rem;
  background: url('./assets/xzt/header.svg') no-repeat;
  background-size: 100% 100%; 
  display: flex;
  justify-content: center;
  .text{
    width: 33.2rem;
  height: 3.6rem;
  background: url('./assets/xzt/headerText.svg') no-repeat;
  background-size: 100% 100%; 
  margin-top: 1.5rem;
  }
}
.body{
  position:relative;
  background: url('./assets/xzt/bg.svg') no-repeat;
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
  padding:0 3rem;
  margin-top: -2rem;
  gap: 3rem;  
  flex-direction: column;
 }
.mobile{
  background: #001325;
  height:100%;
  .content{

  
  padding:30px;
  margin-top: 0rem;
  :deep(.one){
    .day11{
      top:90px;
      left: 3rem;
      right: auto;
    }
    .radio{
      top: 2.6rem;
      right: 1rem;
    }
    .card-body{
      padding: 0;
      flex-wrap: wrap;
      gap:20px;
      margin-top:30px;
   
      .card-title{
        font-size: 2rem;
        span{
          font-size: 1rem;
        }
      }
      .card-item{
        width: 268px;
        margin-top: 0;
        .niandu{
          gap: 5px;
          padding: 0 10px;
      //     margin-top: 20px;
      //     .num{
      //       font-size: 28px;
      //     }
      //     .text{
      //       font-size: 14px;
      //     }
      //     .chart{
      //       margin-top: -50px;
      //     }
        }
      }
      .item2,.item3,.item5{
        width: 400px;
            background: url('./assets/xzt/rectmobile.svg') no-repeat;
            background-size: 100% 100%;
      }
    
    }
 
  }
  :deep(.two){
    flex-direction: column;
    .left{
      width: 100%;
    
    }
    .right{
      width: 100%;
      position: relative;
      .select{
        top: 1rem;
      }
      .con{
        padding: 1.5rem;
        .con-top{
          gap: 10px;
          .item{
            width: 160px;
            background: url('./assets/xzt/rect.png') no-repeat;
            background-size: 100% 100%;
          }
        }
        .con-down{
          flex-wrap: wrap;
          gap: 40px;
          padding-bottom: 20px;
          .item{
            width: 300px;
          }
          .item3{
            width: 100%;
          }
       
        }
      }
      .tips{
        margin-left: 35rem;
      }
    }
  }
  :deep(.three){
    margin-top: 0;
    flex-direction: column;
    .left,.right{
      width: 100%;
    }

  }
 }
}

</style>