<template>
  <div class="item-body">
       <div class="text">{{ obj.text }}</div>
       <div class="item" v-for="(item,index) in obj.list" :key="index">
           <div class="name">{{ item.name }}<span>{{ item.desc }}</span></div>
           <div class="value">{{ item.value }}</div>

       </div>
  </div>
</template>

<script setup>
const prop = defineProps({
    obj:Object,

})
</script>

<style lang="less" scoped>
.item-body{
    display: flex;
    width: 100%;
    height: 7.5vh;
    justify-content: space-between;
    border: 1px solid rgba(78, 158, 255, 0.6);
    align-items: center;
    padding: 0 2rem;
    .text{
        writing-mode: vertical-lr; /* 文字从右向左垂直排列 */
        font-weight: bold;
        font-size: 1.8rem;
        letter-spacing: .1rem;
        width: 5rem;
        height: 9rem;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-right: -3rem;
    }
    .item{
        width: 18rem;
        height: 6rem;
        background: url('../../assets/cwkb/itembg2.svg') no-repeat;
        background-size:100% 100%;
        display: flex;
        align-items: center;
        justify-content: space-between;
        padding: 0 1rem;
        .value{
            color:rgb(0, 167, 255);
            font-size: 2.4rem;
        }
        .name{
            color: rgb(255, 255, 255);
            font-size: 1.2rem;
            display: flex;
            flex-direction: column;
            span{
                color:rgba(255,255,255,0.5)
            }
            

        }
    }
}
</style>