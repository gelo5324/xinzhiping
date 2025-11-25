<template>
        <div class="con">
            <div class="left" v-loading="loadingArr[0]">
                <Title text="设备统计"></Title>
                <ItemTop :list="leftList"></ItemTop>
                <div class="chart" ref="chartRef1"></div>
            </div>
            <div class="center" v-loading="loadingArr[1]">
                <Title text="营收统计"></Title>
                <ItemTop :list="centerList"></ItemTop>
                <div class="chart" ref="chartRef2"></div>

            </div>
            <div class="right" v-loading="loadingArr[2]">
                <Title text="运营分析"></Title>
                <ItemTop :list="rightList"></ItemTop>
                <div class="chart-body">
                    <div class="chart" ref="chartRef3"></div>
                    <div class="chart" ref="chartRef4"></div>
                </div>
                <div class="hb-body">
                    <div class="hb">
                        <div class="text">{{date.v3}}环比</div>
                        <div class="arrow" v-if=" dataHb[0]>=0"></div>
                        <div class="arrow2" v-else></div>
                        <div class="value" :class="{valuejiang:dataHb[0]<0}" >{{ dataHb[0] }}%</div>
                    </div>
                    <div class="hb">
                        <div class="text">{{date.v3}}环比</div>
                        <div class="arrow" v-if=" dataHb[1]>=0"></div>
                        <div class="arrow2" v-else></div>
                        <div class="value" :class="{valuejiang:dataHb[1]<0}" >{{ dataHb[1] }}%</div>
                    </div>
                </div>

            </div>
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import ItemTop from "./itemTop.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import ch_count  from "../../json/xcd/ch_count.json";
import chargeCount  from "../../json/xcd/charge_count.json";

import tianbao  from "../../json/xcd/tianbao.json";
import one1  from "../../json/xcd/one1.json";
import one2  from "../../json/xcd/one2.json";
import one3  from "../../json/xcd/one3.json";
import one4  from "../../json/xcd/one4.json";
import one4_2  from "../../json/xcd/one4_2.json";
import one4_3  from "../../json/xcd/one4_3.json";
import one5  from "../../json/xcd/one5.json";
import one6  from "../../json/xcd/one6.json";
import one7  from "../../json/xcd/one7.json";
import one8  from "../../json/xcd/one8.json";
import one9  from "../../json/xcd/one9.json";
import { isMobile} from '@/utils/utils'

import 'echarts-liquidfill';
const props=defineProps({
    date:Object
})
const loadingArr=reactive([true,true,true])
const leftList=reactive([
    {name:"接入项目",value:"-",desc:"个"},
    {name:"设备数量",value:"-",desc:"个"},
    {name:"插座数量",value:"-",desc:"个"},
])
const centerList=reactive([
    {name:"年度目标",value:"-",desc:"万元"},
    {name:"实收充值",value:"-",desc:"万元"},
    {name:"完成率",value:"-"},
])
const rightList=reactive([
    {name:"电费支出",value:"-",desc:"元"},
    {name:"充电次数",value:"-",desc:"次"},
    {name:"插座日均",value:"-",desc:"元"},
])
const dataHb=reactive([0,0])

watch(()=>props.date,async (find)=>{
    console.log("one",find)
    loadingArr.forEach((e,index)=>loadingArr[index]=true)
    await getOnMounted()
    one3.chartExtRequest.filter[1].value=[`${new Date().getFullYear()}-01-01`]  
    getDataFilter(one1).then(res=>{
      let dataObj= filterData({
              jrxm:"接入项目",
              sbsl:"设备数量",
              czsl:"插座数量"
          },res)[0]
          leftList[0].value=dataObj.jrxm
          leftList[1].value=dataObj.sbsl
          leftList[2].value=dataObj.czsl
          console.log(dataObj)
          getDataFilter(one2).then(res=>{
            let dataObj= filterData({
                cx:"池续",
                mm:"猛犸"
              },res)[0]
            updataChart1(dataObj)
            loadingArr[0]=false;
          })
   
   })

   getDataFilter(tianbao).then(res=>{
      let dataObj= filterData({
              v1:"年度目标",
  
          },res)[0]
          centerList[0].value=dataObj.v1

   getDataFilter(one3).then(res=>{
      let dataObj= filterData({
              ssczje:"实收充值金额",
              ndmb:"年度目标",
              wcl:"完成率"
          },res)[0]


          // centerList[0].value=Math.round(dataObj.ndmb);
          // centerList[1].value=Math.round(dataObj.ssczje)
          console.log(dataObj)
          const all=[];
          const array=[]
          all.push(new Promise((resolve)=>{
            
           getDataFilter(one4).then(res=>{
            let dataObj= filterData({
                name:"name",
                num:"num"
              },res)
              array.push(dataObj[0])
              resolve()
          })
         }))
         all.push(new Promise((resolve)=>{
            
            getDataFilter(one4_2).then(res=>{
             let dataObj= filterData({
                 name:"name",
                 num:"num"
               },res)
               array.push(dataObj[0])
               resolve()
           })
          }))
          all.push(new Promise((resolve)=>{
            
            getDataFilter(one4_3).then(res=>{
             let dataObj= filterData({
                 name:"name",
                 num:"num"
               },res)
               centerList[1].value=Math.round(dataObj[0].num)
               centerList[2].value=Math.round( centerList[1].value/centerList[0].value*100)+"%"

               array.push(dataObj[0])
               resolve()
           })
          }))
         Promise.all(all).then(e=>{
          loadingArr[1]=false;
          updataChart2(array)
        })
      })

   })

  // let  res = await getDataFilter(ch_count);
  // let dataObj=filterData({
  //            ch_count:"设备数量",
  //         },res)[0]

  //         chargeCount.chartExtRequest.filter[0].value=[find.v1]
  //         chargeCount.chartExtRequest.filter[1].value=[find.v2]
  // let  res2 = await getDataFilter(chargeCount);
  // let dataObj2=filterData({
  //       chargeCount:"chargeCount",
  //         },res2)[0]
  //         chargeCount.chartExtRequest.filter[0].value=[find.v5]
  //         chargeCount.chartExtRequest.filter[1].value=[find.v6]
  //         let  res3 = await getDataFilter(chargeCount);

  //         let dataObj3=filterData({
  //       chargeCount:"chargeCount",
  //         },res3)[0]

   const all=[]
   const allReqMap={
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
    // ch_count:dataObj.ch_count,
    // chargeCount:dataObj2.chargeCount,
    // chargeCountLast:dataObj3.chargeCount,
  };
   const allReq=[one5,one8,one9]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })
  //  one5.chartExtRequest.filter[0].value=[find.v1]  
  //  one5.chartExtRequest.filter[1].value=[find.v2]  

  //  one6.chartExtRequest.filter[0].value=[find.v1]  
  //  one6.chartExtRequest.filter[1].value=[find.v2]  

  //  one7.chartExtRequest.filter[0].value=[find.v1]  
  //  one7.chartExtRequest.filter[1].value=[find.v2]  
  //  one7.chartExtRequest.filter[2].value=[find.v4]  
  // //  one7.chartExtRequest.filter[3].value=[find.v4]  


  //  one8.chartExtRequest.filter[0].value=[find.v1]  
  //  one8.chartExtRequest.filter[1].value=[find.v2]  
  //  one8.chartExtRequest.filter[2].value=[find.v4]  
  //  one8.chartExtRequest.filter[3].value=[find.v5]  
  //  one8.chartExtRequest.filter[4].value=[find.v6]  

  //  one9.chartExtRequest.filter[1].value=[find.v1]  
  //  one9.chartExtRequest.filter[2].value=[find.v2]  
  //  one9.chartExtRequest.filter[3].value=[find.v4]  
  //  one9.chartExtRequest.filter[4].value=[find.v5]  
  //  one9.chartExtRequest.filter[5].value=[find.v6]  

   all.push(new Promise((resolve)=>{
    getDataFilter(one5).then(res=>{
      resolve()

      let dataObj= filterData({
                
    dfzc:"电费支出",
    cdcs:"充电次数",
    sjje:"实际金额",
    czrj:"插座日均"

              },res)[0]

              rightList[0].value=Math.round(dataObj.dfzc)
              rightList[1].value=Math.round(dataObj.cdcs)
              rightList[2].value=parseFloat(dataObj.czrj||0).toFixed(2)
    })
  }))
  // all.push(new Promise((resolve)=>{
  //   getDataFilter(one6).then(res=>{
  //     resolve()

  //     let dataObj= filterData({
  //                chargeCount:"充电次数"
  //             },res)[0]

  //             rightList[1].value=Math.round(dataObj.chargeCount||0)
  //   })
  // }))

  // all.push(new Promise((resolve)=>{
  //   getDataFilter(one7).then(res=>{
  //     resolve()

  //     let dataObj= filterData({
  //                chargeCount:"avg"
  //             },res)[0]
  //             rightList[2].value=parseFloat(dataObj.chargeCount||0)
  //   })
  // }))

  all.push(new Promise((resolve)=>{
    getDataFilter(one8,true).then(res=>{
      resolve()

      let dataObj= filterData({
                 bl:"当期盈利率",
                 rate:"环比",
              },res)[0]
           console.log(dataObj)
           dataHb[0]=Math.round((dataObj.rate||0)*100)
           updataChart3(dataObj)
    })
  }))
  all.push(new Promise((resolve)=>{
    getDataFilter(one9).then(res=>{
      resolve()

      let dataObj= filterData({
                 bl:"当期日均插座使用率",
                 rate:"环比",
                //  [
    // "当期日均插座使用率",
    // "同期日均插座使用率",
    // "环比"
// ]
              },res)[0]

              console.log(dataObj)

              dataHb[1]=Math.round((dataObj.rate||0)*100)

              updataChart4(dataObj)

    })
  }))
   Promise.all(all).then(e=>{
    loadingArr[2]=false;
   })
  
   
})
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

const updataChart1=(dataObj)=>{
    const option = {
    legend: {
      show: true,
      data: [
        {
            name:'池续',backgroundColor:'red'},
            {name:"猛犸",backgroundColor: '#ffffff'}
        ],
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
      text:"设备\n统计",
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
          formatter: '{d}%', // 显示标签名称和百分比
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
            value: dataObj.cx,
            itemStyle: {
              color: 'rgba(34, 118, 252, 1)'
            },
            name: '池续'
          },
          {
            value: dataObj.mm,
            itemStyle: {
              color: 'rgba(54, 255, 243, 1)'
            },
            name: '猛犸'
          }
        ]
      }
    ]
  }
  myChart.setOption(option)

}
const updataChart2=(dataObj)=>{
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
      show: false,
    },
    xAxis: [
      {
        type: 'category',
        data:dataObj.map(e=>e.name),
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
    ],
    series: [
      {
        name: '实收金额(元)',
        type: 'bar',
        data:dataObj.map(e=>parseFloat(e.num).toFixed(2)),
        label: {
          show: true,
          position: 'top',
          color: 'rgba(67, 150, 210, 1)',
          formatter: '¥{c}',
          fontSize: isMobile()?24:12,

        },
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
        barWidth: 18,
        barGap: '50%'
      }
    ]
  }
  myChart2.setOption(option)

}
const updataChart3=(dataObj)=>{
    const  option = {
    title:{
        text:"盈利率",
        top:"5%",
        left:"15%",
        textStyle: { // 文字配置
            color: "rgba(22, 218, 251, 1)", // 文字颜色
            fontSize: 15, // 字号
            align: "center" // 对齐方式
        }
    },
    series: [{
        type: 'liquidFill',
        radius: '50%', // 水波纹的半径，可以是百分比或像素值
        center: ['50%', '50%'], // 水波纹的中心位置，默认是图表的中心
        data: [parseFloat(dataObj.bl||0)], // 水波纹的数据，支持多个数据点
        backgroundStyle: {
            borderColor: 'transparent',
            borderWidth: 0,
            color: 'transparent' // 水波纹背景的颜色
        },
        outline: {
            borderDistance: 0,
            itemStyle: {
                borderColor: 'rgba(0, 224, 135, 1)',
                borderWidth: 2
            }
        },
        itemStyle:{
            color:'rgba(0, 224, 135, 1)',
                     opacity:0.5,                      // 透明度
                shadowBlur:10,                    // 水波阴影大小
                shadowColor:'rgba(0, 224, 135, 1)',                // 阴影颜色         
                shadowOffsetX:10,                 // 阴影水平偏移量
                shadowOffsetY:10,     
        },
        waveAnimation:false,
        label: {
            normal: {
                textStyle: {
                    color: '#ffffff',
                    fontSize: 20
                }
            }
        }
    }]
};
 
// 使用刚指定的配置项和数据显示图表。
myChart3.setOption(option);
}
const updataChart4=(dataObj)=>{
    const  option = {
        title:{
        text:"插座使用率",
        top:"5%",
        left:"15%",
        textStyle: { // 文字配置
            color: "rgba(22, 218, 251, 1)", // 文字颜色
            fontSize: 15, // 字号
            align: "center" // 对齐方式
        }
    },
    series: [{
        type: 'liquidFill',
        radius: '50%', // 水波纹的半径，可以是百分比或像素值
        center: ['50%', '50%'], // 水波纹的中心位置，默认是图表的中心
        data: [dataObj.bl||0], // 水波纹的数据，支持多个数据点
        backgroundStyle: {
            borderColor: 'transparent',
            borderWidth: 0,
            color: 'transparent' // 水波纹背景的颜色
        },
        outline: {
            borderDistance: 0,
            itemStyle: {
                borderColor: 'rgba(42, 186, 255, 1)',
                borderWidth: 2
            }
        },
        itemStyle:{
            color:'rgba(42, 186, 255, 1)',
                     opacity:0.5,                      // 透明度
                shadowBlur:10,                    // 水波阴影大小
                shadowColor:'rgba(42, 186, 255, 1)',                // 阴影颜色         
                shadowOffsetX:10,                 // 阴影水平偏移量
                shadowOffsetY:10,     
        },
        waveAnimation:false,
        label: {
            normal: {
                textStyle: {
                    color: '#ffffff',
                    fontSize: 20
                }
            }
        }
    }]
};
 
// 使用刚指定的配置项和数据显示图表。
myChart4.setOption(option);
}
onMounted(async () => {
 
 myChart = echarts.init(chartRef1.value)
 myChart2 = echarts.init(chartRef2.value)
 myChart3 = echarts.init(chartRef3.value)
 myChart4 = echarts.init(chartRef4.value)


window.addEventListener('resize', () => {
  myChart.resize()
  myChart2.resize()
  myChart3.resize()
  myChart4.resize()
})
isonMounted=true
})


</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 3rem;
    .left,.center,.right{
        width: 32vw;
        height: 39vh;
        background: url('../../assets/xcd/itemBg.svg') no-repeat;
        background-size: 100% 100%;
        position: relative;
       .chart{
        width: 100%;
        height: 25vh;
       }

       .chart-body{
        display: flex;

       }
       .hb-body{
        position: absolute;
        bottom: 1.5rem;
        display: flex;
        width: 100%;
        justify-content: center;

        .hb{
            display: flex;
            align-items: center;
            justify-content: center;
            width: 100%;
            .text{
               color:rgba(255, 255, 255, 1);
               font-size: 1.4rem;
               margin-right: 1rem;
            }
            .arrow{
                width: 0;
                height: 0;
                border-left: .5rem solid transparent;
                border-right: .5rem solid transparent;
                border-bottom: 1rem solid rgba(251, 87, 41, 1); 
                }
                .arrow2{
                width: 0;
                height: 0;
                border-left: .5rem solid transparent;
                border-right: .5rem solid transparent;
                border-top: 1rem solid rgba(94, 255, 90, 1); 
            }
            .value{
                margin-left: .5rem;

                font-size: 1.2rem;
                color:rgba(251, 87, 41, 1);
            }
            .valuejiang{
                color:rgba(94, 255, 90, 1);
            }

        }
       }
       
    }
}
</style>
