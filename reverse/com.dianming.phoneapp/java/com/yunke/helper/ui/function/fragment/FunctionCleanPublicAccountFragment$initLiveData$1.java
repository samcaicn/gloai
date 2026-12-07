package com.yunke.helper.ui.function.fragment;
final class FunctionCleanPublicAccountFragment$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment a;

    FunctionCleanPublicAccountFragment$initLiveData$1(com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.Map p4)
    {
        com.yunke.util.LogUtils.a.c("---首次会慢等待--");
        com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v4_2 = com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment.q(this.a);
        String v0_1 = com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment.q(this.a).d();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("今日可用 无限制 | 累计使用 ");
        v1_1.append(v0_1);
        v1_1.append(" 个");
        v4_2.R(v1_1.toString());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.Map) p1));
        return kotlin.Unit.INSTANCE;
    }
}
