package com.yunke.helper.ui.materialHome;
public final class HomeTaskDetailsActivity$onClick$2$2 implements com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;

    HomeTaskDetailsActivity$onClick$2$2(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "time");
        com.yunke.common.utils.b0.q("key_task_add_friend_interval", Integer.parseInt(p4));
        com.yunke.helper.ui.task.TaskDataUtils.a.R(this.a, this.b, 1);
        if (com.hjq.permissions.g0.j(this.a, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) {
            this.a.finish();
        }
        return;
    }

    public void b()
    {
        com.yunke.common.utils.b0.q("key_task_add_friend_interval", 0);
        com.yunke.helper.ui.task.TaskDataUtils.a.R(this.a, this.b, 1);
        if (com.hjq.permissions.g0.j(this.a, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) {
            this.a.finish();
        }
        return;
    }
}
