<template>
     <div class="list">
        <el-table :data="obj.list" style="width: 100%;height: 100%"
        :fit="true"
        :stripe="true"
         :cell-class-name="setClassName"
        :row-style="{fontSize:'1.2rem',background: 'rgba(0,0,0,0)',color: '#FFFFFF'}" :header-row-style="{fontSize:'1.2rem','background': '#0C2B4C',color: '#38B3F9'}">
            <el-table-column type="index"  label="序号"  width="60"/>
            <el-table-column  v-for="(item , index) in obj.header " :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true" width="auto"/>
    
         </el-table>
     </div>
</template>
<script setup>
import { isMobile} from '@/utils/utils'

const props=defineProps({
    obj:Object,
})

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
     height: 20vh;
     width: 100%;
}

.ed-table{
    background:transparent;
    :deep(.ed-table__cell){
        background: rgba(0,0,0,0);
        padding: .2rem;
        text-align: center;
        .cell{
            line-height: 2.5rem;
            padding: 0;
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
        background:rgba(12, 43, 76, 0.5) !important;
        }
    }
}
</style>

