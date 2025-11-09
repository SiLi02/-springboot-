package com.web.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web.domain.PileMaintenance;
import com.web.domain.Req.PileMaintenanceReq;
import com.web.domain.Resp.PileMaintenanceResp;
import com.web.mapper.PileMaintenanceMapper;
import com.web.service.PileMaintenanceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.web.utils.PageUtils;
import com.web.utils.Query;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.util.Date;

/**
 * <p>
 * 充电桩维护记录表 服务实现类
 * </p>0
 *
 */
@Service
public class PileMaintenanceServiceImpl extends ServiceImpl<PileMaintenanceMapper, PileMaintenance> implements PileMaintenanceService {

    @Resource
    private PileMaintenanceMapper pileMaintenanceMapper;


    @Override
    public PageUtils selectPage(PileMaintenanceReq req) {
        Page<PileMaintenanceResp> page = new Query<PileMaintenanceResp>(req.getPageInfo()).getPage();
        page.setRecords(pileMaintenanceMapper.selectRespList(page, req));
        return new PageUtils(page);
    }

    @Override
    public PileMaintenanceResp info(Long id) {
        return BeanUtil.copyProperties(pileMaintenanceMapper.selectById(id), PileMaintenanceResp.class);
    }
}
