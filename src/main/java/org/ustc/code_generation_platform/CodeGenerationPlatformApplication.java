package org.ustc.code_generation_platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
public class CodeGenerationPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(CodeGenerationPlatformApplication.class, args);
    }

}
