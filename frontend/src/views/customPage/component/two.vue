<template>
    <div class="two-body">
        <div class="left">
            <PieLeft v-for="(item,index) in leftList" :key="index" :data="item"></PieLeft>
        </div>
        <div class="center">
            <PieCen :data="cenData" style="padding-left: 2rem;"></PieCen>
            <div class="chart" ref="chartRef"></div>

        </div>
        <div class="right">
            <PieCen :data="rightData"></PieCen>
            <div class="zc">
                <div class="zc-left">
                   <div class="text">数量50   金额6018万元 </div>
                   <div class="text">数量50   金额6018万元 </div>
                   <div class="text">数量50   金额6018万元 </div>
                </div>
                <div class="zc-right">
                    <div class="text">不可售资产（新增+原有） </div>
                    <div class="text">置换工作计划中资产 </div>
                    <div class="text">新置换资产 </div>
               </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import {ref,reactive,onMounted} from "vue";
import PieLeft from "./pieLeft.vue";
import PieCen from "./pieCen.vue";
import * as echarts from 'echarts';

const leftList=reactive(
    [
    {title:"总额/万元",num:"193.2",desc:"是否可售",   data: [ { value: 20, name: '可售' },{ value: 40, name: '不可售' },  ],x:"万元"},
    {title:"总额/万元",num:"193.2",desc:"是否可售",   data: [ { value: 20, name: '可售' },{ value: 40, name: '不可售' },  ],x:"万元"},
    {title:"总额/万元",num:"193.2",desc:"是否可售",   data: [ { value: 20, name: '可售' },{ value: 40, name: '不可售' },  ],x:"万元"},
    {title:"总额/万元",num:"193.2",desc:"是否可售",   data: [ { value: 20, name: '可售' },{ value: 40, name: '不可售' },  ],x:"万元"},
    {title:"总额/万元",num:"193.2",desc:"是否可售",   data: [ { value: 20, name: '可售' },{ value: 40, name: '不可售' },  ],x:"万元"},
    {title:"总额/万元",num:"193.2",desc:"是否可售",   data: [ { value: 20, name: '可售' },{ value: 40, name: '不可售' },  ],x:"万元"},
    {title:"总额/万元",num:"193.2",desc:"是否可售",   data: [ { value: 20, name: '可售' },{ value: 40, name: '不可售' },  ],x:"万元"},
    {title:"总额/万元",num:"193.2",desc:"是否可售",   data: [ { value: 20, name: '可售' },{ value: 40, name: '不可售' },  ],x:"万元"},
])
const cenData=reactive({title:"总额/万元",num:"193.2",desc:"资产分类",   data: [ { value: 300,value2: 50, name: '车位' ,x:"个/套",x2:"万元"},{ value: 620, value2: 50,name: '储藏间' ,x:"个/套",x2:"万元"},{ value: 600,value2: 50, name: '其它类型' ,x:"个/套",x2:"万元"}  ]})
const rightData=reactive({title:"总额/万元",num:"193.2",desc:"资产分类",   data: [ { value: 300,value2: 50, name: '车位' ,x:"个/套",x2:"万元"},{ value: 620, value2: 50,name: '储藏间' ,x:"个/套",x2:"万元"},{ value: 600,value2: 50, name: '其它类型' ,x:"个/套",x2:"万元"}  ]})




const chartRef = ref(null);

onMounted(() => {
  const myChart = echarts.init(chartRef.value);

  const option = {
    grid: {
      left: "0%", // 图表距离容器左边界的距离
      right: "3%", // 图表距离容器右边界的距离
      top: "10%", // 图表距离容器上边界的距离
      bottom: "0%", // 图表距离容器下边界的距离
      containLabel: true, // 是否包含坐标轴的刻度标签
    },
    tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      crossStyle: {
        color: '#999'
      }
    }
  },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: ['鑫苑府', '郑州新城', '鑫苑名家', '盛世天玺', '汤泉世家'],
      axisLabel: {
        color: "rgba(201, 214, 229, 1)", // 设置坐标轴文字颜色为蓝色
        // interval: 10 // 设置刻度间隔为50
      },
      axisLine: {
      },
      axisTick:{
        show:false,
      }

    },
    yAxis: {
      type: 'value',
      axisLabel: {
        color: " rgba(255, 255, 255, .5)", // 设置坐标轴文字颜色为蓝色
        // interval: 10 // 设置刻度间隔为50
      },
      axisLine: {
        show:true
    },
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    },
    series: [
      {
        name: '数据',
        type: 'line',
        smooth: true, // 使折线平滑
        lineStyle: {
          width: 2,
          color: 'rgba(25, 254, 254, 1)',
        },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(25, 254, 254, 0.2)' },
            { offset: 1, color: 'rgba(25, 254, 254, 0)' }, // 渐变到透明
          ]),
        },
        itemStyle: {
          color: 'rgba(25, 254, 254, 1)', // 点的颜色
          borderColor: 'rgba(25, 254, 254, .3)', // 点的边框颜色
          borderWidth: 10,     // 点的边框宽度
        },
        symbolSize:5,
        data: [120, 132, 101, 134, 210],
      },
    ],
  };

  myChart.setOption(option);

  window.addEventListener('resize', () => {
    myChart.resize();
  });
});

</script>

<style lang="less" scoped>

.two-body{
    display: flex;
    gap: 2rem;
    margin-top: 3.4rem;
    .left{
        width: 79.7rem;
        height: 55.4rem;
        padding-top: 8.7rem;
        display: flex;
        flex-wrap:wrap;
        gap:9rem;
        padding: 8.7rem 4.3rem 0 4.3rem;
        // background: red;

    }
    .center{
        width: 48.7rem;
        height: 55.4rem;
        padding-top: 10rem;
        padding-left:2rem;


        // background: red;
 
        .chart{
            width: 44.5rem;
            height: 17.1rem;
            // background: red;
            margin-top: 9rem;


        }
    }
    .right{
        width: 48.7rem;
        height: 55.4rem;
        padding-top: 10rem;
        padding-left:4.8rem;
        // background: red;
 
        .zc{
            width: 38.2rem;
            height: 18rem;
            background: url('../assets/zc.svg') no-repeat;
            background-size: 100%;
            margin-top: 9.5rem;
            display: flex;
            &-left{
                width: 22rem;
                height: 100%;
                display: flex;
                flex-direction: column;
                font-family: DIN Alternate;
                font-size: 1.2rem;
                font-weight: 700;
                color: rgba(255, 255, 255, 1);
                padding-left: 2rem;
                letter-spacing: 0.05em;
                .text:nth-child(2){
                    margin-top: 5.5rem;
                }
                .text:nth-child(3){
                    margin-top: 4.5rem;
                }
            }
            &-right{
                width: 20rem;
                height: 100%;
                // background: rgba(255,255,255,0.2);
                font-family: PingFang SC;
                font-size: 1rem;
                font-weight: 400;
                display: flex;
                align-items: center;
                flex-direction: column;
                color: white;
                .text:nth-child(1){
                    margin-top: 2rem;
                }
                .text:nth-child(2){
                    margin-top: 5rem;
                }
                .text:nth-child(3){
                    margin-top: 4.5rem;
                }
            }



        }
    }
}

</style>