package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$GroupManageRow$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic int b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel d;

    MaterialGroupManageSheetKt$GroupManageRow$1(kotlin.jvm.functions.Function0 p1, int p2, kotlin.jvm.functions.Function0 p3, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.foundation.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.RowScope p33, androidx.compose.runtime.Composer p34, int p35)
    {
        kotlin.jvm.functions.Function0 v3_2;
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupManageRow$1 v0 = this;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "$this$GroupRowCard");
        if ((p35 & 14) != 0) {
            v3_2 = p35;
        } else {
            kotlin.jvm.functions.Function0 v3_1;
            if (!p34.changed(p33)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_2 = (v3_1 | p35);
        }
        if (((v3_2 & 91) == 18) && (p34.getSkipping())) {
            p34.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1509297936, p35, -1, "com.yunke.helper.ui.newMain.material.components.GroupManageRow.<anonymous> (MaterialGroupManageSheet.kt:325)");
            }
            int v13_4 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231617, p34, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13_4, v26.Aa()), 0, 0, 0, 0, p34, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13_4, v26.Ba()), p34, 6);
            int v8_7 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            String v2_13 = v13_4;
            boolean v1_18 = androidx.compose.foundation.layout.RowScope.weight$default(p33, v2_13, 1065353216, 0, 2, 0);
            kotlin.jvm.functions.Function0 v3_17 = this.d;
            p34.startReplaceableGroup(693286680);
            float v4_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v8_7, p34, 48);
            p34.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.Composer v6_8 = ((androidx.compose.ui.unit.Density) p34.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_10 = ((androidx.compose.ui.unit.LayoutDirection) p34.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v10_8 = ((androidx.compose.ui.platform.ViewConfiguration) p34.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v11_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_5 = v11_2.getConstructor();
            boolean v1_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_18);
            if (p34.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p34.startReusableNode();
            if (!p34.getInserting()) {
                p34.useNode();
            } else {
                p34.createNode(v13_5);
            }
            p34.disableReusing();
            int v13_0 = androidx.compose.runtime.Updater.constructor-impl(p34);
            androidx.compose.runtime.Updater.set-impl(v13_0, v4_16, v11_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_0, v6_8, v11_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_0, v8_10, v11_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_0, v10_8, v11_2.getSetViewConfiguration());
            p34.enableReusing();
            v1_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p34)), p34, Integer.valueOf(0));
            p34.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v27 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v30 = v3_17;
            int v29 = 48;
            androidx.compose.ui.Modifier$Companion v28_1 = v2_13;
            androidx.compose.material3.TextKt.Text--4IGK_g(v3_17.h(), androidx.compose.foundation.layout.RowScopeInstance.INSTANCE.weight(v2_13, 1065353216, 0), v27.P1(), v26.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, p34, 200064, 3120, 120784);
            boolean v1_5 = v30.f();
            String v2_2 = new StringBuilder();
            v2_2.append(v1_5);
            v2_2.append("条");
            androidx.compose.ui.Modifier$Companion v31 = v28_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v2_2.toString(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v28_1, v26.La(), 0, 0, 0, 14, 0), v27.O1(), v26.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p34, 3504, 0, 131056);
            p34.endReplaceableGroup();
            p34.endNode();
            p34.endReplaceableGroup();
            p34.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRowIcon-6PoWaU8(2131231618, "重命名", this.a, 0, 0, p34, (((this.b << 3) & 896) | 48), 24);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v31, v26.Ha()), p34, 6);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRowIcon-6PoWaU8(2131231615, "删除", v0.c, v26.Ga(), v26.Fa(), p34, ((v0.b & 896) | 27696), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
