package com.yunke.home.ui.liveStream.checker;
final class LocalLiveCheckSuccessForStudioFragment$setupViews$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment this$0;

    public LocalLiveCheckSuccessForStudioFragment$setupViews$2(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$setupViews$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$setupViews$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_2 = new IllegalStateException;
            v1_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_2;
        } else {
            kotlin.e.b(p2);
            com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment.G(this.this$0);
            return kotlin.l.a;
        }
    }
}
