<template>
    <div class="oneCon">
          <div class="textBody">
            <Text v-for="(item, index) in data" :key="index" :obj="item"></Text>
          </div>
        <template v-if="chart">

            <div class="chart"  ref="chartRef">

            </div>
        </template>
        <template v-else>
          <div class="jinduItemBody">
                <div class="tuli">
                      <div class="tul-item">
                          <div class="c"></div>
                          <div class="name">投发中心</div>
                      </div>
                      <div class="tul-item">
                          <div class="c"></div>
                          <div class="name">物管事业部</div>
                      </div>
                </div>
           
                    <ItemLine v-for="(item, index) in data" :key="index" :obj="item"></ItemLine>
          </div>
        </template>

    </div>
</template>

<script setup>
import * as echarts from 'echarts'
import { ref, watch,onMounted } from 'vue';
import Text from './text.vue';
import ItemLine from './itemLine.vue';
import { isMobile} from '@/utils/utils'
import { right } from '@antv/g2plot/lib/plots/sankey/sankey';

const props = defineProps({

    data: {
        type: Array,
        required: true
    },

    chart: {
        type: Boolean,
        default: false
    }
});
let myChart;
let chartRef=ref(null)
let isonMounted=false;
const updateChart=(dataObj)=>{
 if(!props.chart) return

const option = {
grid: {
  left: "1%", // 图表距离容器左边界的距离
  right: "5%", // 图表距离容器右边界的距离
  top: "25%", // 图表距离容器上边界的距离
  bottom: "5%", // 图表距离容器下边界的距离
  containLabel: true, // 是否包含坐标轴的刻度标签
},
color:["rgba(28, 118, 253, 1)","rgba(76, 201, 255, 1)"],
tooltip: {
trigger: 'axis',
axisPointer: {
  type: 'cross',
  crossStyle: {
    color: '#999'
  },
  label:{
    show: false,
  }
},
// formatter: function (params) {
//   console.log(params)
//               let result = params[0].name + '<br/>';
//               params.forEach(function (item) {
//                   result += item.marker + item.seriesName + ': ' + item.value + '万元<br/>';
//               });
//               result+= params[1].marker + '完成率: ' + prop.obj.wcl+ '<br/>';
//               result+= params[2].marker + '预预比: ' +   prop.obj.yyb + '<br/>';
              
//       return result;
// }
},
legend: {
show:true,
// left:"50%",
  itemWidth: 6, // 图例图标的宽度
  itemHeight: 6, // 图例图标的高度
  // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

  right:0,
textStyle:{
    color:"#fff",
    fontSize:isMobile()?20:12
}
},
xAxis: [
{
  type: 'value',

  axisLabel:{
    color:"#fff",
    show:true,

    textStyle:{
    color:"#fff",
    fontSize:isMobile()?20:12

}
  },
  axisLine:{
    color:"#000",
    show:true,
    lineStyle: {
      color: "rgba(255,255,255,0.2)",
    }
  }, 
  axisTick:{
    show:true,
  },
  splitLine:{
    show:true,
    lineStyle: {
      color: "rgba(255,255,255,0.2)",
    }
  }
}
],
yAxis: [
{
    // name:prop.obj.text,
    // nameGap:0,
    name:"单位：万元（数据截止上月）",

  nameTextStyle:{
    color:"#fff"
  },
  type: 'category',
  data:['物管事业部','投发中心'],

  axisLabel: {
    show:true,
    color:'rgba(255, 255, 255, 1)',
    textStyle:{
    color:"#fff",
    fontSize:isMobile()?20:12

}
  },
  axisLine:{
    show:false,

    lineStyle: {
      // type: "dashed", // 设置为虚线
      color: "rgba(255,255,255,0.2)",
    },
    show:true,
  }, 
  splitLine: {
    show: false,
    lineStyle: {
      type: "dashed", // 设置为虚线
      color: "rgba(255,255,255,0.2)",
    },
  },
},
{
  type: 'value',
  axisLabel: {
    show: false,
    color:'rgba(255, 255, 255, 1)',
    textStyle:{
    color:"#fff",
    fontSize:isMobile()?20:12

}
  },
  axisLine:{
    show: false,

    lineStyle: {
      // type: "dashed", // 设置为虚线
      color: "rgba(255,255,255,0.2)",
    },
    show:true,
  }, 
  splitLine: {
    show: false,
    lineStyle: {
      type: "dashed", // 设置为虚线
      color: "rgba(255,255,255,0.2)",
    },
  },
}
],
series: [
{
  name: '预算',
  type: 'bar',
  data:[props.data[0].value3, props.data[0].value2],
  itemStyle:{
    color:"#5AD8A6"
  },
  barWidth: 10,
},
{
  name: '实现',
  type: 'bar',
  data:[props.data[1].value3, props.data[1].value2],
  itemStyle:{
    color:"#FFC328"
  },
  barWidth: 10,
},
]
};
myChart.clear()
myChart.setOption(option);
}
watch(()=>props.data,async (find)=>{
    if(!isonMounted){
       let s=setInterval(()=>{
             if(isonMounted){
                clearInterval(s)
                updateChart()

             }
       },100)
    }else{
        updateChart()

    }
},{immediate:true,deep:true})

onMounted(async () => {
  if(!props.chart)return
  myChart = echarts.init(chartRef.value)

  window.addEventListener('resize', () => {
    myChart.resize()
  })
  isonMounted=true
})
</script>

<style lang='less' scoped>
.oneCon {
    width: 100%;
    display: flex;
    justify-content: space-between;
    align-items: center;
    color:white;
    gap:2rem;
    padding: 0 3rem;
    .textBody{
        display: flex;
        flex-direction: column;
        gap: 2rem;
 
    }
    .jinduItemBody{
        width: 100%;
        height: 100%;
        display: flex;
        flex-direction: column;
    }
    .tuli{
        display: flex;
        justify-content: space-between;
        .tul-item{
            display: flex;
            justify-content: center;
            align-items: center;
            gap: .5rem;
            .c{
                width: .8rem;
                height: .8rem;
                background: linear-gradient(117.03deg, rgba(0, 255, 246, 0.8) 42.746%,rgba(40, 190, 255, 0.8) 85.552%);
                border-radius: 50%;
            }
            .name{
                font-size: 1.2rem;
                color:white;
            }
            &:nth-child(2){
                .c{
                    background: rgb(241, 204, 92);                }
            }
        }
    }
    .chart{
        width: 100%;
        height: 16vh;
        // background: red;
        display: flex;
    }

}
</style>