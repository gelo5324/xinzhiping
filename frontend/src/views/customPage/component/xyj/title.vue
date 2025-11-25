<template>
    <div class="title">
        <div class="icon" :class="icon"></div>
        <div class="text">{{text}}</div>
        <el-radio-group v-model="date" @change="changeDate" class="radio radioTop" v-if="dateData">
                        <el-radio  label="日">日</el-radio>
                        <el-radio label="周">周</el-radio>
                        <el-radio  label="月">月</el-radio>
                    </el-radio-group>   
    </div>
</template>
<script setup>
import {ref,onMounted} from "vue"
const prop = defineProps({
    text:String,
    icon:String,
    dateData:Array

})
const emit =defineEmits(["changeDate"])
const date=ref("日")
const changeDate=(e)=>{
    emit("changeDate",e)
}
onMounted(()=>{
    emit("changeDate",date.value)
})
</script>
<style lang="less" scoped>
.title{
    width: 100%;
    height: 3.6rem;
    background: url("../../assets/xyj/title_bg.svg") no-repeat;
    background-size: 100% 100%;
    display: flex;
    align-items: center;
   position: relative;


.top{
    font-family: DIN Alternate;
font-size: 2.2rem;
font-weight: 700;
color: rgba(25, 254, 254, 1);
margin-left: 1rem;
}
    .icon{
     
        margin-left: 1.6rem;
        width: 2rem;
        height: 2rem;
        margin-right: 1.2rem;

    }
    .icon_rzltj{
    
        background: url('../../assets/xyj/icon_rzltj.svg')no-repeat;
        background-size: 100% 100%;
    }
    .icon_hydtj{
    
    background: url('../../assets/xyj/icon_hydtj.svg')no-repeat;
    background-size: 100% 100%;
}
.icon_fwzsfx{
    
    background: url('../../assets/xyj/icon_fwzsfx.svg')no-repeat;
    background-size: 100% 100%;
}
.icon_rzlpm{
    
    background: url('../../assets/xyj/icon_rzlpm.svg')no-repeat;
    background-size: 100% 100%;
}
.icon_yyrhfx{
    
    background: url('../../assets/xyj/icon_yyrhfx.svg')no-repeat;
    background-size: 100% 100%;
}
.icon_xzsfx{
    
    background: url('../../assets/xyj/icon_xzsfx.svg')no-repeat;
    background-size: 100% 100%;
}
    .text{
        font-family: YouSheBiaoTiHei;
        font-size: 2.4rem;
        font-weight: 400;
        text-underline-position: from-font;
        text-decoration-skip-ink: none;
        color:white;
        margin-left:.5rem;
        

    }
    .radio{
        flex-shrink: 0;
        margin-left: auto;
        margin-right: .5rem;
        border: 1px solid rgba(49, 151, 246, 1);
        :deep(.ed-radio__label){
            color: rgba(49, 151, 246, 1);
            padding: 0 .8rem;
            font-size: 1.4rem;
        }
        :deep(.ed-radio__input){
            display: none;
        }
        .ed-radio{
            margin-right: 0;
            border-left: 1px solid rgba(49, 151, 246, 1);
            height: 2.4rem;
 
            &:first-child{
                border-left: 0px solid rgba(49, 251, 251, 1);

            }
        }
        :deep(.is-checked){
            background: rgba(49, 151, 246, 0.2);
            .ed-radio__label{
                color: rgba(255, 255, 255, 1);

            }
        }
    }
}

</style>