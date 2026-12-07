package com.yunke.helper.autoTask;
public final class TaskWindowsManager {
    public static final com.yunke.helper.autoTask.TaskWindowsManager a = None;
    private static final String b = "TaskWindowsManager";
    private static final java.util.List c;
    public static final int d;

    static TaskWindowsManager()
    {
        com.yunke.helper.autoTask.TaskWindowsManager.a = new com.yunke.helper.autoTask.TaskWindowsManager();
        com.yunke.helper.autoTask.TaskWindowsManager.c = kotlin.collections.CollectionsKt.listOf(new String[] {"1", "2", "4", "5"}));
        com.yunke.helper.autoTask.TaskWindowsManager.d = 8;
        return;
    }

    private TaskWindowsManager()
    {
        return;
    }

    public static synthetic void c(com.yunke.helper.autoTask.TaskWindowsManager p6, android.content.Context p7, String p8, String p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = "1";
        }
        p6.b(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.repository.db.table.TaskWindowsModel f(com.yunke.helper.autoTask.TaskWindowsManager p0, android.content.Context p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = com.yunke.helper.autoTask.TaskWindowsManager.c;
        }
        return p0.e(p1, p2, p3);
    }

    public static synthetic java.util.List i(com.yunke.helper.autoTask.TaskWindowsManager p0, android.content.Context p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = com.yunke.helper.autoTask.TaskWindowsManager.c;
        }
        return p0.h(p1, p2, p3);
    }

    public final void a(android.content.Context p10, String p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "taskEntity");
        com.yunke.helper.autoTask.TaskWindowsManager.c(this, p10, p11, p12, p13, 0, 16, 0);
        return;
    }

    public final void b(android.content.Context p11, String p12, String p13, String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "taskTypeQ");
        if (p13.length() != 0) {
            if (com.yunke.helper.autoTask.TaskWindowsManager.c.contains(p15)) {
                if (com.yunke.repository.db.AppDB.Companion.get(p11).getTaskWindowsDao().insertIgnore(new com.yunke.repository.db.table.TaskWindowsModel(p12, p13, p14, 0, p15, 8, 0)) == -1) {
                    String v11_5 = new StringBuilder();
                    v11_5.append("任务已存在，跳过新增: userId=");
                    v11_5.append(p12);
                    v11_5.append(", taskKey=");
                    v11_5.append(p13);
                    com.yunke.util.j.a("TaskWindowsManager", v11_5.toString());
                    return;
                } else {
                    String v11_8 = new StringBuilder();
                    v11_8.append("新增任务成功: userId=");
                    v11_8.append(p12);
                    v11_8.append(", taskKey=");
                    v11_8.append(p13);
                    v11_8.append(", taskTypeQ=");
                    v11_8.append(p15);
                    com.yunke.util.j.a("TaskWindowsManager", v11_8.toString());
                    return;
                }
            } else {
                String v11_11 = new StringBuilder();
                v11_11.append("不支持的平台 taskTypeQ=");
                v11_11.append(p15);
                v11_11.append("，跳过入库: taskKey=");
                v11_11.append(p13);
                com.yunke.util.j.a("TaskWindowsManager", v11_11.toString());
                return;
            }
        } else {
            String v11_14 = new StringBuilder();
            v11_14.append("taskKey=");
            v11_14.append(p13);
            v11_14.append(", 异常不去存储");
            com.yunke.util.j.a("TaskWindowsManager", v11_14.toString());
            return;
        }
    }

    public final com.yunke.repository.db.table.TaskWindowsModel d(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        return com.yunke.helper.autoTask.TaskWindowsManager.f(this, p8, p9, 0, 4, 0);
    }

    public final com.yunke.repository.db.table.TaskWindowsModel e(android.content.Context p6, String p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "platforms");
        int v2_0;
        String v6_3 = com.yunke.repository.db.AppDB.Companion.get(p6).getTaskWindowsDao().getLatestGlobalTaskAcrossPlatforms(p7, p8);
        if (v6_3 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v6_3.getTaskKey();
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("跨平台查询最新任务: userId=");
        v3_1.append(p7);
        v3_1.append(", platforms=");
        v3_1.append(p8);
        v3_1.append(", result=");
        v3_1.append(v2_0);
        com.yunke.util.j.a("TaskWindowsManager", v3_1.toString());
        return v6_3;
    }

    public final java.util.List g(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        return com.yunke.helper.autoTask.TaskWindowsManager.i(this, p8, p9, 0, 4, 0);
    }

    public final java.util.List h(android.content.Context p6, String p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "platforms");
        int v2_0;
        String v6_3 = com.yunke.repository.db.AppDB.Companion.get(p6).getTaskWindowsDao().getLatestGlobalTasksAcrossPlatforms(p7, p8);
        if (v6_3 == null) {
            v2_0 = 0;
        } else {
            v2_0 = Integer.valueOf(v6_3.size());
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("跨平台查询任务列表: userId=");
        v3_1.append(p7);
        v3_1.append(", platforms=");
        v3_1.append(p8);
        v3_1.append(", size=");
        v3_1.append(v2_0);
        com.yunke.util.j.a("TaskWindowsManager", v3_1.toString());
        return v6_3;
    }

    public final com.yunke.repository.db.table.TaskWindowsModel j(android.content.Context p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "userId");
        String v2_0;
        String v6_2 = com.yunke.repository.db.AppDB.Companion.get(p6).getTaskWindowsDao().getLatestTask(p7);
        if (v6_2 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v6_2.getTaskKey();
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("查询最新任务: userId=");
        v3_1.append(p7);
        v3_1.append(", result=");
        v3_1.append(v2_0);
        com.yunke.util.j.a("TaskWindowsManager", v3_1.toString());
        return v6_2;
    }

    public final com.yunke.repository.db.table.TaskWindowsModel k(android.content.Context p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskTypeQ");
        int v2_0;
        String v6_3 = com.yunke.repository.db.AppDB.Companion.get(p6).getTaskWindowsDao().getLatestTaskByPlatform(p7, p8);
        if (v6_3 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v6_3.getTaskKey();
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("按平台查询最新任务: userId=");
        v3_1.append(p7);
        v3_1.append(", taskTypeQ=");
        v3_1.append(p8);
        v3_1.append(", result=");
        v3_1.append(v2_0);
        com.yunke.util.j.a("TaskWindowsManager", v3_1.toString());
        return v6_3;
    }

    public final void l(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        try {
            com.yunke.repository.db.AppDB.Companion.get(p3).getTaskWindowsDao().deleteAllTask(p4);
            String v3_2 = new StringBuilder();
            v3_2.append("删除所有任务成功: userId=");
            v3_2.append(p4);
            com.yunke.util.j.a("TaskWindowsManager", v3_2.toString());
            return;
        } catch (String v3_4) {
            String v3_5 = v3_4.getMessage();
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("删除所有任务异常: ");
            v4_2.append(v3_5);
            com.yunke.util.j.c("TaskWindowsManager", v4_2.toString());
            return;
        }
    }

    public final void m(android.content.Context p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskKey");
        if (p8.length() != 0) {
            String v6_3 = com.yunke.repository.db.AppDB.Companion.get(p6).getTaskWindowsDao().deleteTask(p7, p8);
            if (v6_3 <= null) {
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("删除任务失败(未找到): userId=");
                v3_1.append(p7);
                v3_1.append(", taskKey=");
                v3_1.append(p8);
                v3_1.append(", count=");
                v3_1.append(v6_3);
                com.yunke.util.j.a("TaskWindowsManager", v3_1.toString());
                return;
            } else {
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("删除任务成功: userId=");
                v3_3.append(p7);
                v3_3.append(", taskKey=");
                v3_3.append(p8);
                v3_3.append(", count=");
                v3_3.append(v6_3);
                com.yunke.util.j.a("TaskWindowsManager", v3_3.toString());
                return;
            }
        } else {
            String v6_7 = new StringBuilder();
            v6_7.append("removeTask---taskKey=");
            v6_7.append(p8);
            v6_7.append(", 异常不去存储");
            com.yunke.util.j.a("TaskWindowsManager", v6_7.toString());
            return;
        }
    }
}
