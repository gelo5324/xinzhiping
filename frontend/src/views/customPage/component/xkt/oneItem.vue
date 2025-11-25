<template>
  <div class="oneItem">
    <div class="top">
      <div class="icon"></div>
      <div class="text">{{ obj.name }}</div>
      <div class="hb-text">环比</div>
      <div class="arrow" v-if="obj.hb >= 0"></div>
      <div class="arrow2" v-else></div>
      <div class="value" :class="{ valuejiang: obj.hb < 0 }">{{ obj.hb }}%</div>
    </div>
    <div class="bottom">
      <div class="nian-item">
        <div class="num">{{ obj.ys }}</div>
        <div class="text">预算(万元)</div>
      </div>
      <div class="nian-item">
        <div class="num">{{ obj.sj }}</div>
        <div class="text">实际(万元)</div>
      </div>
      <div class="nian-item">
        <div class="num">{{obj.ysb}}%</div>
        <div class="text">预实比</div>
      </div>
    </div>
  </div>
</template>
<script setup>
import { reactive, ref, onMounted, watch } from 'vue'

const props = defineProps({
  obj: Object
})

onMounted(async () => {
 
  window.addEventListener('resize', () => {
    
  })
});
</script>
<style lang="less" scoped>
.oneItem {
  flex: 1;
  display: flex;
  flex-direction: column;
  width: 18vw;
  height: 13vh;
  // background: red;
  color: white;
  align-items: center;
  background: linear-gradient(360deg, rgba(57, 148, 254, 0) 12.54%, rgba(20, 80, 186, 0.28) 110.96%);
  padding: 1rem 1.5rem;
  border-radius: 10px;
  .top {
    width: 100%;
    display: flex;
    align-items: center;
    .icon {
      width: 2px;
      height: 1.1rem;
      background: linear-gradient(180deg, #18bbe3 0%, rgba(24, 187, 227, 0) 133.33%);
    }
    .text {
      flex: 1;
      font-family: YouSheBiaoTiHei;
      font-size: 1.9rem;
      font-weight: 400;
      margin-left: 1rem;
    }
    .hb-text {
        font-size: 1.2rem;
        margin-left: 1rem;
        margin-right: .5rem;
    }
    .arrow {
      width: 0;
      height: 0;
      border-left: 0.5rem solid transparent;
      border-right: 0.5rem solid transparent;
      border-bottom: 1rem solid rgba(251, 87, 41, 1);
    }
    .arrow2 {
      width: 0;
      height: 0;
      border-left: 0.5rem solid transparent;
      border-right: 0.5rem solid transparent;
      border-top: 1rem solid rgba(94, 255, 90, 1);
    }
    .value {
      margin-left: 0.5rem;

      font-size: 1.2rem;
      color: rgba(251, 87, 41, 1);
    }
    .valuejiang {
      color: rgba(94, 255, 90, 1);
    }
    .sy{
        font-size: 1.2rem;

    }
  }
  .bottom{
    width: 100%;
    display: flex;
    margin-top: 1rem;
    .nian-item{
      flex: 1;
      text-align: center;
      .num{
        font-family: DIN Alternate;
        font-size: 2.8rem;
        font-weight: 700;
        color: #19FEFE;
      }
      .text{
        color: white;
        font-size: 1.2rem;
      }
    }
  }
}
</style>