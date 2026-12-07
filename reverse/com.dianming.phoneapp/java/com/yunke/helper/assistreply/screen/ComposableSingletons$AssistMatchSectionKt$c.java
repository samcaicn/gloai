package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistMatchSectionKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$c a;

    static ComposableSingletons$AssistMatchSectionKt$c()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$c.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$c();
        return;
    }

    ComposableSingletons$AssistMatchSectionKt$c()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p11, int p12)
    {
        if (((p12 & 11) == 2) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2128911589, p12, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.lambda-3.<anonymous> (AssistMatchSection.kt:449)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchSection(kotlin.collections.CollectionsKt.listOf(com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow$default("m1", "产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialSource.a, "您好，产品按配置分三档：标准版、旗舰...", 0, 16, 0)), 0, 0, 0, p11, 0, 14);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
