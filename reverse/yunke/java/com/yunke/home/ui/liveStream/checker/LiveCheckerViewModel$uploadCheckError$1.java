package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerViewModel$uploadCheckError$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $errorMsg;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $taskRoomId;
    int label;
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel this$0;

    public LiveCheckerViewModel$uploadCheckError$1(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p1, com.yunke.api.live.model.LivePlatform p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$livePlatform = p2;
        this.$taskRoomId = p3;
        this.$errorMsg = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$uploadCheckError$1(this.this$0, this.$livePlatform, this.$taskRoomId, this.$errorMsg, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$uploadCheckError$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$uploadCheckError$1$1 v3_0 = new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$uploadCheckError$1$1(this.this$0, this.$livePlatform, this.$taskRoomId, this.$errorMsg, 0);
            this.label = 1;
            if (kotlinx.coroutines.m2.c(v3_0, this) == v0) {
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
