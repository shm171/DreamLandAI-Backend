package org.shm171.dreamlandai.entity.custom;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageMetaData {
    private String provider;//模型提供商
    private String responseId;//上游API返回响应的唯一标识
    private String model;//使用的模型
    private Long inputTokens;
    private Long outputTokens;
    private Long totalTokens;

    private String finishReason;//结束的原因：stop,length,tool_call,content_filter
    private String reasonContent;//上游公开返回的推理文本，与最终回答正文分开存储
    private Long durations;//返回的耗时（后端自己统计）
}
