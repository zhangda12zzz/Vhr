package org.javaboy.vhr;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication      //配置、组件扫描、自动配置
@EnableCaching      //开启缓存
@MapperScan(basePackages = "org.javaboy.vhr.mapper")   //mybatis,扫描mapper接口
@EnableScheduling    //开启定时任务
public class VhrApplication {

    public static void main(String[] args) {
        SpringApplication.run(VhrApplication.class, args);
    }

}