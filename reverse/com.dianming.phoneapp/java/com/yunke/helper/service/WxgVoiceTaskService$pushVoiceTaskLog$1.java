package com.yunke.helper.service;
public final class WxgVoiceTaskService$pushVoiceTaskLog$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WxgVoiceTaskService a;

    WxgVoiceTaskService$pushVoiceTaskLog$1(com.yunke.helper.service.WxgVoiceTaskService p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        com.yunke.helper.script.Script v3_3;
        super.onError(p3);
        if (p3 == null) {
            v3_3 = 0;
        } else {
            v3_3 = p3.getMessage();
        }
        int v0_2 = new StringBuilder();
        v0_2.append("---pushVoiceTaskLog---onError--");
        v0_2.append(v3_3);
        com.yunke.util.j.d(v0_2.toString());
        com.yunke.helper.script.Script.a.U(0);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        com.yunke.util.j.d("---pushVoiceTaskLog---onSuccess--上传成功，去获取下一个待发送内容");
        this.a.b();
        return;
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
        com.yunke.util.j.d("---pushVoiceTaskLog---onFailure");
        com.yunke.helper.script.Script.a.U(0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
