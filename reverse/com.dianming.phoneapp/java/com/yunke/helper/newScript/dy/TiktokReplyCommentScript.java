package com.yunke.helper.newScript.dy;
public final class TiktokReplyCommentScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int A = 2;
    public static final int B = 10;
    public static final long C = 5000;
    public static final long D = 30000;
    public static final long E = 500;
    public static final long F = 90;
    private static final com.yunke.helper.newScript.dy.TiktokReplyCommentScript$a v = None;
    public static final int w = 0;
    public static final int x = 3;
    public static final int y = 4;
    public static final int z = 3;
    private final java.util.List e;
    private final String f;
    private final int g;
    private final int h;
    private final int i;
    private final boolean j;
    private final String k;
    private final java.util.List l;
    private final java.util.LinkedHashSet m;
    private int n;
    private boolean o;
    private final java.util.List p;
    private String q;
    private String r;
    private volatile boolean s;
    private volatile String t;
    private final java.util.Set u;

    static TiktokReplyCommentScript()
    {
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript.v = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$a(0);
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript.w = 8;
        return;
    }

    public TiktokReplyCommentScript(java.util.List p18, String p19, int p20, int p21, int p22, boolean p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "titleList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "taskKey");
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v0_1 = ;
v0_1.e = p18;
        v0_1.f = p19;
        v0_1.g = p20;
        v0_1.h = p21;
        v0_1.i = p22;
        v0_1.j = p23;
        v0_1.k = "抖音回复评论";
        String v2_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p18, 10));
        java.util.Set v1_1 = p18.iterator();
        while (v1_1.hasNext()) {
            v2_7.add(kotlin.text.StringsKt.trim(((String) v1_1.next())).toString());
        }
        java.util.Set v1_3 = new java.util.ArrayList();
        String v2_8 = v2_7.iterator();
        while (v2_8.hasNext()) {
            String v3_6 = v2_8.next();
            if (((String) v3_6).length() > 0) {
                v1_3.add(v3_6);
            }
        }
        v0_1.l = v1_3;
        v0_1.m = new java.util.LinkedHashSet();
        v0_1.p = new java.util.ArrayList();
        v0_1.q = "";
        v0_1.r = "";
        v0_1.t = "";
        String v4 = "互相关注";
        String v6 = "回关";
        String v8 = "好友";
        String v10 = "粉丝";
        String v12 = "有更新";
        String v14 = "看作品";
        v0_1.u = kotlin.collections.SetsKt.setOf(new String[] {"关注", "店铺/橱窗"}));
        return;
    }

    public synthetic TiktokReplyCommentScript(java.util.List p8, String p9, int p10, int p11, int p12, boolean p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 2) != 0) {
            p9 = "";
        }
        int v3;
        if ((p14 & 4) == 0) {
            v3 = p10;
        } else {
            v3 = 0;
        }
        if ((p14 & 8) != 0) {
            p11 = 3;
        }
        if ((p14 & 16) != 0) {
            p12 = 20;
        }
        boolean v6;
        if ((p14 & 32) == 0) {
            v6 = p13;
        } else {
            v6 = 0;
        }
        this(p8, p9, v3, p11, p12, v6);
        return;
    }

    private final boolean A0(String p7)
    {
        java.util.Iterator v0_0 = this.l;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.Iterator v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                boolean v2_1 = ((String) v0_1.next());
                if ((kotlin.text.StringsKt.contains$default(p7, v2_1, 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v2_1, p7, 0, 2, 0))) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final Object B0(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$s)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$s(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$s) p10);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$s) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$s) p10).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v10_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript$t v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.helper.newScript.core.StepResult$Success v10_2 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript$t v2_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$t(0);
            v0_2.c = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v10_2, v2_2, v0_2) != v1_1) {
                v0_2.c = 2;
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v0_2) != v1_1) {
                    if (!com.yunke.helper.script.Script.a.h()) {
                        v0_2.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(5000, v0_2) != v1_1) {
                            if (!com.yunke.helper.script.Script.a.h()) {
                                v0_2.c = 4;
                                v10_1 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_2);
                                if (v10_1 == v1_1) {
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
        if (((Boolean) v10_1).booleanValue()) {
            if (!com.yunke.helper.script.Script.a.h()) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
        }
    }

    private final Object C0(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.newScript.core.LoopBatch v2_1;
        if (!(p19 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$u)) {
            v2_1 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$u(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$u) p19);
            java.util.List v3_8 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$u) p19).e;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$u) p19).e = (v3_8 - -2147483648);
            }
        }
        Object v1_23;
        boolean v9_5;
        int v4_0;
        Object v1_10 = v2_1.c;
        java.util.List v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_2 = v2_1.e;
        if (v4_2 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_10);
            if (!this.o) {
                Object v1_22 = this.g;
                if ((v1_22 <= null) || (this.n < v1_22)) {
                    v1_23 = this;
                    v4_0 = 0;
                    if ((!com.yunke.helper.script.Script.a.h()) && (!v1_23.s)) {
                        boolean v9_12 = com.yunke.helper.newScript.nodes.TiktokNodes.a.d();
                        v2_1.a = v1_23;
                        v2_1.b = v4_0;
                        v2_1.e = 1;
                        boolean v9_13 = v9_12.b(v2_1);
                        if (v9_13 != v3_2) {
                            v9_5 = v1_23;
                            v1_10 = v9_13;
                            if (((Boolean) v1_10).booleanValue()) {
                                Object v1_4 = v9_5.r0();
                                long v10_3 = new java.util.ArrayList();
                                Object v1_5 = v1_4.iterator();
                                while (v1_5.hasNext()) {
                                    com.yunke.helper.newScript.core.LoopBatch v11_10 = v1_5.next();
                                    if (!v9_5.m.contains(((String) v11_10))) {
                                        v10_3.add(v11_10);
                                    }
                                }
                                Object v1_6 = v9_5.g;
                                if (v1_6 > null) {
                                    Object v1_7 = (v1_6 - v9_5.n);
                                    if (v1_7 > null) {
                                        if (v10_3.size() > v1_7) {
                                            v10_3 = kotlin.collections.CollectionsKt.take(v10_3, v1_7);
                                        }
                                    } else {
                                        return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
                                    }
                                }
                                java.util.List v12_0 = v10_3;
                                if (v12_0.isEmpty()) {
                                    Object v1_9 = v9_5.g;
                                    if ((v1_9 <= null) || (v9_5.n < v1_9)) {
                                        if (v9_5.M0()) {
                                            v4_0++;
                                            if (v4_0 < 3) {
                                                v2_1.a = v9_5;
                                                v2_1.b = v4_0;
                                                v2_1.e = 3;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) == v3_2) {
                                                }
                                            } else {
                                                v9_5.x("连续 3 屏无新的关注人，判定列表到底");
                                                v9_5.o = 1;
                                                return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
                                            }
                                        } else {
                                            v9_5.x("关注列表滚动失败，判定列表到底");
                                            v9_5.o = 1;
                                            return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
                                        }
                                    } else {
                                        return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
                                    }
                                } else {
                                    int v13_1;
                                    v9_5.m.addAll(v12_0);
                                    Object v1_17 = (v9_5.n + v12_0.size());
                                    v9_5.n = v1_17;
                                    com.yunke.helper.newScript.core.LoopBatch v2_8 = new StringBuilder();
                                    v2_8.append("本批关注的人：");
                                    v2_8.append(v12_0);
                                    v2_8.append("（累计 ");
                                    v2_8.append(v1_17);
                                    v2_8.append(" 人）");
                                    v9_5.x(v2_8.toString());
                                    Object v1_20 = v9_5.g;
                                    if ((v1_20 > null) && (v9_5.n >= v1_20)) {
                                        v13_1 = 0;
                                    } else {
                                        v13_1 = 1;
                                    }
                                    return new com.yunke.helper.newScript.core.LoopBatch(v12_0, v13_1, 0, 4, 0);
                                }
                            } else {
                                long v10_1 = com.yunke.helper.newScript.nodes.TiktokNodes.a.d();
                                com.yunke.helper.newScript.core.LoopBatch v11_0 = v9_5.t();
                                v2_1.a = v9_5;
                                v2_1.b = v4_0;
                                v2_1.e = 2;
                                if (com.yunke.helper.newScript.core.NodeNavigator.a.g(v10_1, v11_0, v2_1) != v3_2) {
                                }
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
                    }
                } else {
                    com.yunke.helper.newScript.core.LoopBatch v2_12 = new StringBuilder();
                    v2_12.append("已达到人数限制 ");
                    v2_12.append(v1_22);
                    v2_12.append("，结束关注列表遍历");
                    this.x(v2_12.toString());
                    return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
                }
            } else {
                return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, 0, 4, 0);
            }
        } else {
            if (v4_2 == 1) {
                v4_0 = v2_1.b;
                v9_5 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
            } else {
                if (v4_2 == 2) {
                    v4_0 = v2_1.b;
                    v9_5 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_10);
                } else {
                    if (v4_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_0 = v2_1.b;
                        v9_5 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_10);
                        v1_23 = v9_5;
                    }
                }
            }
        }
        return v3_2;
    }

    private final com.yunke.helper.newScript.dy.TiktokCommentInfo D0(com.yunke.rpa.uni.UiObject p6)
    {
        try {
            com.yunke.helper.newScript.dy.TiktokCommentInfo v1_0 = com.yunke.rpa.api.By.a;
            String v2_6 = p6.N(v1_0.X("com.ss.android.ugc.aweme:id/title").w0(1));
        } catch (Exception) {
            return 0;
        }
        if (v2_6 == null) {
            return 0;
        } else {
            String v2_0 = v2_6.Q0();
            if (v2_0 == null) {
                return 0;
            } else {
                String v2_2 = kotlin.text.StringsKt.trim(v2_0).toString();
                if (v2_2 == null) {
                    return 0;
                } else {
                    String v6_1 = p6.N(v1_0.X("com.ss.android.ugc.aweme:id/content").w0(1));
                    if (v6_1 == null) {
                        return 0;
                    } else {
                        String v6_2 = v6_1.Q0();
                        if (v6_2 == null) {
                            return 0;
                        } else {
                            String v6_4 = kotlin.text.StringsKt.trim(v6_2).toString();
                            if (v6_4 == null) {
                                return 0;
                            } else {
                                if (v2_2.length() != 0) {
                                    if (v6_4.length() != 0) {
                                        return new com.yunke.helper.newScript.dy.TiktokCommentInfo(v2_2, v6_4);
                                    }
                                } else {
                                }
                                return 0;
                            }
                        }
                    }
                }
            }
        }
    }

    private final Object E0(String p22, kotlin.coroutines.Continuation p23)
    {
        String v3_1;
        Object v1_0 = p22;
        if (!(p23 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$x)) {
            v3_1 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$x(this, p23);
        } else {
            v3_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$x) p23);
            String v4_3 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$x) p23).f;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$x) p23).f = (v4_3 - -2147483648);
            }
        }
        Object v1_1;
        Object v1_2;
        String v7_2;
        String v5_0;
        String v5_1;
        Object v2_5 = v3_1.d;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_0 = 0;
        switch (v3_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_5);
                if (!com.yunke.helper.script.Script.a.h()) {
                    Object v2_41 = new StringBuilder();
                    v2_41.append("开始处理关注的人：");
                    v2_41.append(p22);
                    this.x(v2_41.toString());
                    Object v2_44 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    String v5_12 = new StringBuilder();
                    v5_12.append("正在检查：");
                    v5_12.append(p22);
                    v2_44.f(v5_12.toString());
                    Object v2_48 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p22).w0(1);
                    v3_1.a = this;
                    v3_1.b = p22;
                    v3_1.f = 1;
                    v2_5 = v2_48.l0(2000, v3_1);
                    if (v2_5 != v4_1) {
                        v5_0 = this;
                        Object v2_0 = ((com.yunke.rpa.uni.UiObject) v2_5);
                        if (v2_0 != null) {
                            com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, v2_0.unwrap(), 0, 0, 4, 0);
                            v3_1.a = v5_0;
                            v3_1.b = v1_0;
                            v3_1.f = 2;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v3_1) != v4_1) {
                                Object v2_4 = com.yunke.helper.newScript.nodes.TiktokNodes.a.g();
                                v3_1.a = v5_0;
                                v3_1.b = v1_0;
                                v3_1.f = 3;
                                v2_5 = v2_4.b(v3_1);
                                if (v2_5 != v4_1) {
                                    if (((Boolean) v2_5).booleanValue()) {
                                        Object v2_10 = kotlin.collections.CollectionsKt.listOf(new String[] {"暂无作品", "还没有作品"}));
                                        if ((v2_10 == null) || (!v2_10.isEmpty())) {
                                            v7_2 = v5_0;
                                            v5_1 = v1_0;
                                            v1_1 = v2_10.iterator();
                                            if (!v1_1.hasNext()) {
                                                v1_0 = v5_1;
                                                v5_0 = v7_2;
                                                if (v6_0 == 0) {
                                                    v3_1.a = v5_0;
                                                    v3_1.b = v1_0;
                                                    v3_1.c = 0;
                                                    v3_1.f = 7;
                                                    v2_5 = v5_0.p0(v3_1);
                                                    if (v2_5 != v4_1) {
                                                        Object v2_18 = v1_0;
                                                        v1_2 = v5_0;
                                                        String v5_3 = v3_1;
                                                        if (((Boolean) v2_5).booleanValue()) {
                                                            v5_3.a = v1_2;
                                                            v5_3.b = 0;
                                                            v5_3.f = 9;
                                                            if (v1_2.K0(v2_18, v5_3) != v4_1) {
                                                                v3_1 = v5_3;
                                                                v3_1.a = 0;
                                                                v3_1.f = 10;
                                                                if (v1_2.l0(v3_1) != v4_1) {
                                                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                } else {
                                                                    return v4_1;
                                                                }
                                                            } else {
                                                                return v4_1;
                                                            }
                                                        } else {
                                                            String v3_7 = new StringBuilder();
                                                            v3_7.append(v2_18);
                                                            v3_7.append(" 未找到可点击的作品视频，跳过");
                                                            v1_2.x(v3_7.toString());
                                                            v5_3.a = 0;
                                                            v5_3.b = 0;
                                                            v5_3.f = 8;
                                                            if (v1_2.l0(v5_3) != v4_1) {
                                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                            } else {
                                                                return v4_1;
                                                            }
                                                        }
                                                    } else {
                                                        return v4_1;
                                                    }
                                                } else {
                                                    Object v2_26 = new StringBuilder();
                                                    v2_26.append(v1_0);
                                                    v2_26.append(" 暂无作品，跳过");
                                                    v5_0.x(v2_26.toString());
                                                    v3_1.a = 0;
                                                    v3_1.b = 0;
                                                    v3_1.c = 0;
                                                    v3_1.f = 6;
                                                    if (v5_0.l0(v3_1) != v4_1) {
                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                    } else {
                                                        return v4_1;
                                                    }
                                                }
                                            } else {
                                                Object v2_16 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(((String) v1_1.next())).w0(1);
                                                v3_1.a = v7_2;
                                                v3_1.b = v5_1;
                                                v3_1.c = v1_1;
                                                v3_1.f = 5;
                                                v2_5 = v2_16.l0(500, v3_1);
                                                if (v2_5 != v4_1) {
                                                    if (v2_5 == null) {
                                                    } else {
                                                        v1_0 = v5_1;
                                                        v5_0 = v7_2;
                                                        v6_0 = 1;
                                                    }
                                                } else {
                                                    return v4_1;
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        Object v2_28 = new StringBuilder();
                                        v2_28.append("未进入 ");
                                        v2_28.append(v1_0);
                                        v2_28.append(" 的个人主页");
                                        v5_0.x(v2_28.toString());
                                        v3_1.a = v1_0;
                                        v3_1.b = 0;
                                        v3_1.f = 4;
                                        if (v5_0.l0(v3_1) != v4_1) {
                                        } else {
                                            return v4_1;
                                        }
                                    }
                                } else {
                                    return v4_1;
                                }
                            } else {
                                return v4_1;
                            }
                        } else {
                            String v3_11 = new StringBuilder();
                            v3_11.append("关注列表中未找到：");
                            v3_11.append(v1_0);
                            return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v3_11.toString());
                        }
                    } else {
                        return v4_1;
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$FailedSkip("任务被中断");
                }
            case 1:
                v1_0 = ((String) v3_1.b);
                v5_0 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 2:
                v1_0 = ((String) v3_1.b);
                v5_0 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 3:
                v1_0 = ((String) v3_1.b);
                v5_0 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 4:
                v1_0 = ((String) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 5:
                v1_1 = ((java.util.Iterator) v3_1.c);
                v5_1 = ((String) v3_1.b);
                v7_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v2_5);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            case 7:
                v1_0 = ((String) v3_1.b);
                v5_0 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v2_5);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            case 9:
                v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v2_5);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        String v3_9 = new StringBuilder();
        v3_9.append("未进入 ");
        v3_9.append(v1_0);
        v3_9.append(" 的个人主页");
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v3_9.toString());
    }

    private final Object F0(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$y)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$y(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$y) p5);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$y) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$y) p5).c = (v1_2 - -2147483648);
            }
        }
        String v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            String v5_5 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/desc").m("android.widget.TextView").w0(1);
            v0_2.c = 1;
            v5_1 = v5_5.l0(1000, v0_2);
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
        String v5_8 = ((com.yunke.rpa.uni.UiObject) v5_1);
        if (v5_8 != null) {
            String v5_9 = v5_8.Q0();
            if (v5_9 != null) {
                String v5_11 = kotlin.text.StringsKt.trim(v5_9).toString();
                if (v5_11 != null) {
                    return kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.removeSuffix(v5_11, " 展开>"), " >")).toString();
                }
            }
        }
        return "";
    }

    private final Object G0(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$z)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$z(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$z) p5);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$z) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$z) p5).c = (v1_2 - -2147483648);
            }
        }
        String v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            String v5_6 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/title").m("android.widget.TextView").r0("@").w0(1);
            v0_2.c = 1;
            v5_1 = v5_6.l0(1500, v0_2);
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
        String v5_9 = ((com.yunke.rpa.uni.UiObject) v5_1);
        if (v5_9 != null) {
            String v5_10 = v5_9.Q0();
            if (v5_10 != null) {
                String v5_12 = kotlin.text.StringsKt.trim(v5_10).toString();
                if (v5_12 != null) {
                    return v5_12;
                }
            }
        }
        return "";
    }

    private final Object H0(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$a0)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$a0(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$a0) p6);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$a0) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$a0) p6).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            this.x("单个关注的人处理失败，复位到关注列表");
            v0_2.c = 1;
            if (this.l0(v0_2) != v1_1) {
                v0_2.c = 2;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                    return v1_1;
                }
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
        return kotlin.Unit.INSTANCE;
    }

    private final Object I0(String p28, String p29, String p30, kotlin.coroutines.Continuation p31)
    {
        int v2_6;
        if (!(p31 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b0)) {
            v2_6 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b0(this, p31);
        } else {
            v2_6 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b0) p31);
            com.yunke.helper.newScript.dy.TiktokCommentInfo v3_73 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b0) p31).q;
            if ((v3_73 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b0) p31).q = (v3_73 - -2147483648);
            }
        }
        long v6_0 = v2_6;
        try {
            int v9_9;
            int v21_3;
            Throwable v1_3;
            String v5_0;
            int v15_0;
            int v11_0;
            String v4_19;
            String v4_1;
            int v11_18;
            Object v0_43;
            int v11_19;
            int v15_1;
            String v8_0;
            java.util.Iterator v7_0;
            com.yunke.helper.newScript.dy.TiktokCommentInfo v3_19;
            StringBuilder v13_0;
            String v4_20;
            Object v0_8;
            int v15_2;
            String v5_2;
            Throwable v1_5;
            String v20_1;
            Throwable v10_6;
            com.yunke.helper.newScript.dy.TiktokCommentInfo v3_0;
            Object v0_42;
            String v8_2;
            int v11_3;
            java.util.Iterator v7_2;
            int v2_11;
            int v9_14;
            com.yunke.helper.newScript.dy.TiktokCommentInfo v3_58;
            String v4_22;
            Throwable v1_6;
            String v4_5;
            Object v0_2;
            String v8_4;
            int v11_5;
            com.yunke.helper.newScript.dy.TiktokCommentInfo v3_6;
            String v5_7;
            int v15_7;
            String v12_15;
            int v9_0;
            String v5_8;
            com.yunke.helper.newScript.dy.TiktokCommentInfo v3_62;
            String v4_0;
            Throwable v1_1;
            int v11_8;
            com.yunke.rpa.uni.UiObject v22;
            int v15_9;
            int v14_0;
            Throwable v1_2;
            int v9_2;
            String v5_10;
            int v11_10;
            int v9_21;
            int v24_0;
            Throwable v10_15;
            int v2_1;
            String v12_1;
            com.yunke.helper.newScript.dy.TiktokCommentInfo v23;
            String v5_12;
            String v8_11;
            Throwable v10_16;
            com.yunke.helper.newScript.dy.TiktokCommentInfo v3_12;
            java.util.Iterator v7_11;
            int v11_13;
            Throwable v10_17;
            String v4_14;
            int v9_6;
            int v21_0;
            Object v0_55;
            String v4_16;
            String v5_16;
            Object v0_5 = v6_0.o;
            v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Throwable v10_0 = "androidx.recyclerview.widget.RecyclerView";
            v13_0 = "关闭";
            v14_0 = "android.widget.ImageView";
            switch (v6_0.q) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    if (!this.s) {
                        Object v0_49 = com.yunke.rpa.api.By.a.q("LinearLayout").r(1).w("评论").w0(1);
                        v6_0.a = this;
                        v6_0.b = p28;
                        v6_0.c = p29;
                        v6_0.d = p30;
                        v6_0.q = 1;
                        Object v0_50 = v0_49.l0(2000, v6_0);
                        if (v0_50 != v2_1) {
                            v3_62 = v0_50;
                            v12_15 = this;
                            v0_43 = p28;
                            v9_21 = p29;
                            v11_19 = p30;
                            String v4_28;
                            com.yunke.helper.newScript.dy.TiktokCommentInfo v3_65 = ((com.yunke.rpa.uni.UiObject) v3_62);
                            if (v3_65 == null) {
                                v4_28 = "";
                            } else {
                                v4_28 = v3_65.F();
                                if (v4_28 == null) {
                                }
                            }
                            if (v12_15.w0(v4_28)) {
                                if (v3_65 == null) {
                                    v11_18 = 1500;
                                    v5_16 = v0_43;
                                    v4_22 = v9_21;
                                    v3_58 = v11_19;
                                    v7_11 = v12_15;
                                    v6_0.a = v7_11;
                                    v6_0.b = v5_16;
                                    v6_0.c = v4_22;
                                    v6_0.d = v3_58;
                                    v6_0.q = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(v11_18, v6_0) != v2_1) {
                                        v8_2 = new java.util.HashSet();
                                        v0_2 = v3_58;
                                        v15_1 = v4_22;
                                        v11_0 = v5_16;
                                        v9_0 = v7_11;
                                        v3_0 = 0;
                                        v4_0 = 0;
                                        v5_0 = 0;
                                        v7_0 = 0;
                                        if ((v7_0 >= v9_0.i) || (v5_0 >= 2)) {
                                            v1_1 = v2_1;
                                            v23 = v13_0;
                                            v20_1 = v14_0;
                                            Object v0_28 = com.yunke.rpa.api.By.a.q(v20_1).v(v23).w0(1);
                                            v6_0.a = 0;
                                            v6_0.b = 0;
                                            v6_0.c = 0;
                                            v6_0.d = 0;
                                            v6_0.e = 0;
                                            v6_0.f = 0;
                                            v6_0.g = 0;
                                            v6_0.h = 0;
                                            v6_0.i = 0;
                                            v6_0.j = 0;
                                            v6_0.q = 14;
                                            v0_5 = v0_28.l0(1500, v6_0);
                                            if (v0_5 != v1_1) {
                                                v5_8 = v6_0;
                                                int v2_17 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                if (v2_17 == 0) {
                                                    v5_8.q = 16;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v5_8) != v1_1) {
                                                    } else {
                                                        return v1_1;
                                                    }
                                                } else {
                                                    v5_8.q = 15;
                                                    if (com.yunke.rpa.uni.UiObject.B(v2_17, 0, 0, v5_8, 3, 0) != v1_1) {
                                                        v6_0 = v5_8;
                                                        v5_8 = v6_0;
                                                    } else {
                                                        return v1_1;
                                                    }
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            try {
                                                v12_1 = com.yunke.helper.script.Script.a.h();
                                            } catch (Object v0_4) {
                                                v1_1 = v2_1;
                                                v23 = v13_0;
                                                v20_1 = v14_0;
                                                v2_1 = v20_1;
                                                com.yunke.helper.newScript.dy.TiktokCommentInfo v3_2 = v23;
                                                try {
                                                    Object v0_11 = v0_4.getMessage();
                                                    String v4_7 = new StringBuilder();
                                                    v4_7.append("回复评论异常：");
                                                    v4_7.append(v0_11);
                                                    v9_0.x(v4_7.toString());
                                                    Object v0_16 = com.yunke.rpa.api.By.a.q(v2_1).v(v3_2).w0(1);
                                                    v6_0.a = 0;
                                                    v6_0.b = 0;
                                                    v6_0.c = 0;
                                                    v6_0.d = 0;
                                                    v6_0.e = 0;
                                                    v6_0.f = 0;
                                                    v6_0.g = 0;
                                                    v6_0.h = 0;
                                                    v6_0.i = 0;
                                                    v6_0.j = 0;
                                                    v2_1 = 17;
                                                    v6_0.q = 17;
                                                    com.yunke.helper.newScript.dy.TiktokCommentInfo v3_1 = 1500;
                                                    v0_5 = v0_16.l0(1500, v6_0);
                                                } catch (Object v0_3) {
                                                    int v2_9 = com.yunke.rpa.api.By.a.q(v2_1).v(v3_1).w0(1);
                                                    v6_0.a = v0_3;
                                                    v6_0.b = 0;
                                                    v6_0.c = 0;
                                                    v6_0.d = 0;
                                                    v6_0.e = 0;
                                                    v6_0.f = 0;
                                                    v6_0.g = 0;
                                                    v6_0.h = 0;
                                                    v6_0.i = 0;
                                                    v6_0.j = 0;
                                                    v6_0.q = 20;
                                                    int v2_10 = v2_9.l0(1500, v6_0);
                                                    if (v2_10 != v1_1) {
                                                        v3_12 = v0_3;
                                                        v0_5 = v2_10;
                                                        v7_2 = v6_0;
                                                        String v4_10 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                        if (v4_10 == null) {
                                                            v2_11 = v3_12;
                                                            v7_2.a = v2_11;
                                                            v7_2.q = 22;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7_2) != v1_1) {
                                                                throw v2_11;
                                                            } else {
                                                                return v1_1;
                                                            }
                                                        } else {
                                                            v7_2.a = v3_12;
                                                            v7_2.q = 21;
                                                            if (com.yunke.rpa.uni.UiObject.B(v4_10, 0, 0, v7_2, 3, 0) != v1_1) {
                                                                v6_0 = v7_2;
                                                                v7_2 = v6_0;
                                                            } else {
                                                                return v1_1;
                                                            }
                                                        }
                                                    } else {
                                                        return v1_1;
                                                    }
                                                }
                                                if (v0_5 != v1_1) {
                                                    v5_7 = v6_0;
                                                    int v2_13 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                    if (v2_13 == 0) {
                                                        v5_7.q = 19;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v5_7) != v1_1) {
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    } else {
                                                        v5_7.q = 18;
                                                        if (com.yunke.rpa.uni.UiObject.B(v2_13, 0, 0, v5_7, 3, 0) != v1_1) {
                                                            v6_0 = v5_7;
                                                            v5_7 = v6_0;
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    }
                                                } else {
                                                    return v1_1;
                                                }
                                            } catch (Object v0_3) {
                                                v1_1 = v2_1;
                                                v23 = v13_0;
                                                v20_1 = v14_0;
                                                v2_1 = v20_1;
                                                v3_1 = v23;
                                            }
                                            if (v12_1 != null) {
                                            } else {
                                                v12_1 = v9_0.s;
                                                if (v12_1 == null) {
                                                    String v12_21 = com.yunke.rpa.api.By.a.q(v10_0).w0(1);
                                                    v6_0.a = v9_0;
                                                    v6_0.b = v11_0;
                                                    v6_0.c = v15_1;
                                                    v6_0.d = v0_2;
                                                    v6_0.e = v8_2;
                                                    v6_0.f = 0;
                                                    v6_0.g = 0;
                                                    v6_0.h = 0;
                                                    v6_0.i = 0;
                                                    v6_0.j = 0;
                                                    v6_0.k = v7_0;
                                                    v6_0.l = v5_0;
                                                    v6_0.m = v4_0;
                                                    v6_0.n = v3_0;
                                                    v6_0.q = 4;
                                                    Throwable v1_11 = v3_0;
                                                    String v20_7 = v4_0;
                                                    v12_1 = v12_21.l0(1500, v6_0);
                                                    if (v12_1 != v2_1) {
                                                        v3_6 = v1_11;
                                                        v4_20 = v20_7;
                                                        v1_6 = v0_2;
                                                        v0_5 = v12_1;
                                                        v12_1 = v11_0;
                                                        v11_13 = v15_1;
                                                        v0_55 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                        if ((v0_55 != null) || (v3_6 != null)) {
                                                            v4_5 = v4_20;
                                                            if (v0_55 != null) {
                                                                try {
                                                                    int v28_5 = v1_6;
                                                                    Object v0_64 = v0_55.I(com.yunke.rpa.api.By.a.q("FrameLayout").j(v0_55.l()).w0(1));
                                                                    v1_2 = new java.util.ArrayList();
                                                                    Object v0_65 = v0_64.iterator();
                                                                } catch (Object v0_4) {
                                                                    v1_1 = v2_1;
                                                                } catch (Object v0_3) {
                                                                    v1_1 = v2_1;
                                                                }
                                                                while (v0_65.hasNext()) {
                                                                    try {
                                                                        int v15_5 = ((com.yunke.rpa.uni.UiObject) v0_65.next());
                                                                        com.yunke.helper.newScript.dy.TiktokCommentInfo v29_1 = v3_6;
                                                                        com.yunke.helper.newScript.dy.TiktokCommentInfo v3_3 = v9_0.D0(v15_5);
                                                                    } catch (Object v0_4) {
                                                                        v1_1 = v2_1;
                                                                        v3_2 = v13_0;
                                                                        v2_1 = v14_0;
                                                                    } catch (Object v0_3) {
                                                                        v1_1 = v2_1;
                                                                        v3_1 = v13_0;
                                                                        v2_1 = v14_0;
                                                                    }
                                                                    if (v3_3 != null) {
                                                                        String v30_1 = v4_5;
                                                                        String v4_2 = v3_3.f();
                                                                        String v20_0 = v5_0;
                                                                        String v5_3 = v3_3.e();
                                                                        int v21_1 = v6_0;
                                                                        try {
                                                                            long v6_2 = new StringBuilder();
                                                                            v6_2.append(v4_2);
                                                                            v6_2.append("|");
                                                                            v6_2.append(v5_3);
                                                                            String v4_4 = v6_2.toString();
                                                                        } catch (Object v0_4) {
                                                                            v1_1 = v2_1;
                                                                            v3_2 = v13_0;
                                                                            v2_1 = v14_0;
                                                                            v6_0 = v21_1;
                                                                        } catch (Object v0_3) {
                                                                            v1_1 = v2_1;
                                                                            v3_1 = v13_0;
                                                                            v2_1 = v14_0;
                                                                            v6_0 = v21_1;
                                                                        }
                                                                        if (!v8_2.contains(v4_4)) {
                                                                            v8_2.add(v4_4);
                                                                            v1_2.add(kotlin.TuplesKt.to(v15_5, v3_3));
                                                                        }
                                                                        v3_6 = v29_1;
                                                                        v4_5 = v30_1;
                                                                        v5_0 = v20_0;
                                                                        v6_0 = v21_1;
                                                                    } else {
                                                                        v3_6 = v29_1;
                                                                    }
                                                                }
                                                                int v21_6 = v6_0;
                                                                try {
                                                                    v4_16 = v3_6;
                                                                    v5_12 = v4_5;
                                                                    v15_0 = v1_2.iterator();
                                                                    v3_19 = v12_1;
                                                                    v6_0 = v5_0;
                                                                    v0_2 = v28_5;
                                                                    v12_1 = v9_0;
                                                                    v9_0 = v8_2;
                                                                    v8_0 = v7_0;
                                                                    v7_0 = v21_6;
                                                                } catch (Object v0_4) {
                                                                    v1_1 = v2_1;
                                                                    v23 = v13_0;
                                                                    v20_1 = v14_0;
                                                                    v2_1 = v20_1;
                                                                    v6_0 = v21_6;
                                                                } catch (Object v0_3) {
                                                                    v1_1 = v2_1;
                                                                    v23 = v13_0;
                                                                    v20_1 = v14_0;
                                                                    v2_1 = v20_1;
                                                                    v6_0 = v21_6;
                                                                }
                                                                try {
                                                                    if (!v15_0.hasNext()) {
                                                                        v21_0 = v1_2;
                                                                        v1_1 = v2_1;
                                                                        v22 = v10_0;
                                                                        v23 = v13_0;
                                                                        v20_1 = v14_0;
                                                                    } else {
                                                                        String v20_11 = ((kotlin.Pair) v15_0.next());
                                                                        v22 = v10_0;
                                                                        Throwable v10_19 = ((com.yunke.rpa.uni.UiObject) v20_11.component1());
                                                                        v23 = v13_0;
                                                                        try {
                                                                            v13_0 = ((com.yunke.helper.newScript.dy.TiktokCommentInfo) v20_11.component2());
                                                                            v20_1 = v14_0;
                                                                        } catch (Object v0_4) {
                                                                            v1_1 = v2_1;
                                                                            v20_1 = v14_0;
                                                                            v6_0 = v7_0;
                                                                            v9_0 = v12_1;
                                                                        } catch (Object v0_3) {
                                                                            v1_1 = v2_1;
                                                                            v20_1 = v14_0;
                                                                            v6_0 = v7_0;
                                                                        }
                                                                        if ((v8_0 < v12_1.i) && ((!com.yunke.helper.script.Script.a.h()) && (!v12_1.s))) {
                                                                            if (!v12_1.z0(v13_0)) {
                                                                                int v14_7 = v12_1.n0(v11_13, v0_2, v13_0);
                                                                                v7_0.a = v12_1;
                                                                                v7_0.b = v3_19;
                                                                                v7_0.c = v11_13;
                                                                                v7_0.d = v0_2;
                                                                                v7_0.e = v9_0;
                                                                                v7_0.f = v1_2;
                                                                                v7_0.g = v15_0;
                                                                                v7_0.h = v10_19;
                                                                                v7_0.i = v13_0;
                                                                                v7_0.j = v14_7;
                                                                                v7_0.k = v8_0;
                                                                                v7_0.l = v6_0;
                                                                                v7_0.m = v5_12;
                                                                                v7_0.n = v4_16;
                                                                                int v21_8 = v1_2;
                                                                                v7_0.q = 7;
                                                                                Throwable v1_18 = v12_1.y0(v14_7, v7_0);
                                                                                if (v1_18 != v2_1) {
                                                                                    v1_5 = v0_2;
                                                                                    v0_5 = v1_18;
                                                                                    v9_14 = v8_0;
                                                                                    v8_11 = v14_7;
                                                                                    v14_0 = v12_1;
                                                                                    v12_1 = v10_19;
                                                                                    v10_17 = v9_0;
                                                                                    v24_0 = v2_1;
                                                                                    v2_1 = v15_0;
                                                                                    v15_9 = v21_8;
                                                                                    try {
                                                                                        while (((Boolean) v0_5).booleanValue()) {
                                                                                            Object v0_79 = v13_0.f();
                                                                                            String v8_24 = new StringBuilder();
                                                                                            v8_24.append("评论已回复过，跳过：");
                                                                                            v8_24.append(v0_79);
                                                                                            v14_0.x(v8_24.toString());
                                                                                            v0_2 = v1_5;
                                                                                            v8_0 = v9_14;
                                                                                            v9_0 = v10_17;
                                                                                            v12_1 = v14_0;
                                                                                            v1_2 = v15_9;
                                                                                            v14_0 = v20_1;
                                                                                            v10_0 = v22;
                                                                                            v13_0 = v23;
                                                                                            v15_0 = v2_1;
                                                                                            v2_1 = v24_0;
                                                                                        }
                                                                                    } catch (Object v0_4) {
                                                                                        v1_1 = v24_0;
                                                                                        v6_0 = v7_0;
                                                                                        v9_0 = v14_0;
                                                                                    } catch (Object v0_3) {
                                                                                        v1_1 = v24_0;
                                                                                    }
                                                                                    Object v0_69 = v13_0.e();
                                                                                    v7_0.a = v14_0;
                                                                                    v7_0.b = v3_19;
                                                                                    v7_0.c = v11_13;
                                                                                    v7_0.d = v1_5;
                                                                                    v7_0.e = v10_17;
                                                                                    v7_0.f = v15_9;
                                                                                    v7_0.g = v2_1;
                                                                                    v7_0.h = v12_1;
                                                                                    v7_0.i = v13_0;
                                                                                    v7_0.j = v8_11;
                                                                                    v7_0.k = v9_14;
                                                                                    v7_0.l = v6_0;
                                                                                    v7_0.m = v5_12;
                                                                                    v7_0.n = v4_16;
                                                                                    int v21_9 = v2_1;
                                                                                    v7_0.q = 8;
                                                                                    v0_5 = v14_0.s0(v1_5, v0_69, v7_0);
                                                                                    v2_1 = v24_0;
                                                                                    if (v0_5 != v2_1) {
                                                                                        v10_16 = v8_11;
                                                                                        v8_0 = v9_14;
                                                                                        v9_0 = v10_17;
                                                                                        int v24_4 = v12_1;
                                                                                        v12_1 = v11_13;
                                                                                        v11_10 = v24_4;
                                                                                        v24_0 = v2_1;
                                                                                        v2_1 = v21_9;
                                                                                        Object v0_70 = ((String) v0_5);
                                                                                        int v21_10 = v11_10;
                                                                                        if (v14_0.s) {
                                                                                            v1_1 = v24_0;
                                                                                            v11_0 = v3_19;
                                                                                            v3_0 = v4_16;
                                                                                            v4_0 = v5_12;
                                                                                            v5_0 = v6_0;
                                                                                            v6_0 = v7_0;
                                                                                            v7_0 = v8_0;
                                                                                            v8_2 = v9_0;
                                                                                            v9_0 = v14_0;
                                                                                            v0_2 = v1_5;
                                                                                            v21_0 = v15_9;
                                                                                            v15_1 = v12_1;
                                                                                            if (v7_0 >= v9_0.i) {
                                                                                            } else {
                                                                                                if (!v21_0.isEmpty()) {
                                                                                                    v2_1 = v1_1;
                                                                                                    v5_0 = 0;
                                                                                                    v14_0 = v20_1;
                                                                                                    v10_0 = v22;
                                                                                                    v13_0 = v23;
                                                                                                } else {
                                                                                                    if ((!v9_0.j) || (v4_0 >= 10)) {
                                                                                                        String v5_1 = (v5_0 + 1);
                                                                                                        v12_1 = 2;
                                                                                                        if (v5_1 < 2) {
                                                                                                            v6_0.a = v9_0;
                                                                                                            v6_0.b = v11_0;
                                                                                                            v6_0.c = v15_1;
                                                                                                            v6_0.d = v0_2;
                                                                                                            v6_0.e = v8_2;
                                                                                                            v6_0.f = 0;
                                                                                                            v6_0.g = 0;
                                                                                                            v6_0.h = 0;
                                                                                                            v6_0.i = 0;
                                                                                                            v6_0.j = 0;
                                                                                                            v6_0.k = v7_0;
                                                                                                            v6_0.l = v5_1;
                                                                                                            v6_0.m = v4_0;
                                                                                                            v6_0.n = v3_0;
                                                                                                            v6_0.q = 12;
                                                                                                            if (v9_0.L0(v6_0) != v1_1) {
                                                                                                                v15_2 = v0_2;
                                                                                                                v0_8 = v11_0;
                                                                                                                v11_3 = v15_1;
                                                                                                                v5_2 = v4_0;
                                                                                                                v4_1 = v5_1;
                                                                                                                v6_0.a = v9_0;
                                                                                                                v6_0.b = v0_8;
                                                                                                                v6_0.c = v11_3;
                                                                                                                v6_0.d = v15_2;
                                                                                                                v6_0.e = v8_2;
                                                                                                                v6_0.k = v7_0;
                                                                                                                v6_0.l = v4_1;
                                                                                                                v6_0.m = v5_2;
                                                                                                                v6_0.n = v3_0;
                                                                                                                v6_0.q = 13;
                                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_1) {
                                                                                                                    v11_0 = v0_8;
                                                                                                                    v0_2 = v15_2;
                                                                                                                    v15_1 = v11_3;
                                                                                                                    v5_0 = v4_1;
                                                                                                                    v4_0 = v5_2;
                                                                                                                    v2_1 = v1_1;
                                                                                                                } else {
                                                                                                                    return v1_1;
                                                                                                                }
                                                                                                            } else {
                                                                                                                return v1_1;
                                                                                                            }
                                                                                                        } else {
                                                                                                            v9_0.x("评论已浏览到底（无新增评论）");
                                                                                                        }
                                                                                                    } else {
                                                                                                        v6_0.a = v9_0;
                                                                                                        v6_0.b = v11_0;
                                                                                                        v6_0.c = v15_1;
                                                                                                        v6_0.d = v0_2;
                                                                                                        v6_0.e = v8_2;
                                                                                                        v6_0.f = 0;
                                                                                                        v6_0.g = 0;
                                                                                                        v6_0.h = 0;
                                                                                                        v6_0.i = 0;
                                                                                                        v6_0.j = 0;
                                                                                                        v6_0.k = v7_0;
                                                                                                        v6_0.l = v5_0;
                                                                                                        v6_0.m = v4_0;
                                                                                                        v6_0.n = v3_0;
                                                                                                        v6_0.q = 11;
                                                                                                        Throwable v10_5 = v9_0.O0(v6_0);
                                                                                                        if (v10_5 != v1_1) {
                                                                                                            v9_2 = v0_2;
                                                                                                            v0_5 = v10_5;
                                                                                                            v10_6 = v15_1;
                                                                                                            v15_2 = v9_0;
                                                                                                            try {
                                                                                                                if (!((Boolean) v0_5).booleanValue()) {
                                                                                                                    v0_2 = v9_2;
                                                                                                                    v9_0 = v15_2;
                                                                                                                    v15_1 = v10_6;
                                                                                                                } else {
                                                                                                                    v4_0++;
                                                                                                                    v2_1 = v1_1;
                                                                                                                    v0_2 = v9_2;
                                                                                                                    v9_0 = v15_2;
                                                                                                                    v14_0 = v20_1;
                                                                                                                    v13_0 = v23;
                                                                                                                    v15_1 = v10_6;
                                                                                                                    v10_0 = v22;
                                                                                                                }
                                                                                                            } catch (Object v0_4) {
                                                                                                                v9_0 = v15_2;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v1_1;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            try {
                                                                                                if (v0_70.length() != 0) {
                                                                                                    v7_0.a = v14_0;
                                                                                                    v7_0.b = v3_19;
                                                                                                    v7_0.c = v12_1;
                                                                                                    v7_0.d = v1_5;
                                                                                                    v7_0.e = v9_0;
                                                                                                    v7_0.f = v15_9;
                                                                                                    v7_0.g = v2_1;
                                                                                                    v7_0.h = v13_0;
                                                                                                    v7_0.i = v10_16;
                                                                                                    v7_0.j = v0_70;
                                                                                                    v7_0.k = v8_0;
                                                                                                    v7_0.l = v6_0;
                                                                                                    v7_0.m = v5_12;
                                                                                                    v7_0.n = v4_16;
                                                                                                    v7_0.q = 9;
                                                                                                    int v11_26 = v14_0.N0(v21_10, v0_70, v7_0);
                                                                                                    v1_1 = v24_0;
                                                                                                    if (v11_26 != v1_1) {
                                                                                                        int v26_5 = v7_0;
                                                                                                        v7_0 = v0_70;
                                                                                                        v0_5 = v11_26;
                                                                                                        v11_8 = v6_0;
                                                                                                        v6_0 = v2_1;
                                                                                                        v2_1 = v14_0;
                                                                                                        v14_0 = v10_16;
                                                                                                        v10_15 = v5_12;
                                                                                                        v5_10 = v1_5;
                                                                                                        v21_3 = v13_0;
                                                                                                        v13_0 = v26_5;
                                                                                                        v4_14 = v3_19;
                                                                                                        v3_19 = v9_0;
                                                                                                        v9_9 = v4_16;
                                                                                                        try {
                                                                                                            if (!((Boolean) v0_5).booleanValue()) {
                                                                                                                v4_16 = v9_9;
                                                                                                                v1_2 = v15_9;
                                                                                                                v15_0 = v6_0;
                                                                                                                v6_0 = v11_8;
                                                                                                                v11_13 = v12_1;
                                                                                                                v12_1 = v2_1;
                                                                                                                v2_1 = v1_1;
                                                                                                                v9_0 = v3_19;
                                                                                                                v0_2 = v5_10;
                                                                                                                v5_12 = v10_15;
                                                                                                                v7_0 = v13_0;
                                                                                                                v14_0 = v20_1;
                                                                                                                v3_19 = v4_14;
                                                                                                                v10_0 = v22;
                                                                                                                v13_0 = v23;
                                                                                                            } else {
                                                                                                                v0_42 = (v8_0 + 1);
                                                                                                                String v8_21 = v7_0;
                                                                                                                int v24_6 = v2_1;
                                                                                                                int v28_7 = v12_1;
                                                                                                                v12_1 = v3_19;
                                                                                                                try {
                                                                                                                    v7_0 = v8_21;
                                                                                                                    String v8_22 = v4_14;
                                                                                                                    v2_1.p.add(new com.yunke.helper.newScript.dy.TiktokReplyCommentRecord(v4_14, v5_10, v21_3.f(), v21_3.e(), v8_21));
                                                                                                                    String v4_36 = v28_7;
                                                                                                                    long v6_8 = v21_3;
                                                                                                                } catch (Object v0_4) {
                                                                                                                    v2_1 = v24_6;
                                                                                                                }
                                                                                                                v2_1 = v24_6.J0(v14_0, v4_36, v5_10, v6_8, v7_0);
                                                                                                                com.yunke.helper.newScript.dy.TiktokCommentInfo v3_78 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                                                int v14_8 = v6_8.f();
                                                                                                                int v28_8 = v6_8;
                                                                                                                long v6_9 = v2_1.i;
                                                                                                                int v24_7 = v1_1;
                                                                                                                try {
                                                                                                                    Throwable v1_21 = new StringBuilder();
                                                                                                                    int v21_14 = v9_9;
                                                                                                                    v1_21.append("已回复 ");
                                                                                                                    v1_21.append(v14_8);
                                                                                                                    v1_21.append(" 的评论（");
                                                                                                                    v1_21.append(v0_42);
                                                                                                                    v1_21.append("/");
                                                                                                                    v1_21.append(v6_9);
                                                                                                                    v1_21.append("）");
                                                                                                                    v3_78.f(v1_21.toString());
                                                                                                                    Throwable v1_23 = v28_8.f();
                                                                                                                    com.yunke.helper.newScript.dy.TiktokCommentInfo v3_79 = v28_8.e();
                                                                                                                    long v6_12 = new StringBuilder();
                                                                                                                    v6_12.append("★ 回复成功：");
                                                                                                                    v6_12.append(v1_23);
                                                                                                                    v6_12.append(" - ");
                                                                                                                    v6_12.append(v3_79);
                                                                                                                    v6_12.append(" → ");
                                                                                                                    v6_12.append(v7_0);
                                                                                                                    v2_1.x(v6_12.toString());
                                                                                                                    v13_0.a = v2_1;
                                                                                                                    v13_0.b = v8_22;
                                                                                                                    v13_0.c = v4_36;
                                                                                                                    v13_0.d = v5_10;
                                                                                                                    v13_0.e = v12_1;
                                                                                                                    v13_0.f = v15_9;
                                                                                                                    v13_0.g = 0;
                                                                                                                    v13_0.h = 0;
                                                                                                                    v13_0.i = 0;
                                                                                                                    v13_0.j = 0;
                                                                                                                    v13_0.k = v0_42;
                                                                                                                    v13_0.l = v11_8;
                                                                                                                    v13_0.m = v10_15;
                                                                                                                    v1_3 = v21_14;
                                                                                                                    v13_0.n = v1_3;
                                                                                                                    v13_0.q = 10;
                                                                                                                    v9_6 = v24_7;
                                                                                                                } catch (Object v0_4) {
                                                                                                                    v1_1 = v24_7;
                                                                                                                } catch (Object v0_3) {
                                                                                                                    v1_1 = v24_7;
                                                                                                                    v6_0 = v13_0;
                                                                                                                }
                                                                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v13_0) != v9_6) {
                                                                                                                    v11_5 = v5_10;
                                                                                                                    v5_0 = v11_8;
                                                                                                                    v15_7 = v8_22;
                                                                                                                    v8_4 = v15_9;
                                                                                                                    v3_19 = v2_1;
                                                                                                                    v2_1 = v4_36;
                                                                                                                    v4_0 = v10_15;
                                                                                                                    v3_0 = v1_3;
                                                                                                                    v1_1 = v9_6;
                                                                                                                    v9_0 = v3_19;
                                                                                                                    v21_0 = v8_4;
                                                                                                                    v8_2 = v12_1;
                                                                                                                    v6_0 = v13_0;
                                                                                                                    v7_0 = v0_42;
                                                                                                                    v0_2 = v11_5;
                                                                                                                    v11_0 = v15_7;
                                                                                                                    v15_1 = v2_1;
                                                                                                                } else {
                                                                                                                    v1_1 = v9_6;
                                                                                                                    return v1_1;
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Object v0_4) {
                                                                                                        } catch (Object v0_3) {
                                                                                                        }
                                                                                                        v6_0 = v13_0;
                                                                                                        v3_2 = v23;
                                                                                                        v9_0 = v2_1;
                                                                                                        v2_1 = v20_1;
                                                                                                    } else {
                                                                                                        return v1_1;
                                                                                                    }
                                                                                                } else {
                                                                                                    Object v0_77 = v13_0.f();
                                                                                                    Throwable v10_21 = new StringBuilder();
                                                                                                    v10_21.append("AI 回复为空，跳过：");
                                                                                                    v10_21.append(v0_77);
                                                                                                    v14_0.x(v10_21.toString());
                                                                                                    v0_2 = v1_5;
                                                                                                    v11_13 = v12_1;
                                                                                                }
                                                                                            } catch (Object v0_4) {
                                                                                                v6_0 = v7_0;
                                                                                                v1_1 = v24_0;
                                                                                            } catch (Object v0_3) {
                                                                                                v6_0 = v7_0;
                                                                                                v1_1 = v24_0;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        v1_1 = v2_1;
                                                                                        return v1_1;
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                Throwable v10_1 = v13_0.e();
                                                                                StringBuilder v13_2 = new StringBuilder();
                                                                                v13_2.append("跳过自己发送的评论：");
                                                                                v13_2.append(v10_1);
                                                                                v12_1.x(v13_2.toString());
                                                                                v14_0 = v20_1;
                                                                            }
                                                                        } else {
                                                                            v21_0 = v1_2;
                                                                            v1_1 = v2_1;
                                                                        }
                                                                    }
                                                                } catch (Object v0_4) {
                                                                    v1_1 = v2_1;
                                                                    v23 = v13_0;
                                                                } catch (Object v0_3) {
                                                                    v1_1 = v2_1;
                                                                    v23 = v13_0;
                                                                }
                                                                v15_1 = v11_13;
                                                                v11_0 = v3_19;
                                                                v3_0 = v4_16;
                                                                v4_0 = v5_12;
                                                                v5_0 = v6_0;
                                                                v6_0 = v7_0;
                                                                v7_0 = v8_0;
                                                                v8_2 = v9_0;
                                                                v9_0 = v12_1;
                                                            } else {
                                                                v9_0.x("未找到评论列表，结束本视频评论");
                                                            }
                                                        } else {
                                                            v9_0.x("未找到评论列表，按返回收起键盘面板后重试");
                                                            com.yunke.rpa.api.By.a.f();
                                                            v6_0.a = v9_0;
                                                            v6_0.b = v12_1;
                                                            v6_0.c = v11_13;
                                                            v6_0.d = v1_6;
                                                            v6_0.e = v8_2;
                                                            v6_0.k = v7_0;
                                                            v6_0.l = v5_0;
                                                            v6_0.m = v4_20;
                                                            v6_0.q = 5;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_1) {
                                                                v4_19 = v4_20;
                                                                Object v0_62 = com.yunke.rpa.api.By.a.q(v10_0).w0(1);
                                                                v6_0.a = v9_0;
                                                                v6_0.b = v12_1;
                                                                v6_0.c = v11_13;
                                                                v6_0.d = v1_6;
                                                                v6_0.e = v8_2;
                                                                v6_0.k = v7_0;
                                                                v6_0.l = v5_0;
                                                                v6_0.m = v4_19;
                                                                v6_0.n = 1;
                                                                v6_0.q = 6;
                                                                int v15_20 = v4_19;
                                                                v0_5 = v0_62.l0(1500, v6_0);
                                                                if (v0_5 != v2_1) {
                                                                    v4_5 = v15_20;
                                                                    v3_6 = 1;
                                                                    v0_55 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    v6_0.a = v12_15;
                                    v6_0.b = v0_43;
                                    v6_0.c = v9_21;
                                    v6_0.d = v11_19;
                                    v6_0.q = 2;
                                    v11_18 = 1500;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_65, 0, 0, v6_0, 3, 0) != v2_1) {
                                        v5_16 = v0_43;
                                        v4_22 = v9_21;
                                        v3_58 = v11_19;
                                        v7_11 = v12_15;
                                    } else {
                                    }
                                }
                            } else {
                                Object v0_35 = new StringBuilder();
                                v0_35.append("视频无评论，跳过：");
                                v0_35.append(v11_19);
                                v12_15.x(v0_35.toString());
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                case 1:
                    com.yunke.helper.newScript.dy.TiktokCommentInfo v3_61 = ((String) v6_0.d);
                    String v4_25 = ((String) v6_0.c);
                    String v5_19 = ((String) v6_0.b);
                    java.util.Iterator v7_14 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v11_19 = v3_61;
                    v9_21 = v4_25;
                    v12_15 = v7_14;
                    v3_62 = v0_5;
                    v0_43 = v5_19;
                    break;
                case 2:
                    v3_58 = ((String) v6_0.d);
                    v4_22 = ((String) v6_0.c);
                    v5_16 = ((String) v6_0.b);
                    v7_11 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v11_18 = 1500;
                    break;
                case 3:
                    v3_58 = ((String) v6_0.d);
                    v4_22 = ((String) v6_0.c);
                    v5_16 = ((String) v6_0.b);
                    v7_11 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    break;
                case 4:
                    v3_6 = v6_0.n;
                    v4_20 = v6_0.m;
                    v5_0 = v6_0.l;
                    v7_0 = v6_0.k;
                    v8_2 = ((java.util.HashSet) v6_0.e);
                    int v9_20 = ((String) v6_0.d);
                    v11_13 = ((String) v6_0.c);
                    v12_1 = ((String) v6_0.b);
                    v15_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_6 = v9_20;
                    v9_0 = v15_2;
                    break;
                case 5:
                    com.yunke.helper.newScript.dy.TiktokCommentInfo v3_56 = v6_0.m;
                    String v4_18 = v6_0.l;
                    String v5_14 = v6_0.k;
                    java.util.Iterator v7_9 = ((java.util.HashSet) v6_0.e);
                    String v8_14 = ((String) v6_0.d);
                    int v9_18 = ((String) v6_0.c);
                    int v11_16 = ((String) v6_0.b);
                    String v12_13 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_5);
                        v11_13 = v9_18;
                        v9_0 = v12_13;
                        v12_1 = v11_16;
                        v1_6 = v8_14;
                        v8_2 = v7_9;
                        v7_0 = v5_14;
                        v5_0 = v4_18;
                        v4_19 = v3_56;
                    } catch (Object v0_4) {
                        v1_1 = v2_1;
                        v9_0 = v12_1;
                    }
                    break;
                case 6:
                    v3_6 = v6_0.n;
                    v4_5 = v6_0.m;
                    v5_0 = v6_0.l;
                    v7_0 = v6_0.k;
                    v8_2 = ((java.util.HashSet) v6_0.e);
                    int v9_16 = ((String) v6_0.d);
                    v11_13 = ((String) v6_0.c);
                    v12_1 = ((String) v6_0.b);
                    v15_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_6 = v9_16;
                    v9_0 = v15_2;
                    break;
                case 7:
                    String v4_17 = v6_0.m;
                    String v5_13 = v6_0.l;
                    java.util.Iterator v7_7 = v6_0.k;
                    v8_11 = ((String) v6_0.j);
                    int v9_13 = ((com.yunke.helper.newScript.dy.TiktokCommentInfo) v6_0.i);
                    int v11_12 = ((com.yunke.rpa.uni.UiObject) v6_0.h);
                    String v12_10 = ((java.util.Iterator) v6_0.g);
                    v15_9 = ((java.util.List) v6_0.f);
                    String v20_4 = v6_0.n;
                    int v28_4 = ((java.util.HashSet) v6_0.e);
                    com.yunke.helper.newScript.dy.TiktokCommentInfo v29_4 = ((String) v6_0.d);
                    String v30_4 = ((String) v6_0.c);
                    int v21_5 = ((String) v6_0.b);
                    com.yunke.helper.newScript.dy.TiktokCommentInfo v3_54 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_5 = v29_4;
                    v24_0 = v2_1;
                    v22 = "androidx.recyclerview.widget.RecyclerView";
                    v2_1 = v12_10;
                    v23 = "关闭";
                    v10_17 = v28_4;
                    v13_0 = v9_13;
                    v12_1 = v11_12;
                    v11_13 = v30_4;
                    v9_14 = v7_7;
                    v7_0 = v6_0;
                    v6_0 = v5_13;
                    v5_12 = v4_17;
                    v4_16 = v20_4;
                    v20_1 = "android.widget.ImageView";
                    v14_0 = v3_54;
                    v3_19 = v21_5;
                    break;
                case 8:
                    String v4_15 = v6_0.m;
                    String v5_11 = v6_0.l;
                    java.util.Iterator v7_6 = v6_0.k;
                    String v8_9 = ((String) v6_0.j);
                    int v9_11 = ((com.yunke.helper.newScript.dy.TiktokCommentInfo) v6_0.i);
                    v11_10 = ((com.yunke.rpa.uni.UiObject) v6_0.h);
                    String v12_8 = ((java.util.Iterator) v6_0.g);
                    v15_9 = ((java.util.List) v6_0.f);
                    String v20_3 = v6_0.n;
                    int v28_3 = ((java.util.HashSet) v6_0.e);
                    com.yunke.helper.newScript.dy.TiktokCommentInfo v29_3 = ((String) v6_0.d);
                    String v30_3 = ((String) v6_0.c);
                    int v21_4 = ((String) v6_0.b);
                    com.yunke.helper.newScript.dy.TiktokCommentInfo v3_42 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_5 = v29_3;
                    v24_0 = v2_1;
                    v22 = "androidx.recyclerview.widget.RecyclerView";
                    v2_1 = v12_8;
                    v23 = "关闭";
                    v12_1 = v30_3;
                    v10_16 = v8_9;
                    v13_0 = v9_11;
                    v9_0 = v28_3;
                    v8_0 = v7_6;
                    v7_0 = v6_0;
                    v6_0 = v5_11;
                    v5_12 = v4_15;
                    v4_16 = v20_3;
                    v20_1 = "android.widget.ImageView";
                    v14_0 = v3_42;
                    v3_19 = v21_4;
                    break;
                case 9:
                    String v4_13 = v6_0.m;
                    String v5_9 = v6_0.l;
                    java.util.Iterator v7_5 = v6_0.k;
                    String v8_7 = ((String) v6_0.j);
                    int v9_8 = ((String) v6_0.i);
                    int v11_7 = ((com.yunke.helper.newScript.dy.TiktokCommentInfo) v6_0.h);
                    String v12_6 = ((java.util.Iterator) v6_0.g);
                    v15_9 = ((java.util.List) v6_0.f);
                    int v28_2 = v6_0.n;
                    com.yunke.helper.newScript.dy.TiktokCommentInfo v29_2 = ((java.util.HashSet) v6_0.e);
                    String v30_2 = ((String) v6_0.d);
                    String v20_2 = ((String) v6_0.c);
                    int v21_2 = ((String) v6_0.b);
                    com.yunke.helper.newScript.dy.TiktokCommentInfo v3_31 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v8_0 = v7_5;
                    v7_0 = v8_7;
                    v1_1 = v2_1;
                    v2_1 = v3_31;
                    v22 = "androidx.recyclerview.widget.RecyclerView";
                    v23 = "关闭";
                    v3_19 = v29_2;
                    v10_15 = v4_13;
                    v13_0 = v6_0;
                    v6_0 = v12_6;
                    v12_1 = v20_2;
                    v4_14 = v21_2;
                    v21_3 = v11_7;
                    v20_1 = "android.widget.ImageView";
                    v11_8 = v5_9;
                    v14_0 = v9_8;
                    v9_9 = v28_2;
                    v5_10 = v30_2;
                    break;
                case 10:
                    v4_0 = v6_0.m;
                    v5_0 = v6_0.l;
                    java.util.Iterator v7_1 = v6_0.k;
                    v8_4 = ((java.util.List) v6_0.f);
                    int v9_4 = ((java.util.HashSet) v6_0.e);
                    v11_5 = ((String) v6_0.d);
                    String v12_4 = ((String) v6_0.c);
                    v15_7 = ((String) v6_0.b);
                    int v28_1 = v6_0.n;
                    v3_19 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v9_6 = v2_1;
                    v2_1 = v12_4;
                    v12_1 = v9_4;
                    v1_3 = v28_1;
                    v0_42 = v7_1;
                    v22 = "androidx.recyclerview.widget.RecyclerView";
                    v23 = "关闭";
                    v20_1 = "android.widget.ImageView";
                    v13_0 = v6_0;
                    v6_0 = 2000;
                    break;
                case 11:
                    v3_0 = v6_0.n;
                    v4_0 = v6_0.m;
                    v5_0 = v6_0.l;
                    v7_0 = v6_0.k;
                    v8_2 = ((java.util.HashSet) v6_0.e);
                    v9_2 = ((String) v6_0.d);
                    int v11_2 = ((String) v6_0.c);
                    v12_1 = ((String) v6_0.b);
                    v15_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_1 = v2_1;
                    v22 = "androidx.recyclerview.widget.RecyclerView";
                    v10_6 = v11_2;
                    v11_0 = v12_1;
                    v23 = "关闭";
                    v20_1 = "android.widget.ImageView";
                    v2_1 = 10;
                    break;
                case 12:
                    v3_0 = v6_0.n;
                    String v4_34 = v6_0.m;
                    String v5_23 = v6_0.l;
                    v7_0 = v6_0.k;
                    v8_2 = ((java.util.HashSet) v6_0.e);
                    int v9_24 = ((String) v6_0.d);
                    v11_3 = ((String) v6_0.c);
                    String v12_25 = ((String) v6_0.b);
                    int v15_26 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v5_2 = v4_34;
                    v4_1 = v5_23;
                    v15_2 = v9_24;
                    v9_0 = v15_26;
                    v1_1 = v2_1;
                    v22 = "androidx.recyclerview.widget.RecyclerView";
                    v0_8 = v12_25;
                    v23 = "关闭";
                    v20_1 = "android.widget.ImageView";
                    v2_1 = 10;
                    long v17 = 2000;
                    break;
                case 13:
                    v3_0 = v6_0.n;
                    String v5_21 = v6_0.m;
                    String v4_32 = v6_0.l;
                    v7_0 = v6_0.k;
                    v8_2 = ((java.util.HashSet) v6_0.e);
                    int v15_17 = ((String) v6_0.d);
                    int v11_21 = ((String) v6_0.c);
                    String v12_23 = ((String) v6_0.b);
                    v9_0 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v5_0 = v4_32;
                    v4_0 = v5_21;
                    v1_1 = v2_1;
                    v22 = "androidx.recyclerview.widget.RecyclerView";
                    v23 = "关闭";
                    v20_1 = "android.widget.ImageView";
                    v0_2 = v15_17;
                    v2_1 = 10;
                    v15_1 = v11_21;
                    v11_0 = v12_23;
                    break;
                case 14:
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_1 = v2_1;
                    break;
                case 15:
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_1 = v2_1;
                    break;
                case 16:
                case 19:
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    break;
                case 17:
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_1 = v2_1;
                    break;
                case 18:
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_1 = v2_1;
                    break;
                case 20:
                    v3_12 = ((Throwable) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_1 = v2_1;
                    break;
                case 21:
                    v3_12 = ((Throwable) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v1_1 = v2_1;
                    break;
                case 22:
                    v2_11 = ((Throwable) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_4) {
            v1_1 = v2_1;
            v3_2 = "关闭";
            v2_1 = "android.widget.ImageView";
            v9_0 = v15_2;
        } catch (Object v0_3) {
        } catch (Object v0_4) {
            v1_1 = v2_1;
            v9_0 = v3_19;
        } catch (Object v0_4) {
        } catch (Object v0_3) {
        } catch (Object v0_4) {
            v6_0 = v7_0;
            v9_0 = v14_0;
            v2_1 = v20_1;
            v3_2 = v23;
            v1_1 = v24_0;
        } catch (Object v0_3) {
            v6_0 = v7_0;
            v2_1 = v20_1;
            v3_1 = v23;
            v1_1 = v24_0;
        } catch (Object v0_4) {
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void J0(String p10, String p11, String p12, com.yunke.helper.newScript.dy.TiktokCommentInfo p13, String p14)
    {
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$c0(p10, p11, p12, p13, p14, 0), 3, 0);
        return;
    }

    private final Object K0(String p21, kotlin.coroutines.Continuation p22)
    {
        StringBuilder v1_1;
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v2_0;
        if (!(p22 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d0)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d0(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d0) p22);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v2_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d0) p22).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d0) p22).i = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v11_0;
        kotlin.Unit v10_6;
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v11_1;
        int v4_0;
        int v8;
        kotlin.Unit v10_5;
        kotlin.Unit v0_11;
        int v9_1;
        long v12_0;
        int v22_1;
        int v9_2;
        kotlin.Unit v0_1 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v6_10 = 1;
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v9_2 = "";
                v11_1 = v2_0;
                v4_0 = 0;
                v8 = 0;
                v0_11 = p21;
                if (v4_0 >= v11_1.h) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    if ((!com.yunke.helper.script.Script.a.h()) && (!v11_1.s)) {
                        kotlin.Unit v10_3 = com.yunke.helper.newScript.nodes.TiktokNodes.a.h();
                        v1_1.a = v11_1;
                        v1_1.b = v0_11;
                        v1_1.c = v9_2;
                        v1_1.e = v8;
                        v1_1.f = v4_0;
                        v1_1.i = v6_10;
                        kotlin.Unit v10_4 = v10_3.b(v1_1);
                        if (v10_4 != v3_0) {
                            v10_5 = v0_11;
                            v0_1 = v10_4;
                            if (((Boolean) v0_1).booleanValue()) {
                                v1_1.a = v11_1;
                                v1_1.b = v10_5;
                                v1_1.c = v9_2;
                                v1_1.e = v8;
                                v1_1.f = v4_0;
                                v1_1.i = 2;
                                v0_1 = v11_1.G0(v1_1);
                                if (v0_1 != v3_0) {
                                    v12_0 = v11_1;
                                    v11_0 = v10_5;
                                    v10_6 = v9_2;
                                    v9_1 = ((String) v0_1);
                                    v1_1.a = v12_0;
                                    v1_1.b = v11_0;
                                    v1_1.c = v10_6;
                                    v1_1.d = v9_1;
                                    v1_1.e = v8;
                                    v1_1.f = v4_0;
                                    v1_1.i = 3;
                                    v0_1 = v12_0.F0(v1_1);
                                    if (v0_1 != v3_0) {
                                        kotlin.Unit v0_5 = ((String) v0_1);
                                        int v13_1 = new StringBuilder();
                                        v13_1.append(v9_1);
                                        v13_1.append("|");
                                        v13_1.append(v0_5);
                                        int v13_2 = v13_1.toString();
                                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v13_2, v10_6)) || (kotlin.jvm.internal.Intrinsics.areEqual(v13_2, "|"))) {
                                            v22_1 = v6_10;
                                        } else {
                                            v4_0++;
                                            int v14_2 = v12_0.h;
                                            int v15_2 = new StringBuilder();
                                            v15_2.append(v11_0);
                                            v22_1 = v6_10;
                                            v15_2.append(" 第 ");
                                            v15_2.append(v4_0);
                                            v15_2.append("/");
                                            v15_2.append(v14_2);
                                            v15_2.append(" 条视频：title=");
                                            v15_2.append(v9_1);
                                            v15_2.append(", desc=");
                                            v15_2.append(v0_5);
                                            v12_0.x(v15_2.toString());
                                        }
                                        if ((v9_1.length() <= 0) || ((v0_5.length() <= 0) || (!v12_0.A0(v0_5)))) {
                                            v9_2 = v13_2;
                                            v0_11 = v11_0;
                                            v11_1 = v12_0;
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_2, v10_6)) {
                                                v8 = 0;
                                            } else {
                                                v8++;
                                            }
                                            if (v8 < 3) {
                                                com.yunke.rpa.api.By.a.G0(540, 1800, 540, 400, 500);
                                                v1_1.a = v11_1;
                                                v1_1.b = v0_11;
                                                v1_1.c = v9_2;
                                                v1_1.d = 0;
                                                v1_1.e = v8;
                                                v1_1.f = v4_0;
                                                v1_1.i = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                    v6_10 = v22_1;
                                                } else {
                                                }
                                            } else {
                                                StringBuilder v1_3 = new StringBuilder();
                                                v1_3.append(v0_11);
                                                v1_3.append(" 的视频已浏览到底，无更多");
                                                v11_1.x(v1_3.toString());
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                            Object v6_9 = new StringBuilder();
                                            v6_9.append("★ 命中匹配：");
                                            v6_9.append(v11_0);
                                            v6_9.append(" - [");
                                            v6_9.append(v9_1);
                                            v6_9.append("] ");
                                            v6_9.append(v0_5);
                                            v12_0.x(v6_9.toString());
                                            Object v6_13 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                            int v14_7 = new StringBuilder();
                                            v14_7.append("匹配到视频：");
                                            v14_7.append(v0_5);
                                            v14_7.append("（");
                                            v14_7.append(v11_0);
                                            v14_7.append("）");
                                            v6_13.f(v14_7.toString());
                                            Object v6_15 = kotlin.text.StringsKt.removePrefix(v9_1, "@");
                                            v1_1.a = v12_0;
                                            v1_1.b = v11_0;
                                            v1_1.c = v10_6;
                                            v1_1.d = v13_2;
                                            v1_1.e = v8;
                                            v1_1.f = v4_0;
                                            v1_1.i = 4;
                                            if (v12_0.I0(v11_0, v6_15, v0_5, v1_1) != v3_0) {
                                                v9_2 = v13_2;
                                                kotlin.Unit v0_8 = com.yunke.helper.newScript.nodes.TiktokNodes.a.h();
                                                v1_1.a = v12_0;
                                                v1_1.b = v11_0;
                                                v1_1.c = v10_6;
                                                v1_1.d = v9_2;
                                                v1_1.e = v8;
                                                v1_1.f = v4_0;
                                                v1_1.i = 5;
                                                v0_1 = v0_8.b(v1_1);
                                                if (v0_1 != v3_0) {
                                                    if (((Boolean) v0_1).booleanValue()) {
                                                    } else {
                                                        kotlin.Unit v0_16 = new StringBuilder();
                                                        v0_16.append("回复评论后已离开视频播放页，结束 ");
                                                        v0_16.append(v11_0);
                                                        v12_0.x(v0_16.toString());
                                                        return kotlin.Unit.INSTANCE;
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
                                kotlin.Unit v0_20 = new StringBuilder();
                                v0_20.append("已离开视频播放页，结束 ");
                                v0_20.append(v10_5);
                                v0_20.append(" 的视频处理");
                                v11_1.x(v0_20.toString());
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            case 1:
                v4_0 = v1_1.f;
                v8 = v1_1.e;
                v9_2 = ((String) v1_1.c);
                v10_5 = ((String) v1_1.b);
                v11_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_0 = v1_1.f;
                v8 = v1_1.e;
                v9_2 = ((String) v1_1.c);
                v10_5 = ((String) v1_1.b);
                v11_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_0 = v1_1.f;
                v8 = v1_1.e;
                v9_1 = ((String) v1_1.d);
                v10_6 = ((String) v1_1.c);
                v11_0 = ((String) v1_1.b);
                v12_0 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_0 = v1_1.f;
                v8 = v1_1.e;
                v9_2 = ((String) v1_1.d);
                v10_6 = ((String) v1_1.c);
                v11_0 = ((String) v1_1.b);
                v12_0 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v22_1 = 1;
                break;
            case 5:
                v4_0 = v1_1.f;
                v8 = v1_1.e;
                v9_2 = ((String) v1_1.d);
                v10_6 = ((String) v1_1.c);
                v11_0 = ((String) v1_1.b);
                v12_0 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v22_1 = 1;
                break;
            case 6:
                v4_0 = v1_1.f;
                v8 = v1_1.e;
                v9_2 = ((String) v1_1.c);
                kotlin.Unit v10_8 = ((String) v1_1.b);
                v11_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v22_1 = 1;
                v0_11 = v10_8;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    private final Object L0(kotlin.coroutines.Continuation p13)
    {
        int v0_2;
        if (!(p13 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$e0)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$e0(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$e0) p13);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_3 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$e0) p13).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$e0) p13).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_2;
        Boolean v13_1 = v0_2.b;
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        int v3_0 = 0;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v13_1);
                try {
                    Boolean v13_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v0_2.a = this;
                    v0_2.d = 1;
                    v13_1 = v13_4.l0(1000, v0_2);
                } catch (int v0_3) {
                    Boolean v13_5 = v0_3;
                    v1_2 = this;
                    Boolean v13_10 = v13_5.getMessage();
                    int v0_9 = new StringBuilder();
                    v0_9.append("滚动评论列表异常：");
                    v0_9.append(v13_10);
                    v1_2.x(v0_9.toString());
                }
                if (v13_1 != v1_1) {
                    v1_2 = this;
                    Boolean v13_8 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if ((v13_8 == null) || (!com.yunke.rpa.uni.UiObject.E0(v13_8, 0, 0, 2, 0))) {
                        com.yunke.rpa.api.By.a.G0(540, 1900, 540, 700, 500);
                    } else {
                    }
                    v3_0 = 1;
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                }
            }
        } catch (int v0_7) {
            v13_5 = v0_7;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    private final boolean M0()
    {
        int v0_0 = this.u0();
        if (v0_0 != 0) {
            try {
                if (!com.yunke.rpa.uni.UiObject.E0(v0_0, 0, 0, 2, 0)) {
                    com.yunke.rpa.api.By.a.G0(540, 1600, 540, 500, 500);
                } else {
                }
            } catch (int v0_1) {
                int v0_2 = v0_1.getMessage();
                com.yunke.rpa.api.By v2_1 = new StringBuilder();
                v2_1.append("滚动关注列表异常：");
                v2_1.append(v0_2);
                this.x(v2_1.toString());
                return 0;
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final Object N0(com.yunke.rpa.uni.UiObject p21, String p22, kotlin.coroutines.Continuation p23)
    {
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v2_1;
        if (!(p23 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$f0)) {
            v2_1 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$f0(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$f0) p23);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_44 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$f0) p23).f;
            if ((v3_44 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$f0) p23).f = (v3_44 - -2147483648);
            }
        }
        int v6_1 = v2_1;
        try {
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_35;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_1;
            int v4_6;
            int v7_0;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v12_1;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_21;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_4;
            int v0_13;
            int v6_10;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_27;
            int v8_0;
            int v11_2;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_29;
            long v9_0;
            int v5_3;
            int v0_1;
            int v6_15;
            int v4_0;
            int v6_0;
            int v4_2;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_16;
            int v0_4;
            int v0_3 = v6_1.d;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v6_1.f) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    try {
                        int v0_5 = p21.l();
                        int v4_4 = (v0_5.right - 5);
                        int v5_0 = v0_5.top;
                        int v5_1 = (v5_0 + ((v0_5.bottom - v5_0) / 2));
                        v6_1.a = this;
                        v0_4 = p22;
                        v6_1.b = p22;
                        v6_1.f = 1;
                        v8_0 = v6_1;
                        p21 = 0;
                        try {
                            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_4, v5_1, 0, 0, v8_0, 8, 0) != v2_3) {
                                v4_2 = this;
                                try {
                                    v8_0.a = v4_2;
                                    v8_0.b = v0_4;
                                    v8_0.f = 2;
                                } catch (int v0_2) {
                                    v11_2 = p21;
                                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v2_2 = v4_2;
                                    int v0_25 = v0_2.getMessage();
                                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_41 = new StringBuilder();
                                    v3_41.append("发送评论回复异常：");
                                    v3_41.append(v0_25);
                                    v2_2.x(v3_41.toString());
                                    int v4_11 = v11_2;
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_11);
                                }
                                if (kotlinx.coroutines.DelayKt.delay(2000, v8_0) != v2_3) {
                                    v3_4 = v0_4;
                                    v12_1 = v4_2;
                                    int v0_12 = com.yunke.rpa.api.By.a.q("android.widget.EditText").r0("回复").w0(1);
                                    v8_0.a = v12_1;
                                    v8_0.b = v3_4;
                                    v8_0.f = 3;
                                    v4_0 = 1500;
                                    v0_3 = v0_12.l0(1500, v8_0);
                                    if (v0_3 != v2_3) {
                                        v0_13 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                        if (v0_13 != 0) {
                                            v9_0 = 1000;
                                            if (v0_13 != 0) {
                                                v11_2 = p21;
                                                v0_13.K0(v3_4, p21);
                                                v8_0.a = v12_1;
                                                v0_1 = 0;
                                                v8_0.b = 0;
                                                v8_0.f = 5;
                                                if (kotlinx.coroutines.DelayKt.delay(v9_0, v8_0) != v2_3) {
                                                    v3_16 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                    int v6_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").w0(1);
                                                    v8_0.a = v12_1;
                                                    v8_0.b = v3_16;
                                                    v8_0.c = v3_16;
                                                    v8_0.f = 6;
                                                    v6_0 = v6_7.l0(v4_0, v8_0);
                                                    if (v6_0 != v2_3) {
                                                        v7_0 = v3_16;
                                                        v3_16.element = v6_0;
                                                        if (v7_0.element != null) {
                                                            if (v7_0.element != null) {
                                                                v3_29 = v7_0;
                                                                if (v3_29.element != null) {
                                                                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_37 = ((com.yunke.rpa.uni.UiObject) v3_29.element);
                                                                    if (v3_37 != null) {
                                                                        if ((!v3_37.isClickable()) || (!v3_37.isEnabled())) {
                                                                            v8_0.a = v12_1;
                                                                            v8_0.b = v0_1;
                                                                            v8_0.c = v0_1;
                                                                            v8_0.f = 11;
                                                                            int v6_21 = v8_0;
                                                                            v8_0 = v6_21;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_37, 0, 0, v6_21, 3, 0) != v2_3) {
                                                                                v3_1 = v12_1;
                                                                                v12_1 = v3_1;
                                                                                v8_0.a = v12_1;
                                                                                v8_0.b = v0_1;
                                                                                v8_0.c = v0_1;
                                                                                v8_0.f = 12;
                                                                                if (kotlinx.coroutines.DelayKt.delay(v9_0, v8_0) != v2_3) {
                                                                                    v4_11 = 1;
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_11);
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            v3_37.s();
                                                                        }
                                                                    } else {
                                                                        v12_1.x("未找到发送/回复按钮");
                                                                        com.yunke.rpa.api.By.a.f();
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                                                    }
                                                                } else {
                                                                    int v6_20 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("回复").w0(1);
                                                                    v8_0.a = v12_1;
                                                                    v8_0.b = v3_29;
                                                                    v8_0.c = v3_29;
                                                                    v8_0.f = 10;
                                                                    v4_6 = v6_20.l0(v4_0, v8_0);
                                                                    if (v4_6 != v2_3) {
                                                                        v5_3 = v3_29;
                                                                        v3_29.element = v4_6;
                                                                        v3_29 = v5_3;
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_26 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("插入图片").w0(1);
                                                                v8_0.a = v12_1;
                                                                v8_0.b = v7_0;
                                                                v8_0.c = v0_1;
                                                                v8_0.f = 8;
                                                                v3_27 = v3_26.l0(v9_0, v8_0);
                                                                if (v3_27 != v2_3) {
                                                                    if (((com.yunke.rpa.uni.UiObject) v3_27) == null) {
                                                                    } else {
                                                                        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_33 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("回复").w0(1);
                                                                        v8_0.a = v12_1;
                                                                        v8_0.b = v7_0;
                                                                        v8_0.c = v7_0;
                                                                        v8_0.f = 9;
                                                                        v3_35 = v3_33.l0(v4_0, v8_0);
                                                                        if (v3_35 != v2_3) {
                                                                            v6_15 = v7_0;
                                                                            v7_0.element = v3_35;
                                                                            v3_29 = v6_15;
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_20 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/d_8").w0(1);
                                                            v8_0.a = v12_1;
                                                            v8_0.b = v7_0;
                                                            v8_0.c = v7_0;
                                                            v8_0.f = 7;
                                                            v3_21 = v3_20.l0(v4_0, v8_0);
                                                            if (v3_21 != v2_3) {
                                                                v6_10 = v7_0;
                                                                v7_0.element = v3_21;
                                                                v7_0 = v6_10;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                v12_1.x("未找到回复输入框");
                                                com.yunke.rpa.api.By.a.f();
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p21);
                                            }
                                        } else {
                                            int v0_16 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                            v8_0.a = v12_1;
                                            v8_0.b = v3_4;
                                            v8_0.f = 4;
                                            v9_0 = 1000;
                                            v0_3 = v0_16.l0(1000, v8_0);
                                            if (v0_3 != v2_3) {
                                                v0_13 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } catch (int v0_2) {
                            v11_2 = 0;
                            v2_2 = this;
                        }
                    } catch (int v0_2) {
                        v11_2 = 0;
                    }
                case 1:
                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_8 = ((String) v6_1.b);
                    v4_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_3);
                        v0_4 = v3_8;
                        v8_0 = v6_1;
                        p21 = 0;
                    } catch (int v0_2) {
                        v2_2 = v4_2;
                        v11_2 = 0;
                    }
                    break;
                case 2:
                    v3_4 = ((String) v6_1.b);
                    v12_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v8_0 = v6_1;
                    p21 = 0;
                    break;
                case 3:
                    v3_4 = ((String) v6_1.b);
                    v12_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v8_0 = v6_1;
                    v4_0 = 1500;
                    p21 = 0;
                    break;
                case 4:
                    v3_4 = ((String) v6_1.b);
                    v11_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v4_0 = 1500;
                    v12_1 = v11_2;
                    p21 = 0;
                    v9_0 = 1000;
                    v8_0 = v6_1;
                    break;
                case 5:
                    v3_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v12_1 = v3_1;
                    v4_0 = 1500;
                    v0_1 = 0;
                    v11_2 = 0;
                    v9_0 = 1000;
                    v8_0 = v6_1;
                    break;
                case 6:
                    v3_16 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.c);
                    int v11_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.b);
                    v12_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v4_0 = 1500;
                    v9_0 = 1000;
                    v7_0 = v11_1;
                    v11_2 = 0;
                    v8_0 = v6_1;
                    v6_0 = v0_3;
                    v0_1 = 0;
                    break;
                case 7:
                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_48 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.c);
                    int v11_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.b);
                    v12_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v4_0 = 1500;
                    v9_0 = 1000;
                    v7_0 = v3_48;
                    v8_0 = v6_1;
                    v6_10 = v11_10;
                    v11_2 = 0;
                    v3_21 = v0_3;
                    v0_1 = 0;
                    break;
                case 8:
                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_46 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.b);
                    int v11_8 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v4_0 = 1500;
                    v12_1 = v11_8;
                    v11_2 = 0;
                    v9_0 = 1000;
                    v7_0 = v3_46;
                    v8_0 = v6_1;
                    v3_27 = v0_3;
                    v0_1 = 0;
                    break;
                case 9:
                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_43 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.c);
                    int v11_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.b);
                    v12_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v4_0 = 1500;
                    v9_0 = 1000;
                    v7_0 = v3_43;
                    v8_0 = v6_1;
                    v6_15 = v11_6;
                    v11_2 = 0;
                    v3_35 = v0_3;
                    v0_1 = 0;
                    break;
                case 10:
                    v3_29 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.c);
                    long v9_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.b);
                    int v10_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_3);
                        v4_6 = v0_3;
                        v5_3 = v9_4;
                        v12_1 = v10_2;
                        v0_1 = 0;
                        v11_2 = 0;
                        v9_0 = 1000;
                        v8_0 = v6_1;
                    } catch (int v0_2) {
                        v2_2 = v10_2;
                    }
                    break;
                case 11:
                    v3_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v9_0 = 1000;
                    v0_1 = 0;
                    v11_2 = 0;
                    v8_0 = v6_1;
                    break;
                case 12:
                    v2_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v6_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_3);
                    } catch (int v0_2) {
                    }
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (int v0_2) {
            v2_2 = v12_1;
        } catch (int v0_2) {
            v2_2 = v11_2;
        } catch (int v0_2) {
            v2_2 = v3_1;
        }
        return v2_3;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    private final Object O0(kotlin.coroutines.Continuation p12)
    {
        Exception v0_3;
        if (!(p12 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$g0)) {
            v0_3 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$g0(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$g0) p12);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_5 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$g0) p12).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$g0) p12).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v10;
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_8;
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript$g0 v4 = v0_3;
        Boolean v12_3 = v4.b;
        Exception v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_1 = v4.d;
        int v7 = 0;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(v12_3);
                Boolean v12_6 = com.yunke.rpa.api.By.a.D("展开").w0(1);
                v4.a = this;
                v4.d = 1;
                v12_3 = v12_6.l0(800, v4);
                if (v12_3 != v0_1) {
                    v10 = this;
                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_7 = ((com.yunke.rpa.uni.UiObject) v12_3);
                    if (v1_7 != null) {
                        Boolean v12_7 = v1_7.F();
                        int v3_1 = new StringBuilder();
                        v3_1.append("展开子回复：");
                        v3_1.append(v12_7);
                        v10.x(v3_1.toString());
                        try {
                            v4.a = v10;
                            v4.d = 2;
                        } catch (Exception v0_4) {
                            Boolean v12_10 = v0_4;
                            v1_8 = v10;
                            Boolean v12_15 = v12_10.getMessage();
                            Exception v0_10 = new StringBuilder();
                            v0_10.append("展开子回复异常：");
                            v0_10.append(v12_15);
                            v1_8.x(v0_10.toString());
                        }
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_1) {
                            v1_8 = v10;
                            v4.a = v1_8;
                            v4.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                v7 = 1;
                            } else {
                                return v0_1;
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            } else {
                if (v1_1 == 1) {
                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_4 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_3);
                    v10 = v1_4;
                } else {
                    if (v1_1 == 2) {
                        v1_8 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_3);
                    } else {
                        if (v1_1 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_8 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v4.a);
                            kotlin.ResultKt.throwOnFailure(v12_3);
                        }
                    }
                }
            }
        } catch (Exception v0_8) {
            v12_10 = v0_8;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.m0(p1);
    }

    private final void P0(String p4, boolean p5)
    {
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript$updateTaskStatus$1 v5_1;
        com.yunke.common.net.g v0 = com.yunke.common.net.d.with();
        com.yunke.common.net.request.TaskCompleteBody vtmp5 = new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.login.l0.C().userId).taskKey(p4).num(1);
        if (p5 == null) {
            v5_1 = 2;
        } else {
            v5_1 = 3;
        }
        v0.O0(vtmp5.doStatus(v5_1)).enqueue(new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$updateTaskStatus$1());
        return;
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.q0(p1, p2);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.s0(p1, p2, p3);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    public static final synthetic Object V(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x0(p1);
    }

    public static final synthetic Object W(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.y0(p1, p2);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.B0(p1);
    }

    public static final synthetic void Y(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, String p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.E0(p1, p2);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.F0(p1);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G0(p1);
    }

    public static final synthetic Object d0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H0(p1);
    }

    public static final synthetic Object e0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, String p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.I0(p1, p2, p3, p4);
    }

    public static final synthetic Object f0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.K0(p1, p2);
    }

    public static final synthetic Object g0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.L0(p1);
    }

    public static final synthetic Object h0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, com.yunke.rpa.uni.UiObject p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.N0(p1, p2, p3);
    }

    public static final synthetic void i0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, boolean p1)
    {
        p0.s = p1;
        return;
    }

    public static final synthetic void j0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, String p1)
    {
        p0.t = p1;
        return;
    }

    public static final synthetic Object k0(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.O0(p1);
    }

    private final Object l0(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b) p11);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$b) p11).e = (v1_2 - -2147483648);
            }
        }
        boolean v2_2;
        boolean v2_1;
        Object v6_1;
        Object v11_2;
        Object v11_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.e;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v11_2 = 0;
            v2_1 = this;
            if (v11_2 >= 4) {
                com.yunke.helper.newScript.core.PageNode v4_2 = com.yunke.helper.newScript.nodes.TiktokNodes.a.d();
                boolean v2_3 = v2_1.t();
                v0_2.a = 0;
                v0_2.e = 3;
                if (com.yunke.helper.newScript.core.NodeNavigator.a.g(v4_2, v2_3, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                Object v6_5 = com.yunke.helper.newScript.nodes.TiktokNodes.a.d();
                v0_2.a = v2_1;
                v0_2.b = v11_2;
                v0_2.e = 1;
                Object v6_6 = v6_5.b(v0_2);
                if (v6_6 != v1_1) {
                    v2_2 = v11_2;
                    v11_1 = v6_6;
                    v6_1 = v2_1;
                    if (!((Boolean) v11_1).booleanValue()) {
                        if (!com.yunke.helper.script.Script.a.h()) {
                            com.yunke.rpa.api.By.a.f();
                            v0_2.a = v6_1;
                            v0_2.b = v2_2;
                            v0_2.e = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                                return v1_1;
                            } else {
                                v11_2 = (v2_2 + 1);
                                v2_1 = v6_1;
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = v0_2.b;
                v6_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_2 = v0_2.b;
                    v6_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object m0(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$c)) {
            v0_3 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$c(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$c) p5);
            Object v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$c) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$c) p5).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.c = 1;
            if (com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final String n0(String p3, String p4, com.yunke.helper.newScript.dy.TiktokCommentInfo p5)
    {
        String v0 = p5.f();
        String v5_1 = p5.e();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append("|");
        v1_1.append(p4);
        v1_1.append("|");
        v1_1.append(v0);
        v1_1.append("|");
        v1_1.append(v5_1);
        return v1_1.toString();
    }

    private final Object o0(kotlin.coroutines.Continuation p4)
    {
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            com.yunke.helper.utils.WindowConsoleLogUtils v0_5 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "mContext");
            com.yunke.helper.newScript.core.StepResult$Success v4_9 = com.yunke.helper.utils.AppUtils.a.i(v0_5);
            com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.script.Script.a.n();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("已装版本：抖音V");
            v1_1.append(v4_9);
            com.yunke.util.j.a(v0_1, v1_1.toString());
            com.yunke.helper.utils.WindowConsoleLogUtils v0_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("已装版本：抖音V");
            v1_4.append(v4_9);
            v0_3.f(v1_4.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装抖音");
        }
    }

    private final Object p0(kotlin.coroutines.Continuation p9)
    {
        com.yunke.rpa.uni.UiObject v0 = this.v0();
        if (v0 != null) {
            int v2 = v0.p();
            if (v2 > 0) {
                com.yunke.rpa.uni.UiObject v3 = 0;
                int v4 = 0;
                while (v4 < v2) {
                    com.yunke.rpa.uni.UiObject v5 = v0.o(v4);
                    if ((v5 != null) && (v5.isVisibleToUser())) {
                        com.yunke.rpa.uni.UiObject v6_1 = com.yunke.rpa.api.By.a;
                        if (v5.N(v6_1.R0("置顶")) == null) {
                            if ((v3 == null) && (v5.N(v6_1.A("点赞数")) != null)) {
                                v3 = v5;
                            }
                        } else {
                            return this.q0(v5, p9);
                        }
                    }
                    v4++;
                }
                if (v3 != null) {
                    return this.q0(v3, p9);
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

    private final Object q0(com.yunke.rpa.uni.UiObject p13, kotlin.coroutines.Continuation p14)
    {
        StringBuilder v0_4;
        if (!(p14 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d)) {
            v0_4 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d) p14);
            String v1_3 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d) p14).e;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$d) p14).e = (v1_3 - -2147483648);
            }
        }
        IllegalStateException v13_7;
        Boolean v14_10;
        IllegalStateException v2_2;
        Boolean v14_6 = v0_4.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        IllegalStateException v2_0 = v0_4.e;
        boolean v10 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v14_6);
                if ((!p13.isClickable()) || (!p13.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(p13, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(p13, 0, 0, 2, 0);
                }
                v0_4.a = this;
                v0_4.b = p13;
                v0_4.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(2500, v0_4) != v1_2) {
                    v14_10 = p13;
                    p13 = this;
                    IllegalStateException v2_5 = com.yunke.helper.newScript.nodes.TiktokNodes.a.h();
                    v0_4.a = p13;
                    v0_4.b = v14_10;
                    v0_4.e = 2;
                    IllegalStateException v2_6 = v2_5.b(v0_4);
                    if (v2_6 != v1_2) {
                        v2_2 = p13;
                        v13_7 = v14_10;
                        v14_6 = v2_6;
                        if (!((Boolean) v14_6).booleanValue()) {
                            com.yunke.rpa.uni.UiObject.s0(v13_7, 0, 0, 2, 0);
                            v0_4.a = v2_2;
                            v0_4.b = 0;
                            v0_4.e = 3;
                            p13 = kotlinx.coroutines.DelayKt.delay(2500, v0_4);
                            if (p13 != v1_2) {
                                p13 = v2_2;
                                Boolean v14_14 = com.yunke.helper.newScript.nodes.TiktokNodes.a.h();
                                v0_4.a = p13;
                                v0_4.e = 4;
                                v14_6 = v14_14.b(v0_4);
                                if (v14_6 != v1_2) {
                                    v10 = ((Boolean) v14_6).booleanValue();
                                } else {
                                    return v1_2;
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                }
            } else {
                if (v2_0 == 1) {
                    IllegalStateException v13_6 = ((com.yunke.rpa.uni.UiObject) v0_4.b);
                    v2_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v0_4.a);
                    kotlin.ResultKt.throwOnFailure(v14_6);
                    v14_10 = v13_6;
                    p13 = v2_2;
                } else {
                    if (v2_0 == 2) {
                        v13_7 = ((com.yunke.rpa.uni.UiObject) v0_4.b);
                        v2_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v0_4.a);
                        kotlin.ResultKt.throwOnFailure(v14_6);
                    } else {
                        if (v2_0 == 3) {
                            p13 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v0_4.a);
                            kotlin.ResultKt.throwOnFailure(v14_6);
                        } else {
                            if (v2_0 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                p13 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v0_4.a);
                                kotlin.ResultKt.throwOnFailure(v14_6);
                            }
                        }
                    }
                }
            }
        } catch (Boolean v14_2) {
            p13 = v2_2;
            Boolean v14_3 = v14_2.getMessage();
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("点击作品异常：");
            v0_2.append(v14_3);
            p13.x(v0_2.toString());
        } catch (Boolean v14_2) {
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10);
    }

    private final java.util.List r0()
    {
        java.util.List v0_0 = this.u0();
        if (v0_0 != null) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            int v2 = v0_0.p();
            int v4 = 0;
            while (v4 < v2) {
                String v5_0 = v0_0.o(v4);
                if ((v5_0 != null) && (v5_0.isVisibleToUser())) {
                    String v5_2 = v5_0.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1)).iterator();
                    do {
                        Object v7_2 = 0;
                        if (v5_2.hasNext()) {
                            Object v6_5 = v5_2.next();
                            String v8_4 = kotlin.text.StringsKt.trim(((com.yunke.rpa.uni.UiObject) v6_5).Q0()).toString();
                        }
                        Object v7_4 = ((com.yunke.rpa.uni.UiObject) v7_2);
                        if (v7_4 != null) {
                            String v5_3 = v7_4.Q0();
                            if (v5_3 != null) {
                                String v5_5 = kotlin.text.StringsKt.trim(v5_3).toString();
                                if (v5_5 != null) {
                                    v1_1.add(v5_5);
                                }
                            }
                        }
                    } while((v8_4.length() < 2) || ((this.u.contains(v8_4)) || (kotlin.text.StringsKt.contains$default(v8_4, "作品未看", 0, 2, 0))));
                    v7_2 = v6_5;
                }
                v4++;
            }
            return v1_1;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private final Object s0(String p23, String p24, kotlin.coroutines.Continuation p25)
    {
        String v2_1;
        if (!(p25 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$o)) {
            v2_1 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$o(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$o) p25);
            Object v3_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$o) p25).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$o) p25).e = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v4_8;
        long v6_2;
        Object v1_3 = v2_1.c;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v4_0 = v2_1.e;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_3);
            this.t = "";
            Object v1_5 = com.yunke.common.net.d.witchNewWxz();
            com.yunke.repository.model.GetCommentContentModel v7_1 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
            v7_1.setAnalysisType("5");
            v7_1.setExecuteId(this.f);
            v7_1.setTaskKey(this.f);
            v7_1.setTitle(p23);
            v7_1.setContent(p24);
            v1_5.b(v7_1).enqueue(new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$fetchAiReply$3(this));
            v2_1.a = this;
            v2_1.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(5000, v2_1) != v3_1) {
                v4_8 = this;
                v6_2 = System.currentTimeMillis();
                while ((v4_8.t.length() == 0) && (((System.currentTimeMillis() - v6_2) < 30000) && ((!com.yunke.helper.script.Script.a.h()) && (!v4_8.s)))) {
                    v2_1.a = v4_8;
                    v2_1.b = v6_2;
                    v2_1.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(500, v2_1) == v3_1) {
                    }
                }
                return v4_8.t;
            }
        } else {
            if (v4_0 == 1) {
                v4_8 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v6_2 = v2_1.b;
                    v4_8 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_3);
                }
            }
        }
        return v3_1;
    }

    private final Object t0(kotlin.coroutines.Continuation p17)
    {
        String v2_2;
        if (!(p17 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$p)) {
            v2_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$p(this, p17);
        } else {
            v2_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$p) p17);
            String v3_9 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$p) p17).f;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$p) p17).f = (v3_9 - -2147483648);
            }
        }
        String v4_4;
        String v2_4;
        String v5_1;
        String v4_2;
        String v3_3;
        String v1_1 = v2_2.d;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_3 = v2_2.f;
        String v11 = "";
        int v14 = 1;
        if (v4_3 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            String v1_35 = com.yunke.rpa.api.By.a.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").w0(1);
            v2_2.a = this;
            v2_2.f = 1;
            v1_1 = v1_35.l0(2000, v2_2);
            if (v1_1 != v3_1) {
                v4_2 = this;
                String v1_36 = ((com.yunke.rpa.uni.UiObject) v1_1);
                if (v1_36 != null) {
                    String v1_37 = v1_36.u0();
                    if (v1_37 != null) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v1_37, 0, 0, 2, 0));
                    }
                    v2_2.a = v4_2;
                    v2_2.f = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2500, v2_2) != v3_1) {
                        String v1_43 = com.yunke.helper.newScript.nodes.TiktokNodes.a.f();
                        v2_2.a = v4_2;
                        v2_2.f = 3;
                        v1_1 = v1_43.b(v2_2);
                        if (v1_1 != v3_1) {
                            if (((Boolean) v1_1).booleanValue()) {
                                String v1_49 = com.yunke.rpa.api.By.a.q("ImageView").w("用户头像").w0(1);
                                v2_2.a = v4_2;
                                v2_2.b = "";
                                v2_2.f = 4;
                                v1_1 = v1_49.l0(3000, v2_2);
                                if (v1_1 != v3_1) {
                                    v5_1 = "";
                                    String v1_5;
                                    String v1_4 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                    if (v1_4 == null) {
                                        v1_5 = v5_1;
                                    } else {
                                        String v1_11 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(v1_4.l().right, v1_4.l().top, com.blankj.utilcode.util.g1.d(), v1_4.l().bottom).m("TextView").w0(v14), 0, v14, 0);
                                        if (v1_11 != null) {
                                            String v1_13 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v1_11));
                                            if (v1_13 != null) {
                                                String v1_14 = v1_13.Q0();
                                                if (v1_14 != null) {
                                                    v1_5 = kotlin.text.StringsKt.trim(v1_14).toString();
                                                    if (v1_5 != null) {
                                                        String v5_4 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                        v5_4.element = "";
                                                        com.yunke.rpa.uni.BySelector v6_3 = com.yunke.rpa.api.By.a.q("TextView").r0("抖音号：").w0(1);
                                                        v2_2.a = v4_2;
                                                        v2_2.b = v1_5;
                                                        v2_2.c = v5_4;
                                                        v2_2.f = 5;
                                                        String v2_3 = v6_3.l0(2000, v2_2);
                                                        if (v2_3 != v3_1) {
                                                            v4_4 = v1_5;
                                                            v1_1 = v2_3;
                                                            v2_4 = v4_2;
                                                            v3_3 = v5_4;
                                                        } else {
                                                            return v3_1;
                                                        }
                                                        String v1_18 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                        if (v1_18 != null) {
                                                            String v1_19 = v1_18.Q0();
                                                            if (kotlin.text.StringsKt.startsWith$default(v1_19, "抖音号", 0, 2, 0)) {
                                                                String v1_20 = v1_19.substring(4);
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "this as java.lang.String).substring(startIndex)");
                                                                v11 = kotlin.text.StringsKt.trim(v1_20).toString();
                                                            }
                                                            v3_3.element = v11;
                                                        }
                                                        if ((v4_4.length() != 0) || (((CharSequence) v3_3.element).length() != 0)) {
                                                            v2_4.q = v4_4;
                                                            String v1_26 = v3_3.element;
                                                            v2_4.r = ((String) v1_26);
                                                            String v3_8 = new StringBuilder();
                                                            v3_8.append("当前账号：昵称=");
                                                            v3_8.append(v4_4);
                                                            v3_8.append("，抖音号=");
                                                            v3_8.append(v1_26);
                                                            v2_4.x(v3_8.toString());
                                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                        } else {
                                                            return new com.yunke.helper.newScript.core.StepResult$Failed("未读到当前账号昵称/抖音号");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        v1_5 = "";
                                    }
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("未进入我页，无法读取账号信息");
                            }
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到「我」按钮");
                }
            }
        } else {
            if (v4_3 == 1) {
                v4_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_2.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v4_3 == 2) {
                    v4_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_2.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v4_3 == 3) {
                        v4_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_2.a);
                        kotlin.ResultKt.throwOnFailure(v1_1);
                    } else {
                        if (v4_3 == 4) {
                            String v4_1 = ((String) v2_2.b);
                            String v8_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_2.a);
                            kotlin.ResultKt.throwOnFailure(v1_1);
                            v5_1 = v4_1;
                            v4_2 = v8_1;
                        } else {
                            if (v4_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v3_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_2.c);
                                v4_4 = ((String) v2_2.b);
                                v2_4 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v2_2.a);
                                kotlin.ResultKt.throwOnFailure(v1_1);
                            }
                        }
                    }
                }
            }
        }
    }

    private final com.yunke.rpa.uni.UiObject u0()
    {
        try {
            com.yunke.rpa.uni.UiObject v1_1 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        } catch (com.yunke.rpa.uni.UiObject v1_4) {
            com.yunke.rpa.uni.UiObject v1_5 = v1_4.getMessage();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("查找可见列表失败：");
            v2_2.append(v1_5);
            this.x(v2_2.toString());
            return 0;
        }
        if (v1_1 != null) {
            if (!v1_1.isEmpty()) {
                return ((com.yunke.rpa.uni.UiObject) v1_1.get((v1_1.size() - 1)));
            } else {
            }
        }
        return 0;
    }

    private final com.yunke.rpa.uni.UiObject v0()
    {
        String v1_1 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if (v1_1 == null) {
            return 0;
        } else {
            String v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                com.yunke.rpa.uni.UiObject v2_1 = v1_2.next();
                com.yunke.rpa.uni.UiObject v3_1 = ((com.yunke.rpa.uni.UiObject) v2_1);
                com.yunke.rpa.uni.BySelector v4_0 = com.yunke.rpa.api.By.a;
                if (v3_1.N(v4_0.R0("置顶")) == null) {
                    if (v3_1.N(v4_0.A("点赞数")) != null) {
                    }
                }
                return ((com.yunke.rpa.uni.UiObject) v2_1);
            }
            v2_1 = 0;
            return ((com.yunke.rpa.uni.UiObject) v2_1);
        }
    }

    private final boolean w0(String p10)
    {
        if ((p10.length() > 2) && (kotlin.text.StringsKt.endsWith$default(p10, "，按钮", 0, 2, 0))) {
            int v10_2 = p10.substring(2, kotlin.text.StringsKt.indexOf$default(p10, "，按钮", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "this as java.lang.String…ing(startIndex, endIndex)");
            if ((v10_2.length() > 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_2, "写评论")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_2, "评论")))) {
                return 1;
            }
        }
        return 0;
    }

    private final Object x0(kotlin.coroutines.Continuation p8)
    {
        if (!this.l.isEmpty()) {
            String v1_0;
            com.yunke.helper.newScript.core.StepResult$Success v8_14 = this.l.size();
            java.util.List v0_1 = this.l;
            String v1_1 = this.g;
            if (v1_1 <= null) {
                v1_0 = "不限";
            } else {
                v1_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_1);
            }
            String v4_1;
            int v2 = this.h;
            int v3 = this.i;
            if (!this.j) {
                v4_1 = "关";
            } else {
                v4_1 = "开";
            }
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("抖音回复评论启动：待匹配标题 ");
            v5_1.append(v8_14);
            v5_1.append(" 个：");
            v5_1.append(v0_1);
            v5_1.append("，人数限制=");
            v5_1.append(v1_0);
            v5_1.append("，每人视频数=");
            v5_1.append(v2);
            v5_1.append("，每视频评论数=");
            v5_1.append(v3);
            v5_1.append("，展开子回复=");
            v5_1.append(v4_1);
            this.x(v5_1.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("标题匹配列表为空");
            return new com.yunke.helper.newScript.core.StepResult$Failed("标题匹配列表为空");
        }
    }

    private final Object y0(String p6, kotlin.coroutines.Continuation p7)
    {
        StringBuilder v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$q)) {
            v0_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$q(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$q) p7);
            String v1_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$q) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$q) p7).d = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1;
        String v7_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript$r v2_0 = v0_2.d;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                try {
                    String v7_2 = kotlinx.coroutines.Dispatchers.getIO();
                    com.yunke.helper.newScript.dy.TiktokReplyCommentScript$r v2_2 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$r(p6, 0);
                    v0_2.a = this;
                    v0_2.d = 1;
                    v7_1 = kotlinx.coroutines.BuildersKt.withContext(v7_2, v2_2, v0_2);
                } catch (String v7_3) {
                    v6_1 = this;
                    String v7_6 = v7_3.getMessage();
                    StringBuilder v0_4 = new StringBuilder();
                    v0_4.append("查询回复历史异常：");
                    v0_4.append(v7_6);
                    v6_1.x(v0_4.toString());
                    v6_1 = 0;
                }
                if (v7_1 != v1_1) {
                    v6_1 = ((Boolean) v7_1).booleanValue();
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v6_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (String v7_3) {
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6_1);
    }

    private final boolean z0(com.yunke.helper.newScript.dy.TiktokCommentInfo p2)
    {
        if ((this.q.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(p2.f(), this.q))) {
            return 0;
        } else {
            return 1;
        }
    }

    protected Object A(kotlin.coroutines.Continuation p7)
    {
        kotlinx.coroutines.CoroutineScope v0_3;
        if (!(p7 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScript$v)) {
            v0_3 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$v(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$v) p7);
            int v1_4 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$v) p7).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$v) p7).c = (v1_4 - -2147483648);
            }
        }
        kotlin.Unit v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (super.A(v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        kotlin.Unit v7_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        kotlinx.coroutines.CoroutineScope v0_5 = com.yunke.helper.script.Script.a.n();
        int v1_3 = new StringBuilder();
        v1_3.append("正在执行");
        v1_3.append(v0_5);
        v1_3.append("任务");
        v7_6.j(v1_3.toString());
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$w(0), 3, 0);
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_3 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化参数", new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$f(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("检查应用安装", new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$g(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动抖音并导航到主页", new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$h(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v13_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("获取当前账号信息", new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$i(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v14_5 = new com.yunke.helper.newScript.core.ScriptStep$Action("进入关注列表", com.yunke.helper.newScript.nodes.TiktokNodes.a.d(), new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$j(0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v15_5 = new com.yunke.helper.newScript.core.ScriptStep$Loop("遍历关注列表回复评论", new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$k(this, 0), com.yunke.helper.newScript.dy.TiktokReplyCommentScript$l.a, new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$m(this, 0), com.yunke.helper.newScript.core.LoopErrorStrategy.a, new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$n(this, 0), 0, 2, 0, 0, 832, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v16_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("返回抖音首页", new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$e(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_9 = new com.yunke.helper.newScript.core.ScriptStep[7];
        v2_9[0] = v1_3;
        v2_9[1] = v11_1;
        v2_9[2] = v12_2;
        v2_9[3] = v13_4;
        v2_9[4] = v14_5;
        v2_9[5] = v15_5;
        v2_9[6] = v16_4;
        return kotlin.collections.CollectionsKt.listOf(v2_9);
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.TiktokNodes.a;
        int v1_3 = v0_0.e();
        com.yunke.helper.newScript.core.PageNode v2 = v0_0.f();
        com.yunke.helper.newScript.core.PageNode v3 = v0_0.d();
        com.yunke.helper.newScript.core.PageNode v4 = v0_0.g();
        java.util.List v0_1 = v0_0.h();
        com.yunke.helper.newScript.core.PageNode[] v5_1 = new com.yunke.helper.newScript.core.PageNode[5];
        v5_1[0] = v1_3;
        v5_1[1] = v2;
        v5_1[2] = v3;
        v5_1[3] = v4;
        v5_1[4] = v0_1;
        return kotlin.collections.CollectionsKt.listOf(v5_1);
    }

    protected String v()
    {
        return this.k;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p10, kotlin.coroutines.Continuation p11)
    {
        int v2_0;
        int v11_0 = (p10 instanceof com.yunke.helper.newScript.core.ScriptResult$Success);
        kotlin.Unit v10_2 = p10.a();
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v0_6 = this.m.size();
        java.util.ArrayList v1_7 = this.p.size();
        if (!this.s) {
            v2_0 = "";
        } else {
            v2_0 = "（AI 配额用尽提前结束）";
        }
        String v3_2 = new StringBuilder();
        v3_2.append("任务结束：");
        v3_2.append(v10_2);
        v3_2.append("，处理关注人数=");
        v3_2.append(v0_6);
        v3_2.append("，回复评论数=");
        v3_2.append(v1_7);
        v3_2.append(v2_0);
        this.x(v3_2.toString());
        if (this.f.length() > 0) {
            this.P0(this.f, v11_0);
        }
        int v11_1;
        kotlin.Unit v10_9 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v10_9.setType("tiktok_reply_comment");
        v10_9.setCount(this.p.size());
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v0_5 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v0_5.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDyPlatform());
        v0_5.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.Script.a.h()) {
            if (v11_0 == 0) {
                v11_1 = 3;
            } else {
                v11_1 = 1;
            }
        } else {
            v11_1 = 2;
        }
        v0_5.setStatus(v11_1);
        int v11_2 = this.p;
        java.util.ArrayList v1_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_2, 10));
        int v11_3 = v11_2.iterator();
        while (v11_3.hasNext()) {
            String v3_7 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentRecord) v11_3.next());
            com.yunke.common.net.entity.AppTaskHistoryInfoContentModel v4_2 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
            v4_2.setType(1);
            String v5_0 = v3_7.j();
            String v6 = v3_7.l();
            String v7 = v3_7.i();
            String v3_8 = v3_7.k();
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append(v5_0);
            v8_1.append("的视频【");
            v8_1.append(v6);
            v8_1.append("】回复了");
            v8_1.append(v7);
            v8_1.append("：");
            v8_1.append(v3_8);
            v4_2.setContent(v8_1.toString());
            v1_6.add(v4_2);
        }
        v0_5.setContents(v1_6);
        v10_9.setInfo(v0_5);
        com.yunke.helper.task.TaskId.putStatsCountModel(v10_9);
        return kotlin.Unit.INSTANCE;
    }
}
