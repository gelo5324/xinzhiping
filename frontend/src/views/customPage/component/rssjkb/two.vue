<template>
  <div class="two">
      <div class="bg" v-loading="loadingArr[0]">
          <Title text="人员流动趋势" :tips='shuoming["人员流动-外包人员"]'></Title>
          <div class="chart" ref="chartRef1"></div>
     </div>
      <div class="bg" v-loading="loadingArr[1]">
          <Title text="整体员工在岗情况" :tips='shuoming["整体员工在岗情况"]'></Title>
          <div class="chartTable">
            <twoItem v-for="(item, index) in twoItemData" :key="index" :item="item" />

          </div>
     </div>
      <div class="bg" v-loading="loadingArr[2]">
          <Title text="关键岗位离职情况" :tips='shuoming["关键岗位离职情况"]'></Title>
          <div class="textBody">
             <div class="icon"></div>
             <div class="text">
                <div class="item" v-for="(item, index) in rightData" :key="index">
                    <div class="name">{{ item.name }}</div>
                    <div class="value">{{ item.value }}</div>
                </div>
                <div class="line"></div>
             </div>
          </div>
                    <div class="chart2" ref="chartRef2"></div>

     </div>
  </div>
</template>

<script setup>
import { nextTick, onMounted, ref, reactive, watch } from 'vue'
import * as echarts from 'echarts'
import Title from './title.vue'
import { isMobile } from '@/utils/utils'
import twoItem from './twoItem.vue'
import { req } from '../wyfsjkb/req'
import {formatDate} from "../../utils"

const loadingArr=reactive([true,true,true])
const props=defineProps({
  date:Object
})
let chartRef1 = ref(null)
let chartRef2 = ref(null)
let myChart,
  myChart2;
  const shuoming=reactive({
    "人事风险":"",
    "人员流动-外包人员":"",
    "整体员工在岗情况":"",
    "关键岗位在岗情况":"",
    "关键岗位离职情况":"",
  })
const twoItemData=ref([
  {text:"董办",value1:0,value2:0,color:"#FF9827"},
  {text:"投发",value1:0,value2:0,color:"#00FFF6"},
  {text:"财务",value1:0,value2:0,color:"#00A2FF"},
  {text:"组织",value1:0,value2:0,color:"#FE6867"},
  {text:"物管",value1:0,value2:0,color:"#7D5AFB"},
  {text:"商管",value1:0,value2:0,color:"#F4DB00"},
  {text:"多经",value1:0,value2:0,color:"#46C648"},
  {text:"科技",value1:0,value2:0,color:"#FF9827"},
])
const rightData=reactive([
  {name:"年度离职",value:0},
  {name:"集团岗位",value:0},
  {name:"业务岗位",value:0},
  {name:"项目岗位",value:0},
])
  watch(()=>props.date,(date)=>{
        console.log(date)
        const  deadline=formatDate(props.date);
        const  year_start=props.date.getFullYear()+"-01-01"
        const  year_start_month=props.date.getFullYear()+"-01"
       let params = {
        deadline,
        year_start,
        year_start_month,
      }
                loadingArr[0]=true;
                loadingArr[1]=true;
                loadingArr[2]=true;

        req({ key: 'hr_person_flow_trend_resignation', params }).then(result1 => {
         req({ key: 'hr_person_flow_trend_onduty', params }).then(result2 => {
         req({ key: 'hr_person_flow_trend_entry', params }).then(result3 => {
                loadingArr[0]=false;
                let length=Math.max(Math.max(result3.data.length,result1.data.length),result2.data.length);
                let data=[]
                for(let index =0; index<length;index++){
                   let e={}
                   let d1=result1.data[index];
                   let d2=result2.data[index];
                   let d3=result3.data[index];

                                   console.log(d1,d2,d3)

                    e.xAxis=d1?d1['月份']:(d2?d2['月份']:d3['月份']);
                    e.value1=d3?d3['数量']:0
                    e.value2=d1?d1['数量']:0
                    e.value3=d2?d2['数量']:0
                    data.push(e)
                }
           
                
                updateChart(data)


         })
         })
        })
                 req({ key: 'hr_overall_employee_onduty', params }).then(result => {
                    loadingArr[1]=false;
                    result.data.forEach((e,index)=>{
                      e.text=e['部门']
                      e.value1=e['在岗人数']
                      e.value2=e['总人数']
                      e.color=twoItemData.value[index].color||twoItemData.value[0].color;
                    })
                    twoItemData.value=result.data
                    console.log(result.data)

                 })
        req({ key: 'hr_key_position_resign_card', params }).then(result => {
          const data=result.data[0];
          rightData[0].value=data['集团离职数']+data['集团离职数']+data['项目离职数']
          rightData[1].value=data['集团离职数']
          rightData[2].value=data['业务离职数']
          rightData[3].value=data['项目离职数']

                  req({ key: 'hr_key_position_resign_bar', params }).then(result => {
                              loadingArr[2]=false
                              updateChart2(result.data)

                  })
      })
   
              req({ key: 'hr_person_describe_text', params:{deadline} }).then(result => {
                       let data=result.data||[];
                       console.log(data)
                       shuoming['人员流动-外包人员']=data.find(e=>e?.业务模块=='人员流动-外包人员')?.说明||'';
                       shuoming['整体员工在岗情况']=data.find(e=>e?.业务模块=='整体员工在岗情况')?.说明||'';
                       shuoming['关键岗位离职情况']=data.find(e=>e?.业务模块=='关键岗位离职情况')?.说明||'';
                       console.log(shuoming)

                  })
      },{immediate:true})
const updateChart = (data) => {
  const option = {
    grid: {
      left: '6%', // 图表距离容器左边界的距离
      right: '6%', // 图表距离容器右边界的距离
      top: '25%', // 图表距离容器上边界的距离
      bottom: '5%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(76, 201, 255, 1)', 'rgba(28, 118, 253, 1)'],
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross',
        crossStyle: {
          color: '#999'
        },
        label: {
          show: false
        }
      }
    },
    legend: {
      data: ['入职','离职', '在职', ],
      show: true,
      // left:"50%",
      itemWidth: 6, // 图例图标的宽度
      itemHeight: 6, // 图例图标的高度
      // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

      right: '5%',
      top: '5%',
      textStyle: {
        color: '#fff',
        fontSize: isMobile() ? 20 : 12
      }
    },
    xAxis: [
      {
        type: 'category',
        data: data.map(e=>e.xAxis),
        axisLabel: {
          color: '#fff',
          show: true,

          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          },
          // formatter: function (value,index) {
          //   return data[index].s;
          // }
        },
        axisLine: {
          color: '#000',
          show: true,
          lineStyle: {
            color: 'rgba(255,255,255,.4)'
          }
        },
        axisTick: {
          show: true
        },
        splitLine: {
          show: false,
          lineStyle: {
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    yAxis: [
      {
        name: '单位：人数(入离职)',
        // max:1000,

        nameTextStyle: {
          color: '#fff'
        },
        type: 'value',
        axisLabel: {
          show: true,
          color: 'rgba(255, 255, 255, 1)',
          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          }
        },
        axisLine: {
          show: false,

          lineStyle: {
            // type: "dashed", // 设置为虚线
            color: 'rgba(255,255,255,.4)'
          },
          show: true
        },
        splitLine: {
          show: true,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      },
         {
        name: '单位：人数(在职)',
       position: 'right',

        nameTextStyle: {
          color: '#fff'
        },
        type: 'value',
        axisLabel: {
          show: true,
          color: 'rgba(255, 255, 255, 1)',
          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          }
        },
        // max:10000,
        axisLine: {
          show: false,

          lineStyle: {
            // type: "dashed", // 设置为虚线
            color: 'rgba(255,255,255,.4)'
          },
          show: true
        },
        
        splitLine: {
          show: true,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    series: [
      {
        name: '入职',
        type: 'bar',
        stack: 'stack',
        data: data.map(e=>e.value1),
        itemStyle: {
          color: '#02FFFF'
        },

        barWidth: 10
      },

      {
        name: '离职',
        type: 'bar',
        data: data.map(e=>e.value2),
        itemStyle: {
          color: '#FF7A00'
        },
        // label:{
        //    show:true,
        //    position:'top',
        //    color:'#fff',
        //    formatter:(params)=>{
        //     return (parseFloat(props.data[params.dataIndex].value1)+parseFloat(props.data[params.dataIndex].value2)).toFixed(1)
        //   }
        // },
        barWidth: 10
      },
      {
        name: '在职',
        type: 'line',
        data: data.map(e=>e.value3),
              yAxisIndex: 1,  // 使用第一个 Y 轴（左侧）

        itemStyle: {
                    color: '#1C76FD'

        },
      }
    ]
  }
  myChart.clear()
  myChart.setOption(option)
}

const updateChart2 = (data) => {
  const option = {
    grid: {
      left: '6%', // 图表距离容器左边界的距离
      right: '6%', // 图表距离容器右边界的距离
      top: '25%', // 图表距离容器上边界的距离
      bottom: '5%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(76, 201, 255, 1)', 'rgba(28, 118, 253, 1)'],
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross',
        crossStyle: {
          color: '#999'
        },
        label: {
          show: false
        }
      }
    },
    legend: {
      // data: ['入职','离职', '在职', ],
      show: true,
      // left:"50%",
      itemWidth: 6, // 图例图标的宽度
      itemHeight: 6, // 图例图标的高度
      // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

      right: '5%',
      top: '5%',
      textStyle: {
        color: '#fff',
        fontSize: isMobile() ? 20 : 12
      }
    },
    xAxis: [
      {
        type: 'value',
        axisLabel: {
          color: '#fff',
          show: true,

          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          },
          // formatter: function (value,index) {
          //   return data[index].s;
          // }
        },
 
        axisLine: {
          color: '#000',
          show: true,
          lineStyle: {
             type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        },
        axisTick: {
          show: false
        },
         splitLine: {
          show: true,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    yAxis: [
      {
        name: '单位：人数',

        nameTextStyle: {
          color: '#fff'
        },
         type: 'category',
        data: data.map(e=>e.month),
        axisLabel: {
          show: true,
          color: 'rgba(255, 255, 255, 1)',
          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          }
        },
         minorTick:{
          show:false,
        },
        axisLine: {
          show: true,

          lineStyle: {
            // type: "dashed", // 设置为虚线
            color: 'rgba(255,255,255,.4)'
          },
          show: true
        },
            axisTick: {
          show: false
        },
        splitLine: {
          show: false,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    series: [
      {
        name: '业务岗位',
        type: 'bar',
        stack: 'stack',
        data: data.map(e=>e['业务离职数']),
        itemStyle: {
          color: '#0092FF'
        },

        barWidth: 8
      },

      {
        name: '集团岗位',
        type: 'bar',
                stack: 'stack',
        data: data.map(e=>e['集团离职数']),
        itemStyle: {
          color: '#1FE0FF'
        },
        // label:{
        //    show:true,
        //    position:'top',
        //    color:'#fff',
        //    formatter:(params)=>{
        //     return (parseFloat(props.data[params.dataIndex].value1)+parseFloat(props.data[params.dataIndex].value2)).toFixed(1)
        //   }
        // },
        barWidth: 8
      },
      {
        name: '项目岗位',
                stack: 'stack',
        type: 'bar',
        data: data.map(e=>e['项目离职数']),
        itemStyle: {
          color: '#FEE17D'
        },
                barWidth: 8

      }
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
  //   let data=[
  //   { xAxis: '1月', value1: 261, value2: 175, value3: 6451 },
  //   { xAxis: '2月', value1: 548, value2: 536, value3: 6491 },
  //   { xAxis: '3月', value1: 512, value2: 454, value3: 6503 },
  //   { xAxis: '4月', value1: 438, value2: 508, value3: 6561 },
  //   { xAxis: '5月', value1: 328, value2: 337, value3: 6552 },
  // ]
  // updateChart(data);
  // data=[
  //   { xAxis: '1月', value1: 0, value2: 0, value3: 0 },
  //   { xAxis: '2月', value1: 0, value2: 0, value3: 0 },
  //   { xAxis: '3月', value1: 0, value2: 0, value3: 0 },
  //   { xAxis: '4月', value1: 0, value2: 0, value3: 0 },
  //   { xAxis: '5月', value1: 0, value2: 0, value3: 0 },
  // ]
})
</script>

<style lang="less" scoped>
.two {
  display: flex;
  justify-content: space-between;
  width: 100%;
  gap: 1vw;
  .bg{
    width:32vw;
    height:33vh;
    background: url('../../assets/rssjkb/bg.svg') no-repeat;
    background-size: 100% 100%; 
  }
  .chart {
        display: flex;
        width: 100%;
        height:calc(33vh - 4.9rem);
  }
  .chart2{
    display: flex;
    width: 100%;
    height:calc(33vh - 14rem);
    // background:red;
  }
  .chartTable {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(6vw, 1fr));
    width: 100%;
    height:calc(33vh - 4.9rem);
    padding: 1vw;
    gap: 1vw;
    
  }
  .textBody{
    width: 28vw;
    margin: 0 auto;
    height: 6.8rem;
    background: rgba(0, 87, 255, 0.15);
    border-radius: 5rem;
    margin-top: 2rem;
    display: flex;
    align-items: center;
    .icon{
         width: 4.4rem;
      height: 4.4rem;
      background: url('../../assets/rssjkb/ren.svg') no-repeat;
      background-size: 100% 100%;
      margin:0 2rem;
    }
    .text{
      width: 100%;
      display: flex;
      align-items: center;
      justify-content: space-between;
        padding-right: 3rem;
                  position: relative;

        .line{
          width: 1px;
          height: 4.4rem;
    background: rgba(0, 87, 255, 0.5);
          position: absolute;
          left:4vw;
        }
      .item{
        display: flex;
        flex-direction: column;
        align-items: center;
        color: #ffffff;    

        .name{
                  font-size: 1.2rem;
                  color: #bccdeb;
        }
        .value{
              font-size: 2.4rem;
                  color: #fff;
                  margin-top: -.5rem;
        }
      }
    }
    
  }

}


</style>