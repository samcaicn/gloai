package com.yunke.helper.ui.materialHome.screen;
final class MsgScreenKt$MsgList$1$7 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch a;
    final synthetic kotlin.jvm.functions.Function1 b;

    MsgScreenKt$MsgList$1$7(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(4);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p8, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p9, androidx.compose.runtime.Composer p10, int p11)
    {
        boolean v8_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$items");
        if ((p11 & 112) != 0) {
            v8_1 = p11;
        } else {
            boolean v8_17;
            if (!p10.changed(p9)) {
                v8_17 = 16;
            } else {
                v8_17 = 32;
            }
            v8_1 = (v8_17 | p11);
        }
        if (((v8_1 & 721) == 144) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-951470559, p11, -1, "com.yunke.helper.ui.materialHome.screen.MsgList.<anonymous>.<anonymous> (MsgScreen.kt:459)");
            }
            if (p9 != null) {
                if ((!p9.r()) && ((!this.a.e()) && (!this.a.f().contains(p9.l())))) {
                    boolean v8_13 = 0;
                } else {
                    v8_13 = 1;
                }
                com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgItemRow(p9, v8_13, this.b, 0, p10, 0, 8);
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

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) p2), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
