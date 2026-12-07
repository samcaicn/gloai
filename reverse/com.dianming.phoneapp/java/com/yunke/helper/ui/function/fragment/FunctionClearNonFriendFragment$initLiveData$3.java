package com.yunke.helper.ui.function.fragment;
final class FunctionClearNonFriendFragment$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment a;

    FunctionClearNonFriendFragment$initLiveData$3(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.Map p4)
    {
        com.yunke.util.LogUtils.a.c("---首次会慢等待--");
        if (com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.q(this.a).length() > 0) {
            android.widget.TextView v4_1 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            String v0_1 = this.a;
            v4_1.layoutTab.tvTabCount.setText(v0_1.v(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.r(v0_1).e(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.q(this.a))));
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.Map) p1));
        return kotlin.Unit.INSTANCE;
    }
}
