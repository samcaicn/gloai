package com.yunke.helper.script.sendprivatemsg;
public final class SendPrivateMsgUtil {
    public static final com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil a = None;
    private static final boolean b = False;
    private static final java.util.concurrent.ConcurrentLinkedQueue c = None;
    private static final java.util.concurrent.atomic.AtomicBoolean d = None;
    private static final java.util.concurrent.ConcurrentLinkedQueue e = None;
    private static volatile java.util.concurrent.ScheduledExecutorService f = None;
    private static volatile java.util.concurrent.ScheduledFuture g = None;
    private static final java.util.concurrent.ConcurrentHashMap h = None;
    private static final long i = 86400000;
    private static final java.util.concurrent.ConcurrentHashMap j = None;
    private static final java.util.concurrent.ConcurrentHashMap k = None;
    private static final long l = 43200000;
    private static final java.util.concurrent.ConcurrentLinkedQueue m = None;
    private static final int n = 1000;
    private static final java.util.concurrent.ConcurrentHashMap o = None;
    private static final long p = 43200000;
    public static final int q;

    static SendPrivateMsgUtil()
    {
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a = new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil();
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.c = new java.util.concurrent.ConcurrentLinkedQueue();
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.d = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.e = new java.util.concurrent.ConcurrentLinkedQueue();
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.h = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.k = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.m = new java.util.concurrent.ConcurrentLinkedQueue();
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.o = new java.util.concurrent.ConcurrentHashMap();
        java.util.concurrent.Executors.newSingleThreadScheduledExecutor().scheduleWithFixedDelay(new com.yunke.helper.script.sendprivatemsg.d(), 1, 1, java.util.concurrent.TimeUnit.HOURS);
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.q = 8;
        return;
    }

    private SendPrivateMsgUtil()
    {
        return;
    }

    public static synthetic void C(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil p1, String p2, String p3, String p4, long p5, String p7, String p8, String p9, String p10, int p11, Object p12)
    {
        if ((p11 & 16) != 0) {
            p7 = "";
        }
        if ((p11 & 32) != 0) {
            p8 = "";
        }
        if ((p11 & 64) != 0) {
            p9 = "";
        }
        if ((p11 & 128) != 0) {
            p10 = "";
        }
        p1.B(p2, p3, p4, p5, p7, p8, p9, p10);
        return;
    }

    private final void F()
    {
        if (!com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.e.isEmpty()) {
            java.util.ArrayList v0_6 = new java.util.ArrayList();
            do {
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v1_9 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.e;
                if (v1_9.isEmpty()) {
                    if (!v0_6.isEmpty()) {
                        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v1_2 = new java.util.LinkedHashMap();
                        java.util.ArrayList v0_1 = v0_6.iterator();
                        while (v0_1.hasNext()) {
                            java.util.Iterator v2_8 = v0_1.next();
                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c v3_20 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) v2_8);
                            int v4_1 = v3_20.n();
                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c v3_21 = v3_20.m();
                            String v5_7 = new StringBuilder();
                            v5_7.append(v4_1);
                            v5_7.append(v3_21);
                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c v3_22 = v5_7.toString();
                            int v4_2 = v1_2.get(v3_22);
                            if (v4_2 == 0) {
                                v4_2 = new java.util.ArrayList();
                                v1_2.put(v3_22, v4_2);
                            }
                            ((java.util.List) v4_2).add(v2_8);
                        }
                        java.util.ArrayList v0_4 = new java.util.ArrayList();
                        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v1_4 = v1_2.entrySet().iterator();
                        while (v1_4.hasNext()) {
                            java.util.Iterator v2_10 = ((java.util.Map$Entry) v1_4.next());
                            int v4_6 = ((String) v2_10.getKey());
                            java.util.Iterator v2_12 = ((java.util.List) v2_10.getValue());
                            if (!v2_12.isEmpty()) {
                                String v5_10;
                                String v5_9 = v2_12.iterator();
                                if (v5_9.hasNext()) {
                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v6_6 = v5_9.next();
                                    if (v5_9.hasNext()) {
                                        long v7_12 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) v6_6).l();
                                        do {
                                            String v9_3 = v5_9.next();
                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v10_7 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) v9_3).l();
                                            if (v7_12 < v10_7) {
                                                v6_6 = v9_3;
                                                v7_12 = v10_7;
                                            }
                                        } while(v5_9.hasNext());
                                    }
                                    v5_10 = v6_6;
                                } else {
                                    v5_10 = 0;
                                }
                                String v5_11 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) v5_10);
                                if (v5_11 == null) {
                                    v5_11 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) kotlin.collections.CollectionsKt.first(v2_12));
                                }
                                java.util.Iterator v2_17 = ((java.util.List) com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.o.get(v4_6));
                                if (v2_17 != null) {
                                    java.util.Iterator v2_18 = kotlin.collections.CollectionsKt.sortedWith(v2_17, new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$processBatchSubmissionQueue$$inlined$sortedBy$1());
                                    if (v2_18 != null) {
                                        int v4_10 = new java.util.ArrayList();
                                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v6_7 = v2_18.iterator();
                                        while (v6_7.hasNext()) {
                                            long v7_8 = v6_7.next();
                                            String v8_9 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) v7_8);
                                            if ((v8_9.m() == 0) && (!v8_9.n())) {
                                                v4_10.add(v7_8);
                                            }
                                        }
                                        if (!v4_10.isEmpty()) {
                                            java.util.Iterator v2_0;
                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v6_2 = v2_18.indexOf(kotlin.collections.CollectionsKt.first(v4_10));
                                            if (v6_2 <= null) {
                                                v2_0 = kotlin.collections.CollectionsKt.emptyList();
                                            } else {
                                                v2_0 = v2_18.subList(0, v6_2);
                                            }
                                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c v3_7;
                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v6_4 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                            v6_4.setType("message_reply_wechat");
                                            v6_4.setThirdUserNickName(v5_11.q());
                                            v6_4.setThirdFriendNickName(v5_11.p());
                                            v6_4.setThirdUserId(v5_11.r());
                                            v6_4.setUserWxId(v5_11.n());
                                            if (com.yunke.helper.autoTask.AiGetAppSettingUtil.a.r()) {
                                                v3_7 = v5_11.m();
                                            } else {
                                                v3_7 = v5_11.o();
                                            }
                                            v6_4.setThirdFriendId(v3_7);
                                            v6_4.setCusWxId(v5_11.m());
                                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c v3_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_10, 10));
                                            long v7_2 = v4_10.iterator();
                                            while (v7_2.hasNext()) {
                                                String v8_6 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) v7_2.next());
                                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v10_4 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                int v11_4 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.H(v8_6.i());
                                                int v11_6 = ((String) v11_4.component2());
                                                v10_4.setContent(((String) v11_4.component1()));
                                                v10_4.setType(v11_6);
                                                String v8_7 = com.yunke.common.utils.e.L(v8_6.j());
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "timestrap3Day(msg.createTime)");
                                                v10_4.setTime(v8_7);
                                                v3_10.add(v10_4);
                                            }
                                            v6_4.setUnreads(kotlin.collections.CollectionsKt.toMutableList(v3_10));
                                            java.util.Iterator v2_2 = kotlin.collections.CollectionsKt.asReversed(kotlin.collections.CollectionsKt.takeLast(v2_0, 9));
                                            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c v3_14 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_2, 10));
                                            java.util.Iterator v2_4 = v2_2.iterator();
                                            while (v2_4.hasNext()) {
                                                String v5_4 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) v2_4.next());
                                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v10_2 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                long v7_4 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.H(v5_4.i());
                                                long v7_6 = ((String) v7_4.component2());
                                                v10_2.setContent(((String) v7_4.component1()));
                                                v10_2.setType(v7_6);
                                                String v5_5 = com.yunke.common.utils.e.L(v5_4.j());
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "timestrap3Day(msg.createTime)");
                                                v10_2.setTime(v5_5);
                                                v3_14.add(v10_2);
                                            }
                                            v6_4.setChatRecords(kotlin.collections.CollectionsKt.toMutableList(v3_14));
                                            v0_4.add(v6_4);
                                            java.util.Iterator v2_6 = v4_10.iterator();
                                            while (v2_6.hasNext()) {
                                                ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) v2_6.next()).o(1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (!v0_4.isEmpty()) {
                            this.v(v0_4, 0);
                        }
                    }
                } else {
                    com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v1_7 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e) v1_9.poll());
                }
            } while(v1_7 == null);
            v0_6.add(v1_7);
        }
        return;
    }

    private final void G(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d p13)
    {
        java.util.concurrent.ConcurrentHashMap v0_3 = this.i(p13.j());
        String v1_10 = this.i(p13.i());
        if ((v0_3 == null) || (v1_10 == null)) {
            java.util.concurrent.ConcurrentHashMap v0_1 = com.yunke.common.net.d.with();
            String v1_1 = new com.yunke.repository.model.PostWechatInfoReceiverModel(0, 0, 3, 0);
            v1_1.setUserWxid(p13.j());
            v1_1.setFriendWxid(p13.i());
            v0_1.s0(v1_1).enqueue(new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$processMessage$2(1, p13, 1));
            return;
        } else {
            p13.j();
            p13.i();
            String v3_1 = v0_3.getWxAlias();
            String v9 = v0_3.getWxNickname();
            String v4 = v1_10.getWxAlias();
            String v8 = v1_10.getWxNickname();
            java.util.concurrent.ConcurrentHashMap v0_5 = new StringBuilder();
            v0_5.append("缓存读取");
            v0_5.append(v9);
            v0_5.append("---");
            v0_5.append(v3_1);
            v0_5.append("---");
            v0_5.append(v8);
            v0_5.append("---");
            v0_5.append(v4);
            com.yunke.util.j.a("NewMessageReceiver-----", v0_5.toString());
            java.util.concurrent.ConcurrentHashMap v0_7 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j;
            v0_7.remove(p13.j());
            v0_7.remove(p13.i());
            this.B(v3_1, v4, p13.g(), p13.h(), v8, v9, p13.j(), p13.i());
            this.I();
            return;
        }
    }

    private final kotlin.Pair H(String p3)
    {
        switch (p3.hashCode()) {
            case -1791425767:
                if (p3.equals("快速获取:用户发送了一个文件")) {
                    return new kotlin.Pair("", "49");
                } else {
                }
            case -1783851232:
                if (p3.equals("快速获取:用户发送了一段视频")) {
                    return new kotlin.Pair("", "43");
                } else {
                }
            case -1783834309:
                if (p3.equals("快速获取:用户发送了一段语音")) {
                    return new kotlin.Pair("", "34");
                } else {
                }
            case -1720415879:
                if (p3.equals("快速获取:用户发送了一个Emoji表情")) {
                    return new kotlin.Pair("", "47");
                } else {
                }
            case 1050720958:
                if (!p3.equals("快速获取:用户发送了一张图")) {
                } else {
                    return new kotlin.Pair("", "3");
                }
            default:
        }
        return new kotlin.Pair(p3, "1");
    }

    private final void I()
    {
        boolean v0_0 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.c;
        java.util.concurrent.atomic.AtomicBoolean v1_1 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d) v0_0.poll());
        if (v1_1 != null) {
            this.G(v1_1);
            return;
        } else {
            java.util.concurrent.atomic.AtomicBoolean v1_2 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.d;
            v1_2.set(0);
            if ((!v0_0.isEmpty()) && (v1_2.compareAndSet(0, 1))) {
                this.I();
            }
            return;
        }
    }

    private final void J()
    {
        boolean v0_3 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.m.size();
        int v1_5 = new StringBuilder();
        v1_5.append("开始处理未处理队列，队列大小: ");
        v1_5.append(v0_3);
        com.yunke.util.j.a("PendingQueue", v1_5.toString());
        while(true) {
            boolean v0_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.m;
            if (v0_1.isEmpty()) {
                break;
            }
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.c.offer(((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d) v0_1.poll()));
        }
        if (com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.d.compareAndSet(0, 1)) {
            this.I();
        }
        return;
    }

    private final void K(String p5, com.yunke.repository.model.WechatInfoReceiverItemModel p6)
    {
        if ((p6 != null) && ((p5.length() > 0) && (p6.getWxAlias().length() > 0))) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.h.put(p5, new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a(p6, System.currentTimeMillis()));
        }
        return;
    }

    private final void M(String p10, String p11, String p12, long p13)
    {
        if (p12.length() > 0) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.k.put(p12, new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry(p10, p11, p12, p13, System.currentTimeMillis()));
        }
        return;
    }

    private final void N()
    {
        String v0_0 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j;
        if ((v0_0 != null) && (!v0_0.isEmpty())) {
            com.yunke.common.utils.b0.s("KEY_MOTO_WXID_FAIL", com.yunke.util.GsonUtils.a.d(v0_0));
        }
        return;
    }

    private static final void P()
    {
        try {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.F();
            return;
        } catch (String v0_2) {
            String v0_3 = v0_2.getMessage();
            String v1_2 = new StringBuilder();
            v1_2.append("处理批量提交队列时出错: ");
            v1_2.append(v0_3);
            com.yunke.util.j.a("SendPrivateMsgUtil", v1_2.toString());
            return;
        }
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.c();
        return;
    }

    public static synthetic void b()
    {
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.P();
        return;
    }

    private static final void c()
    {
        long v0 = System.currentTimeMillis();
        java.util.Iterator v2_5 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j.entrySet().iterator();
        while (v2_5.hasNext()) {
            long v3_8 = v2_5.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "iterator.next()");
            long v3_10 = ((java.util.Map$Entry) v3_8).getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "entry.value");
            if ((v0 - ((Number) v3_10).longValue()) > 86400000) {
                v2_5.remove();
            }
        }
        java.util.Iterator v2_2 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.k.entrySet().iterator();
        while (v2_2.hasNext()) {
            long v3_1 = v2_2.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "msgIterator.next()");
            if ((v0 - ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry) ((java.util.Map$Entry) v3_1).getValue()).k()) > 43200000) {
                v2_2.remove();
            }
        }
        return;
    }

    public static final synthetic void d(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void e(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil p0, String p1, com.yunke.repository.model.WechatInfoReceiverItemModel p2)
    {
        p0.K(p1, p2);
        return;
    }

    private final void f(String p13, String p14, String p15, long p16, int p18)
    {
        long v5;
        String v0_1 = new StringBuilder();
        v0_1.append(p13);
        v0_1.append(p14);
        String v0_3 = v0_1.toString();
        if (p16 != 0) {
            v5 = p16;
        } else {
            v5 = System.currentTimeMillis();
        }
        String v1_0 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.o;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c v4_1 = v1_0.get(v0_3);
        if (v4_1 == null) {
            v4_1 = new java.util.ArrayList();
            String v1_1 = v1_0.putIfAbsent(v0_3, v4_1);
            if (v1_1 != null) {
                v4_1 = v1_1;
            }
        }
        java.util.List v11_1 = ((java.util.List) v4_1);
        v11_1.add(new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c(p13, p14, p15, v5, p18, 0, 32, 0));
        while (v11_1.size() > 20) {
            v11_1.remove(0);
        }
        String v1_5 = v11_1.size();
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("保存消息到fullMessageMap: ");
        v2_3.append(v0_3);
        v2_3.append(", 当前数量: ");
        v2_3.append(v1_5);
        com.yunke.util.j.a("FullMessageMap", v2_3.toString());
        return;
    }

    private final void g(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d p5)
    {
        String v0_0 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.m;
        if (v0_0.size() >= 1000) {
            v0_0.poll();
        }
        v0_0.offer(p5);
        String v1_2 = p5.j();
        String v5_1 = p5.i();
        String v0_1 = v0_0.size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("添加消息到未处理队列: ");
        v2_1.append(v1_2);
        v2_1.append(" -> ");
        v2_1.append(v5_1);
        v2_1.append(", 队列大小: ");
        v2_1.append(v0_1);
        com.yunke.util.j.a("PendingQueue", v2_1.toString());
        return;
    }

    private final void h(String p5, String p6)
    {
        StringBuilder v0_2 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.m.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "pendingMessageQueue.iterator()");
        int v1_1 = 0;
        while (v0_2.hasNext()) {
            boolean v2_2 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d) v0_2.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_2.j(), p5)) && (kotlin.jvm.internal.Intrinsics.areEqual(v2_2.i(), p6))) {
                v0_2.remove();
                v1_1++;
            }
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("清理未处理消息: ");
        v0_1.append(p5);
        v0_1.append(" -> ");
        v0_1.append(p6);
        v0_1.append(", 清理数量: ");
        v0_1.append(v1_1);
        com.yunke.util.j.a("PendingQueue", v0_1.toString());
        return;
    }

    private final com.yunke.repository.model.WechatInfoReceiverItemModel i(String p7)
    {
        java.util.concurrent.ConcurrentHashMap v0 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.h;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a v1_1 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a) v0.get(p7));
        if ((v1_1 == null) || ((System.currentTimeMillis() - v1_1.f()) >= 86400000)) {
            v0.remove(p7);
            return 0;
        } else {
            return v1_1.e();
        }
    }

    private final java.util.List l(String p4, String p5, String p6, long p7)
    {
        Object v0_1 = new StringBuilder();
        v0_1.append(p4);
        v0_1.append(p5);
        java.util.List v4_8 = ((java.util.List) com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.o.get(v0_1.toString()));
        if (v4_8 != null) {
            java.util.List v4_1 = kotlin.collections.CollectionsKt.asReversedMutable(v4_8);
            if (v4_1 != null) {
                java.util.ArrayList v5_2 = new java.util.ArrayList();
                java.util.List v4_2 = v4_1.iterator();
                while (v4_2.hasNext()) {
                    Object v0_3 = v4_2.next();
                    long v1_1 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$c) v0_3);
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.i(), p6)) || (v1_1.j() != p7)) {
                        v5_2.add(v0_3);
                    }
                }
                java.util.List v4_4 = kotlin.collections.CollectionsKt.take(v5_2, 9);
                if (v4_4 != null) {
                    return v4_4;
                }
            }
        }
        return kotlin.collections.CollectionsKt.emptyList();
    }

    public static synthetic void w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil p0, java.util.List p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.v(p1, p2);
        return;
    }

    public final void A(com.yunke.common.net.entity.WechatVideoCommentMessageStatus p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "saveHistoryList");
        Class v0_1 = com.yunke.util.GsonUtils.a;
        android.app.Application v1_2 = v0_1.d(p6);
        android.content.Intent v2_4 = new StringBuilder();
        v2_4.append("saveHistoryList===");
        v2_4.append(v1_2);
        com.yunke.util.j.a("postWechatVideoCommentHistory----", v2_4.toString());
        android.content.Intent v2_2 = new android.content.Intent();
        v2_2.putExtra("type", 78);
        v2_2.putExtra("body", v0_1.d(p6));
        v2_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v2_2);
        return;
    }

    public final void B(String p12, String p13, String p14, long p15, String p17, String p18, String p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "thirdFriendNickNames");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "thirdUserNickNames");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "originalWxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "originalTalker");
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.e.add(new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$e(p12, p13, p14, p15, p17, p18, p19, p20));
        this.O();
        return;
    }

    public final void D(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "saveHistoryList");
        Class v0_1 = com.yunke.util.GsonUtils.a;
        android.app.Application v1_2 = v0_1.d(p6);
        android.content.Intent v2_4 = new StringBuilder();
        v2_4.append("saveHistoryList===");
        v2_4.append(v1_2);
        com.yunke.util.j.a("postXHSVideoCommentHistory----", v2_4.toString());
        android.content.Intent v2_2 = new android.content.Intent();
        v2_2.putExtra("type", 81);
        v2_2.putExtra("body", v0_1.d(p6));
        v2_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v2_2);
        return;
    }

    public final void E()
    {
        if (this.s()) {
            java.util.Iterator v0_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.p0();
            if (v0_3 != null) {
                if (!v0_3.isEmpty()) {
                    java.util.Iterator v0_1 = v0_3.iterator();
                    while (v0_1.hasNext()) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_1.next()), "wechat")) {
                            this.J();
                            break;
                        }
                    }
                } else {
                    return;
                }
            }
        }
        return;
    }

    public final void L(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wxid");
        if (p4.length() > 0) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j.put(p4, Long.valueOf(System.currentTimeMillis()));
        }
        return;
    }

    public final declared_synchronized void O()
    {
        if (com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.f == null) {
            String v0_2;
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.f = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
            String v1_0 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.f;
            if (v1_0 == null) {
                v0_2 = 0;
            } else {
                v0_2 = v1_0.scheduleWithFixedDelay(new com.yunke.helper.script.sendprivatemsg.c(), 5, 5, java.util.concurrent.TimeUnit.SECONDS);
            }
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.g = v0_2;
            com.yunke.util.j.a("SendPrivateMsgUtil", "批量提交定时器已启动。");
        } else {
            String v0_3 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.f;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            if (!v0_3.isShutdown()) {
                com.yunke.util.j.a("SendPrivateMsgUtil", "批量提交定时器已在运行中，无需重复启动。");
            } else {
            }
        }
        return;
    }

    public final declared_synchronized void Q()
    {
        String v0_0 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.g;
        if (v0_0 != null) {
            v0_0.cancel(0);
        }
        String v0_2 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.f;
        if (v0_2 != null) {
            v0_2.shutdown();
        }
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.f = 0;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.g = 0;
        com.yunke.util.j.a("SendPrivateMsgUtil", "批量提交定时器已停止。");
        return;
    }

    public final java.util.concurrent.ConcurrentHashMap j()
    {
        return com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j;
    }

    public final void k()
    {
        com.yunke.util.j.a("SendPrivateMsgUtil", "准备恢复失败用户缓存数据");
        String v0_10 = com.yunke.common.utils.b0.h("KEY_MOTO_WXID_FAIL", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            String v0_2 = ((java.util.concurrent.ConcurrentHashMap) new com.google.gson.Gson().fromJson(v0_10, new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$getFailCacheSetStr$type$1().getType()));
            if (v0_2 != null) {
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j.clear();
                StringBuilder v2_4 = System.currentTimeMillis();
                String v0_4 = v0_2.entrySet().iterator();
                while (v0_4.hasNext()) {
                    Long v4_2 = ((java.util.Map$Entry) v0_4.next());
                    String v5_1 = ((String) v4_2.getKey());
                    java.util.concurrent.ConcurrentHashMap v6_0 = ((Number) v4_2.getValue()).longValue();
                    if ((v2_4 - v6_0) < 86400000) {
                        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j.put(v5_1, Long.valueOf(v6_0));
                    }
                }
                String v0_6 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j;
                if (!v0_6.isEmpty()) {
                    String v0_7 = com.yunke.util.GsonUtils.a.d(v0_6);
                    StringBuilder v2_8 = new StringBuilder();
                    v2_8.append("成功恢复失败缓存数据，共恢复");
                    v2_8.append(v0_7);
                    v2_8.append("记录");
                    com.yunke.util.j.a("SendPrivateMsgUtil", v2_8.toString());
                    return;
                } else {
                }
            }
        }
        return;
    }

    public final com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry m(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "content");
        java.util.concurrent.ConcurrentHashMap v0_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.k;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry v1_1 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry) v0_1.get(p7));
        if ((v1_1 == null) || ((System.currentTimeMillis() - v1_1.k()) >= 43200000)) {
            v0_1.remove(p7);
            return 0;
        } else {
            return v1_1;
        }
    }

    public final boolean n(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        if (p10.getThirdFriendId().length() != 0) {
            StringBuilder v0_1 = p10.getUnreads();
            if ((v0_1 != null) && (!v0_1.isEmpty())) {
                StringBuilder v0_9 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.h.entrySet().iterator();
                String v3_1 = 0;
                java.util.concurrent.ConcurrentHashMap v4_0 = 0;
                while (v0_9.hasNext()) {
                    com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry v5_5 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a) ((java.util.Map$Entry) v0_9.next()).getValue()).e();
                    if ((p10.getThirdFriendId().length() > 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v5_5.getWxAlias(), p10.getThirdFriendId()))) {
                        v3_1 = 1;
                    }
                    if ((p10.getThirdFriendNickName().length() > 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v5_5.getWxNickname(), p10.getThirdFriendNickName()))) {
                        v4_0 = 1;
                    }
                    if ((v3_1 != null) && (v4_0 != null)) {
                        break;
                    }
                }
                if (v3_1 == null) {
                    StringBuilder v0_12 = p10.getUnreads();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_12);
                    StringBuilder v0_13 = v0_12.iterator();
                    while (v0_13.hasNext()) {
                        java.util.concurrent.ConcurrentHashMap v4_2;
                        String v3_6 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_13.next()).getContent();
                        if ((v3_6 != null) && (v3_6.length() != 0)) {
                            v4_2 = 0;
                        } else {
                            v4_2 = 1;
                        }
                        if (v4_2 == null) {
                            java.util.concurrent.ConcurrentHashMap v4_3 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.k;
                            if (((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$MessageCacheEntry) v4_3.get(v3_6)) != null) {
                                v4_3.remove(v3_6);
                                String v10_1 = p10.getThirdFriendId();
                                StringBuilder v0_3 = new StringBuilder();
                                v0_3.append("找到匹配消息并删除缓存: ");
                                v0_3.append(v3_6);
                                v0_3.append(", 发送人: ");
                                v0_3.append(v10_1);
                                com.yunke.util.j.a("MessageCache", v0_3.toString());
                                return 1;
                            }
                        }
                    }
                    String v10_7 = p10.getThirdFriendId();
                    StringBuilder v0_15 = new StringBuilder();
                    v0_15.append("未找到匹配消息内容，发送人: ");
                    v0_15.append(v10_7);
                    com.yunke.util.j.a("MessageCache", v0_15.toString());
                    return 0;
                } else {
                    String v10_3 = p10.getThirdFriendId();
                    StringBuilder v0_5 = new StringBuilder();
                    v0_5.append("找到匹配的wxAlias，发送人ID: ");
                    v0_5.append(v10_3);
                    com.yunke.util.j.a("MessageCache", v0_5.toString());
                    return 0;
                }
            } else {
                com.yunke.util.j.a("MessageCache", "消息列表为空，直接返回false");
                return 0;
            }
        } else {
            com.yunke.util.j.a("MessageCache", "发送人ID为空，直接返回false");
            return 0;
        }
    }

    public final boolean o()
    {
        return com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.b;
    }

    public final com.yunke.common.net.entity.PostAutoTaskLogCustomersModel p(com.yunke.common.net.entity.AddFriendItemEntity p1)
    {
        return 0;
    }

    public final com.yunke.common.net.entity.PostAutoTaskLogCustomersModel q(com.yunke.repository.db.table.AggregateChatModel p1)
    {
        return 0;
    }

    public final String r(int p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "contentStr");
        String v3 = 0;
        int v4_3 = com.yunke.helper.autoTask.AiGetAppSettingUtil.t(com.yunke.helper.autoTask.AiGetAppSettingUtil.a, 0, 1, 0);
        if ((v4_3 != 0) && (v4_3.length() != 0)) {
            boolean v1_2 = kotlin.text.StringsKt.split$default(v4_3, new String[] {","}), 0, 0, 6, 0);
            int v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_2, 10));
            boolean v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                v4_1.add(kotlin.text.StringsKt.trim(((String) v1_3.next())).toString());
            }
            boolean v1_5 = kotlin.collections.CollectionsKt.toSet(v4_1);
            if (p14 == 1) {
                v3 = "1";
            } else {
                if (p14 != 3) {
                    if (p14 == 34) {
                        if ((v3 == null) || (!v1_5.contains(v3))) {
                            return "";
                        } else {
                            if (p14 != 1) {
                                if (p14 != 3) {
                                    if (p14 != 34) {
                                        if (p14 == 43) {
                                            return "快速获取:用户发送了一段视频";
                                        } else {
                                            if (p14 == 47) {
                                                return "快速获取:用户发送了一个Emoji表情";
                                            } else {
                                                if ((p14 != 50) && (p14 != 64)) {
                                                    if (p14 == 1090519089) {
                                                        return "快速获取:用户发送了一个文件";
                                                    } else {
                                                        if ((p14 != 26) && (p14 != 27)) {
                                                            switch (p14) {
                                                                case 20:
                                                                case 21:
                                                                case 22:
                                                                case 20:
                                                                case 21:
                                                                case 22:
                                                                    break;
                                                                case 20:
                                                                case 21:
                                                                case 22:
                                                                    break;
                                                                default:
                                                                    return "";
                                                            }
                                                        }
                                                    }
                                                    return "快速获取:用户发送了一张图";
                                                }
                                            }
                                        }
                                    }
                                    return "快速获取:用户发送了一段语音";
                                }
                                return "快速获取:用户发送了一张图";
                            }
                        }
                        return p15;
                    } else {
                        if (p14 == 43) {
                            v3 = "43";
                        } else {
                            if ((p14 == 47) || ((p14 == 50) || (p14 == 64))) {
                            } else {
                                if (p14 == 1090519089) {
                                    v3 = "49";
                                } else {
                                    if ((p14 != 26) && (p14 != 27)) {
                                        switch (p14) {
                                            case 20:
                                            case 21:
                                            case 22:
                                            case 20:
                                            case 21:
                                            case 22:
                                                break;
                                            case 20:
                                            case 21:
                                            case 22:
                                                break;
                                            default:
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                v3 = "3";
            }
        } else {
            if (p14 != 1) {
                return "";
            }
        }
        return p15;
    }

    public final boolean s()
    {
        boolean v0_2 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.c();
        if (v0_2) {
            if (v0_2.g() != null) {
                boolean v2_2 = v0_2.g();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
                if (v2_2.booleanValue()) {
                    boolean v0_1 = v0_2.f();
                    if (v0_1) {
                        return com.yunke.common.utils.e.u(v0_1.getWorkStart(), v0_1.getWorkEnd());
                    } else {
                        return 0;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final boolean t(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "wxid");
        if (p7.length() != 0) {
            int v7_4 = ((com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$a) com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.h.get(p7));
            if ((v7_4 == 0) || ((System.currentTimeMillis() - v7_4.f()) >= 86400000)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean u(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wxid");
        if (p3.length() != 0) {
            if (((Long) com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.j.get(p3)) == null) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final void v(java.util.List p23, boolean p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "saveHistoryList");
        Class v1_5 = com.yunke.util.GsonUtils.a.d(p23);
        String v2_3 = new StringBuilder();
        v2_3.append("saveHistoryList===");
        v2_3.append(v1_5);
        com.yunke.util.j.a("NewMessageReceiver----", v2_3.toString());
        Class v1_2 = com.yunke.helper.autoTask.AiAutoDBUtil.a;
        String v2_1 = v1_2.o();
        Class v1_3 = v1_2.p();
        String v3_1 = new StringBuilder();
        v3_1.append("robotId===");
        v3_1.append(v2_1);
        com.yunke.util.j.a("postCommentHistory----", v3_1.toString());
        if (!android.text.TextUtils.isEmpty(v2_1)) {
            if (p24) {
                String v3_4 = p23.iterator();
                String v4_0 = 0;
                while (v3_4.hasNext()) {
                    v4_0 += ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v3_4.next()).getUnreads().size();
                }
                if (v4_0 > null) {
                    com.yunke.common.utils.b0.q("key_old_task", v4_0);
                }
            }
            this.N();
            String v3_7 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) kotlin.collections.CollectionsKt.firstOrNull(p23));
            String v4_3 = 0;
            if (v3_7 != null) {
                String v3_8 = v3_7.getTaskKey();
                if ((v3_8 != null) && (v3_8.length() > 0)) {
                    v4_3 = v3_8;
                }
            }
            int v5_4 = new android.content.Intent();
            v5_4.putExtra("type", 55);
            com.yunke.repository.model.GetCommentContentModel v7_2 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
            v7_2.setAnalysisType("13");
            v7_2.setRobotId(v2_1);
            v7_2.setRobotType(v1_3);
            v7_2.setTaskKey(v4_3);
            v7_2.setMsgReplys(p23);
            v5_4.putExtra("body", com.yunke.util.GsonUtils.a.d(v7_2));
            v5_4.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v5_4);
            return;
        } else {
            return;
        }
    }

    public final void x(String p11, String p12, String p13, long p14, int p16, int p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "contentStr");
        if ((!android.text.TextUtils.isEmpty(p12)) && (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "weixin"))) {
            if (com.yunke.helper.autoTask.AiGetAppSettingUtil.a.q()) {
                String v3_1 = this.r(p17, p13);
                int v5_6 = new StringBuilder();
                v5_6.append("content: ");
                v5_6.append(v3_1);
                v5_6.append("---");
                v5_6.append(p17);
                com.yunke.util.j.a("NewMessageReceiver", v5_6.toString());
                if ((!android.text.TextUtils.isEmpty(v3_1)) && (!kotlin.text.StringsKt.contains$default(v3_1, "，以上是打招呼的消息。", 0, 2, 0))) {
                    this.f(p11, p12, v3_1, p14, p16);
                    if (p16 == 0) {
                        if (this.s()) {
                            boolean v0_7 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.p0();
                            if ((v0_7) && (!v0_7.isEmpty())) {
                                java.util.Iterator v9 = v0_7.iterator();
                                while (v9.hasNext()) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v9.next()), "wechat")) {
                                        this.M(p11, p12, v3_1, p14);
                                        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.c.offer(new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d(p11, p12, v3_1, p14));
                                        if (com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.d.compareAndSet(0, 1)) {
                                            this.I();
                                            return;
                                        }
                                    }
                                    return;
                                }
                            }
                            this.g(new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d(p11, p12, v3_1, p14));
                            com.yunke.util.j.a("NewMessageReceiver", "托管类型列表中不包含wechat，消息已保存到未处理队列");
                        } else {
                            this.g(new com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil$d(p11, p12, v3_1, p14));
                            com.yunke.util.j.a("NewMessageReceiver", "未开启托管或不在工作时间内，消息已保存到未处理队列");
                            return;
                        }
                    } else {
                        this.h(p11, p12);
                        boolean v0_2 = new StringBuilder();
                        v0_2.append("用户主动发送消息，清理相关未处理消息: ");
                        v0_2.append(p11);
                        v0_2.append(" -> ");
                        v0_2.append(p12);
                        com.yunke.util.j.a("NewMessageReceiver", v0_2.toString());
                        return;
                    }
                }
            } else {
                com.yunke.util.j.a("NewMessageReceiver", "快速接收开关没有开启");
                return;
            }
        }
        return;
    }

    public final void y(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "saveHistoryList");
        Class v0_1 = com.yunke.util.GsonUtils.a;
        android.app.Application v1_2 = v0_1.d(p6);
        android.content.Intent v2_4 = new StringBuilder();
        v2_4.append("saveHistoryList===");
        v2_4.append(v1_2);
        com.yunke.util.j.a("postTiktokVideoCommentHistory----", v2_4.toString());
        android.content.Intent v2_2 = new android.content.Intent();
        v2_2.putExtra("type", 80);
        v2_2.putExtra("body", v0_1.d(p6));
        v2_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v2_2);
        return;
    }

    public final void z(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "saveHistoryList");
        Class v0_1 = com.yunke.util.GsonUtils.a;
        android.app.Application v1_2 = v0_1.d(p6);
        android.content.Intent v2_4 = new StringBuilder();
        v2_4.append("saveHistoryList===");
        v2_4.append(v1_2);
        com.yunke.util.j.a("postWechatVideoCommentHistory----", v2_4.toString());
        android.content.Intent v2_2 = new android.content.Intent();
        v2_2.putExtra("type", 77);
        v2_2.putExtra("body", v0_1.d(p6));
        v2_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v2_2);
        return;
    }
}
