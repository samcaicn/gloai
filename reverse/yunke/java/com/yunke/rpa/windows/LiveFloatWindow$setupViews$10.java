package com.yunke.rpa.windows;
final class LiveFloatWindow$setupViews$10 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic android.content.Context $context;

    public LiveFloatWindow$setupViews$10(android.content.Context p1)
    {
        this.$context = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "it");
        if ((System.currentTimeMillis() - com.yunke.rpa.windows.t0.o) >= 10000) {
            com.yunke.rpa.windows.t0.o = System.currentTimeMillis();
            com.yunke.live.business.i.a.a(1);
            return;
        } else {
            com.android.lib.base.utils.l.a.d(this.$context, "操作太频繁了，请稍后再试");
            return;
        }
    }
}
