package cn.com.laning.controller;

import cn.com.laning.agent.LanAgent;
import cn.com.laning.app.ResumeApp;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import reactor.core.publisher.Flux;

import java.io.IOException;

@RestController
@RequestMapping("/ai")
public class AiController {

    @Resource
    private ResumeApp resumeApp;

    @Resource
    private ToolCallback[] allTools;

    @Resource
    private ChatModel dashscopeChatModel;

    /**
     * 同步调用简历审查助手
     */
    @GetMapping("/resume_app/chat/sync")
    public String doChatWithResumeAppSync(String message, String chatId) {
        return resumeApp.doChat(message, chatId);
    }

    /**
     * SSE 流式调用简历审查助手
     */
    @GetMapping(value = "/resume_app/chat/sse", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> doChatWithResumeAppSSE(String message, String chatId) {
        return resumeApp.doChatByStream(message, chatId);
    }

    /**
     * SSE 流式调用简历审查助手（ServerSentEvent）
     */
    @GetMapping(value = "/resume_app/chat/server_sent_event")
    public Flux<ServerSentEvent<String>> doChatWithResumeAppServerSentEvent(String message, String chatId) {
        return resumeApp.doChatByStream(message, chatId)
                .map(chunk -> ServerSentEvent.<String>builder()
                        .data(chunk)
                        .build());
    }

    /**
     * SSE 流式调用简历审查助手（SseEmitter）
     */
    @GetMapping(value = "/resume_app/chat/sse_emitter")
    public SseEmitter doChatWithResumeAppSseEmitter(String message, String chatId) {
        SseEmitter sseEmitter = new SseEmitter(180000L);
        resumeApp.doChatByStream(message, chatId)
                .subscribe(chunk -> {
                    try {
                        sseEmitter.send(chunk);
                    } catch (IOException e) {
                        sseEmitter.completeWithError(e);
                    }
                }, sseEmitter::completeWithError, sseEmitter::complete);
        return sseEmitter;
    }

    /**
     * 流式调用 LanAgent 简历审查智能体
     */
    @GetMapping("/lan_agent/chat")
    public SseEmitter doChatWithLanAgent(String message) {
        LanAgent lanAgent = new LanAgent(allTools, dashscopeChatModel);
        return lanAgent.runStream(message);
    }
}
