<template>
        <div class="con" v-loading="loadingArr[0]">
   
          <List :obj="list" style="height: 15vh;" class="botList"></List>
      
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import List from "./list.vue"
import three1  from "../../json/cdz/three1.json";
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getLastMonth} from '../../utils'

const props=defineProps({
    date:Object
})

const loadingArr=reactive([true,false,false])



let list=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'sbmc',name:"设备名称"},
        {key:'sbpp',name:"设备品牌"},
        {key:'sbbh',name:"设备编号"},
        // {key:'czh',name:"插座号"},
        {key:'xdcs',name:"下单次数"},
        {key:'yxdds',name:"有效订单数"},
        {key:'sbzt',name:"设备状态"},
    ],
    list:[
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbpp:"设备品牌",sbbh:"sdfsd123",czh:"1012-01-01",xdcs:"11",yxdds:"111",czzz:"12"},
    ]
})
let day
watch(()=>props.date,async (find)=>{
    console.log("two",find)
    day=find;
 
    let d=new Date();

const yearMonth=(date)=>{
  let year=date.getFullYear();
  let month=(date.getMonth()+1).toString().padStart(2, "0")
  return year+month
}
const allReqMap={
  day:day,
  currentMonth:yearMonth(d),
  lastMonth:yearMonth(getLastMonth(d.getFullYear(),d.getMonth())),
};
console.log(allReqMap)
const allReq=[three1]

 allReq.forEach(e=>{
    e.chartExtRequest.filter.forEach((filter,index)=>{
      const fieldIds=filter.fieldId.split("|");
      filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
    })
 })
 loadingArr[1]=true
 getDataFilter(three1).then(res=>{
      let dataObj= filterData({
        
   xmmc: "项目名",
   sbbh: "设备编号",
   sbmc:"设备名",
   sbpp: "设备品牌",
    xdcs:"下单次数",
    yxdds:"有效订单数",
    sbzt:"设备状态",
    // "有效订单率"


          },res)
          list.list=dataObj
      loadingArr[0]=false;
   })

},{immediate:true})
</script>
<style lang="less" scoped>
.con{

}

</style>
