<template>
        <div class="centerCon" :class="{isMobile:isMobile()}">
          <Title  text="数据统计"></Title>
          <div class="topbody" v-loading="loading1">

             <div class="top">
                <el-radio-group v-model="date" @change="changeDate" class="radio radioTop">
                        <el-radio  label="日">日</el-radio>
                        <el-radio label="周">周</el-radio>
                        <el-radio  label="月">月</el-radio>
                    </el-radio-group>   
                <div class="text"  v-loading="loading1">
                
                 <div class="textbody" v-for="(item,index) in topData" :key="index" >
                    <div class="textleft">
                        <div class="name" >{{ item.name }}</div>
                        <div class="num" :style="{color:item.hbxj>0?'rgba(251, 87, 41, 1)':'rgba(94, 255, 90, 1)'}">{{ item.dqsl }}</div>
                        <div class="textright" v-if="isMobile()">
                        <div class="shang">环比{{ item.hbxj>0?'上升':"下降" }}</div>
                        <div class="xia" v-if="item.hbxj>0">
                            <div class="arrow"></div>
                            <div class="bi">{{ Math.round(item.hbxj*100) }}%</div>
                        </div>
                        <div class="jiang" v-else>
                            <div class="arrow"></div>
                            <div class="bi">{{ Math.round(item.hbxj*100) }}%</div>
                        </div>
                    </div>
                    </div>
                    <div class="textright" v-if="!isMobile()">
                        <div class="shang">环比{{ item.hbxj>0?'上升':"下降" }}</div>
                        <div class="xia" v-if="item.hbxj>0">
                            <div class="arrow"></div>
                            <div class="bi">{{ Math.round(item.hbxj*100) }}%</div>
                        </div>
                        <div class="jiang" v-else>
                            <div class="arrow"></div>
                            <div class="bi">{{ Math.round(item.hbxj*100) }}%</div>
                        </div>
                    </div>
                 </div>
                </div>
                 <div class="bg" ></div>
             </div>
             <div class="imgtitle2"></div>
             <div class="chart" ref="chartRef">
                
             </div>
            </div>
            <Title  text="项目运营明细"></Title>
            <div class="list">
                <div class="list-header">
                    <el-radio-group v-model="yunying" @change="changeYunying" class="radio">
                        <el-radio  :label="0">自研（{{ totalNum.ziyan }}台）</el-radio>
                        <el-radio :label="1">联营PLUS（{{ totalNum.lyplus }}台）</el-radio>
                        <el-radio  :label="2">联营（{{ totalNum.ly }}台）</el-radio>
                    </el-radio-group>   

                    <el-select
                        v-model="select"
                        placeholder="全部"
                        size="small"
                        class="select"
                        @change="changeSelect"
                        >
                        <el-option
                            v-for="item in options"
                            :key="item.value"
                            :label="item.label"
                            :value="item.value"
                        />
                        </el-select>
                        <el-date-picker
                            v-model="daterange"
                            type="daterange"
                            start-placeholder="开始时间"
                            end-placeholder="结束时间"
                            size="small"
                            @change="daterangeChange"
                            class="daterange"
                        />
                </div>
                <div class="ul" >
                    <div class="li">序号</div>
                    <div class="li">项目</div>
                    <div class="li">台数</div>
                    <div class="li">运营模式</div>
                    <div class="li">在管户数</div>
                    <div class="li">覆盖户数</div>
                    <div class="li">销售金额</div>
                    <div class="li">平均收入</div>
                </div>
                <el-scrollbar class="scrollbar" v-loading="loading2">
                    <div class="ul" v-for="(item ,index) in list" :key="index">
                        <div class="li">{{index+1}}</div>
                        <el-tooltip
        class="box-item"
        effect="light"
        :content="item.xmmc"
        placement="top-start"
      >
                        <div class="li">{{item.xmmc}}</div>
                        </el-tooltip>

                        <div class="li">{{item.sbts}}</div>
                        <div class="li">{{item.yyms}}</div>
                        <div class="li">{{item.zghs}}</div>
                        <div class="li">{{item.fghs}}</div>
                        <div class="li">{{ item.xsje }}</div>
                        <div class="li">{{ item.pjd }}</div>
                     </div>
                </el-scrollbar>

            </div>


        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive} from 'vue';
import * as echarts from 'echarts';
import { getData,getDataFilter } from '@/api/chart';
import center2_0  from "../../json/xsj/center2_0.json";
import center2_1  from "../../json/xsj/center2_1.json";
import center2_2  from "../../json/xsj/center2_2.json";
import center1  from "../../json/xsj/center1.json";
import center2  from "../../json/xsj/center2.json";
import riqi  from "../../json/xsj/riqi.json";
import {filterData,getDateCurrentSub,getWeekCurrentSubCustom,getMonthCurrentSub} from '../../utils'
import Title  from "./title.vue";
import { isMobile} from '@/utils/utils'

const loading1=ref(true)
const loading2=ref(true)
const select=ref('全部')
const date=ref('日')
const yunying=ref(0)
const rqRatio=reactive([]);

const totalNum=ref({
  ziyan:0,
  lyplus:0,
  ly:0,
})

getDataFilter(center2).then(res=>{
  let yueData=filterData({ziyan:"自研",lyplus:"联营PLUS",ly:"联营"},res)
  totalNum.value=yueData[0]
  console.log(yueData)

  console.log(res)
})
const getRiqi=async ()=>{
  let res=await getDataFilter(riqi)
  console.log(res)
  let key={v1:"start_day_count",v2:"end_day_count",v3:"date_count",v4:"dateTypeCoun",v5:"start_last_count",v6:"end_last_count"}
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    res.data.tableRow.forEach(e=>{
      let obj={}
      for(let s in key){
        obj[s]=e[key[s]]
      }
      rqRatio.push(obj)
     })
    let r= rqRatio.find(e=>e.v3=='日');
    r.v1=getDateCurrentSub(1)
    r.v2=getDateCurrentSub(1)
    r.v5=getDateCurrentSub(2)
    r.v6=getDateCurrentSub(2)

    let dateD=new Date();

    const currentDayOfWeek = dateD.getDay();
    const currentDayOfDate = dateD.getDate();

    const week1=currentDayOfWeek==2

    let z= rqRatio.find(e=>e.v3=='周');
    if(week1){
      let d=getWeekCurrentSubCustom()
      console.log(d)
      z.v1=d[0]
      z.v2=d[1]
      z.v5=d[2]
      z.v6=d[3]
    }
  
    // const month1=currentDayOfDate==1;
    const month1=currentDayOfDate==1;

    let y= rqRatio.find(e=>e.v3=='月');
    if(month1){
      let d=getMonthCurrentSub()
      let d2=getMonthCurrentSub(new Date(d[0]))
      console.log(d)
      y.v1=d[0]
      y.v2=d[1]
      y.v5=d2[0]
      y.v6=d2[1]
    }
  console.log(rqRatio)

}



const list=ref([
    // {},
    // {},
    // {},
    // {},
    // {},
    // {},
    // {},
    // {},
    // {},
    // {},
    // {},
    // {},
])
const today = new Date();
const yesterday = new Date();
yesterday.setDate(today.getDate() - 1);

const daterange=ref([yesterday,yesterday])

const changeSelect=(e)=>{
    console.log(e)
    if(select.value=='全部'){
      list.value=listArray
     }else{
      list.value=listArray.filter(e=>e.xmmc==select.value);

     }
   }
const daterangeChange=(e)=>{
    console.log(e)
    let center=[center2_0,center2_1,center2_2][yunying.value];
    
    getCenter2Data(center,true)
}
const changeDate=async (e)=>{
    console.log(e)
    let find=rqRatio.find(s=>s.v3==e)
    console.log(find)
    center1.chartExtRequest.filter[0].value=[find.v1]
    center1.chartExtRequest.filter[1].value=[find.v2]
    center1.chartExtRequest.filter[2].value=[find.v5]
    center1.chartExtRequest.filter[3].value=[find.v6]
    

   await getCenter1Data(center1)
}
const changeYunying=(e)=>{
    console.log(e)
    let center=[center2_0,center2_1,center2_2][e];
    select.value='全部'
    getCenter2Data(center)
}
const options = ref([
  {
    value: '全部',
    label: '全部',
  }
])
const topData=reactive([
    {name:"活跃用户",value:"1802",num:-12,hbxj:0,dqsl:0},
    {name:"渗透用户",value:"102",num:+12,hbxj:0,dqsl:0},
    {name:"销售户数",value:"1802",num:+12,hbxj:0,dqsl:0},
    {name:"消耗户数",value:"802",num:+12,hbxj:0,dqsl:0},
])
const chartRef = ref(null); // 引用图表的 DOM 容器
const color=[
  "rgba(34, 118, 252, 1)",
  "rgba(54, 255, 243, 1)",
  "rgba(146, 210, 172, 1)",
]
const getCenter1Data=async (center1)=>{
  loading1.value=true;

   let res=await getDataFilter(center1)
console.log(res)
  let array=[]
   let key={dqsl:"当期数量",tqsl:"同期数量",hbcz:"环比差值",hbxj:"环比下降",name:"name"}
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    res.data.tableRow.forEach(e=>{
      let obj={}
      for(let s in key){
        obj[s]=e[key[s]]
      }
      array.push(obj)
     })
     topData.forEach((e,index)=>{
      let find=array.find(s=>s.name==e.name);

      topData[index]={...e,...find}
     })
     console.log(array)


   loading1.value=false;

   if(myChart){
      const option={
          series: [
          {
            data: topData.map(e=>e.tqsl),
          },
          {
            data: topData.map(e=>e.dqsl),
          }
        ]
      };
     myChart.setOption(option);
   }
}
let listArray=[]
const getCenter2Data=async (center,isDateChange)=>{
  loading2.value=true;
  const date=daterange.value[0];
  console.log(daterange)
  const day = date.getDate().toString().padStart(2, "0");
  const month = (date.getMonth() + 1).toString().padStart(2, "0");
  const year = date.getFullYear();

  const date2=daterange.value[1];
  const day2 = date2.getDate().toString().padStart(2, "0");
  const month2 = (date2.getMonth() + 1).toString().padStart(2, "0");
  const year2 = date2.getFullYear();

  center.chartExtRequest.filter[0].value=[`${year}-${month}-${day}`]
  center.chartExtRequest.filter[1].value=[`${year2}-${month2}-${day2}`]
  
   let res=await getDataFilter(center)
   console.log(res)
   listArray=[]
   let op=[  {
    value: '全部',
    label: '全部',
  }]
   let key={xmmc:"项目名称",yyms:"运营模式",sbts:"设备台数",zghs:"在管户数",fghs:"覆盖户数",xsje:"销售金额(元)",pjd:"平均单台收入(元)"}
  for(let i in key){
        let val=key[i];
        let find=res.xAxis.find(e=>e.name==val);
        if(find){
          key[i]=find.dataeaseName
        }
    }
    res.data.tableRow.forEach(e=>{
      let obj={}
      for(let s in key){
        obj[s]=e[key[s]]
      }
      listArray.push(obj)
      op.push({value:obj.xmmc,label:obj.xmmc})
     })
     listArray.sort((a,b)=>b.pjd-a.pjd)
     console.log(listArray)
     if(select.value=='全部'){
      list.value=listArray
     }else{
      list.value=listArray.filter(e=>e.xmmc==select.value);

     }
   loading2.value=false;
   if(!isDateChange){
     options.value=op;

   }
}
let myChart;
onMounted(async () => {
  getCenter2Data(center2_0)
  await getRiqi();
  await changeDate('日');
  await nextTick();
  myChart = echarts.init(chartRef.value);
  const option = {
    grid: {
      left: "1%", // 图表距离容器左边界的距离
      right: "0%", // 图表距离容器右边界的距离
      top: "15%", // 图表距离容器上边界的距离
      bottom: "5%", // 图表距离容器下边界的距离
      containLabel: true, // 是否包含坐标轴的刻度标签
    },
    color,
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      crossStyle: {
        color: '#999'
      }
    }
  },
  legend: {
    show:true,
    right: "5%", // 图例放在右侧
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 10, // 图例图标的高度
      symbolType: 'rect', // 设置图例的形状为矩形（默认是圆形）
    textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
  },
  xAxis: [
    {
      type: 'category',
      data: topData.map(e=>e.name),
      axisPointer: {
        type: 'shadow'
      },
      axisLabel:{
        color:"#fff",
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        color:"#000",
        show:false,
      }, 
      axisTick:{
        show:false,
      },
      splitLine:{
      }
    }
  ],
  yAxis: [
    {
      type: 'value',
      axisLabel: {
        color:'rgba(255, 255, 255, 1)',
        textStyle:{
        color:"#fff",
        fontSize:isMobile()?20:12

    }
      },
      axisLine:{
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
        show:true,
      }, 
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    },
    {
      type: 'value',
      axisLabel: {
        color:'rgba(255, 255, 255, 1)'

      },
      splitLine: {
        show: true,
        lineStyle: {
          type: "dashed", // 设置为虚线
          color: "rgba(255,255,255,0.2)",
        },
      },
    }
  ],
  series: [
    {
      name: '上周期数值',
      type: 'bar',
      data: topData.map(e=>e.tqsl),
      label:{
        show:true,
        position:"top",
        color:"#fff",
        fontSize:isMobile()?18:12

    
      },
      barWidth:18,
        barGap:"50%"
    },
    {
      name: '本周期数值',
      type: 'bar',
      data: topData.map(e=>e.dqsl),

      label:{
        show:true,
        position:"top",
        color:"#fff",
        fontSize:isMobile()?18:12
      },
      barWidth:18,
      barGap:"50%"

    }
  ]
};
  myChart.setOption(option);

  window.addEventListener('resize', () => {
    myChart.resize();
  });
});
</script>

<style lang="less" scoped>
.centerCon{
    width: 43vw;
    display: flex;
    flex-direction: column;
    color: white;
    flex-shrink: 0;

    .imgTitle{
        width: 82.6rem;
        height: 9.6rem;
        background: url('../../assets/xsj/imgTitleCenter1.svg')no-repeat;
        background-size: 100% 100%;
    }
    .imgtitle2{
        width: 6.9rem;
        height: 2.6rem;
        background: url('../../assets/xsj/imgCenterbg2.svg')no-repeat;
        background-size: 100% 100%;
        margin-left: 2rem;
    }
    .imgTitle3{
        background: url('../../assets/xsj/imgTitleCenter3.svg')no-repeat;
        background-size: 100% 100%;
    }
    .topbody{
        background: linear-gradient(180deg, rgba(25, 46, 99, 0) 0%, #192E63 100%);

    }
    .top{
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        height: 12.8vh;
        // margin-top: 2rem;
        .text{
            display: flex;
           gap: 6.2rem;
           .textbody{
             display: flex;
             .textleft{
                font-size: 1.6rem;
                display: flex;
                justify-content: center;
                flex-direction: column;
                align-items: center;
                .num{
                    font-size: 3rem;
                    color: rgba(0, 224, 135, 1);

                }
             }
             &:nth-of-type(odd){
                .num{
                    color: rgba(49, 251, 251, 1);
                }
             }
             .textright{
                font-size: 1.2rem;
                margin-left: 1rem;
                margin-top: 1rem;

                .bi{
                    color:rgba(251, 87, 41, 1);
                    margin-left: .5rem;
                }
                .xia{
                    margin-top: 1rem;
                    display: flex;
                    align-items: center;
                    .arrow{
                        width: 0;
                    height: 0;
                    border-left: .7rem solid transparent;
                    border-right: .7rem solid transparent;
                    border-bottom: 1.2rem solid rgba(251, 87, 41, 1); 
                    }
              /* 箭头颜色 */
                }
                .jiang{
                    margin-top: 1rem;
                    display: flex;
                    align-items: center;
                    .bi{
                    color:rgba(94, 255, 90, 1);
                      }
                      .arrow{
                        width: 0;
                    height: 0;
                    border-left: .7rem solid transparent;
                    border-right: .7rem solid transparent;
                    border-top: 1.2rem solid rgba(94, 255, 90, 1); 
                    }
                }
             }
           }
        }
        .bg{
            width: 78.1rem;
            height: 4.5rem;
            background: url('../../assets/xsj/imgCenterbg1.svg')no-repeat;
            background-size: 100% 100%;
            margin-top: -2rem;
        }
    
    }
    .chart{
            width: 40.5vw;
            height: 27vh;
            // background: red;
            margin-left:2vh;
    }
    .list{
        display: flex;
        flex-direction: column;
        padding: 0 1rem;
        background: linear-gradient(180deg, rgba(25, 46, 99, 0) 0%, #192E63 100%);
        .scrollbar{
            height: 22.5vh;
        }
        .ul{
            display: flex;
            font-size: 1.4rem;
            
            .li{
                width: 5vw;
                text-align: center;
                min-height: 3rem;
                line-height: 3rem;
                white-space: nowrap; /* 禁止换行 */
  overflow: hidden; /* 隐藏溢出内容 */
  text-overflow: ellipsis; /* 在溢出时显示省略号 */
                &:nth-child(1){
                    width: 3vw;

                }
                &:nth-child(2){
                    width: 8vw;

                }
            }

         
        }

        &-header{
            margin-bottom: 1rem;
            display: flex;
        }
    }
    .radioTop{
        margin-left: auto;
        margin-right: 2rem;
        margin-bottom: 2rem;

    }
    .radio{
        flex-shrink: 0;
        border: 1px solid rgba(49, 251, 251, 1);
        :deep(.ed-radio__label){
            color: rgba(193, 209, 255, 1);
            padding: 0 .8rem;
            font-size: 1.2rem;
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            margin-right: 0;
            border-left: 1px solid rgba(49, 251, 251, 1);
            height: 3rem;
 
            &:first-child{
                border-left: 0px solid rgba(49, 251, 251, 1);

            }
        }
        :deep(.is-checked){
            background: linear-gradient(262.9deg, rgba(54, 255, 243, 0.4) 4.41%, rgba(54, 135, 255, 0.324) 93.45%);
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
        }
    }
    .select{
        flex-shrink: 0;

        margin-left: 5rem;
        color: white;
        :deep(.ed-input__wrapper){
            .ed-input__inner{
                color: white;
            }
            box-sizing: border-box;
            box-shadow:none !important;
            border: 1px solid rgba(49, 251, 251, 1);
            background: linear-gradient(262.93deg, rgba(54, 255, 243, 0.2) -63.39%, rgba(54, 135, 255, 0) 93.47%);
        }
        
    }
    :deep(.ed-date-editor){
        // :deep(.ed-input__wrapper){
        //     .ed-input__inner{
        //         color: white;
        //     }
        // width: 5vw;

        .ed-range-input{
                            color: white;

        }
        margin-left: 2rem;
     
        height: 26px;

            box-shadow:none !important;
            border: 1px solid rgba(49, 251, 251, 1);
            background: linear-gradient(262.93deg, rgba(54, 255, 243, 0.2) -63.39%, rgba(54, 135, 255, 0) 93.47%);
        // }
    }
}
.isMobile{
  .top{
    height: 22vh;
    .text{
      gap: 3.2rem;
    }
    .bg{
      width: 100%;
    }
  }
  .select{
        flex-shrink: 0;

        margin-left: 50rem;
  }
}
</style>
<style lang="less" scoped>

</style>