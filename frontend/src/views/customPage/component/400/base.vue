<template>
   <div class="center">
    <div class="selectcon-body">
      <div class="selectcon" @click.stop>
              <div class="name">时间</div>
              <el-date-picker
                v-model="selectDate"
                type="daterange"
                range-separator="-"
                start-placeholder="开始时间"
                end-placeholder="结束时间"
              />
            </div>
            <div class="selectcon" @click.stop>
              <div class="name">项目</div>
              <el-select
                v-model="selectQy"
                placeholder="全部"
                class="select"
                clearable
                @change="emmitChange"
              >
              <el-option
                v-for="item in optionsQy"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              />
            </el-select>
            </div>
          </div>
    <!-- <el-button @click="reset">重置</el-button> -->
  </div>

  <div class="table" v-loading="loadingData">
    <el-table :data="leftList.list" style="width: 100%;height: 75vh;;"
    header-row-class-name="table-header"
    header-cell-class-name="table-header"
    row-class-name="table-row"
    cell-class-name="table-cell"	
    :span-method="objectSpanMethod"	
    border
    >
    <el-table-column type="index"  label="序号" width="100px"/>

    <el-table-column  v-for="(item , index) in leftList.header " :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true">
      <template  v-if="item.children">
        <el-table-column  v-for="(child , i) in item.children " :key="i" :prop="child.key" :label="child.name" :show-overflow-tooltip="true">
        </el-table-column>
      </template>

    </el-table-column>
  </el-table>
  <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      class="pagination"
      :page-sizes="[20, 50, 100]"
      :disabled="disabled"
      :background="background"
      layout="total"
      :total="leftList.total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
</template>

<script setup>
import { isMobile} from '@/utils/utils'

import { ref,reactive,onMounted } from 'vue'
import router from '@/router'

import quyu  from "../../json/cwtjbb/quyu.json";
import xiangmu  from "../../json/cwtjbb/xiangmu.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'

const emit =defineEmits(["change"])

const selectDate = ref('')
const options = ref([])
const props2 = { multiple: true }
const selectQy =ref('');
const selectXm =ref('');


const optionsQy=ref([{

}])
const optionsXm=ref([{

}])
const reset=()=>{
  selectQy.value=''
  selectXm.value=''
  emmitChange()
}

let projectList={}
let isRegion=false;
getDataFilter(quyu).then(res=>{
    let dataObj= filterData({
        label:"区域",
        value:"区域",
    },res)
    optionsQy.value=dataObj

    getDataFilter(xiangmu).then(res=>{
    let dataObj= filterData({
        label:"项目",
        value:"项目",
    },res)
    optionsXm.value=dataObj
  })
  })
onMounted(()=>{
  emmitChange()
})
const objectSpanMethod = ({
  row,
  column,
  rowIndex,
  columnIndex,
}) => {
  if (columnIndex === 1) {
    if (rowIndex % 5 === 0) {
      return {
        rowspan: 5,
        colspan: 1,
      }
    } 
    else {
      return {
        rowspan: 0,
        colspan: 0,
      }
    }
  }
}
const emmitChange=()=>{
  emit("change",
    {
      pageSize:pageSize.value,
      currentPage:currentPage.value,
      selectXm:selectXm.value,
      selectQy:selectQy.value,
    }
  )
}

const props=defineProps({
  leftList:Object,
  loadingData:Boolean
})

const currentPage = ref(1)

const pageSize = ref(20)

const size = ref('default')
const background = ref(false)
const disabled = ref(false)

const handleSizeChange = (number) => {
  console.log(`${pageSize.value} items per page`)
  emmitChange()
}
const handleCurrentChange = (number) => {
  console.log(`current page: ${currentPage.value}`)
  emmitChange()
}
const handleClick=(e)=>{
  console.log(e)
  window.open("/#/custom/khhxrw/Z6fqkRVN?userId="+e.row.userId)

}


</script>

<style lang="less" scoped>
.center {
  display: flex;
  gap: 2rem;
  justify-content: space-between;
  margin-top: 2rem;
  background: rgba(255,255,255,.8);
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
    :deep(.ed-collapse-item__wrap){
        background: none;
        border: none;

        .ed-collapse-item__content{
            padding-left: 0;
            border: none;

        }
    }
  }
  :deep(.cascader){
    width: 300px;
    height: 32px;
  .ed-tag{
    max-width: 200px;
  }
  }
}

.table{
  padding: 2rem;
  background: rgba(255,255,255,.8);
  :deep(.table-header){
    background: rgba(238, 241, 252, 1);
    color:rgba(0, 0, 0, 0.4);
    font-weight: 400;
    text-align: center;
    // border-color: rgba(238, 241, 252, 1);
  }
  :deep(.table-cell){
    // border-color: rgba(238, 241, 252, 1);
    text-align: center;
  }
  :deep(.table-row){
    // border-color: rgba(238, 241, 252, 1);

  }
  .pagination{
    margin-top: 2rem;
  }

}


</style>