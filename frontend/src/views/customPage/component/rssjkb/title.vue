<template>
    <div class="title" :class={isPointer:tips}>
        <!-- <div class="icon"></div> -->
        <div class="text">{{text}}</div>
        <template v-if="tips">
    <el-tooltip :content="tips" placement="top">
                <div class="tips"></div>

            </el-tooltip>        </template>
          <template v-if="xiangqing">
                <div class="xiangqing"  @click="click"></div>
        </template>
    </div>
</template>
<script setup>
const props = defineProps({
    text:String,
    tips:String,
    xiangqing:String

})
const emit = defineEmits(['clickHandler'])
const click=()=>{
  if(!props.tips&&!props.xiangqing)return;
  emit('clickHandler')
}
</script>
<style lang="less" scoped>
.title{
    width: 100%;
    height: 4.9rem;
    display: flex;
    align-items: center;
    position: relative;
    padding-left:2rem ;

    font-family: YouSheBiaoTiHei;
    font-size: 2.2rem;
    font-weight: 400;
    color: #fff;
           background: url('../../assets/rssjkb/titleBg.svg') no-repeat;
        background-size:100% 100%;
    .icon{
        width: 2.1rem;
        height: 1.7rem;
        background: url('../../assets/rssjkb/titleIcon.svg') no-repeat;
        background-size:100% 100%;
        margin-right: 1rem;
    }
    .tips{
        width: 1.4rem;
        height: 1.4rem;
        background: url('../../assets/rssjkb/tips.svg') no-repeat;
        background-size:100% 100%;
        margin-left: 1rem;
        cursor: pointer;
    }
    .xiangqing{

        width: 4.1rem;
        height: 2rem;
        background: url('../../assets/wyfsjkb/xiangqing.svg') no-repeat;
        background-size:100% 100%;
        margin-left: auto;
        cursor: pointer;
        margin-right: 1rem;
    }

}

</style>