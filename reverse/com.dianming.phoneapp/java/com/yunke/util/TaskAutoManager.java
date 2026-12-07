package com.yunke.util;
public final class TaskAutoManager {
    public static final com.yunke.util.TaskAutoManager a = None;
    private static final java.util.concurrent.atomic.AtomicBoolean b = None;
    private static final java.util.concurrent.atomic.AtomicBoolean c = None;
    private static final Object d = None;
    private static volatile boolean e = False;
    public static final int f = 3;
    private static final java.util.List g;

    static TaskAutoManager()
    {
        com.yunke.util.TaskAutoManager.a = new com.yunke.util.TaskAutoManager();
        com.yunke.util.TaskAutoManager.b = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.util.TaskAutoManager.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.util.TaskAutoManager.d = new Object();
        String v3 = "2";
        String v5 = "15";
        String v7 = "17";
        String v9 = "23";
        String v11 = "25";
        String v13 = "27";
        String v15 = "29";
        String v17 = "36";
        String v19 = "40";
        com.yunke.util.TaskAutoManager.g = kotlin.collections.CollectionsKt.listOf(new String[] {"3", "43"}));
        return;
    }

    private TaskAutoManager()
    {
        return;
    }

    public static synthetic void d(com.yunke.util.TaskAutoManager p6, android.content.Context p7, String p8, String p9, String p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        p6.c(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic void f(com.yunke.util.TaskAutoManager p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.e(p1, p2);
        return;
    }

    private final boolean m(long p3, long p5)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        java.util.Calendar v1 = java.util.Calendar.getInstance();
        v0.setTimeInMillis(p3);
        v1.setTimeInMillis(p5);
        if ((v0.get(1) != v1.get(1)) || (v0.get(6) != v1.get(6))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean a(String p11, long p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskKey");
        int v0_2 = com.yunke.common.utils.b0.f(p11, 0);
        if (((int) v0_2) != 0) {
            int v0_5;
            String v4_0 = new StringBuilder();
            v4_0.append("---taskKey--");
            v4_0.append(p11);
            com.yunke.util.LogUtils.a.c(v4_0.toString());
            long v6_2 = ((System.currentTimeMillis() - v0_2) / ((long) 60000));
            String v2_2 = new StringBuilder();
            v2_2.append("---taskKey--");
            v2_2.append(p11);
            com.yunke.util.j.c("wxz", v2_2.toString());
            String v11_3 = new StringBuilder();
            v11_3.append("--startTime--");
            v11_3.append(v0_2);
            com.yunke.util.j.c("wxz", v11_3.toString());
            String v11_6 = new StringBuilder();
            v11_6.append("--elapsedMinutes--");
            v11_6.append(v6_2);
            com.yunke.util.j.c("wxz", v11_6.toString());
            String v11_9 = new StringBuilder();
            v11_9.append("-- elapsedMinutes >= thresholdMinutes--");
            long v12_1 = v6_2 cmp p12;
            if (v12_1 < 0) {
                v0_5 = 0;
            } else {
                v0_5 = 1;
            }
            v11_9.append(v0_5);
            com.yunke.util.j.c("wxz", v11_9.toString());
            if (v12_1 < 0) {
                return 0;
            } else {
                return 1;
            }
        } else {
            this.p(p11);
            return 0;
        }
    }

    public final boolean b(long p7)
    {
        String v0_6 = com.yunke.common.utils.b0.f("key_auto_task_queue_hours", 0);
        if (v0_6 > 1) {
            long v4_1 = ((System.currentTimeMillis() - v0_6) / ((long) 60000));
            String v0_4 = new StringBuilder();
            v0_4.append("小时判断-----当前执行总时长---");
            v0_4.append(v4_1);
            com.yunke.util.j.c("wxz", v0_4.toString());
            if (v4_1 < p7) {
                return 0;
            } else {
                return 1;
            }
        } else {
            this.p("key_auto_task_queue_wx");
            return 0;
        }
    }

    public final void c(android.content.Context p8, String p9, String p10, String p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "type");
        if (p10.length() != 0) {
            String v0_2 = new StringBuilder();
            v0_2.append("--deleteTask---删除任务--");
            v0_2.append(p10);
            v0_2.append("--type----");
            v0_2.append(p11);
            v0_2.append("---isDetail=");
            v0_2.append(p12);
            com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
            int v2 = kotlin.jvm.internal.Intrinsics.areEqual(p11, "MQTT");
            if (p12) {
                v2 = 1;
            }
            com.yunke.repository.db.AppDB$Companion v4 = com.yunke.repository.db.AppDB.Companion;
            com.yunke.repository.db.table.PendingTasksModel v5_2 = v4.get(p8).getPendingTasksDao().getPendingTasks(p9, p10);
            if (v5_2 != null) {
                if ((p12) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_2.getTaskType(), "3")) || (kotlin.jvm.internal.Intrinsics.areEqual(p11, "MQTT")))) {
                    com.yunke.util.j.c("AutoTaskQueueService", "走删除数据库内容");
                    v4.get(p8).getPendingTasksDao().pendingTasksDeleteTask(p9, p10);
                    if (v2 == 0) {
                        com.yunke.util.TaskAutoManager.a.e(p10, 0);
                    }
                } else {
                    v5_2.setFailCount((v5_2.getFailCount() + 1));
                    String v9_5 = new StringBuilder();
                    v9_5.append("deleteTask---失败model");
                    v9_5.append(com.yunke.util.GsonUtils.a.d(v5_2));
                    com.yunke.util.j.c("AutoTaskQueueService", v9_5.toString());
                    v4.get(p8).getPendingTasksDao().pendingTasksInsert(v5_2);
                }
            }
            if (v2 != 0) {
                this.e(p10, 1);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public final void e(String p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskKey");
        if (p11.length() != 0) {
            String v1_7;
            String v1_10 = com.yunke.common.utils.b0.h("key_window_ai_closed_list", "");
            if (v1_10 == null) {
                v1_7 = new java.util.HashMap();
            } else {
                if (v1_10.length() != 0) {
                    v1_7 = ((java.util.HashMap) new com.google.gson.Gson().fromJson(v1_10, new com.yunke.util.TaskAutoManager$deleteTaskSave$1$map$type$1().getType()));
                } else {
                }
            }
            String v2_11 = String.valueOf(System.currentTimeMillis());
            String v3_6 = ((String) v1_7.get("time"));
            java.util.ArrayList v4_1 = new java.util.ArrayList();
            String v5_2 = ((String) v1_7.get("list"));
            if (v5_2 != null) {
                if (v5_2.length() != 0) {
                    v4_1 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v5_2, new com.yunke.util.TaskAutoManager$deleteTaskSave$1$listType$1().getType()));
                    if (v4_1 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "Gson().fromJson<ArrayLis… listType) ?: ArrayList()");
                    } else {
                        v4_1 = new java.util.ArrayList();
                    }
                } else {
                }
            }
            if ((v3_6 == null) || (!com.yunke.util.TaskAutoManager.a.m(Long.parseLong(v2_11), Long.parseLong(v3_6)))) {
                com.yunke.util.j.c("AutoTaskQueueService", "--deleteTaskSave--不是当天，重置列表");
                v4_1.clear();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "map");
                v1_7.put("time", v2_11);
            }
            if (p12 == null) {
                if (v4_1.contains(p11)) {
                    String v2_14 = new StringBuilder();
                    v2_14.append("--deleteTaskSave--taskKey已存在，无需重复添加: ");
                    v2_14.append(p11);
                    com.yunke.util.j.c("AutoTaskQueueService", v2_14.toString());
                } else {
                    v4_1.add(p11);
                    String v2_16 = new StringBuilder();
                    v2_16.append("--deleteTaskSave--添加taskKey到列表: ");
                    v2_16.append(p11);
                    com.yunke.util.j.c("AutoTaskQueueService", v2_16.toString());
                }
            } else {
                if (!v4_1.contains(p11)) {
                    String v2_1 = new StringBuilder();
                    v2_1.append("--deleteTaskSave--列表中不存在taskKey，无需删除: ");
                    v2_1.append(p11);
                    com.yunke.util.j.c("AutoTaskQueueService", v2_1.toString());
                } else {
                    v4_1.remove(p11);
                    String v2_3 = new StringBuilder();
                    v2_3.append("--deleteTaskSave--从列表删除taskKey: ");
                    v2_3.append(p11);
                    com.yunke.util.j.c("AutoTaskQueueService", v2_3.toString());
                }
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "map");
            String v12_6 = new com.google.gson.Gson().toJson(v4_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_6, "Gson().toJson(taskList)");
            v1_7.put("list", v12_6);
            com.yunke.common.utils.b0.s("key_window_ai_closed_list", new com.google.gson.Gson().toJson(v1_7));
            String v12_11 = new StringBuilder();
            v12_11.append("--deleteTaskSave--保存成功，当前列表: ");
            v12_11.append(new com.google.gson.Gson().toJson(v4_1));
            com.yunke.util.j.c("AutoTaskQueueService", v12_11.toString());
            return;
        } else {
            com.yunke.util.j.d("---deleteTaskSave----taskKey为空，不保存");
            return;
        }
    }

    public final com.yunke.util.TaskAutoManager$AiTaskStatus g(android.content.Context p17, String p18)
    {
        com.yunke.repository.db.AppDB$Companion v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "userId");
        com.yunke.repository.db.AppDB$Companion v2_8 = com.yunke.common.utils.b0.h("key_auto_ai_task", "");
        if ((v2_8 != null) && (v2_8.length() != 0)) {
            v2_2 = ((java.util.HashMap) new com.google.gson.Gson().fromJson(v2_8, new com.yunke.util.TaskAutoManager$getAiTaskCount$map$type$1().getType()));
        } else {
            v2_2 = new java.util.HashMap();
        }
        String v8_3;
        com.google.gson.Gson v4_5 = String.valueOf(System.currentTimeMillis());
        com.yunke.util.TaskAutoManager v6_1 = ((String) v2_2.get("time"));
        String v8_1 = ((String) v2_2.get("ai_sns_analysis"));
        int v9 = 0;
        if (v8_1 == null) {
            v8_3 = 0;
        } else {
            String v8_2 = kotlin.text.StringsKt.toIntOrNull(v8_1);
            if (v8_2 == null) {
            } else {
                v8_3 = v8_2.intValue();
            }
        }
        int v11_3;
        int v11_1 = ((String) v2_2.get("ai_sns"));
        if (v11_1 == 0) {
            v11_3 = 0;
        } else {
            int v11_2 = kotlin.text.StringsKt.toIntOrNull(v11_1);
            if (v11_2 == 0) {
            } else {
                v11_3 = v11_2.intValue();
            }
        }
        if ((v6_1 != null) && (this.m(Long.parseLong(v4_5), Long.parseLong(v6_1)))) {
            v9 = v8_3;
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "map");
            v2_2.put("time", v4_5);
            v2_2.put("ai_sns", "0");
            v2_2.put("ai_sns_analysis", "0");
            com.yunke.common.utils.b0.s("key_auto_ai_task", new com.google.gson.Gson().toJson(v2_2));
            com.yunke.repository.db.AppDB.Companion.get(p17).getPendingTasksDao().pendingTasksDeleteTask(p18, "ai_sns");
            v11_3 = 0;
        }
        return new com.yunke.util.TaskAutoManager$AiTaskStatus(v9, v11_3);
    }

    public final java.util.List h()
    {
        return com.yunke.util.TaskAutoManager.g;
    }

    public final int i()
    {
        int v2_5 = com.yunke.common.utils.b0.h("key_window_ai_closed_list", "");
        if (v2_5 != 0) {
            if (v2_5.length() != 0) {
                int v2_1 = ((java.util.HashMap) new com.google.gson.Gson().fromJson(v2_5, new com.yunke.util.TaskAutoManager$getTodayDeleteCount$type$1().getType()));
                if (v2_1 != 0) {
                    String v3_4 = String.valueOf(System.currentTimeMillis());
                    String v4_4 = ((String) v2_1.get("time"));
                    if (v4_4 != null) {
                        if (this.m(Long.parseLong(v3_4), Long.parseLong(v4_4))) {
                            int v2_4 = ((String) v2_1.get("list"));
                            if (v2_4 != 0) {
                                if (v2_4.length() != 0) {
                                    int v2_7 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v2_4, new com.yunke.util.TaskAutoManager$getTodayDeleteCount$listType$1().getType()));
                                    if (v2_7 == 0) {
                                        v2_7 = new java.util.ArrayList();
                                    }
                                    int v2_9 = v2_7.size();
                                    String v3_14 = new StringBuilder();
                                    v3_14.append("--getTodayDeleteCount--当天删除数量: ");
                                    v3_14.append(v2_9);
                                    com.yunke.util.j.c("AutoTaskQueueService", v3_14.toString());
                                    return v2_9;
                                } else {
                                }
                            }
                            com.yunke.util.j.c("AutoTaskQueueService", "--getTodayDeleteCount--列表数据为空，返回0");
                            return 0;
                        } else {
                        }
                    }
                    com.yunke.util.j.c("AutoTaskQueueService", "--getTodayDeleteCount--不是当天，返回0");
                    return 0;
                } else {
                    return 0;
                }
            } else {
            }
        }
        com.yunke.util.j.c("AutoTaskQueueService", "--getTodayDeleteCount--SP数据为空，返回0");
        return 0;
    }

    public final void j(android.content.Context p26, String p27, String p28, String p29, String p30, String p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "taskTypeQ");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "isCondition");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "taskName");
        if (p31.length() != 0) {
            if (p28.length() != 0) {
                if (!com.yunke.util.TaskAutoManager.g.contains(p27)) {
                    com.yunke.util.j.d("---当前任务类型不在自动执行队列中，不去添加");
                    return;
                } else {
                    com.yunke.util.j.d("---insertTask----收到推送，插入数据");
                    String v0_3 = com.yunke.repository.db.AppDB.Companion.get(p26).getPendingTasksDao();
                    com.yunke.repository.db.table.PendingTasksModel v7_12 = new com.yunke.repository.db.table.PendingTasksModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
                    v7_12.setTaskKey(p28);
                    v7_12.setUserId(p31);
                    v7_12.setTaskType(p27);
                    v7_12.setTaskTypeQ(p29);
                    v7_12.setCondition(p30);
                    v7_12.setTaskStatus("1");
                    v7_12.setUpdateTime(new java.util.Date());
                    v7_12.setTaskName(p32);
                    v0_3.pendingTasksInsert(v7_12);
                    return;
                }
            } else {
                com.yunke.util.j.d("---insertTask----收到推送，插入数据--taskKey.isNullOrEmpty()");
                return;
            }
        } else {
            com.yunke.util.j.d("---insertTask----收到推送，插入数据--userId.isNullOrEmpty()");
            return;
        }
    }

    public final boolean k()
    {
        return com.yunke.util.TaskAutoManager.b.get();
    }

    public final boolean l()
    {
        return com.yunke.util.TaskAutoManager.e;
    }

    public final boolean n(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskKey");
        boolean v0_8 = p6.hashCode();
        long v3 = 20;
        if (v0_8 == 293788384) {
            if (!p6.equals("key_auto_task_queue_ai")) {
                return 0;
            }
        } else {
            if (v0_8 == 293789081) {
                if (!p6.equals("key_auto_task_queue_wx")) {
                    return 0;
                } else {
                    v3 = 40;
                }
            } else {
                if ((v0_8 != 293789127) || (!p6.equals("key_auto_task_queue_yh"))) {
                    return 0;
                }
            }
        }
        if ((!this.b(60)) && (!this.a(p6, v3))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean o()
    {
        return com.yunke.util.TaskAutoManager.c.get();
    }

    public final void p(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        com.yunke.common.utils.b0.r(p3, System.currentTimeMillis());
        return;
    }

    public final void q(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.j.c("AutoTaskQueueService", "--resetTaskStartTime--初始化时间");
        com.yunke.common.utils.b0.r("key_auto_task_queue_wx", 0);
        com.yunke.common.utils.b0.r("key_auto_task_queue_ai", 0);
        com.yunke.common.utils.b0.r("key_auto_task_queue_yh", 0);
        com.yunke.common.utils.b0.r("key_auto_task_queue_hours", 0);
        com.yunke.repository.db.AppDB.Companion.get(p4).getPendingTasksDao().restAddCount("auto_add_send_message");
        return;
    }

    public final void r()
    {
        if (((int) com.yunke.common.utils.b0.f("key_auto_task_queue_ai", 0)) == 0) {
            this.p("key_auto_task_queue_ai");
        }
        return;
    }

    public final void s()
    {
        if (((int) com.yunke.common.utils.b0.f("key_auto_task_queue_wx", 0)) == 0) {
            this.p("key_auto_task_queue_wx");
        }
        com.yunke.common.utils.b0.r("key_auto_task_queue_ai", 0);
        com.yunke.common.utils.b0.r("key_auto_task_queue_yh", 0);
        return;
    }

    public final void t()
    {
        if (((int) com.yunke.common.utils.b0.f("key_auto_task_queue_hours", 0)) <= 1) {
            this.p("key_auto_task_queue_hours");
        }
        return;
    }

    public final void u(boolean p2)
    {
        com.yunke.util.TaskAutoManager.b.set(p2);
        return;
    }

    public final void v(boolean p1)
    {
        com.yunke.util.TaskAutoManager.e = p1;
        return;
    }

    public final void w(boolean p2)
    {
        com.yunke.util.TaskAutoManager.c.set(p2);
        return;
    }

    public final void x(android.content.Context p24, java.util.ArrayList p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "nameList");
        com.yunke.util.j.d("--updateAiSnsAnalysisList---");
        com.yunke.repository.db.dao.PendingTasksDao v0_2 = com.yunke.repository.db.AppDB.Companion.get(p24).getPendingTasksDao();
        com.yunke.repository.db.table.PendingTasksModel v2_1 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getUser().userId");
        com.yunke.repository.db.table.PendingTasksModel v2_3 = v0_2.getPendingTasks(v2_1, "ai_sns_analysis");
        if (v2_3 == null) {
            v2_3 = new com.yunke.repository.db.table.PendingTasksModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        }
        com.yunke.repository.db.table.PendingTasksModel v5_2 = v2_3.getSendPeople();
        if ((v5_2 != null) && (!v5_2.isEmpty())) {
            java.util.List v3_1 = v2_3.getSendPeople();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            p25.addAll(v3_1);
        } else {
            com.yunke.repository.db.table.PendingTasksModel v5_5 = new com.yunke.repository.db.table.PendingTasksModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
            com.yunke.repository.db.table.PendingTasksModel v2_7 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "getUser().userId");
            v5_5.setUserId(v2_7);
            v5_5.setTaskKey("ai_sns_analysis");
            v5_5.setUpdateTime(new java.util.Date());
            v2_3 = v5_5;
        }
        v2_3.setSendPeople(p25);
        v0_2.pendingTasksInsert(v2_3);
        return;
    }

    public final void y(String p5)
    {
        java.util.HashMap v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        java.util.HashMap v0_7 = new StringBuilder();
        v0_7.append("--updateTasks---");
        v0_7.append(p5);
        com.yunke.util.j.d(v0_7.toString());
        java.util.HashMap v0_2 = com.yunke.common.utils.b0.h("key_auto_ai_task", "");
        if ((v0_2 != null) && (v0_2.length() != 0)) {
            v0_5 = ((java.util.HashMap) new com.google.gson.Gson().fromJson(v0_2, new com.yunke.util.TaskAutoManager$updateTasks$map$mapType$1().getType()));
        } else {
            v0_5 = new java.util.HashMap();
        }
        String v2_7;
        String v2_5 = ((String) v0_5.get(p5));
        if (v2_5 == null) {
            v2_7 = 0;
        } else {
            String v2_6 = kotlin.text.StringsKt.toIntOrNull(v2_5);
            if (v2_6 == null) {
            } else {
                v2_7 = v2_6.intValue();
            }
        }
        String v2_8 = (v2_7 + 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "map");
        v0_5.put(p5, String.valueOf(v2_8));
        String v5_2 = new StringBuilder();
        v5_2.append("保存之后的数据---");
        v5_2.append(com.yunke.util.GsonUtils.a.d(v0_5));
        com.yunke.util.j.d(v5_2.toString());
        com.yunke.common.utils.b0.s("key_auto_ai_task", new com.google.gson.Gson().toJson(v0_5));
        return;
    }
}
