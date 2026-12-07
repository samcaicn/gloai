package com.yunke.helper.newScript.wechat;
public final class WechatGroupInformationChangeScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int l = 8;
    private final com.yunke.common.net.entity.TaskEntity e;
    private final com.yunke.repository.db.table.AppInstanceModel f;
    private final String g;
    private int h;
    private int i;
    private int j;
    private final java.util.List k;

    static WechatGroupInformationChangeScript()
    {
        return;
    }

    public WechatGroupInformationChangeScript(com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskEntity");
        this.e = p2;
        this.f = p3;
        this.g = "微信群信息变更任务";
        this.k = new java.util.ArrayList();
        return;
    }

    public synthetic WechatGroupInformationChangeScript(com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    static synthetic Object A0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, String p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 3;
        }
        return p0.z0(p1, p2, p3);
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.j0(p1, p2);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.k0(p1, p2);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.m0(p1, p2);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.n0(p1, p2);
    }

    public static final synthetic com.yunke.common.net.entity.TaskEntity V(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0)
    {
        return p0.e;
    }

    public static final synthetic Object W(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    public static final synthetic void Y(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, String p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.r0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.s0(p1, p2);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.jvm.functions.Function1 p2, kotlin.coroutines.Continuation p3)
    {
        return p0.t0(p1, p2, p3);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.u0(p1, p2, p3);
    }

    public static final synthetic Object d0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.w0(p1, p2);
    }

    public static final synthetic Object e0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x0(p1, p2);
    }

    public static final synthetic Object f0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.y0(p1, p2);
    }

    public static final synthetic Object g0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.z0(p1, p2, p3);
    }

    private final Object h0(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$a)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$a(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$a) p18);
            Object v3_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$a) p18).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$a) p18).f = (v3_2 - -2147483648);
            }
        }
        int v12_1;
        int v4_2;
        int v13_0;
        int v4_3;
        int v4_0;
        int v12_0;
        Object v1_2 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.f;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_2);
            v2_1.f = 1;
            if (this.l0(v2_1) != v3_1) {
                v4_2 = 0;
                v12_0 = 2;
                if (v4_2 >= v12_0) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    Object v1_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                    v2_1.a = v12_0;
                    v2_1.b = v4_2;
                    v2_1.f = 2;
                    v1_2 = v1_10.l0(1500, v2_1);
                    if (v1_2 != v3_1) {
                        Object v1_11;
                        if (v1_2 == null) {
                            v1_11 = 0;
                        } else {
                            v1_11 = 1;
                        }
                        int v13_4 = com.yunke.rpa.api.By.a.A("信息");
                        v2_1.a = v12_0;
                        v2_1.b = v4_2;
                        v2_1.c = v1_11;
                        v2_1.f = 3;
                        int v13_5 = v13_4.l0(1000, v2_1);
                        if (v13_5 != v3_1) {
                            v4_3 = v1_11;
                            v1_2 = v13_5;
                            v13_0 = v12_0;
                            v12_1 = v4_2;
                            Object v1_12;
                            if (v1_2 == null) {
                                v1_12 = 0;
                            } else {
                                v1_12 = 1;
                            }
                            if ((v4_3 != 0) || (v1_12 != null)) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                com.yunke.rpa.api.By.a.f();
                                v2_1.a = v13_0;
                                v2_1.b = v12_1;
                                v2_1.f = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                    v4_0 = v12_1;
                                    v12_0 = v13_0;
                                    v4_2 = (v4_0 + 1);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v1_2);
            } else {
                if (v4_1 == 2) {
                    v4_2 = v2_1.b;
                    v12_0 = v2_1.a;
                    kotlin.ResultKt.throwOnFailure(v1_2);
                } else {
                    if (v4_1 == 3) {
                        v4_3 = v2_1.c;
                        v12_1 = v2_1.b;
                        v13_0 = v2_1.a;
                        kotlin.ResultKt.throwOnFailure(v1_2);
                    } else {
                        if (v4_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_0 = v2_1.b;
                            v12_0 = v2_1.a;
                            kotlin.ResultKt.throwOnFailure(v1_2);
                        }
                    }
                }
            }
        }
        return v3_1;
    }

    private final Object i0(kotlin.coroutines.Continuation p5)
    {
        try {
            com.yunke.helper.script.util.WechatScriptUtil.a.h0();
        } catch (Object v0_4) {
            String v1 = this.v();
            Object v0_5 = v0_4.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("---backToHomeQuiet---");
            v2_1.append(v0_5);
            com.yunke.util.j.c(v1, v2_1.toString());
        }
        kotlin.Unit v5_1 = kotlinx.coroutines.DelayKt.delay(1000, p5);
        if (v5_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v5_1;
        }
    }

    private final Object j0(String p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.newScript.wechat.WechatGroupPicker.a.m(p2, p3);
    }

    private final Object k0(String p10, kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$b)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$b(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$b) p11);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$b) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$b) p11).d = (v1_2 - -2147483648);
            }
        }
        StringBuilder v11_2 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_2);
                StringBuilder v11_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(p10).w0(1);
                v0_2.a = p10;
                v0_2.d = 1;
                v11_2 = v11_6.l0(3000, v0_2);
                if (v11_2 != v1_1) {
                    StringBuilder v11_7 = ((com.yunke.rpa.uni.UiObject) v11_2);
                    if (v11_7 == null) {
                        StringBuilder v11_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p10).w0(1);
                        v0_2.a = p10;
                        v0_2.d = 4;
                        v11_2 = v11_11.l0(2000, v0_2);
                        if (v11_2 != v1_1) {
                            StringBuilder v11_12 = ((com.yunke.rpa.uni.UiObject) v11_2);
                            if (v11_12 == null) {
                                StringBuilder v11_14 = new StringBuilder();
                                v11_14.append("未找到");
                                v11_14.append(p10);
                                v11_14.append("按钮");
                                return v11_14.toString();
                            } else {
                                v0_2.a = 0;
                                v0_2.d = 5;
                                if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v11_12, v0_2) != v1_1) {
                                    v0_2.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                                        return 0;
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        v0_2.a = 0;
                        v0_2.d = 2;
                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v11_7, v0_2) != v1_1) {
                            v0_2.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                            } else {
                                return v1_1;
                            }
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p10 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 4:
                p10 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    private final Object l0(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$h)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$h(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$h) p14);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$h) p14).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$h) p14).d = (v1_2 - -2147483648);
            }
        }
        long v2_3;
        kotlin.Unit v14_10;
        long v7_3;
        String v10;
        long v2_7;
        kotlin.Unit v14_5 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_1 = v0_3.d;
        if (v2_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_5);
            v2_3 = kotlin.collections.CollectionsKt.listOf(new String[] {"我知道了", "确定", "取消"})).iterator();
            if (!v2_3.hasNext()) {
                v14_10 = 0;
                if (v14_10 != null) {
                    v7_3 = v14_10;
                    v10 = v0_3;
                    if (v7_3 == 0) {
                        if (v7_3 == 0) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            v10.a = 0;
                            v10.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v10) == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        v10.a = v7_3;
                        v10.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v7_3, 0, 0, v10, 3, 0) != v1_1) {
                            v2_7 = v7_3;
                            v0_3 = v10;
                            v10 = v0_3;
                            v7_3 = v2_7;
                        }
                    }
                } else {
                    long v2_6 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "ID_POP_WINDOW_OK_BUTTON");
                    kotlin.Unit v14_17 = com.yunke.rpa.api.By.a.X(v2_6);
                    v0_3.a = 0;
                    v0_3.d = 2;
                    v14_5 = v14_17.l0(800, v0_3);
                    if (v14_5 != v1_1) {
                        v14_10 = ((com.yunke.rpa.uni.UiObject) v14_5);
                    }
                }
            } else {
                kotlin.Unit v14_15 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(((String) v2_3.next())).w0(1);
                v0_3.a = v2_3;
                v0_3.d = 1;
                v14_5 = v14_15.l0(300, v0_3);
                if (v14_5 == v1_1) {
                    return v1_1;
                } else {
                    v14_10 = ((com.yunke.rpa.uni.UiObject) v14_5);
                    if (v14_10 == null) {
                    }
                }
            }
        } else {
            if (v2_1 == 1) {
                v2_3 = ((java.util.Iterator) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_5);
            } else {
                if (v2_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_5);
                } else {
                    if (v2_1 == 3) {
                        v2_7 = ((com.yunke.rpa.uni.UiObject) v0_3.a);
                        kotlin.ResultKt.throwOnFailure(v14_5);
                    } else {
                        if (v2_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v14_5);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object m0(com.yunke.common.net.entity.GroupSettingEntity p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v0_8;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$i)) {
            v0_8 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$i(this, p13);
        } else {
            v0_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$i) p13);
            String v1_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$i) p13).f;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$i) p13).f = (v1_8 - -2147483648);
            }
        }
        int v3_8;
        Object v13_33;
        String v1_6;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v0_1;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v12_6;
        String v2_11;
        String v2_21;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v0_3;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v12_26;
        Object v13_1 = v0_8.d;
        String v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_0 = "成功";
        String v4_0 = "";
        int v7 = 1;
        switch (v0_8.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                Object v13_34 = p12.getOperateType();
                if (v13_34 == 1) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将修改群公告，请勿操作屏幕");
                    v0_8.a = this;
                    v0_8.b = p12;
                    v0_8.f = 1;
                    Object v13_38 = this.j0("群公告", v0_8);
                    if (v13_38 != v1_4) {
                        v2_21 = v13_38;
                        v13_33 = p12;
                        v12_26 = this;
                        if (v2_21 == null) {
                            Object v13_39 = v13_33.getAnnouncement();
                            if (v13_39 != null) {
                                v4_0 = v13_39;
                            }
                            v0_8.a = v12_26;
                            v0_8.b = 0;
                            v0_8.f = 4;
                            v13_1 = v12_26.x0(v4_0, v0_8);
                            if (v13_1 != v1_4) {
                                Object v13_41 = ((String) v13_1);
                                com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v0_12 = v12_26.v();
                                if (v13_41 != null) {
                                    v3_0 = v13_41;
                                }
                                String v1_2 = new StringBuilder();
                                v1_2.append("---群信息变更：设置群公告结果=");
                                v1_2.append(v3_0);
                                com.yunke.util.j.c(v0_12, v1_2.toString());
                                if (v13_41 != null) {
                                    v7 = 2;
                                }
                                v12_26.i = v7;
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            } else {
                                return v1_4;
                            }
                        } else {
                            com.yunke.util.j.c(v12_26.v(), "---群信息变更：未找到[群公告]入口---");
                            v0_8.a = v12_26;
                            v0_8.b = 0;
                            v0_8.f = 2;
                            if (v12_26.t0(v13_33, com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$j.a, v0_8) != v1_4) {
                                v0_8.a = 0;
                                v0_8.f = 3;
                                if (v12_26.i0(v0_8) != v1_4) {
                                } else {
                                    return v1_4;
                                }
                            } else {
                                return v1_4;
                            }
                        }
                    } else {
                        return v1_4;
                    }
                } else {
                    if (v13_34 == 2) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将修改群聊名称，请勿操作屏幕");
                        Object v13_6 = p12.getNewNickname();
                        if (v13_6 != null) {
                            v4_0 = v13_6;
                        }
                        v0_8.a = this;
                        v0_8.b = p12;
                        v0_8.f = 5;
                        v13_1 = this.y0(v4_0, v0_8);
                        if (v13_1 != v1_4) {
                            v0_1 = this;
                            Object v13_8 = ((String) v13_1);
                            String v1_5 = v0_1.v();
                            if (v13_8 != null) {
                                v3_0 = v13_8;
                            }
                            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v12_4 = p12.getNewNickname();
                            String v2_6 = new StringBuilder();
                            v2_6.append("---群信息变更：设置群名结果=");
                            v2_6.append(v3_0);
                            v2_6.append(" newName=");
                            v2_6.append(v12_4);
                            com.yunke.util.j.c(v1_5, v2_6.toString());
                            if (v13_8 != null) {
                                v7 = 2;
                            }
                            v0_1.h = v7;
                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                        } else {
                            return v1_4;
                        }
                    } else {
                        if (v13_34 == 3) {
                            String v2_8;
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将转让群主，请勿操作屏幕");
                            Object v13_11 = p12.getMembers();
                            if (v13_11 == null) {
                                v2_8 = 0;
                            } else {
                                Object v13_12 = v13_11.iterator();
                                while (v13_12.hasNext()) {
                                    int v3_7;
                                    String v2_10 = v13_12.next();
                                    int v3_5 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_10).getNickname();
                                    if ((v3_5 != 0) && (v3_5.length() != 0)) {
                                        v3_7 = 0;
                                    } else {
                                        v3_7 = 1;
                                    }
                                    if (v3_7 == 0) {
                                    }
                                    v2_8 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_10);
                                }
                                v2_10 = 0;
                            }
                            if (v2_8 != null) {
                                v0_8.a = this;
                                v0_8.b = p12;
                                v0_8.c = v2_8;
                                v0_8.f = 6;
                                v13_1 = this.j0("群管理", v0_8);
                                if (v13_1 != v1_4) {
                                    v3_8 = v2_8;
                                    v2_11 = p12;
                                    v12_6 = this;
                                    if (v13_1 == null) {
                                        Object v13_15 = v12_6.v();
                                        String v2_12 = v3_8.getNickname();
                                        String v4_3 = new StringBuilder();
                                        v4_3.append("---转让群主开始：目标=");
                                        v4_3.append(v2_12);
                                        v4_3.append("---");
                                        com.yunke.util.j.c(v13_15, v4_3.toString());
                                        Object v13_16 = v3_8.getNickname();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_16, "member.nickname");
                                        String v2_15 = v3_8.getType();
                                        v0_8.a = v12_6;
                                        v0_8.b = v3_8;
                                        v0_8.c = v12_6;
                                        v0_8.f = 9;
                                        v13_1 = v12_6.z0(v13_16, v2_15, v0_8);
                                        if (v13_1 != v1_4) {
                                            v0_3 = v12_6;
                                            v1_6 = v3_8;
                                            v12_6.j = ((Number) v13_1).intValue();
                                            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v12_8 = v0_3.v();
                                            Object v13_19 = v0_3.j;
                                            String v2_16 = v1_6.getNickname();
                                            int v3_10 = new StringBuilder();
                                            v3_10.append("---转让群主结果=");
                                            v3_10.append(v13_19);
                                            v3_10.append("(1成功2失败) 目标=");
                                            v3_10.append(v2_16);
                                            v3_10.append("---");
                                            com.yunke.util.j.c(v12_8, v3_10.toString());
                                            if (v0_3.j <= 0) {
                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                            } else {
                                                com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v12_10 = v0_3.k;
                                                Object v13_23 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                v13_23.setOperateObjectType(2);
                                                v13_23.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_6.getId()));
                                                v13_23.setSetOwnerStatus(v13_23.getTransferOwnerStatus());
                                                v12_10.add(v13_23);
                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                            }
                                        } else {
                                            return v1_4;
                                        }
                                    } else {
                                        com.yunke.util.j.c(v12_6.v(), "---转让群主失败：未找到[群管理]入口---");
                                        v0_8.a = v12_6;
                                        v0_8.b = 0;
                                        v0_8.c = 0;
                                        v0_8.f = 7;
                                        if (v12_6.t0(v2_11, com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$k.a, v0_8) != v1_4) {
                                            v0_8.a = 0;
                                            v0_8.f = 8;
                                            if (v12_6.i0(v0_8) != v1_4) {
                                                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未找到群管理入口");
                                            } else {
                                                return v1_4;
                                            }
                                        } else {
                                            return v1_4;
                                        }
                                    }
                                } else {
                                    return v1_4;
                                }
                            } else {
                                this.x("未配置转让群主的目标成员");
                                com.yunke.util.j.c(this.v(), "---转让群主失败：未配置目标成员---");
                                this.j = 2;
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            }
                        } else {
                            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v12_16 = p12.getOperateType();
                            Object v13_31 = new StringBuilder();
                            v13_31.append("未支持的operateType=");
                            v13_31.append(v12_16);
                            this.x(v13_31.toString());
                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                        }
                    }
                }
            case 1:
                com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v12_29 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_8.b);
                String v2_20 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v13_33 = v12_29;
                v12_26 = v2_20;
                v2_21 = v13_1;
                break;
            case 2:
                v12_26 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v12_26 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                p12 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_8.b);
                v0_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v12_23 = ((com.yunke.common.net.entity.GroupFriendsEntity) v0_8.c);
                v2_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_8.b);
                int v3_14 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v3_8 = v12_23;
                v12_6 = v3_14;
                break;
            case 7:
                v12_6 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v13_1);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未找到群管理入口");
            case 9:
                v12_6 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_8.c);
                v1_6 = ((com.yunke.common.net.entity.GroupFriendsEntity) v0_8.b);
                v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未找到群公告入口");
    }

    private final Object n0(String p20, kotlin.coroutines.Continuation p21)
    {
        String v3_1;
        if (!(p21 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$l)) {
            v3_1 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$l(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$l) p21);
            String v4_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$l) p21).j;
            if ((v4_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$l) p21).j = (v4_11 - -2147483648);
            }
        }
        int v10_4;
        int v10_14;
        boolean v16_1;
        java.util.Iterator v5_9;
        boolean v16_2;
        String v4_6;
        boolean v0_12;
        int v14_0;
        String v3_9;
        String v11_1;
        int v2_2;
        String v1_7;
        int v2_3;
        java.util.Iterator v5_0;
        String v11_3;
        int v2_4;
        String v11_6;
        java.util.Iterator v5_5;
        int v13_1;
        String v1_1 = v3_1.h;
        String v4_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Iterator v5_1 = v3_1.j;
        StringBuilder v6_0 = "(文本=";
        if (v5_1 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            v10_14 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a;
            String v1_13 = v10_14.E(p20);
            v5_9 = v10_14.I(v1_13);
            v2_3 = v10_14.o(v1_13);
            String v1_23 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0(v5_9).w0(1);
            v3_1.a = this;
            v3_1.b = v10_14;
            v3_1.c = v5_9;
            v3_1.d = v2_3;
            v3_1.j = 1;
            v1_1 = v10_14.L(v1_23, 3000, v3_1);
            if (v1_1 != v4_4) {
                v11_1 = this;
                v1_7 = ((java.util.List) v1_1);
                String v12_10 = v1_7.iterator();
                while (v12_10.hasNext()) {
                    String v17_4;
                    int v13_9 = v12_10.next();
                    String v17_3 = ((com.yunke.rpa.uni.UiObject) v13_9).Q0();
                    if (v17_3 == null) {
                        v17_4 = "";
                    } else {
                        v17_4 = v17_3.toString();
                        if (v17_4 == null) {
                        }
                    }
                    boolean v0_20 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(v10_14.E(v17_4), v5_9)).toString();
                    String v17_0 = v3_1;
                    int v20_2 = v10_14;
                    int v18 = v11_1;
                    if (kotlin.text.StringsKt.startsWith$default(v0_20, "@", 0, 2, 0)) {
                        boolean v0_3 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(v0_20, "@")).toString();
                        int v10_0 = new char[2];
                        v10_0 = {8230, 46};
                        boolean v0_4 = kotlin.text.StringsKt.trimEnd(v0_3, v10_0);
                        if ((v0_4.length() == 0) || (kotlin.text.StringsKt.startsWith$default(v2_3, v0_4, 0, 2, 0))) {
                            int v13_0 = ((com.yunke.rpa.uni.UiObject) v13_9);
                            if (v13_0 == 0) {
                                boolean v0_7 = new StringBuilder();
                                v0_7.append("@");
                                v0_7.append(v2_3);
                                boolean v0_8 = v0_7.toString();
                                String v3_3 = new StringBuilder();
                                v3_3.append("＠");
                                v3_3.append(v2_3);
                                v13_1 = v20_2;
                                v14_0 = new java.util.ArrayList();
                                v10_4 = v5_9;
                                v3_1 = v17_0;
                                v5_0 = kotlin.collections.CollectionsKt.listOf(new String[] {v0_8, v3_3.toString()})).iterator();
                                v0_12 = v18;
                                if (!v5_0.hasNext()) {
                                    v16_2 = v6_0;
                                    java.util.Iterator v5_4 = ((java.util.List) v14_0);
                                    StringBuilder v6_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v10_4).w0(1);
                                    v3_1.a = v0_12;
                                    v3_1.b = v10_4;
                                    v3_1.c = v2_3;
                                    v3_1.d = v1_7;
                                    v3_1.e = v5_4;
                                    v11_6 = 0;
                                    v3_1.f = 0;
                                    v3_1.g = 0;
                                    v3_1.j = 3;
                                    String v3_8 = v13_1.L(v6_4, 3000, v3_1);
                                    if (v3_8 != v4_4) {
                                        v5_5 = v2_3;
                                        v2_4 = v5_4;
                                        v4_6 = v1_7;
                                        v1_1 = v3_8;
                                        v3_9 = v0_12;
                                    } else {
                                        return v4_4;
                                    }
                                } else {
                                    String v11_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(((String) v5_0.next())).w0(1);
                                    v3_1.a = v0_12;
                                    v3_1.b = v13_1;
                                    v3_1.c = v10_4;
                                    v3_1.d = v2_3;
                                    v3_1.e = v1_7;
                                    v3_1.f = v14_0;
                                    v3_1.g = v5_0;
                                    v3_1.j = 2;
                                    int v20_1 = v5_0;
                                    v16_1 = v6_0;
                                    java.util.Iterator v5_7 = v13_1.L(v11_10, 2000, v3_1);
                                    if (v5_7 != v4_4) {
                                        v11_3 = v2_3;
                                        v2_2 = v1_7;
                                        v1_1 = v5_7;
                                        v5_0 = v20_1;
                                        while(true) {
                                            kotlin.collections.CollectionsKt.addAll(v14_0, ((java.util.List) v1_1));
                                            v1_7 = v2_2;
                                            v2_3 = v11_3;
                                            v6_0 = v16_1;
                                        }
                                    }
                                }
                            } else {
                                boolean v0_13 = v18.v();
                                String v3_7 = v1_7.size();
                                String v4_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_7, 10));
                                String v1_2 = v1_7.iterator();
                                while (v1_2.hasNext()) {
                                    v4_2.add(((com.yunke.rpa.uni.UiObject) v1_2.next()).Q0());
                                }
                                String v1_3 = kotlin.collections.CollectionsKt.take(v4_2, 5);
                                String v4_3 = v13_0.l();
                                int v10_10 = new StringBuilder();
                                v10_10.append("---转让群主：企业好友整体比对 name=");
                                v10_10.append(v5_9);
                                v10_10.append(" company=");
                                v10_10.append(v2_3);
                                v10_10.append(" 前缀行=");
                                v10_10.append(v3_7);
                                v10_10.append("(文本=");
                                v10_10.append(v1_3);
                                v10_10.append(") 结果=合并形态命中bounds=");
                                v10_10.append(v4_3);
                                com.yunke.util.j.c(v0_13, v10_10.toString());
                                return v13_0;
                            }
                            boolean v0_14 = ((Iterable) v1_1).iterator();
                            while (v0_14.hasNext()) {
                                String v1_14 = v0_14.next();
                                StringBuilder v6_7 = ((com.yunke.rpa.uni.UiObject) v1_14).l();
                                if ((v2_4 == 0) || (!v2_4.isEmpty())) {
                                    String v12_8 = v2_4.iterator();
                                    while (v12_8.hasNext()) {
                                        int v13_6 = ((com.yunke.rpa.uni.UiObject) v12_8.next()).l();
                                        if ((v13_6.left >= v6_7.right) && ((v13_6.top < v6_7.bottom) && (v13_6.bottom > v6_7.top))) {
                                            v11_6 = v1_14;
                                        }
                                    }
                                }
                            }
                            String v11_11 = ((com.yunke.rpa.uni.UiObject) v11_6);
                            boolean v0_15 = v3_9.v();
                            String v1_15 = v4_6.size();
                            String v3_13 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_6, 10));
                            String v4_8 = v4_6.iterator();
                            while (v4_8.hasNext()) {
                                v3_13.add(((com.yunke.rpa.uni.UiObject) v4_8.next()).Q0());
                            }
                            String v4_10;
                            String v3_14 = kotlin.collections.CollectionsKt.take(v3_13, 5);
                            int v2_7 = v2_4.size();
                            if (v11_11 != null) {
                                String v4_9 = v11_11.l();
                                StringBuilder v6_13 = new StringBuilder();
                                v6_13.append("两节点形态命中bounds=");
                                v6_13.append(v4_9);
                                v4_10 = v6_13.toString();
                            } else {
                                v4_10 = "未命中";
                            }
                            StringBuilder v6_15 = new StringBuilder();
                            v6_15.append("---转让群主：企业好友整体比对 name=");
                            v6_15.append(v10_4);
                            v6_15.append(" company=");
                            v6_15.append(v5_5);
                            v6_15.append(" 前缀行=");
                            v6_15.append(v1_15);
                            v6_15.append(v16_2);
                            v6_15.append(v3_14);
                            v6_15.append(") 公司节点=");
                            v6_15.append(v2_7);
                            v6_15.append(" 结果=");
                            v6_15.append(v4_10);
                            com.yunke.util.j.c(v0_15, v6_15.toString());
                            return v11_11;
                        }
                    }
                    v10_14 = v20_2;
                    v3_1 = v17_0;
                    v11_1 = v18;
                }
                v17_0 = v3_1;
                v20_2 = v10_14;
                v18 = v11_1;
                v13_9 = 0;
            }
        } else {
            if (v5_1 == 1) {
                v2_3 = ((String) v3_1.d);
                v5_9 = ((String) v3_1.c);
                v10_14 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v3_1.b);
                v11_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v5_1 == 2) {
                    v5_0 = ((java.util.Iterator) v3_1.g);
                    v14_0 = ((java.util.Collection) v3_1.f);
                    v2_2 = ((java.util.List) v3_1.e);
                    v11_3 = ((String) v3_1.d);
                    String v12_1 = ((String) v3_1.c);
                    v13_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v3_1.b);
                    int v10_16 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                    v16_1 = "(文本=";
                    v0_12 = v10_16;
                    v10_4 = v12_1;
                } else {
                    if (v5_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_4 = ((java.util.List) v3_1.e);
                        v4_6 = ((java.util.List) v3_1.d);
                        v5_5 = ((String) v3_1.c);
                        v10_4 = ((String) v3_1.b);
                        v3_9 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v3_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_1);
                        v16_2 = "(文本=";
                        v11_6 = 0;
                    }
                }
            }
        }
    }

    private final Object o0(kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.core.StepResult$Success v5_5 = this.e.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "taskEntity.taskKey");
        if (v5_5.length() != 0) {
            com.yunke.helper.newScript.core.StepResult$Success v5_1 = this.e.getGroups();
            if ((v5_1 != null) && (!v5_1.isEmpty())) {
                int v1_1;
                com.yunke.helper.newScript.core.StepResult$Success v5_4 = this.e.getTaskKey();
                int v0_2 = this.e.getGroups().size();
                int v1_0 = this.f;
                if (v1_0 == 0) {
                    v1_1 = 0;
                } else {
                    v1_1 = v1_0.getName();
                }
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("任务配置解析完成: taskKey=");
                v2_1.append(v5_4);
                v2_1.append(", 群数=");
                v2_1.append(v0_2);
                v2_1.append(", model=");
                v2_1.append(v1_1);
                this.x(v2_1.toString());
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("群列表数据为空");
            }
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("taskKey为空");
        }
    }

    private final Object p0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$m)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$m(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$m) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$m) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$m) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$n v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.helper.newScript.core.StepResult$Success v7_2 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$n v2_2 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$n(0);
            v0_2.c = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v7_2, v2_2, v0_2) != v1_1) {
                if (com.yunke.helper.script.util.WechatScriptUtil.a.h0()) {
                    v0_2.c = 2;
                    if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.b(v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final void q0(com.yunke.rpa.uni.UiObject p6, String p7)
    {
        int v0_2;
        int v0_0 = p6.Q0();
        if (v0_0 == 0) {
            v0_2 = "";
        } else {
            v0_2 = v0_0.toString();
            if (v0_2 == 0) {
            }
        }
        int v1_1 = this.v();
        String v2_0 = v0_2.length();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---群公告moto输入：当前文本=");
        v3_1.append(v0_2);
        v3_1.append(" size=");
        v3_1.append(v2_0);
        v3_1.append(" 即输=");
        v3_1.append(p7);
        com.yunke.util.j.c(v1_1, v3_1.toString());
        if (v0_2.length() != 0) {
            p6.c0(v0_2.length(), p7);
            return;
        } else {
            p6.i0(p7);
            return;
        }
    }

    private final Object r0(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$o)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$o(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$o) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$o) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$o) p5).c = (v1_2 - -2147483648);
            }
        }
        String v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            String v5_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
            v0_2.c = 1;
            v5_1 = v5_4.l0(1000, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        String v5_7 = ((com.yunke.rpa.uni.UiObject) v5_1);
        if (v5_7 != null) {
            String v5_8 = v5_7.Q0();
            if (v5_8 != null) {
                String v5_9 = v5_8.toString();
                if (v5_9 != null) {
                    return v5_9;
                }
            }
        }
        return "";
    }

    private final Object s0(com.yunke.common.net.entity.GroupSettingEntity p9, kotlin.coroutines.Continuation p10)
    {
        Object v0_3;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$p)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$p(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$p) p10);
            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v1_3 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$p) p10).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$p) p10).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v9_2;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$p v4 = v0_3;
        int v10_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v4.a = this;
            v4.d = 1;
            if (com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript.v0(this, p9, 0, v4, 2, 0) != v0_1) {
                v9_2 = this;
                v4.a = 0;
                v4.d = 2;
                if (v9_2.i0(v4) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                v9_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object t0(com.yunke.common.net.entity.GroupSettingEntity p7, kotlin.jvm.functions.Function1 p8, kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$q)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$q(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$q) p9);
            StringBuilder v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$q) p9).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$q) p9).f = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v8_2;
        String v9_1 = v0_2.d;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            String v9_3 = new com.yunke.common.net.request.GroupOperateLogsBody();
            v9_3.setOperateObjectType(1);
            v9_3.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(p7.getId()));
            p8.invoke(v9_3);
            v8_2 = kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.request.GroupOperateLogsBody[] {v9_3}));
            try {
                String v2_4 = new com.yunke.common.net.request.TaskCompleteBody();
                v2_4.setTaskKey(this.e.getTaskKey());
                v2_4.setDoStatus(2);
                v2_4.setUserId(com.yunke.login.l0.C().userId);
                v2_4.setGroupOperateLogs(v8_2);
                v0_2.a = this;
                v0_2.b = p7;
                v0_2.c = v8_2;
                v0_2.f = 1;
            } catch (String v9_6) {
                String v0_3 = this;
                String v0_5 = v0_3.v();
                String v9_7 = v9_6.getMessage();
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("---reportEntryFailLog上报异常---");
                v1_4.append(v9_7);
                com.yunke.util.j.c(v0_5, v1_4.toString());
            }
            if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.a(v2_4, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v7_7 = ((java.util.List) v0_2.c);
                kotlin.Unit v8_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_2.b);
                v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_2.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    v8_2 = v7_7;
                    p7 = v8_5;
                } catch (String v9_6) {
                    String v5_1 = v8_2;
                    v8_2 = p7;
                    p7 = v5_1;
                }
            }
        }
        String v9_10 = com.yunke.helper.script.Script.a.n();
        String v7_8 = p7.getNickname();
        kotlin.Unit v8_6 = com.yunke.util.GsonUtils.a.d(v8_2);
        String v0_9 = new StringBuilder();
        v0_9.append("---群信息变更入口失败上报---group=");
        v0_9.append(v7_8);
        v0_9.append(" logs=");
        v0_9.append(v8_6);
        com.yunke.util.j.c(v9_10, v0_9.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object u0(com.yunke.common.net.entity.GroupSettingEntity p6, int p7, kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$r)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$r(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$r) p8);
            StringBuilder v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$r) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$r) p8).e = (v1_2 - -2147483648);
            }
        }
        int v7_7;
        String v8_1 = v0_2.c;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            String v8_2 = this.k;
            String v2_2 = new com.yunke.common.net.request.GroupOperateLogsBody();
            v2_2.setOperateObjectType(1);
            v2_2.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(p6.getId()));
            v2_2.setCreateGroupStatus(p7);
            v2_2.setUpdateAnnouncementStatus(this.i);
            v2_2.setTransferOwnerStatus(this.j);
            v2_2.setUpdateGroupNameStatus(this.h);
            v2_2.setForbidRenameStatus(0);
            v8_2.add(v2_2);
            try {
                String v8_4 = new com.yunke.common.net.request.TaskCompleteBody();
                v8_4.setTaskKey(this.e.getTaskKey());
                v8_4.setDoStatus(2);
                v8_4.setUserId(com.yunke.login.l0.C().userId);
                v8_4.setGroupOperateLogs(this.k);
                v0_2.a = this;
                v0_2.b = p6;
                v0_2.e = 1;
            } catch (String v8_5) {
                v7_7 = this;
                String v0_3 = v7_7.v();
                String v8_6 = v8_5.getMessage();
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("---reportGroupLog上报异常---");
                v1_4.append(v8_6);
                com.yunke.util.j.c(v0_3, v1_4.toString());
            }
            if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.a(v8_4, v0_2) != v1_1) {
                v7_7 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p6 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_2.b);
                v7_7 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v0_2.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                } catch (String v8_5) {
                }
            }
        }
        v7_7.k.clear();
        String v8_10 = com.yunke.helper.script.Script.a.n();
        kotlin.Unit v6_9 = p6.getNickname();
        String v0_5 = v7_7.h;
        StringBuilder v1_5 = v7_7.i;
        int v7_10 = v7_7.j;
        String v2_12 = new StringBuilder();
        v2_12.append("---群信息变更上报---group=");
        v2_12.append(v6_9);
        v2_12.append(" name=");
        v2_12.append(v0_5);
        v2_12.append(" announcement=");
        v2_12.append(v1_5);
        v2_12.append(" owner=");
        v2_12.append(v7_10);
        com.yunke.util.j.c(v8_10, v2_12.toString());
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object v0(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.u0(p1, p2, p3);
    }

    private final Object w0(com.yunke.common.net.entity.GroupSettingEntity p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$s)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$s(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$s) p11);
            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v1_5 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$s) p11).e;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$s) p11).e = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$FailedSkip v10_1;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v1_6;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$s v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$FailedSkip v11_3 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v1_1 = v4.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_3);
            this.h = 0;
            this.i = 0;
            this.j = 0;
            com.yunke.helper.newScript.core.StepResult$FailedSkip v11_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v1_2 = p10.getNickname();
            int v3_1 = new StringBuilder();
            v3_1.append("准备搜索群聊：");
            v3_1.append(v1_2);
            v11_6.f(v3_1.toString());
            int v2_1 = p10.getNickname();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "group.nickname");
            v4.a = this;
            v4.b = p10;
            v4.e = 1;
            v11_3 = com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.d(com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a, v2_1, 0, v4, 2, 0);
            if (v11_3 != v0_1) {
                v1_6 = this;
                com.yunke.helper.newScript.core.StepResult$FailedSkip v11_8 = ((kotlin.Pair) v11_3);
                if (v11_8 == null) {
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                } else {
                    int v2_5 = ((Number) v11_8.component1()).intValue();
                    com.yunke.helper.newScript.core.StepResult$FailedSkip v11_10 = ((String) v11_8.component2());
                    v4.a = v1_6;
                    v4.b = v11_10;
                    v4.e = 2;
                    if (v1_6.u0(p10, v2_5, v4) != v0_1) {
                        v10_1 = v11_10;
                        v4.a = v10_1;
                        v4.b = 0;
                        v4.e = 3;
                        if (v1_6.i0(v4) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.common.net.entity.GroupSettingEntity) v4.b);
                v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
            } else {
                if (v1_1 == 2) {
                    v10_1 = ((String) v4.b);
                    v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_3);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v10_1 = ((String) v4.a);
                        kotlin.ResultKt.throwOnFailure(v11_3);
                    }
                }
            }
        }
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v10_1);
    }

    private final Object x0(String p20, kotlin.coroutines.Continuation p21)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v2_1;
        if (!(p21 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$t)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$t(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$t) p21);
            Object v3_66 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$t) p21).f;
            if ((v3_66 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$t) p21).f = (v3_66 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$t v6 = v2_1;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_42;
        Object v3_61;
        Object v12_6;
        long v7_0;
        Object v4_1;
        Object v3_7;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_44;
        long v14_0;
        Object v3_45;
        Object v9_1;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_46;
        Object v3_46;
        Object v4_4;
        long v14_1;
        Object v3_10;
        Object v3_29;
        long v14_3;
        Object v4_8;
        int v8_1;
        Object v3_33;
        int v1_1;
        Object v4_29;
        Object v3_53;
        Object v4_11;
        Object v3_0;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_0;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_17;
        Object v3_36;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_1;
        int v1_3;
        Object v3_55;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_2;
        Object v12_1;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_3;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_39;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_4;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_5;
        Object v3_41;
        int v1_2 = v6.d;
        com.yunke.helper.utils.WindowConsoleLogUtils v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                if (p20.length() != 0) {
                    v6.a = this;
                    v1_3 = p20;
                    v6.b = p20;
                    v6.f = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                        v8_1 = this;
                        Object v3_24 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("只有群主及管理员可以编辑").w0(1);
                        v6.a = v8_1;
                        v6.b = v1_3;
                        v6.f = 2;
                        Object v3_25 = v3_24.l0(1500, v6);
                        if (v3_25 != v2_2) {
                            v3_7 = v1_3;
                            v1_2 = v3_25;
                            v4_8 = v8_1;
                            if (v1_2 == 0) {
                                com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("编辑").w0(1);
                                v6.a = v4_8;
                                v6.b = v3_7;
                                v6.f = 4;
                                v7_0 = 2000;
                                v5_5 = v5_9.l0(2000, v6);
                                if (v5_5 != v2_2) {
                                    com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_10 = ((com.yunke.rpa.uni.UiObject) v5_5);
                                    if (v5_10 == null) {
                                        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v16 = v4_8;
                                        v1_1 = "android.widget.EditText";
                                        v14_1 = v7_0;
                                        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_16 = com.yunke.rpa.api.By.a.q(v1_1).w0(1);
                                        v6.a = v4_8;
                                        v6.b = v3_7;
                                        v6.f = 7;
                                        v5_4 = v5_16.l0(4000, v6);
                                        if (v5_4 != v2_2) {
                                            v5_17 = ((com.yunke.rpa.uni.UiObject) v5_4);
                                            if (v5_17 != null) {
                                                Object v12_2 = v3_7;
                                                Object v3_35 = v4_8;
                                                if (v5_17 != null) {
                                                    v6.a = v3_35;
                                                    v6.b = v12_2;
                                                    v6.f = 13;
                                                    v14_0 = 0;
                                                    if (com.yunke.rpa.uni.UiObject.B(v5_17, 0, 0, v6, 3, 0) != v2_2) {
                                                        v3_0 = v12_2;
                                                        v4_4 = v3_35;
                                                        v6.a = v4_4;
                                                        v6.b = v3_0;
                                                        v6.f = 14;
                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                                                            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_34 = com.yunke.rpa.api.By.a.q(v1_1).w0(1);
                                                            v6.a = v4_4;
                                                            v6.b = v3_0;
                                                            v6.f = 15;
                                                            v5_1 = v5_34.l0(4000, v6);
                                                            if (v5_1 != v2_2) {
                                                                com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_35 = ((com.yunke.rpa.uni.UiObject) v5_1);
                                                                if (v5_35 != null) {
                                                                    v4_1 = v4_4.q0(v5_35, v3_0);
                                                                    v6.a = v4_1;
                                                                    v6.b = v3_0;
                                                                    v6.f = 17;
                                                                    if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                                                                        v6.a = v4_1;
                                                                        v6.b = v3_0;
                                                                        v6.f = 18;
                                                                        v5_0 = v4_1.r0(v6);
                                                                        if (v5_0 != v2_2) {
                                                                            v5_39 = ((String) v5_0);
                                                                            Object v12_5 = v4_1.v();
                                                                            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v15_2 = new StringBuilder();
                                                                            v15_2.append("---群公告输入回读第1轮 now=");
                                                                            v15_2.append(v5_39);
                                                                            v15_2.append(" 目标=");
                                                                            v15_2.append(v3_0);
                                                                            com.yunke.util.j.c(v12_5, v15_2.toString());
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v5_39, v3_0)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(v5_39, v3_0)) {
                                                                                    v6.a = v4_1;
                                                                                    v6.b = 0;
                                                                                    v6.f = 25;
                                                                                    v3_55 = v4_1.k0("完成", v6);
                                                                                    if (v3_55 != v2_2) {
                                                                                        Object v3_56 = ((String) v3_55);
                                                                                        if (v3_56 == null) {
                                                                                            Object v3_60 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发布").w0(1);
                                                                                            v6.a = v4_1;
                                                                                            v6.f = 27;
                                                                                            v3_53 = v3_60.l0(2000, v6);
                                                                                            if (v3_53 != v2_2) {
                                                                                                v3_61 = ((com.yunke.rpa.uni.UiObject) v3_53);
                                                                                                if (v3_61 != null) {
                                                                                                    if (v3_61 != null) {
                                                                                                        v6.a = 0;
                                                                                                        v6.f = 34;
                                                                                                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v3_61, v6) != v2_2) {
                                                                                                            v6.f = 35;
                                                                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                                                                Object v3_73 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                                                                                                                v6.f = 36;
                                                                                                                if (v3_73.l0(5000, v6) != v2_2) {
                                                                                                                    v6.f = 37;
                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群公告设置完成");
                                                                                                                        return 0;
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
                                                                                                    } else {
                                                                                                        Object v3_81 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("取消").w0(1);
                                                                                                        v6.a = v4_1;
                                                                                                        v6.f = 29;
                                                                                                        v3_41 = v3_81.l0(1000, v6);
                                                                                                        if (v3_41 != v2_2) {
                                                                                                            v9_1 = v4_1;
                                                                                                            Object v3_82 = ((com.yunke.rpa.uni.UiObject) v3_41);
                                                                                                            if (v3_82 == null) {
                                                                                                                Object v4_34 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_CANCEL_BUTTON;
                                                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_34, "ID_POP_WINDOW_CANCEL_BUTTON");
                                                                                                                Object v3_84 = com.yunke.rpa.api.By.a.X(v4_34);
                                                                                                                v6.a = v9_1;
                                                                                                                v6.f = 31;
                                                                                                                v3_33 = v3_84.l0(1000, v6);
                                                                                                                if (v3_33 != v2_2) {
                                                                                                                    Object v3_86 = ((com.yunke.rpa.uni.UiObject) v3_33);
                                                                                                                    if (v3_86 == null) {
                                                                                                                        v3_36 = v9_1;
                                                                                                                        v6.a = 0;
                                                                                                                        v6.f = 33;
                                                                                                                        if (v3_36.h0(v6) != v2_2) {
                                                                                                                            return "未找到公告发布确认弹窗";
                                                                                                                        } else {
                                                                                                                            return v2_2;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v6.a = v9_1;
                                                                                                                        v6.f = 32;
                                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_86, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                        } else {
                                                                                                                            return v2_2;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v2_2;
                                                                                                                }
                                                                                                            } else {
                                                                                                                v6.a = v9_1;
                                                                                                                v6.f = 30;
                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_82, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                } else {
                                                                                                                    return v2_2;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v2_2;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_49 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON;
                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_49, "ID_POP_WINDOW_OK_BUTTON");
                                                                                                    Object v3_63 = com.yunke.rpa.api.By.a.X(v5_49);
                                                                                                    v6.a = v4_1;
                                                                                                    v6.f = 28;
                                                                                                    v3_46 = v3_63.l0(2000, v6);
                                                                                                    if (v3_46 != v2_2) {
                                                                                                        v3_61 = ((com.yunke.rpa.uni.UiObject) v3_46);
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            v6.a = v3_56;
                                                                                            v6.f = 26;
                                                                                            if (v4_1.h0(v6) != v2_2) {
                                                                                                return v3_56;
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群公告内容输入失败（回读与目标不一致）");
                                                                                    v6.a = 0;
                                                                                    v6.b = 0;
                                                                                    v6.f = 24;
                                                                                    if (v4_1.h0(v6) != v2_2) {
                                                                                        return "群公告内容输入失败";
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                int v1_9 = com.yunke.rpa.api.By.a.q(v1_1).w0(1);
                                                                                v6.a = v4_1;
                                                                                v6.b = v3_0;
                                                                                v6.f = 19;
                                                                                v1_2 = v1_9.l0(4000, v6);
                                                                                if (v1_2 != v2_2) {
                                                                                    v12_6 = v3_0;
                                                                                    com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v15_3 = v4_1;
                                                                                    v3_45 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                    if (v3_45 == null) {
                                                                                        v14_3 = 3000;
                                                                                        v5_42 = v15_3;
                                                                                        v6.a = v5_42;
                                                                                        v6.b = v12_6;
                                                                                        v6.c = 0;
                                                                                        v6.f = 22;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(v14_3, v6) != v2_2) {
                                                                                            v4_1 = v5_42;
                                                                                            v3_0 = v12_6;
                                                                                            v6.a = v4_1;
                                                                                            v6.b = v3_0;
                                                                                            v6.f = 23;
                                                                                            v5_46 = v4_1.r0(v6);
                                                                                            if (v5_46 != v2_2) {
                                                                                                v5_39 = ((String) v5_46);
                                                                                                long v7_32 = v4_1.v();
                                                                                                int v8_10 = new StringBuilder();
                                                                                                v8_10.append("---群公告输入回读第2轮 now=");
                                                                                                v8_10.append(v5_39);
                                                                                                v8_10.append(" 目标=");
                                                                                                v8_10.append(v3_0);
                                                                                                com.yunke.util.j.c(v7_32, v8_10.toString());
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        v6.a = v15_3;
                                                                                        v6.b = v12_6;
                                                                                        v6.c = v3_45;
                                                                                        v6.f = 20;
                                                                                        v14_3 = 3000;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_45, 0, 0, v6, 3, 0) != v2_2) {
                                                                                            v4_29 = v12_6;
                                                                                            v5_44 = v15_3;
                                                                                            v6.a = v5_44;
                                                                                            v6.b = v4_29;
                                                                                            v6.c = v3_45;
                                                                                            v6.f = 21;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(v14_3, v6) != v2_2) {
                                                                                                v5_42 = v5_44.q0(v3_45, v4_29);
                                                                                                v12_6 = v4_29;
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
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    v6.a = v14_0;
                                                                    v6.b = v14_0;
                                                                    v6.f = 16;
                                                                    if (v4_4.h0(v6) != v2_2) {
                                                                        return "群公告内容输入失败";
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
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群公告输入框仍未找到");
                                                    v6.a = 0;
                                                    v6.b = 0;
                                                    v6.f = 12;
                                                    if (v3_35.h0(v6) != v2_2) {
                                                        return "未找到群公告输入框";
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到群公告输入框，再尝试点击编辑兜底");
                                                com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_23 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("编辑").w0(1);
                                                v6.a = v4_8;
                                                v6.b = v3_7;
                                                v6.f = 8;
                                                v5_3 = v5_23.l0(v14_1, v6);
                                                if (v5_3 != v2_2) {
                                                    v12_1 = v3_7;
                                                    v3_29 = v4_8;
                                                    com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_24 = ((com.yunke.rpa.uni.UiObject) v5_3);
                                                    if (v5_24 == null) {
                                                        v6.a = v3_29;
                                                        v6.b = v12_1;
                                                        v6.f = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(v14_1, v6) != v2_2) {
                                                            v4_8 = v3_29;
                                                            v3_7 = v12_1;
                                                            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v5_28 = com.yunke.rpa.api.By.a.q(v1_1).w0(1);
                                                            v6.a = v4_8;
                                                            v6.b = v3_7;
                                                            v6.f = 11;
                                                            v5_2 = v5_28.l0(4000, v6);
                                                            if (v5_2 != v2_2) {
                                                                v5_17 = ((com.yunke.rpa.uni.UiObject) v5_2);
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        v6.a = v3_29;
                                                        v6.b = v12_1;
                                                        v6.f = 9;
                                                        if (com.yunke.rpa.uni.UiObject.B(v5_24, 0, 0, v6, 3, 0) != v2_2) {
                                                            v3_10 = v12_1;
                                                            v4_11 = v3_29;
                                                            v12_1 = v3_10;
                                                            v3_29 = v4_11;
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群公告当前为展示态，点击编辑进入编辑页");
                                        v6.a = v4_8;
                                        v6.b = v3_7;
                                        v6.f = 5;
                                        v1_1 = "android.widget.EditText";
                                        v14_1 = 2000;
                                        if (com.yunke.rpa.uni.UiObject.B(v5_10, 0, 0, v6, 3, 0) != v2_2) {
                                            v6.a = v4_8;
                                            v6.b = v3_7;
                                            v6.f = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(v14_1, v6) != v2_2) {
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
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前账号无群公告编辑权限（非群主/管理员）");
                                v6.a = 0;
                                v6.b = 0;
                                v6.f = 3;
                                if (v4_8.h0(v6) != v2_2) {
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
                    return "群公告内容为空";
                }
            case 1:
                Object v3_19 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_3 = v3_19;
                break;
            case 2:
                v3_7 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v3_7 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v5_5 = v1_2;
                v7_0 = 2000;
                break;
            case 5:
                v3_7 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.EditText";
                v14_1 = 2000;
                break;
            case 6:
                v3_7 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.EditText";
                v14_1 = 2000;
                break;
            case 7:
                v3_7 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v5_4 = v1_2;
                v1_1 = "android.widget.EditText";
                v14_1 = 2000;
                break;
            case 8:
                v3_7 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v5_3 = v1_2;
                v1_1 = "android.widget.EditText";
                v14_1 = 2000;
                break;
            case 9:
                v3_10 = ((String) v6.b);
                v4_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.EditText";
                v14_1 = 2000;
                break;
            case 10:
                v3_7 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.EditText";
                break;
            case 11:
                v3_7 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v5_2 = v1_2;
                v1_1 = "android.widget.EditText";
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return "未找到群公告输入框";
            case 13:
                v3_0 = ((String) v6.b);
                v4_4 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.EditText";
                v14_0 = 0;
                break;
            case 14:
                v3_0 = ((String) v6.b);
                v4_4 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.EditText";
                v14_0 = 0;
                break;
            case 15:
                v3_0 = ((String) v6.b);
                v4_4 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v5_1 = v1_2;
                v1_1 = "android.widget.EditText";
                v14_0 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return "群公告内容输入失败";
            case 17:
                v3_0 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.EditText";
                long v14 = 0;
                break;
            case 18:
                v3_0 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v5_0 = v1_2;
                v1_1 = "android.widget.EditText";
                v14 = 0;
                break;
            case 19:
                v3_0 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 20:
                v3_45 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v4_29 = ((String) v6.b);
                v5_44 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_3 = 3000;
                break;
            case 21:
                v3_45 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v4_29 = ((String) v6.b);
                v5_44 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_3 = 3000;
                break;
            case 22:
                v3_0 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 23:
                v3_0 = ((String) v6.b);
                v4_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v5_46 = v1_2;
                break;
            case 24:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return "群公告内容输入失败";
            case 25:
                Object v3_72 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_1 = v3_72;
                v3_55 = v1_2;
                break;
            case 26:
                com.yunke.helper.utils.WindowConsoleLogUtils v2_6 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                return v2_6;
            case 27:
                Object v3_50 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_1 = v3_50;
                v3_53 = v1_2;
                break;
            case 28:
                Object v3_43 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_1 = v3_43;
                v3_46 = v1_2;
                break;
            case 29:
                Object v3_40 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_1 = v3_40;
                v3_41 = v1_2;
                break;
            case 30:
            case 32:
                v3_36 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 31:
                Object v3_30 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_1 = v3_30;
                v3_33 = v1_2;
                break;
            case 33:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return "未找到公告发布确认弹窗";
            case 34:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 35:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 36:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 37:
                kotlin.ResultKt.throwOnFailure(v1_2);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群公告设置完成");
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "只有群主及管理员可以编辑群公告";
    }

    private final Object y0(String p20, kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$u)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$u(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$u) p21);
            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v3_17 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$u) p21).e;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$u) p21).e = (v3_17 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$u v6 = v2_1;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v8_1;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v8_6;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v3_23;
        Object v0_1;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v3_6;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v3_2;
        Object v1_43;
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v3_8;
        Object v1_5 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                if (p20.length() != 0) {
                    v6.a = this;
                    v1_43 = p20;
                    v6.b = p20;
                    v6.e = 1;
                    v3_23 = this.j0("群聊名称", v6);
                    if (v3_23 != v2_2) {
                        v8_6 = this;
                        if (v3_23 == null) {
                            v6.a = v8_6;
                            v6.b = v1_43;
                            v6.e = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                v3_2 = v1_43;
                                Object v1_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("修改群聊名称").w0(1);
                                v6.a = v8_6;
                                v6.b = v3_2;
                                v6.e = 3;
                                v1_5 = v1_4.l0(5000, v6);
                                if (v1_5 != v2_2) {
                                    if (v1_5 != null) {
                                        Object v1_8 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                        v6.a = v8_6;
                                        v6.b = v3_2;
                                        v6.e = 5;
                                        v1_5 = v1_8.l0(5000, v6);
                                        if (v1_5 != v2_2) {
                                            int v10_4 = v3_2;
                                            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v11 = v8_6;
                                            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v3_5 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                            if (v3_5 != null) {
                                                v6.a = v11;
                                                v6.b = v10_4;
                                                v6.e = 7;
                                                v0_1 = 0;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 3, 0) != v2_2) {
                                                    v3_6 = v10_4;
                                                    v8_1 = v11;
                                                    v6.a = v8_1;
                                                    v6.b = v3_6;
                                                    v6.e = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                        Object v1_16 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                        v6.a = v8_1;
                                                        v6.b = v3_6;
                                                        v6.e = 9;
                                                        v1_5 = v1_16.l0(4000, v6);
                                                        if (v1_5 != v2_2) {
                                                            Object v1_17 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                            if (v1_17 != null) {
                                                                if (v1_17.H0(v3_6)) {
                                                                    v6.a = v8_1;
                                                                    v6.b = v0_1;
                                                                    v6.e = 12;
                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                        v3_8 = v8_1;
                                                                        v6.a = v3_8;
                                                                        v6.e = 13;
                                                                        v1_5 = v3_8.k0("完成", v6);
                                                                        if (v1_5 != v2_2) {
                                                                            Object v1_23 = ((String) v1_5);
                                                                            if (v1_23 == null) {
                                                                                Object v1_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                                                                                v6.a = v0_1;
                                                                                v6.e = 15;
                                                                                if (v1_27.l0(5000, v6) != v2_2) {
                                                                                    v6.e = 16;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群聊名称设置完成");
                                                                                        return v0_1;
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                v6.a = v1_23;
                                                                                v6.e = 14;
                                                                                if (v3_8.h0(v6) != v2_2) {
                                                                                    return v1_23;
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
                                                                    v6.a = v0_1;
                                                                    v6.b = v0_1;
                                                                    v6.e = 11;
                                                                    if (v8_1.h0(v6) != v2_2) {
                                                                        return "群名输入失败";
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                v6.a = v0_1;
                                                                v6.b = v0_1;
                                                                v6.e = 10;
                                                                if (v8_1.h0(v6) != v2_2) {
                                                                    return "群名输入失败";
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
                                                v6.a = 0;
                                                v6.b = 0;
                                                v6.e = 6;
                                                if (v11.h0(v6) != v2_2) {
                                                    return "未找到群名输入框";
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        v6.a = 0;
                                        v6.b = 0;
                                        v6.e = 4;
                                        if (v8_6.h0(v6) != v2_2) {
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
                            return "未找到群聊名称入口";
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return "新群名为空";
                }
            case 1:
                com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript v3_22 = ((String) v6.b);
                v8_6 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v3_23 = v1_5;
                v1_43 = v3_22;
                break;
            case 2:
                v3_2 = ((String) v6.b);
                v8_6 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                v3_2 = ((String) v6.b);
                v8_6 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
                v3_2 = ((String) v6.b);
                v8_6 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "未找到群名输入框";
            case 7:
                v3_6 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 8:
                v3_6 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 9:
                v3_6 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "群名输入失败";
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "群名输入失败";
            case 12:
                v3_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 13:
                v3_8 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 14:
                String v2_7 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                return v2_7;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群聊名称设置完成");
                return v0_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "未进入修改群聊名称页";
    }

    private final Object z0(String p21, int p22, kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$v)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$v(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$v) p23);
            int v3_26 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$v) p23).g;
            if ((v3_26 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$v) p23).g = (v3_26 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$v v6 = v2_1;
        com.yunke.rpa.uni.UiObject v1_1;
        StringBuilder v9_1;
        StringBuilder v9_2;
        int v3_18;
        com.yunke.rpa.uni.UiObject v1_3;
        int v3_0;
        String v4_13;
        int v3_20;
        String v10_1;
        int v3_2;
        com.yunke.rpa.uni.UiObject v1_25;
        com.yunke.helper.utils.WindowConsoleLogUtils v7_0;
        int v3_4;
        String v4_16;
        com.yunke.helper.utils.WindowConsoleLogUtils v7_1;
        com.yunke.rpa.uni.UiObject v1_8;
        com.yunke.helper.utils.WindowConsoleLogUtils v7_20;
        com.yunke.helper.utils.WindowConsoleLogUtils v7_2;
        int v3_6;
        String v4_1;
        StringBuilder v9_12;
        com.yunke.rpa.uni.UiObject v5_1;
        int v3_11;
        String v4_5;
        String v18_0;
        String v4_7;
        com.yunke.rpa.uni.UiObject v5_5;
        com.yunke.rpa.uni.UiObject v1_2 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6.a = this;
                v1_3 = p21;
                v6.b = p21;
                v3_6 = p22;
                v6.d = p22;
                v6.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                    v9_2 = this;
                    String v10_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群主管理权转让").w0(1);
                    v6.a = v9_2;
                    v6.b = v1_3;
                    v6.d = v3_6;
                    v6.g = 2;
                    String v10_10 = v10_9.l0(5000, v6);
                    if (v10_10 != v2_2) {
                        v10_1 = v1_3;
                        v1_2 = v10_10;
                        v9_1 = v3_6;
                        v3_4 = v9_2;
                        com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        if (v1_4 != null) {
                            v6.a = v3_4;
                            v6.b = v10_1;
                            v6.d = v9_1;
                            v6.g = 4;
                            v18_0 = 2;
                            v1_1 = "android.widget.TextView";
                            if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v6, 3, 0) != v2_2) {
                                v3_2 = v9_1;
                                v4_7 = v3_4;
                                v6.a = v4_7;
                                v6.b = v10_1;
                                v6.d = v3_2;
                                v6.g = 5;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                    v5_5 = v4_7;
                                    v4_5 = v10_1;
                                    com.yunke.helper.utils.WindowConsoleLogUtils v7_9 = com.yunke.rpa.api.By.a.q(v1_1).n0("选择新群主").w0(1);
                                    v6.a = v5_5;
                                    v6.b = v4_5;
                                    v6.d = v3_2;
                                    v6.g = 6;
                                    v7_2 = v7_9.l0(5000, v6);
                                    if (v7_2 != v2_2) {
                                        if (v7_2 != null) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils v7_12 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                            v6.a = v5_5;
                                            v6.b = v4_5;
                                            v6.d = v3_2;
                                            v6.g = 8;
                                            v7_1 = v7_12.l0(3000, v6);
                                            if (v7_1 != v2_2) {
                                                StringBuilder v9_5 = v3_2;
                                                String v10_11 = v4_5;
                                                int v3_10 = v5_5;
                                                com.yunke.helper.utils.WindowConsoleLogUtils v7_13 = ((com.yunke.rpa.uni.UiObject) v7_1);
                                                if (v7_13 != null) {
                                                    v6.a = v3_10;
                                                    v6.b = v10_11;
                                                    v6.d = v9_5;
                                                    v6.g = 10;
                                                    if (com.yunke.rpa.uni.UiObject.B(v7_13, 0, 0, v6, 3, 0) != v2_2) {
                                                        v3_0 = v9_5;
                                                        v4_1 = v10_11;
                                                        v5_1 = v3_10;
                                                        v6.a = v5_1;
                                                        v6.b = v4_1;
                                                        v6.d = v3_0;
                                                        v6.g = 11;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils v7_19 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                            v6.a = v5_1;
                                                            v6.b = v4_1;
                                                            v6.d = v3_0;
                                                            v6.g = 12;
                                                            v7_0 = v7_19.l0(3000, v6);
                                                            if (v7_0 != v2_2) {
                                                                v7_20 = ((com.yunke.rpa.uni.UiObject) v7_0);
                                                                if (v7_20 != null) {
                                                                    int v3_15;
                                                                    String v8_11 = v5_1.v();
                                                                    StringBuilder v9_7 = v7_20.Q0();
                                                                    String v10_13 = new StringBuilder();
                                                                    v10_13.append("---转让群主：输入前搜索框当前文本=");
                                                                    v10_13.append(v9_7);
                                                                    v10_13.append(" 目标=");
                                                                    v10_13.append(v4_1);
                                                                    v10_13.append(" type=");
                                                                    v10_13.append(v3_0);
                                                                    com.yunke.util.j.c(v8_11, v10_13.toString());
                                                                    if (v3_0 != 5) {
                                                                        v3_15 = 0;
                                                                    } else {
                                                                        v3_15 = 1;
                                                                    }
                                                                    String v8_13;
                                                                    if (v3_15 == 0) {
                                                                        v8_13 = v4_1;
                                                                    } else {
                                                                        String v8_14 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a;
                                                                        v8_13 = v8_14.I(v8_14.E(v4_1));
                                                                    }
                                                                    if (v7_20.I0(v8_13)) {
                                                                        v6.a = v5_1;
                                                                        v6.b = v4_1;
                                                                        v6.c = v7_20;
                                                                        v6.d = v3_15;
                                                                        v6.g = 15;
                                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                                                                            v4_13 = v3_15;
                                                                            v3_18 = v4_1;
                                                                            StringBuilder v9_11;
                                                                            String v8_18 = v5_1.v();
                                                                            com.yunke.helper.utils.WindowConsoleLogUtils v7_21 = v7_20.Q0();
                                                                            if (v4_13 == null) {
                                                                                v9_11 = 0;
                                                                            } else {
                                                                                v9_11 = 1;
                                                                            }
                                                                            String v10_16 = new StringBuilder();
                                                                            v10_16.append("---转让群主：输入后搜索框文本=");
                                                                            v10_16.append(v7_21);
                                                                            v10_16.append(" 目标=");
                                                                            v10_16.append(v3_18);
                                                                            v10_16.append(" 企业=");
                                                                            v10_16.append(v9_11);
                                                                            com.yunke.util.j.c(v8_18, v10_16.toString());
                                                                            if (v4_13 == null) {
                                                                                com.yunke.rpa.uni.UiObject v1_7 = com.yunke.rpa.api.By.a.q(v1_1).n0(v3_18).w0(1);
                                                                                v6.a = v5_1;
                                                                                v6.b = v3_18;
                                                                                v6.c = 0;
                                                                                v6.g = 17;
                                                                                v1_2 = v1_7.l0(2000, v6);
                                                                                if (v1_2 != v2_2) {
                                                                                    v4_16 = v5_1;
                                                                                    v1_8 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                    if (v1_8 != null) {
                                                                                        if (v1_8 != null) {
                                                                                            v6.a = v4_16;
                                                                                            v6.b = 0;
                                                                                            v6.g = 20;
                                                                                            if (v1_8.z(1, 1, v6) != v2_2) {
                                                                                                v3_11 = v4_16;
                                                                                                v6.a = v3_11;
                                                                                                v6.g = 21;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                                                    com.yunke.rpa.uni.UiObject v1_24 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("确定").w0(1);
                                                                                                    v6.a = v3_11;
                                                                                                    v6.g = 22;
                                                                                                    v1_2 = v1_24.l0(2000, v6);
                                                                                                    if (v1_2 != v2_2) {
                                                                                                        v1_25 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                        if (v1_25 != null) {
                                                                                                            if (v1_25 != null) {
                                                                                                                v6.a = v3_11;
                                                                                                                v6.g = 29;
                                                                                                                if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v1_25, v6) != v2_2) {
                                                                                                                    v6.a = v3_11;
                                                                                                                    v6.g = 30;
                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("转让群主完成");
                                                                                                                        v6.a = 0;
                                                                                                                        v6.g = 31;
                                                                                                                        if (v3_11.h0(v6) != v2_2) {
                                                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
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
                                                                                                                com.yunke.util.j.c(v3_11.v(), "---转让群主失败：未找到确认弹窗[确定]---");
                                                                                                                com.yunke.rpa.uni.UiObject v1_40 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("取消").w0(1);
                                                                                                                v6.a = v3_11;
                                                                                                                v6.g = 24;
                                                                                                                v1_2 = v1_40.l0(1000, v6);
                                                                                                                if (v1_2 != v2_2) {
                                                                                                                    v9_12 = v3_11;
                                                                                                                    int v3_28 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                                    if (v3_28 == 0) {
                                                                                                                        int v3_29 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_CANCEL_BUTTON;
                                                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_29, "ID_POP_WINDOW_CANCEL_BUTTON");
                                                                                                                        com.yunke.rpa.uni.UiObject v1_42 = com.yunke.rpa.api.By.a.X(v3_29);
                                                                                                                        v6.a = v9_12;
                                                                                                                        v6.g = 26;
                                                                                                                        v1_2 = v1_42.l0(1000, v6);
                                                                                                                        if (v1_2 != v2_2) {
                                                                                                                            int v3_33 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                                            if (v3_33 == 0) {
                                                                                                                                v3_20 = v9_12;
                                                                                                                                v6.a = 0;
                                                                                                                                v6.g = 28;
                                                                                                                                if (v3_20.h0(v6) != v2_2) {
                                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
                                                                                                                                } else {
                                                                                                                                    return v2_2;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                v6.a = v9_12;
                                                                                                                                v6.g = 27;
                                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_33, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                                } else {
                                                                                                                                    return v2_2;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return v2_2;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v6.a = v9_12;
                                                                                                                        v6.g = 25;
                                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_28, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                        } else {
                                                                                                                            return v2_2;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v2_2;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            String v4_19 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON;
                                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_19, "ID_POP_WINDOW_OK_BUTTON");
                                                                                                            com.yunke.rpa.uni.UiObject v1_27 = com.yunke.rpa.api.By.a.X(v4_19);
                                                                                                            v6.a = v3_11;
                                                                                                            v6.g = 23;
                                                                                                            v1_2 = v1_27.l0(2000, v6);
                                                                                                            if (v1_2 != v2_2) {
                                                                                                                v1_25 = ((com.yunke.rpa.uni.UiObject) v1_2);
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
                                                                                            com.yunke.rpa.uni.UiObject v1_50 = v4_16.v();
                                                                                            com.yunke.rpa.uni.UiObject v5_26 = new StringBuilder();
                                                                                            v5_26.append("---转让群主失败：搜索结果未命中目标=");
                                                                                            v5_26.append(v3_18);
                                                                                            v5_26.append("---");
                                                                                            com.yunke.util.j.c(v1_50, v5_26.toString());
                                                                                            v6.a = 0;
                                                                                            v6.b = 0;
                                                                                            v6.g = 19;
                                                                                            if (v4_16.h0(v6) != v2_2) {
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils v7_25 = com.yunke.helper.util.WechatUI.ID_TRANSFER_ROOM_OWNER_MEMBER_NAME;
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_25, "ID_TRANSFER_ROOM_OWNER_MEMBER_NAME");
                                                                                        com.yunke.rpa.uni.UiObject v5_13 = com.yunke.rpa.api.By.a.X(v7_25).w0(1);
                                                                                        v6.a = v4_16;
                                                                                        v6.b = v3_18;
                                                                                        v6.g = 18;
                                                                                        v1_2 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a.L(v5_13, 3000, v6);
                                                                                        if (v1_2 != v2_2) {
                                                                                            com.yunke.rpa.uni.UiObject v1_10 = ((java.util.List) v1_2);
                                                                                            if (!v1_10.isEmpty()) {
                                                                                                if (v1_10.size() != 1) {
                                                                                                    com.yunke.rpa.uni.UiObject v5_16 = v1_10.iterator();
                                                                                                    while (v5_16.hasNext()) {
                                                                                                        String v8_24;
                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils v7_28 = v5_16.next();
                                                                                                        String v8_23 = ((com.yunke.rpa.uni.UiObject) v7_28).Q0();
                                                                                                        if (v8_23 == null) {
                                                                                                            v8_24 = 0;
                                                                                                        } else {
                                                                                                            v8_24 = v8_23.toString();
                                                                                                        }
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v8_24, v3_18)) {
                                                                                                        }
                                                                                                        String v8_26;
                                                                                                        com.yunke.rpa.uni.UiObject v5_18 = ((com.yunke.rpa.uni.UiObject) v7_28);
                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils v7_30 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                                        com.yunke.rpa.uni.UiObject v1_11 = v1_10.size();
                                                                                                        if (v5_18 != null) {
                                                                                                            v8_26 = "命中";
                                                                                                        } else {
                                                                                                            v8_26 = "未命中";
                                                                                                        }
                                                                                                        StringBuilder v9_14 = new StringBuilder();
                                                                                                        v9_14.append("转让群主：多条结果(");
                                                                                                        v9_14.append(v1_11);
                                                                                                        v9_14.append(")，按名称匹配");
                                                                                                        v9_14.append(v8_26);
                                                                                                        v7_30.f(v9_14.toString());
                                                                                                        v1_8 = v5_18;
                                                                                                    }
                                                                                                    v7_28 = 0;
                                                                                                } else {
                                                                                                    v1_8 = ((com.yunke.rpa.uni.UiObject) v1_10.get(0));
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("转让群主：未搜到成员结果行");
                                                                                                v1_8 = 0;
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                v6.a = v5_1;
                                                                                v6.b = v3_18;
                                                                                v6.c = 0;
                                                                                v6.g = 16;
                                                                                v1_2 = v5_1.n0(v3_18, v6);
                                                                                if (v1_2 != v2_2) {
                                                                                    v4_16 = v5_1;
                                                                                    v1_8 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.c(v5_1.v(), "---转让群主失败：搜索框输入失败---");
                                                                        v6.a = 0;
                                                                        v6.b = 0;
                                                                        v6.g = 14;
                                                                        if (v5_1.h0(v6) != v2_2) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.util.j.c(v5_1.v(), "---转让群主失败：聚焦后重找搜索框落空---");
                                                                    v6.a = 0;
                                                                    v6.b = 0;
                                                                    v6.g = 13;
                                                                    if (v5_1.h0(v6) != v2_2) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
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
                                                    com.yunke.util.j.c(v3_10.v(), "---转让群主失败：未找到搜索框---");
                                                    v6.a = 0;
                                                    v6.b = 0;
                                                    v6.g = 9;
                                                    if (v3_10.h0(v6) != v2_2) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            com.yunke.util.j.c(v5_5.v(), "---转让群主失败：未进入[选择新群主]页---");
                                            v6.a = 0;
                                            v6.b = 0;
                                            v6.g = 7;
                                            if (v5_5.h0(v6) != v2_2) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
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
                            com.yunke.util.j.c(v3_4.v(), "---转让群主失败：群管理页未找到[群主管理权转让]---");
                            v6.a = 0;
                            v6.b = 0;
                            v6.g = 3;
                            if (v3_4.h0(v6) != v2_2) {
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
                v3_6 = v6.d;
                String v10_5 = ((String) v6.b);
                int v14_7 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_3 = v10_5;
                v9_2 = v14_7;
                break;
            case 2:
                int v3_3 = v6.d;
                v10_1 = ((String) v6.b);
                int v14_5 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_1 = v3_3;
                v3_4 = v14_5;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v3_2 = v6.d;
                v10_1 = ((String) v6.b);
                int v14_3 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.TextView";
                v18_0 = 2;
                v4_7 = v14_3;
                break;
            case 5:
                v3_2 = v6.d;
                v10_1 = ((String) v6.b);
                int v14_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.TextView";
                v18_0 = 2;
                v5_5 = v14_1;
                break;
            case 6:
                v3_2 = v6.d;
                v4_5 = ((String) v6.b);
                v5_5 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_2 = v1_2;
                v1_1 = "android.widget.TextView";
                v18_0 = 2;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
            case 8:
                v3_2 = v6.d;
                v4_5 = ((String) v6.b);
                v5_5 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_1 = v1_2;
                v1_1 = "android.widget.TextView";
                v18_0 = 2;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
            case 10:
                v3_0 = v6.d;
                v4_1 = ((String) v6.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.TextView";
                v18_0 = 2;
                break;
            case 11:
                v3_0 = v6.d;
                v4_1 = ((String) v6.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.TextView";
                v18_0 = 2;
                break;
            case 12:
                v3_0 = v6.d;
                v4_1 = ((String) v6.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_0 = v1_2;
                v1_1 = "android.widget.TextView";
                v18_0 = 2;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
            case 15:
                int v3_42 = v6.d;
                String v4_38 = ((com.yunke.rpa.uni.UiObject) v6.c);
                com.yunke.rpa.uni.UiObject v5_29 = ((String) v6.b);
                String v10_19 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = "android.widget.TextView";
                v18_0 = 2;
                v7_20 = v4_38;
                v4_13 = v3_42;
                v3_18 = v5_29;
                v5_1 = v10_19;
                break;
            case 16:
                v3_18 = ((String) v6.b);
                v4_16 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 17:
                v3_18 = ((String) v6.b);
                v4_16 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 18:
                v3_18 = ((String) v6.b);
                v4_16 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 19:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
            case 20:
                v3_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 21:
                v3_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 22:
                v3_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 23:
                v3_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 24:
                v3_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 25:
            case 27:
                v3_20 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                break;
            case 26:
                int v3_17 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_12 = v3_17;
                v18_0 = 2;
                break;
            case 28:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_0 = 2;
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v18_0);
            case 29:
                v3_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 30:
                v3_11 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 31:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        int v2_0 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$c(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动微信并导航到主页", new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$d(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v13_2 = new com.yunke.helper.newScript.core.ScriptStep$Loop("逐群执行群信息变更", new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$e(v1_1, this, 0), 0, new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$f(this, 0), 0, new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$g(this, 0), 0, 3, 0, 0, 852, 0);
        java.util.List v1_5 = new com.yunke.helper.newScript.core.ScriptStep[3];
        v1_5[0] = v2_0;
        v1_5[1] = v12_1;
        v1_5[2] = v13_2;
        return kotlin.collections.CollectionsKt.listOf(v1_5);
    }

    protected java.util.List t()
    {
        return kotlin.collections.CollectionsKt.listOf(com.yunke.helper.newScript.nodes.WechatNodes.a.e());
    }

    protected String v()
    {
        return this.g;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p3, kotlin.coroutines.Continuation p4)
    {
        String v0_1 = this.e.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "taskEntity.taskKey");
        com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.e(v0_1, (p3 instanceof com.yunke.helper.newScript.core.ScriptResult$Success));
        return kotlin.Unit.INSTANCE;
    }
}
