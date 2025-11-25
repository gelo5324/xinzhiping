<template>
    <div class="card-body">
        <div class="left" v-if="!mobile">
            <div class="title1"></div>
            <div class="topleft1">
                <div class="top">{{texObj.swgd.num}}<span class="wy">万元</span></div>

            </div>
            <div class="topleft2">

            <div class="one">{{texObj.xssh.num}}<span class="wy">万元</span>
            </div>
        </div>
            <div class="topleft3">

            <div class="two">{{texObj.cwgz.num}}<span class="wy">万元</span></div>
        </div>

        </div>
        <div class="center" v-else>
            <div class="ljqk"><div class="s">

            </div>
            <a @click="clickHandler1" href="javascript:void(0)"  class="xiangqing-a" > <img class="xiangqing" :src="'assets/xiangqing.svg'"></a>
            </div>
            <div class="top">{{texObj.ljqk.num}}<span class="wy">万元</span> </div>
            <div class="xjhk">现金回款：{{texObj.xjhk.num}}万元 应收应付冲抵：{{texObj.yfys.num}}万元</div>
            <div class="one">
                <!-- <div  class="two1">{{texObj.swgd.num}}<span class="wy">万元</span></div> -->
                <!-- <div class="two">{{texObj.ljgd.num}}<span class="wy">万元</span></div> -->
            </div>
        </div>
        <div class="center" v-if="!mobile">
            <div class="ljqk"><div class="s">

            </div>
            <a @click="clickHandler1" href="javascript:void(0)"  class="xiangqing-a" > <img class="xiangqing" :src="'assets/xiangqing.svg'"></a>

            </div>
            <div class="top">{{texObj.ljqk.num}}<span class="wy">万元</span> </div>
            <div class="xjhk">现金回款：{{texObj.xjhk.num}}万元 应收应付冲抵：{{texObj.yfys.num}}万元</div>
            <div class="one">
                <!-- <div  class="two1">{{texObj.swgd.num}}<span class="wy">万元</span></div> -->
                <!-- <div class="two">{{texObj.ljgd.num}}<span class="wy">万元</span></div> -->
            </div>
        </div>
        <div class="left" v-else>
            <div class="title1"></div>
            <div class="topleft1">
                <div class="top">{{texObj.swgd.num}}<span class="wy">万元</span></div>

            </div>
            <div class="topleft2">

            <div class="one">{{texObj.xssh.num}}<span class="wy">万元</span>
            </div>
        </div>
            <div class="topleft3">

            <div class="two">{{texObj.cwgz.num}}<span class="wy">万元</span></div>
        </div>

        </div>
        <div class="right">
            <div class="title2"></div>

            <a @click="clickHandler2"  href="javascript:void(0)"  class="xiangqing-a" > <img class="xiangqing xiangqingam" :src="'assets/xiangqing.svg'"></a>
            <div class="topright1">

            <div class="top">{{texObj.ljgd.num}}<span class="wy">万元</span> </div>
            </div>
            <div class="topright2">

            <div class="one">
                <div class="xiangqing-text" @click="clickHandler3">（详情）</div>

                <div class="two ">{{texObj.ljqh.num}}<span class="wy">万元</span></div>
            <div class="two">{{texObj.hzsy.num}}<span class="wy">万元</span></div>
            <div class="two">{{texObj.xyhz.num}}<span class="wy">万元</span></div>
            <span class="hk">销售回款：{{texObj.xshk.num}}万元</span>
            </div>
        </div>
  
        </div>
    </div>
</template>

<script setup>
import { getData } from '@/api/chart'
import one from '../json/one.json';
import {ref,onMounted,reactive} from 'vue'
import { forIn } from 'lodash';
import { isMobile } from '@/utils/utils'
const mobile = ref(isMobile())

const clickHandler1=()=>{
    if(isMobile()){
    window.location.href = '/mobile.html#/de-link/wlxAULUM'
    return
  }
  window.open('/#/de-link/wlxAULUM')
}
    const clickHandler2=()=>{
        if(isMobile()){
        window.location.href = '/mobile.html#/de-link/jfJZF7Zm'
        return
    }
    window.open('/#/de-link/jfJZF7Zm')
    }
const clickHandler3=()=>{
    if(isMobile()){
    window.location.href = '/#/custom/gdzcqhtj/xaR0H04n'
    location.reload()

    return
    }
    window.open('/#/custom/gdzcqhtj/xaR0H04n')
}
const texObj=reactive({
    ljqk:{name:"累计欠款",num:0},
    ljqh:{name:"累计去化",num:0},
    hzsy:{name:"货值损益",num:0},
    xyhz:{name:"现有货值",num:0},
    cwgz:{name:"财务挂帐",num:0},
    xssh:{name:"协商审核",num:0},
    swgd:{name:"尚未工抵",num:0},
    ljgd:{name:"累计工抵",num:0},
    xshk:{name:"销售回款",num:0},
    yfys:{name:"应收应付冲抵",num:0},
    xjhk:{name:"现金回款",num:0},
})  

function formatNumber(num) {
  num=num||0
  num=Math.round(num);
    return num.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
}
onMounted(()=>{
    getData(one).then(res=>{
    console.log(res)
    for(let i in texObj){
        let obj=texObj[i];
        let find=res.xAxis.find(e=>e.name==obj.name);
        if(find){
            obj.num=formatNumber(res.data.tableRow[0][find.dataeaseName])
        }
    }
})
})


</script>

<style lang="less" scoped>
.xjhk{
    color: #44FFFE;
    font-size: 1.4rem;
    text-align: center;
    margin-top: -1rem;
}
.wy{
    font-size: 1.2rem;
    margin-left: .2rem;
    letter-spacing: 0;
}
.xiangqing{
    width: 6rem;
    height: 2rem;
    cursor: pointer;
}
.xiangqingam{
    width: 6.4rem;
    height: 2.8rem;
    cursor: pointer;
}
.card-body{
    width: 100%;
height: 38.3vh;
// background: url('../assets/bg2_1.svg') no-repeat;
// background-size: 100% 100%;
color:white;
display: flex;
.left{
     display: flex;
     flex-direction: column;
     width: 27.5vw;
     height: 38.3vh;
     background:url('../assets/left1.svg') no-repeat;
     background-size: 100% 100%;

    //  background: rgba(255,255,255,0.2);
    .title1{
        width: 11.8rem;
     height: 1.9rem;
     background:url('../assets/title1.svg') no-repeat;
     background-size: 100% 100%;
     margin-top: 2.5rem;
     margin-left: 2.5rem;

    }
    .topleft1{
        width: 45rem;
        height: 9.4rem;
        background:url('../assets/topleft1.svg') no-repeat;
        background-size: 100% 100%;
        margin-top: 2rem;
        margin-left: 50%;
        transform: translateX(-22.5rem);


    }
    .topleft2{
        width: 38.4rem;
        height: 6.8rem;
        background:url('../assets/topleft2.svg') no-repeat;
        background-size: 100% 100%;
        margin-top: 3rem;
        margin-left: 50%;
        transform: translateX(-19.2rem);


    }
    .topleft3{
        width: 38.4rem;
        height: 6.8rem;
        background:url('../assets/topleft3.svg') no-repeat;
        background-size: 100% 100%;
        margin-top: 3rem;
        margin-left: 50%;
        transform: translateX(-19.2rem);


    }
     .top{
        font-family: DIN Alternate;
        font-size: 3.8rem;
        font-weight: 700;
        letter-spacing: 0.1em;
        text-align: center;
        margin-top: 3.5rem;

     }
     .one{
        font-family: DIN Alternate;
        font-size: 3.4rem;
        font-weight: 700;
        text-align: right;
        margin-top: 1rem;
        margin-right: 2rem;
     }
     .two{
        font-family: DIN Alternate;
        font-size: 3.4rem;
        font-weight: 700;
        text-align: right;
        margin-top:1rem;
        margin-right: 2rem;

     }

}
.center{
    display: flex;
    flex-direction: column;
    width: 38vw;
    // height: 40rem;
    .ljqk{
        text-align: center;
        font-size: 2.4rem;
        margin-top: 17rem;
        display: flex;
        justify-content: center;
        align-items: center;
        .s{
            width: 13.1rem;
            height: 2.1rem;
            background:url('../assets/faguang.svg') no-repeat;
            background-size: 100% 100%;
            margin-left: -5rem;

        }

    }
    .ljqkzl{
        font-size: 2.4rem;
        color: rgba(255, 255, 255, 0.8);
        text-align: center;
        font-weight: 500;

    }
    .xiangqing-a{
        margin-top: .5rem;
        margin-left: 1rem;
        // transform: translateX(-4.2rem);
        // margin-left: 65rem;

    }
    //  background: rgba(255,255,255,0.2);
    .top{
        font-family: DIN Alternate;
font-size: 5.6rem;
font-weight: 700;
letter-spacing: 0.1em;
text-align: center;
// margin-top: 3.2rem;


     }
     .one{
        display: flex;
        font-family: DIN Alternate;
            font-size: 4.2rem;
            font-weight: 700;
            margin-top:11rem;
            // justify-content: space-between;
            // gap: 23rem;
            padding-left: 18rem ;
            .two1{
                width: 20rem;
            }
            .two{
                padding-left: 14rem ;

            }

     }
}
.right{
    display: flex;
     flex-direction: column;
     width: 27.5vw;
     height: 38.3vh;
     background:url('../assets/left1.svg') no-repeat;
     background-size: 100% 100%;
     position: relative;
    .xiangqing-a{
        margin-top: -2.3rem;
        // margin-r: 45rem;
        margin-right: 3rem;
        margin-left:auto;

    }
    .title2{
        width: 11.8rem;
     height: 1.9rem;
     background:url('../assets/title2.svg') no-repeat;
     background-size: 100% 100%;
     margin-top: 2.5rem;
     margin-left: 2.5rem;

    }
    .topright1{
        width: 45rem;
        height: 9.4rem;
        background:url('../assets/topright1.svg') no-repeat;
        background-size: 100% 100%;
        margin-top: 2rem;
        margin-left: 50%;
        transform: translateX(-22.5rem);


    }
    .topright2{
        width: 41rem;
        height: 20.1rem;
        background:url('../assets/topright2.svg') no-repeat;
        background-size: 100% 100%;
        // margin-top: 2rem;
        margin-left: 50%;
        transform: translateX(-20.5rem);


    }
    .top{
        font-family: DIN Alternate;
font-size: 3.8rem;
font-weight: 700;
letter-spacing: 0.1em;
text-align: center;
margin-top: 3.7rem;
    }
    .one{
        display: flex;
        justify-content: space-between;
        font-family: DIN Alternate;
font-size: 3.4rem;
// padding-right: 2.8rem;
// padding-left: 3.5rem;
position: relative;
.two{
//  width: 14rem;
    //  background: rgba(255,255,255,0.2);
     margin-top: 13.5rem;
     text-align: center;
    //  display: flex;
    //  flex-direction: column;

 
}
.ljqh{
    cursor: pointer;
    border-bottom: 2px solid rgba(255, 255, 255, 1);
}
.hk{
        font-family: PingFang SC;
font-size: 1.2rem;
font-weight: 500;
color: #6AABF8;
position: absolute;
// text-align: center;
top:19.5rem;
// background: red;
width: 14rem;
;


     }
     .xiangqing-text{
        cursor: pointer;
        font-size: 1.2rem;
        color: #6AABF8;
        position: absolute;
        top: 11.2rem;
        left: 6rem;
     }

    }
}
}


// @media screen and (min-height: 1080px){
//   .card-body{
//     transform-origin: top;
//     transform: scaleY(0.88);
//   }
//   }
</style>