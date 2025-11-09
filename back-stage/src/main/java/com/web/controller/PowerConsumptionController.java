package com.web.controller;

import com.web.annotation.IgnoreAuth;
import com.web.domain.Req.PowerConsumptionReq;
import com.web.utils.PageUtils;
import com.web.utils.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.Arrays;

import com.web.service.PowerConsumptionService;
import com.web.domain.PowerConsumption;

import org.springframework.web.bind.annotation.RestController;
import java.math.BigDecimal;
import java.util.Date;

/**
*
* 用户用电量记录表
* @author admin admin@126.com
*/
@RestController
@RequestMapping("/powerConsumption")
public class PowerConsumptionController {

@Resource
private PowerConsumptionService powerConsumptionService;

    /**
    * 后台分页查询
    * @return
    */
    @PostMapping("/page")
    public Result page(@RequestBody PowerConsumptionReq req){
        PageUtils page = powerConsumptionService.selectPage(req);
        return Result.success(page);
    }

    /**
    * 新增
    * @param powerConsumption
    * @return
    */
    @PostMapping("/save")
    public Result save(@RequestBody PowerConsumption powerConsumption ) {
        powerConsumptionService.save(powerConsumption);
        return Result.success();
    }

    /**
    * 修改
    * @param powerConsumption
    * @return
    */
    @PostMapping("/update")
    public Result update(@RequestBody PowerConsumption powerConsumption) {
        powerConsumptionService.updateById(powerConsumption);
        return Result.success();
    }

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @GetMapping("/info/{id}")
    public Result getById(@PathVariable Long id) {
        return Result.success(powerConsumptionService.info(id));
    }

    /**
    * 根据id删除
    * @param id
    * @return
    */
    @DeleteMapping("/del/{id}")
    public Result delete(@PathVariable Long id){
        return Result.success(powerConsumptionService.removeById(id));
    }


    /**
    * 批量删除
    * @param ids
    * @return
    */
    @RequestMapping("/del/batch")
    public Result deleteBatch(@RequestBody Long[] ids){
        return Result.success(powerConsumptionService.removeBatchByIds(Arrays.asList(ids)));
    }

    /**
    * 分页查询
    * @param req
    * @return
    */
    @IgnoreAuth
    @PostMapping("/list")
    public Result list(@RequestBody PowerConsumptionReq req){
        PageUtils page = powerConsumptionService.selectPage(req);
        return Result.success(page);
    }

    /**
    * 加载所有
    * @return
    */
    @GetMapping("/loadAll")
    public Result loadAll(){
        return Result.success(powerConsumptionService.list());
    }




}

