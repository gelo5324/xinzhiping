<template>
        <div class="con"  v-loading="loadingArr[0]">
          <Title text="业绩预测" style="margin-left: 0;"></Title>
          <el-select
            v-model="selectDate"
            placeholder="全部"
            size="small"
            class="select"
            @change="changeDateSelect"
          >
            <el-option
              v-for="item in optionsDate"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
          <el-select
            v-model="selectM"
            placeholder="全部"
            size="small"
            class="select selectM"
            @change="changeMSelect"
          >
            <el-option
              v-for="item in optionsM"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>

          <el-table :data="obj.list" style="width: 100%;height: 100%"
        :fit="true"
        border
        :stripe="true"
         :cell-class-name="setClassName"
        :row-style="{fontSize:'1.2rem',background: 'rgba(0,0,0,0)',color: 'rgba(213, 217, 223, 1)'}" :header-row-style="{fontSize:'1.2rem','background': 'linear-gradient(180deg, rgba(27, 76, 146, 0.5) 0%, rgba(27, 76, 146, 0.2) 100%)',color: 'rgba(56, 179, 249, 1)'}"
        >
            <el-table-column  v-for="(item , index) in obj.header "   :formatter="formatter"  :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true" :fixed="false" :width="isMobile()&&index==0?100:'auto'"/>
    
         </el-table>

       
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import TwoItem from "./twoItem.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import three1  from "../../json/fdc/three1.json";
import three2  from "../../json/fdc/three2.json";
import three3  from "../../json/fdc/three3.json";
import { isMobile} from '@/utils/utils'
import List from "./list.vue"

const selectDate=ref("all");

const changeDateSelect=(e)=>{
    console.log(e)
    getData()

}
const optionsDate=ref([
  {value:"all",label:"全部"},
  {value:"erp",label:"ERP"},
  {value:"yx",label:"营销"},
  {value:"xkt",label:"新客通"},
])
const selectM=ref("1");

const changeMSelect=(e)=>{
    console.log(e)
    getData()
}
const optionsM=ref([
  {value:"1",label:"签约"},
  {value:"2",label:"收入"},
  {value:"3",label:"回款"},
])


const props=defineProps({
    date:Object,
    dateM:Object
})
const loadingArr=reactive([false,false,false])

let obj=reactive({
//     header:[
//         {key:'xmmc',name:"签约"},
//         {key:'dqrzl',name:"单位/万元"},
//         {key:'year_1',name:"2024年1月"},
//         {key:'year_2',name:"2024年2月"},
//         {key:'year_3',name:"2024年3月"},
//         {key:'year_4',name:"2024年4月"},
//         {key:'year_5',name:"2024年5月"},
//         {key:'year_6',name:"2024年6月"},
//         {key:'year_7',name:"2024年7月"},
//         {key:'year_8',name:"2024年8月"},
//         {key:'year_9',name:"2024年9月"},
//         {key:'year_10',name:"2024年10月"},
//         {key:'year_11',name:"2024年11月"},
//         {key:'year_12',name:"2024年12月"},
//     ],
//     list:[
//         {xmmc:"预算",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"增量新签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"存量新签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"存量续签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"实际",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"增量新签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"存量新签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"存量续签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"预测",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"增量新签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"存量新签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
//         {xmmc:"存量续签",dqrzl:"10",year_1:"10",year_2:"10",year_3:"1",year_4:"3",year_5:"6",year_6:"2",year_7:"d",year_8:"2",year_9:"1",year_10:"22",year_11:"22",year_12:"33"},
// ]
   }
  
)

const formatter=(e,e1,e2)=>{
 return isNaN(Number(e2))?e2:parseFloat(parseFloat(e2).toFixed(2))
}
const getData=()=>{
  const f=optionsM.value.find(e=>e.value==selectM.value)
  obj.header[0].name=f.label
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})

  three1.chartExtRequest.filter[0].value=[props.date]
  three1.chartExtRequest.filter[1].value=[selectM.value]
  three1.chartExtRequest.filter[2].value=[selectDate.value]
  

  three2.chartExtRequest.filter[0].value=[props.date]
  three2.chartExtRequest.filter[1].value=[selectM.value]
  three2.chartExtRequest.filter[2].value=[selectDate.value]

  three3.chartExtRequest.filter[0].value=[props.date]
  three3.chartExtRequest.filter[1].value=[selectM.value]
  three3.chartExtRequest.filter[2].value=[selectDate.value]

 obj.list=[];

  three1.chartExtRequest.filter[3].value=["'增量新签'"]  

  let arr=[]
  const all=[]
  all.push(new Promise((resolve)=>{
    getDataFilter(three1).then(res=>{
      let dataObj1= filterData(false,res)[0]

      three1.chartExtRequest.filter[3].value=["'存量新签'"]  
      getDataFilter(three1).then(res=>{
        let dataObj2= filterData(false,res)[0]
        three1.chartExtRequest.filter[3].value=["'存量续签','存量转签','存量回款'"]  
        getDataFilter(three1).then(res=>{
        let dataObj3= filterData(false,res)[0]
        let total={}

        for(let key in dataObj3){
          total[key]=parseFloat(dataObj1[key])+parseFloat(dataObj2[key])+parseFloat(dataObj3[key])
        }
        arr[0]={...total,xmmc:"预算"}
        arr[1]={...dataObj1,xmmc:"增量新签"}
        arr[2]={...dataObj2,xmmc:"存量新签"}
        arr[3]={...dataObj3,xmmc:"存量续签"}
        resolve()
        })
      })
    })
  })) 


   three2.chartExtRequest.filter[3].value=["'增量新签'"]  
   all.push(new Promise((resolve)=>{

  getDataFilter(three2).then(res=>{
    let dataObj1= filterData(false,res)[0]
console.log(dataObj1)
    three2.chartExtRequest.filter[3].value=["'存量新签'"]  
    getDataFilter(three2).then(res=>{
      let dataObj2= filterData(false,res)[0]
      three2.chartExtRequest.filter[3].value=["'存量续签','存量转签','存量回款'"]  
      getDataFilter(three2).then(res=>{
      let dataObj3= filterData(false,res)[0]
       let total={}
       for(let key in dataObj3){
        total[key]=parseFloat(dataObj1[key])+parseFloat(dataObj2[key])+parseFloat(dataObj3[key])
       }
      arr[4]={...total,xmmc:"实际"}
      arr[5]={...dataObj1,xmmc:"增量新签"}
      arr[6]={...dataObj2,xmmc:"存量新签"}
      arr[7]={...dataObj3,xmmc:"存量续签"}
           resolve()
        })
      })
    })
  })) 
   three3.chartExtRequest.filter[3].value=["'增量新签'"]  
   all.push(new Promise((resolve)=>{

  getDataFilter(three3).then(res=>{
    let dataObj1= filterData(false,res)[0]
console.log(dataObj1)
three3.chartExtRequest.filter[3].value=["'存量新签'"]  
    getDataFilter(three3).then(res=>{
      let dataObj2= filterData(false,res)[0]
      three3.chartExtRequest.filter[3].value=["'存量续签','存量转签','存量回款'"]  
      getDataFilter(three3).then(res=>{
      let dataObj3= filterData(false,res)[0]
       let total={}
       for(let key in dataObj3){
        total[key]=parseFloat(dataObj1[key])+parseFloat(dataObj2[key])+parseFloat(dataObj3[key])
       }
      arr[8]={...total,xmmc:"预测"}
      arr[9]={...dataObj1,xmmc:"增量新签"}
      arr[10]={...dataObj2,xmmc:"存量新签"}
      arr[11]={...dataObj3,xmmc:"存量续签"}
      resolve()

    })
      })
    })
  })) 

  Promise.all(all).then(e=>{
      loadingArr[0]=false;
      obj.list=arr;
  })
}

watch(()=>props.date,async (find)=>{
    console.log("one",find)
    obj.header=[
        {key:'xmmc',name:"签约"},
        {key:'yeartotal',name:"单位/万元"},
    ]
for (let index = 1; index <= 12; index++) {
  obj.header.push({key:'m'+(index<10?'0'+index:index),name:props.date+"年"+index+"月"})
}
    
    getData()
  
  },{immediate:true})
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
    height: 35vh;
    padding: 0 2rem 2rem 2rem;

    .ed-table{
      // margin: 0 2rem 2rem 2rem;
    background:transparent;
    // width: 100%;

    :deep(.ed-table__cell){
        background: rgba(0,0,0,0);
        padding: .2rem;
        text-align: center;
        border-color: rgba(16, 47, 95, 1);
        .cell{
            line-height: 1.57vh;
        }
    }
    :deep(.ed-table__row){
        .ed-table__cell{
            background:transparent !important;
            line-height: 1;

        }
    }
    :deep(.ed-table__inner-wrapper){
      border:1px solid rgba(16, 47, 95, 1);

      .ed-table__row{
        .ed-table__cell{
          &:nth-child(1){
            color:rgba(56, 179, 249, 1)
          }
        }
        &:nth-child(1){
          background:rgba(24, 187, 227, 0.1) !important;
          .ed-table__cell{
            color:rgba(56, 179, 249, 1);
          }
        }
        &:nth-child(5){
          background:rgba(24, 187, 227, 0.1) !important;
          .ed-table__cell{
            color:rgba(56, 179, 249, 1);
          }
        }
        &:nth-child(9){
          background:rgba(24, 187, 227, 0.1) !important;
          .ed-table__cell{
            color:rgba(56, 179, 249, 1);
          }
        }
    }
    }

}
}
.select{
        position: absolute;
        top: 1.6rem;
        right: 14rem;
        color: rgba(63, 132, 255, 1);
        :deep(.ed-input__wrapper){
            .ed-input__inner{
                color: rgba(63, 132, 255, 1);
                // line-height: 1rem;
                padding: 0;
                margin: 0;
                height: 2.5rem;
                width: 7rem;
            }
            border-radius: .2rem;
            box-sizing: border-box;
            box-shadow: 0px 0px 5px 0.5px rgba(29, 160, 255, 0.65) inset;
            border: 1px solid rgba(0, 6, 144, 1);
            background:none;
            font-size: 1.4rem;
            padding: 0 .8rem;
            margin: 0;
            .ed-select__caret{
              color: rgba(63, 132, 255, 1) !important;
            }
        }
        
    }
    .selectM{
        position: absolute;
        top: 1.6rem;
        right: 2rem;
    }
    
</style>
