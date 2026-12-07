package com.yunke.rpa.business.scripts.custom;
final class CustomLivePlatformHandler$onFoundLiveStartSuccess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    int label;

    public CustomLivePlatformHandler$onFoundLiveStartSuccess$1(com.yunke.api.live.model.LivePlatform p1, kotlin.coroutines.c p2)
    {
        this.$livePlatform = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$onFoundLiveStartSuccess$1(this.$livePlatform, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$onFoundLiveStartSuccess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_6 = new IllegalStateException;
            v3_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_6;
        } else {
            kotlin.e.b(p4);
            com.yunke.base.YKAppContext v0_1 = com.yunke.base.YKAppContext.Companion.getContext();
            IllegalStateException v3_2 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(this.$livePlatform);
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("检测到【");
            v1_1.append(v3_2);
            v1_1.append("】已开启");
            com.android.lib.base.utils.l.a.d(v0_1, v1_1.toString());
            return kotlin.l.a;
        }
    }
}
