<template>
    <div class="title">
        <div class="icon"></div>
        <div class="text">{{text}}</div>
        <template v-if="tips">
            <el-tooltip :content="tips" placement="top">
                <div class="tips"></div>

            </el-tooltip>

        </template>
    </div>
</template>
<script setup>
const prop = defineProps({
    text:String,
    tips:String,

})
</script>
<style lang="less" scoped>
.title{
    width: 100%;
    height: 2rem;
    display: flex;
    align-items: center;
    position: relative;

    font-family: YouSheBiaoTiHei;
    font-size: 2.2rem;
    font-weight: 400;
    color: #00A7FFF7;
    .icon{
        width: 1.9rem;
        height: 1.6rem;
    background: url('../../assets/cwkb/titleIcon.svg') no-repeat;
    background-size:100% 100%;
    margin-right: 1rem;
    }
    .tips{
        width: 1.4rem;
        height: 1.4rem;
        background: url('../../assets/cwkb/tips.svg') no-repeat;
        background-size:100% 100%;
        margin-left: 1rem;
        cursor: pointer;
    }

}

</style>