<template>
     <div class="list">
        <el-table :data="obj.list" style="width: 100%;height: 100%"
        :fit="true"
        :stripe="true"
         :cell-class-name="setClassName"
        :row-style="{fontSize:'1.2rem',background: 'rgba(0,0,0,0)',color: 'rgba(213, 217, 223, 1)'}" :header-row-style="{fontSize:'1.2rem','background': 'linear-gradient(180deg, rgba(27, 76, 146, 0.5) 0%, rgba(27, 76, 146, 0.2) 100%)',color: 'rgba(56, 179, 249, 1)'}">
            <el-table-column type="index"  label="序号" :width="isMobile()?80:60"/>
            <el-table-column  v-for="(item , index) in obj.header " :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true" :formatter="formatter"/>
    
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
const formatter=(e,e1,e2)=>{

    let val=e2;
    if(props.obj.suffix&&props.obj.suffixKey.includes(e1.property)){
        val+="%"
    }

    return val
}
const setClassName=(e)=>{
if(props.obj.hbIndex!==undefined&&e.columnIndex==(props.obj.hbIndex+1)){
    return e.row.hb>0?'hb':"hbj"

}else{
    return ''
}
}
</script>
<style lang="less" scoped>
.list{
    margin-top: 1.1rem;
     height: 26vh;
}

.ed-table{
    background:transparent;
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
            background:transparent !important;
            line-height: 1;

        }
        .hb{
            color: rgba(251, 87, 41, 1);
        }
        .hbj{
            color: rgba(0, 224, 135, 1);
        }
    }
    :deep(.ed-table__row--striped){
        .ed-table__cell{
        background:rgba(145, 184, 225, 0.1) !important;
        }
    }
}
</style>

