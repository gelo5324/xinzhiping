<template>
  <div class="data-table">
    <el-table
      :data="tableData"
      style="width: 100%;height: 26vh;"
      :header-cell-style="headerCellStyle"
      :cell-style="cellStyle"
      :row-style="{fontSize:'12px',background: 'rgba(0,0,0,0)',color: 'rgba(213, 217, 223, 1)'}" 
      :header-row-style="{fontSize:'12px','background': 'linear-gradient(180deg, rgba(27, 76, 146, 0.5) 0%, rgba(27, 76, 146, 0.2) 100%)',color: 'rgba(56, 179, 249, 1)'}"
    >
    <el-table-column
      type="index"
      width="50"
      label="序号"
      align="center"
    />
      <template v-for="(column, index) in columns" :key="index">
        <!-- 进度条列 -->
        <el-table-column 
          v-if="column.type === 'progress'"
          :label="column.label"
          :width="column.width"
          :align="column.align || 'center'"
        >
          <template #default="scope">
            <div class="progress-cell" v-if="scope.row[column.prop]!=null">
              <el-progress
                :percentage="scope.row[column.prop]"
                :color="getProgressColor(scope.row[column.prop])"
                :show-text="true"
                :text-inside="true"
                :stroke-width="20"
              />
            </div>
          </template>
        </el-table-column>
        
        <!-- 预警图标列 -->
        <el-table-column 
          v-else-if="column.type === 'warningIconColumn'"
          :label="column.label"
          :width="column.width"
          :align="column.align || 'center'"
        >
          <template #default="scope">
            <div class="warning-cell" v-if="scope.row[column.prop]!=null">
              <el-icon v-if="scope.row[column.prop] >= 100" :size="20" color="#52C41A">
                <CircleCheck />
              </el-icon>
              <el-icon v-else-if="scope.row[column.prop] >= 50"  :size="20" color="#FAAD14">
                <Warning />
              </el-icon>
              <el-icon v-else :size="20" color="#FF4D4F">
                <CircleClose />
              </el-icon>
            </div>
          </template>
        </el-table-column>
        
        <!-- 普通列 -->
        <el-table-column 
          v-else
          :prop="column.prop"
          :label="column.label"
          :width="column.width"
          :align="column.align || 'center'"
          :show-overflow-tooltip="column.showOverflowTooltip !== false"
        />
      </template>
    </el-table>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { CircleCheck, Warning, CircleClose } from '@element-plus/icons-vue'

const props = defineProps({
  data: {
    type: Array,
    default: () => []
  },
  columns: {
    type: Array,
    default: () => []
  }
})

// 表格数据
const tableData = computed(() => {
  if (props.data && props.data.length > 0) {
    return props.data
  }
  // 默认数据
  return [
    // {
    //   index: 1,
    //   region: '中原',
    //   projectName: '郑州鑫苑名家',
    //   store: '郑州名家店',
    //   households: 'XX',
    //   yearEstimate: 'XX',
    //   yearActual: 'XX',
    //   yearEstimateRate: '90%',
    //   lastMonthActual: 'XX',
    //   yearActualRate: '90%',
    //   monthMin: 'XX',
    //   lastMonthRatio: 100,
    //   warningStatus: 'success',
    //   currentMonthActual: 'XX',
    //   currentMonthRatio: 'XX'
    // },
    // {
    //   index: 2,
    //   region: '西部',
    //   projectName: '成都鑫苑名家二期',
    //   store: '成都名家1店(二期)',
    //   households: 'XX',
    //   yearEstimate: 'XX',
    //   yearActual: 'XX',
    //   yearEstimateRate: '90%',
    //   lastMonthActual: 'XX',
    //   yearActualRate: '90%',
    //   monthMin: 'XX',
    //   lastMonthRatio: 90.25,
    //   warningStatus: 'warning',
    //   currentMonthActual: 'XX',
    //   currentMonthRatio: 'XX'
    // },
    // {
    //   index: 3,
    //   region: '中原',
    //   projectName: '郑州鑫苑世家',
    //   store: 'XX',
    //   households: 'XX',
    //   yearEstimate: 'XX',
    //   yearActual: 'XX',
    //   yearEstimateRate: 'XX',
    //   yearActualRate: 'XX',
    //   lastMonthActual: 'XX',
    //   monthMin: 'XX',
    //   lastMonthRatio: 90.25,
    //   warningStatus: 'warning',
    //   currentMonthActual: 'XX',
    //   currentMonthRatio: 'XX'
    // },
    // {
    //   index: 4,
    //   region: '中原',
    //   projectName: '济南国花',
    //   store: 'XX',
    //   households: 'XX',
    //   yearEstimate: 'XX',
    //   yearActual: 'XX',
    //   yearEstimateRate: 'XX',
    //   yearActualRate: 'XX',
    //   lastMonthActual: 'XX',
    //   monthMin: 'XX',
    //   lastMonthRatio: 50,
    //   warningStatus: 'error',
    //   currentMonthActual: 'XX',
    //   currentMonthRatio: 'XX'
    // },
    // {
    //   index: 5,
    //   region: '中原',
    //   projectName: 'xxx',
    //   store: 'XX',
    //   households: 'XX',
    //   yearEstimate: 'XX',
    //   yearActual: 'XX',
    //   yearEstimateRate: 'XX',
    //   lastMonthActual: 'XX',
    //   yearActualRate: 'XX',
    //   monthMin: 'XX',
    //   lastMonthRatio: 0,
    //   warningStatus: 'error',
    //   currentMonthActual: 'XX',
    //   currentMonthRatio: 'XX'
    // },
    // {
    //   index: 6,
    //   region: '中原',
    //   projectName: 'xxx',
    //   store: 'XX',
    //   households: 'XX',
    //   yearEstimate: 'XX',
    //   yearActual: 'XX',
    //   yearEstimateRate: 'XX',
    //   lastMonthActual: 'XX',
    //   yearActualRate: 'XX',
    //   monthMin: 'XX',
    //   lastMonthRatio: 0,
    //   warningStatus: 'error',
    //   currentMonthActual: 'XX',
    //   currentMonthRatio: 'XX'
    // },
    // {
    //   index: 7,
    //   region: '中原',
    //   projectName: 'xxx',
    //   store: 'XX',
    //   households: 'XX',
    //   yearEstimate: 'XX',
    //   yearActual: 'XX',
    //   yearEstimateRate: 'XX',
    //   lastMonthActual: 'XX',
    //   yearActualRate: 'XX',
    //   monthMin: 'XX',
    //   lastMonthRatio: 0,
    //   warningStatus: 'error',
    //   currentMonthActual: 'XX',
    //   currentMonthRatio: 'XX'
    // }
  ]
})

// 表头样式
const headerCellStyle = {
  background: 'rgba(10, 59, 145, 0)',
  color: '#4CC9FF',
  fontSize: '1.2rem',
  fontWeight: 'bold',
  borderBottom: '1px solid rgba(78, 158, 255, 0.2)'
}

// 单元格样式
const cellStyle = {
  background: 'transparent',
  color: '#fff',
  fontSize: '1.2rem',
  borderBottom: '1px solid rgba(78, 158, 255, 0.1)'
}

// 根据百分比获取进度条颜色
const getProgressColor = (percentage) => {
  if (percentage >= 90) {
    return '#52C41A' // 绿色
  } else if (percentage >= 50) {
    return '#FAAD14' // 橙色
  } else {
    return '#FF4D4F' // 红色
  }
}
</script>

<style lang="less" scoped>
.data-table {
  width: 48vw;
  margin-top: 1rem;
  padding: 0 2rem;
  
  :deep(.ed-table) {
    background: transparent;

    .cell{
      padding: 2px;
    }
    
    :deep(.ed-table__cell){
        background: rgba(0,0,0,0);
        padding: .2rem;
        text-align: center;
        border-color: rgba(16, 47, 95, 1);
        font-size: 1.4rem;

    }
    :deep(.ed-table__row){
        .ed-table__cell{
            background:transparent !important;
            line-height: 1;

        }
    }
  }
  
  .progress-cell {
    padding: 0 1rem;
    
    :deep(.el-progress) {
      .el-progress-bar__outer {
        background-color: transparent;
      }
      
      .el-progress-bar__innerText {
        color: #fff;
        font-size: 12px;
      }
    }
  }
  
  .warning-cell {
    display: flex;
    justify-content: center;
    align-items: center;
  }
}
</style>

