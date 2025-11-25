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
    width: 105%;
    height: 9.8rem;
    background: url('../../assets/xsj/titlebg.svg')no-repeat;
    background-size: 100% 100%;
    display: flex;
    align-items: center;
    position: relative;

    font-family: YouSheBiaoTiHei;
font-size: 2.4rem;
font-weight: 400;
color: rgba(117, 189, 255, 1);

.text{
    margin-top: -2rem;
}
.desc{
    font-family: YouSheBiaoTiHei;
    font-size: 1.6rem;
    font-weight: 400;
    margin-top: -1.7rem;


}
}

</style>