package com.yunke.helper.script;
public final class TokerTiktokVideoCityScript$getCommentStr$2 extends com.yunke.net.a {

    TokerTiktokVideoCityScript$getCommentStr$2()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p5)
    {
        super.onError(p5);
        com.yunke.helper.script.TokerTiktokVideoCityScript v0_2 = com.yunke.helper.script.Script.a.n();
        String v1_7 = com.yunke.util.GsonUtils.a.d(p5);
        String v2_2 = new StringBuilder();
        v2_2.append("onError---getCommentContent--");
        v2_2.append(v1_7);
        com.yunke.util.j.c(v0_2, v2_2.toString());
        com.yunke.helper.script.TokerTiktokVideoCityScript.e("");
        com.yunke.helper.script.TokerTiktokVideoCityScript.f(0);
        if ((p5 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "20004")) && (p5.getMessage() != null))) {
            com.yunke.helper.script.TokerTiktokVideoCityScript.a(com.yunke.helper.script.TokerTiktokVideoCityScript.a, p5.getMessage());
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
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "onFailure---getCommentContent--");
        com.yunke.helper.script.TokerTiktokVideoCityScript.e("");
        com.yunke.helper.script.TokerTiktokVideoCityScript.f(0);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript v0_3 = com.yunke.helper.script.Script.a.n();
        String v1_4 = com.yunke.util.GsonUtils.a.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("---getCommentContent--");
        v2_1.append(v1_4);
        com.yunke.util.j.c(v0_3, v2_1.toString());
        if ((p5 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "10000")) || (p5.getData() == null))) {
            if ((p5 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "20004")) && (p5.getMessage() != null))) {
                com.yunke.helper.script.TokerTiktokVideoCityScript.a(com.yunke.helper.script.TokerTiktokVideoCityScript.a, p5.getMessage());
            }
            return;
        } else {
            String v5_2 = p5.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "body.data");
            com.yunke.helper.script.TokerTiktokVideoCityScript.e(((String) v5_2));
            com.yunke.helper.script.TokerTiktokVideoCityScript.f(1);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
