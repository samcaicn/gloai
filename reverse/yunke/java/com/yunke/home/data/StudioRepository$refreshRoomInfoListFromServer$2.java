package com.yunke.home.data;
final class StudioRepository$refreshRoomInfoListFromServer$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$refreshRoomInfoListFromServer$2(com.yunke.home.data.StudioRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$2$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$2$1 v1_0 = new com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$2$1(this.this$0, new com.yunke.home.model.request.GetRoomRequest(1, 10, 1), 0);
            this.label = 1;
            IllegalStateException v5_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v1_0, this, 1, 0);
            if (v5_1 != v0) {
                return v5_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
                return p6;
            }
        }
    }
}
