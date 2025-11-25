<template>
   <div class="center">
    <div class="selectcon-body">
            <div class="selectcon" @click.stop>
              <div class="name">关联项目</div>
              <el-cascader :options="optionsXm" :props="props2"  collapse-tags
              :max-collapse-tags="2"
              placeholder="选择项目"
              clearable
              v-model="model1"
              @change="emmitChange"
              class="cascader"></el-cascader>
            </div>
            <div class="selectcon"  @click.stop>
              <div class="name">标签</div>
                <el-cascader :options="optionsBq" :props="props2"  collapse-tags
                collapse-tags-tooltip
                :max-collapse-tags="2"
                placeholder="选择标签"
                clearable
                v-model="model3"
                @change="emmitChange"
                class="cascader"></el-cascader>
            </div>
            <div class="selectcon">
            <div class="name">客户姓名</div>
            <el-input v-model="model4" @input="emmitChange" clearable placeholder="请输入"></el-input>
          </div>
          <div class="selectcon">
            <div class="name">关联房屋</div>
            <el-input v-model="model5" @input="emmitChange"  clearable placeholder="请输入"></el-input>
          </div>
          </div>
    <el-button @click="reset">重置</el-button>
  </div>

  <div class="table" v-loading="loadingData">
    <el-table :data="leftList.list" style="width: 100%;height: 55vh;"
    header-row-class-name="table-header"
    header-cell-class-name="table-header"
    row-class-name="table-row"
    cell-class-name="table-cell"		
    border
    >
    <el-table-column type="index"  label="序号" width="100px"/>
    <el-table-column  v-for="(item , index) in leftList.header " :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true"/>

    <el-table-column  label="操作" >
      <template #default="scope">
        <el-button link type="primary" size="small" @click="handleClick(scope)">查看画像</el-button>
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
      layout="total, sizes, prev, pager, next, jumper"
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
import { regionTree ,getTagTree,getUserList} from '@/api/custom/khhx'
const emit =defineEmits(["change"])

const value = ref('')
const options = ref([])
const props2 = { multiple: true }
const model1 =ref(router.currentRoute.value.query.projectModel?router.currentRoute.value.query.projectModel.split(','):[]);
const model2 =ref('');
const model3 =ref(router.currentRoute.value.query.tagModel?router.currentRoute.value.query.tagModel.split(','):[]);
const model4 =ref("");
const model5 =ref("");

const reset=()=>{
  model1.value=[]
  model2.value=""
  model3.value=[]
  model4.value=""
  model5.value=""
  emmitChange()
}
const optionsBq= ref([  {
    value: 1,
    label: '东南',
    children: [
      {
        value: 2,
        label: '上海',
        children: [
          { value: 3, label: '普陀' },
          { value: 4, label: '黄埔' },
          { value: 5, label: '徐汇' }
        ]
      },
      {
        value: 7,
        label: '江苏',
        children: [
          { value: 8, label: '南京' },
          { value: 9, label: '苏州' },
          { value: 10, label: '无锡' }
        ]
      },
      {
        value: 12,
        label: '浙江',
        children: [
          { value: 13, label: '杭州' },
          { value: 14, label: '宁波' },
          { value: 15, label: '嘉兴' }
        ]
      }
    ]
  },]);

const optionsXm= ref([
  {
    value: 1,
    label: '东南',
    children: [
      {
        value: 2,
        label: '上海',
        children: [
          { value: 3, label: '普陀' },
          { value: 4, label: '黄埔' },
          { value: 5, label: '徐汇' }
        ]
      },
      {
        value: 7,
        label: '江苏',
        children: [
          { value: 8, label: '南京' },
          { value: 9, label: '苏州' },
          { value: 10, label: '无锡' }
        ]
      },
      {
        value: 12,
        label: '浙江',
        children: [
          { value: 13, label: '杭州' },
          { value: 14, label: '宁波' },
          { value: 15, label: '嘉兴' }
        ]
      }
    ]
  },
])
let projectList={}
let isRegion=false;
regionTree({}).then(res=>{
  console.log(res)
  res.data.forEach(e=>{
    e.label=e.labelName
    e.value=e.labelName
    e.subList.forEach(e=>{
      e.label=e.labelName
      e.value=e.labelName
      e.subList.forEach(e=>{
      e.label=e.labelName
      e.value=e.labelId
      projectList[e.value]=e.labelName
      })
     e.children=e.subList

    })
    e.children=e.subList
  })
  optionsXm.value=res.data
  isRegion=true
})
let isTag=false;
getTagTree({}).then(res=>{
  console.log(res)
  res.data.forEach(e=>{
    e.label=e.labelName
    e.value=e.labelId
    e.subList.forEach(e=>{
      e.label=e.labelName
      e.value=e.labelId
      e.subList.forEach(e=>{
      e.label=e.labelName
      e.value=e.labelId
      })
    e.children=e.subList

    })
    e.children=e.subList
  })
  optionsBq.value=res.data
  isTag=true
})
onMounted(()=>{
  let setIn= setInterval(()=>{
     if(isTag&&isRegion){
      clearInterval(setIn)
      emmitChange()     }
   },200)
})
const emmitChange=()=>{
  console.log(model1.value)
  let projectIdList=model1.value.map(e=>{
      if(Array.isArray(e)){
        return e[2]
      }else{
        return e
      }
    })
    let labelId=model3.value.map(e=>{
      if(Array.isArray(e)){
        return e[2]
      }else{
        return e
      }
    })
  emit("change",
    {
      pageSize:pageSize.value,
      currentPage:currentPage.value,
      projectIdList:projectIdList,
      labelId:labelId,
      userName:model4.value,
      houseName:model5.value,
      projectList:projectIdList.map(e=>projectList[e])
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
const setClassName=(e)=>{
if(props.obj.hbIndex!==undefined&&e.columnIndex==(props.obj.hbIndex+1)){
    return e.row.hb>0?'hb':"hbj"

}else{
    return ''
}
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
    flex-wrap: wrap;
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