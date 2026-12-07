package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingGlobalSettingsScreenKt$HostingTasksCard$1$1$1$invoke$$inlined$itemsIndexed$default$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.compose.components.DragReorderState b;
    final synthetic kotlin.jvm.functions.Function1 c;

    public HostingGlobalSettingsScreenKt$HostingTasksCard$1$1$1$invoke$$inlined$itemsIndexed$default$3(java.util.List p1, com.yunke.helper.compose.components.DragReorderState p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((Number) p2).intValue(), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope p7, int p8, androidx.compose.runtime.Composer p9, int p10)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "$this$items");
        if ((p10 & 14) != 0) {
            v0_1 = p10;
        } else {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel v0_6;
            if (!p9.changed(p7)) {
                v0_6 = 2;
            } else {
                v0_6 = 4;
            }
            v0_1 = (v0_6 | p10);
        }
        if ((p10 & 112) == 0) {
            androidx.compose.ui.Modifier$Companion v10_3;
            if (!p9.changed(p8)) {
                v10_3 = 16;
            } else {
                v10_3 = 32;
            }
            v0_1 |= v10_3;
        }
        if (((v0_1 & 731) == 146) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1091073711, v0_1, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:179)");
            }
            com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel v0_4 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel) this.a.get(p8));
            androidx.compose.ui.Modifier$Companion v10_10 = v0_4.g();
            p9.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier$Companion v10_11 = p9.changed(v10_10);
            kotlin.jvm.functions.Function0 v1_3 = p9.rememberedValue();
            if ((v10_11 != null) || (v1_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v1_3 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingTasksCard$1$1$1$2$onRemove$1$1(this.c, v0_4);
                p9.updateRememberedValue(v1_3);
            }
            p9.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$HostingTaskRow(v0_4, ((kotlin.jvm.functions.Function0) v1_3), com.yunke.helper.compose.components.DragReorderKt.dragReorderItem(androidx.compose.ui.Modifier.Companion, p7, this.b, p8), p9, 0, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
