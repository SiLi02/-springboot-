package com.web.service;

import com.web.domain.Req.ChargingPileReq;
import com.web.domain.Resp.ChargingPileResp;
import com.web.utils.PageUtils;
import com.web.domain.ChargingPile;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.Date;

/**
* <p>
* 充电桩信息表 服务类
* </p>
*
* @author admin admin@126.com
*
*/
public interface ChargingPileService extends IService<ChargingPile> {

    PageUtils selectPage(ChargingPileReq req);

    ChargingPileResp info(Long id);

}
