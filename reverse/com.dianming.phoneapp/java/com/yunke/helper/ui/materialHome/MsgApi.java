package com.yunke.helper.ui.materialHome;
public final class MsgApi {
    public static final com.yunke.helper.ui.materialHome.MsgApi a = None;
    public static final String b = "10000";
    private static final long c = 20000;
    public static final int d;

    static MsgApi()
    {
        com.yunke.helper.ui.materialHome.MsgApi.a = new com.yunke.helper.ui.materialHome.MsgApi();
        return;
    }

    private MsgApi()
    {
        return;
    }

    public final Object a(retrofit2.Call p1, kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.utils.CallAwaitKt.awaitBody(p1, p2);
    }

    public final Object b(kotlin.coroutines.Continuation p3)
    {
        retrofit2.Call v0_1 = com.yunke.common.net.d.witchNewWxz().Y2();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "witchNewWxz().getArticleStats()");
        return this.a(v0_1, p3);
    }

    public final Object c(int p5, int p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.ui.materialHome.MsgApi$getMsgList$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.materialHome.MsgApi$getMsgList$1)) {
            v0_2 = new com.yunke.helper.ui.materialHome.MsgApi$getMsgList$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.materialHome.MsgApi$getMsgList$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.materialHome.MsgApi$getMsgList$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.materialHome.MsgApi$getMsgList$1) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.entity.YunkeDataEntity v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.entity.YunkeDataEntity v7_3 = new com.yunke.helper.ui.materialHome.MsgApi$getMsgList$2(p5, p6, 0);
            v0_2.c = 1;
            v7_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v7_3, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.entity.YunkeDataEntity v7_4 = ((com.yunke.entity.YunkeDataEntity) v7_1);
        if (v7_4 == null) {
            throw new java.io.IOException("消息列表请求超时");
        } else {
            return v7_4;
        }
    }

    public final Object d(kotlin.coroutines.Continuation p3)
    {
        retrofit2.Call v0_1 = com.yunke.common.net.d.witchNewWxz().o(new com.yunke.common.net.request.EmptyBody());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "witchNewWxz().getReadCount(EmptyBody())");
        return this.a(v0_1, p3);
    }

    public final Object e(String p3, kotlin.coroutines.Continuation p4)
    {
        Object v3_3 = com.yunke.common.net.d.witchNewWxz().Y1(new com.yunke.common.net.request.IdBody().id(p3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "witchNewWxz().readNotify(IdBody().id(id))");
        return this.a(v3_3, p4);
    }
}
