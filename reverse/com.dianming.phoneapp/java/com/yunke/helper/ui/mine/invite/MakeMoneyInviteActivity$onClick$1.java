package com.yunke.helper.ui.mine.invite;
public final class MakeMoneyInviteActivity$onClick$1 implements com.yunke.helper.dialog.MakeMoneyInviteShareDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity a;

    MakeMoneyInviteActivity$onClick$1(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        com.hjq.permissions.g0.a0(this.a).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$onClick$1$savePhoto$1(this.a));
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity v1 = this.a;
        com.yunke.helper.vip.d.b(this.a).j(v1, com.yunke.helper.ui.mine.invite.InviteBitmapHelper.a.a(v1, com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity.M(v1).f()), "", -1);
        return;
    }

    public void c()
    {
        com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity v1 = this.a;
        com.yunke.helper.vip.d.b(this.a).h(v1, com.yunke.helper.ui.mine.invite.InviteBitmapHelper.a.a(v1, com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity.M(v1).f()), "", -1);
        return;
    }
}
