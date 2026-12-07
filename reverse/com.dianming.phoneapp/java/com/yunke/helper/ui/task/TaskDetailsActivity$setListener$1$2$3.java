package com.yunke.helper.ui.task;
public final class TaskDetailsActivity$setListener$1$2$3 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.task.TaskDetailsActivity a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;

    TaskDetailsActivity$setListener$1$2$3(com.yunke.helper.ui.task.TaskDetailsActivity p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        com.yunke.helper.ui.task.TaskDetailsActivity v2 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.task.TaskDetailsActivity$setListener$1$2$3$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "permissions");
        com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, this.a, this.b, 0, 4, 0);
        this.a.finish();
        return;
    }
}
