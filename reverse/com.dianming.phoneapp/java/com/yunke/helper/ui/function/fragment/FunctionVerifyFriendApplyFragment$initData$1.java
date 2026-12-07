package com.yunke.helper.ui.function.fragment;
final class FunctionVerifyFriendApplyFragment$initData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment a;

    FunctionVerifyFriendApplyFragment$initData$1(com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment p1)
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

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1897139627, p5, -1, "com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment.initData.<anonymous> (FunctionVerifyFriendApplyFragment.kt:42)");
            }
            this.a.p(p4, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
