<template>
    <div class="con">
        <div class="left">
            <Title text="缴费统计" icon="icon_rzltj"  :dateData="dateData" @changeDate="changeDate1"></Title>
            <div class="fill"  v-loading="loadingArr[0]">
                <TopItem :obj="leftTopObj"></TopItem>
                <List :obj="leftList" style="height: 14vh;"></List>
            </div>
        </div>
        <div class="center">
            <Title text="客服走访分析" icon="icon_yyrhfx" :dateData="dateData" @changeDate="changeDate2"></Title>
            <div class="fill"  v-loading="loadingArr[1]">
                <TopItem :obj="centerTopObj"></TopItem>
                <List :obj="centerList" style="height: 14vh;"></List>
            </div>

        </div>
        <div class="right">
            <Title text="社区活动分析" icon="icon_yyrhfx" :dateData="dateData" @changeDate="changeDate3"></Title>
            <div class="fill"  v-loading="loadingArr[2]">
                <TopItem :obj="rightTopObj"></TopItem>
                <el-radio-group v-model="select" @change="selectChange" class="radio">
                        <el-radio  label="llcs">浏览量</el-radio>
                        <el-radio  label="bmcs">报名次数</el-radio>
                        <el-radio  label="qdcs">签到次数</el-radio>
                    </el-radio-group> 
                    <div class="chart" ref="chartRef1"></div>
            </div>

        </div>
    </div>
</template>
<script setup>
import Title from './title.vue'
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import * as echarts from 'echarts';
import {filterData,formatNumber,formatNumber2,getDateCurrentSub} from '../../utils'
import { getDataFilter } from '@/api/chart'
import List from './list.vue'
import TopItem from './topItem.vue'
import three1  from "../../json/xyj/three1.json";
import three2  from "../../json/xyj/three2.json";
import three3  from "../../json/xyj/three3.json";
import three4  from "../../json/xyj/three4.json";
import three5  from "../../json/xyj/three5.json";
import three6  from "../../json/xyj/three6.json";
import three7  from "../../json/xyj/three7.json";

const loadingArr=reactive([true,true,true,true])

const prop = defineProps({
    dateData:Array,
})
const date1=ref("日")
const date2=ref("日")
const date3=ref("日")
const changeDate1=(e)=>{
    date1.value=e;
    console.log(e)
    getData1()
}
const changeDate2=(e)=>{
    date2.value=e;
    console.log(e)
    getData2()
}
const changeDate3=(e)=>{
    date3.value=e;
    console.log(e)
    getData3()
}
const select=ref("llcs")

const selectChange=(e)=>{
  updataChart1()
}
const leftTopObj=reactive(
    [
        {name:"总金额(万元)",value:"0",num:0},
    ],
)
let leftList=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'jfje',name:"缴费金额(元)"},
        {key:'hb',name:"环比"},
    ],
    hbIndex:2,
    suffixKey:['hb'],
    suffix:"%",
    // list:[
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},

    // ]
   }
)

const centerTopObj=reactive(
    [
        {name:"走访户数(户)",value:"--",num:0},
        {name:"评价次数(次)",value:"--",num:0},
        {name:"满意度(%)",value:"--",num:0},
    ],
)
let centerList=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'myd',name:"满意度"},
        {key:'hb',name:"环比"},
    ],
    suffixKey:['hb'],
    suffix:"%",
    hbIndex:2,
    // list:[
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"-11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10",hb:"11"},

    // ]
   }
)
let rightTopObj=reactive([
        {name:"累计活动",value:"0"},
        {name:"报名次数",value:"0",num:0},
        {name:"签到次数",value:"0",num:0},
    ])
    const updataChart1=()=>{

    const option = {
    grid: {
      left: '0%', // 图表距离容器左边界的距离
      right: '0%', // 图表距离容器右边界的距离
      top: '15%', // 图表距离容器上边界的距离
      bottom: '0%', // 图表距离容器下边界的距离
      containLabel: true // 是否包含坐标轴的刻度标签
    },
    color: ['rgba(18, 155, 255, 1)'],
    // tooltip: {
    //   trigger: 'axis',
    //   axisPointer: {
    //     type: 'cross',
    //     crossStyle: {
    //       color: '#999'
    //     }
    //   }
    // },
    legend: {
      show: false,
    },
    xAxis: [
      {
        type: 'category',
        data:data3List.map(e=>{
          let s=e.date.split("-")
          if(s[2]){
            return s[1]+"."+s[2]
          }else{
            if(  date3.value=='周'){
              return e.date+"周"
            }else{
              return e.date

            }

          }
        }),
        axisPointer: {
          type: 'shadow'
        },
        axisLabel: {
          color: 'rgba(67, 150, 210, 1)'
        },
        axisLine: {
            lineStyle: {
            // type: 'dashed', // 设置为虚线
            color: 'rgba(49, 151, 246, .5)'
          },
          show: true
        },
        axisTick: {
          show: false
        },
        splitLine: {}
      }
    ],
    yAxis: [
      {
        type: 'value',
        axisLabel: {
          color: 'rgba(67, 150, 210, 1)'
        },
        axisLine: {
          lineStyle: {
            // type: 'dashed', // 设置为虚线
            color: 'rgba(49, 151, 246, .5)'
          },
          show: true
        },
        splitLine: {
          show: false,
          lineStyle: {
            type: 'dashed', // 设置为虚线
            color: 'rgba(255,255,255,0.2)'
          }
        }
      },
    ],
    series: [
      {
        name: '实收金额(元)',
        type: 'bar',
        data:data3List.map(e=>e[select.value]),
        label: {
          show: true,
          position: 'top',
          color: 'rgba(67, 150, 210, 1)',
        },
        itemStyle: {
        normal: {
          color: new echarts.graphic.LinearGradient(
            0, 0, 0, 1, // 渐变方向，从上到下
            [
              { offset: 0, color: 'rgba(18, 155, 255, 1)' }, // 0% 处的颜色
              { offset: 1, color: 'rgba(18, 70, 255, 1)' } // 100% 处的颜色
            ]
          )
        }
        },
        barWidth: 18,
        barGap: '50%'
      }
    ]
  }
  myChart.setOption(option)

}

const getData1=()=>{
    loadingArr[0]=true
    const find=prop.dateData.find(e=>e.v3==date1.value)

    const allReqMap={
    projectName:'all',
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
    year:new Date().getFullYear().toString(),
  };
   const allReq=[three1,three2]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })

    getDataFilter(three1).then(async res=>{
        console.log(res)
        let dataObj= filterData({
            zje :"总金额",
            tqzje:"同期总金额",
            hbqk:"环比情况",
            hbl:"环比率",
          },res)[0];
          leftTopObj[0].value=Number(dataObj.zje).toFixed(2)
          leftTopObj[0].num=Math.round(dataObj.hbl*100)

          getDataFilter(three2).then(async res=>{
            let list = filterData({
               xmmc: "项目名称",
                jfje:"缴费金额(元)",
                tqxmm:"同期项目名",
                tqjfje:"同期缴费金额(元)",
                hb:"环比"

          },res)
          list.sort((a,b)=>b.jfje-a.jfje)
          list.forEach(a=>{
            a.jfje=Math.round(a.jfje)
            a.hb=Math.round(a.hb*100)
          })
          leftList.list=list
            loadingArr[0]=false

          })
    })
}
const getData2=()=>{
    loadingArr[1]=true
    const find=prop.dateData.find(e=>e.v3==date2.value)
    const allReqMap={
    projectName:'all',
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
    year:new Date().getFullYear().toString(),
  };
   const allReq=[three3,three4]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })

    getDataFilter(three3).then(async res=>{
        console.log(res)
        let dataObj= filterData({     
          fwzt:"服务评价(整体)-满意度",
          fwlh: "服务评价(绿化)-满意度",
          fwbj:"服务评价(保洁)-满意度",
          fwwx: "服务评价(维修)-满意度",
          fwaq:"服务评价(安全)-满意度",
          fwzthb:"服务评价(整体)-环比",
          fwlhhb:"服务评价(绿化)-环比",
          fwbjhb:"服务评价(保洁)-环比",
          fwwxhb:"服务评价(维修)-环比",
          fwaqhb:"服务评价(安全)-环比"
          },res)[0];
          console.log(dataObj)

          const list=[
            {xmmc:"服务评价(整体)",myd:dataObj.fwzt,hb:dataObj.fwzthb},
            {xmmc:"服务评价(绿化)",myd:dataObj.fwlh,hb:dataObj.fwlhhb},
            {xmmc:"服务评价(保洁)",myd:dataObj.fwbj,hb:dataObj.fwbjhb},
            {xmmc:"服务评价(维修)",myd:dataObj.fwwx,hb:dataObj.fwwxhb},
            {xmmc:"服务评价(安全)",myd:dataObj.fwaq,hb:dataObj.fwaqhb},
          ]
          list.forEach(e=>{
            e.myd=!!Number(e.myd)?(e.myd*100+"%"):e.myd;
          })
          centerList.list=list
          getDataFilter(three4).then(async res=>{
            let dataObj= filterData({     
              
                zfhs:"走访户数",
                pjcs:"评价次数",
                myd:"满意度",
                totalCountLast:"totalCountLast",
                zfhshb:"走访户数-环比率",
                pjcshb:"评价次数-环比率",
                zfhshbqk:"走访户数-环比情况",
                pjcshbqk:"评价次数-环比情况",
                mydhb:"满意度-环比率",
                mydhbqk:"满意度-环比情况"

              },res)[0];
              console.log(dataObj)
              centerTopObj[0].value=Math.round(dataObj.zfhs)
              centerTopObj[0].num=Math.round(dataObj.zfhshb)
              centerTopObj[1].value=Math.round(dataObj.pjcs)
              centerTopObj[1].num=Math.round(dataObj.pjcshb)
              centerTopObj[2].value=dataObj.myd
              centerTopObj[2].num=Math.round(dataObj.mydhb)
              loadingArr[1]=false

          })
    })
}
let data3List;
const getData3=()=>{
    loadingArr[2]=true

    const find=prop.dateData.find(e=>e.v3==date3.value)
    const allReqMap={
    projectName:'all',
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
    year:new Date().getFullYear().toString(),
  };
   const allReq=[three5,three6,three7]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })

    getDataFilter(three5).then(async res=>{
        console.log(res)
        
        let dataObj= filterData({     
          act_num:"act_num",
          },res)[0];
          rightTopObj[0].value=dataObj.act_num


          getDataFilter(three6).then(async res=>{
              console.log(res)
              
              let dataObj= filterData({     
                  dateType:"dateType",
                  bmcs:"报名次数",
                  bmcshb:"报名次数-环比率",
                  qdcs:"签到次数",
                  bmcshbqk:"报名次数-环比情况",
                  qdcshb:"签到次数-环比率",
                  qdcshbqk:"签到次数-环比情况"
                },res)[0];

                rightTopObj[1].value=dataObj.bmcs
                rightTopObj[1].num=Math.round(dataObj.bmcshb*100)
                rightTopObj[2].value=dataObj.qdcs
                rightTopObj[2].num=Math.round(dataObj.qdcshb*100)
                getDataFilter(three7).then(async res=>{
      
                  data3List= filterData({     
                      date:"date1",
                      llcs:"浏览次数",
                      qdcs:"签到次数",
                      bmcs:"报名次数"
                  },res);
                     
console.log(data3List)
                  loadingArr[2]=false
                  await getOnMounted()
                  updataChart1()       
                })

          })
    })
}

const chartRef1=ref(null)
let myChart,myChart2,myChart3;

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
    gap: 2rem;
    .left,.center,.right{
        width: 32vw;
        // background: red;
        .fill{
            height: 23.3vh;
            padding: 1.6rem;
            padding-top: 0rem;
            background: linear-gradient(179.85deg, #143464 9.78%, rgba(16, 37, 70, 0.4) 99.87%);
        }

    }
    .chart{
        width: 100%;
        height: 12vh;
    }

    .radio{
        margin-top: 1rem;
        flex-shrink: 0;
        margin-right: .5rem;
        border: 1px solid rgba(49, 151, 246, 1);
        :deep(.ed-radio__label){
            color: rgba(49, 151, 246, 1);
            padding: 0 1.5rem;
            font-size: 1.4rem;
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            margin-right: 0;
            border-left: 1px solid rgba(49, 151, 246, 1);
            height: 2.4rem;
 
            &:first-child{
                border-left: 0px solid rgba(49, 251, 251, 1);

            }
        }
        :deep(.is-checked){
            background: rgba(49, 151, 246, 0.2);
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
        }
    }
    .select{
        margin-left: 1rem;
        color: white;
        :deep(.ed-input__wrapper){
            .ed-input__inner{
                color: white;
                // line-height: 1rem;
                padding: 0;
                margin: 0;
                height: 2.4rem;
                width: 7rem;
            }
            box-sizing: border-box;
            box-shadow:none !important;
            border: 1px solid rgba(49, 151, 246, 1);
            background:none;
            border-radius: 0;
            font-size: 1.4rem;
            padding: 0 .8rem;
            margin: 0;
        }
        
    }
}
</style>