<template>
    <div class="body" v-if="loading" :class="{ isMobile: mobile }">
      <div class="herder" v-if="!mobile">
        <div class="text">{{title}}</div>
      </div>
  
       <div class="content">
          <Base :loadingData="loadingData" :leftList="leftList" height="60vh" @change="changePaga">
            <div class="search">
              <div class="selectcon-body">
              <xmItem @change="xmItemChange" ref='xmItemRef'></xmItem>
                    <div class="selectcon" @click.stop>
                        <div class="name">开始/结束时间</div>
                          <el-date-picker
                          v-model="pickerValue"
                          type="daterange"
                       start-placeholder="开始时间"
                          end-placeholder="结束时间"
                          size="default"
                        @change="getList"
                          style="width: 300px"
                         /> 
                    </div>
                    <div class="selectcon" @click.stop>
                        <div class="name">是否逾期</div>
                        <el-select v-model="valueYq" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option label="未逾期" value="未逾期"></el-option>
                          <el-option label="已逾期" value="已逾期"></el-option>
                        </el-select>
                    </div>

                    <div class="selectcon" @click.stop>
                        <div class="name">单据编号</div>
                        <el-input v-model="valueDjbh" @input="getList" clearable placeholder="请输入"></el-input>
                    </div>
                    <div class="selectcon" @click.stop>
                        <div class="name">单据内容</div>
                        <el-input v-model="valueDjnr" @input="getList" clearable placeholder="请输入"></el-input>
                    </div>
                    <div class="selectcon" @click.stop>
                        <div class="name">客户名称</div>
                        <el-input v-model="valueKhmc" @input="getList" clearable placeholder="请输入"></el-input>
                    </div>
                    <div class="selectcon" @click.stop>
                        <div class="name">工单类别</div>
                        <!-- <el-select v-model="valueGdlb" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in valueGdlbOptions" :key="index" :label="item.label" :value="item.value"></el-option>
                        </el-select>    -->
                        <el-cascader :options="optionsXm" :props="{ multiple: true }"  collapse-tags
                            :max-collapse-tags="2"
                            placeholder="请选择工单类别"
                            clearable
                            filterable
                            v-model="valueGdlb"
                            @change="getList"
                            style="width: 300px"
                        
                            class="cascader"></el-cascader>
                     </div>
                     <!-- <div class="selectcon" @click.stop>
                        <div class="name">单据类别</div>
                        <el-select v-model="valueDjlb" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in valueDjlbOptions" :key="index" :label="item.label" :value="item.value"></el-option>
                        </el-select>   
                     </div> -->
                     <div class="selectcon" @click.stop>
                        <div class="name">制单人</div>
                        <el-input v-model="valueZdr" @input="getList" clearable placeholder="请输入"></el-input>
                    </div>
                    <div class="selectcon" @click.stop>
                        <div class="name">电话号码</div>
                        <el-input v-model="valuePhone" @input="getList" clearable placeholder="请输入"></el-input>
                    </div>
                    <div class="selectcon" @click.stop>
                        <div class="name">客户等级</div>
                        <el-select v-model="valueKhdj" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in valueKhdjOptions" :key="index" :label="item.label" :value="item.value"></el-option>
                        </el-select>   
                     </div>
                     <div class="selectcon" @click.stop>
                        <div class="name">信用度</div>
                        <el-select v-model="valueXyd" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in valueXydOptions" :key="index" :label="item.label" :value="item.value"></el-option>
                        </el-select>   
                     </div>
                     <div class="selectcon" @click.stop>
                        <div class="name">完成时间</div>
                          <el-date-picker
                          v-model="wanchengTimeValue"
                          type="daterange"
                          start-placeholder="开始时间"
                          end-placeholder="结束时间"
                          size="default"
                        @change="getList"
                          style="width: 200px"
                         /> 
                    </div>
                    <div class="selectcon" @click.stop>
                        <div class="name">回访时间</div>
                          <el-date-picker
                          v-model="huifangTimeValue"
                          type="daterange"
                          start-placeholder="开始时间"
                          end-placeholder="结束时间"
                          size="default"
                        @change="getList"
                          style="width: 200px"
                         /> 
                    </div>
                    <div class="selectcon" @click.stop>
                        <div class="name">按期应完成时间</div>
                          <el-date-picker
                          v-model="aqTimeValue"
                          type="daterange"
                          start-placeholder="开始时间"
                          end-placeholder="结束时间"
                          size="default"
                        @change="getList"
                          style="width: 200px"
                         /> 
                    </div>
                                         <div class="selectcon" @click.stop>
                        <div class="name">来源</div>
                        <el-select v-model="valueLy" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in valueLyOptions" :key="index" :label="item.label" :value="item.value"></el-option>
                        </el-select>   
                     </div>
                     <div class="selectcon" @click.stop>
                        <div class="name">工单状态</div>
                        <el-select v-model="valueZtlb" @change="getList"
                        multiple
                        collapse-tags
                         placeholder="请选择" class="select" clearable>
                          <el-option v-for="(item,index) in valueZtlbOptions" :key="index" :label="item.label" :value="item.value"></el-option>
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
  import {filterData,formatNumber,formatNumber2,getCurrentMonthFirstAndLastDay,formatDate} from '@/views/customPage/utils'
  import gdmxJson  from "@/views/customPage/json/400/gdmx.json";
  import gdlbJson  from "@/views/customPage/json/400/gdlb.json";
  import djlbJson  from "@/views/customPage/json/400/djlb.json";
  import xmItem from "../component/400/xmItem.vue"
  import { service ,cancelMap} from '@/config/axios/service'
  import ExportBtn from "@/views/customPage/component/400/export.vue"
  const chart=ref(null);

  const filterDataCopy=JSON.parse(JSON.stringify(gdmxJson.chartExtRequest.filter))
  const title='400-工单查询明细表'
  const loading = ref(false)
  const loadingData = ref(true)
  const mobile = ref(isMobile())

  const valueDjbh=ref('');
  const valueDjnr=ref('');
  const valueKhmc=ref('');
  const xiangmu=ref([]);
const valueGdlb=ref([]);
const valueYq=ref('')
const valueDjlb=ref([]);
const valueZdr=ref('');
const valuePhone=ref('')
const valueKhdj=ref([]);
const valueXyd=ref([]);
const wanchengTimeValue=ref('');
const huifangTimeValue=ref('');
const aqTimeValue=ref('');
const valueLy=ref([]);
const valueZtlb=ref([]);

const valueLyOptions=ref([
  { value: '客服前台', label: '客服前台' },
  { value: '400', label: '400' },
  { value: '员工App', label: '员工App' },
  { value: '代客录单', label: '代客录单' },
  { value: '巡检报单', label: '巡检报单' },
  { value: 'C端App', label: 'C端App' },
  { value: 'C端微信', label: 'C端微信' },
  { value: '企业微信', label: '企业微信' },
]);
const valueZtlbOptions=ref([
  { value: 'prepare_confirm', label: '待确认' },
  { value: 'prepare_dispatch', label: '待派单' },
  { value: 'prepare_receive', label: '待接单' },
  { value: 'prepare_begin', label: '待开始' },
  { value: 'processing', label: '进行中' },
  { value: 'prepare_audit', label: '待审核' },
  { value: 'prepare_evaluate', label: '待评价' },
  { value: 'prepare_visit', label: '待回访' },
  { value: 'prepare_close', label: '待关闭' },
  { value: 'closed', label: '已关闭' },
]);
const valueDjlbOptions=ref([

]);
const valueKhdjOptions=ref([
  { value: '一级', label: '一级' },
  { value: '二级', label: '二级' },
  { value: '三级', label: '三级' },
]);
const valueXydOptions=ref([
  { value: 'A级', label: 'A级' },
  { value: 'B级', label: 'B级' },
  { value: 'C级', label: 'C级' },
  { value: 'D级', label: 'D级' },
  { value: 'E级', label: 'E级' },
]);
const valueGdlbOptions=ref([

]);
const optionsXm=ref(
  [
    {label:"全部",value:"全部",children:
    [
    {
        "label": "日常维修-客区",
        "value": "日常维修-客区",
        "children": [
            {
                "label": "送水电",
                "value": "送水电"
            },
            {
                "label": "其他设施",
                "value": "其他设施"
            },
            {
                "label": "智能化",
                "value": "智能化"
            },
            {
                "label": "强电",
                "value": "强电"
            },
            {
                "label": "给排水",
                "value": "给排水"
            },
            {
                "label": "暖气",
                "value": "暖气",
                "children": [
                    {
                        "label": "暖气不热",
                        "value": "暖气不热"
                    },
                    {
                        "label": "暖气漏水",
                        "value": "暖气漏水"
                    }
                ]
            }
        ]
    },
    {
        "label": "日常维修-公区",
        "value": "日常维修-公区",
        "children": [
            {
                "label": "电梯",
                "value": "电梯"
            },
            {
                "label": "单元门",
                "value": "单元门"
            },
            {
                "label": "公区灯",
                "value": "公区灯"
            },
            {
                "label": "办公设备",
                "value": "办公设备"
            },
            {
                "label": "送水电",
                "value": "送水电"
            },
            {
                "label": "其他设施",
                "value": "其他设施"
            },
            {
                "label": "中央空调",
                "value": "中央空调"
            },
            {
                "label": "消防报警",
                "value": "消防报警"
            },
            {
                "label": "智能化",
                "value": "智能化"
            },
            {
                "label": "强电",
                "value": "强电"
            },
            {
                "label": "给排水",
                "value": "给排水"
            },
            {
                "label": "暖气",
                "value": "暖气",
                "children": [
                    {
                        "label": "暖气不热",
                        "value": "暖气不热"
                    },
                    {
                        "label": "暖气漏水",
                        "value": "暖气漏水"
                    }
                ]
            }
        ]
    },
    {
        "label": "环境服务",
        "value": "环境服务",
        "children": [
            {
                "label": "公区保洁",
                "value": "公区保洁"
            },
            {
                "label": "垃圾清运",
                "value": "垃圾清运"
            },
            {
                "label": "公区绿化",
                "value": "公区绿化"
            },
            {
                "label": "园区消杀",
                "value": "园区消杀"
            },
            {
                "label": "服务态度",
                "value": "服务态度"
            },
            {
                "label": "其他协调",
                "value": "其他协调"
            }
        ]
    },
    {
        "label": "客户服务",
        "value": "客户服务",
        "children": [
            {
                "label": "邻里协调",
                "value": "邻里协调"
            },
            {
                "label": "装修服务",
                "value": "装修服务"
            },
            {
                "label": "收费协调",
                "value": "收费协调"
            },
            {
                "label": "服务态度",
                "value": "服务态度"
            },
            {
                "label": "其他协调",
                "value": "其他协调"
            }
        ]
    },
    {
        "label": "安全服务",
        "value": "安全服务",
        "children": [
            {
                "label": "车辆管理",
                "value": "车辆管理"
            },
            {
                "label": "安全事件",
                "value": "安全事件"
            },
            {
                "label": "蹭车协调",
                "value": "蹭车协调"
            },
            {
                "label": "门岗把控",
                "value": "门岗把控"
            },
            {
                "label": "服务态度",
                "value": "服务态度"
            }
        ]
    },
    {
        "label": "第三方报事",
        "value": "第三方报事",
        "children": [
            {
                "label": "其他协调",
                "value": "其他协调"
            },
            {
                "label": "第三方报事",
                "value": "第三方报事"
            }
        ]
    },
    {
        "label": "置业工程",
        "value": "置业工程",
        "children": [
            {
                "label": "建筑防水",
                "value": "建筑防水"
            },
            {
                "label": "土建维修",
                "value": "土建维修"
            },
            {
                "label": "门窗",
                "value": "门窗"
            },
            {
                "label": "强电",
                "value": "强电"
            },
            {
                "label": "给排水",
                "value": "给排水"
            },
            {
                "label": "公共设施",
                "value": "公共设施"
            },
            {
                "label": "消防",
                "value": "消防"
            },
            {
                "label": "质保期自查",
                "value": "质保期自查"
            }
        ]
    },

    {
        "label": "置业报事",
        "value": "置业报事",
        "children": [
            {
                "label": "置业报事",
                "value": "置业报事"
            }
        ]
    },
    {
        "label": "投诉",
        "value": "投诉",
        "children": [
            {
                "label": "客服服务",
                "value": "客服服务"
            },
            {
                "label": "安全服务",
                "value": "安全服务"
            },
            {
                "label": "维修服务",
                "value": "维修服务"
            },
            {
                "label": "环境服务",
                "value": "环境服务"
            },
            {
                "label": "工程维修",
                "value": "工程维修"
            },
            {
                "label": "员工投诉",
                "value": "员工投诉"
            },
            {
                "label": "社区增值",
                "value": "社区增值"
            }
        ]
    },
    {
        "label": "建议",
        "value": "建议",
        "children": [
            {
                "label": "维修服务",
                "value": "维修服务"
            },
            {
                "label": "环境服务",
                "value": "环境服务"
            },
            {
                "label": "安全服务",
                "value": "安全服务"
            },
            {
                "label": "客服服务",
                "value": "客服服务"
            },
            {
                "label": "工程服务",
                "value": "工程服务"
            }
        ]
    },
    {
        "label": "咨询",
        "value": "咨询",
        "children": [
            {
                "label": "周边环境",
                "value": "周边环境"
            },
            {
                "label": "项目报备",
                "value": "项目报备"
            },
            {
                "label": "便民服务",
                "value": "便民服务"
            },
            {
                "label": "其他",
                "value": "其他"
            }
        ]
    },
    {
        "label": "其他报事",
        "value": "其他报事",
        "children": [
            {
                "label": "人员核实放行",
                "value": "人员核实放行"
            },
            {
                "label": "送桶装水",
                "value": "送桶装水"
            },
            {
                "label": "表扬",
                "value": "表扬",
                "children": [
                    {
                        "label": "维修模块",
                        "value": "维修模块"
                    },
                    {
                        "label": "客服模块",
                        "value": "客服模块"
                    },
                    {
                        "label": "其他模块",
                        "value": "其他模块"
                    },
                    {
                        "label": "安全模块",
                        "value": "安全模块"
                    },
                    {
                        "label": "环境模块",
                        "value": "环境模块"
                    }
                ]
            },
            {
                "label": "代收快递",
                "value": "代收快递"
            },
            {
                "label": "其他报事",
                "value": "其他报事"
            },
            {
                "label": "社区增值",
                "value": "社区增值",
                "children": [
                    {
                        "label": "房产中介",
                        "value": "房产中介"
                    },
                    {
                        "label": "社区团购",
                        "value": "社区团购"
                    },
                    {
                        "label": "家电维修",
                        "value": "家电维修"
                    },
                    {
                        "label": "家政服务",
                        "value": "家政服务"
                    },
                    {
                        "label": "家装服务",
                        "value": "家装服务"
                    },
                    {
                        "label": "水卡充值",
                        "value": "水卡充值"
                    }
                ]
            }
        ]
    }
]}])

const { start, end } = getCurrentMonthFirstAndLastDay();
const pickerValue = ref([start, end]);
const xmItemRef=ref(null);
const xmItemChange = (newValue) => {
    xiangmu.value = newValue;
    getList();
  }

const dataFilterTable=(e)=>{
       return (e==null||e==undefined||e=='')?'':Math.round(e*100)+"%"
}
  let leftList=reactive({
      headerKey:"name",
      header:[
    { "key": "ly", "name": "来源" },
    { "key": "zz", "name": "组织" },
    { "key": "xqmc", "name": "小区名称" },
    { "key": "gdlb", "name": "工单类别" },
    { "key": "djlb", "name": "单据类别" },
    { "key": "djzt", "name": "单据状态" },
    { "key": "djbh", "name": "单据编号" },
    { "key": "zdsj", "name": "制单时间" },
    { "key": "hfsj", "name": "回访时间" },
    { "key": "khmc", "name": "客户名称" },
    { "key": "khdj", "name": "客户等级" },
    { "key": "xyd", "name": "信用度" },
    { "key": "qfdj", "name": "欠费等级" },
    { "key": "clsx", "name": "处理时限" },
    { "key": "fwmc", "name": "房屋名称" },
    { "key": "djnr", "name": "单据内容" },
    { "key": "lxdh", "name": "联系电话" },
    { "key": "jdsj", "name": "接单时间" },
    { "key": "jdr", "name": "接单人" },
    { "key": "wcsj", "name": "完成时间" },
    { "key": "aqywcjsj", "name": "按期应完成时间" },
    { "key": "wcqk", "name": "完成情况" },
    { "key": "hfqk", "name": "回访情况" },
    { "key": "hfmyd", "name": "回访满意度" },
    { "key": "gjjl", "name": "跟进记录" },
    { "key": "dbcs", "name": "督办次数" },
    { "key": "dbxx", "name": "督办信息" },
    { "key": "sfyy", "name": "是否逾期" },
    { "key": "sjxs", "name": "时间(小时)" }
]    ,
      total:null,
      list:[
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
     pickerValue.value = [start, end];
    valueYq.value = '';
    valueDjbh.value = '';
    valueDjnr.value = '';
    valueKhmc.value = '';
    valueGdlb.value = [];
    valueDjlb.value = [];
    valueZdr.value = '';
    valuePhone.value = '';
    valueKhdj.value = [];
    valueXyd.value = [];
    wanchengTimeValue.value = '';
    huifangTimeValue.value = '';
    aqTimeValue.value = '';
    valueLy.value = [];
    valueZtlb.value = [];

    xmItemRef.value.reset();
    getList();
  }
  let isLoadData=false;
  const getList=()=>{
    gdmxJson.chartExtRequest.pageSize=_pageSize
    gdmxJson.chartExtRequest.goPage=_currentPage
    const startDate = formatDate(pickerValue.value[0])
    const endDate = formatDate(pickerValue.value[1])  
    const projectNames= [...new Set(xiangmu.value.map(e=>e[4]))]
    const filter=[]
    filterDataCopy[0].value=[startDate];
    filterDataCopy[1].value=[endDate];

    filter.push(filterDataCopy[0])
    filter.push(filterDataCopy[1])

  
    if(projectNames.length){
      filterDataCopy[2].value=projectNames;
      filter.push(filterDataCopy[2])
    }else{
      return ElMessage.warning("请选择项目！")

    }
    console.log(filterDataCopy)
    loadingData.value = true
    if(valueYq.value.length){
      filterDataCopy[3].value=valueYq.value;
      filter.push(filterDataCopy[3])
    }

    if(valueDjbh.value){
      filterDataCopy[4].value=[valueDjbh.value];
      filter.push(filterDataCopy[4])

    }
    if(valueDjnr.value){
      filterDataCopy[5].value=[valueDjnr.value];
      filter.push(filterDataCopy[5])
    }
    if(valueKhmc.value){
      filterDataCopy[6].value=[valueKhmc.value];
      filter.push(filterDataCopy[6])
    }
    if(valueGdlb.value.length){
      console.log(valueGdlb.value,filterDataCopy)
      filterDataCopy[7].value=[...new Set(valueGdlb.value.map(e=>e[1]))];
      filter.push(filterDataCopy[7])
    }
 
    if(valueZdr.value){
      filterDataCopy[8].value=[valueZdr.value];
      filter.push(filterDataCopy[8])
    }
    if(valuePhone.value){
      filterDataCopy[9].value=[valuePhone.value];
      filter.push(filterDataCopy[9])
    }
    if(valueKhdj.value.length){
      filterDataCopy[10].value=valueKhdj.value;
      filter.push(filterDataCopy[10])
    }
    if(valueXyd.value.length){
      filterDataCopy[11].value=valueXyd.value;
      filter.push(filterDataCopy[11])
    }
    if(wanchengTimeValue.value){
      filterDataCopy[12].value=wanchengTimeValue.value.map(e=>e.getTime());
      filter.push(filterDataCopy[12])
    }
    if(huifangTimeValue.value){
      filterDataCopy[13].value=huifangTimeValue.value.map(e=>e.getTime());
      filter.push(filterDataCopy[13])
    }
    if(aqTimeValue.value){
      filterDataCopy[14].value=aqTimeValue.value.map(e=>e.getTime());
      filter.push(filterDataCopy[14])
    }
    if(valueLy.value.length){
      filterDataCopy[15].value=valueLy.value;
      filter.push(filterDataCopy[15])
    }
    if(valueZtlb.value.length){
      filterDataCopy[16].value=[valueZtlb.value.map(e=>`'${e}'`).toString()];
      filter.push(filterDataCopy[16])
    }
    if(valueGdlb.value.length){
      console.log(valueGdlb.value,filterDataCopy)
      filterDataCopy[17].value=[...new Set(valueGdlb.value.map(e=>e[2]).concat(valueGdlb.value.map(e=>e[3]).filter(e=>e)))];
      filter.push(filterDataCopy[17])
    }
    gdmxJson.chartExtRequest.filter=filter

 
    
    if(isLoadData) {
     cancelMap['/chartData/getData']()
    }
    isLoadData=true;
    getDataFilter(gdmxJson).then(res=>{
      isLoadData=false;
      res.title=title;
      chart.value=res;
        leftList.total=res.totalItems;
        
        let dataObj= filterData(null, res)

        console.log(dataObj)
  
      
        leftList.list=dataObj;
        loadingData.value = false
    })
      
  
  }
  
  shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
    loading.value = true

    getDataFilter(gdlbJson).then(res=>{
        let dataObj= filterData({
          value:'work_type_parent_name',
          label:'work_type_parent_name',
        }, res)
        valueGdlbOptions.value=dataObj
 })
 getDataFilter(djlbJson).then(res=>{
        let dataObj= filterData({
          value:'name',
          label:'name',
        }, res)
        valueDjlbOptions.value=dataObj
 })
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
          display: flex;  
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