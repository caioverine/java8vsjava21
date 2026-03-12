package com.caiovincius.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Service
public class VirtualThreadService {

    public String demonstrarVirtualThreads() throws InterruptedException {
        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

        long inicio = System.currentTimeMillis();
        int numTasks = 1000;

        for (int i = 0; i < numTasks; i++) {
            executor.submit(() -> {
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        long duracao = System.currentTimeMillis() - inicio;
        return "Executadas %d tasks em %dms".formatted(numTasks, duracao);
    }
}