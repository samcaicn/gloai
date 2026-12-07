package com.yunke.api.home;
final class UserConfigSyncManager$scheduleUpload$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.UserConfigSyncManager$Owner $owner;
    int label;

    public UserConfigSyncManager$scheduleUpload$1(com.yunke.api.home.UserConfigSyncManager$Owner p1, kotlin.coroutines.c p2)
    {
        this.$owner = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.api.home.UserConfigSyncManager$scheduleUpload$1(this.$owner, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.home.UserConfigSyncManager$scheduleUpload$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.home.UserConfigSyncManager$Owner v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(3000, this) != v0) {
                com.yunke.api.home.UserConfigSyncManager$Owner v1_0 = this.$owner;
                this.label = 2;
                if (com.yunke.api.home.UserConfigSyncManager.g(com.yunke.api.home.UserConfigSyncManager.a, v1_0, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p6);
            } else {
                if (v1_1 != 2) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(p6);
                }
            }
        }
        return kotlin.l.a;
    }
}
