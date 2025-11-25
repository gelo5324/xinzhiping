<template>
  <div class="body" v-if="loading" :class="{ isMobile: mobile }">
    <div class="herder" v-if="!mobile">
      <div class="text"></div>
    </div>
    <div class="content" v-loading="loadingData">
       <div class="bg"  v-if="!initLoading">
        <div class="titlebg">{{ title }}

                <el-dropdown @command="handleCommand">
                    <span class="icon"></span>
                    <template #dropdown>
                      <el-dropdown-menu>
                        <el-dropdown-item  v-for="(item,index) in familyInfoArr" :key="index" :command="item.userId">{{ item.userName }}</el-dropdown-item>
                    
                      </el-dropdown-menu>
                    </template>
                  </el-dropdown>
        </div>
           <div class="khinfoBtn" @click="close"></div>
           <div class="infobg" v-if="infoShow">
               <div class="close" @click="close"></div>
               <div class="title"><span class="icon"></span>{{isFamliy?'房屋':'客户'}}信息</div>
               <div class="texts" v-for="(item,index) in textObj" :key="index" v-show="!isFamliy||(index>3&&isFamliy)">
                   <div class="left-text">{{ item.name }}</div>
                   {{ item.value }}
               </div>
           </div>

           <div class="info">
               <div class="left">
                     <div class="bq" v-for="(item,index) in bqObj" :key="index">
                        <div class="item" v-if="index<3&&item[0].data"  v-loading="loadingData">
                           <div class="title-b" v-for="(q,v) in item" :key="v" >

                      
                           <div class="title"><span class="icon"></span>{{q.name}}</div>
                           <div class="bq-body">
                              <div class="bqitem" v-for="(x,i) in q.data" :key="i"  :class="{wu:x=='无'}">
                                {{ x }}
                              </div>
                           </div>
                          </div>
                        </div>
                        <div :class="`line`+(index+1)"  v-if="index<3&&item[0].data"></div>
                     </div>
               </div>
               <div class="renwu-body">
                    <div  v-for="(item,index) in renwu" :class="item" class="item-image" :key="index"></div>
               </div>
               <div class="right">
                <div class="bq" v-for="(item,index) in bqObj" :key="index" >
                        <div class="item" v-if="index>2" v-loading="loadingData">
                           <div class="title-b" v-for="(q,v) in item" :key="v" >

                      
                           <div class="title"><span class="icon"></span>{{q.name}}</div>
                           <div class="bq-body">
                              <div class="bqitem" v-for="(x,i) in q.data" :key="i" :class="{wu:x=='无'}">
                                {{ x }}
                              </div>
                           </div>
                          </div>
                        </div>
                        <div :class="`line`+(index-2)"  v-if="index>2"></div>
                     </div>
              </div>
           </div>
       </div>
    </div>
    <div class="bottom" v-if="!mobile"></div>
  </div>
</template>

<script setup>
import router from '@/router'
import { isMobile } from '@/utils/utils'

import { ref, onMounted, reactive } from 'vue'
import { getUserPortraitInfo,getFamilyMembersInfo,getFamilyPortrait ,getMemberByHouseId} from '@/api/custom/khhx'
import { shareProxy } from '../share/link/ShareProxy'
const loadingData = ref(true)
const mobile = ref(isMobile())
const props = { multiple: true }
const title=ref("")
const type=ref("业主");
const isFamliy=ref(false);
const textObj=reactive([
  {name:"姓名",value:""},
  {name:"性别",value:"男"},
  {name:"年龄",value:"28岁"},
  {name:"联系方式",value:"12312312321"},
  {name:"关联项目",value:"鑫苑"},
  {name:"关联房屋",value:"10号楼"},
])
const initLoading=ref(true)

const infoShow=ref(false)
const close=()=>{
  infoShow.value=!infoShow.value;

}
const loading=ref(true)
const familyInfoArr=ref([])
const renwu=ref([])
const renwuArr=ref([])

const renwuObj=[
  {gender:"女",age:[22,65]},
  {gender:"男",age:[22,65]},
  {gender:"女",age:[6,22]},
  {gender:"男",age:[6,22]},
  {gender:"男",age:[0,6]},
  {gender:"女",age:[0,6]},
  {gender:"男",age:[66,1000]},
  {gender:"女",age:[66,1000]},
]
const handleCommand=(e)=>{

  console.log(e)
  if(e=='0'){
    getFamilyPortraitData()
  }else{
    getUserPortraitInfoData(e)
  }
}
const options = reactive([
  {
    value: 1,
    label: '东南',
    children: [
      {
        value: 2,
        label: '上海',
        children: [
          { value: 3, label: '普陀' },
          { value: 4, label: '黄埔' },
          { value: 5, label: '徐汇' }
        ]
      },
      {
        value: 7,
        label: '江苏',
        children: [
          { value: 8, label: '南京' },
          { value: 9, label: '苏州' },
          { value: 10, label: '无锡' }
        ]
      },
      {
        value: 12,
        label: '浙江',
        children: [
          { value: 13, label: '杭州' },
          { value: 14, label: '宁波' },
          { value: 15, label: '嘉兴' }
        ]
      }
    ]
  },
])
const bqObj=reactive([
 [{name:"基础信息标签",data:["无"]}],
 [{name:"家庭信息标签",data:["无"]}],
 [{name:"其它",data:["无"]}],
 [{name:"行为偏好标签",data:["无"]}],
 [{name:"消费习惯标签",data:["无"]}],
 [{name:"车辆信息标签",data:["无"]}],
])
let resObj;
let familObj;
const getUserPortraitInfoData=(userId)=>{
  loadingData.value=true;
   getUserPortraitInfo(userId||router.currentRoute.value.query.userId).then(res=>{
    resObj=res;
    console.log(res)
    setLabel(res)
    textObj[0].value=res.data.userName
    textObj[1].value=res.data.gender
    textObj[2].value=res.data.age
    textObj[3].value=res.data.phoneNumber
    textObj[4].value=res.data.projectName
    textObj[5].value=res.data.houseName
    type.value=res.data.category
   title.value= res.data.category+'画像-'+textObj[0].value
   renwu.value=["renwu"+(renwuObj.findIndex(e=>{
      return e.gender==res.data.gender&&res.data.age>e.age[0]&&res.data.age<=e.age[1]
    })+2)]

 

        getFamilyMembersInfo({userId:res.data.userId,houseId:res.data.houseId}).then(res2=>{
          console.log(res2)
          familObj=res2.data;
          getMemberByHouseId({houseId:res.data.houseId}).then(res2=>{

              familyInfoArr.value=res2.data.filter(e=>e.category=='业主').map(e=>{
                return {userName:"业主-"+e.userName,userId:e.userId}
              })
              if(type.value=='业主'){
                familyInfoArr.value.push({userName:"房屋画像",userId:"0"})
              }
          })
          // res2.data=res2.data.concat(res2.data).concat(res2.data)
          renwuArr.value=res2.data.map(r=>"renwu"+(renwuObj.findIndex(e=>{
          return e.gender==r.gender&&r.age>e.age[0]&&r.age<=e.age[1]
        })+2))

          console.log(renwu.value)
          loadingData.value=false;
        
          isFamliy.value=false;
        })

    initLoading.value=false;
   })
}
const setLabel=(res)=>{
  let basicInfo=res.data.labelList.find(e=>e.labelName=="basicInfo");
    if(basicInfo){
      bqObj[0][0].data=basicInfo.subList.map(e=>e.labelName);
    }
    let familyInfo=res.data.labelList.find(e=>e.labelName=="familyInfo");
    if(familyInfo){
      bqObj[1].length=1
      bqObj[1][0].data=familyInfo.subList.filter(e=>!e.subList).map(e=>e.labelName);
      familyInfo.subList.forEach(e=>{
        if(e.subList){
          bqObj[1].push({name:e.labelName,data:e.subList.map(e=>e.labelName)})

        }
      })
    }


    let behavioralPreference=res.data.labelList.find(e=>e.labelName=="behavioralPreference");
    if(behavioralPreference){
      bqObj[3][0].data=behavioralPreference.subList.map(e=>e.labelName);
    }

    let consumptionHabits=res.data.labelList.find(e=>e.labelName=="consumptionHabits");
    if(consumptionHabits){
      bqObj[4][0].data=consumptionHabits.subList.map(e=>e.labelName);
    }

    let vehicleInfo=res.data.labelList.find(e=>e.labelName=="vehicleInfo");
    if(vehicleInfo){
      bqObj[5][0].data=vehicleInfo.subList.map(e=>e.labelName);
    }
}
const getFamilyPortraitData=()=>{
  loadingData.value=true;
  getFamilyPortrait({userId:resObj.data.userId,houseId:resObj.data.houseId,projectId:resObj.data.projectId}).then(res=>{
          console.log(res)
          setLabel(res)
          loadingData.value=false;
          title.value= '房屋画像'
          isFamliy.value=true;
          textObj[4].value=res.data.projectName
          textObj[5].value=res.data.houseName
          renwu.value=[['renwu10']]

  })
}

shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(e => {
  loading.value = true
})
window.addEventListener('resize', () => {
  let screenWidth = window.innerWidth
  let screenHeight = window.innerHeight
  // if (isMobile()) {
  // } else {
    const s = Math.min(screenWidth / 1920, screenHeight / 1080) // 选择较小的比例，以防止超出视口
    let rootFontSize = 10 * s
    document.documentElement.style.fontSize = rootFontSize + 'px'
  // }
})

onMounted(async () => {
  document.title = '客户画像分析'
  console.log('onMounted')
  getUserPortraitInfoData()
  // if (isMobile()) {
  //   let screenWidth = window.innerWidth
  //   const s = screenWidth / 750 // 选择较小的比例，以防止超出视口
  //   // let  rootFontSize = 20 * s ;
  //   document.documentElement.style.fontSize = 16 + 'px'
  //   let view = document.getElementById('viewport')
  //   view.content = `width=750, initial-scale=${s}, maximum-scale=${s}, minimum-scale=${s},user-scalable=no`
  // }
  // 初始化页面时设置初始的根元素字体大小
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
  background-color: #001325;
  height: 100%;
}
@font-face {
  font-family: YouSheBiaoTiHei;
  src: url('./assets/YouSheBiaoTiHei-2.ttf');
}
.ed-dropdown-menu{
  background: #091c40 !important;
  .ed-dropdown-menu__item{
    color: white;
    &:hover{
      background-color: rgba(10, 59, 145, 0.5);
    }

  }
  }
</style>
<style lang="less" scoped>
html,
body,
.body {
  background-color: #001325;
  height: 100%;

}
.herder {
  width: 100%;
  height: 11rem;
  background: url('./assets/khhx/header.png') no-repeat;
  background-size: 100% 100%;
  display: flex;
  justify-content: center;
  .text {
    width: 22.4rem;
    height: 3.5rem;
    font-family: YouSheBiaoTiHei;
    // font-size: 4.4rem;
    // font-weight: 500;
    color: white;
    // text-align: center;
    background: url('./assets/khhx/headerText.svg') no-repeat;
    background-size: 100% 100%;
    margin-top: 4.5rem;
  }
}
.body {
  position: relative;
  // background: url('./assets/khhx/bg.svg') no-repeat;
  background-size: 100% 100%;
  width: 100vw;
  height: 100vh;
  background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);

}

.content {
  display: flex;
  // padding: 0 8rem;
  // gap: 1rem;
  background: url('./assets/khhxrw/bg.svg') no-repeat;
  background-size: 100% 100%;
  width: 100%;
  height: 90vh;
  justify-content: center;
  align-items: center;

  .title{
      display: flex;
      align-items: center;
      margin-top: 1rem;
      margin-left: 2rem;
      font-family: YouSheBiaoTiHei;
      font-size: 2.4rem;
      font-weight: 400;
      background: linear-gradient(0deg, #F6F9FE, #F6F9FE),linear-gradient(180deg, rgba(49, 190, 255, 0.97) 1.65%, rgba(255, 255, 255, 0) 62.03%);
      -webkit-background-clip: text;
      background-clip: text;
      -webkit-text-fill-color: transparent;
      text-fill-color: transparent;

      .icon{
        width: 1.1rem;
        min-height: 1.1rem;
        background: url('./assets/khhxrw/bqicon.svg') no-repeat;
        background-size: 100% 100%;
        margin-right: 1rem;
      }
    }

  .bg{
    margin-top: -4rem;
    background: url('./assets/khhxrw/bg2.svg') no-repeat;
    background-size: 100% 100%;
    width: 115rem;
    height: 83.6rem;
    display: flex;
    align-items: center;
    // justify-content: center;
    flex-direction: column;
    position: relative;
    .khinfoBtn{
      position: absolute;
      // right: 20rem;
      margin-left: 40rem;
      top:1.5rem;
      background: url('./assets/khhxrw/khinfoBtn.svg') no-repeat;
      background-size: 100% 100%;
      width: 4.8rem;
      height: 4.8rem;
      cursor: pointer;
    }
    .infobg{
      z-index: 1;
      position: absolute;
      // right: -12rem;
      margin-left: 75rem;

      top:0rem;
      background: url('./assets/khhxrw/infobg.svg') no-repeat;
      background-size: 100% 100%;
      width: 30rem;
      height: 36.1rem;
      padding-top:1rem;
      .close{
        background: url('./assets/khhxrw/close.svg') no-repeat;
        background-size: 100% 100%;
        width: 3.1rem;
        height: 3.1rem;
        position: absolute;
      right: -1rem;
      top:-1rem;
      cursor: pointer;
      }
      .texts{
        padding-left: 2rem;

        display: flex;
        font-size: 1.4rem;
        color: white;
        margin-top: 1.7rem;
        .left-text{
          color:rgba(44, 166, 255, 1) ;
          width:7rem;
        }
      }
    }
    .titlebg{
      background: url('./assets/khhxrw/titleBg.svg') no-repeat;
        background-size: 100% 100%;
        min-width: 25.2rem;
        min-height: 7.8rem;
        font-size: 2.5rem;
        color: white;
        font-weight: 500;
        text-shadow: 0px 0px 4.12px  rgba(74, 172, 249, 0.5);
        display: flex;
        align-items: center;
        justify-content: center;
        .icon{
          background: url('./assets/khhxrw/titleIcon.svg') no-repeat;
          background-size: 100% 100%;
          width: 2.8rem;
          height: 2.7rem;
          margin-left: 1rem;
          margin-top: .3rem;
          cursor: pointer;
        }

    }
    .info{
      display: flex;
      .left,.right{
        flex-shrink: 0;
        transform: translate(-12rem);
        display: flex;
        flex-direction: column;
        justify-content: space-between;
        .bq{
          position: relative;
          &:nth-child(1){
            // margin-bottom: 10rem;

          }
          &:nth-child(2){
              transform: translate(-3rem);
              // margin-bottom: 10rem;

          }
   
          .item{
            width: 37.8rem;
            min-height: 12rem;
            background: url('./assets/khhxrw/bqBg.png') no-repeat;
            background-size: 100% 100%;
            padding:1rem 0;
            padding-bottom: 2rem;
        
            .bq-body{
              display: flex;
              flex-wrap: wrap;
              padding: 0 2rem;
              gap: 2rem;
              margin-top: 1rem;
              .bqitem{
                font-size: 1.2rem;
                color:rgba(255, 255, 255, 1);
                border: 1px solid rgba(56, 119, 242, 1) ;
                box-shadow: 0px 0px 6.52px 0px rgba(1, 133, 255, 1) inset;
                padding: .3rem 2rem;
                border-radius: .5rem;
                // &:nth-child(2n){
                //   border: 1px solid rgba(56, 119, 242, 1) ;
                //   box-shadow: 0px 0px 6.52px 0px rgba(1, 133, 255, 1) inset;
                // }
                // &:nth-child(2n){
                //   border: 1px solid rgba(171, 70, 251, 1) ;
                //   box-shadow: 0px 0px 6.52px 0px rgba(171, 70, 251, 1) inset;

                // }
                // &:nth-child(3n){
                //   border: 1px solid rgba(255, 182, 40, 1) ;
                //   box-shadow: 0px 0px 6.52px 0px rgba(255, 182, 40, 1) inset;

                // }
                // &:nth-child(4n){
                //   border: 1px solid rgba(80, 208, 102, 1) ;
                //   box-shadow: 0px 0px 6.52px 0px rgba(80, 208, 102, 1) inset;

                // }

                }
                .wu{
                           border: 1px solid rgba(144, 169, 197, 1);
                           box-shadow: 0px 0px 16px 0px rgba(144, 169, 197, 0.6) inset;
                }
            }
         
          }
      
          .line1{
            width: 15.1rem;
            height: 12rem;
            background: url('./assets/khhxrw/leftbqline1.svg') no-repeat;
            background-size: 100% 100%;
            position: absolute;
            top: 50%;
            left: 37.8rem;
          }
          .line2{
            width: 25.2rem;
            height: 9rem;
            background: url('./assets/khhxrw/leftbqline2.svg') no-repeat;
            background-size: 100% 100%;
            position: absolute;
            top: 50%;
            left: 37.8rem;
          }
          .line3{
            width: 13.2rem;
            height: 5.8rem;
            background: url('./assets/khhxrw/leftbqline3.svg') no-repeat;
            background-size: 100% 100%;
            position: absolute;
            top: 50%;
            left: 37.8rem;
            margin-top: -5.8rem;
          }
        }

      }
      .left{
        .bq{
  
          &:nth-child(4){
              // transform: translate(6rem);
              display: none;

          }
          &:nth-child(5){
              // transform: translate(6rem);
              display: none;

          }
          &:nth-child(6){
              // transform: translate(6rem);
              display: none;

          }

        }
      }
      .right{
        transform: translateX(12rem);
        .bq{
          &:nth-child(1){
            // margin-bottom: 0rem;
            display: none;

          }
          &:nth-child(2){
              // margin-bottom: 0rem;
              display: none;

          }
          &:nth-child(3){
              // margin-bottom: 0rem;
              display: none;

          }
          &:nth-child(4){
              // margin-bottom: 10rem;

          }
          &:nth-child(5){
              transform: translate(3rem);
              // margin-bottom: 10rem;

          }
          &:nth-child(6){
              transform: translate(-6rem);

          }
          .line1{
              transform: scaleX(-1);
              position: absolute;
                  top: 50%;
                  left: -15.1rem;
          }
          .line2{
              transform: scaleX(-1);
              position: absolute;
                  top: 50%;
                  left: -25.2rem;
          }
          .line3{
              transform: scaleX(-1);
              position: absolute;
                  left: -13.2rem;
          }
        }
      }
    }
    .renwu-body{
       display: flex;
       min-width: 25vw;
       justify-content: center;
    }
    // .item-image{
    //   transform: translateX(-10%);
    // }
    .renwu1{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu1.png') no-repeat;
        background-size: 100% 100%;
        width: 34.4rem;
        height: 59.6rem;
        margin-top: 8rem;
    }
    .renwu2{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu2.png') no-repeat;
        background-size: 100% 100%;
        width: 24.1rem;
        height: 71.1rem;
        margin-top: 1rem;
    }
    .renwu3{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu3.png') no-repeat;
        background-size: 100% 100%;
        width: 25.3rem;
        height: 74.4rem;
        margin-top: 1rem;
    }
    .renwu4{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu4.png') no-repeat;
        background-size: 100% 100%;
        width: 17.2rem;
        height: 64.8rem;
        margin-top: 1rem;
    }
    .renwu5{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu5.png') no-repeat;
        background-size: 100% 100%;
        width: 20.9rem;
        height: 70rem;
        margin-top: 1rem;
    }
    .renwu6{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu6.png') no-repeat;
        background-size: 100% 100%;
        width: 23.7rem;
        height: 37rem;
        margin-top: 10rem;
    }
    .renwu7{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu7.png') no-repeat;
        background-size: 100% 100%;
        width: 23.7rem;
        height: 35.9rem;
        margin-top: 12rem;
    }
    .renwu8{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu8.png') no-repeat;
        background-size: 100% 100%;
        width: 30.7rem;
        height: 61.2rem;
        margin-top: 6rem;
    }
    .renwu9{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu9.png') no-repeat;
        background-size: 100% 100%;
        width: 30.5rem;
        height: 61.6rem;
        margin-top: 6rem;
    }
    .renwu10{
        flex-shrink: 0;
        background: url('./assets/khhxrw/renwu10.png') no-repeat;
        background-size: 100% 100%;
        width: 57.3rem;
        height: 57.3rem;
        margin-top: 8rem;

    }
  }
}
:deep(.cascader){
  position: absolute;
  top: 5rem;
  right: 10rem;
  z-index: 9;
  width: 250px;
  height: 32px;

  .ed-input{
    height: 32px;

  }
  .ed-input__wrapper{
    background: linear-gradient(0deg, rgba(41, 133, 182, 0.2) 0%, rgba(10, 59, 145, 0.2) 100%);
    box-shadow: 0 0 0 1px #4AACF980 inset;
  }
  .ed-tag{
    background: rgba(10, 59, 145, 0.5);
  }


}
.bottom{
  width: 100%;
  height: 4.5rem;
  background: url('./assets/khhx/bottom.png') no-repeat;
  background-size: 100% 100%;
  position: absolute;
  bottom: 0;
}
.isMobile {
  // background: none;
  .content{
    background: none;
  }

}
</style>