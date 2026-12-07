package com.yunke.live.model.response;
public final class ChatResponseKt {

    public static final String extractAssistantText(com.yunke.live.model.response.ChatResponseData p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "<this>");
        String v11_4 = p11.getOutput();
        if (v11_4 != null) {
            String v11_6 = kotlin.collections.CollectionsKt___CollectionsKt.R(v11_4);
            if (v11_6 != null) {
                String v11_1 = kotlin.sequences.SequencesKt___SequencesKt.m(v11_6, com.yunke.live.model.response.ChatResponseKt$extractAssistantText$1.INSTANCE);
                if (v11_1 != null) {
                    String v11_2 = kotlin.sequences.SequencesKt___SequencesKt.q(v11_1, com.yunke.live.model.response.ChatResponseKt$extractAssistantText$2.INSTANCE);
                    if (v11_2 != null) {
                        String v11_3 = kotlin.sequences.SequencesKt___SequencesKt.m(v11_2, com.yunke.live.model.response.ChatResponseKt$extractAssistantText$3.INSTANCE);
                        if (v11_3 != null) {
                            kotlin.sequences.h v2 = kotlin.sequences.SequencesKt___SequencesKt.x(v11_3, com.yunke.live.model.response.ChatResponseKt$extractAssistantText$4.INSTANCE);
                            if (v2 != null) {
                                String v11_5 = kotlin.sequences.SequencesKt___SequencesKt.u(v2, "", 0, 0, 0, 0, 0, 62, 0);
                                if ((v11_5 != null) && (v11_5.length() > 0)) {
                                    return v11_5;
                                }
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }
}
