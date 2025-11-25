<template>
  <div class="con2">
    <Title text="详情"></Title>
    <el-table :data="obj.list" style="width: 100%;height: 52vh;"
        :fit="true"
        border
        :stripe="true"
        
        table-layout="fixed"
        v-loading="loadingArr[0]"
        :row-style="{fontSize:'1.2rem',background: 'rgba(0,0,0,0)',color: 'rgba(213, 217, 223, 1)'}" :header-row-style="{fontSize:'1.2rem','background': 'linear-gradient(180deg, rgba(27, 76, 146, 0.5) 0%, rgba(27, 76, 146, 0.2) 100%)',color: 'rgba(56, 179, 249, 1)'}"
        >
        <el-table-column type="index" label="序号" width="80px"  />

            <el-table-column  v-for="(item , index) in obj.header "  :key="index" :prop="item.key" :label="item.name" :show-overflow-tooltip="true" :fixed="false" :width="item.itemWidth||'auto'" > 
              <template v-if="!!item.slot" v-slot="scope">
                    <div class="cs-body">
                    <div class="bg">
                        <div class="bg2" :style="{width: scope.row[item.key+'_bfb'], height: '100%'}"></div>
                    </div>
                     <div class="cs">{{ scope.row[item.key]+item.slot }}</div>

                    </div>
                </template> </el-table-column>
    
         </el-table>
  </div>
</template>
<script setup>
import { nextTick, onMounted, ref ,reactive,watch} from 'vue';
import Title from "./title.vue"
import Title2 from "./title2.vue"
import * as echarts from 'echarts';
import { getDataFilter } from '@/api/chart'
import {filterData,formatNumber,formatNumber2,getCurrentWeekMonthYearFirstAndLastDay} from '../../utils'
import threeJson from "../../json/ljksgdzctj/three.json"

import { isMobile} from '@/utils/utils'


const loadingArr=reactive([true,true,true,true])

const obj=reactive({
  header:[
    {key:'区域',name:'区域',itemWidth:isMobile()?"150":"auto"},
    {key:'项目',name:'项目',itemWidth:isMobile()?"150":"auto"},
    {key:'资产类型',name:'资产类型',itemWidth:isMobile()?"200":"auto"},
    {key:'已售/累计可售工抵-金额',name:'已售/累计可售工抵金额',slot:'万',itemWidth:isMobile()?"350":"250"},
    {key:'已售/累计可售工抵-数量',name:'已售/累计可售工抵数量',slot:'个',itemWidth:isMobile()?"350":"250 "},
    {key:'累计去化-金额',name:'累计去化(万元)',itemWidth:isMobile()?"150":"auto "},
    {key:'货值损益',name:'货值损溢(万元)',itemWidth:isMobile()?"150":"auto "},
    {key:'销售回款',name:'销售回款(万元)',itemWidth:isMobile()?"150":"auto "},
    {key:'现有可售-数量',name:'现有可售资产数量(个)',itemWidth:isMobile()?"150":"auto "},
    {key:'现有可售-工抵金额',name:'现有可售工抵金额(万元)',itemWidth:isMobile()?"150":"auto "},
    {key:'现有可售-市值',name:'现有可售市值(万元)',itemWidth:isMobile()?"150":"auto "},
    {key:'现有可售-销售定价',name:'现有可售销售定价(万元)',itemWidth:isMobile()?"150":"auto "},
  ],
  list:[],
})
onMounted(async () => {
  // 模拟数据
  loadingArr[0]=true

  getDataFilter(threeJson).then(res=>{

    const dataObj=filterData(undefined,res);
    console.log(dataObj)
    dataObj.sort((a,b)=>b['已售/累计可售工抵-金额']-a['已售/累计可售工抵-金额'])
    dataObj.forEach(e=>{
      if(!e['已售/累计可售工抵-金额'])e['已售/累计可售工抵-金额']="0.00"
      e['已售/累计可售工抵-金额'+'_bfb']=Math.round(e['已售/累计可售工抵-金额']/dataObj[0]['已售/累计可售工抵-金额']*100)+"%"
      e['已售/累计可售工抵-数量'+'_bfb']=Math.round(e['已售/累计可售工抵-数量']/dataObj[0]['已售/累计可售工抵-数量']*100)+"%"
    })
    obj.list=dataObj
    loadingArr[0]=false


  })

});
</script>
<style lang="less" scoped>
.con2{
    position: relative;
    display: flex;
    flex-direction: column;
    background: linear-gradient(0deg, rgba(0, 50, 123, 0.238) 10.46%, rgba(47, 61, 82, 0.0619346) 100%);
    box-shadow: 0px 5px 20px 0.5px rgba(43, 46, 52, 0.56) inset;
    border: 1px solid rgba(72, 189, 255, 0.7);
    border-radius: .6rem;
    position: relative;
    padding:0 2rem 2rem;
    
    .ed-table{
      // margin: 0 2rem 2rem 2rem;
    background:transparent;
    // width: 100%;

    :deep(.ed-table__cell){
        background: rgba(0,0,0,0);
        padding: .2rem;
        text-align: center;
        border-color: rgba(16, 47, 95, 1);
        font-size: 1.4rem;

    }
    :deep(.ed-table__row){
        .ed-table__cell{
            background:transparent !important;
            line-height: 1;

        }
    }
    :deep(.ed-table__inner-wrapper){
      border:1px solid rgba(16, 47, 95, 1);

    
    }

}
.cs-body{
    display: flex;
    align-items: center;
    justify-content: center;

}
.bg{
        width: 100%;
        height: 1rem;
        background: rgba(40, 229 ,255, 0.19);
                border-radius: .5rem;

    .bg2{
        width: 100%;
        height: 100%;
        border-radius: .5rem;

background: linear-gradient(117.03deg, rgb(0, 255, 246) 50.083%,rgb(40, 190, 255) 101.296%);
    }


}
    .cs{
        margin-left: .5rem;
    }
}
</style>
