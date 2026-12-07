package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogContent$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel a;
    final synthetic String b;

    HostingLogSectionKt$HostingLogContent$4(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p27, int p28)
    {
        if (((p28 & 11) == 2) && (p27.getSkipping())) {
            p27.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-961090520, p28, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogContent.<anonymous> (HostingLogSection.kt:675)");
            }
            if (this.a.V().length() <= 0) {
                p27.startReplaceableGroup(-1271153830);
                androidx.compose.material.TextKt.Text--4IGK_g(this.b, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$getLogInfoRowTextStyle$p(), p27, 0, 1572864, 65534);
                p27.endReplaceableGroup();
            } else {
                p27.startReplaceableGroup(-1271155238);
                java.util.List v1_33 = androidx.compose.ui.Alignment.Companion.getTop();
                int v12_1 = this.b;
                p27.startReplaceableGroup(693286680);
                int v13_1 = androidx.compose.ui.Modifier.Companion;
                java.util.List v1_34 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v1_33, p27, 48);
                p27.startReplaceableGroup(-1323940314);
                java.util.List v2_18 = ((androidx.compose.ui.unit.Density) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v3_13 = ((androidx.compose.ui.unit.LayoutDirection) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v4_11 = ((androidx.compose.ui.platform.ViewConfiguration) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v5_7 = androidx.compose.ui.node.ComposeUiNode.Companion;
                String v6_4 = v5_7.getConstructor();
                String v7_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_1);
                if (p27.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p27.startReusableNode();
                if (!p27.getInserting()) {
                    p27.useNode();
                } else {
                    p27.createNode(v6_4);
                }
                p27.disableReusing();
                String v6_5 = androidx.compose.runtime.Updater.constructor-impl(p27);
                androidx.compose.runtime.Updater.set-impl(v6_5, v1_34, v5_7.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v6_5, v2_18, v5_7.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v6_5, v3_13, v5_7.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v6_5, v4_11, v5_7.getSetViewConfiguration());
                p27.enableReusing();
                v7_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p27)), p27, Integer.valueOf(0));
                p27.startReplaceableGroup(2058660585);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231292, p27, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v13_1, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3)), 0, 0, 13, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, p27, 440, 120);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), p27, 6);
                p27.startReplaceableGroup(1157296644);
                java.util.List v1_13 = p27.changed(v12_1);
                java.util.List v2_5 = p27.rememberedValue();
                if ((v1_13 != null) || (v2_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    java.util.List v1_20;
                    java.util.List v2_6 = v12_1;
                    java.util.List v1_17 = kotlin.text.StringsKt.indexOf$default(v2_6, "：", 0, 0, 6, 0);
                    if (v1_17 < null) {
                        v1_20 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v2_6, 0, 2, 0));
                    } else {
                        java.util.List v1_21 = (v1_17 + 1);
                        String v6_3 = v2_6.substring(0, v1_21);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "this as java.lang.String…ing(startIndex, endIndex)");
                        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v4_8 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v6_3, 1);
                        java.util.List v1_24 = v2_6.substring(v1_21);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_24, "this as java.lang.String).substring(startIndex)");
                        v1_20 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan[] {v4_8, new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v1_24, 0, 2, 0)}));
                    }
                    v2_5 = v1_20;
                    p27.updateRememberedValue(v2_5);
                }
                p27.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$HostingLogTitleText(((java.util.List) v2_5), com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$getMsgTitleTextStyle$p(), p27, 56, 0);
                p27.endReplaceableGroup();
                p27.endNode();
                p27.endReplaceableGroup();
                p27.endReplaceableGroup();
                p27.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
