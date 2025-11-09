package com.web.service;

import com.web.domain.Req.PileFaultReportReq;
import com.web.domain.Resp.PileFaultReportResp;
import com.web.utils.PageUtils;
import com.web.domain.PileFaultReport;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.Date;

/**
* <p>
* 充电桩故障报备表 服务类
* </p>
*
* @author admin admin@126.com
*
*/
public interface PileFaultReportService extends IService<PileFaultReport> {

    PageUtils selectPage(PileFaultReportReq req);

    PileFaultReportResp info(Long id);
}
