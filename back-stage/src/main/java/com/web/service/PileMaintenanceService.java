package com.web.service;

import com.web.domain.Req.PileMaintenanceReq;
import com.web.domain.Resp.PileMaintenanceResp;
import com.web.utils.PageUtils;
import com.web.domain.PileMaintenance;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.Date;

/**
* <p>
* 充电桩维护记录表 服务类
* </p>
*
* @author admin admin@126.com
*
*/
public interface PileMaintenanceService extends IService<PileMaintenance> {

    PageUtils selectPage(PileMaintenanceReq req);

    PileMaintenanceResp info(Long id);
}
