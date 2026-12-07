package com.yunke.rpa.windows;
final class LiveFloatWindow$setupViews$25$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.live.databinding.FloatWindowBinding $binding;
    final synthetic android.content.Context $context;
    int label;

    public LiveFloatWindow$setupViews$25$1$1(com.yunke.live.databinding.FloatWindowBinding p1, android.content.Context p2, kotlin.coroutines.c p3)
    {
        this.$binding = p1;
        this.$context = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1$1(this.$binding, this.$context, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_4 = new IllegalStateException;
            v2_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_4;
        } else {
            kotlin.e.b(p3);
            this.$binding.etInputDanmu.setText(0);
            com.android.lib.base.utils.l.a.d(this.$context, "发送成功，等待播报");
            this.$binding.tvTestDanmu.performClick();
            return kotlin.l.a;
        }
    }
}
