package com.yunke.home.data;
final class StudioRepository$saveRoomScript$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic Long $goodsId;
    final synthetic String $roomId;
    int label;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$saveRoomScript$2(String p1, String p2, Long p3, com.yunke.home.data.StudioRepository p4, kotlin.coroutines.c p5)
    {
        this.$roomId = p1;
        this.$content = p2;
        this.$goodsId = p3;
        this.this$0 = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.StudioRepository$saveRoomScript$2(this.$roomId, this.$content, this.$goodsId, this.this$0, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.StudioRepository$saveRoomScript$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p11);
            String v11_2 = new com.yunke.home.data.StudioRepository$saveRoomScript$2$1(this.this$0, new com.yunke.home.model.request.AddScriptRequest(this.$roomId, this.$content, this.$goodsId, 0, 8, 0), 0);
            this.label = 1;
            if (com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v11_2, this, 1, 0) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.Result v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                kotlin.e.b(p11);
            }
        }
        return kotlin.Result.box-impl(kotlin.Result.constructor-impl(kotlin.l.a));
    }
}
