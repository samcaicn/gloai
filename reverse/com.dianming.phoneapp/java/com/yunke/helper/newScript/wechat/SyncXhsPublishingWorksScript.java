package com.yunke.helper.newScript.wechat;
public final class SyncXhsPublishingWorksScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int p = 8;
    private final String e;
    private final int f;
    private final String g;
    private final com.yunke.repository.db.table.AppInstanceModel h;
    private final String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private com.yunke.common.net.entity.XhsSmartEntity o;

    static SyncXhsPublishingWorksScript()
    {
        return;
    }

    public SyncXhsPublishingWorksScript(String p2, int p3, String p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskConfig");
        this.e = p2;
        this.f = p3;
        this.g = p4;
        this.h = p5;
        this.i = "小红书发布作品";
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = "";
        return;
    }

    public synthetic SyncXhsPublishingWorksScript(String p1, int p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 4) != 0) {
            p3 = "";
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    private final Object A0(kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$v)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$v(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$v) p21);
            Object v3_28 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$v) p21).d;
            if ((v3_28 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$v) p21).d = (v3_28 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$v v6_0 = v2_1;
        int v4_7;
        int v15;
        long v11_0;
        int v4_12;
        com.yunke.helper.newScript.core.StepResult$Failed v1_14;
        int v4_22;
        String v13_1;
        Object v3_4;
        Object v3_9;
        Object v3_0;
        com.yunke.helper.newScript.core.StepResult$Failed v1_4 = v6_0.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                if (!this.h0()) {
                    com.yunke.helper.newScript.core.StepResult$Failed v1_2 = this.o;
                    if (v1_2 == null) {
                        com.yunke.helper.newScript.core.StepResult$Failed v1_3 = this.f;
                        v6_0.a = this;
                        v6_0.d = 2;
                        v1_4 = this.j0(v1_3, v6_0);
                        if (v1_4 != v2_2) {
                            v3_0 = this;
                            if ((((Boolean) v1_4).booleanValue()) || (!v3_0.h0())) {
                                v6_0.a = v3_0;
                                v6_0.d = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                    com.yunke.helper.newScript.core.StepResult$Failed v1_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("下一步");
                                    v6_0.a = v3_0;
                                    v6_0.d = 4;
                                    v1_4 = v1_12.l0(1000, v6_0);
                                    if (v1_4 != v2_2) {
                                        com.yunke.helper.newScript.core.StepResult$Failed v1_13 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                        if (v1_13 != null) {
                                            v6_0.a = v3_0;
                                            v6_0.d = 5;
                                            v11_0 = 1000;
                                            v15 = 2;
                                            v1_14 = "android.widget.TextView";
                                            if (com.yunke.rpa.uni.UiObject.B(v1_13, 0, 0, v6_0, 2, 0) != v2_2) {
                                                v3_4 = v3_0;
                                                v6_0.a = v3_4;
                                                v6_0.d = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                                    if (!v3_4.h0()) {
                                                        int v4_6 = com.yunke.rpa.api.By.a.q(v1_14).n0("我知道了");
                                                        v6_0.a = v3_4;
                                                        v6_0.d = 7;
                                                        v4_7 = v4_6.l0(v11_0, v6_0);
                                                        if (v4_7 != v2_2) {
                                                            int v10_0 = v3_4;
                                                            Object v3_6 = ((com.yunke.rpa.uni.UiObject) v4_7);
                                                            if (v3_6 != null) {
                                                                v6_0.a = v10_0;
                                                                v6_0.d = 8;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_6, 0, 0, v6_0, 2, 0) == v2_2) {
                                                                    return v2_2;
                                                                }
                                                            }
                                                            v3_9 = v10_0;
                                                            int v4_11 = com.yunke.rpa.api.By.a.T0("图文模版");
                                                            v6_0.a = v3_9;
                                                            v6_0.d = 9;
                                                            v4_12 = v4_11.l0(100, v6_0);
                                                            if (v4_12 != v2_2) {
                                                                if (((com.yunke.rpa.uni.UiObject) v4_12) == null) {
                                                                    v13_1 = "下一步";
                                                                    int v4_21 = com.yunke.rpa.api.By.a.q(v1_14).n0(v13_1);
                                                                    v6_0.a = v3_9;
                                                                    v6_0.d = 12;
                                                                    v4_22 = v4_21.l0(1500, v6_0);
                                                                    if (v4_22 != v2_2) {
                                                                        int v4_23 = ((com.yunke.rpa.uni.UiObject) v4_22);
                                                                        if (v4_23 == 0) {
                                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, v15, 0);
                                                                            v6_0.a = 0;
                                                                            v6_0.d = 14;
                                                                            if (kotlinx.coroutines.DelayKt.delay(500, v6_0) != v2_2) {
                                                                                com.yunke.helper.newScript.core.StepResult$Failed v1_16 = com.yunke.rpa.api.By.a.q(v1_14).n0(v13_1);
                                                                                v6_0.d = 15;
                                                                                v1_4 = v1_16.l0(1500, v6_0);
                                                                                if (v1_4 != v2_2) {
                                                                                    Object v3_19 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                                                    if (v3_19 == null) {
                                                                                        v6_0.a = 0;
                                                                                        v6_0.d = 17;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                                                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        v6_0.d = 16;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_19, 0, 0, v6_0, 2, 0) != v2_2) {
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
                                                                            v6_0.a = v3_9;
                                                                            v6_0.d = 13;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v4_23, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    int v5_10 = (com.blankj.utilcode.util.g1.i() / v15);
                                                                    int v7_4 = (com.blankj.utilcode.util.g1.g() / v15);
                                                                    v6_0.a = v3_9;
                                                                    v6_0.d = 10;
                                                                    int v8_3 = v6_0;
                                                                    v13_1 = "下一步";
                                                                    v6_0 = v8_3;
                                                                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v5_10, v7_4, 0, 0, v8_3, 8, 0) != v2_2) {
                                                                        v6_0.a = v3_9;
                                                                        v6_0.d = 11;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v11_0, v6_0) != v2_2) {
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
                                                    } else {
                                                        return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return new com.yunke.helper.newScript.core.StepResult$Failed("找不到下一步按钮");
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
                        v6_0.d = 1;
                        v1_4 = this.i0(v1_2, v6_0);
                        if (v1_4 != v2_2) {
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 2:
                v3_0 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v3_0 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v3_0 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 5:
                v3_4 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_14 = "android.widget.TextView";
                v15 = 2;
                v11_0 = 1000;
                break;
            case 6:
                v3_4 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_14 = "android.widget.TextView";
                v15 = 2;
                v11_0 = 1000;
                break;
            case 7:
                v3_4 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v4_7 = v1_4;
                v1_14 = "android.widget.TextView";
                v15 = 2;
                v11_0 = 1000;
                break;
            case 8:
                v3_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_14 = "android.widget.TextView";
                v15 = 2;
                v11_0 = 1000;
                break;
            case 9:
                v3_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v4_12 = v1_4;
                v1_14 = "android.widget.TextView";
                v15 = 2;
                v11_0 = 1000;
                break;
            case 10:
                v3_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_14 = "android.widget.TextView";
                v15 = 2;
                v11_0 = 1000;
                v13_1 = "下一步";
                break;
            case 11:
                v3_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_14 = "android.widget.TextView";
                v15 = 2;
                break;
            case 12:
                v3_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v4_22 = v1_4;
                v1_14 = "android.widget.TextView";
                v15 = 2;
                v13_1 = "下一步";
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_14 = "android.widget.TextView";
                v13_1 = "下一步";
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.helper.newScript.core.StepResult$Failed v1_30 = ((String) v1_4);
        if (android.text.TextUtils.isEmpty(v1_30)) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed(v1_30);
        }
    }

    private final Object B0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$w)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$w(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$w) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$w) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$w) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (!this.h0()) {
                Object v7_4;
                Object v7_3 = this.o;
                if (v7_3 == null) {
                    v7_4 = this.j;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_3);
                    v7_4 = v7_3.getTitle();
                }
                String v2_2;
                String v2_1 = this.o;
                if (v2_1 == null) {
                    v2_2 = this.k;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                    v2_2 = v2_1.getContent();
                }
                String v4_1;
                String v4_0 = this.o;
                if (v4_0 == null) {
                    v4_1 = this.l;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                    v4_1 = v4_0.getTopic();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "editTitle");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "editContent");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "editTopic");
                v0_2.c = 1;
                v7_1 = this.n0(v7_4, v2_2, v4_1, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        if (((Boolean) v7_1).booleanValue()) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("设置发布页内容失败");
        }
    }

    private final Object C0(int p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$x v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$x)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$x(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$x) p10);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$x) p10).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$x) p10).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v2_2;
        Object v10_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            if (p9 < 15) {
                Object v10_4 = com.yunke.rpa.api.By.a.z("确认");
                v0_2.a = this;
                v0_2.b = p9;
                v0_2.e = 1;
                v10_1 = v10_4.l0(500, v0_2);
                if (v10_1 != v1_1) {
                    v2_2 = this;
                    if (v10_1 != null) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        v0_2.a = v2_2;
                        v0_2.b = p9;
                        v0_2.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) != v1_1) {
                            kotlin.Unit v9_3 = (p9 + 1);
                            v0_2.a = 0;
                            v0_2.e = 3;
                            if (v2_2.C0(v9_3, v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 == 1) {
                p9 = v0_2.b;
                v2_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    p9 = v0_2.b;
                    v2_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, com.yunke.common.net.entity.XhsSmartEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i0(p1, p2);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.j0(p1, p2);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, String p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.m0(p1, p2, p3, p4);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, String p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.n0(p1, p2, p3, p4);
    }

    public static final synthetic Object V(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o0(p1, p2);
    }

    public static final synthetic Object W(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p0(p1, p2);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.q0(p1);
    }

    public static final synthetic Object Y(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.r0(p1);
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, com.yunke.common.net.entity.XhsSmartEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u0(p1, p2);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x0(p1);
    }

    public static final synthetic Object d0(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.A0(p1);
    }

    public static final synthetic Object e0(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.B0(p1);
    }

    public static final synthetic Object f0(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.C0(p1, p2);
    }

    private final Object g0(kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.newScript.core.StepResult$Failed v0_2;
        if (!(p6 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$a)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$a(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$a) p6);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$a) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$a) p6).c = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            if (!this.h0()) {
                if ((!android.text.TextUtils.isEmpty(this.n)) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.n, "null"))) {
                    Object v6_7 = this.n;
                    v0_2.c = 1;
                    v6_1 = this.o0(v6_7, v0_2);
                    if (v6_1 != v1_1) {
                        Object v6_11 = ((String) v6_1);
                        if (android.text.TextUtils.isEmpty(v6_11)) {
                            v0_2.c = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                                return v1_1;
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed(v6_11);
                        }
                    }
                } else {
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v6_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final boolean h0()
    {
        return com.yunke.helper.script.Script.a.h();
    }

    private final Object i0(com.yunke.common.net.entity.XhsSmartEntity p28, kotlin.coroutines.Continuation p29)
    {
        String v2_1;
        if (!(p29 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$b)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$b(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$b) p29);
            int v3_55 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$b) p29).g;
            if ((v3_55 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$b) p29).g = (v3_55 - -2147483648);
            }
        }
        int v6_0 = v2_1;
        int v1_1;
        int v16_0;
        int v3_25;
        int v9_0;
        int v16_1;
        int v7_23;
        int v4_0;
        int v3_28;
        int v4_19;
        int v4_1;
        int v9_3;
        Object v12_2;
        int v7_26;
        int v1_15;
        int v9_5;
        int v3_31;
        int v3_13;
        int v1_5;
        int v3_33;
        int v1_4;
        int v3_34;
        int v4_25;
        int v3_16;
        kotlin.Unit v14_0;
        int v1_2;
        int v1_31;
        kotlin.Unit v14_2;
        int v1_24;
        int v3_37;
        int v3_2;
        int v1_55;
        int v3_38;
        kotlin.Unit v14_3;
        int v3_39;
        int v3_4;
        int v1_44;
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_17;
        int v1_3 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始选择文字配图");
                int v1_10 = com.yunke.rpa.api.By.a.q("TextView").n0("文字配图");
                v6_0.a = this;
                v6_0.b = p28;
                v6_0.g = 1;
                int v1_11 = v1_10.l0(2000, v6_0);
                if (v1_11 != v2_2) {
                    v3_16 = v1_11;
                    v1_5 = p28;
                    v15_17 = this;
                    int v3_21 = ((com.yunke.rpa.uni.UiObject) v3_16);
                    if (v3_21 != 0) {
                        v6_0.a = v15_17;
                        v6_0.b = v1_5;
                        v6_0.g = 3;
                        v14_0 = 500;
                        if (com.yunke.rpa.uni.UiObject.B(v3_21, 0, 0, v6_0, 2, 0) != v2_2) {
                            v3_4 = v1_5;
                            v1_4 = v15_17;
                            v6_0.a = v1_4;
                            v6_0.b = v3_4;
                            v6_0.g = 4;
                            if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v2_2) {
                                if (!v1_4.h0()) {
                                    int v4_9 = com.yunke.rpa.api.By.a.q("TextView").n0("收起");
                                    v6_0.a = v1_4;
                                    v6_0.b = v3_4;
                                    v6_0.g = 5;
                                    int v4_10 = v4_9.l0(v14_0, v6_0);
                                    if (v4_10 != v2_2) {
                                        v4_1 = v1_4;
                                        v1_3 = v4_10;
                                        int v1_12 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                        if (v1_12 == 0) {
                                            v16_1 = v4_1;
                                            v1_2 = v16_1;
                                            v6_0.a = v1_2;
                                            v6_0.b = v3_4;
                                            v6_0.g = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                                                int v5_7;
                                                int v4_16 = com.yunke.rpa.api.By.a.q("TextView");
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_4.getInteraction(), "1")) {
                                                    v5_7 = "写想法";
                                                } else {
                                                    v5_7 = "问大家";
                                                }
                                                int v4_17 = v4_16.n0(v5_7);
                                                v6_0.a = v1_2;
                                                v6_0.b = v3_4;
                                                v6_0.g = 8;
                                                int v4_18 = v4_17.l0(1000, v6_0);
                                                if (v4_18 != v2_2) {
                                                    v4_0 = v1_2;
                                                    v1_3 = v4_18;
                                                    int v1_14 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                    if (v1_14 == 0) {
                                                        v16_0 = v4_0;
                                                        v4_19 = 0;
                                                        int v1_18 = v16_0;
                                                        if (v4_19 != 0) {
                                                            v6_0.a = v1_18;
                                                            v6_0.b = v3_4;
                                                            v6_0.g = 10;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                v3_2 = v1_18;
                                                                v1_1 = v3_4;
                                                                int v5_13 = (com.blankj.utilcode.util.g1.i() / 2);
                                                                int v7_11 = (com.blankj.utilcode.util.g1.g() / 2);
                                                                v6_0.a = v3_2;
                                                                v6_0.b = v1_1;
                                                                v6_0.g = 11;
                                                                int v8_6 = v6_0;
                                                                v6_0 = v8_6;
                                                                if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v5_13, v7_11, 0, 0, v8_6, 8, 0) != v2_2) {
                                                                    v3_31 = v1_1;
                                                                    v9_0 = v3_2;
                                                                    v6_0.a = v9_0;
                                                                    v6_0.b = v3_31;
                                                                    v6_0.g = 12;
                                                                    v4_25 = 2000;
                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                                                        int v1_22 = com.yunke.rpa.api.By.a.q("EditText");
                                                                        v6_0.a = v9_0;
                                                                        v6_0.b = v3_31;
                                                                        v6_0.g = 13;
                                                                        v1_3 = v1_22.l0(1000, v6_0);
                                                                        if (v1_3 != v2_2) {
                                                                            int v1_23 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                            if (v1_23 != 0) {
                                                                                int v3_32;
                                                                                if (android.text.TextUtils.isEmpty(v3_31.getRemark())) {
                                                                                    int v7_18 = v3_31.getGimmick();
                                                                                    if (v7_18 != 0) {
                                                                                        v3_32 = v7_18;
                                                                                    } else {
                                                                                        v3_32 = v3_31.getTitle();
                                                                                    }
                                                                                } else {
                                                                                    v3_32 = v3_31.getRemark();
                                                                                }
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_32, "if (!TextUtils.isEmpty(e…y.gimmick ?: entity.title");
                                                                                v1_23.K0(v3_32, 0);
                                                                                v6_0.a = v9_0;
                                                                                v6_0.b = 0;
                                                                                v6_0.g = 14;
                                                                                if (kotlinx.coroutines.DelayKt.delay(v4_25, v6_0) != v2_2) {
                                                                                    v3_33 = v9_0;
                                                                                    int v1_30 = com.yunke.rpa.api.By.a.q("TextView").n0("收起");
                                                                                    v6_0.a = v3_33;
                                                                                    v6_0.g = 15;
                                                                                    v1_3 = v1_30.l0(v14_0, v6_0);
                                                                                    if (v1_3 != v2_2) {
                                                                                        v9_5 = v3_33;
                                                                                        int v3_36 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                                        if (v3_36 == 0) {
                                                                                            v1_31 = 0;
                                                                                            if (v1_31 != 0) {
                                                                                                v6_0.a = v9_5;
                                                                                                v6_0.g = 17;
                                                                                                v7_23 = 1000;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                                                    v3_38 = v9_5;
                                                                                                    int v1_38 = com.yunke.rpa.api.By.a.q("TextView").n0("生成配图");
                                                                                                    v6_0.a = v3_38;
                                                                                                    v6_0.g = 18;
                                                                                                    v1_3 = v1_38.l0(v7_23, v6_0);
                                                                                                    if (v1_3 != v2_2) {
                                                                                                        int v9_6 = v3_38;
                                                                                                        int v3_41 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                                                        if ((v3_41 != 0) && (v3_41.H())) {
                                                                                                            v6_0.a = v9_6;
                                                                                                            v6_0.g = 19;
                                                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_41, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                                                                v3_13 = v9_6;
                                                                                                                v6_0.a = v3_13;
                                                                                                                v6_0.g = 20;
                                                                                                                if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v2_2) {
                                                                                                                    v1_44 = 0;
                                                                                                                    v6_0.a = v1_44;
                                                                                                                    v6_0.g = 21;
                                                                                                                    v1_24 = 1;
                                                                                                                    if (v3_13.C0(1, v6_0) != v2_2) {
                                                                                                                        int v3_44 = com.yunke.rpa.api.By.a.z("确认");
                                                                                                                        v6_0.g = 22;
                                                                                                                        v3_39 = v3_44.l0(v14_0, v6_0);
                                                                                                                        if (v3_39 != v2_2) {
                                                                                                                            if (v3_39 != 0) {
                                                                                                                                int v3_47 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                                                                                                                v6_0.g = 23;
                                                                                                                                v3_34 = v3_47.l0(1000, v6_0);
                                                                                                                                if (v3_34 != v2_2) {
                                                                                                                                    int v3_48 = ((com.yunke.rpa.uni.UiObject) v3_34);
                                                                                                                                    if (v3_48 == 0) {
                                                                                                                                        v14_2 = 0;
                                                                                                                                        if (v14_2 != null) {
                                                                                                                                            return "";
                                                                                                                                        } else {
                                                                                                                                            return "获取AI配图列表失败";
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        v7_26 = 0;
                                                                                                                                        v12_2 = v3_48;
                                                                                                                                        v3_28 = kotlin.random.Random.Default.nextInt(0, 5);
                                                                                                                                        v9_3 = 0;
                                                                                                                                        if (v9_3 >= v3_28) {
                                                                                                                                            v12_2.refresh();
                                                                                                                                            com.yunke.rpa.uni.UiObject v20 = v12_2.o(kotlin.random.Random.Default.nextInt(0, v12_2.p()));
                                                                                                                                            if (v20 == null) {
                                                                                                                                                v1_55 = 0;
                                                                                                                                                if (v1_55 != 0) {
                                                                                                                                                    v1_15 = 0;
                                                                                                                                                    v6_0.a = 0;
                                                                                                                                                    v6_0.g = 26;
                                                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                                                                                                        int v3_54 = com.yunke.rpa.api.By.a.z("确认");
                                                                                                                                                        v6_0.g = 27;
                                                                                                                                                        v3_25 = v3_54.l0(2000, v6_0);
                                                                                                                                                        if (v3_25 != v2_2) {
                                                                                                                                                            int v7_29 = v6_0;
                                                                                                                                                            int v4_39 = ((com.yunke.rpa.uni.UiObject) v3_25);
                                                                                                                                                            if (v4_39 == 0) {
                                                                                                                                                                v14_3 = v1_15;
                                                                                                                                                                if (v14_3 != null) {
                                                                                                                                                                    v14_2 = kotlin.Unit.INSTANCE;
                                                                                                                                                                } else {
                                                                                                                                                                    return "选择确定失败";
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                v7_29.g = 28;
                                                                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v4_39, 0, 0, v7_29, 2, 0) != v2_2) {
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
                                                                                                                                                    return "选择配图失败";
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                v6_0.a = 0;
                                                                                                                                                v6_0.g = 25;
                                                                                                                                                int v23 = v6_0;
                                                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v20, 0, 0, v23, 2, 0) != v2_2) {
                                                                                                                                                    v6_0 = v23;
                                                                                                                                                    v1_55 = kotlin.Unit.INSTANCE;
                                                                                                                                                } else {
                                                                                                                                                    return v2_2;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            com.yunke.helper.accessibility.n.p1(v12_2, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_26));
                                                                                                                                            v6_0.a = v12_2;
                                                                                                                                            v6_0.c = v9_3;
                                                                                                                                            v6_0.d = v3_28;
                                                                                                                                            v6_0.g = 24;
                                                                                                                                            if (kotlinx.coroutines.DelayKt.delay(v14_0, v6_0) != v2_2) {
                                                                                                                                            } else {
                                                                                                                                                return v2_2;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    return v2_2;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return "生成图片失败，请重试";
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
                                                                                                        } else {
                                                                                                            return "暂未找到生成配图按钮";
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                } else {
                                                                                                    return v2_2;
                                                                                                }
                                                                                            } else {
                                                                                                return "输入异常";
                                                                                            }
                                                                                        } else {
                                                                                            v6_0.a = v9_5;
                                                                                            v6_0.g = 16;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_36, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                                                v3_37 = v9_5;
                                                                                                v1_31 = kotlin.Unit.INSTANCE;
                                                                                                v9_5 = v3_37;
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
                                                                                return "查找输入框失败";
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
                                                        } else {
                                                            return "选择类型失败";
                                                        }
                                                    } else {
                                                        v6_0.a = v4_0;
                                                        v6_0.b = v3_4;
                                                        v6_0.g = 9;
                                                        v16_0 = v4_0;
                                                        if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v6_0, 2, 0) != v2_2) {
                                                            v4_19 = kotlin.Unit.INSTANCE;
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
                                            v6_0.a = v4_1;
                                            v6_0.b = v3_4;
                                            v6_0.g = 6;
                                            v16_1 = v4_1;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_12, 0, 0, v6_0, 2, 0) != v2_2) {
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return "手动中断";
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        v6_0.a = v15_17;
                        v6_0.b = 0;
                        v6_0.g = 2;
                        v1_3 = v15_17.u0(v1_5, v6_0);
                        if (v1_3 != v2_2) {
                            v3_13 = v15_17;
                            int v1_50 = ((String) v1_3);
                            if (android.text.TextUtils.isEmpty(v1_50)) {
                                v1_44 = 0;
                                v14_0 = 500;
                            } else {
                                return v1_50;
                            }
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                int v3_15 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                v15_17 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v3_16 = v1_3;
                v1_5 = v3_15;
                break;
            case 2:
                v3_13 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_4 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_15 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_4 = v15_15;
                v14_0 = 500;
                break;
            case 4:
                v3_4 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_13 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_4 = v15_13;
                v14_0 = 500;
                break;
            case 5:
                v3_4 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_11 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_1 = v15_11;
                v14_0 = 500;
                break;
            case 6:
                v3_4 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v16_1 = v15_9;
                v14_0 = 500;
                break;
            case 7:
                v3_4 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_7 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_2 = v15_7;
                v14_0 = 500;
                break;
            case 8:
                v3_4 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_5 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_0 = v15_5;
                v14_0 = 500;
                break;
            case 9:
                v3_4 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_3 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v16_0 = v15_3;
                v14_0 = 500;
                break;
            case 10:
                int v3_1 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v15_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = v3_1;
                v3_2 = v15_1;
                v14_0 = 500;
                break;
            case 11:
                v3_31 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                v9_0 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 500;
                break;
            case 12:
                v3_31 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                v9_0 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_25 = 2000;
                v14_0 = 500;
                break;
            case 13:
                v3_31 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                v9_0 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_25 = 2000;
                v14_0 = 500;
                break;
            case 14:
                v3_33 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 500;
                break;
            case 15:
                v3_33 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 500;
                break;
            case 16:
                v3_37 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 500;
                break;
            case 17:
                v3_38 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v7_23 = 1000;
                v14_0 = 500;
                break;
            case 18:
                v3_38 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 500;
                break;
            case 19:
                v3_13 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 500;
                break;
            case 20:
                v3_13 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 500;
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_24 = 1;
                v14_0 = 500;
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v3_39 = v1_3;
                v1_24 = 1;
                v14_0 = 500;
                break;
            case 23:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v3_34 = v1_3;
                v1_24 = 1;
                v14_0 = 500;
                break;
            case 24:
                v3_28 = v6_0.d;
                v9_3 = v6_0.c;
                v12_2 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_24 = 1;
                v14_0 = 500;
                break;
            case 25:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 26:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_15 = 0;
                break;
            case 27:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v3_25 = v1_3;
                v1_15 = 0;
                break;
            case 28:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v9_3 += v1_24;
        v7_26 = 0;
    }

    private final Object j0(int p19, kotlin.coroutines.Continuation p20)
    {
        int v3_2;
        int v1_0 = p19;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$c)) {
            v3_2 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$c(this, p20);
        } else {
            v3_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$c) p20);
            Object v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$c) p20).h;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$c) p20).h = (v4_2 - -2147483648);
            }
        }
        Boolean v11_1;
        int v3_0;
        Object v2_8;
        Boolean v11_6;
        int v1_3;
        int v5_2;
        int v14_0;
        Boolean v11_4;
        int v5_0;
        Boolean v11_5;
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v13_6;
        Object v12_7;
        Object v2_5 = v3_2.f;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3_2.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_5);
                if (p19 >= 5) {
                    v3_2.a = this;
                    v3_2.c = p19;
                    v3_2.h = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v3_2) == v4_1) {
                        return v4_1;
                    }
                }
                v5_2 = this;
                v3_2.a = v5_2;
                v3_2.c = v1_0;
                v3_2.h = 2;
                if (v5_2.l0(v3_2) != v4_1) {
                    v3_2.a = v5_2;
                    v3_2.c = v1_0;
                    v3_2.h = 3;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v3_2) != v4_1) {
                        Object v2_16 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                        v3_2.a = v5_2;
                        v3_2.c = v1_0;
                        v3_2.h = 4;
                        v2_5 = v2_16.l0(2000, v3_2);
                        if (v2_5 != v4_1) {
                            v2_8 = ((com.yunke.rpa.uni.UiObject) v2_5);
                            if (v2_8 != null) {
                                v14_0 = v3_2;
                                v3_0 = v2_8.p();
                                v11_1 = 0;
                                if (v11_1 >= v3_0) {
                                    if (!com.yunke.rpa.uni.UiObject.E0(v2_8, 0, 0, 2, 0)) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        v14_0.a = v5_2;
                                        v14_0.b = 0;
                                        v14_0.c = v1_0;
                                        v14_0.h = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(800, v14_0) != v4_1) {
                                            v3_2 = v14_0;
                                            v3_2.a = 0;
                                            v3_2.h = 8;
                                            if (v5_2.j0(v1_0, v3_2) != v4_1) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            } else {
                                                return v4_1;
                                            }
                                        } else {
                                            return v4_1;
                                        }
                                    }
                                } else {
                                    if (!v5_2.h0()) {
                                        Object v12_2;
                                        Object v12_1 = v2_8.o(v11_1);
                                        if (v12_1 == null) {
                                            v12_2 = 0;
                                        } else {
                                            v12_2 = v12_1.I(com.yunke.rpa.api.By.a.q("android.widget.ImageView"));
                                        }
                                        if ((v12_2 != null) && (!v12_2.isEmpty())) {
                                            Object v12_5 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v12_2)).u0();
                                            if ((v12_5 != null) && (v12_5.p() <= 1)) {
                                                v14_0.a = v5_2;
                                                v14_0.b = v2_8;
                                                v14_0.c = v1_0;
                                                v14_0.d = v11_1;
                                                v14_0.e = v3_0;
                                                v14_0.h = 5;
                                                if (com.yunke.rpa.uni.UiObject.B(v12_5, 0, 0, v14_0, 2, 0) != v4_1) {
                                                    v11_4 = v1_0;
                                                    v12_7 = v2_8;
                                                    v1_3 = v3_0;
                                                    v13_6 = v5_2;
                                                    v3_2 = v14_0;
                                                    v5_0 = v11_1;
                                                    v11_5 = (v11_4 - 1);
                                                    v3_2.a = v13_6;
                                                    v3_2.b = v12_7;
                                                    v3_2.c = v11_5;
                                                    v3_2.d = v5_0;
                                                    v3_2.e = v1_3;
                                                    v3_2.h = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(500, v3_2) != v4_1) {
                                                        v14_0 = v3_2;
                                                        v2_8 = v12_7;
                                                        v3_0 = v1_3;
                                                        v1_0 = v11_5;
                                                        v11_6 = v5_0;
                                                        v5_2 = v13_6;
                                                    }
                                                }
                                            }
                                        }
                                        v11_6 = v11_1;
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
            case 1:
                v1_0 = v3_2.c;
                v5_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 2:
                v1_0 = v3_2.c;
                v5_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 3:
                v1_0 = v3_2.c;
                v5_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 4:
                v1_0 = v3_2.c;
                v5_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 5:
                v1_3 = v3_2.e;
                v5_0 = v3_2.d;
                v11_4 = v3_2.c;
                v12_7 = ((com.yunke.rpa.uni.UiObject) v3_2.b);
                v13_6 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 6:
                v1_3 = v3_2.e;
                v5_0 = v3_2.d;
                v11_5 = v3_2.c;
                v12_7 = ((com.yunke.rpa.uni.UiObject) v3_2.b);
                v13_6 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 7:
                v1_0 = v3_2.c;
                v5_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v2_5);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v1_0 > 0) {
            v11_1 = (v11_6 + 1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object k0(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$d)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$d(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$d) p10);
            Object v1_3 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$d) p10).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$d) p10).c = (v1_3 - -2147483648);
            }
        }
        Boolean v10_6;
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$d v4 = v0_3;
        Boolean v10_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发布笔记").w0(1);
            v4.c = 1;
            v10_1 = v10_5.l0(1000, v4);
            if (v10_1 != v0_1) {
                v10_6 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v10_6 != null) {
                    Object v1_5 = v10_6;
                    if (v1_5 == null) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        v4.c = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    Boolean v10_10 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发布").w0(1);
                    v4.c = 2;
                    v10_1 = v10_10.l0(1000, v4);
                    if (v10_1 != v0_1) {
                        v10_6 = ((com.yunke.rpa.uni.UiObject) v10_1);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object l0(kotlin.coroutines.Continuation p33)
    {
        String v2_1;
        if (!(p33 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$e)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$e(this, p33);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$e) p33);
            Object v3_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$e) p33).d;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$e) p33).d = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v4_1;
        kotlin.Unit v1_1 = v2_1.b;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v4_0 = v2_1.d;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            kotlin.Unit v1_2 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "全部", 0, 0, 0, 3000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1998830, 0);
            if ((v1_2 != null) && (v1_2.length() != 0)) {
                return kotlin.Unit.INSTANCE;
            } else {
                v2_1.a = this;
                v2_1.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                    v4_1 = this;
                    v2_1.a = 0;
                    v2_1.d = 2;
                    if (v4_1.q0(v2_1) == v3_1) {
                        return v3_1;
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v1_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object m0(String p21, String p22, String p23, kotlin.coroutines.Continuation p24)
    {
        String v1_1;
        if (!(p24 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$l)) {
            v1_1 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$l(this, p24);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$l) p24);
            com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v2_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$l) p24).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$l) p24).f = (v2_2 - -2147483648);
            }
        }
        String v15_0;
        long v3_8;
        Object v24_1;
        int v11_0;
        android.app.Application v0_24;
        Object v8_1;
        long v3_1;
        String v7_1;
        String v7_6;
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$l v6 = v1_1;
        android.app.Application v0_9 = v6.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v3_5 = v6.f;
        if (v3_5 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_9);
            long v3_7 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.EditText"), 0, 1, 0);
            if ((v3_7 == 0) || ((v3_7.isEmpty()) || (v3_7.size() < 2))) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                ((com.yunke.rpa.uni.UiObject) v3_7.get(0)).K0(p21, 0);
                v0_24 = p22;
                v6.a = p22;
                v6.b = p23;
                v6.c = v3_7;
                v6.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                    v7_6 = v3_7;
                    v3_8 = p23;
                    String v7_10 = ((com.yunke.rpa.uni.UiObject) v7_6.get(1));
                    v6.a = v0_24;
                    v6.b = v3_8;
                    v6.c = v7_10;
                    v6.f = 2;
                    v3_1 = v7_10;
                    v24_1 = 1;
                    v11_0 = 0;
                    v15_0 = 0;
                    if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6, 2, 0) != v1_2) {
                        v8_1 = v0_24;
                        v7_1 = v3_8;
                        v6.a = v8_1;
                        v6.b = v7_1;
                        v6.c = v3_1;
                        v6.f = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                            android.app.Application v0_3 = new StringBuilder();
                            v0_3.append(v8_1);
                            v0_3.append("\n");
                            v3_1.K0(v0_3.toString(), v11_0);
                            if ((android.text.TextUtils.isEmpty(v7_1)) || (kotlin.jvm.internal.Intrinsics.areEqual(v7_1, "null"))) {
                                v6.a = v15_0;
                                v6.b = v15_0;
                                v6.c = v15_0;
                                v6.f = 5;
                                if (kotlinx.coroutines.DelayKt.delay(800, v6) == v1_2) {
                                    return v1_2;
                                }
                            } else {
                                v6.a = v7_1;
                                v6.b = v3_1;
                                v6.c = v15_0;
                                v6.f = 4;
                                if (kotlinx.coroutines.DelayKt.delay(500, v6) != v1_2) {
                                    if (!kotlin.text.StringsKt.startsWith$default(v7_1, "#", v11_0, 2, v15_0)) {
                                        String v4_4 = new StringBuilder();
                                        v4_4.append("#");
                                        v4_4.append(v7_1);
                                        v7_1 = v4_4.toString();
                                    }
                                    android.app.Application v0_11 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "mContext");
                                    v3_1.k(v7_1, v0_11);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v3_5 == 1) {
                long v3_11 = ((java.util.List) v6.c);
                String v7_8 = ((String) v6.b);
                Object v8_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v7_6 = v3_11;
                v3_8 = v7_8;
                v0_24 = v8_5;
            } else {
                if (v3_5 == 2) {
                    v3_1 = ((com.yunke.rpa.uni.UiObject) v6.c);
                    v7_1 = ((String) v6.b);
                    v8_1 = ((String) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_9);
                    v11_0 = 0;
                    v24_1 = 1;
                    v15_0 = 0;
                } else {
                    if (v3_5 == 3) {
                        v3_1 = ((com.yunke.rpa.uni.UiObject) v6.c);
                        v7_1 = ((String) v6.b);
                        v8_1 = ((String) v6.a);
                        kotlin.ResultKt.throwOnFailure(v0_9);
                        v11_0 = 0;
                        v24_1 = 1;
                        v15_0 = 0;
                    } else {
                        if (v3_5 == 4) {
                            v3_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                            v7_1 = ((String) v6.a);
                            kotlin.ResultKt.throwOnFailure(v0_9);
                            v11_0 = 0;
                            v24_1 = 1;
                            v15_0 = 0;
                        } else {
                            if (v3_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_9);
                                v11_0 = 0;
                                v24_1 = 1;
                                v15_0 = 0;
                            }
                        }
                    }
                }
            }
        }
        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v11_0, v11_0, 2, v15_0);
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
    }

    private final Object n0(String p12, String p13, String p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$m)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$m(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$m) p15);
            com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v1_7 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$m) p15).g;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$m) p15).g = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$m v4 = v0_3;
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v1_9;
        Boolean v14_1;
        String v12_1;
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v1_4;
        Object v15_4 = v4.e;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                v4.a = this;
                v4.b = p12;
                v4.c = p13;
                v4.d = p14;
                v4.g = 1;
                v15_4 = this.m0(p12, p13, p14, v4);
                if (v15_4 != v0_1) {
                    v1_9 = this;
                    if (!((Boolean) v15_4).booleanValue()) {
                        v4.a = v1_9;
                        v4.b = p12;
                        v4.c = p13;
                        v4.d = p14;
                        v4.g = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                            v14_1 = p12;
                            v12_1 = p14;
                            Object v15_3 = com.yunke.rpa.api.By.a.R0("申请获取您的相册内容位置信息").w0(1);
                            v4.a = v1_9;
                            v4.b = v14_1;
                            v4.c = p13;
                            v4.d = v12_1;
                            v4.g = 3;
                            v15_4 = v15_3.l0(1000, v4);
                            if (v15_4 != v0_1) {
                                if (((com.yunke.rpa.uni.UiObject) v15_4) == null) {
                                } else {
                                    Object v15_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("同意").w0(1);
                                    v4.a = v1_9;
                                    v4.b = v14_1;
                                    v4.c = p13;
                                    v4.d = v12_1;
                                    v4.g = 4;
                                    v15_4 = v15_9.l0(500, v4);
                                    if (v15_4 != v0_1) {
                                        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v9 = v1_9;
                                        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript v1_2 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                        if (v1_2 == null) {
                                        } else {
                                            v4.a = v9;
                                            v4.b = v14_1;
                                            v4.c = p13;
                                            v4.d = v12_1;
                                            v4.g = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v4, 2, 0) != v0_1) {
                                                v1_4 = v9;
                                                v4.a = v1_4;
                                                v4.b = v14_1;
                                                v4.c = p13;
                                                v4.d = v12_1;
                                                v4.g = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                                    v4.a = 0;
                                                    v4.b = 0;
                                                    v4.c = 0;
                                                    v4.d = 0;
                                                    v4.g = 7;
                                                    String v12_4 = v1_4.m0(v14_1, p13, v12_1, v4);
                                                    if (v12_4 != v0_1) {
                                                        return v12_4;
                                                    } else {
                                                        return v0_1;
                                                    }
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
                                return v0_1;
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p14 = ((String) v4.d);
                p13 = ((String) v4.c);
                p12 = ((String) v4.b);
                v1_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                v12_1 = ((String) v4.d);
                p13 = ((String) v4.c);
                v14_1 = ((String) v4.b);
                v1_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                v12_1 = ((String) v4.d);
                p13 = ((String) v4.c);
                v14_1 = ((String) v4.b);
                v1_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                v12_1 = ((String) v4.d);
                p13 = ((String) v4.c);
                v14_1 = ((String) v4.b);
                v1_9 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                v12_1 = ((String) v4.d);
                p13 = ((String) v4.c);
                v14_1 = ((String) v4.b);
                v1_4 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                v12_1 = ((String) v4.d);
                p13 = ((String) v4.c);
                v14_1 = ((String) v4.b);
                v1_4 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_4);
                return v15_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final Object o0(String p28, kotlin.coroutines.Continuation p29)
    {
        String v2_1;
        if (!(p29 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$n)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$n(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$n) p29);
            boolean v3_18 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$n) p29).e;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$n) p29).e = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$n v6 = v2_1;
        Object v1_25;
        boolean v3_5;
        Object v4_2;
        boolean v3_1;
        boolean v15_0;
        int v5_8;
        Object v1_1 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() / 2), (com.blankj.utilcode.util.g1.d() / 2), 500, 1300, 0, 0, 64, 0);
                v6.a = this;
                v1_25 = p28;
                v6.b = p28;
                v6.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1300, v6) != v2_2) {
                    v5_8 = this;
                    boolean v3_25 = com.yunke.rpa.api.By.a.z("标记地点").m("android.widget.TextView");
                    v6.a = v5_8;
                    v6.b = v1_25;
                    v6.e = 2;
                    boolean v3_0 = v3_25.l0(500, v6);
                    if (v3_0 != v2_2) {
                        v15_0 = v1_25;
                        v1_1 = v3_0;
                        v3_1 = v5_8;
                        Object v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_2 == null) {
                        } else {
                            v6.a = v3_1;
                            v6.b = v15_0;
                            v6.e = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v6, 2, 0) != v2_2) {
                                v4_2 = v3_1;
                                v3_5 = v15_0;
                                v6.a = v4_2;
                                v6.b = v3_5;
                                v6.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(800, v6) != v2_2) {
                                    Object v1_7 = com.yunke.rpa.api.By.a.R0("访问位置信息");
                                    v6.a = v4_2;
                                    v6.b = v3_5;
                                    v6.e = 5;
                                    v1_1 = v1_7.l0(800, v6);
                                    if (v1_1 != v2_2) {
                                        if (v1_1 == null) {
                                            Object v1_9 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                                            v6.a = v4_2;
                                            v6.b = v3_5;
                                            v6.e = 6;
                                            v1_1 = v1_9.l0(2000, v6);
                                            if (v1_1 != v2_2) {
                                                Object v1_10 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                if (v1_10 == null) {
                                                } else {
                                                    v1_10.K0(v3_5, 0);
                                                    v6.a = v4_2;
                                                    v6.b = v3_5;
                                                    v6.e = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(800, v6) != v2_2) {
                                                        v6.a = 0;
                                                        v6.b = 0;
                                                        v6.e = 8;
                                                        v1_1 = v4_2.p0(v3_5, v6);
                                                        if (v1_1 != v2_2) {
                                                            if (((Boolean) v1_1).booleanValue()) {
                                                            } else {
                                                                Object v1_19 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关闭");
                                                                v6.e = 9;
                                                                v1_1 = v1_19.l0(500, v6);
                                                                if (v1_1 != v2_2) {
                                                                    boolean v3_10 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    if (!v3_10) {
                                                                    } else {
                                                                        v6.e = 10;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6, 2, 0) != v2_2) {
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
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return "开启权限后再试";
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
                boolean v3_20 = ((String) v6.b);
                v5_8 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_25 = v3_20;
                break;
            case 2:
                boolean v3_17 = ((String) v6.b);
                Object v4_11 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_0 = v3_17;
                v3_1 = v4_11;
                break;
            case 3:
                v3_5 = ((String) v6.b);
                v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_5 = ((String) v6.b);
                v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_5 = ((String) v6.b);
                v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_5 = ((String) v6.b);
                v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v3_5 = ((String) v6.b);
                v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    private final Object p0(String p11, kotlin.coroutines.Continuation p12)
    {
        Object v0_3;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$o)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$o(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$o) p12);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$o) p12).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$o) p12).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$o v4 = v0_3;
        String v12_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            String v12_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
            v4.a = p11;
            v4.d = 1;
            v12_1 = v12_3.l0(2000, v4);
            if (v12_1 != v0_1) {
                String v12_4 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v12_4 != null) {
                    int v3_0 = v12_4.p();
                    int v5_1 = 0;
                    while (v5_1 < v3_0) {
                        int v6_0 = v12_4.o(v5_1);
                        if (v6_0 != 0) {
                            int v6_1 = v6_0.N(com.yunke.rpa.api.By.a.R0(p11).m("android.widget.TextView"));
                            if (v6_1 != 0) {
                                v4.a = 0;
                                v4.d = 2;
                                if (com.yunke.rpa.uni.UiObject.B(v6_1, 0, 0, v4, 2, 0) != v0_1) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                } else {
                                    return v0_1;
                                }
                            }
                        }
                        v5_1++;
                    }
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v1_1 == 1) {
                p11 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object q0(kotlin.coroutines.Continuation p14)
    {
        com.yunke.rpa.uni.UiObject v0_8;
        if (!(p14 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$p)) {
            v0_8 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$p(this, p14);
        } else {
            v0_8 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$p) p14);
            com.yunke.rpa.uni.UiObject v1_12 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$p) p14).e;
            if ((v1_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$p) p14).e = (v1_12 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$p v4 = v0_8;
        com.yunke.rpa.uni.UiObject v0_3;
        com.yunke.rpa.uni.UiObject v1_1;
        com.yunke.rpa.uni.UiObject v1_11;
        int v6_2;
        com.yunke.rpa.uni.UiObject v1_3;
        Object v14_9 = v4.c;
        com.yunke.rpa.uni.UiObject v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_9);
                Object v14_20 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
                v4.a = this;
                v4.e = 1;
                v14_9 = v14_20.l0(1500, v4);
                if (v14_9 != v0_2) {
                    v1_11 = this;
                    Object v14_21 = ((com.yunke.rpa.uni.UiObject) v14_9);
                    if (v14_21 == null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "相册没找到列表");
                        Object v14_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView");
                        com.yunke.rpa.uni.UiObject v1_16 = com.yunke.common.b.b();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "getSaveDownFile()");
                        Object v14_26 = v14_25.n0(v1_16);
                        v4.a = 0;
                        v4.e = 6;
                        v14_9 = v14_26.l0(500, v4);
                        if (v14_9 != v0_2) {
                            com.yunke.rpa.uni.UiObject v1_20 = ((com.yunke.rpa.uni.UiObject) v14_9);
                            if (v1_20 == null) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                v4.e = 7;
                                if (com.yunke.rpa.uni.UiObject.B(v1_20, 0, 0, v4, 2, 0) != v0_2) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "textview点击");
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return v0_2;
                        }
                    } else {
                        int v8 = v14_21.p();
                        int v9 = 0;
                        while (v9 < v8) {
                            com.yunke.rpa.uni.UiObject v10_0 = v14_21.o(v9);
                            if (v10_0 != null) {
                                com.yunke.rpa.uni.BySelector v11_1 = com.yunke.rpa.api.By.a.q("android.widget.TextView");
                                String v12 = com.yunke.common.b.b();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "getSaveDownFile()");
                                com.yunke.rpa.uni.UiObject v10_1 = v10_0.N(v11_1.n0(v12));
                                if (v10_1 != null) {
                                    v4.a = v10_1;
                                    v4.e = 2;
                                    com.yunke.rpa.uni.UiObject v1_4 = v10_1;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 2, 0) != v0_2) {
                                        v0_3 = v1_4;
                                    }
                                }
                            }
                            v9++;
                        }
                        v4.a = v1_11;
                        v4.b = v14_21;
                        v4.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                            v6_2 = v1_11;
                            v1_1 = v14_21;
                            if (!com.yunke.rpa.uni.UiObject.E0(v1_1, 0, 0, 2, 0)) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "相册滑不动了");
                                return kotlin.Unit.INSTANCE;
                            } else {
                                v4.a = v6_2;
                                v4.b = 0;
                                v4.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                    v1_3 = v6_2;
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "相册滑动");
                                    v4.a = 0;
                                    v4.e = 5;
                                    if (v1_3.q0(v4) != v0_2) {
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return v0_2;
                        }
                    }
                } else {
                    return v0_2;
                }
            case 1:
                v1_11 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 2:
                v0_3 = ((com.yunke.rpa.uni.UiObject) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 3:
                v1_1 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v6_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 4:
                v1_3 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v14_9);
                return kotlin.Unit.INSTANCE;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        Object v14_15 = com.yunke.helper.script.Script.a.n();
        com.yunke.rpa.uni.UiObject v0_4 = v0_3.getText();
        com.yunke.rpa.uni.UiObject v1_7 = new StringBuilder();
        v1_7.append("相册点击");
        v1_7.append(v0_4);
        com.yunke.util.j.a(v14_15, v1_7.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object r0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$q)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$q(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$q) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$q) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$q) p7).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.c = 1;
            if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_2) != v1_1) {
                v0_2.c = 2;
                if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                    v0_2.c = 3;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object s0(kotlin.coroutines.Continuation p4)
    {
        if (this.e.length() != 0) {
            com.yunke.helper.newScript.core.StepResult$Success v4_1 = com.blankj.utilcode.util.n0.w(this.e, "title");
            String v0_0 = "";
            if (v4_1 == null) {
                v4_1 = "";
            }
            this.j = v4_1;
            com.yunke.helper.newScript.core.StepResult$Success v4_3 = com.blankj.utilcode.util.n0.w(this.e, "remark");
            if (v4_3 == null) {
                v4_3 = "";
            }
            this.k = v4_3;
            com.yunke.helper.newScript.core.StepResult$Success v4_4 = this.g;
            if ((v4_4 != null) && (!android.text.TextUtils.isEmpty(v4_4))) {
                this.k = this.g;
            }
            com.yunke.helper.newScript.core.StepResult$Success v4_9 = com.blankj.utilcode.util.n0.w(this.e, "topic");
            if (v4_9 == null) {
                v4_9 = "";
            }
            this.l = v4_9;
            com.yunke.helper.newScript.core.StepResult$Success v4_11 = com.blankj.utilcode.util.n0.w(this.e, "taskKey");
            if (v4_11 == null) {
                v4_11 = "";
            }
            this.m = v4_11;
            com.yunke.helper.newScript.core.StepResult$Success v4_14 = com.blankj.utilcode.util.n0.w(this.e, "location");
            if (v4_14 != null) {
                v0_0 = v4_14;
            }
            com.yunke.helper.newScript.core.StepResult$Success v4_18;
            this.n = v0_0;
            com.yunke.helper.newScript.core.StepResult$Success v4_17 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(this.e, com.yunke.common.net.entity.TaskEntity));
            if (v4_17 == null) {
                v4_18 = 0;
            } else {
                v4_18 = v4_17.getTui();
            }
            com.yunke.helper.newScript.core.StepResult$Success v4_19;
            this.o = v4_18;
            String v0_3 = this.m;
            if (v4_18 == null) {
                v4_19 = 0;
            } else {
                v4_19 = 1;
            }
            StringBuilder v1_6 = new StringBuilder();
            v1_6.append("任务配置解析完成: taskKey=");
            v1_6.append(v0_3);
            v1_6.append(", isAiPhoto=");
            v1_6.append(v4_19);
            this.x(v1_6.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务配置为空");
        }
    }

    private final Object t0(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$r)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$r(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$r) p18);
            int v3_14 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$r) p18).d;
            if ((v3_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$r) p18).d = (v3_14 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$r v6 = v2_1;
        int v3_1;
        Object v1_12;
        Object v1_2;
        Object v1_11 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v11 = 0;
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_11);
                v6.a = this;
                v6.d = 1;
                if (this.r0(v6) != v2_2) {
                    v3_1 = this;
                    if (v3_1.h == null) {
                        int v4_5 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.k(v4_5);
                        v6.a = v3_1;
                        v6.d = 6;
                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", 0, v6) != v2_2) {
                            v6.a = v3_1;
                            v6.d = 7;
                            if (v3_1.r0(v6) != v2_2) {
                                com.yunke.helper.script.util.WeworkScriptUtil.a.o();
                                Object v1_10 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                v6.a = v3_1;
                                v6.d = 8;
                                v1_11 = v1_10.l0(2000, v6);
                                if (v1_11 != v2_2) {
                                    v1_12 = ((com.yunke.rpa.uni.UiObject) v1_11);
                                    if (v1_12 != null) {
                                    } else {
                                        int v4_4 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "mContext");
                                        com.yunke.helper.script.util.XhsScriptUtil.a.k(v4_4);
                                        int v3_3 = v3_1.h;
                                        if (v3_3 != 0) {
                                            v11 = v3_3.getIndex();
                                        }
                                        v6.a = 0;
                                        v6.d = 9;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", v11, v6) != v2_2) {
                                            v6.d = 10;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                Object v1_19 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                                v6.d = 11;
                                                v1_11 = v1_19.l0(2000, v6);
                                                if (v1_11 != v2_2) {
                                                    v1_12 = ((com.yunke.rpa.uni.UiObject) v1_11);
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
                        } else {
                            return v2_2;
                        }
                    } else {
                        Object v1_36 = com.yunke.rpa.api.By.a.z("发布");
                        v6.a = v3_1;
                        v6.d = 2;
                        v1_11 = v1_36.l0(2000, v6);
                        if (v1_11 != v2_2) {
                            Object v1_37 = ((com.yunke.rpa.uni.UiObject) v1_11);
                            if (v1_37 == null) {
                                v1_2 = 0;
                                if (v1_2 != null) {
                                } else {
                                    int v4_2;
                                    int v4_0 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
                                    com.yunke.helper.script.util.XhsScriptUtil.a.k(v4_0);
                                    int v4_1 = v3_1.h;
                                    if (v4_1 == 0) {
                                        v4_2 = 0;
                                    } else {
                                        v4_2 = v4_1.getIndex();
                                    }
                                    v6.a = v3_1;
                                    v6.d = 4;
                                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", v4_2, v6) != v2_2) {
                                        v6.a = v3_1;
                                        v6.d = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                v6.a = v3_1;
                                v6.d = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v1_37, 0, 0, v6, 2, 0) != v2_2) {
                                    v1_2 = kotlin.Unit.INSTANCE;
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
            case 1:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 2:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 3:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 4:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 5:
            case 7:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 6:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 8:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_11);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v1_12 == null) {
            return new com.yunke.helper.newScript.core.StepResult$Failed("获取界面异常");
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("已进入相册选择页");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object u0(com.yunke.common.net.entity.XhsSmartEntity p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$t)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$t(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$t) p20);
            String v3_37 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$t) p20).e;
            if ((v3_37 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$t) p20).e = (v3_37 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$t v6_0 = v2_1;
        String v3_20;
        Object v9_0;
        String v3_11;
        String v3_2;
        String v3_16;
        Object v1_8;
        int v14_0;
        Object v1_22;
        int v5_1;
        Object v1_27;
        String v3_13;
        Object v1_14;
        Object v1_7 = v6_0.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.e) {
            case 0:
                String v3_1;
                kotlin.ResultKt.throwOnFailure(v1_7);
                String v3_47 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_47, "mContext");
                com.yunke.helper.script.util.XhsScriptUtil.a.i(v3_47);
                String v3_0 = this.h;
                if (v3_0 == null) {
                    v3_1 = 0;
                } else {
                    v3_1 = v3_0.getIndex();
                }
                v6_0.a = this;
                v6_0.b = p19;
                v6_0.e = 1;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", v3_1, v6_0) != v2_2) {
                    v3_2 = p19;
                    v5_1 = this;
                    v6_0.a = v3_2;
                    v6_0.b = 0;
                    v6_0.e = 2;
                    if (v5_1.r0(v6_0) != v2_2) {
                        v6_0.a = v3_2;
                        v6_0.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                            Object v1_6 = com.yunke.rpa.api.By.a.z("发布");
                            v6_0.a = v3_2;
                            v6_0.e = 4;
                            v1_7 = v1_6.l0(2000, v6_0);
                            if (v1_7 != v2_2) {
                                v1_8 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                if (v1_8 != null) {
                                    String v3_4 = v1_8;
                                    Object v1_13 = v3_2;
                                    if (v3_4 == null) {
                                        v14_0 = 2000;
                                        String v3_6 = com.yunke.rpa.api.By.a.R0("写文字");
                                        v6_0.a = v1_13;
                                        v6_0.e = 11;
                                        String v3_7 = v3_6.l0(2000, v6_0);
                                        if (v3_7 != v2_2) {
                                            v9_0 = v1_13;
                                            v1_7 = v3_7;
                                            String v3_9 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                            if (v3_9 == null) {
                                                v1_14 = 0;
                                                if (v1_14 != null) {
                                                    v6_0.a = v9_0;
                                                    v6_0.e = 13;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                                                        v1_27 = v9_0;
                                                        String v4_9 = (com.blankj.utilcode.util.g1.i() / 2);
                                                        int v5_7 = (com.blankj.utilcode.util.g1.g() / 2);
                                                        v6_0.a = v1_27;
                                                        v6_0.e = 14;
                                                        int v8_3 = v6_0;
                                                        v6_0 = v8_3;
                                                        if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_9, v5_7, 0, 0, v8_3, 8, 0) != v2_2) {
                                                            v3_20 = v1_27;
                                                            v6_0.a = v3_20;
                                                            v6_0.e = 15;
                                                            if (kotlinx.coroutines.DelayKt.delay(v14_0, v6_0) != v2_2) {
                                                                Object v1_31 = com.yunke.rpa.api.By.a.q("EditText");
                                                                v6_0.a = v3_20;
                                                                v6_0.e = 16;
                                                                v1_7 = v1_31.l0(1000, v6_0);
                                                                if (v1_7 != v2_2) {
                                                                    Object v1_32 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                    if (v1_32 != null) {
                                                                        String v3_21;
                                                                        if (android.text.TextUtils.isEmpty(v3_20.getRemark())) {
                                                                            String v4_14 = v3_20.getGimmick();
                                                                            if (v4_14 != null) {
                                                                                v3_21 = v4_14;
                                                                            } else {
                                                                                v3_21 = v3_20.getTitle();
                                                                            }
                                                                        } else {
                                                                            v3_21 = v3_20.getRemark();
                                                                        }
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_21, "if (!TextUtils.isEmpty(e…y.gimmick ?: entity.title");
                                                                        v1_32.K0(v3_21, 0);
                                                                        v6_0.a = 0;
                                                                        v6_0.e = 17;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v14_0, v6_0) != v2_2) {
                                                                            Object v1_38 = com.yunke.rpa.api.By.a.q("TextView").n0("下一步");
                                                                            v6_0.e = 18;
                                                                            v1_7 = v1_38.l0(1000, v6_0);
                                                                            if (v1_7 != v2_2) {
                                                                                String v3_27 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                                if ((v3_27 != null) && (v3_27.H())) {
                                                                                    v6_0.e = 19;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_27, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                                        v6_0.e = 20;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v2_2) {
                                                                                            return "";
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    return "暂未找到下一步按钮";
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return "查找输入框失败";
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
                                                    return "没有找到发布按钮";
                                                }
                                            } else {
                                                v6_0.a = v9_0;
                                                v6_0.e = 12;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_9, 0, 0, v6_0, 2, 0) != v2_2) {
                                                    v3_11 = v9_0;
                                                    v1_14 = kotlin.Unit.INSTANCE;
                                                    v9_0 = v3_11;
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        v6_0.a = v1_13;
                                        v6_0.e = 7;
                                        v14_0 = 2000;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_4, 0, 0, v6_0, 2, 0) != v2_2) {
                                            v3_13 = v1_13;
                                            v6_0.a = v3_13;
                                            v6_0.e = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(v14_0, v6_0) != v2_2) {
                                                Object v1_21 = com.yunke.rpa.api.By.a.R0("写文字");
                                                v6_0.a = v3_13;
                                                v6_0.e = 9;
                                                v1_7 = v1_21.l0(v14_0, v6_0);
                                                if (v1_7 != v2_2) {
                                                    v9_0 = v3_13;
                                                    String v3_15 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                    if (v3_15 == null) {
                                                        v1_22 = 0;
                                                        if (v1_22 != null) {
                                                        } else {
                                                            return "没有找到写文字";
                                                        }
                                                    } else {
                                                        v6_0.a = v9_0;
                                                        v6_0.e = 10;
                                                        if (com.yunke.rpa.uni.UiObject.B(v3_15, 0, 0, v6_0, 2, 0) != v2_2) {
                                                            v3_16 = v9_0;
                                                            v1_22 = kotlin.Unit.INSTANCE;
                                                            v9_0 = v3_16;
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
                                    v6_0.a = v3_2;
                                    v6_0.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                        Object v1_12 = com.yunke.rpa.api.By.a.z("发布");
                                        v6_0.a = v3_2;
                                        v6_0.e = 6;
                                        v1_7 = v1_12.l0(2000, v6_0);
                                        if (v1_7 != v2_2) {
                                            v1_8 = ((com.yunke.rpa.uni.UiObject) v1_7);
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
            case 1:
                v3_2 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 2:
                v3_2 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                v3_2 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 4:
                v3_2 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 5:
                v3_2 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 6:
                v3_2 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 7:
                v3_13 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_0 = 2000;
                break;
            case 8:
                v3_13 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_0 = 2000;
                break;
            case 9:
                v3_13 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_0 = 2000;
                break;
            case 10:
                v3_16 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_0 = 2000;
                break;
            case 11:
                String v3_35 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v9_0 = v3_35;
                v14_0 = 2000;
                break;
            case 12:
                v3_11 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_0 = 2000;
                break;
            case 13:
                String v3_32 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v1_27 = v3_32;
                v14_0 = 2000;
                break;
            case 14:
                v3_20 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_0 = 2000;
                break;
            case 15:
                v3_20 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_0 = 2000;
                break;
            case 16:
                v3_20 = ((com.yunke.common.net.entity.XhsSmartEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_0 = 2000;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 19:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_7);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final void v0(String p19, com.yunke.repository.db.table.AppInstanceModel p20)
    {
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p19))) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 66);
            Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v3_2.setType("publish_xhs_note");
            v3_2.setDuration(0);
            v3_2.setTarget("");
            v3_2.setContent(p19);
            v3_2.setAssId("");
            if (p20 != null) {
                v3_2.setThirdUserId(p20.getAccount());
                v3_2.setThirdUserId(p20.getName());
            }
            v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v3_2));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
            return;
        } else {
            return;
        }
    }

    static synthetic void w0(com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.v0(p1, p2);
        return;
    }

    private final Object x0(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$u)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$u(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$u) p10);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$u) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$u) p10).c = (v1_2 - -2147483648);
            }
        }
        Object v10_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            if (!this.h0()) {
                v0_2.c = 1;
                v10_1 = this.k0(v0_2);
                if (v10_1 != v1_1) {
                    if (((Boolean) v10_1).booleanValue()) {
                        Object v10_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("绑定手机号");
                        v0_2.c = 2;
                        v10_1 = v10_9.l0(2000, v0_2);
                        if (v10_1 != v1_1) {
                            if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                                Object v10_15 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("根据国家法律规定，必须绑定手机号才能继续");
                                v0_2.c = 3;
                                v10_1 = v10_15.l0(500, v0_2);
                                if (v10_1 != v1_1) {
                                    if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                                        v0_2.c = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                                            return v1_1;
                                        }
                                    } else {
                                        return new com.yunke.helper.newScript.core.StepResult$Failed("请绑定手机号后重试");
                                    }
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("请绑定手机号后重试");
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("发布失败");
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v10_1);
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final void y0(String p5, boolean p6)
    {
        android.app.Application v6_1;
        if (p6 == null) {
            v6_1 = -1;
        } else {
            v6_1 = 3;
        }
        android.app.Application v6_3 = com.yunke.util.GsonUtils.a.d(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p5).doStatus(v6_1));
        android.content.Intent v1_3 = new android.content.Intent();
        v1_3.putExtra("type", 2);
        v1_3.putExtra("body", v6_3);
        v1_3.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v1_3);
        com.yunke.helper.task.TaskId.clearNewTask(p5);
        return;
    }

    private final void z0()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_3);
        v2_1.append("任务");
        v0_1.j(v2_1.toString());
        return;
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        void v0_4;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$s)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$s(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$s) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$s) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$s) p5).d = (v1_2 - -2147483648);
            }
        }
        void v0_2;
        kotlin.Unit v5_1 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_4.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_4.a = this;
            v0_4.d = 1;
            if (super.A(v0_4) != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        v0_2.z0();
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$f(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("启动小红书并进入相册选择页", new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$g(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("选择内容（AI配图或普通图片/视频）", new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$h(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("设置发布页内容", new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$i(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("添加位置", new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$j(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v6_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic;
        v6_1("发布作品", new com.yunke.helper.newScript.wechat.SyncXhsPublishingWorksScript$k(this, 0), 0, 0, 0, 0, 60, 0);
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {v1_1, v6_1}));
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.XhsNodes.a;
        int v1_2 = v0_0.d();
        com.yunke.helper.newScript.core.PageNode v2 = v0_0.a();
        java.util.List v0_2 = v0_0.c();
        com.yunke.helper.newScript.core.PageNode[] v3_1 = new com.yunke.helper.newScript.core.PageNode[3];
        v3_1[0] = v1_2;
        v3_1[1] = v2;
        v3_1[2] = v0_2;
        return kotlin.collections.CollectionsKt.listOf(v3_1);
    }

    protected String v()
    {
        return this.i;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p6, kotlin.coroutines.Continuation p7)
    {
        java.util.List v7_0 = (p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Success);
        if (v7_0 == null) {
            if ((p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) {
                this.y0(this.m, 0);
            }
        } else {
            this.y0(this.m, 1);
            this.v0(this.e, this.h);
        }
        java.util.List v7_1;
        kotlin.Unit v6_3 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v6_3.setType("172");
        v6_3.setCount(1);
        int v1_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v1_3.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getXHSPlatform());
        v1_3.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!this.h0()) {
            if (v7_0 == null) {
                v7_1 = 3;
            } else {
                v7_1 = 1;
            }
        } else {
            v7_1 = 2;
        }
        v1_3.setStatus(v7_1);
        java.util.List v7_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v7_3.setType(1);
        String v0_2 = com.blankj.utilcode.util.n0.w(this.e, "remark");
        String v2_4 = "";
        if (v0_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "JsonUtils.getString(taskConfig, \"remark\") ?: \"\"");
        } else {
            v0_2 = "";
        }
        StringBuilder v3_1 = this.g;
        if ((v3_1 != null) && (!android.text.TextUtils.isEmpty(v3_1))) {
            v0_2 = this.g;
        }
        StringBuilder v3_4 = com.blankj.utilcode.util.n0.w(this.e, "topic");
        if (v3_4 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "JsonUtils.getString(taskConfig, \"topic\") ?: \"\"");
            v2_4 = v3_4;
        }
        if ((!android.text.TextUtils.isEmpty(v2_4)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", v2_4))) {
            StringBuilder v3_9 = new StringBuilder();
            v3_9.append(v0_2);
            v3_9.append("#");
            v3_9.append(v2_4);
            v0_2 = v3_9.toString();
        }
        v7_3.setContent(v0_2);
        v1_3.setContents(kotlin.collections.CollectionsKt.listOf(v7_3));
        v6_3.setInfo(v1_3);
        com.yunke.helper.task.TaskId.putStatsCountModel(v6_3);
        return kotlin.Unit.INSTANCE;
    }
}
