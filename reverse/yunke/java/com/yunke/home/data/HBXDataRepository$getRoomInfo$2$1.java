package com.yunke.home.data;
final class HBXDataRepository$getRoomInfo$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    int label;
    final synthetic com.yunke.home.data.HBXDataRepository this$0;

    public HBXDataRepository$getRoomInfo$2$1(com.yunke.home.data.HBXDataRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HBXDataRepository$getRoomInfo$2$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HBXDataRepository$getRoomInfo$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.HBRoomInfoRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.home.data.HBXDataRepository.a(this.this$0);
            com.yunke.home.model.request.HBRoomInfoRequest v1_0 = new com.yunke.home.model.request.HBRoomInfoRequest();
            this.label = 1;
            IllegalStateException v3_1 = v4_3.a(v1_0, this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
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
