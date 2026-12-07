package com.yunke.helper;
public class BackToMainUiService extends android.app.IntentService {
    private static final java.util.List a;

    static BackToMainUiService()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.BackToMainUiService.a = v0_1;
        v0_1.add("com.tencent.mm.app.WeChatSplashActivity");
        v0_1.add("com.tencent.mm.plugin.account.ui.LoginPasswordUI");
        v0_1.add("com.tencent.mm.plugin.account.ui.MobileInputUI");
        v0_1.add("com.tencent.mm.plugin.account.ui.LoginSmsUI");
        v0_1.add("com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI");
        v0_1.add("com.tencent.mm.plugin.account.ui.WelcomeActivity");
        v0_1.add("com.tencent.mm.plugin.account.ui.LoginUI");
        return;
    }

    public BackToMainUiService()
    {
        super("BackToMainUiService");
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.a0.n().p().a0();
        return;
    }

    public static void b()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("android.widget.Button").n0("取消").P(-1);
        com.yunke.rpa.uni.UiObject v0_3 = v0_0.q("android.widget.Button").n0("不保留").P(-1);
        if (v2_2 == null) {
            if (v0_3 != null) {
                v0_3.q0();
            }
            return;
        } else {
            v2_2.q0();
            return;
        }
    }

    public static boolean c()
    {
        String v0_4 = com.yunke.helper.action.WechatCurrentActivity.j().i();
        if (v0_4 != null) {
            com.yunke.util.j.c("wxz", "----BackToMain   concludeFilter---1111111");
            java.util.Iterator v3_0 = com.yunke.helper.BackToMainUiService.a.iterator();
            while (v3_0.hasNext()) {
                if (android.text.TextUtils.equals(v0_4, ((String) v3_0.next()))) {
                    com.yunke.util.j.c("wxz", "----BackToMain   concludeFilter---2222222");
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.j.c("wxz", "----BackToMain   concludeFilter---0000000");
            return 1;
        }
    }

    public static void d(android.content.Context p2)
    {
        p2.startService(new android.content.Intent(p2, com.yunke.helper.BackToMainUiService));
        return;
    }

    public static void e(android.content.Context p2, int p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.helper.BackToMainUiService);
        v0_1.putExtra("type", p3);
        p2.startService(v0_1);
        return;
    }

    protected void onHandleIntent(android.content.Intent p9)
    {
        if ((com.yunke.helper.util.g.I()) && (!com.yunke.helper.task.TaskId.get().mTaskToggle)) {
            int v3_0 = 0;
            String v9_2 = p9.getIntExtra("type", 0);
            Thread.sleep(500);
            int v2_2 = new StringBuilder();
            v2_2.append("----BackToMain   ");
            v2_2.append(com.yunke.helper.task.TaskId.get().mCurrentId);
            com.yunke.util.j.c("wxz", v2_2.toString());
            int v2_0 = 0;
        }
        return;
    }
}
