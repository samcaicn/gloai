package com.yunke.helper.ui.function.fragment;
final class FunctionLikeCommentFragment$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment a;

    FunctionLikeCommentFragment$initLiveData$3(com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.Map p2)
    {
        com.yunke.util.LogUtils.a.c("---首次会慢等待--");
        if (com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.q(this.a).length() > 0) {
            com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.tvTabCount.setText(this.a.u());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.Map) p1));
        return kotlin.Unit.INSTANCE;
    }
}
