<template>
  <div class="body">
    <div class="content">
      <div class="left">
        <el-tabs v-model="activeName" class="demo-tabs">
          <el-tab-pane label="客户" name="first">
            <div class="desc">
              <el-descriptions :column="3">
                <el-descriptions-item label="来电轨迹｜">热线：0213334324</el-descriptions-item>
                <el-descriptions-item label="来源:">-</el-descriptions-item>
                <el-descriptions-item label="轨迹:">选择按键【1】</el-descriptions-item>
              </el-descriptions>
            </div>
            <el-descriptions :column="4">
              <el-descriptions-item label="">
                <el-avatar class=""> user </el-avatar>
              </el-descriptions-item>
              <el-descriptions-item label="无"></el-descriptions-item>
              <el-descriptions-item label="电话:">18100000000</el-descriptions-item>
              <el-descriptions-item>
                <el-tag type="primary">标签</el-tag>
              </el-descriptions-item>
            </el-descriptions>

            <el-divider />

            <el-descriptions :column="2">
              <el-descriptions-item label="客户名称:">小鑫</el-descriptions-item>
              <el-descriptions-item label="电话:">18100000000</el-descriptions-item>
              <el-descriptions-item label="性别:">-</el-descriptions-item>
              <el-descriptions-item label="邮箱:">-</el-descriptions-item>
              <el-descriptions-item label="创建时间:">2025-03-11 8:10:00</el-descriptions-item>
              <el-descriptions-item label="修改时间:">2025-03-11 8:10:00</el-descriptions-item>
              <el-descriptions-item label="最后一次联系时间:"
                >2025-03-11 8:10:00</el-descriptions-item
              >
              <el-descriptions-item label="分配时间:">2025-03-11 8:10:00</el-descriptions-item>
            </el-descriptions>
            <el-tabs v-model="activeName2" class="demo-tabs">
              <el-tab-pane label="业务记录" name="first"></el-tab-pane>
              <el-tab-pane label="联络动态" name="two"></el-tab-pane>
            </el-tabs>
          </el-tab-pane>
          <el-tab-pane label="工单" name="1">
            <div class="desc" v-if="isEnd">
              <el-descriptions :column="4">
                <el-descriptions-item label="接单人员">
                  <el-tag type="primary">其它</el-tag>
                </el-descriptions-item>
                <el-descriptions-item label="联系电话：">{{ mes.mobile }}</el-descriptions-item>
                <el-descriptions-item label="工单类别:">{{ mes.category }}</el-descriptions-item>
                <el-descriptions-item label="工单状态:">待评价</el-descriptions-item>
                <el-descriptions-item label="来源:">400</el-descriptions-item>
                <el-descriptions-item label="返工工单:"
                  ><span color="red">否</span></el-descriptions-item
                >
                <el-descriptions-item label="创建人员:">小鑫</el-descriptions-item>
                <el-descriptions-item label="创建时间:">2025-03-11 18:00:00</el-descriptions-item>
                <el-descriptions-item label="所属项目:">郑州安泰嘉园</el-descriptions-item>
                <el-descriptions-item label="是否有偿:">否</el-descriptions-item>
                <el-descriptions-item label="所属业户:">暂无</el-descriptions-item>
                <el-descriptions-item label="预約时间:">暂无</el-descriptions-item>
                <el-descriptions-item label="是否紧急:">否</el-descriptions-item>
              </el-descriptions>
              <el-descriptions :column="1" title="详细信息">
                <el-descriptions-item label="内容:">{{ mes.fault }}</el-descriptions-item>
                <el-descriptions-item label="地址房屋:">{{ mes.address }}</el-descriptions-item>
                <el-descriptions-item label="位置街述:">暂无</el-descriptions-item>
              </el-descriptions>
            </div>
          </el-tab-pane>
          <el-tab-pane label="固电计划" name="2"></el-tab-pane>
          <el-tab-pane label="外呼任务" name="3"></el-tab-pane>
          <el-tab-pane label="通话详情" name="4"></el-tab-pane>
          <el-tab-pane label="对接页面" name="5"></el-tab-pane>
        </el-tabs>
      </div>
      <div class="right">
        <div class="title">
          <div>客服智能体</div>

          <el-upload class="upload-demo" :on-change="upload">
            <el-button type="primary">上传文件</el-button>
          </el-upload>
        </div>

        <el-collapse v-model="activeNames">
          <el-collapse-item title="实时转写" name="1">
            <el-scrollbar class="scrollbar" ref="scrollbar1">
              <div class="scrollbar-con">
                <div
                  class="con"
                  v-for="(item, index) in message"
                  :key="index"
                  :class="{ r: item.r }"
                >
                  <div class="d">{{ item.title }}</div>
                  <span class="n">{{ item.content }}</span>
                </div>
              </div>
            </el-scrollbar>
          </el-collapse-item>
          <el-collapse-item title="智能填单" name="2">
            <el-scrollbar class="scrollbar tiandan" ref="scrollbar2">
              <el-descriptions :column="2" v-if="isEnd">
                <el-descriptions-item label="名字:">{{ mes.name }}</el-descriptions-item>
                <el-descriptions-item label="电话:">{{ mes.mobile }}</el-descriptions-item>
                <el-descriptions-item label="地址:">{{ mes.address }}</el-descriptions-item>
                <el-descriptions-item label="时间:">{{ mes.time }}</el-descriptions-item>
                <el-descriptions-item label="类型:">{{ mes.category }}</el-descriptions-item>
                <el-descriptions-item label="内容:">{{ mes.fault }}</el-descriptions-item>
              </el-descriptions>
            </el-scrollbar>
          </el-collapse-item>
          <el-collapse-item title="知识推荐" name="3">
            <el-scrollbar class="scrollbar" ref="scrollbar3">
              <div class="scrollbar-con">
                <div class="con" v-for="(item, index) in messag3" :key="index">
                  <div class="d">{{ item.title }}</div>
                  <span class="n">{{ item.content }}</span>
                </div>
              </div>
            </el-scrollbar>
          </el-collapse-item>
        </el-collapse>
      </div>
    </div>
  </div>
</template>
  
  <script setup>
import { ref, onMounted, reactive } from 'vue'
const activeName = ref('first')
const activeName2 = ref('first')
const activeNames = ref(['1', '3'])

const m = [
  { title: '座席', content: '你好，请问有什么需要帮助？', r: true, speed: 1000 },
  { title: '业主', content: '七栋二单元这里漏水呀', speed: 5000 },
  { title: '座席', content: '七栋二长沙县民家7栋二单507的业主吗', r: true, speed: 2000 },
  { title: '业主', content: '对啊', r: false, speed: 1000 },
  { title: '座席', content: '嗯您说的是具体哪个位置呢？', r: true, speed: 5000 },
  {
    title: '业主',
    content: '就是那个一楼那个空调那里这个全都是水，这里我们都过不去了',
    r: false,
    speed: 5000
  },
  { title: '座席', content: '一层空调的位置吗？还是哪里呢？', r: true, speed: 3000 },
  {
    title: '业主',
    content: '不是那个交叫什么的，你们这里不是一个摄像头吗？这边。',
    r: false,
    speed: 3000
  },
  { title: '座席', content: '嗯就在7号楼2单元一层是吗？', r: true, speed: 3000 },
  { title: '业主', content: '这一楼这里漏水，到处都是水。', r: false, speed: 3000 },
  {
    title: '座席',
    content: '嗯，你是在您进单元大厅的位置，还是说具体哪里呢？',
    r: true,
    speed: 3000
  },
  { title: '业主', content: '等电梯旁边', r: false, speed: 3000 },
  { title: '座席', content: '等电梯的旁边，就电梯厅的位置是吗？', r: true, speed: 3000 },
  { title: '业主', content: '电梯旁边', r: false, speed: 3000 },
  {
    title: '座席',
    content: '嗯好的，我让物业工才去现场查看一下，让他们尽快处理。',
    r: true,
    speed: 3000
  },
  { title: '业主', content: '一楼啊一楼', r: false, speed: 3000 },
  { title: '座席', content: '嗯，好的，我们现在通知。', r: true, speed: 3000 },
  { title: '座席', content: '嗯，那感谢来电再见。', r: true, speed: 3000 }
]
let index = 0,
  index2 = 1
const message = ref([])
const messag3 = ref([])

const m3 = [
  { title: '七栋二单元这里漏水', content: '长沙县民家7栋二单507的业主吗' },
  { title: '电梯旁边', content: '电梯的旁边，就电梯厅的位置是吗' }
]
const upload = files => {
  const file = files.raw

  if (file) {
    // 检查文件类型是否为 MP3
    if (file.type === 'audio/mpeg') {
      // 创建一个 FileReader 对象
      const reader = new FileReader()

      // 为 FileReader 的 load 事件添加监听器
      reader.addEventListener('load', function () {
        // 将读取到的文件内容赋值给音频播放器的 src 属性
        audioPlayer.src = this.result
        // 播放音频
        audioPlayer.play()
        setTimeout(() => {
          start()
        }, 2000)
      })

      // 读取文件内容为 Data URL
      reader.readAsDataURL(file)
    } else {
      alert('请选择 MP3 格式的文件！')
    }
  }
}
function playMusic() {
  const audio = new Audio('assets/audio.mp3')
  audio.play()

  // 监听播放结束事件
  audio.addEventListener('ended', function () {
    console.log('音乐播放结束')
  })

  // 监听暂停事件
  audio.addEventListener('pause', function () {
    console.log('音乐已暂停')
  })
}

const scrollbar1 = ref(null)
const isEnd = ref(false)
const start = () => {
  // playMusic()
  index = 0
  index2 = 0
  message.value = []
  isEnd.value = false
  setTimeout(() => {
    messag3.value = [
      { title: '七栋二单元这里漏水', content: '长沙县民家7栋二单507的业主吗' }
      // {title:"电梯旁边",content:"电梯的旁边，就电梯厅的位置是吗"},
    ]
    setTimeout(() => {
      messag3.value = [
        { title: '电梯旁边', content: '电梯的旁边，就电梯厅的位置是吗' },

        { title: '七栋二单元这里漏水', content: '长沙县民家7栋二单507的业主吗' }
      ]
    }, 1000 * 32)
  }, 3000)
  const loop = () => {
    // console.log(index2,index)
    //    console.log(index2==0?m[index].speed:300)
    let s = setTimeout(
      () => {
        // console.log(index)
        if (!m[index]) {
          clearTimeout(s)
          activeNames.value.push('2')
          isEnd.value = true

          return
        }
        if (!message.value[index]) message.value[index] = {}
        index2++

        message.value[index].title = m[index].title
        // console.log(index,m[index])
        message.value[index].content = m[index].content.substr(0, index2)
        message.value[index].r = m[index].r

        if (index2 > m[index].content.length - 1) {
          index++
          index2 = 0
        }

        let content = document.querySelector('.scrollbar')
        let scrollbarCon = content.querySelector('.ed-scrollbar__view')
        if (content && scrollbarCon) {
          const rect = content.getBoundingClientRect()
          const rect1 = scrollbarCon.getBoundingClientRect()
          if (rect1.height > rect.height) {
            if (scrollbar1 && scrollbar1.value)
              scrollbar1.value.setScrollTop(rect1.height - rect.height + 50)
          }
        }
        loop()
      },
      index2 == 0 ? m[index].speed : 200
    )
  }
  loop()
}
const mes = ref({
  name: '小鑫',
  mobile: '18710002488',
  address: '长沙县民家7栋二单元507',
  time: '立即上门',
  fault: '一楼电梯厅旁空调/摄像头位置漏水导致地面严重积水，影响通行',
  category: '公共区域漏水维修',
  is_urgent: true
})
onMounted(() => {
  // start()
  const myHeaders = new Headers()
  myHeaders.append('Authorization', 'Bearer app-7Ah2r65Y8qmLdxMvQUxHSNZR')

  // myHeaders.append("Authorization", "Bearer app-FmXSAjKqpCWqqzWTvF2rh41a");
  myHeaders.append('Content-Type', 'application/json')

  let query = ''
  m.forEach(e => {
    query += `${e.title}:${e.content}。`
  })
  const raw = JSON.stringify({
    inputs: {
      name: '小鑫',
      mobile: '18710002488',
      query: query
    },
    response_mode: 'blocking',
    user: 'abc-123'
  })

  const requestOptions = {
    method: 'POST',
    headers: myHeaders,
    body: raw,
    redirect: 'follow'
  }

  fetch('v1/workflows/run', requestOptions)
    .then(response => response.json())
    .then(result => {
      console.log(result)
      // let answer=result.answer
      let answer = result.data.outputs.order
      if (answer.indexOf('json') != -1) {
        answer = answer.substr(7)
        answer = answer.substr(0, answer.length - 3)
        console.log(answer)
      }
      let json = JSON.parse(answer)
      mes.value = json
    })
    .catch(error => console.error(error))
})
</script>
  
  <style lang="less" scoped>
html,
body,
.body {
  background-color: rgba(236, 238, 248, 1);
}

.body {
  position: relative;
  // background: url('./assets/xsj/bg.svg') no-repeat;
  background-size: 100% 100%;
  width: 100vw;
  height: 100vh;
}

.content {
  display: flex;
  padding: 20px;
  // gap: 2rem;
  // margin-top: 2rem;
  justify-content: space-between;
  .left {
    width: 900px;
    background: white;
    border-radius: 8px;
    padding: 5px 20px;
    .desc {
      margin-top: 20px;
    }
  }
  .right {
    width: 500px;
    height: 800px;
    background: white;
    border-radius: 8px;
    padding: 20px;
    .title {
      display: flex;
      justify-content: space-between;
    }
    .scrollbar {
      background-color: rgba(236, 238, 248, 1);
      height: 230px;
    }
    .con {
      // display: flex;
      // flex-direction: column;
      padding: 5px 10px;
      font-size: 12px;
      .n {
        background: white;
        // max-width: 200px;
        // display: flex;
        word-wrap: break-word;
        width: auto;
        border-radius: 4px;
        padding: 5px;
      }
    }
    .r {
      text-align: right;
    }
    .tiandan {
      :deep(.ed-descriptions__body) {
        background-color: rgba(236, 238, 248, 1);
        padding: 10px;
      }
    }
  }
}
</style>