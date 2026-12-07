package com.yunke.home.data;
final class StudioRepository$saveLiveConfig$2$roomInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic com.yunke.home.model.request.AddRoomRequest $roomConfig;
    int label;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$saveLiveConfig$2$roomInfo$1(com.yunke.home.data.StudioRepository p1, com.yunke.home.model.request.AddRoomRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomConfig = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.StudioRepository$saveLiveConfig$2$roomInfo$1(this.this$0, this.$roomConfig, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.StudioRepository$saveLiveConfig$2$roomInfo$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.AddRoomRequest v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.home.data.StudioRepository.a(this.this$0);
            com.yunke.home.model.request.AddRoomRequest v1_1 = this.$roomConfig;
            this.label = 1;
            IllegalStateException v3_1 = v4_3.j(v1_1, this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
