package com.yunke.helper.ui.newMain.material.components;
public final class MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$invoke$$inlined$items$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic java.util.List a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    public MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$invoke$$inlined$items$3(java.util.List p1, kotlin.jvm.functions.Function1 p2, int p3)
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

    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope p3, int p4, androidx.compose.runtime.Composer p5, int p6)
    {
        boolean v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$items");
        if ((p6 & 14) != 0) {
            v3_1 = p6;
        } else {
            boolean v3_7;
            if (!p5.changed(p3)) {
                v3_7 = 2;
            } else {
                v3_7 = 4;
            }
            v3_1 = (v3_7 | p6);
        }
        if ((p6 & 112) == 0) {
            kotlin.jvm.functions.Function0 v6_3;
            if (!p5.changed(p4)) {
                v6_3 = 16;
            } else {
                v6_3 = 32;
            }
            v3_1 |= v6_3;
        }
        if (((v3_1 & 731) == 146) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-632812321, v3_1, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
            }
            boolean v3_4 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) this.a.get(p4));
            p5.startReplaceableGroup(511388516);
            int v4_4 = (p5.changed(this.b) | p5.changed(v3_4));
            kotlin.jvm.functions.Function0 v6_9 = p5.rememberedValue();
            if ((v4_4 != 0) || (v6_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_9 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$3$onClick$1$1(this.b, v3_4);
                p5.updateRememberedValue(v6_9);
            }
            p5.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt.access$GroupPickRow(v3_4, ((kotlin.jvm.functions.Function0) v6_9), p5, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
