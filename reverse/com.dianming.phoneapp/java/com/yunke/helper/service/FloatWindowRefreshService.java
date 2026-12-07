package com.yunke.helper.service;
public class FloatWindowRefreshService extends android.app.Service {
    private com.yunke.helper.service.FloatWindowRefreshService$a a;

    public FloatWindowRefreshService()
    {
        return;
    }

    static bridge synthetic void a(com.yunke.helper.service.FloatWindowRefreshService p0)
    {
        p0.g();
        return;
    }

    private boolean b(android.view.accessibility.AccessibilityNodeInfo p5)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.X(p5, com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.X(p5, com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
        android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.Y(p5, "无法在已退出的群聊中发送消息");
        android.view.accessibility.AccessibilityNodeInfo vtmp4 = com.yunke.helper.accessibility.n.Y(p5, "无法在已停用的群聊中发送消息");
        if ((v0_1 == null) || ((v1_1 == null) && ((v2_1 == null) && (vtmp4 == null)))) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean d(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        int v0_8 = java.util.Arrays.asList(new String[] {"设置", "通用", "辅助功能"}));
        String v1_2 = java.util.Arrays.asList(new String[] {"微信", "WeChat", "通讯录", "发现", "我"}));
        if (com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
            int v2_7 = com.yunke.helper.accessibility.n.Z(p9, com.yunke.helper.util.WechatUI.ID_FRIEND_TIME).iterator();
            while (v2_7.hasNext()) {
                boolean v4_3 = com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v2_7.next()));
                if ((!android.text.TextUtils.isEmpty(v4_3)) && (v0_8.contains(v4_3))) {
                    return 0;
                }
            }
        }
        int v0_3 = com.yunke.helper.accessibility.n.X(p9, com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM);
        if (v0_3 != 0) {
            int v9_1 = com.yunke.helper.accessibility.n.Z(p9, com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM_TEXT);
            if (v9_1.size() != 4) {
                int v9_2 = 0;
                int v2_10 = 0;
                while (v9_2 < v0_3.getChildCount()) {
                    boolean v6_2 = com.yunke.helper.accessibility.n.N(v0_3.getChild(v9_2), com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM_TEXT);
                    String v7_1 = com.yunke.helper.accessibility.n.g0(v6_2);
                    if ((v6_2) && ((!android.text.TextUtils.isEmpty(v7_1)) && (v1_2.contains(v7_1)))) {
                        v2_10++;
                    }
                    v9_2++;
                }
                int v0_6 = new StringBuilder();
                v0_6.append("-----main--222---");
                v0_6.append(v2_10);
                com.yunke.util.LogUtils.a.c(v0_6.toString());
                if (v2_10 == 4) {
                    return 1;
                }
            } else {
                int v9_4 = v9_1.iterator();
                int v0_1 = 0;
                while (v9_4.hasNext()) {
                    int v2_15 = com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v9_4.next()));
                    if ((!android.text.TextUtils.isEmpty(v2_15)) && (v1_2.contains(v2_15))) {
                        v0_1++;
                    }
                }
                if (v0_1 == 4) {
                    com.yunke.util.LogUtils.a.c("-----main--11111");
                    return 1;
                }
            }
        }
        return 0;
    }

    private boolean e(String p2)
    {
        if ((com.yhao.floatwindow.d.g(p2) != null) && ((com.yhao.floatwindow.d.g(p2) == null) || (com.yhao.floatwindow.d.g(p2).h()))) {
            return 0;
        } else {
            return 1;
        }
    }

    private void g()
    {
        com.yunke.helper.ui.FloatWindowUtils v0_0 = com.yunke.util.LogUtils.a;
        boolean v1_6 = new StringBuilder();
        v1_6.append("-----FloatWindowRefreshService--show");
        v1_6.append(com.yunke.helper.service.FloatWindowRefreshService$a.a(this.a));
        v0_0.c(v1_6.toString());
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            if (!this.e("fl_menu_home_move")) {
                v0_0.c("当前已经在执行任务了，去关闭吧");
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_menu_home_move");
            }
        } else {
            boolean v1_9 = com.yunke.helper.accessibility.n.o0().getRootInActiveWindow();
            if (!this.b(v1_9)) {
                if (!this.d(v1_9)) {
                    com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_menu_home_move");
                } else {
                    v0_0.c("当前是首页界面");
                    boolean v1_14 = new StringBuilder();
                    v1_14.append("底部悬浮窗是否是关闭状态");
                    v1_14.append(this.e("fl_bottom_progress"));
                    v0_0.c(v1_14.toString());
                    boolean v1_17 = new StringBuilder();
                    v1_17.append("TaskId.get().mTaskWaiting");
                    v1_17.append(com.yunke.helper.task.TaskId.get().mTaskWaiting);
                    v0_0.c(v1_17.toString());
                    if ((!com.yunke.helper.task.TaskId.get().mTaskWaiting) && ((this.e("fl_bottom_progress")) && ((this.e("default_float_window_tag")) && (this.d(com.yunke.helper.accessibility.n.o0().getRootInActiveWindow()))))) {
                        this.h();
                    }
                    com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_menu_home_move");
                }
            } else {
                v0_0.c("当前是会话界面");
                com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_menu_home_move", com.yunke.helper.UiApp.mContext);
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId < 0) && (!this.e("fl_bottom_progress"))) {
                v0_0.c("底部悬浮窗卡住了，关闭一下");
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_bottom_progress");
                return;
            }
        }
        return;
    }

    private void h()
    {
        com.yunke.helper.ui.FloatWindowUtils v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("showTaskWindow");
        if (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_new_wx_task_json", 0))) {
            v0_0.c("有新的营销任务 并且 没有任务在进行");
            com.yunke.helper.ui.FloatWindowUtils v0_4 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_new_wx_task_json", 0), com.yunke.common.net.entity.TaskEntity));
            if ((v0_4 != null) && (v0_4.getTaskType() != null)) {
                com.yunke.helper.task.TaskId.get();
                com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_new_task_notify", com.yunke.helper.a0.n().p().a());
            }
        }
        return;
    }

    public static void i(android.content.Context p2)
    {
        try {
            if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
                p2.startForegroundService(new android.content.Intent(p2, com.yunke.helper.service.FloatWindowRefreshService));
            } else {
            }
        } catch (Exception) {
        }
        return;
    }

    public static void j(android.content.Context p1, android.content.Intent p2)
    {
        p2.setClass(p1, com.yunke.helper.service.FloatWindowRefreshService);
        p1.startForegroundService(p2);
        return;
    }

    public static void k(android.content.Context p2)
    {
        try {
            p2.stopService(new android.content.Intent(p2, com.yunke.helper.service.FloatWindowRefreshService));
        } catch (Exception) {
        }
        return;
    }

    public boolean c(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        int v0_2;
        android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.X(p4, com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        int v0_3 = com.yunke.helper.accessibility.n.g0(v4_1);
        if ((v4_1 == null) || ((android.text.TextUtils.isEmpty(v0_3)) || ((!java.util.regex.Pattern.matches(".*?(\\(\\d+\\))$", v0_3.replace("  ", ""))) && (!"折叠的群聊".equals(v0_3))))) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        com.yunke.helper.accessibility.n.I1(v4_1);
        return v0_2;
    }

    public boolean f(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        String v0_2 = com.yunke.helper.accessibility.n.f0(com.yunke.helper.accessibility.n.X(p3, com.yunke.helper.util.WechatUI.ID_CHATTING_MORE));
        if (android.text.TextUtils.isEmpty(v0_2)) {
            if (com.yunke.helper.accessibility.n.X(p3, com.yunke.helper.util.WechatUI.ID_PUBLIC_MORE) == null) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return android.text.TextUtils.equals("设置", v0_2);
        }
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.util.j.a("通知栏", "通知栏");
        com.yunke.common.utils.x.d(this);
        this.a = new com.yunke.helper.service.FloatWindowRefreshService$a(this);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        this.a.b(0);
        com.yunke.util.j.a("通知栏", "通知栏删除");
        this.stopForeground(1);
        return;
    }

    public int onStartCommand(android.content.Intent p4, int p5, int p6)
    {
        com.yunke.common.utils.x.d(this);
        int v1_2 = new StringBuilder();
        v1_2.append("");
        v1_2.append(this.a.isAlive());
        v1_2.append(" isRuning=");
        v1_2.append(com.yunke.helper.service.FloatWindowRefreshService$a.a(this.a));
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        if ((!this.a.isAlive()) && (!com.yunke.helper.service.FloatWindowRefreshService$a.a(this.a))) {
            com.yunke.helper.service.FloatWindowRefreshService$a v0_6 = new com.yunke.helper.service.FloatWindowRefreshService$a(this);
            this.a = v0_6;
            v0_6.b(1);
            this.a.start();
        }
        return super.onStartCommand(p4, p5, p6);
    }
}
