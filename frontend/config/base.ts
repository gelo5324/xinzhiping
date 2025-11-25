import pkg from '../package.json'
import viteCompression from 'vite-plugin-compression'

export default {
  // plugins: [
  //   viteCompression({
  //     // gzip静态资源压缩配置
  //     verbose: true, // 是否在控制台输出压缩结果
  //     disable: false, // 是否禁用压缩
  //     threshold: 10240, // 启用压缩的文件大小限制
  //     algorithm: 'gzip', // 采用的压缩算法
  //     ext: '.gz' // 生成的压缩包后缀
  //   })
  // ],
  build: {
    // rollupOptions: {
    //   external: [], // 确保没有项目外的路径
    //   output: {
    //     // 用于命名代码拆分时创建的共享块的输出命名
    //     chunkFileNames: `assets/chunk/[name]-${pkg.version}-${pkg.name}.js`,
    //     assetFileNames: `assets/[ext]/[name]-${pkg.version}-${pkg.name}.[ext]`,
    //     entryFileNames: `js/[name]-${pkg.version}-${pkg.name}.js`,
    //     manualChunks(id: string) {
    //       console.log("id", id)
          
    //       // 最简单的分包策略 - 只对最大的完全独立模块分包
    //       if (id.includes('node_modules')) {
    //         const moduleName = id.toString().split('node_modules/')[1].split('/')[0].toString()
            
    //         // 只对最大的图表库进行分包 - 这些库完全独立且体积大
    //         if (['echarts', 'echarts-gl', 'echarts-liquidfill'].includes(moduleName)) {
    //           return 'echarts'
    //         }
    //         if (['@antv/g2plot', '@antv/l7', '@antv/l7plot', '@antv/s2'].includes(moduleName)) {
    //           return 'antv'
    //         }
            
    //         // 其他所有第三方库使用Vite默认策略
    //         return undefined
    //       }
          
    //       // 应用代码分包 - 只对最大的功能模块分包
    //       if (id.includes('/src/views/')) {
    //         const pathParts = id.toString().split('/src/views/')
    //         if (pathParts.length > 1) {
    //           const modulePath = pathParts[1]
              
    //           // 只对最大的customPage模块分包
    //           if (modulePath.startsWith('customPage/')) {
    //             if (modulePath.includes('/rs/')) {
    //               return 'custom-rs'
    //             }
    //             if (modulePath.includes('/400/')) {
    //               return 'custom-400'
    //             }
    //             if (modulePath.includes('/cwyb/')) {
    //               return 'custom-cwyb'
    //             }
    //             // 其他customPage组件
    //             return 'custom-other'
    //           }
              
    //           // 主要功能模块
    //           if (modulePath.startsWith('data-visualization/')) {
    //             return 'data-visualization'
    //           }
    //           if (modulePath.startsWith('dashboard/')) {
    //             return 'dashboard'
    //           }
              
    //           // 其他模块使用Vite默认策略
    //           return undefined
    //         }
    //       }
          
    //       // 其他代码使用Vite默认策略
    //       return undefined
    //     }
    //   }
    // },
    sourcemap: false,
    // // 优化分包大小
    // chunkSizeWarningLimit: 1000,
    // // 启用CSS代码分割
    // cssCodeSplit: true
  }
}


