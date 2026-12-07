package com.yunke.home.data;
final class StudioRepository$saveLiveConfig$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.studio.model.StudioLiveConfig $config;
    int label;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$saveLiveConfig$2(com.yunke.home.data.StudioRepository p1, com.yunke.api.studio.model.StudioLiveConfig p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$config = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.StudioRepository$saveLiveConfig$2(this.this$0, this.$config, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.StudioRepository$saveLiveConfig$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$saveLiveConfig$2$roomInfo$1 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p7);
            com.yunke.home.model.request.RoomInfo v7_6 = this.this$0;
            com.yunke.home.data.StudioRepository$saveLiveConfig$2$roomInfo$1 v1_4 = this.$config;
            this.label = 1;
            if (com.yunke.home.data.StudioRepository.e(v7_6, v1_4, this) != v0) {
                com.yunke.home.data.StudioRepository$saveLiveConfig$2$roomInfo$1 v1_3 = new com.yunke.home.data.StudioRepository$saveLiveConfig$2$roomInfo$1(this.this$0, com.yunke.home.data.StudioRepository.b(this.this$0, this.$config), 0);
                this.label = 2;
                p7 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v1_3, this, 1, 0);
                if (p7 == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p7);
            } else {
                if (v1_2 != 2) {
                    kotlin.Result v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        }
        return kotlin.Result.box-impl(kotlin.Result.constructor-impl(((com.yunke.home.model.request.RoomInfo) p7)));
    }
}
