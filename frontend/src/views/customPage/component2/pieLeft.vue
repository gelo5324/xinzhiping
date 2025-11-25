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
         <div class="text"><div class="first"><span></span>{{ data.data[0].name }}</div><div class="num">{{ Math.round(data.data[0].value/(data.data[0].value+data.data[1].value)*100) }}%</div>{{ data.data[0].value+data.x }}</div>
         <div class="text text2"><div class="first"><span></span>{{ data.data[1].name }}</div><div  class="num">{{  Math.round(data.data[1].value/(data.data[0].value+data.data[1].value)*100) }}%</div>{{ data.data[0].value+data.x }}</div>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import * as echarts from 'echarts';
const props=defineProps({
    data:Object
})
const chartRef = ref(null); // 引用图表的 DOM 容器

onMounted(() => {
  const myChart = echarts.init(chartRef.value);

  const option = {

    tooltip: {
      trigger: 'item',
    },
    legend: {
      show:false
    },
    series: [
      {
        type: 'pie',
        radius: ['90%', '100%'], // 内半径和外半径
        label: {
          show: false,
        },
        data: props.data.data,
        itemStyle:{
            color: (params) => {
            const colorList = [
            {
                type: 'linear',
                x: 0,
                y: 0,
                x2: 0,
                y2: 1,
                colorStops: [
                { offset: 0, color: 'rgba(0, 255, 201, 0)' }, // 起始颜色
                  { offset: 1, color: 'rgba(0, 255, 201, 1)' }, // 结束颜色
                ],
              },
              {
                type: 'linear',
                x: 0,
                y: 0,
                x2: 0,
                y2: 1,
                colorStops: [
                  { offset: 0, color: 'rgba(255, 210, 120, 1)' }, // 起始颜色
                  { offset: 1, color: 'rgba(255, 227, 104, 0)' }, // 结束颜色
                ],
              },
            
            ];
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

.pie-body{
    width: 11rem;
   height: 17rem;
   .top{
        .chart{
            width: 10rem;
            height: 10rem;
            position: absolute;
            top: .4rem;
            left: .4rem;
       }
       display: flex;
       position: relative;
       width: 11rem;
       height: 11rem;
        border-radius: 50%;
        border: 1px rgba(255, 255, 255, 0.19) dashed;
      .txt{
        width: 11rem;
        height: 11rem;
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
    padding: 0 .6rem;
        .first{
            display: flex;
            align-items: center;
            width: 4rem;
        span{
            width: .5rem;
            height: .5rem;
            border-radius: 50%;
            background: rgba(255, 210, 120, 1);
            margin-right: .3rem;

        }
        }
        height: 2rem;
        border-radius: 0.5rem;
        color: rgba(188, 205, 235, 1);
        background: linear-gradient(90deg, rgba(45, 66, 107, .6) 0%, rgba(30, 45, 78, 0.413985) 83.1%, rgba(20, 31, 57, 0.0001) 100%);
        align-items: center;
        justify-content: space-between;
        display: flex;
        font-size: .8rem;

        .num{
            color:rgba(255, 210, 120, 1);
            font-weight: bold;
            font-size: 1rem;

        }
        margin-top: 1rem;

   }
   .text2{
    .first{
        span{
            background: rgba(109, 239, 251, 1);

        }
    }
    .num{
            color:rgba(109, 239, 251, 1)
        }
   }



}
</style>