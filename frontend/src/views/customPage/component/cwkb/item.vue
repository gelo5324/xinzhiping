<template>
  <div class="item-body">
       <div class="text">{{ obj.text }}</div>
       <div class="item" v-for="(item,index) in obj.list" :key="index">
           <div class="value">{{ item.value }}</div>
           <div class="name">{{ item.name }}</div>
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
    height: 11vh;
    justify-content: space-between;
    border: 1px solid rgba(78, 158, 255, 0.6);
    align-items: center;
    padding: 0 2rem;
    .text{
        writing-mode: vertical-lr; /* 文字从右向左垂直排列 */
        font-weight: bold;
        font-size: 2.2rem;
        letter-spacing: .5rem;
        width: 5rem;
        height: 9rem;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-right: -3rem;
    }
    .item{
        width: 11.1rem;
        height: 9rem;
        background: url('../../assets/cwkb/itembg.svg') no-repeat;
        background-size:100% 100%;
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        .value{
            color:rgb(0, 167, 255);
            font-size: 2.8rem;
        }
        .name{
            color: rgb(255, 255, 255);
            font-size: 1.2rem;

        }
    }
}
</style>