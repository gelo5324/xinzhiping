<template>
  <div class="card-item">
    <div class="card-title">{{ title }}</div>
    <div class="card-value">{{ value }}    <span class="card-unit">{{ unit }}</span>
</div>
  </div>
</template>

<script setup>
const props = defineProps({
  title: {
    type: String,
    required: true
  },
  value: {
    type: [Number, String],
    default: 0
  },
  unit: {
    type: String,
    default: '套'
  }
})
</script>

<style lang="less" scoped>
.card-item {
  background: rgba(10, 59, 145, 0.15);
  border: 1px solid rgba(78, 158, 255, 0.4);
  border-radius: 1rem;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 10rem;
}

.card-title {
  font-size: 1.6rem;
  font-weight: bold;
  color: rgba(255, 156, 77, 1);
}

.card-value {
  font-size: 4rem;
  font-weight: 700;
  font-family: DIN Alternate, Arial, sans-serif;
//   background: linear-gradient(180deg, #FFFFFF 0%, #5DADE2 100%);
//   -webkit-background-clip: text;
//   background-clip: text;
//   -webkit-text-fill-color: transparent;
//   line-height: 1;
//   margin-bottom: 0.5rem;
color: #19FEFE;
}

.card-unit {
  font-size: 1.4rem;
  font-weight: 400;
  color: #19FEFE;
}
</style>

