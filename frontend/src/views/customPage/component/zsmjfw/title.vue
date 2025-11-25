<template>
    <div class="title">
        {{text}}
    </div>
</template>

<script setup>

const props = defineProps({
    text: {
        type: String,
        required: true,
    },
});
</script>

<style lang='less' scoped>
.title {
    width: 100%;
    height: 4rem;
    background: url('../../assets/ttyjkb/title.svg') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    display: flex;
    justify-content: center;
    align-items: center;
    color:white;
    font-size: 2.6rem;
    font-family: YouSheBiaoTiHei;
    margin-top:-2rem
}
</style>