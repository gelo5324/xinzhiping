<template>
    <div class='right-container'>
        <Title text='合面新增'></Title>
        <div class="container-b">
            <div class="container-c" v-loading="loadingArr[0]">
                <Title2 text='合约面积'></Title2>
                <OneCon :data="data"></OneCon>
           </div>
           <div class="container-d">
            <TwoCon text="月推进" :data="dataYue" v-loading="loadingArr[1]"></TwoCon>
            <TwoCon text="周推进" :data="dataZhou" v-loading="loadingArr[2]"></TwoCon>
           </div>
           <Title2 text='各战区排名'></Title2>
           <div v-loading="loadingArr[3]" class="chart-container">
            <div class="chart"  ref="chartRef">
            </div>
           </div>
        
            <!-- <div class="table">
                 <div class="text">预算</div>
                 <div class="value" v-for="(item,index) in dataZhanqu" :key="index">{{ item.value1 }}</div>
            </div>
            <div class="table">
                 <div class="text">实现</div>
                 <div class="value" v-for="(item,index) in dataZhanqu" :key="index">{{ item.value1 }}</div>
            </div>
            <div class="table">
                 <div class="text">周推进</div>
                 <div class="value" v-for="(item,index) in dataZhanqu" :key="index">{{ item.value1 }}</div>
            </div> -->
       </div>

    </div>
</template> 

<script setup>
import * as echarts from 'echarts'
import { isMobile} from '@/utils/utils'
import { ref,watch,onMounted,nextTick,reactive  } from 'vue'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth,formatDate,getCurrentMonthFirstAndLastDay} from '../../utils'
import Title from './title.vue'
import Title2 from './title2.vue'
import OneCon from './oneCon.vue'
import TwoCon from './twoCon.vue'
import { getDataFilter } from '@/api/chart'
import right1Json  from "@/views/customPage/json/ttyjkb/right1.json";
import right2Json  from "@/views/customPage/json/ttyjkb/right2.json";
import right3Json  from "@/views/customPage/json/ttyjkb/right3.json";
import right4Json  from "@/views/customPage/json/ttyjkb/right4.json";


const loadingArr=reactive([
    true,
    true,
    true,
    true,])
 const props = defineProps({
    date: {
        type: Date,
    }
  })
  const data = ref([
  {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '预算',
        desc:"万m²"
    },
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '实现',
        tuijin:"",
        desc:"万m²"
    },
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '预实比',
        desc:"%"
        
    },

  ])
  const dataZhou = ref(
    [
        // {name:"01",value1:100,value2:300},
        // {name:"02",value1:200,value2:100},
        // {name:"03",value1:300,value2:200},
        // {name:"04",value1:400,value2:300},
        // {name:"05",value1:500,value2:100},
        // {name:"06",value1:600,value2:100}, 

    ]
  )
  const dataYue= ref([
    // {name:"01",value1:100,value2:300},
    // {name:"02",value1:200,value2:100},
    // {name:"03",value1:300,value2:200},
    // {name:"04",value1:400,value2:300},
    // {name:"06",value1:500,value2:100},
    // {name:"06",value1:600,value2:100},
    // {name:"07",value1:700,value2:300},
    // {name:"08",value1:800,value2:400},
    // {name:"09",value1:900,value2:500},
    // {name:"10",value1:1000,value2:600},
    // {name:"11",value1:1100,value2:700},
    // {name:"12",value1:1200,value2:800},  
   ])
   const dataZhanqu= ref([
    // {name:"河南战区",value1:100,value2:300,value3:100},
    // {name:"华中战区",value1:200,value2:100,value3:200},
    // {name:"华南战区",value1:300,value2:200,value3:300},
    // {name:"华东战区",value1:400,value2:300,value3:400},
    // {name:"东北战区",value1:500,value2:100,value3:500},
    // {name:"华西战区",value1:600,value2:100,value3:600},
    // {name:"招投标",value1:700,value2:300,value3:700},
    // {name:"战略合作",value1:800,value2:400,value3:800},
   ])
   let chartRef=ref(null)
   let myChart;
   let isonMounted=false;
const updateChart=()=>{
    let bound = chartRef.value.getBoundingClientRect()
const option = {
grid: {
  left: "5%", // 图表距离容器左边界的距离
  right: "5%", // 图表距离容器右边界的距离
  top: "3%", // 图表距离容器上边界的距离
  bottom: "0%", // 图表距离容器下边界的距离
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
formatter: function (params) {
              let result = params[0].name.split('\n')[0] + '<br/>';
              params.forEach(function (item) {
                  result += item.marker + item.seriesName + ': ' + item.value + '%<br/>';
              });

              
      return result;
}
},
legend: {
show:false,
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

  type: 'category',
  data:dataZhanqu.value.map((item)=>item.name.replace(/(.{2})(?!$)/g, `$1\n`)+'\n\n'+item.value1+'\n\n'+item.value2+'\n\n'+item.value3),
  axisLabel:{
    color:"#fff",
    show:true,

    textStyle:{
    color:"#fff",
    fontSize:isMobile()?20:12

   },
  //  formatter:(params)=>{
  //   return  params.replace(/(.{2})(?!$)/g, `$1\n`)
  //  }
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
    show:false,
    lineStyle: {
      color: "rgba(255,255,255,0.2)",
    }
  }
}
],
yAxis: [
{

  nameTextStyle:{
    color:"#fff"
  },
  type: 'value',
  axisLabel: {
    show:true,
    color:'rgba(255, 255, 255, 1)',
    textStyle:{
                color:"#fff",
                fontSize:isMobile()?20:12,
        },

        formatter: function (value) {
                    return value + '%';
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
    show: true,
    lineStyle: {
      type: "dashed", // 设置为虚线
      color: "rgba(255,255,255,0.2)",
    },
  },
}
],
series: [
{
  name: '物管事业部',
  type: 'bar',
  data:dataZhanqu.value.map(item=>item.value4),
  itemStyle:{
    color:new echarts.graphic.LinearGradient(
    0, 0, 0, 1, // 渐变起点和终点的坐标，这里表示从顶部到底部渐变
    [
        { offset: 0, color: '#00FFF6' }, // 渐变起始颜色
        { offset: 1, color: '#28BEFF' }  // 渐变结束颜色
    ]
    ),

  },
  barWidth: 10,
},




],
graphic: [
        {
            type: 'text',
            left: '5%',
            bottom: '0',
            style: {
                text: '预算\n\n实现\n\n周推进',
                fontSize: isMobile()?20:12,
                fill: '#63D6FF'
            }
        },
        {
            type: 'line',
            bottom: isMobile()?30:15,
            left: '4.5%',
            right:"10%",
            shape: {
                // 起点横坐标
                x1: 0, 
                // 起点和终点纵坐标相同，形成横线
                y1: 0, 
                // 终点横坐标
                x2: bound.width*0.9, 
                y2: 0
            },
            style: {
                // 线条颜色
                stroke: '#6C8097', 
                // 线条宽度
                lineWidth: 1 
            }
        },
        {
            type: 'line',
            bottom: isMobile()?70:38,
            left: '4.5%',
            right:"10%",
            shape: {
                // 起点横坐标
                x1: 0, 
                // 起点和终点纵坐标相同，形成横线
                y1: 0, 
                // 终点横坐标
                x2: bound.width*0.9, 
                y2: 0
            },
            style: {
                // 线条颜色
                stroke: '#6C8097', 
                // 线条宽度
                lineWidth: 1 
            }
        }
    ]
};
myChart.clear()
myChart.setOption(option);
}
const numberFormat=(value)=>{
 
 return parseFloat(parseFloat(value||0.0).toFixed('1'));
}
const getList=(newDate)=>{
    const date=formatDate(newDate);
const {firstDay,lastDay}=getCurrentMonthFirstAndLastDay(newDate);
        right1Json.chartExtRequest.filter[0].value= [date]
        right2Json.chartExtRequest.filter[0].value= [newDate.getFullYear()+'-01-01']
        right2Json.chartExtRequest.filter[1].value= [newDate.getFullYear()+'-12-31']

        right3Json.chartExtRequest.filter[0].value= [firstDay]
        right3Json.chartExtRequest.filter[1].value= [lastDay]
        right4Json.chartExtRequest.filter[0].value= [date]

       
        loadingArr[0]=true;
        loadingArr[1]=true;
        loadingArr[2]=true;

        getDataFilter(right1Json).then(res=>{
        let dataObj= filterData({
           v1: "开始时间",
            v2:"结束时间",
            v3:"权责现金利润-实现",
            v4:"权责现金利润-预算",
            v5:"权责现金利润-预实比",
            v6:"事业部",
            v7:"预算",
            v8:"实现",
            v9:"预实比",
            v10:"周推进",
        },res)
        console.log(dataObj)
        data.value[0].value1=numberFormat(dataObj[0].v4);
        data.value[1].value1=numberFormat(dataObj[0].v3);
        data.value[2].value1=Math.round(dataObj[0].v5*100)+'%';
        let tf=dataObj.find(e=>e.v6=="投发中心")
        let syb=dataObj.find(e=>e.v6=="物管事业部")
        let ztuij=numberFormat(parseFloat(tf.v10)+parseFloat(syb.v10));
        data.value[1].tuijin=ztuij;

        data.value[0].value2=numberFormat(tf.v7);
        data.value[0].value3=numberFormat(syb.v7);
        data.value[1].value2=numberFormat(tf.v8);
        data.value[1].value3=numberFormat(syb.v8);
        data.value[2].value2=Math.round(tf.v9*100);
        data.value[2].value3=Math.round(syb.v9*100);
        console.log(data.value)



        loadingArr[0]=false;
      })
      getDataFilter(right2Json).then(res=>{
        let dataObj= filterData({
           v1: "月推进",
            v2:"结束时间",
            v3:"月份",
            v4:"事业部",
            v5:"预算",
        },res)
        console.log(dataObj)
        loadingArr[1]=false;
        let tf=dataObj.filter(e=>e.v4=="投发中心").sort((a,b)=>a.v3-b.v3)
        let syb=dataObj.filter(e=>e.v4=="物管事业部").sort((a,b)=>a.v3-b.v3)

        dataYue.value=tf.map((e,index)=>{
           return {
            name:e.v3,
            value1:e.v1,
            value2:syb[index].v1,
           }
        })

    })
    getDataFilter(right3Json).then(res=>{
        let dataObj= filterData({
           v1: "周推进",
           v2: "周数",
           v3: "order_by",
           v4: "开始时间",
           v5: "结束时间",
           v6: "事业部",
           v7: "预算",
           v8: "实现",
        },res)
        console.log(dataObj)
        let tf=dataObj.filter(e=>e.v6=="投发中心").sort((a,b)=>a.v3-b.v3)
        let syb=dataObj.filter(e=>e.v6=="物管事业部").sort((a,b)=>a.v3-b.v3)

        dataZhou.value=tf.map((e,index)=>{
           return {
            name:e.v2,
            value1:e.v1,
            value2:syb[index].v1,
           }
        })
        loadingArr[2]=false;

    })
    getDataFilter(right4Json).then(res=>{
        let dataObj= filterData({
           v1: "开始时间",
           v2: "结束时间",
           v3: "事业部",
           v4: "预算",
           v5: "实现",
           v6: "周推进",
           v7:"预实比",

        },res)
        console.log(dataObj)

        dataZhanqu.value=dataObj.map((e,index)=>{
           return {
            name:e.v3,
            value1:numberFormat(e.v4),
            value2:numberFormat(e.v5),
            value3:numberFormat(e.v6),
            value4:Math.round(e.v7*100),
           }
        }).sort((a,b)=>b.value4-a.value4)
        console.log(dataZhanqu)
        loadingArr[3]=false;
        updateChart()

    })

}
  watch(() => props.date, (newDate) => {
     console.log(newDate);
     if(!isonMounted){
       let s=setInterval(()=>{
             if(isonMounted){
                clearInterval(s)
                getList(newDate)

             }
       },100)
    }else{
        getList(newDate)

    }
  }, { immediate: true })

  onMounted(async () => {
  myChart = echarts.init(chartRef.value)

  window.addEventListener('resize', () => {
    nextTick(() => {
        myChart.resize()
        updateChart()


    })
  })
  isonMounted=true
})
</script>

<style lang="less" scoped>
.right-container {
    width: 100%;
    height: 75vh; /* Changed to 20vh for better responsiveness */
    background: url('../../assets/ttyjkb/bg.png') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    display: flex;
    align-items: center;
    flex-direction: column;  /* Added to set the direction of flex items */
    .container-b{
        width: 100%;
        display: flex;
        flex-direction: column; 
        justify-content: space-between;
        height: calc(100% - 3rem);

    }
    .container-d{
        display: flex;
        width: 100%;
        .twoCon{
           &:nth-child(1){
                width: 59%;
            }
            &:nth-child(2){
                width: 39%;
            }
        }
   
    }
    .chart{
        width: 100%;
        height: 21vh;
        // background: red;
        display: flex;
        // margin-bottom: 2rem;
    }
    .table{
        // padding: 0 2rem;

        display: flex;
        // gap: 1vw;
        .text{
            font-size: 1.2rem;
            color:#63D6FF;
            width: 4.3vw;
            text-align: center;
        }
        .value{
            font-size: 1.2rem;
            color:white;
            width: 5vw;
            text-align: center;


        }
    }
}
</style>