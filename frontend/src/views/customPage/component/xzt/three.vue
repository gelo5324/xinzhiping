<template>
    <div class="three">
        
        <div class="left">
            
            <Title text="手动抬杆率" top="10"></Title>

            <List :obj="leftObject" v-loading="loadingArray[0]"></List>

        </div>
        <div class="right">
            <Title text="运营报表"></Title>
            <List :obj="rightObject" v-loading="loadingArray[1]"></List>

        </div>
    </div>
</template>
<script setup>
import {reactive,ref,watch} from "vue"
import Title from './title.vue'
import List from './list.vue'
import three1  from "../../json/xzt/three1.json";
import three2 from "../../json/xzt/three2.json";
import {filterData,formatNumber,formatNumber2} from '../../utils'
import { getDataFilter } from '@/api/chart'
const loadingArray=reactive([true,true,true,true,true,true,true,true,true,])

const props=defineProps({
    date:Object
})
watch(()=>props.date,(find)=>{
console.log("three",find)
    loadingArray.forEach((e,index)=>{
        loadingArray[index]=true;
    })

    three1.chartExtRequest.filter[0].value=[find.v1]
    three1.chartExtRequest.filter[1].value=[find.v2]

    getDataFilter(three1).then(res=>{
        console.log(res)
        loadingArray[0]=false;
        leftObject.list=filterData({
            xmmc:"项目名称",
            ccll:"车场流量",
            tsfxcs:"特殊放行次数",
            sdtgcs:"手动抬杆次数",
            sdtgl:"手动抬杆次率",
    },res)
    leftObject.list.sort((a,b)=>b.sdtgl-a.sdtgl)
    leftObject.list.forEach(e=>{
        e.sdtgl=Math.round(e.sdtgl*100)+"%"
    })
    })


    three2.chartExtRequest.filter[0].value=[find.v1]
    three2.chartExtRequest.filter[1].value=[find.v2]

    getDataFilter(three2).then(res=>{
        console.log(res)
        loadingArray[1]=false;
        rightObject.list=filterData({
            xmmc:"项目名称",
            ltss:"临停实收",
            ltws:"临停未收",
            ycfxl:"异常放行率",
            sdtgl:"手动抬杆率",
            cqksl:"产权卡数量",
            qkl:"欠卡率",
    },res)
    // rightObject.list.sort((a,b)=>b.sdtgl-a.sdtgl)
    rightObject.list.forEach(e=>{
        e.sdtgl=Math.round(e.sdtgl*100)+"%"
        e.ycfxl=Math.round(e.ycfxl*100)+"%"
        e.qkl=Math.round(e.qkl*100)+"%"
    })
    })

})


let leftObject=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'ccll',name:"车场流量"},
        {key:'tsfxcs',name:"特殊放行次数"},
        {key:'sdtgcs',name:"手动抬杆次数"},
        {key:'sdtgl',name:"手动抬杆率"},
    ],
    list:[
        // {xmmc:"郑州鑫苑名家",ccll:"10",tsfxcs:"10",sdtgcs:"11%",sdtgl:"1"},

    ]
   }
)
let rightObject=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'ltss',name:"临停实收"},
        {key:'ltws',name:"临停未收"},
        {key:'ycfxl',name:"异常放行率"},
        {key:'sdtgl',name:"手动抬杆率"},
        {key:'cqksl',name:"产权卡数量"},
        {key:'qkl',name:"欠卡率"},
    ],
    list:[
        // {xmmc:"郑州鑫苑名家",ltss:"10",ltws:"10",ycfxl:"11%",sdtgl:"1",cqksl:"1",qkl:"1"},

    ]
   }
)
</script>
<style lang="less" scoped>
.three{
    margin-top: -1rem;
    display: flex;

    gap:3rem ;
    .left{
        width: 32vw;
        
    }
    .right{
        width: 63vw;
    }
}
.radio{
        // position: absolute;
        // right: 5rem;
        // top: 11rem;
        // z-index: 1;
        margin-top: 1rem;
        color: white;
        font-family: PingFang SC;
        font-size: 1.4rem;
        flex-shrink: 0;
        // border: 1px solid rgba(49, 251, 251, 1);
        :deep(.ed-radio__label){
            color: rgba(193, 209, 255, 1);
            padding: 0 2.8rem;
            font-size: 1.4rem;
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            margin-right: 0;
            // border-left: 1px solid rgba(49, 251, 251, 1);
            height: 3rem;
 
            // &:first-child{
            //     border-left: 0px solid rgba(49, 251, 251, 1);

            // }
        }
        :deep(.is-checked){
            // background: linear-gradient(360deg, rgba(20, 254, 254, 0.2) 0%, rgba(20, 254, 254, 0) 100%, rgba(20, 254, 254, 0) 100%);
            background: url("../../assets/xzt/radio.svg")no-repeat;
            background-size:100% 100% ;
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
       
        }
    }

</style>