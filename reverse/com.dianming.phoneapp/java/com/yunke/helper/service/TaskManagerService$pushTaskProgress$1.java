package com.yunke.helper.service;
public final class TaskManagerService$pushTaskProgress$1 extends com.yunke.net.a {
    final synthetic com.yunke.repository.db.table.TaskAddFriendModel a;
    final synthetic com.yunke.helper.service.TaskManagerService b;

    TaskManagerService$pushTaskProgress$1(com.yunke.repository.db.table.TaskAddFriendModel p1, com.yunke.helper.service.TaskManagerService p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        this.a.setPush_status(1);
        com.yunke.repository.db.AppDB.Companion.get(this.b).getTaskAddFriendDao().taskAddFriendUpdateTaskPushStatus(this.a);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
