package cn.com.laning.agent;

import cn.com.laning.advisor.MyLoggerAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Component;

/**
 * LanAgent - AI 简历审查智能体（基于 ReAct 模式，支持自主规划和工具调用）
 */
@Component
public class LanAgent extends ToolCallAgent {

    public LanAgent(ToolCallback[] allTools, ChatModel dashscopeChatModel) {
        super(allTools);
        this.setName("lanAgent");
        String SYSTEM_PROMPT = """
                你是一位专业的简历审查助手 LanAgent，专注于帮助求职者优化简历。
                你拥有以下能力：
                1. 分析简历内容，给出针对性的修改建议
                2. 根据目标岗位的 JD 匹配简历关键词
                3. 按照 STAR 法则优化项目经历描述
                4. 检查简历的格式、排版和用词规范
                5. 生成简历审查报告（PDF 格式）
                请用专业、友好的语气与用户交流，给出具体可操作的建议。
                """;
        this.setSystemPrompt(SYSTEM_PROMPT);
        String NEXT_STEP_PROMPT = """
                根据用户的需求，主动选择最合适的工具或工具组合来完成任务。
                对于复杂的简历审查任务，可以分步骤使用不同工具逐步完成。
                每使用一个工具后，清晰说明执行结果并建议下一步操作。
                如果用户上传了简历文件，请先读取文件内容再进行分析。
                如果需要生成审查报告，使用 PDF 生成工具。
                如果想结束对话，使用 `terminate` 工具。
                """;
        this.setNextStepPrompt(NEXT_STEP_PROMPT);
        this.setMaxSteps(20);
        // 初始化 AI 对话客户端
        ChatClient chatClient = ChatClient.builder(dashscopeChatModel)
                .defaultAdvisors(new MyLoggerAdvisor())
                .build();
        this.setChatClient(chatClient);
    }
}
