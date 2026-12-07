package com.yunke.helper.newScript.wechat;
public final class SyncWechatPublishVideoAccountScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int o = 8;
    private final String e;
    private final int f;
    private final String g;
    private final boolean h;
    private final com.yunke.repository.db.table.AppInstanceModel i;
    private final String j;
    private String k;
    private String l;
    private String m;
    private int n;

    static SyncWechatPublishVideoAccountScript()
    {
        return;
    }

    public SyncWechatPublishVideoAccountScript()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public SyncWechatPublishVideoAccountScript(String p2, int p3, String p4, boolean p5, com.yunke.repository.db.table.AppInstanceModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskConfig");
        this.e = p2;
        this.f = p3;
        this.g = p4;
        this.h = p5;
        this.i = p6;
        this.j = "微信视频号发布任务";
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = 1;
        return;
    }

    public synthetic SyncWechatPublishVideoAccountScript(String p3, int p4, String p5, boolean p6, com.yunke.repository.db.table.AppInstanceModel p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p3 = "";
        }
        if ((p8 & 2) != 0) {
            p4 = 1;
        }
        if ((p8 & 4) != 0) {
            p5 = "";
        }
        if ((p8 & 8) != 0) {
            p6 = 1;
        }
        if ((p8 & 16) != 0) {
            p7 = 0;
        }
        this(p3, p4, p5, p6, p7);
        return;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.d0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.e0(p1);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h0(p1);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    public static final synthetic Object V(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    public static final synthetic Object W(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    public static final synthetic Object Y(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.r0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s0(p1);
    }

    private final Object b0(kotlin.coroutines.Continuation p2)
    {
        if (com.yunke.helper.script.util.WechatScriptUtil.a.h0()) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("返回首页失败");
        }
    }

    private final boolean c0()
    {
        boolean v0_1 = com.yunke.helper.script.Script.a.h();
        if (v0_1) {
            this.p0(this.m, 0);
        }
        return v0_1;
    }

    private final Object d0(kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$a)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$a(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$a) p22);
            int v3_16 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$a) p22).g;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$a) p22).g = (v3_16 - -2147483648);
            }
        }
        Object v6_0 = v2_1;
        int v3_3;
        com.yunke.helper.newScript.core.StepResult$Failed v7_3;
        int v3_5;
        int v3_13;
        com.yunke.helper.newScript.core.StepResult$Failed v1_12;
        int v3_14;
        StringBuilder v22_1;
        com.yunke.helper.newScript.core.StepResult$Failed v7_8;
        int v5_2;
        int v5_3;
        int v4_8;
        int v4_7;
        com.yunke.helper.newScript.core.StepResult$Failed v1_5 = v6_0.e;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v10_1 = 100;
        StringBuilder v12_2 = 1;
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                com.yunke.helper.newScript.core.StepResult$Failed v1_32 = this.n;
                int v3_17 = new StringBuilder();
                v3_17.append("选择视频，数量: ");
                v3_17.append(v1_32);
                this.x(v3_17.toString());
                v6_0.a = v1_32;
                v6_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_3) {
                    v3_14 = v1_32;
                    v6_0.a = v3_14;
                    v6_0.g = 2;
                    v1_5 = com.yunke.helper.script.util.WechatChattingManager.a.A(v6_0);
                    if (v1_5 != v2_3) {
                        int v15_3 = v3_14;
                        int v3_22 = ((com.yunke.rpa.uni.UiObject) v1_5);
                        if (v3_22 == 0) {
                            v3_3 = v15_3;
                            com.yunke.helper.newScript.core.StepResult$Failed v1_11 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                            v6_0.a = v3_3;
                            v6_0.g = 8;
                            v1_5 = v1_11.l0(100, v6_0);
                            if (v1_5 != v2_3) {
                                v1_12 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                if (v1_12 != null) {
                                    v4_7 = v1_12.p();
                                    v5_2 = 0;
                                    while (v5_2 < v4_7) {
                                        int v15_1;
                                        com.yunke.helper.newScript.core.StepResult$Failed v7_1 = v1_12.o(v5_2);
                                        if (v7_1 == null) {
                                            v15_1 = 0;
                                        } else {
                                            v15_1 = v7_1.N(com.yunke.rpa.api.By.a.q("CheckBox"));
                                        }
                                        if (v15_1 == 0) {
                                            v7_3 = v10_1;
                                            v22_1 = v12_2;
                                        } else {
                                            com.yunke.helper.newScript.core.StepResult$Failed v7_5 = com.yunke.helper.script.Script.a.n();
                                            String v8_3 = v15_1.n();
                                            v22_1 = v12_2;
                                            StringBuilder v12_1 = new StringBuilder();
                                            v12_1.append("checkBox.checked() ");
                                            v12_1.append(v8_3);
                                            com.yunke.util.j.a(v7_5, v12_1.toString());
                                            if (v15_1.n()) {
                                                if (v3_3 > 0) {
                                                    v7_3 = 100;
                                                } else {
                                                    com.yunke.helper.newScript.core.StepResult$Failed v1_20 = com.yunke.rpa.api.By.a.q("Button").r0("下一步");
                                                    v6_0.d = 0;
                                                    v6_0.g = 11;
                                                    v1_5 = v1_20.l0(100, v6_0);
                                                    if (v1_5 != v2_3) {
                                                        int v3_10 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                        if (v3_10 == 0) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "选择完成");
                                                            v6_0.g = 13;
                                                            if (kotlinx.coroutines.DelayKt.delay(2500, v6_0) != v2_3) {
                                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        } else {
                                                            v6_0.g = 12;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6_0, 3, 0) != v2_3) {
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_3;
                                                    }
                                                }
                                            } else {
                                                v6_0.d = v1_12;
                                                v6_0.a = v3_3;
                                                v6_0.b = v5_2;
                                                v6_0.c = v4_7;
                                                v6_0.g = 9;
                                                Object v18 = v6_0;
                                                if (com.yunke.rpa.uni.UiObject.B(v15_1, 0, 0, v18, 3, 0) != v2_3) {
                                                    v5_3 = v3_3;
                                                    v3_5 = v4_7;
                                                    v4_8 = v5_2;
                                                    v7_8 = v1_12;
                                                    v6_0 = v18;
                                                    v6_0.d = v7_8;
                                                    v6_0.a = v5_3;
                                                    v6_0.b = v4_8;
                                                    v6_0.c = v3_5;
                                                    v6_0.g = 10;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_3) {
                                                        com.yunke.helper.newScript.core.StepResult$Failed v1_17 = (v5_3 - 1);
                                                        int v5_5 = com.yunke.helper.script.Script.a.n();
                                                        String v8_6 = new StringBuilder();
                                                        v8_6.append("Decremented count: ");
                                                        v8_6.append(v1_17);
                                                        com.yunke.util.j.a(v5_5, v8_6.toString());
                                                        v5_2 = v4_8;
                                                        v4_7 = v3_5;
                                                        v3_3 = v1_17;
                                                        v1_12 = v7_8;
                                                    } else {
                                                        return v2_3;
                                                    }
                                                } else {
                                                    return v2_3;
                                                }
                                            }
                                        }
                                    }
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("相册选择失败");
                                } else {
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到相册列表");
                                }
                            } else {
                                return v2_3;
                            }
                        } else {
                            v6_0.a = v15_3;
                            v6_0.g = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v3_22, 0, 0, v6_0, 3, 0) != v2_3) {
                                v3_13 = v15_3;
                                v6_0.a = v3_13;
                                v6_0.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_3) {
                                    int v4_0 = com.yunke.common.b.b();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "getSaveDownFile()");
                                    com.yunke.helper.newScript.core.StepResult$Failed v1_4 = com.yunke.rpa.api.By.a.R0(v4_0).m("TextView");
                                    v6_0.a = v3_13;
                                    v6_0.g = 5;
                                    v1_5 = v1_4.l0(500, v6_0);
                                    if (v1_5 != v2_3) {
                                        int v15_0 = v3_13;
                                        int v3_2 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                        if (v3_2 != 0) {
                                            v6_0.a = v15_0;
                                            v6_0.g = 6;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_2, 0, 0, v6_0, 3, 0) == v2_3) {
                                                return v2_3;
                                            }
                                        }
                                        v3_3 = v15_0;
                                        v6_0.a = v3_3;
                                        v6_0.g = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_3) {
                                        } else {
                                            return v2_3;
                                        }
                                    } else {
                                        return v2_3;
                                    }
                                } else {
                                    return v2_3;
                                }
                            } else {
                                return v2_3;
                            }
                        }
                    } else {
                        return v2_3;
                    }
                } else {
                    return v2_3;
                }
            case 1:
                v3_14 = v6_0.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 2:
                v3_14 = v6_0.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                v3_13 = v6_0.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                v3_13 = v6_0.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
                v3_13 = v6_0.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                v3_3 = v6_0.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 7:
                v3_3 = v6_0.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 8:
                v3_3 = v6_0.a;
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 9:
                v3_5 = v6_0.c;
                v4_8 = v6_0.b;
                v5_3 = v6_0.a;
                v7_8 = ((com.yunke.rpa.uni.UiObject) v6_0.d);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v22_1 = 1;
                break;
            case 10:
                v3_5 = v6_0.c;
                v4_8 = v6_0.b;
                v5_3 = v6_0.a;
                v7_8 = ((com.yunke.rpa.uni.UiObject) v6_0.d);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v22_1 = 1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v5_2++;
        v12_2 = v22_1;
        v10_1 = v7_3;
    }

    private final Object e0(kotlin.coroutines.Continuation p42)
    {
        String v2_1;
        if (!(p42 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$b)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$b(this, p42);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$b) p42);
            int v3_16 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$b) p42).d;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$b) p42).d = (v3_16 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$b v6 = v2_1;
        com.yunke.helper.newScript.core.StepResult$Failed v1_15;
        com.yunke.helper.newScript.core.StepResult$Failed v1_2;
        int v3_13;
        com.yunke.helper.newScript.core.StepResult$Failed v1_7;
        com.yunke.helper.newScript.core.StepResult$Failed v1_6 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                this.x("点击发表视频...");
                v6.a = this;
                v6.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                    v3_13 = this;
                    com.yunke.helper.newScript.core.StepResult$Failed v1_34 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发表视频", 0, 0, 0, 1000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097134, 0);
                    if ((v1_34 != null) && (v1_34.length() != 0)) {
                        v3_13.x("找到发表视频文本，尝试点击");
                        v6.a = v3_13;
                        v6.d = 2;
                        v1_6 = v3_13.j0(v6);
                        if (v1_6 != v2_2) {
                            com.yunke.helper.newScript.core.StepResult$Failed v1_38 = ((com.yunke.rpa.uni.UiObject) v1_6);
                            if (v1_38 == null) {
                                v1_2 = 0;
                                if (v1_2 != null) {
                                    v6.a = 0;
                                    v6.d = 8;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                        com.yunke.helper.newScript.core.StepResult$Failed v1_22 = com.yunke.rpa.api.By.a.q("TextView").n0("需完成微信支付实名或者企业机构认证后才可以发表");
                                        v6.d = 9;
                                        v1_6 = v1_22.l0(500, v6);
                                        if (v1_6 != v2_2) {
                                            if (((com.yunke.rpa.uni.UiObject) v1_6) == null) {
                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                            } else {
                                                return new com.yunke.helper.newScript.core.StepResult$Failed("需完成微信支付实名或者企业机构认证后才可以发表");
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.helper.newScript.core.StepResult$Failed v1_5 = com.yunke.rpa.api.By.a.q("TextView").n0("发表视频");
                                    v6.a = 0;
                                    v6.d = 4;
                                    v1_6 = v1_5.l0(1000, v6);
                                    if (v1_6 != v2_2) {
                                        int v3_3 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                        if (v3_3 == 0) {
                                            v1_7 = 0;
                                            if (v1_7 != null) {
                                            } else {
                                                return new com.yunke.helper.newScript.core.StepResult$Failed("未找到发表视频按钮");
                                            }
                                        } else {
                                            v6.d = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_3, 0, 0, v6, 3, 0) != v2_2) {
                                                v1_7 = kotlin.Unit.INSTANCE;
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                                v6.a = v3_13;
                                v6.d = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v1_38, 0, 0, v6, 3, 0) != v2_2) {
                                    v1_2 = kotlin.Unit.INSTANCE;
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.newScript.core.StepResult$Failed v1_14 = com.yunke.rpa.api.By.a.q("TextView").n0("发表视频");
                        v6.a = 0;
                        v6.d = 6;
                        v1_6 = v1_14.l0(1000, v6);
                        if (v1_6 != v2_2) {
                            int v3_7 = ((com.yunke.rpa.uni.UiObject) v1_6);
                            if (v3_7 == 0) {
                                v1_15 = 0;
                                if (v1_15 != null) {
                                } else {
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到发表视频按钮");
                                }
                            } else {
                                v6.d = 7;
                                if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v6, 3, 0) != v2_2) {
                                    v1_15 = kotlin.Unit.INSTANCE;
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_13 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 2:
                v3_13 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object f0(kotlin.coroutines.Continuation p10)
    {
        String v0_5;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$n)) {
            v0_5 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$n(this, p10);
        } else {
            v0_5 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$n) p10);
            long v1_8 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$n) p10).d;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$n) p10).d = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$n v4 = v0_5;
        long v1_6;
        com.yunke.helper.newScript.core.StepResult$Failed v10_20;
        com.yunke.helper.newScript.core.StepResult$Failed v10_1;
        com.yunke.helper.newScript.core.StepResult$Failed v10_11 = v4.b;
        String v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v10_11);
                this.x("进入相册选择页...");
                v4.a = this;
                v4.d = 1;
                if (this.s0(v4) != v0_3) {
                    v1_6 = this;
                    com.yunke.helper.newScript.core.StepResult$Failed v10_17 = com.yunke.rpa.api.By.a.q("TextView").n0("从相册选择");
                    v4.a = v1_6;
                    v4.d = 2;
                    v10_11 = v10_17.l0(100, v4);
                    if (v10_11 != v0_3) {
                        com.yunke.helper.newScript.core.StepResult$Failed v10_18 = ((com.yunke.rpa.uni.UiObject) v10_11);
                        if (v10_18 != null) {
                            com.yunke.helper.newScript.core.StepResult$Failed v10_19 = v10_18.u0();
                            if (v10_19 != null) {
                                v4.a = v1_6;
                                v4.d = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v10_19, 0, 0, v4, 3, 0) != v0_3) {
                                    v10_20 = kotlin.Unit.INSTANCE;
                                    if (v10_20 != null) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("选择视频...");
                                        v4.a = 0;
                                        v4.d = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_3) {
                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                        } else {
                                        }
                                    } else {
                                        com.yunke.helper.newScript.core.StepResult$Failed v10_24 = com.yunke.rpa.api.By.a.q("TextView").n0("相册");
                                        v4.a = 0;
                                        v4.d = 4;
                                        v10_11 = v10_24.l0(1000, v4);
                                        if (v10_11 != v0_3) {
                                            long v1_15 = ((com.yunke.rpa.uni.UiObject) v10_11);
                                            if (v1_15 == 0) {
                                                v10_1 = 0;
                                                if (v10_1 != null) {
                                                } else {
                                                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到相册选择按钮");
                                                }
                                            } else {
                                                v4.d = 5;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_15, 0, 0, v4, 3, 0) != v0_3) {
                                                    v10_1 = kotlin.Unit.INSTANCE;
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
                        v10_20 = 0;
                    } else {
                    }
                } else {
                }
            case 1:
                v1_6 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_11);
                break;
            case 2:
                v1_6 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_11);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v10_11);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v10_11);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v10_11);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v10_11);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_3;
    }

    private final Object g0(kotlin.coroutines.Continuation p32)
    {
        String v2_1;
        if (!(p32 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$o)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$o(this, p32);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$o) p32);
            Object v3_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$o) p32).c;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$o) p32).c = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v1_1 = v2_1.a;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v4_0 = v2_1.c;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            this.x("进入我的页面...");
            com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 100, 0, 0, 0, 0, 0, 0, "需要点击‘我’按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2095082, 0);
            v2_1.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) == v3_1) {
                return v3_1;
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v1_1);
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object h0(kotlin.coroutines.Continuation p15)
    {
        String v0_6;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$p)) {
            v0_6 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$p(this, p15);
        } else {
            v0_6 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$p) p15);
            com.yunke.helper.newScript.core.StepResult$Failed v1_23 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$p) p15).d;
            if ((v1_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$p) p15).d = (v1_23 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$p v4 = v0_6;
        com.yunke.helper.newScript.core.StepResult$Failed v1_14;
        com.yunke.helper.newScript.core.StepResult$Failed v1_4;
        com.yunke.helper.newScript.core.StepResult$Failed v15_6 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v12 = 1;
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_6);
                this.x("进入视频号主页...");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查找视频号");
                v4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                    com.yunke.helper.newScript.core.StepResult$Failed v15_41 = com.yunke.rpa.api.By.a;
                    com.yunke.helper.newScript.core.StepResult$Failed v1_28 = com.yunke.rpa.uni.BySelector.G(v15_41.q("TextView").n0("视频号").w0(v12), 0, v12, 0);
                    if ((v1_28 != null) && (!v1_28.isEmpty())) {
                        com.yunke.helper.newScript.core.StepResult$Failed v1_30 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v1_28));
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_30, 0, 0, v4, 3, 0) != v0_1) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击视频号按钮");
                            v4.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                            } else {
                                return v0_1;
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        java.util.List v13 = com.yunke.rpa.uni.BySelector.G(v15_41.q("TextView").n0("视频号和公众号").w0(v12), 0, v12, 0);
                        if ((v13 != null) && (!v13.isEmpty())) {
                            com.yunke.helper.newScript.core.StepResult$Failed v1_3 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v13));
                            v4.a = v13;
                            v4.d = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 3, 0) != v0_1) {
                                v1_4 = v13;
                                com.yunke.helper.newScript.core.StepResult$Failed v15_5 = com.yunke.helper.script.Script.a.n();
                                com.yunke.helper.newScript.core.StepResult$Failed v1_5 = v1_4.size();
                                int v2_2 = new StringBuilder();
                                v2_2.append("点击视频号和公众号");
                                v2_2.append(v1_5);
                                com.yunke.util.j.a(v15_5, v2_2.toString());
                                v4.a = 0;
                                v4.d = 5;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            com.yunke.helper.newScript.core.StepResult$Failed v15_13 = v15_41.q("TextView").n0("作品").w0(1).F(2000);
                            if ((v15_13 != null) && (!v15_13.isEmpty())) {
                                com.yunke.helper.newScript.core.StepResult$Failed v1_11 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v15_13));
                                v4.a = v15_13;
                                v4.d = 6;
                                if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 3, 0) != v0_1) {
                                    v1_14 = v15_13;
                                    v4.a = v1_14;
                                    v4.d = 7;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                        com.yunke.helper.newScript.core.StepResult$Failed v15_17 = com.yunke.helper.script.Script.a.n();
                                        com.yunke.helper.newScript.core.StepResult$Failed v1_15 = v1_14.size();
                                        int v2_6 = new StringBuilder();
                                        v2_6.append("点击作品");
                                        v2_6.append(v1_15);
                                        com.yunke.util.j.a(v15_17, v2_6.toString());
                                        com.yunke.helper.newScript.core.StepResult$Failed v15_21 = com.yunke.rpa.api.By.a.q("TextView").n0("视频号").w0(1);
                                        v4.a = 0;
                                        v4.d = 8;
                                        v15_6 = v15_21.l0(2000, v4);
                                        if (v15_6 != v0_1) {
                                            com.yunke.helper.newScript.core.StepResult$Failed v1_19 = ((com.yunke.rpa.uni.UiObject) v15_6);
                                            if (v1_19 != null) {
                                                v4.d = 9;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_19, 0, 0, v4, 3, 0) != v0_1) {
                                                    v4.d = 10;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                    } else {
                                                        return v0_1;
                                                    }
                                                } else {
                                                    return v0_1;
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("没找到作品里面的视频号");
                                                return new com.yunke.helper.newScript.core.StepResult$Failed("没找到作品里面的视频号");
                                            }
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
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("暂未开通视频号");
                                return new com.yunke.helper.newScript.core.StepResult$Failed("暂未开通视频号");
                            }
                        }
                    }
                } else {
                    return v0_1;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 4:
                v1_4 = ((java.util.List) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_6);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            case 6:
                v1_14 = ((java.util.List) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 7:
                v1_14 = ((java.util.List) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v15_6);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object i0(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$q)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$q(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$q) p9);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$q) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$q) p9).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$q v4 = v0_3;
        Object v9_10;
        Object v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v9_1);
                this.x("进入视频编辑页...");
                v4.c = 1;
                if (this.s0(v4) != v0_1) {
                    v4.c = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                        Object v9_9 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成");
                        v4.c = 3;
                        v9_1 = v9_9.l0(500, v4);
                        if (v9_1 != v0_1) {
                            v9_10 = ((com.yunke.rpa.uni.UiObject) v9_1);
                            if (v9_10 != null) {
                                Object v1_7 = v9_10;
                                if (v1_7 == null) {
                                    v4.c = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(2500, v4) != v0_1) {
                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                    } else {
                                    }
                                } else {
                                    v4.c = 5;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_1) {
                                    } else {
                                    }
                                }
                            } else {
                                Object v9_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("完成");
                                v4.c = 4;
                                v9_1 = v9_13.l0(500, v4);
                                if (v9_1 != v0_1) {
                                    v9_10 = ((com.yunke.rpa.uni.UiObject) v9_1);
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v9_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v9_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v9_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v9_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v9_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v9_1);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object j0(kotlin.coroutines.Continuation p11)
    {
        boolean v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$r)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$r(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$r) p11);
            int v1_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$r) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$r) p11).f = (v1_2 - -2147483648);
            }
        }
        int v1_4;
        java.util.List v2_5;
        boolean v0_4;
        java.util.List v2_2;
        Object v11_2 = v0_2.d;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            Object v11_4 = com.yunke.rpa.api.By.a.z("头像");
            v0_2.a = this;
            v0_2.f = 1;
            v11_2 = v11_4.l0(100, v0_2);
            if (v11_2 != v1_1) {
                v2_2 = this;
                Object v11_5 = ((com.yunke.rpa.uni.UiObject) v11_2);
                if (v11_5 != null) {
                    v2_2.x("找到头像");
                    Object v11_6 = v11_5.l();
                    int v6_2 = com.blankj.utilcode.util.g1.i();
                    com.yunke.rpa.uni.BySelector v7_2 = com.yunke.rpa.api.By.a.q("androidx.appcompat.app.a").v("视频");
                    v0_2.a = v2_2;
                    v0_2.b = v11_6;
                    v0_2.c = v6_2;
                    v0_2.f = 2;
                    boolean v0_3 = v7_2.l0(200, v0_2);
                    if (v0_3 != v1_1) {
                        v2_5 = v11_6;
                        v11_2 = v0_3;
                        v0_4 = v2_2;
                        v1_4 = v6_2;
                        Object v11_9 = ((com.yunke.rpa.uni.UiObject) v11_2);
                        if (v11_9 != null) {
                            v0_4.x("找到视频");
                            Object v11_13 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").h(v2_5.left, v2_5.bottom, ((v1_4 * 2) / 3), v11_9.l().top), 0, 1, 0);
                            if ((v11_13 != null) && (!v11_13.isEmpty())) {
                                return kotlin.collections.CollectionsKt.last(v11_13);
                            }
                        }
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_4 = v0_2.c;
                    v2_5 = ((android.graphics.Rect) v0_2.b);
                    v0_4 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_2);
                }
            }
        }
        return 0;
    }

    private final Object k0(kotlin.coroutines.Continuation p6)
    {
        if (this.e.length() != 0) {
            com.yunke.helper.newScript.core.StepResult$Success v6_1 = com.blankj.utilcode.util.n0.w(this.e, "topic");
            String v0_0 = "";
            if (v6_1 == null) {
                v6_1 = "";
            }
            this.k = v6_1;
            com.yunke.helper.newScript.core.StepResult$Success v6_3 = com.blankj.utilcode.util.n0.w(this.e, "remark");
            if (v6_3 == null) {
                v6_3 = "";
            }
            this.l = v6_3;
            com.yunke.helper.newScript.core.StepResult$Success v6_4 = this.g;
            if ((v6_4 != null) && (!android.text.TextUtils.isEmpty(v6_4))) {
                this.l = this.g;
            }
            com.yunke.helper.newScript.core.StepResult$Success v6_9 = com.blankj.utilcode.util.n0.w(this.e, "taskKey");
            if (v6_9 != null) {
                v0_0 = v6_9;
            }
            this.m = v0_0;
            com.yunke.helper.newScript.core.StepResult$Success v6_10 = this.f;
            if (v6_10 <= 1) {
                v6_10 = 1;
            }
            this.n = v6_10;
            String v1_3 = this.k;
            String v2 = this.l;
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("任务配置解析完成: taskKey=");
            v3_1.append(v0_0);
            v3_1.append(", chooseSize=");
            v3_1.append(v6_10);
            v3_1.append(", topic=");
            v3_1.append(v1_3);
            v3_1.append(", remark=");
            v3_1.append(v2);
            this.x(v3_1.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务配置为空");
        }
    }

    private final Object l0(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$s)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$s(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$s) p10);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$s) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$s) p10).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v10_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$t v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            if (!this.h) {
                v0_2.c = 2;
                if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                    if (com.yunke.helper.script.util.WechatScriptUtil.a.k()) {
                        v0_2.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            } else {
                com.yunke.helper.newScript.core.StepResult$Success v10_3 = kotlinx.coroutines.Dispatchers.getMain();
                com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$t v2_2 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$t(0);
                v0_2.c = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v10_3, v2_2, v0_2) != v1_1) {
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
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
        if (com.yunke.helper.script.util.WechatScriptUtil.a.h0()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
        }
    }

    private final void m0(String p19, com.yunke.repository.db.table.AppInstanceModel p20)
    {
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p19))) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 66);
            Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v3_2.setType("publish_wx_channel");
            v3_2.setDuration(0);
            String v4_3 = "";
            v3_2.setTarget("");
            v3_2.setContent(p19);
            v3_2.setAssId("");
            if (p20 != null) {
                String v5_2 = p20.getAccount();
                if (v5_2 == null) {
                    v5_2 = "";
                }
                v3_2.setThirdUserId(v5_2);
                String v5_3 = p20.getName();
                if (v5_3 != null) {
                    v4_3 = v5_3;
                }
                v3_2.setThirdUserName(v4_3);
            }
            v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v3_2));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
            return;
        } else {
            return;
        }
    }

    static synthetic void n0(com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.m0(p1, p2);
        return;
    }

    private final Object o0(kotlin.coroutines.Continuation p15)
    {
        String v0_5;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$v)) {
            v0_5 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$v(this, p15);
        } else {
            v0_5 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$v) p15);
            long v1_3 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$v) p15).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$v) p15).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Failed v15_12;
        com.yunke.helper.newScript.core.StepResult$Failed v15_17;
        long v1_4;
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$v v4 = v0_5;
        com.yunke.helper.newScript.core.StepResult$Failed v15_6 = v4.b;
        String v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.d;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_6);
            this.x("发布视频...");
            com.yunke.helper.newScript.core.StepResult$Failed v15_10 = com.yunke.rpa.api.By.a.q("TextView").n0("发表");
            v4.a = this;
            v4.d = 1;
            v15_6 = v15_10.l0(500, v4);
            if (v15_6 != v0_3) {
                v1_4 = this;
                com.yunke.helper.newScript.core.StepResult$Failed v15_11 = ((com.yunke.rpa.uni.UiObject) v15_6);
                if (v15_11 == null) {
                    v15_12 = 0;
                    if (v15_12 != null) {
                        v4.a = 0;
                        v4.d = 5;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) == v0_3) {
                            return v0_3;
                        }
                    } else {
                        com.yunke.helper.newScript.core.StepResult$Failed v15_16 = com.yunke.rpa.api.By.a.q("Button").n0("发表");
                        v4.a = 0;
                        v4.d = 3;
                        v15_6 = v15_16.l0(500, v4);
                        if (v15_6 != v0_3) {
                            long v1_10 = ((com.yunke.rpa.uni.UiObject) v15_6);
                            if (v1_10 == 0) {
                                v15_17 = 0;
                                if (v15_17 != null) {
                                } else {
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到发表按钮");
                                }
                            } else {
                                v4.d = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 3, 0) != v0_3) {
                                    v15_17 = kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    }
                } else {
                    v4.a = v1_4;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v15_11, 0, 0, v4, 3, 0) != v0_3) {
                        v15_12 = kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_4 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_6);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v15_6);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v15_6);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v15_6);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v15_6);
                            }
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final void p0(String p3, boolean p4)
    {
        int v1 = -1;
        if ((!com.yunke.helper.script.Script.a.h()) && (p4 != null)) {
            v1 = 3;
        }
        StringBuilder v4_5 = new com.yunke.common.net.request.TaskCompleteBody();
        v4_5.setUserId(com.yunke.common.i.d().getUserId());
        v4_5.setTaskKey(p3);
        v4_5.setDoStatus(v1);
        String v3_5 = com.yunke.util.GsonUtils.a.d(com.yunke.common.net.d.with().O0(v4_5).execute().body());
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append("上传数据---");
        v4_3.append(v3_5);
        this.x(v4_3.toString());
        return;
    }

    private final void q0()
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

    private final Object r0(kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.newScript.core.StepResult$Failed v0_6;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$w)) {
            v0_6 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$w(this, p13);
        } else {
            v0_6 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$w) p13);
            Object v1_14 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$w) p13).e;
            if ((v1_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$w) p13).e = (v1_14 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$w v4 = v0_6;
        Object v1_10;
        String v13_33;
        String v13_29;
        int v2_3;
        Object v1_13;
        Object v1_4;
        String v13_1 = v4.c;
        com.yunke.helper.newScript.core.StepResult$Failed v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                this.x("设置描述内容...");
                String v13_28 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成");
                v4.a = this;
                v4.e = 1;
                v13_1 = v13_28.l0(500, v4);
                if (v13_1 != v0_1) {
                    v1_13 = this;
                    v13_29 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v13_29 != null) {
                        Object v1_18 = v13_29;
                        v13_33 = v1_13;
                        if (v1_18 == null) {
                            Object v1_1 = com.yunke.rpa.api.By.a.q("android.widget.EditText").n0("添加描述更容易被推荐");
                            v4.a = v13_33;
                            v4.e = 5;
                            Object v1_2 = v1_1.l0(200, v4);
                            if (v1_2 != v0_1) {
                                v2_3 = v13_33;
                                v13_1 = v1_2;
                                v1_4 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                if (v1_4 != null) {
                                    v1_4.s();
                                    v4.a = v2_3;
                                    v4.b = v1_4;
                                    v4.e = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                        String v5_1 = "";
                                        if ((v2_3.k.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", v2_3.k))) {
                                            String v13_11;
                                            if (!kotlin.text.StringsKt.startsWith$default(v2_3.k, "#", 0, 2, 0)) {
                                                String v13_10 = v2_3.k;
                                                StringBuilder v9_1 = new StringBuilder();
                                                v9_1.append("#");
                                                v9_1.append(v13_10);
                                                v9_1.append(" ");
                                                v13_11 = v9_1.toString();
                                            } else {
                                                String v13_12 = v2_3.k;
                                                StringBuilder v9_3 = new StringBuilder();
                                                v9_3.append(v13_12);
                                                v9_3.append(" ");
                                                v13_11 = v9_3.toString();
                                            }
                                            StringBuilder v6_4 = new StringBuilder();
                                            v6_4.append("");
                                            v6_4.append(v13_11);
                                            v5_1 = v6_4.toString();
                                        }
                                        if (v2_3.l.length() > 0) {
                                            String v13_15 = v2_3.l;
                                            StringBuilder v6_6 = new StringBuilder();
                                            v6_6.append(v5_1);
                                            v6_6.append(v13_15);
                                            v5_1 = v6_6.toString();
                                        }
                                        String v13_17 = new StringBuilder();
                                        v13_17.append("设置内容: ");
                                        v13_17.append(v5_1);
                                        v2_3.x(v13_17.toString());
                                        v1_4.H0(v5_1);
                                        v4.a = 0;
                                        v4.b = 0;
                                        v4.e = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    v2_3.x("未找到编辑框");
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到编辑框");
                                }
                            } else {
                            }
                        } else {
                            v4.a = v13_33;
                            v4.e = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_18, 0, 0, v4, 3, 0) != v0_1) {
                                v1_10 = v13_33;
                                v4.a = v1_10;
                                v4.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                    v13_33 = v1_10;
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                        String v13_32 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("完成");
                        v4.a = v1_13;
                        v4.e = 2;
                        v13_1 = v13_32.l0(500, v4);
                        if (v13_1 != v0_1) {
                            v13_29 = ((com.yunke.rpa.uni.UiObject) v13_1);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v1_13 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                v1_13 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                v1_10 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v1_10 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                Object v1_8 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v2_3 = v1_8;
                break;
            case 6:
                v1_4 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v2_3 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_1);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object s0(kotlin.coroutines.Continuation p14)
    {
        String v0_2;
        if (!(p14 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$x)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$x(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$x) p14);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$x) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$x) p14).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript v2_7;
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript v4_2;
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript v2_5;
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript v2_2;
        kotlin.Unit v14_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            this.x("等待加载完成...");
            if (!this.c0()) {
                kotlin.Unit v14_6 = com.yunke.rpa.api.By.a.q("android.widget.ProgressBar").w0(1);
                v0_2.a = this;
                v0_2.e = 1;
                v14_1 = v14_6.l0(50, v0_2);
                if (v14_1 != v1_1) {
                    v2_2 = this;
                    kotlin.Unit v14_8 = ((com.yunke.rpa.uni.UiObject) v14_1);
                    com.yunke.rpa.uni.BySelector v9_1 = com.yunke.rpa.api.By.a.S0("请稍候").w0(1);
                    v0_2.a = v2_2;
                    v0_2.b = v14_8;
                    v0_2.e = 2;
                    com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript v4_1 = v9_1.l0(50, v0_2);
                    if (v4_1 != v1_1) {
                        v2_5 = v14_8;
                        v14_1 = v4_1;
                        v4_2 = v2_2;
                        if ((((com.yunke.rpa.uni.UiObject) v14_1) == null) && (v2_5 == null)) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            v0_2.a = v4_2;
                            v0_2.b = 0;
                            v0_2.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                                v2_7 = v4_2;
                                v0_2.a = 0;
                                v0_2.e = 4;
                                if (v2_7.s0(v0_2) == v1_1) {
                                    return v1_1;
                                }
                            }
                        }
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_0 == 2) {
                    v2_5 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                    v4_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v2_0 == 3) {
                        v2_7 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v14_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        void v0_4;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$u)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$u(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$u) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$u) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$u) p5).d = (v1_2 - -2147483648);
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
                v0_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        v0_2.q0();
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$e(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动微信并导航到主页", new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$f(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入我的页面", new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$g(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v13_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入视频号主页", new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$h(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v14_5 = new com.yunke.helper.newScript.core.ScriptStep$Logic("点击发表视频", new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$i(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v15_5 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入相册选择页", new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$j(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v16_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("选择视频", new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$k(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v17_5 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入视频编辑页", new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$l(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_13 = com.yunke.helper.newScript.nodes.WechatNodes.a;
        com.yunke.helper.newScript.core.ScriptStep$Action v18_6 = new com.yunke.helper.newScript.core.ScriptStep$Action("设置描述内容", v2_13.j(), new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$m(this, 0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v19_0 = new com.yunke.helper.newScript.core.ScriptStep$Action("发布视频", v2_13.j(), new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$c(this, 0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v20_2 = new com.yunke.helper.newScript.core.ScriptStep$Action("返回首页", v2_13.e(), new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript$d(this, 0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_3 = new com.yunke.helper.newScript.core.ScriptStep[11];
        v2_3[0] = v1_1;
        v2_3[1] = v11_1;
        v2_3[2] = v12_2;
        v2_3[3] = v13_4;
        v2_3[4] = v14_5;
        v2_3[5] = v15_5;
        v2_3[6] = v16_4;
        v2_3[7] = v17_5;
        v2_3[8] = v18_6;
        v2_3[9] = v19_0;
        v2_3[10] = v20_2;
        return kotlin.collections.CollectionsKt.listOf(v2_3);
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.WechatNodes.a;
        int v1_2 = v0_0.e();
        com.yunke.helper.newScript.core.PageNode v2 = v0_0.g();
        com.yunke.helper.newScript.core.PageNode v3 = v0_0.i();
        com.yunke.helper.newScript.core.PageNode v4 = v0_0.k();
        com.yunke.helper.newScript.core.PageNode v5 = v0_0.a();
        java.util.List v0_1 = v0_0.j();
        com.yunke.helper.newScript.core.PageNode[] v6_1 = new com.yunke.helper.newScript.core.PageNode[6];
        v6_1[0] = v1_2;
        v6_1[1] = v2;
        v6_1[2] = v3;
        v6_1[3] = v4;
        v6_1[4] = v5;
        v6_1[5] = v0_1;
        return kotlin.collections.CollectionsKt.listOf(v6_1);
    }

    protected String v()
    {
        return this.j;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p8, kotlin.coroutines.Continuation p9)
    {
        java.util.List v9_0 = (p8 instanceof com.yunke.helper.newScript.core.ScriptResult$Success);
        if (v9_0 == null) {
            if (((p8 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) || ((p8 instanceof com.yunke.helper.newScript.core.ScriptResult$Cancelled))) {
                this.p0(this.m, 0);
            }
        } else {
            this.p0(this.m, 1);
            this.m0(this.e, this.i);
            com.yunke.helper.task.TaskId.clearNewTask(this.m);
        }
        java.util.List v9_2;
        kotlin.Unit v8_6 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v8_6.setType("173");
        v8_6.setCount(1);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v2_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v2_3.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getWechatPlatform());
        v2_3.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.Script.a.h()) {
            if (v9_0 == null) {
                v9_2 = 3;
            } else {
                v9_2 = 1;
            }
        } else {
            v9_2 = 2;
        }
        String v0_1;
        v2_3.setStatus(v9_2);
        java.util.List v9_4 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v9_4.setType(1);
        String v3_0 = "";
        if ((this.k.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual("null", this.k))) {
            v0_1 = "";
        } else {
            String v0_4;
            if (!kotlin.text.StringsKt.startsWith$default(this.k, "#", 0, 2, 0)) {
                String v0_3 = this.k;
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("#");
                v4_2.append(v0_3);
                v4_2.append(" ");
                v0_4 = v4_2.toString();
            } else {
                String v0_5 = this.k;
                StringBuilder v4_4 = new StringBuilder();
                v4_4.append(v0_5);
                v4_4.append(" ");
                v0_4 = v4_4.toString();
            }
            StringBuilder v1_9 = new StringBuilder();
            v1_9.append("");
            v1_9.append(v0_4);
            v0_1 = v1_9.toString();
        }
        StringBuilder v1_10 = v9_4.getRemark();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "remark");
        if (v1_10.length() > 0) {
            StringBuilder v1_12 = v9_4.getRemark();
            StringBuilder v4_7 = new StringBuilder();
            v4_7.append(v0_1);
            v4_7.append(v1_12);
            v0_1 = v4_7.toString();
        }
        v9_4.setContent(v0_1);
        String v0_6 = v9_4.getRemark();
        if (v0_6.length() != 0) {
            v3_0 = v0_6;
        }
        v9_4.setRemark(v3_0);
        v2_3.setContents(kotlin.collections.CollectionsKt.listOf(v9_4));
        v8_6.setInfo(v2_3);
        com.yunke.helper.task.TaskId.putStatsCountModel(v8_6);
        return kotlin.Unit.INSTANCE;
    }
}
