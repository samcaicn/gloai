package com.yunke.util;
public final class TaskCompleteFailRecord {
    public static final com.yunke.util.TaskCompleteFailRecord INSTANCE = None;
    private static final int MAX_SIZE = 50;
    private static final String TAG = "TaskCompleteFailRecord";
    private static final com.google.gson.Gson gson;
    private static final Object lock;

    static TaskCompleteFailRecord()
    {
        com.yunke.util.TaskCompleteFailRecord.INSTANCE = new com.yunke.util.TaskCompleteFailRecord();
        com.yunke.util.TaskCompleteFailRecord.gson = new com.google.gson.Gson();
        com.yunke.util.TaskCompleteFailRecord.lock = new Object();
        return;
    }

    private TaskCompleteFailRecord()
    {
        return;
    }

    private final java.util.List readList()
    {
        java.util.List v0_6 = com.yunke.common.utils.b0.h("key_task_complete_fail_record", "");
        if (v0_6 != null) {
            if (v0_6.length() != 0) {
                java.util.List v0_2 = ((java.util.List) com.yunke.util.TaskCompleteFailRecord.gson.fromJson(v0_6, new com.yunke.util.TaskCompleteFailRecord$readList$type$1().getType()));
                if (v0_2 != null) {
                    return v0_2;
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
            }
        }
        return kotlin.collections.CollectionsKt.emptyList();
    }

    public final boolean contains(String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "instance");
        java.util.Iterator v1_2 = com.yunke.util.TaskCompleteFailRecord.INSTANCE.readList();
        int v2 = 0;
        if ((v1_2 == null) || (!v1_2.isEmpty())) {
            java.util.Iterator v1_0 = v1_2.iterator();
            while (v1_0.hasNext()) {
                boolean v3_3 = ((com.yunke.util.TaskCompleteFailRecord$FailModel) v1_0.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_3.getKey(), p6)) && (kotlin.jvm.internal.Intrinsics.areEqual(v3_3.getInstance(), p7))) {
                    v2 = 1;
                    break;
                }
            }
        } else {
        }
        return v2;
    }

    public final java.util.List getAll()
    {
        try {
            return com.yunke.util.TaskCompleteFailRecord.INSTANCE.readList();
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }

    public final void put(String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "instance");
        if (p9.length() != 0) {
            String v0_3 = kotlin.collections.CollectionsKt.toMutableList(com.yunke.util.TaskCompleteFailRecord.INSTANCE.readList());
            if ((v0_3 == null) || (!v0_3.isEmpty())) {
                com.yunke.util.TaskCompleteFailRecord$FailModel v2_1 = v0_3.iterator();
                while (v2_1.hasNext()) {
                    boolean v3_2 = ((com.yunke.util.TaskCompleteFailRecord$FailModel) v2_1.next());
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getKey(), p9)) && (kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getInstance(), p11))) {
                        return;
                    }
                }
            } else {
            }
            v0_3.add(new com.yunke.util.TaskCompleteFailRecord$FailModel(p9, p10, p11, System.currentTimeMillis()));
            while (v0_3.size() > 50) {
                v0_3.remove(0);
            }
            com.yunke.common.utils.b0.s("key_task_complete_fail_record", com.yunke.util.TaskCompleteFailRecord.gson.toJson(v0_3));
            String v10_5 = new StringBuilder();
            v10_5.append("--put--记录上报失败任务: ");
            v10_5.append(p9);
            v10_5.append("---");
            v10_5.append(p10);
            v10_5.append("---");
            v10_5.append(p11);
            com.yunke.util.j.c("TaskCompleteFailRecord", v10_5.toString());
            return;
        } else {
            return;
        }
    }

    public final void remove(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        if (p5.length() != 0) {
            try {
                String v1_0 = kotlin.collections.CollectionsKt.toMutableList(com.yunke.util.TaskCompleteFailRecord.INSTANCE.readList());
            } catch (String v5_1) {
                StringBuilder v2_4 = new StringBuilder();
                v2_4.append("--remove--移除失败: ");
                v2_4.append(v5_1.getMessage());
                com.yunke.util.j.c("TaskCompleteFailRecord", v2_4.toString());
                return;
            } catch (String v5_4) {
                throw v5_4;
            }
            if (!kotlin.collections.CollectionsKt.removeAll(v1_0, new com.yunke.util.TaskCompleteFailRecord$a(p5))) {
                return;
            } else {
                com.yunke.common.utils.b0.s("key_task_complete_fail_record", com.yunke.util.TaskCompleteFailRecord.gson.toJson(v1_0));
                StringBuilder v2_7 = new StringBuilder();
                v2_7.append("--remove--上报成功移除记录: ");
                v2_7.append(p5);
                com.yunke.util.j.c("TaskCompleteFailRecord", v2_7.toString());
                return;
            }
        } else {
            return;
        }
    }
}
