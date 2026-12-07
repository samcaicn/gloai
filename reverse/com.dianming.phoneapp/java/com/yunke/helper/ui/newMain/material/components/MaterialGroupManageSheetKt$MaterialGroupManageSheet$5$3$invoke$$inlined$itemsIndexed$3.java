package com.yunke.helper.ui.newMain.material.components;
public final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$invoke$$inlined$itemsIndexed$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic java.util.List a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic Integer d;
    final synthetic kotlin.jvm.functions.Function2 e;
    final synthetic int f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function1 h;

    public MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$invoke$$inlined$itemsIndexed$3(java.util.List p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, Integer p4, kotlin.jvm.functions.Function2 p5, int p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        super(4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((Number) p2).intValue(), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope p9, int p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.functions.Function0 v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$items");
        if ((p12 & 14) != 0) {
            v0_1 = p12;
        } else {
            kotlin.jvm.functions.Function0 v0_18;
            if (!p11.changed(p9)) {
                v0_18 = 2;
            } else {
                v0_18 = 4;
            }
            v0_1 = (v0_18 | p12);
        }
        if ((p12 & 112) == 0) {
            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v12_3;
            if (!p11.changed(p10)) {
                v12_3 = 16;
            } else {
                v12_3 = 32;
            }
            v0_1 |= v12_3;
        }
        if (((v0_1 & 731) == 146) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1091073711, v0_1, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:179)");
            }
            kotlin.jvm.functions.Function1 v10_17;
            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v12_10 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) this.a.get(p10));
            if (p10 != com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$1(this.c)) {
                v10_17 = 0;
            } else {
                v10_17 = 1;
            }
            androidx.compose.ui.platform.ViewConfiguration v3_3;
            kotlin.jvm.functions.Function0 v0_16 = androidx.compose.ui.Modifier.Companion;
            if (v10_17 == null) {
                v3_3 = 0;
            } else {
                v3_3 = 1065353216;
            }
            androidx.compose.ui.platform.ViewConfiguration v3_4 = androidx.compose.ui.ZIndexModifierKt.zIndex(v0_16, v3_3);
            androidx.compose.ui.node.ComposeUiNode$Companion v4_1 = Boolean.valueOf(v10_17);
            p11.startReplaceableGroup(511388516);
            androidx.compose.ui.node.ComposeUiNode$Companion v4_3 = (p11.changed(v4_1) | p11.changed(this.b));
            androidx.compose.runtime.Composer v6_4 = p11.rememberedValue();
            if ((v4_3 != null) || (v6_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_4 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$1$1(v10_17, this.b);
                p11.updateRememberedValue(v6_4);
            }
            p11.endReplaceableGroup();
            androidx.compose.ui.platform.ViewConfiguration v3_5 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(v3_4, ((kotlin.jvm.functions.Function1) v6_4));
            if (v10_17 == null) {
                v0_16 = androidx.compose.foundation.lazy.LazyItemScope.animateItemPlacement$default(p9, v0_16, 0, 1, 0);
            }
            boolean v9_30 = v3_5.then(v0_16);
            p11.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function1 v10_22 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, p11, 0);
            p11.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v0_22 = ((androidx.compose.ui.unit.Density) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v1_1 = ((androidx.compose.ui.unit.LayoutDirection) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v3_2 = ((androidx.compose.ui.platform.ViewConfiguration) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v4_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v6_0 = v4_0.getConstructor();
            boolean v9_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_30);
            if (p11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p11.startReusableNode();
            if (!p11.getInserting()) {
                p11.useNode();
            } else {
                p11.createNode(v6_0);
            }
            p11.disableReusing();
            androidx.compose.runtime.Composer v6_1 = androidx.compose.runtime.Updater.constructor-impl(p11);
            androidx.compose.runtime.Updater.set-impl(v6_1, v10_22, v4_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v0_22, v4_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v1_1, v4_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v3_2, v4_0.getSetViewConfiguration());
            p11.enableReusing();
            v9_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p11)), p11, Integer.valueOf(0));
            p11.startReplaceableGroup(2058660585);
            boolean v9_3 = v12_10.g();
            kotlin.jvm.functions.Function1 v10_6 = this.d;
            if ((v10_6 == null) || (v9_3 != v10_6.intValue())) {
                p11.startReplaceableGroup(1051831690);
                boolean v9_18 = Integer.valueOf(v12_10.g());
                p11.startReplaceableGroup(511388516);
                boolean v9_20 = (p11.changed(v9_18) | p11.changed(this.h));
                kotlin.jvm.functions.Function1 v10_14 = p11.rememberedValue();
                if ((v9_20) || (v10_14 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v10_14 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$2$3$1(this.h, v12_10);
                    p11.updateRememberedValue(v10_14);
                }
                p11.endReplaceableGroup();
                kotlin.jvm.functions.Function1 v10_16 = ((kotlin.jvm.functions.Function0) v10_14);
                p11.startReplaceableGroup(511388516);
                boolean v9_25 = (p11.changed(v12_10) | p11.changed(this.g));
                kotlin.jvm.functions.Function0 v0_11 = p11.rememberedValue();
                if ((v9_25) || (v0_11 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v0_11 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$2$4$1(this.g, v12_10);
                    p11.updateRememberedValue(v0_11);
                }
                p11.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupManageRow(v12_10, v10_16, ((kotlin.jvm.functions.Function0) v0_11), p11, 0);
                p11.endReplaceableGroup();
            } else {
                p11.startReplaceableGroup(1051831367);
                p11.startReplaceableGroup(511388516);
                boolean v9_7 = (p11.changed(this.e) | p11.changed(v12_10));
                kotlin.jvm.functions.Function1 v10_9 = p11.rememberedValue();
                if ((v9_7) || (v10_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v10_9 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$2$1$1(this.e, v12_10);
                    p11.updateRememberedValue(v10_9);
                }
                p11.endReplaceableGroup();
                kotlin.jvm.functions.Function1 v10_11 = ((kotlin.jvm.functions.Function1) v10_9);
                p11.startReplaceableGroup(511388516);
                boolean v9_12 = (p11.changed(v12_10) | p11.changed(this.g));
                kotlin.jvm.functions.Function0 v0_5 = p11.rememberedValue();
                if ((v9_12) || (v0_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v0_5 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$2$2$1(this.g, v12_10);
                    p11.updateRememberedValue(v0_5);
                }
                p11.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRenameRow(v12_10, v10_11, ((kotlin.jvm.functions.Function0) v0_5), p11, 0);
                p11.endReplaceableGroup();
            }
            p11.endReplaceableGroup();
            p11.endNode();
            p11.endReplaceableGroup();
            p11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
