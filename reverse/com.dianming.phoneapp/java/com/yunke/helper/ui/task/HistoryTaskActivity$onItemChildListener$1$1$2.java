package com.yunke.helper.ui.task;
public final class HistoryTaskActivity$onItemChildListener$1$1$2 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.task.HistoryTaskActivity a;
    final synthetic com.yunke.helper.entity.TaskMultiEntity b;

    HistoryTaskActivity$onItemChildListener$1$1$2(com.yunke.helper.ui.task.HistoryTaskActivity p1, com.yunke.helper.entity.TaskMultiEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        com.yunke.helper.ui.task.HistoryTaskActivity v2 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.task.HistoryTaskActivity$onItemChildListener$1$1$2$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "permissions");
        com.yunke.helper.ui.task.HistoryTaskActivity v1 = this.a;
        com.yunke.common.net.entity.TaskEntity v2 = this.b.getTaskEntity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "it.taskEntity");
        com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, v1, v2, 0, 4, 0);
        return;
    }
}
