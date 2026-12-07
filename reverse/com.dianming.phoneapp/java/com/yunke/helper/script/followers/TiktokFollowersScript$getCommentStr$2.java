package com.yunke.helper.script.followers;
public final class TiktokFollowersScript$getCommentStr$2 extends com.yunke.net.a {

    TiktokFollowersScript$getCommentStr$2()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p6)
    {
        super.onError(p6);
        String v0_0 = com.yunke.helper.script.Script.a;
        StringBuilder v1_4 = v0_0.n();
        String v2_3 = com.yunke.util.GsonUtils.a.d(p6);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("onError---getCommentContent--");
        v3_1.append(v2_3);
        com.yunke.util.j.c(v1_4, v3_1.toString());
        com.yunke.helper.script.followers.TiktokFollowersScript.e("");
        com.yunke.helper.script.followers.TiktokFollowersScript.f(0);
        String v0_1 = v0_0.n();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("获取评论内容失败");
        v1_3.append(p6);
        com.yunke.util.j.a(v0_1, v1_3.toString());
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
        com.yunke.helper.script.followers.TiktokFollowersScript.e("");
        com.yunke.helper.script.followers.TiktokFollowersScript.f(0);
        com.yunke.util.j.a(v2_2.n(), "获取评论内容失败");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        StringBuilder v1_2 = v0_0.n();
        String v2_4 = com.yunke.util.GsonUtils.a.d(p6);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---getCommentContent--");
        v3_1.append(v2_4);
        com.yunke.util.j.c(v1_2, v3_1.toString());
        if ((p6 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "10000")) && (p6.getData() != null))) {
            String v6_1 = p6.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "body.data");
            com.yunke.helper.script.followers.TiktokFollowersScript.e(((String) v6_1));
            com.yunke.helper.script.followers.TiktokFollowersScript.f(1);
            String v6_4 = v0_0.n();
            String v0_1 = com.yunke.helper.script.followers.TiktokFollowersScript.c();
            StringBuilder v1_6 = new StringBuilder();
            v1_6.append("获取评论内容");
            v1_6.append(v0_1);
            com.yunke.util.j.a(v6_4, v1_6.toString());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
