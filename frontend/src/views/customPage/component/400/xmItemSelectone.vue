<template>
                    <div class="selectcon" @click.stop>
                    <div class="name">{{name}}</div>
                    <el-select
                        v-model="value"
                        filterable
                        clearable
                        multiple
                        collapse-tags
                        :max-collapse-tags="2"
                        placeholder="请选择"
                        @change="change"
                      >
                        <el-option
                          v-for="item in optionsXm"
                          :key="item.value"
                          :label="item.label"
                          :value="item.value"
                        />
                      </el-select>
                    </div>
</template>
<script setup>
  import { ref, onMounted, reactive } from 'vue'
  import xiangmuJson  from "@/views/customPage/json/400/xiangmu.json";
  import { getDataFilter } from '@/api/chart'
  import {filterData,formatNumber,formatNumber2} from '@/views/customPage/utils'
  import cookie from 'js-cookie'

  const props=defineProps({
    name:{
        type:String,
        default:'项目'
    },
    itemKey:{
        type:String,
        default:''
    },
    isDefaultDisable:{
        type:Boolean,
        default:false
    }
  })
  const value=ref([]);
  const emit = defineEmits(['change']);
  const optionsXm=ref([
      // { value: '1',label: '项目1'},
      // { value: '2',label: '项目2'},
      // { value: '3',label: '项目3'},
  ])
  const change=()=>{
    console.log(value.value)
    emit('change',value.value)
  }
  const reset=()=>{
    value.value=[]
  }
  defineExpose({
    reset
  })
  onMounted(()=>{
    const token=  cookie.get('token')
       const  roles=   cookie.get('roles')
       const  xzp_userName=  decodeURIComponent(cookie.get('xzp_userName'))
       const  xzp_userId=   cookie.get('xzp_userId')

    fetch("/ab-bpm/biz/bizCustGrid/view/list_xin_screen_user_project_permission_table", {
          "headers": {
            "accept": "application/json, text/plain, */*",
            "accept-language": "zh",
            "authorization": "Bearer "+token,
            "content-type": "application/json;charset=UTF-8",
            "sec-ch-ua": "\"Google Chrome\";v=\"135\", \"Not-A.Brand\";v=\"8\", \"Chromium\";v=\"135\"",
            "sec-ch-ua-mobile": "?0",
            "sec-ch-ua-platform": "\"macOS\"",
            "sec-fetch-dest": "empty",
            "sec-fetch-mode": "cors",
            "sec-fetch-site": "same-origin"
          },
          "referrerPolicy": "strict-origin-when-cross-origin",
          "body": "{\"orderBy\":\"\",\"pageSize\":200,\"currentPage\":1,\"queryData\":[{\"name\":\"user_name_\",\"con\":\"=\",\"val\":\""+xzp_userName+"\"},{\"name\":\"user_id_\",\"con\":\"=\",\"val\":\""+xzp_userId+"\"}]}",
          "method": "POST",
          "mode": "cors",
          "credentials": "include"
        }).then(res=>{
          res.json().then(e=>{
            const dataObj =e.data.list;
            console.log(dataObj)
            let arr=[...new Set(dataObj.map(e=>e[props.itemKey]))]

            optionsXm.value=arr.map(e=>({ value: e, label: e }))
            console.log(optionsXm.value)
            if(!props.isDefaultDisable){
              value.value=[optionsXm.value[0].value];
              change()
            }
          })
        })
  //   getDataFilter(xiangmuJson).then(res=>{
  //         let dataObj= filterData({
  //             project4:"project4",
  //             project3:"project3",
  //             project2:"project2",
  //             project1:"project1",
  //             project_name:"project_name",
  //         },res)
  //         console.log(dataObj,props.itemKey) 
     
  //         let arr=[...new Set(dataObj.map(e=>e[props.itemKey]))]
  //         optionsXm.value=arr.map(e=>({ value: e, label: e }))
  //         console.log(optionsXm.value)
  //         if(!props.isDefaultDisable){
  //           value.value=[optionsXm.value[0].value];
  //           change()
  //         }
  //    })

  })
</script>
<style lang="less" scoped>
</style>