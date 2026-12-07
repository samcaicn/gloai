package com.yunke.helper.ui.materialHome;
final class HomeMsgActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.HomeMsgActivity a;

    HomeMsgActivity$setContentId$view$1$1(com.yunke.helper.ui.materialHome.HomeMsgActivity p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        if (((p11 & 11) == 2) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-933981248, p11, -1, "com.yunke.helper.ui.materialHome.HomeMsgActivity.setContentId.<anonymous>.<anonymous> (HomeMsgActivity.kt:54)");
            }
            androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.materialHome.HomeMsgActivity$setContentId$view$1$1$1(this.a, 0), p10, 70);
            com.yunke.helper.ui.materialHome.HomeMsgActivity v11_2 = this.a;
            p10.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.materialHome.HomeMsgActivity$setContentId$view$1$1$requestPermission$1$1 v0_5 = p10.rememberedValue();
            if (v0_5 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v0_5 = new com.yunke.helper.ui.materialHome.HomeMsgActivity$setContentId$view$1$1$requestPermission$1$1(v11_2);
                p10.updateRememberedValue(v0_5);
            }
            p10.endReplaceableGroup();
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgScreen(com.yunke.helper.ui.materialHome.HomeMsgActivity.L(this.a), com.yunke.helper.ui.materialHome.HomeMsgActivity.K(this.a), ((kotlin.jvm.functions.Function0) v0_5), com.yunke.helper.ui.materialHome.HomeMsgActivity.J(this.a), 0, p10, 392, 16);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
