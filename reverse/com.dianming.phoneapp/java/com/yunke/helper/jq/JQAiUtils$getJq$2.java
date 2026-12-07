package com.yunke.helper.jq;
public final class JQAiUtils$getJq$2 extends com.yunke.net.a {

    JQAiUtils$getJq$2()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p6)
    {
        super.onError(p6);
        if ((p6 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "200"))) {
            String v0_5 = com.yunke.util.GsonUtils.a;
            String v1_0 = new com.yunke.repository.model.SZYGTWOKEYModel(0, 0, 3, 0);
            String v2_3 = ((com.yunke.repository.model.SZYGTWOKEYModel) p6.getData()).getKey();
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("Bearer ");
            v3_2.append(v2_3);
            v1_0.setKey(v3_2.toString());
            v1_0.setExpires_at(((com.yunke.repository.model.SZYGTWOKEYModel) p6.getData()).getExpires_at());
            com.yunke.common.utils.b0.s("key_szyg_2_0_jq", v0_5.d(v1_0));
            String v6_2 = v0_5.d(p6.getData());
            String v0_2 = new StringBuilder();
            v0_2.append("保存");
            v0_2.append(v6_2);
            com.yunke.util.j.c("JQAiUtils", v0_2.toString());
        }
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
        com.yunke.util.j.c("JQAiUtils", "失败");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        if (p6 != null) {
            String v0_0 = com.yunke.util.GsonUtils.a;
            String v1_3 = new com.yunke.repository.model.SZYGTWOKEYModel(0, 0, 3, 0);
            String v2_0 = ((com.yunke.repository.model.SZYGTWOKEYModel) p6.getData()).getKey();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("Bearer ");
            v3_1.append(v2_0);
            v1_3.setKey(v3_1.toString());
            v1_3.setExpires_at(((com.yunke.repository.model.SZYGTWOKEYModel) p6.getData()).getExpires_at());
            com.yunke.common.utils.b0.s("key_szyg_2_0_jq", v0_0.d(v1_3));
            String v6_2 = v0_0.d(p6.getData());
            String v0_2 = new StringBuilder();
            v0_2.append("保存");
            v0_2.append(v6_2);
            com.yunke.util.j.c("JQAiUtils", v0_2.toString());
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
