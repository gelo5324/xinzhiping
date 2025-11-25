<template>
  <div class="body" v-if="loading" :class="{mobile:isMobile()}" >
     <div class="herder" v-if="!isMobile()">
        <div class="text"></div>
     </div>
     <el-select
            v-model="selectDate"
            placeholder="全部"
            size="small"
            class="select"
            @change="changeDateSelect"
          >
            <el-option
              v-for="item in optionsDate"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
          <el-select
            v-model="selectM"
            placeholder="全部"
            size="small"
            class="select selectM"
            @change="changeMSelect"
          >
            <el-option
              v-for="item in optionsM"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
     <DateCom v-if="!isMobile()"/>
     <div class="content" >
         <One :date="selectDate" :dateM="selectM"></One>      
         <Two :date="selectDate" :dateM="selectM"></Two>   
         <Three :date="selectDate" :dateM="selectM"></Three>   
     </div>
  
  </div>
</template>

<script setup>
import DateCom from './component/tfzx/date.vue'
import One from './component/tfzx/one.vue'
import Two from './component/tfzx/two.vue'
import Three from './component/tfzx/three.vue'
import riqi  from "./json/xsj/riqi.json";
import router from '@/router'

import { isMobile} from '@/utils/utils'

import {ref,onMounted,watch} from 'vue'
import { getDataFilter } from '@/api/chart'
import { filterData } from './utils'
import { shareProxy } from '../share/link/ShareProxy'
const loading=ref(false)

const selectDate=ref("");

const changeDateSelect=(e)=>{
    console.log(e)
}
const optionsDate=ref([
  {value:"2023年",label:"2023年"},
  {value:"2024年",label:"2024年"}
])
const selectM=ref("");

const changeMSelect=(e)=>{
    console.log(e)
}
const optionsM=ref([
  {value:"M1",label:"M1"},
  {value:"M2",label:"M2"}
])


window.addEventListener('resize', () => {
  if(isMobile())return;
  let screenWidth = window.innerWidth;
  let screenHeight = window.innerHeight;
  const s = Math.min(screenWidth / 1920, screenHeight / 1080); // 选择较小的比例，以防止超出视口
   let  rootFontSize = 10 * s ;
  document.documentElement.style.fontSize = rootFontSize + 'px';
});

onMounted(async ()=>{
  document.title='投发中心'
  console.log("onMounted")
  selectDate.value=optionsDate.value[0].value;
  selectM.value=optionsM.value[0].value;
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
  width: 90%;
  height: 10rem;
  background: url('./assets/tfzx/header.svg') no-repeat;
  background-size: 100% 100%; 
  display: flex;
  justify-content: center;
  margin-left: 5%;
  .text{
    width: 35.1rem;
  height: 4.58rem;
  background: url('./assets/tfzx/headerText.svg') no-repeat;
  background-size: 100% 100%; 
  margin-top: 1.5rem;
  }
}
.body{
  position:relative;
  background: url('./assets/tfzx/bg.svg') no-repeat;
  background-size: 100% 100%; 
  width: 100vw;
  height: 100vh;
  font-size: 1.2rem;
  color: white;
}
 .bg{
  width: 100%;
  position: absolute;
  top:0;
  left:0;
 }
 .content{
  display: flex;
  padding:0 2rem;
  gap: 2rem;  
  flex-direction: column;
  // margin-top: 3vh;
 }
 .select{
        position: absolute;
        top: 3rem;
        left: 2rem;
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
            box-shadow: none;
            border:none;
            background:url(./assets/tfzx/select.svg) no-repeat;
            background-size: 100% 100%;
            font-size: 1.4rem;
            padding: 0 .8rem;
            margin: 0;
            .ed-select__caret{
              color: rgba(63, 132, 255, 1) !important;
            }
        }
        
    }
    .selectM{
        position: absolute;
        top: 3rem;
        left: 14rem;
    }

 
    .mobile{
      background: none;
      padding-top:1rem;
      
      .select{
        left: 2rem;
      }
      .selectM{
        left: 13rem;

      }
      .radio{
        position: absolute;
        top: 2rem;
        right:3rem;
        left: auto;
        z-index: 1;
      }
  .content {
    padding: 0 2rem;
    margin-top: 5rem;
    padding-bottom: 5rem;
    gap: 2rem;
      :deep(.con){
        
        gap: 2rem;
          flex-direction: column;
          .left,.center,.right{
            width:calc(100%);
            // background: url('./assets/xcd/itemBg.png') no-repeat;
            // background-size: 100% 100%;
          }
          .left{
            height: auto;
            padding-bottom: 3rem;
            .item-body{
              flex-direction: column;
              // flex-wrap: wrap;
              gap:0;
              .oneItem{
                height: 8vh;
                width: 100%;
                gap:5rem;
                flex-direction: row;
              }
            }
          }
          .center{
            .kehuxm{
              width: auto;
              height: auto;
              background: url('./assets/tfzx/img1.png') no-repeat;
              background-size: 100% 100%;
              .jiaofu{
                font-size: 1rem;
              }
              flex-shrink: 0;
            }
            .center-body{
              margin:0 2rem ;
            }
          }
          .con-body{
            flex-direction: column;
            .left{
              flex-direction: column;
              .c{
                flex-direction: column;
                .line{
                  width: calc(100% - 2rem);
                  height: 2px;
                  background: linear-gradient(90deg, rgba(16, 35, 69, 0.05) 0%, #214382 47.34%, rgba(33, 67, 130, 0) 98.2%);
                }

              }
              .twoItem{
                width: 95%;
              }

            }
            .right{
              width: calc(100% - 2rem);
              padding-bottom:2rem ;
            }
          }
          &:nth-child(3){
            gap: 0rem;
            height: 38vh;
          }
        }
}
}
</style>