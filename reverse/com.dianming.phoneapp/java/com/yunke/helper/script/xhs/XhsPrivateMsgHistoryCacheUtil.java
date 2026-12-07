package com.yunke.helper.script.xhs;
public final class XhsPrivateMsgHistoryCacheUtil {
    public static final com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil a = None;
    private static final String b = "XhsPrivateMsgCache";
    private static final long c = 2592000000;
    private static final java.util.concurrent.ConcurrentHashMap d;
    private static final com.google.gson.Gson e;
    public static final int f;

    static XhsPrivateMsgHistoryCacheUtil()
    {
        com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a = new com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil();
        com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.e = new com.google.gson.Gson();
        com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.f = 8;
        return;
    }

    private XhsPrivateMsgHistoryCacheUtil()
    {
        return;
    }

    private final boolean e(java.util.List p8, java.util.List p9)
    {
        if (!p9.isEmpty()) {
            if (p9.size() <= p8.size()) {
                int v0_2 = (p8.size() - p9.size());
                int v2_1 = p9.size();
                int v4 = 0;
                while (v4 < v2_1) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p8.get((v0_2 + v4)), p9.get(v4))) {
                        v4++;
                    } else {
                        return 0;
                    }
                }
                return 1;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    private final void h()
    {
        try {
            com.yunke.common.utils.b0.s("key_xhs_private_msg_history_cache", com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.e.toJson(com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d));
            return;
        } catch (String v0_2) {
            String v0_3 = v0_2.getMessage();
            String v1_2 = new StringBuilder();
            v1_2.append("回写私信历史缓存出错：");
            v1_2.append(v0_3);
            com.yunke.util.j.c("XhsPrivateMsgCache", v1_2.toString());
            return;
        }
    }

    public final String a(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "uid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mineId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "friendId");
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append(p2);
        v0_4.append("_");
        v0_4.append(p3);
        v0_4.append("_");
        v0_4.append(p4);
        return v0_4.toString();
    }

    public final boolean b(String p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "currentContents");
        String v0_7 = ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d.get(p5));
        if (v0_7 != null) {
            if (!p6.isEmpty()) {
                String v1_0 = v0_7.i();
                java.util.List v2_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_0, 10));
                String v1_1 = v1_0.iterator();
                while (v1_1.hasNext()) {
                    v2_2.add(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v1_1.next()).getContent());
                }
                boolean v6_1 = this.e(v2_2, p6);
                if ((v6_1) && (!v0_7.l())) {
                    v0_7.p(1);
                    v0_7.o(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.e(v0_7.i(), v0_7.m()));
                    v0_7.q(System.currentTimeMillis());
                    this.h();
                    String v0_4 = new StringBuilder();
                    v0_4.append("缓存归档（两次内容一致）：");
                    v0_4.append(p5);
                    com.yunke.util.j.a("XhsPrivateMsgCache", v0_4.toString());
                }
                return v6_1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        return ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d.get(p2));
    }

    public final java.util.Set d(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        java.util.Iterator v5_5 = ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d.get(p5));
        if (v5_5 != null) {
            java.util.HashSet v0_3 = new java.util.HashSet();
            String v1_1 = v5_5.i().iterator();
            while (v1_1.hasNext()) {
                int v2_4 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v1_1.next());
                if (v2_4.getContent().length() > 0) {
                    v0_3.add(v2_4.getContent());
                }
            }
            java.util.Iterator v5_2 = v5_5.m().iterator();
            while (v5_2.hasNext()) {
                String v1_4 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v5_2.next());
                if (v1_4.getContent().length() > 0) {
                    v0_3.add(v1_4.getContent());
                }
            }
            return v0_3;
        } else {
            return kotlin.collections.SetsKt.emptySet();
        }
    }

    public final void f()
    {
        com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d.clear();
        String v1_8 = com.yunke.common.utils.b0.h("key_xhs_private_msg_history_cache", "");
        if (v1_8 != null) {
            if (v1_8.length() != 0) {
                String v1_2 = ((java.util.concurrent.ConcurrentHashMap) com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.e.fromJson(v1_8, new com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$loadFromSp$type$1().getType()));
                if (v1_2 == null) {
                    return;
                } else {
                    StringBuilder v2_3 = System.currentTimeMillis();
                    java.util.Iterator v4_1 = v1_2.entrySet().iterator();
                    while (v4_1.hasNext()) {
                        if ((v2_3 - ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) ((java.util.Map$Entry) v4_1.next()).getValue()).n()) > 2592000000) {
                            v4_1.remove();
                        }
                    }
                    StringBuilder v2_4 = com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d;
                    v2_4.putAll(v1_2);
                    String v1_4 = v2_4.size();
                    StringBuilder v2_6 = new StringBuilder();
                    v2_6.append("加载私信历史缓存");
                    v2_6.append(v1_4);
                    v2_6.append("条");
                    com.yunke.util.j.a("XhsPrivateMsgCache", v2_6.toString());
                }
            } else {
            }
        }
        return;
    }

    public final int g(String p25, java.util.List p26, java.util.List p27)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "currentItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "newUnreads");
        int v0_2 = ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d.get(p25));
        if (v0_2 != 0) {
            if ((!p26.isEmpty()) || (!p27.isEmpty())) {
                java.util.List v2_4 = new java.util.HashSet();
                com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_5 = v0_2.i().iterator();
                while (v4_5.hasNext()) {
                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v5_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v4_5.next());
                    if (v5_1.getContent().length() > 0) {
                        v2_4.add(v5_1.getContent());
                    }
                }
                java.util.List v3_0 = p26.iterator();
                while (v3_0.hasNext()) {
                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v5_7 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v3_0.next());
                    if ((v5_7.getContent().length() > 0) && (!v2_4.contains(v5_7.getContent()))) {
                        v0_2.i().add(com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel.copy$default(v5_7, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0));
                        v2_4.add(v5_7.getContent());
                    }
                }
                v0_2.m().clear();
                java.util.List v2_6 = v0_2.m();
                java.util.List v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p27, 10));
                long v1_1 = p27.iterator();
                while (v1_1.hasNext()) {
                    v3_2.add(com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel.copy$default(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v1_1.next()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0));
                }
                v2_6.addAll(v3_2);
                v0_2.o(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.e(v0_2.i(), v0_2.m()));
                v0_2.q(System.currentTimeMillis());
                this.h();
                return v0_2.k();
            } else {
                return v0_2.k();
            }
        } else {
            return 0;
        }
    }

    public final void i(String p29, java.util.List p30, java.util.List p31, int p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "chatRecords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "unreads");
        if (p29.length() != 0) {
            if (!p30.isEmpty()) {
                java.util.List v3_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p30, 10));
                com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry v0_1 = p30.iterator();
                while (v0_1.hasNext()) {
                    v3_3.add(com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel.copy$default(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_1.next()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0));
                }
                com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry v0_2 = kotlin.collections.CollectionsKt.toMutableList(v3_3);
                java.util.List v3_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p31, 10));
                java.util.List v2_1 = p31.iterator();
                while (v2_1.hasNext()) {
                    v3_6.add(com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel.copy$default(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v2_1.next()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0));
                }
                com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.d.put(p29, new com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry(p29, v0_2, kotlin.collections.CollectionsKt.toMutableList(v3_6), p32, 0, System.currentTimeMillis()));
                this.h();
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }
}
