package com.yunke.helper.service;
public final class WxgVoiceTaskService$getNewVoiceTask$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WxgVoiceTaskService a;

    WxgVoiceTaskService$getNewVoiceTask$1(com.yunke.helper.service.WxgVoiceTaskService p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        com.yunke.helper.script.Script v3_3;
        super.onError(p3);
        if (p3 == null) {
            v3_3 = 0;
        } else {
            v3_3 = p3.getMessage();
        }
        int v0_3 = new StringBuilder();
        v0_3.append("---getNewVoiceTask---onError-");
        v0_3.append(v3_3);
        com.yunke.util.j.c("WxgVoiceTaskService", v0_3.toString());
        com.yunke.helper.script.Script.a.U(0);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p5)
    {
        com.yunke.helper.service.WxgVoiceTaskService v0_0 = com.yunke.util.GsonUtils.a;
        String v1_2 = v0_0.d(p5);
        String v2_3 = new StringBuilder();
        v2_3.append("---getNewVoiceTask---获取正常--");
        v2_3.append(v1_2);
        com.yunke.util.j.c("WxgVoiceTaskService", v2_3.toString());
        if (p5 != null) {
            String v1_0 = p5.getData();
            if ((v1_0 != null) && (!v1_0.isEmpty())) {
                com.yunke.common.net.entity.WxgVoiceTaskEntity v5_1 = p5.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "body.data");
                com.yunke.common.net.entity.WxgVoiceTaskEntity v5_3 = ((com.yunke.common.net.entity.WxgVoiceTaskEntity) kotlin.collections.CollectionsKt.last(v5_1));
                com.yunke.helper.service.WxgVoiceTaskService v0_1 = v0_0.d(v5_3);
                String v1_5 = new StringBuilder();
                v1_5.append("---当前准备执行的entity--");
                v1_5.append(v0_1);
                com.yunke.util.j.d(v1_5.toString());
                com.yunke.helper.service.WxgVoiceTaskService v0_3 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "wxgVoiceTaskEntity");
                v0_3.a(v0_3, v5_3);
                return;
            }
        }
        com.yunke.helper.script.Script.a.U(0);
        com.yunke.util.j.d("---接口获取正常，但是没数据了，重置一下状态");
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
        com.yunke.util.j.d("---getNewVoiceTask---onFailure");
        com.yunke.helper.script.Script.a.U(0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
