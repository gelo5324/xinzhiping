<template>
    <div class="titlebody">

    <div class="title" :class={isPointer:tips} @click="click">
        <div class="text"> {{text}}
        </div>
        <img v-if="desc" @click="clickDesc" class="xiangqing" :src="'assets/xiangqing2.svg'">
    </div>    </div>

</template>

<script setup>
import {isMobile} from '@/utils/utils'
const props = defineProps({
    text: {
        type: String,
        required: true,
    },
    tips: String,
    desc: String,
});
const emit = defineEmits(['clickHandler'])
const click=()=>{
  if(!props.tips)return;
  emit('clickHandler')
}
const clickDesc=()=>{
  if(!props.desc)return;
  if(isMobile()){
    window.location.href = props.desc
    location.reload()
    return
  }
  window.open(props.desc)
}
</script>

<style lang='less' scoped>
.titlebody {
    width: 100%;
    display: flex;
    justify-content: center;
    position: relative;

    
}
.xiangqing{
    position: absolute;
    right: 2rem;
    top: 4rem;
cursor: pointer;
}
.title {
    width: 88.3rem;
    height: 4rem;
    background: url('../../assets/ttyjkb/title2.png') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    display: flex;
    justify-content: center;
    align-items: center;
    color:#63D6FF;
    font-size: 2.6rem;
    font-family: YouSheBiaoTiHei;
    margin-top:2rem;
    .text{
        margin-top:-2rem
    }
    .tips{
        width: 1.4rem;
    height: 1.4rem;
    background: url('../../assets/ttyjkb/desc.svg') no-repeat;
    background-size: 100% 100%;
    cursor: pointer;
    margin-top:-2rem;
    margin-left:.5rem;

    }
  
}
.isPointer{
        cursor: pointer;
    }
</style>