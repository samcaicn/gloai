package com.yunke.helper.newScript.dy;
public final class TiktokSelectPublishScript extends com.yunke.helper.newScript.core.BaseScript {
    private static final com.yunke.helper.newScript.dy.TiktokSelectPublishScript$a n = None;
    public static final int o = 0;
    public static final long p = 60000;
    public static final long q = 30000;
    public static final int r = 15;
    private final String e;
    private final int f;
    private final String g;
    private final com.yunke.repository.db.table.AppInstanceModel h;
    private final String i;
    private String j;
    private String k;
    private String l;
    private String m;

    static TiktokSelectPublishScript()
    {
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript.n = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$a(0);
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript.o = 8;
        return;
    }

    public TiktokSelectPublishScript(String p2, int p3, String p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskConfig");
        this.e = p2;
        this.f = p3;
        this.g = p4;
        this.h = p5;
        this.i = "抖音精选发布视频";
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = "";
        return;
    }

    public synthetic TiktokSelectPublishScript(String p1, int p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = "";
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    private final Object A0(String p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$e0(p4, 0), p5);
    }

    public static final synthetic Object O(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.k0(p1, p2);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l0(p1, p2);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.m0(p1);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.n0(p1);
    }

    public static final synthetic Object V(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    public static final synthetic Object W(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.r0(p1, p2);
    }

    public static final synthetic String Y(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0)
    {
        return p0.l;
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u0(p1);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v0(p1);
    }

    public static final synthetic Object d0(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    public static final synthetic Object e0(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x0(p1);
    }

    public static final synthetic Object f0(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y0(p1);
    }

    public static final synthetic Object g0(com.yunke.helper.newScript.dy.TiktokSelectPublishScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.A0(p1, p2);
    }

    private final Object h0(kotlin.coroutines.Continuation p23)
    {
        int v2_1;
        if (!(p23 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b)) {
            v2_1 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b) p23);
            int v3_33 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b) p23).e;
            if ((v3_33 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b) p23).e = (v3_33 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b v6_0 = v2_1;
        int v10_0;
        Object v1_12;
        int v3_20;
        long v4_34;
        int v3_2;
        int v3_21;
        long v4_35;
        Object v12_1;
        long v4_18;
        Object v17;
        int v13_0;
        long v4_19;
        int v3_24;
        int v3_7;
        int v5_18;
        int v5_0;
        int v3_29;
        int v7_16;
        long v4_28;
        int v2_6;
        int v3_15;
        Object v1_6 = v6_0.c;
        int v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v16 = 0;
        switch (v6_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                Object v1_5 = com.yunke.rpa.api.By.a.R0("相册").d0("com.ss.android.yumme.video").w0(1);
                v6_0.a = this;
                v6_0.e = 1;
                v1_6 = v1_5.l0(3000, v6_0);
                if (v1_6 != v2_3) {
                    v10_0 = this;
                    int v3_11 = ((com.yunke.rpa.uni.UiObject) v1_6);
                    if (v3_11 == 0) {
                        v13_0 = 2000;
                        int v3_12 = com.yunke.helper.accessibility.n.T("相册");
                        if (v3_12 != 0) {
                            v10_0.x("applyAlbumCover：「相册」入口 By 未命中，AccessibilityHelper 兜底命中");
                            com.yunke.helper.accessibility.n.X0(v3_12, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                            v6_0.a = v10_0;
                            v6_0.e = 3;
                            v3_2 = 2500;
                            if (kotlinx.coroutines.DelayKt.delay(2500, v6_0) != v2_3) {
                                int v5_7 = com.yunke.rpa.api.By.a.R0("图片").d0("com.ss.android.yumme.video").w0(1);
                                v6_0.a = v10_0;
                                v6_0.e = 4;
                                v5_0 = v5_7.l0(v13_0, v6_0);
                                if (v5_0 != v2_3) {
                                    int v5_8 = ((com.yunke.rpa.uni.UiObject) v5_0);
                                    if (v5_8 == 0) {
                                        v17 = v3_2;
                                        v3_15 = v10_0;
                                        int v7_7;
                                        int v7_6 = v3_15.q0();
                                        if (v7_6 == 0) {
                                            v7_7 = 0;
                                        } else {
                                            v7_7 = v7_6.o(0);
                                        }
                                        if ((v7_7 != 0) && (v7_7.isVisibleToUser())) {
                                            int v7_9 = v7_7.l();
                                            Object v1_9 = v7_9.left;
                                            long v4_11 = (((v7_9.right - v1_9) / 2) + v1_9);
                                            Object v1_10 = v7_9.top;
                                            int v5_14 = (((v7_9.bottom - v1_10) / 2) + v1_10);
                                            v6_0.a = v3_15;
                                            v6_0.e = 9;
                                            v16 = 0;
                                            com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b v8_3 = v6_0;
                                            v1_12 = 1;
                                            v12_1 = v17;
                                            v6_0 = v8_3;
                                            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_11, v5_14, 0, 0, v8_3, 8, 0) != v2_3) {
                                                v3_20 = v3_15;
                                                v6_0.a = v3_20;
                                                v6_0.e = 10;
                                                if (kotlinx.coroutines.DelayKt.delay(v12_1, v6_0) != v2_3) {
                                                    long v4_17 = com.yunke.rpa.api.By.a.R0("保存").d0("com.ss.android.yumme.video").w0(v1_12);
                                                    v6_0.a = v3_20;
                                                    v6_0.e = 11;
                                                    v4_18 = v4_17.l0(3000, v6_0);
                                                    if (v4_18 != v2_3) {
                                                        v4_19 = ((com.yunke.rpa.uni.UiObject) v4_18);
                                                        if (v4_19 != 0) {
                                                            int v9_2 = v3_20;
                                                            int v3_22 = v4_19;
                                                            if (v3_22 != 0) {
                                                                v6_0.a = v9_2;
                                                                v6_0.e = 15;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_22, 0, 0, v6_0, 2, 0) != v2_3) {
                                                                    v3_24 = v9_2;
                                                                    v6_0.a = v3_24;
                                                                    v6_0.e = 16;
                                                                    if (kotlinx.coroutines.DelayKt.delay(v12_1, v6_0) != v2_3) {
                                                                        v4_35 = v16;
                                                                        v5_18 = 3;
                                                                        if (v4_35 >= v5_18) {
                                                                            v6_0.a = 0;
                                                                            v6_0.e = 20;
                                                                            Object v1_15 = v3_24.l0("保存封面后未回到发布编辑页", v6_0);
                                                                            if (v1_15 != v2_3) {
                                                                                return v1_15;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            int v7_15 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.e();
                                                                            v6_0.a = v3_24;
                                                                            v6_0.b = v4_35;
                                                                            v6_0.e = 17;
                                                                            v7_16 = v7_15.b(v6_0);
                                                                            if (v7_16 != v2_3) {
                                                                                v4_34 = v3_24;
                                                                                v3_21 = v4_35;
                                                                                if (!((Boolean) v7_16).booleanValue()) {
                                                                                    v6_0.a = v4_34;
                                                                                    v6_0.b = v3_21;
                                                                                    v6_0.e = 19;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_3) {
                                                                                        v4_35 = (v3_21 + v1_12);
                                                                                        v3_24 = v4_34;
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    Object v1_18 = com.yunke.rpa.api.By.a.R0("修改封面").d0("com.ss.android.yumme.video");
                                                                                    v6_0.a = v4_34;
                                                                                    v6_0.e = 18;
                                                                                    v1_6 = v1_18.l0(1000, v6_0);
                                                                                    if (v1_6 != v2_3) {
                                                                                        v2_6 = v4_34;
                                                                                        if (v1_6 == null) {
                                                                                            v2_6.x("已回到发布编辑页，未检测到修改封面标识，继续发布");
                                                                                        } else {
                                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("封面设置完成");
                                                                                            v2_6.x("封面已设置（入口变为修改封面）");
                                                                                        }
                                                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                v6_0.a = 0;
                                                                v6_0.e = 14;
                                                                Object v1_26 = v9_2.l0("未找到封面「保存」按钮", v6_0);
                                                                if (v1_26 != v2_3) {
                                                                    return v1_26;
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.rpa.api.By.a.f();
                                                            v6_0.a = v3_20;
                                                            v6_0.e = 12;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_3) {
                                                                long v4_27 = com.yunke.rpa.api.By.a.R0("保存").d0("com.ss.android.yumme.video").w0(v1_12);
                                                                v6_0.a = v3_20;
                                                                v6_0.e = 13;
                                                                v4_28 = v4_27.l0(2000, v6_0);
                                                                if (v4_28 != v2_3) {
                                                                    v4_19 = ((com.yunke.rpa.uni.UiObject) v4_28);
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
                                            int v14_1 = v3_15;
                                            com.yunke.rpa.api.By.a.f();
                                            v6_0.a = v14_1;
                                            v6_0.e = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_3) {
                                                v3_29 = v14_1;
                                                v6_0.a = 0;
                                                v6_0.e = 8;
                                                Object v1_32 = v3_29.l0("封面选图列表为空", v6_0);
                                                if (v1_32 != v2_3) {
                                                    return v1_32;
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        v6_0.a = v10_0;
                                        v6_0.e = 5;
                                        v17 = v3_2;
                                        if (com.yunke.rpa.uni.UiObject.B(v5_8, 0, 0, v6_0, 2, 0) != v2_3) {
                                            v3_15 = v10_0;
                                            v6_0.a = v3_15;
                                            v6_0.e = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_3) {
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
                            return new com.yunke.helper.newScript.core.StepResult$Failed("封面编辑页未找到「相册」入口");
                        }
                    } else {
                        v6_0.a = v10_0;
                        v6_0.e = 2;
                        v13_0 = 2000;
                        if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6_0, 2, 0) != v2_3) {
                            v3_7 = v10_0;
                            v10_0 = v3_7;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                int v3_9 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v10_0 = v3_9;
                break;
            case 2:
                v3_7 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v13_0 = 2000;
                break;
            case 3:
                int v3_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v10_0 = v3_4;
                v13_0 = 2000;
                v3_2 = 2500;
                break;
            case 4:
                int v3_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_0 = v1_6;
                v10_0 = v3_1;
                v3_2 = 2500;
                break;
            case 5:
                v3_15 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v17 = 2500;
                break;
            case 6:
                v3_15 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                long v4 = 1500;
                v17 = 2500;
                break;
            case 7:
                v3_29 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_6);
                return v1_6;
            case 9:
                v3_20 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_12 = 1;
                v12_1 = 2500;
                break;
            case 10:
                v3_20 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_12 = 1;
                v12_1 = 2500;
                break;
            case 11:
                v3_20 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v4_18 = v1_6;
                v1_12 = 1;
                v12_1 = 2500;
                break;
            case 12:
                v3_20 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_12 = 1;
                v12_1 = 2500;
                break;
            case 13:
                v3_20 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v4_28 = v1_6;
                v1_12 = 1;
                v12_1 = 2500;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_6);
                return v1_6;
            case 15:
                v3_24 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_12 = 1;
                v12_1 = 2500;
                break;
            case 16:
                v3_24 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_12 = 1;
                break;
            case 17:
                v3_21 = v6_0.b;
                v4_34 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v7_16 = v1_6;
                v1_12 = 1;
                v5_18 = 3;
                break;
            case 18:
                v2_6 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 19:
                v3_21 = v6_0.b;
                v4_34 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_12 = 1;
                v5_18 = 3;
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_6);
                return v1_6;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_3;
    }

    private final Object i0(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c)) {
            v0_3 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c) p10);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c) p10).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c) p10).e = (v1_2 - -2147483648);
            }
        }
        Object v5_1;
        Object v10_2;
        boolean v2_2;
        boolean v2_1;
        Object v10_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_3.e;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v10_2 = 0;
            v2_1 = this;
            if (v10_2 >= 8) {
                v2_1.x("返回主页失败（发布已完成，不影响任务结果）");
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                Object v5_5 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.c();
                v0_3.a = v2_1;
                v0_3.b = v10_2;
                v0_3.e = 1;
                Object v5_6 = v5_5.b(v0_3);
                if (v5_6 != v1_1) {
                    v2_2 = v10_2;
                    v10_1 = v5_6;
                    v5_1 = v2_1;
                    if (!((Boolean) v10_1).booleanValue()) {
                        if (!com.yunke.helper.script.Script.a.h()) {
                            com.yunke.rpa.api.By.a.f();
                            v0_3.a = v5_1;
                            v0_3.b = v2_2;
                            v0_3.e = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) == v1_1) {
                            }
                        } else {
                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                        }
                    } else {
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = v0_3.b;
                v5_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_2 = v0_3.b;
                    v5_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                    v10_2 = (v2_2 + 1);
                    v2_1 = v5_1;
                }
            }
        }
        return v1_1;
    }

    private final Object j0(kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v4_0 = "";
        try {
            com.yunke.helper.UiApp.mContext.getPackageManager().getPackageInfo("com.ss.android.yumme.video", 0);
            try {
                com.yunke.helper.utils.WindowConsoleLogUtils v0_3 = com.yunke.helper.UiApp.mContext.getPackageManager().getPackageInfo("com.ss.android.yumme.video", 0).versionName;
            } catch (Exception) {
                com.yunke.helper.utils.WindowConsoleLogUtils v0_5 = com.yunke.helper.script.Script.a.n();
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("已装版本：抖音精选V");
                v1_4.append(v4_0);
                com.yunke.util.j.a(v0_5, v1_4.toString());
                com.yunke.helper.utils.WindowConsoleLogUtils v0_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                StringBuilder v1_7 = new StringBuilder();
                v1_7.append("已装版本：抖音精选V");
                v1_7.append(v4_0);
                v0_7.f(v1_7.toString());
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            }
            if (v0_3 != null) {
                v4_0 = v0_3;
                v0_5 = com.yunke.helper.script.Script.a.n();
                v1_4 = new StringBuilder();
                v1_4.append("已装版本：抖音精选V");
                v1_4.append(v4_0);
                com.yunke.util.j.a(v0_5, v1_4.toString());
                v0_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                v1_7 = new StringBuilder();
                v1_7.append("已装版本：抖音精选V");
                v1_7.append(v4_0);
                v0_7.f(v1_7.toString());
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                v0_5 = com.yunke.helper.script.Script.a.n();
                v1_4 = new StringBuilder();
                v1_4.append("已装版本：抖音精选V");
                v1_4.append(v4_0);
                com.yunke.util.j.a(v0_5, v1_4.toString());
                v0_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                v1_7 = new StringBuilder();
                v1_7.append("已装版本：抖音精选V");
                v1_7.append(v4_0);
                v0_7.f(v1_7.toString());
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            }
        } catch (Exception) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音精选");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装抖音精选");
        }
    }

    private final Object k0(com.yunke.rpa.uni.UiObject p9, kotlin.coroutines.Continuation p10)
    {
        kotlin.Unit v9_1 = p9.l();
        if (!v9_1.isEmpty()) {
            int v1_1 = v9_1.left;
            int v2_0 = v9_1.top;
            kotlin.Unit v9_5 = com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, (v1_1 + ((v9_1.right - v1_1) / 2)), (v2_0 + ((v9_1.bottom - v2_0) / 2)), 0, 0, p10, 8, 0);
            if (v9_5 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v9_5;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object l0(String p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v0_3;
        if (!(p6 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d)) {
            v0_3 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d(this, p6);
        } else {
            v0_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d) p6);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d) p6).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d) p6).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v0_2;
        com.yunke.helper.newScript.core.StepResult$Failed v6_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.helper.newScript.core.StepResult$Failed v6_3 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.e();
            v0_3.a = this;
            v0_3.b = p5;
            v0_3.e = 1;
            v6_1 = v6_3.b(v0_3);
            if (v6_1 != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p5 = ((String) v0_3.b);
                v0_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        if (!((Boolean) v6_1).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Failed(p5);
        } else {
            com.yunke.helper.newScript.core.StepResult$Failed v6_10 = new StringBuilder();
            v6_10.append(p5);
            v6_10.append("，已回到发布编辑页，继续发布");
            v0_2.x(v6_10.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object m0(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$p)) {
            v0_3 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$p(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$p) p10);
            StringBuilder v1_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$p) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$p) p10).d = (v1_2 - -2147483648);
            }
        }
        long v2_1;
        Object v10_2 = v0_3.b;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_2);
            Object v10_3 = this.l;
            v0_3.a = this;
            v0_3.d = 1;
            v10_2 = this.A0(v10_3, v0_3);
            if (v10_2 != v1_1) {
                v2_1 = this;
                Object v10_4 = ((String) v10_2);
                if (v10_4 == null) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("开始下载封面...");
                    Object v10_8 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$downloadCover$success$1(v2_1, 0);
                    v0_3.a = v2_1;
                    v0_3.d = 2;
                    v10_2 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(60000, v10_8, v0_3);
                    if (v10_2 != v1_1) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) v10_2), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                            v0_3.a = 0;
                            v0_3.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                                return v1_1;
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("封面下载失败");
                            String v0_8 = v2_1.l;
                            StringBuilder v1_6 = new StringBuilder();
                            v1_6.append("封面下载失败或超时：");
                            v1_6.append(v0_8);
                            return new com.yunke.helper.newScript.core.StepResult$Failed(v1_6.toString());
                        }
                    }
                } else {
                    StringBuilder v1_4 = new StringBuilder();
                    v1_4.append("封面URL非法：");
                    v1_4.append(v10_4);
                    return new com.yunke.helper.newScript.core.StepResult$Failed(v1_4.toString());
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_2);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v10_2);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_2);
                    }
                }
            }
        }
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("封面下载完成");
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object n0(kotlin.coroutines.Continuation p24)
    {
        Object v1_1;
        if (!(p24 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$q)) {
            v1_1 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$q(this, p24);
        } else {
            v1_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$q) p24);
            com.yunke.helper.newScript.dy.TiktokSelectPublishScript v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$q) p24).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$q) p24).e = (v2_2 - -2147483648);
            }
        }
        Boolean v0_4;
        Boolean v12_1;
        int v4_2;
        Boolean v0_3 = v1_1.c;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v1_1.e;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v0_4 = com.yunke.common.b.b();
            v4_2 = 0;
            if (v4_2 >= 4) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "folderName");
                Boolean v12_6 = com.yunke.rpa.api.By.a.R0(v0_4).m("android.widget.TextView").w0(1);
                v1_1.a = v0_4;
                v1_1.b = v4_2;
                v1_1.e = 1;
                Boolean v12_7 = v12_6.l0(1000, v1_1);
                if (v12_7 != v3_0) {
                    v12_1 = v0_4;
                    v0_3 = v12_7;
                    Object v15_1 = v1_1;
                    Boolean v0_8 = ((com.yunke.rpa.uni.UiObject) v0_3);
                    if (v0_8 == null) {
                        com.yunke.rpa.api.By.a.G0(540, 1800, 540, 800, 500);
                        v15_1.a = v12_1;
                        v15_1.b = v4_2;
                        v15_1.e = 4;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v15_1) != v3_0) {
                            v1_1 = v15_1;
                            v0_4 = v12_1;
                            v4_2++;
                        } else {
                            return v3_0;
                        }
                    } else {
                        v15_1.a = 0;
                        v15_1.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v0_8, 0, 0, v15_1, 2, 0) != v3_0) {
                            v1_1 = v15_1;
                            v1_1.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) == v3_0) {
                                return v3_0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_2 = v1_1.b;
                v12_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
            } else {
                if (v4_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v0_3);
                } else {
                    if (v4_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_3);
                    } else {
                        if (v4_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_2 = v1_1.b;
                            v12_1 = ((String) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_3);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object o0(kotlin.coroutines.Continuation p12)
    {
        String v0_5;
        if (!(p12 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$r)) {
            v0_5 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$r(this, p12);
        } else {
            v0_5 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$r) p12);
            StringBuilder v1_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$r) p12).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$r) p12).e = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v8_1;
        String v0_3;
        String v2_7;
        Object v12_5 = v0_5.c;
        StringBuilder v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_5.e;
        if (v2_1 == null) {
            Object v12_11;
            kotlin.ResultKt.throwOnFailure(v12_5);
            Object v12_10 = com.yunke.rpa.api.By.a.q("android.widget.EditText").d0("com.ss.android.yumme.video").w0(1).F(3000);
            if (v12_10 == null) {
                v12_11 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v12_11 = kotlin.collections.CollectionsKt.sortedWith(v12_10, new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$fillTitleAndDescription$$inlined$sortedBy$1());
                if (v12_11 == null) {
                }
            }
            v2_7 = v12_11;
            if (!v2_7.isEmpty()) {
                ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v2_7)).K0(this.k, 0);
                v0_5.a = this;
                v0_5.b = v2_7;
                v0_5.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_5) != v1_3) {
                    v8_1 = this;
                    Object v12_18 = v8_1.k;
                    StringBuilder v9_1 = new StringBuilder();
                    v9_1.append("标题已填写：");
                    v9_1.append(v12_18);
                    v8_1.x(v9_1.toString());
                    if (!android.text.TextUtils.isEmpty(v8_1.m)) {
                        Object v12_23 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.getOrNull(v2_7, 1));
                        if (v12_23 != null) {
                            v12_23.K0(v8_1.m, 0);
                            v0_5.a = v8_1;
                            v0_5.b = 0;
                            v0_5.e = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_5) != v1_3) {
                                v0_3 = v8_1;
                                Object v12_2 = v0_3.m;
                                StringBuilder v1_2 = new StringBuilder();
                                v1_2.append("描述已填写：");
                                v1_2.append(v12_2);
                                v0_3.x(v1_2.toString());
                            } else {
                                return v1_3;
                            }
                        } else {
                            v8_1.x("未找到描述输入框，跳过描述填写");
                        }
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("发布编辑页未找到输入框");
            }
        } else {
            if (v2_1 == 1) {
                v2_7 = ((java.util.List) v0_5.b);
                v8_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_5);
            } else {
                if (v2_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_5.a);
                    kotlin.ResultKt.throwOnFailure(v12_5);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object p0(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$s)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$s(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$s) p9);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$s) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$s) p9).c = (v1_2 - -2147483648);
            }
        }
        Object v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_5 = com.yunke.rpa.api.By.a.R0("去发布").d0("com.ss.android.yumme.video").w0(1);
            v0_2.c = 1;
            v9_1 = v9_5.l0(800, v0_2);
            if (v9_1 != v1_1) {
                Object v9_6 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v9_6 == null) {
                    Object v9_10 = com.yunke.rpa.api.By.a.R0("下一步").d0("com.ss.android.yumme.video").w0(1);
                    v0_2.c = 2;
                    v9_6 = v9_10.l0(800, v0_2);
                    if (v9_6 == v1_1) {
                        return v1_1;
                    }
                }
                return v9_6;
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    return v9_1;
                }
            }
        }
        return v1_1;
    }

    private final com.yunke.rpa.uni.UiObject q0()
    {
        try {
            java.util.Iterator v1_1 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        } catch (Exception) {
            return 0;
        }
        if (v1_1 == null) {
            return 0;
        } else {
            Object v2_1;
            java.util.Iterator v1_2 = v1_1.iterator();
            if (v1_2.hasNext()) {
                v2_1 = v1_2.next();
                if (v1_2.hasNext()) {
                    boolean v3_3 = ((com.yunke.rpa.uni.UiObject) v2_1).l();
                    int v4_1 = (v3_3.width() * v3_3.height());
                    do {
                        boolean v3_5 = v1_2.next();
                        int v5_2 = ((com.yunke.rpa.uni.UiObject) v3_5).l();
                        int v6_1 = (v5_2.width() * v5_2.height());
                        if (v4_1 < v6_1) {
                            v2_1 = v3_5;
                            v4_1 = v6_1;
                        }
                    } while(v1_2.hasNext());
                } else {
                }
            } else {
                v2_1 = 0;
            }
            return ((com.yunke.rpa.uni.UiObject) v2_1);
        }
    }

    private final Object r0(String p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript$t v0_2;
        if (!(p13 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$t)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$t(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$t) p13);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$t) p13).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$t) p13).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v13_6;
        com.yunke.rpa.uni.UiObject v13_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.rpa.uni.UiObject v13_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p12).w0(1);
            v0_2.a = p12;
            v0_2.d = 1;
            v13_1 = v13_5.l0(500, v0_2);
            if (v13_1 != v1_1) {
                v13_6 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v13_6 != null) {
                    if (v13_6 != null) {
                        if (v13_6 == null) {
                            com.yunke.rpa.uni.BySelector v12_5 = com.yunke.rpa.api.By.a.q("Button").v(p12).w0(1);
                            v0_2.a = 0;
                            v0_2.d = 4;
                            v13_1 = v12_5.l0(500, v0_2);
                            if (v13_1 != v1_1) {
                                v13_6 = ((com.yunke.rpa.uni.UiObject) v13_1);
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject v13_14 = com.yunke.rpa.api.By.a.q("Button").n0(p12).w0(1);
                        v0_2.a = p12;
                        v0_2.d = 3;
                        v13_1 = v13_14.l0(500, v0_2);
                        if (v13_1 != v1_1) {
                            v13_6 = ((com.yunke.rpa.uni.UiObject) v13_1);
                        }
                    }
                } else {
                    com.yunke.rpa.uni.UiObject v13_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v(p12).w0(1);
                    v0_2.a = p12;
                    v0_2.d = 2;
                    v13_1 = v13_10.l0(500, v0_2);
                    if (v13_1 != v1_1) {
                        v13_6 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p12 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 == 2) {
                    p12 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v2_0 == 3) {
                        p12 = ((String) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_1);
                        }
                    }
                }
            }
        }
        return v13_6;
    }

    private final Object s0(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$u)) {
            v0_3 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$u(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$u) p10);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$u) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$u) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v2_2;
        kotlin.Unit v10_5 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v10_5);
                v0_3.a = this;
                v0_3.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                    v2_2 = this;
                    v0_3.a = v2_2;
                    v0_3.d = 2;
                    v10_5 = v2_2.r0("无需添加并发布", v0_3);
                    if (v10_5 != v1_1) {
                        kotlin.Unit v10_9 = ((com.yunke.rpa.uni.UiObject) v10_5);
                        if (v10_9 != null) {
                            com.yunke.rpa.uni.UiObject.s0(v10_9, 0, 0, 2, 0);
                        }
                        v0_3.a = v2_2;
                        v0_3.d = 3;
                        v10_5 = v2_2.r0("发布作品", v0_3);
                        if (v10_5 != v1_1) {
                            kotlin.Unit v10_12 = ((com.yunke.rpa.uni.UiObject) v10_5);
                            if (v10_12 != null) {
                                com.yunke.rpa.uni.UiObject.s0(v10_12, 0, 0, 2, 0);
                            }
                            v0_3.a = v2_2;
                            v0_3.d = 4;
                            v10_5 = v2_2.r0("发作品", v0_3);
                            if (v10_5 != v1_1) {
                                kotlin.Unit v10_14 = ((com.yunke.rpa.uni.UiObject) v10_5);
                                if (v10_14 != null) {
                                    com.yunke.rpa.uni.UiObject.s0(v10_14, 0, 0, 2, 0);
                                }
                                v0_3.a = v2_2;
                                v0_3.d = 5;
                                v10_5 = v2_2.r0("未选中，无需添加自主声明", v0_3);
                                if (v10_5 != v1_1) {
                                    kotlin.Unit v10_17 = ((com.yunke.rpa.uni.UiObject) v10_5);
                                    if (v10_17 == null) {
                                    } else {
                                        com.yunke.rpa.uni.UiObject.s0(v10_17, 0, 0, 2, 0);
                                        v0_3.a = v2_2;
                                        v0_3.d = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) != v1_1) {
                                            v0_3.a = 0;
                                            v0_3.d = 7;
                                            v10_5 = v2_2.r0("发作品", v0_3);
                                            if (v10_5 != v1_1) {
                                                kotlin.Unit v10_1 = ((com.yunke.rpa.uni.UiObject) v10_5);
                                                if (v10_1 == null) {
                                                } else {
                                                    com.yunke.rpa.uni.UiObject.s0(v10_1, 0, 0, 2, 0);
                                                }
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
                                return v1_1;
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
            case 1:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_5);
                break;
            case 2:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_5);
                break;
            case 3:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_5);
                break;
            case 4:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_5);
                break;
            case 5:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_5);
                break;
            case 6:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_5);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v10_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object t0(kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v0_14;
        if (!(p9 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$v)) {
            v0_14 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$v(this, p9);
        } else {
            v0_14 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$v) p9);
            String v1_10 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$v) p9).d;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$v) p9).d = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v0_1;
        Object v9_5 = v0_14.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_14.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_5);
            if (this.e.length() != 0) {
                Object v9_36 = com.blankj.utilcode.util.n0.w(this.e, "taskKey");
                String v2_6 = "";
                if (v9_36 == null) {
                    v9_36 = "";
                }
                this.j = v9_36;
                Object v9_38 = com.blankj.utilcode.util.n0.w(this.e, "title");
                if (v9_38 == null) {
                    v9_38 = "";
                }
                Object v9_40 = kotlin.text.StringsKt.trim(v9_38).toString();
                String v6 = 0;
                if (kotlin.jvm.internal.Intrinsics.areEqual(v9_40, "null")) {
                    v9_40 = 0;
                }
                if (v9_40 == null) {
                    v9_40 = "";
                }
                this.k = v9_40;
                try {
                    Object v9_42 = com.blankj.utilcode.util.n0.w(this.e, "condition");
                } catch (Exception) {
                    Object v9_45 = "";
                    this.l = v9_45;
                    Object v9_1 = com.blankj.utilcode.util.n0.w(this.e, "remark");
                    if (v9_1 == null) {
                        v9_1 = "";
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v9_1, "null")) {
                        v9_1 = 0;
                    }
                    if (v9_1 == null) {
                        v9_1 = "";
                    }
                    String v5_9 = com.blankj.utilcode.util.n0.w(this.e, "topic");
                    if (v5_9 == null) {
                        v5_9 = "";
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_9, "null")) {
                        v6 = v5_9;
                    }
                    if (v6 != null) {
                        v2_6 = v6;
                    }
                    StringBuilder v4_9 = this.g;
                    if ((v4_9 != null) && (v4_9.length() != 0)) {
                        v9_1 = this.g;
                    } else {
                        if (!android.text.TextUtils.isEmpty(v2_6)) {
                            StringBuilder v4_3 = new StringBuilder();
                            v4_3.append(v9_1);
                            v4_3.append(v2_6);
                            v9_1 = v4_3.toString();
                        }
                    }
                    this.m = v9_1;
                    if (this.k.length() != 0) {
                        if (this.l.length() != 0) {
                            Object v9_7 = this.l;
                            v0_14.a = this;
                            v0_14.d = 1;
                            v9_5 = this.A0(v9_7, v0_14);
                            if (v9_5 != v1_1) {
                                v0_1 = this;
                            } else {
                                return v1_1;
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("封面URL为空");
                            return new com.yunke.helper.newScript.core.StepResult$Failed("封面URL为空：发布视频必须传入封面");
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("标题为空");
                        return new com.yunke.helper.newScript.core.StepResult$Failed("标题为空：发布视频必须传入标题");
                    }
                }
                if (v9_42 == null) {
                    v9_42 = "";
                }
                Object v9_43 = com.blankj.utilcode.util.n0.w(v9_42, "cover");
                if (v9_43 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_43, "JsonUtils.getString(condition, \"cover\") ?: \"\"");
                } else {
                    v9_43 = "";
                }
                v9_45 = kotlin.text.StringsKt.trim(v9_43).toString();
                if (kotlin.jvm.internal.Intrinsics.areEqual(v9_45, "null")) {
                    v9_45 = 0;
                }
                if (v9_45 != null) {
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("任务配置为空");
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务配置为空");
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_14.a);
                kotlin.ResultKt.throwOnFailure(v9_5);
            }
        }
        Object v9_22 = ((String) v9_5);
        if (v9_22 == null) {
            Object v9_23 = v0_1.h;
            if (v9_23 != null) {
                String v1_2 = v9_23.getCategoryName();
                Object v9_24 = v9_23.getIndex();
                String v2_2 = new StringBuilder();
                v2_2.append("抖音精选暂无多开，忽略实例参数：");
                v2_2.append(v1_2);
                v2_2.append("-");
                v2_2.append(v9_24);
                v0_1.x(v2_2.toString());
            }
            Object v9_26 = v0_1.k;
            String v1_4 = v0_1.l;
            String v2_3 = v0_1.m;
            if (v2_3.length() == 0) {
                v2_3 = "（空）";
            }
            String v3_3 = v0_1.j;
            StringBuilder v4_5 = new StringBuilder();
            v4_5.append("抖音精选发布启动：标题=");
            v4_5.append(v9_26);
            v4_5.append("，封面=");
            v4_5.append(v1_4);
            v4_5.append("，描述=");
            v4_5.append(v2_3);
            v4_5.append("，taskKey=");
            v4_5.append(v3_3);
            v0_1.x(v4_5.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.newScript.dy.TiktokSelectPublishScript v0_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v1_6 = new StringBuilder();
            v1_6.append("封面URL非法：");
            v1_6.append(v9_22);
            v0_11.f(v1_6.toString());
            String v1_9 = new StringBuilder();
            v1_9.append("封面URL非法：");
            v1_9.append(v9_22);
            return new com.yunke.helper.newScript.core.StepResult$Failed(v1_9.toString());
        }
    }

    private final Object u0(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$w)) {
            v1_1 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$w(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$w) p18);
            com.yunke.helper.newScript.dy.TiktokSelectPublishScript v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$w) p18).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$w) p18).d = (v2_2 - -2147483648);
            }
        }
        String v13;
        Object v4_1;
        Object v0_22;
        Object v0_9 = v1_1.b;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_9);
                Object v0_36 = kotlinx.coroutines.Dispatchers.getMain();
                Object v4_3 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$y(0);
                v1_1.d = 1;
                v0_9 = kotlinx.coroutines.BuildersKt.withContext(v0_36, v4_3, v1_1);
                if (v0_9 != v3_0) {
                    if (((Boolean) v0_9).booleanValue()) {
                        v1_1.d = 2;
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v1_1) != v3_0) {
                            if (!com.yunke.helper.script.Script.a.h()) {
                                v1_1.d = 3;
                                if (kotlinx.coroutines.DelayKt.delay(5000, v1_1) != v3_0) {
                                    v0_22 = 0;
                                    if (v0_22 >= 15) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未能进入抖音精选主页");
                                        return new com.yunke.helper.newScript.core.StepResult$Failed("未能进入抖音精选主页");
                                    } else {
                                        if (!com.yunke.helper.script.Script.a.h()) {
                                            Object v4_10 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.c();
                                            v1_1.a = v0_22;
                                            v1_1.d = 4;
                                            Object v4_11 = v4_10.b(v1_1);
                                            if (v4_11 != v3_0) {
                                                v4_1 = v0_22;
                                                v0_9 = v4_11;
                                                if (!((Boolean) v0_9).booleanValue()) {
                                                    if ((v4_1 <= null) || ((v4_1 % 5) != 0)) {
                                                        com.yunke.rpa.api.By.a.f();
                                                        v1_1.a = v4_1;
                                                        v1_1.d = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(1200, v1_1) != v3_0) {
                                                            Object v0_8 = com.yunke.rpa.api.By.a.R0("你的编辑效果将不被保存").w0(1);
                                                            v1_1.a = v4_1;
                                                            v1_1.d = 9;
                                                            v0_9 = v0_8.l0(1000, v1_1);
                                                            if (v0_9 != v3_0) {
                                                                if (((com.yunke.rpa.uni.UiObject) v0_9) == null) {
                                                                } else {
                                                                    Object v0_13 = com.yunke.rpa.api.By.a.R0("确认").w0(1);
                                                                    v1_1.a = v4_1;
                                                                    v1_1.d = 10;
                                                                    v0_9 = v0_13.l0(1000, v1_1);
                                                                    if (v0_9 != v3_0) {
                                                                        v13 = v1_1;
                                                                        com.yunke.helper.newScript.dy.TiktokSelectPublishScript$x v10_6 = ((com.yunke.rpa.uni.UiObject) v0_9);
                                                                        if (v10_6 == null) {
                                                                            v1_1 = v13;
                                                                        } else {
                                                                            v13.a = v4_1;
                                                                            v13.d = 11;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v10_6, 0, 0, v13, 2, 0) != v3_0) {
                                                                                v1_1 = v13;
                                                                                v13 = v1_1;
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
                                                        Object v0_16 = kotlinx.coroutines.Dispatchers.getMain();
                                                        com.yunke.helper.newScript.dy.TiktokSelectPublishScript$x v10_8 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$x(0);
                                                        v1_1.a = v4_1;
                                                        v1_1.d = 5;
                                                        if (kotlinx.coroutines.BuildersKt.withContext(v0_16, v10_8, v1_1) != v3_0) {
                                                            v1_1.a = v4_1;
                                                            v1_1.d = 6;
                                                            if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v1_1) != v3_0) {
                                                                v1_1.a = v4_1;
                                                                v1_1.d = 7;
                                                                if (kotlinx.coroutines.DelayKt.delay(3000, v1_1) != v3_0) {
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
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入抖音精选主页...");
                                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                                        }
                                    }
                                } else {
                                    return v3_0;
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                            }
                        } else {
                            return v3_0;
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音精选失败");
                        return new com.yunke.helper.newScript.core.StepResult$Failed("启动抖音精选失败");
                    }
                } else {
                    return v3_0;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 4:
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 5:
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 6:
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 7:
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 8:
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 9:
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 10:
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            case 11:
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_9);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v0_22 = (v4_1 + 1);
    }

    private final Object v0(kotlin.coroutines.Continuation p14)
    {
        String v0_8;
        if (!(p14 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$a0)) {
            v0_8 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$a0(this, p14);
        } else {
            v0_8 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$a0) p14);
            int v1_7 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$a0) p14).f;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$a0) p14).f = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript$a0 v4 = v0_8;
        int v1_3;
        Object v14_4;
        int v1_9;
        Object v5_8;
        int v2_0;
        Object v14_28;
        int v1_1;
        Object v14_7 = v4.d;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_7);
                Object v14_27 = com.yunke.rpa.api.By.a.z("发作品").d0("com.ss.android.yumme.video").w0(1);
                v4.a = this;
                v4.f = 1;
                v14_7 = v14_27.l0(3000, v4);
                if (v14_7 != v0_2) {
                    v1_9 = this;
                    v14_28 = ((com.yunke.rpa.uni.UiObject) v14_7);
                    if (v14_28 != null) {
                        int v1_11 = v14_28;
                        Object v14_33 = v1_9;
                        if (v1_11 != 0) {
                            v4.a = v14_33;
                            v4.f = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 2, 0) != v0_2) {
                                v1_3 = v14_33;
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("已点击发布，等待发布完成...");
                                v4.a = v1_3;
                                v4.f = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                    v4.a = v1_3;
                                    v4.f = 5;
                                    if (v1_3.s0(v4) != v0_2) {
                                        v2_0 = System.currentTimeMillis();
                                        v14_4 = 0;
                                        if ((System.currentTimeMillis() - v2_0) >= 30000) {
                                            return new com.yunke.helper.newScript.core.StepResult$Failed("点击发布后未离开发布页");
                                        } else {
                                            if (!com.yunke.helper.script.Script.a.h()) {
                                                Object v5_6 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.e();
                                                v4.a = v1_3;
                                                v4.b = v2_0;
                                                v4.c = v14_4;
                                                v4.f = 6;
                                                Object v5_7 = v5_6.b(v4);
                                                if (v5_7 != v0_2) {
                                                    v1_1 = v14_4;
                                                    v14_7 = v5_7;
                                                    v5_8 = v1_3;
                                                    if (((Boolean) v14_7).booleanValue()) {
                                                        if (v1_1 != 0) {
                                                            v4.a = v5_8;
                                                            v4.b = v2_0;
                                                            v4.c = v1_1;
                                                            v4.f = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                                                v14_4 = v1_1;
                                                            } else {
                                                                return v0_2;
                                                            }
                                                        } else {
                                                            v4.a = v5_8;
                                                            v4.b = v2_0;
                                                            v4.c = 1;
                                                            v4.f = 7;
                                                            if (v5_8.s0(v4) != v0_2) {
                                                                v14_4 = 1;
                                                            } else {
                                                                return v0_2;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发布成功");
                                                        v5_8.x("已离开发布页，发布完成");
                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                    }
                                                } else {
                                                    return v0_2;
                                                }
                                            } else {
                                                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                                            }
                                        }
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    return v0_2;
                                }
                            } else {
                                return v0_2;
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到「发作品」按钮");
                        }
                    } else {
                        Object v14_32 = com.yunke.rpa.api.By.a.R0("发作品").d0("com.ss.android.yumme.video").w0(1);
                        v4.a = v1_9;
                        v4.f = 2;
                        v14_7 = v14_32.l0(2000, v4);
                        if (v14_7 != v0_2) {
                            v14_28 = ((com.yunke.rpa.uni.UiObject) v14_7);
                        } else {
                            return v0_2;
                        }
                    }
                } else {
                    return v0_2;
                }
            case 1:
                v1_9 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 2:
                v1_9 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 3:
                v1_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 4:
                v1_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 5:
                v1_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 6:
                v1_1 = v4.c;
                v2_0 = v4.b;
                v5_8 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 7:
            case 8:
                v1_1 = v4.c;
                v2_0 = v4.b;
                v5_8 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v1_3 = v5_8;
    }

    private final Object w0(kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v0_6;
        if (!(p13 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b0)) {
            v0_6 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b0(this, p13);
        } else {
            v0_6 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b0) p13);
            String v1_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b0) p13).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$b0) p13).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v2_2;
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v0_2;
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v0_1;
        Boolean v13_5 = v0_6.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7 = 0;
        switch (v0_6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_5);
                this.x("selectFirstVideoItem 开始");
                if (!com.yunke.helper.script.Script.a.h()) {
                    Boolean v13_38 = com.yunke.rpa.api.By.a.A("未选中").d0("com.ss.android.yumme.video").w0(1);
                    v0_6.a = this;
                    v0_6.d = 1;
                    v13_5 = v13_38.l0(2000, v0_6);
                    if (v13_5 != v1_1) {
                        v2_2 = this;
                        Boolean v13_39 = ((com.yunke.rpa.uni.UiObject) v13_5);
                        if (v13_39 != null) {
                            String v9_2 = v13_39.l();
                            StringBuilder v10_1 = new StringBuilder();
                            v10_1.append("selectFirstVideoItem：点击角标 bounds=");
                            v10_1.append(v9_2);
                            v2_2.x(v10_1.toString());
                            v0_6.a = v2_2;
                            v0_6.d = 3;
                            if (v2_2.k0(v13_39, v0_6) != v1_1) {
                                v0_6.a = v2_2;
                                v0_6.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_6) != v1_1) {
                                    v0_6.a = v2_2;
                                    v0_6.d = 5;
                                    v13_5 = v2_2.p0(v0_6);
                                    if (v13_5 != v1_1) {
                                        if (v13_5 == null) {
                                            Boolean v13_4 = com.yunke.rpa.api.By.a.A("未选中").d0("com.ss.android.yumme.video").w0(1);
                                            v0_6.a = v2_2;
                                            v0_6.d = 6;
                                            v13_5 = v13_4.l0(1000, v0_6);
                                            if (v13_5 != v1_1) {
                                                Boolean v13_6 = ((com.yunke.rpa.uni.UiObject) v13_5);
                                                if (v13_6 != null) {
                                                    int v3_1 = v13_6.l();
                                                    StringBuilder v6_1 = new StringBuilder();
                                                    v6_1.append("selectFirstVideoItem：补点角标 bounds=");
                                                    v6_1.append(v3_1);
                                                    v2_2.x(v6_1.toString());
                                                    v0_6.a = v2_2;
                                                    v0_6.d = 7;
                                                    if (v2_2.k0(v13_6, v0_6) != v1_1) {
                                                        v0_6.a = v2_2;
                                                        v0_6.d = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_6) != v1_1) {
                                                            v0_6.a = v2_2;
                                                            v0_6.d = 9;
                                                            v13_5 = v2_2.p0(v0_6);
                                                            if (v13_5 != v1_1) {
                                                                v0_1 = v2_2;
                                                                if (v13_5 != null) {
                                                                    v7 = 1;
                                                                }
                                                                Boolean v13_12 = new StringBuilder();
                                                                v13_12.append("selectFirstVideoItem：补点后确认按钮存在=");
                                                                v13_12.append(v7);
                                                                v0_1.x(v13_12.toString());
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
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
                                                    v2_2.x("selectFirstVideoItem：补点前未找到「未选中」角标");
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            v2_2.x("selectFirstVideoItem：已勾选视频素材");
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                            Boolean v13_22 = com.yunke.rpa.api.By.a.A("已选中").d0("com.ss.android.yumme.video").w0(1);
                            v0_6.a = v2_2;
                            v0_6.d = 2;
                            v13_5 = v13_22.l0(500, v0_6);
                            if (v13_5 != v1_1) {
                                v0_2 = v2_2;
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    this.x("selectFirstVideoItem：任务被中断");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            case 2:
                v0_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            case 3:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            case 4:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            case 5:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            case 6:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            case 7:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            case 8:
                v2_2 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            case 9:
                v0_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (((com.yunke.rpa.uni.UiObject) v13_5) == null) {
            v0_2.x("selectFirstVideoItem：未找到「未选中」角标");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            v0_2.x("selectFirstVideoItem：素材已处于勾选状态");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object x0(kotlin.coroutines.Continuation p24)
    {
        String v2_1;
        if (!(p24 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c0)) {
            v2_1 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c0(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c0) p24);
            int v3_13 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c0) p24).f;
            if ((v3_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c0) p24).f = (v3_13 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c0 v6 = v2_1;
        com.yunke.helper.newScript.core.StepResult$Failed v1_36;
        com.yunke.helper.newScript.core.StepResult$Failed v1_4;
        int v3_4;
        int v3_9;
        int v4_2;
        int v3_6;
        int v7_3;
        int v9;
        int v3_0;
        com.yunke.helper.newScript.core.StepResult$Failed v1_3 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                com.yunke.helper.newScript.core.StepResult$Failed v1_2 = com.yunke.rpa.api.By.a.X("com.ss.android.yumme.video:id/tv_title").d0("com.ss.android.yumme.video").w0(1);
                v6.a = this;
                v6.f = 1;
                v1_3 = v1_2.l0(3000, v6);
                if (v1_3 != v2_2) {
                    v3_0 = this;
                    v1_4 = ((com.yunke.rpa.uni.UiObject) v1_3);
                    if (v1_4 != null) {
                        int v3_2 = v1_4;
                        com.yunke.helper.newScript.core.StepResult$Failed v1_8 = v3_0;
                        if (v3_2 != 0) {
                            v6.a = v1_8;
                            v6.f = 3;
                            v9 = 1;
                            if (com.yunke.rpa.uni.UiObject.B(v3_2, 0, 0, v6, 2, 0) != v2_2) {
                                v3_4 = v1_8;
                                v6.a = v3_4;
                                v6.f = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                    v6.a = v3_4;
                                    v6.f = 5;
                                    v1_3 = v3_4.n0(v6);
                                    if (v1_3 != v2_2) {
                                        if (((Boolean) v1_3).booleanValue()) {
                                            v6.a = v3_4;
                                            v6.f = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                v6.a = v3_4;
                                                v6.f = 7;
                                                v1_3 = v3_4.y0(v6);
                                                if (v1_3 != v2_2) {
                                                    if (((Boolean) v1_3).booleanValue()) {
                                                        v6.a = v3_4;
                                                        v6.f = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                            v6.a = v3_4;
                                                            v6.f = 9;
                                                            v1_3 = v3_4.w0(v6);
                                                            if (v1_3 != v2_2) {
                                                                if (((Boolean) v1_3).booleanValue()) {
                                                                    v4_2 = new kotlin.jvm.internal.Ref$BooleanRef();
                                                                    v7_3 = v3_4;
                                                                    v3_6 = 0;
                                                                    if (v3_6 >= 3) {
                                                                        if (v4_2.element) {
                                                                            v1_36 = 0;
                                                                            if (v1_36 >= 2) {
                                                                                return new com.yunke.helper.newScript.core.StepResult$Failed("去发布/下一步后未进入发布编辑页");
                                                                            } else {
                                                                                int v3_8 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.e();
                                                                                v6.a = 0;
                                                                                v6.b = 0;
                                                                                v6.c = v1_36;
                                                                                v6.f = 14;
                                                                                int v3_10 = v3_8.b(v6);
                                                                                if (v3_10 != v2_2) {
                                                                                    v3_9 = v1_36;
                                                                                    v1_3 = v3_10;
                                                                                    if (!((Boolean) v1_3).booleanValue()) {
                                                                                        v6.c = v3_9;
                                                                                        v6.f = 15;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                                            v1_36 = (v3_9 + 1);
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入发布编辑页...");
                                                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return new com.yunke.helper.newScript.core.StepResult$Failed("勾选视频后未找到「去发布/下一步」按钮");
                                                                        }
                                                                    } else {
                                                                        com.yunke.helper.newScript.core.StepResult$Failed v1_27 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.e();
                                                                        v6.a = v7_3;
                                                                        v6.b = v4_2;
                                                                        v6.c = v3_6;
                                                                        v6.f = 10;
                                                                        v1_3 = v1_27.b(v6);
                                                                        if (v1_3 != v2_2) {
                                                                            if (!((Boolean) v1_3).booleanValue()) {
                                                                                v6.a = v7_3;
                                                                                v6.b = v4_2;
                                                                                v6.c = v3_6;
                                                                                v6.f = 11;
                                                                                v1_3 = v7_3.p0(v6);
                                                                                if (v1_3 != v2_2) {
                                                                                    int v16_2 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                                    if (v16_2 == 0) {
                                                                                        v6.a = v7_3;
                                                                                        v6.b = v4_2;
                                                                                        v6.c = v3_6;
                                                                                        v6.f = 13;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                                                                                            v3_6 += v9;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        v6.a = v7_3;
                                                                                        v6.b = v4_2;
                                                                                        v6.c = v3_6;
                                                                                        v6.f = 12;
                                                                                        com.yunke.helper.newScript.dy.TiktokSelectPublishScript$c0 v19 = v6;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v16_2, 0, 0, v19, 2, 0) != v2_2) {
                                                                                            v6 = v19;
                                                                                            v4_2.element = v9;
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
                                                                    return new com.yunke.helper.newScript.core.StepResult$Failed("目录内未找到可勾选的视频素材");
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return new com.yunke.helper.newScript.core.StepResult$Failed("未找到「视频」筛选 tab");
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            String v2_9 = com.yunke.common.b.b();
                                            int v3_12 = new StringBuilder();
                                            v3_12.append("未找到相册目录：");
                                            v3_12.append(v2_9);
                                            return new com.yunke.helper.newScript.core.StepResult$Failed(v3_12.toString());
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到「所有照片」目录入口");
                        }
                    } else {
                        com.yunke.helper.newScript.core.StepResult$Failed v1_7 = com.yunke.rpa.api.By.a.R0("所有照片").d0("com.ss.android.yumme.video");
                        v6.a = v3_0;
                        v6.f = 2;
                        v1_3 = v1_7.l0(2000, v6);
                        if (v1_3 != v2_2) {
                            v1_4 = ((com.yunke.rpa.uni.UiObject) v1_3);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_0 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 2:
                v3_0 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 4:
                v3_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 5:
                v3_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 6:
                v3_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 7:
                v3_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 8:
                v3_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 9:
                v3_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 10:
                v3_6 = v6.c;
                v4_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v7_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 11:
                v3_6 = v6.c;
                v4_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v7_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 12:
                v3_6 = v6.c;
                v4_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v7_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 13:
                v3_6 = v6.c;
                v4_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v7_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9 = 1;
                break;
            case 14:
                v3_9 = v6.c;
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 15:
                v3_9 = v6.c;
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object y0(kotlin.coroutines.Continuation p15)
    {
        String v0_5;
        if (!(p15 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d0)) {
            v0_5 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d0(this, p15);
        } else {
            v0_5 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d0) p15);
            android.graphics.Rect v1_5 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d0) p15).g;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$d0) p15).g = (v1_5 - -2147483648);
            }
        }
        android.graphics.Rect v15_11;
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript v11;
        String v0_3;
        java.util.List v2_5;
        android.graphics.Rect v1_1;
        java.util.List v2_1;
        int v6_2;
        android.graphics.Rect v15_2 = v0_5.e;
        android.graphics.Rect v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_2 = v0_5.g;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v15_2);
            v15_11 = kotlin.collections.CollectionsKt.emptyList();
            v11 = v0_5;
            v2_5 = 0;
            v0_3 = this;
            Object v7_7 = 0;
            if (v2_5 >= 10) {
                v2_1 = v15_11;
                if (!v2_1.isEmpty()) {
                    android.graphics.Rect v15_21 = v2_1.iterator();
                    if (v15_21.hasNext()) {
                        v7_7 = v15_21.next();
                        if (v15_21.hasNext()) {
                            int v6_12 = ((com.yunke.rpa.uni.UiObject) v7_7).l().top;
                            do {
                                boolean v8_5 = v15_21.next();
                                int v9_4 = ((com.yunke.rpa.uni.UiObject) v8_5).l().top;
                                if (v6_12 > v9_4) {
                                    v7_7 = v8_5;
                                    v6_12 = v9_4;
                                }
                            } while(v15_21.hasNext());
                        }
                    }
                    Object v7_0 = ((com.yunke.rpa.uni.UiObject) v7_7);
                    if (v7_0 != null) {
                        android.graphics.Rect v15_1 = v7_0.l();
                        Object v3_0 = v15_1.left;
                        Object v7_4 = (((v15_1.right - v3_0) / 2) + v3_0);
                        Object v3_1 = v15_1.top;
                        boolean v8_4 = (((v15_1.bottom - v3_1) / 2) + v3_1);
                        v11.a = v0_3;
                        v11.b = v2_1;
                        v11.c = v15_1;
                        v11.g = 2;
                        if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v7_4, v8_4, 0, 0, v11, 8, 0) != v1_2) {
                            v1_1 = v15_1;
                            android.graphics.Rect v15_8 = v2_1.size();
                            java.util.List v2_4 = new StringBuilder();
                            v2_4.append("tapVideoTab：已点「视频」tab bounds=");
                            v2_4.append(v1_1);
                            v2_4.append("，候选数=");
                            v2_4.append(v15_8);
                            v0_3.x(v2_4.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    v0_3.x("tapVideoTab：未找到「视频」tab");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                android.graphics.Rect v15_17 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.R0("视频").m("android.widget.Button").d0("com.ss.android.yumme.video").w0(int v5), 0, 1, 0);
                if (v15_17 == null) {
                    v15_17 = kotlin.collections.CollectionsKt.emptyList();
                }
                v6_2 = v15_17;
                if (v6_2.isEmpty()) {
                    v11.a = v0_3;
                    v11.b = v6_2;
                    v11.d = v2_5;
                    v11.g = 1;
                    if (kotlinx.coroutines.DelayKt.delay(300, v11) == v1_2) {
                    }
                } else {
                    v2_1 = v6_2;
                }
            }
            return v1_2;
        } else {
            if (v2_2 == 1) {
                v2_5 = v0_5.d;
                v6_2 = ((java.util.List) v0_5.b);
                Object v7_6 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                v11 = v0_5;
                v0_3 = v7_6;
                v15_11 = v6_2;
                v2_5++;
            } else {
                if (v2_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_1 = ((android.graphics.Rect) v0_5.c);
                    v2_1 = ((java.util.List) v0_5.b);
                    v0_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript) v0_5.a);
                    kotlin.ResultKt.throwOnFailure(v15_2);
                }
            }
        }
        v15_8 = v2_1.size();
        v2_4 = new StringBuilder();
        v2_4.append("tapVideoTab：已点「视频」tab bounds=");
        v2_4.append(v1_1);
        v2_4.append("，候选数=");
        v2_4.append(v15_8);
        v0_3.x(v2_4.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final void z0(String p4, boolean p5)
    {
        com.yunke.helper.newScript.dy.TiktokSelectPublishScript$updateTaskStatus$1 v5_1;
        com.yunke.common.net.g v0 = com.yunke.common.net.d.with();
        com.yunke.common.net.request.TaskCompleteBody vtmp5 = new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.login.l0.C().userId).taskKey(p4).num(1);
        if (p5 == null) {
            v5_1 = 2;
        } else {
            v5_1 = 3;
        }
        v0.O0(vtmp5.doStatus(v5_1)).enqueue(new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$updateTaskStatus$1());
        return;
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.newScript.dy.TiktokSelectPublishScript$z)) {
            v0_3 = new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$z(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$z) p5);
            StringBuilder v1_4 = ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$z) p5).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$z) p5).c = (v1_4 - -2147483648);
            }
        }
        kotlin.Unit v5_1 = v0_3.a;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_3.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.c = 1;
            if (super.A(v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        kotlin.Unit v5_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_5 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("正在执行");
        v1_3.append(v0_5);
        v1_3.append("任务");
        v5_6.j(v1_3.toString());
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化参数与必填校验", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$g(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("检查应用安装", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$h(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Logic("下载封面素材", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$i(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v13_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动抖音精选并进入主页", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$j(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_4 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a;
        com.yunke.helper.newScript.core.ScriptStep$Action v14_5 = new com.yunke.helper.newScript.core.ScriptStep$Action("进入素材选择页", v2_4.d(), new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$k(0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v15_5 = new com.yunke.helper.newScript.core.ScriptStep$Logic("选择视频素材并去发布", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$l(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v16_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("填写标题与描述", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$m(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v17_6 = new com.yunke.helper.newScript.core.ScriptStep$Action("进入封面编辑页", v2_4.b(), new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$n(0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v18_6 = new com.yunke.helper.newScript.core.ScriptStep$Logic("选择相册封面并保存", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$o(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v19_0 = new com.yunke.helper.newScript.core.ScriptStep$Logic("发布作品", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$e(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v20_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("返回抖音精选主页", new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$f(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_3 = new com.yunke.helper.newScript.core.ScriptStep[11];
        v2_3[0] = v1_4;
        v2_3[1] = v11_1;
        v2_3[2] = v12_2;
        v2_3[3] = v13_4;
        v2_3[4] = v14_5;
        v2_3[5] = v15_5;
        v2_3[6] = v16_4;
        v2_3[7] = v17_6;
        v2_3[8] = v18_6;
        v2_3[9] = v19_0;
        v2_3[10] = v20_1;
        return kotlin.collections.CollectionsKt.listOf(v2_3);
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.TiktokSelectNodes.a;
        int v1_3 = v0_0.c();
        com.yunke.helper.newScript.core.PageNode v2 = v0_0.d();
        com.yunke.helper.newScript.core.PageNode v3 = v0_0.e();
        java.util.List v0_2 = v0_0.b();
        com.yunke.helper.newScript.core.PageNode[] v4_0 = new com.yunke.helper.newScript.core.PageNode[4];
        v4_0[0] = v1_3;
        v4_0[1] = v2;
        v4_0[2] = v3;
        v4_0[3] = v0_2;
        return kotlin.collections.CollectionsKt.listOf(v4_0);
    }

    protected String v()
    {
        return this.i;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p6, kotlin.coroutines.Continuation p7)
    {
        String v2_1;
        int v7_0 = (p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Success);
        kotlin.Unit v6_3 = p6.a();
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v0_0 = this.k;
        String v1_1 = this.l;
        if (v7_0 == 0) {
            v2_1 = "，发布失败";
        } else {
            v2_1 = "，发布成功";
        }
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append("任务结束：");
        v3_3.append(v6_3);
        v3_3.append("，标题=");
        v3_3.append(v0_0);
        v3_3.append("，封面=");
        v3_3.append(v1_1);
        v3_3.append(v2_1);
        this.x(v3_3.toString());
        if (this.j.length() > 0) {
            this.z0(this.j, v7_0);
        }
        int v7_1;
        kotlin.Unit v6_9 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v6_9.setType("tiktok_select_send");
        v6_9.setCount(v7_0);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v0_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v0_3.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDyPlatform());
        v0_3.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.Script.a.h()) {
            if (v7_0 == 0) {
                v7_1 = 3;
            } else {
                v7_1 = 1;
            }
        } else {
            v7_1 = 2;
        }
        v0_3.setStatus(v7_1);
        int v7_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v7_3.setType(1);
        v7_3.setTitle(v7_3.getTitle());
        String v1_6 = v7_3.getTitle();
        String v2_2 = this.l;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("抖音精选发布视频《");
        v3_1.append(v1_6);
        v3_1.append("》，封面：");
        v3_1.append(v2_2);
        v7_3.setContent(v3_1.toString());
        v0_3.setContents(kotlin.collections.CollectionsKt.listOf(v7_3));
        v6_9.setInfo(v0_3);
        com.yunke.helper.task.TaskId.putStatsCountModel(v6_9);
        return kotlin.Unit.INSTANCE;
    }
}
