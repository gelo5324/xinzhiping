<template>
    <div class="one">
        <el-radio-group v-model="datemode" @change="changeDate" class="radio">
                        <el-radio  label="日">日</el-radio>
                        <el-radio label="周">周</el-radio>
                        <el-radio  label="月">月</el-radio>
                    </el-radio-group>   
                    
        <Title text="数据总览"></Title>
        <div v-if="datemode=='日'&&day11" class="day11">
            当前显示为前日数据，每日中午11点更新昨日数据。
        </div>
        <div v-if="datemode=='周'&&day11&&week2" class="day11">
            当前显示为上周数据，每周二中午11点更新本周数据
        </div>
        <div class="card-body" v-if="isMobile()">
            <div class="card-item item2">
                <div class="card-title">年度计划</div>
                <div class="niandu">
                       <div class="nian-item" v-loading="loadingArray[0]">
                        <div class="num"  >¥{{ formatNumber(Math.round(dataObj.ndjh.v2))}}</div>
                        <div class="text" >临停年度目标(万元)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[0]">
                        <div class="num">¥{{formatNumber(Math.round(dataObj.ndjh.v1))}}</div>
                        <div class="text">临停本年实收(万元)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[0]">
                           <div class="chart" ref="chartRef"></div>
                           <div class="text">完成率</div>
                       </div>
                </div>
            </div>

            <div class="card-item item1">
                 <div class="card-title">车场数量<span>（接入数量/总数量）</span></div>
                 <div class="num">{{ 103 }}/<span>152</span></div>
            </div>
      
            <div class="card-item item3">
                <div class="card-title">临停收益
                    <span class="hb">{{datemode}}环比 <span :class="{jiang:dataObj.ltsy.v4<0}">{{Math.round(dataObj.ltsy.v4*100)}}%</span></span>
                </div>
                <div class="niandu">
                    <div class="nian-item" v-loading="loadingArray[1]">
                        <div class="num">¥{{formatNumber2(parseFloat(dataObj.ltsy.v1)||0)}}</div>
                        <div class="text">临停应收(万元)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[1]">
                        <div class="num">¥{{formatNumber2(parseFloat(dataObj.ltsy.v2)||0)}}</div>
                        <div class="text">临停实收(万元)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[1]">
                        <div class="num">{{formatNumber2(Math.round((dataObj.ltsy.v3||0)*100))}}%</div>
                        <div class="text">异常放行率</div>
                       </div>
                </div>
            </div>
            <div class="card-item item4">
                <div class="card-title">手动抬杆
                    <span class="hb">{{datemode}}环比 <span :class="{jiang:dataObj.sdtg.v4<0}">{{Math.round(dataObj.sdtg.v4*100)}}%</span></span>
                </div>
                <div class="niandu">
                       <div class="nian-item" v-loading="loadingArray[2]">
                        <div class="num">{{dataObj.sdtg.v1}}</div>
                        <div class="text">手动抬杆(次)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[2]">
                        <div class="num">{{formatNumber2(Math.round(dataObj.sdtg.v2*100))}}%</div>
                        <div class="text">手动抬杆率</div>
                       </div>
                </div>
            </div>
            <div class="card-item item5">
                <div class="card-title">固定车位
                </div>
                <div class="niandu">
                       <div class="nian-item" v-loading="loadingArray[3]">
                        <div class="num">{{dataObj.gdcw.v1}}</div>
                        <div class="text">固定车位(个)</div>
                       </div>
                       <div class="nian-item"  v-loading="loadingArray[3]">
                        <div class="num">{{dataObj.gdcw.v2}}</div>
                        <div class="text">欠卡车位</div>
                       </div>
                       <div class="nian-item"  v-loading="loadingArray[3]">
                        <div class="num">{{formatNumber2(Math.round(dataObj.gdcw.v3*100))}}%</div>
                        <div class="text">欠卡率</div>
                       </div>
                </div>
            </div>
        </div>
        <div class="card-body" v-else>
            <div class="card-item item1">
                 <div class="card-title">车场数量<span>（接入数量/总数量）</span></div>
                 <div class="num">{{ 103 }}/<span>152</span></div>
            </div>
            <div class="card-item item2">
                <div class="card-title">年度计划</div>
                <div class="niandu">
                       <div class="nian-item" v-loading="loadingArray[0]">
                        <div class="num"  >¥{{ formatNumber(Math.round(dataObj.ndjh.v2))}}</div>
                        <div class="text" >临停年度目标(万元)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[0]">
                        <div class="num">¥{{formatNumber(Math.round(dataObj.ndjh.v1))}}</div>
                        <div class="text">临停本年实收(万元)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[0]">
                           <div class="chart" ref="chartRef"></div>
                           <div class="text">完成率</div>
                       </div>
                </div>
            </div>
            <div class="card-item item3">
                <div class="card-title">临停收益
                    <span class="hb">{{datemode}}环比 <span :class="{jiang:dataObj.ltsy.v4<0}">{{Math.round(dataObj.ltsy.v4*100)}}%</span></span>
                </div>
                <div class="niandu">
                       <div class="nian-item" v-loading="loadingArray[1]">
                        <div class="num">¥{{formatNumber2(parseFloat(dataObj.ltsy.v1)||0)}}</div>
                        <div class="text">临停应收(万元)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[1]">
                        <div class="num">¥{{formatNumber2(parseFloat(dataObj.ltsy.v2)||0)}}</div>
                        <div class="text">临停实收(万元)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[1]">
                        <div class="num">{{formatNumber2(Math.round((dataObj.ltsy.v3||0)*100))}}%</div>
                        <div class="text">异常放行率</div>
                       </div>
                </div>
            </div>
            <div class="card-item item4">
                <div class="card-title">手动抬杆
                    <span class="hb">{{datemode}}环比 <span :class="{jiang:dataObj.sdtg.v4<0}">{{Math.round(dataObj.sdtg.v4*100)}}%</span></span>
                </div>
                <div class="niandu">
                       <div class="nian-item" v-loading="loadingArray[2]">
                        <div class="num">{{dataObj.sdtg.v1||0}}</div>
                        <div class="text">手动抬杆(次)</div>
                       </div>
                       <div class="nian-item" v-loading="loadingArray[2]">
                        <div class="num">{{formatNumber2(Math.round(dataObj.sdtg.v2*100))}}%</div>
                        <div class="text">手动抬杆率</div>
                       </div>
                </div>
            </div>
            <div class="card-item item5">
                <div class="card-title">固定车位
                </div>
                <div class="niandu">
                       <div class="nian-item" v-loading="loadingArray[3]">
                        <div class="num">{{dataObj.gdcw.v1}}</div>
                        <div class="text">固定车位(个)</div>
                       </div>
                       <div class="nian-item"  v-loading="loadingArray[3]">
                        <div class="num">{{dataObj.gdcw.v2}}</div>
                        <div class="text">欠卡车位</div>
                       </div>
                       <div class="nian-item"  v-loading="loadingArray[3]">
                        <div class="num">{{formatNumber2(Math.round(dataObj.gdcw.v3*100))}}%</div>
                        <div class="text">欠卡率</div>
                       </div>
                </div>
            </div>
        </div>
    </div>
</template>
<script setup>
import Title from './title.vue'
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import * as echarts from 'echarts';
import tianbao  from "../../json/xzt/tianbao.json";
import one1  from "../../json/xzt/one1.json";
import one2 from "../../json/xzt/one2.json";
import one3 from "../../json/xzt/one3.json";
import one4 from "../../json/xzt/one4.json";
import {filterData,formatNumber,formatNumber2} from '../../utils'
import { getDataFilter } from '@/api/chart'
import { isMobile} from '@/utils/utils'

let dateD=new Date();
const day11=ref(dateD.getHours()<11);

const currentDayOfWeek = dateD.getDay();

const week2=ref(currentDayOfWeek==1||currentDayOfWeek==2)



const emit=defineEmits(["dateChange"])
const datemode=ref("日");
const props=defineProps({
    date:Object
})
let isonMounted=false
const loadingArray=reactive([true,true,true,true,true,true,true,true,true,])
const dataObj=reactive({ndjh:{},ltsy:{},sdtg:{},gdcw:{}})
watch(()=>props.date,(find)=>{
console.log("one",find)
loadingArray.forEach((e,index)=>{
    loadingArray[index]=true;
})

   getDataFilter(one1).then(res=>{
    console.log(res)
    loadingArray[0]=false
    dataObj.ndjh=filterData({
        v1:"临停本年实收",
        v2:"临停年度目标",
    },res)[0]
    getDataFilter(tianbao).then(res=>{
      let s=  filterData({
        v1:"临停年度目标(万元)",
       },res)[0]
       dataObj.ndjh.v2=s.v1
        if(!isonMounted){
            let setIn= setInterval(()=>{
                clearInterval(setIn)
                updateChart()
            },100)
        }else{
            updateChart()
        }
    })

   })
   one2.chartExtRequest.filter[0].value=[find.v4]
   one2.chartExtRequest.filter[1].value=[find.v1]
   one2.chartExtRequest.filter[2].value=[find.v2]
   one2.chartExtRequest.filter[3].value=[find.v5]
   one2.chartExtRequest.filter[4].value=[find.v6]
   getDataFilter(one2).then(res=>{
    console.log(res)
    loadingArray[1]=false
    dataObj.ltsy=filterData({
        v1:"临停应收(万元)",
        v2:"临停实收(万元)",
        v3:"异常放行率",
        v4:"环比率",
    },res)[0]

   })

   one3.chartExtRequest.filter[0].value=[find.v4]
   one3.chartExtRequest.filter[1].value=[find.v1]
   one3.chartExtRequest.filter[2].value=[find.v2]
   one3.chartExtRequest.filter[3].value=[find.v5]
   one3.chartExtRequest.filter[4].value=[find.v6]
   getDataFilter(one3).then(res=>{
    console.log(res)
    loadingArray[2]=false
    dataObj.sdtg=filterData({
        v1:"手动抬杆(次)",
        v2:"手动抬杆率",
        v3:"环比",
        v4:"growth_rate",
    },res)[0]

   })
 
   getDataFilter(one4).then(res=>{
    console.log(res)
    loadingArray[3]=false
    dataObj.gdcw=filterData({
        v1:"固定车位(个)",
        v2:"欠卡车位(个)",
        v3:"欠卡率",
    },res)[0]

   })

})
const updateChart=()=>{
    console.log("===",dataObj.ndjh.v1,dataObj.ndjh.v2,Math.round(dataObj.ndjh.v1/ (dataObj.ndjh.v2||1)*100))
    const option = {
  title: {
    text: (Math.round(dataObj.ndjh.v1/ (dataObj.ndjh.v2||1)*100)||0)+'%',
    left: 'center',
    top: 'center',
    textStyle: {
      fontSize: 8,
      color:'rgba(25, 254, 254, 1)'
    }
  },
  series: [
    {
      name: 'Progress',
      type: 'pie',
      radius: ['80%', '100%'],
      avoidLabelOverlap: false,
      roundCap: true, // 添加这一行
      label: {
        show: false,
      },
      labelLine: {
        show: false
      },
      data: [
        {
          value: dataObj.ndjh.v1,
          itemStyle: {
            color: {
              type: 'linear',
              x: 0,
              y: 0,
              x2: 1,
              y2: 1,
              colorStops: [
                { offset: 0, color: '#95fa7c' }, // 渐变起始色
                { offset: 1, color: '#46ebe9' }  // 渐变结束色
              ]
            }
          }
        },
        {
          value: dataObj.ndjh.v2-dataObj.ndjh.v1,
          itemStyle: {
            color: 'rgba(255,255,255,0.2)'
          }
        }
      ]
    }
  ]
};

 // 使用配置项生成图表
 myChart.setOption(option);
}
const chartRef=ref(null)
const changeDate=(e)=>{

    emit("dateChange",e)
}
let myChart 
onMounted(async() => {
 myChart = echarts.init(chartRef.value);
if(day11.value){
    setInterval(()=>{
        if(new Date().getHours()>=11){
            location.reload();
        }
    },1000)
}
   updateChart()

 window.addEventListener('resize', () => {
   myChart.resize();
 });
 isonMounted=true;

});

</script>
<style lang="less" scoped>
.one{
    .day11{
        position: absolute;
        color:white;
        top:11.5rem;
        right:30rem;
        font-size: 1.4rem;
    }
    .radio{
        position: absolute;
        right: 5rem;
        top: 11rem;
        z-index: 1;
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
            background: url("../../assets/xzt/radio.png")no-repeat;
            background-size:100% 100% ;
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
       
        }
    }

    display: flex;
    flex-direction: column;
    .card-body{
        display: flex;
        gap:2.6rem;
        padding: 0 1rem;
        .card-item{
            width: 14vw;
            height:12.6rem;
            background: url('../../assets/xzt/rect.svg') no-repeat;
            background-size:100% 100%;
            margin-top: 2rem;
            .card-title{
                font-family: YouSheBiaoTiHei;
                font-size: 2.4rem;
                font-weight: 400;
                letter-spacing: 0.08em;
                text-align: left;
                text-underline-position: from-font;
                text-decoration-skip-ink: none;
                color:white;
                margin:1.6rem 0 0  1.6rem;
                display: flex;
                align-items: center;
                span{
                    font-family: PingFang SC;
                font-size: 1.2rem;
                font-weight: 400;
                line-height: 14px;
                text-align: left;
                letter-spacing: 0;
                text-underline-position: from-font;
                text-decoration-skip-ink: none;
                  
                }
                .hb{
                    margin-left: auto;
                    margin-right: 1rem;
                    span{
                        color: #fb5729;

                    }
                }
                .jiang{
                    color: #5eff5a !important;

                }

            }
            .num{
                color: rgba(25, 254, 254, 1);
                font-family: DIN Alternate;
                font-size: 3.8rem;
                font-weight: 700;
                margin-left: 1.6rem;

                span{
                    color: rgba(39, 115, 157, 1);

                }

                }

            .niandu{
                display: flex;
                padding: 0 3rem;
                gap: 3rem;
                justify-content: space-between;

                .nian-item{
                    text-align: center;
                    .num{
                        font-family: DIN Alternate;
                        font-size: 2.8rem;
                        font-weight: 700;
                

                    }
                    .text{
                        color: white;
                        font-size: 1.2rem;
                    }
                    .chart{
                       width: 6rem;
                       height: 6rem;
                       pointer-events: none;
                       margin-top: -2.5rem;
                       margin-bottom: 1rem;
                    }
                }
            }
        }
        .item2,.item3,.item5{
            width: 21vw;
            height:12.6rem;
        }
    }
}

</style>