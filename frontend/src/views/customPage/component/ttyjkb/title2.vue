<template>
    <div class="titlebody">

    <div class="title" :class={isPointer:tips} @click="click">
        <div class="text"> {{text}}
        </div>
        <template v-if="tips">
            <!-- <el-tooltip :content="tips" placement="top"> -->
                <div class="tips"></div>

            <!-- </el-tooltip> -->

        </template>
    </div>    </div>

</template>

<script setup>

const props = defineProps({
    text: {
        type: String,
        required: true,
    },
    tips: String,
});
const emit = defineEmits(['clickHandler'])
const click=()=>{
  if(!props.tips)return;
  emit('clickHandler')
}
</script>

<style lang='less' scoped>
.titlebody {
    width: 100%;
    display: flex;
    justify-content: center;

    
}
.title {
    width: 88.3rem;
    height: 4.8rem;
    background: url('../../assets/ttyjkb/title2.png') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    display: flex;
    justify-content: center;
    align-items: center;
    color:#63D6FF;
    font-size: 2.6rem;
    font-family: YouSheBiaoTiHei;
    margin-top:2rem;
    .text{
        margin-top:-2rem
    }
    .tips{
        width: 1.4rem;
    height: 1.4rem;
    background: url('../../assets/ttyjkb/desc.svg') no-repeat;
    background-size: 100% 100%;
    cursor: pointer;
    margin-top:-2rem;
    margin-left:.5rem;

    }
  
}
.isPointer{
        cursor: pointer;
    }
</style>