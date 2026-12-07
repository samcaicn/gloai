package com.yunke.helper.ui.materialHome.screen;
public final class MsgScreenKt$MsgList$1$invoke$$inlined$items$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch b;
    final synthetic kotlin.jvm.functions.Function1 c;

    public MsgScreenKt$MsgList$1$invoke$$inlined$items$3(java.util.List p1, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(4);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((Number) p2).intValue(), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyItemScope p8, int p9, androidx.compose.runtime.Composer p10, int p11)
    {
        boolean v8_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$items");
        if ((p11 & 14) != 0) {
            v8_1 = p11;
        } else {
            boolean v8_13;
            if (!p10.changed(p8)) {
                v8_13 = 2;
            } else {
                v8_13 = 4;
            }
            v8_1 = (v8_13 | p11);
        }
        if ((p11 & 112) == 0) {
            int v11_3;
            if (!p10.changed(p9)) {
                v11_3 = 16;
            } else {
                v11_3 = 32;
            }
            v8_1 |= v11_3;
        }
        if (((v8_1 & 731) == 146) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-632812321, v8_1, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
            }
            boolean v8_10;
            com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel v0_5 = ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) this.a.get(p9));
            if ((!v0_5.r()) && ((!this.b.e()) && (!this.b.f().contains(v0_5.l())))) {
                v8_10 = 0;
            } else {
                v8_10 = 1;
            }
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgItemRow(v0_5, v8_10, this.c, 0, p10, 0, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
