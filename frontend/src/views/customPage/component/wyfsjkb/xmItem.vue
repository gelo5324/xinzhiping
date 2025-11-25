<template>
                    <div class="selectcon" @click.stop>
                    <div class="name">项目</div>
                    <el-cascader :options="optionsXm" :props="props2"  collapse-tags
                            :max-collapse-tags="2"
                            placeholder="选择项目"
                            clearable
                            filterable
                            v-model="xiangmu"
                            @change="change"
                            style="width: 300px"
                        
                            class="cascader"></el-cascader>
                    </div>
</template>
<script setup>
  import { ref, onMounted, reactive } from 'vue'
  import xiangmuJson  from "@/views/customPage/json/400/xiangmu.json";
  import { getDataFilter } from '@/api/chart'
  import {filterData,formatNumber,formatNumber2} from '@/views/customPage/utils'
  import cookie from 'js-cookie'

  const props2 = { multiple: true }
  const xiangmu=ref([]);
  const emit = defineEmits(['change']);
  const optionsXm=ref([
      // { value: '1',label: '项目1'},
      // { value: '2',label: '项目2'},
      // { value: '3',label: '项目3'},
  ])
  const props=defineProps({
    getKey:{
      type: String,
      default: ''
    },
   all:{
      type: Boolean,
      default: false
    },
  })
  
  const change=()=>{
    console.log(xiangmu.value)
    emit('change',xiangmu.value)
  }
  const reset=()=>{
    xiangmu.value=[]
  }
  let all=[];
  const getAll=()=>{
    return all;
  }
  let allObj=[];
  const getAllObj=()=>{
    return allObj;
  }
  let AllTree=[]
  defineExpose({
    reset,
    getAll,
    getAllObj
  })
  onMounted(()=>{
        const token=  cookie.get('token')
       const  roles=   cookie.get('roles')
       const  xzp_userName=  decodeURIComponent(cookie.get('xzp_userName'))
       const  xzp_userId=   cookie.get('xzp_userId')

       var myHeaders = new Headers();
myHeaders.append("Authorization", "Bearer "+token);
      myHeaders.append("Content-Type", "application/json");

        var requestOptions = {
          method: 'POST',
          headers: myHeaders,
          redirect: 'follow',
          body: JSON.stringify({
         
    "treeType": "property"

          })

        };

      fetch("xzp/api/bi/userProjectPermission/getUserProjectPermissionTree", requestOptions).then(res=>{
     

          res.json().then(e=>{
            console.log(e)
            const dataObj =e.data

            dataObj.forEach(e=>{
                e.label=e.cityCompany
                e.value=e.label
                // e.children.forEach(f=>{
                //     f.label=f.cityCompany
                //     f.value=f.label
                //     f.children.forEach(g=>{
                //         g.label=g.projectRegion
                //         g.value=g.label
                        e.children.forEach(h=>{
                            h.label=h.projectName
                            if(props.getKey){
                                h.value=h[props.getKey]
                            }else{
                                h.value=h.label

                            }   
                            all.push(h.projectName)
                            allObj.push(h)
                            AllTree.push(['全部',e.value,h.value])
                            // AllTree.push(['全部',e.value,f.value,g.value,h.value])
                        })
                    // })
                // })
            })
            optionsXm.value=[{label:"全部",value:"全部",children:dataObj}]

            if(dataObj.length){
              if(props.all){
                xiangmu.value=AllTree
              }else{
                xiangmu.value=[ [optionsXm.value[0].value, optionsXm.value[0].children[0].value]]
              }
              change()
            }
          })
        })
    // getDataFilter(xiangmuJson).then(res=>{
    //       let dataObj= filterData({
    //           gs:"project4",
    //           name:"project_name",
    //       },res)
    //       dataObj.forEach(e=>{
    //         let find=optionsXm.value.find(f=>f.label==e.gs)
    //         if(find){
    //             find.children.push({ value: e.name, label: e.name })
    //         }else{
    //             optionsXm.value.push({ value: e.gs, label: e.gs,children:[{ value: e.name, label: e.name }] })


    //         }
    //       })
    //       xiangmu.value=[ [optionsXm.value[0].value, optionsXm.value[0].children[0].value]]
    //       change()
    //  })

  })
</script>
<style lang="less" scoped>
</style>