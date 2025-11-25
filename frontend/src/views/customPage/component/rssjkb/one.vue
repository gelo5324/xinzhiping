<template>
  <div class="one" v-loading="loadingArr[0]">
    <oneItem v-for="(item, index) in list" :key="index" :item="item" />
  </div>
</template>

<script setup>
import {ref,reactive,watch} from 'vue'
import oneItem from './oneItem.vue'
import { req } from '../wyfsjkb/req'
import {formatDate} from "../../utils"
const props=defineProps({
  date:Object
})
const loadingArr=reactive([true])
// const list=ref([
//   {title:"在岗",value:6478,title2:"正式员工",value2:1573,title3:"项目派遣",value3:4905},
//   {title:"入职",value:70,title2:"正式员工",value2:16,title3:"项目派遣",value3:54},
//   {title:"调动",value:25,title2:"正式员工",value2:1,title3:"项目派遣",value3:1},
//   {title:"离职",value:41,title2:"正式员工",value2:13,title3:"项目派遣",value3:28},
// ])
const list=ref([
  {title:"在岗人数",value:0,title2:"正式员工",value2:0,title3:"基层员工",value3:0},
  {title:"入职",value:0,title2:"正式员工",value2:0,title3:"基层员工",value3:0},
  {title:"调动",value:0,title2:"正式员工",value2:0,title3:"基层员工",value3:0},
  {title:"离职",value:0,title2:"正式员工",value2:0,title3:"基层员工",value3:0},
])
      let params = {
        deadline: formatDate(props.date)
      }
      watch(()=>props.date,(date)=>{
        console.log(date)
       loadingArr[0]=true
        req({ key: 'hr_person_flow_trend_year', params }).then(result => {
          console.log(result)
          const data=result.data;
          data.forEach(e=>{
            e.value=e['总数'];
            e.value3=e['项目派遣'];
            e.title=e['类型']
            e.title2='正式员工'
            e.title3='基层员工'
            e.value2=e['总数']-e['项目派遣'];
          })
          list.value=data
          loadingArr[0]=false
      })
      },{immediate:true})
  

</script>

<style lang="less" scoped>
.one {
  display: flex;
  justify-content: space-between;
  width: 100%;
}


</style>