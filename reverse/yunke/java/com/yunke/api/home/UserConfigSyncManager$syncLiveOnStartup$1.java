package com.yunke.api.home;
final class UserConfigSyncManager$syncLiveOnStartup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public UserConfigSyncManager$syncLiveOnStartup$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.api.home.UserConfigSyncManager$syncLiveOnStartup$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.home.UserConfigSyncManager$syncLiveOnStartup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.home.UserConfigSyncManager$Owner v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            this.label = 1;
            if (com.yunke.api.home.UserConfigSyncManager.e(com.yunke.api.home.UserConfigSyncManager.a, this) != v0) {
                this.label = 2;
                if (com.yunke.api.home.UserConfigSyncManager.g(com.yunke.api.home.UserConfigSyncManager.a, com.yunke.api.home.UserConfigSyncManager$Owner.LIVE, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p5);
            } else {
                if (v1_1 != 2) {
                    kotlin.l v4_2 = new IllegalStateException;
                    v4_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_2;
                } else {
                    kotlin.e.b(p5);
                }
            }
        }
        return kotlin.l.a;
    }
}
