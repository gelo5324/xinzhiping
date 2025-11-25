import { createRouter, createWebHashHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'
import type { App } from 'vue'

export const routes: AppRouteRecordRaw[] = [
  {
    path: '/custom/mjfwbzxxb/:uuid',
    name: 'mjfwbzxxb',
    hidden: true,
    component: () => import('@/views/customPage/fw/mjfwbzxxb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/zsfwhsxxb/:uuid',
    name: 'zsfwhsxxb',
    hidden: true,
    component: () => import('@/views/customPage/fw/zsfwhsxxb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/zsmjfw/:uuid',
    name: 'zsmjfw',
    hidden: true,
    component: () => import('@/views/customPage/zsmjfw.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/xyhzbb/:uuid',
    name: 'xyhzbb',
    hidden: true,
    component: () => import('@/views/customPage/xyhzbb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/ljksgdzctj/:uuid',
    name: 'ljksgdzctj',
    hidden: true,
    component: () => import('@/views/customPage/ljksgdzctj.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/gdzcqhtj/:uuid',
    name: 'gdzcqhtj',
    hidden: true,
    component: () => import('@/views/customPage/gdzcqhtj.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/wfxkszcbb/:uuid',
    name: 'wfxkszcbb',
    hidden: true,
    component: () => import('@/views/customPage/wfxkszcbb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/gdsjfx/:uuid',
    name: 'gdsjfx',
    hidden: true,
    component: () => import('@/views/customPage/gdsjfx.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/dbrwhz/:uuid',
    name: 'dbrwhz',
    hidden: true,
    component: () => import('@/views/customPage/db/rwhz.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/sqfwbgxxb/:uuid',
    name: 'sqfwbgxxb',
    hidden: true,
    component: () => import('@/views/customPage/sq/fwbgxxb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/sqzysxfmxb/:uuid',
    name: 'sqzysxfmxb',
    hidden: true,
    component: () => import('@/views/customPage/sq/zysxfmxb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/sqzysczmxb/:uuid',
    name: 'sqzysczmxb',
    hidden: true,
    component: () => import('@/views/customPage/sq/zysczmxb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/sqxddyg/:uuid',
    name: 'sqxddyg',
    hidden: true,
    component: () => import('@/views/customPage/sq/xddyg.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/dbrwmx/:uuid',
    name: 'dbrwmx',
    hidden: true,
    component: () => import('@/views/customPage/db/rwmx.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/rsydzb/:uuid',
    name: 'rsydzb',
    hidden: true,
    component: () => import('@/views/customPage/rs/ydzb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/rsxmry/:uuid',
    name: 'rsxmry',
    hidden: true,
    component: () => import('@/views/customPage/rs/xmry.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/rsygzg/:uuid',
    name: 'rsygzg',
    hidden: true,
    component: () => import('@/views/customPage/rs/ygzg.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/rslzry/:uuid',
    name: 'rslzry',
    hidden: true,
    component: () => import('@/views/customPage/rs/lzry.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/rsxmrybzb/:uuid',
    name: 'rsxmrybzb',
    hidden: true,
    component: () => import('@/views/customPage/rs/xmrybzb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400dsfbs/:uuid',
    name: '400dsfbs',
    hidden: true,
    component: () => import('@/views/customPage/400/dsfbs.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/cwybxsdz/:uuid',
    name: 'cwybxsdz',
    hidden: true,
    component: () => import('@/views/customPage/cwyb/xsdz.vue'),
    meta: {auth:false},
  },
      {
    path: '/custom/rssjkb/:uuid',
    name: 'rssjkb',
    hidden: true,
    component: () => import('@/views/customPage/rssjkb.vue'),
    meta: {auth:false},
  },
    {
    path: '/custom/wyfsjbb/:uuid',
    name: 'wyfsjbb',
    hidden: true,
    component: () => import('@/views/customPage/wyfsjbb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/wyfsjkb/:uuid',
    name: 'wyfsjkb',
    hidden: true,
    component: () => import('@/views/customPage/wyfsjkb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400qhjbs/:uuid',
    name: '400qhjbs',
    hidden: true,
    component: () => import('@/views/customPage/400/qhjbs.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/cwybtcw/:uuid',
    name: 'cwybtcw',
    hidden: true,
    component: () => import('@/views/customPage/cwyb/tcw.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400zghs/:uuid',
    name: '400zghs',
    hidden: true,
    component: () => import('@/views/customPage/400/zghs.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400zdkhxx/:uuid',
    name: '400zdkhxx',
    hidden: true,
    component: () => import('@/views/customPage/400/zdkhxx.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400qtgd/:uuid',
    name: '400qtgd',
    hidden: true,
    component: () => import('@/views/customPage/400/qtgd.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/ttyjkb/:uuid',
    name: 'ttyjkb',
    hidden: true,
    component: () => import('@/views/customPage/ttyjkb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400gdmx/:uuid',
    name: '400gdmx',
    hidden: true,
    component: () => import('@/views/customPage/400/gdmx.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400gdmk/:uuid',
    name: '400gdmk',
    hidden: true,
    component: () => import('@/views/customPage/400/gdmk.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400yzxxqs/:uuid',
    name: '400yzxxqs',
    hidden: true,
    component: () => import('@/views/customPage/400/yzxxqs.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400yzxx/:uuid',
    name: '400yzxx',
    hidden: true,
    component: () => import('@/views/customPage/400/yzxx.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/chat/:uuid',
    name: 'chat',
    hidden: true,
    component: () => import('@/views/customPage/chat.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/cwkb/:uuid',
    name: 'cwkb',
    hidden: true,
    component: () => import('@/views/customPage/cwkb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/400gdmkbb/:uuid',
    name: '400gdmkbb',
    hidden: true,
    component: () => import('@/views/customPage/400gdmkbb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/cwtjbb/:uuid',
    name: 'cwtjbb',
    hidden: true,
    component: () => import('@/views/customPage/cwtjbb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/cwtj/:uuid',
    name: 'cwtj',
    hidden: true,
    component: () => import('@/views/customPage/cwtj.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/cdz/:uuid',
    name: 'cdz',
    hidden: true,
    component: () => import('@/views/customPage/cdz.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/khhxrw/:uuid',
    name: 'khhxrw',
    hidden: true,
    component: () => import('@/views/customPage/khhxrw.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/khhxbb/:uuid',
    name: 'yhhxbb',
    hidden: true,
    component: () => import('@/views/customPage/khhxbb.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/khhx/:uuid',
    name: 'yhhx',
    hidden: true,
    component: () => import('@/views/customPage/khhx.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/tfzx/:uuid',
    name: 'tfzx',
    hidden: true,
    component: () => import('@/views/customPage/tfzx.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/gdzcdtfx/:uuid',
    name: 'gdzcdtfx',
    hidden: true,
    component: () => import('@/views/customPage/gdzcdtfx.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/xdd/:uuid',
    name: 'xdd',
    hidden: true,
    component: () => import('@/views/customPage/xdd.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/fdc/:uuid',
    name: 'fdc',
    hidden: true,
    component: () => import('@/views/customPage/fdc.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/xcd/:uuid',
    name: 'xcd',
    hidden: true,
    component: () => import('@/views/customPage/xcd.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/xyj/:uuid',
    name: 'xyj',
    hidden: true,
    component: () => import('@/views/customPage/xyj.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/xzt/:uuid',
    name: 'xzt',
    hidden: true,
    component: () => import('@/views/customPage/xzt.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/xsj/:uuid',
    name: 'xsj',
    hidden: true,
    component: () => import('@/views/customPage/xsj.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/xkt/:uuid',
    name: 'xkt',
    hidden: true,
    component: () => import('@/views/customPage/xkt.vue'),
    meta: {auth:false},
  },
  {
    path: '/gdzc',
    name: 'gdzc',
    hidden: true,
    component: () => import('@/views/customPage/gdzc.vue'),
    meta: {auth:false},
  },
  {
    path: '/custom/gdzc/:uuid',
    name: 'customgdzc',
    hidden: true,
    component: () => import('@/views/customPage/gdzc.vue'),
    meta: {auth:false},
  },
  {
    path: '/',
    name: 'index',
    redirect: '/workbranch/index',
    component: () => import('@/layout/index.vue'),
    hidden: true,
    meta: {},
    children: [
      {
        path: 'workbranch',
        name: 'workbranch',
        hidden: true,
        component: () => import('@/views/workbranch/index.vue'),
        meta: { hidden: true }
      }
    ]
  },
  {
    path: '/copilot',
    name: 'copilot',
    component: () => import('@/layout/index.vue'),
    hidden: true,
    meta: {},
    children: [
      {
        path: 'index',
        name: 'cpt',
        hidden: true,
        component: () => import('@/views/copilot/index.vue'),
        meta: { hidden: true }
      }
    ]
  },
  {
    path: '/notSupport',
    name: 'notSupport',
    hidden: true,
    meta: {},
    component: () => import('@/views/mobile/panel/NotSupport.vue')
  },
  {
    path: '/login',
    name: 'login',
    hidden: true,
    meta: {},
    component: () => import('@/views/login/index.vue')
  },
  {
    path: '/admin-login',
    name: 'admin-login',
    hidden: true,
    meta: {},
    component: () => import('@/views/login/index.vue')
  },
  {
    path: '/401',
    name: '401',
    hidden: true,
    meta: {},
    component: () => import('@/views/401/index.vue')
  },
  {
    path: '/dvCanvas',
    name: 'dvCanvas',
    hidden: true,
    meta: {},
    component: () => import('@/views/data-visualization/index.vue')
  },
  {
    path: '/dashboard',
    name: 'dashboard',
    hidden: true,
    meta: {},
    component: () => import('@/views/dashboard/index.vue')
  },
  {
    path: '/dashboardPreview',
    name: 'dashboardPreview',
    hidden: true,
    meta: {},
    component: () => import('@/views/dashboard/DashboardPreviewShow.vue')
  },
  {
    path: '/chart',
    name: 'chart',
    hidden: true,
    meta: {},
    component: () => import('@/views/chart/index.vue')
  },
  {
    path: '/previewShow',
    name: 'previewShow',
    hidden: true,
    meta: {},
    component: () => import('@/views/data-visualization/PreviewShow.vue')
  },
  {
    path: '/DeResourceTree',
    name: 'DeResourceTree',
    hidden: true,
    meta: {},
    component: () => import('@/views/common/DeResourceTree.vue')
  },
  {
    path: '/dataset-embedded',
    name: 'dataset-embedded',
    hidden: true,
    meta: {},
    component: () => import('@/views/visualized/data/dataset/index.vue')
  },
  {
    path: '/dataset-embedded-form',
    name: 'dataset-embedded-form',
    hidden: true,
    meta: {},
    component: () => import('@/views/visualized/data/dataset/form/index.vue')
  },
  {
    path: '/preview',
    name: 'preview',
    hidden: true,
    meta: {},
    component: () => import('@/views/data-visualization/PreviewCanvas.vue')
  },
  {
    path: '/de-link/:uuid',
    name: 'link',
    hidden: true,
    meta: {},
    component: () => import('@/views/data-visualization/LinkContainer.vue')
  },
  {
    path: '/rich-text',
    name: 'rich-text',
    hidden: true,
    meta: {},
    component: () => import('@/custom-component/rich-text/DeRichTextView.vue')
  },
  {
    path: '/modify-pwd',
    name: 'modify-pwd',
    hidden: true,
    meta: {},
    component: () => import('@/layout/index.vue'),
    children: [
      {
        path: 'index',
        name: 'mpi',
        hidden: true,
        component: () => import('@/views/system/modify-pwd/index.vue'),
        meta: { hidden: true }
      }
    ]
  },
  {
    path: '/chart-view',
    name: 'chart-view',
    hidden: true,
    meta: {},
    component: () => import('@/views/chart/ChartView.vue')
  }
]

const router = createRouter({
  history: createWebHashHistory(),
  routes: routes as RouteRecordRaw[]
})

export const resetRouter = (): void => {
  const resetWhiteNameList = ['Login']
  router.getRoutes().forEach(route => {
    const { name } = route
    if (name && !resetWhiteNameList.includes(name as string)) {
      router.hasRoute(name) && router.removeRoute(name)
    }
  })
}

export const setupRouter = (app: App<Element>) => {
  app.use(router)
}

export default router
