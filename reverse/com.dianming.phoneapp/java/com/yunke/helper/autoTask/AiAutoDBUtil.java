package com.yunke.helper.autoTask;
public final class AiAutoDBUtil {
    public static final com.yunke.helper.autoTask.AiAutoDBUtil a;
    private static final java.util.List b;
    private static final java.util.Set c;
    private static final Object d;
    private static final Object e;
    private static final java.util.Set f;
    private static final Object g;
    private static final java.util.Set h;
    private static final Object i;
    private static final java.util.Set j;
    public static final int k;

    static AiAutoDBUtil()
    {
        com.yunke.helper.autoTask.AiAutoDBUtil.a = new com.yunke.helper.autoTask.AiAutoDBUtil();
        com.yunke.helper.autoTask.AiAutoDBUtil.b = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"z769u2", "kdgb4d", "9qg3pa", "w4u0z0"}));
        com.yunke.helper.autoTask.AiAutoDBUtil.c = new java.util.LinkedHashSet();
        com.yunke.helper.autoTask.AiAutoDBUtil.d = new Object();
        com.yunke.helper.autoTask.AiAutoDBUtil.e = new Object();
        com.yunke.helper.autoTask.AiAutoDBUtil.f = new java.util.LinkedHashSet();
        com.yunke.helper.autoTask.AiAutoDBUtil.g = new Object();
        com.yunke.helper.autoTask.AiAutoDBUtil.h = new java.util.LinkedHashSet();
        com.yunke.helper.autoTask.AiAutoDBUtil.i = new Object();
        com.yunke.helper.autoTask.AiAutoDBUtil.j = new java.util.LinkedHashSet();
        com.yunke.helper.autoTask.AiAutoDBUtil.k = 8;
        return;
    }

    private AiAutoDBUtil()
    {
        return;
    }

    public static synthetic void B(com.yunke.helper.autoTask.AiAutoDBUtil p0, String p1, android.content.Context p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.A(p1, p2, p3);
        return;
    }

    public static final synthetic Object a(com.yunke.helper.autoTask.AiAutoDBUtil p0, kotlin.coroutines.Continuation p1)
    {
        return p0.m(p1);
    }

    public static final synthetic Object b()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.d;
    }

    public static final synthetic Object c()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.g;
    }

    public static final synthetic Object d()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.e;
    }

    public static final synthetic Object e()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.i;
    }

    public static final synthetic java.util.Set f()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.c;
    }

    public static final synthetic java.util.Set g()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.h;
    }

    public static final synthetic java.util.Set h()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.f;
    }

    public static final synthetic java.util.Set i()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.j;
    }

    private final Object m(kotlin.coroutines.Continuation p4)
    {
        Object v0_2 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p4), 1);
        v0_2.initCancellability();
        Object v1_3 = com.yunke.common.net.d.witchNewWxz().q2();
        v1_3.enqueue(new com.yunke.helper.autoTask.AiAutoDBUtil$fetchChooseRobot$2$1(v0_2));
        v0_2.invokeOnCancellation(new com.yunke.helper.autoTask.AiAutoDBUtil$b(v1_3));
        Object v0_1 = v0_2.getResult();
        if (v0_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p4);
        }
        return v0_1;
    }

    public static synthetic com.yunke.repository.db.table.NotificationMessageModel r(com.yunke.helper.autoTask.AiAutoDBUtil p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        return p0.q(p1);
    }

    public static synthetic java.util.List x(com.yunke.helper.autoTask.AiAutoDBUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.w(p1);
    }

    public final void A(String p3, android.content.Context p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        com.yunke.util.j.d("---没有待执行数据了，去调一下接口，看看今天有没有新数据000000");
        if (com.yunke.helper.UiApp.mContext != null) {
            com.yunke.util.j.d("---没有待执行数据了，去调一下接口，看看今天有没有新数据");
            if (p5 == null) {
                p5 = com.yunke.util.TaskAutoManager.a.h();
            }
            com.yunke.common.net.d.with().b0(new com.yunke.common.net.request.TaskNewBody().isPageAble(Integer.valueOf(0)).queryStatus(Integer.valueOf(1)).pageNum(Integer.valueOf(1)).pageSize(Integer.valueOf(1)).doStatus("1").taskTypes(p5).createTimeStart(com.yunke.common.utils.e.r()).endTime("")).enqueue(new com.yunke.helper.autoTask.AiAutoDBUtil$getTodayTask$1(p5, p3));
            return;
        } else {
            return;
        }
    }

    public final void C(retrofit2.Call p8, Throwable p9, String p10, com.yunke.repository.db.table.PendingTasksModel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "t");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "model");
        if (com.yunke.helper.UiApp.mContext != null) {
            com.yunke.util.j.c("AutoTaskQueueService", "当前网络异常，去获取下一个去");
            if (p11.getFailCount() < 3) {
                if (p11.getFailCount() != 0) {
                    p11.setFailCount((p11.getFailCount() + 1));
                } else {
                    p11.setTaskStatus("-2");
                }
                android.app.Application v9_4 = com.yunke.util.GsonUtils.a.d(p11);
                StringBuilder v10_2 = new StringBuilder();
                v10_2.append("---失败model");
                v10_2.append(v9_4);
                com.yunke.util.LogUtils.a.c(v10_2.toString());
                android.app.Application v9_6 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_6, "mContext");
                com.yunke.repository.db.AppDB.Companion.get(v9_6).getPendingTasksDao().pendingTasksInsert(p11);
                return;
            } else {
                android.app.Application v2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "mContext");
                com.yunke.util.TaskAutoManager.a.c(v2, p10, p11.getTaskKey(), "SERVICE_handleApiFailure", 1);
                return;
            }
        } else {
            return;
        }
    }

    public final boolean D()
    {
        int v0_6 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        int v2 = 0;
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            int v0_1 = new com.google.gson.Gson().fromJson(v0_6, com.yunke.common.net.AutoMaticFriendVerificationModel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(json, Au…icationModel::class.java)");
            int v0_3 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_1).getContents();
            if ((v0_3 == 0) || (v0_3.isEmpty())) {
                v2 = 1;
            }
            return (v2 ^ 1);
        } else {
            return 0;
        }
    }

    public final boolean E()
    {
        boolean v0_5 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            boolean v0_1 = new com.google.gson.Gson().fromJson(v0_5, com.yunke.common.net.AutoMaticFriendVerificationModel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(json, Au…icationModel::class.java)");
            boolean v0_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_1);
            String v1_2 = v0_2.isActiveVerification();
            String v2_1 = new StringBuilder();
            v2_1.append("isActiveVerification==");
            v2_1.append(v1_2);
            com.yunke.util.j.a("通知栏权限", v2_1.toString());
            return v0_2.isActiveVerification();
        } else {
            return 0;
        }
    }

    public final boolean F(int p5)
    {
        com.yunke.common.net.AutoMaticFriendVerificationModel v0_3 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.common.net.AutoMaticFriendVerificationModel v0_1 = new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.AutoMaticFriendVerificationModel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(json, Au…icationModel::class.java)");
            com.yunke.common.net.AutoMaticFriendVerificationModel v0_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_1);
            if (!p5) {
                return v0_2.isPassiveVerification();
            } else {
                if (p5 == 1) {
                    return v0_2.isActiveVerification();
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    public final boolean G(android.content.Context p16, boolean p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "content");
        if (com.yunke.helper.UiApp.mContext != null) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v0_13 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.a0();
            if (!v0_13.isEmpty()) {
                if (!v0_13.isEmpty()) {
                    com.yunke.helper.autoTask.AiTaskAutoUtil v0_1 = v0_13.iterator();
                    while (v0_1.hasNext()) {
                        android.app.Application v2_4 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_1.next());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getTaskType(), "3")) && ((v2_4.getTaskTypeQ().length() == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getTaskTypeQ(), "1")))) {
                            java.util.ArrayList v9_1 = new java.util.ArrayList();
                            v9_1.add("3");
                            com.yunke.helper.autoTask.AiTaskAutoUtil v0_4 = com.yunke.login.l0.C().userId;
                            if (v0_4 == null) {
                                v0_4 = "";
                            }
                            String v7 = v0_4;
                            android.app.Application v2_7 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "mContext");
                            if (com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getFailureTaskByUserIdOrdered$default(com.yunke.repository.db.AppDB.Companion.get(v2_7).getPendingTasksDao(), v7, Integer.valueOf(1), v9_1, 0, com.yunke.common.util.DateUtils.a.f(), com.yunke.helper.autoTask.AiAutoDBUtil.x(this, 0, 1, 0), 8, 0) == null) {
                                break;
                            }
                            com.yunke.util.j.a("AutoTaskQueueService", "加好友间隔时间");
                            android.app.Application v2_9 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "mContext");
                            com.yunke.helper.autoTask.AiTaskAutoUtil.a.Q1(v2_9, p17);
                            return 1;
                        }
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final java.util.List H(java.util.List p5, String p6, com.yunke.common.net.entity.TaskEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "tasksModels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "userId");
        java.util.List v6_1 = kotlin.collections.CollectionsKt.toMutableList(p5);
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            String v0_2 = ((com.yunke.repository.db.table.PendingTasksModel) v5_1.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getTaskType(), "3")) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getTaskTypeQ(), "1"))) {
                if ((p7 != null) && (p7.getAddFriendInfo() != null)) {
                    boolean v2_3 = p7.getAddFriendInfo();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "taskEntity.addFriendInfo");
                    if (!v2_3.isEmpty()) {
                        com.yunke.util.j.a("AutoTaskQueueService", "---从加好友回来，但是还有未添加的好友，不删除");
                    }
                }
                v6_1.remove(v0_2);
                String v0_4 = com.yunke.util.GsonUtils.a.d(v0_2);
                boolean v2_7 = new StringBuilder();
                v2_7.append("---从加好友回来，这次移除-222---");
                v2_7.append(v0_4);
                com.yunke.util.j.a("AutoTaskQueueService", v2_7.toString());
            }
        }
        return v6_1;
    }

    public final java.util.List I(android.content.Context p18, java.util.List p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "tasksModels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "userId");
        java.util.List v2_0 = com.yunke.util.GsonUtils.a.d(p19);
        boolean v3_5 = new StringBuilder();
        v3_5.append("tasksModels--11---");
        v3_5.append(v2_0);
        com.yunke.util.j.c("AutoTaskQueueService", v3_5.toString());
        java.util.List v2_3 = kotlin.collections.CollectionsKt.toMutableList(p19);
        boolean v3_26 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        boolean v5_5 = kotlin.collections.CollectionsKt.toSet(v3_26.V());
        int v6_5 = new StringBuilder();
        v6_5.append("当前开启的加好友--");
        v6_5.append(v5_5);
        com.yunke.util.j.c("AutoTaskQueueService", v6_5.toString());
        if (!v5_5.isEmpty()) {
            int v6_9 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_5, 10));
            boolean v5_6 = v5_5.iterator();
            while (v5_6.hasNext()) {
                v6_9.add(v3_26.p1(((String) v5_6.next())));
            }
            boolean v3_30 = kotlin.collections.CollectionsKt.toSet(v6_9);
            boolean v5_8 = new java.util.ArrayList();
            String v1_5 = p19.iterator();
            while (v1_5.hasNext()) {
                int v6_3 = v1_5.next();
                com.yunke.repository.db.table.PendingTasksModel v8_9 = ((com.yunke.repository.db.table.PendingTasksModel) v6_3);
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v8_9.getTaskType(), "3")) && (!v3_30.contains(com.yunke.helper.autoTask.AiTaskAutoUtil.a.p1(v8_9.getTaskTypeQ())))) {
                    v5_8.add(v6_3);
                }
            }
            String v1_6 = v5_8.iterator();
            while (v1_6.hasNext()) {
                boolean v3_29 = ((com.yunke.repository.db.table.PendingTasksModel) v1_6.next());
                boolean v5_3 = v3_29.getTaskTypeQ();
                int v6_2 = new StringBuilder();
                v6_2.append("当前加好友任务不在本次里删除本次---");
                v6_2.append(v5_3);
                com.yunke.util.j.c("AutoTaskQueueService", v6_2.toString());
                v2_3.remove(v3_29);
            }
        }
        String v1_4 = "15";
        boolean v15 = 0;
        java.util.Iterator v0_7 = com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getTopPriorityTaskByUserIdOrdered$default(com.yunke.repository.db.AppDB.Companion.get(p18).getPendingTasksDao(), p20, Integer.valueOf(10), kotlin.collections.CollectionsKt.listOf(new String[] {"15", "16"})), 0, com.yunke.common.util.DateUtils.a.f(), com.yunke.helper.autoTask.AiAutoDBUtil.x(this, 0, 1, 0), 8, 0);
        if (v0_7 != null) {
            boolean v3_36 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.a0();
            if (!v3_36.isEmpty()) {
                boolean v3_0 = v3_36.iterator();
                boolean v4_0 = 0;
                boolean v5_0 = 0;
                int v6_0 = 0;
                int v7_0 = 0;
                while(true) {
                    java.util.Iterator v18_1 = v0_7;
                    if (!v3_0.hasNext()) {
                        break;
                    }
                    com.yunke.repository.db.table.PendingTasksModel v8_6 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v3_0.next());
                    java.util.Iterator v19_2 = v3_0;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_6.getTaskType(), "16")) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v8_6.getTaskType(), "15")) {
                            java.util.Iterator v0_4 = v8_6.isCondition();
                            switch (v0_4.hashCode()) {
                                case 49:
                                    if (v0_4.equals("1")) {
                                        v0_7 = v18_1;
                                        v3_0 = v19_2;
                                        v15 = 1;
                                    }
                                    break;
                                case 50:
                                    if (v0_4.equals("2")) {
                                        v0_7 = v18_1;
                                        v3_0 = v19_2;
                                        v4_0 = 1;
                                    }
                                    break;
                                case 51:
                                    if (v0_4.equals("3")) {
                                        v5_0 = 1;
                                    }
                                    break;
                                default:
                            }
                        }
                    } else {
                        boolean v3_27 = v8_6.getTaskTypeQ();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_27, "4")) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v3_27, "5")) {
                                v0_7 = v18_1;
                                v3_0 = v19_2;
                                v7_0 = 1;
                            }
                        } else {
                            v0_7 = v18_1;
                            v3_0 = v19_2;
                            v6_0 = 1;
                        }
                    }
                    v0_7 = v18_1;
                    v3_0 = v19_2;
                }
                boolean v3_2 = new StringBuilder();
                v3_2.append("获取了");
                v3_2.append(v15);
                v3_2.append(v4_0);
                v3_2.append(v5_0);
                com.yunke.util.j.c("AutoTaskQueueService", v3_2.toString());
                if ((v6_0 == 0) || ((v7_0 == 0) || ((!v15) || ((!v4_0) || (!v5_0))))) {
                    boolean v3_6 = v18_1.iterator();
                    while (v3_6.hasNext()) {
                        com.yunke.repository.db.table.PendingTasksModel v8_4 = ((com.yunke.repository.db.table.PendingTasksModel) v3_6.next());
                        java.util.Iterator v18_2 = v3_6;
                        boolean v3_7 = v8_4.getTaskType();
                        java.util.Iterator v19_1 = v1_4;
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_7, v1_4)) {
                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_7, "16")) && (((v7_0 == 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v8_4.getTaskTypeQ(), "5"))) || ((v6_0 == 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v8_4.getTaskTypeQ(), "4"))))) {
                                v2_3.remove(v8_4);
                                boolean v3_14 = new StringBuilder();
                                v3_14.append("过滤了");
                                v3_14.append(v15);
                                v3_14.append(v4_0);
                                v3_14.append(v5_0);
                                com.yunke.util.j.c("AutoTaskQueueService", v3_14.toString());
                            }
                        } else {
                            if (((!v15) && (kotlin.jvm.internal.Intrinsics.areEqual(v8_4.isCondition(), "1"))) || (((!v4_0) && (kotlin.jvm.internal.Intrinsics.areEqual(v8_4.isCondition(), "2"))) || ((!v5_0) && (kotlin.jvm.internal.Intrinsics.areEqual(v8_4.isCondition(), "3"))))) {
                                v2_3.remove(v8_4);
                                boolean v3_22 = new StringBuilder();
                                v3_22.append("过滤了");
                                v3_22.append(v15);
                                v3_22.append(v4_0);
                                v3_22.append(v5_0);
                                com.yunke.util.j.c("AutoTaskQueueService", v3_22.toString());
                            }
                        }
                        v3_6 = v18_2;
                        v1_4 = v19_1;
                    }
                }
            }
            return v2_3;
        } else {
            return v2_3;
        }
    }

    public final int J(com.yunke.repository.db.table.NotificationMessageModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        if (com.yunke.helper.UiApp.mContext != null) {
            String v3_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "mContext");
            StringBuilder v0_2 = com.yunke.repository.db.dao.NotificationMessageDao$DefaultImpls.incrementFailCount$default(com.yunke.repository.db.AppDB.Companion.get(v3_4).getNotificationMessageDao(), p10.getId(), 0, 2, 0);
            String v3_1 = p10.getId();
            String v10_1 = p10.getSenderName();
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("更新消息失败次数: ID=");
            v4_2.append(v3_1);
            v4_2.append(", 发送者=");
            v4_2.append(v10_1);
            v4_2.append(", 更新行数=");
            v4_2.append(v0_2);
            com.yunke.util.j.a("updateAddFriendMsgModel", v4_2.toString());
            return v0_2;
        } else {
            com.yunke.util.j.c("updateAddFriendMsgModel", "UiApp.mContext为空");
            return 0;
        }
    }

    public final int j(com.yunke.repository.db.table.NotificationMessageModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        if (com.yunke.helper.UiApp.mContext != null) {
            String v3_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "mContext");
            StringBuilder v2_2 = com.yunke.repository.db.AppDB.Companion.get(v3_4).getNotificationMessageDao().deleteNotificationMessage(p8);
            String v3_0 = p8.getId();
            String v4_0 = p8.getSenderName();
            String v8_1 = p8.getCompositeKey();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("删除消息: ID=");
            v5_1.append(v3_0);
            v5_1.append(", 发送者=");
            v5_1.append(v4_0);
            v5_1.append(", 组合Key=");
            v5_1.append(v8_1);
            v5_1.append(", 删除行数=");
            v5_1.append(v2_2);
            com.yunke.util.j.a("delAddFriendMsgModel", v5_1.toString());
            return v2_2;
        } else {
            com.yunke.util.j.c("delAddFriendMsgModel", "UiApp.mContext为空");
            return 0;
        }
    }

    public final Object k(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.autoTask.AiAutoDBUtil$a)) {
            v0_2 = new com.yunke.helper.autoTask.AiAutoDBUtil$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.AiAutoDBUtil$a) p7);
            String v1_2 = ((com.yunke.helper.autoTask.AiAutoDBUtil$a) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiAutoDBUtil$a) p7).d = (v1_2 - -2147483648);
            }
        }
        Boolean v7_5 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_5);
            if (this.o().length() <= 0) {
                com.yunke.util.j.c("AiAutoDBUtil", "本地托管配置缺 robotId，拉取 getWorkInfo 补写 SP");
                v0_2.a = this;
                v0_2.d = 1;
                v7_5 = this.m(v0_2);
                if (v7_5 == v1_1) {
                    return v1_1;
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_5);
            }
        }
        Boolean v7_12 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v7_5);
        if (v7_12 != null) {
            String v0_6 = com.yunke.common.utils.b0.h("key_custody_time", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "it");
            if (v0_6.length() <= 0) {
                v0_6 = 0;
            }
            String v0_8;
            if (v0_6 == null) {
                v0_8 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
            } else {
                v0_8 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_6, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
                if (v0_8 == null) {
                }
            }
            v0_8.l(v7_12.getRobotId());
            v0_8.m(v7_12.getRobotName());
            v0_8.n(v7_12.getRobotType());
            v0_8.r(v7_12.getType());
            com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v0_8));
            String v0_12 = v7_12.getRobotId();
            String v1_4 = v7_12.getRobotName();
            Boolean v7_13 = v7_12.getRobotType();
            StringBuilder v2_11 = new StringBuilder();
            v2_11.append("托管配置已补写：robotId=");
            v2_11.append(v0_12);
            v2_11.append(" robotName=");
            v2_11.append(v1_4);
            v2_11.append(" robotType=");
            v2_11.append(v7_13);
            com.yunke.util.j.c("AiAutoDBUtil", v2_11.toString());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            com.yunke.util.j.c("AiAutoDBUtil", "getWorkInfo 未取到机器人，本次不补写托管配置");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final void l(String p11, String p12, boolean p13, android.content.Context p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "content");
        if (com.yunke.helper.UiApp.mContext != null) {
            StringBuilder v1_7 = com.yunke.repository.db.AppDB.Companion;
            String v4_5 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "mContext");
            com.yunke.repository.db.table.PendingTasksModel v8 = v1_7.get(v4_5).getPendingTasksDao().getPendingTasks(p11, p12);
            if (v8 != null) {
                if (v8.getFailCount() < 4) {
                    String v2_0 = v8.getFailCount();
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("失败次数+1，");
                    v3_1.append(v2_0);
                    com.yunke.util.j.c("AutoTaskQueueService", v3_1.toString());
                    v8.setFailCount((v8.getFailCount() + 1));
                    if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.task.data.w.b, p12)) {
                        com.yunke.repository.db.dao.PendingTasksDao v0_1 = com.yunke.helper.task.data.w.a;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mQueue");
                        v8.setSendPeople(kotlin.collections.CollectionsKt.toList(v0_1));
                    }
                    com.yunke.repository.db.dao.PendingTasksDao v0_3 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "mContext");
                    v1_7.get(v0_3).getPendingTasksDao().pendingTasksInsert(v8);
                } else {
                    com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, p14, p11, v8.getTaskKey(), "SERVICE_ERROR", 0, 16, 0);
                    com.yunke.repository.db.dao.PendingTasksDao v0_7 = v8.getFailCount();
                    StringBuilder v1_6 = new StringBuilder();
                    v1_6.append("失败次数，");
                    v1_6.append(v0_7);
                    com.yunke.util.j.c("AutoTaskQueueService", v1_6.toString());
                    return;
                }
            }
        }
        return;
    }

    public final com.yunke.repository.db.table.NotificationMessageModel n()
    {
        if (this.F(1)) {
            return this.q(1);
        } else {
            return 0;
        }
    }

    public final String o()
    {
        String v0_4 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            String v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_4, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != null) {
                String v1_1 = v0_2.c();
                String v2_0 = v0_2.d();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append(v1_1);
                v3_1.append("---");
                v3_1.append(v2_0);
                com.yunke.util.j.a("getChooseRtId", v3_1.toString());
                return v0_2.c();
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final String p()
    {
        String v0_4 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            String v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_4, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != null) {
                String v1_1 = v0_2.e();
                String v2_0 = v0_2.e();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append(v1_1);
                v3_1.append("---");
                v3_1.append(v2_0);
                com.yunke.util.j.a("getChooseRtId", v3_1.toString());
                return v0_2.e();
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final com.yunke.repository.db.table.NotificationMessageModel q(int p5)
    {
        if (com.yunke.helper.UiApp.mContext != null) {
            if (p5 != null) {
                android.app.Application v3 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "mContext");
                return com.yunke.repository.db.AppDB.Companion.get(v3).getNotificationMessageDao().getLatestFriendVerificationMessage(p5);
            } else {
                com.yunke.repository.db.AppDB$Companion v2_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
                return com.yunke.repository.db.AppDB.Companion.get(v2_0).getNotificationMessageDao().getLatestFriendVerificationMessage();
            }
        } else {
            return 0;
        }
    }

    public final void s()
    {
        return;
    }

    public final void t()
    {
        int v0_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_0.X0()) && (v0_0.Q0())) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageTiktokVideo$1(0), 3, 0);
        }
        return;
    }

    public final void u()
    {
        return;
    }

    public final void v()
    {
        int v0_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_0.a1()) && (v0_0.S0())) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageXHSVideo$1(0), 3, 0);
        }
        return;
    }

    public final java.util.List w(boolean p11)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        Object v1_8 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v1_8)) {
            Object v1_4 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v1_8, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v1_4 != null) {
                if (v1_4.f() != null) {
                    boolean v2_9 = v1_4.f();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_9);
                    if (!v2_9.getHostingFuncs().isEmpty()) {
                        boolean v2_12 = v1_4.f();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_12);
                        String v4_9 = v2_12.getHostingFuncIds();
                        Object v1_6 = v1_4.f();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
                        Object v1_7 = v1_6.getHostingFuncs();
                        if (!android.text.TextUtils.isEmpty(v4_9)) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_9);
                            boolean v2_16 = kotlin.text.StringsKt.split$default(v4_9, new String[] {","}), 0, 0, 6, 0);
                            String v4_11 = new java.util.ArrayList();
                            boolean v2_17 = v2_16.iterator();
                            while (v2_17.hasNext()) {
                                String v5_3 = v2_17.next();
                                if (((String) v5_3).length() > 0) {
                                    v4_11.add(v5_3);
                                }
                            }
                            boolean v2_19 = new java.util.ArrayList();
                            String v5_6 = v4_11.iterator();
                            while (v5_6.hasNext()) {
                                String v6_2 = ((String) v5_6.next());
                                java.util.Iterator v7_0 = v1_7.iterator();
                                while (v7_0.hasNext()) {
                                    com.yunke.repository.model.GetEnterpriseHostingListModel v8_1 = v7_0.next();
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v8_1).getId(), v6_2)) {
                                    }
                                    com.yunke.repository.model.GetEnterpriseHostingListModel v8_2 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v8_1);
                                    if (v8_2 != null) {
                                        v2_19.add(v8_2);
                                    }
                                    return v0_1;
                                }
                                v8_1 = 0;
                            }
                            String v3_13 = kotlin.collections.CollectionsKt.toSet(v4_11);
                            Object v1_9 = v1_7.iterator();
                            while (v1_9.hasNext()) {
                                String v4_8 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v1_9.next());
                                if (!v3_13.contains(v4_8.getId())) {
                                    v2_19.add(v4_8);
                                }
                            }
                            v1_7 = v2_19;
                        }
                        if ((v1_7 != null) && (!v1_7.isEmpty())) {
                            java.util.ArrayList v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_7, 10));
                            Object v1_10 = v1_7.iterator();
                            while (v1_10.hasNext()) {
                                boolean v2_7;
                                boolean v2_6 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v1_10.next());
                                String v3_6 = v2_6.getTaskType();
                                switch (v3_6.hashCode()) {
                                    case 48879:
                                        if (!v3_6.equals("186")) {
                                            v2_7 = v2_6.getTaskType();
                                        } else {
                                            v2_7 = "22";
                                        }
                                    case 48880:
                                        if (v3_6.equals("187")) {
                                            v2_7 = "23";
                                        }
                                        break;
                                    case 48881:
                                        if (v3_6.equals("188")) {
                                            v2_7 = "24";
                                        }
                                        break;
                                    case 50549:
                                        if (v3_6.equals("302")) {
                                            v2_7 = "2";
                                        }
                                        break;
                                    case 50550:
                                        if (v3_6.equals("303")) {
                                            v2_7 = "5";
                                        }
                                        break;
                                    default:
                                }
                                v0_4.add(v2_7);
                            }
                            java.util.ArrayList v0_5 = kotlin.collections.CollectionsKt.distinct(v0_4);
                            if (p11 != null) {
                                java.util.List v11_3 = new java.util.ArrayList();
                                java.util.ArrayList v0_6 = v0_5.iterator();
                                while (v0_6.hasNext()) {
                                    Object v1_2 = v0_6.next();
                                    if (!kotlin.collections.SetsKt.setOf(new String[] {"101", "102", "103", "104"})).contains(((String) v1_2))) {
                                        v11_3.add(v1_2);
                                    }
                                }
                                v0_5 = v11_3;
                            }
                            java.util.List v11_5 = new java.util.ArrayList();
                            java.util.ArrayList v0_2 = v0_5.iterator();
                            while (v0_2.hasNext()) {
                                Object v1_1 = v0_2.next();
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((String) v1_1), "36")) {
                                    v11_5.add(v1_1);
                                }
                            }
                            return kotlin.collections.CollectionsKt.plus(v11_5, "36");
                        } else {
                            return v0_1;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
        }
        return v0_1;
    }

    public final java.util.List y()
    {
        return com.yunke.helper.autoTask.AiAutoDBUtil.b;
    }

    public final Object z(String p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.autoTask.AiAutoDBUtil$c v1_3;
        Object v0_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p7), 1);
        v0_1.initCancellability();
        Object v6_3 = new com.yunke.common.net.request.TaskNewBody().isPageAble(kotlin.coroutines.jvm.internal.Boxing.boxInt(0)).queryStatus(kotlin.coroutines.jvm.internal.Boxing.boxInt(1)).pageNum(kotlin.coroutines.jvm.internal.Boxing.boxInt(1)).pageSize(kotlin.coroutines.jvm.internal.Boxing.boxInt(10)).doStatus(p6).taskStatus("2").taskTypes(com.yunke.util.TaskAutoManager.a.h());
        if (!com.yunke.helper.autoTask.AiAutoDBUtil.a.y().contains(com.yunke.login.l0.C().companyCode)) {
            v1_3 = com.yunke.common.utils.e.l(-2);
        } else {
            v1_3 = com.yunke.common.utils.e.f();
        }
        Object v6_5 = v6_3.createTimeStart(v1_3).endTime("");
        com.yunke.helper.autoTask.AiAutoDBUtil$c v1_6 = com.yunke.helper.script.Script.a.n();
        String v2_10 = com.yunke.util.GsonUtils.a.d(v6_5);
        StringBuilder v3_6 = new StringBuilder();
        v3_6.append("---getTaskList---");
        v3_6.append(v2_10);
        com.yunke.util.j.c(v1_6, v3_6.toString());
        Object v6_6 = com.yunke.common.net.d.with().b0(v6_5);
        v6_6.enqueue(new com.yunke.helper.autoTask.AiAutoDBUtil$getTaskList$2$1(v0_1));
        v0_1.invokeOnCancellation(new com.yunke.helper.autoTask.AiAutoDBUtil$c(v6_6));
        Object v6_7 = v0_1.getResult();
        if (v6_7 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p7);
        }
        return v6_7;
    }
}
