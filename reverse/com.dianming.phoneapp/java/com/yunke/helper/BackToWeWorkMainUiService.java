package com.yunke.helper;
public class BackToWeWorkMainUiService extends android.app.IntentService {
    private static final java.util.List a;

    static BackToWeWorkMainUiService()
    {
        com.yunke.helper.BackToWeWorkMainUiService.a = new java.util.ArrayList();
        return;
    }

    public BackToWeWorkMainUiService()
    {
        super("BackToMainUiService");
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.a0.n().p().a0();
        return;
    }

    public static boolean b()
    {
        int v0_2 = com.yunke.helper.action.WechatCurrentActivity.j().i();
        if (v0_2 != 0) {
            java.util.Iterator v2_1 = com.yunke.helper.BackToWeWorkMainUiService.a.iterator();
            while (v2_1.hasNext()) {
                if (android.text.TextUtils.equals(v0_2, ((String) v2_1.next()))) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    public static void c(android.content.Context p2)
    {
        p2.startService(new android.content.Intent(p2, com.yunke.helper.BackToWeWorkMainUiService));
        return;
    }

    public static void d(android.content.Context p2, int p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.helper.BackToWeWorkMainUiService);
        v0_1.putExtra("type", p3);
        p2.startService(v0_1);
        return;
    }

    protected void onHandleIntent(android.content.Intent p6)
    {
        if ((com.yunke.helper.util.g.I()) && (!com.yunke.helper.task.TaskId.get().mTaskToggle)) {
            int v2_1 = 0;
            android.os.Handler v6_1 = p6.getIntExtra("type", 0);
            Thread.sleep(500);
            while (com.yunke.helper.util.g.a) {
                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.wework.launch.WwMainActivity")) {
                    break;
                }
                if (com.yunke.helper.BackToWeWorkMainUiService.b()) {
                    com.yunke.helper.a0.n().p().c0("请手动返回企业微信首页，继续执行任务");
                    v2_1 = 1;
                } else {
                    if (v2_1 != 0) {
                    } else {
                        if (!"com.tencent.wework.launch.WwMainActivity".equals(com.yunke.helper.action.WechatCurrentActivity.j().i())) {
                            if (!com.yunke.helper.accessibility.n.L0()) {
                                com.yunke.helper.action.WechatCurrentActivity.j().i();
                            } else {
                            }
                        }
                    }
                }
                Thread.sleep(1000);
            }
            com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
            if (v2_1 != 0) {
                com.yunke.helper.a0.n().p().e0();
            }
            if (v6_1 == null) {
                new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.b(), 1500);
            }
        }
        return;
    }
}
