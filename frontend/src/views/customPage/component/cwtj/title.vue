<template>
    <div class="title">
        <div class="text">{{text}}</div>
        <div class="desc" v-if="desc">{{desc}}</div>
    </div>
</template>
<script setup>
const prop = defineProps({
    text:String,
    desc:String,

})
</script>
<style lang="less" scoped>
.title{
    width: 45rem;
    height: 4.3rem;
    background: url('../../assets/cwtj/cwtitlebg.svg')no-repeat;
    background-size: 100% 100%;
    display: flex;
    align-items: center;
    position: relative;

    font-family: YouSheBiaoTiHei;
font-size: 2rem;
font-weight: 400;
color: #FFFFFF;

.text{
    margin-top: -.5rem;
    margin-left: 4.6rem;
}
.desc{
    font-family: YouSheBiaoTiHei;
    font-size: 1.6rem;
    font-weight: 400;
    margin-top: -1.7rem;


}
}

</style>