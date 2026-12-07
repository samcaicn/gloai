package com.yunke.helper.script;
public final class TokerTiktokVideoScript$getCommentStr$2 extends com.yunke.net.a {

    TokerTiktokVideoScript$getCommentStr$2()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p6)
    {
        super.onError(p6);
        String v0_0 = com.yunke.helper.script.Script.a;
        StringBuilder v1_1 = v0_0.n();
        String v2_8 = com.yunke.util.GsonUtils.a.d(p6);
        String v3_2 = new StringBuilder();
        v3_2.append("onError---getCommentContent--");
        v3_2.append(v2_8);
        com.yunke.util.j.c(v1_1, v3_2.toString());
        com.yunke.helper.script.TokerTiktokVideoScript.h("");
        com.yunke.helper.script.TokerTiktokVideoScript.i(0);
        if ((p6 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "20004")) && (p6.getMessage() != null))) {
            com.yunke.helper.script.TokerTiktokVideoScript.a(com.yunke.helper.script.TokerTiktokVideoScript.a, p6.getMessage());
            String v6_2 = v0_0.n();
            String v0_1 = com.yunke.helper.script.TokerTiktokVideoScript.d();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("notAiMsg----");
            v1_3.append(v0_1);
            com.yunke.util.j.a(v6_2, v1_3.toString());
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
        String v2_2 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.c(v2_2.n(), "onFailure---getCommentContent--");
        com.yunke.helper.script.TokerTiktokVideoScript.h("");
        com.yunke.helper.script.TokerTiktokVideoScript.i(0);
        com.yunke.util.j.a(v2_2.n(), "notAiMsg----2222");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        StringBuilder v1_2 = v0_0.n();
        String v2_5 = com.yunke.util.GsonUtils.a.d(p6);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---getCommentContent--");
        v3_1.append(v2_5);
        com.yunke.util.j.c(v1_2, v3_1.toString());
        if ((p6 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "10000")) || (p6.getData() == null))) {
            if ((p6 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "20004")) && (p6.getMessage() != null))) {
                com.yunke.helper.script.TokerTiktokVideoScript.a(com.yunke.helper.script.TokerTiktokVideoScript.a, p6.getMessage());
                String v6_2 = v0_0.n();
                String v0_1 = com.yunke.helper.script.TokerTiktokVideoScript.d();
                StringBuilder v1_9 = new StringBuilder();
                v1_9.append("notAiMsg----");
                v1_9.append(v0_1);
                com.yunke.util.j.a(v6_2, v1_9.toString());
            }
            return;
        } else {
            String v6_3 = p6.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "body.data");
            com.yunke.helper.script.TokerTiktokVideoScript.h(((String) v6_3));
            com.yunke.helper.script.TokerTiktokVideoScript.i(1);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
