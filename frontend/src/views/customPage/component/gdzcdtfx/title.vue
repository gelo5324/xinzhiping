<template>
    <div class="title">
        <div class="icon"></div>
        <div class="text">{{text}}         <span class="top" v-if="top">TOP{{ top }}</span>    </div>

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
    display: flex;
    align-items: center;
    background: linear-gradient(270deg, rgba(9, 86, 248, 0.0001) 0%, rgba(9, 86, 248, 0.15) 100%);
    .icon{
        width: 1rem;
        height: 2rem;
        background: url('../../assets/gdzcdtfx/headerIcon.svg') no-repeat;
        margin: 0 1rem;
    }
    .text{
        font-family: YouSheBiaoTiHei;
        font-size: 2.2rem;
        font-weight: 400;
        color:rgba(0, 23, 58, 1);
    }
}

</style>