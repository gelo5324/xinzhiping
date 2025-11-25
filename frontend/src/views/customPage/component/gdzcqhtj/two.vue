<template>
  <div class="con2">
    <Title text="去化详情"></Title>
    <div class="con-t con-t1">
        <div class="con-l" v-loading="loadingArr[0]">
          <title2 text="完成率"></title2>
          <div class="chart-one">
             <div class="chart-5" ref="chartRef1"></div>
             <div class="chart-text">
              <div class="text-body">
                  <div class="name">计划去化（万元）</div>
                  <div class="value"> {{formatNumber(Math.round(data1['计划去化']))}}</div>
              </div>
              <div class="text-body">
                  <div class="name">实际去化（万元）</div>
                  <div class="value"> {{formatNumber(Math.round(data1['实际去化']))}}</div>
              </div>
              </div>
        </div>
        </div>
        <div class="con-r" v-loading="loadingArr[1]">
          <title2 text="按时间"></title2>
          <div class="chart" ref="chartRef2"></div>
        </div>
    </div>
    <div class="con-t">
      <div class="con-l" v-loading="loadingArr[2]">
        <title2 text="按类型"></title2>
        <div class="chart" ref="chartRef3"></div>
      </div>
      <div class="con-r" v-loading="loadingArr[3]">
        <title2 text="按项目"></title2>
        <div class="chart" ref="chartRef4"></div>
      </div>
    </div>

    <div class="datecon">
      <el-radio-group v-model="dateRatio" @change="dateChange" class="radio radioTop" >
                        <el-radio  label="0">本周</el-radio>
                        <el-radio label="1">本月</el-radio>
                        <el-radio  label="2">今年</el-radio>
                    </el-radio-group>
                    <div class="time">时间筛选：</div>   
      <el-date-picker
        v-model="dateValue"
        type="daterange"
        range-separator="~"
        @change="changePicker"
        start-placeholder="开始时间"
        end-placeholder="结束时间"
        size="small" 
        class="picker"

      />
     </div>

  </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import Title2 from "./title2.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getCurrentWeekMonthYearFirstAndLastDay,formatDate} from '../../utils'

import { isMobile} from '@/utils/utils'
import two1 from "@/views/customPage/json/gdzcqhtj/two1.json";
import two20 from "@/views/customPage/json/gdzcqhtj/two20.json";
import two21 from "@/views/customPage/json/gdzcqhtj/two21.json";
import two22 from "@/views/customPage/json/gdzcqhtj/two22.json";
import two3 from "@/views/customPage/json/gdzcqhtj/two3.json";
import two4 from "@/views/customPage/json/gdzcqhtj/two4.json";


const twoArr=[two20,two21,two22]
const loadingArr=reactive([true,true,true,true])
const chartRef1=ref(null)
const chartRef2=ref(null)
const chartRef3=ref(null)
const chartRef4=ref(null)
let myChart1,myChart2,myChart3,myChart4;
const data1=ref({})
const updataChart1=(dataObj)=>{
  data1.value=dataObj
    const option = {
  title: {
    text: '{percent|'+(Math.round(dataObj['实际去化']/dataObj['计划去化']*100))+'%}\n{label|完成率}',
    left: 'center',
    top: 'center',
    textStyle: {
      fontSize: 12,
      textAlign: 'center',
      color:'rgba(25, 254, 254, 1)',
      rich: {
        percent: {
          textAlign: 'center',

          fontSize: 24,
          fontWeight: 'bold',
          color: 'rgba(25, 254, 254, 1)'
        },
        label: {
          textAlign: 'center',

          fontSize: 14,
          color: 'rgba(25, 254, 254, 1)'
        }
      }
    }
  },
  series: [
    {
      name: 'Progress',
      type: 'pie',
      radius: ['45%', '60%'],
      center:['50%','50%'],
      avoidLabelOverlap: false,
      roundCap: true, // 添加这一行
      label: {
        show: false,
      },
      labelLine: {
        show: false
      },
      data: [
      {
          value: 100-data1.value['实际去化']/data1.value['计划去化']*100,
          itemStyle: {
            color: 'rgba(255,255,255,0.2)'
          }
        },
        {
          value:data1.value['实际去化']/data1.value['计划去化']*100,
          itemStyle: {
            color: {
              type: 'linear',
              x: 0,
              y: 0,
              x2: 1,
              y2: 1,
              colorStops: [
                { offset: 0, color: '#4f7bfe' }, // 渐变起始色
                { offset: 1, color: '#3cebed' }  // 渐变结束色
              ]
            }
          }
        },
       
      ]
    }
  ]
};


  myChart1.clear()
  myChart1.setOption(option)
} 
const updataChart2=(dataObj)=>{
  const option = {
    grid: {
      left: '3%', // 图表距离容器左边界的距离
      right: '3%', // 图表距离容器右边界的距离
      top: '16%', // 图表距离容器上边界的距离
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
      data: ['计划去化金额','实际去化金额', '货值损溢', ],
      show: true,
      // left:"50%",
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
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
        data: dataObj.map(e=>e.date_value),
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
        name: '单位：万元',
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
      }
    ],
    series: [
      {
        name: '计划去化金额',
        type: 'bar',
        data:dataObj.map(e=>e['计划去化']),
        itemStyle: {
          color: 'rgba(34, 118, 252, 1)'
        },
        barWidth:20,
      },
      {
        name: '实际去化金额',
        type: 'bar',
        stack: 'stack',

        data: dataObj.map(e=>e['实际去化']),
        itemStyle: {
          color: 'rgba(54, 255, 243, 1)'
        },
        barWidth:20,
      },
      {
        name: '货值损溢',
        type: 'bar',
        stack: 'stack',

        data: dataObj.map(e=>e['货值损益']),
        itemStyle: {
          color: '#d7d7d7'
        },
        barWidth:20,
      },
     
    ]
  }
  myChart2.clear()
  myChart2.setOption(option)

}
const updataChart3=(dataObj)=>{
  const option = {
    grid: {
      left: '3%', // 图表距离容器左边界的距离
      right: '3%', // 图表距离容器右边界的距离
      top: '16%', // 图表距离容器上边界的距离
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
      show: true,
      // left:"50%",
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
      // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

      right: '5%',
      top: '0%',
      textStyle: {
        color: '#fff',
        fontSize: isMobile() ? 20 : 12
      }
    },
    xAxis: [
      {
        type: 'category',
        data: dataObj.map(e=>e['资产类型'].split('/')[1]),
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
        name: '单位：万元',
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
      }
    ],
    series: [
      {
        name: '实际去化金额',
        type: 'bar',
        data:dataObj.map(e=>e['去化金额']),
        label: {
          show: true,
          position: 'top',
          color: 'rgba(255, 255, 255, 1)',
        },
        itemStyle: {
          color: {
              type: 'linear',
              x: 0,
              y: 0,
              x2: 1,
              y2: 1,
              colorStops: [
                { offset: 0, color: '#4f7bfe' }, // 渐变起始色
                { offset: 1, color: '#3cebed' }  // 渐变结束色
              ]
            }
        },
        barWidth:20,
      },
     
    ]
  }
  myChart3.clear()
  myChart3.setOption(option)

}
const updataChart4=(dataObj)=>{
  const option = {
    grid: {
      left: '3%', // 图表距离容器左边界的距离
      right: '3%', // 图表距离容器右边界的距离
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
      data: ['计划去化金额','实际去化金额', '实际去化数量', ],
      show: true,
      // left:"50%",
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
      // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

      right: '5%',
      top: '0%',
      textStyle: {
        color: '#fff',
        fontSize: isMobile() ? 20 : 12
      }
    },
    xAxis: [
      {
        type: 'category',
        data: dataObj.map(e=>e['启动项目']),
        axisLabel: {
          color: '#fff',
          show: true,
          rotate: -45,

          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          },
          formatter: function (value,index) {
            if(value.length>4){
              return value.substr(0,4)+'...';
            }else{
              return value;
            }
          }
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
        name: '单位：万元',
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
        name: '单位：个',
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
        name: '计划去化金额',
        type: 'bar',
        data: dataObj.map(e=>e['计划去化']),
        itemStyle: {
          color: 'rgba(34, 118, 252, 1)'
        },
      },
      {
        name: '实际去化金额',
        type: 'bar',

        data: dataObj.map(e=>e['去化金额']),
        itemStyle: {
          color: '#f45d41'
        },
      },
      {
        name: '实际去化数量',
        type: 'line',
        yAxisIndex: 1,

        data: dataObj.map(e=>e['资产个数']),
        itemStyle: {
          color: 'rgba(54, 255, 243, 1)'
        },
      },
     
    ]
  }
  myChart4.clear()
  myChart4.setOption(option)

}
const dateObj=getCurrentWeekMonthYearFirstAndLastDay()
const dateValue=ref([dateObj.yearStart,dateObj.yearEnd])
const dateRatio=ref("2")
const dateChange=(date)=>{
  if(date==="0"){
    dateValue.value=[dateObj.weekStart,dateObj.weekEnd]
  }else if(date==="1"){
    dateValue.value=[dateObj.monthStart,dateObj.monthEnd]
  }else if(date==="2"){
    dateValue.value=[dateObj.yearStart,dateObj.yearEnd]
  }

}
const changePicker=(e)=>{
    dateRatio.value=""
}
watch(dateValue,()=>{
  console.log(dateValue.value)
  setTimeout(()=>{
    getList();
  },100)

})
const getList=()=>{
  loadingArr.forEach((e,index)=>{
    loadingArr[index]=true
  })
  let _date=dateValue.value;
  if(!_date){
    _date=["2023-01-01",dateObj.yearEnd]
  }
  const dateArray=_date.map(e=>formatDate(new Date(e)))
  console.log(dateArray)
  two1.chartExtRequest.filter[0].value=[dateArray[0]]
  two1.chartExtRequest.filter[1].value=[dateArray[1]]
  getDataFilter(two1).then(res=>{
    console.log(res)
    let dataObj=filterData(undefined,res)
    console.log(dataObj)
    loadingArr[0]=false
    updataChart1(dataObj[0])
  })

  let index=dateRatio.value;
  if(index==''){
    // 计算时间差
    const timeDiff = Math.abs(_date[1] - _date[0]);
    const daysDiff = Math.ceil(timeDiff / (1000 * 60 * 60 * 24));
    
    // 根据天数差设置index
    if(daysDiff <= 7){
      index = 0;
    } else if(daysDiff > 7 && daysDiff < 31){
      index = 1;
    } else {
      index = 2;
    }
  }

  const two=twoArr[index]
    two.chartExtRequest.filter[0].value=[dateArray[0]]
    two.chartExtRequest.filter[1].value=[dateArray[1]]
  getDataFilter(two).then(res=>{
    console.log(res)
    let dataObj=filterData(undefined,res)
    console.log(dataObj)
    loadingArr[1]=false
    dataObj.forEach(e=>{
      if(index==1){
        e.date_value=e['周开始时间']+'至'+e['周截止时间']
      }else if(index==2){
        let s=e['启动时间'].split(' ')[0];
        s=s.split('-');
        s=s[0]+'-'+s[1]
        e.date_value=s
      }
    })
    updataChart2(dataObj)
  })
  two3.chartExtRequest.filter[0].value=[dateArray[0]]
  two3.chartExtRequest.filter[1].value=[dateArray[1]]
  getDataFilter(two3).then(res=>{
    console.log(res)
    let dataObj=filterData(undefined,res)
    console.log(dataObj)
    loadingArr[2]=false
    updataChart3(dataObj)
  })
  two4.chartExtRequest.filter[0].value=[dateArray[0]]
  two4.chartExtRequest.filter[1].value=[dateArray[1]]
  getDataFilter(two4).then(res=>{
    console.log(res)
    let dataObj=filterData(undefined,res)
    dataObj.sort((a,b)=>b['去化金额']-a['去化金额'])
    console.log(dataObj)
    loadingArr[3]=false
    updataChart4(dataObj)
  })
}
onMounted(async () => {
  myChart1 = echarts.init(chartRef1.value)
  myChart2 = echarts.init(chartRef2.value)
  myChart3 = echarts.init(chartRef3.value)
  myChart4 = echarts.init(chartRef4.value)


  getList();
  window.addEventListener('resize', () => {
    myChart1.resize()
    myChart2.resize()
    myChart3.resize()
    myChart4.resize()
  })
});
</script>
<style lang="less" scoped>
.con2{
  position: relative;
    display: flex;
    // gap: 1vw;
    flex-direction: column;
    background: linear-gradient(0deg, rgba(0, 50, 123, 0.238) 10.46%, rgba(47, 61, 82, 0.0619346) 100%);
    box-shadow: 0px 5px 20px 0.5px rgba(43, 46, 52, 0.56) inset;
    border: 1px solid rgba(72, 189, 255, 0.7);
    border-radius: .6rem;
    position: relative;
    padding:0 2rem;

.con-t{
  display: flex;
  
  gap: 1vw;
  .con-l{
    border-radius:1rem;
    width: 30%;
    background: linear-gradient(360deg, rgba(57, 148, 254, 0) 12.54%, rgba(20, 80, 186, 0.28) 110.96%);
  }
  .con-r{
    width: 70%;
    background: linear-gradient(360deg, rgba(57, 148, 254, 0) 12.54%, rgba(20, 80, 186, 0.28) 110.96%);
    border-radius:1rem;

  }
  .chart-5{
    width: 50%;
    height: 23vh;
    // background: red;
  }
  .chart{
    width: 100%;
    height: 23vh;
    // background: red;
  }
}
.chart-one{
  display: flex;
  .chart-text{
    display: flex;
    flex-direction: column;
    justify-content: center;
    padding:  2rem;
    gap: 2rem;
    .text-body{
       padding: 1rem 2rem;    
       background: rgba(10, 60, 91, 0.5);  
      .name{
        font-size: 1.2rem;
        color: rgba(255, 255, 255, .8);
      }
      .value{
        font-size: 2.4rem;
        font-weight: bold;
      }
    }
  }
}
.radio{

// border: 1px solid rgba(49, 151, 246, 1);
:deep(.ed-radio__label){
    color: rgba(42, 186, 255, 1);
    padding:  1rem;
    font-size: 1.6rem;
    box-sizing: border-box;
}
:deep(.ed-radio__input){
    display: none;
}
.ed-radio{
    margin-right: 0;
    // border-left: 1px solid rgba(49, 151, 246, 1);
    height: 3rem;
    margin: 0 .6rem;
    box-sizing: border-box;
    background: url(../../assets/xdd/radio.svg) no-repeat;
    background-size:100% 100% ;

    &:first-child{
        // border-left: 0px solid rgba(49, 251, 251, 1);

    }
}
:deep(.is-checked){
  // background: rgba(42, 186, 255, 0.3);
  // border: 1px solid rgba(42, 186, 255, 1);
  background: url(../../assets/xdd/radio_checked.svg) no-repeat;
  background-size:100% 100% ;
    .ed-radio__label{
        color: rgba(255, 255, 255, 1);

    }
}
}
.datecon{
.time{
color: white;
font-size: 14px;
min-width: 60px;
margin-left: 1rem;
}
position: absolute;
top: 2rem;
left: 20rem;
display: flex;
align-items: center;
width: 62rem;
:deep(.ed-date-editor){


.ed-range-input{
                    color: white;

}

    box-shadow:none !important;
    border: 1px solid rgba(10, 69, 158, 1);
    background: rgba(14, 31, 65, 0.8);


}
}
}
</style>
