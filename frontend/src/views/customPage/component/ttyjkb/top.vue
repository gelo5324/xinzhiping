<template>
    <div class='top-container'>
          <div class="top-item" v-loading="loadingArr[0]">
            <div class="top-item-icon"></div>
            <div class="top-item-text">
                累计合面(万m²)
            </div>
            <div class="top-item-value"><span v-for="(item,index) in value1" :key="index" :class="{isDou:item==','}">{{item}}</span></div>
          </div>
          <div class="top-item" v-loading="loadingArr[0]">
            <div class="top-item-icon"></div>
            <div class="top-item-text">
                累计管面(万m²)
            </div>
            <div class="top-item-value"><span v-for="(item,index) in value2" :key="index"  :class="{isDou:item==','}">{{item}}</span></div>
          </div>
    </div>
</template> 

<script setup>
import { reactive, ref ,watch} from 'vue'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth,formatDate} from '../../utils'
import { getDataFilter } from '@/api/chart'
import reqJson  from "@/views/customPage/json/ttyjkb/top.json";
const loadingArr=reactive([
    true,
    true,
    true,
    true,])
 const props = defineProps({
    date: {
        type: Date,
    }
  })
  const value1 = ref(formatNumber(0))
  const value2 = ref(formatNumber(0))

  watch(() => props.date, (newDate) => {
     console.log(newDate);
     const date=formatDate(newDate);
     reqJson.chartExtRequest.filter[0].value= [date]

     loadingArr[0] = true;

     getDataFilter(reqJson).then(res=>{
        let dataObj= filterData({
            v1:"累计和面",
            v2:"累计管面",
        },res)[0]
        value1.value = formatNumber(dataObj.v1);
        value2.value = formatNumber(dataObj.v2);
        loadingArr[0] = false;
    })
  }, { immediate: true })
</script>

<style lang="less" scoped>
.top-container {
    width: 100%;
    height: 13.8rem;
    background: url('../../assets/ttyjkb/topBg.svg') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-size: 1.4rem;
    color: #333;
    .top-item {
        width: 50%;
        height: 100%;
        display: flex;
        justify-content: center;
        align-items: center;
        margin-top: -2rem;
        .top-item-icon {
            width: 6.4rem;
            height: 6.1rem;
            background: url('../../assets/ttyjkb/topIcon.svg') no-repeat;
            background-size: 100% 100%;
        }
        .top-item-text {
            font-size: 2.4rem;
            color: rgb(99, 214, 255);
            margin:0 1rem;
       
        }
        .top-item-value {
            font-size: 4.8rem;
            color: #fff;
            span{
                border-radius: .6rem;
                background:rgba(0, 134, 255, 0.1);
                border: 1px solid rgb(45, 119, 214);
                padding: 0.5rem; /* Added padding for better spacing */
                margin: 0 0.5rem; /* Added margin for spacing between spans */
                
                background: linear-gradient(180.00deg, rgb(255, 255, 255),rgb(78, 167, 250));
                                -webkit-background-clip: text;
                background-clip: text;
                -webkit-text-fill-color: transparent;
                text-fill-color: transparent;
            }
            .isDou{
                border:none;
                margin: 0;
                padding: 0;

             }

        }
    }
}
</style>