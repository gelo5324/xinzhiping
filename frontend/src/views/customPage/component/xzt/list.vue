<template>
     <div class="list">
        <el-table :data="obj.list" style="width: 100%;height: 100%"
        :fit="true"
        stripe="true"
        row-style="font-size:1.2rem;background: rgba(0,0,0,0);color: rgba(213, 217, 223, 1)" header-row-style="font-size:1.2rem;background: rgba(0,0,0,0);color: rgba(25, 254, 254, 1)">
            <el-table-column type="index"  label="排名" :width="isMobile()?60:60"/>
            <el-table-column  v-for="(item , index) in obj.header " :key="index" :prop="item.key" :label="item.name" show-overflow-tooltip="true"/>
    
         </el-table>
     </div>
</template>
<script setup>
import { isMobile} from '@/utils/utils'

const props=defineProps({
    obj:Object
})
const tableData = [
  { id: '12987122', name: 'Tom',address: '234',},
  { id: '12987122', name: 'Tom',address: '234',},
  { id: '12987122', name: 'Tom',address: '234',},
  { id: '12987122', name: 'Tom',address: '234',},
  { id: '12987122', name: 'Tom',address: '234',},
  { id: '12987122', name: 'Tom',address: '234',},
  { id: '12987122', name: 'Tom',address: '234',},
  { id: '12987122', name: 'Tom',address: '234',},
  { id: '12987122', name: 'Tom',address: '234',},

]
</script>
<style lang="less" scoped>
.list{
    margin-top: 1.1rem;
    padding:2rem; 
     background: linear-gradient(180deg, rgba(2, 47, 68, 0.9) 0%, rgba(2, 30, 57, 0.9) 100%);
     height: 26vh;
}
.ed-table{
    background: linear-gradient(180deg, rgba(2, 47, 68, 0.9) 0%, rgba(2, 30, 57, 0.9) 100%);
    :deep(.ed-table__cell){
        background: rgba(0,0,0,0);
        padding: .2rem;
        text-align: center;
        .cell{
            line-height: 2.5rem;
        }
    }
    :deep(.ed-table__row){
        .ed-table__cell{
            background: rgba(20, 198, 254, 0.1)  !important;
            line-height: 1;

        }
    }
    :deep(.ed-table__row--striped){
        .ed-table__cell{
        background: rgba(20, 198, 254, 0)  !important;
        }
    }
}
</style>

