package com.yunke.helper.ui.wxWindows.scriptLibrary.adapter;
final class ScriptLibraryAdapter$convert$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.common.net.entity.ScriptLibraryEntity a;

    ScriptLibraryAdapter$convert$2(com.yunke.common.net.entity.ScriptLibraryEntity p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p17, int p18)
    {
        if (((p18 & 11) == 2) && (p17.getSkipping())) {
            p17.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(549030348, p18, -1, "com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter.convert.<anonymous> (ScriptLibraryAdapter.kt:84)");
            }
            com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter$convert$2$1 v1_2 = this.a.getKeywords();
            if ((v1_2 != null) && (!v1_2.isEmpty())) {
                com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter$convert$2$1 v1_5 = com.yunke.helper.compose.theme.AppDimensions.a;
                com.google.accompanist.flowlayout.FlowKt.FlowRow-07r0xoM(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, com.google.accompanist.flowlayout.MainAxisAlignment.c, v1_5.rf(), 0, v1_5.rf(), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p17, -723002399, 1, new com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter$convert$2$1(this.a)), p17, 12782982, 82);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
