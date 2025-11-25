<template>
  <div class="leftCon">
    <div class="topTitle"></div>
    <Title text="年度预算完成" :tips="shuoming[0]" style="margin: 2.5rem 0;"></Title>
     <Item :obj="itmObj" v-loading="loadingArr[0]"></Item>
     <Item :obj="itmObj2" style="margin-top: 2rem;"  v-loading="loadingArr[0]"></Item>
     <div class="line"></div>
     <Title :text="'指标实现('+month+'月)'" :tips="shuoming[1]" style="margin: 2.5rem 0;"></Title>
      <zbItem :obj="zbItemObj"  v-loading="loadingArr[1]"></zbItem>
      <zbItem :obj="zbItemObj2"  v-loading="loadingArr[1]"></zbItem>
      <Item2 :obj="itmObj3 "  v-loading="loadingArr[1]"></Item2>
      <Item2 :obj="itmObj4" style="margin-top: 2rem;"  v-loading="loadingArr[1]"></Item2>
  </div>
</template>
<script setup>

import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import { ageDistribution ,householdPersonnelInfo,ageDistributionChildrenInfo} from '@/api/custom/khhx'
import left1  from "../../json/cwkb/left1.json";
import left2  from "../../json/cwkb/left2.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import Title from './title.vue'
import Item from './item.vue'
import Item2 from './item2.vue'
import zbItem from './zbItem.vue'
import { isMobile } from '@/utils/utils'
import router from '@/router'

const loadingArr=reactive([true,false,false])
const props=defineProps({
    date:Object,
})
const shuoming=ref([])
const chartRef1=ref(null);
const itmObj=ref({
  text:"收入",
  list:[
    {name:"年度指标（万元）",value:0},
    {name:"已实现（万元）",value:0},
    {name:"完成率",value:0},
  ]
})
const itmObj2=ref({
  text:"净利润",
  list:[
    {name:"年度指标（万元）",value:0},
    {name:"已实现（万元）",value:0},
    {name:"完成率",value:0},
  ]
})
const zbItemObj=ref({
  text:'收入',
  yc:0,
  sx:0,
  ys:0,
  wcl:"0%",
  yyb:"0%",
})
const zbItemObj2=ref({
  text:'净利润',
  yc:0,
  sx:0,
  ys:0,
  wcl:"0%",
  yyb:"0%",
})

const itmObj3=ref({
  text:"收入",
  list:[
    {name:"完成率",desc:"(实现/预算)",value:0+"%"},
    {name:"预预比",desc:"(预测/预算)",value:0+"%"},
  ]
})
const itmObj4=ref({
  text:"净利润",
  list:[
    {name:"完成率",desc:"(实现/预算)",value:0+"%"},
    {name:"预预比",desc:"(预测/预算)",value:0+"%"},
  ]
})
let month=ref(null);
watch(()=>props.date,async (find)=>{
    console.log("left",find)
    let s=find.split('-');
    month.value=parseInt(s[1])
    if(month.value!=1)month.value='1-'+month.value;
    let is_sync=router.currentRoute.value.query.is_sync=='0'?'0':'1';

    left1.chartExtRequest.filter[0].value=[find]
    left1.chartExtRequest.filter[1].value=[is_sync]
    left2.chartExtRequest.filter[0].value=[is_sync]
    loadingArr[0]=true;
    loadingArr[1]=true;
    getDataFilter(left1).then(res=>{
      let dataObj= filterData({
            v1:"报告期",
            v2:"收入-实际",
            v3:"收入-预算",
            v4:"收入-预测",
            v5:"利润-实际",
            v6:"利润-预算",
            v7:"利润-预测",
            v8:"收入完成率",
            v9:"收入差距",
            v10:"收入预测差距比",
            v11:"利润完成率",
            v12:"利润差距",
            v13:"利润预预比",
            v14:"收入预预比",
            v15:"利润预测差距比",
            v16:"说明",
            v17:"说明-月",
            v18:"利润完成率(负数)",
            v19:"利润预预比(负数)",
          },res)[0]
          
          let wcl=dataObj.v6<0?dataObj.v18:dataObj.v11
          let yyb=dataObj.v6<0?dataObj.v19:dataObj.v13

          zbItemObj.value.yc=Math.round(dataObj.v4)||0;
          zbItemObj.value.sx=Math.round(dataObj.v2)||0;
          zbItemObj.value.ys=Math.round(dataObj.v3)||0;

          zbItemObj2.value.yc=Math.round(dataObj.v7)||0;
          zbItemObj2.value.sx=Math.round(dataObj.v5)||0;
          zbItemObj2.value.ys=Math.round(dataObj.v6)||0;
console.log(zbItemObj.value)
console.log(zbItemObj2.value)

          itmObj3.value.list[0].value=Math.round(dataObj.v8*100)+"%";
          itmObj3.value.list[1].value=Math.round(dataObj.v14*100)+"%";

          // zbItemObj.value.str=`预算 ${zbItemObj.value.ys} 万元<br>实现 ${zbItemObj.value.sx} 万元<br>完成率 ${itmObj3.value.list[0].value}<br>预测 ${zbItemObj.value.yc} 万元<br>预预比 ${itmObj3.value.list[1].value}`
          zbItemObj.value.wcl=itmObj3.value.list[0].value,
          zbItemObj.value.yyb=itmObj3.value.list[1].value,

          itmObj4.value.list[0].value=Math.round(wcl*100)+"%";
          itmObj4.value.list[1].value=Math.round(yyb*100)+"%";

          // zbItemObj2.value.str=`预算 ${zbItemObj2.value.ys} 万元<br>实现 ${zbItemObj2.value.sx} 万元<br>完成率 ${itmObj4.value.list[0].value}<br>预测 ${zbItemObj2.value.yc} 万元<br>预预比 ${itmObj4.value.list[1].value}`

          zbItemObj2.value.wcl=itmObj4.value.list[0].value,
          zbItemObj2.value.yyb=itmObj4.value.list[1].value,

          loadingArr[1]=false;
          shuoming.value[0]=dataObj.v16
          shuoming.value[1]=dataObj.v17

          itmObj.value.list[1].value=Math.round(dataObj.v2)||0;
          itmObj2.value.list[1].value=Math.round(dataObj.v5)||0;


              getDataFilter(left2).then(res=>{
      let dataObj= filterData({
            v1:"报告期",
            v2:"收入-实际",
            v3:"收入-预算",
            v4:"收入-预测",
            v5:"利润-实际",
            v6:"利润-预算",
            v7:"利润-预测",
            v8:"收入完成率",
            v9:"收入差距",
            v10:"收入预测差距比",
            v11:"利润完成率",
            v12:"利润差距",
            v13:"利润预预比",
            v14:"收入预预比",
            v15:"利润预测差距比",
            v16:"说明",
            v17:"说明-月",
          },res)[0]
          console.log(dataObj)
          itmObj.value.list[0].value=Math.round(dataObj.v3)||0;
          itmObj.value.list[2].value=Math.round(itmObj.value.list[1].value/itmObj.value.list[0].value*100)+"%";

          itmObj2.value.list[0].value=Math.round(dataObj.v6)||0;
          itmObj2.value.list[2].value=Math.round(dataObj.v11*100)+"%";
          loadingArr[0]=false;


    })
    })




},{immediate:true})

const updataChart1=(data)=>{


}
let myChart1, myChart2, myChart3
onMounted(async () => {

})
</script>

<style lang="less" scoped>
.leftCon {
  width: 27vw;
  display: flex;
  flex-shrink: 0;
  flex-direction: column;
  align-items: center;
  color: white;
   height: 85vh;
  background: url('../../assets/cwkb/leftbg.svg') no-repeat;
  background-size:100% 100%;
  padding: 0 2.5rem;

  .topTitle{
    width: 43.2rem;
    height: 4.1rem;
  background: url('../../assets/cwkb/leftTitle.svg') no-repeat;
  background-size:100% 100%;
  margin-top: 1.7rem;
  }
  .line{
    width: 100%;
    height: .2rem;
  background: url('../../assets/cwkb/line.svg') no-repeat;
  background-size:100% 100%;
    margin-top: 4rem;
  }
}
</style>
