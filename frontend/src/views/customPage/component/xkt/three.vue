<template>
        <div class="con" v-loading="loadingArr[0]">
          <Title text="业绩指标" style="margin-left: 0;"></Title>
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
            <el-table-column  v-for="(item , index) in obj.header "  :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true" :fixed="false" :width="isMobile()&&index==0?100:index==0?250:'auto'"   :formatter="formatter"/>
    
         </el-table>

       
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2} from '../../utils'
import three1  from "../../json/xkt/three1.json";
import three2  from "../../json/xkt/three2.json";
import three3  from "../../json/xkt/three3.json";
import three4  from "../../json/xkt/three4.json";
import { isMobile} from '@/utils/utils'
import List from "./list.vue"

const selectDate=ref("全部");

const changeDateSelect=(e)=>{
    console.log(e)
}
const optionsDate=ref([
  {value:"全部",label:"全部"},
  {value:"2024年",label:"2024年"}
])
const selectM=ref("1");

const changeMSelect=(e)=>{
    console.log(e)
    getData()
}
const optionsM=ref([
  {value:"1",label:"签约"},
  {value:"2",label:"收入"},
  {value:"3",label:"回款"}
])


const props=defineProps({
    date:Object,
    dateM:Object
})
const loadingArr=reactive([false,false,false])

let obj=reactive({
//     header:[
//         {key:'xmmc',name:"签约"},
//         {key:'yeartotal',name:"单位/万元"},
//         {key:'m01',name:"2024年1月"},
//         {key:'m02',name:"2024年2月"},
//         {key:'m03',name:"2024年3月"},
//         {key:'m04',name:"2024年4月"},
//         {key:'m05',name:"2024年5月"},
//         {key:'m06',name:"2024年6月"},
//         {key:'m07',name:"2024年7月"},
//         {key:'m08',name:"2024年8月"},
//         {key:'m09',name:"2024年9月"},
//         {key:'m10',name:"2024年10月"},
//         {key:'m11',name:"2024年11月"},
//         {key:'m12',name:"2024年12月"},
//     ],
//     list:[
//         {xmmc:"预算",yeartotal:"0",m01:"0",m02:"0",m03:"0",m04:"0",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"增量新签",yeartotal:"0",m01:"0",m02:"0",m03:"0",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"存量新签",yeartotal:"0",m01:"0",m02:"0",m03:"0",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"存量续签",yeartotal:"0",m01:"0",m02:"0",m03:"0",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"实际",yeartotal:"0",m01:"0",m02:"0",m03:"0",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"增量新签",yeartotal:"0",m01:"0",m02:"0",m03:"0",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"存量新签",yeartotal:"0",m01:"0",m02:"0",m03:"1",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"存量续签",yeartotal:"0",m01:"0",m02:"0",m03:"1",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"预测",yeartotal:"0",m01:"0",m02:"0",m03:"1",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"增量新签",yeartotal:"0",m01:"0",m02:"0",m03:"1",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"存量新签",yeartotal:"0",m01:"0",m02:"0",m03:"1",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
//         {xmmc:"存量续签",yeartotal:"0",m01:"0",m02:"0",m03:"1",m04:"3",m05:"6",m06:"2",m07:"d",m08:"2",m09:"1",m10:"22",m11:"22",m12:"33"},
// ]
   }
  
)
const formatter=(e,e1,e2)=>{
 return isNaN(Number(e2))?e2:Math.round(e2)
}
const getData=()=>{

  const f=optionsM.value.find(e=>e.value==selectM.value)
  obj.header[0].name=f.label
  loadingArr.forEach((e,index)=>{loadingArr[index]=true})

  three1.chartExtRequest.filter[0].value=[props.date]
  three1.chartExtRequest.filter[1].value=[selectM.value]

  three2.chartExtRequest.filter[0].value=[props.date]
  three2.chartExtRequest.filter[1].value=[selectM.value]

  three3.chartExtRequest.filter[0].value=[props.date]
  three3.chartExtRequest.filter[1].value=[selectM.value]

  three4.chartExtRequest.filter[0].value=[props.date]
  
 obj.list=[];

  three1.chartExtRequest.filter[2].value=["'增量新签'"]  

  let arr=[]
  const all=[]
  all.push(new Promise((resolve)=>{
    getDataFilter(three1).then(res=>{
      let dataObj1= filterData(false,res)[0]

      three1.chartExtRequest.filter[2].value=["'存量新签'"]  
      getDataFilter(three1).then(res=>{
        let dataObj2= filterData(false,res)[0]
        three1.chartExtRequest.filter[2].value=["'存量续签','存量转签','存量回款'"]  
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


   three2.chartExtRequest.filter[2].value=["'增量新签'"]  
   all.push(new Promise((resolve)=>{

  getDataFilter(three2).then(res=>{
    let dataObj1= filterData(false,res)[0]
console.log(dataObj1)
    three2.chartExtRequest.filter[2].value=["'存量新签'"]  
    getDataFilter(three2).then(res=>{
      let dataObj2= filterData(false,res)[0]
      three2.chartExtRequest.filter[2].value=["'存量续签','存量转签','存量回款'"]  
      getDataFilter(three2).then(res=>{
        let dataObj3= filterData(false,res)[0]

        getDataFilter(three4).then(res4=>{
          let dataObj4= filterData({
            money_real:"money_real"
          },res4)[0]
       let total={}
       for(let key in dataObj3){
        total[key]=parseFloat(dataObj1[key])+parseFloat(dataObj2[key])+parseFloat(dataObj3[key])
       }
       let xmmc=(props.date==2024&&selectM.value=='2')?"实际(未包含客户通结算188万)":"实际"
       if(props.date=='2025'&&selectM.value=='2'){
        xmmc=`实际(未包含客户通结算${Math.round(dataObj4.money_real-total.yeartotal)}万)`
        console.log(total)
       }
      arr[4]={...total,xmmc:xmmc}
      arr[5]={...dataObj1,xmmc:"增量新签"}
      arr[6]={...dataObj2,xmmc:"存量新签"}
      arr[7]={...dataObj3,xmmc:"存量续签"}
           resolve()
        })
      })
      })
    })
  })) 
   three3.chartExtRequest.filter[2].value=["'增量新签'"]  
   all.push(new Promise((resolve)=>{

  getDataFilter(three3).then(res=>{
    let dataObj1= filterData(false,res)[0]
console.log(dataObj1)
three3.chartExtRequest.filter[2].value=["'存量新签'"]  
    getDataFilter(three3).then(res=>{
      let dataObj2= filterData(false,res)[0]
      three3.chartExtRequest.filter[2].value=["'存量续签','存量转签','存量回款'"]  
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
        {key:'xmmc',name:''},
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
    border: 1px solid rgba(72, 189, 255, 0.7);
    // border-image-source: linear-gradient(180deg, rgba(72, 189, 255, 0.7) 0, rgba(72, 189, 255, 0.21) 34.05, rgba(72, 189, 255, 0.399) 68.61, rgba(72, 189, 255, 0.7) 100);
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
