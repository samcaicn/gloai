package com.yunke.home.ui.videobank.add.remote;
final class RemoteVideoViewModel$onFailure$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $name;
    int label;

    public RemoteVideoViewModel$onFailure$1(com.yunke.api.live.model.LivePlatform p1, String p2, kotlin.coroutines.c p3)
    {
        this.$livePlatform = p1;
        this.$name = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel$onFailure$1(this.$livePlatform, this.$name, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel$onFailure$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_5 = new IllegalStateException;
            v3_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_5;
        } else {
            kotlin.e.b(p4);
            com.yunke.base.YKAppContext v0_1 = com.yunke.base.YKAppContext.Companion.getContext();
            String v1_1 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(this.$livePlatform);
            IllegalStateException v3_1 = this.$name;
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v1_1);
            v2_1.append(":");
            v2_1.append(v3_1);
            v2_1.append(" 下载失败");
            com.android.lib.base.utils.l.a.d(v0_1, v2_1.toString());
            return kotlin.l.a;
        }
    }
}
