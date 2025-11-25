<template>
  <div class="pie-body">
         <div class="top" >
            <div class="chart" ref="chartRef"></div>
            <div class="txt">
                 <div class="title">{{data.title}}</div>
                 <div class="num">{{formatNumber(data.num)}}<span class="wy">万元</span></div>
                 <div class="desc">{{data.desc}}</div>
            </div>
         </div>
         <div class="text">
            <div v-for="(item,index) in data.data" :key="index" class="item"><span :style="{background:colorHanlder(index)}"></span>
             <div class="name"> {{item.name  }}</div>
             <div class="desc" :style="{color:colorHanlder(index)}"> {{item.value2 +item.x }}</div>
             <div class="value">  {{formatNumber(item.value)+ item.x2 }}</div>
            </div>
         </div>         
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import * as echarts from 'echarts';
const props=defineProps({
    data:Object
})
function formatNumber(num) {
  num=num||0
  num=Math.round(num);
    return num.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
}
const color0=[

  "rgba(255, 210, 120, 1)",
  "rgba(0, 255, 201, 1)",
  "rgba(87, 145, 240, 1)",
  "rgba(119, 111, 255,1)",
  "rgba(0, 165, 185, 1)",
  "rgba(249, 103, 120, 1)",
  
]
const color=[
 
"rgba(255, 210, 120, 0.1)",
  "rgba(0, 255, 201, .1)",
  "rgba(87, 145, 240, .2)",
  "rgba(119, 111, 255,.2)",
  "rgba(0, 165, 185, .2)",
  "rgba(249, 103, 120, .2)",
]
const chartRef = ref(null); // 引用图表的 DOM 容器
const colorHanlder=(index)=>{
  return color0[index]
}
onMounted(() => {
  const myChart = echarts.init(chartRef.value);

  const option = {

    tooltip: {
      trigger: 'item',
      position: 'right', 
      formatter: function (params) {
        return `${params.marker} <br/> ${params.name}: ${formatNumber(params.value)}万元`;
      }
    },
    legend: {
      show:false
    },
    color,
    series: [
      {
        type: 'pie',
        radius: ['70%', '86%'], // 内半径和外半径
        label: {
          show: false,
        },
        data: props.data.data,
        itemStyle:{
            color: (params) => {
              const colorList = color.map((e,index)=>{
              
              return {
                  type: 'linear',
                  x: 0,
                  y: 0,
                  x2: 0,
                  y2: 1,
                  colorStops: [
                  { offset: index%2==0?1:0, color:color0[index] }, // 起始颜色
                    { offset:  index%2==0?0:1, color: color[index]}, // 结束颜色
                  ],
                }
              }
              
            )
            return colorList[params.dataIndex];
          }
        }
      },
    ],
  };

  // 使用配置项生成图表
  myChart.setOption(option);

  // 响应式调整图表大小
  window.addEventListener('resize', () => {
    myChart.resize();
  });
});
</script>

<style lang="less" scoped>
.wy{
    font-size: .8rem;
    margin-left: .2rem;
    letter-spacing: 0;
    color: white;
}
.pie-body{
  width: 48.7rem;
height: 16rem;
display: flex;
color: #fff;
align-items: center;
   .top{

        .chart{
            width: 15.4rem;
            height: 15.4rem;
            position: absolute;
       }
       display: flex;
       position: relative;
       width: 15.4rem;
       height: 15.4rem;
      .txt{
        pointer-events: none;
        width: 15.4rem;
        height: 15.4rem;
        position: absolute;
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        color: rgba(255, 255, 255, 0.6);
        font-size: 1rem;
        .num{
            font-family: PingFang SC;
            font-size: 1.8rem;
            font-weight: 600;
            color: white;


        }

      }
   }
   .text{
     margin-left: 3.3rem;
     font-size: 1.2rem;
     color:rgba(188, 205, 235, 1);
     .item{
      display: flex;
        align-items: center;
        margin-top:.5rem;
 
      span{
        width: .8rem;
        height:.8rem;
        border-radius: 50%;
        margin-right: .3rem;
     

      }
      .name{
        width: 6rem;
      }
      .desc{
        width: 6rem;
        text-align: right;
        margin-right: 2rem;
      }
      .value{
        width: 8rem;
        text-align: right;
        margin-right: 2rem;
      }
     }
   }
 
}
</style>