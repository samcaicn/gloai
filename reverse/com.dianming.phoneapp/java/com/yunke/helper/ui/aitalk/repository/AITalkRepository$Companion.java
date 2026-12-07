package com.yunke.helper.ui.aitalk.repository;
public final class AITalkRepository$Companion {

    private AITalkRepository$Companion()
    {
        return;
    }

    public synthetic AITalkRepository$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic java.util.List a(com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion p0, int p1, int p2)
    {
        return p0.c(p1, p2);
    }

    private final java.util.List c(int p7, int p8)
    {
        java.util.List v7_2 = ((p7 - 1) * p8);
        if (v7_2 < 35) {
            java.util.Iterator v8_3 = kotlin.ranges.RangesKt.until(0, Math.min(p8, (35 - v7_2)));
            java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_3, 10));
            java.util.Iterator v8_1 = v8_3.iterator();
            while (v8_1.hasNext()) {
                String v1_6 = (((kotlin.collections.IntIterator) v8_1).nextInt() + v7_2);
                String v2_2 = ((com.yunke.helper.ui.aitalk.repository.AITalkRepository$Companion$MockTalk) com.yunke.helper.ui.aitalk.repository.AITalkRepository.a().get((v1_6 % com.yunke.helper.ui.aitalk.repository.AITalkRepository.a().size())));
                String v3_4 = new StringBuilder();
                v3_4.append("mock_");
                v3_4.append(v1_6);
                String v3_5 = v3_4.toString();
                String v4_1 = v2_2.h();
                String v1_7 = (v1_6 + 1);
                com.yunke.helper.ui.aitalk.model.AITalkItemUiModel v5_1 = new StringBuilder();
                v5_1.append(v4_1);
                v5_1.append(" ");
                v5_1.append(v1_7);
                v0_1.add(new com.yunke.helper.ui.aitalk.model.AITalkItemUiModel(v3_5, v5_1.toString(), v2_2.f(), v2_2.g()));
            }
            return v0_1;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode b()
    {
        return com.yunke.helper.ui.aitalk.repository.AITalkRepository.b();
    }

    public final void d(com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.ui.aitalk.repository.AITalkRepository.c(p2);
        return;
    }
}
