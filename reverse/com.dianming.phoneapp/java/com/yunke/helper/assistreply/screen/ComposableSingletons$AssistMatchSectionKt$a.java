package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistMatchSectionKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$a a;

    static ComposableSingletons$AssistMatchSectionKt$a()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$a.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$a();
        return;
    }

    ComposableSingletons$AssistMatchSectionKt$a()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1943611136, p12, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.lambda-1.<anonymous> (AssistMatchSection.kt:418)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchSection(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel[] {com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow$default("m1", "产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialSource.a, "您好，产品按配置分三档：标准版、旗舰...", 0, 16, 0), com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow$default("m2", "产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialSource.b, "您好，产品按配置分三档：标准版、旗舰...", 0, 16, 0), com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow$default("m3", "长标题样例：这是一条故意拉长的素材标题验证单行省略", 0, "", 0, 16, 0)})), 0, 0, 0, p11, 0, 14);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
