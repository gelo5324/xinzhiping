<template>
        <div class="con">
          <Title text="现有货值-无风险资产统计"></Title>
          <div class="con-con">

            <div class="left">
              <div class="text-body">

                  <div class="text-con" v-for="(item,index) in textArray" :key="index"  v-loading="loadingArr[0]">
                    <div class="textobj" v-if="tuijinArray[index]">
                      <div class="tj">
                        <div class="tuijin">0推进</div>
                        <div class="suoxuan">所选时间范围内暂无数据变化</div>
                      </div>
                 
                    </div>
                    <div class="textobj" v-else>

                    <div class="text-top"  @click="showHandler(index+1)">{{ formatNumber(item.value)}}<span>万元</span></div>
                    <div class="text-name">{{ item.name }}</div>

                    <div class="text-bot">
                         <div class="text" v-for="(x,i) in item.data" :key="i">
                          <div class="value"  @click="showHandler(index+1,i+1,x.name)" >{{ formatNumber(x.value)}}<span>{{x.desc}}</span></div>
                          <!-- <div class="num">{{ (x.num)}}<span>{{item.numDesc}}</span></div> -->

                          <div class="name">{{ x.name }}（{{ (x.num)}}）<span>{{item.numDesc}}</span></div>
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
import four1Test  from "../../json/gdzcdtfx/four1.json";
import filterTest  from "../../json/gdzcdtfx/filter.json";
import four1Online  from "../../json/gdzcdtfx/online/four1.json";
import filterOnline  from "../../json/gdzcdtfx/online/filter.json";
import tableCustom from "./tableCustom.vue"


import fourT1 from '../../json/gdzcdtfx/fourT1.json'
import fourT2 from '../../json/gdzcdtfx/fourT2.json'
import fourT3 from '../../json/gdzcdtfx/fourT3.json'
import fourT4 from '../../json/gdzcdtfx/fourT4.json'


import router from '@/router'
let four1=router.currentRoute.value.params.uuid=='uQ8psM8I'?four1Online:four1Test
let filter=router.currentRoute.value.params.uuid=='uQ8psM8I'?filterOnline:filterTest

import { isMobile} from '@/utils/utils'
const tuijinArray=reactive([true,true])

const props=defineProps({
    date:Object
})
const tableObj=reactive({})

const showTable=ref(false)
const closeHandler=()=>{
  showTable.value=false
}
const showHandler=(index,index2,name)=>{

  fourT1.chartExtRequest.filter[0].value=[dataFind[0]];
  fourT1.chartExtRequest.filter[1].value=[dataFind[1]];

  fourT2.chartExtRequest.filter[0].value=[dataFind[0]];
  fourT2.chartExtRequest.filter[1].value=[dataFind[1]];
  fourT2.chartExtRequest.filter[2].value=[name];

  fourT3.chartExtRequest.filter[0].value=[dataFind[0]];
  fourT3.chartExtRequest.filter[1].value=[dataFind[1]];


  fourT4.chartExtRequest.filter[0].value=[dataFind[0]];
  fourT4.chartExtRequest.filter[1].value=[dataFind[1]];
  // fourT4.chartExtRequest.filter[2].value=[name];


  tableObj.loading=true;
  tableObj.list=[]

  tableObj.header=[
                {key:'userName',name:"项目"},
                {key:'projectName',name:"变更类型"},
                {key:'houseName',name:"增长趋势"},
                {key:'labelList',name:"资产数量"},
                {key:'sf',name:"工抵金额（万元）"},

            ]

if(index==1){

    if(!index2){

            tableObj.title="不可售资产"
            getDataFilter(fourT3).then(res=>{

        let  list=filterData({

            userName:"项目名",
            projectName:"变更分类",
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
    }else{
      tableObj.title=name

      getDataFilter(fourT4).then(res=>{

      let  list=filterData({

          userName:"项目名",
          projectName:"变更分类",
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
     



  }else if(index==2){

    if(!index2){

            tableObj.title="可售资产"
            getDataFilter(fourT1).then(res=>{

        let  list=filterData({
            userName:"项目名",
            projectName:"变更分类",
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
    }else{
      tableObj.title=name

      getDataFilter(fourT2).then(res=>{

      let  list=filterData({
          userName:"项目名",
          projectName:"变更分类",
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
  }
  showTable.value=true
}
const textArray=reactive([
  {name:"不可售资产",value:"0",data:[
    {name:"会所",value:"0",desc:"万元",num:"0",numDesc:"个"},
    {name:"股权",value:"0",desc:"万元",num:"0",numDesc:"个"},
]},

  {name:"可售资产",value:"0",data:[
  {name:"车位",value:"0",desc:"万元",num:"0",numDesc:"个"},
  {name:"储藏室",value:"0",desc:"万元",num:"0",numDesc:"个"},
  {name:"公寓",value:"0",desc:"万元",num:"0",numDesc:"个"},

  ]}
])
const topClick=(item)=>{
  item.selected=!item.selected;
  updataChart1()
}
const rightObj=reactive([
{name:"新增",value:0,itemStyle:{color:"rgba(0, 224, 135, 1)"},selected:true},
{name:"转为有风险",value:0,itemStyle:{ color:"rgba(224, 101, 75, 1)" },selected:true},
{name:"去化",value:0,itemStyle:{color:"rgba(255, 253, 84, 1)"},selected:true},
{name:"转为无风险",value:0,itemStyle:{color:"rgba(64, 144, 247, 1)"},selected:true},

])
const loadingArr=reactive([false,false,false])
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
    loadingArr.forEach((e,index)=>loadingArr[index]=true)
    await getOnMounted()
    if(find[0]){
      filter[0].value=[find[0],find[0]]
      filter[1].value=[find[1],find[1]]
      dataFind=[formatDate(new Date(find[0])),formatDate(new Date(find[1]))];

    }else{
      filter[0].value=[new Date("1990-01-01").getTime(),new Date("1990-01-01").getTime()]
      filter[1].value=[new Date("2990-01-01").getTime(),new Date("2990-01-01").getTime()]
          dataFind=['1990-01-01','2990-01-01'];

    }
    four1.chartExtRequest.filter=filter;

    getDataFilter(four1).then(res=>{
      dataObj=filterData({
        v1:"资产类型",
        v2:"可售",
        v3:"不可售",
        v4:"可售数量",
        v5:"不可售数量",
        v6:"去化",
        v7:"去化数量",
        v8:"转为有风险",
        v9:"转为有风险数量",
        v10:"新增",
        v11:"新增数量",
        v12:"转为无风险",
        v13:"转为无风险数量"
      },res)
        let v1=0,v2=0,v3=0,v4=0,v5=0,v6=0,v7=0,v8=0,v9=0,v10=0,v11=0,v12=0,v13=0,v14=0,v15=0
      dataObj.forEach(e=>{
        v2+=parseFloat(e.v2);
        v3+=parseFloat(e.v3);
      })
       textArray[0].data[0].value=0
        textArray[0].data[0].num=0
        textArray[0].data[1].value=0
        textArray[0].data[1].num=0
        textArray[1].data[0].value=0
        textArray[1].data[0].num=0
        textArray[1].data[1].value=0
        textArray[1].data[1].num=0
        textArray[1].data[2].value=0
        textArray[1].data[2].num=0
      textArray[0].value=formatNumber(Math.round(v3/10000))
      let findHs=dataObj.find(e=>e.v1.indexOf("会所")>-1)
      if(findHs){
        textArray[0].data[0].value=formatNumber(Math.round(findHs.v3/10000))
        textArray[0].data[0].num=parseFloat(findHs.v5)
      }
      let findGq=dataObj.find(e=>e.v1.indexOf("股权")>-1)

      if(findGq){
        textArray[0].data[1].value=formatNumber(Math.round(findGq.v3/10000))
        textArray[0].data[1].num=parseFloat(findGq.v5)
      }
  

      textArray[1].value=formatNumber(Math.round(v2/10000))
      let findCw=dataObj.find(e=>e.v1.indexOf("车位")>-1)

      if(findCw){
        textArray[1].data[0].value=formatNumber(Math.round(findCw.v2/10000))
        textArray[1].data[0].num=parseFloat(findCw.v4)
      }
      let findCcs=dataObj.find(e=>e.v1.indexOf("储藏室")>-1)

      if(findCcs){
        textArray[1].data[1].value=formatNumber(Math.round(findCcs.v2/10000))
        textArray[1].data[1].num=parseFloat(findCcs.v4)
      }
      let findGy=dataObj.find(e=>e.v1.indexOf("公寓")>-1)

      if(findGy){
        textArray[1].data[2].value=formatNumber(Math.round(findGy.v2/10000))
        textArray[1].data[2].num=parseFloat(findGy.v4)
      }
      
      tuijinArray[0]=!parseFloat(textArray[0].value)
&&!parseFloat(textArray[0].data[0].value)
&&!parseFloat(textArray[0].data[0].num)
&&!parseFloat(textArray[0].data[1].value)
&&!parseFloat(textArray[0].data[1].num)


      tuijinArray[1]=!parseFloat(textArray[1].value)
&&!parseFloat(textArray[1].data[0].value)
&&!parseFloat(textArray[1].data[0].num)
&&!parseFloat(textArray[1].data[1].value)
&&!parseFloat(textArray[1].data[1].num)
&&!parseFloat(textArray[1].data[2].value)
&&!parseFloat(textArray[1].data[2].num)

      updataChart1()
      loadingArr[0]=false;
   })
     
  },{immediate:true})
  const chartRef1=ref(null);

let myChart,myChart2,myChart3,myChart4;


const updataChart1=()=>{

  let data1=dataObj.map(e=>Math.round(e.v11));
  let data2=dataObj.map(e=>Math.round(e.v9))
  let data3=dataObj.map(e=>Math.round(e.v7))
  let data4=dataObj.map(e=>Math.round(e.v13))

  const option = {
    grid: {
      left: '5%', // 图表距离容器左边界的距离
      right: '5%', // 图表距离容器右边界的距离
      top: '22%', // 图表距离容器上边界的距离
      bottom: '5%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(18, 155, 255, 1)'],
    tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'shadow'
    },
    formatter:function(params){
      // console.log(params)
      let str=params[0].axisValue+"<br>"
      params.forEach((e,index)=>{
        if(e.seriesType!='line'){
          str+=e.marker+e.seriesName+"：总计"+e.data.value2+"个      <span style='text-align:right'>"+e.value+"万元"+`</span><br>` 
        }

      })
    return str; // 返回图例名称和数值
    }
  },
    legend: {
      show: false,
      itemWidth: isMobile()?20:10, // 图例图标的宽度
      itemHeight:  isMobile()?20:10, // 图例图标的高度
      textStyle: {
        // color: '#fff',
        fontSize:  isMobile()?20:10
      },
    },
    xAxis: [
      {
        type: 'category',
        data:dataObj.map(e=>e.v1.split("/")[1]),
        axisPointer: {
          type: 'shadow'
        },
        axisLabel:{
     color: 'rgba(0, 23, 58, 1)'
    },
    axisLine:{
      show:true,
      lineStyle:{
        color:"rgba(108, 115, 130, .5)"
      }
    },
        axisTick: {
          show: false
        },
        splitLine: {}
      }
    ],
    yAxis: [
      {
        name: '单位：万元',
        type: 'value',
        axisLabel: {
          fontSize: isMobile()?24:12,

        },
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
      {
        name: '单位：个',

        type: 'value',
        axisLabel: {
          fontSize: isMobile()?24:12,

        },
        axisLine:{
      show:true,
      lineStyle:{
        color:"rgba(108, 115, 130, .5)"
      }
    },
    splitLine:{
      show:false,
      lineStyle:{
        type: "dashed", // 设置为虚线
        color:"rgba(108, 115, 130, .5)"
      }
    }
      },
    ],
    series: [
    rightObj[0].selected?{
      name:"新增",

        type: 'bar',
        stack:"value",
        data:dataObj.map((e,index)=>{return {value:Math.round(e.v10/10000),value2:data1[index]}}),
        itemStyle: {
        color:rightObj[0].itemStyle.color
        },
        barWidth: 18,
        barGap: '50%'
      }:null,
      rightObj[1].selected?{
        name:"转为有风险",
        type: 'bar',
        stack:"value",
        data:dataObj.map((e,index)=>{return {value:Math.round(e.v8/10000),value2:data2[index]}}),
        itemStyle: {
          color:rightObj[1].itemStyle.color
        },
        barWidth: 18,
        barGap: '50%'
      }:null,
      rightObj[2].selected?{
        name:"去化",
        type: 'bar',
        stack:"value",
        data:dataObj.map((e,index)=>{return {value:Math.round(e.v6/10000),value2:data3[index]}}),
        itemStyle: {
          color:rightObj[2].itemStyle.color
        },
        barWidth: 18,
        barGap: '50%'
      }:null, 
       rightObj[3].selected?{
        name:"转为无风险",
        type: 'bar',
        stack:"value",
        data:dataObj.map((e,index)=>{return {value:Math.round(e.v12/10000),value2:data4[index]}}),
        itemStyle: {
          color:rightObj[3].itemStyle.color
        },
        barWidth: 18,
        barGap: '50%'
      }:null,
      rightObj[0].selected? {
      name: '新增',
      type: 'line',
      yAxisIndex: 1,
      data:data1,
      itemStyle:{
        color:rightObj[0].itemStyle.color
      },
      
    }:null,

    rightObj[1].selected?{
      name: '转为有风险',
      type: 'line',
      yAxisIndex: 1,
      data:data2,
      itemStyle:{
        color:rightObj[1].itemStyle.color
      },
      
    }:null,
    rightObj[2].selected? {
      name: '去化',
      type: 'line',
      yAxisIndex: 1,
      data:data3,
      itemStyle:{
        color:rightObj[2].itemStyle.color
      },
      
      
    }:null,
    rightObj[3].selected?{
      name: '转为无风险',
      type: 'line',
      yAxisIndex: 1,
      data:data4,
      itemStyle:{
        color:rightObj[3].itemStyle.color
      },
      
    }:null,

    ]
  }
  myChart.clear()
  myChart.setOption(option)

}


onMounted(async () => {
 
 myChart = echarts.init(chartRef1.value)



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
            .text-name{
              color:rgba(0, 23, 58, 1);
              font-size: 1.4rem;

            }
            .text-bot{
              // margin-top: 1rem;
              display: flex;
              align-items: center;
              padding: 0 2rem;
              justify-content: space-between;
              width: 35.5rem;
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
        font-size: 1.2rem;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-top: 2rem;
        color: rgba(150, 150, 156, 1);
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
