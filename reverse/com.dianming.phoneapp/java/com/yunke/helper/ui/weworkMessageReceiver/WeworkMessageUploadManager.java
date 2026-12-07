package com.yunke.helper.ui.weworkMessageReceiver;
public final class WeworkMessageUploadManager {
    public static final com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager a = None;
    private static final String b = "WeworkMessageUploadManager";
    private static final long c = 3000;
    private static final long d = 30000;
    private static final int e = 3;
    private static final int f = 500;
    private static final java.util.concurrent.ConcurrentHashMap g;
    private static final java.util.Set h;
    private static final kotlinx.coroutines.CoroutineScope i;
    private static kotlinx.coroutines.Job j;
    private static volatile boolean k;
    public static final int l;

    static WeworkMessageUploadManager()
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.a = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager();
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.g = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.h = java.util.Collections.newSetFromMap(new java.util.concurrent.ConcurrentHashMap());
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.i = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO().plus(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0)));
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.l = 8;
        return;
    }

    private WeworkMessageUploadManager()
    {
        return;
    }

    public static synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages a(kotlin.jvm.functions.Function2 p0, Object p1, Object p2)
    {
        return com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.m(p0, p1, p2);
    }

    public static synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages b(kotlin.jvm.functions.Function2 p0, Object p1, Object p2)
    {
        return com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.i(p0, p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.n(p1, p2);
    }

    public static final synthetic boolean d()
    {
        return com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.k;
    }

    public static final synthetic Object e(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager p0, kotlin.coroutines.Continuation p1)
    {
        return p0.q(p1);
    }

    public static final synthetic Object f(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.r(p1, p2);
    }

    public static synthetic void h(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager p6, String p7, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p8, boolean p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 0;
        }
        String v4;
        if ((p12 & 8) == 0) {
            v4 = p10;
        } else {
            v4 = "";
        }
        String v5;
        if ((p12 & 16) == 0) {
            v5 = p11;
        } else {
            v5 = "";
        }
        p6.g(p7, p8, p9, v4, v5);
        return;
    }

    private static final com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages i(kotlin.jvm.functions.Function2 p1, Object p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p1.invoke(p2, p3));
    }

    private final String k()
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        return v0_1;
    }

    private final void l(java.util.HashMap p10)
    {
        String v10_5 = p10.entrySet().iterator();
        int v0_2 = 0;
        int v1 = 0;
        while (v10_5.hasNext()) {
            int v2_2 = ((java.util.Map$Entry) v10_5.next());
            String v4_1 = ((String) v2_2.getKey());
            int v2_4 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) v2_2.getValue());
            v2_4.l((v2_4.i() + 1));
            if (v2_4.i() < 3) {
                com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.g.compute(v4_1, new com.yunke.helper.ui.weworkMessageReceiver.a(new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$handleUploadFailure$1$1(v2_4)));
                v0_2 += v2_4.h().size();
            } else {
                com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$handleUploadFailure$1$1 v5_5 = v2_4.i();
                com.yunke.helper.ui.weworkMessageReceiver.a v6_4 = v2_4.h().size();
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("会话[");
                v7_1.append(v4_1);
                v7_1.append("]重试超限(");
                v7_1.append(v5_5);
                v7_1.append("次)，丢弃 ");
                v7_1.append(v6_4);
                v7_1.append(" 条消息");
                com.yunke.util.j.c("WeworkMessageUploadManager", v7_1.toString());
                v1 += v2_4.h().size();
            }
        }
        String v10_3 = new StringBuilder();
        v10_3.append("批处理提交失败: 可重试=");
        v10_3.append(v0_2);
        v10_3.append(" 条, 已丢弃=");
        v10_3.append(v1);
        v10_3.append(" 条");
        com.yunke.util.j.a("WeworkMessageUploadManager", v10_3.toString());
        return;
    }

    private static final com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages m(kotlin.jvm.functions.Function2 p1, Object p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p1.invoke(p2, p3));
    }

    private final Object n(java.util.List p4, kotlin.coroutines.Continuation p5)
    {
        if (!p4.isEmpty()) {
            kotlin.Unit v4_3 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$insertMessageReplyDao$2(p4, 0), p5);
            if (v4_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v4_3;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object q(kotlin.coroutines.Continuation p32)
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager v2_2;
        if (!(p32 instanceof com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$1)) {
            v2_2 = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$1(this, p32);
        } else {
            v2_2 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$1) p32);
            java.util.ArrayList v3_8 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$1) p32).f;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$1) p32).f = (v3_8 - -2147483648);
            }
        }
        java.util.ArrayList v3_0;
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager v2_1;
        java.util.HashMap v4_4;
        Object v0_1 = v2_2.d;
        java.util.ArrayList v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.HashMap v4_0 = v2_2.f;
        try {
            if (v4_0 == null) {
                kotlin.ResultKt.throwOnFailure(v0_1);
                Object v0_5 = com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.g.values();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "newMessagesMap.values");
                if (!v0_5.isEmpty()) {
                    Object v0_17 = v0_5.iterator();
                    while (v0_17.hasNext()) {
                        if (!((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) v0_17.next()).h().isEmpty()) {
                            Object v0_20 = com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.g;
                            java.util.HashMap v4_10 = v0_20.size();
                            java.util.ArrayList v7_5 = new StringBuilder();
                            v7_5.append("开始执行批量上传，涉及会话数: ");
                            v7_5.append(v4_10);
                            com.yunke.util.j.c("WeworkMessageUploadManager", v7_5.toString());
                            v4_4 = new java.util.HashMap();
                            Object v0_22 = v0_20.entrySet().iterator();
                            while (v0_22.hasNext()) {
                                java.util.ArrayList v7_0 = v0_22.next();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "iterator.next()");
                                java.util.ArrayList v7_2 = ((java.util.Map$Entry) v7_0).getKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "entry.key");
                                java.util.ArrayList v7_3 = ((String) v7_2);
                                StringBuilder v8_2 = com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.g;
                                java.util.ArrayList v9_10 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) v8_2.get(v7_3));
                                if ((v9_10 == null) || (v9_10.h().isEmpty())) {
                                    v0_22.remove();
                                } else {
                                    v4_4.put(v7_3, new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages(v9_10.j(), v9_10.g(), new java.util.ArrayList(kotlin.collections.CollectionsKt.sortedWith(v9_10.h(), new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$$inlined$sortedBy$1())), v9_10.i()));
                                    v8_2.remove(v7_3);
                                }
                            }
                            if (!v4_4.isEmpty()) {
                                Object v0_24 = this.k();
                                java.util.ArrayList v7_8 = new java.util.ArrayList();
                                StringBuilder v8_5 = v4_4.entrySet().iterator();
                                while (v8_5.hasNext()) {
                                    java.util.ArrayList v9_2 = ((java.util.Map$Entry) v8_5.next());
                                    String v10_5 = ((String) v9_2.getKey());
                                    java.util.ArrayList v9_4 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) v9_2.getValue());
                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v12_0 = v9_4.h();
                                    boolean v13_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_0, 10));
                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v12_1 = v12_0.iterator();
                                    while (v12_1.hasNext()) {
                                        v13_1.add(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v12_1.next()).getContent());
                                    }
                                    String v11_6;
                                    String v11_1 = com.yunke.util.GsonUtils.a.d(v13_1);
                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v12_3 = new StringBuilder();
                                    v12_3.append("---会话[");
                                    v12_3.append(v10_5);
                                    v12_3.append("]新消息数据--");
                                    v12_3.append(v11_1);
                                    com.yunke.util.j.c("WeworkMessageUploadManager", v12_3.toString());
                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v12_5 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                    v12_5.setType("message_reply_qw");
                                    v12_5.setThirdUserId(v0_24);
                                    v12_5.setThirdUserNickName("企业微信");
                                    v12_5.setThirdFriendId(v10_5);
                                    boolean v13_5 = "";
                                    if (v9_4.j()) {
                                        v11_6 = "";
                                    } else {
                                        v11_6 = v9_4.g();
                                    }
                                    v12_5.setThirdFriendNickName(v11_6);
                                    if (v9_4.j()) {
                                        String v11_8 = v9_4.g();
                                        if (v11_8.length() != 0) {
                                            v13_5 = v11_8;
                                        } else {
                                            v13_5 = v10_5;
                                        }
                                    }
                                    String v11_10;
                                    v12_5.setRoomNameInfo(v13_5);
                                    if (!v9_4.j()) {
                                        v11_10 = 1;
                                    } else {
                                        v11_10 = 2;
                                    }
                                    v12_5.setDialogType(v11_10);
                                    v12_5.setMoto(1);
                                    v12_5.setUserWxId(v0_24);
                                    v12_5.setCusWxId(v10_5);
                                    v12_5.setUnreads(kotlin.collections.CollectionsKt.toMutableList(v9_4.h()));
                                    v12_5.setChatRecords(new java.util.ArrayList());
                                    v7_8.add(v12_5);
                                }
                                if (!v7_8.isEmpty()) {
                                    Object v0_26 = v7_8.size();
                                    StringBuilder v8_6 = v7_8.iterator();
                                    java.util.ArrayList v9_0 = 0;
                                    while (v8_6.hasNext()) {
                                        v9_0 += ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v8_6.next()).getUnreads().size();
                                    }
                                    StringBuilder v8_8 = new StringBuilder();
                                    v8_8.append("正在上传 ");
                                    v8_8.append(v0_26);
                                    v8_8.append(" 个会话的消息，共 ");
                                    v8_8.append(v9_0);
                                    v8_8.append(" 条");
                                    com.yunke.util.j.c("WeworkMessageUploadManager", v8_8.toString());
                                    v2_2.a = this;
                                    v2_2.b = v4_4;
                                    v2_2.c = v7_8;
                                    v2_2.f = 1;
                                    v0_1 = this.r(v7_8, v2_2);
                                    if (v0_1 != v3_2) {
                                        v2_1 = this;
                                        v3_0 = v7_8;
                                        Object v0_11 = ((java.util.List) v0_1);
                                        if (v0_11 != null) {
                                            if (!v0_11.isEmpty()) {
                                                Object v0_13 = v3_0.size();
                                                java.util.ArrayList v3_5 = new StringBuilder();
                                                v3_5.append("批处理完成: 提交 ");
                                                v3_5.append(v0_13);
                                                v3_5.append(" 个会话");
                                                com.yunke.util.j.a("WeworkMessageUploadManager", v3_5.toString());
                                            } else {
                                            }
                                        }
                                        v2_1.l(v4_4);
                                    } else {
                                        return v3_2;
                                    }
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                }
                Object v0_7 = com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.g.entrySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "newMessagesMap.entries");
                kotlin.collections.CollectionsKt.removeAll(v0_7, com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$2.a);
                return kotlin.Unit.INSTANCE;
            } else {
                if (v4_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v3_0 = ((java.util.List) v2_2.c);
                    v4_4 = ((java.util.HashMap) v2_2.b);
                    v2_1 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager) v2_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                }
            }
        } catch (Object v0_2) {
            Object v0_16 = v0_2.getMessage();
            java.util.ArrayList v3_7 = new StringBuilder();
            v3_7.append("上传消息异常: ");
            v3_7.append(v0_16);
            com.yunke.util.j.c("WeworkMessageUploadManager", v3_7.toString());
            v2_1.l(v4_4);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object r(java.util.List p6, kotlin.coroutines.Continuation p7)
    {
        long v0_0 = com.yunke.helper.autoTask.AiAutoDBUtil.a;
        String v1 = v0_0.o();
        long v0_2 = v0_0.p();
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2 v2_5 = com.yunke.util.GsonUtils.a.d(p6);
        int v3_3 = new StringBuilder();
        v3_3.append("robotId===");
        v3_3.append(v1);
        v3_3.append("---uploadList--");
        v3_3.append(v2_5);
        com.yunke.util.j.a("WeworkMessageUploadManager", v3_3.toString());
        if (!android.text.TextUtils.isEmpty(v1)) {
            return kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(30000, new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2(v1, v0_2, p6, 0), p7);
        } else {
            return 0;
        }
    }

    public final void g(String p4, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p5, boolean p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "friendKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "conversationName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "dedupKey");
        this.o();
        if (p8.length() > 0) {
            com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$addMessage$1 v0_2 = com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.h;
            if (v0_2.add(p8)) {
                if (v0_2.size() > 500) {
                    v0_2.clear();
                    com.yunke.util.j.c("WeworkMessageUploadManager", "去重集超限(500)，整体清空");
                }
            } else {
                StringBuilder v5_3 = new StringBuilder();
                v5_3.append("重复消息跳过: 会话: ");
                v5_3.append(p4);
                v5_3.append(", dedupKey=");
                v5_3.append(p8);
                com.yunke.util.j.c("WeworkMessageUploadManager", v5_3.toString());
                return;
            }
        }
        int v6_6;
        String v8_3 = com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.g;
        v8_3.compute(p4, new com.yunke.helper.ui.weworkMessageReceiver.b(new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$addMessage$1(p6, p7, p5)));
        StringBuilder v5_1 = p5.getContent();
        int v6_4 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) v8_3.get(p4));
        if (v6_4 == 0) {
            v6_6 = 0;
        } else {
            int v6_5 = v6_4.h();
            if (v6_5 == 0) {
            } else {
                v6_6 = v6_5.size();
            }
        }
        StringBuilder v7_2 = new StringBuilder();
        v7_2.append("收到新消息，会话: ");
        v7_2.append(p4);
        v7_2.append(", 内容: ");
        v7_2.append(v5_1);
        v7_2.append(", 当前待上传数: ");
        v7_2.append(v6_6);
        com.yunke.util.j.c("WeworkMessageUploadManager", v7_2.toString());
        return;
    }

    public final void j()
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.g.clear();
        com.yunke.util.j.c("WeworkMessageUploadManager", "已清除所有新消息缓存");
        return;
    }

    public final declared_synchronized void o()
    {
        if (!com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.k) {
            com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.k = 1;
            com.yunke.util.j.c("WeworkMessageUploadManager", "启动企业微信消息定时上传任务");
            com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.j = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.i, 0, 0, new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$start$1(0), 3, 0);
            return;
        } else {
            com.yunke.util.j.c("WeworkMessageUploadManager", "任务已经在运行中");
            return;
        }
    }

    public final declared_synchronized void p()
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.k = 0;
        String v0_2 = com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.j;
        if (v0_2 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_2, 0, 1, 0);
        }
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.j = 0;
        com.yunke.util.j.c("WeworkMessageUploadManager", "停止企业微信消息定时上传任务");
        return;
    }
}
