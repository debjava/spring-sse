package com.ddlab.rnd.controller;

import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class NotificationController {

    @GetMapping("/stream")
    public SseEmitter streamData() {
        SseEmitter emitter = new SseEmitter();
        CompletableFuture.runAsync(() -> sendMessages(emitter));
        return emitter;
    }

    private void sendMessages(SseEmitter emitter) {
        try {
            for (int i = 1; i <= 5; i++) {
                emitter.send("Message Number : " + i);
                Thread.sleep(2000);
            }
            emitter.complete();
        } catch (Exception e) {
            emitter.completeWithError(e);
        }
    }
}