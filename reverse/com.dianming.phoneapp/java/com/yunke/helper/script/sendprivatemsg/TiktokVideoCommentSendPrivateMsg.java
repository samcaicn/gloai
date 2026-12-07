package com.yunke.helper.script.sendprivatemsg;
public final class TiktokVideoCommentSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg a;
    private static com.yunke.repository.model.WechatVideoCommentTaskModel b;
    private static java.util.List c;
    private static int d;
    public static final int e;

    static TiktokVideoCommentSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.e = 8;
        return;
    }

    private TiktokVideoCommentSendPrivateMsg()
    {
        return;
    }

    public static final synthetic Object A(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, String p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.w0(p1, p2, p3);
    }

    public static final synthetic Object B(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.x0(p1, p2, p3);
    }

    public static synthetic Object B0(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.A0(p1, p2, p3);
    }

    public static final synthetic Object C(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.y0(p1, p2);
    }

    private final Object C0(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p10, com.yunke.repository.db.table.AppInstanceModel p11, kotlin.coroutines.Continuation p12)
    {
        String v11_2;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c0)) {
            v11_2 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c0(this, p12);
        } else {
            v11_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c0) p12);
            Object v0_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c0) p12).f;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c0) p12).f = (v0_2 - -2147483648);
            }
        }
        void v5_1;
        Boolean v10_2;
        Boolean v10_11;
        int v1_6;
        int v1_1;
        Object v12_1 = v11_2.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v11_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_1);
                v11_2.a = this;
                v11_2.b = p10;
                v11_2.f = 1;
                if (this.p0(v11_2) != v0_1) {
                    v1_6 = this;
                    v11_2.a = v1_6;
                    v11_2.b = p10;
                    v11_2.f = 2;
                    v12_1 = v1_6.M(v11_2);
                    if (v12_1 != v0_1) {
                        if (!((Boolean) v12_1).booleanValue()) {
                            v11_2.a = v1_6;
                            v11_2.b = p10;
                            v11_2.f = 3;
                            v12_1 = v1_6.T(p10, v11_2);
                            if (v12_1 != v0_1) {
                                v5_1 = v1_6;
                                v1_1 = p10;
                                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v12_1);
                                Object v12_7 = kotlinx.coroutines.Dispatchers.getMain();
                                String v6_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d0(v10_2, 0);
                                v11_2.a = v5_1;
                                v11_2.b = p10;
                                v11_2.c = v10_2;
                                v11_2.f = 4;
                                if (kotlinx.coroutines.BuildersKt.withContext(v12_7, v6_1, v11_2) != v0_1) {
                                    v11_2.a = v5_1;
                                    v11_2.b = v1_1;
                                    v11_2.c = v10_2;
                                    v11_2.f = 5;
                                    if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v11_2) != v0_1) {
                                        v11_2.a = v5_1;
                                        v11_2.b = v1_1;
                                        v11_2.c = v10_2;
                                        v11_2.f = 6;
                                        v12_1 = v5_1.M(v11_2);
                                        if (v12_1 != v0_1) {
                                            if (!((Boolean) v12_1).booleanValue()) {
                                                v11_2.a = v5_1;
                                                v11_2.b = v1_1;
                                                v11_2.c = v10_2;
                                                v11_2.f = 7;
                                                v12_1 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v11_2);
                                                if (v12_1 != v0_1) {
                                                    if (((Boolean) v12_1).booleanValue()) {
                                                        v11_2.a = v5_1;
                                                        v11_2.b = v1_1;
                                                        v11_2.c = v10_2;
                                                        v11_2.f = 8;
                                                        v12_1 = v5_1.M(v11_2);
                                                        if (v12_1 != v0_1) {
                                                            if (!((Boolean) v12_1).booleanValue()) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                                v11_2.a = v5_1;
                                                                v11_2.b = v1_1;
                                                                v11_2.c = v10_2;
                                                                v11_2.f = 9;
                                                                v12_1 = v5_1.V(v11_2);
                                                                if (v12_1 != v0_1) {
                                                                    Object v12_23 = ((com.yunke.repository.model.TiktokSendActionModel) v12_1);
                                                                    if (!android.text.TextUtils.isEmpty(v12_23.getId())) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getThirdUserId(), v12_23.getId())) {
                                                                            v11_2.a = v5_1;
                                                                            v11_2.b = v1_1;
                                                                            v11_2.c = v10_2;
                                                                            v11_2.f = 10;
                                                                            v12_1 = v5_1.M(v11_2);
                                                                            if (v12_1 != v0_1) {
                                                                                if (!((Boolean) v12_1).booleanValue()) {
                                                                                    v11_2.a = v5_1;
                                                                                    v11_2.b = v1_1;
                                                                                    v11_2.c = v10_2;
                                                                                    v11_2.f = 11;
                                                                                    v12_1 = v5_1.G0(v11_2);
                                                                                    if (v12_1 != v0_1) {
                                                                                        if (((Boolean) v12_1).booleanValue()) {
                                                                                            v11_2.a = v5_1;
                                                                                            v11_2.b = v1_1;
                                                                                            v11_2.c = v10_2;
                                                                                            v11_2.f = 13;
                                                                                            if (v5_1.K0(v11_2) != v0_1) {
                                                                                                v11_2.a = v5_1;
                                                                                                v11_2.b = v1_1;
                                                                                                v11_2.c = v10_2;
                                                                                                v11_2.f = 14;
                                                                                                if (v5_1.u0(v11_2) != v0_1) {
                                                                                                    v11_2.a = v5_1;
                                                                                                    v11_2.b = v1_1;
                                                                                                    v11_2.c = v10_2;
                                                                                                    v11_2.f = 15;
                                                                                                    v12_1 = v5_1.M(v11_2);
                                                                                                    if (v12_1 != v0_1) {
                                                                                                        if (!((Boolean) v12_1).booleanValue()) {
                                                                                                            v11_2.a = v5_1;
                                                                                                            v11_2.b = v1_1;
                                                                                                            v11_2.c = v10_2;
                                                                                                            v11_2.f = 16;
                                                                                                            v12_1 = v5_1.L0(v11_2);
                                                                                                            if (v12_1 != v0_1) {
                                                                                                                if (((Boolean) v12_1).booleanValue()) {
                                                                                                                    v11_2.a = v5_1;
                                                                                                                    v11_2.b = v1_1;
                                                                                                                    v11_2.c = v10_2;
                                                                                                                    v11_2.f = 18;
                                                                                                                    v12_1 = v5_1.M(v11_2);
                                                                                                                    if (v12_1 != v0_1) {
                                                                                                                        Object v12_49 = v10_2;
                                                                                                                        v10_11 = v5_1;
                                                                                                                        void v5_7 = v1_1;
                                                                                                                        if (!((Boolean) v12_1).booleanValue()) {
                                                                                                                            v11_2.a = v10_11;
                                                                                                                            v11_2.b = 0;
                                                                                                                            v11_2.c = 0;
                                                                                                                            v11_2.f = 19;
                                                                                                                            if (v10_11.H0(v12_49, v5_7, v11_2) != v0_1) {
                                                                                                                                v11_2.a = 0;
                                                                                                                                v11_2.f = 20;
                                                                                                                                if (v10_11.R(v11_2) != v0_1) {
                                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                                                                                                    v11_2.a = v5_1;
                                                                                                                    v11_2.b = v1_1;
                                                                                                                    v11_2.c = v10_2;
                                                                                                                    v11_2.f = 17;
                                                                                                                    v12_1 = v5_1.v0(v11_2);
                                                                                                                    if (v12_1 != v0_1) {
                                                                                                                        if (((Boolean) v12_1).booleanValue()) {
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
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                            v11_2.a = v5_1;
                                                                                            v11_2.b = v1_1;
                                                                                            v11_2.c = v10_2;
                                                                                            v11_2.f = 12;
                                                                                            v12_1 = v5_1.G0(v11_2);
                                                                                            if (v12_1 != v0_1) {
                                                                                                if (((Boolean) v12_1).booleanValue()) {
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
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "不一致");
                                                                            v5_1.N(v1_1, 0, 0);
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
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
                p10 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v1_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                p10 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v1_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                p10 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v1_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 7:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 8:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 9:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 10:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 11:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 12:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 13:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 14:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 15:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 16:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 17:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 18:
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v11_2.c);
                v1_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v11_2.b);
                v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 19:
                v10_11 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v12_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public static final synthetic Object D(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.z0(p1, p3);
    }

    static synthetic Object D0(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.C0(p1, p2, p3);
    }

    public static final synthetic Object E(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.C0(p1, p2, p3);
    }

    private final Object E0(String p22, String p23, String p24, String p25, String p26, kotlin.coroutines.Continuation p27)
    {
        int v2_1;
        if (!(p27 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e0)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e0(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e0) p27);
            boolean v3_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e0) p27).i;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e0) p27).i = (v3_4 - -2147483648);
            }
        }
        int v13_1;
        Boolean v1_28;
        boolean v15_1;
        String v12_4;
        int v14_0;
        String v11_4;
        String v12_1;
        int v2_4;
        String v4_1;
        String v11_1;
        String v4_6;
        int v13_4;
        int v16_0;
        boolean v3_3;
        Boolean v1_2 = v2_1.g;
        boolean v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8 = 1;
        switch (v2_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v2_1.a = this;
                v2_1.b = p22;
                v2_1.c = p23;
                v11_4 = p24;
                v2_1.d = p24;
                v12_4 = p25;
                v2_1.e = p25;
                v2_1.f = p26;
                v2_1.i = 1;
                if (this.z0(2500, v2_1) != v3_1) {
                    v13_1 = p23;
                    v4_1 = p26;
                    v15_1 = this;
                    v14_0 = p22;
                    Boolean v1_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                    v2_1.a = v15_1;
                    v2_1.b = v14_0;
                    v2_1.c = v13_1;
                    v2_1.d = v11_4;
                    v2_1.e = v12_4;
                    v2_1.f = v4_1;
                    v2_1.i = 2;
                    v1_2 = v1_5.l0(1000, v2_1);
                    if (v1_2 != v3_1) {
                        v12_1 = v11_4;
                        v11_1 = v12_4;
                        if (((com.yunke.rpa.uni.UiObject) v1_2) == null) {
                            v2_1.a = v15_1;
                            v2_1.b = v14_0;
                            v2_1.c = v13_1;
                            v2_1.d = v12_1;
                            v2_1.e = v11_1;
                            v2_1.f = v4_1;
                            v2_1.i = 6;
                            v1_2 = v15_1.M(v2_1);
                            if (v1_2 != v3_1) {
                                if (!((Boolean) v1_2).booleanValue()) {
                                    v2_1.a = v15_1;
                                    v2_1.b = v14_0;
                                    v2_1.c = v13_1;
                                    v2_1.d = v12_1;
                                    v2_1.e = v11_1;
                                    v2_1.f = v4_1;
                                    v2_1.i = 7;
                                    v1_2 = v15_1.a0(v13_1, v2_1);
                                    if (v1_2 != v3_1) {
                                        v1_28 = ((String) v1_2);
                                        if ((v1_28 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_28, ""))) {
                                            v13_4 = v14_0;
                                            String v9_15 = v4_1;
                                            v4_6 = v12_1;
                                            if ((!kotlin.text.StringsKt.endsWith$default(v11_1, "...", 0, 2, 0)) && (!kotlin.text.StringsKt.endsWith$default(v11_1, "…", 0, 2, 0))) {
                                                v16_0 = 0;
                                            } else {
                                                com.yunke.rpa.uni.BySelector v5_4 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.removeSuffix(v11_1, "..."), "…")).toString();
                                                long v6_3 = com.yunke.helper.script.Script.a.n();
                                                String v7_2 = new StringBuilder();
                                                v7_2.append("去除省略号后的查找字符串: \'");
                                                v7_2.append(v5_4);
                                                v7_2.append("\'---");
                                                v7_2.append(v9_15);
                                                com.yunke.util.j.a(v6_3, v7_2.toString());
                                                com.yunke.rpa.uni.BySelector v5_6 = com.yunke.rpa.api.By.a.D(v9_15).w(v5_4).w0(1);
                                                v2_1.a = v13_4;
                                                v2_1.b = v4_6;
                                                v2_1.c = v1_28;
                                                v2_1.d = 0;
                                                v2_1.e = 0;
                                                v2_1.f = 0;
                                                v2_1.i = 9;
                                                int v2_5 = v5_6.l0(1000, v2_1);
                                                if (v2_5 != v3_1) {
                                                    v3_3 = v1_28;
                                                    v1_2 = v2_5;
                                                    v2_4 = v13_4;
                                                    Boolean v1_30 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                    if (v1_30 != null) {
                                                        Boolean v1_32 = com.yunke.helper.accessibility.n.N(v1_30.unwrap(), "com.ss.android.ugc.aweme:id/content");
                                                        if (v1_32 != null) {
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_32, "findNodeInfosById(it.unw…id.ugc.aweme:id/content\")");
                                                            Boolean v1_33 = v1_32.getText();
                                                            com.yunke.rpa.uni.BySelector v5_9 = com.yunke.helper.script.Script.a;
                                                            long v6_8 = v5_9.n();
                                                            String v7_5 = new StringBuilder();
                                                            v7_5.append("找到完整内容: 完整=\'");
                                                            v7_5.append(v1_33);
                                                            v7_5.append("\'");
                                                            com.yunke.util.j.a(v6_8, v7_5.toString());
                                                            if ((android.text.TextUtils.isEmpty(v1_33)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v4_6, v1_33.toString()))) {
                                                                com.yunke.util.j.a(v5_9.n(), "内容不一致");
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        }
                                                    }
                                                    v16_0 = 0;
                                                    v13_4 = v2_4;
                                                    v1_28 = v3_3;
                                                } else {
                                                    return v3_1;
                                                }
                                            }
                                        } else {
                                            v2_1.a = v14_0;
                                            v2_1.b = v12_1;
                                            v2_1.c = v11_1;
                                            v2_1.d = v4_1;
                                            v2_1.e = 0;
                                            v2_1.f = 0;
                                            v2_1.i = 8;
                                            v1_2 = v15_1.a0(v13_1, v2_1);
                                            if (v1_2 != v3_1) {
                                                v13_4 = v14_0;
                                                v1_28 = ((String) v1_2);
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                return v3_1;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到输入框");
                            Boolean v1_12 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("表情").w0(1);
                            v2_1.a = v15_1;
                            v2_1.b = v14_0;
                            v2_1.c = v13_1;
                            v2_1.d = v12_1;
                            v2_1.e = v11_1;
                            v2_1.f = v4_1;
                            v2_1.i = 3;
                            v1_2 = com.yunke.rpa.uni.BySelector.m0(v1_12, 0, v2_1, 1, 0);
                            if (v1_2 != v3_1) {
                                if (((com.yunke.rpa.uni.UiObject) v1_2) == null) {
                                } else {
                                    Boolean v1_17 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").w0(1);
                                    v2_1.a = v15_1;
                                    v2_1.b = v14_0;
                                    v2_1.c = v13_1;
                                    v2_1.d = v12_1;
                                    v2_1.e = v11_1;
                                    v2_1.f = v4_1;
                                    v2_1.i = 4;
                                    v1_2 = com.yunke.rpa.uni.BySelector.m0(v1_17, 0, v2_1, 1, 0);
                                    if (v1_2 != v3_1) {
                                        if (((com.yunke.rpa.uni.UiObject) v1_2) == null) {
                                        } else {
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                            v2_1.a = v15_1;
                                            v2_1.b = v14_0;
                                            v2_1.c = v13_1;
                                            v2_1.d = v12_1;
                                            v2_1.e = v11_1;
                                            v2_1.f = v4_1;
                                            v2_1.i = 5;
                                            if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.z0(1000, v2_1) != v3_1) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了弹出输入框，返回下");
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                }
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
            case 1:
                v4_1 = ((String) v2_1.f);
                String v11_3 = ((String) v2_1.e);
                String v12_3 = ((String) v2_1.d);
                v13_1 = ((String) v2_1.c);
                v14_0 = ((String) v2_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12_4 = v11_3;
                v11_4 = v12_3;
                break;
            case 2:
                v4_1 = ((String) v2_1.f);
                v11_1 = ((String) v2_1.e);
                v12_1 = ((String) v2_1.d);
                v13_1 = ((String) v2_1.c);
                v14_0 = ((String) v2_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v4_1 = ((String) v2_1.f);
                v11_1 = ((String) v2_1.e);
                v12_1 = ((String) v2_1.d);
                v13_1 = ((String) v2_1.c);
                v14_0 = ((String) v2_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v4_1 = ((String) v2_1.f);
                v11_1 = ((String) v2_1.e);
                v12_1 = ((String) v2_1.d);
                v13_1 = ((String) v2_1.c);
                v14_0 = ((String) v2_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 5:
                v4_1 = ((String) v2_1.f);
                v11_1 = ((String) v2_1.e);
                v12_1 = ((String) v2_1.d);
                v13_1 = ((String) v2_1.c);
                v14_0 = ((String) v2_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                v4_1 = ((String) v2_1.f);
                v11_1 = ((String) v2_1.e);
                v12_1 = ((String) v2_1.d);
                v13_1 = ((String) v2_1.c);
                v14_0 = ((String) v2_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v4_1 = ((String) v2_1.f);
                v11_1 = ((String) v2_1.e);
                v12_1 = ((String) v2_1.d);
                v13_1 = ((String) v2_1.c);
                v14_0 = ((String) v2_1.b);
                v15_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                v4_1 = ((String) v2_1.d);
                v11_1 = ((String) v2_1.c);
                v12_1 = ((String) v2_1.b);
                v13_4 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                v3_3 = ((String) v2_1.c);
                v4_6 = ((String) v2_1.b);
                v2_4 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if ((android.text.TextUtils.isEmpty(v1_28)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v13_4, v1_28))) {
            v8 = v16_0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
    }

    public static final synthetic Object F(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, String p1, String p2, String p3, String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        return p0.E0(p1, p2, p3, p4, p5, p6);
    }

    private final Object F0(com.yunke.rpa.uni.UiObject p24, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p25, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p26, kotlin.coroutines.Continuation p27)
    {
        boolean v2_1;
        if (!(p27 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f0)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f0(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f0) p27);
            Boolean v3_30 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f0) p27).j;
            if ((v3_30 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f0) p27).j = (v3_30 - -2147483648);
            }
        }
        String v6_0 = v2_1;
        Boolean v3_29;
        String v4_13;
        Boolean v3_12;
        boolean v2_4;
        int v9_2;
        int v7_8;
        Boolean v3_14;
        com.yunke.rpa.uni.UiObject v15;
        String v4_16;
        Boolean v1_1;
        Boolean v3_16;
        Boolean v1_3;
        int v7_13;
        com.yunke.rpa.uni.UiObject v5_15;
        String v14_0;
        int v7_15;
        String v4_4;
        int v7_16;
        boolean v8_12;
        Boolean v3_5;
        com.yunke.rpa.uni.UiObject v5_19;
        String v4_8;
        int v7_1;
        com.yunke.rpa.uni.UiObject v5_20;
        Boolean v3_26;
        int v7_3;
        Boolean v3_27;
        String v4_11;
        com.yunke.rpa.uni.UiObject v5_23;
        Boolean v1_11 = v6_0.h;
        boolean v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v11 = 1;
        switch (v6_0.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_11);
                Boolean v1_4 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                if (v1_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                    v1_4 = 0;
                }
                if (v1_4.getOneClickLeadEnabled() == 0) {
                    Boolean v1_6 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                    if (v1_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                        v1_6 = 0;
                    }
                    if ((v1_6.getBusinessToolEnabled() == 0) && ((p25.isFollow() == 0) && (android.text.TextUtils.isEmpty(p25.getPrivateReply())))) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备进入个人信息页，进行点赞等操作");
                v6_0.a = this;
                v1_3 = p24;
                v6_0.b = p24;
                v3_5 = p25;
                v6_0.c = p25;
                v4_4 = p26;
                v6_0.d = p26;
                v6_0.j = 1;
                if (this.h0(v6_0) != v2_2) {
                    v7_3 = this;
                    v6_0.a = v7_3;
                    v6_0.b = v1_3;
                    v6_0.c = v3_5;
                    v6_0.d = v4_4;
                    v6_0.j = 2;
                    if (v7_3.z0(500, v6_0) != v2_2) {
                        v15 = v1_3;
                        v14_0 = v3_5;
                        v1_1 = v4_4;
                        Boolean v3_8 = v7_3;
                        String v4_5 = com.yunke.rpa.api.By.a;
                        com.yunke.rpa.uni.UiObject v5_11 = v15.N(v4_5.q("android.widget.FrameLayout").w("的头像").w0(1));
                        if (v5_11 == null) {
                            v5_11 = v15.N(v4_5.X("com.ss.android.ugc.aweme:id/iv_avatar").w0(1));
                        }
                        if (v5_11 == null) {
                            int v9_0 = v3_8;
                            Boolean v3_10 = com.yunke.helper.accessibility.n.N(v15.unwrap(), "com.ss.android.ugc.aweme:id/iv_avatar");
                            if (v3_10 != null) {
                                Boolean v3_11 = v4_5.y(v3_10);
                                if (v3_11 == null) {
                                    v3_12 = v9_0;
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "老脚本找到了头像id");
                                    v4_13 = v14_0;
                                    v5_19 = v15;
                                    v6_0.a = v3_12;
                                    v6_0.b = v5_19;
                                    v6_0.c = v4_13;
                                    v6_0.d = v1_1;
                                    v6_0.j = 5;
                                    if (v3_12.z0(2000, v6_0) != v2_2) {
                                        v7_13 = v3_12;
                                        v3_27 = v1_1;
                                        v6_0.a = v7_13;
                                        v6_0.b = v5_19;
                                        v6_0.c = v4_13;
                                        v6_0.d = v3_27;
                                        v6_0.j = 6;
                                        v1_11 = v7_13.c0(v5_19, v4_13, v6_0);
                                        if (v1_11 != v2_2) {
                                            v4_16 = v3_27;
                                            Boolean v3_28 = v5_19;
                                            v5_23 = v4_13;
                                            Boolean v1_19 = ((Boolean) v1_11).booleanValue();
                                            v4_16.setFollowStatus(v1_19);
                                            boolean v8_4 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                                            if (!v8_4) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                                                v8_4 = 0;
                                            }
                                            if (v8_4.getOneClickLeadEnabled() == 0) {
                                                boolean v8_6 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                                                if (!v8_6) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                                                    v8_6 = 0;
                                                }
                                                if ((v8_6.getBusinessToolEnabled() == 0) && (android.text.TextUtils.isEmpty(v5_23.getPrivateReply()))) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_19);
                                                }
                                            }
                                            v6_0.a = v7_13;
                                            v6_0.b = v3_28;
                                            v6_0.c = v5_23;
                                            v6_0.d = v4_16;
                                            v6_0.e = v1_19;
                                            v6_0.j = 7;
                                            boolean v8_11 = com.yunke.helper.script.util.TiktokScriptUtil.a.x(v6_0);
                                            if (v8_11 != v2_2) {
                                                v3_29 = v1_19;
                                                v1_11 = v8_11;
                                                v8_12 = v7_13;
                                                v7_16 = v3_28;
                                                if (((Boolean) v1_11).booleanValue()) {
                                                    Boolean v1_23 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v10_0 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                                                    if (v10_0 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                                                        v10_0 = 0;
                                                    }
                                                    int v9_6 = com.yunke.util.GsonUtils.a.d(v10_0);
                                                    StringBuilder v10_2 = new StringBuilder();
                                                    v10_2.append("进入到发消息页面");
                                                    v10_2.append(v9_6);
                                                    com.yunke.util.j.a(v1_23, v10_2.toString());
                                                    v6_0.a = v8_12;
                                                    v6_0.b = v7_16;
                                                    v6_0.c = v5_23;
                                                    v6_0.d = v4_16;
                                                    v6_0.e = v3_29;
                                                    v6_0.j = 8;
                                                    if (v8_12.z0(2000, v6_0) != v2_2) {
                                                        v6_0.a = v8_12;
                                                        v6_0.b = v7_16;
                                                        v6_0.c = v5_23;
                                                        v6_0.d = v4_16;
                                                        v6_0.e = v3_29;
                                                        v6_0.j = 9;
                                                        v1_11 = v8_12.i0(v6_0);
                                                        if (v1_11 != v2_2) {
                                                            boolean v8_13 = v7_16;
                                                            v7_15 = v8_12;
                                                            Boolean v1_28 = ((Boolean) v1_11).booleanValue();
                                                            v4_16.setOneClickLeadStatus(v1_28);
                                                            v6_0.a = v7_15;
                                                            v6_0.b = v4_16;
                                                            v6_0.c = 0;
                                                            v6_0.d = 0;
                                                            v6_0.e = v3_29;
                                                            v6_0.f = v1_28;
                                                            v6_0.j = 10;
                                                            com.yunke.rpa.uni.UiObject v5_25 = v7_15.f0(v8_13, v5_23, v4_16, v6_0);
                                                            if (v5_25 != v2_2) {
                                                                v3_16 = v1_28;
                                                                v1_11 = v5_25;
                                                                v5_20 = v4_16;
                                                                v4_11 = v3_29;
                                                                Boolean v1_30 = ((Boolean) v1_11).booleanValue();
                                                                v6_0.a = v5_20;
                                                                v9_2 = 0;
                                                                v6_0.b = 0;
                                                                v6_0.e = v4_11;
                                                                v6_0.f = v3_16;
                                                                v6_0.g = v1_30;
                                                                v6_0.j = 11;
                                                                String v6_1 = v7_15.L(v6_0);
                                                                if (v6_1 != v2_2) {
                                                                    v2_4 = v1_30;
                                                                    v1_11 = v6_1;
                                                                    String v6_2;
                                                                    Boolean v1_32 = ((Boolean) v1_11).booleanValue();
                                                                    v5_20.setBusinessToolStatus(v1_32);
                                                                    if (v1_32 == null) {
                                                                        v6_2 = "";
                                                                    } else {
                                                                        String v14_3;
                                                                        String v6_3 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                                                                        if (v6_3 != null) {
                                                                            v14_3 = v6_3;
                                                                        } else {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                                                                            v14_3 = v9_2;
                                                                        }
                                                                        v6_2 = v14_3.getBusinessToolName();
                                                                    }
                                                                    v5_20.setBusinessToolName(v6_2);
                                                                    if ((!v2_4) && ((v4_11 == null) && ((v3_16 == null) && (v1_32 == null)))) {
                                                                        v11 = 0;
                                                                    }
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11);
                                                                } else {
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
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    v6_0.a = v9_0;
                                    v6_0.b = v15;
                                    v6_0.c = v14_0;
                                    v6_0.d = v1_1;
                                    v6_0.j = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6_0, 2, 0) != v2_2) {
                                        v3_14 = v1_1;
                                        v7_8 = v9_0;
                                        v4_8 = v14_0;
                                        v5_15 = v15;
                                        v1_1 = v3_14;
                                        v14_0 = v4_8;
                                        v15 = v5_15;
                                        v3_12 = v7_8;
                                    } else {
                                    }
                                }
                            } else {
                                Boolean v3_19 = v15.I(v4_5.q("android.widget.ImageView").w0(1));
                                if ((v3_19 != null) && (!v3_19.isEmpty())) {
                                    com.yunke.rpa.api.By.x(v4_5, ((com.yunke.rpa.uni.UiObject) v3_19.get(0)).unwrap(), 0, 0, 4, 0);
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击第一个图片");
                                    v3_12 = v9_0;
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            }
                        } else {
                            v6_0.a = v3_8;
                            v6_0.b = v15;
                            v6_0.c = v14_0;
                            v6_0.d = v1_1;
                            v6_0.j = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v5_11, 0, 0, v6_0, 2, 0) != v2_2) {
                                v3_26 = v1_1;
                                v7_1 = v3_8;
                                v4_13 = v14_0;
                                v5_19 = v15;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到的头像控件");
                                v1_1 = v3_26;
                                v3_12 = v7_1;
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                Boolean v3_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                String v4_3 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                com.yunke.rpa.uni.UiObject v5_3 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                v4_4 = v3_3;
                v3_5 = v4_3;
                v1_3 = v5_3;
                break;
            case 2:
                Boolean v3_1 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                String v4_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                com.yunke.rpa.uni.UiObject v5_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                v1_1 = v3_1;
                v14_0 = v4_1;
                v15 = v5_1;
                break;
            case 3:
                v3_26 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                v4_13 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                v5_19 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 4:
                v3_14 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                v4_8 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                v5_15 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_8 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 5:
                v3_27 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                v4_13 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                v5_19 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_13 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 6:
                v3_27 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                v4_13 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                v5_19 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_13 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 7:
                v3_29 = v6_0.e;
                v4_16 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                v5_23 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                v7_16 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_12 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 8:
                v3_29 = v6_0.e;
                v4_16 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                v5_23 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                v7_16 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_12 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 9:
                v3_29 = v6_0.e;
                v4_16 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.d);
                v5_23 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6_0.c);
                v7_16 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_12 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 10:
                v3_16 = v6_0.f;
                v4_11 = v6_0.e;
                v5_20 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.b);
                v7_15 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 11:
                v2_4 = v6_0.g;
                v3_16 = v6_0.f;
                v4_11 = v6_0.e;
                v5_20 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                v9_2 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object G(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p3, kotlin.coroutines.Continuation p4)
    {
        return p0.F0(p1, p2, p3, p4);
    }

    private final Object G0(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$g0)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$g0(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$g0) p13);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v1_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$g0) p13).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$g0) p13).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v1_11;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v11;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$g0 v4 = v0_3;
        Boolean v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入列表页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入列表页");
            Boolean v13_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("消息").v("消息，按钮").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_10.l0(1000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v1_10 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_10 != null) {
                    v4.a = v11;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 2, 0) != v0_1) {
                        v1_11 = v11;
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_11.z0(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v1_8 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_8;
            } else {
                if (v1_1 == 2) {
                    v1_11 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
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

    public static final synthetic Object H(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G0(p1);
    }

    private final Object H0(com.yunke.repository.db.table.AppInstanceModel p15, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p16, kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h0)) {
            v1_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h0(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h0) p17);
            Object v2_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h0) p17).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h0) p17).f = (v2_2 - -2147483648);
            }
        }
        void v9_4;
        Object v0_6;
        void v9_0;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v8_2;
        com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v3_2;
        void v9_2;
        String v11_3;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v8_0;
        Object v0_3 = v1_1.d;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v3_0 = v1_1.f;
        if (v3_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v8_0 = this;
            v0_6 = p15;
            v9_0 = p16;
            v11_3 = v1_1;
            v11_3.a = v8_0;
            v11_3.b = v0_6;
            v11_3.c = v9_0;
            v11_3.f = 1;
            String v1_4 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.X(v8_0, v9_0, 0, v11_3, 2, 0);
            if (v1_4 != v2_1) {
                v3_2 = v9_0;
                v9_2 = v8_0;
                v8_2 = v0_6;
                v0_3 = v1_4;
                v1_1 = v11_3;
                Object v0_9 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v0_3);
                if (v0_9 != null) {
                    if ((!android.text.TextUtils.isEmpty(v0_9.getCommentReply())) || (!android.text.TextUtils.isEmpty(v0_9.getPrivateReply()))) {
                        String v10_6 = 0;
                    } else {
                        v10_6 = 1;
                    }
                    v9_4 = v9_2.N(v0_9, v10_6, 0);
                    String v10_0 = com.yunke.helper.script.Script.a.n();
                    String v11_1 = com.yunke.util.GsonUtils.a.d(v0_9);
                    StringBuilder v12_1 = new StringBuilder();
                    v12_1.append("发送内容");
                    v12_1.append(v11_1);
                    com.yunke.util.j.a(v10_0, v12_1.toString());
                    v1_1.a = v9_4;
                    v1_1.b = v8_2;
                    v1_1.c = v3_2;
                    v1_1.f = 2;
                    if (v9_4.m0(v8_2, v0_9, v1_1) != v2_1) {
                        v1_1.a = v9_4;
                        v1_1.b = v8_2;
                        v1_1.c = v3_2;
                        v1_1.f = 3;
                        if (v9_4.h0(v1_1) != v2_1) {
                            v1_1.a = v9_4;
                            v1_1.b = v8_2;
                            v1_1.c = v3_2;
                            v1_1.f = 4;
                            if (v9_4.J0(v1_1) == v2_1) {
                            }
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v3_0 == 1) {
                v3_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_1.c);
                v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v9_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
            } else {
                if (v3_0 == 2) {
                    v3_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_1.c);
                    v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                    v9_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                } else {
                    if (v3_0 == 3) {
                        v3_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_1.c);
                        v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                        v9_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_3);
                    } else {
                        if (v3_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v3_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_1.c);
                            v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                            v9_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_3);
                            v11_3 = v1_1;
                            v0_6 = v8_2;
                            v8_0 = v9_4;
                            v9_0 = v3_2;
                        }
                    }
                }
            }
        }
        return v2_1;
    }

    public static final synthetic Object I(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.H0(p1, p2, p3);
    }

    private final Object I0(com.yunke.rpa.uni.UiObject p26, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p27, kotlin.coroutines.Continuation p28)
    {
        void v4_1;
        Boolean v1_0 = p26;
        Boolean v2_3 = p27;
        if (!(p28 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i0)) {
            v4_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i0(this, p28);
        } else {
            v4_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i0) p28);
            Boolean v5_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i0) p28).j;
            if ((v5_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i0) p28).j = (v5_3 - -2147483648);
            }
        }
        int v10_0;
        int v10_1;
        boolean v6_2;
        int v10_2;
        boolean v6_3;
        int v10_4;
        Boolean v1_1;
        Boolean v1_2;
        Boolean v1_3;
        Boolean v1_4;
        void v4_3;
        int v11_0;
        Boolean v2_0;
        boolean v9_0;
        Boolean v2_1;
        boolean v9_1;
        Boolean v5_2;
        Boolean v2_2;
        boolean v9_2;
        String v3_1 = v4_1.h;
        Boolean v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8 = 0;
        switch (v4_1.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_1);
                v10_0 = new com.yunke.common.net.entity.WechatVideoCommentMessageStatus(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                v10_0.setId(p27.getId());
                v4_1.a = this;
                v4_1.b = p26;
                v4_1.c = p27;
                v4_1.d = v10_0;
                v4_1.j = 1;
                v3_1 = this.F0(p26, p27, v10_0, v4_1);
                if (v3_1 != v5_1) {
                    v9_0 = this;
                    String v3_3 = ((Boolean) v3_1).booleanValue();
                    v4_1.a = v9_0;
                    v4_1.b = v1_0;
                    v4_1.c = v2_3;
                    v4_1.d = v10_0;
                    v4_1.e = v3_3;
                    v4_1.j = 2;
                    boolean v6_1 = v9_0.M(v4_1);
                    if (v6_1 != v5_1) {
                        v9_1 = v1_0;
                        v1_1 = v3_3;
                        v3_1 = v6_1;
                        v6_2 = v2_3;
                        v2_0 = v10_0;
                        v10_1 = v9_0;
                        if (!((Boolean) v3_1).booleanValue()) {
                            v4_1.a = v10_1;
                            v4_1.b = v9_1;
                            v4_1.c = v6_2;
                            v4_1.d = v2_0;
                            v4_1.e = v1_1;
                            v4_1.j = 3;
                            v3_1 = v10_1.d0(v9_1, v6_2, v4_1);
                            if (v3_1 != v5_1) {
                                v11_0 = v10_1;
                                v10_2 = v9_1;
                                v9_2 = v6_2;
                                v6_3 = v2_0;
                                v2_1 = v1_1;
                                v1_2 = ((Boolean) v3_1).booleanValue();
                                v4_1.a = v11_0;
                                v4_1.b = v10_2;
                                v4_1.c = v9_2;
                                v4_1.d = v6_3;
                                v4_1.e = v2_1;
                                v4_1.f = v1_2;
                                v4_1.j = 4;
                                v3_1 = v11_0.M(v4_1);
                                if (v3_1 != v5_1) {
                                    if (!((Boolean) v3_1).booleanValue()) {
                                        v4_1.a = v11_0;
                                        v4_1.b = v9_2;
                                        v4_1.c = v6_3;
                                        v4_1.d = 0;
                                        v4_1.e = v2_1;
                                        v4_1.f = v1_2;
                                        v4_1.j = 5;
                                        v3_1 = v11_0.g0(v10_2, v9_2, v4_1);
                                        if (v3_1 != v5_1) {
                                            v2_2 = v1_2;
                                            v1_3 = v2_1;
                                            v10_4 = v11_0;
                                            String v3_14 = ((Boolean) v3_1).booleanValue();
                                            v4_1.a = v10_4;
                                            v4_1.b = v9_2;
                                            v4_1.c = v6_3;
                                            v4_1.e = v1_3;
                                            v4_1.f = v2_2;
                                            v4_1.g = v3_14;
                                            v4_1.j = 6;
                                            void v4_2 = v10_4.M(v4_1);
                                            if (v4_2 != v5_1) {
                                                v5_2 = v1_3;
                                                v1_4 = v3_14;
                                                v3_1 = v4_2;
                                                v4_3 = v10_4;
                                                if (!((Boolean) v3_1).booleanValue()) {
                                                    if ((v5_2 != null) || ((v2_2 != null) || (v1_4 != null))) {
                                                        v8 = 1;
                                                    }
                                                    String v3_17;
                                                    v4_3.N(v9_2, v8, 1);
                                                    if (v8 == 0) {
                                                        v3_17 = "3";
                                                    } else {
                                                        v3_17 = "2";
                                                    }
                                                    v6_3.setReplyStatus(v3_17);
                                                    v6_3.setCommentReplyStatus(v1_4);
                                                    v6_3.setLikeStatus(v2_2);
                                                    com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.A(v6_3);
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
            case 1:
                Boolean v1_14 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.d);
                v2_3 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v4_1.c);
                boolean v6_11 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v9_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                v10_0 = v1_14;
                v1_0 = v6_11;
                break;
            case 2:
                v1_1 = v4_1.e;
                v2_0 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.d);
                v6_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v4_1.c);
                v9_1 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 3:
                v1_1 = v4_1.e;
                v2_0 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.d);
                v6_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v4_1.c);
                v9_1 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 4:
                v1_2 = v4_1.f;
                v2_1 = v4_1.e;
                v6_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.d);
                v9_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v4_1.c);
                v10_2 = ((com.yunke.rpa.uni.UiObject) v4_1.b);
                v11_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            case 5:
                Boolean v1_12 = v4_1.f;
                Boolean v2_5 = v4_1.e;
                v6_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.c);
                v9_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v4_1.b);
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                v2_2 = v1_12;
                v1_3 = v2_5;
                break;
            case 6:
                v1_4 = v4_1.g;
                v2_2 = v4_1.f;
                v5_2 = v4_1.e;
                v6_3 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v4_1.c);
                v9_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v4_1.b);
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_1;
    }

    public static final synthetic Object J(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.I0(p1, p2, p3);
    }

    public static final synthetic Object K(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.L0(p1);
    }

    private final Object L(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a)) {
            v0_4 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a) p12);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v1_8 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a) p12).d;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a) p12).d = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a v4 = v0_4;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v1_1;
        Object v12_4 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_4);
                Object v12_16 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                if (v12_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                    v12_16 = 0;
                }
                if (v12_16.getBusinessToolEnabled() != 0) {
                    Object v12_18 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                    if (v12_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                        v12_18 = 0;
                    }
                    if (!android.text.TextUtils.isEmpty(v12_18.getBusinessToolName())) {
                        Object v12_23 = com.yunke.rpa.api.By.a.z("关闭面板").w0(1);
                        v4.a = this;
                        v4.d = 1;
                        v12_4 = v12_23.l0(2000, v4);
                        if (v12_4 != v0_2) {
                            v1_1 = this;
                            if (((com.yunke.rpa.uni.UiObject) v12_4) != null) {
                                v4.a = v1_1;
                                v4.d = 5;
                                v12_4 = v1_1.U(v4);
                                if (v12_4 != v0_2) {
                                    if (((Boolean) v12_4).booleanValue()) {
                                        v4.a = v1_1;
                                        v4.d = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(4000, v4) != v0_2) {
                                            Object v12_9 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
                                            if (v12_9 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                                                v12_9 = 0;
                                            }
                                            Object v12_10 = v12_9.getBusinessToolName();
                                            v4.a = 0;
                                            v4.d = 7;
                                            Object v12_11 = v1_1.Q(v12_10, v4);
                                            if (v12_11 != v0_2) {
                                                return v12_11;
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
                                Object v12_27 = com.yunke.rpa.api.By.a.z("更多面板").w0(1);
                                v4.a = v1_1;
                                v4.d = 2;
                                v12_4 = v12_27.l0(2000, v4);
                                if (v12_4 != v0_2) {
                                    com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v10 = v1_1;
                                    com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v1_12 = ((com.yunke.rpa.uni.UiObject) v12_4);
                                    if (v1_12 == null) {
                                        v1_1 = v10;
                                    } else {
                                        v4.a = v10;
                                        v4.d = 3;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_12, 0, 0, v4, 2, 0) != v0_2) {
                                            v1_1 = v10;
                                            v4.a = v1_1;
                                            v4.d = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 1:
                v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 2:
                v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 3:
                v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 4:
                v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 5:
                v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 6:
                v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_4);
                return v12_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    private final Object L0(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l0)) {
            v0_4 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l0(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l0) p13);
            long v1_14 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l0) p13).d;
            if ((v1_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l0) p13).d = (v1_14 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l0 v4 = v0_4;
        Object v13_1;
        long v1_11;
        long v1_3;
        Object v13_17;
        com.yunke.rpa.uni.UiObject v11;
        long v1_4;
        Object v13_8 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_8);
                Object v13_16 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("互动消息");
                v4.a = this;
                v4.d = 1;
                v13_8 = v13_16.l0(3000, v4);
                if (v13_8 != v0_2) {
                    v11 = this;
                    long v1_18 = ((com.yunke.rpa.uni.UiObject) v13_8);
                    if (v1_18 == 0) {
                        v13_17 = 0;
                        if (v13_17 != null) {
                            v1_4 = v11;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了互动消息页面");
                            v4.a = v1_4;
                            v4.d = 5;
                            if (v1_4.z0(2000, v4) != v0_2) {
                                v4.a = 0;
                                v4.d = 6;
                                Object v13_10 = v1_4.O(v4);
                                if (v13_10 != v0_2) {
                                    return v13_10;
                                } else {
                                }
                            } else {
                            }
                        } else {
                            Object v13_26 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("互动消息").w0(1);
                            v4.a = v11;
                            v4.d = 3;
                            v13_8 = v13_26.l0(1000, v4);
                            if (v13_8 != v0_2) {
                                long v1_2 = ((com.yunke.rpa.uni.UiObject) v13_8);
                                if (v1_2 == 0) {
                                    v13_1 = 0;
                                    if (v13_1 != null) {
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    v4.a = v11;
                                    v4.d = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v4, 3, 0) != v0_2) {
                                        v1_3 = v11;
                                        v13_1 = kotlin.Unit.INSTANCE;
                                        v11 = v1_3;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                        if ((!v1_18.isClickable()) || (!v1_18.isEnabled())) {
                            v4.a = v11;
                            v4.d = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v1_18, 0, 0, v4, 2, 0) != v0_2) {
                                v1_11 = v11;
                                v11 = v1_11;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击互动消息");
                                v13_17 = kotlin.Unit.INSTANCE;
                            } else {
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v1_18, 0, 0, 2, 0);
                        }
                    }
                } else {
                }
            case 1:
                long v1_13 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_8);
                v11 = v1_13;
                break;
            case 2:
                v1_11 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_8);
                break;
            case 3:
                long v1_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_8);
                v11 = v1_9;
                break;
            case 4:
                v1_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_8);
                break;
            case 5:
                v1_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_8);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_8);
                return v13_8;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    private final Object M(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.d;
            if (v1_1 == null) {
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.d = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final void N(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p8, boolean p9, boolean p10)
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v3 = v0_1;
        if (p9 == null) {
            com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao v1_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v1_1).getTiktokVideoCommentAggregateChatDao().updateAggregateChatSend(p10, v3, p8.getId(), 0, (p8.getFailuresNumber() + 1));
            return;
        } else {
            String v10_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v10_1).getTiktokVideoCommentAggregateChatDao().deleteTask(v3, p8.getId());
            this.l0(p8);
            return;
        }
    }

    private final Object O(kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b) p19);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v3_14 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b) p19).d;
            if ((v3_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b) p19).d = (v3_14 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b v6 = v2_1;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v3_11;
        int v19_1;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v3_7;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v14_0;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v3_3;
        Object v1_23;
        Object v1_6 = v6.b;
        String v2_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                Object v1_22 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("全部消息");
                v6.a = this;
                v6.d = 1;
                v1_6 = v1_22.l0(2000, v6);
                if (v1_6 != v2_4) {
                    v3_11 = this;
                    v1_23 = ((com.yunke.rpa.uni.UiObject) v1_6);
                    if (v1_23 != null) {
                        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v3_15 = v1_23;
                        Object v1_28 = v3_11;
                        if (v3_15 != null) {
                            v6.a = v1_28;
                            v6.d = 3;
                            v19_1 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v3_15, 0, 0, v6, 2, 0) != v2_4) {
                                v3_7 = v1_28;
                                v6.a = v3_7;
                                v6.d = 4;
                                if (v3_7.z0(1000, v6) != v2_4) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入收到的评论列表");
                                    Object v1_5 = com.yunke.rpa.api.By.a.z("收到的评论");
                                    v6.a = v3_7;
                                    v6.d = 5;
                                    v1_6 = v1_5.l0(2000, v6);
                                    if (v1_6 != v2_4) {
                                        v14_0 = v3_7;
                                        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v3_2 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                        if (v3_2 != null) {
                                            if ((!v3_2.isClickable()) || (!v3_2.isEnabled())) {
                                                v6.a = v14_0;
                                                v6.d = 6;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_2, 0, 0, v6, 2, 0) != v2_4) {
                                                    v3_3 = v14_0;
                                                    v14_0 = v3_3;
                                                    v6.a = 0;
                                                    v6.d = 7;
                                                    if (v14_0.z0(1000, v6) != v2_4) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.rpa.uni.UiObject.u(v3_2, v19_1, v19_1, 2, 0);
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19_1);
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到选择按钮111");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        Object v1_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("互动消息").w0(1);
                        v6.a = v3_11;
                        v6.d = 2;
                        v1_6 = v1_27.l0(2000, v6);
                        if (v1_6 != v2_4) {
                            v1_23 = ((com.yunke.rpa.uni.UiObject) v1_6);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_11 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 2:
                v3_11 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 3:
                v3_7 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v19_1 = 0;
                break;
            case 4:
                v3_7 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v19_1 = 0;
                break;
            case 5:
                v3_7 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v19_1 = 0;
                break;
            case 6:
                v3_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_6);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_4;
    }

    private final Object P(int p29, kotlin.coroutines.Continuation p30)
    {
        String v2_1;
        if (!(p30 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c(this, p30);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c) p30);
            int v3_19 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c) p30).g;
            if ((v3_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c) p30).g = (v3_19 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$c v6 = v2_1;
        int v1_1;
        Boolean v4_10;
        com.yunke.rpa.uni.UiObject v12_3;
        Boolean v4_1;
        Boolean v10_4;
        Boolean v4_11;
        com.yunke.rpa.uni.UiObject v12_4;
        int v15;
        int v14_0;
        int v1_21;
        Boolean v4_3;
        Boolean v10_9;
        int v3_14;
        Boolean v10_2;
        int v3_0;
        String v7_0;
        int v3_11;
        int v1_2 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6.a = this;
                v1_1 = p29;
                v6.c = p29;
                v6.g = 1;
                if (this.z0(5000, v6) != v2_2) {
                    v10_4 = this;
                    String v7_5 = com.yunke.rpa.api.By.a.q("TextView").n0("所有照片");
                    v6.a = v10_4;
                    v6.c = v1_1;
                    v6.g = 2;
                    String v7_6 = v7_5.l0(1000, v6);
                    if (v7_6 != v2_2) {
                        v10_2 = v1_1;
                        v1_2 = v7_6;
                        v7_0 = v10_4;
                        int v3_4;
                        int v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        StringBuilder v8_2 = com.yunke.helper.script.Script.a.n();
                        if (v1_3 == 0) {
                            v3_4 = 0;
                        } else {
                            v3_4 = 1;
                        }
                        String v5_1 = new StringBuilder();
                        v5_1.append("所有照片");
                        v5_1.append(v3_4);
                        com.yunke.util.j.a(v8_2, v5_1.toString());
                        if (v1_3 == 0) {
                            v14_0 = 1;
                            v15 = 0;
                            v6.a = v7_0;
                            v6.c = v10_2;
                            v6.g = 7;
                            v1_2 = v7_0.M(v6);
                            if (v1_2 != v2_2) {
                                v4_3 = v7_0;
                                v3_11 = v10_2;
                                if (!((Boolean) v1_2).booleanValue()) {
                                    int v1_16 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(v14_0);
                                    v6.a = v4_3;
                                    v6.c = v3_11;
                                    v6.g = 8;
                                    v1_2 = v1_16.l0(2000, v6);
                                    if (v1_2 != v2_2) {
                                        StringBuilder v8_4;
                                        int v1_17 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        String v5_6 = com.yunke.helper.script.Script.a;
                                        String v7_9 = v5_6.n();
                                        if (v1_17 != 0) {
                                            v8_4 = 0;
                                        } else {
                                            v8_4 = v14_0;
                                        }
                                        Boolean v10_6 = new StringBuilder();
                                        v10_6.append("vpNode");
                                        v10_6.append(v8_4);
                                        com.yunke.util.j.a(v7_9, v10_6.toString());
                                        if (v1_17 != 0) {
                                            int v1_18 = v1_17.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v14_0));
                                            if (v1_18 != 0) {
                                                int v1_19;
                                                if (v1_18.size() <= v14_0) {
                                                    v1_19 = v1_18.get(0);
                                                } else {
                                                    v1_19 = v1_18.get((v1_18.size() - v14_0));
                                                }
                                                int v1_20 = ((com.yunke.rpa.uni.UiObject) v1_19);
                                                String v7_16 = v1_20.p();
                                                if (v7_16 != null) {
                                                    if (v3_11 > v7_16) {
                                                        v3_11 = v7_16;
                                                    }
                                                    String v7_17 = v1_20.getChildCount();
                                                    if (v7_17 < v3_11) {
                                                        v3_11 = v7_17;
                                                    }
                                                    String v5_7 = v5_6.n();
                                                    StringBuilder v8_9 = new StringBuilder();
                                                    v8_9.append("recyclerView");
                                                    v8_9.append(0);
                                                    v8_9.append("---");
                                                    v8_9.append(v3_11);
                                                    v8_9.append("---");
                                                    v8_9.append(v7_17);
                                                    com.yunke.util.j.a(v5_7, v8_9.toString());
                                                    v10_9 = v1_20;
                                                    v1_21 = 0;
                                                    if (v1_21 >= v3_11) {
                                                        int v1_24 = com.yunke.rpa.api.By.a.q("android.widget.Button").o0("发送");
                                                        v6.a = v4_3;
                                                        v6.b = v15;
                                                        v6.g = 12;
                                                        v1_2 = v1_24.l0(3000, v6);
                                                        if (v1_2 != v2_2) {
                                                            v3_14 = v4_3;
                                                            StringBuilder v8_10;
                                                            com.yunke.rpa.uni.UiObject v16_1 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                            int v1_26 = com.yunke.helper.script.Script.a.n();
                                                            if (v16_1 != null) {
                                                                v8_10 = 0;
                                                            } else {
                                                                v8_10 = v14_0;
                                                            }
                                                            Boolean v4_6 = new StringBuilder();
                                                            v4_6.append("发送===");
                                                            v4_6.append(v8_10);
                                                            com.yunke.util.j.a(v1_26, v4_6.toString());
                                                            if (v16_1 == null) {
                                                                int v1_27 = com.yunke.rpa.api.By.a;
                                                                com.yunke.rpa.api.By.h(v1_27, 0, 0, 2, v15);
                                                                com.yunke.rpa.api.By.h(v1_27, 0, 0, 2, v15);
                                                                v6.a = v15;
                                                                v6.g = 15;
                                                                v1_2 = v3_14.M(v6);
                                                                if (v1_2 != v2_2) {
                                                                    if (!((Boolean) v1_2).booleanValue()) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                v6.a = v3_14;
                                                                v6.g = 13;
                                                                int v19_0 = v6;
                                                                if (com.yunke.rpa.uni.UiObject.B(v16_1, 0, 0, v19_0, 2, 0) != v2_2) {
                                                                    v6 = v19_0;
                                                                    v6.a = v3_14;
                                                                    v6.g = 14;
                                                                    if (v3_14.z0(3000, v6) != v2_2) {
                                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v15);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        String v5_9 = v10_9.o(v1_21);
                                                        if (v5_9 != null) {
                                                            String v7_22 = com.yunke.helper.script.Script.a.n();
                                                            StringBuilder v8_12 = new StringBuilder();
                                                            v8_12.append("recyclerView--复选框--");
                                                            v8_12.append(v1_21);
                                                            com.yunke.util.j.a(v7_22, v8_12.toString());
                                                            String v7_23 = com.yunke.rpa.api.By.a;
                                                            StringBuilder v8_18 = v5_9.N(v7_23.q("com.bytedance.ies.dmt.ui.widget.DmtTextView").w("复选框").w0(v14_0));
                                                            if (v8_18 == null) {
                                                                v8_18 = v5_9.N(v7_23.X("com.ss.android.ugc.aweme:id/obb").w0(v14_0));
                                                            }
                                                            if (v8_18 == null) {
                                                                v8_18 = v5_9.N(v7_23.X("com.ss.android.ugc.aweme:id/n92").w0(v14_0));
                                                            }
                                                            if (v8_18 != null) {
                                                                com.yunke.rpa.uni.UiObject v18_1 = v7_23.y(v8_18.unwrap());
                                                                if (v18_1 == null) {
                                                                    String v5_14 = com.yunke.helper.script.Script.a.n();
                                                                    String v7_26 = new StringBuilder();
                                                                    v7_26.append("recyclerView--复选框--");
                                                                    v7_26.append(v1_21);
                                                                    v7_26.append("--点击");
                                                                    com.yunke.util.j.a(v5_14, v7_26.toString());
                                                                    v12_4 = v4_3;
                                                                    v4_11 = v1_21;
                                                                    v6.a = v12_4;
                                                                    v6.b = v10_9;
                                                                    v6.c = v4_11;
                                                                    v6.d = v3_11;
                                                                    v6.g = 11;
                                                                    if (v12_4.z0(1000, v6) != v2_2) {
                                                                    }
                                                                } else {
                                                                    v6.a = v4_3;
                                                                    v6.b = v10_9;
                                                                    v6.c = v1_21;
                                                                    v6.d = v3_11;
                                                                    v6.g = 10;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v18_1, 0, 0, v6, 2, 0) != v2_2) {
                                                                        v12_3 = v4_3;
                                                                        v4_10 = v1_21;
                                                                        v1_21 = v4_10;
                                                                        v4_3 = v12_3;
                                                                    }
                                                                }
                                                            } else {
                                                                int v19_2 = (v5_9.l().right - ((v5_9.l().right - v5_9.l().left) / 25));
                                                                int v20_2 = (v5_9.l().top + ((v5_9.l().bottom - v5_9.l().top) / 25));
                                                                v6.a = v4_3;
                                                                v6.b = v10_9;
                                                                v6.c = v1_21;
                                                                v6.d = v3_11;
                                                                v6.g = 9;
                                                                if (com.yunke.rpa.api.By.R(v7_23, v19_2, v20_2, 0, 0, v6, 8, 0) != v2_2) {
                                                                    v12_4 = v4_3;
                                                                    v4_11 = v1_21;
                                                                    int v1_39 = com.yunke.helper.script.Script.a.n();
                                                                    String v5_20 = new StringBuilder();
                                                                    v5_20.append("recyclerView111--复选框--");
                                                                    v5_20.append(v4_11);
                                                                    v5_20.append("--坐标点击");
                                                                    com.yunke.util.j.a(v1_39, v5_20.toString());
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            }
                                        }
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                            v6.a = v7_0;
                            v6.c = v10_2;
                            v6.g = 3;
                            v14_0 = 1;
                            v15 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v6, 2, 0) != v2_2) {
                                v4_1 = v7_0;
                                v3_0 = v10_2;
                                v6.a = v4_1;
                                v6.c = v3_0;
                                v6.g = 4;
                                if (v4_1.z0(2000, v6) != v2_2) {
                                    v6.a = v4_1;
                                    v6.c = v3_0;
                                    v6.g = 5;
                                    if (v4_1.b0(v6) != v2_2) {
                                        v6.a = v4_1;
                                        v6.c = v3_0;
                                        v6.g = 6;
                                        if (v4_1.z0(1500, v6) != v2_2) {
                                            v10_2 = v3_0;
                                            v7_0 = v4_1;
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
                int v3_2 = v6.c;
                v10_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v3_2;
                break;
            case 2:
                int v3_1 = v6.c;
                Boolean v10_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_0 = v10_1;
                v10_2 = v3_1;
                break;
            case 3:
                v3_0 = v6.c;
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 4:
                v3_0 = v6.c;
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 5:
                v3_0 = v6.c;
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 6:
                v3_0 = v6.c;
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 7:
                v3_11 = v6.c;
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 8:
                v3_11 = v6.c;
                v4_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 9:
                v3_11 = v6.d;
                v4_11 = v6.c;
                v10_9 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v12_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 10:
                v3_11 = v6.d;
                v4_10 = v6.c;
                v10_9 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v12_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 11:
                v3_11 = v6.d;
                v4_11 = v6.c;
                v10_9 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v12_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 12:
                v3_14 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 13:
                v3_14 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 14:
                v3_14 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                v15 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v1_21 = (v4_11 + 1);
        v4_3 = v12_4;
    }

    private final Object Q(String p24, kotlin.coroutines.Continuation p25)
    {
        String v2_1;
        if (!(p25 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d) p25);
            int v3_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d) p25).f;
            if ((v3_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d) p25).f = (v3_6 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d v6 = v2_1;
        Object v4_1;
        int v3_4;
        int v1_9;
        int v3_10;
        int v5_18;
        int v5_9;
        int v1_1;
        Object v4_4;
        int v3_3;
        Object v4_5;
        int v3_0;
        int v1_5 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                int v1_37 = com.yunke.rpa.api.By.a.z("高级在线预约").w0(1);
                v6.a = this;
                v3_10 = p24;
                v6.b = p24;
                v6.f = 1;
                v1_5 = v1_37.l0(1000, v6);
                if (v1_5 != v2_2) {
                    v5_18 = this;
                    int v1_38 = ((com.yunke.rpa.uni.UiObject) v1_5);
                    if (v1_38 != 0) {
                        v3_0 = v1_38;
                        v1_1 = v3_10;
                        v4_1 = v5_18;
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了高级在线预约");
                        v6.a = v4_1;
                        v6.b = v1_1;
                        v6.f = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v3_0, 0, 0, v6, 2, 0) != v2_2) {
                            v3_3 = v1_1;
                            v4_4 = v4_1;
                            v6.a = v4_4;
                            v6.b = v3_3;
                            v6.f = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                v1_9 = 0;
                                int v5_7 = com.yunke.rpa.api.By.a.R0(v3_3).w0(1);
                                v6.a = v4_4;
                                v6.b = v3_3;
                                v6.c = v1_9;
                                v6.f = 5;
                                int v5_8 = v5_7.l0(2000, v6);
                                if (v5_8 != v2_2) {
                                    v3_4 = v1_9;
                                    v1_5 = v5_8;
                                    v5_9 = v4_4;
                                    v4_5 = v3_3;
                                    Object v16_2 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                    if (v16_2 == null) {
                                        v6.a = v5_9;
                                        v6.b = v4_5;
                                        v6.c = v3_4;
                                        v6.f = 11;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                            v6.a = v5_9;
                                            v6.b = v4_5;
                                            v6.c = v3_4;
                                            v6.f = 12;
                                            if (v5_9.t0(v6) != v2_2) {
                                                v1_9 = (v3_4 + 1);
                                                if (v1_9 < 5) {
                                                    v3_3 = v4_5;
                                                    v4_4 = v5_9;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        v6.a = v5_9;
                                        v6.b = v4_5;
                                        v6.c = v3_4;
                                        v6.f = 6;
                                        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d v19_0 = v6;
                                        if (com.yunke.rpa.uni.UiObject.B(v16_2, 0, 0, v19_0, 2, 0) != v2_2) {
                                            v6 = v19_0;
                                            int v1_13 = com.yunke.helper.script.Script.a.n();
                                            int v7_5 = new StringBuilder();
                                            v7_5.append("找到了");
                                            v7_5.append(v4_5);
                                            v7_5.append("在线预约");
                                            com.yunke.util.j.a(v1_13, v7_5.toString());
                                            v6.a = v5_9;
                                            v6.b = v4_5;
                                            v6.c = v3_4;
                                            v6.f = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                int v1_18 = com.yunke.rpa.api.By.a.z("发送").w0(1);
                                                v6.a = v5_9;
                                                v6.b = v4_5;
                                                v6.c = v3_4;
                                                v6.f = 8;
                                                v1_5 = v1_18.l0(1000, v6);
                                                if (v1_5 != v2_2) {
                                                    Object v16_4 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                    if (v16_4 == null) {
                                                    } else {
                                                        v6.a = 0;
                                                        v6.b = 0;
                                                        v6.f = 9;
                                                        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$d v19_1 = v6;
                                                        if (com.yunke.rpa.uni.UiObject.B(v16_4, 0, 0, v19_1, 2, 0) != v2_2) {
                                                            v6 = v19_1;
                                                            v6.f = 10;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        int v1_4 = com.yunke.rpa.api.By.a.R0("高级在线预约").w0(1);
                        v6.a = v5_18;
                        v6.b = v3_10;
                        v6.f = 2;
                        v1_5 = v1_4.l0(3000, v6);
                        if (v1_5 != v2_2) {
                            v4_1 = v5_18;
                            int v1_6 = ((com.yunke.rpa.uni.UiObject) v1_5);
                            if (v1_6 != 0) {
                                v3_0 = v1_6;
                                v1_1 = v3_10;
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入页面8秒还是没查到高级在线预约，退出");
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_10 = ((String) v6.b);
                v5_18 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 2:
                v3_10 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                v3_3 = ((String) v6.b);
                v4_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                v3_3 = ((String) v6.b);
                v4_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
                v3_4 = v6.c;
                v4_5 = ((String) v6.b);
                v5_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                v3_4 = v6.c;
                v4_5 = ((String) v6.b);
                v5_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 7:
                v3_4 = v6.c;
                v4_5 = ((String) v6.b);
                v5_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 8:
                v3_4 = v6.c;
                v4_5 = ((String) v6.b);
                v5_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 11:
                v3_4 = v6.c;
                v4_5 = ((String) v6.b);
                v5_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 12:
                v3_4 = v6.c;
                v4_5 = ((String) v6.b);
                v5_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object R(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e) p10);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e) p10).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$e) p10).g = (v1_2 - -2147483648);
            }
        }
        int v4_1;
        void v6_0;
        int v2_3;
        kotlin.Unit v5_0;
        kotlin.Unit v10_1 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.g;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            int v2_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
            kotlin.Unit v10_5 = com.yunke.repository.db.AppDB.Companion.get(v2_1).getTiktokVideoCommentAggregateChatDao().getTasksWithFailuresAndDistinctTaskKey();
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
                v6_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                v4_1++;
            }
        }
        if (v4_1 >= v2_3) {
            return kotlin.Unit.INSTANCE;
        } else {
            v6_0 = v6_0.j0(((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v5_0.get(v4_1)), -1);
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

    private final Object S(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f) p7);
            int v1_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$f) p7).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (this.z0(2000, v0_3) == v1_1) {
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
                    v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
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

    private final Object T(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$g(p4, 0), p5);
    }

    private final Object U(kotlin.coroutines.Continuation p19)
    {
        int v1_1;
        if (!(p19 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h)) {
            v1_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h) p19);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h) p19).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$h) p19).d = (v2_2 - -2147483648);
            }
        }
        Object v0_3;
        int v4_1;
        Object v0_2 = v1_1.b;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.d;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_2);
            v0_3 = 0;
            int v4_4 = com.yunke.rpa.api.By.a.q("android.widget.GridView").w0(1);
            v1_1.a = v0_3;
            v1_1.d = 1;
            int v4_5 = v4_4.l0(2000, v1_1);
            if (v4_5 != v3_0) {
                v4_1 = v0_3;
                v0_2 = v4_5;
                int v15_1 = v1_1;
                Object v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2);
                if (v0_4 != null) {
                    com.yunke.rpa.uni.UiObject v12_2 = v0_4.N(com.yunke.rpa.api.By.a.R0("经营工具").w0(1));
                    if (v12_2 != null) {
                        v15_1.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v12_2, 0, 0, v15_1, 2, 0) != v3_0) {
                            v1_1 = v15_1;
                            v1_1.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) == v3_0) {
                                return v3_0;
                            }
                        }
                    } else {
                        com.yunke.helper.accessibility.n.p1(v0_4, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                        v15_1.a = v4_1;
                        v15_1.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v15_1) != v3_0) {
                            v1_1 = v15_1;
                            v0_3 = (v4_1 + 1);
                            if (v0_3 < 4) {
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_2);
            } else {
                if (v4_0 == 2) {
                    v4_1 = v1_1.a;
                    kotlin.ResultKt.throwOnFailure(v0_2);
                } else {
                    if (v4_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_2);
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v0_2);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object W(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p4, String p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$j(p4, p5, 0), p6);
    }

    static synthetic Object X(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        return p0.W(p1, p2, p3);
    }

    private final java.util.List Y(String p5)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p5)) {
                boolean v5_4 = ((java.util.List) com.blankj.utilcode.util.k0.i(p5, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
                if (v5_4) {
                    java.util.ArrayList v1_1 = new java.util.ArrayList();
                    boolean v5_1 = v5_4.iterator();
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
            } else {
                return 0;
            }
        } catch (Exception) {
        }
        return 0;
    }

    private final Object Z(com.yunke.repository.db.table.AppInstanceModel p13, kotlin.coroutines.Continuation p14)
    {
        Boolean v13_11;
        if (!(p14 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k)) {
            v13_11 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k(this, p14);
        } else {
            v13_11 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k) p14);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v0_10 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k) p14).d;
            if ((v0_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k) p14).d = (v0_10 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k v3 = v13_11;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v11;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v0_5;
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
                    com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v0_12 = ((com.yunke.rpa.uni.UiObject) v13_9);
                    if (v0_12 != null) {
                        v3.a = v11;
                        v3.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v0_12, 0, 0, v3, 2, 0) != v14_2) {
                            v0_5 = v11;
                            v3.a = 0;
                            v3.d = 3;
                            if (v0_5.z0(1000, v3) != v14_2) {
                                Boolean v13_22 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(1);
                                v3.d = 4;
                                v13_9 = v13_22.l0(2000, v3);
                                if (v13_9 != v14_2) {
                                    Boolean v13_24 = ((com.yunke.rpa.uni.UiObject) v13_9);
                                    if (v13_24 == null) {
                                    } else {
                                        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v0_19 = v13_24.N(com.yunke.rpa.api.By.a.A("评论").w0(1));
                                        if (v0_19 == null) {
                                            if (v8 != null) {
                                                v8 = kotlin.Unit.INSTANCE;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                            v3.d = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v0_19, 0, 0, v3, 2, 0) != v14_2) {
                                                v3.d = 6;
                                                if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.z0(1500, v3) != v14_2) {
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
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v0_7 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_9);
                v11 = v0_7;
                break;
            case 2:
                v0_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3.a);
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

    public static final synthetic Object a(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.L(p1);
    }

    private final Object a0(String p26, kotlin.coroutines.Continuation p27)
    {
        String v2_4;
        if (!(p27 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l)) {
            v2_4 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l(this, p27);
        } else {
            v2_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l) p27);
            String v3_24 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l) p27).e;
            if ((v3_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$l) p27).e = (v3_24 - -2147483648);
            }
        }
        String v4_19;
        String v2_1;
        String v1_15;
        int v12_6;
        String v1_3 = v2_4.c;
        String v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v2_4.e;
        String v6_6 = 3;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_3);
            v2_4.a = this;
            v1_15 = p26;
            v2_4.b = p26;
            v2_4.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v2_4) != v3_2) {
                v12_6 = this;
                String v4_17 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(1);
                v2_4.a = v12_6;
                v2_4.b = v1_15;
                v2_4.e = 2;
                String v4_18 = v4_17.l0(1000, v2_4);
                if (v4_18 != v3_2) {
                    v4_19 = v1_15;
                    v1_3 = v4_18;
                    String v1_27 = ((com.yunke.rpa.uni.UiObject) v1_3);
                    if (v1_27 != null) {
                        String v1_28 = v1_27.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
                        if ((v1_28 != null) && (!v1_28.isEmpty())) {
                            String v10_20 = kotlin.collections.CollectionsKt.listOf(new String[] {"浏览", "评论", "赞", "收藏"}));
                            String v1_29 = v1_28.iterator();
                            int v13_0 = 0;
                            while (v1_29.hasNext()) {
                                int v14_2 = ((com.yunke.rpa.uni.UiObject) v1_29.next()).Q0();
                                int v15_1 = com.yunke.helper.script.Script.a.n();
                                String v6_1 = new StringBuilder();
                                v6_1.append("检查文本: \'");
                                v6_1.append(v14_2);
                                v6_1.append("\'");
                                com.yunke.util.j.a(v15_1, v6_1.toString());
                                String v6_3 = v10_20.iterator();
                                while (v6_3.hasNext()) {
                                    int v7_3 = ((String) v6_3.next());
                                    if (kotlin.text.StringsKt.contains$default(v14_2, v7_3, 0, 2, 0)) {
                                        v13_0++;
                                        String v6_5 = com.yunke.helper.script.Script.a.n();
                                        int v14_4 = new StringBuilder();
                                        v14_4.append("找到关键词: ");
                                        v14_4.append(v7_3);
                                        v14_4.append(", 当前匹配数: ");
                                        v14_4.append(v13_0);
                                        com.yunke.util.j.a(v6_5, v14_4.toString());
                                        break;
                                    }
                                }
                                v6_6 = 3;
                            }
                            if (v13_0 >= v6_6) {
                                v2_4.a = v4_19;
                                v2_4.b = 0;
                                v2_4.e = 3;
                                v1_3 = v12_6.S(v2_4);
                                if (v1_3 != v3_2) {
                                    v2_1 = v4_19;
                                    String v1_6 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                    if (v1_6 != null) {
                                        String v3_3 = v1_6.p();
                                        if (v3_3 != null) {
                                            String v4_1 = v1_6.o(0);
                                            if (v4_1 != null) {
                                                int v7_9;
                                                String v6_7 = com.yunke.rpa.api.By.a;
                                                if (v4_1.N(v6_7.q("android.widget.TextView").n0("AI评论总结")) == null) {
                                                    v7_9 = 1;
                                                } else {
                                                    v7_9 = 1;
                                                    if (v3_3 > 1) {
                                                        v4_1 = v1_6.o(1);
                                                        if (v4_1 == null) {
                                                            return 0;
                                                        }
                                                    }
                                                }
                                                String v1_8 = v4_1.I(v6_7.q("android.widget.TextView"));
                                                if ((v1_8 != null) && (!v1_8.isEmpty())) {
                                                    String v3_6 = new java.util.ArrayList();
                                                    String v4_2 = v1_8.size();
                                                    StringBuilder v5_1 = 0;
                                                    while (v5_1 < v4_2) {
                                                        String v6_21 = ((com.yunke.rpa.uni.UiObject) v1_8.get(v5_1)).Q0();
                                                        if (v6_21.length() > 0) {
                                                            v3_6.add(v6_21);
                                                            String v10_17 = com.yunke.helper.script.Script.a.n();
                                                            int v12_12 = new StringBuilder();
                                                            v12_12.append("TextView[");
                                                            v12_12.append(v5_1);
                                                            v12_12.append("]: \'");
                                                            v12_12.append(v6_21);
                                                            v12_12.append("\'");
                                                            com.yunke.util.j.a(v10_17, v12_12.toString());
                                                        }
                                                        v5_1++;
                                                    }
                                                    String v1_9 = v3_6.iterator();
                                                    String v4_3 = 0;
                                                    StringBuilder v5_2 = 0;
                                                    while (v1_9.hasNext()) {
                                                        String v6_17 = ((String) v1_9.next());
                                                        if (kotlin.text.StringsKt.contains$default(v6_17, v2_1, 0, 2, 0)) {
                                                            String v4_14 = com.yunke.helper.script.Script.a.n();
                                                            String v10_9 = new StringBuilder();
                                                            v10_9.append("找到用户名: ");
                                                            v10_9.append(v2_1);
                                                            v10_9.append(" 在文本: \'");
                                                            v10_9.append(v6_17);
                                                            v10_9.append("\'");
                                                            com.yunke.util.j.a(v4_14, v10_9.toString());
                                                            v4_3 = v7_9;
                                                        }
                                                        if (kotlin.text.StringsKt.contains$default(v6_17, "作者", 0, 2, 0)) {
                                                            StringBuilder v5_10 = com.yunke.helper.script.Script.a.n();
                                                            String v10_14 = new StringBuilder();
                                                            v10_14.append("找到作者标识在文本: \'");
                                                            v10_14.append(v6_17);
                                                            v10_14.append("\'");
                                                            com.yunke.util.j.a(v5_10, v10_14.toString());
                                                            v5_2 = v7_9;
                                                        }
                                                    }
                                                    if ((v4_3 == null) || ((v5_2 == null) || (v3_6.size() < 3))) {
                                                        String v1_12 = com.yunke.helper.script.Script.a.n();
                                                        String v2_9 = v3_6.size();
                                                        String v3_8 = new StringBuilder();
                                                        v3_8.append("条件不满足 - hasUserName: ");
                                                        v3_8.append(v4_3);
                                                        v3_8.append(", hasAuthor: ");
                                                        v3_8.append(v5_2);
                                                        v3_8.append(", textList.size: ");
                                                        v3_8.append(v2_9);
                                                        com.yunke.util.j.a(v1_12, v3_8.toString());
                                                    } else {
                                                        String v1_14 = ((String) v3_6.get(2));
                                                        String v2_12 = new kotlin.text.Regex("\\s*\\d{4}年\\d{1,2}月\\d{1,2}日\\s*$");
                                                        new kotlin.text.Regex("\\s*(昨天|前天|今天)\\s+\\d{1,2}:\\d{2}\\s*$");
                                                        String v4_8 = new kotlin.text.Regex("\\s*(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}\\s*$");
                                                        new kotlin.text.Regex("\\s*(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s*$");
                                                        String v6_13 = new kotlin.text.Regex("\\s*\\d{1,2}月\\d{1,2}日\\s*$");
                                                        new kotlin.text.Regex("\\s*\\d+(小时|分钟|天|时|分)前\\s*$");
                                                        kotlin.text.Regex v18 = v4_8;
                                                        kotlin.text.Regex v20 = v6_13;
                                                        kotlin.text.Regex v22 = new kotlin.text.Regex("\\s*\\d+秒前\\s*$");
                                                        String v2_15 = kotlin.collections.CollectionsKt.listOf(new kotlin.text.Regex[] {v2_12, new kotlin.text.Regex("\\s*刚刚\\s*$")})).iterator();
                                                        while (v2_15.hasNext()) {
                                                            String v3_15 = kotlin.text.Regex.find$default(((kotlin.text.Regex) v2_15.next()), v1_14, 0, 2, 0);
                                                            if (v3_15 != null) {
                                                                String v2_18 = v1_14.substring(0, v3_15.getRange().getFirst());
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_18, "this as java.lang.String…ing(startIndex, endIndex)");
                                                                String v2_20 = kotlin.text.StringsKt.trim(v2_18).toString();
                                                                String v1_16 = v1_14.substring(v3_15.getRange().getFirst());
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "this as java.lang.String).substring(startIndex)");
                                                                String v3_18 = com.yunke.helper.script.Script.a;
                                                                String v10_6 = v3_18.n();
                                                                int v11_2 = new StringBuilder();
                                                                v11_2.append("通过正则移除的部分: \'");
                                                                v11_2.append(v1_16);
                                                                v11_2.append("\'");
                                                                com.yunke.util.j.a(v10_6, v11_2.toString());
                                                                String v1_18 = v3_18.n();
                                                                String v3_20 = new StringBuilder();
                                                                v3_20.append("去除后的视频名称: \'");
                                                                v3_20.append(v2_20);
                                                                v3_20.append("\'");
                                                                com.yunke.util.j.a(v1_18, v3_20.toString());
                                                                String v10_5 = v2_20;
                                                            }
                                                            if (v7_9 == 0) {
                                                                String v1_20 = Math.max(kotlin.text.StringsKt.lastIndexOf$default(v10_5, 32, 0, 0, 6, 0), kotlin.text.StringsKt.lastIndexOf$default(v10_5, 10, 0, 0, 6, 0));
                                                                if (v1_20 > null) {
                                                                    String v2_23 = v10_5.substring((v1_20 + 1));
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_23, "this as java.lang.String).substring(startIndex)");
                                                                    String v1_21 = v10_5.substring(0, v1_20);
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "this as java.lang.String…ing(startIndex, endIndex)");
                                                                    v10_5 = kotlin.text.StringsKt.trim(v1_21).toString();
                                                                    String v1_23 = com.yunke.helper.script.Script.a;
                                                                    String v3_22 = v1_23.n();
                                                                    StringBuilder v5_8 = new StringBuilder();
                                                                    v5_8.append("通过分隔符移除的部分: \'");
                                                                    v5_8.append(v2_23);
                                                                    v5_8.append("\'");
                                                                    com.yunke.util.j.a(v3_22, v5_8.toString());
                                                                    String v1_24 = v1_23.n();
                                                                    String v2_26 = new StringBuilder();
                                                                    v2_26.append("去除后的视频名称: \'");
                                                                    v2_26.append(v10_5);
                                                                    v2_26.append("\'");
                                                                    com.yunke.util.j.a(v1_24, v2_26.toString());
                                                                }
                                                            }
                                                            String v1_26 = com.yunke.helper.script.Script.a.n();
                                                            String v2_29 = new StringBuilder();
                                                            v2_29.append("最终视频名称: \'");
                                                            v2_29.append(v10_5);
                                                            v2_29.append("\'");
                                                            com.yunke.util.j.a(v1_26, v2_29.toString());
                                                            return v10_5;
                                                        }
                                                        v10_5 = v1_14;
                                                        v7_9 = 0;
                                                    }
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return v3_2;
                                }
                            } else {
                                String v1_2 = com.yunke.helper.script.Script.a.n();
                                String v2_3 = new StringBuilder();
                                v2_3.append("关键词不足3个: ");
                                v2_3.append(v13_0);
                                com.yunke.util.j.a(v1_2, v2_3.toString());
                                return 0;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                String v4_12 = ((String) v2_4.b);
                v12_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_4.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_15 = v4_12;
            } else {
                if (v4_0 == 2) {
                    v4_19 = ((String) v2_4.b);
                    v12_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_4.a);
                    kotlin.ResultKt.throwOnFailure(v1_3);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_1 = ((String) v2_4.a);
                        kotlin.ResultKt.throwOnFailure(v1_3);
                    }
                }
            }
        }
        return 0;
    }

    public static final synthetic Object b(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.M(p1);
    }

    private final Object b0(kotlin.coroutines.Continuation p19)
    {
        int v1_1;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_0;
        if (!(p19 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$m)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$m(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$m) p19);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$m) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$m) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v4_2;
        int v1_5;
        long v13_0;
        int v4_7;
        Boolean v0_4;
        int v1_2;
        int v19_1;
        Boolean v0_10;
        int v4_0;
        int v15_0;
        Object v12_1;
        Object v12_2;
        Boolean v0_8 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_6 = v1_1.f;
        int v10 = 0;
        int v11 = 1;
        if (v4_6 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_8);
            v12_1 = v2_0;
            v0_10 = 0;
            v4_7 = 0;
            if (v0_10 >= 5) {
                v19_1 = v11;
                v0_4 = v1_1;
                v1_2 = v4_7;
                if (v1_2 == 0) {
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_4.a = 0;
                    v0_4.b = v1_2;
                    v0_4.f = 4;
                    if (v12_1.z0(500, v0_4) == v3_0) {
                        return v3_0;
                    }
                }
            } else {
                int v14_0 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_0, "getSaveDownFile()");
                long v13_7 = com.yunke.rpa.api.By.a.R0(v14_0).m("TextView");
                v1_1.a = v12_1;
                v1_1.b = v4_7;
                v1_1.c = v0_10;
                v1_1.f = v11;
                long v13_8 = v13_7.l0(1000, v1_1);
                if (v13_8 != v3_0) {
                    v12_2 = v4_7;
                    v4_2 = v12_1;
                    v15_0 = v1_1;
                    v1_5 = v0_10;
                    v0_8 = v13_8;
                    Boolean v0_11 = ((com.yunke.rpa.uni.UiObject) v0_8);
                    long v13_10 = com.yunke.helper.script.Script.a.n();
                    int v14_2 = com.yunke.common.b.b();
                    v19_1 = v11;
                    if (v0_11 != null) {
                        v11 = 0;
                    }
                    String v7_2 = new StringBuilder();
                    v7_2.append(v14_2);
                    v7_2.append(v11);
                    com.yunke.util.j.a(v13_10, v7_2.toString());
                    if (v0_11 != null) {
                        v15_0.a = v4_2;
                        v15_0.f = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v0_11, 0, 0, v15_0, 2, 0) != v3_0) {
                            v1_1 = v15_0;
                            v0_4 = v1_1;
                            v12_1 = v4_2;
                            v1_2 = v19_1;
                        }
                    } else {
                        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.s();
                        v15_0.a = v4_2;
                        v15_0.b = v12_2;
                        v15_0.c = v1_5;
                        v15_0.f = 2;
                        if (v4_2.z0(1000, v15_0) != v3_0) {
                            v13_0 = v4_2;
                            v4_0 = v1_5;
                            v1_1 = v15_0;
                            v0_10 = (v4_0 + 1);
                            v11 = v19_1;
                            v4_7 = v12_2;
                            v12_1 = v13_0;
                        }
                    }
                }
            }
        } else {
            if (v4_6 == 1) {
                int v4_8 = v1_1.c;
                v12_2 = v1_1.b;
                long v13_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v15_0 = v1_1;
                v1_5 = v4_8;
                v4_2 = v13_2;
            } else {
                if (v4_6 == 2) {
                    v4_0 = v1_1.c;
                    v12_2 = v1_1.b;
                    v13_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_8);
                    v19_1 = 1;
                } else {
                    if (v4_6 == 3) {
                        v4_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_8);
                        v19_1 = 1;
                    } else {
                        if (v4_6 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_2 = v1_1.b;
                            kotlin.ResultKt.throwOnFailure(v0_8);
                            v19_1 = 1;
                        }
                    }
                }
            }
        }
        if (v1_2 != 0) {
            v10 = v19_1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10);
    }

    public static final synthetic Object c(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.O(p1);
    }

    private final Object c0(com.yunke.rpa.uni.UiObject p11, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p12, kotlin.coroutines.Continuation p13)
    {
        Boolean v11_6;
        if (!(p13 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$n)) {
            v11_6 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$n(this, p13);
        } else {
            v11_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$n) p13);
            long v0_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$n) p13).d;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$n) p13).d = (v0_2 - -2147483648);
            }
        }
        String v12_2;
        Boolean v11_11;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$n v3 = v11_6;
        Boolean v11_2 = v3.b;
        Object v13_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v0_1 = v3.d;
        if (v0_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            if (p12.isFollow() != 0) {
                Boolean v11_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注").r(1);
                v3.a = this;
                v3.d = 1;
                v11_2 = v11_9.l0(1000, v3);
                if (v11_2 != v13_1) {
                    v12_2 = this;
                    v11_11 = ((com.yunke.rpa.uni.UiObject) v11_2);
                    if (v11_11 != null) {
                        long v0_4 = v11_11;
                        if (v0_4 != 0) {
                            v3.a = v12_2;
                            v3.d = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v0_4, 0, 0, v3, 2, 0) != v13_1) {
                                v3.a = 0;
                                v3.d = 4;
                                if (v12_2.z0(1500, v3) == v13_1) {
                                    return v13_1;
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        Boolean v11_15 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("回关").r(1);
                        v3.a = v12_2;
                        v3.d = 2;
                        v11_2 = v11_15.l0(1000, v3);
                        if (v11_2 != v13_1) {
                            v11_11 = ((com.yunke.rpa.uni.UiObject) v11_2);
                        }
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v0_1 == 1) {
                v12_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v0_1 == 2) {
                    v12_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3.a);
                    kotlin.ResultKt.throwOnFailure(v11_2);
                } else {
                    if (v0_1 == 3) {
                        v12_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3.a);
                        kotlin.ResultKt.throwOnFailure(v11_2);
                    } else {
                        if (v0_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v11_2);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object d(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.P(p1, p2);
    }

    private final Object d0(com.yunke.rpa.uni.UiObject p9, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$o)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$o(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$o) p11);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$o) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$o) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$o v4 = v0_3;
        String v11_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (p10.isLike() != 0) {
                v4.a = p9;
                v4.d = 1;
                if (this.h0(v4) != v0_1) {
                    com.yunke.rpa.uni.UiObject v1_3 = p9.N(com.yunke.rpa.api.By.a.A("赞,按钮").w0(1));
                    if (v1_3 != null) {
                        v4.a = 0;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    } else {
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
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点赞");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object e(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Q(p1, p2);
    }

    private final Object e0(kotlin.coroutines.Continuation p7)
    {
        Boolean v7_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v0_6 = v7_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(500);
        if ((v0_6 != null) && (!v0_6.isEmpty())) {
            com.yunke.rpa.uni.UiObject v0_2 = ((com.yunke.rpa.uni.UiObject) v0_6.get(0));
            String v3_1 = v0_2.p();
            if (v3_1 > null) {
                com.yunke.rpa.uni.UiObject v0_3 = v0_2.o((v3_1 - 1));
                if (v0_3 != null) {
                    if (v0_3.N(v7_0.q("android.widget.TextView").r0("对方回复或关注你之前，不能再发送消息给对方")) == null) {
                        if (v0_3.N(v7_0.q("android.widget.TextView").r0("由于对方的隐私设置，你无法发送消息")) != null) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "对方回复前，仅可发1条消息,忽略当前私信内容");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "对方回复前，仅可发1条消息,忽略当前私信内容");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public static final synthetic Object f(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.R(p1);
    }

    private final Object f0(com.yunke.rpa.uni.UiObject p18, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p19, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p20, kotlin.coroutines.Continuation p21)
    {
        StringBuilder v3_1;
        Object v1_0 = p20;
        if (!(p21 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$p)) {
            v3_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$p(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$p) p21);
            String v4_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$p) p21).g;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$p) p21).g = (v4_3 - -2147483648);
            }
        }
        String v2_15;
        Object v1_1;
        String v2_20;
        Object v1_11;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v11_0;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v5_1;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v5_2;
        Object v1_8;
        String v2_5;
        String v2_0 = v3_1.e;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                p20.setPrivateReplyStatus(0);
                if (!android.text.TextUtils.isEmpty(p19.getPrivateReply())) {
                    v2_20 = this.Y(p19.getPrivateReply());
                    if ((v2_20 != null) && (!v2_20.isEmpty())) {
                        if ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.c.isEmpty()) || (!com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.c.contains(p19.getThirdFriendNickName()))) {
                            v3_1.a = this;
                            v3_1.b = p20;
                            v3_1.c = v2_20;
                            v3_1.g = 1;
                            if (this.z0(1500, v3_1) != v4_1) {
                                v11_0 = this;
                                v3_1.a = v11_0;
                                v3_1.b = v1_0;
                                v3_1.c = v2_20;
                                v3_1.g = 2;
                                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v5_0 = v11_0.e0(v3_1);
                                if (v5_0 != v4_1) {
                                    v5_1 = v1_0;
                                    v1_1 = v2_20;
                                    v2_0 = v5_0;
                                    if (!((Boolean) v2_0).booleanValue()) {
                                        String v2_3 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a;
                                        java.util.List v12 = v2_3.j(v1_1);
                                        v2_5 = v2_3.k(v1_1).size();
                                        String v13_1 = com.yunke.helper.script.Script.a.n();
                                        Object v1_2 = v1_1.size();
                                        int v14 = v12.size();
                                        StringBuilder v15_1 = new StringBuilder();
                                        v15_1.append("size===");
                                        v15_1.append(v1_2);
                                        v15_1.append("---");
                                        v15_1.append(v14);
                                        com.yunke.util.j.a(v13_1, v15_1.toString());
                                        if (v12.isEmpty()) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "文本发送完成");
                                            if (v2_5 <= null) {
                                                v1_11 = v5_1;
                                                v3_1.a = v1_11;
                                                v3_1.b = 0;
                                                v3_1.c = 0;
                                                v3_1.g = 7;
                                                if (v11_0.o0("发送私信成功", v3_1) != v4_1) {
                                                    v2_15 = 1;
                                                    v1_11.setPrivateReplyStatus(v2_15);
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_15);
                                                } else {
                                                }
                                            } else {
                                                v3_1.a = v11_0;
                                                v3_1.b = v5_1;
                                                v3_1.c = 0;
                                                v3_1.g = 5;
                                                v2_0 = v11_0.x0("", v2_5, v3_1);
                                                if (v2_0 != v4_1) {
                                                    v1_11 = v5_1;
                                                    v5_2 = v11_0;
                                                    if (((Boolean) v2_0).booleanValue()) {
                                                        v3_1.a = v5_2;
                                                        v3_1.b = v1_11;
                                                        v3_1.g = 6;
                                                        if (v5_2.z0(5000, v3_1) != v4_1) {
                                                            v11_0 = v5_2;
                                                        } else {
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            v3_1.a = v11_0;
                                            v3_1.b = v5_1;
                                            v3_1.c = 0;
                                            v3_1.d = v2_5;
                                            v3_1.g = 3;
                                            Object v1_7 = v11_0.w0("", v12, v3_1);
                                            if (v1_7 != v4_1) {
                                                v2_0 = v1_7;
                                                v1_8 = v2_5;
                                                if (((Boolean) v2_0).booleanValue()) {
                                                    v2_5 = v1_8;
                                                } else {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                    v3_1.a = 0;
                                                    v3_1.b = 0;
                                                    v3_1.g = 4;
                                                    if (v11_0.z0(2000, v3_1) != v4_1) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    } else {
                                                    }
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
                            }
                        } else {
                            Object v1_22 = com.yunke.helper.script.Script.a.n();
                            String v2_17 = p19.getThirdFriendNickName();
                            StringBuilder v3_3 = new StringBuilder();
                            v3_3.append("本次发送过私信");
                            v3_3.append(v2_17);
                            com.yunke.util.j.a(v1_22, v3_3.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                Object v1_33 = ((java.util.List) v3_1.c);
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v5_9 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v11_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_20 = v1_33;
                v1_0 = v5_9;
                break;
            case 2:
                v1_1 = ((java.util.List) v3_1.c);
                v5_1 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v11_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                v1_8 = v3_1.d;
                v5_1 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v11_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v2_0);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 5:
                v1_11 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v5_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 6:
                v1_11 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.b);
                v5_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 7:
                v1_11 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_15 = 1;
                v1_11.setPrivateReplyStatus(v2_15);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_15);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_1;
    }

    public static final synthetic Object g(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.S(p1);
    }

    private final Object g0(com.yunke.rpa.uni.UiObject p18, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p19, kotlin.coroutines.Continuation p20)
    {
        Object v2_1;
        if (!(p20 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$q)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$q(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$q) p20);
            String v3_25 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$q) p20).f;
            if ((v3_25 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$q) p20).f = (v3_25 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$q v6 = v2_1;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v15;
        String v3_28;
        String v0_44;
        String v0_14;
        String v3_3;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v4_5;
        String v0_10 = v6.d;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_10);
                if (!android.text.TextUtils.isEmpty(p19.getCommentReply())) {
                    v6.a = this;
                    v0_44 = p18;
                    v6.b = p18;
                    v3_28 = p19;
                    v6.c = p19;
                    v6.f = 1;
                    if (this.h0(v6) != v2_2) {
                        v15 = this;
                        String v3_30 = v15.Y(v3_28.getCommentReply());
                        if (v3_30 != null) {
                            if (!v3_30.isEmpty()) {
                                String v0_1 = v0_44.N(com.yunke.rpa.api.By.a.R0("回复评论").w0(1));
                                if (v0_1 != null) {
                                    v6.a = v15;
                                    v6.b = v3_30;
                                    v6.c = 0;
                                    v6.f = 2;
                                    if (com.yunke.rpa.uni.UiObject.B(v0_1, 0, 0, v6, 2, 0) != v2_2) {
                                        v3_3 = v3_30;
                                        v4_5 = v15;
                                        v6.a = v4_5;
                                        v6.b = v3_3;
                                        v6.f = 3;
                                        if (com.yunke.helper.ui.windows.Windows.a.e0(0, v6) != v2_2) {
                                            v6.a = v4_5;
                                            v6.b = v3_3;
                                            v6.f = 4;
                                            if (v4_5.z0(1500, v6) != v2_2) {
                                                v6.a = v4_5;
                                                v6.b = v3_3;
                                                v6.f = 5;
                                                if (v4_5.z0(1000, v6) != v2_2) {
                                                    String v0_13 = com.yunke.rpa.api.By.a.q("android.widget.EditText").r0("回复").w0(1);
                                                    v6.a = v4_5;
                                                    v6.b = v3_3;
                                                    v6.f = 6;
                                                    v0_10 = v0_13.l0(1000, v6);
                                                    if (v0_10 != v2_2) {
                                                        v0_14 = ((com.yunke.rpa.uni.UiObject) v0_10);
                                                        if (v0_14 != null) {
                                                            if (v0_14 != null) {
                                                                v0_14.K0(String.valueOf(((com.yunke.repository.db.model.MsgContent) v3_3.get(0)).getAnswer()), 0);
                                                                String v0_19 = com.yunke.helper.script.Script.a.n();
                                                                int v5_12 = ((com.yunke.repository.db.model.MsgContent) v3_3.get(0)).getAnswer();
                                                                int v7_4 = new StringBuilder();
                                                                v7_4.append("回复输入框");
                                                                v7_4.append(v5_12);
                                                                com.yunke.util.j.a(v0_19, v7_4.toString());
                                                                v6.a = v3_3;
                                                                v6.b = 0;
                                                                v6.f = 8;
                                                                if (v4_5.z0(2000, v6) != v2_2) {
                                                                    String v0_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").w0(1);
                                                                    v6.a = v3_3;
                                                                    v6.f = 9;
                                                                    v0_10 = v0_25.l0(1000, v6);
                                                                    if (v0_10 != v2_2) {
                                                                        String v0_26 = ((com.yunke.rpa.uni.UiObject) v0_10);
                                                                        if (v0_26 == null) {
                                                                            v6.a = 0;
                                                                            v6.f = 12;
                                                                            if (com.yunke.helper.ui.windows.Windows.a.e0(1, v6) != v2_2) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v4_10 = com.yunke.helper.script.Script.a.n();
                                                                            String v3_7 = ((com.yunke.repository.db.model.MsgContent) v3_3.get(0)).getAnswer();
                                                                            int v5_15 = new StringBuilder();
                                                                            v5_15.append("点击发送按钮===回复内容为===");
                                                                            v5_15.append(v3_7);
                                                                            com.yunke.util.j.a(v4_10, v5_15.toString());
                                                                            v6.a = 0;
                                                                            v6.f = 10;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v0_26, 0, 0, v6, 2, 0) != v2_2) {
                                                                                v6.f = 11;
                                                                                if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.z0(1000, v6) != v2_2) {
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
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到回复输入框");
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            String v0_17 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                            v6.a = v4_5;
                                                            v6.b = v3_3;
                                                            v6.f = 7;
                                                            v0_10 = v0_17.l0(-1, v6);
                                                            if (v0_10 != v2_2) {
                                                                v0_14 = ((com.yunke.rpa.uni.UiObject) v0_10);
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
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        }
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v3_28 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v6.c);
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v4_22 = ((com.yunke.rpa.uni.UiObject) v6.b);
                int v5_18 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                v0_44 = v4_22;
                v15 = v5_18;
                break;
            case 2:
                v3_3 = ((java.util.List) v6.b);
                v4_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 3:
                v3_3 = ((java.util.List) v6.b);
                v4_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 4:
                v3_3 = ((java.util.List) v6.b);
                v4_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 5:
                v3_3 = ((java.util.List) v6.b);
                v4_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 6:
                v3_3 = ((java.util.List) v6.b);
                v4_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 7:
                v3_3 = ((java.util.List) v6.b);
                v4_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 8:
                v3_3 = ((java.util.List) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 9:
                v3_3 = ((java.util.List) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_10);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 13:
                Object v2_5 = ((Exception) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                String v0_40 = com.yunke.helper.script.Script.a.n();
                Object v2_6 = v2_5.getMessage();
                String v3_17 = new StringBuilder();
                v3_17.append("错误");
                v3_17.append(v2_6);
                com.yunke.util.j.a(v0_40, v3_17.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object h(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.T(p1, p2);
    }

    private final Object h0(kotlin.coroutines.Continuation p15)
    {
        String v0_3;
        if (!(p15 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$r)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$r(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$r) p15);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$r) p15).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$r) p15).e = (v1_2 - -2147483648);
            }
        }
        Boolean v15_5;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v11_1;
        int v2_0;
        Boolean v15_4 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                v11_1 = this;
                v2_0 = 0;
                v0_3.a = v11_1;
                v0_3.b = v2_0;
                v0_3.e = 1;
                if (v11_1.z0(1000, v0_3) != v1_1) {
                    v0_3.a = v11_1;
                    v0_3.b = v2_0;
                    v0_3.e = 2;
                    v15_4 = v11_1.M(v0_3);
                    if (v15_4 != v1_1) {
                        if (!((Boolean) v15_4).booleanValue()) {
                            Boolean v15_22 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                            v0_3.a = v11_1;
                            v0_3.b = v2_0;
                            v0_3.e = 3;
                            v15_4 = v15_22.l0(500, v0_3);
                            if (v15_4 != v1_1) {
                                if (((com.yunke.rpa.uni.UiObject) v15_4) == null) {
                                    v2_0++;
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v0_3.a = v11_1;
                                    v0_3.b = v2_0;
                                    v0_3.e = 6;
                                    if (v11_1.z0(1000, v0_3) != v1_1) {
                                        Boolean v15_10 = com.yunke.helper.script.Script.a.n();
                                        int v12_4 = new StringBuilder();
                                        v12_4.append("返回次数");
                                        v12_4.append(v2_0);
                                        com.yunke.util.j.a(v15_10, v12_4.toString());
                                        if (v2_0 < 10) {
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                    }
                                } else {
                                    Boolean v15_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("收到的评论").w0(1);
                                    v0_3.a = v11_1;
                                    v0_3.b = v2_0;
                                    v0_3.e = 4;
                                    v15_4 = v15_27.l0(500, v0_3);
                                    if (v15_4 != v1_1) {
                                        v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                        if (v15_5 != null) {
                                            if (v15_5 == null) {
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            }
                                        } else {
                                            Boolean v15_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("互动消息").w0(1);
                                            v0_3.a = v11_1;
                                            v0_3.b = v2_0;
                                            v0_3.e = 5;
                                            v15_4 = v15_3.l0(500, v0_3);
                                            if (v15_4 != v1_1) {
                                                v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                            } else {
                                            }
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
                }
            case 1:
                v2_0 = v0_3.b;
                v11_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                v2_0 = v0_3.b;
                v11_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                v2_0 = v0_3.b;
                v11_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                v2_0 = v0_3.b;
                v11_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                v2_0 = v0_3.b;
                v11_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                v2_0 = v0_3.b;
                v11_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object i(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.U(p1);
    }

    private final Object i0(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$s)) {
            v1_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$s(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$s) p17);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$s) p17).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$s) p17).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$s v6 = v1_1;
        Boolean v0_14 = v6.a;
        String v1_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v3_2 = v6.c;
        if (v3_2 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_14);
            Boolean v0_15 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b;
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatVideoCommentTaskModel");
                v0_15 = 0;
            }
            if (v0_15.getOneClickLeadEnabled() != 0) {
                Boolean v0_21 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("一键留资").w0(1);
                v6.c = 1;
                v0_14 = v0_21.l0(2000, v6);
                if (v0_14 != v1_5) {
                    long v3_5 = ((com.yunke.rpa.uni.UiObject) v0_14);
                    if (v3_5 == 0) {
                        Boolean v0_23 = com.blankj.utilcode.util.g1.c();
                        long v3_7 = com.yunke.rpa.api.By.a;
                        Boolean v0_26 = com.yunke.rpa.uni.BySelector.Q(v3_7.n(0, (v0_23 - (v0_23 / 4)), com.blankj.utilcode.util.g1.d(), v0_23).m("androidx.recyclerview.widget.RecyclerView"), 0, 1, 0);
                        if (v0_26 != null) {
                            Boolean v0_27 = v0_26.N(v3_7.R0("一键留资"));
                            if (v0_27 == null) {
                                Boolean v0_31 = v3_7.q("android.widget.TextView").n0("一键留资").w0(1);
                                v6.c = 4;
                                v0_14 = v0_31.l0(2000, v6);
                                if (v0_14 != v1_5) {
                                    long v3_1 = ((com.yunke.rpa.uni.UiObject) v0_14);
                                    if (v3_1 == 0) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        v6.c = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6, 2, 0) == v1_5) {
                                            return v1_5;
                                        }
                                    }
                                }
                            } else {
                                v6.c = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v0_27, 0, 0, v6, 2, 0) != v1_5) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表找到了一键留资");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        v6.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 2, 0) != v1_5) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "直接找到了一键留资");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v3_2 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_14);
            } else {
                if (v3_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(v0_14);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "直接找到了一键留资");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                } else {
                    if (v3_2 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_14);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表找到了一键留资");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    } else {
                        if (v3_2 == 4) {
                            kotlin.ResultKt.throwOnFailure(v0_14);
                        } else {
                            if (v3_2 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_14);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object j(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.W(p1, p2, p3);
    }

    private final void j0(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p4, int p5)
    {
        String v0_1 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_1.setUserId(com.yunke.common.i.d().getUserId());
        v0_1.setTaskKey(p4.getTaskKey());
        v0_1.setDoStatus(p5);
        String v4_3 = com.yunke.common.net.d.with().O0(v0_1).execute();
        String v5_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_0 = com.yunke.util.GsonUtils.a;
        String v4_5 = v1_0.d(v4_3.body());
        String v0_2 = v1_0.d(v0_1);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("上传数据---");
        v1_2.append(v4_5);
        v1_2.append("---");
        v1_2.append(v0_2);
        com.yunke.util.j.c(v5_2, v1_2.toString());
        return;
    }

    public static final synthetic Object k(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Z(p1, p2);
    }

    static synthetic void k0(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 3;
        }
        p0.j0(p1, p2);
        return;
    }

    public static final synthetic Object l(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.a0(p1, p2);
    }

    private final void l0(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p5)
    {
        if (!android.text.TextUtils.isEmpty(p5.getTaskKey())) {
            int v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            if (com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao$DefaultImpls.selectPrivateSendMessageInteractionByTaskKeyOne$default(com.yunke.repository.db.AppDB.Companion.get(v1_2).getTiktokVideoCommentAggregateChatDao(), 0, p5.getTaskKey(), 1, 0) == null) {
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.k0(this, p5, 0, 2, 0);
            }
        }
        return;
    }

    public static final synthetic Object m(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b0(p1);
    }

    private final Object m0(com.yunke.repository.db.table.AppInstanceModel p28, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p29, kotlin.coroutines.Continuation p30)
    {
        String v1_2;
        int v2_0;
        if (!(p30 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$t)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$t(this, p30);
        } else {
            v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$t) p30);
            int v2_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$t) p30).m;
            if ((v2_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$t) p30).m = (v2_9 - -2147483648);
                v2_0 = this;
            }
        }
        String v11_2;
        String v12_14;
        int v4_22;
        int v17;
        int v2_2;
        String v5_17;
        String v13_19;
        String v13_1;
        int v2_3;
        String v15_14;
        int v14_15;
        int v4_5;
        int v2_4;
        String v11_6;
        int v4_7;
        String v13_3;
        int v4_2;
        Object v0_1;
        int v9_19;
        String v5_2;
        int v9_1;
        int v8_3;
        String v12_1;
        String v5_3;
        Object v0_21;
        String v16_1;
        String v7_2;
        int v6_2;
        int v9_21;
        String v5_4;
        String v10_1;
        int v14_1;
        String v13_6;
        String v16_2;
        String v15_1;
        int v6_3;
        int v9_4;
        int v8_6;
        String v12_4;
        String v5_6;
        String v16_4;
        int v2_10;
        int v9_6;
        String v7_6;
        int v28_0;
        String v5_8;
        int v14_5;
        String v12_8;
        String v5_10;
        Object v0_10;
        String v7_9;
        Object v0_11;
        int v30_1;
        String v12_10;
        int v4_0;
        String v5_13;
        int v4_1;
        String v12_13;
        Object v0_9 = v1_2.k;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_1 = 2;
        String v10_0 = 1;
        switch (v1_2.m) {
            case 0:
                v28_0 = 20;
                v30_1 = 0;
                kotlin.ResultKt.throwOnFailure(v0_9);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论列表");
                v0_1 = p29;
                v5_13 = v2_0;
                v1_2.a = v5_13;
                v1_2.b = v0_1;
                v1_2.m = v10_0;
                int v4_16 = v5_13.M(v1_2);
                if (v4_16 != v3_0) {
                    v4_7 = v0_1;
                    v0_9 = v4_16;
                    if (!((Boolean) v0_9).booleanValue()) {
                        v1_2.a = v5_13;
                        v1_2.b = v4_7;
                        v1_2.m = v6_1;
                        if (v5_13.z0(1000, v1_2) != v3_0) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入");
                            v1_2.a = v5_13;
                            v1_2.b = v4_7;
                            v1_2.m = 3;
                            v0_9 = v5_13.S(v1_2);
                            if (v0_9 != v3_0) {
                                Object v0_20 = ((com.yunke.rpa.uni.UiObject) v0_9);
                                if (v0_20 != null) {
                                    String v7_12 = v0_20.p();
                                    int v8_8 = com.yunke.helper.script.Script.a.n();
                                    int v9_12 = new StringBuilder();
                                    v9_12.append("进入消息列表---");
                                    v9_12.append(v7_12);
                                    com.yunke.util.j.a(v8_8, v9_12.toString());
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进行互动");
                                    v7_9 = v5_13;
                                    v5_4 = v7_12;
                                    v8_6 = v0_20;
                                    v0_21 = v30_1;
                                    if (v0_21 >= v5_4) {
                                        v0_11 = v28_0;
                                        v17 = v6_1;
                                        v16_1 = v10_0;
                                        v10_1 = v3_0;
                                        v1_2.a = v7_9;
                                        v1_2.b = v4_7;
                                        v1_2.c = 0;
                                        v1_2.d = 0;
                                        v1_2.e = 0;
                                        v1_2.f = 0;
                                        v1_2.m = 22;
                                        v2_4 = v7_9.M(v1_2);
                                        if (v2_4 != v10_1) {
                                            v12_10 = v7_9;
                                            if (!((Boolean) v2_4).booleanValue()) {
                                                v11_6 = 0;
                                                v1_2.a = v12_10;
                                                v1_2.b = v4_7;
                                                v1_2.m = 23;
                                                if (v12_10.z0(1000, v1_2) != v10_1) {
                                                    v5_13 = v12_10;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "回复中");
                                                    v28_0 = v0_11;
                                                    v0_1 = v4_7;
                                                    v3_0 = v10_1;
                                                    v30_1 = v11_6;
                                                    v10_0 = v16_1;
                                                    v6_1 = v17;
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                        }
                                    } else {
                                        v1_2.a = v7_9;
                                        v1_2.b = v4_7;
                                        v1_2.c = v8_6;
                                        v1_2.d = 0;
                                        v1_2.e = 0;
                                        v1_2.f = 0;
                                        v1_2.g = v5_4;
                                        v1_2.h = v0_21;
                                        v1_2.m = 4;
                                        int v9_17 = v7_9.M(v1_2);
                                        if (v9_17 != v3_0) {
                                            v12_8 = v4_7;
                                            v4_0 = v0_21;
                                            v0_9 = v9_17;
                                            if (!((Boolean) v0_9).booleanValue()) {
                                                int v9_18 = v8_6.o(v4_0);
                                                if (v9_18 != 0) {
                                                    if (v9_18.isVisibleToUser()) {
                                                        Object v0_28 = v9_18.I(com.yunke.rpa.api.By.a.q("android.view.ViewGroup").w0(v10_0));
                                                        if ((v0_28 != null) && (!v0_28.isEmpty())) {
                                                            Object v0_32 = String.valueOf(((com.yunke.rpa.uni.UiObject) v0_28.get(v30_1)).F());
                                                            String v11_12 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.a.q(v0_32);
                                                            String v13_10 = ((String) v11_12.component1());
                                                            int v14_8 = ((String) v11_12.component2());
                                                            String v11_14 = ((String) v11_12.component3());
                                                            String v15_7 = com.yunke.helper.script.Script.a;
                                                            v16_1 = v10_0;
                                                            String v10_2 = v15_7.n();
                                                            int v6_5 = new StringBuilder();
                                                            v6_5.append("baseText===-----");
                                                            v6_5.append(v0_32);
                                                            com.yunke.util.j.a(v10_2, v6_5.toString());
                                                            Object v0_34 = v15_7.n();
                                                            int v2_7 = new StringBuilder();
                                                            v2_7.append("解析结果 timeStr=");
                                                            v2_7.append(v11_14);
                                                            v2_7.append("- nameStr=\'");
                                                            v2_7.append(v13_10);
                                                            v2_7.append("\', content=\'");
                                                            v2_7.append(v14_8);
                                                            v2_7.append("\'");
                                                            com.yunke.util.j.a(v0_34, v2_7.toString());
                                                            if (!android.text.TextUtils.isEmpty(v14_8)) {
                                                                v1_2.a = v7_9;
                                                                v1_2.b = v12_8;
                                                                v1_2.c = v8_6;
                                                                v1_2.d = v9_18;
                                                                v1_2.e = v13_10;
                                                                v1_2.f = v14_8;
                                                                v1_2.g = v5_4;
                                                                v1_2.h = v4_0;
                                                                v1_2.m = 9;
                                                                v0_9 = v7_9.M(v1_2);
                                                                if (v0_9 != v3_0) {
                                                                    v2_2 = v4_0;
                                                                    v4_5 = v7_9;
                                                                    v6_3 = v9_18;
                                                                    v7_6 = v14_8;
                                                                    v9_6 = v8_6;
                                                                    v8_3 = v13_10;
                                                                    if (!((Boolean) v0_9).booleanValue()) {
                                                                        String v18_1;
                                                                        int v29_2;
                                                                        int v8_14;
                                                                        Object v0_40 = kotlin.jvm.internal.Intrinsics.areEqual(v8_3, v12_8.getThirdFriendNickName());
                                                                        if (kotlin.text.StringsKt.endsWith$default(v7_6, "...", 0, 2, 0)) {
                                                                            v29_2 = v8_3;
                                                                            int v8_18 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.removeSuffix(v7_6, "..."), "…")).toString();
                                                                            String v10_7 = kotlin.text.StringsKt.startsWith$default(v12_8.getComment(), v8_18, 0, 2, 0);
                                                                            String v13_15 = com.yunke.helper.script.Script.a.n();
                                                                            int v14_13 = v12_8.getComment();
                                                                            String v15_13 = new StringBuilder();
                                                                            v18_1 = v3_0;
                                                                            v15_13.append("省略号匹配: 去除省略号后=\'");
                                                                            v15_13.append(v8_18);
                                                                            v15_13.append("\', 数据库内容=\'");
                                                                            v15_13.append(v14_13);
                                                                            v15_13.append("\', 前缀匹配=");
                                                                            v15_13.append(v10_7);
                                                                            com.yunke.util.j.a(v13_15, v15_13.toString());
                                                                            v8_14 = v10_7;
                                                                        } else {
                                                                            v29_2 = v8_3;
                                                                            if (!kotlin.text.StringsKt.endsWith$default(v7_6, "…", 0, 2, 0)) {
                                                                                v8_14 = kotlin.jvm.internal.Intrinsics.areEqual(v7_6, v12_8.getComment());
                                                                                String v10_5 = com.yunke.helper.script.Script.a.n();
                                                                                String v13_12 = v12_8.getComment();
                                                                                int v14_11 = new StringBuilder();
                                                                                v14_11.append("完全匹配: 解析内容=\'");
                                                                                v14_11.append(v7_6);
                                                                                v14_11.append("\', 数据库内容=\'");
                                                                                v14_11.append(v13_12);
                                                                                v14_11.append("\', 完全匹配=");
                                                                                v14_11.append(v8_14);
                                                                                com.yunke.util.j.a(v10_5, v14_11.toString());
                                                                                v18_1 = v3_0;
                                                                            }
                                                                        }
                                                                        String v3_4 = com.yunke.helper.script.Script.a;
                                                                        String v10_8 = v3_4.n();
                                                                        String v11_20 = new StringBuilder();
                                                                        v11_20.append("匹配检查: 用户名匹配=");
                                                                        v11_20.append(v0_40);
                                                                        v11_20.append(", 内容匹配=");
                                                                        v11_20.append(v8_14);
                                                                        com.yunke.util.j.a(v10_8, v11_20.toString());
                                                                        if ((v0_40 == null) || (v8_14 == 0)) {
                                                                            v0_11 = v28_0;
                                                                            v10_1 = v18_1;
                                                                            v17 = 2;
                                                                            String v3_5 = v3_4.n();
                                                                            int v6_10 = v12_8.getThirdFriendNickName();
                                                                            String v7_14 = new StringBuilder();
                                                                            v7_14.append("发送内容不一致");
                                                                            v7_14.append(v6_10);
                                                                            v7_14.append("---name");
                                                                            v7_14.append(v29_2);
                                                                            com.yunke.util.j.a(v3_5, v7_14.toString());
                                                                            v15_14 = v4_5;
                                                                            v4_0 = v2_2;
                                                                            if (v4_0 != (v5_4 - 1)) {
                                                                                v8_6 = v9_6;
                                                                                v7_9 = v15_14;
                                                                                v16_1 = 1;
                                                                                v28_0 = v0_11;
                                                                                v0_21 = (v4_0 + 1);
                                                                                v3_0 = v10_1;
                                                                                v4_7 = v12_8;
                                                                                v10_0 = v16_1;
                                                                                v6_1 = v17;
                                                                                v30_1 = 0;
                                                                            } else {
                                                                                v1_2.a = v15_14;
                                                                                v1_2.b = v12_8;
                                                                                v1_2.c = 0;
                                                                                v1_2.d = 0;
                                                                                v1_2.e = 0;
                                                                                v1_2.f = 0;
                                                                                v1_2.m = 21;
                                                                                v2_10 = v15_14.s0(v9_6, v1_2);
                                                                                if (v2_10 != v10_1) {
                                                                                    v4_7 = v12_8;
                                                                                    v12_13 = v15_14;
                                                                                    if (((Boolean) v2_10).booleanValue()) {
                                                                                        v7_9 = v12_13;
                                                                                        v16_1 = 1;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (android.text.TextUtils.isEmpty(v12_8.getVideoName())) {
                                                                                v10_1 = v18_1;
                                                                                v1_2.a = v4_5;
                                                                                v9_19 = 0;
                                                                                v1_2.b = 0;
                                                                                v1_2.c = 0;
                                                                                v1_2.d = 0;
                                                                                v1_2.e = 0;
                                                                                v1_2.f = 0;
                                                                                v1_2.m = 17;
                                                                                if (v4_5.I0(v6_3, v12_8, v1_2) != v10_1) {
                                                                                    v1_2.a = v9_19;
                                                                                    v1_2.m = 18;
                                                                                    if (v4_5.h0(v1_2) != v10_1) {
                                                                                        v16_2 = 1;
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_2);
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                                v1_2.a = v4_5;
                                                                                v1_2.b = v12_8;
                                                                                v1_2.c = v9_6;
                                                                                v1_2.d = v6_3;
                                                                                v1_2.e = v7_6;
                                                                                v1_2.f = 0;
                                                                                v1_2.g = v5_4;
                                                                                v1_2.h = v2_2;
                                                                                v1_2.m = 10;
                                                                                v10_1 = v18_1;
                                                                                if (v4_5.z0(1000, v1_2) != v10_1) {
                                                                                    v14_5 = v6_3;
                                                                                    v13_6 = v7_6;
                                                                                    v11_2 = v12_8;
                                                                                    v7_2 = v4_5;
                                                                                    v4_2 = v2_2;
                                                                                    Object v0_53 = (v14_5.l().right - ((v14_5.l().right - v14_5.l().left) / 20));
                                                                                    v17 = 2;
                                                                                    int v2_17 = (v14_5.l().top + ((v14_5.l().bottom - v14_5.l().top) / 2));
                                                                                    v1_2.a = v7_2;
                                                                                    v1_2.b = v11_2;
                                                                                    v1_2.c = v9_6;
                                                                                    v1_2.d = v14_5;
                                                                                    v1_2.e = v13_6;
                                                                                    v1_2.g = v5_4;
                                                                                    v1_2.h = v4_2;
                                                                                    v1_2.i = v0_53;
                                                                                    v1_2.j = v2_17;
                                                                                    v1_2.m = 11;
                                                                                    String v19_0 = v0_53;
                                                                                    String v23_0 = v1_2;
                                                                                    String v20_0 = v2_17;
                                                                                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v19_0, v20_0, 0, 0, v23_0, 8, 0) != v10_1) {
                                                                                        v12_4 = v5_4;
                                                                                        v0_10 = v13_6;
                                                                                        v5_3 = v19_0;
                                                                                        v1_2 = v23_0;
                                                                                        v13_3 = v9_6;
                                                                                        v9_4 = v4_2;
                                                                                        v4_1 = v20_0;
                                                                                        int v2_19 = com.yunke.helper.script.Script.a.n();
                                                                                        String v3_15 = new StringBuilder();
                                                                                        v3_15.append("点击列表坐标---index---x==");
                                                                                        v3_15.append(v5_3);
                                                                                        v3_15.append("---y==");
                                                                                        v3_15.append(v4_1);
                                                                                        com.yunke.util.j.a(v2_19, v3_15.toString());
                                                                                        v1_2.a = v7_2;
                                                                                        v1_2.b = v11_2;
                                                                                        v1_2.c = v13_3;
                                                                                        v1_2.d = v14_5;
                                                                                        v1_2.e = v0_10;
                                                                                        v1_2.g = v12_4;
                                                                                        v1_2.h = v9_4;
                                                                                        v1_2.m = 12;
                                                                                        if (v7_2.z0(1000, v1_2) != v10_1) {
                                                                                            v4_0 = v9_4;
                                                                                            v15_1 = v11_2;
                                                                                            v5_2 = v12_4;
                                                                                            v12_1 = v0_10;
                                                                                            v9_1 = v7_2;
                                                                                            com.yunke.helper.ui.windows.Windows.a.d0(v16_1);
                                                                                            v1_2.a = v9_1;
                                                                                            v1_2.b = v15_1;
                                                                                            v1_2.c = v13_3;
                                                                                            v1_2.d = v14_5;
                                                                                            v1_2.e = v12_1;
                                                                                            v1_2.g = v5_2;
                                                                                            v1_2.h = v4_0;
                                                                                            v1_2.m = 13;
                                                                                            if (v9_1.z0(1000, v1_2) != v10_1) {
                                                                                                v14_1 = v13_3;
                                                                                                v13_1 = v14_5;
                                                                                                int v22_2 = v12_1;
                                                                                                v12_14 = v5_2;
                                                                                                String v19_1 = v15_1.getVideoName();
                                                                                                String v20_1 = v15_1.getThirdUserNickName();
                                                                                                String v21_1 = v15_1.getComment();
                                                                                                String v23_1 = v15_1.getThirdFriendNickName();
                                                                                                v1_2.a = v9_1;
                                                                                                v1_2.b = v15_1;
                                                                                                v1_2.c = v14_1;
                                                                                                v1_2.d = v13_1;
                                                                                                v1_2.e = 0;
                                                                                                v1_2.g = v12_14;
                                                                                                v1_2.h = v4_0;
                                                                                                v1_2.m = 14;
                                                                                                String v24_1 = v1_2;
                                                                                                String v18_3 = v9_1;
                                                                                                v0_9 = v18_3.E0(v19_1, v20_1, v21_1, v22_2, v23_1, v24_1);
                                                                                                if (v0_9 != v10_1) {
                                                                                                    v6_2 = v18_3;
                                                                                                    v1_2 = v24_1;
                                                                                                    v5_17 = v15_1;
                                                                                                    if (!((Boolean) v0_9).booleanValue()) {
                                                                                                        v1_2.a = v6_2;
                                                                                                        v1_2.b = v5_17;
                                                                                                        v1_2.c = v14_1;
                                                                                                        v1_2.d = 0;
                                                                                                        v1_2.g = v12_14;
                                                                                                        v1_2.h = v4_0;
                                                                                                        v1_2.m = 19;
                                                                                                        v0_9 = v6_2.M(v1_2);
                                                                                                        if (v0_9 != v10_1) {
                                                                                                            v15_14 = v6_2;
                                                                                                            v13_19 = v14_1;
                                                                                                            v14_15 = v5_17;
                                                                                                            if (!((Boolean) v0_9).booleanValue()) {
                                                                                                                v1_2.a = v15_14;
                                                                                                                v1_2.b = v14_15;
                                                                                                                v1_2.c = v13_19;
                                                                                                                v1_2.g = v12_14;
                                                                                                                v1_2.h = v4_0;
                                                                                                                v0_11 = v28_0;
                                                                                                                v1_2.m = v0_11;
                                                                                                                if (v15_14.h0(v1_2) != v10_1) {
                                                                                                                    v5_4 = v12_14;
                                                                                                                    v9_6 = v13_19;
                                                                                                                    v12_8 = v14_15;
                                                                                                                } else {
                                                                                                                }
                                                                                                            } else {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                            }
                                                                                                        } else {
                                                                                                        }
                                                                                                    } else {
                                                                                                        v1_2.a = v6_2;
                                                                                                        v1_2.b = v5_17;
                                                                                                        v1_2.c = v13_1;
                                                                                                        v9_21 = 0;
                                                                                                        v1_2.d = 0;
                                                                                                        v1_2.m = 15;
                                                                                                        if (v6_2.h0(v1_2) != v10_1) {
                                                                                                            v4_22 = v13_1;
                                                                                                            v1_2.a = v9_21;
                                                                                                            v1_2.b = v9_21;
                                                                                                            v1_2.c = v9_21;
                                                                                                            v1_2.m = 16;
                                                                                                            if (v6_2.I0(v4_22, v5_17, v1_2) != v10_1) {
                                                                                                                v16_4 = 1;
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_4);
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
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                    }
                                                                } else {
                                                                    v10_1 = v3_0;
                                                                }
                                                            } else {
                                                                if (v4_0 != (v5_4 - 1)) {
                                                                    v0_11 = v28_0;
                                                                    v10_1 = v3_0;
                                                                    v17 = 2;
                                                                } else {
                                                                    v1_2.a = v7_9;
                                                                    v1_2.b = v12_8;
                                                                    v1_2.c = 0;
                                                                    v1_2.m = 8;
                                                                    v0_9 = v7_9.s0(v8_6, v1_2);
                                                                    if (v0_9 != v3_0) {
                                                                        v5_6 = v7_9;
                                                                        v4_7 = v12_8;
                                                                        if (((Boolean) v0_9).booleanValue()) {
                                                                            v0_11 = v28_0;
                                                                            v10_1 = v3_0;
                                                                            v7_9 = v5_6;
                                                                            v17 = 2;
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            v0_11 = v28_0;
                                                            v10_1 = v3_0;
                                                            v17 = v6_1;
                                                            if (v4_0 != (v5_4 - 1)) {
                                                            } else {
                                                                v1_2.a = v7_9;
                                                                v1_2.b = v12_8;
                                                                v1_2.c = 0;
                                                                v1_2.m = 7;
                                                                v2_3 = v7_9.s0(v8_6, v1_2);
                                                                if (v2_3 != v10_1) {
                                                                    v5_8 = v7_9;
                                                                    v4_7 = v12_8;
                                                                    if (((Boolean) v2_3).booleanValue()) {
                                                                        v16_1 = 1;
                                                                        v7_9 = v5_8;
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (v4_0 == (v5_4 - 1)) {
                                                            v1_2.a = v7_9;
                                                            v1_2.b = v12_8;
                                                            v1_2.c = 0;
                                                            v1_2.m = 6;
                                                            v0_9 = v7_9.s0(v8_6, v1_2);
                                                            if (v0_9 != v3_0) {
                                                                v5_10 = v7_9;
                                                                v4_7 = v12_8;
                                                                if (((Boolean) v0_9).booleanValue()) {
                                                                    v0_11 = v28_0;
                                                                    v7_9 = v5_10;
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_0);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (v4_0 == (v5_4 - 1)) {
                                                        v1_2.a = v7_9;
                                                        v1_2.b = v12_8;
                                                        v1_2.c = 0;
                                                        v1_2.m = 5;
                                                        v0_9 = v7_9.s0(v8_6, v1_2);
                                                        if (v0_9 != v3_0) {
                                                            v5_10 = v7_9;
                                                            v4_7 = v12_8;
                                                            if (((Boolean) v0_9).booleanValue()) {
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_0);
                                                            }
                                                        }
                                                    }
                                                }
                                                v0_11 = v28_0;
                                                v17 = v6_1;
                                                v16_1 = v10_0;
                                                v10_1 = v3_0;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v30_1);
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v30_1);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v30_1);
                    }
                } else {
                }
            case 1:
                v28_0 = 20;
                v30_1 = 0;
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v5_13 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 2:
                v28_0 = 20;
                v30_1 = 0;
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v5_13 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 3:
                v28_0 = 20;
                v30_1 = 0;
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v5_13 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 4:
                v28_0 = 20;
                v30_1 = 0;
                v4_0 = v1_2.h;
                v5_4 = v1_2.g;
                String v7_8 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v8_5 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                int v9_10 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12_8 = v8_5;
                v8_6 = v7_8;
                v7_9 = v9_10;
                break;
            case 5:
                v28_0 = 20;
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v5_10 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 6:
                v28_0 = 20;
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v5_10 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 7:
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v5_8 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v2_3 = v0_9;
                v10_1 = v3_0;
                v17 = 2;
                v0_11 = 20;
                break;
            case 8:
                v28_0 = 20;
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v5_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v16_1 = 1;
                break;
            case 9:
                v28_0 = 20;
                int v4_4 = v1_2.h;
                v5_4 = v1_2.g;
                v7_6 = ((String) v1_2.f);
                v8_3 = ((String) v1_2.e);
                int v9_8 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                String v11_5 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v12_8 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                String v13_8 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v2_2 = v4_4;
                v6_3 = v9_8;
                v16_1 = 1;
                v9_6 = v11_5;
                v4_5 = v13_8;
                break;
            case 10:
                v28_0 = 20;
                v4_2 = v1_2.h;
                v5_4 = v1_2.g;
                String v7_4 = ((String) v1_2.e);
                int v8_1 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v9_6 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v11_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                String v12_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v13_6 = v7_4;
                v14_5 = v8_1;
                v16_1 = 1;
                v7_2 = v12_6;
                v10_1 = v3_0;
                break;
            case 11:
                v28_0 = 20;
                v4_1 = v1_2.j;
                v5_3 = v1_2.i;
                v9_4 = v1_2.h;
                v12_4 = v1_2.g;
                String v13_5 = ((String) v1_2.e);
                v14_5 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                String v15_6 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v11_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v7_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v17 = 2;
                v16_1 = 1;
                v0_10 = v13_5;
                v13_3 = v15_6;
                v10_1 = v3_0;
                break;
            case 12:
                v28_0 = 20;
                v4_0 = v1_2.h;
                v5_2 = v1_2.g;
                int v9_3 = ((String) v1_2.e);
                String v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v13_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v14_4 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                String v15_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12_1 = v9_3;
                v9_1 = v15_4;
                v15_1 = v14_4;
                v14_5 = v12_3;
                v17 = 2;
                v16_1 = 1;
                v10_1 = v3_0;
                break;
            case 13:
                v28_0 = 20;
                v4_0 = v1_2.h;
                v5_2 = v1_2.g;
                v12_1 = ((String) v1_2.e);
                v13_1 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_1 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v15_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v9_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v10_1 = v3_0;
                v17 = 2;
                break;
            case 14:
                v4_0 = v1_2.h;
                v12_14 = v1_2.g;
                v13_1 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_1 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v15_1 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v28_0 = 20;
                String v5_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v10_1 = v3_0;
                v17 = 2;
                v6_2 = v5_1;
                break;
            case 15:
                v4_22 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v5_17 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v6_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v10_1 = v3_0;
                v9_21 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v0_9);
                v16_4 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_4);
            case 17:
                v4_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v10_1 = v3_0;
                v9_19 = 0;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v0_9);
                v16_2 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_2);
            case 19:
                v4_0 = v1_2.h;
                v12_14 = v1_2.g;
                v13_19 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_15 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v15_14 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v10_1 = v3_0;
                v17 = 2;
                v28_0 = 20;
                break;
            case 20:
                v4_0 = v1_2.h;
                v12_14 = v1_2.g;
                v13_19 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_15 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v15_14 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v10_1 = v3_0;
                v17 = 2;
                v0_11 = 20;
                break;
            case 21:
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v12_13 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v2_10 = v0_9;
                v10_1 = v3_0;
                v17 = 2;
                v0_11 = 20;
                break;
            case 22:
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v12_10 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v2_4 = v0_9;
                v17 = 2;
                v16_1 = 1;
                v0_11 = 20;
                v10_1 = v3_0;
                break;
            case 23:
                v4_7 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2.b);
                v12_10 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v17 = 2;
                v16_1 = 1;
                v0_11 = 20;
                v11_6 = 0;
                v10_1 = v3_0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v10_1;
    }

    public static final synthetic Object n(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.c0(p1, p2, p3);
    }

    static synthetic Object n0(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.m0(p1, p2, p3);
    }

    public static final synthetic Object o(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.d0(p1, p2, p3);
    }

    private final Object o0(String p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object p(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.e0(p1);
    }

    private final Object p0(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object q(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, com.yunke.common.net.entity.WechatVideoCommentMessageStatus p3, kotlin.coroutines.Continuation p4)
    {
        return p0.f0(p1, p2, p3, p4);
    }

    private final Object q0(com.yunke.rpa.uni.UiObject p6, Boolean p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$u v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$u)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$u(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$u) p8);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$u) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$u) p8).e = (v1_2 - -2147483648);
            }
        }
        boolean v8_3;
        boolean v8_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v8_3 = com.yunke.rpa.uni.UiObject.E0(p6, 0, 0, 2, 0);
            if (kotlin.jvm.internal.Intrinsics.areEqual(p7, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
                v0_2.a = p6;
                v0_2.b = v8_3;
                v0_2.e = 1;
                if (this.z0(500, v0_2) != v1_1) {
                    p6.refresh();
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                Boolean v6_3 = v0_2.b;
                Object v7_7 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                v8_3 = v6_3;
                p6 = v7_7;
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_3);
    }

    public static final synthetic Object r(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.g0(p1, p2, p3);
    }

    static synthetic Object r0(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, Boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = Boolean.TRUE;
        }
        return p0.q0(p1, p2, p3);
    }

    public static final synthetic Object s(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h0(p1);
    }

    private final Object s0(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.E0(p3, 0, 0, 2, 0));
    }

    public static final synthetic Object t(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    public static final synthetic Object u(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.m0(p1, p2, p3);
    }

    public static final synthetic Object v(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o0(p1, p2);
    }

    private final Object v0(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$x)) {
            v0_4 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$x(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$x) p15);
            long v1_13 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$x) p15).d;
            if ((v1_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$x) p15).d = (v1_13 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$x v4 = v0_4;
        long v1_10;
        Object v15_24;
        com.yunke.rpa.uni.UiObject v13;
        Object v15_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v10 = 0;
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                Object v15_23 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("搜索").w0(1);
                v4.a = this;
                v4.d = 1;
                v15_1 = v15_23.l0(3000, v4);
                if (v15_1 != v0_1) {
                    v13 = this;
                    long v1_18 = ((com.yunke.rpa.uni.UiObject) v15_1);
                    if (v1_18 == 0) {
                        v15_24 = 0;
                        if (v15_24 != null) {
                            v4.a = 0;
                            v4.d = 3;
                            if (v13.z0(2000, v4) != v0_1) {
                                Object v15_34 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                v4.d = 4;
                                v15_1 = v15_34.l0(1000, v4);
                                if (v15_1 != v0_1) {
                                    Object v15_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                    if (v15_2 == null) {
                                        if (v10 != null) {
                                            Object v15_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("互动消息").w0(1);
                                            v4.d = 6;
                                            v15_1 = v15_8.l0(1000, v4);
                                            if (v15_1 != v0_1) {
                                                long v1_5 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                                if (v1_5 == 0) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                } else {
                                                    v4.d = 7;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) != v0_1) {
                                                        v4.d = 8;
                                                        if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.z0(1000, v4) != v0_1) {
                                                            v4.d = 9;
                                                            Object v15_15 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.O(v4);
                                                            if (v15_15 != v0_1) {
                                                                return v15_15;
                                                            } else {
                                                            }
                                                        } else {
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
                                        v15_2.K0("互动消息", 0);
                                        v4.d = 5;
                                        if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.z0(1000, v4) != v0_1) {
                                            v10 = kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        if ((!v1_18.isClickable()) || (!v1_18.isEnabled())) {
                            v4.a = v13;
                            v4.d = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v1_18, 0, 0, v4, 2, 0) != v0_1) {
                                v1_10 = v13;
                                v13 = v1_10;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击搜索");
                                v15_24 = kotlin.Unit.INSTANCE;
                            } else {
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v1_18, 0, 0, 2, 0);
                        }
                    }
                } else {
                }
            case 1:
                long v1_12 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v13 = v1_12;
                break;
            case 2:
                v1_10 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_1);
                return v15_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public static final synthetic Object w(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    private final Object w0(String p20, java.util.List p21, kotlin.coroutines.Continuation p22)
    {
        int v1_1;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_0;
        if (!(p22 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$y)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$y(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$y) p22);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$y) p22).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$y) p22).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v1_2;
        Object v12_6;
        Object v6_5;
        int v4_5;
        int v1_3;
        int v15_1;
        Object v12_3;
        int v13_14;
        Object v12_8;
        int v4_2;
        int v15_3;
        String v14_7;
        int v4_3;
        Object v12_5;
        String v0_5 = v1_1.e;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v9_2 = 1;
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                String v0_40 = new java.util.ArrayList();
                v0_40.addAll(p21);
                int v4_1 = com.yunke.helper.script.Script.a.n();
                Object v12_1 = new StringBuilder();
                v12_1.append("发送内容");
                v12_1.append(v0_40);
                com.yunke.util.j.a(v4_1, v12_1.toString());
                v4_2 = v0_40;
                v12_3 = v2_0;
                v1_1.a = v12_3;
                v1_1.b = v4_2;
                v1_1.c = 0;
                v1_1.g = v9_2;
                if (v12_3.z0(500, v1_1) != v3_0) {
                    if (v4_2.size() != 0) {
                        String v0_4 = ((com.yunke.repository.db.model.MsgContent) v4_2.get(0));
                        v4_2.remove(v0_4);
                        int v13_3 = com.yunke.helper.script.Script.a.n();
                        String v14_1 = new StringBuilder();
                        v14_1.append("msg剩余个数");
                        v14_1.append(v4_2);
                        com.yunke.util.j.a(v13_3, v14_1.toString());
                        if (!android.text.TextUtils.isEmpty(v0_4.getAnswer())) {
                            int v13_8 = com.yunke.rpa.api.By.a.q("EditText").w0(v9_2);
                            v1_1.a = v12_3;
                            v1_1.b = v4_2;
                            v1_1.c = v0_4;
                            v1_1.g = 2;
                            int v13_9 = v13_8.l0(3000, v1_1);
                            if (v13_9 != v3_0) {
                                v15_1 = v1_1;
                                v1_2 = v4_2;
                                v4_3 = v0_4;
                                v0_5 = v13_9;
                                String v14_5;
                                String v0_6 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                int v13_11 = com.yunke.helper.script.Script.a.n();
                                if (v0_6 == null) {
                                    v14_5 = 0;
                                } else {
                                    v14_5 = v9_2;
                                }
                                StringBuilder v9_1 = new StringBuilder();
                                v9_1.append("checkContacts eitNode =");
                                v9_1.append(v14_5);
                                v9_1.append(" ");
                                com.yunke.util.j.a(v13_11, v9_1.toString());
                                if (v0_6 != null) {
                                    v15_1.a = v12_3;
                                    v15_1.b = v1_2;
                                    v15_1.c = v4_3;
                                    v15_1.d = v0_6;
                                    v15_1.g = 3;
                                    Object v12_4 = v0_6;
                                    if (com.yunke.rpa.uni.UiObject.B(v12_4, 0, 0, v15_1, 2, 0) != v3_0) {
                                        v12_5 = v4_3;
                                        v4_5 = v12_4;
                                        v14_7 = v12_3;
                                        v13_14 = v1_2;
                                        v1_1 = v15_1;
                                        v1_1.a = v14_7;
                                        v1_1.b = v13_14;
                                        v1_1.c = v12_5;
                                        v1_1.d = v4_5;
                                        v1_1.g = 4;
                                        if (v14_7.z0(1000, v1_1) != v3_0) {
                                            v4_5.K0(String.valueOf(v12_5.getAnswer()), 0);
                                            v1_1.a = v14_7;
                                            v1_1.b = v13_14;
                                            v1_1.c = 0;
                                            v1_1.d = 0;
                                            v1_1.g = 5;
                                            v6_5 = 1000;
                                            if (v14_7.z0(1000, v1_1) != v3_0) {
                                                v4_2 = v13_14;
                                                v12_6 = v14_7;
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                v1_1.a = v12_6;
                                                v1_1.b = v4_2;
                                                v1_1.g = 6;
                                                if (v12_6.z0(v6_5, v1_1) != v3_0) {
                                                    v9_2 = 1;
                                                    String v0_20 = com.yunke.rpa.api.By.a.q("ImageView").v("发送").r(1);
                                                    v1_1.a = v12_6;
                                                    v1_1.b = v4_2;
                                                    v1_1.g = 7;
                                                    v0_5 = v0_20.l0(2000, v1_1);
                                                    if (v0_5 != v3_0) {
                                                        String v0_21 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                        int v13_17 = com.yunke.helper.script.Script.a;
                                                        com.yunke.util.j.a(v13_17.n(), "checkContacts eitNode 777 ");
                                                        if (v0_21 != null) {
                                                            v1_1.a = v12_6;
                                                            v1_1.b = v4_2;
                                                            v1_1.c = v0_21;
                                                            v1_1.g = 8;
                                                            int v13_19 = v12_6.M(v1_1);
                                                            if (v13_19 != v3_0) {
                                                                v15_3 = v1_1;
                                                                v1_3 = v12_6;
                                                                v12_8 = v0_21;
                                                                v0_5 = v13_19;
                                                                if (!((Boolean) v0_5).booleanValue()) {
                                                                    String v0_24 = com.yunke.helper.script.Script.a;
                                                                    com.yunke.util.j.a(v0_24.n(), "checkContacts eitNode 888 ");
                                                                    if ((!v12_8.isClickable()) || (!v12_8.isEnabled())) {
                                                                        v15_3.a = v1_3;
                                                                        v15_3.b = v4_2;
                                                                        v15_3.c = 0;
                                                                        v15_3.g = 9;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v12_8, 0, 0, v15_3, 3, 0) != v3_0) {
                                                                            v12_3 = v1_3;
                                                                            v1_1 = v15_3;
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode clicks=");
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        com.yunke.rpa.uni.UiObject.u(v12_8, 0, 0, 2, 0);
                                                                        com.yunke.util.j.a(v0_24.n(), "sendNode click=");
                                                                        v12_3 = v1_3;
                                                                        v1_1 = v15_3;
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            String v0_31 = v13_17.n();
                                                            int v1_6 = new StringBuilder();
                                                            v1_6.append("privateLetterSendNode =");
                                                            v1_6.append(0);
                                                            v1_6.append(" ");
                                                            com.yunke.util.j.a(v0_31, v1_6.toString());
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_2);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_2);
                    }
                } else {
                }
            case 1:
                v4_2 = ((java.util.List) v1_1.b);
                v12_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 2:
                v4_3 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                Object v12_18 = ((java.util.List) v1_1.b);
                int v13_30 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v15_1 = v1_1;
                v1_2 = v12_18;
                v12_3 = v13_30;
                break;
            case 3:
                v4_5 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_5 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v13_14 = ((java.util.List) v1_1.b);
                v14_7 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 4:
                v4_5 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_5 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v13_14 = ((java.util.List) v1_1.b);
                v14_7 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 5:
                v4_2 = ((java.util.List) v1_1.b);
                v12_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v6_5 = 1000;
                break;
            case 6:
                v4_2 = ((java.util.List) v1_1.b);
                v12_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 7:
                v4_2 = ((java.util.List) v1_1.b);
                v12_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 8:
                int v4_8 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                Object v12_11 = ((java.util.List) v1_1.b);
                int v13_26 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v12_8 = v4_8;
                v4_2 = v12_11;
                v15_3 = v1_1;
                v1_3 = v13_26;
                break;
            case 9:
                v4_2 = ((java.util.List) v1_1.b);
                v12_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public static final synthetic Object x(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, Boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.q0(p1, p2, p3);
    }

    private final Object x0(String p18, int p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$z)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$z(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$z) p20);
            int v3_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$z) p20).e;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$z) p20).e = (v3_9 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$z v6 = v2_1;
        int v3_7;
        int v5_0;
        com.yunke.rpa.uni.UiObject v15;
        int v4_5;
        int v12;
        int v3_4;
        int v4_0;
        int v3_0;
        Object v1_4 = v6.c;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                Object v1_19 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("关闭面板").w0(1);
                v6.a = this;
                v3_0 = p19;
                v6.b = p19;
                v6.e = 1;
                v1_4 = v1_19.l0(2000, v6);
                if (v1_4 != v2_3) {
                    v5_0 = this;
                    if (((com.yunke.rpa.uni.UiObject) v1_4) != null) {
                        Object v1_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                        v6.a = v5_0;
                        v6.b = v3_0;
                        v6.e = 4;
                        v1_4 = v1_3.l0(2000, v6);
                        if (v1_4 != v2_3) {
                            v12 = v5_0;
                            int v11_0 = v3_0;
                            int v3_3 = ((com.yunke.rpa.uni.UiObject) v1_4);
                            if (v3_3 != 0) {
                                v6.a = v12;
                                v6.b = v11_0;
                                v6.e = 5;
                                if (com.yunke.rpa.uni.UiObject.B(v3_3, 0, 0, v6, 2, 0) != v2_3) {
                                    v3_4 = v11_0;
                                    v4_5 = v12;
                                    v6.a = 0;
                                    v6.e = 6;
                                    v1_4 = v4_5.P(v3_4, v6);
                                    if (v1_4 != v2_3) {
                                        if (!((Boolean) v1_4).booleanValue()) {
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                        }
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                        Object v1_24 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("更多面板").w0(1);
                        v6.a = v5_0;
                        v6.b = v3_0;
                        v6.e = 2;
                        v1_4 = v1_24.l0(2000, v6);
                        if (v1_4 != v2_3) {
                            v15 = v3_0;
                            v3_7 = v5_0;
                            Object v1_25 = ((com.yunke.rpa.uni.UiObject) v1_4);
                            if (v1_25 != null) {
                                v6.a = v3_7;
                                v6.b = v15;
                                v6.e = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v1_25, 0, 0, v6, 2, 0) != v2_3) {
                                    v4_0 = v3_7;
                                    v3_0 = v15;
                                    v5_0 = v4_0;
                                } else {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_0 = v6.b;
                v5_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 2:
                int v3_6 = v6.b;
                int v4_12 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15 = v3_6;
                v3_7 = v4_12;
                break;
            case 3:
                v3_0 = v6.b;
                v4_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v3_0 = v6.b;
                int v4_9 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v12 = v4_9;
                break;
            case 5:
                v3_4 = v6.b;
                v4_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_3;
    }

    public static final synthetic Object y(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.s0(p1, p2);
    }

    private final Object y0(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object z(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v0(p1);
    }

    private final Object z0(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a0 v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a0(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a0) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a0) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$a0) p7).c = (v1_2 - -2147483648);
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

    public final Object A0(String p37, com.yunke.repository.db.table.AppInstanceModel p38, kotlin.coroutines.Continuation p39)
    {
        boolean v2_1;
        if (!(p39 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b0)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b0(this, p39);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b0) p39);
            Object v3_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b0) p39).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$b0) p39).e = (v3_2 - -2147483648);
            }
        }
        boolean v2_3;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v4_0;
        String v1_5 = v2_1.c;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v4_2 = v2_1.e;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v1_5);
            if (!android.text.TextUtils.isEmpty(p37)) {
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.c.clear();
                String v1_16 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) new com.google.gson.Gson().fromJson(p37, com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel));
                if (v1_16 != null) {
                    com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v4_5 = com.yunke.helper.script.Script.a.n();
                    com.yunke.repository.model.WechatVideoCommentTaskModel v8_2 = new StringBuilder();
                    v8_2.append("抖音评论互动回复实体---");
                    v8_2.append(v1_16);
                    com.yunke.util.j.a(v4_5, v8_2.toString());
                    if (!android.text.TextUtils.isEmpty(v1_16.getTaskKey())) {
                        com.yunke.repository.model.WechatVideoCommentTaskModel v8_5 = new com.yunke.repository.model.WechatVideoCommentTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
                        v8_5.setOneClickLeadEnabled(v1_16.getOneClickLeadStatus());
                        v8_5.setBusinessToolEnabled(v1_16.getBusinessToolStatus());
                        v8_5.setBusinessToolName(v1_16.getBusinessToolName());
                        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b = v8_5;
                    } else {
                        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v4_13 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.z0();
                        if (v4_13 != null) {
                            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.b = v4_13;
                        } else {
                            return "请先配置内容";
                        }
                    }
                    v2_1.a = this;
                    v2_1.e = 1;
                    v1_5 = this.C0(v1_16, p38, v2_1);
                    if (v1_5 != v3_1) {
                        v4_0 = this;
                        String v1_4 = ((Boolean) v1_5).booleanValue();
                        v2_1.a = 0;
                        v2_1.b = v1_4;
                        v2_1.e = 2;
                        boolean v2_2 = v4_0.M(v2_1);
                        if (v2_2 != v3_1) {
                            v2_3 = v1_4;
                            v1_5 = v2_2;
                        } else {
                            return v3_1;
                        }
                    }
                } else {
                    return "没有内容";
                }
            } else {
                return "失败";
            }
        } else {
            if (v4_2 == 1) {
                v4_0 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
            } else {
                if (v4_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_3 = v2_1.b;
                    kotlin.ResultKt.throwOnFailure(v1_5);
                }
            }
        }
        if (!((Boolean) v1_5).booleanValue()) {
            if (!v2_3) {
                return "失败";
            } else {
                return "";
            }
        } else {
            return "失败";
        }
    }

    public final Object J0(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$j0)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$j0(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$j0) p8);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$j0) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$j0) p8).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_1;
        kotlin.Unit v8_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_0 = v0_3.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v2_1 = this;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                kotlin.Unit v8_4 = ((com.yunke.rpa.uni.UiObject) v8_1);
                if (v8_4 != null) {
                    if (v8_4.p() != 0) {
                        if (!com.yunke.rpa.uni.UiObject.B0(v8_4, 0, 0, 2, 0)) {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        }
        v0_3.a = v2_1;
        v0_3.d = 1;
        v8_1 = v2_1.S(v0_3);
        if (v8_1 != v1_1) {
        } else {
            return v1_1;
        }
    }

    public final Object K0(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k0)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k0(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k0) p10);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k0) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$k0) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_1;
        Boolean v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v0_2.a = this;
            v0_2.d = 1;
            v10_1 = this.S(v0_2);
            if (v10_1 != v1_1) {
                v2_1 = this;
                Boolean v10_2 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v10_2 != null) {
                    Boolean v8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    if (v2_1.q0(v10_2, v8, v0_2) != v1_1) {
                        v0_2.a = v2_1;
                        v0_2.d = 3;
                        v10_1 = v2_1.M(v0_2);
                        if (v10_1 != v1_1) {
                            if (!((Boolean) v10_1).booleanValue()) {
                                v0_2.a = v2_1;
                                v0_2.d = 4;
                                v10_1 = v2_1.S(v0_2);
                                if (v10_1 == v1_1) {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 == 3) {
                        v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v10_1);
                            Boolean v10_7 = ((com.yunke.rpa.uni.UiObject) v10_1);
                            if (v10_7 != null) {
                                if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v10_7)) {
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object V(kotlin.coroutines.Continuation p25)
    {
        com.yunke.repository.model.TiktokSendActionModel v2_1;
        if (!(p25 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i) p25);
            int v3_22 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i) p25).j;
            if ((v3_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$i) p25).j = (v3_22 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v6_0 = v2_1;
        int v3_20;
        int v8_16;
        long v15_0;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v6_1;
        int v4_31;
        int v4_32;
        int v3_7;
        int v3_8;
        String v1_19;
        String v22;
        int v7_6;
        int v7_7;
        int v9_8;
        int v7_8;
        String v13_3;
        String v1_5;
        int v7_9;
        kotlin.jvm.internal.Ref$ObjectRef v10_4;
        int v14_1;
        int v3_17;
        int v7_13;
        String v1_10;
        int v3_19;
        int v8_15;
        String v1_3 = v6_0.h;
        com.yunke.repository.model.TiktokSendActionModel v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_4 = "抖音号";
        switch (v6_0.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
                String v1_2 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                int v3_5 = com.yunke.rpa.api.By.a.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme");
                v6_0.a = this;
                v6_0.b = v1_2;
                v6_0.j = 1;
                v15_0 = "this as java.lang.String).substring(startIndex)";
                v22 = "抖音号";
                v14_1 = "";
                int v3_6 = com.yunke.rpa.uni.BySelector.m0(v3_5, 0, v6_0, 1, 0);
                if (v3_6 != v2_2) {
                    v3_7 = v1_2;
                    v1_3 = v3_6;
                    v7_6 = this;
                    String v1_4 = ((com.yunke.rpa.uni.UiObject) v1_3);
                    v6_0.a = v7_6;
                    v6_0.b = v3_7;
                    v6_0.c = v1_4;
                    v6_0.j = 2;
                    if (v7_6.z0(1000, v6_0) != v2_2) {
                        v3_8 = v1_4;
                        v1_5 = v7_6;
                        v7_7 = v3_7;
                        String v5_0;
                        int v4_3 = com.yunke.helper.script.Script.a.n();
                        if (v3_8 == 0) {
                            v5_0 = 0;
                        } else {
                            v5_0 = 1;
                        }
                        int v3_10;
                        if (v3_8 == 0) {
                            v3_10 = 0;
                        } else {
                            int v3_9 = v3_8.u0();
                            if (v3_9 == 0) {
                            } else {
                                v3_10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v3_9, 0, 0, 2, 0));
                            }
                        }
                        int v8_4 = new StringBuilder();
                        v8_4.append("mineNode!=null ");
                        v8_4.append(v5_0);
                        v8_4.append(" click=");
                        v8_4.append(v3_10);
                        com.yunke.util.j.a(v4_3, v8_4.toString());
                        v6_0.a = v1_5;
                        v6_0.b = v7_7;
                        v6_0.c = 0;
                        v6_0.j = 3;
                        if (v1_5.z0(2500, v6_0) != v2_2) {
                            v3_17 = v7_7;
                            v7_8 = v1_5;
                            com.yunke.helper.script.TokerTiktokVideoScript.a.V();
                            String v1_9 = com.yunke.rpa.api.By.a.q("ImageView").w("用户头像");
                            v6_0.a = v7_8;
                            v6_0.b = v3_17;
                            v6_0.j = 4;
                            v1_3 = v1_9.l0(3000, v6_0);
                            if (v1_3 != v2_2) {
                                String v5_2;
                                v1_10 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                int v4_7 = com.yunke.helper.script.Script.a.n();
                                if (v1_10 == null) {
                                    v5_2 = 0;
                                } else {
                                    v5_2 = 1;
                                }
                                int v8_5;
                                if (v1_10 == null) {
                                    v8_5 = 0;
                                } else {
                                    v8_5 = v1_10.l();
                                }
                                int v12_5 = new StringBuilder();
                                v12_5.append("userAvatarNode!=null ");
                                v12_5.append(v5_2);
                                v12_5.append(" bounds=");
                                v12_5.append(v8_5);
                                com.yunke.util.j.a(v4_7, v12_5.toString());
                                if (v1_10 != null) {
                                    if (v1_10 != null) {
                                        int v9_3;
                                        int v4_14 = com.yunke.rpa.api.By.a;
                                        String v1_18 = com.yunke.rpa.uni.BySelector.G(v4_14.n(v1_10.l().right, v1_10.l().top, com.blankj.utilcode.util.g1.d(), v1_10.l().bottom).m("TextView"), 0, 1, 0);
                                        int v8_12 = com.yunke.helper.script.Script.a.n();
                                        if (v1_18 == null) {
                                            v9_3 = 0;
                                        } else {
                                            v9_3 = 1;
                                        }
                                        kotlin.jvm.internal.Ref$ObjectRef v10_1;
                                        if (v1_18 == null) {
                                            v10_1 = 0;
                                        } else {
                                            v10_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_18.size());
                                        }
                                        int v12_11 = new StringBuilder();
                                        v12_11.append("tvArray!=null ");
                                        v12_11.append(v9_3);
                                        v12_11.append(" size=");
                                        v12_11.append(v10_1);
                                        com.yunke.util.j.a(v8_12, v12_11.toString());
                                        int v8_14 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        v8_14.element = v14_1;
                                        if ((v1_18 != null) && (!v1_18.isEmpty())) {
                                            int v4_18 = v4_14.q("TextView").r0("抖音号：").w0(1).P(2000);
                                            if (v4_18 == 0) {
                                                v5_4 = v22;
                                            } else {
                                                int v4_25;
                                                int v4_19 = v4_18.Q0();
                                                v8_14.element = v4_19;
                                                if (((CharSequence) v4_19).length() <= 0) {
                                                    v5_4 = v22;
                                                    v4_25 = v14_1;
                                                } else {
                                                    v5_4 = v22;
                                                    if (!kotlin.text.StringsKt.startsWith$default(((String) v8_14.element), v5_4, 0, 2, 0)) {
                                                    } else {
                                                        int v4_28 = ((String) v8_14.element).substring(4);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_28, v15_0);
                                                        v4_25 = kotlin.text.StringsKt.trim(v4_28).toString();
                                                    }
                                                }
                                                v8_14.element = v4_25;
                                            }
                                            v7_9 = v1_18;
                                            v1_19 = v3_17;
                                            v3_19 = v1_18.size();
                                            v4_31 = v7_8;
                                            v10_4 = v8_14;
                                            v8_15 = v14_1;
                                            v9_8 = 0;
                                            if (v9_8 >= v3_19) {
                                                v1_19.setName(v8_15);
                                                v1_19.setId(((String) v10_4.element));
                                                v6_0.a = v1_19;
                                                v6_0.b = 0;
                                                v6_0.c = 0;
                                                v6_0.d = 0;
                                                v6_0.e = 0;
                                                v6_0.j = 7;
                                                if (v4_31.z0(1000, v6_0) != v2_2) {
                                                    return v1_19;
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                v6_0.a = v4_31;
                                                v6_0.b = v1_19;
                                                v6_0.c = v7_9;
                                                v6_0.d = v8_15;
                                                v6_0.e = v10_4;
                                                v6_0.f = v9_8;
                                                v6_0.g = v3_19;
                                                v6_0.j = 6;
                                                int v12_16 = v4_31.M(v6_0);
                                                if (v12_16 != v2_2) {
                                                    v13_3 = v8_15;
                                                    v8_16 = v7_9;
                                                    v7_13 = v6_0;
                                                    v6_1 = v4_31;
                                                    v4_32 = v3_19;
                                                    v3_20 = v1_19;
                                                    v1_3 = v12_16;
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return v3_17;
                                        }
                                    } else {
                                        return v3_17;
                                    }
                                } else {
                                    String v1_13 = com.yunke.rpa.api.By.a.q("ImageView").v("添加头像");
                                    v6_0.a = v7_8;
                                    v6_0.b = v3_17;
                                    v6_0.j = 5;
                                    v1_3 = v1_13.l0(3000, v6_0);
                                    if (v1_3 != v2_2) {
                                        String v5_5;
                                        v1_10 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                        int v4_13 = com.yunke.helper.script.Script.a.n();
                                        if (v1_10 == null) {
                                            v5_5 = 0;
                                        } else {
                                            v5_5 = 1;
                                        }
                                        int v8_7;
                                        if (v1_10 == null) {
                                            v8_7 = 0;
                                        } else {
                                            v8_7 = v1_10.l();
                                        }
                                        int v12_7 = new StringBuilder();
                                        v12_7.append("userAvatarNode!=null ");
                                        v12_7.append(v5_5);
                                        v12_7.append(" bounds=");
                                        v12_7.append(v8_7);
                                        v12_7.append(" 添加头像");
                                        com.yunke.util.j.a(v4_13, v12_7.toString());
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
                    return v2_2;
                }
            case 1:
                v3_7 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v7_6 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = "this as java.lang.String).substring(startIndex)";
                v22 = "抖音号";
                v14_1 = "";
                break;
            case 2:
                v3_8 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v7_7 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                int v14_5 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = "this as java.lang.String).substring(startIndex)";
                v22 = "抖音号";
                v1_5 = v14_5;
                v14_1 = "";
                break;
            case 3:
                v3_17 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v7_8 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = "this as java.lang.String).substring(startIndex)";
                v22 = "抖音号";
                v14_1 = "";
                break;
            case 4:
                v3_17 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v7_8 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = "this as java.lang.String).substring(startIndex)";
                v22 = "抖音号";
                v14_1 = "";
                break;
            case 5:
                v3_17 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                v7_8 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v15_0 = "this as java.lang.String).substring(startIndex)";
                v22 = "抖音号";
                v14_1 = "";
                break;
            case 6:
                int v3_18 = v6_0.g;
                v9_8 = v6_0.f;
                v10_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.e);
                v13_3 = ((String) v6_0.d);
                int v7_12 = ((java.util.List) v6_0.c);
                int v14_3 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.b);
                long v15_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_32 = v3_18;
                v3_20 = v14_3;
                v14_1 = "";
                v8_16 = v7_12;
                v7_13 = v6_0;
                v6_1 = v15_2;
                v15_0 = "this as java.lang.String).substring(startIndex)";
                break;
            case 7:
                com.yunke.repository.model.TiktokSendActionModel v2_5 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                return v2_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (!((Boolean) v1_3).booleanValue()) {
            Object v0_9;
            String v1_23 = com.yunke.helper.script.Script.a.n();
            int v12_19 = ((com.yunke.rpa.uni.UiObject) v8_16.get(v9_8)).Q0();
            int v11_2 = new StringBuilder();
            v11_2.append("tvArray[");
            v11_2.append(v9_8);
            v11_2.append("] ");
            v11_2.append(v12_19);
            v11_2.append(" ");
            com.yunke.util.j.a(v1_23, v11_2.toString());
            if (v9_8 != 0) {
                v0_9 = v13_3;
            } else {
                v0_9 = ((com.yunke.rpa.uni.UiObject) v8_16.get(v9_8)).Q0();
            }
            if (android.text.TextUtils.isEmpty(((CharSequence) v10_4.element))) {
                if (v8_16.size() <= 2) {
                    if (v9_8 == 1) {
                        String v1_30 = ((com.yunke.rpa.uni.UiObject) v8_16.get(v9_8)).Q0();
                        v10_4.element = v1_30;
                        if ((((CharSequence) v1_30).length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(((String) v10_4.element), v5_4, 0, 2, 0))) {
                            v10_4.element = v14_1;
                        } else {
                            String v1_38 = ((String) v10_4.element).substring(4);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_38, v15_0);
                            v10_4.element = kotlin.text.StringsKt.trim(v1_38).toString();
                        }
                    }
                } else {
                    if (v9_8 == 2) {
                        String v1_43 = ((com.yunke.rpa.uni.UiObject) v8_16.get(v9_8)).Q0();
                        v10_4.element = v1_43;
                        if ((((CharSequence) v1_43).length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(((String) v10_4.element), v5_4, 0, 2, 0))) {
                            v10_4.element = v14_1;
                        } else {
                            String v1_51 = ((String) v10_4.element).substring(4);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_51, v15_0);
                            v10_4.element = kotlin.text.StringsKt.trim(v1_51).toString();
                        }
                    }
                }
            }
            v9_8++;
            v1_19 = v3_20;
            v3_19 = v4_32;
            v4_31 = v6_1;
            v6_0 = v7_13;
            v7_9 = v8_16;
            v8_15 = v0_9;
        } else {
            return v3_20;
        }
    }

    public final Object t0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$v)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$v(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$v) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$v) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$v) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.M(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v7_1).booleanValue()) {
                    com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.z0(1500, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object u0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$w)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$w(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$w) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$w) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg$w) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.M(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v7_1).booleanValue()) {
                    com.yunke.rpa.api.By.K0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.z0(1500, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
