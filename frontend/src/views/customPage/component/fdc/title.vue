<template>
    <div class="title">
        <div class="text">{{text}}</div>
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
    width: 17.1rem;
    height: 2.8rem;
    background: url('../../assets/fdc/titleBg.svg')no-repeat;
    background-size:100% 100%;
    display: flex;
    align-items: center;
    margin: 2rem;

    .text{
        font-family: YouSheBiaoTiHei;
        font-size: 2.2rem;
        color: rgba(255, 255, 255, 1);
        margin-left: 4rem;
   
    }
    
}

</style>