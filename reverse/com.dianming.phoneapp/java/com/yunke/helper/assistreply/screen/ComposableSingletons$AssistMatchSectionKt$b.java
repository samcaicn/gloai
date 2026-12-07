package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistMatchSectionKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$b a;

    static ComposableSingletons$AssistMatchSectionKt$b()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$b.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$b();
        return;
    }

    ComposableSingletons$AssistMatchSectionKt$b()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p14, int p15)
    {
        if (((p15 & 11) == 2) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(197928699, p15, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.lambda-2.<anonymous> (AssistMatchSection.kt:432)");
            }
            java.util.Iterator v15_2 = new kotlin.ranges.IntRange(1, 8);
            java.util.ArrayList v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v15_2, 10));
            java.util.Iterator v15_3 = v15_2.iterator();
            while (v15_3.hasNext()) {
                com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v0_11;
                com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v0_9 = ((kotlin.collections.IntIterator) v15_3).nextInt();
                int v4_2 = new StringBuilder();
                v4_2.append("m");
                v4_2.append(v0_9);
                int v6_1 = v4_2.toString();
                if ((v0_9 % 2) != 1) {
                    v0_11 = com.yunke.helper.ui.newMain.material.model.MaterialSource.b;
                } else {
                    v0_11 = com.yunke.helper.ui.newMain.material.model.MaterialSource.a;
                }
                v3_2.add(com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow$default(v6_1, "产品功能演示话术", v0_11, "您好，产品按配置分三档：标准版、旗舰...", 0, 16, 0));
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchSection(v3_2, 0, 0, 0, p14, 8, 14);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
