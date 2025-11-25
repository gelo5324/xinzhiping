<template>
  <div class="con">
    <Title text="去化统计"></Title>
    <div class="con-con"  >

 
    <div class="center">
      <div class="left"  ref="chartRef1" v-loading="loadingArr[0]">

      </div>
                  <div class="text-con" v-for="(item,index) in textArray" :key="index"  v-loading="loadingArr[index]">
                    <div class="textobj" v-if="tuijinArray[index]">
                      <div class="tj">
                        <div class="tuijin">0推进</div>
                        <div class="suoxuan">所选时间范围内暂无数据变化</div>
                      </div>
                 
                    </div>
                    <div class="textobj" v-else>
                      <div class="text-top" @click="showHandler(index+1)">{{ formatNumber(item.value)}}<span>万元</span></div>
                      <div class="text-name">{{ item.name }}</div>
                      <div class="text-bot">
                          <div class="text" v-for="(x,i) in item.data" :key="i">
                            <div class="value" @click="showHandler(index+1,i+1)">{{ formatNumber(x.value)}}<span>{{x.desc}}</span></div>
                            <div class="name">{{ x.name }}</div>
                          </div>
                      </div>
                    </div>
                 
                  </div>
    </div>
    <div class="right" v-loading="loadingArr[2]">
      <div class="top">
             <div class="item" v-for="(item,index) in rightObj" :key="index" @click="topClick(item)" >
                        <span :style="{background:item.selected?item.itemStyle.color:'rgba(150,150,150)'}"></span>
                        <div class="name" :style="{color:item.selected?'rgba(100,100,100)':'rgba(150,150,150)'}">{{item.name}}</div>
                    </div>
      </div>
      <div class="chart" ref="chartRef2"></div>
    </div>
  </div>
  <tableCustom :tableObj="tableObj" v-if="showTable" @closeHandler="closeHandler"></tableCustom>
</div>

</template>
<script setup>
import { nextTick, onMounted, ref, reactive, watch } from 'vue'
import Title from './title.vue'
import ItemTop from './itemTop.vue'
import * as echarts from 'echarts'
import { getDataFilter } from '@/api/chart'
import { filterData, formatNumber, formatNumber2 ,formatDate} from '../../utils'
import { isMobile } from '@/utils/utils'
import twoT1 from '../../json/gdzcdtfx/twoT1.json'
import twoT2 from '../../json/gdzcdtfx/twoT2.json'


import two0Test from '../../json/gdzcdtfx/two0.json'
import two1Test from '../../json/gdzcdtfx/two1.json'
import two2Test from '../../json/gdzcdtfx/two2.json'
import filterTest  from "../../json/gdzcdtfx/filter.json";

import two0Online from '../../json/gdzcdtfx/online/two0.json'
import two1Online from '../../json/gdzcdtfx/online/two1.json'
import two2Online from '../../json/gdzcdtfx/online/two2.json'
import filterOnline  from "../../json/gdzcdtfx/online/filter.json";
import tableCustom from "./tableCustom.vue"


import router from '@/router'
let two0=router.currentRoute.value.params.uuid=='uQ8psM8I'?two0Online:two0Test
let two1=router.currentRoute.value.params.uuid=='uQ8psM8I'?two1Online:two1Test
let two2=router.currentRoute.value.params.uuid=='uQ8psM8I'?two2Online:two2Test
let filter=router.currentRoute.value.params.uuid=='uQ8psM8I'?filterOnline:filterTest

const tableObj=reactive({})
const props = defineProps({
  date: Object
})
const showTable=ref(false)
const closeHandler=()=>{
  showTable.value=false
}
const showHandler=(index,index2)=>{
console.log(dataFind)
  twoT1.chartExtRequest.filter[0].value=[dataFind[0]];
  twoT1.chartExtRequest.filter[1].value=[dataFind[1]];
  twoT2.chartExtRequest.filter[0].value=[dataFind[0]];
  twoT2.chartExtRequest.filter[1].value=[dataFind[1]];
  
  tableObj.loading=true;
  tableObj.list=[]
  if(index==1){
    // if(!index2){
      tableObj.header=[
                {key:'userName',name:"项目"},
                // {key:'labelList',name:"计划去化数量"},
                {key:'sf',name:"计划去化金额（万元）"},

            ]
            tableObj.title="计划去化"

    // }else if(index2==1){

    // }
    getDataFilter(twoT1).then(res=>{

    let  list=filterData({

        userName:"项目名",

        // labelList:"计划去化数量",
        sf:"计划去化金额",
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
                {key:'labelList',name:"实际去化数量"},
                {key:'houseName',name:"实际去化金额（万元）"},
                {key:'sf',name:"货值损溢（万元）"},
            ]
            tableObj.title="实际去化"

            getDataFilter(twoT2).then(res=>{

let  list=filterData({

    userName:"启动项目",

    labelList:"资产个数",
    houseName:"去化金额",
    sf:"货值损益",
  },res)
  list.forEach(e=>{
    e.labelList=parseFloat(e.labelList)
    e.sf=Math.round(e.sf/10000)
    e.houseName=Math.round(e.houseName/10000)
  })
  tableObj.list=list
  tableObj.loading=false;

})
  }
  showTable.value=true
}
const textArray = reactive([
  {
    name: '计划去化',
    value: '0',
    desc: '万元',
    data: [
      { name: '启动项目', value: '0', desc: '个' },
      { name: '资产数量', value: '0', desc: '个' },
      { name: '去化金额', value: '0', desc: '万元' }
    ]
  },
  {
    name: '实际去化',
    value: '0',
    desc: '万元',
    data: [
      { name: '启动项目', value: '0', desc: '个' },
      { name: '资产数量', value: '0', desc: '个' },
      { name: '去化金额', value: '0', desc: '万元' },
      { name: '货值损溢', value: '0', desc: '万元' }
    ]
  }
])

const rightObj = reactive([
  { name: '工抵金额', value: 0, itemStyle: { color: 'rgba(0, 224, 135, 1)' } ,selected:true},
  { name: '实际去化', value: 0, itemStyle: { color: 'rgba(224, 101, 75, 1)' }  ,selected:true},
  { name: '计划去化', value: 0, itemStyle: { color: 'rgba(64, 144, 247, 1)' } ,selected:true },

])
const loadingArr = reactive([false, false, false])
const getOnMounted = async () => {
  await new Promise(resolve => {
    let sss = setInterval(() => {
      if (isonMounted) {
        resolve()
      }
    }, 100)
  })
}
const topClick=(item)=>{
  item.selected=!item.selected;
  updataChart2()
}
let dataObj,dataObj1;
let tubiao=[];
let rightList;
const tuijinArray=reactive([true,true])
let dataFind;

watch(
  () => props.date,
  async find => {
    console.log('two', find)
    loadingArr.forEach((e, index) => (loadingArr[index] = true))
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
     two0.chartExtRequest.filter=filter;
      two1.chartExtRequest.filter=filter;
      two2.chartExtRequest.filter=filter;

    getDataFilter(two0).then(res=>{

      dataObj1=filterData({   
        v1:"计划去化数量",
        v2:"计划去化金额",
        v3:"启动项目"
    },res)[0]
    textArray[0].value=formatNumber(Math.round(dataObj1.v2/10000))
    textArray[0].data[0].value=Math.round(dataObj1.v3)
    textArray[0].data[1].value=Math.round(dataObj1.v1)
    textArray[0].data[2].value=textArray[0].value
    tuijinArray[0]=!parseFloat(dataObj1.v2)&&!parseFloat(dataObj1.v3)&&!parseFloat(dataObj1.v1);
    getDataFilter(two1).then(res=>{

      dataObj=filterData({   
            v1:"启动项目",
            v2:"资产个数",
            v3:"去化金额",
            v4:"货值损益"
      },res)[0]
        console.log(dataObj)
          textArray[1].value=formatNumber(Math.round(dataObj.v3/10000));
          textArray[1].data[0].value=Math.round(dataObj.v1)
          textArray[1].data[1].value=Math.round(dataObj.v2)
          textArray[1].data[2].value=textArray[1].value
          textArray[1].data[3].value=formatNumber(Math.round(dataObj.v4/10000));
          
            updataChart1()
            loadingArr[0] = false
            loadingArr[1] = false
            tuijinArray[1]=!parseFloat(dataObj.v3)&&!parseFloat(dataObj.v1)&&!parseFloat(dataObj.v2)&&!parseFloat(dataObj.v4);

          })
    })

    getDataFilter(two2).then(res=>{

       rightList=filterData({
                
            v1:"启动项目",
            v2:"资产个数",
            v3:"去化金额",
            v4:"货值损益",
            v5:"计划去化",
            v6:"工抵金额",
            v7:"计划去化-数量",

        },res);
        rightList.sort((a,b)=>b.v3-a.v3)
        console.log(rightList)
        loadingArr[2] = false
        
        updataChart2()

    })
        
  },{immediate:true})
  const chartRef1 = ref(null)
const chartRef2 = ref(null)

let myChart, myChart2, myChart3, myChart4
let isonMounted = false

const updataChart1=()=>{
 const color=['#4C6EFF','#FE7165']
const option = {
  tooltip:{

    show:false
  },
  graphic:[
      {
        type: 'text',
        left: 'center',
        top: '17%', // 控制第一行的位置
        left:isMobile()?"62%":"52%",
        style: {
          text: '计划去化',
          fill: color[0], // 第一行字体颜色
          fontSize: isMobile()?24:12,
          fontWeight: 'bold',
        }
      },
      {
        type: 'text',
        left: 'center',
        top: '28%', // 控制第一行的位置
        left:isMobile()?"62%":"52%",
        style: {
          text: '实际去化',
          fill: color[1], // 第一行字体颜色
          fontSize: isMobile()?24:12,
          fontWeight: 'bold',
        }
      }
    ],
    series: [
        {
            name:"计划去化",
            type: 'pie',
            radius: ['60%', '70%'],
            avoidLabelOverlap: false,
            startAngle:0,
            endAngle:90,
            roundCap: true, // 添加这一行

            label: {
                show: false,
                position: 'inside'
            },
            emphasis: {
              disabled:true,
            },
            labelLine: {
                show: true
            },
            data: [
                {value: 100, name: '计划去化',itemStyle:{color:color[0]}},
          ]
     
        },  
          {
            type: 'pie',
            radius: ['40%', '50%'],
            avoidLabelOverlap: false,
            roundCap: true, // 添加这一行

            startAngle:-269+(269)*(dataObj.v3/dataObj1.v2),
            endAngle:90,
            label: {
              show: false,
              position: 'center'
            },
            emphasis: {
              disabled:true,
            },
            labelLine: {
                show: false,
            },
            data: [
              {value: 50, name: '实际去化',itemStyle:{color:color[1]}},
            ]
     
        },

    ]
};
 
myChart.setOption(option);
}
const updataChart2 = () => {
  console.log( rightObj[0].selected)
  const option = {
    grid: {
      left: '5%', // 图表距离容器左边界的距离
      right: '5%', // 图表距离容器右边界的距离
      top: '25%', // 图表距离容器上边界的距离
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
      console.log(params)
      let str=params[0].axisValue+"<br>"
      params.forEach((e,index)=>{
        if(e.seriesType!='line'){
          str+=e.marker+e.seriesName+"：      <span style='text-align:right'>"+e.value+"万元";
            if(e.data.value2!=undefined){
              str+="  "+e.data.value2+'个'
            }
          str+='</span><br>'
        }

      })
    return str; // 返回图例名称和数值
    }
  },
    xAxis: [
      {
        type: 'category',
        data:rightList.map(e=>e.v1),
        axisPointer: {
          type: 'shadow'
        },
        axisLabel:{
          fontSize:8,
     color: 'rgba(0, 23, 58, 1)',
    formatter: function(value) {
      let length=6;
      if(rightList.length>8){
        length=2;
      }else if(rightList.length>4){
        length=4;
      }
                if (value.length > length) {
                    return value.slice(0, length) + '..';
                }
                return value;
            }
       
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
        name: '工抵金额',
        type: 'bar',
        data:rightList.map((e,index)=>{return {value:parseFloat(((e.v6||0)/10000).toFixed(2))}}),
        itemStyle: {
          color:rightObj[0].itemStyle.color
        },
      }:null,
      
      rightObj[1].selected? {
        name: '实际去化',
        type: 'bar',
        data:rightList.map((e,index)=>{return {value:parseFloat(((e.v3||0)/10000).toFixed(2)),value2: parseFloat(parseFloat(e.v2||0).toFixed(2))}}),
        itemStyle: {
          color:rightObj[1].itemStyle.color
        },
 
      }:null,
      rightObj[2].selected?{
        name: '计划去化',
        type: 'bar',
        data:rightList.map((e,index)=>{return {value:parseFloat(((e.v5||0)/10000).toFixed(2)),value2: parseFloat(parseFloat(e.v7||0).toFixed(2))}}),
        itemStyle: {
          color:rightObj[2].itemStyle.color
        },
        // barWidth: 18,
        // barGap: '50%'
      }:null,
     
      rightObj[1].selected? {
        name:"实际去化数量",
      type: 'line',
      yAxisIndex: 1,
      data:rightList.map(e=>{return parseFloat(parseFloat(e.v2||0).toFixed(2))}),
      itemStyle: {
          color:rightObj[1].itemStyle.color
        },
      
    }:null,
    rightObj[2].selected?{
      name:"计划去化数量",
      type: 'line',
      yAxisIndex: 1,
      data:rightList.map(e=>{return  parseFloat(parseFloat(e.v7||0).toFixed(2))}),
      itemStyle: {
          color:rightObj[2].itemStyle.color
        },
      
    }:null,

    ]
  }
  myChart2.clear()
  myChart2.setOption(option)
}

onMounted(async () => {
  myChart = echarts.init(chartRef1.value)
  myChart2 = echarts.init(chartRef2.value)

 

  window.addEventListener('resize', () => {
    myChart.resize()
    myChart2.resize()
  })
  isonMounted = true
})
</script>
<style lang="less" scoped>
.con {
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
      width: 10vw;
      height: 100%;
      min-width:110px;

      // background: red;
  }
  .center {
        width: calc(100vw - 9rem);
        background: white;
        // background: url('../../assets/xdd/itemBg.svg') no-repeat;
    background-size: 100% 100%;
    display: flex;
    justify-content: space-between;
    // .text-body{
          font-size: 1.6rem;
           display: flex;
           height: 18vh;
           align-items: center;
          //  gap: 2rem;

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
            display: flex;
            flex-direction: column;
            width: 40%;
            // padding: 3rem 5rem;
            height: 18vh;   
              align-items: center;
            justify-content: center;
            &:nth-child(3){
              width: 70%;

            }
            .text-top{
        
              color:rgba(0, 23, 58, 1);
              font-size: 4.8rem;
              font-family: Bebas Neue;
              cursor: pointer;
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
              // margin-top: 3rem;
              display: flex;
              align-items: center;
              padding: 0 2rem;
              justify-content: space-between;
              min-width: 35.5rem;
              height: 7rem;
              border-radius:1rem;
              gap:2rem;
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

        // }   
  }
  .right {
    width: calc(100vw - 9rem);
    // background: red;
    position: relative;

    background: white;
    display: flex;
    flex-direction: column;
    .top {
      color: rgba(150, 150, 156, 1);
      font-size: 1.2rem;
      display: flex;
      align-items: center;
      justify-content: center;
      margin-top: 2rem;
      z-index: 1;

      .item {
        display: flex;
        align-items: center;
        margin-left: 1rem;
        cursor: pointer;

        span {
          width: 1rem;
          height: 1rem;
          border-radius: 50%;
          margin-right: 0.5rem;
        }
      }
    }
    .chart {
      width: 100%;
      height: 18vh;
      position: absolute;
      top: 0;
    }

    .chart-body {
      display: flex;
    }
  }
}
</style>
