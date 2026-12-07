package com.yunke.helper.ui.contactAddress;
public final class ContactAddressHomeActivity$initView$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity a;

    ContactAddressHomeActivity$initView$1(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity v2 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求读取手机联系人", "开启手机读取手机联系人,才能使用该功能呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$initView$1$onDenied$1(v2), new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$initView$1$onDenied$2(this.a, p14))).P();
        return;
    }

    public void b(java.util.List p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "permissions");
        com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity.M(this.a);
        return;
    }
}
