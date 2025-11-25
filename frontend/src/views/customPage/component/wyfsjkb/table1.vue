<template>
     <div class="list">
        <el-table :data="obj.list" style="width: 100%;height: 100%"
        :fit="true"
        :stripe="true"
         :cell-class-name="setClassName"
        :row-style="{fontSize:'1rem',background: 'rgba(0,0,0,0)',color: '#FFFFFF'}" :header-row-style="{fontSize:'1rem','background': '#0C2B4C',color: '#38B3F9'}">
            <el-table-column type="index"  label="序号" />
            <el-table-column  v-for="(item , index) in obj.header " :width="item.itemWidth||'auto'" :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true" width="auto">
                <template v-if="item.slot" v-slot="scope">
                    <div class="cs-body">
                    <div class="bg">
                        <div class="bg2" :style="{width: scope.row.bhwcl, height: '100%'}"></div>
                    </div>
                     <div class="cs">{{ scope.row.bhwcl }}</div>

                    </div>
                </template>
                </el-table-column>

         </el-table>
     </div>
</template>
<script setup>
import { isMobile} from '@/utils/utils'

const props=defineProps({
    obj:Object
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
         border-bottom: dashed rgba(29, 104, 145, 0.5);
    padding-bottom:2rem ;
    margin-bottom:2rem ;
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
.cs-body{
    display: flex;
    align-items: center;
    justify-content: center;

}
.bg{
        width: 10rem;
        height: 1rem;
        background: rgba(40, 229 ,255, 0.19);
                border-radius: 2px;

    .bg2{
        width: 100%;
        height: 100%;
        border-radius: 2px;

background: linear-gradient(117.03deg, rgb(0, 255, 246) 50.083%,rgb(40, 190, 255) 101.296%);
    }


}
    .cs{
        margin-left: .5rem;
    }
</style>

