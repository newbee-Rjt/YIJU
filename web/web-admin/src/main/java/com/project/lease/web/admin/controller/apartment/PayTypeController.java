package com.project.lease.web.admin.controller.apartment;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.lease.common.result.Result;
import com.project.lease.model.entity.PaymentType;
import com.project.lease.web.common.service.PayTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name="支付方式管理")
@RestController
@RequestMapping("/admin/peyment/")
public class PayTypeController {

    @Autowired
    private PayTypeService payTypeService;

    // 查询支付方式(分页+条件)
    @Operation(summary = "查询支付方式(分页+条件)")
    @GetMapping("{pageNo}/{pageSize}")
    public Result getDataByPage(@PathVariable Long pageNo, @PathVariable Long pageSize){
        Page<PaymentType> pageParam = new Page<>(pageNo,pageSize);
        Page<PaymentType> page = payTypeService.page(pageParam, null);
        return Result.ok(page);
    }
    // 查询所有支付方式
    @Operation(summary = "查询所有支付方式")
    @GetMapping("list")
    public Result getAllPayType(){
        List<PaymentType> list = payTypeService.list();
        return Result.ok(list);
    }

    //保存或更新方法
    @Operation(summary = "保存或更新")
    @PostMapping("saveOrUpdate")
    public Result saveOrUpdatePayType(@RequestBody PaymentType paymentType){
        payTypeService.saveOrUpdate(paymentType);
        return Result.ok();
    }

    // 根据ID 删除支付方式
    @Operation(summary = "根据ID删除")
    @DeleteMapping("{id}")
    public Result deletePayType(@PathVariable Long id){
        payTypeService.removeById(id);
        return Result.ok();
    }
    //根据多个ID 删除支付方式
    @Operation(summary = "删除多个")
    @DeleteMapping("remove/{ids}")
    public Result deletePayTypeByIds(@PathVariable List<Long> ids){
        payTypeService.removeByIds(ids);
        return Result.ok();
    }
}













