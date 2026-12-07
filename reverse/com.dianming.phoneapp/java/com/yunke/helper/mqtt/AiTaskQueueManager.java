package com.yunke.helper.mqtt;
public final class AiTaskQueueManager {
    public static final com.yunke.helper.mqtt.AiTaskQueueManager a = None;
    private static final String b = "AiTaskQueueManager";
    private static final String c = "ai_task_queue_list";
    private static final java.text.SimpleDateFormat d = None;
    private static final java.util.concurrent.CopyOnWriteArrayList e = None;
    private static volatile boolean f = False;
    private static final int g = 3;
    public static final int h;

    static AiTaskQueueManager()
    {
        com.yunke.helper.mqtt.AiTaskQueueManager.a = new com.yunke.helper.mqtt.AiTaskQueueManager();
        com.yunke.helper.mqtt.AiTaskQueueManager.d = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        com.yunke.helper.mqtt.AiTaskQueueManager.e = new java.util.concurrent.CopyOnWriteArrayList();
        com.yunke.helper.mqtt.AiTaskQueueManager.h = 8;
        return;
    }

    private AiTaskQueueManager()
    {
        return;
    }

    public static final synthetic boolean a(com.yunke.helper.mqtt.AiTaskQueueManager p0, com.yunke.helper.mqtt.AiTaskEntity p1)
    {
        return p0.n(p1);
    }

    private final void f()
    {
        if (com.yunke.helper.mqtt.AiTaskQueueManager.f) {
            return;
        } else {
            if (!com.yunke.helper.mqtt.AiTaskQueueManager.f) {
                com.yunke.helper.mqtt.AiTaskQueueManager.a.o();
                com.yunke.helper.mqtt.AiTaskQueueManager.f = 1;
            }
            return;
        }
    }

    private final boolean n(com.yunke.helper.mqtt.AiTaskEntity p5)
    {
        try {
            String v1_3 = com.yunke.helper.mqtt.AiTaskQueueManager.d.parse(p5.p());
        } catch (Exception) {
            String v1_4 = p5.v();
            int v5_1 = p5.p();
            java.util.Date v2_1 = new StringBuilder();
            v2_1.append("解析 endTime 异常 taskKey=");
            v2_1.append(v1_4);
            v2_1.append(" endTime=");
            v2_1.append(v5_1);
            com.yunke.util.j.c("AiTaskQueueManager", v2_1.toString());
            return 0;
        }
        if ((v1_3 == null) || (!new java.util.Date().after(v1_3))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void o()
    {
        try {
            String v1_7 = com.yunke.common.utils.b0.h("ai_task_queue_list", "");
        } catch (String v1_5) {
            String v1_6 = v1_5.getMessage();
            StringBuilder v2_6 = new StringBuilder();
            v2_6.append("loadFromLocal 异常: ");
            v2_6.append(v1_6);
            com.yunke.util.j.c("AiTaskQueueManager", v2_6.toString());
            return;
        }
        if (android.text.TextUtils.isEmpty(v1_7)) {
            return;
        } else {
            String v1_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v1_7, new com.yunke.helper.mqtt.AiTaskQueueManager$loadFromLocal$list$1().getType()));
            if (v1_2 != null) {
                if (!v1_2.isEmpty()) {
                    StringBuilder v2_2 = com.yunke.helper.mqtt.AiTaskQueueManager.e;
                    v2_2.clear();
                    v2_2.addAll(v1_2);
                    String v1_3 = v2_2.size();
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("从本地恢复AI任务队列 数量=");
                    v2_4.append(v1_3);
                    com.yunke.util.j.a("AiTaskQueueManager", v2_4.toString());
                    return;
                } else {
                }
            }
            return;
        }
    }

    private final void s()
    {
        try {
            com.yunke.common.utils.b0.s("ai_task_queue_list", new com.google.gson.Gson().toJson(kotlin.collections.CollectionsKt.toList(com.yunke.helper.mqtt.AiTaskQueueManager.e)));
            return;
        } catch (String v0_2) {
            String v0_3 = v0_2.getMessage();
            String v1_1 = new StringBuilder();
            v1_1.append("saveToLocal 异常: ");
            v1_1.append(v0_3);
            com.yunke.util.j.c("AiTaskQueueManager", v1_1.toString());
            return;
        }
    }

    public final declared_synchronized boolean b(com.yunke.helper.mqtt.AiTaskEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "task");
        this.f();
        String v0_2 = com.yunke.helper.mqtt.AiTaskQueueManager.e;
        if ((v0_2 == null) || (!v0_2.isEmpty())) {
            String v0_5 = v0_2.iterator();
            while (v0_5.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.mqtt.AiTaskEntity) v0_5.next()).v(), p6.v())) {
                    int v6_1 = p6.v();
                    StringBuilder v1_6 = new StringBuilder();
                    v1_6.append("任务已存在，跳过 taskKey=");
                    v1_6.append(v6_1);
                    com.yunke.util.j.a("AiTaskQueueManager", v1_6.toString());
                    return 0;
                }
            }
        } else {
        }
        String v0_3 = com.yunke.helper.mqtt.AiTaskQueueManager.e;
        v0_3.add(p6);
        this.s();
        String v2_2 = p6.v();
        int v6_4 = p6.w();
        String v0_4 = v0_3.size();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("任务入队成功 taskKey=");
        v3_1.append(v2_2);
        v3_1.append(" taskName=");
        v3_1.append(v6_4);
        v3_1.append(" 当前队列大小=");
        v3_1.append(v0_4);
        com.yunke.util.j.a("AiTaskQueueManager", v3_1.toString());
        return 1;
    }

    public final declared_synchronized int c()
    {
        this.f();
        String v0_0 = com.yunke.helper.mqtt.AiTaskQueueManager.e;
        int v1_0 = v0_0.size();
        kotlin.collections.CollectionsKt.removeAll(v0_0, com.yunke.helper.mqtt.AiTaskQueueManager$a.a);
        int v1_1 = (v1_0 - v0_0.size());
        if (v1_1 > 0) {
            this.s();
            String v0_2 = v0_0.size();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("清理过期任务 数量=");
            v3_1.append(v1_1);
            v3_1.append(" 剩余=");
            v3_1.append(v0_2);
            com.yunke.util.j.a("AiTaskQueueManager", v3_1.toString());
        }
        return v1_1;
    }

    public final declared_synchronized void d()
    {
        com.yunke.helper.mqtt.AiTaskQueueManager.e.clear();
        this.s();
        com.yunke.util.j.a("AiTaskQueueManager", "已清空所有AI任务");
        return;
    }

    public final boolean e(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        this.f();
        java.util.Iterator v0_2 = com.yunke.helper.mqtt.AiTaskQueueManager.e;
        if ((v0_2 == null) || (!v0_2.isEmpty())) {
            java.util.Iterator v0_1 = v0_2.iterator();
            while (v0_1.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.mqtt.AiTaskEntity) v0_1.next()).v(), p4)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final java.util.List g()
    {
        this.f();
        return kotlin.collections.CollectionsKt.toList(com.yunke.helper.mqtt.AiTaskQueueManager.e);
    }

    public final java.util.List h()
    {
        this.f();
        java.util.Date v0_1 = new java.util.Date();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        java.util.Iterator v1_1 = com.yunke.helper.mqtt.AiTaskQueueManager.e.iterator();
        while (v1_1.hasNext()) {
            Object v3_0 = v1_1.next();
            boolean v4_1 = ((com.yunke.helper.mqtt.AiTaskEntity) v3_0);
            boolean v5_0 = com.yunke.helper.mqtt.AiTaskQueueManager.d;
            java.util.Date v6_1 = v5_0.parse(v4_1.u());
            boolean v4_3 = v5_0.parse(v4_1.p());
            if ((v6_1 != null) && ((v4_3) && ((v0_1.after(v6_1)) && (v0_1.before(v4_3))))) {
                v2_1.add(v3_0);
            }
        }
        return v2_1;
    }

    public final int i()
    {
        this.f();
        return com.yunke.helper.mqtt.AiTaskQueueManager.e.size();
    }

    public final com.yunke.helper.mqtt.AiTaskEntity j(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        this.f();
        java.util.Iterator v0_2 = com.yunke.helper.mqtt.AiTaskQueueManager.e.iterator();
        while (v0_2.hasNext()) {
            com.yunke.helper.mqtt.AiTaskEntity v1_0 = v0_2.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.mqtt.AiTaskEntity) v1_0).v(), p4)) {
            }
            return ((com.yunke.helper.mqtt.AiTaskEntity) v1_0);
        }
        v1_0 = 0;
        return ((com.yunke.helper.mqtt.AiTaskEntity) v1_0);
    }

    public final java.util.List k(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskType");
        this.f();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_2 = com.yunke.helper.mqtt.AiTaskQueueManager.e.iterator();
        while (v0_2.hasNext()) {
            Object v2_0 = v0_2.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.mqtt.AiTaskEntity) v2_0).x(), p5)) {
                v1_1.add(v2_0);
            }
        }
        return v1_1;
    }

    public final boolean l(String p3)
    {
        if ((p3 != null) && (p3.length() != 0)) {
            com.yunke.util.j.c("AiTaskQueueManager", "没有开启，忽略");
            return 0;
        } else {
            com.yunke.util.j.c("AiTaskQueueManager", "消息为空，忽略");
            return 0;
        }
    }

    public final boolean m()
    {
        return (this.h().isEmpty() ^ 1);
    }

    public final void p(com.yunke.helper.mqtt.AiTaskEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "entity");
        StringBuilder v0_4 = com.yunke.helper.mqtt.AiTaskQueueManager.e.iterator();
        while (v0_4.hasNext()) {
            com.yunke.helper.autoTask.AiTaskExecuteService$Companion v1_0 = v0_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.mqtt.AiTaskEntity) v1_0).v(), p7.v())) {
            }
            com.yunke.helper.autoTask.AiTaskExecuteService$Companion v1_1 = ((com.yunke.helper.mqtt.AiTaskEntity) v1_0);
            if (v1_1 != null) {
                v1_1.B((v1_1.t() + 1));
                this.s();
                if (v1_1.t() <= 3) {
                    com.yunke.helper.autoTask.AiTaskExecuteService$Companion v1_2 = v1_1.t();
                    String v3_4 = p7.v();
                    StringBuilder v4_2 = new StringBuilder();
                    v4_2.append("执行任务 第");
                    v4_2.append(v1_2);
                    v4_2.append("次尝试 taskKey=");
                    v4_2.append(v3_4);
                    com.yunke.util.j.a("AiTaskQueueManager", v4_2.toString());
                } else {
                    StringBuilder v0_7 = v1_1.t();
                    com.yunke.helper.autoTask.AiTaskExecuteService$Companion v1_15 = p7.v();
                    String v3_12 = new StringBuilder();
                    v3_12.append("任务重试次数超限(");
                    v3_12.append(v0_7);
                    v3_12.append(")，删除 taskKey=");
                    v3_12.append(v1_15);
                    com.yunke.util.j.c("AiTaskQueueManager", v3_12.toString());
                    this.q(p7.v());
                    this.t();
                    return;
                }
            }
            this.q(p7.v());
            com.yunke.helper.autoTask.AiTaskExecuteService$Companion v1_6 = p7.r();
            switch (v1_6.hashCode()) {
                case -2118993920:
                    if (v1_6.equals("ai_task_wx_circle_of_friends_config")) {
                        com.yunke.helper.autoTask.AiTaskExecuteService.a.a(p7, 1);
                        return;
                    } else {
                    }
                case -829306181:
                    if (v1_6.equals("ai_task_douyin_customer_config")) {
                        com.yunke.helper.autoTask.AiTaskExecuteService.a.a(p7, 1);
                        return;
                    } else {
                    }
                case -253846396:
                    if (v1_6.equals("ai_task_xhs_customer_config")) {
                        com.yunke.helper.autoTask.AiTaskExecuteService.a.a(p7, 1);
                        return;
                    } else {
                    }
                case 1172194682:
                    if (v1_6.equals("ai_task_douyin_publish_config")) {
                        com.yunke.helper.autoTask.AiTaskExecuteService.a.a(p7, 1);
                        return;
                    } else {
                    }
                case 1329305233:
                    if (!v1_6.equals("ai_task_xhs_publish_config")) {
                    } else {
                        com.yunke.helper.autoTask.AiTaskExecuteService.a.a(p7, 1);
                        return;
                    }
                default:
            }
            String v7_2 = p7.r();
            StringBuilder v0_6 = new StringBuilder();
            v0_6.append("openTask 暂不支持 pushType=");
            v0_6.append(v7_2);
            com.yunke.util.j.c("AiTaskQueueManager", v0_6.toString());
            return;
        }
        v1_0 = 0;
    }

    public final declared_synchronized boolean q(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskKey");
        this.f();
        String v0_2 = com.yunke.helper.mqtt.AiTaskQueueManager.e;
        boolean v1_2 = kotlin.collections.CollectionsKt.removeAll(v0_2, new com.yunke.helper.mqtt.AiTaskQueueManager$b(p6));
        if (!v1_2) {
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("删除任务未找到 taskKey=");
            v2_1.append(p6);
            com.yunke.util.j.a("AiTaskQueueManager", v2_1.toString());
        } else {
            this.s();
            String v0_1 = v0_2.size();
            String v3_2 = new StringBuilder();
            v3_2.append("任务已删除 taskKey=");
            v3_2.append(p6);
            v3_2.append(" 当前队列大小=");
            v3_2.append(v0_1);
            com.yunke.util.j.a("AiTaskQueueManager", v3_2.toString());
        }
        return v1_2;
    }

    public final declared_synchronized int r(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskType");
        this.f();
        String v0_3 = com.yunke.helper.mqtt.AiTaskQueueManager.e;
        int v1_1 = v0_3.size();
        kotlin.collections.CollectionsKt.removeAll(v0_3, new com.yunke.helper.mqtt.AiTaskQueueManager$c(p5));
        int v1_0 = (v1_1 - v0_3.size());
        if (v1_0 > 0) {
            this.s();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("按类型删除任务 taskType=");
            v2_1.append(p5);
            v2_1.append(" 删除数量=");
            v2_1.append(v1_0);
            com.yunke.util.j.a("AiTaskQueueManager", v2_1.toString());
        }
        return v1_0;
    }

    public final boolean t()
    {
        int v0_0 = this.h();
        if (!v0_0.isEmpty()) {
            this.p(((com.yunke.helper.mqtt.AiTaskEntity) v0_0.get(0)));
            return 1;
        } else {
            return 0;
        }
    }
}
