package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistMatchSectionKt$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$e a;

    static ComposableSingletons$AssistMatchSectionKt$e()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$e.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$e();
        return;
    }

    ComposableSingletons$AssistMatchSectionKt$e()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p18, int p19)
    {
        if (((p19 & 11) == 2) && (p18.getSkipping())) {
            p18.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1500101199, p19, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.lambda-5.<anonymous> (AssistMatchSection.kt:481)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchSection(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel[] {com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel.k(com.yunke.helper.assistreply.screen.AssistMatchSectionKt.access$previewRow("m1", "产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialSource.a, "您好，产品按配置分三档：标准版、旗舰...", kotlin.collections.CollectionsKt.listOf(new String[] {"产品介绍", "报价", "售后政策", "退换货流程"}))), 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.listOf(com.yunke.helper.assistreply.screen.AssistMatchSectionKt.access$previewTextMsg("有的，这个面膜试用反馈特别好，您直接点击链接购买，商城满 50 元就有优惠券点击链接直接下单有减免")), 0, 383, 0), com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow$default("m2", "产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialSource.b, "您好，产品按配置分三档：标准版、旗舰...", 0, 16, 0)})), "m1", com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt$e$a.a, 0, p18, 432, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
