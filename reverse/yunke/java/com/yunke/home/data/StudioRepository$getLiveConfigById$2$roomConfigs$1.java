package com.yunke.home.data;
final class StudioRepository$getLiveConfigById$2$roomConfigs$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $roomId;
    int label;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$getLiveConfigById$2$roomConfigs$1(com.yunke.home.data.StudioRepository p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.StudioRepository$getLiveConfigById$2$roomConfigs$1(this.this$0, this.$roomId, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.StudioRepository$getLiveConfigById$2$roomConfigs$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.GetRoomDetailRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.home.data.StudioRepository.a(this.this$0);
            com.yunke.home.model.request.GetRoomDetailRequest v1_0 = new com.yunke.home.model.request.GetRoomDetailRequest(this.$roomId);
            this.label = 1;
            IllegalStateException v4_1 = v5_3.l(v1_0, this);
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
