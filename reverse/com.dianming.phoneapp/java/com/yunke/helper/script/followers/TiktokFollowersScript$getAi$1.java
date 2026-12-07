package com.yunke.helper.script.followers;
public final class TiktokFollowersScript$getAi$1 extends com.yunke.net.a {

    TiktokFollowersScript$getAi$1()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "onError---getAiReply 2 ");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "onFailure---getAiReply 1");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        String v2_0;
        String v0_0 = com.yunke.helper.script.Script.a;
        StringBuilder v1_0 = v0_0.n();
        if (p6 == null) {
            v2_0 = 0;
        } else {
            String v2_5 = ((com.yunke.repository.model.TiktokFollowersGetBatchIdModel) p6.getData());
            if (v2_5 == null) {
            } else {
                v2_0 = v2_5.getBatchId();
            }
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("getAiReply  data=");
        v3_1.append(v2_0);
        v3_1.append(" ");
        com.yunke.util.j.a(v1_0, v3_1.toString());
        if ((p6 != null) && (p6.getData() != null)) {
            com.yunke.helper.script.followers.TiktokFollowersScript.d(((com.yunke.repository.model.TiktokFollowersGetBatchIdModel) p6.getData()).getBatchId());
            String v6_4 = v0_0.n();
            String v0_1 = com.yunke.helper.script.followers.TiktokFollowersScript.b();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("getCommentStr11----");
            v1_3.append(v0_1);
            com.yunke.util.j.a(v6_4, v1_3.toString());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
