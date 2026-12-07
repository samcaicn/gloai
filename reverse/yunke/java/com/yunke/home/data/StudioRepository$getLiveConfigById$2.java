package com.yunke.home.data;
final class StudioRepository$getLiveConfigById$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomId;
    int label;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$getLiveConfigById$2(com.yunke.home.data.StudioRepository p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.StudioRepository$getLiveConfigById$2(this.this$0, this.$roomId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.StudioRepository$getLiveConfigById$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            com.yunke.home.model.response.RoomDetailConfig v6_1 = new com.yunke.home.data.StudioRepository$getLiveConfigById$2$roomConfigs$1(this.this$0, this.$roomId, 0);
            this.label = 1;
            p6 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v6_1, this, 1, 0);
            if (p6 == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                String v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        return com.yunke.base.utils.JsonUtils.a.d(((com.yunke.home.model.response.RoomDetailConfig) p6));
    }
}
