<template>
        <div class="con">
             <div class="one-body" v-loading="loadingArr[0]">
                <div class="icon"></div>
                <div class="name">设备总数</div>
                <div class="items">
                      <div class="item" v-for="(item,index) in numObj1" :key="index">{{item}}</div>
                </div>
             </div>
             <div class="one-body"  v-loading="loadingArr[0]">
                <div class="icon"></div>
                <div class="name">插座总数</div>
                <div class="items">
                      <div class="item" v-for="(item,index) in numObj2" :key="index">{{item}}</div>
                </div>
             </div>
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import ItemTop from "./itemTop.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import ch_count  from "../../json/xcd/ch_count.json";
import chargeCount  from "../../json/xcd/charge_count.json";

import one1  from "../../json/cdz/one1.json";

import { isMobile} from '@/utils/utils'


const loadingArr=reactive([true,true,true])
const numObj1=ref("0")
const numObj2=ref("0")

getDataFilter(one1).then(res=>{
      let dataObj= filterData({
         
    sbsl:"设备数量",
    czsl:"插座数量"

          },res)[0]

      loadingArr[0]=false;
      numObj1.value=dataObj.sbsl
      numObj2.value=dataObj.czsl
      console.log(dataObj)
   })

</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 1vw;
   .one-body{
     display:flex;
     justify-content: center;
     align-items: center;
     color: white;
     width: 50vw;
     height: 8.8rem;
     background: url("../../assets/cdz/one.png") no-repeat;
     background-size: 100% 100%;
     .icon{
      width: 6.3rem;
     height: 6.8rem;
     background: url("../../assets/cdz/oneIcon1.svg") no-repeat;
     background-size: 100% 100%;
     }
     .name{
       color: rgba(78, 167, 250, 1);
       font-size: 2.8rem;
       margin:0 1rem;
     }
     .items{
      display: flex;
      .item{
         font-family: Bebas Neue;
         font-size: 4.8rem;
         width: 4.5rem;
         height: 5.8rem;
         display: flex;
         align-items: center;
         justify-content: center;
         background: rgba(0, 134, 255, 0.1);
         border-radius: .6rem;
         margin: 0 .5rem;

      }
     }
     &:nth-child(2){
      .icon{

     background: url("../../assets/cdz/oneIcon2.svg") no-repeat;
     background-size: 100% 100%;
     }
     }
     
   }
}
</style>
