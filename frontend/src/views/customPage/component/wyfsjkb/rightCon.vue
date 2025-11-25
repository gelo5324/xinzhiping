<template>
  <div class="leftCon">
    <div class="topTitle">清欠总览</div>
    <topCon :data="topData" v-loading="loadingArr[0]"></topCon>
    <Title text="城市公司清欠完成" tips="true" @clickHandler="clickHandler1"></Title>
        <table1  :obj="dataTable1" v-loading="loadingArr[1]"></table1>

    <Title text="项目清欠完成" xiangqing="true" @clickHandler="clickHandler2"></Title>
    <table2  :obj="dataTable2" v-loading="loadingArr[2]"></table2>

       <div class="toast" v-if="toast" @click="toast=false">
               <div class="toast-body" v-loading="loadingArr[3]" @click.stop>
                <div class="text">城市公司清欠完成</div>
                <div class="close" @click="toast=false"></div>
                   <table2  :obj="dataTable3" style="height: 60rem;" :rowStyle="{fontSize:'12px',background: 'rgba(0,0,0,0)',color: '#FFFFFF'}"></table2>

               </div>
        </div>

  </div>
</template>
<script setup>

import { nextTick, onMounted, ref, reactive,watch } from 'vue'
import * as echarts from 'echarts'
import left1  from "../../json/cwkb/left1.json";
import left2  from "../../json/cwkb/left2.json";
import { getDataFilter } from '@/api/chart'
import {
  filterData,
  formatNumber,
  formatNumber2,
  getCurrentMonthFirstAndLastDay
} from '../../utils'
import Title from './title.vue'
import Table1 from './table1.vue'
import Table2 from './table2.vue'

import { isMobile } from '@/utils/utils'
import router from '@/router'
import topCon from './topCon.vue'
import { req,n,n1,n2 } from './req'
  import cookie from 'js-cookie'

const toast=ref(false)

const topData=reactive(
  [
    {
      title: '饱和',
      title2: '完成率',
      color: '#5AD8A6',
      value: '0',
        value1:'0',
      text1:'清欠总欠费',
      value2:'0',
      text2:'累计清欠完成',
      month: 0,
      value3:0,
    },
    {
      title: '运营指标',
      title2: '完成率',
      color: '#FF9827',
      value: '0',
       value1:'0',
      text1:'累计考核',
      value2:'0',
      text2:'运营指标差额',
      month: 0,
      value3:0,
    }
  ]
)
const dataTable1=reactive({
  header:[
    {key: 'csgs', name: '城市公司'},
    {key: 'bhwcl', name: '饱和完成率(%)' ,slot:true},
    {key: 'ljdqwc', name: '累计清欠完成(万元)'},
    {key: 'bywc', name: '本月完成(万元)'},
    {key: 'jrwc', name: '今日完成(万元)'},
  ],
  list:[
    // {csgs: '城市公司1', bhwcl: '80%', ljdqwc: '100%', bywc: '90%', jrwc: '70%'},
    // {csgs: '城市公司2', bhwcl: '75%', ljdqwc: '90%', bywc: '85%', jrwc: '65%'},
    // {csgs: '城市公司3', bhwcl: '83%', ljdqwc: '95%', bywc: '88%', jrwc: '72%'},
    // {csgs: '城市公司4', bhwcl: '88%', ljdqwc: '98%', bywc: '92%', jrwc: '75%'},
    //     {csgs: '城市公司1', bhwcl: '80%', ljdqwc: '100%', bywc: '90%', jrwc: '70%'},
    // {csgs: '城市公司2', bhwcl: '75%', ljdqwc: '90%', bywc: '85%', jrwc: '65%'},
    // {csgs: '城市公司3', bhwcl: '83%', ljdqwc: '95%', bywc: '88%', jrwc: '72%'},
    // {csgs: '城市公司4', bhwcl: '88%', ljdqwc: '98%', bywc: '92%', jrwc: '75%'}
  ]
})
const dataTable2=reactive({
  header:[
    {key: 'xmmc', name: '项目名称'},
    {key: 'csgs', name: '城市公司'},
    {key: 'qqzqf', name: '前期总欠费(万元)'},
    {key: 'ljwc', name: '累计完成(万元)'},
    {key: 'wcbhl', name: '完成饱和率(%)'},
  ],
  list:[
    // {xmmc: '项目1', csgs: '城市公司1',qqzqf: '100',ljwc: '80',wcbhl: '80%'},
    // {xmmc: '项目2', csgs: '城市公司2',qqzqf: '200',ljwc: '150', wcbhl: '75%'},
    // {xmmc: '项目3', csgs: '城市公司3',qqzqf: '300',ljwc: '250', wcbhl: '83%'},
    // {xmmc: '项目4', csgs: '城市公司4',qqzqf: '400',ljwc: '350', wcbhl: '88%'},
    //    {xmmc: '项目1', csgs: '城市公司1',qqzqf: '100',ljwc: '80',wcbhl: '80%'},
    // {xmmc: '项目2', csgs: '城市公司2',qqzqf: '200',ljwc: '150', wcbhl: '75%'},
    // {xmmc: '项目3', csgs: '城市公司3',qqzqf: '300',ljwc: '250', wcbhl: '83%'},
    // {xmmc: '项目4', csgs: '城市公司4',qqzqf: '400',ljwc: '350', wcbhl: '88%'}
    

  ]
})
const dataTable3=reactive({
  header:[
    {key: 'csgs', name: '城市公司'},
    {key: 'dqzys', name: '清欠总欠费(万元)'},
    {key: 'ljdqwc', name: '累计清欠完成(万元)'},
    {key: 'bhwcl', name: '完成饱和率(%)'},
    {key: 'ljkh', name: '累计考核(万元)'},
    {key: 'yyzbwcl', name: '运营指标完成率(%)'},
    {key: 'yyzbce', name: '运营指标差额(万元)'},
    {key: 'bywc', name: '本月完成(万元)'},
    {key: 'jrwc', name: '今日完成(万元)'},
  ],
  list:[
      // {csgs: '城市公司1', dqzqf: '100', ljqqwc: '80', wcbhl: '80%', ljkh: '100', yyzbwcl: '80%', yyzbce: '20', bywc: '30', jrwc: '40'},
      // {csgs: '城市公司2', dqzqf: '200', ljqqwc: '150', wcbhl: '75%', ljkh: '200', yyzbwcl: '75%', yyzbce: '25', bywc: '60', jrwc: '70'},
      // {csgs: '城市公司3', dqzqf: '300', ljqqwc: '250', wcbhl: '83%', ljkh: '300', yyzbwcl: '83%', yyzbce: '17', bywc: '90', jrwc: '100'},
      // {csgs: '城市公司4', dqzqf: '400', ljqqwc: '350', wcbhl: '88%', ljkh: '400', yyzbwcl: '88%', yyzbce: '12', bywc: '120', jrwc: '140'}
      //     , {csgs: '城市公司1', dqzqf: '100', ljqqwc: '80', wcbhl: '80%', ljkh: '100', yyzbwcl: '80%', yyzbce: '20', bywc: '30', jrwc: '40'},
      // {csgs: '城市公司2', dqzqf: '200', ljqqwc: '150', wcbhl: '75%', ljkh: '200', yyzbwcl: '75%', yyzbce: '25', bywc: '60', jrwc: '70'},
      // {csgs: '城市公司3', dqzqf: '300', ljqqwc: '250', wcbhl: '83%', ljkh: '300', yyzbwcl: '83%', yyzbce: '17', bywc: '90', jrwc: '100'},
      // {csgs: '城市公司4', dqzqf: '400', ljqqwc: '350', wcbhl: '88%', ljkh: '400', yyzbwcl: '88%', yyzbce: '12', bywc: '120', jrwc: '140'}
      
    ]
})
const loadingArr=reactive([false,false,false])

const clickHandler1=()=>{
  console.log('点击了城市公司清欠完成');
  toast.value=true;
}
const clickHandler2=()=>{
  console.log('点击了项目清欠完成');
    if(isMobile()) {
    window.location.href = '/#/custom/wyfsjbb/AHKGdxEe'
    location.reload()
    return
  }
    window.open('/#/custom/wyfsjbb/AHKGdxEe')

}

const getList = () => {
          const token=  cookie.get('token')

  let date = new Date()
  let year = date.getFullYear()
  let moth = date.getMonth() + 1
  topData[0].month = moth

  let mothFaron = (date.getMonth() + 1).toString().padStart(2, '0')
  let day = date.getDate().toString().padStart(2, '0')

  let yearMonth = year + '-' + mothFaron
  let yearMonthDay = year + '-' + mothFaron + '-' + day
  
  let cost_year_month = ''
  //  let clear_month=year+'-06'
   let clear_month=year+'-01'
  for (let index = 0; index < 12; index++) {
    if (index > 0) cost_year_month += ','
    let m = (index + 1).toString().padStart(2, '0')

    cost_year_month += `'${year}-${m}'`
  }

  loadingArr[0] = true
  let all1 = []
  all1.push(
    new Promise((resolve, reject) => {
      let params = {
        clear_month: clear_month
      }

      
          req({ key: 'property_board_clear_overview_le', params }).then(result => {
            console.log(result)
            const data = result.data[0]
          topData[0].value1 = n(data['当期-应收'])
        topData[0].value2 = n(data['当期-累计完成'])
        topData[0].value = data['当期-饱和完成率']
                 topData[0].value3=n1(data['当期-本月完成']) 


        topData[1].value = data['运营指标完成率']
        topData[1].value1 = n(data['当期-累计考核'])
        topData[1].value2 = n(data['运营指标完成差额'])

         topData[1].value3=n1(data['当期-今日完成']) 
        resolve()
        window.rightTotal=data['当期-累计完成']

          })

    })
  )


  Promise.all(all1).then(() => {
    loadingArr[0] = false
  })

    loadingArr[1] = true

  let params = {
  clear_month
  }
  req({ key: 'property_board_clear_prefectural_company', params }).then(result => {
    console.log(result)
      loadingArr[1] = false;
      result.data.forEach(e=>{
          e.csgs=e['城市公司'];
            e.bhwcl=e['当期-饱和完成率']+'%';
            e.bhwclNum=e['当期-饱和完成率'];
            e.ljdqwc=n1(e['当期-累计完成']);
            e.jrwc=n1(e['当期-今日完成']);
            e.bywc=n1(e['当期-本月完成']);

                  e.dqzys=n1(e['当期-应收']);
                  e.ljkh=n1(e['当期-累计考核']);
              e.yyzbwcl=e['运营指标完成率']+"%";
              e.yyzbwclNum=e['运营指标完成率'];
              e.yyzbce=n1(e['运营指标完成差额']);
      })
      result.data.sort((a, b) => {
        return b.bhwclNum - a.bhwclNum
      })
      dataTable1.list=result.data
      dataTable3.list=result.data
  
  })
    loadingArr[2] = true

  req({ key: 'property_board_clear_project', params }).then(result => {
    console.log(result)
      loadingArr[2] = false;
      result.data.forEach(e=>{
           e.xmmc=e['项目'];
        e.csgs=e['城市公司'];
        e.qqzqf=n1(e['当期-应收']);
        e.ljwc=n1(e['当期-累计完成']);

        e.wcbhl=e['当期-饱和完成率']+'%';
        e.wcbhlNum=e['当期-饱和完成率'];


      })
       result.data.sort((a, b) => {
        return b.wcbhlNum - a.wcbhlNum
      })
      dataTable2.list=result.data
  
  })

}

onMounted(async () => {
  getList()
})
</script>

<style lang="less" scoped>
.leftCon {
  width: 29vw;
  display: flex;
  flex-shrink: 0;
  flex-direction: column;
  align-items: center;
  color: white;
   height: 88vh;
  background: url('../../assets/wyfsjkb/bg1.svg') no-repeat;
  background-size:100% 100%;
  padding: 0 2.5rem;
  .topTitle{
    color: rgb(99, 214, 255);
    font-family: 优设标题黑;
    font-size: 3rem;
    font-weight: 400;
    font-family: YouSheBiaoTiHei;
    margin-right: 8vw;
    margin-top: -1.5rem;

  }
}
.toast{
    position: fixed;
  z-index: 2001;
    width: 100vw;
    height: 100vh;
    background: rgba(0,0,0,.4);
    top: 0;
    left:0;
    display: flex;
    justify-content: center;
    align-items: center;
    .toast-body{
        width: 120rem;
        height: 79rem;
        background: url(../../assets/ttyjkb/toast.svg) no-repeat;
        background-size: 100% 100%;
        position: relative;
        padding: 5.5rem 4.4rem;

        .text{
            color:#63D6FF;
                font-size: 2.4rem;
                margin-left:1rem;
                font-family: YouSheBiaoTiHei;
                margin-bottom: 2rem;
        }
        .close{
            position: absolute;
            right: 2rem;
            top: 2rem;
            width: 8.5rem;
            height: 2.5rem;
            cursor: pointer;
                  z-index: 2002;

            // background: rgba(255,255,255,.5);

        }
      }
    }
</style>
