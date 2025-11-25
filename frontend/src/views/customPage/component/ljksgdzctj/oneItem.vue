<template>
  <div class="oneItem">
    <a  href="javascript:void(0)" @click="clickHandler" v-if="obj.url" class="xiangqing-a" > <img class="xiangqing" :src="'assets/xiangqing2.svg'"></a>

    <div class="name">{{obj.name}}</div>
     <div class="value">{{formatNumber(obj.value)}}</div>
     <div class="desc" v-if="obj.descText">{{obj.descText+formatNumber(obj.descValue)}}</div>
  </div>
</template>
<script setup>
import { reactive, ref, onMounted, watch } from 'vue'
import { isMobile } from '@/utils/utils'
import { formatNumber } from '../../utils'

const props = defineProps({
  obj: Object
})
const clickHandler=()=>{
  if(isMobile()){
    window.location.href = props.obj.url
    location.reload()
    return
  }
  window.open(props.obj.url)
}

onMounted(async () => {
 
  window.addEventListener('resize', () => {
    
  })
});
</script>
<style lang="less" scoped>
.xiangqing-a{
  position: absolute;
  top: 1rem;
  right: 2rem;
}
.oneItem {
  position: relative;
  flex: 1;
  display: flex;
  flex-direction: column;
  width: 12vw;
  height: 15vh;
  // background: red;
  color: white;
  align-items: center;
  justify-content: center;
  background: linear-gradient(360deg, rgba(57, 148, 254, 0) 12.54%, rgba(20, 80, 186, 0.28) 110.96%);
  padding: 1rem 1.5rem;
  border-radius: 10px;
  .name{
    font-size: 1.8rem;
    font-family: YouSheBiaoTiHei;
  }
  .value{
    font-size: 3rem;
    font-weight: bold;
  }
  .desc{
    font-size: 1.2rem;
    font-weight: bold;
  }

}
</style>