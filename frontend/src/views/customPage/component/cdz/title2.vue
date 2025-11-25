<template>
    <div class="title">
        <div class="conten">
            <div class="icon"></div>
            <div class="text">{{text}}</div>
        </div>
        <div class="line">
            <div class="left"></div>
            <div class="right"></div>
        </div>
  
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
    height: 4rem;
    align-items: center;
    // background: linear-gradient(270deg, rgba(47, 133, 255, 0) 0%, rgba(47, 133, 255, 0.2) 100%);
   }
   .line{
     display: flex;
     padding:0  1.2rem;
     .left{
        width: 30%;
        height: 3px;
        background: rgba(0, 134, 255, 1);

     }
     .right{
        width: 70%;
        height: 3px;
        background: rgba(8, 53, 102, 1);
        margin-left: 1rem;

     }
   }
    .icon{
     width: 1.5rem;
     height: 3rem;
     background: url("../../assets/cdz/title2.svg") no-repeat;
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