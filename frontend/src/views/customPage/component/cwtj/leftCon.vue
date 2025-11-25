<template>
  <div class="leftCon">
    <Title text="按区域"></Title>
     <div class="top" v-loading="loadingArr[0]">
      <el-scrollbar class="scrollbar">
         <div class="item" v-for="(item,index) in list " :key="index">
             <div  :class="index>4?'icon':'icon'+(index+1)">
              <div class="toptext" v-if="index>4">{{ 'TOP'+(index+1) }}</div>
             </div>
             <div class="text">{{ item.text }}</div>
             <div class="line">
                <div :class="index>2?'linebase':'line'+(index+1)" :style="{width:item.rote}"></div>
             </div>
             <div class="num">{{parseFloat(item.num) }}个</div>

         </div>
        </el-scrollbar>
     </div>
     <Title text="按属性" style="margin-top: 2rem;"></Title>
     <div class="bottom" v-loading="loadingArr[0]">
      <div class="chart" ref="chartRef1"></div>
      <div class="list">
          <div class="list-header">
            <div class="list-h-l">车位属性</div>
            <div class="list-h-r">数量（个）</div>
          </div>
          <el-scrollbar class="scrollbar">
                  <div class="list-item" v-for="(item,index) in list2" :key="index">
                    <div class="list-i-l">{{ item.name }}</div>
                    <div class="list-i-r">{{ item.value }}</div>
                  </div>
           </el-scrollbar>

      </div>

     </div>

  </div>
</template>
<script setup>

import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import { ageDistribution ,householdPersonnelInfo,ageDistributionChildrenInfo} from '@/api/custom/khhx'
import left1  from "../../json/cwtj/left1.json";
import left2  from "../../json/cwtj/left2.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import Title from './title.vue'
import { isMobile } from '@/utils/utils'

const list=ref([
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
  // {text:"河南",num:987,rote:"50%"},
])
const colors=[{name:"规划内地面产权",value:2412,itemStyle:{color: 'rgb(0, 162, 255)'}},
  {name:"规划内地面产权1",value:2412,itemStyle:{color: 'rgb(54, 255, 243)'}},
  {name:"规划内地面产权2",value:2412,itemStyle:{color: 'rgb(247, 205, 70)'}},
  {name:"规划内地面产权3",value:2412,itemStyle:{color: 'rgb(237, 109, 104)'}},
  {name:"规划内地面产权4",value:2412,itemStyle:{color: 'rgb(39, 207, 141)'}},
  {name:"规划内地面产权5",value:2412,itemStyle:{color: 'rgb(52, 91, 255)'}},
  {name:"规划内地面产权6",value:2412,itemStyle:{color: 'rgb(149, 63, 255)'}},]
const list2=ref([
  // {name:"规划内地面产权",value:2412,itemStyle:{color: 'rgb(0, 162, 255)'}},
  // {name:"规划内地面产权1",value:2412,itemStyle:{color: 'rgb(54, 255, 243)'}},
  // {name:"规划内地面产权2",value:2412,itemStyle:{color: 'rgb(247, 205, 70)'}},
  // {name:"规划内地面产权3",value:2412,itemStyle:{color: 'rgb(237, 109, 104)'}},
  // {name:"规划内地面产权4",value:2412,itemStyle:{color: 'rgb(39, 207, 141)'}},
  // {name:"规划内地面产权5",value:2412,itemStyle:{color: 'rgb(52, 91, 255)'}},
  // {name:"规划内地面产权6",value:2412,itemStyle:{color: 'rgb(149, 63, 255)'}},
])
const loadingArr=reactive([true,true,true])

getDataFilter(left1).then(res=>{
    console.log(res)
    loadingArr[0]=false
    let dataObj= filterData({
        text:"区域",
        num:"车位总数",

    },res)
    dataObj.sort((a,b)=>b.num-a.num)
    dataObj.forEach(e=>{
      e.rote=e.num/dataObj[0].num*100+"%"
    })

    list.value=dataObj

})

const chartRef1=ref(null);

const updataChart1=(data)=>{
    const option = {
    legend: {
      show: true,
      itemWidth: isMobile()?20:10, // 图例图标的宽度
      itemHeight:  isMobile()?20:10, // 图例图标的高度
      orient: 'vertical',
      top: 'center',
      right: "15%",
      textStyle: {
        color: '#fff',
        fontSize:  isMobile()?20:10
      },
    },
    tooltip: {
        trigger: 'item',
        position:"right",
        formatter: function (params) {
    return  params.marker + params.name + ': ' + params.value + ' (' + params.percent + '%)';
}

    },
    title:{
      text:"总数",
      top:"center",
      left:"34.5%",
      textAlign:"center",
      textStyle: { // 文字配置
        color: "rgb(255,255,255)", // 文字颜色
        fontSize:  isMobile()?30:15, // 字号
        align: "center" // 对齐方式
      }
    },

    series: [
      {
        type: 'pie',
        radius: ['55%', '70%'],
        center:["35%","50%"],

        //   avoidLabelOverlap: false,
        //   roundCap: true, // 添加这一行
        label: {
          show: false,
          formatter:function(e){
            return Math.round(e.percent)+"%"
          },
          fontSize:  isMobile()?24:12,
          color: '#fff'
        },
        labelLine: {
          show: false,
          length:  isMobile()?12:6, // 第一段线的长度
          length2:  isMobile()?12:6 // 第二段线的长度
        },
        data: list2.value
      }
    ]
  }
  myChart1.setOption(option)

}
let myChart1, myChart2, myChart3
onMounted(async () => {
  myChart1 = echarts.init(chartRef1.value)
  getDataFilter(left2).then(res=>{
    console.log(res)
    loadingArr[1]=false
    let dataObj= filterData({
        name:"类别",
        value:"数量",

    },res)
    dataObj.forEach((e,index)=>{
      e.itemStyle=colors[index].itemStyle||colors[0].itemStyle
      e.value=parseFloat(e.value)
    })
    list2.value=dataObj
    updataChart1()

})
  // 响应式调整图表大小
  window.addEventListener('resize', () => {
    myChart1.resize()

  })
})
</script>

<style lang="less" scoped>
.leftCon {
  width: 23vw;
  display: flex;
  flex-shrink: 0;
  flex-direction: column;
  color: white;
  .top{
    width: 100%;
    height: 31rem;
    box-shadow: 0px 1px 0px 0px rgb(38, 160, 242);
    background: radial-gradient(31.00% 2.00% at 50% 100%,rgba(39, 115, 255, 0.5),rgba(39, 115, 255, 0) 100%),radial-gradient(43.00% 4.00% at 50% 100%,rgba(39, 115, 255, 0.2),rgba(39, 115, 255, 0) 100%),radial-gradient(75.00% 16.00% at 50% 100%,rgba(39, 115, 255, 0.1),rgba(39, 115, 255, 0) 100%),linear-gradient(180.00deg, rgba(7, 27, 67, 0.1),rgba(13, 46, 89, 0.2) 100%);
    padding: 2.5rem;
    .item{
      display: flex;
      align-items: center;
      justify-content: space-between;
      margin-top: 2.5rem;

    
      .icon1{
        width: 4.2rem;
        height: 1.8rem;
        background: url('../../assets/cwtj/top1.svg') no-repeat;
        background-size:100% 100%;
      }
      .icon2{
        width: 4.2rem;
        height: 1.8rem;
        background: url('../../assets/cwtj/top2.svg') no-repeat;
        background-size:100% 100%;
      }
      .icon3{
        width: 4.2rem;
        height: 1.8rem;
        background: url('../../assets/cwtj/top3.svg') no-repeat;
        background-size:100% 100%;
      }
      .icon4{
        width: 4.2rem;
        height: 1.8rem;
        background: url('../../assets/cwtj/top4.svg') no-repeat;
        background-size:100% 100%;
      }
      .icon5{
        width: 4.2rem;
        height: 1.8rem;
        background: url('../../assets/cwtj/top5.svg') no-repeat;
        background-size:100% 100%;
      }
      .icon{
        width: 4.2rem;
        height: 1.8rem;
        background: url('../../assets/cwtj/top6.svg') no-repeat;
        background-size:100% 100%;
      }
      .toptext{
        background: linear-gradient(180.00deg, rgb(255, 255, 255),rgb(27, 130, 227));
        -webkit-background-clip: text;
        -webkit-text-fill-color:transparent;
        background-clip:text;
        text-fill-color:transparent;
        font-family: PingFang SC;
        font-size: 1.13rem;
        font-weight: 600;
        letter-spacing: 0;
        text-align: center;
      }
      .text{
        color: rgb(255, 255, 255);
        font-family: 思源黑体;
        font-size: 1.4rem;
        font-weight: 500;
        letter-spacing: 0%;
        text-align: left;
        min-width: 4rem;
      }
      .line{
        // width: 100%;
        width: 14vw;
        height: .8rem;
        border-radius: 1rem;
        background: rgba(255, 255, 255, 0.1);
      }
      .linebase{
          width: 100%;
          height: 100%;
          border-radius: 1rem;
          background:linear-gradient(117.03deg, rgb(81, 193, 241) 2.966%,rgb(27, 130, 227) 100.699%);
      }
      .line1{
          width: 100%;
          height: 100%;
          border-radius: 1rem;
          background: linear-gradient(117.03deg, rgb(228, 101, 53) 2.966%,rgb(232, 55, 36) 100.699%);
     
      }
      .line2{
          width: 100%;
          height: 100%;
          border-radius: 1rem;
          background: linear-gradient(117.03deg, rgb(255, 217, 83) 2.966%,rgb(255, 175, 0) 100.699%);
      }
      .line3{
          width: 100%;
          height: 100%;
          border-radius: 1rem;
          background: linear-gradient(117.03deg, rgb(117, 249, 255) 2.966%,rgb(7, 208, 207) 100.699%);
      }
      .num{
        color: rgb(255, 255, 255);
        font-family: PingFang SC;
        font-size: 1.4rem;
        font-weight: 500;
        letter-spacing: 0%;
        text-align: right;
        min-width: 6rem;
      }
    }
  }
  .bottom{
    width: 100%;
    height: 48vh;
    box-shadow: 0px 1px 0px 0px rgb(38, 160, 242);
    background: radial-gradient(31.00% 2.00% at 50% 100%,rgba(39, 115, 255, 0.5),rgba(39, 115, 255, 0) 100%),radial-gradient(43.00% 4.00% at 50% 100%,rgba(39, 115, 255, 0.2),rgba(39, 115, 255, 0) 100%),radial-gradient(75.00% 16.00% at 50% 100%,rgba(39, 115, 255, 0.1),rgba(39, 115, 255, 0) 100%),linear-gradient(180.00deg, rgba(7, 27, 67, 0.1),rgba(13, 46, 89, 0.2) 100%);
   
    .chart{
        width: 100%;
        height: 20vh;
        // background: red;
       }
       .list{
        width: 100%;
        height: 28vh;
        display: flex;
        flex-direction: column;
        align-items: center;
        .list-header,.list-item{
          display: flex;
          gap: 1rem;
        }
        .list-item{
          margin-top: .3rem;
        }

        .list-h-l,.list-h-r{
          width: 20rem;
          height: 3rem;
         display: flex;
         font-size: 1.2rem;
         color:rgb(188, 205, 235);
         align-items: center;
         justify-content: center;
         background:rgba(26, 123, 230, 0.4) ;
        }
        .list-i-l,.list-i-r{
          width: 20rem;
          height: 3.4rem;
         display: flex;
         font-size: 1.2rem;
         color:rgb(188, 205, 235);
         align-items: center;
         justify-content: center;
         background:rgba(21, 77, 160, 0.2) ;
        }
        // background: red;
       }
  }

}
</style>
