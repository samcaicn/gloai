package com.yunke.helper.script.growupnew;
public final class TiktokGrowUpBaseScript {
    public static final com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript a = None;
    private static final boolean b = False;
    private static final String c = "浏览推荐视频";
    private static final String d = "搜索浏览";
    private static final java.util.List e;
    private static final java.util.List f;
    private static com.yunke.repository.model.TiktokGrowUpSettingEntity g;
    private static int h;
    private static int i;
    private static java.util.List j;
    private static java.util.List k;
    private static String l;
    private static String m;
    private static String n;
    private static String o;
    private static boolean p;
    private static String q;
    public static final int r;

    static TiktokGrowUpBaseScript()
    {
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript();
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.l = "";
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m = "";
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.n = "";
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.o = "";
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.q = "";
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.r = 8;
        return;
    }

    private TiktokGrowUpBaseScript()
    {
        return;
    }

    private final void J(String p4, boolean p5)
    {
        android.content.Intent v0_2 = com.yunke.helper.script.Script.a.n();
        Class v1_6 = new StringBuilder();
        v1_6.append("pushResult---getResult--result:");
        v1_6.append(p5);
        v1_6.append("---taskKey=");
        v1_6.append(p4);
        com.yunke.util.j.a(v0_2, v1_6.toString());
        if (!android.text.TextUtils.isEmpty(p4)) {
            android.app.Application v5_1;
            if (p5 != null) {
                v5_1 = 3;
            } else {
                v5_1 = -1;
            }
            android.app.Application v4_3 = com.yunke.util.GsonUtils.a.d(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(v5_1));
            android.content.Intent v0_5 = new android.content.Intent();
            v0_5.putExtra("type", 2);
            v0_5.putExtra("body", v4_3);
            v0_5.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v0_5);
            return;
        } else {
            return;
        }
    }

    private final boolean K(int p5)
    {
        if (p5 > 0) {
            if (p5 < 100) {
                if (kotlin.random.Random.Default.nextInt(0, 100) >= p5) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final Object L(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object Q(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript p0, com.yunke.repository.model.TiktokGrowUpSettingEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.P(p1, p2, p3);
    }

    public static synthetic Object S(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript p1, com.yunke.repository.model.TiktokGrowUpSettingEntity p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.R(p2, p3, p4, p5);
    }

    public static synthetic Object U(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript p0, java.util.List p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.T(p1, p2, p3);
    }

    public static final synthetic Object a(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.n(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.o(p1, p2, p3);
    }

    public static final synthetic java.util.List c()
    {
        return com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j;
    }

    public static final synthetic java.util.List d()
    {
        return com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k;
    }

    public static final synthetic com.yunke.repository.model.TiktokGrowUpSettingEntity e()
    {
        return com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
    }

    public static final synthetic void f(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript p0, int p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic String g()
    {
        return com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.q;
    }

    public static final synthetic Object h(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.L(p1);
    }

    public static final synthetic void i(boolean p0)
    {
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.p = p0;
        return;
    }

    public static final synthetic void j(String p0)
    {
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.q = p0;
        return;
    }

    private final Object n(com.yunke.repository.db.table.AppInstanceModel p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$b)) {
            v0_2 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$b(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$b) p7);
            StringBuilder v1_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$b) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$b) p7).d = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.b;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.a = p6;
                v0_2.d = 1;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("开始执行首页浏览任务", v0_2) != v1_1) {
                    if (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g != null) {
                        int v2_2 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
                        int v2_3 = v2_2.getDiscoverVideoViewCount();
                        v0_2.a = 0;
                        v0_2.d = 2;
                        v7_1 = com.yunke.helper.script.growupnew.TiktokGrowHomeTJVideoScript.a.g(p6, v2_3, v0_2);
                        if (v7_1 == v1_1) {
                            return v1_1;
                        }
                    } else {
                        return "";
                    }
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 == 1) {
                    p6 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        } catch (boolean v6_7) {
            Object v7_9 = com.yunke.helper.script.Script.a.n();
            String v0_4 = v6_7.getMessage();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("执行首页浏览任务异常：");
            v1_4.append(v0_4);
            com.yunke.util.j.c(v7_9, v1_4.toString());
            boolean v6_8 = v6_7.getMessage();
            Object v7_11 = new StringBuilder();
            v7_11.append("执行异常：");
            v7_11.append(v6_8);
            return v7_11.toString();
        }
        Object v7_7 = ((String) v7_1);
        if ((v7_7.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, "成功"))) {
            return v7_7;
        } else {
            return "成功";
        }
    }

    private final Object o(String p7, com.yunke.repository.db.table.AppInstanceModel p8, kotlin.coroutines.Continuation p9)
    {
        StringBuilder v0_2;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$c)) {
            v0_2 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$c(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$c) p9);
            String v1_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$c) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$c) p9).e = (v1_2 - -2147483648);
            }
        }
        String v9_1 = v0_2.c;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v9_1);
                if (p7.length() != 0) {
                    int v2_2 = new StringBuilder();
                    v2_2.append("开始执行搜索浏览任务：");
                    v2_2.append(p7);
                    int v2_3 = v2_2.toString();
                    v0_2.a = p7;
                    v0_2.b = p8;
                    v0_2.e = 1;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v2_3, v0_2) != v1_1) {
                        int v2_4 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                        int v2_6 = v2_4.getKeywordViewCount();
                        v0_2.a = 0;
                        v0_2.b = 0;
                        v0_2.e = 2;
                        v9_1 = com.yunke.helper.script.growupnew.TiktokGrowSearchVideoScript.a.k(p7, p8, v2_6, v0_2);
                        if (v9_1 == v1_1) {
                            return v1_1;
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    return "搜索关键词为空";
                }
            } else {
                if (v2_0 == 1) {
                    p8 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                    p7 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        } catch (String v7_7) {
            StringBuilder v8_4 = com.yunke.helper.script.Script.a.n();
            String v9_7 = v7_7.getMessage();
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("执行搜索浏览任务异常：");
            v0_4.append(v9_7);
            com.yunke.util.j.c(v8_4, v0_4.toString());
            String v7_8 = v7_7.getMessage();
            StringBuilder v8_6 = new StringBuilder();
            v8_6.append("执行异常：");
            v8_6.append(v7_8);
            return v8_6.toString();
        }
        String v9_6 = ((String) v9_1);
        if (android.text.TextUtils.isEmpty(v9_6)) {
            return v9_6;
        } else {
            return "搜索失败";
        }
    }

    private final void x(int p10)
    {
        kotlin.jvm.internal.Ref$IntRef v0_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.getDmType() != 2) {
                kotlin.jvm.internal.Ref$IntRef v0_9 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                if (v0_9.getCommentType() != 2) {
                    kotlin.jvm.internal.Ref$IntRef v0_4;
                    kotlin.jvm.internal.Ref$IntRef v0_2 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                    String v2_0 = 0;
                    if (v0_2.getDmType() != 3) {
                        v0_4 = 0;
                    } else {
                        v0_4 = 1;
                    }
                    com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$getMsgList$2 v1_1;
                    String v4_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                    if (v4_0.getCommentType() != 3) {
                        v1_1 = 0;
                    } else {
                        v1_1 = 1;
                    }
                    if (((v0_4 != null) && (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k.isEmpty())) || ((v1_1 != null) && (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j.isEmpty()))) {
                        v2_0 = 1;
                    }
                    String v4_7 = com.yunke.helper.script.Script.a.n();
                    String v5_1 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k.size();
                    int v6_1 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j.size();
                    StringBuilder v7_1 = new StringBuilder();
                    v7_1.append("getMsgList count=");
                    v7_1.append(p10);
                    v7_1.append(" aiDmList=");
                    v7_1.append(v5_1);
                    v7_1.append(" aiCommentList=");
                    v7_1.append(v6_1);
                    v7_1.append(" needDmList=");
                    v7_1.append(v0_4);
                    v7_1.append(" needCommentList=");
                    v7_1.append(v1_1);
                    com.yunke.util.j.a(v4_7, v7_1.toString());
                    kotlin.jvm.internal.Ref$IntRef v0_10 = new kotlin.jvm.internal.Ref$IntRef();
                    v0_10.element = p10;
                    if (p10 > 1) {
                        Thread.sleep(5000);
                    }
                    if ((v0_10.element <= 25) && ((p10 < 40) && (v2_0 != null))) {
                        retrofit2.Call v10_2 = new java.util.LinkedHashMap();
                        v10_2.put("executeStatId", com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.l);
                        com.yunke.common.net.d.witchNewWxz().g2(v10_2).enqueue(new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$getMsgList$2(v0_10));
                    }
                }
            }
        }
        return;
    }

    static synthetic void y(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.x(p1);
        return;
    }

    public final Object A(kotlin.coroutines.Continuation p18)
    {
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v0_1 = new com.yunke.repository.model.TiktokGrowUpTaskLogItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
        v0_1.setExecutorThirdUserId(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.n);
        v0_1.setExecutorThirdUserNickname(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.o);
        v0_1.setContentType("1");
        return v0_1;
    }

    public final Object B(kotlin.coroutines.Continuation p13)
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m)) {
            com.yunke.repository.model.TiktokGrowUpTaskLogModel v2_0 = new com.yunke.repository.model.TiktokGrowUpTaskLogModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
            v2_0.setId(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.l);
            v2_0.setPlatform("dy");
            v2_0.setSource(kotlin.coroutines.jvm.internal.Boxing.boxInt(2));
            v2_0.setTaskKey(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m);
            v2_0.setExecuteDate(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.v());
            return v2_0;
        } else {
            com.yunke.repository.model.TiktokGrowUpTaskLogModel v1_1 = new com.yunke.repository.model.TiktokGrowUpTaskLogModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
            v1_1.setId(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.l);
            v1_1.setPlatform("dy");
            v1_1.setSource(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
            v1_1.setExecuteDate(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.a.v());
            return v1_1;
        }
    }

    public final Object C(kotlin.coroutines.Continuation p3)
    {
        Boolean v3_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
        int v0 = 0;
        if (v3_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0);
            if (v3_0.getLiveEnable() == 1) {
                v0 = 1;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object D(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.p);
    }

    public final Object E(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.K(v1_5.getLikeRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object F(kotlin.coroutines.Continuation p3)
    {
        if (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(20, 60), kotlin.random.Random.Default));
        } else {
            kotlin.random.Random$Default v0_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            kotlin.random.Random$Default v0_1 = v0_0.getLiveStayMin();
            int v1_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(v0_1, v1_0.getLiveStayMax()), kotlin.random.Random.Default));
        }
    }

    public final Object G(kotlin.coroutines.Continuation p3)
    {
        if (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(20, 60), kotlin.random.Random.Default));
        } else {
            kotlin.random.Random$Default v0_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            kotlin.random.Random$Default v0_1 = v0_0.getBrowseDurationMin();
            int v1_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(v0_1, v1_0.getBrowseDurationMax()), kotlin.random.Random.Default));
        }
    }

    public final Object H(kotlin.coroutines.Continuation p4)
    {
        if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.b) {
            Boolean v4_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            if (v4_5 != null) {
                if (v4_5.getDmEnable() == 1) {
                    if (v4_5.getDmType() == 2) {
                        int v0_2 = v4_5.getDmContent();
                        if ((v0_2 == 0) || (v0_2.length() == 0)) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.K(v4_5.getDmRate()));
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object I(com.yunke.repository.model.TiktokGrowUpTaskLogModel p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$postHistoryLog$2 v2_0 = p1.getLogs();
        if ((v2_0 != null) && (!v2_0.isEmpty())) {
            com.yunke.common.net.d.witchNewWxz().T(p1).enqueue(new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$postHistoryLog$2());
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object M(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p19, String p20, com.yunke.rpa.uni.UiObject p21, kotlin.coroutines.Continuation p22)
    {
        String v1_1;
        if (!(p22 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$e)) {
            v1_1 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$e(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$e) p22);
            int v2_35 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$e) p22).f;
            if ((v2_35 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$e) p22).f = (v2_35 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$e v6 = v1_1;
        int v19_2;
        int v8_9;
        int v9_1;
        String v0_19;
        String v0_1;
        int v11_0;
        int v2_2;
        int v8_13;
        long v3_17;
        long v4_16;
        int v11_2;
        int v22_1;
        long v4_18;
        int v13_0;
        int v11_5;
        long v3_21;
        long v3_3;
        long v3_23;
        long v3_24;
        int v8_2;
        int v8_4;
        int v12_1;
        int v19_1;
        long v3_12;
        String v0_5 = v6.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.yunke.helper.ui.windows.Windows.a.d0(0);
                v6.a = p19;
                v3_3 = p20;
                v6.b = p20;
                v8_9 = p21;
                v6.c = p21;
                v6.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                    v11_2 = p19;
                    com.yunke.rpa.uni.UiObject.u(v8_9, 0, 0, 2, 0);
                    v6.a = v11_2;
                    v6.b = v3_3;
                    v6.c = 0;
                    v6.f = 2;
                    v22_1 = 0;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v1_2) {
                        v8_4 = v11_2;
                        v6.a = v8_4;
                        v6.b = v3_3;
                        v6.f = 3;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备发评论", v6) != v1_2) {
                            String v0_11 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                            v6.a = v8_4;
                            v6.b = v3_3;
                            v6.f = 4;
                            v0_5 = v0_11.l0(1000, v6);
                            if (v0_5 != v1_2) {
                                int v7_5;
                                int v11_4 = v3_3;
                                int v12_0 = v8_4;
                                long v3_10 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                String v0_13 = com.yunke.helper.script.Script.a.n();
                                if (v3_10 == 0) {
                                    v7_5 = v22_1;
                                } else {
                                    v7_5 = 1;
                                }
                                int v8_11 = new StringBuilder();
                                v8_11.append("commentEditNode1 =");
                                v8_11.append(v7_5);
                                v8_11.append(" ");
                                com.yunke.util.j.a(v0_13, v8_11.toString());
                                if (v3_10 != 0) {
                                    v6.a = v12_0;
                                    v6.b = v11_4;
                                    v6.f = 5;
                                    v19_1 = v22_1;
                                    v13_0 = 0;
                                    v0_1 = 1;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6, 2, 0) != v1_2) {
                                        v8_2 = v11_4;
                                        v11_0 = v12_0;
                                        v3_12 = kotlin.Unit.INSTANCE;
                                        v6.a = v11_0;
                                        v6.b = v8_2;
                                        v6.c = v3_12;
                                        v6.f = 6;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                            long v4_8 = com.yunke.helper.script.Script.a.n();
                                            int v5_3 = new StringBuilder();
                                            v5_3.append("commentEditNode click=");
                                            v5_3.append(v3_12);
                                            com.yunke.util.j.a(v4_8, v5_3.toString());
                                            long v3_16 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(v0_1);
                                            v6.a = v11_0;
                                            v6.b = v8_2;
                                            v6.c = v13_0;
                                            v6.f = 7;
                                            v3_17 = v3_16.l0(1000, v6);
                                            if (v3_17 != v1_2) {
                                                long v3_18 = ((com.yunke.rpa.uni.UiObject) v3_17);
                                                if (v3_18 != 0) {
                                                    v12_1 = v19_1;
                                                    v3_18.K0(v8_2, v12_1);
                                                    v6.a = v11_0;
                                                    v6.b = v8_2;
                                                    v6.f = 8;
                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1500, v6) != v1_2) {
                                                        v3_21 = v8_2;
                                                        v8_13 = v11_0;
                                                        long v4_15 = com.yunke.rpa.api.By.a.q("TextView").n0("发送").w0(v0_1);
                                                        v6.a = v8_13;
                                                        v6.b = v3_21;
                                                        v6.f = 9;
                                                        v19_2 = v12_1;
                                                        v4_16 = v4_15.l0(2000, v6);
                                                        if (v4_16 != v1_2) {
                                                            int v7_9;
                                                            long v4_17 = ((com.yunke.rpa.uni.UiObject) v4_16);
                                                            int v5_8 = com.yunke.helper.script.Script.a.n();
                                                            if (v4_17 == 0) {
                                                                v7_9 = v19_2;
                                                            } else {
                                                                v7_9 = v0_1;
                                                            }
                                                            int v12_3;
                                                            if (v4_17 == 0) {
                                                                v12_3 = 0;
                                                            } else {
                                                                v12_3 = v4_17.r();
                                                            }
                                                            int v13_2;
                                                            if (v4_17 == 0) {
                                                                v13_2 = 0;
                                                            } else {
                                                                v13_2 = v4_17.Q0();
                                                            }
                                                            int v11_6;
                                                            if (v4_17 == 0) {
                                                                v11_6 = 0;
                                                            } else {
                                                                v11_6 = v4_17.F();
                                                            }
                                                            int v14_1;
                                                            if (v4_17 == 0) {
                                                                v14_1 = 0;
                                                            } else {
                                                                v14_1 = v4_17.l();
                                                            }
                                                            int v15_0;
                                                            if (v4_17 == 0) {
                                                                v15_0 = 0;
                                                            } else {
                                                                v15_0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_17.y());
                                                            }
                                                            String v0_17 = new StringBuilder();
                                                            v0_17.append("commentSendNode =");
                                                            v0_17.append(v7_9);
                                                            v0_17.append("  class=");
                                                            v0_17.append(v12_3);
                                                            v0_17.append(" text=");
                                                            v0_17.append(v13_2);
                                                            v0_17.append(" desc=");
                                                            v0_17.append(v11_6);
                                                            v0_17.append(" bounds=");
                                                            v0_17.append(v14_1);
                                                            v0_17.append(" clickable=");
                                                            v0_17.append(v15_0);
                                                            com.yunke.util.j.a(v5_8, v0_17.toString());
                                                            if (v4_17 != 0) {
                                                                v0_19 = v3_21;
                                                                v3_24 = v4_17;
                                                                if (v3_24 != 0) {
                                                                    if ((!v3_24.isClickable()) || (!v3_24.isEnabled())) {
                                                                        int v2_19 = v3_24.u0();
                                                                        if ((v2_19 == 0) || ((!v2_19.isClickable()) || (!v2_19.isEnabled()))) {
                                                                            com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                            v6.a = v8_13;
                                                                            v6.b = v0_19;
                                                                            v6.c = v3_24;
                                                                            v6.f = 13;
                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                                                                v9_1 = v8_13;
                                                                                v6.a = v9_1;
                                                                                v6.b = v0_19;
                                                                                v6.c = 0;
                                                                                v6.f = 14;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_24, 0, 0, v6, 2, 0) != v1_2) {
                                                                                    v3_23 = v0_19;
                                                                                    v8_13 = v9_1;
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "commentSendNode clicks=");
                                                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                    int v2_33 = new StringBuilder();
                                                                                    v2_33.append("发送评论");
                                                                                    v2_33.append(v3_23);
                                                                                    v2_33.append("完成");
                                                                                    int v2_34 = v2_33.toString();
                                                                                    v6.a = v8_13;
                                                                                    v6.b = v3_23;
                                                                                    v6.f = 15;
                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v2_34, v6) != v1_2) {
                                                                                        v8_13.setCommentContent(v3_23);
                                                                                        com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                        v11_5 = 0;
                                                                                        v6.a = 0;
                                                                                        v6.b = 0;
                                                                                        v6.f = 16;
                                                                                        v4_18 = 1000;
                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v11_5);
                                                                                            v6.f = 17;
                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v4_18, v6) != v1_2) {
                                                                                                v2_2 = 1;
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_2);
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
                                                                            com.yunke.rpa.uni.UiObject.u(v2_19, 0, 0, 2, 0);
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "commentBase click=");
                                                                        }
                                                                    } else {
                                                                        com.yunke.rpa.uni.UiObject.u(v3_24, 0, 0, 2, 0);
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "commentSendNode click=");
                                                                    }
                                                                    v3_23 = v0_19;
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                String v0_22 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                                v6.a = v8_13;
                                                                v6.b = v3_21;
                                                                v6.f = 10;
                                                                v0_5 = v0_22.l0(1000, v6);
                                                                if (v0_5 != v1_2) {
                                                                    long v4_20;
                                                                    String v0_23 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                                    int v2_12 = com.yunke.helper.script.Script.a.n();
                                                                    if (v0_23 == null) {
                                                                        v4_20 = v19_2;
                                                                    } else {
                                                                        v4_20 = 1;
                                                                    }
                                                                    int v5_10 = new StringBuilder();
                                                                    v5_10.append("commentEditNode 111");
                                                                    v5_10.append(v4_20);
                                                                    com.yunke.util.j.a(v2_12, v5_10.toString());
                                                                    if (v0_23 != null) {
                                                                        v0_23.K0(v3_21, v19_2);
                                                                        v6.a = v8_13;
                                                                        v6.b = v3_21;
                                                                        v6.f = 11;
                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v1_2) {
                                                                            String v0_29 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").w0(1);
                                                                            v6.a = v8_13;
                                                                            v6.b = v3_21;
                                                                            v6.f = 12;
                                                                            v0_5 = v0_29.l0(2000, v6);
                                                                            if (v0_5 != v1_2) {
                                                                                v3_24 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                                                v0_19 = v3_21;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19_2);
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19_1);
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
                }
            case 1:
                long v3_7 = ((com.yunke.rpa.uni.UiObject) v6.c);
                int v8_8 = ((String) v6.b);
                v11_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v8_9 = v3_7;
                v3_3 = v8_8;
                break;
            case 2:
                v3_3 = ((String) v6.b);
                v8_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_1 = 0;
                break;
            case 3:
                v3_3 = ((String) v6.b);
                v8_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_1 = 0;
                break;
            case 4:
                v3_3 = ((String) v6.b);
                v8_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_1 = 0;
                break;
            case 5:
                long v3_1 = ((String) v6.b);
                int v8_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_1 = 1;
                v13_0 = 0;
                v19_1 = 0;
                v11_0 = v8_1;
                v8_2 = v3_1;
                break;
            case 6:
                v3_12 = ((kotlin.Unit) v6.c);
                v8_2 = ((String) v6.b);
                v11_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_1 = 1;
                v13_0 = 0;
                v19_1 = 0;
                break;
            case 7:
                long v3_36 = ((String) v6.b);
                int v8_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v19_1 = 0;
                v11_0 = v8_25;
                v8_2 = v3_36;
                v3_17 = v0_5;
                v0_1 = 1;
                break;
            case 8:
                v3_21 = ((String) v6.b);
                v8_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_1 = 1;
                v12_1 = 0;
                break;
            case 9:
                v3_21 = ((String) v6.b);
                v8_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v4_16 = v0_5;
                v0_1 = 1;
                v19_2 = 0;
                break;
            case 10:
                v3_21 = ((String) v6.b);
                v8_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v19_2 = 0;
                break;
            case 11:
                v3_21 = ((String) v6.b);
                v8_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 12:
                v3_21 = ((String) v6.b);
                v8_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 13:
                v3_24 = ((com.yunke.rpa.uni.UiObject) v6.c);
                int v8_18 = ((String) v6.b);
                v9_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_19 = v8_18;
                break;
            case 14:
                v3_23 = ((String) v6.b);
                v8_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 15:
                v3_23 = ((String) v6.b);
                v8_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v11_5 = 0;
                v4_18 = 1000;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v2_2 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_2);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object N(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.K(v1_5.getShareRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object O(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$f)) {
            v1_1 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$f(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$f) p21);
            com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v2_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$f) p21).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$f) p21).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$f v6 = v1_1;
        Object v3_27;
        Object v0_32;
        long v9_0;
        Object v3_10;
        int v10;
        Object v3_1;
        Object v3_7;
        Object v0_4 = v6.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                Object v3_30 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("分享").w0(1);
                v0_32 = p20;
                v6.a = p20;
                v6.d = 1;
                v9_0 = 0;
                v10 = 1;
                v3_27 = com.yunke.rpa.uni.BySelector.m0(v3_30, 0, v6, 1, 0);
                if (v3_27 != v1_2) {
                    Object v3_31 = ((com.yunke.rpa.uni.UiObject) v3_27);
                    if (v3_31 != null) {
                        v6.a = v0_32;
                        v6.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v3_31, 0, 0, v6, 2, 0) != v1_2) {
                            v3_1 = v0_32;
                            v6.a = v3_1;
                            v6.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                Object v0_3 = v3_1;
                                Object v3_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("分享链接").w0(v10);
                                v6.a = v0_3;
                                v6.d = 4;
                                Object v3_6 = com.yunke.rpa.uni.BySelector.m0(v3_5, 0, v6, 1, 0);
                                if (v3_6 != v1_2) {
                                    v3_7 = v0_3;
                                    v0_4 = v3_6;
                                    Object v0_5 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                    if (v0_5 != null) {
                                        v6.a = v3_7;
                                        v6.d = 7;
                                        if (com.yunke.rpa.uni.UiObject.B(v0_5, 0, 0, v6, 2, 0) != v1_2) {
                                            v3_10 = v3_7;
                                            v6.a = v3_10;
                                            v6.d = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                                v3_10.setShare(kotlin.coroutines.jvm.internal.Boxing.boxInt(v10));
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "分享链接成功");
                                                Object v3_17 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("链接已复制成功，去粘贴分享：").w0(v10);
                                                v6.a = v9_0;
                                                v6.d = 9;
                                                v0_4 = com.yunke.rpa.uni.BySelector.m0(v3_17, 0, v6, 1, 0);
                                                if (v0_4 != v1_2) {
                                                    if (((com.yunke.rpa.uni.UiObject) v0_4) == null) {
                                                    } else {
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v9_0);
                                                        v6.d = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                return v1_2;
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    } else {
                                        Object v3_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("分享给").w0(v10);
                                        v6.a = v9_0;
                                        v6.d = 5;
                                        v0_4 = com.yunke.rpa.uni.BySelector.m0(v3_13, 0, v6, 1, 0);
                                        if (v0_4 != v1_2) {
                                            if (((com.yunke.rpa.uni.UiObject) v0_4) == null) {
                                            } else {
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v9_0);
                                                v6.d = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                                                } else {
                                                    return v1_2;
                                                }
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                return v1_2;
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                Object v3_26 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_27 = v0_4;
                v0_32 = v3_26;
                v9_0 = 0;
                v10 = 1;
                break;
            case 2:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 0;
                v10 = 1;
                break;
            case 3:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 0;
                v10 = 1;
                break;
            case 4:
                v3_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 0;
                v10 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 0;
                v10 = 1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 0;
                v10 = 1;
                break;
            case 7:
                v3_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 0;
                v10 = 1;
                break;
            case 8:
                v3_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 0;
                v10 = 1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object P(com.yunke.repository.model.TiktokGrowUpSettingEntity p18, com.yunke.repository.db.table.AppInstanceModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$g)) {
            v2_1 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$g(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$g) p20);
            Object v3_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$g) p20).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$g) p20).h = (v3_2 - -2147483648);
            }
        }
        String v7_1;
        java.util.List v4_8;
        int v11_5;
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v12_2;
        Object v10_9;
        int v11_7;
        java.util.List v4_6;
        Object v10_10;
        int v11_4;
        int v1_7 = v2_1.f;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_0 = 3;
        String v7_0 = 0;
        switch (v2_1.h) {
            case 0:
                int v1_6;
                kotlin.ResultKt.throwOnFailure(v1_7);
                if (p18.getKeywordSearch() != 1) {
                    v1_6 = 0;
                } else {
                    int v1_44 = p18.getKeywordList();
                    if ((v1_44 != 0) && (v1_44.length() != 0)) {
                        Object v10_20 = p18.getKeywordList();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_20);
                        int v1_2 = kotlin.text.StringsKt.split$default(v10_20, new String[] {","}), 0, 0, 6, 0);
                        java.util.List v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_2, 10));
                        int v1_3 = v1_2.iterator();
                        while (v1_3.hasNext()) {
                            v4_1.add(kotlin.text.StringsKt.trim(((String) v1_3.next())).toString());
                        }
                        int v1_5 = new java.util.ArrayList();
                        java.util.List v4_2 = v4_1.iterator();
                        while (v4_2.hasNext()) {
                            Object v10_4 = v4_2.next();
                            if (((String) v10_4).length() > 0) {
                                v1_5.add(v10_4);
                            }
                        }
                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.f.addAll(v1_5);
                        v1_6 = 1;
                    }
                }
                v2_1.a = this;
                v10_9 = p18;
                v2_1.b = p18;
                v11_4 = p19;
                v2_1.c = p19;
                v2_1.d = v1_6;
                v2_1.h = 1;
                java.util.List v4_5 = this.z(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m, v2_1);
                if (v4_5 != v3_1) {
                    v4_6 = v1_6;
                    v1_7 = v4_5;
                    v12_2 = this;
                    int v1_8 = ((String) v1_7);
                    if ((v1_8 != 0) && (!android.text.TextUtils.isEmpty(v1_8))) {
                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.l = v1_8;
                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.p = 0;
                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.q = "";
                        v2_1.a = v12_2;
                        v2_1.b = v10_9;
                        v2_1.c = v11_4;
                        v2_1.d = v4_6;
                        v2_1.h = 2;
                        if (v12_2.w(v2_1) != v3_1) {
                            v11_5 = v10_9;
                            v10_10 = v11_4;
                            if (v11_5.getDiscoverRecommend() == 1) {
                                v7_0 = 1;
                            }
                            v2_1.a = v12_2;
                            v2_1.b = v10_10;
                            v2_1.c = 0;
                            v2_1.d = v4_6;
                            v2_1.e = v7_0;
                            v2_1.h = 3;
                            if (v12_2.L(v2_1) != v3_1) {
                                v7_1 = v4_6;
                                v4_8 = v7_0;
                                v11_7 = v12_2;
                                int v1_13 = kotlinx.coroutines.Dispatchers.getMain();
                                com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v12_4 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$h(v10_10, 0);
                                v2_1.a = v11_7;
                                v2_1.b = v10_10;
                                v2_1.d = v7_1;
                                v2_1.e = v4_8;
                                v2_1.h = 4;
                                if (kotlinx.coroutines.BuildersKt.withContext(v1_13, v12_4, v2_1) != v3_1) {
                                    v2_1.a = v11_7;
                                    v2_1.b = v10_10;
                                    v2_1.d = v7_1;
                                    v2_1.e = v4_8;
                                    v2_1.h = 5;
                                    if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v2_1) != v3_1) {
                                        v2_1.a = v11_7;
                                        v2_1.b = v10_10;
                                        v2_1.d = v7_1;
                                        v2_1.e = v4_8;
                                        v2_1.h = 6;
                                        v1_7 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v2_1);
                                        if (v1_7 != v3_1) {
                                            if (((Boolean) v1_7).booleanValue()) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                v2_1.a = v11_7;
                                                v2_1.b = v10_10;
                                                v2_1.d = v7_1;
                                                v2_1.e = v4_8;
                                                v2_1.h = 7;
                                                v1_7 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.a.V(v2_1);
                                                if (v1_7 != v3_1) {
                                                    int v1_23 = ((com.yunke.repository.model.TiktokSendActionModel) v1_7);
                                                    if (!android.text.TextUtils.isEmpty(v1_23.getId())) {
                                                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.n = v1_23.getId();
                                                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.o = v1_23.getName();
                                                        v2_1.a = v11_7;
                                                        v2_1.b = v10_10;
                                                        v2_1.d = v7_1;
                                                        v2_1.e = v4_8;
                                                        v2_1.h = 8;
                                                        v1_7 = com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.e(v2_1);
                                                        if (v1_7 != v3_1) {
                                                            if (((Boolean) v1_7).booleanValue()) {
                                                                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_GROW_UP");
                                                                int v1_30 = new java.util.ArrayList();
                                                                if ((v4_8 == null) || (v7_1 == null)) {
                                                                    if (v7_1 == null) {
                                                                        if (v4_8 != null) {
                                                                            v1_30.add(new com.yunke.helper.script.growupnew.GrowUpTask("浏览推荐视频", 0, 2, 0));
                                                                            java.util.List v4_12 = com.yunke.helper.script.Script.a.n();
                                                                            int v5_1 = v1_30.size();
                                                                            StringBuilder v6_2 = new StringBuilder();
                                                                            v6_2.append("生成首页浏览任务列表，共");
                                                                            v6_2.append(v5_1);
                                                                            v6_2.append("个任务");
                                                                            com.yunke.util.j.a(v4_12, v6_2.toString());
                                                                        }
                                                                    } else {
                                                                        java.util.List v4_14 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.f.iterator();
                                                                        while (v4_14.hasNext()) {
                                                                            v1_30.add(new com.yunke.helper.script.growupnew.GrowUpTask("搜索浏览", ((String) v4_14.next())));
                                                                        }
                                                                        java.util.List v4_16 = com.yunke.helper.script.Script.a.n();
                                                                        int v5_4 = v1_30.size();
                                                                        StringBuilder v6_4 = new StringBuilder();
                                                                        v6_4.append("生成搜索浏览任务列表，共");
                                                                        v6_4.append(v5_4);
                                                                        v6_4.append("个任务");
                                                                        com.yunke.util.j.a(v4_16, v6_4.toString());
                                                                    }
                                                                } else {
                                                                    java.util.List v4_18 = kotlin.collections.CollectionsKt.toMutableList(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.f);
                                                                    while (!v4_18.isEmpty()) {
                                                                        String v7_9 = kotlin.collections.CollectionsKt.take(v4_18, kotlin.ranges.RangesKt.coerceAtMost(kotlin.random.Random.Default.nextInt(1, v5_0), v4_18.size()));
                                                                        v4_18.removeAll(v7_9);
                                                                        String v7_10 = v7_9.iterator();
                                                                        while (v7_10.hasNext()) {
                                                                            v1_30.add(new com.yunke.helper.script.growupnew.GrowUpTask("搜索浏览", ((String) v7_10.next())));
                                                                        }
                                                                        v1_30.add(new com.yunke.helper.script.growupnew.GrowUpTask("浏览推荐视频", 0, 2, 0));
                                                                        v5_0 = 3;
                                                                    }
                                                                    java.util.List v4_20 = com.yunke.helper.script.Script.a.n();
                                                                    int v5_8 = v1_30.size();
                                                                    StringBuilder v6_8 = new StringBuilder();
                                                                    v6_8.append("生成混合任务列表，共");
                                                                    v6_8.append(v5_8);
                                                                    v6_8.append("个任务");
                                                                    com.yunke.util.j.a(v4_20, v6_8.toString());
                                                                }
                                                                if (v1_30.isEmpty()) {
                                                                    return "没有生成任务";
                                                                } else {
                                                                    v2_1.a = 0;
                                                                    v2_1.b = 0;
                                                                    v2_1.h = 9;
                                                                    int v1_32 = v11_7.T(v1_30, v10_10, v2_1);
                                                                    if (v1_32 != v3_1) {
                                                                        return v1_32;
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                                return "没有点击首页";
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return "账号为空";
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                                return "未找到主界面";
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
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getTaskId返回的id为空，停止执行");
                        return "获取任务ID失败";
                    }
                } else {
                }
            case 1:
                v4_6 = v2_1.d;
                Object v10_19 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                int v11_16 = ((com.yunke.repository.model.TiktokGrowUpSettingEntity) v2_1.b);
                v12_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v11_4 = v10_19;
                v10_9 = v11_16;
                break;
            case 2:
                v4_6 = v2_1.d;
                v10_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v11_5 = ((com.yunke.repository.model.TiktokGrowUpSettingEntity) v2_1.b);
                v12_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                v4_8 = v2_1.e;
                v7_1 = v2_1.d;
                v10_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v11_7 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 4:
                v4_8 = v2_1.e;
                v7_1 = v2_1.d;
                v10_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v11_7 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 5:
                v4_8 = v2_1.e;
                v7_1 = v2_1.d;
                v10_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v11_7 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 6:
                v4_8 = v2_1.e;
                v7_1 = v2_1.d;
                v10_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v11_7 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 7:
                v4_8 = v2_1.e;
                v7_1 = v2_1.d;
                v10_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v11_7 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 8:
                v4_8 = v2_1.e;
                v7_1 = v2_1.d;
                v10_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v11_7 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_7);
                return v1_7;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object R(com.yunke.repository.model.TiktokGrowUpSettingEntity p6, com.yunke.repository.db.table.AppInstanceModel p7, com.yunke.common.net.entity.TaskEntity p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$i v0_2;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$i)) {
            v0_2 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$i(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$i) p9);
            Object v1_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$i) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$i) p9).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v7_2;
        Throwable v6_2;
        String v9_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.e;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v9_1);
                com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.e.clear();
                com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.f.clear();
                com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.h = 0;
                com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.i = 0;
                com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j.clear();
                com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k.clear();
                com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g = p6;
                if (p8 != null) {
                    Throwable v8_1 = p8.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "data.taskKey");
                    com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m = v8_1;
                }
                if (p6 != null) {
                    Throwable v8_3 = com.yunke.helper.script.Script.a.n();
                    String v9_9 = com.yunke.util.GsonUtils.a.d(p6);
                    StringBuilder v2_2 = new StringBuilder();
                    v2_2.append("TiktokGrowUpSettingEntity=");
                    v2_2.append(v9_9);
                    com.yunke.util.j.a(v8_3, v2_2.toString());
                    try {
                        v0_2.a = this;
                        v0_2.b = "";
                        v0_2.e = 1;
                        v9_1 = this.P(p6, p7, v0_2);
                    } catch (Exception) {
                        v7_2 = this;
                        v6_2 = "";
                        v7_2.J(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m, android.text.TextUtils.isEmpty(v6_2));
                        return v6_2;
                    } catch (Throwable v6_1) {
                        Throwable v8_5 = v6_1;
                        v6_2 = "";
                        v7_2 = this;
                    }
                    if (v9_1 != v1_1) {
                        v7_2 = this;
                        String v9_11 = ((String) v9_1);
                        v6_2 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m;
                        v7_2 = v7_2.J(v6_2, android.text.TextUtils.isEmpty(v9_11));
                        return v9_11;
                    } else {
                        return v1_1;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有执行数据");
                    return "没有执行数据";
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v6_2 = ((String) v0_2.b);
                    v7_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    v9_11 = ((String) v9_1);
                    v6_2 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m;
                    v7_2 = v7_2.J(v6_2, android.text.TextUtils.isEmpty(v9_11));
                    return v9_11;
                }
            }
        } catch (Exception) {
            v7_2.J(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m, android.text.TextUtils.isEmpty(v6_2));
            return v6_2;
        } catch (Throwable v8_5) {
        }
        v7_2.J(com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.m, android.text.TextUtils.isEmpty(v6_2));
        throw v8_5;
    }

    public final Object T(java.util.List p19, com.yunke.repository.db.table.AppInstanceModel p20, kotlin.coroutines.Continuation p21)
    {
        int v1_2;
        String v2_0;
        if (!(p21 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$j)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$j(this, p21);
        } else {
            v1_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$j) p21);
            String v2_14 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$j) p21).h;
            if ((v2_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$j) p21).h = (v2_14 - -2147483648);
                v2_0 = this;
            }
        }
        String v10_0;
        String v12_2;
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v11_1;
        String v10_1;
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v11_2;
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v13_0;
        String v2_8;
        StringBuilder v17_2;
        int v1_1;
        String v0_5;
        String v4_0;
        String v2_13;
        String v0_1;
        int v16_0;
        String v4_2;
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v11_0;
        String v0_4 = v1_2.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_1 = v1_2.h;
        int v5_0 = "任务被中断";
        if (v4_1 == null) {
            kotlin.ResultKt.throwOnFailure(v0_4);
            if (!p19.isEmpty()) {
                String v0_14 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                String v4_3 = p19.size();
                String v10_3 = new StringBuilder();
                v10_3.append("开始执行任务列表，共");
                v10_3.append(v4_3);
                v10_3.append("个任务");
                v0_14.f(v10_3.toString());
                v10_0 = p19.size();
                v13_0 = v2_0;
                v11_0 = 0;
                v0_1 = p19;
                v4_0 = v1_2;
                v1_1 = p20;
                String v12_0 = "";
                if (v11_0 >= v10_0) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("所有任务执行完成");
                    return "";
                } else {
                    String v14_0 = com.yunke.helper.script.Script.a;
                    if (!v14_0.h()) {
                        String v19_1;
                        com.yunke.helper.script.growupnew.GrowUpTask v15_2 = ((com.yunke.helper.script.growupnew.GrowUpTask) v0_1.get(v11_0));
                        String v7_0 = (v11_0 + 1);
                        StringBuilder v8_0 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        String v9_0 = v0_1.size();
                        String v2_2 = v15_2.f();
                        if (v15_2.e().length() <= 0) {
                            v17_2 = v5_0;
                            v19_1 = v14_0;
                        } else {
                            String v12_1 = v15_2.e();
                            v17_2 = v5_0;
                            int v5_2 = new StringBuilder();
                            v19_1 = v14_0;
                            v5_2.append(" - ");
                            v5_2.append(v12_1);
                            v12_0 = v5_2.toString();
                        }
                        int v5_4 = new StringBuilder();
                        v5_4.append("执行第");
                        v5_4.append(v7_0);
                        v5_4.append("/");
                        v5_4.append(v9_0);
                        v5_4.append("个任务：");
                        v5_4.append(v2_2);
                        v5_4.append(v12_0);
                        v8_0.f(v5_4.toString());
                        String v2_4 = v15_2.f();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, "浏览推荐视频")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, "搜索浏览")) {
                                String v2_6 = v19_1.n();
                                String v7_3 = v15_2.f();
                                StringBuilder v8_2 = new StringBuilder();
                                v8_2.append("未知任务类型：");
                                v8_2.append(v7_3);
                                com.yunke.util.j.a(v2_6, v8_2.toString());
                                v12_2 = v0_1;
                                v0_5 = "未知任务类型";
                                v2_8 = v4_0;
                                v4_2 = v10_0;
                                v10_1 = v11_0;
                                String v7_6 = com.yunke.helper.script.Script.a;
                                if (!v7_6.h()) {
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, "成功")) && (v0_5.length() > 0)) {
                                        String v7_7 = v7_6.n();
                                        StringBuilder v8_9 = new StringBuilder();
                                        v8_9.append("任务执行失败：");
                                        v8_9.append(v0_5);
                                        com.yunke.util.j.a(v7_7, v8_9.toString());
                                    }
                                    v2_8.a = v13_0;
                                    v2_8.b = v12_2;
                                    v2_8.c = v1_1;
                                    v2_8.d = v10_1;
                                    v2_8.e = v4_2;
                                    v2_8.h = 3;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v2_8) != v3_0) {
                                        v4_0 = v2_8;
                                        v2_13 = v4_2;
                                        v16_0 = 1;
                                        v0_1 = v12_2;
                                        v11_0 = (v10_1 + 1);
                                        v10_0 = v2_13;
                                        String v9 = v16_0;
                                        v5_0 = v17_2;
                                    }
                                } else {
                                    com.yunke.util.j.a(v7_6.n(), "任务被中断，停止执行");
                                    return v17_2;
                                }
                            } else {
                                String v2_9 = v15_2.e();
                                v4_0.a = v13_0;
                                v4_0.b = v0_1;
                                v4_0.c = v1_1;
                                v4_0.d = v11_0;
                                v4_0.e = v10_0;
                                v4_0.h = 2;
                                String v2_10 = v13_0.o(v2_9, v1_1, v4_0);
                                if (v2_10 != v3_0) {
                                    v11_1 = v1_1;
                                    v1_2 = v4_0;
                                    v4_2 = v10_0;
                                    v10_1 = v11_0;
                                    v12_2 = v0_1;
                                    v0_4 = v2_10;
                                    v0_5 = ((String) v0_4);
                                    v2_8 = v1_2;
                                    v1_1 = v11_1;
                                }
                            }
                        } else {
                            v4_0.a = v13_0;
                            v4_0.b = v0_1;
                            v4_0.c = v1_1;
                            v4_0.d = v11_0;
                            v4_0.e = v10_0;
                            v4_0.h = 1;
                            String v2_12 = v13_0.n(v1_1, v4_0);
                            if (v2_12 != v3_0) {
                                v11_2 = v1_1;
                                v1_2 = v4_0;
                                v4_2 = v10_0;
                                v10_1 = v11_0;
                                v12_2 = v0_1;
                                v0_4 = v2_12;
                                v0_5 = ((String) v0_4);
                                v2_8 = v1_2;
                                v1_1 = v11_2;
                            }
                        }
                    } else {
                        com.yunke.util.j.a(v14_0.n(), "任务被中断，停止执行");
                        return v5_0;
                    }
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("任务列表为空，无需执行");
                return "任务列表为空";
            }
        } else {
            if (v4_1 == 1) {
                v4_2 = v1_2.e;
                v10_1 = v1_2.d;
                v11_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.c);
                v12_2 = ((java.util.List) v1_2.b);
                v13_0 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v17_2 = "任务被中断";
            } else {
                if (v4_1 == 2) {
                    v4_2 = v1_2.e;
                    v10_1 = v1_2.d;
                    v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.c);
                    v12_2 = ((java.util.List) v1_2.b);
                    v13_0 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v1_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    v17_2 = "任务被中断";
                } else {
                    if (v4_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        String v4_8 = v1_2.e;
                        v10_1 = v1_2.d;
                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v11_7 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.c);
                        v12_2 = ((java.util.List) v1_2.b);
                        v13_0 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript) v1_2.a);
                        kotlin.ResultKt.throwOnFailure(v0_4);
                        v2_13 = v4_8;
                        v17_2 = "任务被中断";
                        v16_0 = 1;
                        v4_0 = v1_2;
                        v1_1 = v11_7;
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object k(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.K(v1_5.getCollectRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object l(kotlin.coroutines.Continuation p4)
    {
        if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.b) {
            Boolean v4_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            if (v4_5 != null) {
                if (v4_5.getCommentEnable() == 1) {
                    if (v4_5.getCommentType() == 2) {
                        int v0_2 = v4_5.getCommentContent();
                        if ((v0_2 == 0) || (v0_2.length() == 0)) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.K(v4_5.getCommentRate()));
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object m(String p18, com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$a)) {
            v1_1 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$a(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$a) p20);
            com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v2_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$a) p20).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$a) p20).f = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$a v6 = v1_1;
        String v4_10;
        String v4_1;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_20;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_25;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v11_9;
        String v4_11;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_21;
        int v7_13;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_9;
        String v0_29;
        int v20_1;
        int v14_3;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_1;
        int v12_1;
        String v4_13;
        int v15_0;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_23;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v11_1;
        String v0_2 = v6.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7_6 = 1;
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                String v0_1 = p19.getThirdUserNickname();
                com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_10 = p19.getTitle();
                com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v11_11 = new StringBuilder();
                v11_11.append(v0_1);
                v11_11.append(v3_10);
                String v0_3 = v11_11.toString();
                com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_11 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                if (v3_11 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_11);
                    if ((v3_11.getDmSkipReplied() == 1) && (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.e.contains(v0_3))) {
                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        v6.f = 1;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
                            v6.f = 2;
                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("发送过私信", v6) != v1_2) {
                            } else {
                                return v1_2;
                            }
                        }
                    }
                }
                com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_15 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.e;
                if (v3_15.contains(v0_3)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送私信，不过滤");
                } else {
                    v3_15.add(v0_3);
                }
                String v0_6 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                if (v0_6 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                    if (v0_6.getDmSkipEnterprise() == 1) {
                        String v0_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("抖音号：").w0(1);
                        v3_9 = p18;
                        v6.a = p18;
                        v11_9 = p19;
                        v6.b = p19;
                        v20_1 = 1;
                        v6.f = 3;
                        v0_2 = v0_11.l0(2000, v6);
                        if (v0_2 != v1_2) {
                            if (((com.yunke.rpa.uni.UiObject) v0_2) != null) {
                                v6.a = v3_9;
                                v6.b = v11_9;
                                v6.f = 6;
                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                    v11_1 = v3_9;
                                    v3_1 = v11_9;
                                    v6.a = v11_1;
                                    v6.b = v3_1;
                                    v6.f = 7;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备给联系人发送私信", v6) != v1_2) {
                                        v6.a = v11_1;
                                        v6.b = v3_1;
                                        v6.f = 8;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                            v6.a = v11_1;
                                            v6.b = v3_1;
                                            v6.f = 9;
                                            v0_2 = com.yunke.helper.script.util.TiktokScriptUtil.a.x(v6);
                                            if (v0_2 != v1_2) {
                                                if (((Boolean) v0_2).booleanValue()) {
                                                    v6.a = v11_1;
                                                    v6.b = v3_1;
                                                    v6.f = 10;
                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v1_2) {
                                                        int v7_8 = v20_1;
                                                        String v0_27 = com.yunke.rpa.api.By.a.q("EditText").r(v7_8).w0(v7_8);
                                                        v6.a = v11_1;
                                                        v6.b = v3_1;
                                                        v6.f = 11;
                                                        v0_2 = v0_27.l0(2000, v6);
                                                        if (v0_2 != v1_2) {
                                                            String v0_28 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                            if (v0_28 != null) {
                                                                v7_6 = 1;
                                                                v3_20 = v0_28;
                                                                v0_29 = v3_1;
                                                                String v4_6 = com.yunke.helper.script.Script.a.n();
                                                                if (v3_20 == null) {
                                                                    v7_6 = 0;
                                                                }
                                                                int v14_2 = new StringBuilder();
                                                                v14_2.append("checkContacts eitNode =");
                                                                v14_2.append(v7_6);
                                                                v14_2.append(" ");
                                                                com.yunke.util.j.a(v4_6, v14_2.toString());
                                                                if (v3_20 != null) {
                                                                    v6.a = v11_1;
                                                                    v6.b = v0_29;
                                                                    v6.c = v3_20;
                                                                    v6.f = 13;
                                                                    v14_3 = 2;
                                                                    v12_1 = 0;
                                                                    v15_0 = 1;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_20, 0, 0, v6, 2, 0) != v1_2) {
                                                                        v4_10 = v0_29;
                                                                        v6.a = v11_1;
                                                                        v6.b = v4_10;
                                                                        v6.c = v3_20;
                                                                        v6.f = 14;
                                                                        v7_13 = 800;
                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(800, v6) != v1_2) {
                                                                            v3_20.K0(v11_1, 0);
                                                                            v6.a = v11_1;
                                                                            v6.b = v4_10;
                                                                            v6.c = v12_1;
                                                                            v6.f = 15;
                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v7_13, v6) != v1_2) {
                                                                                v3_23 = v4_10;
                                                                                v4_11 = v11_1;
                                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, v14_3, v12_1);
                                                                                v6.a = v4_11;
                                                                                v6.b = v3_23;
                                                                                v6.f = 16;
                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v7_13, v6) != v1_2) {
                                                                                    String v0_45 = com.yunke.rpa.api.By.a.q("ImageView").v("发送").r(v15_0);
                                                                                    v6.a = v4_11;
                                                                                    v6.b = v3_23;
                                                                                    v6.f = 17;
                                                                                    v0_2 = v0_45.l0(2000, v6);
                                                                                    if (v0_2 != v1_2) {
                                                                                        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v11_14 = v3_23;
                                                                                        String v13 = v4_11;
                                                                                        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_27 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                                                        if (v3_27 != null) {
                                                                                            if ((!v3_27.isClickable()) || (!v3_27.isEnabled())) {
                                                                                                v6.a = v13;
                                                                                                v6.b = v11_14;
                                                                                                v6.f = 18;
                                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_27, 0, 0, v6, 2, 0) != v1_2) {
                                                                                                    v3_25 = v11_14;
                                                                                                    v4_13 = v13;
                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode clicks=");
                                                                                                    int v5_10 = new StringBuilder();
                                                                                                    v5_10.append("发送私信\"");
                                                                                                    v5_10.append(v4_13);
                                                                                                    v5_10.append("\"完成");
                                                                                                    int v5_11 = v5_10.toString();
                                                                                                    v6.a = v4_13;
                                                                                                    v6.b = v3_25;
                                                                                                    v6.f = 19;
                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v5_11, v6) != v1_2) {
                                                                                                        v3_25.setDmContent(v4_13);
                                                                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, v14_3, v12_1);
                                                                                                        v6.a = v12_1;
                                                                                                        v6.b = v12_1;
                                                                                                        v6.f = 20;
                                                                                                        v3_21 = 1000;
                                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                                                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, v14_3, v12_1);
                                                                                                            v6.f = 21;
                                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v3_21, v6) != v1_2) {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v15_0);
                                                                                                            } else {
                                                                                                                return v1_2;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v1_2;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v1_2;
                                                                                                    }
                                                                                                } else {
                                                                                                    return v1_2;
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.rpa.uni.UiObject.u(v3_27, 0, 0, v14_3, v12_1);
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode click=");
                                                                                                v3_25 = v11_14;
                                                                                                v4_13 = v13;
                                                                                            }
                                                                                        } else {
                                                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, v14_3, v12_1);
                                                                                            String v0_65 = com.yunke.helper.script.Script.a.n();
                                                                                            String v1_5 = new StringBuilder();
                                                                                            v1_5.append("privateLetterSendNode =");
                                                                                            v1_5.append(0);
                                                                                            v1_5.append(" ");
                                                                                            com.yunke.util.j.a(v0_65, v1_5.toString());
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                        }
                                                                                    } else {
                                                                                        return v1_2;
                                                                                    }
                                                                                } else {
                                                                                    return v1_2;
                                                                                }
                                                                            } else {
                                                                                return v1_2;
                                                                            }
                                                                        } else {
                                                                            return v1_2;
                                                                        }
                                                                    } else {
                                                                        return v1_2;
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                v7_6 = 1;
                                                                String v0_33 = com.yunke.rpa.api.By.a.q("EditText").r0("输入你的问题").r(1);
                                                                v6.a = v11_1;
                                                                v6.b = v3_1;
                                                                v6.f = 12;
                                                                v0_2 = v0_33.l0(2000, v6);
                                                                if (v0_2 != v1_2) {
                                                                    v4_1 = v11_1;
                                                                    v3_20 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                                    v0_29 = v3_1;
                                                                    v11_1 = v4_1;
                                                                } else {
                                                                    return v1_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                return v1_2;
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v6.a = 0;
                                v6.b = 0;
                                v6.f = 4;
                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到抖音号，返回");
                                    v6.f = 5;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("过滤跳过企业号/V作者", v6) != v1_2) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            }
                        }
                    }
                }
                v3_9 = p18;
                v11_9 = p19;
                v20_1 = 1;
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v3_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v11_8 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v11_9 = v3_8;
                v3_9 = v11_8;
                v20_1 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_1 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
            case 6:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_1 = 1;
                break;
            case 7:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_1 = 1;
                break;
            case 8:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_1 = 1;
                break;
            case 9:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_1 = 1;
                break;
            case 10:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v20_1 = 1;
                break;
            case 11:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 12:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v4_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 13:
                v3_20 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_3 = 2;
                v15_0 = 1;
                v12_1 = 0;
                break;
            case 14:
                v3_20 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v4_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v11_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_3 = 2;
                v15_0 = 1;
                v12_1 = 0;
                v7_13 = 800;
                break;
            case 15:
                v3_23 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v4_11 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_3 = 2;
                v15_0 = 1;
                v12_1 = 0;
                v7_13 = 800;
                break;
            case 16:
                v3_23 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v4_11 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_3 = 2;
                v15_0 = 1;
                v12_1 = 0;
                break;
            case 17:
                v3_23 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v4_11 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_3 = 2;
                v15_0 = 1;
                v12_1 = 0;
                break;
            case 18:
                v3_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v4_13 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_3 = 2;
                v15_0 = 1;
                v12_1 = 0;
                break;
            case 19:
                v3_25 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.b);
                v4_13 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_3 = 2;
                v15_0 = 1;
                v12_1 = 0;
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v12_1 = 0;
                v3_21 = 1000;
                v14_3 = 2;
                v15_0 = 1;
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_0 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v15_0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object p(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.K(v1_5.getFollowAfterInteractRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object q(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.K(v1_5.getLiveFollowRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object r(kotlin.coroutines.Continuation p3)
    {
        if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.b) {
            Integer v3_5 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
            if (v3_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.random.Random.Default.nextInt(1, (v3_5.getLiveLikeWave() + 1)));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
        }
    }

    public final Object s(kotlin.coroutines.Continuation p3)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.random.Random.Default.nextInt(5, 20));
    }

    public final Object t(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p18, com.yunke.rpa.uni.UiObject p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$d)) {
            v1_1 = new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$d(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$d) p20);
            com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript v2_2 = ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$d) p20).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$d) p20).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$d v6 = v1_1;
        Object v3_5;
        int v12;
        Object v3_6;
        int v0_26;
        Object v3_2;
        Object v10_0;
        int v0_9 = v6.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_9);
                v0_26 = p18;
                v6.a = p18;
                v6.d = 1;
                v12 = 1;
                if (com.yunke.rpa.uni.UiObject.B(p19, 0, 0, v6, 2, 0) != v1_2) {
                    v6.a = v0_26;
                    v6.d = 2;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1500, v6) != v1_2) {
                        v3_2 = v0_26;
                        int v0_30 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注").r(v12);
                        v6.a = v3_2;
                        v6.d = 3;
                        v0_9 = v0_30.l0(1000, v6);
                        if (v0_9 != v1_2) {
                            int v0_31 = ((com.yunke.rpa.uni.UiObject) v0_9);
                            if (v0_31 == 0) {
                                int v0_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("回关").r(v12);
                                v6.a = v3_2;
                                v6.d = 6;
                                v0_9 = v0_8.l0(1000, v6);
                                if (v0_9 != v1_2) {
                                    v10_0 = v3_2;
                                    Object v3_4 = ((com.yunke.rpa.uni.UiObject) v0_9);
                                    if (v3_4 == null) {
                                        v3_5 = 0;
                                        v6.a = v3_5;
                                        v6.d = 9;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v3_5);
                                            v6.d = 10;
                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12);
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        if ((!v3_4.isClickable()) || (!v3_4.isEnabled())) {
                                            v6.a = v10_0;
                                            v6.d = 7;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_4, 0, 0, v6, 2, 0) != v1_2) {
                                                v3_6 = v10_0;
                                                v10_0 = v3_6;
                                                v10_0.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(v12));
                                                v3_5 = 0;
                                                v6.a = 0;
                                                v6.d = 8;
                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("关注联系人", v6) != v1_2) {
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v3_4, 0, 0, 2, 0);
                                        }
                                    }
                                } else {
                                }
                            } else {
                                if ((!v0_31.isClickable()) || (!v0_31.isEnabled())) {
                                    v6.a = v3_2;
                                    v6.d = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v0_31, 0, 0, v6, 3, 0) != v1_2) {
                                        v3_2.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(v12));
                                        v6.a = v3_2;
                                        v6.d = 5;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("关注联系人", v6) != v1_2) {
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    v0_31.s();
                                }
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                Object v3_16 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v0_26 = v3_16;
                v12 = 1;
                break;
            case 2:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                break;
            case 3:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                break;
            case 4:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                break;
            case 5:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                break;
            case 6:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                break;
            case 7:
                v3_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                v3_5 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_9);
                v12 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object u(boolean p11, kotlin.coroutines.Continuation p12)
    {
        java.util.List v12_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
        if (v12_0 != null) {
            java.util.List v12_5;
            int v0_7;
            if (p11 == 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_0);
                java.util.List v12_30 = v12_0.getDmContent();
                int v4_0 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                if (v4_0.getDmType() != 3) {
                    if (v12_30 == null) {
                        v12_5 = new java.util.ArrayList();
                    } else {
                        if (v12_30.length() != 0) {
                            java.util.List v12_19 = kotlin.text.StringsKt.split$default(v12_30, new String[] {"\n"}), 0, 0, 6, 0);
                            Object v2_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_19, 10));
                            java.util.List v12_20 = v12_19.iterator();
                            while (v12_20.hasNext()) {
                                v2_10.add(kotlin.text.StringsKt.trim(((String) v12_20.next())).toString());
                            }
                            java.util.List v12_22 = new java.util.ArrayList();
                            int v0_19 = v2_10.iterator();
                            while (v0_19.hasNext()) {
                                Object v2_13 = v0_19.next();
                                if (((String) v2_13).length() > 0) {
                                    v12_22.add(v2_13);
                                }
                            }
                            v12_5 = kotlin.collections.CollectionsKt.toMutableList(v12_22);
                        } else {
                        }
                    }
                    v0_7 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.i;
                } else {
                    if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k.isEmpty()) {
                        int v11_13 = (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.i % com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k.size());
                        java.util.List v12_28 = ((String) com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k.get(v11_13));
                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.i = ((v11_13 + 1) % com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.k.size());
                        return v12_28;
                    } else {
                        return "";
                    }
                }
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_0);
                int v4_6 = v12_0.getCommentContent();
                java.util.List v12_29 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.g;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_29);
                if (v12_29.getCommentType() != 3) {
                    if (v4_6 == 0) {
                        v12_5 = new java.util.ArrayList();
                    } else {
                        if (v4_6.length() != 0) {
                            java.util.List v12_1 = kotlin.text.StringsKt.split$default(v4_6, new String[] {"\n"}), 0, 0, 6, 0);
                            Object v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_1, 10));
                            java.util.List v12_2 = v12_1.iterator();
                            while (v12_2.hasNext()) {
                                v2_1.add(kotlin.text.StringsKt.trim(((String) v12_2.next())).toString());
                            }
                            java.util.List v12_4 = new java.util.ArrayList();
                            int v0_2 = v2_1.iterator();
                            while (v0_2.hasNext()) {
                                Object v2_3 = v0_2.next();
                                if (((String) v2_3).length() > 0) {
                                    v12_4.add(v2_3);
                                }
                            }
                            v12_5 = kotlin.collections.CollectionsKt.toMutableList(v12_4);
                        } else {
                        }
                    }
                    v0_7 = com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.h;
                } else {
                    if (!com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j.isEmpty()) {
                        int v11_4 = (com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.h % com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j.size());
                        java.util.List v12_16 = ((String) com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j.get(v11_4));
                        com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.h = ((v11_4 + 1) % com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.j.size());
                        return v12_16;
                    } else {
                        return "";
                    }
                }
            }
            Object v2_5 = new java.util.ArrayList();
            java.util.List v12_7 = v12_5.iterator();
            while (v12_7.hasNext()) {
                int v3_5 = v12_7.next();
                if (((String) v3_5).length() > 0) {
                    v2_5.add(v3_5);
                }
            }
            if (!v2_5.isEmpty()) {
                int v0_8 = (v0_7 % v2_5.size());
                java.util.List v12_11 = ((String) v2_5.get(v0_8));
                int v0_10 = ((v0_8 + 1) % v2_5.size());
                if (p11 == 0) {
                    com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.i = v0_10;
                    return v12_11;
                } else {
                    com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript.h = v0_10;
                    return v12_11;
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final String v()
    {
        try {
            String v0_3 = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "currentDate.format(dateFormatter)");
            return v0_3;
        } catch (Exception) {
            return "";
        }
    }

    public final Object w(kotlin.coroutines.Continuation p1)
    {
        this.x(0);
        return kotlin.Unit.INSTANCE;
    }

    public final Object z(String p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.growupnew.TiktokGrowUpBaseScript$getTaskId$2(p4, 0), p5);
    }
}
