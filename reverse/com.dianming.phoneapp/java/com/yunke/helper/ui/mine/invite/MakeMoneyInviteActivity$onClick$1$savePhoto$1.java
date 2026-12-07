package com.yunke.helper.ui.mine.invite;
public final class MakeMoneyInviteActivity$onClick$1$savePhoto$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity a;

    MakeMoneyInviteActivity$onClick$1$savePhoto$1(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p19, boolean p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "permissions");
        if (p20) {
            com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity v5 = this.a;
            new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v5, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$onClick$1$savePhoto$1$onDenied$1(v5, p19), 1016, 0)).P();
        }
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity v2_4 = com.yunke.helper.ui.mine.invite.InviteBitmapHelper.a;
        String v3_3 = this.a;
        android.graphics.Bitmap v0_2 = v2_4.a(v3_3, com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity.M(v3_3).f());
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        if (!android.text.TextUtils.isEmpty(v2_4.c(v3_3, v0_2))) {
            com.yunke.common.util.a.b(this.a, "保存成功");
            return;
        } else {
            com.yunke.common.util.a.b(this.a, "保存失败");
            return;
        }
    }
}
