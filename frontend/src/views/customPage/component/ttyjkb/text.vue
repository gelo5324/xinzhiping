<template>
    <div class="textCon">
          <div class="name">{{obj.name}}<span v-if="obj.tuijin">（周推进:<span>{{obj.tuijin}}</span>）</span></div>
          <div class="value">{{obj.value1}}</div>
    </div>
</template>

<script setup>

const props = defineProps({
   obj: {
       type: Object,
       required: true,
   },
});
</script>

<style lang='less' scoped>
.textCon {
    width: 18.1rem;
    height: 4.4rem;
    display: flex;
    justify-content: space-between;
    align-items: center;
    color:white;
    background: url('../../assets/ttyjkb/textBg.svg') no-repeat;
    background-size: 100% 100%; /* Added to ensure the background image covers the container */
    font-size: 1.2rem;
    padding:0 1rem;
    .value{
      font-size: 2.4rem;
      color: #63D6FF;
    } 
    .name{
        span{
            font-size: 1rem; /* Added font size for span */
            span{
                color: #63D6FF; 
            }
        }
    }
}
</style>