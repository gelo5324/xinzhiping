<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text">{{ title }}</div>
    </div>

    <div class="content">
      <Base :loadingData="loadingData" :leftList="leftList" @change="changePaga">
        <div class="search">
          <div class="selectcon-body">
            <xmItem @change="xmItemChange" ref="xmItemRef"></xmItem>

            <div class="selectcon" @click.stop>
              <div class="name">时间</div>
              <el-date-picker
                v-model="pickerValue"
                type="daterange"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                @change="getList"
                style="width: 300px"
              />
            </div>
          </div>

          <div class="selectcon-btn">
            <el-button @click="reset" style="margin-left: auto">重置</el-button>
            <ExportBtn :chart="chart" :disable="loadingData" :customRequest="customRequest" :excelName="title"></ExportBtn>
          </div>
        </div>
      </Base>
    </div>
  </div>
</template>

<script setup>
import router from '@/router'
import { isMobile } from '@/utils/utils'
import Base from "@/views/customPage/component/400/baseTable.vue"
import { ref, onMounted, reactive } from 'vue'
import { shareProxy } from '@/views/share/link/ShareProxy'
import { filterData, formatNumber, formatNumber2, getCurrentMonthFirstAndLastDay, formatDate } from '@/views/customPage/utils'
import { ElMessage } from 'element-plus'
import cookie from 'js-cookie'
import ExportBtn from "@/views/customPage/component/400/export.vue"
import xmItem from "../component/400/xmItem.vue"

// Constants
const title = '400-第三方报事报表'

// Reactive references
const chart = ref(null)
const loading = ref(false)
const loadingData = ref(true)
const mobile = ref(isMobile())
const xiangmu = ref([])
const xmItemRef = ref(null)

// Date picker setup
const { start, end } = getCurrentMonthFirstAndLastDay()
const pickerValue = ref([start, end])

// Abort controller for API requests
let controller = null

// Table data structure
const leftList = reactive({
  headerKey: "key",
  paginationDisalbe: true,
  itemWidth: 'auto',
  header: [
            {"key": "regionalCompany", "name": "区域" },
            {"key": "cityCompany", "name": "城市" },
            {"key": "projectRegion", "name": "大区" },
            {"key": "projectName", "name": "项目" },
            {"key": "thirdPartyProcessing", "name": "第三方处理", children: [
                {"key": "informationReport", "name": "报事数" },
                {"key": "informationDispose", "name": "处理数" },
                {"key": "informationDisposeRate", "name": "处理率" }
            ]}
  ],
  total: null,
  list: []
})

// Pagination variables
let _pageSize = 100
let _currentPage = 1

// Methods
const changePaga = ({ pageSize, currentPage, isInitial }) => {
  _pageSize = pageSize
  _currentPage = currentPage
  if (!isInitial) {
    getList()
  }
}

const reset = () => {
  pickerValue.value = [start, end]
  xiangmu.value = []
  xmItemRef.value.reset()
  getList()
}

const xmItemChange = (newValue) => {
  xiangmu.value = newValue
  getList()
}

const getList = async (options = {}) => {
  const { isExport = false } = options
  
  try {
    if (!isExport) {
      loadingData.value = true
    }

    const startDate = formatDate(pickerValue.value[0])
    const endDate = formatDate(pickerValue.value[1])
    const projectNames = [...new Set(xiangmu.value.map(e => e[4]))]

    if (!projectNames.length) {
      if (!isExport) {
        ElMessage.warning("请选择项目！")
        loadingData.value = false
      }
      return
    }

    // Cancel previous request if exists
    if (controller) {
      controller.abort()
    }
    controller = new AbortController()

    const token = cookie.get('token')
    const headers = {
      "Authorization": `Bearer ${token}`,
      "Content-Type": "application/json"
    }

    const requestBody = {
      startTime: startDate,
      endTime: endDate,
      projectId: "3",
      projectNameList: projectNames
    }

    const requestOptions = {
      method: 'POST',
      headers,
      body: JSON.stringify(requestBody),
      redirect: 'follow',
      signal: controller.signal
    }

    if (isExport) {
      return new Promise((resolve, reject) => {
        fetch("xzp/api/bi/Module400/getThirdReporting/export", requestOptions)
          .then(response => {
            if (!response.ok) {
              reject(new Error(`HTTP error! status: ${response.status}`))
              return
            }
            resolve(response.blob())
          })
          .catch(error => {
            reject(error)
          })
      })
    } else {
      const response = await fetch("xzp/api/bi/Module400/getThirdReporting", requestOptions)
      
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`)
      }

      const res = await response.json()
      console.log(res)
      
      leftList.list = res.data || []
      leftList.total = res.data?.length || 0
    }
    
  } catch (error) {
    if (error.name !== 'AbortError') {
      console.error('获取数据失败:', error)
      if (!isExport) {
        ElMessage.error('获取数据失败，请重试')
      }
    }
    if (isExport) {
      throw error
    }
  } finally {
    if (!isExport) {
      loadingData.value = false
    }
  }
}

// Lifecycle hooks
onMounted(async () => {
  document.title = title
  console.log('onMounted')
  
  if (isMobile()) {
    const screenWidth = window.innerWidth
    const s = screenWidth / 750
    document.documentElement.style.fontSize = '16px'
    const view = document.getElementById('viewport')
    if (view) {
      view.content = `width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
    }
  }
  
  window.dispatchEvent(new Event('resize'))
})

// Event listeners
window.addEventListener('resize', () => {
  const screenWidth = window.innerWidth
  const screenHeight = window.innerHeight
  
  if (!isMobile()) {
    const s = Math.min(screenWidth / 1920, screenHeight / 1080)
    const rootFontSize = 10 * s
    document.documentElement.style.fontSize = rootFontSize + 'px'
  }
})

// Export function
const customRequest = () => {
  return getList({ isExport: true })
}

// Initialize
shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(() => {
  loading.value = true
})
</script>

<style lang="less">
.ed-loading-mask {
  background: rgba(0, 0, 0, 0);
}

html,
body,
.body {
  background-color: white;
  height: 100%;
}

@font-face {
  font-family: YouSheBiaoTiHei;
  src: url('../assets/YouSheBiaoTiHei-2.ttf');
}

.ed-cascader-panel {
  .ed-cascader-node {
    padding: 0 30px 0 20px;
  }
}

.ed-select-dropdown {
  max-width: 300px;
}
</style>

<style lang="less" scoped>
html,
body,
.body {
  background-color: rgba(236, 238, 248, 1);
}

.herder {
  width: 100%;
  height: 8rem;
  background: url('../assets/khhxbb/header.svg') no-repeat;
  background-size: 100% 100%;
  display: flex;
  justify-content: center;
  
  .text {
    width: 50rem;
    height: 5rem;
    font-family: YouSheBiaoTiHei;
    font-size: 4.2rem;
    font-weight: 400;
    color: white;
    text-align: center;
  }
}

.body {
  position: relative;
  background-size: 100% 100%;
  width: 100vw;
  height: 100vh;
}

.search {
  display: flex;
  gap: 2rem;
  margin-bottom: 2rem;
  justify-content: space-between;
}

.selectcon-body {
  display: flex;
  gap: 1rem;
  flex-wrap: wrap;
}

.selectcon-btn {
  display: flex;
  gap: 1rem;
}

.selectcon {
  display: flex;
  align-items: center;
  font-size: 14px;
  gap: 1rem;
  color: #000;
  
  .name {
    white-space: nowrap;
  }
}

.content {
  display: flex;
  padding: 0 4rem 1.5rem 4rem;
  margin-top: 2rem;
  flex-direction: column;
}

.isMobile {
  .content {
    margin-top: 0rem;
    padding: 2rem 2rem 0;
    
    .one {
      width: 100%;
    }
    
    .center {
      padding-bottom: 0;
      
      :deep(.selectcon-body) {
        flex-wrap: wrap;
        gap: 1rem;
        
        .zhankai {
          position: absolute;
          right: 0;
          bottom: -.7rem;
        }
        
        .name {
          min-width: 60px;
        }
      }
      
      :deep(.ed-collapse-item__header) {
        align-items: flex-end;
        height: auto;
      }
    }
  }
}

.info {
  position: fixed;
  top: 0;
  left: 0;
  background: rgba(0, 0, 0, .5);
  width: 100vw;
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 10;
  
  :deep(.table) {
    background: white;
  }
}
</style>