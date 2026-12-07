package com.yunke.helper.newScript.wechat;
public final class WechatGroupSettingsScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int l = 8;
    private final com.yunke.common.net.entity.TaskEntity e;
    private final com.yunke.repository.db.table.AppInstanceModel f;
    private final String g;
    private int h;
    private int i;
    private final java.util.Map j;
    private final java.util.List k;

    static WechatGroupSettingsScript()
    {
        return;
    }

    public WechatGroupSettingsScript(com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskEntity");
        this.e = p2;
        this.f = p3;
        this.g = "微信群设置任务";
        this.j = new java.util.LinkedHashMap();
        this.k = new java.util.ArrayList();
        return;
    }

    public synthetic WechatGroupSettingsScript(com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.d0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.e0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f0(p1, p2);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i0(p1, p2);
    }

    public static final synthetic java.util.Map U(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.common.net.entity.TaskEntity V(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0)
    {
        return p0.e;
    }

    public static final synthetic Object W(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    public static final synthetic void Y(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, String p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l0(p1, p2);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        return p0.m0(p1, p2, p3, p4);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o0(p1, p2);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, java.util.List p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.p0(p1, p2, p3);
    }

    private final Object d0(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$a)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$a(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$a) p18);
            Object v3_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$a) p18).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$a) p18).f = (v3_2 - -2147483648);
            }
        }
        int v13_0;
        int v4_3;
        int v4_0;
        int v12_0;
        int v12_1;
        int v4_2;
        Object v1_2 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.f;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_2);
            v2_1.f = 1;
            if (this.h0(v2_1) != v3_1) {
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

    private final Object e0(kotlin.coroutines.Continuation p5)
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

    private final Object f0(String p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.newScript.wechat.WechatGroupPicker.a.m(p2, p3);
    }

    private final Object g0(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$g)) {
            v0_4 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$g(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$g) p12);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$g) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$g) p12).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupPicker v2_2;
        Object v12_8 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_8);
                v0_4.a = this;
                v0_4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v0_4) != v1_1) {
                    v2_2 = this;
                    Object v12_22 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("解散该群聊").w0(1);
                    v0_4.a = v2_2;
                    v0_4.d = 2;
                    v12_8 = v12_22.l0(5000, v0_4);
                    if (v12_8 != v1_1) {
                        Object v12_23 = ((com.yunke.rpa.uni.UiObject) v12_8);
                        if (v12_23 != null) {
                            v0_4.a = v2_2;
                            v0_4.d = 4;
                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v12_23, v0_4) != v1_1) {
                                v0_4.a = v2_2;
                                v0_4.d = 5;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_4) != v1_1) {
                                    Object v12_30 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("解散").w0(1);
                                    v0_4.a = v2_2;
                                    v0_4.d = 6;
                                    v12_8 = v12_30.l0(3000, v0_4);
                                    if (v12_8 != v1_1) {
                                        Object v12_31 = ((com.yunke.rpa.uni.UiObject) v12_8);
                                        if (v12_31 != null) {
                                            v0_4.a = 0;
                                            v0_4.d = 8;
                                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v12_31, v0_4) != v1_1) {
                                                v0_4.d = 9;
                                                if (kotlinx.coroutines.DelayKt.delay(3000, v0_4) != v1_1) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("解散群聊完成");
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
                                                } else {
                                                    return v1_1;
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            com.yunke.util.j.c(v2_2.v(), "---解散失败：未找到确认弹窗[解散]按钮---");
                                            v0_4.a = 0;
                                            v0_4.d = 7;
                                            if (v2_2.d0(v0_4) != v1_1) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                            } else {
                                                return v1_1;
                                            }
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    return v1_1;
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            com.yunke.util.j.c(v2_2.v(), "---解散失败：群管理页未找到[解散该群聊]---");
                            v0_4.a = 0;
                            v0_4.d = 3;
                            if (v2_2.d0(v0_4) != v1_1) {
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    return v1_1;
                }
            case 1:
                v2_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 2:
                v2_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 4:
                v2_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 5:
                v2_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 6:
                v2_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_8);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
            case 8:
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v12_8);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("解散群聊完成");
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
    }

    private final Object h0(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$h)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$h(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$h) p9);
            long v1_5 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$h) p9).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$h) p9).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$h v4 = v0_3;
        Object v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            long v1_2 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "ID_POP_WINDOW_OK_BUTTON");
            Object v9_3 = com.yunke.rpa.api.By.a.X(v1_2);
            v4.c = 1;
            v9_1 = v9_3.l0(800, v4);
            if (v9_1 != v0_1) {
                long v1_4 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_4 != 0) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 3, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object i0(com.yunke.common.net.entity.GroupSettingEntity p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$i)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$i(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$i) p14);
            com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$i) p14).f;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$i) p14).f = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$i v5 = v0_3;
        Object v13_2;
        Object v13_1;
        Object v13_30;
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_1;
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_3;
        Object v13_11;
        Object v13_25;
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v2_0;
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v3_0;
        Object v13_19;
        Object v14_1 = v5.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_1);
                if (p13.getDisband() != 1) {
                    com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v3_9;
                    Object v14_21 = p13.getMembers();
                    if (v14_21 == null) {
                        v3_9 = 0;
                    } else {
                        v3_9 = new java.util.ArrayList();
                        Object v14_22 = v14_21.iterator();
                        while (v14_22.hasNext()) {
                            boolean v4_14 = v14_22.next();
                            int v6_7 = ((com.yunke.common.net.entity.GroupFriendsEntity) v4_14);
                            if (v6_7.getAction() == 3) {
                                int v6_8 = v6_7.getNickname();
                                if ((v6_8 != 0) && (v6_8.length() != 0)) {
                                    v3_9.add(v4_14);
                                }
                            }
                        }
                    }
                    Object v14_23;
                    if (v3_9 != null) {
                        v14_23 = v3_9;
                    } else {
                        v14_23 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    if (v14_23.isEmpty()) {
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置群管理员，请勿操作屏幕");
                        v5.a = this;
                        v5.b = p13;
                        v5.c = v14_23;
                        v5.f = 5;
                        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_11 = this.f0("群管理", v5);
                        if (v1_11 != v0_1) {
                            v3_0 = 1;
                            v2_0 = p13;
                            v13_1 = v14_23;
                            v14_1 = v1_11;
                            v1_1 = this;
                            if (v14_1 == null) {
                                Object v14_2 = v1_1.v();
                                boolean v4_1 = new java.util.ArrayList();
                                int v6_0 = v13_1.iterator();
                                while (v6_0.hasNext()) {
                                    String v7_11 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_0.next()).getNickname();
                                    if (v7_11 != null) {
                                        v4_1.add(v7_11);
                                    }
                                }
                                int v6_2 = new StringBuilder();
                                v6_2.append("---群设置：开始设置群管理员 ");
                                v6_2.append(v4_1);
                                com.yunke.util.j.c(v14_2, v6_2.toString());
                                v5.a = v1_1;
                                v5.b = v2_0;
                                v5.c = v1_1;
                                v5.f = 8;
                                v14_1 = v1_1.p0(v13_1, v3_0, v5);
                                if (v14_1 != v0_1) {
                                    v13_2 = v1_1;
                                    v13_2.i = ((Number) v14_1).intValue();
                                    Object v13_3 = v1_1.v();
                                    Object v14_6 = v1_1.i;
                                    boolean v4_3 = v1_1.j;
                                    int v6_4 = new java.util.ArrayList(v4_3.size());
                                    boolean v4_5 = v4_3.entrySet().iterator();
                                    while (v4_5.hasNext()) {
                                        String v7_6 = ((java.util.Map$Entry) v4_5.next());
                                        String v8_1 = v7_6.getKey();
                                        String v7_7 = v7_6.getValue();
                                        StringBuilder v9_2 = new StringBuilder();
                                        v9_2.append(v8_1);
                                        v9_2.append("=");
                                        v9_2.append(v7_7);
                                        v6_4.add(v9_2.toString());
                                    }
                                    boolean v4_7 = new StringBuilder();
                                    v4_7.append("---群设置：设置群管理员结果=");
                                    v4_7.append(v14_6);
                                    v4_7.append("(1成功2有失败) 逐人=");
                                    v4_7.append(v6_4);
                                    com.yunke.util.j.c(v13_3, v4_7.toString());
                                    if (!v1_1.j.isEmpty()) {
                                        Object v13_7 = v1_1.j.values();
                                        if ((v13_7 == null) || (!v13_7.isEmpty())) {
                                            Object v13_8 = v13_7.iterator();
                                            while (v13_8.hasNext()) {
                                                if (((Boolean) v13_8.next()).booleanValue()) {
                                                    v1_1.i = 0;
                                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                }
                                            }
                                        }
                                    }
                                    v5.a = v1_1;
                                    v5.b = 0;
                                    v5.c = 0;
                                    v5.f = 9;
                                    if (v1_1.m0(v2_0, 0, v3_0, v5) != v0_1) {
                                        v13_11 = v1_1;
                                        v5.a = 0;
                                        v5.f = 10;
                                        if (v13_11.e0(v5) != v0_1) {
                                            return new com.yunke.helper.newScript.core.StepResult$FailedSkip("设置群管理员整体失败");
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        return v0_1;
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                com.yunke.util.j.c(v1_1.v(), "---群设置：未找到[群管理]入口---");
                                v5.a = v1_1;
                                v5.b = 0;
                                v5.c = 0;
                                v5.f = 6;
                                if (com.yunke.helper.newScript.wechat.WechatGroupSettingsScript.n0(v1_1, v2_0, 3, 0, v5, 4, 0) != v0_1) {
                                    v13_19 = v1_1;
                                    v5.a = 0;
                                    v5.f = 7;
                                    if (v13_19.e0(v5) != v0_1) {
                                        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未找到群管理入口");
                                    } else {
                                        return v0_1;
                                    }
                                } else {
                                    return v0_1;
                                }
                            }
                        } else {
                            return v0_1;
                        }
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备解散群聊，请勿操作屏幕");
                    v5.a = this;
                    v5.b = p13;
                    v5.f = 1;
                    v14_1 = this.f0("群管理", v5);
                    if (v14_1 != v0_1) {
                        v1_3 = this;
                        if (v14_1 == null) {
                            v5.a = v1_3;
                            v5.b = 0;
                            v5.f = 4;
                            v14_1 = v1_3.g0(v5);
                            if (v14_1 != v0_1) {
                                v13_25 = v1_3;
                                v13_25.h = ((Number) v14_1).intValue();
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            } else {
                                return v0_1;
                            }
                        } else {
                            com.yunke.util.j.c(v1_3.v(), "---解散失败：未找到[群管理]入口---");
                            v5.a = v1_3;
                            v5.b = 0;
                            v5.f = 2;
                            if (com.yunke.helper.newScript.wechat.WechatGroupSettingsScript.n0(v1_3, p13, 3, 0, v5, 4, 0) != v0_1) {
                                v13_30 = v1_3;
                                v5.a = 0;
                                v5.f = 3;
                                if (v13_30.e0(v5) != v0_1) {
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return v0_1;
                            }
                        }
                    } else {
                        return v0_1;
                    }
                }
            case 1:
                p13 = ((com.yunke.common.net.entity.GroupSettingEntity) v5.b);
                v1_3 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 2:
                v13_30 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 4:
                v13_25 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 5:
                v13_1 = ((java.util.List) v5.c);
                com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v5.b);
                com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v3_7 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                v2_0 = v1_8;
                v1_1 = v3_7;
                v3_0 = 1;
                break;
            case 6:
                v13_19 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v14_1);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未找到群管理入口");
            case 8:
                v13_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.c);
                com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v5.b);
                com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v3_5 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                v2_0 = v1_5;
                v1_1 = v3_5;
                v3_0 = 1;
                break;
            case 9:
                v13_11 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v14_1);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("设置群管理员整体失败");
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未找到群管理入口");
    }

    private final Object j0(kotlin.coroutines.Continuation p5)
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

    private final Object k0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$j)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$j(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$j) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$j) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$j) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$k v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.helper.newScript.core.StepResult$Success v7_2 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$k v2_2 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$k(0);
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

    private final Object l0(com.yunke.common.net.entity.GroupSettingEntity p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$l)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$l(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$l) p11);
            com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_3 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$l) p11).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$l) p11).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v10_2;
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$l v5 = v0_3;
        int v11_1 = v5.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_1 = v5.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v5.a = this;
            v5.d = 1;
            if (com.yunke.helper.newScript.wechat.WechatGroupSettingsScript.n0(this, p10, 0, 0, v5, 6, 0) != v0_1) {
                v10_2 = this;
                v5.a = 0;
                v5.d = 2;
                if (v10_2.e0(v5) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                v10_2 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object m0(com.yunke.common.net.entity.GroupSettingEntity p7, int p8, boolean p9, kotlin.coroutines.Continuation p10)
    {
        StringBuilder v0_6;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$m)) {
            v0_6 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$m(this, p10);
        } else {
            v0_6 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$m) p10);
            String v1_4 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$m) p10).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$m) p10).e = (v1_4 - -2147483648);
            }
        }
        java.util.Iterator v8_3;
        String v10_1 = v0_6.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_0 = v0_6.e;
        if (v2_0 == null) {
            Boolean v5_4;
            kotlin.ResultKt.throwOnFailure(v10_1);
            String v10_4 = this.k;
            java.util.List v2_2 = new com.yunke.common.net.request.GroupOperateLogsBody();
            v2_2.setOperateObjectType(1);
            v2_2.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(p7.getId()));
            v2_2.setCreateGroupStatus(p8);
            v2_2.setDisbandGroupStatus(this.h);
            if (p9 == null) {
                v5_4 = 0;
            } else {
                v5_4 = 3;
            }
            v2_2.setSetAdminStatus(v5_4);
            v2_2.setForbidRenameStatus(0);
            v2_2.setForbidAddContactStatus(0);
            v10_4.add(v2_2);
            if ((p9 == null) && (!this.j.isEmpty())) {
                String v9_12 = p7.getMembers();
                if (v9_12 != null) {
                    java.util.List v2_5 = new java.util.ArrayList();
                    String v9_13 = v9_12.iterator();
                    while (v9_13.hasNext()) {
                        com.yunke.common.net.request.GroupOperateLogsBody v4_0 = v9_13.next();
                        if (((com.yunke.common.net.entity.GroupFriendsEntity) v4_0).getAction() == 3) {
                            v2_5.add(v4_0);
                        }
                    }
                    java.util.Iterator v8_7 = v2_5.iterator();
                    while (v8_7.hasNext()) {
                        String v9_3;
                        String v9_18 = ((com.yunke.common.net.entity.GroupFriendsEntity) v8_7.next());
                        java.util.List v2_8 = this.k;
                        com.yunke.common.net.request.GroupOperateLogsBody v4_6 = new com.yunke.common.net.request.GroupOperateLogsBody();
                        v4_6.setOperateObjectType(2);
                        v4_6.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v9_18.getId()));
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.j.get(v9_18.getNickname()), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                            v9_3 = 2;
                        } else {
                            v9_3 = 1;
                        }
                        v4_6.setSetAdminStatus(v9_3);
                        v2_8.add(v4_6);
                    }
                }
            }
            try {
                String v9_16 = new com.yunke.common.net.request.TaskCompleteBody();
                v9_16.setTaskKey(this.e.getTaskKey());
                v9_16.setDoStatus(2);
                v9_16.setUserId(com.yunke.login.l0.C().userId);
                v9_16.setGroupOperateLogs(this.k);
                v0_6.a = this;
                v0_6.b = p7;
                v0_6.e = 1;
            } catch (String v9_4) {
                v8_3 = this;
                String v10_2 = v8_3.v();
                String v9_5 = v9_4.getMessage();
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("---reportGroupLog上报异常---");
                v0_2.append(v9_5);
                com.yunke.util.j.c(v10_2, v0_2.toString());
            }
            if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.a(v9_16, v0_6) != v1_2) {
                v8_3 = this;
            } else {
                return v1_2;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_6.b);
                v8_3 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v0_6.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } catch (String v9_4) {
                }
            }
        }
        v8_3.k.clear();
        String v9_9 = com.yunke.helper.script.Script.a.n();
        kotlin.Unit v7_4 = p7.getNickname();
        String v10_3 = v8_3.h;
        java.util.Iterator v8_4 = v8_3.i;
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("---群设置上报---group=");
        v0_4.append(v7_4);
        v0_4.append(" disband=");
        v0_4.append(v10_3);
        v0_4.append(" admin=");
        v0_4.append(v8_4);
        com.yunke.util.j.c(v9_9, v0_4.toString());
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object n0(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.m0(p1, p2, p3, p4);
    }

    private final Object o0(com.yunke.common.net.entity.GroupSettingEntity p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$n)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$n(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$n) p11);
            com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_4 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$n) p11).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$n) p11).e = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_6;
        com.yunke.helper.newScript.core.StepResult$Success v10_4;
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$n v4_0 = v0_3;
        Object v11_4 = v4_0.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_1 = v4_0.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_4);
            this.h = 0;
            this.i = 0;
            this.j.clear();
            Object v11_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            com.yunke.helper.newScript.wechat.WechatGroupSettingsScript v1_2 = p10.getNickname();
            int v3_1 = new StringBuilder();
            v3_1.append("准备搜索群聊：");
            v3_1.append(v1_2);
            v11_8.f(v3_1.toString());
            String v2_1 = p10.getNickname();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "group.nickname");
            v4_0.a = this;
            v4_0.b = p10;
            v4_0.e = 1;
            v11_4 = com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.d(com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a, v2_1, 0, v4_0, 2, 0);
            if (v11_4 != v0_1) {
                v1_6 = this;
                Object v11_10 = ((kotlin.Pair) v11_4);
                if (v11_10 == null) {
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                } else {
                    int v3_5 = ((Number) v11_10.component1()).intValue();
                    v10_4 = ((String) v11_10.component2());
                    v4_0.a = v1_6;
                    v4_0.b = v10_4;
                    v4_0.e = 2;
                    com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$n v5_2 = v4_0;
                    v4_0 = v5_2;
                    if (com.yunke.helper.newScript.wechat.WechatGroupSettingsScript.n0(v1_6, p10, v3_5, 0, v5_2, 4, 0) != v0_1) {
                        v4_0.a = v10_4;
                        v4_0.b = 0;
                        v4_0.e = 3;
                        if (v1_6.e0(v4_0) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.common.net.entity.GroupSettingEntity) v4_0.b);
                v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
            } else {
                if (v1_1 == 2) {
                    v10_4 = ((String) v4_0.b);
                    v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupSettingsScript) v4_0.a);
                    kotlin.ResultKt.throwOnFailure(v11_4);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v10_4 = ((String) v4_0.a);
                        kotlin.ResultKt.throwOnFailure(v11_4);
                    }
                }
            }
        }
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v10_4);
    }

    private final Object p0(java.util.List p3, boolean p4, kotlin.coroutines.Continuation p5)
    {
        this.j.clear();
        return com.yunke.helper.newScript.wechat.WechatGroupPicker.a.J(p3, p4, new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$o(this), p5);
    }

    static synthetic Object q0(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p0, java.util.List p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.p0(p1, p2, p3);
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        int v2_0 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$b(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动微信并导航到主页", new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$c(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v13_2 = new com.yunke.helper.newScript.core.ScriptStep$Loop("逐群执行群设置", new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$d(v1_1, this, 0), 0, new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$e(this, 0), 0, new com.yunke.helper.newScript.wechat.WechatGroupSettingsScript$f(this, 0), 0, 3, 0, 0, 852, 0);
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
