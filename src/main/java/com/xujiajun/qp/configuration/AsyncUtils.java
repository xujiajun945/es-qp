package com.xujiajun.qp.configuration;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

@Slf4j
public class AsyncUtils {

    private AsyncUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    private static final ThreadPoolExecutor EXECUTOR;

    static {
        EXECUTOR = new ThreadPoolExecutor(
                20,
                100,
                60L,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(100),
                new ThreadFactory() {

                    private final AtomicInteger count = new AtomicInteger(0);

                    @Override
                    public Thread newThread(Runnable r) {
                        Thread thread = new Thread(r);
                        thread.setName("async-thread-" + count.getAndIncrement());
                        thread.setDaemon(false);
                        thread.setUncaughtExceptionHandler((t, e) -> log.error("线程 {} 发生异常", t.getName(), e));
                        return thread;
                    }
                },
                (r, executor) -> log.info("线程池任务已满，非核心线程数已满！！任务被拒绝")
        );
    }

    protected static ThreadPoolExecutor getExecutor() {
        return EXECUTOR;
    }

    public static void execute(Runnable task) {
        EXECUTOR.execute(task);
    }

    public static void execute(Runnable task, Consumer<Throwable> fallback) {
        try {
            task.run();
        } catch (Exception e) {
            fallback.accept(e);
        }
    }

}
