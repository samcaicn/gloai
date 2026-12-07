package com.yunke.helper.task.data;
 class e$d extends com.yunke.net.a {
    final synthetic com.yunke.common.net.entity.TaskEntity a;

    e$d(com.yunke.common.net.entity.TaskEntity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        super.onError(p3);
        if (com.yunke.helper.task.TaskId.get().mCurrentId < 0) {
            com.yunke.helper.task.TaskId.get().mTaskKey = "";
        }
        android.widget.Toast v3_1 = new StringBuilder();
        v3_1.append("获取任务数据失败，前往任务列表手动执行！ ");
        v3_1.append(this.a.getTaskKey());
        com.yunke.util.j.c("wxz", v3_1.toString());
        android.widget.Toast.makeText(com.yunke.helper.a0.n().p().a(), "获取任务数据失败，前往任务列表手动执行", 0).show();
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p7)
    {
        if ((p7 == null) || ((p7.getData() == null) || (p7.getData().size() <= 0))) {
            if (com.yunke.helper.task.TaskId.get().mCurrentId < 0) {
                com.yunke.helper.task.TaskId.get().mTaskKey = "";
            }
            java.util.List v7_5 = new StringBuilder();
            v7_5.append("好友标签数据为空！ ");
            v7_5.append(this.a.getTaskKey());
            v7_5.append("m  直接完成任务 然后下一个");
            com.yunke.util.j.c("wxz", v7_5.toString());
            com.yunke.helper.a0.n().p().x0(134, this.a.getTaskKey(), 0, "", 0);
            com.yunke.helper.a0.n().p().e0();
            com.yunke.helper.task.data.e.a();
            return;
        } else {
            int v0_10;
            java.util.List v7_11 = p7.getData();
            if (v7_11.size() >= 100) {
                v0_10 = 0;
            } else {
                v0_10 = 1;
            }
            com.yunke.helper.task.m4.Y4(0, v7_11, v0_10, this.a);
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
        super.onFailure(p2, p3);
        if (com.yunke.helper.task.TaskId.get().mCurrentId < 0) {
            com.yunke.helper.task.TaskId.get().mTaskKey = "";
        }
        android.widget.Toast v2_1 = new StringBuilder();
        v2_1.append("当前网络异常，请确认网络后，前往任务列表手动执行！ ");
        v2_1.append(this.a.getTaskKey());
        com.yunke.util.j.c("wxz", v2_1.toString());
        android.widget.Toast.makeText(com.yunke.helper.a0.n().p().a(), "当前网络异常，请确认网络后，前往任务列表手动执行", 0).show();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
