package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistMatchSectionKt$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$d a;

    static ComposableSingletons$AssistMatchSectionKt$d()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$d.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$d();
        return;
    }

    ComposableSingletons$AssistMatchSectionKt$d()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p24, int p25)
    {
        if (((p25 & 11) == 2) && (p24.getSkipping())) {
            p24.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-641733558, p25, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.lambda-4.<anonymous> (AssistMatchSection.kt:461)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchSection(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel[] {com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel.k(com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow$default("m1", "产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialSource.a, "您好，产品按配置分三档：标准版、旗舰...", 0, 16, 0), 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.listOf(com.yunke.helper.assistreply.screen.AssistMatchSectionKt.access$previewTextMsg("有的，这个面膜试用反馈特别好，您直接点击链接购买，商城满 50 元就有优惠券点击链接直接下单有减免")), 0, 383, 0), com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow$default("m2", "产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialSource.b, "您好，产品按配置分三档：标准版、旗舰...", 0, 16, 0)})), "m1", com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$d$a.a, 0, p24, 432, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
