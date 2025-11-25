<template>
    <div class="xingbie-chart">
        <div class="left">
           <div class="bod">
                <div class="name">男性总人数</div>
                <div class="iconbody">
                    <div class="icon" :class="{s:data[0].bi>=20}"></div>
                    <div class="icon" :class="{s:data[0].bi>=40}"></div>
                    <div class="icon" :class="{s:data[0].bi>=60}"></div>
                    <div class="icon" :class="{s:data[0].bi>=80}"></div>
                    <div class="icon" :class="{s:data[0].bi>=100}"></div>
                       <div class="value">{{ data[0].value }}<span>人</span></div>
                <div class="valuebi">{{ data[0].bi }}%</div>
                </div>
             

           </div>
                <div class="bod">
                <div class="name">女性总人数</div>
                <div class="iconbody">
                     <div class="icon" :class="{s:data[1].bi>=20}"></div>
                    <div class="icon" :class="{s:data[1].bi>=40}"></div>
                    <div class="icon" :class="{s:data[1].bi>=60}"></div>
                    <div class="icon" :class="{s:data[1].bi>=80}"></div>
                    <div class="icon" :class="{s:data[1].bi>=100}"></div>
                    <div class="value">{{ data[1].value }}<span>人</span></div>
                <div class="valuebi">{{ data[1].bi }}%</div>
                </div>

           </div>
        </div>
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
        title:{text:"性别\n占比图",top:"center",left:"center",textStyle:{color:"#fff"}},

  tooltip: {
    trigger: 'item',
},
legend:{
      show:true,
      bottom:"0",
      itemWidth:10,
      itemHeight:10,
      textStyle:{
        fontSize:12,
        color:"#fff"
      }

    },

  series: [
    {
      type: 'pie',
      radius: ["70%", "80%"],
      color:["#8CC1FB",'#F78F2A'],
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
    },
    {
      type: 'pie',
      radius: ["40%", "60%"],

      itemStyle: {
                    color:"rgba(255,255,255,0.1)",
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
    console.log("1111",data)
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
    //  updataChart()
     window.addEventListener('resize', () => {
        
     myChart.resize()

  })
  isonMounted=true
  
})
</script>
<style lang="less" scoped>
.xingbie-chart{
    width: 29vw;
    height: 27vh;
    // background: red;
   display: flex;
   padding-left: 1rem;
   .left{
    display: flex;
    flex-direction: column;
    padding: 4rem 1rem;
    justify-content: space-between;
    .name{
      color: #8CC1FB;
      font-size: 1.4rem;
      margin-bottom: 1rem;
    }
    .iconbody{
      display: flex;
      gap:1rem;
      align-items: end;
      .icon{
        width: 2rem;
        height: 4.6rem;
        background: url('../../assets/rssjkb/n.png')no-repeat;
        background-size:100% 100%;
      }
      .s{
                background: url('../../assets/rssjkb/n_s.png')no-repeat;
        background-size:100% 100%;
      }
      
    }
    .value{
      font-size: 2.4rem;
      color:#fff;
      font-weight: bold;
      margin-left:1rem;
      span{
        font-size: 1.2rem;
      }

    }
    .valuebi{
      font-size:2.4rem;
      color:#fff;
      font-weight: bold;

    }
    .bod{
      &:nth-child(2){
         .icon{
  
        background: url('../../assets/rssjkb/nv.png')no-repeat;
        background-size:100% 100%;
      }
        .s{
                background: url('../../assets/rssjkb/nv_s.png')no-repeat;
        background-size:100% 100%;
      }
      }
    }
   }
}
   .chart{
       width: 14vw;
        height: 27vh;
    }

</style>