<template>
    <div class="lineCon">
         <div class="line">
              <div class="line-left line-item" :style="{width: (obj.value2/(obj.value2+obj.value3))*100+'%'}"></div>
              <div class="line-right line-item" :style="{width: (obj.value3/(obj.value2+obj.value3))*100+'%'}"></div>
         </div>
         <div class="text">
            <div class="text-left">{{obj.name}}<span>{{obj.value2}}{{obj.desc}}</span></div>
            <div class="text-right">{{obj.name}}<span>{{obj.value3}}{{obj.desc}}</span></div>
         </div>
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
.lineCon {
 
    display: flex;
    flex-direction: column;
    width: 100%;    
    .line{
        display: flex;
        justify-content: space-between; 
        width: 100%; 
        gap:.5rem;   
        margin-top: 2rem;

    }
    .line-left{
        background: linear-gradient(117.03deg, rgb(0, 224, 219) 2.965%,rgb(79, 239, 177) 98.635%);

    }
    .line-right{

        background: linear-gradient(45deg, rgb(241, 204, 92) 1.9%,rgb(233, 88, 106) 97.032%);  
  }
    .line-item{
        border-radius: 1rem;
        height: 1rem;
     
    }
    .text{
        display: flex;
        justify-content: space-between;
        font-size: 1.2rem;
        margin-top: .5rem;   
    }
}
</style>