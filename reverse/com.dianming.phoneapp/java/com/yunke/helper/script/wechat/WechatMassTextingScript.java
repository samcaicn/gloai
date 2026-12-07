package com.yunke.helper.script.wechat;
public final class WechatMassTextingScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final com.yunke.helper.script.wechat.WechatMassTextingScript$Companion A = None;
    public static final int B = 0;
    private static final int C = 500;
    private static final long D = 2000;
    private final com.yunke.common.net.entity.TaskEntity e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final int k;
    private final boolean l;
    private final int m;
    private final boolean n;
    private final java.util.List o;
    private final java.util.List p;
    private final java.util.List q;
    private final java.util.LinkedHashSet r;
    private final java.util.LinkedHashMap s;
    private int t;
    private int u;
    private int v;
    private boolean w;
    private boolean x;
    private final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState y;
    private boolean z;

    static WechatMassTextingScript()
    {
        com.yunke.helper.script.wechat.WechatMassTextingScript.A = new com.yunke.helper.script.wechat.WechatMassTextingScript$Companion(0);
        com.yunke.helper.script.wechat.WechatMassTextingScript.B = 8;
        return;
    }

    public WechatMassTextingScript(com.yunke.common.net.entity.TaskEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskEntity");
        this.e = p12;
        this.f = "微信群发任务";
        int v0_1 = com.yunke.login.l0.C().userId;
        int v1_0 = "";
        if (v0_1 == 0) {
            v0_1 = "";
        }
        this.g = v0_1;
        int v0_2 = p12.getTaskKey();
        if (v0_2 == 0) {
            v0_2 = "";
        }
        this.h = v0_2;
        int v0_3 = p12.getContent();
        if (v0_3 == 0) {
            v0_3 = "";
        }
        this.i = v0_3;
        int v0_4 = p12.getCondition();
        if (v0_4 != 0) {
            v1_0 = v0_4;
        }
        int v0_6;
        this.j = v1_0;
        int v0_5 = p12.getSearchType();
        this.k = v0_5;
        int v2 = 0;
        if (v0_5 != 2) {
            v0_6 = 0;
        } else {
            v0_6 = 1;
        }
        this.l = v0_6;
        java.util.LinkedHashMap v12_1 = p12.getType();
        this.m = v12_1;
        if (v12_1 != 1) {
            v2 = 1;
        }
        this.n = v2;
        this.o = new java.util.ArrayList();
        this.p = new java.util.ArrayList();
        this.q = new java.util.ArrayList();
        this.r = new java.util.LinkedHashSet();
        this.s = new java.util.LinkedHashMap();
        this.w = 1;
        this.y = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        return;
    }

    private final Object A0(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$f)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$f(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$f) p8);
            com.yunke.helper.script.util.WechatScriptUtil v1_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$f) p8).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$f) p8).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$f v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v8_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatScriptUtil v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v4.c = 1;
            if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0) == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object B0(kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.newScript.core.PageNode v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$g)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatMassTextingScript$g(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$g) p9);
            String v1_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$g) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$g) p9).d = (v1_2 - -2147483648);
            }
        }
        long v2_1;
        com.yunke.helper.newScript.core.StepResult$Success v9_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.a = this;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = v2_1;
                v0_2.d = 2;
                v9_1 = v2_1.T0(v0_2);
                if (v9_1 != v1_1) {
                    com.yunke.helper.newScript.core.StepResult$Success v9_3 = ((com.yunke.rpa.uni.UiObject) v9_1);
                    if (v9_3 != null) {
                        v0_2.a = 0;
                        v0_2.d = 3;
                        if (v2_1.M0(v9_3, v0_2) != v1_1) {
                            v0_2.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2500, v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.a(), "未找到[新建群发]按钮,无法进入下一轮");
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v9_1);
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object C0(kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.newScript.core.LoopBatch v8_9;
        if (!this.l) {
            com.yunke.helper.newScript.core.LoopBatch v8_14 = this.p;
            if ((v8_14 == null) || (!v8_14.isEmpty())) {
                com.yunke.helper.newScript.core.LoopBatch v8_1 = v8_14.iterator();
                while (v8_1.hasNext()) {
                    if (!this.o.contains(((String) v8_1.next()))) {
                        v8_9 = 1;
                    }
                }
                v8_9 = 0;
            }
        } else {
            if ((!this.w) || (this.x)) {
            }
        }
        if ((!this.p.isEmpty()) && (v8_9 != null)) {
            this.t = (this.t + 1);
            this.v = 0;
            this.q.clear();
            if (this.l) {
                this.w = 0;
                this.x = 0;
            }
            com.yunke.helper.newScript.core.LoopBatch v8_17 = (this.p.size() - this.o.size());
            java.util.List v1_4 = this.t;
            Integer v2_8 = this.o.size();
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("开始第 ");
            v3_3.append(v1_4);
            v3_3.append(" 批发送,selectedTags=");
            v3_3.append(v2_8);
            v3_3.append(" 个,剩余未覆盖 pending ");
            v3_3.append(v8_17);
            v3_3.append(" 个");
            this.x(v3_3.toString());
            return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.listOf(kotlin.coroutines.jvm.internal.Boxing.boxInt(this.t)), 1, kotlin.coroutines.jvm.internal.Boxing.boxInt(this.p.size()));
        } else {
            com.yunke.helper.newScript.core.LoopBatch v0_4 = this.p.isEmpty();
            java.util.List v1_10 = this.l;
            Integer v2_13 = this.w;
            StringBuilder v3_4 = this.x;
            String v4_2 = this.t;
            int v5_2 = new StringBuilder();
            v5_2.append("Loop 结束条件触发(pendingTagList空=");
            v5_2.append(v0_4);
            v5_2.append(", hasMore=");
            v5_2.append(v8_9);
            v5_2.append(", isVague=");
            v5_2.append(v1_10);
            v5_2.append(", lastBatchSelectedAny=");
            v5_2.append(v2_13);
            v5_2.append(", lastBatchScanReachedBottom=");
            v5_2.append(v3_4);
            v5_2.append("),共发送 ");
            v5_2.append(v4_2);
            v5_2.append(" 批");
            this.x(v5_2.toString());
            return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
        }
    }

    private final Object D0(kotlin.coroutines.Continuation p9)
    {
        String v0_4;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$h)) {
            v0_4 = new com.yunke.helper.script.wechat.WechatMassTextingScript$h(this, p9);
        } else {
            v0_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$h) p9);
            long v1_7 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$h) p9).d;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$h) p9).d = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$h v4 = v0_4;
        long v1_4;
        Object v9_7 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v9_7);
                v4.a = this;
                v4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(800, v4) != v0_2) {
                    v1_4 = this;
                    Object v9_10 = com.yunke.rpa.api.By.a.V0("群发人数不能超过");
                    v4.a = v1_4;
                    v4.d = 2;
                    v9_7 = v9_10.l0(1500, v4);
                    if (v9_7 != v0_2) {
                        Object v9_11 = ((com.yunke.rpa.uni.UiObject) v9_7);
                        if (v9_11 != null) {
                            Object v9_12 = v9_11.Q0();
                            int v5_4 = new StringBuilder();
                            v5_4.append("检测到 500 人上限提示:");
                            v5_4.append(v9_12);
                            v1_4.x(v5_4.toString());
                            Object v9_16 = com.yunke.rpa.api.By.a.R0("确定").w0(1);
                            v4.a = v1_4;
                            v4.d = 3;
                            v9_7 = v9_16.l0(800, v4);
                            if (v9_7 != v0_2) {
                                Object v9_17 = ((com.yunke.rpa.uni.UiObject) v9_7);
                                if (v9_17 == null) {
                                    v1_4.x("未找到[确定]按钮,弹窗可能自动消失");
                                    com.yunke.rpa.api.By.a.f();
                                    v4.a = 0;
                                    v4.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    v4.a = 0;
                                    v4.d = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v9_17, 0, 0, v4, 3, 0) != v0_2) {
                                        v4.d = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_2) {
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
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v0_2;
                    }
                } else {
                    return v0_2;
                }
            case 1:
                v1_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_7);
                break;
            case 2:
                v1_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_7);
                break;
            case 3:
                v1_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_7);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v9_7);
                break;
            case 5:
            case 6:
                kotlin.ResultKt.throwOnFailure(v9_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object E0(int p41, kotlin.coroutines.Continuation p42)
    {
        String v2_1;
        if (!(p42 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$i)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$i(this, p42);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$i) p42);
            long v3_23 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$i) p42).g;
            if ((v3_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$i) p42).g = (v3_23 - -2147483648);
            }
        }
        long v6_0 = v2_1;
        long v3_12;
        int v4_4;
        int v4_5;
        long v6_3;
        long v3_15;
        Object v7_13;
        long v8_11;
        int v38;
        long v0_1;
        long v3_0;
        long v11_3;
        int v37;
        long v3_1;
        int v1_1;
        Object v7_1;
        int v1_19;
        long v3_22;
        int v4_14;
        com.yunke.rpa.uni.UiObject v5_8;
        long v0_7;
        int v12_4;
        Object v7_3;
        int v4_15;
        int v13_0;
        Object v7_6;
        long v3_9;
        int v1_2 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6_0.a = this;
                v1_1 = p41;
                v6_0.b = p41;
                v6_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                    v7_3 = this;
                    v6_0.a = v7_3;
                    v6_0.b = v1_1;
                    v6_0.g = 2;
                    long v3_6 = com.yunke.helper.script.util.WechatChattingManager.a.A(v6_0);
                    if (v3_6 != v2_2) {
                        v3_1 = v1_1;
                        v1_2 = v3_6;
                        int v4_0;
                        int v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        long v8_2 = com.yunke.helper.script.Script.a.n();
                        if (v1_3 == 0) {
                            v4_0 = 0;
                        } else {
                            v4_0 = 1;
                        }
                        com.yunke.rpa.uni.UiObject v5_1 = new StringBuilder();
                        v5_1.append("topText==");
                        v5_1.append(v4_0);
                        com.yunke.util.j.a(v8_2, v5_1.toString());
                        if (v1_3 == 0) {
                            int v9_1 = v3_1;
                            int v1_4 = v7_3;
                            v6_0.a = v1_4;
                            v6_0.b = v9_1;
                            v6_0.g = 8;
                            long v26_0 = v6_0;
                            Object v36 = v9_1;
                            v37 = "getSaveDownFile()";
                            v38 = 1;
                            int v30_0 = v1_4;
                            v0_1 = 800;
                            v3_9 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "图片和视频", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, v26_0, 2088862, 0);
                            v6_0 = v26_0;
                            if (v3_9 != v2_2) {
                                v7_6 = v30_0;
                                v4_4 = v36;
                                long v3_10 = ((CharSequence) v3_9);
                                if ((v3_10 != 0) && (v3_10.length() != 0)) {
                                    v3_12 = v4_4;
                                    v4_5 = v7_6;
                                    long v0_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                    v6_0.a = v4_5;
                                    v6_0.b = v3_12;
                                    v6_0.g = 12;
                                    v1_2 = v0_4.l0(1000, v6_0);
                                    if (v1_2 != v2_2) {
                                        long v0_6 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        if (v0_6 != 0) {
                                            v6_0.a = v0_6;
                                            v6_0.b = v3_12;
                                            v6_0.g = 13;
                                            if (v4_5.F0(v6_0) != v2_2) {
                                                v4_15 = v0_6;
                                                v0_7 = v4_15.p();
                                                v8_11 = v6_0;
                                                v1_19 = 0;
                                                if (v1_19 >= v0_7) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                } else {
                                                    com.yunke.rpa.uni.UiObject v5_10;
                                                    com.yunke.rpa.uni.UiObject v5_9 = v4_15.o(v1_19);
                                                    if (v5_9 == null) {
                                                        v5_10 = 0;
                                                    } else {
                                                        v5_10 = v5_9.N(com.yunke.rpa.api.By.a.q("android.widget.CheckBox"));
                                                    }
                                                    if ((v5_10 == null) || (v5_10.n())) {
                                                        if (v3_12 > 0) {
                                                            long v6 = 1500;
                                                            v1_19++;
                                                        } else {
                                                            long v0_14 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("发送");
                                                            v8_11.a = 0;
                                                            v8_11.g = 16;
                                                            v6_3 = 1500;
                                                            v1_2 = v0_14.l0(1500, v8_11);
                                                            if (v1_2 != v2_2) {
                                                                v11_3 = v8_11;
                                                                long v8_13 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                if (v8_13 != 0) {
                                                                    v11_3.g = 17;
                                                                    if (com.yunke.rpa.uni.UiObject.w(v8_13, 0, 0, v11_3, 3, 0) != v2_2) {
                                                                        v11_3.g = 18;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v6_3, v11_3) != v2_2) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v38);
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
                                                    } else {
                                                        v8_11.a = v4_15;
                                                        v8_11.b = v3_12;
                                                        v8_11.c = v1_19;
                                                        v8_11.d = v0_7;
                                                        v8_11.g = 14;
                                                        if (com.yunke.rpa.uni.UiObject.w(v5_10, 0, 0, v8_11, 3, 0) != v2_2) {
                                                            v5_8 = v3_12;
                                                            v7_13 = v4_15;
                                                            v6_0 = v8_11;
                                                            v3_22 = v0_7;
                                                            v4_14 = v1_19;
                                                            v6_0.a = v7_13;
                                                            v6_0.b = v5_8;
                                                            v6_0.c = v4_14;
                                                            v6_0.d = v3_22;
                                                            v6_0.g = 15;
                                                            if (kotlinx.coroutines.DelayKt.delay(1200, v6_0) != v2_2) {
                                                                v0_7 = v3_22;
                                                                v1_19 = v4_14;
                                                                v3_12 = (v5_8 - 1);
                                                                v8_11 = v6_0;
                                                                v4_15 = v7_13;
                                                            } else {
                                                            }
                                                        } else {
                                                        }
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
                                    v6_0.a = v7_6;
                                    v6_0.b = v4_4;
                                    v6_0.g = 9;
                                    if (kotlinx.coroutines.DelayKt.delay(v0_1, v6_0) != v2_2) {
                                        v3_15 = v4_4;
                                        int v4_6 = v7_6;
                                        Object v7_7 = com.yunke.common.b.b();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, v37);
                                        v6_0.a = v4_6;
                                        v6_0.b = v3_15;
                                        v6_0.g = 10;
                                        long v26_1 = v6_0;
                                        v6_0 = v26_1;
                                        if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, v7_7, 0, 0, 0, 500, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 2097038, 0) != v2_2) {
                                            v4_5 = v4_6;
                                            v3_12 = v3_15;
                                            v6_0.a = v4_5;
                                            v6_0.b = v3_12;
                                            v6_0.g = 11;
                                            if (kotlinx.coroutines.DelayKt.delay(v0_1, v6_0) != v2_2) {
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
                            v6_0.a = v7_3;
                            v6_0.b = v3_1;
                            v6_0.g = 3;
                            v13_0 = 800;
                            if (com.yunke.rpa.uni.UiObject.w(v1_3, 0, 0, v6_0, 3, 0) != v2_2) {
                                v7_1 = v7_3;
                                v3_0 = v3_1;
                                v6_0.a = v7_1;
                                v6_0.b = v3_0;
                                v6_0.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v13_0, v6_0) != v2_2) {
                                    int v4_10 = com.yunke.common.b.b();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "getSaveDownFile()");
                                    int v1_10 = com.yunke.rpa.api.By.a.R0(v4_10).m("android.widget.TextView");
                                    v6_0.a = v7_1;
                                    v6_0.b = v3_0;
                                    v6_0.g = 5;
                                    v1_2 = v1_10.l0(v13_0, v6_0);
                                    if (v1_2 != v2_2) {
                                        v12_4 = v7_1;
                                        int v9_5 = v3_0;
                                        long v3_21 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        if (v3_21 != 0) {
                                            v6_0.a = v12_4;
                                            v6_0.b = v9_5;
                                            v6_0.g = 6;
                                            if (com.yunke.rpa.uni.UiObject.w(v3_21, 0, 0, v6_0, 3, 0) == v2_2) {
                                            }
                                        }
                                        v3_12 = v9_5;
                                        v4_5 = v12_4;
                                        v6_0.a = v4_5;
                                        v6_0.b = v3_12;
                                        v6_0.g = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                            v38 = 1;
                                        } else {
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
            case 1:
                long v3_2 = v6_0.b;
                v7_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v3_2;
                break;
            case 2:
                v3_1 = v6_0.b;
                v7_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_0 = v6_0.b;
                v7_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 800;
                break;
            case 4:
                v3_0 = v6_0.b;
                v7_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_0 = 800;
                break;
            case 5:
                v3_0 = v6_0.b;
                int v4_22 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12_4 = v4_22;
                break;
            case 6:
                v3_12 = v6_0.b;
                v4_5 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
            case 11:
                v3_12 = v6_0.b;
                v4_5 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                long v3_24 = v6_0.b;
                v7_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_4 = v3_24;
                v37 = "getSaveDownFile()";
                v38 = 1;
                v3_9 = v1_2;
                v0_1 = 800;
                break;
            case 9:
                v3_15 = v6_0.b;
                v7_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v37 = "getSaveDownFile()";
                v38 = 1;
                v0_1 = 800;
                break;
            case 10:
                v3_12 = v6_0.b;
                Object v7_18 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_5 = v7_18;
                v38 = 1;
                v0_1 = 800;
                break;
            case 12:
                v3_12 = v6_0.b;
                v4_5 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v38 = 1;
                break;
            case 13:
                v3_12 = v6_0.b;
                v4_15 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v38 = 1;
                break;
            case 14:
                v3_22 = v6_0.d;
                v4_14 = v6_0.c;
                v5_8 = v6_0.b;
                v7_13 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v38 = 1;
                break;
            case 15:
                v3_22 = v6_0.d;
                v4_14 = v6_0.c;
                v5_8 = v6_0.b;
                v7_13 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v38 = 1;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_3 = v6_0;
                v6_3 = 1500;
                v38 = 1;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_3 = v6_0;
                v6_3 = 1500;
                v38 = 1;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v38 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v38);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object F0(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$j)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$j(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$j) p9);
            long v1_5 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$j) p9).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$j) p9).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$j v4 = v0_3;
        Object v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_4 = com.yunke.rpa.api.By.a.z("未选中,原图,复选框").w0(1);
            v4.c = 1;
            v9_1 = v9_4.l0(1000, v4);
            if (v9_1 != v0_1) {
                long v1_4 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_4 != 0) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 3, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(500, v4) == v0_1) {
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

    private final Object G0(kotlin.coroutines.Continuation p35)
    {
        String v2_1;
        if (!(p35 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$k)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$k(this, p35);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$k) p35);
            Object v3_16 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$k) p35).d;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$k) p35).d = (v3_16 - -2147483648);
            }
        }
        Object v4_3;
        Object v4_8;
        Object v3_10;
        Object v3_1;
        Object v4_0;
        String v2_2;
        int v5_0;
        Boolean v0_1;
        int v29;
        CharSequence v1_1 = v2_1.b;
        Object v3_9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入辅助功能页面");
                v2_1.a = this;
                v2_1.d = 1;
                if (this.g1(v2_1) != v3_9) {
                    v4_8 = this;
                    v2_1.a = v4_8;
                    v2_1.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(800, v2_1) != v3_9) {
                        CharSequence v1_10 = v4_8;
                        Object v4_12 = v3_9;
                        v2_1.a = v1_10;
                        v2_1.d = 3;
                        v29 = 1;
                        CharSequence v30_1 = v1_10;
                        v0_1 = 800;
                        Object v26_2 = v2_1;
                        v2_2 = v4_12;
                        v3_1 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "辅助功能", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_2, 2096126, 0);
                        v4_0 = v26_2;
                        if (v3_1 != v2_2) {
                            v5_0 = v30_1;
                            Object v3_2 = ((CharSequence) v3_1);
                            if ((v3_2 != null) && (v3_2.length() != 0)) {
                                v4_0.a = 0;
                                v4_0.d = 5;
                                if (v5_0.g1(v4_0) != v2_2) {
                                    v4_0.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(v0_1, v4_0) != v2_2) {
                                        v4_0.d = 7;
                                        Object v26_3 = v4_0;
                                        v3_10 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "其他功能", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_3, 2096126, 0);
                                        v4_3 = v26_3;
                                        if (v3_10 != v2_2) {
                                            Object v3_11 = ((CharSequence) v3_10);
                                            if ((v3_11 != null) && (v3_11.length() != 0)) {
                                                v4_3.d = 9;
                                                v1_1 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "辅助功能", 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v4_3, 2096126, 0);
                                                if (v1_1 != v2_2) {
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                v4_3.d = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(v0_1, v4_3) != v2_2) {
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
                                v4_0.a = 0;
                                v4_0.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v0_1, v4_0) != v2_2) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
                                } else {
                                    return v2_2;
                                }
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        v2_2 = v3_9;
                        return v2_2;
                    }
                } else {
                }
            case 1:
                v4_8 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v4_8 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                Object v4_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29 = 1;
                v5_0 = v4_6;
                v4_0 = v2_1;
                v2_2 = v3_9;
                v3_1 = v1_1;
                v0_1 = 800;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_0 = v2_1;
                v2_2 = v3_9;
                v29 = 1;
                v0_1 = 800;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_0 = v2_1;
                v2_2 = v3_9;
                v29 = 1;
                v0_1 = 800;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_3 = v2_1;
                v2_2 = v3_9;
                v29 = 1;
                v3_10 = v1_1;
                v0_1 = 800;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_3 = v2_1;
                v2_2 = v3_9;
                v29 = 1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        int v5_5;
        CharSequence v1_2 = ((CharSequence) v1_1);
        if ((v1_2 != null) && (v1_2.length() != 0)) {
            v5_5 = 0;
        } else {
            v5_5 = v29;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_5);
    }

    private final Object H0(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$l)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$l(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$l) p9);
            kotlin.Unit v1_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$l) p9).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$l) p9).d = (v1_6 - -2147483648);
            }
        }
        kotlin.Unit v1_4;
        com.yunke.helper.script.wechat.WechatMassTextingScript$l v4 = v0_3;
        kotlin.Unit v9_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            kotlin.Unit v9_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送");
            v4.a = this;
            v4.d = 1;
            v9_1 = v9_4.l0(2000, v4);
            if (v9_1 != v0_1) {
                v1_4 = this;
                kotlin.Unit v9_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v9_5 != null) {
                    v4.a = 0;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v9_5, 0, 0, v4, 3, 0) != v0_1) {
                        v4.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(500, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    v1_4.x("未找到二次确认弹窗的[发送]按钮,可能已直接发送或弹窗未弹出");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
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

    private final Object I0(kotlin.coroutines.Continuation p35)
    {
        com.yunke.helper.script.wechat.WechatMassTextingScript v2_1;
        if (!(p35 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$m)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$m(this, p35);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$m) p35);
            com.yunke.helper.script.aiimg.ByAi v3_16 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$m) p35).d;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$m) p35).d = (v3_16 - -2147483648);
            }
        }
        Boolean v0_1;
        com.yunke.helper.script.aiimg.ByAi v3_10;
        com.yunke.helper.script.wechat.WechatMassTextingScript v2_2;
        String v4_3;
        int v5_0;
        Object v1_5;
        com.yunke.helper.script.aiimg.ByAi v3_1;
        int v29;
        String v4_0;
        Object v1_1 = v2_1.b;
        com.yunke.helper.script.aiimg.ByAi v3_9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入通用页面");
                v2_1.a = this;
                v2_1.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(800, v2_1) != v3_9) {
                    v1_5 = this;
                    String v4_10 = v3_9;
                    v2_1.a = v1_5;
                    v2_1.d = 2;
                    v29 = 1;
                    CharSequence v30_1 = v1_5;
                    v0_1 = 800;
                    com.yunke.helper.script.wechat.WechatMassTextingScript v26_2 = v2_1;
                    v2_2 = v4_10;
                    v3_1 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "通用", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_2, 2096126, 0);
                    v4_0 = v26_2;
                    if (v3_1 != v2_2) {
                        v5_0 = v30_1;
                        com.yunke.helper.script.aiimg.ByAi v3_2 = ((CharSequence) v3_1);
                        if ((v3_2 != null) && (v3_2.length() != 0)) {
                            v4_0.a = 0;
                            v4_0.d = 4;
                            if (v5_0.g1(v4_0) != v2_2) {
                                v4_0.d = 5;
                                if (kotlinx.coroutines.DelayKt.delay(v0_1, v4_0) != v2_2) {
                                    v4_0.d = 6;
                                    com.yunke.helper.script.wechat.WechatMassTextingScript v26_3 = v4_0;
                                    v3_10 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "其他功能", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_3, 2096126, 0);
                                    v4_3 = v26_3;
                                    if (v3_10 != v2_2) {
                                        com.yunke.helper.script.aiimg.ByAi v3_11 = ((CharSequence) v3_10);
                                        if ((v3_11 != null) && (v3_11.length() != 0)) {
                                            v4_3.d = 8;
                                            v1_1 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "通用", 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v4_3, 2096126, 0);
                                            if (v1_1 != v2_2) {
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            v4_3.d = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(v0_1, v4_3) != v2_2) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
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
                            v4_0.a = 0;
                            v4_0.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(v0_1, v4_0) != v2_2) {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
                            } else {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    v2_2 = v3_9;
                    return v2_2;
                }
            case 1:
                String v4_8 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_5 = v4_8;
                break;
            case 2:
                String v4_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29 = 1;
                v5_0 = v4_6;
                v4_0 = v2_1;
                v2_2 = v3_9;
                v3_1 = v1_1;
                v0_1 = 800;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_0 = v2_1;
                v2_2 = v3_9;
                v29 = 1;
                v0_1 = 800;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_0 = v2_1;
                v2_2 = v3_9;
                v29 = 1;
                v0_1 = 800;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_3 = v2_1;
                v2_2 = v3_9;
                v29 = 1;
                v3_10 = v1_1;
                v0_1 = 800;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        int v5_5;
        Object v1_2 = ((CharSequence) v1_1);
        if ((v1_2 != null) && (v1_2.length() != 0)) {
            v5_5 = 0;
        } else {
            v5_5 = v29;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_5);
    }

    private final Object J0(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$n)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$n(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$n) p9);
            long v1_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$n) p9).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$n) p9).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$n v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            com.yunke.helper.newScript.core.StepResult$Success v9_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("导入");
            v4.c = 1;
            v9_1 = v9_4.l0(2000, v4);
            if (v9_1 != v0_1) {
                long v1_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_5 != 0) {
                    if (v1_5.isEnabled()) {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) != v0_1) {
                            v4.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(3000, v4) == v0_1) {
                                return v0_1;
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("[导入]按钮不可用,可能未选择标签");
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.b(), "未找到[导入]按钮");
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
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object K0(kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$o)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$o(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$o) p21);
            com.yunke.helper.script.wechat.WechatMassTextingScript v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$o) p21).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$o) p21).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$o v6 = v1_1;
        int v4_4;
        com.yunke.rpa.uni.UiObject v3_15;
        int v4_14;
        int v4_37;
        Object v0_2;
        com.yunke.rpa.uni.UiObject v3_1;
        int v9_0;
        int v4_26;
        Object v0_7;
        Object v0_1 = v6.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入群发助手页面");
                Object v0_33 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群发助手").w0(1);
                v6.d = 1;
                v0_1 = v0_33.l0(1000, v6);
                if (v0_1 != v1_2) {
                    v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                    if (v0_2 != null) {
                        com.yunke.rpa.uni.UiObject v3_0 = v0_2;
                        if (v3_0 == null) {
                            v0_7 = "功能介绍";
                            v3_1 = 3;
                            int v4_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("微信支付").w0(1);
                            v6.d = 6;
                            v4_4 = v4_3.l0(1000, v6);
                            if (v4_4 != v1_2) {
                                int v4_5 = ((com.yunke.rpa.uni.UiObject) v4_4);
                                if (v4_5 != 0) {
                                    int v7_1 = v4_5.l().bottom;
                                    int v5_4 = ((com.blankj.utilcode.util.g1.i() / 10) * 8);
                                    int v4_8 = (v4_5.l().top - ((v7_1 - v4_5.l().top) * 2));
                                    v6.d = 7;
                                    if (com.yunke.rpa.api.By.a.P(v5_4, v4_8, v6) != v1_2) {
                                        int v4_13 = com.yunke.rpa.api.By.a.R0(v0_7).w0(1);
                                        v6.d = 8;
                                        v4_14 = v4_13.l0(2000, v6);
                                        if (v4_14 != v1_2) {
                                            int v4_15 = ((com.yunke.rpa.uni.UiObject) v4_14);
                                            if (v4_15 == 0) {
                                                v6.d = 10;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                                    int v4_25 = com.yunke.rpa.api.By.a.R0(v0_7).w0(1);
                                                    v6.d = 11;
                                                    v4_26 = v4_25.l0(2000, v6);
                                                    if (v4_26 != v1_2) {
                                                        int v4_27 = ((com.yunke.rpa.uni.UiObject) v4_26);
                                                        if (v4_27 == 0) {
                                                            v6.d = 13;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                                                Object v0_11 = com.yunke.rpa.api.By.a.R0(v0_7).w0(1);
                                                                v6.d = 14;
                                                                v0_1 = v0_11.l0(1000, v6);
                                                                if (v0_1 != v1_2) {
                                                                    v3_15 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                    Object v0_14 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
                                                                    v6.a = v3_15;
                                                                    v6.d = 15;
                                                                    v0_1 = v0_14.l0(1000, v6);
                                                                    if (v0_1 != v1_2) {
                                                                        Object v0_15 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                        if ((v3_15 == null) || (v0_15 == null)) {
                                                                            v4_37 = 0;
                                                                            v6.a = v4_37;
                                                                            v6.d = 18;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            com.yunke.rpa.uni.UiObject v3_16 = v0_15.p();
                                                                            if (v3_16 < 3) {
                                                                                int v4_36 = (v0_15.l().bottom - v0_15.l().top);
                                                                                com.yunke.rpa.uni.UiObject v3_19 = ((com.blankj.utilcode.util.g1.i() / 10) * 8);
                                                                                Object v0_18 = ((int) (((double) v0_15.l().bottom) + (((double) v4_36) * 4615063718147915776)));
                                                                                v4_37 = 0;
                                                                                v6.a = 0;
                                                                                v6.d = 17;
                                                                                if (com.yunke.rpa.api.By.a.P(v3_19, v0_18, v6) != v1_2) {
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                int v13_1 = 0;
                                                                                while (v13_1 < v3_16) {
                                                                                    int v4_39;
                                                                                    int v4_38 = v0_15.o(v13_1);
                                                                                    if (v4_38 == 0) {
                                                                                        v4_39 = 0;
                                                                                    } else {
                                                                                        v4_39 = v4_38.N(com.yunke.rpa.api.By.a.R0("停用").w0(1));
                                                                                    }
                                                                                    if (v4_39 == 0) {
                                                                                        v13_1++;
                                                                                    }
                                                                                    if (v13_1 <= 0) {
                                                                                    } else {
                                                                                        com.yunke.rpa.uni.UiObject v3_20 = v0_15.o((v13_1 - 2));
                                                                                        if (v3_20 == null) {
                                                                                        } else {
                                                                                            v6.a = 0;
                                                                                            v6.d = 16;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_20, 0, 0, v6, 3, 0) != v1_2) {
                                                                                            } else {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                v13_1 = -1;
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            int v7_15 = (v4_27.l().bottom - v4_27.l().top);
                                                            int v5_13 = ((com.blankj.utilcode.util.g1.i() / 10) * 8);
                                                            com.yunke.rpa.uni.UiObject v3_8 = ((int) (((double) v4_27.l().bottom) + (((double) v7_15) * 4615063718147915776)));
                                                            v6.d = 12;
                                                            if (com.yunke.rpa.api.By.a.P(v5_13, v3_8, v6) != v1_2) {
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                int v5_8 = ((com.blankj.utilcode.util.g1.i() / 10) * 8);
                                                int v4_18 = (v4_15.l().bottom + ((v4_15.l().bottom - v4_15.l().top) * v3_1));
                                                v6.d = 9;
                                                if (com.yunke.rpa.api.By.a.P(v5_8, v4_18, v6) != v1_2) {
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
                            }
                        } else {
                            v6.d = 4;
                            v0_7 = "功能介绍";
                            v9_0 = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v3_0, 0, 0, v6, 3, 0) != v1_2) {
                                v6.d = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                                    v3_1 = v9_0;
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                        v6.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                            Object v0_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群发助手");
                            v6.d = 3;
                            v0_1 = v0_6.l0(1000, v6);
                            if (v0_1 != v1_2) {
                                v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_7 = "功能介绍";
                v9_0 = 3;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_7 = "功能介绍";
                v9_0 = 3;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_4 = v0_1;
                v0_7 = "功能介绍";
                v3_1 = 3;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_7 = "功能介绍";
                v3_1 = 3;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_14 = v0_1;
                v0_7 = "功能介绍";
                v3_1 = 3;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_7 = "功能介绍";
                int v19 = 2;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_7 = "功能介绍";
                v19 = 2;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_26 = v0_1;
                v0_7 = "功能介绍";
                v19 = 2;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_7 = "功能介绍";
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_7 = "功能介绍";
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 15:
                v3_15 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 16:
            case 17:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    private final Object L0(kotlin.coroutines.Continuation p34)
    {
        String v2_1;
        if (!(p34 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$p)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$p(this, p34);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$p) p34);
            com.yunke.helper.script.aiimg.ByAi v3_12 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$p) p34).d;
            if ((v3_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$p) p34).d = (v3_12 - -2147483648);
            }
        }
        com.yunke.helper.script.aiimg.ByAi v3_9;
        int v29;
        Object v0_1;
        com.yunke.helper.script.aiimg.ByAi v3_1;
        com.yunke.repository.model.ScreenQueryRegion v6_0 = v2_1;
        com.yunke.repository.model.ScreenQueryRegion v1_1 = v6_0.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aiimg.ByAi v3_5 = v6_0.d;
        if (v3_5 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面");
            com.yunke.helper.script.aiimg.ByAi v3_8 = com.yunke.rpa.api.By.a.y(com.yunke.helper.accessibility.n.n0(3));
            if (v3_8 != null) {
                v6_0.a = this;
                v6_0.d = 1;
                if (com.yunke.rpa.uni.UiObject.w(v3_8, 0, 0, v6_0, 3, 0) == v2_2) {
                    return v2_2;
                }
            }
            v3_9 = this;
            v6_0.a = v3_9;
            v6_0.d = 2;
            if (kotlinx.coroutines.DelayKt.delay(500, v6_0) != v2_2) {
                com.yunke.repository.model.ScreenQueryRegion v1_13 = v3_9;
                v6_0.a = v1_13;
                v6_0.d = 3;
                com.yunke.helper.script.wechat.WechatMassTextingScript$p v26_1 = v6_0;
                v29 = 1;
                v0_1 = 5;
                com.yunke.helper.script.aiimg.ByAi v3_0 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 2096126, 0);
                v6_0 = v26_1;
                if (v3_0 != v2_2) {
                    v3_1 = v1_13;
                    v1_1 = v3_0;
                    com.yunke.repository.model.ScreenQueryRegion v1_2 = ((CharSequence) v1_1);
                    if ((v1_2 != null) && (v1_2.length() != 0)) {
                        if (!v3_1.X0()) {
                            v6_0.a = 0;
                            v6_0.d = v0_1;
                            if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击\"我\"按钮,然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, v6_0, 2095098, 0) == v2_2) {
                                return v2_2;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
                        }
                    } else {
                        v6_0.a = 0;
                        v6_0.d = 4;
                        if (kotlinx.coroutines.DelayKt.delay(800, v6_0) == v2_2) {
                            return v2_2;
                        }
                    }
                }
            }
        } else {
            if (v3_5 == 1) {
                v3_9 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v3_5 == 2) {
                    v3_9 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v3_5 == 3) {
                        v3_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v6_0.a);
                        kotlin.ResultKt.throwOnFailure(v1_1);
                        v0_1 = 5;
                        v29 = 1;
                    } else {
                        if ((v3_5 != 4) && (v3_5 != 5)) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_1);
                            v29 = 1;
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
    }

    private final Object M0(com.yunke.rpa.uni.UiObject p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.ui.windows.Windows.a.d0(1);
        int v2_1 = p9.u0();
        if ((v2_1 == 0) || ((v2_1.isClickable() != 1) || (!v2_1.isFocusable()))) {
            kotlin.Unit v9_1 = com.yunke.rpa.uni.UiObject.w(p9, 0, 0, p10, 3, 0);
            if (v9_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v9_1;
            }
        } else {
            kotlin.Unit v9_3 = com.yunke.rpa.uni.UiObject.w(v2_1, 0, 0, p10, 3, 0);
            if (v9_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v9_3;
            }
        }
    }

    private final Object N0(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$q)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatMassTextingScript$q(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$q) p8);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$q) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$q) p8).d = (v1_2 - -2147483648);
            }
        }
        long v2_1;
        Boolean v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.a = this;
            v0_2.d = 1;
            v8_1 = this.T0(v0_2);
            if (v8_1 != v1_1) {
                v2_1 = this;
                Boolean v8_2 = ((com.yunke.rpa.uni.UiObject) v8_1);
                if (v8_2 != null) {
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.M0(v8_2, v0_2) != v1_1) {
                        v0_2.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2500, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v8_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object O(com.yunke.helper.script.wechat.WechatMassTextingScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x0(p1, p2);
    }

    private final Object O0(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$r)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$r(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$r) p12);
            Boolean v1_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$r) p12).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$r) p12).c = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$r v4 = v0_3;
        Object v12_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            Object v12_3 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
            v4.c = 1;
            v12_1 = v12_3.l0(2000, v4);
            if (v12_1 != v0_1) {
                Object v12_4 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v12_4 != null) {
                    int v3_1 = (v12_4.p() - 1);
                    if (v3_1 >= 0) {
                        Object v12_5 = v12_4.o(v3_1);
                        if (v12_5 != null) {
                            Object v12_6 = v12_5.N(com.yunke.rpa.api.By.a.q("android.widget.Button").n0("再发一条"));
                            if (v12_6 != null) {
                                v4.c = 2;
                                if (com.yunke.rpa.uni.UiObject.B(v12_6, 0, 0, v4, 3, 0) != v0_1) {
                                    v4.c = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) == v0_1) {
                                        return v0_1;
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object P(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y0(p1);
    }

    private final Object P0(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$s)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$s(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$s) p12);
            String v1_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$s) p12).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$s) p12).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$s v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v12_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.newScript.core.StepResult$Success v12_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("选中").w0(1);
            v4.c = 1;
            v12_1 = v12_5.l0(2000, v4);
            if (v12_1 != v0_1) {
                String v1_5 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_5 != null) {
                    if (v1_5.isEnabled()) {
                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) != v0_1) {
                            v4.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) == v0_1) {
                                return v0_1;
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("[选中(N)]按钮不可用,可能未选择好友");
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.c(), "未找到[选中(N)]按钮");
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        com.yunke.helper.ui.windows.Windows.a.d0(1);
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    public static final synthetic Object Q(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.z0(p1);
    }

    private final Object Q0(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$t)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$t(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$t) p12);
            com.yunke.helper.script.wechat.WechatMassTextingScript v1_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$t) p12).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$t) p12).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript v10;
        com.yunke.helper.script.wechat.WechatMassTextingScript v1_9;
        com.yunke.helper.script.wechat.WechatMassTextingScript$t v4 = v0_3;
        Boolean v12_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatMassTextingScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            Boolean v12_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("发送");
            v4.a = this;
            v4.d = 1;
            v12_1 = v12_4.l0(2000, v4);
            if (v12_1 != v0_1) {
                v10 = this;
                com.yunke.helper.script.wechat.WechatMassTextingScript v1_8 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_8 != null) {
                    v4.a = v10;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 3, 0) != v0_1) {
                        v1_9 = v10;
                        v4.a = v1_9;
                        v4.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                            v4.a = 0;
                            v4.d = 4;
                            if (v1_9.H0(v4) == v0_1) {
                                return v0_1;
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.wechat.WechatMassTextingScript v1_5 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v10 = v1_5;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object R(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.A0(p1);
    }

    private final Object R0(kotlin.coroutines.Continuation p32)
    {
        String v1_2;
        if (!(p32 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$u)) {
            v1_2 = new com.yunke.helper.script.wechat.WechatMassTextingScript$u(this, p32);
        } else {
            v1_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$u) p32);
            com.yunke.helper.script.wechat.WechatMassTextingScript v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$u) p32).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$u) p32).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.repository.model.ScreenQueryRegion v29;
        Boolean v0_8;
        int v4_6;
        String v1_4;
        Boolean v0_4 = v1_2.a;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_2.c;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_4);
            com.yunke.helper.ui.windows.Windows.a.d0(0);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入设置页面");
            v0_8 = v3_0;
            v1_2.c = 1;
            v29 = 1;
            com.yunke.helper.script.wechat.WechatMassTextingScript$u v26_1 = v1_2;
            v1_4 = 2;
            v4_6 = v26_1;
            if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "设置", 0, com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 2097146, 0) != v0_8) {
                v4_6.c = v1_4;
                if (kotlinx.coroutines.DelayKt.delay(800, v4_6) == v0_8) {
                    return v0_8;
                }
            }
        } else {
            if (v4_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_4);
                v4_6 = v1_2;
                v0_8 = v3_0;
                v1_4 = 2;
                v29 = 1;
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    v29 = 1;
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
    }

    public static final synthetic Object S(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.B0(p1);
    }

    private final Object S0(kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.core.PageNode v0_14;
        if (!(p5 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$d0)) {
            v0_14 = new com.yunke.helper.script.wechat.WechatMassTextingScript$d0(this, p5);
        } else {
            v0_14 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$d0) p5);
            String v1_8 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$d0) p5).d;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$d0) p5).d = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript v2_2;
        com.yunke.helper.newScript.core.StepResult$Success v5_7 = v0_14.b;
        String v1_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_14.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v5_7);
                v0_14.a = this;
                v0_14.d = 1;
                v5_7 = this.L0(v0_14);
                if (v5_7 != v1_7) {
                    v2_2 = this;
                    if (((Boolean) v5_7).booleanValue()) {
                        v0_14.a = v2_2;
                        v0_14.d = 2;
                        v5_7 = v2_2.R0(v0_14);
                        if (v5_7 != v1_7) {
                            if (((Boolean) v5_7).booleanValue()) {
                                v0_14.a = v2_2;
                                v0_14.d = 3;
                                v5_7 = v2_2.I0(v0_14);
                                if (v5_7 != v1_7) {
                                    if (((Boolean) v5_7).booleanValue()) {
                                        v0_14.a = v2_2;
                                        v0_14.d = 4;
                                        v5_7 = v2_2.G0(v0_14);
                                        if (v5_7 != v1_7) {
                                            if (((Boolean) v5_7).booleanValue()) {
                                                v0_14.a = v2_2;
                                                v0_14.d = 5;
                                                v5_7 = v2_2.K0(v0_14);
                                                if (v5_7 != v1_7) {
                                                    if (((Boolean) v5_7).booleanValue()) {
                                                        v0_14.a = 0;
                                                        v0_14.d = 6;
                                                        v5_7 = v2_2.N0(v0_14);
                                                        if (v5_7 != v1_7) {
                                                            if (((Boolean) v5_7).booleanValue()) {
                                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                            } else {
                                                                return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.a(), "点击新建群发失败");
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.a(), "进入群发助手失败");
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.WechatNodes.a.g(), "进入辅助功能失败");
                                            }
                                        } else {
                                        }
                                    } else {
                                        return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.WechatNodes.a.g(), "进入通用页失败");
                                    }
                                } else {
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.WechatNodes.a.g(), "点击[设置]失败");
                            }
                        } else {
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.WechatNodes.a.g(), "点击[我]失败");
                    }
                } else {
                }
            case 1:
                v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_14.a);
                kotlin.ResultKt.throwOnFailure(v5_7);
                break;
            case 2:
                v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_14.a);
                kotlin.ResultKt.throwOnFailure(v5_7);
                break;
            case 3:
                v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_14.a);
                kotlin.ResultKt.throwOnFailure(v5_7);
                break;
            case 4:
                v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_14.a);
                kotlin.ResultKt.throwOnFailure(v5_7);
                break;
            case 5:
                v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_14.a);
                kotlin.ResultKt.throwOnFailure(v5_7);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v5_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_7;
    }

    public static final synthetic Object T(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C0(p1);
    }

    private final Object T0(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$e0)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatMassTextingScript$e0(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$e0) p9);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$e0) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$e0) p9).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v9_4;
        com.yunke.rpa.uni.UiObject v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            com.yunke.rpa.uni.UiObject v9_3 = com.yunke.rpa.api.By.a.R0("新建群发");
            v0_2.c = 1;
            v9_1 = v9_3.l0(2000, v0_2);
            if (v9_1 != v1_1) {
                v9_4 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v9_4 == null) {
                    com.yunke.rpa.uni.UiObject v9_6 = com.yunke.rpa.api.By.a.z("新建群发");
                    v0_2.c = 2;
                    v9_1 = v9_6.l0(2000, v0_2);
                    if (v9_1 != v1_1) {
                        v9_4 = ((com.yunke.rpa.uni.UiObject) v9_1);
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return v9_4;
    }

    public static final synthetic Object U(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.D0(p1);
    }

    private final Object U0(kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$f0)) {
            v0_4 = new com.yunke.helper.script.wechat.WechatMassTextingScript$f0(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$f0) p14);
            com.yunke.helper.script.wechat.WechatMassTextingScript$a v1_11 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$f0) p14).d;
            if ((v1_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$f0) p14).d = (v1_11 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$f0 v4 = v0_4;
        com.yunke.helper.script.wechat.WechatMassTextingScript$a v1_7;
        Object v14_8 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_8);
                Object v14_23 = com.yunke.rpa.api.By.a.V0("群发人数不能超过");
                v4.a = this;
                v4.d = 1;
                v14_8 = v14_23.l0(800, v4);
                if (v14_8 != v0_1) {
                    v1_7 = this;
                    Object v14_24 = ((com.yunke.rpa.uni.UiObject) v14_8);
                    if (v14_24 == null) {
                        Object v14_26 = com.yunke.rpa.api.By.a.S0("不能选择空标签");
                        v4.a = v1_7;
                        v4.d = 6;
                        v14_8 = v14_26.l0(800, v4);
                        if (v14_8 != v0_1) {
                            Object v14_27 = ((com.yunke.rpa.uni.UiObject) v14_8);
                            if (v14_27 == null) {
                                return com.yunke.helper.script.wechat.WechatMassTextingScript$a.a;
                            } else {
                                Object v14_29 = v14_27.Q0();
                                String v11_6 = new StringBuilder();
                                v11_6.append("选中后检测到空标签提示:");
                                v11_6.append(v14_29);
                                v1_7.x(v11_6.toString());
                                Object v14_33 = com.yunke.rpa.api.By.a.R0("我知道了").w0(1);
                                v4.a = v1_7;
                                v4.d = 7;
                                v14_8 = v14_33.l0(800, v4);
                                if (v14_8 != v0_1) {
                                    Object v14_34 = ((com.yunke.rpa.uni.UiObject) v14_8);
                                    if (v14_34 == null) {
                                        v1_7.x("未找到[确定]按钮,弹窗可能自动消失");
                                        com.yunke.rpa.api.By.a.f();
                                        v4.a = 0;
                                        v4.d = 10;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                            return com.yunke.helper.script.wechat.WechatMassTextingScript$a.c;
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        v4.a = 0;
                                        v4.d = 8;
                                        if (com.yunke.rpa.uni.UiObject.B(v14_34, 0, 0, v4, 3, 0) != v0_1) {
                                            v4.d = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                                                return com.yunke.helper.script.wechat.WechatMassTextingScript$a.c;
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
                        Object v14_5 = v14_24.Q0();
                        String v11_1 = new StringBuilder();
                        v11_1.append("选中后检测到上限提示:");
                        v11_1.append(v14_5);
                        v1_7.x(v11_1.toString());
                        Object v14_10 = com.yunke.rpa.api.By.a.R0("确定").w0(1);
                        v4.a = v1_7;
                        v4.d = 2;
                        v14_8 = v14_10.l0(800, v4);
                        if (v14_8 != v0_1) {
                            Object v14_11 = ((com.yunke.rpa.uni.UiObject) v14_8);
                            if (v14_11 == null) {
                                v1_7.x("未找到[我知道了]按钮,弹窗可能自动消失");
                                com.yunke.rpa.api.By.a.f();
                                v4.a = 0;
                                v4.d = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                } else {
                                    return v0_1;
                                }
                            } else {
                                v4.a = 0;
                                v4.d = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v14_11, 0, 0, v4, 3, 0) != v0_1) {
                                    v4.d = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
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
            case 1:
                v1_7 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_8);
                break;
            case 2:
                v1_7 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_8);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v14_8);
                break;
            case 4:
            case 5:
                kotlin.ResultKt.throwOnFailure(v14_8);
                break;
            case 6:
                v1_7 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_8);
                break;
            case 7:
                v1_7 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_8);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v14_8);
                break;
            case 9:
            case 10:
                kotlin.ResultKt.throwOnFailure(v14_8);
                return com.yunke.helper.script.wechat.WechatMassTextingScript$a.c;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return com.yunke.helper.script.wechat.WechatMassTextingScript$a.b;
    }

    public static final synthetic Object V(com.yunke.helper.script.wechat.WechatMassTextingScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.E0(p1, p2);
    }

    private final Object V0(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$g0)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$g0(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$g0) p8);
            com.yunke.helper.script.wechat.WechatMassTextingScript$h0 v1_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$g0) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$g0) p8).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$g0 v4 = v0_3;
        Object v8_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatMassTextingScript$h0 v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (com.yunke.helper.util.g.P()) {
                if ((this.i.length() != 0) || (this.n)) {
                    if (!this.p.isEmpty()) {
                        if (com.blankj.utilcode.util.h.R("com.tencent.mm")) {
                            Object v8_10 = kotlinx.coroutines.Dispatchers.getMain();
                            com.yunke.helper.script.wechat.WechatMassTextingScript$h0 v1_4 = new com.yunke.helper.script.wechat.WechatMassTextingScript$h0(0);
                            v4.c = 1;
                            if (kotlinx.coroutines.BuildersKt.withContext(v8_10, v1_4, v4) != v0_1) {
                                v4.c = 2;
                                if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0) == v0_1) {
                                    return v0_1;
                                }
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装微信");
                        }
                    } else {
                        String v0_5 = this.j;
                        com.yunke.helper.script.wechat.WechatMassTextingScript$h0 v1_6 = new StringBuilder();
                        v1_6.append("无标签可处理(condition=");
                        v1_6.append(v0_5);
                        v1_6.append(")");
                        return new com.yunke.helper.newScript.core.StepResult$Failed(v1_6.toString());
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("发送内容为空");
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("当前系统不适配,请联系管理员");
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    public static final synthetic Object W(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.F0(p1);
    }

    private final boolean W0(String p4, String p5, boolean p6)
    {
        if ((!p6) || (!kotlin.text.StringsKt.contains$default(p4, p5, 0, 2, 0))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, p5)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public static final synthetic Object X(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G0(p1);
    }

    private final boolean X0()
    {
        boolean v0_4 = d3.c.h(com.yunke.helper.UiApp.mContext);
        if (v0_4) {
            if (kotlin.text.StringsKt.contains$default(v0_4, "com.tencent.mm", 0, 2, 0)) {
                boolean v0_2 = d3.c.d(com.yunke.helper.UiApp.mContext);
                if (v0_2) {
                    boolean v0_3 = v0_2.getClassName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "topComp.className");
                    return kotlin.text.StringsKt.contains$default(v0_3, "com.tencent.mm.ui.LauncherUI", 0, 2, 0);
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static final synthetic Object Y(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H0(p1);
    }

    private final Object Y0(kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.newScript.core.PageNode v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$j0)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$j0(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$j0) p12);
            String v1_5 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$j0) p12).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$j0) p12).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$j0 v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v12_1 = v4.a;
        com.yunke.helper.newScript.core.PageNode v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查找[从标签导入]入口");
            com.yunke.helper.newScript.core.StepResult$Success v12_5 = com.yunke.rpa.api.By.a.R0("从标签导入");
            v4.c = 1;
            v12_1 = v12_5.l0(3000, v4);
            if (v12_1 != v0_1) {
                String v1_6 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_6 != null) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 3, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                            com.yunke.helper.newScript.core.StepResult$Success v12_12 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("导入");
                            v4.c = 4;
                            v12_1 = v12_12.l0(3000, v4);
                            if (v12_1 == v0_1) {
                                return v0_1;
                            }
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.c(), "未找到[从标签导入]入口");
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v12_1) != null) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.b(), "进入标签选择页失败(未出现导入按钮)");
        }
    }

    public static final synthetic Object Z(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I0(p1);
    }

    private final Object Z0(kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.newScript.core.PageNode v0_3;
        if (!(p8 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$k0)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$k0(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$k0) p8);
            String v1_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$k0) p8).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$k0) p8).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$k0 v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v8_1 = v4.a;
        com.yunke.helper.newScript.core.PageNode v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v4.c = 1;
            v8_1 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0);
            if (v8_1 == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        if (((Boolean) v8_1).booleanValue()) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.WechatNodes.a.e(), "未能进入微信主页");
        }
    }

    public static final synthetic Object a0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.J0(p1);
    }

    private final int a1(String p4)
    {
        if (p4.length() != 0) {
            int v4_5 = kotlin.text.StringsKt.toIntOrNull(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.trim(p4).toString(), "(", ")"), "（", "）")).toString());
            if (v4_5 == 0) {
                return -1;
            } else {
                return v4_5.intValue();
            }
        } else {
            return -1;
        }
    }

    public static final synthetic Object b0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.K0(p1);
    }

    private final com.yunke.helper.script.wechat.WechatMassTextingScript$b b1(com.yunke.rpa.uni.UiObject p7)
    {
        String v7_6 = p7.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
        String v0_1 = new kotlin.jvm.functions.Function1[2];
        v0_1[0] = com.yunke.helper.script.wechat.WechatMassTextingScript$l0.a;
        v0_1[1] = com.yunke.helper.script.wechat.WechatMassTextingScript$m0.a;
        String v7_1 = kotlin.collections.CollectionsKt.sortedWith(v7_6, kotlin.comparisons.ComparisonsKt.compareBy(v0_1));
        String v0_4 = new java.util.ArrayList();
        String v7_2 = v7_1.iterator();
        while(true) {
            int v4 = 0;
            if (!v7_2.hasNext()) {
                break;
            }
            com.yunke.helper.script.wechat.WechatMassTextingScript$b v2_8 = ((com.yunke.rpa.uni.UiObject) v7_2.next()).Q0();
            if (v2_8 != null) {
                com.yunke.helper.script.wechat.WechatMassTextingScript$b v2_10 = kotlin.text.StringsKt.trim(v2_8).toString();
                if ((v2_10 != null) && (!kotlin.text.StringsKt.isBlank(v2_10))) {
                    v4 = v2_10;
                }
            }
            if (v4 != 0) {
                v0_4.add(v4);
            }
        }
        if (!v0_4.isEmpty()) {
            String v0_6;
            String v7_5 = ((String) v0_4.get(0));
            if (1 > kotlin.collections.CollectionsKt.getLastIndex(v0_4)) {
                v0_6 = "";
            } else {
                v0_6 = v0_4.get(1);
            }
            String v0_7 = ((String) v0_6);
            return new com.yunke.helper.script.wechat.WechatMassTextingScript$b(v7_5, this.a1(v0_7), v0_7);
        } else {
            return 0;
        }
    }

    public static final synthetic Object c0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.L0(p1);
    }

    private final void c1()
    {
        if (!this.q.isEmpty()) {
            com.yunke.helper.script.wechat.WechatMassTextingScript$pushBatchTags$1 v1_5 = kotlin.collections.CollectionsKt.toList(this.q);
            this.r.addAll(v1_5);
            retrofit2.Call v0_1 = kotlin.collections.CollectionsKt.joinToString$default(v1_5, "|&|", 0, 0, 0, 0, 0, 62, 0);
            int v2_1 = v1_5.size();
            this.q.clear();
            com.yunke.common.net.request.TaskCompleteBody v3_3 = com.yunke.helper.script.Script.a.n();
            int v4_2 = new StringBuilder();
            v4_2.append("pushBatchTags: tags=");
            v4_2.append(v1_5);
            v4_2.append(", num=");
            v4_2.append(v2_1);
            com.yunke.util.j.a(v3_3, v4_2.toString());
            com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(this.g).taskKey(this.h).doStatus(2).remark(v0_1).num(v2_1)).enqueue(new com.yunke.helper.script.wechat.WechatMassTextingScript$pushBatchTags$1(v2_1));
            return;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "pushBatchTags: 本批无标签,跳过上报");
            return;
        }
    }

    public static final synthetic Object d0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.M0(p1, p2);
    }

    private final void d1()
    {
        return;
    }

    public static final synthetic Object e0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.N0(p1);
    }

    private final void e1(com.yunke.helper.newScript.core.ScriptResult p7)
    {
        boolean v0_1;
        if (!(p7 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
            if ((!(p7 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) && (!(p7 instanceof com.yunke.helper.newScript.core.ScriptResult$Cancelled))) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                v0_1 = -1;
            }
        } else {
            v0_1 = 3;
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$reportTaskStatus$1 v1_1 = com.yunke.helper.script.Script.a.n();
        com.yunke.common.net.request.TaskCompleteBody v2_0 = this.u;
        int v3_2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(p7.getClass()).getSimpleName();
        int v4_1 = new StringBuilder();
        v4_1.append("reportTaskStatus: doStatus=");
        v4_1.append(v0_1);
        v4_1.append(", totalSentCount=");
        v4_1.append(v2_0);
        v4_1.append(", reason=");
        v4_1.append(v3_2);
        com.yunke.util.j.c(v1_1, v4_1.toString());
        com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(this.g).taskKey(this.h).num(kotlin.ranges.RangesKt.coerceAtLeast(this.u, 1)).doStatus(v0_1)).enqueue(new com.yunke.helper.script.wechat.WechatMassTextingScript$reportTaskStatus$1());
        if ((p7 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
            this.j1();
        }
        return;
    }

    public static final synthetic Object f0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.O0(p1);
    }

    private final Object f1(kotlin.coroutines.Continuation p28)
    {
        int v2_1;
        if (!(p28 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$n0)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$n0(this, p28);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$n0) p28);
            Object v3_28 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$n0) p28).l;
            if ((v3_28 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$n0) p28).l = (v3_28 - -2147483648);
            }
        }
        String v6_1;
        String v14_5;
        int v4_16;
        com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v10_5;
        long v15_0;
        String v6_2;
        int v4_0;
        long v15_2;
        String v1_1;
        String v6_6;
        int v4_3;
        int v2_2;
        com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done v13_0;
        String v5_0;
        String v9_12;
        int v2_3;
        String v5_1;
        String v1_4;
        StringBuilder v12_0;
        int v4_5;
        java.util.LinkedHashMap v8_0;
        com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done v13_2;
        com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v0_17;
        String v1_6;
        StringBuilder v12_2;
        int v4_7;
        String v5_4;
        String v5_5;
        String v5_6;
        String v1_9;
        String v14_0;
        String v1_10;
        com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v10_0;
        String v9_1;
        String v14_2;
        String v23_0;
        com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v10_2;
        String v23_1;
        String v6_0;
        java.util.LinkedHashMap v25;
        String v1_3 = v2_1.j;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.LinkedHashMap v8_1 = "单个标签超过 500 人";
        String v9_0 = "";
        switch (v2_1.l) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(this.y);
                v5_5 = this;
                v4_5 = "";
                v1_6 = 0;
                String v6_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                v2_1.a = v5_5;
                v2_1.b = v4_5;
                v2_1.f = v1_6;
                v2_1.l = 1;
                String v6_5 = v6_4.l0(3000, v2_1);
                if (v6_5 != v3_1) {
                    v2_2 = v1_6;
                    v1_4 = v6_5;
                    v6_2 = v5_5;
                    v5_4 = v4_5;
                    v4_3 = v2_1;
                    String v1_7 = ((com.yunke.rpa.uni.UiObject) v1_4);
                    if (v1_7 != null) {
                        v10_5 = v1_7.p();
                        StringBuilder v12_4 = v6_2.v;
                        com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done v13_4 = v6_2.p.size();
                        String v14_4 = new StringBuilder();
                        v14_4.append("标签列表可见子项数:");
                        v14_4.append(v10_5);
                        v14_4.append(",本批已累积=");
                        v14_4.append(v12_4);
                        v14_4.append(",pendingTagList=");
                        v14_4.append(v13_4);
                        v14_4.append("个");
                        v6_2.x(v14_4.toString());
                        v13_2 = v1_7;
                        v15_2 = v6_2;
                        v14_5 = v9_0;
                        v1_1 = 0;
                        v6_6 = v5_4;
                        v5_6 = v4_3;
                        v4_7 = v2_2;
                        v2_3 = 0;
                        if (v1_1 >= v10_5) {
                            v23_1 = v9_0;
                            v9_1 = v8_1;
                            v8_0 = v3_1;
                            if (v2_3 != 0) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_5, v6_6)) {
                                    int v2_7 = new StringBuilder();
                                    v2_7.append("底部变化 [");
                                    v2_7.append(v6_6);
                                    v2_7.append("] → [");
                                    v2_7.append(v14_5);
                                    v2_7.append("],继续滚动查找");
                                    v15_2.x(v2_7.toString());
                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(v15_2.y);
                                    if (v13_2.C0()) {
                                        v5_6.a = v15_2;
                                        v5_6.b = v14_5;
                                        v5_6.c = 0;
                                        v5_6.d = 0;
                                        v5_6.e = 0;
                                        v5_6.f = 0;
                                        v5_6.l = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v5_6) != v8_0) {
                                            v1_6 = 0;
                                            v4_5 = v14_5;
                                            v2_1 = v5_6;
                                            v3_1 = v8_0;
                                            v8_1 = v9_1;
                                            v5_5 = v15_2;
                                            v9_0 = v23_1;
                                        } else {
                                        }
                                    } else {
                                        v15_2.x("scrollForward 返回 false,扫描结束");
                                        return com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done.a;
                                    }
                                } else {
                                    int v4_13 = (v4_7 + 1);
                                    int v2_13 = new StringBuilder();
                                    v2_13.append("底部仍为[");
                                    v2_13.append(v14_5);
                                    v2_13.append("],连续相同次数=");
                                    v2_13.append(v4_13);
                                    v15_2.x(v2_13.toString());
                                    if (v4_13 < 5) {
                                        v13_2.C0();
                                        if (!com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.m(v13_2, v15_2.y)) {
                                            v5_6.a = v15_2;
                                            v5_6.b = v6_6;
                                            v5_6.c = 0;
                                            v5_6.d = 0;
                                            v5_6.e = 0;
                                            v5_6.f = 0;
                                            v5_6.l = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v5_6) != v8_0) {
                                                v2_1 = v5_6;
                                                v4_5 = v6_6;
                                                v1_6 = 0;
                                                v5_5 = v15_2;
                                                v3_1 = v8_0;
                                                v8_1 = v9_1;
                                            } else {
                                            }
                                        } else {
                                            v15_2.x("marker 指纹确认已到达列表底部,扫描结束");
                                            return com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done.a;
                                        }
                                    } else {
                                        v15_2.x("已连续 5 次滚动后底部名字不变,判定到底");
                                        return com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done.a;
                                    }
                                }
                            } else {
                                int v2_21 = new StringBuilder();
                                v2_21.append("标签列表可见区域无有效 item(childCount=");
                                v2_21.append(v10_5);
                                v2_21.append("),尝试滚动继续查找");
                                v15_2.x(v2_21.toString());
                                if (v13_2.C0()) {
                                    v5_6.a = v15_2;
                                    v5_6.b = v6_6;
                                    v5_6.c = 0;
                                    v5_6.d = 0;
                                    v5_6.e = 0;
                                    v5_6.f = v4_7;
                                    v5_6.l = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v5_6) != v8_0) {
                                        v1_6 = v4_7;
                                        v2_1 = v5_6;
                                        v4_5 = v6_6;
                                    } else {
                                    }
                                } else {
                                    v15_2.x("scrollForward 返回 false,扫描结束");
                                    return com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done.a;
                                }
                            }
                        } else {
                            StringBuilder v12_9 = v13_2.o(v1_1);
                            if (v12_9 != null) {
                                com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v0_11 = v15_2.b1(v12_9);
                                if (v0_11 != null) {
                                    int v2_24 = v0_11.h();
                                    String v14_8 = v15_2.p;
                                    if ((v14_8 == null) || (!v14_8.isEmpty())) {
                                        String v14_9 = v14_8.iterator();
                                        while (v14_9.hasNext()) {
                                            v23_0 = v9_0;
                                            String v17_6 = v12_9;
                                            if (!v15_2.W0(v0_11.h(), ((String) v14_9.next()), v15_2.l)) {
                                                v12_9 = v17_6;
                                                v9_0 = v23_0;
                                            } else {
                                                if (!v15_2.o.contains(v0_11.h())) {
                                                    java.util.LinkedHashMap v24;
                                                    if (v0_11.f() <= 500) {
                                                        v24 = v3_1;
                                                        if (v0_11.f() > 0) {
                                                            Object v3_7 = (v15_2.v + v0_11.f());
                                                            if (v3_7 <= 500) {
                                                                String v9_9 = v0_11.h();
                                                                StringBuilder v12_13 = v0_11.f();
                                                                String v14_16 = new StringBuilder();
                                                                v25 = v8_1;
                                                                v14_16.append("匹配到标签[");
                                                                v14_16.append(v9_9);
                                                                v14_16.append("](人数=");
                                                                v14_16.append(v12_13);
                                                                v14_16.append("),累积后=");
                                                                v14_16.append(v3_7);
                                                                v14_16.append("≤500,点击选择");
                                                                v15_2.x(v14_16.toString());
                                                                v5_6.a = v15_2;
                                                                v5_6.b = v6_6;
                                                                v5_6.c = v13_2;
                                                                v5_6.d = v2_24;
                                                                v5_6.e = v0_11;
                                                                v5_6.f = v4_7;
                                                                v5_6.g = v10_5;
                                                                v5_6.h = 1;
                                                                v5_6.i = v1_1;
                                                                v5_6.l = 2;
                                                                v8_0 = v24;
                                                                if (com.yunke.rpa.uni.UiObject.B(v17_6, 0, 0, v5_6, 3, 0) != v8_0) {
                                                                    v12_2 = v2_24;
                                                                    v2_1 = v5_6;
                                                                    v14_2 = v6_6;
                                                                    v5_1 = v10_5;
                                                                    v10_2 = v0_11;
                                                                    v6_1 = v4_7;
                                                                    v4_0 = 1;
                                                                    v2_1.a = v15_2;
                                                                    v2_1.b = v14_2;
                                                                    v2_1.c = v13_2;
                                                                    v2_1.d = v12_2;
                                                                    v2_1.e = v10_2;
                                                                    v2_1.f = v6_1;
                                                                    v2_1.g = v5_1;
                                                                    v2_1.h = v4_0;
                                                                    v2_1.i = v1_1;
                                                                    v2_1.l = 3;
                                                                    if (kotlinx.coroutines.DelayKt.delay(800, v2_1) != v8_0) {
                                                                        v1_9 = v15_2;
                                                                        v15_0 = v5_1;
                                                                        v5_0 = v10_2;
                                                                        v10_0 = v13_2;
                                                                        v13_0 = v6_1;
                                                                        v6_0 = v12_2;
                                                                        v12_0 = v14_2;
                                                                        v14_0 = v4_0;
                                                                        v4_16 = v1_1;
                                                                        v2_1.a = v1_9;
                                                                        v2_1.b = v12_0;
                                                                        v2_1.c = v10_0;
                                                                        v2_1.d = v6_0;
                                                                        v2_1.e = v5_0;
                                                                        v2_1.f = v13_0;
                                                                        v2_1.g = v15_0;
                                                                        v2_1.h = v14_0;
                                                                        v2_1.i = v4_16;
                                                                        v2_1.l = 4;
                                                                        com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v0_16 = v1_9.U0(v2_1);
                                                                        if (v0_16 != v8_0) {
                                                                            v1_10 = v0_16;
                                                                            v0_17 = v1_9;
                                                                            String v1_13 = com.yunke.helper.script.wechat.WechatMassTextingScript$WhenMappings.a[((com.yunke.helper.script.wechat.WechatMassTextingScript$a) v1_10).ordinal()];
                                                                            if (v1_13 == 1) {
                                                                                if (v0_17.v != 0) {
                                                                                    String v1_15 = v5_0.h();
                                                                                    int v2_26 = v0_17.v;
                                                                                    int v4_19 = new StringBuilder();
                                                                                    v4_19.append("微信侧反馈已达 500 上限,标签[");
                                                                                    v4_19.append(v1_15);
                                                                                    v4_19.append("]实际未选中,本批累积=");
                                                                                    v4_19.append(v2_26);
                                                                                    v4_19.append(",返回 OverBudget");
                                                                                    v0_17.x(v4_19.toString());
                                                                                    return com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget.a;
                                                                                } else {
                                                                                    String v1_19 = v5_0.h();
                                                                                    String v9_11 = new StringBuilder();
                                                                                    v9_11.append("微信侧反馈已达 500 上限,标签[");
                                                                                    v9_11.append(v1_19);
                                                                                    v9_11.append("]本批 currentBatchCount=0,实际人数超限,标记为忽略");
                                                                                    v0_17.x(v9_11.toString());
                                                                                    v0_17.o.add(v5_0.h());
                                                                                    v9_12 = v25;
                                                                                    v0_17.s.put(v5_0.h(), v9_12);
                                                                                }
                                                                            } else {
                                                                                if (v1_13 == 2) {
                                                                                    String v1_24 = v5_0.h();
                                                                                    String v9_14 = new StringBuilder();
                                                                                    v9_14.append("微信侧反馈标签[");
                                                                                    v9_14.append(v1_24);
                                                                                    v9_14.append("]为空,标记为忽略");
                                                                                    v0_17.x(v9_14.toString());
                                                                                    v0_17.o.add(v5_0.h());
                                                                                    v0_17.s.put(v5_0.h(), "微信侧反馈为空标签");
                                                                                } else {
                                                                                    if (v1_13 == 3) {
                                                                                        v0_17.o.add(v5_0.h());
                                                                                        v0_17.q.add(v5_0.h());
                                                                                        v0_17.v = (v0_17.v + v5_0.f());
                                                                                        String v1_33 = v5_0.h();
                                                                                        Object v3_26 = v5_0.f();
                                                                                        String v5_7 = v0_17.v;
                                                                                        String v9_17 = new StringBuilder();
                                                                                        v9_17.append("标签[");
                                                                                        v9_17.append(v1_33);
                                                                                        v9_17.append("]已选(人数=");
                                                                                        v9_17.append(v3_26);
                                                                                        v9_17.append("),本批累积 ");
                                                                                        v9_17.append(v5_7);
                                                                                        v9_17.append(" 人");
                                                                                        v0_17.x(v9_17.toString());
                                                                                        if (v0_17.v >= 500) {
                                                                                            v0_17.x("本批累积已达 500 上限,停止扫描,返回 OverBudget");
                                                                                            return com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget.a;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                v9_12 = v25;
                                                                            }
                                                                            v5_6 = v2_1;
                                                                            v1_1 = v4_16;
                                                                            v4_7 = v13_0;
                                                                            v2_3 = v14_0;
                                                                            v14_5 = v6_0;
                                                                            v13_2 = v10_0;
                                                                            v6_6 = v12_0;
                                                                            v10_5 = v15_0;
                                                                            v15_2 = v0_17;
                                                                            v1_1++;
                                                                            v3_1 = v8_0;
                                                                            v8_1 = v9_12;
                                                                            v9_0 = v23_0;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                String v1_40 = v0_11.h();
                                                                com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v0_20 = v0_11.f();
                                                                int v2_28 = new StringBuilder();
                                                                v2_28.append("标签[");
                                                                v2_28.append(v1_40);
                                                                v2_28.append("]人数=");
                                                                v2_28.append(v0_20);
                                                                v2_28.append(",本批累积后 ");
                                                                v2_28.append(v3_7);
                                                                v2_28.append(">500,不点击,返回 OverBudget");
                                                                v15_2.x(v2_28.toString());
                                                                return com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget.a;
                                                            }
                                                        } else {
                                                            Object v3_29 = v0_11.h();
                                                            String v9_18 = v0_11.g();
                                                            String v14_20 = new StringBuilder();
                                                            v14_20.append("标签[");
                                                            v14_20.append(v3_29);
                                                            v14_20.append("]人数=");
                                                            v14_20.append(v9_18);
                                                            v14_20.append("≤0,标记为\'微信侧反馈为空标签\'");
                                                            v15_2.x(v14_20.toString());
                                                            v15_2.o.add(v0_11.h());
                                                            v15_2.s.put(v0_11.h(), "微信侧反馈为空标签");
                                                        }
                                                    } else {
                                                        String v9_20 = v0_11.h();
                                                        String v14_21 = v0_11.f();
                                                        v24 = v3_1;
                                                        Object v3_35 = new StringBuilder();
                                                        v3_35.append("标签[");
                                                        v3_35.append(v9_20);
                                                        v3_35.append("]人数=");
                                                        v3_35.append(v14_21);
                                                        v3_35.append(">500,无法选中,标记为忽略");
                                                        v15_2.x(v3_35.toString());
                                                        v15_2.o.add(v0_11.h());
                                                        v15_2.s.put(v0_11.h(), v8_1);
                                                    }
                                                    v9_12 = v8_1;
                                                    v8_0 = v24;
                                                } else {
                                                    com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v0_27 = v0_11.h();
                                                    String v9_24 = new StringBuilder();
                                                    v9_24.append("标签[");
                                                    v9_24.append(v0_27);
                                                    v9_24.append("]已处理过,跳过");
                                                    v15_2.x(v9_24.toString());
                                                    v9_12 = v8_1;
                                                    v8_0 = v3_1;
                                                }
                                            }
                                        }
                                        v23_0 = v9_0;
                                    }
                                    v14_5 = v2_24;
                                    v2_3 = 1;
                                }
                            }
                            v23_0 = v9_0;
                            v9_12 = v8_1;
                            v8_0 = v3_1;
                        }
                    } else {
                        return com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done.a;
                    }
                } else {
                    v8_0 = v3_1;
                }
            case 1:
                String v17_1 = v1_3;
                String v1_2 = v2_1.f;
                int v4_2 = ((String) v2_1.b);
                String v5_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v17_1);
                v6_2 = v5_3;
                v5_4 = v4_2;
                v4_3 = v2_1;
                v2_2 = v1_2;
                v1_4 = v17_1;
                break;
            case 2:
                v1_1 = v2_1.i;
                v4_0 = v2_1.h;
                v5_1 = v2_1.g;
                v6_1 = v2_1.f;
                v10_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$b) v2_1.e);
                v12_2 = ((String) v2_1.d);
                v13_2 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v14_2 = ((String) v2_1.b);
                v15_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v25 = "单个标签超过 500 人";
                v23_0 = "";
                v8_0 = v3_1;
                break;
            case 3:
                String v1_46 = v2_1.i;
                int v4_21 = v2_1.h;
                String v5_10 = v2_1.g;
                String v6_8 = v2_1.f;
                com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget v10_11 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$b) v2_1.e);
                StringBuilder v12_16 = ((String) v2_1.d);
                com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done v13_6 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                String v14_23 = ((String) v2_1.b);
                long v15_9 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_16 = v1_46;
                v1_9 = v15_9;
                v15_0 = v5_10;
                v5_0 = v10_11;
                v10_0 = v13_6;
                v13_0 = v6_8;
                v6_0 = v12_16;
                v12_0 = v14_23;
                v14_0 = v4_21;
                v25 = "单个标签超过 500 人";
                v23_0 = "";
                v8_0 = v3_1;
                break;
            case 4:
                v4_16 = v2_1.i;
                v14_0 = v2_1.h;
                v15_0 = v2_1.g;
                v13_0 = v2_1.f;
                v5_0 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$b) v2_1.e);
                v6_0 = ((String) v2_1.d);
                v10_0 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v12_0 = ((String) v2_1.b);
                String v17_7 = v1_3;
                String v1_45 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v17_7);
                v0_17 = v1_45;
                v25 = "单个标签超过 500 人";
                v23_0 = "";
                v1_10 = v17_7;
                v8_0 = v3_1;
                break;
            case 5:
                int v4_17 = v2_1.f;
                String v14_18 = ((String) v2_1.b);
                v15_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_6 = v4_17;
                v23_1 = "";
                v4_5 = v14_18;
                v9_1 = "单个标签超过 500 人";
                v8_0 = v3_1;
                break;
            case 6:
                int v4_15 = v2_1.f;
                String v14_13 = ((String) v2_1.b);
                v15_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_6 = v4_15;
                v23_1 = "";
                v4_5 = v14_13;
                v9_1 = "单个标签超过 500 人";
                v8_0 = v3_1;
                break;
            case 7:
                int v4_12 = v2_1.f;
                v14_5 = ((String) v2_1.b);
                v15_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_6 = v2_1;
                v1_6 = v4_12;
                v23_1 = "";
                int v16 = 1;
                v9_1 = "单个标签超过 500 人";
                v8_0 = v3_1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v8_0;
    }

    public static final synthetic Object g0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.P0(p1);
    }

    private final Object g1(kotlin.coroutines.Continuation p5)
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 3, 0);
        kotlin.Unit v5_2 = kotlinx.coroutines.DelayKt.delay(800, p5);
        if (v5_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v5_2;
        }
    }

    public static final synthetic Object h0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Q0(p1);
    }

    private final Object h1(kotlin.coroutines.Continuation p11)
    {
        String v0_4;
        if (!(p11 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$o0)) {
            v0_4 = new com.yunke.helper.script.wechat.WechatMassTextingScript$o0(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$o0) p11);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$o0) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$o0) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript v2_1;
        String v11_6 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatMassTextingScript v2_2 = v0_4.d;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v11_6);
            v0_4.a = this;
            v0_4.d = 1;
            v11_6 = this.Y0(v0_4);
            if (v11_6 != v1_1) {
                v2_1 = this;
                String v11_16 = ((com.yunke.helper.newScript.core.StepResult) v11_6);
                if ((v11_16 instanceof com.yunke.helper.newScript.core.StepResult$Success)) {
                    v0_4.a = v2_1;
                    v0_4.d = 2;
                    v11_6 = v2_1.f1(v0_4);
                    if (v11_6 != v1_1) {
                        String v11_17 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult) v11_6);
                        if (v2_1.l) {
                            v2_1.x = kotlin.jvm.internal.Intrinsics.areEqual(v11_17, com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done.a);
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_17, com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$Done.a)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v11_17, com.yunke.helper.script.wechat.WechatMassTextingScript$ScanResult$OverBudget.a)) {
                                v2_1.x("本批因累积超 500 提前结束扫描,未处理标签将在下批重试");
                            }
                        } else {
                            String v11_20 = v2_1.p;
                            int v5_10 = new java.util.ArrayList();
                            String v11_21 = v11_20.iterator();
                            while (v11_21.hasNext()) {
                                StringBuilder v7_3 = v11_21.next();
                                if (!v2_1.o.contains(((String) v7_3))) {
                                    v5_10.add(v7_3);
                                }
                            }
                            String v11_22 = v5_10.iterator();
                            while (v11_22.hasNext()) {
                                StringBuilder v7_2 = ((String) v11_22.next());
                                v2_1.o.add(v7_2);
                                v2_1.s.putIfAbsent(v7_2, "列表中未找到该标签");
                            }
                            if (!v5_10.isEmpty()) {
                                String v11_24 = v5_10.size();
                                StringBuilder v7_8 = new StringBuilder();
                                v7_8.append("pendingTagList 中 ");
                                v7_8.append(v11_24);
                                v7_8.append(" 个标签在 RV 未匹配,标记为\'列表中未找到\':");
                                v7_8.append(v5_10);
                                v2_1.x(v7_8.toString());
                            }
                        }
                        if (v2_1.l) {
                            v2_1.w = (v2_1.q.isEmpty() ^ 1);
                        }
                        if (!v2_1.q.isEmpty()) {
                            String v11_2 = v2_1.v;
                            int v5_1 = v2_1.q.size();
                            StringBuilder v6_1 = new StringBuilder();
                            v6_1.append("本批累积 ");
                            v6_1.append(v11_2);
                            v6_1.append(" 人,标签数=");
                            v6_1.append(v5_1);
                            v6_1.append(",点击导入回到选择好友页准备发送");
                            v2_1.x(v6_1.toString());
                            v0_4.a = v2_1;
                            v0_4.d = 3;
                            v11_6 = v2_1.J0(v0_4);
                            if (v11_6 != v1_1) {
                                String v11_10 = ((com.yunke.helper.newScript.core.StepResult) v11_6);
                                if ((v11_10 instanceof com.yunke.helper.newScript.core.StepResult$Success)) {
                                    v0_4.a = 0;
                                    v0_4.d = 4;
                                    if (v2_1.D0(v0_4) == v1_1) {
                                        return v1_1;
                                    }
                                } else {
                                    return v11_10;
                                }
                            }
                        } else {
                            v2_1.x("本批未选中任何标签(全部被忽略),返回 FailedSkip 跳过后续发送步骤");
                            return new com.yunke.helper.newScript.core.StepResult$FailedSkip("本批未选中任何标签,全部被忽略");
                        }
                    }
                } else {
                    return v11_16;
                }
            }
        } else {
            if (v2_2 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_6);
            } else {
                if (v2_2 == 2) {
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_4.a);
                    kotlin.ResultKt.throwOnFailure(v11_6);
                } else {
                    if (v2_2 == 3) {
                        v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_4.a);
                        kotlin.ResultKt.throwOnFailure(v11_6);
                    } else {
                        if (v2_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v11_6);
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    public static final synthetic Object i0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.R0(p1);
    }

    private final Object i1(kotlin.coroutines.Continuation p15)
    {
        String v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$p0)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatMassTextingScript$p0(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$p0) p15);
            com.yunke.helper.newScript.core.StepResult$NeedRecover v1_14 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$p0) p15).g;
            if ((v1_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$p0) p15).g = (v1_14 - -2147483648);
            }
        }
        try {
            String v0_1;
            Object v10_2;
            int v9_5;
            com.yunke.helper.newScript.core.PageNode v2_1;
            Object v15_64;
            com.yunke.helper.newScript.core.PageNode v2_2;
            Object v15_25;
            Object v15_24;
            Object v11_5;
            int v9_4;
            Object v10_3;
            Object v15_5 = v0_3.e;
            com.yunke.helper.newScript.core.StepResult$NeedRecover v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v0_3.g) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    try {
                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                    } catch (Object v15_29) {
                        v0_1 = this;
                    }
                    if (!this.n) {
                        Object v15_62 = this.i;
                        v0_3.a = this;
                        v0_3.g = 2;
                        v15_5 = this.x0(v15_62, v0_3);
                        if (v15_5 != v1_1) {
                            v2_1 = this;
                            v15_64 = ((Boolean) v15_5).booleanValue();
                            if (v15_64 != null) {
                                if (v2_1.n) {
                                    v0_3.a = v2_1;
                                    v0_3.g = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) != v1_1) {
                                        v0_3.a = v2_1;
                                        v0_3.g = 5;
                                        if (v2_1.H0(v0_3) != v1_1) {
                                            v0_3.a = v2_1;
                                            v0_3.g = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                                                Object v15_11 = (v2_1.u + 1);
                                                v2_1.u = v15_11;
                                                int v9_1 = v2_1.q.size();
                                                Object v10_1 = new StringBuilder();
                                                v10_1.append("主内容发送完成,主内容发送次数=");
                                                v10_1.append(v15_11);
                                                v10_1.append(",本批标签=");
                                                v10_1.append(v9_1);
                                                v10_1.append("个");
                                                v2_1.x(v10_1.toString());
                                                if ((!v2_1.n) || ((v2_1.i.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_1.i, "null")))) {
                                                    v0_1 = v2_1;
                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                    v0_1.c1();
                                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                } else {
                                                    v2_1.x("检测到媒体+文本备注,等待 6 秒后通过[再发一条]补发文本");
                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                    v0_3.a = v2_1;
                                                    v0_3.g = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(6000, v0_3) != v1_1) {
                                                        v15_24 = 30;
                                                        v9_4 = 0;
                                                        v10_2 = 0;
                                                        if (v9_4 >= v15_24) {
                                                            int v13_0 = v2_1;
                                                            v2_1 = v0_3;
                                                            v0_1 = v13_0;
                                                            if (v10_2 != null) {
                                                                com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                Object v15_31 = v0_1.i;
                                                                v2_1.a = v0_1;
                                                                v2_1.g = 10;
                                                                v15_5 = v0_1.x0(v15_31, v2_1);
                                                                if (v15_5 != v1_1) {
                                                                    if (((Boolean) v15_5).booleanValue()) {
                                                                        v2_1.a = v0_1;
                                                                        v2_1.g = 11;
                                                                        v15_5 = v0_1.Q0(v2_1);
                                                                        if (v15_5 != v1_1) {
                                                                            int v13_3 = v2_1;
                                                                            v2_1 = v0_1;
                                                                            v0_3 = v13_3;
                                                                            if (((Boolean) v15_5).booleanValue()) {
                                                                                v0_3.a = v2_1;
                                                                                v0_3.g = 12;
                                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                                                                                    v0_1 = v2_1;
                                                                                    v0_1.x("文本备注补发完成");
                                                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                    v0_1.c1();
                                                                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                                } else {
                                                                                    return v1_1;
                                                                                }
                                                                            } else {
                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.d(), "补发文本未找到[发送]按钮");
                                                                            }
                                                                        } else {
                                                                            return v1_1;
                                                                        }
                                                                    } else {
                                                                        com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                        return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.d(), "添加文本备注失败");
                                                                    }
                                                                } else {
                                                                    return v1_1;
                                                                }
                                                            } else {
                                                                com.yunke.helper.newScript.core.PageNode v2_12 = com.yunke.helper.newScript.nodes.MassTextingNodes.a.a();
                                                                StringBuilder v3_2 = new StringBuilder();
                                                                v3_2.append("等待 ");
                                                                v3_2.append(v15_24);
                                                                v3_2.append(" 次仍未找到[再发一条]按钮,放弃补发文本");
                                                                return new com.yunke.helper.newScript.core.StepResult$NeedRecover(v2_12, v3_2.toString());
                                                            }
                                                        } else {
                                                            v0_3.a = v2_1;
                                                            v0_3.b = v15_24;
                                                            v0_3.c = v10_2;
                                                            v0_3.d = v9_4;
                                                            v0_3.g = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) != v1_1) {
                                                                v10_3 = v15_24;
                                                                v15_25 = v0_3;
                                                                v0_1 = v2_1;
                                                                v2_2 = v9_4;
                                                                v9_5 = v10_2;
                                                                v15_25.a = v0_1;
                                                                v15_25.b = v10_3;
                                                                v15_25.c = v9_5;
                                                                v15_25.d = v2_2;
                                                                v15_25.g = 9;
                                                                Object v11_4 = v0_1.O0(v15_25);
                                                                if (v11_4 != v1_1) {
                                                                    v0_3 = v15_25;
                                                                    v15_5 = v11_4;
                                                                    v11_5 = v0_1;
                                                                    if (!((Boolean) v15_5).booleanValue()) {
                                                                        Object v15_28 = (v2_2 + 1);
                                                                        com.yunke.helper.newScript.core.PageNode v2_4 = new StringBuilder();
                                                                        v2_4.append("第 ");
                                                                        v2_4.append(v15_28);
                                                                        v2_4.append("/");
                                                                        v2_4.append(v10_3);
                                                                        v2_4.append(" 次未找到[再发一条]按钮,稍后重试");
                                                                        v11_5.x(v2_4.toString());
                                                                        v9_4 = v15_28;
                                                                        v15_24 = v10_3;
                                                                        v10_2 = v9_5;
                                                                        v2_1 = v11_5;
                                                                    } else {
                                                                        v2_1 = v0_3;
                                                                        v15_24 = v10_3;
                                                                        v0_1 = v11_5;
                                                                        v10_2 = 1;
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
                                    v0_3.a = v2_1;
                                    v0_3.g = 3;
                                    v15_5 = v2_1.Q0(v0_3);
                                    if (v15_5 != v1_1) {
                                        if (((Boolean) v15_5).booleanValue()) {
                                        } else {
                                            com.yunke.helper.ui.windows.Windows.a.d0(1);
                                            return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.d(), "未找到[发送]按钮");
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.MassTextingNodes.a.d(), "添加发送内容失败");
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        v0_3.a = this;
                        v0_3.g = 1;
                        v15_5 = this.z0(v0_3);
                        if (v15_5 != v1_1) {
                            v2_1 = this;
                            v15_64 = ((Boolean) v15_5).booleanValue();
                        } else {
                            return v1_1;
                        }
                    }
                case 1:
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 2:
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 3:
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 4:
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 5:
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 6:
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 7:
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 8:
                    v2_2 = v0_3.d;
                    v9_5 = v0_3.c;
                    v10_3 = v0_3.b;
                    v11_5 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    v15_25 = v0_3;
                    v0_1 = v11_5;
                    break;
                case 9:
                    v2_2 = v0_3.d;
                    v9_5 = v0_3.c;
                    v10_3 = v0_3.b;
                    v11_5 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 10:
                    com.yunke.helper.newScript.core.PageNode v2_9 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    v2_1 = v0_3;
                    v0_1 = v2_9;
                    break;
                case 11:
                    v2_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                case 12:
                    v0_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v15_29) {
            v0_1 = v2_1;
        } catch (Object v15_29) {
            v0_1 = v11_5;
        } catch (Object v15_29) {
        }
        com.yunke.helper.ui.windows.Windows.a.d0(1);
        com.yunke.helper.newScript.core.StepResult$NeedRecover v1_10 = v15_29.getMessage();
        com.yunke.helper.newScript.core.PageNode v2_14 = new StringBuilder();
        v2_14.append("sendMessage 异常:");
        v2_14.append(v1_10);
        v0_1.x(v2_14.toString());
        com.yunke.helper.newScript.core.StepResult$NeedRecover v1_13 = com.yunke.helper.newScript.nodes.MassTextingNodes.a.d();
        Object v15_56 = v15_29.getMessage();
        com.yunke.helper.newScript.core.PageNode v2_16 = new StringBuilder();
        v2_16.append("发送异常:");
        v2_16.append(v15_56);
        return new com.yunke.helper.newScript.core.StepResult$NeedRecover(v1_13, v2_16.toString());
    }

    public static final synthetic Object j0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.S0(p1);
    }

    private final void j1()
    {
        String v0_0 = this.o;
        String v1_2 = new java.util.ArrayList();
        String v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            int v2_3 = v0_1.next();
            if (!this.r.contains(((String) v2_3))) {
                v1_2.add(v2_3);
            }
        }
        String v0_4 = new StringBuilder();
        v0_4.append("群发助手(整标签)执行完毕。");
        if (this.r.isEmpty()) {
            v0_4.append("未发送任何标签");
        } else {
            int v2_7 = this.t;
            int v3_6 = new StringBuilder();
            v3_6.append("共发送 ");
            v3_6.append(v2_7);
            v3_6.append(" 批,");
            v0_4.append(v3_6.toString());
            int v2_11 = this.r.size();
            int v3_8 = kotlin.collections.CollectionsKt.joinToString$default(this.r, "、", 0, 0, 0, 0, 0, 62, 0);
            String v4_5 = new StringBuilder();
            v4_5.append("已完成 ");
            v4_5.append(v2_11);
            v4_5.append(" 个标签:");
            v4_5.append(v3_8);
            v0_4.append(v4_5.toString());
        }
        if (!v1_2.isEmpty()) {
            int v2_15 = v1_2.size();
            int v3_10 = new StringBuilder();
            v3_10.append(";已忽略 ");
            v3_10.append(v2_15);
            v3_10.append(" 个:");
            v0_4.append(v3_10.toString());
            v0_4.append(kotlin.collections.CollectionsKt.joinToString$default(v1_2, "、", 0, 0, 0, 0, new com.yunke.helper.script.wechat.WechatMassTextingScript$q0(this), 30, 0));
        }
        String v0_3 = v0_4.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "StringBuilder().apply(builderAction).toString()");
        int v2_22 = com.yunke.helper.script.Script.a;
        int v3_12 = v2_22.n();
        String v4_8 = this.r;
        StringBuilder v5_4 = new StringBuilder();
        v5_4.append("showSuccessSummary: success=");
        v5_4.append(v4_8);
        v5_4.append(", ignored=");
        v5_4.append(v1_2);
        com.yunke.util.j.c(v3_12, v5_4.toString());
        com.yunke.helper.task.data.z0.j(v2_22.n(), v0_3, this.r.size(), "", this.r.size());
        return;
    }

    public static final synthetic Object k0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.T0(p1);
    }

    private final void k1()
    {
        return;
    }

    public static final synthetic java.util.LinkedHashMap l0(com.yunke.helper.script.wechat.WechatMassTextingScript p0)
    {
        return p0.s;
    }

    public static final synthetic java.util.List m0(com.yunke.helper.script.wechat.WechatMassTextingScript p0)
    {
        return p0.p;
    }

    public static final synthetic java.util.List n0(com.yunke.helper.script.wechat.WechatMassTextingScript p0)
    {
        return p0.o;
    }

    public static final synthetic Object o0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.U0(p1);
    }

    public static final synthetic Object p0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.V0(p1);
    }

    public static final synthetic void q0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, String p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic Object r0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y0(p1);
    }

    public static final synthetic Object s0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Z0(p1);
    }

    public static final synthetic Object t0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f1(p1);
    }

    public static final synthetic Object u0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g1(p1);
    }

    public static final synthetic Object v0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h1(p1);
    }

    public static final synthetic Object w0(com.yunke.helper.script.wechat.WechatMassTextingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i1(p1);
    }

    private final Object x0(String p21, kotlin.coroutines.Continuation p22)
    {
        Object v3_1;
        int v1_0 = p21;
        if (!(p22 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$c)) {
            v3_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$c(this, p22);
        } else {
            v3_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$c) p22);
            com.yunke.helper.script.wechat.WechatMassTextingScript v4_23 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$c) p22).f;
            if ((v4_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$c) p22).f = (v4_23 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$c v7 = v3_1;
        Object v5_42;
        int v2_0;
        int v22_1;
        Object v5_25;
        Object v5_26;
        int v1_7;
        com.yunke.helper.script.wechat.WechatMassTextingScript v4_19;
        com.yunke.helper.script.wechat.WechatMassTextingScript v4_1;
        com.yunke.helper.script.wechat.WechatMassTextingScript v15_0;
        int v1_8;
        com.yunke.helper.script.wechat.WechatMassTextingScript v4_4;
        Object v5_33;
        Object v5_0;
        int v13;
        Object v5_1;
        Object v5_38;
        long v14;
        Boolean v6_9;
        Boolean v6_10;
        int v2_3 = v7.d;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.f) {
            case 0:
                v22_1 = 0;
                kotlin.ResultKt.throwOnFailure(v2_3);
                if ((p21.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p21, "null"))) {
                    int v2_7 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").w("更多功能按钮");
                    v7.a = this;
                    v7.b = p21;
                    v7.f = 1;
                    v2_3 = v2_7.l0(2000, v7);
                    if (v2_3 != v3_2) {
                        v15_0 = this;
                        com.yunke.helper.script.wechat.WechatMassTextingScript v4_13 = ((com.yunke.rpa.uni.UiObject) v2_3);
                        if (v4_13 == null) {
                            v13 = "android.widget.EditText";
                            v2_0 = 1;
                            v4_4 = v15_0;
                            Object v5_8 = com.yunke.rpa.api.By.a.q(v13).w0(v2_0);
                            v7.a = v4_4;
                            v7.b = v1_0;
                            v7.f = 4;
                            v14 = 2000;
                            v5_1 = v5_8.l0(2000, v7);
                            if (v5_1 != v3_2) {
                                Object v5_9 = ((com.yunke.rpa.uni.UiObject) v5_1);
                                if (v5_9 != null) {
                                    v7.a = v4_4;
                                    v7.b = v1_0;
                                    v7.f = 5;
                                    if (com.yunke.rpa.uni.UiObject.B(v5_9, 0, 0, v7, 3, 0) != v3_2) {
                                        v4_1 = v4_4;
                                        v7.a = v4_1;
                                        v7.b = v1_0;
                                        v7.f = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                            Object v5_16 = com.yunke.rpa.api.By.a.q(v13).w0(v2_0);
                                            v7.a = v4_1;
                                            v7.b = v1_0;
                                            v7.f = 7;
                                            v5_0 = v5_16.l0(v14, v7);
                                            if (v5_0 != v3_2) {
                                                Object v5_17 = ((com.yunke.rpa.uni.UiObject) v5_0);
                                                if (v5_17 != null) {
                                                    v7.a = v4_1;
                                                    v7.b = v1_0;
                                                    v7.f = 8;
                                                    if (v5_17.N0(v1_0, v7) != v3_2) {
                                                        v4_1.x("已填入文本内容");
                                                        v7.a = v4_1;
                                                        v7.b = v1_0;
                                                        v7.f = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(v14, v7) != v3_2) {
                                                            Object v5_24 = com.yunke.rpa.api.By.a.q("Button").r0("发送");
                                                            v7.a = v4_1;
                                                            v7.b = v1_0;
                                                            v7.f = 10;
                                                            v5_25 = v5_24.l0(1500, v7);
                                                            if (v5_25 != v3_2) {
                                                                v5_26 = ((com.yunke.rpa.uni.UiObject) v5_25);
                                                                v4_19 = v1_0;
                                                                v1_8 = v4_1;
                                                                v6_9 = v2_0;
                                                                if ((v6_9 >= 4) || (v5_26 != null)) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_0);
                                                                } else {
                                                                    Object v5_28 = new StringBuilder();
                                                                    v5_28.append("未找到发送按钮,重新点击输入框并填入文本(第 ");
                                                                    v5_28.append(v6_9);
                                                                    v5_28.append(" 次,最多 3 次)");
                                                                    v1_8.x(v5_28.toString());
                                                                    Object v5_32 = com.yunke.rpa.api.By.a.q(v13).w0(v2_0);
                                                                    v7.a = v1_8;
                                                                    v7.b = v4_19;
                                                                    v7.c = v6_9;
                                                                    v7.f = 11;
                                                                    v5_33 = v5_32.l0(v14, v7);
                                                                    if (v5_33 != v3_2) {
                                                                        v6_10 = v1_8;
                                                                        v1_7 = v6_9;
                                                                        Object v5_34 = ((com.yunke.rpa.uni.UiObject) v5_33);
                                                                        if (v5_34 != null) {
                                                                            v5_34.s();
                                                                            Object v5_35 = com.yunke.rpa.api.By.a;
                                                                            v5_35.P0(2500);
                                                                            Object v5_37 = v5_35.q(v13).w0(v2_0);
                                                                            v7.a = v6_10;
                                                                            v7.b = v4_19;
                                                                            v7.c = v1_7;
                                                                            v7.f = 12;
                                                                            v5_38 = v5_37.l0(v14, v7);
                                                                            if (v5_38 != v3_2) {
                                                                                Object v5_39 = ((com.yunke.rpa.uni.UiObject) v5_38);
                                                                                if (v5_39 != null) {
                                                                                    v5_39.H0(v4_19);
                                                                                    Object v5_41 = new StringBuilder();
                                                                                    v5_41.append("输入框内容");
                                                                                    v5_41.append(v4_19);
                                                                                    v6_10.x(v5_41.toString());
                                                                                    Object v5_44 = com.yunke.rpa.api.By.a;
                                                                                    v5_44.P0(3500);
                                                                                    Object v5_46 = v5_44.q("Button").r0("发送");
                                                                                    v7.a = v6_10;
                                                                                    v7.b = v4_19;
                                                                                    v7.c = v1_7;
                                                                                    v7.f = 13;
                                                                                    v5_42 = v5_46.l0(1500, v7);
                                                                                    if (v5_42 != v3_2) {
                                                                                        v5_26 = ((com.yunke.rpa.uni.UiObject) v5_42);
                                                                                        v6_9 = (v1_7 + v2_0);
                                                                                        v1_8 = v6_10;
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v22_1);
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v22_1);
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
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v22_1);
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v22_1);
                                }
                            } else {
                            }
                        } else {
                            v7.a = v15_0;
                            v7.b = v1_0;
                            v7.f = 2;
                            v13 = "android.widget.EditText";
                            v2_0 = 1;
                            if (com.yunke.rpa.uni.UiObject.w(v4_13, 0, 0, v7, 3, 0) != v3_2) {
                                v4_4 = v15_0;
                                v7.a = v4_4;
                                v7.b = v1_0;
                                v7.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                    this.x("输入框内容为空,跳过文本输入(可能为图片/视频)");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            case 1:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                com.yunke.helper.script.wechat.WechatMassTextingScript v4_9 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v15_0 = v4_9;
                break;
            case 2:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v2_0 = 1;
                break;
            case 3:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v2_0 = 1;
                break;
            case 4:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v14 = 2000;
                v5_1 = v2_3;
                v2_0 = 1;
                break;
            case 5:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v2_0 = 1;
                v14 = 2000;
                break;
            case 6:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v2_0 = 1;
                v14 = 2000;
                break;
            case 7:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v14 = 2000;
                v5_0 = v2_3;
                v2_0 = 1;
                break;
            case 8:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v2_0 = 1;
                v14 = 2000;
                break;
            case 9:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v2_0 = 1;
                v14 = 2000;
                break;
            case 10:
                v22_1 = 0;
                v1_0 = ((String) v7.b);
                v4_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v14 = 2000;
                v5_25 = v2_3;
                v2_0 = 1;
                break;
            case 11:
                v22_1 = 0;
                v1_7 = v7.c;
                v4_19 = ((String) v7.b);
                com.yunke.helper.script.wechat.WechatMassTextingScript v15_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v5_33 = v2_3;
                v2_0 = 1;
                v6_10 = v15_6;
                v14 = 2000;
                break;
            case 12:
                v22_1 = 0;
                v1_7 = v7.c;
                v4_19 = ((String) v7.b);
                com.yunke.helper.script.wechat.WechatMassTextingScript v15_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v5_38 = v2_3;
                v2_0 = 1;
                v6_10 = v15_4;
                v14 = 2000;
                break;
            case 13:
                v1_7 = v7.c;
                v4_19 = ((String) v7.b);
                v22_1 = 0;
                com.yunke.helper.script.wechat.WechatMassTextingScript v15_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v13 = "android.widget.EditText";
                v5_42 = v2_3;
                v2_0 = 1;
                v6_10 = v15_2;
                v14 = 2000;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    private final Object y0(kotlin.coroutines.Continuation p33)
    {
        String v1_1;
        if (!(p33 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$d)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatMassTextingScript$d(this, p33);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$d) p33);
            com.yunke.helper.script.wechat.WechatMassTextingScript v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$d) p33).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$d) p33).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript$d v6_0 = v1_1;
        Object v3_0;
        Object v3_6;
        Boolean v0_7;
        Boolean v0_4 = v6_0.a;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                Boolean v0_10 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").w("更多功能按钮");
                v6_0.c = 1;
                v0_4 = v0_10.l0(2000, v6_0);
                if (v0_4 != v1_3) {
                    Object v3_16 = ((com.yunke.rpa.uni.UiObject) v0_4);
                    if (v3_16 != null) {
                        v6_0.c = 2;
                        if (com.yunke.rpa.uni.UiObject.w(v3_16, 0, 0, v6_0, 3, 0) != v1_3) {
                            v6_0.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v1_3) {
                                v6_0.c = 4;
                                com.yunke.helper.script.wechat.WechatMassTextingScript$d v26 = v6_0;
                                v0_7 = 1;
                                v3_0 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "相册", 0, 0, 0, 2000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26, 2097134, 0);
                                v6_0 = v26;
                                if (v3_0 != v1_3) {
                                    Object v3_1 = ((CharSequence) v3_0);
                                    if ((v3_1 != null) && (v3_1.length() != 0)) {
                                        Object v3_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                                        v6_0.c = 5;
                                        v3_6 = v3_5.l0(2000, v6_0);
                                        if (v3_6 != v1_3) {
                                            Object v3_7 = ((com.yunke.rpa.uni.UiObject) v3_6);
                                            if (v3_7 != null) {
                                                v6_0.c = 6;
                                                if (com.yunke.rpa.uni.UiObject.w(v3_7, 0, 0, v6_0, 3, 0) != v1_3) {
                                                    v6_0.c = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_3) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_7);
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
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_0 = v0_4;
                v0_7 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_6 = v0_4;
                v0_7 = 1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_7 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_7 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_7);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_3;
    }

    private final Object z0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$e)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatMassTextingScript$e(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$e) p7);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$e) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$e) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatMassTextingScript v2_2;
        Boolean v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatMassTextingScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "addVideoOrImgBase");
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.y0(v0_2);
            if (v7_1 != v1_1) {
                v2_2 = this;
                if (((Boolean) v7_1).booleanValue()) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "addVideoOrImgBase---true");
                    v0_2.a = 0;
                    v0_2.d = 3;
                    Boolean v7_11 = v2_2.E0(1, v0_2);
                    if (v7_11 != v1_1) {
                        return v7_11;
                    }
                } else {
                    v0_2.a = v2_2;
                    v0_2.d = 2;
                    v7_1 = v2_2.y0(v0_2);
                    if (v7_1 != v1_1) {
                        if (((Boolean) v7_1).booleanValue()) {
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_2 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                        return v7_1;
                    }
                }
            }
        }
        return v1_1;
    }

    protected Object A(kotlin.coroutines.Continuation p14)
    {
        String v0_6;
        if (!(p14 instanceof com.yunke.helper.script.wechat.WechatMassTextingScript$i0)) {
            v0_6 = new com.yunke.helper.script.wechat.WechatMassTextingScript$i0(this, p14);
        } else {
            v0_6 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$i0) p14);
            java.util.ArrayList v1_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript$i0) p14).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatMassTextingScript$i0) p14).d = (v1_4 - -2147483648);
            }
        }
        String v0_4;
        kotlin.Unit v14_7 = v0_6.b;
        java.util.ArrayList v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Iterator v2_1 = v0_6.d;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_7);
            v0_6.a = this;
            v0_6.d = 1;
            if (super.A(v0_6) != v1_3) {
                v0_4 = this;
            } else {
                return v1_3;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_4 = ((com.yunke.helper.script.wechat.WechatMassTextingScript) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
            }
        }
        String v0_8 = v0_4.d1();
        v0_8.p.clear();
        if (v0_8.j.length() > 0) {
            kotlin.Unit v14_15 = v0_8.p;
            java.util.ArrayList v1_7 = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(v0_8.j, ";", ",", 0, 4, 0), "，", ",", 0, 4, 0), new String[] {","}), 0, 0, 6, 0);
            java.util.Iterator v2_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_7, 10));
            java.util.ArrayList v1_8 = v1_7.iterator();
            while (v1_8.hasNext()) {
                v2_7.add(kotlin.text.StringsKt.trim(((String) v1_8.next())).toString());
            }
            java.util.ArrayList v1_10 = new java.util.ArrayList();
            java.util.Iterator v2_8 = v2_7.iterator();
            while (v2_8.hasNext()) {
                Object v3_0 = v2_8.next();
                if (((String) v3_0).length() > 0) {
                    v1_10.add(v3_0);
                }
            }
            v14_15.addAll(v1_10);
        }
        kotlin.Unit v14_16 = v0_8.h;
        java.util.ArrayList v1_11 = v0_8.i;
        java.util.Iterator v2_9 = v0_8.j;
        Object v3_13 = v0_8.k;
        int v4_5 = v0_8.e.getTagSendType();
        int v5_2 = v0_8.m;
        StringBuilder v6_2 = new StringBuilder();
        v6_2.append("任务参数: taskKey=");
        v6_2.append(v14_16);
        v6_2.append(", content=");
        v6_2.append(v1_11);
        v6_2.append(", condition=");
        v6_2.append(v2_9);
        v6_2.append(", searchType=");
        v6_2.append(v3_13);
        v6_2.append(", tagSendType=");
        v6_2.append(v4_5);
        v6_2.append(", materialType=");
        v6_2.append(v5_2);
        v0_8.x(v6_2.toString());
        kotlin.Unit v14_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_1 = v0_8.v();
        java.util.ArrayList v1_2 = new StringBuilder();
        v1_2.append("正在执行");
        v1_2.append(v0_1);
        v14_6.j(v1_2.toString());
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化任务", new com.yunke.helper.script.wechat.WechatMassTextingScript$v(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Action("进入微信主页", com.yunke.helper.newScript.nodes.WechatNodes.a.e(), new com.yunke.helper.script.wechat.WechatMassTextingScript$w(this, 0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入群发助手并新建群发", new com.yunke.helper.script.wechat.WechatMassTextingScript$x(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v13_3 = new com.yunke.helper.newScript.core.ScriptStep$Loop("按批发送", new com.yunke.helper.script.wechat.WechatMassTextingScript$y(this, 0), new com.yunke.helper.script.wechat.WechatMassTextingScript$z(this), new com.yunke.helper.script.wechat.WechatMassTextingScript$a0(this, 0), com.yunke.helper.newScript.core.LoopErrorStrategy.a, new com.yunke.helper.script.wechat.WechatMassTextingScript$b0(this, 0), 0, 3, 0, 0, 832, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v14_6 = new com.yunke.helper.newScript.core.ScriptStep$Logic("返回首页", new com.yunke.helper.script.wechat.WechatMassTextingScript$c0(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_6 = new com.yunke.helper.newScript.core.ScriptStep[5];
        v2_6[0] = v1_1;
        v2_6[1] = v11_1;
        v2_6[2] = v12_2;
        v2_6[3] = v13_3;
        v2_6[4] = v14_6;
        return kotlin.collections.CollectionsKt.listOf(v2_6);
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.WechatNodes.a;
        int v1_1 = v0_0.e();
        java.util.List v0_6 = v0_0.g();
        com.yunke.helper.newScript.core.PageNode v2_1 = com.yunke.helper.newScript.nodes.MassTextingNodes.a;
        com.yunke.helper.newScript.core.PageNode v3 = v2_1.a();
        com.yunke.helper.newScript.core.PageNode v4 = v2_1.c();
        com.yunke.helper.newScript.core.PageNode v5 = v2_1.b();
        com.yunke.helper.newScript.core.PageNode v2_0 = v2_1.d();
        com.yunke.helper.newScript.core.PageNode[] v6_1 = new com.yunke.helper.newScript.core.PageNode[6];
        v6_1[0] = v1_1;
        v6_1[1] = v0_6;
        v6_1[2] = v3;
        v6_1[3] = v4;
        v6_1[4] = v5;
        v6_1[5] = v2_0;
        return kotlin.collections.CollectionsKt.listOf(v6_1);
    }

    protected String v()
    {
        return this.f;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p1, kotlin.coroutines.Continuation p2)
    {
        this.k1();
        this.e1(p1);
        return kotlin.Unit.INSTANCE;
    }
}
