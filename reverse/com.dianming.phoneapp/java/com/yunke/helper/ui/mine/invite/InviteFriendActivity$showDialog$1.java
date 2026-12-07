package com.yunke.helper.ui.mine.invite;
public final class InviteFriendActivity$showDialog$1 implements com.yunke.helper.dialog.InviteFriendsShareDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.mine.invite.InviteFriendActivity a;

    InviteFriendActivity$showDialog$1(com.yunke.helper.ui.mine.invite.InviteFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        com.hjq.permissions.g0.a0(this.a).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.mine.invite.InviteFriendActivity$showDialog$1$savePhoto$1(this.a));
        return;
    }

    public void b()
    {
        com.yunke.helper.vip.d v0_1 = com.yunke.helper.vip.d.b(this.a);
        com.yunke.helper.ui.mine.invite.InviteFriendActivity v1 = this.a;
        int v3_1 = ((String) com.yunke.helper.ui.mine.invite.InviteFriendActivity.L(v1).e().getValue());
        if (v3_1 == 0) {
            v3_1 = "";
        }
        v0_1.j(v1, com.yunke.helper.ui.mine.invite.InviteBitmapHelper.a.a(v1, v3_1), "", -1);
        return;
    }

    public void c()
    {
        com.yunke.helper.vip.d v0_1 = com.yunke.helper.vip.d.b(this.a);
        com.yunke.helper.ui.mine.invite.InviteFriendActivity v1 = this.a;
        int v3_1 = ((String) com.yunke.helper.ui.mine.invite.InviteFriendActivity.L(v1).e().getValue());
        if (v3_1 == 0) {
            v3_1 = "";
        }
        v0_1.h(v1, com.yunke.helper.ui.mine.invite.InviteBitmapHelper.a.a(v1, v3_1), "", -1);
        return;
    }
}
