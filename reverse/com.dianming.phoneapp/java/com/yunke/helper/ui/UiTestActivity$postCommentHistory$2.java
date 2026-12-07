package com.yunke.helper.ui;
public final class UiTestActivity$postCommentHistory$2 extends com.yunke.net.a {

    UiTestActivity$postCommentHistory$2()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送记录失败");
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
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送记录失败");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p2)
    {
        if ((p2 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p2.getCode(), "10000"))) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送记录成功");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
