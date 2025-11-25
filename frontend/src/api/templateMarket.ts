import request from '@/config/axios'

export function searchMarket() {
return new Promise((resolve, reject) => {
   request.get({
    url: '/templateMarket/search'
  }).then((res) => {
   res.data.contents=res.data.contents.splice(0, 10)
    resolve(res)
  })
})

 
}

export function searchMarketRecommend() {
  return request.get({
    url: '/templateMarket/searchRecommend'
  })
}

export function searchMarketPreview() {
  return request.get({
    url: '/templateMarket/searchPreview'
  })
}

export function getCategories() {
  return request.get({
    url: '/templateMarket/categories'
  })
}

export function getCategoriesObject() {
  return request.get({
    url: '/templateMarket/categoriesObject'
  })
}
