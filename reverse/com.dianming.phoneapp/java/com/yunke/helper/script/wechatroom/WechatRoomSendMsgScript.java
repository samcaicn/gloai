package com.yunke.helper.script.wechatroom;
public final class WechatRoomSendMsgScript {
    public static final com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript a;
    private static int b;
    public static final int c;

    static WechatRoomSendMsgScript()
    {
        com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript.a = new com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript();
        com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript.c = 8;
        return;
    }

    private WechatRoomSendMsgScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g(p1);
    }

    public static final synthetic Object c(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.i(p1, p3);
    }

    public static final synthetic Object e(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript p0, com.yunke.repository.db.table.WechatRoomMsgModel p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.l(p1, p2, p3);
    }

    private final Object f(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript.b;
            if (v1_1 == null) {
                com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript.b = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object g(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$a(0), p4);
    }

    private final Object h(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object i(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$b v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$b)) {
            v0_2 = new com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$b(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$b) p7);
            Object v1_2 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$b) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$b) p7).c = (v1_2 - -2147483648);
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

    public static synthetic Object k(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript p0, com.yunke.repository.db.table.WechatRoomMsgModel p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.j(p1, p2, p3);
    }

    private final Object l(com.yunke.repository.db.table.WechatRoomMsgModel p12, com.yunke.repository.db.table.AppInstanceModel p13, kotlin.coroutines.Continuation p14)
    {
        Object v13_31;
        if (!(p14 instanceof com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$d)) {
            v13_31 = new com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$d(this, p14);
        } else {
            v13_31 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$d) p14);
            com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript v0_19 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$d) p14).f;
            if ((v0_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$d) p14).f = (v0_19 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$d v3 = v13_31;
        int v1_0;
        Object v12_5;
        Object v12_1;
        com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript v0_10;
        com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript v0_24;
        com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript v0_3;
        Object v13_4 = v3.d;
        Object v14_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_4);
                v3.a = this;
                v3.b = p12;
                v3.f = 1;
                if (this.h(v3) != v14_1) {
                    v0_24 = this;
                    Object v13_35 = com.yunke.helper.script.Script.a.n();
                    int v1_11 = new StringBuilder();
                    v1_11.append("群@回复实体---");
                    v1_11.append(p12);
                    com.yunke.util.j.a(v13_35, v1_11.toString());
                    v3.a = v0_24;
                    v3.b = p12;
                    v3.f = 2;
                    v13_4 = v0_24.f(v3);
                    if (v13_4 != v14_1) {
                        if (!((Boolean) v13_4).booleanValue()) {
                            v3.a = v0_24;
                            v3.b = p12;
                            v3.f = 3;
                            v13_4 = v0_24.g(v3);
                            if (v13_4 != v14_1) {
                                v1_0 = v0_24;
                                Object v13_5 = ((com.yunke.repository.db.table.AppInstanceModel) v13_4);
                                com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript v0_1 = kotlinx.coroutines.Dispatchers.getMain();
                                int v2_1 = new com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$e(v13_5, 0);
                                v3.a = v1_0;
                                v3.b = p12;
                                v3.c = v13_5;
                                v3.f = 4;
                                if (kotlinx.coroutines.BuildersKt.withContext(v0_1, v2_1, v3) != v14_1) {
                                    v0_3 = p12;
                                    v12_1 = v13_5;
                                    v3.a = v1_0;
                                    v3.b = v0_3;
                                    v3.c = v12_1;
                                    v3.f = 5;
                                    v13_4 = v1_0.f(v3);
                                    if (v13_4 != v14_1) {
                                        if (!((Boolean) v13_4).booleanValue()) {
                                            v3.a = v1_0;
                                            v3.b = v0_3;
                                            v3.c = v12_1;
                                            v3.f = 6;
                                            v13_4 = v1_0.f(v3);
                                            if (v13_4 != v14_1) {
                                                Object v13_10 = v0_3;
                                                com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript v10_1 = v1_0;
                                                if (!((Boolean) v13_4).booleanValue()) {
                                                    int v1_1;
                                                    if (v12_1 == null) {
                                                        v1_1 = 0;
                                                    } else {
                                                        v1_1 = v12_1.getIndex();
                                                    }
                                                    v3.a = v10_1;
                                                    v3.b = v13_10;
                                                    v3.c = 0;
                                                    v3.f = 7;
                                                    Object v12_4 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v1_1, 0, v3, 2, 0);
                                                    if (v12_4 != v14_1) {
                                                        v13_4 = v12_4;
                                                        v12_5 = v13_10;
                                                        v0_10 = v10_1;
                                                        if (((Boolean) v13_4).booleanValue()) {
                                                            v3.a = v0_10;
                                                            v3.b = v12_5;
                                                            v3.f = 8;
                                                            v13_4 = v0_10.f(v3);
                                                            if (v13_4 != v14_1) {
                                                                if (!((Boolean) v13_4).booleanValue()) {
                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                                    int v1_3 = com.yunke.helper.UiApp.mContext;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "mContext");
                                                                    com.yunke.helper.script.util.WechatScriptUtil.a.R(v1_3, "", v12_5.getRoomId());
                                                                    v3.a = v12_5;
                                                                    v3.b = 0;
                                                                    v3.f = 9;
                                                                    if (v0_10.i(3000, v3) != v14_1) {
                                                                        Object v13_25 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1).P(2000);
                                                                        if (v13_25 == null) {
                                                                        } else {
                                                                            Object v12_6 = v12_5.getContentReply();
                                                                            v3.a = 0;
                                                                            v3.f = 10;
                                                                            if (v13_25.N0(v12_6, v3) != v14_1) {
                                                                                v3.f = 11;
                                                                                if (com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript.a.i(1500, v3) != v14_1) {
                                                                                    com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript v0_16 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1).P(1000);
                                                                                    if (v0_16 == null) {
                                                                                    } else {
                                                                                        v3.f = 12;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v0_16, 0, 0, v3, 3, 0) != v14_1) {
                                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送完成");
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                        } else {
                                                                                            return v14_1;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v14_1;
                                                                                }
                                                                            } else {
                                                                                return v14_1;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v14_1;
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                return v14_1;
                                                            }
                                                        } else {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        return v14_1;
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                return v14_1;
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v14_1;
                                    }
                                } else {
                                    return v14_1;
                                }
                            } else {
                                return v14_1;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v14_1;
                    }
                } else {
                    return v14_1;
                }
            case 1:
                p12 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.b);
                v0_24 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 2:
                p12 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.b);
                v0_24 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 3:
                p12 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.b);
                v0_24 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 4:
                v12_1 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_3 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.b);
                v1_0 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 5:
                v12_1 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_3 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.b);
                v1_0 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 6:
                v12_1 = ((com.yunke.repository.db.table.AppInstanceModel) v3.c);
                v0_3 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.b);
                v1_0 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 7:
                v12_5 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.b);
                v0_10 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 8:
                v12_5 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.b);
                v0_10 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 9:
                v12_5 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v13_4);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送完成");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送完成");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    static synthetic Object m(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript p0, com.yunke.repository.db.table.WechatRoomMsgModel p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.l(p1, p2, p3);
    }

    public final Object j(com.yunke.repository.db.table.WechatRoomMsgModel p8, com.yunke.repository.db.table.AppInstanceModel p9, kotlin.coroutines.Continuation p10)
    {
        android.app.Application v0_2;
        if (!(p10 instanceof com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$c)) {
            v0_2 = new com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$c(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$c) p10);
            String v1_2 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$c) p10).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$c) p10).f = (v1_2 - -2147483648);
            }
        }
        String v8_2;
        IllegalStateException v9_4;
        IllegalStateException v9_1;
        com.yunke.repository.db.dao.WechatRoomMsgDao v10_1 = v0_2.d;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.f;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            if (p8 != null) {
                v0_2.a = this;
                v0_2.b = p8;
                v0_2.f = 1;
                v10_1 = this.l(p8, p9, v0_2);
                if (v10_1 != v1_1) {
                    v9_1 = this;
                    com.yunke.repository.db.dao.WechatRoomMsgDao v10_3 = ((Boolean) v10_1).booleanValue();
                    v0_2.a = p8;
                    v0_2.b = 0;
                    v0_2.c = v10_3;
                    v0_2.f = 2;
                    IllegalStateException v9_3 = v9_1.f(v0_2);
                    if (v9_3 != v1_1) {
                        v9_4 = p8;
                        v8_2 = v10_3;
                        v10_1 = v9_3;
                    } else {
                        return v1_1;
                    }
                }
            } else {
                return "失败";
            }
        } else {
            if (v2_0 == 1) {
                p8 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v0_2.b);
                v9_1 = ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v8_2 = v0_2.c;
                    v9_4 = ((com.yunke.repository.db.table.WechatRoomMsgModel) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if (!((Boolean) v10_1).booleanValue()) {
            if (v8_2 != null) {
                v9_4.setSend(1);
                android.app.Application v0_3 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "mContext");
                com.yunke.repository.db.AppDB.Companion.get(v0_3).getWechatRoomMsgDao().insertAppInstanceModel(v9_4);
            }
            if (v8_2 == null) {
                return "失败";
            } else {
                return "";
            }
        } else {
            return "失败";
        }
    }
}
