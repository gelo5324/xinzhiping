<template>
    <div class="title">
        <div class="icon"></div>
        <div class="text">{{text}}</div>
        <div class="top" v-if="top">{{top}}</div>
    </div>
</template>
<script setup>
const prop = defineProps({
    text:String,
    top:String,

})
</script>
<style lang="less" scoped>
.title{
    width: 100%;
    height: 3.4rem;
    background: url('../../assets/tfzx/titleBg.svg')no-repeat;
    background-size:100% 100%;
    display: flex;
    align-items: center;
    // margin: 2rem;
    .icon{
        width: 1.2rem;
        height: 1.4rem;
        background: url('../../assets/tfzx/titleIcon.svg')no-repeat;
        background-size:100% 100%;
        margin-left: 1.3rem;
    }
    .text{
        font-family: YouSheBiaoTiHei;
        font-size: 2.2rem;
        color: rgba(255, 255, 255, 1);
        margin-left: .8rem;
   
    }
    .top{
        font-family: PingFang SC;
        font-size: 1rem;
        font-weight: 500;
        margin-left: 1.4rem;
        color: rgba(255, 255, 255, .7);


    }
    
}

</style>