export default {
  baseUrl: "/springbootS6YiS6",
  projectTitle: "基于SpringBoot框架的新能源充电桩数据管理系统的设计与实现",
  isHeader: true,
  NAV_KEY: "keyPath",
  CURRENT_SESSION_ROLE_KEY: "role",
  CURRENT_SESSION_ROLE_NAME_KEY: "roleName",
  CURRENT_SESSION_TABLE_KEY: "sessionTable",
  CURRENT_LOGIN_NAME: "loginName",
  indexNav: [
    {
      name: "首页",
      url: "/index/home",
    },

    {
      name: "公告信息",
      url: "/index/notices",
    },
    {
        name: "用户用电量记录表信息",
        url: "/index/powerConsumption",
    },
    {
        name: "充电桩信息表信息",
        url: "/index/chargingPile",
    },
    {
        name: "充电桩故障报备表信息",
        url: "/index/pileFaultReport",
    },

  ],
};
