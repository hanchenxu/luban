package com.cxhan.luban.controller;

import com.cxhan.luban.model.entity.Tool;
import com.cxhan.luban.service.ToolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author cxhan
 * @since 2023-11-22 03:24:48
 */
@RestController
@RequestMapping("/luban/tool")
public class ToolController {

    @Autowired
    ToolService toolService;

    @GetMapping("/list")
    public String getToolList(){
        List<Tool> toolList = toolService.list();
        return toolList.get(0).getToolName();
    }
}
