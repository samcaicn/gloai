package com.yunke.helper.script.sendprivatemsg;
public final class WechatVideoCommentSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg a = None;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b = None;
    public static final String c = "com.tencent.mm:id/kbq";
    public static final String d = "com.tencent.mm:id/o7z";
    public static final String e = "com.tencent.mm:id/jt2";
    public static final String f = "com.tencent.mm:id/o45";
    private static final String g = "com.tencent.mm:id/lz3";
    private static final String h = "com.tencent.mm:id/c6v";
    private static final String i = "com.tencent.mm:id/i1c";
    private static final String j = "com.tencent.mm:id/gaf";
    private static final String k = "com.tencent.mm:id/a_4";
    private static java.util.List l;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState m;
    private static int n;
    public static final int o;

    static WechatVideoCommentSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.l = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.m = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.o = 8;
        return;
    }

    private WechatVideoCommentSendPrivateMsg()
    {
        return;
    }

    private final Object A(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$a)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$a(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$a) p10);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$a) p10).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$a) p10).g = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v5_0;
        int v4_1;
        void v6_0;
        int v2_3;
        kotlin.Unit v10_1 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.g;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            int v2_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
            kotlin.Unit v10_5 = com.yunke.repository.db.AppDB.Companion.get(v2_1).getWechatVideoCommentAggregateChatDao().getTasksWithFailuresAndDistinctTaskKey();
            if ((v10_5 != null) && (!v10_5.isEmpty())) {
                v2_3 = v10_5.size();
                v4_1 = 0;
                v6_0 = this;
                v5_0 = v10_5;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_3 = v0_2.d;
                v4_1 = v0_2.c;
                v5_0 = ((java.util.List) v0_2.b);
                v6_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                v4_1++;
            }
        }
        if (v4_1 >= v2_3) {
            return kotlin.Unit.INSTANCE;
        } else {
            v6_0 = v6_0.R(((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v5_0.get(v4_1)), -1);
            v0_2.a = v6_0;
            v0_2.b = v5_0;
            v0_2.c = v4_1;
            v0_2.d = v2_3;
            v0_2.g = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
            } else {
                return v1_1;
            }
        }
    }

    private final com.yunke.rpa.uni.UiObject B(com.yunke.rpa.uni.UiObject p5)
    {
        if (p5 != null) {
            com.yunke.rpa.uni.UiObject v5_1 = p5.u0();
            int v1 = 0;
            while ((v5_1 != null) && (v1 < 3)) {
                com.yunke.rpa.uni.UiObject v2_2 = v5_1.N(com.yunke.rpa.api.By.a.R0("回复").w0(1));
                if (v2_2 == null) {
                    v5_1 = v5_1.u0();
                    v1++;
                } else {
                    return v2_2;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final Object C(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$b)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$b(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$b) p7);
            int v1_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$b) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$b) p7).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (this.a0(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            com.yunke.rpa.uni.UiObject v7_10;
            int v2_2 = v7_8.size();
            if (v2_2 == 1) {
                v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
            } else {
                if (v2_2 == 2) {
                    v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(1));
                } else {
                    v7_10 = 0;
                }
            }
            if (v7_10 != null) {
                return v7_10;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object F(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p4, String p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$e(p4, p5, 0), p6);
    }

    static synthetic Object G(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        return p0.F(p1, p2, p3);
    }

    private final java.util.List H(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            boolean v5_7 = ((java.util.List) com.blankj.utilcode.util.k0.i(p5, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
            if (v5_7) {
                java.util.ArrayList v1_1 = new java.util.ArrayList();
                boolean v5_1 = v5_7.iterator();
                while (v5_1.hasNext()) {
                    int v3_4;
                    Object v2_1 = v5_1.next();
                    int v3_2 = ((com.yunke.repository.db.model.MsgContent) v2_1).getAnswer();
                    if (v3_2 == 0) {
                        v3_4 = 1;
                    } else {
                        if (!kotlin.text.StringsKt.isBlank(v3_2)) {
                            v3_4 = 0;
                        } else {
                        }
                    }
                    if (v3_4 == 0) {
                        v1_1.add(v2_1);
                    }
                }
                if (!v1_1.isEmpty()) {
                    return v1_1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final Object I(com.yunke.repository.db.table.AppInstanceModel p13, kotlin.coroutines.Continuation p14)
    {
        Boolean v13_11;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$f)) {
            v13_11 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$f(this, p14);
        } else {
            v13_11 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$f) p14);
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_10 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$f) p14).d;
            if ((v0_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$f) p14).d = (v0_10 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$f v3 = v13_11;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v11;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_5;
        Boolean v13_9 = v3.b;
        String v14_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v8 = 0;
        switch (v3.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_9);
                Boolean v13_15 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("视频号消息").w0(1);
                v3.a = this;
                v3.d = 1;
                v13_9 = v13_15.l0(1000, v3);
                if (v13_9 != v14_2) {
                    v11 = this;
                    com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_12 = ((com.yunke.rpa.uni.UiObject) v13_9);
                    if (v0_12 != null) {
                        v3.a = v11;
                        v3.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v0_12, 0, 0, v3, 3, 0) != v14_2) {
                            v0_5 = v11;
                            v3.a = 0;
                            v3.d = 3;
                            if (v0_5.a0(1000, v3) != v14_2) {
                                Boolean v13_22 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(1);
                                v3.d = 4;
                                v13_9 = v13_22.l0(2000, v3);
                                if (v13_9 != v14_2) {
                                    Boolean v13_24 = ((com.yunke.rpa.uni.UiObject) v13_9);
                                    if (v13_24 == null) {
                                    } else {
                                        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_19 = v13_24.N(com.yunke.rpa.api.By.a.A("评论").w0(1));
                                        if (v0_19 == null) {
                                            if (v8 != null) {
                                                v8 = kotlin.Unit.INSTANCE;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                            v3.d = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v0_19, 0, 0, v3, 3, 0) != v14_2) {
                                                v3.d = 6;
                                                if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(1500, v3) != v14_2) {
                                                    v8 = kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v14_2;
                                                }
                                            } else {
                                                return v14_2;
                                            }
                                        }
                                    }
                                } else {
                                    return v14_2;
                                }
                            } else {
                                return v14_2;
                            }
                        } else {
                            return v14_2;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return v14_2;
                }
            case 1:
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_7 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_9);
                v11 = v0_7;
                break;
            case 2:
                v0_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_9);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_9);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_9);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_9);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_9);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v8 != null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object K(com.yunke.rpa.uni.UiObject p9, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$g)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$g(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$g) p11);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$g) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$g) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$g v4 = v0_3;
        String v11_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (p10.isFollow() != 0) {
                v4.a = p9;
                v4.d = 1;
                if (this.P(v4) != v0_1) {
                    com.yunke.rpa.uni.UiObject v1_3 = p9.N(com.yunke.rpa.api.By.a.X("com.tencent.mm:id/gaf").w0(1));
                    if (v1_3 != null) {
                        v4.a = 0;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 3, 0) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到关注按钮");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v1_1 == 1) {
                p9 = ((com.yunke.rpa.uni.UiObject) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "执行关注操作");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object L(com.yunke.rpa.uni.UiObject p9, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$h)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$h(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$h) p11);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$h) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$h) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$h v4 = v0_3;
        String v11_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (p10.isLike() != 0) {
                v4.a = p9;
                v4.d = 1;
                if (this.P(v4) != v0_1) {
                    com.yunke.rpa.uni.UiObject v1_3 = p9.N(com.yunke.rpa.api.By.a.X("com.tencent.mm:id/i1c").w0(1));
                    if (v1_3 != null) {
                        v4.a = 0;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 3, 0) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到点赞按钮");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v1_1 == 1) {
                p9 = ((com.yunke.rpa.uni.UiObject) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "执行点赞操作");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object M(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$i)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$i(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$i) p8);
            int v1_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$i) p8).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$i) p8).c = (v1_3 - -2147483648);
            }
        }
        Boolean v8_7 = v0_3.a;
        int v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_3.c;
        int v4 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_7);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_2) {
                Boolean v8_11 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/bp0").w0(1);
                v0_3.c = 2;
                v8_7 = v8_11.l0(500, v0_3);
                if (v8_7 == v1_2) {
                    return v1_2;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_7);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_7);
                }
            }
        }
        Boolean v8_14 = ((com.yunke.rpa.uni.UiObject) v8_7);
        if (v8_14 == null) {
            Boolean v8_18 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v4), 0, v4, 0);
            if ((v8_18 != null) && (!v8_18.isEmpty())) {
                int v1_10 = ((com.yunke.rpa.uni.UiObject) v8_18.get((v8_18.size() - 1)));
                String v2_5 = com.yunke.helper.script.Script.a.n();
                Boolean v8_19 = v8_18.size();
                com.yunke.rpa.uni.UiObject v3_4 = new StringBuilder();
                v3_4.append("聊天页面RecyclerView数量: ");
                v3_4.append(v8_19);
                com.yunke.util.j.a(v2_5, v3_4.toString());
                v8_14 = v1_10;
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        }
        if (v8_14 != null) {
            int v1_11 = v8_14.p();
            String v2_7 = Math.max((v1_11 - 2), 0);
            int v1_1 = (v1_11 - 1);
            if (v2_7 <= v1_1) {
                while(true) {
                    com.yunke.rpa.uni.UiObject v3_5 = v8_14.o(v1_1);
                    if ((v3_5 != null) && (v3_5.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("对方未回复前，不能再发送消息给对方")) != null)) {
                        break;
                    }
                    if (v1_1 != v2_7) {
                        v1_1--;
                    }
                }
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测到发送限制提示，跳过当前私信");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object N(com.yunke.rpa.uni.UiObject p39, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p40, kotlin.coroutines.Continuation p41)
    {
        String v2_1;
        if (!(p41 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$j)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$j(this, p41);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$j) p41);
            int v3_22 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$j) p41).f;
            if ((v3_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$j) p41).f = (v3_22 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$j v6 = v2_1;
        int v3_10;
        Boolean v4_6;
        int v3_1;
        int v5_3;
        Boolean v1_2;
        Boolean v4_3;
        int v5_0;
        int v5_5;
        Boolean v4_9;
        int v3_14;
        Boolean v1_10;
        Boolean v1_4 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                if (!android.text.TextUtils.isEmpty(p40.getPrivateReply())) {
                    if ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.l.isEmpty()) || (!com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.l.contains(p40.getThirdFriendNickName()))) {
                        v6.a = this;
                        v1_2 = p39;
                        v6.b = p39;
                        v3_1 = p40;
                        v6.c = p40;
                        v6.f = 1;
                        if (this.P(v6) != v2_2) {
                            v5_0 = this;
                            v6.a = v5_0;
                            v6.b = v1_2;
                            v6.c = v3_1;
                            v6.f = 2;
                            if (v5_0.a0(1000, v6) != v2_2) {
                                v4_3 = v1_2;
                                Boolean v1_3 = v3_1;
                                int v13_0 = v5_0;
                                int v14_0 = v13_0.H(v1_3.getPrivateReply());
                                if ((v14_0 != 0) && (!v14_0.isEmpty())) {
                                    int v3_8 = v4_3.N(com.yunke.rpa.api.By.a.X("com.tencent.mm:id/a_4").w0(1));
                                    if (v3_8 != 0) {
                                        v6.a = v13_0;
                                        v6.b = v1_3;
                                        v6.c = v14_0;
                                        v6.f = 3;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 3, 0) != v2_2) {
                                            v4_6 = v1_3;
                                            v5_3 = v13_0;
                                            v3_10 = v14_0;
                                            v6.a = v5_3;
                                            v6.b = v4_6;
                                            v6.c = v3_10;
                                            v6.f = 4;
                                            if (v5_3.a0(2000, v6) != v2_2) {
                                                Boolean v1_9 = com.yunke.rpa.api.By.a.z("私信按钮").w0(1);
                                                v6.a = v5_3;
                                                v6.b = v4_6;
                                                v6.c = v3_10;
                                                v6.f = 5;
                                                v1_4 = v1_9.l0(1500, v6);
                                                if (v1_4 != v2_2) {
                                                    v1_10 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                    if (v1_10 != null) {
                                                        int v3_12 = v1_10;
                                                        Boolean v1_14 = v3_10;
                                                        int v11_2 = v4_6;
                                                        int v13_1 = v5_3;
                                                        if (v3_12 != 0) {
                                                            v6.a = v13_1;
                                                            v6.b = v11_2;
                                                            v6.c = v1_14;
                                                            v6.f = 7;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_12, 0, 0, v6, 3, 0) != v2_2) {
                                                                v3_14 = v1_14;
                                                                v4_9 = v11_2;
                                                                v5_5 = v13_1;
                                                                v6.a = v5_5;
                                                                v6.b = v4_9;
                                                                v6.c = v3_14;
                                                                v6.f = 8;
                                                                if (v5_5.a0(1500, v6) != v2_2) {
                                                                    Boolean v1_18 = com.yunke.helper.script.Script.a.n();
                                                                    int v7_9 = com.yunke.util.GsonUtils.a.d(v3_14);
                                                                    int v8_3 = new StringBuilder();
                                                                    v8_3.append("准备发送私信: ");
                                                                    v8_3.append(v7_9);
                                                                    com.yunke.util.j.a(v1_18, v8_3.toString());
                                                                    v6.a = v5_5;
                                                                    v6.b = v4_9;
                                                                    v6.c = v3_14;
                                                                    v6.f = 9;
                                                                    v1_4 = v5_5.M(v6);
                                                                    if (v1_4 != v2_2) {
                                                                        if (!((Boolean) v1_4).booleanValue()) {
                                                                            int v7_12 = new com.yunke.repository.db.table.AggregateChatModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
                                                                            v7_12.setMsgContentList(v3_14);
                                                                            v6.a = 0;
                                                                            v6.b = 0;
                                                                            v6.c = 0;
                                                                            v6.f = 10;
                                                                            Boolean v1_24 = v5_5.Y(v7_12, v4_9, v6);
                                                                            if (v1_24 != v2_2) {
                                                                                return v1_24;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测到发送限制，跳过私信发送");
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到私信按钮");
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        Boolean v1_13 = com.yunke.rpa.api.By.a.R0("私信").w0(1);
                                                        v6.a = v5_3;
                                                        v6.b = v4_6;
                                                        v6.c = v3_10;
                                                        v6.f = 6;
                                                        v1_4 = v1_13.l0(1500, v6);
                                                        if (v1_4 != v2_2) {
                                                            v1_10 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到用户头像");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "私信内容解析失败");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        Boolean v1_38 = com.yunke.helper.script.Script.a.n();
                        String v2_8 = p40.getThirdFriendNickName();
                        int v3_18 = new StringBuilder();
                        v3_18.append("本次任务中已给");
                        v3_18.append(v2_8);
                        v3_18.append("发送过私信，跳过");
                        com.yunke.util.j.a(v1_38, v3_18.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v3_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.c);
                Boolean v4_21 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v5_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_2 = v4_21;
                break;
            case 2:
                v3_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.c);
                v4_3 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v5_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v3_10 = ((java.util.List) v6.c);
                v4_6 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.b);
                v5_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v3_10 = ((java.util.List) v6.c);
                v4_6 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.b);
                v5_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 5:
                v3_10 = ((java.util.List) v6.c);
                v4_6 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.b);
                v5_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 6:
                v3_10 = ((java.util.List) v6.c);
                v4_6 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.b);
                v5_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 7:
                v3_14 = ((java.util.List) v6.c);
                v4_9 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.b);
                v5_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 8:
                v3_14 = ((java.util.List) v6.c);
                v4_9 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.b);
                v5_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 9:
                v3_14 = ((java.util.List) v6.c);
                v4_9 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.b);
                v5_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return v1_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object O(com.yunke.rpa.uni.UiObject p21, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p22, kotlin.coroutines.Continuation p23)
    {
        Object v2_1;
        if (!(p23 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$k)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$k(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$k) p23);
            kotlin.Unit v3_33 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$k) p23).g;
            if ((v3_33 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$k) p23).g = (v3_33 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$k v6 = v2_1;
        try {
            long v10;
            kotlin.Unit v4_16;
            kotlin.Unit v0_34;
            kotlin.Unit v4_1;
            kotlin.Unit v4_37;
            Object v5_1;
            kotlin.Unit v4_3;
            kotlin.Unit v3_18;
            kotlin.Unit v9_1;
            boolean v12_1;
            kotlin.Unit v0_2;
            kotlin.Unit v3_1;
            kotlin.Unit v9_2;
            Object v5_4;
            kotlin.Unit v4_6;
            kotlin.Unit v4_24;
            int v16_0;
            kotlin.Unit v0_23;
            int v16_1;
            kotlin.Unit v3_25;
            int v7_9;
            kotlin.Unit v0_45;
            kotlin.Unit v3_7;
            Object v5_29;
            int v13_1;
            kotlin.Unit v3_29;
            int v13_4;
            kotlin.Unit v0_1 = v6.e;
            Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v6.g) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    if (!android.text.TextUtils.isEmpty(p22.getCommentReply())) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测到回复评论内容");
                        v6.a = this;
                        v6.b = p21;
                        v6.c = p22;
                        v6.g = 1;
                        if (this.P(v6) != v2_2) {
                            v3_18 = p21;
                            v0_2 = p22;
                            v4_16 = this;
                            kotlin.Unit v0_9 = v4_16.H(v0_2.getCommentReply());
                            if ((v0_9 != null) && (!v0_9.isEmpty())) {
                                Object v5_15 = com.yunke.rpa.api.By.a;
                                int v7_3 = v3_18.N(v5_15.X("com.tencent.mm:id/lz3").w0(1));
                                if (v7_3 == 0) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到ID回复按钮，尝试文本查找");
                                    v7_3 = v3_18.N(v5_15.R0("回复").w0(1));
                                }
                                if (v7_3 != 0) {
                                    Object v15_1 = v4_16;
                                    v10 = 2000;
                                    v6.a = v15_1;
                                    v6.b = v3_18;
                                    v6.c = v0_9;
                                    v6.g = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v7_3, 0, 1, v6, 1, 0) != v2_2) {
                                        v3_7 = v0_9;
                                        v5_4 = v15_1;
                                        v4_6 = v3_18;
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备开始回复评论");
                                        v6.a = v5_4;
                                        v6.b = v4_6;
                                        v6.c = v3_7;
                                        v6.g = 5;
                                        if (com.yunke.helper.ui.windows.Windows.a.e0(0, v6) != v2_2) {
                                            v6.a = v5_4;
                                            v6.b = v4_6;
                                            v6.c = v3_7;
                                            v6.g = 6;
                                            if (v5_4.a0(1500, v6) != v2_2) {
                                                v6.a = v5_4;
                                                v6.b = v4_6;
                                                v6.c = v3_7;
                                                v6.g = 7;
                                                if (v5_4.a0(1000, v6) != v2_2) {
                                                    kotlin.Unit v0_22 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/c6v").w0(1);
                                                    v6.a = v5_4;
                                                    v6.b = v4_6;
                                                    v6.c = v3_7;
                                                    v6.g = 8;
                                                    v0_1 = v0_22.l0(1000, v6);
                                                    if (v0_1 != v2_2) {
                                                        v0_23 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                        if (v0_23 != null) {
                                                            kotlin.Unit v3_26 = v0_23;
                                                            kotlin.Unit v0_27 = v3_7;
                                                            Object v15_4 = v4_6;
                                                            kotlin.Unit v4_25 = v5_4;
                                                            if (v3_26 != null) {
                                                                v6.a = v4_25;
                                                                v6.b = v15_4;
                                                                v6.c = v0_27;
                                                                v6.g = 11;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_26, 0, 0, v6, 3, 0) != v2_2) {
                                                                    v3_1 = v0_27;
                                                                    v4_3 = v15_4;
                                                                    v5_1 = v4_25;
                                                                    v6.a = v5_1;
                                                                    v6.b = v4_3;
                                                                    v6.c = v3_1;
                                                                    v6.g = 12;
                                                                    if (v5_1.a0(v10, v6) != v2_2) {
                                                                        kotlin.Unit v0_32 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/c6v").w0(1);
                                                                        v6.a = v5_1;
                                                                        v6.b = v4_3;
                                                                        v6.c = v3_1;
                                                                        v6.g = 13;
                                                                        v0_1 = v0_32.l0(1000, v6);
                                                                        if (v0_1 != v2_2) {
                                                                            v13_4 = v4_3;
                                                                            v4_1 = v5_1;
                                                                            kotlin.Unit v0_33 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                            if (v0_33 != null) {
                                                                                v3_29 = v0_33;
                                                                                v0_34 = v3_1;
                                                                                v12_1 = v13_4;
                                                                                v13_1 = v4_1;
                                                                                if (v3_29 != null) {
                                                                                    v3_29.X(String.valueOf(((com.yunke.repository.db.model.MsgContent) v0_34.get(0)).getAnswer()));
                                                                                    v6.a = v13_1;
                                                                                    v6.b = v12_1;
                                                                                    v6.c = v0_34;
                                                                                    v6.d = v3_29;
                                                                                    v6.g = 16;
                                                                                    if (v13_1.a0(3000, v6) != v2_2) {
                                                                                        v9_1 = v0_34;
                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已输入回复内容");
                                                                                        kotlin.Unit v0_44 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("回复").w0(1);
                                                                                        v6.a = v13_1;
                                                                                        v6.b = v12_1;
                                                                                        v6.c = v9_1;
                                                                                        v6.d = v3_29;
                                                                                        v6.g = 17;
                                                                                        v0_1 = v0_44.l0(1000, v6);
                                                                                        if (v0_1 != v2_2) {
                                                                                            v0_45 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                                            if (v0_45 != null) {
                                                                                                v4_37 = v9_1;
                                                                                                v5_29 = v12_1;
                                                                                                v9_2 = v13_1;
                                                                                                if (v0_45 != null) {
                                                                                                    kotlin.Unit v3_32 = v0_45;
                                                                                                    kotlin.Unit v0_60 = v5_29;
                                                                                                    if (v3_32 == null) {
                                                                                                        v9_2.z("未找到回复发送按钮");
                                                                                                        v6.a = 0;
                                                                                                        v6.b = 0;
                                                                                                        v6.c = 0;
                                                                                                        v6.d = 0;
                                                                                                        v6.g = 25;
                                                                                                        v7_9 = 1;
                                                                                                        if (com.yunke.helper.ui.windows.Windows.a.e0(1, v6) != v2_2) {
                                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_9);
                                                                                                        } else {
                                                                                                        }
                                                                                                    } else {
                                                                                                        Object v5_31 = com.yunke.helper.script.Script.a.n();
                                                                                                        kotlin.Unit v4_46 = ((com.yunke.repository.db.model.MsgContent) v4_37.get(0)).getAnswer();
                                                                                                        int v7_41 = new StringBuilder();
                                                                                                        v7_41.append("点击回复按钮，回复内容: ");
                                                                                                        v7_41.append(v4_46);
                                                                                                        com.yunke.util.j.a(v5_31, v7_41.toString());
                                                                                                        v6.a = v9_2;
                                                                                                        v6.b = v0_60;
                                                                                                        v6.c = 0;
                                                                                                        v6.d = 0;
                                                                                                        v6.g = 22;
                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_32, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                            v3_25 = v0_60;
                                                                                                            v4_24 = v9_2;
                                                                                                            v6.a = v4_24;
                                                                                                            v6.b = v3_25;
                                                                                                            v6.g = 23;
                                                                                                            if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(v10, v6) != v2_2) {
                                                                                                                if (v3_25.N(com.yunke.rpa.api.By.a.X("com.tencent.mm:id/a_4").w0(1)) != null) {
                                                                                                                } else {
                                                                                                                    v6.a = v4_24;
                                                                                                                    v6.b = 0;
                                                                                                                    v6.g = 24;
                                                                                                                    if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(v10, v6) != v2_2) {
                                                                                                                    } else {
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                            }
                                                                                                        } else {
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到回复按钮，等待后再找一次");
                                                                                                    v6.a = v9_2;
                                                                                                    v6.b = v5_29;
                                                                                                    v6.c = v4_37;
                                                                                                    v6.d = v3_29;
                                                                                                    v6.g = 21;
                                                                                                    if (v9_2.a0(v10, v6) != v2_2) {
                                                                                                        v0_45 = v9_2.B(v3_29);
                                                                                                    } else {
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到回复按钮，等待后再找一次1");
                                                                                                v6.a = v13_1;
                                                                                                v6.b = v12_1;
                                                                                                v6.c = v9_1;
                                                                                                v6.d = v3_29;
                                                                                                v6.g = 18;
                                                                                                if (v13_1.a0(v10, v6) != v2_2) {
                                                                                                    kotlin.Unit v0_52 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/vjt").w0(1);
                                                                                                    v6.a = v13_1;
                                                                                                    v6.b = v12_1;
                                                                                                    v6.c = v9_1;
                                                                                                    v6.d = v3_29;
                                                                                                    v6.g = 19;
                                                                                                    v0_1 = v0_52.l0(1000, v6);
                                                                                                    if (v0_1 != v2_2) {
                                                                                                        v4_37 = v9_1;
                                                                                                        v5_29 = v12_1;
                                                                                                        v9_2 = v13_1;
                                                                                                        v0_45 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                                                        if (v0_45 != null) {
                                                                                                        } else {
                                                                                                            kotlin.Unit v0_55 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/vsy").w0(1);
                                                                                                            v6.a = v9_2;
                                                                                                            v6.b = v5_29;
                                                                                                            v6.c = v4_37;
                                                                                                            v6.d = v3_29;
                                                                                                            v6.g = 20;
                                                                                                            v0_1 = v0_55.l0(1000, v6);
                                                                                                            if (v0_1 != v2_2) {
                                                                                                                v0_45 = ((com.yunke.rpa.uni.UiObject) v0_1);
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
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到回复输入框");
                                                                                    v6.a = 0;
                                                                                    v6.b = 0;
                                                                                    v6.c = 0;
                                                                                    v6.g = 15;
                                                                                    if (com.yunke.helper.ui.windows.Windows.a.e0(1, v6) != v2_2) {
                                                                                        v16_0 = 0;
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_0);
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                kotlin.Unit v0_37 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                                                v6.a = v4_1;
                                                                                v6.b = v13_4;
                                                                                v6.c = v3_1;
                                                                                v6.g = 14;
                                                                                v0_1 = v0_37.l0(-1, v6);
                                                                                if (v0_1 != v2_2) {
                                                                                    v12_1 = v13_4;
                                                                                    v13_1 = v4_1;
                                                                                    v3_29 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                                    v0_34 = v3_1;
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到回复输入框");
                                                                v6.a = 0;
                                                                v6.b = 0;
                                                                v6.c = 0;
                                                                v6.g = 10;
                                                                if (com.yunke.helper.ui.windows.Windows.a.e0(1, v6) != v2_2) {
                                                                    v16_1 = 0;
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            kotlin.Unit v0_26 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                            v6.a = v5_4;
                                                            v6.b = v4_6;
                                                            v6.c = v3_7;
                                                            v6.g = 9;
                                                            v0_1 = v0_26.l0(-1, v6);
                                                            if (v0_1 != v2_2) {
                                                                v0_23 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                            } else {
                                                            }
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
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到回复按钮，点击评论项进入回复");
                                    v6.a = v4_16;
                                    v6.b = v3_18;
                                    v6.c = v0_9;
                                    v6.g = 2;
                                    v10 = 2000;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_18, 0, 1, v6, 1, 0) != v2_2) {
                                        v4_6 = v3_18;
                                        v5_4 = v4_16;
                                        v3_7 = v0_9;
                                        v6.a = v5_4;
                                        v6.b = v4_6;
                                        v6.c = v3_7;
                                        v6.g = 3;
                                        if (v5_4.a0(v10, v6) != v2_2) {
                                        } else {
                                        }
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
                case 1:
                    kotlin.Unit v3_17 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v6.c);
                    kotlin.Unit v4_15 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    Object v5_13 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v0_2 = v3_17;
                    v3_18 = v4_15;
                    v4_16 = v5_13;
                    break;
                case 2:
                    v3_7 = ((java.util.List) v6.c);
                    v4_6 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 3:
                    v3_7 = ((java.util.List) v6.c);
                    v4_6 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 4:
                    v3_7 = ((java.util.List) v6.c);
                    v4_6 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    break;
                case 5:
                    v3_7 = ((java.util.List) v6.c);
                    v4_6 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 6:
                    v3_7 = ((java.util.List) v6.c);
                    v4_6 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 7:
                    v3_7 = ((java.util.List) v6.c);
                    v4_6 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 8:
                    v3_7 = ((java.util.List) v6.c);
                    v4_6 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 9:
                    v3_7 = ((java.util.List) v6.c);
                    v4_6 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 10:
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v16_1 = 0;
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
                case 11:
                    v3_1 = ((java.util.List) v6.c);
                    v4_3 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 12:
                    v3_1 = ((java.util.List) v6.c);
                    v4_3 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v5_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 13:
                    v3_1 = ((java.util.List) v6.c);
                    v13_4 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v4_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 14:
                    v3_1 = ((java.util.List) v6.c);
                    v12_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 15:
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v16_0 = 0;
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_0);
                case 16:
                    v3_29 = ((com.yunke.rpa.uni.UiObject) v6.d);
                    v9_1 = ((java.util.List) v6.c);
                    v12_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 17:
                    v3_29 = ((com.yunke.rpa.uni.UiObject) v6.d);
                    v9_1 = ((java.util.List) v6.c);
                    v12_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 18:
                    v3_29 = ((com.yunke.rpa.uni.UiObject) v6.d);
                    v9_1 = ((java.util.List) v6.c);
                    v12_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 19:
                    v3_29 = ((com.yunke.rpa.uni.UiObject) v6.d);
                    v9_1 = ((java.util.List) v6.c);
                    v12_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 20:
                    v3_29 = ((com.yunke.rpa.uni.UiObject) v6.d);
                    v4_37 = ((java.util.List) v6.c);
                    v5_29 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v9_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 21:
                    v3_29 = ((com.yunke.rpa.uni.UiObject) v6.d);
                    v4_37 = ((java.util.List) v6.c);
                    v5_29 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v9_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 22:
                    v3_25 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v4_24 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 23:
                    v3_25 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v4_24 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v10 = 2000;
                    break;
                case 24:
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    break;
                case 25:
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v7_9 = 1;
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_9);
                case 26:
                    Object v2_5 = ((Exception) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    kotlin.Unit v0_87 = com.yunke.helper.script.Script.a.n();
                    Object v2_7 = v2_5.getMessage();
                    kotlin.Unit v3_47 = new StringBuilder();
                    v3_47.append("回复评论失败: ");
                    v3_47.append(v2_7);
                    com.yunke.util.j.c(v0_87, v3_47.toString());
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (kotlin.Unit v0_85) {
            v6.a = v0_85;
            v6.b = 0;
            v6.c = 0;
            v6.d = 0;
            v6.g = 26;
            if (com.yunke.helper.ui.windows.Windows.a.e0(1, v6) != v2_2) {
                v2_5 = v0_85;
                v0_87 = com.yunke.helper.script.Script.a.n();
                v2_7 = v2_5.getMessage();
                v3_47 = new StringBuilder();
                v3_47.append("回复评论失败: ");
                v3_47.append(v2_7);
                com.yunke.util.j.c(v0_87, v3_47.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
            }
        }
        return v2_2;
    }

    private final Object P(kotlin.coroutines.Continuation p17)
    {
        Boolean v1_1;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v2_0;
        if (!(p17 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$l)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$l(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$l) p17);
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$l) p17).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$l) p17).e = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Boolean v1_7;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v13_1;
        Boolean v1_3;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v4_0;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v7_0;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v5_1;
        Boolean v0_1 = v1_1.c;
        StringBuilder v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_3 = 0;
        switch (v1_1.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = v2_0;
                v4_0 = 0;
                v1_1.a = v13_1;
                v1_1.b = v4_0;
                v1_1.e = 1;
                if (v13_1.a0(1500, v1_1) != v3_0) {
                    v1_1.a = v13_1;
                    v1_1.b = v4_0;
                    v1_1.e = 2;
                    v0_1 = v13_1.w(v1_1);
                    if (v0_1 != v3_0) {
                        if (!((Boolean) v0_1).booleanValue()) {
                            Boolean v0_46 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(1);
                            v1_1.a = v13_1;
                            v1_1.b = v4_0;
                            v1_1.e = 3;
                            v0_1 = v0_46.l0(500, v1_1);
                            if (v0_1 != v3_0) {
                                Boolean v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                if (v0_2 != null) {
                                    Boolean v0_3 = v0_2.N(com.yunke.rpa.api.By.a.A("评论").w0(1));
                                    if (v0_3 != null) {
                                        v1_1.a = v0_3;
                                        v1_1.e = 4;
                                        if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(1000, v1_1) != v3_0) {
                                            v1_7 = v0_3;
                                            Boolean v0_35 = com.yunke.helper.script.Script.a.n();
                                            Boolean v1_8 = v1_7.F();
                                            StringBuilder v3_4 = new StringBuilder();
                                            v3_4.append("已在评论列表页: ");
                                            v3_4.append(v1_8);
                                            com.yunke.util.j.a(v0_35, v3_4.toString());
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        } else {
                                            return v3_0;
                                        }
                                    }
                                }
                                v4_0++;
                                v1_1.a = v13_1;
                                v1_1.b = v4_0;
                                v1_1.e = 5;
                                v0_1 = com.yunke.helper.script.util.WechatScriptUtil.a.e0(v1_1);
                                if (v0_1 != v3_0) {
                                    if (!((Boolean) v0_1).booleanValue()) {
                                        com.yunke.rpa.api.By.a.f();
                                        v1_1.a = v13_1;
                                        v1_1.b = v4_0;
                                        v1_1.e = 12;
                                        if (v13_1.a0(1000, v1_1) != v3_0) {
                                            Boolean v0_10 = com.yunke.helper.script.Script.a;
                                            int v14_5 = v0_10.n();
                                            String v15_2 = new StringBuilder();
                                            v15_2.append("第");
                                            v15_2.append(v4_0);
                                            v15_2.append("次尝试返回");
                                            com.yunke.util.j.a(v14_5, v15_2.toString());
                                            if (v4_0 < 10) {
                                                v6_3 = 0;
                                            } else {
                                                com.yunke.util.j.c(v0_10.n(), "超过最大重试次数，无法返回评论列表页");
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        v1_1.a = v13_1;
                                        v1_1.b = v4_0;
                                        v1_1.e = 6;
                                        v0_1 = v13_1.g0(v1_1);
                                        if (v0_1 != v3_0) {
                                            v7_0 = v13_1;
                                            if (((Boolean) v0_1).booleanValue()) {
                                                v1_1.a = v7_0;
                                                v1_1.b = v4_0;
                                                v1_1.e = 8;
                                                v0_1 = v7_0.w(v1_1);
                                                if (v0_1 != v3_0) {
                                                    if (!((Boolean) v0_1).booleanValue()) {
                                                        v1_1.a = v7_0;
                                                        v1_1.b = v4_0;
                                                        v1_1.e = 9;
                                                        v0_1 = v7_0.k0(v1_1);
                                                        if (v0_1 != v3_0) {
                                                            if (((Boolean) v0_1).booleanValue()) {
                                                                v1_1.a = v7_0;
                                                                v1_1.b = v4_0;
                                                                v1_1.e = 10;
                                                                if (v7_0.I(v6_3, v1_1) != v3_0) {
                                                                    v5_1 = v7_0;
                                                                    v1_1.a = v6_3;
                                                                    v1_1.b = v4_0;
                                                                    v1_1.e = 11;
                                                                    if (v5_1.a0(1500, v1_1) != v3_0) {
                                                                        v1_3 = v4_0;
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                v1_1.a = v7_0;
                                                v1_1.b = v4_0;
                                                v1_1.e = 7;
                                                v0_1 = v7_0.g0(v1_1);
                                                if (v0_1 != v3_0) {
                                                    if (((Boolean) v0_1).booleanValue()) {
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    }
                                } else {
                                    return v3_0;
                                }
                            } else {
                                return v3_0;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_0 = v1_1.b;
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_0 = v1_1.b;
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_0 = v1_1.b;
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v1_7 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_35 = com.yunke.helper.script.Script.a.n();
                v1_8 = v1_7.F();
                v3_4 = new StringBuilder();
                v3_4.append("已在评论列表页: ");
                v3_4.append(v1_8);
                com.yunke.util.j.a(v0_35, v3_4.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 5:
                v4_0 = v1_1.b;
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v4_0 = v1_1.b;
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                v4_0 = v1_1.b;
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                v4_0 = v1_1.b;
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                v4_0 = v1_1.b;
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 10:
                v4_0 = v1_1.b;
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 11:
                v1_3 = v1_1.b;
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 12:
                v4_0 = v1_1.b;
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        Boolean v0_29 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("返回次数");
        v3_2.append(v1_3);
        v3_2.append(" - 检测到在主页，重新进入评论列表页");
        com.yunke.util.j.a(v0_29, v3_2.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final boolean Q(String p5, String p6)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        String v1_1 = v0_0.n();
        String v2_2 = new StringBuilder();
        v2_2.append("视频名称匹配判断: getVideoName=\'");
        v2_2.append(p5);
        v2_2.append("\', videoName=\'");
        v2_2.append(p6);
        v2_2.append("\'");
        com.yunke.util.j.a(v1_1, v2_2.toString());
        if ((!android.text.TextUtils.isEmpty(p5)) || (!android.text.TextUtils.isEmpty(p6))) {
            if ((!android.text.TextUtils.isEmpty(p5)) && (!android.text.TextUtils.isEmpty(p6))) {
                boolean v5_1 = kotlin.jvm.internal.Intrinsics.areEqual(p5, p6);
                String v6_1 = v0_0.n();
                String v0_2 = new StringBuilder();
                v0_2.append("视频名称精确匹配结果: ");
                v0_2.append(v5_1);
                com.yunke.util.j.a(v6_1, v0_2.toString());
                return v5_1;
            } else {
                com.yunke.util.j.a(v0_0.n(), "其中一个视频名称为空，不匹配");
                return 0;
            }
        } else {
            com.yunke.util.j.a(v0_0.n(), "两个视频名称都为空，认为匹配");
            return 1;
        }
    }

    private final void R(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p4, int p5)
    {
        StringBuilder v0_1 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_1.setUserId(com.yunke.common.i.d().getUserId());
        v0_1.setTaskKey(p4.getTaskKey());
        v0_1.setDoStatus(p5);
        try {
            String v4_3 = com.yunke.common.net.d.with().O0(v0_1).execute();
            String v5_2 = com.yunke.helper.script.Script.a.n();
            String v1_0 = com.yunke.util.GsonUtils.a;
            String v4_5 = v1_0.d(v4_3.body());
            StringBuilder v0_2 = v1_0.d(v0_1);
            String v1_2 = new StringBuilder();
            v1_2.append("任务状态上报成功: ");
            v1_2.append(v4_5);
            v1_2.append("-----");
            v1_2.append(v0_2);
            com.yunke.util.j.a(v5_2, v1_2.toString());
            return;
        } catch (String v4_8) {
            String v5_4 = com.yunke.helper.script.Script.a.n();
            String v4_9 = v4_8.getMessage();
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("任务状态上报失败: ");
            v0_4.append(v4_9);
            com.yunke.util.j.c(v5_4, v0_4.toString());
            return;
        }
    }

    static synthetic void S(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 3;
        }
        p0.R(p1, p2);
        return;
    }

    private final void T(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p5)
    {
        if (!android.text.TextUtils.isEmpty(p5.getTaskKey())) {
            int v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            if (com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao$DefaultImpls.selectPrivateSendMessageInteractionByTaskKeyOne$default(com.yunke.repository.db.AppDB.Companion.get(v1_2).getWechatVideoCommentAggregateChatDao(), 0, p5.getTaskKey(), 1, 0) == null) {
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.S(this, p5, 0, 2, 0);
            }
        }
        return;
    }

    private final Object U(com.yunke.repository.db.table.AppInstanceModel p24, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p25, kotlin.coroutines.Continuation p26)
    {
        Object v2_0;
        int v1_1;
        if (!(p26 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$m)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$m(this, p26);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$m) p26);
            Object v2_8 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$m) p26).i;
            if ((v2_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$m) p26).i = (v2_8 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_59;
        int v10_16;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_5;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v13_4;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v22_0;
        int v10_18;
        int v10_1;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v6_20;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v12_7;
        String v11_2;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v4_19;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v4_1;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v12_9;
        int v1_2;
        String v11_4;
        int v1_21;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_13;
        int v15_1;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v13_12;
        String v11_6;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v12_12;
        Object v2_4;
        String v11_8;
        int v10_9;
        Object v2_5;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_17;
        int v14_1;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v4_8;
        int v18_0;
        int v18_1;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v13_1;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v12_0;
        String v5_7;
        int v18_3;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_1 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_0 = 1000;
        String v7_0 = 0;
        StringBuilder v8_0 = 0;
        String v9_0 = 1;
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.b);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论列表");
                v0_5 = p25;
                v10_1 = v2_0;
                v1_1.a = v10_1;
                v1_1.b = v0_5;
                v1_1.i = v9_0;
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v4_15 = v10_1.w(v1_1);
                if (v4_15 != v3_0) {
                    v4_1 = v0_5;
                    v0_1 = v4_15;
                    if (!((Boolean) v0_1).booleanValue()) {
                        v1_1.a = v10_1;
                        v1_1.b = v4_1;
                        v1_1.i = 2;
                        if (v10_1.a0(v5_0, v1_1) != v3_0) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入");
                            v1_1.a = v10_1;
                            v1_1.b = v4_1;
                            v1_1.i = 3;
                            v0_1 = v10_1.C(v1_1);
                            if (v0_1 != v3_0) {
                                v0_13 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                if (v0_13 != null) {
                                    v11_4 = v0_13.p();
                                    com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v12_4 = com.yunke.helper.script.Script.a.n();
                                    com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v13_6 = new StringBuilder();
                                    v13_6.append("进入消息列表---");
                                    v13_6.append(v11_4);
                                    com.yunke.util.j.a(v12_4, v13_6.toString());
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进行互动");
                                    v12_7 = v7_0;
                                    if (v12_7 >= v11_4) {
                                        v18_0 = v9_0;
                                        v1_1.a = v10_1;
                                        v1_1.b = v4_1;
                                        v0_17 = 0;
                                        v1_1.c = 0;
                                        v1_1.i = 20;
                                        v2_5 = v10_1.w(v1_1);
                                        if (v2_5 != v3_0) {
                                            if (!((Boolean) v2_5).booleanValue()) {
                                                v2_4 = 0;
                                                v1_1.a = v10_1;
                                                v1_1.b = v4_1;
                                                v1_1.i = 21;
                                                v5_0 = 1000;
                                                if (v10_1.a0(1000, v1_1) != v3_0) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "回复中");
                                                    v8_0 = v0_17;
                                                    v7_0 = v2_4;
                                                    v0_5 = v4_1;
                                                    v9_0 = v18_0;
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                        }
                                    } else {
                                        v1_1.a = v10_1;
                                        v1_1.b = v4_1;
                                        v1_1.c = v0_13;
                                        v1_1.e = v11_4;
                                        v1_1.f = v12_7;
                                        v1_1.i = 4;
                                        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v13_10 = v10_1.w(v1_1);
                                        if (v13_10 != v3_0) {
                                            v22_0 = v10_1;
                                            v10_9 = v0_13;
                                            v0_1 = v13_10;
                                            v13_4 = v1_1;
                                            v1_2 = v11_4;
                                            v11_2 = v4_1;
                                            v4_8 = v12_7;
                                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v12_8 = v22_0;
                                            if (!((Boolean) v0_1).booleanValue()) {
                                                int v19_0;
                                                int v1_29;
                                                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v6_22;
                                                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_16 = v10_9.o(v4_8);
                                                if (v0_16 != null) {
                                                    if (v0_16.isVisibleToUser()) {
                                                        int v14_7 = v0_16.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(v9_0));
                                                        if ((v14_7 != 0) && (!v14_7.isEmpty())) {
                                                            String v5_1 = v14_7.size();
                                                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v6_0 = v7_0;
                                                            while (v6_0 < v5_1) {
                                                                StringBuilder v8_23 = com.yunke.helper.script.Script.a.n();
                                                                String v7_12 = v14_7.size();
                                                                String v9_8 = ((com.yunke.rpa.uni.UiObject) v14_7.get(v6_0)).Q0();
                                                                Object v2_19 = new StringBuilder();
                                                                com.yunke.helper.script.Script v25_2 = v5_1;
                                                                v2_19.append("baseTextView====");
                                                                v2_19.append(v7_12);
                                                                v2_19.append("----");
                                                                v2_19.append(v6_0);
                                                                v2_19.append("----");
                                                                v2_19.append(v9_8);
                                                                com.yunke.util.j.a(v8_23, v2_19.toString());
                                                                v6_0++;
                                                                v5_1 = v25_2;
                                                                StringBuilder v8 = 0;
                                                            }
                                                            Object v2_3 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                            v2_3.element = "";
                                                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v6_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                            v6_2.element = "";
                                                            String v7_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                            v7_2.element = "";
                                                            String v5_3 = com.yunke.rpa.api.By.a;
                                                            StringBuilder v8_4 = v0_16.N(v5_3.X("com.tencent.mm:id/kbq").w0(1));
                                                            if (v8_4 != null) {
                                                                v2_3.element = v8_4.Q0();
                                                            }
                                                            StringBuilder v8_9 = v0_16.N(v5_3.X("com.tencent.mm:id/o7z").w0(1));
                                                            if (v8_9 != null) {
                                                                v6_2.element = v8_9.Q0();
                                                            }
                                                            StringBuilder v8_14 = v0_16.N(v5_3.X("com.tencent.mm:id/jt2").w0(1));
                                                            if (v8_14 != null) {
                                                                v7_2.element = v8_14.Q0();
                                                            }
                                                            int v1_5;
                                                            StringBuilder v8_16 = com.yunke.helper.script.Script.a;
                                                            String v9_2 = v8_16.n();
                                                            com.yunke.helper.script.Script v25_1 = v8_16;
                                                            StringBuilder v8_17 = v2_3.element;
                                                            Object v17_0 = v0_16;
                                                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_18 = v6_2.element;
                                                            v19_0 = v1_2;
                                                            int v1_4 = v7_2.element;
                                                            kotlin.jvm.internal.Ref$ObjectRef v20 = v6_2;
                                                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v6_4 = new StringBuilder();
                                                            kotlin.jvm.internal.Ref$ObjectRef v21 = v7_2;
                                                            v6_4.append("id===-----");
                                                            v6_4.append(v8_17);
                                                            v6_4.append("=====");
                                                            v6_4.append(v0_18);
                                                            v6_4.append("=====");
                                                            v6_4.append(v1_4);
                                                            com.yunke.util.j.a(v9_2, v6_4.toString());
                                                            if (!android.text.TextUtils.isEmpty(((CharSequence) v2_3.element))) {
                                                                v1_5 = v21;
                                                            } else {
                                                                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_24 = ((com.yunke.rpa.uni.UiObject) v14_7.get(0)).Q0();
                                                                v2_3.element = v0_24;
                                                                if (!android.text.TextUtils.isEmpty(((CharSequence) v0_24))) {
                                                                    int v1_15 = com.yunke.rpa.uni.BySelector.G(v5_3.n(((com.yunke.rpa.uni.UiObject) v14_7.get(0)).l().right, ((com.yunke.rpa.uni.UiObject) v14_7.get(0)).l().top, v17_0.l().right, v17_0.l().bottom).m("android.widget.TextView").w0(1), 0, 1, 0);
                                                                    if ((v1_15 != 0) && (!v1_15.isEmpty())) {
                                                                        v1_5 = v21;
                                                                        v1_5.element = ((com.yunke.rpa.uni.UiObject) v1_15.get(0)).Q0();
                                                                        if ((!android.text.TextUtils.isEmpty(((CharSequence) v2_3.element))) && (!android.text.TextUtils.isEmpty(((CharSequence) v1_5.element)))) {
                                                                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_35 = v25_1.n();
                                                                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v6_11 = v2_3.element;
                                                                            String v7_8 = v20.element;
                                                                            StringBuilder v8_20 = v1_5.element;
                                                                            String v9_5 = new StringBuilder();
                                                                            v9_5.append("进入消息列表---index---");
                                                                            v9_5.append(v4_8);
                                                                            v9_5.append("---");
                                                                            v15_1 = v19_0;
                                                                            v9_5.append(v15_1);
                                                                            v9_5.append("---");
                                                                            v9_5.append(v6_11);
                                                                            v9_5.append("---");
                                                                            v9_5.append(v7_8);
                                                                            v9_5.append("--");
                                                                            v9_5.append(v8_20);
                                                                            com.yunke.util.j.a(v0_35, v9_5.toString());
                                                                            String v5_4 = v17_0;
                                                                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_40 = v5_4.N(v5_3.R0(((String) v2_3.element)).w0(1));
                                                                            if (v0_40 != null) {
                                                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_3.element, v11_2.getThirdFriendNickName())) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_5.element, v11_2.getComment()))) {
                                                                                    v0_13 = v10_9;
                                                                                    com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v6_17 = v11_2;
                                                                                    int v1_20 = v12_8;
                                                                                    int v19_1 = v15_1;
                                                                                    String v5_5 = v25_1.n();
                                                                                    String v7_10 = v6_17.getThirdFriendNickName();
                                                                                    Object v2_6 = v2_3.element;
                                                                                    StringBuilder v8_22 = new StringBuilder();
                                                                                    v8_22.append("发送内容不一致");
                                                                                    v8_22.append(v7_10);
                                                                                    v8_22.append("---name");
                                                                                    v8_22.append(v2_6);
                                                                                    com.yunke.util.j.a(v5_5, v8_22.toString());
                                                                                    v10_1 = v1_20;
                                                                                    v12_9 = v6_17;
                                                                                    v1_21 = v19_1;
                                                                                    if (v4_8 != (v1_21 - 1)) {
                                                                                        v11_4 = v1_21;
                                                                                        v18_1 = 1;
                                                                                        v1_1 = v13_4;
                                                                                        v4_1 = v12_9;
                                                                                        v9_0 = v18_1;
                                                                                        v7_0 = 0;
                                                                                        v8_0 = 0;
                                                                                        v12_7 = (v4_8 + 1);
                                                                                    } else {
                                                                                        v13_4.a = v10_1;
                                                                                        v13_4.b = v12_9;
                                                                                        v13_4.c = 0;
                                                                                        v13_4.i = 19;
                                                                                        v0_1 = v10_1.X(v0_13, v13_4);
                                                                                        if (v0_1 != v3_0) {
                                                                                            v4_1 = v12_9;
                                                                                            v1_1 = v13_4;
                                                                                            if (((Boolean) v0_1).booleanValue()) {
                                                                                                v18_0 = 1;
                                                                                            } else {
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if ((!v0_40.isClickable()) || (!v0_40.isEnabled())) {
                                                                                        v13_4.a = v12_8;
                                                                                        v13_4.b = v11_2;
                                                                                        v13_4.c = v10_9;
                                                                                        v13_4.d = v5_4;
                                                                                        v13_4.e = v15_1;
                                                                                        v13_4.f = v4_8;
                                                                                        v13_4.i = 12;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v0_40, 0, 0, v13_4, 3, 0) != v3_0) {
                                                                                            v12_0 = v10_9;
                                                                                            v14_1 = v12_8;
                                                                                            v11_8 = v5_4;
                                                                                            v1_1 = v13_4;
                                                                                            v10_18 = v15_1;
                                                                                            v13_1 = v11_2;
                                                                                            v15_1 = v10_18;
                                                                                            v10_9 = v12_0;
                                                                                            v1_1.a = v14_1;
                                                                                            v1_1.b = v13_1;
                                                                                            v1_1.c = v10_9;
                                                                                            v1_1.d = v11_8;
                                                                                            v1_1.e = v15_1;
                                                                                            v1_1.f = v4_8;
                                                                                            v1_1.i = 13;
                                                                                            if (v14_1.a0(1000, v1_1) != v3_0) {
                                                                                                v12_12 = v10_9;
                                                                                                v10_16 = v15_1;
                                                                                                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v0_44 = v13_1.getVideoName();
                                                                                                v1_1.a = v14_1;
                                                                                                v1_1.b = v13_1;
                                                                                                v1_1.c = v12_12;
                                                                                                v1_1.d = v11_8;
                                                                                                v1_1.e = v10_16;
                                                                                                v1_1.f = v4_8;
                                                                                                v1_1.i = 14;
                                                                                                v0_1 = v14_1.f0(v0_44, v1_1);
                                                                                                if (v0_1 != v3_0) {
                                                                                                    v5_7 = v13_1;
                                                                                                    v6_20 = v14_1;
                                                                                                    if (!((Boolean) v0_1).booleanValue()) {
                                                                                                        v1_1.a = v6_20;
                                                                                                        v1_1.b = v5_7;
                                                                                                        v1_1.c = v12_12;
                                                                                                        v1_1.d = 0;
                                                                                                        v1_1.e = v10_16;
                                                                                                        v1_1.f = v4_8;
                                                                                                        v1_1.i = 17;
                                                                                                        v0_1 = v6_20.w(v1_1);
                                                                                                        if (v0_1 != v3_0) {
                                                                                                            v13_12 = v6_20;
                                                                                                            v11_6 = v12_12;
                                                                                                            v12_9 = v5_7;
                                                                                                            if (!((Boolean) v0_1).booleanValue()) {
                                                                                                                v1_1.a = v13_12;
                                                                                                                v1_1.b = v12_9;
                                                                                                                v1_1.c = v11_6;
                                                                                                                v1_1.e = v10_16;
                                                                                                                v1_1.f = v4_8;
                                                                                                                v1_1.i = 18;
                                                                                                                if (v13_12.P(v1_1) != v3_0) {
                                                                                                                    v13_4 = v1_1;
                                                                                                                    v1_21 = v10_16;
                                                                                                                    v10_1 = v13_12;
                                                                                                                    v0_13 = v11_6;
                                                                                                                } else {
                                                                                                                }
                                                                                                            } else {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                            }
                                                                                                        } else {
                                                                                                        }
                                                                                                    } else {
                                                                                                        v1_1.a = v6_20;
                                                                                                        v1_1.b = v5_7;
                                                                                                        v1_1.c = v11_8;
                                                                                                        v0_59 = 0;
                                                                                                        v1_1.d = 0;
                                                                                                        v1_1.i = 15;
                                                                                                        if (v6_20.P(v1_1) != v3_0) {
                                                                                                            v4_19 = v11_8;
                                                                                                            v1_1.a = v0_59;
                                                                                                            v1_1.b = v0_59;
                                                                                                            v1_1.c = v0_59;
                                                                                                            v1_1.i = 16;
                                                                                                            if (v6_20.i0(v4_19, v5_7, v1_1) != v3_0) {
                                                                                                                v18_3 = 1;
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_3);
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
                                                                                    } else {
                                                                                        v0_40.s();
                                                                                        v14_1 = v12_8;
                                                                                        v1_1 = v13_4;
                                                                                        v13_1 = v11_2;
                                                                                        v11_8 = v5_4;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                if (v4_8 != (v15_1 - 1)) {
                                                                                    v0_13 = v10_9;
                                                                                    v6_22 = v11_2;
                                                                                    v1_29 = v12_8;
                                                                                    v19_0 = v15_1;
                                                                                } else {
                                                                                    v13_4.a = v12_8;
                                                                                    v13_4.b = v11_2;
                                                                                    v13_4.c = 0;
                                                                                    v13_4.i = 11;
                                                                                    v0_1 = v12_8.X(v10_9, v13_4);
                                                                                    if (v0_1 != v3_0) {
                                                                                        v4_1 = v11_2;
                                                                                        v10_1 = v12_8;
                                                                                        v1_1 = v13_4;
                                                                                        if (((Boolean) v0_1).booleanValue()) {
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            v0_13 = v10_9;
                                                                            v6_22 = v11_2;
                                                                            v1_29 = v12_8;
                                                                            if (v4_8 == (v19_0 - 1)) {
                                                                                v13_4.a = v1_29;
                                                                                v13_4.b = v6_22;
                                                                                v13_4.c = 0;
                                                                                v13_4.i = 10;
                                                                                v0_1 = v1_29.X(v0_13, v13_4);
                                                                                if (v0_1 != v3_0) {
                                                                                    v10_1 = v1_29;
                                                                                    v4_1 = v6_22;
                                                                                    v1_1 = v13_4;
                                                                                    if (((Boolean) v0_1).booleanValue()) {
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        }
                                                                        v18_1 = 1;
                                                                        v10_1 = v1_29;
                                                                        v12_9 = v6_22;
                                                                        v11_4 = v19_0;
                                                                    } else {
                                                                        if (v4_8 == (v19_0 - 1)) {
                                                                            v13_4.a = v12_8;
                                                                            v13_4.b = v11_2;
                                                                            v13_4.c = 0;
                                                                            v13_4.i = 9;
                                                                            v0_1 = v12_8.X(v10_9, v13_4);
                                                                            if (v0_1 != v3_0) {
                                                                                v4_1 = v11_2;
                                                                                v10_1 = v12_8;
                                                                                v1_1 = v13_4;
                                                                                if (((Boolean) v0_1).booleanValue()) {
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                }
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (v4_8 == (v19_0 - 1)) {
                                                                        v13_4.a = v12_8;
                                                                        v13_4.b = v11_2;
                                                                        v13_4.c = 0;
                                                                        v13_4.i = 8;
                                                                        v0_1 = v12_8.X(v10_9, v13_4);
                                                                        if (v0_1 != v3_0) {
                                                                            v4_1 = v11_2;
                                                                            v10_1 = v12_8;
                                                                            v1_1 = v13_4;
                                                                            if (((Boolean) v0_1).booleanValue()) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                }
                                                                v0_13 = v10_9;
                                                                v6_22 = v11_2;
                                                                v1_29 = v12_8;
                                                            }
                                                        } else {
                                                            v19_0 = v1_2;
                                                            v0_13 = v10_9;
                                                            v6_22 = v11_2;
                                                            v1_29 = v12_8;
                                                            if (v4_8 == (v19_0 - 1)) {
                                                                v13_4.a = v1_29;
                                                                v13_4.b = v6_22;
                                                                v13_4.c = 0;
                                                                v13_4.i = 7;
                                                                v0_1 = v1_29.X(v0_13, v13_4);
                                                                if (v0_1 != v3_0) {
                                                                    v10_1 = v1_29;
                                                                    v4_1 = v6_22;
                                                                    v1_1 = v13_4;
                                                                    if (((Boolean) v0_1).booleanValue()) {
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (v4_8 != (v1_2 - 1)) {
                                                            v19_0 = v1_2;
                                                            v18_1 = v9_0;
                                                            v0_13 = v10_9;
                                                            v6_22 = v11_2;
                                                            v1_29 = v12_8;
                                                        } else {
                                                            v13_4.a = v12_8;
                                                            v13_4.b = v11_2;
                                                            v13_4.c = v8_0;
                                                            v13_4.i = 6;
                                                            v0_1 = v12_8.X(v10_9, v13_4);
                                                            if (v0_1 != v3_0) {
                                                                v4_1 = v11_2;
                                                                v10_1 = v12_8;
                                                                v1_1 = v13_4;
                                                                if (((Boolean) v0_1).booleanValue()) {
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_0);
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (v4_8 != (v1_2 - 1)) {
                                                    } else {
                                                        v13_4.a = v12_8;
                                                        v13_4.b = v11_2;
                                                        v13_4.c = v8_0;
                                                        v13_4.i = 5;
                                                        v0_1 = v12_8.X(v10_9, v13_4);
                                                        if (v0_1 != v3_0) {
                                                            v4_1 = v11_2;
                                                            v10_1 = v12_8;
                                                            v1_1 = v13_4;
                                                            if (((Boolean) v0_1).booleanValue()) {
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_0);
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_0);
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_0);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_0);
                    }
                } else {
                }
            case 1:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_8 = v1_1.f;
                int v10_8 = v1_1.e;
                String v11_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v12_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v13_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v22_0 = v13_3;
                v13_4 = v1_1;
                v1_2 = v10_8;
                v10_9 = v11_1;
                v11_2 = v12_2;
                break;
            case 5:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 10:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 11:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 12:
                v4_8 = v1_1.f;
                v10_18 = v1_1.e;
                v11_8 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_0 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v14_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 13:
                v4_8 = v1_1.f;
                v10_16 = v1_1.e;
                v11_8 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_12 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v14_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 14:
                v4_8 = v1_1.f;
                v10_16 = v1_1.e;
                v11_8 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_12 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v14_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 15:
                v4_19 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v5_7 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v6_20 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_59 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v18_3 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_3);
            case 17:
                v4_8 = v1_1.f;
                v10_16 = v1_1.e;
                v11_6 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_9 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v13_12 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 18:
                v4_8 = v1_1.f;
                v10_16 = v1_1.e;
                v11_6 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_9 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v13_12 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 19:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 20:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v2_5 = v0_1;
                v0_17 = 0;
                v18_0 = 1;
                break;
            case 21:
                v4_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v2_4 = 0;
                v0_17 = 0;
                v18_0 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    static synthetic Object V(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.U(p1, p2, p3);
    }

    private final Object W(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object X(com.yunke.rpa.uni.UiObject p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$n v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$n)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$n(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$n) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$n) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$n) p7).d = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1;
        String v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.d = 1;
            v7_1 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(p6, com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.b, v0_2);
            if (v7_1 != v1_1) {
                v6_1 = ((Boolean) v7_1).booleanValue();
                v0_2.a = v6_1;
                v0_2.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(1300, v0_2) == v1_1) {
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
                    v6_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6_1);
    }

    private final Object Z(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p11, kotlin.coroutines.Continuation p12)
    {
        android.app.Application v0_4;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$p)) {
            v0_4 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$p(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$p) p12);
            Class v1_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$p) p12).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$p) p12).d = (v1_5 - -2147483648);
            }
        }
        android.content.Intent v12_1 = v0_4.b;
        Class v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_1 = v0_4.d;
        if (v2_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v0_4.a = p11;
            v0_4.d = 1;
            v12_1 = com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat.a.o(v0_4);
            if (v12_1 == v1_4) {
                return v1_4;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p11 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            }
        }
        if (((Boolean) v12_1).booleanValue()) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测到发送频繁，需要上报限制信息");
            if (!android.text.TextUtils.isEmpty(p11.getId())) {
                android.app.Application v0_7 = new com.yunke.repository.model.WechatVideoMessageAnalysisModel(0, 0, 0, 0, 0, 31, 0);
                v0_7.setType(kotlin.coroutines.jvm.internal.Boxing.boxInt(25));
                v0_7.setMsgId(p11.getId());
                Class v1_8 = new com.yunke.repository.model.ChatMessageModel(0, 0, 0, 0, 0, 0, 63, 0);
                v1_8.setThirdUserId(p11.getThirdUserId());
                v1_8.setThirdUserNickName(p11.getThirdUserNickName());
                v1_8.setThirdFriendId(p11.getThirdFriendId());
                v1_8.setThirdFriendNickName(p11.getThirdFriendNickName());
                int v2_5 = new com.yunke.repository.model.ChatMessageItemModel(0, 0, 0, 7, 0);
                v2_5.setContent("你今天发送私信过于频繁，可能过度打扰其他用户，请明天再试。");
                v1_8.setMsgs(kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.listOf(v2_5)));
                v0_7.setChats(kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.listOf(v1_8)));
                android.content.Intent v12_17 = new android.content.Intent();
                v12_17.putExtra("type", 79);
                v12_17.putExtra("body", com.yunke.util.GsonUtils.a.d(v0_7));
                v12_17.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
                com.yunke.helper.UiApp.mContext.startService(v12_17);
            } else {
                return kotlin.Unit.INSTANCE;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object a(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w(p1);
    }

    private final Object a0(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$q v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$q)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$q(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$q) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$q) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$q) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object b(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.A(p1);
    }

    public static final synthetic Object c(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C(p1);
    }

    public static synthetic Object c0(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.b0(p1, p2, p3);
    }

    public static final synthetic Object d(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.F(p1, p2, p3);
    }

    private final Object d0(String p13, com.yunke.repository.db.table.AppInstanceModel p14, kotlin.coroutines.Continuation p15)
    {
        Object v14_32;
        if (!(p15 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$s)) {
            v14_32 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$s(this, p15);
        } else {
            v14_32 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$s) p15);
            Object v0_21 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$s) p15).f;
            if ((v0_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$s) p15).f = (v0_21 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$s v3 = v14_32;
        Object v1_9;
        Object v1_0;
        Object v0_15;
        Boolean v13_15;
        Object v0_6;
        Boolean v13_6;
        Object v14_2;
        Object v0_2;
        Boolean v13_2;
        Object v14_1 = v3.d;
        Object v15_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_1);
                v14_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) new com.google.gson.Gson().fromJson(p13, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel));
                if (v14_2 != null) {
                    v3.a = this;
                    v3.b = p13;
                    v3.c = v14_2;
                    v3.f = 1;
                    if (this.W(v3) != v15_1) {
                        v0_6 = this;
                        Object v1_7 = com.yunke.helper.script.Script.a.n();
                        int v2_1 = new StringBuilder();
                        v2_1.append("视频号互动回复实体---");
                        v2_1.append(p13);
                        com.yunke.util.j.a(v1_7, v2_1.toString());
                        v3.a = v0_6;
                        v3.b = v14_2;
                        v3.c = 0;
                        v3.f = 2;
                        Boolean v13_12 = v0_6.w(v3);
                        if (v13_12 != v15_1) {
                            v14_1 = v13_12;
                            v13_6 = v14_2;
                            if (!((Boolean) v14_1).booleanValue()) {
                                v3.a = v0_6;
                                v3.b = v13_6;
                                v3.f = 3;
                                v14_1 = v0_6.D(v13_6, v3);
                                if (v14_1 != v15_1) {
                                    v1_0 = v0_6;
                                    v0_2 = v13_6;
                                    v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v14_1);
                                    Object v14_9 = kotlinx.coroutines.Dispatchers.getMain();
                                    int v2_3 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$t(v13_2, 0);
                                    v3.a = v1_0;
                                    v3.b = v0_2;
                                    v3.c = v13_2;
                                    v3.f = 4;
                                    if (kotlinx.coroutines.BuildersKt.withContext(v14_9, v2_3, v3) != v15_1) {
                                        v3.a = v1_0;
                                        v3.b = v0_2;
                                        v3.c = v13_2;
                                        v3.f = 5;
                                        v14_1 = com.yunke.helper.script.util.WechatScriptUtil.a.a0(v3);
                                        if (v14_1 != v15_1) {
                                            if (((Boolean) v14_1).booleanValue()) {
                                                v3.a = v1_0;
                                                v3.b = v0_2;
                                                v3.c = v13_2;
                                                v3.f = 7;
                                                v14_1 = v1_0.w(v3);
                                                if (v14_1 != v15_1) {
                                                    if (!((Boolean) v14_1).booleanValue()) {
                                                        v3.a = v1_0;
                                                        v3.b = v0_2;
                                                        v3.c = v13_2;
                                                        v3.f = 8;
                                                        if (v1_0.a0(3000, v3) != v15_1) {
                                                            v3.a = v1_0;
                                                            v3.b = v0_2;
                                                            v3.c = v13_2;
                                                            v3.f = 9;
                                                            v14_1 = v1_0.w(v3);
                                                            if (v14_1 != v15_1) {
                                                                Object v9 = v0_2;
                                                                Object v10 = v1_0;
                                                                if (!((Boolean) v14_1).booleanValue()) {
                                                                    Object v1_8;
                                                                    if (v13_2 == null) {
                                                                        v1_8 = 0;
                                                                    } else {
                                                                        v1_8 = v13_2.getIndex();
                                                                    }
                                                                    v3.a = v10;
                                                                    v3.b = v9;
                                                                    v3.c = v13_2;
                                                                    v3.f = 10;
                                                                    v14_1 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v1_8, 0, v3, 2, 0);
                                                                    if (v14_1 != v15_1) {
                                                                        v0_15 = v9;
                                                                        v1_9 = v10;
                                                                        if (((Boolean) v14_1).booleanValue()) {
                                                                            v3.a = v1_9;
                                                                            v3.b = v0_15;
                                                                            v3.c = v13_2;
                                                                            v3.f = 11;
                                                                            v14_1 = v1_9.w(v3);
                                                                            if (v14_1 != v15_1) {
                                                                                if (!((Boolean) v14_1).booleanValue()) {
                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                                                    v3.a = v1_9;
                                                                                    v3.b = v0_15;
                                                                                    v3.c = v13_2;
                                                                                    v3.f = 12;
                                                                                    v14_1 = v1_9.E(v3);
                                                                                    if (v14_1 != v15_1) {
                                                                                        Object v14_34 = ((com.yunke.repository.model.TiktokSendActionModel) v14_1);
                                                                                        if (!android.text.TextUtils.isEmpty(v14_34.getId())) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_15.getThirdUserId(), v14_34.getId())) {
                                                                                                v3.a = v1_9;
                                                                                                v3.b = v0_15;
                                                                                                v3.c = v13_2;
                                                                                                v3.f = 13;
                                                                                                v14_1 = v1_9.w(v3);
                                                                                                if (v14_1 != v15_1) {
                                                                                                    if (!((Boolean) v14_1).booleanValue()) {
                                                                                                        v3.a = v1_9;
                                                                                                        v3.b = v0_15;
                                                                                                        v3.c = v13_2;
                                                                                                        v3.f = 14;
                                                                                                        v14_1 = v1_9.g0(v3);
                                                                                                        if (v14_1 != v15_1) {
                                                                                                            if (((Boolean) v14_1).booleanValue()) {
                                                                                                                v3.a = v1_9;
                                                                                                                v3.b = v0_15;
                                                                                                                v3.c = v13_2;
                                                                                                                v3.f = 16;
                                                                                                                v14_1 = v1_9.w(v3);
                                                                                                                if (v14_1 != v15_1) {
                                                                                                                    if (!((Boolean) v14_1).booleanValue()) {
                                                                                                                        v3.a = v1_9;
                                                                                                                        v3.b = v0_15;
                                                                                                                        v3.c = v13_2;
                                                                                                                        v3.f = 17;
                                                                                                                        v14_1 = v1_9.k0(v3);
                                                                                                                        if (v14_1 != v15_1) {
                                                                                                                            if (((Boolean) v14_1).booleanValue()) {
                                                                                                                                v3.a = v1_9;
                                                                                                                                v3.b = v0_15;
                                                                                                                                v3.c = v13_2;
                                                                                                                                v3.f = 18;
                                                                                                                                v14_1 = v1_9.w(v3);
                                                                                                                                if (v14_1 != v15_1) {
                                                                                                                                    Object v14_53 = v13_2;
                                                                                                                                    v13_15 = v1_9;
                                                                                                                                    Object v1_12 = v0_15;
                                                                                                                                    if (!((Boolean) v14_1).booleanValue()) {
                                                                                                                                        v3.a = v13_15;
                                                                                                                                        v3.b = 0;
                                                                                                                                        v3.c = 0;
                                                                                                                                        v3.f = 19;
                                                                                                                                        if (v13_15.h0(v14_53, v1_12, v3) != v15_1) {
                                                                                                                                            v3.a = 0;
                                                                                                                                            v3.f = 20;
                                                                                                                                            if (v13_15.A(v3) != v15_1) {
                                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                                            } else {
                                                                                                                                                return v15_1;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            return v15_1;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    return v15_1;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return v15_1;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v15_1;
                                                                                                                }
                                                                                                            } else {
                                                                                                                v3.a = v1_9;
                                                                                                                v3.b = v0_15;
                                                                                                                v3.c = v13_2;
                                                                                                                v3.f = 15;
                                                                                                                v14_1 = v1_9.g0(v3);
                                                                                                                if (v14_1 != v15_1) {
                                                                                                                    if (((Boolean) v14_1).booleanValue()) {
                                                                                                                    } else {
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v15_1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v15_1;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                    }
                                                                                                } else {
                                                                                                    return v15_1;
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "不一致");
                                                                                                v1_9.x(v0_15, 0, 0);
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                            }
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                        }
                                                                                    } else {
                                                                                        return v15_1;
                                                                                    }
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                }
                                                                            } else {
                                                                                return v15_1;
                                                                            }
                                                                        } else {
                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                        return v15_1;
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                return v15_1;
                                                            }
                                                        } else {
                                                            return v15_1;
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                    return v15_1;
                                                }
                                            } else {
                                                com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                                com.yunke.rpa.api.By.a.U();
                                                v3.a = 0;
                                                v3.b = 0;
                                                v3.c = 0;
                                                v3.f = 6;
                                                if (v1_0.a0(1000, v3) != v15_1) {
                                                } else {
                                                    return v15_1;
                                                }
                                            }
                                        } else {
                                            return v15_1;
                                        }
                                    } else {
                                        return v15_1;
                                    }
                                } else {
                                    return v15_1;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            return v15_1;
                        }
                    } else {
                        return v15_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                Boolean v13_9 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.c);
                Object v0_9 = ((String) v3.b);
                Object v1_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                v14_2 = v13_9;
                p13 = v0_9;
                v0_6 = v1_5;
                break;
            case 2:
                v13_6 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v0_6 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 3:
                v13_6 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v0_6 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 4:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 5:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 7:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 8:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 9:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 10:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 11:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 12:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 13:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 14:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 15:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 16:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 17:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 18:
                v13_2 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v3.b);
                v1_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 19:
                v13_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v14_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final synthetic Object e(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.I(p1, p2);
    }

    static synthetic Object e0(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.d0(p1, p2, p3);
    }

    public static final synthetic Object f(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.K(p1, p2, p3);
    }

    private final Object f0(String p20, kotlin.coroutines.Continuation p21)
    {
        Object v2_1;
        if (!(p21 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$u)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$u(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$u) p21);
            Object v3_56 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$u) p21).g;
            if ((v3_56 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$u) p21).g = (v3_56 - -2147483648);
            }
        }
        StringBuilder v6_0 = v2_1;
        Object v3_1;
        Object v3_3;
        int v18;
        Object v1_2;
        int v15_0;
        Object v3_23;
        long v5_15;
        long v17_0;
        Object v3_8;
        long v4_0;
        Object v1_26;
        long v5_1;
        long v4_19;
        Object v13_1;
        long v4_3;
        long v10_3;
        long v5_4;
        int v14_0;
        Object v2_5;
        int v14_1;
        Object v3_32;
        long v11_1;
        long v4_7;
        long v10_7;
        int v14_3;
        long v5_8;
        long v4_26;
        Object v1_1 = v6_0.e;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7_0 = "com.tencent.mm:id/o45";
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_0.a = this;
                v1_2 = p20;
                v6_0.b = p20;
                v6_0.g = 1;
                if (this.a0(2500, v6_0) != v2_2) {
                    v10_7 = this;
                    v3_3 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v3_3.element = "";
                    long v11_7 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").w("赞");
                    v6_0.a = v10_7;
                    v6_0.b = v1_2;
                    v6_0.c = v3_3;
                    v6_0.g = 2;
                    long v11_8 = v11_7.l0(1000, v6_0);
                    if (v11_8 != v2_2) {
                        v4_3 = v1_2;
                        v5_4 = v10_7;
                        v1_1 = v11_8;
                        if (((com.yunke.rpa.uni.UiObject) v1_1) != null) {
                            v17_0 = "com.tencent.mm:id/o45";
                            v14_0 = "android.widget.EditText";
                            com.yunke.rpa.api.By.a.f();
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回下");
                            v6_0.a = v5_4;
                            v6_0.b = v4_3;
                            v6_0.c = v3_3;
                            v6_0.g = 12;
                            if (v5_4.a0(1500, v6_0) != v2_2) {
                                v6_0.a = v5_4;
                                v6_0.b = v4_3;
                                v6_0.c = v3_3;
                                v15_0 = 0;
                                v6_0.d = 0;
                                v6_0.g = 13;
                                if (v5_4.a0(2000, v6_0) != v2_2) {
                                    Object v1_40 = v3_3;
                                    long v10_12 = v4_3;
                                    long v11_11 = v5_4;
                                    Object v3_46 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/rrf").w0(1);
                                    v6_0.a = v11_11;
                                    v6_0.b = v10_12;
                                    v6_0.c = v1_40;
                                    v6_0.g = 14;
                                    Object v3_47 = com.yunke.rpa.uni.BySelector.m0(v3_46, 0, v6_0, 1, 0);
                                    if (v3_47 != v2_2) {
                                        v3_1 = v1_40;
                                        v1_1 = v3_47;
                                        v4_0 = v10_12;
                                        v5_1 = v11_11;
                                        if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                            v6_0.a = v5_1;
                                            v6_0.b = v4_0;
                                            v6_0.c = v3_1;
                                            v6_0.g = 15;
                                            if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(2000, v6_0) != v2_2) {
                                                Object v1_44 = v3_1;
                                                long v10_13 = v4_0;
                                                long v11_12 = v5_1;
                                                Object v3_50 = com.yunke.rpa.api.By.a.q(v14_0).w0(1);
                                                v6_0.a = v11_12;
                                                v6_0.b = v10_13;
                                                v6_0.c = v1_44;
                                                v6_0.g = 16;
                                                Object v3_52 = com.yunke.rpa.uni.BySelector.m0(v3_50, 0, v6_0, 1, 0);
                                                if (v3_52 != v2_2) {
                                                    v3_1 = v1_44;
                                                    v1_1 = v3_52;
                                                    v4_0 = v10_13;
                                                    v5_1 = v11_12;
                                                    if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                                        Object v1_53 = v3_1;
                                                        long v10_14 = v4_0;
                                                        long v11_13 = v5_1;
                                                        Object v3_55 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/aa9").w0(1);
                                                        v6_0.a = v11_13;
                                                        v6_0.b = v10_14;
                                                        v6_0.c = v1_53;
                                                        v6_0.g = 18;
                                                        Object v3_57 = com.yunke.rpa.uni.BySelector.m0(v3_55, 0, v6_0, 1, 0);
                                                        if (v3_57 != v2_2) {
                                                            v3_32 = v1_53;
                                                            v1_1 = v3_57;
                                                            v4_26 = v10_14;
                                                            v5_15 = v11_13;
                                                            if (((com.yunke.rpa.uni.UiObject) v1_1) != null) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进到了视频播放页，可以去查看标题了");
                                                            }
                                                            v7_0 = v17_0;
                                                            Object v1_59 = com.yunke.rpa.api.By.a.X(v7_0).w0(1);
                                                            v6_0.a = v5_15;
                                                            v6_0.b = v4_26;
                                                            v6_0.c = v3_32;
                                                            v6_0.g = 19;
                                                            v1_1 = v1_59.l0(1000, v6_0);
                                                            if (v1_1 != v2_2) {
                                                                Object v1_60 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                if (v1_60 == null) {
                                                                    v14_3 = v15_0;
                                                                    if (v14_3 == 0) {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "1没找到标题view");
                                                                    }
                                                                    if (!android.text.TextUtils.isEmpty(((CharSequence) v3_32.element))) {
                                                                        if (!android.text.TextUtils.isEmpty(((CharSequence) v3_32.element))) {
                                                                        } else {
                                                                            v6_0.a = v5_15;
                                                                            v6_0.b = v4_26;
                                                                            v6_0.c = v3_32;
                                                                            v6_0.g = 23;
                                                                            if (v5_15.a0(2000, v6_0) != v2_2) {
                                                                                Object v1_84 = com.yunke.rpa.api.By.a;
                                                                                int v7_31 = v1_84.X(v7_0).w0(1).P(1000);
                                                                                if (v7_31 == 0) {
                                                                                } else {
                                                                                    v3_32.element = v7_31.Q0();
                                                                                    v1_84.f();
                                                                                    v6_0.a = v5_15;
                                                                                    v6_0.b = v4_26;
                                                                                    v6_0.c = v3_32;
                                                                                    v6_0.g = 24;
                                                                                    if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(500, v6_0) != v2_2) {
                                                                                        v2_5 = v3_32;
                                                                                        v3_23 = v4_26;
                                                                                        v4_19 = v5_15;
                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了标题，等待500毫秒，返回");
                                                                                        v5_15 = v4_19;
                                                                                        v4_26 = v3_23;
                                                                                        v3_32 = v2_5;
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v6_0.a = v5_15;
                                                                        v6_0.b = v4_26;
                                                                        v6_0.c = v3_32;
                                                                        v6_0.g = 21;
                                                                        if (v5_15.a0(2000, v6_0) != v2_2) {
                                                                            Object v1_74 = com.yunke.rpa.api.By.a;
                                                                            int v8_15 = v1_74.X(v7_0).w0(1).P(1000);
                                                                            if (v8_15 == 0) {
                                                                            } else {
                                                                                v3_32.element = v8_15.Q0();
                                                                                v1_74.f();
                                                                                v6_0.a = v5_15;
                                                                                v6_0.b = v4_26;
                                                                                v6_0.c = v3_32;
                                                                                v6_0.g = 22;
                                                                                if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(500, v6_0) != v2_2) {
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了标题，等待500毫秒，返回");
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    v3_32.element = v1_60.Q0();
                                                                    com.yunke.rpa.api.By.a.f();
                                                                    v6_0.a = v5_15;
                                                                    v6_0.b = v4_26;
                                                                    v6_0.c = v3_32;
                                                                    v6_0.g = 20;
                                                                    if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(2000, v6_0) != v2_2) {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了标题，等待2秒，返回");
                                                                        v14_3 = kotlin.Unit.INSTANCE;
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
                                                        com.yunke.rpa.api.By.a.f();
                                                        v6_0.a = v5_1;
                                                        v6_0.b = v4_0;
                                                        v6_0.c = v3_1;
                                                        v6_0.g = 17;
                                                        if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(2000, v6_0) != v2_2) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了输入框，返回下2");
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
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了数据分析");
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
                            v6_0.a = v5_4;
                            v6_0.b = v4_3;
                            v6_0.c = v3_3;
                            v6_0.g = 3;
                            if (v5_4.a0(4000, v6_0) != v2_2) {
                                v10_3 = v4_3;
                                v11_1 = v5_4;
                                Object v1_11 = v3_3;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到赞控件");
                                Object v3_28 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                v6_0.a = v11_1;
                                v6_0.b = v10_3;
                                v6_0.c = v1_11;
                                v6_0.g = 4;
                                v17_0 = "com.tencent.mm:id/o45";
                                v18 = "android.widget.EditText";
                                v14_1 = 2500;
                                Object v3_29 = com.yunke.rpa.uni.BySelector.m0(v3_28, 0, v6_0, 1, 0);
                                if (v3_29 != v2_2) {
                                    v3_3 = v1_11;
                                    v1_1 = v3_29;
                                    v4_3 = v10_3;
                                    v5_4 = v11_1;
                                    if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                        v14_0 = v18;
                                        long v10_11 = v3_3;
                                        long v11_10 = v4_3;
                                        Object v1_31 = v5_4;
                                        Object v3_41 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/d4v").w0(1);
                                        v6_0.a = v1_31;
                                        v6_0.b = v11_10;
                                        v6_0.c = v10_11;
                                        v6_0.d = v1_31;
                                        v6_0.g = 10;
                                        Object v3_42 = com.yunke.rpa.uni.BySelector.m0(v3_41, 0, v6_0, 1, 0);
                                        if (v3_42 != v2_2) {
                                            v13_1 = v1_31;
                                            v4_7 = v10_11;
                                            v5_8 = v11_10;
                                            v1_1 = v3_42;
                                            v3_8 = v13_1;
                                            if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                                v3_3 = v4_7;
                                                v4_3 = v5_8;
                                                v5_4 = v13_1;
                                            } else {
                                                com.yunke.rpa.api.By.a.f();
                                                v6_0.a = v13_1;
                                                v6_0.b = v5_8;
                                                v6_0.c = v4_7;
                                                v6_0.d = 0;
                                                v6_0.g = 11;
                                                if (v3_8.a0(2000, v6_0) != v2_2) {
                                                    v3_3 = v4_7;
                                                    v4_3 = v5_8;
                                                    v5_4 = v13_1;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "还在评论列表页，返回下");
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        com.yunke.rpa.api.By.a.f();
                                        v6_0.a = v5_4;
                                        v6_0.b = v4_3;
                                        v6_0.c = v3_3;
                                        v6_0.g = 5;
                                        if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(v14_1, v6_0) != v2_2) {
                                            Object v1_16 = v3_3;
                                            long v10_9 = v4_3;
                                            long v11_9 = v5_4;
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了输入框，返回下");
                                            v14_0 = v18;
                                            Object v3_36 = com.yunke.rpa.api.By.a.q(v14_0).w0(1);
                                            v6_0.a = v11_9;
                                            v6_0.b = v10_9;
                                            v6_0.c = v1_16;
                                            v6_0.g = 6;
                                            Object v3_37 = com.yunke.rpa.uni.BySelector.m0(v3_36, 0, v6_0, 1, 0);
                                            if (v3_37 != v2_2) {
                                                v3_3 = v1_16;
                                                v1_1 = v3_37;
                                                v4_3 = v10_9;
                                                v5_4 = v11_9;
                                                if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                                                    v6_0.a = v5_4;
                                                    v6_0.b = v4_3;
                                                    v6_0.c = v3_3;
                                                    v6_0.g = 8;
                                                    if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(1500, v6_0) != v2_2) {
                                                        Object v1_25 = com.yunke.rpa.api.By.a;
                                                        if (com.yunke.rpa.uni.BySelector.Q(v1_25.X("com.tencent.mm:id/d4v").w0(1), 0, 1, 0) == null) {
                                                            v1_26 = 0;
                                                            if (v1_26 != null) {
                                                            } else {
                                                            }
                                                        } else {
                                                            v1_25.f();
                                                            v6_0.a = v5_4;
                                                            v6_0.b = v4_3;
                                                            v6_0.c = v3_3;
                                                            v6_0.g = 9;
                                                            if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(2000, v6_0) != v2_2) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "还在评论列表页，返回下");
                                                                v1_26 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    com.yunke.rpa.api.By.a.f();
                                                    v6_0.a = v5_4;
                                                    v6_0.b = v4_3;
                                                    v6_0.c = v3_3;
                                                    v6_0.g = 7;
                                                    if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.a0(2000, v6_0) != v2_2) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了输入框，返回下1");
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
                                    }
                                } else {
                                    return v2_2;
                                }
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
            case 1:
                Object v3_19 = ((String) v6_0.b);
                v10_7 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v3_19;
                break;
            case 2:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                long v10_5 = ((String) v6_0.b);
                long v11_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_3 = v10_5;
                v5_4 = v11_3;
                break;
            case 3:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v10_3 = ((String) v6_0.b);
                v11_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                int v15_2 = ((String) v6_0.b);
                long v10_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_3 = v15_2;
                v14_1 = 2500;
                v17_0 = "com.tencent.mm:id/o45";
                v18 = "android.widget.EditText";
                v5_4 = v10_1;
                break;
            case 5:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v18 = "android.widget.EditText";
                break;
            case 6:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                break;
            case 7:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                break;
            case 8:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                break;
            case 9:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                break;
            case 10:
                v3_8 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.d);
                v4_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v5_8 = ((String) v6_0.b);
                v13_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                break;
            case 11:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                break;
            case 12:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                break;
            case 13:
                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                v15_0 = 0;
                break;
            case 14:
                v3_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_0 = ((String) v6_0.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                v15_0 = 0;
                break;
            case 15:
                v3_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_0 = ((String) v6_0.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v14_0 = "android.widget.EditText";
                v15_0 = 0;
                break;
            case 16:
                v3_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_0 = ((String) v6_0.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v15_0 = 0;
                break;
            case 17:
                v3_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_0 = ((String) v6_0.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v15_0 = 0;
                break;
            case 18:
                v3_32 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_26 = ((String) v6_0.b);
                v5_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v17_0 = "com.tencent.mm:id/o45";
                v15_0 = 0;
                break;
            case 19:
                v3_32 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_26 = ((String) v6_0.b);
                v5_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_0 = 0;
                break;
            case 20:
                v3_32 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_26 = ((String) v6_0.b);
                v5_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 21:
                v3_32 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_26 = ((String) v6_0.b);
                v5_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 22:
                v3_32 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_26 = ((String) v6_0.b);
                v5_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 23:
                v3_32 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v4_26 = ((String) v6_0.b);
                v5_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 24:
                v2_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v3_23 = ((String) v6_0.b);
                v4_19 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        Object v1_90 = com.yunke.helper.script.Script.a.n();
        Object v2_7 = v3_32.element;
        StringBuilder v6_2 = new StringBuilder();
        v6_2.append("到标题");
        v6_2.append(v2_7);
        com.yunke.util.j.a(v1_90, v6_2.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_15.Q(((String) v3_32.element), v4_26));
    }

    public static final synthetic Object g(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.L(p1, p2, p3);
    }

    private final Object g0(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$v)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$v(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$v) p13);
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v1_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$v) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$v) p13).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v1_10;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v11;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$v v4 = v0_3;
        Boolean v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入发现页面");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入发现页面");
            Boolean v13_9 = com.yunke.rpa.api.By.a.q("TextView").n0("发现").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_9.l0(1000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v1_9 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_9 != null) {
                    v4.a = v11;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 3, 0) != v0_1) {
                        v1_10 = v11;
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_10.a0(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v1_7 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_7;
            } else {
                if (v1_1 == 2) {
                    v1_10 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object h(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.M(p1);
    }

    private final Object h0(com.yunke.repository.db.table.AppInstanceModel p10, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p11, kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$w)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$w(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$w) p12);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$w) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$w) p12).f = (v1_2 - -2147483648);
            }
        }
        long v2_11;
        long v3_5;
        com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v11_3;
        String v4_3;
        String v10_5;
        long v2_9;
        long v2_0;
        String v6_1;
        Object v12_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_1);
                v0_2.a = this;
                v0_2.b = p10;
                v0_2.c = p11;
                v0_2.f = 1;
                if (this.I(p10, v0_2) != v1_1) {
                    v2_11 = this;
                    v4_3 = p11;
                    v6_1 = v0_2;
                    v3_5 = v2_11;
                    v11_3 = p10;
                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.w(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.m);
                    v6_1.a = v3_5;
                    v6_1.b = v11_3;
                    v6_1.c = v4_3;
                    v6_1.f = 2;
                    v12_1 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.G(v3_5, v4_3, 0, v6_1, 2, 0);
                    if (v12_1 != v1_1) {
                        v2_9 = v3_5;
                        v10_5 = v4_3;
                        v0_2 = v6_1;
                        Object v12_16 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v12_1);
                        if (v12_16 != null) {
                            v2_0 = v2_9.x(v12_16, 0, 0);
                            long v3_2 = com.yunke.helper.script.Script.a.n();
                            String v4_1 = com.yunke.util.GsonUtils.a.d(v12_16);
                            StringBuilder v5_1 = new StringBuilder();
                            v5_1.append("开始处理任务: ");
                            v5_1.append(v4_1);
                            com.yunke.util.j.a(v3_2, v5_1.toString());
                            v0_2.a = v2_0;
                            v0_2.b = v11_3;
                            v0_2.c = v10_5;
                            v0_2.f = 3;
                            if (v2_0.U(v11_3, v12_16, v0_2) != v1_1) {
                                v0_2.a = v2_0;
                                v0_2.b = v11_3;
                                v0_2.c = v10_5;
                                v0_2.f = 4;
                                v12_1 = v2_0.P(v0_2);
                                if (v12_1 != v1_1) {
                                    if (!((Boolean) v12_1).booleanValue()) {
                                        v0_2.a = v2_0;
                                        v0_2.b = v11_3;
                                        v0_2.c = v10_5;
                                        v0_2.f = 7;
                                        if (v2_0.j0(v0_2) != v1_1) {
                                            v4_3 = v10_5;
                                            v6_1 = v0_2;
                                            v3_5 = v2_0;
                                        } else {
                                        }
                                    } else {
                                        com.yunke.rpa.api.By.a.f();
                                        v0_2.a = v2_0;
                                        v0_2.b = v11_3;
                                        v0_2.c = v10_5;
                                        v0_2.f = 5;
                                        if (v2_0.a0(1000, v0_2) != v1_1) {
                                            v0_2.a = v2_0;
                                            v0_2.b = v11_3;
                                            v0_2.c = v10_5;
                                            v0_2.f = 6;
                                            if (v2_0.I(v11_3, v0_2) != v1_1) {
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
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                p11 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_2.c);
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_11 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                v10_5 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_2.c);
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_9 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                v10_5 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_2.c);
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                v10_5 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_2.c);
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
                v10_5 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_2.c);
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                v10_5 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_2.c);
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 7:
                v10_5 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v0_2.c);
                v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object i(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.N(p1, p2, p3);
    }

    private final Object i0(com.yunke.rpa.uni.UiObject p26, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p27, kotlin.coroutines.Continuation p28)
    {
        String v4_1;
        Boolean v1_0 = p26;
        Boolean v2_2 = p27;
        if (!(p28 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$x)) {
            v4_1 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$x(this, p28);
        } else {
            v4_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$x) p28);
            Boolean v5_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$x) p28).j;
            if ((v5_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$x) p28).j = (v5_3 - -2147483648);
            }
        }
        boolean v6_2;
        int v11_0;
        boolean v6_3;
        boolean v6_4;
        Boolean v2_0;
        Boolean v2_1;
        String v4_3;
        Boolean v2_3;
        com.yunke.common.net.entity.WechatVideoCommentMessageStatus v10_0;
        com.yunke.common.net.entity.WechatVideoCommentMessageStatus v10_1;
        com.yunke.common.net.entity.WechatVideoCommentMessageStatus v10_3;
        Boolean v1_1;
        boolean v9_0;
        Boolean v1_2;
        boolean v9_1;
        Boolean v1_3;
        Boolean v5_2;
        boolean v9_2;
        Boolean v1_4;
        Boolean v1_5;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v3_0 = v4_1.h;
        Boolean v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8 = 0;
        switch (v4_1.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_0);
                v4_1.a = this;
                v4_1.b = p26;
                v4_1.c = p27;
                v4_1.j = 1;
                v3_0 = this.O(p26, p27, v4_1);
                if (v3_0 != v5_1) {
                    v9_0 = this;
                    com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v3_2 = ((Boolean) v3_0).booleanValue();
                    v4_1.a = v9_0;
                    v4_1.b = v1_0;
                    v4_1.c = v2_2;
                    v4_1.d = v3_2;
                    v4_1.j = 2;
                    boolean v6_1 = v9_0.w(v4_1);
                    if (v6_1 != v5_1) {
                        v6_2 = v1_0;
                        v1_1 = v3_2;
                        v3_0 = v6_1;
                        if (!((Boolean) v3_0).booleanValue()) {
                            v4_1.a = v9_0;
                            v4_1.b = v6_2;
                            v4_1.c = v2_2;
                            v4_1.d = v1_1;
                            v4_1.j = 3;
                            v3_0 = v9_0.N(v6_2, v2_2, v4_1);
                            if (v3_0 != v5_1) {
                                v10_0 = v9_0;
                                v9_1 = v6_2;
                                v6_3 = v2_2;
                                v2_0 = v1_1;
                                v1_2 = ((Boolean) v3_0).booleanValue();
                                v4_1.a = v10_0;
                                v4_1.b = v9_1;
                                v4_1.c = v6_3;
                                v4_1.d = v2_0;
                                v4_1.e = v1_2;
                                v4_1.j = 4;
                                v3_0 = v10_0.w(v4_1);
                                if (v3_0 != v5_1) {
                                    if (!((Boolean) v3_0).booleanValue()) {
                                        v4_1.a = v10_0;
                                        v4_1.b = v9_1;
                                        v4_1.c = v6_3;
                                        v4_1.d = v2_0;
                                        v4_1.e = v1_2;
                                        v4_1.j = 5;
                                        v3_0 = v10_0.L(v9_1, v6_3, v4_1);
                                        if (v3_0 != v5_1) {
                                            v11_0 = v10_0;
                                            v10_1 = v9_1;
                                            v9_2 = v6_3;
                                            v6_4 = v2_0;
                                            v2_1 = v1_2;
                                            v1_3 = ((Boolean) v3_0).booleanValue();
                                            v4_1.a = v11_0;
                                            v4_1.b = v10_1;
                                            v4_1.c = v9_2;
                                            v4_1.d = v6_4;
                                            v4_1.e = v2_1;
                                            v4_1.f = v1_3;
                                            v4_1.j = 6;
                                            v3_0 = v11_0.w(v4_1);
                                            if (v3_0 != v5_1) {
                                                if (!((Boolean) v3_0).booleanValue()) {
                                                    v4_1.a = v11_0;
                                                    v4_1.b = v9_2;
                                                    v4_1.c = 0;
                                                    v4_1.d = v6_4;
                                                    v4_1.e = v2_1;
                                                    v4_1.f = v1_3;
                                                    v4_1.j = 7;
                                                    v3_0 = v11_0.K(v10_1, v9_2, v4_1);
                                                    if (v3_0 != v5_1) {
                                                        v2_3 = v1_3;
                                                        v1_4 = v2_1;
                                                        v10_3 = v11_0;
                                                        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v3_18 = ((Boolean) v3_0).booleanValue();
                                                        v4_1.a = v10_3;
                                                        v4_1.b = v9_2;
                                                        v4_1.d = v6_4;
                                                        v4_1.e = v1_4;
                                                        v4_1.f = v2_3;
                                                        v4_1.g = v3_18;
                                                        v4_1.j = 8;
                                                        String v4_2 = v10_3.w(v4_1);
                                                        if (v4_2 != v5_1) {
                                                            v5_2 = v1_4;
                                                            v1_5 = v3_18;
                                                            v3_0 = v4_2;
                                                            v4_3 = v10_3;
                                                            if (!((Boolean) v3_0).booleanValue()) {
                                                                if ((v5_2 != null) || ((v2_3 != null) || ((v1_5 != null) || (v6_4)))) {
                                                                    v8 = 1;
                                                                }
                                                                String v4_5;
                                                                v4_3.x(v9_2, v8, 1);
                                                                com.yunke.common.net.entity.WechatVideoCommentMessageStatus v10_5 = new com.yunke.common.net.entity.WechatVideoCommentMessageStatus(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                                                                v10_5.setId(v9_2.getId());
                                                                if (v8 == 0) {
                                                                    v4_5 = "3";
                                                                } else {
                                                                    v4_5 = "2";
                                                                }
                                                                v10_5.setReplyStatus(v4_5);
                                                                v10_5.setPrivateReplyStatus(v5_2);
                                                                v10_5.setCommentReplyStatus(v6_4);
                                                                v10_5.setLikeStatus(v2_3);
                                                                v10_5.setFollowStatus(v1_5);
                                                                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.A(v10_5);
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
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
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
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
                Boolean v1_15 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v4_1.c);
                Boolean v2_9 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                boolean v6_12 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v2_2 = v1_15;
                v1_0 = v2_9;
                v9_0 = v6_12;
                break;
            case 2:
                v1_1 = v4_1.d;
                v2_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v4_1.c);
                v6_2 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v9_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 3:
                v1_1 = v4_1.d;
                v2_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v4_1.c);
                v6_2 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v9_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 4:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_3 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v4_1.c);
                v9_1 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v10_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 5:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_3 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v4_1.c);
                v9_1 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v10_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 6:
                v1_3 = v4_1.f;
                v2_1 = v4_1.e;
                v6_4 = v4_1.d;
                v9_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v4_1.c);
                v10_1 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v11_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 7:
                Boolean v1_13 = v4_1.f;
                Boolean v2_5 = v4_1.e;
                v6_4 = v4_1.d;
                v9_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v4_1.b);
                v10_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v2_3 = v1_13;
                v1_4 = v2_5;
                break;
            case 8:
                v1_5 = v4_1.g;
                v2_3 = v4_1.f;
                v5_2 = v4_1.e;
                v6_4 = v4_1.d;
                v9_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v4_1.b);
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_1;
    }

    public static final synthetic Object j(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.O(p1, p2, p3);
    }

    public static final synthetic Object k(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.P(p1);
    }

    private final Object k0(kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$z)) {
            v0_4 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$z(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$z) p14);
            com.yunke.rpa.uni.UiObject v1_19 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$z) p14).e;
            if ((v1_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$z) p14).e = (v1_19 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$z v4 = v0_4;
        Object v14_28;
        com.yunke.rpa.uni.UiObject v1_2;
        com.yunke.rpa.uni.UiObject v1_12;
        com.yunke.rpa.uni.UiObject v12_0;
        com.yunke.rpa.uni.UiObject v1_21;
        int v2_1;
        com.yunke.rpa.uni.UiObject v12_1;
        com.yunke.rpa.uni.UiObject v1_5;
        Object v14_14;
        Object v14_2 = v4.c;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_2);
                Object v14_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("视频号").w0(1);
                v4.a = this;
                v4.e = 1;
                v14_2 = v14_27.l0(1000, v4);
                if (v14_2 != v0_1) {
                    v12_1 = this;
                    com.yunke.rpa.uni.UiObject v1_29 = ((com.yunke.rpa.uni.UiObject) v14_2);
                    if (v1_29 == null) {
                        v14_28 = 0;
                        v1_21 = v12_1;
                        if (v14_28 != null) {
                            v4.a = v1_21;
                            v4.e = 3;
                            if (v1_21.a0(2000, v4) != v0_1) {
                                Object v14_1 = com.yunke.rpa.api.By.a.q("TextView").o0("青少年模式");
                                v4.a = v1_21;
                                v4.e = 4;
                                v14_2 = v14_1.l0(1000, v4);
                                if (v14_2 != v0_1) {
                                    v2_1 = v1_21;
                                    v1_2 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                    Object v14_5 = com.yunke.rpa.api.By.a.q("Button").o0("我知道了");
                                    v4.a = v2_1;
                                    v4.b = v1_2;
                                    v4.e = 5;
                                    v14_2 = v14_5.l0(1000, v4);
                                    if (v14_2 != v0_1) {
                                        v12_0 = v2_1;
                                        Object v14_6 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                        if ((v1_2 == null) || (v14_6 == null)) {
                                            Object v14_13 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("个人中心").w0(1);
                                            v4.a = v12_0;
                                            v4.b = 0;
                                            v4.e = 8;
                                            v14_2 = v14_13.l0(1000, v4);
                                            if (v14_2 != v0_1) {
                                                com.yunke.rpa.uni.UiObject v1_11 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                                if (v1_11 == null) {
                                                    v14_14 = 0;
                                                    if (v14_14 != null) {
                                                        v4.a = 0;
                                                        v4.e = 10;
                                                        if (v12_0.a0(1000, v4) != v0_1) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        } else {
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                    v4.a = v12_0;
                                                    v4.e = 9;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 3, 0) != v0_1) {
                                                        v1_12 = v12_0;
                                                        v14_14 = kotlin.Unit.INSTANCE;
                                                        v12_0 = v1_12;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                            v4.a = v12_0;
                                            v4.b = 0;
                                            v4.e = 6;
                                            if (com.yunke.rpa.uni.UiObject.B(v14_6, 0, 0, v4, 3, 0) != v0_1) {
                                                v1_5 = v12_0;
                                                v4.a = v1_5;
                                                v4.e = 7;
                                                if (v1_5.a0(1000, v4) != v0_1) {
                                                    v12_0 = v1_5;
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
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        v4.a = v12_1;
                        v4.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_29, 0, 0, v4, 3, 0) != v0_1) {
                            v1_21 = v12_1;
                            v14_28 = kotlin.Unit.INSTANCE;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                com.yunke.rpa.uni.UiObject v1_25 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                v12_1 = v1_25;
                break;
            case 2:
                v1_21 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 3:
                v1_21 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 4:
                v1_21 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 5:
                v1_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 6:
                v1_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 7:
                v1_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 8:
                com.yunke.rpa.uni.UiObject v1_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                v12_0 = v1_15;
                break;
            case 9:
                v1_12 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v14_2);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public static final synthetic Object l(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.U(p1, p2, p3);
    }

    public static final synthetic Object m(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.W(p1);
    }

    public static final synthetic Object n(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.X(p1, p2);
    }

    public static final synthetic Object o(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Z(p1, p2);
    }

    public static final synthetic Object p(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.a0(p1, p3);
    }

    public static final synthetic Object q(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.d0(p1, p2, p3);
    }

    public static final synthetic Object r(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f0(p1, p2);
    }

    public static final synthetic Object s(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g0(p1);
    }

    public static final synthetic Object t(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.h0(p1, p2, p3);
    }

    public static final synthetic Object u(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.i0(p1, p2, p3);
    }

    public static final synthetic Object v(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    private final Object w(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.n;
            if (v1_1 == null) {
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.n = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务被用户主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final void x(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p8, boolean p9, boolean p10)
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v3 = v0_1;
        if (p9 == null) {
            com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao v1_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v1_1).getWechatVideoCommentAggregateChatDao().updateAggregateChatSend(p10, v3, p8.getId(), 0, (p8.getFailuresNumber() + 1));
            return;
        } else {
            String v10_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v10_1).getWechatVideoCommentAggregateChatDao().deleteTask(v3, p8.getId());
            this.T(p8);
            return;
        }
    }

    private final String y(com.yunke.rpa.uni.UiObject p10)
    {
        String v1_0;
        String v0_1 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.replace$default(p10.Q0(), "\n", "\\n", 0, 4, 0), 100);
        int v2_0 = p10.F();
        String v8 = "";
        if (v2_0 == 0) {
            v1_0 = "";
        } else {
            int v2_1 = kotlin.text.StringsKt.replace$default(v2_0, "\n", "\\n", 0, 4, 0);
            if (v2_1 == 0) {
            } else {
                v1_0 = kotlin.text.StringsKt.take(v2_1, 100);
                if (v1_0 == null) {
                }
            }
        }
        int v2_2 = p10.l();
        String v10_1 = p10.R();
        if (v10_1 != null) {
            v8 = v10_1;
        }
        String v10_2 = v2_2.left;
        int v3_1 = v2_2.top;
        int v4_2 = v2_2.right;
        int v2_3 = v2_2.bottom;
        StringBuilder v5_3 = new StringBuilder();
        v5_3.append("id=");
        v5_3.append(v8);
        v5_3.append(" text=\"");
        v5_3.append(v0_1);
        v5_3.append("\" desc=\"");
        v5_3.append(v1_0);
        v5_3.append("\" bounds=[l=");
        v5_3.append(v10_2);
        v5_3.append(",t=");
        v5_3.append(v3_1);
        v5_3.append(",r=");
        v5_3.append(v4_2);
        v5_3.append(",b=");
        v5_3.append(v2_3);
        v5_3.append("]");
        return v5_3.toString();
    }

    private final void z(String p11)
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        int v4 = 0;
        int v1_1 = com.yunke.rpa.uni.BySelector.G(v0_0.q("TextView").w0(1), 0, 1, 0);
        if (v1_1 == 0) {
            v1_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        StringBuilder v5_4 = com.yunke.rpa.uni.BySelector.G(v0_0.q("Button").w0(1), 0, 1, 0);
        if (v5_4 == null) {
            v5_4 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v0_5 = com.yunke.rpa.uni.BySelector.G(v0_0.q("android.widget.ImageView").w0(1), 0, 1, 0);
        if (v0_5 == null) {
            v0_5 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v2_7 = com.yunke.helper.script.Script.a.n();
        String v3_0 = v1_1.size();
        String v6_4 = v5_4.size();
        StringBuilder v7_6 = new StringBuilder();
        v7_6.append("[ReplyDump] 开始dump页面节点---");
        v7_6.append(p11);
        v7_6.append("---TextView:");
        v7_6.append(v3_0);
        v7_6.append("个，Button:");
        v7_6.append(v6_4);
        v7_6.append("个");
        com.yunke.util.j.a(v2_7, v7_6.toString());
        java.util.Iterator v11_8 = v1_1.iterator();
        int v1_5 = 0;
        while (v11_8.hasNext()) {
            String v2_2 = v11_8.next();
            String v6_2 = (v1_5 + 1);
            if (v1_5 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            String v2_3 = ((com.yunke.rpa.uni.UiObject) v2_2);
            StringBuilder v7_4 = com.yunke.helper.script.Script.a.n();
            String v2_4 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.y(v2_3);
            String v8_3 = new StringBuilder();
            v8_3.append("[ReplyDump] TextView[");
            v8_3.append(v1_5);
            v8_3.append("] ");
            v8_3.append(v2_4);
            com.yunke.util.j.a(v7_4, v8_3.toString());
            v1_5 = v6_2;
        }
        java.util.Iterator v11_9 = v5_4.iterator();
        int v1_3 = 0;
        while (v11_9.hasNext()) {
            String v2_13 = v11_9.next();
            StringBuilder v5_0 = (v1_3 + 1);
            if (v1_3 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            String v2_0 = ((com.yunke.rpa.uni.UiObject) v2_13);
            String v6_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.y(v2_0);
            StringBuilder v7_2 = new StringBuilder();
            v7_2.append("[ReplyDump] Button[");
            v7_2.append(v1_3);
            v7_2.append("] ");
            v7_2.append(v2_1);
            com.yunke.util.j.a(v6_1, v7_2.toString());
            v1_3 = v5_0;
        }
        java.util.Iterator v11_10 = v0_5.iterator();
        while (v11_10.hasNext()) {
            String v0_7 = v11_10.next();
            int v1_10 = (v4 + 1);
            if (v4 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            String v0_8 = ((com.yunke.rpa.uni.UiObject) v0_7);
            String v2_12 = com.yunke.helper.script.Script.a.n();
            String v0_9 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.y(v0_8);
            StringBuilder v5_7 = new StringBuilder();
            v5_7.append("[ReplyDump] ImageView[");
            v5_7.append(v4);
            v5_7.append("] ");
            v5_7.append(v0_9);
            com.yunke.util.j.a(v2_12, v5_7.toString());
            v4 = v1_10;
        }
        return;
    }

    public final Object D(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$c(p4, 0), p5);
    }

    public final Object E(kotlin.coroutines.Continuation p37)
    {
        com.yunke.repository.model.TiktokSendActionModel v2_1;
        if (!(p37 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$d)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$d(this, p37);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$d) p37);
            int v3_12 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$d) p37).f;
            if ((v3_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$d) p37).f = (v3_12 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$d v6_0 = v2_1;
        int v5_3;
        com.yunke.repository.model.TiktokSendActionModel v30_1;
        int v15_0;
        int v35_1;
        String v9_4;
        int v3_6;
        Object v1_5;
        long v7_2;
        String v14_2;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v4_2;
        Object v1_3 = v6_0.d;
        com.yunke.repository.model.TiktokSendActionModel v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取当前用户信息...");
                v14_2 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                Object v1_2 = com.yunke.rpa.api.By.a.q("TextView").n0("我").w0(1);
                v6_0.a = this;
                v6_0.b = v14_2;
                v6_0.f = 1;
                v1_3 = v1_2.l0(200, v6_0);
                if (v1_3 != v2_2) {
                    v15_0 = this;
                    int v3_2 = ((com.yunke.rpa.uni.UiObject) v1_3);
                    if (v3_2 == 0) {
                        v6_0.a = v15_0;
                        v6_0.b = v14_2;
                        v6_0.f = 3;
                        long v33 = 1000;
                        v1_5 = 4;
                        v30_1 = v14_2;
                        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$d v26_2 = v6_0;
                        v35_1 = "TextView";
                        v6_0 = v26_2;
                        if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_2, 2095098, 0) != v2_2) {
                            v4_2 = v15_0;
                            v3_6 = v30_1;
                            v6_0.a = v4_2;
                            v6_0.b = v3_6;
                            v6_0.f = v1_5;
                            v7_2 = 1000;
                            if (v4_2.a0(1000, v6_0) != v2_2) {
                                v5_3 = com.blankj.utilcode.util.g1.i();
                                String v9_3 = com.yunke.rpa.api.By.a.q(v35_1).r0("微信号");
                                v6_0.a = v4_2;
                                v6_0.b = v3_6;
                                v6_0.c = v5_3;
                                v6_0.f = 5;
                                v9_4 = v9_3.l0(v7_2, v6_0);
                                if (v9_4 != v2_2) {
                                    String v9_5 = ((com.yunke.rpa.uni.UiObject) v9_4);
                                    if ((v9_5 == null) || (android.text.TextUtils.isEmpty(v9_5.getText()))) {
                                        if (!android.text.TextUtils.isEmpty(v3_6.getName())) {
                                            v6_0.a = v3_6;
                                            v6_0.b = 0;
                                            v6_0.f = 8;
                                            if (v4_2.a0(v7_2, v6_0) != v2_2) {
                                                return v3_6;
                                            } else {
                                            }
                                        } else {
                                            int v5_7 = com.yunke.helper.util.WechatUI.ID_MY_PAGE_REMARK_8056;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "ID_MY_PAGE_REMARK_8056");
                                            Object v1_18 = com.yunke.rpa.api.By.a.X(v5_7).w0(1);
                                            v6_0.a = v4_2;
                                            v6_0.b = v3_6;
                                            v6_0.f = 7;
                                            v1_3 = v1_18.l0(v7_2, v6_0);
                                            if (v1_3 != v2_2) {
                                                Object v1_19 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                if (v1_19 == null) {
                                                } else {
                                                    v3_6.setName(v1_19.Q0());
                                                    int v5_12 = com.yunke.helper.script.Script.a.n();
                                                    Object v1_20 = v1_19.getText();
                                                    String v9_13 = new StringBuilder();
                                                    v9_13.append("通过ID获取到用户昵称: ");
                                                    v9_13.append(v1_20);
                                                    com.yunke.util.j.a(v5_12, v9_13.toString());
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        int v10_7 = com.yunke.helper.script.Script.a;
                                        String v11_2 = v10_7.n();
                                        String v12_2 = v9_5.Q0();
                                        StringBuilder v13_2 = new StringBuilder();
                                        v13_2.append("获取到微信号: ");
                                        v13_2.append(v12_2);
                                        com.yunke.util.j.a(v11_2, v13_2.toString());
                                        Object v1_8 = String.valueOf(v9_5.getText()).substring(v1_5);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "this as java.lang.String).substring(startIndex)");
                                        int v10_8 = v10_7.n();
                                        String v11_7 = new StringBuilder();
                                        v11_7.append("解析后的微信号: ");
                                        v11_7.append(v1_8);
                                        com.yunke.util.j.a(v10_8, v11_7.toString());
                                        v3_6.setId(v1_8);
                                        Object v1_11 = com.yunke.rpa.api.By.a.q("android.view.View").h(0, 0, v5_3, v9_5.l().top);
                                        v6_0.a = v4_2;
                                        v6_0.b = v3_6;
                                        v6_0.f = 6;
                                        v1_3 = v1_11.l0(100, v6_0);
                                        if (v1_3 != v2_2) {
                                            Object v1_12 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                            if (v1_12 == null) {
                                            } else {
                                                int v5_6 = com.yunke.helper.script.Script.a.n();
                                                String v9_9 = v1_12.getText();
                                                int v10_12 = new StringBuilder();
                                                v10_12.append("获取到用户昵称: ");
                                                v10_12.append(v9_9);
                                                com.yunke.util.j.a(v5_6, v10_12.toString());
                                                v3_6.setName(v1_12.Q0());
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
                    } else {
                        v6_0.a = v15_0;
                        v6_0.b = v14_2;
                        v6_0.f = 2;
                        if (com.yunke.rpa.uni.UiObject.w(v3_2, 0, 0, v6_0, 3, 0) != v2_2) {
                            v3_6 = v14_2;
                            v4_2 = v15_0;
                            v1_5 = 4;
                            v35_1 = "TextView";
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                int v3_17 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v4_13 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_2 = v3_17;
                v15_0 = v4_13;
                break;
            case 2:
                v3_6 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v4_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                int v3_14 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v4_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v30_1 = v3_14;
                v35_1 = "TextView";
                v1_5 = 4;
                break;
            case 4:
                v3_6 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v4_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_5 = 4;
                v35_1 = "TextView";
                v7_2 = 1000;
                break;
            case 5:
                int v3_10 = v6_0.c;
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v4_7 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                int v5_14 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9_4 = v1_3;
                v1_5 = 4;
                v5_3 = v3_10;
                v3_6 = v4_7;
                v4_2 = v5_14;
                v7_2 = 1000;
                break;
            case 6:
                v3_6 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v4_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v7_2 = 1000;
                break;
            case 7:
                v3_6 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v4_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v7_2 = 1000;
                break;
            case 8:
                com.yunke.repository.model.TiktokSendActionModel v2_5 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                return v2_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final boolean J(int p5)
    {
        int v0_1 = kotlin.random.Random.Default.nextInt(0, 100);
        if (p5 == 1) {
            if (v0_1 >= 30) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if (p5 == 2) {
                if (v0_1 >= 60) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if (p5 == 3) {
                    if (v0_1 >= 90) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    if (v0_1 >= 50) {
                        return 0;
                    } else {
                        return 1;
                    }
                }
            }
        }
    }

    public final Object Y(com.yunke.repository.db.table.AggregateChatModel p35, com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p36, kotlin.coroutines.Continuation p37)
    {
        com.yunke.helper.script.util.WechatChattingManager v1_1;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v2_0;
        if (!(p37 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$o)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$o(this, p37);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$o) p37);
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$o) p37).l;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$o) p37).l = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.util.WechatChattingManager v1_2;
        String v4_0;
        int v13_4;
        int v15_1;
        Object v5_8;
        boolean v14_4;
        String v4_1;
        com.yunke.helper.script.util.WechatChattingManager v1_3;
        int v12_3;
        String v4_2;
        int v13_7;
        int v12_5;
        String v4_4;
        int v15_5;
        int v13_9;
        Object v5_13;
        int v13_10;
        int v12_8;
        int v13_11;
        int v12_9;
        int v12_10;
        String v10_3;
        boolean v14_12;
        String v8_0;
        String v11_0;
        String v8_1;
        String v11_1;
        int v20_0;
        String v8_2;
        int v0_1;
        int v23_0;
        String v11_4;
        String v8_4;
        String v33_0;
        int v0_3;
        int v23_1;
        String v11_5;
        int v13_1;
        String v8_6;
        boolean v14_1;
        int v37_1;
        int v12_1;
        int v0_2 = v1_1.j;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v9_0 = 0;
        String v10_0 = 1;
        switch (v1_1.l) {
            case 0:
                v37_1 = 0;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_3 = p35;
                v11_4 = 0;
                v13_10 = 0;
                v8_4 = v1_1;
                v12_8 = v2_0;
                v4_2 = 1;
                v1_2 = p36;
                boolean v14_8 = v0_3.getMsgContentList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v14_8);
                if (v11_4 >= v14_8.size()) {
                    v23_1 = v10_0;
                    if (v4_2 == null) {
                        String v8_5;
                        if (v4_2 == null) {
                            v8_5 = v37_1;
                        } else {
                            v8_5 = v23_1;
                        }
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_5);
                    } else {
                        v8_4.a = 0;
                        v8_4.b = 0;
                        v8_4.c = 0;
                        v8_4.d = 0;
                        v8_4.e = v4_2;
                        v8_4.l = 12;
                        if (v12_8.Z(v1_2, v8_4) != v3_0) {
                            v1_3 = v4_2;
                            v4_2 = v1_3;
                        } else {
                            return v3_0;
                        }
                    }
                } else {
                    v8_4.a = v12_8;
                    v8_4.b = v0_3;
                    v8_4.c = v1_2;
                    v8_4.d = v9_0;
                    v8_4.e = v11_4;
                    v8_4.f = v13_10;
                    v8_4.g = v4_2;
                    v8_4.l = v10_0;
                    boolean v14_10 = v12_8.w(v8_4);
                    if (v14_10 != v3_0) {
                        v33_0 = v13_10;
                        v13_9 = v0_3;
                        v0_2 = v14_10;
                        boolean v14_11 = v33_0;
                        if (!((Boolean) v0_2).booleanValue()) {
                            int v0_10 = v13_9.getMsgContentList();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10);
                            int v0_12 = ((com.yunke.repository.db.model.MsgContent) v0_10.get(v11_4));
                            int v15_3 = v0_12.getAnswerType();
                            v23_0 = v10_0;
                            switch (v15_3.hashCode()) {
                                case 49:
                                    if (v15_3.equals("1")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                        int v15_11 = String.valueOf(v0_12.getAnswer());
                                        v8_4.a = v12_8;
                                        v8_4.b = v13_9;
                                        v8_4.c = v1_2;
                                        v8_4.e = v11_4;
                                        v8_4.f = v14_11;
                                        v8_4.l = 2;
                                        v20_0 = v8_4;
                                        String v8_7 = v14_11;
                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v15_11, 0, 0, 0, 0, v20_0, 30, 0);
                                        if (v0_2 != v3_0) {
                                            v13_7 = v12_8;
                                            v12_5 = v13_9;
                                            v4_1 = v8_7;
                                            v8_2 = v11_4;
                                            v11_4 = (v8_2 + 1);
                                            v4_2 = ((Boolean) v0_2).booleanValue();
                                            v0_3 = v12_5;
                                            v12_8 = v13_7;
                                            v13_10 = v4_1;
                                            v8_4 = v20_0;
                                            v10_0 = v23_0;
                                            v9_0 = 0;
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                    }
                                case 50:
                                    if (v15_3.equals("2")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                        int v0_26 = v23_0;
                                        while(true) {
                                            int v15_8 = (v11_4 + v0_26);
                                            java.util.List v16_2 = v13_9.getMsgContentList();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v16_2);
                                            if ((v15_8 >= v16_2.size()) || (v0_26 >= 5)) {
                                                break;
                                            }
                                            int v9_3 = v13_9.getMsgContentList();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_3);
                                            int v9_5 = ((com.yunke.repository.db.model.MsgContent) v9_3.get(v15_8));
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_5.getAnswerType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v9_5.getAnswerType(), "3"))) {
                                                break;
                                            }
                                            v0_26++;
                                        }
                                        v8_4.a = v12_8;
                                        v8_4.b = v13_9;
                                        v8_4.c = v1_2;
                                        v8_4.e = v11_4;
                                        v8_4.f = v14_11;
                                        v8_4.g = v4_2;
                                        v8_4.h = v0_26;
                                        v8_4.l = 3;
                                        if (v12_8.a0(1500, v8_4) != v3_0) {
                                            v15_1 = v12_8;
                                            v12_3 = v11_4;
                                            v11_1 = v14_11;
                                            v14_4 = v13_9;
                                            v13_4 = v1_2;
                                            v1_1 = v8_4;
                                            v8_1 = v4_2;
                                            v4_0 = v0_26;
                                            v1_1.a = v15_1;
                                            v1_1.b = v14_4;
                                            v1_1.c = v13_4;
                                            v1_1.e = v12_3;
                                            v1_1.f = v11_1;
                                            v1_1.g = v8_1;
                                            v1_1.h = v4_0;
                                            v1_1.l = 4;
                                            v0_2 = com.yunke.helper.script.util.WechatChattingManager.a.u("相册", v1_1);
                                            if (v0_2 != v3_0) {
                                                v5_13 = v8_1;
                                                v8_0 = v11_1;
                                                if (!((Boolean) v0_2).booleanValue()) {
                                                    v10_3 = v1_1;
                                                    v1_2 = v13_4;
                                                    v0_3 = v14_4;
                                                    v14_1 = v15_1;
                                                    v11_4 = (v12_3 + v4_0);
                                                    v13_10 = (v8_0 + v4_0);
                                                    v4_2 = v5_13;
                                                    v8_4 = v10_3;
                                                    v12_8 = v14_1;
                                                } else {
                                                    v1_1.a = v15_1;
                                                    v1_1.b = v14_4;
                                                    v1_1.c = v13_4;
                                                    v1_1.e = v12_3;
                                                    v1_1.f = v8_0;
                                                    v1_1.g = v4_0;
                                                    v1_1.l = 5;
                                                    if (v15_1.a0(1500, v1_1) != v3_0) {
                                                        v11_0 = v12_3;
                                                        v12_1 = v13_4;
                                                        v13_1 = v14_4;
                                                        v14_1 = v15_1;
                                                        v1_1.a = v14_1;
                                                        v1_1.b = v13_1;
                                                        v1_1.c = v12_1;
                                                        v1_1.e = v11_0;
                                                        v1_1.f = v8_0;
                                                        v1_1.g = v4_0;
                                                        v1_1.l = 6;
                                                        boolean v30_1 = v1_1;
                                                        int v27_1 = v4_0;
                                                        int v26_1 = v8_0;
                                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v26_1, v27_1, 0, 0, v30_1, 12, 0);
                                                        if (v0_2 != v3_0) {
                                                            v8_0 = v26_1;
                                                            v4_0 = v27_1;
                                                            v1_1 = v30_1;
                                                            int v0_32;
                                                            if (v0_2 != 0) {
                                                                v0_32 = v37_1;
                                                            } else {
                                                                v0_32 = v23_0;
                                                            }
                                                            v5_13 = v0_32;
                                                            v10_3 = v1_1;
                                                            v1_2 = v12_1;
                                                            v0_3 = v13_1;
                                                            v12_3 = v11_0;
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                    }
                                case 51:
                                    if (v15_3.equals("3")) {
                                    } else {
                                    }
                                    break;
                                case 53:
                                    if (v15_3.equals("5")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                        v8_4.a = v12_8;
                                        v8_4.b = v13_9;
                                        v8_4.c = v1_2;
                                        v8_4.d = v0_12;
                                        v8_4.e = v11_4;
                                        v8_4.f = v14_11;
                                        v8_4.g = v4_2;
                                        v8_4.l = 7;
                                        if (v12_8.a0(1500, v8_4) != v3_0) {
                                            v12_9 = v0_12;
                                            v0_1 = v12_8;
                                            v13_11 = v1_2;
                                            v1_1 = v8_4;
                                            v8_6 = v14_11;
                                            v14_12 = v13_9;
                                            v1_1.a = v0_1;
                                            v1_1.b = v14_12;
                                            v1_1.c = v13_11;
                                            v1_1.d = v12_9;
                                            v1_1.e = v11_4;
                                            v1_1.f = v8_6;
                                            v1_1.g = v4_2;
                                            v1_1.l = 8;
                                            int v18_0 = v1_1;
                                            com.yunke.helper.script.util.WechatChattingManager v1_4 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v18_0, 2, 0);
                                            if (v1_4 != v3_0) {
                                                v15_5 = v0_1;
                                                v0_2 = v1_4;
                                                v5_8 = v4_2;
                                                v4_4 = v8_6;
                                                v1_1 = v18_0;
                                                if (!((Boolean) v0_2).booleanValue()) {
                                                    v8_4 = v1_1;
                                                    v1_2 = v13_11;
                                                    v13_10 = v4_4;
                                                    v4_2 = v5_8;
                                                    v0_3 = v14_12;
                                                    v12_8 = v15_5;
                                                    v11_4++;
                                                    v10_0 = v23_0;
                                                } else {
                                                    v1_1.a = v15_5;
                                                    v1_1.b = v14_12;
                                                    v1_1.c = v13_11;
                                                    v1_1.d = v12_9;
                                                    v1_1.e = v11_4;
                                                    v1_1.f = v4_4;
                                                    v1_1.l = 9;
                                                    if (v15_5.a0(1500, v1_1) != v3_0) {
                                                        int v0_17 = v12_9.getRemark();
                                                        if (v0_17 == 0) {
                                                            v0_17 = "";
                                                        }
                                                        String v25_0 = v0_17;
                                                        v1_1.a = v15_5;
                                                        v1_1.b = v14_12;
                                                        v1_1.c = v13_11;
                                                        v1_1.d = v9_0;
                                                        v1_1.e = v11_4;
                                                        v1_1.f = v4_4;
                                                        v1_1.l = 10;
                                                        boolean v30_0 = v1_1;
                                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v25_0, 0, 0, 0, 0, v30_0, 30, 0);
                                                        if (v0_2 != v3_0) {
                                                            v1_1 = v30_0;
                                                            v12_10 = v11_4;
                                                            v11_5 = v4_4;
                                                            v4_2 = ((Boolean) v0_2).booleanValue();
                                                            v1_1.a = v15_5;
                                                            v1_1.b = v14_12;
                                                            v1_1.c = v13_11;
                                                            v1_1.e = v12_10;
                                                            v1_1.f = v11_5;
                                                            v1_1.i = v4_2;
                                                            v1_1.l = 11;
                                                            if (v15_5.a0(1500, v1_1) != v3_0) {
                                                                v8_4 = v1_1;
                                                                v1_2 = v13_11;
                                                                v13_10 = v11_5;
                                                                v11_4 = v12_10;
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                    }
                                default:
                            }
                            v11_4++;
                            v0_3 = v13_9;
                            v13_10 = v14_11;
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v37_1);
                        }
                    } else {
                        return v3_0;
                    }
                }
            case 1:
                v37_1 = 0;
                v4_2 = v1_1.g;
                String v8_3 = v1_1.f;
                v11_4 = v1_1.e;
                int v12_7 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v13_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                boolean v14_7 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v33_0 = v8_3;
                v8_4 = v1_1;
                v1_2 = v12_7;
                v12_8 = v14_7;
                break;
            case 2:
                v37_1 = 0;
                v4_1 = v1_1.f;
                v8_2 = v1_1.e;
                String v11_3 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v12_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_7 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_0 = v1_1;
                v23_0 = 1;
                v1_2 = v11_3;
                break;
            case 3:
                v37_1 = 0;
                v4_0 = v1_1.h;
                v8_1 = v1_1.g;
                v11_1 = v1_1.f;
                v12_3 = v1_1.e;
                v13_4 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v14_4 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                break;
            case 4:
                v37_1 = 0;
                v4_0 = v1_1.h;
                v8_1 = v1_1.g;
                v11_1 = v1_1.f;
                v12_3 = v1_1.e;
                v13_4 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v14_4 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                break;
            case 5:
                v37_1 = 0;
                v4_0 = v1_1.g;
                v8_0 = v1_1.f;
                v11_0 = v1_1.e;
                v12_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v13_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                break;
            case 6:
                v37_1 = 0;
                v4_0 = v1_1.g;
                v8_0 = v1_1.f;
                v11_0 = v1_1.e;
                v12_1 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v13_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                break;
            case 7:
                v37_1 = 0;
                v4_2 = v1_1.g;
                v8_6 = v1_1.f;
                v11_4 = v1_1.e;
                v12_9 = ((com.yunke.repository.db.model.MsgContent) v1_1.d);
                v13_11 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v14_12 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                int v15_16 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                v0_1 = v15_16;
                break;
            case 8:
                String v4_9 = v1_1.g;
                String v11_6 = v1_1.f;
                int v12_14 = v1_1.e;
                int v13_17 = ((com.yunke.repository.db.model.MsgContent) v1_1.d);
                boolean v14_19 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                int v15_14 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v37_1 = 0;
                String v8_10 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v5_8 = v4_9;
                v23_0 = 1;
                v4_4 = v11_6;
                v11_4 = v12_14;
                v12_9 = v13_17;
                v13_11 = v14_19;
                v14_12 = v15_14;
                v15_5 = v8_10;
                break;
            case 9:
                v4_4 = v1_1.f;
                v11_4 = v1_1.e;
                v12_9 = ((com.yunke.repository.db.model.MsgContent) v1_1.d);
                v13_11 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v14_12 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                v37_1 = 0;
                break;
            case 10:
                v4_4 = v1_1.f;
                v11_4 = v1_1.e;
                int v12_12 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                int v13_14 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                boolean v14_15 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                v15_5 = v14_15;
                v37_1 = 0;
                v14_12 = v13_14;
                v13_11 = v12_12;
                break;
            case 11:
                v4_2 = v1_1.i;
                v11_5 = v1_1.f;
                v12_10 = v1_1.e;
                v13_11 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_1.c);
                v14_12 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_5 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_0 = 1;
                v37_1 = 0;
                break;
            case 12:
                v1_3 = v1_1.e;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v23_1 = 1;
                v37_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final Object b0(String p7, com.yunke.repository.db.table.AppInstanceModel p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$r v0_2;
        if (!(p9 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$r)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$r(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$r) p9);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$r) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$r) p9).e = (v1_2 - -2147483648);
            }
        }
        String v7_4;
        String v7_1;
        Boolean v9_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (com.yunke.helper.util.g.P()) {
                if (!android.text.TextUtils.isEmpty(p7)) {
                    com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.l.clear();
                    v0_2.a = this;
                    v0_2.e = 1;
                    v9_1 = this.d0(p7, p8, v0_2);
                    if (v9_1 != v1_1) {
                        v7_1 = this;
                        boolean v8_1 = ((Boolean) v9_1).booleanValue();
                        v0_2.a = 0;
                        v0_2.b = v8_1;
                        v0_2.e = 2;
                        v9_1 = v7_1.w(v0_2);
                        if (v9_1 != v1_1) {
                            v7_4 = v8_1;
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return "失败";
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v2_0 == 1) {
                v7_1 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v7_4 = v0_2.b;
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        if (!((Boolean) v9_1).booleanValue()) {
            if (v7_4 == null) {
                return "失败";
            } else {
                return "";
            }
        } else {
            return "失败";
        }
    }

    public final Object j0(kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$y v0_2;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$y)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$y(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$y) p14);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$y) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$y) p14).e = (v1_2 - -2147483648);
            }
        }
        String v6_0;
        int v2_1;
        Object v14_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v6_0 = this;
            v2_1 = 0;
            v0_2.a = v6_0;
            v0_2.b = v2_1;
            v0_2.e = 1;
            v14_1 = v6_0.C(v0_2);
            if (v14_1 != v1_1) {
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$y v10 = v0_2;
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$y v0_4 = v6_0;
                long v7_1 = ((com.yunke.rpa.uni.UiObject) v14_1);
                if (v7_1 != 0) {
                    if (v7_1.p() != 0) {
                        v10.a = v0_4;
                        v10.b = v2_1;
                        v10.e = 2;
                        v14_1 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.t(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a, v7_1, com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.m, 0, v10, 4, 0);
                        if (v14_1 != v1_1) {
                            v6_0 = v0_4;
                            v0_2 = v10;
                            if (((Boolean) v14_1).booleanValue()) {
                                v0_2.a = v6_0;
                                v0_2.b = v2_1;
                                v0_2.e = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.b;
                v6_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.b;
                    v6_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_1 = v0_2.b;
                        v6_0 = ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                        v2_1++;
                        if (v2_1 < 10) {
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        }
        return v1_1;
    }
}
