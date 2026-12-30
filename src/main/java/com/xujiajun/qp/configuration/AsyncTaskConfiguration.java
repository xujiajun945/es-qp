package com.xujiajun.qp.configuration;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;

import java.util.concurrent.Executor;

@Slf4j
@Configuration
public class AsyncTaskConfiguration implements AsyncConfigurer {

    @Override
    public @Nullable Executor getAsyncExecutor() {
        return AsyncUtils.getExecutor();
    }

    @PreDestroy
    public void shutdown() {
        log.info("清理异步任务线程池资源。。。。。。");
        AsyncUtils.getExecutor().shutdown();
    }
}
