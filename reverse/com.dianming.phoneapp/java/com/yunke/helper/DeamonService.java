package com.yunke.helper;
public class DeamonService extends android.app.IntentService {
    private static final String c = "extra_task_id";
    public static boolean d = False;
    public static boolean e = False;
    public static java.util.List f;
    private android.view.accessibility.AccessibilityEvent a;
    private java.util.List b;

    static DeamonService()
    {
        java.util.List v0_1 = new java.util.ArrayList();
        com.yunke.helper.DeamonService.f = v0_1;
        v0_1.add(Integer.valueOf(33));
        com.yunke.helper.DeamonService.f.add(Integer.valueOf(34));
        com.yunke.helper.DeamonService.f.add(Integer.valueOf(36));
        return;
    }

    public DeamonService()
    {
        super("DeamonService");
        return;
    }

    public static boolean a()
    {
        if ((System.currentTimeMillis() - com.yunke.helper.action.H.getInstance().getUpdateTime()) <= 1500) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void b(android.content.Context p2, int p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.helper.DeamonService);
        v0_1.putExtra("extra_task_id", p3);
        p2.startService(v0_1);
        return;
    }

    private void c(int p4)
    {
        com.yunke.helper.DeamonService.e = 0;
        int v0_2 = com.yunke.helper.action.WechatCurrentActivity.j().i();
        if (v0_2 == 0) {
            if (android.text.TextUtils.equals("对方已经删除帐号", com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_DELETE_TEXT)))) {
                com.yunke.helper.task.data.h0.l();
                com.yunke.helper.accessibility.n.L0();
            }
        } else {
            if ((v0_2.contains(".ui.widget")) && (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI"))) {
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.LauncherUI");
                v0_2 = "com.tencent.mm.ui.LauncherUI";
            }
            if (this.b.size() == 2) {
                this.b.remove(0);
            }
            this.b.add(v0_2);
            com.yunke.helper.action.H v4_4 = this.a;
            if (v4_4 != null) {
                v4_4.recycle();
            }
            com.yunke.helper.action.H v4_5 = com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent(v0_2);
            this.a = v4_5;
            if (v4_5 != null) {
                java.util.Objects.toString(this.a.getClassName());
                com.yunke.helper.HandleAccessibilityEventService.a(this, this.a);
                com.yunke.helper.action.H.getInstance().updateOpreateTime();
                return;
            }
        }
        return;
    }

    protected void onHandleIntent(android.content.Intent p14)
    {
        this.b = new java.util.ArrayList();
        com.yunke.helper.action.H.getInstance().updateOpreateTime();
        long v0_2 = System.currentTimeMillis();
        if (p14 != 0) {
            int v14_1 = p14.getIntExtra("extra_task_id", -2);
            while ((com.yunke.helper.util.g.a) && ((!com.yunke.helper.DeamonService.f.contains(Integer.valueOf(v14_1))) && (com.yunke.helper.task.TaskId.assertTaskId(v14_1)))) {
                if (!com.yunke.helper.DeamonService.a()) {
                    if (this.b.size() > 0) {
                        CharSequence v1_0 = this.b;
                        if (!android.text.TextUtils.equals(com.yunke.helper.action.WechatCurrentActivity.j().i(), ((CharSequence) v1_0.get((v1_0.size() - 1))))) {
                            this.b.clear();
                        }
                    }
                    v0_2 = System.currentTimeMillis();
                } else {
                    if ((System.currentTimeMillis() - v0_2) <= 4000) {
                        if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) || ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.wework.launch.WwMainActivity")) || ((this.b.size() != 2) || ((!((String) this.b.get(0)).equals(this.b.get(1))) || (!((String) this.b.get(0)).equals(com.yunke.helper.action.WechatCurrentActivity.j().i())))))) {
                            this.c(v14_1);
                        } else {
                            com.yunke.helper.DeamonService.e = 1;
                            com.yunke.util.j.c("wxz", "连续3次相同的todo，返回");
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.action.H.getInstance().updateOpreateTime();
                            v0_2 = System.currentTimeMillis();
                            this.b.clear();
                        }
                    } else {
                        long v8_1;
                        boolean v2_1 = com.yunke.common.net.PrivateDomainAddress.a;
                        if (!v2_1.b()) {
                            v8_1 = 20000;
                        } else {
                            v8_1 = 10000;
                        }
                        if ((!android.text.TextUtils.isEmpty(com.yunke.helper.action.WechatCurrentActivity.f())) && ((System.currentTimeMillis() - v0_2) <= ((long) v8_1))) {
                            if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.wework.launch.WwMainActivity"))) {
                                this.c(v14_1);
                            } else {
                                if (com.yunke.helper.action.WechatCurrentActivity.j().i() != null) {
                                    com.yunke.util.j.c("wxz", "超时5s以上 并且不是在主界面 ,那么执行返回");
                                    com.yunke.helper.accessibility.n.L0();
                                    com.yunke.helper.action.H.getInstance().updateOpreateTime();
                                    if (!v2_1.b()) {
                                        v0_2 = System.currentTimeMillis();
                                    }
                                }
                            }
                        } else {
                            com.yunke.util.j.c("wxz", "微信页面为空 或者超过8秒停止任务");
                            com.yunke.helper.task.TaskId.get().mBreak = 1;
                            com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                            if (!v2_1.b()) {
                                com.yunke.helper.task.TaskId.stop();
                            } else {
                                com.yunke.helper.task.TaskId.stop("执行过程中出现人为干扰，任务被异常结束");
                            }
                        }
                    }
                }
                Thread.sleep(500);
            }
        }
        return;
    }
}
