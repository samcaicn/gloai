package com.yunke.helper.script.growupnew;
public final class WeChatGrowUpBaseScript {
    public static final com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript a = None;
    private static final boolean b = False;
    private static final String c = "浏览推荐视频";
    private static final String d = "搜索浏览";
    private static final String e = "直播浏览";
    private static final java.util.List f;
    private static final java.util.List g;
    private static com.yunke.repository.model.TiktokGrowUpSettingEntity h;
    private static int i;
    private static int j;
    private static java.util.List k;
    private static java.util.List l;
    private static String m;
    private static String n;
    private static String o;
    private static String p;
    private static boolean q;
    private static String r;
    public static final int s;

    static WeChatGrowUpBaseScript()
    {
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript();
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.m = "";
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n = "";
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.o = "";
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.p = "";
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.r = "";
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.s = 8;
        return;
    }

    private WeChatGrowUpBaseScript()
    {
        return;
    }

    private final void A(int p10)
    {
        kotlin.jvm.internal.Ref$IntRef v0_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.getDmType() != 2) {
                kotlin.jvm.internal.Ref$IntRef v0_9 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                if (v0_9.getCommentType() != 2) {
                    kotlin.jvm.internal.Ref$IntRef v0_4;
                    kotlin.jvm.internal.Ref$IntRef v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                    String v2_0 = 0;
                    if (v0_2.getDmType() != 3) {
                        v0_4 = 0;
                    } else {
                        v0_4 = 1;
                    }
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$getMsgList$2 v1_1;
                    String v4_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                    if (v4_0.getCommentType() != 3) {
                        v1_1 = 0;
                    } else {
                        v1_1 = 1;
                    }
                    if (((v0_4 != null) && (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l.isEmpty())) || ((v1_1 != null) && (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k.isEmpty()))) {
                        v2_0 = 1;
                    }
                    String v4_7 = com.yunke.helper.script.Script.a.n();
                    String v5_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l.size();
                    int v6_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k.size();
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
                        v10_2.put("executeStatId", com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.m);
                        com.yunke.common.net.d.witchNewWxz().g2(v10_2).enqueue(new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$getMsgList$2(v0_10));
                    }
                }
            }
        }
        return;
    }

    static synthetic void B(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.A(p1);
        return;
    }

    private final void S(String p4, boolean p5)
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

    private final boolean T(int p5)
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

    private final Object U(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object Y(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p0, com.yunke.repository.model.TiktokGrowUpSettingEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.X(p1, p2, p3);
    }

    public static final synthetic Object a(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p(p1, p2);
    }

    public static synthetic Object a0(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p1, com.yunke.repository.model.TiktokGrowUpSettingEntity p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.Z(p2, p3, p4, p5);
    }

    public static final synthetic Object b(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.q(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.r(p1, p2, p3);
    }

    public static synthetic Object c0(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p0, java.util.List p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.b0(p1, p2, p3);
    }

    public static final synthetic java.util.List d()
    {
        return com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k;
    }

    public static final synthetic java.util.List e()
    {
        return com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l;
    }

    public static final synthetic com.yunke.repository.model.TiktokGrowUpSettingEntity f()
    {
        return com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
    }

    public static final synthetic void g(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p0, int p1)
    {
        p0.A(p1);
        return;
    }

    public static final synthetic String h()
    {
        return com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.r;
    }

    public static final synthetic Object i(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.U(p1);
    }

    public static final synthetic void j(boolean p0)
    {
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.q = p0;
        return;
    }

    public static final synthetic void k(String p0)
    {
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.r = p0;
        return;
    }

    private final Object p(com.yunke.repository.db.table.AppInstanceModel p7, kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$c)) {
            v0_2 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$c(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$c) p8);
            StringBuilder v1_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$c) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$c) p8).d = (v1_2 - -2147483648);
            }
        }
        Object v8_1 = v0_2.b;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v8_1);
                v0_2.a = p7;
                v0_2.d = 1;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("开始执行首页浏览任务", v0_2) != v1_1) {
                    if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h != null) {
                        int v2_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
                        int v2_3 = v2_2.getDiscoverVideoViewCount();
                        v0_2.a = 0;
                        v0_2.d = 2;
                        v8_1 = com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.a.n(p7, v2_3, v0_2);
                        if (v8_1 == v1_1) {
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
                    p7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v8_1);
                } else {
                    if (v2_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v8_1);
                    }
                }
            }
        } catch (boolean v7_9) {
            Object v8_9 = com.yunke.helper.script.Script.a.n();
            String v0_6 = v7_9.getMessage();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("执行首页浏览任务异常：");
            v1_5.append(v0_6);
            com.yunke.util.j.c(v8_9, v1_5.toString());
            boolean v7_10 = v7_9.getMessage();
            Object v8_11 = new StringBuilder();
            v8_11.append("执行异常：");
            v8_11.append(v7_10);
            return v8_11.toString();
        }
        Object v8_7 = ((String) v8_1);
        boolean v7_5 = com.yunke.helper.script.Script.a.n();
        String v0_4 = new StringBuilder();
        v0_4.append("首页任务返回");
        v0_4.append(v8_7);
        com.yunke.util.j.a(v7_5, v0_4.toString());
        if (v8_7.length() != 0) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_7, "成功")) {
                return v8_7;
            }
        } else {
        }
        return "";
    }

    private final Object q(com.yunke.repository.db.table.AppInstanceModel p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$d)) {
            v0_2 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$d(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$d) p7);
            StringBuilder v1_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$d) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$d) p7).d = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.b;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v2_0 = v0_2.d;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.a = p6;
                v0_2.d = 1;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("开始执行直播浏览任务", v0_2) != v1_1) {
                    Object v7_4 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                    if (v7_4 != null) {
                        Object v7_7;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4);
                        if (v7_4.getDiscoverVideoViewCount() <= 0) {
                            Object v7_6 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_6);
                            v7_7 = v7_6.getKeywordViewCount();
                        } else {
                            Object v7_8 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_8);
                            v7_7 = v7_8.getDiscoverVideoViewCount();
                        }
                        v0_2.a = 0;
                        v0_2.d = 2;
                        v7_1 = com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.a.p(p6, v7_7, v0_2);
                        if (v7_1 == v1_1) {
                            return v1_1;
                        }
                    } else {
                        return "设置模型为空";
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
        } catch (String v6_12) {
            Object v7_12 = com.yunke.helper.script.Script.a.n();
            String v0_7 = v6_12.getMessage();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("执行直播浏览任务异常：");
            v1_5.append(v0_7);
            com.yunke.util.j.c(v7_12, v1_5.toString());
            String v6_13 = v6_12.getMessage();
            Object v7_14 = new StringBuilder();
            v7_14.append("执行异常：");
            v7_14.append(v6_13);
            return v7_14.toString();
        }
        Object v7_10 = ((String) v7_1);
        String v6_8 = com.yunke.helper.script.Script.a.n();
        String v0_4 = new StringBuilder();
        v0_4.append("直播浏览任务返回");
        v0_4.append(v7_10);
        com.yunke.util.j.a(v6_8, v0_4.toString());
        if (v7_10.length() != 0) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_10, "成功")) {
                return v7_10;
            }
        } else {
        }
        return "";
    }

    private final Object r(String p7, com.yunke.repository.db.table.AppInstanceModel p8, kotlin.coroutines.Continuation p9)
    {
        StringBuilder v0_2;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$e)) {
            v0_2 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$e(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$e) p9);
            String v1_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$e) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$e) p9).e = (v1_2 - -2147483648);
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
                        int v2_4 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                        int v2_6 = v2_4.getKeywordViewCount();
                        v0_2.a = 0;
                        v0_2.b = 0;
                        v0_2.e = 2;
                        v9_1 = com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.a.o(p7, p8, v2_6, v0_2);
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
        } catch (String v7_11) {
            StringBuilder v8_7 = com.yunke.helper.script.Script.a.n();
            String v9_7 = v7_11.getMessage();
            StringBuilder v0_6 = new StringBuilder();
            v0_6.append("执行搜索浏览任务异常：");
            v0_6.append(v9_7);
            com.yunke.util.j.c(v8_7, v0_6.toString());
            String v7_12 = v7_11.getMessage();
            StringBuilder v8_9 = new StringBuilder();
            v8_9.append("执行异常：");
            v8_9.append(v7_12);
            return v8_9.toString();
        }
        String v9_6 = ((String) v9_1);
        String v7_9 = com.yunke.helper.script.Script.a.n();
        StringBuilder v8_4 = new StringBuilder();
        v8_4.append("搜索任务返回");
        v8_4.append(v9_6);
        com.yunke.util.j.a(v7_9, v8_4.toString());
        if (android.text.TextUtils.isEmpty(v9_6)) {
            return v9_6;
        } else {
            return "搜索失败";
        }
    }

    public final Object C(String p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$getTaskId$2(p4, 0), p5);
    }

    public final Object D(kotlin.coroutines.Continuation p18)
    {
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v0_1 = new com.yunke.repository.model.TiktokGrowUpTaskLogItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
        v0_1.setExecutorThirdUserId(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.o);
        v0_1.setExecutorThirdUserNickname(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.p);
        v0_1.setContentType("1");
        return v0_1;
    }

    public final Object E(kotlin.coroutines.Continuation p13)
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n)) {
            com.yunke.repository.model.TiktokGrowUpTaskLogModel v2_0 = new com.yunke.repository.model.TiktokGrowUpTaskLogModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
            v2_0.setId(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.m);
            v2_0.setPlatform("wechat");
            v2_0.setSource(kotlin.coroutines.jvm.internal.Boxing.boxInt(2));
            v2_0.setTaskKey(v2_0.getTaskKey());
            v2_0.setExecuteDate(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.y());
            return v2_0;
        } else {
            com.yunke.repository.model.TiktokGrowUpTaskLogModel v1_1 = new com.yunke.repository.model.TiktokGrowUpTaskLogModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
            v1_1.setId(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.m);
            v1_1.setPlatform("wechat");
            v1_1.setSource(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
            v1_1.setExecuteDate(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.y());
            return v1_1;
        }
    }

    public final Object F(kotlin.coroutines.Continuation p9)
    {
        kotlin.jvm.internal.Ref$ObjectRef v0_9;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$g)) {
            v0_9 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$g(this, p9);
        } else {
            v0_9 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$g) p9);
            kotlin.jvm.internal.Ref$IntRef v1_8 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$g) p9).c;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$g) p9).c = (v1_8 - -2147483648);
            }
        }
        String v9_2 = v0_9.a;
        kotlin.jvm.internal.Ref$IntRef v1_6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_9.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_2);
            v0_9.c = 1;
            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v0_9) == v1_6) {
                return v1_6;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v9_2);
            }
        }
        kotlin.jvm.internal.Ref$IntRef v1_7 = 0;
        String v9_16 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(com.yunke.rpa.uni.UiObject v3_4), 0, 1, 0);
        if (v9_16 != null) {
            if (!v9_16.isEmpty()) {
                String v9_19;
                kotlin.jvm.internal.Ref$IntRef v4_7 = com.yunke.helper.script.Script.a.n();
                int v5_4 = v9_16.size();
                int v6_3 = new StringBuilder();
                v6_3.append("rvBase==");
                v6_3.append(v5_4);
                com.yunke.util.j.a(v4_7, v6_3.toString());
                if (v9_16.size() != 1) {
                    String v9_17 = v9_16.iterator();
                    if (v9_17.hasNext()) {
                        v1_7 = v9_17.next();
                        if (v9_17.hasNext()) {
                            kotlin.jvm.internal.Ref$IntRef v4_14 = ((com.yunke.rpa.uni.UiObject) v1_7).l().top;
                            do {
                                int v5_6 = v9_17.next();
                                int v6_7 = ((com.yunke.rpa.uni.UiObject) v5_6).l().top;
                                if (v4_14 < v6_7) {
                                    v1_7 = v5_6;
                                    v4_14 = v6_7;
                                }
                            } while(v9_17.hasNext());
                        }
                    }
                    v9_19 = ((com.yunke.rpa.uni.UiObject) v1_7);
                    if (v9_19 == null) {
                        return "";
                    }
                } else {
                    v9_19 = ((com.yunke.rpa.uni.UiObject) v9_16.get(0));
                }
                kotlin.jvm.internal.Ref$IntRef v1_1 = com.yunke.helper.script.Script.a.n();
                kotlin.jvm.internal.Ref$IntRef v4_0 = v9_19.R();
                int v5_1 = new StringBuilder();
                v5_1.append("rv==");
                v5_1.append(v4_0);
                com.yunke.util.j.a(v1_1, v5_1.toString());
                if (v9_19.p() > 0) {
                    String v9_1 = v9_19.o(0);
                    if (v9_1 != null) {
                        String v9_3 = v9_1.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
                        if ((v9_3 != null) && (!v9_3.isEmpty())) {
                            kotlin.jvm.internal.Ref$ObjectRef v0_6 = new kotlin.jvm.internal.Ref$ObjectRef();
                            kotlin.jvm.internal.Ref$IntRef v1_5 = new kotlin.jvm.internal.Ref$IntRef();
                            v1_5.element = 2147483647;
                            kotlin.jvm.internal.Ref$IntRef v4_3 = new kotlin.jvm.internal.Ref$IntRef();
                            v4_3.element = 2147483647;
                            String v9_4 = v9_3.iterator();
                            while (v9_4.hasNext()) {
                                com.yunke.rpa.uni.UiObject v3_3 = ((com.yunke.rpa.uni.UiObject) v9_4.next());
                                int v5_2 = v3_3.l();
                                int v6_1 = v5_2.top;
                                int v5_3 = v5_2.left;
                                int v7_0 = v1_5.element;
                                if ((v6_1 < v7_0) || ((v6_1 == v7_0) && (v5_3 < v4_3.element))) {
                                    v1_5.element = v6_1;
                                    v4_3.element = v5_3;
                                    v0_6.element = v3_3;
                                }
                            }
                            String v9_6 = ((com.yunke.rpa.uni.UiObject) v0_6.element);
                            if (v9_6 != null) {
                                String v9_7 = v9_6.Q0();
                                if (v9_7 != null) {
                                    String v9_8 = v9_7.toString();
                                    if (v9_8 != null) {
                                        return v9_8;
                                    }
                                }
                            }
                        }
                        return "";
                    } else {
                        return "";
                    }
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final Object G(kotlin.coroutines.Continuation p3)
    {
        Boolean v3_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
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

    public final Object H(String p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$h v0_2;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$h)) {
            v0_2 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$h(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$h) p9);
            Object v1_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$h) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$h) p9).d = (v1_2 - -2147483648);
            }
        }
        Object v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.a = p8;
            v0_2.d = 1;
            v9_1 = com.yunke.helper.script.util.WechatScriptUtil.a.e0(v0_2);
            if (v9_1 != v1_1) {
                if (!((Boolean) v9_1).booleanValue()) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "----当前已经到达首页-----111");
                    v0_2.a = p8;
                    v0_2.d = 2;
                    v9_1 = com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.a.r(v0_2);
                    if (v9_1 != v1_1) {
                        if (!android.text.TextUtils.isEmpty(((CharSequence) v9_1))) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            if ((p8 != null) && (!android.text.TextUtils.isEmpty(p8))) {
                                v0_2.a = p8;
                                v0_2.d = 3;
                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1500, v0_2) != v1_1) {
                                    v0_2.a = 0;
                                    v0_2.d = 4;
                                    if (com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.a.q(p8, v0_2) == v1_1) {
                                        return v1_1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p8 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    p8 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 == 3) {
                        p8 = ((String) v0_2.a);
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
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object I(String p18, kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$i)) {
            v1_1 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$i(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$i) p19);
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v2_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$i) p19).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$i) p19).g = (v2_2 - -2147483648);
            }
        }
        int v4_1;
        kotlin.Unit v12_5;
        String v13_1;
        kotlin.Unit v0_6;
        kotlin.Unit v12_7;
        Object v16_0;
        kotlin.Unit v0_2 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.g;
        int v5_0 = 4;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_2);
            v0_6 = p18;
            v4_1 = 0;
            v1_1.a = v0_6;
            v1_1.b = 0;
            v1_1.c = 0;
            v1_1.d = v4_1;
            v1_1.g = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                v12_7 = v0_6;
                kotlin.Unit v0_1 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v12_7);
                v1_1.a = v12_7;
                v1_1.d = v4_1;
                v1_1.g = 2;
                v0_2 = v0_1.l0(1000, v1_1);
                if (v0_2 != v3_0) {
                    String v13_0 = v12_7;
                    kotlin.Unit v0_3 = ((com.yunke.rpa.uni.UiObject) v0_2);
                    kotlin.Unit v12_2 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").v("私信按钮");
                    v1_1.a = v13_0;
                    v1_1.b = v0_3;
                    v1_1.d = v4_1;
                    v1_1.g = 3;
                    kotlin.Unit v12_3 = v12_2.l0(1000, v1_1);
                    if (v12_3 != v3_0) {
                        v16_0 = v13_0;
                        v13_1 = v0_3;
                        v0_2 = v12_3;
                        kotlin.Unit v12_4 = v16_0;
                        kotlin.Unit v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2);
                        if ((v13_1 != null) && (v0_4 == null)) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            com.yunke.rpa.api.By.a.f();
                            v1_1.a = v12_4;
                            v1_1.b = v13_1;
                            v1_1.c = v0_4;
                            v1_1.d = v4_1;
                            v1_1.g = v5_0;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                v12_5 = v0_4;
                                v0_6 = v12_4;
                                String v13_5;
                                Object v14_7 = com.yunke.helper.script.Script.a.n();
                                if (v13_1 != null) {
                                    v13_5 = 0;
                                } else {
                                    v13_5 = 1;
                                }
                                int v15;
                                if (v12_5 != null) {
                                    v15 = 0;
                                } else {
                                    v15 = 1;
                                }
                                int v5_2 = new StringBuilder();
                                v5_2.append(v13_5);
                                v5_2.append("---");
                                v5_2.append(v15);
                                com.yunke.util.j.a(v14_7, v5_2.toString());
                                if (v12_5 == null) {
                                    v4_1++;
                                    if (v4_1 < 6) {
                                        v5_0 = 4;
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                    return kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_1.d;
                v12_7 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
            } else {
                if (v4_0 == 2) {
                    v4_1 = v1_1.d;
                    v12_7 = ((String) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                } else {
                    if (v4_0 == 3) {
                        v4_1 = v1_1.d;
                        kotlin.Unit v12_10 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                        String v13_3 = ((String) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_2);
                        v16_0 = v13_3;
                        v13_1 = v12_10;
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_1 = v1_1.d;
                            v12_5 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                            v13_1 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                            Object v14_5 = ((String) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_2);
                            v0_6 = v14_5;
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object J(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$j)) {
            v0_2 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$j(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$j) p13);
            Object v1_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$j) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$j) p13).e = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        String v9_1;
        kotlin.Unit v13_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v2_1 = 0;
            v0_2.b = 0;
            v0_2.a = v2_1;
            v0_2.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                kotlin.Unit v13_11 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").v("私信按钮");
                v0_2.a = v2_1;
                v0_2.e = 2;
                v13_1 = v13_11.l0(1000, v0_2);
                if (v13_1 != v1_1) {
                    v9_1 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v9_1 != null) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.rpa.api.By.a.f();
                        v0_2.b = v9_1;
                        v0_2.a = v2_1;
                        v0_2.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_1 = v0_2.a;
                        v9_1 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                        String v9_2;
                        kotlin.Unit v13_5 = com.yunke.helper.script.Script.a.n();
                        if (v9_1 != null) {
                            v9_2 = 0;
                        } else {
                            v9_2 = 1;
                        }
                        StringBuilder v10_1 = new StringBuilder();
                        v10_1.append("---");
                        v10_1.append(v9_2);
                        com.yunke.util.j.a(v13_5, v10_1.toString());
                        v2_1++;
                        if (v2_1 < 6) {
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object K(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.q);
    }

    public final Object L(String p18, kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v2_0;
        if (!(p19 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$k)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$k(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$k) p19);
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v2_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$k) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$k) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v13_0;
        kotlin.Unit v0_20;
        int v12_1;
        int v4_1;
        kotlin.Unit v0_4 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.f;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_4);
            v4_1 = 0;
            v13_0 = v2_0;
            v0_20 = p18;
            v1_1.a = v13_0;
            v1_1.b = v0_20;
            v1_1.c = v4_1;
            v1_1.f = 1;
            int v12_9 = v13_0.H(v0_20, v1_1);
            if (v12_9 != v3_0) {
                v12_1 = v0_20;
                v0_4 = v12_9;
                if (!((Boolean) v0_4).booleanValue()) {
                    v1_1.a = v13_0;
                    v1_1.b = v12_1;
                    v1_1.c = v4_1;
                    v1_1.f = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                        String v14_0 = com.yunke.helper.util.WechatUI.ID_VIDEO_TITLE;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_0, "ID_VIDEO_TITLE");
                        kotlin.Unit v0_3 = com.yunke.rpa.api.By.a.X(v14_0).w0(1);
                        v1_1.a = v13_0;
                        v1_1.b = v12_1;
                        v1_1.c = v4_1;
                        v1_1.f = 3;
                        v0_4 = v0_3.l0(1000, v1_1);
                        if (v0_4 != v3_0) {
                            if (((com.yunke.rpa.uni.UiObject) v0_4) != null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "--isVideoPage");
                                return kotlin.Unit.INSTANCE;
                            } else {
                                kotlin.Unit v0_12 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").v("浮窗").w0(1);
                                v1_1.a = v13_0;
                                v1_1.b = v12_1;
                                v1_1.c = v4_1;
                                v1_1.f = 4;
                                v0_4 = v0_12.l0(1000, v1_1);
                                if (v0_4 != v3_0) {
                                    if (((com.yunke.rpa.uni.UiObject) v0_4) == null) {
                                        com.yunke.rpa.api.By.a.f();
                                        v1_1.a = v13_0;
                                        v1_1.b = v12_1;
                                        v1_1.c = v4_1;
                                        v1_1.f = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) == v3_0) {
                                        }
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_1.c;
                v12_1 = ((String) v1_1.b);
                v13_0 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
            } else {
                if (v4_0 == 2) {
                    v4_1 = v1_1.c;
                    v12_1 = ((String) v1_1.b);
                    v13_0 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                } else {
                    if (v4_0 == 3) {
                        v4_1 = v1_1.c;
                        v12_1 = ((String) v1_1.b);
                        v13_0 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_4);
                    } else {
                        if (v4_0 == 4) {
                            v4_1 = v1_1.c;
                            v12_1 = ((String) v1_1.b);
                            v13_0 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_4);
                        } else {
                            if (v4_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v4_1 = v1_1.c;
                                v12_1 = ((String) v1_1.b);
                                v13_0 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                                kotlin.ResultKt.throwOnFailure(v0_4);
                                v0_20 = v12_1;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---返回一次Video");
                                v4_1++;
                                if (v4_1 < 6) {
                                } else {
                                    return kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object M(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$l)) {
            v0_2 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$l(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$l) p9);
            Object v1_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$l) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$l) p9).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                kotlin.Unit v9_6 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("头像").w0(1);
                v0_2.c = 2;
                v9_1 = v9_6.l0(1000, v0_2);
                if (v9_1 != v1_1) {
                    if (((com.yunke.rpa.uni.UiObject) v9_1) == null) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.rpa.api.By.a.f();
                        v0_2.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---返回一次isVideoPage2");
        return kotlin.Unit.INSTANCE;
    }

    public final Object N(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.T(v1_5.getLikeRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object O(kotlin.coroutines.Continuation p3)
    {
        if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(20, 60), kotlin.random.Random.Default));
        } else {
            kotlin.random.Random$Default v0_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            kotlin.random.Random$Default v0_1 = v0_0.getLiveStayMin();
            int v1_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(v0_1, v1_0.getLiveStayMax()), kotlin.random.Random.Default));
        }
    }

    public final Object P(kotlin.coroutines.Continuation p3)
    {
        if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(20, 60), kotlin.random.Random.Default));
        } else {
            kotlin.random.Random$Default v0_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            kotlin.random.Random$Default v0_1 = v0_0.getBrowseDurationMin();
            int v1_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(v0_1, v1_0.getBrowseDurationMax()), kotlin.random.Random.Default));
        }
    }

    public final Object Q(kotlin.coroutines.Continuation p4)
    {
        Boolean v4_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
        if (v4_0 != null) {
            if (v4_0.getDmEnable() == 1) {
                if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.b) {
                    if (v4_0.getDmType() == 2) {
                        int v1_1 = v4_0.getDmContent();
                        if ((v1_1 == 0) || (v1_1.length() == 0)) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.T(v4_0.getDmRate()));
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object R(com.yunke.repository.model.TiktokGrowUpTaskLogModel p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$postHistoryLog$2 v2_0 = p1.getLogs();
        if ((v2_0 != null) && (!v2_0.isEmpty())) {
            com.yunke.common.net.d.witchNewWxz().T(p1).enqueue(new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$postHistoryLog$2());
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object V(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p21, String p22, kotlin.coroutines.Continuation p23)
    {
        String v1_1;
        if (!(p23 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$m)) {
            v1_1 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$m(this, p23);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$m) p23);
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v2_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$m) p23).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$m) p23).f = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$m v6 = v1_1;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v4_1;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v4_3;
        String v3_0;
        String v3_23;
        String v0_25;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v9_3;
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v4_0;
        String v3_6;
        android.graphics.Rect v16_1;
        String v3_3;
        String v0_7 = v6.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_7);
                com.yunke.helper.ui.windows.Windows.a.d0(0);
                v3_23 = p21;
                v6.a = p21;
                v4_0 = p22;
                v6.b = p22;
                v6.f = 1;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v1_2) {
                    v6.a = v3_23;
                    v6.b = v4_0;
                    v6.f = 2;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备发评论", v6) != v1_2) {
                        v4_1 = v3_23;
                        v3_0 = v4_0;
                        String v0_6 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                        v6.a = v4_1;
                        v6.b = v3_0;
                        v6.f = 3;
                        v0_7 = v0_6.l0(1000, v6);
                        if (v0_7 != v1_2) {
                            long v7_0;
                            String v0_8 = ((com.yunke.rpa.uni.UiObject) v0_7);
                            String v5_5 = com.yunke.helper.script.Script.a.n();
                            if (v0_8 == null) {
                                v7_0 = 0;
                            } else {
                                v7_0 = 1;
                            }
                            boolean v8_1 = new StringBuilder();
                            v8_1.append("commentEditNode1 =");
                            v8_1.append(v7_0);
                            v8_1.append(" ");
                            com.yunke.util.j.a(v5_5, v8_1.toString());
                            if (v0_8 != null) {
                                v6.a = v4_1;
                                v6.b = v3_0;
                                v6.f = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v0_8, 0, 0, v6, 3, 0) != v1_2) {
                                    v3_3 = v3_0;
                                    v4_3 = v4_1;
                                    v6.a = v4_3;
                                    v6.b = v3_3;
                                    v6.f = 5;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v1_2) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "commentEditNode click=");
                                        String v0_16 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                        v6.a = v4_3;
                                        v6.b = v3_3;
                                        v6.f = 6;
                                        v0_7 = v0_16.l0(1000, v6);
                                        if (v0_7 != v1_2) {
                                            String v0_17 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                            if (v0_17 != null) {
                                                v6.a = v4_3;
                                                v6.b = v3_3;
                                                v6.f = 7;
                                                if (v0_17.N0(v3_3, v6) != v1_2) {
                                                    v6.a = v4_3;
                                                    v6.b = v3_3;
                                                    v6.f = 8;
                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1500, v6) != v1_2) {
                                                        String v0_23 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("回复");
                                                        v6.a = v4_3;
                                                        v6.b = v3_3;
                                                        v6.f = 9;
                                                        v0_7 = v0_23.l0(2000, v6);
                                                        if (v0_7 != v1_2) {
                                                            boolean v8_4;
                                                            String v0_24 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                                            String v5_18 = com.yunke.helper.script.Script.a;
                                                            long v7_6 = v5_18.n();
                                                            if (v0_24 == null) {
                                                                v8_4 = 0;
                                                            } else {
                                                                v8_4 = 1;
                                                            }
                                                            int v11_1;
                                                            if (v0_24 == null) {
                                                                v11_1 = 0;
                                                            } else {
                                                                v11_1 = v0_24.r();
                                                            }
                                                            int v12;
                                                            if (v0_24 == null) {
                                                                v12 = 0;
                                                            } else {
                                                                v12 = v0_24.Q0();
                                                            }
                                                            int v14_2;
                                                            if (v0_24 == null) {
                                                                v14_2 = 0;
                                                            } else {
                                                                v14_2 = v0_24.F();
                                                            }
                                                            int v15_1;
                                                            if (v0_24 == null) {
                                                                v15_1 = 0;
                                                            } else {
                                                                v15_1 = v0_24.l();
                                                            }
                                                            com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v9_1;
                                                            if (v0_24 == null) {
                                                                v9_1 = 0;
                                                            } else {
                                                                v9_1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_24.y());
                                                            }
                                                            StringBuilder v10_1 = new StringBuilder();
                                                            v10_1.append("commentSendNode =");
                                                            v10_1.append(v8_4);
                                                            v10_1.append("  class=");
                                                            v10_1.append(v11_1);
                                                            v10_1.append(" text=");
                                                            v10_1.append(v12);
                                                            v10_1.append(" desc=");
                                                            v10_1.append(v14_2);
                                                            v10_1.append(" bounds=");
                                                            v10_1.append(v15_1);
                                                            v10_1.append(" clickable=");
                                                            v10_1.append(v9_1);
                                                            com.yunke.util.j.a(v7_6, v10_1.toString());
                                                            if (v0_24 != null) {
                                                                if ((!v0_24.isClickable()) || (!v0_24.isEnabled())) {
                                                                    long v7_9 = v0_24.u0();
                                                                    if ((v7_9 == 0) || ((!v7_9.isClickable()) || (!v7_9.isEnabled()))) {
                                                                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                        v6.a = v4_3;
                                                                        v6.b = v3_3;
                                                                        v6.c = v0_24;
                                                                        v6.f = 10;
                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                                                            v3_6 = v0_24;
                                                                            v0_25 = v3_3;
                                                                            v9_3 = v4_3;
                                                                            v6.a = v9_3;
                                                                            v6.b = v0_25;
                                                                            v6.c = 0;
                                                                            v6.f = 11;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_6, 0, 0, v6, 3, 0) != v1_2) {
                                                                                v3_3 = v0_25;
                                                                                v4_3 = v9_3;
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "commentSendNode clicks=");
                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                String v5_28 = new StringBuilder();
                                                                                v5_28.append("发送评论");
                                                                                v5_28.append(v3_3);
                                                                                v5_28.append("完成");
                                                                                String v5_29 = v5_28.toString();
                                                                                v6.a = v4_3;
                                                                                v6.b = v3_3;
                                                                                v6.f = 12;
                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v5_29, v6) != v1_2) {
                                                                                    v4_3.setCommentContent(v3_3);
                                                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                    v6.a = 0;
                                                                                    v6.b = 0;
                                                                                    v6.f = 13;
                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(3000, v6) != v1_2) {
                                                                                        v16_1 = 1;
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v7_9.s();
                                                                        com.yunke.util.j.a(v5_18.n(), "commentBase click=");
                                                                    }
                                                                } else {
                                                                    v0_24.s();
                                                                    com.yunke.util.j.a(v5_18.n(), "commentSendNode click=");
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
            case 1:
                String v3_22 = ((String) v6.b);
                com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v4_22 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v4_0 = v3_22;
                v3_23 = v4_22;
                break;
            case 2:
                v3_0 = ((String) v6.b);
                v4_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 3:
                v3_0 = ((String) v6.b);
                v4_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 4:
                v3_3 = ((String) v6.b);
                v4_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 5:
                v3_3 = ((String) v6.b);
                v4_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 6:
                v3_3 = ((String) v6.b);
                v4_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 7:
                v3_3 = ((String) v6.b);
                v4_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 8:
                v3_3 = ((String) v6.b);
                v4_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 9:
                v3_3 = ((String) v6.b);
                v4_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 10:
                v3_6 = ((com.yunke.rpa.uni.UiObject) v6.c);
                com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v4_11 = ((String) v6.b);
                String v5_32 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v0_25 = v4_11;
                v9_3 = v5_32;
                break;
            case 11:
                v3_3 = ((String) v6.b);
                v4_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 12:
                v3_3 = ((String) v6.b);
                v4_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_7);
                v16_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object W(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.T(v1_5.getShareRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object X(com.yunke.repository.model.TiktokGrowUpSettingEntity p22, com.yunke.repository.db.table.AppInstanceModel p23, kotlin.coroutines.Continuation p24)
    {
        String v2_1;
        if (!(p24 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$n)) {
            v2_1 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$n(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$n) p24);
            String v3_53 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$n) p24).i;
            if ((v3_53 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$n) p24).i = (v3_53 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$n v6 = v2_1;
        int v7_4;
        StringBuilder v5_10;
        String v8_1;
        String v8_6;
        String v3_13;
        String v8_2;
        int v7_10;
        String v3_9;
        String v4_5;
        StringBuilder v5_8;
        int v7_7;
        StringBuilder v5_13;
        int v7_3;
        StringBuilder v5_9;
        String v3_7;
        com.yunke.helper.script.growupnew.GrowUpTask v14_4;
        String v1_9 = v6.g;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10_0 = 3;
        switch (v6.i) {
            case 0:
                String v1_8;
                kotlin.ResultKt.throwOnFailure(v1_9);
                if (p22.getKeywordSearch() != 1) {
                    v1_8 = 0;
                } else {
                    String v1_1 = p22.getKeywordList();
                    if ((v1_1 != null) && (v1_1.length() != 0)) {
                        com.yunke.helper.script.growupnew.GrowUpTask v14_0 = p22.getKeywordList();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v14_0);
                        String v1_4 = kotlin.text.StringsKt.split$default(v14_0, new String[] {","}), 0, 0, 6, 0);
                        String v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_4, 10));
                        String v1_5 = v1_4.iterator();
                        while (v1_5.hasNext()) {
                            v3_2.add(kotlin.text.StringsKt.trim(((String) v1_5.next())).toString());
                        }
                        String v1_7 = new java.util.ArrayList();
                        String v3_3 = v3_2.iterator();
                        while (v3_3.hasNext()) {
                            StringBuilder v5_3 = v3_3.next();
                            if (((String) v5_3).length() > 0) {
                                v1_7.add(v5_3);
                            }
                        }
                        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g.addAll(v1_7);
                        v1_8 = 1;
                    }
                }
                v6.a = this;
                v5_8 = p22;
                v6.b = p22;
                v7_3 = p23;
                v6.c = p23;
                v6.d = v1_8;
                v6.i = 1;
                String v3_6 = this.C(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n, v6);
                if (v3_6 != v2_2) {
                    v3_7 = v1_8;
                    v1_9 = v3_6;
                    v8_1 = this;
                    String v1_10 = ((String) v1_9);
                    if ((v1_10 != null) && (!android.text.TextUtils.isEmpty(v1_10))) {
                        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.m = v1_10;
                        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.q = 0;
                        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.r = "";
                        v6.a = v8_1;
                        v6.b = v5_8;
                        v6.c = v7_3;
                        v6.d = v3_7;
                        v6.i = 2;
                        if (v8_1.z(v6) != v2_2) {
                            v7_4 = v5_8;
                            v5_9 = v7_3;
                            String v1_14;
                            if (v7_4.getDiscoverRecommend() != 1) {
                                v1_14 = 0;
                            } else {
                                v1_14 = 1;
                            }
                            int v7_6;
                            if (v7_4.getLiveEnable() != 1) {
                                v7_6 = 0;
                            } else {
                                v7_6 = 1;
                            }
                            v6.a = v8_1;
                            v6.b = v5_9;
                            v6.c = 0;
                            v6.d = v3_7;
                            v6.e = v1_14;
                            v6.f = v7_6;
                            v6.i = 3;
                            if (v8_1.U(v6) != v2_2) {
                                v7_7 = v3_7;
                                v3_9 = v7_6;
                                v14_4 = v8_1;
                                v8_2 = v5_9;
                                v5_10 = v1_14;
                                String v1_15 = kotlinx.coroutines.Dispatchers.getMain();
                                String[] v15_2 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$o(v8_2, 0);
                                v6.a = v14_4;
                                v6.b = v8_2;
                                v6.d = v7_7;
                                v6.e = v5_10;
                                v6.f = v3_9;
                                v6.i = 4;
                                if (kotlinx.coroutines.BuildersKt.withContext(v1_15, v15_2, v6) != v2_2) {
                                    v6.a = v14_4;
                                    v6.b = v8_2;
                                    v6.d = v7_7;
                                    v6.e = v5_10;
                                    v6.f = v3_9;
                                    v6.i = 5;
                                    v1_9 = com.yunke.helper.script.util.WechatScriptUtil.a.a0(v6);
                                    if (v1_9 != v2_2) {
                                        String[] v15_3 = v5_10;
                                        String v4_3 = v8_2;
                                        StringBuilder v5_11 = v14_4;
                                        com.yunke.helper.script.growupnew.GrowUpTask v14_5 = v3_9;
                                        String v3_10 = v7_7;
                                        if (((Boolean) v1_9).booleanValue()) {
                                            int v7_8;
                                            if (v4_3 == null) {
                                                v7_8 = 0;
                                            } else {
                                                v7_8 = v4_3.getIndex();
                                            }
                                            v6.a = v5_11;
                                            v6.b = v4_3;
                                            v6.d = v3_10;
                                            v6.e = v15_3;
                                            v6.f = v14_5;
                                            v6.i = 7;
                                            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v16_1 = v4_3;
                                            String v17_1 = v5_11;
                                            String v1_21 = v3_10;
                                            String v3_12 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v7_8, 0, v6, 2, 0);
                                            if (v3_12 != v2_2) {
                                                v5_13 = v1_21;
                                                v1_9 = v3_12;
                                                v3_13 = v14_5;
                                                v4_5 = v15_3;
                                                v7_10 = v16_1;
                                                v8_6 = v17_1;
                                                if (((Boolean) v1_9).booleanValue()) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                    v6.a = v8_6;
                                                    v6.b = v7_10;
                                                    v6.d = v5_13;
                                                    v6.e = v4_5;
                                                    v6.f = v3_13;
                                                    v6.i = 8;
                                                    v1_9 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.E(v6);
                                                    if (v1_9 != v2_2) {
                                                        String v1_27 = ((com.yunke.repository.model.TiktokSendActionModel) v1_9);
                                                        if (!android.text.TextUtils.isEmpty(v1_27.getId())) {
                                                            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.o = v1_27.getId();
                                                            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.p = v1_27.getName();
                                                            v6.a = v8_6;
                                                            v6.b = v7_10;
                                                            v6.d = v5_13;
                                                            v6.e = v4_5;
                                                            v6.f = v3_13;
                                                            v6.i = 9;
                                                            v1_9 = com.yunke.helper.script.growupnew.WeChatBaseUtilScript.a.b(v6);
                                                            if (v1_9 != v2_2) {
                                                                if (((Boolean) v1_9).booleanValue()) {
                                                                    com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT_GROW_UP");
                                                                    String v1_34 = new java.util.ArrayList();
                                                                    if ((v4_5 == null) || ((v5_13 == null) || (v3_13 == null))) {
                                                                        if ((v4_5 == null) || (v5_13 == null)) {
                                                                            if ((v4_5 == null) || (v3_13 == null)) {
                                                                                if ((v5_13 == null) || (v3_13 == null)) {
                                                                                    if (v5_13 == null) {
                                                                                        if (v4_5 == null) {
                                                                                            if (v3_13 != null) {
                                                                                                v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("直播浏览", 0, 2, 0));
                                                                                                String v3_17 = com.yunke.helper.script.Script.a.n();
                                                                                                String v4_6 = v1_34.size();
                                                                                                StringBuilder v5_16 = new StringBuilder();
                                                                                                v5_16.append("生成直播浏览任务列表，共");
                                                                                                v5_16.append(v4_6);
                                                                                                v5_16.append("个任务");
                                                                                                com.yunke.util.j.a(v3_17, v5_16.toString());
                                                                                            }
                                                                                        } else {
                                                                                            v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("浏览推荐视频", 0, 2, 0));
                                                                                            String v3_21 = com.yunke.helper.script.Script.a.n();
                                                                                            String v4_8 = v1_34.size();
                                                                                            StringBuilder v5_19 = new StringBuilder();
                                                                                            v5_19.append("生成首页浏览任务列表，共");
                                                                                            v5_19.append(v4_8);
                                                                                            v5_19.append("个任务");
                                                                                            com.yunke.util.j.a(v3_21, v5_19.toString());
                                                                                        }
                                                                                    } else {
                                                                                        String v3_23 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g.iterator();
                                                                                        while (v3_23.hasNext()) {
                                                                                            v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("搜索浏览", ((String) v3_23.next())));
                                                                                        }
                                                                                        String v3_25 = com.yunke.helper.script.Script.a.n();
                                                                                        String v4_11 = v1_34.size();
                                                                                        StringBuilder v5_21 = new StringBuilder();
                                                                                        v5_21.append("生成搜索浏览任务列表，共");
                                                                                        v5_21.append(v4_11);
                                                                                        v5_21.append("个任务");
                                                                                        com.yunke.util.j.a(v3_25, v5_21.toString());
                                                                                    }
                                                                                } else {
                                                                                    String v3_27 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g.iterator();
                                                                                    while (v3_27.hasNext()) {
                                                                                        v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("搜索浏览", ((String) v3_27.next())));
                                                                                    }
                                                                                    v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("直播浏览", 0, 2, 0));
                                                                                    String v3_31 = com.yunke.helper.script.Script.a.n();
                                                                                    String v4_16 = v1_34.size();
                                                                                    StringBuilder v5_26 = new StringBuilder();
                                                                                    v5_26.append("生成搜索浏览+直播浏览任务列表，共");
                                                                                    v5_26.append(v4_16);
                                                                                    v5_26.append("个任务");
                                                                                    com.yunke.util.j.a(v3_31, v5_26.toString());
                                                                                }
                                                                            } else {
                                                                                v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("浏览推荐视频", 0, 2, 0));
                                                                                v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("直播浏览", 0, 2, 0));
                                                                                String v3_37 = com.yunke.helper.script.Script.a.n();
                                                                                String v4_20 = v1_34.size();
                                                                                StringBuilder v5_31 = new StringBuilder();
                                                                                v5_31.append("生成首页浏览+直播浏览任务列表，共");
                                                                                v5_31.append(v4_20);
                                                                                v5_31.append("个任务");
                                                                                com.yunke.util.j.a(v3_37, v5_31.toString());
                                                                            }
                                                                        } else {
                                                                            String v3_39 = kotlin.collections.CollectionsKt.toMutableList(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g);
                                                                            while (!v3_39.isEmpty()) {
                                                                                String v4_28 = kotlin.collections.CollectionsKt.take(v3_39, kotlin.ranges.RangesKt.coerceAtMost(kotlin.random.Random.Default.nextInt(1, 3), v3_39.size()));
                                                                                v3_39.removeAll(v4_28);
                                                                                String v4_29 = v4_28.iterator();
                                                                                while (v4_29.hasNext()) {
                                                                                    v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("搜索浏览", ((String) v4_29.next())));
                                                                                }
                                                                                v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("浏览推荐视频", 0, 2, 0));
                                                                            }
                                                                            String v3_41 = com.yunke.helper.script.Script.a.n();
                                                                            String v4_23 = v1_34.size();
                                                                            StringBuilder v5_33 = new StringBuilder();
                                                                            v5_33.append("生成混合任务列表，共");
                                                                            v5_33.append(v4_23);
                                                                            v5_33.append("个任务");
                                                                            com.yunke.util.j.a(v3_41, v5_33.toString());
                                                                        }
                                                                    } else {
                                                                        String v3_43 = kotlin.collections.CollectionsKt.toMutableList(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g);
                                                                        while (!v3_43.isEmpty()) {
                                                                            String v4_38 = kotlin.collections.CollectionsKt.take(v3_43, kotlin.ranges.RangesKt.coerceAtMost(kotlin.random.Random.Default.nextInt(1, v10_0), v3_43.size()));
                                                                            v3_43.removeAll(v4_38);
                                                                            String v4_39 = v4_38.iterator();
                                                                            while (v4_39.hasNext()) {
                                                                                v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("搜索浏览", ((String) v4_39.next())));
                                                                            }
                                                                            v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("浏览推荐视频", 0, 2, 0));
                                                                            v10_0 = 3;
                                                                        }
                                                                        v1_34.add(new com.yunke.helper.script.growupnew.GrowUpTask("直播浏览", 0, 2, 0));
                                                                        String v3_47 = com.yunke.helper.script.Script.a.n();
                                                                        String v4_33 = v1_34.size();
                                                                        StringBuilder v5_37 = new StringBuilder();
                                                                        v5_37.append("生成混合任务列表（包含直播），共");
                                                                        v5_37.append(v4_33);
                                                                        v5_37.append("个任务");
                                                                        com.yunke.util.j.a(v3_47, v5_37.toString());
                                                                    }
                                                                    if (v1_34.isEmpty()) {
                                                                        return "没有生成任务";
                                                                    } else {
                                                                        v6.a = 0;
                                                                        v6.b = 0;
                                                                        v6.i = 10;
                                                                        String v1_36 = v8_6.b0(v1_34, v7_10, v6);
                                                                        if (v1_36 != v2_2) {
                                                                            return v1_36;
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                    return "没有点击发现页";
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
                                            com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                            com.yunke.rpa.api.By.a.U();
                                            v6.a = 0;
                                            v6.b = 0;
                                            v6.i = 6;
                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                                return "当前没有登录";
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
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getTaskId返回的id为空，停止执行");
                        return "获取任务ID失败";
                    }
                } else {
                }
            case 1:
                v3_7 = v6.d;
                StringBuilder v5_46 = ((com.yunke.repository.db.table.AppInstanceModel) v6.c);
                int v7_16 = ((com.yunke.repository.model.TiktokGrowUpSettingEntity) v6.b);
                v8_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v7_3 = v5_46;
                v5_8 = v7_16;
                break;
            case 2:
                v3_7 = v6.d;
                v5_9 = ((com.yunke.repository.db.table.AppInstanceModel) v6.c);
                v7_4 = ((com.yunke.repository.model.TiktokGrowUpSettingEntity) v6.b);
                v8_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 3:
                v3_9 = v6.f;
                v5_10 = v6.e;
                v7_7 = v6.d;
                v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v14_4 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 4:
                v3_9 = v6.f;
                v5_10 = v6.e;
                v7_7 = v6.d;
                v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v14_4 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 5:
                v3_9 = v6.f;
                v5_10 = v6.e;
                v7_7 = v6.d;
                v8_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v14_4 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_9);
                return "当前没有登录";
            case 7:
                v3_13 = v6.f;
                v4_5 = v6.e;
                v5_13 = v6.d;
                v7_10 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v8_6 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 8:
                v3_13 = v6.f;
                v4_5 = v6.e;
                v5_13 = v6.d;
                v7_10 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v8_6 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 9:
                v3_13 = v6.f;
                v4_5 = v6.e;
                v5_13 = v6.d;
                v7_10 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v8_6 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_9);
                return v1_9;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object Z(com.yunke.repository.model.TiktokGrowUpSettingEntity p6, com.yunke.repository.db.table.AppInstanceModel p7, com.yunke.common.net.entity.TaskEntity p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$p v0_2;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$p)) {
            v0_2 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$p(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$p) p9);
            Object v1_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$p) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$p) p9).e = (v1_2 - -2147483648);
            }
        }
        Throwable v6_3;
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v7_2;
        Object v9_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.e;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v9_2);
                if (com.yunke.helper.util.g.P()) {
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.f.clear();
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g.clear();
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.i = 0;
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.j = 0;
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k.clear();
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l.clear();
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h = p6;
                    if (p8 != null) {
                        Throwable v8_2 = p8.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "data.taskKey");
                        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n = v8_2;
                    }
                    if (p6 != null) {
                        Throwable v8_4 = com.yunke.helper.script.Script.a.n();
                        Object v9_11 = com.yunke.util.GsonUtils.a.d(p6);
                        StringBuilder v2_2 = new StringBuilder();
                        v2_2.append("TiktokGrowUpSettingEntity=");
                        v2_2.append(v9_11);
                        com.yunke.util.j.a(v8_4, v2_2.toString());
                        try {
                            v0_2.a = this;
                            v0_2.b = "";
                            v0_2.e = 1;
                            v9_2 = this.X(p6, p7, v0_2);
                        } catch (Exception) {
                            v7_2 = this;
                            v6_3 = "";
                            v7_2.S(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n, android.text.TextUtils.isEmpty(v6_3));
                            return v6_3;
                        } catch (Throwable v6_2) {
                            Throwable v8_6 = v6_2;
                            v6_3 = "";
                            v7_2 = this;
                        }
                        if (v9_2 != v1_1) {
                            v7_2 = this;
                            Object v9_13 = ((String) v9_2);
                            v6_3 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n;
                            v7_2 = v7_2.S(v6_3, android.text.TextUtils.isEmpty(v9_13));
                            return v9_13;
                        } else {
                            return v1_1;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有执行数据");
                        return "没有执行数据";
                    }
                } else {
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v6_3 = ((String) v0_2.b);
                    v7_2 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_2);
                    v9_13 = ((String) v9_2);
                    v6_3 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n;
                    v7_2 = v7_2.S(v6_3, android.text.TextUtils.isEmpty(v9_13));
                    return v9_13;
                }
            }
        } catch (Exception) {
            v7_2.S(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n, android.text.TextUtils.isEmpty(v6_3));
            return v6_3;
        } catch (Throwable v8_6) {
        }
        v7_2.S(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.n, android.text.TextUtils.isEmpty(v6_3));
        throw v8_6;
    }

    public final Object b0(java.util.List p21, com.yunke.repository.db.table.AppInstanceModel p22, kotlin.coroutines.Continuation p23)
    {
        Object v2_0;
        int v1_1;
        if (!(p23 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$q)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$q(this, p23);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$q) p23);
            Object v2_20 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$q) p23).h;
            if ((v2_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$q) p23).h = (v2_20 - -2147483648);
                v2_0 = this;
            }
        }
        int v12_2;
        StringBuilder v8_0;
        Object v2_12;
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v14_1;
        int v12_3;
        Object v2_1;
        com.yunke.repository.db.table.AppInstanceModel v4_1;
        int v1_2;
        int v12_4;
        int v12_5;
        String v19_0;
        Object v0_6;
        StringBuilder v11_0;
        com.yunke.repository.db.table.AppInstanceModel v4_3;
        Object v0_2;
        StringBuilder v11_1;
        Object v13_1;
        Object v0_5 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.AppInstanceModel v4_2 = v1_1.h;
        int v5_1 = "任务被中断";
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            if (!p21.isEmpty()) {
                Object v0_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                com.yunke.repository.db.table.AppInstanceModel v4_4 = p21.size();
                StringBuilder v11_3 = new StringBuilder();
                v11_3.append("开始执行任务列表，共");
                v11_3.append(v4_4);
                v11_3.append("个任务");
                v0_12.f(v11_3.toString());
                v11_1 = p21.size();
                v14_1 = v2_0;
                v12_2 = 0;
                v0_2 = p21;
                v4_1 = v1_1;
                v1_2 = p22;
                Object v13_2 = "";
                if (v12_2 >= v11_1) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("所有任务执行完成");
                    return "";
                } else {
                    com.yunke.helper.script.Script v15 = com.yunke.helper.script.Script.a;
                    if (!v15.h()) {
                        com.yunke.helper.script.growupnew.GrowUpTask v16_2 = ((com.yunke.helper.script.growupnew.GrowUpTask) v0_2.get(v12_2));
                        int v7_1 = (v12_2 + 1);
                        String v9_0 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        StringBuilder v8_1 = v0_2.size();
                        String v10_0 = v16_2.f();
                        if (v16_2.e().length() <= 0) {
                            v19_0 = v5_1;
                        } else {
                            Object v13_3 = v16_2.e();
                            Object v2_4 = new StringBuilder();
                            v19_0 = v5_1;
                            v2_4.append(" - ");
                            v2_4.append(v13_3);
                            v13_2 = v2_4.toString();
                        }
                        Object v2_6 = new StringBuilder();
                        v2_6.append("执行第");
                        v2_6.append(v7_1);
                        v2_6.append("/");
                        v2_6.append(v8_1);
                        v2_6.append("个任务：");
                        v2_6.append(v10_0);
                        v2_6.append(v13_2);
                        v9_0.f(v2_6.toString());
                        Object v2_8 = v16_2.f();
                        int v5_6 = v2_8.hashCode();
                        if (v5_6 == 795171167) {
                            if (v2_8.equals("搜索浏览")) {
                                Object v2_10 = v16_2.e();
                                v4_1.a = v14_1;
                                v4_1.b = v0_2;
                                v4_1.c = v1_2;
                                v4_1.d = v12_2;
                                v4_1.e = v11_1;
                                v4_1.h = 2;
                                Object v2_11 = v14_1.r(v2_10, v1_2, v4_1);
                                if (v2_11 != v3_0) {
                                    v12_3 = v1_2;
                                    v1_1 = v4_1;
                                    v4_3 = v11_1;
                                    v11_0 = v12_2;
                                    v13_1 = v0_2;
                                    v0_5 = v2_11;
                                    v0_6 = ((String) v0_5);
                                    v2_12 = v1_1;
                                    v1_2 = v12_3;
                                    StringBuilder v8_5 = com.yunke.helper.script.Script.a;
                                    if (!v8_5.h()) {
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_6, "成功")) && (v0_6.length() > 0)) {
                                            StringBuilder v8_6 = v8_5.n();
                                            String v9_8 = new StringBuilder();
                                            v9_8.append("任务执行失败：");
                                            v9_8.append(v0_6);
                                            com.yunke.util.j.a(v8_6, v9_8.toString());
                                        }
                                        v2_12.a = v14_1;
                                        v2_12.b = v13_1;
                                        v2_12.c = v1_2;
                                        v2_12.d = v11_0;
                                        v2_12.e = v4_3;
                                        v8_0 = 4;
                                        v2_12.h = 4;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v2_12) != v3_0) {
                                            v4_1 = v2_12;
                                            v2_1 = v4_3;
                                            v0_2 = v13_1;
                                            v12_2 = (v11_0 + 1);
                                            v11_1 = v2_1;
                                            int v7 = v8_0;
                                            Object v2 = this;
                                            v5_1 = v19_0;
                                        }
                                    } else {
                                        com.yunke.util.j.a(v8_5.n(), "任务被中断，停止执行");
                                        return v19_0;
                                    }
                                    return v3_0;
                                }
                            }
                        } else {
                            if (v5_6 == 932866130) {
                                if (v2_8.equals("直播浏览")) {
                                    v4_1.a = v14_1;
                                    v4_1.b = v0_2;
                                    v4_1.c = v1_2;
                                    v4_1.d = v12_2;
                                    v4_1.e = v11_1;
                                    v4_1.h = 3;
                                    Object v2_14 = v14_1.q(v1_2, v4_1);
                                    if (v2_14 != v3_0) {
                                        v12_4 = v1_2;
                                        v1_1 = v4_1;
                                        v4_3 = v11_1;
                                        v11_0 = v12_2;
                                        v13_1 = v0_2;
                                        v0_5 = v2_14;
                                        v0_6 = ((String) v0_5);
                                        v2_12 = v1_1;
                                        v1_2 = v12_4;
                                    }
                                    return v3_0;
                                }
                            } else {
                                if ((v5_6 == 1273775116) && (v2_8.equals("浏览推荐视频"))) {
                                    v4_1.a = v14_1;
                                    v4_1.b = v0_2;
                                    v4_1.c = v1_2;
                                    v4_1.d = v12_2;
                                    v4_1.e = v11_1;
                                    v4_1.h = 1;
                                    Object v2_17 = v14_1.p(v1_2, v4_1);
                                    if (v2_17 != v3_0) {
                                        v12_5 = v1_2;
                                        v1_1 = v4_1;
                                        v4_3 = v11_1;
                                        v11_0 = v12_2;
                                        v13_1 = v0_2;
                                        v0_5 = v2_17;
                                        v0_6 = ((String) v0_5);
                                        v2_12 = v1_1;
                                        v1_2 = v12_5;
                                    }
                                }
                            }
                        }
                        Object v2_18 = v15.n();
                        int v7_7 = v16_2.f();
                        StringBuilder v8_4 = new StringBuilder();
                        v8_4.append("未知任务类型：");
                        v8_4.append(v7_7);
                        com.yunke.util.j.a(v2_18, v8_4.toString());
                        v13_1 = v0_2;
                        v0_6 = "未知任务类型";
                        v2_12 = v4_1;
                        v4_3 = v11_1;
                        v11_0 = v12_2;
                    } else {
                        com.yunke.util.j.a(v15.n(), "任务被中断，停止执行");
                        return v5_1;
                    }
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("任务列表为空，无需执行");
                return "任务列表为空";
            }
        } else {
            if (v4_2 == 1) {
                v4_3 = v1_1.e;
                v11_0 = v1_1.d;
                v12_5 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.c);
                v13_1 = ((java.util.List) v1_1.b);
                v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v19_0 = "任务被中断";
            } else {
                if (v4_2 == 2) {
                    v4_3 = v1_1.e;
                    v11_0 = v1_1.d;
                    v12_3 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.c);
                    v13_1 = ((java.util.List) v1_1.b);
                    v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v19_0 = "任务被中断";
                } else {
                    if (v4_2 == 3) {
                        v4_3 = v1_1.e;
                        v11_0 = v1_1.d;
                        v12_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.c);
                        v13_1 = ((java.util.List) v1_1.b);
                        v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_5);
                        v19_0 = "任务被中断";
                    } else {
                        if (v4_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            com.yunke.repository.db.table.AppInstanceModel v4_0 = v1_1.e;
                            v11_0 = v1_1.d;
                            int v12_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.c);
                            v13_1 = ((java.util.List) v1_1.b);
                            v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_5);
                            v2_1 = v4_0;
                            v19_0 = "任务被中断";
                            v4_1 = v1_1;
                            v8_0 = 4;
                            v1_2 = v12_1;
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object l(kotlin.coroutines.Continuation p12)
    {
        String v0_6;
        if (!(p12 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$a)) {
            v0_6 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$a(this, p12);
        } else {
            v0_6 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$a) p12);
            String v1_6 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$a) p12).e;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$a) p12).e = (v1_6 - -2147483648);
            }
        }
        String v1_15;
        String v1_14;
        com.yunke.rpa.uni.UiObject v7_3;
        String v0_7;
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$a v4 = v0_6;
        kotlin.Unit v12_2 = v4.c;
        String v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = v4.e;
        String v8 = 1;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(v12_2);
            v4.e = 1;
            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(5000, v4) != v0_4) {
                kotlin.Unit v12_7 = com.yunke.rpa.api.By.a.q("TextView").o0("青少年模式");
                v4.e = 2;
                v12_2 = v12_7.l0(1000, v4);
                if (v12_2 != v0_4) {
                    kotlin.Unit v12_8 = ((com.yunke.rpa.uni.UiObject) v12_2);
                    String v1_9 = com.yunke.rpa.api.By.a.q("Button").o0("我知道了");
                    v4.a = v12_8;
                    v4.e = 3;
                    String v1_10 = v1_9.l0(1000, v4);
                    if (v1_10 != v0_4) {
                        v7_3 = v12_8;
                        v12_2 = v1_10;
                        v1_14 = ((com.yunke.rpa.uni.UiObject) v12_2);
                        if ((v7_3 != null) && (v1_14 != null)) {
                            v4.a = v7_3;
                            v4.b = v1_14;
                            v4.e = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v4, 3, 0) != v0_4) {
                                v0_7 = v1_14;
                                v1_15 = v7_3;
                                v7_3 = v1_15;
                                v1_14 = v0_7;
                            } else {
                                return v0_4;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_2);
            } else {
                if (v1_3 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_2);
                } else {
                    if (v1_3 == 3) {
                        String v1_12 = ((com.yunke.rpa.uni.UiObject) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_2);
                        v7_3 = v1_12;
                    } else {
                        if (v1_3 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_7 = ((com.yunke.rpa.uni.UiObject) v4.b);
                            v1_15 = ((com.yunke.rpa.uni.UiObject) v4.a);
                            kotlin.ResultKt.throwOnFailure(v12_2);
                        }
                    }
                }
            }
        }
        int v2_0;
        kotlin.Unit v12_13 = com.yunke.helper.script.Script.a.n();
        if (v7_3 != null) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        if (v1_14 != null) {
            v8 = 0;
        }
        String v0_2 = new StringBuilder();
        v0_2.append("青少年模式----");
        v0_2.append(v2_0);
        v0_2.append("---");
        v0_2.append(v8);
        com.yunke.util.j.a(v12_13, v0_2.toString());
        return kotlin.Unit.INSTANCE;
    }

    public final Object m(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.T(v1_5.getCollectRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object n(kotlin.coroutines.Continuation p4)
    {
        Boolean v4_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
        if (v4_0 != null) {
            if (v4_0.getCommentEnable() == 1) {
                if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.b) {
                    if (v4_0.getCommentType() == 2) {
                        int v1_1 = v4_0.getCommentContent();
                        if ((v1_1 == 0) || (v1_1.length() == 0)) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.T(v4_0.getCommentRate()));
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object o(String p22, com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p23, kotlin.coroutines.Continuation p24)
    {
        String v2_1;
        if (!(p24 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$b)) {
            v2_1 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$b(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$b) p24);
            String v3_40 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$b) p24).f;
            if ((v3_40 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$b) p24).f = (v3_40 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$b v6 = v2_1;
        String v4_22;
        String v9_1;
        boolean v8_8;
        String v9_4;
        String v4_9;
        String v3_1;
        String v3_3;
        String v3_22;
        boolean v8_16;
        String v4_14;
        String v3_24;
        String v12_3;
        Object v16_2;
        boolean v8_1;
        Boolean v1_1;
        int v14_1;
        String v3_9;
        boolean v8_3;
        String v4_1;
        int v14_4;
        Boolean v1_3 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                Boolean v1_2 = p23.getThirdUserNickname();
                String v3_10 = p23.getTitle();
                boolean v8_10 = new StringBuilder();
                v8_10.append(v1_2);
                v8_10.append(v3_10);
                Boolean v1_4 = v8_10.toString();
                String v3_11 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
                if (v3_11 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_11);
                    if ((v3_11.getDmSkipReplied() == 1) && (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.f.contains(v1_4))) {
                        v6.f = 1;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
                            v6.f = 2;
                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("发送过私信", v6) != v2_2) {
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    }
                }
                String v3_15 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.f;
                if (v3_15.contains(v1_4)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送私信，不过滤");
                } else {
                    v3_15.add(v1_4);
                }
                v6.a = this;
                v3_9 = p22;
                v6.b = p22;
                v8_8 = p23;
                v6.c = p23;
                v6.f = 3;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                    v14_4 = this;
                    v6.a = v14_4;
                    v6.b = v3_9;
                    v6.c = v8_8;
                    v6.f = 4;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备给联系人发送私信", v6) != v2_2) {
                        v8_3 = v3_9;
                        v3_3 = v8_8;
                        v6.a = v14_4;
                        v6.b = v8_3;
                        v6.c = v3_3;
                        v6.f = 5;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                            Boolean v1_15 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").v("私信按钮");
                            v6.a = v14_4;
                            v6.b = v8_3;
                            v6.c = v3_3;
                            v6.f = 6;
                            v1_3 = v1_15.l0(1000, v6);
                            if (v1_3 != v2_2) {
                                int v7_6 = v14_4;
                                int v14_9 = v3_3;
                                String v3_18 = v8_3;
                                Boolean v1_16 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                if (v1_16 == null) {
                                    v1_1 = 1;
                                    v3_1 = v14_9;
                                    v8_1 = v3_18;
                                    v14_1 = v7_6;
                                    v4_1 = 0;
                                    if (v4_1 != null) {
                                        v6.a = v14_1;
                                        v6.b = v8_1;
                                        v6.c = v3_1;
                                        v6.f = 8;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v2_2) {
                                            String v4_8 = com.yunke.rpa.api.By.a.q("EditText").r(v1_1).w0(v1_1);
                                            v6.a = v14_1;
                                            v6.b = v8_1;
                                            v6.c = v3_1;
                                            v6.f = 9;
                                            v4_9 = v4_8.l0(2000, v6);
                                            if (v4_9 != v2_2) {
                                                int v7_9;
                                                String v4_10 = ((com.yunke.rpa.uni.UiObject) v4_9);
                                                int v5_5 = com.yunke.helper.script.Script.a.n();
                                                if (v4_10 == null) {
                                                    v7_9 = 0;
                                                    v16_2 = 0;
                                                } else {
                                                    v7_9 = v1_1;
                                                    v16_2 = 0;
                                                }
                                                StringBuilder v15_2 = new StringBuilder();
                                                v15_2.append("checkContacts eitNode =");
                                                v15_2.append(v7_9);
                                                v15_2.append(" ");
                                                com.yunke.util.j.a(v5_5, v15_2.toString());
                                                if (v4_10 != null) {
                                                    v6.a = v14_1;
                                                    v6.b = v8_1;
                                                    v6.c = v3_1;
                                                    v6.f = 10;
                                                    if (v4_10.N0(v8_1, v6) != v2_2) {
                                                        v6.a = v14_1;
                                                        v6.b = v8_1;
                                                        v6.c = v3_1;
                                                        v6.f = 11;
                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1500, v6) != v2_2) {
                                                            com.yunke.rpa.api.By.a.f();
                                                            v6.a = v14_1;
                                                            v6.b = v8_1;
                                                            v6.c = v3_1;
                                                            v6.f = 12;
                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1500, v6) != v2_2) {
                                                                v9_1 = v14_1;
                                                                String v4_21 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").r(v1_1);
                                                                v6.a = v9_1;
                                                                v6.b = v8_1;
                                                                v6.c = v3_1;
                                                                v6.f = 13;
                                                                v4_22 = v4_21.l0(2000, v6);
                                                                if (v4_22 != v2_2) {
                                                                    boolean v10 = v8_1;
                                                                    v12_3 = v9_1;
                                                                    String v9_2 = v3_1;
                                                                    String v3_26 = ((com.yunke.rpa.uni.UiObject) v4_22);
                                                                    if (v3_26 != null) {
                                                                        if ((!v3_26.isClickable()) || (!v3_26.isEnabled())) {
                                                                            v6.a = v12_3;
                                                                            v6.b = v10;
                                                                            v6.c = v9_2;
                                                                            v6.f = 14;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_26, 0, 0, v6, 3, 0) != v2_2) {
                                                                                v3_24 = v9_2;
                                                                                v8_16 = v10;
                                                                                v9_4 = v12_3;
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode clicks=");
                                                                                v12_3 = v9_4;
                                                                                int v5_15 = new StringBuilder();
                                                                                v5_15.append("发送私信\"");
                                                                                v5_15.append(v8_16);
                                                                                v5_15.append("\"完成");
                                                                                int v5_16 = v5_15.toString();
                                                                                v6.a = v12_3;
                                                                                v6.b = v8_16;
                                                                                v6.c = v3_24;
                                                                                v6.f = 15;
                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v5_16, v6) != v2_2) {
                                                                                    v3_24.setDmContent(v8_16);
                                                                                    v6.a = v12_3;
                                                                                    v4_14 = 0;
                                                                                    v6.b = 0;
                                                                                    v6.c = 0;
                                                                                    v6.f = 16;
                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                                                                        v3_22 = v12_3;
                                                                                        v6.a = v4_14;
                                                                                        v6.f = 17;
                                                                                        if (v3_22.J(v6) != v2_2) {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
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
                                                                            v3_26.s();
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode click=");
                                                                            v3_24 = v9_2;
                                                                            v8_16 = v10;
                                                                        }
                                                                    } else {
                                                                        Boolean v1_19 = com.yunke.helper.script.Script.a.n();
                                                                        String v2_6 = new StringBuilder();
                                                                        v2_6.append("privateLetterSendNode =");
                                                                        String v3_35 = v16_2;
                                                                        v2_6.append(v3_35);
                                                                        v2_6.append(" ");
                                                                        com.yunke.util.j.a(v1_19, v2_6.toString());
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_35);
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
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_2);
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    v6.a = v7_6;
                                    v6.b = v3_18;
                                    v6.c = v14_9;
                                    v6.f = 7;
                                    v1_1 = 1;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_16, 0, 0, v6, 3, 0) != v2_2) {
                                        v3_1 = v14_9;
                                        v8_1 = v3_18;
                                        v14_1 = v7_6;
                                        v4_1 = kotlin.Unit.INSTANCE;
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
                    return v2_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                String v3_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                boolean v8_7 = ((String) v6.b);
                v14_4 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v8_8 = v3_8;
                v3_9 = v8_7;
                break;
            case 4:
                v3_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_3 = ((String) v6.b);
                v14_4 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                v3_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_3 = ((String) v6.b);
                v14_4 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 6:
                v3_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_3 = ((String) v6.b);
                v14_4 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 7:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_1 = ((String) v6.b);
                v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                break;
            case 8:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_1 = ((String) v6.b);
                v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                break;
            case 9:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_1 = ((String) v6.b);
                v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_9 = v1_3;
                v1_1 = 1;
                break;
            case 10:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_1 = ((String) v6.b);
                v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                v16_2 = 0;
                break;
            case 11:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_1 = ((String) v6.b);
                v14_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                v16_2 = 0;
                break;
            case 12:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_1 = ((String) v6.b);
                v9_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                v16_2 = 0;
                break;
            case 13:
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_1 = ((String) v6.b);
                v9_1 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_22 = v1_3;
                v1_1 = 1;
                v16_2 = 0;
                break;
            case 14:
                v3_24 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_16 = ((String) v6.b);
                v9_4 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                break;
            case 15:
                v3_24 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v8_16 = ((String) v6.b);
                String v9_5 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                v12_3 = v9_5;
                break;
            case 16:
                v3_22 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                v4_14 = 0;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object s(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.T(v1_5.getFollowAfterInteractRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object t(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.T(v1_5.getLiveFollowRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object u(kotlin.coroutines.Continuation p3)
    {
        if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.b) {
            Integer v3_5 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
            if (v3_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.random.Random.Default.nextInt(1, (v3_5.getLiveLikeWave() + 1)));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
        }
    }

    public final Object v(kotlin.coroutines.Continuation p3)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.random.Random.Default.nextInt(5, 20));
    }

    public final Object w(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p11, com.yunke.rpa.uni.UiObject p12, kotlin.coroutines.Continuation p13)
    {
        Object v12_11;
        if (!(p13 instanceof com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$f)) {
            v12_11 = new com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$f(this, p13);
        } else {
            v12_11 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$f) p13);
            int v0_5 = ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$f) p13).d;
            if ((v0_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$f) p13).d = (v0_5 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript$f v3 = v12_11;
        Object v12_1 = v3.b;
        Object v13_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_1);
                Object v12_14 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").v("私信按钮");
                v3.a = p11;
                v3.d = 1;
                v12_1 = v12_14.l0(1000, v3);
                if (v12_1 != v13_1) {
                    Object v12_15 = ((com.yunke.rpa.uni.UiObject) v12_1);
                    if (v12_15 == null) {
                        v3.a = 0;
                        v3.d = 8;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v3) != v13_1) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        } else {
                        }
                    } else {
                        int v0_9 = (v12_15.l().left - ((v12_15.l().right - v12_15.l().left) / 2));
                        int v2_8 = (v12_15.l().top + ((v12_15.l().bottom - v12_15.l().top) / 2));
                        v3.a = p11;
                        v3.d = 2;
                        if (com.yunke.rpa.api.By.a.P(v0_9, v2_8, v3) != v13_1) {
                            v3.a = p11;
                            v3.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v3) != v13_1) {
                                Object v12_26 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("不再关注").w0(1);
                                v3.a = p11;
                                v3.d = 4;
                                v12_1 = v12_26.l0(1000, v3);
                                if (v12_1 != v13_1) {
                                    if (((com.yunke.rpa.uni.UiObject) v12_1) != null) {
                                        Object v11_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("取消").w0(1);
                                        v3.a = 0;
                                        v3.d = 6;
                                        v12_1 = v11_4.l0(1000, v3);
                                        if (v12_1 != v13_1) {
                                            int v0_2 = ((com.yunke.rpa.uni.UiObject) v12_1);
                                            if (v0_2 == 0) {
                                            } else {
                                                v3.d = 7;
                                                if (com.yunke.rpa.uni.UiObject.B(v0_2, 0, 0, v3, 3, 0) != v13_1) {
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        p11.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                        v3.a = 0;
                                        v3.d = 5;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("关注联系人", v3) != v13_1) {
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
                }
            case 1:
                p11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v3.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                p11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v3.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                p11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v3.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                p11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v3.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v12_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v13_1;
    }

    public final Object x(boolean p11, kotlin.coroutines.Continuation p12)
    {
        java.util.List v12_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
        if (v12_0 != null) {
            int v0_7;
            java.util.List v12_5;
            if (p11 == 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_0);
                java.util.List v12_30 = v12_0.getDmContent();
                int v4_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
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
                    v0_7 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.j;
                } else {
                    if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l.isEmpty()) {
                        int v11_13 = (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.j % com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l.size());
                        java.util.List v12_28 = ((String) com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l.get(v11_13));
                        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.j = ((v11_13 + 1) % com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.l.size());
                        return v12_28;
                    } else {
                        return "";
                    }
                }
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_0);
                int v4_6 = v12_0.getCommentContent();
                java.util.List v12_29 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h;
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
                    v0_7 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.i;
                } else {
                    if (!com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k.isEmpty()) {
                        int v11_4 = (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.i % com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k.size());
                        java.util.List v12_16 = ((String) com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k.get(v11_4));
                        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.i = ((v11_4 + 1) % com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k.size());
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
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.j = v0_10;
                    return v12_11;
                } else {
                    com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.i = v0_10;
                    return v12_11;
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final String y()
    {
        try {
            String v0_3 = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "currentDate.format(dateFormatter)");
            return v0_3;
        } catch (Exception) {
            return "";
        }
    }

    public final Object z(kotlin.coroutines.Continuation p1)
    {
        this.A(0);
        return kotlin.Unit.INSTANCE;
    }
}
