package com.andrew.nebulaacp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.andrew.nebulaacp.common.BaseResponse;
import com.andrew.nebulaacp.common.ResultUtils;

@RestController
@RequestMapping("/api/health")
public class HealthController {
    
    @GetMapping("/check")
    public BaseResponse<String> check() {
        return ResultUtils.success("OK");
    }
}
