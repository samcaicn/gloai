package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MessageCard$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic int b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function1 e;

    MaterialEditScreenKt$MessageCard$1$1(kotlin.jvm.functions.Function1 p1, int p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((Number) p1).intValue(), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p10, androidx.compose.runtime.Composer p11, int p12)
    {
        if ((p12 & 14) == 0) {
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_13;
            if (!p11.changed(p10)) {
                v0_13 = 2;
            } else {
                v0_13 = 4;
            }
            p12 |= v0_13;
        }
        if (((p12 & 91) == 18) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2128353514, p12, -1, "com.yunke.helper.ui.newMain.material.screen.MessageCard.<anonymous>.<anonymous> (MaterialEditScreen.kt:496)");
            }
            Object v12_4 = this.a;
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_7 = Integer.valueOf(p10);
            kotlin.jvm.functions.Function1 v1_1 = this.a;
            p11.startReplaceableGroup(511388516);
            Object v12_6 = (p11.changed(v12_4) | p11.changed(v0_7));
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_10 = p11.rememberedValue();
            if ((v12_6 != null) || (v0_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_10 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$1$1(v1_1, p10);
                p11.updateRememberedValue(v0_10);
            }
            p11.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v3_1 = ((kotlin.jvm.functions.Function0) v0_10);
            Object v12_9 = this.c;
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_12 = Integer.valueOf(p10);
            kotlin.jvm.functions.Function1 v1_2 = this.c;
            p11.startReplaceableGroup(511388516);
            Object v12_11 = (p11.changed(v12_9) | p11.changed(v0_12));
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_15 = p11.rememberedValue();
            if ((v12_11 != null) || (v0_15 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_15 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$2$1(v1_2, p10);
                p11.updateRememberedValue(v0_15);
            }
            p11.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_1 = ((kotlin.jvm.functions.Function0) v0_15);
            Object v12_14 = this.d;
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_17 = Integer.valueOf(p10);
            kotlin.jvm.functions.Function1 v1_3 = this.d;
            p11.startReplaceableGroup(511388516);
            Object v12_16 = (p11.changed(v12_14) | p11.changed(v0_17));
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_20 = p11.rememberedValue();
            if ((v12_16 != null) || (v0_20 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_20 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$3$1(v1_3, p10);
                p11.updateRememberedValue(v0_20);
            }
            p11.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v5_1 = ((kotlin.jvm.functions.Function0) v0_20);
            Object v12_19 = this.e;
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_22 = Integer.valueOf(p10);
            kotlin.jvm.functions.Function1 v1_5 = this.e;
            p11.startReplaceableGroup(511388516);
            Object v12_1 = (p11.changed(v12_19) | p11.changed(v0_22));
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1 v0_2 = p11.rememberedValue();
            if ((v12_1 != null) || (v0_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_2 = new com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MessageCard$1$1$4$1(v1_5, p10);
                p11.updateRememberedValue(v0_2);
            }
            p11.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$MaterialMsgActionPopup(v3_1, v4_1, v5_1, ((kotlin.jvm.functions.Function0) v0_2), p11, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
