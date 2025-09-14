package org.ustc.code_generation_platform;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
@MapperScan("org.ustc.code_generation_platform.mapper")
public class CodeGenerationPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(CodeGenerationPlatformApplication.class, args);
    }
}
