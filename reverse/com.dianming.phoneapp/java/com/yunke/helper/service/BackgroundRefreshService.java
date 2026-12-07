package com.yunke.helper.service;
public final class BackgroundRefreshService extends android.app.IntentService {
    public static final int a;

    static BackgroundRefreshService()
    {
        return;
    }

    public BackgroundRefreshService()
    {
        super(com.yunke.service.DownloadResourcesService.getName());
        return;
    }

    private final void b(int p2)
    {
        if (p2 == 0) {
            this.f();
            return;
        } else {
            if (p2 == 1) {
                this.g();
                return;
            } else {
                return;
            }
        }
    }

    private final void c(String p4, String p5)
    {
        String v0_7 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h(p4, ""), com.yunke.common.net.entity.TaskEntity));
        if ((v0_7 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p5, v0_7.getTaskKey()))) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("---当前被删除的SP--");
            v1_1.append(p5);
            com.yunke.util.LogUtils.a.c(v1_1.toString());
            com.yunke.common.utils.b0.s(p4, 0);
            this.f();
            try {
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_latest_task");
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_new_task_notify");
                return;
            } catch (String v4_3) {
                String v4_4 = v4_3.getMessage();
                String v5_6 = new StringBuilder();
                v5_6.append("--关闭弹窗失败--");
                v5_6.append(v4_4);
                com.yunke.util.j.c("wxz", v5_6.toString());
            }
        }
        return;
    }

    private final void d(String p6)
    {
        try {
            String v1_1 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "userId");
            String v2_9 = com.yunke.helper.autoTask.TaskWindowsManager.a.j(this, v1_1);
        } catch (Exception) {
            return;
        }
        if ((v2_9 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v2_9.getTaskKey(), p6))) {
            com.yunke.util.j.c("wxz", "---删除的是最新任务，关闭一下弹窗--");
            try {
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_latest_task");
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_new_task_notify");
            } catch (String v2_5) {
                String v2_6 = v2_5.getMessage();
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("--关闭弹窗失败--");
                v3_3.append(v2_6);
                com.yunke.util.j.c("wxz", v3_3.toString());
            }
        }
        com.yunke.helper.autoTask.TaskWindowsManager.a.m(this, v1_1, p6);
        this.f();
        return;
    }

    private final void e(String p2)
    {
        if (com.yunke.login.l0.A().x()) {
            this.d(p2);
        }
        return;
    }

    private final void f()
    {
        com.yunke.util.j.c("获取任务Service", "---获取最新任务---");
        com.yunke.util.LogUtils.a.c("---getLastConfig---");
        if (com.yunke.login.l0.A().x()) {
            this.h();
            this.g();
        }
        return;
    }

    private final void h()
    {
        com.yunke.util.j.c("获取任务Service", "---获取公版最新任务---getLatestTask");
        com.yunke.util.LogUtils.a.c("---getUiShowLatestTask---");
        com.yunke.common.net.d.with().k0(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.helper.service.BackgroundRefreshService$getUiShowLatestTask$1());
        return;
    }

    private final void i()
    {
        com.yunke.common.net.d.with().P(new com.yunke.common.net.request.RequestLastestTaskBody().taskTypeQ("2")).enqueue(new com.yunke.helper.service.BackgroundRefreshService$getWwWindowShowLatestTask$1());
        return;
    }

    private final void j()
    {
        com.yunke.util.j.c("获取任务Service", "---获取old---最新任务---getLatestTask");
        com.yunke.util.LogUtils.a.c("---getWxWindowShowLatestTask---");
        com.yunke.common.net.d.with().P(new com.yunke.common.net.request.RequestLastestTaskBody().taskTypeQ("1")).enqueue(new com.yunke.helper.service.BackgroundRefreshService$getWxWindowShowLatestTask$1());
        return;
    }

    public final void a(String p4)
    {
        com.yunke.helper.service.BackgroundRefreshService$addMeterialTransmit$1 v0_1 = new StringBuilder();
        v0_1.append("---准备去上传素材ID---");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p4)) {
            retrofit2.Call v4_1;
            com.yunke.helper.service.BackgroundRefreshService$addMeterialTransmit$1 v0_2 = com.yunke.common.net.d.E();
            com.yunke.common.net.request.MeterialTransmitBody v1_2 = new com.yunke.common.net.request.MeterialTransmitBody().spaceType(2);
            if (p4 == null) {
                v4_1 = 0;
            } else {
                v4_1 = Integer.valueOf(Integer.parseInt(p4));
            }
            v0_2.j(v1_2.id(v4_1)).enqueue(new com.yunke.helper.service.BackgroundRefreshService$addMeterialTransmit$1());
        }
        return;
    }

    public final void g()
    {
        if (com.yunke.helper.j.c().h()) {
            com.yunke.common.net.d.witchNewWxz().l(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.helper.service.BackgroundRefreshService$getNotReadNum$1());
        }
        return;
    }

    protected void onHandleIntent(android.content.Intent p6)
    {
        com.yunke.util.j.c("获取任务Service", "---启动获取最新任务---");
        com.yunke.util.LogUtils v0_1 = 0;
        if (p6 != null) {
            v0_1 = p6.getIntExtra("configType", 0);
        }
        String v2_0;
        String v1_5 = 0;
        if (p6 == null) {
            v2_0 = 0;
        } else {
            v2_0 = p6.getStringExtra("taskKey");
        }
        if (com.yunke.net.d.b().e() != null) {
            if (v0_1 != 3) {
                if ((v0_1 != 2) || (android.text.TextUtils.isEmpty(v2_0))) {
                    com.yunke.util.LogUtils.a.c("---同步任务");
                    this.b(v0_1);
                } else {
                    String v1_2;
                    if (v2_0 != null) {
                        v1_2 = v2_0;
                    } else {
                        v1_2 = "";
                    }
                    StringBuilder v3_4 = new StringBuilder();
                    v3_4.append("---BackgroundRefreshService-----删除SP---configType:");
                    v3_4.append(v0_1);
                    v3_4.append("-----taskKey:");
                    v3_4.append(v1_2);
                    com.yunke.util.j.d(v3_4.toString());
                    com.yunke.util.LogUtils.a.c("---删除SP");
                    if (v2_0 == null) {
                        v2_0 = "";
                    }
                    this.e(v2_0);
                    return;
                }
            } else {
                if (p6 != null) {
                    v1_5 = p6.getStringExtra("materialKey");
                }
                this.a(v1_5);
                return;
            }
        }
        return;
    }
}
