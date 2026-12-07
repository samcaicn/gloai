package com.yunke.home.ui.liveStream.quicklive.studio;
final class LiveViewModel$submitLocalImmediateTask2Server$1$isSuccess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel this$0;

    public LiveViewModel$submitLocalImmediateTask2Server$1$isSuccess$1(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p1, com.yunke.api.live.model.LiveInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$liveInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalImmediateTask2Server$1$isSuccess$1(this.this$0, this.$liveInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalImmediateTask2Server$1$isSuccess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.LiveInfo v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.v(this.this$0);
            com.yunke.api.live.model.LiveInfo v1_1 = this.$liveInfo;
            this.label = 1;
            IllegalStateException v3_1 = v4_3.b(v1_1, this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
