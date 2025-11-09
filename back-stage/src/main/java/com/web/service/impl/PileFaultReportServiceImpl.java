package com.web.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web.domain.PileFaultReport;
import com.web.domain.Req.PileFaultReportReq;
import com.web.domain.Resp.PileFaultReportResp;
import com.web.mapper.PileFaultReportMapper;
import com.web.service.PileFaultReportService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.web.utils.PageUtils;
import com.web.utils.Query;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.util.Date;

/**
 * <p>
 * 充电桩故障报备表 服务实现类
 * </p>0
 *
 */
@Service
public class PileFaultReportServiceImpl extends ServiceImpl<PileFaultReportMapper, PileFaultReport> implements PileFaultReportService {

    @Resource
    private PileFaultReportMapper pileFaultReportMapper;


    @Override
    public PageUtils selectPage(PileFaultReportReq req) {
        Page<PileFaultReportResp> page = new Query<PileFaultReportResp>(req.getPageInfo()).getPage();
        page.setRecords(pileFaultReportMapper.selectRespList(page, req));
        return new PageUtils(page);
    }

    @Override
    public PileFaultReportResp info(Long id) {
        return BeanUtil.copyProperties(pileFaultReportMapper.selectById(id), PileFaultReportResp.class);
    }
}
