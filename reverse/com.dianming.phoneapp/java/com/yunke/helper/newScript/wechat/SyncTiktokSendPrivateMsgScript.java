package com.yunke.helper.newScript.wechat;
public final class SyncTiktokSendPrivateMsgScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int r = 8;
    private final String e;
    private final com.yunke.repository.db.table.AggregateChatModel f;
    private final com.yunke.repository.db.table.AppInstanceModel g;
    private final String h;
    private String i;
    private int j;
    private String k;
    private java.util.List l;
    private boolean m;
    private final java.util.List n;
    private volatile boolean o;
    private java.util.concurrent.Future p;
    private java.util.concurrent.ScheduledExecutorService q;

    static SyncTiktokSendPrivateMsgScript()
    {
        return;
    }

    public SyncTiktokSendPrivateMsgScript(String p17, com.yunke.repository.db.table.AggregateChatModel p18, com.yunke.repository.db.table.AppInstanceModel p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "model");
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v0_1 = ;
v0_1.e = p17;
        v0_1.f = p18;
        v0_1.g = p19;
        v0_1.h = "抖音发私信";
        v0_1.i = "";
        v0_1.k = "";
        v0_1.l = new java.util.ArrayList();
        String v4 = "拒绝";
        String v6 = "暂不公开";
        String v8 = "以后再说";
        String v10 = "知道了";
        String v12 = "仅在使用该应用时允许";
        v0_1.n = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        return;
    }

    public synthetic SyncTiktokSendPrivateMsgScript(String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void O(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0)
    {
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript.g0(p0);
        return;
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.d0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h0(p1, p2);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    public static final synthetic Object V(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    public static final synthetic Object W(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.q0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.r0(p1);
    }

    public static final synthetic Object Y(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.v0(p1, p2);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x0(p1, p2);
    }

    private final Object d0(kotlin.coroutines.Continuation p3)
    {
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.g(this.f);
            this.m = 1;
            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装抖音");
        }
    }

    private final boolean e0()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_2 = this.j;
            if (v2_2 == null) {
                this.j = (v2_2 + 1);
                String v0_1 = v0_0.n();
                String v2_0 = this.i;
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("任务主动中断: ");
                v3_1.append(v2_0);
                com.yunke.util.j.a(v0_1, v3_1.toString());
            }
        }
        return v1;
    }

    private final void f0()
    {
        int v0_1;
        int v0_0 = this.q;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.newScript.wechat.a(this));
        }
        this.p = v0_1;
        return;
    }

    private static final void g0(com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        while ((!p5.o) && ((!p5.e0()) && (!p5.o))) {
            java.util.Iterator v0_1 = p5.n.iterator();
            while (v0_1.hasNext()) {
                if ((!p5.e0()) && (!p5.o)) {
                    try {
                        long v1_3 = p5.k0(((String) v0_1.next()));
                    } catch (Exception) {
                        p5 = p5.z0();
                    }
                    if (v1_3 != 0) {
                        com.yunke.rpa.uni.UiObject.u(v1_3, 0, 0, 2, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------关闭弹窗");
                        Thread.sleep(50);
                    }
                }
            }
        }
        return;
    }

    private final Object h0(int p28, kotlin.coroutines.Continuation p29)
    {
        com.yunke.rpa.api.By v2_1;
        if (!(p29 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$a)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$a(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$a) p29);
            android.view.accessibility.AccessibilityNodeInfo v3_21 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$a) p29).g;
            if ((v3_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$a) p29).g = (v3_21 - -2147483648);
            }
        }
        String v6 = v2_1;
        int v18_1;
        Boolean v8_7;
        Boolean v8_1;
        com.yunke.rpa.api.By v2_6;
        int v12_8;
        Object v4_12;
        Boolean v1_1;
        int v9_0;
        Boolean v7_7;
        Boolean v1_4;
        android.view.accessibility.AccessibilityNodeInfo v3_16;
        android.view.accessibility.AccessibilityNodeInfo v3_13;
        Boolean v8_0;
        android.view.accessibility.AccessibilityNodeInfo v3_6;
        int v11_1;
        Boolean v1_2 = v6.e;
        com.yunke.rpa.api.By v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6.a = this;
                v1_1 = p28;
                v6.c = p28;
                v6.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(5000, v6) != v2_2) {
                    v8_0 = this;
                    android.view.accessibility.AccessibilityNodeInfo v3_3 = com.yunke.rpa.api.By.a.q("TextView").n0("所有照片");
                    v6.a = v8_0;
                    v6.c = v1_1;
                    v6.g = 2;
                    android.view.accessibility.AccessibilityNodeInfo v3_5 = v3_3.l0(1000, v6);
                    if (v3_5 != v2_2) {
                        v3_6 = v1_1;
                        v1_2 = v3_5;
                        Boolean v7_4 = v8_0;
                        Boolean v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        if (v1_3 == null) {
                            v9_0 = 1;
                            v1_4 = 0;
                            v8_1 = v7_4;
                            if (!v8_1.e0()) {
                                Object v4_11 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(v9_0);
                                v6.a = v8_1;
                                v6.c = v3_6;
                                v6.g = 7;
                                v4_12 = v4_11.l0(2000, v6);
                                if (v4_12 != v2_2) {
                                    Object v4_13 = ((com.yunke.rpa.uni.UiObject) v4_12);
                                    if (v4_13 != null) {
                                        Object v4_14 = v4_13.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v9_0));
                                        if (v4_14 != null) {
                                            Object v4_16;
                                            if (v4_14.size() <= v9_0) {
                                                v4_16 = ((com.yunke.rpa.uni.UiObject) v4_14.get(v1_4));
                                            } else {
                                                v4_16 = ((com.yunke.rpa.uni.UiObject) v4_14.get((v4_14.size() - v9_0)));
                                            }
                                            android.view.accessibility.AccessibilityNodeInfo v5_9 = v4_16.p();
                                            if (v5_9 != null) {
                                                if (v3_6 > v5_9) {
                                                    v3_6 = v5_9;
                                                }
                                                android.view.accessibility.AccessibilityNodeInfo v5_10 = v4_16.getChildCount();
                                                if (v5_10 < v3_6) {
                                                    v3_6 = v5_10;
                                                }
                                                v7_7 = v1_4;
                                                v11_1 = v4_16;
                                                if (v7_7 >= v3_6) {
                                                    android.view.accessibility.AccessibilityNodeInfo v3_12 = com.yunke.rpa.api.By.a.q("android.widget.Button").o0("发送");
                                                    v6.a = v8_1;
                                                    v6.b = 0;
                                                    v6.g = 11;
                                                    v3_13 = v3_12.l0(3000, v6);
                                                    if (v3_13 != v2_2) {
                                                        int v12_0 = v6;
                                                        int v9_2 = ((com.yunke.rpa.uni.UiObject) v3_13);
                                                        if (v9_2 == 0) {
                                                            com.yunke.rpa.api.By v2_5 = com.yunke.rpa.api.By.a;
                                                            com.yunke.rpa.api.By.h(v2_5, v1_4, v1_4, 2, 0);
                                                            com.yunke.rpa.api.By.h(v2_5, v1_4, v1_4, 2, 0);
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_4);
                                                        } else {
                                                            v12_0.a = v8_1;
                                                            v12_0.g = 12;
                                                            if (com.yunke.rpa.uni.UiObject.B(v9_2, 0, 0, v12_0, 2, 0) != v2_2) {
                                                                v3_16 = v8_1;
                                                                v6 = v12_0;
                                                                v6.a = v3_16;
                                                                v6.g = 13;
                                                                if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                                                                    v2_6 = v3_16;
                                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v1_4, v1_4, 2, 0);
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v2_6.e0() ^ 1));
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    Object v4_26 = v11_1.o(v7_7);
                                                    if (v4_26 != null) {
                                                        android.view.accessibility.AccessibilityNodeInfo v5_12 = com.yunke.rpa.api.By.a;
                                                        int v10_7 = v4_26.N(v5_12.q("com.bytedance.ies.dmt.ui.widget.DmtTextView").w("复选框").w0(v9_0));
                                                        if (v10_7 == 0) {
                                                            v10_7 = v4_26.N(v5_12.X("com.ss.android.ugc.aweme:id/obb").w0(v9_0));
                                                        }
                                                        if (v10_7 == 0) {
                                                            v10_7 = v4_26.N(v5_12.X("com.ss.android.ugc.aweme:id/n92").w0(v9_0));
                                                        }
                                                        if (v10_7 != 0) {
                                                            v18_1 = v9_0;
                                                            com.yunke.rpa.uni.UiObject v19_0 = v5_12.y(v10_7.unwrap());
                                                            if (v19_0 != null) {
                                                                v6.a = v8_1;
                                                                v6.b = v11_1;
                                                                v6.c = v7_7;
                                                                v6.d = v3_6;
                                                                v6.g = 9;
                                                                if (com.yunke.rpa.uni.UiObject.B(v19_0, 0, 0, v6, 2, 0) == v2_2) {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            v18_1 = v9_0;
                                                            int v20_1 = (v4_26.l().right - ((v4_26.l().right - v4_26.l().left) / 25));
                                                            int v21_1 = (v4_26.l().top + ((v4_26.l().bottom - v4_26.l().top) / 25));
                                                            v6.a = v8_1;
                                                            v6.b = v11_1;
                                                            v6.c = v7_7;
                                                            v6.d = v3_6;
                                                            v6.g = 8;
                                                            if (com.yunke.rpa.api.By.R(v5_12, v20_1, v21_1, 0, 0, v6, 8, 0) == v2_2) {
                                                                return v2_2;
                                                            }
                                                        }
                                                        v12_8 = v8_1;
                                                        v8_7 = v7_7;
                                                        v6.a = v12_8;
                                                        v6.b = v11_1;
                                                        v6.c = v8_7;
                                                        v6.d = v3_6;
                                                        v6.g = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_4);
                                                    }
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_4);
                                            }
                                        }
                                    }
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_4);
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_4);
                            }
                        } else {
                            v6.a = v7_4;
                            v6.c = v3_6;
                            v6.g = 3;
                            v9_0 = 1;
                            v1_4 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v6, 2, 0) != v2_2) {
                                v8_1 = v7_4;
                                v6.a = v8_1;
                                v6.c = v3_6;
                                v6.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                    v6.a = v8_1;
                                    v6.c = v3_6;
                                    v6.g = 5;
                                    if (v8_1.l0(v6) != v2_2) {
                                        v6.a = v8_1;
                                        v6.c = v3_6;
                                        v6.g = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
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
                android.view.accessibility.AccessibilityNodeInfo v3_22 = v6.c;
                v8_0 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v3_22;
                break;
            case 2:
                v3_6 = v6.c;
                v8_0 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_6 = v6.c;
                v8_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 1;
                v1_4 = 0;
                break;
            case 4:
                v3_6 = v6.c;
                v8_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 1;
                v1_4 = 0;
                break;
            case 5:
                v3_6 = v6.c;
                v8_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 1;
                v1_4 = 0;
                break;
            case 6:
                v3_6 = v6.c;
                v8_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 1;
                v1_4 = 0;
                break;
            case 7:
                v3_6 = v6.c;
                v8_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_12 = v1_2;
                v9_0 = 1;
                v1_4 = 0;
                break;
            case 8:
            case 9:
                v3_6 = v6.d;
                v8_7 = v6.c;
                v11_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v12_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_1 = 1;
                v1_4 = 0;
                break;
            case 10:
                v3_6 = v6.d;
                v8_7 = v6.c;
                v11_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v12_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18_1 = 1;
                v1_4 = 0;
                break;
            case 11:
                android.view.accessibility.AccessibilityNodeInfo v3_20 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v8_1 = v3_20;
                v3_13 = v1_2;
                v1_4 = 0;
                break;
            case 12:
                v3_16 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_4 = 0;
                break;
            case 13:
                v2_6 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_4 = 0;
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v1_4, v1_4, 2, 0);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v2_6.e0() ^ 1));
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v7_7 = (v8_7 + 1);
        v8_1 = v12_8;
        v9_0 = v18_1;
    }

    private final Object i0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$h)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$h(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$h) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$h) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$h) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v2_1;
        com.yunke.helper.newScript.core.StepResult$Failed v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            this.z0();
            if (!this.e0()) {
                v0_2.a = this;
                v0_2.d = 1;
                v7_1 = this.j0(v0_2);
                if (v7_1 != v1_1) {
                    v2_1 = this;
                    if (!((Boolean) v7_1).booleanValue()) {
                        v0_2.a = v2_1;
                        v0_2.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                            v0_2.a = 0;
                            v0_2.d = 3;
                            v7_1 = v2_1.j0(v0_2);
                            if (v7_1 == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_2.a);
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
        if (!((Boolean) v7_1).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Failed("进入消息搜索页失败");
        } else {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object j0(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$i)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$i(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$i) p15);
            int v1_6 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$i) p15).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$i) p15).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$i v4 = v0_4;
        int v15_6 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10 = 1;
        switch (v4.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_6);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
                int v15_18 = com.yunke.rpa.api.By.a.R0("消息").v("消息，按钮").d0("com.ss.android.ugc.aweme").m("TextView");
                v4.c = 1;
                v15_6 = v15_18.l0(1000, v4);
                if (v15_6 != v0_2) {
                    int v1_11 = ((com.yunke.rpa.uni.UiObject) v15_6);
                    if (v1_11 != 0) {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 2, 0) != v0_2) {
                            v4.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                int v15_24 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("搜索");
                                v4.c = 4;
                                v15_6 = v15_24.l0(2000, v4);
                                if (v15_6 != v0_2) {
                                    int v1_16 = ((com.yunke.rpa.uni.UiObject) v15_6);
                                    if (v1_16 != 0) {
                                        if ((!v1_16.isClickable()) || (!v1_16.isEnabled())) {
                                            v4.c = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_16, 0, 0, v4, 2, 0) != v0_2) {
                                                v4.c = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                                    int v15_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                    v4.c = 7;
                                                    v15_6 = v15_5.l0(2000, v4);
                                                    if (v15_6 != v0_2) {
                                                        if (v15_6 == 0) {
                                                            v10 = 0;
                                                        }
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10);
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v1_16, 0, 0, 2, 0);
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
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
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
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    private final com.yunke.rpa.uni.UiObject k0(String p8)
    {
        try {
            com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v4_0 = v3.q("Button").n0(p8).P(50);
        } catch (Exception) {
            return 0;
        }
        if (v4_0 != null) {
            return v4_0;
        } else {
            int v1_3 = v3.q("Button").v(p8).P(50);
            if (v1_3 == 0) {
                v1_3 = v3.q("TextView").n0(p8).P(50);
                if (v1_3 == 0) {
                    int v0_3 = v3.q("TextView").v(p8).P(50);
                    if (v0_3 != 0) {
                        return v0_3;
                    } else {
                        com.yunke.rpa.uni.UiObject v8_2 = v3.q("ImageView").v(p8).P(50);
                        if ((v8_2 == null) || ((v8_2.l().left <= 100) || (v8_2.l().top <= 100))) {
                            return 0;
                        } else {
                            return v8_2;
                        }
                    }
                }
            }
            return v1_3;
        }
    }

    private final Object l0(kotlin.coroutines.Continuation p15)
    {
        Object v0_2;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$j)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$j(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$j) p15);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$j) p15).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$j) p15).e = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        Object v8_0;
        Object v15_2;
        Object v15_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            v15_2 = 5;
            v2_1 = 0;
            if (v2_1 >= v15_2) {
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                v0_2.e = 4;
                if (kotlinx.coroutines.DelayKt.delay(500, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                int v9_0 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_0, "getSaveDownFile()");
                Object v8_3 = com.yunke.rpa.api.By.a.R0(v9_0).m("TextView");
                v0_2.a = v15_2;
                v0_2.b = v2_1;
                v0_2.e = 1;
                Object v8_4 = v8_3.l0(1000, v0_2);
                if (v8_4 != v1_1) {
                    v8_0 = v15_2;
                    v15_1 = v8_4;
                    Object v11_1 = v0_2;
                    Object v15_5 = ((com.yunke.rpa.uni.UiObject) v15_1);
                    if (v15_5 != null) {
                        v11_1.e = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v15_5, 0, 0, v11_1, 2, 0) != v1_1) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } else {
                        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.s();
                        v11_1.a = v8_0;
                        v11_1.b = v2_1;
                        v11_1.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v11_1) != v1_1) {
                            v0_2 = v11_1;
                            v15_2 = v8_0;
                            v2_1++;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.b;
                v8_0 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.b;
                    v8_0 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v15_1);
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v15_1);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final void m0()
    {
        if (!this.m) {
            this.m = 1;
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.D(this.f);
            return;
        } else {
            return;
        }
    }

    private final void n0()
    {
        if (!this.m) {
            this.m = 1;
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.g(this.f);
            return;
        } else {
            return;
        }
    }

    private final Object o0(kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.newScript.core.StepResult$Success v3_4;
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_SEND_MSG");
        this.i = this.f.getLogId();
        this.l.clear();
        if (!android.text.TextUtils.isEmpty(this.f.getCusWxId())) {
            v3_4 = this.f.getCusWxId();
        } else {
            v3_4 = this.f.getCusNickName();
        }
        if (!android.text.TextUtils.isEmpty(v3_4)) {
            if (v3_4 == null) {
                v3_4 = "";
            }
            this.k = v3_4;
            com.yunke.helper.newScript.core.StepResult$Success v3_8 = com.yunke.helper.service.PrivateSendMessageUtil.a.h(this.f);
            if (v3_8 != null) {
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.l.addAll(v3_8));
            }
            if (!this.l.isEmpty()) {
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.g(this.f);
                this.m = 1;
                return new com.yunke.helper.newScript.core.StepResult$Failed("私信内容为空");
            }
        } else {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.g(this.f);
            this.m = 1;
            return new com.yunke.helper.newScript.core.StepResult$Failed("目标用户信息缺失");
        }
    }

    private final Object p0(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$k)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$k(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$k) p13);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$k) p13).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$k) p13).d = (v1_2 - -2147483648);
            }
        }
        String v2_2;
        Object v13_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            Object v13_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
            v0_2.a = this;
            v0_2.d = 1;
            v13_1 = v13_4.l0(2000, v0_2);
            if (v13_1 != v1_1) {
                v2_2 = this;
                Object v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v13_5 != null) {
                    String v8_1 = com.yunke.helper.script.Script.a.n();
                    String v9_0 = v2_2.k;
                    StringBuilder v10_1 = new StringBuilder();
                    v10_1.append("查询内容");
                    v10_1.append(v9_0);
                    com.yunke.util.j.a(v8_1, v10_1.toString());
                    v13_5.K0(v2_2.k, 0);
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v13_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object q0(kotlin.coroutines.Continuation p12)
    {
        String v0_6;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$l)) {
            v0_6 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$l(this, p12);
        } else {
            v0_6 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$l) p12);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$l) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$l) p12).d = (v1_2 - -2147483648);
            }
        }
        void v2_7;
        void v2_3;
        com.yunke.helper.newScript.core.StepResult$Success v12_3 = v0_6.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        void v2_0 = v0_6.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_3);
            if (!this.e0()) {
                if (this.g == null) {
                    com.yunke.helper.newScript.core.StepResult$Success v12_19 = kotlinx.coroutines.Dispatchers.getMain();
                    void v2_2 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$m(0);
                    v0_6.a = this;
                    v0_6.d = 1;
                    if (kotlinx.coroutines.BuildersKt.withContext(v12_19, v2_2, v0_6) == v1_1) {
                        return v1_1;
                    }
                }
                v2_3 = this;
                com.yunke.helper.utils.WindowConsoleLogUtils v7_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "mContext");
                com.yunke.helper.newScript.core.StepResult$Success v12_24 = com.yunke.helper.utils.AppUtils.a.i(v7_1);
                StringBuilder v9_2 = new StringBuilder();
                v9_2.append("appVersion:");
                v9_2.append(v12_24);
                com.yunke.util.LogUtils.a.c(v9_2.toString());
                com.yunke.helper.utils.WindowConsoleLogUtils v7_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                StringBuilder v9_5 = new StringBuilder();
                v9_5.append("已装版本：抖音V");
                v9_5.append(v12_24);
                v7_4.f(v9_5.toString());
                v0_6.a = v2_3;
                v0_6.d = 2;
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v0_6) != v1_1) {
                    if (!v2_3.e0()) {
                        v2_7 = v2_3.y0();
                        v0_6.a = v2_7;
                        v0_6.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(3000, v0_6) != v1_1) {
                            if (!v2_7.e0()) {
                                v0_6.a = 0;
                                v0_6.d = 4;
                                v12_3 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_6);
                                if (v12_3 == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 == 1) {
                v2_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_6.a);
                    kotlin.ResultKt.throwOnFailure(v12_3);
                } else {
                    if (v2_0 == 3) {
                        v2_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_6.a);
                        kotlin.ResultKt.throwOnFailure(v12_3);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_3);
                        }
                    }
                }
            }
        }
        if (((Boolean) v12_3).booleanValue()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
        }
    }

    private final Object r0(kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$o)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$o(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$o) p14);
            com.yunke.rpa.uni.UiObject v1_10 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$o) p14).c;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$o) p14).c = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$o v4 = v0_4;
        int v14_7 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_5 = v4.c;
        int v9 = 1;
        if (v1_5 == null) {
            kotlin.ResultKt.throwOnFailure(v14_7);
            int v14_16 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").F(2000);
            if ((v14_16 != 0) && (!v14_16.isEmpty())) {
                int v14_18 = ((com.yunke.rpa.uni.UiObject) v14_16.get(0));
                com.yunke.rpa.uni.UiObject v1_9 = v14_18.p();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查询好友");
                int v2_5 = com.yunke.helper.script.Script.a.n();
                int v3_4 = new StringBuilder();
                v3_4.append("准备查询发送列表");
                v3_4.append(v1_9);
                com.yunke.util.j.a(v2_5, v3_4.toString());
                int v2_1 = 0;
                while (v2_1 < v1_9) {
                    if (!this.e0()) {
                        int v3_8 = v14_18.o(v2_1);
                        if (v3_8 != 0) {
                            int v5_2 = com.yunke.rpa.api.By.a;
                            int v6_4 = v3_8.N(v5_2.q("com.bytedance.ies.dmt.ui.widget.DmtTextView").n0("发私信"));
                            if (v6_4 == 0) {
                                v6_4 = v3_8.N(v5_2.R0("发私信").w0(1));
                            }
                            int v5_5;
                            int v3_10 = com.yunke.helper.script.Script.a.n();
                            if (v6_4 != 0) {
                                v5_5 = 0;
                            } else {
                                v5_5 = 1;
                            }
                            StringBuilder v11_2 = new StringBuilder();
                            v11_2.append("准备查询发送人");
                            v11_2.append(v5_5);
                            com.yunke.util.j.a(v3_10, v11_2.toString());
                            if (v6_4 != 0) {
                                if ((!v6_4.isClickable()) || (!v6_4.isEnabled())) {
                                    v4.c = 1;
                                    if (com.yunke.rpa.uni.UiObject.B(v6_4, 0, 0, v4, 2, 0) != v0_2) {
                                        v4.c = 2;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                                            int v14_10 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                            v4.c = 3;
                                            v14_7 = v14_10.l0(3000, v4);
                                            if (v14_7 == v0_2) {
                                                return v0_2;
                                            }
                                        }
                                        if (v14_7 == 0) {
                                            v9 = 0;
                                        }
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9);
                                    }
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v6_4, 0, 0, 2, 0);
                                }
                            } else {
                                if (v2_1 == (v1_9 - 1)) {
                                    break;
                                }
                            }
                        }
                        v2_1++;
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v1_5 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_7);
            } else {
                if (v1_5 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_7);
                } else {
                    if (v1_5 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v14_7);
                    }
                }
            }
        }
    }

    private final void s0()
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

    private final Object t0(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$p)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$p(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$p) p6);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$p) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$p) p6).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v2_1;
        com.yunke.helper.newScript.core.StepResult$Failed v6_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            if (!this.e0()) {
                v0_2.a = this;
                v0_2.d = 1;
                v6_1 = this.p0(v0_2);
                if (v6_1 != v1_1) {
                    v2_1 = this;
                    if (((Boolean) v6_1).booleanValue()) {
                        v0_2.a = 0;
                        v0_2.d = 2;
                        v6_1 = v2_1.r0(v0_2);
                        if (v6_1 == v1_1) {
                            return v1_1;
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("搜索输入失败");
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        }
        if (!((Boolean) v6_1).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到发私信入口");
        } else {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object u0(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$q)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$q(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$q) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$q) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$q) p5).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Failed v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            if (!this.e0()) {
                v0_3.c = 1;
                v5_1 = this.w0(v0_3);
                if (v5_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        if (!((Boolean) v5_1).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Failed("私信发送失败");
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信发送完成");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object v0(java.util.List p19, kotlin.coroutines.Continuation p20)
    {
        Object v1_1;
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v2_0;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$r)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$r(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$r) p20);
            com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v2_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$r) p20).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$r) p20).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v12_5;
        Object v4_5;
        Boolean v0_29;
        Object v4_1;
        Object v4_2;
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_3;
        Object v4_3;
        int v12_0;
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_4;
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_0;
        int v13_3;
        Boolean v0_8 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_8);
                v0_29 = kotlin.collections.CollectionsKt.toMutableList(p19);
                Object v4_18 = com.yunke.helper.script.Script.a.n();
                com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_18 = new StringBuilder();
                v11_18.append("发送内容");
                v11_18.append(v0_29);
                com.yunke.util.j.a(v4_18, v11_18.toString());
                v4_5 = v2_0;
                v1_1.a = v4_5;
                v1_1.b = v0_29;
                v1_1.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                    v11_0 = v0_29;
                    v12_0 = v4_5;
                    if (!v11_0.isEmpty()) {
                        v4_1 = ((com.yunke.repository.db.model.MsgContent) v11_0.remove(0));
                        if (!android.text.TextUtils.isEmpty(v4_1.getAnswer())) {
                            Boolean v0_7 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                            v1_1.a = v12_0;
                            v1_1.b = v11_0;
                            v1_1.c = v4_1;
                            v1_1.g = 2;
                            v0_8 = v0_7.l0(3000, v1_1);
                            if (v0_8 != v3_0) {
                                Object v14_0 = v1_1;
                                Object v1_2 = v11_0;
                                com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_1 = v12_0;
                                Boolean v0_9 = ((com.yunke.rpa.uni.UiObject) v0_8);
                                if (v0_9 != null) {
                                    v14_0.a = v11_1;
                                    v14_0.b = v1_2;
                                    v14_0.c = v4_1;
                                    v14_0.d = v0_9;
                                    v14_0.g = 3;
                                    com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_2 = v0_9;
                                    if (com.yunke.rpa.uni.UiObject.B(v11_2, 0, 0, v14_0, 2, 0) != v3_0) {
                                        v11_3 = v4_1;
                                        v4_2 = v11_2;
                                        v13_3 = v11_1;
                                        v12_5 = v1_2;
                                        v1_1 = v14_0;
                                        v1_1.a = v13_3;
                                        v1_1.b = v12_5;
                                        v1_1.c = v11_3;
                                        v1_1.d = v4_2;
                                        v1_1.g = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                            v4_2.K0(String.valueOf(v11_3.getAnswer()), 0);
                                            v1_1.a = v13_3;
                                            v1_1.b = v12_5;
                                            v1_1.c = 0;
                                            v1_1.d = 0;
                                            v1_1.g = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                v4_3 = v12_5;
                                                v11_4 = v13_3;
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                v1_1.a = v11_4;
                                                v1_1.b = v4_3;
                                                v1_1.g = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                    Boolean v0_23 = com.yunke.rpa.api.By.a.q("ImageView").v("发送").r(1);
                                                    v1_1.a = v11_4;
                                                    v1_1.b = v4_3;
                                                    v1_1.g = 7;
                                                    v0_8 = v0_23.l0(2000, v1_1);
                                                    if (v0_8 != v3_0) {
                                                        Object v14_1 = v1_1;
                                                        Object v1_3 = v11_4;
                                                        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_6 = ((com.yunke.rpa.uni.UiObject) v0_8);
                                                        if (v11_6 != null) {
                                                            if (!v1_3.e0()) {
                                                                if ((!v11_6.isClickable()) || (!v11_6.isEnabled())) {
                                                                    v14_1.a = v1_3;
                                                                    v14_1.b = v4_3;
                                                                    v14_1.g = 8;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v11_6, 0, 0, v14_1, 2, 0) == v3_0) {
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.uni.UiObject.u(v11_6, 0, 0, 2, 0);
                                                                }
                                                                v0_29 = v4_3;
                                                                v4_5 = v1_3;
                                                                v1_1 = v14_1;
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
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
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                }
            case 1:
                Object v4_16 = ((java.util.List) v1_1.b);
                com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_16 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v12_0 = v11_16;
                v11_0 = v4_16;
                break;
            case 2:
                v4_1 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v11_0 = ((java.util.List) v1_1.b);
                v12_0 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 3:
                v4_2 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v11_3 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v12_5 = ((java.util.List) v1_1.b);
                v13_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 4:
                v4_2 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v11_3 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v12_5 = ((java.util.List) v1_1.b);
                v13_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 5:
                v4_3 = ((java.util.List) v1_1.b);
                v11_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 6:
                v4_3 = ((java.util.List) v1_1.b);
                v11_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 7:
                v4_3 = ((java.util.List) v1_1.b);
                v11_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 8:
                Object v4_7 = ((java.util.List) v1_1.b);
                com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v11_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v0_29 = v4_7;
                v4_5 = v11_8;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    private final Object w0(kotlin.coroutines.Continuation p13)
    {
        long v0_5;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$s)) {
            v0_5 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$s(this, p13);
        } else {
            v0_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$s) p13);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$s) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$s) p13).e = (v1_2 - -2147483648);
            }
        }
        long v2_4;
        long v0_1;
        long v2_11;
        long v2_2;
        int v13_23;
        long v9_1;
        int v13_2;
        int v13_9 = v0_5.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_5.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_9);
                v0_5.a = this;
                v0_5.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_5) != v1_1) {
                    v9_1 = this;
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
                    int v13_21 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a;
                    long v2_10 = v13_21.j(v9_1.l);
                    v13_23 = v13_21.k(v9_1.l).size();
                    if (v2_10.isEmpty()) {
                        v2_11 = 0;
                        if (v13_23 <= 0) {
                            v13_2 = v2_11;
                            v2_2 = v9_1;
                            if (v13_2 != 0) {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v0_5.a = v2_2;
                                v0_5.e = 6;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_5) != v1_1) {
                                    v0_1 = v2_2;
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v0_1.e0() ^ 1));
                                } else {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            v0_5.a = v9_1;
                            v0_5.e = 4;
                            v13_9 = v9_1.x0(v13_23, v0_5);
                            if (v13_9 != v1_1) {
                                v2_2 = v9_1;
                                if (((Boolean) v13_9).booleanValue()) {
                                    v0_5.a = v2_2;
                                    v0_5.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(5000, v0_5) != v1_1) {
                                        v13_2 = 1;
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        }
                    } else {
                        v0_5.a = v9_1;
                        v0_5.b = v13_23;
                        v0_5.e = 2;
                        long v2_12 = v9_1.v0(v2_10, v0_5);
                        if (v2_12 != v1_1) {
                            v2_4 = v13_23;
                            v13_9 = v2_12;
                            if (((Boolean) v13_9).booleanValue()) {
                                v13_23 = v2_4;
                                v2_11 = 1;
                            } else {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v0_5.a = 0;
                                v0_5.e = 3;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_5) != v1_1) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                long v2_6 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_9);
                v9_1 = v2_6;
                break;
            case 2:
                v2_4 = v0_5.b;
                v9_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_9);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_9);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 4:
                v2_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_9);
                break;
            case 5:
                v2_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_9);
                break;
            case 6:
                v0_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_9);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v0_1.e0() ^ 1));
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    private final Object x0(int p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$t)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$t(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$t) p15);
            com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v1_10 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$t) p15).e;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$t) p15).e = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$t v4 = v0_3;
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v1_3;
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v1_7;
        Object v15_1 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                Object v15_11 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("关闭面板").w0(1);
                v4.a = this;
                v4.b = p14;
                v4.e = 1;
                v15_1 = v15_11.l0(2000, v4);
                if (v15_1 != v0_1) {
                    v1_7 = this;
                    if (((com.yunke.rpa.uni.UiObject) v15_1) != null) {
                        Object v15_21 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                        v4.a = v1_7;
                        v4.b = p14;
                        v4.e = 4;
                        v15_1 = v15_21.l0(2000, v4);
                        if (v15_1 != v0_1) {
                            com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v9_0 = v1_7;
                            com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v1_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                            if (v1_2 != null) {
                                v4.a = v9_0;
                                v4.b = p14;
                                v4.e = 5;
                                if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v4, 2, 0) != v0_1) {
                                    v1_3 = v9_0;
                                    v4.a = 0;
                                    v4.e = 6;
                                    v15_1 = v1_3.h0(p14, v4);
                                    if (v15_1 != v0_1) {
                                        Boolean v14_1 = ((Boolean) v15_1).booleanValue();
                                        if (v14_1 == null) {
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                        }
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_1);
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
                        Object v15_16 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("更多面板").w0(1);
                        v4.a = v1_7;
                        v4.b = p14;
                        v4.e = 2;
                        v15_1 = v15_16.l0(2000, v4);
                        if (v15_1 != v0_1) {
                            com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v12 = v1_7;
                            com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript v1_14 = ((com.yunke.rpa.uni.UiObject) v15_1);
                            if (v1_14 != null) {
                                v4.a = v12;
                                v4.b = p14;
                                v4.e = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v4, 2, 0) != v0_1) {
                                    v1_7 = v12;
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
                p14 = v4.b;
                v1_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                p14 = v4.b;
                v1_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 3:
                p14 = v4.b;
                v1_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                p14 = v4.b;
                v1_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 5:
                p14 = v4.b;
                v1_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final void y0()
    {
        this.o = 0;
        if (this.q == null) {
            this.q = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.f0();
        return;
    }

    private final void z0()
    {
        this.o = 1;
        String v1_1 = this.q;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        this.q = 0;
        String v1_3 = this.p;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        String v0_4;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$n)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$n(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$n) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$n) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$n) p5).d = (v1_2 - -2147483648);
            }
        }
        String v0_2;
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
                v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v0_2.s0().e);
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$b(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("检查应用安装", new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$c(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("启动抖音并进入首页", new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$d(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("进入消息搜索页", new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$e(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("搜索目标并进入私信页", new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$f(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v6_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic;
        v6_1("发送私信内容", new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript$g(this, 0), 0, 0, 0, 0, 60, 0);
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {v1_1, v6_1}));
    }

    protected java.util.List t()
    {
        return kotlin.collections.CollectionsKt.listOf(com.yunke.helper.newScript.nodes.TiktokNodes.a.e());
    }

    protected String v()
    {
        return this.h;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p1, kotlin.coroutines.Continuation p2)
    {
        this.z0();
        if (!this.m) {
            if (!(p1 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
                if ((p1 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) {
                    this.m0();
                }
            } else {
                this.n0();
            }
        }
        if ((p1 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.n(this.f);
        }
        return kotlin.Unit.INSTANCE;
    }
}
