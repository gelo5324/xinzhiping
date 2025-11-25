<template>
        <div class="con">
   
            <div class="left" >
              <Title2 text="项目故障分析"></Title2>
              <div class="listheader">
                <div class="name">项目名称</div>
                <div class="cz">插座</div>
                <div class="gzsl">故障数量</div>
                <div class="gzl">故障率</div>
              </div>
              <div class="list"  v-loading="loadingArr[0]">
                <el-scrollbar class="scrollbar">
                <div class="item" v-for="(item,index) in left1List" :key="index">
                  <div class="xh">{{ index+1 }}</div>
                  <div class="content">
                        <div class="conbody">
                          <div class="name">{{ item.name }}</div>
                          <div class="cz">{{ item.cz }}</div>
                          <div class="gzsl">{{ item.gzsl }}</div>
                          <div class="gzl">{{ item.gzl }}</div>
                        </div>
                        <div class="line">
                            <div class="lineitem" :style="{width:item.gzl}"></div>
                        </div>
                    </div>
                </div>
              </el-scrollbar>
              </div>
              <Title2 text="项目闲置分析"></Title2>
              <div class="listheader">
                <div class="name">项目名称</div>
                <div class="cz">插座</div>
                <div class="gzsl">闲置数量</div>
                <div class="gzl">闲置率</div>
              </div>
              <div class="list"  v-loading="loadingArr[1]">
                <el-scrollbar class="scrollbar">

                <div class="item" v-for="(item,index) in left2List" :key="index">
                  <div class="xh">{{ index+1 }}</div>
                  <div class="content">
                        <div class="conbody">
                          <el-tooltip :content="item.name">
 
                          <div class="name">{{ item.name }}</div>
                        </el-tooltip>

                          <div class="cz">{{ item.cz }}</div>
                          <div class="gzsl">{{ item.gzsl }}</div>
                          <div class="gzl">{{ item.gzl }}</div>
                        </div>
                        <div class="line">
                            <div class="lineitem" :style="{width:item.gzl}"></div>
                        </div>
                    </div>
                </div>
                </el-scrollbar>
              </div>
            </div>
            <div class="center"  v-loading="loadingArr[2]">
                <div class="centerbg">
                  <div class="item" v-for="(item,index) in centerData" :key="index">
                     <div class="name">{{ item.name }}</div>
                     <div class="num">{{ item.num }}</div>
                  </div>
                </div>
            </div>
            <div class="right"  >
              <Title2 text="项目运维数据"></Title2>
              <el-select
            v-model="selectDate"
            placeholder="全部"
            size="small"
            class="select"
            filterable
            reserve-keyword
            @change="changeDateSelect"
          >
          <el-option
              v-for="item in optionsDate"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
             <div v-loading="loadingArr[3]">
              <div class="xmyw">
                 <div class="xmyw-body" style="padding: 0 6rem;">
                     <div class="item" v-for="(item,index) in right1List" :key="index">
                         <div class="item-left"></div>
                         <div class="item-right">
                          <div class="name">{{ item.name }}</div>
                          <div class="num">{{ item.num }}<span v-if="item.desc">{{ item.desc }}</span></div>
                         </div>
                     </div>
                 </div>
              </div>
              <div class="xmyw">
                 <div class="xmyw-body">
                     <div class="item" v-for="(item,index) in right2List" :key="index">
                         <div class="item-left"></div>
                         <div class="item-right">
                          <div class="name">{{ item.name }}</div>
                          <div class="num">{{ item.num }}<span v-if="item.desc">{{ item.desc }}</span></div>
                         </div>
                     </div>
                 </div>
              </div>
            </div>
              <Title2 text="离线设备预警" style="margin-top: 2rem;"></Title2>
              <List :obj="right3List" style="height: 21vh;margin-top: 1rem;" v-loading="loadingArr[4]"></List>

            </div>
        </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title2 from "./title2.vue"
import List from "./list.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getLastMonth} from '../../utils'
import two1  from "../../json/cdz/two1.json";
import two2  from "../../json/cdz/two2.json";
import two3  from "../../json/cdz/two3.json";
import two4  from "../../json/cdz/two4.json";
import two5  from "../../json/cdz/two5.json";
import two6  from "../../json/cdz/two6.json";
import { isMobile} from '@/utils/utils'

const props=defineProps({
    date:String
})

const loadingArr=reactive([true,true,true,true,true])

const selectDate=ref("");
let day;
const changeDateSelect=(e)=>{
    getData2(day)

}
const optionsDate=ref([

])


const centerData=reactive([
  {name:"池续设备在线率",num:"0%"},
  {name:"插座闲置率",num:"0%"},
  // {name:"猛犸设备在线率",num:"0%"},
  {name:"离线设备",num:"0"},
  {name:"故障插座",num:"0"},
  {name:"插座故障率",num:"0"},
  {name:"闲置插座",num:"0"},
])

const left1List=ref([
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"90%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"60%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},

])
const left2List=ref([
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},
  // {name:"郑州鑫苑名家",cz:"8888",gzsl:"123",gzl:"10%"},

])
const right1List=reactive([
  {name:"设备数量",num:"0",desc:"台"},
  {name:"设备离线率",num:"0%"},
])
const right2List=reactive([
  {name:"插座数量",num:"0",desc:"台"},
  {name:"插座故障率",num:"0%"},
  {name:"插座闲置率",num:"0%"},
])
let right3List=reactive({
    header:[
        {key:'xmmc',name:"项目名称"},
        {key:'sbmc',name:"设备名称"},
        {key:'sbbh',name:"设备编号"},
        {key:'lxsj',name:"离线时间"},
    ],
    indexDisable:true,
    list:[
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
      // {xmmc:"郑州鑫苑",sbmc:"设备名称",sbbh:"sdfsd123",lxsj:"1012-01-01"},
    ]
})
const setReq=(allReq)=>{

  let d=new Date();

const yearMonth=(date)=>{
  let year=date.getFullYear();
  let month=(date.getMonth()+1).toString().padStart(2, "0")
  return year+month
}
const allReqMap={
  day:day,
  currentMonth:yearMonth(d),
  lastMonth:yearMonth(getLastMonth(d.getFullYear(),d.getMonth())),
  projectId:selectDate.value
};
console.log(allReqMap)
 allReq.forEach(e=>{
    e.chartExtRequest.filter.forEach((filter,index)=>{
      const fieldIds=filter.fieldId.split("|");
      filter.value=[allReqMap[fieldIds[fieldIds.length-1]]]
    })
 })
}
const getData=()=>{
  loadingArr.forEach((e,index)=>loadingArr[index]=true)

  setReq([two1,two2,two3,two6])
  getDataFilter(two1).then(res=>{
      let dataObj= filterData({
        
        name: "项目名称",
    cz:"插座总数",
    gzsl:"故障数量",
    gzl:"故障率"
          },res)
          dataObj.sort((a,b)=>b.gzl-a.gzl)
          dataObj.forEach(e=>{
            e.gzl=Math.round(e.gzl*100)+"%"
          })

      loadingArr[0]=false;
      left1List.value=dataObj
   })
   getDataFilter(two2).then(res=>{
      let dataObj= filterData({
        
         name: "项目名称",
          cz:"插座总数",
          gzsl:"闲置插座数",
          gzl:"闲置率"


          },res)
          console.log(dataObj)
          dataObj.sort((a,b)=>b.gzl-a.gzl)
          dataObj.forEach(e=>{
            e.gzl=Math.round(e.gzl*100)+"%"
          })
      loadingArr[1]=false;
      left2List.value=dataObj

   })
   getDataFilter(two3).then(res=>{
      let dataObj= filterData({
        
          v1:"未闲置插座数",
          v2:"猛犸离线设备",
          v3:"池续离线设备",
          v4:"猛犸设备数量",
          v5:"池续设备数量",
          v6:"设备总数",
          v7:"插座总数",
          v8:"故障插座数",
          v9:"闲置插座数",
          v10:"离线设备总数",
          v11:"猛犸设备在线率",
          v12:"池续设备在线率",
          v13:"插座故障率",
          v14:"插座闲置率"

          },res)[0]
          console.log(dataObj)
          centerData[0].num=Math.round(dataObj.v12*100)+"%"
          centerData[1].num=Math.round(dataObj.v14*100)+"%"
          // centerData[2].num=Math.round(dataObj.v11*100)+"%"
          centerData[2].num=parseFloat(dataObj.v3)+parseFloat(dataObj.v2)
          centerData[3].num=dataObj.v8
          centerData[4].num=Math.round(dataObj.v13*100)+"%"
          centerData[5].num=dataObj.v9
    
      loadingArr[2]=false;

   })

   getDataFilter(two6).then(res=>{
      let dataObj= filterData({
              sbmc:"设备名称",
              sbbh:"设备编号",
              xmbh:"项目编号",
              xmmc:"项目名称",
            lxsj: "离线时间"
          },res)
  
         loadingArr[4]=false;
         right3List.list=dataObj
   })
}

const getData2=async ()=>{
  loadingArr[3]=true;

   if(!selectDate.value){
    await new Promise((resolve=>{
      getDataFilter(two4).then(res=>{
       const dataObj = filterData({
              value:"project_id",
              label:"project_name"
            },res)
            selectDate.value=dataObj[0].value
            optionsDate.value=dataObj
            resolve()
        })
     })) 
  }
  setReq([two5])
  getDataFilter(two5).then(res=>{
       const dataObj = filterData({
                v1:"猛犸离线设备",
                v2:"池续离线设备",
                v3:"猛犸设备数量",
                v4:"池续设备数量",
                v5:"设备总数",
                v6:"插座总数",
                v7:"故障插座数",
                v8:"未闲置插座数",
                v9:"项目ID",
                v10:"项目名",
                v11:"设备离线率",
                v12:"插座故障率",
                v13:"插座闲置率"
            },res)[0]
            right1List[0].num=dataObj.v5;
            right1List[1].num=Math.round(dataObj.v11*100)+"%"
            right2List[0].num=dataObj.v6;
            right2List[1].num=Math.round(dataObj.v12*100)+"%"
            right2List[2].num=Math.round(dataObj.v13*100)+"%"

            loadingArr[3]=false;
        })
   
}
watch(()=>props.date,async (find)=>{
    console.log("two",find)
    day=find;
    // setInterval(()=>{
      getData(find)
      getData2(find)

    // },2000)
},{immediate:true})

</script>
<style lang="less" scoped>
.con{
    display: flex;
    gap: 3rem;
    .left,.right{
        width: 25vw;
        height: 50vh;
        background: url('../../assets/cdz/itemBg.png') no-repeat;
        background-size: 100% 100%;
       
    }
    .left{
      display: flex;
      flex-direction: column;
      justify-content: center;
      .listheader{
        display: flex;
        font-size: 1.2rem;
        color: rgba(56, 179, 249, 1);
        padding:2rem 2rem 0rem 2rem;
        .name{
          width: 40%;
          padding-left: 2rem;
          text-align: center;

        }
        .cz,.gzsl,.gzl{
          width: 20%;
          text-align: center;
        }
      }
      .list{
        padding:0 2rem;
        color: white;
        font-size: 1.4rem;
        .scrollbar{
          height: 18rem;
        }
        .item{
          display: flex;
          margin-top: 1rem;
          width: 100%;
          .content{
            display: flex;
            flex-direction: column;
            width: 100%;

            .conbody{
              width: 100%;

              display: flex;

            }
            .line{
              width: 100%;
              height: 4px;
              border-radius: 10px;
              background:rgba(40, 229, 255, 0.19) ;
              .lineitem{
                width: 100%;
              height: 4px;
              border-radius: 10px;
              background: linear-gradient(90.03deg, #00FFF6 50.16%, #28BEFF 101.46%);
            }

            }
          }
          .xh{
            min-width: 2rem;
            height: 2rem;
            padding: 0 .5rem;
            font-size: 1.8rem;
            border-radius: .4rem;
            background: rgba(47, 148, 255, 1);

            display: flex;
            align-items: center;
            justify-content: center;
            margin-right: 1rem;

          }
          .name{
            width: 37%;
            // text-align: center;
            white-space: nowrap;      /* 确保文本在一行内显示 */
        overflow: hidden;         /* 隐藏溢出容器的文本 */
        text-overflow: ellipsis;
          }
          .cz,.gzsl,.gzl{
            width: 22%;
                        text-align: center;

          }
          .gzl{
            color:rgba(251, 87, 41, 1);
          }
          &:nth-child(1), &:nth-child(2), &:nth-child(3){
            .xh{
              background: rgba(255, 182, 40, 1);
            }
          }
        }


      }
    }
    .center{
      width: 50vw;
      display: flex;
      align-items: center;
      justify-content: center;
      .centerbg{
        width: 74.6rem;
        height: 42.8rem;
        background: url('../../assets/cdz/centerBg.svg') no-repeat;
        background-size: 100% 100%;
        position: relative;
        .item{
           display: flex;
           flex-direction: column;
           align-items: center;
           .name{
            font-size: 1.2rem;
            color: white;
            
           }
           .num{
            font-size: 2.4rem;
            color: white;
            background:linear-gradient(180deg, #FFFFFF 39.83%, #CDE4FF 46.33%, #4EA8FA 70.83%);

            -webkit-background-clip: text;
           background-clip: text;

             color:transparent;
           }
           &:nth-child(1){
            position: absolute;
            top: 24.5rem;
            left: 11rem;
           }
           &:nth-child(2){
            position: absolute;
            top: 24.5rem;
            left: 58rem;
           }
           &:nth-child(3){
            position: absolute;
            top: 35.5rem;
            left: 2rem;
           }
           &:nth-child(4){
            position: absolute;
            top: 42rem;
            left: 22.7rem;
           }
           &:nth-child(5){
            position: absolute;
            top: 42rem;
            left: 46.5rem;
           }
           &:nth-child(6){
            position: absolute;
            top: 35.5rem;
            left: 67rem;
           }
           &:nth-child(7){
            position: absolute;
            top: 34.5rem;
            left: 68rem;
           }
        }
      }

    }
    .right{
      position: relative;
      .xmyw{
        padding: 0 2rem;
        .xmyw-body{
          margin-top: 6rem;
          width: 100%;
          height: 3.2rem;
          background: url('../../assets/cdz/rightItemBg.svg') no-repeat;
          background-size: 100% 100%;
          display: flex;
          justify-content: space-between;
          padding: 0 2rem;
          .item{
            margin-top: -2rem;
            display: flex;
            .item-left{
              width: 3.8rem;
              height: 4.1rem;
              background: url('../../assets/cdz/rightIcon.svg') no-repeat;
              background-size: 100% 100%;
            }
            .item-right{
              display: flex;
              flex-direction: column;
              margin-left: .5rem;
              .name{
                color: rgba(255,255,255,.8);
                font-size: 1.2rem;
              }
              .num{
                color: rgba(255,255,255,.8);
                font-size: 2rem;
                background: linear-gradient(180deg, #FFFFFF 39.83%, #CDE4FF 46.33%, #4EA8FA 70.83%);
                -webkit-background-clip: text;
                background-clip: text;
                color:transparent;
                span{
                  color: white;
                  font-size: 1.4rem;
                }
              }
              
            }
          }

        }

      }
    }
}
.select{
        position: absolute;
        top: .8rem;
        right: 10rem;
        color: rgba(63, 132, 255, 1);
        :deep(.ed-input__wrapper){
            .ed-input__inner{
                color: rgba(63, 132, 255, 1);
                // line-height: 1rem;
                padding: 0;
                margin: 0;
                height: 2.5rem;
                width: 12rem;
            }
            border-radius: .2rem;
            box-sizing: border-box;
            box-shadow: 0px 0px 5px 0.5px rgba(29, 160, 255, 0.65) inset;
            border: 1px solid rgba(0, 6, 144, 1);
            background:none;
            font-size: 1.4rem;
            padding: 0 .8rem;
            margin: 0;
            .ed-select__caret{
              color: rgba(63, 132, 255, 1) !important;
            }
        }
        
    }
</style>
