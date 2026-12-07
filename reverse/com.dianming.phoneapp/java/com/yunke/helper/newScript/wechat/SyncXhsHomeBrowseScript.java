package com.yunke.helper.newScript.wechat;
public final class SyncXhsHomeBrowseScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int h;
    private final int e;
    private final long f;
    private final String g;

    static SyncXhsHomeBrowseScript()
    {
        return;
    }

    public SyncXhsHomeBrowseScript()
    {
        this(0, 0, 3, 0);
        return;
    }

    public SyncXhsHomeBrowseScript(int p1, long p2)
    {
        this.e = p1;
        this.f = p2;
        this.g = "小红书首页浏览";
        return;
    }

    public synthetic SyncXhsHomeBrowseScript(int p2, long p3, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 2;
        }
        if ((p5 & 2) != 0) {
            p3 = 4000;
        }
        this(p2, p3);
        return;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.U(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.V(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.X(p1);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Z(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a0(p1);
    }

    private final Object U(kotlin.coroutines.Continuation p17)
    {
        String v2_1;
        if (!(p17 instanceof com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$a)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$a(this, p17);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$a) p17);
            String v3_4 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$a) p17).f;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$a) p17).f = (v3_4 - -2147483648);
            }
        }
        long v1_9;
        int v10;
        Object v4_2;
        long v1_25;
        com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript v11_0;
        Object v4_0;
        com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript v11_1;
        long v1_1 = v2_1.d;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_25 = this.e;
                if (1 > v1_25) {
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                } else {
                    v4_2 = this;
                    v10 = 1;
                    if (!v4_2.W()) {
                        com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript v11_13 = com.yunke.helper.script.Script.a.n();
                        String v12_0 = v4_2.e;
                        int v13_1 = new StringBuilder();
                        v13_1.append("开始浏览第 ");
                        v13_1.append(v10);
                        v13_1.append("/");
                        v13_1.append(v12_0);
                        v13_1.append(" 个笔记");
                        com.yunke.util.j.a(v11_13, v13_1.toString());
                        com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript v11_15 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        int v13_3 = v4_2.e;
                        StringBuilder v15_1 = new StringBuilder();
                        v15_1.append("浏览第 ");
                        v15_1.append(v10);
                        v15_1.append("/");
                        v15_1.append(v13_3);
                        v15_1.append(" 个笔记");
                        v11_15.f(v15_1.toString());
                        v2_1.a = v4_2;
                        v2_1.b = v10;
                        v2_1.c = v1_25;
                        v2_1.f = 1;
                        long v5_2 = com.yunke.helper.script.util.XhsScriptUtil.a.h(v2_1);
                        if (v5_2 != v3_1) {
                            v11_0 = v4_2;
                            v4_0 = v1_25;
                            v1_1 = v5_2;
                            if (((Boolean) v1_1).booleanValue()) {
                                v2_1.a = v11_0;
                                v2_1.b = v10;
                                v2_1.c = v4_0;
                                v2_1.f = 2;
                                if (v11_0.X(v2_1) != v3_1) {
                                    v2_1.a = v11_0;
                                    v2_1.b = v10;
                                    v2_1.c = v4_0;
                                    v2_1.f = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                        v2_1.a = v11_0;
                                        v2_1.b = v10;
                                        v2_1.c = v4_0;
                                        v2_1.f = 4;
                                        v1_1 = v11_0.Y(v2_1);
                                        if (v1_1 != v3_1) {
                                            v1_9 = ((Boolean) v1_1).booleanValue();
                                            if (v1_9 != 0) {
                                                if (v1_9 != 0) {
                                                    long v5_6 = v11_0.f;
                                                    v2_1.a = v11_0;
                                                    v2_1.b = v10;
                                                    v2_1.c = v4_0;
                                                    v2_1.f = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(v5_6, v2_1) != v3_1) {
                                                        if (!v11_0.W()) {
                                                            v11_1 = v11_0.c0();
                                                            long v5_7 = v11_1.f;
                                                            v2_1.a = v11_1;
                                                            v2_1.b = v10;
                                                            v2_1.c = v4_0;
                                                            v2_1.f = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(v5_7, v2_1) != v3_1) {
                                                                if (!v11_1.W()) {
                                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                    v2_1.a = v11_1;
                                                                    v2_1.b = v10;
                                                                    v2_1.c = v4_0;
                                                                    v2_1.f = 9;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                                        v1_25 = v4_0;
                                                                        v4_2 = v11_1;
                                                                        if (v10 == v1_25) {
                                                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                        } else {
                                                                            v10++;
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    String v2_4 = new StringBuilder();
                                                    v2_4.append("第 ");
                                                    v2_4.append(v10);
                                                    v2_4.append(" 个笔记进入失败：未找到笔记卡片");
                                                    return new com.yunke.helper.newScript.core.StepResult$Failed(v2_4.toString());
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未找到笔记卡片，下滑后重试");
                                                v11_0 = v11_0.b0();
                                                v2_1.a = v11_0;
                                                v2_1.b = v10;
                                                v2_1.c = v4_0;
                                                v2_1.f = 5;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                    v2_1.a = v11_0;
                                                    v2_1.b = v10;
                                                    v2_1.c = v4_0;
                                                    v2_1.f = 6;
                                                    v1_1 = v11_0.Y(v2_1);
                                                    if (v1_1 != v3_1) {
                                                        v1_9 = ((Boolean) v1_1).booleanValue();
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
                                return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
                            }
                        } else {
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("手动中断");
                    }
                }
            case 1:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_0 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_0 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_0 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_0 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_0 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_0 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_0 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_1 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v4_0 = v2_1.c;
                v10 = v2_1.b;
                v11_1 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    private final Object V(kotlin.coroutines.Continuation p2)
    {
        if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装小红书");
        }
    }

    private final boolean W()
    {
        return com.yunke.helper.script.Script.a.h();
    }

    private final Object X(kotlin.coroutines.Continuation p9)
    {
        int v0_3;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$b)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$b(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$b) p9);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$b) p9).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$b) p9).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$b v4 = v0_3;
        Object v9_1 = v4.a;
        int v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("首页");
            v4.c = 1;
            v9_1 = v9_4.l0(1500, v4);
            if (v9_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_5 != null) {
                    int v3_0 = v1_5.u0();
                    if ((v3_0 == 0) || ((!v3_0.isClickable()) || (!v3_0.isEnabled()))) {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v3_0, 0, 0, 2, 0);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object Y(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$g)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$g(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$g) p12);
            long v1_3 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$g) p12).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$g) p12).c = (v1_3 - -2147483648);
            }
        }
        IllegalStateException v12_8;
        com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$g v6 = v0_4;
        IllegalStateException v12_3 = v6.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v6.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_3);
            IllegalStateException v12_7 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("笔记").w0(1);
            v6.c = 1;
            v12_3 = v12_7.l0(2000, v6);
            if (v12_3 != v0_2) {
                v12_8 = ((com.yunke.rpa.uni.UiObject) v12_3);
                if (v12_8 != null) {
                    IllegalStateException v12_13 = v12_8.l();
                    int v2_3 = ((v12_13.left + v12_13.right) / 2);
                    int v3_2 = ((v12_13.top + v12_13.bottom) / 2);
                    v6.c = 3;
                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v2_3, v3_2, 0, 0, v6, 8, 0) != v0_2) {
                        v6.c = 4;
                        if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v0_2) {
                            IllegalStateException v12_21 = com.yunke.helper.newScript.nodes.XhsNodes.a.e();
                            v6.c = 5;
                            IllegalStateException v12_22 = v12_21.b(v6);
                            if (v12_22 != v0_2) {
                                return v12_22;
                            }
                        }
                    }
                } else {
                    IllegalStateException v12_12 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("视频").w0(1);
                    v6.c = 2;
                    v12_3 = v12_12.l0(1000, v6);
                    if (v12_3 != v0_2) {
                        v12_8 = ((com.yunke.rpa.uni.UiObject) v12_3);
                        if (v12_8 != null) {
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_3);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_3);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v12_3);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v12_3);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v12_3);
                                return v12_3;
                            }
                        }
                    }
                }
            }
        }
        return v0_2;
    }

    private final Object Z(kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.newScript.core.StepResult$Success v6_3 = com.yunke.helper.script.Script.a.n();
        String v0_3 = this.e;
        long v1 = this.f;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("小红书首页浏览启动：browseCount=");
        v3_1.append(v0_3);
        v3_1.append(", stayMs=");
        v3_1.append(v1);
        com.yunke.util.j.a(v6_3, v3_1.toString());
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("开始执行小红书首页浏览任务");
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object a0(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$h)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$h(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$h) p11);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$h) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$h) p11).d = (v1_2 - -2147483648);
            }
        }
        long v2_3;
        Object v11_4 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_4);
            Object v11_5 = kotlinx.coroutines.Dispatchers.getMain();
            long v2_2 = new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$i(0);
            v0_3.a = this;
            v0_3.d = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v11_5, v2_2, v0_3) != v1_1) {
                v2_3 = this;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动小红书中...");
                v0_3.a = v2_3;
                v0_3.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(3000, v0_3) != v1_1) {
                    if (!v2_3.W()) {
                        v0_3.a = v2_3;
                        v0_3.d = 3;
                        v11_4 = com.yunke.helper.script.util.XhsScriptUtil.a.h(v0_3);
                        if (v11_4 != v1_1) {
                            if (((Boolean) v11_4).booleanValue()) {
                                if (!v2_3.W()) {
                                    v0_3.a = 0;
                                    v0_3.d = 4;
                                    if (v2_3.X(v0_3) != v1_1) {
                                        v0_3.d = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) == v1_1) {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_3 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v11_4);
                } else {
                    if (v2_0 == 3) {
                        v2_3 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript) v0_3.a);
                        kotlin.ResultKt.throwOnFailure(v11_4);
                    } else {
                        if (v2_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v11_4);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v11_4);
                            }
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final void b0()
    {
        int v0 = com.blankj.utilcode.util.g1.d();
        int v1_0 = com.blankj.utilcode.util.g1.c();
        int v3 = (v0 / 2);
        com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, v3, (v1_0 / 3), v3, ((v1_0 * 2) / 3), 500, 0, 0, 64, 0);
        return;
    }

    private final void c0()
    {
        int v0_0 = com.blankj.utilcode.util.g1.d();
        int v1 = com.blankj.utilcode.util.g1.c();
        int v3 = (v0_0 / 2);
        com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, v3, ((v1 * 4) / 5), v3, (v1 / 5), 500, 0, 0, 64, 0);
        return;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化参数", new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$c(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("检查应用安装", new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$d(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动小红书并导航到首页", new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$e(this, 0), 0, 0, 0, 0, 60, 0);
        String v2_0 = this.e;
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("浏览 ");
        v3_2.append(v2_0);
        v3_2.append(" 个笔记");
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {v1_1, v11_1, v12_2, new com.yunke.helper.newScript.core.ScriptStep$Logic(v3_2.toString(), new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$f(this, 0), 0, 0, 0, 0, 60, 0)}));
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.XhsNodes.a;
        int v1_0 = v0_0.d();
        java.util.List v0_2 = v0_0.e();
        com.yunke.helper.newScript.core.PageNode[] v2_1 = new com.yunke.helper.newScript.core.PageNode[2];
        v2_1[0] = v1_0;
        v2_1[1] = v0_2;
        return kotlin.collections.CollectionsKt.listOf(v2_1);
    }

    protected String v()
    {
        return this.g;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p5, kotlin.coroutines.Continuation p6)
    {
        int v5_2;
        int v5_1 = (p5 instanceof com.yunke.helper.newScript.core.ScriptResult$Success);
        com.yunke.common.net.entity.AppTaskHistoryModel v6_1 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v6_1.setType("xhs_home_browse");
        v6_1.setCount(1);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v1_1 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v1_1.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getXHSPlatform());
        v1_1.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!this.W()) {
            if (v5_1 == 0) {
                v5_2 = 3;
            } else {
                v5_2 = 1;
            }
        } else {
            v5_2 = 2;
        }
        v1_1.setStatus(v5_2);
        int v5_4 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v5_4.setType(1);
        String v0_0 = this.e;
        StringBuilder v2_4 = new StringBuilder();
        v2_4.append("首页浏览[");
        v2_4.append(v0_0);
        v2_4.append("]个笔记");
        v5_4.setContent(v2_4.toString());
        v1_1.setContents(kotlin.collections.CollectionsKt.listOf(v5_4));
        v6_1.setInfo(v1_1);
        com.yunke.helper.task.TaskId.putStatsCountModel(v6_1);
        return kotlin.Unit.INSTANCE;
    }
}
