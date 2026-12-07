package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$HostingMsgReplySectionCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic int b;
    final synthetic boolean c;
    final synthetic String d;
    final synthetic String e;

    HostingMsgReplySheetKt$HostingMsgReplySectionCard$1(kotlin.jvm.functions.Function2 p1, int p2, boolean p3, String p4, String p5)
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

    public final void invoke(androidx.compose.runtime.Composer p67, int p68)
    {
        if (((p68 & 11) == 2) && (p67.getSkipping())) {
            p67.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(150685371, p68, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySectionCard.<anonymous> (HostingMsgReplySheet.kt:253)");
            }
            float v2_0 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v3_18 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_0, 0, 1, 0), v26.b3(), v26.c3(), v26.b3(), v26.a3());
            androidx.compose.ui.Modifier v4_6 = this.a;
            long v5_7 = this.b;
            int v6_3 = this.c;
            int v7_6 = this.d;
            int v8_4 = this.e;
            p67.startReplaceableGroup(-483455358);
            int v9_13 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v11_7 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function2 v10_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v9_13.getTop(), v11_7.getStart(), p67, 0);
            p67.startReplaceableGroup(-1323940314);
            long v14_10 = ((androidx.compose.ui.unit.Density) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier$Companion v15_3 = ((androidx.compose.ui.unit.LayoutDirection) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_9 = ((androidx.compose.ui.platform.ViewConfiguration) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_10 = v16_5.getConstructor();
            long v3_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_18);
            if (p67.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p67.startReusableNode();
            if (!p67.getInserting()) {
                p67.useNode();
            } else {
                p67.createNode(v12_10);
            }
            p67.disableReusing();
            int v12_11 = androidx.compose.runtime.Updater.constructor-impl(p67);
            androidx.compose.runtime.Updater.set-impl(v12_11, v10_14, v16_5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_11, v14_10, v16_5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_11, v15_3, v16_5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_11, v13_9, v16_5.getSetViewConfiguration());
            p67.enableReusing();
            v3_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p67)), p67, Integer.valueOf(0));
            p67.startReplaceableGroup(2058660585);
            long v3_0 = v11_7.getBottom();
            p67.startReplaceableGroup(693286680);
            long v3_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v9_13.getStart(), v3_0, p67, 48);
            p67.startReplaceableGroup(-1323940314);
            int v9_4 = ((androidx.compose.ui.unit.Density) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function2 v10_5 = ((androidx.compose.ui.unit.LayoutDirection) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = v16_5.getConstructor();
            int v13_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_0);
            if (p67.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p67.startReusableNode();
            if (!p67.getInserting()) {
                p67.useNode();
            } else {
                p67.createNode(v12_0);
            }
            int v28_0;
            boolean v0_5;
            androidx.compose.ui.text.font.FontWeight v30_0;
            long v27_0;
            int v29_0;
            kotlin.jvm.functions.Function2 v31_0;
            p67.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(p67);
            androidx.compose.runtime.Updater.set-impl(v12_1, v3_1, v16_5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_4, v16_5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v10_5, v16_5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v11_2, v16_5.getSetViewConfiguration());
            p67.enableReusing();
            v13_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p67)), p67, Integer.valueOf(0));
            p67.startReplaceableGroup(2058660585);
            p67.startReplaceableGroup(-484005680);
            if (v6_3 == 0) {
                v0_5 = 0;
                v28_0 = v2_0;
                v31_0 = v4_6;
                v27_0 = v5_7;
                v29_0 = v7_6;
                v30_0 = v8_4;
            } else {
                int v9_6 = com.yunke.helper.compose.theme.AppColors.a.h();
                boolean v0_7 = v5_7;
                long v5_1 = v26.f3();
                long v3_11 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
                androidx.compose.ui.text.TextStyle v21_0 = new androidx.compose.ui.text.TextStyle;
                v21_0(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
                v28_0 = v2_0;
                v27_0 = v0_7;
                v0_5 = 0;
                v30_0 = v8_4;
                v29_0 = v7_6;
                v31_0 = v4_6;
                androidx.compose.material3.TextKt.Text--4IGK_g("*", 0, v9_6, v5_1, 0, v3_11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, p67, 200070, 0, 65490);
            }
            p67.endReplaceableGroup();
            boolean v0_8 = v28_0;
            androidx.compose.material3.TextKt.Text--4IGK_g(v29_0, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v28_0, v26.i3(), 0, 0, 0, 14, 0), 0, v26.f3(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$getMsgReplySectionTitleBrush$p(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v0_5), 0, 0, 0, 0, 32505854, 0), p67, ((v27_0 & 14) | 199728), 0, 65492);
            androidx.compose.runtime.Composer v1_4 = p67;
            p67.startReplaceableGroup(567502237);
            if (v30_0 != null) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_8, v26.g3()), p67, 6);
                androidx.compose.material3.TextKt.Text--4IGK_g(v30_0, 0, com.yunke.helper.compose.theme.AppColors.a.W(), v26.e3(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p67, (((v27_0 >> 3) & 14) | 3456), 0, 65522);
                v1_4 = p67;
            }
            v1_4.endReplaceableGroup();
            v1_4.endReplaceableGroup();
            v1_4.endNode();
            v1_4.endReplaceableGroup();
            v1_4.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_8, v26.h3()), v1_4, 6);
            v31_0.invoke(v1_4, Integer.valueOf(((v27_0 >> 9) & 14)));
            v1_4.endReplaceableGroup();
            v1_4.endNode();
            v1_4.endReplaceableGroup();
            v1_4.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
