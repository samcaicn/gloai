package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialMsgActionPopup$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic androidx.compose.foundation.shape.RoundedCornerShape a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function0 e;

    MaterialEditScreenKt$MaterialMsgActionPopup$1(androidx.compose.foundation.shape.RoundedCornerShape p1, kotlin.jvm.functions.Function0 p2, int p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1150626086, p18, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialMsgActionPopup.<anonymous> (MaterialEditScreen.kt:537)");
            }
            boolean v1_16 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            String v2_7 = com.yunke.helper.compose.theme.AppColors.a;
            String v2_11 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), this.a, 0, v2_7.k2(), v2_7.k2(), 4, 0), this.a), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0);
            kotlin.jvm.functions.Function0 v3_5 = this.b;
            int v8_1 = this.c;
            kotlin.jvm.functions.Function0 v9_2 = this.d;
            kotlin.jvm.functions.Function0 v10_2 = this.e;
            p17.startReplaceableGroup(693286680);
            boolean v1_17 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v1_16, p17, 48);
            p17.startReplaceableGroup(-1323940314);
            int v4_10 = ((androidx.compose.ui.unit.Density) p17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_7 = ((androidx.compose.ui.unit.LayoutDirection) p17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_6 = ((androidx.compose.ui.platform.ViewConfiguration) p17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v13_0 = v12_2.getConstructor();
            String v2_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_11);
            if (p17.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p17.startReusableNode();
            if (!p17.getInserting()) {
                p17.useNode();
            } else {
                p17.createNode(v13_0);
            }
            p17.disableReusing();
            androidx.compose.runtime.Composer v13_1 = androidx.compose.runtime.Updater.constructor-impl(p17);
            androidx.compose.runtime.Updater.set-impl(v13_1, v1_17, v12_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v4_10, v12_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v6_7, v12_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v7_6, v12_2.getSetViewConfiguration());
            p17.enableReusing();
            v2_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p17)), p17, Integer.valueOf(0));
            p17.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$PopupActionItem(2131231414, "删除", v3_5, 0, p17, (((v8_1 >> 3) & 896) | 48), 8);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$PopupDivider(p17, 0);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$PopupActionItem(2131231716, "上移", v9_2, 0, p17, (((v8_1 << 3) & 896) | 48), 8);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$PopupDivider(p17, 0);
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$PopupActionItem(2131231716, "下移", v10_2, 1, p17, ((v8_1 & 896) | 3120), 0);
            p17.endReplaceableGroup();
            p17.endNode();
            p17.endReplaceableGroup();
            p17.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
