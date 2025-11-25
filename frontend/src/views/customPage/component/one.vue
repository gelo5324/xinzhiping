<template>
    <div class="card-body">
        <Card v-for="(item,index) in list" :key="index" :data="item"></Card>
    </div>
</template>

<script setup>
import Card from "./card.vue"
import {ref} from "vue"

 const list = ref([
    {
        text:"累计欠款/万元",
        num:"90,193",
        desc:"",
    },
    {
        text:"累计货值/万元",
        num:"90,193",
        desc:"财务减值金额：1464.93",
    },
    {
        text:"累计欠款/万元",
        num:"90,193",
        desc:"",
    },
    {
        text:"现有货值/万元",
        num:"90,193",
        desc:"可售货值：1464.93  ｜  不可售货值：1464.93",
    },
    {
        text:"现有市值/万元",
        num:"90,193",
        desc:"销售回款：1464.93  ｜  租赁回款：1464.93",
    },
    {
        text:"货值损溢(工抵价格-销售价格)/万元",
        num:"90,193",
        desc:"",
    },
 ])
</script>

<style lang="less" scoped>

.card-body{
    display: flex;
    gap: 2rem;

}

</style>