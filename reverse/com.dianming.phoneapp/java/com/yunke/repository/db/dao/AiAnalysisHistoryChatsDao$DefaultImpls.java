package com.yunke.repository.db.dao;
public final class AiAnalysisHistoryChatsDao$DefaultImpls {

    private static java.util.List convertToAiAnalysisChatsBody(com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao p17, java.util.List p18)
    {
        java.util.Iterator v0_1 = new java.util.LinkedHashMap();
        java.util.ArrayList v1_1 = p18.iterator();
        while (v1_1.hasNext()) {
            com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls$convertToAiAnalysisChatsBody$lambda$3$$inlined$sortedBy$1 v2_9 = v1_1.next();
            java.util.ArrayList v3_7 = ((com.yunke.repository.db.table.AiAnalysisHistoryChatsModel) v2_9).getThirdFriendId();
            com.yunke.repository.model.AiAnalysisChatsBody v4_7 = v0_1.get(v3_7);
            if (v4_7 == null) {
                v4_7 = new java.util.ArrayList();
                v0_1.put(v3_7, v4_7);
            }
            ((java.util.List) v4_7).add(v2_9);
        }
        java.util.ArrayList v1_0 = new java.util.ArrayList(v0_1.size());
        java.util.Iterator v0_3 = v0_1.entrySet().iterator();
        while (v0_3.hasNext()) {
            com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls$convertToAiAnalysisChatsBody$lambda$3$$inlined$sortedBy$1 v2_2 = ((java.util.Map$Entry) v0_3.next());
            v2_2.getKey();
            com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls$convertToAiAnalysisChatsBody$lambda$3$$inlined$sortedBy$1 v2_4 = ((java.util.List) v2_2.getValue());
            java.util.ArrayList v3_2 = ((com.yunke.repository.db.table.AiAnalysisHistoryChatsModel) kotlin.collections.CollectionsKt.first(v2_4));
            String v5 = v3_2.getThirdFriendNickName();
            String v6 = v3_2.getThirdUserId();
            String v7 = v3_2.getThirdUserNickName();
            String v8 = v3_2.getThirdFriendId();
            String v9 = v3_2.getThirdFriendNickName();
            java.util.ArrayList v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_4, 10));
            com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls$convertToAiAnalysisChatsBody$lambda$3$$inlined$sortedBy$1 v2_5 = v2_4.iterator();
            while (v2_5.hasNext()) {
                com.yunke.repository.model.AiAnalysisChatsBody v4_6 = ((com.yunke.repository.db.table.AiAnalysisHistoryChatsModel) v2_5.next());
                v3_4.add(new com.yunke.repository.model.AiAnalysisChatsHistoryBody(v4_6.getRole(), v4_6.getMsgType(), v4_6.getContent(), v4_6.getTime(), v4_6.getId()));
            }
            v1_0.add(new com.yunke.repository.model.AiAnalysisChatsBody(v5, v6, v7, v8, v9, kotlin.collections.CollectionsKt.sortedWith(v3_4, new com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls$convertToAiAnalysisChatsBody$lambda$3$$inlined$sortedBy$1())));
        }
        return v1_0;
    }

    public static java.util.List getAiAnalysisChatsBody(com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        return com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls.convertToAiAnalysisChatsBody(p1, p1.getChatsByUserIdAndType(p2, p3));
    }

    public static java.util.List getAiAnalysisChatsBodyWithLimit(com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao p1, String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        return com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls.convertToAiAnalysisChatsBody(p1, p1.getChatsByUserIdAndTypeWithLimit(p2, p3, p4));
    }

    public static synthetic java.util.List getAiAnalysisChatsBodyWithLimit$default(com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao p0, String p1, String p2, int p3, int p4, Object p5)
    {
        if (p5 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAiAnalysisChatsBodyWithLimit");
        } else {
            if ((p4 & 4) != 0) {
                p3 = 1000;
            }
            return p0.getAiAnalysisChatsBodyWithLimit(p1, p2, p3);
        }
    }
}
