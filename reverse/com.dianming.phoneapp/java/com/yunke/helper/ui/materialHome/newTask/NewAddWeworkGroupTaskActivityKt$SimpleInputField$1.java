package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivityKt$SimpleInputField$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;
    final synthetic String b;
    final synthetic int c;

    NewAddWeworkGroupTaskActivityKt$SimpleInputField$1(String p1, String p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((kotlin.jvm.functions.Function2) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(kotlin.jvm.functions.Function2 p29, androidx.compose.runtime.Composer p30, int p31)
    {
        Integer v3_2;
        androidx.compose.runtime.Composer v2_1 = p30;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "innerTextField");
        if ((p31 & 14) != 0) {
            v3_2 = p31;
        } else {
            Integer v3_0;
            if (!p30.changedInstance(p29)) {
                v3_0 = 2;
            } else {
                v3_0 = 4;
            }
            v3_2 = (p31 | v3_0);
        }
        if (((v3_2 & 91) == 18) && (p30.getSkipping())) {
            p30.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(558220027, v3_2, -1, "com.yunke.helper.ui.materialHome.newTask.SimpleInputField.<anonymous> (NewAddWeworkGroupTaskActivity.kt:530)");
            }
            com.yunke.helper.compose.theme.AppDimensions v5_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v4_11 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v5_3.Ve(), v5_3.Se());
            long v6_8 = this.a;
            String v7_2 = this.b;
            int v8_2 = this.c;
            p30.startReplaceableGroup(733328855);
            int v9_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, p30, 0);
            p30.startReplaceableGroup(-1323940314);
            long v11_5 = ((androidx.compose.ui.unit.Density) p30.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v12_2 = ((androidx.compose.ui.unit.LayoutDirection) p30.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_4 = ((androidx.compose.ui.platform.ViewConfiguration) p30.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v15_2 = v14_2.getConstructor();
            long v4_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_11);
            if (p30.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p30.startReusableNode();
            if (!p30.getInserting()) {
                p30.useNode();
            } else {
                p30.createNode(v15_2);
            }
            int v27;
            p30.disableReusing();
            long v15_3 = androidx.compose.runtime.Updater.constructor-impl(p30);
            androidx.compose.runtime.Updater.set-impl(v15_3, v9_7, v14_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_3, v11_5, v14_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_3, v12_2, v14_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_3, v13_4, v14_2.getSetViewConfiguration());
            p30.enableReusing();
            v4_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p30)), p30, Integer.valueOf(0));
            p30.startReplaceableGroup(2058660585);
            p30.startReplaceableGroup(-1256056842);
            if (v6_8.length() != 0) {
                v27 = v3_2;
            } else {
                v27 = v3_2;
                androidx.compose.material3.TextKt.Text--4IGK_g(v7_2, 0, com.yunke.helper.compose.theme.AppColors.a.J3(), v5_3.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p30, (((v8_2 >> 3) & 14) | 3456), 0, 131058);
                v2_1 = p30;
            }
            v2_1.endReplaceableGroup();
            p29.invoke(v2_1, Integer.valueOf((v27 & 14)));
            v2_1.endReplaceableGroup();
            v2_1.endNode();
            v2_1.endReplaceableGroup();
            v2_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
