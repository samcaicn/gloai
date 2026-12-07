package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingPlatformSettingScreenKt$PlatformDragList$1$invoke$$inlined$itemsIndexed$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.compose.components.DragReorderState b;
    final synthetic kotlin.jvm.functions.Function1 c;

    public HostingPlatformSettingScreenKt$PlatformDragList$1$invoke$$inlined$itemsIndexed$3(java.util.List p1, com.yunke.helper.compose.components.DragReorderState p2, kotlin.jvm.functions.Function1 p3)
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

    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope p61, int p62, androidx.compose.runtime.Composer p63, int p64)
    {
        androidx.compose.ui.Modifier v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p61, "$this$items");
        if ((p64 & 14) != 0) {
            v3_2 = p64;
        } else {
            androidx.compose.ui.Modifier v3_1;
            if (!p63.changed(p61)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_2 = (p64 | v3_1);
        }
        if ((p64 & 112) == 0) {
            int v4_6;
            if (!p63.changed(p62)) {
                v4_6 = 16;
            } else {
                v4_6 = 32;
            }
            v3_2 |= v4_6;
        }
        if (((v3_2 & 731) == 146) && (p63.getSkipping())) {
            p63.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1091073711, v3_2, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:179)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$PlatformDragList$1$invoke$$inlined$itemsIndexed$3 v11_3 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel) this.a.get(p62));
            androidx.compose.ui.Alignment$Companion v26 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v3_19 = v26.getCenterVertically();
            int v12_1 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier$Companion v16_3 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.compose.theme.AppDimensions v27 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.graphics.painter.Painter v1_14 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(com.yunke.helper.compose.components.DragReorderKt.dragReorderItem(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_1, 0, 1, 0), p61, this.b, p62), v16_3.l0(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.access$getPlatformRowShape$p()), v27.C5(), v27.D5());
            p63.startReplaceableGroup(693286680);
            String v2_38 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_19, p63, 48);
            p63.startReplaceableGroup(-1323940314);
            int v4_21 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_23 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_15 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v28 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v7_12 = v28.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v1_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_14);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v7_12);
            }
            p63.disableReusing();
            int v7_0 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v7_0, v2_38, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_0, v4_21, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_0, v5_23, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_0, v6_15, v28.getSetViewConfiguration());
            p63.enableReusing();
            v1_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p63)), p63, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel v64_1 = v11_3;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231310, p63, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v12_1, v27.s5()), 0, 0, 0, 0, p63, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v12_1, v27.t5()), p63, 6);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v64_1.h(), p63, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v12_1, v27.B5()), 0, 0, 0, 0, p63, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v12_1, v27.u5()), p63, 6);
            int v34 = 6;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel v61_1 = v64_1;
            androidx.compose.ui.Modifier$Companion v30_2 = v12_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v64_1.i(), 0, v16_3.O3(), v27.F5(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p63, 3456, 0, 65522);
            p63.startReplaceableGroup(398246060);
            if (v61_1.g()) {
                int v5_8 = v30_2;
                androidx.compose.ui.Modifier$Companion v16_2 = v5_8;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v5_8, 1065353216, 0, 2, 0), p63, 0);
                String v2_17 = v61_1.j();
                p63.startReplaceableGroup(1157296644);
                String v2_18 = p63.changed(v2_17);
                androidx.compose.ui.Modifier v3_8 = p63.rememberedValue();
                if ((v2_18 != null) || (v3_8 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v3_8 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$PlatformDragList$1$3$1$onSetting$1$1(this.c, v61_1);
                    p63.updateRememberedValue(v3_8);
                }
                p63.endReplaceableGroup();
                androidx.compose.ui.Modifier v3_10 = ((kotlin.jvm.functions.Function0) v3_8);
                String v2_22 = v26.getCenter();
                int v4_11 = v16_2;
                androidx.compose.ui.Modifier v3_12 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v4_11, v27.I5(), 0, 0, 0, 14, 0), v3_10, p63, 6), 0, v27.J5(), 1, 0);
                p63.startReplaceableGroup(733328855);
                String v2_23 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_22, 0, p63, 6);
                p63.startReplaceableGroup(-1323940314);
                int v5_16 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v6_9 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v7_10 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v8_5 = v28.getConstructor();
                androidx.compose.ui.Modifier v3_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_12);
                if (p63.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p63.startReusableNode();
                if (!p63.getInserting()) {
                    p63.useNode();
                } else {
                    p63.createNode(v8_5);
                }
                p63.disableReusing();
                androidx.compose.runtime.Composer v8_6 = androidx.compose.runtime.Updater.constructor-impl(p63);
                androidx.compose.runtime.Updater.set-impl(v8_6, v2_23, v28.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v8_6, v5_16, v28.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v8_6, v6_9, v28.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v8_6, v7_10, v28.getSetViewConfiguration());
                p63.enableReusing();
                v3_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p63)), p63, Integer.valueOf(0));
                p63.startReplaceableGroup(2058660585);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231311, p63, 0), "收发消息设置", androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_11, v27.H5()), v27.G5()), 0, 0, 0, 0, p63, 440, 120);
                p63.endReplaceableGroup();
                p63.endNode();
                p63.endReplaceableGroup();
                p63.endReplaceableGroup();
            }
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            p63.endNode();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
