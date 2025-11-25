<template>
  <div class="three">
      <div class="bg" v-loading="loadingArr[0]">
          <Title text="在职人员结构"></Title>
            <el-tabs type="border-card" class="demo-tabs">
            <el-tab-pane label="年龄&司龄">
              <div class="slnl">
                <meigui-chart v-for="(item, index) in meiguiData" :key="index" :title="item.name" :data="item.values" :color="item.color"></meigui-chart>
              </div>

            </el-tab-pane>
            <el-tab-pane label="性别">
                <xingbieChart :data="xingbieData"></xingbieChart>
            </el-tab-pane>
            <el-tab-pane label="学历">
                             <xueli-chart :data="xueliData"></xueli-chart>

            </el-tab-pane>
          </el-tabs>
     </div>
      <div class="bg" v-loading="loadingArr[1]">
          <Title text="关键岗位在职情况" :tips='shuoming["关键岗位在岗情况"]'></Title>
          <div class="textBody">
               <div class="item" v-for="(item, index) in gjgwData" :key="index">
                   <div class="name">{{ item.name }}</div>
                   <div class="values">
                        <div class="value" v-for="(value, index2) in item.values" :key="index2">
                            <div class="title">{{ value.name }}</div>
                            <div class="num">{{ value.value }}</div>
                        </div>
                   </div>
               </div>
          </div>
          <div class="chart gjgw" ref="chartRef1"></div>
     </div>
      <div class="bg" v-loading="loadingArr[2]">
          <Title text="人事风险" :tips='shuoming["人事风险"]'></Title>
          <div class="threeTextBody">
            <div class="textItem" v-for="(item, index) in rsfxData" :key="index">
               <div class="text" v-for="(text, textIndex) in item" :key="textIndex"><div>{{ text.name }}</div><span>{{ text.value }}</span></div>
            </div>
          </div>
          <div class="chart2" ref="chartRef2"></div>

     </div>
  </div>
</template>

<script setup>
import { nextTick, onMounted, ref, reactive, watch } from 'vue'
import * as echarts from 'echarts'
import Title from './title.vue'
import { isMobile } from '@/utils/utils'
import MeiguiChart from './meiguiChart.vue'
import xingbieChart from './xingbieChart.vue'
import xueliChart from './xueliChart.vue'
import { req } from '../wyfsjkb/req'
import {formatDate} from "../../utils"
// const meiguiData= ref([
//   {name:"年龄",color:['#0092FF','#08DF7F','#1FE0FF','#92FF7B','#FEE17D','#6050F5',"#1C76FD","#4C99F7"],values:[{name:"20岁以下",value:50},{name:"20~25岁",value:472},{name:"25~30岁",value:391},{name:"30~35岁",value:515},{name:"35~40岁",value:603},{name:"45~50岁",value:598},{name:"50岁以上",value:2971}]},
//   {name:"司龄",color:['#1C76FD','#4C99F7','#6050F5','#CEC45B','#E55E80','#0092FF'],values:[{name:"半年以下",value:1460},{name:"0.5~1年",value:955},{name:"1~3年",value:1996},{name:"3~5年",value:820},{name:"5~10年",value:652},{name:"10年以上",value:193}]},
// ])
const meiguiData= ref([
  {name:"年龄",color:['#0092FF','#08DF7F','#1FE0FF','#92FF7B','#FEE17D','#6050F5',"#1C76FD","#4C99F7"],values:[{name:"20岁以下",value:0},{name:"20~25岁",value:0},{name:"25~30岁",value:0},{name:"30~35岁",value:0},{name:"35~40岁",value:0},{name:"45~50岁",value:0},{name:"50岁以上",value:0}]},
  {name:"司龄",color:['#1C76FD','#4C99F7','#6050F5','#CEC45B','#E55E80','#0092FF'],values:[{name:"半年以下",value:0},{name:"0.5~1年",value:0},{name:"1~3年",value:0},{name:"3~5年",value:0},{name:"5~10年",value:0},{name:"10年以上",value:0}]},
])
const gjgwData=ref([
  {name:"集团岗位",values:[{name:"编制",value:0},{name:"在岗人数",value:0},{name:"在岗率",value:"0%"}]},
  {name:"在岗业务",values:[{name:"编制",value:0},{name:"在岗人数",value:0},{name:"在岗率",value:"0%"}]},
  {name:"项目岗位",values:[{name:"编制",value:0},{name:"在岗人数",value:0},{name:"在岗率",value:"0%"}]},
])
const rsfxData=ref([
 [{name:"年度风险数量(起)",value:0}, {name:"年度支付金额(万元)",value:0}],
 [{name:"工伤数量(起)",value:0}, {name:"工伤支付(万元)",value:0}],
 [{name:"纠纷数量(起)",value:0}, {name:"纠纷支付(万元)",value:0}],
])
  const shuoming=reactive({
    "人事风险":"",
    "人员流动-外包人员":"",
    "整体员工在岗情况":"",
    "关键岗位在岗情况":"",
    "关键岗位离职情况":"",
  })
const xingbieData=ref([
  {value:0,bi:0,name:"男性"},{value:0,bi:0,name:"女性"}
])
const loadingArr=reactive([true,true,true])

const xueliData=ref([
  {
    value:0,bi:0,name:"未填写"},
  {value:0,bi:0,name:"初中及以下"},
  {value:0,bi:0,name:"高中及以下"},
  {value:0,bi:0,name:"大专"},
  {value:0,bi:0,name:"本科"},
  {value:0,bi:0,name:"研究生及以上"},
])
let chartRef1 = ref(null)
let chartRef2 = ref(null)
let myChart,
  myChart2;
const props=defineProps({
  date:Object
})
    watch(()=>props.date,(date)=>{
        console.log(date)
        const  deadline=formatDate(props.date);
        const  year_start=props.date.getFullYear()+"-01-01"
        const  year_start_month=props.date.getFullYear()+"-01"
       let params = {
        deadline,
        year_start,
        year_start_month,
      }
                loadingArr[0]=true;
                loadingArr[1]=true;
                loadingArr[2]=true;

        req({ key: 'hr_onduty_division_age', params }).then(result => {
          let data=result.data[0];
          let arr1=[]
          let arr2=[]

          for (const key in data) {
            if(key.indexOf('年龄')>-1){
               arr1.push({name:key.split('年龄-')[1],value:data[key]})
            }
               if(key.indexOf('司龄')>-1){
               arr2.push({name:key.split('司龄-')[1],value:data[key]})
            }
          }
          console.log(arr1)
          console.log(arr2)
           meiguiData.value[0].values=arr1
           meiguiData.value[1].values=arr2
                 loadingArr[0]=false;

        })
                req({ key: 'hr_onduty_division_gender', params }).then(result => {
                    xingbieData.value[0].value=result.data[1]['数量']
                    xingbieData.value[1].value=result.data[0]['数量']
                    xingbieData.value[0].bi=Math.round(result.data[1]['数量']/(result.data[0]['数量']+result.data[1]['数量'])*100)
                    xingbieData.value[1].bi=Math.round(result.data[0]['数量']/(result.data[0]['数量']+result.data[1]['数量'])*100)
                })
                    req({ key: 'hr_onduty_division_education', params }).then(result => {
                      result.data.forEach(e=>{
                        e.value=e['数量']
                        e.name=e['学历']||'未填写'
                      })
                      xueliData.value=result.data
                })
      req({ key: 'hr_key_positions_onduty', params }).then(result => {
                 loadingArr[1]=false;
                 let data=result.data;
                 let jtgwbz=0;
                 let jtgwzg=0;
                 let ywgwbz=0;
                 let ywgwzg=0;
                 let xmgwbz=0;
                 let xmgwzg=0;
                 data.forEach(e=>{
                  jtgwbz+=e['集团岗位数']
                  jtgwzg+=e['集团岗位在岗数']
                  ywgwbz+=e['业务岗位数']
                  ywgwzg+=e['业务岗位在岗数']
                  xmgwbz+=e['项目岗位数']
                  xmgwzg+=e['项目岗位在岗数']
                  e.xAxis=e['部门']
                  e.value1=e['集团岗位在岗率']
                  e.value2=e['业务岗位在岗率']
                  e.value3=e['项目岗位在岗率']
                 })


                 gjgwData.value[0].values[0].value=jtgwbz
                 gjgwData.value[0].values[1].value=jtgwzg
                 gjgwData.value[0].values[2].value=Math.round(jtgwzg/jtgwbz*100)+"%"

                 gjgwData.value[1].values[0].value=ywgwbz
                 gjgwData.value[1].values[1].value=ywgwzg
                 gjgwData.value[1].values[2].value=Math.round(ywgwzg/ywgwbz*100)+"%"


                 gjgwData.value[2].values[0].value=xmgwbz
                 gjgwData.value[2].values[1].value=xmgwzg
                 gjgwData.value[2].values[2].value=Math.round(xmgwzg/xmgwbz*100)+"%"

                 updateChart(data)
                })
                 req({ key: 'hr_personnel_risk_card', params }).then(result => {
                 loadingArr[2]=false;
                 let data =result.data[0]
                 rsfxData.value[1][0].value=data['工伤新增(起)']
                 rsfxData.value[1][1].value=data['工伤支付(万元)'].toFixed(2)

                 rsfxData.value[2][0].value=data['纠纷新增(起)']
                 rsfxData.value[2][1].value=data['纠纷支付(万元)'].toFixed(2)

                   rsfxData.value[0][0].value=data['工伤新增(起)']+data['纠纷新增(起)']
                 rsfxData.value[0][1].value=(data['工伤支付(万元)']+data['纠纷支付(万元)']).toFixed(2)
                                  req({ key: 'hr_personnel_risk_bar', params }).then(result => {
                                      result.data.forEach(e=>{
                                        e.xAxis=e['月份'];
                                        e.value1=e['工伤支付(万元)']
                                        e.value2=e['纠纷支付(万元)']
                                        e.value3=e['工伤新增(起)']
                                        e.value4=e['纠纷新增(起)']
                                      })
                                    updateChart2(result.data)
                                  })

                }) 
                
                  req({ key: 'hr_person_describe_text', params:{deadline} }).then(result => {
                       let data=result.data;
                       shuoming['人事风险']=data.find(e=>e['业务模块']=='人事风险')['说明']
                       shuoming['关键岗位在岗情况']=data.find(e=>e['业务模块']=='关键岗位在岗情况')['说明']
                       console.log(shuoming)
                  })
      },{immediate:true})

      
const updateChart = (data) => {
  const option = {
    grid: {
      left: '6%', // 图表距离容器左边界的距离
      right: '6%', // 图表距离容器右边界的距离
      top: '25%', // 图表距离容器上边界的距离
      bottom: '8%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(76, 201, 255, 1)', 'rgba(28, 118, 253, 1)'],
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross',
        crossStyle: {
          color: '#999'
        },
        label: {
          show: false
        }
      }
    },
    legend: {
      // data: ['入职','离职', '在职', ],
      show: true,
      // left:"50%",
      itemWidth: 6, // 图例图标的宽度
      itemHeight: 6, // 图例图标的高度
      // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

      right: '5%',
      top: '5%',
      textStyle: {
        color: '#fff',
        fontSize: isMobile() ? 20 : 12
      }
    },
    xAxis: [
      {
        type: 'category',
        data: data.map(e=>e.xAxis),
        axisLabel: {
          color: '#fff',
          show: true,

          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          },
          // formatter: function (value,index) {
          //   return data[index].s;
          // }
        },
        axisLine: {
          color: '#000',
          show: true,
          lineStyle: {
            color: 'rgba(255,255,255,.4)'
          }
        },
        axisTick: {
          show: true
        },
        splitLine: {
          show: false,
          lineStyle: {
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    yAxis: [
      {
        name: '在岗率',

        nameTextStyle: {
          color: '#fff'
        },
        type: 'value',
        axisLabel: {
          show: true,
          color: 'rgba(255, 255, 255, 1)',
          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          }
        },
        axisLine: {
          show: false,

          lineStyle: {
            // type: "dashed", // 设置为虚线
            color: 'rgba(255,255,255,.4)'
          },
          show: true
        },
        splitLine: {
          show: true,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    series: [
      {
        name: '集团岗位',
        type: 'line',
        stack: 'stack',
        data: data.map(e=>e.value1),
        itemStyle: {
          color: '#0092FF'
        },

        barWidth: 10
      },

      {
        name: '业务岗位',
        type: 'line',
        data: data.map(e=>e.value2),
        itemStyle: {
          color: '#F6C44E'
        },
        // label:{
        //    show:true,
        //    position:'top',
        //    color:'#fff',
        //    formatter:(params)=>{
        //     return (parseFloat(props.data[params.dataIndex].value1)+parseFloat(props.data[params.dataIndex].value2)).toFixed(1)
        //   }
        // },
        barWidth: 10
      },
      {
        name: '项目岗位',
        type: 'line',
        data: data.map(e=>e.value3),
        itemStyle: {
          color: '#1FE0FF'
        },
      }
    ]
  }
  myChart.clear()
  myChart.setOption(option)
}
const updateChart2 = (data) => {
  const option = {
    grid: {
      left: '6%', // 图表距离容器左边界的距离
      right: '6%', // 图表距离容器右边界的距离
      top: '32%', // 图表距离容器上边界的距离
      bottom: '5%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(76, 201, 255, 1)', 'rgba(28, 118, 253, 1)'],
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross',
        crossStyle: {
          color: '#999'
        },
        label: {
          show: false
        }
      }
    },
    legend: {
      show: true,
      // left:"50%",
      itemWidth: 6, // 图例图标的宽度
      itemHeight: 6, // 图例图标的高度
      // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

      right: '5%',
      top: '3%',
      textStyle: {
        color: '#fff',
        fontSize: isMobile() ? 20 : 12
      }
    },
    xAxis: [
      {
        type: 'category',
        data: data.map(e=>e.xAxis),
        axisLabel: {
          color: '#fff',
          show: true,

          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          },
          // formatter: function (value,index) {
          //   return data[index].s;
          // }
        },
        axisLine: {
          color: '#000',
          show: true,
          lineStyle: {
            color: 'rgba(255,255,255,.4)'
          }
        },
        axisTick: {
          show: true
        },
        splitLine: {
          show: false,
          lineStyle: {
            color: 'rgba(255,255,255,0.2)'
          }
        }
      }
    ],
    yAxis: [
    {
        name: '单位：起',

        nameTextStyle: {
          color: '#fff'
        },
        type: 'value',
        axisLabel: {
          show: true,
          color: 'rgba(255, 255, 255, 1)',
          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          }
        },
        axisLine: {
          show: false,

          lineStyle: {
            // type: "dashed", // 设置为虚线
            color: 'rgba(255,255,255,.4)'
          },
          show: true
        },
        splitLine: {
          show: true,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      },
    ],
    series: [
      {
        name: '工伤数量',
        type: 'bar',
        stack: 'stack',
        data: data.map(e=>e.value3),
        itemStyle: {
          color: '#1C76FD'
        },

        barWidth: 10
      },

      {
        name: '纠纷数量',
        type: 'bar',
        data: data.map(e=>e.value4),
        itemStyle: {
          color: '#02FFFF'
        },
        barWidth: 10
      },
      // {
      //   name: '工伤数量',
      //   type: 'line',
      //   data: data.map(e=>e.value3),
      //   itemStyle: {
      //     color: '#FEE17D'
      //   },
      // },
      //  {
      //   name: '纠纷数量',
      //   type: 'line',
      //   data: data.map(e=>e.value4),
      //   itemStyle: {
      //     color: '#FF7A00'
      //   },
      // }
    ]
  }
  myChart2.clear()
  myChart2.setOption(option)
}

onMounted(async () => {
  myChart = echarts.init(chartRef1.value)
  myChart2 = echarts.init(chartRef2.value)

  window.addEventListener('resize', () => {
    myChart.resize()
    myChart2.resize()
  })
  let data=[
    { xAxis: '董办', value1: 0, value2: 0, value3: 0 },
    { xAxis: '财务', value1: 0, value2: 0, value3: 0 },
    { xAxis: '多经', value1: 0, value2: 0, value3: 0 },
    { xAxis: '科技', value1: 0, value2: 0, value3: 0 },
    { xAxis: '商管', value1: 0, value2: 0, value3: 0 },
    { xAxis: '物管', value1: 0, value2: 0, value3: 0 },
    { xAxis: '投发', value1: 0, value2: 0, value3: 0 },
    { xAxis: '组织', value1: 0, value2: 0, value3: 0 }
  ]
  // updateChart(data);
     data=[
    { xAxis: '1月', value1: 0, value2: 0, value3: 0, value4: 0 },
    { xAxis: '2月', value1: 0, value2: 0, value3: 0, value4: 0 },
    { xAxis: '3月', value1: 0, value2: 0, value3: 0, value4: 0 },
    { xAxis: '4月', value1: 0, value2: 0, value3: 0, value4: 0 },
    { xAxis: '5月', value1: 0, value2: 0, value3: 0, value4: 0 },
    { xAxis: '6月', value1: 0, value2: 0, value3: 0, value4: 0 }
  ]
  // updateChart2(data);
})
</script>

<style lang="less" scoped>
.demo-tabs{
  background:none;
  border: none;
  position: absolute;
  top:1rem;
 .slnl{
  display: flex;
  gap: 1vw;
 }
  :deep(.ed-tabs__header){
    background: none;
    border: none;
    .is-active{
    background: none !important;
    border: none;
    color:#00B2FF !important;
          border: 1px solid #00B2FF !important;

    }
    .ed-tabs__item{
      font-size: 1.4rem;
      color:#297FFA;
      border: 1px solid #297FFA;
      border-radius: 4rem;
      padding: 0 1rem !important;
      text-align: center;
      line-height: 3rem;
      height: 3rem;
      margin-top: 0;
      margin-right: 1rem;
    }
    .ed-tabs__nav-scroll{
    }
    .ed-tabs__nav{
      float: right;
      right: 4rem;

    }
  }
}
.three {
  position: relative;
  display: flex;
  justify-content: space-between;
  width: 100%;
  gap: 1vw;
  .bg{
    width:32vw;
    height:33vh;
    background: url('../../assets/rssjkb/bg.svg') no-repeat;
    background-size: 100% 100%; 
  }
  .chart {
        display: flex;
        width: 100%;
        height:calc(33vh - 19rem);
        // background:red;
  }
    .chart2{
        display: flex;
        width: 100%;
        height:calc(33vh - 15rem);
        // background:red;
  }
  .textBody{
        width: 28vw;
      margin: 0 auto;
      height: 12.2rem;
      border:1px solid rgba(78, 158, 255, 0.8);
      margin-top: 2rem;
      display: flex;
      flex-direction: column;
      gap: 1rem;
       padding:0 2rem;
      padding-top: 1rem;
      .item{
          display: flex;
          padding: 0 1rem;
          align-items: center;
          justify-content: space-between;
          

          .name{
              color: #fff;
              font-size: 1.4rem;
              font-weight: bold;
          }
          .values{
              display: flex;
              justify-content: space-between;
              gap:2rem;
              .value{
                  display: flex;
                  align-items: center;
                  width: 12.8rem;
                  height: 2.8rem;
                  background: url('../../assets/rssjkb/rect2.svg') no-repeat;
                  background-size: 100% 100%;
                  justify-content: space-between;
                  padding: 0 2rem;

                  .title{
                      color: #fff;
                      font-size: 1.2rem;
                  }
                  .num{
                      color: #00A7FF;
                      font-size: 2rem;
                  }
              }
          }
      }
  }
 .threeTextBody{
    padding: 0 2rem;
    justify-content: space-between;
    display: flex;
    margin-top: 2rem;
    .textItem{
       width: 18.3rem;
       height: 7.9rem;
       background: url('../../assets/rssjkb/rect3.svg') no-repeat;
        background-size: 100% 100%;
        display: flex;
       flex-direction: column;
       justify-content: center;
       gap: 1rem;
       .text{
          color: #fff;
          font-size: 1.2rem;
          font-weight: bold;
          // margin-top: 1rem;
          display: flex;
          align-items: center;
          justify-content: space-between;
          padding: 0 1rem;
          span{
              color: #1FE0FF;
              font-size: 1.8rem;
              font-weight: bold;
          }
       }
       &:nth-child(2){
         .text{
            span{
              color: #FEE17D;
           }
         }        
       }
        &:nth-child(3){
         .text{
            span{
              color: #E55E80;
           }
         }        
       }
    }


  }
}


</style>