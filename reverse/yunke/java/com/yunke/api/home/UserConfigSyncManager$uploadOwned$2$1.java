package com.yunke.api.home;
final class UserConfigSyncManager$uploadOwned$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic java.util.List $items;
    int label;

    public UserConfigSyncManager$uploadOwned$2$1(java.util.List p1, kotlin.coroutines.c p2)
    {
        this.$items = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p2)
    {
        return new com.yunke.api.home.UserConfigSyncManager$uploadOwned$2$1(this.$items, p2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.api.home.UserConfigSyncManager$uploadOwned$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.model.UploadUserConfigsRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.api.home.UserConfigSyncManager.b(com.yunke.api.home.UserConfigSyncManager.a);
            com.yunke.base.model.UploadUserConfigsRequest v1_0 = new com.yunke.base.model.UploadUserConfigsRequest(this.$items);
            this.label = 1;
            IllegalStateException v4_1 = v5_3.a(v1_0, this);
            if (v4_1 != v0) {
                return v4_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
                return p5;
            }
        }
    }
}
