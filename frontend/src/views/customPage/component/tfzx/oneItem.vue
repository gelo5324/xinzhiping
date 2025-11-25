<template>
  <div class="oneItem">
    <div class="top">
         {{ obj.sy }}
    </div>
    <div class="bottom">
        <div v-for="(item,index) in obj.data" :key="index" class="item">
            <div class="value">{{item.value}}</div>
            <div class="name">{{item.name}}</div>
            <div class="desc" v-if="item.gl">{{item.gl}}</div>
            <div class="desc"  v-if="item.ds">{{item.ds}}</div>

        </div>
    </div>
  </div>
</template>
<script setup>
import * as echarts from 'echarts'
import { reactive, ref, onMounted, watch } from 'vue'

const props = defineProps({
  obj: Object
})
</script>
<style lang="less" scoped>
.oneItem {
  display: flex;
  flex-direction: column;
  width:calc(100% - 2rem);
  height: calc(100% - 5rem);
  background: linear-gradient(180.11deg, #003871 0.1%, rgba(0, 56, 113, 0.34375) 48.35%, rgba(0, 56, 113, 0.05) 105.38%);
  border-radius: .4rem;
  margin: 1rem;

  .top{
   font-size: 1.2rem;
     margin-top: 1.5rem;
  }
  .item{
    display: flex;
    flex-direction: column;
    align-items: center;
  }
  .bottom{
    display: flex;
    padding: 1.5rem;
    justify-content: space-between;
    .value{
      font-size: 2.4rem;
      color:rgba(25, 254, 254, 1);
    }
    .desc{
      font-size:1rem;
      color: rgba(106, 171, 248, 1);
    }

    
  }
}
</style>