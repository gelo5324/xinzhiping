<template>
        <div class="con">
          <Title text="现有货值-有风险资产统计"></Title>
          <div class="con-con">


            <div class="left" v-loading="loadingArr[0]">
                <div class="text-body">
                  <div class="text-con" v-for="(item,index) in textArray" :key="index">
                    <div class="textobj" v-if="tuijinArray[index]">
                      <div class="tj">
                        <div class="tuijin">0推进</div>
                        <div class="suoxuan">所选时间范围内暂无数据变化</div>
                      </div>
                 
                    </div>
                    <div class="textobj" v-else>
                    <div class="text-top" @click="showHandler(index+1)">{{ formatNumber(item.value)}}<span>万元</span></div>
                    <div class="text-name">{{ item.name }}</div>

                    <div class="text-bot">
                         <div class="text" v-for="(x,i) in item.data" :key="i">
                          <div class="value"  @click="showHandler(index+1,i+1,x.name)">{{ formatNumber(x.value)}}<span>{{x.desc}}</span></div>
                          <!-- <div class="num"></div> -->

                          <div class="name">{{ x.name }}（{{ (x.num)}}）<span>{{item.numDesc}}</span></div>
                        </div>
                    </div>
                  </div>
                </div>
                </div>
            </div>
            <div class="right" v-loading="loadingArr[0]" >
                 <div class="top">
                  <div class="item" v-for="(item,index) in rightObj" :key="index" @click="topClick(item)" >
                        <span :style="{background:item.selected?item.itemStyle.color:'rgba(150,150,150)'}"></span>
                        <div class="name" :style="{color:item.selected?'rgba(100,100,100)':'rgba(150,150,150)'}">{{item.name}}</div>
                    </div>
                 </div>
                 <div class="chart" ref="chartRef1"></div>
            </div>
        </div>
        <tableCustom :tableObj="tableObj" v-if="showTable" @closeHandler="closeHandler"></tableCustom>

      </div>

</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import ItemTop from "./itemTop.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,formatDate} from '../../utils'
import three1Test  from "../../json/gdzcdtfx/three1.json";
import filterTest  from "../../json/gdzcdtfx/filter.json";
import three1Online  from "../../json/gdzcdtfx/online/three1.json";
import filterOnline  from "../../json/gdzcdtfx/online/filter.json";
import { isMobile} from '@/utils/utils'
import tableCustom from "./tableCustom.vue"

import threeT1 from '../../json/gdzcdtfx/threeT1.json'
import threeT2 from '../../json/gdzcdtfx/threeT2.json'
import threeT3 from '../../json/gdzcdtfx/threeT3.json'
import threeT4 from '../../json/gdzcdtfx/threeT4.json'

import router from '@/router'
let three1=router.currentRoute.value.params.uuid=='uQ8psM8I'?three1Online:three1Test
let filter=router.currentRoute.value.params.uuid=='uQ8psM8I'?filterOnline:filterTest

const props=defineProps({
    date:Object
})
const tableObj=reactive({})

const showTable=ref(false)
const closeHandler=()=>{
  showTable.value=false
}
const showHandler=(index,index2,name)=>{

  threeT1.chartExtRequest.filter[0].value=[dataFind[0]];
  threeT1.chartExtRequest.filter[1].value=[dataFind[1]];

  threeT2.chartExtRequest.filter[0].value=[dataFind[0]];
  threeT2.chartExtRequest.filter[1].value=[dataFind[1]];
  threeT2.chartExtRequest.filter[2].value=[name];

  threeT3.chartExtRequest.filter[0].value=[dataFind[0]];
  threeT3.chartExtRequest.filter[1].value=[dataFind[1]];


  threeT4.chartExtRequest.filter[0].value=[dataFind[0]];
  threeT4.chartExtRequest.filter[1].value=[dataFind[1]];
  threeT4.chartExtRequest.filter[2].value=[name];

  tableObj.loading=true;
  tableObj.list=[]

  tableObj.header=[
                {key:'userName',name:"项目"},
                {key:'houseName',name:"增长趋势"},
                {key:'labelList',name:"资产数量"},
                {key:'sf',name:"工抵金额（万元）"},

            ]

  if(index==1){

    if(!index2){

            tableObj.title="风险资产"
            getDataFilter(threeT1).then(res=>{

        let  list=filterData({

            userName:"项目名",

            houseName:"趋势",
            labelList:"数量",
            sf:"金额",
          },res)
          list.forEach(e=>{
            // e.labelList=Math.round(e.labelList)
            // e.sf=Math.round(e.sf/10000)
          })
          tableObj.list=list
          tableObj.loading=false;

        })
    }else{
      tableObj.title=name

      getDataFilter(threeT2).then(res=>{

      let  list=filterData({

          userName:"项目名",

          houseName:"趋势",
          labelList:"数量",
          sf:"金额",
        },res)
        list.forEach(e=>{
          // e.labelList=Math.round(e.labelList)
          // e.sf=Math.round(e.sf/10000)
        })
        tableObj.list=list
        tableObj.loading=false;
      })
    }
     



  }else if(index==2){

               if(!index2){

            tableObj.title="置换补齐资产"
            getDataFilter(threeT3).then(res=>{

        let  list=filterData({

            userName:"项目名",

            houseName:"趋势",
            labelList:"数量",
            sf:"金额",
          },res)
          list.forEach(e=>{
            // e.labelList=Math.round(e.labelList)
            // e.sf=Math.round(e.sf/10000)
          })
          tableObj.list=list
          tableObj.loading=false;

        })
    }else{
      tableObj.title=name

      getDataFilter(threeT4).then(res=>{

      let  list=filterData({

          userName:"项目名",

          houseName:"趋势",
          labelList:"数量",
          sf:"金额",
        },res)
        list.forEach(e=>{
          // e.labelList=Math.round(e.labelList)
          // e.sf=Math.round(e.sf/10000)
        })
        tableObj.list=list
        tableObj.loading=false;
      })
    }
  }
  showTable.value=true
}

const textArray=reactive([
  {name:"风险资产",value:"0",data:[
    {name:"未交付",value:"0",desc:"万元",num:"0",numDesc:"个"},
    {name:"被查封",value:"0",desc:"万元",num:"0",numDesc:"个"},
    {name:"被抵押",value:"0",desc:"万元",num:"0",numDesc:"个"},
    {name:"不存在",value:"0",desc:"万元",num:"0",numDesc:"个"},
    {name:"被盗卖",value:"0",desc:"万元",num:"0",numDesc:"个"},
    {name:"有瑕疵",value:"0",desc:"万元",num:"0",numDesc:"个"},
  ]},
  {name:"置换补齐资产",value:"0",data:[
  {name:"车位",value:"0",desc:"万元",num:"0",numDesc:"个"},
  {name:"储藏室",value:"0",desc:"万元",num:"0",numDesc:"个"},
  {name:"公寓",value:"0",desc:"万元",num:"0",numDesc:"个"},

  ]}
])
const tuijinArray=reactive([true,true])

const rightObj=reactive([
{name:"有风险",value:0,itemStyle:{ color:"rgba(64, 144, 247, 1)"},selected:true},
{name:"置换补齐-待置换",value:0,itemStyle:{ color:"rgba(224, 101, 75, 1)" },selected:true},
{name:"置换补齐-沟通中",value:0,itemStyle:{color:"rgba(255, 253, 84, 1)"},selected:true},
{name:"置换补齐-已完成",value:0,itemStyle:{color:"rgba(0, 224, 135, 1)"},selected:true},


])
const loadingArr=reactive([true,true,true])
const topClick=(item)=>{
  item.selected=!item.selected;
  updataChart1()
}
let isonMounted=false;
const getOnMounted=async ()=>{
   await new Promise((resolve=>{
   let sss= setInterval(()=>{
    if(isonMounted){
      resolve()
    }
    },100)
   }))
}
let dataObj;
let objTotal={};
let dataFind;

watch(()=>props.date,async (find)=>{
    console.log("one",find)
    loadingArr.forEach((e,index)=>loadingArr[index]=true)
    await getOnMounted()


    if(find[0]){
      filter[0].value=[find[0],find[0]]
      filter[1].value=[find[1],find[1]]
      dataFind=[formatDate(new Date(find[0])),formatDate(new Date(find[1]))];

    }else{
      filter[0].value=[new Date("1990-01-01").getTime(),new Date("1990-01-01").getTime()]
      filter[1].value=[new Date("2990-01-01").getTime(),new Date("2990-01-01").getTime()]
      dataFind=['1990-01-01','2990-01-01'];

    }
    three1.chartExtRequest.filter=filter;


    getDataFilter(three1).then(res=>{
      dataObj=filterData({
        v1:"风险资产",
        v2:"置换补齐资产",
        v3:"置换补齐资产数量",
        v4:"未交付金额",
        v5:"未交付数量",
        v6:"被查封金额",
        v7:"被抵押金额",
        v8:"被抵押数量",
        v9:"不存在金额",
        v10:"不存在数量",
        v11:"被盗卖金额",
        v12:"被盗卖数量",
        v13:"有瑕疵金额",
        v14:"有瑕疵数量",
        v15:"被查封数量",
        v16:"资产类型",

    v17:"置换补齐-待置换",
    v18:"置换补齐-待置换-数量",
    v19:"置换补齐-沟通中",
    v20:"置换补齐-沟通中-数量",
    v21:"置换补齐-已完成",
    v22:"置换补齐-已完成-数量",

    v23:"未交付-增加",
    v24:"未交付-增加-数量",
    v25:"未交付-减少",
    v26:"未交付-减少-数量",
    v27:"被查封-增加",
    v28:"被查封-增加-数量",
    v29:"被查封-减少",
    v30:"被查封-减少-数量",
    v31:"被抵押-增加",
    v32:"被抵押-增加-数量",
    v33:"被抵押-减少",
    v34:"被抵押-减少-数量",
    v35:"不存在-增加",
    v36:"不存在-增加-数量",
    v37:"不存在-减少",
    v38:"不存在-减少-数量",
    v39:"被盗卖-增加",
    v40:"被盗卖-增加-数量",
    v41:"被盗卖-减少",
    v42:"被盗卖-减少-数量",

    v43:"未交付-带置换-总计",
    v44:"未交付-带置换-总计-数量",
    v45:"未交付-沟通中-总计",
    v46:"未交付-沟通中-总计-数量",
    v47:"未交付-已完成-总计",
    v48:"未交付-已完成-总计-数量",
    v49:"未交付-带置换-增加",
    v50:"未交付-带置换-增加-数量",
    v51:"未交付-带置换-减少",
    v52:"未交付-带置换-减少-数量",
    v53:"未交付-沟通中-增加",
    v54:"未交付-沟通中-增加-数量",
    v55:"未交付-沟通中-减少",
    v56:"未交付-沟通中-减少-数量",
    v57:"未交付-已完成-增加",
    v58:"未交付-已完成-增加-数量",
    v59:"未交付-已完成-减少",
    v60:"未交付-已完成-减少-数量",

    v61:"被抵押-带置换-总计",
    v62:"被抵押-带置换-总计-数量",
    v63:"被抵押-沟通中-总计",
    v64:"被抵押-沟通中-总计-数量",
    v65:"被抵押-已完成-总计",
    v66:"被抵押-已完成-总计-数量",
    v67:"被抵押-带置换-增加",
    v68:"被抵押-带置换-增加-数量",
    v69:"被抵押-带置换-减少",
    v70:"被抵押-带置换-减少-数量",
    v71:"被抵押-沟通中-增加",
    v72:"被抵押-沟通中-增加-数量",
    v73:"被抵押-沟通中-减少",
    v74:"被抵押-沟通中-减少-数量",
    v75:"被抵押-已完成-增加",
    v76:"被抵押-已完成-增加-数量",
    v77:"被抵押-已完成-减少",
    v78:"被抵押-已完成-减少-数量",

    v79:"被盗卖-带置换-总计",
    v80:"被盗卖-带置换-总计-数量",
    v81:"被盗卖-沟通中-总计",
    v82:"被盗卖-沟通中-总计-数量",
    v83:"被盗卖-已完成-总计",
    v84:"被盗卖-已完成-总计-数量",
    v85:"被盗卖-带置换-增加",
    v86:"被盗卖-带置换-增加-数量",
    v87:"被盗卖-带置换-减少",
    v88:"被盗卖-带置换-减少-数量",
    v89:"被盗卖-沟通中-增加",
    v90:"被盗卖-沟通中-增加-数量",
    v91:"被盗卖-沟通中-减少",
    v92:"被盗卖-沟通中-减少-数量",
    v93:"被盗卖-已完成-增加",
    v94:"被盗卖-已完成-增加-数量",
    v95:"被盗卖-已完成-减少",
    v96:"被盗卖-已完成-减少-数量",

    v97:"有瑕疵-带置换-总计",
    v98:"有瑕疵-带置换-总计-数量",
    v99:"有瑕疵-沟通中-总计",
    v100:"有瑕疵-沟通中-总计-数量",
    v101:"有瑕疵-已完成-总计",
    v102:"有瑕疵-已完成-总计-数量",
    v103:"有瑕疵-带置换-增加",
    v104:"有瑕疵-带置换-增加-数量",
    v105:"有瑕疵-带置换-减少",
    v106:"有瑕疵-带置换-减少-数量",
    v107:"有瑕疵-沟通中-增加",
    v108:"有瑕疵-沟通中-增加-数量",
    v109:"有瑕疵-沟通中-减少",
    v110:"有瑕疵-沟通中-减少-数量",
    v111:"有瑕疵-已完成-增加",
    v112:"有瑕疵-已完成-增加-数量",
    v113:"有瑕疵-已完成-减少",
    v114:"有瑕疵-已完成-减少-数量",

    v115:"被查封-带置换-总计",
    v116:"被查封-带置换-总计-数量",
    v117:"被查封-沟通中-总计",
    v118:"被查封-沟通中-总计-数量",
    v119:"被查封-已完成-总计",
    v120:"被查封-已完成-总计-数量",
    v121:"被查封-带置换-增加",
    v122:"被查封-带置换-增加-数量",
    v123:"被查封-带置换-减少",
    v124:"被查封-带置换-减少-数量",
    v125:"被查封-沟通中-增加",
    v126:"被查封-沟通中-增加-数量",
    v127:"被查封-沟通中-减少",
    v128:"被查封-沟通中-减少-数量",
    v129:"被查封-已完成-增加",
    v130:"被查封-已完成-增加-数量",
    v131:"被查封-已完成-减少",
    v132:"被查封-已完成-减少-数量",

    v133:"不存在-带置换-总计",
    v134:"不存在-带置换-总计-数量",
    v135:"不存在-沟通中-总计",
    v136:"不存在-沟通中-总计-数量",
    v137:"不存在-已完成-总计",
    v138:"不存在-已完成-总计-数量",
    v139:"不存在-带置换-增加",
    v140:"不存在-带置换-增加-数量",
    v141:"不存在-带置换-减少",
    v142:"不存在-带置换-减少-数量",
    v143:"不存在-沟通中-增加",
    v144:"不存在-沟通中-增加-数量",
    v145:"不存在-沟通中-减少",
    v146:"不存在-沟通中-减少-数量",
    v147:"不存在-已完成-增加",
    v148:"不存在-已完成-增加-数量",
    v149:"不存在-已完成-减少",
    v150:"不存在-已完成-减少-数量",

    v151:"有瑕疵-增加",
    v152:"有瑕疵-增加-数量",
    v153:"有瑕疵-减少",
    v154:"有瑕疵-减少-数量"

    },res)
console.log(dataObj)
for(let i=1;i<156;i++){
  objTotal['v'+i]=0;
}
dataObj.forEach(e=>{
  for (const key in e) {
    objTotal[key]+=parseFloat(e[key])
  }
})
console.log(objTotal)

textArray[0].value=formatNumber(Math.round(objTotal.v1/10000))
textArray[0].data[0].value=formatNumber(Math.round(objTotal.v4/10000))
textArray[0].data[0].num=objTotal.v5
textArray[0].data[1].value=formatNumber(Math.round(objTotal.v6/10000))
textArray[0].data[1].num=objTotal.v15
textArray[0].data[2].value=formatNumber(Math.round(objTotal.v7/10000))
textArray[0].data[2].num=objTotal.v8
textArray[0].data[3].value=formatNumber(Math.round(objTotal.v9/10000))
textArray[0].data[3].num=objTotal.v10
textArray[0].data[4].value=formatNumber(Math.round(objTotal.v11/10000))
textArray[0].data[4].num=objTotal.v12
textArray[0].data[5].value=formatNumber(Math.round(objTotal.v13/10000))
textArray[0].data[5].num=objTotal.v14

tuijinArray[0]=!parseFloat(textArray[0].value)
&&!parseFloat(textArray[0].data[0].value)
&&!parseFloat(textArray[0].data[0].num)
&&!parseFloat(textArray[0].data[1].value)
&&!parseFloat(textArray[0].data[1].num)
&&!parseFloat(textArray[0].data[2].value)
&&!parseFloat(textArray[0].data[2].num)
&&!parseFloat(textArray[0].data[3].value)
&&!parseFloat(textArray[0].data[3].num)
&&!parseFloat(textArray[0].data[4].value)
&&!parseFloat(textArray[0].data[4].num)
&&!parseFloat(textArray[0].data[5].value)
&&!parseFloat(textArray[0].data[5].num)

textArray[1].value=formatNumber(Math.round(objTotal.v2/10000))

if(dataObj.length){
  textArray[1].data=[]

dataObj.forEach(e=>{
  let obj={name:e.v16.split('/')[1],value:formatNumber(Math.round(e.v2/10000)),desc:"万元",num:parseInt(e.v3),numDesc:"个"}
  textArray[1].data.push(obj)
})
tuijinArray[1]=!parseFloat(textArray[1].value)

textArray[1].data.forEach(e=>{
   if(!parseFloat(e.value)||!parseFloat(e.num)){
    tuijinArray[1]=false
   }
})

}else{
  textArray[1].data=[ {name:"车位",value:"0",desc:"万元",num:"0",numDesc:"个"},
  {name:"储藏室",value:"0",desc:"万元",num:"0",numDesc:"个"},
  {name:"公寓",value:"0",desc:"万元",num:"0",numDesc:"个"},]
  tuijinArray[1]=true;
}







updataChart1()
      loadingArr[0]=false;
   })
     
  },{immediate:true})
  const chartRef1=ref(null);

let myChart,myChart2,myChart3,myChart4;

const t=(num)=>{
  return Math.round(num/10000)
}
const updataChart1=()=>{
  const toolData=[
    [
      [objTotal.v23,objTotal.v24,objTotal.v25,objTotal.v26],
      [objTotal.v49,objTotal.v50,objTotal.v51,objTotal.v52],
      [objTotal.v53,objTotal.v54,objTotal.v55,objTotal.v56],
      [objTotal.v57,objTotal.v58,objTotal.v59,objTotal.v60],
    ],
    [
      [objTotal.v31,objTotal.v32,objTotal.v33,objTotal.v34],
      [objTotal.v67,objTotal.v68,objTotal.v69,objTotal.v70],
      [objTotal.v71,objTotal.v72,objTotal.v73,objTotal.v74],
      [objTotal.v75,objTotal.v76,objTotal.v77,objTotal.v78],
    ],
    [
      [objTotal.v39,objTotal.v40,objTotal.v41,objTotal.v42],
      [objTotal.v67,objTotal.v68,objTotal.v69,objTotal.v70],
      [objTotal.v71,objTotal.v72,objTotal.v73,objTotal.v74],
      [objTotal.v75,objTotal.v76,objTotal.v77,objTotal.v78],
    ],
    [
      [objTotal.v151,objTotal.v152,objTotal.v153,objTotal.v154],
      [objTotal.v103,objTotal.v104,objTotal.v105,objTotal.v106],
      [objTotal.v107,objTotal.v108,objTotal.v109,objTotal.v110],
      [objTotal.v111,objTotal.v112,objTotal.v113,objTotal.v114],
    ],
    [
      [objTotal.v27,objTotal.v28,objTotal.v29,objTotal.v30],
      [objTotal.v121,objTotal.v122,objTotal.v123,objTotal.v124],
      [objTotal.v125,objTotal.v126,objTotal.v127,objTotal.v128],
      [objTotal.v129,objTotal.v130,objTotal.v131,objTotal.v132],
    ],
    [
      [objTotal.v35,objTotal.v36,objTotal.v37,objTotal.v38],
      [objTotal.v139,objTotal.v140,objTotal.v141,objTotal.v142],
      [objTotal.v143,objTotal.v144,objTotal.v145,objTotal.v146],
      [objTotal.v147,objTotal.v148,objTotal.v149,objTotal.v150],
    ],
  ]

  let data1=[objTotal.v5,objTotal.v8,objTotal.v12,objTotal.v14,objTotal.v15,objTotal.v10].map(e=>{return {value:e}})
  let  data2=[objTotal.v44,objTotal.v62,objTotal.v80,objTotal.v98,objTotal.v116,objTotal.v134].map(e=>{return {value:e}})
  let data3=[objTotal.v46,objTotal.v64,objTotal.v82,objTotal.v100,objTotal.v118,objTotal.v136].map(e=>{return {value:e}})
  let data4=[objTotal.v48,objTotal.v66,objTotal.v84,objTotal.v102,objTotal.v120,objTotal.v138].map(e=>{return {value:e}})

  const option = {
    grid: {
      left: '5%', // 图表距离容器左边界的距离
      right: '5%', // 图表距离容器右边界的距离
      top: '20%', // 图表距离容器上边界的距离
      bottom: '5%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(18, 155, 255, 1)'],
    tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'shadow'
    },
    formatter:function(params){
      console.log(params)
      let str=params[0].axisValue+"<br>"
      params.forEach((e,index)=>{
        if(e.seriesType!='line'){
          str+=e.marker+e.seriesName+"：总计"+e.data.value2+"个      <span style='text-align:right'>"+e.value+"万元"+`</span>   <span style='color:#fc5141'>增加${e.data.tips[1]}个, ${t(e.data.tips[0])}万元</span>  <span style='color:#3bf6c3'>减少${e.data.tips[3]}个, ${t(e.data.tips[2])}万元</span><br>`
       
        }

      })
    return str; // 返回图例名称和数值
    }
  },
    legend: {
      show: false,
      itemWidth: isMobile()?20:10, // 图例图标的宽度
      itemHeight:  isMobile()?20:10, // 图例图标的高度
      textStyle: {
        // color: '#fff',
        fontSize:  isMobile()?20:10
      },
    },
    xAxis: [
      {
        type: 'category',
        data:["未交付","被抵押","被盗卖","有瑕疵","被查封","不存在"],
        axisPointer: {
          type: 'shadow'
        },
        axisLabel:{
     color: 'rgba(0, 23, 58, 1)'
    },
    axisLine:{
      show:true,
      lineStyle:{
        color:"rgba(108, 115, 130, .5)"
      }
    },
        axisTick: {
          show: false
        },
        splitLine: {}
      }
    ],
    yAxis: [
      {
        name: '单位：万元',
        type: 'value',
        axisLine:{
      show:true,
      lineStyle:{
        color:"rgba(108, 115, 130, .5)"
      }
    },
    splitLine:{
      show:true,
      lineStyle:{
        type: "dashed", // 设置为虚线
        color:"rgba(108, 115, 130, .5)"
      }
    }
      },
      {
        name: '单位：个',

        type: 'value',
        axisLabel: {
          fontSize: isMobile()?24:12,

        },
        axisLine:{
      show:true,
      lineStyle:{
        color:"rgba(108, 115, 130, .5)"
      }
    },
    splitLine:{
      show:false,
      lineStyle:{
        type: "dashed", // 设置为虚线
        color:"rgba(108, 115, 130, .5)"
      }
    }
      },
    ],
    series: [
    rightObj[0].selected?{
        name:"有风险",
        type: 'bar',
        data:[t(objTotal.v4),t(objTotal.v7),t(objTotal.v11),t(objTotal.v13),t(objTotal.v6),t(objTotal.v9)].map((e,index)=>{return {value:e,value2:data1[index].value,tips:toolData[index][0]}}),
        itemStyle: {
          color:rightObj[0].itemStyle.color

        },
        barWidth: 18,
        barGap: '50%'
      }:null,
      rightObj[1].selected?{
        name:"待置换",
        type: 'bar',
        stack:"value",
        data:[t(objTotal.v43),t(objTotal.v61),t(objTotal.v79),t(objTotal.v97),t(objTotal.v115),t(objTotal.v133)].map((e,index)=>{return {value:e,value2:data2[index].value,tips:toolData[index][1]}}),
        itemStyle: {
          color:rightObj[1].itemStyle.color
        },
        barWidth: 18,
        barGap: '50%'
      }:null,
      rightObj[2].selected?{
        name:"沟通中",
        type: 'bar',
        stack:"value",
        data:[t(objTotal.v45),t(objTotal.v63),t(objTotal.v81),t(objTotal.v99),t(objTotal.v117),t(objTotal.v135)].map((e,index)=>{return {value:e,value2:data3[index].value,tips:toolData[index][2]}}),
        itemStyle: {
          color:rightObj[2].itemStyle.color
        },
        barWidth: 18,
        barGap: '50%'
      }:null,
      rightObj[3].selected?{
        name:"已完成",
        type: 'bar',
        stack:"value",
        data:[t(objTotal.v47),t(objTotal.v65),t(objTotal.v83),t(objTotal.v101),t(objTotal.v119),t(objTotal.v139)].map((e,index)=>{return {value:e,value2:data4[index].value,tips:toolData[index][3]}}),
        itemStyle: {
          color:rightObj[3].itemStyle.color
        },
        barWidth: 18,
        barGap: '50%'
      }:null,
      rightObj[0].selected?{
      name: '有风险数量',
      type: 'line',
      yAxisIndex: 1,
      data:data1,
      itemStyle:{
        color:rightObj[0].itemStyle.color
      },
      
    }:null,
    rightObj[1].selected?{
      name: '置换补齐-待置换数量',
      type: 'line',
      yAxisIndex: 1,
      data:data2,

      itemStyle:{
        color:rightObj[1].itemStyle.color
      },
      
    }:null,
    rightObj[2].selected?{
      name: '置换补齐-沟通中数量',
      type: 'line',
      yAxisIndex: 1,
      data:data3,
      itemStyle:{
        color:rightObj[2].itemStyle.color
      },
      
    }:null,
    rightObj[3].selected? {
      name: '置换补齐-已完成数量',
      type: 'line',
      yAxisIndex: 1,
      data:data4,

      itemStyle:{
        color:rightObj[3].itemStyle.color
      },
      
    }:null,

  

 
   
    ]
  }
  myChart.clear()
  myChart.setOption(option)

}


onMounted(async () => {
 
 myChart = echarts.init(chartRef1.value)



window.addEventListener('resize', () => {
  myChart.resize()

})
isonMounted=true
})


</script>
<style lang="less" scoped>
.con{
    display: flex;
    flex-direction: column;

    .tj{
      width: 100%;
      height: 100%;
      background: #f3f3f3;
      display: flex;
      flex-direction: column;
      align-items: center;
      padding: 5rem;
      border-radius: 1rem;
      .tuijin{
        font-size: 3rem;
        font-weight: bold;
      }
    }

    .con-con{
      display: flex;
      gap: 2rem;
      height:   22vh;

    }
    .left{
        width: calc(100vw - 9rem);
        height:   22vh;
        // background: red;
        // background: url('../../assets/xdd/itemBg.svg') no-repeat;
        background-size: 100% 100%;
        position: relative;
        .text-body{
          font-size: 1.6rem;
           display: flex;
           height:   22vh;
           align-items: center;
           gap: 2rem;

           span{
            font-size: 1.2rem;

           }
           .textobj{
            display: flex;
            align-items: center;
            justify-content: center;
            flex-direction: column;

           }
           .text-con{
            background: white;
            display: flex;
            flex-direction: column;
            width: 50%;
            // padding: 3rem 5rem;
            height:   22vh;   
              align-items: center;
            justify-content: center;
            padding: 0 2rem;
  
            &:nth-child(2){
              width: 50%;

            }
            .text-top{
        
              color:rgba(0, 23, 58, 1);
              font-size: 4.8rem;
              font-family: Bebas Neue;
              cursor: pointer;
              span{
                font-size: 1.2rem;
                color: rgba(196, 204, 206, 1);
                margin-left: .5rem;
                font-family: PingFang SC;
              }

            }
            .text-name{
              color:rgba(0, 23, 58, 1);
              font-size: 1.4rem;

            }
            .text-bot{
              // margin-top: 3rem;
              display: grid;
              align-items: center;
              padding: 1rem 3rem;
              flex-wrap: wrap;
              // justify-content: space-between;
              min-width: 42.5rem;
             column-gap: 1vw;
             grid-template-columns: repeat(3, 1fr);
              // height: 10rem; 
              border-radius:1rem;
              background:rgba(243, 243, 243, 1) ;
              .text{
                text-align: center;
                flex-shrink: 0;
                .value{
                  font-family: Bebas Neue;
                  color:rgba(0, 23, 58, 1);
                  font-size: 2.4rem;
                 white-space: nowrap;
                 cursor: pointer;

                  span{
                    font-size: 1.2rem;
                    color: rgba(196, 204, 206, 1);
                    margin-left: .5rem;
                    font-family: PingFang SC;
                  }
                }
                .name{
                  font-size: 1rem;
                }
                .color{
                  color:rgba(251, 87, 41, 1);

                }
              }


            }


           }

        }     
 
    
     
    }
    .right{
      width: calc(100vw - 9rem);
      background: white;
      position: relative;

      color: white;
      display: flex;
      flex-direction: column;
      .top{
        font-size: 1.2rem;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-top: 2rem;
        color: rgba(150, 150, 156, 1);
        z-index: 1;

        .item{
          display: flex;
          align-items: center;
          margin-left: 1rem;
          cursor: pointer;

          span{
            width: 1rem;
            height: 1rem;
            border-radius: 50%;
            margin-right: .5rem;

          }
        }
      }
      .chart{
        width: 100%;
        height:   22vh;
        position: absolute;
        top: 0;
       }

       .chart-body{
        display: flex;

       }

      }
    
}
</style>
