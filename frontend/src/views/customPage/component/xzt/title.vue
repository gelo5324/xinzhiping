<template>
    <div class="title">
        <div class="icon"></div>
        <div class="text">{{text}}</div>
        <div class="top" v-if="top">TOP{{ top }}</div>
        <div class="icon2"></div>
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
    background: linear-gradient(119.18deg, rgba(0, 82, 166, 0.437574) -8.32%, rgba(9, 17, 35, 0.0001) 76.89%);
    display: flex;
    align-items: center;
   position: relative;
//    border-bottom: 2px dotted; /* 定义边框宽度 */
//    border-image-source: linear-gradient(90deg, #00FFFF 0%, #00B2FF 17.99%, #0076FB 64.41%, #F6EE1D 105.74%);
//    border-image-slice: 1; /* 指定切片值，使整个渐变应用于边框 */
&::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 96%;
  height: 2px; /* 边线的厚度 */
//   background: linear-gradient(90deg, #00FFFF 0%, #00B2FF 17.99%, #0076FB 64.41%, #F6EE1D 105.74%);
  
  background: linear-gradient(90deg, #00FFFF 0%, #00B2FF 17.99%, #0076FB 64.41%, #F6EE1D 105.74%);
  mask: repeating-linear-gradient(
    90deg,
    black 0 3px, /* 实线的长度 */
    transparent 3px 6px /* 间隔的长度 */
  );
  -webkit-mask: repeating-linear-gradient(
    90deg,
    black 0 3px, /* 实线的长度 */
    transparent 3px 6px /* 间隔的长度 */
  );
}
.top{
    font-family: DIN Alternate;
font-size: 2.2rem;
font-weight: 700;
color: rgba(25, 254, 254, 1);
margin-left: 1rem;
}
    .icon{
        width: 2.4rem;
        height: 2.4rem;
        background: url('../../assets/xzt/title-icon.svg')no-repeat;
        background-size: 100% 100%;
        margin-left: .8rem;
   
    }
    .icon2{
        width: 6.6rem;
        height: .4rem;
        background: url('../../assets/xzt/title-icon2.svg')no-repeat;
        background-size: 100% 100%;
        position: absolute;
        right: 0;
        bottom: 0;
   
    }
    .text{
        font-family: YouSheBiaoTiHei;
        font-size: 2.4rem;
        font-weight: 400;
        text-underline-position: from-font;
        text-decoration-skip-ink: none;
        color:white;
        margin-left:.5rem;
        

    }
}

</style>