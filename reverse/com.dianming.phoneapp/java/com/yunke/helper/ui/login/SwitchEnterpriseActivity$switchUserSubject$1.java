package com.yunke.helper.ui.login;
public final class SwitchEnterpriseActivity$switchUserSubject$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.entity.CompanyConfigEntity a;
    final synthetic com.yunke.helper.ui.login.SwitchEnterpriseActivity b;

    SwitchEnterpriseActivity$switchUserSubject$1(com.yunke.common.net.entity.CompanyConfigEntity p1, com.yunke.helper.ui.login.SwitchEnterpriseActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        String v4_2;
        super.onError(p4);
        com.yunke.helper.ui.login.SwitchEnterpriseActivity v0 = this.b;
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
        com.yunke.common.util.a.b(v0, v1_1.toString());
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
        com.yunke.common.util.a.b(this.b, "网络异常，请检查网络");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        com.yunke.login.l0$b v5_1;
        com.yunke.helper.mqtt.d.g().e();
        com.yunke.helper.jq.JQAiUtils.a.d();
        com.yunke.helper.ui.login.SwitchEnterpriseActivity v1_3 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "mContext");
        com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.g(v1_3, this.a.getUserId());
        com.yunke.helper.ui.login.SwitchEnterpriseActivity v1_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.a.c(v1_0, this.a.getUserId());
        com.yunke.common.utils.b0.o();
        if (p5 == null) {
            v5_1 = 0;
        } else {
            v5_1 = ((com.yunke.common.net.entity.SwitchUser) p5.getData());
        }
        com.yunke.login.m1.d(new com.yunke.common.net.entity.APPUser(v5_1));
        com.yunke.common.utils.b0.s("key_wechat_auth_user_info", "");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
        com.yunke.helper.ui.login.SwitchEnterpriseActivity.P(this.b, this.a);
        if (com.yunke.helper.ui.login.SwitchEnterpriseActivity.M(this.b) != 1) {
            com.yunke.login.l0.B().loginOk(this.b);
            return;
        } else {
            com.yunke.repository.db.AppDB.Companion.get(this.b).getTaskAddFriendDao().taskAddFriendDeleteTable();
            com.yunke.common.utils.a.c(com.yunke.helper.ui.login.SwitchEnterpriseActivity.getName());
            com.yunke.common.utils.b0.p("toggle_auto_add_friend", 0);
            com.yunke.helper.ui.login.SwitchEnterpriseActivity.O(this.b);
            com.yunke.login.l0$b v5_17 = new android.content.Intent();
            v5_17.setFlags(67108864);
            v5_17.setClass(this.b, com.yunke.helper.ui.newMain.NewMainActivity);
            this.b.startActivity(v5_17);
            this.b.overridePendingTransition(0, 0);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
