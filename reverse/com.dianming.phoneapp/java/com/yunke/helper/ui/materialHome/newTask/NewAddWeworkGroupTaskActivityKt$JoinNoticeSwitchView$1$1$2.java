package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivityKt$JoinNoticeSwitchView$1$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;

    NewAddWeworkGroupTaskActivityKt$JoinNoticeSwitchView$1$1$2(String p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((kotlin.jvm.functions.Function2) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(kotlin.jvm.functions.Function2 p30, androidx.compose.runtime.Composer p31, int p32)
    {
        Integer v2_1;
        androidx.compose.runtime.Composer v1_0 = p31;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "innerTextField");
        if ((p32 & 14) != 0) {
            v2_1 = p32;
        } else {
            Integer v2_0;
            if (!p31.changedInstance(p30)) {
                v2_0 = 2;
            } else {
                v2_0 = 4;
            }
            v2_1 = (p32 | v2_0);
        }
        if (((v2_1 & 91) == 18) && (p31.getSkipping())) {
            p31.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-999548349, v2_1, -1, "com.yunke.helper.ui.materialHome.newTask.JoinNoticeSwitchView.<anonymous>.<anonymous>.<anonymous> (NewAddWeworkGroupTaskActivity.kt:742)");
            }
            com.yunke.helper.compose.theme.AppDimensions v4_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v3_11 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v4_3.Ue(), v4_3.Xe());
            long v6_4 = this.a;
            p31.startReplaceableGroup(733328855);
            int v7_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, p31, 0);
            p31.startReplaceableGroup(-1323940314);
            int v9_5 = ((androidx.compose.ui.unit.Density) p31.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v10_4 = ((androidx.compose.ui.unit.LayoutDirection) p31.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) p31.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_2 = v12_2.getConstructor();
            long v3_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_11);
            if (p31.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p31.startReusableNode();
            if (!p31.getInserting()) {
                p31.useNode();
            } else {
                p31.createNode(v13_2);
            }
            int v26;
            p31.disableReusing();
            int v13_3 = androidx.compose.runtime.Updater.constructor-impl(p31);
            androidx.compose.runtime.Updater.set-impl(v13_3, v7_6, v12_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_3, v9_5, v12_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_3, v10_4, v12_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_3, v11_2, v12_2.getSetViewConfiguration());
            p31.enableReusing();
            v3_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p31)), p31, Integer.valueOf(0));
            p31.startReplaceableGroup(2058660585);
            p31.startReplaceableGroup(1522403402);
            if (v6_4.length() != 0) {
                v26 = v2_1;
            } else {
                v26 = v2_1;
                androidx.compose.material3.TextKt.Text--4IGK_g("例如:欢迎加入!为了更好地沟通和服务,我们将在此群为您提供专属支持。", 0, com.yunke.helper.compose.theme.AppColors.a.J3(), v4_3.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p31, 3462, 0, 131058);
                v1_0 = p31;
            }
            v1_0.endReplaceableGroup();
            p30.invoke(v1_0, Integer.valueOf((v26 & 14)));
            v1_0.endReplaceableGroup();
            v1_0.endNode();
            v1_0.endReplaceableGroup();
            v1_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
