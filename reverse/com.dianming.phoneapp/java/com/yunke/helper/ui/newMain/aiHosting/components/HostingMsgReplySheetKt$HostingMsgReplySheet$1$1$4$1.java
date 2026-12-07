package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$4$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState a;
    final synthetic kotlin.jvm.functions.Function1 b;

    HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$4$1(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p1, kotlin.jvm.functions.Function1 p2)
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

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        if (((p9 & 11) == 2) && (p8.getSkipping())) {
            p8.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(816163341, p9, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HostingMsgReplySheet.kt:150)");
            }
            boolean v9_9;
            if (!this.a.P()) {
                v9_9 = "文本";
            } else {
                v9_9 = "文本(包含引用)";
            }
            boolean v0_3 = this.a.H();
            String v1_6 = this.b;
            p8.startReplaceableGroup(-492369756);
            Object v3_4 = p8.rememberedValue();
            androidx.compose.runtime.Composer$Companion v4 = androidx.compose.runtime.Composer.Companion;
            if (v3_4 == v4.getEmpty()) {
                v3_4 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$4$1$1$1(v1_6);
                p8.updateRememberedValue(v3_4);
            }
            p8.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip(v9_9, v0_3, ((kotlin.jvm.functions.Function0) v3_4), p8, 384);
            p8.startReplaceableGroup(-390697225);
            if (this.a.G()) {
                boolean v9_15;
                if (!this.a.z()) {
                    v9_15 = "图片";
                } else {
                    v9_15 = "图片(包含引用)";
                }
                boolean v0_6 = this.a.F();
                Object v3_7 = this.b;
                p8.startReplaceableGroup(-492369756);
                kotlin.jvm.functions.Function0 v5_2 = p8.rememberedValue();
                if (v5_2 == v4.getEmpty()) {
                    v5_2 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$4$1$2$1(v3_7);
                    p8.updateRememberedValue(v5_2);
                }
                p8.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip(v9_15, v0_6, ((kotlin.jvm.functions.Function0) v5_2), p8, 384);
            }
            p8.endReplaceableGroup();
            p8.startReplaceableGroup(-390696839);
            if (this.a.L()) {
                boolean v9_20 = this.a.K();
                String v1_8 = this.b;
                p8.startReplaceableGroup(-492369756);
                Object v3_8 = p8.rememberedValue();
                if (v3_8 == v4.getEmpty()) {
                    v3_8 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$4$1$3$1(v1_8);
                    p8.updateRememberedValue(v3_8);
                }
                p8.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("语音转文字", v9_20, ((kotlin.jvm.functions.Function0) v3_8), p8, 390);
            }
            p8.endReplaceableGroup();
            p8.startReplaceableGroup(-390696483);
            if (this.a.J()) {
                boolean v9_2 = this.a.I();
                String v1_1 = this.b;
                p8.startReplaceableGroup(-492369756);
                Object v3_0 = p8.rememberedValue();
                if (v3_0 == v4.getEmpty()) {
                    v3_0 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$4$1$4$1(v1_1);
                    p8.updateRememberedValue(v3_0);
                }
                p8.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("视频", v9_2, ((kotlin.jvm.functions.Function0) v3_0), p8, 390);
            }
            p8.endReplaceableGroup();
            if (this.a.E()) {
                boolean v9_6 = this.a.D();
                String v1_4 = this.b;
                p8.startReplaceableGroup(-492369756);
                kotlin.jvm.functions.Function0 v2_0 = p8.rememberedValue();
                if (v2_0 == v4.getEmpty()) {
                    v2_0 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$4$1$5$1(v1_4);
                    p8.updateRememberedValue(v2_0);
                }
                p8.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("文件", v9_6, ((kotlin.jvm.functions.Function0) v2_0), p8, 390);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
