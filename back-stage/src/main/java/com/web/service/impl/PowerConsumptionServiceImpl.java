package com.web.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web.domain.PowerConsumption;
import com.web.domain.Req.PowerConsumptionReq;
import com.web.domain.Resp.PowerConsumptionResp;
import com.web.mapper.PowerConsumptionMapper;
import com.web.service.PowerConsumptionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.web.utils.PageUtils;
import com.web.utils.Query;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 用户用电量记录表 服务实现类
 * </p>0
 *
 */
@Service
public class PowerConsumptionServiceImpl extends ServiceImpl<PowerConsumptionMapper, PowerConsumption> implements PowerConsumptionService {

    @Resource
    private PowerConsumptionMapper powerConsumptionMapper;


    @Override
    public PageUtils selectPage(PowerConsumptionReq req) {
        Page<PowerConsumptionResp> page = new Query<PowerConsumptionResp>(req.getPageInfo()).getPage();
        page.setRecords(powerConsumptionMapper.selectRespList(page, req));
        return new PageUtils(page);
    }

    @Override
    public PowerConsumptionResp info(Long id) {
        return BeanUtil.copyProperties(powerConsumptionMapper.selectById(id), PowerConsumptionResp.class);
    }
}
