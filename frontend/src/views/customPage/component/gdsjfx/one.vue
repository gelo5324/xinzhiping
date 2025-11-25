<template>
  <div class="one" >
       <div class="item" v-for="(item,index) in list" :key="index" v-loading="loadingArr[index]">
        <div :class="'icon'+(index+1)"></div>
        <div class="title">{{item.title}}</div>
        <div class="value">{{item.value}}</div>
       </div>
  </div>
</template>

<script setup>
import {ref,reactive,watch} from 'vue'
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import one01  from "../../json/gdsjfx/0/one1.json";
import one02 from "../../json/gdsjfx/0/one2.json";
import one03 from "../../json/gdsjfx/0/one3.json";
import one11  from "../../json/gdsjfx/1/one1.json";
import one12 from "../../json/gdsjfx/1/one2.json";
import one13 from "../../json/gdsjfx/1/one3.json";

const props=defineProps({
  dateRatio:String
})
const loadingArr=reactive([false,false,false])
const list=ref([
  {title:"物管工单总数",value:0},
  {title:"多经工单总数",value:0},
  {title:"满意度平均数",value:0},
])
      watch(()=>props.dateRatio,(dateRatio)=>{
        console.log(dateRatio)
        loadingArr.forEach((e,index)=>{
          loadingArr[index]=true
        })
        let one=[one01,one11];
        let two=[one02,one12];
        let three=[one03,one13];

          getDataFilter(one[dateRatio]).then(res=>{
            let obj=filterData(undefined,res)
            list.value[0].value=Object.values(obj[0])[0]
            loadingArr[0]=false
          })
          getDataFilter(two[dateRatio]).then(res=>{
            let obj=filterData(undefined,res)
            list.value[1].value=Object.values(obj[0])[0]
            loadingArr[1]=false
          })
          getDataFilter(three[dateRatio]).then(res=>{
            let obj=filterData(undefined,res)
            list.value[2].value=Math.round(Object.values(obj[0])[0]*100)+"%"
            loadingArr[2]=false
          })

      },{immediate:true})
  

</script>

<style lang="less" scoped>
.one {
  display: flex;
  justify-content: space-between;
  width: 100%;
  gap: 1vw;
  margin-top: 2rem;
  .item{
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 3rem;
    width: 32vw;
    height: 13rem;
    background: url('../../assets/gdsjfx/onebg.svg') no-repeat;
    background-size: 100% 100%;
    .title{
      font-size: 3.6rem;
      color: #ffffff;
      font-family: YouSheBiaoTiHei;
    }
    .value{
      font-size: 3rem;
      font-weight: bold;
      color: #19FEFE;
    }
    .icon1{
      width: 11rem;
      height: 8.8rem;
      background: url('../../assets/gdsjfx/one1.svg') no-repeat;
      background-size: 100% 100%;
    }
    .icon2{
      width: 11rem;
      height: 8.8rem;
      background: url('../../assets/gdsjfx/one2.svg') no-repeat;
      background-size: 100% 100%;
    }
    .icon3{
      width: 11rem;
      height: 8.8rem;
      background: url('../../assets/gdsjfx/one3.svg') no-repeat;
      background-size: 100% 100%;
    }

  }
}


</style>