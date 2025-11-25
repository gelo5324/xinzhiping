<template>
        <div class="con">
            <div class="left" v-loading="loadingArr[0]">
                <Title text="业绩指标"></Title>
                <div class="item-body">
                     <OneItem  v-for="(item,index) in topObj" :key="index" :obj="item"></OneItem>
                </div>
            </div>
            <div class="center" v-loading="loadingArr[1]">
                <Title text="营销客户"></Title>
                <div class="center-body">
                  <div class="kehuxm">
                       <div class="name">客户/项目</div>
                       <div class="value">{{ centerData1.value }}</div>
                       <div class="jiaofu">
                        <div class="jf">交付中<span>{{centerData1.jf}}</span></div>
                        <div class="jf">总结额<span>{{centerData1.je}}</span></div>
                       </div>
                  </div>
                  <div class="kehuxm-right">
                    <div class="item" v-for="(item,index) in centerData" :key="index">
                           <div class="value">{{ item.value }}<span v-if="item.num">{{ item.num }}</span></div>
                           <div class="name">{{ item.name }}</div>
                    </div>
                  </div>
                </div>

            </div>
            <div class="right" v-loading="loadingArr[2]">
                <Title text="ERP客户"></Title>
                <div class="right-body">
                  <div class="kehuxm">
                       <div class="name">客户</div>
                       <div class="value">{{ centerData2.value }}</div>
                       <div class="jiaofu">
                        <div class="jf">交付中<span>{{centerData2.jf}}个</span></div>
                        <div class="jf">总结额<span>{{centerData2.je}}万</span></div>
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
import one1  from "../../json/fdc/one1.json";
import one2  from "../../json/fdc/one2.json";
import one3  from "../../json/fdc/one3.json";
import one4  from "../../json/fdc/one4.json";
import one5  from "../../json/fdc/one5.json";
import one6  from "../../json/fdc/one6.json";
import one7  from "../../json/fdc/one7.json";
import one9  from "../../json/fdc/one9.json";
import one10  from "../../json/fdc/one10.json";
import one11  from "../../json/fdc/one11.json";
import one8  from "../../json/fdc/one8.json";
import one12  from "../../json/fdc/one12.json";
import one13  from "../../json/fdc/one13.json";
import one14  from "../../json/fdc/one14.json";
import { isMobile} from '@/utils/utils'

const props=defineProps({
    date:Object,
    dateM:Object
})
const loadingArr=reactive([true,true,true])
const centerData1=reactive(
  {value:"0/0",jf:0,je:0}
)
const centerData2=reactive(
  {value:"0",jf:2,je:0}
)
const centerData=reactive([
  {name:"MMR(万)",value:0},
  {name:"ARR(万)",value:0},
  {name:"CLV(万)",value:0},
  {name:"客户流失率",value:"0%",num:"(0/0)"},
])
const topObj=reactive([
  {name:"签约",hb:0,sy:0,value:0,ys:0,sj:0},
  {name:"收入",hb:0,sy:0,value:0,ys:0,sj:0},
  {name:"回款",hb:0,sy:0,value:0,ys:0,sj:0},
])

const getData=()=>{
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})
  const lastDay=getLastDayOfMonth(props.date,props.dateM)
  one1.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  one1.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one2.chartExtRequest.filter[0].value=[`${props.date}`]
  one2.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one3.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  one3.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one4.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  one4.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one5.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  one5.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one6.chartExtRequest.filter[0].value=[`${props.date}-${props.dateM}-${lastDay}`]

  one7.chartExtRequest.filter[0].value=[`${props.date}`]
  one10.chartExtRequest.filter[0].value=[`${props.date}`]
  one12.chartExtRequest.filter[0].value=[`${props.date}`]

  one13.chartExtRequest.filter[0].value=[`${props.date}`]

  const all0=[]
  const all1=[]
  const all2=[]
  all0.push(new Promise((resolve)=>{

    getDataFilter(one1).then(res=>{
      let dataObj= filterData({
              name:"name",
                ys:"预算",
                sj:"实际",
                tb:"图表",

          },res)[0]
          topObj[0].ys=dataObj.sj||('0万');
          topObj[0].sj=dataObj.ys||('0万');
          topObj[0].value=Math.round(dataObj.tb*100);
          getDataFilter(one2).then(res=>{
            let dataObj= filterData({
              increase:"increase",
              rate:"rate",
          },res)[0]
            topObj[0].sy=dataObj.increase;
            topObj[0].hb=Math.round(dataObj.rate*100);

            console.log(dataObj)
            resolve()
          })
    })
  })) 

  all0.push(new Promise((resolve)=>{

  getDataFilter(one3).then(res=>{
    let dataObj= filterData({
            name:"name",
              ys:"预算",
              sj:"实际",
              tb:"比率",

        },res)[0]
        topObj[1].ys=dataObj.ys||('0万');
        topObj[1].sj=dataObj.sj||('0万');
        topObj[1].value=Math.round(dataObj.tb*100);
        getDataFilter(one4).then(res=>{
          let dataObj= filterData({
            increase:"increase",
            rate:"rate",
        },res)[0]
          topObj[1].sy=dataObj.increase;
          topObj[1].hb=Math.round(dataObj.rate*100);

          console.log(dataObj)
          resolve()
        })
  })
  })) 
  all0.push(new Promise((resolve)=>{

    getDataFilter(one5).then(res=>{
      let dataObj= filterData({
              name:"name",
                ys:"预算",
                sj:"实际",
                tb:"rate",

          },res)[0]
          topObj[2].ys=dataObj.ys||('0万');
          topObj[2].sj=dataObj.sj||('0万');
          topObj[2].value=Math.round(dataObj.tb*100);
          getDataFilter(one6).then(res=>{
            let dataObj= filterData({
              increase:"increase",
              rate:"rate",
          },res)[0]
            topObj[2].sy=dataObj.increase;
            topObj[2].hb=Math.round(dataObj.rate*100);

            console.log(dataObj)
            resolve()
          })
    })
  }))   

  Promise.all(all0).then(e=>{
      loadingArr[0]=false;
  })
  all1.push(new Promise((resolve)=>{
  getDataFilter(one7).then(res=>{
            let dataObj= filterData({
                    customerNum:"customerNum",
                },res)[0]
          getDataFilter(one8).then(res=>{
            let dataObj1= filterData({
                          projectNum:"projectNum",
                      },res)[0]
          centerData1.value=`${dataObj.customerNum}/${dataObj1.projectNum}`
          resolve()
      })
    })
  }))   
  all1.push(new Promise((resolve)=>{
     getDataFilter(one9).then(res=>{
            let dataObj= filterData({
              projectNum:"projectNum",
              money:"money",
                },res)[0]
                centerData1.jf=dataObj.projectNum
                centerData1.je=dataObj.money
          resolve()
    })
  })) 
  all1.push(new Promise((resolve)=>{
     getDataFilter(one10).then(res=>{
            let dataObj= filterData({
                    arr:"ARR",
                    mrr:"MRR",
                },res)[0]
                centerData[0].value=dataObj.mrr||0
                centerData[1].value=dataObj.arr||0
          resolve()
    })
  })) 
  all1.push(new Promise((resolve)=>{
     getDataFilter(one11).then(res=>{
            let dataObj= filterData({
                    clv:"clv",
                },res)[0]
                centerData[2].value=dataObj.clv
          resolve()
    })
  })) 
  all1.push(new Promise((resolve)=>{
     getDataFilter(one12).then(res=>{
            let dataObj= filterData({
                  wb:"文本",
                  lssl:"流失数量",
                  zsl:"总数量",
                  lsl:"流失率"
                },res)[0]
                centerData[3].value=dataObj.lsl
                centerData[3].num=`(${dataObj.lssl}/${dataObj.zsl})`
          resolve()
    })
  })) 
  Promise.all(all1).then(e=>{
      loadingArr[1]=false;
  })

  all2.push(new Promise((resolve)=>{
     getDataFilter(one13).then(res=>{
            let dataObj= filterData({
                  customerNum:"customerNum"
                },res)[0]
                centerData2.value=dataObj.customerNum
          resolve()
    })
  })) 
  all2.push(new Promise((resolve)=>{
     getDataFilter(one14).then(res=>{
            let dataObj= filterData({
              projectNum:"projectNum",
              money:"money",
                },res)[0]
                centerData2.jf=dataObj.projectNum
                centerData2.je=dataObj.money
          resolve()
    })
  })) 
  Promise.all(all2).then(e=>{
      loadingArr[2]=false;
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
      border: 1px solid rgba(19, 144, 253, 0.7);
      border-radius: .6rem;
    }
    .left{
      width:46.9vw;
      height: 21vh;
      .item-body{
        display: flex;
        gap: 3rem;
        padding: 0rem 4rem;
       
      }
    }
    .kehuxm{

          display: flex;
          flex-direction: column;
          min-width: 21.1rem;
          height: 16.5rem;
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
      height: 21vh;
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
    .right{
      width:13vw;
      height: 21vh;

      .right-body{
        display: flex;
        justify-content: center;
      }
    }
}
</style>
