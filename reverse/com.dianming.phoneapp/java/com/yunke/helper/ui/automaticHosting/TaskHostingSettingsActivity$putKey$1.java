package com.yunke.helper.ui.automaticHosting;
public final class TaskHostingSettingsActivity$putKey$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity a;

    TaskHostingSettingsActivity$putKey$1(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        com.yunke.common.util.a.b(this.a, "保存限额失败，请重试");
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        this.a.finish();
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
        com.yunke.common.util.a.b(this.a, "网络异常，保存限额失败");
        this.a.finish();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
