package com.yunke.guitask.service;
public final class GuiTaskService$a extends com.yunke.guitask.service.b$a {
    public final synthetic com.yunke.guitask.service.GuiTaskService a;

    public GuiTaskService$a(com.yunke.guitask.service.GuiTaskService p1)
    {
        this.a = p1;
        return;
    }

    public com.yunke.guitask.service.TaskStatus B()
    {
        com.yunke.guitask.service.TaskStatus v2;
        String v0_10;
        if (!com.yunke.guitask.service.GuiTaskService.i(this.a)) {
            if ((com.yunke.guitask.service.GuiTaskService.a(this.a) != 0) || (com.yunke.guitask.service.GuiTaskService.c(this.a).length() != 0)) {
                if ((com.yunke.guitask.service.GuiTaskService.a(this.a) <= 0) || (com.yunke.guitask.service.GuiTaskService.b(this.a) == null)) {
                    if (com.yunke.guitask.service.GuiTaskService.a(this.a) > 0) {
                        v0_10 = "RUNNING";
                        v2 = v0_10;
                        return new com.yunke.guitask.service.TaskStatus(v2, com.yunke.guitask.service.GuiTaskService.a(this.a), com.yunke.guitask.service.GuiTaskService.d(this.a), com.yunke.guitask.service.GuiTaskService.c(this.a), com.yunke.guitask.service.GuiTaskService.f(this.a), com.yunke.guitask.service.GuiTaskService.g(this.a));
                    }
                } else {
                    v0_10 = "COMPLETED";
                }
            }
            v2 = "IDLE";
        } else {
            v0_10 = "STOPPED";
        }
        return new com.yunke.guitask.service.TaskStatus(v2, com.yunke.guitask.service.GuiTaskService.a(this.a), com.yunke.guitask.service.GuiTaskService.d(this.a), com.yunke.guitask.service.GuiTaskService.c(this.a), com.yunke.guitask.service.GuiTaskService.f(this.a), com.yunke.guitask.service.GuiTaskService.g(this.a));
    }

    public void C(com.yunke.guitask.service.c p3)
    {
        if (p3 != null) {
            com.yunke.guitask.service.GuiTaskService.h(this.a).register(p3);
            timber.log.Timber$b v3_1 = timber.log.Timber.a.v(this.a.J());
            String v2_3 = com.yunke.guitask.service.GuiTaskService.h(this.a).getRegisteredCallbackCount();
            Object[] v0_2 = new StringBuilder();
            v0_2.append("注册任务结果回调，当前回调数: ");
            v0_2.append(v2_3);
            Object[] v0_4 = new Object[0];
            v3_1.a(v0_2.toString(), v0_4);
        }
        return;
    }

    public com.yunke.guitask.service.TaskResult K()
    {
        return com.yunke.guitask.service.GuiTaskService.b(this.a);
    }

    public boolean f()
    {
        if (!com.yunke.guitask.service.GuiTaskService.i(this.a)) {
            Object[] v3_9 = this.a;
            timber.log.Timber$b v1_1 = new android.content.Intent(v3_9, v3_9.H());
            v1_1.setAction("com.yunke.guitask.STOP_TASK");
            this.a.startService(v1_1);
            Object[] v4_0 = new Object[0];
            timber.log.Timber.a.v(this.a.J()).a("通过AIDL停止任务", v4_0);
            return 1;
        } else {
            Object[] v4_1 = new Object[0];
            timber.log.Timber.a.v(this.a.J()).a("任务已经停止", v4_1);
            return 1;
        }
    }

    public void j(com.yunke.guitask.service.c p3)
    {
        if (p3 != null) {
            com.yunke.guitask.service.GuiTaskService.h(this.a).unregister(p3);
            timber.log.Timber$b v3_1 = timber.log.Timber.a.v(this.a.J());
            String v2_3 = com.yunke.guitask.service.GuiTaskService.h(this.a).getRegisteredCallbackCount();
            Object[] v0_2 = new StringBuilder();
            v0_2.append("注销任务结果回调，当前回调数: ");
            v0_2.append(v2_3);
            Object[] v0_4 = new Object[0];
            v3_1.a(v0_2.toString(), v0_4);
        }
        return;
    }

    public boolean x(String p5, String p6, boolean p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskTitle");
        if (p5.length() != 0) {
            if ((com.yunke.guitask.service.GuiTaskService.a(this.a) > 0) && (!com.yunke.guitask.service.GuiTaskService.i(this.a))) {
                String v3_0 = new Object[0];
                timber.log.Timber.a.v(this.a.J()).r("任务正在运行中，无法启动新任务", v3_0);
                this.f();
            }
            com.yunke.guitask.service.GuiTaskService.n(this.a, 0);
            com.yunke.guitask.service.GuiTaskService.m(this.a, 0);
            com.yunke.guitask.service.GuiTaskService.r(this.a, 0);
            this.a.S(0);
            com.yunke.guitask.service.GuiTaskService.e(this.a).clear();
            com.yunke.guitask.service.GuiTaskService.l(this.a, 0);
            com.yunke.guitask.service.GuiTaskService.o(this.a, p5);
            com.yunke.guitask.service.GuiTaskService.q(this.a, p7);
            if (p8 <= null) {
                p8 = 20;
            } else {
            }
            com.yunke.guitask.service.GuiTaskService.p(this.a, p8);
            int v1_15 = this.a;
            timber.log.Timber$b v8_2 = new android.content.Intent(v1_15, v1_15.H());
            int v1_16 = this.a;
            v8_2.setAction("com.yunke.guitask.START_TASK");
            v8_2.putExtra("task_description", p5);
            v8_2.putExtra("task_title", p6);
            v8_2.putExtra("show_floating_window", p7);
            v8_2.putExtra("max_rounds", com.yunke.guitask.service.GuiTaskService.d(v1_16));
            this.a.startForegroundService(v8_2);
            timber.log.Timber$b v8_4 = timber.log.Timber.a.v(this.a.J());
            int v1_23 = com.yunke.guitask.service.GuiTaskService.d(this.a);
            StringBuilder v2_11 = new StringBuilder();
            v2_11.append("通过AIDL启动任务: taskDescription=");
            v2_11.append(p5);
            v2_11.append(", taskTitle=");
            v2_11.append(p6);
            v2_11.append(", 最大轮数: ");
            v2_11.append(v1_23);
            v2_11.append(", 显示悬浮窗: ");
            v2_11.append(p7);
            Object[] v6_5 = new Object[0];
            v8_4.a(v2_11.toString(), v6_5);
            return 1;
        } else {
            Object[] v7_1 = new Object[0];
            timber.log.Timber.a.v(this.a.J()).r("任务描述为空", v7_1);
            return 0;
        }
    }
}
