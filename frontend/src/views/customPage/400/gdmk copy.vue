<template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text">{{title}}</div>
      </div>
  
       <div class="content">
          <Base :loadingData="loadingData" :leftList="leftList" @change="changePaga">
            <div class="search">
              <div class="selectcon-body">

              <xmItem @change="xmItemChange" ref='xmItemRef'></xmItem>
              <div class="selectcon" @click.stop>
                        <div class="name">时间</div>
                        <el-date-picker
        v-model="pickerValue"
        type="daterange"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
       @change="getList"
        style="width: 300px"
      />                      </div>
      </div>
      

            
      <div class="selectcon-btn">
                        <el-button @click="reset" style="margin-left: auto">重置</el-button>
                        <ExportBtn :chart="chart" :disable="loadingData"></ExportBtn>
                      </div>
                </div>
          </Base>
       </div>
    </div>
  </template>
  
  <script setup>
  
  import router from '@/router'
  import { isMobile } from '@/utils/utils'
  import Base from "@/views/customPage/component/400/baseTable.vue"
  import { ref, onMounted, reactive } from 'vue'
  import { shareProxy } from '@/views/share/link/ShareProxy'
  import { getDataFilter } from '@/api/chart'
  import {filterData,formatNumber,formatNumber2,getCurrentMonthFirstAndLastDay,formatDate} from '@/views/customPage/utils'
  import yzxxqsJsonYuan  from "@/views/customPage/json/400/yzxxqs.json";
  import gdmkJson  from "@/views/customPage/json/400/gdmk.json";
  import xmItem from "../component/400/xmItem.vue"
  import axios from 'axios'
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  const chart=ref(null);
const filterDataCopy=JSON.parse(JSON.stringify(gdmkJson.chartExtRequest.filter));
  const title='400-工单模块'
  const loading = ref(false)
  const loadingData = ref(true)
  const mobile = ref(isMobile())

  const phone=ref('');
  const card=ref('');
  const name=ref('');
  const xiangmu=ref([]);

const { start, end } = getCurrentMonthFirstAndLastDay();
const pickerValue = ref([start, end]);
const xmItemRef=ref(null);
const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }

const dataFilterTable=(e)=>{
  if(e==0)return '-'
       return (e==null||e==undefined||e=='')?'':parseFloat((e*100).toFixed(1))+"%"
}
  let leftList=reactive({
      headerKey:"key",
      indexDisalbe:true,
      paginationDisalbe:true,
      objectSpanMethod:({ row, column, rowIndex, columnIndex }) => {
        if (columnIndex === 0) {
          if (rowIndex % 6 === 0) {
            return {
              rowspan: 6,
              colspan: 1
            }
          } else {
            return {
              rowspan: 0,
              colspan: 0
            }
          }
        }
      },
      formatter:{
        'xxcl-cll':dataFilterTable,
        'aqwc-wcl':dataFilterTable,
        'hfmyd-hfmyd':dataFilterTable,
        'yqcl-yucll':dataFilterTable,
  
      },
      header:[
            {"key": "xmlc", "name": "项目名称" },
            {"key": "mk", "name": "模块" },
            {"key": "xxcl", "name": "信息处理" ,
              children:[
                {"key": "xxcl-bs", "name": "报事数" },
                {"key": "xxcl-cl", "name": "处理数" },
                {"key": "xxcl-cll", "name": "处理率" },
              ]
            },   
             {"key": "aqwc", "name": "按期完成" ,
              children:[
                {"key": "aqwc-ywc", "name": "应完成" },
                {"key": "aqwc-ywc1", "name": "已完成" },
                {"key": "aqwc-wcl", "name": "完成率" },
              ]
            },
            {"key": "hfmyd", "name": "回访满意度" ,
              children:[
                {"key": "hfmyd-hfs", "name": "回访数" },
                {"key": "hfmyd-wpj", "name": "未评价" },
                {"key": "hfmyd-bmy", "name": "不满意" },
                {"key": "hfmyd-mys", "name": "满意数" },
                {"key": "hfmyd-hfmyd", "name": "回访满意度" },
              ]
            },
            {"key": "yqcl", "name": "逾期处理" ,
              children:[
                {"key": "yqcl-sqwyql", "name": "上期末逾期量" },
                {"key": "yqcl-bqwyql", "name": "本期末逾期量" },
                {"key": "yqcl-bhl", "name": "变化量" },
                {"key": "yqcl-yucll", "name": "逾期处理率" },
              ]
            },
       
      ],
      total:null,
      list:[
      ]
     }
  )
  let _pageSize,_currentPage;
  const changePaga=({pageSize,currentPage})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    getList();
  }
  const reset=()=>{
    
    xiangmu.value = [];
     pickerValue.value = [start, end];

    xmItemRef.value.reset();
    getList();
  }
  let isLoadData=false;
  const getList=()=>{
    gdmkJson.chartExtRequest.pageSize=_pageSize
    gdmkJson.chartExtRequest.goPage=_currentPage
    const startDate = formatDate(pickerValue.value[0])
    const endDate = formatDate(pickerValue.value[1])  
    const projectNames= [...new Set(xiangmu.value.map(e=>e[1]))]

   let _filterData=JSON.parse(JSON.stringify(filterDataCopy));
   _filterData[0].value=projectNames
   _filterData[1].value=[startDate]
   _filterData[2].value=[startDate]
   _filterData[3].value=[startDate]
   _filterData[4].value=[endDate]
   _filterData[5].value=[endDate]
   _filterData[6].value=[endDate]
   _filterData[7].value=[endDate]
   _filterData[8].value=[endDate]

    if(projectNames.length) {
      _filterData[0].value=projectNames
    }
    else{
      _filterData.shift()
      return ElMessage.warning("请选择项目！")
    }
    loadingData.value = true

    gdmkJson.chartExtRequest.filter=_filterData;

    if(isLoadData) {
     cancelMap['/chartData/getData']()
    }
    isLoadData=true;
    getDataFilter(gdmkJson).then(res=>{
      res.title=title;
      chart.value=res;
      isLoadData=false;

        leftList.total=res.totalItems;
        
        let dataObj= filterData({
    "dq": "项目所属大区",
    "xmlc": "项目名称",
    "mk": "模块",
    "xxcl-bs": "报事数",
    "xxcl-cl": "处理数",
    "xxcl-cll": "信息处理率",
    "hfmyd-hfs": "回访数",
    "hfmyd-wpj": "未评价数",
    "hfmyd-bmy": "不满意数",
    "hfmyd-mys": "满意数",
    "hfmyd-hfmyd": "回访满意度",
    "aqwc-ywc": "应完成",
    "aqwc-ywc1": "已完成",
    "aqwc-wcl": "按期完成率",
    "yqcl-sqwyql": "上期末逾期量",
    "yqcl-bqwyql": "本期末逾期量",
    "yqcl-bhl": "变化量",
    "yqcl-yucll": "逾期处理率",
}, res)
        const mkOrder = ["安全模块", "工程模块", "环境模块", "客服模块", "维修模块"];

        dataObj.sort((a, b) => {
            if (a.dq !== b.dq) {
                return a.dq.localeCompare(b.dq);
            }
            if (a.xmlc !== b.xmlc) {
                return a.xmlc.localeCompare(b.xmlc);
            }
            return mkOrder.indexOf(a.mk) - mkOrder.indexOf(b.mk);
        });
        let array=[];
        let dq=dataObj[0]['dq'];
        let dqIndex=0;
        let mkObj={
          '安全模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
          '工程模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
          '环境模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
          '客服模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
          '维修模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
       
        }
        console.log(dataObj)
        dataObj.forEach((e,index)=>{
            e['yqcl-bhl']=(e['yqcl-sqwyql']||0)-(e['yqcl-bqwyql']||0)
            e['yqcl-yucll']=(e['yqcl-bhl']/(e['yqcl-sqwyql']))||0;
            mkObj[e['mk']]['xxcl-bs']+=parseFloat(e['xxcl-bs'])||0;
            mkObj[e['mk']]['xxcl-cl']+=parseFloat(e['xxcl-cl'])||0;
            mkObj[e['mk']]['hfmyd-hfs']+=parseFloat(e['hfmyd-hfs'])||0;
            mkObj[e['mk']]['hfmyd-wpj']+=parseFloat(e['hfmyd-wpj'])||0;
            mkObj[e['mk']]['hfmyd-bmy']+=parseFloat(e['hfmyd-bmy'])||0;
            mkObj[e['mk']]['hfmyd-mys']+=parseFloat(e['hfmyd-mys'])||0;
            mkObj[e['mk']]['aqwc-ywc']+=parseFloat(e['aqwc-ywc'])||0;
            mkObj[e['mk']]['aqwc-ywc1']+=parseFloat(e['aqwc-ywc1'])||0;
            mkObj[e['mk']]['yqcl-sqwyql']+=parseFloat(e['yqcl-sqwyql'])||0;
            mkObj[e['mk']]['yqcl-bqwyql']+=parseFloat(e['yqcl-bqwyql'])||0;
            mkObj[e['mk']]['yqcl-bhl']+=parseFloat(e['yqcl-bhl'])||0;
            
             if((index+1)%5==0){
               array.push(e)
               let obj={mk:"汇总",className:'huizong'};
               obj['xxcl-bs']=0;
               obj['xxcl-cl']=0;
               obj['xxcl-cll']=0;
               obj['hfmyd-hfs']=0;
               obj['hfmyd-wpj']=0;
               obj['hfmyd-bmy']=0;
               obj['hfmyd-mys']=0;
               obj['hfmyd-hfmyd']=0;  
                obj['aqwc-ywc']=0;
                obj['aqwc-ywc1']=0;
                obj['aqwc-wcl']=0;
                obj['yqcl-sqwyql']=0;
                obj['yqcl-bqwyql']=0;
                obj['yqcl-bhl']=0;
                obj['yqcl-yucll']=0;

               for(let i=index;i>index-5; i--){
                if(dataObj[i]){
                  obj['xxcl-bs']+=parseFloat(dataObj[i]['xxcl-bs'])||0;
                  obj['xxcl-cl']+=parseFloat(dataObj[i]['xxcl-cl'])||0;
                  obj['hfmyd-hfs']+=parseFloat(dataObj[i]['hfmyd-hfs'])||0;
                  obj['hfmyd-wpj']+=parseFloat(dataObj[i]['hfmyd-wpj'])||0;
                  obj['hfmyd-bmy']+=parseFloat(dataObj[i]['hfmyd-bmy'])||0;
                  obj['hfmyd-mys']+=parseFloat(dataObj[i]['hfmyd-mys'])||0;
                  obj['aqwc-ywc']+=parseFloat(dataObj[i]['aqwc-ywc'])||0;
                  obj['aqwc-ywc1']+=parseFloat(dataObj[i]['aqwc-ywc1'])||0;
                  obj['yqcl-sqwyql']+=parseFloat(dataObj[i]['yqcl-sqwyql'])||0;
                  obj['yqcl-bqwyql']+=parseFloat(dataObj[i]['yqcl-bqwyql'])||0;
                  obj['yqcl-bhl']+=parseFloat(dataObj[i]['yqcl-bhl'])||0;

                }
               }
               obj['xxcl-cll']=(obj['xxcl-cl']/obj['xxcl-bs'])||0;
               obj['aqwc-wcl']=(obj['aqwc-ywc1']/obj['aqwc-ywc'])||0;
               obj['hfmyd-hfmyd']=(obj['hfmyd-mys']/(obj['hfmyd-mys']+obj['hfmyd-bmy']))||0;  
               obj['yqcl-yucll']=(obj['yqcl-bhl']/obj['yqcl-sqwyql'])||0;

               array.push(obj)


             }else{
              array.push(e)
             }

        //    if((dataObj[index+1]&&dataObj[index+1]['dq']!=dq)||index==dataObj.length-1){
        //     // console.log(array)
        //     if(index==dataObj.length-1){
        //       dq=e['dq']
        //     }
        //       let obj={xmlc:dq, mk:'合计',className:"heji"}
        //       obj['xxcl-bs']=0;
        //        obj['xxcl-cl']=0;
        //        obj['xxcl-cll']=0;
        //        obj['hfmyd-hfs']=0;
        //        obj['hfmyd-wpj']=0;
        //        obj['hfmyd-bmy']=0;
        //        obj['hfmyd-mys']=0;
        //        obj['hfmyd-hfmyd']=0;  
        //         obj['aqwc-ywc']=0;
        //         obj['aqwc-ywc1']=0;
        //         obj['aqwc-wcl']=0;
        //         obj['yqcl-sqwyql']=0;
        //         obj['yqcl-bqwyql']=0;
        //         obj['yqcl-bhl']=0;
        //         obj['yqcl-yucll']=0;

        //       for(let i=index;i>dqIndex; i--){
        //         if(dataObj[i]){
        //           obj['xxcl-bs']+=parseFloat(dataObj[i]['xxcl-bs'])||0;
        //           obj['xxcl-cl']+=parseFloat(dataObj[i]['xxcl-cl'])||0;
        //           obj['hfmyd-hfs']+=parseFloat(dataObj[i]['hfmyd-hfs'])||0;
        //           obj['hfmyd-wpj']+=parseFloat(dataObj[i]['hfmyd-wpj'])||0;
        //           obj['hfmyd-bmy']+=parseFloat(dataObj[i]['hfmyd-bmy'])||0;
        //           obj['hfmyd-mys']+=parseFloat(dataObj[i]['hfmyd-mys'])||0;
        //           obj['aqwc-ywc']+=parseFloat(dataObj[i]['aqwc-ywc'])||0;
        //           obj['aqwc-ywc1']+=parseFloat(dataObj[i]['aqwc-ywc1'])||0;
        //           obj['yqcl-sqwyql']+=parseFloat(dataObj[i]['yqcl-sqwyql'])||0;
        //           obj['yqcl-bqwyql']+=parseFloat(dataObj[i]['yqcl-bqwyql'])||0;
        //           obj['yqcl-bhl']+=parseFloat(dataObj[i]['yqcl-bhl'])||0;
        //         }
        //       }
        //       obj['xxcl-cll']=(obj['xxcl-cl']/obj['xxcl-bs'])||0;
        //        obj['aqwc-wcl']=(obj['aqwc-ywc1']/obj['aqwc-ywc'])||0;
        //        obj['hfmyd-hfmyd']=(obj['hfmyd-mys']/(obj['hfmyd-mys']+obj['hfmyd-bmy']))||0;  
        //        obj['yqcl-yucll']=(obj['yqcl-sqwyql']/obj['yqcl-bhl'])||0;


        //       array.push(obj)

        //        for (const key in mkObj) {
        //          let mk=mkObj[key];

        //          mk['xxcl-cll'] = (mk['xxcl-cl'] / mk['xxcl-bs']) || 0;
 
        //          mk['hfmyd-hfmyd'] = (mk['hfmyd-mys'] / (mk['hfmyd-mys'] + mk['hfmyd-bmy'])) || 0;

        //          mk['aqwc-wcl'] = (mk['aqwc-ywc1'] / mk['aqwc-ywc']) || 0;
     
        //          mk['yqcl-yucll'] = (mk['yqcl-sqwyql'] / mk['yqcl-bhl']) || 0;
        //          mkObj[key].mk=key;
                
        //          array.push(mkObj[key])

        //        }




        //       dq=dataObj[index+1]?dataObj[index+1]['dq']:e['dq'];
        //       dqIndex=index

        //       mkObj={
        //   '安全模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
        //   '工程模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
        //   '环境模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
        //   '客服模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
        //   '维修模块':{'xxcl-bs':0,'xxcl-cl':0,'xxcl-cll':0,'hfmyd-hfs':0,'hfmyd-wpj':0,'hfmyd-bmy':0,'hfmyd-mys':0,'hfmyd-hfmyd':0,'aqwc-ywc':0,'aqwc-ywc1':0,'aqwc-wcl':0,'yqcl-sqwyql':0,'yqcl-bqwyql':0,'yqcl-bhl':0,'yqcl-yucll':0,className:"heji"},
       
        // }
        //    }
        })
        leftList.list=array;
        loadingData.value = false
    })
      
  
  }
  
  shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
    loading.value = true
  })
  window.addEventListener('resize', () => {
    let screenWidth = window.innerWidth
    let screenHeight = window.innerHeight
    if (isMobile()) {
    } else {
      const s = Math.min(screenWidth / 1920, screenHeight / 1080) // 选择较小的比例，以防止超出视口
      let rootFontSize = 10 * s
      document.documentElement.style.fontSize = rootFontSize + 'px'
    }
  })
  onMounted(async () => {
    document.title = title
    console.log('onMounted')
    if (isMobile()) {
      let screenWidth = window.innerWidth
      const s = screenWidth / 750 // 选择较小的比例，以防止超出视口
      document.documentElement.style.fontSize = 16 + 'px'
      let view = document.getElementById('viewport')
      view.content = `width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
    }
    window.dispatchEvent(new Event('resize'))
  })
  </script>
  
  <style lang="less">
  .ed-loading-mask {
    background: rgba(0, 0, 0, 0);
  }
  html,
  body,
  .body {
    background-color: white;
    height: 100%;
  }
  @font-face {
    font-family: YouSheBiaoTiHei;
    src: url('../assets/YouSheBiaoTiHei-2.ttf');
  }
  .ed-cascader-panel{
      .ed-cascader-node{
      padding: 0 30px 0 20px;
      }
    }
    .ed-select-dropdown{
      max-width: 300px;
    }
  </style>
  <style lang="less" scoped>
  html,
  body,
  .body {
    background-color: rgba(236, 238, 248, 1);
  }
  .herder {
    width: 100%;
    height: 8rem;
    background: url('../assets/khhxbb/header.svg') no-repeat;
    background-size: 100% 100%;
    display: flex;
    justify-content: center;
    .text {
      width: 50rem;
      height: 5rem;
      font-family: YouSheBiaoTiHei;
      font-size: 4.2rem;
      font-weight: 400;
      color: white;
      text-align: center;
      // background: url('./assets/xsj/herderText.svg') no-repeat;
      // background-size: 100% 100%;
      // margin-top: 2.5rem;
    }
  }
  .body {
    position: relative;
    // background: url('./assets/xsj/bg.svg') no-repeat;
    background-size: 100% 100%;
    width: 100vw;
    height: 100vh;
  
  }
  .search {
    display: flex;
    gap: 2rem;
    margin-bottom: 2rem;
    justify-content: space-between;
  }
  .selectcon-body {
    display: flex;
    gap: 1rem;
    flex-wrap: wrap;

  }
  .selectcon-btn{
    display: flex;
    gap: 1rem;
  }
  .selectcon {
    display: flex;
    align-items: center;
    font-size: 14px;
    gap: 1rem;
    color: #000;
    .name {
      white-space: nowrap;
      // width: 7rem;
      // pointer-events: none;
    }
  }
  .content {
    display: flex;
    padding: 0 4rem 1.5rem 4rem;
    // gap: 2rem;
    margin-top: 2rem;
    flex-direction: column;
  }
  .isMobile {
    .content {
      margin-top: 0rem;
      padding:2rem 2rem 0;
      .one{
        width: 100%;
      }
      .center{
        padding-bottom: 0;
        :deep(.selectcon-body){
          flex-wrap: wrap;
          gap: 1rem;
          .zhankai{
            position: absolute;
            right: 0;
            bottom: -.7rem;
          }
          .name{
            min-width: 60px;
          }
         
        }
        :deep(.ed-collapse-item__header){
            align-items:flex-end;
            height: auto;
          }
      }
  
    }
  }
  </style>