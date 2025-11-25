<template>
    <div class='left-container'>
         <Title text='新拓进驻'></Title>
         <div class="container-b">
            <div class="container-c" v-loading="loadingArr[0]">
             <Title2 :text='textArr[0]' :tips="true"  @clickHandler="clickHandler(0)"></Title2>
             <OneCon :data="data1" ></OneCon>
            </div>
            <div class="container-c"  v-loading="loadingArr[1]">
             <Title2 :text='textArr[1]' :tips="true" @clickHandler="clickHandler(1)"></Title2>
             <OneCon :data="data2"></OneCon>
            </div>
            <div class="container-c"  v-loading="loadingArr[2]">
             <Title2 :text='textArr[2]' :tips="true" @clickHandler="clickHandler(2)" ></Title2>
             <OneCon :data="data3" :chart="true"></OneCon>
            </div>
        </div>
        <div class="toast" v-if="toast" @click="toast=false">
               <div class="toast-body" v-loading="loadingArr[3]" @click.stop>
                <div class="text">{{ textArr[toastTextIndex] }}</div>
                <div class="close" @click="toast=false"></div>
                <div class="lende">
                      <div class="item" :class="{disbale:disbale[0]}" @click="listHandler(0)">
                           <div class="item-c"></div>
                           <div class="item-text">投发中心</div>
                      </div>
                      <div class="item" :class="{disbale:disbale[1]}"  @click="listHandler(1)">
                           <div class="item-c"  ></div>
                           <div class="item-text">物管事业部</div>
                      </div>
                </div>
                <el-table
      :data="list"
      :style="{width: '800px', height: '400px'}"
      header-row-class-name="table-header"
      header-cell-class-name="table-header"
      cell-class-name="table-cell"
      :span-method="objectSpanMethod"
      class="table"
      :row-class-name="tableRowClassName"


    >
      <el-table-column type="index" label="序号" width="100px" />
      <el-table-column prop="syb" label="事业部" :show-overflow-tooltip="true"/>
      <el-table-column prop="zq" label="战区/公司" :show-overflow-tooltip="true"/>
      <el-table-column prop="ys" label="预算" :show-overflow-tooltip="true"/>
      <el-table-column prop="sx" label="实现" :show-overflow-tooltip="true"/>
      <el-table-column prop="ysb" label="预实比" :show-overflow-tooltip="true" sortable/>
  
     </el-table>
               </div>
        </div>
    </div>
  
</template> 

<script setup>
import { reactive, ref,watch } from 'vue'
import {filterData,formatNumber,formatNumber2,getLastDayOfMonth,formatDate} from '../../utils'
import { getDataFilter } from '@/api/chart'
import Title from './title.vue'
import Title2 from './title2.vue'
import OneCon from './oneCon.vue'
import left1Json  from "@/views/customPage/json/ttyjkb/left1.json";
import left2Json  from "@/views/customPage/json/ttyjkb/left2.json";
import left3Json  from "@/views/customPage/json/ttyjkb/left3.json";
import toast0Json  from "@/views/customPage/json/ttyjkb/toast0.json";
import toast1Json  from "@/views/customPage/json/ttyjkb/toast1.json";
import toast2Json  from "@/views/customPage/json/ttyjkb/toast2.json";

const textArr=ref(['新拓进驻年合同额','新拓回款','新拓利润'])
const toast=ref(false)
const toastTextIndex=ref(0)
const toastReq=[toast0Json,toast1Json,toast2Json]
const list=ref([])
const loadingArr=reactive([
    true,
    true,
    true,
    true,])
    const disbale=reactive([false,false])
  const props = defineProps({
    date: {
        type: Date,
    }
  })
  const data1 = ref([
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '预算',
        desc:"万元"
    },
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '实现',
        tuijin:"",
        desc:"万元"
    },
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '预实比',
        desc:"%"
        
    },
  ])
  const data2 = ref([
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '预算',
        desc:"万元"
    },
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '实现',
        tuijin:0,
        desc:"万元"
    },
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '预实比',
        desc:"%"
        
    },
  ])
  const data3 = ref([
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '预算',
        desc:"万元"
    },
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '实现',
        tuijin:0,
        desc:"万元"
    },
    {
        value1: 0,
        value2: 0,
        value3: 0,
        name: '预实比',
        desc:"%"
        
    },
  ])
  let date;
  let _list
  const clickHandler=(index)=>{
   console.log(index)
        toastTextIndex.value=index;
        toast.value=true;
        toastReq[index].chartExtRequest.filter[0].value= [date]
        loadingArr[3]=true;
        list.value=[]
        getDataFilter(toastReq[index]).then(res=>{
         let dataObj= filterData({
            syb:"结束时间",
            zq:"事业部",
            ys:"预算",
            sx:"实现",
            ysb:"预实比",
         },res)
         dataObj.forEach((e,index)=>{
            e.ys=numberFormat(e.ys);
            e.sx=numberFormat(e.ys);
            e.ysb=Math.round(e.ysb*100)+"%";
         })
         _list=dataObj
         list.value=_list;
         loadingArr[3]=false;


     })


  }
  const listHandler=(index)=>{
    disbale[index]=!disbale[index];
     
    let arr=_list;
    if(disbale[0])arr=_list.filter(e=>e.syb!='投发中心')
    if(disbale[1])arr=arr.filter(e=>e.syb!='物管事业部')
    console.log(disbale,arr)
    list.value=arr

  }
  const tableRowClassName = ({  row,rowIndex,}) => {
  if (rowIndex%2== 0) {
    return 'success-row'
  }
  return ''
}
  const numberFormat=(value)=>{
 
    return parseFloat(parseFloat(value||0.0).toFixed('1'));
}

  watch(() => props.date, (newDate) => {
     console.log(newDate);
      date=formatDate(newDate);

     left1Json.chartExtRequest.filter[0].value= [date]
     left2Json.chartExtRequest.filter[0].value= [date]
     left3Json.chartExtRequest.filter[0].value= [date]

     loadingArr[0]=true;
     loadingArr[1]=true;
     loadingArr[2]=true;

     getDataFilter(left1Json).then(res=>{
        let dataObj= filterData({
           v1: "开始时间",
            v2:"结束时间",
            v3:"权责饱和收入-实现",
            v4:"权责饱和收入-预算",
            v5:"权责饱和收入-预实比",
            v6:"事业部",
            v7:"预算",
            v8:"实现",
            v9:"预实比",
            v10:"周推进",
        },res)
        console.log(dataObj)
        data1.value[0].value1=numberFormat(dataObj[0].v4);
        data1.value[1].value1=numberFormat(dataObj[0].v3);
        data1.value[2].value1=Math.round(dataObj[0].v5*100)+'%';
        let tf=dataObj.find(e=>e.v6=="投发中心")
        let syb=dataObj.find(e=>e.v6=="物管事业部")
        let ztuij=numberFormat(parseFloat(tf.v10)+parseFloat(syb.v10));
        data1.value[1].tuijin=ztuij;

        data1.value[0].value2=numberFormat(tf.v7);
        data1.value[0].value3=numberFormat(syb.v7);
        data1.value[1].value2=numberFormat(tf.v8);
        data1.value[1].value3=numberFormat(syb.v8);
        data1.value[2].value2=Math.round(tf.v9*100);
        data1.value[2].value3=Math.round(syb.v9*100);
        console.log(data1.value)



        loadingArr[0]=false;
      })

      getDataFilter(left2Json).then(res=>{
        let dataObj= filterData({
           v1: "开始时间",
            v2:"结束时间",
            v3:"权责现金收入-实现",
            v4:"权责现金收入-预算",
            v5:"权责现金收入-预实比",
            v6:"事业部",
            v7:"预算",
            v8:"实现",
            v9:"预实比",
            v10:"周推进",
        },res)
        console.log(dataObj)
        data2.value[0].value1=numberFormat(dataObj[0].v4);
        data2.value[1].value1=numberFormat(dataObj[0].v3);
        data2.value[2].value1=Math.round(dataObj[0].v5*100)+'%';

        let tf=dataObj.find(e=>e.v6=="投发中心")
        let syb=dataObj.find(e=>e.v6=="物管事业部")
        let ztuij=numberFormat(parseFloat(tf.v10)+parseFloat(syb.v10));
        data2.value[1].tuijin=ztuij;

        data2.value[0].value2=numberFormat(tf.v7);
        data2.value[0].value3=numberFormat(syb.v7);
        data2.value[1].value2=numberFormat(tf.v8);
        data2.value[1].value3=numberFormat(syb.v8);
        data2.value[2].value2=Math.round(tf.v9*100);
        data2.value[2].value3=Math.round(syb.v9*100);
        console.log(data2.value)



        loadingArr[1]=false;
      })
      getDataFilter(left3Json).then(res=>{
        let dataObj= filterData({
           v1: "开始时间",
            v2:"结束时间",
            v3:"权责现金利润-实现",
            v4:"权责现金利润-预算",
            v5:"权责现金利润-预实比",
            v6:"事业部",
            v7:"预算",
            v8:"实现",
            v9:"预实比",
            v10:"周推进",
        },res)
        console.log(dataObj)
        data3.value[0].value1=numberFormat(dataObj[0].v4);
        data3.value[1].value1=numberFormat(dataObj[0].v3);
        data3.value[2].value1=Math.round(dataObj[0].v5*100)+'%';
        let tf=dataObj.find(e=>e.v6=="投发中心")
        let syb=dataObj.find(e=>e.v6=="物管事业部")
        let ztuij=numberFormat(parseFloat(tf.v10)+parseFloat(syb.v10));
        data3.value[1].tuijin=ztuij;

        data3.value[0].value2=numberFormat(tf.v7);
        data3.value[0].value3=numberFormat(syb.v7);
        data3.value[1].value2=numberFormat(tf.v8);
        data3.value[1].value3=numberFormat(syb.v8);
        data3.value[2].value2=numberFormat(tf.v9);
        data3.value[2].value3=numberFormat(syb.v9);
        console.log(data3.value)



        loadingArr[2]=false;
      })
  }, { immediate: true })


</script>

<style lang="less" scoped>
.left-container {
    width: 100%;
    height: 75vh; /* Changed to 20vh for better responsiveness */
    background: url('../../assets/ttyjkb/bg.png') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    display: flex;
    align-items: center;
    flex-direction: column;  /* Added to set the direction of flex items */
    .container-b{
        width: 100%;
        display: flex;
        flex-direction: column; 
        justify-content: space-between;
        // align-items: center;
        height: calc(100% - 5rem);

    }

}
.toast{
    position: fixed;
    z-index: 1;
    width: 100vw;
    height: 100vh;
    background: rgba(0,0,0,.4);
    top: 0;
    left:0;
    display: flex;
    justify-content: center;
    align-items: center;
    .toast-body{
        width: 786px;
        height: 523px;
        background: url(../../assets/ttyjkb/toast.svg) no-repeat;
        background-size: 100% 100%;
        position: relative;
        padding: 30px 44px;

        .text{
            color:#63D6FF;
                font-size: 24px;
                font-family: YouSheBiaoTiHei;
        }
        .close{
            position: absolute;
            right: 10px;
            top: 13px;
            width: 65px;
            height: 25px;
            cursor: pointer;
            // background: rgba(255,255,255,.5);

        }
        .table{
            margin-top: 10px;
            background: rgba(238, 241, 252, 0);

        }
        :deep(.table-header) {
                background: rgba(238, 241, 252, 0);
                color: #28BCF7;
                font-weight: bold;
                text-align: center;
                // border-color: rgba(238, 241, 252, 1);
                .ed-table__cell {
                  background: rgba(0, 0, 0, 0);
                }
            }
            :deep(.table-cell) {
                // border-color: rgba(238, 241, 252, 1);
                text-align: center;
                background: none !important;

            }
            :deep(.ed-table__row){
                background: none;
                color: white;
                &:hover{
                    background: none;

                }
                td{
                    &:nth-child(1){
                        color: rgb(255, 184, 0);
                    }
                }
            }
            :deep(.success-row){
                background: rgba(20, 137, 254, 0.1);
                &:hover{
                    background: rgba(20, 137, 254, 0.1);

                }
            }
    }
    .lende{
        display: flex;
        justify-content: right;
        color: white;
        font-size: 12px;
        gap: 10px;
        .item{
            display: flex;
            align-items: center;
            gap: 5px;
            cursor: pointer;
            .item-c{
                width: 8px;
                height: 8px;
                background: linear-gradient(117.03deg, rgba(0, 255, 246, 0.8) 42.746%,rgba(40, 190, 255, 0.8) 85.552%);
                border-radius: 50%;

            }
                 &:nth-child(2){
                    .item-c{
                                background: rgb(241, 204, 92);                }
                        }
        }
        .disbale{
            color: rgba(255,255,255,0.7)  !important;
            .item-c{
                                background: #ccc !important;     
                                       }
                        
         }
    }
}
</style>