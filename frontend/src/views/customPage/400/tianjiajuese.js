  let users = [
  { name: "肖毅坤", mobile: "15315318201" },
  { name: "李春溥", mobile: "13964196996" },

];
  const start=async ()=>{
    console.log("开始执行",users.length)
     for (let index = 0; index < users.length; index++) {
        const user = users[index];
        let u;
        await  new Promise((resolve, reject) => {

            fetch("https://dataview.xinyuanfuwu.com/api/ab-org/user/listJson", {
                "headers": {
                  "accept": "application/json, text/plain, */*",
                  "accept-language": "zh",
                  "authorization": "Bearer oJcAmHCp51Y6JCiR73WnnUa03EM",
                  "content-type": "application/json;charset=UTF-8",
                  "sec-ch-ua": "\"Google Chrome\";v=\"135\", \"Not-A.Brand\";v=\"8\", \"Chromium\";v=\"135\"",
                  "sec-ch-ua-mobile": "?0",
                  "sec-ch-ua-platform": "\"macOS\"",
                  "sec-fetch-dest": "empty",
                  "sec-fetch-mode": "cors",
                  "sec-fetch-site": "same-origin"
                },
                "referrer": "https://dataview.xinyuanfuwu.com/org/user/userList",
                "referrerPolicy": "strict-origin-when-cross-origin",
                "body": "{\"offset\":0,\"limit\":10,\"queryParam\":{\"fullname$VLK\":\""+user.name+"\",\"account$VLK\":\"\",\"sex$VEQ\":\"\",\"mobile$VLK\":\""+user.mobile+"\",\"status$NEQ\":\"\"},\"sortColumn\":\"\",\"sortOrder\":\"\"}",
                "method": "POST",
                "mode": "cors",
                "credentials": "include"
              }).then(response => {
                    response.json().then(res => {
                        let data=res.data
                        if(data.rows.length==1){
                              u=data.rows[0]
                        }else{
                            console.log("没有找到用户",user,index)
                        }
                        resolve()
                    });
              })
        })
        if(!u) continue;
        let getUser;
         await  new Promise((resolve, reject) => {

                  fetch("https://dataview.xinyuanfuwu.com/api/ab-org/user/getUserVO?id="+u.id, {
                    "headers": {
                        "accept": "application/json, text/plain, */*",
                        "accept-language": "zh",
                        "authorization": "Bearer oJcAmHCp51Y6JCiR73WnnUa03EM",
                        "sec-ch-ua": "\"Chromium\";v=\"136\", \"Google Chrome\";v=\"136\", \"Not.A/Brand\";v=\"99\"",
                        "sec-ch-ua-mobile": "?0",
                        "sec-ch-ua-platform": "\"macOS\""
                    },
                    "referrer": "https://dataview.xinyuanfuwu.com/org/user/userEdit?id=152b21f509fc4374aee60d4761dfb6e9",
                    "referrerPolicy": "strict-origin-when-cross-origin",
                    "body": null,
                    "method": "GET",
                    "mode": "cors",
                    "credentials": "include"
                    }).then(response => {
                           response.json().then(res => {
                            getUser=res.data;
                            resolve()
                           });
                    })
         })
              await  new Promise((resolve, reject) => {

                let orgRelationList=[
    {
        "type": "userRole",
        "roleId": "1924353496802480128",
        "roleName": "400-千户均报事"
    },
    {
        "type": "userRole",
        "roleId": "1923207947226812416",
        "roleName": "400-在管户数"
    },
    {
        "type": "userRole",
        "roleId": "1922122108946190336",
        "roleName": "400-重点客户信息"
    },
    {
        "type": "userRole",
        "roleId": "1915677840358608896",
        "roleName": "400-工单查询明细表"
    },
    {
        "type": "userRole",
        "roleId": "1914858199486926848",
        "roleName": "400-前台工单"
    },
    {
        "type": "userRole",
        "roleId": "1914144590100271104",
        "roleName": "400-工单模块"
    },
    {
        "type": "userRole",
        "roleId": "1912797816873914368",
        "roleName": "400-业主基本信息缺失表"
    },
    {
        "type": "userRole",
        "roleId": "1910600404533600256",
        "roleName": "400-业主信息"
    }
]
orgRelationList.forEach(item => {

    if(getUser.orgRelationList.findIndex(i => i.roleId==item.roleId)===-1){
        getUser.orgRelationList.push(item);
    }
                    

})
  
         fetch("https://dataview.xinyuanfuwu.com/api/ab-org/user/saveUserDto", {
            "headers": {
                "accept": "application/json, text/plain, */*",
                "accept-language": "zh",
                "authorization": "Bearer oJcAmHCp51Y6JCiR73WnnUa03EM",
                "content-type": "application/json;charset=UTF-8",
                "sec-ch-ua": "\"Chromium\";v=\"136\", \"Google Chrome\";v=\"136\", \"Not.A/Brand\";v=\"99\"",
                "sec-ch-ua-mobile": "?0",
                "sec-ch-ua-platform": "\"macOS\""
            },
            "referrer": "https://dataview.xinyuanfuwu.com/org/user/userEdit?id=152b21f509fc4374aee60d4761dfb6e9",
            "referrerPolicy": "strict-origin-when-cross-origin",
            "body": JSON.stringify(getUser),
            "method": "POST",
            "mode": "cors",
            "credentials": "include"
            }).then(response => {
                response.json().then(res => {
                    if(res.code=='Success'){
                        console.log("添加用户角色成功",user.name)
                    }else{
                        console.log("添加用户失败",user.name,res)
                    }
                    resolve()
                });
            })
        })
  
    }
}