package com.yunke.helper.task.wework;
public final class WeWorkTaskDataHelper {
    public static final com.yunke.helper.task.wework.WeWorkTaskDataHelper a;
    private static volatile boolean b;

    static WeWorkTaskDataHelper()
    {
        com.yunke.helper.task.wework.WeWorkTaskDataHelper.a = new com.yunke.helper.task.wework.WeWorkTaskDataHelper();
        return;
    }

    private WeWorkTaskDataHelper()
    {
        return;
    }

    public static final synthetic void a(com.yunke.helper.task.wework.WeWorkTaskDataHelper p0, android.content.Context p1, com.yunke.common.net.entity.WeworkMessageTaskEntity p2, String p3)
    {
        p0.e(p1, p2, p3);
        return;
    }

    private final void e(android.content.Context p10, com.yunke.common.net.entity.WeworkMessageTaskEntity p11, String p12)
    {
        com.yunke.util.j.d("---handleWeChatData---");
        boolean v0_4 = p11.getAppParams();
        if (v0_4) {
            boolean v0_8 = ((com.yunke.common.net.entity.WeworkMessageTaskEntity$AppParam) kotlin.collections.CollectionsKt.firstOrNull(v0_4));
            if (v0_8) {
                boolean v0_1 = v0_8.getListValue();
                if (v0_1) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "listValue");
                    boolean v0_3 = ((com.yunke.common.net.entity.WeworkMessageTaskEntity$weworkMsgValue) kotlin.collections.CollectionsKt.firstOrNull(v0_1));
                    if (v0_3) {
                        String v1_2 = new StringBuilder();
                        v1_2.append("---value:  ");
                        v1_2.append(com.blankj.utilcode.util.k0.v(v0_3));
                        com.yunke.util.j.d(v1_2.toString());
                        String v5 = String.valueOf(p11.getWechatType());
                        String v6 = p11.getTaskId();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3.getMessageType(), "0")) {
                            com.yunke.util.j.d("--第一个格式返回错误，放弃本次操作--删除数据库");
                            com.yunke.repository.db.dao.TaskQueueDao v10_5 = com.yunke.repository.db.AppDB.Companion.get(p10).getTaskQueueDao();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "taskId");
                            v10_5.deleteTaskKey(p12, v6);
                            return;
                        } else {
                            java.util.List v4 = p11.getAppParams();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "weChatData.appParams");
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "taskId");
                            int v7 = p11.getDataType();
                            String v11_1 = p11.getWechatMobile();
                            if (v11_1 != null) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "weChatData.wechatMobile?:\"\"");
                            } else {
                                v11_1 = "";
                            }
                            com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.h(p10, v4, v5, v6, v7, v11_1);
                            return;
                        }
                    }
                }
                com.yunke.util.j.d("--Value list is empty or null--");
                return;
            }
        }
        com.yunke.util.j.d("--AppParams is empty or null--");
        return;
    }

    public final void b(android.content.Context p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        com.yunke.util.j.d("-----聚合聊天---getNewTask---");
        com.yunke.helper.task.wework.WeWorkTaskDataHelper.b = 1;
        com.yunke.common.net.d.F().r().enqueue(new com.yunke.helper.task.wework.WeWorkTaskDataHelper$getNewTask$1(p3, p4, p5));
        return;
    }

    public final com.yunke.common.net.entity.WeworkMessageTaskEntity c(android.content.Context p5, String p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "body");
        java.util.Iterator v7_1 = p7.iterator();
        while (v7_1.hasNext()) {
            String v0_2 = ((com.yunke.common.net.entity.WeworkMessageTaskEntity) v7_1.next());
            StringBuilder v1_2 = com.yunke.repository.db.AppDB.Companion.get(p5).getTaskTimeoutRetryModel();
            String v2_0 = v0_2.getTaskId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "datum.taskId");
            if (v1_2.taskTimeoutRetryQuery(p6, "wxz_wechat_message", v2_0) != null) {
                StringBuilder v1_5 = new StringBuilder();
                v1_5.append("---当前数据异常，数据库存在，下一个:--");
                v1_5.append(v0_2.getTaskId());
                com.yunke.util.j.d(v1_5.toString());
            } else {
                return v0_2;
            }
        }
        return 0;
    }

    public final boolean d()
    {
        return com.yunke.helper.task.wework.WeWorkTaskDataHelper.b;
    }

    public final void f(boolean p1)
    {
        com.yunke.helper.task.wework.WeWorkTaskDataHelper.b = p1;
        return;
    }

    public final void g(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        com.yunke.repository.db.AppDB.Companion.get(p3).getTaskQueueDao().deleteTaskKey(p4, "wxz_wechat_message");
        this.b(p3, p4, 1);
        return;
    }

    public final void h(android.content.Context p17, java.util.List p18, String p19, String p20, int p21, String p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "weworkMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "phone");
        com.yunke.util.j.d("---startPushReceiverTask----");
        String v3_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        v3_1.element = "";
        int v4_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        v4_1.element = "";
        String v5_1 = new java.util.ArrayList();
        String v9_2 = new kotlin.jvm.internal.Ref$BooleanRef();
        kotlin.jvm.internal.Ref$BooleanRef v11_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        com.yunke.common.net.entity.DownloadModel v0_21 = p18.iterator();
        while (v0_21.hasNext()) {
            int v1_6 = ((com.yunke.common.net.entity.WeworkMessageTaskEntity$AppParam) v0_21.next());
            com.yunke.common.net.entity.DownloadModel v8_2 = new StringBuilder();
            v8_2.append("it--");
            v8_2.append(com.blankj.utilcode.util.k0.v(v1_6));
            com.yunke.util.LogUtils.a.c(v8_2.toString());
            int v1_7 = v1_6.getListValue();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "it.listValue");
            int v1_8 = v1_7.iterator();
            while (v1_8.hasNext()) {
                int v18_1;
                String v7_5 = ((com.yunke.common.net.entity.WeworkMessageTaskEntity$weworkMsgValue) v1_8.next());
                com.yunke.common.net.entity.DownloadModel v8_4 = com.yunke.util.LogUtils.a;
                String v10_4 = new StringBuilder();
                v10_4.append("it.value--");
                v10_4.append(com.blankj.utilcode.util.k0.v(v7_5));
                v8_4.c(v10_4.toString());
                if (v7_5.getMessageInfo() == null) {
                    v18_1 = v0_21;
                } else {
                    String v10_7 = v7_5.getMessageType();
                    if (v10_7 == null) {
                    } else {
                        String v12_3 = v10_7.hashCode();
                        if (v12_3 == 48) {
                            v18_1 = v0_21;
                            if (v10_7.equals("0")) {
                                com.yunke.common.net.entity.DownloadModel v0_6 = v7_5.getMessageInfo();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "value.messageInfo");
                                v3_1.element = v0_6;
                            }
                        } else {
                            if (v12_3 == 49) {
                                v18_1 = v0_21;
                                if (v10_7.equals("1")) {
                                    com.yunke.common.net.entity.DownloadModel v0_9 = v7_5.getMessageInfo();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "value.messageInfo");
                                    v4_1.element = v0_9;
                                }
                            } else {
                                if (v12_3 == 51) {
                                    v18_1 = v0_21;
                                    if ((v10_7.equals("3")) && (!android.text.TextUtils.isEmpty(v7_5.getMessageInfo()))) {
                                        com.yunke.common.net.entity.DownloadModel v0_16 = new StringBuilder();
                                        v0_16.append("value.messageInfo--");
                                        v0_16.append(v7_5.getMessageInfo());
                                        v8_4.c(v0_16.toString());
                                        v5_1.add(new com.yunke.common.net.entity.DownloadModel(v7_5.getMessageInfo(), "image"));
                                    }
                                } else {
                                    v18_1 = v0_21;
                                    if (v12_3 == 1663) {
                                        if (v10_7.equals("43")) {
                                            if (!android.text.TextUtils.isEmpty(v7_5.getMessageInfo())) {
                                                String v10_13 = new StringBuilder();
                                                v10_13.append("value.messageInfo--");
                                                v10_13.append(v7_5.getMessageInfo());
                                                v8_4.c(v10_13.toString());
                                                v5_1.add(new com.yunke.common.net.entity.DownloadModel(v7_5.getMessageInfo(), "video"));
                                            }
                                            v11_1.element = 1;
                                        }
                                    } else {
                                        if ((v12_3 == 1692) && (v10_7.equals("51"))) {
                                            String v7_8 = v7_5.getMessageInfo();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "value.messageInfo");
                                            v4_1.element = v7_8;
                                            v9_2.element = 1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                v0_21 = v18_1;
            }
        }
        int v1_11 = new StringBuilder();
        v1_11.append("name:");
        v1_11.append(((String) v3_1.element));
        v1_11.append("--message");
        v1_11.append(((String) v4_1.element));
        v1_11.append("---downloadResuorces.size");
        v1_11.append(v5_1.size());
        com.yunke.util.LogUtils.a.c(v1_11.toString());
        com.yunke.common.net.entity.DownloadModel v0_25 = new StringBuilder();
        v0_25.append("name:");
        v0_25.append(((String) v3_1.element));
        v0_25.append("--message");
        v0_25.append(((String) v4_1.element));
        v0_25.append("---downloadResuorces.size");
        v0_25.append(v5_1.size());
        com.yunke.util.j.d(v0_25.toString());
        if (v5_1.size() <= 0) {
            com.yunke.util.j.d("---无需下载直接执行任务");
            if (!com.yunke.helper.task.m4.e5(0, ((String) v3_1.element), ((String) v4_1.element), 0, p19, p20, p21, v9_2.element, p22, v11_1.element)) {
                com.yunke.util.j.d("---执行失败222------");
                return;
            } else {
                com.yunke.util.j.d("---执行成功222------");
                return;
            }
        } else {
            String v12_0 = com.yunke.helper.a0.n().p().a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_0, "getInstance().taskListener.provideContext()");
            com.yunke.service.DownloadResourcesService.e.e(v12_0, v5_1, new com.yunke.helper.task.wework.WeWorkTaskDataHelper$startPushReceiverTask$2(p17, v3_1, v4_1, v5_1, p19, p20, p21, v9_2, p22, v11_1));
            return;
        }
    }

    public final void i(android.content.Context p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "userid");
        long v0_1 = com.yunke.repository.db.AppDB.Companion.get(p5).getTaskTimeoutRetryModel().taskTimeoutRetryQueryCount(p6, "wxz_wechat_message");
        com.yunke.helper.a0$i v6_2 = new StringBuilder();
        v6_2.append("---queryCount----");
        v6_2.append(v0_1);
        com.yunke.util.j.d(v6_2.toString());
        if (v0_1 > 0) {
            com.yunke.helper.a0.n().p().x(p5);
        }
        return;
    }

    public final void j(android.content.Context p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        com.yunke.repository.db.table.TaskQueueModel v0_13 = new StringBuilder();
        v0_13.append("-----聚合聊天---startTask---starting--");
        v0_13.append(com.yunke.helper.task.wework.WeWorkTaskDataHelper.b);
        com.yunke.util.j.d(v0_13.toString());
        if (com.yunke.helper.task.wework.WeWorkTaskDataHelper.b) {
            com.yunke.util.j.d("当前已经收到，暂不处理");
            return;
        } else {
            if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                com.yunke.util.j.d("-----聚合聊天---放入队列，等会执行---");
                com.yunke.repository.db.AppDB$Companion v5_2 = com.yunke.repository.db.AppDB.Companion;
                if (v5_2.get(p3).getTaskQueueDao().queryTaskKey(p4, "wxz_wechat_message") == null) {
                    com.yunke.repository.db.table.TaskQueueModel v0_10 = new com.yunke.repository.db.table.TaskQueueModel();
                    v0_10.setTaskType("wxz_wechat_message");
                    v0_10.setUserId(p4);
                    v0_10.setTaskKey("wxz_wechat_message");
                    v5_2.get(p3).getTaskQueueDao().taskQueueInsert(v0_10);
                    return;
                } else {
                    com.yunke.util.j.d("-----聚合聊天---当前队列中已经有了这个类型的任务，不用重复添加了---");
                    return;
                }
            } else {
                com.yunke.util.j.d("-----聚合聊天---直接执行任务---");
                this.b(p3, p4, p5);
                return;
            }
        }
    }

    public final void k()
    {
        com.yunke.util.j.d("---startUnLock-----startUnLock");
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.util.j.d("当前有任务执行，放弃解锁");
            return;
        } else {
            com.yunke.helper.task.m4.Q4();
            return;
        }
    }
}
