package com.web.service;

import com.web.domain.Req.PowerConsumptionReq;
import com.web.domain.Resp.PowerConsumptionResp;
import com.web.utils.PageUtils;
import com.web.domain.PowerConsumption;
import com.baomidou.mybatisplus.extension.service.IService;
import java.math.BigDecimal;
import java.util.Date;

/**
* <p>
* 用户用电量记录表 服务类
* </p>
*
* @author admin admin@126.com
*
*/
public interface PowerConsumptionService extends IService<PowerConsumption> {

    PageUtils selectPage(PowerConsumptionReq req);

    PowerConsumptionResp info(Long id);
}
