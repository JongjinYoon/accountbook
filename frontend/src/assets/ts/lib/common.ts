import _ from "lodash"

interface item {
  [key: string]: number | string
}

interface Header {
  key: string,
  value: string
}

export default {
    install(app: any) {
    },
    

    setTable(header: Array<Header>, list: Array<item>): any {
      const items: Array<item> = []
      const keys: string[] = []

      keys.splice(0)
      items.splice(0)
      for(let i = 0; i < header.length; i++) {
        keys[i] = header[i].key 
      }
    
      for(let j = 0; j < list.length; j++) {
        items.push(_.pick(list[j], keys)) 
      }

      return items
    },

    reset(param: Object) {

      const obj: any = {}

      Object.keys(param).forEach((key) => {
        if(typeof(key) == 'string') obj[key] = ""
        else if(typeof(key) == 'number') obj[key] = 0
        else if(typeof(key) == 'boolean') obj[key] = false
      })
      
      return obj;
    }

    
}