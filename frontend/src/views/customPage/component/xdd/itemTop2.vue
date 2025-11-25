<template>
    <div class="fill">
        <div class="item" v-for="(item,index) in list" :key="index">
            <div class="name">{{item.name}}</div>
            <div class="value">{{ item.value }}<span>{{ item.desc }}</span></div>
        </div>
    </div>
</template>
<script setup>
 const props=defineProps({
    list:Array
 })
</script>
<style lang="less" scoped>
.fill{
    display: flex;
    margin-top: 1rem;
    padding: 0 2rem;
    gap: 1vw;
    justify-content: space-between;
    .item{
        width: 25vw;
        height: 8.3rem;
        background: url('../../assets/xdd/rect2.svg') no-repeat;
        background-size:100% 100% ;
        display: flex;
        align-items: center;
        justify-content: space-between;
        padding:0 1rem;
        
        .value{
            color: rgba(22, 218, 251, 1);
            font-size: 2.4rem;
            margin-top: -1rem;
            span{
                font-size: 1.6rem;
                margin-left: .3rem;
                color: rgba(190, 206, 237, 1);
                border: 1px solid rgba(10, 69, 158, 1);
                background: rgba(14, 31, 65, 0.8);
                padding: 0.1rem;
            }
        }
        .name{
            font-size: 1.4rem;
            color: rgba(190, 206, 237, 1);
            margin-top: -1rem;

        }
    }
}
</style>