<template>
    <div class="con">
        <div class="left">
            <Title text="认证率排名" icon="icon_rzlpm"  :dateData="dateData" @changeDate="changeDate1"></Title>
            <div class="fill" v-loading="loadingArr[0]">
                <div class="top">
                    <el-radio-group v-model="paiming" @change="paimingChange" class="radio">
                        <el-radio  label="1">认证率排名</el-radio>
                        <el-radio  label="2">环比排名</el-radio>
                    </el-radio-group> 
                    <el-select
                        v-model="selectLeft"
                        placeholder="全部"
                        size="small"
                        class="select"
                        @change="changeSelect"
                        >
                        <el-option
                            v-for="item in optionsLeft"
                            :key="item.value"
                            :label="item.label"
                            :value="item.value"
                        />
                        </el-select>  
                </div>
                <List :obj="leftList" style="height: 17.5vh;"></List>

            </div>
        </div>
        <div class="center">
            <Title text="应用日活分析" icon="icon_yyrhfx"></Title>
            <el-select
                        v-model="selectCenter"
                        placeholder="全部"
                        size="small"
                        class="select selectCenter"
                        @change="changeSelectCenter"
                        >
                        <el-option
                            v-for="item in optionsCenter"
                            :key="item.value"
                            :label="item.label"
                            :value="item.value"
                        />
                        </el-select>  
            <div class="fill"  v-loading="loadingArr[1]">
                <List :obj="centerList" style="height: 20vh;"></List>
            </div>

        </div>
        <div class="right">
            <Title text="鑫招商分析" icon="icon_xzsfx" :dateData="dateData" @changeDate="changeDate2"></Title>
            <div class="fill" style="padding-top: 0;"  v-loading="loadingArr[2]">
                <TopItem :obj="rightTopObj"></TopItem>
                <List :obj="rightList" style="height: 13.5vh;"></List>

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
import two1  from "../../json/xyj/two1.json";
import two2  from "../../json/xyj/two2.json";
import two3 from "../../json/xyj/two3.json";
import two4  from "../../json/xyj/two4.json";
import two5  from "../../json/xyj/two5.json";
import twoZhou  from "../../json/xyj/twoZhou.json";

const loadingArr=reactive([true,true,true,true])

const prop = defineProps({
    dateData:Array,
})
const date1=ref("日")
const date2=ref("日")
const paiming=ref('1')
const selectLeft=ref("1")
const selectCenter=ref("1")
const optionsLeft=[
    {value:"1",label:"正序",},
    {value:"2",label:"倒序",}
]
const optionsCenter=ref([
    {value:"1",label:"1周",},
    {value:"2",label:"2周",}
])
const rightTopObj=reactive(
    [
        {name:"招商项目",value:"0"},
        {name:"浏览次数",value:"0",num:0},
        {name:"联系次数",value:"0",num:0}

    ],


)
let leftList=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'dqrzl',name:"当前认证率"},
        {key:'rzlts',name:"认证率提升"},
        {key:'hb',name:"环比"},
    ],
    suffixKey:['dqrzl','rzlts','hb'],
    suffix:"%",
    hbIndex:3,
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
let centerList=reactive({
    header:[
        {key:'yy',name:"应用"},
        {key:'pjrh',name:"平均日活"},
        {key:'zb',name:"占比"},
        {key:'hb',name:"环比"},
    ],
    hbIndex:3,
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
let rightList=reactive({
    header:[
        {key:'xm',name:"项目"},
        {key:'llcs',name:"浏览次数"},
        {key:'lxcs',name:"联系次数"},
    ],
    hbIndex:3,
    // list:[
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10"},
    //     {xmmc:"郑州鑫苑名家",dqrzl:"10",rzlts:"10"},
    // ]
   }
)
let data1;
const getData1=()=>{
    loadingArr[0]=true
    const find=prop.dateData.find(e=>e.v3==date1.value)

    const allReqMap={
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
    projectName:'all',
    year:new Date().getFullYear().toString(),
  };
   const allReq=[two1]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })

    getDataFilter(two1).then(async res=>{
        console.log(res)
        data1= filterData({
            xmmc:"项目名称",
            dqrzl:"当前认证率",
            rzlts:"认证率提升",
            hb:"环比",
        },res);
        loadingArr[0]=false

        data1.forEach(e=>{
            e.dqrzl=Math.round(e.dqrzl*100)
            e.rzlts=(e.rzlts*100).toFixed(2)
            e.hb=Math.round(e.hb*100)
        })
        data1Sort()
    })
}
const data1Sort=()=>{
    const data=[...data1]
    if(paiming.value=="1"){
        if(selectLeft.value=="1"){
            data.sort((a,b)=>a.dqrzl-b.dqrzl)
        }else{
            data.sort((a,b)=>b.dqrzl-a.dqrzl)

        }
        
    }else{
        if(selectLeft.value=="1"){
            data.sort((a,b)=>a.hb-b.hb)
        }else{
            data.sort((a,b)=>b.hb-a.hb)

        }
    }
    leftList.list=data
    console.log(data)

}
const getData2=()=>{
    loadingArr[1]=true

    const allReqMap={
    date_app_activity:selectCenter.value,
    projectName:'all',
    year:new Date().getFullYear().toString(),
  };
   const allReq=[two2]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })

    getDataFilter(two2).then(async res=>{
        console.log(res)

       let list= filterData({
            yy:"应用",
            pjrh:"平均日活",
            zb:"占比",
            hb:"环比"
        },res);
        loadingArr[1]=false

        list.forEach(e=>{
            e.hb=( e.hb*100).toFixed(2)
        })
        list.sort((a,b)=>b.pjrh-a.pjrh)
        centerList.list=list
    })
}
const getData3=()=>{
    loadingArr[2]=true

    const find=prop.dateData.find(e=>e.v3==date2.value)
    const allReqMap={
    date_app_activity:selectCenter.value,
    projectName:'all',
    start_day:find.v1,
    end_day:find.v2,
    dateType:find.v4,
    start_last:find.v5,
    end_last:find.v6,
    year:new Date().getFullYear().toString(),
  };
   const allReq=[two3,two4,two5]
   allReq.forEach(e=>{
      e.chartExtRequest.filter.forEach((filter,index)=>{
        const fieldIds=filter.fieldId.split("|");
        filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
      })
   })
    getDataFilter(two3).then(async res=>{
        let dataObj= filterData({
            projectNum :"projectNum",
          },res)[0];
          rightTopObj[0].value=dataObj.projectNum

    getDataFilter(two4).then(async res=>{
        console.log(res)
        let dataObj= filterData({
            projectNum :"projectNum",
            llcs:"浏览次数",
            llcshb:"浏览次数-环比",
            llcshbqk:"浏览次数-环比情况",
            lxcs:"联系次数",
            lxcsbh:"联系次数-环比",
            lxcshbqk:"联系次数-环比情况"
          },res)[0];
          rightTopObj[1].value=dataObj.llcs
          rightTopObj[1].num=Math.round(dataObj.llcshb*100)
          rightTopObj[2].value=dataObj.lxcs
          rightTopObj[2].num=Math.round(dataObj.lxcsbh*100)
          getDataFilter(two5).then(async res=>{
            rightList.list=filterData({
               xm: "项目",
                llcs:"浏览次数",
                lxcs:"联系次数"
          },res);

            loadingArr[2]=false
          })
    })
    })
}
const changeDate1=(e)=>{
    date1.value=e;
    console.log(e)
    getData1()
}
const changeDate2=(e)=>{
    date2.value=e;
    console.log(e)
    getData3()
}
const paimingChange=(e)=>{
    paiming.value=e;
    console.log(e)
    data1Sort()
}
const changeSelect=(e)=>{
    data1Sort()

}

const changeSelectCenter=(e)=>{
    getData2()

}
onMounted(()=>{
    getDataFilter(twoZhou).then(async res=>{
        console.log(res)
        optionsCenter.value= filterData({
            value:"week",
            label:"weekStr"
        },res);
        try{
            selectCenter.value=optionsCenter.value[optionsCenter.value.length-1].value
        }catch{
            loadingArr[1]=false

        }
        getData2()

    })
})
</script>

<style lang="less" scoped>
.con{
    display: flex;
    gap: 2rem;
    .left,.center,.right{
        width: 32vw;
        position: relative;
        // background: red;
        .fill{
            height: 23.3vh;
            padding: 1.6rem;
            background: linear-gradient(179.85deg, #143464 9.78%, rgba(16, 37, 70, 0.4) 99.87%);
        }

    }
    .left{
        .top{
            display: flex;
            align-items: center;
        }
    }

    .radio{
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
    .selectCenter{
        position: absolute;
        right: 1rem;
        top: .3rem;
    }
}
</style>