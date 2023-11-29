package com.cxhan.luban.controller;

import com.cxhan.luban.model.entity.Tool;
import com.cxhan.luban.model.response.R;
import com.cxhan.luban.service.ToolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author cxhan
 * @since 2023-11-22 03:24:48
 */
@RestController
@RequestMapping("/tool")
@CrossOrigin
public class ToolController {

    @Autowired
    ToolService toolService;

    @GetMapping("/getToolList")
    public R getToolList() {
        List<Tool> toolList = toolService.list();
        return R.ok().data("tools", toolList);
    }

    @PostMapping("/addTool")
    public R addTool(@RequestBody Tool tool) {
        toolService.save(tool);
        return R.ok();
    }
}
