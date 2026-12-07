package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialMomentsList$1$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function2 e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic int g;
    final synthetic boolean h;
    final synthetic int i;

    MaterialLibraryScreenKt$MaterialMomentsList$1$3(kotlin.jvm.functions.Function2 p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function1 p6, int p7, boolean p8, int p9)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        super(4);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p12, com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p13, androidx.compose.runtime.Composer p14, int p15)
    {
        boolean v12_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$this$items");
        if ((p15 & 112) != 0) {
            v12_1 = p15;
        } else {
            boolean v12_17;
            if (!p14.changed(p13)) {
                v12_17 = 16;
            } else {
                v12_17 = 32;
            }
            v12_1 = (v12_17 | p15);
        }
        if (((v12_1 & 721) == 144) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-529986059, p15, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialMomentsList.<anonymous>.<anonymous> (MaterialLibraryScreen.kt:1038)");
            }
            if (p13 != 0) {
                com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v0_3 = p13.q();
                if (v0_3 != null) {
                    kotlin.jvm.functions.Function1 v6_0 = this.a;
                    int v2_1 = this.b;
                    int v4_0 = this.c;
                    boolean v5_0 = this.d;
                    boolean v12_13 = new Object[] {p13.m(), v6_0, v2_1, v4_0, v5_0});
                    p14.startReplaceableGroup(-568225417);
                    int v15_2 = 0;
                    kotlin.jvm.functions.Function1 v1_0 = 0;
                    com.yunke.helper.ui.newMain.material.model.MaterialSource v3_0 = 0;
                    while (v1_0 < 5) {
                        v3_0 |= p14.changed(v12_13[v1_0]);
                        v1_0++;
                    }
                    com.yunke.helper.ui.newMain.material.model.MaterialSource v3_1;
                    boolean v12_14 = p14.rememberedValue();
                    if ((v3_0 == null) && (v12_14 != androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v3_1 = p13;
                    } else {
                        v3_1 = p13;
                        kotlin.jvm.functions.Function1 v1_5 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialMomentsList$1$3$onRowAction$1$1(v2_1, p13, v4_0, v5_0, v6_0);
                        p14.updateRememberedValue(v1_5);
                        v12_14 = v1_5;
                    }
                    p14.endReplaceableGroup();
                    kotlin.jvm.functions.Function1 v1_7 = ((kotlin.jvm.functions.Function1) v12_14);
                    boolean v12_16 = this.e;
                    int v13_2 = this.f;
                    p14.startReplaceableGroup(1618982084);
                    int v2_5 = ((p14.changed(v3_1) | p14.changed(v12_16)) | p14.changed(v13_2));
                    int v4_3 = p14.rememberedValue();
                    if ((v2_5 != 0) || (v4_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        if (v0_3.n() == null) {
                            v13_2 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialMomentsList$1$3$onRowMediaClick$1$1(v0_3, v12_16);
                        }
                        p14.updateRememberedValue(v13_2);
                        v4_3 = v13_2;
                    }
                    p14.endReplaceableGroup();
                    kotlin.jvm.functions.Function1 v6_2 = ((kotlin.jvm.functions.Function1) v4_3);
                    boolean v12_18 = v3_1;
                    com.yunke.helper.ui.newMain.material.model.MaterialSource v3_2 = v12_18.r();
                    if (v12_18.r() == com.yunke.helper.ui.newMain.material.model.MaterialSource.b) {
                        v15_2 = 1;
                    }
                    com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialMomentsCard(v0_3, v1_7, 0, v3_2, v15_2, this.h, v6_2, 0, p14, ((this.i << 15) & 458752), 132);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                        return;
                    }
                }
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                    return;
                }
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p2), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
