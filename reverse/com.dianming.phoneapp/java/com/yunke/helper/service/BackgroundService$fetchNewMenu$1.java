package com.yunke.helper.service;
public final class BackgroundService$fetchNewMenu$1 extends com.yunke.net.a {

    BackgroundService$fetchNewMenu$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("--BackgroundService--fetchNewMenu--onError--");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p4)
    {
        com.yunke.helper.utils.FunctionConfigHelper v0_4 = com.yunke.util.GsonUtils.a.d(p4);
        String v1_3 = new StringBuilder();
        v1_3.append("--BackgroundService--fetchNewMenu--onSuccess--");
        v1_3.append(v0_4);
        com.yunke.util.j.d(v1_3.toString());
        if (p4 != null) {
            com.yunke.helper.utils.FunctionConfigHelper v0_1 = p4.getData();
            if ((v0_1 != null) && ((v0_1.isEmpty() ^ 1) == 1)) {
                java.util.List v4_1 = p4.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.data");
                com.yunke.helper.utils.FunctionConfigHelper.a.o(v4_1);
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.d("--BackgroundService--fetchNewMenu--onFailure--");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
