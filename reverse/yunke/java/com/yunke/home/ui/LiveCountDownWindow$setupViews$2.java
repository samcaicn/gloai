package com.yunke.home.ui;
final class LiveCountDownWindow$setupViews$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.databinding.LiveCountDownWindowBinding $binding;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic j4.l $onFinish;
    int label;
    final synthetic com.yunke.home.ui.a this$0;

    public LiveCountDownWindow$setupViews$2(com.yunke.home.ui.a p1, com.yunke.home.databinding.LiveCountDownWindowBinding p2, j4.l p3, com.yunke.api.live.model.LiveInfo p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$binding = p2;
        this.$onFinish = p3;
        this.$liveInfo = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.LiveCountDownWindow$setupViews$2(this.this$0, this.$binding, this.$onFinish, this.$liveInfo, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.LiveCountDownWindow$setupViews$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            String v3_1 = new com.yunke.home.ui.LiveCountDownWindow$setupViews$2$a(this.$binding, this.$onFinish, this.$liveInfo);
            v3_1.start();
            com.yunke.home.ui.a.a(v3_1);
            return kotlin.l.a;
        }
    }
}
