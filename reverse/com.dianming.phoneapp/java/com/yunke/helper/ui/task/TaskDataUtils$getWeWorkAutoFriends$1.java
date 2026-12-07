package com.yunke.helper.ui.task;
public final class TaskDataUtils$getWeWorkAutoFriends$1 extends com.yunke.net.a {
    final synthetic android.app.Activity a;
    final synthetic int b;
    final synthetic com.yunke.common.net.entity.TaskEntity c;
    final synthetic String d;

    TaskDataUtils$getWeWorkAutoFriends$1(android.app.Activity p1, int p2, com.yunke.common.net.entity.TaskEntity p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.util.f.a("onError！");
        com.yunke.common.utils.f.a();
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p7)
    {
        if ((p7 == null) || ((p7.getData() == null) || (p7.getData().size() <= 0))) {
            com.yunke.helper.util.f.a("好友标签数据为空！");
            com.yunke.helper.a0.n().p().x0(134, this.d, 0, "", 0);
            com.yunke.helper.task.TaskId.get().mTaskKey = "";
            return;
        } else {
            int v1_2;
            java.util.List v7_3 = p7.getData();
            if (v7_3.size() >= this.b) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
            com.yunke.helper.task.m4.W4(this.a, v7_3, v1_2, this.c);
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.util.f.a("网络错误！");
        com.yunke.common.utils.f.a();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
