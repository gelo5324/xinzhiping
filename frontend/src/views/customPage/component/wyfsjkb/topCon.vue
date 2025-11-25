<template>
     <div class="topCon">
        <div class="itemCon">
            <chartCon :color="'#5AD8A6'" :data="data[0]"></chartCon>
            <div class="textCon">
                <div class="textItem">
                    <div class="value">{{data[0].value1}}<span>万元</span></div>
                    <div class="line"></div>
                    <div class="text">{{data[0].text1}}</div>
                </div>
                <div class="textItem">
                    <div class="value">{{data[0].value2}}<span>万元</span></div>
                    <div class="line"></div>
                    <div class="text">{{data[0].text2}}</div>
                </div>
            </div>
            <div class="botCon">
                <div class="botItem">
                    {{data[0].month}}月完成
                   <div class="value">{{data[0].value3}}<span>万元</span></div>
                </div>

            </div>
        </div>
        <div class="itemCon">
             <chartCon :color="'#FF9827'" :data="data[1]"></chartCon>

            <div class="textCon">
                <div class="textItem">
                    <div class="value">{{data[1].value1}}<span>万元</span></div>
                    <div class="line"></div>
                    <div class="text">{{data[1].text1}}</div>
                </div>
                <div class="textItem">
                    <div class="value">{{data[1].value2}}<span>万元</span></div>
                    <div class="line"></div>
                    <div class="text">{{data[1].text2}}</div>
                </div>
            </div>
            <div class="botCon">
       
                <div class="botItem">
                    今日完成
                   <div class="value">{{data[1].value3}}<span>万元</span></div>
                </div>
            </div>
        </div>
     </div>
</template>
<script setup>
import { color } from 'echarts';
import chartCon from './chart.vue'
const prop=defineProps({
    data:Array,
})
</script>
<style lang="less" scoped>
.topCon{
    display: flex;
    margin-top: 4rem;
    gap: 3rem;
    border-bottom: dashed rgba(29, 104, 145, 0.5);
    padding-bottom:2rem ;
    margin-bottom:2rem ;
    .itemCon{
        display: flex;
        flex-direction: column;
        align-items: center;
        width: 50%;
    }
    .textCon{
        display: flex;
        align-items: center;
        justify-content: center;
        margin-top: 1.5rem;
        gap: .5rem;
        .textItem{
            display: flex;
            align-items: center;
            flex-direction: column;
            
            .value{
                font-size: 2rem;
                color: #56FCFD;
                font-weight: 700;
                span{
                    font-size: 1rem;
                    margin-left: .1rem;
                }
            }
            .line{
                width: 8.1rem;
                height: 2rem;
                background:url('../../assets/wyfsjkb/line.svg') no-repeat;
                background-size: 100% 100%;
                
            }
            .text{
                font-size: 1.2rem;
                color: #38B3F9;
            }
        }
    }
    .botCon{
        margin-top: 1rem;
        display: flex;
        width: 24.1rem;
        height:4.7rem;
        background: url('../../assets/wyfsjkb/rect_bg1.png') no-repeat;
        background-size: 100% 100%;
        justify-content: center;
        align-items: center;
        .botItem{
            display: flex;
            align-items: center;
            color: #F9F34F;
            font-size: 1.6rem;
            .value{
                color: white;
                font-size: 2rem;
                margin-bottom: .4rem;
                                margin-left: .5rem;
            }
            span{
                font-size: 1.2rem;
                margin-left: .5rem;
            }
        }
    }
}
</style>