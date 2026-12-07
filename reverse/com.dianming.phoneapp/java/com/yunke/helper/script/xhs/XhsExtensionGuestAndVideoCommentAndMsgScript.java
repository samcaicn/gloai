package com.yunke.helper.script.xhs;
public final class XhsExtensionGuestAndVideoCommentAndMsgScript {
    public static final com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript a = None;
    private static final String b = "XhsCombinedScript";
    private static final long c = 30000;
    private static final long d = 2000;
    private static final int e = 3;
    private static final java.util.List f;
    private static long g;
    private static long h;
    private static boolean i;
    private static int j;
    private static int k;
    private static int l;
    private static int m;
    private static boolean n;
    private static int o;
    private static com.yunke.repository.model.TiktokSendActionModel p;
    private static com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig q;
    private static String r;
    private static volatile String s;
    private static String t;
    public static final int u;

    static XhsExtensionGuestAndVideoCommentAndMsgScript()
    {
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.a = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript();
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.f = kotlin.collections.CollectionsKt.listOf("message_reply_xhs");
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.r = "";
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.t = "";
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.u = 8;
        return;
    }

    private XhsExtensionGuestAndVideoCommentAndMsgScript()
    {
        return;
    }

    private final void A(boolean p6, boolean p7)
    {
        if (!p7) {
            String v0_1 = new StringBuilder();
            String v2_4 = new StringBuilder();
            v2_4.append("本次执行，关注 ");
            v2_4.append(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.k);
            v2_4.append(" 人，");
            v0_1.append(v2_4.toString());
            if (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.i) {
                v0_1.append("\n（自动任务到时间中断）");
            }
            String v1_3 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.a;
            if (v1_3.t()) {
                v0_1.append("\n（时间到上限）");
            }
            if (v1_3.q()) {
                v0_1.append("\n（评论数到上限）");
            }
            String v0_2 = v0_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "StringBuilder().apply(builderAction).toString()");
            com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), v0_2, 0, "", -1);
        }
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.r)) {
            this.x(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.r, p6, p7);
        }
        this.w();
        return;
    }

    private final Object B(com.yunke.repository.db.table.AppInstanceModel p10, int p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.repository.model.TiktokSendActionModel v0_3;
        if (!(p12 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$f)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$f(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$f) p12);
            int v1_3 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$f) p12).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$f) p12).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$f v6 = v0_3;
        Object[] v12_1 = v6.a;
        com.yunke.repository.model.TiktokSendActionModel v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = v6.c;
        Boolean v8 = 0;
        try {
            if (v1_1 == 0) {
                kotlin.ResultKt.throwOnFailure(v12_1);
                int v2_1 = this.n();
                if (v2_1 != 0) {
                    int v1_2 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a;
                    v1_2.o2(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.t);
                    v6.c = 1;
                    v12_1 = v1_2.c2(v2_1, p11, com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.k, p10, v6);
                    if (v12_1 != v0_1) {
                        Boolean v10_5 = ((Boolean) v12_1).booleanValue();
                        if (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p == null) {
                            String v11_4 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.p1();
                            if (v11_4 != null) {
                                com.yunke.repository.model.TiktokSendActionModel v0_5 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                                v0_5.setId(v11_4.getThirdUserId());
                                v0_5.setName(v11_4.getNickName());
                                com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p = v0_5;
                            }
                        }
                        if ((v10_5 == null) && (com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.q1())) {
                            Object[] v12_5 = new Object[0];
                            com.blankj.utilcode.util.ToastUtils.S("没有点数了", v12_5);
                        }
                        v8 = v10_5;
                    } else {
                        return v0_1;
                    }
                } else {
                    com.yunke.util.j.c("XhsCombinedScript", "拓客配置为空，跳过");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                }
            }
        } catch (com.yunke.repository.model.TiktokSendActionModel v0_6) {
            Boolean v10_7 = v0_6.getMessage();
            String v11_10 = new StringBuilder();
            v11_10.append("拓客阶段异常：");
            v11_10.append(v10_7);
            com.yunke.util.j.c("XhsCombinedScript", v11_10.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
    }

    static synthetic Object C(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            int v2_1 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
            if (v2_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                v2_1 = 0;
            }
            p2 = v2_1.m();
        }
        return p0.B(p1, p2, p3);
    }

    private final Object D(com.yunke.repository.db.table.AppInstanceModel p21, kotlin.coroutines.Continuation p22)
    {
        StringBuilder v1_2;
        String v2_0;
        if (!(p22 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$g)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$g(this, p22);
        } else {
            v1_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$g) p22);
            String v2_35 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$g) p22).i;
            if ((v2_35 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$g) p22).i = (v2_35 - -2147483648);
                v2_0 = this;
            }
        }
        StringBuilder v7_3;
        boolean v8_0;
        com.yunke.helper.utils.WindowConsoleLogUtils v15_3;
        boolean v8_2;
        com.yunke.helper.utils.WindowConsoleLogUtils v15_5;
        String v12_7;
        boolean v8_3;
        int v4_0;
        int v16_0;
        int v4_2;
        int v10_0;
        StringBuilder v17_0;
        int v4_3;
        int v10_1;
        String v0_1;
        int v10_2;
        StringBuilder v1_1;
        StringBuilder v7_0;
        StringBuilder v7_2;
        String v0_9;
        String v0_2 = v1_2.g;
        StringBuilder v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v1_2.i;
        String v11_1 = "config";
        int v14_0 = 1;
        if (v4_1 == 0) {
            v16_0 = 0;
            kotlin.ResultKt.throwOnFailure(v0_2);
            String v0_13 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                v0_13 = 0;
            }
            String v0_18 = v0_13.q();
            int v4_4 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
            if (v4_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                v4_4 = 0;
            }
            StringBuilder v7_4;
            int v4_6 = v4_4.o();
            if ((v0_18 != null) || (v4_6 != 0)) {
                v7_4 = 0;
            } else {
                v7_4 = 1;
            }
            if (v7_4 != null) {
                com.yunke.util.j.a("XhsCombinedScript", "视频评论/私信聚合均关闭，进入纯拓客模式（不按 guestHitPerRound 切出）");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("视频评论/私信均关闭，仅执行拓客");
            }
            v10_0 = v2_0;
            v8_0 = v7_4;
            v7_0 = v4_6;
            v4_0 = v1_2;
            v1_1 = v0_18;
            v0_1 = p21;
            if (!v10_0.s()) {
                if (!v10_0.p()) {
                    if (!v10_0.t()) {
                        if (!v10_0.q()) {
                            if (!v10_0.r()) {
                                String v12_6;
                                if (!v8_0) {
                                    String v12_5 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
                                    if (v12_5 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v11_1);
                                        v12_5 = 0;
                                    }
                                    v12_6 = v12_5.m();
                                } else {
                                    v12_6 = 2147483647;
                                }
                                String v2_6;
                                com.yunke.helper.utils.WindowConsoleLogUtils v15_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                if (!v8_0) {
                                    StringBuilder v17_1 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
                                    if (v17_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v11_1);
                                        v17_1 = 0;
                                    }
                                    int v14_1 = v17_1.m();
                                    String v2_5 = new StringBuilder();
                                    v17_0 = v11_1;
                                    v2_5.append("（浏览");
                                    v2_5.append(v14_1);
                                    v2_5.append("条切出）");
                                    v2_6 = v2_5.toString();
                                } else {
                                    v2_6 = "（纯拓客模式）";
                                    v17_0 = v11_1;
                                }
                                String v11_5 = new StringBuilder();
                                v11_5.append(">>> 阶段一：拓客");
                                v11_5.append(v2_6);
                                v15_1.f(v11_5.toString());
                                v4_0.a = v10_0;
                                v4_0.b = v0_1;
                                v4_0.c = v1_1;
                                v4_0.d = v7_0;
                                v4_0.e = v8_0;
                                v4_0.i = 1;
                                String v2_9 = v10_0.B(v0_1, v12_6, v4_0);
                                if (v2_9 != v3_0) {
                                    v12_7 = v10_0;
                                    v10_1 = v0_1;
                                    v0_2 = v2_9;
                                    if (((Boolean) v0_2).booleanValue()) {
                                        String v0_5 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a;
                                        String v2_10 = v0_5.u1();
                                        String v11_7 = (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.k + v2_10);
                                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.k = v11_7;
                                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.j = (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.j + v2_10);
                                        int v14_6 = new StringBuilder();
                                        v14_6.append("本轮拓客命中");
                                        v14_6.append(v2_10);
                                        v14_6.append("，累计命中");
                                        v14_6.append(v11_7);
                                        com.yunke.util.j.a("XhsCombinedScript", v14_6.toString());
                                        if (!v12_7.s()) {
                                            if (!v12_7.p()) {
                                                if ((!v12_7.t()) && ((!v12_7.q()) && (!v12_7.r()))) {
                                                    if (v0_5.m1() < 100) {
                                                        if (!v8_0) {
                                                            if (v7_0 == null) {
                                                                com.yunke.util.j.a("XhsCombinedScript", "私信聚合未开启（replyPrivateEnabled=0），跳过阶段二");
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信聚合未开启，跳过");
                                                                v15_3 = v7_0;
                                                                v7_2 = v10_1;
                                                                v0_9 = 0;
                                                                v10_2 = v1_1;
                                                                v1_2 = v4_0;
                                                                v4_2 = v8_0;
                                                                v8_3 = v12_7;
                                                                if (!v8_3.s()) {
                                                                    v16_0 = 0;
                                                                    if (!v8_3.p()) {
                                                                        if ((!v8_3.t()) && ((!v8_3.q()) && (!v8_3.r()))) {
                                                                            if (v10_2 == 0) {
                                                                                com.yunke.util.j.a("XhsCombinedScript", "视频评论未开启（replyCommentEnabled=0），跳过阶段三");
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("视频评论未开启，跳过");
                                                                                v4_0 = v1_2;
                                                                                v1_1 = v10_2;
                                                                                v10_0 = v8_3;
                                                                                v8_0 = v4_2;
                                                                                String v2_1 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a;
                                                                                if (!v2_1.s1()) {
                                                                                    if (!v2_1.r1()) {
                                                                                        v0_1 = v7_2;
                                                                                        v7_0 = v15_3;
                                                                                        v11_1 = v17_0;
                                                                                        v14_0 = 1;
                                                                                    } else {
                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论浏览数已达任务上限，结束组合任务");
                                                                                        com.yunke.util.j.a("XhsCombinedScript", "stageIsCommentLookClosed=true，评论浏览数达 followMax 上限，本轮后续阶段已处理完，终止主循环");
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("拓客列表已到底，结束组合任务");
                                                                                    com.yunke.util.j.a("XhsCombinedScript", "拓客列表已到底，结束组合任务");
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                }
                                                                            } else {
                                                                                String v12_8;
                                                                                String v11_19 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                if (v0_9 == null) {
                                                                                    v12_8 = "";
                                                                                } else {
                                                                                    v12_8 = "（仅处理回复）";
                                                                                }
                                                                                String v2_28;
                                                                                int v14_8 = new StringBuilder();
                                                                                v14_8.append(">>> 阶段三：视频评论互动");
                                                                                v14_8.append(v12_8);
                                                                                v11_19.f(v14_8.toString());
                                                                                if (v0_9 == null) {
                                                                                    v2_28 = 0;
                                                                                } else {
                                                                                    v2_28 = 1;
                                                                                }
                                                                                v1_2.a = v8_3;
                                                                                v1_2.b = v7_2;
                                                                                v1_2.c = v10_2;
                                                                                v1_2.d = v15_3;
                                                                                v1_2.e = v4_2;
                                                                                v1_2.i = 3;
                                                                                if (v8_3.G(v7_2, v2_28, v1_2) == v3_0) {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                        }
                                                                    } else {
                                                                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.i = 1;
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                String v0_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                String v2_20 = new StringBuilder();
                                                                v2_20.append(">>> 阶段二：私信聚合");
                                                                v2_20.append("");
                                                                v0_11.f(v2_20.toString());
                                                                v4_0.a = v12_7;
                                                                v4_0.b = v10_1;
                                                                v4_0.c = v1_1;
                                                                v4_0.d = v7_0;
                                                                v4_0.e = v8_0;
                                                                String v0_12 = v16_0;
                                                                v4_0.f = v0_12;
                                                                v4_0.i = 2;
                                                                if (v12_7.E(v10_1, v0_12, v4_0) != v3_0) {
                                                                    v8_2 = v7_0;
                                                                    v7_3 = v8_0;
                                                                    v15_5 = v10_1;
                                                                    v10_2 = v1_1;
                                                                    v1_2 = v4_0;
                                                                    v4_3 = 0;
                                                                    v0_9 = v4_3;
                                                                    v4_2 = v7_3;
                                                                    v7_2 = v15_5;
                                                                    v15_3 = v8_2;
                                                                }
                                                            }
                                                        } else {
                                                            if (!v0_5.s1()) {
                                                                if (!v0_5.r1()) {
                                                                    v0_1 = v10_1;
                                                                    v10_0 = v12_7;
                                                                    v11_1 = v17_0;
                                                                    v14_0 = 1;
                                                                } else {
                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论浏览数已达任务上限，结束组合任务");
                                                                    com.yunke.util.j.a("XhsCombinedScript", "stageIsCommentLookClosed=true，评论浏览数达 followMax 上限（纯拓客模式），终止主循环");
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                }
                                                            } else {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("拓客列表已到底，结束组合任务");
                                                                com.yunke.util.j.a("XhsCombinedScript", "拓客列表已到底，结束组合任务");
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            }
                                                        }
                                                    } else {
                                                        StringBuilder v1_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                        String v2_31 = v0_5.m1();
                                                        StringBuilder v3_2 = new StringBuilder();
                                                        v3_2.append("连续");
                                                        v3_2.append(v2_31);
                                                        v3_2.append("轮页面异常切出，结束组合任务");
                                                        v1_5.f(v3_2.toString());
                                                        String v0_27 = v0_5.m1();
                                                        StringBuilder v1_7 = new StringBuilder();
                                                        v1_7.append("stageBackToHomeRounds=");
                                                        v1_7.append(v0_27);
                                                        v1_7.append(" 达兜底阈值，疑似风控/搜索持续失败/列表持续找不到，终止主循环避免死循环");
                                                        com.yunke.util.j.a("XhsCombinedScript", v1_7.toString());
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                }
                                            } else {
                                                com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.i = 1;
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_0);
                                        }
                                    } else {
                                        com.yunke.util.j.a("XhsCombinedScript", "拓客阶段异常，终止主循环");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_0);
                                    }
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("拓客命中数到上限，正常结束");
                                com.yunke.util.j.a("XhsCombinedScript", "拓客命中数到上限，正常结束");
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论处理数到上限，正常结束");
                            com.yunke.util.j.a("XhsCombinedScript", "评论处理数到上限，正常结束");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("任务时间到上限，正常结束");
                        com.yunke.util.j.a("XhsCombinedScript", "任务时间到上限，正常结束");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
                    }
                } else {
                    com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.i = v14_0;
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("自动任务到时间中断，正常结束");
                    com.yunke.util.j.a("XhsCombinedScript", "自动任务到时间中断，正常结束");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
                }
            } else {
                com.yunke.util.j.a("XhsCombinedScript", "外部中断，终止主循环");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_0);
            }
        } else {
            if (v4_1 == 1) {
                v16_0 = 0;
                int v4_7 = v1_2.e;
                v7_0 = v1_2.d;
                boolean v8_7 = v1_2.c;
                v10_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v12_7 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v4_0 = v1_2;
                v1_1 = v8_7;
                v8_0 = v4_7;
                v17_0 = "config";
            } else {
                if (v4_1 == 2) {
                    v4_3 = v1_2.f;
                    v7_3 = v1_2.e;
                    v8_2 = v1_2.d;
                    v10_2 = v1_2.c;
                    v15_5 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                    v12_7 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v1_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v17_0 = "config";
                } else {
                    if (v4_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_2 = v1_2.e;
                        v15_3 = v1_2.d;
                        v10_2 = v1_2.c;
                        v7_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                        v8_3 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v1_2.a);
                        kotlin.ResultKt.throwOnFailure(v0_2);
                        v17_0 = "config";
                        v16_0 = 0;
                    }
                }
            }
        }
        return v3_0;
    }

    private final Object E(com.yunke.repository.db.table.AppInstanceModel p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v4_1;
        com.yunke.repository.db.table.AggregateChatModel v2_0 = p18;
        if (!(p20 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$h)) {
            v4_1 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$h(this, p20);
        } else {
            v4_1 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$h) p20);
            Object v5_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$h) p20).f;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$h) p20).f = (v5_2 - -2147483648);
            }
        }
        String v14_2;
        int v6_2;
        String v8_1;
        Object v0_6;
        com.yunke.repository.db.table.AggregateChatModel v2_5;
        Object v0_1;
        int v6_0;
        com.yunke.repository.db.table.AggregateChatModel v9_4;
        Object v0_7 = v4_1.d;
        Object v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_4 = v4_1.f;
        try {
            if (v6_4 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_7);
                Object v0_39 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
                if (v0_39 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                    v0_39 = 0;
                }
                if (!android.text.TextUtils.isEmpty(v0_39.p())) {
                    if (p19) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("本轮拓客未命中，跳过私信获取，仅处理回复");
                        com.yunke.util.j.a("XhsCombinedScript", "skipGet=true，跳过私信获取，仅轮询并处理已下发回复");
                        v6_0 = this;
                        v0_1 = 0;
                        if (!v6_0.s()) {
                            if ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.n) || (v6_0.y() != null)) {
                                if (v0_1 == null) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("本轮未提交新数据，直接查询回复不再等待");
                                    com.yunke.util.j.a("XhsCombinedScript", "本轮未提交数据，直接查 DB 不再轮询");
                                    if (v6_0.y() == null) {
                                        v0_6 = 0;
                                        if (v0_6 != null) {
                                            v8_1 = v6_0;
                                            v9_4 = 0;
                                            v6_2 = v2_0;
                                            if (!v8_1.s()) {
                                                Object v0_27 = v8_1.y();
                                                if (v0_27 != null) {
                                                    String v14_0 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
                                                    if (v14_0 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                                                        v14_0 = 0;
                                                    }
                                                    String v14_1 = v14_0.p();
                                                    v4_1.a = v8_1;
                                                    v4_1.b = v6_2;
                                                    v4_1.c = v9_4;
                                                    v4_1.f = 3;
                                                    v0_7 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.a.O(v14_1, v0_27, v6_2, v4_1);
                                                    if (v0_7 != v5_1) {
                                                        v2_5 = v9_4;
                                                        while (((Boolean) v0_7).booleanValue()) {
                                                            v9_4 = (v2_5 + 1);
                                                            com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.m = (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.m + 1);
                                                            com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.j = (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.j + 1);
                                                        }
                                                        v9_4 = v2_5;
                                                        Object v0_30 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                        com.yunke.repository.db.table.AggregateChatModel v2_8 = new StringBuilder();
                                                        v2_8.append("私信发送完成，本阶段发送");
                                                        v2_8.append(v9_4);
                                                        v2_8.append(" 条");
                                                        v0_30.f(v2_8.toString());
                                                        Object v0_32 = new StringBuilder();
                                                        v0_32.append("私信阶段发送 ");
                                                        v0_32.append(v9_4);
                                                        v0_32.append(" 条");
                                                        com.yunke.util.j.a("XhsCombinedScript", v0_32.toString());
                                                    } else {
                                                        return v5_1;
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信无新消息，进入下一轮拓客");
                                            com.yunke.util.j.a("XhsCombinedScript", "私信无新消息");
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        v0_6 = 1;
                                    }
                                } else {
                                    v4_1.a = v6_0;
                                    v4_1.b = v2_0;
                                    v4_1.f = 2;
                                    v0_7 = v6_0.u(v4_1);
                                    if (v0_7 != v5_1) {
                                        v0_6 = ((Boolean) v0_7).booleanValue();
                                    }
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信从未提交过数据，跳过等待回复");
                                com.yunke.util.j.a("XhsCombinedScript", "私信从未提交过数据，跳过 30s 轮询");
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        int v6_6 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
                        if (v6_6 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                            v6_6 = 0;
                        }
                        int v6_8 = v6_6.p();
                        v4_1.a = this;
                        v4_1.b = p18;
                        v4_1.c = 0;
                        v4_1.f = 1;
                        if (com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.a.p0(v6_8, p18, com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p, v4_1) != v5_1) {
                            v14_2 = this;
                            Object v0_50 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.a;
                            int v6_7 = v0_50.V();
                            if (v6_7 != 0) {
                                com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.n = 1;
                            }
                            if (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p != null) {
                                v0_1 = v6_7;
                                v6_0 = v14_2;
                            } else {
                                Object v0_51 = v0_50.W();
                                if (v0_51 == null) {
                                } else {
                                    com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p = v0_51;
                                }
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a("XhsCombinedScript", "私信获取配置为空，跳过");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v6_4 == 1) {
                    com.yunke.repository.db.table.AggregateChatModel v2_13 = v4_1.c;
                    int v6_10 = ((com.yunke.repository.db.table.AppInstanceModel) v4_1.b);
                    v14_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v4_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        int v6_11 = v2_13;
                        v2_0 = v6_10;
                    } catch (Object v0_46) {
                        v6_7 = v2_0;
                        v2_0 = v6_11;
                        Object v0_52 = v0_46.getMessage();
                        com.yunke.repository.model.TiktokSendActionModel v15_1 = new StringBuilder();
                        v15_1.append("私信获取异常：");
                        v15_1.append(v0_52);
                        com.yunke.util.j.c("XhsCombinedScript", v15_1.toString());
                    }
                } else {
                    if (v6_4 == 2) {
                        v2_0 = ((com.yunke.repository.db.table.AppInstanceModel) v4_1.b);
                        v6_0 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v4_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_7);
                    } else {
                        if (v6_4 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_5 = v4_1.c;
                            v6_2 = ((com.yunke.repository.db.table.AppInstanceModel) v4_1.b);
                            v8_1 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v4_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_7);
                        }
                    }
                }
            }
        } catch (Object v0_35) {
            Object v0_36 = v0_35.getMessage();
            com.yunke.repository.db.table.AggregateChatModel v2_12 = new StringBuilder();
            v2_12.append("私信发送异常：");
            v2_12.append(v0_36);
            com.yunke.util.j.c("XhsCombinedScript", v2_12.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object F(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.E(p1, p2, p3);
    }

    private final Object G(com.yunke.repository.db.table.AppInstanceModel p13, boolean p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$i v0_2;
        if (!(p15 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$i)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$i(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$i) p15);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$i) p15).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$i) p15).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_2;
        String v2_8;
        String v14_1;
        com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_5 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_4 = v0_2.f;
        int v3_0 = 0;
        try {
            if (v2_4 == null) {
                kotlin.ResultKt.throwOnFailure(v15_5);
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_13 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
                if (v15_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                    v15_13 = 0;
                }
                if (!android.text.TextUtils.isEmpty(v15_13.r())) {
                    if (p14 != null) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("本轮拓客未命中，跳过视频评论获取，仅处理回复");
                        com.yunke.util.j.a("XhsCombinedScript", "skipGet=true，跳过视频评论获取，仅轮询并处理已下发回复");
                        v14_1 = this;
                        v15_2 = 0;
                        if (!v14_1.s()) {
                            if ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.n) || (v14_1.z() != null)) {
                                if (v15_2 == null) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("本轮未提交新数据，直接查询回复不再等待");
                                    com.yunke.util.j.a("XhsCombinedScript", "本轮未提交数据，直接查 DB 不再轮询");
                                    if (v14_1.z() == null) {
                                        if (v3_0 != 0) {
                                            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_9 = v14_1.z();
                                            if (v15_9 != null) {
                                                String v2_5 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a;
                                                v2_5.S0(4);
                                                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_10 = com.blankj.utilcode.util.k0.v(v15_9);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_10, "toJson(model)");
                                                v0_2.a = v14_1;
                                                v0_2.b = 0;
                                                v0_2.f = 3;
                                                v15_5 = v2_5.W0(v15_10, p13, com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p, v0_2);
                                                if (v15_5 != v1_1) {
                                                    com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_11 = ((String) v15_5);
                                                    if (v15_11.length() != 0) {
                                                        kotlin.Unit v13_17 = new StringBuilder();
                                                        v13_17.append("视频评论发送失败：");
                                                        v13_17.append(v15_11);
                                                        com.yunke.util.j.c("XhsCombinedScript", v13_17.toString());
                                                    } else {
                                                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.l = (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.l + 1);
                                                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.j = (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.j + 1);
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("视频评论发送成功");
                                                    }
                                                } else {
                                                    return v1_1;
                                                }
                                            } else {
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("视频评论无新消息，进入下一阶段");
                                            com.yunke.util.j.a("XhsCombinedScript", "视频评论无新消息");
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        v3_0 = 1;
                                    }
                                } else {
                                    v0_2.a = v14_1;
                                    v0_2.b = p13;
                                    v0_2.f = 2;
                                    v15_5 = v14_1.v(v0_2);
                                    if (v15_5 != v1_1) {
                                        v3_0 = ((Boolean) v15_5).booleanValue();
                                    }
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("视频评论从未提交过数据，跳过等待回复");
                                com.yunke.util.j.a("XhsCombinedScript", "视频评论从未提交过数据，跳过 30s 轮询");
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_17 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
                        if (v15_17 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                            v15_17 = 0;
                        }
                        com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_19 = v15_17.r();
                        v0_2.a = this;
                        v0_2.b = p13;
                        v0_2.c = 0;
                        v0_2.f = 1;
                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.a.p0(v15_19, p13, com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p, v0_2) != v1_1) {
                            v2_8 = this;
                            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_20 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.a;
                            String v14_14 = v15_20.O();
                            if (v14_14 != null) {
                                com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.n = 1;
                            }
                            if (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p != null) {
                                v15_2 = v14_14;
                                v14_1 = v2_8;
                            } else {
                                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_21 = v15_20.P();
                                if (v15_21 == null) {
                                } else {
                                    com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p = v15_21;
                                }
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a("XhsCombinedScript", "视频评论获取配置为空，跳过");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v2_4 == 1) {
                    kotlin.Unit v13_31 = v0_2.c;
                    String v14_17 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                    v2_8 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v0_2.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v15_5);
                        String v14_18 = v13_31;
                        p13 = v14_17;
                    } catch (com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_18) {
                        v14_14 = p13;
                        p13 = v14_18;
                        com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v15_22 = v15_18.getMessage();
                        com.yunke.repository.model.TiktokSendActionModel v9_2 = new StringBuilder();
                        v9_2.append("视频评论获取异常：");
                        v9_2.append(v15_22);
                        com.yunke.util.j.c("XhsCombinedScript", v9_2.toString());
                    }
                } else {
                    if (v2_4 == 2) {
                        p13 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                        v14_1 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v15_5);
                    } else {
                        if (v2_4 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v15_5);
                        }
                    }
                }
            }
        } catch (kotlin.Unit v13_25) {
            kotlin.Unit v13_26 = v13_25.getMessage();
            String v14_9 = new StringBuilder();
            v14_9.append("视频评论发送异常：");
            v14_9.append(v13_26);
            com.yunke.util.j.c("XhsCombinedScript", v14_9.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object H(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.G(p1, p2, p3);
    }

    public static synthetic Object J(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p7, com.yunke.common.net.entity.TaskEntity p8, com.yunke.repository.db.table.AppInstanceModel p9, int p10, long p11, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 2) != 0) {
            p9 = 0;
        }
        if ((p14 & 4) != 0) {
            p10 = 100;
        }
        if ((p14 & 8) != 0) {
            p11 = 0;
        }
        return p7.I(p8, p9, p10, p11, p13);
    }

    private final Object K(com.yunke.repository.db.table.AppInstanceModel p7, kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$k)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$k(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$k) p8);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$k) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$k) p8).c = (v1_2 - -2147483648);
            }
        }
        StringBuilder v8_2 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v8_2);
                Object v7_5;
                StringBuilder v2_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                com.yunke.helper.script.util.XhsScriptUtil.a.i(v2_1);
                if (p7 == null) {
                    v7_5 = 0;
                } else {
                    v7_5 = p7.getIndex();
                }
                v0_3.c = 1;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", v7_5, v0_3) != v1_1) {
                    v0_3.c = 2;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_3) != v1_1) {
                        v0_3.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                            v0_3.c = 4;
                            if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v0_3) != v1_1) {
                                StringBuilder v8_7 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "mContext");
                                Object v7_15 = com.yunke.helper.utils.AppUtils.a.l(v8_7);
                                StringBuilder v8_9 = new StringBuilder();
                                v8_9.append("appVersion:");
                                v8_9.append(v7_15);
                                com.yunke.util.j.a("XhsCombinedScript", v8_9.toString());
                                StringBuilder v8_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                StringBuilder v2_6 = new StringBuilder();
                                v2_6.append("已装版本：小红书V");
                                v2_6.append(v7_15);
                                v8_12.f(v2_6.toString());
                                v0_3.c = 5;
                                if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_3) != v1_1) {
                                    v0_3.c = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v8_2);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object a(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.model.TiktokTaskConfigModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.m(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.common.net.entity.TaskEntity p1, int p2, long p3, kotlin.coroutines.Continuation p5)
    {
        return p0.o(p1, p2, p3, p5);
    }

    public static final synthetic Object d(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u(p1);
    }

    public static final synthetic Object e(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v(p1);
    }

    public static final synthetic Object f(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.B(p1, p2, p3);
    }

    public static final synthetic Object g(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.D(p1, p2);
    }

    public static final synthetic Object h(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.E(p1, p2, p3);
    }

    public static final synthetic Object i(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.G(p1, p2, p3);
    }

    public static final synthetic Object j(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.K(p1, p2);
    }

    private final int k()
    {
        int v1_1;
        int v0_1 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.n1();
        int v1_0 = this.n();
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.getFollowMax();
        }
        if ((v1_1 <= 0) || (v0_1 <= v1_1)) {
            return v0_1;
        } else {
            return v1_1;
        }
    }

    private final Object l(com.yunke.repository.model.TiktokTaskConfigModel p4, kotlin.coroutines.Continuation p5)
    {
        Object v0_2 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p5), 1);
        v0_2.initCancellability();
        Object v4_2 = com.yunke.common.net.d.witchNewWxz().v2(p4);
        v4_2.enqueue(new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$fetchExecuteId$2$1(v0_2));
        v0_2.invokeOnCancellation(new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$a(v4_2));
        Object v4_1 = v0_2.getResult();
        if (v4_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p5);
        }
        return v4_1;
    }

    private final Object m(String p6, kotlin.coroutines.Continuation p7)
    {
        Object v0_2 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p7), 1);
        v0_2.initCancellability();
        Object v6_4 = com.yunke.common.net.d.witchNewWxz().d(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("source", kotlin.coroutines.jvm.internal.Boxing.boxInt(2)), kotlin.TuplesKt.to("type", kotlin.coroutines.jvm.internal.Boxing.boxInt(4)), kotlin.TuplesKt.to("taskId", p6)})));
        v6_4.enqueue(new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$fetchTaskConfig$2$1(v0_2));
        v0_2.invokeOnCancellation(new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$b(v6_4));
        Object v6_5 = v0_2.getResult();
        if (v6_5 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p7);
        }
        return v6_5;
    }

    private final com.yunke.repository.model.TiktokTaskConfigModel n()
    {
        com.yunke.repository.model.TiktokTaskConfigModel v0_0 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
        if (v0_0 == null) {
            return 0;
        } else {
            if (v0_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
                v0_0 = 0;
            }
            return v0_0.n();
        }
    }

    private final Object o(com.yunke.common.net.entity.TaskEntity p48, int p49, long p50, kotlin.coroutines.Continuation p52)
    {
        int v2_1;
        if (!(p52 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$c)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$c(this, p52);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$c) p52);
            String v3_17 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$c) p52).i;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$c) p52).i = (v3_17 - -2147483648);
            }
        }
        StringBuilder v5_0;
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig v10_0;
        com.yunke.repository.model.TiktokTaskConfigModel v16;
        String v13_0;
        int v14_2;
        StringBuilder v4_8;
        Boolean v11_0;
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig v10_4;
        Boolean v11_3;
        Boolean v1_1 = v2_1.g;
        String v3_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v4_2 = v2_1.i;
        int v8 = 0;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            Boolean v1_14 = p48.getTaskKey();
            if (!android.text.TextUtils.isEmpty(v1_14)) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "taskKey");
                v2_1.a = this;
                v2_1.b = p48;
                v2_1.c = v1_14;
                v10_4 = p49;
                v2_1.e = p49;
                v11_3 = p50;
                v2_1.f = p50;
                v2_1.i = 1;
                String v13_2 = this.m(v1_14, v2_1);
                if (v13_2 != v3_4) {
                    v4_8 = v1_14;
                    v1_1 = v13_2;
                    v13_0 = p48;
                    v14_2 = this;
                    Boolean v1_39 = ((com.yunke.repository.model.TiktokTaskConfigModel) v1_1);
                    if (v1_39 != null) {
                        v1_39.setSource(2);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "taskKey");
                        v1_39.setTaskId(v4_8);
                        v1_39.setType("4");
                        v1_39.setGenerateReply(0);
                        if ((v1_39.getCommentSwitch() != 1) || (v1_39.getCommentAiSwitch() != 1)) {
                            if ((v1_39.getDirectMsgSwitch() == 1) && (v1_39.getDirectMsgAiSwitch() == 1)) {
                                v1_39.setGenerateReply(1);
                            }
                        } else {
                            v1_39.setGenerateReply(1);
                        }
                        v2_1.a = v14_2;
                        v2_1.b = v13_0;
                        v2_1.c = v4_8;
                        v2_1.d = v1_39;
                        v2_1.e = v10_4;
                        v2_1.f = v11_3;
                        v2_1.i = 2;
                        int v2_35 = v14_2.l(v1_39, v2_1);
                        if (v2_35 != v3_4) {
                            v5_0 = v10_4;
                            v16 = v11_3;
                            v11_0 = v1_39;
                            v1_1 = v2_35;
                            v10_0 = v4_8;
                        } else {
                            return v3_4;
                        }
                    } else {
                        com.yunke.util.j.c("XhsCombinedScript", "获取拓客配置失败，终止任务");
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取拓客配置失败");
                        Boolean v1_5 = new Object[0];
                        com.blankj.utilcode.util.ToastUtils.S("获取拓客配置失败", v1_5);
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            } else {
                com.yunke.util.j.c("XhsCombinedScript", "taskKey 为空，终止任务");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v4_2 == 1) {
                com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig v10_5 = v2_1.f;
                StringBuilder v4_9 = v2_1.e;
                String v12_2 = ((String) v2_1.c);
                v13_0 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v14_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_4 = v4_9;
                v4_8 = v12_2;
                v11_3 = v10_5;
            } else {
                if (v4_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    String v3_1 = v2_1.f;
                    v5_0 = v2_1.e;
                    String v6_1 = ((com.yunke.repository.model.TiktokTaskConfigModel) v2_1.d);
                    v10_0 = ((String) v2_1.c);
                    Boolean v11_2 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                    v16 = v3_1;
                    v13_0 = v11_2;
                    v11_0 = v6_1;
                }
            }
        }
        Boolean v1_9 = ((com.yunke.repository.model.TiktokTaskIdModel) v1_1);
        if (v1_9 != null) {
            int v2_14;
            v11_0.setId(v1_9.getExecuteId());
            v11_0.setTodayFollowMax((v1_9.getMaxNum() - v1_9.getTodayNum()));
            int v2_8 = v1_9.getExecuteId();
            String v3_3 = v11_0.getTodayFollowMax();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("获取 executeId 成功：");
            v4_1.append(v2_8);
            v4_1.append("，今日剩余可执行数：");
            v4_1.append(v3_3);
            com.yunke.util.j.a("XhsCombinedScript", v4_1.toString());
            int v2_11 = v13_0.getInteractConfig();
            if (v2_11 == 0) {
                v2_14 = 3;
            } else {
                int v2_13 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_11.getNewReplyCheckThreshold());
                if (v2_13.intValue() <= 0) {
                    v2_13 = 0;
                }
                if (v2_13 == 0) {
                } else {
                    v2_14 = v2_13.intValue();
                }
            }
            int v14_0 = v2_14;
            int v2_16 = new StringBuilder();
            v2_16.append("单轮拓客命中切出阈值 guestHitPerRound=");
            v2_16.append(v14_0);
            com.yunke.util.j.a("XhsCombinedScript", v2_16.toString());
            int v2_18 = v11_0.getTodayFollowMax();
            if (v2_18 > 0) {
                if (v2_18 < v14_0) {
                    Boolean v1_11 = new StringBuilder();
                    v1_11.append("todayFollowMax=");
                    v1_11.append(v2_18);
                    v1_11.append(" < guestHitPerRound=");
                    v1_11.append(v14_0);
                    v1_11.append("，首轮可能直接停止任务，请确认配置");
                    com.yunke.util.j.c("XhsCombinedScript", v1_11.toString());
                }
                Boolean v1_13 = v13_0.getInteractConfig();
                if (v1_13 == null) {
                    v1_13 = new com.yunke.repository.model.WechatVideoCommentTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
                    v1_13.setPlatform("xhs");
                }
                int v2_28;
                int v2_24 = new com.yunke.common.net.entity.TaskEntity();
                v2_24.setTaskKey(String.valueOf(v10_0));
                v2_24.setTaskType(v13_0.getTaskType());
                v2_24.setInteractConfig(v1_13);
                String v12_0 = com.blankj.utilcode.util.k0.v(v2_24);
                int v2_26 = new com.yunke.common.net.entity.TaskEntity();
                v2_26.setTaskKey(String.valueOf(v10_0));
                v2_26.setTaskType(v13_0.getTaskType());
                v2_26.setInteractConfig(v1_13);
                String v13_1 = com.blankj.utilcode.util.k0.v(v2_26);
                if (v1_13.getReplyCommentEnabled() != 1) {
                    v2_28 = 0;
                } else {
                    v2_28 = 1;
                }
                if (v1_13.getReplyPrivateEnabled() == 1) {
                    v8 = 1;
                }
                StringBuilder v15;
                String v3_13 = v1_13.getReplyCommentEnabled();
                Boolean v1_15 = v1_13.getReplyPrivateEnabled();
                StringBuilder v4_4 = new StringBuilder();
                v4_4.append("interactConfig 开关：replyCommentEnabled=");
                v4_4.append(v3_13);
                v4_4.append("(");
                v4_4.append(v2_28);
                v4_4.append(")，replyPrivateEnabled=");
                v4_4.append(v1_15);
                v4_4.append("(");
                v4_4.append(v8);
                v4_4.append(")");
                com.yunke.util.j.a("XhsCombinedScript", v4_4.toString());
                if (v5_0 > null) {
                    v15 = v5_0;
                } else {
                    v15 = 100;
                }
                if (v5_0 <= null) {
                    Boolean v1_20 = new StringBuilder();
                    v1_20.append("commentMax=");
                    v1_20.append(v5_0);
                    v1_20.append(" 非法，使用默认值 100");
                    com.yunke.util.j.c("XhsCombinedScript", v1_20.toString());
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_0, "videoCommentGetConfig");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_1, "privateMsgGetConfig");
                com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig(v11_0, v12_0, v13_1, v14_0, v15, v16, v2_28, v8);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            } else {
                StringBuilder v4_6 = v1_9.getMaxNum();
                Boolean v1_25 = v1_9.getTodayNum();
                StringBuilder v5_3 = new StringBuilder();
                v5_3.append("todayFollowMax=");
                v5_3.append(v2_18);
                v5_3.append("（maxNum=");
                v5_3.append(v4_6);
                v5_3.append(", todayNum=");
                v5_3.append(v1_25);
                v5_3.append("），当日配额已耗尽，终止任务");
                com.yunke.util.j.c("XhsCombinedScript", v5_3.toString());
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("今日拓客配额已用完，任务结束");
                int v2_32 = new Object[0];
                com.blankj.utilcode.util.ToastUtils.S("今日拓客配额已用完", v2_32);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            com.yunke.util.j.c("XhsCombinedScript", "获取 executeId 失败，终止任务");
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取 executeId 失败");
            Boolean v1_35 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.S("获取 executeId 失败", v1_35);
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final boolean p()
    {
        com.yunke.util.TaskAutoManager.a.k();
        return 0;
    }

    private final boolean q()
    {
        int v1_0 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.q;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("config");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.j < v1_0.k()) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean r()
    {
        int v0_2;
        int v0_0 = this.n();
        if (v0_0 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = v0_0.getTodayFollowMax();
        }
        if ((v0_2 <= 0) || (com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.k < v0_2)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean s()
    {
        return com.yunke.helper.script.Script.a.h();
    }

    private final boolean t()
    {
        return 0;
    }

    private final Object u(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$d)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$d(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$d) p11);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$d) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$d) p11).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_1;
        long v6;
        Object v11_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_0 = v0_3.e;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v11_1);
                v6 = 0;
                v2_1 = this;
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v6 = v0_3.b;
                    v2_1 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    v6 += 2000;
                }
            }
        } catch (Exception) {
        }
        if (v6 >= 30000) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            if (!v2_1.s()) {
                if (v2_1.y() == null) {
                    v0_3.a = v2_1;
                    v0_3.b = v6;
                    v0_3.e = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        }
    }

    private final Object v(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$e)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$e(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$e) p11);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$e) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$e) p11).e = (v1_2 - -2147483648);
            }
        }
        long v6;
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_1;
        Object v11_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_0 = v0_3.e;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v11_1);
                v6 = 0;
                v2_1 = this;
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v6 = v0_3.b;
                    v2_1 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    v6 += 2000;
                }
            }
        } catch (Exception) {
        }
        if (v6 >= 30000) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            if (!v2_1.s()) {
                if (v2_1.z() == null) {
                    v0_3.a = v2_1;
                    v0_3.b = v6;
                    v0_3.e = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        }
    }

    private final void w()
    {
        if (com.yunke.util.TaskAutoManager.a.k()) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_1 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_1.setType("expansion_xhs");
            v4_1.setDuration(0);
            Class v2_2 = "";
            v4_1.setTarget("");
            Class v3_1 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.a.n();
            if (v3_1 != null) {
                Class v3_2 = v3_1.getId();
                if (v3_2 != null) {
                    v2_2 = v3_2;
                }
            }
            v4_1.setAssId(v2_2);
            v1_1.putExtra("body", com.blankj.utilcode.util.k0.v(v4_1));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
            return;
        } else {
            return;
        }
    }

    private final void x(String p4, boolean p5, boolean p6)
    {
        android.content.Intent v1_0 = 3;
        if ((!com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.i) && ((p6 != null) || (p5 == null))) {
            v1_0 = -1;
        }
        android.app.Application v5_5 = com.blankj.utilcode.util.k0.v(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(v1_0).collisionCount(Integer.valueOf(this.k())));
        android.content.Intent v0_2 = new android.content.Intent();
        v0_2.putExtra("type", 2);
        v0_2.putExtra("body", v5_5);
        v0_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_2);
        com.yunke.helper.task.TaskId.clearNewTask(p4);
        return;
    }

    private final com.yunke.repository.db.table.AggregateChatModel y()
    {
        com.yunke.repository.db.table.AggregateChatModel v0 = 0;
        try {
            String v1_1 = com.yunke.login.l0.C().userId;
        } catch (Exception) {
            return v0;
        }
        if (v1_1 != null) {
            android.app.Application v3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "mContext");
            v0 = com.yunke.helper.service.PrivateSendMessageUtil.a.f(v3, v1_1, com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.f);
            return v0;
        } else {
            return 0;
        }
    }

    private final com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel z()
    {
        com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v0 = 0;
        try {
            String v1_1 = com.yunke.login.l0.C().userId;
        } catch (Exception) {
            return v0;
        }
        if (v1_1 != null) {
            String v2_0 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p;
            if (v2_0 == null) {
                v2_0 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
            }
            Integer v4_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
            com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao v3_3 = com.yunke.repository.db.AppDB.Companion.get(v4_1).getXhsVideoCommentAggregateChatDao();
            Integer v4_3 = Integer.valueOf(1);
            String v2_1 = v2_0.getId();
            if (v2_1 == null) {
                v2_1 = "";
            }
            v0 = v3_3.selectPrivateSendMessageInteractionByAccount(v1_1, v4_3, v2_1, "");
            return v0;
        } else {
            return 0;
        }
    }

    public final Object I(com.yunke.common.net.entity.TaskEntity p15, com.yunke.repository.db.table.AppInstanceModel p16, int p17, long p18, kotlin.coroutines.Continuation p20)
    {
        boolean v1_1;
        if (!(p20 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$j)) {
            v1_1 = new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$j(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$j) p20);
            com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_9 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$j) p20).f;
            if ((v2_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$j) p20).f = (v2_9 - -2147483648);
            }
        }
        Object v15_10;
        Object v15_5;
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_2;
        Boolean v4_2;
        Object v0_12;
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$j v7 = v1_1;
        Object v0_2 = v7.d;
        boolean v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_4 = v7.f;
        try {
            if (v2_4 == null) {
                kotlin.ResultKt.throwOnFailure(v0_2);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().j("正在执行(新)小红书运营");
                Object v0_10 = p15.getTaskKey();
                com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_7 = new StringBuilder();
                v2_7.append("组合任务启动：taskKey=");
                v2_7.append(v0_10);
                com.yunke.util.j.a("XhsCombinedScript", v2_7.toString());
                v7.a = this;
                v7.b = p15;
                v0_12 = p16;
                v7.c = p16;
                v7.f = 1;
                v4_2 = this.o(p15, p17, p18, v7);
                if (v4_2 != v1_2) {
                    v2_2 = this;
                    if (((Boolean) v4_2).booleanValue()) {
                        String v3_7 = p15.getTaskKey();
                        Boolean v4_5 = "";
                        if (v3_7 == null) {
                            v3_7 = "";
                        }
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.r = v3_7;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.s = p15.getTaskKey();
                        Object v15_18 = p15.getStartTime();
                        if (v15_18 != null) {
                            v4_5 = v15_18;
                        } else {
                        }
                        String v3_10;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.t = v4_5;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.g = System.currentTimeMillis();
                        if (!com.yunke.util.TaskAutoManager.a.k()) {
                            v3_10 = 0;
                        } else {
                            v3_10 = System.currentTimeMillis();
                        }
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.h = v3_10;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.i = 0;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.j = 0;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.k = 0;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.l = 0;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.m = 0;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.n = 0;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.o = 0;
                        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.p = 0;
                        com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.b2();
                        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "169");
                        v7.a = v2_2;
                        v7.b = v0_12;
                        v7.c = 0;
                        v7.f = 2;
                        if (com.yunke.helper.autoTask.AiAutoDBUtil.a.k(v7) != v1_2) {
                            v15_5 = v0_12;
                            v7.a = v2_2;
                            v7.b = v15_5;
                            v7.f = 3;
                            if (v2_2.K(v15_5, v7) != v1_2) {
                                Object v0_3 = v15_5;
                                v15_10 = v2_2;
                                v7.a = v15_10;
                                v7.b = 0;
                                v7.f = 4;
                                v0_2 = v15_10.D(v0_3, v7);
                                if (v0_2 == v1_2) {
                                    return v1_2;
                                }
                            } else {
                                return v1_2;
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        com.yunke.util.j.c("XhsCombinedScript", "配置初始化失败，终止任务");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            } else {
                if (v2_4 == 1) {
                    Object v15_17 = ((com.yunke.repository.db.table.AppInstanceModel) v7.c);
                    com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript v2_11 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                    String v3_5 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v7.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v4_2 = v0_2;
                    v0_12 = v15_17;
                    p15 = v2_11;
                    v2_2 = v3_5;
                } else {
                    if (v2_4 == 2) {
                        v15_5 = ((com.yunke.repository.db.table.AppInstanceModel) v7.b);
                        v2_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v7.a);
                        kotlin.ResultKt.throwOnFailure(v0_2);
                    } else {
                        if (v2_4 == 3) {
                            v15_5 = ((com.yunke.repository.db.table.AppInstanceModel) v7.b);
                            v2_2 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v7.a);
                            kotlin.ResultKt.throwOnFailure(v0_2);
                        } else {
                            if (v2_4 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v15_10 = ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript) v7.a);
                                kotlin.ResultKt.throwOnFailure(v0_2);
                            }
                        }
                    }
                }
            }
        } catch (Object v0_5) {
            Object v15_14 = v0_5;
            com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.s = 0;
            throw v15_14;
        }
        Object v0_7 = ((Boolean) v0_2).booleanValue();
        v15_10.A(v0_7, v15_10.s());
        Object v15_15 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_7);
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.s = 0;
        return v15_15;
    }

    public final boolean L(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKey");
        String v0_4 = com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript.s;
        if ((v0_4 != null) && ((v0_4.length() != 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_4, p3)))) {
            String v0_2 = new StringBuilder();
            v0_2.append("收到 wx_task_stop，中断进行中的组合任务 taskKey=");
            v0_2.append(p3);
            com.yunke.util.j.a("XhsCombinedScript", v0_2.toString());
            com.yunke.helper.script.Script.a.r("任务被停止");
            return 1;
        } else {
            return 0;
        }
    }
}
