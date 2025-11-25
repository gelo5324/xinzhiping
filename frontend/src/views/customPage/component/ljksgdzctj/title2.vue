<template>
        <div class="title"><div class="icon"></div>{{ text }}</div>

</template>
<script setup>
const prop = defineProps({
    text:String,

})
</script>
<style lang="less" scoped>
.title{
        display: flex;
    align-items: center;
    position: relative;
    padding-left:2rem ;
    margin-top: 2rem;

    font-family: YouSheBiaoTiHei;
    font-size: 2.2rem;
    color: white;
    .icon{
        width: 1.1rem;
        height: 1rem;
        background: url(../../assets/rssjkb/t.png) no-repeat;
        background-size:100% 100%;
        margin-right: 1rem;
    }
 
}
</style>