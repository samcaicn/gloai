package com.yunke.rpa.business.scripts.custom;
final class CustomLivePlatformHandler$startMonitor$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $packageName;
    int label;
    final synthetic com.yunke.rpa.business.scripts.custom.b this$0;

    public CustomLivePlatformHandler$startMonitor$1(com.yunke.rpa.business.scripts.custom.b p1, com.yunke.api.live.model.LivePlatform p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$livePlatform = p2;
        this.$packageName = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$startMonitor$1(this.this$0, this.$livePlatform, this.$packageName, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$startMonitor$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.yunke.api.live.model.LivePlatform v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_2 = this.label;
        if (v1_2 == 0) {
            kotlin.e.b(p10);
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$startMonitor$1$1(this.$livePlatform, 0), 3, 0);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(5000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                kotlin.e.b(p10);
            }
        }
        this.this$0.b(this.$livePlatform, this.$packageName);
        return kotlin.l.a;
    }
}
