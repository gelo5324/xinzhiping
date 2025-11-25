<template>
        <div class="con">
          <Title text="欠款统计"></Title>
          <div class="con-con">
            
       
            <div class="left">
                <div class="text-body">
                  <div class="text-con" v-for="(item,index) in textArray" :key="index"  v-loading="loadingArr[0]">
                    <div class="textobj" v-if="!parseFloat(item.value)&&!parseFloat(item.data[0].value)&&!parseFloat(item.data[1].value)">
                      <div class="tj">
                        <div class="tuijin">0推进</div>
                        <div class="suoxuan">所选时间范围内暂无数据变化</div>
                      </div>
                 
                    </div>
                    <div class="textobj" v-else>
                      <div class="text-top" @click="showHandler(0)">{{ formatNumber(item.value)}}<span>万元</span></div>
                      <div class="text-name">{{ item.name }}</div>
                      <div class="text-bot">
                          <div class="text" v-for="(x,i) in item.data" :key="i">
                            <div class="value" @click="showHandler(i+1)">{{ formatNumber(x.value)}}<span>万元</span></div>
                            <div class="name" :class="{color:x.color}">{{ x.name }}</div>
                          </div>
                      </div>
                    </div>
                 
                  </div>
                </div>
            </div>
            <div class="right" v-loading="loadingArr[0]" >
                 <div class="top">
                    <div class="item" v-for="(item,index) in rightObj" :key="index" @click="topClick(item)" >
                        <span :style="{background:item.selected?item.itemStyle.color:'rgba(150,150,150)'}"></span>
                        <div class="name" :style="{color:item.selected?'rgba(100,100,100)':'rgba(150,150,150)'}">{{item.name}}</div>
                    </div>
                 </div>
                 <div class="chart" ref="chartRef1"></div>
            </div>
        </div>
        <tableCustom :tableObj="tableObj" v-if="showTable" @closeHandler="closeHandler"></tableCustom>
      </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import ItemTop from "./itemTop.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,formatDate} from '../../utils'
import one1T1  from "../../json/gdzcdtfx/one1T1.json";
import one1T2  from "../../json/gdzcdtfx/one1T2.json";
import one1T3  from "../../json/gdzcdtfx/one1T3.json";
import one1T4  from "../../json/gdzcdtfx/one1T4.json";

import one1Test  from "../../json/gdzcdtfx/one1.json";
import one1Online  from "../../json/gdzcdtfx/online/one1.json";
import filterTest  from "../../json/gdzcdtfx/filter.json";
import filterOnle  from "../../json/gdzcdtfx/online/filter.json";
import router from '@/router'
import tableCustom from "./tableCustom.vue"
let one1=router.currentRoute.value.params.uuid=='uQ8psM8I'?one1Online:one1Test
let filter=router.currentRoute.value.params.uuid=='uQ8psM8I'?filterOnle:filterTest

import { isMobile} from '@/utils/utils'

let tableObj=reactive({
  loading:true,
            header:[
                {key:'userName',name:"项目"},
                {key:'projectName',name:"变更类型"},
                {key:'houseName',name:"增长趋势"},
                {key:'labelList',name:"资产数量"},
                {key:'sf',name:"工抵金额（万元）"},
            ],
            list:[

            ],
            // total:0
        })

const props=defineProps({
    date:Object
})
const textArray=reactive([
  {name:"尚未工抵",value:"0",data:[{name:"协商审核",value:"0",color:true},{name:"财务挂账",value:"0",color:true}]},
  {name:"累计工抵",value:"0",data:[{name:"累计去化",value:"0"},{name:"货值损溢",value:"0"},{name:"现有货值",value:"0",color:true}]}
])
const showTable=ref(false)
const showHandler=(index)=>{
  one1T1.chartExtRequest.filter[0].value=[dataFind[0]];
  one1T1.chartExtRequest.filter[1].value=[dataFind[1]];
  one1T2.chartExtRequest.filter[0].value=[dataFind[0]];
  one1T2.chartExtRequest.filter[1].value=[dataFind[1]];
  one1T3.chartExtRequest.filter[0].value=[dataFind[0]];
  one1T3.chartExtRequest.filter[1].value=[dataFind[1]];
  one1T4.chartExtRequest.filter[0].value=[dataFind[0]];
  one1T4.chartExtRequest.filter[1].value=[dataFind[1]];
  tableObj.loading=true;
  tableObj.list=[]
  if(index==0){
    tableObj.header=[
                {key:'userName',name:"项目"},
                {key:'projectName',name:"变更类型"},
                {key:'houseName',name:"增长趋势"},
                {key:'labelList',name:"资产数量"},
                {key:'sf',name:"工抵金额（万元）"},
            ]
            tableObj.title="累计工抵"
       getDataFilter(one1T1).then(res=>{

       let  list=filterData({
   
            userName:"项目名",
            projectName:"变更类别",
            houseName:"趋势",
            labelList:"数量",
            sf:"金额",
          },res)
          list.forEach(e=>{
            e.labelList=parseFloat(e.labelList)
            e.sf=Math.round(e.sf/10000)
          })
          tableObj.list=list
          tableObj.loading=false;

      })
  }else if(index==1){
    tableObj.header=[
                {key:'userName',name:"项目"},
                {key:'houseName',name:"增长趋势"},
                {key:'labelList',name:"资产数量"},
                {key:'sf',name:"去化金额（万元）"},
            ]
            tableObj.title="累计去化"
    getDataFilter(one1T2).then(res=>{

       let  list=filterData({
   
            userName:"项目名",
            houseName:"趋势",
            labelList:"数量",
            sf:"金额",
          },res)
          list.forEach(e=>{
            e.labelList=parseFloat(e.labelList)
            e.sf=Math.round(e.sf/10000)
          })
          tableObj.list=list
          tableObj.loading=false;
      })
  }else if(index==2){
    tableObj.header=[
                {key:'userName',name:"项目"},
                {key:'houseName',name:"增长趋势"},
                {key:'labelList',name:"资产数量"},
                {key:'sf',name:"损溢金额（万元）"},
            ]
            tableObj.title="货值损溢"
     getDataFilter(one1T3).then(res=>{

       let  list=filterData({
   
            userName:"项目名",
            houseName:"趋势",
            labelList:"数量",
            sf:"金额",
          },res)
          list.forEach(e=>{
            e.labelList=parseFloat(e.labelList)
            e.sf=Math.round(e.sf/10000)
          })
          tableObj.list=list
          tableObj.loading=false;
      })
  }else if(index==3){
    tableObj.header=[
                {key:'userName',name:"项目"},
                {key:'projectName',name:"变更类型"},
                {key:'houseName',name:"增长趋势"},
                {key:'labelList',name:"资产数量"},
                {key:'sf',name:"工抵金额（万元）"},
            ]
            tableObj.title="现有货值"
     getDataFilter(one1T4).then(res=>{

      let list=filterData({
          userName:"项目名称",
          projectName:"变更类别",
          houseName:"趋势",
          labelList:"数量",
          sf:"金额",
        },res)
        list.forEach(e=>{
          e.labelList=parseFloat(e.labelList)
          e.sf=Math.round(e.sf/10000)
        })
        tableObj.list=list
        tableObj.loading=false;
      })

  }

        
  showTable.value=true
}
const closeHandler=()=>{
  showTable.value=false
}
const rightObj=reactive([
{name:"协商审核",value:0,itemStyle:{ color:"#EF8132" },selected:true},
{name:"财务挂账",value:0,itemStyle:{color:"#FFFD54"},selected:true},
{name:"累计去化",value:0,itemStyle:{color:"#00E087"},selected:true},
{name:"货值损溢",value:0,itemStyle:{color:"#8D8D8D"},selected:true},
{name:"现有货值-无风险",value:0,itemStyle:{ color:"#4090F7"},selected:true},
{name:"现有货值-有风险",value:0,itemStyle:{color:"#E0654B"},selected:true},
])
const loadingArr=reactive([true,true,true])


const topClick=(item)=>{
  item.selected=!item.selected;
  updataChart1()
}

const chartRef1=ref(null);

let myChart,myChart2,myChart3,myChart4;
let isonMounted=false;
const getOnMounted=async ()=>{
   await new Promise((resolve=>{
   let sss= setInterval(()=>{
    if(isonMounted){
      resolve()
    }
    },100)
   }))
}
let dataObj;
let dataFind;
watch(()=>props.date,async (find)=>{
    console.log("one",find)
    console.log(find[0],new Date(find[0]),formatDate(new Date(find[0])))
    loadingArr.forEach((e,index)=>loadingArr[index]=true)
    await getOnMounted()

    if(find[0]){
      filter[0].value=[find[0],find[0]]
      filter[1].value=[find[1],find[1]]
      dataFind=[formatDate(new Date(find[0])),formatDate(new Date(find[1]))];
    }else{
      filter[0].value=[new Date("1990-01-01 00:00:00").getTime(),new Date("1990-01-01 00:00:00").getTime()]
      filter[1].value=[new Date("2990-01-01 00:00:00").getTime(),new Date("2990-01-01 00:00:00").getTime()]
      dataFind=['1990-01-01','2990-01-01'];

    }
    one1.chartExtRequest.filter=filter;

    getDataFilter(one1).then(res=>{

      dataObj=filterData({
        swgz:"尚未工抵",
        xssh:"协商审核",
        cwgz:"财务挂帐",
        ljqh:"累计去化",
        hzsy:"货值损益",
        xyhz:"现有货值",
        xyhzyfx:"现有货值-有风险",
        xyhzwfx:"现有货值-无风险",
        yjgd:"已经工抵",
        
    },res)[0]
    textArray[0].value=formatNumber(Math.round(dataObj.swgz/10000))
    textArray[0].data[0].value=formatNumber(Math.round(dataObj.xssh/10000))
    textArray[0].data[1].value=formatNumber(Math.round(dataObj.cwgz/10000))

    textArray[1].value=formatNumber(Math.round(dataObj.yjgd/10000))
    textArray[1].data[0].value=formatNumber(Math.round(dataObj.ljqh/10000))
    textArray[1].data[1].value=formatNumber(Math.round(dataObj.hzsy/10000))
    textArray[1].data[2].value=formatNumber(Math.round(dataObj.xyhz/10000))

    rightObj[0].value=Math.round(dataObj.xssh/10000)
    rightObj[1].value=Math.round(dataObj.cwgz/10000)
    rightObj[2].value=Math.round(dataObj.ljqh/10000)
    rightObj[3].value=Math.round(dataObj.hzsy/10000)
    rightObj[4].value=Math.round(dataObj.xyhzwfx/10000)
    rightObj[5].value=Math.round(dataObj.xyhzyfx/10000)
console.log(dataObj)
      updataChart1()
      loadingArr[0]=false;
   })
     
},{immediate:true})

const updataChart1=()=>{
  const option = {
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'shadow'
    },
    formatter:function(params){
      let str=params[0].axisValue+"<br>"
      params.forEach(e=>{
        str+=e.marker+e.name+"：      <span style='text-align:right'>"+e.value+"万元</span><br>"

      })
    return str; // 返回图例名称和数值
    }
  },
  legend: {
  },
  grid: {
    top:"25%",
    left: '3%',
    right: '4%',
    bottom: '5%',
    containLabel: true
  },
  yAxis: {
    name: '单位：万元',
    type: 'value',
    boundaryGap: [0, 0.01],
    axisLine:{
      show:true,
      lineStyle:{
        color:"rgba(108, 115, 130, .5)"
      }
    },
    splitLine:{
      show:true,
      lineStyle:{
        type: "dashed", // 设置为虚线
        color:"rgba(108, 115, 130, .5)"
      }
    }
  },
  xAxis: {
    type: 'category',
    data: ['累计工抵','尚未工抵',],
    axisLabel:{
     color: 'rgba(0, 23, 58, 1)'
    },
    axisLine:{
      show:true,
      lineStyle:{
        color:"rgba(108, 115, 130, .5)"
      }
    }
  },
  series: [
    {
      type: 'bar',
      stack:"value",
      data: [
      rightObj[4].selected?rightObj[4]:null,
        rightObj[0].selected?rightObj[0]:null
      ]    ,barWidth: 38,
        barGap: '50%'
    },
    {
      type: 'bar',
      stack:"value",
      data: [ 
      rightObj[2].selected?rightObj[2]:null,
      rightObj[1].selected?rightObj[1]:null,
      ]    ,barWidth: 38,
        barGap: '50%'
    },
    {
      type: 'bar',
      stack:"value",
      data: [ 
      rightObj[3].selected?rightObj[3]:null,
      ]    ,barWidth: 38,
        barGap: '50%'
    },
    {
      type: 'bar',
      stack:"value",
      data: [ 
      rightObj[5].selected?rightObj[5]:null,
          ]
              ,barWidth: 38,
        barGap: '50%'
    }
  ]
};
  myChart.setOption(option)

}


onMounted(async () => {
 
 myChart = echarts.init(chartRef1.value)

 updataChart1()


window.addEventListener('resize', () => {
  myChart.resize()

})
isonMounted=true
})


</script>
<style lang="less" scoped>
.con{
    display: flex;
    flex-direction: column;
    .tj{
      width: 100%;
      height: 100%;
      background: #f3f3f3;
      display: flex;
      flex-direction: column;
      align-items: center;
      padding: 5rem;
      border-radius: 1rem;
      .tuijin{
        font-size: 3rem;
        font-weight: bold;
      }
    }
    .con-con{
      display: flex;
      gap: 2rem;
      height: 18vh;

    }
    .left{
        width: calc(100vw - 9rem);
        height: 18vh;
        // background: red;
        // background: url('../../assets/xdd/itemBg.svg') no-repeat;
        background-size: 100% 100%;
        position: relative;
        .text-body{
          font-size: 1.6rem;
           display: flex;
           height: 18vh;
           align-items: center;
           gap: 2rem;

           span{
            font-size: 1.2rem;

           }
           .textobj{
            display: flex;
            align-items: center;
            justify-content: center;
            flex-direction: column;

           }
           .text-con{
            background: white;
            display: flex;
            flex-direction: column;
            width: 50%;
            // padding: 3rem 5rem;
            height: 18vh;   
              align-items: center;
            justify-content: center;

            .text-top{
              cursor: pointer;
        
              color:rgba(0, 23, 58, 1);
              font-size: 4.8rem;
              font-family: Bebas Neue;
              span{
                font-size: 1.2rem;
                color: rgba(196, 204, 206, 1);
                margin-left: .5rem;
                font-family: PingFang SC;
              }
             
            }
            &:nth-child(1){
              pointer-events: none;
            }
            .text-name{
              color:rgba(0, 23, 58, 1);
              font-size: 1.4rem;

            }
            .text-bot{
              // margin-top: 1rem;
              display: flex;
              align-items: center;
              gap: 2rem;
              padding: 0 2rem;
              justify-content: space-between;
              min-width: 35.5rem;
              height: 7rem;
              border-radius:1rem;
              background:rgba(243, 243, 243, 1) ;
              .text{
                text-align: center;

                .value{
                  font-family: Bebas Neue;
                  color:rgba(0, 23, 58, 1);
                  font-size: 2.4rem;
                  white-space: nowrap;
                  cursor: pointer;

                  span{
                    font-size: 1.2rem;
                    color: rgba(196, 204, 206, 1);
                    margin-left: .5rem;
                    font-family: PingFang SC;
                  }
                }
                .name{
                  font-size: 1rem;
                }
                .color{
                  color:rgba(251, 87, 41, 1);

                }
              }


            }


           }

        }     
 
    
     
    }
    .right{
      width: calc(100vw - 9rem);
      background: white;
position: relative;
      color: white;
      display: flex;
      flex-direction: column;
      .top{
        color: rgba(100, 100, 100, 1);
        font-size: 1.2rem;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-top: 2rem;
        z-index: 1;
        .item{
          display: flex;
          align-items: center;
          margin-left: 1rem;
          cursor: pointer;
          
          span{
            width: 1rem;
            height: 1rem;
            border-radius: 50%;
            margin-right: .5rem;

          }
        }
      }
      .chart{
        width: 100%;
        height: 18vh;
        position: absolute;
        top: 0;
       }

       .chart-body{
        display: flex;

       }

      }
    
}
</style>
