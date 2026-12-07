package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$clearScript$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomId;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel this$0;

    public StudioViewModel$clearScript$1$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$clearScript$1$1(this.this$0, this.$roomId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$clearScript$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            com.yunke.home.data.StudioRepository v3 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.b(this.this$0);
            String v4 = this.$roomId;
            this.label = 1;
            if (com.yunke.home.data.StudioRepository.i(v3, v4, 0, this, 2, 0) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                kotlin.e.b(p10);
            }
        }
        return kotlin.l.a;
    }
}
