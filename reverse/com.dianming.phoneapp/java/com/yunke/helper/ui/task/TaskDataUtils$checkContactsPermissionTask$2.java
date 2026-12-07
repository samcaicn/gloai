package com.yunke.helper.ui.task;
public final class TaskDataUtils$checkContactsPermissionTask$2 implements com.hjq.permissions.e {
    final synthetic android.app.Activity a;

    TaskDataUtils$checkContactsPermissionTask$2(android.app.Activity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p18, boolean p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "permissions");
        super.a(p18, p19);
        android.app.Activity v4 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).Z(1).r(new com.yunke.common.dialog.DialogCommonText(v4, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.task.TaskDataUtils$checkContactsPermissionTask$2$onDenied$1(v4, p18), 1016, 0)).P();
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        String v3_3 = new StringBuilder();
        v3_3.append("An operation is not implemented: ");
        v3_3.append("Not yet implemented");
        throw new kotlin.NotImplementedError(v3_3.toString());
    }
}
