<template>
    <div class="two-body">
        <div class="left">
          <a @click="clickHandler1" href="javascript:void(0)" class="xiangqing-a" > <img class="xiangqing" :src="'assets/xiangqing.svg'"></a>

          <div class="left-top1" v-if="mobile"></div>
          <div class="left-top2" v-if="mobile"></div>
          <div class="left-top3" v-if="mobile"></div>
          <PieCen :data="rightData" v-if="rightData.data"></PieCen>
            <div class="down-t">
              <div class="down-t-left" ref="chartRef"></div>
              <div class="down-t-right">
                 <div class="table-header">
                     <div class="item">资产类型</div>
                     <div class="item">数量</div>
                     <div class="item">金额/万元</div>
                 </div>
                 <div class="table" v-for="(item ,index) in list" :key="index">
                      <div class="item">{{item.name}}</div>
                      <div class="item">{{item.value2}}</div>
                      <div class="item">{{formatNumber(item.value)}}</div>
                 </div>
              </div>
            </div>
        </div>
        <div class="center">
          <a @click="clickHandler2" href="javascript:void(0)" class="xiangqing-a" > <img class="xiangqing" :src="'assets/xiangqing.svg'"></a>
          <div class="top">
            {{ formatNumber(xyhzhzNum)}}<span class="wy">万元</span>
          </div>
          <div class="down">
               <div class="text">
                <div class="num">{{xyhzksNum.value2}}<span class="wy">个</span></div>
                  <div class="num">{{formatNumber(xyhzksNum.value)}}<span class="wy">万元</span></div>
               </div>
               <div class="text">
                <div class="num">{{xyhzbkswfxNum.value2}}<span class="wy">个</span></div>
                <div class="num">{{formatNumber(xyhzbkswfxNum.value)}}<span class="wy">万元</span></div>
               </div>
               <div class="text">
                <div class="num">{{xyhzbksyfxNum.value2}}<span class="wy">个</span></div>
                <div class="num">{{formatNumber(xyhzbksyfxNum.value)}}<span class="wy">万元</span></div>
               </div>
          </div>
        </div>
        <div class="right">
          <a @click="clickHandler3" href="javascript:void(0)" class="xiangqing-a" > <img class="xiangqing" :src="'assets/xiangqing.svg'"></a>

             <div class="right-top" v-if="mobile"></div>
            <PieCen :data="cenData" v-if="cenData.data"></PieCen>
            <PieCen2 :data="cen2Data"  v-if="cen2Data.data"></PieCen2>
        </div>
    </div>
</template>

<script setup>
import {ref,reactive,onMounted} from "vue";
import PieLeft from "./pieLeft.vue";
import PieCen from "./pieCen.vue";
import PieCen2 from "./pieCen2.vue";
import * as echarts from 'echarts';
import { getData } from '@/api/chart'
import yfxbks from '../json/yfxbks.json';
import yfxzhbt from '../json/yfxzhbt.json';
import xyhzhz from '../json/xyhzhz.json';
import xyhzks from '../json/xyhzks.json';
import xyhzbkswfx from '../json/xyhzbkswfx.json';
import xyhzbksyfx from '../json/xyhzbksyfx.json';
import wfxbks from '../json/wfxbks.json';
import wfxks from '../json/wfxks.json';
import { isMobile } from '@/utils/utils'

const mobile = ref(isMobile())

const clickHandler1=()=>{
  if(isMobile()){
    window.location.href = '/mobile.html#/de-link/Bb1dbtZE'
    
    return
  }
  window.open('/#/de-link/Bb1dbtZE')
}
const clickHandler2=()=>{
  
  if(isMobile()){
    window.location.href = '/#/custom/xyhzbb/4r4PRZUf'
    location.reload()

    return
  }
  window.open('/#/custom/xyhzbb/4r4PRZUf')
}
const clickHandler3=()=>{
  if(isMobile()){
    window.location.href = '/#/custom/wfxkszcbb/LvJzLHgq'
    location.reload()

    return
  }
  window.open('/#/custom/wfxkszcbb/LvJzLHgq')
}
function formatNumber(num) {
  num=num||0
  num=Math.round(num);
    return num.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
}
const xyhzhzNum=ref(0)

const cenData=reactive({title:"总额",num:"193.2",desc:"可售资产",   
// data: [ { value: 300,value2: 50, name: '车位' ,x:"个/套",x2:"万元"},{ value: 620, value2: 50,name: '储藏间' ,x:"个/套",x2:"万元"},{ value: 600,value2: 50, name: '其它类型' ,x:"个/套",x2:"万元"}  ]
})
const cen2Data=reactive({title:"总额",num:"193.2",desc:"不可售资产", 
  // data: [ { value: 300,value2: 50, name: '会所经营' ,x:"个/套",x2:"万元"},{ value: 620, value2: 50,name: '公寓' ,x:"个/套",x2:"万元"} ]
})
const rightData=reactive({title:"总额",num:"193.2",desc:"不可售资产", 
//   data: [ 
//   { value: 300,value2: 50, name: '有瑕疵' ,x:"个/套",x2:"万元"},
//   { value: 620, value2: 50,name: '被盗卖' ,x:"个/套",x2:"万元"},
//   { value: 600,value2: 50, name: '被抵押' ,x:"个/套",x2:"万元"} ,
//   { value: 600,value2: 50, name: '被查封' ,x:"个/套",x2:"万元"} ,
//   { value: 600,value2: 50, name: '未交付' ,x:"个/套",x2:"万元"} ,
//   { value: 600,value2: 50, name: '不存在' ,x:"个/套",x2:"万元"} ,
//  ]
})
 const list = ref([
//   {
//    name:"会所",
//    num:"620",
//    price:"18920",
//  },
//  {
//    name:"公寓",
//    num:"620",
//    price:"74224",
//  },
//  {
//    name:"储藏间",
//    num:"98",
//    price:"70174",
//  },
//  {
//    name:"其它",
//    num:"11",
//    price:"1032",
//  },
]
)
getData(xyhzhz).then(res=>{
  xyhzhzNum.value= Object.values(res.data.tableRow[0])[0]
})
const xyhzksNum=reactive({value:0,value2:0})
getData(xyhzks).then(res=>{
  let key={value:"工抵金额",value2:"工抵数量"}
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    xyhzksNum.value=res.data.tableRow[0][key.value]
    xyhzksNum.value2=res.data.tableRow[0][key.value2]
})

const Num=reactive({value:0,value2:0})
getData(xyhzks).then(res=>{
  let key={value:"工抵金额",value2:"工抵数量"}
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    xyhzksNum.value=res.data.tableRow[0][key.value]
    xyhzksNum.value2=res.data.tableRow[0][key.value2]
})
const xyhzbkswfxNum=reactive({value:0,value2:0})
getData(xyhzbkswfx).then(res=>{
  let key={value:"工抵金额",value2:"工抵数量"}
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    xyhzbkswfxNum.value=res.data.tableRow[0][key.value]
    xyhzbkswfxNum.value2=res.data.tableRow[0][key.value2]
})

const xyhzbksyfxNum=reactive({value:0,value2:0})
getData(xyhzbksyfx).then(res=>{
  let key={value:"工抵金额",value2:"工抵数量"}
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    xyhzbksyfxNum.value=res.data.tableRow[0][key.value]
    xyhzbksyfxNum.value2=res.data.tableRow[0][key.value2]
})


getData(yfxbks).then(res=>{
  console.log(res)
  let key={name:"风险类型",value:"工抵金额",value2:"工抵数量"}
  let array=[]
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    let num=0
    res.data.tableRow.forEach(e=>{
            array.push({name:e[key.name],value:e[key.value],value2:e[key.value2],x:"个",x2:"万元"})
            num+=e[key.value]
     })
     array.sort((a,b)=>b.value-a.value)
     rightData.data=array
     rightData.num= num
})

getData(wfxks).then(res=>{
   let key={name:"资产类型",value:"工抵金额",value2:"工抵数量"}
  let array=[]
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    let num=0
    res.data.tableRow.forEach(e=>{
            array.push({name:e[key.name],value:e[key.value],value2:e[key.value2],x:"个",x2:"万元"})
            num+=e[key.value]
     })
     array.sort((a,b)=>b.value-a.value)
     cenData.data=array
     cenData.num= num
})

getData(wfxbks).then(res=>{
   let key={name:"资产类型",value:"工抵金额",value2:"工抵数量"}
  let array=[]
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    let num=0
    res.data.tableRow.forEach(e=>{
            array.push({name:e[key.name],value:e[key.value],value2:e[key.value2],x:"个",x2:"万元"})
            num+=e[key.value]
     })
     array.sort((a,b)=>b.value-a.value)
     cen2Data.data=array
     cen2Data.num= num
})
const chartRef = ref(null);

onMounted(async () => {
  getData(yfxzhbt).then(res=>{
  // console.log(res)
  let key={name:"资产类型",value:"工抵金额",value2:"工抵数量"}
  let array=[]
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    let num=0
    res.data.tableRow.forEach(e=>{
            array.push({name:e[key.name],value:e[key.value],value2:e[key.value2],x:"个/套",x2:"万元"})
            num+=e[key.value]
     })
    //  console.log(array)
    array.sort((a,b)=>b.value-a.value)
     list.value=array
    //  rightData.num= num

  const myChart = echarts.init(chartRef.value);

  const option = {
    grid: {
      left: "0%", // 图表距离容器左边界的距离
      right: "10%", // 图表距离容器右边界的距离
      top: "5%", // 图表距离容器上边界的距离
      bottom: "10%", // 图表距离容器下边界的距离
      containLabel: true, // 是否包含坐标轴的刻度标签
    },
    tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
    },
    formatter: function (params) {
    let result = `${params[0].axisValueLabel}<br/>`; // 显示横坐标的值
    params.forEach(function (item) {
      result += `${item.marker} ${formatNumber(item.value)}万元`; // 保留小圆点，取整值
    });
    return result;
  }
  },
    xAxis: {
      type: 'category',
      // boundaryGap: false,
      data:list.value.map(e=>e.name),
      axisLabel: {
        color: "rgba(201, 214, 229, 1)", // 设置坐标轴文字颜色为蓝色
        fontSize:10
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
        fontSize:10,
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

      data: list.value.map(e=>e.value),
      type: 'bar',
      itemStyle:{
        color:"#0263FF",
      },
      barWidth:"10%",
        barGap:"50%"
      },
      
    ],
  };

  myChart.setOption(option);
  window.addEventListener('resize', () => {
    
    myChart.resize();
    const newFontSize = myChart.getWidth() /20; // 根据宽度调整字体大小
  
        myChart.setOption({
        yAxis: {
          axisLabel: {
            fontSize: newFontSize
          }
        },
        xAxis: {
          axisLabel: {
            fontSize: newFontSize
          }
        },
      });
    
  });
})


 
});

</script>

<style lang="less" scoped>
.xiangqing{
  width: 6.4rem;
    height: 2.8rem;
    cursor: pointer;
}
.wy{
    font-size: 1.2rem;
    margin-left: .2rem;
    letter-spacing: 0;
    color: white;
}

.two-body{
  margin-top: 2vh;
    display: flex;
    // gap: 2rem;
    background: url('../assets/bg2_2.svg') no-repeat;
background-size: 100% 100%;
width: 100%;
// height: 38.3vh; .
// margin-top:0;
    .left{
      position: relative;
        width: 27.5vw;
        height: 48.4rem;
        padding-top: 0rem;
        display: flex;
        // flex-wrap:wrap;
        flex-direction: column;
        gap:5.5rem;
        padding-left: 4rem;
        // padding: 8.7rem 4.3rem 0 4.3rem;
        // background: red; 
        .xiangqing-a{
          margin-top: 2.5rem;
          margin-left: auto;
          margin-right: 2rem;
          // margin-bottom: 6rem;
        }
        .down-t{
          display: flex;
          .down-t-left{

            width: 25rem;
            height: 15rem;

          }
          .down-t-right{
            width: 18rem;
            height: 15rem;
            // background: red;
            .table-header{
              display: flex;
              font-family: PingFang SC;
              font-size: .9rem;
              font-weight: 500;
              color: #38B3F9;
              background: linear-gradient(180deg, rgba(27, 76, 146, 0.5) 0%, rgba(27, 76, 146, 0.2) 100%);
            }
            .table{
               color: white;
               display: flex;
               &:nth-of-type(odd){
                background: #91B8E11A;
                
               }

            }
            .item{
              height: 2.2rem;
              line-height: 2.2rem;
              width: 10rem;
              text-align: center;
              // background: red;
            }
          }
          
        }

    }
  
    .center{
        width: 38vw;
        height: 48.4rem;
        display: flex;
        flex-direction: column;
        .down{
          display: flex;
          gap: 3.5vw;
          margin-top: 13.3rem;
          padding-left: 4vw;
          .text{
            width:7.5vw;
            // background: red;
            text-align: right;
            color: #44FFFE;
            font-size: 1.8rem;
            line-height: 2.5rem

          }
        }
        .xiangqing-a{
          margin-left: auto;
          margin-right: 2rem;
          margin-top: 2.5rem;
          margin-bottom: 7.5rem;
        }
    
        // padding-left:2rem;


        // background: red;  
 
        .chart{
            width: 44.5rem;
            height: 17.1rem;
            // background: red;
            margin-top: 9rem;


        }
        .top{
          font-family: DIN Alternate;
font-size: 4.7rem;
letter-spacing: 0.1em;
text-align: center;
color: white;

        }
    }
    .right{
      position: relative;
      width: 27.5vw;
      height: 48.4rem;
        padding-top: 10rem;
        padding-left:6rem;
        display: flex;
        flex-direction: column;
        gap:4rem;
        position: relative;
        // background: red;
        .xiangqing-a{
         position: absolute;
         top: 2.5rem;
         right: 2rem;
        }
    
        .right-top{
          position: absolute;
          top: 1rem;
          left: 0;
          width: 100%;
          height: 25rem;
          background: url('../assets/c3.png') no-repeat;
          background-size: 100% 100%;
          z-index: -1;
        }
 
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
.left-top1{
  position: absolute;
  top: 2rem;
  left: 0;
  width: 15rem;
  height: 2.5rem;
  background: url('../assets/cl1.png') no-repeat;
  background-size: 100% 100%;
}
.left-top2{
  position: absolute;
  top: 4rem;
  left: 0;
  width: 100%;
  height: 3.6rem;
  background: url('../assets/cl2.png') no-repeat;
  background-size: 100% 100%;
  z-index: -1;
}
.left-top3{
  position: absolute;
  top: 20rem;
  left: 0;
  width: 100%;
  height: 3.6rem;
  background: url('../assets/cl3.png') no-repeat;
  background-size: 100% 100%;
}
// @media screen and (min-height: 1080px){
//   .two-body{
//     margin-top:-2.2%;
//   }
//   }
</style>