package com.yunke.helper.service;
public final class NotificationMessageManager {
    public static final int $stable;
    public static final com.yunke.helper.service.NotificationMessageManager INSTANCE;
    private static int nextInstanceNumber;
    private static long pushTime;
    private static final java.util.concurrent.ConcurrentHashMap wechatInstanceCache;

    static NotificationMessageManager()
    {
        com.yunke.helper.service.NotificationMessageManager.INSTANCE = new com.yunke.helper.service.NotificationMessageManager();
        com.yunke.helper.service.NotificationMessageManager.wechatInstanceCache = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.service.NotificationMessageManager.nextInstanceNumber = 1;
        com.yunke.helper.service.NotificationMessageManager.$stable = 8;
        return;
    }

    private NotificationMessageManager()
    {
        return;
    }

    private final com.yunke.repository.db.table.NotificationMessageModel createNotificationMessageModel(android.service.notification.StatusBarNotification p32, com.yunke.helper.service.AppInstanceInfo p33, com.yunke.helper.ui.notificationAuto.entity.NotificationEntity p34)
    {
        String v5;
        int v8 = this.getWechatInstanceNumber(p33.k());
        String v1_8 = p34.getTitle();
        if (v1_8 != null) {
            v5 = v1_8;
        } else {
            v5 = "";
        }
        String v6;
        String v1_0 = p34.getMessage();
        if (v1_0 != null) {
            v6 = v1_0;
        } else {
            v6 = "";
        }
        if (!android.text.TextUtils.isEmpty(v5)) {
            int v12;
            int v13 = this.determineExceptionType(v6);
            String v1_3 = p33.k();
            com.yunke.repository.db.table.NotificationMessageModel v2_1 = new StringBuilder();
            v2_1.append(v8);
            v2_1.append("_");
            v2_1.append(v1_3);
            v2_1.append("_");
            v2_1.append(v5);
            String v9 = v2_1.toString();
            String v4 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "getNotNullAPPUser().userId");
            int v7 = p33.k();
            String v10 = p32.getPackageName();
            String v11 = p32.getKey();
            String v1_6 = p34.getType();
            if (v1_6 == null) {
                v12 = 1;
            } else {
                v12 = v1_6.intValue();
            }
            String v1_10;
            String v14 = p34.getGorupName();
            long v15 = System.currentTimeMillis();
            long v17 = p32.getPostTime();
            int v19 = (p33.l() ^ 1);
            String v20 = p33.j();
            int v21 = p32.getId();
            if (v13 <= 0) {
                v1_10 = "正常消息-自动保存";
            } else {
                v1_10 = "异常消息-自动保存";
            }
            return new com.yunke.repository.db.table.NotificationMessageModel(0, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v17, v19, v20, v21, v1_10, System.currentTimeMillis(), System.currentTimeMillis(), 0, 0, 3145729, 0);
        } else {
            return 0;
        }
    }

    private final int determineExceptionType(String p6)
    {
        int v1 = 0;
        if (((kotlin.text.StringsKt.contains$default(p6, "我通过了你的朋友验证请求，现在我们可以开始聊天了", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(p6, "你已添加了", 0, 2, 0)) && (kotlin.text.StringsKt.contains$default(p6, "现在可以开始聊天了", 0, 2, 0)))) || (kotlin.text.StringsKt.contains$default(p6, "朋友验证请求", 0, 2, 0))) {
            v1 = 1;
        }
        if (v1 > 0) {
            String v2_2 = com.yunke.repository.db.table.NotificationExceptionType.INSTANCE.getDescription(v1);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("检测到异常消息类型: ");
            v3_1.append(v1);
            v3_1.append(" (");
            v3_1.append(v2_2);
            v3_1.append("), 内容: ");
            v3_1.append(p6);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
        }
        return v1;
    }

    private final int extractUserIdFromKey(String p9)
    {
        try {
            int v9_1 = kotlin.text.StringsKt.split$default(p9, new String[] {"|"}), 0, 0, 6, 0);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("--parts--");
            v2_1.append(v9_1);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
        } catch (com.yunke.util.LogUtils v0_4) {
            int v9_6 = v0_4.getMessage();
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("从Key解析用户ID失败: ");
            v2_4.append(v9_6);
            com.yunke.util.LogUtils.a.c(v2_4.toString());
            return -1;
        }
        if (!v9_1.isEmpty()) {
            int v9_4 = kotlin.text.StringsKt.toIntOrNull(((String) v9_1.get(0)));
            if (v9_4 != 0) {
                return v9_4.intValue();
            }
        }
        return -1;
    }

    private final com.yunke.helper.service.AppInstanceInfo getAppInstanceInfo(android.service.notification.StatusBarNotification p10)
    {
        String v0_0 = p10.getKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "sbn.key");
        String v0_1 = this.extractUserIdFromKey(v0_0);
        if (v0_1 == -1) {
            v0_1 = (com.yunke.helper.service.b.a(p10) / 100000);
            long v2_1 = new StringBuilder();
            v2_1.append("Key解析失败，使用uid备用方案: ");
            v2_1.append(v0_1);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
        } else {
            long v2_4 = new StringBuilder();
            v2_4.append("Key解析成功，使用Key结果: ");
            v2_4.append(v0_1);
            com.yunke.util.LogUtils.a.c(v2_4.toString());
        }
        int v5 = v0_1;
        String v0_2;
        if (v5 != 0) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        int v7 = v0_2;
        String v0_4 = new StringBuilder();
        v0_4.append("UserHandle{");
        v0_4.append(v5);
        v0_4.append("}");
        String v6 = v0_4.toString();
        String v0_5 = p10.getPackageName();
        int v1_6 = p10.getId();
        long v2_6 = p10.getPostTime();
        String v4_1 = new StringBuilder();
        v4_1.append(v0_5);
        v4_1.append("_");
        v4_1.append(v5);
        v4_1.append("_");
        v4_1.append(v1_6);
        v4_1.append("_");
        v4_1.append(v2_6);
        String v8 = v4_1.toString();
        String v4_2 = p10.getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "sbn.packageName");
        return new com.yunke.helper.service.AppInstanceInfo(v4_2, v5, v6, v7, v8);
    }

    private final int getWechatInstanceNumber(int p7)
    {
        Object v0_0 = com.yunke.helper.service.NotificationMessageManager.wechatInstanceCache;
        Integer v1 = Integer.valueOf(p7);
        Object v2_0 = v0_0.get(v1);
        if (v2_0 == null) {
            Object v2_2 = com.yunke.helper.service.NotificationMessageManager.nextInstanceNumber;
            com.yunke.helper.service.NotificationMessageManager.nextInstanceNumber = (v2_2 + 1);
            String v4_1 = new StringBuilder();
            v4_1.append("为用户ID ");
            v4_1.append(p7);
            v4_1.append(" 分配微信实例编号: ");
            v4_1.append(v2_2);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            com.yunke.helper.service.NotificationMessageManager.INSTANCE.recordWechatInstanceAllocation(p7, v2_2);
            int v7_1 = Integer.valueOf(v2_2);
            Object v0_1 = v0_0.putIfAbsent(v1, v7_1);
            if (v0_1 != null) {
                v2_0 = v0_1;
            } else {
                v2_0 = v7_1;
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "wechatInstanceCache.getO… instanceNumber\n        }");
        return ((Number) v2_0).intValue();
    }

    private final boolean isOpenAuto()
    {
        String v0_4 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            String v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_4, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 == null) {
                com.yunke.util.j.a("MqttHelper", "没有启动托管");
                return 0;
            } else {
                if ((v0_2.g() != null) && (com.yunke.helper.UiApp.mContext != null)) {
                    String v3_2 = v0_2.g();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                    if (v3_2.booleanValue()) {
                        String v0_5 = v0_2.f();
                        if ((v0_5 == null) || (com.yunke.common.utils.e.u(v0_5.getWorkStart(), v0_5.getWorkEnd()))) {
                            return 1;
                        } else {
                            com.yunke.util.j.a("MqttHelper", "超出执行时间范围");
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final boolean isOpenAutoType()
    {
        int v0_7 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_7, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 == 0) {
                com.yunke.util.j.a("MqttHelper", "没有启动托管");
                return 0;
            } else {
                if ((v0_2.g() != null) && (com.yunke.helper.UiApp.mContext != null)) {
                    int v0_4 = v0_2.g();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                    if (v0_4.booleanValue()) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final boolean openAutoService()
    {
        if ((System.currentTimeMillis() - com.yunke.helper.service.NotificationMessageManager.pushTime) >= 20000) {
            com.yunke.helper.service.NotificationMessageManager.pushTime = System.currentTimeMillis();
            if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                com.yunke.util.j.a("MqttHelper", "启动托管");
                com.yunke.util.TaskAutoManager.a.v(0);
                android.content.Intent v2_3 = new android.content.Intent();
                v2_3.putExtra("type", "startTask");
                v2_3.putExtra("isFromMqtt", 0);
                v2_3.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
                com.yunke.helper.UiApp.mContext.startService(v2_3);
                return 1;
            } else {
                return 0;
            }
        } else {
            com.yunke.util.j.d("----重复进入，直接返回---");
            return 0;
        }
    }

    private final void recordWechatInstanceAllocation(int p5, int p6)
    {
        String v0;
        if (p5 != null) {
            v0 = "分身微信";
        } else {
            v0 = "主微信";
        }
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("微信实例分配记录: 第");
        v2_1.append(p6);
        v2_1.append("个微信 -> 用户ID: ");
        v2_1.append(p5);
        v2_1.append(" (");
        v2_1.append(v0);
        v2_1.append(")");
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        return;
    }

    private final long saveNotificationMessageToDB(android.content.Context p10, com.yunke.repository.db.table.NotificationMessageModel p11)
    {
        String v10_9 = com.yunke.repository.db.AppDB.Companion.get(p10).getNotificationMessageDao();
        String v2_3 = p11.getCompositeKey();
        if (v2_3 == null) {
            v2_3 = "";
        }
        String v2_1 = v10_9.checkDuplicateMessage(v2_3, p11.getMessageContent());
        if (v2_1 <= null) {
            long v5_0 = v10_9.insertNotificationMessage(p11);
            String v10_1 = p11.getSenderName();
            String v2_2 = p11.getMessageContent();
            String v11_1 = p11.getCompositeKey();
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("\n                |成功保存通知消息到数据库:\n                |  ID: ");
            v7_1.append(v5_0);
            v7_1.append("\n                |  发送者: ");
            v7_1.append(v10_1);
            v7_1.append("\n                |  内容: ");
            v7_1.append(v2_2);
            v7_1.append("\n                |  组合Key: ");
            v7_1.append(v11_1);
            v7_1.append("\n            ");
            com.yunke.util.j.d(kotlin.text.StringsKt.trimMargin$default(v7_1.toString(), 0, 1, 0));
            return v5_0;
        } else {
            String v10_8 = p11.getSenderName();
            long v5_1 = p11.getMessageContent();
            String v11_2 = p11.getCompositeKey();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("\n                    |检测到重复消息，跳过保存: \n                    |  发送者: ");
            v6_1.append(v10_8);
            v6_1.append("\n                    |  内容: ");
            v6_1.append(v5_1);
            v6_1.append("\n                    |  组合Key: ");
            v6_1.append(v11_2);
            v6_1.append("\n                    |  重复数量: ");
            v6_1.append(v2_1);
            v6_1.append("\n                ");
            com.yunke.util.j.d(kotlin.text.StringsKt.trimMargin$default(v6_1.toString(), 0, 1, 0));
            return -1;
        }
    }

    public final boolean handlePassiveFriendRequest(String p8)
    {
        if (p8 != 0) {
            if (com.yunke.helper.autoTask.AiAutoDBUtil.a.F(0)) {
                StringBuilder v2_4 = com.yunke.helper.autoTask.NotifyFriendRequestSession.a;
                v2_4.b(p8);
                if ((System.currentTimeMillis() - com.yunke.helper.service.NotificationMessageManager.pushTime) >= 20000) {
                    int v8_2 = com.yunke.helper.script.Script.a;
                    if (!v8_2.o()) {
                        if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                            if (!com.yunke.util.TaskAutoManager.a.k()) {
                                v8_2.x(0);
                                v2_4.k();
                                if (this.openAutoService()) {
                                    return 1;
                                } else {
                                    v2_4.o();
                                    return 0;
                                }
                            } else {
                                com.yunke.util.j.a("NotificationMessageManager", "好友请求通知：托管队列执行中，仅存人名不启动");
                                return 0;
                            }
                        } else {
                        }
                    }
                    com.yunke.util.j.a("NotificationMessageManager", "好友请求通知：当前有任务执行中，仅存人名不启动");
                    return 0;
                } else {
                    com.yunke.util.j.a("NotificationMessageManager", "好友请求通知：防抖期内，仅存人名不启动");
                    return 0;
                }
            } else {
                com.yunke.util.j.a("NotificationMessageManager", "好友请求通知：未开启被动添加好友验证，不存不启动");
                return 0;
            }
        } else {
            com.yunke.util.j.a("NotificationMessageManager", "好友请求通知：未提取到人名，不入库不启动");
            return 0;
        }
    }

    public final boolean isPassiveFriendRequestGatePassed()
    {
        if (com.yunke.helper.autoTask.AiTaskAutoUtil.a.W0()) {
            if (this.isOpenAuto()) {
                return 1;
            } else {
                com.yunke.util.j.a("NotificationMessageManager", "好友请求通知：托管未开启或不在托管时间内，不拦截");
                return 0;
            }
        } else {
            com.yunke.util.j.a("NotificationMessageManager", "好友请求通知：托管未勾选自动打招呼，不拦截");
            return 0;
        }
    }

    public final com.yunke.repository.db.table.NotificationMessageModel parseNotificationMessage(android.service.notification.StatusBarNotification p18, com.yunke.helper.ui.notificationAuto.entity.NotificationEntity p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "sbn");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "messageEntity");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p18.getPackageName(), "com.tencent.mm")) {
            int v4_4 = this.getAppInstanceInfo(p18);
            com.yunke.util.LogUtils v5_2 = com.yunke.util.LogUtils.a;
            com.yunke.helper.service.NotificationMessageManager v6_0 = v4_4.k();
            int v7_0 = v4_4.l();
            int v8_1 = new StringBuilder();
            v8_1.append("解析通知消息 - 用户ID: ");
            v8_1.append(v6_0);
            v8_1.append(", 是否主应用: ");
            v8_1.append(v7_0);
            v5_2.c(v8_1.toString());
            com.yunke.helper.service.NotificationMessageManager v6_3 = p19.getTitle();
            if (v6_3 != null) {
                if (v6_3.length() != 0) {
                    com.yunke.helper.service.NotificationMessageManager v6_5 = p19.getMessage();
                    if ((v6_5 != null) && (v6_5.length() != 0)) {
                        String v0_8 = this.createNotificationMessageModel(p18, v4_4, p19);
                        if (v0_8 != null) {
                            String v11_1;
                            boolean v1_13 = v0_8.getSenderName();
                            int v4_5 = v0_8.getMessageContent();
                            int v7_1 = v0_8.getNotificationUserId();
                            int v8_2 = v0_8.getWechatInstanceNumber();
                            String v9_1 = v0_8.getCompositeKey();
                            String v10 = v0_8.getOriginalNotificationKey();
                            if (v0_8.getMessageType() != 1) {
                                v11_1 = "群组";
                            } else {
                                v11_1 = "个人";
                            }
                            int v13 = v0_8.getExceptionType();
                            String v14_1 = com.yunke.repository.db.table.NotificationExceptionType.INSTANCE.getDescription(v0_8.getExceptionType());
                            boolean v15_1 = v0_8.isCloneApp();
                            String v3_7 = new StringBuilder();
                            v3_7.append("\n                |成功解析通知消息:\n                |  发送者: ");
                            v3_7.append(v1_13);
                            v3_7.append("\n                |  内容: ");
                            v3_7.append(v4_5);
                            v3_7.append("\n                |  用户ID: ");
                            v3_7.append(v7_1);
                            v3_7.append("\n                |  微信实例: 第");
                            v3_7.append(v8_2);
                            v3_7.append("个\n                |  组合Key: ");
                            v3_7.append(v9_1);
                            v3_7.append("\n                |  原始Key: ");
                            v3_7.append(v10);
                            v3_7.append("\n                |  消息类型: ");
                            v3_7.append(v11_1);
                            v3_7.append("\n                |  异常类型: ");
                            v3_7.append(v13);
                            v3_7.append(" (");
                            v3_7.append(v14_1);
                            v3_7.append(")\n                |  是否分身: ");
                            v3_7.append(v15_1);
                            v3_7.append("\n            ");
                            com.yunke.util.j.a("通知栏内容", kotlin.text.StringsKt.trimMargin$default(v3_7.toString(), 0, 1, 0));
                            if ((android.text.TextUtils.isEmpty(v0_8.getSenderName())) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8.getSenderName(), "可能的同事"))) {
                                return v0_8;
                            } else {
                                v5_2.c("过滤掉发送者为\'可能的同事\'的消息");
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    }
                } else {
                }
            }
            v5_2.c("消息内容无效，跳过解析");
            return 0;
        } else {
            String v0_4 = p18.getPackageName();
            int v4_3 = new StringBuilder();
            v4_3.append("非微信通知，跳过解析: ");
            v4_3.append(v0_4);
            com.yunke.util.LogUtils.a.c(v4_3.toString());
            return 0;
        }
        String v0_6 = String v0_2.getMessage();
        boolean v1_12 = new StringBuilder();
        v1_12.append("解析通知消息失败: ");
        v1_12.append(v0_6);
        com.yunke.util.j.a("通知栏内容", v1_12.toString());
        return 0;
    }

    public final void saveAndToSendAddToMsg(com.yunke.repository.db.table.NotificationMessageModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        if (com.yunke.helper.autoTask.AiAutoDBUtil.a.F(1)) {
            android.app.Application v0_4 = this.isOpenAutoType();
            if ((v0_4 == null) || (com.yunke.helper.autoTask.AiTaskAutoUtil.a.W0())) {
                p4.setSaveState(v0_4);
                android.app.Application v0_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
                this.saveNotificationMessageToDB(v0_1, p4);
                if (this.isOpenAuto()) {
                    this.openAutoService();
                    return;
                } else {
                    return;
                }
            } else {
                com.yunke.util.j.a("NotificationMessageManager", "当前不允许保存消息1");
                return;
            }
        } else {
            com.yunke.util.j.a("NotificationMessageManager", "当前不允许保存消息2");
            return;
        }
    }

    public final Object saveMsgToPending(com.yunke.repository.db.table.NotificationMessageModel p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.service.NotificationMessageManager$a)) {
            v0_3 = new com.yunke.helper.service.NotificationMessageManager$a(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.service.NotificationMessageManager$a) p14);
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_8 = ((com.yunke.helper.service.NotificationMessageManager$a) p14).c;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.service.NotificationMessageManager$a) p14).c = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.service.NotificationMessageManager$a v10 = v0_3;
        int v14_3 = v10.a;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_3 = v10.c;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(v14_3);
            int v14_5 = com.yunke.helper.ui.notificationAuto.PendingReplySync.a;
            if (!v14_5.a()) {
                com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_5 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE;
                String v3_0 = v1_5.getWindowsReplyEntity();
                if (v3_0 != null) {
                    boolean v4_2 = v1_5.isSendTime(v3_0);
                    if (v4_2 != -1) {
                        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_7;
                        boolean v5_0 = "";
                        if (v4_2) {
                            v1_7 = new kotlin.Triple(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "", "");
                        } else {
                            v1_7 = v1_5.matchingWindowsReplyKeyWords(v3_0, p13.getMessageContent());
                        }
                        boolean v4_7 = com.yunke.util.GsonUtils.a.d(v1_7);
                        String v6_4 = new StringBuilder();
                        v6_4.append("---isMatch--");
                        v6_4.append(v4_7);
                        com.yunke.util.j.d(v6_4.toString());
                        if ((((Boolean) v1_7.getFirst()).booleanValue()) || (v3_0.getDefaultReply() != null)) {
                            boolean v4_14 = com.yunke.login.l0.C().userId;
                            String v7_3 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "mContext");
                            String v6_7 = com.yunke.repository.db.AppDB.Companion.get(v7_3).getNotificationMessagePendingReplyDao();
                            if (!v14_5.a()) {
                                int v9_0;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_14, "userId");
                                int v14_8 = v3_0;
                                String v3_2 = p13.getSenderName();
                                Object v13_13 = p13.isCloneApp();
                                String v7_6 = ((Boolean) v1_7.getFirst()).booleanValue();
                                String v8_4 = ((String) v1_7.getSecond());
                                com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_10 = ((String) v1_7.getThird());
                                int v9_2 = v14_8.getCustomReply();
                                if (v9_2 == 0) {
                                    v9_0 = 0;
                                } else {
                                    v9_0 = v9_2.getId();
                                }
                                if (v9_0 == 0) {
                                    v9_0 = "";
                                }
                                int v14_2;
                                int v14_1 = v14_8.getDefaultReply();
                                if (v14_1 == 0) {
                                    v14_2 = 0;
                                } else {
                                    v14_2 = v14_1.getId();
                                }
                                if (v14_2 != 0) {
                                    v5_0 = v14_2;
                                }
                                v10.c = 1;
                                if (v6_7.upsertPending(v4_14, v3_2, v13_13, v7_6, v8_4, v1_10, v9_0, v5_0, v10) == v0_1) {
                                    return v0_1;
                                }
                            } else {
                                com.yunke.util.j.d("---清理待回复记录进行中，二次校验生效，跳过插入Pending---");
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            com.yunke.util.j.d("---当前只开启了自定义方案，但是没开启默认应答，没有匹配到就不存储了---");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                com.yunke.util.j.d("---当前正在清理待回复记录，跳过插入Pending---");
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v14_3);
            }
        }
        com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.c(com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.a, 0, 0, new com.yunke.helper.service.NotificationMessageManager$b(0), 3, 0);
        return kotlin.Unit.INSTANCE;
    }
}
