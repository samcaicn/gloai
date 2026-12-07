package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$HostingMsgReplySheet$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function0 e;
    final synthetic kotlin.jvm.functions.Function0 f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function1 h;
    final synthetic kotlin.jvm.functions.Function1 i;
    final synthetic kotlin.jvm.functions.Function1 j;
    final synthetic kotlin.jvm.functions.Function1 k;

    HostingMsgReplySheetKt$HostingMsgReplySheet$1(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p1, kotlin.jvm.functions.Function0 p2, int p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function1 p10, kotlin.jvm.functions.Function1 p11)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        this.k = p11;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p30, int p31)
    {
        if (((p31 & 11) == 2) && (p30.getSkipping())) {
            p30.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-556737770, p31, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheet.<anonymous> (HostingMsgReplySheet.kt:67)");
            }
            com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v10 = this.a;
            if (v10 != null) {
                kotlin.jvm.functions.Function1 v11_3 = com.yunke.helper.compose.theme.AppDimensions.a;
                com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingSheetHeader-JHQioms("收发消息设置", this.b, 0, v11_3.j3(), p30, ((this.c & 112) | 3078), 4);
                androidx.compose.runtime.Composer v5 = p30;
                String v1_35 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v11_3.Z2());
                androidx.compose.ui.Modifier$Companion v8_1 = androidx.compose.ui.Modifier.Companion;
                int v15_3 = this.d;
                int v4_10 = this.c;
                int v6_9 = this.e;
                int v7_8 = this.f;
                int v9_5 = this.g;
                kotlin.jvm.functions.Function1 v12_1 = this.h;
                kotlin.jvm.functions.Function1 v14_1 = this.i;
                kotlin.jvm.functions.Function0 v18_4 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_1, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) (((android.content.res.Configuration) p30.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration())).screenHeightDp - 100))), 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, p30, 0, 1), 0, 0, 0, 14, 0), v11_3.M5(), v11_3.Y2(), v11_3.M5(), 0, 8, 0));
                kotlin.jvm.functions.Function1 v19_1 = this.j;
                androidx.compose.ui.Modifier v3_22 = this.k;
                p30.startReplaceableGroup(-483455358);
                kotlin.jvm.functions.Function1 v21_1 = v3_22;
                String v1_36 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_35, androidx.compose.ui.Alignment.Companion.getStart(), p30, 6);
                p30.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function0 v2_2 = ((androidx.compose.ui.unit.Density) p30.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.ui.Modifier v3_2 = ((androidx.compose.ui.unit.LayoutDirection) p30.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                kotlin.jvm.functions.Function1 v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) p30.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.ui.node.ComposeUiNode$Companion v24_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
                boolean v0_1 = v24_0.getConstructor();
                com.yunke.helper.compose.theme.AppDimensions v25_0 = v11_3;
                kotlin.jvm.functions.Function1 v11_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v18_4);
                if (p30.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p30.startReusableNode();
                if (!p30.getInserting()) {
                    p30.useNode();
                } else {
                    p30.createNode(v0_1);
                }
                p30.disableReusing();
                boolean v0_2 = androidx.compose.runtime.Updater.constructor-impl(p30);
                kotlin.jvm.functions.Function0 v18_2 = v15_3;
                androidx.compose.runtime.Updater.set-impl(v0_2, v1_36, v24_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v0_2, v2_2, v24_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v0_2, v3_2, v24_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v0_2, v13_2, v24_0.getSetViewConfiguration());
                p30.enableReusing();
                v11_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5)), v5, Integer.valueOf(0));
                p30.startReplaceableGroup(2058660585);
                boolean v0_9 = v4_10;
                kotlin.jvm.functions.Function1 v11_2 = v19_1;
                kotlin.jvm.functions.Function1 v13_3 = v21_1;
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$HostingMsgReplySectionCard("消息类型", "（发送/接收）", 1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -1242480658, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$1(v10, v6_9, v4_10, v7_8)), v5, 3510, 0);
                p30.startReplaceableGroup(160776653);
                if (v10.y()) {
                    com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$HostingMsgReplySectionCard("群聊设置", "（发送/接收）", 1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -1127534583, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2(v10, v9_5)), v5, 3510, 0);
                    com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$HostingMsgReplySectionCard("群聊消息拆分模式", 0, 1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p30, 2080251456, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$3(v10, v12_1)), p30, 3462, 2);
                }
                p30.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$HostingMsgReplySectionCard("接收消息内容类型", 0, 1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -889768219, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$4(v10, v14_1)), v5, 3462, 2);
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$HostingMsgReplySectionCard("提交会话上下文条数", 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p30, 573869798, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$5(v10, v11_2)), p30, 3078, 6);
                p30.startReplaceableGroup(160781273);
                if (v10.N()) {
                    com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$HostingMsgReplySectionCard("发送间隔设置", "（毫秒）", 1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -2095739840, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$6(v10, v13_3)), v5, 3510, 0);
                }
                p30.endReplaceableGroup();
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v8_1, v25_0.b6()), p30, 6);
                com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("确 认", v18_2, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_1, 0, 1, 0), v25_0.a6(), 0, 2, 0), 0, p30, (((v0_9 >> 24) & 112) | 390), 8);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v8_1, v25_0.T5()), p30, 6);
                p30.endReplaceableGroup();
                p30.endNode();
                p30.endReplaceableGroup();
                p30.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                    return;
                }
            }
            return;
        }
    }
}
