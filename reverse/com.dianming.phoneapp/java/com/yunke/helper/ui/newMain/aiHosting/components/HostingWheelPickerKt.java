package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingWheelPickerKt {
    private static final int WHEEL_REPEAT = 101;

    public static final void HostingWheelPicker(java.util.List p26, int p27, kotlin.jvm.functions.Function1 p28, androidx.compose.ui.Modifier p29, androidx.compose.runtime.Composer p30, int p31, int p32)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "items");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onCenterIndexChanged");
        androidx.compose.runtime.Composer v13 = p30.startRestartGroup(-805445303);
        if ((p32 & 8) == 0) {
            v2_1 = p29;
        } else {
            v2_1 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-805445303, p31, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPicker (HostingWheelPicker.kt:45)");
        }
        com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$4 v0_1 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.ui.Modifier v4_2 = v0_1.W6();
        com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$4 v0_2 = v0_1.Z6();
        int v5_4 = androidx.compose.ui.unit.Dp.constructor-impl((((float) v0_2) * v4_2));
        com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$4 v0_10 = androidx.compose.ui.unit.Dp.constructor-impl((((float) ((v0_2 - 1) / 2)) * v4_2));
        androidx.compose.ui.Alignment$Horizontal v9_9 = p26.size();
        v13.startReplaceableGroup(1157296644);
        int v10_9 = v13.changed(p26);
        int v11_1 = v13.rememberedValue();
        if ((v10_9 != 0) || (v11_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            int v10_12 = (v9_9 * 101);
            v11_1 = new java.util.ArrayList(v10_12);
            int v14_1 = 0;
            while (v14_1 < v10_12) {
                v11_1.add(((String) p26.get((v14_1 % v9_9))));
                v14_1++;
            }
            v13.updateRememberedValue(v11_1);
        }
        v13.endReplaceableGroup();
        int v11_3 = ((java.util.List) v11_1);
        int v10_13 = (v9_9 * 50);
        int v8_2 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState((kotlin.ranges.RangesKt.coerceIn(p27, 0, kotlin.ranges.RangesKt.coerceAtLeast((v9_9 - 1), 0)) + v10_13), 0, v13, 0, 2);
        int v14_6 = androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt.rememberSnapFlingBehavior(v8_2, v13, 0);
        v13.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v7_4 = v13.rememberedValue();
        androidx.compose.ui.Alignment$Companion v16_4 = androidx.compose.runtime.Composer.Companion;
        if (v7_4 == v16_4.getEmpty()) {
            v7_4 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$centerGlobal$2$1(v8_2));
            v13.updateRememberedValue(v7_4);
        }
        v13.endReplaceableGroup();
        androidx.compose.runtime.ScopeUpdateScope v7_7 = ((androidx.compose.runtime.State) v7_4);
        java.util.List v1_26 = Integer.valueOf(v9_9);
        v13.startReplaceableGroup(1618982084);
        java.util.List v1_1 = ((v13.changed(v7_7) | v13.changed(p28)) | v13.changed(v1_26));
        int v6_0 = v13.rememberedValue();
        if ((v1_1 != null) || (v6_0 == v16_4.getEmpty())) {
            v6_0 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$1$1(v7_7, p28, v9_9, 0);
            v13.updateRememberedValue(v6_0);
        }
        v13.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, ((kotlin.jvm.functions.Function2) v6_0), v13, 70);
        java.util.List v1_5 = Integer.valueOf(v10_13);
        int v6_3 = Integer.valueOf(v9_9);
        v13.startReplaceableGroup(1618982084);
        java.util.List v1_8 = ((v13.changed(v1_5) | v13.changed(v8_2)) | v13.changed(v6_3));
        int v6_5 = v13.rememberedValue();
        if ((v1_8 != null) || (v6_5 == v16_4.getEmpty())) {
            v6_5 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$2$1(v8_2, v10_13, v9_9, 0);
            v13.updateRememberedValue(v6_5);
        }
        v13.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(v11_3, ((kotlin.jvm.functions.Function2) v6_5), v13, 72);
        java.util.List v1_12 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_1, v5_4);
        v13.startReplaceableGroup(733328855);
        int v6_9 = androidx.compose.ui.Alignment.Companion;
        androidx.compose.ui.Alignment$Horizontal v9_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_9.getTopStart(), 0, v13, 0);
        v13.startReplaceableGroup(-1323940314);
        int v10_4 = ((androidx.compose.ui.unit.Density) v13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$3$1 v12_4 = ((androidx.compose.ui.unit.LayoutDirection) v13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.Alignment$Companion v16_0 = v1_12;
        java.util.List v1_15 = ((androidx.compose.ui.platform.ViewConfiguration) v13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        com.yunke.helper.compose.theme.AppDimensions v17_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.ui.Modifier v19 = v2_1;
        int v2_2 = v17_0.getConstructor();
        kotlin.jvm.functions.Function1 v3_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_0);
        if (v13.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v13.startReusableNode();
        if (!v13.getInserting()) {
            v13.useNode();
        } else {
            v13.createNode(v2_2);
        }
        v13.disableReusing();
        int v2_3 = androidx.compose.runtime.Updater.constructor-impl(v13);
        androidx.compose.ui.Alignment$Companion v16_3 = v6_9;
        androidx.compose.runtime.Updater.set-impl(v2_3, v9_1, v17_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v2_3, v10_4, v17_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v2_3, v12_4, v17_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v2_3, v1_15, v17_0.getSetViewConfiguration());
        v13.enableReusing();
        v3_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13)), v13, Integer.valueOf(0));
        v13.startReplaceableGroup(2058660585);
        java.util.List v1_19 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
        int v2_5 = androidx.compose.ui.Modifier.Companion;
        int v6_15 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.compose.theme.AppDimensions v17_1 = v6_15;
        kotlin.jvm.functions.Function1 v3_6 = com.yunke.helper.compose.theme.AppColors.a;
        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(v1_19.align(v2_5, v16_3.getTopCenter()), 0, androidx.compose.ui.unit.Dp.constructor-impl((v0_10 - v6_15.U6())), 1, 0), v17_1.V6()), v17_1.U6()), v3_6.t0(), 0, 2, 0), v13, 0);
        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(v1_19.align(v2_5, v16_3.getTopCenter()), 0, androidx.compose.ui.unit.Dp.constructor-impl((v0_10 + v4_2)), 1, 0), v17_1.V6()), v17_1.U6()), v3_6.t0(), 0, 2, 0), v13, 0);
        androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_5, 0, 1, 0), v5_4), v8_2, androidx.compose.foundation.layout.PaddingKt.PaddingValues-YgX7TsA$default(0, v0_10, 1, 0), 0, 0, v16_3.getCenterHorizontally(), v14_6, 0, new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$3$1(v11_3, v4_2, v7_7), v13, 196998, 152);
        v13.endReplaceableGroup();
        v13.endNode();
        v13.endReplaceableGroup();
        v13.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v7_1 = v13.endRestartGroup();
        if (v7_1 != null) {
            v7_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$4(p26, p27, p28, v19, p31, p32));
            return;
        } else {
            return;
        }
    }

    private static final int HostingWheelPicker$lambda$3(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void HostingWheelPickerPreview(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.Composer v5 = p8.startRestartGroup(-2009525834);
        if ((p9 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2009525834, p9, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerPreview (HostingWheelPicker.kt:138)");
            }
            boolean v8_3 = kotlin.ranges.RangesKt.until(0, 97);
            java.util.ArrayList v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_3, 10));
            boolean v8_4 = v8_3.iterator();
            while (v8_4.hasNext()) {
                String v0_9 = ((kotlin.collections.IntIterator) v8_4).nextInt();
                String v0_15 = String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf((v0_9 / 4)), Integer.valueOf(((v0_9 % 4) * 15))}), 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "format(this, *args)");
                v1_2.add(v0_15);
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt.HostingWheelPicker(v1_2, 36, com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPickerPreview$1.a, 0, v5, 440, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v8_6 = v5.endRestartGroup();
        if (v8_6) {
            v8_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPickerPreview$2(p9));
            return;
        } else {
            return;
        }
    }

    public static final synthetic int access$HostingWheelPicker$lambda$3(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt.HostingWheelPicker$lambda$3(p0);
    }

    public static final synthetic void access$HostingWheelPickerPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt.HostingWheelPickerPreview(p0, p1);
        return;
    }
}
