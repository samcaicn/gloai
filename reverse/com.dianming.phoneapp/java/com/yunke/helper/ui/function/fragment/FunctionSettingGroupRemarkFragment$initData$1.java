package com.yunke.helper.ui.function.fragment;
final class FunctionSettingGroupRemarkFragment$initData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment a;

    FunctionSettingGroupRemarkFragment$initData$1(com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment p1)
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-792385825, p5, -1, "com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment.initData.<anonymous> (FunctionSettingGroupRemarkFragment.kt:52)");
            }
            this.a.p(p4, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
