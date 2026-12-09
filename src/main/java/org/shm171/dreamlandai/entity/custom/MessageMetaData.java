package org.shm171.dreamlandai.entity.custom;

public record MessageMetaData (
    String provider,//模型提供商
    String responseId,//上游API返回响应的唯一标识
    String model,//使用的模型
    Long inputTokens,
    Long outputTokens,
    Long totalTokens,

    String finishReason,
    //结束的原因：stop,length,tool_call,content_filter
    String reasonContent,
    //上游公开返回的推理文本，与最终回答正文分开存储
    Long durations
    //返回的耗时（后端自己统计）
){}
