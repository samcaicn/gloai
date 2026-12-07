package com.yunke.util;
public final class TaskGlobalTimesManager {
    public static final com.yunke.util.TaskGlobalTimesManager a = None;
    public static final String b = "key_start_time";
    public static final String c = "key_wakeup_time";
    public static final String d = "key_last_message";
    public static final String e = "key_ydjjr_message";
    public static final String f = "key_video_send_service";
    public static final String g = "key_video_send_start_time";
    public static final String h = "key_ai_task_execute_start_time";
    private static final java.util.concurrent.ConcurrentHashMap i;

    static TaskGlobalTimesManager()
    {
        com.yunke.util.TaskGlobalTimesManager.a = new com.yunke.util.TaskGlobalTimesManager();
        com.yunke.util.TaskGlobalTimesManager.i = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    private TaskGlobalTimesManager()
    {
        return;
    }

    public static synthetic void c(com.yunke.util.TaskGlobalTimesManager p0, String p1, long p2, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = System.currentTimeMillis();
        }
        p0.b(p1, p2);
        return;
    }

    public static synthetic void n(com.yunke.util.TaskGlobalTimesManager p0, String p1, long p2, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = System.currentTimeMillis();
        }
        p0.m(p1, p2);
        return;
    }

    public static synthetic boolean p(com.yunke.util.TaskGlobalTimesManager p6, String p7, long p8, long p10, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p10 = System.currentTimeMillis();
        }
        return p6.o(p7, p8, p10);
    }

    public final void a()
    {
        com.yunke.util.TaskGlobalTimesManager.i.clear();
        com.yunke.util.j.c("TaskGlobalTimesManager", "已清除所有时间戳");
        return;
    }

    public final void b(String p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        long v0_1 = this.g(p5);
        this.m(p5, p6);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("强制更新时间戳[");
        v2_1.append(p5);
        v2_1.append("]: ");
        v2_1.append(v0_1);
        v2_1.append(" -> ");
        v2_1.append(p6);
        com.yunke.util.j.c("TaskGlobalTimesManager", v2_1.toString());
        return;
    }

    public final java.util.Set d()
    {
        java.util.Set v0_1 = com.yunke.util.TaskGlobalTimesManager.i.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "timestampMap.keys");
        return v0_1;
    }

    public final long e(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        long v0_2 = this.g(p5);
        if (v0_2 != 0) {
            return (System.currentTimeMillis() - v0_2);
        } else {
            return -1;
        }
    }

    public final long f(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        long v0_3 = this.g(p5);
        if (v0_3 != 0) {
            return ((System.currentTimeMillis() - v0_3) / ((long) 1000));
        } else {
            return -1;
        }
    }

    public final long g(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        java.util.concurrent.atomic.AtomicLong v3_2 = ((java.util.concurrent.atomic.AtomicLong) com.yunke.util.TaskGlobalTimesManager.i.get(p3));
        if (v3_2 == null) {
            return 0;
        } else {
            return v3_2.get();
        }
    }

    public final boolean h(String p9, long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "key");
        long v0_3 = System.currentTimeMillis();
        StringBuilder v2_5 = this.g(p9);
        int v5 = 1;
        if (v2_5 != 0) {
            long v0_2 = ((v0_3 - v2_5) / ((long) 1000));
            if (v0_2 <= p10) {
                v5 = 0;
            }
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("时间戳[");
            v2_4.append(p9);
            v2_4.append("]判断: 已过去");
            v2_4.append(v0_2);
            v2_4.append("秒, 是否超过");
            v2_4.append(p10);
            v2_4.append("秒: ");
            v2_4.append(v5);
            com.yunke.util.j.c("TaskGlobalTimesManager", v2_4.toString());
            return v5;
        } else {
            StringBuilder v10_2 = new StringBuilder();
            v10_2.append("时间戳[");
            v10_2.append(p9);
            v10_2.append("]未初始化");
            com.yunke.util.j.c("TaskGlobalTimesManager", v10_2.toString());
            return 1;
        }
    }

    public final boolean i(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        if (this.g(p5) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean j(String p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        return (this.h(p2, p3) ^ 1);
    }

    public final boolean k(String p4)
    {
        int v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "key");
        if (com.yunke.util.TaskGlobalTimesManager.i.remove(p4) == null) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        if (v0_3 != 0) {
            String v1_0 = new StringBuilder();
            v1_0.append("已移除时间戳[");
            v1_0.append(p4);
            v1_0.append(93);
            com.yunke.util.j.c("TaskGlobalTimesManager", v1_0.toString());
        }
        return v0_3;
    }

    public final void l(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        com.yunke.util.TaskGlobalTimesManager.i.remove(p3);
        String v0_4 = new StringBuilder();
        v0_4.append("时间戳[");
        v0_4.append(p3);
        v0_4.append("]已重置为0");
        com.yunke.util.j.c("TaskGlobalTimesManager", v0_4.toString());
        return;
    }

    public final void m(String p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        StringBuilder v0_3 = com.yunke.util.TaskGlobalTimesManager.i;
        StringBuilder v1_0 = v0_3.get(p3);
        if (v1_0 == null) {
            v1_0 = new java.util.concurrent.atomic.AtomicLong();
            StringBuilder v0_4 = v0_3.putIfAbsent(p3, v1_0);
            if (v0_4 != null) {
                v1_0 = v0_4;
            }
        }
        ((java.util.concurrent.atomic.AtomicLong) v1_0).set(p4);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("设置时间戳[");
        v0_2.append(p3);
        v0_2.append("]: ");
        v0_2.append(p4);
        com.yunke.util.j.c("TaskGlobalTimesManager", v0_2.toString());
        return;
    }

    public final boolean o(String p4, long p5, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "key");
        if (!this.h(p4, p5)) {
            long v7_1 = this.f(p4);
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append("时间戳[");
            v0_1.append(p4);
            v0_1.append("]未超过");
            v0_1.append(p5);
            v0_1.append("秒(已过去");
            v0_1.append(v7_1);
            v0_1.append("秒)，不更新");
            com.yunke.util.j.c("TaskGlobalTimesManager", v0_1.toString());
            return 0;
        } else {
            this.m(p4, p7);
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("时间戳[");
            v0_3.append(p4);
            v0_3.append("]已超过");
            v0_3.append(p5);
            v0_3.append("秒，更新为: ");
            v0_3.append(p7);
            com.yunke.util.j.c("TaskGlobalTimesManager", v0_3.toString());
            return 1;
        }
    }
}
