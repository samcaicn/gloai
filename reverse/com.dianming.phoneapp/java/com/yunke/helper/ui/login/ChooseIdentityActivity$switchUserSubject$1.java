package com.yunke.helper.ui.login;
public final class ChooseIdentityActivity$switchUserSubject$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.login.ChooseIdentityActivity a;
    final synthetic com.yunke.common.net.entity.CompanyConfigEntity b;

    ChooseIdentityActivity$switchUserSubject$1(com.yunke.helper.ui.login.ChooseIdentityActivity p1, com.yunke.common.net.entity.CompanyConfigEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        String v4_2;
        super.onError(p4);
        com.yunke.helper.ui.login.ChooseIdentityActivity v0 = this.a;
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = p4.getMessage();
        }
        if (v4_2 == null) {
            v4_2 = "";
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("登录异常");
        v1_1.append(v4_2);
        com.yunke.helper.ui.login.ChooseIdentityActivity.R(v0, v1_1.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.ui.login.ChooseIdentityActivity.R(this.a, "网络异常，请检查网络");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        com.yunke.login.l0$b v3_5;
        if (p3 == null) {
            v3_5 = 0;
        } else {
            v3_5 = ((com.yunke.common.net.entity.SwitchUser) p3.getData());
        }
        com.yunke.login.m1.d(new com.yunke.common.net.entity.APPUser(v3_5));
        com.yunke.common.utils.b0.s("key_wechat_auth_user_info", "");
        com.yunke.helper.ui.login.ChooseIdentityActivity.Q(this.a, this.b);
        if (com.yunke.helper.ui.login.ChooseIdentityActivity.O(this.a) != 1) {
            com.yunke.util.LogUtils.a.c("---------登录00000000");
            com.yunke.login.l0.B().loginOk(this.a);
            return;
        } else {
            com.yunke.util.LogUtils.a.c("---------切换企业111111");
            com.yunke.repository.db.AppDB.Companion.get(this.a).getTaskAddFriendDao().taskAddFriendDeleteTable();
            com.yunke.common.utils.a.c(com.yunke.helper.ui.login.ChooseIdentityActivity.getName());
            com.yunke.common.utils.b0.p("toggle_auto_add_friend", 0);
            com.yunke.helper.ui.login.ChooseIdentityActivity.L(this.a);
            com.yunke.login.l0$b v3_17 = new android.content.Intent();
            v3_17.setFlags(67108864);
            v3_17.setClass(this.a, com.yunke.helper.ui.newMain.NewMainActivity);
            this.a.startActivity(v3_17);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
