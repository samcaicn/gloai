package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryList$1$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic int b;
    final synthetic kotlin.jvm.functions.Function2 c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic String g;
    final synthetic boolean h;
    final synthetic kotlin.jvm.functions.Function1 i;

    MaterialLibraryScreenKt$MaterialLibraryList$1$3(kotlin.jvm.functions.Function1 p1, int p2, kotlin.jvm.functions.Function2 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6, String p7, boolean p8, kotlin.jvm.functions.Function1 p9)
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

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p18, com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p19, androidx.compose.runtime.Composer p20, int p21)
    {
        String v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "$this$items");
        if ((p21 & 112) != 0) {
            v2_2 = p21;
        } else {
            String v2_1;
            if (!p20.changed(p19)) {
                v2_1 = 16;
            } else {
                v2_1 = 32;
            }
            v2_2 = (v2_1 | p21);
        }
        if (((v2_2 & 721) == 144) && (p20.getSkipping())) {
            p20.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1148378323, p21, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryList.<anonymous>.<anonymous> (MaterialLibraryScreen.kt:936)");
            }
            if (p19 != null) {
                boolean v1_11 = p19.m();
                String v2_9 = this.a;
                p20.startReplaceableGroup(511388516);
                boolean v1_13 = (p20.changed(v1_11) | p20.changed(v2_9));
                com.yunke.helper.ui.newMain.material.model.MaterialSource v4_7 = p20.rememberedValue();
                if ((v1_13) || (v4_7 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_7 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1$3$onRowToggle$1$1(v2_9, p19);
                    p20.updateRememberedValue(v4_7);
                }
                p20.endReplaceableGroup();
                int v7_3 = ((kotlin.jvm.functions.Function0) v4_7);
                int v6_11 = this.c;
                String v2_11 = this.d;
                com.yunke.helper.ui.newMain.material.model.MaterialSource v4_10 = this.e;
                int v5_3 = this.f;
                boolean v1_17 = new Object[] {p19.m(), v6_11, v2_11, v4_10, v5_3});
                p20.startReplaceableGroup(-568225417);
                int v9_6 = 0;
                int v10_5 = 0;
                while (v9_6 < 5) {
                    v10_5 |= p20.changed(v1_17[v9_6]);
                    v9_6++;
                }
                boolean v1_18 = p20.rememberedValue();
                if ((v10_5 != 0) || (v1_18 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v1_18 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1$3$onRowAction$1$1(v2_11, p19, v4_10, v5_3, v6_11);
                    p20.updateRememberedValue(v1_18);
                }
                p20.endReplaceableGroup();
                int v5_5 = ((kotlin.jvm.functions.Function1) v1_18);
                boolean v1_21 = androidx.compose.animation.AnimationModifierKt.animateContentSize$default(androidx.compose.ui.Modifier.Companion, 0, 0, 3, 0);
                String v2_14 = this.g;
                com.yunke.helper.ui.newMain.material.model.MaterialChgTag v3_4 = this.h;
                kotlin.jvm.functions.Function1 v11_3 = this.i;
                com.yunke.helper.ui.newMain.material.model.MaterialSource v4_11 = this.b;
                p20.startReplaceableGroup(733328855);
                int v6_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, p20, 0);
                p20.startReplaceableGroup(-1323940314);
                int v9_2 = ((androidx.compose.ui.unit.Density) p20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v10_2 = ((androidx.compose.ui.unit.LayoutDirection) p20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                java.util.List v12_2 = ((androidx.compose.ui.platform.ViewConfiguration) p20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v14_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v15_0 = v14_0.getConstructor();
                boolean v1_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_21);
                if (p20.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p20.startReusableNode();
                if (!p20.getInserting()) {
                    p20.useNode();
                } else {
                    p20.createNode(v15_0);
                }
                p20.disableReusing();
                int v15_1 = androidx.compose.runtime.Updater.constructor-impl(p20);
                androidx.compose.runtime.Updater.set-impl(v15_1, v6_15, v14_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v15_1, v9_2, v14_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v15_1, v10_2, v14_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v15_1, v12_2, v14_0.getSetViewConfiguration());
                p20.enableReusing();
                v1_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p20)), p20, Integer.valueOf(0));
                p20.startReplaceableGroup(2058660585);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p19.m(), v2_14)) {
                    com.yunke.helper.ui.newMain.material.model.MaterialSource v4_0 = v7_3;
                    p20.startReplaceableGroup(129720607);
                    com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt.MaterialSlimRow(p19.t(), p19.o(), p19.l(), p19.r(), 0, v4_0, 0, p20, 0, 80);
                    p20.endReplaceableGroup();
                } else {
                    int v9_5;
                    p20.startReplaceableGroup(129719627);
                    boolean v1_7 = p19.t();
                    String v2_5 = p19.l();
                    int v6_6 = v3_4;
                    com.yunke.helper.ui.newMain.material.model.MaterialChgTag v3_2 = p19.p();
                    int v8_3 = v4_11;
                    com.yunke.helper.ui.newMain.material.model.MaterialSource v4_3 = v7_3;
                    int v7_1 = p19.r();
                    int v10_4 = 1;
                    if ((p19.q() == null) || (v6_6 == 0)) {
                        v9_5 = 0;
                    } else {
                        v9_5 = 1;
                    }
                    if (p19.r() != com.yunke.helper.ui.newMain.material.model.MaterialSource.b) {
                        v10_4 = 0;
                    }
                    com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCard(v1_7, v2_5, v3_2, v4_3, v5_5, 0, v7_1, 1, v9_5, v10_4, v11_3, p19.n(), p20, 12583424, (((v8_3 >> 9) & 14) | 64), 32);
                    p20.endReplaceableGroup();
                }
                p20.endReplaceableGroup();
                p20.endNode();
                p20.endReplaceableGroup();
                p20.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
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
