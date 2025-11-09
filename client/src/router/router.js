import { createRouter, createWebHashHistory } from "vue-router";

const routes = [
  {
    path: "/",
    redirect: "/index/home",
  },
  {
    path: "/index",
    component: () => import("@/views/index.vue"),
    children: [
      {
        path: "home",
        component: () => import("@/views/home/home.vue"),
      },{
        path:'personal-center',
        component:()=>import('@/views/personal-center/personal-center.vue')
      },
      {
        path:'notices',
        component:()=>import('@/views/notices/list.vue')
      },
      {
        path:'noticesDetail',
        name:'noticesDetail',
        component:()=>import('@/views/notices/detail.vue')
      },
    {
        path:'powerConsumption',
        component:()=>import('@/views/powerConsumption/list.vue')
    },
    {
        path:'powerConsumptionDetail',
        name:'powerConsumptionDetail',
        component:()=>import('@/views/powerConsumption/detail.vue')
    },
    {
        path:'chargingPile',
        component:()=>import('@/views/chargingPile/list.vue')
    },
    {
        path:'chargingPileDetail',
        name:'chargingPileDetail',
        component:()=>import('@/views/chargingPile/detail.vue')
    },
    {
        path:'pileFaultReport',
        component:()=>import('@/views/pileFaultReport/list.vue')
    },
    {
        path:'pileFaultReportDetail',
        name:'pileFaultReportDetail',
        component:()=>import('@/views/pileFaultReport/detail.vue')
    },


    ],
  },
  {
    path: "/login",
    component: () => import("@/views/login.vue"),
  },
  {
    path: "/register",
    component: () => import("@/views/register.vue"),
  },
  {
    path: "/:pathMatch(.*)",
    component: () => import("@/views/404.vue"),
  },
];

const router = createRouter({
  history: createWebHashHistory(),
  routes,
});

export default router;
