  <template>
    <div v-if="loading" class="body" :class="{ isMobile: mobile }">
      <div v-if="!mobile" class="herder">
        <div class="text">{{ title }}</div>
      </div>

      <div class="datebody">
        <el-date-picker
          v-model="valuePicker"
          type="month"
          placeholder="请选择月份"
          class="picker"
          :clearable="false"
          size="small"
        />
      </div>

      <div class="content">
        <div class="bottomCon">
          <Left :date="valuePicker" />
          <Right :date="valuePicker" />
        </div>
      </div>
    </div>
  </template>

  <script lang="ts" setup>
  import { ref, onMounted, onBeforeUnmount } from 'vue'
  import router from '@/router'
  import { isMobile } from '@/utils/utils'
  import Left from './component/zsmjfw/left.vue'
  import Right from './component/zsmjfw/right.vue'
  import { shareProxy } from '../share/link/ShareProxy'

  const title = '租售美居房屋换手报装统计'
  const loading = ref(false)
  const mobile = ref(isMobile())
  const valuePicker = ref(new Date())

  const updateRootFontSize = () => {
    mobile.value = isMobile()

    if (!mobile.value) {
      const screenWidth = window.innerWidth
      const screenHeight = window.innerHeight
      const scale = Math.min(screenWidth / 1920, screenHeight / 1080)
      document.documentElement.style.fontSize = `${10 * scale}px`
    }
  }

  shareProxy.loadProxy(router.currentRoute.value.params.uuid).then(() => {
    loading.value = true
  })

  window.addEventListener('resize', updateRootFontSize)

  onMounted(() => {
    document.title = title

    if (mobile.value) {
      const screenWidth = window.innerWidth
      const scale = screenWidth / 640
      document.documentElement.style.fontSize = '14px'
      const view = document.getElementById('viewport') as HTMLMetaElement | null
      if (view) {
        view.content = `width=640, initial-scale=${scale}, maximum-scale=${scale}, minimum-scale=${scale},user-scalable=no`
      }
    } else {
      updateRootFontSize()
    }
  })

  onBeforeUnmount(() => {
    window.removeEventListener('resize', updateRootFontSize)
  })
  </script>

  <style lang="less">
  .ed-loading-mask {
    background: rgba(0, 0, 0, 0);
  }

  html,
  body,
  .body {
    background-color: #001325;
  }

  @font-face {
    font-family: YouSheBiaoTiHei;
    src: url('./assets/YouSheBiaoTiHei-2.ttf');
  }
  </style>

  <style lang="less" scoped>
  html,
  body,
  .body {
    background-color: #001325;
    height: 100%;
  }

  .herder {
    width: 100%;
    height: 13.3rem;
    background: url('./assets/ttyjkb/header.svg') no-repeat;
    background-size: 100% 100%;
    background-position: 0 -0.3rem;
    display: flex;
    justify-content: center;

    .text {
      width: 153.9rem;
      height: 7.3rem;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 5rem;
      font-family: YouSheBiaoTiHei;
      background: linear-gradient(180deg, #ffffff 53.27%, #82b6f2 62.15%, #59a5ed 70.83%);
      -webkit-background-clip: text;
      background-clip: text;
      color: transparent;
      letter-spacing: 0.2rem;
    }
  }

  .body {
    position: relative;
    background: rgb(0, 10, 59);
    background-size: 100% 100%;
    width: 100vw;
    height: 100vh;
  }

  .content {
    display: flex;
    padding: 0;
    flex-direction: column;

    .bottomCon {
      display: flex;
      padding: 0 1vw;
      gap: 1vw;
    }
  }

  .datebody {
    position: absolute;
    top: 2rem;
    left: 10px;
    display: flex;
    align-items: center;
  }

  :deep(.picker) {
    border: 1px solid rgba(78, 158, 255, 0.8);
    background: none;
    width: 100px;

    .ed-input__wrapper {
      background: none;
      border: none;
      box-shadow: none;

      .ed-input__inner {
        color: #fff;
        border: none;
        box-shadow: none;
      }

      .ed-input__suffix {
        color: rgba(78, 158, 255, 0.8);
      }
    }
  }

  .isMobile {
    background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);

    .datebody {
      top: -2rem;
    }

    .content {
      flex-direction: column;
      padding: 2rem 0;
      background: radial-gradient(52.41% 52.41% at 50% 50%, #122681 0%, #000623 100%);
      margin-top: 4rem;

      .bottomCon {
        flex-direction: column;
        gap: 5rem;

        .left-container {
          height: auto;
          padding-bottom: 2rem;

          :deep(.oneCon) {
            padding: 0 0.5rem;
            gap: 1rem;
            .card-grid{
              display: flex;
              flex-wrap: wrap;
              .card-item{
                padding: 1rem 1.75rem;
              }
            }
          }
          :deep(.data-table){
            width: 100vw;
          }
        }

  
      }
    }
  }
  </style>