<template>
    <div class="date">
      <!-- <div class="icon"></div> -->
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
  const dayOfWeek = ["星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"][
    date.getDay()
  ];

  // 组合成格式化的日期字符串
  const formattedDate = `${year}年${month}月${day}日 ${dayOfWeek}`;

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
.icon{
  width: 2.4rem;
  height: 2.4rem;
  background: url('../../assets/xzt/date.svg')no-repeat;
  background-size: 100% 100%;
  margin-top: 0rem;
  margin-right: .5rem;
}
.date{
    position: absolute;
    right: 3.8rem;
    top: 4.3rem;
    font-family: PangMenZhengDao;
font-size: 1.6rem;
font-weight: 400;
text-align: right;
color: rgba(159, 213, 253, 1);
display: flex;
// align-items: center;
.time{
  font-size: 2.8rem;
  color: white;
   margin-top: -1.1rem;
    margin-right:1.6rem ;
}
}


</style>