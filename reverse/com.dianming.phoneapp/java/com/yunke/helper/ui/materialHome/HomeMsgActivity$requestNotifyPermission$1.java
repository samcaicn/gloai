package com.yunke.helper.ui.materialHome;
public final class HomeMsgActivity$requestNotifyPermission$1 implements com.hjq.permissions.e {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic com.yunke.helper.ui.materialHome.HomeMsgActivity b;

    HomeMsgActivity$requestNotifyPermission$1(kotlin.jvm.functions.Function1 p1, com.yunke.helper.ui.materialHome.HomeMsgActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        com.yunke.helper.ui.materialHome.HomeMsgActivity v2 = this.b;
        new com.lxj.xpopup.XPopup$Builder(this.b).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机通知权限", "开启手机通知权限,才能接收消息通知，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.materialHome.HomeMsgActivity$requestNotifyPermission$1$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "permissions");
        this.a.invoke(Boolean.TRUE);
        return;
    }
}
