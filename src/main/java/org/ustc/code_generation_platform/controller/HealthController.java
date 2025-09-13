package org.ustc.code_generation_platform.controller;
/*
 * XXX class
 * this class is for ...
 * created by yk
 * copyright USTC
 * 2025/9/13
 */

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.ustc.code_generation_platform.common.BaseResponse;
import org.ustc.code_generation_platform.common.ResultUtils;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public BaseResponse<String> healthCheck() {
        return ResultUtils.success("ok");
    }
}
