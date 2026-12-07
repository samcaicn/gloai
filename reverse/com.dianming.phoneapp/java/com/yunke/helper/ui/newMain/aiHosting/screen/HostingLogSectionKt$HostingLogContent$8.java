package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogContent$8 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel a;

    HostingLogSectionKt$HostingLogContent$8(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1)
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

    public final void invoke(androidx.compose.runtime.Composer p32, int p33)
    {
        int v8_0 = p32;
        if (((p33 & 11) == 2) && (p32.getSkipping())) {
            p32.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1813226181, p33, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogContent.<anonymous> (HostingLogSection.kt:902)");
            }
            String v1_13 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$8 v11_0 = this.a;
            p32.startReplaceableGroup(693286680);
            int v13_1 = androidx.compose.ui.Modifier.Companion;
            String v1_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v1_13, p32, 48);
            p32.startReplaceableGroup(-1323940314);
            int v2_31 = ((androidx.compose.ui.unit.Density) p32.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v3_19 = ((androidx.compose.ui.unit.LayoutDirection) p32.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v4_14 = ((androidx.compose.ui.platform.ViewConfiguration) p32.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v5_13 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v6_5 = v5_13.getConstructor();
            int v7_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_1);
            if (p32.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p32.startReusableNode();
            if (!p32.getInserting()) {
                p32.useNode();
            } else {
                p32.createNode(v6_5);
            }
            int v28;
            boolean v0_1;
            p32.disableReusing();
            int v6_6 = androidx.compose.runtime.Updater.constructor-impl(p32);
            androidx.compose.runtime.Updater.set-impl(v6_6, v1_16, v5_13.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_6, v2_31, v5_13.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_6, v3_19, v5_13.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_6, v4_14, v5_13.getSetViewConfiguration());
            p32.enableReusing();
            v7_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p32)), p32, Integer.valueOf(0));
            p32.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231295, p32, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 20))), 0, 0, 0, 0, p32, 440, 120);
            p32.startReplaceableGroup(-1271143875);
            if ((v11_0.R() != com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.e) || (v11_0.N().length() <= 0)) {
                v0_1 = v13_1;
                v28 = 0;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), p32, 6);
                float v27 = -1323940314;
                v28 = 0;
                v0_1 = v13_1;
                androidx.compose.material.TextKt.Text--4IGK_g(v11_0.N(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$getLogInfoMediumBlackStyle$p(), p32, 0, 1572864, 65534);
                v8_0 = p32;
            }
            v8_0.endReplaceableGroup();
            v8_0.endReplaceableGroup();
            v8_0.endNode();
            v8_0.endReplaceableGroup();
            v8_0.endReplaceableGroup();
            String v1_11 = ((float) 4);
            int v2_6 = 6;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v8_0, 6);
            v8_0.startReplaceableGroup(-1271143440);
            java.util.Iterator v26_1 = this.a.S().iterator();
            while (v26_1.hasNext()) {
                float v27_1 = v1_11;
                boolean v0_19 = v2_6;
                androidx.compose.material.TextKt.Text--4IGK_g(((String) v26_1.next()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$getLogInfoRowTextStyle$p(), p32, 0, 1572864, 65534);
                v2_6 = v0_19;
                v8_0 = p32;
                v1_11 = v27_1;
            }
            float v27_0 = v1_11;
            boolean v0_5 = v2_6;
            v8_0.endReplaceableGroup();
            String v1_14 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_14, androidx.compose.ui.unit.Dp.constructor-impl(v27_0)), v8_0, v0_5);
            boolean v0_7 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getEnd();
            int v2_10 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            long v3_7 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_14, 0, 1, 0);
            int v12_1 = this.a;
            v8_0.startReplaceableGroup(693286680);
            boolean v0_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_7, v2_10, v8_0, 54);
            v8_0.startReplaceableGroup(-1323940314);
            int v2_14 = ((androidx.compose.ui.unit.Density) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_8 = ((androidx.compose.ui.unit.LayoutDirection) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v5_7 = ((androidx.compose.ui.platform.ViewConfiguration) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v7_4 = v6_2.getConstructor();
            long v3_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_7);
            if (v8_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_0.startReusableNode();
            if (!v8_0.getInserting()) {
                v8_0.useNode();
            } else {
                v8_0.createNode(v7_4);
            }
            boolean v0_17;
            v8_0.disableReusing();
            int v7_5 = androidx.compose.runtime.Updater.constructor-impl(v8_0);
            androidx.compose.runtime.Updater.set-impl(v7_5, v0_8, v6_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_5, v2_14, v6_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_5, v4_8, v6_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_5, v5_7, v6_2.getSetViewConfiguration());
            v8_0.enableReusing();
            v3_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_0)), v8_0, Integer.valueOf(v28));
            v8_0.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231284, v8_0, v28), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v1_14, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), 0, 11, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, v8_0, 440, 120);
            if (v12_1.R() != com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.e) {
                v0_17 = "已发送唤醒消息";
            } else {
                v0_17 = "已发送打招呼消息";
            }
            androidx.compose.material.TextKt.Text--4IGK_g(v0_17, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$getLogSentTextStyle$p(), p32, 0, 1572864, 65534);
            p32.endReplaceableGroup();
            p32.endNode();
            p32.endReplaceableGroup();
            p32.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
