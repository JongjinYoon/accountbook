
export default {
    install(app: any) {
        app.config.globalProperties.test = (): any => {
          return "test!!!"
        }
    }
}