package com.yunke.helper;
public class j$a implements com.yunke.common.i$a {
    final synthetic com.yunke.helper.j a;

    public j$a(com.yunke.helper.j p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void w()
    {
        com.yunke.common.i.c().v();
        return;
    }

    public static synthetic void x()
    {
        com.yunke.common.i.c().v();
        return;
    }

    static bridge synthetic void y(com.yunke.helper.j$a p0, android.app.Activity p1)
    {
        p0.z(p1);
        return;
    }

    private void z(android.app.Activity p4)
    {
        com.yunke.common.utils.a.l(p4, com.yunke.helper.ui.newMain.NewMainActivity);
        com.yunke.common.utils.f.a();
        if (p4 != null) {
            p4.finish();
        }
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.i(), 5000);
        return;
    }

    public android.content.Context a()
    {
        return com.yunke.helper.UiApp.mContext;
    }

    public String b()
    {
        return com.yunke.helper.LibSecurity.getDesEncryptKey();
    }

    public void c()
    {
        return;
    }

    public void d(String p4)
    {
        com.yunke.helper.mqtt.d.g().e();
        com.yunke.helper.jq.JQAiUtils.a.d();
        if ((com.yunke.login.l0.D() != null) && (!android.text.TextUtils.isEmpty(com.yunke.login.l0.D().getUserId()))) {
            android.app.Application v0_4 = com.yunke.login.l0.D().getUserId();
            com.yunke.login.l0.A().z();
            android.app.Activity v1_1 = com.yunke.repository.db.AppDB.Companion;
            v1_1.get(com.yunke.helper.UiApp.mContext).getTaskAddFriendDao().taskAddFriendDeleteTable();
            v1_1.get(com.yunke.helper.UiApp.mContext).getRpaFunctionDao().deleteRpaFunction();
            com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.g(com.yunke.helper.UiApp.mContext, v0_4);
            com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.a.c(com.yunke.helper.UiApp.mContext, v0_4);
            com.yunke.common.utils.b0.o();
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.a(com.yunke.helper.UiApp.mContext);
            if (!"-1".equals(p4)) {
                if (com.yunke.helper.utils.k.c()) {
                    com.umeng.analytics.MobclickAgent.onProfileSignOff();
                }
                if (com.yunke.common.utils.a.d() != null) {
                    com.yunke.common.utils.a.c(com.yunke.common.utils.a.d().getClass().getName());
                }
                com.yunke.login.l0.A().y(com.yunke.common.utils.a.d());
                if ((!android.text.TextUtils.isEmpty(p4)) && (!"-2".equals(p4))) {
                    com.yunke.common.utils.t.b(com.yunke.helper.UiApp.mContext, p4);
                }
            } else {
                com.yunke.common.utils.a.b();
                return;
            }
        }
        com.yunke.helper.account.AccountControl.a.a().f();
        return;
    }

    public String e()
    {
        return com.yunke.common.utils.b0.h("key_wechat_id_config_file_name", "");
    }

    public String f()
    {
        return com.yunke.helper.LibSecurity.getDesEncryptIv();
    }

    public void g()
    {
        return;
    }

    public void h(android.app.Activity p4)
    {
        com.yunke.helper.j.c().i();
        com.yunke.util.j.c("wxz", "准备goHome...");
        if ((com.yunke.helper.j.c().j()) && (!com.yunke.helper.j.c().i())) {
            com.yunke.util.j.c("wxz", "准备同步用户信息...");
            com.yunke.common.net.d.with().J(new com.yunke.common.net.request.UserBody().userId(com.yunke.login.l0.C().getUserId())).enqueue(new com.yunke.helper.j$a$b(this, p4));
            return;
        } else {
            com.yunke.util.j.c("wxz", "不需要同步用户信息");
            retrofit2.Call v0_9 = com.yunke.common.utils.b0.h("key_make_money_setting", 0);
            if ((com.yunke.login.l0.A().x()) && (v0_9 == null)) {
                com.yunke.common.utils.f.b();
                com.yunke.common.net.d.with().q1().enqueue(new com.yunke.helper.j$a$a(this, p4));
                return;
            } else {
                com.yunke.helper.ui.RequestMakeMoneySettingService.a(p4);
                this.m(p4);
                return;
            }
        }
    }

    public void i()
    {
        com.yunke.helper.mqtt.d.g().e();
        com.yunke.helper.jq.JQAiUtils.a.d();
        if ((com.yunke.login.l0.D() != null) && (!android.text.TextUtils.isEmpty(com.yunke.login.l0.D().getUserId()))) {
            boolean v0_4 = com.yunke.login.l0.D().getUserId();
            com.yunke.login.l0.A().z();
            android.app.Application v1_1 = com.yunke.repository.db.AppDB.Companion;
            v1_1.get(com.yunke.helper.UiApp.mContext).getTaskAddFriendDao().taskAddFriendDeleteTable();
            v1_1.get(com.yunke.helper.UiApp.mContext).getRpaFunctionDao().deleteRpaFunction();
            com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.g(com.yunke.helper.UiApp.mContext, v0_4);
            com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.a.c(com.yunke.helper.UiApp.mContext, v0_4);
            com.yunke.common.utils.b0.o();
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.a(com.yunke.helper.UiApp.mContext);
            if (com.yunke.helper.utils.k.c()) {
                com.umeng.analytics.MobclickAgent.onProfileSignOff();
            }
        }
        return;
    }

    public boolean j()
    {
        return 0;
    }

    public String k()
    {
        return String.valueOf(-75);
    }

    public String l()
    {
        return com.yunke.common.b.a();
    }

    public void m(android.app.Activity p4)
    {
        com.yunke.util.j.c("wxz", "不同步用户信息， 跳转到home");
        com.yunke.helper.h v0_5 = new android.content.Intent();
        v0_5.setFlags(67108864);
        v0_5.setClass(p4, com.yunke.helper.ui.newMain.NewMainActivity);
        p4.startActivity(v0_5);
        com.yunke.common.utils.f.a();
        p4.finish();
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.h(), 5000);
        return;
    }

    public String n()
    {
        return com.yunke.helper.UiApp.mContext.getResources().getString(2132017636);
    }

    public String o()
    {
        return "wx0a85c1f6e0d438a7";
    }

    public String p()
    {
        return com.yunke.helper.LibSecurity.getDesDecryptKey();
    }

    public boolean q()
    {
        return this.a.i();
    }

    public String r()
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId())) {
            return com.yunke.helper.LibSecurity.getEncryptVipKey(com.yunke.common.i.d().getUserId());
        } else {
            return "";
        }
    }

    public void s(android.app.Activity p3)
    {
        p3.startActivity(new android.content.Intent(p3, com.yunke.helper.ui.web.PayVipWebView));
        return;
    }

    public void t(android.app.Activity p1)
    {
        com.yunke.helper.task.m4.R4(p1);
        return;
    }

    public void u(android.content.Context p1)
    {
        com.yunke.helper.WxIdConfigService.i(p1);
        return;
    }

    public void v()
    {
        if (com.yunke.helper.j.a(this.a) != null) {
            com.yunke.helper.j.a(this.a).register(new com.yunke.helper.j$a$c(this));
        }
        return;
    }
}
