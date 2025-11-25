<template>
    <div class="date">
        <div class="time">{{ time }}</div>
        <div class="date-body">{{ date }}</div>
      </div>
</template>

<script setup>
import {ref} from 'vue'

const time = ref("00:00:00");
const date = ref("12/00/00 周日");
const formatTime = (date) => {
  // 获取小时、分钟和秒数
  const hours = date.getHours().toString().padStart(2, "0");
  const minutes = date.getMinutes().toString().padStart(2, "0");
  const seconds = date.getSeconds().toString().padStart(2, "0");

  // 组合成格式化的时间字符串
  const formattedTime = `${hours}:${minutes}:${seconds}`;

  return formattedTime;
};

const formatDate = (date) => {
  // 获取日期、月份、年份和星期
  const day = date.getDate().toString().padStart(2, "0");
  const month = (date.getMonth() + 1).toString().padStart(2, "0");
  const year = date.getFullYear();
  const dayOfWeek = ["周日", "周一", "周二", "周三", "周四", "周五", "周六"][
    date.getDay()
  ];

  // 组合成格式化的日期字符串
  const formattedDate = `${year}年${month}月${day}日    ${dayOfWeek}`;

  return formattedDate;
};

const timeHandler = () => {
  const _date = new Date();
  time.value = formatTime(_date);
  date.value = formatDate(_date);
  setTimeout(timeHandler, 1000);
};

timeHandler();
</script>

<style lang="less" scoped>
.date{
    position: absolute;
    left: 10rem;
    top: 6rem;
    font-family: PangMenZhengDao;
font-size: 1.8rem;
font-weight: 400;
text-align: right;
color: white;
display: flex;

.time{
    margin-right:1.4rem ;
    font-size: 2.8rem;
    
}
.date-body{
  color: #9FD5FD;
  font-size: 1.6rem;
  margin-top:1.2rem;

  
}
}


</style>