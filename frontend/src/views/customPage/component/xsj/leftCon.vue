<template>
    <div class="leftCon">
         <Title  text="总览统计" desc="（自研+联营PLUS）"></Title>
         <div class="top" v-loading="loading1">
              <div class="ul" v-if="!loading1">
                <div class="li color1">{{texObj.zhs.num }}</div>
                <div class="li color2">{{ texObj.fghs.num }}</div>
                <div class="li color1">{{ texObj.ndys.num }}<span>(万元)</span></div>
                <div class="li color2">{{ Math.round(texObj.ndsj.num )}}<span>(万元)</span></div>
              </div>
              <div class="ul"  v-if="!loading1">
                <div class="li">户</div>
                <div class="li">覆盖率（{{Math.round(texObj.fgl.num*100)}}%）</div>
                <div class="li">销售额</div>
                <div class="li">达成率（{{Math.round(texObj.dcl.num*100)}}%）</div>
              </div>
              <div class="ul"  v-if="!loading1">
                <div class="li">总户数</div>
                <div class="li">覆盖户数</div>
                <div class="li">年度预算</div>
                <div class="li">年度实际</div>
              </div>
         </div>
         <Title  text="水卡余额统计"></Title>
         <div class="chart" v-loading="loading2">
            <div class="chartRef" ref="chartRef"  v-if="!loading2"></div>
            <div class="chartData"  v-if="!loading2">
                <div class="textbody">
                    <div class="rect"></div>
                    <div class="text">实收部分剩余金额</div>
                </div>
                <div class="textbody">
                    <div class="rect"></div>
                    <div class="text">赠送部分剩余金额</div>
                </div>
            </div>
         </div>
         <Title  text="设备异常列表"></Title>
         <div class="chart" v-loading="loading3">
            <div class="chartRef" ref="chartRef2"  v-if="!loading3"></div>
            <div class="chartData2"  v-if="!loading3">
                <div class="table">
                    <div class="name">设备离线项目</div>
                    <div class="value">数量</div>
                </div>
                <el-scrollbar class="scrollbar">
                    <div class="table" v-for="(item,index) in tableData" :key="index">
                      <el-tooltip
        class="box-item"
        effect="light"
        :content="item.name"
        placement="top-start"
      >

                      <div class="name">{{item.name}}</div>
                      </el-tooltip>
                        <div class="value">{{item.value}}</div>
                   </div>
                </el-scrollbar>
            </div>
         </div>


    </div>
</template>
<script setup>
import {filterData,formatNumber,formatNumber2} from '../../utils'

import { nextTick, onMounted, ref ,reactive} from 'vue';
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import tianbao  from "../../json/xsj/tianbao.json";
import left1  from "../../json/xsj/left1.json";
import left2  from "../../json/xsj/left2.json";
import left3  from "../../json/xsj/left3.json";
import left4  from "../../json/xsj/left4.json";
import Title  from "./title.vue";
import { isMobile} from '@/utils/utils'

const loading1=ref(true);
const loading2=ref(true);
const loading3=ref(true);
const texObj=reactive({
  zhs:{name:"总户数",num:"0"},
  fghs:{name:"覆盖户数",num:"0"},
  ndys:{name:"年度预算",num:"0"},
  ndsj:{name:"年度实际",num:"0"},
  fgl:{name:"覆盖率",num:"0"},
  dcl:{name:"达成率",num:"0"},
})
getDataFilter(left1).then(res=>{
  console.log(res)
  let dataObj=filterData({
    
    ndys:"年度预算",
    zhs:"总户数",
    ndsj:"年度实际",
    hyzs:"会员总数",
    hyhyd:"活跃会员数"

          },res)[0]
          texObj.zhs.num=dataObj.zhs
          texObj.ndsj.num=dataObj.ndsj
          texObj.fghs.num=dataObj.hyhyd
          texObj.fgl.num=dataObj.hyhyd/dataObj.zhs
          texObj.dcl.num=dataObj.ndsj/dataObj.ndys

          getDataFilter(tianbao).then(res=>{
            loading1.value=false;
            let dataObj=filterData({
                      v1:"销售额年度预算",
                      v2:"鑫一家匹配目标",
                      v3:"电子化转化目标",
                    },res)[0]
                    texObj.ndys.num=dataObj.v1

          })
})



const tableData =reactive([
  // {
  //   name: '新项目名',
  //   value: '1台',
  // },
  // {
  //   name: '新项目名',
  //   value: '1台',
  // },
])
 getDataFilter(left4).then(res=>{
   console.log(res)
   let key={name:"project_name",value:"OfflineNum"}
  let array=[]
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    res.data.tableRow.forEach(e=>{
      tableData.push({name:e[key.name],value:e[key.value]})
     })
 });


const color=[
  "rgba(34, 118, 252, 1)",
  "rgba(54, 255, 243, 1)",
  "rgba(146, 210, 172, 1)",
]
const chartRef = ref(null); // 引用图表的 DOM 容器
const chartRef2 = ref(null); // 引用图表的 DOM 容器

onMounted(async() => {

 let res=await getDataFilter(left2);
 let res2=await getDataFilter(left3);
 let dataObj= filterData({
       name:"type",
       value:"cash",
      },res)

 loading2.value=false;
 loading3.value=false;
 await nextTick()
console.log(res)
  const myChart = echarts.init(chartRef.value);
  const myChart2 = echarts.init(chartRef2.value);
 let totalres=0
 
 
 dataObj.map(e=>{
  e.value=parseFloat(e.value).toFixed(2)
  totalres+=parseFloat(e.value)
 })
  const option = {

    tooltip: {
      trigger: 'item',
      position: 'right', 
      formatter: function (params) {
        return `${params.marker} <br/> ${params.name}: ${formatNumber(params.value)}万元`;
      }
    },

    color,
    series: [
      {
        type: 'pie',
        radius: ['55%', '70%'], // 内半径和外半径
        label: {
          show: true,
          formatter: '{d}%', // 显示标签名称和百分比
          fontSize: isMobile()?24:12,
          overflow: 'truncate',
          color:"#fff"
          
        },
        labelLine: {
        show: true,
        length:  isMobile()?8:4,   // 第一段线的长度
        length2: isMobile()?8:4   // 第二段线的长度
      },
        itemStyle: {
          borderColor: '#091c2e', // 间隔的颜色
          borderWidth: 3,      // 扇形之间的间隔宽度
        },
        data: dataObj,
    
      },
    ],
    graphic: [
    {
      type: 'text',
      left: 'center',
      top: '35%', // 控制第一行的位置
      style: {
        text: '总额/万元',
        fill: 'rgba(255, 255, 255, 0.6)', // 第一行字体颜色
        fontSize: isMobile()?24:12,
        fontWeight: 'bold',
      }
    },
    {
      type: 'text',
      left: 'center',
      top: '45%', // 控制第二行的位置
      style: {
        text: Math.round(totalres),
        fill: '#ffffff', // 第二行字体颜色
        fontSize: isMobile()?40:20,
      }
    },
    {
      type: 'text',
      left: 'center',
      top: '60%', // 控制第三行的位置
      style: {
        text: '水卡余额',
        fill: 'rgba(255, 255, 255, 0.6)', // 第三行字体颜色
        fontSize: isMobile()?20:10,
      }
    }
  ]
  };

  // 使用配置项生成图表
  myChart.setOption(option);

  const option2 = {

tooltip: {
  trigger: 'item',
  position: 'right', 
  formatter: function (params) {
    return `${params.marker} <br/> ${params.name}: ${formatNumber(params.value)}`;
  }
},

color,
series: [
  {
    type: 'pie',
    radius: ['45%', '60%'], // 内半径和外半径
    label: {
          show: true,
          formatter: '{d}%', // 显示标签名称和百分比
          fontSize: isMobile()?24:12,
          overflow: 'truncate',
          color:"#fff"
          
        },
        labelLine: {
        show: true,
        length:  isMobile()?8:4,   // 第一段线的长度
        length2: isMobile()?8:4   // 第二段线的长度
      },
    itemStyle: {
      borderColor: '#091c2e', // 间隔的颜色
      borderWidth: 3,      // 扇形之间的间隔宽度
    },
    data: res2.data.data,

  },
],
graphic: [
{
  type: 'text',
  left: 'center',
  top: 'center', // 控制第一行的位置
  style: {
    text: '设备\n台数',
    fill: 'rgba(255, 255, 255,1)', // 第一行字体颜色
    fontSize: isMobile()?28:14,
    fontWeight: 'bold',
  }
}
]
};



// 使用配置项生成图表
myChart2.setOption(option2);
  // 响应式调整图表大小
  window.addEventListener('resize', () => {
    myChart.resize();
    myChart2.resize();
  });
});

</script>

<style lang="less" scoped>
.leftCon{
    width: 25vw;
    display: flex;
    flex-shrink: 0;
    flex-direction: column;
    color: white;
    .imgTitle{
        width: 51rem;
        height: 9.8rem;
        background: url('../../assets/xsj/imgTitleLeft1.svg')no-repeat;
        background-size: 100% 100%;
    }
    .imgTitle2{
        width: 51rem;
        height: 9.8rem;
        background: url('../../assets/xsj/imgTitleLeft2.svg')no-repeat;
        background-size: 100% 100%;
    }
    .imgTitle3{
        background: url('../../assets/xsj/imgTitleLeft3.svg')no-repeat;
        background-size: 100% 100%;
    }
    .top{
        background: linear-gradient(180deg, rgba(25, 46, 99, 0) 0%, #192E63 100%);
        height: 12vh;
        display: flex;
        flex-direction: column;
        .color1{
            color: #31FBFB;

        }
        .color2{
            color: #31FBFB;

        }
        .ul{
            display: flex;
            justify-content: center;
            &:nth-child(1){
              font-size: 2.4rem;
            }
            &:nth-child(2){
              font-size: 1.2rem;
              margin-top: 1.5rem;
            }
            &:nth-child(3){
              font-size: 1.4rem;
              margin-top: 1.5rem;

            }
            .li{
                width: 12rem;
                text-align: center;
                span{
                  font-size: 1.2rem;
                  color: #31FBFB;
                }
            }
        }
    }
    .chart{
        display: flex;
        // padding-left:5rem;
        justify-content: center;
        align-items: center;
        height: 25vh;
        background: linear-gradient(180deg, rgba(25, 46, 99, 0) 0%, #192E63 100%);

        .chartData{
            display: flex;
            align-items: center;
            flex-direction: column;
            justify-content: center;
            // padding-left:3.6rem;
            gap: 2rem;
            .textbody{
                display: flex;
                font-size: 1.2rem;
                align-items: center;

                .rect{
                    width: .8rem;
                    height: .8rem;
                    background: rgba(34, 118, 252, 1);
                    margin-right: .4rem;

                }
            }
            :nth-child(2){
                .rect{
                    background: rgba(54, 255, 243, 1);

                }
            }
        }
        .chartData2{
            display: flex;
            flex-direction: column;
            font-size: 1.2rem;
            justify-content: center;
            .table{
                display: flex;
                line-height: 2.5rem;
                align-items: center;
                border-top: 1px solid rgba(54, 255, 243, 1);
                border-left: 1px solid rgba(54, 255, 243, 1);
                border-right: 1px solid rgba(54, 255, 243, 1);
                .name{
                  padding: 0 .3rem;
                    width: 8rem;
                    text-align: center;
                    border-right: 1px solid rgba(54, 255, 243, 1);
  white-space: nowrap; /* 确保文本在一行内显示 */
  overflow: hidden; /* 隐藏超出容器的文本 */
  text-overflow: ellipsis; /* 使用省略号表示被截断的文本 */
                }
                .value{
                    width: 6rem;
                    text-align: center;

                }
                &:last-child{

            }
            }
            .scrollbar{
                border-bottom: 1px solid rgba(54, 255, 243, 1);

            }
         
        }
       
    }
    .chartRef{
            width: 33rem;
            height: 27rem;
        }
        .scrollbar{
            max-height: 20rem;
            height: auto;
        }
        
}
</style>
