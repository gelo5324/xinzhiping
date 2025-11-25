<template>
  <div class="two">
    <div class="left">
      <Title text="异常放行率" top="10"></Title>
      <el-radio-group v-model="datelabel" @change="changeDate" class="radio">
        <el-radio label="1">异常放行率排名</el-radio>
        <el-radio label="2">未收排名</el-radio>
      </el-radio-group>
      <List :obj="leftObject" v-loading="loadingArray[0]"></List>
    </div>
    <div class="right">
      <Title text="项目数据"></Title>
      <el-select
        v-model="select"
        placeholder="全部"
        size="small"
        class="select"
        @change="changeSelect"
      >
        <el-option
          v-for="item in options"
          :key="item.park_id"
          :label="item.name"
          :value="item.park_id"
        />
      </el-select>
      <div class="tips" v-if="tips">（注：{{ tips }}）</div>
      <div class="con">
        <div class="con-top">
          <div class="item" v-for="(item, index) in rightObject" :key="index" v-loading="loadingArray[1]">
            <div class="text">{{ item.name }}</div>
            <div class="num">{{ item.value }}</div>
          </div>
        </div>
        <div class="con-down">
          <div class="item">
            <div class="title-text">
              临停收入分析 <span>{{date.v3}}环比<span :class="{jiang:data5.wshb<0}">{{Math.round(data5.wshb*100)||0}}%</span></span>
            </div>
            <div class="chart" ref="chartRef1" v-loading="loadingArray[2]"></div>
          </div>
          <div class="item">
            <div class="title-text">
              手动抬杆率 <span>{{date.v3}}环比<span :class="{jiang:data6.hb<0}">{{Math.round(data6.hb*100)||0}}%</span></span>
            </div>
            <div class="chart" ref="chartRef2"  v-loading="loadingArray[2]"></div>
          </div>
          <div class="item item3">
            <div class="title-text">临停实收环比</div>
            <div class="chart" ref="chartRef3"  v-loading="loadingArray[2]"></div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
<script setup>
import { reactive, ref, onMounted, watch } from 'vue'
import Title from './title.vue'
import List from './list.vue'
import * as echarts from 'echarts'
import two1 from '../../json/xzt/two1.json'
import two2 from '../../json/xzt/two2.json'
import two3 from '../../json/xzt/two3.json'
import two4 from '../../json/xzt/two4.json'
import two5 from '../../json/xzt/two5.json'
import two6 from '../../json/xzt/two6.json'
import two7 from '../../json/xzt/two7.json'

import { filterData, formatNumber, formatNumber2 } from '../../utils'
import { getDataFilter } from '@/api/chart'
const loadingArray = reactive([true, true, true, true, true, true, true, true, true])
const tips=ref("");
const props = defineProps({
  date: Object
})
let find
watch(
  () => props.date,
  async _find => {
    find = _find
    console.log('two', find)
    loadingArray.forEach((e, index) => {
      loadingArray[index] = true
    })

    changeDate();

    if(!isonMounted){
        await new Promise((resolve=>{
           let setIn= setInterval(()=>{
               if(isonMounted){
                clearInterval(setIn)
                resolve();
               }
            },100)
        }))
    }
    getDataList()

  }
)
let data5=ref({ssje:0,wsje:0,wshb:0});
let data6=ref({ tgl:0,hb:0});
let data7=ref({shje:0,day:0});
const getDataList=async ()=>{
    loadingArray[1]=true;
    loadingArray[2]=true;
    data5.value.ssje=0;
    data5.value.wsje=0;
    data5.value.wshb=0;
    data6.value.tgl=0;
    data6.value.hb=0;
    data7.value.shje=0;
    data7.value.day=0;
    getCardData();
   await getData5();
   await getData6();
   await getData7();
   updateChart();
   loadingArray[2]=false;
}

const getData5=async ()=>{
    two5.chartExtRequest.filter[0].value=[find.v4]
    two5.chartExtRequest.filter[1].value=[find.v1]
    two5.chartExtRequest.filter[2].value=[find.v2]
    two5.chartExtRequest.filter[3].value=[find.v5]
    two5.chartExtRequest.filter[4].value=[find.v6]
    two5.chartExtRequest.filter[5].value=[select.value]

    let res = await getDataFilter(two5)
   console.log(res)
   let d=filterData({
    ssje:"实收金额",
    wsje:"未收金额",
    wshb:"未收环比",
   },res)[0]
   if(d){
     data5.value=d;

   }
}
const getData6=async ()=>{
    two6.chartExtRequest.filter[0].value=[find.v4]
    two6.chartExtRequest.filter[1].value=[find.v1]
    two6.chartExtRequest.filter[2].value=[find.v2]
    two6.chartExtRequest.filter[3].value=[find.v5]
    two6.chartExtRequest.filter[4].value=[find.v6]
    two6.chartExtRequest.filter[5].value=[select.value]
try{
  data6.value={ tgl:0,hb:0};

  let res = await getDataFilter(two6)
   console.log(res)
   data6.value=filterData({
    tgl:"抬杆率",
    hb:"环比",
   },res)[0]
   console.log(data6)
}catch{

}
  
}
const getData7=async ()=>{
    two7.chartExtRequest.filter[0].value=[find.v4]
    two7.chartExtRequest.filter[1].value=[find.v1]
    two7.chartExtRequest.filter[2].value=[find.v2]
    two7.chartExtRequest.filter[3].value=[select.value]

    let res = await getDataFilter(two7)
   console.log(res)
   data7.value=filterData({
    shje:"temporary_amount",
    day:"day",
   },res)
   data7.value.sort((a, b) => new Date(a.day) - new Date(b.day));

   console.log(data7)
}

const changeDate = () => {
  let req = datelabel.value == '1' ? two1 : two2
  req.chartExtRequest.filter[0].value = [find.v1]
  req.chartExtRequest.filter[1].value = [find.v2]
  loadingArray[0] = true
  leftObject.list=[]
  getDataFilter(req).then(res => {
    console.log(res)
    loadingArray[0] = false
    leftObject.list = filterData(
      {
        xmmc: '项目名称',
        ys: '应收/元',
        ss: '实收/元',
        ws: '未收/元',
        ycfxl: '异常放行率'
      },
      res
    )
    datelabel.value == '1'
      ? leftObject.list.sort((a, b) => b.ycfxl - a.ycfxl)
      : leftObject.list.sort((a, b) => b.ws - a.ws)
    leftObject.list.forEach(e => {
      e.ycfxl = Math.round(e.ycfxl * 100) + '%'
    })
  })
}
const select=ref("全部")
const datelabel = ref('1')

let leftObject = reactive({
  // header:{pm:"排名",xmmc:"项目名称",ys:"应收/元",ss:"实收/元",ycfxl:"异常放行率"},
  header: [
    { key: 'xmmc', name: '项目名称' },
    { key: 'ys', name: '应收/元' },
    { key: 'ss', name: '实收/元' },
    { key: 'ws', name: '未收/元' },
    { key: 'ycfxl', name: '异常放行率' }
  ],
  list: [

  ]
})
let rightObject = reactive([
  { name: '临停总应收(元)', value: '0' },
  { name: '临停实收(元)', value: '0' },
  { name: '产权车位欠卡率', value: '0%' },
  { name: '总车位', value: '0%' },
  { name: '过期车位', value: '0' }
])
const tipsObj={
  '西安鑫苑府':"临停不收费项目",
  '郑州鑫苑名城二期公寓':"车库未正常交付项目",
  '驻马店汝南兴悦壹品':"临停不收费项目",
  '北京盛世天玺':"临停不收费项目",
  '郑州金水观城':"车库未正常交付项目",
  '郑州国际新城四期（5号院）':"车库未正常交付项目",
  '郑州鑫苑名城三期':"车库未正常交付项目",
  '成都鑫苑城3号地':"车库未正常交付项目",
  '成都鑫苑城2号地':"车库未正常交付项目",
  '成都鑫苑悦秀名家（8号地块）':"车库未正常交付项目",
  '佛山鑫创名湖世家':"车库未正常交付项目",
  '漯河伯爵山':"临停不收费项目",
  '青岛灵山湾龙玺二期(R3)':"临停不收费项目",
  '青岛灵山湾龙玺一期(C2)':"临停不收费项目",
  '青岛科达御龙湾':"临停不收费项目",
  '徐州景园':"临停不收费项目",
  '驻马店泌阳尚东第一城':"临停不收费项目",
  '徐州景城':"临停不收费项目",
  '漯河尚书房':"临停不收费项目",

};
const changeSelect=(e)=>{
console.log(e,options)
  const find=options.find(s=>s.park_id==e);
  console.log(find)

  tips.value='';
  if(find){

    if(tipsObj[find.name]){
      tips.value=tipsObj[find.name];
    }
  }
// if(tips)
    getDataList()

}
const options=reactive([])
const getOptions=async ()=>{
   let res = await getDataFilter(two4)
   console.log(res)
   const data=filterData({
    park_id:"park_id",
    name:"name",
    project_name:"project_name",
   },res)
   console.log(data)
   data.forEach(e=>{
    options.push(e)
   })
   select.value=data[0].park_id
}
const getCardData=async ()=>{

    if(!find){
        await new Promise((resolve=>{
           let setIn= setInterval(()=>{
               if(find){
                clearInterval(setIn)
                resolve();
               }
            },100)
        }))
    }
    two3.chartExtRequest.filter[0].value=[find.v1]
    two3.chartExtRequest.filter[1].value=[find.v2]
    // two3.chartExtRequest.filter[2].value=[find.v5]
    // two3.chartExtRequest.filter[3].value=[find.v6]
    two3.chartExtRequest.filter[2].value=[select.value]

    let res = await getDataFilter(two3)
   console.log(res)
   const data=filterData({
    ltzys:"临停总应收(元)",
    ltss:"临停实收(元)",
    zcw:"总车位",
    gqcw:"过期车位",
    cqcwqkl:"产权车位欠卡率",
   },res)[0]
   rightObject[0].value=0
    rightObject[1].value=0
    rightObject[2].value="0%"
    rightObject[3].value=0
    rightObject[4].value=0
   if(data){
        rightObject[0].value=formatNumber(parseFloat(data.ltzys))
    rightObject[1].value=parseFloat(data.ltss)
    rightObject[2].value=Math.round(data.cqcwqkl*100)+"%"
    rightObject[3].value=data.zcw
    rightObject[4].value=data.gqcw
    console.log(data)
   }

   loadingArray[1]=false;

}
const chartRef1 = ref(null)
const chartRef2 = ref(null)
const chartRef3 = ref(null)
let isonMounted=false;
let myChart ;
let myChart2;
let  myChart3;

const updateChart=()=>{

    const option = {
    legend: {
      show: true,
      data: ['实收金额', '未收金额'],
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 5, // 图例图标的高度
      bottom: 0,
      left: 'center',
      textStyle: {
        color: '#fff',
        fontSize: '10'
      }
    },
    tooltip: {
        trigger: 'item',
    },

    series: [
      {
        type: 'pie',
        radius: ['50%', '60%'],
        //   avoidLabelOverlap: false,
        //   roundCap: true, // 添加这一行
        label: {
          show: true,
          formatter: '{d}%', // 显示标签名称和百分比
          fontSize: 12,
          color: '#fff'
        },
        labelLine: {
          show: true,
          length: 4, // 第一段线的长度
          length2: 4 // 第二段线的长度
        },
        data: [
          {
            value: data5.value.ssje,
            itemStyle: {
              color: 'rgba(74, 149, 255, 1)'
            },
            name: '实收金额'
          },
          {
            value: data5.value.wsje,
            itemStyle: {
              color: 'rgba(154, 252, 135, 1)'
            },
            name: '未收金额'
          }
        ]
      }
    ]
  }

  const option2 = {
    series: [
      {
        type: 'gauge',
        progress: {
          show: true,
          width: 8
        },
        axisLine: {
          lineStyle: {
            width: 8
          }
        },
        axisTick: {
          show: false
        },
        splitLine: {
          length: 0,
          lineStyle: {
            width: 2,
            color: '#999'
          }
        },
        axisLabel: {
          show: false,
          distance: 5,
          color: '#999',
          fontSize: 20
        },
        anchor: {
          show: false,
          showAbove: true,
          size: 15,
          itemStyle: {
            borderWidth: 10
          }
        },
        title: {
          show: false
        },
        detail: {
          valueAnimation: true,
          fontSize: 12,
          color: 'rgba(25, 254, 254, 1)',
          offsetCenter: [0, '70%'],
          formatter: '{value}%'
        },
        data: [
          {
            value: data6.value.tgl
          }
        ]
      }
    ]
  }

  const option3 = {
    grid: {
      left: '2%', // 图表距离容器左边界的距离
      right: '2%', // 图表距离容器右边界的距离
      top: '15%', // 图表距离容器上边界的距离
      bottom: '15%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(18, 155, 255, 1)'],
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
      bottom: '0',
      textStyle: {
        color: '#fff',
        fontSize: '10'
      }
    },
    xAxis: [
      {
        type: 'category',
        data:data7.value.map(e=>e.day),
        axisPointer: {
          type: 'shadow'
        },
        axisLabel: {
          color: '#fff'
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
          color: 'rgba(255, 255, 255, 1)'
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
        name: '实收金额(元)',
        type: 'bar',
        data:data7.value.map(e=>e.shje),
        label: {
          show: true,
          position: 'top',
          color: '#fff',
          formatter: '¥{c}'
        },
        barWidth: 18,
        barGap: '50%'
      }
    ]
  }
  myChart.clear()
  myChart2.clear()
  myChart3.clear()
  // 使用配置项生成图表
  myChart.setOption(option)
  myChart2.setOption(option2)
  myChart3.setOption(option3)
}
onMounted(async () => {
    await getOptions();
 
   myChart = echarts.init(chartRef1.value)
   myChart2 = echarts.init(chartRef2.value)
   myChart3 = echarts.init(chartRef3.value)
   
  

  window.addEventListener('resize', () => {
    myChart.resize()
    myChart2.resize()
    myChart3.resize()
  })
  isonMounted=true;
})
</script>
<style lang="less" scoped>
.two {
  position: relative;
  display: flex;

  gap: 3rem;
  .left {
    width: 32vw;
  }
  .right {
    width: 63vw;
    .con {
      padding: 3rem;
      margin-top: 1rem;
      background: linear-gradient(180deg, rgba(2, 47, 68, 0.9) 0%, rgba(2, 30, 57, 0.9) 100%);

      display: flex;
      flex-direction: column;
      .con-top {
        display: flex;
        gap: 3vw;
        .item {
          width: 10vw;
          height: 8rem;
          background: url('../../assets/xzt/rect1.svg') no-repeat;
          background-size: 100% 100%;
          display: flex;
          align-items: center;
          flex-direction: column;
          .text {
            font-size: 1.2rem;
            color: rgba(255, 255, 255, 0.6);
            margin-top: 1rem;
          }
          .num {
            font-size: 2.8rem;
            color: rgba(25, 254, 254, 1);
          }
        }
      }
      .con-down {
        display: flex;
        gap: 0vw;

        .item {
          width: 15vw;
          height: 17vh;
        //   background: red;

          .title-text {
            margin-top: 1rem;
            font-family: YouSheBiaoTiHei;
            font-size: 2rem;
            letter-spacing: 0.08em;
            color: white;
            text-align: center;
            span {
              font-family: PingFang SC;
              font-size: 1.3rem;
              span {
                color: #fb5729;
                margin-left: 0.5rem;

            
              }
              .jiang {
                  color: #5eff5a !important;
                }
            }
          }
          .chart {
            //  background: red;
            height: 16vh;
          }
        }
        .item3 {
          width: 30vw;
          height: 17vh;
        }
      }
    }
  }
  .tips{
    position: absolute;
    top: 1rem;
    color:white;
    font-size: 1.4rem;
    margin-left: 40rem;
  }
  .select {
    position: absolute;
    top: 0.5rem;
    flex-shrink: 0;

    margin-left: 15rem;
    color: white;
    :deep(.ed-input__wrapper) {
      .ed-input__inner {
        color: white;
      }
      box-sizing: border-box;
      box-shadow: none !important;
      border: none;
      background: url('../../assets/xzt/rect2.svg') no-repeat;
      background-size: 100% 100%;
      padding: 0.2rem 2rem;
    }
  }
}
.radio {
  // position: absolute;
  // right: 5rem;
  // top: 11rem;
  // z-index: 1;
  margin-top: 1rem;
  color: white;
  font-family: PingFang SC;
  font-size: 1.4rem;
  flex-shrink: 0;
  // border: 1px solid rgba(49, 251, 251, 1);
  :deep(.ed-radio__label) {
    color: rgba(193, 209, 255, 1);
    padding: 0 2.8rem;
    font-size: 1.4rem;
  }
  :deep(.ed-radio__input) {
    display: none;
  }
  .ed-radio {
    margin-right: 0;
    // border-left: 1px solid rgba(49, 251, 251, 1);
    height: 3rem;

    // &:first-child{
    //     border-left: 0px solid rgba(49, 251, 251, 1);

    // }
  }
  :deep(.is-checked) {
    // background: linear-gradient(360deg, rgba(20, 254, 254, 0.2) 0%, rgba(20, 254, 254, 0) 100%, rgba(20, 254, 254, 0) 100%);
    background: url('../../assets/xzt/radio.png') no-repeat;
    background-size: 100% 100%;
    .ed-radio__label {
      color: rgba(255, 255, 255, 1);
    }
  }

  
}
</style>