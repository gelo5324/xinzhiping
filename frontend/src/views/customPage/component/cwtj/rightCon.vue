<template>
  <div class="rightCon">
       <Title  text="按权益"></Title>
       <div class="quanyi" v-loading="loadingArr[0]">

           <div class="quanyi-left">
                   <div class="text">
                         <div class="value">{{Math.round(cq.cql*100)}}<span>%</span></div>
                         <div class="name">非产权率</div>
                   </div>
           </div>
           <div class="quanyi-right">
                    <div class="item">
                        <div class="text">非产权</div>
                        <div class="vakye">{{parseFloat(cq.fcq)}}<span>个</span></div>
                        <div class="line"></div>
                    </div>
                    <div class="item">
                        <div class="text">产权</div>
                        <div class="vakye">{{parseFloat(cq.cq)}}<span>个</span></div>
                        <div class="line"></div>
                    </div>
           </div>
      </div>
         <Title  text="按项目" style="margin-top: 1rem" ></Title>
         <div class="top" v-loading="loadingArr[1]">
      <el-scrollbar class="scrollbar">
         <div class="item" v-for="(item,index) in list " :key="index">
             <div  :class="index>2?'icon':'icon'+(index+1)">{{ (index+1) }}
             </div>
             <el-tooltip :content="item.text">
              
             <div class="text">{{ item.text }}</div>
            </el-tooltip>

             <div class="line">
                <div class="linebase" :style="{width:item.rote}"></div>
             </div>
             <div class="num">{{ item.num }}个</div>

         </div>
        </el-scrollbar>
     </div>
           
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import Title  from "./title.vue";
import { isMobile} from '@/utils/utils'

import right1  from "../../json/cwtj/right1.json";
import right2  from "../../json/cwtj/right2.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'

import { occupationalDistributionInfo ,carPurchaseInfo,raisePetsInfo} from '@/api/custom/khhx'

const loadingArr=reactive([true,true,true])

const cq=ref({cql:"0",cq:"0",fcq:'0'})

const list=ref([
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
])

getDataFilter(right1).then(res=>{
    console.log(res)
    loadingArr[0]=false
    let dataObj= filterData({
      cql:"非产权率",
      cq:"产权",
      fcq:"非产权"

    },res)[0]
    cq.value=dataObj

})

getDataFilter(right2).then(res=>{
    console.log(res)
    loadingArr[1]=false
    let dataObj= filterData({
      text:"项目",
      num:"数量"

    },res)
    dataObj.forEach(e=>{
      e.num=parseFloat(e.num)||0
    })
    dataObj.sort((a,b)=>b.num-a.num)
    dataObj.forEach(e=>{
      e.rote=e.num/dataObj[0].num*100+"%"
    })
    list.value=dataObj

})

onMounted(async () => {

})
</script>

<style lang="less" scoped>
.rightCon {
  width: 23vw;
  display: flex;
  flex-direction: column;
  color: white;
  flex-shrink: 0;
  .quanyi{
    height: 31rem;
    box-shadow: 0px 1px 0px 0px rgb(38, 160, 242);
    background: radial-gradient(31.00% 2.00% at 50% 100%,rgba(39, 115, 255, 0.5),rgba(39, 115, 255, 0) 100%),radial-gradient(43.00% 4.00% at 50% 100%,rgba(39, 115, 255, 0.2),rgba(39, 115, 255, 0) 100%),radial-gradient(75.00% 16.00% at 50% 100%,rgba(39, 115, 255, 0.1),rgba(39, 115, 255, 0) 100%),linear-gradient(180.00deg, rgba(7, 27, 67, 0.1),rgba(13, 46, 89, 0.2) 100%);
    padding: 2.5rem;
    display: flex;
    justify-content: space-between;
    .quanyi-left{
      width: 18.9rem;
      height: 23.6rem;
      background: url("../../assets/cwtj/righttop.png") no-repeat;
      background-size: 100% 100%;
      display: flex;
      align-items: center;
      justify-content: center;
      .text{
        display: flex;
        align-items: center;
        flex-direction: column;
        margin-right:3rem;
        .value{
          color: rgb(255, 255, 255);
          font-family: DIN Alternate;
          font-size: 4.8rem;
          font-weight: 700;
          letter-spacing: 0px;
          span{
            color: rgb(255, 255, 255);
            font-family: PingFang SC;
            font-size: 1.6rem;
        
          }
          .name{
            color: rgb(187, 222, 255);
              font-family: PingFang SC;
              font-size: 2rem;
              font-weight: 500;
              letter-spacing: 0px;
          
          }
        }
      }
    }
    .quanyi-right{
      display: flex;
      flex-direction: column;
      margin-right: 1cm;
      justify-content: center;
      .item{
        display: flex;
        flex-direction: column;
        justify-content: center;
        .text{
          color: rgb(255, 255, 255);
          font-family: PingFang SC;
          font-size: 1.6rem;
          font-weight: 500;
        }
        .vakye{
          color: rgb(40, 190, 255);
          font-family: DIN Alternate;
          font-size: 3.4rem;
          font-weight: 700;
          span{
            font-size: 1.6rem;

          }

        }
        .line{
          width: 14.3rem;
          height: 1px;
          background: url("../../assets/cwtj/line.svg") no-repeat;
          background-size: 100% 100%;
        }
      }
    }
  }
  .top{
    width: 100%;
    height: 49vh;
    box-shadow: 0px 1px 0px 0px rgb(38, 160, 242);
    background: radial-gradient(31.00% 2.00% at 50% 100%,rgba(39, 115, 255, 0.5),rgba(39, 115, 255, 0) 100%),radial-gradient(43.00% 4.00% at 50% 100%,rgba(39, 115, 255, 0.2),rgba(39, 115, 255, 0) 100%),radial-gradient(75.00% 16.00% at 50% 100%,rgba(39, 115, 255, 0.1),rgba(39, 115, 255, 0) 100%),linear-gradient(180.00deg, rgba(7, 27, 67, 0.1),rgba(13, 46, 89, 0.2) 100%);
    padding: 1.5rem;
    .item{
      display: flex;
      align-items: center;
      justify-content: space-between;
      margin-bottom: 2.5rem;

      .icon{
        min-width:2rem;
        height:2rem;
        padding: 0 .1rem;
        border-radius: .4rem;


        background: rgb(47, 148, 255);
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 1.6rem;
      }
      .icon1{
        min-width:2rem;
        height:2rem;
        padding: 0 .1rem;
        border-radius: .4rem;
        background: rgb(255, 99, 99);
                display: flex;
        align-items: center;
        justify-content: center;
        font-size: 1.6rem;
      }
      .icon2{
        min-width:2rem;
        height:2rem;
        padding: 0 .1rem;
        border-radius: .4rem;

        background: rgb(255, 137, 40);      
          display: flex;
        align-items: center;
        justify-content: center;
        font-size: 1.6rem;
      }
      .icon3{
        min-width:2rem;
        height:2rem;
        padding: 0 .1rem;
        border-radius: .4rem;
        background: rgb(229, 190, 42);
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 1.6rem;
      }
      .text{
        color: rgb(255, 255, 255);
        font-family: 思源黑体;
        font-size: 1.4rem;
        font-weight: 500;
        letter-spacing: 0%;
        text-align: left;
        width: 13rem;
        white-space: nowrap; /* 禁止换行 */
        overflow: hidden; /* 隐藏溢出内容 */
        text-overflow: ellipsis; /* 在溢出时显示省略号 */

        margin-left: .5rem;
      }
      .line{
        // width: 100%;
        width: 14vw;
        height: .8rem;
        border-radius: 1rem;
        background: rgba(255, 255, 255, 0.1);
      }
      .linebase{
          width: 100%;
          height: 100%;
          border-radius: 1rem;

background: linear-gradient(117.03deg, rgba(0, 255, 246, 0.8) 50.128%,rgba(40, 190, 255, 0.8) 101.393%);      }
      .num{
        color: rgb(255, 255, 255);
        font-family: PingFang SC;
        font-size: 1.4rem;
        font-weight: 500;
        letter-spacing: 0%;
        text-align: left;
        min-width: 5rem;
        margin-left: .5rem;

      }
    }
  }
}
</style>
