export default {
  server: {
    proxy: {
      // '/api/bi': {
      //   target: 'http://192.168.100.30:8991',
      //   changeOrigin: true,
      //   rewrite: path => path.replace(/^\/api/, '')
      // },
      '/api/f': {
        target: 'https://metabi.dev.xinmeta.net',
        changeOrigin: true,
        rewrite: path => path.replace(/^\/api\/f/, '')
      },
      // 使用 proxy 实例
      '/api': {
        // target: 'http://192.168.100.30:8100',
        // target: 'https://metabi.dev.xinmeta.net',
        target: 'https://metabi.xinyuanfuwu.com',

        changeOrigin: true,
        rewrite: path => path.replace(/^\/api/, 'de2api')
      },
      '/ab-bpm': {
        // target: 'http://192.168.100.30:8100',
        target: 'https://dataview.xinyuanfuwu.com',
        // target: 'https://bpm510.dev.xinmeta.net',
        changeOrigin: true,
        rewrite: path => path.replace(/^\/ab-bpm/, 'api/ab-bpm')


      },
      '/xzp': {
        // target: 'http://192.168.100.30:8100',
        // target: 'https://dataview.xinyuanfuwu.com',
        target: 'https://bpm510.dev.xinmeta.net',
        changeOrigin: true,
        rewrite: path => path.replace(/^\/xzp/, '')


      },
      '/v1/': {
        target: 'https://ai.xinyuanfuwu.com',

        changeOrigin: true,
        
      },
      
    },
    port: 8080
  }
}
