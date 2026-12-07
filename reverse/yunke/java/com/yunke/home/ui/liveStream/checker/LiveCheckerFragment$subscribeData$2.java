package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerFragment this$0;

    public LiveCheckerFragment$subscribeData$2(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.vo.LiveCheckVO) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.vo.LiveCheckVO p3)
    {
        int v0_1 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.E(this.this$0);
        kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        int v0_2 = v0_1.h(p3);
        if (v0_2 != -1) {
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.E(this.this$0).k(v0_2, p3);
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.H(this.this$0).k(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.E(this.this$0).g());
        }
        return;
    }
}
