const { defineConfig } = require('@vue/cli-service')
const webpack = require('webpack');

module.exports = defineConfig({
  transpileDependencies: true,
  outputDir: process.env.VUE_APP_OUTPUT_DIR,

  devServer: {
    proxy: {
      '/': {
        target: 'http://localhost:8080',
        changeOrigin: 'true',
        pathRewrite: {
          '^/': ''
        }
      }
    }    
  },
  //webpack 설정
  configureWebpack: {
    plugins: [
      new webpack.DefinePlugin({
        '__VUE_OPTIONS_API__': JSON.stringify(true),
        '__VUE_PROD_DEVTOOLS__': JSON.stringify(false),
        '__VUE_PROD_HYDRATION_MISMATCH_DETAILS__': JSON.stringify(false), // 플래그 설정
      }),
    ],
  }
})