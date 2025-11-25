<template>
    <div class="fill">
        <div class="item" v-for="(item,index) in list" :key="index">
            <div class="value">{{ item.value }}<span>{{ item.desc }}</span></div>
            <div class="name">{{item.name}}</div>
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
    margin-top: 4rem;
    padding: 0 3rem;
    gap: 2rem;
    justify-content: center;
    .item{
        width: 16.4rem;
        height: 8.9rem;
        background: url('../../assets/xcd/rect.svg') no-repeat;
        background-size:100% 100% ;
        display: flex;
        align-items: center;
        justify-content: center;
        flex-direction: column;
        
        .value{
            color: rgba(22, 218, 251, 1);
            font-size: 3.2rem;
            span{
                font-size: 1.6rem;
                color: rgba(190, 206, 237, 1);
            }
        }
        .name{
            font-size: 1.4rem;
            color: rgba(190, 206, 237, 1);
            margin-top: -.8rem;

        }
    }
}
</style>