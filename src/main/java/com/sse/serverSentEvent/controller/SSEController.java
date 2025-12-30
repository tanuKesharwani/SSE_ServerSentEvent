package com.sse.serverSentEvent.controller;

import java.io.IOException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class SSEController {

	@GetMapping(value = "/sse", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	public SseEmitter stream() {

		final SseEmitter emitter = new SseEmitter(0L);
		ScheduledExecutorService heartbeat = Executors.newSingleThreadScheduledExecutor();

		try {
			emitter.send(SseEmitter.event().name("status").data("Progress started"));

			heartbeat.scheduleAtFixedRate(() -> {
				try {
					emitter.send(SseEmitter.event().name("heartbeat").data("keep-alive"));
				} catch (IOException e) {
					heartbeat.shutdown();
					emitter.complete();
				}
			}, 0, 3, TimeUnit.SECONDS);

			emitter.onCompletion(heartbeat::shutdown);
			emitter.onTimeout(heartbeat::shutdown);

		} catch (Exception e) {
			emitter.completeWithError(e);
		}

		return emitter;
	}

}
