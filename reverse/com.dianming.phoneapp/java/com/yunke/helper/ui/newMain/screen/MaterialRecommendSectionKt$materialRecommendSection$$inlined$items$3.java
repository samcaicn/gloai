package com.yunke.helper.ui.newMain.screen;
public final class MaterialRecommendSectionKt$materialRecommendSection$$inlined$items$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic java.util.List a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function2 c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic String g;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter h;
    final synthetic kotlin.jvm.functions.Function1 i;
    final synthetic kotlin.jvm.functions.Function2 j;
    final synthetic kotlin.jvm.functions.Function1 k;

    public MaterialRecommendSectionKt$materialRecommendSection$$inlined$items$3(java.util.List p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function2 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6, String p7, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function2 p10, kotlin.jvm.functions.Function1 p11)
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
        this.j = p10;
        this.k = p11;
        super(4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((Number) p2).intValue(), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope p19, int p20, androidx.compose.runtime.Composer p21, int p22)
    {
        boolean v1_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "$this$items");
        if ((p22 & 14) != 0) {
            v1_3 = p22;
        } else {
            boolean v1_2;
            if (!p21.changed(p19)) {
                v1_2 = 2;
            } else {
                v1_2 = 4;
            }
            v1_3 = (p22 | v1_2);
        }
        if ((p22 & 112) == 0) {
            kotlin.jvm.functions.Function0 v3_15;
            if (!p21.changed(p20)) {
                v3_15 = 16;
            } else {
                v3_15 = 32;
            }
            v1_3 |= v3_15;
        }
        if (((v1_3 & 731) == 146) && (p21.getSkipping())) {
            p21.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-632812321, v1_3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
            }
            boolean v1_7 = ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) this.a.get(p20));
            p21.startReplaceableGroup(511388516);
            int v2_15 = (p21.changed(v1_7) | p21.changed(this.b));
            kotlin.jvm.functions.Function0 v3_25 = p21.rememberedValue();
            if ((v2_15 != 0) || (v3_25 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_25 = new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$12$onToggle$1$1(this.b, v1_7);
                p21.updateRememberedValue(v3_25);
            }
            p21.endReplaceableGroup();
            int v9_2 = ((kotlin.jvm.functions.Function0) v3_25);
            int v2_20 = new Object[] {v1_7.j(), this.c, this.d, this.e, this.f});
            p21.startReplaceableGroup(-568225417);
            kotlin.jvm.functions.Function0 v3_17 = 0;
            kotlin.jvm.functions.Function1 v4_0 = 0;
            while (v3_17 < 5) {
                v4_0 |= p21.changed(v2_20[v3_17]);
                v3_17++;
            }
            int v2_21 = p21.rememberedValue();
            if ((v4_0 != null) || (v2_21 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v2_21 = new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$12$onRowAction$1$1(this.d, v1_7, this.e, this.f, this.c);
                p21.updateRememberedValue(v2_21);
            }
            p21.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v4_6 = ((kotlin.jvm.functions.Function1) v2_21);
            int v2_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v2_2 = androidx.compose.animation.AnimationModifierKt.animateContentSize$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v2_0.q8(), 0, v2_0.q8(), v2_0.wd(), 2, 0), 0, 0, 3, 0);
            p21.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function0 v3_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, p21, 0);
            p21.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function2 v6_4 = ((androidx.compose.ui.unit.Density) p21.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v7_2 = ((androidx.compose.ui.unit.LayoutDirection) p21.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v11_3 = ((androidx.compose.ui.platform.ViewConfiguration) p21.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v12_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v13_1 = v12_1.getConstructor();
            int v2_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_2);
            if (p21.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p21.startReusableNode();
            if (!p21.getInserting()) {
                p21.useNode();
            } else {
                p21.createNode(v13_1);
            }
            p21.disableReusing();
            androidx.compose.runtime.Composer v13_2 = androidx.compose.runtime.Updater.constructor-impl(p21);
            androidx.compose.runtime.Updater.set-impl(v13_2, v3_4, v12_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_2, v6_4, v12_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_2, v7_2, v12_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_2, v11_3, v12_1.getSetViewConfiguration());
            p21.enableReusing();
            v2_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p21)), p21, Integer.valueOf(0));
            p21.startReplaceableGroup(2058660585);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7.j(), this.g)) {
                kotlin.jvm.functions.Function0 v3_13 = v9_2;
                p21.startReplaceableGroup(-2038921991);
                com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.access$MaterialRecommendRow(v1_7, 0, v3_13, p21, 48);
                p21.endReplaceableGroup();
            } else {
                int v2_12;
                p21.startReplaceableGroup(-2038922425);
                if (this.h != com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.d) {
                    v2_12 = 0;
                } else {
                    v2_12 = 1;
                }
                com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.access$RecommendExpandedCard(v1_7, v2_12, v9_2, v4_6, this.i, this.j, this.k, p21, 0);
                p21.endReplaceableGroup();
            }
            p21.endReplaceableGroup();
            p21.endNode();
            p21.endReplaceableGroup();
            p21.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
