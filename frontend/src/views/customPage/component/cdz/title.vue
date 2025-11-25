<template>
    <div class="title">
        <div class="conten">
            <div class="icon"></div>
            <div class="text">{{text}}</div>
        </div>
        <div class="line"></div>
  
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

   .conten{
    display: flex;
    width: 100%;
    height: 3.4rem;
    align-items: center;
    background: linear-gradient(270deg, rgba(47, 133, 255, 0) 0%, rgba(47, 133, 255, 0.2) 100%);
   }
   .line{
    width: 100%;
    height: 1px;
    background: linear-gradient(90deg, #19528C 0%, #19528C 68.5%, rgba(25, 82, 140, 0) 99.5%);

   }
    .icon{
     width: 2.4rem;
     height: 2.4rem;
     background: url("../../assets/cdz/title.svg") no-repeat;
     background-size: 100% 100%;
     margin: 1.2rem;
    }
    .text{
        font-family: YouSheBiaoTiHei;
        font-size: 2rem;
        font-weight: 400;
        background: linear-gradient(180deg, #FFFFFF 53.27%, #CDE4FF 62.15%, #95CCFF 70.83%);
        -webkit-background-clip: text;
        background-clip: text;
        color:transparent;
 
    }
}

</style>