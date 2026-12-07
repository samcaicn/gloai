package com.yunke.helper.script.growupnew;
public final class WeChatGrowUpBaseScript$postHistoryLog$2 extends com.yunke.net.a {

    WeChatGrowUpBaseScript$postHistoryLog$2()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p4)
    {
        super.onError(p4);
        if (p4 != null) {
            String v0_1 = com.yunke.helper.script.Script.a.n();
            String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("postHistoryLog==");
            v1_2.append(v4_2);
            com.yunke.util.j.a(v0_1, v1_2.toString());
            return;
        } else {
            return;
        }
    }

    public void b(com.yunke.entity.YunkeStatusEntity p4)
    {
        if (p4 != null) {
            String v0_1 = com.yunke.helper.script.Script.a.n();
            String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("postHistoryLog==");
            v1_2.append(v4_2);
            com.yunke.util.j.a(v0_1, v1_2.toString());
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "postHistoryLog==failure");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
