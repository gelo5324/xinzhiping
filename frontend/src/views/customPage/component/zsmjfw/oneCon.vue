<template>
  <div class="oneCon">
    <div class="card-grid">
      <template v-for="(item, index) in props.data" :key="index">
        <CardItemChart 
          v-if="item.isChart"
          :title="item.title" 
          :value="item.value" 
          :unit="item.unit" 
        />
        <CardItem 
          v-else
          :title="item.title" 
          :value="item.value" 
          :unit="item.unit" 
        />
      </template>
    </div>
  </div>
</template>

<script setup>
import CardItem from './cardItem.vue'
import CardItemChart from './cardItemChart.vue'

const props = defineProps({
  data: {
    type: Array,
    default: () => []
  }
})
</script>

<style lang="less" scoped>
.oneCon {
  width: 100%;
  padding: 0rem 2rem;
}

.card-grid {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 1rem;
  width: 100%;
}
</style>