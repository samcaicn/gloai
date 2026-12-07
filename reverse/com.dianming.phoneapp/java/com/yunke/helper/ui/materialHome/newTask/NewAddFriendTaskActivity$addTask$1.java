package com.yunke.helper.ui.materialHome.newTask;
public final class NewAddFriendTaskActivity$addTask$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity a;

    NewAddFriendTaskActivity$addTask$1(com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        String v2_3;
        super.onError(p2);
        if (p2 == null) {
            v2_3 = 0;
        } else {
            v2_3 = p2.getMessage();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_3, "操作成功")) {
            com.yunke.helper.util.f.a("创建失败!");
            return;
        } else {
            com.yunke.helper.util.f.a("创建成功");
            this.a.finish();
            return;
        }
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        com.yunke.helper.util.f.a("创建成功");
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
        com.yunke.helper.util.f.a("网络异常!");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
