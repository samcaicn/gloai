package com.yunke.helper.ui.task;
public final class TaskDataUtils$checkContactsPermissionTask$1 implements com.hjq.permissions.e {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;
    final synthetic boolean c;
    final synthetic boolean d;

    TaskDataUtils$checkContactsPermissionTask$1(android.app.Activity p1, com.yunke.common.net.entity.TaskEntity p2, boolean p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        super.a(p2, p3);
        return;
    }

    public void b(java.util.List p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "permissions");
        com.yunke.util.j.c("wxz", "checkContactsPermissionTask--22222");
        com.yunke.helper.ui.task.TaskDataUtils.a(com.yunke.helper.ui.task.TaskDataUtils.a, this.a, this.b, this.c, this.d);
        return;
    }
}
