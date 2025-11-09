package com.web.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web.domain.ChargingPile;
import com.web.domain.Req.ChargingPileReq;
import com.web.domain.Resp.ChargingPileResp;
import com.web.mapper.ChargingPileMapper;
import com.web.service.ChargingPileService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.web.utils.PageUtils;
import com.web.utils.Query;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 充电桩信息表 服务实现类
 * </p>0
 *
 */
@Service
public class ChargingPileServiceImpl extends ServiceImpl<ChargingPileMapper, ChargingPile> implements ChargingPileService {

    @Resource
    private ChargingPileMapper chargingPileMapper;


    @Override
    public PageUtils selectPage(ChargingPileReq req) {
        Page<ChargingPileResp> page = new Query<ChargingPileResp>(req.getPageInfo()).getPage();
        page.setRecords(chargingPileMapper.selectRespList(page, req));
        return new PageUtils(page);
    }

    @Override
    public ChargingPileResp info(Long id) {
        return BeanUtil.copyProperties(chargingPileMapper.selectById(id), ChargingPileResp.class);
    }


}
