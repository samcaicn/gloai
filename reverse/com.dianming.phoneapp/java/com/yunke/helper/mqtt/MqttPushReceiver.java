package com.yunke.helper.mqtt;
public final class MqttPushReceiver {
    public static final com.yunke.helper.mqtt.MqttPushReceiver a;
    private static int b;
    private static java.util.List c;
    private static final java.util.Map d;
    private static long e;
    public static final int f;

    static MqttPushReceiver()
    {
        com.yunke.helper.mqtt.MqttPushReceiver.a = new com.yunke.helper.mqtt.MqttPushReceiver();
        com.yunke.helper.mqtt.MqttPushReceiver.c = new java.util.ArrayList();
        com.yunke.helper.mqtt.MqttPushReceiver.d = kotlin.collections.MapsKt.mutableMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("newTask", new java.util.ArrayList()), kotlin.TuplesKt.to("taskDelete", new java.util.ArrayList()), kotlin.TuplesKt.to("taskExpire", new java.util.ArrayList()), kotlin.TuplesKt.to("taskStop", new java.util.ArrayList())}));
        com.yunke.helper.mqtt.MqttPushReceiver.f = 8;
        return;
    }

    private MqttPushReceiver()
    {
        return;
    }

    static synthetic void A(com.yunke.helper.mqtt.MqttPushReceiver p0, android.content.Context p1, String p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = Integer.valueOf(-1);
        }
        p0.z(p1, p2, p3);
        return;
    }

    private final void C(String p9)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("----准备开始执行---message--");
        v0_1.append(p9);
        com.yunke.util.j.c("startSendMoney", v0_1.toString());
        try {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.mqtt.MqttPushReceiver$e(p9, 0), 3, 0);
            return;
        } catch (StringBuilder v0_3) {
            String v9_2 = v0_3.getMessage();
            StringBuilder v0_5 = new StringBuilder();
            v0_5.append("----异常---");
            v0_5.append(v9_2);
            v0_5.append("---");
            com.yunke.util.j.c("startSendMoney", v0_5.toString());
            return;
        }
    }

    public static synthetic void E(com.yunke.helper.mqtt.MqttPushReceiver p0, String p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        p0.D(p1, p2, p3);
        return;
    }

    private final boolean b(String p7, String p8)
    {
        com.yunke.helper.mqtt.MqttPushReceiver v0_0 = com.yunke.helper.mqtt.MqttPushReceiver.d;
        int v1_1 = v0_0.get(p7);
        if (v1_1 == 0) {
            v1_1 = new java.util.ArrayList();
            v0_0.put(p7, v1_1);
        }
        int v1_3 = ((java.util.List) v1_1);
        if (!v1_3.contains(p8)) {
            v1_3.add(p8);
            com.yunke.helper.mqtt.MqttPushReceiver.g(this, p7, 0, 0, 6, 0);
            return 0;
        } else {
            return 1;
        }
    }

    private final void c()
    {
        java.util.Iterator v0_2 = com.yunke.helper.mqtt.MqttPushReceiver.d.keySet().iterator();
        while (v0_2.hasNext()) {
            com.yunke.helper.mqtt.MqttPushReceiver.g(com.yunke.helper.mqtt.MqttPushReceiver.a, ((String) v0_2.next()), 0, 0, 6, 0);
        }
        return;
    }

    private final void d(java.util.List p2, int p3, int p4, String p5)
    {
        if (p2.size() > p3) {
            String v3_4 = kotlin.collections.CollectionsKt.takeLast(p2, p4);
            p2.clear();
            p2.addAll(v3_4);
            String v2_3 = new StringBuilder();
            v2_3.append("清理");
            v2_3.append(p5);
            v2_3.append("列表，保留最近");
            v2_3.append(p4);
            v2_3.append("条消息");
            com.yunke.util.j.a("MqttPushReceiver", v2_3.toString());
        }
        return;
    }

    static synthetic void e(com.yunke.helper.mqtt.MqttPushReceiver p0, java.util.List p1, int p2, int p3, String p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 500;
        }
        if ((p5 & 4) != 0) {
            p3 = 200;
        }
        p0.d(p1, p2, p3, p4);
        return;
    }

    private final void f(String p3, int p4, int p5)
    {
        String v0_3 = ((java.util.List) com.yunke.helper.mqtt.MqttPushReceiver.d.get(p3));
        if ((v0_3 != null) && (v0_3.size() > p4)) {
            String v4_4 = kotlin.collections.CollectionsKt.takeLast(v0_3, p5);
            v0_3.clear();
            v0_3.addAll(v4_4);
            String v4_2 = new StringBuilder();
            v4_2.append("清理");
            v4_2.append(p3);
            v4_2.append("列表，保留最近");
            v4_2.append(p5);
            v4_2.append("条数据");
            com.yunke.util.j.a("MqttPushReceiver", v4_2.toString());
        }
        return;
    }

    static synthetic void g(com.yunke.helper.mqtt.MqttPushReceiver p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 500;
        }
        if ((p4 & 4) != 0) {
            p3 = 200;
        }
        p0.f(p1, p2, p3);
        return;
    }

    private final void h(android.content.Context p35, String p36)
    {
        kotlin.Unit v0_1;
        com.yunke.util.j.c("MqttHelper", "handleAggregateChatMessage--message");
        kotlin.Unit v0_7 = com.yunke.util.GsonUtils.a;
        int v2_3 = ((com.yunke.helper.entity.AggregateChatAllEntity) v0_7.a(p36, com.yunke.helper.entity.AggregateChatAllEntity));
        if (v2_3 == 0) {
            v0_1 = 0;
        } else {
            kotlin.Unit v0_3 = v0_7.d(v2_3);
            com.yunke.repository.db.table.AggregateChatModel v3_1 = new StringBuilder();
            v3_1.append("AggregateChatAllEntity--");
            v3_1.append(v0_3);
            com.yunke.util.j.c("MqttHelper", v3_1.toString());
            kotlin.Unit v0_6 = com.yunke.helper.mqtt.AggregateChatManager.d.b(p35);
            com.yunke.repository.db.table.AggregateChatModel v3_4 = new com.yunke.repository.db.table.AggregateChatModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
            String v1_5 = com.yunke.login.l0.C().userId;
            if (v1_5 == null) {
                v1_5 = "";
            }
            v3_4.setUserId(v1_5);
            v3_4.setId(v2_3.getId());
            v3_4.setPushType("message_aggregate_chat");
            v3_4.setFriendType(v2_3.getFriendType());
            v3_4.setWechatType(v2_3.getWechatType());
            String v1_1 = 1;
            v3_4.setOnlyAuto(1);
            v3_4.setMsgContentList(v2_3.getMsgContentList());
            v3_4.setCusWxId(v2_3.getReceiverWechatId());
            v3_4.setCusWxAlias(v2_3.getFriendWechatNumber());
            v3_4.setCusPhone(v2_3.getPhoneInfo());
            v3_4.setCusRemark(v2_3.getRemarkInfo());
            v3_4.setCusNickName(v2_3.getNickName());
            v3_4.setUserWxId(v2_3.getSenderWechatId());
            v3_4.setUserWxAlias(v2_3.getWechatNumber());
            v3_4.setSend(0);
            if (v2_3.getMainType() != 2) {
                v1_1 = 0;
            }
            v3_4.setIndex(v1_1);
            v0_6.j(v3_4);
            v0_1 = kotlin.Unit.INSTANCE;
        }
        if (v0_1 == null) {
            com.yunke.util.j.c("handleAggregateChatMessage", "mqtt解析异常---handleAggregateChatMessage---");
        }
        return;
    }

    private final void i(String p9)
    {
        com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity v9_2 = ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) new com.google.gson.Gson().fromJson(p9, new com.yunke.helper.mqtt.MqttPushReceiver$handleAiLastMessageMessage$entity$1().getType()));
        if (v9_2 != null) {
            if (v9_2.getText().length() != 0) {
                int v0_5 = com.yunke.helper.script.Script.a.o();
                kotlinx.coroutines.CoroutineScope v2_1 = new StringBuilder();
                v2_1.append("handleAiWhatsAppPrivateSendMessage--111");
                v2_1.append(v0_5);
                v2_1.append("---");
                v2_1.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                com.yunke.util.j.c("辅助回复", v2_1.toString());
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getDefaultScope(), 0, 0, new com.yunke.helper.mqtt.MqttPushReceiver$a(v9_2, 0), 3, 0);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private final void j(android.content.Context p6, String p7)
    {
        String v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("--handleAiReply--000");
        com.yunke.helper.entity.AiReplyEntity v1_6 = com.blankj.utilcode.util.n0.w(p7, "text");
        if ((v1_6 != null) && (v1_6.length() != 0)) {
            com.yunke.helper.entity.AiReplyEntity v1_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v1_6, new com.yunke.helper.mqtt.MqttPushReceiver$handleAiReply$entityList$1().getType()));
            if ((v1_2 != null) && (!v1_2.isEmpty())) {
                com.yunke.util.j.d("--handleAiReply--111");
                com.yunke.helper.entity.AiReplyEntity v1_4 = ((com.yunke.helper.entity.AiReplyEntity) v1_2.get(0));
                com.yunke.util.j.d("--handleAiReply--222");
                if (v1_4.getAnswer_type() == 1) {
                    android.service.notification.StatusBarNotification v7_1 = com.blankj.utilcode.util.n0.w(p7, "id");
                    com.yunke.helper.ui.notificationAuto.NotificationHelper v2_8 = v1_4.getAnswer();
                    String v3_5 = new StringBuilder();
                    v3_5.append("---handleAiReply---ids:");
                    v3_5.append(v7_1);
                    v3_5.append("---answer:");
                    v3_5.append(v2_8);
                    com.yunke.util.j.d(v3_5.toString());
                    if ((v7_1 == null) || ((v7_1.length() == 0) || (v1_4.getAnswer().length() <= 0))) {
                        com.yunke.util.j.d("ids.isNullOrEmpty()  || entity.answer.isNullOrEmpty");
                        return;
                    } else {
                        String v6_1;
                        com.yunke.util.j.d("---当前对象正常，准备去查找id--");
                        com.yunke.helper.ui.notificationAuto.NotificationHelper v2_14 = com.yunke.helper.ui.notificationAuto.NotificationHelper.a;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "ids");
                        android.service.notification.StatusBarNotification v7_2 = v2_14.a(v7_1);
                        if (v7_2 == null) {
                            v6_1 = 0;
                        } else {
                            v0_0.c("--handleAiReply--333");
                            v2_14.g(p6, v7_2, v1_4.getAnswer());
                            v6_1 = kotlin.Unit.INSTANCE;
                        }
                        if (v6_1 == null) {
                            com.yunke.util.j.d("---当前Id不存在，不去回复--");
                        }
                    }
                }
                return;
            }
            return;
        } else {
            com.yunke.util.j.d("---handleAiReply---text is null");
            return;
        }
    }

    private final void k(String p10)
    {
        com.yunke.util.j.c("MqttPushReceiver", "-----handleGptChattingAnalysis---");
        String v0_10 = com.hjq.window.n.w("fl_gpt_chatting_grt_content");
        com.yunke.util.j.c("MqttPushReceiver", "-----handleGptChattingAnalysis---1111");
        if ((v0_10 == null) || (!v0_10.B())) {
            com.yunke.util.j.c("MqttPushReceiver", "当前关闭了悬浮窗");
            String v0_3 = com.blankj.utilcode.util.a.P();
            if (v0_3 != null) {
                StringBuilder v3_1 = v0_3.getClass().getName();
                String v4_1 = new StringBuilder();
                v4_1.append("---当前开启的悬浮是：");
                v4_1.append(v3_1);
                com.yunke.util.j.c("MqttPushReceiver", v4_1.toString());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_3.getClass(), com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity)) {
                    com.yunke.util.j.c("MqttPushReceiver", "---当前展示正常，查看ID是否正常---");
                    String v0_8 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.h;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8.a(), p10)) {
                        String v0_9 = v0_8.a();
                        StringBuilder v3_7 = new StringBuilder();
                        v3_7.append("----id不一样，不去刷新--activity--");
                        v3_7.append(v0_9);
                        com.yunke.util.j.c("MqttPushReceiver", v3_7.toString());
                    } else {
                        com.yunke.util.j.c("MqttPushReceiver", "数据正常，刷新数据");
                        v0_8.c();
                        return;
                    }
                }
            }
            com.yunke.helper.ui.FloatWindowUtils.Q().W(1);
            com.yunke.helper.ui.windows.Windows.n0(com.yunke.helper.ui.windows.Windows.a, p10, 0, 2, 0);
            return;
        } else {
            com.yunke.util.j.c("MqttPushReceiver", "当前还在等待，关闭后直接跳转详情界面");
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.mqtt.MqttPushReceiver$b(p10, 0), 3, 0);
            return;
        }
    }

    private final void l(android.content.Context p2, String p3, String p4)
    {
        com.yunke.util.j.d("---狼王sop任务---");
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.repository.db.table.TaskQueueModel v0_6 = new com.yunke.repository.db.table.TaskQueueModel();
            v0_6.setTaskKey(p4);
            v0_6.setTaskType(p3);
            com.yunke.repository.db.AppDB$Companion v3_2 = com.yunke.login.l0.C().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getNotNullAPPUser().getUserId()");
            v0_6.setUserId(v3_2);
            com.yunke.repository.db.AppDB.Companion.get(p2).getTaskQueueDao().taskQueueInsert(v0_6);
            com.yunke.util.j.d("---当前有任务执行，放弃本次---");
            return;
        } else {
            String v2_5;
            com.yunke.util.j.d("---当前没有执行，准备执行");
            com.yunke.helper.task.TaskId.get().mTaskKey = p4;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("13", p3)) {
                v2_5 = com.yunke.helper.task.m4.g5(com.blankj.utilcode.util.a.x(p2));
            } else {
                v2_5 = com.yunke.helper.task.m4.i5(com.blankj.utilcode.util.a.x(p2));
            }
            if (v2_5 == null) {
                com.yunke.util.j.d("--执行失败---");
                return;
            } else {
                com.yunke.util.j.d("--执行成功---");
                return;
            }
        }
    }

    private final void m(android.content.Context p6, String p7)
    {
        android.content.Intent v0_1 = com.blankj.utilcode.util.n0.w(p7, "taskType");
        com.google.gson.Gson v7_1 = com.blankj.utilcode.util.n0.w(p7, "taskKey");
        if (!android.text.TextUtils.isEmpty(v7_1)) {
            int v3_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "taskKey");
            com.yunke.helper.ui.task.TaskDataUtils.a.k(v3_0, v7_1);
            com.yunke.util.TaskAutoManager.a.e(v7_1, 1);
        }
        if ((!kotlin.jvm.internal.Intrinsics.areEqual("12", v0_1)) || (android.text.TextUtils.isEmpty(v7_1))) {
            if (!android.text.TextUtils.isEmpty(v7_1)) {
                android.content.Intent v0_6 = new android.content.Intent(p6, com.yunke.helper.service.BackgroundRefreshService);
                v0_6.putExtra("configType", 2);
                v0_6.putExtra("taskKey", v7_1);
                p6.startService(v0_6);
            }
        } else {
            String v6_2 = com.yunke.common.utils.b0.h("key_auto_wework_send_friend", "");
            if (!android.text.TextUtils.isEmpty(v6_2)) {
                String v6_4 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v6_2, new com.yunke.helper.mqtt.MqttPushReceiver$handleTaskExpire$taskEntityList$1().getType()));
                if (v6_4 != null) {
                    kotlin.collections.CollectionsKt.removeAll(v6_4, new com.yunke.helper.mqtt.MqttPushReceiver$c(v7_1));
                    com.yunke.common.utils.b0.s("key_auto_wework_send_friend", new com.google.gson.Gson().toJson(v6_4));
                    return;
                }
            }
        }
        return;
    }

    private final void n(android.content.Context p13, String p14)
    {
        int v4_1 = com.blankj.utilcode.util.n0.w(p14, "taskType");
        try {
            int v2_7 = com.blankj.utilcode.util.n0.w(p14, "executeType");
        } catch (Exception) {
            v2_7 = "";
        }
        int v5_0 = com.blankj.utilcode.util.n0.w(p14, "taskKey");
        String v6_1 = com.blankj.utilcode.util.n0.w(p14, "taskTypeQ");
        String v7_1 = com.blankj.utilcode.util.n0.w(p14, "isCondition");
        Class v14_1 = com.blankj.utilcode.util.n0.w(p14, "text");
        String v10_2 = new StringBuilder();
        v10_2.append("wx_task_push     taskType:  ");
        v10_2.append(v4_1);
        v10_2.append("  executeType:  ");
        v10_2.append(v2_7);
        v10_2.append(" taskName=");
        v10_2.append(v14_1);
        com.yunke.util.j.c("MqttHelper", v10_2.toString());
        if (((android.text.TextUtils.isEmpty(v2_7)) || ((!kotlin.jvm.internal.Intrinsics.areEqual("12", v4_1)) && (!kotlin.jvm.internal.Intrinsics.areEqual("3", v4_1)))) || (!kotlin.jvm.internal.Intrinsics.areEqual("1", v2_7))) {
            if ((kotlin.jvm.internal.Intrinsics.areEqual("13", v4_1)) || (kotlin.jvm.internal.Intrinsics.areEqual("14", v4_1))) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "taskType");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "taskKey");
                this.l(p13, v4_1, v5_0);
            }
        } else {
            int v2_9 = new StringBuilder();
            v2_9.append("狼王自动执行任务来了： 去执行任务  ");
            v2_9.append(v5_0);
            com.yunke.util.j.c("MqttHelper", v2_9.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "taskKey");
            com.yunke.helper.ui.task.TaskDataUtils.a.d(v5_0);
            com.yunke.util.j.c("MqttHelper", "不往下执行去获取新任务什么的了------");
        }
        String v8_1;
        com.yunke.util.j.c("MqttHelper", "普通非狼王推送------，去插入数据库");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "taskTypeQ");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "isCondition");
        int v1_3 = com.yunke.login.l0.C().userId;
        if (v1_3 != 0) {
            v8_1 = v1_3;
        } else {
            v8_1 = "";
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_1, "taskName");
        com.yunke.util.TaskAutoManager.a.j(p13, v4_1, v5_0, v6_1, v7_1, v8_1, v14_1);
        p13.startService(new android.content.Intent(p13, com.yunke.helper.service.BackgroundRefreshService));
        com.yunke.helper.autoTask.MessageReplyUtil.a.o();
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.mqtt.MqttPushReceiver$d(0), 3, 0);
        return;
    }

    private final void o(String p5, boolean p6)
    {
        String v5_2 = ((com.yunke.common.net.entity.XhsSmartEntity) com.yunke.util.GsonUtils.a.a(p5, com.yunke.common.net.entity.XhsSmartEntity));
        if (v5_2 != null) {
            v5_2.setRegenerate(Boolean.valueOf(p6));
            if ((com.yunke.helper.task.TaskId.get().mCurrentId < 0) && (!com.yunke.helper.script.Script.a.v())) {
                com.yunke.helper.ui.windows.Windows v6_5 = com.blankj.utilcode.util.a.P();
                if (v6_5 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "getTopActivity()");
                    Class v1_3 = v5_2.getClass().getName();
                    String v2_1 = new StringBuilder();
                    v2_1.append("---当前TOP是：");
                    v2_1.append(v1_3);
                    com.yunke.util.j.c("MqttPushReceiver", v2_1.toString());
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v6_5.getClass(), com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity)) {
                        com.jeremyliao.liveeventbus.LiveEventBus.get("task_details_ai_result").post(v5_2);
                        return;
                    }
                }
                if (!android.text.TextUtils.isEmpty(v5_2.getTaskKey())) {
                    String v5_3 = v5_2.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "it.taskKey");
                    com.yunke.helper.ui.windows.Windows.a.m0(v5_3, Boolean.TRUE);
                    return;
                }
            } else {
                if (!android.text.TextUtils.isEmpty(v5_2.getTaskKey())) {
                    String v5_4 = v5_2.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "it.taskKey");
                    com.yunke.helper.ui.windows.Windows.a.m0(v5_4, Boolean.TRUE);
                }
            }
        }
        return;
    }

    private final boolean p(String p2, boolean p3)
    {
        if (p3 != null) {
            switch (p2.hashCode()) {
                case -1901016888:
                    if (p2.equals("inviteRed")) {
                        return 1;
                    } else {
                    }
                case -1816285702:
                    if (p2.equals("message_reply_kuaishou")) {
                        return 1;
                    } else {
                    }
                case -1413100249:
                    if (p2.equals("message_reply_tiktok")) {
                        return 1;
                    } else {
                    }
                case -1331157165:
                    if (p2.equals("message_reply_wechat")) {
                        return 1;
                    } else {
                    }
                case -1159509614:
                    if (p2.equals("wxz_wx_video_interact")) {
                        return 1;
                    } else {
                    }
                case -1019892097:
                    if (p2.equals("message_reply_whatsapp")) {
                        return 1;
                    } else {
                    }
                case -538411658:
                    if (p2.equals("message_reply_tiktok_international")) {
                        return 1;
                    } else {
                    }
                case -332761416:
                    if (p2.equals("message_reply_ajkm")) {
                        return 1;
                    } else {
                    }
                case -287806858:
                    if (p2.equals("message_reply_xhs")) {
                        return 1;
                    } else {
                    }
                case -162298535:
                    if (p2.equals("wxz_tiktok_video_interact")) {
                        return 1;
                    } else {
                    }
                case 542096349:
                    if (p2.equals("wxz_chat_analysis")) {
                        return 1;
                    } else {
                    }
                case 960547027:
                    if (p2.equals("message_reply_qw")) {
                        return 1;
                    } else {
                    }
                case 1965069455:
                    if (p2.equals("message_reply_wechat_video")) {
                        return 1;
                    } else {
                    }
                case 1977449319:
                    if (p2.equals("generate_auxiliary_reply")) {
                        return 1;
                    } else {
                    }
                case 2120423932:
                    if (!p2.equals("wxz_xhs_video_interact")) {
                    } else {
                        return 1;
                    }
                default:
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final void q(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            String v2_1 = com.blankj.utilcode.util.n0.w(p2, "config");
            if (v2_1 != null) {
                com.yunke.common.utils.b0.s("KEY_PLATFORMS_MORE_SEND_GET_SETTING", v2_1);
                return;
            }
        }
        return;
    }

    private final void r(String p33, Boolean p34)
    {
        int v1_4 = com.blankj.utilcode.util.n0.w(p33, "text");
        if (v1_4 != 0) {
            String v8 = com.blankj.utilcode.util.n0.w(p33, "msgId");
            if (v8 != null) {
                com.yunke.helper.service.VideoSendServiceUtil v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v1_4, new com.yunke.helper.mqtt.MqttPushReceiver$saveTiktokVideoComment$list$1().getType()));
                if ((v0_3 != null) && (!v0_3.isEmpty())) {
                    int v1_3 = com.yunke.util.GsonUtils.a.d(v0_3);
                    com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v2_4 = new StringBuilder();
                    v2_4.append("saveTiktokVideoComment====");
                    v2_4.append(v1_3);
                    com.yunke.util.j.a("抖音评论互动ws推送", v2_4.toString());
                    int v1_7 = com.yunke.login.l0.C().userId;
                    if (v1_7 == 0) {
                        v1_7 = "";
                    }
                    String v5 = v1_7;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "list");
                    int v1_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
                    com.yunke.helper.service.VideoSendServiceUtil v0_4 = v0_3.iterator();
                    while (v0_4.hasNext()) {
                        com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v2_15 = ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) v0_4.next());
                        v1_10.add(new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(0, v5, v2_15.getId(), v2_15.getTaskKey(), v8, 0, 0, 0, 0, v2_15.getVideoName(), v2_15.getThirdUserId(), v2_15.getThirdUserNickName(), v2_15.getThirdFriendId(), v2_15.getThirdFriendNickName(), v2_15.getComment(), v2_15.getPrivateReply(), v2_15.getCommentReply(), v2_15.isLike(), v2_15.isFollow(), v2_15.getOneClickLeadStatus(), v2_15.getBusinessToolStatus(), v2_15.getBusinessToolName(), 0, 0, 0, 0, 62915041, 0));
                    }
                    com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao v2_10 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "mContext");
                    com.yunke.repository.db.AppDB.Companion.get(v2_10).getTiktokVideoCommentAggregateChatDao().aggregateChatInsertAll(v1_10);
                    com.yunke.helper.service.VideoSendServiceUtil v0_8 = v1_10.iterator();
                    while (v0_8.hasNext()) {
                        int v1_15 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v0_8.next());
                        android.app.Application v4_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                        com.yunke.repository.db.AppDB.Companion.get(v4_1).getTiktokVideoCommentMessageReplyDao().delete(v1_15.getId(), v5);
                    }
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(p34, Boolean.TRUE)) && (!com.yunke.helper.autoTask.MessageReplyUtil.a.o())) {
                        com.yunke.helper.service.VideoSendServiceUtil.a.a(1);
                    }
                }
            }
        }
        return;
    }

    static synthetic void s(com.yunke.helper.mqtt.MqttPushReceiver p0, String p1, Boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        p0.r(p1, p2);
        return;
    }

    private final void t(String p30, Boolean p31)
    {
        int v1_4 = com.blankj.utilcode.util.n0.w(p30, "text");
        if (v1_4 != 0) {
            String v8 = com.blankj.utilcode.util.n0.w(p30, "msgId");
            if (v8 != null) {
                com.yunke.helper.service.VideoSendServiceUtil v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v1_4, new com.yunke.helper.mqtt.MqttPushReceiver$saveWechatVideoComment$list$1().getType()));
                if ((v0_3 != null) && (!v0_3.isEmpty())) {
                    int v1_3 = com.yunke.util.GsonUtils.a.d(v0_3);
                    com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao v2_4 = new StringBuilder();
                    v2_4.append("saveWechatVideoComment====");
                    v2_4.append(v1_3);
                    com.yunke.util.j.a("视频号互动ws推送", v2_4.toString());
                    int v1_7 = com.yunke.login.l0.C().userId;
                    if (v1_7 == 0) {
                        v1_7 = "";
                    }
                    String v5 = v1_7;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "list");
                    int v1_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
                    com.yunke.helper.service.VideoSendServiceUtil v0_4 = v0_3.iterator();
                    while (v0_4.hasNext()) {
                        com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao v2_15 = ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) v0_4.next());
                        v1_10.add(new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(0, v5, v2_15.getId(), v2_15.getTaskKey(), v8, 0, 0, 0, 0, v2_15.getVideoName(), v2_15.getThirdUserId(), v2_15.getThirdUserNickName(), v2_15.getThirdFriendId(), v2_15.getThirdFriendNickName(), v2_15.getComment(), v2_15.getPrivateReply(), v2_15.getCommentReply(), v2_15.isLike(), v2_15.isFollow(), 0, 0, 0, 0, 7864801, 0));
                    }
                    com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao v2_10 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "mContext");
                    com.yunke.repository.db.AppDB.Companion.get(v2_10).getWechatVideoCommentAggregateChatDao().aggregateChatInsertAll(v1_10);
                    com.yunke.helper.service.VideoSendServiceUtil v0_8 = v1_10.iterator();
                    while (v0_8.hasNext()) {
                        int v1_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_8.next());
                        android.app.Application v4_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                        com.yunke.repository.db.AppDB.Companion.get(v4_1).getWechatVideoCommentMessageReplyDao().delete(v1_15.getId(), v5);
                    }
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(p31, Boolean.TRUE)) && (!com.yunke.helper.autoTask.MessageReplyUtil.a.o())) {
                        com.yunke.helper.service.VideoSendServiceUtil.a.a(1);
                    }
                }
            }
        }
        return;
    }

    static synthetic void u(com.yunke.helper.mqtt.MqttPushReceiver p0, String p1, Boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        p0.t(p1, p2);
        return;
    }

    private final void v(String p37, Boolean p38)
    {
        int v1_4 = com.blankj.utilcode.util.n0.w(p37, "text");
        if (v1_4 != 0) {
            String v8 = com.blankj.utilcode.util.n0.w(p37, "msgId");
            if (v8 != null) {
                com.yunke.helper.service.VideoSendServiceUtil v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v1_4, new com.yunke.helper.mqtt.MqttPushReceiver$saveXhsVideoComment$list$1().getType()));
                if ((v0_3 != null) && (!v0_3.isEmpty())) {
                    int v1_3 = com.yunke.util.GsonUtils.a.d(v0_3);
                    com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao v2_4 = new StringBuilder();
                    v2_4.append("saveXhsVideoComment====");
                    v2_4.append(v1_3);
                    com.yunke.util.j.a("小红书评论互动ws推送", v2_4.toString());
                    int v1_7 = com.yunke.login.l0.C().userId;
                    if (v1_7 == 0) {
                        v1_7 = "";
                    }
                    String v5 = v1_7;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "list");
                    int v1_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
                    com.yunke.helper.service.VideoSendServiceUtil v0_4 = v0_3.iterator();
                    while (v0_4.hasNext()) {
                        com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao v2_15 = ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) v0_4.next());
                        com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v3_0 = v2_15.getVideoOwnerNickName();
                        if (v3_0.length() == 0) {
                            v3_0 = v2_15.getThirdUserNickName();
                        }
                        v1_10.add(new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(0, v5, v2_15.getId(), v2_15.getTaskKey(), v8, 0, 0, 0, 0, v2_15.getVideoName(), v2_15.getThirdUserId(), v3_0, v2_15.getThirdFriendId(), v2_15.getThirdFriendNickName(), v2_15.getComment(), v2_15.getPrivateReply(), v2_15.getCommentReply(), v2_15.isLike(), v2_15.isFollow(), 0, 0, 0, 0, 0, 0, 0, 0, v2_15.getReplyCommentPmEnabled(), v2_15.getReplyCommentPmType(), v2_15.getReplyCommentPmContent(), 133693921, 0));
                    }
                    com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao v2_10 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "mContext");
                    com.yunke.repository.db.AppDB.Companion.get(v2_10).getXhsVideoCommentAggregateChatDao().aggregateChatInsertAll(v1_10);
                    com.yunke.helper.service.VideoSendServiceUtil v0_8 = v1_10.iterator();
                    while (v0_8.hasNext()) {
                        int v1_15 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v0_8.next());
                        android.app.Application v4_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                        com.yunke.repository.db.AppDB.Companion.get(v4_1).getXhsVideoCommentMessageReplyDao().delete(v1_15.getId(), v5);
                    }
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(p38, Boolean.TRUE)) && (!com.yunke.helper.autoTask.MessageReplyUtil.a.o())) {
                        com.yunke.helper.service.VideoSendServiceUtil.a.a(1);
                    }
                }
            }
        }
        return;
    }

    static synthetic void w(com.yunke.helper.mqtt.MqttPushReceiver p0, String p1, Boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        p0.v(p1, p2);
        return;
    }

    private final void x(String p5, String p6)
    {
        if ((System.currentTimeMillis() - com.yunke.helper.mqtt.MqttPushReceiver.e) >= 10000) {
            android.app.Application v5_2;
            com.yunke.helper.mqtt.MqttPushReceiver.e = System.currentTimeMillis();
            com.yunke.util.j.c("AutoOpenAiManagerService", "---open----");
            android.content.Intent v1_2 = new android.content.Intent();
            String v2_1 = "";
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "0")) {
                v5_2 = "";
            } else {
                v5_2 = "update";
            }
            v1_2.putExtra("type", v5_2);
            if (kotlin.jvm.internal.Intrinsics.areEqual(p6, "1")) {
                v2_1 = "closed";
            }
            v1_2.putExtra("closedType", v2_1);
            v1_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.AutoOpenAiManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_2);
            return;
        } else {
            com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "数智员工开启、关闭过于频繁，请稍后再试");
            return;
        }
    }

    private final void y(android.content.Context p3, String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.putExtra("type", p4);
        v0_1.setClass(p3, com.yunke.helper.service.BackgroundService);
        p3.startService(v0_1);
        return;
    }

    private final void z(android.content.Context p3, String p4, Integer p5)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.putExtra("type", p4);
        v0_1.putExtra("functionType", p5);
        v0_1.setClass(p3, com.yunke.helper.service.BackgroundService);
        p3.startService(v0_1);
        return;
    }

    public final void B(android.content.Context p8, android.content.Intent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "intent");
        android.app.PendingIntent v9_1 = android.app.PendingIntent.getActivity(p8, kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 1000), kotlin.random.Random.Default), p9, 201326592);
        android.app.AlarmManager v8_1 = p8.getSystemService("alarm");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_1, "null cannot be cast to non-null type android.app.AlarmManager");
        ((android.app.AlarmManager) v8_1).set(0, (System.currentTimeMillis() + ((long) 1000)), v9_1);
        return;
    }

    public final void D(String p25, String p26, boolean p27)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "pushType");
        int v2_48 = new StringBuilder();
        v2_48.append("MqttPushReceiver---");
        v2_48.append(p25);
        v2_48.append("------");
        v2_48.append(p27);
        com.yunke.util.j.c("AutoOpenAiManagerService", v2_48.toString());
        if (!this.p(p25, p27)) {
            int v2_14 = new StringBuilder();
            v2_14.append("MqttPushReceiver开始任务-----");
            v2_14.append(p27);
            com.yunke.util.j.c("AutoOpenAiManagerService", v2_14.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual("szyg_update", p25)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("wxz_xhs_smart_push", p25)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("wxz_update_auto_reply", p25)) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual("wxz_func_config_update", p25)) {
                            if ((p26 != null) && (p26.length() != 0)) {
                                if (!com.yunke.helper.mqtt.MqttPushReceiver.c.contains(p26)) {
                                    int v2_1;
                                    int v2_7;
                                    com.yunke.helper.mqtt.MqttPushReceiver.c.add(p26);
                                    com.yunke.helper.mqtt.MqttPushReceiver.e(this, com.yunke.helper.mqtt.MqttPushReceiver.c, 0, 0, "消息", 6, 0);
                                    android.app.Notification v0_103 = new android.content.Intent();
                                    v0_103.setFlags(268435456);
                                    android.app.NotificationManager v1_41 = com.yunke.helper.UiApp.mContext;
                                    switch (p25.hashCode()) {
                                        case -2118993920:
                                            v2_1 = p26;
                                            if (p25.equals("ai_task_wx_circle_of_friends_config")) {
                                                com.yunke.helper.mqtt.AiTaskQueueManager.a.l(v2_1);
                                            } else {
                                                return;
                                            }
                                        case -2088739350:
                                            if (p25.equals("wxz_update_company_frequency")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                this.y(v1_41, p25);
                                                return;
                                            }
                                            return;
                                        case -1908718437:
                                            if (p25.equals("wxz_func_setting")) {
                                                android.app.Notification v0_89 = com.blankj.utilcode.util.n0.k(p26, "type");
                                                if (v0_89 < 2) {
                                                    com.yunke.util.LogUtils.a.c("----当前类型不去处理");
                                                } else {
                                                    android.app.NotificationManager v1_27 = com.blankj.utilcode.util.n0.w(p26, "data");
                                                    if (v1_27 != null) {
                                                        android.app.NotificationManager v1_29 = ((java.util.List) new com.google.gson.Gson().fromJson(v1_27, new com.yunke.helper.mqtt.MqttPushReceiver$taskTypeReceiver$1$1().getType()));
                                                        if (v1_29 != null) {
                                                            String v3_40 = v1_29.size();
                                                            int v4_25 = new StringBuilder();
                                                            v4_25.append("------wxz_func_setting---");
                                                            v4_25.append(v3_40);
                                                            v4_25.append("-----type:");
                                                            v4_25.append(v0_89);
                                                            com.yunke.util.LogUtils.a.c(v4_25.toString());
                                                            if (v0_89 == 2) {
                                                                com.yunke.common.utils.b0.s("key_windown_main_menu", new com.google.gson.Gson().toJson(v1_29));
                                                            } else {
                                                                if (v0_89 == 3) {
                                                                    com.yunke.common.utils.b0.s("key_windown_chat_menu", new com.google.gson.Gson().toJson(v1_29));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        case -1901016888:
                                            if (p25.equals("inviteRed")) {
                                                this.C(p26);
                                                return;
                                            }
                                            return;
                                        case -1816285702:
                                            if (p25.equals("message_reply_kuaishou")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                com.yunke.helper.autoTask.MessageReplyUtil.h(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_kuaishou", 0, 8, 0);
                                                return;
                                            }
                                            return;
                                        case -1514934801:
                                            v2_7 = p26;
                                            if (p25.equals("wx_task_del")) {
                                                int v4_17 = com.blankj.utilcode.util.n0.w(p26, "taskKey");
                                                if ((v4_17 != 0) && (v4_17.length() != 0)) {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_17, "taskKey");
                                                    if (!this.b("taskDelete", v4_17)) {
                                                        int v18_1;
                                                        int v5_13 = new android.content.Intent(v1_41, com.yunke.helper.service.BackgroundRefreshService);
                                                        v5_13.putExtra("configType", 2);
                                                        v5_13.putExtra("taskKey", v4_17);
                                                        v1_41.startService(v5_13);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                        String v3_24 = com.yunke.login.l0.C().userId;
                                                        if (v3_24 != null) {
                                                            v18_1 = v3_24;
                                                        } else {
                                                            v18_1 = "";
                                                        }
                                                        com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, v1_41, v18_1, v4_17, "MQTT", 0, 16, 0);
                                                        com.yunke.helper.appwidget.glance.push.WidgetPushBridge.INSTANCE.onTaskChanged();
                                                        com.yunke.util.j.c("MqttHelper", "---当前是任务类型的，显示通知---");
                                                        String v3_28 = com.blankj.utilcode.util.n0.w(v2_7, "text");
                                                        int v4_19 = com.blankj.utilcode.util.n0.w(v2_7, "title");
                                                        int v2_36 = com.blankj.utilcode.util.n0.w(v2_7, "taskKey");
                                                        if (android.text.TextUtils.isEmpty(v2_36)) {
                                                            v0_103.setClass(v1_41, com.yunke.helper.ui.newMain.NewMainActivity);
                                                            v0_103.putExtra("pushType", 1);
                                                        } else {
                                                            v0_103.setClass(v1_41, com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity);
                                                            v0_103.putExtra("task_key", v2_36);
                                                        }
                                                        int v2_38 = com.yunke.util.LogUtils.a;
                                                        int v5_18 = com.yunke.common.i.d().getUserId();
                                                        String v7_2 = new StringBuilder();
                                                        v7_2.append("----准备展示---text");
                                                        v7_2.append(v3_28);
                                                        v7_2.append("---LoginUpdateInstance.getUser().userId");
                                                        v7_2.append(v5_18);
                                                        v2_38.c(v7_2.toString());
                                                        if ((!android.text.TextUtils.isEmpty(v3_28)) && (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId()))) {
                                                            v2_38.c("----准备展示---111");
                                                            android.app.Notification v0_75 = android.app.PendingIntent.getActivity(v1_41, com.yunke.helper.mqtt.MqttPushReceiver.b, v0_103, 201326592);
                                                            int v5_27 = v1_41.getSystemService("notification");
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_27, "null cannot be cast to non-null type android.app.NotificationManager");
                                                            int v5_28 = ((android.app.NotificationManager) v5_27);
                                                            if (v5_28.getNotificationChannel("notify") == null) {
                                                                android.app.NotificationChannel v8_5 = new android.app.NotificationChannel("notify", "默认通知", 3);
                                                                v8_5.setDescription("通用通知");
                                                                v8_5.enableLights(1);
                                                                v8_5.enableVibration(1);
                                                                v5_28.createNotificationChannel(v8_5);
                                                            }
                                                            android.app.Notification v0_79 = new androidx.core.app.NotificationCompat$Builder(v1_41, "notify").setAutoCancel(1).setTicker("").setContentTitle(v4_19).setSmallIcon(2131232379).setContentText(v3_28).setContentIntent(v0_75).setDefaults(1).setWhen(System.currentTimeMillis()).build();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_79, "Builder(mContext, channe…                 .build()");
                                                            android.app.NotificationManager v1_22 = v1_41.getSystemService("notification");
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_22, "null cannot be cast to non-null type android.app.NotificationManager");
                                                            android.app.NotificationManager v1_23 = ((android.app.NotificationManager) v1_22);
                                                            String v3_34 = com.blankj.utilcode.util.h.l();
                                                            int v4_22 = com.yunke.helper.mqtt.MqttPushReceiver.b;
                                                            com.yunke.helper.mqtt.MqttPushReceiver.b = (v4_22 + 1);
                                                            v1_23.notify(v3_34, v4_22, v0_79);
                                                        }
                                                        v2_38.c("----准备展示---222");
                                                        return;
                                                    } else {
                                                        com.yunke.util.j.c("MqttHelper", "taskDelete---当前key已经操作");
                                                        return;
                                                    }
                                                }
                                            }
                                        case -1413100249:
                                            if (p25.equals("message_reply_tiktok")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                com.yunke.helper.autoTask.MessageReplyUtil.h(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_tiktok", 0, 8, 0);
                                                return;
                                            }
                                            return;
                                        case -1331157165:
                                            if (p25.equals("message_reply_wechat")) {
                                                if (com.yunke.common.utils.b0.b("key_motorola", 0)) {
                                                    android.app.Notification v0_66 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a;
                                                    if (v0_66.E()) {
                                                        com.yunke.util.j.d("----message_reply_wechat---111");
                                                        if (v0_66.D()) {
                                                            com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a.e(p26, "message_reply_wechat");
                                                            return;
                                                        } else {
                                                            com.yunke.util.j.d("当前未开启快速收发或者微信平台");
                                                            return;
                                                        }
                                                    }
                                                }
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                com.yunke.helper.autoTask.MessageReplyUtil.h(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_wechat", 0, 8, 0);
                                                return;
                                            }
                                            return;
                                        case -1265369440:
                                            if (p25.equals("wxz_auto_reply")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                this.j(v1_41, p26);
                                                return;
                                            }
                                            return;
                                        case -1159509614:
                                            if (p25.equals("wxz_wx_video_interact")) {
                                                com.yunke.helper.mqtt.MqttPushReceiver.u(this, p26, 0, 2, 0);
                                                return;
                                            }
                                            return;
                                        case -1019892097:
                                            if (p25.equals("message_reply_whatsapp")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                com.yunke.helper.autoTask.MessageReplyUtil.j(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_whatsapp", 0, 8, 0);
                                                return;
                                            }
                                            return;
                                        case -829306181:
                                            v2_1 = p26;
                                            if (p25.equals("ai_task_douyin_customer_config")) {
                                            }
                                            break;
                                        case -588715134:
                                            if (p25.equals("wxz_update_quick_msg_config")) {
                                                this.q(p26);
                                                return;
                                            }
                                            return;
                                        case -538411658:
                                            if (p25.equals("message_reply_tiktok_international")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                com.yunke.helper.autoTask.MessageReplyUtil.h(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_tiktok_international", 0, 8, 0);
                                                return;
                                            }
                                            return;
                                        case -497735841:
                                            p25.equals("TIKTOK_TYPE");
                                            return;
                                        case -332761416:
                                            if (p25.equals("message_reply_ajkm")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                com.yunke.helper.autoTask.MessageReplyUtil.d(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_ajkm", 0, 8, 0);
                                                return;
                                            }
                                            return;
                                        case -287806858:
                                            if (p25.equals("message_reply_xhs")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                com.yunke.helper.autoTask.MessageReplyUtil.h(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_xhs", 0, 8, 0);
                                                return;
                                            }
                                            return;
                                        case -253846396:
                                            v2_1 = p26;
                                            if (p25.equals("ai_task_xhs_customer_config")) {
                                            }
                                            break;
                                        case -162298535:
                                            if (p25.equals("wxz_tiktok_video_interact")) {
                                                com.yunke.helper.mqtt.MqttPushReceiver.s(this, p26, 0, 2, 0);
                                                return;
                                            }
                                            return;
                                        case 282034614:
                                            v2_7 = p26;
                                            if (p25.equals("wx_task_push")) {
                                                String v3_12 = com.blankj.utilcode.util.n0.w(p26, "taskKey");
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "taskKey");
                                                if (!this.b("newTask", v3_12)) {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                    this.n(v1_41, p26);
                                                    com.yunke.helper.appwidget.glance.push.WidgetPushBridge.INSTANCE.onTaskChanged();
                                                } else {
                                                    com.yunke.util.j.c("MqttHelper", "当前key已经操作");
                                                    return;
                                                }
                                            }
                                        case 282122910:
                                            if (p25.equals("wx_task_stop")) {
                                                android.app.Notification v0_31 = com.blankj.utilcode.util.n0.w(p26, "taskKey");
                                                if ((v0_31 != null) && (v0_31.length() != 0)) {
                                                    int v2_18 = new StringBuilder();
                                                    v2_18.append("wx_task_stop---taskKey:");
                                                    v2_18.append(v0_31);
                                                    com.yunke.util.j.c("MqttPushReceiver", v2_18.toString());
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_31, "taskKey");
                                                    if (!this.b("taskStop", v0_31)) {
                                                        int v18_0;
                                                        int v2_23 = new android.content.Intent(v1_41, com.yunke.helper.service.BackgroundRefreshService);
                                                        v2_23.putExtra("configType", 2);
                                                        v2_23.putExtra("taskKey", v0_31);
                                                        v1_41.startService(v2_23);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                        int v2_25 = com.yunke.login.l0.C().userId;
                                                        if (v2_25 != 0) {
                                                            v18_0 = v2_25;
                                                        } else {
                                                            v18_0 = "";
                                                        }
                                                        com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, v1_41, v18_0, v0_31, "MQTT", 0, 16, 0);
                                                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.a.L(v0_31);
                                                        com.yunke.helper.appwidget.glance.push.WidgetPushBridge.INSTANCE.onTaskChanged();
                                                    } else {
                                                        com.yunke.util.j.c("MqttHelper", "taskStop---当前key已经操作");
                                                        return;
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        case 542096349:
                                            if (p25.equals("wxz_chat_analysis")) {
                                                android.app.Notification v0_28 = com.blankj.utilcode.util.n0.w(p26, "dialogueId");
                                                int v2_12 = new StringBuilder();
                                                v2_12.append("----分析记录ID--");
                                                v2_12.append(v0_28);
                                                com.yunke.util.LogUtils.a.c(v2_12.toString());
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_28, "it");
                                                com.yunke.helper.mqtt.MqttPushReceiver.a.k(v0_28);
                                                return;
                                            }
                                            return;
                                        case 572860164:
                                            v2_7 = p26;
                                            if (p25.equals("taskExpire")) {
                                                com.yunke.util.LogUtils.a.c("--------------received umeng message in PushService :taskExpire");
                                                int v4_4 = com.blankj.utilcode.util.n0.w(p26, "taskKey");
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "taskKey");
                                                if (!this.b("taskExpire", v4_4)) {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                    this.m(v1_41, p26);
                                                    com.yunke.helper.appwidget.glance.push.WidgetPushBridge.INSTANCE.onTaskChanged();
                                                } else {
                                                    com.yunke.util.j.c("MqttHelper", "taskExpire---当前key已经操作");
                                                    return;
                                                }
                                            }
                                        case 837920687:
                                            if (p25.equals("WXZ_WGK_TASK")) {
                                                android.app.Notification v0_23 = com.blankj.utilcode.util.n0.w(p26, "data");
                                                if ((v0_23 != null) && (v0_23.length() != 0)) {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23, "it");
                                                    com.yunke.helper.mqtt.MqttPushReceiver.a.h(v1_41, v0_23);
                                                }
                                                return;
                                            }
                                            return;
                                        case 960547027:
                                            if (p25.equals("message_reply_qw")) {
                                            }
                                            return;
                                        case 1165363199:
                                            if (p25.equals("message_reply_qw_grow")) {
                                            }
                                            return;
                                        case 1172194682:
                                            if (p25.equals("ai_task_douyin_publish_config")) {
                                                v2_1 = p26;
                                            }
                                            break;
                                        case 1329305233:
                                            if (p25.equals("ai_task_xhs_publish_config")) {
                                            }
                                            break;
                                        case 1596574166:
                                            if (p25.equals("transmit_material")) {
                                                com.yunke.helper.appwidget.glance.push.WidgetPushBridge.INSTANCE.onMaterialChanged();
                                                return;
                                            }
                                        case 1965069455:
                                            if (p25.equals("message_reply_wechat_video")) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                                com.yunke.helper.autoTask.MessageReplyUtil.h(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_wechat_video", 0, 8, 0);
                                                return;
                                            }
                                        case 1977449319:
                                            if (p25.equals("generate_auxiliary_reply")) {
                                                this.i(p26);
                                                return;
                                            }
                                        case 2120423932:
                                            if (p25.equals("wxz_xhs_video_interact")) {
                                                com.yunke.helper.mqtt.MqttPushReceiver.w(this, p26, 0, 2, 0);
                                                return;
                                            }
                                        default:
                                            return;
                                    }
                                    if (com.yunke.common.utils.b0.b("key_motorola", 0)) {
                                        android.app.Notification v0_16 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a;
                                        if (v0_16.C()) {
                                            com.yunke.util.j.d("----message_reply_qw---111");
                                            if (v0_16.B()) {
                                                com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a.e(p26, "message_reply_qw");
                                                return;
                                            } else {
                                                com.yunke.util.j.d("---当前没有开启托管或快速收发，不去处理---");
                                                return;
                                            }
                                        }
                                    }
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "mContext");
                                    com.yunke.helper.autoTask.MessageReplyUtil.f(com.yunke.helper.autoTask.MessageReplyUtil.a, v1_41, p26, "message_reply_qw", 0, 8, 0);
                                    return;
                                } else {
                                    com.yunke.util.j.c("MqttPushReceiver", "------消息重复---");
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(p25, "wxz_update_company_frequency")) {
                                        android.app.NotificationManager v1_34 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_34, "mContext");
                                        this.y(v1_34, p25);
                                    }
                                    kotlin.jvm.internal.Intrinsics.areEqual(p25, "");
                                    return;
                                }
                            }
                            return;
                        } else {
                            android.app.NotificationManager v1_35 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_35, "mContext");
                            this.z(v1_35, p25, Integer.valueOf(com.blankj.utilcode.util.n0.k(p26, "type")));
                            return;
                        }
                    } else {
                        int v2_51 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_51, "mContext");
                        com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.updateNotificationReply(v2_51);
                        return;
                    }
                } else {
                    int v2_52 = com.blankj.utilcode.util.n0.w(p26, "tui");
                    if (!android.text.TextUtils.isEmpty(v2_52)) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_52, "tui");
                        this.o(v2_52, com.blankj.utilcode.util.n0.c(p26, "isRegenerate"));
                        return;
                    }
                }
            } else {
                android.app.NotificationManager v1_42 = "-1";
                int v2_53 = "0";
                if ((p26 != null) && (p26.length() != 0)) {
                    String v3_46 = com.blankj.utilcode.util.n0.w(p26, "isForceEnable");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_46, "getString(message, \"isForceEnable\")");
                    int v4_30 = com.blankj.utilcode.util.n0.w(p26, "isForceDisable");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_30, "getString(message, \"isForceDisable\")");
                    if (!android.text.TextUtils.isEmpty(v3_46)) {
                        v2_53 = v3_46;
                    }
                    if (!android.text.TextUtils.isEmpty(v4_30)) {
                        v1_42 = v4_30;
                    }
                }
                this.x(v2_53, v1_42);
                com.yunke.helper.appwidget.glance.push.WidgetPushBridge.INSTANCE.onHostingChanged();
                return;
            }
        }
        return;
    }

    public final void a(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pushType");
        if ((p4 != null) && (p4.length() != 0)) {
            String v0_7 = new StringBuilder();
            v0_7.append("businessTypeReceiver--");
            v0_7.append(p4);
            com.yunke.util.j.c("MqttHelper", v0_7.toString());
            android.app.Application v4_2 = com.yunke.helper.UiApp.mContext;
            if (kotlin.jvm.internal.Intrinsics.areEqual(p3, "WLL_VOICE_TASK")) {
                com.yunke.util.j.d("---收到旺顺阁推送--去启动Service");
                android.content.Intent v3_4 = new android.content.Intent(v4_2, com.yunke.helper.service.WxgVoiceTaskService);
                v3_4.putExtra("type", "pull");
                v4_2.startService(v3_4);
            }
        }
        return;
    }
}
