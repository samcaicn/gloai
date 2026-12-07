package com.yunke.helper;
public class ForceBackToMainUiService extends android.app.IntentService {

    public ForceBackToMainUiService()
    {
        super("ForceBackToMainUiService");
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.a0.n().p().a0();
        return;
    }

    private void b()
    {
        if (!com.yunke.helper.accessibility.n.L0()) {
            com.yunke.rpa.uni.UiObject v0_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_OVER_RETURN);
            if (v0_7 != null) {
                com.yunke.helper.accessibility.n.N0(v0_7);
            }
            com.yunke.rpa.uni.UiObject v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
            if (v0_1 != null) {
                com.yunke.helper.accessibility.n.N0(v0_1);
            }
            com.yunke.rpa.uni.UiObject v0_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("不保留").P(-1);
            if (v0_5 != null) {
                v0_5.q0();
            }
        }
        return;
    }

    private boolean c()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        if (v0_0.q("android.widget.TextView").n0("请选择要使用的应用").P(-1) != null) {
            int v0_3 = v0_0.q("android.widget.ImageView").v("微信").P(-1);
            if (v0_3 != 0) {
                v0_3.q0();
                return 1;
            }
        }
        return 0;
    }

    private void d(int p3)
    {
        try {
            Thread.sleep(((long) p3));
            return;
        } catch (InterruptedException v3_1) {
            v3_1.getMessage();
            return;
        }
    }

    public static void e(android.content.Context p2)
    {
        p2.startService(new android.content.Intent(p2, com.yunke.helper.ForceBackToMainUiService));
        return;
    }

    public static void f(android.content.Context p2, int p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.helper.ForceBackToMainUiService);
        v0_1.putExtra("type", p3);
        p2.startService(v0_1);
        return;
    }

    protected void onHandleIntent(android.content.Intent p4)
    {
        com.yunke.util.j.d("----onHandleIntent---11111");
        if ((com.yunke.helper.util.g.I()) && (!com.yunke.helper.task.TaskId.get().mTaskToggle)) {
            com.yunke.util.j.d("----onHandleIntent---22222");
            this.d(500);
            int v4_2 = 0;
            while ((com.yunke.helper.util.g.a) && (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI"))) {
                String v0_10 = new StringBuilder();
                v0_10.append("----onHandleIntent---33333---");
                v0_10.append(v4_2);
                com.yunke.util.j.d(v0_10.toString());
                if (v4_2 < 20) {
                    if (!this.c()) {
                        this.b();
                    } else {
                        this.d(2000);
                    }
                    this.d(1000);
                    if (v4_2 == 10) {
                        com.yunke.util.j.d("----onHandleIntent---55555");
                        com.yunke.helper.util.g.S(this);
                        this.d(1000);
                    }
                    v4_2++;
                    com.yunke.util.j.d("----onHandleIntent---66666");
                } else {
                    com.yunke.util.j.d("----onHandleIntent---44444");
                    com.yunke.helper.task.TaskId.stop("任务无法完成，请查看下方解决方案");
                    com.yunke.util.j.d("----返回异常0---0----");
                    return;
                }
            }
            com.yunke.util.j.c("wxz", "----BackToMain  ready...");
            com.yunke.helper.a0.n().p().c0("");
            com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.f(), 1000);
            return;
        }
        return;
    }
}
