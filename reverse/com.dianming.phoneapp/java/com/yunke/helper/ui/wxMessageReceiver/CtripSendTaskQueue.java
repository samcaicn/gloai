package com.yunke.helper.ui.wxMessageReceiver;
public final class CtripSendTaskQueue {
    public static final com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue a = None;
    private static final String b = "CtripSendTaskQueue";
    private static final java.util.concurrent.ConcurrentHashMap c;
    private static final java.util.Set d;
    private static final java.util.Map e;
    public static final int f;

    static CtripSendTaskQueue()
    {
        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a = new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue();
        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.c = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.d = kotlin.collections.SetsKt.setOf(new String[] {"2", "3", "5", "6"}));
        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.e = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("message_reply_wechat", new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$WechatDispatcher()), kotlin.TuplesKt.to("message_reply_qw", new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$QwDispatcher())}));
        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.f = 8;
        return;
    }

    private CtripSendTaskQueue()
    {
        return;
    }

    public static final synthetic boolean a(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue p0, com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper p1)
    {
        return p0.d(p1);
    }

    public static final synthetic void b(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue p0, String p1)
    {
        p0.f(p1);
        return;
    }

    public static final synthetic Object c(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue p0, String p1, com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher p2, java.util.ArrayList p3, kotlin.coroutines.Continuation p4)
    {
        return p0.k(p1, p2, p3, p4);
    }

    private final boolean d(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper p4)
    {
        int v4_1 = p4.i();
        if ((v4_1 == 0) || (!v4_1.isEmpty())) {
            int v4_3 = v4_1.iterator();
            while (v4_3.hasNext()) {
                if (com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.d.contains(((com.yunke.repository.db.model.MsgContent) v4_3.next()).getAnswerType())) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final void f(String p3)
    {
        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeSlot v0 = this.g(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "slot");
        try {
            v0.e(0);
            v0.d(0);
            this.j(p3);
            return;
        } catch (Throwable v3_1) {
            throw v3_1;
        }
    }

    private final com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeSlot g(String p3)
    {
        java.util.concurrent.ConcurrentHashMap v0 = com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.c;
        Object v1_1 = v0.get(p3);
        if (v1_1 == null) {
            v1_1 = new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeSlot();
            Object v3_1 = v0.putIfAbsent(p3, v1_1);
            if (v3_1 != null) {
                v1_1 = v3_1;
            }
        }
        return ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeSlot) v1_1);
    }

    private final String h(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper p3)
    {
        String v0_1 = p3.g().getLogId();
        if (v0_1.length() != 0) {
            return v0_1;
        } else {
            return p3.g().getMsgId();
        }
    }

    private final void i(java.util.List p6)
    {
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            com.yunke.repository.db.model.MsgContent v0_2 = ((com.yunke.repository.db.model.MsgContent) v6_1.next());
            String v1_0 = v0_2.getAnswerType();
            String v2_0 = v1_0.hashCode();
            if (v2_0 == 51) {
                if ((v1_0.equals("3")) && (!com.yunke.helper.autoTask.MessageReplyUtil.a.n(v0_2.getFile_url()))) {
                    v0_2.setAnswerType("2");
                }
            } else {
                if (v2_0 == 1633) {
                    if (v1_0.equals("34")) {
                        v0_2.setAnswerType("6");
                    }
                } else {
                    if (v2_0 == 1663) {
                        if (v1_0.equals("43")) {
                            v0_2.setAnswerType("3");
                        }
                    } else {
                        if (v2_0 == 1667) {
                            if (!v1_0.equals("47")) {
                            }
                        } else {
                            if (v2_0 == 1669) {
                                if (v1_0.equals("49")) {
                                    v0_2.setAnswerType("5");
                                }
                            } else {
                                if ((v2_0 != 1692) || (!v1_0.equals("51"))) {
                                }
                            }
                        }
                        v0_2.setAnswerType("1");
                    }
                }
            }
        }
        return;
    }

    private final void j(String p14)
    {
        StringBuilder v1_0 = this.g(p14);
        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher v6_1 = ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher) com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.e.get(p14));
        if (v6_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "slot");
            try {
                if (!v1_0.c()) {
                    if (!v1_0.b().isEmpty()) {
                        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper v3_1 = ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper) v1_0.b().poll());
                        if (v3_1 != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "slot.taskQueue.poll() ?: return");
                            v1_0.d(v3_1);
                            v1_0.e(1);
                            String v5 = com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a.h(v3_1);
                            com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$processNext$1$1 v2_1 = new StringBuilder();
                            v2_1.append("[");
                            v2_1.append(p14);
                            v2_1.append("] 开始处理任务: taskId=");
                            v2_1.append(v5);
                            com.yunke.util.j.a("CtripSendTaskQueue", v2_1.toString());
                            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$processNext$1$1(v3_1, p14, v5, v6_1, 0), 3, 0);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$processNext$1$1 v2_6 = new StringBuilder();
                        v2_6.append("[");
                        v2_6.append(p14);
                        v2_6.append("] 队列为空");
                        com.yunke.util.j.a("CtripSendTaskQueue", v2_6.toString());
                        return;
                    }
                } else {
                    return;
                }
            } catch (kotlinx.coroutines.CoroutineScope v0_12) {
                throw v0_12;
            }
        } else {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("[");
            v1_2.append(p14);
            v1_2.append("] 未注册调度器，跳过");
            com.yunke.util.j.c("CtripSendTaskQueue", v1_2.toString());
            return;
        }
    }

    private final Object k(String p42, com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher p43, java.util.ArrayList p44, kotlin.coroutines.Continuation p45)
    {
        void v3_1;
        String v2_0 = p42;
        if (!(p45 instanceof com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$sendCurrentTask$1)) {
            v3_1 = new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$sendCurrentTask$1(this, p45);
        } else {
            v3_1 = ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$sendCurrentTask$1) p45);
            StringBuilder v4_4 = ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$sendCurrentTask$1) p45).e;
            if ((v4_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$sendCurrentTask$1) p45).e = (v4_4 - -2147483648);
            }
        }
        void v3_2;
        kotlin.Unit v0_9 = v3_1.c;
        StringBuilder v4_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_12 = v3_1.e;
        try {
            if (v5_12 == null) {
                kotlin.ResultKt.throwOnFailure(v0_9);
                kotlin.Unit v0_17 = this.g(p42).a();
                if (v0_17 != null) {
                    String v5_13 = this.h(v0_17);
                    try {
                        com.yunke.repository.db.table.AggregateChatModel v10_1 = new StringBuilder();
                        v10_1.append("[");
                        v10_1.append(p42);
                        v10_1.append("] 执行发送: taskId=");
                        v10_1.append(v5_13);
                        com.yunke.util.j.a("CtripSendTaskQueue", v10_1.toString());
                        com.yunke.repository.db.table.AggregateChatModel v10_3 = new com.yunke.repository.db.table.AggregateChatModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
                        v10_3.setUserId(com.yunke.login.l0.C().userId);
                        v10_3.setPushType(p43.b());
                        v10_3.setId(v0_17.g().getLogId());
                        v10_3.setLogId(v0_17.g().getLogId());
                        v10_3.setMsgId(v0_17.g().getMsgId());
                        v10_3.setCusNickName(v0_17.g().getThirdFriendNickName());
                        v10_3.setCusWxId(v0_17.g().getThirdFriendId());
                        v10_3.setCusWxAlias(v0_17.g().getThirdFriendId());
                        v10_3.setUserWxId(v0_17.g().getThirdUserId());
                        v10_3.setUserWxAlias(v0_17.g().getThirdUserId());
                        v10_3.setUserWxName(v0_17.g().getThirdUserNickName());
                        v10_3.setMsgContentList(v0_17.i());
                        v10_3.setOnlyAuto(-1);
                        v10_3.setUpdateTime(new java.util.Date());
                        v3_1.a = this;
                        v3_1.b = p42;
                        v3_1.e = 1;
                    } catch (kotlin.Unit v0_7) {
                        v3_2 = this;
                        kotlin.Unit v0_12 = v0_7.getMessage();
                        StringBuilder v4_2 = new StringBuilder();
                        v4_2.append("[");
                        v4_2.append(v2_0);
                        v4_2.append("] 发送异常: ");
                        v4_2.append(v0_12);
                        com.yunke.util.j.c("CtripSendTaskQueue", v4_2.toString());
                    } catch (kotlin.Unit v0_6) {
                        v3_2 = this;
                        v3_2.f(v2_0);
                        throw v0_6;
                    }
                    if (p43.a(v10_3, p44, v3_1) != v4_3) {
                        v3_2 = this;
                    } else {
                        return v4_3;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v5_12 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_0 = ((String) v3_1.b);
                    v3_2 = ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue) v3_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_9);
                    } catch (kotlin.Unit v0_7) {
                    }
                }
            }
        } catch (kotlin.Unit v0_6) {
        }
        v3_2.f(v2_0);
        return kotlin.Unit.INSTANCE;
    }

    public final void e(String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "type");
        String v0_1 = ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) com.blankj.utilcode.util.k0.i(p7, new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$enqueue$entity$1().getType()));
        if (v0_1 != null) {
            if (v0_1.getText().length() != 0) {
                String v1_5 = ((java.util.List) com.blankj.utilcode.util.k0.i(v0_1.getText(), com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
                if (v1_5 != null) {
                    if (!v1_5.isEmpty()) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "msgContents");
                        this.i(v1_5);
                        String v2_4 = new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper(p7, p8, v0_1, v1_5);
                        Throwable v7_1 = com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.c;
                        String v1_6 = v7_1.get(p8);
                        if (v1_6 == null) {
                            v1_6 = new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeSlot();
                            Throwable v7_2 = v7_1.putIfAbsent(p8, v1_6);
                            if (v7_2 != null) {
                                v1_6 = v7_2;
                            } else {
                            }
                        }
                        String v1_8 = ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeSlot) v1_6);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "slot");
                        v1_8.b().add(v2_4);
                        String v2_5 = v0_1.getLogId();
                        String v0_5 = v0_1.getMsgId();
                        int v3_1 = v1_8.b().size();
                        StringBuilder v4_1 = new StringBuilder();
                        v4_1.append("[");
                        v4_1.append(p8);
                        v4_1.append("] 任务入队: logId=");
                        v4_1.append(v2_5);
                        v4_1.append(", msgId=");
                        v4_1.append(v0_5);
                        v4_1.append(", 队列长度=");
                        v4_1.append(v3_1);
                        com.yunke.util.j.a("CtripSendTaskQueue", v4_1.toString());
                        com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue.a.j(p8);
                        return;
                    } else {
                    }
                }
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }
}
