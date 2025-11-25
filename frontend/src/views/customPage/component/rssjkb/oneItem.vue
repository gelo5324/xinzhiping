<template>
  <div class="oneItem">
      <div class="item-top">
          <div class="icon"></div>
          <div class="text">
             <div class="title">{{item.title}}</div>
             <div class="value">{{item.value}}</div>
          </div>
      </div>
      <div class="item-bot">
        <div class="bot">
            <div class="title2">{{item.title2}}</div>
            <div class="value2">{{item.value2}}</div>
        </div>
           <div class="bot">
            <div class="title2">{{item.title3}}</div>
            <div class="value2">{{item.value3}}</div>
        </div>
      </div>
  </div>
</template>

<script setup>
import {ref} from 'vue'
const props = defineProps({
  item: {
    type: Object,
    required: true
  }
})

</script>

<style lang="less" scoped>
.oneItem{
  width: 22.5vw;
  height: 100%;
  display: flex;
  flex-direction: column;
  .item-top{
    display: flex;
    align-items: center;
    justify-content: center;
    .icon{
      width: 7.7rem;
      height: 7.7rem;
      background: url('../../assets/rssjkb/ren.svg') no-repeat;
      background-size: 100% 100%;
      margin-right: 2rem;
    }
    .text{
      color: #ffffff;
      font-size: 1.6rem;
      .title{
        font-size: 1.6rem;
        color: #6bcbf7;
      }
      .value{
        font-size: 3rem;
        font-weight: bold;
      }
    }
  }
  .item-bot{
    display: flex;
    justify-content: space-between;
    background: url('../../assets/rssjkb/oneItem.svg') no-repeat;
    background-size: 100% 100%;
    height:8.9rem;
    padding: 0 6rem;

    .bot{
      margin-top: 1.2rem;
      display: flex;
      align-items: center;
      justify-content: center;
      color: #ffffff;
      gap: 1.2rem;
      .title2{
        font-size: 1.6rem;
      }
      .value2{
        font-size: 2.4rem;
        font-weight: bold;
        color: #ffffff;
      }
    }
  }
  
}


</style>