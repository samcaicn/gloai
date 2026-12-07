package com.yunke.helper.script;
public final class XhsExtensionGuestScript {
    private static String A;
    private static boolean B;
    private static final java.util.List C;
    private static int D;
    private static boolean E;
    private static long F;
    private static int G;
    private static int H;
    private static String I;
    private static boolean J;
    public static final int K;
    public static final com.yunke.helper.script.XhsExtensionGuestScript a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokTaskConfigModel c;
    private static final kotlin.Lazy d;
    private static String e;
    private static String f;
    private static boolean g;
    private static boolean h;
    private static long i;
    private static boolean j;
    private static java.util.List k;
    private static boolean l;
    private static String m;
    private static final java.util.List n;
    private static final java.util.List o;
    private static boolean p;
    private static java.util.List q;
    private static long r;
    private static String s;
    private static int t;
    private static boolean u;
    private static com.yunke.repository.db.table.AppInstanceModel v;
    private static java.util.List w;
    private static java.util.List x;
    private static java.util.List y;
    private static float z;

    static XhsExtensionGuestScript()
    {
        com.yunke.helper.script.XhsExtensionGuestScript.a = new com.yunke.helper.script.XhsExtensionGuestScript();
        com.yunke.helper.script.XhsExtensionGuestScript.b = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.d = kotlin.LazyKt.lazy(com.yunke.helper.script.XhsExtensionGuestScript$d.a);
        com.yunke.helper.script.XhsExtensionGuestScript.e = "";
        com.yunke.helper.script.XhsExtensionGuestScript.f = "";
        com.yunke.helper.script.XhsExtensionGuestScript.k = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.m = "";
        com.yunke.helper.script.XhsExtensionGuestScript.n = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.o = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.q = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.s = "";
        com.yunke.helper.script.XhsExtensionGuestScript.w = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.x = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.y = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.A = "";
        com.yunke.helper.script.XhsExtensionGuestScript.C = new java.util.ArrayList();
        com.yunke.helper.script.XhsExtensionGuestScript.I = "";
        com.yunke.helper.script.XhsExtensionGuestScript.K = 8;
        return;
    }

    private XhsExtensionGuestScript()
    {
        return;
    }

    private final void A(String p6, int p7)
    {
        kotlin.jvm.internal.Ref$IntRef v0_2 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.script.XhsExtensionGuestScript$getAi$1 v1_0 = com.yunke.helper.script.XhsExtensionGuestScript.n;
        int v2_7 = v1_0.size();
        int v3_2 = new StringBuilder();
        v3_2.append("getAiReply count");
        v3_2.append(p7);
        v3_2.append(" aiTextList=");
        v3_2.append(v2_7);
        v3_2.append(" ");
        com.yunke.util.j.a(v0_2, v3_2.toString());
        kotlin.jvm.internal.Ref$IntRef v0_3 = new kotlin.jvm.internal.Ref$IntRef();
        v0_3.element = p7;
        if (p7 > 1) {
            Thread.sleep(5000);
        }
        if ((v0_3.element <= 25) && ((!this.p()) && ((p7 < 40) && (v1_0.size() == 0)))) {
            com.yunke.common.net.d.witchNewWxz().q0(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("executeId", p6))).enqueue(new com.yunke.helper.script.XhsExtensionGuestScript$getAi$1(v0_3, p6));
        }
        return;
    }

    static synthetic void A0(com.yunke.helper.script.XhsExtensionGuestScript p0, com.yunke.repository.model.TiktokTaskConfigModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.z0(p1, p2);
        return;
    }

    static synthetic void B(com.yunke.helper.script.XhsExtensionGuestScript p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.A(p1, p2);
        return;
    }

    private final void B0(com.yunke.repository.model.XHSExecuteVideoModel p18, com.yunke.repository.model.XHSContactsModel p19)
    {
        com.yunke.helper.script.XhsExtensionGuestScript.G = (com.yunke.helper.script.XhsExtensionGuestScript.G + 1);
        int v0_8 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        int v1_0 = 0;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_8 = 0;
        }
        int v0_6;
        if (v0_8.getFollowMax() >= com.yunke.helper.script.XhsExtensionGuestScript.y.size()) {
            v0_6 = com.yunke.helper.script.XhsExtensionGuestScript.y.size();
        } else {
            int v0_7 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v0_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_7 = 0;
            }
            v0_6 = v0_7.getFollowMax();
        }
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.script.XhsExtensionGuestScript.e)) {
            com.yunke.repository.model.TiktokTaskConfigModel v3_4 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v3_4 = 0;
            }
            if (v3_4.getTodayMatch() > 0) {
                com.yunke.repository.model.TiktokTaskConfigModel v3_6 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v3_6 != null) {
                    v1_0 = v3_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                }
                v0_6 += v1_0.getTodayMatch();
            }
        }
        int v1_3 = new kotlin.jvm.internal.Ref$ObjectRef();
        com.yunke.helper.script.XhsExtensionGuestScript$postItemHistory$1 v2_6 = new com.yunke.repository.model.XHSLogModel(0, 0, 0, 0, 15, 0);
        v1_3.element = v2_6;
        v2_6.setExecuteId(this.S().getExecuteId());
        ((com.yunke.repository.model.XHSLogModel) v1_3.element).setExecuteUser(this.S().getExecuteUser());
        ((com.yunke.repository.model.XHSLogModel) v1_3.element).setTodayMatch(v0_6);
        com.yunke.repository.model.TiktokTaskConfigModel v3_13 = new com.yunke.repository.model.XHSExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        v3_13.setUrl(p18.getUrl());
        v3_13.setAuthor(p18.getAuthor());
        v3_13.setTitle(p18.getTitle());
        v3_13.setLookCommentNumber(v0_6);
        v3_13.getCustomers().add(p19);
        ((com.yunke.repository.model.XHSLogModel) v1_3.element).getVideos().add(v3_13);
        com.yunke.common.net.d.witchNewWxz().H2(((com.yunke.repository.model.XHSLogModel) v1_3.element)).enqueue(new com.yunke.helper.script.XhsExtensionGuestScript$postItemHistory$1(v1_3));
        return;
    }

    private final void C(String p14, com.yunke.repository.model.XHSContactsModel p15)
    {
        try {
            String v1 = p14;
        } catch (Exception) {
            v1 = p14;
            p15.setComment(v1);
            return;
        } catch (Exception) {
            p15.setComment(v1);
            return;
        }
        String v14_1 = kotlin.text.StringsKt.split$default(p14, new String[] {" "}), 0, 0, 6, 0);
        String v0_2 = new java.util.ArrayList();
        String v14_2 = v14_1.iterator();
        while (v14_2.hasNext()) {
            String v2_0 = v14_2.next();
            if (!kotlin.text.StringsKt.isBlank(((String) v2_0))) {
                v0_2.add(v2_0);
            }
        }
        boolean v6 = "\\d+分钟前";
        int v8 = "昨天";
        String v14_4 = kotlin.collections.CollectionsKt.listOf(new String[] {"刚刚", "\\d{2}-\\d{2}"}));
        String v2_3 = v0_2.size();
        String v3_0 = 1;
        while (v3_0 < v2_3) {
            String v4_2 = ((String) v0_2.get(v3_0));
            if ((v14_4 == null) || (!v14_4.isEmpty())) {
                String v5_2 = v14_4.iterator();
                while (v5_2.hasNext()) {
                    if (new kotlin.text.Regex(((String) v5_2.next())).matches(v4_2)) {
                        String v14_6 = com.yunke.helper.script.Script.a.n();
                        String v2_5 = new StringBuilder();
                        v2_5.append("找到时间内容：第");
                        v2_5.append(v3_0);
                        v2_5.append("个元素「");
                        v2_5.append(v4_2);
                        v2_5.append("」");
                        com.yunke.util.j.a(v14_6, v2_5.toString());
                    }
                    String v14_7;
                    if (v3_0 <= null) {
                        v14_7 = p14;
                    } else {
                        v14_7 = kotlin.collections.CollectionsKt.joinToString$default(v0_2.subList(0, v3_0), " ", 0, 0, 0, 0, 0, 62, 0);
                    }
                    String v0_4 = com.yunke.helper.script.Script.a.n();
                    String v2_8 = new StringBuilder();
                    v2_8.append("时间之前的内容：「");
                    v2_8.append(v14_7);
                    v2_8.append("」-----原始内容");
                    v2_8.append(p14);
                    com.yunke.util.j.a(v0_4, v2_8.toString());
                    p15.setComment(v14_7);
                    return;
                }
            } else {
            }
            v3_0++;
        }
        v3_0 = -1;
    }

    private final void C0(String p4, boolean p5)
    {
        android.app.Application v5_1;
        android.content.Intent v0_1 = new StringBuilder();
        v0_1.append("---getResult--result:");
        v0_1.append(p5);
        com.yunke.util.j.d(v0_1.toString());
        Class v1_0 = 3;
        if ((!this.p()) && (p5 != null)) {
            v5_1 = 3;
        } else {
            v5_1 = -1;
        }
        if (!com.yunke.helper.script.XhsExtensionGuestScript.E) {
            v1_0 = v5_1;
        }
        android.app.Application v4_3 = com.yunke.util.GsonUtils.a.d(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(v1_0));
        android.content.Intent v0_7 = new android.content.Intent();
        v0_7.putExtra("type", 2);
        v0_7.putExtra("body", v4_3);
        v0_7.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_7);
        return;
    }

    private final void D(String p17, String p18)
    {
        com.yunke.helper.script.XhsExtensionGuestScript.I = "";
        com.yunke.helper.script.XhsExtensionGuestScript.J = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.XhsExtensionGuestScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("8");
        String v2_1 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v2_1 = 0;
        }
        v1_0.setExecuteId(v2_1.getId());
        v1_0.setContent(p18);
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.XhsExtensionGuestScript$getCommentStr$2());
        return;
    }

    private final boolean D0()
    {
        com.yunke.helper.script.XhsExtensionGuestScript.u = 0;
        this.E0("评论列表异常，回到首页重新进入");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评论列表异常回首页重新进入，先尝试点击搜索按钮兜底");
        if (!this.a0(com.yunke.helper.script.XhsExtensionGuestScript.v, 1)) {
            int v1_1 = 1;
            while (v1_1 < 4) {
                if (!this.a0(com.yunke.helper.script.XhsExtensionGuestScript.v, 0)) {
                    com.yunke.rpa.api.By v3_4 = com.yunke.helper.script.Script.a.n();
                    long v4_1 = new StringBuilder();
                    v4_1.append("评论列表异常回首页重新进入搜索失败，第 ");
                    v4_1.append(v1_1);
                    v4_1.append("/3 次尝试");
                    com.yunke.util.j.a(v3_4, v4_1.toString());
                    if (v1_1 < 3) {
                        com.yunke.rpa.api.By.a.P0(2000);
                    }
                    v1_1++;
                } else {
                    return 1;
                }
            }
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评论列表异常回首页重新进入 deeplink 重试 3 次失败，再次尝试点击搜索按钮兜底");
            return this.a0(com.yunke.helper.script.XhsExtensionGuestScript.v, 1);
        } else {
            return 1;
        }
    }

    private final boolean E()
    {
        String v1_0 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        String v2_0 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_0 = 0;
        }
        int v0_1;
        if (com.yunke.helper.script.XhsExtensionGuestScript.G < v1_0.getTodayFollowMax()) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        if (v0_1 != 0) {
            String v1_2 = com.yunke.helper.script.Script.a.n();
            StringBuilder v4_0 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v4_0 != null) {
                v2_0 = v4_0;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            }
            String v2_1 = v2_0.getTodayFollowMax();
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("最多拓客数量");
            v4_2.append(v2_1);
            v4_2.append("---当前数量");
            v4_2.append(com.yunke.helper.script.XhsExtensionGuestScript.G);
            com.yunke.util.j.a(v1_2, v4_2.toString());
        }
        return v0_1;
    }

    private final void E0(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.XhsExtensionGuestScript.F) > 1000) {
            com.yunke.helper.script.XhsExtensionGuestScript.F = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final com.yunke.rpa.uni.UiObject F()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_2 = v0_0.R0("关注").P(1000);
        if (v1_2 == null) {
            v1_2 = v0_0.R0("已关注").P(1000);
        }
        if (v1_2 == null) {
            v1_2 = v0_0.R0("互相关注").P(1000);
        }
        String v2_0;
        String v0_3 = com.yunke.helper.script.Script.a.n();
        if (v1_2 != null) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("video-desc----");
        v3_1.append(v2_0);
        com.yunke.util.j.a(v0_3, v3_1.toString());
        return v1_2;
    }

    private final void F0()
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

    private final boolean G()
    {
        boolean v0_0 = this.H();
        if (!this.p()) {
            if (!v0_0) {
                boolean v0_1 = com.yunke.rpa.api.By.a;
                if (v0_1.S0("今天是你加入小红书的").w0(1).P(1000) != null) {
                    com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
                    v0_1.P0(1000);
                }
                this.J0();
                v0_1.P0(500);
                this.L0();
                v0_1.P0(500);
                this.K0();
                v0_1.P0(1000);
                v0_0 = this.H();
            }
            com.yunke.rpa.api.By.a.P0(1500);
            return v0_0;
        } else {
            return 0;
        }
    }

    private final void G0(String p5)
    {
        if (!com.yunke.helper.script.XhsExtensionGuestScript.y.contains(p5)) {
            com.yunke.helper.script.XhsExtensionGuestScript.y.add(p5);
            com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_1 = 0;
            }
            int v5_2 = ((((float) com.yunke.helper.script.XhsExtensionGuestScript.y.size()) / ((float) v0_1.getFollowMax())) * ((float) 100));
            com.yunke.helper.utils.WindowConsoleLogUtils v0_9 = com.yunke.helper.script.Script.a.n();
            String v1_1 = com.yunke.helper.script.XhsExtensionGuestScript.y.size();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("查看过的评论添加");
            v2_1.append(v1_1);
            v2_1.append("---");
            v2_1.append(v5_2);
            com.yunke.util.j.a(v0_9, v2_1.toString());
            if (com.yunke.helper.script.XhsExtensionGuestScript.z != v5_2) {
                com.yunke.helper.script.XhsExtensionGuestScript.z = v5_2;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().i("", ((int) v5_2));
            } else {
                return;
            }
        }
        return;
    }

    private final boolean H()
    {
        void v0_0 = this;
        com.yunke.repository.db.table.XHSAvatarModel v2_9 = 0;
        if (!this.p()) {
            com.yunke.repository.model.XHSExecuteUserModel v3_0 = new com.yunke.repository.model.XHSExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
            com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990650, 0);
            java.util.Date v1_24 = com.yunke.rpa.api.By.a;
            v1_24.P0(2500);
            if (com.yunke.rpa.uni.BySelector.Q(v1_24.S0("今天是你加入小红书的").w0(1), 0, 1, 0) != null) {
                com.yunke.rpa.api.By.h(v1_24, 0, 0, 2, 0);
                v1_24.P0(1000);
            }
            this.W();
            if (!this.p()) {
                String v11_10;
                java.util.Date v4_38 = v1_24.D("头像,").w0(1).P(3000);
                okhttp3.MultipartBody$Part$Companion v9_24 = com.yunke.helper.script.Script.a;
                String v10_7 = v9_24.n();
                if (v4_38 == null) {
                    v11_10 = 0;
                } else {
                    v11_10 = 1;
                }
                String v12_12;
                if (v4_38 == null) {
                    v12_12 = 0;
                } else {
                    v12_12 = v4_38.l();
                }
                boolean v13_18 = new StringBuilder();
                v13_18.append("userAvatarNode!=null ");
                v13_18.append(v11_10);
                v13_18.append(" bounds=");
                v13_18.append(v12_12);
                com.yunke.util.j.a(v10_7, v13_18.toString());
                if (v4_38 != null) {
                    String v11_0;
                    java.util.Date v1_2 = com.yunke.rpa.uni.BySelector.G(v1_24.n(v4_38.l().right, v4_38.l().top, com.blankj.utilcode.util.g1.d(), v4_38.l().bottom).m("TextView"), 0, 1, 0);
                    okhttp3.MultipartBody$Part$Companion v9_0 = v9_24.n();
                    if (v1_2 == null) {
                        v11_0 = 0;
                    } else {
                        v11_0 = 1;
                    }
                    String v12_2 = new StringBuilder();
                    v12_2.append("tvArray!=null ");
                    v12_2.append(v11_0);
                    com.yunke.util.j.a(v9_0, v12_2.toString());
                    if ((v1_2 != null) && (!v1_2.isEmpty())) {
                        okhttp3.MultipartBody$Part$Companion v9_3 = v1_2.size();
                        String v12_3 = 0;
                        boolean v13_3 = "";
                        while (v12_3 < v9_3) {
                            if (!this.p()) {
                                com.yunke.helper.script.Script v15_5 = com.yunke.helper.script.Script.a.n();
                                com.yunke.rpa.uni.UiObject v17_2 = v2_9;
                                com.yunke.repository.db.table.XHSAvatarModel v2_11 = ((com.yunke.rpa.uni.UiObject) v1_2.get(v12_3)).Q0();
                                String v5_30 = new StringBuilder();
                                v5_30.append("tvArray[");
                                v5_30.append(v12_3);
                                v5_30.append("] ");
                                v5_30.append(v2_11);
                                v5_30.append(" ");
                                com.yunke.util.j.a(v15_5, v5_30.toString());
                                if (v12_3 == null) {
                                    v13_3 = ((com.yunke.rpa.uni.UiObject) v1_2.get(v12_3)).Q0();
                                }
                                v12_3++;
                                v2_9 = v17_2;
                                String v6 = 0;
                            } else {
                                return v2_9;
                            }
                        }
                        com.yunke.repository.db.table.XHSAvatarModel v2_5;
                        com.yunke.rpa.uni.UiObject v17_0 = v2_9;
                        java.util.Date v1_3 = com.yunke.rpa.api.By.a;
                        com.yunke.repository.db.table.XHSAvatarModel v2_2 = v1_3.q("TextView").r0("小红书号：").P(2000);
                        if (v2_2 == null) {
                            v2_5 = 0;
                        } else {
                            com.yunke.repository.db.table.XHSAvatarModel v2_3 = v2_2.Q0();
                            if (v2_3 == null) {
                            } else {
                                com.yunke.repository.db.table.XHSAvatarModel v2_4 = v2_3.substring(5);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "this as java.lang.String).substring(startIndex)");
                                if (v2_4 == null) {
                                } else {
                                    v2_5 = kotlin.text.StringsKt.trim(v2_4).toString();
                                }
                            }
                        }
                        String v5_3;
                        com.yunke.repository.db.table.XHSAvatarModel v2_7 = String.valueOf(v2_5);
                        String v5_2 = v1_3.q("TextView").r0("IP属地：").P(2000);
                        if (v5_2 == null) {
                            v5_3 = 0;
                        } else {
                            v5_3 = v5_2.Q0();
                        }
                        if ((v5_3 == null) || (android.text.TextUtils.isEmpty(v5_3))) {
                            v5_3 = "";
                        }
                        String v5_8;
                        v3_0.setSign(v5_3);
                        v3_0.setNickName(v13_3);
                        v3_0.setThirdUserId(v2_7);
                        com.yunke.helper.script.XhsExtensionGuestScript.f = v2_7;
                        String v6_4 = com.yunke.rpa.uni.BySelector.Q(v1_3.q("android.widget.Button").x("关注"), 0, 1, 0);
                        String v12_7 = com.yunke.rpa.uni.BySelector.Q(v1_3.q("android.widget.Button").x("粉丝"), 0, 1, 0);
                        String v5_7 = com.yunke.rpa.uni.BySelector.Q(v1_3.q("android.widget.Button").x("获赞与收藏"), 0, 1, 0);
                        if (v5_7 == null) {
                            v5_8 = 0;
                        } else {
                            String v18_0 = v5_7.F();
                            if (v18_0 == null) {
                            } else {
                                v5_8 = kotlin.text.StringsKt.replace$default(v18_0, "获赞与收藏", "", 0, 4, 0);
                            }
                        }
                        StringBuilder v7_8;
                        String v5_10 = String.valueOf(v5_8);
                        if (v12_7 == null) {
                            v7_8 = 0;
                        } else {
                            String v18_1 = v12_7.F();
                            if (v18_1 == null) {
                            } else {
                                v7_8 = kotlin.text.StringsKt.replace$default(v18_1, "粉丝", "", 0, 4, 0);
                            }
                        }
                        String v6_5;
                        StringBuilder v7_9 = String.valueOf(v7_8);
                        if (v6_4 == null) {
                            v6_5 = 0;
                        } else {
                            String v18_2 = v6_4.F();
                            if (v18_2 == null) {
                            } else {
                                v6_5 = kotlin.text.StringsKt.replace$default(v18_2, "关注", "", 0, 4, 0);
                            }
                        }
                        String v6_6 = String.valueOf(v6_5);
                        if (android.text.TextUtils.isEmpty(v5_10)) {
                            v5_10 = "0";
                        }
                        v3_0.setLike(v5_10);
                        if (android.text.TextUtils.isEmpty(v7_9)) {
                            v7_9 = "0";
                        }
                        v3_0.setFollower(v7_9);
                        if (android.text.TextUtils.isEmpty(v6_6)) {
                            v6_6 = "0";
                        }
                        v3_0.setFollowing(v6_6);
                        String v5_13 = com.yunke.helper.script.Script.a;
                        String v6_7 = v5_13.n();
                        StringBuilder v7_10 = v3_0.getLike();
                        okhttp3.MultipartBody$Part$Companion v9_8 = v3_0.getFollower();
                        String v10_3 = v3_0.getFollowing();
                        String v12_10 = new StringBuilder();
                        v12_10.append(v7_10);
                        v12_10.append("----");
                        v12_10.append(v9_8);
                        v12_10.append("----");
                        v12_10.append(v10_3);
                        com.yunke.util.j.a(v6_7, v12_10.toString());
                        if (!this.p()) {
                            com.yunke.repository.db.table.XHSAvatarModel v2_8 = this.T(v2_7);
                            if (v2_8 != null) {
                                String v18_3 = v5_13;
                                if (v2_8.getUrl().length() != 0) {
                                    v3_0.setAvatar(v2_8.getUrl());
                                } else {
                                    java.util.Date v1_9 = new java.io.File(v2_8.getImgPath());
                                    java.util.Date v1_13 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v1_9.getName(), okhttp3.RequestBody.Companion.create(v1_9, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                    java.util.Date v4_5 = v18_3.n();
                                    String v5_17 = com.blankj.utilcode.util.k0.v(v1_13.body());
                                    String v6_13 = new StringBuilder();
                                    v6_13.append("uploadAvatar ");
                                    v6_13.append(v5_17);
                                    v6_13.append(" ");
                                    com.yunke.util.j.a(v4_5, v6_13.toString());
                                    if (v1_13.body() != null) {
                                        String v8_3;
                                        java.util.Date v1_15 = ((com.yunke.entity.YunkeDataEntity) v1_13.body());
                                        if (v1_15 == null) {
                                            v8_3 = 0;
                                        } else {
                                            java.util.Date v1_17 = ((com.yunke.common.net.entity.FileEntity) v1_15.getData());
                                            if (v1_17 == null) {
                                            } else {
                                                v8_3 = v1_17.getFilePath();
                                            }
                                        }
                                        String v11_6;
                                        if (v8_3 != null) {
                                            v11_6 = v8_3;
                                        } else {
                                            v11_6 = "";
                                        }
                                        if (v11_6.length() > 0) {
                                            v3_0.setAvatar(v11_6);
                                            java.util.Date v4_7 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "mContext");
                                            java.util.Date v1_21 = com.yunke.repository.db.AppDB.Companion.get(v4_7).getXhsAvatarDao();
                                            v2_8.setUrl(v11_6);
                                            v2_8.setUploadTime(new java.util.Date());
                                            v1_21.updateAvatar(v2_8);
                                            v2_8.setUrl(v11_6);
                                            v2_8.setUploadTime(new java.util.Date());
                                            v0_0 = this.e1(v2_8);
                                        }
                                    }
                                }
                            } else {
                                String v6_17;
                                com.yunke.repository.db.table.XHSAvatarModel v2_10 = new com.yunke.repository.db.table.XHSAvatarModel(0, 0, 0, 0, 0, 31, 0);
                                v2_10.setTiktokId(com.yunke.helper.script.XhsExtensionGuestScript.f);
                                v2_10.setCreateTime(new java.util.Date());
                                void v0_1 = this.R0(v17_0);
                                v1_3.P0(1500);
                                String v8_6 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "getInstance(UiApp.mConte…iceImgUrl(UiApp.mContext)");
                                com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v8_6);
                                okhttp3.MultipartBody$Part$Companion v9_14 = v5_13;
                                v1_3.P0(1500);
                                String v5_21 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v8_6);
                                v0_0 = v0_1.R0(1);
                                if ((!com.yunke.helper.utils.k.f()) || (v5_21 != null)) {
                                    v6_17 = v9_14;
                                } else {
                                    v6_17 = v9_14;
                                    v1_3.P0(1500);
                                }
                                String v8_8;
                                java.util.Date v1_25 = v6_17.n();
                                if (v5_21 == null) {
                                    v8_8 = 0;
                                } else {
                                    v8_8 = 1;
                                }
                                okhttp3.MultipartBody$Part$Companion v9_16 = new StringBuilder();
                                String v18_9 = v6_17;
                                v9_16.append("image!=null ");
                                v9_16.append(v8_8);
                                v9_16.append(" ");
                                com.yunke.util.j.a(v1_25, v9_16.toString());
                                if ((v5_21 != null) && (v2_10.getTiktokId().length() > 0)) {
                                    java.util.Date v1_29 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                                    String v8_10 = new StringBuilder();
                                    v8_10.append(v1_29);
                                    v8_10.append(java.io.File.separator);
                                    v8_10.append("tiktok");
                                    java.util.Date v1_31 = v8_10.toString();
                                    String v6_22 = v18_9.n();
                                    String v8_11 = com.blankj.utilcode.util.h0.l(v1_31);
                                    okhttp3.MultipartBody$Part$Companion v9_18 = new StringBuilder();
                                    v9_18.append("ScreenCaptureManager xxxx=");
                                    v9_18.append(v8_11);
                                    v9_18.append(" rootBitmap!=null ");
                                    v9_18.append(1);
                                    com.yunke.util.j.a(v6_22, v9_18.toString());
                                    okhttp3.MultipartBody$Part$Companion v9_20 = new StringBuilder();
                                    v9_20.append(com.yunke.helper.script.XhsExtensionGuestScript.f);
                                    v9_20.append(".webp");
                                    String v6_24 = new java.io.File(v1_31, v9_20.toString());
                                    if (v0_0.a1(v5_21, v4_38, v6_24)) {
                                        String v8_21;
                                        java.util.Date v1_33 = v6_24.getAbsolutePath();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_33, "avatarFile.absolutePath");
                                        v2_10.setImgPath(v1_33);
                                        java.util.Date v1_34 = com.yunke.repository.db.AppDB.Companion;
                                        java.util.Date v4_15 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_15, "mContext");
                                        v1_34.get(v4_15).getXhsAvatarDao().insertAvatar(v2_10);
                                        v0_0 = v0_0.j(v2_10);
                                        java.util.Date v4_23 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v6_24.getName(), okhttp3.RequestBody.Companion.create(v6_24, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                        String v5_25 = v18_9.n();
                                        String v6_29 = com.blankj.utilcode.util.k0.v(v4_23.body());
                                        StringBuilder v7_17 = new StringBuilder();
                                        v7_17.append("uploadAvatar ");
                                        v7_17.append(v6_29);
                                        v7_17.append(" ");
                                        com.yunke.util.j.a(v5_25, v7_17.toString());
                                        java.util.Date v4_26 = ((com.yunke.entity.YunkeDataEntity) v4_23.body());
                                        if (v4_26 == null) {
                                            v8_21 = 0;
                                        } else {
                                            java.util.Date v4_28 = ((com.yunke.common.net.entity.FileEntity) v4_26.getData());
                                            if (v4_28 == null) {
                                            } else {
                                                v8_21 = v4_28.getFilePath();
                                            }
                                        }
                                        String v11_9;
                                        if (v8_21 != null) {
                                            v11_9 = v8_21;
                                        } else {
                                            v11_9 = "";
                                        }
                                        java.util.Date v4_29 = v18_9.n();
                                        String v5_27 = new StringBuilder();
                                        v5_27.append("uploadAvatar fileUrl ");
                                        v5_27.append(v11_9);
                                        v5_27.append(" ");
                                        com.yunke.util.j.a(v4_29, v5_27.toString());
                                        if (v11_9.length() > 0) {
                                            v3_0.setAvatar(v11_9);
                                            java.util.Date v4_31 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_31, "mContext");
                                            java.util.Date v1_36 = v1_34.get(v4_31).getXhsAvatarDao();
                                            v2_10.setUrl(v11_9);
                                            v2_10.setUploadTime(new java.util.Date());
                                            v1_36.updateAvatar(v2_10);
                                            v2_10.setUrl(v11_9);
                                            v2_10.setUploadTime(new java.util.Date());
                                            v0_0 = v0_0.e1(v2_10);
                                        }
                                    }
                                }
                            }
                            v0_0.S().setExecuteUser(v3_0);
                            return 1;
                        } else {
                            return v17_0;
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
        } else {
            return 0;
        }
    }

    private final void H0(boolean p4)
    {
        if (com.yunke.helper.script.XhsExtensionGuestScript.k.size() > 0) {
            com.yunke.common.utils.b0.s("KEY_TIKTOK_LOOK_PERSON_CITY_HISTORY", com.blankj.utilcode.util.k0.v(com.yunke.helper.script.XhsExtensionGuestScript.k));
            String v4_1 = com.yunke.helper.script.Script.a.n();
            String v0_1 = com.yunke.helper.script.XhsExtensionGuestScript.k.size();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("保存的人员信息");
            v1_1.append(v0_1);
            com.yunke.util.j.a(v4_1, v1_1.toString());
        }
        return;
    }

    private final com.yunke.rpa.uni.UiObject I()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        int v1_6 = v0_0.q("androidx.viewpager.widget.ViewPager").P(3000);
        if (v1_6 != 0) {
            com.yunke.rpa.uni.UiObject v0_3 = v1_6.I(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
            if ((v0_3 != null) && (!v0_3.isEmpty())) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), String.valueOf(v0_3.size()));
                return ((com.yunke.rpa.uni.UiObject) v0_3.get(0));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void I0(boolean p8)
    {
        if (com.yunke.helper.script.XhsExtensionGuestScript.q.size() > 0) {
            java.util.List v8_4 = com.yunke.helper.script.Script.a.n();
            int v0_4 = com.yunke.helper.script.XhsExtensionGuestScript.q.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_4);
            com.yunke.util.j.a(v8_4, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.XhsExtensionGuestScript$c(this.L(), 0), 3, 0);
        }
        return;
    }

    private final int J()
    {
        int v1_0 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getExecuteFrequencyMin();
        com.yunke.repository.model.TiktokTaskConfigModel v4 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
        }
        return kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getExecuteFrequencyMax() + 1));
    }

    private final void J0()
    {
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        String v4_1 = ((com.blankj.utilcode.util.g1.c() / 10) * 5);
        long v0_1 = com.yunke.rpa.api.By.I0(v2, 100, v4_1, ((com.blankj.utilcode.util.g1.d() / 10) * 9), v4_1, 500, 0, 0, 64, 0);
        String v1_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("笔记列表滚动 scroll=");
        v3_2.append(v0_1);
        com.yunke.util.j.a(v1_1, v3_2.toString());
        v2.P0(1000);
        return;
    }

    private final String K(String p7, String p8, boolean p9)
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        long v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        if (v0_0.getDirectMsgAiSwitch() == 1) {
            com.yunke.rpa.api.By v0_15 = com.yunke.helper.script.XhsExtensionGuestScript.o;
            if (v0_15.size() > 0) {
                String v4_1 = com.yunke.helper.script.XhsExtensionGuestScript.n;
                if (v4_1.size() == 0) {
                    v4_1.addAll(v0_15);
                }
            }
        } else {
            com.yunke.rpa.api.By v0_1 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_1 = 0;
            }
            if (v0_1.getCommentAiSwitch() == 1) {
            }
        }
        com.yunke.rpa.api.By v0_17 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_17 = 0;
        }
        String v7_1;
        if (v0_17.getDirectMsgSwitch() != 1) {
            com.yunke.rpa.api.By v0_24 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v0_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_24 = 0;
            }
            if (v0_24.getCommentSwitch() == 1) {
                com.yunke.rpa.api.By v0_26 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v0_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v0_26 = 0;
                }
                if (v0_26.getCommentAiSwitch() == 0) {
                    com.yunke.rpa.api.By v0_28 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v0_28 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v0_28 = 0;
                    }
                    if (v0_28.getComments().size() > 0) {
                        String v7_5 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                        if (v7_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                            v7_5 = 0;
                        }
                        String v7_6 = v7_5.getComments();
                        String v9_5 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                        if (v9_5 != null) {
                            v1_0 = v9_5;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        }
                        v7_1 = ((String) v7_6.get(kotlin.random.Random.Default.nextInt(0, v1_0.getComments().size())));
                        String v8_16 = com.yunke.helper.script.Script.a.n();
                        String v9_12 = new StringBuilder();
                        v9_12.append("getReplyContent text=");
                        v9_12.append(v7_1);
                        com.yunke.util.j.a(v8_16, v9_12.toString());
                        return v7_1;
                    }
                }
            }
            com.yunke.rpa.api.By v0_32 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v0_32 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_32 = 0;
            }
            if (v0_32.getDirectMsgAiSwitch() == 1) {
                com.yunke.rpa.api.By v0_36 = com.yunke.helper.script.XhsExtensionGuestScript.n;
                if (v0_36.size() > 0) {
                    v7_1 = ((String) v0_36.get(0));
                    v0_36.remove(0);
                    v8_16 = com.yunke.helper.script.Script.a.n();
                    v9_12 = new StringBuilder();
                    v9_12.append("getReplyContent text=");
                    v9_12.append(v7_1);
                    com.yunke.util.j.a(v8_16, v9_12.toString());
                    return v7_1;
                }
            } else {
                com.yunke.rpa.api.By v0_34 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v0_34 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v0_34 = 0;
                }
                if (v0_34.getCommentAiSwitch() == 1) {
                }
            }
            com.yunke.rpa.api.By v0_37 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v0_37 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_37 = 0;
            }
            if (v0_37.getDirectMsgSwitch() != 1) {
                com.yunke.rpa.api.By v0_39 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v0_39 != null) {
                    v1_0 = v0_39;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                }
                if (v1_0.getCommentSwitch() != 1) {
                    v7_1 = "";
                    v8_16 = com.yunke.helper.script.Script.a.n();
                    v9_12 = new StringBuilder();
                    v9_12.append("getReplyContent text=");
                    v9_12.append(v7_1);
                    com.yunke.util.j.a(v8_16, v9_12.toString());
                    return v7_1;
                }
            }
            if (p9 != null) {
                this.D(p8, p7);
                com.yunke.rpa.api.By.a.P0(5000);
            }
            if (!com.yunke.helper.script.XhsExtensionGuestScript.J) {
                v7_1 = "";
            } else {
                v7_1 = com.yunke.helper.script.XhsExtensionGuestScript.I;
            }
            if ((android.text.TextUtils.isEmpty(v7_1)) && (p9 == null)) {
                String v8_2 = System.currentTimeMillis();
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 开始等待异步请求结果，最多等待30秒");
                while ((System.currentTimeMillis() - v8_2) < 30000) {
                    if (!this.p()) {
                        if (!com.yunke.helper.script.XhsExtensionGuestScript.J) {
                            com.yunke.rpa.api.By.a.P0(500);
                        } else {
                            v7_1 = com.yunke.helper.script.XhsExtensionGuestScript.I;
                            com.yunke.rpa.api.By v0_13 = com.yunke.helper.script.Script.a.n();
                            long v1_4 = (System.currentTimeMillis() - v8_2);
                            String v8_4 = new StringBuilder();
                            v8_4.append("getReplyContent 等待获取到内容，耗时：");
                            v8_4.append(v1_4);
                            v8_4.append("ms");
                            com.yunke.util.j.a(v0_13, v8_4.toString());
                            break;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 等待过程中被中断");
                        break;
                    }
                }
                if (android.text.TextUtils.isEmpty(v7_1)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 等待30秒后仍未获取到内容");
                }
            }
        } else {
            com.yunke.rpa.api.By v0_19 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_19 = 0;
            }
            if (v0_19.getDirectMsgAiSwitch() != 0) {
            } else {
                com.yunke.rpa.api.By v0_21 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v0_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v0_21 = 0;
                }
                if (v0_21.getDirectMsgs().size() <= 0) {
                } else {
                    String v7_8 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v7_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v7_8 = 0;
                    }
                    String v7_9 = v7_8.getDirectMsgs();
                    String v9_8 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v9_8 != null) {
                        v1_0 = v9_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    }
                    v7_1 = ((String) v7_9.get(kotlin.random.Random.Default.nextInt(0, v1_0.getDirectMsgs().size())));
                }
            }
        }
        v8_16 = com.yunke.helper.script.Script.a.n();
        v9_12 = new StringBuilder();
        v9_12.append("getReplyContent text=");
        v9_12.append(v7_1);
        com.yunke.util.j.a(v8_16, v9_12.toString());
        return v7_1;
    }

    private final boolean K0()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        boolean v1_1 = com.yunke.rpa.api.By.M0(v0, 0, 0, 2, 0);
        long v2_3 = com.yunke.helper.script.Script.a.n();
        String v3_0 = new StringBuilder();
        v3_0.append("笔记列表滚动 scroll=");
        v3_0.append(v1_1);
        com.yunke.util.j.a(v2_3, v3_0.toString());
        v0.P0(1000);
        return v1_1;
    }

    private final java.util.List L()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.XhsExtensionGuestScript.q;
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_0, 10));
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            String v2_1 = ((String) v0_1.next());
            com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v3_1 = new com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
            v3_1.setKey(v2_1);
            v1_1.add(v3_1);
        }
        return v1_1;
    }

    private final void L0()
    {
        String v0_2 = (com.blankj.utilcode.util.g1.c() / 10);
        com.yunke.rpa.api.By v1 = com.yunke.rpa.api.By.a;
        String v0_1 = com.yunke.rpa.api.By.I0(v1, (com.blankj.utilcode.util.g1.d() / 2), (v0_2 * 9), (com.blankj.utilcode.util.g1.d() / 2), (v0_2 * 5), 1300, 0, 0, 64, 0);
        long v2_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("笔记列表滚动 scroll=");
        v3_1.append(v0_1);
        com.yunke.util.j.a(v2_1, v3_1.toString());
        v1.P0(1000);
        return;
    }

    private final String M()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        String v1_14 = v0_0.q("android.widget.Button").v("分享").P(2000);
        if (v1_14 != null) {
            if ((!v1_14.isClickable()) || (!v1_14.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v1_14, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v1_14, 0, 0, 2, 0);
            }
            v0_0.P0(1000);
            String v4_2 = v0_0.q("androidx.recyclerview.widget.RecyclerView").P(2000);
            if (v4_2 != null) {
                int v14_1;
                this.E0("准备获取链接");
                com.yunke.rpa.uni.UiObject v5_4 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.Button").v("复制链接").w0(1), 0, 1, 0);
                String v4_3 = v4_2.l();
                if (v5_4 != null) {
                    v14_1 = 1;
                } else {
                    String v1_5 = v4_3.top;
                    long v2_5 = v4_3.bottom;
                    v14_1 = 1;
                    com.yunke.rpa.api.By.I0(v0_0, (v4_3.left + 20), (v1_5 + ((v2_5 - v1_5) / 2)), (v4_3.right - 20), (v1_5 + ((v2_5 - v1_5) / 2)), 1300, 0, 0, 64, 0);
                    v0_0.P0(2000);
                    v5_4 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.Button").v("复制链接").w0(v14_1), 0, 1, 0);
                }
                int v3_4;
                String v1_13 = com.yunke.helper.script.Script.a.n();
                if (v5_4 != null) {
                    v3_4 = 0;
                } else {
                    v3_4 = v14_1;
                }
                long v2_11 = new StringBuilder();
                v2_11.append("share----");
                v2_11.append(v3_4);
                com.yunke.util.j.a(v1_13, v2_11.toString());
                if (v5_4 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v5_4, 0, 0, 2, 0);
                }
                v0_0.P0(2500);
                String v1_2 = this.t();
                v0_0.P0(1000);
                return v1_2;
            }
        }
        return "";
    }

    private final void M0()
    {
        if (!this.p()) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向上滚动");
            com.yunke.rpa.api.By.K0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
            return;
        } else {
            return;
        }
    }

    private final void N()
    {
        com.yunke.helper.script.XhsExtensionGuestScript.k.clear();
        String v0_3 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_3 = 0;
        }
        if (v0_3.getFilterExecutedSwitch() != 0) {
            String v0_2 = com.yunke.common.utils.b0.h("KEY_TIKTOK_LOOK_PERSON_CITY_HISTORY", "");
            if (!android.text.TextUtils.isEmpty(v0_2)) {
                StringBuilder v2_1 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v2_1.n(), "准备取出保存的人员信息");
                String v0_5 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_2, new com.yunke.helper.script.XhsExtensionGuestScript$getShowLookPersonList$historyList$1().getType()));
                if ((v0_5 != null) && (!v0_5.isEmpty())) {
                    if (v0_5.size() >= 1000) {
                        String v3_6 = (v0_5.size() / 2);
                        String v0_7 = v0_5.subList(v3_6, v0_5.size());
                        com.yunke.helper.script.XhsExtensionGuestScript.k.addAll(v0_7);
                        com.yunke.common.utils.b0.s("KEY_TIKTOK_LOOK_PERSON_CITY_HISTORY", com.blankj.utilcode.util.k0.v(v0_7));
                        String v1_1 = v2_1.n();
                        String v0_8 = v0_7.size();
                        StringBuilder v2_3 = new StringBuilder();
                        v2_3.append("人员信息超过1000条，删除前");
                        v2_3.append(v3_6);
                        v2_3.append("条，保留");
                        v2_3.append(v0_8);
                        v2_3.append("条");
                        com.yunke.util.j.a(v1_1, v2_3.toString());
                    } else {
                        com.yunke.helper.script.XhsExtensionGuestScript.k.addAll(v0_5);
                        String v0_11 = v2_1.n();
                        String v1_4 = com.yunke.helper.script.XhsExtensionGuestScript.k.size();
                        StringBuilder v2_5 = new StringBuilder();
                        v2_5.append("取出保存的人员信息");
                        v2_5.append(v1_4);
                        com.yunke.util.j.a(v0_11, v2_5.toString());
                        return;
                    }
                }
                return;
            }
        }
        return;
    }

    private final boolean N0(com.yunke.rpa.uni.UiObject p19, com.yunke.repository.model.XHSContactsModel p20, String p21, int p22)
    {
        if (!this.p()) {
            long v3_1 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v3_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v3_1 = 0;
            }
            if (v3_1.getCommentSwitch() == 1) {
                void v0_1 = this.E0("准备给联系人回复评论");
                if (!v0_1.p()) {
                    com.yunke.helper.ui.windows.Windows v8_8;
                    long v3_8 = p19.l();
                    int v7_8 = (v3_8.bottom - 8);
                    if (p22 <= 0) {
                        com.yunke.helper.ui.windows.Windows v8_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("评论框").w0(1).P(500);
                        if (v8_6 == null) {
                            v8_8 = -1;
                        } else {
                            com.yunke.helper.ui.windows.Windows v8_7 = v8_6.l();
                            if (v8_7 == null) {
                            } else {
                                v8_8 = v8_7.top;
                            }
                        }
                        String v9_4 = com.yunke.helper.script.Script.a.n();
                        com.yunke.rpa.api.By v10_1 = new StringBuilder();
                        v10_1.append("sendCommentView 图文类查询底部评论框 top=");
                        v10_1.append(v8_8);
                        com.yunke.util.j.a(v9_4, v10_1.toString());
                    } else {
                        v8_8 = p22;
                    }
                    android.view.accessibility.AccessibilityNodeInfo v11_13;
                    String v9_5 = com.yunke.helper.script.Script.a;
                    com.yunke.rpa.api.By v10_3 = v9_5.n();
                    if ((v8_8 <= null) || (v7_8 < v8_8)) {
                        v11_13 = 0;
                    } else {
                        v11_13 = 1;
                    }
                    int v12_10 = new StringBuilder();
                    v12_10.append("sendCommentView 阈值检查 bounds=");
                    v12_10.append(v3_8);
                    v12_10.append(" clickY=");
                    v12_10.append(v7_8);
                    v12_10.append(" threshold=");
                    v12_10.append(v8_8);
                    v12_10.append(" commentListBottom=");
                    v12_10.append(p22);
                    v12_10.append(" 命中拦截=");
                    v12_10.append(v11_13);
                    com.yunke.util.j.a(v10_3, v12_10.toString());
                    if ((v8_8 <= null) || (v7_8 < v8_8)) {
                        android.view.accessibility.AccessibilityNodeInfo v11_3;
                        com.yunke.rpa.api.By v10_4 = com.yunke.rpa.api.By.a;
                        v10_4.P0(1500);
                        com.yunke.repository.model.XHSContactsModel v2_31 = v3_8.left;
                        com.yunke.rpa.api.By.t0(v10_4, (((v3_8.right - v2_31) / 2) + v2_31), (v3_8.bottom - 8), 0, 0, 8, 0);
                        long v3_0 = v9_5.n();
                        android.view.accessibility.AccessibilityNodeInfo v11_0 = p19.l();
                        int v12_2 = new StringBuilder();
                        v12_2.append("comment node!=null ");
                        v12_2.append(v11_0);
                        com.yunke.util.j.a(v3_0, v12_2.toString());
                        v10_4.P0(2000);
                        int v13_5 = v10_4.q("EditText").r0("回复").w0(1).r(1).P(6000);
                        int v15_0 = v9_5.n();
                        if (v13_5 == 0) {
                            v11_3 = 0;
                        } else {
                            v11_3 = 1;
                        }
                        int v4_0;
                        int v12_4 = new StringBuilder();
                        v12_4.append("commentEditNode =");
                        v12_4.append(v11_3);
                        v12_4.append(" ");
                        com.yunke.util.j.a(v15_0, v12_4.toString());
                        if (v13_5 != 0) {
                            v4_0 = 2000;
                        } else {
                            v4_0 = 2000;
                            com.yunke.rpa.api.By.x(v10_4, p19.unwrap(), 0, 0, 4, 0);
                            v10_4.P0(2000);
                            v13_5 = v10_4.q("EditText").r0("回复").w0(1).r(1).P(6000);
                            com.yunke.util.j.a(v9_5.n(), "在查询一次");
                        }
                        if (v13_5 != 0) {
                            int v12_7;
                            com.yunke.helper.ui.windows.Windows v8_0 = v9_5.n();
                            android.view.accessibility.AccessibilityNodeInfo v11_6 = new StringBuilder();
                            v11_6.append("commentEditNode content---");
                            v11_6.append(p21);
                            com.yunke.util.j.a(v8_0, v11_6.toString());
                            v13_5.K0(p21, 0);
                            com.yunke.helper.ui.windows.Windows v8_1 = com.yunke.helper.ui.windows.Windows.a;
                            v8_1.d0(0);
                            v10_4.P0(1500);
                            int v7_6 = v10_4.q("TextView").n0("发送").w0(1).P(v4_0);
                            android.view.accessibility.AccessibilityNodeInfo v11_10 = v9_5.n();
                            if (v7_6 == 0) {
                                v12_7 = 0;
                            } else {
                                v12_7 = 1;
                            }
                            int v13_7;
                            if (v7_6 == 0) {
                                v13_7 = 0;
                            } else {
                                v13_7 = Boolean.valueOf(v7_6.isEnabled());
                            }
                            int v14_2;
                            if (v7_6 == 0) {
                                v14_2 = 0;
                            } else {
                                v14_2 = Boolean.valueOf(v7_6.isClickable());
                            }
                            int v15_2;
                            if (v7_6 == 0) {
                                v15_2 = 0;
                            } else {
                                v15_2 = v7_6.Q0();
                            }
                            int v4_1;
                            if (v7_6 == 0) {
                                v4_1 = 0;
                            } else {
                                v4_1 = v7_6.F();
                            }
                            int v5;
                            if (v7_6 == 0) {
                                v5 = 0;
                            } else {
                                v5 = v7_6.l();
                            }
                            StringBuilder v6_2 = new StringBuilder();
                            v6_2.append("commentSendNode =");
                            v6_2.append(v12_7);
                            v6_2.append(" isEnabled=");
                            v6_2.append(v13_7);
                            v6_2.append(" isClickable=");
                            v6_2.append(v14_2);
                            v6_2.append(" text=");
                            v6_2.append(v15_2);
                            v6_2.append(" desc=");
                            v6_2.append(v4_1);
                            v6_2.append(" bounds=");
                            v6_2.append(v5);
                            com.yunke.util.j.a(v11_10, v6_2.toString());
                            if (v7_6 != 0) {
                                if (!v0_1.p()) {
                                    if ((!v7_6.isClickable()) || (!v7_6.isEnabled())) {
                                        v10_4.P0(2000);
                                        com.yunke.rpa.api.By.x(v10_4, v7_6.unwrap(), 0, 0, 4, 0);
                                        com.yunke.util.j.a(v9_5.n(), "commentSendNode oldClicks=");
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v7_6, 0, 0, 2, 0);
                                        com.yunke.util.j.a(v9_5.n(), "commentSendNode click=");
                                    }
                                    v10_4.P0(1000);
                                    v8_1.d0(1);
                                    com.yunke.repository.model.XHSContactsModel v2_22 = new StringBuilder();
                                    v2_22.append("回复评论成功，内容：\"");
                                    v2_22.append(p21);
                                    v2_22.append("\" ");
                                    v0_1.E0(v2_22.toString());
                                    p20.setReply(p21);
                                    String v1_1 = com.blankj.utilcode.util.p1.M();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNowString()");
                                    p20.setReplyTime(v1_1);
                                    v10_4.P0(1000);
                                    return 1;
                                } else {
                                    return 0;
                                }
                            } else {
                                com.yunke.rpa.api.By.h(v10_4, 0, 0, 2, 0);
                                v10_4.P0(1000);
                                v8_1.d0(1);
                                com.yunke.util.j.a(v9_5.n(), "返回一次111");
                                return 0;
                            }
                        } else {
                            int v7_9;
                            if (v10_4.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000) != null) {
                                v7_9 = 0;
                            } else {
                                v7_9 = 0;
                                com.yunke.rpa.api.By.h(v10_4, 0, 0, 2, 0);
                                v10_4.P0(1000);
                                com.yunke.util.j.a(v9_5.n(), "返回一次1111");
                            }
                            return v7_9;
                        }
                    } else {
                        com.yunke.util.j.a(v9_5.n(), "评论节点点击点可能被底部评论框遮挡，跳过");
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final void O()
    {
        String v0_0 = com.yunke.helper.script.XhsExtensionGuestScript.C;
        v0_0.clear();
        String v1_4 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_4 = 0;
        }
        if (v1_4.getFilterExecutedSwitch() != 0) {
            StringBuilder v2_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
            String v1_3 = com.yunke.repository.db.AppDB.Companion.get(v2_0).getTiktokSendPrivateHistoryDao().getAllLookHistory();
            if ((v1_3 != null) && (!v1_3.isEmpty())) {
                StringBuilder v2_3 = new java.util.ArrayList();
                String v1_5 = v1_3.iterator();
                while (v1_5.hasNext()) {
                    v2_3.add(((com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel) v1_5.next()).getKey());
                }
                v0_0.addAll(v2_3);
                String v0_2 = com.yunke.helper.script.Script.a.n();
                String v1_7 = com.yunke.helper.script.XhsExtensionGuestScript.C.size();
                StringBuilder v2_5 = new StringBuilder();
                v2_5.append("取出保存发送过私信的人");
                v2_5.append(v1_7);
                com.yunke.util.j.a(v0_2, v2_5.toString());
            }
        }
        return;
    }

    static synthetic boolean O0(com.yunke.helper.script.XhsExtensionGuestScript p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.model.XHSContactsModel p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        return p0.N0(p1, p2, p3, p4);
    }

    private final void P()
    {
        com.yunke.helper.script.XhsExtensionGuestScript.q.clear();
        com.yunke.helper.script.XhsExtensionGuestScript.y.clear();
        String v0_7 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_7 = 0;
        }
        if (v0_7.getFilterExecutedSwitch() != 0) {
            String v0_2 = com.yunke.repository.db.AppDB.Companion;
            String v1_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
            String v1_3 = v0_2.get(v1_0).getTiktokLocalityLookHistoryDao().getAllLookHistory();
            if ((v1_3 != null) && (!v1_3.isEmpty())) {
                if (v1_3.size() >= 500) {
                    String v1_4 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "mContext");
                    v0_2.get(v1_4).getTiktokLocalityLookHistoryDao().delAll();
                } else {
                    StringBuilder v2_2 = new java.util.ArrayList();
                    String v1_5 = v1_3.iterator();
                    while (v1_5.hasNext()) {
                        v2_2.add(((com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel) v1_5.next()).getKey());
                    }
                    com.yunke.helper.script.XhsExtensionGuestScript.q.addAll(v2_2);
                    String v0_9 = com.yunke.helper.script.Script.a.n();
                    String v1_7 = com.yunke.helper.script.XhsExtensionGuestScript.q.size();
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("取出保存的视频信息");
                    v2_4.append(v1_7);
                    com.yunke.util.j.a(v0_9, v2_4.toString());
                    return;
                }
            }
        }
        return;
    }

    private final void P0()
    {
        if (!com.yunke.helper.script.XhsExtensionGuestScript.B) {
            this.E0("正在阅读笔记评论中...");
            com.yunke.helper.script.XhsExtensionGuestScript.B = 1;
            return;
        } else {
            return;
        }
    }

    private final void Q()
    {
        com.yunke.helper.script.XhsExtensionGuestScript.b.clear();
        com.yunke.repository.db.dao.XHSAvatarDao v0_1 = com.yunke.repository.db.AppDB.Companion;
        android.app.Application v1_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
        android.app.Application v1_0 = v0_1.get(v1_2).getXhsAvatarDao().queryAvatarPathByTiktokId();
        if ((v1_0 != null) && (!v1_0.isEmpty())) {
            if (v1_0.size() >= 500) {
                android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                v0_1.get(v1_1).getXhsAvatarDao().delAll();
            } else {
                com.yunke.helper.script.XhsExtensionGuestScript.b.addAll(v1_0);
                return;
            }
        }
        return;
    }

    private final String R(String p11)
    {
        String v11_9 = kotlin.text.StringsKt.split$default(p11, new String[] {" "}), 0, 0, 6, 0);
        String v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_9, 10));
        String v11_7 = v11_9.iterator();
        while (v11_7.hasNext()) {
            v0_2.add(kotlin.text.StringsKt.trim(((String) v11_7.next())).toString());
        }
        String v11_8 = kotlin.collections.CollectionsKt.toList(v0_2);
        String v0_3 = "";
        if ((v11_8 != null) && (!v11_8.isEmpty())) {
            boolean v1_14 = v11_8.iterator();
            do {
                boolean v2_8;
                int v4_0 = 0;
                if (!v1_14.hasNext()) {
                    v2_8 = 0;
                    break;
                } else {
                    v2_8 = v1_14.next();
                }
            } while(!kotlin.jvm.internal.Intrinsics.areEqual(((String) v2_8), "刚刚"));
            boolean v2_9 = ((String) v2_8);
            if ((!v2_9) || (android.text.TextUtils.isEmpty(v2_9))) {
                boolean v1_16 = v11_8.iterator();
                while (v1_16.hasNext()) {
                    boolean v2_11 = v1_16.next();
                    String v7_6 = ((String) v2_11);
                    if ((v7_6.length() == 3) && (kotlin.text.StringsKt.contains$default(v7_6, "天前", 0, 2, 0))) {
                    }
                    boolean v2_12 = ((String) v2_11);
                    if ((!v2_12) || (android.text.TextUtils.isEmpty(v2_12))) {
                        boolean v1_19 = v11_8.iterator();
                        while (v1_19.hasNext()) {
                            boolean v2_14 = v1_19.next();
                            String v7_9 = ((String) v2_14);
                            if ((v7_9.length() < 6) && (kotlin.text.StringsKt.contains$default(v7_9, "分钟前", 0, 2, 0))) {
                            }
                            boolean v2_15 = ((String) v2_14);
                            if ((!v2_15) || (android.text.TextUtils.isEmpty(v2_15))) {
                                boolean v1_21 = v11_8.iterator();
                                while (v1_21.hasNext()) {
                                    boolean v2_0 = v1_21.next();
                                    boolean v3_1 = ((String) v2_0);
                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_1, "昨天")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v3_1, "今天")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_1, "前天")))) {
                                        v4_0 = v2_0;
                                        break;
                                    }
                                }
                                boolean v1_2;
                                int v4_1 = ((String) v4_0);
                                if (v11_8.size() <= 1) {
                                    v1_2 = "";
                                } else {
                                    v1_2 = ((String) v11_8.get((v11_8.size() - 2)));
                                }
                                String v11_1;
                                if (v11_8.size() <= 2) {
                                    v11_1 = "";
                                } else {
                                    v11_1 = ((String) v11_8.get((v11_8.size() - 3)));
                                }
                                if (!this.u(v1_2)) {
                                    if (this.u(v11_1)) {
                                        v0_3 = v11_1;
                                    }
                                } else {
                                    v0_3 = v1_2;
                                }
                                if ((v4_1 != 0) && (!android.text.TextUtils.isEmpty(v4_1))) {
                                    String v11_5 = new StringBuilder();
                                    v11_5.append(v4_1);
                                    v11_5.append(v0_3);
                                    return v11_5.toString();
                                }
                            } else {
                                return v2_15;
                            }
                        }
                        v2_14 = 0;
                    } else {
                        return v2_12;
                    }
                }
                v2_11 = 0;
            } else {
                return "刚刚";
            }
        }
        return v0_3;
    }

    private final void R0(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    private final com.yunke.repository.model.XHSLogModel S()
    {
        return ((com.yunke.repository.model.XHSLogModel) com.yunke.helper.script.XhsExtensionGuestScript.d.getValue());
    }

    private final com.yunke.repository.db.table.XHSAvatarModel T(String p5)
    {
        Object v1 = 0;
        if ((!android.text.TextUtils.isEmpty(p5)) && (!com.yunke.helper.script.XhsExtensionGuestScript.b.isEmpty())) {
            java.util.Iterator v0_1 = com.yunke.helper.script.XhsExtensionGuestScript.b.iterator();
            while (v0_1.hasNext()) {
                Object v2_1 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.XHSAvatarModel) v2_1).getTiktokId(), p5)) {
                    v1 = v2_1;
                    break;
                }
            }
            v1 = ((com.yunke.repository.db.table.XHSAvatarModel) v1);
        }
        return v1;
    }

    public static synthetic boolean T0(com.yunke.helper.script.XhsExtensionGuestScript p6, com.yunke.repository.model.TiktokTaskConfigModel p7, String p8, Boolean p9, boolean p10, com.yunke.repository.db.table.AppInstanceModel p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = "";
        }
        if ((p12 & 4) != 0) {
            p9 = Boolean.FALSE;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.S0(p7, p8, p9, p10, p11);
    }

    private final void U()
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v0.l();
        com.yunke.rpa.api.By.a.P0(2000);
        v0.s();
        return;
    }

    private final void V()
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("请通过验证"), 0, 1, 0);
        com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("请向右拖动滑块完成上方拼图"), 0, 1, 0);
        return;
    }

    public static synthetic boolean V0(com.yunke.helper.script.XhsExtensionGuestScript p6, com.yunke.repository.model.TiktokTaskConfigModel p7, String p8, Boolean p9, com.yunke.repository.db.table.AppInstanceModel p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = "";
        }
        if ((p12 & 4) != 0) {
            p9 = Boolean.FALSE;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.U0(p7, p8, p9, p10, p11);
    }

    private final boolean W0(com.yunke.repository.db.table.AppInstanceModel p14)
    {
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_EXTENSION_GUEST");
        com.yunke.helper.script.XhsExtensionGuestScript.v = p14;
        com.yunke.helper.script.XhsExtensionGuestScript.u = 0;
        int v1_4 = this.S();
        boolean v2_5 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        if (!v2_5) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v2_5 = 0;
        }
        v1_4.setExecuteId(v2_5.getId());
        this.E0("正在启动小红书，请勿操作");
        if (p14) {
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p14.getIndex());
            this.U();
        } else {
            String v6_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "mContext");
            com.yunke.helper.script.util.XhsScriptUtil.a.i(v6_3);
            if ((!com.yunke.util.TaskAutoManager.a.k()) && (com.yunke.helper.script.util.WechatScriptUtil.a.Y())) {
                com.yunke.rpa.api.By.a.P0(6000);
            }
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
            this.U();
        }
        int v1_3 = com.yunke.rpa.api.By.a;
        v1_3.P0(1000);
        String v6_5 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "mContext");
        boolean v2_8 = com.yunke.helper.utils.AppUtils.a.l(v6_5);
        String v5_11 = com.yunke.helper.script.Script.a;
        String v6_6 = v5_11.n();
        int v7_1 = new StringBuilder();
        v7_1.append("appVersion:");
        v7_1.append(v2_8);
        com.yunke.util.j.a(v6_6, v7_1.toString());
        String v6_8 = new StringBuilder();
        v6_8.append("已装版本：小红书V");
        v6_8.append(v2_8);
        this.E0(v6_8.toString());
        boolean v2_10 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v2_10.l();
        this.Q();
        this.O();
        this.P();
        this.N();
        com.yunke.helper.script.TokerProtectListManager.a.h(2);
        v1_3.P0(2000);
        if (com.yunke.helper.script.XhsExtensionGuestScript.v0(this, 0, 1, 0)) {
            String v6_11 = v5_11.n();
            StringBuilder v11_1 = new StringBuilder();
            v11_1.append("isTimeOut:");
            v11_1.append(com.yunke.helper.script.XhsExtensionGuestScript.E);
            v11_1.append("--isNotAi:");
            v11_1.append(com.yunke.helper.script.XhsExtensionGuestScript.l);
            v11_1.append("--isHasPrivateSendComment:");
            v11_1.append(com.yunke.helper.script.XhsExtensionGuestScript.j);
            com.yunke.util.j.a(v6_11, v11_1.toString());
            if (!this.p()) {
                v2_10.s();
                com.yunke.util.j.a(v5_11.n(), "1111222333444");
                if (this.G()) {
                    if (!this.p()) {
                        com.yunke.util.j.a(v5_11.n(), "555666777888");
                        if ((com.yunke.helper.script.XhsExtensionGuestScript.b0(this, p14, 0, 2, 0)) || (com.yunke.helper.script.XhsExtensionGuestScript.b0(this, p14, 0, 2, 0))) {
                            if (!this.p()) {
                                if (!this.p()) {
                                    boolean v14_4 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                    if (!v14_4) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                        v14_4 = 0;
                                    }
                                    if (v14_4.getCommentAiSwitch() == 1) {
                                        boolean v14_8 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                        if (!v14_8) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                            v14_8 = 0;
                                        }
                                        com.yunke.helper.script.XhsExtensionGuestScript.B(this, v14_8.getId(), 0, 2, 0);
                                    } else {
                                        boolean v14_6 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                        if (!v14_6) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                            v14_6 = 0;
                                        }
                                        if (v14_6.getDirectMsgAiSwitch() == 1) {
                                        }
                                    }
                                    if (this.c0()) {
                                        return 1;
                                    } else {
                                        return 0;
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
                    } else {
                        return 0;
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

    static synthetic boolean X0(com.yunke.helper.script.XhsExtensionGuestScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.W0(p1);
    }

    private final com.yunke.repository.model.XHSContactsModel Y(com.yunke.rpa.uni.UiObject p33, String p34, String p35, String p36, int p37)
    {
        StringBuilder v5_1 = 0;
        if (!this.p()) {
            if (!this.o0()) {
                String v6_2 = new com.yunke.repository.model.XHSContactsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 524287, 0);
                int v4_12 = com.yunke.rpa.api.By.a;
                String v7_3 = v4_12.D("头像,").P(2000);
                if (v7_3 != null) {
                    int v13_25;
                    void v0_7 = this.C(kotlin.text.StringsKt.replace$default(p34, "回复", "", 0, 4, 0), v6_2);
                    int v10_6 = new StringBuilder();
                    v10_6.append("进入");
                    v10_6.append(p35);
                    void v0_8 = v0_7.E0(v10_6.toString());
                    v4_12.P0(1000);
                    int v12_4 = v4_12.q("TextView").r0("小红书号：").P(2000);
                    int v4_39 = v4_12.q("android.widget.TextView").r0("IP属地：").P(2000);
                    if (v4_39 == 0) {
                        v13_25 = 0;
                    } else {
                        v13_25 = v4_39.Q0();
                    }
                    Object v9_38;
                    String v8_1 = "";
                    if ((v13_25 == 0) || (android.text.TextUtils.isEmpty(v13_25))) {
                        v9_38 = "";
                    } else {
                        v9_38 = v13_25;
                    }
                    if (!android.text.TextUtils.isEmpty(v9_38)) {
                        int v14_34 = new StringBuilder();
                        v14_34.append(v9_38);
                        v14_34.append(",");
                        v6_2.setLabels(v14_34.toString());
                    }
                    Object v9_0 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v9_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v9_0 = 0;
                    }
                    int v28_0;
                    com.yunke.helper.script.Script v34_1;
                    Object v17_1;
                    String v18_2;
                    if (v9_0.getLocations().isEmpty()) {
                        v34_1 = v4_39;
                        v17_1 = "";
                        v18_2 = v12_4;
                        v28_0 = ",";
                    } else {
                        if ((v13_25 != 0) && (!android.text.TextUtils.isEmpty(v13_25))) {
                            v34_1 = v4_39;
                            v28_0 = ",";
                            int v14_4 = kotlin.text.StringsKt.replace$default(v13_25, "IP属地：", "", 0, 4, 0);
                            if (!android.text.TextUtils.isEmpty(v14_4)) {
                                int v15_7 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                if (v15_7 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                    v15_7 = 0;
                                }
                                int v15_8 = v15_7.getLocations();
                                int v4_8 = new java.util.ArrayList();
                                int v15_4 = v15_8.iterator();
                                while (v15_4.hasNext()) {
                                    Object v17_0 = v8_1;
                                    String v8_0 = v15_4.next();
                                    String v18_1 = v12_4;
                                    String v22_0 = v15_4;
                                    if (kotlin.text.StringsKt.contains$default(v14_4, ((String) v8_0), 0, 2, 0)) {
                                        v4_8.add(v8_0);
                                    }
                                    v8_1 = v17_0;
                                    v12_4 = v18_1;
                                    v15_4 = v22_0;
                                }
                                v17_1 = v8_1;
                                v18_2 = v12_4;
                                if (v4_8.isEmpty()) {
                                    String v1_5 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                    if (v1_5 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                        v1_5 = 0;
                                    }
                                    String v1_6 = v1_5.getLocations();
                                    java.util.Date v2_5 = new StringBuilder();
                                    v2_5.append("地址不符合，查询下一个");
                                    v2_5.append(v13_25);
                                    v2_5.append("---");
                                    v2_5.append(v1_6);
                                    v0_8.E0(v2_5.toString()).b1();
                                    return 0;
                                }
                            } else {
                                String v1_8 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                if (v1_8 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                    v1_8 = 0;
                                }
                                String v1_9 = v1_8.getLocations();
                                java.util.Date v2_7 = new StringBuilder();
                                v2_7.append("地址不符合，查询下一个");
                                v2_7.append(v13_25);
                                v2_7.append("---");
                                v2_7.append(v1_9);
                                v0_8.E0(v2_7.toString()).b1();
                                return 0;
                            }
                        } else {
                            String v1_11 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                            if (v1_11 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                v1_11 = 0;
                            }
                            String v1_12 = v1_11.getLocations();
                            java.util.Date v2_9 = new StringBuilder();
                            v2_9.append("地址不符合，查询下一个");
                            v2_9.append(v13_25);
                            v2_9.append("---");
                            v2_9.append(v1_12);
                            v0_8.E0(v2_9.toString()).b1();
                            return 0;
                        }
                    }
                    Object v9_8;
                    int v4_10 = com.yunke.helper.script.Script.a;
                    String v8_3 = v4_10.n();
                    if (v18_2 == null) {
                        v9_8 = 0;
                    } else {
                        v9_8 = v18_2.Q0();
                    }
                    String v11_2;
                    if (v34_1 == null) {
                        v11_2 = 0;
                    } else {
                        v11_2 = v34_1.Q0();
                    }
                    int v12_6 = new StringBuilder();
                    v12_6.append("个人主页");
                    v12_6.append(v9_8);
                    v12_6.append("-------包含");
                    v12_6.append(v11_2);
                    com.yunke.util.j.a(v8_3, v12_6.toString());
                    if (v18_2 != null) {
                        if (!kotlin.text.StringsKt.contains$default(v18_2.Q0(), com.yunke.helper.script.XhsExtensionGuestScript.f, 0, 2, 0)) {
                            String v8_7 = v18_2.Q0().substring(5);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "this as java.lang.String).substring(startIndex)");
                            String v8_9 = kotlin.text.StringsKt.trim(v8_7).toString();
                            v6_2.setNickName(p35);
                            v6_2.setThirdUserId(v8_9);
                            if (!android.text.TextUtils.isEmpty(v6_2.getThirdUserId())) {
                                if (!com.yunke.helper.script.TokerProtectListManager.a.j(2, v6_2.getThirdUserId())) {
                                    String v1_18 = v6_2.getThirdUserId();
                                    String v8_11 = v6_2.getNickName();
                                    Object v9_15 = new StringBuilder();
                                    v9_15.append(v1_18);
                                    v9_15.append(v8_11);
                                    if (!com.yunke.helper.script.XhsExtensionGuestScript.C.contains(v9_15.toString())) {
                                        String v1_21 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                        if (v1_21 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                            v1_21 = 0;
                                        }
                                        if ((v1_21.getFilterExecutedSwitch() != 1) || (!com.yunke.helper.script.XhsExtensionGuestScript.k.contains(v6_2.getNickName()))) {
                                            String v8_18;
                                            String v1_25 = com.yunke.rpa.api.By.a;
                                            Object v9_18 = com.yunke.rpa.uni.BySelector.Q(v1_25.q("android.widget.Button").x("关注"), 0, 1, 0);
                                            int v13_7 = com.yunke.rpa.uni.BySelector.Q(v1_25.q("android.widget.Button").x("粉丝"), 0, 1, 0);
                                            String v8_17 = com.yunke.rpa.uni.BySelector.Q(v1_25.q("android.widget.Button").x("获赞与收藏"), 0, 1, 0);
                                            if (v8_17 == null) {
                                                v8_18 = 0;
                                            } else {
                                                String v22_2 = v8_17.F();
                                                if (v22_2 == null) {
                                                } else {
                                                    v8_18 = kotlin.text.StringsKt.replace$default(v22_2, "获赞与收藏", "", 0, 4, 0);
                                                }
                                            }
                                            String v8_20;
                                            v6_2.setLike(String.valueOf(v8_18));
                                            if (v13_7 == 0) {
                                                v8_20 = 0;
                                            } else {
                                                String v22_3 = v13_7.F();
                                                if (v22_3 == null) {
                                                } else {
                                                    v8_20 = kotlin.text.StringsKt.replace$default(v22_3, "粉丝", "", 0, 4, 0);
                                                }
                                            }
                                            String v8_22;
                                            v6_2.setFollower(String.valueOf(v8_20));
                                            if (v9_18 == null) {
                                                v8_22 = 0;
                                            } else {
                                                String v22_5 = v9_18.F();
                                                if (v22_5 == null) {
                                                } else {
                                                    v8_22 = kotlin.text.StringsKt.replace$default(v22_5, "关注", "", 0, 4, 0);
                                                }
                                            }
                                            v6_2.setFollowing(String.valueOf(v8_22));
                                            String v8_24 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                            if (v8_24 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v8_24 = 0;
                                            }
                                            if ((v8_24.getFollowerMinSwitch() == 1) && (!kotlin.text.StringsKt.contains$default(v6_2.getFollower(), "万+", 0, 2, 0))) {
                                                if (!kotlin.text.StringsKt.contains$default(v6_2.getFollower(), "万", 0, 2, 0)) {
                                                    String v8_31 = Integer.parseInt(v6_2.getFollower());
                                                    String v11_8 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                    if (v11_8 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                        v11_8 = 0;
                                                    }
                                                    if (v8_31 >= v11_8.getFollowerMin()) {
                                                        String v18_5;
                                                        if (v9_18 == null) {
                                                            v18_5 = 0;
                                                        } else {
                                                            String v1_34;
                                                            String v1_32 = com.yunke.rpa.uni.BySelector.G(v1_25.n(0, v7_3.l().bottom, com.blankj.utilcode.util.g1.d(), v9_18.l().top).m("android.widget.LinearLayout"), 0, 1, 0);
                                                            if (v1_32 == null) {
                                                                v1_34 = new java.util.ArrayList();
                                                            } else {
                                                                String v8_43 = new java.util.ArrayList();
                                                                String v1_33 = v1_32.iterator();
                                                                while (v1_33.hasNext()) {
                                                                    Object v9_3 = ((com.yunke.rpa.uni.UiObject) v1_33.next()).F();
                                                                    if (v9_3 != null) {
                                                                        v8_43.add(v9_3);
                                                                    }
                                                                    if (!v0_8.p()) {
                                                                        String v1_52 = v0_8.K(v6_2.getComment(), p36, 1);
                                                                        java.util.Date v35_1;
                                                                        String v8_50 = v0_8.T(v6_2.getThirdUserId());
                                                                        Object v9_28 = com.yunke.rpa.api.By.a;
                                                                        v9_28.P0(1000);
                                                                        if (v8_50 != null) {
                                                                            v35_1 = v1_52;
                                                                            v1_52 = v8_50.getUrl().length();
                                                                            if (v1_52 != null) {
                                                                                v6_2.setAvatar(v8_50.getUrl());
                                                                                String v1_76;
                                                                                int v14_31;
                                                                                v0_8.y(v6_2);
                                                                                if (!android.text.TextUtils.isEmpty(v35_1)) {
                                                                                    v14_31 = 0;
                                                                                    v1_76 = v35_1;
                                                                                } else {
                                                                                    v14_31 = 0;
                                                                                    v1_76 = v0_8.K(v6_2.getComment(), p36, 0);
                                                                                }
                                                                                java.util.Date v2_30 = com.yunke.rpa.api.By.a;
                                                                                v2_30.P0(1000);
                                                                                if (!com.yunke.helper.script.XhsExtensionGuestScript.k.contains(v6_2.getNickName())) {
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "保存11111");
                                                                                    com.yunke.helper.script.XhsExtensionGuestScript.k.add(v6_2.getNickName());
                                                                                }
                                                                                com.yunke.rpa.uni.UiObject v3_13 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                                if (v3_13 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                    v3_13 = v18_5;
                                                                                }
                                                                                int v4_47 = 1;
                                                                                if ((v3_13.getDirectMsgSwitch() == 1) && ((!android.text.TextUtils.isEmpty(v1_76)) && (!v0_8.v(v1_76, v6_2)))) {
                                                                                    v4_47 = v14_31;
                                                                                }
                                                                                if (v0_8.j0()) {
                                                                                    v0_8 = v0_8.b1();
                                                                                }
                                                                                if ((android.text.TextUtils.isEmpty(v1_76)) || (v0_8.N0(p33, v6_2, v1_76, p37))) {
                                                                                    int v10_12 = v4_47;
                                                                                } else {
                                                                                    v10_12 = v14_31;
                                                                                }
                                                                                v2_30.P0(1500);
                                                                                if (!v0_8.p()) {
                                                                                    if (v0_8.j0()) {
                                                                                        v0_8.b1();
                                                                                    }
                                                                                    if (v10_12 != 0) {
                                                                                        return v6_2;
                                                                                    } else {
                                                                                        return v18_5;
                                                                                    }
                                                                                } else {
                                                                                    return v18_5;
                                                                                }
                                                                            } else {
                                                                                String v1_56 = new java.io.File(v8_50.getImgPath());
                                                                                v1_52 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v1_56.getName(), okhttp3.RequestBody.Companion.create(v1_56, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                                                                if (v1_52.body() == null) {
                                                                                } else {
                                                                                    v1_52 = ((com.yunke.entity.YunkeDataEntity) v1_52.body());
                                                                                    if (v1_52 == null) {
                                                                                        v1_52 = v18_5;
                                                                                    } else {
                                                                                        v1_52 = ((com.yunke.common.net.entity.FileEntity) v1_52.getData());
                                                                                        if (v1_52 == null) {
                                                                                        } else {
                                                                                            v1_52 = v1_52.getFilePath();
                                                                                        }
                                                                                    }
                                                                                    if (v1_52 == null) {
                                                                                        v1_52 = v17_1;
                                                                                    }
                                                                                    if (v1_52.length() <= 0) {
                                                                                    } else {
                                                                                        v6_2.setAvatar(v1_52);
                                                                                        com.yunke.rpa.uni.UiObject v3_5 = com.yunke.helper.UiApp.mContext;
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "mContext");
                                                                                        java.util.Date v2_21 = com.yunke.repository.db.AppDB.Companion.get(v3_5).getXhsAvatarDao();
                                                                                        v8_50.setUrl(v1_52);
                                                                                        v8_50.setUploadTime(new java.util.Date());
                                                                                        v2_21.updateAvatar(v8_50);
                                                                                        v8_50.setUrl(v1_52);
                                                                                        v1_52 = new java.util.Date();
                                                                                        v8_50.setUploadTime(v1_52);
                                                                                        v0_8 = v0_8.e1(v8_50);
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            String v8_51 = com.yunke.helper.script.Script.a;
                                                                            com.yunke.util.j.a(v8_51.n(), "个人信息获取的实体为空");
                                                                            int v13_23 = new com.yunke.repository.db.table.XHSAvatarModel(0, 0, 0, 0, 0, 31, 0);
                                                                            v13_23.setTiktokId(v6_2.getThirdUserId());
                                                                            v13_23.setCreateTime(new java.util.Date());
                                                                            com.yunke.util.j.a(v8_51.n(), "添加个人信息");
                                                                            v0_8 = v0_8.R0(0);
                                                                            v9_28.P0(1500);
                                                                            int v14_21 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_21, "getInstance(UiApp.mConte…iceImgUrl(UiApp.mContext)");
                                                                            com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v14_21);
                                                                            com.yunke.util.j.a(v8_51.n(), "image获取中 ");
                                                                            v9_28.P0(1500);
                                                                            int v4_33 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v14_21);
                                                                            if (v4_33 == 0) {
                                                                                v9_28.P0(4000);
                                                                                v4_33 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v14_21);
                                                                            }
                                                                            StringBuilder v5_7 = v8_51.n();
                                                                            Object v9_31 = new StringBuilder();
                                                                            v9_31.append("image!=null ");
                                                                            v9_31.append(0);
                                                                            v9_31.append(" ");
                                                                            com.yunke.util.j.a(v5_7, v9_31.toString());
                                                                            v0_8 = v0_8.R0(1);
                                                                            if ((v4_33 != 0) && (v13_23.getTiktokId().length() > 0)) {
                                                                                StringBuilder v5_12 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                                                                                int v14_25 = new StringBuilder();
                                                                                v14_25.append(v5_12);
                                                                                v14_25.append(java.io.File.separator);
                                                                                v14_25.append("tiktok");
                                                                                StringBuilder v5_14 = v14_25.toString();
                                                                                int v14_26 = v6_2.getThirdUserId();
                                                                                int v15_23 = new StringBuilder();
                                                                                v15_23.append(v14_26);
                                                                                v15_23.append(".webp");
                                                                                Object v9_36 = new java.io.File(v5_14, v15_23.toString());
                                                                                int v4_40 = v0_8.a1(v4_33, v7_3, v9_36);
                                                                                StringBuilder v5_15 = v8_51.n();
                                                                                String v7_6 = new StringBuilder();
                                                                                v7_6.append("ScreenCaptureManager saveAvatar ");
                                                                                v7_6.append(v4_40);
                                                                                com.yunke.util.j.a(v5_15, v7_6.toString());
                                                                                if (v4_40 != 0) {
                                                                                    int v4_41 = v9_36.getAbsolutePath();
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_41, "avatarFile.absolutePath");
                                                                                    v13_23.setImgPath(v4_41);
                                                                                    int v4_42 = com.yunke.repository.db.AppDB.Companion;
                                                                                    StringBuilder v5_17 = com.yunke.helper.UiApp.mContext;
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_17, "mContext");
                                                                                    v4_42.get(v5_17).getXhsAvatarDao().insertAvatar(v13_23);
                                                                                    v0_8 = v0_8.j(v13_23);
                                                                                    v35_1 = v1_52;
                                                                                    int v16_4 = v8_51;
                                                                                    v1_52 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v9_36.getName(), okhttp3.RequestBody.Companion.create(v9_36, okhttp3.MediaType.Companion.parse("*/*")))).execute().body());
                                                                                    if (v1_52 == null) {
                                                                                        v1_52 = v18_5;
                                                                                    } else {
                                                                                        v1_52 = ((com.yunke.common.net.entity.FileEntity) v1_52.getData());
                                                                                        if (v1_52 == null) {
                                                                                        } else {
                                                                                            v1_52 = v1_52.getFilePath();
                                                                                        }
                                                                                    }
                                                                                    String v8_54;
                                                                                    if (v1_52 != null) {
                                                                                        v8_54 = v1_52;
                                                                                    } else {
                                                                                        v8_54 = v17_1;
                                                                                    }
                                                                                    String v1_70 = v16_4.n();
                                                                                    java.util.Date v2_25 = new StringBuilder();
                                                                                    v2_25.append("uploadAvatar fileUrl ");
                                                                                    v2_25.append(v8_54);
                                                                                    v2_25.append(" ");
                                                                                    com.yunke.util.j.a(v1_70, v2_25.toString());
                                                                                    v1_52 = v8_54.length();
                                                                                    if (v1_52 <= null) {
                                                                                    } else {
                                                                                        v6_2.setAvatar(v8_54);
                                                                                        String v1_71 = com.yunke.helper.UiApp.mContext;
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_71, "mContext");
                                                                                        String v1_73 = v4_42.get(v1_71).getXhsAvatarDao();
                                                                                        v13_23.setUrl(v8_54);
                                                                                        v13_23.setUploadTime(new java.util.Date());
                                                                                        v1_73.updateAvatar(v13_23);
                                                                                        v13_23.setUrl(v8_54);
                                                                                        v1_52 = new java.util.Date();
                                                                                        v13_23.setUploadTime(v1_52);
                                                                                        v0_8 = v0_8.e1(v13_23);
                                                                                    }
                                                                                }
                                                                            }
                                                                            v35_1 = v1_52;
                                                                        }
                                                                    } else {
                                                                        return v18_5;
                                                                    }
                                                                    String v1_26 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                    if (v1_26 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                        v1_26 = 0;
                                                                    }
                                                                    String v1_27 = v1_26.getFollowerMin();
                                                                    java.util.Date v2_12 = new StringBuilder();
                                                                    v2_12.append("粉丝数小于");
                                                                    v2_12.append(v1_27);
                                                                    v2_12.append("，查询下一个");
                                                                    v0_8.E0(v2_12.toString()).b1();
                                                                    return 0;
                                                                }
                                                                v1_34 = kotlin.collections.CollectionsKt.toMutableList(v8_43);
                                                                if (v1_34 == null) {
                                                                }
                                                            }
                                                            String v8_45 = new java.util.ArrayList();
                                                            Object v9_22 = v1_34.iterator();
                                                            while (v9_22.hasNext()) {
                                                                String v11_0 = v9_22.next();
                                                                if (kotlin.text.StringsKt.contains$default(((String) v11_0), "男，", 0, 2, 0)) {
                                                                    v8_45.add(v11_0);
                                                                }
                                                            }
                                                            Object v9_24 = new java.util.ArrayList();
                                                            String v11_13 = v1_34.iterator();
                                                            while (v11_13.hasNext()) {
                                                                int v13_0 = v11_13.next();
                                                                if (kotlin.text.StringsKt.contains$default(((String) v13_0), "女，", 0, 2, 0)) {
                                                                    v9_24.add(v13_0);
                                                                }
                                                            }
                                                            int v4_3;
                                                            if (v8_45.isEmpty()) {
                                                                v4_3 = v17_1;
                                                            } else {
                                                                v4_3 = ((String) v8_45.get(0));
                                                            }
                                                            String v11_16;
                                                            if (v9_24.isEmpty()) {
                                                                v11_16 = v17_1;
                                                            } else {
                                                                v11_16 = ((String) v9_24.get(0));
                                                            }
                                                            String v8_46;
                                                            Object v9_26;
                                                            if (android.text.TextUtils.isEmpty(v11_16)) {
                                                                if (android.text.TextUtils.isEmpty(v4_3)) {
                                                                    v8_46 = -1;
                                                                    v9_26 = v17_1;
                                                                } else {
                                                                    Object v9_27 = v0_8.z(v4_3, "男，");
                                                                    v1_34.removeAll(v8_45);
                                                                    v9_26 = "男";
                                                                    v8_46 = v9_27;
                                                                }
                                                            } else {
                                                                v8_46 = v0_8.z(v4_3, "女，");
                                                                v1_34.removeAll(v9_24);
                                                                v9_26 = "女";
                                                            }
                                                            if (!android.text.TextUtils.isEmpty(v9_26)) {
                                                                int v12_13 = v6_2.getLabels();
                                                                int v13_12 = new StringBuilder();
                                                                v13_12.append(v12_13);
                                                                v13_12.append(v9_26);
                                                                v6_2.setLabels(v13_12.toString());
                                                            }
                                                            int v12_15;
                                                            if (v8_46 <= null) {
                                                                v12_15 = v28_0;
                                                            } else {
                                                                int v12_16 = v6_2.getLabels();
                                                                int v13_14 = new StringBuilder();
                                                                v13_14.append(v12_16);
                                                                v12_15 = v28_0;
                                                                v13_14.append(v12_15);
                                                                v13_14.append(v8_46);
                                                                v13_14.append("岁");
                                                                v6_2.setLabels(v13_14.toString());
                                                            }
                                                            if ((android.text.TextUtils.isEmpty(v9_26)) && (v8_46 <= null)) {
                                                                int v15_14 = v17_1;
                                                            } else {
                                                                v15_14 = v12_15;
                                                            }
                                                            if (v1_34.size() > 0) {
                                                                int v13_18 = v1_34.size();
                                                                int v14_0 = 0;
                                                                while (v14_0 < v13_18) {
                                                                    String v18_0;
                                                                    String v23_0;
                                                                    if (v14_0 != 0) {
                                                                        v23_0 = v4_3;
                                                                        v18_0 = v5_1;
                                                                        int v4_49 = v6_2.getLabels();
                                                                        StringBuilder v5_25 = v1_34.get(v14_0);
                                                                        int v10_14 = new StringBuilder();
                                                                        v10_14.append(v4_49);
                                                                        v10_14.append(v12_15);
                                                                        v10_14.append(v5_25);
                                                                        v6_2.setLabels(v10_14.toString());
                                                                    } else {
                                                                        v18_0 = v5_1;
                                                                        StringBuilder v5_0 = v6_2.getLabels();
                                                                        int v10_0 = v1_34.get(v14_0);
                                                                        v23_0 = v4_3;
                                                                        int v4_1 = new StringBuilder();
                                                                        v4_1.append(v15_14);
                                                                        v4_1.append(v5_0);
                                                                        v4_1.append(v12_15);
                                                                        v4_1.append(v10_0);
                                                                        v6_2.setLabels(v4_1.toString());
                                                                    }
                                                                    v14_0++;
                                                                    v5_1 = v18_0;
                                                                    v4_3 = v23_0;
                                                                }
                                                            }
                                                            String v23_7 = v4_3;
                                                            v18_5 = v5_1;
                                                            String v1_36 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                            if (v1_36 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                v1_36 = v18_5;
                                                            }
                                                            if (v1_36.getSex() != 0) {
                                                                String v1_38 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                if (v1_38 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                    v1_38 = v18_5;
                                                                }
                                                                if ((v1_38.getSex() != 1) || (android.text.TextUtils.isEmpty(v11_16))) {
                                                                    String v1_41 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                    if (v1_41 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                        v1_41 = v18_5;
                                                                    }
                                                                    if ((v1_41.getSex() != 2) || (android.text.TextUtils.isEmpty(v23_7))) {
                                                                        if (android.text.TextUtils.isEmpty(v9_26)) {
                                                                            v0_8.E0("性别不符合条件，查询下一个").b1();
                                                                            return v18_5;
                                                                        }
                                                                    } else {
                                                                        v0_8.E0("性别为{男}不符合条件，查询下一个").b1();
                                                                        return v18_5;
                                                                    }
                                                                } else {
                                                                    v0_8.E0("性别为{女}不符合条件，查询下一个").b1();
                                                                    return v18_5;
                                                                }
                                                            }
                                                            String v1_45 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                            if (v1_45 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                v1_45 = v18_5;
                                                            }
                                                            if (v1_45.getAgeGroupSwitch() == 1) {
                                                                if (v8_46 > null) {
                                                                    int v4_18 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                    if (v4_18 == 0) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                        v4_18 = v18_5;
                                                                    }
                                                                    if (v4_18.getAgeGroupMin() < v8_46) {
                                                                        int v4_20 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                        if (v4_20 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                            v4_20 = v18_5;
                                                                        }
                                                                        if (v4_20.getAgeGroupMax() > v8_46) {
                                                                            if (v8_46 < null) {
                                                                                v0_8.E0("年龄不符合，查询下一个").b1();
                                                                                return v18_5;
                                                                            }
                                                                            String v1_49 = com.yunke.helper.script.Script.a.n();
                                                                            int v4_22 = v6_2.getLabels();
                                                                            StringBuilder v5_3 = new StringBuilder();
                                                                            v5_3.append("个人主页 contactsModel.labels=");
                                                                            v5_3.append(v4_22);
                                                                            com.yunke.util.j.a(v1_49, v5_3.toString());
                                                                        }
                                                                    }
                                                                    v0_8.E0("年龄不符合，查询下一个").b1();
                                                                    return v18_5;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    String v8_32 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                    if (v8_32 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                        v8_32 = 0;
                                                    }
                                                    if (v8_32.getFollowerMin() > 10000) {
                                                        int v12_9 = (Double.parseDouble(kotlin.text.StringsKt.replace$default(v6_2.getFollower(), "万", "", 0, 4, 0)) * ((double) 10000));
                                                        String v8_35 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                        if (v8_35 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                            v8_35 = 0;
                                                        }
                                                        if (v12_9 >= ((double) v8_35.getFollowerMin())) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            v0_8.E0("过滤当前用户").b1();
                                            return 0;
                                        }
                                    } else {
                                        com.yunke.util.j.a(v4_10.n(), "操作过，返回");
                                        v0_8.b1();
                                        return 0;
                                    }
                                } else {
                                    String v1_3 = v4_10.n();
                                    java.util.Date v2_1 = v6_2.getThirdUserId();
                                    com.yunke.rpa.uni.UiObject v3_0 = v6_2.getNickName();
                                    int v4_6 = new StringBuilder();
                                    v4_6.append("白名单命中，跳过 id=");
                                    v4_6.append(v2_1);
                                    v4_6.append(" name=");
                                    v4_6.append(v3_0);
                                    com.yunke.util.j.a(v1_3, v4_6.toString());
                                    v0_8.E0("白名单忽略").b1();
                                    return 0;
                                }
                            } else {
                                v0_8.b1();
                                return 0;
                            }
                        } else {
                            v0_8.b1();
                            return 0;
                        }
                    } else {
                        v0_8.b1();
                        return 0;
                    }
                } else {
                    this.b1();
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic com.yunke.repository.model.XHSContactsModel Z(com.yunke.helper.script.XhsExtensionGuestScript p6, com.yunke.rpa.uni.UiObject p7, String p8, String p9, String p10, int p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.Y(p7, p8, p9, p10, p11);
    }

    public static synthetic boolean Z0(com.yunke.helper.script.XhsExtensionGuestScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.Y0(p1, p2);
    }

    public static final synthetic void a(com.yunke.helper.script.XhsExtensionGuestScript p0, String p1)
    {
        p0.o(p1);
        return;
    }

    private final boolean a0(com.yunke.repository.db.table.AppInstanceModel p19, boolean p20)
    {
        void v0_0 = this;
        if (!this.p()) {
            if (p20) {
                if (this.u0(7)) {
                    com.yunke.rpa.uni.BySelector v3_9 = com.yunke.rpa.api.By.a;
                    v3_9.P0(1000);
                    String v12_5 = v3_9.z("首页").m("android.view.ViewGroup").w0(1).P(1000);
                    if (v12_5 == null) {
                        String v4_8 = v3_9.R0("首页").m("TextView").w0(1).P(1000);
                        if (v4_8 != null) {
                            com.yunke.rpa.uni.UiObject.s0(v4_8, 0, 0, 2, 0);
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject.s0(v12_5, 0, 0, 2, 0);
                    }
                    v3_9.P0(2000);
                    com.yunke.rpa.uni.BySelector v3_18 = v3_9.z("搜索").m("android.widget.Button").w0(1).P(1000);
                    if (v3_18 != null) {
                        com.yunke.rpa.uni.UiObject.s0(v3_18, 0, 0, 2, 0);
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "navigateToMainUi back 失败，改用 Intent 启动搜索页");
                    android.view.accessibility.AccessibilityNodeInfo v13_10 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_10, "mContext");
                    com.yunke.helper.script.util.XhsScriptUtil.a.l(v13_10);
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                    v0_0 = this.U();
                    com.yunke.rpa.api.By.a.P0(2000);
                }
            } else {
                if (this.c1(p19)) {
                    String v12_11 = com.yunke.rpa.api.By.a;
                    v12_11.P0(1000);
                    void v0_2 = this.E0("正在进入搜索频道，请稍等...");
                    if (p19 == null) {
                        android.view.accessibility.AccessibilityNodeInfo v13_12 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_12, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.l(v13_12);
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                        v0_0 = v0_2.U();
                    } else {
                        v0_0 = v0_2.U();
                        int v14_3 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_3, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.l(v14_3);
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p19.getIndex());
                        v12_11.P0(2000);
                    }
                } else {
                    return 0;
                }
            }
            String v7_0;
            String v12_13 = com.yunke.rpa.api.By.a;
            v12_13.P0(2000);
            com.yunke.rpa.uni.BySelector v3_2 = v12_13.q("EditText").r(1).w0(1).P(5000);
            String v4_0 = com.yunke.helper.script.Script.a;
            String v6_1 = v4_0.n();
            if (v3_2 == null) {
                v7_0 = 0;
            } else {
                v7_0 = 1;
            }
            android.view.accessibility.AccessibilityNodeInfo v13_1 = new StringBuilder();
            v13_1.append("进入搜索页searchEditNode!=null ");
            v13_1.append(v7_0);
            v13_1.append(" ");
            com.yunke.util.j.a(v6_1, v13_1.toString());
            if (v3_2 != null) {
                String v6_4;
                if (!com.yunke.helper.script.XhsExtensionGuestScript.p) {
                    String v6_3 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v6_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v6_3 = 0;
                    }
                    v6_4 = v6_3.getIndustry();
                } else {
                    String v6_5 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v6_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v6_5 = 0;
                    }
                    String v6_6 = v6_5.getIndustry();
                    android.view.accessibility.AccessibilityNodeInfo v13_5 = new StringBuilder();
                    v13_5.append("#");
                    v13_5.append(v6_6);
                    v6_4 = v13_5.toString();
                }
                String v4_1;
                com.yunke.rpa.uni.UiObject.u(v3_2, 0, 0, 2, 0);
                v12_13.P0(1000);
                v3_2.K0(v6_4, 0);
                com.yunke.rpa.uni.BySelector v3_4 = new StringBuilder();
                v3_4.append("开始查找“");
                v3_4.append(v6_4);
                v3_4.append("”相关内容，请稍等...");
                void v0_1 = v0_0.E0(v3_4.toString());
                boolean v1_2 = v12_13.q("Button").n0("搜索").w0(1).P(3000);
                com.yunke.rpa.uni.BySelector v3_8 = v4_0.n();
                if (!v1_2) {
                    v4_1 = 0;
                } else {
                    v4_1 = 1;
                }
                StringBuilder v5_3 = new StringBuilder();
                v5_3.append("搜索页搜索点击   searchTvNode!=null ");
                v5_3.append(v4_1);
                v5_3.append("---");
                v5_3.append(v6_4);
                v5_3.append(" ");
                com.yunke.util.j.a(v3_8, v5_3.toString());
                if (v1_2) {
                    if (!v0_1.p()) {
                        v12_13.P0(1000);
                        com.yunke.rpa.api.By.x(v12_13, v1_2.unwrap(), 0, 0, 4, 0);
                        v12_13.P0(3000);
                        boolean v1_7 = v12_13.q("androidx.viewpager.widget.ViewPager").P(3000);
                        if (v1_7) {
                            boolean v1_8 = v1_7.I(v12_13.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                            if ((v1_8) && (!v1_8.isEmpty())) {
                                return 1;
                            } else {
                                return 0;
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
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean a1(android.graphics.Bitmap p4, com.yunke.rpa.uni.UiObject p5, java.io.File p6)
    {
        try {
            android.graphics.Bitmap$CompressFormat v5_4;
            boolean v4_2 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(p4, p5.l().left, p5.l().top, p5.l().width(), p5.l().height()));
        } catch (Exception) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "截屏报错");
            return 0;
        }
        if (android.os.Build$VERSION.SDK_INT < 30) {
            v5_4 = android.graphics.Bitmap$CompressFormat.WEBP;
        } else {
            v5_4 = com.yunke.helper.script.i.a();
        }
        return com.blankj.utilcode.util.l0.u0(v4_2, p6, v5_4);
    }

    public static final synthetic void b(com.yunke.helper.script.XhsExtensionGuestScript p0, String p1, int p2)
    {
        p0.A(p1, p2);
        return;
    }

    static synthetic boolean b0(com.yunke.helper.script.XhsExtensionGuestScript p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.a0(p1, p2);
    }

    private final void b1()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_4 = v0.q("android.widget.ImageView").v("返回").P(2000);
        if (v1_4 == 0) {
            com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
        } else {
            if ((!v1_4.isClickable()) || (!v1_4.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v1_4, 0, 0, 2, 0);
            }
        }
        v0.P0(1000);
        return;
    }

    public static final synthetic java.util.List c()
    {
        return com.yunke.helper.script.XhsExtensionGuestScript.n;
    }

    private final boolean c0()
    {
        long v4_0;
        boolean v1_30;
        void v0 = this;
        int v2_17 = 1;
        com.yunke.rpa.api.By v3_12 = 0;
        if (!com.yunke.helper.script.XhsExtensionGuestScript.p) {
            v1_30 = 0;
            v4_0 = 0;
        } else {
            v1_30 = 1;
            v4_0 = 0;
        }
        while (!v0.p()) {
            if (!v0.o0()) {
                if (!v0.d0()) {
                    if (!v0.E()) {
                        int v17_3;
                        if (!v0.q()) {
                            String v5_5 = v0.I();
                            if (v5_5 != null) {
                                com.yunke.helper.script.XhsExtensionGuestScript.r = 0;
                                int v6_1 = v5_5.p();
                                int v7 = v3_12;
                                while (v7 < v6_1) {
                                    if (!v0.p()) {
                                        int v17_1;
                                        int v18;
                                        int v8_2 = v5_5.o(v7);
                                        if (v8_2 != 0) {
                                            if (v8_2.isVisibleToUser()) {
                                                CharSequence v9_7 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                if (v9_7 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v9_7 = 0;
                                                }
                                                if ((v9_7.getFilterAdsSponsor() == v2_17) && (v8_2.N(com.yunke.rpa.api.By.a.q("TextView").n0("赞助")) != null)) {
                                                    CharSequence v9_13 = v3_12;
                                                } else {
                                                    v9_13 = v2_17;
                                                }
                                                if (v9_13 != null) {
                                                    if (v8_2.N(com.yunke.rpa.api.By.a.q("TextView").n0("广告")) != null) {
                                                        v9_13 = v3_12;
                                                    } else {
                                                        v9_13 = v2_17;
                                                    }
                                                }
                                                String v13_6 = com.yunke.rpa.api.By.a;
                                                if (v8_2.N(v13_6.q("androidx.recyclerview.widget.RecyclerView").w0(v2_17)) == null) {
                                                    String v11_5 = v8_2.N(v13_6.q("TextView").n0("大家都在搜"));
                                                    com.yunke.rpa.api.By v3_23 = v8_2.N(v13_6.q("TextView").n0("热门城市"));
                                                    int v2_2 = v8_2.N(v13_6.q("TextView").r0("ai总结"));
                                                    if (v2_2 == 0) {
                                                        v18 = v1_30;
                                                        boolean v1_4 = com.yunke.helper.accessibility.n.N(v8_2.unwrap(), "com.xingin.xhs:id/dx7");
                                                        if (!v1_4) {
                                                            v1_4 = com.yunke.helper.accessibility.n.N(v8_2.unwrap(), "com.xingin.xhs:id/dvc");
                                                        }
                                                        if (!v1_4) {
                                                            v1_4 = com.yunke.helper.accessibility.n.N(v8_2.unwrap(), "com.xingin.xhs:id/e08");
                                                        }
                                                        if (!v1_4) {
                                                            v1_4 = com.yunke.helper.accessibility.n.N(v8_2.unwrap(), "com.xingin.xhs:id/e5j");
                                                        }
                                                        if (!v1_4) {
                                                            v1_4 = com.yunke.helper.accessibility.n.N(v8_2.unwrap(), "com.xingin.xhs:id/e8m");
                                                        }
                                                        int v2_10 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                        if (v2_10 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                            v2_10 = 0;
                                                        }
                                                        int v2_12;
                                                        if (v2_10.getPublicationDay() != -1) {
                                                            v2_12 = 0;
                                                        } else {
                                                            v2_12 = 1;
                                                        }
                                                        if ((!v1_4) || (v2_12 != 0)) {
                                                            if (!v1_4) {
                                                                v2_12 = 1;
                                                            }
                                                        } else {
                                                            String v14_5 = v1_4.getText().toString();
                                                            if ((v14_5.length() > 0) && (v2_12 == 0)) {
                                                                int v2_13 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                if (v2_13 == 0) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                    v2_13 = 0;
                                                                }
                                                                v2_12 = v0.r(v2_13.getPublicationDay(), com.yunke.common.util.DateUtils.a.b(v14_5));
                                                            }
                                                        }
                                                        boolean v1_9;
                                                        String v10_2 = com.yunke.helper.script.Script.a;
                                                        String v14_6 = v10_2.n();
                                                        if (!v1_4) {
                                                            v1_9 = 0;
                                                        } else {
                                                            v1_9 = v1_4.getText();
                                                        }
                                                        com.yunke.repository.model.TiktokTaskConfigModel v19_1 = v2_12;
                                                        int v2_16 = new StringBuilder();
                                                        v2_16.append("列表第");
                                                        v2_16.append(v7);
                                                        com.yunke.rpa.uni.UiObject v20 = v3_23;
                                                        v2_16.append("个---time---");
                                                        v2_16.append(v1_9);
                                                        v2_16.append("----");
                                                        com.yunke.util.j.a(v14_6, v2_16.toString());
                                                        int v2_20 = v8_2.I(v13_6.q("TextView"));
                                                        if ((v19_1 != null) && ((v9_13 != null) && ((v11_5 == null) && ((v20 == null) && (!v2_20.isEmpty()))))) {
                                                            CharSequence v9_1 = ((com.yunke.rpa.uni.UiObject) v2_20.get(0));
                                                            String v11_0 = v9_1.Q0();
                                                            if (((kotlin.text.StringsKt.endsWith$default(v11_0, "km", 0, 2, 0)) || (new kotlin.text.Regex("\\d+:\\d+").matches(v11_0))) && (v2_20.size() > 1)) {
                                                                com.yunke.rpa.api.By v3_7 = v10_2.n();
                                                                String v11_1 = v9_1.getText();
                                                                String v13_2 = new StringBuilder();
                                                                v13_2.append("需要替换name===");
                                                                v13_2.append(v11_1);
                                                                com.yunke.util.j.a(v3_7, v13_2.toString());
                                                                v11_0 = ((com.yunke.rpa.uni.UiObject) v2_20.get(1)).Q0();
                                                            }
                                                            if (v18 == 0) {
                                                                int v16_0;
                                                                if (v0.g0(v11_0)) {
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_0, com.yunke.helper.script.XhsExtensionGuestScript.s)) {
                                                                        v16_0 = 0;
                                                                        com.yunke.helper.script.XhsExtensionGuestScript.t = 0;
                                                                    } else {
                                                                        boolean v1_13 = com.yunke.helper.script.XhsExtensionGuestScript.t;
                                                                        if (v1_13 <= 10) {
                                                                            com.yunke.helper.script.XhsExtensionGuestScript.t = (v1_13 + 1);
                                                                            v16_0 = 0;
                                                                        } else {
                                                                            com.yunke.helper.script.XhsExtensionGuestScript.g = 1;
                                                                            return 1;
                                                                        }
                                                                    }
                                                                    com.yunke.helper.script.XhsExtensionGuestScript.s = v11_0;
                                                                } else {
                                                                    com.yunke.rpa.api.By v3_11 = v10_2.n();
                                                                    CharSequence v9_2 = v9_1.getText();
                                                                    int v2_22 = v2_20.size();
                                                                    StringBuilder v12_5 = new StringBuilder();
                                                                    v12_5.append("列表第");
                                                                    v12_5.append(v7);
                                                                    v12_5.append("个---name===");
                                                                    v12_5.append(v9_2);
                                                                    v12_5.append("----");
                                                                    v12_5.append(v2_22);
                                                                    com.yunke.util.j.a(v3_11, v12_5.toString());
                                                                    v0.s(v8_2, v11_0);
                                                                    if (!v0.q()) {
                                                                        v16_0 = 0;
                                                                    } else {
                                                                        v1_30 = v18;
                                                                        v4_0 = 1;
                                                                        v17_3 = 1;
                                                                        if (v4_0 != 0) {
                                                                            v3_12 = 0;
                                                                            v2_17 = v17_3;
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                        return v3_12;
                                                                    }
                                                                }
                                                                v0 = v0.h(v11_0);
                                                                if (com.yunke.helper.script.XhsExtensionGuestScript.u) {
                                                                    int v2_26;
                                                                    com.yunke.helper.script.XhsExtensionGuestScript.u = v16_0;
                                                                    v0 = v0.E0("评论列表异常，回到首页重新进入");
                                                                    com.yunke.util.j.a(v10_2.n(), "评论列表异常回首页重新进入，先尝试点击搜索按钮兜底");
                                                                    boolean v1_24 = v0.a0(com.yunke.helper.script.XhsExtensionGuestScript.v, 1);
                                                                    if (v1_24) {
                                                                        v2_26 = v1_24;
                                                                    } else {
                                                                        int v2_25 = 1;
                                                                        while (v2_25 < 4) {
                                                                            if (!v0.a0(com.yunke.helper.script.XhsExtensionGuestScript.v, 0)) {
                                                                                com.yunke.rpa.api.By v3_17 = com.yunke.helper.script.Script.a.n();
                                                                                long v4_3 = new StringBuilder();
                                                                                v4_3.append("评论列表异常回首页重新进入搜索失败，第 ");
                                                                                v4_3.append(v2_25);
                                                                                v4_3.append("/3 次尝试");
                                                                                com.yunke.util.j.a(v3_17, v4_3.toString());
                                                                                if (v2_25 < 3) {
                                                                                    com.yunke.rpa.api.By.a.P0(2000);
                                                                                }
                                                                                v2_25++;
                                                                            } else {
                                                                                v2_26 = 1;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (v2_26 == 0) {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评论列表异常回首页重新进入 deeplink 重试 3 次失败，再次尝试点击搜索按钮兜底");
                                                                        v2_26 = v0.a0(com.yunke.helper.script.XhsExtensionGuestScript.v, 1);
                                                                    }
                                                                    if (v2_26 != 0) {
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                }
                                                            } else {
                                                                boolean v1_29 = v10_2.n();
                                                                int v2_30 = new StringBuilder();
                                                                v2_30.append("列表第");
                                                                v2_30.append(v7);
                                                                v2_30.append("个---isHtType----");
                                                                com.yunke.util.j.a(v1_29, v2_30.toString());
                                                                v0 = v0.h(v11_0);
                                                                v1_30 = 0;
                                                                v17_1 = 1;
                                                                v7++;
                                                                v2_17 = v17_1;
                                                                v3_12 = 0;
                                                            }
                                                        }
                                                        if (!v0.d0()) {
                                                            v17_1 = 1;
                                                            if (!v0.E()) {
                                                                if (v7 != (v6_1 - 1)) {
                                                                    v1_30 = v18;
                                                                } else {
                                                                    v0.K0();
                                                                    v4_0 = 1;
                                                                }
                                                            } else {
                                                                return 1;
                                                            }
                                                        } else {
                                                            return 1;
                                                        }
                                                    } else {
                                                        int v2_3 = v2_2.Q0();
                                                        if (v2_3 == 0) {
                                                        } else {
                                                            v18 = v1_30;
                                                            if (new kotlin.text.Regex("^ai总结\\d+篇笔记生成$").matches(v2_3) != 1) {
                                                            } else {
                                                                if (v7 != (v6_1 - 1)) {
                                                                    v17_1 = 1;
                                                                } else {
                                                                    v0.K0();
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    int v8_3 = com.yunke.helper.script.Script.a.n();
                                                    CharSequence v9_4 = new StringBuilder();
                                                    v9_4.append("列表第");
                                                    v9_4.append(v7);
                                                    v9_4.append("个---hasRV---true----");
                                                    com.yunke.util.j.a(v8_3, v9_4.toString());
                                                    if (v7 != (v6_1 - 1)) {
                                                        v18 = v1_30;
                                                        v17_1 = v2_17;
                                                    } else {
                                                        v0.K0();
                                                        v4_0 = v2_17;
                                                        v17_3 = v4_0;
                                                    }
                                                }
                                            } else {
                                                if (v7 != (v6_1 - 1)) {
                                                } else {
                                                    v0.K0();
                                                }
                                            }
                                        } else {
                                            if (v7 != (v6_1 - 1)) {
                                            } else {
                                                v0.K0();
                                            }
                                        }
                                    } else {
                                        return v3_12;
                                    }
                                }
                                v17_3 = v2_17;
                            } else {
                                return v3_12;
                            }
                        } else {
                            if (v0.D0()) {
                            } else {
                                return v3_12;
                            }
                        }
                    } else {
                        return v2_17;
                    }
                } else {
                    return v2_17;
                }
            } else {
                return v3_12;
            }
        }
        return v3_12;
    }

    private final boolean c1(com.yunke.repository.db.table.AppInstanceModel p8)
    {
        android.app.Application v3_0;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_7 = v0.R0("首页").m("TextView").P(1000);
        if (v1_7 == 0) {
            v3_0 = 0;
        } else {
            v3_0 = v1_7.u0();
        }
        if ((v3_0 == null) || ((!v3_0.isClickable()) || (!v3_0.isEnabled()))) {
            if (v1_7 == 0) {
                if (!this.p()) {
                    if (p8 == null) {
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                        this.U();
                    } else {
                        this.U();
                        android.app.Application v3_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.i(v3_1);
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p8.getIndex());
                        v0.P0(2000);
                    }
                    v0.P0(3000);
                } else {
                    return 0;
                }
            } else {
                com.yunke.rpa.uni.UiObject.s0(v1_7, 0, 0, 2, 0);
            }
        } else {
            com.yunke.rpa.uni.UiObject.u(v3_0, 0, 0, 2, 0);
        }
        return 1;
    }

    public static final synthetic java.util.List d()
    {
        return com.yunke.helper.script.XhsExtensionGuestScript.o;
    }

    private final boolean d0()
    {
        if (!com.yunke.helper.script.XhsExtensionGuestScript.j) {
            String v0_5 = com.yunke.helper.script.XhsExtensionGuestScript.y.size();
            String v2_0 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v2_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v2_0 = 0;
            }
            String v0_1;
            if (v0_5 < v2_0.getFollowMax()) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            if (com.yunke.helper.script.XhsExtensionGuestScript.y.size() >= (com.yunke.helper.script.XhsExtensionGuestScript.H + 9)) {
                com.yunke.helper.script.XhsExtensionGuestScript.H = com.yunke.helper.script.XhsExtensionGuestScript.y.size();
                if (this.i0()) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "有消息需要发送，暂时停止");
                    return 1;
                }
            }
            if (v0_1 != null) {
                String v1_2 = com.yunke.helper.script.Script.a.n();
                String v2_8 = com.yunke.helper.script.XhsExtensionGuestScript.y.size();
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("超过设定评论数");
                v3_3.append(v2_8);
                com.yunke.util.j.a(v1_2, v3_3.toString());
            }
            return v0_1;
        } else {
            return 1;
        }
    }

    static synthetic boolean d1(com.yunke.helper.script.XhsExtensionGuestScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.c1(p1);
    }

    public static final synthetic void e(String p0)
    {
        com.yunke.helper.script.XhsExtensionGuestScript.I = p0;
        return;
    }

    private final boolean e0(boolean p9)
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("- 到底了 -").P(1000);
        com.yunke.rpa.uni.UiObject v3_3 = v0_0.q("android.widget.FrameLayout").v("已到底").P(500);
        if (p9 == null) {
            com.yunke.rpa.uni.UiObject v9_3 = v0_0.q("TextView").r0("快来抢首评").P(500);
            if ((v2_2 == null) && ((v9_3 == null) && (v3_3 == null))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if ((v2_2 == null) && (v3_3 == null)) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private final void e1(com.yunke.repository.db.table.XHSAvatarModel p5)
    {
        if ((p5 != null) && (!android.text.TextUtils.isEmpty(p5.getTiktokId()))) {
            java.util.List v0_5 = com.yunke.helper.script.XhsExtensionGuestScript.b.iterator();
            while (v0_5.hasNext()) {
                com.yunke.repository.db.table.XHSAvatarModel v1_1 = v0_5.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.XHSAvatarModel) v1_1).getTiktokId(), p5.getTiktokId())) {
                }
                com.yunke.repository.db.table.XHSAvatarModel v1_2 = ((com.yunke.repository.db.table.XHSAvatarModel) v1_1);
                if (v1_2 != null) {
                    com.yunke.helper.script.XhsExtensionGuestScript.b.remove(v1_2);
                }
                com.yunke.helper.script.XhsExtensionGuestScript.b.add(p5);
            }
            v1_1 = 0;
        }
        return;
    }

    public static final synthetic void f(boolean p0)
    {
        com.yunke.helper.script.XhsExtensionGuestScript.J = p0;
        return;
    }

    private final boolean f0(String p2)
    {
        return com.yunke.helper.script.XhsExtensionGuestScript.w.contains(p2);
    }

    private final void g(String p2)
    {
        if (!com.yunke.helper.script.XhsExtensionGuestScript.w.contains(p2)) {
            com.yunke.helper.script.XhsExtensionGuestScript.w.add(p2);
            this.G0(p2);
        }
        return;
    }

    private final boolean g0(String p2)
    {
        return com.yunke.helper.script.XhsExtensionGuestScript.q.contains(p2);
    }

    private final void h(String p2)
    {
        if (!com.yunke.helper.script.XhsExtensionGuestScript.q.contains(p2)) {
            com.yunke.helper.script.XhsExtensionGuestScript.q.add(p2);
        }
        return;
    }

    private final boolean h0(String p2)
    {
        return com.yunke.helper.script.XhsExtensionGuestScript.x.contains(p2);
    }

    private final void i(String p2)
    {
        if (!com.yunke.helper.script.XhsExtensionGuestScript.x.contains(p2)) {
            com.yunke.helper.script.XhsExtensionGuestScript.x.add(p2);
        }
        return;
    }

    private final boolean i0()
    {
        if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(0) > 0) {
            int v0_5 = com.yunke.login.l0.C().userId;
            if (v0_5 == 0) {
                v0_5 = "";
            }
            java.util.List v2_1 = com.yunke.helper.script.TokerTiktokVideoScript.a.K();
            android.app.Application v4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "mContext");
            if (com.yunke.helper.autoTask.AiTaskAutoUtil.a.o0(v0_5, v2_1, v4) != null) {
                com.yunke.helper.script.XhsExtensionGuestScript.j = 1;
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void j(com.yunke.repository.db.table.XHSAvatarModel p1)
    {
        this.e1(p1);
        return;
    }

    private final boolean j0()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.Button").x("关注"), 0, 1, 0);
        com.yunke.rpa.uni.UiObject v7_2 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.Button").x("粉丝"), 0, 1, 0);
        if ((com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.Button").x("获赞与收藏"), 0, 1, 0) == null) || ((v7_2 == null) || (v2_0 == null))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean k0()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        com.yunke.rpa.uni.UiObject v1_1 = v0_0.q("TextView").n0("筛选").P(1500);
        if ((v0_0.q("androidx.viewpager.widget.ViewPager").P(1500) != null) && (v1_1 != null)) {
            return 1;
        } else {
            return 0;
        }
    }

    private final void l(com.yunke.repository.model.XHSExecuteVideoModel p7)
    {
        if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
            if (!android.text.TextUtils.isEmpty(p7.getAuthor())) {
                String v0_7 = com.yunke.rpa.api.By.a;
                if (v0_7.R0(p7.getAuthor()).w0(1).P(1000) != null) {
                    String v0_3 = com.yunke.helper.script.Script.a.n();
                    String v7_1 = p7.getAuthor();
                    StringBuilder v1_5 = new StringBuilder();
                    v1_5.append("在评论页面");
                    v1_5.append(v7_1);
                    com.yunke.util.j.a(v0_3, v1_5.toString());
                } else {
                    StringBuilder v1_7 = com.yunke.helper.script.Script.a.n();
                    String v7_3 = p7.getAuthor();
                    int v4_1 = new StringBuilder();
                    v4_1.append("不在评论页面");
                    v4_1.append(v7_3);
                    com.yunke.util.j.a(v1_7, v4_1.toString());
                    com.yunke.rpa.api.By.h(v0_7, 0, 0, 2, 0);
                    v0_7.P0(1000);
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "当前已在小红书首页，标记回首页重新执行");
            this.t0();
            return;
        }
    }

    private final boolean m()
    {
        if (!this.d0()) {
            if (!this.E()) {
                int v2_0 = 0;
                while (!this.p()) {
                    int v3_2;
                    int v3_1 = com.yunke.rpa.api.By.a;
                    v3_1.P0(1500);
                    int v5_2 = v3_1.q("android.widget.Button").v("分享").P(2000);
                    long v4_4 = v3_1.q("android.widget.Button").z("评论").P(2000);
                    if ((v5_2 != 0) || (v4_4 != 0)) {
                        v3_2 = 0;
                    } else {
                        if (!this.k0()) {
                            if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                                if (v2_0 < 5) {
                                    com.yunke.rpa.api.By.h(v3_1, 0, 0, 2, 0);
                                    v3_1.P0(1000);
                                    v2_0++;
                                    v3_2 = 1;
                                } else {
                                    String v0_3 = com.yunke.helper.script.Script.a.n();
                                    int v3_4 = new StringBuilder();
                                    v3_4.append("backLookImgItemPage 连续 ");
                                    v3_4.append(v2_0);
                                    v3_4.append(" 次未回到列表页，标记回首页重新执行");
                                    com.yunke.util.j.a(v0_3, v3_4.toString());
                                    this.t0();
                                    return 1;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "backLookImgItemPage 当前已在小红书首页，标记回首页重新执行");
                                this.t0();
                                return 1;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "backLookImgItemPage 已回到搜索列表页");
                            return 1;
                        }
                    }
                    if (v3_2 == 0) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean m0(int p5)
    {
        if ((System.currentTimeMillis() - com.yunke.helper.script.XhsExtensionGuestScript.r) <= ((long) (p5 * 60000))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean n()
    {
        if (!this.d0()) {
            if (!this.E()) {
                int v2_0 = 0;
                while (!this.p()) {
                    int v3_2;
                    int v3_1 = com.yunke.rpa.api.By.a;
                    v3_1.P0(1500);
                    if (this.F() != null) {
                        v3_2 = 0;
                    } else {
                        if (!this.k0()) {
                            if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                                if (v2_0 < 5) {
                                    com.yunke.rpa.api.By.h(v3_1, 0, 0, 2, 0);
                                    v3_1.P0(1000);
                                    v2_0++;
                                    v3_2 = 1;
                                } else {
                                    String v0_2 = com.yunke.helper.script.Script.a.n();
                                    int v3_4 = new StringBuilder();
                                    v3_4.append("backLookVideoItemPage 连续 ");
                                    v3_4.append(v2_0);
                                    v3_4.append(" 次未回到列表页，标记回首页重新执行");
                                    com.yunke.util.j.a(v0_2, v3_4.toString());
                                    this.t0();
                                    return 1;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "backLookVideoItemPage 当前已在小红书首页，标记回首页重新执行");
                                this.t0();
                                return 1;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "backLookVideoItemPage 已回到搜索列表页");
                            return 1;
                        }
                    }
                    if (v3_2 == 0) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean n0(String p12)
    {
        if (p12.length() != 0) {
            String v4 = "^\\d+分钟前.*";
            String v6 = "^\\d+天前.*";
            String v8 = "^昨天.*";
            java.util.Iterator v0_2 = kotlin.collections.CollectionsKt.listOf(new String[] {"^\\d{4}-\\d{2}-\\d{2}.*", "^前天.*"}));
            if ((v0_2 == null) || (!v0_2.isEmpty())) {
                java.util.Iterator v0_3 = v0_2.iterator();
                while (v0_3.hasNext()) {
                    if (new kotlin.text.Regex(((String) v0_3.next())).matches(p12)) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void o(String p2)
    {
        com.yunke.helper.script.XhsExtensionGuestScript.l = 1;
        if (p2 != null) {
            com.yunke.helper.script.XhsExtensionGuestScript.m = p2;
        }
        com.yunke.helper.script.Script.a.P(3);
        com.yunke.helper.task.data.z0.k(com.yunke.helper.script.XhsExtensionGuestScript.m);
        return;
    }

    private final boolean o0()
    {
        if (com.yunke.rpa.api.By.a.R0("请通过验证").P(1000) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean p()
    {
        if (!com.yunke.helper.script.XhsExtensionGuestScript.j) {
            if (!com.yunke.helper.script.XhsExtensionGuestScript.l) {
                if (!com.yunke.helper.script.XhsExtensionGuestScript.E) {
                    if (com.yunke.helper.script.XhsExtensionGuestScript.h) {
                        int v2_1 = (System.currentTimeMillis() / ((long) 60000));
                        if ((com.yunke.util.TaskAutoManager.a.n("key_auto_task_queue_wx")) || ((v2_1 - (com.yunke.helper.script.XhsExtensionGuestScript.i / ((long) 60000))) > 40)) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "自动任务到时间中断");
                            com.yunke.helper.script.XhsExtensionGuestScript.E = 1;
                            if (com.yunke.helper.script.XhsExtensionGuestScript.e.length() > 0) {
                                this.C0(com.yunke.helper.script.XhsExtensionGuestScript.e, 1);
                            }
                            com.yunke.helper.script.XhsExtensionGuestScript.D = (com.yunke.helper.script.XhsExtensionGuestScript.D + 1);
                            return 1;
                        }
                    }
                    int v2_5;
                    String v0_5 = com.yunke.helper.script.Script.a;
                    if ((!v0_5.h()) && (v0_5.o())) {
                        v2_5 = 0;
                    } else {
                        v2_5 = 1;
                    }
                    if (v2_5 != 0) {
                        String v3_0 = com.yunke.helper.script.XhsExtensionGuestScript.D;
                        if (v3_0 == null) {
                            com.yunke.helper.script.XhsExtensionGuestScript.D = (v3_0 + 1);
                            com.yunke.util.j.a(v0_5.n(), "任务主动中断");
                            if (com.yunke.helper.script.XhsExtensionGuestScript.e.length() > 0) {
                                this.C0(com.yunke.helper.script.XhsExtensionGuestScript.e, 1);
                            }
                        }
                    }
                    return v2_5;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean p0(int p23, com.yunke.repository.model.XHSExecuteVideoModel p24)
    {
        if (!this.p()) {
            com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("评论").P(2000);
            if (v2_1 != null) {
                String v8_5;
                String v8_4 = v2_1.F();
                String v10 = 0;
                if (v8_4 == null) {
                    v8_5 = 0;
                } else {
                    v8_5 = kotlin.text.StringsKt.substringAfter$default(v8_4, "评论 ", 0, 2, 0);
                    if (v8_5 == null) {
                    } else {
                        String v11_1 = v8_5.length();
                        com.yunke.rpa.uni.UiObject v12_0 = 0;
                        while (v12_0 < v11_1) {
                            if (Character.isDigit(v8_5.charAt(v12_0))) {
                                v12_0++;
                            } else {
                                v8_5 = v8_5.substring(0, v12_0);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "this as java.lang.String…ing(startIndex, endIndex)");
                                break;
                            }
                        }
                    }
                }
                String v11_3 = com.yunke.helper.script.Script.a;
                com.yunke.rpa.uni.UiObject v12_1 = v11_3.n();
                long v13_2 = v2_1.F();
                StringBuilder v14_1 = new StringBuilder();
                v14_1.append("imgDetails----");
                v14_1.append(v8_5);
                v14_1.append("----");
                v14_1.append(v13_2);
                com.yunke.util.j.a(v12_1, v14_1.toString());
                if ((v8_5 != null) && (!android.text.TextUtils.isEmpty(v8_5))) {
                    if ((v8_5.length() != 1) || (!kotlin.text.StringsKt.contains$default(v8_5, "0", 0, 2, 0))) {
                        if ((!v2_1.isClickable()) || (!v2_1.isEnabled())) {
                            com.yunke.rpa.uni.UiObject.s0(v2_1, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v2_1, 0, 0, 2, 0);
                        }
                        String v4_10;
                        com.yunke.rpa.api.By v2_4 = com.yunke.rpa.api.By.a;
                        String v8_11 = v2_4.q("android.widget.Button").z("作者,").P(3000);
                        com.yunke.rpa.uni.UiObject v12_7 = v2_4.q("android.widget.TextView").z("作者,").P(1000);
                        String v15_5 = v2_4.X("com.xingin.xhs:id/nickNameTV").P(1000);
                        if (v8_11 == null) {
                            if (v12_7 == null) {
                                if ((!android.text.TextUtils.isEmpty("")) || (v15_5 == null)) {
                                    String v4_2 = v2_4.q("android.widget.Button").v("分享").P(2000);
                                    if (v4_2 != null) {
                                        String v4_7 = com.yunke.rpa.uni.BySelector.G(v2_4.n(0, v4_2.l().top, v4_2.l().left, v4_2.l().bottom).m("TextView"), 0, 1, 0);
                                        if ((v4_7 != null) && (!v4_7.isEmpty())) {
                                            v4_10 = ((com.yunke.rpa.uni.UiObject) v4_7.get(0)).Q0();
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    v4_10 = v15_5.Q0();
                                    com.yunke.util.j.a(v11_3.n(), "id获取名称");
                                }
                            } else {
                                String v15_0 = v12_7.F();
                                if (v15_0 != null) {
                                    v10 = kotlin.text.StringsKt.replaceFirst$default(v15_0, "作者,", "", 0, 4, 0);
                                }
                                v4_10 = String.valueOf(v10);
                            }
                        } else {
                            String v16_1 = v8_11.F();
                            if (v16_1 != null) {
                                v10 = kotlin.text.StringsKt.replaceFirst$default(v16_1, "作者,", "", 0, 4, 0);
                            }
                            v4_10 = String.valueOf(v10);
                        }
                        boolean v5_7 = v11_3.n();
                        int v6_4 = new StringBuilder();
                        v6_4.append("imgDetails-name----");
                        v6_4.append(v4_10);
                        com.yunke.util.j.a(v5_7, v6_4.toString());
                        if (!android.text.TextUtils.isEmpty(v4_10)) {
                            p24.setAuthor(v4_10);
                            if (!com.yunke.helper.script.TokerProtectListManager.a.i(2, v4_10)) {
                                this.S().getVideos().add(p24);
                                if (!this.p()) {
                                    boolean v1_1 = this.q0(p23, p24);
                                    if (!this.p()) {
                                        if (!com.yunke.helper.script.XhsExtensionGuestScript.u) {
                                            this.m();
                                            v2_4.P0(1000);
                                        }
                                        return v1_1;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                boolean v1_2 = v11_3.n();
                                boolean v3_2 = new StringBuilder();
                                v3_2.append("发布人白名单命中，跳过笔记 name=");
                                v3_2.append(v4_10);
                                com.yunke.util.j.a(v1_2, v3_2.toString());
                                void v0_1 = this.E0("发布人白名单忽略");
                                if (!com.yunke.helper.script.XhsExtensionGuestScript.u) {
                                    v0_1.m();
                                    v2_4.P0(1000);
                                }
                                return 1;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        this.E0("没有评论");
                        return 1;
                    }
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

    private final boolean q()
    {
        if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
            return 0;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测到当前已在小红书首页（非搜索结果列表），需要重新进入搜索");
            return 1;
        }
    }

    private final boolean q0(int p38, com.yunke.repository.model.XHSExecuteVideoModel p39)
    {
        com.yunke.repository.model.XHSExecuteVideoModel v8_0 = p39;
        void v0_1 = this.P0();
        int v9 = v0_1.S().getVideos().indexOf(p39);
        java.util.ArrayList v10_13 = 0;
        if (v9 == -1) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "图片模型在列表中未找到，返回");
            return 0;
        }
        while (!v0_1.p()) {
            if (!v0_1.o0()) {
                if (!this.m0(p38)) {
                    int v13_2 = "超过设定评论碰撞数";
                    if (!v0_1.d0()) {
                        if (!v0_1.E()) {
                            v0_1 = v0_1.l(v8_0);
                            if (!com.yunke.helper.script.XhsExtensionGuestScript.u) {
                                int v1_10 = com.yunke.rpa.api.By.a;
                                v1_10.P0(500);
                                String v2_23 = v1_10.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
                                if (v2_23 != null) {
                                    if (!v2_23.isEmpty()) {
                                        String v2_53;
                                        StringBuilder v11_7 = 0;
                                        if (v1_10.X("com.xingin.xhs:id/nickNameTV").w0(1).P(1000) != null) {
                                            String v2_54 = ((com.yunke.rpa.uni.UiObject) v2_23.get((v2_23.size() - 1)));
                                            if (v2_54 != null) {
                                                String v6_33;
                                                String v3_22 = v2_54.p();
                                                int v1_48 = com.yunke.rpa.uni.BySelector.G(v1_10.n(v2_54.l().left, v2_54.l().top, v2_54.l().right, v2_54.l().bottom).m("android.widget.TextView").w0(1), v10_13, 1, 0);
                                                int v4_22 = com.yunke.helper.script.Script.a;
                                                StringBuilder v5_8 = v4_22.n();
                                                if (v1_48 == 0) {
                                                    v6_33 = 0;
                                                } else {
                                                    v6_33 = Integer.valueOf(v1_48.size());
                                                }
                                                int v15_4 = new StringBuilder();
                                                int v19_0 = 1;
                                                v15_4.append("commentFrameArrayNode ");
                                                v15_4.append(v6_33);
                                                v15_4.append(" ----");
                                                v15_4.append(v3_22);
                                                v15_4.append("---");
                                                com.yunke.util.j.a(v5_8, v15_4.toString());
                                                if ((v1_48 != 0) && (!v1_48.isEmpty())) {
                                                    int v4_0 = v1_48.size();
                                                    String v6_2 = v10_13;
                                                    int v15_0 = v6_2;
                                                    int v20_0 = v15_0;
                                                    while(true) {
                                                        StringBuilder v5_1 = "评论列表";
                                                        if (v6_2 >= v4_0) {
                                                            break;
                                                        }
                                                        if (!v0_1.p()) {
                                                            int v22_5 = ((com.yunke.rpa.uni.UiObject) v1_48.get(v6_2)).Q0();
                                                            if (v22_5 == 0) {
                                                                v22_5 = "";
                                                            }
                                                            int v23_2 = v1_48;
                                                            int v1_45 = v22_5;
                                                            int v22_6 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                            if (v22_6 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                v22_6 = v11_7;
                                                            }
                                                            int v22_7 = v22_6.getKeywords();
                                                            int v7_28 = new java.util.ArrayList();
                                                            int v22_8 = v22_7.iterator();
                                                            while (v22_8.hasNext()) {
                                                                int v27_2;
                                                                int v26_2;
                                                                java.util.ArrayList v10_14 = v22_8.next();
                                                                StringBuilder v11_9 = ((String) v10_14);
                                                                if (v11_9.length() <= 0) {
                                                                    v26_2 = v4_0;
                                                                    v27_2 = v13_2;
                                                                } else {
                                                                    v26_2 = v4_0;
                                                                    v27_2 = v13_2;
                                                                    if (kotlin.text.StringsKt.contains$default(v1_45, v11_9, 0, 2, 0)) {
                                                                        v7_28.add(v10_14);
                                                                    }
                                                                }
                                                                v4_0 = v26_2;
                                                                v13_2 = v27_2;
                                                                StringBuilder v11 = 0;
                                                            }
                                                            int v26_0 = v4_0;
                                                            int v27_1 = v13_2;
                                                            if (v7_28.isEmpty()) {
                                                                v0_1 = v0_1.g(v1_45);
                                                            } else {
                                                                int v4_19 = com.yunke.helper.script.Script.a.n();
                                                                int v7_29 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                if (v7_29 == 0) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                    v7_29 = 0;
                                                                }
                                                                int v7_30 = v7_29.getKeywords();
                                                                com.yunke.repository.model.XHSExecuteVideoModel v8_4 = new StringBuilder();
                                                                v8_4.append("评论列表");
                                                                v8_4.append(v6_2);
                                                                v8_4.append("---");
                                                                v8_4.append(v1_45);
                                                                v8_4.append("-------");
                                                                v8_4.append(v7_30);
                                                                com.yunke.util.j.a(v4_19, v8_4.toString());
                                                                v15_0 = v6_2;
                                                                v20_0 = 1;
                                                            }
                                                            v6_2++;
                                                            v1_48 = v23_2;
                                                            v4_0 = v26_0;
                                                            v13_2 = v27_1;
                                                            v10_13 = 0;
                                                            v11_7 = 0;
                                                        } else {
                                                            return v10_13;
                                                        }
                                                    }
                                                    int v27_0 = v13_2;
                                                    if (v20_0 != 0) {
                                                        if (v3_22 <= v15_0) {
                                                            v15_0 = 0;
                                                        }
                                                        while (v15_0 < v3_22) {
                                                            if (!v0_1.p()) {
                                                                int v1_31;
                                                                StringBuilder v11_4;
                                                                int v17;
                                                                int v22_0;
                                                                int v1_2 = v2_54.o(v15_0);
                                                                if ((v1_2 == 0) || (!v1_2.isVisibleToUser())) {
                                                                    v17 = v2_54;
                                                                    v22_0 = v3_22;
                                                                    v11_4 = v5_1;
                                                                    if (!v0_1.p()) {
                                                                        v2_53 = 0;
                                                                        com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, 1, 0);
                                                                        if (!v0_1.d0()) {
                                                                            v1_31 = v27_0;
                                                                            if (!v0_1.E()) {
                                                                                if (!v0_1.e0(0)) {
                                                                                    if (v15_0 == (v22_0 - 1)) {
                                                                                        v0_1.K0();
                                                                                        v8_0 = p39;
                                                                                        v10_13 = v2_53;
                                                                                    }
                                                                                } else {
                                                                                    v0_1.E0("评论到底了");
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                return 1;
                                                                            }
                                                                        } else {
                                                                            v0_1.E0(v27_0);
                                                                            return 1;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    String v6_11;
                                                                    int v4_2 = com.yunke.rpa.api.By.a;
                                                                    if ((v1_2.N(v4_2.q("android.widget.TextView").r0("展开").p0("条回复")) != null) || (v1_2.N(v4_2.q("android.view.ViewGroup").v("图片")) != null)) {
                                                                        v6_11 = 0;
                                                                    } else {
                                                                        if ((v15_0 != 0) || (v1_2.N(v4_2.q("android.widget.TextView").p0("条评论")) == null)) {
                                                                            String v6_15 = 0;
                                                                        } else {
                                                                            v6_15 = v19_0;
                                                                        }
                                                                        v6_11 = (v6_15 ^ 1);
                                                                    }
                                                                    int v7_4 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                    if (v7_4 == 0) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                        v7_4 = 0;
                                                                    }
                                                                    int v7_10;
                                                                    java.util.ArrayList v10_0 = v19_0;
                                                                    if ((v7_4.getSkipAuthorSwitch() != v10_0) || ((v6_11 == null) || (v1_2.N(v4_2.q("android.widget.TextView").p0("作者").w0(v10_0)) == null))) {
                                                                        v7_10 = 0;
                                                                    } else {
                                                                        v4_2.P0(500);
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "是作者内容");
                                                                        v7_10 = 1;
                                                                    }
                                                                    int v13_1 = com.yunke.helper.script.Script.a;
                                                                    java.util.ArrayList v10_2 = v13_1.n();
                                                                    StringBuilder v11_3 = new StringBuilder();
                                                                    v17 = v2_54;
                                                                    v11_3.append("isSkip====");
                                                                    v11_3.append(v7_10);
                                                                    v11_3.append("---");
                                                                    v11_3.append(v6_11);
                                                                    com.yunke.util.j.a(v10_2, v11_3.toString());
                                                                    if ((v7_10 != 0) || (v6_11 == null)) {
                                                                    } else {
                                                                        int v4_4;
                                                                        String v2_5 = v1_2.N(v4_2.q("android.widget.TextView").p0("回复").w0(1));
                                                                        if (v2_5 == null) {
                                                                            v4_4 = 0;
                                                                        } else {
                                                                            v4_4 = v2_5.Q0();
                                                                        }
                                                                        if (!android.text.TextUtils.isEmpty(v4_4)) {
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
                                                                            v4_4 = v0_1.y0(v4_4, v2_5, v1_2);
                                                                        }
                                                                        String v6_17 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                        if (v6_17 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                            v6_17 = 0;
                                                                        }
                                                                        String v6_19;
                                                                        if (v6_17.getCommentDay() != -1) {
                                                                            v6_19 = 0;
                                                                        } else {
                                                                            v6_19 = 1;
                                                                        }
                                                                        if ((android.text.TextUtils.isEmpty(v4_4)) || ((v2_5 == null) || (v4_4 == 0))) {
                                                                            String v18_0 = v1_2;
                                                                            int v20_1 = v2_5;
                                                                            v22_0 = v3_22;
                                                                            int v1_13 = 0;
                                                                        } else {
                                                                            int v7_14 = v0_1.R(v4_4);
                                                                            if ((v7_14.length() > 0) && (v6_19 == null)) {
                                                                                String v6_20 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                                if (v6_20 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                    v6_20 = 0;
                                                                                }
                                                                                v6_19 = v0_1.r(v6_20.getCommentDay(), com.yunke.common.util.DateUtils.a.b(v7_14));
                                                                            }
                                                                            int v23_0;
                                                                            int v7_16 = v13_1.n();
                                                                            java.util.ArrayList v10_7 = new StringBuilder();
                                                                            v10_7.append("replyView==");
                                                                            v10_7.append(v6_19);
                                                                            v10_7.append("=");
                                                                            com.yunke.util.j.a(v7_16, v10_7.toString());
                                                                            if (v6_19 == null) {
                                                                                v18_0 = v1_2;
                                                                                v20_1 = v2_5;
                                                                                v22_0 = v3_22;
                                                                                v23_0 = v6_19;
                                                                            } else {
                                                                                int v7_17 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                                if (v7_17 == 0) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                    v7_17 = 0;
                                                                                }
                                                                                int v7_18 = v7_17.getKeywords();
                                                                                java.util.ArrayList v10_10 = new java.util.ArrayList();
                                                                                int v7_19 = v7_18.iterator();
                                                                                while (v7_19.hasNext()) {
                                                                                    int v23_1;
                                                                                    int v22_1;
                                                                                    int v20_3;
                                                                                    int v13_9 = v7_19.next();
                                                                                    String v18_1 = v1_2;
                                                                                    int v1_39 = ((String) v13_9);
                                                                                    if (v1_39.length() <= 0) {
                                                                                        v20_3 = v2_5;
                                                                                        v22_1 = v3_22;
                                                                                        v23_1 = v6_19;
                                                                                    } else {
                                                                                        v20_3 = v2_5;
                                                                                        v22_1 = v3_22;
                                                                                        v23_1 = v6_19;
                                                                                        if (kotlin.text.StringsKt.contains$default(v4_4, v1_39, 0, 2, 0)) {
                                                                                            v10_10.add(v13_9);
                                                                                        }
                                                                                    }
                                                                                    v1_2 = v18_1;
                                                                                    v2_5 = v20_3;
                                                                                    v3_22 = v22_1;
                                                                                    v6_19 = v23_1;
                                                                                }
                                                                                v18_0 = v1_2;
                                                                                v20_1 = v2_5;
                                                                                v22_0 = v3_22;
                                                                                v23_0 = v6_19;
                                                                                int v1_9 = com.yunke.helper.script.Script.a.n();
                                                                                String v2_6 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                                if (v2_6 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                    v2_6 = 0;
                                                                                }
                                                                                String v2_7 = v2_6.getKeywords();
                                                                                String v3_1 = new StringBuilder();
                                                                                v3_1.append("comment==");
                                                                                v3_1.append(v4_4);
                                                                                v3_1.append("==keywords=");
                                                                                v3_1.append(v2_7);
                                                                                com.yunke.util.j.a(v1_9, v3_1.toString());
                                                                                if (!v10_10.isEmpty()) {
                                                                                    int v1_12 = kotlin.collections.CollectionsKt.joinToString$default(v10_10, ",", 0, 0, 0, 0, 0, 62, 0);
                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_4, com.yunke.helper.script.XhsExtensionGuestScript.A)) {
                                                                                        com.yunke.helper.script.XhsExtensionGuestScript.A = v4_4;
                                                                                        String v2_13 = new StringBuilder();
                                                                                        v2_13.append("匹配到筛选词 ");
                                                                                        v2_13.append(v1_12);
                                                                                        v0_1 = v0_1.E0(v2_13.toString());
                                                                                        v6_19 = v23_0;
                                                                                        v1_13 = 1;
                                                                                        String v3_3;
                                                                                        java.util.ArrayList v10_11 = com.yunke.helper.script.Script.a;
                                                                                        String v2_14 = v10_11.n();
                                                                                        if (v20_1 == 0) {
                                                                                            v3_3 = 0;
                                                                                        } else {
                                                                                            v3_3 = v20_1.Q0();
                                                                                        }
                                                                                        int v7_21 = new StringBuilder();
                                                                                        v7_21.append("replyView==");
                                                                                        v7_21.append(v6_19);
                                                                                        v7_21.append("==");
                                                                                        v7_21.append(v3_3);
                                                                                        v7_21.append("---");
                                                                                        v7_21.append(v1_13);
                                                                                        com.yunke.util.j.a(v2_14, v7_21.toString());
                                                                                        if ((v20_1 == 0) || ((v1_13 == 0) || ((v6_19 == null) || ((v4_4 == 0) || (android.text.TextUtils.isEmpty(v4_4)))))) {
                                                                                            v11_4 = v5_1;
                                                                                            v0_1 = v0_1.P0();
                                                                                        } else {
                                                                                            int v1_20 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(v20_1.l().left, v18_0.l().top, v20_1.l().right, v20_1.l().top).m("TextView"), 0, 1, 0);
                                                                                            if ((!v0_1.f0(v4_4)) && ((v1_20 != 0) && (!v1_20.isEmpty()))) {
                                                                                                String v2_24 = v10_11.n();
                                                                                                String v3_10 = new StringBuilder();
                                                                                                v3_10.append(v5_1);
                                                                                                v3_10.append(v15_0);
                                                                                                v3_10.append("---");
                                                                                                v3_10.append(v4_4);
                                                                                                v3_10.append("-----");
                                                                                                com.yunke.util.j.a(v2_24, v3_10.toString());
                                                                                                v0_1 = v0_1.g(v4_4);
                                                                                                int v1_22 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v1_20));
                                                                                                if (v1_22 != 0) {
                                                                                                    int v4_5;
                                                                                                    void v0_2;
                                                                                                    String v3_12 = v1_22.Q0();
                                                                                                    if (v0_1.h0(v3_12)) {
                                                                                                        v11_4 = v5_1;
                                                                                                        v0_2 = v0_1.E0("匹配过了，匹配下一个");
                                                                                                        v4_5 = 0;
                                                                                                    } else {
                                                                                                        if ((!v1_22.isClickable()) || (!v1_22.isEnabled())) {
                                                                                                            com.yunke.rpa.uni.UiObject.s0(v1_22, 0, 0, 2, 0);
                                                                                                            int v1_24 = v10_11.n();
                                                                                                            String v2_30 = new StringBuilder();
                                                                                                            v2_30.append(v5_1);
                                                                                                            v2_30.append(v15_0);
                                                                                                            v2_30.append("---imageView oldClicks");
                                                                                                            com.yunke.util.j.a(v1_24, v2_30.toString());
                                                                                                        } else {
                                                                                                            com.yunke.rpa.uni.UiObject.u(v1_22, 0, 0, 2, 0);
                                                                                                            int v1_25 = v10_11.n();
                                                                                                            String v2_34 = new StringBuilder();
                                                                                                            v2_34.append(v5_1);
                                                                                                            v2_34.append(v15_0);
                                                                                                            v2_34.append("---imageView click");
                                                                                                            com.yunke.util.j.a(v1_25, v2_34.toString());
                                                                                                        }
                                                                                                        v11_4 = v5_1;
                                                                                                        int v1_28 = com.yunke.helper.script.XhsExtensionGuestScript.Z(v0_1, v20_1, v4_4, v3_12, p39.getTitle(), 0, 16, 0);
                                                                                                        if (!v0_1.p()) {
                                                                                                            int v1_29;
                                                                                                            if (v1_28 == 0) {
                                                                                                                v1_29 = 0;
                                                                                                            } else {
                                                                                                                String v2_38 = v10_11.n();
                                                                                                                int v4_9 = com.yunke.util.GsonUtils.a.d(v1_28);
                                                                                                                StringBuilder v5_4 = new StringBuilder();
                                                                                                                v5_4.append("实体json----");
                                                                                                                v5_4.append(v4_9);
                                                                                                                com.yunke.util.j.a(v2_38, v5_4.toString());
                                                                                                                if (v1_28.getCustomerType() == 0) {
                                                                                                                    ((com.yunke.repository.model.XHSExecuteVideoModel) v0_1.S().getVideos().get(v9)).getCustomers().add(v1_28);
                                                                                                                    v0_1 = v0_1.B0(((com.yunke.repository.model.XHSExecuteVideoModel) v0_1.S().getVideos().get(v9)), v1_28);
                                                                                                                }
                                                                                                                v1_29 = 1;
                                                                                                            }
                                                                                                            v0_2 = v0_1.E0("返回评论列表");
                                                                                                            com.yunke.helper.script.XhsExtensionGuestScript.B = 0;
                                                                                                            v4_5 = v1_29;
                                                                                                        } else {
                                                                                                            return 0;
                                                                                                        }
                                                                                                    }
                                                                                                    v0_1 = v0_2.i(v3_12);
                                                                                                    if (v4_5 == 0) {
                                                                                                    } else {
                                                                                                        v0_1 = v0_1.L0();
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    com.yunke.util.j.c(v10_11.n(), "allView 数组为空，无法获取 nameView");
                                                                                                    v11_4 = v5_1;
                                                                                                    v1_31 = v27_0;
                                                                                                    int v13 = 0;
                                                                                                }
                                                                                            } else {
                                                                                                String v2_51 = v4_4;
                                                                                                v11_4 = v5_1;
                                                                                                int v1_32 = v10_11.n();
                                                                                                String v3_16 = new StringBuilder();
                                                                                                v3_16.append(v11_4);
                                                                                                v3_16.append(v15_0);
                                                                                                v3_16.append("-------包含");
                                                                                                v3_16.append(v2_51);
                                                                                                com.yunke.util.j.a(v1_32, v3_16.toString());
                                                                                            }
                                                                                        }
                                                                                        v15_0++;
                                                                                        v27_0 = v1_31;
                                                                                        v5_1 = v11_4;
                                                                                        v2_54 = v17;
                                                                                        v3_22 = v22_0;
                                                                                        v19_0 = 1;
                                                                                    }
                                                                                }
                                                                            }
                                                                            v6_19 = v23_0;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        }
                                                    } else {
                                                        if (!v0_1.e0(0)) {
                                                            int v1_42 = com.yunke.rpa.uni.UiObject.E0(v2_54, 0, 0, 2, 0);
                                                            com.yunke.rpa.api.By.a.P0(1000);
                                                            if (v1_42 != 0) {
                                                                v0_1 = v0_1.P0();
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评论列表无法滚动且未到底，回首页重新执行");
                                                                v0_1.t0();
                                                                return 1;
                                                            }
                                                        } else {
                                                            v0_1.E0("评论到底了");
                                                            return 0;
                                                        }
                                                    }
                                                    v2_53 = 0;
                                                } else {
                                                    com.yunke.util.j.a(v4_22.n(), "评论列表为空，回首页重新执行");
                                                    v0_1.t0();
                                                    return 1;
                                                }
                                            } else {
                                                return v10_13;
                                            }
                                        } else {
                                            String v2_61 = com.yunke.helper.script.Script.a;
                                            com.yunke.util.j.a(v2_61.n(), "未找到可见的 nickNameTV，疑似回复弹窗未关闭，尝试 back 关闭");
                                            com.yunke.rpa.api.By.h(v1_10, v10_13, v10_13, 2, 0);
                                            v1_10.P0(1500);
                                            if (v1_10.X("com.xingin.xhs:id/nickNameTV").w0(1).P(1000) != null) {
                                                com.yunke.util.j.a(v2_61.n(), "back 后已找到 nickNameTV，重新获取列表");
                                                v2_53 = v10_13;
                                            } else {
                                                com.yunke.util.j.a(v2_61.n(), "back 后仍未找到 nickNameTV，回首页重新执行");
                                                v0_1.t0();
                                                return 1;
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "rvAll 数组为空，无法获取 RecyclerView，回到首页重新进入");
                                        v0_1.t0();
                                        return 1;
                                    }
                                } else {
                                    return v10_13;
                                }
                            } else {
                                return 1;
                            }
                        } else {
                            return 1;
                        }
                    } else {
                        v0_1.E0("超过设定评论碰撞数");
                        return 1;
                    }
                } else {
                    v0_1.E0("时间够了，进入下一个内容");
                    return 1;
                }
            } else {
                return v10_13;
            }
        }
        return v10_13;
    }

    private final boolean r(int p8, String p9)
    {
        int v1 = 0;
        if (!android.text.TextUtils.isEmpty(p9)) {
            com.yunke.rpa.api.By.a.P0(1000);
            long v2_0 = com.blankj.utilcode.util.p1.Y(com.blankj.utilcode.util.p1.M(), p9, 86400000);
            if (p8 != -1) {
                if (p8 <= 5) {
                    if (((p8 == null) && (v2_0 < 8)) || (((p8 == 1) && (v2_0 < 16)) || (((p8 == 2) && (v2_0 < 31)) || ((p8 == 3) && (v2_0 < 91))))) {
                        v1 = 1;
                    }
                } else {
                    if (v2_0 < ((long) p8)) {
                    }
                }
            }
            long v0_12 = com.yunke.helper.script.Script.a.n();
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("时间判断=");
            v4_2.append(p9);
            v4_2.append("  diff=");
            v4_2.append(v2_0);
            v4_2.append("--type=");
            v4_2.append(p8);
            v4_2.append("--checkTime=");
            v4_2.append(v1);
            com.yunke.util.j.a(v0_12, v4_2.toString());
            return v1;
        } else {
            return 0;
        }
    }

    private final boolean r0(int p35, com.yunke.repository.model.XHSExecuteVideoModel p36)
    {
        void v0_1 = this.P0();
        int v7 = v0_1.S().getVideos().indexOf(p36);
        int v8_0 = 0;
        if (v7 == -1) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "视频模型在列表中未找到，返回");
            return 0;
        }
        while (!v0_1.p()) {
            if (!v0_1.o0()) {
                int v11_4 = 0;
                if (!this.m0(p35)) {
                    if (!v0_1.d0()) {
                        if (!v0_1.E()) {
                            int v1_17 = com.yunke.rpa.api.By.a;
                            v1_17.P0(1000);
                            com.yunke.rpa.uni.UiObject v14 = v1_17.q("androidx.recyclerview.widget.RecyclerView").P(1000);
                            if (v14 != null) {
                                String v4_37;
                                v1_17.P0(500);
                                int v15 = v14.p();
                                int v9_9 = "android.widget.TextView";
                                int v1_43 = com.yunke.rpa.uni.BySelector.G(v1_17.n(v14.l().left, v14.l().top, v14.l().right, v14.l().bottom).m("android.widget.TextView").w0(1), v8_0, 1, 0);
                                String v2_49 = com.yunke.helper.script.Script.a;
                                String v3_27 = v2_49.n();
                                if (v1_43 == 0) {
                                    v4_37 = 0;
                                } else {
                                    v4_37 = Integer.valueOf(v1_43.size());
                                }
                                StringBuilder v5_33 = new StringBuilder();
                                int v21_0 = 1;
                                v5_33.append("commentFrameArrayNode ");
                                v5_33.append(v4_37);
                                v5_33.append(" ");
                                com.yunke.util.j.a(v3_27, v5_33.toString());
                                if ((v1_43 != 0) && (!v1_43.isEmpty())) {
                                    String v2_45 = v1_43.size();
                                    String v3_25 = v8_0;
                                    String v4_36 = v3_25;
                                    while (v4_36 < v2_45) {
                                        if (!v0_1.p()) {
                                            StringBuilder v5_31 = ((com.yunke.rpa.uni.UiObject) v1_43.get(v4_36)).Q0();
                                            if (v5_31 == null) {
                                                v5_31 = "";
                                            }
                                            int v22_3 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                            if (v22_3 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v22_3 = v11_4;
                                            }
                                            java.util.Iterator v12_1 = v22_3.getKeywords();
                                            int v8_2 = new java.util.ArrayList();
                                            java.util.Iterator v12_2 = v12_1.iterator();
                                            while (v12_2.hasNext()) {
                                                String v25_2;
                                                int v24_4;
                                                int v26_2;
                                                int v10_2 = v12_2.next();
                                                int v11_9 = ((String) v10_2);
                                                if (v11_9.length() <= 0) {
                                                    v24_4 = v1_43;
                                                    v25_2 = v2_45;
                                                    v26_2 = v3_25;
                                                } else {
                                                    v24_4 = v1_43;
                                                    v25_2 = v2_45;
                                                    v26_2 = v3_25;
                                                    if (kotlin.text.StringsKt.contains$default(v5_31, v11_9, 0, 2, 0)) {
                                                        v8_2.add(v10_2);
                                                    }
                                                }
                                                v1_43 = v24_4;
                                                v2_45 = v25_2;
                                                v3_25 = v26_2;
                                                int v11 = 0;
                                            }
                                            int v24_2 = v1_43;
                                            String v25_1 = v2_45;
                                            int v26_1 = v3_25;
                                            if (v8_2.isEmpty()) {
                                                v0_1 = v0_1.g(v5_31);
                                                v3_25 = v26_1;
                                            } else {
                                                v3_25 = 1;
                                            }
                                            v4_36++;
                                            v1_43 = v24_2;
                                            v2_45 = v25_1;
                                            v8_0 = 0;
                                            v11_4 = 0;
                                        } else {
                                            return v8_0;
                                        }
                                    }
                                    int v1_34;
                                    if (v3_25 != null) {
                                        int v10_1 = 0;
                                        while (v10_1 < v15) {
                                            if (!v0_1.p()) {
                                                int v33_0;
                                                int v1_1 = v14.o(v10_1);
                                                if ((v1_1 == 0) || (!v1_1.isVisibleToUser())) {
                                                    v33_0 = v9_9;
                                                    if (!v0_1.p()) {
                                                        v1_34 = 0;
                                                        String v2_37 = com.yunke.rpa.api.By.a;
                                                        com.yunke.rpa.api.By.Q0(v2_37, 0, 1, 0);
                                                        if (!v0_1.d0()) {
                                                            if (!v0_1.E()) {
                                                                if (!v0_1.e0(1)) {
                                                                    if (v10_1 == (v15 - 1)) {
                                                                        v0_1.K0();
                                                                        v8_0 = v1_34;
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.api.By.h(v2_37, 0, 0, 2, 0);
                                                                    v0_1.E0("评论到底了");
                                                                    return 0;
                                                                }
                                                            } else {
                                                                com.yunke.rpa.api.By.h(v2_37, 0, 0, 2, 0);
                                                                return 1;
                                                            }
                                                        } else {
                                                            com.yunke.rpa.api.By.h(v2_37, 0, 0, 2, 0);
                                                            v0_1.E0("超过设定评论碰撞数");
                                                            return 1;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    String v3_8;
                                                    String v2_1 = com.yunke.rpa.api.By.a;
                                                    if ((v1_1.N(v2_1.q(v9_9).r0("展开").p0("条回复")) != null) || (v1_1.N(v2_1.q("android.view.ViewGroup").v("图片")) != null)) {
                                                        v3_8 = 0;
                                                    } else {
                                                        if ((v10_1 != 0) || (v1_1.N(v2_1.q(v9_9).p0("条评论")) == null)) {
                                                            String v3_12 = 0;
                                                        } else {
                                                            v3_12 = v21_0;
                                                        }
                                                        v3_8 = (v3_12 ^ 1);
                                                    }
                                                    String v4_4 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                    if (v4_4 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                        v4_4 = 0;
                                                    }
                                                    if ((v4_4.getSkipAuthorSwitch() != v21_0) || ((v3_8 == null) || (v1_1.N(v2_1.q(v9_9).p0("作者")) == null))) {
                                                        if (v3_8 != null) {
                                                            String v3_15;
                                                            String v2_5 = v1_1.N(v2_1.q(v9_9).p0("回复").w0(1));
                                                            if (v2_5 == null) {
                                                                v3_15 = 0;
                                                            } else {
                                                                v3_15 = v2_5.Q0();
                                                            }
                                                            if (!android.text.TextUtils.isEmpty(v3_15)) {
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_15);
                                                                v3_15 = v0_1.y0(v3_15, v2_5, v1_1);
                                                            }
                                                            int v11_1 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                            if (v11_1 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                v11_1 = 0;
                                                            }
                                                            int v11_3;
                                                            if (v11_1.getCommentDay() != -1) {
                                                                v11_3 = 0;
                                                            } else {
                                                                v11_3 = 1;
                                                            }
                                                            if ((v2_5 == null) || ((v3_15 == null) || (android.text.TextUtils.isEmpty(v3_15)))) {
                                                                String v19_0 = v1_1;
                                                                int v20_0 = v2_5;
                                                                v33_0 = v9_9;
                                                                int v1_8 = 0;
                                                            } else {
                                                                String v4_10 = v0_1.R(v3_15);
                                                                if ((v4_10.length() > 0) && (v11_3 == 0)) {
                                                                    StringBuilder v5_3 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                    if (v5_3 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                        v5_3 = 0;
                                                                    }
                                                                    v11_3 = v0_1.r(v5_3.getCommentDay(), com.yunke.common.util.DateUtils.a.b(v4_10));
                                                                }
                                                                if (v11_3 == 0) {
                                                                } else {
                                                                    String v4_12 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                                                                    if (v4_12 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                        v4_12 = 0;
                                                                    }
                                                                    String v4_13 = v4_12.getKeywords();
                                                                    StringBuilder v5_6 = new java.util.ArrayList();
                                                                    String v4_14 = v4_13.iterator();
                                                                    while (v4_14.hasNext()) {
                                                                        int v24_1;
                                                                        int v20_2;
                                                                        int v33_1;
                                                                        String v6_5 = v4_14.next();
                                                                        String v19_1 = v1_1;
                                                                        int v1_31 = ((String) v6_5);
                                                                        if (v1_31.length() <= 0) {
                                                                            v20_2 = v2_5;
                                                                            v24_1 = v4_14;
                                                                            v33_1 = v9_9;
                                                                        } else {
                                                                            v20_2 = v2_5;
                                                                            v24_1 = v4_14;
                                                                            v33_1 = v9_9;
                                                                            if (kotlin.text.StringsKt.contains$default(v3_15, v1_31, 0, 2, 0)) {
                                                                                v5_6.add(v6_5);
                                                                            }
                                                                        }
                                                                        v1_1 = v19_1;
                                                                        v2_5 = v20_2;
                                                                        v4_14 = v24_1;
                                                                        v9_9 = v33_1;
                                                                    }
                                                                    v19_0 = v1_1;
                                                                    v20_0 = v2_5;
                                                                    v33_0 = v9_9;
                                                                    if (v5_6.isEmpty()) {
                                                                    } else {
                                                                        int v1_7 = kotlin.collections.CollectionsKt.joinToString$default(v5_6, ",", 0, 0, 0, 0, 0, 62, 0);
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_15, com.yunke.helper.script.XhsExtensionGuestScript.A)) {
                                                                        } else {
                                                                            com.yunke.helper.script.XhsExtensionGuestScript.A = v3_15;
                                                                            String v2_9 = new StringBuilder();
                                                                            v2_9.append("匹配到筛选词 ");
                                                                            v2_9.append(v1_7);
                                                                            v0_1 = v0_1.E0(v2_9.toString());
                                                                            v1_8 = 1;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if ((v20_0 == 0) || ((v1_8 == 0) || ((v11_3 == 0) || ((v3_15 == null) || (android.text.TextUtils.isEmpty(v3_15)))))) {
                                                                v0_1 = v0_1.P0();
                                                            } else {
                                                                int v1_15 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(v20_0.l().left, v19_0.l().top, v20_0.l().right, v20_0.l().top).m("TextView"), 0, 1, 0);
                                                                if ((!v0_1.f0(v3_15)) && ((v1_15 != 0) && (!v1_15.isEmpty()))) {
                                                                    v0_1 = v0_1.g(v20_0.Q0());
                                                                    String v6_3 = com.yunke.helper.script.Script.a;
                                                                    String v2_17 = v6_3.n();
                                                                    StringBuilder v5_11 = new StringBuilder();
                                                                    v5_11.append("评论列表");
                                                                    v5_11.append(v10_1);
                                                                    v5_11.append("---");
                                                                    v5_11.append(v3_15);
                                                                    v5_11.append("-----");
                                                                    com.yunke.util.j.a(v2_17, v5_11.toString());
                                                                    int v1_19 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v1_15));
                                                                    if (v1_19 != 0) {
                                                                        void v0_2;
                                                                        int v1_21;
                                                                        String v2_19 = v3_15;
                                                                        String v3_16 = v1_19.Q0();
                                                                        if (v0_1.h0(v3_16)) {
                                                                            v0_2 = v0_1.E0("匹配过了，匹配下一个");
                                                                            v1_21 = 0;
                                                                        } else {
                                                                            if ((!v1_19.isClickable()) || (!v1_19.isEnabled())) {
                                                                                com.yunke.rpa.uni.UiObject.s0(v1_19, 0, 0, 2, 0);
                                                                                int v1_22 = v6_3.n();
                                                                                StringBuilder v5_18 = new StringBuilder();
                                                                                v5_18.append("评论列表");
                                                                                v5_18.append(v10_1);
                                                                                v5_18.append("---imageView oldClicks");
                                                                                com.yunke.util.j.a(v1_22, v5_18.toString());
                                                                            } else {
                                                                                com.yunke.rpa.uni.UiObject.u(v1_19, 0, 0, 2, 0);
                                                                                int v1_23 = v6_3.n();
                                                                                StringBuilder v5_21 = new StringBuilder();
                                                                                v5_21.append("评论列表");
                                                                                v5_21.append(v10_1);
                                                                                v5_21.append("---imageView click");
                                                                                com.yunke.util.j.a(v1_23, v5_21.toString());
                                                                            }
                                                                            int v1_26 = v0_1.Y(v20_0, v2_19, v3_16, p36.getTitle(), v14.l().bottom);
                                                                            if (!v0_1.p()) {
                                                                                if (v1_26 == 0) {
                                                                                    v1_21 = 0;
                                                                                } else {
                                                                                    String v2_21 = v6_3.n();
                                                                                    String v4_27 = com.yunke.util.GsonUtils.a.d(v1_26);
                                                                                    StringBuilder v5_24 = new StringBuilder();
                                                                                    v5_24.append("实体json----");
                                                                                    v5_24.append(v4_27);
                                                                                    com.yunke.util.j.a(v2_21, v5_24.toString());
                                                                                    if (v1_26.getCustomerType() == 0) {
                                                                                        ((com.yunke.repository.model.XHSExecuteVideoModel) v0_1.S().getVideos().get(v7)).getCustomers().add(v1_26);
                                                                                        v0_1 = v0_1.B0(((com.yunke.repository.model.XHSExecuteVideoModel) v0_1.S().getVideos().get(v7)), v1_26);
                                                                                    }
                                                                                    v1_21 = 1;
                                                                                }
                                                                                v0_2 = v0_1.E0("返回评论列表");
                                                                                com.yunke.helper.script.XhsExtensionGuestScript.B = 0;
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        }
                                                                        v0_1 = v0_2.i(v3_16);
                                                                        if (v1_21 == 0) {
                                                                        } else {
                                                                            v0_1 = v0_1.L0();
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.c(v6_3.n(), "allView 数组为空，无法获取 nameView");
                                                                        String v4 = 2;
                                                                        long v17 = 500;
                                                                        v10_1++;
                                                                        v9_9 = v33_0;
                                                                        v21_0 = 1;
                                                                    }
                                                                } else {
                                                                    String v2_34 = v3_15;
                                                                    int v1_29 = com.yunke.helper.script.Script.a.n();
                                                                    String v3_18 = new StringBuilder();
                                                                    v3_18.append("评论列表");
                                                                    v3_18.append(v10_1);
                                                                    v3_18.append("-------包含");
                                                                    v3_18.append(v2_34);
                                                                    com.yunke.util.j.a(v1_29, v3_18.toString());
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        v2_1.P0(500);
                                                    }
                                                    v33_0 = v9_9;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        }
                                        v1_34 = 0;
                                    } else {
                                        if (!v0_1.e0(0)) {
                                            String v2_41 = com.yunke.rpa.uni.UiObject.E0(v14, 0, 0, 2, 0);
                                            com.yunke.rpa.api.By.a.P0(1000);
                                            if (v2_41 != null) {
                                                v0_1 = v0_1.P0();
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "评论列表无法滚动且未到底，回首页重新执行");
                                                v0_1.t0();
                                                return 1;
                                            }
                                        } else {
                                            v0_1.E0("评论到底了");
                                            return 0;
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.a(v2_49.n(), "评论列表为空，回首页重新执行");
                                    v0_1.t0();
                                    return 1;
                                }
                            } else {
                                return v8_0;
                            }
                        } else {
                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v8_0, v8_0, 2, 0);
                            return 1;
                        }
                    } else {
                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v8_0, v8_0, 2, 0);
                        v0_1.E0("超过设定评论碰撞数");
                        return 1;
                    }
                } else {
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v8_0, v8_0, 2, 0);
                    v0_1.E0("时间够了，进入下一个内容");
                    return 1;
                }
            } else {
                return v8_0;
            }
        }
        return v8_0;
    }

    private final boolean s(com.yunke.rpa.uni.UiObject p23, String p24)
    {
        if (!this.p()) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p24, "相关评论")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p24, "相关搜索"))) {
                if ((!p23.isClickable()) || (!p23.isEnabled())) {
                    com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, p23.unwrap(), 0, 0, 4, 0);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clickedItem---oldClicks");
                } else {
                    com.yunke.rpa.uni.UiObject.u(p23, 0, 0, 2, 0);
                }
                com.yunke.rpa.api.By v2_10 = new StringBuilder();
                v2_10.append("进入");
                v2_10.append(p24);
                void v0_1 = this.E0(v2_10.toString());
                com.yunke.rpa.api.By v2_12 = com.yunke.rpa.api.By.a;
                v2_12.P0(2000);
                if (!v0_1.p()) {
                    java.util.List v7_5 = v2_12.q("TextView").n0("点击领取").P(1500);
                    com.yunke.rpa.uni.UiObject vtmp19 = v2_12.q("TextView").n0("送你见面礼").P(800);
                    if ((v7_5 != null) && (vtmp19 != null)) {
                        com.yunke.rpa.api.By.h(v2_12, 0, 0, 2, 0);
                        v2_12.P0(1000);
                    }
                    boolean v1_1;
                    com.yunke.repository.model.XHSExecuteVideoModel v8_6 = new com.yunke.repository.model.XHSExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                    v8_6.setTitle(p24);
                    boolean v1_5 = com.yunke.rpa.uni.BySelector.Q(v2_12.q("android.widget.FrameLayout").z("图片,第"), 0, 1, 0);
                    com.yunke.helper.script.XhsExtensionGuestScript.r = System.currentTimeMillis();
                    boolean v6_1 = v0_1.J();
                    com.yunke.helper.script.XhsExtensionGuestScript.w.clear();
                    com.yunke.helper.script.XhsExtensionGuestScript.x.clear();
                    com.yunke.helper.script.XhsExtensionGuestScript.B = 0;
                    if (!v1_5) {
                        v1_1 = v0_1.s0(v6_1, v8_6);
                    } else {
                        v1_1 = v0_1.p0(v6_1, v8_6);
                    }
                    if (!v0_1.p()) {
                        if ((!com.yunke.helper.script.XhsExtensionGuestScript.u) && (!v0_1.k0())) {
                            com.yunke.rpa.api.By.h(v2_12, 0, 0, 2, 0);
                        }
                        return v1_1;
                    } else {
                        return 0;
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

    private final boolean s0(int p17, com.yunke.repository.model.XHSExecuteVideoModel p18)
    {
        if (!this.p()) {
            com.yunke.rpa.api.By v2_32 = this.F();
            if (v2_32 != null) {
                String v4_14 = com.yunke.rpa.api.By.a;
                StringBuilder v6_1 = v4_14.q("android.widget.Button").z("评论").P(1000);
                com.yunke.rpa.api.By v2_24 = com.yunke.rpa.uni.BySelector.G(v4_14.n(0, v2_32.l().top, v2_32.l().left, v2_32.l().bottom).m("TextView"), 0, 1, 0);
                if ((v2_24 != null) && (!v2_24.isEmpty())) {
                    p18.setAuthor(((com.yunke.rpa.uni.UiObject) v2_24.get(0)).Q0());
                    if (!com.yunke.helper.script.TokerProtectListManager.a.i(2, p18.getAuthor())) {
                        if (v6_1 == null) {
                            if (v4_14.q("android.widget.TextView").n0("评论").P(2000) == null) {
                                com.yunke.rpa.api.By v2_35 = v4_14.S0(kotlin.text.StringsKt.take(p18.getTitle(), 5)).P(2000);
                                if (v2_35 != null) {
                                    if ((!v2_35.isClickable()) || (!v2_35.isEnabled())) {
                                        com.yunke.rpa.api.By.t0(v4_14, (5 + v2_35.l().left), (v2_35.l().top + 3), 0, 0, 8, 0);
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v2_35, 0, 0, 2, 0);
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "emptyCommentView2====click----");
                                    }
                                    v4_14.P0(2000);
                                    if (v4_14.q("TextView").r0("共").p0("条评论").P(2000) != null) {
                                        v6_1 = v2_35;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                this.E0("没有评论");
                                return 0;
                            }
                        } else {
                            String v4_5;
                            String v4_4 = v6_1.F();
                            if (v4_4 == null) {
                                v4_5 = 0;
                            } else {
                                v4_5 = kotlin.text.StringsKt.substringAfter$default(v4_4, "评论", 0, 2, 0);
                                if (v4_5 == null) {
                                } else {
                                    String v7_0 = v4_5.length();
                                    String v10_0 = 0;
                                    while (v10_0 < v7_0) {
                                        if (Character.isDigit(v4_5.charAt(v10_0))) {
                                            v10_0++;
                                        } else {
                                            v4_5 = v4_5.substring(0, v10_0);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "this as java.lang.String…ing(startIndex, endIndex)");
                                            break;
                                        }
                                    }
                                }
                            }
                            String v7_3 = com.yunke.helper.script.Script.a;
                            String v10_1 = v7_3.n();
                            boolean v13_2 = v6_1.F();
                            String v11_1 = new StringBuilder();
                            v11_1.append("imgDetails----");
                            v11_1.append(v4_5);
                            v11_1.append("----");
                            v11_1.append(v13_2);
                            com.yunke.util.j.a(v10_1, v11_1.toString());
                            if ((v4_5 != null) && (!android.text.TextUtils.isEmpty(v4_5))) {
                                if ((v4_5.length() != 1) || (!kotlin.text.StringsKt.contains$default(v4_5, "0", 0, 2, 0))) {
                                    if (com.yunke.rpa.api.By.a.q("android.widget.Button").z("收藏").P(2000) != null) {
                                        if ((!v6_1.isClickable()) || (!v6_1.isEnabled())) {
                                            com.yunke.rpa.uni.UiObject.s0(v6_1, 0, 0, 2, 0);
                                            com.yunke.util.j.a(v7_3.n(), "emptyCommentView====oldClicks");
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v6_1, 0, 0, 2, 0);
                                            com.yunke.util.j.a(v7_3.n(), "emptyCommentView====click----");
                                        }
                                    } else {
                                        com.yunke.util.j.a(v7_3.n(), "video-desc----收藏按钮没找到");
                                        return 0;
                                    }
                                } else {
                                    this.E0("没有评论");
                                    return 1;
                                }
                            } else {
                                return 1;
                            }
                        }
                        com.yunke.rpa.api.By v2_9 = com.yunke.helper.script.Script.a.n();
                        String v4_11 = p18.getAuthor();
                        String v5_3 = v6_1.Q0();
                        StringBuilder v6_5 = new StringBuilder();
                        v6_5.append("----");
                        v6_5.append(v4_11);
                        v6_5.append("----");
                        v6_5.append(v5_3);
                        com.yunke.util.j.a(v2_9, v6_5.toString());
                        this.S().getVideos().add(p18);
                        boolean v1_1 = this.r0(p17, p18);
                        if (!this.p()) {
                            if (!com.yunke.helper.script.XhsExtensionGuestScript.u) {
                                this.n();
                                com.yunke.rpa.api.By.a.P0(1000);
                            }
                            return v1_1;
                        } else {
                            return 0;
                        }
                    } else {
                        com.yunke.rpa.api.By v2_17 = com.yunke.helper.script.Script.a.n();
                        boolean v1_3 = p18.getAuthor();
                        long v3_2 = new StringBuilder();
                        v3_2.append("发布人白名单命中，跳过笔记 name=");
                        v3_2.append(v1_3);
                        com.yunke.util.j.a(v2_17, v3_2.toString());
                        this.E0("发布人白名单忽略");
                        return 1;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "video-desc----范围没找到textview");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final String t()
    {
        String v0_6 = com.yunke.helper.UiApp.mContext.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6, "null cannot be cast to non-null type android.content.ClipboardManager");
        String v0_7 = ((android.content.ClipboardManager) v0_6);
        if (v0_7.hasPrimaryClip()) {
            String v0_1 = v0_7.getPrimaryClip();
            if ((v0_1 != null) && (v0_1.getItemCount() > 0)) {
                return v0_1.getItemAt(0).getText().toString();
            }
        }
        return "";
    }

    private final void t0()
    {
        int v0_0 = m3.d.a();
        String v1_1 = com.yunke.helper.script.Script.a.n();
        String v2_1 = v0_0.c();
        int v0_3 = v0_0.b();
        StringBuilder v3_0 = new StringBuilder();
        v3_0.append("触发 needReenterFromHome，当前页面 nowClassName=");
        v3_0.append(v2_1);
        v3_0.append(", nowActivityClassName=");
        v3_0.append(v0_3);
        com.yunke.util.j.a(v1_1, v3_0.toString());
        com.yunke.helper.script.XhsExtensionGuestScript.u = 1;
        return;
    }

    private final boolean v(String p18, com.yunke.repository.model.XHSContactsModel p19)
    {
        if (!this.p()) {
            String v3_1 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v3_1 = 0;
            }
            if (v3_1.getDirectMsgSwitch() == 1) {
                String v3_6 = p19.getThirdUserId();
                int v7_0 = p19.getNickName();
                String v8_11 = new StringBuilder();
                v8_11.append(v3_6);
                v8_11.append(v7_0);
                String v3_23 = v8_11.toString();
                int v7_1 = com.yunke.helper.script.XhsExtensionGuestScript.C;
                if (v7_1.contains(v3_23)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
                    return 1;
                } else {
                    v7_1.add(v3_23);
                    long v9_5 = new com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel(0, 0, 0, 0, 15, 0);
                    v9_5.setKey(v3_23);
                    v9_5.setName(p19.getNickName());
                    v9_5.setUid(p19.getThirdUserId());
                    int v7_2 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "mContext");
                    com.yunke.repository.db.AppDB.Companion.get(v7_2).getTiktokSendPrivateHistoryDao().insertHistory(v9_5);
                    if (!this.p()) {
                        void v0_1 = this.E0("准备给联系人发送私信");
                        String v3_35 = com.yunke.helper.script.util.XhsScriptUtil.a.c();
                        if (v3_35 != null) {
                            if (com.yunke.rpa.uni.UiObject.u(v3_35, 0, 0, 2, 0)) {
                                if (!v0_1.p()) {
                                    String v3_38 = com.yunke.rpa.api.By.a;
                                    v3_38.P0(1000);
                                    com.yunke.rpa.uni.UiObject v11_0 = v3_38.q("EditText").o0("发消息").r(1).P(2000);
                                    if (v11_0 == null) {
                                        v11_0 = v3_38.q("EditText").r0("输入你的问题").r(1).P(1000);
                                    }
                                    if (v11_0 == null) {
                                        v11_0 = v3_38.q("EditText").r0("请友善发言").r(1).P(1000);
                                    }
                                    if (v11_0 == null) {
                                        v11_0 = v3_38.q("EditText").r(1).P(1000);
                                    }
                                    Object v15_0;
                                    com.yunke.rpa.uni.UiObject v10_2 = com.yunke.helper.script.Script.a;
                                    String v14_1 = v10_2.n();
                                    if (v11_0 == null) {
                                        v15_0 = 0;
                                    } else {
                                        v15_0 = 1;
                                    }
                                    String v12_1 = new StringBuilder();
                                    v12_1.append("checkContacts eitNode =");
                                    v12_1.append(v15_0);
                                    v12_1.append(" ");
                                    com.yunke.util.j.a(v14_1, v12_1.toString());
                                    if (v11_0 != null) {
                                        com.yunke.rpa.uni.UiObject.s0(v11_0, 0, 0, 2, 0);
                                        v3_38.P0(1000);
                                        v11_0.K0(p18, 0);
                                        v3_38.P0(1000);
                                        com.yunke.rpa.api.By.h(v3_38, 0, 0, 2, 0);
                                        v3_38.P0(1000);
                                        com.yunke.rpa.uni.UiObject v11_8 = v3_38.q("TextView").n0("发送").r(1).F(2000);
                                        if (v11_8 != null) {
                                            com.yunke.rpa.uni.UiObject v10_4;
                                            if (v11_8.size() <= 1) {
                                                v10_4 = ((com.yunke.rpa.uni.UiObject) v11_8.get(0));
                                            } else {
                                                com.yunke.rpa.uni.UiObject v10_6;
                                                String v3_5 = v11_8.iterator();
                                                if (v3_5.hasNext()) {
                                                    v10_6 = v3_5.next();
                                                    if (v3_5.hasNext()) {
                                                        com.yunke.rpa.uni.UiObject v11_13 = ((com.yunke.rpa.uni.UiObject) v10_6).l().bottom;
                                                        do {
                                                            Object v15_1 = v3_5.next();
                                                            String v8_1 = ((com.yunke.rpa.uni.UiObject) v15_1).l().bottom;
                                                            if (v11_13 < v8_1) {
                                                                v11_13 = v8_1;
                                                                v10_6 = v15_1;
                                                            }
                                                        } while(v3_5.hasNext());
                                                    }
                                                } else {
                                                    v10_6 = 0;
                                                }
                                                v10_4 = ((com.yunke.rpa.uni.UiObject) v10_6);
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到多个发送按钮，选择最下面的按钮");
                                            }
                                            if (!v0_1.p()) {
                                                if (v10_4 == null) {
                                                    String v8_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1).P(2000);
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "checkContacts eitNode 777 ");
                                                    v10_4 = v8_10;
                                                }
                                                if (v10_4 == null) {
                                                    v10_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1).P(2000);
                                                }
                                                if (v10_4 != null) {
                                                    if ((!v10_4.isClickable()) || (!v10_4.isEnabled())) {
                                                        com.yunke.rpa.uni.UiObject.s0(v10_4, 0, 0, 2, 0);
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode oldClicks=");
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject.u(v10_4, 0, 0, 2, 0);
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode click=");
                                                    }
                                                    String v3_22 = new StringBuilder();
                                                    v3_22.append("发送私信成功，内容：\"");
                                                    v3_22.append(p18);
                                                    v3_22.append("\"");
                                                    v0_1.E0(v3_22.toString());
                                                    p19.setDirectMsg(p18);
                                                    com.yunke.rpa.api.By v1_1 = com.blankj.utilcode.util.p1.M();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNowString()");
                                                    p19.setDirectMsgTime(v1_1);
                                                    com.yunke.rpa.api.By v1_2 = com.yunke.rpa.api.By.a;
                                                    v1_2.P0(1000);
                                                    com.yunke.rpa.api.By.h(v1_2, 0, 0, 2, 0);
                                                    v1_2.P0(1000);
                                                    return 1;
                                                } else {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                    com.yunke.rpa.api.By v1_5 = com.yunke.helper.script.Script.a.n();
                                                    long v2_3 = new StringBuilder();
                                                    v2_3.append("发送私信 =");
                                                    v2_3.append(1);
                                                    v2_3.append(" ");
                                                    com.yunke.util.j.a(v1_5, v2_3.toString());
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            com.yunke.rpa.api.By.h(v3_38, 0, 0, 2, 0);
                                            com.yunke.rpa.api.By v1_6 = v10_2.n();
                                            long v2_6 = new StringBuilder();
                                            v2_6.append("发送私信 =");
                                            v2_6.append(1);
                                            v2_6.append(" ");
                                            com.yunke.util.j.a(v1_6, v2_6.toString());
                                            return 0;
                                        }
                                    } else {
                                        com.yunke.rpa.api.By.h(v3_38, 0, 0, 2, 0);
                                        return 0;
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
                    } else {
                        return 0;
                    }
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static synthetic boolean v0(com.yunke.helper.script.XhsExtensionGuestScript p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 15;
        }
        return p0.u0(p1);
    }

    private final boolean w()
    {
        while (!this.p()) {
            int v0_3 = com.yunke.rpa.api.By.a;
            boolean v1_3 = v0_3.q("androidx.recyclerview.widget.RecyclerView").P(1500);
            if ((!v1_3) || (!v1_3.R0())) {
                this.K0();
                v0_3.P0(1500);
            } else {
                return 1;
            }
        }
        return 0;
    }

    private final String x(java.util.List p9, com.yunke.rpa.uni.UiObject p10)
    {
        if (!p9.isEmpty()) {
            String v10_7 = p10.l().bottom;
            String v9_13 = p9.iterator();
            boolean v2_0 = 2147483647;
            String v3_0 = 0;
            while (v9_13.hasNext()) {
                int v4_3 = ((com.yunke.rpa.uni.UiObject) v9_13.next());
                int v5_2 = v4_3.l().bottom;
                if (v5_2 <= v10_7) {
                    int v5_3 = (v10_7 - v5_2);
                    if (v5_3 < v2_0) {
                        v3_0 = v4_3;
                        v2_0 = v5_3;
                    }
                }
            }
            boolean v2_1;
            if (v3_0 == null) {
                v2_1 = "";
            } else {
                String v9_1 = v3_0.Q0();
                if (v9_1 == null) {
                } else {
                    String v9_3 = kotlin.text.StringsKt.trim(v9_1).toString();
                    if (v9_3 != null) {
                        v2_1 = v9_3;
                    } else {
                    }
                }
            }
            if (kotlin.text.StringsKt.startsWith$default(v2_1, "回复 ", 0, 2, 0)) {
                String v9_6 = kotlin.text.StringsKt.indexOf$default(v2_1, "：", 3, 0, 4, 0);
                if ((v9_6 != -1) && (v9_6 < (v2_1.length() - 1))) {
                    String v9_8 = v2_1.substring((v9_6 + 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_8, "this as java.lang.String).substring(startIndex)");
                    return kotlin.text.StringsKt.trim(v9_8).toString();
                }
            }
            return v2_1;
        } else {
            return "";
        }
    }

    private final boolean x0()
    {
        if (!this.p()) {
            long v0_22 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v0_22 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_22 = 0;
            }
            long v0_4;
            String v4 = "";
            if (v0_22.getSearchContentType() != 1) {
                long v0_2 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v0_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v0_2 = 0;
                }
                if (v0_2.getSearchContentType() != 2) {
                    v0_4 = "";
                } else {
                    v0_4 = "图文";
                }
            } else {
                v0_4 = "视频";
            }
            String v9_0 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v9_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v9_0 = 0;
            }
            String v9_8;
            if (v9_0.getSearchSortCriteria() != 1) {
                String v9_2 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v9_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v9_2 = 0;
                }
                if (v9_2.getSearchSortCriteria() != 2) {
                    String v9_4 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v9_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v9_4 = 0;
                    }
                    if (v9_4.getSearchSortCriteria() != 3) {
                        String v9_6 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                        if (v9_6 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                            v9_6 = 0;
                        }
                        if (v9_6.getSearchSortCriteria() != 4) {
                            v9_8 = "";
                        } else {
                            v9_8 = "最多收藏";
                        }
                    } else {
                        v9_8 = "最多评论";
                    }
                } else {
                    v9_8 = "最多点赞";
                }
            } else {
                v9_8 = "最新";
            }
            StringBuilder v14_6 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v14_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v14_6 = 0;
            }
            if (v14_6.getHuntingZone() != 1) {
                StringBuilder v14_8 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v14_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v14_8 = 0;
                }
                if (v14_8.getHuntingZone() == 2) {
                    v4 = "未看过";
                }
            } else {
                v4 = "已看过";
            }
            this.E0("正在选择筛选条件，请稍等...");
            int v2_3 = com.yunke.rpa.api.By.a;
            int v3_16 = v2_3.q("TextView").n0("筛选").P(3000);
            if (v3_16 != 0) {
                com.yunke.rpa.uni.UiObject v19;
                com.yunke.rpa.uni.UiObject v18;
                StringBuilder v14_0 = v3_16.u0();
                if ((v14_0 == null) || ((!v14_0.isClickable()) || (!v14_0.isEnabled()))) {
                    v19 = "已看过";
                    v18 = "未看过";
                    com.yunke.rpa.uni.UiObject.s0(v3_16, 0, 0, 2, 0);
                } else {
                    v19 = "已看过";
                    v18 = "未看过";
                    com.yunke.rpa.uni.UiObject.u(v14_0, 0, 0, 2, 0);
                }
                com.yunke.rpa.uni.BySelector v1_4 = v2_3.q("TextView").n0("笔记类型").P(2000);
                int v3_3 = v2_3.q("TextView").n0("图文").P(2000);
                int v8_4 = v2_3.q("TextView").n0("视频").P(2000);
                if (!this.p()) {
                    if ((v1_4 != null) && ((v8_4 != 0) && (v3_3 != 0))) {
                        com.yunke.rpa.uni.BySelector v1_6 = com.yunke.helper.script.Script.a.n();
                        int v3_4 = kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "图文");
                        int v8_6 = kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "视频");
                        StringBuilder v14_3 = new StringBuilder();
                        v14_3.append(v9_8);
                        v14_3.append("---");
                        v14_3.append(v0_4);
                        v14_3.append("---图文");
                        v14_3.append(v3_4);
                        v14_3.append("---视频");
                        v14_3.append(v8_6);
                        com.yunke.util.j.a(v1_6, v14_3.toString());
                        if ((android.text.TextUtils.isEmpty(v9_8)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v9_8, "最多点赞"))) {
                            if ((android.text.TextUtils.isEmpty(v9_8)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v9_8, "最多评论"))) {
                                if ((android.text.TextUtils.isEmpty(v9_8)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v9_8, "最多收藏"))) {
                                    if ((!android.text.TextUtils.isEmpty(v9_8)) && (kotlin.jvm.internal.Intrinsics.areEqual(v9_8, "最新"))) {
                                        com.yunke.rpa.uni.BySelector v1_18 = v2_3.q("TextView").n0("最新").P(2000);
                                        if (v1_18 != null) {
                                            com.yunke.rpa.uni.UiObject.s0(v1_18, 0, 0, 2, 0);
                                        }
                                    }
                                } else {
                                    com.yunke.rpa.uni.BySelector v1_21 = v2_3.q("TextView").n0("最多收藏").P(2000);
                                    if (v1_21 != null) {
                                        com.yunke.rpa.uni.UiObject.s0(v1_21, 0, 0, 2, 0);
                                    }
                                }
                            } else {
                                com.yunke.rpa.uni.BySelector v1_24 = v2_3.q("TextView").n0("最多评论").P(2000);
                                if (v1_24 != null) {
                                    com.yunke.rpa.uni.UiObject.s0(v1_24, 0, 0, 2, 0);
                                }
                            }
                        } else {
                            com.yunke.rpa.uni.BySelector v1_27 = v2_3.q("TextView").n0("最多点赞").P(2000);
                            if (v1_27 != null) {
                                com.yunke.rpa.uni.UiObject.s0(v1_27, 0, 0, 2, 0);
                            }
                        }
                        v2_3.P0(1500);
                        if ((android.text.TextUtils.isEmpty(v0_4)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "图文"))) {
                            if ((!android.text.TextUtils.isEmpty(v0_4)) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "视频"))) {
                                long v0_8 = v2_3.q("TextView").n0("视频").P(2000);
                                if (v0_8 != 0) {
                                    com.yunke.rpa.uni.UiObject.s0(v0_8, 0, 0, 2, 0);
                                }
                            }
                        } else {
                            long v0_11 = v2_3.q("TextView").n0("图文").P(2000);
                            if (v0_11 != 0) {
                                com.yunke.rpa.uni.UiObject.s0(v0_11, 0, 0, 2, 0);
                            }
                        }
                        int v3_13;
                        int v8_18;
                        int v15_12;
                        v2_3.P0(1500);
                        if (android.text.TextUtils.isEmpty(v4)) {
                            if (android.text.TextUtils.isEmpty(v4)) {
                                v3_13 = 2;
                                v8_18 = 0;
                                v15_12 = 0;
                            } else {
                                int v8_16 = v18;
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4, v8_16)) {
                                } else {
                                    long v0_18 = v2_3.q("TextView").n0(v8_16).P(2000);
                                    if (v0_18 == 0) {
                                    } else {
                                        v3_13 = 2;
                                        v8_18 = 0;
                                        v15_12 = 0;
                                        com.yunke.rpa.uni.UiObject.s0(v0_18, 0, 0, 2, 0);
                                    }
                                }
                            }
                        } else {
                            long v0_13 = v19;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4, v0_13)) {
                            } else {
                                long v0_20 = v2_3.q("TextView").n0(v0_13).P(2000);
                                if (v0_20 == 0) {
                                } else {
                                    v3_13 = 2;
                                    v8_18 = 0;
                                    v15_12 = 0;
                                    com.yunke.rpa.uni.UiObject.s0(v0_20, 0, 0, 2, 0);
                                }
                            }
                        }
                        v2_3.P0(2500);
                        com.yunke.rpa.api.By.h(v2_3, v15_12, v15_12, v3_13, v8_18);
                        return 1;
                    } else {
                        return 0;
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

    private final boolean y(com.yunke.repository.model.XHSContactsModel p14)
    {
        if (!this.p()) {
            String v0_1 = com.yunke.rpa.api.By.a;
            String v2_6 = v0_1.q("Button").n0("关注").r(1).P(1000);
            if (v2_6 == null) {
                v2_6 = v0_1.z("关注").r(1).P(1000);
            }
            if (v2_6 == null) {
                v2_6 = v0_1.R0("关注").r(1).P(1000);
            }
            int v9_0;
            String v3_7 = v0_1.R0("回关").r(1).P(1000);
            com.yunke.helper.script.Script v7 = com.yunke.helper.script.Script.a;
            int v8_0 = v7.n();
            if (v2_6 == null) {
                v9_0 = 0;
            } else {
                v9_0 = 1;
            }
            long v10_2;
            if (v3_7 == null) {
                v10_2 = 0;
            } else {
                v10_2 = 1;
            }
            StringBuilder v11_1 = new StringBuilder();
            v11_1.append("个人信息页，关注按钮followNode =");
            v11_1.append(v9_0);
            v11_1.append(" follow1Node =");
            v11_1.append(v10_2);
            com.yunke.util.j.a(v8_0, v11_1.toString());
            if (v2_6 == null) {
                if (v3_7 == null) {
                    if (com.yunke.rpa.uni.BySelector.Q(v0_1.q("TextView").n0("已关注").r(int v4), 0, 1, 0) != null) {
                        this.E0("已关注联系人");
                    } else {
                        com.yunke.util.j.a(v7.n(), "个人信息，关注按钮没有识别");
                        return 0;
                    }
                } else {
                    if ((!v3_7.isClickable()) || (!v3_7.isEnabled())) {
                        com.yunke.rpa.uni.UiObject.s0(v3_7, 0, 0, 2, 0);
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v3_7, 0, 0, 2, 0);
                    }
                    this.E0("已回关联系人");
                }
            } else {
                if ((!v2_6.isClickable()) || (!v2_6.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v2_6, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v2_6, 0, 0, 2, 0);
                }
                this.E0("关注联系人");
            }
            String v2_1 = v7.n();
            String v3_1 = new StringBuilder();
            v3_1.append("followNode click=");
            v3_1.append(1);
            com.yunke.util.j.a(v2_1, v3_1.toString());
            p14.setFollow(1);
            String v2_2 = com.blankj.utilcode.util.p1.M();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getNowString()");
            p14.setFollowTime(v2_2);
            v0_1.P0(500);
            if (v0_1.q("android.widget.TextView").n0("不再提醒").P(2000) != null) {
                com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
                v0_1.P0(1000);
                com.yunke.util.j.a(v7.n(), "不再提醒");
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final String y0(String p8, com.yunke.rpa.uni.UiObject p9, com.yunke.rpa.uni.UiObject p10)
    {
        if ((p9 != null) && (p10 != null)) {
            try {
                String v1 = p8;
            } catch (String v0_5) {
                v1 = p8;
                String v8_10 = v0_5;
                String v9_6 = com.yunke.helper.script.Script.a.n();
                String v8_11 = v8_10.getMessage();
                String v10_13 = new StringBuilder();
                v10_13.append("解析评论格式出错: ");
                v10_13.append(v8_11);
                com.yunke.util.j.a(v9_6, v10_13.toString());
            }
            if (!this.n0(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(p8, "回复", "", 0, 4, 0)).toString())) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测到第二种格式（评论开头）: ");
                return p8;
            } else {
                String v8_8 = com.yunke.helper.script.Script.a;
                String v0_0 = v8_8.n();
                int v2_2 = new StringBuilder();
                v2_2.append("检测到第一种格式（时间开头）: ");
                v2_2.append(p8);
                com.yunke.util.j.a(v0_0, v2_2.toString());
                String v10_5 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(p10.l().left, p10.l().top, p10.l().right, p9.l().top).m("TextView"), 0, 1, 0);
                if (v10_5 != null) {
                    if (!v10_5.isEmpty()) {
                        String v9_2 = this.x(v10_5, p9);
                        if (v9_2.length() > 0) {
                            String v10_8 = new StringBuilder();
                            v10_8.append(v9_2);
                            v10_8.append(" ");
                            v10_8.append(p8);
                            String v9_4 = v10_8.toString();
                            String v8_9 = v8_8.n();
                            String v10_10 = new StringBuilder();
                            v10_10.append("第一种格式转换为第二种: ");
                            v10_10.append(v9_4);
                            com.yunke.util.j.a(v8_9, v10_10.toString());
                            return v9_4;
                        }
                    } else {
                    }
                }
                return p8;
            }
        } else {
            v1 = p8;
        }
        return v1;
    }

    private final int z(String p15, String p16)
    {
        if (!android.text.TextUtils.isEmpty(p15)) {
            String v8 = kotlin.text.StringsKt.replace$default(p15, p16, "", 0, 4, 0);
            if (!android.text.TextUtils.isEmpty(v8)) {
                try {
                    return Integer.parseInt(kotlin.text.StringsKt.replace$default(v8, "岁", "", 0, 4, 0));
                } catch (Exception) {
                    return -1;
                }
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private final void z0(com.yunke.repository.model.TiktokTaskConfigModel p19, com.yunke.repository.db.table.AppInstanceModel p20)
    {
        if ((com.yunke.helper.script.XhsExtensionGuestScript.h) && ((p19 != null) && ((!android.text.TextUtils.isEmpty(p19.getId())) && ((System.currentTimeMillis() - com.yunke.helper.script.XhsExtensionGuestScript.i) >= 180000)))) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 66);
            Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v3_2.setType("expansion_xhs");
            v3_2.setDuration(0);
            v3_2.setTarget("");
            v3_2.setContent("");
            v3_2.setAssId(p19.getId());
            if (p20 != null) {
                v3_2.setThirdUserId(p20.getAccount());
                v3_2.setThirdUserId(p20.getName());
            }
            v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v3_2));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
        }
        return;
    }

    public final void Q0(boolean p1)
    {
        com.yunke.helper.script.XhsExtensionGuestScript.B = p1;
        return;
    }

    public final boolean S0(com.yunke.repository.model.TiktokTaskConfigModel p18, String p19, Boolean p20, boolean p21, com.yunke.repository.db.table.AppInstanceModel p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskConfig");
        void v17_1 = this.F0();
        String v0_1 = v17_1.U0(p18, p19, p20, p22, p21);
        int v1_1 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v1_1.setType("169");
        v1_1.setCount(1);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v3_1 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v3_1.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDyPlatform());
        v3_1.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.XhsExtensionGuestScript.a.p()) {
            if ((v0_1 == null) || (com.yunke.helper.script.XhsExtensionGuestScript.l)) {
                java.util.List v4_6 = 3;
            } else {
                v4_6 = 1;
            }
            v3_1.setStatus(v4_6);
        } else {
            v3_1.setStatus(2);
        }
        java.util.List v4_9 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v4_9.setType(1);
        String v5_2 = com.yunke.helper.script.XhsExtensionGuestScript.c;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v5_2 = 0;
        }
        String v5_0;
        if (v5_2.getDirectMsgSwitch() != 1) {
            String v5_9 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v5_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v5_9 = 0;
            }
            if (v5_9.getCommentSwitch() == 1) {
                String v5_11 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v5_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v5_11 = 0;
                }
                if (v5_11.getCommentAiSwitch() == 0) {
                    String v5_13 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v5_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v5_13 = 0;
                    }
                    if (!v5_13.getComments().isEmpty()) {
                        String v5_17 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                        if (v5_17 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                            v5_17 = 0;
                        }
                        v5_0 = kotlin.collections.CollectionsKt.joinToString$default(v5_17.getComments(), 0, 0, 0, 0, 0, 0, 63, 0);
                        v4_9.setContent(v5_0);
                        v3_1.setContents(kotlin.collections.CollectionsKt.listOf(v4_9));
                        v1_1.setInfo(v3_1);
                        com.yunke.helper.task.TaskId.putStatsCountModel(v1_1);
                        if (!v17_1.p()) {
                            return v0_1;
                        } else {
                            if (!com.yunke.helper.script.XhsExtensionGuestScript.j) {
                                if (com.yunke.helper.script.XhsExtensionGuestScript.l) {
                                    Object[] v2_2 = new Object[0];
                                    com.blankj.utilcode.util.ToastUtils.S("没有点数了", v2_2);
                                }
                                return 0;
                            } else {
                                com.yunke.helper.task.TaskId.get().mTaskKey = 0;
                                return 1;
                            }
                        }
                    }
                }
            }
            v5_0 = "AI生成内容";
        } else {
            String v5_4 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v5_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v5_4 = 0;
            }
            if (v5_4.getDirectMsgAiSwitch() != 0) {
            } else {
                String v5_6 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v5_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v5_6 = 0;
                }
                if (v5_6.getDirectMsgs().isEmpty()) {
                } else {
                    String v5_1 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                    if (v5_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v5_1 = 0;
                    }
                    v5_0 = kotlin.collections.CollectionsKt.joinToString$default(v5_1.getDirectMsgs(), 0, 0, 0, 0, 0, 0, 63, 0);
                }
            }
        }
    }

    public final boolean U0(com.yunke.repository.model.TiktokTaskConfigModel p7, String p8, Boolean p9, com.yunke.repository.db.table.AppInstanceModel p10, boolean p11)
    {
        String v1_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskConfig");
        com.yunke.helper.script.XhsExtensionGuestScript.l = 0;
        com.yunke.helper.script.XhsExtensionGuestScript.h = 0;
        com.yunke.helper.script.XhsExtensionGuestScript.E = 0;
        com.yunke.helper.script.XhsExtensionGuestScript.j = 0;
        com.yunke.helper.script.XhsExtensionGuestScript.H = 0;
        com.yunke.helper.script.XhsExtensionGuestScript.G = 0;
        if (p7.getIndustryStrategy() != 2) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        com.yunke.helper.script.XhsExtensionGuestScript.p = v1_4;
        if (p9 != 0) {
            com.yunke.helper.script.XhsExtensionGuestScript.h = p9.booleanValue();
            com.yunke.helper.script.XhsExtensionGuestScript.i = System.currentTimeMillis();
            int v9_5 = com.yunke.helper.script.Script.a.n();
            String v2_6 = new StringBuilder();
            v2_6.append("isAuto----");
            v2_6.append(com.yunke.helper.script.XhsExtensionGuestScript.h);
            com.yunke.util.j.a(v9_5, v2_6.toString());
        }
        this.S().getVideos().clear();
        com.yunke.helper.script.XhsExtensionGuestScript.n.clear();
        com.yunke.helper.script.XhsExtensionGuestScript.o.clear();
        String v1_1 = 0;
        this.S().setExecuteUser(0);
        com.yunke.helper.script.XhsExtensionGuestScript.G = 0;
        com.yunke.helper.script.XhsExtensionGuestScript.f = "";
        com.yunke.helper.script.XhsExtensionGuestScript.g = 0;
        com.yunke.helper.script.XhsExtensionGuestScript.c = p7;
        if (p8 != null) {
            if (p11 == 0) {
                int v11_1 = p7.getFollowMax();
                int v3_5 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v3_5 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v3_5 = 0;
                }
                int v11_2 = (v11_1 - v3_5.getTodayMatch());
                int v3_7 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v3_7 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v3_7 = 0;
                }
                v3_7.setFollowMax(v11_2);
            }
            com.yunke.helper.script.XhsExtensionGuestScript.e = p8;
        }
        int v11_3 = this.W0(p10);
        if (!this.p()) {
            if (v11_3 != 0) {
                int v3_10 = new android.content.Intent();
                v3_10.setClassName(com.yunke.helper.a0.n().p().a(), "com.yunke.helper.ui.xhs.XiaoHongShuRecordActivity");
                v3_10.addFlags(268435456);
                com.yunke.helper.UiApp.mContext.startActivity(v3_10);
            }
            this.I0(v11_3);
            this.H0(v11_3);
            int v3_11 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v3_11 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v3_11 = 0;
            }
            int v3_1;
            if (v3_11.getFollowMax() >= com.yunke.helper.script.XhsExtensionGuestScript.y.size()) {
                v3_1 = com.yunke.helper.script.XhsExtensionGuestScript.y.size();
            } else {
                int v3_2 = com.yunke.helper.script.XhsExtensionGuestScript.c;
                if (v3_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v3_2 = 0;
                }
                v3_1 = v3_2.getFollowMax();
            }
            StringBuilder v5_0 = com.yunke.helper.script.XhsExtensionGuestScript.c;
            if (v5_0 != null) {
                v1_1 = v5_0;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            }
            String v1_3;
            if (com.yunke.helper.script.XhsExtensionGuestScript.G < v1_1.getTodayFollowMax()) {
                v1_3 = "";
            } else {
                v1_3 = "今日关注人数已达上限\n";
            }
            String v2_2;
            if (!com.yunke.helper.script.XhsExtensionGuestScript.g) {
                v2_2 = "";
            } else {
                v2_2 = "搜索笔记已浏览完\n";
            }
            if (v3_1 <= 0) {
                v3_1 = 0;
            }
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append(v1_3);
            v5_2.append(v2_2);
            v5_2.append("本次执行");
            v5_2.append(v3_1);
            v5_2.append("次，关注");
            v5_2.append(com.yunke.helper.script.XhsExtensionGuestScript.G);
            v5_2.append("人");
            com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), v5_2.toString(), 0, "", -1);
            if ((p8 != null) && (p8.length() != 0)) {
                this.C0(p8, v11_3);
            }
            com.yunke.rpa.api.By.a.P0(1000);
            this.z0(p7, p10);
            return v11_3;
        } else {
            this.I0(v11_3);
            this.H0(v11_3);
            if ((p8 != null) && (p8.length() != 0)) {
                this.C0(p8, 0);
            }
            this.z0(p7, p10);
            return 0;
        }
    }

    public final void W()
    {
        int v0 = 0;
        while (!this.p()) {
            v0++;
            this.M0();
            com.yunke.rpa.api.By.a.P0(1500);
            if (v0 >= 5) {
                break;
            }
        }
        return;
    }

    public final Object X(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.XhsExtensionGuestScript$a)) {
            v0_3 = new com.yunke.helper.script.XhsExtensionGuestScript$a(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.XhsExtensionGuestScript$a) p8);
            Object v1_2 = ((com.yunke.helper.script.XhsExtensionGuestScript$a) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.XhsExtensionGuestScript$a) p8).e = (v1_2 - -2147483648);
            }
        }
        void v4_0;
        kotlin.Unit v8_2;
        int v2_1;
        kotlin.Unit v8_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v8_2 = 0;
            v4_0 = this;
            if (!v4_0.p()) {
                v2_1 = (v8_2 + 1);
                v4_0 = v4_0.M0();
                v0_3.a = v4_0;
                v0_3.b = v2_1;
                v0_3.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) == v1_1) {
                    return v1_1;
                } else {
                    v8_2 = v2_1;
                    if (v8_2 < 5) {
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_1 = v0_3.b;
                v4_0 = ((com.yunke.helper.script.XhsExtensionGuestScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final boolean Y0(String p17, com.yunke.repository.db.table.AppInstanceModel p18)
    {
        void v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "tiktokId");
        void v0_4 = this.E0("正在启动小红书，请勿操作");
        if (p18 != null) {
            v0_1 = v0_4.U();
        } else {
            int v7_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "mContext");
            com.yunke.helper.script.util.XhsScriptUtil.a.i(v7_0);
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
            v0_1 = v0_4.U();
        }
        com.yunke.helper.script.util.WeworkScriptUtil.a.l();
        int v6_3 = 1;
        if (com.yunke.helper.script.XhsExtensionGuestScript.v0(v0_1, 0, 1, 0)) {
            if (!v0_1.p()) {
                if (v0_1.c1(p18)) {
                    if (!v0_1.p()) {
                        void v0_3;
                        com.yunke.rpa.api.By v9 = com.yunke.rpa.api.By.a;
                        v9.P0(1000);
                        void v0_2 = v0_1.E0("正在进入搜索频道，请稍等...");
                        if (p18 == null) {
                            int v8_18 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_18, "mContext");
                            com.yunke.helper.script.util.XhsScriptUtil.a.l(v8_18);
                            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                            v0_3 = v0_2.U();
                        } else {
                            v0_3 = v0_2.U();
                            int v14_2 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_2, "mContext");
                            com.yunke.helper.script.util.XhsScriptUtil.a.l(v14_2);
                            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p18.getIndex());
                            v9.P0(2000);
                        }
                        int v8_20;
                        v9.P0(2000);
                        String v2_8 = v9.q("EditText").r(1).P(5000);
                        String v3_9 = com.yunke.helper.script.Script.a;
                        boolean v4_4 = v3_9.n();
                        if (v2_8 == null) {
                            v8_20 = 0;
                        } else {
                            v8_20 = 1;
                        }
                        int v14_4 = new StringBuilder();
                        v14_4.append("进入搜索页searchEditNode!=null ");
                        v14_4.append(v8_20);
                        v14_4.append(" ");
                        com.yunke.util.j.a(v4_4, v14_4.toString());
                        if (v2_8 != null) {
                            int v11_0;
                            com.yunke.rpa.uni.UiObject.u(v2_8, 0, 0, 2, 0);
                            v9.P0(1000);
                            v2_8.K0(p17, 0);
                            void v0_5 = v0_3.E0("开始查用户，请稍等...");
                            int v14_0 = v9.q("Button").n0("搜索").w0(1).P(3000);
                            int v10_0 = v3_9.n();
                            if (v14_0 == 0) {
                                v11_0 = 0;
                            } else {
                                v11_0 = 1;
                            }
                            int v12_1 = new StringBuilder();
                            v12_1.append("搜索页搜索点击   searchTvNode!=null ");
                            v12_1.append(v11_0);
                            v12_1.append("---");
                            v12_1.append(p17);
                            v12_1.append(" ");
                            com.yunke.util.j.a(v10_0, v12_1.toString());
                            if (v14_0 != 0) {
                                com.yunke.rpa.api.By.x(v9, v14_0.unwrap(), 0, 0, 4, 0);
                                v9.P0(3000);
                                if (!v0_5.p()) {
                                    int v8_5 = v9.q("TextView").n0("用户").P(3000);
                                    if (v8_5 != 0) {
                                        int v10_3 = v8_5.u0();
                                        if ((v10_3 == 0) || ((!v10_3.isClickable()) || (!v10_3.isEnabled()))) {
                                            com.yunke.rpa.uni.UiObject.s0(v8_5, 0, 0, 2, 0);
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v10_3, 0, 0, 2, 0);
                                        }
                                        v9.P0(2000);
                                        int v8_8 = v9.q("androidx.viewpager.widget.ViewPager").P(3000);
                                        if (v8_8 != 0) {
                                            int v8_10;
                                            int v8_9 = v8_8.I(v9.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                            if (v8_9.size() != 1) {
                                                if (v8_9.size() <= 1) {
                                                    v8_10 = 0;
                                                } else {
                                                    v8_10 = ((com.yunke.rpa.uni.UiObject) v8_9.get(1));
                                                }
                                            } else {
                                                v8_10 = ((com.yunke.rpa.uni.UiObject) v8_9.get(0));
                                            }
                                            if (v8_10 != 0) {
                                                String v1_2;
                                                if (v8_10.p() <= 1) {
                                                    v1_2 = 0;
                                                } else {
                                                    v1_2 = 1;
                                                }
                                                String v1_3 = v8_10.o(v1_2);
                                                if (v1_3 != null) {
                                                    if ((!v1_3.isClickable()) || (!v1_3.isEnabled())) {
                                                        com.yunke.rpa.uni.UiObject.s0(v1_3, 0, 0, 2, 0);
                                                        com.yunke.util.j.a(v3_9.n(), "clickedItem---oldClicks");
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject.u(v1_3, 0, 0, 2, 0);
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                String v1_7 = v9.q("android.view.ViewGroup").w(p17).w0(1).P(3000);
                                                if (v1_7 != null) {
                                                    if ((!v1_7.isClickable()) || (!v1_7.isEnabled())) {
                                                        com.yunke.rpa.uni.UiObject.s0(v1_7, 0, 0, 2, 0);
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject.u(v1_7, 0, 0, 2, 0);
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            }
                                            String v1_12 = v9.R0("发私信").r(1).w0(1).P(1000);
                                            if (v1_12 == null) {
                                                v1_12 = v9.q("ImageView").v("发消息").r(1).w0(1).P(1000);
                                            }
                                            if (v1_12 == null) {
                                                v1_12 = v9.q("Button").n0("发消息").r(v6_3).w0(v6_3).P(1000);
                                            }
                                            if (v1_12 == null) {
                                                v1_12 = v9.q("android.widget.TextView").w0(1).n0("私信").w0(1).P(1000);
                                            }
                                            if (v1_12 != null) {
                                                com.yunke.rpa.uni.UiObject.u(v1_12, 0, 0, 2, 0);
                                                com.yunke.helper.task.data.z0.l("跳转完成");
                                                return 1;
                                            } else {
                                                return 0;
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
                            } else {
                                return 0;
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
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void k()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("尝试返回 ... ");
        String v1_3 = com.yunke.rpa.api.By.a;
        if (!com.yunke.rpa.api.By.h(v1_3, 0, 0, 2, 0)) {
            v0_0.c("尝试返回 ... 2222");
            com.yunke.rpa.uni.UiObject v0_3 = v1_3.q("android.widget.Button").v("返回").P(20);
            if (v0_3 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
            }
        } else {
            v0_0.c("尝试返回 ... 1111");
            com.yunke.rpa.uni.UiObject v0_6 = v1_3.q("android.widget.Button").n0("取消").P(20);
            if (v0_6 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_6, 0, 0, 2, 0);
                return;
            }
        }
        return;
    }

    public final boolean l0()
    {
        return com.yunke.helper.script.XhsExtensionGuestScript.B;
    }

    public final boolean u(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        return new kotlin.text.Regex("\\d").containsMatchIn(p3);
    }

    public final boolean u0(int p9)
    {
        if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
            this.E0("正在返回小红书首页，请勿操作");
            int v4 = 0;
            while (v4 <= p9) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                        com.yunke.util.j.a("", "---开始返回首页---");
                        this.k();
                        com.yunke.rpa.api.By.a.P0(3000);
                        v4++;
                    } else {
                        com.yunke.util.j.a("", "----当前已经到达首页-----");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.j.a("", "----当前已经到达首页-----");
            return 1;
        }
    }

    public final Object w0(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.script.XhsExtensionGuestScript$b)) {
            v0_2 = new com.yunke.helper.script.XhsExtensionGuestScript$b(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.XhsExtensionGuestScript$b) p13);
            Object v1_2 = ((com.yunke.helper.script.XhsExtensionGuestScript$b) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.XhsExtensionGuestScript$b) p13).e = (v1_2 - -2147483648);
            }
        }
        Boolean v2_4;
        com.yunke.helper.script.XhsExtensionGuestScript v8_1;
        Boolean v2_1;
        Object v13_8;
        Boolean v2_3;
        Object v13_3 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_3);
            v0_2.a = this;
            v0_2.e = 1;
            v13_3 = com.yunke.helper.script.util.XhsScriptUtil.a.f(v0_2);
            if (v13_3 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v13_3).booleanValue()) {
                    v2_3 = v2_1.E0("正在返回小红书首页，请勿操作");
                    v13_8 = 0;
                    if (v13_8 > 15) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        if (!com.yunke.helper.script.Script.a.h()) {
                            v0_2.a = v2_3;
                            v0_2.b = v13_8;
                            v0_2.e = 2;
                            com.yunke.helper.script.XhsExtensionGuestScript v8_7 = com.yunke.helper.script.util.XhsScriptUtil.a.f(v0_2);
                            if (v8_7 != v1_1) {
                                v2_4 = v13_8;
                                v13_3 = v8_7;
                                v8_1 = v2_3;
                                if (!((Boolean) v13_3).booleanValue()) {
                                    com.yunke.util.LogUtils.a.c("---开始返回首页---");
                                    v8_1.k();
                                    v0_2.a = v8_1;
                                    v0_2.b = v2_4;
                                    v0_2.e = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                                    }
                                } else {
                                    com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                } else {
                    com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.XhsExtensionGuestScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
            } else {
                if (v2_0 == 2) {
                    v2_4 = v0_2.b;
                    v8_1 = ((com.yunke.helper.script.XhsExtensionGuestScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_3);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_4 = v0_2.b;
                        v8_1 = ((com.yunke.helper.script.XhsExtensionGuestScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_3);
                        v13_8 = (v2_4 + 1);
                        v2_3 = v8_1;
                    }
                }
            }
        }
        return v1_1;
    }
}
