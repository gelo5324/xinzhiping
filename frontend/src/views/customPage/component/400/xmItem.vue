<template>
  <div class="selectcon" @click.stop>
    <div class="name">项目</div>
    <el-cascader
      v-model="xiangmu"
      :options="optionsXm"
      :props="props2"
      :max-collapse-tags="2"
      collapse-tags
      placeholder="选择项目"
      clearable
      filterable
      class="cascader"
      style="width: 300px"
      @change="change"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import cookie from 'js-cookie'

// Props
const props = defineProps({
  getKey: {
    type: String,
    default: ''
  },
  all: {
    type: Boolean,
    default: false
  },
  initDisable: {
    type: Boolean,
    default: false
  }
})

// Emits
const emit = defineEmits(['change'])

// Refs
const xiangmu = ref([])
const optionsXm = ref([])
const props2 = { multiple: true }

// Data
let all = []
let allObj = []
let AllTree = []

// Methods
const change = () => {
  console.log(xiangmu.value)
  emit('change', xiangmu.value)
}

const reset = () => {
  xiangmu.value = []
}

const getAll = () => {
  return all
}

const getAllObj = () => {
  return allObj
}

// Expose
defineExpose({
  reset,
  getAll,
  getAllObj
})

// Lifecycle
onMounted(() => {
  const token = cookie.get('token')
  const roles = cookie.get('roles')
  const xzp_userName = decodeURIComponent(cookie.get('xzp_userName'))
  const xzp_userId = cookie.get('xzp_userId')

  const myHeaders = new Headers()
  myHeaders.append('Authorization', 'Bearer ' + token)
  myHeaders.append('Content-Type', 'application/json')

  const requestOptions = {
    method: 'POST',
    headers: myHeaders,
    redirect: 'follow',
    body: JSON.stringify({})
  }

  fetch('xzp/api/bi/userProjectPermission/getUserProjectPermissionTree', requestOptions)
    .then(res => {
      res.json().then(e => {
        console.log(e)
        const dataObj = e.data

        // 构建树形结构
        dataObj.forEach(e => {
          e.label = e.regionalCompany
          e.value = e.label
          e.children.forEach(f => {
            f.label = f.cityCompany
            f.value = f.label
            f.children.forEach(g => {
              g.label = g.projectRegion
              g.value = g.label
              g.children.forEach(h => {
                h.label = h.projectName
                if (props.getKey) {
                  h.value = h[props.getKey]
                } else {
                  h.value = h.label
                }
                all.push(h.projectName)
                allObj.push(h)
                AllTree.push(['全部', e.value, f.value, g.value, h.value])
              })
            })
          })
        })

        optionsXm.value = [{ label: '全部', value: '全部', children: dataObj }]

        // 初始化选中值
        if (dataObj.length) {
          if (!props.initDisable) {
            if (props.all) {
              xiangmu.value = AllTree
            } else {
              xiangmu.value = [[
                optionsXm.value[0].value,
                optionsXm.value[0].children[0].value,
                optionsXm.value[0].children[0].children[0].value,
                optionsXm.value[0].children[0].children[0].children[0].value,
                optionsXm.value[0].children[0].children[0].children[0].children[0].value
              ]]
            }
          }
          change()
        }
      })
    })
})
</script>

<style lang="less" scoped>
</style>
