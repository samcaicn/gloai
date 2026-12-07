package com.yunke.repository.db.dao;
public final class AiAnalysisHistoryChatsDao$DefaultImpls$convertToAiAnalysisChatsBody$lambda$3$$inlined$sortedBy$1 implements java.util.Comparator {

    public AiAnalysisHistoryChatsDao$DefaultImpls$convertToAiAnalysisChatsBody$lambda$3$$inlined$sortedBy$1()
    {
        return;
    }

    public final int compare(Object p3, Object p4)
    {
        return kotlin.comparisons.ComparisonsKt.compareValues(Long.valueOf(((com.yunke.repository.model.AiAnalysisChatsHistoryBody) p3).getSendTime()), Long.valueOf(((com.yunke.repository.model.AiAnalysisChatsHistoryBody) p4).getSendTime()));
    }
}
