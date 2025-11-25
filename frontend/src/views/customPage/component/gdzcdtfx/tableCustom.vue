<template>
    <div class="table-body">
   
     <div class="table" v-loading="tableObj.loading">
        <div class="top">
        <div class="text">{{tableObj.title}}</div>
        <div class="close" @click="close"></div>
     </div>
    <el-table :data="tableObj.list" style="width: 100%;height: 580px;"
    header-row-class-name="table-header"
    header-cell-class-name="table-header"
    row-class-name="table-row"
    cell-class-name="table-cell"		
    border
    >
    <el-table-column type="index"  label="序号" width="100px"/>
    <el-table-column  v-for="(item , index) in tableObj.header " :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true"/>

  </el-table>
  <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      class="pagination"
      :page-sizes="[20, 50, 100]"
      :disabled="disabled"
      :background="background"
      layout="total"
      :total="tableObj.list.length"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
</div>

</template>
<script setup>
import {ref,reactive} from "vue"
const currentPage = ref(1)

const pageSize = ref(20)
const disabled = ref(false)
const background = ref(false)

const size = ref('default')
const emit=defineEmits(['closeHandler'])
const props=defineProps({
  tableObj:Object
})
// let tableObj=reactive({
//             header:[
//                 {key:'userName',name:"客户姓名"},
//                 {key:'projectName',name:"关联项目"},
//                 {key:'houseName',name:"关联房屋"},
//                 {key:'labelList',name:"标签"},
//             ],
//             list:[

//             ],
//             total:0
//         })
        
        const close=()=>{
            emit("closeHandler")
        }

        const handleSizeChange = (number) => {
  console.log(`${pageSize.value} items per page`)
//   emmitChange()
}
const handleCurrentChange = (number) => {
  console.log(`current page: ${currentPage.value}`)
//   emmitChange()
}
</script>
<style lang="less" scoped>
.table-body{
    position: fixed;
    width: 100vw;
    height: 100vh;
    top: 0;
    left:0;
    display: flex;
    align-items: center;
    justify-content: center;
    z-index: 99;
}
.table{
    background: white;
    width: 980px;
    height: 700px;
    padding: 0px 30px 10px 30px;

    box-shadow: 0px 0px 20px 0px rgba(0, 0, 0, 0.15);
    .top{
        color: rgba(0, 0, 0, 0.9);
        border-bottom: 1px solid rgba(238, 241, 252, 1);
        
        display: flex;
        font-weight: 600;
        justify-content: space-between;
        align-items: center;
        height: 56px;
        .text{
            font-size: 16px;
        }
        .close{
            width: 20px;
            height: 20px;
            background: url('../../assets/khhxbb/close.svg') no-repeat;
            cursor: pointer;
        }
    }
.ed-table{
  border-bottom: 1px solid rgba(0, 0, 0, 0.15);
}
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
