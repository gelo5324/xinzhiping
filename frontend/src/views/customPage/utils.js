export function formatNumber(num) {
  num = num || 0
  if (num < 1) return num
  return num.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
}
export function formatNumber2(num) {
  num = num || 0
  return parseFloat(num.toFixed(2))

}
export function filterData(key, res) {
  let array = []
  if(!res.xAxis&&!res.yAxis){
    return [{}]
  }
  let xAxis=res.xAxis.concat(res.yAxis)
  if(!key){
    key={}
    xAxis.forEach(e=>{
      key[e.chartShowName||e.name]=e.dataeaseName
    })
  }else{
    for (let i in key) {
      let val = key[i]
      let find = xAxis.find(e => e.name == val)
      if (find) {
        key[i] = find.dataeaseName
      }
    }
  }
  res.data.tableRow.forEach(e => {
    let obj = {}
    for (let s in key) {
      obj[s] = e[key[s]]
    }
    array.push(obj)
  })
  return array
}

export function getWeekCurrentSub() {
  // 获取当前日期
  const currentDate = new Date();

  // 获取当前日期是星期几（0表示星期日，1表示星期一，以此类推）
  const currentDayOfWeek = currentDate.getDay();


  // 计算上一周的开始日期（周一）
  const startOfLastWeek = new Date(currentDate.getTime() - ((currentDayOfWeek === 0 ? 6 : currentDayOfWeek - 1) + 7) * 24 * 60 * 60 * 1000);
  // 计算上一周的结束日期（周日）
  const endOfLastWeek = new Date(currentDate.getTime() - ((currentDayOfWeek === 0 ? 7 : currentDayOfWeek)) * 24 * 60 * 60 * 1000);

  // 计算上上周的开始日期（周一）
  const startOfTwoWeeksAgo = new Date(currentDate.getTime() - ((currentDayOfWeek === 0 ? 6 : currentDayOfWeek - 1) + 14) * 24 * 60 * 60 * 1000);
  // 计算上上周的结束日期（周日）
  const endOfTwoWeeksAgo = new Date(currentDate.getTime() - ((currentDayOfWeek === 0 ? 7 : currentDayOfWeek) + 7) * 24 * 60 * 60 * 1000);

  const startOfLastWeekFormatted = formatDate(startOfLastWeek);
  const endOfLastWeekFormatted = formatDate(endOfLastWeek);
  const startOfTwoWeeksAgoFormatted = formatDate(startOfTwoWeeksAgo);
  const endOfTwoWeeksAgoFormatted = formatDate(endOfTwoWeeksAgo);

  console.log("上一周的开始日期（周一）是：", startOfLastWeekFormatted);
  console.log("上一周的结束日期（周日）是：", endOfLastWeekFormatted);
  console.log("上上周的开始日期（周一）是：", startOfTwoWeeksAgoFormatted);
  console.log("上上周的结束日期（周日）是：", endOfTwoWeeksAgoFormatted);



  return [startOfLastWeekFormatted, endOfLastWeekFormatted, startOfTwoWeeksAgoFormatted, endOfTwoWeeksAgoFormatted]
}
export function getWeekCurrentSubCustom(date) {
  // 获取当前日期
  const currentDate = date||new Date();

  // 获取当前日期是星期几（0表示星期日，1表示星期一，以此类推）
  const currentDayOfWeek = currentDate.getDay();


  // 计算上一周的开始日期（周一）
  const startOfLastWeek = new Date(currentDate.getTime() - ((currentDayOfWeek === 0 ? 6 : currentDayOfWeek - 1) + 7) * 24 * 60 * 60 * 1000);
  // 计算上一周的结束日期（周日）
  const endOfLastWeek = new Date(currentDate.getTime() - ((currentDayOfWeek === 0 ? 7 : currentDayOfWeek)) * 24 * 60 * 60 * 1000);

  // 计算上上周的开始日期（周一）
  const startOfTwoWeeksAgo = new Date(currentDate.getTime() - ((currentDayOfWeek === 0 ? 6 : currentDayOfWeek - 1) + 14) * 24 * 60 * 60 * 1000);
  // 计算上上周的结束日期（周日）
  const endOfTwoWeeksAgo = new Date(currentDate.getTime() - ((currentDayOfWeek === 0 ? 7 : currentDayOfWeek) + 7) * 24 * 60 * 60 * 1000);

  const startOfLastWeekFormatted = formatDate(startOfLastWeek);
  const endOfLastWeekFormatted = formatDate(endOfLastWeek);
  const startOfTwoWeeksAgoFormatted = formatDate(startOfTwoWeeksAgo);
  const endOfTwoWeeksAgoFormatted = formatDate(endOfTwoWeeksAgo);

  console.log("上一周的开始日期（周一）是：", startOfLastWeekFormatted);
  console.log("上一周的结束日期（周日）是：", endOfLastWeekFormatted);
  console.log("上上周的开始日期（周一）是：", startOfTwoWeeksAgoFormatted);
  console.log("上上周的结束日期（周日）是：", endOfTwoWeeksAgoFormatted);



  return [startOfLastWeekFormatted, endOfLastWeekFormatted, startOfTwoWeeksAgoFormatted, endOfTwoWeeksAgoFormatted]
}
export function getMonthCurrentSub(date) {

// 获取当前日期
const currentDate =date||new Date();
const currentYear = currentDate.getFullYear();
const currentMonth = currentDate.getMonth();

// 计算上个月的年份和月份
let lastMonthYear = currentYear;
let lastMonth = currentMonth - 1;
if (lastMonth < 0) {
    lastMonth = 11;
    lastMonthYear--;
}

// 获取上个月的开始日期
const startOfLastMonth = new Date(lastMonthYear, lastMonth, 1);

const startOfLastMonthFormatted = formatDate(startOfLastMonth);

// 获取上个月的结束日期
const lastDayOfLastMonth = new Date(lastMonthYear, lastMonth + 1, 0).getDate();
const endOfLastMonth = new Date(lastMonthYear, lastMonth, lastDayOfLastMonth);
const endOfLastMonthFormatted = formatDate(endOfLastMonth);

console.log("上个月的开始日期是：", startOfLastMonthFormatted);
console.log("上个月的结束日期是：", endOfLastMonthFormatted);
return [startOfLastMonthFormatted,endOfLastMonthFormatted]
}
export function getMonthCurrent() {

// 获取当前日期
const currentDate = new Date();
// 格式化日期为年-月-日格式

// 获取当前月的开始日期
currentDate.setDate(1);
const startOfCurrentMonth = formatDate(currentDate);
// 获取当前月的结束日期
const currentYear = currentDate.getFullYear();
const currentMonth = currentDate.getMonth();
const nextMonth = new Date(currentYear, currentMonth + 1, 1);
const endOfCurrentMonth = new Date(nextMonth.getTime() - 24 * 60 * 60 * 1000);
const endOfCurrentMonthFormatted = formatDate(endOfCurrentMonth);
console.log("当前月的开始日期是：", startOfCurrentMonth);
console.log("当前月的结束日期是：", endOfCurrentMonthFormatted);
return [startOfCurrentMonth,endOfCurrentMonthFormatted]
}
export function getYearCurrent() {

// 获取当前日期
const currentDate = new Date();
const currentYear = currentDate.getFullYear();
// 创建表示今年开始日期的对象（1月1日）
const startOfYear = new Date(currentYear, 0, 1);
// 格式化日期为年-月-日格式

// 获取当前日期
// 创建表示今年结束日期的对象（12月31日）
const endOfYear = new Date(currentYear, 11, 31);
const endOfYearFormatted = formatDate(endOfYear);
console.log("今年的结束日期是：", endOfYearFormatted);

const startOfYearFormatted = formatDate(startOfYear);
console.log("今年的开始日期是：", startOfYearFormatted);
 return [startOfYearFormatted,endOfYearFormatted]
}
export function formatDate(date){
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
};
export function formatMonth(date){
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  return `${year}-${month}`;
};
  
export  function getDateCurrentSub(sq){
  const currentDate = new Date();

  const currentDay = currentDate.getDate();

  const previousDate = new Date(currentDate.getFullYear(), currentDate.getMonth(), currentDay - sq);

  const year = previousDate.getFullYear();
  const month = String(previousDate.getMonth() + 1).padStart(2, '0');
  const day = String(previousDate.getDate()).padStart(2, '0');

  const formattedPreviousDate = `${year}-${month}-${day}`;
   
  return formattedPreviousDate
}
export function getLastDayOfMonth(year, month) {
  // 月份是从 0 开始计数的，所以要加 1 得到实际的月份
  let date = new Date(year, month, 0);
  return date.getDate();
}
export function getLastMonth(year, month) {
  // 获取上个月的日期
  let date = new Date(year, month, 0);
  return date;
}
export function getCurrentMonthFirstAndLastDay(date) { //当前月的第一天和最后一天
  const now = date||new Date();
  const year = now.getFullYear();
  const month = now.getMonth();

  // 获取当前月的第一天
  const firstDay = new Date(year, month, 1);
  const formattedFirstDay = `${firstDay.getFullYear()}-${String(firstDay.getMonth() + 1).padStart(2, '0')}-${String(firstDay.getDate()).padStart(2, '0')}`;

  // 获取当前月的最后一天
  const lastDay = new Date(year, month + 1, 0);
  const formattedLastDay = `${lastDay.getFullYear()}-${String(lastDay.getMonth() + 1).padStart(2, '0')}-${String(lastDay.getDate()).padStart(2, '0')}`;

  return {
    start:firstDay,
    end:lastDay,
      firstDay: formattedFirstDay,
      lastDay: formattedLastDay
  };
}
export function getCurrentWeekMonthYearFirstAndLastDay(date) { //当前周、月、年的第一天和最后一天
  const now = date||new Date();
  const year = now.getFullYear();
  const month = now.getMonth();

  // 获取当前月的第一天
  const monthStart = new Date(year, month, 1);

  // 获取当前月的最后一天
  const monthEnd = new Date(year, month + 1, 0);

  const yearStart = new Date(year, 0, 1);
  const yearEnd = new Date(year, 11, 31);
  
  // 获取本周一和周日
  // getDay() 返回: 0(周日) 到 6(周六)
  // 需要转换为: 1(周一) 到 7(周日)
  const dayOfWeek = now.getDay() === 0 ? 7 : now.getDay(); // 将周日从0转换为7
  const weekStart = new Date(now.getFullYear(), now.getMonth(), now.getDate() - dayOfWeek + 1); // 周一
  const weekEnd = new Date(now.getFullYear(), now.getMonth(), now.getDate() - dayOfWeek + 7); // 周日
  return {
    monthStart:monthStart,
    monthEnd:monthEnd,
    weekStart:weekStart,
    weekEnd:weekEnd,
    yearStart:yearStart,
    yearEnd:yearEnd,

  };
}
