<template>
  <div class="con">
    <Title text="运营分析"></Title>
    <el-radio-group v-model="dateRatio" @change="dateChange" class="radio radioTop" >
        <el-radio  label="签约">签约</el-radio>
        <el-radio label="收入">收入</el-radio>
        <el-radio  label="回款">回款</el-radio>
    </el-radio-group>   
    <div class="con-body">
      <div class="c"  v-loading="loadingArr[0]">
        <div class="c-view">
          <div class="title" style="padding-left: 2rem;">产品业绩分布</div>
          <div class="chart" ref="chartRef"></div>
        </div>
        <div class="line"></div>
      </div>
      <div class="c"  v-loading="loadingArr[1]">
        <div class="c-view">
          <div class="title">存增类别</div>
          <TwoItem :obj="leftObj" ></TwoItem>
        </div>
        <div class="line"></div>
      </div>
      <div class="c" v-loading="loadingArr[2]">
        <div class="c-view">
          <div class="title">合同换签</div>
          <List :obj="centerList"></List>

        </div>
        <div class="line"></div>
      </div>
      <div class="c" v-loading="loadingArr[3]">
        <div class="c-view-r">
          <el-radio-group v-model="qudao" @change="qudaoChange" class="radio radioRight" >
            <el-radio  label="1">不活跃用户预警</el-radio>
            <el-radio label="2">3个月内到期预警</el-radio>
          </el-radio-group>   
          <List :obj="rightList"></List>
        </div>
      </div>
    </div>
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import TwoItem from "./twoItem.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth} from '../../utils'
import tianbao  from "../../json/xkt/tianbao.json";
import two1  from "../../json/xkt/two1.json";
import two2  from "../../json/xkt/two2.json";
import two3  from "../../json/xkt/two3.json";
import two4  from "../../json/xkt/two4.json";
import two5  from "../../json/xkt/two5.json";
import { isMobile} from '@/utils/utils'
import List from "./list.vue"

const dateRatio=ref("签约")
const dateChange=(e)=>{

  console.log(e);
  getData()
}
const qudaoChange=(e)=>{
  console.log(e)
  getData2()
}

const qudao=ref("1")
const props=defineProps({
    date:Object,
    dateM:Object
})
const loadingArr=reactive([true,true,true,true])
const    colors=[
    {name:"增量新签",value:0,itemStyle:{color:"rgba(34, 118, 252, 1)"}},
    {name:"存量新签",value:0,itemStyle:{color:"rgba(54, 255, 243, 1)"}},
    {name:"存量续签",value:0,itemStyle:{color:"rgba(195, 34, 252, 1)"}},
    {name:"客户通结算",value:0,itemStyle:{color:"rgba(119, 111, 255, 1)"}},
    ]
const leftObj=reactive(
  {
    name:"统计图",
    data:[
    // {name:"增量新签",value:0,itemStyle:{color:"rgba(34, 118, 252, 1)"}},
    // {name:"存量新签",value:0,itemStyle:{color:"rgba(54, 255, 243, 1)"}},
    // {name:"存量续签",value:0,itemStyle:{color:"rgba(195, 34, 252, 1)"}},
    ]
  }
)
let centerList=reactive({
    header:[
        {key:'lb',name:"类别"},
        {key:'yhq',name:"已换签"},
        {key:'whq',name:"未换签"},
        {key:'hj',name:"合计"},
    ],
    xuhao:false,
    list:[
        // {lb:"郑州鑫苑名家",yhq:"10",whq:"10",hj:"10"},

    ]
   }
)
let rightList=reactive({
    header:[
        {key:'khmc',name:"客户名称"},
        {key:'xmmc',name:"项目"},
        {key:'fwdqr',name:"服务到期日"},
        {key:'cp',name:"产品"},
    ],
    list:[
        // {xmmc:"",dqrzl:"",rzlts:"",dfzc:""},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
    ]
   }
)


const getData=()=>{
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})
  const lastDay=getLastDayOfMonth(props.date,props.dateM)

  two1.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  two1.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]
  two1.chartExtRequest.filter[2].value=[dateRatio.value]

  two2.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  two2.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]
  two2.chartExtRequest.filter[2].value=[dateRatio.value]


  
   getDataFilter(two1).then(res=>{
    let dataObj= filterData({
            je:"金额",
              sl:"求和",
              producttype:"producttype",

        },res)

    loadingArr[0]=false;
    console.log(dataObj)
    let a=[];
    let a1=dataObj.find(e=>e.producttype=='A版')
    if(a1)a.push(a1)
    let a2=dataObj.find(e=>e.producttype=='B版')
    if(a2)a.push(a2)
    let a3=dataObj.find(e=>e.producttype=='C版')
    if(a3)a.push(a3)
    updataChart(a)

   })
   getDataFilter(two2).then(res=>{
    let dataObj= filterData({
          billtype:"billtype",
          money:"money"
        },res)
        console.log(dataObj)
        leftObj.data=[]

        // if(!dataObj[2]){
        //   leftObj.data[0].value=0
        // leftObj.data[1].value=0
        // leftObj.data[2].value=0
        // }else{
        //   leftObj.data[0].value=parseFloat(dataObj[0].money)
        // leftObj.data[1].value=parseFloat(dataObj[1].money)
        // leftObj.data[2].value=parseFloat(dataObj[2].money)
        // }
        dataObj.forEach((e,index)=>{
          if(e.billtype.indexOf("/万")>-1){
            e.billtype=e.billtype.split('/')[0]
          }
          leftObj.data.push({name:e.billtype,value:parseFloat(e.money),itemStyle:colors[index].itemStyle})
        })
        // itemStyle
        // console.log(leftObj)
    loadingArr[1]=false;

   })
  //  getDataFilter(two3).then(res=>{
  //   let dataObj= filterData({
  //           yhqhtfs:"已换签-合同份数",
  //           yhqje:"已换签-金额",
  //           whqhtfs:"未换签-合同份数",
  //           whqje:"未换签-金额"
  //       },res)[0]
  //       console.log(dataObj)
  //       let total=parseFloat(dataObj.yhqhtfs)+parseFloat(dataObj.whqhtfs)
  //       let totalJ=parseFloat(dataObj.yhqje)+parseFloat(dataObj.whqje)
  //       centerList.list[0]={lb:"合同份数",yhq:dataObj.yhqhtfs,whq:dataObj.whqhtfs,hj:total}
  //       centerList.list[1]={lb:"数量比例",yhq:Math.round(dataObj.yhqhtfs/total*100)+"%",whq:Math.round(dataObj.whqhtfs/total*100)+"%",hj:"100%"}
  //       centerList.list[2]={lb:"金额(万元)",yhq:Math.round(dataObj.yhqje),whq:Math.round(dataObj.whqje),hj:totalJ}
  //       centerList.list[3]={lb:"金额比例",yhq:Math.round(dataObj.yhqje/totalJ*100)+"%",whq:Math.round(dataObj.whqje/totalJ*100)+"%",hj:"100%"}

  //   loadingArr[2]=false;

  //  })
  getDataFilter(tianbao).then(res=>{
    let dataObj= filterData({
      
    lb:"类别",
    yhq:"已换签",
    whq:"未换签",
    hj:"合计"

        },res)
        dataObj.forEach(e=>{
          if(e.yhq.indexOf("%")==-1){
            e.yhq= Math.round(parseFloat(e.yhq))
          }else{
            e.yhq= Math.round(parseFloat(e.yhq))+"%"

          }
          if(e.whq.indexOf("%")==-1){
            e.whq= Math.round(parseFloat(e.whq))
          }else{
            e.whq= Math.round(parseFloat(e.whq))+"%"

          }
           if(e.hj.indexOf("%")==-1){
            e.hj= parseFloat(Math.round(e.hj))
           }
        })
        centerList.list=dataObj

    loadingArr[2]=false;

   })
   getData2()
}
const getData2=()=>{
  loadingArr[3]=true;

   getDataFilter(qudao.value=='1'?two4:two5).then(res=>{
    let dataObj= filterData({
            fwdqr:"服务到期日",
          khmc:"客户名称",
          xmmc:qudao.value=='1'?"项目名称":"项目",
          price:"price",
          cp:"产品"
    },res)
    rightList.list=dataObj
    loadingArr[3]=false;
   })
}

const chartRef=ref(null)
let myChart;
const updataChart=(data)=>{
  const option = {
    grid: {
      left: "6%", // 图表距离容器左边界的距离
      right: "0", // 图表距离容器右边界的距离
      top: "25%", // 图表距离容器上边界的距离
      bottom: "10%", // 图表距离容器下边界的距离
      containLabel: true, // 是否包含坐标轴的刻度标签
    },
    color:["rgba(28, 118, 253, 1)","rgba(76, 201, 255, 1)"],
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      crossStyle: {
        color: '#999'
      }
    }
  },
  legend: {
    show:true,
    top: "5%", // 图例放在右侧
    right: "5%", // 图例放在右侧
    itemWidth: 10, // 图例图标的宽度
    itemHeight: 10, // 图例图标的高度
    symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）
    textStyle:{
      color:"#fff",
      fontSize:isMobile()?20:12
    }
  },
  xAxis: [
    {
      type: 'category',
      data: data.map(e=>e.producttype),
      axisPointer: {
        type: 'shadow'
      },
      axisLabel:{
        color:"#fff",
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        color:"#000",
        show:true,
      }, 
      axisTick:{
        show:false,
      },
      splitLine:{
      }
    }
  ],
  yAxis: [
    {
      type: 'value',
      axisLabel: {
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        lineStyle: {
          // type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    },
    {
      type: 'value',
      axisLabel: {
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        lineStyle: {
          // type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    }
  ],
  series: [
    {
      name: '金额/万元',
      type: 'bar',
      data: data.map(e=>e.je),
      barMinHeight:5,
      barWidth:18,
        barGap:"50%"
    },
    {
      name: '客户数量',
      type: 'bar',
      data: data.map(e=>e.sl),
      barWidth:18,
      barMinHeight:5,
      barGap:"50%"

    },
  ]
};
  myChart.setOption(option);
}

watch(()=>props.date,async (find)=>{
    console.log("twodate",find)
  getData()
},{immediate:true})
watch(()=>props.dateM,async (find)=>{
    console.log("twodateM",find)
    getData()

})

onMounted(async () => {
  myChart = echarts.init(chartRef.value)

  window.addEventListener('resize', () => {
    myChart.resize()
  })
});
</script>
<style lang="less" scoped>
.con{
    display: flex;
    // gap: 1vw;
    flex-direction: column;
    background: linear-gradient(0deg, rgba(0, 50, 123, 0.238) 10.46%, rgba(47, 61, 82, 0.0619346) 100%);
    box-shadow: 0px 5px 20px 0.5px rgba(43, 46, 52, 0.56) inset;
    border: 1px solid rgba(72, 189, 255, 0.7);
    border-radius: .6rem;
    position: relative;
    .con-body{
      display: flex;
      .c{
        // flex: 1;
        width: 25%;
        display: flex;
        &:nth-child(4){
          // width: 25vw;
        }
   
        .c-view {
          width: 100%;
          // width: 18vw;

          .chart{
            width: 100%;
            height: 20vh;
          }
          .title {
            color: #fff;
            font-family: YouSheBiaoTiHei;
            font-size: 2.2rem;
          }
        }
        .c-view-r {
          // width: 25vw;

          width: calc(100% - 1vw);
          // width:100%;
        }
        &:nth-child(3){
        //  flex: 0;
        //   .c-view {
        //     width: 40rem;
        //   }
        }
      }
      .line{
        margin: 0 1vw;
        width: 2px;
        height: 18.4rem;
        background: linear-gradient(180deg, rgba(16, 35, 69, 0.05) 0%, #214382 47.34%, rgba(33, 67, 130, 0) 98.2%);
      }
    }
}
.radioTop{
  position: absolute;
     top: 2rem;
     left: 20rem;
}
.radioRight{
  width: 100%;
  padding: 0 2rem;
  display: flex;
}
.radio{
    // border: 1px solid rgba(49, 151, 246, 1);
    :deep(.ed-radio__label){
        color: rgba(63, 132, 255, 1);
        padding: 0rem 1rem;
        font-size: 1.4rem;
        box-sizing: border-box;
    }
    :deep(.ed-radio__input){
        display: none;
    }
    .ed-radio{
        flex: 1;
        border: 1px solid #48BDFF;
        height: 2.4rem;
        margin: 0;
        padding: .5rem 0;
        box-sizing: border-box;
        box-shadow: none;
        display: flex;
        align-items: center;
        justify-content: center;
        &:first-child{
            // border-left: 0px solid rgba(49, 251, 251, 1);
        }
        .ed-radio__label {
          color: #48BDFF;
        }
    }
    :deep(.is-checked){
      // background: rgba(42, 186, 255, 0.3);
      border: 1px solid #7FF8FF;
      .ed-radio__label{
        color: #7FF8FF;
      }
    }
}
</style>
