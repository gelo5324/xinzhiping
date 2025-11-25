<template>
        <div class="con">
            <div class="left" v-loading="loadingArr[0]">
                <Title text="用户统计"></Title>
                <ItemTop :list="leftList"></ItemTop>
                <ItemTop2 :list="leftList2"></ItemTop2>
                <div class="chart" ref="chartRef1"></div>
            </div>
            <div class="center" v-loading="loadingArr[1]">
                <Title text="营收统计"></Title>
                <ItemTop :list="centerList"></ItemTop>
                <ItemTop2 :list="centerList2"></ItemTop2>
                <div class="chart" ref="chartRef2"></div>

            </div>
            <div class="right" v-loading="loadingArr[2]">
                <Title text="营收分析"></Title>
                <div class="ly-body">

              
                <div class="llzh">流量转化</div>
                <div class="llzh-body">
                      <div class="llzh-item" v-for="(item,index) in rightObj1" :key="index">
                        <div class="value">{{ item.value }}</div>
                        <div class="name">{{ item.name }}</div>
                      </div>
                </div>
                <div class="llzh-body">
                      <div class="llzh-item" v-for="(item,index) in rightObj2" :key="index">
                        <div class="value v2">{{ item.value }}</div>
                        <div class="name">{{ item.name }}</div>
                      </div>
                </div>
              </div>
              <div class="ly-body">

                <div class="llzh">退款分析</div>
                <div class="llzh-body">
                      <div class="llzh-item" v-for="(item,index) in rightObj3" :key="index">
                        <div class="value v3">{{ item.value }}</div>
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
import ItemTop from "./itemTop.vue"
import ItemTop2 from "./itemTop2.vue"
import * as echarts from 'echarts';
import { getData } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import one1  from "../../json/xdd/one1.json";
import one2  from "../../json/xdd/one2.json";
import one3  from "../../json/xdd/one3.json";
import one4  from "../../json/xdd/one4.json";
import one5  from "../../json/xdd/one5.json";
import one6  from "../../json/xdd/one6.json";
import one7  from "../../json/xdd/one7.json";
import one8  from "../../json/xdd/one8.json";
import one9  from "../../json/xdd/one9.json";
import { isMobile} from '@/utils/utils'

import 'echarts-liquidfill';
const props=defineProps({
    date:Object
})
const rightObj1=reactive([
  {name:"访客数",value:"0"},
  {name:"下单人数",value:"0"},
  {name:"未下单人数",value:"0"},
  {name:"下单转化率",value:"0"},
]) 
const rightObj2=reactive([
  {name:"下单人数",value:"0"},
  {name:"支付人数",value:"0"},
  {name:"未支付人数",value:"0"},
  {name:"支付转化率",value:"0"},
]) 
const rightObj3=reactive([
  {name:"退款单数",value:"0"},
  {name:"退款金额",value:"0"},
  {name:"退款率",value:"0"},
]) 
const loadingArr=reactive([true,true,true])
const leftList=reactive([
    {name:"用户数",value:"0",desc:"个"},
    {name:"新增数",value:"0",desc:"个"},
    {name:"围合数",value:"0",desc:"个"},
])
const leftList2=reactive([
    {name:"员工数",value:"0",desc:"个"},
    {name:"新增员工数",value:"0",desc:"个"},
])
const centerList=reactive([
    {name:"销售额",value:"0",desc:"元"},
    {name:"订单数",value:"0",desc:"单"},
    {name:"支付人数",value:"0" ,desc:"个"},
])
const centerList2=reactive([
    {name:"员工订单金额",value:"0",desc:"元"},
    {name:"员工订单数",value:"0",desc:"个"},
])
watch(()=>props.date,async (find)=>{
    console.log("one",find)
    loadingArr.forEach((e,index)=>loadingArr[index]=true)
    await getOnMounted()

    one1.chartExtRequest.filter[0].value=[find.v1];
    one1.chartExtRequest.filter[1].value=[find.v2];

    one3.chartExtRequest.filter[0].value=[find.v1];
    one3.chartExtRequest.filter[1].value=[find.v2];

    one4.chartExtRequest.filter[0].value=[find.v1];
    one4.chartExtRequest.filter[1].value=[find.v2];

    one5.chartExtRequest.filter[0].value=[find.v1];
    one5.chartExtRequest.filter[1].value=[find.v2];

    one6.chartExtRequest.filter[0].value=[find.v1];
    one6.chartExtRequest.filter[1].value=[find.v2];

    one8.chartExtRequest.filter[0].value=[find.v1];
    one8.chartExtRequest.filter[1].value=[find.v2];

    one9.chartExtRequest.filter[0].value=[find.v1];
    one9.chartExtRequest.filter[1].value=[find.v2];

    getData(one1).then(res=>{
      let dataObj = filterData({
            yhs:"用户数",
            xzs:"新增数",
            xms:"项目数/自提点数"
          },res)[0]
          leftList[0].value=dataObj.yhs
          leftList[1].value=dataObj.xms
          leftList[2].value=dataObj.xzs

        getData(one2).then(res=>{
          let dataObj = filterData({
              name:"name",
              num:"num"
          },res)


          updataChart1(dataObj)
          loadingArr[0]=false;
        })
   })

   getData(one3).then(res=>{
    let dataObj = filterData({
            xse:"销售额",
            xds:"订单数",
            xdrs:"下单人数"
          },res)[0]
          centerList[0].value=dataObj.xse
          centerList[1].value=dataObj.xds
          centerList[2].value=dataObj.xdrs
       getData(one4).then(res=>{
        let dataObj = filterData({
                time:"time",
                xse:"销售额",
                dds:"订单数"
          },res)

          updataChart2(dataObj)
          loadingArr[1]=false;
      })
   })
   getData(one5).then(res=>{
    let dataObj = filterData({
                fks:"访客数",
                dds:"订单数",
                xdrs:"下单人数",
                xdje:"下单金额",
                zfrs:"支付人数",
                zfdds:"支付订单数",
                sjzfje:"实际支付金额",
                kdj:"客单价",
                fkzfl:"访客支付率",
                fkzfzhl:"访客-支付转化率",
                fkxdl:"访客下单率",
                fkxdzhl:"访客-下单转化率",
                xdzfl:"下单支付率",
                xdzfzhl:"下单-支付转化率",
                xdrszfzhl:"下单人数-支付转化率"
          },res)[0]
          rightObj1[0].value=dataObj.fks
          rightObj1[1].value=dataObj.xdrs
          rightObj1[2].value=dataObj.fks-dataObj.xdrs
          rightObj1[3].value=Math.round(dataObj.fkxdzhl*100)+"%"

          rightObj2[0].value=dataObj.xdrs
          rightObj2[1].value=dataObj.zfrs
          rightObj2[2].value=dataObj.xdrs-dataObj.zfrs
          rightObj2[3].value=Math.round(dataObj.xdrszfzhl*100)+"%"
          getData(one6).then(res=>{

            let dataObj = filterData({
                tkje: "退款金额",
                tkds:"退款单数",
                ddzfsl:"订单支付数量",
                tkl:"退款率"
              },res)[0]
              rightObj3[0].value=dataObj.tkds
              rightObj3[1].value=Math.round(dataObj.tkje)
              rightObj3[2].value=Math.round(dataObj.tkl*100)+"%"
            loadingArr[2]=false;
          })
   })
   getData(one7).then(res=>{
      let dataObj = filterData({
            num:"总员工数",
          },res)[0]
          leftList2[0].value=dataObj.num
   })
   getData(one8).then(res=>{
      let dataObj = filterData({
            num:"新增员工数",
          },res)[0]
          leftList2[1].value=dataObj.num
   })
   getData(one9).then(res=>{
      let dataObj = filterData({
            xse:"销售额",
            dds:"订单数",
          },res)[0]
          centerList2[0].value=dataObj.xse
          centerList2[1].value=dataObj.dds
   })
})
const dataHb=ref([-6,0])
const chartRef1=ref(null);
const chartRef2=ref(null);
const chartRef3=ref(null);
const chartRef4=ref(null);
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

const updataChart1=(data)=>{
    const option = {
    legend: {
      show: true,
      // data: [
      //   {
      //       name:'未消费',backgroundColor:'red'},
      //       {name:"消费一次",backgroundColor: '#ffffff'},
      //       {name:"留存用户",backgroundColor: '#ffffff'},
      //       {name:"回流用户",backgroundColor: '#ffffff'},
      //   ],
      itemWidth: isMobile()?20:10, // 图例图标的宽度
      itemHeight:  isMobile()?20:10, // 图例图标的高度
      orient: 'vertical',
      top: 'center',
      right: "10%",
      textStyle: {
        color: '#fff',
        fontSize:  isMobile()?20:10
      },
//       formatter: function(name) {
//     let data = option.series[0].data; // 假设所有图例项都属于第一个系列
//     let value = data.find(item => item.name === name)?.value;
//     return `${name}: ${value}(户)`; // 返回图例名称和数值
//   }
    },
    tooltip: {
        trigger: 'item',
    },
    title:{
      text:"用户分布\n统计图",
      top:"center",
      left:"center",
      textStyle: { // 文字配置
        color: "rgb(255,255,255)", // 文字颜色
        fontSize:  isMobile()?30:15, // 字号
        align: "center" // 对齐方式
      }
    },

    series: [
      {
        type: 'pie',
        radius: ['50%', '65%'],
        //   avoidLabelOverlap: false,
        //   roundCap: true, // 添加这一行
        label: {
          show: true,
          formatter:function(e){
            return Math.round(e.percent)+"%"
          },
          fontSize:  isMobile()?24:12,
          color: '#fff'
        },
        labelLine: {
          show: true,
          length:  isMobile()?12:6, // 第一段线的长度
          length2:  isMobile()?12:6 // 第二段线的长度
        },
        data: [
          {
            value: data.find(e=>e.name=='未消费').num,
            itemStyle: {
              color: 'rgba(0, 162, 255, 1)'
            },
            name: '未消费'
          },
          {
            value: data.find(e=>e.name=='消费一次').num,
            itemStyle: {
              color: 'rgba(0, 234, 255, 1)'
            },
            name: '消费一次'
          }
          ,
          {
            value: data.find(e=>e.name=='留存用户').num,
            itemStyle: {
              color: 'rgba(22, 200, 67, 1)'
            },
            name: '留存用户'
          }
          ,
          {
            value: data.find(e=>e.name=='回流用户').num,
            itemStyle: {
              color: 'rgba(238, 238, 238, 1)'
            },
            name: '回流用户'
          }
      
        ]
      }
    ]
  }
  myChart.setOption(option)

}
const updataChart2=(data)=>{
    const option = {
    grid: {
      left: '5%', // 图表距离容器左边界的距离
      right: '5%', // 图表距离容器右边界的距离
      top: '10%', // 图表距离容器上边界的距离
      bottom: '10%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(18, 155, 255, 1)'],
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
      show: true,
      itemWidth: isMobile()?20:10, // 图例图标的宽度
      itemHeight:  isMobile()?20:10, // 图例图标的高度
      textStyle: {
        color: '#fff',
        fontSize:  isMobile()?20:10
      },
    },
    xAxis: [
      {
        type: 'category',
        data:data.map(e=>{
          let s=e.time.split("-")
          if(s[2]){
            return s[1]+"."+s[2]
          }else{
            return e.time
          }
      }),
        axisPointer: {
          type: 'shadow'
        },
        axisLabel: {
          color: 'rgba(67, 150, 210, 1)',
          fontSize: isMobile()?24:12,
          
        },
        axisLine: {
            lineStyle: {
            // type: 'dashed', // 设置为虚线
            color: 'rgba(49, 151, 246, .5)'
          },
          show: true
        },
        axisTick: {
          show: false
        },
        splitLine: {}
      }
    ],
    yAxis: [
      {
        type: 'value',
        axisLabel: {
          color: 'rgba(67, 150, 210, 1)',
          fontSize: isMobile()?24:12,

        },
        axisLine: {
          lineStyle: {
            // type: 'dashed', // 设置为虚线
            color: 'rgba(49, 151, 246, .5)',
          },
          show: true
        },
        splitLine: {
          show: false,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      },
      {
        type: 'value',
        axisLabel: {
          color: 'rgba(67, 150, 210, 1)',
          fontSize: isMobile()?24:12,

        },
        axisLine: {
          lineStyle: {
            // type: 'dashed', // 设置为虚线
            color: 'rgba(49, 151, 246, .5)',
          },
          show: true
        },
        splitLine: {
          show: false,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      },
    ],
    series: [
      {
        name: '销售额',
        type: 'bar',
        data:data.map(e=>e.xse),
        // label: {
        //   show: true,
        //   position: 'top',
        //   color: 'rgba(67, 150, 210, 1)',
        //   formatter: '¥{c}',
        //   fontSize: isMobile()?24:12,

        // },
        itemStyle: {
        normal: {
          color: new echarts.graphic.LinearGradient(
            0, 0, 0, 1, // 渐变方向，从上到下
            [
              { offset: 0, color: 'rgba(18, 155, 255, 1)' }, // 0% 处的颜色
              { offset: 1, color: 'rgba(18, 70, 255, 1)' } // 100% 处的颜色
            ]
          )
        }
        },
        // barWidth: 18,
        // barGap: '50%'
      },
      {
      name: '订单数',
      type: 'line',
      yAxisIndex: 1,
      data:data.map(e=>e.dds),
      itemStyle:{
        color:"rgba(240, 201, 101, 1)"
      }
    }
    ]
  }
  myChart2.setOption(option)

}

onMounted(async () => {
 
 myChart = echarts.init(chartRef1.value)
 myChart2 = echarts.init(chartRef2.value)



window.addEventListener('resize', () => {
  myChart.resize()
  myChart2.resize()

})
isonMounted=true
})


</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 1vw;
    .left,.center,.right{
        width: 32vw;
        height: 48vh;
        background: url('../../assets/xdd/itemBg.svg') no-repeat;
        background-size: 100% 100%;
        position: relative;
       .chart{
        width: 100%;
        height: 25vh;
       }

       .chart-body{
        display: flex;

       }
    
     
    }
    .right{
      color: white;
      display: flex;
      flex-direction: column;
        .ly-body{
          background: url('../../assets/xdd/rect1.svg') no-repeat;
          background-size: 100% 100%;
          margin: 3vh 4rem 0;
          padding: 2rem;
        }
        .llzh{
          font-size: 1.4rem;
        }
        .llzh-body{
          display: flex;
          justify-content: space-between;
          margin-top: 1.5rem;
          .llzh-item{
            display: flex;
            flex-direction: column;
            align-items: center;
            width: 15vw;
          }
          .value{
            font-size: 2.4rem;
            color: rgba(32, 246, 167, 1);
          }
          .v2{
            color: rgba(22, 218, 251, 1);
          }
          .v3{
            color: rgba(251, 178, 22, 1);
          }
          .name{
            font-size: 1.4rem;
          }
        }
      }
    
}
</style>
