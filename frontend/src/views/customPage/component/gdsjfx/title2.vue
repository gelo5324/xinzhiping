<template>
    <div class="title">
        <div class="icon"></div>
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
    width: 100%;
    height: 4.4rem;
    display: flex;
    align-items: center;
   position: relative;
   margin-top: 1rem;
   .icon{
     width: 3rem;
     height: 1.2rem;
     background: url('../../assets/gdsjfx/titleIcon.svg') no-repeat;
     background-size: 100% 100%;
     margin-left: 2rem;
   }

    .text{
        font-family: YouSheBiaoTiHei;
        font-size: 2rem;
        font-weight: 400;
        text-underline-position: from-font;
        text-decoration-skip-ink: none;
        color:white;
        margin-left:1rem;
        

    }
}

</style>