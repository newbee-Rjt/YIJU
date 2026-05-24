package com.project.lease.web.admin.controller.apartment;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.lease.common.result.Result;
import com.project.lease.model.entity.LeaseTerm;
import com.project.lease.web.common.service.LeaseTermService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "租期管理")
@RestController
@RequestMapping("/admin/term")
public class LeaseTermController {
    @Autowired
    private LeaseTermService leaseTermService;

    // 查询租期(分页+条件)
    @Operation(summary = "查询租期(分页+条件)")
    @GetMapping("{pageNo}/{pageSize}")
    public Result getDataByPage(@PathVariable Long pageNo, @PathVariable Long pageSize){
        Page<LeaseTerm> pageParam = new Page<>(pageNo,pageSize);
        Page<LeaseTerm> page = leaseTermService.page(pageParam, null);
        return Result.ok(page);
    }
    // 查询所有租期
    @Operation(summary = "查询所有租期")
    @GetMapping("list")
    public Result getAllPayType(){
        List<LeaseTerm> list = leaseTermService.list();
        return Result.ok(list);
    }

    //保存或更新方法
    @Operation(summary = "保存或更新")
    @PostMapping("saveOrUpdate")
    public Result saveOrUpdatePayType(@RequestBody LeaseTerm paymentType){
        leaseTermService.saveOrUpdate(paymentType);
        return Result.ok();
    }

    // 根据ID 删除租期
    @Operation(summary = "根据ID删除")
    @DeleteMapping("{id}")
    public Result deletePayType(@PathVariable Long id){
        leaseTermService.removeById(id);
        return Result.ok();
    }
    //根据多个ID 删除租期
    @Operation(summary = "删除多个")
    @DeleteMapping("remove/{ids}")
    public Result deletePayTypeByIds(@PathVariable List<Long> ids){
        leaseTermService.removeByIds(ids);
        return Result.ok();
    }
}