  import cookie from 'js-cookie'

export function req({key,params}){
    return new Promise((resolve, reject) => {
      const token=  cookie.get('token')
 var myHeaders = new Headers();
      myHeaders.append("Authorization", "Bearer "+token);
      myHeaders.append("Content-Type", "application/json");
        var raw = JSON.stringify({params,searchCode:key});
    var requestOptions = {
        method: 'POST',
        headers: myHeaders,
        body: raw,
        redirect: 'follow',

      };
         fetch("xzp/api/bi/DefaultSqlQuery/query/"+key, requestOptions)
        .then(response => response.json().then(result => {
resolve(result)
        }))
    })
}
export function n (s=0)  {
        if(!s) {
        return '0';
    }
  return Math.round(s / 10000)
}
export function n1 (s=0)  {
          if(!s) {
        return '0.0';
    }
  return (s / 10000).toFixed(1)
}
export function n2 (s=0) {
    if(!s) {
        return '0.0';
    }
  return (s *100).toFixed(1)
}