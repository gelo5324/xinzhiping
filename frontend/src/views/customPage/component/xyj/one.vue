<template>
    <div class="con">
        <div class="left">
            <Title text="认证率统计" icon="icon_rzltj"></Title>
            <div class="fill" v-loading="loadingArr[0]">
                <div class="top">
                           <div class="item" v-for="(item,index) in topNum" :key="index">
                               <div class="num"><span v-for="(x,i) in item.value" :key="i">{{ x }}</span></div>
                               <div class="text">{{ item.text }}</div>
                           </div>
               
                </div>
                <div class="rztj"></div>
                <div class="rztj-chart" ref="chartRef1"></div>
            </div>
        </div>
        <div class="center">
            <Title text="活跃度统计" icon="icon_hydtj" :dateData="dateData" @changeDate="changeDate1"></Title>
            <div class="fill" v-loading="loadingArr[1]">
                <TopItem :obj="centerTopObj"></TopItem>
                <div class="tjt"></div>
                <div class="tjt-chart" ref="chartRef2"></div>
            </div>

        </div>
        <div class="right">
            <Title text="房屋租售分析" icon="icon_fwzsfx" :dateData="dateData" @changeDate="changeDate2"></Title>
            <div class="fill" v-loading="loadingArr[2]">
              <TopItem :obj="rightTopObj"></TopItem>

                 <div class="info" v-for="(x,i) in fwObj" :key="i">
                    <div :class="'icon'+i"></div>
                    <div class="item" v-for="(item,index) in x" :key="index">
                        <div class="text">
                            <div class="value">{{ item.value }}</div>
                            <div class="hb-body" v-if="item.num>=0">
                                <div class="hb-text">环比上升</div>
                                <div class="hb-num"><span class="arrow"></span>{{ Math.round(item.num*100) }}%</div>
                            </div>
                            <div class="hb-body" v-else>
                                <div class="hb-text">环比下降</div>
                                <div class="hb-num jiang"><span class="arrow2"></span>{{  Math.round(item.num*100) }}%</div>
                            </div>
                        </div>
                        <div class="name">{{ item.text }}</div>
                    </div>
                 </div>
            </div>
       
        </div>
    </div>
</template>
<script setup>
import Title from './title.vue'
import TopItem from './topItem.vue'
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import * as echarts from 'echarts';
import {filterData,formatNumber,formatNumber2} from '../../utils'
import { getDataFilter } from '@/api/chart'
import one1  from "../../json/xyj/one1.json";
import one2  from "../../json/xyj/one2.json";
import one3  from "../../json/xyj/one3.json";
import one4  from "../../json/xyj/one4.json";
import one5  from "../../json/xyj/one5.json";

const loadingArr=reactive([true,true,true,true])
const prop = defineProps({
    dateData:Array,
})


const topNum=reactive([{value:"---",text:"在管总户数(户)"},{text:'实际在管户数(户)',value:"---"},{value:"---",text:"实际认证户数(户)"}])

getDataFilter(one1).then(async res=>{
    console.log(res)
    let dataObj=filterData({
        zgzhs:"在管总户数",
        sjzhs:"实际在管户数",
        rzhs:"认证户数",
        wrzhs:"未认证户数",
    },res)[0]
    topNum[0].value=dataObj.zgzhs
    topNum[1].value=dataObj.sjzhs
    topNum[2].value=dataObj.rzhs

    loadingArr[0]=false
   await getOnMounted()
   updataChart1([dataObj.rzhs,dataObj.wrzhs])
})


const date1=ref("日")
const date2=ref("日")
const centerTopObj=reactive([
  {name:"日活跃度(DAU）",value:"--",num:0},
]
)
const getData2=()=>{
  console.log(prop.dateData,date1.value)
  const find=prop.dateData.find(e=>e.v3==date1.value)
  console.log(find);
  loadingArr[1]=true;
  
  const allReqMap={
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
    projectName:'all',
  };
   const allReq=[one2,one3]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })
  getDataFilter(one2).then(async res=>{
    console.log(res)
   let dataObj= filterData({
        hbqk:"环比情况",
        hbl:"环比率",
        hbfks:"同期访客数",
    },res)[0]
    console.log(dataObj)
    loadingArr[1]=false

    await getOnMounted()
    getDataFilter(one3).then(async res=>{
      let dataObj= filterData({
            name:"X轴数据",
            value:"数据行",
        },res)
     console.log(dataObj)
      updataChart2(dataObj)

    })

    centerTopObj[0].value=dataObj.hbfks||0
    centerTopObj[0].num=dataObj.hbl||0
  })
}
const rightTopObj=reactive([
  {name:"在售房源",value:"0"},
  {name:"在租房源",value:"0"},

]
)
const fwObj=reactive({
    esf:[
        {text:"新增房源",value:"-",num:"0"},
        {text:"新增线索",value:"-",num:"0"},
        {text:"浏览次数",value:"-",num:"0"},
        {text:"联系次数",value:"-",num:"0"},
    ],
    xf:[
        {text:"新增房源",value:"-",num:"0"},
        {text:"新增线索",value:"-",num:"0"},
        {text:"浏览次数",value:"-",num:"0"},
        {text:"联系次数",value:"-",num:"0"},
    ]
})
const getData3=()=>{
  const find=prop.dateData.find(e=>e.v3==date1.value)
  console.log(find);
  loadingArr[2]=true
  const allReqMap={
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
    projectName:'all',
  };
   const allReq=[one4,one5]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })

  getDataFilter(one4).then(res=>{
    console.log(res)
    let dataObj= filterData({
            zz:"在租",
            zs:"在售",
        },res)[0]

        rightTopObj[0].value=dataObj.zs
        rightTopObj[1].value=dataObj.zz
        getDataFilter(one5).then(res=>{
          let dataObj= filterData({
              czzy1:"出租-资源",
              czzy2:"出租-资源-环比率",
              czzy3:"出租-资源-环比情况",
              czxs1:"出租-线索",
              czxs2:"出租-线索-环比率",
              czxs3:"出租-线索-环比情况",
              czll1:"出租-浏览",
              czll2:"出租-浏览-环比率",
              czll3:"出租-浏览-环比情况",
              czlx1:"出租-联系",
              czlx2:"出租-联系-环比率",
              czlx3:"出租-联系-环情况",
              xszy1:"销售-资源",
              xszy2:"销售-资源-环比率",
              xszy3:"销售-资源-环比情况",
              xsxs1:"销售-线索",
              xsxs2:"销售-线索-环比率",
              xsxs3:"销售-线索-环比情况",
              xsll1:"销售-浏览",
              xsll2:"销售-浏览-环比率",
              xsll3:"销售-浏览-环比情况",
              xslx1:"销售-联系",
              xslx2:"销售-联系-环比率",
              xslx3:"销售-联系-环比情况"
        },res)[0]
        console.log(dataObj)

        fwObj.esf[0].value=dataObj.xszy1
        fwObj.esf[0].num=dataObj.xszy2
        fwObj.esf[1].value=dataObj.xsxs1
        fwObj.esf[1].num=dataObj.xsxs2
        fwObj.esf[2].value=dataObj.xsll1
        fwObj.esf[2].num=dataObj.xsll2
        fwObj.esf[3].value=dataObj.xslx1
        fwObj.esf[3].num=dataObj.xslx2


        fwObj.xf[0].value=dataObj.czzy1
        fwObj.xf[0].num=dataObj.czzy2
        fwObj.xf[1].value=dataObj.czxs1
        fwObj.xf[1].num=dataObj.czxs2
        fwObj.xf[2].value=dataObj.czll1
        fwObj.xf[2].num=dataObj.czll2
        fwObj.xf[3].value=dataObj.czlx1
        fwObj.xf[3].num=dataObj.czlx2
          loadingArr[2]=false

        })
  })
}
const changeDate1=(e)=>{
    date1.value=e;
    console.log(e)
    getData2()
}
const changeDate2=(e)=>{
    date1.value=e;
    console.log(e)
    getData3()
}
const updataChart1=(data)=>{
    const option = {
    legend: {
      show: true,
      data: [
        {
            name:'已认证',backgroundColor:'red'},
            {name:"未认证",backgroundColor: '#ffffff'}
        ],
      itemWidth: 10, // 图例图标的宽度
      itemHeight: 5, // 图例图标的高度
      orient: 'vertical',
      top: 'center',
      right: "0",
      textStyle: {
        color: '#fff',
        fontSize: '10'
      },
      formatter: function(name) {
    let data = option.series[0].data; // 假设所有图例项都属于第一个系列
    let value = data.find(item => item.name === name)?.value;
    return `${name}: ${value}(户)`; // 返回图例名称和数值
  }
    },
    tooltip: {
        trigger: 'item',
    },
    title:{
      text:"认证\n户数",
      top:"center",
      left:"center",
      textStyle: { // 文字配置
        color: "rgb(255,255,255)", // 文字颜色
        fontSize: 15, // 字号
        align: "center" // 对齐方式
      }
    },

    series: [
      {
        type: 'pie',
        radius: ['50%', '65%'],
        //   avoidLabelOverlap: false,
        //   roundCap: true, // 添加这一行
        label: {
          show: true,
          formatter:function(e){
            console.log(e)
            return Math.round(e.percent)+"%"
          }, // 显示标签名称和百分比
          fontSize: 12,
          color: '#fff'
        },
        labelLine: {
          show: true,
          length: 6, // 第一段线的长度
          length2: 6 // 第二段线的长度
        },
        data: [
          {
            value: data[0],
            itemStyle: {
              color: 'rgba(34, 118, 252, 1)'
            },
            name: '已认证'
          },
          {
            value:data[1],
            itemStyle: {
              color: 'rgba(54, 255, 243, 1)'
            },
            name: '未认证'
          }
        ]
      }
    ]
  }
  myChart.setOption(option)

}
const updataChart2=(data)=>{
    const option = {
    grid: {
      left: '0%', // 图表距离容器左边界的距离
      right: '0%', // 图表距离容器右边界的距离
      top: '10%', // 图表距离容器上边界的距离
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
        data:data.map(e=>e.name),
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
        data:data.map(e=>e.value),
        label: {
          show: true,
          position: 'top',
          color: 'rgba(67, 150, 210, 1)',
          // formatter: '{c}'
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
  myChart2.clear();
  myChart2.setOption(option)

}
const chartRef1=ref(null);
const chartRef2=ref(null);
const chartRef3=ref(null);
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
   myChart2 = echarts.init(chartRef2.value)

  

  window.addEventListener('resize', () => {
    myChart.resize()
    myChart2.resize()
    // myChart3.resize()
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
            height: 28vh;
            background: linear-gradient(179.85deg, #143464 9.78%, rgba(16, 37, 70, 0.4) 99.87%);
        }

    }
    .left{
        .fill{
            display: flex;
            flex-direction: column;
            .top{

                display: flex;
                justify-content: space-between;
                padding: 2rem 2rem 0  2rem;
                .item{
                    display: flex;
                    flex-direction: column;


                    .num{
                        font-family: Inter;
                        font-size: 3rem;
                        font-weight: 600;
                        letter-spacing: 0.22em;
                        color: rgba(0, 224, 135, 1);
                        text-align: center;
                        // display: flex;
                        span{
                            display: inline-block;
                            margin: 0 .2rem;
                            background: rgba(56, 179, 249, 0.2);
                            text-align: center;
                            width: 2rem;
                            letter-spacing:0;
                        }

                    }
                    .text{
               
                            font-family: Inter;
                            font-size: 1.2rem;
                            font-weight: 500;
                            color:rgba(255, 255, 255, 0.8);
                            text-align: center;
                            margin-top: .5rem;

                     }
                  }


                }
                .rztj{
                    width: 6.7rem;
                    height: 2.3rem;
                    background: url('../../assets/xyj/rztj.svg')no-repeat;
                    background-size: 100% 100%;
                    margin-left: 1.2rem;
                }
                .rztj-chart{
                    height: 17vh;
                    width: 24vw;
                    margin-left: 0vw;
                    // background: red;
                }
          
        }
    }
    .center{
        .fill{
            display: flex;
            flex-direction: column;
            padding:0 1.5rem;
            // align-items: center;

            .top{
                z-index: 1;
                padding-top: 1.5rem;
                display: flex;
                justify-content: center;
                .top-item{
                  display: flex;
                  justify-content: space-between;
                }
                .item{
                    text-align: center;
                    margin-left: 4rem;
                    .text{
                       color: rgba(255, 255, 255, 0.5);
                       font-size: 1.2rem;
                    }
                    .num{
                       color: rgba(255, 255, 255, 1);
                       font-size: 3.2rem;
                    }
                }
                .item2{
                    margin-top: 2.7rem;
                    .text{
                      
                        color: rgba(255, 255, 255, 1);
                        font-size: 1.0rem;
                    }
                    .num{
                        display: flex;
                        align-items: center;
                  
                       .text{
                        margin-left: .5rem;
                        color: rgba(251, 87, 41, 1);
                        font-size: 1.2rem;
                       }
                       .text2{
                        margin-left: .5rem;

                        color: rgba(94, 255, 90, 1);
                        font-size: 1.2rem;
                       }
                    }
                   
                }
            }
       
            .tjt{
                width: 6.5rem;
                height: 2.3rem;
                background: url('../../assets/xyj/tjt.svg')no-repeat;
                background-size: 100% 100%;
                margin-top: .5rem;
            }
            .tjt-chart{
                height: 15vh;
                // background: red;
            }
        }
    }
    .topbg{
                z-index: 0;
                margin-top: -3.7rem;
                width: 100%;
                height: 5.3rem;
                background: url('../../assets/xyj/onetopbg.svg')no-repeat;
                background-size: 100% 100%;
            }
    .right{
        .fill{
            display: flex;
            flex-direction: column;
            padding:0 1.5rem;
            .top{
                z-index: 1;
                padding:0 15rem;
                padding-top: 1.5rem;
                display: flex;
                justify-content: space-between;
                .item{
                    text-align: center;
                    .text{
                       color: rgba(255, 255, 255, 0.5);
                       font-size: 1.2rem;
                    }
                    .num{
                       color: rgba(255, 255, 255, 1);
                       font-size: 3.2rem;
                    }
                }
            }
            .info{
              display: inline-grid;
              grid-template-columns: repeat(5, 1fr); /* 定义两列，每列宽度相等 */
              margin-top: 1rem;
              padding-left:4rem;
              height: 8.2vh;
              align-items: center;
              // justify-content: space-between;
              border-radius: .4rem;
       
              border: 1px solid rgba(27, 76, 146, 1);
              background: linear-gradient(343.66deg, #143464 12.15%, rgba(16, 37, 70, 0) 85.44%),
linear-gradient(350.95deg, #183C74 2%, rgba(16, 37, 70, 0) 83.76%);

              .item{
                display: flex;
                flex-direction: column;
                .text{
                  display: flex;
                  gap: .5rem;
                  .value{
                    font-size: 2.8rem;
                    color:rgba(56, 179, 249, 1);
                  }
                  .hb-body{
                    display: flex;
                    flex-direction: column;
                    .hb-text{
                      font-size: 1.2rem;
                      color: white;
                    }
                    .hb-num{
                      display: flex;
                      align-items: center;
                      gap: .5rem;

                      font-size: 1.2rem;
                      color: rgba(251, 87, 41, 1);
                      
                    }
                    .jiang{
                      color: rgba(94, 255, 90, 1);
                    }
                  }
                }
                .name{
                  font-size: 1.2rem;
                  color: rgba(255, 255, 255, 0.5);
                }
              }
              .iconesf{
                 width: 5rem;
                 height: 5.7rem;
                 background: url('../../assets/xyj/esf.svg')no-repeat;
                 background-size: 100% 100%;
              }
              .iconxf{
                 width: 3.6rem;
                 height: 5.3rem;
                 background: url('../../assets/xyj/xf.svg')no-repeat;
                 background-size: 100% 100%;
                 margin-left: .5rem;
              }

            }
        }
    }
}
.arrow{
    width: 0;
    height: 0;
    border-left: .5rem solid transparent;
    border-right: .5rem solid transparent;
    border-bottom: 1rem solid rgba(251, 87, 41, 1); 
    }
    .arrow2{
    width: 0;
    height: 0;
    border-left: .5rem solid transparent;
    border-right: .5rem solid transparent;
    border-top: 1rem solid rgba(94, 255, 90, 1); 
}
</style>