package com.yunke.helper.ui.redenvelopes;
public final class GiveRedEnvelopesActivity$onClickListener$1$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity a;

    GiveRedEnvelopesActivity$onClickListener$1$1(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p19, boolean p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "permissions");
        super.a(p19, p20);
        com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity v5 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v5, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$onClickListener$1$1$onDenied$1(v5, p19), 1016, 0)).P();
        return;
    }

    public void b(java.util.List p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "permissions");
        com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.V(this.a);
        return;
    }
}
