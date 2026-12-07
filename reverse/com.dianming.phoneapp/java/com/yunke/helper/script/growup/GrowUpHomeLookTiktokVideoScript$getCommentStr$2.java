package com.yunke.helper.script.growup;
public final class GrowUpHomeLookTiktokVideoScript$getCommentStr$2 extends com.yunke.net.a {

    GrowUpHomeLookTiktokVideoScript$getCommentStr$2()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.b("");
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.c(0);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取评论内容失败");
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
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.b("");
        com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.c(0);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取评论内容失败");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        if ((p4 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "10000")) && (p4.getData() != null))) {
            String v4_1 = p4.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.data");
            com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.b(((String) v4_1));
            com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.c(1);
            String v4_5 = com.yunke.helper.script.Script.a.n();
            String v0_2 = com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript.a();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("获取评论内容");
            v1_1.append(v0_2);
            com.yunke.util.j.a(v4_5, v1_1.toString());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
