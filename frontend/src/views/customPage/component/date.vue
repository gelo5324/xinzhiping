<template>
    <div class="date">
        <div class="date-body">{{ date }}</div>
        <div class="time">{{ time }}</div>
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
  const formattedDate = `${year}.${month}.${day}`;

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
    right: 8.4rem;
    top: 4.7rem;
    font-family: PangMenZhengDao;
font-size: 1.8rem;
font-weight: 400;
text-align: right;
color: white;
display: flex;
.time{
    margin-left:1.6rem ;
}
}


</style>