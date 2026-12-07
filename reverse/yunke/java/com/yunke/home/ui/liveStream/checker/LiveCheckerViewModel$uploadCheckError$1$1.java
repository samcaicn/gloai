package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerViewModel$uploadCheckError$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $errorMsg;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $taskRoomId;
    int label;
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel this$0;

    public LiveCheckerViewModel$uploadCheckError$1$1(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p1, com.yunke.api.live.model.LivePlatform p2, String p3, String p4, kotlin.coroutines.c p5)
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
        return new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$uploadCheckError$1$1(this.this$0, this.$livePlatform, this.$taskRoomId, this.$errorMsg, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$uploadCheckError$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p13);
                timber.log.Timber$b v13_5 = com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.c(this.this$0);
                String v6 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());
                String v7 = this.$livePlatform.getNameStr();
                String v1_3 = com.yunke.base.utils.j.a;
                String v3_3 = v1_3.b();
                String v1_4 = v1_3.c();
                com.yunke.api.live.model.ErrorRequest v4_2 = new StringBuilder();
                v4_2.append(v3_3);
                v4_2.append("/");
                v4_2.append(v1_4);
                String v9 = v4_2.toString();
                String v5 = this.$taskRoomId;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6);
                com.yunke.api.live.model.ErrorRequest v4_4 = new com.yunke.api.live.model.ErrorRequest(v5, v6, v7, "open_live", v9, this.$errorMsg, 0);
                this.label = 1;
                if (v13_5.j0(v4_4, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v12_2 = new IllegalStateException;
                    v12_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_2;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (String v0_1) {
            timber.log.Timber.a.v("checker").s(v0_1);
        }
        return kotlin.l.a;
    }
}
