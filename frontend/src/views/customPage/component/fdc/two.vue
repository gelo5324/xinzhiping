<template>
        <div class="con">
          <Title text="业绩构成"></Title>
          <el-radio-group v-model="dateRatio" @change="dateChange" class="radio radioTop" >
                        <el-radio  label="Q">签约</el-radio>
                        <el-radio label="S">收入</el-radio>
                        <el-radio  label="H">回款</el-radio>
                    </el-radio-group>   

          <div class="con-body">
            <div class="left" >
                <div class="c"  v-for="(item,index) in leftObj" :key="index" v-loading="loadingArr[index]">
                  <TwoItem :obj="item"></TwoItem>
                   <div class="line" v-if="index<2"></div>
                </div>
            </div>
            <div class="right" v-loading="loadingArr[3]">
              <el-radio-group v-model="qudao" @change="qudaoChange" class="radio radioRight" >
                        <el-radio  label="1">渠道</el-radio>
                        <el-radio label="2">直销</el-radio>
                    </el-radio-group>   
              <List :obj="rightList"></List>

            </div>
          </div>
       
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import TwoItem from "./twoItem.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth} from '../../utils'
import two1  from "../../json/fdc/two1.json";
import two2  from "../../json/fdc/two2.json";
import two3  from "../../json/fdc/two3.json";
import two4  from "../../json/fdc/two4.json";
import two5  from "../../json/fdc/two5.json";
import { isMobile} from '@/utils/utils'
import List from "./list.vue"

const dateRatio=ref("Q")
const dateChange=(e)=>{

  console.log(e);
  getData()
}
const qudaoChange=(e)=>{
  console.log(e)
  getData2()
}

const qudao=ref("1")
const props=defineProps({
    date:Object,
    dateM:Object
})
const loadingArr=reactive([true,true,true,true])
const colors=['rgba(34, 118, 252, 1)','rgba(54, 255, 243, 1)','rgba(195, 34, 252, 1)']
const leftObj=reactive([
  {
    name:"产品",
    data:[
    {name:"ERP",value:0,itemStyle:{color:"rgba(34, 118, 252, 1)"}},
    {name:"营销",value:0,itemStyle:{color:"rgba(54, 255, 243, 1)"}},
    ]
  },
  {
    name:"存增\n类别",
    data:[
    {name:"存量续签",value:0,itemStyle:{color:"rgba(34, 118, 252, 1)"}},
    {name:"存量新签",value:0,itemStyle:{color:"rgba(54, 255, 243, 1)"}},
    {name:"增量新签",value:0,itemStyle:{color:"rgba(195, 34, 252, 1)"}},
    ]
  },
  {
    name:"客户\n来源",
    data:[
    {name:"渠道",value:0,itemStyle:{color:"rgba(34, 118, 252, 1)"}},
    {name:"直销",value:0,itemStyle:{color:"rgba(54, 255, 243, 1)"}},
    ]
  },
])
const mode=[
  {
    name:"产品",
    data:[
    {name:"ERP",value:0,itemStyle:{color:"rgba(34, 118, 252, 1)"}},
    {name:"营销",value:0,itemStyle:{color:"rgba(54, 255, 243, 1)"}},
    ]
  },
  {
    name:"存增\n类别",
    data:[
    {name:"存量续签",value:0,itemStyle:{color:"rgba(34, 118, 252, 1)"}},
    {name:"存量新签",value:0,itemStyle:{color:"rgba(54, 255, 243, 1)"}},
    {name:"增量新签",value:0,itemStyle:{color:"rgba(195, 34, 252, 1)"}},
    ]
  },
  {
    name:"客户\n来源",
    data:[
    {name:"渠道",value:0,itemStyle:{color:"rgba(34, 118, 252, 1)"}},
    {name:"直销",value:0,itemStyle:{color:"rgba(54, 255, 243, 1)"}},
    ]
  },
]
let rightList=reactive({
    header:[
        {key:'xmmc',name:"渠道"},
        {key:'dqrzl',name:"客户数量"},
        {key:'rzlts',name:"金额/万"},
    ],
    list:[
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
        // {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",dfzc:"10"},
  


    ]
   }
)


const getData=()=>{
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})
  const lastDay=getLastDayOfMonth(props.date,props.dateM)

  two1.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  two1.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]
  two1.chartExtRequest.filter[2].value=[dateRatio.value]


  two2.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  two2.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]
  two2.chartExtRequest.filter[2].value=[dateRatio.value]

  two3.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  two3.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]
  two3.chartExtRequest.filter[2].value=[dateRatio.value]
   getDataFilter(two1).then(res=>{
    let dataObj= filterData({
              name:"name",
              money:"money",
          },res)
          console.log(dataObj)
          if(!dataObj[0]){
            leftObj[0].data=mode[0].data;
          }else{
            leftObj[0].data=dataObj.map((e,index)=>{
            return {name:e.name,value:Math.round(e.money),itemStyle:{color:colors[index]}}
          })
          }
       

    loadingArr[0]=false;

   })


   getDataFilter(two2).then(res=>{
    let dataObj= filterData({
              name:"billtype",
              money:"money",
          },res)
          if(!dataObj[0]){
            leftObj[1].data=mode[1].data;
          }else{

          leftObj[1].data=dataObj.map((e,index)=>{
            return {name:e.name,value:Math.round(e.money),itemStyle:{color:colors[index]}}
          })
        }

    loadingArr[1]=false;

   })
   getDataFilter(two3).then(res=>{
    let dataObj= filterData({
              name:"name",
              money:"money",
          },res)
          if(!dataObj[0]){
            leftObj[2].data=mode[2].data;
          }else{
          leftObj[2].data=dataObj.map((e,index)=>{
            return {name:e.name,value:Math.round(e.money),itemStyle:{color:colors[index]}}
          })
        }

    loadingArr[2]=false;

   })
   getData2()
}
const getData2=()=>{
  loadingArr[3]=true;
  const lastDay=getLastDayOfMonth(props.date,props.dateM)

  two4.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  two4.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]
  two4.chartExtRequest.filter[2].value=[dateRatio.value]

  two5.chartExtRequest.filter[0].value=[`${props.date}-01-01`]
  two5.chartExtRequest.filter[1].value=[`${props.date}-${props.dateM}-${lastDay}`]
  two5.chartExtRequest.filter[2].value=[dateRatio.value]
  if(qudao.value=='1'){
    getDataFilter(two4).then(res=>{
      let dataObj= filterData({
        sourcename:"sourcename",
              num:"num",
              money:"money",
          },res)
      loadingArr[3]=false;
      dataObj.sort((a,b)=>b.money-a.money)
      rightList.header=[
        {key:'sourcename',name:"渠道"},
        {key:'num',name:"客户数量"},
        {key:'money',name:"金额/万"},
      ]
      rightList.list=dataObj
    })
  }else{
    getDataFilter(two5).then(res=>{
      let dataObj= filterData({
          customer_name:"customer_name",
           money:"money",
          },res)
      loadingArr[3]=false;
      rightList.header=[
        {key:'customer_name',name:"客户"},
        {key:'money',name:"金额/万"},
      ]
      dataObj.sort((a,b)=>b.money-a.money)

      rightList.list=dataObj
    })
  }

}
watch(()=>props.date,async (find)=>{
    console.log("twodate",find)
  getData()
},{immediate:true})
watch(()=>props.dateM,async (find)=>{
    console.log("twodateM",find)
    getData()

})
</script>
<style lang="less" scoped>
.con{
    display: flex;
    // gap: 1vw;
    flex-direction: column;
    background: linear-gradient(0deg, rgba(0, 50, 123, 0.238) 10.46%, rgba(47, 61, 82, 0.0619346) 100%);
    box-shadow: 0px 5px 20px 0.5px rgba(43, 46, 52, 0.56) inset;
    border: 1px solid rgba(19, 144, 253, 0.7);
    border-radius: .6rem;
    position: relative;
    .con-body{
      display: flex;
      .left{
        display: flex;
        // gap: 2rem;
        .c{
          display: flex;
          .line{
            margin-left: 2.5vw;
            width: 2px;
            height: 18.4rem;
            background: linear-gradient(180deg, rgba(16, 35, 69, 0.05) 0%, #214382 47.34%, rgba(33, 67, 130, 0) 98.2%);
          }
        }
      }
      .right{
        width: 25vw;
        margin-left: 2vw;
      }
    }
}
.radioTop{
  position: absolute;
     top: 2rem;
     left: 20rem;
}
.radioRight{
  margin-left: 1.5rem;
}
.radio{

        // border: 1px solid rgba(49, 151, 246, 1);
        :deep(.ed-radio__label){
            color: rgba(63, 132, 255, 1);
            padding: 0rem 1rem;
            font-size: 1.4rem;
            box-sizing: border-box;
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            border: 1px solid rgba(0, 6, 144, 0.88);
            height: 2.4rem;
            margin: 0 .6rem;
            padding: .5rem 0;
            box-sizing: border-box;
            box-shadow: 0px 0px 5px 0.5px rgba(29, 160, 255, 0.65) inset;

            &:first-child{
                // border-left: 0px solid rgba(49, 251, 251, 1);

            }
        }
        :deep(.is-checked){
          background: rgba(42, 186, 255, 0.3);
          border: 1px solid rgba(24, 187, 227, 0.88);
          box-shadow: 0px 0px 5px 0.5px rgba(24, 187, 227, 1) inset;
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
        }
    }
    
</style>
