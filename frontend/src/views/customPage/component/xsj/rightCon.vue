<template>
  <div class="rightCon">
    <Title  text="直饮水-自研"></Title>
    <div class="top">
      <div class="njihua" v-loading="loading1">
        <div class="nbg"></div>
        <div class="ntextbody" v-if="!loading1">
          <div class="ntext" v-for="(item, index) in nlist" :key="index">
            <div class="num">
              {{ item.value }}<span v-if="item.suxx">{{ item.suxx }}</span>
            </div>
            <div class="text">{{ item.name }}</div>
          </div>
        </div>
      </div>
      <div class="njihua yjihua" v-loading="loading2">
        <div class="ntop">
          <div class="ybg"></div>

          <el-select
            v-model="select"
            placeholder="全部"
            size="small"
            class="select"
            @change="changeSelect"
          >
            <el-option
              v-for="item in options"
              :key="item.date_monthly"
              :label="item.date_monthly"
              :value="item.date_monthly"
            />
          </el-select>
        </div>
        <div class="ntextbody" v-if="!loading2">
          <div class="ntext" v-for="(item, index) in ylist" :key="index">
            <div class="num">
              {{ formatNumber2(item.value) }}<span v-if="item.suxx">{{ item.suxx }}</span>
            </div>
            <div class="text">{{ item.name }}</div>
          </div>
        </div>
      </div>
    </div>
    <Title  text="自研经营统计"></Title>
    <div class="two">
      <div class="dateBody">
        <el-radio-group v-model="date1" @change="changeDate1" class="radio radioTop">
          <el-radio label="日">日</el-radio>
          <el-radio label="周">周</el-radio>
          <el-radio label="月">月</el-radio>
        </el-radio-group>
      </div>
      <div class="chart" ref="chartRef1" v-loading="loading3"></div>
    </div>
    <Title  text="阿米巴经营统计"></Title>
    <div class="two">
      <div class="dateBody">
        <el-radio-group v-model="date2" @change="changeDate2" class="radio radioTop">
          <el-radio label="日">日</el-radio>
          <el-radio label="周">周</el-radio>
          <el-radio label="月">月</el-radio>
        </el-radio-group>
      </div>
      <div class="chart" ref="chartRef2" v-loading="loading4"></div>
    </div>
  </div>
</template>
<script setup>
import { onMounted, ref, reactive } from 'vue'
import * as echarts from 'echarts'
import {  getDataFilter } from '@/api/chart'
import right1 from '../../json/xsj/right1.json'
import tianbao from '../../json/xsj/tianbao.json'
import right2 from '../../json/xsj/right2.json'
import right3 from '../../json/xsj/right3.json'
import right4 from '../../json/xsj/right4.json'
import riqi from '../../json/xsj/riqi.json'
import yue from '../../json/xsj/yue.json'
import {formatNumber2,formatNumber,getDateCurrentSub,getWeekCurrentSubCustom,getMonthCurrentSub} from '../../utils'

import Title  from "./title.vue";
import { isMobile} from '@/utils/utils'

const loading1 = ref(true)
const loading2 = ref(true)
const loading3 = ref(true)
const loading4 = ref(true)
const  formatNumber1=(num) =>{
  return num % 1 === 0 ? num : parseFloat(parseFloat(num).toFixed(1));
}

const rqRatio = ref([])

const nlist = ref([
  { name: "年度预算部署", value: '0' },
  { name: "年度实际部署", value: '0' },
  { name: "年度预算", value: '0', suxx: '(万元)' },
  { name: "年度实际", value: '0', suxx: '(万元)' }
])
const ylist = ref([
  { name: "月度预算部署", value: 0 },
  { name: "月度实际部署", value: 0 },
  { name: "月度预算", value: 0, suxx: '(万元)' },
  { name: "月度实际", value: 0, suxx: '(万元)' }
])

const getData2 = async () => {
  loading2.value = true
  let find =options.value.find(e=>e.date_monthly== select.value);

  right2.chartExtRequest.filter[0].value=[find.start_day_monthly]
  right2.chartExtRequest.filter[1].value=[find.end_day_monthly]
  let res=await getDataFilter(right2)
  loading2.value = false
  let data= filterData(
    {
      v0: '月度预算部署',
      v1: '月度实际部署',
      v2: '月度预算',
      v3: '月度实际',
    },
    res
  )
  // ylist.value.forEach((e,index)=>{
    ylist.value[1].value=formatNumber1(data[0]['v1'])
    ylist.value[3].value=formatNumber1(data[0]['v3'])
    ylist.value[0].value=parseFloat(yueObj[select.value].m);
    ylist.value[2].value=parseFloat(yueObj[select.value].y);
    
  // })
 console.log(res)
 console.log(data)
}
const select = ref(new Date().getMonth() + 1 +"月")
const changeSelect = e => {
  console.log(e)
  getData2()
}
const options = ref([])
const date1 = ref('日')
const changeDate1 = async e => {
  console.log(e)

  let res = await getData3()
  const data = filterData({ name: 'name', zy: '自研', lyplus: '联营PLUS', ly: '联营' }, res)
  let xiaoshou = data.find(e => e.name == '销售')
  let xiaohao = data.find(e => e.name == '消耗')
  let tuikuan = data.find(e => e.name == '退款')
  const option = {
    series: [
      {
        data: [xiaoshou.zy, xiaohao.zy, tuikuan.zy]
      },
      {
        data: [xiaoshou.lyplus, xiaohao.lyplus, tuikuan.lyplus]
      },
      {
        data: [xiaoshou.ly, xiaohao.ly, tuikuan.ly]
      }
    ]
  }
  myChart.setOption(option)
}
const date2 = ref('日')
const changeDate2 = async e => {
  console.log(e)
  let res2 = await getData4()
console.log(res2)
const data2 = filterData({ name: 'name', amb:"阿米巴" }, res2)
let xiaoshou2 = data2.find(e => e.name == '销售')||{amb:0}
  let xiaohao2 = data2.find(e => e.name == '消耗')||{amb:0}
  let tuikuan2 = data2.find(e => e.name == '退款')||{amb:0}
console.log(data2)
console.log(xiaoshou2,xiaohao2,tuikuan2)
const option2={series:[
  {data:[xiaoshou2.amb,xiaohao2.amb,tuikuan2.amb]}
]};
  myChart2.setOption(option2)

}

const chartRef1 = ref(null) // 引用图表的 DOM 容器
const chartRef2 = ref(null) // 引用图表的 DOM 容器
const color = ['rgba(34, 118, 252, 1)', 'rgba(54, 255, 243, 1)', 'rgba(0, 224, 135, 1)']
const getData3 = async () => {
  loading3.value = true
  let find = rqRatio.value.find(s => s.v3 == date1.value)
  console.log(find)
  right3.chartExtRequest.filter[0].value = [find.v1]
  right3.chartExtRequest.filter[1].value = [find.v2]
  let res = await getDataFilter(right3)
  loading3.value = false
  return res
}
const getData4 = async () => {
  loading4.value = true
  let find = rqRatio.value.find(s => s.v3 == date2.value)
  right4.chartExtRequest.filter[0].value = [find.v1]
  right4.chartExtRequest.filter[1].value = [find.v2]
  let res = await getDataFilter(right4)
  loading4.value = false
  return res
}
const filterData = (key, res) => {
  let array = []
  for (let i in key) {
    let val = key[i]
    let find = res.xAxis.find(e => e.name == val)
    if (find) {
      key[i] = find.dataeaseName
    }
  }
  res.data.tableRow.forEach(e => {
    let obj = {}
    for (let s in key) {
      obj[s] = e[key[s]]
    }
    array.push(obj)
  })
  return array
}
let yueObj={}
let myChart, myChart2
onMounted(async () => {
 let yueRe= await getDataFilter(yue);
 console.log(yueRe)
 let yueData=filterData({start_day_monthly:"start_day_monthly",end_day_monthly:"end_day_monthly",monthly:"monthly",date_monthly:"date_monthly"},yueRe)
 console.log(yueData)
 options.value=yueData
getDataFilter(right1).then(res=> {
  
 let data= filterData(
    {
      v0: '预算部署',
      v1: '实际部署',
      v2: '年度预算',
      v3: '年度实际',
    },
    res
  )
  console.log(data)
  nlist.value.forEach((e,index)=>{
    nlist.value[index].value=formatNumber1(data[0]['v'+index])
  })

  getDataFilter(tianbao).then(res=>{
            loading1.value=false;
            let dataObj=filterData({
 
                v1: "年度预算部署",
                v2:"年度预算",
                m1: "月度预算部署M1",
                y1:"月度预算M1",
                m2:"月度预算部署M2",
                m3:"月度预算部署M3",
                m4:"月度预算部署M4",
                m5:"月度预算部署M5",
                m6:"月度预算部署M6",
                m7:"月度预算部署M7",
                m8:"月度预算部署M8",
                m9:"月度预算部署M9",
                m10:"月度预算部署M10",
                m11:"月度预算部署M11",
                m12:"月度预算部署M12",
                y2:"月度预算M2",
                y3:"月度预算M3",
                y4:"月度预算M4",
                y5:"月度预算M5",
                y6:"月度预算M6",
                y7:"月度预算M7",
                y8:"月度预算M8",
                y9:"月度预算M9",
                y10:"月度预算M10",
                y11:"月度预算M11",
                y12:"月度预算M12"

                    },res)[0]
                    nlist.value[0].value=dataObj.v1
                    nlist.value[2].value=dataObj.v2
                    yueData.forEach((e,index)=>{
                      yueObj[e.date_monthly]={m:dataObj['m'+(index+1)],y:dataObj['y'+(index+1)]}
                    })
                    getData2()

          })

 console.log(res)
 console.log(data)
})

  let re = await getDataFilter(riqi)
  rqRatio.value = filterData(
    {
      v1: 'start_day_count',
      v2: 'end_day_count',
      v3: 'date_count',
      v4: 'dateTypeCoun',
      v5: 'start_last_count',
      v6: 'end_last_count'
    },
    re
  )
  
  let r= rqRatio.value.find(e=>e.v3=='日');
    r.v1=getDateCurrentSub(1)
    r.v2=getDateCurrentSub(1)
    r.v5=getDateCurrentSub(2)
    r.v6=getDateCurrentSub(2)

    let dateD=new Date();

    const currentDayOfWeek = dateD.getDay();
    const currentDayOfDate = dateD.getDate();

    const week1=currentDayOfWeek==2

    let z= rqRatio.value.find(e=>e.v3=='周');
    if(week1){
      let d=getWeekCurrentSubCustom()
      console.log(d)
      z.v1=d[0]
      z.v2=d[1]
      z.v5=d[2]
      z.v6=d[3]
    }
  
    // const month1=currentDayOfDate==1;
    const month1=currentDayOfDate==1;

    let y= rqRatio.value.find(e=>e.v3=='月');
    if(month1){
      let d=getMonthCurrentSub()
      let d2=getMonthCurrentSub(new Date(d[0]))
      console.log(d)
      y.v1=d[0]
      y.v2=d[1]
      y.v5=d2[0]
      y.v6=d2[1]
    }

  console.log(rqRatio)

  let res = await getData3()
  console.log(res)

  const data = filterData({ name: 'name', zy: '自研', lyplus: '联营PLUS', ly: '联营' }, res)
  data.forEach(e=>{
    e.zy=parseFloat(e.zy)
    e.lyplus=parseFloat(e.lyplus)
    e.ly=parseFloat(e.ly)
  })
  let xiaoshou = data.find(e => e.name == '销售')
  let xiaohao = data.find(e => e.name == '消耗')
  let tuikuan = data.find(e => e.name == '退款')

  console.log(data)
  let res2 = await getData4()
console.log(res2)
const data2 = filterData({ name: 'name', amb:"阿米巴" }, res2)
console.log(data2)

data2.forEach(e=>{
    e.amb=parseFloat(e.amb)
  })
let xiaoshou2 = data2.find(e => e.name == '销售')||{amb:0}
  let xiaohao2 = data2.find(e => e.name == '消耗')||{amb:0}
  let tuikuan2 = data2.find(e => e.name == '退款')||{amb:0}

console.log(data2)

  myChart = echarts.init(chartRef1.value)
  myChart2 = echarts.init(chartRef2.value)

  const option = {
    grid: {
      left: '2%', // 图表距离容器左边界的距离
      right: '2%', // 图表距离容器右边界的距离
      top: '25%', // 图表距离容器上边界的距离
      bottom: '5%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color,
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'cross',
        crossStyle: {
          color: '#999'
        }
      }
    },
    legend: {
      show: true,
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
      symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）
      textStyle: {
        color: '#fff',
        fontSize:isMobile()?20:12
      }
    },
    xAxis: [
      {
        type: 'category',
        data: ['销售', '消耗', '退款'],
        axisPointer: {
          type: 'shadow'
        },
        axisLabel: {
          color: '#fff',
          textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
        },
        axisLine: {
          color: '#000',
          show: false
        },
        axisTick: {
          show: false
        },
        splitLine: {}
      }
    ],
    yAxis: [
      {
        type: 'value',
        axisLabel: {
          color: 'rgba(255, 255, 255, 1)',
          textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
        },
        axisLine: {
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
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
      {
        type: 'value',
        axisLabel: {
          color: 'rgba(255, 255, 255, 1)'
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
        name: '自研(元)',
        type: 'bar',
        data: [xiaoshou.zy, xiaohao.zy, tuikuan.zy],
        label: {
          show: true,
          position: 'top',
          color: '#fff',
          formatter: '¥{c}',
          fontSize:isMobile()?18:12

        },
        barWidth: 18,
        barGap: '50%'
      },
      {
        name: '联营PLUS(元)',
        type: 'bar',
        data: [xiaoshou.lyplus, xiaohao.lyplus, tuikuan.lyplus],

        label: {
          show: true,
          position: 'top',
          color: '#fff',
          formatter: '¥{c}',
          fontSize:isMobile()?18:12

        },
        barWidth: 18,
        barGap: '50%'
      },
      {
        name: '联营(元)',
        type: 'bar',
        data: [xiaoshou.ly, xiaohao.ly, tuikuan.ly],

        label: {
          show: true,
          position: 'top',
          color: '#fff',
          formatter: '¥{c}',
          fontSize:isMobile()?18:12

        },
        barWidth: 18,
        barGap: '50%'
      }
    ]
  }
  myChart.setOption(option)
  const option2 = JSON.parse(JSON.stringify(option))
  option2.series.splice(1, 2)
  option2.series[0].name = '阿米巴(元)'
  option2.series[0].data=[xiaoshou2.amb,xiaohao2.amb,tuikuan2.amb]
  myChart2.setOption(option2)

  window.addEventListener('resize', () => {
    myChart.resize()
    myChart2.resize()
  })
})
</script>

<style lang="less" scoped>
.rightCon {
  width: 25vw;
  display: flex;
  flex-direction: column;
  color: white;
  flex-shrink: 0;

  .imgTitle1 {
    width: 51rem;
    height: 9.6rem;
    background: url('../../assets/xsj/imgTitleRight1.svg') no-repeat;
    background-size: 100% 100%;
  }
  .imgTitle2 {
    background: url('../../assets/xsj/imgTitleRight2.svg') no-repeat;
    background-size: 100% 100%;
  }
  .imgTitle3 {
    background: url('../../assets/xsj/imgTitleRight3.svg') no-repeat;
    background-size: 100% 100%;
  }
  .top {
    display: flex;
    flex-direction: column;
    background: linear-gradient(180deg, rgba(25, 46, 99, 0) 0%, #192e63 100%);
    align-items: center;
    padding-bottom: 1rem;
    margin-top: -2rem;
    .yjihua {
      margin-top: 1rem;
      .ntop {
        display: flex;
      }
    }
    .njihua {
      width: 45.9rem;
      height: 12.3rem;
      background: url('../../assets/xsj/imgRbg1.svg') no-repeat;
      background-size: 100% 100%;
      display: flex;
      flex-direction: column;
      .nbg {
        width: 9.4rem;
        height: 2.3rem;
        background: url('../../assets/xsj/imgRbg2.svg') no-repeat;
        background-size: 100% 100%;
        margin-top: 0.5rem;
      }
      .ybg {
        width: 9.4rem;
        height: 2.3rem;
        background: url('../../assets/xsj/imgRbg3.svg') no-repeat;
        background-size: 100% 100%;
        margin-top: 0.5rem;
      }
      .ntextbody {
        display: flex;
        padding: 0 2rem;
        margin-top: 1rem;
        justify-content: space-between;

        .ntext {
          display: flex;
          flex-direction: column;
          font-size: 1.4rem;
          color: rgba(49, 251, 251, 1);
          align-items: center;
          justify-content: center;

          .num {
            font-size: 2.4rem;
            span {
              font-size: 1.2rem;
            }
          }
          &:last-child {
            color: #31FBFB;
          }
        }
      }
    }
  }
  .two {
    display: flex;
    flex-direction: column;
    background: linear-gradient(180deg, rgba(25, 46, 99, 0) 0%, #192e63 100%);
    align-items: center;
    justify-content: center;
    margin-top: -2rem;
    .dateBody {
      margin-left: auto;
      margin-right: 1rem;
    }
    .chart {
      width: 25vw;
      height: 18.8vh;
    }
  }

  .radio {
    flex-shrink: 0;
    border: 1px solid rgba(49, 251, 251, 1);
    :deep(.ed-radio__label) {
      color: rgba(193, 209, 255, 1);
      padding: 0 0.8rem;
      font-size: 1.2rem;
    }
    :deep(.ed-radio__input) {
      display: none;
    }
    .ed-radio {
      margin-right: 0;
      border-left: 1px solid rgba(49, 251, 251, 1);
      height: 3rem;

      &:first-child {
        border-left: 0px solid rgba(49, 251, 251, 1);
      }
    }
    :deep(.is-checked) {
      background: linear-gradient(
        262.9deg,
        rgba(54, 255, 243, 0.4) 4.41%,
        rgba(54, 135, 255, 0.324) 93.45%
      );
      .ed-radio__label {
        color: rgba(255, 255, 255, 1);
      }
    }
  }
  .select {
    flex-shrink: 0;
    line-height: 16px;

    margin-left: 5rem;
    margin-top: 1rem;
    width: 10rem;
    :deep(.ed-input) {
      height: 2rem;
    }
    :deep(.ed-input__inner) {
      height: 2rem;
    }
    color: white;
    :deep(.ed-input__wrapper) {
      .ed-input__inner {
        color: white;
      }
      box-sizing: border-box;
      box-shadow: none !important;
      border: 1px solid rgba(49, 251, 251, 1);
      background: linear-gradient(
        262.93deg,
        rgba(54, 255, 243, 0.2) -63.39%,
        rgba(54, 135, 255, 0) 93.47%
      );
    }
  }
}
</style>
