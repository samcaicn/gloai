package com.yunke.helper.utils;
public final class AddMaterialNewsUtil$requestMediaPermissions$2$1$1 implements com.hjq.permissions.e {
    final synthetic kotlinx.coroutines.CancellableContinuation a;
    final synthetic android.app.Activity b;

    AddMaterialNewsUtil$requestMediaPermissions$2$1$1(kotlinx.coroutines.CancellableContinuation p1, android.app.Activity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        android.app.Activity v2 = this.b;
        new com.lxj.xpopup.XPopup$Builder(this.b).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.utils.AddMaterialNewsUtil$requestMediaPermissions$2$1$1$onDenied$1(v2, p14))).P();
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
        }
        return;
    }

    public void b(java.util.List p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "permissions");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.TRUE));
        }
        return;
    }
}
