<template>
  <div class="centerCon" :class="{ isMobile: isMobile() }">
    <div class="text">收费合计</div>
    <div class="value" v-loading="loadingArr[0]">{{ value }}<span>万元</span></div>
    <div class="chart-body" v-loading="loadingArr[1]">
      <div class="text">收费完成情况</div>
          <el-radio-group v-model="select" @change="selectChange" class="radio">
                        <el-radio  label="0">日</el-radio>
                        <el-radio  label="1">周</el-radio>
                        <el-radio  label="2">月</el-radio>
                    </el-radio-group> 
      <div class="chart" ref="chartRef"></div>
    </div>
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref, reactive, watch } from 'vue'
import * as echarts from 'echarts'
import center1 from '../../json/cwkb/center1.json'
import center2 from '../../json/cwkb/center2.json'
import center3 from '../../json/cwkb/center3.json'
import center4 from '../../json/cwkb/center4.json'
import { getDataFilter } from '@/api/chart'
import { filterData, formatNumber, formatNumber2, getLastDayOfMonth } from '../../utils'
import Title from './title.vue'
import { isMobile } from '@/utils/utils'
import router from '@/router'
import { req, n,n1, n2 } from './req'

const loadingArr = reactive([false, false, false])

const props = defineProps({
  date: Object
})
const value = ref(formatNumber(0))
const select=ref('0')
let myChart
let chartRef = ref(null)
let isonMounted = false
const updateChart = (data) => {
  const option = {
    grid: {
      left: '6%', // 图表距离容器左边界的距离
      right: '6%', // 图表距离容器右边界的距离
      top: '30%', // 图表距离容器上边界的距离
      bottom: '2%', // 图表距离容器下边界的距离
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
      data: ['当期', '清欠'],
      show: true,
      // left:"50%",
      itemWidth: 6, // 图例图标的宽度
      itemHeight: 6, // 图例图标的高度
      // symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）

      right: '5%',
      top: '15%',
      textStyle: {
        color: '#fff',
        fontSize: isMobile() ? 20 : 12
      }
    },
    xAxis: [
      {
        type: 'category',
        data: data.map(e=>e.tips),
        axisLabel: {
          color: '#fff',
          show: true,

          textStyle: {
            color: '#fff',
            fontSize: isMobile() ? 20 : 12
          },
          formatter: function (value,index) {
            return data[index].s;
          }
        },
        axisLine: {
          color: '#000',
          show: true,
          lineStyle: {
            color: 'rgba(255,255,255,0.2)'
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
        name: '单位：万元',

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
            color: 'rgba(255,255,255,.2)'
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
        name: '当期',
        type: 'bar',
        stack: 'stack',
        data: data.map(e=>n1(e.current)),
        itemStyle: {
          color: '#5AD8A6'
        },

        barWidth: 10
      },

      {
        name: '清欠',
        type: 'bar',
        stack: 'stack',
        data: data.map(e=>n1(e.clear)),
        itemStyle: {
          color: '#FF9827'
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
      }
    ]
  }
  myChart.clear()
  myChart.setOption(option)
}
const getList = () => {
  loadingArr[0] = true
  // req({ key: 'property_board_fee_total', params: {} }).then(result => {
  //   console.log(result)
  //   const data = result.data[0]
  //   value.value = formatNumber(n(data['收费合计']))
  //   loadingArr[0] = false
  // })
  let setInt=setInterval(() => {
    if(window.rightTotal!=undefined&&window.leftTotal!=undefined){
      value.value = formatNumber(n(window.rightTotal+window.leftTotal))
      clearInterval(setInt)
        loadingArr[0] = false
    }
  }, 200)
 selectChange()
}
const selectChange=(e)=>{

      loadingArr[1] = true
      let keys=['property_board_fee_day','property_board_fee_week','property_board_fee_month']
  req({ key: keys[select.value], params: {} }).then(result => {
    console.log(result)
    const data = result.data;
         data.forEach((e,index) => {
            e.legend=e['坐标'];
            e.current=e['当期']
            e.clear=e['清欠']
            if(select.value==0){
              e.s=e.legend.split('-')[2]+'日'
              e.tips=e.legend;
            }else if(select.value==1){
              e.s=index+1+'周'
              e.tips=e.legend;

            }
            else if(select.value==2){
              e.s=e.legend.split('-')[1]+'月'
              e.tips=e.legend;

            }
         })      
      updateChart(data)

    loadingArr[1] = false
  })

}
onMounted(async () => {
  myChart = echarts.init(chartRef.value)

  window.addEventListener('resize', () => {
    myChart.resize()
  })
  getList()
})
</script>

<style lang="less" scoped>
.centerCon {
  width: 38vw;
  display: flex;
  flex-direction: column;
  align-items: center;
  height: 88vh;
  background: url('../../assets/wyfsjkb/c.png') no-repeat;
  background-size: contain;
  background-position: 0 -13rem;
  padding: 0 4rem;
  filter: brightness(1.4);
  .text {
    font-size: 2.8rem;
    color: #63d6ff;
    margin-top: 21rem;
  }

  .value {
    font-size: 8rem;
    color: #ffffff;
    font-weight: bold;
    span {
      font-size: 1.6rem;
    }
  }
  .chart-body {
    width: 59rem;
    height: 31rem;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    background: url('../../assets/wyfsjkb/centerBg2.svg') no-repeat;
    background-size: 100% 100%;
    position: absolute;
    bottom: 0rem;
    filter: brightness(0.8);

    .text {
      font-size: 2.4rem;
      color: #63d6ff;
      font-family: YouSheBiaoTiHei;
      position: absolute;
      top: 0;
      left: 15rem;
      margin-top: 0;
    }

    .chart {
      width: 100%;
      height: 24rem;
      // background: red;
      position: relative;
    }
  }
}
.radio{
        position: absolute;
        top:0;
        right:1rem;
        flex-shrink: 0;
        // margin-right: .5rem;
        // border: 1px solid rgba(49, 151, 246, 1);
        :deep(.ed-radio__label){
            color: rgba(49, 151, 246, 1);
            padding: 0 .5rem;
            font-size: 1.8rem;
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            margin-right: 0;
            height: 2.4rem;
 
         
        }
        :deep(.is-checked){
            // background: rgba(49, 151, 246, 0.2);
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
        }
    }
</style>
