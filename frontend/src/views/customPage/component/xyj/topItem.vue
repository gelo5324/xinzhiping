<template>
  <div class="top-body">
    <div class="top">
      <div class="top-item" v-for="(item, index) in obj" :key="index">
        <div class="item">
          <div class="text">{{ item.name }}</div>
          <div class="num">{{item.value}}</div>
        </div>
        <div class="item2" v-if="item.num!=undefined&&item.num>=0">
          <div class="text">环比上升</div>
          <div class="num">
            <div class="arrow"></div>
            <div class="text">{{ item.num }}%</div>
          </div>
        </div>

      <div class="item2" v-if="item.num!=undefined&&item.num<0">
                        <div class="text">环比下降</div>
                        <div class="num">
                            <div class="arrow2"></div>
                            <div class="text2">{{ item.num }}%</div>
                        </div>
                    </div>
      </div>

    </div>
    <div class="topbg"></div>
  </div>
</template>
<script setup>
const prop = defineProps({
  obj: Array
})
</script>

<style lang="less" scoped>
.top-body {
  .top {
    z-index: 1;
    padding-top: 1rem;
    display: flex;
    justify-content: center;
    gap: 6rem;
    .top-item {
      display: flex;
      justify-content: space-between;
      gap: .5rem;
      
    }
    .item {
      text-align: center;
      margin-left: 4rem;
      .text {
        color: rgba(255, 255, 255, 0.5);
        font-size: 1.2rem;
      }
      .num {
        color: rgba(255, 255, 255, 1);
        font-size: 3.2rem;
      }
    }
    .item2 {
      margin-top: 2.7rem;
      .text {
        color: rgba(255, 255, 255, 1);
        font-size: 1rem;
      }
      .num {
        display: flex;
        align-items: center;

        .text {
          margin-left: 0.5rem;
          color: rgba(251, 87, 41, 1);
          font-size: 1.2rem;
        }
        .text2 {
          margin-left: 0.5rem;

          color: rgba(94, 255, 90, 1);
          font-size: 1.2rem;
        }
      }
    }
  }
  .topbg {
    z-index: 0;
    margin-top: -4.2rem;
    width: 100%;
    height: 5.3rem;
    background: url('../../assets/xyj/onetopbg.svg') no-repeat;
    background-size: 100% 100%;
  }
}
</style>