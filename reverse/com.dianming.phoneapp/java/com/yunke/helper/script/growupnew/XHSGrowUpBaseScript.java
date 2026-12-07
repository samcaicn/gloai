package com.yunke.helper.script.growupnew;
public final class XHSGrowUpBaseScript {
    public static final com.yunke.helper.script.growupnew.XHSGrowUpBaseScript a = None;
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

    static XHSGrowUpBaseScript()
    {
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript();
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.l = "";
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m = "";
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.n = "";
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.o = "";
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.q = "";
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.r = 8;
        return;
    }

    private XHSGrowUpBaseScript()
    {
        return;
    }

    static synthetic void A(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.z(p1);
        return;
    }

    private final void P(String p4, boolean p5)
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

    private final boolean Q(int p5)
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

    private final Object R(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object X(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p0, com.yunke.repository.model.TiktokGrowUpSettingEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.W(p1, p2, p3);
    }

    public static synthetic Object Z(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p1, com.yunke.repository.model.TiktokGrowUpSettingEntity p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.Y(p2, p3, p4, p5);
    }

    public static final synthetic Object a(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.n(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.o(p1, p2, p3);
    }

    public static synthetic Object b0(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p0, java.util.List p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.a0(p1, p2, p3);
    }

    public static final synthetic java.util.List c()
    {
        return com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j;
    }

    public static final synthetic java.util.List d()
    {
        return com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k;
    }

    public static final synthetic com.yunke.repository.model.TiktokGrowUpSettingEntity e()
    {
        return com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
    }

    public static final synthetic void f(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p0, int p1)
    {
        p0.z(p1);
        return;
    }

    public static final synthetic String g()
    {
        return com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.q;
    }

    public static final synthetic Object h(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.R(p1);
    }

    public static final synthetic void i(boolean p0)
    {
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.p = p0;
        return;
    }

    public static final synthetic void j(String p0)
    {
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.q = p0;
        return;
    }

    private final Object n(com.yunke.repository.db.table.AppInstanceModel p7, kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$b)) {
            v0_2 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$b(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$b) p8);
            StringBuilder v1_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$b) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$b) p8).d = (v1_2 - -2147483648);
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
                    if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g != null) {
                        int v2_2 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
                        int v2_3 = v2_2.getDiscoverVideoViewCount();
                        v0_2.a = 0;
                        v0_2.d = 2;
                        v8_1 = com.yunke.helper.script.growupnew.XHSGrowHomeTJVideoScript.a.m(p7, v2_3, v0_2);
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

    private final Object o(String p7, com.yunke.repository.db.table.AppInstanceModel p8, kotlin.coroutines.Continuation p9)
    {
        StringBuilder v0_2;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$c)) {
            v0_2 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$c(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$c) p9);
            String v1_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$c) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$c) p9).e = (v1_2 - -2147483648);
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
                        int v2_4 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                        int v2_6 = v2_4.getKeywordViewCount();
                        v0_2.a = 0;
                        v0_2.b = 0;
                        v0_2.e = 2;
                        v9_1 = com.yunke.helper.script.growupnew.XHSGrowSearchVideoScript.a.l(p7, p8, v2_6, v0_2);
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

    private final void z(int p10)
    {
        kotlin.jvm.internal.Ref$IntRef v0_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.getDmType() != 2) {
                kotlin.jvm.internal.Ref$IntRef v0_9 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                if (v0_9.getCommentType() != 2) {
                    kotlin.jvm.internal.Ref$IntRef v0_4;
                    kotlin.jvm.internal.Ref$IntRef v0_2 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                    String v2_0 = 0;
                    if (v0_2.getDmType() != 3) {
                        v0_4 = 0;
                    } else {
                        v0_4 = 1;
                    }
                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$getMsgList$2 v1_1;
                    String v4_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                    if (v4_0.getCommentType() != 3) {
                        v1_1 = 0;
                    } else {
                        v1_1 = 1;
                    }
                    if (((v0_4 != null) && (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k.isEmpty())) || ((v1_1 != null) && (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j.isEmpty()))) {
                        v2_0 = 1;
                    }
                    String v4_7 = com.yunke.helper.script.Script.a.n();
                    String v5_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k.size();
                    int v6_1 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j.size();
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
                        v10_2.put("executeStatId", com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.l);
                        com.yunke.common.net.d.witchNewWxz().g2(v10_2).enqueue(new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$getMsgList$2(v0_10));
                    }
                }
            }
        }
        return;
    }

    public final Object B(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$g)) {
            v0_4 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$g(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$g) p12);
            Object v1_4 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$g) p12).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$g) p12).c = (v1_4 - -2147483648);
            }
        }
        Boolean v12_10;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$g v4 = v0_4;
        Boolean v12_5 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_5);
            Boolean v12_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).n0("私信");
            v4.c = 1;
            v12_5 = v12_9.l0(1000, v4);
            if (v12_5 != v0_2) {
                v12_10 = ((com.yunke.rpa.uni.UiObject) v12_5);
                if (v12_10 != null) {
                    if (v12_10 != null) {
                        if (v12_10 != null) {
                            Object v1_8 = v12_10;
                            if (v1_8 != null) {
                                v4.c = 5;
                                if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 3, 0) == v0_2) {
                                    return v0_2;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            Boolean v12_21 = com.yunke.rpa.api.By.a.R0("发私信").r(1);
                            v4.c = 4;
                            v12_5 = v12_21.l0(1000, v4);
                            if (v12_5 != v0_2) {
                                v12_10 = ((com.yunke.rpa.uni.UiObject) v12_5);
                            }
                        }
                    } else {
                        Boolean v12_18 = com.yunke.rpa.api.By.a.q("Button").n0("发消息").r(1);
                        v4.c = 3;
                        v12_5 = v12_18.l0(1000, v4);
                        if (v12_5 != v0_2) {
                            v12_10 = ((com.yunke.rpa.uni.UiObject) v12_5);
                        }
                    }
                } else {
                    Boolean v12_14 = com.yunke.rpa.api.By.a.q("ImageView").v("发消息").r(1);
                    v4.c = 2;
                    v12_5 = v12_14.l0(1000, v4);
                    if (v12_5 != v0_2) {
                        v12_10 = ((com.yunke.rpa.uni.UiObject) v12_5);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_5);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_5);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v12_5);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v12_5);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v12_5);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object C(String p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$getTaskId$2(p4, 0), p5);
    }

    public final Object D(kotlin.coroutines.Continuation p18)
    {
        com.yunke.repository.model.TiktokGrowUpTaskLogItemModel v0_1 = new com.yunke.repository.model.TiktokGrowUpTaskLogItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
        v0_1.setExecutorThirdUserId(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.n);
        v0_1.setExecutorThirdUserNickname(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.o);
        v0_1.setContentType("1");
        return v0_1;
    }

    public final Object E(kotlin.coroutines.Continuation p13)
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m)) {
            com.yunke.repository.model.TiktokGrowUpTaskLogModel v2_0 = new com.yunke.repository.model.TiktokGrowUpTaskLogModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
            v2_0.setId(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.l);
            v2_0.setPlatform("xhs");
            v2_0.setSource(kotlin.coroutines.jvm.internal.Boxing.boxInt(2));
            v2_0.setTaskKey(v2_0.getTaskKey());
            v2_0.setExecuteDate(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.v());
            return v2_0;
        } else {
            com.yunke.repository.model.TiktokGrowUpTaskLogModel v1_1 = new com.yunke.repository.model.TiktokGrowUpTaskLogModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
            v1_1.setId(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.l);
            v1_1.setPlatform("xhs");
            v1_1.setSource(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
            v1_1.setExecuteDate(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.v());
            return v1_1;
        }
    }

    public final Object F(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$h)) {
            v0_2 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$h(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$h) p7);
            Object v1_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$h) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$h) p7).c = (v1_2 - -2147483648);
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
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v0_2) != v1_1) {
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

    public final Object G(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$i)) {
            v0_2 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$i(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$i) p11);
            Object v1_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$i) p11).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$i) p11).c = (v1_2 - -2147483648);
            }
        }
        Boolean v11_6;
        Boolean v11_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                Boolean v11_5 = com.yunke.rpa.api.By.a.X("com.xingin.xhs:id/matrixNickNameView").w0(1);
                v0_2.c = 2;
                v11_1 = v11_5.l0(1000, v0_2);
                if (v11_1 != v1_1) {
                    v11_6 = ((com.yunke.rpa.uni.UiObject) v11_1);
                    if (v11_6 == null) {
                        Boolean v11_9 = com.yunke.rpa.api.By.a.X("com.xingin.xhs:id/nickNameTV").w0(1);
                        v0_2.c = 3;
                        v11_1 = v11_9.l0(1000, v0_2);
                        if (v11_1 != v1_1) {
                            v11_6 = ((com.yunke.rpa.uni.UiObject) v11_1);
                        } else {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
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
        if (v11_6 == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object H(kotlin.coroutines.Continuation p3)
    {
        Boolean v3_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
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

    public final Object I(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$j)) {
            v0_2 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$j(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$j) p11);
            Object v1_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$j) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$j) p11).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        kotlin.Unit v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v2_1 = 0;
            v0_2.a = v2_1;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                kotlin.Unit v11_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("小红书号：").w0(1);
                v0_2.a = v2_1;
                v0_2.d = 2;
                v11_1 = v11_9.l0(1000, v0_2);
                if (v11_1 != v1_1) {
                    if (((com.yunke.rpa.uni.UiObject) v11_1) != null) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        v0_2.a = v2_1;
                        v0_2.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_1 = v0_2.a;
                        kotlin.ResultKt.throwOnFailure(v11_1);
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

    public final Object J(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.p);
    }

    public final Object K(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.Q(v1_5.getLikeRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object L(kotlin.coroutines.Continuation p3)
    {
        if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(20, 60), kotlin.random.Random.Default));
        } else {
            kotlin.random.Random$Default v0_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            kotlin.random.Random$Default v0_1 = v0_0.getLiveStayMin();
            int v1_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(v0_1, v1_0.getLiveStayMax()), kotlin.random.Random.Default));
        }
    }

    public final Object M(kotlin.coroutines.Continuation p3)
    {
        if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(20, 60), kotlin.random.Random.Default));
        } else {
            kotlin.random.Random$Default v0_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            kotlin.random.Random$Default v0_1 = v0_0.getBrowseDurationMin();
            int v1_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(v0_1, v1_0.getBrowseDurationMax()), kotlin.random.Random.Default));
        }
    }

    public final Object N(kotlin.coroutines.Continuation p4)
    {
        Boolean v4_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
        if (v4_0 != null) {
            if (v4_0.getDmEnable() == 1) {
                if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.b) {
                    if (v4_0.getDmType() == 2) {
                        int v1_1 = v4_0.getDmContent();
                        if ((v1_1 == 0) || (v1_1.length() == 0)) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.Q(v4_0.getDmRate()));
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

    public final Object O(com.yunke.repository.model.TiktokGrowUpTaskLogModel p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$postHistoryLog$2 v2_0 = p1.getLogs();
        if ((v2_0 != null) && (!v2_0.isEmpty())) {
            com.yunke.common.net.d.witchNewWxz().T(p1).enqueue(new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$postHistoryLog$2());
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object S(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.E0(p3, 0, 0, 2, 0));
    }

    public final Object T(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p20, String p21, com.yunke.rpa.uni.UiObject p22, boolean p23, kotlin.coroutines.Continuation p24)
    {
        String v1_1;
        if (!(p24 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$k)) {
            v1_1 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$k(this, p24);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$k) p24);
            String v2_25 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$k) p24).g;
            if ((v2_25 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$k) p24).g = (v2_25 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$k v6 = v1_1;
        int v3_7;
        int v5_4;
        long v8_13;
        String v7_0;
        String v0_11;
        int v5_8;
        String v9_7;
        int v4_18;
        int v5_9;
        int v4_20;
        String v7_5;
        int v3_0;
        int v5_13;
        String v7_7;
        String v7_8;
        String v7_9;
        String v0_2;
        String v0_21;
        int v3_2;
        String v2_12;
        int v5_1;
        int v4_11;
        int v3_6;
        String v0_5 = v6.e;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v15 = 0;
        int v4_0 = 0;
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.yunke.helper.ui.windows.Windows.a.d0(0);
                v0_2 = p20;
                v6.a = p20;
                v3_2 = p21;
                v6.b = p21;
                v5_4 = p22;
                v6.c = p22;
                v7_5 = p23;
                v6.d = p23;
                v6.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                    com.yunke.rpa.uni.UiObject.u(v5_4, 0, 0, 2, 0);
                    v6.a = v0_2;
                    v6.b = v3_2;
                    v6.c = 0;
                    v6.d = v7_5;
                    v6.g = 2;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v1_2) {
                        v5_1 = v3_2;
                        v3_0 = v7_5;
                        v7_0 = v0_2;
                        v6.a = v7_0;
                        v6.b = v5_1;
                        v6.d = v3_0;
                        v6.g = 3;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备发评论", v6) != v1_2) {
                            String v0_9 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                            v6.a = v7_0;
                            v6.b = v5_1;
                            v6.d = v3_0;
                            v6.g = 4;
                            v0_5 = v0_9.l0(1000, v6);
                            if (v0_5 != v1_2) {
                                String v0_10 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                long v8_8 = com.yunke.helper.script.Script.a.n();
                                if (v0_10 != null) {
                                    v4_0 = 1;
                                }
                                int v11_1 = new StringBuilder();
                                v11_1.append("commentEditNode1 =");
                                v11_1.append(v4_0);
                                v11_1.append(" ");
                                com.yunke.util.j.a(v8_8, v11_1.toString());
                                if (v0_10 != null) {
                                    v6.a = v7_0;
                                    v6.b = v5_1;
                                    v6.d = v3_0;
                                    v6.g = 5;
                                    v0_11 = 0;
                                    if (com.yunke.rpa.uni.UiObject.B(v0_10, 0, 0, v6, 3, 0) != v1_2) {
                                        v7_7 = v7_0;
                                        v5_8 = v5_1;
                                        v3_6 = v3_0;
                                        int v4_5 = kotlin.Unit.INSTANCE;
                                        v6.a = v7_7;
                                        v6.b = v5_8;
                                        v6.c = v4_5;
                                        v6.d = v3_6;
                                        v6.g = 6;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                            v8_13 = v7_7;
                                            v7_8 = v5_8;
                                            v5_9 = v4_5;
                                            int v4_7 = com.yunke.helper.script.Script.a.n();
                                            String v9_5 = new StringBuilder();
                                            v9_5.append("commentEditNode click=");
                                            v9_5.append(v5_9);
                                            com.yunke.util.j.a(v4_7, v9_5.toString());
                                            int v4_10 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                            v6.a = v8_13;
                                            v6.b = v7_8;
                                            v6.c = 0;
                                            v6.d = v3_6;
                                            v6.g = 7;
                                            v4_11 = v4_10.l0(1000, v6);
                                            if (v4_11 != v1_2) {
                                                v5_13 = v7_8;
                                                v7_9 = v8_13;
                                                int v4_12 = ((com.yunke.rpa.uni.UiObject) v4_11);
                                                if (v4_12 != 0) {
                                                    v4_12.K0(v5_13, v0_11);
                                                    v6.a = v7_9;
                                                    v6.b = v5_13;
                                                    v6.d = v3_6;
                                                    v6.g = 8;
                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                                        int v4_17 = com.yunke.rpa.api.By.a.q("TextView").n0("发送");
                                                        v6.a = v7_9;
                                                        v6.b = v5_13;
                                                        v6.d = v3_6;
                                                        v6.g = 9;
                                                        v4_18 = v4_17.l0(2000, v6);
                                                        if (v4_18 != v1_2) {
                                                            int v10_2;
                                                            int v4_19 = ((com.yunke.rpa.uni.UiObject) v4_18);
                                                            long v8_19 = com.yunke.helper.script.Script.a;
                                                            String v9_6 = v8_19.n();
                                                            if (v4_19 == 0) {
                                                                v10_2 = v0_11;
                                                            } else {
                                                                v10_2 = 1;
                                                            }
                                                            int v11_4;
                                                            if (v4_19 == 0) {
                                                                v11_4 = 0;
                                                            } else {
                                                                v11_4 = v4_19.r();
                                                            }
                                                            int v14_1;
                                                            if (v4_19 == 0) {
                                                                v14_1 = 0;
                                                            } else {
                                                                v14_1 = v4_19.Q0();
                                                            }
                                                            if (v4_19 != 0) {
                                                                v15 = v4_19.F();
                                                            }
                                                            int v12_1;
                                                            if (v4_19 == 0) {
                                                                v12_1 = 0;
                                                            } else {
                                                                v12_1 = v4_19.l();
                                                            }
                                                            int v13_0;
                                                            if (v4_19 == 0) {
                                                                v13_0 = 0;
                                                            } else {
                                                                v13_0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_19.y());
                                                            }
                                                            int v20_1 = v0_11;
                                                            String v0_13 = new StringBuilder();
                                                            v0_13.append("commentSendNode =");
                                                            v0_13.append(v10_2);
                                                            v0_13.append("  class=");
                                                            v0_13.append(v11_4);
                                                            v0_13.append(" text=");
                                                            v0_13.append(v14_1);
                                                            v0_13.append(" desc=");
                                                            v0_13.append(v15);
                                                            v0_13.append(" bounds=");
                                                            v0_13.append(v12_1);
                                                            v0_13.append(" clickable=");
                                                            v0_13.append(v13_0);
                                                            com.yunke.util.j.a(v9_6, v0_13.toString());
                                                            if (v4_19 != 0) {
                                                                if ((!v4_19.isClickable()) || (!v4_19.isEnabled())) {
                                                                    String v0_17 = v4_19.u0();
                                                                    if ((v0_17 == null) || ((!v0_17.isClickable()) || (!v0_17.isEnabled()))) {
                                                                        com.yunke.helper.ui.windows.Windows.a.d0(v20_1);
                                                                        v6.a = v7_9;
                                                                        v6.b = v5_13;
                                                                        v6.c = v4_19;
                                                                        v6.d = v3_6;
                                                                        v6.g = 10;
                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                                                            v0_21 = v3_6;
                                                                            v3_7 = v4_19;
                                                                            v2_12 = v5_13;
                                                                            v9_7 = v7_9;
                                                                            v6.a = v9_7;
                                                                            v6.b = v2_12;
                                                                            v6.c = 0;
                                                                            v6.d = v0_21;
                                                                            v6.g = 11;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v6, 3, 0) != v1_2) {
                                                                                v3_6 = v0_21;
                                                                                v5_13 = v2_12;
                                                                                v7_9 = v9_7;
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "commentSendNode clicks=");
                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                String v2_18 = new StringBuilder();
                                                                                v2_18.append("发送评论");
                                                                                v2_18.append(v5_13);
                                                                                v2_18.append("完成");
                                                                                String v2_19 = v2_18.toString();
                                                                                v6.a = v7_9;
                                                                                v6.b = v5_13;
                                                                                v6.d = v3_6;
                                                                                v6.g = 12;
                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v2_19, v6) != v1_2) {
                                                                                    v7_9.setCommentContent(v5_13);
                                                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                    v4_20 = 0;
                                                                                    v6.a = 0;
                                                                                    v6.b = 0;
                                                                                    v6.d = v3_6;
                                                                                    v6.g = 13;
                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(3000, v6) != v1_2) {
                                                                                        if (v3_6 == 0) {
                                                                                        } else {
                                                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, v4_20);
                                                                                            v6.g = 14;
                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v1_2) {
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
                                                                            return v1_2;
                                                                        }
                                                                    } else {
                                                                        v0_17.s();
                                                                        com.yunke.util.j.a(v8_19.n(), "commentBase click=");
                                                                    }
                                                                } else {
                                                                    v4_19.s();
                                                                    com.yunke.util.j.a(v8_19.n(), "commentSendNode click=");
                                                                }
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
                                                            }
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_11);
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
            case 1:
                int v3_1 = v6.d;
                v5_4 = ((com.yunke.rpa.uni.UiObject) v6.c);
                String v7_4 = ((String) v6.b);
                long v8_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v7_5 = v3_1;
                v3_2 = v7_4;
                v0_2 = v8_1;
                break;
            case 2:
                v3_0 = v6.d;
                v5_1 = ((String) v6.b);
                v7_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 3:
                v3_0 = v6.d;
                v5_1 = ((String) v6.b);
                v7_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 4:
                v3_0 = v6.d;
                v5_1 = ((String) v6.b);
                v7_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 5:
                v3_6 = v6.d;
                v5_8 = ((String) v6.b);
                v7_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_11 = 0;
                break;
            case 6:
                v3_6 = v6.d;
                v5_9 = ((kotlin.Unit) v6.c);
                v7_8 = ((String) v6.b);
                v8_13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_11 = 0;
                break;
            case 7:
                v3_6 = v6.d;
                v5_13 = ((String) v6.b);
                v7_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v4_11 = v0_5;
                v0_11 = 0;
                break;
            case 8:
                v3_6 = v6.d;
                v5_13 = ((String) v6.b);
                v7_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_11 = 0;
                break;
            case 9:
                v3_6 = v6.d;
                v5_13 = ((String) v6.b);
                v7_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v4_18 = v0_5;
                v0_11 = 0;
                break;
            case 10:
                int v3_9 = v6.d;
                int v5_18 = ((com.yunke.rpa.uni.UiObject) v6.c);
                String v7_15 = ((String) v6.b);
                long v8_24 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_21 = v3_9;
                v3_7 = v5_18;
                v2_12 = v7_15;
                v9_7 = v8_24;
                break;
            case 11:
                v3_6 = v6.d;
                v5_13 = ((String) v6.b);
                v7_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 12:
                v3_6 = v6.d;
                v5_13 = ((String) v6.b);
                v7_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 13:
                v3_6 = v6.d;
                kotlin.ResultKt.throwOnFailure(v0_5);
                v4_20 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object U(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.Q(v1_5.getShareRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object V(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$l)) {
            v0_3 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$l(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$l) p14);
            com.yunke.rpa.uni.BySelector v1_9 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$l) p14).d;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$l) p14).d = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$l v4 = v0_3;
        Object v14_24;
        Object v14_7 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_7);
                v4.a = p13;
                v4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                    com.yunke.rpa.uni.BySelector v1_12 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").z("分享").w0(1);
                    v4.a = p13;
                    v4.d = 2;
                    v14_7 = com.yunke.rpa.uni.BySelector.m0(v1_12, 0, v4, 1, 0);
                    if (v14_7 != v0_1) {
                        v14_24 = ((com.yunke.rpa.uni.UiObject) v14_7);
                        if (v14_24 != null) {
                            com.yunke.rpa.uni.BySelector v1_15 = v14_24;
                            if (v1_15 != null) {
                                v4.a = p13;
                                v4.d = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v1_15, 0, 0, v4, 3, 0) != v0_1) {
                                    v4.a = p13;
                                    v4.d = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                        Object v14_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("复制链接").w0(1);
                                        v4.a = p13;
                                        v4.d = 6;
                                        v14_7 = v14_6.l0(2000, v4);
                                        if (v14_7 != v0_1) {
                                            com.yunke.rpa.uni.BySelector v1_6 = ((com.yunke.rpa.uni.UiObject) v14_7);
                                            if (v1_6 != null) {
                                                v4.a = p13;
                                                v4.d = 9;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 3, 0) != v0_1) {
                                                    v4.a = p13;
                                                    v4.d = 10;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                        p13.setShare(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "分享链接成功");
                                                    } else {
                                                        return v0_1;
                                                    }
                                                } else {
                                                    return v0_1;
                                                }
                                            } else {
                                                com.yunke.rpa.uni.BySelector v1_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("分享至").w0(1);
                                                v4.a = 0;
                                                v4.d = 7;
                                                v14_7 = com.yunke.rpa.uni.BySelector.m0(v1_7, 0, v4, 1, 0);
                                                if (v14_7 != v0_1) {
                                                    if (((com.yunke.rpa.uni.UiObject) v14_7) == null) {
                                                    } else {
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                        v4.d = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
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
                                    return v0_1;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到分享按钮");
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            com.yunke.rpa.uni.BySelector v1_14 = com.yunke.rpa.api.By.a.X("com.xingin.xhs:id/moreOperateIV").w0(1);
                            v4.a = p13;
                            v4.d = 3;
                            v14_7 = com.yunke.rpa.uni.BySelector.m0(v1_14, 0, v4, 1, 0);
                            if (v14_7 != v0_1) {
                                v14_24 = ((com.yunke.rpa.uni.UiObject) v14_7);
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
            case 1:
                p13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 2:
                p13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 3:
                p13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 4:
                p13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 5:
                p13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 6:
                p13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 9:
                p13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 10:
                p13 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object W(com.yunke.repository.model.TiktokGrowUpSettingEntity p18, com.yunke.repository.db.table.AppInstanceModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$m)) {
            v2_1 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$m(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$m) p20);
            Object v3_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$m) p20).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$m) p20).h = (v3_2 - -2147483648);
            }
        }
        int v12_5;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v13_2;
        int v4_6;
        Object v11_10;
        int v12_7;
        String v8_1;
        int v4_4;
        String v1_7 = v2_1.f;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_0 = 3;
        String v8_0 = 0;
        int v9_0 = 1;
        switch (v2_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                if (p18.getKeywordSearch() != 1) {
                    v4_4 = 0;
                } else {
                    String v1_47 = p18.getKeywordList();
                    if ((v1_47 != null) && (v1_47.length() != 0)) {
                        Object v11_0 = p18.getKeywordList();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v11_0);
                        String v1_3 = kotlin.text.StringsKt.split$default(v11_0, new String[] {","}), 0, 0, 6, 0);
                        int v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_3, 10));
                        String v1_4 = v1_3.iterator();
                        while (v1_4.hasNext()) {
                            v4_1.add(kotlin.text.StringsKt.trim(((String) v1_4.next())).toString());
                        }
                        String v1_6 = new java.util.ArrayList();
                        int v4_2 = v4_1.iterator();
                        while (v4_2.hasNext()) {
                            Object v11_4 = v4_2.next();
                            if (((String) v11_4).length() > 0) {
                                v1_6.add(v11_4);
                            }
                        }
                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.f.addAll(v1_6);
                        v4_4 = 1;
                    }
                }
                v2_1.a = this;
                v2_1.b = p18;
                v2_1.c = p19;
                v2_1.d = v4_4;
                v2_1.h = 1;
                v1_7 = this.C(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m, v2_1);
                if (v1_7 != v3_1) {
                    v12_5 = p18;
                    v11_10 = p19;
                    v13_2 = this;
                    String v1_9 = ((String) v1_7);
                    if ((v1_9 != null) && (!android.text.TextUtils.isEmpty(v1_9))) {
                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.l = v1_9;
                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.p = 0;
                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.q = "";
                        v2_1.a = v13_2;
                        v2_1.b = v12_5;
                        v2_1.c = v11_10;
                        v2_1.d = v4_4;
                        v2_1.h = 2;
                        if (v13_2.y(v2_1) != v3_1) {
                            if (v12_5.getDiscoverRecommend() == 1) {
                                v8_0 = 1;
                            }
                            v2_1.a = v13_2;
                            v2_1.b = v11_10;
                            v2_1.c = 0;
                            v2_1.d = v4_4;
                            v2_1.e = v8_0;
                            v2_1.h = 3;
                            if (v13_2.R(v2_1) != v3_1) {
                                v8_1 = v4_4;
                                v4_6 = v8_0;
                                v12_7 = v13_2;
                                String v1_14 = kotlinx.coroutines.Dispatchers.getMain();
                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v13_4 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$n(v11_10, 0);
                                v2_1.a = v12_7;
                                v2_1.b = v11_10;
                                v2_1.d = v8_1;
                                v2_1.e = v4_6;
                                v2_1.h = 4;
                                if (kotlinx.coroutines.BuildersKt.withContext(v1_14, v13_4, v2_1) != v3_1) {
                                    v2_1.a = v12_7;
                                    v2_1.b = v11_10;
                                    v2_1.d = v8_1;
                                    v2_1.e = v4_6;
                                    v2_1.h = 5;
                                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v2_1) != v3_1) {
                                        v2_1.a = v12_7;
                                        v2_1.b = v11_10;
                                        v2_1.d = v8_1;
                                        v2_1.e = v4_6;
                                        v2_1.h = 6;
                                        v1_7 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v2_1);
                                        if (v1_7 != v3_1) {
                                            if (((Boolean) v1_7).booleanValue()) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                v2_1.a = v12_7;
                                                v2_1.b = v11_10;
                                                v2_1.d = v8_1;
                                                v2_1.e = v4_6;
                                                v2_1.h = 7;
                                                if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v2_1) != v3_1) {
                                                    v2_1.a = v12_7;
                                                    v2_1.b = v11_10;
                                                    v2_1.d = v8_1;
                                                    v2_1.e = v4_6;
                                                    v2_1.h = 8;
                                                    v1_7 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.d0(v2_1);
                                                    if (v1_7 != v3_1) {
                                                        String v1_26 = ((com.yunke.repository.model.TiktokSendActionModel) v1_7);
                                                        if (!android.text.TextUtils.isEmpty(v1_26.getId())) {
                                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.n = v1_26.getId();
                                                            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.o = v1_26.getName();
                                                            v2_1.a = v12_7;
                                                            v2_1.b = v11_10;
                                                            v2_1.d = v8_1;
                                                            v2_1.e = v4_6;
                                                            v2_1.h = 9;
                                                            v1_7 = com.yunke.helper.script.growupnew.XhsBaseUtilScript.a.a(v2_1);
                                                            if (v1_7 != v3_1) {
                                                                if (((Boolean) v1_7).booleanValue()) {
                                                                    com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_GROW_UP");
                                                                    String v1_33 = new java.util.ArrayList();
                                                                    if ((v4_6 == 0) || (v8_1 == null)) {
                                                                        if (v8_1 == null) {
                                                                            if (v4_6 != 0) {
                                                                                v1_33.add(new com.yunke.helper.script.growupnew.GrowUpTask("浏览推荐视频", 0, 2, 0));
                                                                                int v4_10 = com.yunke.helper.script.Script.a.n();
                                                                                int v5_1 = v1_33.size();
                                                                                StringBuilder v7_2 = new StringBuilder();
                                                                                v7_2.append("生成首页浏览任务列表，共");
                                                                                v7_2.append(v5_1);
                                                                                v7_2.append("个任务");
                                                                                com.yunke.util.j.a(v4_10, v7_2.toString());
                                                                            }
                                                                        } else {
                                                                            int v4_12 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.f.iterator();
                                                                            while (v4_12.hasNext()) {
                                                                                v1_33.add(new com.yunke.helper.script.growupnew.GrowUpTask("搜索浏览", ((String) v4_12.next())));
                                                                            }
                                                                            int v4_14 = com.yunke.helper.script.Script.a.n();
                                                                            int v5_4 = v1_33.size();
                                                                            StringBuilder v7_4 = new StringBuilder();
                                                                            v7_4.append("生成搜索浏览任务列表，共");
                                                                            v7_4.append(v5_4);
                                                                            v7_4.append("个任务");
                                                                            com.yunke.util.j.a(v4_14, v7_4.toString());
                                                                        }
                                                                    } else {
                                                                        int v4_16 = kotlin.collections.CollectionsKt.toMutableList(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.f);
                                                                        while (!v4_16.isEmpty()) {
                                                                            int v5_12 = kotlin.collections.CollectionsKt.take(v4_16, kotlin.ranges.RangesKt.coerceAtMost(kotlin.random.Random.Default.nextInt(v9_0, v5_0), v4_16.size()));
                                                                            v4_16.removeAll(v5_12);
                                                                            int v5_13 = v5_12.iterator();
                                                                            while (v5_13.hasNext()) {
                                                                                v1_33.add(new com.yunke.helper.script.growupnew.GrowUpTask("搜索浏览", ((String) v5_13.next())));
                                                                            }
                                                                            v1_33.add(new com.yunke.helper.script.growupnew.GrowUpTask("浏览推荐视频", 0, 2, 0));
                                                                            v5_0 = 3;
                                                                            v9_0 = 1;
                                                                        }
                                                                        int v4_18 = com.yunke.helper.script.Script.a.n();
                                                                        int v5_8 = v1_33.size();
                                                                        StringBuilder v7_8 = new StringBuilder();
                                                                        v7_8.append("生成混合任务列表，共");
                                                                        v7_8.append(v5_8);
                                                                        v7_8.append("个任务");
                                                                        com.yunke.util.j.a(v4_18, v7_8.toString());
                                                                    }
                                                                    if (v1_33.isEmpty()) {
                                                                        return "没有生成任务";
                                                                    } else {
                                                                        v2_1.a = 0;
                                                                        v2_1.b = 0;
                                                                        v2_1.h = 10;
                                                                        String v1_35 = v12_7.a0(v1_33, v11_10, v2_1);
                                                                        if (v1_35 != v3_1) {
                                                                            return v1_35;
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
                v4_4 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_5 = ((com.yunke.repository.model.TiktokGrowUpSettingEntity) v2_1.b);
                v13_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 2:
                v4_4 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.c);
                v12_5 = ((com.yunke.repository.model.TiktokGrowUpSettingEntity) v2_1.b);
                v13_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                v4_6 = v2_1.e;
                v8_1 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_7 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 4:
                v4_6 = v2_1.e;
                v8_1 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_7 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 5:
                v4_6 = v2_1.e;
                v8_1 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_7 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 6:
                v4_6 = v2_1.e;
                v8_1 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_7 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 7:
                v4_6 = v2_1.e;
                v8_1 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_7 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 8:
                v4_6 = v2_1.e;
                v8_1 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_7 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 9:
                v4_6 = v2_1.e;
                v8_1 = v2_1.d;
                v11_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v12_7 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_7);
                return v1_7;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object Y(com.yunke.repository.model.TiktokGrowUpSettingEntity p6, com.yunke.repository.db.table.AppInstanceModel p7, com.yunke.common.net.entity.TaskEntity p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$o v0_2;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$o)) {
            v0_2 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$o(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$o) p9);
            Object v1_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$o) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$o) p9).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v7_2;
        Throwable v6_2;
        String v9_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.e;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v9_1);
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.e.clear();
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.f.clear();
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.h = 0;
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.i = 0;
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j.clear();
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k.clear();
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g = p6;
                if (p8 != null) {
                    Throwable v8_1 = p8.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "data.taskKey");
                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m = v8_1;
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
                        v9_1 = this.W(p6, p7, v0_2);
                    } catch (Exception) {
                        v7_2 = this;
                        v6_2 = "";
                        v7_2.P(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m, android.text.TextUtils.isEmpty(v6_2));
                        return v6_2;
                    } catch (Throwable v6_1) {
                        Throwable v8_5 = v6_1;
                        v6_2 = "";
                        v7_2 = this;
                    }
                    if (v9_1 != v1_1) {
                        v7_2 = this;
                        String v9_11 = ((String) v9_1);
                        v6_2 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m;
                        v7_2 = v7_2.P(v6_2, android.text.TextUtils.isEmpty(v9_11));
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
                    v7_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    v9_11 = ((String) v9_1);
                    v6_2 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m;
                    v7_2 = v7_2.P(v6_2, android.text.TextUtils.isEmpty(v9_11));
                    return v9_11;
                }
            }
        } catch (Exception) {
            v7_2.P(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m, android.text.TextUtils.isEmpty(v6_2));
            return v6_2;
        } catch (Throwable v8_5) {
        }
        v7_2.P(com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.m, android.text.TextUtils.isEmpty(v6_2));
        throw v8_5;
    }

    public final Object a0(java.util.List p19, com.yunke.repository.db.table.AppInstanceModel p20, kotlin.coroutines.Continuation p21)
    {
        String v2_0;
        int v1_2;
        if (!(p21 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$p)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$p(this, p21);
        } else {
            v1_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$p) p21);
            String v2_14 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$p) p21).h;
            if ((v2_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$p) p21).h = (v2_14 - -2147483648);
                v2_0 = this;
            }
        }
        int v1_1;
        String v2_13;
        String v0_5;
        int v16_0;
        String v0_1;
        String v4_2;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v11_0;
        String v10_0;
        String v12_2;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v11_1;
        String v10_1;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v13_0;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v11_2;
        String v4_0;
        String v2_8;
        StringBuilder v17_2;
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
                v13_0 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v17_2 = "任务被中断";
            } else {
                if (v4_1 == 2) {
                    v4_2 = v1_2.e;
                    v10_1 = v1_2.d;
                    v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.c);
                    v12_2 = ((java.util.List) v1_2.b);
                    v13_0 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v1_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    v17_2 = "任务被中断";
                } else {
                    if (v4_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        String v4_8 = v1_2.e;
                        v10_1 = v1_2.d;
                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v11_7 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.c);
                        v12_2 = ((java.util.List) v1_2.b);
                        v13_0 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v1_2.a);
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
        if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.Q(v1_5.getCollectRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object l(kotlin.coroutines.Continuation p4)
    {
        Boolean v4_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
        if (v4_0 != null) {
            if (v4_0.getCommentEnable() == 1) {
                if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.b) {
                    if (v4_0.getCommentType() == 2) {
                        int v1_1 = v4_0.getCommentContent();
                        if ((v1_1 == 0) || (v1_1.length() == 0)) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.Q(v4_0.getCommentRate()));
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

    public final Object m(String p18, com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$a)) {
            v2_1 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$a(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$a) p20);
            String v3_41 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$a) p20).g;
            if ((v3_41 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$a) p20).g = (v3_41 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$a v6 = v2_1;
        boolean v12_11;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_16;
        Object v4_5;
        boolean v12_12;
        String v3_1;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_1;
        String v10_1;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_20;
        String v3_22;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_3;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_22;
        String v3_23;
        String v2_6;
        Object v4_12;
        boolean v12_1;
        String v3_25;
        Object v4_14;
        String v3_27;
        Object v1_29;
        String v3_11;
        boolean v13_8;
        boolean v13_9;
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_11;
        int v20_1;
        int v14_0;
        Object v4_1;
        boolean v12_9;
        Object v1_1 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                v20_1 = 0;
                kotlin.ResultKt.throwOnFailure(v1_1);
                Object v1_2 = p19.getThirdUserNickname();
                String v3_13 = p19.getTitle();
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_13 = new StringBuilder();
                v5_13.append(v1_2);
                v5_13.append(v3_13);
                Object v1_3 = v5_13.toString();
                String v3_14 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
                if (v3_14 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_14);
                    if ((v3_14.getDmSkipReplied() == 1) && (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.e.contains(v1_3))) {
                        v6.g = 1;
                        if (this.I(v6) != v2_2) {
                            v6.g = 2;
                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
                                v6.g = 3;
                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("发送过私信", v6) != v2_2) {
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        }
                    }
                }
                String v3_18 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.e;
                if (v3_18.contains(v1_3)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送私信，不过滤");
                } else {
                    v3_18.add(v1_3);
                }
                Object v1_6 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
                if (v1_6 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
                    if (v1_6.getDmSkipEnterprise() == 1) {
                        Object v1_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("小红书号：").w0(1);
                        v6.a = this;
                        v3_11 = p18;
                        v6.b = p18;
                        v5_11 = p19;
                        v6.c = p19;
                        v6.g = 4;
                        v1_1 = v1_11.l0(2000, v6);
                        if (v1_1 != v2_2) {
                            v12_1 = this;
                            if (((com.yunke.rpa.uni.UiObject) v1_1) != null) {
                                v6.a = v12_1;
                                v6.b = v3_11;
                                v6.c = v5_11;
                                v6.g = 8;
                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                    v5_3 = v3_11;
                                    v3_1 = v5_11;
                                    v6.a = v12_1;
                                    v6.b = v5_3;
                                    v6.c = v3_1;
                                    v6.g = 9;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备给联系人发送私信", v6) != v2_2) {
                                        v6.a = v12_1;
                                        v6.b = v5_3;
                                        v6.c = v3_1;
                                        v6.g = 10;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                            v6.a = v12_1;
                                            v6.b = v5_3;
                                            v6.c = v3_1;
                                            v6.g = 11;
                                            v1_1 = v12_1.B(v6);
                                            if (v1_1 != v2_2) {
                                                if (((Boolean) v1_1).booleanValue()) {
                                                    v6.a = v12_1;
                                                    v6.b = v5_3;
                                                    v6.c = v3_1;
                                                    v6.g = 12;
                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v2_2) {
                                                        Object v1_27 = com.yunke.rpa.api.By.a.q("EditText").r(1).w0(1);
                                                        v6.a = v12_1;
                                                        v6.b = v5_3;
                                                        v6.c = v3_1;
                                                        v6.g = 13;
                                                        v1_1 = v1_27.l0(2000, v6);
                                                        if (v1_1 != v2_2) {
                                                            Object v1_28 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                            if (v1_28 != null) {
                                                                v3_23 = v1_28;
                                                                v1_29 = v3_1;
                                                                v13_8 = v12_1;
                                                                v12_9 = v5_3;
                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_17;
                                                                Object v4_8 = com.yunke.helper.script.Script.a.n();
                                                                if (v3_23 == null) {
                                                                    v5_17 = v20_1;
                                                                } else {
                                                                    v5_17 = 1;
                                                                }
                                                                int v14_3 = new StringBuilder();
                                                                v14_3.append("checkContacts eitNode =");
                                                                v14_3.append(v5_17);
                                                                v14_3.append(" ");
                                                                com.yunke.util.j.a(v4_8, v14_3.toString());
                                                                if (v3_23 != null) {
                                                                    v6.a = v13_8;
                                                                    v6.b = v12_9;
                                                                    v6.c = v1_29;
                                                                    v6.d = v3_23;
                                                                    v6.g = 17;
                                                                    v14_0 = v20_1;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_23, 0, 0, v6, 2, 0) != v2_2) {
                                                                        v4_12 = v1_29;
                                                                        v5_20 = v12_9;
                                                                        v12_11 = v13_8;
                                                                        v6.a = v12_11;
                                                                        v6.b = v5_20;
                                                                        v6.c = v4_12;
                                                                        v6.d = v3_23;
                                                                        v6.g = 18;
                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(800, v6) != v2_2) {
                                                                            v3_23.K0(v5_20, v14_0);
                                                                            v6.a = v12_11;
                                                                            v6.b = v5_20;
                                                                            v6.c = v4_12;
                                                                            v3_25 = 0;
                                                                            v6.d = 0;
                                                                            v6.g = 19;
                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(800, v6) != v2_2) {
                                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v14_0, v14_0, 2, v3_25);
                                                                                v6.a = v12_11;
                                                                                v6.b = v5_20;
                                                                                v6.c = v4_12;
                                                                                v6.g = 20;
                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(800, v6) != v2_2) {
                                                                                    v3_27 = v4_12;
                                                                                    v4_14 = v5_20;
                                                                                    v5_22 = v12_11;
                                                                                    Object v1_45 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1);
                                                                                    v6.a = v5_22;
                                                                                    v6.b = v4_14;
                                                                                    v6.c = v3_27;
                                                                                    v6.g = 21;
                                                                                    v1_1 = v1_45.l0(2000, v6);
                                                                                    if (v1_1 != v2_2) {
                                                                                        v13_9 = v5_22;
                                                                                        v10_1 = v3_27;
                                                                                        v12_12 = v4_14;
                                                                                        String v3_29 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                        if (v3_29 != null) {
                                                                                            if ((!v3_29.isClickable()) || (!v3_29.isEnabled())) {
                                                                                                v6.a = v13_9;
                                                                                                v6.b = v12_12;
                                                                                                v6.c = v10_1;
                                                                                                v6.g = 23;
                                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_29, 0, 0, v6, 2, 0) != v2_2) {
                                                                                                    v3_22 = v10_1;
                                                                                                    v4_5 = v12_12;
                                                                                                    v5_16 = v13_9;
                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode clicks=");
                                                                                                    int v7_15 = new StringBuilder();
                                                                                                    v7_15.append("发送私信\"");
                                                                                                    v7_15.append(v4_5);
                                                                                                    v7_15.append("\"完成");
                                                                                                    int v7_16 = v7_15.toString();
                                                                                                    v6.a = v5_16;
                                                                                                    v6.b = v4_5;
                                                                                                    v6.c = v3_22;
                                                                                                    v6.g = 24;
                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v7_16, v6) != v2_2) {
                                                                                                        v3_22.setDmContent(v4_5);
                                                                                                        v6.a = 0;
                                                                                                        v6.b = 0;
                                                                                                        v6.c = 0;
                                                                                                        v6.g = 25;
                                                                                                        if (v5_16.I(v6) != v2_2) {
                                                                                                            v6.g = 26;
                                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                                                                                com.yunke.rpa.uni.UiObject.u(v3_29, v14_0, v14_0, 2, 0);
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode click=");
                                                                                                v3_22 = v10_1;
                                                                                                v4_5 = v12_12;
                                                                                                v5_16 = v13_9;
                                                                                            }
                                                                                        } else {
                                                                                            v6.a = v3_29;
                                                                                            v6.b = 0;
                                                                                            v6.c = 0;
                                                                                            v6.g = 22;
                                                                                            if (v13_9.I(v6) != v2_2) {
                                                                                                v2_6 = v3_29;
                                                                                                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_24;
                                                                                                Object v1_67 = com.yunke.helper.script.Script.a.n();
                                                                                                if (v2_6 == null) {
                                                                                                    v5_24 = v14_0;
                                                                                                } else {
                                                                                                    v5_24 = 1;
                                                                                                }
                                                                                                String v2_8 = new StringBuilder();
                                                                                                v2_8.append("privateLetterSendNode =");
                                                                                                v2_8.append(v5_24);
                                                                                                v2_8.append(" ");
                                                                                                com.yunke.util.j.a(v1_67, v2_8.toString());
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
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
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    v6.a = 0;
                                                                    v6.b = 0;
                                                                    v6.c = 0;
                                                                    v6.g = 15;
                                                                    if (v13_8.I(v6) != v2_2) {
                                                                        v6.g = 16;
                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                Object v1_33 = com.yunke.rpa.api.By.a.q("EditText").r0("输入你的问题").r(1);
                                                                v6.a = v12_1;
                                                                v6.b = v5_3;
                                                                v6.c = v3_1;
                                                                v6.g = 14;
                                                                v1_1 = v1_33.l0(2000, v6);
                                                                if (v1_1 != v2_2) {
                                                                    v4_1 = v5_3;
                                                                    v5_1 = v12_1;
                                                                    v3_23 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    v1_29 = v3_1;
                                                                    v12_9 = v4_1;
                                                                    v13_8 = v5_1;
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
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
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
                                v6.a = 0;
                                v6.b = 0;
                                v6.c = 0;
                                v6.g = 5;
                                if (v12_1.I(v6) != v2_2) {
                                    v6.g = 6;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到小红书号，返回");
                                        v6.g = 7;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("过滤跳过企业号/V作者", v6) != v2_2) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                        }
                    }
                }
                v3_11 = p18;
                v5_11 = p19;
                v12_1 = this;
            case 1:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v20_1 = 0;
                String v3_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_10 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_11 = v3_10;
                v3_11 = v5_10;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 8:
                v20_1 = 0;
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v5_3 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v20_1 = 0;
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v5_3 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v20_1 = 0;
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v5_3 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v20_1 = 0;
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v5_3 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v20_1 = 0;
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v5_3 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                v20_1 = 0;
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v5_3 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 14:
                v20_1 = 0;
                v3_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v4_1 = ((String) v6.b);
                v5_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 15:
                v20_1 = 0;
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 16:
                v20_1 = 0;
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
            case 17:
                v3_23 = ((com.yunke.rpa.uni.UiObject) v6.d);
                v4_12 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v5_20 = ((String) v6.b);
                v12_11 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_0 = 0;
                break;
            case 18:
                v3_23 = ((com.yunke.rpa.uni.UiObject) v6.d);
                v4_12 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v5_20 = ((String) v6.b);
                v12_11 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_0 = 0;
                break;
            case 19:
                String v3_46 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                Object v4_22 = ((String) v6.b);
                com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v5_27 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_0 = 0;
                v12_11 = v5_27;
                v5_20 = v4_22;
                v4_12 = v3_46;
                v3_25 = 0;
                break;
            case 20:
                v3_27 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v4_14 = ((String) v6.b);
                v5_22 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_0 = 0;
                break;
            case 21:
                String v3_32 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                Object v4_17 = ((String) v6.b);
                String v10_3 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_9 = v10_3;
                v14_0 = 0;
                v12_12 = v4_17;
                v10_1 = v3_32;
                break;
            case 22:
                v2_6 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_0 = 0;
                break;
            case 23:
                v3_22 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v4_5 = ((String) v6.b);
                v5_16 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 24:
                v3_22 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.c);
                v4_5 = ((String) v6.b);
                v5_16 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 25:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 26:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object p(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.Q(v1_5.getFollowAfterInteractRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object q(kotlin.coroutines.Continuation p1)
    {
        if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.b) {
            Boolean v1_5 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
            if (v1_5 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.Q(v1_5.getLiveFollowRate()));
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object r(kotlin.coroutines.Continuation p3)
    {
        if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.b) {
            Integer v3_5 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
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
        if (!(p20 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$d)) {
            v1_1 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$d(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$d) p20);
            com.yunke.helper.script.growupnew.XHSGrowUpBaseScript v2_2 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$d) p20).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$d) p20).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$d v6 = v1_1;
        Object v3_2;
        int v4_10;
        int v15_1;
        int v20_1;
        Object v0_26;
        Object v3_5;
        Object v10_0;
        Object v0_1 = v6.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_26 = p18;
                v6.a = p18;
                v6.d = 1;
                v20_1 = 1;
                v15_1 = 0;
                if (com.yunke.rpa.uni.UiObject.B(p19, 0, 0, v6, 2, 0) != v1_2) {
                    v6.a = v0_26;
                    v6.d = 2;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1500, v6) != v1_2) {
                        v3_2 = v0_26;
                        Object v0_29 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注");
                        v6.a = v3_2;
                        v6.d = 3;
                        v0_1 = v0_29.l0(1000, v6);
                        if (v0_1 != v1_2) {
                            Object v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            if (v0_2 == null) {
                                Object v0_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("回关").r(v20_1);
                                v6.a = v3_2;
                                v6.d = 6;
                                v0_1 = v0_10.l0(1000, v6);
                                if (v0_1 != v1_2) {
                                    v10_0 = v3_2;
                                    Object v3_4 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                    if (v3_4 == null) {
                                        v6.a = 0;
                                        v6.d = 9;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v15_1, v15_1, 2, 0);
                                            v6.d = 10;
                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v1_2) {
                                                v4_10 = 1;
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_10);
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        if ((!v3_4.isClickable()) || (!v3_4.isEnabled())) {
                                            v6.a = v10_0;
                                            v6.d = 7;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_4, 0, 0, v6, 2, 0) != v1_2) {
                                                v3_5 = v10_0;
                                                v10_0 = v3_5;
                                                v10_0.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                v6.a = 0;
                                                v6.d = 8;
                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("关注联系人", v6) != v1_2) {
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v3_4, v15_1, v15_1, 2, 0);
                                        }
                                    }
                                } else {
                                }
                            } else {
                                if ((!v0_2.isClickable()) || (!v0_2.isEnabled())) {
                                    v6.a = v3_2;
                                    v6.d = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v0_2, 0, 0, v6, 2, 0) != v1_2) {
                                        v3_2.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(v20_1));
                                        v6.a = v3_2;
                                        v6.d = 5;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("关注联系人", v6) != v1_2) {
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v0_2, v15_1, v15_1, 2, 0);
                                }
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                Object v3_18 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_26 = v3_18;
                v20_1 = 1;
                v15_1 = 0;
                break;
            case 2:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                v15_1 = 0;
                break;
            case 3:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                v15_1 = 0;
                break;
            case 4:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                v15_1 = 0;
                break;
            case 5:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v20_1 = 1;
                v15_1 = 0;
                break;
            case 6:
                v3_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v15_1 = 0;
                break;
            case 7:
                v3_5 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v15_1 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v15_1 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v15_1 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_10 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_10);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object u(boolean p11, kotlin.coroutines.Continuation p12)
    {
        java.util.List v12_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
        if (v12_0 != null) {
            java.util.List v12_5;
            int v0_7;
            if (p11 == 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_0);
                java.util.List v12_30 = v12_0.getDmContent();
                int v4_0 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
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
                    v0_7 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.i;
                } else {
                    if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k.isEmpty()) {
                        int v11_13 = (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.i % com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k.size());
                        java.util.List v12_28 = ((String) com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k.get(v11_13));
                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.i = ((v11_13 + 1) % com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.k.size());
                        return v12_28;
                    } else {
                        return "";
                    }
                }
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_0);
                int v4_6 = v12_0.getCommentContent();
                java.util.List v12_29 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.g;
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
                    v0_7 = com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.h;
                } else {
                    if (!com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j.isEmpty()) {
                        int v11_4 = (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.h % com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j.size());
                        java.util.List v12_16 = ((String) com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j.get(v11_4));
                        com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.h = ((v11_4 + 1) % com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.j.size());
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
                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.i = v0_10;
                    return v12_11;
                } else {
                    com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.h = v0_10;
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

    public final Object w(kotlin.coroutines.Continuation p7)
    {
        Object v0_3;
        if (!(p7 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$e)) {
            v0_3 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$e(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$e) p7);
            int v1_3 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$e) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$e) p7).c = (v1_3 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_3.c;
        int v3_0 = 1;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(3000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_9 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if (v7_9 != null) {
            if (!v7_9.isEmpty()) {
                java.util.Iterator v7_10 = v7_9.iterator();
                if (v7_10.hasNext()) {
                    Object v0_8 = v7_10.next();
                    if (v7_10.hasNext()) {
                        int v1_8 = ((com.yunke.rpa.uni.UiObject) v0_8).l().bottom;
                        do {
                            boolean v2_2 = v7_10.next();
                            int v3_5 = ((com.yunke.rpa.uni.UiObject) v2_2).l().bottom;
                            if (v1_8 < v3_5) {
                                v0_8 = v2_2;
                                v1_8 = v3_5;
                            }
                        } while(v7_10.hasNext());
                        return v0_8;
                    } else {
                        return v0_8;
                    }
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

    public final Object x(kotlin.coroutines.Continuation p7)
    {
        Object v0_3;
        if (!(p7 instanceof com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$f)) {
            v0_3 = new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$f(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$f) p7);
            int v1_3 = ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$f) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$f) p7).c = (v1_3 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_3.c;
        int v3_0 = 1;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(3000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_9 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if (v7_9 != null) {
            if (!v7_9.isEmpty()) {
                java.util.Iterator v7_10 = v7_9.iterator();
                if (v7_10.hasNext()) {
                    Object v0_8 = v7_10.next();
                    if (v7_10.hasNext()) {
                        int v1_8 = ((com.yunke.rpa.uni.UiObject) v0_8).l().top;
                        do {
                            boolean v2_2 = v7_10.next();
                            int v3_5 = ((com.yunke.rpa.uni.UiObject) v2_2).l().top;
                            if (v1_8 > v3_5) {
                                v0_8 = v2_2;
                                v1_8 = v3_5;
                            }
                        } while(v7_10.hasNext());
                        return v0_8;
                    } else {
                        return v0_8;
                    }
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

    public final Object y(kotlin.coroutines.Continuation p1)
    {
        this.z(0);
        return kotlin.Unit.INSTANCE;
    }
}
