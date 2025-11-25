<template>
  <div class="one">
           <div class="item" v-for="(item, index ) in list" :key="index" :style="{color:item.color}" v-loading="loadingData">
               <div class="num">{{ item.num }}<div class="suffix">{{ item.suffix }}</div></div>
               <div class="name">{{ item.name }}</div>
           </div>
  </div>
</template>

<script setup>
const props=defineProps({
  list:Object,
  loadingData:Boolean,
})
</script>

<style lang="less" scoped>
.one{
  display: flex;
  width: calc(100vw - 8rem);
  gap: 2rem;
  justify-content: space-between;
  .item{
    width: 100%;
    display: flex;
    height: 12rem;
    flex-direction: column;
    // border-radius: 1rem;
    background: rgba(255,255,255,.8);
    justify-content: center;
    font-weight: bold;

    .name{
      font-size: 1.6rem;
      display: flex;
      justify-content: center;
      color: #1a1919;
    }
    .num{
      font-size: 4.2rem;
      display: flex;
      justify-content: center;
      // align-items:end;

      .suffix{
        font-size: 1.4rem;
        margin-top:3.2rem;
        margin-left: .5rem;
        color:#C3CCCE;
        
      }
    }
  }
}


</style>