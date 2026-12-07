package com.yunke.rpa.windows;
public abstract class f {
    public static e1.g a;
    public static com.yunke.live.databinding.WindowTaskSuspendBinding b;
    public static com.yunke.rpa.windows.b c;

    public static void a()
    {
        int v0_0 = com.yunke.rpa.windows.f.c;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        com.yunke.rpa.windows.f.c = 0;
        String v1_0 = com.yunke.rpa.windows.f.a;
        if (v1_0 != null) {
            v1_0.h();
        }
        e1.g.i("task_execute_suspend");
        e1.g.E("task_execute_suspend");
        com.yunke.rpa.windows.f.a = 0;
        com.yunke.rpa.windows.f.b = 0;
        return;
    }

    public static final void b(android.content.Context p0, com.yunke.api.live.model.LiveInfo p1, e1.g p2, android.widget.TextView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        com.yunke.rpa.windows.b v2_1 = com.yunke.rpa.windows.f.c;
        if (v2_1 != null) {
            v2_1.cancel();
        }
        com.yunke.rpa.windows.f.a();
        com.yunke.rpa.windows.y0.b(p0, p1);
        return;
    }

    public static final void c(com.yunke.api.live.model.LiveInfo p0, e1.g p1, android.widget.TextView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<anonymous parameter 0>");
        com.yunke.live.YKLiveService$Companion v1_4 = com.yunke.rpa.windows.f.c;
        if (v1_4 != null) {
            v1_4.cancel();
        }
        com.yunke.rpa.windows.f.a();
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
        com.yunke.live.YKLiveService$Companion v1_3 = com.yunke.live.YKLiveService.Companion;
        v1_3.getInstance().stopCurrentLive();
        v1_3.getInstance().stopTask(p0);
        k3.a v0_2 = v1_3.getInstance().getMHomeUICallback();
        if (v0_2 != null) {
            v0_2.r();
        }
        return;
    }

    public static void d(com.yunke.base.YKAppContext p5, com.yunke.api.live.model.LiveInfo p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "liveInfo");
        if (com.yunke.rpa.windows.f.a == null) {
            int v0_3;
            switch (com.yunke.rpa.windows.a.a[p6.getTaskInfo().getLivePlatform().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    v0_3 = 1;
                    break;
                default:
                    v0_3 = 0;
            }
            com.yunke.rpa.windows.f.c = new com.yunke.rpa.windows.b(p6);
            e1.g v2_3 = e1.g.a0(p5.getApplicationContext());
            android.widget.TextView v4 = 0;
            com.yunke.rpa.windows.e v1_2 = com.yunke.live.databinding.WindowTaskSuspendBinding.inflate(android.view.LayoutInflater.from(p5), 0, 0);
            com.yunke.rpa.windows.f.b = v1_2;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            v2_3.I(v1_2.getRoot());
            v2_3.S("task_execute_suspend");
            v2_3.L(17);
            v2_3.T(com.android.lib.base.utils.c.a.b(p5));
            v2_3.O(com.yunke.live.R$id.tv_suspend_cancel, new com.yunke.rpa.windows.c(p6));
            v2_3.O(com.yunke.live.R$id.tv_suspend_closed, new com.yunke.rpa.windows.d(p5, p6));
            v2_3.O(com.yunke.live.R$id.tv_suspend_byai, new com.yunke.rpa.windows.e(p6));
            if (v0_3 == 0) {
                com.yunke.rpa.windows.b v5_2 = com.yunke.rpa.windows.f.b;
                if (v5_2 != null) {
                    com.yunke.rpa.windows.b v5_3 = v5_2.tvSuspendClosed;
                    if (v5_3 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                        x.c.e(v5_3);
                    }
                }
                com.yunke.rpa.windows.b v5_4 = com.yunke.rpa.windows.f.b;
                if (v5_4 != null) {
                    v4 = v5_4.tvTaskMsg;
                }
                if (v4 != null) {
                    com.yunke.rpa.windows.b v5_6 = new StringBuilder();
                    v5_6.append("开播失败，请重试: ");
                    v5_6.append(p7);
                    v4.setText(v5_6.toString());
                }
            } else {
                com.yunke.rpa.windows.b v5_8 = com.yunke.rpa.windows.f.b;
                if (v5_8 != null) {
                    v4 = v5_8.tvTaskMsg;
                }
                if (v4 != null) {
                    v4.setText("是否切换到手动开播？");
                }
                com.yunke.rpa.windows.b v5_10 = com.yunke.rpa.windows.f.b;
                if (v5_10 != null) {
                    com.yunke.rpa.windows.b v5_11 = v5_10.tvSuspendClosed;
                    if (v5_11 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_11);
                        x.c.r(v5_11);
                    }
                }
            }
            com.yunke.rpa.windows.f.a = v2_3;
            com.yunke.rpa.windows.b v5_12 = com.yunke.rpa.windows.f.c;
            if (v5_12 != null) {
                v5_12.start();
            }
        }
        com.yunke.rpa.windows.b v5_13 = com.yunke.rpa.windows.f.a;
        if (v5_13 != null) {
            v5_13.Y();
        }
        return;
    }

    public static final void e(com.yunke.api.live.model.LiveInfo p0, e1.g p1, android.widget.TextView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<anonymous parameter 0>");
        com.yunke.rpa.windows.b v1_1 = com.yunke.rpa.windows.f.c;
        if (v1_1 != null) {
            v1_1.cancel();
        }
        com.yunke.rpa.windows.f.a();
        com.yunke.rpa.business.scripts.a.b(p0);
        return;
    }
}
