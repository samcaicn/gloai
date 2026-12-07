package com.yunke.helper.ui.wxWindows.scriptLibrary.adapter;
final class ScriptLibraryAdapter$convert$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.common.net.entity.ScriptLibraryEntity a;

    ScriptLibraryAdapter$convert$2$1(com.yunke.common.net.entity.ScriptLibraryEntity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-723002399, p5, -1, "com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter.convert.<anonymous>.<anonymous> (ScriptLibraryAdapter.kt:91)");
            }
            java.util.Iterator v5_2 = this.a.getKeywords();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "item.keywords");
            java.util.Iterator v5_3 = v5_2.iterator();
            while (v5_3.hasNext()) {
                String v0_5 = ((String) v5_3.next());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "keyword");
                com.yunke.helper.compose.components.ScriptLibraryKeyWordsItemKt.ScriptLibraryKeyWordsItem(v0_5, p4, 0);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
