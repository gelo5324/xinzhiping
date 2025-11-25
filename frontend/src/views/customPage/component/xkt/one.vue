<template>
        <div class="con">
            <div class="left">
                <Title text="业绩指标"></Title>
                <div class="item-body">
                     <OneItem  v-for="(item,index) in topObj" :key="index" :obj="item"  v-loading="loadingArr[index]"></OneItem>
                </div>
            </div>
            <div class="center">
                <Title text="在服客户"></Title>
                <div class="center-body">
                  <div class="kehuxm"  v-loading="loadingArr[3]">
                       <div class="name">客户/项目</div>
                       <div class="value">{{ centerData1.value }}</div>
                       <div class="jiaofu">
                        <div class="jf">交付中<span>{{centerData1.jf}}</span></div>
                        <div class="jf">总金额<span>{{centerData1.je}}</span></div>
                       </div>
                  </div>
                  <div class="kehuxm-right"  v-loading="loadingArr[4]">
                    <div class="item" v-for="(item,index) in centerData" :key="index">
                           <div class="value">{{ item.value }}<span v-if="item.num">{{ item.num }}</span></div>
                           <div class="name">{{ item.name }}</div>
                    </div>
                  </div>
                </div>
            </div>
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import OneItem from "./oneItem.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth} from '../../utils'
import one1  from "../../json/xkt/one1.json";
import one2  from "../../json/xkt/one2.json";
import one3  from "../../json/xkt/one3.json";
import one4  from "../../json/xkt/one4.json";
import one5  from "../../json/xkt/one5.json";
import one6  from "../../json/xkt/one6.json";
import one7  from "../../json/xkt/one7.json";
import one8  from "../../json/xkt/one8.json";
import one9  from "../../json/xkt/one9.json";
import one10  from "../../json/xkt/one10.json";
import one11  from "../../json/xkt/one11.json";
import tianbao1  from "../../json/xkt/tianbao1.json";
import { isMobile} from '@/utils/utils'

const props=defineProps({
    date:Object,
    dateM:Object
})
const loadingArr=reactive([true,true,true,true,true])
const centerData1=reactive(
  {value:"0/0",jf:0,je:0}
)

const centerData=reactive([
  {name:"MMR(万)",value:0},
  {name:"ARR(万)",value:0},
  {name:"CLV(万)",value:0},
  // {name:"客户流失率",value:"12%",num:"(9/33)"},
  {name:"客户流失率",value:"0%"},
])
const topObj=reactive([
  {name:"签约",hb:0,ys:0,sj:0,ysb:0},
  {name:"收入",hb:0,ys:0,sj:0,ysb:0},
  {name:"回款",hb:0,ys:0,sj:0,ysb:0},

])

const getData=()=>{
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})

  const lastDay=getLastDayOfMonth(props.date,props.dateM)


  one1.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  one1.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one2.chartExtRequest.filter[0].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one3.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  one3.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one4.chartExtRequest.filter[0].value=[`${props.date}-${props.dateM}-${lastDay}`]
  one4.chartExtRequest.filter[1].value=[props.date]

  one5.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  one5.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one6.chartExtRequest.filter[0].value=[`${props.date}-${props.dateM}-${lastDay}`]

   getDataFilter(one1).then(res=>{
      let dataObj= filterData({
            name:"name",
              ys:"预算",
              sj:"实际",
              ysb:"预实比",

        },res)[0]
        getDataFilter(one2).then(res=>{
          let dataObj2= filterData({
               hb:"环比",
            },res)[0]
            topObj[0].ys=dataObj.ys||('0万')
            topObj[0].sj=dataObj.sj||('0万')
            topObj[0].hb=Math.round(dataObj2.hb*100)
            topObj[0].ysb=Math.round(dataObj.ysb*100)
            loadingArr[0]=false;

      })
   })

   getDataFilter(one3).then(res=>{
      let dataObj= filterData({
            name:"name",
              ys:"预算",
              sj:"实际",
              ysb:"预实比",

        },res)[0]
        getDataFilter(one4).then(res=>{
          let dataObj2= filterData({
               hb:"环比",
            },res)[0]
            topObj[1].ys=dataObj.ys||('0万')
            topObj[1].sj=dataObj.sj||('0万')
            topObj[1].hb=Math.round(dataObj2.hb*100)
            topObj[1].ysb=Math.round(dataObj.ysb*100)
            loadingArr[1]=false;

      })
   })
   
   getDataFilter(one5).then(res=>{
      let dataObj= filterData({
            name:"name",
              ys:"money_pre",
              sj:"money_real",
              ysb:"rate",
  
        },res)[0]
        getDataFilter(one6).then(res=>{
          let dataObj2= filterData({
               hb:"环比",
            },res)[0]
            topObj[2].ys=dataObj.ys||('0万')
            topObj[2].sj=dataObj.sj||('0万')
            topObj[2].hb=Math.round(dataObj2.hb*100)
            topObj[2].ysb=Math.round(dataObj.ysb*100)
            loadingArr[2]=false;

      })
   })
   getDataFilter(tianbao1).then(res=>{
      let dataObj= filterData({
          xmsl: "在服项目总数",
          khsl:"在服客户总数"
        },res)[0]
        getDataFilter(one8).then(res=>{
          let dataObj2= filterData({
              xms: "项目数",
              je:"金额"
            },res)[0]
            centerData1.value=dataObj.khsl+"/"+dataObj.xmsl
            centerData1.jf=dataObj2.xms
            centerData1.je=dataObj2.je
   
            loadingArr[3]=false;

      })
   })
   getDataFilter(one9).then(res=>{
      let dataObj= filterData({
            arr:"ARR",
            mrr:"MRR"
        },res)[0]
        getDataFilter(one10).then(res=>{
          let dataObj2= filterData({
              clv: "clv",
            },res)[0]
            getDataFilter(one11).then(res=>{
              let dataObj3= filterData({
                  lsl: "流失率",
                },res)[0]

                centerData[0].value=dataObj.mrr
                centerData[1].value=dataObj.arr
                centerData[2].value=dataObj2.clv
                centerData[3].value=dataObj3.lsl
      
                loadingArr[4]=false;
          })

      })
   })

}
watch(()=>props.date,async (find)=>{
    console.log("onedate",find)
  getData()
},{immediate:true})
watch(()=>props.dateM,async (find)=>{
    console.log("onedateM",find)
    getData()

})
</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 1vw;
    .left,.center,.right{
      background: linear-gradient(0deg, rgba(0, 50, 123, 0.238) 10.46%, rgba(47, 61, 82, 0.0619346) 100%);
      box-shadow: 0px 5px 20px 0.5px rgba(43, 46, 52, 0.56) inset;
      border: 1px solid rgba(72, 189, 255, 0.7);
      border-radius: .6rem;
    }
    .left{
      width:63.9vw;
      height: 19vh;
      .item-body{
        display: flex;
        margin: 0rem 2rem;
        & > div:not(:last-child) {
          margin-right: 2rem;
        }
      }
    }
    .kehuxm{

          display: flex;
          flex-direction: column;
          width: min-21.1rem;
          height: 12.5rem;
          background: url('../../assets/fdc/img1.svg') no-repeat;
          background-size: 100% 100%;
          align-items: center;
          padding: 1rem;
          .name{
            font-size: 1.6rem;
            font-weight: 500;
          }
          .value{
            margin-top: .5rem;
            font-size: 4.2rem;
            color: rgba(59, 250, 252, 1);

          }
          .jiaofu{
            display: flex;
            width: 100%;
            height: 2.6rem;
            border-radius: 10rem;
            border: 1px solid rgba(0, 50, 123, 1);
            align-items: center;
            justify-content: space-between;
            padding: 0 2rem;
            gap:1rem;
            .jf{
              color: rgba(106, 171, 248, 1);
              span{
                margin-left:1rem;
                color: white;
              }
            }

            
          }
          
        }
    .center{
      width:32vw;
      height: 19vh;
      .center-body{
        display: flex;
        justify-content: space-between;
        margin:0 2rem;
        
        .kehuxm-right{
          display: grid;
          grid-template-columns: repeat(2, 1fr); /* 定义两列，每列宽度相等 */
          // grid-gap: rem; 
          .item{
            width: 14rem;
            height: 6rem;
       
            display: flex;
            align-items: center;
            flex-direction: column;
            .value{
              font-size: 2rem;
              margin-top: .4rem;
              span{
                font-size: 1.2rem;

              }

            }
            
            &:nth-child(1){
              color: rgba(211, 49, 252, 1);
              background: url('../../assets/fdc/rect1.svg')no-repeat;
              background-size:100% 100%;
            }
            &:nth-child(2){
              color:rgba(0, 133, 252, 1);
              background: url('../../assets/fdc/rect2.svg')no-repeat;
              background-size:100% 100%;
            }
            &:nth-child(3){
              color:rgba(65, 205, 238, 1);
              background: url('../../assets/fdc/rect3.svg')no-repeat;
              background-size:100% 100%;
            }
            &:nth-child(4){
              color:rgba(255, 175, 0, 1);
              background: url('../../assets/fdc/rect4.svg')no-repeat;
              background-size:100% 100%;
            }
          }
        }
      }
    }
}
</style>
