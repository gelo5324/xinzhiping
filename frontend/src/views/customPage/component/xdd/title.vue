<template>
    <div class="title">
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
    .text{
        border-left: 2px solid rgba(22, 218, 251, 1);
        font-family: YouSheBiaoTiHei;
        font-size: 2.4rem;
        font-weight: 400;
        text-underline-position: from-font;
        text-decoration-skip-ink: none;
        color:rgba(22, 218, 251, 1);
        margin-left:.5rem;
        line-height: 1.5rem;
        padding-left: 1.5rem;
        margin-top: 1em;
        margin-left: 2rem;
    }
}

</style>