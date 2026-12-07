package com.yunke.helper.script.sendprivatemsg;
public final class GetMsgUtils {
    public static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils a;
    public static final int b;

    static GetMsgUtils()
    {
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils();
        return;
    }

    private GetMsgUtils()
    {
        return;
    }

    public static synthetic void b(com.yunke.helper.script.sendprivatemsg.GetMsgUtils p1, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p3, boolean p4, boolean p5, int p6, int p7, Object p8)
    {
        if ((p7 & 4) != 0) {
            p4 = 1;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 1;
        }
        p1.a(p2, p3, p4, p5, p6);
        return;
    }

    private final String c(com.yunke.rpa.uni.UiObject p11)
    {
        String v0_9 = p11.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
        String v2_0 = new kotlin.jvm.functions.Function1[2];
        v2_0[0] = com.yunke.helper.script.sendprivatemsg.GetMsgUtils$a.a;
        v2_0[1] = com.yunke.helper.script.sendprivatemsg.GetMsgUtils$b.a;
        String v0_1 = kotlin.collections.CollectionsKt.sortedWith(v0_9, kotlin.comparisons.ComparisonsKt.compareBy(v2_0));
        int v1_3 = new java.util.ArrayList();
        String v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            String v2_6 = ((com.yunke.rpa.uni.UiObject) v0_2.next()).Q0();
            if ((v2_6 == null) || (kotlin.text.StringsKt.isBlank(v2_6))) {
                v2_6 = 0;
            }
            if (v2_6 != null) {
                v1_3.add(v2_6);
            }
        }
        String v0_4 = kotlin.collections.CollectionsKt.joinToString$default(v1_3, "|", 0, 0, 0, 0, 0, 62, 0);
        if (!kotlin.text.StringsKt.isBlank(v0_4)) {
            return v0_4;
        } else {
            String v0_6 = new StringBuilder();
            int v1_6 = p11.Q0();
            String v2_3 = "";
            if (v1_6 == 0) {
                v1_6 = "";
            }
            v0_6.append(v1_6);
            v0_6.append(124);
            String v11_1 = p11.F();
            if (v11_1 != null) {
                v2_3 = v11_1;
            }
            v0_6.append(v2_3);
            String v11_2 = v0_6.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "StringBuilder().apply(builderAction).toString()");
            return v11_2;
        }
    }

    public static synthetic int f(com.yunke.helper.script.sendprivatemsg.GetMsgUtils p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.e(p1, p2);
    }

    private final boolean n(com.yunke.rpa.uni.UiObject p7, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p8)
    {
        int v7_4 = p7.o((p7.p() - 1));
        if (v7_4 != 0) {
            int v7_5 = this.c(v7_4);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_5, p8.g())) {
                p8.k(v7_5);
                p8.m(1);
            } else {
                p8.m((p8.i() + 1));
            }
            String v2_5 = com.yunke.helper.script.Script.a.n();
            int v3 = p8.i();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("底部标识=");
            v4_1.append(v7_5);
            v4_1.append(", repeatedBottomItemCount=");
            v4_1.append(v3);
            com.yunke.util.j.a(v2_5, v4_1.toString());
            if (p8.i() <= 3) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final boolean o(com.yunke.rpa.uni.UiObject p7, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p8)
    {
        int v7_1 = p7.o(0);
        if (v7_1 != 0) {
            int v7_5 = this.c(v7_1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_5, p8.h())) {
                p8.l(v7_5);
                p8.n(1);
            } else {
                p8.n((p8.j() + 1));
            }
            String v1_3 = com.yunke.helper.script.Script.a.n();
            int v3 = p8.j();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("顶部标识=");
            v4_1.append(v7_5);
            v4_1.append(", repeatedTopItemCount=");
            v4_1.append(v3);
            com.yunke.util.j.a(v1_3, v4_1.toString());
            if (p8.j() < 3) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static synthetic boolean r(com.yunke.helper.script.sendprivatemsg.GetMsgUtils p0, com.yunke.rpa.uni.UiObject p1, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        return p0.q(p1, p2, p3);
    }

    public static synthetic Object t(com.yunke.helper.script.sendprivatemsg.GetMsgUtils p0, com.yunke.rpa.uni.UiObject p1, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 1;
        }
        return p0.s(p1, p2, p3, p4);
    }

    private final Integer u(String p4)
    {
        int v0_0 = kotlin.text.StringsKt.toIntOrNull(p4);
        if (v0_0 == 0) {
            Integer v4_1 = kotlin.text.StringsKt.removeSuffix(p4, "+");
            if (v4_1.length() <= 0) {
                v4_1 = 0;
            } else {
                int v0_1 = 0;
                while (v0_1 < v4_1.length()) {
                    if (Character.isDigit(v4_1.charAt(v0_1))) {
                        v0_1++;
                    }
                }
            }
            if (v4_1 == null) {
                return 0;
            } else {
                return kotlin.text.StringsKt.toIntOrNull(v4_1);
            }
        } else {
            return Integer.valueOf(v0_0.intValue());
        }
    }

    public final void a(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p7, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p8, boolean p9, boolean p10, int p11)
    {
        int v2_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "historyModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        int v0_4 = com.yunke.helper.script.Script.a.n();
        boolean v1_15 = com.yunke.util.GsonUtils.a.d(p8);
        int v2_1 = new StringBuilder();
        v2_1.append("addComment----");
        v2_1.append(p9);
        v2_1.append("---");
        v2_1.append(p10);
        v2_1.append("---");
        v2_1.append(v1_15);
        com.yunke.util.j.a(v0_4, v2_1.toString());
        int v2_2 = p7.getUnreads();
        if (p11 != 1) {
            if ((v2_2 == 0) || (!v2_2.isEmpty())) {
                int v2_3 = v2_2.iterator();
                while (v2_3.hasNext()) {
                    boolean v3_5 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v2_3.next());
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_5.getContent(), p8.getContent())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v3_5.getGroupMemberNickName(), p8.getGroupMemberNickName())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v3_5.getGroupMemberCompanyName(), p8.getGroupMemberCompanyName())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v3_5.getQuoteMessageNickName(), p8.getQuoteMessageNickName())) && (kotlin.jvm.internal.Intrinsics.areEqual(v3_5.getQuoteInfo(), p8.getQuoteInfo())))))) {
                        v2_5 = 1;
                    }
                }
                v2_5 = 0;
            }
        } else {
            if ((v2_2 == 0) || (!v2_2.isEmpty())) {
                int v2_4 = v2_2.iterator();
                while (v2_4.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v2_4.next()).getContent(), p8.getContent())) {
                    }
                }
            }
        }
        if ((!p9) || (p10)) {
            boolean v10_1 = "assistant";
            if (p11 != 1) {
                java.util.Iterator v11_1 = p7.getUnreads();
                if ((v11_1 == null) || (!v11_1.isEmpty())) {
                    java.util.Iterator v11_2 = v11_1.iterator();
                    while (v11_2.hasNext()) {
                        boolean v1_3 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v11_2.next());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getContent(), p8.getContent())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getGroupMemberNickName(), p8.getGroupMemberNickName())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getGroupMemberCompanyName(), p8.getGroupMemberCompanyName())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getQuoteMessageNickName(), p8.getQuoteMessageNickName())) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getQuoteInfo(), p8.getQuoteInfo())))))) {
                            return;
                        }
                    }
                }
            } else {
                java.util.Iterator v11_3 = p7.getChatRecords();
                if ((v11_3 == null) || (!v11_3.isEmpty())) {
                    java.util.Iterator v11_4 = v11_3.iterator();
                    while (v11_4.hasNext()) {
                        boolean v1_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v11_4.next());
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_9.getContent(), p8.getContent())) {
                            String v4_11;
                            boolean v1_10 = v1_9.getRole();
                            if (!p9) {
                                v4_11 = "assistant";
                            } else {
                                v4_11 = "user";
                            }
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_10, v4_11)) {
                                return;
                            }
                        }
                    }
                }
            }
            if (v2_5 == 0) {
                if (p9) {
                    v10_1 = "user";
                }
                p8.setRole(v10_1);
                p7.getChatRecords().add(0, p8);
            }
        } else {
            if (v2_5 == 0) {
                p7.getUnreads().add(0, p8);
                return;
            }
        }
        return;
    }

    public final String d(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "textViews");
        if (!p6.isEmpty()) {
            String v0_3 = this.g(p6);
            if (v0_3 != null) {
                int v2_1 = this.u(v0_3.Q0());
                if (v2_1 == 0) {
                    return 0;
                } else {
                    int v2_2 = v2_1.intValue();
                    if (v2_2 > 0) {
                        StringBuilder v1_1 = new StringBuilder();
                        String v6_1 = p6.iterator();
                        while (v6_1.hasNext()) {
                            String v3_3;
                            String v3_2 = ((com.yunke.rpa.uni.UiObject) v6_1.next());
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2, v0_3)) {
                                v3_3 = v3_2.Q0();
                            } else {
                                String v3_5 = new StringBuilder();
                                v3_5.append(v2_2);
                                v3_5.append("条未读");
                                v3_3 = v3_5.toString();
                            }
                            v1_1.append(v3_3);
                            v1_1.append(",");
                        }
                        String v6_2 = v1_1.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "StringBuilder().apply(builderAction).toString()");
                        return v6_2;
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final int e(java.util.List p25, java.util.List p26)
    {
        int v2 = 0;
        if (((p25 != null) && (!p25.isEmpty())) || ((p26 != null) && (!p26.isEmpty()))) {
            int v4_1;
            if (p25 == null) {
                v4_1 = 0;
            } else {
                v4_1 = p25.size();
            }
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v5_0;
            if (p26 == null) {
                v5_0 = 0;
            } else {
                v5_0 = p26.size();
            }
            boolean v3_1 = new java.util.ArrayList((v4_1 + v5_0));
            if ((p25 != null) && (!p25.isEmpty())) {
                v3_1.addAll(p25);
            }
            if ((p26 != null) && (!p26.isEmpty())) {
                int v0_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p26, 10));
                int v1_2 = p26.iterator();
                while (v1_2.hasNext()) {
                    v0_3.add(com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel.copy$default(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v1_2.next()), 0, 0, 0, "user", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65527, 0));
                }
                v3_1.addAll(v0_3);
            }
            int v0_4 = v3_1.iterator();
            int v1_1 = 0;
            while (v0_4.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_4.next()).getRole(), "assistant")) {
                    v1_1++;
                }
                if (v1_1 >= 0) {
                    int v0_5 = v3_1.size();
                    int v4_0 = 0;
                    while (v1_1 < v0_5) {
                        boolean v6_4 = kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v3_1.get(v1_1)).getRole(), "assistant");
                        if ((!v6_4) && (v4_0 == 0)) {
                            v2++;
                        }
                        v1_1++;
                        v4_0 = (v6_4 ^ 1);
                    }
                } else {
                    return 0;
                }
            }
            v1_1 = -1;
        }
        return v2;
    }

    public final com.yunke.rpa.uni.UiObject g(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "textViews");
        if (!p4.isEmpty()) {
            java.util.Comparator v0_4 = new kotlin.jvm.functions.Function1[2];
            v0_4[0] = com.yunke.helper.script.sendprivatemsg.GetMsgUtils$c.a;
            v0_4[1] = com.yunke.helper.script.sendprivatemsg.GetMsgUtils$d.a;
            return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.maxWithOrNull(p4, kotlin.comparisons.ComparisonsKt.compareBy(v0_4)));
        } else {
            return 0;
        }
    }

    public final String h(java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "textViews");
        if (!p9.isEmpty()) {
            boolean v2_0;
            int v0_8 = p9.iterator();
            if (v0_8.hasNext()) {
                v2_0 = v0_8.next();
                if (v0_8.hasNext()) {
                    int v3_4 = ((com.yunke.rpa.uni.UiObject) v2_0).l().top;
                    do {
                        int v4_4 = v0_8.next();
                        int v5_4 = ((com.yunke.rpa.uni.UiObject) v4_4).l().top;
                        if (v3_4 > v5_4) {
                            v2_0 = v4_4;
                            v3_4 = v5_4;
                        }
                    } while(v0_8.hasNext());
                }
            } else {
                v2_0 = 0;
            }
            boolean v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
            if (v2_1) {
                int v0_2 = v2_1.l();
                boolean v2_3 = new java.util.ArrayList();
                Object v9_1 = p9.iterator();
                while (v9_1.hasNext()) {
                    int v3_10 = v9_1.next();
                    int v4_9 = ((com.yunke.rpa.uni.UiObject) v3_10).l();
                    int v5_7 = (Math.min(v4_9.bottom, v0_2.bottom) - Math.max(v4_9.top, v0_2.top));
                    if ((v5_7 > 0) && ((v5_7 * 2) > Math.min((v4_9.bottom - v4_9.top), (v0_2.bottom - v0_2.top)))) {
                        v2_3.add(v3_10);
                    }
                }
                Object v9_3;
                int v4_6 = v2_3.iterator();
                if (v4_6.hasNext()) {
                    v9_3 = v4_6.next();
                    if (v4_6.hasNext()) {
                        int v0_7 = ((com.yunke.rpa.uni.UiObject) v9_3).l().left;
                        do {
                            boolean v2_4 = v4_6.next();
                            int v3_9 = ((com.yunke.rpa.uni.UiObject) v2_4).l().left;
                            if (v0_7 > v3_9) {
                                v9_3 = v2_4;
                                v0_7 = v3_9;
                            }
                        } while(v4_6.hasNext());
                    }
                } else {
                    v9_3 = 0;
                }
                Object v9_4 = ((com.yunke.rpa.uni.UiObject) v9_3);
                if (v9_4 != null) {
                    Object v9_5 = v9_4.Q0();
                    if ((v9_5 != null) && (!kotlin.text.StringsKt.isBlank(v9_5))) {
                        return v9_5;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean i(boolean p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "historyModel");
        if ((p2 != 0) && (p3.getUnreads().size() < p4)) {
            return 1;
        } else {
            return 0;
        }
    }

    public final boolean j(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "historyModel");
        int v0_3 = p2.getUnreads().size();
        int v2_5 = p2.getChatRecords().size();
        if ((p3 <= 10) && ((v0_3 + v2_5) < 10)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean k(boolean p1, boolean p2)
    {
        if ((p1 == 0) || (!p2)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean l(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p2)
    {
        if (p2 != 0) {
            if (p2.getUnreads().size() > 0) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final boolean m(com.yunke.rpa.uni.UiObject p2, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "state");
        return this.n(p2, p3);
    }

    public final boolean p(com.yunke.rpa.uni.UiObject p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "listView");
        return com.yunke.rpa.uni.UiObject.B0(p4, 0, 0, 2, 0);
    }

    public final boolean q(com.yunke.rpa.uni.UiObject p3, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "listView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "state");
        boolean v4_1 = this.o(p3, p4);
        if (!v4_1) {
            if (p5 != null) {
                p3.z0();
            }
            com.yunke.rpa.api.By.a.P0(1500);
        }
        com.yunke.rpa.api.By v3_2 = com.yunke.helper.script.Script.a.n();
        String v5_1 = (v4_1 ^ 1);
        long v0_3 = new StringBuilder();
        v0_3.append("index==0----滚动-");
        v0_3.append(v5_1);
        com.yunke.util.j.a(v3_2, v0_3.toString());
        return (v4_1 ^ 1);
    }

    public final Object s(com.yunke.rpa.uni.UiObject p5, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p6, boolean p7, kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendprivatemsg.GetMsgUtils$e)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$e(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$e) p8);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$e) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$e) p8).d = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1;
        Boolean v5_2;
        StringBuilder v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v6_1 = this.o(p5, p6);
            if (v6_1 == null) {
                if (p7 != 0) {
                    p5.z0();
                }
                v0_2.a = v6_1;
                v0_2.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                    v5_2 = v6_1;
                    v6_1 = v5_2;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v5_2 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        Boolean v5_6 = com.yunke.helper.script.Script.a.n();
        long v7_2 = (v6_1 ^ 1);
        StringBuilder v8_3 = new StringBuilder();
        v8_3.append("index==0----滚动-");
        v8_3.append(v7_2);
        com.yunke.util.j.a(v5_6, v8_3.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v6_1 ^ 1));
    }

    public final void v(com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        p2.k("");
        p2.m(0);
        return;
    }

    public final void w(com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        p2.l("");
        p2.n(0);
        return;
    }

    public final boolean x(com.yunke.rpa.uni.UiObject p2, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "state");
        boolean v3_1 = this.m(p2, p3);
        if (!v3_1) {
            p2.C0();
        }
        return (v3_1 ^ 1);
    }

    public final Object y(com.yunke.rpa.uni.UiObject p1, com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState p2, kotlin.coroutines.Continuation p3)
    {
        boolean v2_1 = this.m(p1, p2);
        if (!v2_1) {
            p1.C0();
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v2_1 ^ 1));
    }
}
