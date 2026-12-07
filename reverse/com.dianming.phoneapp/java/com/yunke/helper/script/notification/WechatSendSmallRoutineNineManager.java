package com.yunke.helper.script.notification;
public final class WechatSendSmallRoutineNineManager {
    public static final int $stable = 0;
    public static final String ENTITY_TYPE_AUTO_REPLY = "AUTO_REPLY";
    public static final String ENTITY_TYPE_FRIEND_VERIFICATION = "FRIEND_VERIFICATION";
    public static final com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager INSTANCE = None;
    public static final String SOURCE_CODE_AUTO_ADD_FRIEND = "SOURCE_CODE_AUTO_ADD_FRIEND";
    public static final String SOURCE_CODE_OTHER = "SOURCE_CODE_OTHER";
    public static final String SOURCE_CODE_SEND_ALL_FRIENDS = "SOURCE_CODE_SEND_ALL_FRIENDS";
    public static final String SOURCE_CODE_SEND_GROW_ALL_FRIENDS = "SOURCE_CODE_SEND_GROW_ALL_FRIENDS";
    public static final String SOURCE_CODE_SEND_GROW_TO_ONLY_FRIENDS = "SOURCE_CODE_SEND_GROW_TO_ONLY_FRIENDS";
    public static final String SOURCE_CODE_VIDEO_COMMENT = "SOURCE_CODE_VIDEO_COMMENT";
    public static final String SOURCE_CODE_WINDOW_TASK = "SOURCE_CODE_WINDOW_TASK";
    private static final String SP_KEY_TASKS = "pending_xcx_tasks";
    private static final String SP_NAME = "xcx_send_tasks";
    private static final String TAG = "WechatSendSmallRoutineManager";
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState bottomState;

    static WechatSendSmallRoutineNineManager()
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager();
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.bottomState = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.$stable = 8;
        return;
    }

    private WechatSendSmallRoutineNineManager()
    {
        return;
    }

    public static final synthetic Object access$scrollType(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.scrollType(p1, p2);
    }

    public static synthetic Object checkAndExecuteXcxTasks$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, boolean p2, int p3, int p4, Integer p5, String p6, kotlin.coroutines.Continuation p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 9;
        }
        if ((p8 & 4) != 0) {
            p4 = 9;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        int v9_2;
        int v4_1;
        int v8_2;
        int v6_1;
        int v7_1;
        if ((p8 & 16) == 0) {
            v8_2 = p6;
            v9_2 = p7;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = p2;
        } else {
            v8_2 = 0;
            v6_1 = p4;
            v9_2 = p7;
            v4_1 = p2;
            v7_1 = p5;
        }
        return p1.checkAndExecuteXcxTasks(v4_1, p3, v6_1, v7_1, v8_2, v9_2);
    }

    public static synthetic Object checkAndExecuteXcxTasksItem$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p0, boolean p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = 9;
        }
        return p0.checkAndExecuteXcxTasksItem(p1, p2, p3);
    }

    public static synthetic Object checkWx$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, com.yunke.common.net.entity.FriendVerificationTemplateModel p2, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        return p1.checkWx(p2, p3, p4);
    }

    public static synthetic Object executeAllPendingXcxTasks$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, Integer p2, boolean p3, String p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.executeAllPendingXcxTasks(p2, p3, p4, p5);
    }

    private final String generateTaskId(int p10, String p11, java.util.List p12)
    {
        String v12_1 = kotlin.collections.CollectionsKt.joinToString$default(p12, "|", 0, 0, 0, 0, com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$generateTaskId$listContent$1.INSTANCE, 30, 0);
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(p10);
        v0_1.append("_");
        v0_1.append(p11);
        v0_1.append("_");
        v0_1.append(v12_1);
        String v10_3 = v0_1.toString().hashCode();
        StringBuilder v11_2 = new StringBuilder();
        v11_2.append("xcx_");
        v11_2.append(v10_3);
        return v11_2.toString();
    }

    public static synthetic Object getAppData$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, com.yunke.common.net.entity.FriendVerificationTemplateModel p2, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        return p1.getAppData(p2, p3, p4);
    }

    private final java.util.List getExistingTasks()
    {
        java.util.List v0_0 = "[]";
        try {
            com.google.gson.Gson v1_7 = com.yunke.helper.UiApp.mContext.getSharedPreferences("xcx_send_tasks", 0).getString("pending_xcx_tasks", "[]");
        } catch (java.util.List v0_3) {
            java.util.List v0_4 = v0_3.getMessage();
            com.google.gson.Gson v1_4 = new StringBuilder();
            v1_4.append("获取任务列表失败: ");
            v1_4.append(v0_4);
            com.yunke.util.j.c("WechatSendSmallRoutineManager", v1_4.toString());
            return kotlin.collections.CollectionsKt.emptyList();
        }
        if (v1_7 != null) {
            v0_0 = v1_7;
        } else {
        }
        java.util.List v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_0, new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getExistingTasks$1().getType()));
        if (v0_2 != null) {
            return v0_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public static synthetic Object getPendingXcxTasks$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, Integer p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        return p1.getPendingXcxTasks(p2, p3, p4);
    }

    public static synthetic Object getTaskNetworkId$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p0, String p1, String p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "FRIEND_VERIFICATION";
        }
        return p0.getTaskNetworkId(p1, p2, p3);
    }

    private final long getTodayMidnightTimestamp()
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.set(11, 0);
        v0_0.set(12, 0);
        v0_0.set(13, 0);
        v0_0.set(14, 0);
        return v0_0.getTimeInMillis();
    }

    public static synthetic Object getTodayPendingXcxTasks$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, Integer p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        return p1.getTodayPendingXcxTasks(p2, p3, p4);
    }

    public static synthetic Object inputSmallRoutineToFilePage$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p0, String p1, int p2, java.util.List p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.inputSmallRoutineToFilePage(p1, p2, p3, p4);
    }

    public static synthetic Object inputSmallRoutineToFilePageStart$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p0, String p1, int p2, java.util.List p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.inputSmallRoutineToFilePageStart(p1, p2, p3, p4);
    }

    public static synthetic Object isXt$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, com.yunke.common.net.entity.FriendVerificationTemplateModel p2, int p3, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.isXt(p2, p3, p4, p5);
    }

    private final void postHyyLogHistory(com.yunke.common.net.entity.FriendVerificationTemplateModel p3)
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$postHyyLogHistory$1 v0_1 = new StringBuilder();
        v0_1.append("postHyyLogHistory--发送内容实体---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.common.net.d.witchNewWxz().G0(p3).enqueue(new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$postHyyLogHistory$1());
        return;
    }

    private final void saveTasksToStorage(java.util.List p5)
    {
        try {
            com.yunke.helper.UiApp.mContext.getSharedPreferences("xcx_send_tasks", 0).edit().putString("pending_xcx_tasks", com.yunke.util.GsonUtils.a.d(p5)).apply();
            com.yunke.util.j.a("WechatSendSmallRoutineManager", "任务列表已保存到存储");
            return;
        } catch (String v5_3) {
            String v5_4 = v5_3.getMessage();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("保存任务列表失败: ");
            v1_3.append(v5_4);
            com.yunke.util.j.c("WechatSendSmallRoutineManager", v1_3.toString());
            return;
        }
    }

    public static synthetic Object saveXcxSendTask$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, String p2, java.util.List p3, com.yunke.common.net.entity.FriendVerificationTemplateModel p4, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p5, com.yunke.common.net.request.AutoReplyMatchingContentBody p6, com.yunke.repository.model.WechatSendMsgAllModel p7, com.yunke.common.net.entity.TaskEntity p8, int p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p4 = 0;
        }
        if ((p12 & 8) != 0) {
            p5 = 0;
        }
        if ((p12 & 16) != 0) {
            p6 = 0;
        }
        if ((p12 & 32) != 0) {
            p7 = 0;
        }
        if ((p12 & 64) != 0) {
            p8 = 0;
        }
        if ((p12 & 256) != 0) {
            p10 = "";
        }
        return p1.saveXcxSendTask(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    private final Object scrollType(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(p3, com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.bottomState, p4);
    }

    public static synthetic Object sendAllXcxSend$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p0, java.util.List p1, int p2, java.util.List p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.sendAllXcxSend(p1, p2, p3, p4);
    }

    public static synthetic void updateTaskNetworkId$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "FRIEND_VERIFICATION";
        }
        p0.updateTaskNetworkId(p1, p2, p3);
        return;
    }

    public final Object checkAndExecuteXcxTasks(boolean p10, int p11, int p12, Integer p13, String p14, kotlin.coroutines.Continuation p15)
    {
        String v12_12;
        if (!(p15 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasks$1)) {
            v12_12 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasks$1(this, p15);
        } else {
            v12_12 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasks$1) p15);
            long v0_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasks$1) p15).label;
            if ((v0_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasks$1) p15).label = (v0_3 - -2147483648);
            }
        }
        int v3_0 = v12_12;
        String v14_4;
        String v4_4;
        String v10_8;
        long v0_4;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult v2_1;
        String v10_4;
        int v13_3;
        String v11_5;
        String v11_10;
        String v4_2;
        String v12_13;
        String v12_2 = v3_0.result;
        Object v15_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3_0.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_2);
                v3_0.L$0 = this;
                v3_0.L$1 = p13;
                v3_0.L$2 = p14;
                v3_0.Z$0 = p10;
                v3_0.I$0 = p11;
                v3_0.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(3000, v3_0) != v15_1) {
                    v12_13 = p14;
                    v14_4 = this;
                    v3_0.L$0 = v14_4;
                    v3_0.L$1 = v12_13;
                    v3_0.L$2 = 0;
                    v3_0.Z$0 = p10;
                    v3_0.I$0 = p11;
                    v3_0.label = 2;
                    int v13_12 = v14_4.getTodayPendingXcxTasks(p13, v12_13, v3_0);
                    if (v13_12 != v15_1) {
                        v2_1 = p10;
                        v10_8 = p11;
                        v11_10 = v12_13;
                        v12_2 = v13_12;
                        v0_4 = v14_4;
                        String v12_16 = ((java.util.List) v12_2);
                        int v13_14 = com.yunke.helper.script.Script.a.n();
                        String v14_1 = com.yunke.util.GsonUtils.a.d(v12_16);
                        int v1_1 = new StringBuilder();
                        v1_1.append("isLoopEnd===");
                        v1_1.append(v2_1);
                        v1_1.append("---pendingXcxTasks===");
                        v1_1.append(v14_1);
                        com.yunke.util.j.a(v13_14, v1_1.toString());
                        if (!v12_16.isEmpty()) {
                            if ((v2_1 == null) && (v12_16.size() < v10_8)) {
                                if ((v2_1 == null) && (!v12_16.isEmpty())) {
                                    String v10_2 = v12_16.size();
                                    String v11_2 = new StringBuilder();
                                    v11_2.append("当前待发送小程序任务数: ");
                                    v11_2.append(v10_2);
                                    com.yunke.util.j.a("WechatSendSmallRoutineManager", v11_2.toString());
                                }
                                return 0;
                            } else {
                                v3_0.L$0 = v0_4;
                                v3_0.L$1 = v11_10;
                                v3_0.I$0 = v10_8;
                                v3_0.label = 3;
                                v4_2 = v3_0;
                                v12_2 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.executeAllPendingXcxTasks$default(v0_4, 0, v2_1, 0, v4_2, 4, 0);
                                if (v12_2 != v15_1) {
                                    com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult v2_0 = v11_10;
                                    v11_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v12_2);
                                    v4_2.L$0 = v0_4;
                                    v4_2.L$1 = v11_5;
                                    v4_2.I$0 = v10_8;
                                    v4_2.label = 4;
                                    int v3_2 = v4_2;
                                    v12_2 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.getTodayPendingXcxTasks$default(v0_4, 0, v2_0, v3_2, 1, 0);
                                    v4_4 = v3_2;
                                    if (v12_2 != v15_1) {
                                        v13_3 = v0_4;
                                        if (((java.util.List) v12_2).isEmpty()) {
                                            return v11_5;
                                        } else {
                                            v4_4.L$0 = v13_3;
                                            v4_4.L$1 = v11_5;
                                            v4_4.I$0 = v10_8;
                                            v4_4.label = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v4_4) != v15_1) {
                                                v4_4.L$0 = v11_5;
                                                v4_4.L$1 = 0;
                                                v4_4.label = 6;
                                                v12_2 = v13_3.checkAndExecuteXcxTasksItem(1, v10_8, v4_4);
                                                if (v12_2 != v15_1) {
                                                    v10_4 = v11_5;
                                                    String v12_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v12_2);
                                                    if (v12_10 == null) {
                                                        return v10_4;
                                                    } else {
                                                        return v12_10;
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            }
                        } else {
                            return 0;
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                p11 = v3_0.I$0;
                p10 = v3_0.Z$0;
                String v14_6 = ((String) v3_0.L$2);
                p13 = ((Integer) v3_0.L$1);
                long v0_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v3_0.L$0);
                kotlin.ResultKt.throwOnFailure(v12_2);
                v12_13 = v14_6;
                v14_4 = v0_6;
                break;
            case 2:
                v10_8 = v3_0.I$0;
                String v11_11 = v3_0.Z$0;
                int v13_9 = ((String) v3_0.L$1);
                v14_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v3_0.L$0);
                kotlin.ResultKt.throwOnFailure(v12_2);
                v2_1 = v11_11;
                v11_10 = v13_9;
                break;
            case 3:
                v10_8 = v3_0.I$0;
                v11_10 = ((String) v3_0.L$1);
                int v13_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v3_0.L$0);
                kotlin.ResultKt.throwOnFailure(v12_2);
                v0_4 = v13_7;
                v4_2 = v3_0;
                break;
            case 4:
                v10_8 = v3_0.I$0;
                v11_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v3_0.L$1);
                v13_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v3_0.L$0);
                kotlin.ResultKt.throwOnFailure(v12_2);
                v4_4 = v3_0;
                break;
            case 5:
                v10_8 = v3_0.I$0;
                v11_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v3_0.L$1);
                v13_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v3_0.L$0);
                kotlin.ResultKt.throwOnFailure(v12_2);
                v4_4 = v3_0;
                break;
            case 6:
                v10_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v3_0.L$0);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v15_1;
    }

    public final Object checkAndExecuteXcxTasksItem(boolean p9, int p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasksItem$1)) {
            v0_3 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasksItem$1(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasksItem$1) p11);
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasksItem$1) p11).label;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasksItem$1) p11).label = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_3;
        int v4_0 = v0_3;
        String v11_2 = v4_0.result;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_1 = v4_0.label;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            v4_0.L$0 = this;
            v4_0.Z$0 = p9;
            v4_0.I$0 = p10;
            v4_0.label = 1;
            v11_2 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.getTodayPendingXcxTasks$default(this, 0, 0, v4_0, 3, 0);
            if (v11_2 != v0_1) {
                v1_3 = this;
                String v11_3 = ((java.util.List) v11_2);
                String v9_2 = com.yunke.helper.script.Script.a.n();
                int v2_3 = com.yunke.util.GsonUtils.a.d(v11_3);
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasksItem$1 v5_2 = new StringBuilder();
                v5_2.append("isLoopEnd===");
                v5_2.append(p9);
                v5_2.append("---pendingXcxTasks===");
                v5_2.append(v2_3);
                com.yunke.util.j.a(v9_2, v5_2.toString());
                if (!v11_3.isEmpty()) {
                    if ((p9 == null) && (v11_3.size() < p10)) {
                        if ((p9 == null) && (!v11_3.isEmpty())) {
                            String v9_6 = v11_3.size();
                            String v10_2 = new StringBuilder();
                            v10_2.append("当前待发送小程序任务数: ");
                            v10_2.append(v9_6);
                            com.yunke.util.j.a("WechatSendSmallRoutineManager", v10_2.toString());
                        }
                        return 0;
                    } else {
                        v4_0.L$0 = 0;
                        v4_0.label = 2;
                        v11_2 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.executeAllPendingXcxTasks$default(v1_3, 0, p9, 0, v4_0, 4, 0);
                        if (v11_2 == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return 0;
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = v4_0.I$0;
                p9 = v4_0.Z$0;
                v1_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_2);
                }
            }
        }
        return ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v11_2);
    }

    public final Object checkWx(com.yunke.common.net.entity.FriendVerificationTemplateModel p6, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$1 v0_2;
        if (!(p8 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$1) p8);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$1) p8).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.repository.db.table.AppInstanceModel v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.label = 1;
            v8_1 = this.getAppData(p6, p7, v0_2);
            if (v8_1 != v1_1) {
                com.yunke.repository.db.table.AppInstanceModel v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v8_1);
                String v6_1 = kotlinx.coroutines.Dispatchers.getMain();
                String v7_2 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$2(v8_2, 0);
                v0_2.label = 2;
                if (kotlinx.coroutines.BuildersKt.withContext(v6_1, v7_2, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return "";
    }

    public final Object cleanExpiredTasks(kotlin.coroutines.Continuation p8)
    {
        try {
            kotlin.Unit v8_1 = this.getFormattedDateFromTimestamp(System.currentTimeMillis());
            java.util.Iterator v0_1 = this.getExistingTasks();
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            java.util.Iterator v0_2 = v0_1.iterator();
        } catch (Exception) {
            return kotlin.Unit.INSTANCE;
        }
        while (v0_2.hasNext()) {
            Object v2_1 = v0_2.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.getFormattedDateFromTimestamp(((com.yunke.common.net.entity.XcxSendTask) v2_1).getCreateTime()), v8_1)) {
                v1_1.add(v2_1);
            }
        }
        this.saveTasksToStorage(v1_1);
        return kotlin.Unit.INSTANCE;
    }

    public final Object clickYxView(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$clickYxView$1)) {
            v0_3 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$clickYxView$1(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$clickYxView$1) p10);
            long v1_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$clickYxView$1) p10).label;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$clickYxView$1) p10).label = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$clickYxView$1 v4 = v0_3;
        Boolean v10_1 = v4.result;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.label;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("允许").w0(1);
            v4.label = 1;
            v10_1 = v10_5.l0(3000, v4);
            if (v10_1 != v0_1) {
                long v1_5 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v1_5 != 0) {
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到允许按钮，点击");
                    v4.label = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) != v0_1) {
                        v4.label = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "没找到允许按钮");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object closedDialog(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$closedDialog$1)) {
            v0_4 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$closedDialog$1(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$closedDialog$1) p15);
            com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$closedDialog$1) p15).label;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$closedDialog$1) p15).label = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$closedDialog$1 v4 = v0_4;
        Object v15_4 = v4.result;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", "尝试关闭对话框");
                Object v15_17 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("允许").w0(1);
                v4.label = 1;
                v15_4 = v15_17.l0(1000, v4);
                if (v15_4 != v0_2) {
                    com.yunke.rpa.uni.UiObject v1_9 = ((com.yunke.rpa.uni.UiObject) v15_4);
                    if (v1_9 == null) {
                        Object v15_26 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("拒绝").w0(1);
                        v4.label = 4;
                        v15_4 = v15_26.l0(1000, v4);
                        if (v15_4 != v0_2) {
                            com.yunke.rpa.uni.UiObject v1_13 = ((com.yunke.rpa.uni.UiObject) v15_4);
                            if (v1_13 == null) {
                                Object v15_3 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("同意").w0(1);
                                v4.label = 7;
                                v15_4 = v15_3.l0(1000, v4);
                                if (v15_4 != v0_2) {
                                    com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                    if (v1_4 == null) {
                                    } else {
                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到同意按钮，点击");
                                        v4.label = 8;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 3, 0) != v0_2) {
                                            v4.label = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                                            } else {
                                                return v0_2;
                                            }
                                        } else {
                                            return v0_2;
                                        }
                                    }
                                } else {
                                    return v0_2;
                                }
                            } else {
                                com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到拒绝按钮，点击");
                                v4.label = 5;
                                if (com.yunke.rpa.uni.UiObject.B(v1_13, 0, 0, v4, 3, 0) != v0_2) {
                                    v4.label = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return v0_2;
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到允许按钮，点击");
                        v4.label = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 3, 0) != v0_2) {
                            v4.label = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                            } else {
                                return v0_2;
                            }
                        } else {
                            return v0_2;
                        }
                    }
                } else {
                    return v0_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object executeAllPendingXcxTasks(Integer p32, boolean p33, String p34, kotlin.coroutines.Continuation p35)
    {
        int v2_1;
        if (!(p35 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$1(this, p35);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$1) p35);
            String v3_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$1) p35).label;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$1) p35).label = (v3_10 - -2147483648);
            }
        }
        String v3_6;
        String v4_1;
        String v6_1;
        String v4_7;
        String v3_8;
        String v3_4;
        void v8_1;
        long v5_0;
        int v2_4;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$1 v7 = v2_1;
        Object v1_4 = v7.result;
        int v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_5 = v7.label;
        if (v3_5 == null) {
            kotlin.ResultKt.throwOnFailure(v1_4);
            v7.L$0 = this;
            v7.label = 1;
            v1_4 = this.getTodayPendingXcxTasks(p32, p34, v7);
            if (v1_4 != v2_2) {
                v3_8 = this;
                Object v1_26 = ((java.util.List) v1_4);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", "准备发送的小程序任务");
                if (!v1_26.isEmpty()) {
                    com.yunke.common.net.entity.XcxSendTask v15_5 = ((com.yunke.common.net.entity.XcxSendTask) kotlin.collections.CollectionsKt.firstOrNull(kotlin.collections.CollectionsKt.sortedWith(v1_26, new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$executeAllPendingXcxTasks$$inlined$sortedByDescending$1())));
                    if (v15_5 != null) {
                        long v5_19 = v15_5.getSendPostModel();
                        String v6_4 = v15_5.getModel();
                        v7.L$0 = v3_8;
                        v7.L$1 = v1_26;
                        v7.L$2 = v15_5;
                        v7.label = 2;
                        String v4_5 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.isXt$default(v3_8, v5_19, 0, v6_4, v7, 2, 0);
                        if (v4_5 != v2_2) {
                            v4_7 = v1_26;
                            v1_4 = v4_5;
                            v8_1 = v3_8;
                            v6_1 = v15_5;
                            if (android.text.TextUtils.isEmpty(((CharSequence) v1_4))) {
                                Object v1_1 = new java.util.ArrayList();
                                String v3_0 = v4_7.iterator();
                                while (v3_0.hasNext()) {
                                    String v4_2 = v3_0.next();
                                    long v5_2 = ((com.yunke.common.net.entity.XcxSendTask) v4_2);
                                    if ((v5_2.getIndex() == v6_1.getIndex()) && (kotlin.jvm.internal.Intrinsics.areEqual(v5_2.getXcxList(), v6_1.getXcxList()))) {
                                        v1_1.add(v4_2);
                                    }
                                }
                                v5_0 = kotlin.collections.CollectionsKt.take(v1_1, 9);
                                if (!v5_0.isEmpty()) {
                                    Object v1_3 = v6_1.getXcxList();
                                    String v3_2 = v6_1.getIndex();
                                    v7.L$0 = v8_1;
                                    v7.L$1 = v6_1;
                                    v7.L$2 = v5_0;
                                    v7.I$0 = 0;
                                    v7.I$1 = 0;
                                    v7.label = 3;
                                    v1_4 = v8_1.sendAllXcxSend(v1_3, v3_2, v5_0, v7);
                                    if (v1_4 != v2_2) {
                                        v3_4 = 0;
                                        v4_1 = 0;
                                        Object v1_11 = ((kotlin.Pair) v1_4);
                                        if ((((CharSequence) v1_11.getFirst()).length() != 0) && (((java.util.Collection) v1_11.getSecond()).isEmpty())) {
                                            long v24 = v8_1.getTodayMidnightTimestamp();
                                            Object v1_13 = kotlin.collections.CollectionsKt.toMutableList(v8_1.getExistingTasks());
                                            long v5_6 = v1_13.iterator();
                                            int v9_8 = 0;
                                            while (v5_6.hasNext()) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.XcxSendTask) v5_6.next()).getTaskId(), v6_1.getTaskId())) {
                                                    v9_8++;
                                                }
                                                if (v9_8 == -1) {
                                                    return new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult(v4_1, v3_4, 0);
                                                } else {
                                                    v1_13.set(v9_8, com.yunke.common.net.entity.XcxSendTask.copy$default(((com.yunke.common.net.entity.XcxSendTask) v1_13.get(v9_8)), 0, 0, 0, 0, 0, 0, 0, 0, v24, 0, 0, 0, 3839, 0));
                                                    v8_1.saveTasksToStorage(v1_13);
                                                    Object v1_14 = v6_1.getTaskId();
                                                    long v5_10 = new StringBuilder();
                                                    v5_10.append("已更新任务 ");
                                                    v5_10.append(v1_14);
                                                    v5_10.append(" 的创建时间为今天0点");
                                                    com.yunke.util.j.a("WechatSendSmallRoutineManager", v5_10.toString());
                                                    v7.L$0 = 0;
                                                    v7.L$1 = 0;
                                                    v7.L$2 = 0;
                                                    v7.I$0 = v4_1;
                                                    v7.I$1 = v3_4;
                                                    v7.label = 5;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) == v2_2) {
                                                        return v2_2;
                                                    }
                                                }
                                            }
                                            v9_8 = -1;
                                        } else {
                                            v4_1 += v5_0.size();
                                            Object v1_19 = ((java.util.List) v1_11.getSecond());
                                            v7.L$0 = 0;
                                            v7.L$1 = 0;
                                            v7.L$2 = 0;
                                            v7.I$0 = v4_1;
                                            v7.I$1 = v3_4;
                                            v7.label = 4;
                                            if (v8_1.removeCompletedTaskList(v5_0, v1_19, v7) == v2_2) {
                                                return v2_2;
                                            }
                                        }
                                        v2_4 = v3_4;
                                        v3_6 = v4_1;
                                        v4_1 = v3_6;
                                        v3_4 = v2_4;
                                    }
                                } else {
                                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "groupedTasks为空");
                                    return new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult(0, 0, 0);
                                }
                            } else {
                                com.yunke.util.j.a("WechatSendSmallRoutineManager", "isXT失败");
                                return new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult(0, 0, 0);
                            }
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "没有待发送的小程序实体");
                        return new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult(0, 0, 0);
                    }
                } else {
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "没有待发送的小程序任务");
                    return new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult(0, 0, 0);
                }
            }
        } else {
            if (v3_5 == 1) {
                v3_8 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
            } else {
                if (v3_5 == 2) {
                    String v3_12 = ((com.yunke.common.net.entity.XcxSendTask) v7.L$2);
                    v4_7 = ((java.util.List) v7.L$1);
                    long v5_23 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_4);
                    v6_1 = v3_12;
                    v8_1 = v5_23;
                } else {
                    if (v3_5 == 3) {
                        v3_4 = v7.I$1;
                        v4_1 = v7.I$0;
                        v5_0 = ((java.util.List) v7.L$2);
                        v6_1 = ((com.yunke.common.net.entity.XcxSendTask) v7.L$1);
                        v8_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                        kotlin.ResultKt.throwOnFailure(v1_4);
                    } else {
                        if ((v3_5 != 4) && (v3_5 != 5)) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_4 = v7.I$1;
                            v3_6 = v7.I$0;
                            kotlin.ResultKt.throwOnFailure(v1_4);
                        }
                    }
                }
            }
        }
        return new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult(v4_1, v3_4, 0);
    }

    public final Object findFriend(java.util.List p28, kotlin.coroutines.Continuation p29)
    {
        Object v3_1;
        String v1_0 = p28;
        if (!(p29 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1)) {
            v3_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1(this, p29);
        } else {
            v3_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1) p29);
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_14 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1) p29).label;
            if ((v4_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1) p29).label = (v4_14 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1 v7 = v3_1;
        Object v2_33;
        int v5_1;
        Object v6_5;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_0;
        Object v6_6;
        Object v8_0;
        Object v2_20;
        String v1_17;
        Object v8_1;
        int v11_1;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_4;
        Object v2_40;
        int v12_2;
        String v1_1;
        String v1_22;
        int v5_13;
        int v11_8;
        String v9_0;
        String v1_7;
        int v11_9;
        Object v6_0;
        int v11_10;
        Object v19_0;
        String v1_10;
        String v0_11;
        Object v2_0 = v7.result;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v14_0 = "WechatSendSmallRoutineManager";
        boolean v13_1 = 1;
        switch (v7.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                Object v2_3 = new StringBuilder();
                v2_3.append("开始查找好友: ");
                v2_3.append(p28);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", v2_3.toString());
                Object v2_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("多选").w0(1);
                v7.L$0 = this;
                v7.L$1 = p28;
                v7.label = 1;
                v2_0 = v2_8.l0(2000, v7);
                if (v2_0 != v3_2) {
                    v11_8 = this;
                    com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_11 = ((com.yunke.rpa.uni.UiObject) v2_0);
                    if (v4_11 != null) {
                        v7.L$0 = v11_8;
                        v7.L$1 = v1_0;
                        v7.label = 2;
                        v12_2 = "android.widget.TextView";
                        if (com.yunke.rpa.uni.UiObject.B(v4_11, 0, 0, v7, 3, 0) != v3_2) {
                            v4_4 = v11_8;
                            v7.L$0 = v4_4;
                            v7.L$1 = v1_0;
                            v7.label = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                v11_1 = v1_0;
                                v1_1 = v1_0.size();
                                v5_13 = v4_4;
                                v4_0 = 0;
                                if (v4_0 >= v1_1) {
                                    v9_0 = v14_0;
                                    v7.L$0 = v5_13;
                                    v7.L$1 = 0;
                                    v7.L$2 = 0;
                                    v7.L$3 = 0;
                                    v7.label = 14;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                        v1_10 = v5_13;
                                        String v0_10 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("完成").w0(1);
                                        v7.L$0 = v1_10;
                                        v7.label = 15;
                                        v2_0 = v0_10.l0(2000, v7);
                                        if (v2_0 != v3_2) {
                                            Object v19_2 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                            if (v19_2 == null) {
                                                v0_11 = v1_10;
                                                v1_17 = 0;
                                                if (v1_17 != null) {
                                                    String v1_21 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1);
                                                    v7.L$0 = v0_11;
                                                    v7.label = 18;
                                                    v2_0 = v1_21.l0(2000, v7);
                                                    if (v2_0 != v3_2) {
                                                        v1_7 = v0_11;
                                                        Object v19_4 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                        if (v19_4 == null) {
                                                            v1_22 = 0;
                                                            if (v1_22 != null) {
                                                                String v0_26 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v("关闭").w0(1);
                                                                v7.L$0 = 0;
                                                                v7.label = 21;
                                                                v2_0 = v0_26.l0(2000, v7);
                                                                if (v2_0 != v3_2) {
                                                                    boolean v13_22 = v7;
                                                                    com.yunke.rpa.uni.UiObject v10_2 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                                    if (v10_2 == null) {
                                                                    } else {
                                                                        com.yunke.util.j.a(v9_0, "找到关闭按钮，关闭小程序");
                                                                        v13_22.label = 22;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v10_2, 0, 0, v13_22, 3, 0) != v3_2) {
                                                                        } else {
                                                                            return v3_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v3_2;
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(v9_0, "没找到发送按钮");
                                                                return "没找到发送";
                                                            }
                                                        } else {
                                                            com.yunke.util.j.a(v9_0, "找到发送按钮，执行发送");
                                                            v7.L$0 = v1_7;
                                                            v7.label = 19;
                                                            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1 v22_2 = v7;
                                                            if (com.yunke.rpa.uni.UiObject.B(v19_4, 0, 0, v22_2, 3, 0) != v3_2) {
                                                                v7 = v22_2;
                                                                v7.L$0 = v1_7;
                                                                v7.label = 20;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                                                    v1_22 = kotlin.Unit.INSTANCE;
                                                                } else {
                                                                    return v3_2;
                                                                }
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    com.yunke.util.j.a(v9_0, "没找到完成按钮");
                                                    return "没找到完成";
                                                }
                                            } else {
                                                com.yunke.util.j.a(v9_0, "找到完成按钮，执行发送");
                                                v7.L$0 = v1_10;
                                                v7.label = 16;
                                                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1 v22_1 = v7;
                                                if (com.yunke.rpa.uni.UiObject.B(v19_2, 0, 0, v22_1, 3, 0) != v3_2) {
                                                    v7 = v22_1;
                                                    v7.L$0 = v1_10;
                                                    v7.label = 17;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                                        v1_17 = kotlin.Unit.INSTANCE;
                                                        v0_11 = v1_10;
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                    Object v6_4 = ((String) v11_1.get(v4_0));
                                    Object v8_6 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(v13_1);
                                    v7.L$0 = v5_13;
                                    v7.L$1 = v11_1;
                                    v7.L$2 = v6_4;
                                    v7.I$0 = v4_0;
                                    v7.I$1 = v1_1;
                                    v7.label = 4;
                                    v9_0 = v14_0;
                                    v8_1 = v8_6.l0(2000, v7);
                                    if (v8_1 != v3_2) {
                                        v6_0 = v5_13;
                                        v5_1 = v6_4;
                                        Object v8_7 = ((com.yunke.rpa.uni.UiObject) v8_1);
                                        if (v8_7 != null) {
                                            int v15_1 = new StringBuilder();
                                            v15_1.append("输入好友名称: ");
                                            v15_1.append(v5_1);
                                            com.yunke.util.j.a(v9_0, v15_1.toString());
                                            v7.L$0 = v6_0;
                                            v7.L$1 = v11_1;
                                            v7.L$2 = v5_1;
                                            v7.I$0 = v4_0;
                                            v7.I$1 = v1_1;
                                            v7.label = 5;
                                            if (v8_7.N0(v5_1, v7) != v3_2) {
                                                v7.L$0 = v6_0;
                                                v7.L$1 = v11_1;
                                                v7.L$2 = v5_1;
                                                v7.I$0 = v4_0;
                                                v7.I$1 = v1_1;
                                                v7.label = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(2500, v7) != v3_2) {
                                                    Object v2_19 = com.yunke.rpa.api.By.a.q(v12_2).n0(v5_1).w0(1);
                                                    v7.L$0 = v6_0;
                                                    v7.L$1 = v11_1;
                                                    v7.L$2 = v5_1;
                                                    v7.I$0 = v4_0;
                                                    v7.I$1 = v1_1;
                                                    v7.label = 7;
                                                    v2_0 = v2_19.l0(2000, v7);
                                                    if (v2_0 != v3_2) {
                                                        v2_20 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                        if (v2_20 != null) {
                                                            if (v2_20 != null) {
                                                                if (v2_20 != null) {
                                                                    v11_9 = v2_20;
                                                                    v2_33 = v5_1;
                                                                    v5_13 = v6_0;
                                                                    v6_5 = v11_1;
                                                                    if (v11_9 != 0) {
                                                                        v19_0 = v11_9;
                                                                        if (v19_0 != null) {
                                                                            v7.L$0 = v5_13;
                                                                            v7.L$1 = v6_5;
                                                                            v7.L$2 = 0;
                                                                            v7.L$3 = 0;
                                                                            v7.I$0 = v4_0;
                                                                            v7.I$1 = v1_1;
                                                                            v7.label = 12;
                                                                            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$findFriend$1 v22_0 = v7;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v19_0, 0, 0, v22_0, 3, 0) != v3_2) {
                                                                                v11_10 = v5_13;
                                                                                v7 = v22_0;
                                                                                v7.L$0 = v11_10;
                                                                                v7.L$1 = v6_5;
                                                                                v7.I$0 = v4_0;
                                                                                v7.I$1 = v1_1;
                                                                                v7.label = 13;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                                                                    v5_13 = v11_10;
                                                                                    v2_40 = 1;
                                                                                    v11_1 = v6_5;
                                                                                    v4_0 += v2_40;
                                                                                    v14_0 = v9_0;
                                                                                    v13_1 = 1;
                                                                                } else {
                                                                                    return v3_2;
                                                                                }
                                                                            } else {
                                                                                return v3_2;
                                                                            }
                                                                        } else {
                                                                            String v0_3 = new StringBuilder();
                                                                            v0_3.append("没找到好友");
                                                                            v0_3.append(v2_33);
                                                                            com.yunke.util.j.a(v9_0, v0_3.toString());
                                                                        }
                                                                    } else {
                                                                        Object v8_24 = com.yunke.rpa.api.By.a.q(v12_2).o0(v2_33).w0(1);
                                                                        v7.L$0 = v5_13;
                                                                        v7.L$1 = v6_5;
                                                                        v7.L$2 = v2_33;
                                                                        v7.L$3 = v11_9;
                                                                        v7.I$0 = v4_0;
                                                                        v7.I$1 = v1_1;
                                                                        v7.label = 11;
                                                                        Object v8_25 = v8_24.l0(2000, v7);
                                                                        if (v8_25 != v3_2) {
                                                                            v6_6 = v2_33;
                                                                            v2_0 = v8_25;
                                                                            v8_0 = v6_5;
                                                                            int v16;
                                                                            Object v2_34 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                                            if (v2_34 == null) {
                                                                                v16 = v1_1;
                                                                                v2_33 = v6_6;
                                                                                v6_5 = v8_0;
                                                                                v19_0 = v11_9;
                                                                            } else {
                                                                                boolean v13_13 = v2_34.getText();
                                                                                if ((!v13_13) || (android.text.TextUtils.isEmpty(v13_13))) {
                                                                                } else {
                                                                                    v16 = v1_1;
                                                                                    if ((!kotlin.text.StringsKt.contains$default(v13_13, "昵称:", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v13_13, "微信号:", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v13_13, v6_6, 0, 2, 0)))) {
                                                                                    } else {
                                                                                        v19_0 = v2_34;
                                                                                        v2_33 = v6_6;
                                                                                        v6_5 = v8_0;
                                                                                    }
                                                                                }
                                                                            }
                                                                            v1_1 = v16;
                                                                        } else {
                                                                            return v3_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    Object v2_30 = com.yunke.rpa.api.By.a.q(v12_2);
                                                                    Object v8_18 = new StringBuilder();
                                                                    v8_18.append("微信号: ");
                                                                    v8_18.append(v5_1);
                                                                    Object v2_32 = v2_30.n0(v8_18.toString()).w0(1);
                                                                    v7.L$0 = v6_0;
                                                                    v7.L$1 = v11_1;
                                                                    v7.L$2 = v5_1;
                                                                    v7.I$0 = v4_0;
                                                                    v7.I$1 = v1_1;
                                                                    v7.label = 10;
                                                                    v2_0 = v2_32.l0(500, v7);
                                                                    if (v2_0 != v3_2) {
                                                                        v2_20 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                                    } else {
                                                                        return v3_2;
                                                                    }
                                                                }
                                                            } else {
                                                                Object v2_26 = com.yunke.rpa.api.By.a.q(v12_2);
                                                                Object v8_14 = new StringBuilder();
                                                                v8_14.append("昵称: ");
                                                                v8_14.append(v5_1);
                                                                Object v2_28 = v2_26.n0(v8_14.toString()).w0(1);
                                                                v7.L$0 = v6_0;
                                                                v7.L$1 = v11_1;
                                                                v7.L$2 = v5_1;
                                                                v7.I$0 = v4_0;
                                                                v7.I$1 = v1_1;
                                                                v7.label = 9;
                                                                v2_0 = v2_28.l0(500, v7);
                                                                if (v2_0 != v3_2) {
                                                                    v2_20 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                                } else {
                                                                    return v3_2;
                                                                }
                                                            }
                                                        } else {
                                                            Object v2_22 = com.yunke.rpa.api.By.a.q(v12_2);
                                                            Object v8_10 = new StringBuilder();
                                                            v8_10.append("昵称:  ");
                                                            v8_10.append(v5_1);
                                                            Object v2_24 = v2_22.n0(v8_10.toString()).w0(1);
                                                            v7.L$0 = v6_0;
                                                            v7.L$1 = v11_1;
                                                            v7.L$2 = v5_1;
                                                            v7.I$0 = v4_0;
                                                            v7.I$1 = v1_1;
                                                            v7.label = 8;
                                                            v2_0 = v2_24.l0(500, v7);
                                                            if (v2_0 != v3_2) {
                                                                v2_20 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        } else {
                                            com.yunke.util.j.a(v9_0, "没找到搜索输入框");
                                            return "没找到输入框";
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                }
                            } else {
                                return v3_2;
                            }
                        } else {
                            return v3_2;
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "没找到多选");
                        return "没找到多选";
                    }
                } else {
                    return v3_2;
                }
            case 1:
                v1_0 = ((java.util.List) v7.L$1);
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v11_8 = v4_7;
                break;
            case 2:
                v1_0 = ((java.util.List) v7.L$1);
                v4_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                break;
            case 3:
                v1_0 = ((java.util.List) v7.L$1);
                v4_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                break;
            case 4:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                v5_1 = ((String) v7.L$2);
                v11_1 = ((java.util.List) v7.L$1);
                int v12_14 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                v12_2 = "android.widget.TextView";
                v6_0 = v12_14;
                v8_1 = v2_0;
                break;
            case 5:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                v5_1 = ((String) v7.L$2);
                v11_1 = ((java.util.List) v7.L$1);
                int v12_12 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v6_0 = v12_12;
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 6:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                v5_1 = ((String) v7.L$2);
                v11_1 = ((java.util.List) v7.L$1);
                int v12_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v6_0 = v12_10;
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 7:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                v5_1 = ((String) v7.L$2);
                v11_1 = ((java.util.List) v7.L$1);
                int v12_8 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v6_0 = v12_8;
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 8:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                v5_1 = ((String) v7.L$2);
                v11_1 = ((java.util.List) v7.L$1);
                int v12_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v6_0 = v12_6;
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 9:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                v5_1 = ((String) v7.L$2);
                v11_1 = ((java.util.List) v7.L$1);
                int v12_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v6_0 = v12_4;
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 10:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                v5_1 = ((String) v7.L$2);
                v11_1 = ((java.util.List) v7.L$1);
                int v12_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v6_0 = v12_1;
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 11:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                v11_9 = ((com.yunke.rpa.uni.UiObject) v7.L$3);
                int v12_19 = ((String) v7.L$2);
                int v15_15 = ((java.util.List) v7.L$1);
                v5_13 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v6_6 = v12_19;
                v9_0 = "WechatSendSmallRoutineManager";
                v8_0 = v15_15;
                break;
            case 12:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                int v11_15 = ((java.util.List) v7.L$1);
                int v12_17 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v6_5 = v11_15;
                v11_10 = v12_17;
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 13:
                v1_1 = v7.I$1;
                v4_0 = v7.I$0;
                int v15_10 = ((java.util.List) v7.L$1);
                int v11_12 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_2 = "android.widget.TextView";
                v5_13 = v11_12;
                v2_40 = 1;
                v9_0 = "WechatSendSmallRoutineManager";
                v11_1 = v15_10;
                break;
            case 14:
                v1_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 15:
                v1_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 16:
                v1_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 17:
                v1_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 18:
                v1_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 19:
                v1_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v9_0 = "WechatSendSmallRoutineManager";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.a(v9_0, "小程序分享成功");
        return "";
    }

    public final Object fromFilePageToFriend(String p13, java.util.List p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$fromFilePageToFriend$1)) {
            v0_3 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$fromFilePageToFriend$1(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$fromFilePageToFriend$1) p15);
            int v1_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$fromFilePageToFriend$1) p15).label;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$fromFilePageToFriend$1) p15).label = (v1_6 - -2147483648);
            }
        }
        int v15_17;
        String v2_2;
        int v3_4;
        int v1_1;
        int v3_0;
        int v14_1;
        int v14_6;
        int v13_10;
        int v13_1;
        int v1_7;
        int v15_15;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$fromFilePageToFriend$1 v6 = v0_3;
        int v15_9 = v6.result;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_4 = v6.label;
        if (v1_4 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_9);
            int v15_13 = new StringBuilder();
            v15_13.append("开始从文件传输助手分享给好友: ");
            v15_13.append(p14);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v15_13.toString());
            v6.L$0 = this;
            v6.L$1 = p13;
            v6.L$2 = p14;
            v6.label = 1;
            v15_9 = this.getUrlView(p13, v6);
            if (v15_9 != v0_1) {
                v1_7 = this;
                v15_15 = ((com.yunke.rpa.uni.UiObject) v15_9);
                if (v15_15 != 0) {
                    v13_10 = p14;
                    v3_4 = v1_7;
                    int v1_10 = v15_15;
                    if (v1_10 != 0) {
                        v14_1 = (v1_10.l().left + ((v1_10.l().right - v1_10.l().left) / 2));
                        int v15_5 = ((com.blankj.utilcode.util.g1.d() / 5) * 3);
                        if (v14_1 > v15_5) {
                            v14_1 = v15_5;
                        }
                        int v15_8 = (v1_10.l().top + ((v1_10.l().bottom - v1_10.l().top) / 3));
                        v6.L$0 = v3_4;
                        v6.L$1 = v13_10;
                        v6.L$2 = v1_10;
                        v6.I$0 = v14_1;
                        v6.I$1 = v15_8;
                        v6.label = 4;
                        if (com.yunke.rpa.api.By.a.P(v14_1, v15_8, v6) != v0_1) {
                            v3_0 = v1_10;
                            v1_1 = v3_4;
                            v2_2 = v13_10;
                            v13_1 = v15_8;
                            int v15_11 = new StringBuilder();
                            v15_11.append("点击小程序链接，坐标: x=");
                            v15_11.append(v14_1);
                            v15_11.append(", y=");
                            v15_11.append(v13_1);
                            com.yunke.util.j.a("WechatSendSmallRoutineManager", v15_11.toString());
                            float v4_0 = ((float) v14_1);
                            v6.L$0 = 0;
                            v6.L$1 = 0;
                            v6.L$2 = 0;
                            v6.label = 5;
                            int v13_5 = v1_1.shareSmallRoutine(v2_2, v3_0, v4_0, v3_0, v6);
                            if (v13_5 != v0_1) {
                                return v13_5;
                            }
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "未找到小程序URL视图");
                        return "没找到小程序url";
                    }
                } else {
                    v6.L$0 = v1_7;
                    v6.L$1 = p13;
                    v6.L$2 = p14;
                    v6.label = 2;
                    if (v1_7.inputEditView(p13, v6) != v0_1) {
                        v15_17 = p13;
                        v13_10 = p14;
                        v14_6 = v1_7;
                        v6.L$0 = v14_6;
                        v6.L$1 = v13_10;
                        v6.L$2 = 0;
                        v6.label = 3;
                        v15_9 = v14_6.getUrlView(v15_17, v6);
                        if (v15_9 != v0_1) {
                            v15_15 = ((com.yunke.rpa.uni.UiObject) v15_9);
                            v3_4 = v14_6;
                        }
                    }
                }
            }
        } else {
            if (v1_4 == 1) {
                p14 = ((java.util.List) v6.L$2);
                p13 = ((String) v6.L$1);
                v1_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v6.L$0);
                kotlin.ResultKt.throwOnFailure(v15_9);
            } else {
                if (v1_4 == 2) {
                    v13_10 = ((java.util.List) v6.L$2);
                    int v14_5 = ((String) v6.L$1);
                    v1_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v6.L$0);
                    kotlin.ResultKt.throwOnFailure(v15_9);
                    v15_17 = v14_5;
                } else {
                    if (v1_4 == 3) {
                        v13_10 = ((java.util.List) v6.L$1);
                        v14_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v6.L$0);
                        kotlin.ResultKt.throwOnFailure(v15_9);
                    } else {
                        if (v1_4 == 4) {
                            v13_1 = v6.I$1;
                            v14_1 = v6.I$0;
                            int v1_3 = ((com.yunke.rpa.uni.UiObject) v6.L$2);
                            v2_2 = ((java.util.List) v6.L$1);
                            int v3_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v6.L$0);
                            kotlin.ResultKt.throwOnFailure(v15_9);
                            v3_0 = v1_3;
                            v1_1 = v3_2;
                        } else {
                            if (v1_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v15_9);
                                return v15_9;
                            }
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public final Object getAppData(com.yunke.common.net.entity.FriendVerificationTemplateModel p4, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getAppData$2(p4, p5, 0), p6);
    }

    public final Object getAppDataItem(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p6, kotlin.coroutines.Continuation p7)
    {
        int v0_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "mContext");
        java.util.List v7_1 = com.yunke.repository.db.AppDB.Companion.get(v0_0).getAppInstanceDao().getAccountsByCategory("微信");
        if ((v7_1 != null) && (!v7_1.isEmpty())) {
            String v6_1 = p6.isCloneApp();
            int v2_1 = v7_1.size();
            int v3_1 = new StringBuilder();
            v3_1.append(v6_1);
            v3_1.append("---");
            v3_1.append(v2_1);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v3_1.toString());
            if ((v6_1 == null) || (v7_1.size() < 2)) {
                if (v6_1 != null) {
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "没有数据库内容");
                    return 0;
                } else {
                    return v7_1.get(0);
                }
            } else {
                return v7_1.get(1);
            }
        } else {
            com.yunke.util.j.a("WechatSendSmallRoutineManager", "数据库没有app数据");
            return 0;
        }
    }

    public final String getFormattedDateFromTimestamp(long p3)
    {
        try {
            String v3_2 = new java.text.SimpleDateFormat("MM月dd日").format(new java.util.Date(p3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "dateFormat.format(Date(timestamp))");
            return v3_2;
        } catch (Exception) {
            return "";
        }
    }

    public final Object getMoreView(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getMoreView$1)) {
            v0_3 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getMoreView$1(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getMoreView$1) p12);
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getMoreView$1) p12).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getMoreView$1) p12).label = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v10;
        String v12_6;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_9;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getMoreView$1 v4 = v0_3;
        String v12_1 = v4.result;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_1 = v4.label;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            String v12_5 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v("更多").w0(1);
            v4.L$0 = this;
            v4.label = 1;
            v12_1 = v12_5.l0(5000, v4);
            if (v12_1 != v0_1) {
                v10 = this;
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_8 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_8 == null) {
                    v12_6 = 0;
                } else {
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "第二次找到更多按钮，点击");
                    v4.L$0 = v10;
                    v4.label = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 3, 0) != v0_1) {
                        v1_9 = v10;
                        v4.L$0 = v1_9;
                        v4.label = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                            v12_6 = kotlin.Unit.INSTANCE;
                        } else {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v4.L$0);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v10 = v1_6;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v4.L$0);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        if (v12_6 != null) {
            return 0;
        } else {
            com.yunke.util.j.a("WechatSendSmallRoutineManager", "没找到更多按钮");
            return "没找到更多";
        }
    }

    public final Object getPendingXcxTasks(Integer p6, String p7, kotlin.coroutines.Continuation p8)
    {
        String v0_0 = this.getExistingTasks();
        if (p6 != null) {
            Object v1_4 = new java.util.ArrayList();
            String v0_3 = v0_0.iterator();
            while (v0_3.hasNext()) {
                boolean v2_4 = v0_3.next();
                if (((com.yunke.common.net.entity.XcxSendTask) v2_4).getIndex() == p6.intValue()) {
                    v1_4.add(v2_4);
                }
            }
            v0_0 = v1_4;
        }
        if (p7 != null) {
            String v6_2 = new java.util.ArrayList();
            String v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                Object v1_2 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.XcxSendTask) v1_2).getSourceCode(), p7)) {
                    v6_2.add(v1_2);
                }
            }
            v0_0 = v6_2;
        }
        String v6_4 = com.yunke.util.GsonUtils.a.d(v0_0);
        StringBuilder v7_2 = new StringBuilder();
        v7_2.append("获取待发送任务，总数: ");
        v7_2.append(v6_4);
        com.yunke.util.j.a("WechatSendSmallRoutineManager", v7_2.toString());
        return v0_0;
    }

    public final Object getTaskNetworkId(String p6, String p7, kotlin.coroutines.Continuation p8)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            String v8_3 = this.getExistingTasks().iterator();
            while (v8_3.hasNext()) {
                com.yunke.common.net.entity.XcxSendTask v1_1 = ((com.yunke.common.net.entity.XcxSendTask) v8_3.next());
                boolean v2_0 = p7.hashCode();
                String v3 = 0;
                if (!v2_0) {
                    if (p7.equals("")) {
                        boolean v2_4 = v1_1.getSendPostModel();
                        if (v2_4) {
                            v3 = v2_4.getAppLocalityId();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3, p6)) {
                        }
                    } else {
                    }
                } else {
                    if (v2_0 == 337271324) {
                        if (p7.equals("FRIEND_VERIFICATION")) {
                        } else {
                        }
                    } else {
                        if (v2_0 == 1359877178) {
                            if (p7.equals("AUTO_REPLY")) {
                                boolean v2_8 = v1_1.getPostModel();
                                if (v2_8) {
                                    v3 = v2_8.getAppLocalityId();
                                }
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v3, p6)) {
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                }
                return v1_1.getNetworkId();
            }
            return "";
        } else {
            return "";
        }
    }

    public final Object getTodayPendingXcxTasks(Integer p5, String p6, kotlin.coroutines.Continuation p7)
    {
        boolean v0_2;
        if (!(p7 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getTodayPendingXcxTasks$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getTodayPendingXcxTasks$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getTodayPendingXcxTasks$1) p7);
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getTodayPendingXcxTasks$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getTodayPendingXcxTasks$1) p7).label = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.result;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.label = 1;
                v7_1 = this.getPendingXcxTasks(p5, p6, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (java.util.List v5_5) {
            java.util.List v5_6 = v5_5.getMessage();
            String v6_4 = new StringBuilder();
            v6_4.append("获取今日待发送任务失败: ");
            v6_4.append(v5_6);
            com.yunke.util.j.c("WechatSendSmallRoutineManager", v6_4.toString());
            return kotlin.collections.CollectionsKt.emptyList();
        }
        Object v7_2 = ((Iterable) v7_1);
        java.util.List v5_4 = new java.util.ArrayList();
        String v6_2 = v7_2.iterator();
        while (v6_2.hasNext()) {
            Object v7_4 = v6_2.next();
            if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.isSameDay(((com.yunke.common.net.entity.XcxSendTask) v7_4).getCreateTime())) {
                v5_4.add(v7_4);
            }
        }
        return v5_4;
    }

    public final Object getUrlView(String p17, kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getUrlView$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getUrlView$1(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getUrlView$1) p18);
            Object v3_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getUrlView$1) p18).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$getUrlView$1) p18).label = (v3_2 - -2147483648);
            }
        }
        String v4_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v5_1;
        String v14_2;
        com.yunke.rpa.uni.BySelector v11_5;
        Object v1_1 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v2_1.label;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.bottomState);
            Object v1_7 = com.yunke.rpa.api.By.a;
            v1_7.P0(1000);
            Object v1_9 = v1_7.q("androidx.recyclerview.widget.RecyclerView").w0(1);
            v2_1.L$0 = this;
            v4_2 = p17;
            v2_1.L$1 = p17;
            v2_1.label = 1;
            v1_1 = v1_9.l0(2000, v2_1);
            if (v1_1 != v3_1) {
                v14_2 = this;
                if (((com.yunke.rpa.uni.UiObject) v1_1) != null) {
                    Object v1_14 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v2_1.L$0 = v14_2;
                    v2_1.L$1 = v4_2;
                    v2_1.label = 3;
                    v1_1 = v1_14.l0(2000, v2_1);
                    if (v1_1 != v3_1) {
                        v5_1 = v14_2;
                        Object v1_15 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_15 != null) {
                            int v6 = v1_15.p();
                            int v7_0 = 0;
                            while (v7_0 < v6) {
                                com.yunke.rpa.uni.UiObject v10_4 = v1_15.o(v7_0);
                                if (v7_0 != 0) {
                                    if (v10_4 != null) {
                                        if (v10_4.isVisibleToUser()) {
                                            com.yunke.rpa.uni.UiObject v10_0 = v10_4.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v4_2).w0(1));
                                            if (v10_0 != null) {
                                                return v10_0;
                                            }
                                        } else {
                                            if (v7_0 == (v6 - 1)) {
                                                v2_1.L$0 = 0;
                                                v2_1.L$1 = 0;
                                                v2_1.label = 5;
                                                v1_1 = v5_1.scrollType(v1_15, v2_1);
                                                if (v1_1 != v3_1) {
                                                    ((Boolean) v1_1).booleanValue();
                                                    return 0;
                                                } else {
                                                    return v3_1;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v7_0 == (v6 - 1)) {
                                            v2_1.L$0 = 0;
                                            v2_1.L$1 = 0;
                                            v2_1.label = 4;
                                            v1_1 = v5_1.scrollType(v1_15, v2_1);
                                            if (v1_1 != v3_1) {
                                                ((Boolean) v1_1).booleanValue();
                                                return 0;
                                            }
                                        }
                                    }
                                }
                                v7_0++;
                            }
                            return 0;
                        } else {
                            return 0;
                        }
                    }
                } else {
                    v2_1.L$0 = v14_2;
                    v2_1.L$1 = v4_2;
                    v2_1.label = 2;
                    if (v14_2.inputEditView(v4_2, v2_1) != v3_1) {
                        v11_5 = v14_2;
                        v14_2 = v11_5;
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = ((String) v2_1.L$1);
                v14_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v4_0 == 2) {
                    v4_2 = ((String) v2_1.L$1);
                    v11_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v4_0 == 3) {
                        v4_2 = ((String) v2_1.L$1);
                        v5_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v2_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v1_1);
                    } else {
                        if (v4_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v1_1);
                            ((Boolean) v1_1).booleanValue();
                            return 0;
                        } else {
                            if (v4_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v1_1);
                            }
                        }
                    }
                }
            }
        }
        ((Boolean) v1_1).booleanValue();
        return 0;
    }

    public final Object inputEditView(String p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputEditView$1)) {
            v0_3 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputEditView$1(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputEditView$1) p13);
            int v1_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputEditView$1) p13).label;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputEditView$1) p13).label = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputEditView$1 v4 = v0_3;
        Object v13_4 = v4.result;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_4);
                Object v13_7 = com.yunke.rpa.api.By.a.q("EditText");
                v4.L$0 = p12;
                v4.label = 1;
                v13_4 = v13_7.l0(100, v4);
                if (v13_4 != v0_1) {
                    if (v13_4 != null) {
                        Object v13_16 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                        v4.L$0 = p12;
                        v4.label = 5;
                        v13_4 = v13_16.l0(2000, v4);
                        if (v13_4 != v0_1) {
                            Object v13_17 = ((com.yunke.rpa.uni.UiObject) v13_4);
                            if (v13_17 != null) {
                                int v1_19 = new StringBuilder();
                                v1_19.append("找到输入框，输入URL: ");
                                v1_19.append(p12);
                                com.yunke.util.j.a("WechatSendSmallRoutineManager", v1_19.toString());
                                v4.L$0 = 0;
                                v4.label = 6;
                                if (v13_17.N0(p12, v4) != v0_1) {
                                    v4.label = 7;
                                    if (kotlinx.coroutines.DelayKt.delay(2500, v4) != v0_1) {
                                        Object v12_8 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1);
                                        v4.label = 8;
                                        v13_4 = v12_8.l0(2000, v4);
                                        if (v13_4 != v0_1) {
                                            int v1_5 = ((com.yunke.rpa.uni.UiObject) v13_4);
                                            if (v1_5 != 0) {
                                                com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到发送按钮，准备发送");
                                                if ((!v1_5.isClickable()) || (!v1_5.isEnabled())) {
                                                    v4.label = 9;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) != v0_1) {
                                                        v4.label = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                            return "";
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v1_5.s();
                                                }
                                            } else {
                                                com.yunke.util.j.a("WechatSendSmallRoutineManager", "没找到发送按钮");
                                                return "没找到发送";
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.a("WechatSendSmallRoutineManager", "没找到输入框");
                                return "没找到输入框";
                            }
                        } else {
                        }
                    } else {
                        Object v13_9 = com.yunke.rpa.api.By.a.z("切换到键盘");
                        v4.L$0 = p12;
                        v4.label = 2;
                        v13_4 = v13_9.l0(500, v4);
                        if (v13_4 != v0_1) {
                            int v1_14 = ((com.yunke.rpa.uni.UiObject) v13_4);
                            if (v1_14 == 0) {
                                v4.L$0 = p12;
                                v4.label = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                } else {
                                }
                            } else {
                                v4.L$0 = p12;
                                v4.label = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v4, 3, 0) != v0_1) {
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                p12 = ((String) v4.L$0);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 2:
                p12 = ((String) v4.L$0);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 3:
                p12 = ((String) v4.L$0);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 4:
                p12 = ((String) v4.L$0);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 5:
                p12 = ((String) v4.L$0);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v13_4);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object inputSmallRoutineToFilePage(String p8, int p9, java.util.List p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePage$1 v0_2;
        if (!(p11 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePage$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePage$1(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePage$1) p11);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePage$1) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePage$1) p11).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v2_4;
        Object v11_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            Object v11_4 = new StringBuilder();
            v11_4.append("开始分享小程序，URL: ");
            v11_4.append(p8);
            v11_4.append(", 发送给: ");
            v11_4.append(p10);
            v11_4.append(", index: ");
            v11_4.append(p9);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v11_4.toString());
            if ((!android.text.TextUtils.isEmpty(p8)) && (!p10.isEmpty())) {
                v0_2.L$0 = this;
                v0_2.L$1 = p8;
                v0_2.L$2 = p10;
                v0_2.I$0 = p9;
                v0_2.label = 1;
                v11_2 = this.inputSmallRoutineToFilePageStart(p8, p9, p10, v0_2);
                if (v11_2 != v1_1) {
                    v2_4 = this;
                    Object v11_8 = ((String) v11_2);
                    if (android.text.TextUtils.isEmpty(v11_8)) {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "分享小程序成功");
                        return v11_8;
                    } else {
                        StringBuilder v4_3 = new StringBuilder();
                        v4_3.append("第一次尝试失败，错误信息: ");
                        v4_3.append(v11_8);
                        v4_3.append("，进行重试");
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v4_3.toString());
                        if (!com.yunke.helper.script.Script.a.h()) {
                            v0_2.L$0 = 0;
                            v0_2.L$1 = 0;
                            v0_2.L$2 = 0;
                            v0_2.label = 2;
                            v11_2 = v2_4.inputSmallRoutineToFilePageStart(p8, p9, p10, v0_2);
                            if (v11_2 == v1_1) {
                                return v1_1;
                            }
                        } else {
                            return "";
                        }
                    }
                }
            } else {
                com.yunke.util.j.a("WechatSendSmallRoutineManager", "参数为空");
                return "没有分享名称";
            }
        } else {
            if (v2_0 == 1) {
                p9 = v0_2.I$0;
                p10 = ((java.util.List) v0_2.L$2);
                p8 = ((String) v0_2.L$1);
                v2_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_2);
                }
            }
        }
        String v8_2;
        Object v11_1 = ((String) v11_2);
        if (!android.text.TextUtils.isEmpty(v11_1)) {
            v8_2 = v11_1;
        } else {
            v8_2 = "成功";
        }
        StringBuilder v9_2 = new StringBuilder();
        v9_2.append("重试结果: ");
        v9_2.append(v8_2);
        com.yunke.util.j.a("WechatSendSmallRoutineManager", v9_2.toString());
        return v11_1;
    }

    public final Object inputSmallRoutineToFilePageStart(String p26, int p27, java.util.List p28, kotlin.coroutines.Continuation p29)
    {
        Object v4_1;
        IllegalStateException v1_0 = p26;
        if (!(p29 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePageStart$1)) {
            v4_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePageStart$1(this, p29);
        } else {
            v4_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePageStart$1) p29);
            com.yunke.rpa.uni.UiObject v5_19 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePageStart$1) p29).label;
            if ((v5_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePageStart$1) p29).label = (v5_19 - -2147483648);
            }
        }
        Object v0_10;
        Object v0_1;
        int v6_1;
        IllegalStateException v1_1;
        com.yunke.rpa.uni.UiObject v5_14;
        String v2_8;
        int v7_4;
        String v13_1;
        String v2_0;
        com.yunke.rpa.uni.UiObject v5_0;
        int v3_0;
        int v6_5;
        Object v0_5;
        IllegalStateException v1_5;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePageStart$1 v8_0 = v4_1;
        int v3_1 = v8_0.result;
        Object v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v5_11 = v8_0.label;
        if (v5_11 == null) {
            int v3_6;
            kotlin.ResultKt.throwOnFailure(v3_1);
            int v3_4 = new StringBuilder();
            v3_4.append("开始执行分享流程，URL: ");
            v3_4.append(p26);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v3_4.toString());
            if (p27 >= 0) {
                v3_6 = p27;
            } else {
                v3_6 = 0;
            }
            v8_0.L$0 = this;
            v8_0.L$1 = p26;
            v8_0.L$2 = p28;
            v8_0.I$0 = p27;
            v8_0.label = 1;
            v3_0 = "WechatSendSmallRoutineManager";
            v5_14 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v3_6, 0, v8_0, 2, 0);
            if (v5_14 != v4_2) {
                v6_5 = this;
                v7_4 = 3;
                v13_1 = p27;
                v2_8 = p28;
                if (((Boolean) v5_14).booleanValue()) {
                    com.yunke.util.j.a(v3_0, "成功进入主界面");
                    v8_0.L$0 = v6_5;
                    v8_0.L$1 = v1_0;
                    v8_0.L$2 = v2_8;
                    v8_0.label = 2;
                    com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$inputSmallRoutineToFilePageStart$1 v16 = v8_0;
                    com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v20 = v6_5;
                    v0_1 = v7_4;
                    v5_0 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, "", "", "文件传输助手", "", 0, 0, 0, v13_1, 0, 0, v16, 880, 0);
                    v8_0 = v16;
                    if (v5_0 != v4_2) {
                        v2_0 = v1_0;
                        v1_1 = v2_8;
                        v6_1 = v20;
                        if (!((Boolean) v5_0).booleanValue()) {
                            com.yunke.util.j.a(v3_0, "搜索文件传输助手失败");
                            return "搜索失败";
                        } else {
                            com.yunke.util.j.a(v3_0, "成功搜索到文件传输助手");
                            v8_0.L$0 = 0;
                            v8_0.L$1 = 0;
                            v8_0.L$2 = 0;
                            v8_0.label = v0_1;
                            v0_5 = v6_1.fromFilePageToFriend(v2_0, v1_1, v8_0);
                            if (v0_5 != v4_2) {
                                v1_5 = ((String) v0_5);
                                Object v0_9 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v("关闭").w0(1);
                                v8_0.L$0 = v1_5;
                                v8_0.label = 4;
                                v0_10 = v0_9.l0(2000, v8_0);
                                if (v0_10 != v4_2) {
                                    com.yunke.rpa.uni.UiObject v5_10 = ((com.yunke.rpa.uni.UiObject) v0_10);
                                    if (v5_10 != null) {
                                        com.yunke.util.j.a(v3_0, "找到关闭按钮，执行关闭");
                                        v8_0.L$0 = v1_5;
                                        v8_0.label = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v5_10, 0, 0, v8_0, 3, 0) == v4_2) {
                                            return v4_2;
                                        }
                                    }
                                    return v1_5;
                                }
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a(v3_0, "未找到主界面");
                    return "未找到主界面";
                }
            }
        } else {
            if (v5_11 == 1) {
                IllegalStateException v1_11 = v8_0.I$0;
                v2_8 = ((java.util.List) v8_0.L$2);
                com.yunke.rpa.uni.UiObject v5_16 = ((String) v8_0.L$1);
                int v7_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_1);
                v13_1 = v1_11;
                v1_0 = v5_16;
                v5_14 = v3_1;
                v3_0 = "WechatSendSmallRoutineManager";
                v6_5 = v7_6;
                v7_4 = 3;
            } else {
                if (v5_11 == 2) {
                    v1_1 = ((java.util.List) v8_0.L$2);
                    v2_0 = ((String) v8_0.L$1);
                    com.yunke.rpa.uni.UiObject v5_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v8_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v3_1);
                    v5_0 = v3_1;
                    v3_0 = "WechatSendSmallRoutineManager";
                    v6_1 = v5_2;
                    v0_1 = 3;
                } else {
                    if (v5_11 == 3) {
                        kotlin.ResultKt.throwOnFailure(v3_1);
                        v0_5 = v3_1;
                        v3_0 = "WechatSendSmallRoutineManager";
                    } else {
                        if (v5_11 == 4) {
                            v1_5 = ((String) v8_0.L$0);
                            kotlin.ResultKt.throwOnFailure(v3_1);
                            v0_10 = v3_1;
                            v3_0 = "WechatSendSmallRoutineManager";
                        } else {
                            if (v5_11 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                IllegalStateException v1_10 = ((String) v8_0.L$0);
                                kotlin.ResultKt.throwOnFailure(v3_1);
                                return v1_10;
                            }
                        }
                    }
                }
            }
        }
        return v4_2;
    }

    public final boolean isSameDay(long p3)
    {
        try {
            return kotlin.jvm.internal.Intrinsics.areEqual(this.getFormattedDateFromTimestamp(p3), this.getFormattedDateFromTimestamp(System.currentTimeMillis()));
        } catch (Exception) {
            return 0;
        }
    }

    public final Object isXt(com.yunke.common.net.entity.FriendVerificationTemplateModel p18, int p19, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p20, kotlin.coroutines.Continuation p21)
    {
        Object v3_1;
        Object v1_0 = p19;
        if (!(p21 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$1)) {
            v3_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$1(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$1) p21);
            int v4_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$1) p21).label;
            if ((v4_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$1) p21).label = (v4_10 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$1 v7 = v3_1;
        boolean v6_3;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4 v5_1;
        Object v1_1;
        int v4_0;
        int v8_9;
        Object v1_12;
        boolean v6_1;
        int v4_2;
        Object v2_10;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4 v5_9;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4 v5_0;
        Object v2_20;
        Object v2_0 = v7.result;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.label) {
            case 0:
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4 v5_10;
                kotlin.ResultKt.throwOnFailure(v2_0);
                if (p19 >= 0) {
                    v5_10 = p19;
                } else {
                    v5_10 = 0;
                }
                v7.L$0 = this;
                v2_20 = p18;
                v7.L$1 = p18;
                v7.L$2 = p20;
                v7.I$0 = p19;
                v7.label = 1;
                int v4_11 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v5_10, 0, v7, 2, 0);
                if (v4_11 != v3_2) {
                    v8_9 = this;
                    v5_9 = v4_11;
                    v4_2 = p20;
                    if (((Boolean) v5_9).booleanValue()) {
                        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4 v5_15 = new kotlin.jvm.internal.Ref$ObjectRef();
                        v5_15.element = "";
                        if (v2_20 == null) {
                            if (v4_2 == 0) {
                            } else {
                                v7.L$0 = v8_9;
                                v7.L$1 = v2_20;
                                v7.L$2 = v4_2;
                                v7.L$3 = v5_15;
                                v7.I$0 = v1_0;
                                v7.label = 2;
                                boolean v6_0 = v8_9.getAppDataItem(v4_2, v7);
                                if (v6_0 != v3_2) {
                                    v6_1 = v2_20;
                                    v2_0 = v6_0;
                                    v5_0 = v4_2;
                                    v4_0 = v5_15;
                                    Object v2_2;
                                    Object v2_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_0);
                                    if (v2_1 == null) {
                                        v2_2 = 0;
                                    } else {
                                        v4_0.element = v2_1.getName();
                                        Object v2_3 = com.yunke.util.GsonUtils.a.d(v2_1);
                                        String v11_3 = new StringBuilder();
                                        v11_3.append("it=");
                                        v11_3.append(v2_3);
                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v11_3.toString());
                                        v2_2 = kotlin.Unit.INSTANCE;
                                    }
                                    if (v2_2 == null) {
                                        v4_0.element = "固定使用第一个111000";
                                    }
                                    Object v2_5 = v4_0.element;
                                    String v11_5 = new StringBuilder();
                                    v11_5.append("it=");
                                    v11_5.append(v2_5);
                                    com.yunke.util.j.a("WechatSendSmallRoutineManager", v11_5.toString());
                                    if (!android.text.TextUtils.isEmpty(((CharSequence) v4_0.element))) {
                                        v2_10 = v1_0;
                                        v1_1 = v4_0;
                                        v4_2 = v5_0;
                                        v5_1 = v6_1;
                                        v6_3 = v8_9;
                                        int v8_0 = v1_1.element;
                                        StringBuilder v9_2 = new StringBuilder();
                                        v9_2.append("searchName=");
                                        v9_2.append(v8_0);
                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v9_2.toString());
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.element, "固定使用第一个111000")) || (v4_2 == 0)) {
                                            if (!android.text.TextUtils.isEmpty(((CharSequence) v1_1.element))) {
                                                v7.L$0 = v6_3;
                                                v7.L$1 = v5_1;
                                                v7.L$2 = v4_2;
                                                v7.L$3 = v1_1;
                                                v7.label = 5;
                                                v2_0 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.E(v7);
                                                if (v2_0 != v3_2) {
                                                    Object v2_15 = ((com.yunke.repository.model.TiktokSendActionModel) v2_0);
                                                    if (!android.text.TextUtils.isEmpty(v2_15.getName())) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_1.element, v2_15.getName())) {
                                                        } else {
                                                            com.yunke.util.j.a("WechatSendSmallRoutineManager", "不一致");
                                                            v7.L$0 = 0;
                                                            v7.L$1 = 0;
                                                            v7.L$2 = 0;
                                                            v7.L$3 = 0;
                                                            v7.label = 6;
                                                            Object v1_6 = v6_3.checkWx(v5_1, v4_2, v7);
                                                            if (v1_6 != v3_2) {
                                                                return v1_6;
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "未找到name");
                                                        return "没找到id";
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return "没有微信信息";
                                            }
                                        } else {
                                            Object v1_10 = kotlinx.coroutines.Dispatchers.getMain();
                                            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4 v5_3 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4(v4_2, 0);
                                            v7.L$0 = 0;
                                            v7.L$1 = 0;
                                            v7.L$2 = 0;
                                            v7.L$3 = 0;
                                            v7.I$0 = v2_10;
                                            v7.label = 3;
                                            if (kotlinx.coroutines.BuildersKt.withContext(v1_10, v5_3, v7) != v3_2) {
                                                v1_12 = v2_10;
                                                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4 v5_4;
                                                if (v1_12 >= null) {
                                                    v5_4 = v1_12;
                                                } else {
                                                    v5_4 = 0;
                                                }
                                                v7.label = 4;
                                                v2_0 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v5_4, 0, v7, 2, 0);
                                                if (v2_0 != v3_2) {
                                                    if (((Boolean) v2_0).booleanValue()) {
                                                    } else {
                                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "未找到主界面");
                                                        return "未找到主界面";
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        }
                                    } else {
                                        return "";
                                    }
                                } else {
                                    return v3_2;
                                }
                            }
                        } else {
                            v5_15.element = v2_20.getThirdUserName();
                            v6_1 = v2_20;
                            v2_10 = v1_0;
                            v1_1 = v5_15;
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "未找到主界面");
                        return "未找到主界面";
                    }
                } else {
                    return v3_2;
                }
            case 1:
                v1_0 = v7.I$0;
                v4_2 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v7.L$2);
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$isXt$4 v5_8 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.L$1);
                boolean v6_8 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v5_9 = v2_0;
                v2_20 = v5_8;
                v8_9 = v6_8;
                break;
            case 2:
                v1_0 = v7.I$0;
                v4_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.L$3);
                v5_0 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v7.L$2);
                v6_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.L$1);
                v8_9 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                v1_12 = v7.I$0;
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 5:
                v1_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v7.L$3);
                v4_2 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v7.L$2);
                v5_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.L$1);
                v6_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v2_0);
                return v2_0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    public final Object removeCompletedTask(String p4, kotlin.coroutines.Continuation p5)
    {
        try {
            int v0_4 = kotlin.collections.CollectionsKt.toMutableList(this.getExistingTasks());
        } catch (kotlin.Unit v4_1) {
            kotlin.Unit v4_2 = v4_1.getMessage();
            int v0_1 = new StringBuilder();
            v0_1.append("删除任务失败: ");
            v0_1.append(v4_2);
            com.yunke.util.j.c("WechatSendSmallRoutineManager", v0_1.toString());
            return kotlin.Unit.INSTANCE;
        }
        if (!kotlin.collections.CollectionsKt.removeAll(v0_4, new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$removeCompletedTask$removed$1(p4))) {
            return kotlin.Unit.INSTANCE;
        } else {
            this.saveTasksToStorage(v0_4);
            int v0_3 = v0_4.size();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("已删除完成的任务: ");
            v1_2.append(p4);
            v1_2.append("，剩余任务数: ");
            v1_2.append(v0_3);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v1_2.toString());
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object removeCompletedTaskList(java.util.List p29, java.util.List p30, kotlin.coroutines.Continuation p31)
    {
        int v2_0;
        void v1_1;
        if (!(p31 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$removeCompletedTaskList$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$removeCompletedTaskList$1(this, p31);
        } else {
            v1_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$removeCompletedTaskList$1) p31);
            int v2_21 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$removeCompletedTaskList$1) p31).label;
            if ((v2_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$removeCompletedTaskList$1) p31).label = (v2_21 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v8_1;
        String v6_3;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v9_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v8_2;
        int v14_1;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v8_3;
        String v7_1;
        int v14_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v9_4;
        String v7_2;
        void v4_0;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v8_5;
        void v4_1;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v9_6;
        String v7_4;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v9_7;
        void v1_3;
        Object v0_32;
        int v14_7;
        int v14_8;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v8_11;
        String v7_9;
        String v7_10;
        String v7_11;
        Object v0_19;
        int v10_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v8_14;
        int v15_1;
        com.yunke.common.net.request.AutoReplySendMsgsBody v26_0;
        int v15_3;
        Object v0_4;
        String v6_1;
        String v13_0;
        int v15_5;
        String v6_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v9_1;
        int v17;
        Object v0_5 = v1_1.result;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        void v4_2 = v1_1.label;
        int v5_0 = "FRIEND_VERIFICATION";
        java.util.Iterator v11_0 = 1;
        int v12_0 = "WechatSendSmallRoutineManager";
        try {
            if (v4_2 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_5);
                if ((p29 != null) && (!p29.isEmpty())) {
                    v6_2 = v1_1;
                    v9_2 = v2_0;
                    v7_2 = p29.size();
                    v8_2 = 0;
                    v1_3 = p30;
                    v4_1 = kotlin.collections.CollectionsKt.toMutableList(v2_0.getExistingTasks());
                    v0_4 = p29;
                    if (v8_2 < v7_2) {
                        int v10_1 = ((com.yunke.common.net.entity.XcxSendTask) v0_4.get(v8_2));
                        if (!kotlin.collections.CollectionsKt.removeAll(v4_1, new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$removeCompletedTaskList$removed$1(v10_1))) {
                            v26_0 = v5_0;
                            v13_0 = v12_0;
                            int v5 = 5;
                            v17 = v11_0;
                            v8_2++;
                            v12_0 = v13_0;
                            v11_0 = v17;
                            v5_0 = v26_0;
                        } else {
                            int v2_7;
                            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v9_3 = v9_2.saveTasksToStorage(v4_1);
                            int v14_6 = v10_1.getTaskId();
                            int v15_4 = v10_1.getNetworkId();
                            v13_0 = v4_1.size();
                            java.util.Iterator v11_2 = new StringBuilder();
                            v11_2.append("已删除完成的任务: ");
                            v11_2.append(v14_6);
                            v11_2.append("，");
                            v11_2.append(v15_4);
                            v11_2.append("---剩余任务数: ");
                            v11_2.append(v13_0);
                            com.yunke.util.j.a(v12_0, v11_2.toString());
                            int v2_6 = v10_1.getSendPostModel();
                            if (v2_6 == 0) {
                                v2_7 = 0;
                            } else {
                                v2_7 = v2_6.getAppLocalityId();
                            }
                            v6_2.L$0 = v9_3;
                            v6_2.L$1 = v0_4;
                            v6_2.L$2 = v1_3;
                            v6_2.L$3 = v4_1;
                            v6_2.L$4 = v10_1;
                            v6_2.L$5 = v12_0;
                            v6_2.I$0 = v8_2;
                            v6_2.I$1 = v7_2;
                            v6_2.label = 1;
                            int v2_8 = v9_3.getTaskNetworkId(v2_7, v5_0, v6_2);
                            if (v2_8 != v3_0) {
                                v15_1 = v0_4;
                                v14_1 = v1_3;
                                v0_5 = v2_8;
                                v1_1 = v6_2;
                                v6_3 = v8_2;
                                v8_3 = v10_1;
                                v10_2 = v9_3;
                                v9_4 = v4_1;
                                v4_0 = v7_2;
                                v7_4 = v12_0;
                                int v2_10 = new StringBuilder();
                                v2_10.append("getId===");
                                v2_10.append(v0_5);
                                com.yunke.util.j.a(v7_4, v2_10.toString());
                                if (v8_3.getSendPostModel() != null) {
                                    Object v0_9;
                                    Object v0_8 = v8_3.getSendPostModel();
                                    if (v0_8 == null) {
                                        v0_9 = 0;
                                    } else {
                                        v0_9 = v0_8.getAppLocalityId();
                                    }
                                    if ((v0_9 != null) && (!v14_1.isEmpty())) {
                                        if (!android.text.TextUtils.isEmpty(v8_3.getNetworkId())) {
                                            v0_32 = v8_3.getNetworkId();
                                            v7_10 = v9_4;
                                            v9_6 = v15_1;
                                            v15_5 = v10_2;
                                            if (android.text.TextUtils.isEmpty(v0_32)) {
                                                v7_2 = v4_0;
                                                v4_1 = v7_10;
                                                v26_0 = v5_0;
                                                v8_2 = v6_3;
                                                v0_4 = v9_6;
                                                v13_0 = v12_0;
                                                v9_2 = v15_5;
                                                v5 = 5;
                                                v17 = 1;
                                                v6_2 = v1_1;
                                                v1_3 = v14_1;
                                            } else {
                                                int v10_9 = new java.util.ArrayList();
                                                java.util.Iterator v11_13 = v8_3.getSendPostModel();
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_13);
                                                v10_9.addAll(v11_13.getContents());
                                                v10_9.addAll(v14_1);
                                                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v8_12 = v8_3.getSendPostModel();
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v8_12);
                                                v8_12.setContents(v10_9);
                                                v8_12.setId(v0_32);
                                                int v10_11 = com.yunke.util.GsonUtils.a.d(v14_1);
                                                java.util.Iterator v11_16 = new StringBuilder();
                                                v11_16.append("sendList====");
                                                v11_16.append(v10_11);
                                                com.yunke.util.j.a(v12_0, v11_16.toString());
                                                int v10_14 = new StringBuilder();
                                                v10_14.append("getNetId====");
                                                v10_14.append(v0_32);
                                                com.yunke.util.j.a(v12_0, v10_14.toString());
                                                int v15_6 = v15_5.postHyyLogHistory(v8_12);
                                                v1_1.L$0 = v15_6;
                                                v1_1.L$1 = v9_6;
                                                v1_1.L$2 = v14_1;
                                                v1_1.L$3 = v7_10;
                                                v1_1.L$4 = 0;
                                                v1_1.L$5 = 0;
                                                v1_1.I$0 = v6_3;
                                                v1_1.I$1 = v4_0;
                                                v1_1.label = 3;
                                                v13_0 = v12_0;
                                                if (kotlinx.coroutines.DelayKt.delay(300, v1_1) != v3_0) {
                                                    v8_14 = v14_1;
                                                    v14_8 = v15_6;
                                                    v6_2 = v1_1;
                                                    v1_3 = v8_14;
                                                    v8_2 = v6_3;
                                                    v7_2 = v4_0;
                                                    v4_1 = v7_10;
                                                    v26_0 = v5_0;
                                                    v0_4 = v9_6;
                                                    v9_2 = v14_8;
                                                    v5 = 5;
                                                    v17 = 1;
                                                } else {
                                                    return v3_0;
                                                }
                                            }
                                        } else {
                                            Object v0_33 = v8_3.getSendPostModel();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_33);
                                            Object v0_34 = v0_33.getAppLocalityId();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_34);
                                            v1_1.L$0 = v10_2;
                                            v1_1.L$1 = v15_1;
                                            v1_1.L$2 = v14_1;
                                            v1_1.L$3 = v9_4;
                                            v1_1.L$4 = v8_3;
                                            v1_1.L$5 = 0;
                                            v1_1.I$0 = v6_3;
                                            v1_1.I$1 = v4_0;
                                            v1_1.label = 2;
                                            v0_5 = v10_2.getTaskNetworkId(v0_34, v5_0, v1_1);
                                            if (v0_5 != v3_0) {
                                                v7_11 = v8_3;
                                                v8_11 = v9_4;
                                                v9_7 = v14_1;
                                                v14_7 = v15_1;
                                                v15_5 = v10_2;
                                                v0_32 = ((String) v0_5);
                                                v8_3 = v7_11;
                                                v7_10 = v8_11;
                                                v14_1 = v9_7;
                                                v9_6 = v14_7;
                                            } else {
                                                return v3_0;
                                            }
                                        }
                                    }
                                }
                                v13_0 = v12_0;
                                if ((v8_3.getModel() == null) || ((v8_3.getPostModel() == null) || (v14_1.isEmpty()))) {
                                    v26_0 = v5_0;
                                    v5 = 5;
                                    v7_2 = v4_0;
                                    v8_2 = v6_3;
                                    v4_1 = v9_4;
                                    v9_2 = v10_2;
                                    v0_4 = v15_1;
                                } else {
                                    Object v0_15 = com.yunke.util.GsonUtils.a.d(v14_1);
                                    String v7_6 = new StringBuilder();
                                    v7_6.append("sendList2====");
                                    v7_6.append(v0_15);
                                    com.yunke.util.j.a(v13_0, v7_6.toString());
                                    if (!android.text.TextUtils.isEmpty(v8_3.getNetworkId())) {
                                        v0_19 = v8_3.getNetworkId();
                                        v14_2 = v6_3;
                                        v6_1 = v14_1;
                                        v7_1 = v15_1;
                                        v15_3 = v9_4;
                                        v9_1 = v10_2;
                                        if (!android.text.TextUtils.isEmpty(v0_19)) {
                                            int v10_6;
                                            int v10_5 = v8_3.getPostModel();
                                            if (v10_5 == 0) {
                                                v10_6 = 0;
                                            } else {
                                                v10_6 = v10_5.getMsgStatus();
                                            }
                                            if (v10_6 != 0) {
                                                if (!v10_6.isEmpty()) {
                                                    int v12_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v6_1, 10));
                                                    int v2_13 = v6_1.iterator();
                                                    while (v2_13.hasNext()) {
                                                        v12_3.add(((com.yunke.common.net.entity.ContentModel) v2_13.next()).getContent());
                                                    }
                                                    int v2_14 = kotlin.collections.CollectionsKt.toSet(v12_3);
                                                    java.util.Iterator v11_8 = v10_6.iterator();
                                                    int v12_4 = 0;
                                                    while (v11_8.hasNext()) {
                                                        com.yunke.common.net.request.AutoReplySendMsgsBody v26_1 = v5_0;
                                                        int v5_4 = ((com.yunke.common.net.request.AutoReplySendMsgsBody) v11_8.next());
                                                        int v30_2 = v8_3;
                                                        java.util.Iterator v16_3 = v11_8;
                                                        if ((v5_4.getType() != 11) || (!v2_14.contains(v5_4.getContent()))) {
                                                            v8_3 = v30_2;
                                                            v11_8 = v16_3;
                                                            v5_0 = v26_1;
                                                        } else {
                                                            v5_4.setStatus(1);
                                                            int v5_5 = v5_4.getContent();
                                                            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v8_10 = new StringBuilder();
                                                            v8_10.append("更新小程序发送状态成功: ");
                                                            v8_10.append(v5_5);
                                                            com.yunke.util.j.a(v13_0, v8_10.toString());
                                                            v8_3 = v30_2;
                                                            v11_8 = v16_3;
                                                            v5_0 = v26_1;
                                                            v12_4 = 1;
                                                        }
                                                    }
                                                    v26_0 = v5_0;
                                                    int v30_1 = v8_3;
                                                    if (v12_4 != 0) {
                                                        int v2_15 = v30_1.getPostModel();
                                                        if (v2_15 != 0) {
                                                            v2_15.setMsgStatus(v10_6);
                                                        } else {
                                                        }
                                                        int v2_16 = v30_1.getPostModel();
                                                        if (v2_16 != 0) {
                                                            v2_16.setAppLocalityId("");
                                                        } else {
                                                        }
                                                        int v2_17 = v30_1.getPostModel();
                                                        if (v2_17 != 0) {
                                                            v2_17.setId(v0_19);
                                                        } else {
                                                        }
                                                        com.yunke.util.j.a(v13_0, "已更新 postModel 的 sendMsgList");
                                                        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v19 = v30_1.getModel();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v19);
                                                        com.yunke.common.net.request.AutoReplyMatchingContentBody v21 = v30_1.getPostModel();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v21);
                                                        v1_1.L$0 = v9_1;
                                                        v1_1.L$1 = v7_1;
                                                        v1_1.L$2 = v6_1;
                                                        v1_1.L$3 = v15_3;
                                                        v1_1.L$4 = 0;
                                                        v1_1.L$5 = 0;
                                                        v1_1.I$0 = v14_2;
                                                        v1_1.I$1 = v4_0;
                                                        v1_1.label = 5;
                                                        void v23 = v1_1;
                                                        if (com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.o(com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.a, v19, "", v21, 0, v23, 8, 0) != v3_0) {
                                                            v8_1 = v9_1;
                                                            v1_1 = v23;
                                                            v6_2 = v1_1;
                                                            v1_3 = v6_1;
                                                            v0_4 = v7_1;
                                                            v9_2 = v8_1;
                                                            v8_2 = v14_2;
                                                            v17 = 1;
                                                            v7_2 = v4_0;
                                                            v4_1 = v15_3;
                                                        }
                                                    } else {
                                                        return kotlin.Unit.INSTANCE;
                                                    }
                                                } else {
                                                }
                                            }
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        Object v0_20 = v8_3.getPostModel();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_20);
                                        Object v0_21 = v0_20.getAppLocalityId();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_21);
                                        v1_1.L$0 = v10_2;
                                        v1_1.L$1 = v15_1;
                                        v1_1.L$2 = v14_1;
                                        v1_1.L$3 = v9_4;
                                        v1_1.L$4 = v8_3;
                                        v1_1.L$5 = 0;
                                        v1_1.I$0 = v6_3;
                                        v1_1.I$1 = v4_0;
                                        v1_1.label = 4;
                                        v0_5 = v10_2.getTaskNetworkId(v0_21, "AUTO_REPLY", v1_1);
                                        if (v0_5 != v3_0) {
                                            v7_9 = v8_3;
                                            v8_5 = v9_4;
                                            v9_1 = v10_2;
                                            v0_19 = ((String) v0_5);
                                            v14_2 = v6_3;
                                            v6_1 = v14_1;
                                            v8_3 = v7_9;
                                            v7_1 = v15_1;
                                            v15_3 = v8_5;
                                        } else {
                                            return v3_0;
                                        }
                                    }
                                }
                            } else {
                                return v3_0;
                            }
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v4_2 == 1) {
                    v4_0 = v1_1.I$1;
                    v6_3 = v1_1.I$0;
                    v7_4 = ((String) v1_1.L$5);
                    v8_3 = ((com.yunke.common.net.entity.XcxSendTask) v1_1.L$4);
                    v9_4 = ((java.util.List) v1_1.L$3);
                    v14_1 = ((java.util.List) v1_1.L$2);
                    v15_1 = ((java.util.List) v1_1.L$1);
                    v10_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v1_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                } else {
                    if (v4_2 == 2) {
                        v4_0 = v1_1.I$1;
                        v6_3 = v1_1.I$0;
                        v7_11 = ((com.yunke.common.net.entity.XcxSendTask) v1_1.L$4);
                        v8_11 = ((java.util.List) v1_1.L$3);
                        v9_7 = ((java.util.List) v1_1.L$2);
                        v14_7 = ((java.util.List) v1_1.L$1);
                        v15_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v1_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v0_5);
                    } else {
                        if (v4_2 == 3) {
                            v4_0 = v1_1.I$1;
                            v6_3 = v1_1.I$0;
                            v7_10 = ((java.util.List) v1_1.L$3);
                            v8_14 = ((java.util.List) v1_1.L$2);
                            v9_6 = ((java.util.List) v1_1.L$1);
                            v14_8 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v1_1.L$0);
                            kotlin.ResultKt.throwOnFailure(v0_5);
                            v13_0 = "WechatSendSmallRoutineManager";
                        } else {
                            if (v4_2 == 4) {
                                v4_0 = v1_1.I$1;
                                v6_3 = v1_1.I$0;
                                v7_9 = ((com.yunke.common.net.entity.XcxSendTask) v1_1.L$4);
                                v8_5 = ((java.util.List) v1_1.L$3);
                                v14_1 = ((java.util.List) v1_1.L$2);
                                v15_1 = ((java.util.List) v1_1.L$1);
                                v9_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v1_1.L$0);
                                kotlin.ResultKt.throwOnFailure(v0_5);
                                v13_0 = "WechatSendSmallRoutineManager";
                            } else {
                                if (v4_2 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    v4_0 = v1_1.I$1;
                                    v14_2 = v1_1.I$0;
                                    v15_3 = ((java.util.List) v1_1.L$3);
                                    v6_1 = ((java.util.List) v1_1.L$2);
                                    v7_1 = ((java.util.List) v1_1.L$1);
                                    v8_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v1_1.L$0);
                                    kotlin.ResultKt.throwOnFailure(v0_5);
                                    v26_0 = "FRIEND_VERIFICATION";
                                    v13_0 = "WechatSendSmallRoutineManager";
                                    v5 = 5;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Object v0_42) {
            v13_0 = v12_0;
            Object v0_43 = v0_42.getMessage();
            void v1_6 = new StringBuilder();
            v1_6.append("删除任务失败: ");
            v1_6.append(v0_43);
            com.yunke.util.j.c(v13_0, v1_6.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object saveXcxSendTask(String p21, java.util.List p22, com.yunke.common.net.entity.FriendVerificationTemplateModel p23, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p24, com.yunke.common.net.request.AutoReplyMatchingContentBody p25, com.yunke.repository.model.WechatSendMsgAllModel p26, com.yunke.common.net.entity.TaskEntity p27, int p28, String p29, kotlin.coroutines.Continuation p30)
    {
        com.yunke.common.net.entity.FriendVerificationTemplateModel v1 = this;
        void v2_0 = "WechatSendSmallRoutineManager";
        int v18 = 0;
        com.yunke.util.j.a("WechatSendSmallRoutineManager", "开始保存小程序发送任务");
        Exception v0_15 = p22.size();
        String v4_0 = new StringBuilder();
        v4_0.append("客户名称: ");
        v4_0.append(p21);
        v4_0.append(", 小程序数量: ");
        v4_0.append(v0_15);
        v4_0.append(", 微信实例: ");
        v4_0.append(p28);
        com.yunke.util.j.a("WechatSendSmallRoutineManager", v4_0.toString());
        if (!android.text.TextUtils.isEmpty(p21)) {
            String v13 = this.generateTaskId(p28, p21, p22);
            Exception v0_10 = new StringBuilder();
            v0_10.append("生成任务ID: ");
            v0_10.append(v13);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v0_10.toString());
            try {
                v1 = "WechatSendSmallRoutineManager";
            } catch (Exception v0_1) {
                v1 = p23;
                Exception v0_3 = v0_1.getMessage();
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append("保存小程序发送任务失败: ");
                v3_4.append(v0_3);
                com.yunke.util.j.c(v1, v3_4.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18);
            }
            void v2_2 = new com.yunke.common.net.entity.XcxSendTask(p21, p22, p23, p24, p25, p26, p27, p28, 0, v13, p29, 0, 2304, 0);
            Exception v0_14 = kotlin.collections.CollectionsKt.toMutableList(this.getExistingTasks());
            StringBuilder v3_5 = v0_14.iterator();
            String v4_4 = 0;
            while (v3_5.hasNext()) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.XcxSendTask) v3_5.next()).getTaskId(), v13)) {
                    v4_4++;
                } else {
                }
                if (v4_4 == -1) {
                    StringBuilder v3_7 = new StringBuilder();
                    v3_7.append("添加新任务: ");
                    v3_7.append(v13);
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", v3_7.toString());
                    v0_14.add(v2_2);
                } else {
                    StringBuilder v3_10 = new StringBuilder();
                    v3_10.append("任务已存在，更新任务: ");
                    v3_10.append(v13);
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", v3_10.toString());
                    v0_14.set(v4_4, v2_2);
                }
                try {
                    this.saveTasksToStorage(v0_14);
                    Exception v0_16 = v0_14.size();
                    StringBuilder v3_2 = new StringBuilder();
                    v3_2.append("小程序任务保存成功，当前总任务数: ");
                    v3_2.append(v0_16);
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", v3_2.toString());
                    v18 = 1;
                } catch (Exception v0_1) {
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18);
            }
            v4_4 = -1;
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object sendAllXcxSend(java.util.List p18, int p19, java.util.List p20, kotlin.coroutines.Continuation p21)
    {
        String v2_0;
        kotlin.Pair v1_1;
        if (!(p21 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$sendAllXcxSend$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$sendAllXcxSend$1(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$sendAllXcxSend$1) p21);
            String v2_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$sendAllXcxSend$1) p21).label;
            if ((v2_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$sendAllXcxSend$1) p21).label = (v2_10 - -2147483648);
                v2_0 = this;
            }
        }
        kotlin.Pair v1_2;
        String v2_7;
        boolean v14_5;
        java.util.Iterator v11_2;
        Object v15_1;
        int v7_0;
        int v5_0;
        int v12_2;
        int v12_3;
        java.util.ArrayList v8_1;
        java.util.ArrayList v8_2;
        Object v13_2;
        com.yunke.common.net.entity.ContentModel v10_2;
        Object v13_3;
        String v9_1;
        com.yunke.common.net.entity.ContentModel v10_3;
        String v9_2;
        int v4_0;
        String v0_3;
        boolean v14_1;
        int v4_2;
        String v0_8 = v1_1.result;
        int v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v1_1.label;
        int v7_1 = 1;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_8);
            if ((!p18.isEmpty()) && (!p20.isEmpty())) {
                String v0_18 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p20, 10));
                int v4_5 = p20.iterator();
                while (v4_5.hasNext()) {
                    v0_18.add(((com.yunke.common.net.entity.XcxSendTask) v4_5.next()).getCustomerName());
                }
                v9_1 = 0;
                v13_2 = v2_0;
                v10_2 = new java.util.ArrayList();
                v11_2 = p18.iterator();
                v12_2 = 0;
                v5_0 = v1_1;
                v8_1 = new java.util.ArrayList();
                v1_2 = p19;
                v4_0 = v0_18;
                v0_3 = p18;
                if (!v11_2.hasNext()) {
                    String v0_5 = new StringBuilder();
                    v0_5.append("批量发送完成，成功: ");
                    v0_5.append(v12_2);
                    v0_5.append(", 失败: ");
                    v0_5.append(v9_1);
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", v0_5.toString());
                    String v0_7 = "";
                    if ((v9_1 != null) && (v12_2 == 0)) {
                        v0_7 = "全部发送失败";
                    }
                    return new kotlin.Pair(v0_7, v8_1);
                } else {
                    boolean v14_4 = ((com.yunke.common.net.entity.ContentModel) v11_2.next());
                    Object v15_3 = ((v12_2 + v9_1) + v7_1);
                    int v7_2 = v0_3.size();
                    String v2_3 = new StringBuilder();
                    int v16 = v3_0;
                    v2_3.append("发送第 ");
                    v2_3.append(v15_3);
                    v2_3.append("/");
                    v2_3.append(v7_2);
                    v2_3.append(" 个小程序");
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", v2_3.toString());
                    String v2_5 = v14_4.getContent();
                    v5_0.L$0 = v13_2;
                    v5_0.L$1 = v0_3;
                    v5_0.L$2 = v4_0;
                    v5_0.L$3 = v8_1;
                    v5_0.L$4 = v10_2;
                    v5_0.L$5 = v11_2;
                    v5_0.L$6 = v14_4;
                    v5_0.I$0 = v1_2;
                    v5_0.I$1 = v12_2;
                    v5_0.I$2 = v9_1;
                    v5_0.label = 1;
                    String v2_6 = v13_2.inputSmallRoutineToFilePage(v2_5, v1_2, v4_0, v5_0);
                    v7_0 = v16;
                    if (v2_6 != v7_0) {
                        v2_7 = v0_3;
                        v0_8 = v2_6;
                        v15_1 = v13_2;
                        v13_3 = v8_1;
                        v8_2 = v12_2;
                        v12_3 = v10_2;
                        v10_3 = v14_4;
                        v14_5 = v4_0;
                        v4_2 = v9_1;
                        v9_2 = v1_2;
                        v1_1 = v5_0;
                        String v0_9 = ((String) v0_8);
                        if (!android.text.TextUtils.isEmpty(v0_9)) {
                            v4_2++;
                            v12_3.add(v10_3.getContent());
                            int v5_4 = v10_3.getContent();
                            com.yunke.common.net.entity.ContentModel v10_5 = new StringBuilder();
                            v10_5.append("小程序发送失败: ");
                            v10_5.append(v5_4);
                            v10_5.append(", 错误: ");
                            v10_5.append(v0_9);
                            com.yunke.util.j.a("WechatSendSmallRoutineManager", v10_5.toString());
                        } else {
                            v8_2++;
                            v13_3.add(v10_3);
                            String v0_11 = v10_3.getContent();
                            int v5_6 = new StringBuilder();
                            v5_6.append("小程序发送成功: ");
                            v5_6.append(v0_11);
                            com.yunke.util.j.a("WechatSendSmallRoutineManager", v5_6.toString());
                        }
                        v1_1.L$0 = v15_1;
                        v1_1.L$1 = v2_7;
                        v1_1.L$2 = v14_5;
                        v1_1.L$3 = v13_3;
                        v1_1.L$4 = v12_3;
                        v1_1.L$5 = v11_2;
                        v1_1.L$6 = 0;
                        v1_1.I$0 = v9_2;
                        v1_1.I$1 = v8_2;
                        v1_1.I$2 = v4_2;
                        v1_1.label = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v7_0) {
                            v5_0 = v1_1;
                            v1_2 = v9_2;
                            v9_1 = v4_2;
                            v4_0 = v14_5;
                            v14_1 = v2_7;
                            v10_2 = v12_3;
                            v12_2 = v8_2;
                            v8_1 = v13_3;
                            v13_2 = v15_1;
                            v3_0 = v7_0;
                            v0_3 = v14_1;
                            v7_1 = 1;
                        }
                    }
                }
            } else {
                com.yunke.util.j.a("WechatSendSmallRoutineManager", "没有需要发送的小程序");
                return new kotlin.Pair("没有需要发送的小程序", kotlin.collections.CollectionsKt.emptyList());
            }
        } else {
            if (v4_1 == 1) {
                v4_2 = v1_1.I$2;
                v8_2 = v1_1.I$1;
                v9_2 = v1_1.I$0;
                v10_3 = ((com.yunke.common.net.entity.ContentModel) v1_1.L$6);
                v11_2 = ((java.util.Iterator) v1_1.L$5);
                v12_3 = ((java.util.List) v1_1.L$4);
                v13_3 = ((java.util.List) v1_1.L$3);
                v14_5 = ((java.util.List) v1_1.L$2);
                Object v15_6 = ((java.util.List) v1_1.L$1);
                int v5_16 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v1_1.L$0);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v7_0 = v3_0;
                v2_7 = v15_6;
                v15_1 = v5_16;
            } else {
                if (v4_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    int v4_9 = v1_1.I$2;
                    java.util.ArrayList v8_0 = v1_1.I$1;
                    String v9_0 = v1_1.I$0;
                    com.yunke.common.net.entity.ContentModel v10_1 = ((java.util.Iterator) v1_1.L$5);
                    java.util.Iterator v11_1 = ((java.util.List) v1_1.L$4);
                    int v12_1 = ((java.util.List) v1_1.L$3);
                    Object v13_1 = ((java.util.List) v1_1.L$2);
                    v14_1 = ((java.util.List) v1_1.L$1);
                    v15_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v1_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_8);
                    v12_2 = v8_0;
                    v8_1 = v12_1;
                    v11_2 = v10_1;
                    v10_2 = v11_1;
                    v7_0 = v3_0;
                    v5_0 = v1_1;
                    v1_2 = v9_0;
                    v9_1 = v4_9;
                    v4_0 = v13_1;
                }
            }
        }
        return v7_0;
    }

    public final Object shareSmallRoutine(java.util.List p20, com.yunke.rpa.uni.UiObject p21, float p22, com.yunke.rpa.uni.UiObject p23, kotlin.coroutines.Continuation p24)
    {
        StringBuilder v3_1;
        int v1_0 = p20;
        if (!(p24 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$shareSmallRoutine$1)) {
            v3_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$shareSmallRoutine$1(this, p24);
        } else {
            v3_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$shareSmallRoutine$1) p24);
            Object v4_30 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$shareSmallRoutine$1) p24).label;
            if ((v4_30 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$shareSmallRoutine$1) p24).label = (v4_30 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$shareSmallRoutine$1 v7 = v3_1;
        int v5_5;
        Object v4_22;
        Object v10_8;
        int v5_6;
        int v6_0;
        double v11_1;
        int v1_10;
        int v6_1;
        int v6_37;
        Object v4_8;
        int v6_3;
        int v8_0;
        int v6_5;
        Object v4_11;
        int v15_4;
        int v8_2;
        Object v4_13;
        int v1_17;
        int v6_8;
        int v8_4;
        int v5_16;
        int v2_0;
        int v6_27;
        Object v10_1;
        int v1_1;
        int v1_20;
        int v1_2;
        int v9_1;
        int v2_2;
        Object v4_18;
        int v6_30;
        Object v4_19;
        int v6_31;
        Object v4_1;
        int v9_4;
        Object v4_20;
        Object v10_6;
        int v1_6;
        Object v4_3;
        int v2_1 = v7.result;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                int v2_4 = new StringBuilder();
                v2_4.append("开始分享小程序给: ");
                v2_4.append(p20);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", v2_4.toString());
                v7.L$0 = this;
                v7.L$1 = p20;
                v2_2 = p21;
                v7.L$2 = p21;
                v4_8 = p23;
                v7.L$3 = p23;
                v6_8 = p22;
                v7.F$0 = p22;
                v7.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                    v9_4 = this;
                    v7.L$0 = v9_4;
                    v7.L$1 = v1_0;
                    v7.L$2 = v2_2;
                    v7.L$3 = v4_8;
                    v7.F$0 = v6_8;
                    v7.label = 2;
                    int v8_11 = v9_4.clickYxView(v7);
                    if (v8_11 != v3_2) {
                        v11_1 = v1_0;
                        v10_6 = v4_8;
                        v4_3 = v6_8;
                        v6_5 = v2_2;
                        v2_1 = v8_11;
                        if (((Boolean) v2_1).booleanValue()) {
                            v2_0 = "WechatSendSmallRoutineManager";
                            v4_11 = v9_4;
                            v1_6 = v11_1;
                            int v5_4 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v("更多").w0(1);
                            v7.L$0 = v4_11;
                            v7.L$1 = v1_6;
                            v15_4 = 0;
                            v7.L$2 = 0;
                            v7.L$3 = 0;
                            v7.label = 8;
                            v5_5 = v5_4.l0(5000, v7);
                            if (v5_5 != v3_2) {
                                Object v10_7 = v4_11;
                                Object v4_16 = ((com.yunke.rpa.uni.UiObject) v5_5);
                                if (v4_16 == null) {
                                    v5_6 = v10_7;
                                    v6_27 = v15_4;
                                    v4_19 = v1_6;
                                    if (v6_27 != 0) {
                                        v1_10 = v4_19;
                                        v4_22 = v5_6;
                                        int v5_15 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("转发给朋友").w0(1);
                                        v7.L$0 = v4_22;
                                        v7.L$1 = v1_10;
                                        v7.L$2 = v15_4;
                                        v7.label = 14;
                                        v5_16 = v5_15.l0(5000, v7);
                                        if (v5_16 != v3_2) {
                                            v10_8 = v4_22;
                                            Object v4_24 = ((com.yunke.rpa.uni.UiObject) v5_16);
                                            if (v4_24 == null) {
                                                v6_37 = v15_4;
                                                if (v6_37 != 0) {
                                                    v7.L$0 = v15_4;
                                                    v7.L$1 = v15_4;
                                                    v7.label = 17;
                                                    int v1_23 = v10_8.findFriend(v1_10, v7);
                                                    if (v1_23 != v3_2) {
                                                        return v1_23;
                                                    } else {
                                                    }
                                                } else {
                                                    com.yunke.util.j.a(v2_0, "没找到转发给朋友选项");
                                                    return "没找到转发给朋友";
                                                }
                                            } else {
                                                com.yunke.util.j.a(v2_0, "找到转发给朋友，点击");
                                                v7.L$0 = v10_8;
                                                v7.L$1 = v1_10;
                                                v7.label = 15;
                                                if (com.yunke.rpa.uni.UiObject.B(v4_24, 0, 0, v7, 3, 0) != v3_2) {
                                                    v4_13 = v10_8;
                                                    v7.L$0 = v4_13;
                                                    v7.L$1 = v1_10;
                                                    v7.label = 16;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                        v6_37 = kotlin.Unit.INSTANCE;
                                                        v10_8 = v4_13;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.a(v2_0, "第一次未找到更多按钮，尝试关闭对话框后重试");
                                        v7.L$0 = v5_6;
                                        v7.L$1 = v4_19;
                                        v7.L$2 = v5_6;
                                        v7.label = 11;
                                        if (v5_6.closedDialog(v7) != v3_2) {
                                            v1_17 = v5_6;
                                            v7.L$0 = v5_6;
                                            v7.L$1 = v4_19;
                                            v7.L$2 = v1_17;
                                            v7.label = 12;
                                            v6_30 = v1_17.getMoreView(v7);
                                            if (v6_30 != v3_2) {
                                                v6_31 = ((String) v6_30);
                                                if (android.text.TextUtils.isEmpty(v6_31)) {
                                                    if ((v6_31 == 0) || (android.text.TextUtils.isEmpty(v6_31))) {
                                                    } else {
                                                        return v6_31;
                                                    }
                                                } else {
                                                    v7.L$0 = v5_6;
                                                    v7.L$1 = v4_19;
                                                    v7.L$2 = v15_4;
                                                    v7.label = 13;
                                                    int v1_19 = v1_17.getMoreView(v7);
                                                    if (v1_19 != v3_2) {
                                                        v4_20 = v1_19;
                                                        v1_20 = v4_19;
                                                        v6_31 = ((String) v4_20);
                                                        v4_19 = v1_20;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.a(v2_0, "找到更多按钮，点击");
                                    v7.L$0 = v10_7;
                                    v7.L$1 = v1_6;
                                    v7.label = 9;
                                    if (com.yunke.rpa.uni.UiObject.B(v4_16, 0, 0, v7, 3, 0) != v3_2) {
                                        v4_18 = v10_7;
                                        v7.L$0 = v4_18;
                                        v7.L$1 = v1_6;
                                        v7.label = 10;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                            v6_27 = kotlin.Unit.INSTANCE;
                                            v5_6 = v4_18;
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            v1_2 = (v6_5.l().bottom - v6_5.l().top);
                            v2_0 = "WechatSendSmallRoutineManager";
                            double v12_2 = (((double) (v6_5.l().top + (v1_2 / 2))) + (((double) v1_2) * 4591870180066957722));
                            int v8_12 = ((int) v4_3);
                            int v14_2 = ((int) v12_2);
                            v7.L$0 = v9_4;
                            v7.L$1 = v11_1;
                            v7.L$2 = v10_6;
                            v7.L$3 = 0;
                            v7.F$0 = v4_3;
                            v7.I$0 = v1_2;
                            v7.D$0 = v12_2;
                            v7.label = 3;
                            if (com.yunke.rpa.api.By.a.P(v8_12, v14_2, v7) != v3_2) {
                                v6_3 = v9_4;
                                v8_4 = v12_2;
                                double v12_4 = new StringBuilder();
                                v12_4.append("找到已存在的小程序链接，直接点击1");
                                v12_4.append(v4_3);
                                v12_4.append("---");
                                v12_4.append(v8_4);
                                com.yunke.util.j.a(v2_0, v12_4.toString());
                                v7.L$0 = v6_3;
                                v7.L$1 = v11_1;
                                v7.L$2 = v10_6;
                                v7.F$0 = v4_3;
                                v7.I$0 = v1_2;
                                v7.label = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                    v8_2 = v10_6;
                                    v9_1 = v11_1;
                                    v10_1 = v6_3;
                                    v7.L$0 = v10_1;
                                    v7.L$1 = v9_1;
                                    v7.L$2 = v8_2;
                                    v7.F$0 = v4_3;
                                    v7.I$0 = v1_2;
                                    v7.label = 5;
                                    v6_1 = v10_1.clickYxView(v7);
                                    if (v6_1 != v3_2) {
                                        if (((Boolean) v6_1).booleanValue()) {
                                            v1_6 = v9_1;
                                            v4_11 = v10_1;
                                        } else {
                                            double v11_3 = (((double) v8_2.l().top) + (((double) v1_2) * 4604750475001237340));
                                            int v6_17 = ((int) v4_3);
                                            int v8_16 = ((int) v11_3);
                                            v7.L$0 = v10_1;
                                            v7.L$1 = v9_1;
                                            v7.L$2 = 0;
                                            v7.F$0 = v4_3;
                                            v7.D$0 = v11_3;
                                            v7.label = 6;
                                            if (com.yunke.rpa.api.By.a.P(v6_17, v8_16, v7) != v3_2) {
                                                v1_1 = v4_3;
                                                v4_1 = v9_1;
                                                v8_0 = v11_3;
                                                int v6_19 = new StringBuilder();
                                                v6_19.append("找到已存在的小程序链接，直接点击2");
                                                v6_19.append(v1_1);
                                                v6_19.append("---");
                                                v6_19.append(v8_0);
                                                com.yunke.util.j.a(v2_0, v6_19.toString());
                                                v7.L$0 = v10_1;
                                                v7.L$1 = v4_1;
                                                v7.F$0 = v1_1;
                                                v7.D$0 = v8_0;
                                                v7.label = 7;
                                                v6_0 = v10_1.clickYxView(v7);
                                                if (v6_0 != v3_2) {
                                                    if (((Boolean) v6_0).booleanValue()) {
                                                        v1_6 = v4_1;
                                                    } else {
                                                        StringBuilder v3_6 = new StringBuilder();
                                                        v3_6.append("找不到允许按钮3");
                                                        v3_6.append(v1_1);
                                                        v3_6.append("---");
                                                        v3_6.append(v8_0);
                                                        com.yunke.util.j.a(v2_0, v3_6.toString());
                                                        return "没找到允许按钮";
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                int v1_4 = v7.F$0;
                v4_8 = ((com.yunke.rpa.uni.UiObject) v7.L$3);
                int v6_7 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                int v8_8 = ((java.util.List) v7.L$1);
                v9_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_2 = v6_7;
                v6_8 = v1_4;
                v1_0 = v8_8;
                break;
            case 2:
                int v1_3 = v7.F$0;
                Object v4_6 = ((com.yunke.rpa.uni.UiObject) v7.L$3);
                v6_5 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                int v8_6 = ((java.util.List) v7.L$1);
                v9_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_6 = v4_6;
                v11_1 = v8_6;
                v4_3 = v1_3;
                break;
            case 3:
                v8_4 = v7.D$0;
                v1_2 = v7.I$0;
                v4_3 = v7.F$0;
                v10_6 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                v11_1 = ((java.util.List) v7.L$1);
                v6_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = "WechatSendSmallRoutineManager";
                break;
            case 4:
                v1_2 = v7.I$0;
                v4_3 = v7.F$0;
                v8_2 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                v9_1 = ((java.util.List) v7.L$1);
                v10_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = "WechatSendSmallRoutineManager";
                break;
            case 5:
                v1_2 = v7.I$0;
                v4_3 = v7.F$0;
                v8_2 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                v9_1 = ((java.util.List) v7.L$1);
                v10_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v6_1 = v2_1;
                v2_0 = "WechatSendSmallRoutineManager";
                break;
            case 6:
                v8_0 = v7.D$0;
                v1_1 = v7.F$0;
                v4_1 = ((java.util.List) v7.L$1);
                v10_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = "WechatSendSmallRoutineManager";
                break;
            case 7:
                v8_0 = v7.D$0;
                v1_1 = v7.F$0;
                v4_1 = ((java.util.List) v7.L$1);
                v10_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v6_0 = v2_1;
                v2_0 = "WechatSendSmallRoutineManager";
                break;
            case 8:
                v1_6 = ((java.util.List) v7.L$1);
                v4_11 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v5_5 = v2_1;
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 9:
                v1_6 = ((java.util.List) v7.L$1);
                v4_18 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 10:
                v1_6 = ((java.util.List) v7.L$1);
                v4_18 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 11:
                v1_17 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$2);
                v4_19 = ((java.util.List) v7.L$1);
                v5_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 12:
                v1_17 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$2);
                v4_19 = ((java.util.List) v7.L$1);
                v5_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v6_30 = v2_1;
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 13:
                v1_20 = ((java.util.List) v7.L$1);
                Object v4_28 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v5_6 = v4_28;
                v4_20 = v2_1;
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 14:
                v1_10 = ((java.util.List) v7.L$1);
                v4_22 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v5_16 = v2_1;
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 15:
                v1_10 = ((java.util.List) v7.L$1);
                v4_13 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 16:
                v1_10 = ((java.util.List) v7.L$1);
                v4_13 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = "WechatSendSmallRoutineManager";
                v15_4 = 0;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final void updateTaskNetworkId(String p24, String p25, String p26)
    {
        Exception v0_0 = p24;
        int v1_1 = p26;
        String v2_4 = "WechatSendSmallRoutineManager";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "networkId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "entityType");
        if (!android.text.TextUtils.isEmpty(p24)) {
            if (!android.text.TextUtils.isEmpty(p25)) {
                int v3_6 = kotlin.collections.CollectionsKt.toMutableList(this.getExistingTasks());
                String v4_1 = v3_6.size();
                int v5_0 = 0;
                int v6_0 = 0;
                while (v5_0 < v4_1) {
                    try {
                        int v19;
                        int v1_0;
                        StringBuilder v11_0;
                        Exception v0_1;
                        String v2_3;
                        int v7_1 = ((com.yunke.common.net.entity.XcxSendTask) v3_6.get(v5_0));
                        boolean v8_0 = v1_1.hashCode();
                        String v9_0 = 0;
                    } catch (Exception v0_2) {
                        v11_0 = v2_4;
                        Exception v0_3 = v0_2.getMessage();
                        String v2_6 = new StringBuilder();
                        v2_6.append("更新任务networkId失败: ");
                        v2_6.append(v0_3);
                        com.yunke.util.j.c(v11_0, v2_6.toString());
                    }
                    if (!v8_0) {
                        if (v1_1.equals("")) {
                            boolean v8_5 = v7_1.getSendPostModel();
                            if (v8_5) {
                                v9_0 = v8_5.getAppLocalityId();
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_0, v0_0)) {
                                v11_0 = v2_4;
                                v0_1 = v3_6;
                                v19 = v4_1;
                                v2_3 = v1_1;
                                v1_0 = v5_0;
                            } else {
                                String v2_7 = v7_1;
                                v19 = v4_1;
                                StringBuilder v22 = v2_4;
                                v1_0 = v5_0;
                                v0_1 = v3_6;
                                try {
                                    v0_1.set(v1_0, com.yunke.common.net.entity.XcxSendTask.copy$default(v2_7, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p25, 2047, 0));
                                    String v2_0 = v2_7.getTaskId();
                                    int v3_2 = new StringBuilder();
                                    v3_2.append("已更新任务 ");
                                    v3_2.append(v2_0);
                                    v3_2.append(" 的networkId为 ");
                                    v3_2.append(p25);
                                    v3_2.append("，实体类型: ");
                                    v2_3 = p26;
                                    v3_2.append(p26);
                                    v11_0 = v22;
                                    try {
                                        com.yunke.util.j.a(v11_0, v3_2.toString());
                                        v6_0 = 1;
                                    } catch (Exception v0_2) {
                                    }
                                } catch (Exception v0_2) {
                                    v11_0 = v22;
                                }
                            }
                        } else {
                        }
                    } else {
                        if (v8_0 == 337271324) {
                            if (v1_1.equals("FRIEND_VERIFICATION")) {
                            }
                        } else {
                            if (v8_0 == 1359877178) {
                                if (v1_1.equals("AUTO_REPLY")) {
                                    boolean v8_9 = v7_1.getPostModel();
                                    if (v8_9) {
                                        v9_0 = v8_9.getAppLocalityId();
                                    }
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_0, v0_0)) {
                                    } else {
                                    }
                                } else {
                                }
                            }
                        }
                    }
                    v5_0 = (v1_0 + 1);
                    v3_6 = v0_1;
                    v1_1 = v2_3;
                    v2_4 = v11_0;
                    v4_1 = v19;
                    v0_0 = p24;
                }
                v11_0 = v2_4;
                if (v6_0 == 0) {
                } else {
                    try {
                        this.saveTasksToStorage(v3_6);
                        com.yunke.util.j.a(v11_0, "已保存更新后的任务列表");
                        return;
                    } catch (Exception v0_2) {
                    }
                }
            } else {
            }
        }
        return;
    }
}
