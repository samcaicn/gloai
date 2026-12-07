package com.yunke.helper.script.xhs;
public final class XhsCombinedPrivateMsgGetStage {
    public static final com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage a = None;
    private static final int b = 120;
    private static final int c = 10;
    private static final int d = 2;
    private static final int e = 60;
    private static final int f = 3;
    private static final java.util.List g;
    private static java.util.List h;
    private static com.yunke.repository.model.TiktokSendActionModel i;
    private static com.yunke.repository.model.TiktokSendActionModel j;
    private static boolean k;
    private static String l;
    private static String m;
    private static boolean n;
    private static long o;
    private static boolean p;
    private static boolean q;
    private static int r;
    private static boolean s;
    private static int t;
    public static final int u;

    static XhsCombinedPrivateMsgGetStage()
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.a = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage();
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.g = kotlin.collections.CollectionsKt.listOf(new String[] {"今天的招呼次数已经用完啦", "由于对方隐私设置，你无法发送消息", "由于对方的权限设置，你无法向 TA 发送消息", "对方关注或者回复你之前，每天只能发1条消息～", "对方账号异常，已被限制登录，消息无法送达"}));
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h = new java.util.ArrayList();
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.l = "";
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.m = "";
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.q = 1;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.u = 8;
        return;
    }

    private XhsCombinedPrivateMsgGetStage()
    {
        return;
    }

    public static final synthetic Object A(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.t0(p1, p2, p3, p4);
    }

    public static final synthetic Object B(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v0(p1);
    }

    private final Object C(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p4, kotlin.coroutines.Continuation p5)
    {
        int v5_0 = p3.getUnreads();
        if ((v5_0 == 0) || (!v5_0.isEmpty())) {
            int v5_2 = v5_0.iterator();
            while (v5_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v5_2.next()).getContent(), p4.getContent())) {
                }
            }
            p3.getUnreads().add(0, p4);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object D(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        java.util.List v4_0 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h;
        if ((v4_0 == null) || (!v4_0.isEmpty())) {
            java.util.List v4_2 = v4_0.iterator();
            while (v4_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v4_2.next()).getThirdFriendId(), p3.getThirdFriendId())) {
                }
            }
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h.add(p3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final String E(String p6)
    {
        String v1 = "";
        if (!android.text.TextUtils.isEmpty(p6)) {
            com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil v0_1 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
            if (v0_1 != null) {
                com.yunke.repository.model.TiktokSendActionModel v3 = 0;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v0_1 = 0;
                }
                if (!android.text.TextUtils.isEmpty(v0_1.getId())) {
                    try {
                        com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil v0_6 = kotlin.Result.constructor-impl(com.yunke.login.l0.C().userId);
                    } catch (com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil v0_7) {
                        v0_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
                    }
                    if (kotlin.Result.isFailure-impl(v0_6)) {
                        v0_6 = 0;
                    }
                    com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil v0_9 = ((String) v0_6);
                    if (v0_9 != null) {
                        v1 = v0_9;
                    }
                    com.yunke.repository.model.TiktokSendActionModel v4_1 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                    if (v4_1 != null) {
                        v3 = v4_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    }
                    return com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a.a(v1, v3.getId(), p6);
                }
            }
            return "";
        } else {
            return "";
        }
    }

    private final Object F(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p25, String p26, kotlin.coroutines.Continuation p27)
    {
        Object v2_1;
        if (!(p27 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$b)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$b(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$b) p27);
            StringBuilder v3_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$b) p27).i;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$b) p27).i = (v3_4 - -2147483648);
            }
        }
        Object v2_5;
        Boolean v14_0;
        int v5_13;
        int v27_1;
        int v16;
        String v4_14;
        int v15_3;
        int v5_0;
        int v15_4;
        Boolean v11_0;
        int v5_1;
        Boolean v11_1;
        String v4_0;
        Object v1_1;
        StringBuilder v6_5;
        String v4_1;
        Boolean v11_4;
        com.yunke.rpa.uni.UiObject v13_1;
        StringBuilder v6_9;
        com.yunke.rpa.uni.UiObject v13_2;
        Object v1_3 = v2_1.g;
        StringBuilder v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v6_8 = -1;
        switch (v2_1.i) {
            case 0:
                v27_1 = 0;
                kotlin.ResultKt.throwOnFailure(v1_3);
                Object v1_34 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                v2_1.a = this;
                v4_14 = p25;
                v2_1.b = p25;
                v5_13 = p26;
                v2_1.c = p26;
                v2_1.i = 1;
                v1_3 = v1_34.l0(2000, v2_1);
                if (v1_3 != v3_1) {
                    v11_4 = this;
                    Object v1_35 = ((com.yunke.rpa.uni.UiObject) v1_3);
                    if (v1_35 != null) {
                        v11_0 = v5_13;
                        v5_0 = v11_4;
                        v14_0 = v1_35;
                        v1_1 = v4_14;
                        v4_0 = (v1_35.p() - 1);
                        if (v6_8 >= v4_0) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v27_1);
                        } else {
                            com.yunke.rpa.uni.UiObject v13_0 = v14_0.o(v4_0);
                            if ((v13_0 == null) || (!v13_0.isVisibleToUser())) {
                                v15_3 = v27_1;
                                v16 = v6_8;
                            } else {
                                int v15_2 = com.yunke.rpa.api.By.a;
                                v16 = v6_8;
                                long v7_3 = v13_0.N(v15_2.q("android.widget.ImageView").x("头像").w0(1));
                                if (v7_3 != 0) {
                                    v13_1 = v7_3;
                                } else {
                                    StringBuilder v6_3 = v13_0.N(v15_2.q("android.widget.ImageView").w0(1));
                                    if (v6_3 != null) {
                                        v13_1 = v6_3;
                                    } else {
                                        v15_3 = v27_1;
                                    }
                                }
                                v2_1.a = v5_0;
                                v2_1.b = v1_1;
                                v2_1.c = v11_0;
                                v2_1.d = v14_0;
                                v2_1.e = v13_1;
                                v2_1.f = v4_0;
                                v2_1.i = 2;
                                StringBuilder v6_4 = v5_0.b0(v13_1, v2_1);
                                if (v6_4 != v3_1) {
                                    v11_1 = v1_1;
                                    v1_3 = v6_4;
                                    v6_5 = v5_0;
                                    v5_1 = v4_0;
                                    v4_1 = v11_0;
                                    String v17_1 = v13_1;
                                    if (!((Boolean) v1_3).booleanValue()) {
                                        v15_3 = v27_1;
                                        long v7 = 2000;
                                        v1_1 = v11_1;
                                        v11_0 = v4_1;
                                        v4_0 = v5_1;
                                        v5_0 = v6_5;
                                    } else {
                                        Object v1_7 = com.yunke.helper.script.Script.a.n();
                                        int v5_2 = v17_1.l();
                                        StringBuilder v6_7 = new StringBuilder();
                                        v6_7.append("点击头像==");
                                        v6_7.append(v5_2);
                                        v6_7.append("----");
                                        com.yunke.util.j.a(v1_7, v6_7.toString());
                                        v2_1.a = v11_1;
                                        v2_1.b = v4_1;
                                        v2_1.c = 0;
                                        v2_1.d = 0;
                                        v2_1.e = 0;
                                        v2_1.i = 3;
                                        Object v20 = v2_1;
                                        if (com.yunke.rpa.uni.UiObject.w(v17_1, 0, 0, v20, 2, 0) != v3_1) {
                                            v6_9 = v11_1;
                                            v2_1 = v20;
                                            v2_1.a = v6_9;
                                            v2_1.b = v4_1;
                                            v2_1.i = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                Object v1_14 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                                                v2_1.a = v6_9;
                                                v2_1.b = v4_1;
                                                v13_2 = 5;
                                                v2_1.i = 5;
                                                v1_3 = v1_14.l0(3000, v2_1);
                                                if (v1_3 != v3_1) {
                                                    Object v1_15 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                    if (v1_15 == null) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "头像查询id==失败");
                                                        v15_4 = 0;
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                        v2_1.a = 0;
                                                        v2_1.b = 0;
                                                        v2_1.i = 7;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v15_4);
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        Object v1_23 = v1_15.Q0().substring(v13_2);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_23, "this as java.lang.String).substring(startIndex)");
                                                        Object v1_25 = kotlin.text.StringsKt.trim(v1_23).toString();
                                                        v6_9.setThirdFriendId(v1_25);
                                                        v6_9.setThirdFriendNickName(v4_1);
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v27_1, v27_1, 2, 0);
                                                        v2_1.a = v1_25;
                                                        v2_1.b = 0;
                                                        v2_1.i = 6;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                            v2_5 = v1_25;
                                                            Object v1_27 = com.yunke.helper.script.Script.a.n();
                                                            StringBuilder v3_3 = new StringBuilder();
                                                            v3_3.append("头像查询id==");
                                                            v3_3.append(v2_5);
                                                            com.yunke.util.j.a(v1_27, v3_3.toString());
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v27_1);
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v27_1 = 0;
                String v4_12 = ((String) v2_1.c);
                int v5_12 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.b);
                v11_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_13 = v4_12;
                v4_14 = v5_12;
                break;
            case 2:
                String v4_10 = v2_1.f;
                v13_1 = ((com.yunke.rpa.uni.UiObject) v2_1.e);
                v14_0 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                int v15_6 = ((String) v2_1.c);
                v27_1 = 0;
                v11_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.b);
                int v5_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v16 = -1;
                v6_5 = v5_10;
                v5_1 = v4_10;
                v4_1 = v15_6;
                break;
            case 3:
                v4_1 = ((String) v2_1.b);
                v6_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v27_1 = 0;
                break;
            case 4:
                v4_1 = ((String) v2_1.b);
                v6_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v27_1 = 0;
                break;
            case 5:
                v4_1 = ((String) v2_1.b);
                v6_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v27_1 = 0;
                v13_2 = 5;
                break;
            case 6:
                v2_5 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_27 = com.yunke.helper.script.Script.a.n();
                v3_3 = new StringBuilder();
                v3_3.append("头像查询id==");
                v3_3.append(v2_5);
                com.yunke.util.j.a(v1_27, v3_3.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_4 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v15_4);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v4_0--;
        v27_1 = v15_3;
        v6_8 = v16;
    }

    private final Object G(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.t;
            if (v1_1 == null) {
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.t = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object H(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p19, String p20, kotlin.coroutines.Continuation p21)
    {
        StringBuilder v3_1;
        if (!(p21 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$c)) {
            v3_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$c(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$c) p21);
            Object v4_12 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$c) p21).g;
            if ((v4_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$c) p21).g = (v4_12 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$c v7 = v3_1;
        Object v1_1;
        Object v5_3;
        Object v2_20;
        Object v1_23;
        String v21_1;
        Object v1_11;
        Object v2_0;
        Object v4_13;
        Object v1_6;
        Object v4_0;
        Object v2_3 = v7.e;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_3);
                Object v2_23 = com.yunke.rpa.api.By.a.R0(p20).w0(1);
                v7.a = this;
                v7.b = p19;
                v7.c = p20;
                v7.g = 1;
                Object v2_24 = v2_23.l0(2000, v7);
                if (v2_24 != v3_2) {
                    v2_20 = p20;
                    v1_23 = p19;
                    v4_13 = v2_24;
                    v5_3 = this;
                    Object v4_15 = ((com.yunke.rpa.uni.UiObject) v4_13);
                    if (v4_15 == null) {
                        v21_1 = 1;
                        v4_0 = v1_23;
                        v1_6 = v2_20;
                        v2_0 = 0;
                        if (v2_0 != null) {
                            Object v2_2 = com.yunke.helper.script.Script.a.n();
                            String v6_5 = new StringBuilder();
                            v6_5.append("查询名称==");
                            v6_5.append(v1_6);
                            com.yunke.util.j.a(v2_2, v6_5.toString());
                            Object v2_6 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                            v7.a = v5_3;
                            v7.b = v4_0;
                            v7.c = v1_6;
                            v7.g = 5;
                            v2_3 = v2_6.l0(2000, v7);
                            if (v2_3 != v3_2) {
                                Object v2_7 = ((com.yunke.rpa.uni.UiObject) v2_3);
                                if (v2_7 == null) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查询id==失败");
                                    v7.a = 0;
                                    v7.b = 0;
                                    v7.c = 0;
                                    v7.g = 7;
                                    Object v1_7 = v5_3.F(v4_0, v1_6, v7);
                                    if (v1_7 != v3_2) {
                                        return v1_7;
                                    } else {
                                    }
                                } else {
                                    Object v2_13 = v2_7.Q0().substring(5);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_13, "this as java.lang.String).substring(startIndex)");
                                    Object v2_15 = kotlin.text.StringsKt.trim(v2_13).toString();
                                    v4_0.setThirdFriendId(v2_15);
                                    v4_0.setThirdFriendNickName(v1_6);
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v7.a = v2_15;
                                    v7.b = 0;
                                    v7.c = 0;
                                    v7.g = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                        v1_11 = v2_15;
                                        Object v2_17 = com.yunke.helper.script.Script.a.n();
                                        StringBuilder v3_4 = new StringBuilder();
                                        v3_4.append("查询id==");
                                        v3_4.append(v1_11);
                                        com.yunke.util.j.a(v2_17, v3_4.toString());
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            v7.a = 0;
                            v7.b = 0;
                            v7.c = 0;
                            v7.g = 4;
                            Object v1_14 = v5_3.F(v4_0, v1_6, v7);
                            if (v1_14 != v3_2) {
                                return v1_14;
                            } else {
                            }
                        }
                    } else {
                        v7.a = v5_3;
                        v7.b = v1_23;
                        v7.c = v2_20;
                        v7.d = v4_15;
                        v7.g = 2;
                        if (com.yunke.rpa.uni.UiObject.w(v4_15, 0, 0, v7, 2, 0) != v3_2) {
                            v4_0 = v1_23;
                            v1_1 = v4_15;
                            String v6_2 = com.yunke.helper.script.Script.a;
                            String v8_2 = v6_2.n();
                            int v9_3 = new StringBuilder();
                            v21_1 = 1;
                            v9_3.append("点击名称111==");
                            v9_3.append(v1_1);
                            v9_3.append("----");
                            com.yunke.util.j.a(v8_2, v9_3.toString());
                            String v6_3 = v6_2.n();
                            String v8_4 = new StringBuilder();
                            v8_4.append("点击名称==");
                            v8_4.append(v2_20);
                            v8_4.append("----");
                            com.yunke.util.j.a(v6_3, v8_4.toString());
                            v7.a = v5_3;
                            v7.b = v4_0;
                            v7.c = v2_20;
                            v7.d = 0;
                            v7.g = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                v1_6 = v2_20;
                                v2_0 = kotlin.Unit.INSTANCE;
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                Object v1_22 = ((String) v7.c);
                Object v4_11 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v7.b);
                v5_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_20 = v1_22;
                v1_23 = v4_11;
                v4_13 = v2_3;
                break;
            case 2:
                v1_1 = ((com.yunke.rpa.uni.UiObject) v7.d);
                Object v4_9 = ((String) v7.c);
                Object v5_8 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v7.b);
                String v6_11 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_20 = v4_9;
                v4_0 = v5_8;
                v5_3 = v6_11;
                break;
            case 3:
                v1_6 = ((String) v7.c);
                v4_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v7.b);
                v5_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v21_1 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return v2_3;
            case 5:
                v1_6 = ((String) v7.c);
                v4_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v7.b);
                v5_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v21_1 = 1;
                break;
            case 6:
                v1_11 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v21_1 = 1;
                v2_17 = com.yunke.helper.script.Script.a.n();
                v3_4 = new StringBuilder();
                v3_4.append("查询id==");
                v3_4.append(v1_11);
                com.yunke.util.j.a(v2_17, v3_4.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
            case 7:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return v2_3;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    private final Object I(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$d)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$d(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$d) p11);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$d) p11).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$d) p11).c = (v1_2 - -2147483648);
            }
        }
        Boolean v11_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_5 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1);
            v0_2.c = 1;
            v11_1 = v11_5.l0(200, v0_2);
            if (v11_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v11_1);
            }
        }
        Boolean v11_8 = ((com.yunke.rpa.uni.UiObject) v11_1);
        if (v11_8 == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, v11_8.unwrap(), 0, 0, 4, 0);
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object J(String p4, kotlin.coroutines.Continuation p5)
    {
        int v0_1 = 0;
        String v2_1 = 0;
        Integer v4_5 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(\\d+)条未读"), p4, 0, 2, 0);
        if (v4_5 != null) {
            Integer v4_1 = v4_5.getGroupValues();
            if (v4_1 != null) {
                v2_1 = ((String) kotlin.collections.CollectionsKt.getOrNull(v4_1, 1));
            }
        }
        if (v2_1 != null) {
            Integer v4_3 = kotlin.text.StringsKt.toIntOrNull(v2_1);
            if (v4_3 != null) {
                v0_1 = v4_3.intValue();
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_1);
    }

    private final void K(java.util.List p3)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_2 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v3_1.next());
            if (com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.l.length() > 0) {
                v0_2.setTaskType(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.l);
            }
            if (com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.m.length() > 0) {
                v0_2.setTaskKey(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.m);
            }
        }
        return;
    }

    private final Object L(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$e)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$e(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$e) p7);
            int v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$e) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$e) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            com.yunke.rpa.uni.UiObject v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
            if (v7_10 != null) {
                return v7_10;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final String M(java.util.List p11)
    {
        java.util.Iterator v11_1 = p11.iterator();
        while (v11_1.hasNext()) {
            String v0_0 = kotlin.text.StringsKt.replace$default(((com.yunke.rpa.uni.UiObject) v11_1.next()).Q0(), " ", "", 0, 4, 0);
            if (v0_0.length() != 0) {
                java.util.Iterator v2_3 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.g.iterator();
                while (v2_3.hasNext()) {
                    String v4_2 = ((String) v2_3.next());
                    if (kotlin.text.StringsKt.contains$default(v0_0, kotlin.text.StringsKt.replace$default(v4_2, " ", "", 0, 4, 0), 0, 2, 0)) {
                        return v4_2;
                    }
                }
            }
        }
        return 0;
    }

    private final void N(com.yunke.rpa.uni.UiObject p6)
    {
        String v6_6;
        String v6_1 = p6.l();
        StringBuilder v1_0 = (((float) v6_1.top) + (((float) v6_1.height()) * 1061997773));
        String v2_3 = (((float) v6_1.top) + (((float) v6_1.height()) * 1045220557));
        String v6_5 = com.yunke.helper.accessibility.n.h1(((float) v6_1.centerX()), v1_0, ((float) v6_1.centerX()), v2_3);
        String v0_1 = com.yunke.helper.script.Script.a.n();
        if (v6_5 == null) {
            v6_6 = "派发失败";
        } else {
            v6_6 = "已派发";
        }
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append("手势上滑");
        v3_3.append(v6_6);
        v3_3.append("：y ");
        v3_3.append(v1_0);
        v3_3.append(" -> ");
        v3_3.append(v2_3);
        com.yunke.util.j.a(v0_1, v3_3.toString());
        return;
    }

    private final Object O(String p33, int p34, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p35, kotlin.coroutines.Continuation p36)
    {
        java.util.List v2_3;
        if (!(p36 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$f)) {
            v2_3 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$f(this, p36);
        } else {
            v2_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$f) p36);
            java.util.ArrayList v3_27 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$f) p36).i;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$f) p36).i = (v3_27 - -2147483648);
            }
        }
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v12_1;
        java.util.ArrayList v3_29;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_27;
        java.util.List v2_45;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v0_14;
        java.util.List v2_35;
        java.util.ArrayList v3_21;
        String v11_8;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$f v5_0 = v2_3;
        Object v1_2 = v5_0.g;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_16 = v5_0.i;
        if (v2_16 == null) {
            Object v1_4;
            kotlin.ResultKt.throwOnFailure(v1_2);
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v12_0 = com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.a.b(p35.getThirdFriendId());
            if (v12_0 == null) {
                v1_4 = "";
            } else {
                v1_4 = this.E(p35.getThirdFriendId());
            }
            java.util.List v2_43;
            if (v1_4.length() != 0) {
                v2_43 = com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a.c(v1_4);
            } else {
                v2_43 = 0;
            }
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v13_8;
            if (v2_43 != null) {
                v13_8 = 0;
            } else {
                v13_8 = 1;
            }
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_23;
            if (v2_43 != null) {
                v4_23 = com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a.d(v1_4);
            } else {
                v4_23 = kotlin.collections.SetsKt.emptySet();
            }
            String v11_7 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a(v12_0, v13_8, v4_23, 0, 0, 0, 0, 120, 0);
            v5_0.a = this;
            v5_0.b = p35;
            v5_0.c = v1_4;
            v5_0.d = v2_43;
            v5_0.e = v11_7;
            v5_0.f = v12_0;
            v5_0.i = 1;
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v13_9 = v2_43;
            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_26 = v11_7;
            v11_8 = v1_4;
            v1_2 = this.Q(p33, p34, p35, v4_26, v5_0);
            if (v1_2 != v6) {
                v0_14 = this;
                v3_29 = v4_26;
                v2_45 = v12_0;
                v4_27 = v13_9;
                v12_1 = p35;
                Object v1_1 = ((Boolean) v1_2).booleanValue();
                if (v11_8.length() != 0) {
                    if (v1_1 != null) {
                        if (v4_27 != null) {
                            java.util.List v2_6 = v3_29.j().subList(0, kotlin.ranges.RangesKt.coerceAtLeast((v3_29.j().size() - v3_29.p()), 0));
                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v13_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_6, 10));
                            int v15_1 = v2_6.iterator();
                            while (v15_1.hasNext()) {
                                v13_3.add(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v15_1.next()).getContent());
                            }
                            if (!com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a.b(v11_8, v13_3)) {
                                v12_1.setRoundNum(com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a.g(v11_8, v2_6, v12_1.getUnreads()));
                            } else {
                                v12_1.setRoundNum(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.e(v4_27.i(), v4_27.m()));
                            }
                            java.util.List v2_14;
                            java.util.List v2_11 = com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a.c(v11_8);
                            if (v2_11 == null) {
                                v2_14 = new java.util.ArrayList();
                            } else {
                                java.util.List v2_12 = v2_11.i();
                                if (v2_12 == null) {
                                } else {
                                    java.util.ArrayList v3_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_12, 10));
                                    java.util.List v2_13 = v2_12.iterator();
                                    while (v2_13.hasNext()) {
                                        v3_7.add(com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel.copy$default(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v2_13.next()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0));
                                    }
                                    v2_14 = kotlin.collections.CollectionsKt.toMutableList(v3_7);
                                    if (v2_14 == null) {
                                    }
                                }
                            }
                            v12_1.setChatRecords(v2_14);
                        } else {
                            v12_1.setRoundNum(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.e(v12_1.getChatRecords(), v12_1.getUnreads()));
                            com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a.i(v11_8, v12_1.getChatRecords(), v12_1.getUnreads(), v12_1.getRoundNum());
                            java.util.List v2_22 = com.yunke.helper.script.Script.a.n();
                            java.util.ArrayList v3_11 = v12_1.getRoundNum();
                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_9 = new StringBuilder();
                            v4_9.append("私信历史缓存新建（待定）：");
                            v4_9.append(v11_8);
                            v4_9.append("，轮次=");
                            v4_9.append(v3_11);
                            com.yunke.util.j.a(v2_22, v4_9.toString());
                        }
                    } else {
                        v12_1.setRoundNum(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.e(v12_1.getChatRecords(), v12_1.getUnreads()));
                        java.util.List v2_26 = com.yunke.helper.script.Script.a.n();
                        java.util.ArrayList v3_14 = v12_1.getRoundNum();
                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_12 = new StringBuilder();
                        v4_12.append("抓取提前结束（中断/异常），不写缓存，轮次现算=");
                        v4_12.append(v3_14);
                        com.yunke.util.j.a(v2_26, v4_12.toString());
                    }
                } else {
                    if (v2_45 == null) {
                        v12_1.setRoundNum(-1);
                        java.util.List v2_29 = com.yunke.helper.script.Script.a.n();
                        java.util.ArrayList v3_16 = v12_1.getThirdFriendNickName();
                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_13 = v12_1.getThirdFriendId();
                        String v11_3 = new StringBuilder();
                        v11_3.append(v3_16);
                        v11_3.append("非拓客成功客户(");
                        v11_3.append(v4_13);
                        v11_3.append(")，走原10条逻辑，roundNum=-1");
                        com.yunke.util.j.a(v2_29, v11_3.toString());
                    } else {
                        v12_1.setRoundNum(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.e(v12_1.getChatRecords(), v12_1.getUnreads()));
                    }
                }
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v0_1 = v0_14.w0(v12_1);
                if (v1_1 != null) {
                    if (v12_1.getUnreads().size() > 0) {
                        v5_0.a = v12_1;
                        v5_0.b = 0;
                        v5_0.c = 0;
                        v5_0.d = 0;
                        v5_0.e = 0;
                        v5_0.f = v1_1;
                        v5_0.i = 2;
                        if (v0_1.D(v12_1, v5_0) != v6) {
                            v2_35 = v1_1;
                            v3_21 = v12_1;
                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v0_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            Object v1_5 = v3_21.getThirdFriendNickName();
                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_17 = new StringBuilder();
                            v4_17.append(v1_5);
                            v4_17.append("获取消息完成");
                            v0_6.f(v4_17.toString());
                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v0_7 = com.yunke.helper.script.Script.a;
                            Object v1_8 = v0_7.n();
                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v4_18 = v3_21.getThirdFriendNickName();
                            int v7_2 = v3_21.getRoundNum();
                            String v11_5 = new StringBuilder();
                            v11_5.append(v4_18);
                            v11_5.append("获取消息完成，轮次=");
                            v11_5.append(v7_2);
                            com.yunke.util.j.a(v1_8, v11_5.toString());
                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v0_8 = v0_7.n();
                            Object v1_11 = com.yunke.util.GsonUtils.a.d(v3_21);
                            java.util.ArrayList v3_26 = new StringBuilder();
                            v3_26.append("获取内容实体---");
                            v3_26.append(v1_11);
                            com.yunke.util.j.a(v0_8, v3_26.toString());
                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                            v5_0.a = 0;
                            v5_0.b = 0;
                            v5_0.c = 0;
                            v5_0.d = 0;
                            v5_0.e = 0;
                            v5_0.f = v2_35;
                            v5_0.i = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v5_0) == v6) {
                                return v6;
                            }
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_35);
                        }
                    }
                } else {
                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v0_4 = com.yunke.helper.script.Script.a.n();
                    java.util.List v2_36 = v12_1.getThirdFriendNickName();
                    java.util.ArrayList v3_23 = new StringBuilder();
                    v3_23.append("抓取提前结束（中断/异常），");
                    v3_23.append(v2_36);
                    v3_23.append("半截记录丢弃不提交");
                    com.yunke.util.j.a(v0_4, v3_23.toString());
                }
                v2_35 = v1_1;
            }
        } else {
            if (v2_16 == 1) {
                v2_45 = v5_0.f;
                v3_29 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v5_0.e);
                v4_27 = ((com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil$CacheEntry) v5_0.d);
                v11_8 = ((String) v5_0.c);
                v12_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v5_0.b);
                com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v13_11 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_14 = v13_11;
            } else {
                if (v2_16 == 2) {
                    v2_35 = v5_0.f;
                    v3_21 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v5_0.a);
                    kotlin.ResultKt.throwOnFailure(v1_2);
                } else {
                    if (v2_16 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_35 = v5_0.f;
                        kotlin.ResultKt.throwOnFailure(v1_2);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_35);
    }

    private final Object P(kotlin.coroutines.Continuation p40)
    {
        String v2_1;
        if (!(p40 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$g)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$g(this, p40);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$g) p40);
            Object v3_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$g) p40).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$g) p40).h = (v3_2 - -2147483648);
            }
        }
        int v8_2;
        String v7_7;
        int v4_10;
        int v10_2;
        int v14_1;
        int v6_7;
        com.yunke.repository.model.TiktokSendActionModel v13_2;
        int v4_0;
        int v4_5;
        com.yunke.repository.model.TiktokSendActionModel v1_5 = v2_1.f;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.h;
        int v10_0 = 1;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_5);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
            com.yunke.repository.model.TiktokSendActionModel v1_28 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
            if ((v1_28 != null) && (v1_28.length() != 0)) {
                com.yunke.repository.model.TiktokSendActionModel v1_30 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                if (v1_30 != null) {
                    return v1_30;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    return 0;
                }
            } else {
                v2_1.a = this;
                v2_1.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(2500, v2_1) != v3_1) {
                    v4_10 = this;
                    com.yunke.repository.model.TiktokSendActionModel v1_33 = com.yunke.rpa.api.By.a.D("头像,");
                    v2_1.a = v4_10;
                    v2_1.h = 2;
                    v1_5 = v1_33.l0(3000, v2_1);
                    if (v1_5 != v3_1) {
                        String v15_0;
                        com.yunke.repository.model.TiktokSendActionModel v1_1 = ((com.yunke.rpa.uni.UiObject) v1_5);
                        int v8_0 = com.yunke.helper.script.Script.a;
                        com.yunke.repository.model.TiktokSendActionModel v13_0 = v8_0.n();
                        if (v1_1 == null) {
                            v15_0 = 0;
                        } else {
                            v15_0 = 1;
                        }
                        int v9_0;
                        if (v1_1 == null) {
                            v9_0 = 0;
                        } else {
                            v9_0 = v1_1.l();
                        }
                        int v6_1 = new StringBuilder();
                        v6_1.append("userAvatarNode!=null ");
                        v6_1.append(v15_0);
                        v6_1.append(" bounds=");
                        v6_1.append(v9_0);
                        com.yunke.util.j.a(v13_0, v6_1.toString());
                        if (v1_1 != null) {
                            com.yunke.repository.model.TiktokSendActionModel v1_7 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(v1_1.l().right, v1_1.l().top, com.blankj.utilcode.util.g1.d(), v1_1.l().bottom).m("TextView"), 0, 1, 0);
                            int v6_4 = v8_0.n();
                            if (v1_7 == null) {
                                v10_0 = 0;
                            }
                            String v7_5 = new StringBuilder();
                            v7_5.append("tvArray!=null ");
                            v7_5.append(v10_0);
                            com.yunke.util.j.a(v6_4, v7_5.toString());
                            if ((v1_7 != null) && (!v1_7.isEmpty())) {
                                v7_7 = "";
                                v13_2 = v1_7;
                                v8_2 = 0;
                                v14_1 = v4_10;
                                v4_0 = v1_7.size();
                                if (v8_2 >= v4_0) {
                                    com.yunke.repository.model.TiktokSendActionModel v1_12 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                                    v2_1.a = v7_7;
                                    v2_1.b = 0;
                                    v2_1.c = 0;
                                    v2_1.h = 4;
                                    v1_5 = v1_12.l0(2000, v2_1);
                                    if (v1_5 != v3_1) {
                                        v4_5 = v7_7;
                                        com.yunke.repository.model.TiktokSendActionModel v1_18;
                                        com.yunke.repository.model.TiktokSendActionModel v1_15 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                        if (v1_15 == null) {
                                            v1_18 = 0;
                                        } else {
                                            com.yunke.repository.model.TiktokSendActionModel v1_16 = v1_15.Q0();
                                            if (v1_16 == null) {
                                            } else {
                                                com.yunke.repository.model.TiktokSendActionModel v1_17 = v1_16.substring(5);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_17, "this as java.lang.String).substring(startIndex)");
                                                if (v1_17 == null) {
                                                } else {
                                                    v1_18 = kotlin.text.StringsKt.trim(v1_17).toString();
                                                }
                                            }
                                        }
                                        com.yunke.repository.model.TiktokSendActionModel v1_20 = String.valueOf(v1_18);
                                        int v5_3 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                                        if (v5_3 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                            v5_3 = 0;
                                        }
                                        v5_3.setId(v1_20);
                                        com.yunke.repository.model.TiktokSendActionModel v1_22 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                                        if (v1_22 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                            v1_22 = 0;
                                        }
                                        v1_22.setName(v4_5);
                                        v2_1.a = 0;
                                        v2_1.h = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) == v3_1) {
                                            return v3_1;
                                        }
                                    }
                                } else {
                                    v2_1.a = v14_1;
                                    v2_1.b = v13_2;
                                    v2_1.c = v7_7;
                                    v2_1.d = v8_2;
                                    v2_1.e = v4_0;
                                    v2_1.h = 3;
                                    v6_7 = v14_1.G(v2_1);
                                    if (v6_7 != v3_1) {
                                        v10_2 = v7_7;
                                        if (!((Boolean) v6_7).booleanValue()) {
                                            int v6_12 = com.yunke.helper.script.Script.a.n();
                                            String v7_10 = ((com.yunke.rpa.uni.UiObject) v13_2.get(v8_2)).Q0();
                                            int v9_4 = new StringBuilder();
                                            v9_4.append("tvArray[");
                                            v9_4.append(v8_2);
                                            v9_4.append("] ");
                                            v9_4.append(v7_10);
                                            v9_4.append(" ");
                                            com.yunke.util.j.a(v6_12, v9_4.toString());
                                            if (v8_2 != 0) {
                                                v7_7 = v10_2;
                                            } else {
                                                v7_7 = ((com.yunke.rpa.uni.UiObject) v13_2.get(v8_2)).Q0();
                                            }
                                            v8_2++;
                                        } else {
                                            com.yunke.repository.model.TiktokSendActionModel v1_14 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                                            if (v1_14 != null) {
                                                return v1_14;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                return 0;
                                            }
                                        }
                                    }
                                }
                            } else {
                                com.yunke.repository.model.TiktokSendActionModel v1_8 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                                if (v1_8 != null) {
                                    return v1_8;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                    return 0;
                                }
                            }
                        } else {
                            com.yunke.repository.model.TiktokSendActionModel v1_9 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                            if (v1_9 != null) {
                                return v1_9;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                return 0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
            } else {
                if (v4_1 == 2) {
                    v4_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_5);
                } else {
                    if (v4_1 == 3) {
                        v4_0 = v2_1.e;
                        v8_2 = v2_1.d;
                        v10_2 = ((String) v2_1.c);
                        v13_2 = ((java.util.List) v2_1.b);
                        v14_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_5);
                        v6_7 = v1_5;
                    } else {
                        if (v4_1 == 4) {
                            v4_5 = ((String) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v1_5);
                        } else {
                            if (v4_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v1_5);
                            }
                        }
                    }
                }
            }
        }
        com.yunke.repository.model.TiktokSendActionModel v1_27 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
        if (v1_27 != null) {
            return v1_27;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            return 0;
        }
    }

    private final Object Q(String p43, int p44, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p45, com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a p46, kotlin.coroutines.Continuation p47)
    {
        int v2_0;
        String v1_2;
        if (!(p47 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$h)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$h(this, p47);
        } else {
            v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$h) p47);
            int v2_18 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$h) p47).o;
            if ((v2_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$h) p47).o = (v2_18 - -2147483648);
                v2_0 = this;
            }
        }
        int v6_2;
        int v13_7;
        int v0_10;
        boolean v7_13;
        int v13_8;
        int v9_8;
        int v15_7;
        int v8_0;
        int v17;
        int v11_0;
        int v10_3;
        int v8_1;
        int v6_5;
        int v11_1;
        int v8_2;
        int v6_6;
        int v11_2;
        int v10_5;
        Object v4_3;
        int v8_3;
        int v15_10;
        int v14_0;
        int v8_4;
        int v14_1;
        int v12_13;
        boolean v7_1;
        String v1_1;
        int v2_19;
        boolean v7_2;
        int v12_15;
        int v15_14;
        int v8_7;
        boolean v7_3;
        int v0_19;
        int v8_8;
        Object v3_18;
        Object v3_0;
        int v11_8;
        int v15_16;
        int v8_9;
        Object v4_9;
        boolean v7_5;
        int v2_4;
        int v13_0;
        int v5_1;
        int v9_0;
        int v12_0;
        boolean v7_6;
        Object v3_2;
        int v2_5;
        int v13_1;
        int v15_1;
        int v12_1;
        int v9_1;
        int v5_3;
        int v11_11;
        Object v4_12;
        int v14_9;
        boolean v7_8;
        int v5_4;
        int v12_3;
        int v0_6;
        boolean v7_9;
        Object v3_5;
        int v15_4;
        int v9_4;
        int v6_0;
        int v13_5;
        int v10_0;
        int v12_5;
        int v6_1;
        int v5_0;
        boolean v7_12;
        int v0_2 = v1_2.m;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_2.o) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v4_9 = p46;
                v9_0 = new java.util.HashSet();
                v5_1 = v1_2;
                v12_1 = v2_0;
                v6_2 = -1;
                v7_5 = 0;
                v8_1 = 0;
                v10_0 = 1;
                v0_10 = p44;
                v1_1 = p45;
                v5_1.a = v12_1;
                v5_1.b = v1_1;
                v5_1.c = v4_9;
                v5_1.d = v9_0;
                v5_1.e = 0;
                v5_1.f = 0;
                v5_1.g = v0_10;
                v5_1.h = v10_0;
                v5_1.i = v7_5;
                v5_1.j = v6_2;
                v5_1.k = v8_1;
                v11_11 = 1;
                v5_1.o = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v5_1) != v3_1) {
                    v8_4 = v0_10;
                    v0_6 = v1_1;
                    v1_2 = v5_1;
                    v5_0 = v6_2;
                    v6_0 = v7_5;
                    v7_2 = v10_0;
                    v10_5 = v4_9;
                    v4_3 = v8_1;
                    int v13_14 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v11_11).F(2000);
                    if ((v13_14 != 0) && (!v13_14.isEmpty())) {
                        v13_0 = ((com.yunke.rpa.uni.UiObject) v13_14.get(0));
                        v14_1 = (v13_0.p() - v11_11);
                        v11_2 = -1;
                        if (v11_2 >= v14_1) {
                            int v2 = 10;
                            int v19 = 1;
                            v11_1 = v3_1;
                            v3_2 = v1_2;
                            v13_1 = v10_5;
                            v1_1 = v0_6;
                            v10_0 = v7_2;
                            v0_10 = v8_4;
                            v7_5 = v6_0;
                            v6_2 = v9_0.size();
                            if (v6_2 <= v5_0) {
                                v8_1 = (v4_3 + 1);
                            } else {
                                v8_1 = 0;
                            }
                            v5_1 = v3_2;
                            v3_1 = v11_1;
                            v4_9 = v13_1;
                        } else {
                            v1_2.a = v12_1;
                            v1_2.b = v0_6;
                            v1_2.c = v10_5;
                            v1_2.d = v9_0;
                            v1_2.e = v13_0;
                            v1_2.f = 0;
                            v1_2.g = v8_4;
                            v1_2.h = v7_2;
                            v1_2.i = v6_0;
                            v1_2.j = v5_0;
                            v1_2.k = v4_3;
                            v1_2.l = v14_1;
                            v1_2.o = 2;
                            int v11_15 = v12_1.G(v1_2);
                            if (v11_15 != v3_1) {
                                v13_7 = v0_6;
                                v0_2 = v11_15;
                                v11_8 = v9_0;
                                v9_8 = v7_2;
                                v7_9 = v6_0;
                                v6_6 = v5_0;
                                v5_4 = v4_3;
                                v4_12 = v14_1;
                                v14_9 = v13_0;
                                if (!((Boolean) v0_2).booleanValue()) {
                                    if (!v12_1.a0(v10_5, v13_7, v7_9)) {
                                        int v0_25 = (v7_9 + 1);
                                        boolean v7_11 = v14_9.o(v4_12);
                                        if (v7_11) {
                                            if (v7_11.isVisibleToUser()) {
                                                int v15_12 = com.yunke.rpa.api.By.a;
                                                int v21_0 = v3_1;
                                                Object v44_1 = v4_12;
                                                Object v3_9 = v7_11.N(v15_12.q("android.widget.ImageView").x("头像").w0(1));
                                                if (v3_9 == null) {
                                                    v3_9 = v7_11.N(v15_12.q("android.widget.ImageView").w0(1));
                                                }
                                                v1_2.a = v12_1;
                                                v1_2.b = v13_7;
                                                v1_2.c = v10_5;
                                                v1_2.d = v11_8;
                                                v1_2.e = v14_9;
                                                v1_2.f = v7_11;
                                                v1_2.g = v8_4;
                                                v1_2.h = v9_8;
                                                v1_2.i = v0_25;
                                                v1_2.j = v6_6;
                                                v1_2.k = v5_4;
                                                Object v4_15 = v44_1;
                                                v1_2.l = v4_15;
                                                v1_2.o = 5;
                                                int v2_10 = v12_1.b0(v3_9, v1_2);
                                                v3_1 = v21_0;
                                                if (v2_10 != v3_1) {
                                                    v15_10 = v8_4;
                                                    v8_3 = v9_8;
                                                    v9_4 = v0_25;
                                                    v0_2 = v2_10;
                                                    v2_4 = v4_15;
                                                    v4_3 = v5_4;
                                                    v5_3 = v10_5;
                                                    v10_3 = v14_9;
                                                    v14_0 = v13_7;
                                                    v13_5 = v7_11;
                                                    v7_8 = v12_1;
                                                    v12_0 = v6_6;
                                                    v6_5 = v11_8;
                                                    int v0_27 = ((Boolean) v0_2).booleanValue();
                                                    int v11_16 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                                                    if (!v11_16.i(v0_27, v14_0, v15_10)) {
                                                        v8_3 = 0;
                                                    }
                                                    Object v3_16;
                                                    Object v44_2 = v2_4;
                                                    int v21_2 = v11_16;
                                                    int v2_13 = v13_5.I(com.yunke.rpa.api.By.a.q("android.widget.TextView"));
                                                    if ((v2_13 != 0) && (!v2_13.isEmpty())) {
                                                        int v11_19 = v7_8.M(v2_13);
                                                        if (v11_19 == 0) {
                                                            int v0_29;
                                                            int v24_1;
                                                            int v2_14;
                                                            int v22_2 = "";
                                                            if (v2_13.size() != 1) {
                                                                v24_1 = v0_27;
                                                                if (v2_13.size() != 2) {
                                                                    v0_29 = "";
                                                                    v2_14 = "";
                                                                } else {
                                                                    v22_2 = ((com.yunke.rpa.uni.UiObject) v2_13.get(0)).Q0();
                                                                    v0_29 = ((com.yunke.rpa.uni.UiObject) v2_13.get(1)).Q0();
                                                                    v2_14 = v22_2;
                                                                }
                                                            } else {
                                                                v24_1 = v0_27;
                                                                v0_29 = ((com.yunke.rpa.uni.UiObject) v2_13.get(0)).Q0();
                                                            }
                                                            if (!android.text.TextUtils.isEmpty(v0_29)) {
                                                                int v16 = v3_1;
                                                                Object v40_1 = v10_3;
                                                                if ((!kotlin.text.StringsKt.contains$default(v0_29, "撤回了一条消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_29, "只能发送1条文字消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_29, "对方关注或回复你之前", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_29, "你们已相互关注", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v0_29, "也关注了你噢", 0, 2, 0)))))) {
                                                                    if ((!com.yunke.helper.utils.DateTimeFormatterUtil.a.p(v0_29)) && ((!kotlin.text.StringsKt.startsWith$default(v0_29, "刚刚", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(v0_29, "昨天", 0, 2, 0)) || (v0_29.length() >= 10)))) {
                                                                        Object v3_13 = new StringBuilder();
                                                                        int v10_12 = v24_1;
                                                                        v3_13.append(v10_12);
                                                                        v3_13.append("|");
                                                                        v3_13.append(v0_29);
                                                                        v3_13.append("|");
                                                                        v3_13.append(v2_14);
                                                                        if (v6_5.add(v3_13.toString())) {
                                                                            int v2_20;
                                                                            v11_1 = v16;
                                                                            int v13_22 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                            v3_16 = v40_1;
                                                                            v13_22.setContent(v0_29);
                                                                            v13_22.setTime(v2_14);
                                                                            if (v8_3 == 0) {
                                                                                v2_20 = 0;
                                                                            } else {
                                                                                v2_20 = 1;
                                                                            }
                                                                            int v23_3;
                                                                            int v22_3 = v13_22;
                                                                            int v13_23 = v21_2;
                                                                            int v2_21 = v13_23.k(v10_12, v2_20);
                                                                            if (v2_21 == 0) {
                                                                                int v14_17 = v13_23;
                                                                                v13_7 = v14_0;
                                                                                if (!v14_17.l(v13_7)) {
                                                                                    v23_3 = v22_3;
                                                                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v14_17, v13_7, v23_3, v10_12, 1, 0, 16, 0);
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                }
                                                                            } else {
                                                                                v23_3 = v22_3;
                                                                                int v22_5 = v14_0;
                                                                                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v13_23, v22_5, v23_3, 0, 0, 0, 28, 0);
                                                                                v13_7 = v22_5;
                                                                            }
                                                                            int v22_6 = v23_3;
                                                                            if (v2_21 != 0) {
                                                                                v5_3.s((v5_3.p() + 1));
                                                                            }
                                                                            v5_3.j().add(0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel.copy$default(v22_6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0));
                                                                            if (!v5_3.k()) {
                                                                                if (!v5_3.l().contains(v0_29)) {
                                                                                    v5_3.q(0);
                                                                                } else {
                                                                                    v5_3.q((v5_3.m() + 1));
                                                                                    if (v5_3.m() >= 3) {
                                                                                        v5_3.r(1);
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (v44_2 != null) {
                                                                                v2 = 10;
                                                                                v15_4 = v3_16;
                                                                                v3_0 = v7_8;
                                                                                v7_2 = v8_3;
                                                                                v8_4 = v15_10;
                                                                                v9_0 = v6_5;
                                                                                v6_0 = v9_4;
                                                                                v10_5 = v5_3;
                                                                                v17 = -1;
                                                                                v5_4 = v4_3;
                                                                                v4_12 = v44_2;
                                                                                v14_1 = (v4_12 - 1);
                                                                                v4_3 = v5_4;
                                                                                v5_0 = v12_0;
                                                                                v0_6 = v13_7;
                                                                                v13_0 = v15_4;
                                                                                v12_1 = v3_0;
                                                                                v3_1 = v11_1;
                                                                                v11_2 = v17;
                                                                            } else {
                                                                                v1_2.a = v7_8;
                                                                                v1_2.b = v13_7;
                                                                                v1_2.c = v5_3;
                                                                                v1_2.d = v6_5;
                                                                                v1_2.e = 0;
                                                                                v1_2.f = 0;
                                                                                v1_2.g = v15_10;
                                                                                v1_2.h = v8_3;
                                                                                v1_2.i = v9_4;
                                                                                v1_2.j = v12_0;
                                                                                v1_2.k = v4_3;
                                                                                v1_2.o = 12;
                                                                                v0_2 = v7_8.X(v3_16, v5_3, v4_3, v1_2);
                                                                                if (v0_2 != v11_1) {
                                                                                    v2_5 = v8_3;
                                                                                    v8_7 = v13_7;
                                                                                    v13_8 = v9_4;
                                                                                    if (!((Boolean) v0_2).booleanValue()) {
                                                                                        v13_1 = v5_3;
                                                                                        v5_0 = v12_0;
                                                                                        v12_1 = v7_8;
                                                                                        v7_5 = v13_8;
                                                                                        v3_2 = v1_2;
                                                                                        v10_0 = v2_5;
                                                                                        v9_0 = v6_5;
                                                                                        v1_1 = v8_7;
                                                                                        v0_10 = v15_10;
                                                                                        v17 = -1;
                                                                                        int v20 = 0;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (v44_2 != null) {
                                                                                v11_1 = v16;
                                                                                v3_16 = v40_1;
                                                                            } else {
                                                                                v1_2.a = v7_8;
                                                                                v1_2.b = v14_0;
                                                                                v1_2.c = v5_3;
                                                                                v1_2.d = v6_5;
                                                                                v1_2.e = 0;
                                                                                v1_2.f = 0;
                                                                                v1_2.g = v15_10;
                                                                                v1_2.h = v8_3;
                                                                                v1_2.i = v9_4;
                                                                                v1_2.j = v12_0;
                                                                                v1_2.k = v4_3;
                                                                                v1_2.o = 11;
                                                                                v0_2 = v7_8.X(v40_1, v5_3, v4_3, v1_2);
                                                                                v11_1 = v16;
                                                                                if (v0_2 != v11_1) {
                                                                                    v15_14 = v7_8;
                                                                                    v7_12 = v8_3;
                                                                                    v8_8 = v15_10;
                                                                                    v2_19 = v5_3;
                                                                                    v5_0 = v12_0;
                                                                                    v12_13 = v6_5;
                                                                                    v6_0 = v9_4;
                                                                                    if (!((Boolean) v0_2).booleanValue()) {
                                                                                        v3_2 = v1_2;
                                                                                        v13_1 = v2_19;
                                                                                        v10_0 = v7_12;
                                                                                        v0_10 = v8_8;
                                                                                        v9_0 = v12_13;
                                                                                        v1_1 = v14_0;
                                                                                        v12_1 = v15_14;
                                                                                        int v14 = 3;
                                                                                        v19 = 1;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v13_7 = v14_0;
                                                                        v11_1 = v16;
                                                                        Object v3_20 = v40_1;
                                                                        if (v44_2 != null) {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "应该是图片之类的，忽略");
                                                                            v15_4 = v3_20;
                                                                            v3_0 = v7_8;
                                                                            v7_2 = v8_3;
                                                                            v8_4 = (v15_10 - 1);
                                                                            v9_0 = v6_5;
                                                                            v6_0 = v9_4;
                                                                            v10_5 = v5_3;
                                                                            v17 = -1;
                                                                        } else {
                                                                            v1_2.a = v7_8;
                                                                            v1_2.b = v13_7;
                                                                            v1_2.c = v5_3;
                                                                            v1_2.d = v6_5;
                                                                            v1_2.e = 0;
                                                                            v1_2.f = 0;
                                                                            v1_2.g = v15_10;
                                                                            v1_2.h = v8_3;
                                                                            v1_2.i = v9_4;
                                                                            v1_2.j = v12_0;
                                                                            v1_2.k = v4_3;
                                                                            v1_2.o = 10;
                                                                            v0_2 = v7_8.X(v3_20, v5_3, v4_3, v1_2);
                                                                            if (v0_2 != v11_1) {
                                                                                v15_16 = v7_8;
                                                                                v7_13 = v8_3;
                                                                                v8_9 = v15_10;
                                                                                v3_18 = v13_7;
                                                                                v13_1 = v5_3;
                                                                                v5_0 = v12_0;
                                                                                v12_15 = v6_5;
                                                                                v6_0 = v9_4;
                                                                                if (!((Boolean) v0_2).booleanValue()) {
                                                                                    v3_2 = v1_2;
                                                                                    v1_1 = v3_18;
                                                                                    v10_0 = v7_13;
                                                                                    v0_10 = v8_9;
                                                                                    v9_0 = v12_15;
                                                                                    v12_1 = v15_16;
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                }
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    v13_7 = v14_0;
                                                                    v11_1 = v16;
                                                                    v3_16 = v40_1;
                                                                    v14 = 3;
                                                                    if (v44_2 != null) {
                                                                    } else {
                                                                        v1_2.a = v7_8;
                                                                        v1_2.b = v13_7;
                                                                        v1_2.c = v5_3;
                                                                        v1_2.d = v6_5;
                                                                        v1_2.e = 0;
                                                                        v1_2.f = 0;
                                                                        v1_2.g = v15_10;
                                                                        v1_2.h = v8_3;
                                                                        v1_2.i = v9_4;
                                                                        v1_2.j = v12_0;
                                                                        v1_2.k = v4_3;
                                                                        v1_2.o = 9;
                                                                        v0_2 = v7_8.X(v3_16, v5_3, v4_3, v1_2);
                                                                        if (v0_2 != v11_1) {
                                                                            v15_16 = v7_8;
                                                                            v7_13 = v8_3;
                                                                            v8_9 = v15_10;
                                                                            v3_18 = v13_7;
                                                                            v13_1 = v5_3;
                                                                            v5_0 = v12_0;
                                                                            v12_15 = v6_5;
                                                                            v6_0 = v9_4;
                                                                            if (!((Boolean) v0_2).booleanValue()) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (v44_2 != null) {
                                                                    v11_1 = v3_1;
                                                                    v3_16 = v10_3;
                                                                } else {
                                                                    v1_2.a = v7_8;
                                                                    v1_2.b = v14_0;
                                                                    v1_2.c = v5_3;
                                                                    v1_2.d = v6_5;
                                                                    v1_2.e = 0;
                                                                    v1_2.f = 0;
                                                                    v1_2.g = v15_10;
                                                                    v1_2.h = v8_3;
                                                                    v1_2.i = v9_4;
                                                                    v1_2.j = v12_0;
                                                                    v1_2.k = v4_3;
                                                                    v1_2.o = 8;
                                                                    v0_2 = v7_8.X(v10_3, v5_3, v4_3, v1_2);
                                                                    if (v0_2 != v3_1) {
                                                                        v15_1 = v7_8;
                                                                        v7_3 = v8_3;
                                                                        v8_0 = v15_10;
                                                                        v13_1 = v5_3;
                                                                        v5_0 = v12_0;
                                                                        v12_3 = v6_5;
                                                                        v6_1 = v9_4;
                                                                        if (!((Boolean) v0_2).booleanValue()) {
                                                                            v11_1 = v3_1;
                                                                            v10_0 = v7_3;
                                                                            v0_10 = v8_0;
                                                                            v9_0 = v12_3;
                                                                            v12_1 = v15_1;
                                                                            v17 = -1;
                                                                            v20 = 0;
                                                                            v3_2 = v1_2;
                                                                            v7_5 = v6_1;
                                                                            v1_1 = v14_0;
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                        }
                                                                    } else {
                                                                        v11_1 = v3_1;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            int v0_66 = com.yunke.helper.script.Script.a.n();
                                                            int v2_31 = new StringBuilder();
                                                            v2_31.append("消息带发送失败提示（");
                                                            v2_31.append(v11_19);
                                                            v2_31.append("），忽略不保存不计轮次");
                                                            com.yunke.util.j.a(v0_66, v2_31.toString());
                                                            if (v44_2 != null) {
                                                            } else {
                                                                v1_2.a = v7_8;
                                                                v1_2.b = v14_0;
                                                                v1_2.c = v5_3;
                                                                v1_2.d = v6_5;
                                                                v1_2.e = 0;
                                                                v1_2.f = 0;
                                                                v1_2.g = v15_10;
                                                                v1_2.h = v8_3;
                                                                v1_2.i = v9_4;
                                                                v1_2.j = v12_0;
                                                                v1_2.k = v4_3;
                                                                v1_2.o = 7;
                                                                v0_2 = v7_8.X(v10_3, v5_3, v4_3, v1_2);
                                                                if (v0_2 != v3_1) {
                                                                    v15_1 = v7_8;
                                                                    v7_3 = v8_3;
                                                                    v8_0 = v15_10;
                                                                    v13_1 = v5_3;
                                                                    v5_0 = v12_0;
                                                                    v12_3 = v6_5;
                                                                    v6_1 = v9_4;
                                                                    if (!((Boolean) v0_2).booleanValue()) {
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        v13_7 = v14_0;
                                                        v2 = 10;
                                                    } else {
                                                        v11_1 = v3_1;
                                                        v3_16 = v10_3;
                                                        v13_7 = v14_0;
                                                        v14 = 3;
                                                        if (v44_2 != null) {
                                                        } else {
                                                            v1_2.a = v7_8;
                                                            v1_2.b = v13_7;
                                                            v1_2.c = v5_3;
                                                            v1_2.d = v6_5;
                                                            v0_19 = 0;
                                                            v1_2.e = 0;
                                                            v1_2.f = 0;
                                                            v1_2.g = v15_10;
                                                            v1_2.h = v8_3;
                                                            v1_2.i = v9_4;
                                                            v1_2.j = v12_0;
                                                            v1_2.k = v4_3;
                                                            v1_2.o = 6;
                                                            v3_5 = v7_8.X(v3_16, v5_3, v4_3, v1_2);
                                                            if (v3_5 != v11_1) {
                                                                v13_1 = v5_3;
                                                                v5_0 = v12_0;
                                                                v12_5 = v6_5;
                                                                v6_0 = v9_4;
                                                                v9_1 = v13_7;
                                                                v15_7 = v7_8;
                                                                v7_6 = v8_3;
                                                                v8_2 = v15_10;
                                                                if (!((Boolean) v3_5).booleanValue()) {
                                                                    v20 = v0_19;
                                                                    v3_2 = v1_2;
                                                                    v10_0 = v7_6;
                                                                    v0_10 = v8_2;
                                                                    v1_1 = v9_1;
                                                                    v9_0 = v12_5;
                                                                    v12_1 = v15_7;
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (v4_12 == null) {
                                                    v1_2.a = v12_1;
                                                    v1_2.b = v13_7;
                                                    v1_2.c = v10_5;
                                                    v1_2.d = v11_8;
                                                    v1_2.e = 0;
                                                    v1_2.g = v8_4;
                                                    v1_2.h = v9_8;
                                                    v1_2.i = v0_25;
                                                    v1_2.j = v6_6;
                                                    v1_2.k = v5_4;
                                                    v1_2.o = 4;
                                                    Object v4_2 = v12_1.X(v14_9, v10_5, v5_4, v1_2);
                                                    if (v4_2 != v3_1) {
                                                        v6_0 = v0_25;
                                                        v0_2 = v4_2;
                                                        v4_3 = v5_4;
                                                        v5_0 = v6_6;
                                                        v7_1 = v9_8;
                                                        v9_0 = v11_8;
                                                        v11_0 = v13_7;
                                                        if (!((Boolean) v0_2).booleanValue()) {
                                                            v3_2 = v1_2;
                                                            v1_1 = v11_0;
                                                            v11_1 = v3_1;
                                                            v0_10 = v8_4;
                                                            v13_1 = v10_5;
                                                            v14 = 3;
                                                            v19 = 1;
                                                            v10_0 = v7_1;
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            if (v4_12 == null) {
                                                v1_2.a = v12_1;
                                                v1_2.b = v13_7;
                                                v1_2.c = v10_5;
                                                v1_2.d = v11_8;
                                                v1_2.e = 0;
                                                v1_2.g = v8_4;
                                                v1_2.h = v9_8;
                                                v1_2.i = v0_25;
                                                v1_2.j = v6_6;
                                                v1_2.k = v5_4;
                                                v1_2.o = 3;
                                                Object v4_7 = v12_1.X(v14_9, v10_5, v5_4, v1_2);
                                                if (v4_7 != v3_1) {
                                                    v6_0 = v0_25;
                                                    v0_2 = v4_7;
                                                    v4_3 = v5_4;
                                                    v5_0 = v6_6;
                                                    v7_1 = v9_8;
                                                    v9_0 = v11_8;
                                                    v11_0 = v13_7;
                                                    if (!((Boolean) v0_2).booleanValue()) {
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                        v7_2 = v9_8;
                                        v9_0 = v11_8;
                                        v2 = 10;
                                        v17 = -1;
                                        v11_1 = v3_1;
                                        v3_0 = v12_1;
                                        v15_4 = v14_9;
                                        v12_0 = v6_6;
                                        v6_0 = v0_25;
                                    } else {
                                        int v6_3;
                                        int v0_13 = com.yunke.helper.script.Script.a.n();
                                        if (!v10_5.o()) {
                                            v6_3 = 10;
                                        } else {
                                            v6_3 = 120;
                                        }
                                        String v1_5 = new StringBuilder();
                                        v1_5.append("抓取条数达上限");
                                        v1_5.append(v6_3);
                                        v1_5.append("，结束抓取");
                                        com.yunke.util.j.a(v0_13, v1_5.toString());
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_0 = v1_2.i;
                v7_2 = v1_2.h;
                v8_4 = v1_2.g;
                v9_0 = ((java.util.HashSet) v1_2.d);
                v10_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                int v11_10 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v12_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = v11_10;
                v11_11 = 1;
                break;
            case 2:
                v4_12 = v1_2.l;
                v5_4 = v1_2.k;
                v6_6 = v1_2.j;
                v7_9 = v1_2.i;
                int v8_5 = v1_2.h;
                int v9_7 = v1_2.g;
                int v10_8 = ((com.yunke.rpa.uni.UiObject) v1_2.e);
                v11_8 = ((java.util.HashSet) v1_2.d);
                int v12_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                v13_7 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                int v14_8 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v9_8 = v8_5;
                v8_4 = v9_7;
                v14_9 = v10_8;
                v10_5 = v12_10;
                v12_1 = v14_8;
                break;
            case 3:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_0 = v1_2.i;
                v7_1 = v1_2.h;
                v8_4 = v1_2.g;
                v9_0 = ((java.util.HashSet) v1_2.d);
                v10_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                v11_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v12_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 4:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_0 = v1_2.i;
                v7_1 = v1_2.h;
                v8_4 = v1_2.g;
                v9_0 = ((java.util.HashSet) v1_2.d);
                v10_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                v11_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v12_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 5:
                Object v4_10 = v1_2.l;
                int v5_2 = v1_2.k;
                int v6_4 = v1_2.j;
                boolean v7_7 = v1_2.i;
                v8_3 = v1_2.h;
                int v12_6 = v1_2.g;
                v13_5 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                int v14_6 = ((com.yunke.rpa.uni.UiObject) v1_2.e);
                int v15_9 = ((java.util.HashSet) v1_2.d);
                int v9_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                int v10_2 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                int v11_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v12_0 = v6_4;
                v6_5 = v15_9;
                v15_10 = v12_6;
                v14_0 = v10_2;
                v10_3 = v14_6;
                v2_4 = v4_10;
                v4_3 = v5_2;
                v5_3 = v9_3;
                v9_4 = v7_7;
                v7_8 = v11_4;
                break;
            case 6:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_0 = v1_2.i;
                v7_6 = v1_2.h;
                v8_2 = v1_2.g;
                v12_5 = ((java.util.HashSet) v1_2.d);
                v13_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                int v14_4 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v15_7 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v11_1 = v3_1;
                v9_1 = v14_4;
                v14 = 3;
                v3_5 = v0_2;
                v0_19 = 0;
                break;
            case 7:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_1 = v1_2.i;
                v7_3 = v1_2.h;
                v8_0 = v1_2.g;
                v12_3 = ((java.util.HashSet) v1_2.d);
                v13_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                v14_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v15_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 8:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_1 = v1_2.i;
                v7_3 = v1_2.h;
                v8_0 = v1_2.g;
                v12_3 = ((java.util.HashSet) v1_2.d);
                v13_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                v14_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v15_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 9:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_0 = v1_2.i;
                v7_13 = v1_2.h;
                v8_9 = v1_2.g;
                v12_15 = ((java.util.HashSet) v1_2.d);
                v13_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                int v14_23 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v15_16 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v11_1 = v3_1;
                v3_18 = v14_23;
                v14 = 3;
                break;
            case 10:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_0 = v1_2.i;
                v7_13 = v1_2.h;
                v8_9 = v1_2.g;
                v12_15 = ((java.util.HashSet) v1_2.d);
                v13_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                int v14_21 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v15_16 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v11_1 = v3_1;
                v3_18 = v14_21;
                v14 = 3;
                break;
            case 11:
                v4_3 = v1_2.k;
                v5_0 = v1_2.j;
                v6_0 = v1_2.i;
                v7_12 = v1_2.h;
                v8_8 = v1_2.g;
                v12_13 = ((java.util.HashSet) v1_2.d);
                int v13_17 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                v14_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v15_14 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v11_1 = v3_1;
                v2_19 = v13_17;
                break;
            case 12:
                v4_3 = v1_2.k;
                v12_0 = v1_2.j;
                v13_8 = v1_2.i;
                int v14_10 = v1_2.h;
                v15_10 = v1_2.g;
                v6_5 = ((java.util.HashSet) v1_2.d);
                v5_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a) v1_2.c);
                v8_7 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_2.b);
                v7_8 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v11_1 = v3_1;
                v2_5 = v14_10;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v11_1;
    }

    private final Object R(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p20, String p21, kotlin.coroutines.Continuation p22)
    {
        Object v2_1;
        if (!(p22 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$i)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$i(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$i) p22);
            String v3_18 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$i) p22).g;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$i) p22).g = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$i v6 = v2_1;
        String v8_1;
        int v17_0;
        Object v2_4;
        int v7_3;
        String v8_2;
        String v3_20;
        String v3_2;
        String v8_7;
        int v7_4;
        int v7_1;
        String v1_24;
        String v12_0;
        String v3_8;
        String v9_3;
        String v1_12;
        Object v4_9;
        String v1_1 = v6.e;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v15_0 = 0;
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6.a = this;
                v1_24 = p20;
                v6.b = p20;
                v3_20 = p21;
                v6.c = p21;
                v6.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                    v8_7 = this;
                    v6.a = v8_7;
                    v6.b = v1_24;
                    v6.c = v3_20;
                    v6.g = 2;
                    int v7_0 = v8_7.Y(v3_20, v6);
                    if (v7_0 != v2_2) {
                        v7_1 = v1_24;
                        v1_1 = v7_0;
                        if (!((Boolean) v1_1).booleanValue()) {
                            String v1_7 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.R0("android.widget.TextView").w0(Object v4_11), 0, 1, 0);
                            if (v1_7 != null) {
                                String v9_1 = v1_7.size();
                                int v5_0 = 0;
                                while (v5_0 < v9_1) {
                                    long v11_3 = com.yunke.helper.script.Script.a.n();
                                    String v12_3 = ((com.yunke.rpa.uni.UiObject) v1_7.get(v5_0)).Q0();
                                    int v10_7 = new StringBuilder();
                                    int v17_1 = v15_0;
                                    v10_7.append("查询名称111==");
                                    v10_7.append(v12_3);
                                    com.yunke.util.j.a(v11_3, v10_7.toString());
                                    v5_0++;
                                    v15_0 = v17_1;
                                    long v11 = 1000;
                                }
                            }
                            v17_0 = v15_0;
                            String v1_10 = com.yunke.rpa.api.By.a.R0(v3_20).w0(1);
                            v6.a = v8_7;
                            v6.b = v7_1;
                            v6.c = v3_20;
                            v6.g = 3;
                            v1_1 = v1_10.l0(2000, v6);
                            if (v1_1 != v2_2) {
                                String v9_2 = v3_20;
                                int v10_0 = v7_1;
                                long v11_0 = v8_7;
                                v3_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                if (v3_2 != null) {
                                    v6.a = v11_0;
                                    v6.b = v10_0;
                                    v6.c = v9_2;
                                    v6.d = v3_2;
                                    v6.g = 4;
                                    v1_12 = 1;
                                    v12_0 = 0;
                                    if (com.yunke.rpa.uni.UiObject.w(v3_2, 0, 0, v6, 2, 0) != v2_2) {
                                        v7_3 = v9_2;
                                        v8_1 = v10_0;
                                        v9_3 = v11_0;
                                        Object v4_2 = com.yunke.helper.script.Script.a;
                                        int v5_3 = v4_2.n();
                                        int v10_2 = new StringBuilder();
                                        v10_2.append("点击名称111==");
                                        v10_2.append(v3_2);
                                        v10_2.append("----");
                                        com.yunke.util.j.a(v5_3, v10_2.toString());
                                        Object v4_3 = v4_2.n();
                                        int v5_5 = new StringBuilder();
                                        v5_5.append("点击名称==");
                                        v5_5.append(v7_3);
                                        v5_5.append("----");
                                        com.yunke.util.j.a(v4_3, v5_5.toString());
                                        v6.a = v9_3;
                                        v6.b = v8_1;
                                        v6.c = v7_3;
                                        v6.d = v12_0;
                                        v6.g = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                            v3_8 = v7_3;
                                            v7_4 = v8_1;
                                            v8_2 = v9_3;
                                            Object v4_5 = com.yunke.helper.script.Script.a.n();
                                            int v5_7 = new StringBuilder();
                                            v5_7.append("查询名称==");
                                            v5_7.append(v3_8);
                                            com.yunke.util.j.a(v4_5, v5_7.toString());
                                            Object v4_8 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                                            v6.a = v8_2;
                                            v6.b = v7_4;
                                            v6.c = v3_8;
                                            v6.g = 6;
                                            v4_9 = v4_8.l0(2000, v6);
                                            if (v4_9 != v2_2) {
                                                Object v4_10 = ((com.yunke.rpa.uni.UiObject) v4_9);
                                                if (v4_10 == null) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查询id==失败");
                                                    v6.a = v12_0;
                                                    v6.b = v12_0;
                                                    v6.c = v12_0;
                                                    v6.g = 8;
                                                    String v1_16 = v8_2.H(v7_4, v3_8, v6);
                                                    if (v1_16 != v2_2) {
                                                        return v1_16;
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    Object v4_14 = v4_10.Q0().substring(5);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_14, "this as java.lang.String).substring(startIndex)");
                                                    Object v4_16 = kotlin.text.StringsKt.trim(v4_14).toString();
                                                    v7_4.setThirdFriendId(v4_16);
                                                    v7_4.setThirdFriendNickName(v3_8);
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v17_0, v17_0, 2, v12_0);
                                                    v6.a = v4_16;
                                                    v6.b = v12_0;
                                                    v6.c = v12_0;
                                                    v6.g = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                        v2_4 = v4_16;
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    String v1_19 = com.yunke.helper.script.Script.a.n();
                                    Object v2_8 = new StringBuilder();
                                    v2_8.append("陌生人会话昵称节点未找到，放弃该会话抓取:name=");
                                    v2_8.append(v9_2);
                                    com.yunke.util.j.a(v1_19, v2_8.toString());
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_20 = ((String) v6.c);
                int v7_13 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6.b);
                v8_7 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_24 = v7_13;
                break;
            case 2:
                v3_20 = ((String) v6.c);
                v7_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6.b);
                v8_7 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_20 = ((String) v6.c);
                v7_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6.b);
                v8_7 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = 0;
                break;
            case 4:
                v3_2 = ((com.yunke.rpa.uni.UiObject) v6.d);
                v7_3 = ((String) v6.c);
                v8_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6.b);
                v9_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_12 = 1;
                v12_0 = 0;
                v17_0 = 0;
                break;
            case 5:
                v3_8 = ((String) v6.c);
                v7_4 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6.b);
                v8_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_12 = 1;
                v12_0 = 0;
                v17_0 = 0;
                break;
            case 6:
                v3_8 = ((String) v6.c);
                v7_4 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v6.b);
                v8_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_9 = v1_1;
                v1_12 = 1;
                v12_0 = 0;
                v17_0 = 0;
                break;
            case 7:
                v2_4 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_12 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v1_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        String v3_13 = com.yunke.helper.script.Script.a.n();
        Object v4_18 = new StringBuilder();
        v4_18.append("查询id==");
        v4_18.append(v2_4);
        com.yunke.util.j.a(v3_13, v4_18.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_12);
    }

    private final Object S(kotlin.coroutines.Continuation p5)
    {
        com.yunke.rpa.uni.UiObject v5_7 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v5_7 != null) && (!v5_7.isEmpty())) {
            int v2_1 = v5_7.size();
            if (v2_1 == 1) {
                return ((com.yunke.rpa.uni.UiObject) v5_7.get(0));
            } else {
                if (v2_1 == 2) {
                    return ((com.yunke.rpa.uni.UiObject) v5_7.get(1));
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final Object T(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$j)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$j(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$j) p7);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$j) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$j) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.S(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                Object v7_2 = ((com.yunke.rpa.uni.UiObject) v7_1);
                if (v7_2 == null) {
                    v0_2.a = 0;
                    v0_2.d = 3;
                    Object v7_5 = v2_1.S(v0_2);
                    if (v7_5 != v1_1) {
                        return v7_5;
                    }
                } else {
                    v7_2.refresh();
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                        return v7_1;
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object U(String p8, kotlin.coroutines.Continuation p9)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v8_3 = ((String) kotlin.collections.CollectionsKt.firstOrNull(kotlin.text.StringsKt.split$default(p8, new String[] {"，"}), 0, 0, 6, 0)));
            if (v8_3 != null) {
                return v8_3;
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private final Object X(com.yunke.rpa.uni.UiObject p10, com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a p11, int p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$k v0_2;
        if (!(p13 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$k)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$k(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$k) p13);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$k) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$k) p13).e = (v1_2 - -2147483648);
            }
        }
        String v13_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.e;
        int v5 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            String v13_2 = com.yunke.helper.script.Script.a;
            String v2_1 = v13_2.n();
            long v7_1 = new StringBuilder();
            v7_1.append("到达屏幕顶部边界(index==0)处理，停滞轮数=");
            v7_1.append(p12);
            com.yunke.util.j.a(v2_1, v7_1.toString());
            if (p11.o()) {
                if ((p11.k()) || (!p11.n())) {
                    if (p12 <= 0) {
                        if (!com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p10)) {
                            v0_2.a = p10;
                            v0_2.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                if (!com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p10)) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动成功2");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            }
                        } else {
                            com.yunke.util.j.a(v13_2.n(), "滚动成功1");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        String v11_10 = v13_2.n();
                        String v13_4 = new StringBuilder();
                        v13_4.append("内容已停滞");
                        v13_4.append(p12);
                        v13_4.append("轮，手势上滑兜底触发加载更早消息");
                        com.yunke.util.j.a(v11_10, v13_4.toString());
                        this.N(p10);
                        v0_2.b = p12;
                        v0_2.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                            if (p12 >= 2) {
                                v5 = 1;
                            }
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5);
                        }
                    }
                } else {
                    com.yunke.util.j.a(v13_2.n(), "增量抓取已确认缓存衔接点（连续3条命中），结束抓取");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                if (!com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p10)) {
                    v0_2.a = p10;
                    v0_2.e = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p10) ^ 1));
                    }
                } else {
                    com.yunke.util.j.a(v13_2.n(), "滚动成功");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
            return v1_1;
        } else {
            if (v2_0 == 1) {
                p10 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p10) ^ 1));
            } else {
                if (v2_0 == 2) {
                    p12 = v0_2.b;
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        p10 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    }
                }
            }
        }
    }

    private final Object Y(String p4, kotlin.coroutines.Continuation p5)
    {
        int v0 = 0;
        if ((kotlin.text.StringsKt.contains$default(p4, "活动消息", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p4, "系统消息", 0, 2, 0))) {
            v0 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    public static final synthetic Object a(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.C(p1, p2, p3);
    }

    private final boolean a0(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a p1, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p2, int p3)
    {
        if (p1.o()) {
            int v1_8 = p2.getUnreads().size();
            int v2_1 = p2.getChatRecords().size();
            if ((p3 <= 120) && ((v1_8 + v2_1) < 120)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.j(p2, p3);
        }
    }

    public static final synthetic Object b(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.D(p1, p2);
    }

    private final Object b0(com.yunke.rpa.uni.UiObject p2, kotlin.coroutines.Continuation p3)
    {
        p3 = 1;
        if (p2 != null) {
            if (p2.l().left >= (com.blankj.utilcode.util.g1.i() / 2)) {
                p3 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p3);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public static final synthetic Object c(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.F(p1, p2, p3);
    }

    public static final synthetic Object d(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G(p1);
    }

    public static final synthetic Object e(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.H(p1, p2, p3);
    }

    private final Object e0(kotlin.coroutines.Continuation p7)
    {
        IllegalStateException v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$l)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$l(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$l) p7);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$l) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$l) p7).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入陌生人消息");
            v0_2.d = 1;
            v7_1 = this.h0("", v0_2);
            if (v7_1 != v1_1) {
                Boolean v7_6 = ((Boolean) v7_1).booleanValue();
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.s = 1;
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                v0_2.a = v7_6;
                v0_2.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                    v0_4 = v7_6;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_4);
    }

    public static final synthetic Object f(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I(p1);
    }

    private final Object f0(com.yunke.repository.db.table.AppInstanceModel p48, kotlin.coroutines.Continuation p49)
    {
        int v2_0;
        Object v1_1;
        if (!(p49 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$m)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$m(this, p49);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$m) p49);
            int v2_12 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$m) p49).k;
            if ((v2_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$m) p49).k = (v2_12 - -2147483648);
                v2_0 = this;
            }
        }
        int v4_14;
        int v13_6;
        int v5_4;
        int v14_15;
        int v0_1;
        int v12_1;
        int v0_20;
        int v14_17;
        int v0_5;
        int v8_9;
        int v7_4;
        int v4_2;
        int v10_1;
        int v4_21;
        boolean v15_0;
        int v7_8;
        int v7_9;
        int v14_7;
        int v7_10;
        int v13_0;
        boolean v15_4;
        int v4_9;
        boolean v15_5;
        int v26_0;
        int v13_2;
        int v8_0;
        int v5_1;
        int v13_4;
        int v8_3;
        int v0_2 = v1_1.i;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v9_0 = 2;
        int v11_0 = 0;
        int v12_0 = 1;
        switch (v1_1.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入消息列表");
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.r = 0;
                v0_5 = p48;
                v4_9 = v2_0;
                v1_1.a = v4_9;
                v1_1.b = v0_5;
                v1_1.k = v12_0;
                int v5_10 = v4_9.G(v1_1);
                if (v5_10 != v3_0) {
                    v4_2 = v0_5;
                    v0_2 = v5_10;
                    v5_4 = v4_9;
                    if (!((Boolean) v0_2).booleanValue()) {
                        v1_1.a = v5_4;
                        v1_1.b = v4_2;
                        v1_1.k = v9_0;
                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.A0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a, v11_0, v1_1, v12_0, 0) != v3_0) {
                            v1_1.a = v5_4;
                            v1_1.b = v4_2;
                            v1_1.k = 3;
                            v0_2 = v5_4.l0(v1_1);
                            if (v0_2 != v3_0) {
                                if (!((Boolean) v0_2).booleanValue()) {
                                    v1_1.a = v5_4;
                                    v1_1.b = v4_2;
                                    v1_1.k = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                        if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.q) {
                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p = v12_0;
                                        }
                                        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.q = v11_0;
                                        v1_1.a = v5_4;
                                        v1_1.b = v4_2;
                                        v1_1.k = 5;
                                        v0_2 = v5_4.I(v1_1);
                                        if (v0_2 != v3_0) {
                                            if (((Boolean) v0_2).booleanValue()) {
                                                v1_1.a = v5_4;
                                                v1_1.b = v4_2;
                                                v1_1.k = 6;
                                                v0_2 = v5_4.L(v1_1);
                                                if (v0_2 != v3_0) {
                                                    v0_20 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                    if (v0_20 != 0) {
                                                        v7_4 = v0_20.p();
                                                        int v8_5 = com.yunke.helper.script.Script.a.n();
                                                        int v14_1 = new StringBuilder();
                                                        v14_1.append("进入消息列表---");
                                                        v14_1.append(v7_4);
                                                        v14_1.append("--");
                                                        v14_1.append(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p);
                                                        v14_1.append("---");
                                                        v14_1.append(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.q);
                                                        com.yunke.util.j.a(v8_5, v14_1.toString());
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                                                        v8_3 = v11_0;
                                                        if (v8_3 >= v7_4) {
                                                            v26_0 = v12_0;
                                                            long v16 = 1000;
                                                            v12_1 = v11_0;
                                                            v13_2 = v5_4;
                                                            v1_1.a = v13_2;
                                                            v1_1.b = v4_2;
                                                            v1_1.c = 0;
                                                            v1_1.k = 15;
                                                            if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                                                                v0_5 = v4_2;
                                                                v4_9 = v13_2;
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                                v11_0 = v12_1;
                                                                v12_0 = v26_0;
                                                            } else {
                                                            }
                                                        } else {
                                                            v1_1.a = v5_4;
                                                            v1_1.b = v4_2;
                                                            v1_1.c = v0_20;
                                                            v1_1.e = v7_4;
                                                            v1_1.f = v8_3;
                                                            v1_1.k = 7;
                                                            int v10_7 = v5_4.G(v1_1);
                                                            if (v10_7 != v3_0) {
                                                                v15_0 = v0_20;
                                                                v13_0 = v7_4;
                                                                v0_2 = v10_7;
                                                                v10_1 = v5_4;
                                                                v5_1 = v4_2;
                                                                if (!((Boolean) v0_2).booleanValue()) {
                                                                    Object v23_2;
                                                                    int v0_23 = v15_0.o(v8_3);
                                                                    if (v0_23 != 0) {
                                                                        if (v0_23.isVisibleToUser()) {
                                                                            int v4_13 = com.yunke.helper.script.Script.a;
                                                                            int v7_5 = v4_13.n();
                                                                            int v14_3 = new StringBuilder();
                                                                            v26_0 = v12_0;
                                                                            v14_3.append("进入消息列表---index---");
                                                                            v14_3.append(v8_3);
                                                                            com.yunke.util.j.a(v7_5, v14_3.toString());
                                                                            int v7_6 = com.yunke.rpa.api.By.a;
                                                                            int v12_6 = v0_23.N(v7_6.q("android.widget.RelativeLayout"));
                                                                            if (v12_6 != 0) {
                                                                                com.yunke.rpa.api.By v18_0 = v12_6.F();
                                                                                if ((v18_0 != null) && (!android.text.TextUtils.isEmpty(v18_0))) {
                                                                                    int v0_25 = v18_0;
                                                                                    if ((v0_25 != 0) && (!android.text.TextUtils.isEmpty(v0_25))) {
                                                                                        if ((v8_3 >= 3) || ((!kotlin.text.StringsKt.contains$default(v0_25, "赞和收藏", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_25, "新增关注", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v0_25, "评论和@", 0, 2, 0))))) {
                                                                                            int v4_15 = v4_13.n();
                                                                                            int v9_4 = new StringBuilder();
                                                                                            v9_4.append("进入消息列表---textMsg---");
                                                                                            v9_4.append(v0_25);
                                                                                            com.yunke.util.j.a(v4_15, v9_4.toString());
                                                                                            v9_0 = 2;
                                                                                            if (!kotlin.text.StringsKt.contains$default(v0_25, "未读", 0, 2, 0)) {
                                                                                                v12_1 = 0;
                                                                                                v26_0 = 1;
                                                                                                if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p) {
                                                                                                    v4_2 = v5_1;
                                                                                                    v5_4 = v10_1;
                                                                                                    v7_4 = v13_0;
                                                                                                    v0_20 = v15_0;
                                                                                                    v8_3++;
                                                                                                    v11_0 = v12_1;
                                                                                                    v12_0 = v26_0;
                                                                                                } else {
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                }
                                                                                            } else {
                                                                                                int v4_20 = (v12_6.l().left + ((v12_6.l().right - v12_6.l().left) / 2));
                                                                                                int v11_12 = (v12_6.l().top + ((v12_6.l().bottom - v12_6.l().top) / 2));
                                                                                                v1_1.a = v10_1;
                                                                                                v1_1.b = v5_1;
                                                                                                v1_1.c = v15_0;
                                                                                                v1_1.d = v0_25;
                                                                                                v1_1.e = v13_0;
                                                                                                v1_1.f = v8_3;
                                                                                                v1_1.g = v4_20;
                                                                                                v1_1.h = v11_12;
                                                                                                v1_1.k = 8;
                                                                                                Object v23_0 = v1_1;
                                                                                                int v19_1 = v4_20;
                                                                                                int v20_0 = v11_12;
                                                                                                if (com.yunke.rpa.api.By.R(v7_6, v19_1, v20_0, 0, 0, v23_0, 8, 0) != v3_0) {
                                                                                                    v8_0 = v0_25;
                                                                                                    v0_1 = v8_3;
                                                                                                    v7_9 = v19_1;
                                                                                                    v4_21 = v20_0;
                                                                                                    v1_1 = v23_0;
                                                                                                    int v9_8 = com.yunke.helper.script.Script.a.n();
                                                                                                    int v11_14 = new StringBuilder();
                                                                                                    v11_14.append("进入消息列表---textMsg---点击了列表--");
                                                                                                    v11_14.append(v7_9);
                                                                                                    v11_14.append("---");
                                                                                                    v11_14.append(v4_21);
                                                                                                    com.yunke.util.j.a(v9_8, v11_14.toString());
                                                                                                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p = 0;
                                                                                                    v1_1.a = v10_1;
                                                                                                    v1_1.b = v5_1;
                                                                                                    v1_1.c = v15_0;
                                                                                                    v1_1.d = v8_0;
                                                                                                    v1_1.e = v13_0;
                                                                                                    v1_1.f = v0_1;
                                                                                                    v1_1.k = 9;
                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                                        v4_14 = v0_1;
                                                                                                        v14_15 = v5_1;
                                                                                                        v7_10 = v13_0;
                                                                                                        v13_4 = v15_0;
                                                                                                        v15_5 = v10_1;
                                                                                                        v9_0 = 2;
                                                                                                        v12_1 = 0;
                                                                                                        if (!kotlin.text.StringsKt.contains$default(v8_0, "陌生人消息", 0, 2, 0)) {
                                                                                                            int v0_28 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                                                            v0_28.setType("message_reply_xhs");
                                                                                                            int v5_12 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                                                                                                            if (v5_12 == 0) {
                                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                                v5_12 = 0;
                                                                                                            }
                                                                                                            v0_28.setThirdUserId(v5_12.getId());
                                                                                                            int v5_14 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                                                                                                            if (v5_14 == 0) {
                                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                                v5_14 = 0;
                                                                                                            }
                                                                                                            v0_28.setThirdUserNickName(v5_14.getName());
                                                                                                            v1_1.a = v15_5;
                                                                                                            v1_1.b = v14_15;
                                                                                                            v1_1.c = v13_4;
                                                                                                            v1_1.d = 0;
                                                                                                            v1_1.e = v7_10;
                                                                                                            v1_1.f = v4_14;
                                                                                                            v1_1.k = 11;
                                                                                                            if (v15_5.t0(v8_0, v14_15, v0_28, v1_1) == v3_0) {
                                                                                                            }
                                                                                                        } else {
                                                                                                            v1_1.a = v15_5;
                                                                                                            v1_1.b = v14_15;
                                                                                                            v1_1.c = v13_4;
                                                                                                            v1_1.d = 0;
                                                                                                            v1_1.e = v7_10;
                                                                                                            v1_1.f = v4_14;
                                                                                                            v1_1.k = 10;
                                                                                                            if (v15_5.e0(v1_1) == v3_0) {
                                                                                                            }
                                                                                                        }
                                                                                                        v8_9 = v13_4;
                                                                                                        v13_6 = v14_15;
                                                                                                        v14_17 = v15_5;
                                                                                                        int v0_34 = com.yunke.rpa.api.By.a.z("返回").w0(v26_0);
                                                                                                        v1_1.a = v14_17;
                                                                                                        v1_1.b = v13_6;
                                                                                                        v1_1.c = v8_9;
                                                                                                        v1_1.e = v7_10;
                                                                                                        v1_1.f = v4_14;
                                                                                                        v1_1.k = 12;
                                                                                                        v0_2 = v0_34.l0(1000, v1_1);
                                                                                                        if (v0_2 != v3_0) {
                                                                                                            com.yunke.rpa.api.By v18_4 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                                                                            if (v18_4 == null) {
                                                                                                                v15_0 = v8_9;
                                                                                                                v5_1 = v13_6;
                                                                                                                v13_0 = v7_10;
                                                                                                                v8_3 = v4_14;
                                                                                                                v10_1 = v14_17;
                                                                                                            } else {
                                                                                                                v1_1.a = v14_17;
                                                                                                                v1_1.b = v13_6;
                                                                                                                v1_1.c = v8_9;
                                                                                                                v1_1.e = v7_10;
                                                                                                                v1_1.f = v4_14;
                                                                                                                v1_1.k = 13;
                                                                                                                int v21_1 = v1_1;
                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v18_4, 0, 0, v21_1, 2, 0) != v3_0) {
                                                                                                                    v1_1 = v21_1;
                                                                                                                    v15_4 = v13_6;
                                                                                                                    v13_0 = v7_10;
                                                                                                                    v7_8 = v14_17;
                                                                                                                    v14_7 = v8_9;
                                                                                                                    v1_1.a = v7_8;
                                                                                                                    v1_1.b = v15_4;
                                                                                                                    v1_1.c = v14_7;
                                                                                                                    v1_1.e = v13_0;
                                                                                                                    v1_1.f = v4_14;
                                                                                                                    v1_1.k = 14;
                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                                                        v5_1 = v15_4;
                                                                                                                        v15_0 = v14_7;
                                                                                                                        v14_17 = v7_8;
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
                                                                                            v4_2 = v5_1;
                                                                                            v13_2 = v10_1;
                                                                                            v1_1 = v23_2;
                                                                                        } else {
                                                                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p = 0;
                                                                                            int v0_41 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.r;
                                                                                            if (v0_41 <= 3) {
                                                                                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.r = (v0_41 + 1);
                                                                                                v23_2 = v1_1;
                                                                                            } else {
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v26_0);
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        v23_2 = v1_1;
                                                                                        v9_0 = 2;
                                                                                        v12_1 = 0;
                                                                                        if (v8_3 != (v13_0 - 1)) {
                                                                                            v26_0 = 1;
                                                                                            v1_1 = v23_2;
                                                                                        } else {
                                                                                            com.yunke.util.j.a(v4_13.n(), "111");
                                                                                            if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p) {
                                                                                                v26_0 = 1;
                                                                                            } else {
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    int v9_1;
                                                                                    v12_6 = v0_23.N(v7_6.q("android.view.ViewGroup"));
                                                                                    int v0_24 = v4_13.n();
                                                                                    if (v12_6 == 0) {
                                                                                        v9_1 = 0;
                                                                                    } else {
                                                                                        v9_1 = v12_6.F();
                                                                                    }
                                                                                    int v11_2 = new StringBuilder();
                                                                                    v11_2.append("进入消息列表---获取viewGroup--");
                                                                                    v11_2.append(v9_1);
                                                                                    com.yunke.util.j.a(v0_24, v11_2.toString());
                                                                                    if (v12_6 != 0) {
                                                                                        v18_0 = v12_6.F();
                                                                                    } else {
                                                                                        if (v8_3 != (v13_0 - 1)) {
                                                                                            v23_2 = v1_1;
                                                                                        } else {
                                                                                            if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p) {
                                                                                                int v0_50 = v4_13.n();
                                                                                                int v2_15 = new StringBuilder();
                                                                                                v2_15.append("000");
                                                                                                v2_15.append(v8_3);
                                                                                                v2_15.append("---");
                                                                                                v2_15.append(v13_0);
                                                                                                com.yunke.util.j.a(v0_50, v2_15.toString());
                                                                                                v23_2 = v1_1;
                                                                                                v9_0 = 2;
                                                                                                v12_1 = 0;
                                                                                            } else {
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v26_0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                v9_0 = 2;
                                                                                v12_1 = 0;
                                                                            } else {
                                                                                if (v8_3 != (v13_0 - 1)) {
                                                                                    v23_2 = v1_1;
                                                                                    v12_1 = v11_0;
                                                                                } else {
                                                                                    if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p) {
                                                                                        int v0_54 = v4_13.n();
                                                                                        int v4_26 = new StringBuilder();
                                                                                        v4_26.append("000");
                                                                                        v4_26.append(v8_3);
                                                                                        v4_26.append("---");
                                                                                        v4_26.append(v13_0);
                                                                                        com.yunke.util.j.a(v0_54, v4_26.toString());
                                                                                        v23_2 = v1_1;
                                                                                        v12_1 = v11_0;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v26_0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (v8_3 != (v13_0 - 1)) {
                                                                                v23_2 = v1_1;
                                                                                v26_0 = v12_0;
                                                                                v16 = 1000;
                                                                                v12_1 = v11_0;
                                                                            } else {
                                                                                if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p) {
                                                                                    v23_2 = v1_1;
                                                                                    v26_0 = v12_0;
                                                                                    v16 = 1000;
                                                                                    v12_1 = v11_0;
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12_0);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (v8_3 != (v13_0 - 1)) {
                                                                        } else {
                                                                            if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12_0);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12_0);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                    }
                } else {
                }
            case 1:
                v4_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v5_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 2:
                v4_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v5_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                v4_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v5_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 4:
                v4_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v5_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 5:
                v4_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v5_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 6:
                v4_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v5_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 7:
                int v4_0 = v1_1.f;
                int v5_2 = v1_1.e;
                int v7_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                int v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = v5_2;
                v15_0 = v7_1;
                v5_1 = v8_2;
                v8_3 = v4_0;
                break;
            case 8:
                v4_21 = v1_1.h;
                v7_9 = v1_1.g;
                int v8_13 = v1_1.f;
                v13_0 = v1_1.e;
                int v14_22 = ((String) v1_1.d);
                v15_0 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v5_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_1 = v8_13;
                v26_0 = 1;
                v8_0 = v14_22;
                break;
            case 9:
                v4_14 = v1_1.f;
                v7_10 = v1_1.e;
                v8_0 = ((String) v1_1.d);
                v13_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_15 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v15_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v26_0 = 1;
                break;
            case 10:
            case 11:
                v4_14 = v1_1.f;
                v7_10 = v1_1.e;
                v8_9 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_6 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v14_17 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v26_0 = 1;
                v12_1 = 0;
                break;
            case 12:
                v4_14 = v1_1.f;
                v7_10 = v1_1.e;
                v8_9 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_6 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v14_17 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v12_1 = 0;
                break;
            case 13:
                v4_14 = v1_1.f;
                v7_10 = v1_1.e;
                v8_9 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_6 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v14_17 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v12_1 = 0;
                break;
            case 14:
                v4_14 = v1_1.f;
                v13_0 = v1_1.e;
                v14_7 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v15_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v7_8 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v12_1 = 0;
                break;
            case 15:
                v4_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v13_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v26_0 = 1;
                v16 = 1000;
                v12_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public static final synthetic Object g(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.J(p1, p2);
    }

    static synthetic Object g0(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.f0(p1, p2);
    }

    public static final synthetic Object h(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.L(p1);
    }

    private final Object h0(String p48, kotlin.coroutines.Continuation p49)
    {
        int v2_0;
        int v1_1;
        if (!(p49 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$o)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$o(this, p49);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$o) p49);
            int v2_31 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$o) p49).o;
            if ((v2_31 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$o) p49).o = (v2_31 - -2147483648);
                v2_0 = this;
            }
        }
        int v4_15;
        int v1_2;
        Object v8_5;
        int v13_3;
        int v4_17;
        com.yunke.helper.script.Script v5_22;
        Object v8_7;
        Object v0_6;
        Object v8_9;
        Object v8_10;
        int v4_21;
        int v6_0;
        Object v8_11;
        Object v0_8;
        int v4_22;
        int v2_9;
        int v1_10;
        int v1_11;
        int v6_4;
        java.util.Iterator v10_0;
        int v2_12;
        Object v0_13;
        Object v20;
        int v6_6;
        int v2_14;
        int v26_0;
        Object v0_14;
        int v4_28;
        int v6_7;
        java.util.Iterator v10_3;
        java.util.Iterator v10_4;
        int v4_30;
        int v6_9;
        Object v8_20;
        java.util.Iterator v24_0;
        Object v8_24;
        int v14_0;
        int v14_2;
        int v2_24;
        Object v0_97;
        Object v0_24;
        Object v8_28;
        int v11_4;
        int v2_26;
        String v3_2;
        int v11_6;
        int v2_28;
        int v11_7;
        boolean v15_0;
        int v11_8;
        int v2_30;
        boolean v15_1;
        boolean v15_2;
        com.yunke.rpa.api.By v23_0;
        boolean v15_3;
        com.yunke.rpa.api.By v9_0;
        int v6_25;
        Object v0_108;
        int v11_13;
        int v6_28;
        int v12_0;
        com.yunke.rpa.api.By v9_3;
        Object v0_36;
        com.yunke.rpa.api.By v9_4;
        int v12_1;
        int v7_0;
        int v12_2;
        int v7_1;
        int v12_3;
        boolean v15_10;
        int v7_2;
        Object v0_114;
        int v7_5;
        boolean v15_13;
        int v7_6;
        com.yunke.helper.script.Script v5_0;
        Object v0_45;
        Object v0_119;
        boolean v15_17;
        Object v0_121;
        Object v0_122;
        int v12_14;
        Object v0_124;
        Object v0_54;
        com.yunke.helper.script.Script v5_1;
        int v12_20;
        int v18_0;
        int v4_0;
        com.yunke.helper.script.Script v5_3;
        int v18_2;
        int v4_1;
        com.yunke.helper.script.Script v5_5;
        int v22_0;
        com.yunke.helper.script.Script v5_7;
        int v4_5;
        int v4_6;
        Object v0_64;
        int v7_26;
        int v4_7;
        int v4_8;
        int v4_9;
        com.yunke.helper.script.Script v5_12;
        int v22_9;
        int v4_13;
        Object v8_2;
        Object v0_71;
        Object v0_21 = v1_1.m;
        String v3_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Iterator v10_2 = ",";
        int v11_5 = "有未读消息";
        int v13_4 = "";
        int v14_1 = "---";
        switch (v1_1.o) {
            case 0:
                v18_2 = 0;
                kotlin.ResultKt.throwOnFailure(v0_21);
                v0_71 = p48;
                v6_9 = v2_0;
                v4_17 = "";
                v5_7 = 0;
                v1_1.a = v6_9;
                v1_1.b = v0_71;
                v1_1.c = v4_17;
                v1_1.i = v5_7;
                v7_26 = 1;
                v1_1.o = 1;
                Object v8_29 = v6_9.G(v1_1);
                if (v8_29 != v3_7) {
                    v6_28 = v0_71;
                    v0_124 = v8_29;
                    v8_28 = v6_9;
                    if (!((Boolean) v0_124).booleanValue()) {
                        com.yunke.helper.script.Script v5_25 = (v5_7 + v7_26);
                        if (v5_25 <= 60) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入陌生人私信列表");
                            v1_1.a = v8_28;
                            v1_1.b = v6_28;
                            v1_1.c = v4_17;
                            v1_1.i = v5_25;
                            v1_1.o = 2;
                            if (kotlinx.coroutines.DelayKt.delay(3000, v1_1) != v3_7) {
                                v4_30 = v4_17;
                                v5_22 = v6_28;
                                v6_25 = v8_28;
                                v0_122 = v5_25;
                                v1_1.a = v6_25;
                                v1_1.b = v5_22;
                                v1_1.c = v4_30;
                                v1_1.i = v0_122;
                                v1_1.o = 3;
                                int v7_30 = v6_25.T(v1_1);
                                if (v7_30 != v3_7) {
                                    v1_11 = v0_122;
                                    v0_121 = v7_30;
                                    v7_6 = v6_25;
                                    v6_7 = v5_22;
                                    v5_5 = v4_30;
                                    v4_28 = v1_1;
                                    v0_24 = ((com.yunke.rpa.uni.UiObject) v0_121);
                                    if (v0_24 != null) {
                                        v8_9 = v0_24.p();
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                                        com.yunke.rpa.api.By v9_23 = com.yunke.helper.script.Script.a.n();
                                        int v12_26 = new StringBuilder();
                                        v12_26.append("准备获取陌生人未读消息count==");
                                        v12_26.append(v8_9);
                                        com.yunke.util.j.a(v9_23, v12_26.toString());
                                        v9_4 = new StringBuilder();
                                        v4_6 = v1_11;
                                        v1_1 = v4_28;
                                        v12_3 = v18_2;
                                        if (v12_3 >= v8_9) {
                                            v23_0 = v10_2;
                                            v24_0 = v11_5;
                                            v26_0 = v13_4;
                                            v2_14 = v14_1;
                                            v10_0 = v3_7;
                                            v8_11 = v9_4.toString();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_11, "roundSignature.toString()");
                                            if ((v8_11.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v8_11, v5_5))) {
                                                v1_1.a = v7_6;
                                                v1_1.b = v6_7;
                                                v1_1.c = v8_11;
                                                v1_1.d = 0;
                                                v1_1.e = 0;
                                                v1_1.f = 0;
                                                v1_1.g = 0;
                                                v1_1.h = 0;
                                                v1_1.i = v4_6;
                                                v1_1.o = 20;
                                                if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v10_0) {
                                                    v5_7 = v4_6;
                                                    v4_17 = v8_11;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取陌生人私信中");
                                                    v14_1 = v2_14;
                                                    v0_71 = v6_7;
                                                    v6_9 = v7_6;
                                                    v3_7 = v10_0;
                                                    v10_2 = v23_0;
                                                    v11_5 = v24_0;
                                                    v13_4 = v26_0;
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "连续两轮陌生人会话名单一致，扫描无进展，放弃本阶段");
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            }
                                        } else {
                                            v1_1.a = v7_6;
                                            v1_1.b = v6_7;
                                            v1_1.c = v5_5;
                                            v1_1.d = v0_24;
                                            v1_1.e = v9_4;
                                            v1_1.f = 0;
                                            v1_1.g = 0;
                                            v1_1.h = 0;
                                            v1_1.i = v4_6;
                                            v1_1.j = v8_9;
                                            v1_1.k = v12_3;
                                            v1_1.o = 4;
                                            boolean v15_23 = v7_6.G(v1_1);
                                            if (v15_23 != v3_7) {
                                                v8_7 = v0_24;
                                                v0_119 = v15_23;
                                                v15_17 = v5_5;
                                                v5_12 = v4_6;
                                                v4_8 = v8_9;
                                                if (!((Boolean) v0_119).booleanValue()) {
                                                    Object v0_134 = v8_7.o(v12_3);
                                                    if (v0_134 != null) {
                                                        int v2_32 = com.yunke.rpa.api.By.a;
                                                        v22_9 = v11_5;
                                                        v23_0 = v10_2;
                                                        java.util.Iterator v10_6 = v0_134.N(v2_32.q("android.widget.RelativeLayout").w0(1));
                                                        if (v10_6 != null) {
                                                            int v48_11;
                                                            int v4_34;
                                                            com.yunke.helper.script.Script v25_0;
                                                            v11_8 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                            v11_8.element = v10_6.F();
                                                            v10_4 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                            java.util.Iterator v24_1 = v3_7;
                                                            if (!android.text.TextUtils.isEmpty(((CharSequence) v11_8.element))) {
                                                                v25_0 = v4_8;
                                                                v48_11 = v12_3;
                                                                v4_34 = v23_0;
                                                            } else {
                                                                int v2_34 = v0_134.I(v2_32.q("android.widget.TextView"));
                                                                String v3_17 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                                                                v48_11 = v12_3;
                                                                v10_4.element = v3_17.h(v2_34);
                                                                v25_0 = v4_8;
                                                                if (v2_34.size() != 4) {
                                                                    v4_34 = v23_0;
                                                                    int v2_35 = v3_17.d(v2_34);
                                                                    if (v2_35 != 0) {
                                                                        v11_8.element = v2_35;
                                                                    }
                                                                } else {
                                                                    if (kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v2_34.get((v2_34.size() - 1))).Q0()) != null) {
                                                                        v11_8.element = v13_4;
                                                                        String v3_6 = v2_34.size();
                                                                        int v12_8 = v18_2;
                                                                        while (v12_8 < v3_6) {
                                                                            int v4_11;
                                                                            String vtmp118 = ((com.yunke.rpa.uni.UiObject) v2_34.get(v12_8)).Q0();
                                                                            if (v12_8 != (v2_34.size() - 1)) {
                                                                                v4_11 = vtmp118;
                                                                            } else {
                                                                                v4_11 = v22_9;
                                                                            }
                                                                            String v19_5 = v3_6;
                                                                            String v3_4 = v11_8.element;
                                                                            int v26_2 = v12_8;
                                                                            int v12_7 = new StringBuilder();
                                                                            v12_7.append(v3_4);
                                                                            v12_7.append(v4_11);
                                                                            v12_7.append(v23_0);
                                                                            v11_8.element = v12_7.toString();
                                                                            v12_8 = (v26_2 + 1);
                                                                            v3_6 = v19_5;
                                                                        }
                                                                    }
                                                                    v4_34 = v23_0;
                                                                }
                                                            }
                                                            int v2_36 = com.yunke.helper.script.Script.a;
                                                            String v3_24 = v2_36.n();
                                                            int v12_32 = v11_8.element;
                                                            String v19_6 = v2_36;
                                                            int v2_38 = new StringBuilder();
                                                            v23_0 = v4_34;
                                                            v2_38.append("准备获取陌生人privateBtn");
                                                            v2_38.append(v18_2);
                                                            v2_38.append(v14_1);
                                                            v2_38.append(v12_32);
                                                            com.yunke.util.j.a(v3_24, v2_38.toString());
                                                            v9_4.append(((String) v11_8.element));
                                                            v9_4.append("|");
                                                            int v2_43 = v11_8.element;
                                                            if ((v2_43 != 0) && (!android.text.TextUtils.isEmpty(((CharSequence) v2_43)))) {
                                                                int v2_46 = v11_8.element;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_46);
                                                                v26_0 = v13_4;
                                                                if (!kotlin.text.StringsKt.contains$default(((CharSequence) v2_46), "未读", 0, 2, 0)) {
                                                                    v10_0 = v24_1;
                                                                    v18_2 = 0;
                                                                    v24_0 = v22_9;
                                                                    v22_0 = v14_1;
                                                                    v5_1 = v25_0;
                                                                    v4_1 = v48_11;
                                                                    v12_0 = v15_17;
                                                                    v15_1 = v7_6;
                                                                    v7_5 = v6_7;
                                                                    v6_6 = v5_12;
                                                                    if (v4_1 != (v5_1 - 1)) {
                                                                        v2_14 = v22_0;
                                                                        v0_24 = v8_7;
                                                                        v8_9 = v5_1;
                                                                        v5_5 = v12_0;
                                                                        v12_3 = v4_1;
                                                                        v4_6 = v6_6;
                                                                        v6_7 = v7_5;
                                                                        v7_6 = v15_1;
                                                                        v12_3++;
                                                                        v14_1 = v2_14;
                                                                        v3_7 = v10_0;
                                                                        v10_2 = v23_0;
                                                                        v11_5 = v24_0;
                                                                        v13_4 = v26_0;
                                                                    } else {
                                                                        v1_1.a = v15_1;
                                                                        v1_1.b = v7_5;
                                                                        v1_1.c = v12_0;
                                                                        v1_1.d = v9_4;
                                                                        v1_1.e = 0;
                                                                        v1_1.f = 0;
                                                                        v1_1.g = 0;
                                                                        v1_1.h = 0;
                                                                        v1_1.i = v6_6;
                                                                        v1_1.j = v5_1;
                                                                        v1_1.k = v4_1;
                                                                        v1_1.o = 19;
                                                                        v0_21 = v15_1.k0(v8_7, v1_1);
                                                                        if (v0_21 != v10_0) {
                                                                            v8_10 = v6_6;
                                                                            if (((Boolean) v0_21).booleanValue()) {
                                                                                v2_14 = v22_0;
                                                                                v6_7 = v7_5;
                                                                                v4_6 = v8_10;
                                                                                v5_5 = v12_0;
                                                                                v7_6 = v15_1;
                                                                            } else {
                                                                                Object v0_30 = com.yunke.helper.script.Script.a.n();
                                                                                int v1_4 = new StringBuilder();
                                                                                v1_4.append("1111000");
                                                                                v1_4.append(v4_1);
                                                                                v1_4.append(v22_0);
                                                                                v1_4.append(v5_1);
                                                                                com.yunke.util.j.a(v0_30, v1_4.toString());
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                    v1_1.a = v7_6;
                                                                    v1_1.b = v6_7;
                                                                    v1_1.c = v15_17;
                                                                    v1_1.d = v8_7;
                                                                    v1_1.e = v9_4;
                                                                    v1_1.f = v0_134;
                                                                    v1_1.g = v11_8;
                                                                    v1_1.h = v10_4;
                                                                    v1_1.i = v5_12;
                                                                    v4_22 = v25_0;
                                                                    v1_1.j = v4_22;
                                                                    v12_20 = v48_11;
                                                                    v1_1.k = v12_20;
                                                                    v1_1.o = 8;
                                                                    int v2_50 = v7_6.G(v1_1);
                                                                    v3_7 = v24_1;
                                                                    if (v2_50 != v3_7) {
                                                                        v8_24 = v0_134;
                                                                        v0_114 = v2_50;
                                                                        v2_30 = v8_7;
                                                                        if (!((Boolean) v0_114).booleanValue()) {
                                                                            Object v0_137 = v11_8.element;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_137);
                                                                            Object v0_138 = ((String) v0_137);
                                                                            v1_1.a = v7_6;
                                                                            v1_1.b = v6_7;
                                                                            v1_1.c = v15_17;
                                                                            v1_1.d = v2_30;
                                                                            v1_1.e = v9_4;
                                                                            v1_1.f = v8_24;
                                                                            v1_1.g = v11_8;
                                                                            v1_1.h = v10_4;
                                                                            v1_1.i = v5_12;
                                                                            v1_1.j = v4_22;
                                                                            v1_1.k = v12_20;
                                                                            v1_1.o = 9;
                                                                            v0_108 = v7_6.J(v0_138, v1_1);
                                                                            if (v0_108 != v3_7) {
                                                                                v11_7 = v1_1;
                                                                                v1_10 = v5_12;
                                                                                v5_1 = v4_22;
                                                                                v4_21 = v12_20;
                                                                                v12_0 = v15_17;
                                                                                v15_13 = v11_8;
                                                                                v10_3 = v2_30;
                                                                                v2_28 = v10_4;
                                                                                java.util.Iterator v24_2;
                                                                                String v19_7;
                                                                                int v48_12;
                                                                                Object v0_140 = ((Number) v0_108).intValue();
                                                                                if (v0_140 != null) {
                                                                                    v48_12 = v0_140;
                                                                                    v24_2 = v3_7;
                                                                                    v19_7 = v4_21;
                                                                                    v0_97 = v22_9;
                                                                                    v22_0 = v14_1;
                                                                                    v3_2 = v48_12;
                                                                                } else {
                                                                                    int v13_8 = v15_13.element;
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_8);
                                                                                    v48_12 = v0_140;
                                                                                    v24_2 = v3_7;
                                                                                    v19_7 = v4_21;
                                                                                    v0_97 = v22_9;
                                                                                    v22_0 = v14_1;
                                                                                    if (!kotlin.text.StringsKt.contains$default(((CharSequence) v13_8), v0_97, 0, 2, 0)) {
                                                                                    } else {
                                                                                        v3_2 = 1;
                                                                                    }
                                                                                }
                                                                                int v4_43 = com.yunke.helper.script.Script.a.n();
                                                                                int v13_12 = new StringBuilder();
                                                                                v13_12.append("准备获取陌生人未读消息数");
                                                                                v13_12.append(v3_2);
                                                                                com.yunke.util.j.a(v4_43, v13_12.toString());
                                                                                if (v3_2 <= null) {
                                                                                    v20 = v12_0;
                                                                                    v10_0 = v24_2;
                                                                                    v24_0 = v0_97;
                                                                                    v15_1 = v7_6;
                                                                                    v8_7 = v10_3;
                                                                                    v4_1 = v19_7;
                                                                                    v18_2 = 0;
                                                                                    v7_5 = v6_7;
                                                                                    v6_6 = v1_10;
                                                                                    v1_1 = v11_7;
                                                                                } else {
                                                                                    if ((!v8_24.isClickable()) || (!v8_24.isEnabled())) {
                                                                                        v11_7.a = v7_6;
                                                                                        v11_7.b = v6_7;
                                                                                        v11_7.c = v12_0;
                                                                                        v11_7.d = v10_3;
                                                                                        v11_7.e = v9_4;
                                                                                        v11_7.f = v15_13;
                                                                                        v11_7.g = v2_28;
                                                                                        v11_7.h = 0;
                                                                                        v11_7.i = v1_10;
                                                                                        v11_7.j = v5_1;
                                                                                        int v13_15 = v19_7;
                                                                                        v11_7.k = v13_15;
                                                                                        v11_7.l = v3_2;
                                                                                        v11_7.o = 10;
                                                                                        v20 = v12_0;
                                                                                        v10_0 = v24_2;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v8_24, 0, 0, v11_7, 2, 0) != v10_0) {
                                                                                            v8_20 = v2_28;
                                                                                            v12_14 = v10_3;
                                                                                            v4_1 = v13_15;
                                                                                            v2_26 = v1_10;
                                                                                            v1_1 = v11_7;
                                                                                            v11_13 = v20;
                                                                                            v1_1.a = v7_6;
                                                                                            v1_1.b = v6_7;
                                                                                            v1_1.c = v11_13;
                                                                                            v1_1.d = v12_14;
                                                                                            v1_1.e = v9_4;
                                                                                            v1_1.f = v15_13;
                                                                                            v1_1.g = v8_20;
                                                                                            v1_1.h = 0;
                                                                                            v1_1.i = v2_26;
                                                                                            v1_1.j = v5_1;
                                                                                            v1_1.k = v4_1;
                                                                                            v1_1.l = v3_2;
                                                                                            v1_1.o = 11;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v10_0) {
                                                                                                v15_10 = v11_13;
                                                                                                v11_6 = v6_7;
                                                                                                v6_6 = v2_26;
                                                                                                v2_24 = v15_13;
                                                                                                v14_2 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                                                v14_2.setType("message_reply_xhs");
                                                                                                Object v8_1 = ((String) v8_20.element);
                                                                                                if (v8_1 != null) {
                                                                                                    v24_0 = v0_97;
                                                                                                } else {
                                                                                                    int v2_51 = v2_24.element;
                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_51);
                                                                                                    int v2_52 = kotlin.text.StringsKt.split$default(((CharSequence) v2_51), new String[] {v23_0, v23_0}), 0, 0, 6, 0);
                                                                                                    v24_0 = v0_97;
                                                                                                    Object v8_35 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_52, 10));
                                                                                                    Object v0_1 = v2_52.iterator();
                                                                                                    while (v0_1.hasNext()) {
                                                                                                        v8_35.add(kotlin.text.StringsKt.trim(((String) v0_1.next())).toString());
                                                                                                    }
                                                                                                    v8_1 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v8_35));
                                                                                                }
                                                                                                if (!android.text.TextUtils.isEmpty(v8_1)) {
                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v8_1);
                                                                                                    v1_1.a = v7_6;
                                                                                                    v1_1.b = v11_6;
                                                                                                    v1_1.c = v15_10;
                                                                                                    v1_1.d = v12_14;
                                                                                                    v1_1.e = v9_4;
                                                                                                    v1_1.f = v14_2;
                                                                                                    v1_1.g = 0;
                                                                                                    v1_1.i = v6_6;
                                                                                                    v1_1.j = v5_1;
                                                                                                    v1_1.k = v4_1;
                                                                                                    v1_1.l = v3_2;
                                                                                                    v1_1.o = 13;
                                                                                                    v0_8 = v7_6.R(v14_2, v8_1, v1_1);
                                                                                                    if (v0_8 != v10_0) {
                                                                                                        v8_2 = v9_4;
                                                                                                        v9_0 = v12_14;
                                                                                                        v12_0 = v15_10;
                                                                                                        v15_0 = v11_6;
                                                                                                        if (!((Boolean) v0_8).booleanValue()) {
                                                                                                            v18_0 = v15_0;
                                                                                                            v15_1 = v7_6;
                                                                                                            v7_5 = v18_0;
                                                                                                            v9_4 = v8_2;
                                                                                                            v8_7 = v9_0;
                                                                                                            v18_2 = 0;
                                                                                                        } else {
                                                                                                            v1_1.a = v7_6;
                                                                                                            v1_1.b = v15_0;
                                                                                                            v1_1.c = v12_0;
                                                                                                            v1_1.d = v9_0;
                                                                                                            v1_1.e = v8_2;
                                                                                                            v1_1.f = v14_2;
                                                                                                            v1_1.i = v6_6;
                                                                                                            v1_1.j = v5_1;
                                                                                                            v1_1.k = v4_1;
                                                                                                            v1_1.l = v3_2;
                                                                                                            v1_1.o = 14;
                                                                                                            if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v10_0) {
                                                                                                                v7_0 = v14_2;
                                                                                                                v0_13 = v7_6;
                                                                                                                int v2_3 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                                                                                                                if (v2_3 == 0) {
                                                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                                    v2_3 = 0;
                                                                                                                }
                                                                                                                v7_0.setThirdUserId(v2_3.getId());
                                                                                                                int v2_5 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j;
                                                                                                                if (v2_5 == 0) {
                                                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                                    v2_5 = 0;
                                                                                                                }
                                                                                                                v7_0.setThirdUserNickName(v2_5.getName());
                                                                                                                int v2_10 = com.yunke.rpa.api.By.a.z("确认聊天").w0(1);
                                                                                                                v1_1.a = v0_13;
                                                                                                                v1_1.b = v15_0;
                                                                                                                v1_1.c = v12_0;
                                                                                                                v1_1.d = v9_0;
                                                                                                                v1_1.e = v8_2;
                                                                                                                v1_1.f = v7_0;
                                                                                                                v1_1.i = v6_6;
                                                                                                                v1_1.j = v5_1;
                                                                                                                v1_1.k = v4_1;
                                                                                                                v1_1.l = v3_2;
                                                                                                                v1_1.o = 15;
                                                                                                                int v2_11 = v2_10.l0(2000, v1_1);
                                                                                                                if (v2_11 != v10_0) {
                                                                                                                    v13_3 = v7_0;
                                                                                                                    v7_1 = v1_1;
                                                                                                                    v1_2 = v0_13;
                                                                                                                    v0_14 = v2_11;
                                                                                                                    v11_4 = v5_1;
                                                                                                                    v14_0 = v8_2;
                                                                                                                    v5_0 = v15_0;
                                                                                                                    v15_3 = v9_0;
                                                                                                                    v2_12 = v4_1;
                                                                                                                    v4_0 = v12_0;
                                                                                                                    v12_1 = v6_6;
                                                                                                                    Object v0_15 = ((com.yunke.rpa.uni.UiObject) v0_14);
                                                                                                                    if (v0_15 == null) {
                                                                                                                        v6_0 = v1_2;
                                                                                                                        v4_1 = v2_12;
                                                                                                                        v1_1 = v7_1;
                                                                                                                        v5_1 = v11_4;
                                                                                                                        v7_2 = v12_1;
                                                                                                                        v8_2 = v14_0;
                                                                                                                        v9_0 = v15_3;
                                                                                                                        v15_2 = v5_0;
                                                                                                                        v12_0 = v4_0;
                                                                                                                        v1_1.a = v6_0;
                                                                                                                        v1_1.b = v15_2;
                                                                                                                        v1_1.c = v12_0;
                                                                                                                        v1_1.d = v9_0;
                                                                                                                        v1_1.e = v8_2;
                                                                                                                        v1_1.f = 0;
                                                                                                                        v1_1.i = v7_2;
                                                                                                                        v1_1.j = v5_1;
                                                                                                                        v1_1.k = v4_1;
                                                                                                                        v1_1.o = 18;
                                                                                                                        v0_21 = v6_0.O(v15_2, v3_2, v13_3, v1_1);
                                                                                                                        if (v0_21 != v10_0) {
                                                                                                                            ((Boolean) v0_21).getClass();
                                                                                                                            v18_0 = v15_2;
                                                                                                                            v15_1 = v6_0;
                                                                                                                            v6_6 = v7_2;
                                                                                                                        } else {
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v7_1.a = v1_2;
                                                                                                                        v7_1.b = v5_0;
                                                                                                                        v7_1.c = v4_0;
                                                                                                                        v7_1.d = v15_3;
                                                                                                                        v7_1.e = v14_0;
                                                                                                                        v7_1.f = v13_3;
                                                                                                                        v7_1.i = v12_1;
                                                                                                                        v7_1.j = v11_4;
                                                                                                                        v7_1.k = v2_12;
                                                                                                                        v7_1.l = v3_2;
                                                                                                                        v7_1.o = 16;
                                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v0_15, 0, 0, v7_1, 2, 0) != v10_0) {
                                                                                                                            v5_3 = v2_12;
                                                                                                                            v4_5 = v3_2;
                                                                                                                            v6_4 = v11_4;
                                                                                                                            v8_5 = v13_3;
                                                                                                                            v9_3 = v14_0;
                                                                                                                            v2_9 = v4_0;
                                                                                                                            v0_6 = v1_2;
                                                                                                                            v1_1 = v7_1;
                                                                                                                            v7_2 = v12_1;
                                                                                                                            v12_2 = v15_3;
                                                                                                                            v15_2 = v5_0;
                                                                                                                            v1_1.a = v0_6;
                                                                                                                            v1_1.b = v15_2;
                                                                                                                            v1_1.c = v2_9;
                                                                                                                            v1_1.d = v12_2;
                                                                                                                            v1_1.e = v9_3;
                                                                                                                            v1_1.f = v8_5;
                                                                                                                            v1_1.i = v7_2;
                                                                                                                            v1_1.j = v6_4;
                                                                                                                            v1_1.k = v5_3;
                                                                                                                            v1_1.l = v4_5;
                                                                                                                            v1_1.o = 17;
                                                                                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v10_0) {
                                                                                                                                v3_2 = v4_5;
                                                                                                                                v4_1 = v5_3;
                                                                                                                                v5_1 = v6_4;
                                                                                                                                v6_0 = v0_6;
                                                                                                                                v13_3 = v8_5;
                                                                                                                                v8_2 = v9_3;
                                                                                                                                v9_0 = v12_2;
                                                                                                                                v12_0 = v2_9;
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
                                                                                                    }
                                                                                                } else {
                                                                                                    if (v4_1 != (v5_1 - 1)) {
                                                                                                        v8_9 = v5_1;
                                                                                                        v0_24 = v12_14;
                                                                                                        v5_5 = v15_10;
                                                                                                        v2_14 = v22_0;
                                                                                                        v18_2 = 0;
                                                                                                        v12_3 = v4_1;
                                                                                                        v4_6 = v6_6;
                                                                                                        v6_7 = v11_6;
                                                                                                    } else {
                                                                                                        v1_1.a = v7_6;
                                                                                                        v1_1.b = v11_6;
                                                                                                        v1_1.c = v15_10;
                                                                                                        v1_1.d = v9_4;
                                                                                                        v1_1.e = 0;
                                                                                                        v1_1.f = 0;
                                                                                                        v1_1.g = 0;
                                                                                                        v1_1.i = v6_6;
                                                                                                        v1_1.o = 12;
                                                                                                        v0_36 = v7_6.k0(v12_14, v1_1);
                                                                                                        if (v0_36 != v10_0) {
                                                                                                            v4_7 = v9_4;
                                                                                                            v5_5 = v15_10;
                                                                                                            if (((Boolean) v0_36).booleanValue()) {
                                                                                                                v9_4 = v4_7;
                                                                                                                v4_6 = v6_6;
                                                                                                                v6_7 = v11_6;
                                                                                                                v2_14 = v22_0;
                                                                                                                v18_2 = 0;
                                                                                                            } else {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                            }
                                                                                                        } else {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.rpa.uni.UiObject.u(v8_24, 0, 0, 2, 0);
                                                                                        v8_20 = v2_28;
                                                                                        v4_1 = v19_7;
                                                                                        v2_26 = v1_10;
                                                                                        v1_1 = v11_7;
                                                                                        v11_13 = v12_0;
                                                                                        v12_14 = v10_3;
                                                                                        v10_0 = v24_2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v10_0 = v3_7;
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                v12_3 = v48_11;
                                                                v26_0 = v13_4;
                                                                v2_14 = v14_1;
                                                                v10_0 = v24_1;
                                                                v4_8 = v25_0;
                                                                v18_2 = 0;
                                                                v24_0 = v22_9;
                                                                if (v12_3 == (v4_8 - 1)) {
                                                                    com.yunke.util.j.a(v19_6.n(), "111");
                                                                    v1_1.a = v7_6;
                                                                    v1_1.b = v6_7;
                                                                    v1_1.c = v15_17;
                                                                    v1_1.d = v9_4;
                                                                    v1_1.e = 0;
                                                                    v1_1.i = v5_12;
                                                                    v1_1.o = 7;
                                                                    v0_45 = v7_6.k0(v8_7, v1_1);
                                                                    if (v0_45 != v10_0) {
                                                                        v4_9 = v9_4;
                                                                        if (((Boolean) v0_45).booleanValue()) {
                                                                            v9_4 = v4_9;
                                                                            v4_6 = v5_12;
                                                                            v5_5 = v15_17;
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if (v12_3 != (v4_8 - 1)) {
                                                                v10_0 = v3_7;
                                                                v26_0 = v13_4;
                                                                v2_14 = v14_1;
                                                                v24_0 = v22_9;
                                                            } else {
                                                                Object v0_51 = com.yunke.helper.script.Script.a.n();
                                                                int v2_22 = new StringBuilder();
                                                                v2_22.append("000");
                                                                v2_22.append(v12_3);
                                                                v2_22.append(v14_1);
                                                                v2_22.append(v4_8);
                                                                com.yunke.util.j.a(v0_51, v2_22.toString());
                                                                v1_1.a = v7_6;
                                                                v1_1.b = v6_7;
                                                                v1_1.c = v15_17;
                                                                v1_1.d = v9_4;
                                                                v1_1.e = 0;
                                                                v1_1.i = v5_12;
                                                                v1_1.o = 6;
                                                                v0_54 = v7_6.k0(v8_7, v1_1);
                                                                if (v0_54 != v3_7) {
                                                                    v4_13 = v9_4;
                                                                    if (((Boolean) v0_54).booleanValue()) {
                                                                        v10_0 = v3_7;
                                                                        v9_4 = v4_13;
                                                                        v4_6 = v5_12;
                                                                        v26_0 = v13_4;
                                                                        v2_14 = v14_1;
                                                                        v5_5 = v15_17;
                                                                        v24_0 = v22_9;
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (v12_3 != (v4_8 - 1)) {
                                                            v23_0 = v10_2;
                                                            v24_0 = v11_5;
                                                            v26_0 = v13_4;
                                                            v2_14 = v14_1;
                                                            v10_0 = v3_7;
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                                            v1_1.a = v7_6;
                                                            v1_1.b = v6_7;
                                                            v1_1.c = v15_17;
                                                            v1_1.d = v9_4;
                                                            v1_1.e = 0;
                                                            v1_1.i = v5_12;
                                                            v1_1.o = 5;
                                                            v0_64 = v7_6.k0(v8_7, v1_1);
                                                            if (v0_64 != v3_7) {
                                                                v4_15 = v9_4;
                                                                if (((Boolean) v0_64).booleanValue()) {
                                                                    v9_4 = v4_15;
                                                                    v4_6 = v5_12;
                                                                    v23_0 = v10_2;
                                                                    v24_0 = v11_5;
                                                                    v26_0 = v13_4;
                                                                    v2_14 = v14_1;
                                                                    v5_5 = v15_17;
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    v0_24 = v8_7;
                                                    v8_9 = v4_8;
                                                    v4_6 = v5_12;
                                                    v5_5 = v15_17;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_2);
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "陌生人私信扫描60轮未结束，放弃本阶段");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_26);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_2);
                    }
                } else {
                }
            case 1:
                int v22_17 = v0_21;
                v18_2 = 0;
                Object v0_123 = v1_1.i;
                v4_17 = ((String) v1_1.c);
                com.yunke.helper.script.Script v5_24 = ((String) v1_1.b);
                int v6_27 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_17);
                v8_28 = v6_27;
                v7_26 = 1;
                v6_28 = v5_24;
                v5_7 = v0_123;
                v0_124 = v22_17;
                break;
            case 2:
                v18_2 = 0;
                v0_122 = v1_1.i;
                v4_30 = ((String) v1_1.c);
                v5_22 = ((String) v1_1.b);
                v6_25 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                break;
            case 3:
                int v22_15 = v0_21;
                v18_2 = 0;
                Object v0_120 = v1_1.i;
                int v4_27 = ((String) v1_1.c);
                com.yunke.helper.script.Script v5_20 = ((String) v1_1.b);
                int v6_23 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_15);
                v7_6 = v6_23;
                v6_7 = v5_20;
                v5_5 = v4_27;
                v4_28 = v1_1;
                v1_11 = v0_120;
                v0_121 = v22_15;
                break;
            case 4:
                int v22_14 = v0_21;
                v18_2 = 0;
                Object v0_118 = v1_1.k;
                v4_8 = v1_1.j;
                v5_12 = v1_1.i;
                int v6_21 = ((StringBuilder) v1_1.e);
                int v7_25 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                Object v8_27 = ((String) v1_1.c);
                com.yunke.rpa.api.By v9_18 = ((String) v1_1.b);
                int v12_22 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_14);
                v9_4 = v6_21;
                v6_7 = v9_18;
                v15_17 = v8_27;
                v8_7 = v7_25;
                v7_6 = v12_22;
                v12_3 = v0_118;
                v0_119 = v22_14;
                break;
            case 5:
                int v22_13 = v0_21;
                v18_2 = 0;
                Object v0_117 = v1_1.i;
                v4_15 = ((StringBuilder) v1_1.d);
                com.yunke.helper.script.Script v5_18 = ((String) v1_1.c);
                v6_7 = ((String) v1_1.b);
                v7_6 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_13);
                v15_17 = v5_18;
                v5_12 = v0_117;
                v0_64 = v22_13;
                break;
            case 6:
                int v22_12 = v0_21;
                v18_2 = 0;
                Object v0_116 = v1_1.i;
                v4_13 = ((StringBuilder) v1_1.d);
                com.yunke.helper.script.Script v5_16 = ((String) v1_1.c);
                v6_7 = ((String) v1_1.b);
                v7_6 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_12);
                v15_17 = v5_16;
                v23_0 = ",";
                v5_12 = v0_116;
                v0_54 = v22_12;
                v22_9 = "有未读消息";
                break;
            case 7:
                int v22_11 = v0_21;
                v18_2 = 0;
                Object v0_115 = v1_1.i;
                v4_9 = ((StringBuilder) v1_1.d);
                com.yunke.helper.script.Script v5_14 = ((String) v1_1.c);
                v6_7 = ((String) v1_1.b);
                v7_6 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_11);
                v15_17 = v5_14;
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v2_14 = "---";
                v5_12 = v0_115;
                v10_0 = v3_7;
                v0_45 = v22_11;
                break;
            case 8:
                int v22_10 = v0_21;
                v4_22 = v1_1.j;
                v5_12 = v1_1.i;
                int v6_16 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.h);
                int v7_20 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.g);
                v8_24 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                v9_4 = ((StringBuilder) v1_1.e);
                int v12_19 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v15_17 = ((String) v1_1.c);
                com.yunke.rpa.api.By v23_5 = v1_1.k;
                int v48_9 = ((String) v1_1.b);
                Object v0_113 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_10);
                v7_6 = v0_113;
                v0_114 = v22_10;
                v22_9 = "有未读消息";
                v11_8 = v7_20;
                v2_30 = v12_19;
                v26_0 = "";
                v12_20 = v23_5;
                v23_0 = ",";
                v10_4 = v6_16;
                v6_7 = v48_9;
                break;
            case 9:
                int v22_8 = v0_21;
                int v4_20 = v1_1.j;
                com.yunke.helper.script.Script v5_11 = v1_1.i;
                int v6_14 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.h);
                int v7_18 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.g);
                v8_24 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                v9_4 = ((StringBuilder) v1_1.e);
                int v12_17 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                boolean v15_15 = ((String) v1_1.c);
                com.yunke.rpa.api.By v23_4 = v1_1.k;
                int v48_8 = ((String) v1_1.b);
                Object v0_107 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_8);
                v7_6 = v0_107;
                v0_108 = v22_8;
                v22_9 = "有未读消息";
                v11_7 = v1_1;
                v1_10 = v5_11;
                v5_1 = v4_20;
                v4_21 = v23_4;
                v23_0 = ",";
                v10_3 = v12_17;
                v12_0 = v15_15;
                v15_13 = v7_18;
                v2_28 = v6_14;
                v26_0 = "";
                v6_7 = v48_8;
                break;
            case 10:
                v4_1 = v1_1.k;
                v5_1 = v1_1.j;
                int v6_12 = v1_1.i;
                int v7_16 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.g);
                Object v8_22 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.f);
                v9_4 = ((StringBuilder) v1_1.e);
                v12_14 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                boolean v15_12 = ((String) v1_1.c);
                com.yunke.rpa.api.By v23_3 = v1_1.l;
                int v48_7 = ((String) v1_1.b);
                Object v0_102 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v10_0 = v3_7;
                v3_2 = v23_3;
                v23_0 = ",";
                v2_26 = v6_12;
                v26_0 = "";
                v22_0 = "---";
                v20 = v15_12;
                v6_7 = v48_7;
                v15_13 = v8_22;
                v8_20 = v7_16;
                v7_6 = v0_102;
                v0_97 = "有未读消息";
                break;
            case 11:
                v4_1 = v1_1.k;
                v5_1 = v1_1.j;
                v6_6 = v1_1.i;
                int v7_14 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.g);
                Object v8_19 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.f);
                v9_4 = ((StringBuilder) v1_1.e);
                v12_14 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v15_10 = ((String) v1_1.c);
                int v48_6 = v1_1.l;
                com.yunke.rpa.api.By v23_2 = ((String) v1_1.b);
                Object v0_96 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_24 = v8_19;
                v26_0 = "";
                v22_0 = "---";
                v8_20 = v7_14;
                v7_6 = v0_96;
                v0_97 = "有未读消息";
                v11_6 = v23_2;
                v23_0 = ",";
                v10_0 = v3_7;
                v3_2 = v48_6;
                break;
            case 12:
                int v22_5 = v0_21;
                Object v0_91 = v1_1.i;
                v4_7 = ((StringBuilder) v1_1.d);
                v5_5 = ((String) v1_1.c);
                int v6_11 = ((String) v1_1.b);
                v7_6 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_5);
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v10_0 = v3_7;
                v11_6 = v6_11;
                v6_6 = v0_91;
                v0_36 = v22_5;
                v22_0 = "---";
                break;
            case 13:
                int v22_4 = v0_21;
                v4_1 = v1_1.k;
                v5_1 = v1_1.j;
                v6_6 = v1_1.i;
                int v7_11 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.f);
                v8_2 = ((StringBuilder) v1_1.e);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_0 = ((String) v1_1.c);
                v15_0 = ((String) v1_1.b);
                int v48_5 = v1_1.l;
                Object v0_90 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_4);
                v7_6 = v0_90;
                v0_8 = v22_4;
                v22_0 = "---";
                v14_2 = v7_11;
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v10_0 = v3_7;
                v3_2 = v48_5;
                break;
            case 14:
                v4_1 = v1_1.k;
                v5_1 = v1_1.j;
                v6_6 = v1_1.i;
                v7_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.f);
                v8_2 = ((StringBuilder) v1_1.e);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_0 = ((String) v1_1.c);
                v15_0 = ((String) v1_1.b);
                int v48_4 = v1_1.l;
                v0_13 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v22_0 = "---";
                v10_0 = v3_7;
                v3_2 = v48_4;
                break;
            case 15:
                int v22_2 = v0_21;
                int v4_16 = v1_1.k;
                com.yunke.helper.script.Script v5_6 = v1_1.j;
                int v6_8 = v1_1.i;
                int v7_8 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.f);
                Object v8_14 = ((StringBuilder) v1_1.e);
                com.yunke.rpa.api.By v9_8 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                int v12_10 = ((String) v1_1.c);
                boolean v15_6 = ((String) v1_1.b);
                int v48_3 = v1_1.l;
                Object v0_85 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v22_2);
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v10_0 = v3_7;
                v13_3 = v7_8;
                v3_2 = v48_3;
                v7_1 = v1_1;
                v1_2 = v0_85;
                v0_14 = v22_2;
                v22_0 = "---";
                v2_12 = v4_16;
                v4_0 = v12_10;
                v11_4 = v5_6;
                v12_1 = v6_8;
                v5_0 = v15_6;
                v15_3 = v9_8;
                v14_0 = v8_14;
                break;
            case 16:
                int v4_4 = v1_1.k;
                com.yunke.helper.script.Script v5_4 = v1_1.j;
                int v6_5 = v1_1.i;
                int v7_4 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.f);
                Object v8_8 = ((StringBuilder) v1_1.e);
                com.yunke.rpa.api.By v9_6 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                int v12_5 = ((String) v1_1.c);
                v15_2 = ((String) v1_1.b);
                int v48_2 = v1_1.l;
                v0_6 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v23_0 = ",";
                v24_0 = "有未读消息";
                v2_9 = v12_5;
                v26_0 = "";
                v22_0 = "---";
                v10_0 = v3_7;
                v12_2 = v9_6;
                v9_3 = v8_8;
                v8_5 = v7_4;
                v7_2 = v6_5;
                v6_4 = v5_4;
                v5_3 = v4_4;
                v4_5 = v48_2;
                break;
            case 17:
                v4_5 = v1_1.l;
                v5_3 = v1_1.k;
                v6_4 = v1_1.j;
                v7_2 = v1_1.i;
                v8_5 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.f);
                v9_3 = ((StringBuilder) v1_1.e);
                v12_2 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                boolean v15_26 = ((String) v1_1.c);
                int v48_1 = ((String) v1_1.b);
                v0_6 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v22_0 = "---";
                v2_9 = v15_26;
                v15_2 = v48_1;
                v10_0 = v3_7;
                break;
            case 18:
                v4_1 = v1_1.k;
                v5_1 = v1_1.j;
                v7_2 = v1_1.i;
                v8_2 = ((StringBuilder) v1_1.e);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_0 = ((String) v1_1.c);
                v15_2 = ((String) v1_1.b);
                v6_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v22_0 = "---";
                v10_0 = v3_7;
                break;
            case 19:
                v18_2 = 0;
                v4_1 = v1_1.k;
                v5_1 = v1_1.j;
                v8_10 = v1_1.i;
                v9_4 = ((StringBuilder) v1_1.d);
                v12_0 = ((String) v1_1.c);
                v7_5 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v22_0 = "---";
                v10_0 = v3_7;
                break;
            case 20:
                v4_6 = v1_1.i;
                v8_11 = ((String) v1_1.c);
                com.yunke.rpa.api.By v9_13 = ((String) v1_1.b);
                v18_2 = 0;
                com.yunke.helper.script.Script v5_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v7_6 = v5_10;
                v6_7 = v9_13;
                v23_0 = ",";
                v24_0 = "有未读消息";
                v26_0 = "";
                v2_14 = "---";
                int v13 = 500;
                int v21 = 1;
                v10_0 = v3_7;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v10_0;
    }

    public static final synthetic Object i(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, int p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.O(p1, p2, p3, p4);
    }

    private final Object i0(String p7, kotlin.coroutines.Continuation p8)
    {
        long v0 = System.currentTimeMillis();
        if ((v0 - com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.o) > 1000) {
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.o = v0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object j(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.P(p1);
    }

    private final Object j0(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object k(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, int p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a p4, kotlin.coroutines.Continuation p5)
    {
        return p0.Q(p1, p2, p3, p4, p5);
    }

    private final Object k0(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.E0(p3, 0, 0, 2, 0));
    }

    public static final synthetic Object l(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.R(p1, p2, p3);
    }

    private final Object l0(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$p)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$p(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$p) p8);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$p) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$p) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h.isEmpty()) || (com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h.size() < com.yunke.helper.autoTask.AiTaskAutoUtil.a.h0())) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                Boolean v8_8 = new java.util.ArrayList();
                v8_8.addAll(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h);
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h.clear();
                this.K(v8_8);
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, v8_8, 0, 2, 0);
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.n = 1;
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(5000, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        Boolean v8_13 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.E1("message_reply_xhs");
        if (v8_13 != null) {
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.k = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_13);
    }

    public static final synthetic Object m(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.S(p1);
    }

    public static final synthetic Object n(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.T(p1);
    }

    public static final synthetic Object o(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.U(p1, p2);
    }

    public static final synthetic Object p(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.rpa.uni.UiObject p1, com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$a p2, int p3, kotlin.coroutines.Continuation p4)
    {
        return p0.X(p1, p2, p3, p4);
    }

    public static final synthetic Object q(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Y(p1, p2);
    }

    public static synthetic Object q0(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.TiktokSendActionModel p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.p0(p2, p3, p4, p5);
    }

    public static final synthetic Object r(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.b0(p1, p2);
    }

    private final Object r0(String p8, com.yunke.repository.db.table.AppInstanceModel p9, com.yunke.repository.model.TiktokSendActionModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$r v0_2;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$r)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$r(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$r) p11);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$r) p11).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$r) p11).g = (v1_2 - -2147483648);
            }
        }
        String v2_5;
        int v9_2;
        int v8_7;
        int v9_1;
        int v8_3;
        int v10_1;
        int v8_1;
        Object v11_1 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_1);
                v0_2.a = this;
                v0_2.b = p8;
                v0_2.c = p9;
                v0_2.d = p10;
                v0_2.g = 1;
                if (this.j0(v0_2) != v1_1) {
                    v2_5 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p8);
                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h.clear();
                    v0_2.a = v2_5;
                    v0_2.b = p9;
                    v0_2.c = p10;
                    v0_2.d = 0;
                    v0_2.g = 2;
                    v11_1 = v2_5.G(v0_2);
                    if (v11_1 != v1_1) {
                        v8_1 = p10;
                        v10_1 = v2_5;
                        if (!((Boolean) v11_1).booleanValue()) {
                            v0_2.a = v10_1;
                            v0_2.b = p9;
                            v0_2.c = v8_1;
                            v0_2.g = 3;
                            v11_1 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v0_2);
                            if (v11_1 != v1_1) {
                                if (((Boolean) v11_1).booleanValue()) {
                                    v0_2.a = v10_1;
                                    v0_2.b = p9;
                                    v0_2.c = v8_1;
                                    v0_2.g = 4;
                                    v11_1 = v10_1.G(v0_2);
                                    if (v11_1 != v1_1) {
                                        if (!((Boolean) v11_1).booleanValue()) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                            if (v8_1 != 0) {
                                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.j = v8_1;
                                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.i = v8_1;
                                                if (!android.text.TextUtils.isEmpty(v8_1.getId())) {
                                                    v0_2.a = v10_1;
                                                    v0_2.b = p9;
                                                    v0_2.c = 0;
                                                    v0_2.g = 6;
                                                    v11_1 = v10_1.G(v0_2);
                                                    if (v11_1 != v1_1) {
                                                        v8_7 = p9;
                                                        v9_2 = v10_1;
                                                        if (!((Boolean) v11_1).booleanValue()) {
                                                            v0_2.a = v9_2;
                                                            v0_2.b = v8_7;
                                                            v0_2.g = 7;
                                                            v11_1 = v9_2.v0(v0_2);
                                                            if (v11_1 != v1_1) {
                                                                if (((Boolean) v11_1).booleanValue()) {
                                                                    v0_2.a = v9_2;
                                                                    v0_2.b = v8_7;
                                                                    v0_2.g = 9;
                                                                    v11_1 = v9_2.G(v0_2);
                                                                    if (v11_1 != v1_1) {
                                                                        if (!((Boolean) v11_1).booleanValue()) {
                                                                            v0_2.a = 0;
                                                                            v0_2.b = 0;
                                                                            v0_2.g = 10;
                                                                            if (v9_2.f0(v8_7, v0_2) != v1_1) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v0_2.a = v9_2;
                                                                    v0_2.b = v8_7;
                                                                    v0_2.g = 8;
                                                                    v11_1 = v9_2.v0(v0_2);
                                                                    if (v11_1 != v1_1) {
                                                                        if (((Boolean) v11_1).booleanValue()) {
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                v0_2.a = v10_1;
                                                v0_2.b = p9;
                                                v0_2.c = 0;
                                                v0_2.g = 5;
                                                v11_1 = v10_1.P(v0_2);
                                                if (v11_1 != v1_1) {
                                                    v8_3 = p9;
                                                    v9_1 = v10_1;
                                                    p9 = v8_3;
                                                    v8_1 = ((com.yunke.repository.model.TiktokSendActionModel) v11_1);
                                                    v10_1 = v9_1;
                                                } else {
                                                }
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                p10 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.d);
                p9 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                p8 = ((String) v0_2.b);
                v2_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 2:
                v8_1 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                p9 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 3:
                v8_1 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                p9 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 4:
                v8_1 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                p9 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 5:
                v8_3 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v9_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 6:
                v8_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v9_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 7:
                v8_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v9_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 8:
                v8_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v9_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 9:
                v8_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v9_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v11_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object s(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.e0(p1);
    }

    static synthetic Object s0(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.TiktokSendActionModel p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.r0(p2, p3, p4, p5);
    }

    public static final synthetic Object t(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f0(p1, p2);
    }

    private final Object t0(String p18, com.yunke.repository.db.table.AppInstanceModel p19, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p20, kotlin.coroutines.Continuation p21)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$s v3_1;
        Object v1_0 = p18;
        if (!(p21 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$s)) {
            v3_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$s(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$s) p21);
            Object v4_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$s) p21).h;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$s) p21).h = (v4_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v14_0;
        Object v5_0;
        boolean v13_3;
        Object v1_20;
        Object v5_10;
        Object v1_2;
        Object v2_17;
        Object v5_6;
        boolean v13_0;
        Object v1_8;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v6_1;
        Object v2_1 = v3_1.f;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage v6_0 = 3;
        switch (v3_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                v3_1.a = this;
                v3_1.b = p18;
                v2_17 = p20;
                v3_1.c = p20;
                v3_1.h = 1;
                v5_10 = this.Y(p18, v3_1);
                if (v5_10 != v4_1) {
                    v13_3 = this;
                    if (!((Boolean) v5_10).booleanValue()) {
                        v3_1.a = v13_3;
                        v3_1.b = v1_0;
                        v3_1.c = v2_17;
                        v3_1.h = 3;
                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a.y0(1, v3_1) != v4_1) {
                            v5_6 = v1_0;
                            v1_20 = v2_17;
                            v3_1.a = v13_3;
                            v3_1.b = v5_6;
                            v3_1.c = v1_20;
                            v3_1.h = 4;
                            v2_1 = v13_3.U(v5_6, v3_1);
                            if (v2_1 != v4_1) {
                                v14_0 = v13_3;
                                v13_0 = v5_6;
                                v5_0 = v1_20;
                                v1_2 = ((String) v2_1);
                                v3_1.a = v14_0;
                                v3_1.b = v13_0;
                                v3_1.c = v5_0;
                                v3_1.d = v1_2;
                                v3_1.h = 5;
                                v2_1 = v14_0.J(v13_0, v3_1);
                                if (v2_1 != v4_1) {
                                    Object v2_4 = ((Number) v2_1).intValue();
                                    if ((v2_4 != null) || (!kotlin.text.StringsKt.contains$default(v13_0, "有未读消息", 0, 2, 0))) {
                                        v6_0 = v2_4;
                                    }
                                    v5_0.setThirdFriendNickName(v1_2);
                                    if (android.text.TextUtils.isEmpty(v5_0.getThirdFriendNickName())) {
                                        v3_1.a = 0;
                                        v3_1.b = 0;
                                        v3_1.c = 0;
                                        v3_1.d = 0;
                                        v3_1.h = 9;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        } else {
                                            return v4_1;
                                        }
                                    } else {
                                        Object v1_6 = com.yunke.helper.script.Script.a.n();
                                        Object v2_5 = v5_0.getThirdFriendNickName();
                                        StringBuilder v9_2 = new StringBuilder();
                                        v9_2.append("进入消息列表---historyModel.thirdFriendNickName---");
                                        v9_2.append(v2_5);
                                        com.yunke.util.j.a(v1_6, v9_2.toString());
                                        Object v1_7 = v5_0.getThirdFriendNickName();
                                        v3_1.a = v14_0;
                                        v3_1.b = v5_0;
                                        v3_1.c = 0;
                                        v3_1.d = 0;
                                        v3_1.e = v6_0;
                                        v3_1.h = 6;
                                        v2_1 = v14_0.R(v5_0, v1_7, v3_1);
                                        if (v2_1 != v4_1) {
                                            v1_8 = v6_0;
                                            v6_1 = v14_0;
                                            if (!((Boolean) v2_1).booleanValue()) {
                                            } else {
                                                v3_1.a = v6_1;
                                                v3_1.b = v5_0;
                                                v3_1.e = v1_8;
                                                v3_1.h = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(500, v3_1) != v4_1) {
                                                    v3_1.a = 0;
                                                    v3_1.b = 0;
                                                    v3_1.h = 8;
                                                    v2_1 = v6_1.O("", v1_8, v5_0, v3_1);
                                                    if (v2_1 != v4_1) {
                                                        ((Boolean) v2_1).getClass();
                                                    } else {
                                                        return v4_1;
                                                    }
                                                } else {
                                                    return v4_1;
                                                }
                                            }
                                        } else {
                                            return v4_1;
                                        }
                                    }
                                } else {
                                    return v4_1;
                                }
                            } else {
                                return v4_1;
                            }
                        } else {
                            return v4_1;
                        }
                    } else {
                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        v3_1.a = 0;
                        v3_1.b = 0;
                        v3_1.c = 0;
                        v3_1.h = 2;
                        if (kotlinx.coroutines.DelayKt.delay(500, v3_1) != v4_1) {
                        } else {
                            return v4_1;
                        }
                    }
                } else {
                    return v4_1;
                }
            case 1:
                Object v1_23 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v3_1.c);
                Object v5_9 = ((String) v3_1.b);
                v13_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_17 = v1_23;
                v1_0 = v5_9;
                v5_10 = v2_1;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 3:
                v1_20 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v3_1.c);
                v5_6 = ((String) v3_1.b);
                v13_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 4:
                v1_20 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v3_1.c);
                v5_6 = ((String) v3_1.b);
                v13_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 5:
                v1_2 = ((String) v3_1.d);
                v5_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v3_1.c);
                v13_0 = ((String) v3_1.b);
                v14_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 6:
                v1_8 = v3_1.e;
                v5_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v3_1.b);
                v6_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 7:
                v1_8 = v3_1.e;
                v5_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v3_1.b);
                v6_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final synthetic Object u(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h0(p1, p2);
    }

    static synthetic Object u0(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.t0(p1, p2, p3, p4);
    }

    public static final synthetic Object v(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i0(p1, p2);
    }

    private final Object v0(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$t)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$t(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$t) p12);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$t) p12).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$t) p12).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$t v4 = v0_3;
        Boolean v12_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
            Boolean v12_9 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1);
            v4.c = 1;
            v12_1 = v12_9.l0(1000, v4);
            if (v12_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_7 != null) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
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
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object w(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    private final void w0(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p4)
    {
        java.util.List v0_4 = (10 - p4.getUnreads().size());
        if (v0_4 > null) {
            if (p4.getChatRecords().size() > v0_4) {
                p4.setChatRecords(kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.drop(p4.getChatRecords(), (p4.getChatRecords().size() - v0_4))));
            }
            return;
        } else {
            p4.getChatRecords().clear();
            return;
        }
    }

    public static final synthetic Object x(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.k0(p1, p2);
    }

    public static final synthetic Object y(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    public static final synthetic Object z(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokSendActionModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.r0(p1, p2, p3, p4);
    }

    public final boolean V()
    {
        return com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.n;
    }

    public final com.yunke.repository.model.TiktokSendActionModel W()
    {
        return com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.i;
    }

    public final boolean Z()
    {
        return com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p;
    }

    public final boolean c0()
    {
        return com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.k;
    }

    public final boolean d0()
    {
        return com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.s;
    }

    public final void m0(boolean p1)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p = p1;
        return;
    }

    public final void n0(boolean p1)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.k = p1;
        return;
    }

    public final void o0(boolean p1)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.s = p1;
        return;
    }

    public final Object p0(String p10, com.yunke.repository.db.table.AppInstanceModel p11, com.yunke.repository.model.TiktokSendActionModel p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$q v0_2;
        if (!(p13 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$q)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$q(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$q) p13);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$q) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage$q) p13).f = (v1_2 - -2147483648);
            }
        }
        boolean v10_4;
        boolean v10_2;
        String v13_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.k = 0;
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.s = 0;
            com.yunke.helper.script.xhs.XhsPrivateMsgHistoryCacheUtil.a.f();
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.n = 0;
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.i = 0;
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.q = 1;
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.p = 0;
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.r = 0;
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.t = 0;
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.o = 0;
            String v13_6 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p10, com.yunke.common.net.entity.TaskEntity));
            if (v13_6 != null) {
                String v2_2 = v13_6.getTaskType();
                String v7_1 = "";
                if (v2_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "it.taskType ?: \"\"");
                } else {
                    v2_2 = "";
                }
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.l = v2_2;
                String v13_7 = v13_6.getTaskKey();
                if (v13_7 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_7, "it.taskKey ?: \"\"");
                    v7_1 = v13_7;
                }
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.m = v7_1;
            }
            v0_2.a = this;
            v0_2.b = p11;
            v0_2.f = 1;
            v13_1 = this.r0(p10, p11, p12, v0_2);
            if (v13_1 != v1_1) {
                v10_4 = this;
                boolean v12_1 = ((Boolean) v13_1).booleanValue();
                if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h.isEmpty()) {
                    v10_4.K(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h);
                    com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.h, 0, 2, 0);
                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.n = 1;
                }
                com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.k, "xhs", p11);
                v0_2.a = 0;
                v0_2.b = 0;
                v0_2.c = v12_1;
                v0_2.f = 2;
                if (com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v0_2) != v1_1) {
                    v10_2 = v12_1;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                p11 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_2 = v0_2.c;
                    kotlin.ResultKt.throwOnFailure(v13_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_2);
    }
}
