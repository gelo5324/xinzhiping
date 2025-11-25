<template>
    <div class="xueli-chart">
        <div class="chart" ref="chartRef"></div>
    </div>
</template>
<script setup>
import { ref, onMounted,watch } from 'vue'
import * as echarts from 'echarts'

const chartRef = ref(null)
let myChart;
const props=defineProps({
    data: {
        type: Array,
        default: () => []
    },
    color:[]
})
const updataChart=(data)=>{
  const option = {
        title:{text:"学历\n占比图",top:"center",left:"29%",textAlign:"center",textStyle:{color:"#fff"}},

  tooltip: {
    trigger: 'item',
},
legend:{
      show:true,
      right:"0",
      top:"center",
      itemWidth:10,
      itemHeight:10,
      orient:"vertical",
      textStyle:{
        fontSize:12,
        color:"#fff"
      },
      formatter: function (name) {
      let data = option.series[0].data;
            let total = 0;
            let value = 0;
            // 计算总和
            for (let i = 0; i < data.length; i++) {
                total += data[i].value;
                if (data[i].name === name) {
                    value = data[i].value;
                }
            }
            // 计算百分比
            let percent = Math.round((value / total) * 10000) / 100;
            return `${name}: ${value} (${percent}%)`;      }

    },

  series: [
    {
      type: 'pie',
      radius: ["63%", "75%"],
      center:["30%","50%"],
      color:["#00A2FF",'#00EAFF',"#ED6D68","#F7CD46","#27CF8D","#345BFF"],
      itemStyle: {
        borderWidth:2,
        borderColor:"#011b46"
      },
      label: {
          show: false,
          formatter: '{d}%', // 显示标签名称和百分比
          fontSize: 12,
          color: '#fff'
      },
      data: props.data
    }
  ]
};
myChart.clear()
myChart.setOption(option)

}
let isonMounted=false;
   watch(()=>props.data,(data)=>{
        if(!isonMounted){
            let s=setInterval(()=>{
                    if(isonMounted){
                        clearInterval(s)
                        updataChart(data)

                    }
              },100)
            }else{
                updataChart(data)

            }
      },{immediate:true,deep:true})
onMounted(() => {
     myChart = echarts.init(chartRef.value)
     updataChart()
     window.addEventListener('resize', () => {
        
     myChart.resize()

  })
  isonMounted=true
  
})
</script>
<style lang="less" scoped>
.xueli-chart{
    width: 29vw;
    height: 27vh;
}
   .chart{
    width: 29vw;
        height: 27vh;
    }

</style>