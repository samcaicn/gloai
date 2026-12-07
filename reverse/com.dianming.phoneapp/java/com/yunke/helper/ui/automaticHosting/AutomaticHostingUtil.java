package com.yunke.helper.ui.automaticHosting;
public final class AutomaticHostingUtil {
    public static final com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil a;
    public static final int b;

    static AutomaticHostingUtil()
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil.a = new com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil();
        return;
    }

    private AutomaticHostingUtil()
    {
        return;
    }

    public final void a(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        com.yunke.util.j.d("---getNewTask-----");
        retrofit2.Call v0_15 = this.b();
        Integer v3 = Integer.valueOf(1);
        if (v0_15 != null) {
            com.yunke.util.LogUtils.a.c("getNewTask------");
            com.yunke.common.net.d.with().b0(new com.yunke.common.net.request.TaskNewBody().isPageAble(Integer.valueOf(0)).queryStatus(v3).pageNum(v3).pageSize(v3).doStatus("1").taskTypes(kotlin.collections.CollectionsKt.listOf(new String[] {"1", "3"}))).createTimeStart("2023-11-7").endTime("").taskTypeQ("1")).enqueue(new com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil$getNewTask$1(p5));
            return;
        } else {
            com.yunke.helper.task.TaskId.get().mTrusteeship = 0;
            if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                com.yunke.helper.task.TaskId.get().mBreak = 1;
                com.yunke.helper.task.TaskId.stop();
            }
            return;
        }
    }

    public final boolean b()
    {
        String v0_1;
        String v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "string");
        if (v0_5.length() <= 0) {
            v0_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        } else {
            v0_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
        }
        if (v0_1 != null) {
            String v0_3 = v0_1.f();
            if (v0_3 != null) {
                boolean v1_3 = com.yunke.common.utils.e.u(v0_3.getWorkStart(), v0_3.getWorkEnd());
                if (!v1_3) {
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.q(v0_3.getWorkStart(), v0_3.getWorkEnd());
                }
                return v1_3;
            }
        }
        return 0;
    }

    public final void c(android.content.Context p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskEntity");
        com.yunke.helper.w0.h(1000);
        if (com.blankj.utilcode.util.g1.r()) {
            com.yunke.util.LogUtils.a.c("解锁失败----");
            com.yunke.util.j.d("解锁失败---showActivity");
            com.yunke.common.utils.x.c(p3, "【自动托管失败】可能由于您的手机密码解锁设置不正确导致自动托管失败，请在托管设置中修改手机密码，若密码正确请联系客服解决。");
            this.f();
            return;
        } else {
            String v0_4 = new android.content.Intent(p3, com.yunke.helper.ui.wxWindows.HostingReminderActivity);
            v0_4.putExtra("entity", com.yunke.util.GsonUtils.a.d(p4));
            p3.startActivity(v0_4);
            return;
        }
    }

    public final void d(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.LogUtils.a.c("startHosting------");
        com.yunke.util.j.d("startHosting------");
        if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
            android.content.Intent v0_1 = com.yunke.helper.script.Script.a;
            if (!v0_1.o()) {
                if (!com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.e(p4)) {
                    com.yunke.util.j.d("---当前不是闲置状态 , 接着等待");
                    return;
                } else {
                    if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                        com.yunke.util.j.d("托管到达时间了，去开启队列");
                        v0_1.x(0);
                        android.content.Intent v0_4 = new android.content.Intent();
                        v0_4.putExtra("type", "startTask");
                        v0_4.setClass(p4, com.yunke.helper.autoTask.AutoTaskQueueService);
                        p4.startService(v0_4);
                        return;
                    } else {
                        com.yunke.util.j.d("---当前没有开启权限，放弃操作");
                        com.yunke.common.utils.x.c(p4, "【自动托管失败】当前权限未开启，请开启权限后重试");
                        this.f();
                        return;
                    }
                }
            }
        }
        com.yunke.util.j.d("-----当前在执行任务中。不做处理");
        if (!this.b()) {
            com.yunke.util.j.d("-----当前超出了执行时间，吧本次任务中断掉吧");
            com.yunke.helper.task.TaskId.get().mBreak = 1;
            String v4_6 = com.yunke.helper.script.Script.a;
            v4_6.z();
            v4_6.Q();
            com.yunke.helper.task.TaskId.stop();
        }
        return;
    }

    public final void e(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a(p2);
        return;
    }

    public final void f()
    {
        com.yunke.helper.task.TaskId.get().mTrusteeship = 0;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_7 = com.yunke.common.utils.b0.h("key_custody_time", "");
        int v2_2 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_1 = com.yunke.util.GsonUtils.a.a(v0_7, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v2_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1);
        }
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_2 = Boolean.FALSE;
        v2_2.p(v0_2);
        v2_2.q(v0_2);
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v2_2));
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
        return;
    }
}
