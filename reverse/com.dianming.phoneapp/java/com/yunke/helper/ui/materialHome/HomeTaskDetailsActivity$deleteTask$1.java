package com.yunke.helper.ui.materialHome;
public final class HomeTaskDetailsActivity$deleteTask$1 extends com.yunke.net.a {
    final synthetic android.app.Activity a;

    HomeTaskDetailsActivity$deleteTask$1(android.app.Activity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.SuccessBooleanEntity p2)
    {
        super.onError(p2);
        if ((p2 == null) || (!p2.isSuccess())) {
            com.yunke.common.util.a.b(this.a, "删除失败!");
            return;
        } else {
            com.yunke.util.LogUtils.a.c("---删除成功---");
            this.a.finish();
            return;
        }
    }

    public void b(com.yunke.common.net.entity.SuccessBooleanEntity p1)
    {
        this.a.finish();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.SuccessBooleanEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.common.util.a.b(this.a, "网络异常!");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.SuccessBooleanEntity) p1));
        return;
    }
}
