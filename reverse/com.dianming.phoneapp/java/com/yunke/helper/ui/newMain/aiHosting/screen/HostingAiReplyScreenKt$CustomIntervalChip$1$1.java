package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingAiReplyScreenKt$CustomIntervalChip$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;

    HostingAiReplyScreenKt$CustomIntervalChip$1$1(String p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((kotlin.jvm.functions.Function2) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(kotlin.jvm.functions.Function2 p39, androidx.compose.runtime.Composer p40, int p41)
    {
        Integer v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "innerField");
        if ((p41 & 14) != 0) {
            v2_1 = p41;
        } else {
            Integer v2_0;
            if (!p40.changedInstance(p39)) {
                v2_0 = 2;
            } else {
                v2_0 = 4;
            }
            v2_1 = (p41 | v2_0);
        }
        if (((v2_1 & 91) == 18) && (p40.getSkipping())) {
            p40.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1437625199, v2_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.CustomIntervalChip.<anonymous>.<anonymous> (HostingAiReplyScreen.kt:558)");
            }
            if (this.a.length() != 0) {
                p40.startReplaceableGroup(1530316754);
                p39.invoke(p40, Integer.valueOf((v2_1 & 14)));
                p40.endReplaceableGroup();
            } else {
                p40.startReplaceableGroup(1530316364);
                androidx.compose.material3.TextKt.Text--4IGK_g("分钟数", 0, com.yunke.helper.compose.theme.AppColors.a.N(), com.yunke.helper.compose.theme.AppDimensions.a.p2(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(long v9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p40, 3462, 0, 65522);
                p40.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
