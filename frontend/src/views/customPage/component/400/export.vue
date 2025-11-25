<template>
    <el-button
        type="primary"
        @click.stop="click"
        :disabled="disable"
        :loading="loading"
    >
    导出
    </el-button>        
</template>
<script setup>
import { ref, watch, onMounted } from 'vue'
import { innerExportDetails } from '@/api/chart'

const props = defineProps({
  chart: {
    type: Object,
    required: true
  },
  disable: {
    type: Boolean,
    default: false
  },
  customRequest: {
    type: Function,
    default: undefined
  },
  excelName: {
    type: String,
    default: ''
  }
})
const loading = ref(false)
let excelName = '';
const click = () => {
  loading.value = true

  if(props.customRequest)return props.customRequest().then(res=>{
    btnExport(res)
    loading.value = false
  })
    const chart = props.chart
       excelName = chart.title
      let request = {
        proxy: null,
        viewId: chart.id,
        viewInfo: chart,
        viewName: excelName
      }
      if (chart.type.includes('chart-mix')) {
        const req1 = getExcelDownloadRequest(chart.data.left)
        const req2 = getExcelDownloadRequest(chart.data.right)
        request = {
          ...request,
          multiInfo: [req1, req2]
        }
      } else {
        const req = getExcelDownloadRequest(chart.data)
        request = {
          ...request,
          ...req
        }
      }
    
    
    
      innerExportDetails(request)
        .then(res => {
            loading.value = false

            btnExport(res.data)
      
        })
        .catch(() => {
            loading.value = false
          console.error('Excel download error')
          callBack('error')
        })
}

const btnExport = (data)=>{
  const blob = new Blob([data], { type: 'application/vnd.ms-excel' })
            const link = document.createElement('a')
            link.style.display = 'none'
            link.href = URL.createObjectURL(blob)
            link.download = (props.excelName|| excelName )+ '.xlsx' // 下载的文件名
            document.body.appendChild(link)
            link.click()
            document.body.removeChild(link)
}
const getExcelDownloadRequest = data => {
  const fields = JSON.parse(JSON.stringify(data.fields))
  const tableRow = JSON.parse(JSON.stringify(data.tableRow))
  const excelHeader = fields.map(item => item.chartShowName ?? item.name)
  const excelTypes = fields.map(item => item.deType)
  const excelHeaderKeys = fields.map(item => item.dataeaseName)
  let excelData = tableRow.map(item => excelHeaderKeys.map(i => item[i]))
  let detailFields = []
  if (data.detailFields?.length) {
    detailFields = data.detailFields.map(item => {
      return {
        name: item.name,
        deType: item.deType,
        dataeaseName: item.dataeaseName
      }
    })
    excelData = tableRow.map(item => {
      return excelHeaderKeys.map(i => {
        if (i === 'detail' && !item[i] && Array.isArray(item['details'])) {
          const arr = item['details']
          if (arr?.length) {
            return arr.map(ele => detailFields.map(field => ele[field.dataeaseName]))
          }
          return null
        }
        return item[i]
      })
    })
  }
  return {
    header: excelHeader,
    details: excelData,
    excelTypes: excelTypes,
    excelHeaderKeys: excelHeaderKeys,
    detailFields: detailFields
  }
}
</script>
