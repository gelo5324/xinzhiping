<template>
  <div class="body" v-if="loading" :class="{mobile:isMobile()}" >
     <div class="herder" v-if="!isMobile()">
        <div class="text"></div>
     </div>
     <div class="datecon">
      <el-radio-group v-model="dateRatio" @change="dateChange" class="radio radioTop" >
                        <!-- <el-radio  label="日">日</el-radio> -->
                        <el-radio label="周">本周</el-radio>
                        <!-- <el-radio  label="月">月</el-radio> -->
                    </el-radio-group>
                    <div class="time">时间筛选：</div>   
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

     <DateCom v-if="!isMobile()"/>
     <div class="content" >
         <One :date="dateDay" ></One>      
         <Two :date="dateDay" ></Two>   
     </div>
  
  </div>
</template>

<script setup>
import DateCom from './component/xdd/date.vue'
import One from './component/xdd/one.vue'
import Two from './component/xdd/two.vue'
import riqi  from "./json/xdd/riqi.json";
import router from '@/router'

import { isMobile} from '@/utils/utils'

import {ref,onMounted,watch} from 'vue'
import { getDataFilter } from '@/api/chart'
import { filterData,formatDate } from './utils'
import { shareProxy } from '../share/link/ShareProxy'
const loading=ref(false)

const dateDay=ref({});
let rqRatio=[]; 

const dateRatio=ref("周")

const dateValue=ref([])



const dateChange=(date)=>{
  console.log(date)
  dateDay.value=rqRatio.find(e=>e.v3==date)
  dateValue.value=[new Date(dateDay.value.v1),new Date(dateDay.value.v2)]

  console.log(dateDay)
}

const changePicker=(e)=>{

  dateRatio.value=""
console.log(dateValue)
 dateDay.value={v1:formatDate(dateValue.value[0]),v2:formatDate(dateValue.value[1])}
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
  document.title='鑫多多'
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
      v1: 'start_day',
      v2: 'end_day',
      v3: 'date',
      v4: 'dateType',

    },
    res
  )
  // if(day11){
  //  let rq= rqRatio.find(e=>e.v3=='日')
  //  rq.v1=getDateCurrentSub(2);
  //  rq.v2=getDateCurrentSub(2);
  //  rq.v5=getDateCurrentSub(3);
  //  rq.v6=getDateCurrentSub(3);
  // }
  // if(week2&&day11){
  //   let rq= rqRatio.find(e=>e.v3=='周')
  //   let arr= getWeekCurrentSub();
  //   rq.v1=arr[0];
  //   rq.v2=arr[1];
  //   rq.v5=arr[2];
  //   rq.v6=arr[3];
  // }
 

    dateDay.value=rqRatio.find(e=>e.v3=='周')
    dateValue.value=[new Date(dateDay.value.v1),new Date(dateDay.value.v2)]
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
  height: 7.3rem;
  // background: url('./assets/xdd/header.svg') no-repeat;
  // background-size: top; 
  display: flex;
  justify-content: center;
  .text{
    width: 153.9rem;
  height: 7.3rem;
  background: url('./assets/xdd/headerText.svg') no-repeat;
  background-size: 100% 100%; 
  // margin-top: 1.5rem;
  }
}
.body{
  position:relative;
  background: url('./assets/xdd/bg.svg') no-repeat;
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
  padding:0 1vw;
  gap: 2vh;  
  flex-direction: column;
  margin-top: 2rem;
 }

.radio{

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
    .datecon{
      .time{
        color: white;
        font-size: 12px;
        min-width: 60px;
        margin-left: 1rem;
      }
      position: absolute;
     top: 3rem;
     left: 3rem;
      display: flex;
      align-items: center;
      width: 42rem;
      :deep(.ed-date-editor){
        // :deep(.ed-input__wrapper){
        //     .ed-input__inner{
        //         color: white;
        //     }
        // width: 5vw;

        .ed-range-input{
                            color: white;

        }
        // margin-left: 2rem;
     
        // height: 26px;

            box-shadow:none !important;
            border: 1px solid rgba(10, 69, 158, 1);
            background: rgba(14, 31, 65, 0.8);
        // }
        
    }
    }
    .mobile{
      padding-top: 5rem;
      background: none;
      // .datecon{

      // }
      .datecon{
        position: absolute;
        top: 2rem;
        left:2rem;
        // left: auto;
        z-index: 1;
      }
  .content {
    padding: 0 2rem;
    margin-top: 2rem;
    padding-bottom: 5rem;

 :deep(.con){
  
  gap: 2rem;
    flex-direction: column;
    .left,.center,.right{
      width:calc(100%);
      background: url('./assets/xdd/itemBg.png') no-repeat;
      background-size: 100% 100%;
      height: 36vh;
      .fill{
        gap: 1rem;
        .item{
          width:20rem ;
        }
      }
    }
    .left{
      height: 44vh;

    }
    .center{
      height: 44vh;

      .fill{

      }
      .chart{
        margin-top: 1rem;

      }
    }
    .right{
      // height: 34vh;

      .ly-body{
        margin-top: 2rem;
        background: url(./assets/xdd/rect1.png) no-repeat;
         background-size: 100% 100%;
      }
    }
    &:nth-child(2){
      .center{
        .chart{
          height: 32vh;

        }
      }
    }
  }
}
}
</style>