package com.yunke.helper.ui.materialHome;
public final class HomeTaskDetailsActivity$startTask$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.common.net.entity.TaskEntity a;
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity b;
    final synthetic android.app.Activity c;

    HomeTaskDetailsActivity$startTask$1(com.yunke.common.net.entity.TaskEntity p1, com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p2, android.app.Activity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        android.app.Activity v2 = this.c;
        new com.lxj.xpopup.XPopup$Builder(this.c).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$startTask$1$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.a.getTaskType(), "17")) {
            com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, this.c, this.a, 0, 4, 0);
            return;
        } else {
            if (!this.a.isAiMaterial()) {
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v14_6 = this.a.getMaterial().getMsgs();
                if ((v14_6 == null) || (v14_6.isEmpty())) {
                    com.yunke.common.util.a.b(this.b, "唤醒素材异常");
                    return;
                }
            }
            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v1 = this.b;
            com.yunke.common.net.entity.TaskEntity v2 = this.a;
            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v14_10 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.R(v1).u().getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v14_10);
            com.yunke.helper.ui.task.TaskDataUtils.Y(com.yunke.helper.ui.task.TaskDataUtils.a, v1, v2, ((java.util.List) v14_10), 0, 8, 0);
            return;
        }
    }
}
