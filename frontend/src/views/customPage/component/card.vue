<template>
  <div class="card">
      <div class="text">{{ data.text }}</div>
      <div class="num">{{ data.num }}</div>
      <div class="desc">{{ data.desc }}</div>
       
  </div>
</template>

<script setup>
const prop = defineProps({
    data:{
        type:Object,
        default:{}
    }

})
</script>

<style lang="less" scoped>
.card{
    width: 28.5rem;
    height: 13.4rem;
    display: flex;
    flex-direction: column;
}
.text{
    font-family: PingFang SC;
    font-size: 1.4rem;
    font-weight: 400;
    text-align: center;
    color: rgba(255, 255, 255, 0.5);
    margin-top: 1.3rem;
   
}
.num{
    font-family: DIN Alternate;
font-size: 4.8rem;
font-weight: 700;
text-align: center;
line-height: 1;
color:white;
background: linear-gradient(180deg, #F1F9FF 40.37%, #2985B6 97.9%);
//   background: -webkit-linear-gradient(#eee, #333);
  -webkit-background-clip: text;
  background-clip: text;
  -webkit-text-fill-color: transparent;
  text-fill-color: transparent;
  display: inline-block;
  margin-top: 2rem;
}
.desc{
    font-family: PingFang SC;
font-size: 1.2rem;
font-weight: 500;
text-align: center;
color: rgba(41, 133, 182, 1);
margin-top: .3rem;

}


</style>