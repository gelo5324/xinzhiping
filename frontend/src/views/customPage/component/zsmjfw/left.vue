<template>
    <div class='left-container'>
        <Title text='租售'></Title>
        <Title2 :text='textArr[0]' ></Title2>
        <oneCon :data="data1"  v-loading="loadingArr[0]"></oneCon>
        <Title2 :text='textArr[1]' ></Title2>
        <DoubleBarChart :data="chartData" v-loading="loadingArr[1]" />
        <Title2 :text='textArr[2]' desc="/#/custom/zsfwhsxxb/3fyLqbCc"></Title2>
        <DataTable :data="tableData" :columns="tableColumns"  v-loading="loadingArr[2]"/>
    </div>  
</template> 

<script setup>
import { reactive, ref, watch } from 'vue'
import { filterData, formatNumber, formatNumber2, getLastDayOfMonth, formatDate } from '../../utils'
import { getDataFilter } from '@/api/chart'
import Title from './title.vue'
import Title2 from './title2.vue'
import OneCon from './oneCon.vue'
import DoubleBarChart from './doubleBarChart.vue'
import DataTable from './dataTable.vue'
import cookie from 'js-cookie'
import { isMobile } from '@/utils/utils'

const textArr = ref(['总览', '月度统计', '项目换手统计'])
const loadingArr = reactive([true, true, true, true])

const props = defineProps({
  date: {
    type: Date
  }
})

// 卡片数据
const data1 = ref(isMobile()?
[
{ title: '年度预估换手', value: 0, unit: '套', field: 'yearEstimateChange', valueType: 'number' },
  { title: '年度实际换手', value: 0, unit: '套', field: 'yearActualChange', valueType: 'number' },
  { title: '年度实际换手率', value: 0, unit: '%', field: 'yearChangeRate', valueType: 'percent' },
  { title: '年度换手预实比', value: 0, unit: '%', field: 'yearPreActual', valueType: 'percent', isChart: true },
  { title: '上月换手预实比', value: 0, unit: '%', field: 'monthPreActual', valueType: 'percent', isChart: true },

  { title: '年度预估换手率', value: 0, unit: '%', field: 'yearEstimatePreActual', valueType: 'percent' },

  { title: '月度最低换手', value: 0, unit: '套', field: 'monthEstimateChange', valueType: 'number' },
  { title: '上月实际换手', value: 0, unit: '套', field: 'monthActualChangeLast', valueType: 'number' },

  { title: '本月实际换手', value: 0, unit: '套', field: 'monthActualChange', valueType: 'number' },
  { title: '本月换手预实比', value: 0, unit: '%', field: 'monthPreActualLast', valueType: 'percent' } 
]:
[
  { title: '年度预估换手', value: 0, unit: '套', field: 'yearEstimateChange', valueType: 'number' },
  { title: '年度实际换手', value: 0, unit: '套', field: 'yearActualChange', valueType: 'number' },
  { title: '年度换手预实比', value: 0, unit: '%', field: 'yearPreActual', valueType: 'percent', isChart: true },
    { title: '年度预估换手率', value: 0, unit: '%', field: 'yearEstimatePreActual', valueType: 'percent' },

  { title: '年度实际换手率', value: 0, unit: '%', field: 'yearChangeRate', valueType: 'percent' },

  { title: '月度最低换手', value: 0, unit: '套', field: 'monthEstimateChange', valueType: 'number' },
  { title: '上月实际换手', value: 0, unit: '套', field: 'monthActualChangeLast', valueType: 'number' },
  { title: '上月换手预实比', value: 0, unit: '%', field: 'monthPreActual', valueType: 'percent', isChart: true },

  { title: '本月实际换手', value: 0, unit: '套', field: 'monthActualChange', valueType: 'number' },
  { title: '本月换手预实比', value: 0, unit: '%', field: 'monthPreActualLast', valueType: 'percent' }
])

// 双柱状图数据（1-10月）
const chartData = ref([
])

// 表格列配置
const tableColumns = ref([
  { prop: 'region', label: '战区', width: '40', align: 'center', showOverflowTooltip: true },
  { prop: 'project', label: '项目名称', align: 'center', showOverflowTooltip: true },
  { prop: 'store', label: '门店', align: 'center', showOverflowTooltip: true },
  { prop: 'yearEstimateChange', label: '年度预估换手(套)', width: '60', align: 'center', showOverflowTooltip: true },
  { prop: 'yearActualChange', label: '年度实际换手(套)', width: '60', align: 'center', showOverflowTooltip: true },
//   { prop: 'yearEstimateRate', label: '年度预估换手率(%)', width: '50', align: 'center', showOverflowTooltip: true },
  { prop: 'yearChangeRate', label: '年度实际换手率(%)', width: '70', align: 'center', showOverflowTooltip: true },
  { prop: 'monthEstimateChange', label: '月度最低换手(套)', width: '70', align: 'center', showOverflowTooltip: false },
//   { prop: 'lastMonthActual', label: '上月实际换手(套)', width: '50', align: 'center', showOverflowTooltip: true },
  { prop: 'monthPreActual', label: '上月换手预实比(%)', type: 'progress', align: 'center' },
  { prop: 'warningIconColumn', label: '预警', width: '50', type: 'warningIconColumn', align: 'center' },
  { prop: 'monthActualChange', label: '本月实际换手(套)', width: '70', align: 'center' },
  { prop: 'monthPreActualLast', label: '本月换手预实比(%)', width: '70', align: 'center' }
])

  // 表格数据
  const tableData = ref([])
  let controller = new AbortController();;

  watch(() => props.date, (newDate) => {

    if (!newDate) return
    loadingArr[0] = true
    loadingArr[1] = true
    loadingArr[2] = true

    const firstDayOfMonth = new Date(newDate)
    firstDayOfMonth.setDate(1)
    const date = formatDate(firstDayOfMonth)

    const token=  cookie.get('token')

    var myHeaders = new Headers();
    myHeaders.append("Authorization", "Bearer "+token);
    myHeaders.append("Content-Type", "application/json");

    var raw = JSON.stringify({
  "period":date,
  "type":"换手",
    });
    if(controller){
      controller.abort();
      controller = new AbortController();
    } 


    var requestOptions = {
    method: 'POST',
    headers: myHeaders,
    body: raw,
    redirect: 'follow',
    signal: controller.signal 
    };

    fetch("xzp/api/bi/HouseCustomerChange/getOverallData", requestOptions)
    .then(response =>{
      response.json().then(res=>{
        loadingArr[0] = false
        const data = res?.data || {}
        data1.value = data1.value.map(item => {
          const rawValue = data[item.field]
          let value = rawValue
          if (item.valueType === 'percent') {
            value = toPercentNumber(rawValue)
          } else if (item.valueType === 'number') {
            value = toNumber(rawValue)
          } else if (rawValue === null || rawValue === undefined) {
            value = 0
          }
          return { ...item, value }
        })
      })
    })
    .catch(error => console.log('error', error))
    fetch("xzp/api/bi/HouseCustomerChange/getMonthData", requestOptions)
    .then(response =>{
      response.json().then(res=>{
        loadingArr[1] = false
       chartData.value = res?.data || []
      })
    })
    .catch(error => console.log('error', error))
    fetch("xzp/api/bi/HouseCustomerChange/getProjectData", requestOptions)
    .then(response =>{
      response.json().then(res=>{
        loadingArr[2] = false
        res.data.forEach(item => {
          item.warningIconColumn =item.monthPreActual==null?null:toPercentNumber(item.monthPreActual)
        })
        console.log(res.data)
       tableData.value = res?.data || []
      })
    })
    .catch(error => console.log('error', error))
  }, { immediate: true })

const toNumber = (value) => {
  if (value === null || value === undefined || value === '') return 0
  const num = Number(value)
  return Number.isNaN(num) ? 0 : num
}

const toPercentNumber = (value) => {
  if (value === null || value === undefined || value === '') return 0
  if (typeof value === 'string') {
    const cleaned = value.replace(/%/g, '')
    const num = parseFloat(cleaned)
    return Number.isNaN(num) ? 0 : num
  }
  return toNumber(value)
}
</script>

<style lang="less" scoped>
.left-container {
    width: 100%;
    height: 86vh; /* Changed to 20vh for better responsiveness */
    background: url('../../assets/ttyjkb/bg.png') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    display: flex;
    align-items: center;
    flex-direction: column;  /* Added to set the direction of flex items */

}

</style>