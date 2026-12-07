package com.yunke.helper.ui.task;
public final class TaskDataUtils$executeTask$19 implements com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog$OnClickListener {
    final synthetic com.yunke.common.net.entity.TaskEntity a;
    final synthetic android.app.Activity b;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef c;
    final synthetic boolean d;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef e;
    final synthetic boolean f;

    TaskDataUtils$executeTask$19(com.yunke.common.net.entity.TaskEntity p1, android.app.Activity p2, kotlin.jvm.internal.Ref$ObjectRef p3, boolean p4, kotlin.jvm.internal.Ref$BooleanRef p5, boolean p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public void a(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "time");
        com.yunke.common.utils.b0.q("key_task_add_friend_interval", Integer.parseInt(p11));
        this.a.setIntervalTime(Integer.parseInt(p11));
        android.app.Activity v2 = this.b;
        com.yunke.common.net.entity.TaskEntity v11_2 = this.c.element;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "addFriendInfo");
        com.yunke.common.net.entity.TaskEntity v4 = this.a;
        com.yunke.helper.ui.task.TaskDataUtils.a.V(v2, ((java.util.List) v11_2), v4, this.d, v4.getSearchType(), this.e.element, this.f, this.a.getWechatIndex());
        return;
    }

    public void b()
    {
        com.yunke.common.utils.b0.q("key_task_add_friend_interval", 0);
        this.a.setIntervalTime(0);
        android.app.Activity v3 = this.b;
        com.yunke.common.net.entity.TaskEntity v0_5 = this.c.element;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "addFriendInfo");
        com.yunke.common.net.entity.TaskEntity v5 = this.a;
        com.yunke.helper.ui.task.TaskDataUtils.a.V(v3, ((java.util.List) v0_5), v5, this.d, v5.getSearchType(), this.e.element, this.f, this.a.getWechatIndex());
        return;
    }
}
