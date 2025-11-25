<template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text">{{title}}</div>
      </div>
  
       <div class="content">
          <Base :loadingData="loadingData" :leftList="leftList" height="70vh" @change="changePaga">
            <div class="search">
              <div class="selectcon-body">

                    <xmItem @change="xmItemChange" ref="xmItemRef"></xmItem>
                    <div class="selectcon" @click.stop>
                        <div class="name">姓名</div>
                        <el-input v-model="name" @input="getList" clearable placeholder="请输入"></el-input>
                      </div>
                      <div class="selectcon" @click.stop>
                        <div class="name">身份证号</div>
                        <el-input v-model="card" @input="getList" clearable placeholder="请输入"></el-input>
                      </div>
                      <div class="selectcon" @click.stop>
                        <div class="name">手机号</div>
                        <el-input v-model="phone" @input="getList" clearable placeholder="请输入"></el-input>
                      </div>
                      <div class="selectcon" @click.stop>
                        <div class="name">备注</div>
                        <el-input v-model="remarks" @input="getList" clearable placeholder="请输入"></el-input>
                      </div>
                      <div class="selectcon" @click.stop>
                        <div class="name">附加说明</div>
                        <el-input v-model="fujia" @input="getList" clearable placeholder="请输入"></el-input>
                      </div>
                      <div class="selectcon" @click.stop>
                        <div class="name">房间</div>
                        <el-input v-model="fangjian" @input="getList" clearable placeholder="请输入"></el-input>
                      </div>
                      <div class="selectcon" @click.stop>
                        <div class="name">客户等级</div>
                        <el-select v-model="yhdj" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in valueKhdjOptions" :key="index" :label="item.label" :value="item.value"></el-option>
                        </el-select>   
                      </div>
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
  import {filterData,formatNumber,formatNumber2} from '@/views/customPage/utils'
  import yzxxJson  from "@/views/customPage/json/400/yzxx.json";
import xmItem from "../component/400/xmItem.vue"
import { service ,cancelMap} from '@/config/axios/service'
 import ExportBtn from "@/views/customPage/component/400/export.vue"
 import { ElMessage } from 'element-plus-secondary'

 const filterDataCopy=JSON.parse(JSON.stringify(yzxxJson.chartExtRequest.filter))

  const title='400-业主信息'
  const loading = ref(false)
  const loadingData = ref(true)
  const mobile = ref(isMobile())

  const chart=ref(null);

  const phone=ref('');
  const card=ref('');
  const name=ref('');
  const fujia=ref('');
  const fangjian=ref('');
  const yhdj=ref([]);
  const remarks=ref('');
  const xiangmu=ref([]);
  const optionsXm=ref([
    // { value: '1',label: '项目1'},
    // { value: '2',label: '项目2'},
    // { value: '3',label: '项目3'},
  ])
  const valueKhdjOptions=ref([
  { value: '一级', label: '一级' },
  { value: '二级', label: '二级' },
  { value: '三级', label: '三级' },
]);
  const xmItemRef=ref(null);

  const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }
  let leftList=reactive({
      headerKey:"name",
      header:[
            {"key": "xmlc", "name": "项目名称" },
            {"key": "ld", "name": "楼栋"},
            {"key": "dy", "name": "单元"},
            {"key": "lc", "name": "楼层"},
            {"key": "fwgj", "name": "房屋格局"},
            {"key": "fj", "name": "房间"},
            {"key": "jzmj", "name": "建筑面积"},
            {"key": "yzxm", "name": "业主姓名"},
            {"key": "yzxm1", "name": "是否主业主"},
            {"key": "xb", "name": "性别"},
            {"key": "lxdh", "name": "联系电话"},
            {"key": "sjhm", "name": "手机号码"},
            {"key": "sfzh", "name": "身份证号"},
            {"key": "gzdw", "name": "工作单位"},
            {"key": "zy", "name": "职业"},
            {"key": "yhdj", "name": "用户等级"},
            {"key": "xyd", "name": "信用度"},
            {"key": "fcxz", "name": "房产性质"},
            {"key": "fwzt", "name": "房屋状态"},
            {"key": "yyzygx", "name": "与业主关系"},
            {"key": "yzlxrxm", "name": "业主联系人姓名"},
            {"key": "yzlxrdh", "name": "业主联系人电话"},
            {"key": "bz", "name": "备注"},
            {"key": "ff", "name": "附加说明"},
      ],
      total:null,
      list:[
        // {xm:"心愿1",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
        // {xm:"心愿2",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
        // {xm:"心愿3",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
        // {xm:"心愿4",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
        // {xm:"心愿5",mk:"安全",xxclBsu:10,xxclCls:20,xxclXxcll:30},
      ]
     }
  )
  let _pageSize=100,_currentPage=1;
  const changePaga=({pageSize,currentPage,isInitial})=>{
    _pageSize = pageSize;
    _currentPage = currentPage;
    if (!isInitial) {
      getList();
    }
  }
  const reset=()=>{
    
    xiangmu.value = [];
    name.value = '';
    card.value = '';
    phone.value = '';
    xmItemRef.value.reset();
    getList();
  }
  let isLoadData=false;

  const getList=()=>{
    yzxxJson.chartExtRequest.pageSize=_pageSize
    yzxxJson.chartExtRequest.goPage=_currentPage

    const projectNames= [...new Set(xiangmu.value.map(e=>e[4]))]
    const filter=[]



    if(projectNames.length){
      filterDataCopy[0].value=projectNames;
      filter.push(filterDataCopy[0])
    }else{
      return ElMessage.warning("请选择项目！")

    }
    loadingData.value = true

    if(name.value){
      filterDataCopy[1].value=[name.value];
      filter.push(filterDataCopy[1])
    }
    if(card.value){
      filterDataCopy[2].value=[card.value];
      filter.push(filterDataCopy[2])
    }
    if(phone.value){
      filterDataCopy[3].value=[phone.value];
      filter.push(filterDataCopy[3])
    }
    if(fujia.value){
      filterDataCopy[4].value=[fujia.value];
      filter.push(filterDataCopy[4])
    }
    if(remarks.value){
      filterDataCopy[5].value=[remarks.value];
      filter.push(filterDataCopy[5])
    }
    if(fangjian.value){
      filterDataCopy[6].value=[fangjian.value];
      filter.push(filterDataCopy[6])
    }
    if(yhdj.value.length){
      filterDataCopy[7].value=yhdj.value;
      filter.push(filterDataCopy[7])
    }
    yzxxJson.chartExtRequest.filter=filter

    if(isLoadData) {
     cancelMap['/chartData/getData']()
    }
    isLoadData=true;

    getDataFilter(yzxxJson).then(res=>{
      res.title=title;
      chart.value=res;
        leftList.total=res.totalItems;
              isLoadData=false;

        let dataObj= filterData(null, res)
        console.log(dataObj)
        // dataObj.forEach(e=>{
        //     if(e['性别']=='1'){
        //         e['性别']='男'
        //     }else if(e['性别']=='2'){
        //         e['性别']='女'
        //     }else{
        //         e['性别']='未知'
        //     }
        // })
        leftList.list=dataObj;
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
    background-color: rgba(236, 238, 248, 1);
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
      width: 45rem;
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