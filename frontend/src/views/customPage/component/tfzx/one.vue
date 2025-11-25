<template>
        <div class="con">
            <div class="left" v-loading="loadingArr[0]">
                <Title text="合面"></Title>
                <OneItem :obj="leftData"></OneItem>
            </div>
            <div class="center" v-loading="loadingArr[1]">
                <Title text="管面" top="当年转化：615万㎡ (关联方3万㎡ 0%  第三方612万㎡ 100%)"></Title>
                <OneItem :obj="centerData"></OneItem>

            </div>
            <div class="center center2" v-loading="loadingArr[1]">
                <Title text="实收/管收"></Title>
                <div class="center-body">
                  <OneItem :obj="center2Data"></OneItem>
                  <OneItem :obj="center3Data"></OneItem>
                </div>

            </div>
            <div class="right" v-loading="loadingArr[2]">
                <Title text="毛利润"></Title>
                <OneItem :obj="rightData"></OneItem>
            </div>
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import OneItem from "./oneItem.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import one1  from "../../json/fdc/one1.json";
import { isMobile} from '@/utils/utils'

const props=defineProps({
    date:Object,
    dateM:Object
})
const loadingArr=reactive([true,true,true])

const leftData=reactive({
  sy:"（上月0万㎡）",
  data:[
    {name:"预算/万㎡",value:"1152"},
    {name:"实际/万㎡",value:"51"},
    {name:"预实",value:"4%"},
    {name:"累计/万㎡",value:"6357",gl:"关联方2183万㎡ 34%",ds:"第三方4175万㎡ 66%"},
  ]
})
const centerData=reactive({
  sy:"（上月0万㎡）",
  data:[
    {name:"预算/万㎡",value:"1152"},
    {name:"实际/万㎡",value:"51"},
    {name:"预实",value:"4%"},
    {name:"累计/万㎡",value:"6357",gl:"关联方2183万㎡ 34%",ds:"第三方4175万㎡ 66%"},
  ]
})
const center2Data=reactive({
  sy:"（上月0万㎡）",
  data:[
    {name:"预算(万元)",value:"1152"},
    {name:"实际(万元)",value:"51"},
    {name:"预实",value:"4%"},
  ],
  title:"管收"
})
const center3Data=reactive({
  sy:"（上月0万㎡）",
  data:[
    {name:"预算(万元)",value:"1152"},
    {name:"实际(万元)",value:"51"},
    {name:"预实",value:"4%"},
  ],
  title:"实收"
})
const rightData=reactive({
  sy:"（上月0万㎡）",
  data:[
    {name:"预算/万㎡",value:"1152"},
    {name:"实际/万㎡",value:"51"},
    {name:"预实",value:"4%"},
  ]
})
const getData=()=>{
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})
   getDataFilter(one1).then(e=>{
    loadingArr[0]=false;
    loadingArr[1]=false;
    loadingArr[2]=false;
   })
}
watch(()=>props.date,async (find)=>{
    console.log("onedate",find)
  getData()
},{immediate:true})
watch(()=>props.dateM,async (find)=>{
    console.log("onedateM",find)
    // getData()

},{immediate:true})
</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 1vw;
    .left,.center,.right{
      width: 23.6vw;
      height: 19vh;
      background: linear-gradient(180deg, rgba(0, 40, 83, 0.1) 0%, rgba(0, 40, 83, 0.5) 100%);

      // background: linear-gradient(0deg, rgba(0, 50, 123, 0.238) 10.46%, rgba(47, 61, 82, 0.0619346) 100%);
      // box-shadow: 0px 5px 20px 0.5px rgba(43, 46, 52, 0.56) inset;
      border: 1px solid rgba(0, 106, 211, .3);
      
    }
    .center2{
      width:31.4vw;
      :deep(.oneItem){
        width:calc(100% - 1rem);
        &:nth-child(1){
          margin-right: .5rem;
        }
        &:nth-child(2){
          margin-left: .5rem;
        }
      }

    }
    .right{
      width: 16vw;
    }
    .center-body{
      display: flex;
      // padding: 1.3rem;
    }

}
</style>
