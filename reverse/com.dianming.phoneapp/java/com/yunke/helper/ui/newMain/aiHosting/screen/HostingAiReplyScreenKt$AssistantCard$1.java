package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingAiReplyScreenKt$AssistantCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;
    final synthetic int b;
    final synthetic String c;
    final synthetic String d;
    final synthetic kotlin.jvm.functions.Function0 e;

    HostingAiReplyScreenKt$AssistantCard$1(String p1, int p2, String p3, String p4, kotlin.jvm.functions.Function0 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p92, androidx.compose.runtime.Composer p93, int p94)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p92, "$this$HostingCard");
        if (((p94 & 81) == 16) && (p93.getSkipping())) {
            p93.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1772073433, p94, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.AssistantCard.<anonymous> (HostingAiReplyScreen.kt:201)");
            }
            int v11_0 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v2_27 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_0, 0, 1, 0), v26.c(), v26.g(), v26.g(), v26.f());
            String v1_9 = this.a;
            int v13_2 = this.b;
            long v14_1 = this.c;
            String v15 = this.d;
            long v3_10 = this.e;
            p93.startReplaceableGroup(693286680);
            int v16_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v17_2 = androidx.compose.ui.Alignment.Companion;
            long v5_12 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16_2.getStart(), v17_2.getTop(), p93, 0);
            p93.startReplaceableGroup(-1323940314);
            int v9_14 = ((androidx.compose.ui.unit.Density) p93.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v10_12 = ((androidx.compose.ui.unit.LayoutDirection) p93.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v4_28 = ((androidx.compose.ui.platform.ViewConfiguration) p93.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v18_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v6_7 = v18_3.getConstructor();
            androidx.compose.ui.Modifier v2_35 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_27);
            if (p93.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p93.startReusableNode();
            if (!p93.getInserting()) {
                p93.useNode();
            } else {
                p93.createNode(v6_7);
            }
            int v27;
            int v12_1;
            androidx.compose.ui.text.TextStyle v21_0;
            int v13_0;
            String v1_3;
            p93.disableReusing();
            int v6_8 = androidx.compose.runtime.Updater.constructor-impl(p93);
            androidx.compose.runtime.Updater.set-impl(v6_8, v5_12, v18_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_8, v9_14, v18_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_8, v10_12, v18_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_8, v4_28, v18_3.getSetViewConfiguration());
            p93.enableReusing();
            v2_35.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p93)), p93, Integer.valueOf(0));
            p93.startReplaceableGroup(2058660585);
            if (kotlin.text.StringsKt.isBlank(v1_9)) {
                v27 = v3_10;
                v21_0 = v13_2;
                v12_1 = -1323940314;
                v13_0 = 0;
                p93.startReplaceableGroup(126252016);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231270, p93, 0), 0, androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v11_0, v26.b()), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), 0, 0, 0, 0, p93, 56, 120);
                v1_3 = p93;
                p93.endReplaceableGroup();
            } else {
                p93.startReplaceableGroup(126251720);
                v27 = v3_10;
                v12_1 = -1323940314;
                v21_0 = v13_2;
                v13_0 = 0;
                com.yunke.helper.compose.components.GlideCircleAvatarKt.GlideCircleAvatar-GQHYyFg(v1_9, v26.b(), 0, 2131231604, androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)), 0, p93, (((v13_2 >> 6) & 14) | 24624), 36);
                p93.endReplaceableGroup();
                v1_3 = p93;
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v11_0, v26.d()), v1_3, 6);
            int v6_3 = v11_0;
            long v5_4 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            androidx.compose.ui.Modifier v2_11 = androidx.compose.foundation.layout.RowScope.weight$default(v5_4, v6_3, 1065353216, 0, 2, 0);
            v1_3.startReplaceableGroup(-483455358);
            int v4_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v16_2.getTop(), v17_2.getStart(), v1_3, v13_0);
            v1_3.startReplaceableGroup(v12_1);
            int v7_5 = ((androidx.compose.ui.unit.Density) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_4 = ((androidx.compose.ui.unit.LayoutDirection) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v10_3 = v18_3.getConstructor();
            androidx.compose.ui.Modifier v2_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_11);
            if (v1_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_3.startReusableNode();
            if (!v1_3.getInserting()) {
                v1_3.useNode();
            } else {
                v1_3.createNode(v10_3);
            }
            v1_3.disableReusing();
            long v10_4 = androidx.compose.runtime.Updater.constructor-impl(v1_3);
            androidx.compose.runtime.Updater.set-impl(v10_4, v4_10, v18_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v7_5, v18_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v8_4, v18_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v9_5, v18_3.getSetViewConfiguration());
            v1_3.enableReusing();
            v2_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_3)), v1_3, Integer.valueOf(v13_0));
            v1_3.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v2_15 = v17_2.getCenterVertically();
            v1_3.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v2_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16_2.getStart(), v2_15, v1_3, 48);
            v1_3.startReplaceableGroup(v12_1);
            int v4_21 = ((androidx.compose.ui.unit.Density) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_10 = ((androidx.compose.ui.unit.LayoutDirection) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_7 = ((androidx.compose.ui.platform.ViewConfiguration) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_6 = v18_3.getConstructor();
            long v10_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_3);
            if (v1_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_3.startReusableNode();
            if (!v1_3.getInserting()) {
                v1_3.useNode();
            } else {
                v1_3.createNode(v9_6);
            }
            v1_3.disableReusing();
            int v9_7 = androidx.compose.runtime.Updater.constructor-impl(v1_3);
            androidx.compose.runtime.Updater.set-impl(v9_7, v2_16, v18_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_7, v4_21, v18_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_7, v7_10, v18_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_7, v8_7, v18_3.getSetViewConfiguration());
            v1_3.enableReusing();
            v10_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_3)), v1_3, Integer.valueOf(v13_0));
            v1_3.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v28 = com.yunke.helper.compose.theme.AppColors.a;
            String v31 = v14_1;
            int v29_2 = v21_0;
            boolean v0_2 = v6_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v15, androidx.compose.foundation.layout.RowScope.weight$default(v5_4, v6_3, 1065353216, 0, 2, 0), v28.O3(), v26.j(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, v26.Q6(), androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v13_0), 0, 0, 0, 3932159, 0), p93, ((v21_0 & 14) | 200064), 3126, 54224);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_2, v26.k()), p93, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.access$ChangeAssistantChip(v27, 0, p93, 6, 2);
            p93.endReplaceableGroup();
            p93.endNode();
            p93.endReplaceableGroup();
            p93.endReplaceableGroup();
            androidx.compose.material3.TextKt.Text--4IGK_g(v31, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v0_2, 0, v26.k(), 0, 0, 13, 0), v28.O(), v26.h(), 0, 0, 0, 0, 0, 0, v26.i(), 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p93, (((v29_2 >> 3) & 14) | 3504), 6, 64496);
            p93.endReplaceableGroup();
            p93.endNode();
            p93.endReplaceableGroup();
            p93.endReplaceableGroup();
            p93.endReplaceableGroup();
            p93.endNode();
            p93.endReplaceableGroup();
            p93.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.layout.BoxScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
