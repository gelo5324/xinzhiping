<template>
  <div class="pie-body">
         <div class="top" >
            <div class="chart" ref="chartRef"></div>
            <div class="txt">
                 <div class="title">{{data.title}}</div>
                 <div class="num">{{data.num}}</div>
                 <div class="desc">{{data.desc}}</div>
            </div>
         </div>
         <div class="text">
            <div v-for="(item,index) in data.data" :key="index" class="item"><span :style="{background:colorHanlder(index)}"></span>
             <div class="name"> {{item.name  }}</div>
             <div class="desc" :style="{color:colorHanlder(index)}"> {{item.value +item.x }}</div>
             {{item.value2+ item.x2 }}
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
const color=[
  "rgba(87, 145, 240, 1)",
  "rgba(239, 197, 99, 1)",
  "rgba(146, 210, 172, 1)",
]
const chartRef = ref(null); // 引用图表的 DOM 容器
const colorHanlder=(index)=>{
  return color[index]
}
onMounted(() => {
  const myChart = echarts.init(chartRef.value);

  const option = {

    tooltip: {
      trigger: 'item',
    },
    legend: {
      show:false
    },
    color,
    series: [
      {
        type: 'pie',
        radius: ['70%', '90%'], // 内半径和外半径
        label: {
          show: false,
        },
        itemStyle: {
          borderColor: '#091c2e', // 间隔的颜色
          borderWidth: 3,      // 扇形之间的间隔宽度
        },
        data: props.data.data,
    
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
     margin-left: 4.3rem;
     font-size: 1.2rem;
     color:rgba(188, 205, 235, 1);
     .item{
      display: flex;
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
        margin-right: .5rem;
      }
     }
   }
 
}
</style>