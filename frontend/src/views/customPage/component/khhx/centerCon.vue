<template>
  <div class="centerCon" :class="{ isMobile: isMobile() }">
    <div class="centerTitle">
      <div class="img"></div>
      <a @click="clickHandler" href="javascript:void(0)" class="xiangqing-a" > <img class="xiangqing" :src="'assets/xiangqing2.svg'"></a>
    </div>
    <!-- <div class="maptitle">
      <span v-for="(item, index) in mapLevea" :key="index" @click="mapLeavea(item, index)">{{
        (index > 0 ? '>' : '') + item.name
      }}</span>
    </div> -->
    <div class="top"  v-loading="loadingArr[0]">
      <div class="item" v-for="(item,index) in topNum" :key="index">
             {{ item }}
          </div>
          <span class="ren">项目</span>
    </div>
    <div class="loading" v-loading="loadingArr[0]">

    <div class="chart" ref="chartRef"></div>
    </div>

    <!-- <div class="maptips"></div> -->
    <div class="centerTitle2"></div>
      <div class="tips" v-loading="loadingArr[1]">
          <div class="tip" v-for="(item,index) in tips" :key="index" @click="click(item)">
            <div class="left">
              <div class="num">{{ index<9?"0"+(index+1):index+1 }}</div>
             
            </div>
            <div class="center">
         
                <div class="parentName"> {{ item.parentName }}</div>
              <el-tooltip         :content="item.labelName"           placement="top"
                >
                <div class="name"> {{ item.labelName }}</div>
              </el-tooltip>
            </div>
            <div class="right">
              <div class="value">{{ item.taggedQuantity }}</div>
              <div class="name">个</div>
            </div>
          </div>
          <div class="zanwu" v-if="!tips.length"></div>
          <div class="zanwu" v-if="!tips.length"></div>
          <div class="zanwu" v-if="!tips.length">暂无标签数据</div>
          <div class="zanwu" v-if="!tips.length"></div>
          <div class="zanwu" v-if="!tips.length"></div>
     </div>
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import metaJson from './_meta.json'
import { filterData } from '../../utils'
import Title from './title.vue'
import { isMobile } from '@/utils/utils'
import { getNationwideCustomerDistributionInfo,getTop15Tag } from '@/api/custom/khhx'
import { ElMessage } from 'element-plus-secondary'


const props=defineProps({
  projectModel:Array,
  nameObj:Object
})
watch(()=>props.projectModel,(e)=>{
  console.log(props.projectModel)
  updataChart1()
  getTop15TagData()
})
const loadingArr=reactive([true,true,true])

const mapLevea = reactive([{ name: '中国' }])
const chartRef = ref(null)
const topNum=ref("---")
const tips=ref([
  // {name:"标签",value:123},
  // {name:"标签",value:123},
  // {name:"标签",value:12312},
  // {name:"标签",value:1223},
  // {name:"标签",value:1323},
  // {name:"标签之家",value:123},
  // {name:"标签",value:1123},
  // {name:"标签",value:123},
  // {name:"标签",value:123},
  // {name:"标签",value:13323},
  // {name:"标签",value:1213},
  // {name:"标签",value:123},
  // {name:"标签",value:1223},
  // {name:"标签",value:1223},
  // {name:"标签",value:123},

])
const clickHandler=()=>{
  if(isMobile()){
    window.location.href = '/#/custom/khhxbb/Z6fqkRVN?projectModel='+props.projectModel.map(e=>e[2]).toString()
    location.reload()
    return
  }
  window.open('/#/custom/khhxbb/Z6fqkRVN?projectModel='+props.projectModel.map(e=>e[2]).toString())
}
const updataChart1 = (name = 'zhongguo', dri = '100000') => {
  console.log(name, dri)
  loadingArr[1] = true


  getNationwideCustomerDistributionInfo({projectList:props.projectModel.length?props.projectModel.map(e=>e[2]):[]}).then(res=>{
    let proData=res.data;
    let total=0;
    // if(props.projectModel.length){
    //   proData=res.data.filter(e=>props.projectModel.some(s=>s.includes(e.regionName)))
    // }
    proData.forEach(e=>{
      let state= (e.regionName.indexOf("省")== e.regionName.length-1)||e.regionName.indexOf("市")== e.regionName.length-1
      e.name=e.regionName.substr(0,state?e.regionName.length-1:e.regionName.length)
// console.log(total)
   
        total+=e.projectQuantity

      
    })
    topNum.value=total+""

  fetch(`100000/${dri}.geoJson`).then(async res => {

    loadingArr[0] = false


    const chinaGeoJson = await res.json()
    echarts.registerMap(name, chinaGeoJson)
console.log(metaJson.children)
    const mapData=metaJson.children.map(e=>{
      let find=proData.find(s=>s.name==e.name)
      return {name:e.name,value:find?find.projectQuantity:0,code:e.code,label:{offset:e.name=='甘肃'?[10,10]:[0,0]}}
    })
    
    const option = {
      // title: {
      //   text: '总计112个项目',
      //   left: '0',
      //   textStyle:{
      //     fontSize:"14",
      //     color:"#fff"
      //   }

      // },
      tooltip: {
        trigger: 'item',

        formatter: function (params) {
          console.log(params)
          let find=proData.find(s=>s.name==params.name)

          return params.marker+ params.name + '<br>项目：' + (find? find.projectQuantity : '0')+ 
          '<br>户数：' + (find?.householdQuantity||0)
        },
        backgroundColor:'#012658' ,
        borderColor:"#2985B6",
        textStyle:{
          color:"#fff"
        }
      },
      visualMap: {

        show:false,
        pieces: [
          {
            gt: 50000,
            label: '50000+',
            color: '#FE957D' // 红色
          },
          {
            gte: 30001,
            lte: 50000,
            label: '30001-50000',
            color: '#B67381' // 黄色
          },
          {
            gte: 10001,
            lte: 30000,
            label: '10001-30000',
            color: '#92FF7B' // 绿色
          },
          {
            gte: 1,
            lte: 10000,
            label: '1-10000',
            color: '#1DCDF0' // 蓝色
          },
          {
            value: 0,
            label: '0',
            color: '#09439A' // 灰色
          }
        ]
      },
      series: [
        {
          type: 'map',
          map: name,
          label: {
            show: true,
            fontSize: 10,
            color:"#fff"
          },
          itemStyle: {
            // normal: {
              areaColor: '#fff',
              borderColor: '#257FCB',
              borderWidth:2,
            // }
          },
          select: {
            disabled: true
            // itemStyle:{
            //   color:"#ff0000",
            // }
          },
          emphasis: {
            itemStyle:{
              areaColor:"#4ABEFF",
            }
            // disabled:true
          },
          data: mapData
        }
      ],
      roam: true,
      scaleLimit: {
        min: 0.5, // 最小缩放比例
        max: 10 // 最大缩放比例
      }
    }

    myChart.setOption(option)
  })
}).catch((e)=>{
  ElMessage.error("服务异常")
  loadingArr[0] = false

})
}
let myChart
let leva1Code = 1
let leva1Data = metaJson.children
let leva2Data

const mapLeavea = (item, index) => {
  console.log(item, leva1Code)
  if (index == 0) {
    mapLevea.splice(1, mapLevea.length)
    updataChart1()
    leva1Code = 1
  } else if (index == 1) {
    let find = leva1Data.find(e => e.name == item.name)
    if (find && find.level != 'district' && find.children) {
      mapLevea.splice(1, mapLevea.length)

      updataChart1(find.code, find.filename)
      leva2Data = find.children
      leva1Code = 2
      mapLevea.push({ name: item.name })
    }
  }
}
const click=(e)=>{
  window.open('/#/custom/khhxbb/Z6fqkRVN?tagModel='+e.labelId)
}

const getTop15TagData=()=>{
  loadingArr[1] = true

    getTop15Tag({projectList:props.projectModel.map(e=>props.nameObj[e[2]])}).then(res => {
      console.log(res)

    tips.value=res.data
    loadingArr[1] = false
  }).catch(()=>{
    loadingArr[1] = false

  })
}
getTop15TagData()
onMounted(async () => {
  myChart = echarts.init(chartRef.value)

  myChart.on('click', function (params) {
    return;
    console.log(params, leva1Data, leva2Data)

    if (leva1Code == 1) {
      let find = leva1Data.find(e => e.name == params.name)
      if (find && find.level != 'district') {
        updataChart1(find.filename, find.filename)
        leva2Data = find.children
        leva1Code = 2
        mapLevea.push({ name: params.name })
      }
    } else {
      let find = leva2Data.find(e => e.fullname == params.name)
      console.log(find)
      if (find && find.level != 'district') {
        updataChart1(find.filename, find.filename)
        leva1Code = 2
        mapLevea.push({ name: params.name })
      }
    }
  })
  updataChart1()

  window.addEventListener('resize', () => {
    myChart.resize()
  })
})
</script>

<style lang="less" scoped>
.centerCon {
  width: 51vw;
  display: flex;
  margin-right:2rem;
  flex-direction: column;
  .chart {
    width: 51vw;
    height: 56vh;
  }
  .centerTitle{

    display: flex;
    justify-content: center;
    align-items: center;
    .img{
      width: 20.5rem;
      height: 3.6rem;
      background: url("../../assets/khhx/centerTitle.svg") no-repeat;
      background-size: 100% 100%;
      margin-right: 20rem;
    }
  }
  .top{
    display: flex;
    color: #80BBFF;
    font-size: 2.4rem;
    font-weight: 700;
    justify-content: center;
    align-items: flex-end;
    margin-top: 1rem;
    gap: 1rem;
    
    .item{
       color: #FFFFFF;
       text-shadow: 0px 0px 12.8px 0px #1F68FF;
       font-size: 3.8rem;
       width: 5.2rem;
      height: 7rem;
      background: url("../../assets/khhx/centopBg.svg") no-repeat;
      background-size: 100% 100%;

      display: flex;
      align-items: center;
      justify-content: center;
    }
    .ren{
      font-size: 1.2rem;
      color: rgba(255,255,255,.8);
      // margin-left: 1rem;
    }

  }
  .centerTitle2{
    width: 24.8rem;
      height: 3.1rem;
      background: url("../../assets/khhx/centerTitle2.svg") no-repeat;
      background-size: 100% 100%;
      margin-top: -1rem;
  }
  .maptitle {
    color: white;
    font-size: 1.4rem;
    cursor: pointer;
  }
  .maptips{
      width: 10.1rem;
      height: 11rem;
      background: url("../../assets/khhx/maptips.svg") no-repeat;
      background-size: 100% 100%;
      margin-top: -11rem;
      z-index: 1;
      
  }
  .tips{
    margin-top: 1.5rem;
    padding: 1rem;
     display: grid;
    grid-template-columns: repeat(5, 1fr); /* 定义两列，每列宽度相等 */
    grid-column-gap: 1rem;
    grid-row-gap: 1rem;
     text-align: center;
      background: url("../../assets/khhx/centerTips.svg") no-repeat;
      background-size: 100% 100%;
   .zanwu{
    color:white;
    text-align:center;
    font-size:1.2rem
   }
    .tip{
      cursor: pointer;
      font-size: 1.4rem;
      color: white;
      // background: red;
      // border-radius: 1rem;
      display: flex;
      align-items: center;
      justify-content: space-between;
      // margin: 0 1rem;
      padding:0 1rem;
      background:rgba(74, 172, 249, 0.1);

      .left{
        display: flex;
     
        .num{
          background: #4AACF9;
          padding:0 .3rem;
          font-size: 1.2rem;
          margin-right: .4rem;
        }
      }
      .center{
        margin-right:auto;
        margin-left:1rem;
        text-align:left;
        .parentName{
          font-family: YouSheBiaoTiHei;
          font-size: 1.4rem;
          font-weight: 400;

        }
        .name{
          white-space: nowrap;      /* 确保文本在一行内显示 */
        overflow: hidden;         /* 隐藏溢出容器的文本 */
        text-overflow: ellipsis;
        max-width: 9rem;
        font-size: 1.2rem;

        }
      }
      .right{
        display: flex;
        font-size: 1.2rem;
        .value{
          color:#4AACF9;
        }
      }
      &:nth-child(1){
        background:rgba(224, 109, 76, 0.1);
        .num{
          background: #FB5729;
        }
        .value{
          color: #FB5729;

        }
      }
      &:nth-child(2){
        background:rgba(224, 109, 76, 0.1);

        .num{
          background: #FB5729;
        }
        .value{
          color: #FB5729;

        }
      }
      &:nth-child(3){
        background:rgba(224, 109, 76, 0.1);

        .num{
          background: #FB5729;
        }
        .value{
          color: #FB5729;

        }
      }
      &:nth-child(4){
        background:rgba(224, 109, 76, 0.1);

        .num{
          background: #FB5729;
        }
        .value{
          color: #FB5729;

        }
      }
      &:nth-child(5){
        background:rgba(224, 109, 76, 0.1);

   
        .num{
          background: #FB5729;
        }
        .value{
          color: #FB5729;

        }
      }
      &:nth-child(6){
        background: rgba(29, 166, 111, 0.1);
        .num{
          background: #1DA66F;
        }
        .value{
          color: #1DA66F;

        }
      }
      &:nth-child(7){
        background: rgba(29, 166, 111, 0.1);

        .num{
          background: #1DA66F;
        }
        .value{
          color: #1DA66F;

        }
      }
      &:nth-child(8){
        background: rgba(29, 166, 111, 0.1);

        .num{
          background: #1DA66F;
        }
        .value{
          color: #1DA66F;

        }
      }
      &:nth-child(9){
        background: rgba(29, 166, 111, 0.1);

        .num{
          background: #1DA66F;
        }
        .value{
          color: #1DA66F;

        }
      }
      &:nth-child(10){
        background: rgba(29, 166, 111, 0.1);

        .num{
          background: #1DA66F;
        }
        .value{
          color: #1DA66F;

        }
      }
  
    }
 
    
  }
}
</style>
