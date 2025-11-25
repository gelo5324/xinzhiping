<template>
  <div class="table" >
    <slot></slot>
    <div v-loading="loadingData">

    <el-table
      :data="leftList.list"
      :style="{width: '100%', height: height || '75vh'}"
      header-row-class-name="table-header"
      header-cell-class-name="table-header"
      cell-class-name="table-cell"
      :span-method="objectSpanMethod"
      @cell-click="handleCellClick"
      :row-class-name="tableRowClassName"
      :cell-style="getCellStyle"

      border
    >
      <el-table-column type="index" label="序号" width="100px" v-if="!leftList.indexDisalbe" :index="indexMethod" />

      <el-table-column
        v-for="(item, index) in leftList.header"
        :key="index"
        :prop="item[leftList.headerKey]"
        :label="item.name"
        :show-overflow-tooltip="true"
        :width="item.width ||leftList.itemWidth|| 100"
        :formatter="formatSalary"
      >
        <template v-if="item.children">
          <el-table-column
            v-for="(child, i) in item.children"
            :key="i"
            :prop="child[leftList.headerKey]"
            :label="child.name"
            :show-overflow-tooltip="true"
            :formatter="formatSalary"
          >
          </el-table-column>
        </template>
      </el-table-column>
    </el-table>
  </div>
    <el-pagination
      v-if="!leftList.paginationDisalbe"
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      class="pagination"
      :page-sizes="[20, 50, 100]"
      :disabled="disabled"
      :background="background"
      layout="total, sizes, prev, pager, next, jumper"
      :total="leftList.total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
</template>

<script setup>
import { isMobile } from '@/utils/utils'

import { ref, reactive, onMounted } from 'vue'
import router from '@/router'

import quyu from '../../json/cwtjbb/quyu.json'
import xiangmu from '../../json/cwtjbb/xiangmu.json'
import { getDataFilter } from '@/api/chart'
import { filterData, formatNumber, formatNumber2 } from '../../utils'

const emit = defineEmits(['change'])

const props2 = { multiple: true }
const formatSalary = (row, column, cellValue, index) => {
  if (props.leftList.formatter && props.leftList.formatter[column.property]) {
    return props.leftList.formatter[column.property](cellValue)
  } else {
    return cellValue
  }
}
const indexMethod = (index) => {
  if (props.leftList.indexMethod) {
    return props.leftList.indexMethod(index)
  } else {
    return index + 1
  }
}
const objectSpanMethod = ({ row, column, rowIndex, columnIndex }) => {
  if (props.leftList.objectSpanMethod) {
    return props.leftList.objectSpanMethod({ row, column, rowIndex, columnIndex })
  }
}
const handleCellClick = (row, column, cell, event ) => {
  if (props.leftList.handleCellClick) {
    props.leftList.handleCellClick(row, column, cell, event )
  }
}
const getCellStyle = ({ row, column ,rowIndex,columnIndex}) => {
  if (props.leftList.getCellStyle) {
    return props.leftList.getCellStyle({ row, column  ,rowIndex,columnIndex})
  }
  return {}
}
onMounted(() => {
  emmitChange(true)
})
const tableRowClassName=({ row, rowIndex})=>{
  return row.className||''
}
const emmitChange = (isInitial) => {
  emit('change', {
    pageSize: pageSize.value,
    currentPage: currentPage.value,
    isInitial
  })
}


const props = defineProps({
  leftList: Object,
  loadingData: Boolean,
  height:String
})

const currentPage = ref(1)

const pageSize = ref(20)

const size = ref('default')
const background = ref(false)
const disabled = ref(false)

const handleSizeChange = number => {
  console.log(`${pageSize.value} items per page`)
  emmitChange()
}
const handleCurrentChange = number => {
  console.log(`current page: ${currentPage.value}`)
  emmitChange()
}
</script>

<style lang="less" scoped>
.center {
  display: flex;
  gap: 2rem;
  justify-content: space-between;
  margin-top: 2rem;
  background: rgba(255, 255, 255, 0.8);
  padding: 2rem;
  .selectcon-body {
    display: flex;
    gap: 2rem;
  }
  .selectcon {
    display: flex;
    align-items: center;
    font-size: 14px;
    gap: 1rem;
    color: #000;
    .name {
      white-space: nowrap;
      // width: 7rem;
      // pointer-events: none;
    }
  }
  .ed-collapse {
    border: none;

    :deep(.ed-collapse-item__header) {
      background: none;
      border: none;
      position: relative;
      .ed-collapse-item__arrow {
        position: absolute;
        right: -20px;
      }
    }
    :deep(.ed-collapse-item__wrap) {
      background: none;
      border: none;

      .ed-collapse-item__content {
        padding-left: 0;
        border: none;
      }
    }
  }
  :deep(.cascader) {
    width: 300px;
    height: 32px;
    .ed-tag {
      max-width: 200px;
    }
  }
}

.table {
  padding: 2rem;
  background: rgba(255, 255, 255, 0.8);
  :deep(.table-header) {
    background: rgba(238, 241, 252, 1);
    color: rgba(0, 0, 0, 0.4);
    font-weight: 400;
    text-align: center;
    // border-color: rgba(238, 241, 252, 1);
    .ed-table__cell {
      background: rgba(0, 0, 0, 0);
    }
  }
  :deep(.table-cell) {
    // border-color: rgba(238, 241, 252, 1);
    text-align: center;
  }
  :deep(.huizong) {
    background: rgb(252.5, 245.7, 235.5); /* Added background color for huizong class */
  }
  :deep(.heji) {
    background: rgb(239.8, 248.9, 235.3);
  }
  :deep(.quyu) {
    background: #7eaa55;
  }
  :deep(.chengshi) {
    background: #93d2f4;
  }
  :deep(.daqu) {
    background: #f3ce99;
  }
  .pagination {
    margin-top: 2rem;
  }
}
</style>