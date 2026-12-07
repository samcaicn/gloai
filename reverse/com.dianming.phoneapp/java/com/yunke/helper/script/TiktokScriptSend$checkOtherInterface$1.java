package com.yunke.helper.script;
public final class TiktokScriptSend$checkOtherInterface$1 extends com.yunke.net.a {

    TiktokScriptSend$checkOtherInterface$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p5)
    {
        String v2_1;
        super.onError(p5);
        String v0_1 = com.yunke.helper.script.Script.a.n();
        String v1 = 0;
        if (p5 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p5.getCode();
        }
        if (p5 != null) {
            v1 = p5.getMessage();
        }
        String v5_2 = new StringBuilder();
        v5_2.append("任务详情接口业务异常---code=");
        v5_2.append(v2_1);
        v5_2.append(", message=");
        v5_2.append(v1);
        com.yunke.util.j.c(v0_1, v5_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        String v3_2 = com.yunke.helper.script.Script.a.n();
        String v4_2 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("任务详情接口网络异常---");
        v0_2.append(v4_2);
        com.yunke.util.j.c(v3_2, v0_2.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        String v0_1 = com.yunke.helper.script.Script.a.n();
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("任务详情接口正常---");
        v1_2.append(v4_2);
        com.yunke.util.j.c(v0_1, v1_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
