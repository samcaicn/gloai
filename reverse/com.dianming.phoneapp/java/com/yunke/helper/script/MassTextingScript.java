package com.yunke.helper.script;
public final class MassTextingScript {
    private static String A;
    private static String B;
    private static java.util.List C;
    private static java.util.HashSet D;
    private static boolean E;
    private static boolean F;
    private static int G;
    public static final int H;
    public static final com.yunke.helper.script.MassTextingScript a;
    private static int b;
    private static java.util.Map c;
    private static java.util.Map d;
    private static java.util.List e;
    private static java.util.List f;
    private static java.util.List g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static final int k;
    private static String l;
    private static boolean m;
    private static String n;
    private static boolean o;
    private static int p;
    private static java.util.List q;
    private static boolean r;
    private static int s;
    private static int t;
    private static boolean u;
    private static boolean v;
    private static int w;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState x;
    private static String y;
    private static java.util.List z;

    static MassTextingScript()
    {
        com.yunke.helper.script.MassTextingScript.a = new com.yunke.helper.script.MassTextingScript();
        com.yunke.helper.script.MassTextingScript.b = -10;
        com.yunke.helper.script.MassTextingScript.c = new java.util.LinkedHashMap();
        com.yunke.helper.script.MassTextingScript.d = new java.util.LinkedHashMap();
        com.yunke.helper.script.MassTextingScript.e = new java.util.ArrayList();
        com.yunke.helper.script.MassTextingScript.f = new java.util.ArrayList();
        com.yunke.helper.script.MassTextingScript.g = new java.util.ArrayList();
        com.yunke.helper.script.MassTextingScript.h = 1;
        com.yunke.helper.script.MassTextingScript.k = 199;
        com.yunke.helper.script.MassTextingScript.l = "";
        com.yunke.helper.script.MassTextingScript.m = 1;
        com.yunke.helper.script.MassTextingScript.n = "";
        com.yunke.helper.script.MassTextingScript.q = new java.util.ArrayList();
        com.yunke.helper.script.MassTextingScript.u = 1;
        com.yunke.helper.script.MassTextingScript.x = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.MassTextingScript.y = "";
        com.yunke.helper.script.MassTextingScript.z = new java.util.ArrayList();
        com.yunke.helper.script.MassTextingScript.A = "";
        com.yunke.helper.script.MassTextingScript.B = "";
        com.yunke.helper.script.MassTextingScript.C = new java.util.ArrayList();
        com.yunke.helper.script.MassTextingScript.H = 8;
        return;
    }

    private MassTextingScript()
    {
        return;
    }

    private final com.yunke.rpa.uni.UiObject A()
    {
        java.util.ListIterator v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1500);
        Object v3_0 = 0;
        java.util.ListIterator v0_1 = com.yunke.rpa.uni.BySelector.G(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
        if (v0_1 != null) {
            java.util.ListIterator v0_2 = v0_1.listIterator(v0_1.size());
            while (v0_2.hasPrevious()) {
                Object v1_3 = v0_2.previous();
                com.yunke.rpa.uni.UiObject v4_1 = ((com.yunke.rpa.uni.UiObject) v1_3);
                java.util.Iterator v5_1 = kotlin.ranges.RangesKt.until(0, v4_1.p());
                if ((!(v5_1 instanceof java.util.Collection)) || (!((java.util.Collection) v5_1).isEmpty())) {
                    java.util.Iterator v5_2 = v5_1.iterator();
                    while (v5_2.hasNext()) {
                        com.yunke.rpa.uni.UiObject v6_9;
                        com.yunke.rpa.uni.UiObject v6_8 = v4_1.o(((kotlin.collections.IntIterator) v5_2).nextInt());
                        if (v6_8 == null) {
                            v6_9 = 0;
                        } else {
                            v6_9 = v6_8.N(com.yunke.rpa.api.By.a.q("android.widget.CheckBox"));
                        }
                        if (v6_9 != null) {
                            v3_0 = v1_3;
                        }
                    }
                }
            }
            return ((com.yunke.rpa.uni.UiObject) v3_0);
        } else {
            return 0;
        }
    }

    private final int B()
    {
        return com.yunke.helper.script.MassTextingScript.d.size();
    }

    private final void B0(java.util.List p5)
    {
        if (!p5.isEmpty()) {
            java.util.HashSet v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
            if ((v0_8 != null) && (v0_8.length() != 0)) {
                java.util.HashSet v0_1 = new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.script.MassTextingScript$setLabels$labelList$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(json, ob…<LabelEntity>>() {}.type)");
                java.util.HashSet v0_2 = ((java.util.List) v0_1);
                if (!v0_2.isEmpty()) {
                    java.util.Set v1_5 = new java.util.ArrayList();
                    java.util.HashSet v0_3 = v0_2.iterator();
                    while (v0_3.hasNext()) {
                        String v2_5 = v0_3.next();
                        if (p5.contains(((com.yunke.helper.task.data.LabelEntity) v2_5).getLabelName())) {
                            v1_5.add(v2_5);
                        }
                    }
                    java.util.ArrayList v5_2 = new java.util.ArrayList();
                    java.util.HashSet v0_5 = v1_5.iterator();
                    while (v0_5.hasNext()) {
                        java.util.Set v1_10 = ((com.yunke.helper.task.data.LabelEntity) v0_5.next()).getLabelFriends();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "it.labelFriends");
                        kotlin.collections.CollectionsKt.addAll(v5_2, v1_10);
                    }
                    com.yunke.helper.script.MassTextingScript.D = new java.util.HashSet(v5_2);
                } else {
                    return;
                }
            }
            return;
        }
        return;
    }

    private final com.yunke.rpa.uni.UiObject C()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        int v1_3 = v0_0.X("com.tencent.mm:id/mim").w0(1).P(1000);
        if (v1_3 == 0) {
            String v2_0;
            String v0_2 = v0_0.q("androidx.recyclerview.widget.RecyclerView").F(5000);
            v1_3 = 0;
            if (v0_2 == null) {
                v2_0 = 0;
            } else {
                v2_0 = Integer.valueOf(v0_2.size());
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
            if (v2_0.intValue() <= 0) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "chooseAllItem 未找到RecyclerView");
            } else {
                int v1_6 = com.yunke.helper.script.Script.a.n();
                String v2_4 = v0_2.size();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("chooseAllItem 找到");
                v3_1.append(v2_4);
                v3_1.append("个RecyclerView，使用第一个");
                com.yunke.util.j.a(v1_6, v3_1.toString());
                return ((com.yunke.rpa.uni.UiObject) v0_2.get(0));
            }
        }
        return v1_3;
    }

    private final String D(com.yunke.rpa.uni.UiObject p3, int p4)
    {
        String v3_8 = p3.o((p4 - 1));
        if (v3_8 != null) {
            String v3_3;
            String v3_1 = v3_8.I(com.yunke.rpa.api.By.a.q("TextView"));
            if (v3_1.size() <= 1) {
                v3_3 = ((com.yunke.rpa.uni.UiObject) v3_1.get(0));
            } else {
                v3_3 = ((com.yunke.rpa.uni.UiObject) v3_1.get(1));
            }
            return String.valueOf(v3_3.getText());
        } else {
            return "";
        }
    }

    private final void E0()
    {
        String v0_3 = com.yunke.common.utils.b0.h("key_group_send_massage_cache", "");
        java.util.Map v2_3 = new java.util.HashMap();
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            String v0_1 = new com.google.gson.Gson().fromJson(v0_3, new com.yunke.helper.script.MassTextingScript$setMassageSendGroupCache$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(string, …>() {\n            }.type)");
            v2_3 = ((java.util.Map) v0_1);
        }
        String v3_4 = ((String) v2_3.get("wxz"));
        com.yunke.common.net.entity.OperationCacheEntity v4_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        if (!android.text.TextUtils.isEmpty(v3_4)) {
            String v3_5 = new com.google.gson.Gson().fromJson(v3_4, com.yunke.common.net.entity.OperationCacheEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "Gson().fromJson(s, Opera…nCacheEntity::class.java)");
            v4_1 = ((com.yunke.common.net.entity.OperationCacheEntity) v3_5);
        }
        v4_1.setAddStartIndex(String.valueOf((com.yunke.helper.script.MassTextingScript.s + com.yunke.helper.script.MassTextingScript.p)));
        String v3_10 = com.yunke.helper.script.Script.a.n();
        String v5_3 = v4_1.getAddStartIndex();
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("index====");
        v8_1.append(v5_3);
        v8_1.append("---");
        v8_1.append(com.yunke.helper.script.MassTextingScript.s);
        v8_1.append("---");
        v8_1.append(com.yunke.helper.script.MassTextingScript.p);
        com.yunke.util.j.a(v3_10, v8_1.toString());
        if (com.yunke.helper.script.MassTextingScript.f.isEmpty()) {
            v4_1.setmSendList(kotlin.collections.CollectionsKt.emptyList());
        } else {
            v4_1.setmSendList(com.yunke.helper.script.MassTextingScript.f);
        }
        v2_3.put("wxz", new com.google.gson.Gson().toJson(v4_1));
        com.yunke.common.utils.b0.s("key_group_send_massage_cache", new com.google.gson.Gson().toJson(v2_3));
        return;
    }

    private final int F()
    {
        if (!com.yunke.helper.script.MassTextingScript.c.isEmpty()) {
            return com.yunke.helper.script.MassTextingScript.c.size();
        } else {
            return 1;
        }
    }

    private final void G(String p4)
    {
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append(com.yunke.helper.script.MassTextingScript.n);
        v1_3.append(p4);
        String v4_4 = v1_3.toString();
        String v0_5 = this.H(v4_4);
        if (v0_5 != null) {
            String v0_1 = v0_5.iterator();
            while (v0_1.hasNext()) {
                StringBuilder v1_2 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.TaskMassTextingFriendSuspendSaveEntity) v1_2).getTaskId(), v4_4)) {
                }
                StringBuilder v1_4 = ((com.yunke.common.net.entity.TaskMassTextingFriendSuspendSaveEntity) v1_2);
                if (v1_4 != null) {
                    String v0_2 = v1_4.getLastFriendMap();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "friendEntity.lastFriendMap");
                    com.yunke.helper.script.MassTextingScript.e.addAll(v0_2);
                    String v4_3 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v1_7 = new StringBuilder();
                    v1_7.append("中断取出好友===");
                    v1_7.append(com.yunke.helper.script.MassTextingScript.e);
                    com.yunke.util.j.a(v4_3, v1_7.toString());
                    return;
                }
            }
            v1_2 = 0;
        }
        return;
    }

    private final void G0()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), "time111");
        com.yunke.rpa.api.By.a.P0(1000);
        com.yunke.util.j.a(v0_0.n(), "time2222");
        return;
    }

    private final java.util.List H(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if ((com.yunke.helper.script.MassTextingScript.m) || (!android.text.TextUtils.isEmpty(com.yunke.helper.script.MassTextingScript.n))) {
                java.util.ArrayList v3_2 = com.yunke.common.utils.b0.h("key_mass_texting_friend_name", "");
                if (!android.text.TextUtils.isEmpty(v3_2)) {
                    java.util.ArrayList v3_3 = new com.google.gson.Gson().fromJson(v3_2, new com.yunke.helper.script.MassTextingScript$getLastFriendNameList$friendList$1().getType());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "Gson().fromJson(\n       …() {}.type,\n            )");
                    java.util.ArrayList v3_4 = ((java.util.List) v3_3);
                    if (v3_4.isEmpty()) {
                        return new java.util.ArrayList();
                    } else {
                        return kotlin.collections.CollectionsKt.toMutableList(v3_4);
                    }
                } else {
                    return new java.util.ArrayList();
                }
            } else {
                return new java.util.ArrayList();
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    private final boolean H0(String p14, boolean p15, int p16, int p17, boolean p18)
    {
        if (p14.length() != 0) {
            int v1_5 = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.replace$default(p14, "，", ",", 0, 4, 0), new String[] {","}), 0, 0, 6, 0);
            if (!v1_5.isEmpty()) {
                com.yunke.helper.script.MassTextingScript.g.addAll(v1_5);
                int v0_22 = com.yunke.rpa.api.By.a;
                v0_22.P0(1000);
                String v2_11 = v0_22.q("EditText").n0("搜索").P(5000);
                if (v2_11 != null) {
                    v2_11.s();
                    String v2_12 = com.yunke.helper.script.Script.a;
                    com.yunke.util.j.a(v2_12.n(), "输入框点击");
                    v0_22.P0(2000);
                    int v3_14 = v0_22.q("android.widget.ScrollView").w0(1).P(2000);
                    if (v3_14 != 0) {
                        int v0_25 = v3_14.N(v0_22.q("android.view.ViewGroup").w0(1));
                        if (v0_25 != 0) {
                            int v3_15 = v0_25.p();
                            if (v3_15 >= 1) {
                                StringBuilder v4_9 = v1_5;
                                boolean v5_8 = v2_12.n();
                                int v9_5 = new StringBuilder();
                                v9_5.append("group==");
                                v9_5.append(v3_15);
                                v9_5.append("==标签");
                                v9_5.append(p14);
                                com.yunke.util.j.a(v5_8, v9_5.toString());
                                int v14_9 = new java.util.ArrayList();
                                boolean v5_9 = v4_9.size();
                                int v7_1 = 0;
                                while (v7_1 < v5_9) {
                                    if (!this.h()) {
                                        int v9_2 = 0;
                                        while (v9_2 < v3_15) {
                                            int v10_1 = v0_25.o(v9_2);
                                            if (v10_1 != 0) {
                                                int v10_2 = v10_1.N(com.yunke.rpa.api.By.a.q("TextView"));
                                                if (v10_2 != 0) {
                                                    int v10_3 = v10_2.Q0();
                                                    if ((v10_3.length() != 0) && (this.W(v10_3, ((String) v4_9.get(v7_1)), p15))) {
                                                        v14_9.add(v10_3);
                                                    }
                                                }
                                            }
                                            v9_2++;
                                        }
                                        v7_1++;
                                    } else {
                                        return 0;
                                    }
                                }
                                com.yunke.helper.script.MassTextingScript.z = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.distinct(v14_9));
                                int v14_13 = com.yunke.helper.script.Script.a.n();
                                int v3_17 = new StringBuilder();
                                v3_17.append("标签数量-----");
                                v3_17.append(com.yunke.helper.script.MassTextingScript.z);
                                v3_17.append("---");
                                com.yunke.util.j.a(v14_13, v3_17.toString());
                                if (com.yunke.helper.script.MassTextingScript.z.size() != 0) {
                                    int v14_4 = com.yunke.helper.script.MassTextingScript.z.size();
                                    int v9_0 = 0;
                                    int v10_0 = 0;
                                    while (v9_0 < v14_4) {
                                        if (!this.h()) {
                                            com.yunke.helper.script.MassTextingScript.A = "";
                                            this.r();
                                            int v0_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                            int v3_1 = com.yunke.helper.script.MassTextingScript.z.get(v9_0);
                                            StringBuilder v4_1 = new StringBuilder();
                                            v4_1.append("进入");
                                            v4_1.append(v3_1);
                                            v4_1.append("标签下选择好友");
                                            v0_6.f(v4_1.toString());
                                            int v1_3 = this.l(((String) com.yunke.helper.script.MassTextingScript.z.get(v9_0)), p15, p16, p17, p18);
                                            int v0_12 = com.yunke.helper.script.Script.a.n();
                                            int v3_6 = com.yunke.helper.script.MassTextingScript.z.size();
                                            StringBuilder v4_5 = new StringBuilder();
                                            v4_5.append("标签");
                                            v4_5.append(p18);
                                            v4_5.append("---");
                                            v4_5.append(v1_3);
                                            v4_5.append("---");
                                            v4_5.append(com.yunke.helper.script.MassTextingScript.i);
                                            v4_5.append("---");
                                            v4_5.append(v3_6);
                                            com.yunke.util.j.a(v0_12, v4_5.toString());
                                            if ((!p18) || ((v1_3 == 0) || (!com.yunke.helper.script.MassTextingScript.i))) {
                                                if (v1_3 != 0) {
                                                    v10_0 = 1;
                                                }
                                                if (v9_0 != (com.yunke.helper.script.MassTextingScript.z.size() - 1)) {
                                                    int v0_17 = com.yunke.helper.script.MassTextingScript.b;
                                                    if ((v0_17 > 0) || (v0_17 <= -10)) {
                                                        v9_0++;
                                                    }
                                                }
                                                return v10_0;
                                            } else {
                                                return 1;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    }
                                    return 0;
                                } else {
                                    return 0;
                                }
                            } else {
                                int v0_19 = v2_12.n();
                                String v2_5 = new StringBuilder();
                                v2_5.append("标签面板chip容器空=账号标签不足两行微信不暴露chip节点，转搜索链路 queryMsg=");
                                v2_5.append(p14);
                                com.yunke.util.j.a(v0_19, v2_5.toString());
                                return this.s0(v1_5, p15, p16, p17, p18);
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

    private final boolean I0(String p15)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), "startBatchLocality 开始执行");
        int v2_0 = 0;
        if (p15.length() != 0) {
            String v1_0 = com.blankj.utilcode.util.n0.k(p15, "divideIntoSeveralBatches");
            int v3_1 = com.blankj.utilcode.util.n0.k(p15, "numberOfPeoplePerBatch");
            int v4_1 = com.blankj.utilcode.util.n0.w(p15, "taskKey");
            if (v4_1 == 0) {
                v4_1 = "";
            }
            String v0_15 = v0_0.n();
            int v5_9 = new StringBuilder();
            v5_9.append("startBatchLocality 参数：divideIntoSeveralBatches=");
            v5_9.append(v1_0);
            v5_9.append(", numberOfPeoplePerBatch=");
            v5_9.append(v3_1);
            v5_9.append(", taskKey=");
            v5_9.append(v4_1);
            com.yunke.util.j.a(v0_15, v5_9.toString());
            String v0_10 = 0;
            int v5_0 = 0;
            while (v0_10 < v1_0) {
                com.yunke.helper.script.MassTextingScript.j = 0;
                StringBuilder v6_5 = com.yunke.helper.script.Script.a;
                int v7_0 = v6_5.n();
                int v8 = (v0_10 + 1);
                String v9_7 = new StringBuilder();
                v9_7.append("startBatchLocality 分批发送循环，第");
                v9_7.append(v8);
                v9_7.append("批/共");
                v9_7.append(v1_0);
                v9_7.append("批");
                com.yunke.util.j.a(v7_0, v9_7.toString());
                if (!this.h()) {
                    String v9_9;
                    if (v0_10 == null) {
                        v9_9 = 0;
                    } else {
                        v9_9 = 1;
                    }
                    if (!this.J0(p15, v9_9)) {
                        String v15_14 = v6_5.n();
                        String v1_6 = com.yunke.helper.script.MassTextingScript.c.size();
                        int v4_2 = this.B();
                        StringBuilder v12_1 = new StringBuilder();
                        v12_1.append("startBatchLocality 第");
                        v12_1.append(v8);
                        v12_1.append("批执行失败，当前批次已选择：");
                        v12_1.append(v1_6);
                        v12_1.append("，总已发送：");
                        v12_1.append(v4_2);
                        v12_1.append("，isSclEnd=");
                        v12_1.append(com.yunke.helper.script.MassTextingScript.j);
                        v12_1.append("，isGetChoose=");
                        v12_1.append(com.yunke.helper.script.MassTextingScript.u);
                        com.yunke.util.j.a(v15_14, v12_1.toString());
                        if (!this.h()) {
                            if (!this.P(v0_10, v3_1)) {
                                if (!com.yunke.helper.script.MassTextingScript.u) {
                                    if (!com.yunke.helper.script.MassTextingScript.v) {
                                        com.yunke.util.j.a(v6_5.n(), "startBatchLocality isGetChoose=false，可能是选择好友失败");
                                        v2_0 = v5_0;
                                    } else {
                                        com.yunke.util.j.a(v6_5.n(), "startBatchLocality 无符合好友，按正常结束处理");
                                        v2_0 = 1;
                                    }
                                } else {
                                    com.yunke.util.j.a(v6_5.n(), "startBatchLocality isGetChoose=true，设置isGet=false");
                                }
                                String v15_7 = v6_5.n();
                                String v0_5 = new StringBuilder();
                                v0_5.append("startBatchLocality 第");
                                v0_5.append(v8);
                                v0_5.append("批失败，提前退出循环");
                                com.yunke.util.j.a(v15_7, v0_5.toString());
                                v5_0 = v2_0;
                                break;
                            } else {
                                com.yunke.util.j.a(v6_5.n(), "startBatchLocality 失败情况下也达到人数限制，退出循环");
                                break;
                            }
                        } else {
                            com.yunke.util.j.a(v6_5.n(), "startBatchLocality 检测到中断");
                            return 0;
                        }
                    } else {
                        int v5_1 = v6_5.n();
                        String v9_1 = new StringBuilder();
                        v9_1.append("startBatchLocality 第");
                        v9_1.append(v8);
                        v9_1.append("批执行成功");
                        com.yunke.util.j.a(v5_1, v9_1.toString());
                        this.m0();
                        this.g0(v4_1, 1, 1);
                        this.i0();
                        int v5_2 = v6_5.n();
                        String v9_3 = this.B();
                        boolean v11_2 = new StringBuilder();
                        v11_2.append("startBatchLocality 第");
                        v11_2.append(v8);
                        v11_2.append("批完成后，当前总发送人数：");
                        v11_2.append(v9_3);
                        com.yunke.util.j.a(v5_2, v11_2.toString());
                        if (this.P(v0_10, v3_1)) {
                            com.yunke.util.j.a(v6_5.n(), "startBatchLocality 检测到已达到批次人数限制，提前退出循环");
                            v5_0 = 1;
                            break;
                        }
                        while (!this.h()) {
                            if (this.y0()) {
                                int v5_7 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v6_1 = new StringBuilder();
                                v6_1.append("分批发送while，进行下一个");
                                v6_1.append(v0_10);
                                com.yunke.util.j.a(v5_7, v6_1.toString());
                                v5_0 = 1;
                                v0_10 = v8;
                            }
                        }
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
            String v15_12 = com.yunke.helper.script.Script.a.n();
            String v0_13 = new StringBuilder();
            v0_13.append("startBatchLocality 分批发送循环结束，最终结果：isGet=");
            v0_13.append(v5_0);
            com.yunke.util.j.a(v15_12, v0_13.toString());
            return v5_0;
        } else {
            com.yunke.util.j.a(v0_0.n(), "startBatchLocality taskConfig为空，返回false");
            return 0;
        }
    }

    private final boolean J0(String p11, boolean p12)
    {
        if (p11.length() != 0) {
            boolean v0_4 = com.blankj.utilcode.util.n0.c(p11, "hasImgOrVideo");
            String v1_0 = com.blankj.utilcode.util.n0.w(p11, "type");
            if (v1_0 == null) {
                v1_0 = "";
            }
            int v6 = com.blankj.utilcode.util.n0.k(p11, "firstStart");
            com.yunke.helper.script.MassTextingScript.s = v6;
            int v8 = com.blankj.utilcode.util.n0.k(p11, "endIndex");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始执行任务--分批");
            if ((!v0_4) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "1"))) {
                return this.K0(p11, -10, v6, (kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "1") ^ 1), v8, p12);
            } else {
                return this.L0(p11, p12);
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject K()
    {
        String v0_5 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1).P(2000);
        if (v0_5 != null) {
            String v2_0 = v0_5.p();
            int v3 = 0;
            while (v3 < v2_0) {
                int v5_0;
                com.yunke.rpa.uni.UiObject v4 = v0_5.o(v3);
                if (v4 == null) {
                    v5_0 = 0;
                } else {
                    v5_0 = v4.N(com.yunke.rpa.api.By.a.q("TextView").n0("开始群发"));
                }
                if (v5_0 == 0) {
                    v3++;
                } else {
                    String v0_3 = com.yunke.helper.script.Script.a.n();
                    String v1_3 = new StringBuilder();
                    v1_3.append("list找到开始群发");
                    v1_3.append(v3);
                    com.yunke.util.j.a(v0_3, v1_3.toString());
                    return v4;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean K0(String p12, int p13, int p14, boolean p15, int p16, boolean p17)
    {
        if (p12.length() != 0) {
            boolean v1_6 = com.blankj.utilcode.util.n0.w(p12, "condition");
            if (!v1_6) {
                v1_6 = "";
            }
            String v5 = v1_6;
            com.blankj.utilcode.util.n0.w(p12, "taskKey");
            boolean v1_2 = com.blankj.utilcode.util.n0.w(p12, "isCondition");
            if (!v1_2) {
                v1_2 = "1";
            }
            boolean v4_3;
            boolean v4_2 = com.blankj.utilcode.util.n0.k(p12, "searchType");
            String v10 = com.blankj.utilcode.util.n0.w(p12, "content");
            long v6_4 = com.blankj.utilcode.util.n0.c(p12, "isBatch");
            boolean v12_7 = com.blankj.utilcode.util.n0.k(p12, "numberOfPeoplePerBatch");
            boolean v1_4 = kotlin.jvm.internal.Intrinsics.areEqual(v1_2, "1");
            if (v4_2 != 2) {
                v4_3 = 0;
            } else {
                v4_3 = 1;
            }
            if (v6_4 != 0) {
                p13 = v12_7;
            }
            com.yunke.helper.script.MassTextingScript.b = p13;
            boolean v12_8 = com.yunke.helper.script.Script.a;
            boolean v13_27 = v12_8.n();
            long v6_6 = new StringBuilder();
            v6_6.append("开始执行任务--分批isBatch==");
            v6_6.append(p17);
            com.yunke.util.j.a(v13_27, v6_6.toString());
            if (!p17) {
                if (!this.h()) {
                    if (com.blankj.utilcode.util.h.R("com.tencent.mm")) {
                        if (com.yunke.helper.script.MassTextingScript.m) {
                            com.yunke.util.j.a(v12_8.n(), "准备打开微信");
                            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                            boolean v13_34 = com.yunke.rpa.api.By.a;
                            v13_34.P0(2000);
                            com.yunke.util.j.a(v12_8.n(), "打开微信1");
                            if (!this.h()) {
                                com.yunke.util.j.a(v12_8.n(), "开始检查选择应用弹窗");
                                String v0_20 = com.yunke.helper.script.util.WechatScriptUtil.a;
                                v0_20.W(Integer.valueOf(2));
                                if (!this.h()) {
                                    com.yunke.util.j.a(v12_8.n(), "打开微信2");
                                    if (!v0_20.k()) {
                                        com.yunke.util.j.a(v12_8.n(), "无需选择微信");
                                    } else {
                                        com.yunke.util.j.a(v12_8.n(), "选择微信成功，等待2秒");
                                        v13_34.P0(2000);
                                    }
                                    if (!this.h()) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中");
                                        com.yunke.util.j.a(v12_8.n(), "启动微信完成");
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
                        if (!this.h()) {
                            boolean v13_6 = com.yunke.rpa.api.By.a;
                            v13_6.P0(1000);
                            if (!this.h()) {
                                this.S(0);
                                com.yunke.util.j.a(v12_8.n(), "进行主页判断");
                                if (!this.h()) {
                                    if (!com.yunke.helper.script.util.WechatScriptUtil.a.h0()) {
                                        if (!this.h()) {
                                            if (!this.S(0)) {
                                                com.yunke.util.j.a(v12_8.n(), "不是主页面");
                                            }
                                        } else {
                                            return 0;
                                        }
                                    }
                                    if (!this.h()) {
                                        v13_6.P0(1000);
                                        if (this.u()) {
                                            if (!this.h()) {
                                                if (this.v()) {
                                                    if (!this.h()) {
                                                        if (this.Z()) {
                                                            if (!this.h()) {
                                                                if (this.w()) {
                                                                    if (!this.h()) {
                                                                        if (this.t()) {
                                                                            if (this.h()) {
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
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装微信");
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
            if (this.k(v1_4, v5, v4_3, p14, p16, 0)) {
                if (!this.h()) {
                    com.yunke.rpa.api.By.a.P0(3000);
                    boolean v12_1 = v12_8.n();
                    boolean v13_21 = new StringBuilder();
                    v13_21.append("群发最后一步，标签内容===");
                    v13_21.append(v5);
                    com.yunke.util.j.a(v12_1, v13_21.toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10, "title");
                    return this.v0(v10, p15);
                } else {
                    return 0;
                }
            } else {
                boolean v12_4 = v12_8.n();
                boolean v13_24 = new StringBuilder();
                v13_24.append("群发最后一步失败，标签内容===");
                v13_24.append(v5);
                com.yunke.util.j.a(v12_4, v13_24.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean L0(String p12, boolean p13)
    {
        boolean v0_1 = com.blankj.utilcode.util.n0.c(p12, "isFirstImgAndVideo");
        int v5 = com.blankj.utilcode.util.n0.k(p12, "firstStart");
        int v7 = com.blankj.utilcode.util.n0.k(p12, "endIndex");
        String v1_0 = com.blankj.utilcode.util.n0.w(p12, "content");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始执行任务--分批011");
        if (!v0_1) {
            if (!this.K0(p12, -10, v5, 0, v7, p13)) {
                return 0;
            } else {
                com.yunke.rpa.api.By.a.P0(3000);
                while (!this.h()) {
                    if (this.u0()) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "title");
                        return this.v0(v1_0, 1);
                    }
                }
                return 0;
            }
        } else {
            if (!this.K0(p12, -10, v5, 1, v7, p13)) {
                return 0;
            } else {
                com.yunke.rpa.api.By.a.P0(6000);
                while (!this.h()) {
                    if (this.u0()) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "title");
                        return this.v0(v1_0, 0);
                    }
                }
                return 0;
            }
        }
    }

    private final boolean M(int p3)
    {
        if (p3 <= 0) {
            return 1;
        } else {
            if (this.B() < p3) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private final boolean M0(String p11, int p12, boolean p13, boolean p14)
    {
        if (p11.length() != 0) {
            String v0_3 = com.blankj.utilcode.util.n0.w(p11, "condition");
            if (v0_3 == null) {
                v0_3 = "";
            }
            StringBuilder v2_0 = com.blankj.utilcode.util.n0.w(p11, "isCondition");
            if (v2_0 == null) {
                v2_0 = "1";
            }
            int v4_2;
            int v4_1 = com.blankj.utilcode.util.n0.k(p11, "searchType");
            com.yunke.rpa.uni.UiObject v11_8 = com.blankj.utilcode.util.n0.w(p11, "content");
            StringBuilder v2_4 = kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "1");
            if (v4_1 != 2) {
                v4_2 = 0;
            } else {
                v4_2 = 1;
            }
            com.yunke.helper.script.MassTextingScript.b = p12;
            if (p14 == null) {
                if (com.blankj.utilcode.util.h.R("com.tencent.mm")) {
                    if (com.yunke.helper.script.MassTextingScript.m) {
                        com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                        boolean v12_21 = com.yunke.rpa.api.By.a;
                        v12_21.P0(2000);
                        if (!this.h()) {
                            String v14_6 = com.yunke.helper.script.Script.a;
                            com.yunke.util.j.a(v14_6.n(), "开始检查选择应用弹窗");
                            long v8_1 = com.yunke.helper.script.util.WechatScriptUtil.a;
                            v8_1.W(Integer.valueOf(2));
                            if (!this.h()) {
                                if (!v8_1.k()) {
                                    com.yunke.util.j.a(v14_6.n(), "无需选择微信");
                                } else {
                                    com.yunke.util.j.a(v14_6.n(), "选择微信成功，等待2秒");
                                    v12_21.P0(2000);
                                }
                                if (!this.h()) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中");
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
                    if (!this.h()) {
                        com.yunke.rpa.api.By.a.P0(1000);
                        this.S(1);
                        if (!this.h()) {
                            if (!com.yunke.helper.script.util.WechatScriptUtil.a.h0()) {
                                if (!this.h()) {
                                    if (!this.S(0)) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "不是主页面");
                                    }
                                } else {
                                    return 0;
                                }
                            }
                            if (!this.h()) {
                                if (this.u()) {
                                    if (!this.h()) {
                                        if (this.v()) {
                                            if (!this.h()) {
                                                if (this.Z()) {
                                                    if (!this.h()) {
                                                        if (this.w()) {
                                                            if (!this.h()) {
                                                                if (!this.t()) {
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
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装微信");
                    return 0;
                }
            }
            if (!this.h()) {
                boolean v12_12 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v12_12.n(), "循环开始选择人");
                com.yunke.helper.script.MassTextingScript.j = 0;
                if (this.j(v2_4, v0_3, v4_2)) {
                    if (!this.h()) {
                        String v14_4 = com.yunke.rpa.api.By.a;
                        v14_4.P0(3000);
                        boolean v12_13 = v12_12.n();
                        StringBuilder v2_3 = new StringBuilder();
                        v2_3.append("群发最后一步，标签内容===");
                        v2_3.append(v0_3);
                        com.yunke.util.j.a(v12_13, v2_3.toString());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_8, "title");
                        if (this.c(v11_8, p13)) {
                            if (!this.h()) {
                                com.yunke.rpa.uni.UiObject v11_7 = v14_4.q("Button").n0("发送").w0(1).P(2000);
                                if (v11_7 != null) {
                                    v11_7.p0();
                                }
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

    private final boolean N(int p2)
    {
        if (this.F() <= p2) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean O(int p3)
    {
        if ((p3 <= 0) || (this.F() < p3)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic boolean O0(com.yunke.helper.script.MassTextingScript p0, String p1, boolean p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.N0(p1, p2, p3);
    }

    private final boolean P(int p9, int p10)
    {
        String v9_1 = (p9 + 1);
        int v1 = (v9_1 * p10);
        int v2 = this.B();
        int v3 = 20;
        if (p10 <= 20) {
            v3 = 10;
            if (p10 <= 10) {
                v3 = 5;
                if (p10 < 5) {
                    v3 = 3;
                }
            }
        }
        int v6;
        int v4 = (v1 - v2);
        StringBuilder v5_0 = 0;
        if (v4 <= v3) {
            v6 = 0;
        } else {
            v6 = 1;
        }
        String v7_0 = com.yunke.helper.script.MassTextingScript.D;
        if (v7_0 != null) {
            v5_0 = (v7_0.isEmpty() ^ 1);
        }
        if (v5_0 == null) {
            String v0_2 = com.yunke.helper.script.Script.a.n();
            StringBuilder v5_3 = new StringBuilder();
            v5_3.append("isHasFriend 检查批次完成情况：第");
            v5_3.append(v9_1);
            v5_3.append("批，每批");
            v5_3.append(p10);
            v5_3.append("人，期望总数=");
            v5_3.append(v1);
            v5_3.append("，实际总数=");
            v5_3.append(v2);
            v5_3.append("，差值=");
            v5_3.append(v4);
            v5_3.append("，阈值=");
            v5_3.append(v3);
            v5_3.append("，结果=");
            v5_3.append(v6);
            com.yunke.util.j.a(v0_2, v5_3.toString());
            return v6;
        } else {
            return com.yunke.helper.script.MassTextingScript.j;
        }
    }

    private final boolean P0(boolean p9, String p10)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        String v1_2 = v0_0.n();
        String v2_3 = new StringBuilder();
        v2_3.append("startMassTextingBase 开始执行，isVideo=");
        v2_3.append(p9);
        com.yunke.util.j.a(v1_2, v2_3.toString());
        String v1_1 = com.blankj.utilcode.util.n0.w(p10, "taskKey");
        if (v1_1 == null) {
            v1_1 = "";
        }
        boolean v3_4;
        String v2_0 = v0_0.n();
        boolean v3_1 = new StringBuilder();
        v3_1.append("startMassTextingBase 获取taskKey=");
        v3_1.append(v1_1);
        com.yunke.util.j.a(v2_0, v3_1.toString());
        if (p9 != null) {
            com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 执行视频/图片发送");
            v3_4 = this.S0(p10, p9, 0);
        } else {
            com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 执行文本发送");
            v3_4 = this.M0(p10, -10, p9, 0);
        }
        boolean v4_3 = v0_0.n();
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("startMassTextingBase 执行结果，isGet=");
        v6_1.append(v3_4);
        v6_1.append(", isMax=");
        v6_1.append(com.yunke.helper.script.MassTextingScript.i);
        com.yunke.util.j.a(v4_3, v6_1.toString());
        if (!this.h()) {
            if (!v3_4) {
                com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 发送失败，清空当次选择的好友");
                com.yunke.helper.script.MassTextingScript.C.clear();
            }
            com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 开始推送名字");
            this.g0(v1_1, 0, 0);
            if (com.yunke.helper.script.MassTextingScript.i) {
                com.yunke.util.j.c(v0_0.n(), "循环开始0");
                com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 进入循环模式");
                return this.l0(p9, p10);
            } else {
                if (!v3_4) {
                    com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 失败推送结果");
                    this.h0(v1_1, 0, 0);
                } else {
                    com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 成功推送结果");
                    this.h0(v1_1, 1, 0);
                }
                String v9_8 = v0_0.n();
                String v10_7 = new StringBuilder();
                v10_7.append("startMassTextingBase 执行完成，返回=");
                v10_7.append(v3_4);
                com.yunke.util.j.a(v9_8, v10_7.toString());
                return v3_4;
            }
        } else {
            com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 检测到中断");
            if ((!com.yunke.helper.script.MassTextingScript.i) && (!v3_4)) {
                com.yunke.util.j.a(v0_0.n(), "startMassTextingBase 保存中断状态");
                this.n0(v1_1, 0);
            }
            return 0;
        }
    }

    private final boolean Q(String p4)
    {
        java.util.HashSet v0 = com.yunke.helper.script.MassTextingScript.D;
        int v1 = 0;
        if ((v0 != null) && (v0.contains(p4) == 1)) {
            v1 = 1;
        }
        return (v1 ^ 1);
    }

    public static synthetic boolean R0(com.yunke.helper.script.MassTextingScript p0, String p1, boolean p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.Q0(p1, p2, p3);
    }

    private final boolean S(boolean p32)
    {
        int v0 = 1;
        if (!p32) {
            if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) {
                if (!this.Y()) {
                    int v1_1 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2094938, 0);
                    if ((v1_1 != 0) && (v1_1.length() != 0)) {
                        v0 = 0;
                    }
                    return v0;
                } else {
                    String v3_1 = com.yunke.helper.script.Script.a;
                    com.yunke.util.j.a(v3_1.n(), "top主页面");
                    void v31_1 = this.q0();
                    com.yunke.util.j.a(v3_1.n(), "top滑动1");
                    com.yunke.rpa.api.By v4_2 = com.yunke.rpa.api.By.a;
                    v4_2.P0(1000);
                    void v31_2 = v31_1.q0();
                    com.yunke.util.j.a(v3_1.n(), "top滑动2");
                    v4_2.P0(1000);
                    v31_2.q0();
                    com.yunke.util.j.a(v3_1.n(), "top滑动3");
                    v4_2.P0(1000);
                    return 1;
                }
            } else {
                String v3_4 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v3_4.n(), "主页面");
                void v31_3 = this.q0();
                com.yunke.util.j.a(v3_4.n(), "滑动1");
                com.yunke.rpa.api.By v4_5 = com.yunke.rpa.api.By.a;
                v4_5.P0(1000);
                void v31_4 = v31_3.q0();
                com.yunke.util.j.a(v3_4.n(), "滑动2");
                v4_5.P0(1000);
                v31_4.q0();
                com.yunke.util.j.a(v3_4.n(), "滑动3");
                v4_5.P0(1000);
                return 1;
            }
        } else {
            this.q0();
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动");
            com.yunke.rpa.api.By.a.P0(1000);
            return 1;
        }
    }

    private final boolean S0(String p5, boolean p6, boolean p7)
    {
        if (!this.h()) {
            int v0_3 = com.blankj.utilcode.util.n0.w(p5, "remark");
            String v2 = "";
            if (v0_3 == 0) {
                v0_3 = "";
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "null")) {
                v2 = v0_3;
            }
            if (v2.length() != 0) {
                if (!this.M0(p5, -10, p6, p7)) {
                    return 0;
                } else {
                    com.yunke.rpa.api.By.a.P0(6000);
                    while (!this.h()) {
                        if (this.u0()) {
                            return this.v0(v2, 0);
                        }
                    }
                    return 0;
                }
            } else {
                return this.M0(p5, -10, p6, p7);
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean T(com.yunke.helper.script.MassTextingScript p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.S(p1);
    }

    private final boolean U(String p3)
    {
        if (!com.yunke.helper.script.MassTextingScript.d.isEmpty()) {
            return (com.yunke.helper.script.MassTextingScript.d.containsKey(p3) ^ 1);
        } else {
            return 1;
        }
    }

    private final boolean V(String p5)
    {
        if (!com.yunke.helper.script.MassTextingScript.e.isEmpty()) {
            java.util.Iterator v0_3 = com.yunke.helper.script.MassTextingScript.e;
            int v2 = 0;
            if ((v0_3 == null) || (!v0_3.isEmpty())) {
                java.util.Iterator v0_1 = v0_3.iterator();
                while (v0_1.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_1.next()), p5)) {
                        v2 = 1;
                        break;
                    }
                }
            }
            return (v2 ^ 1);
        } else {
            return 1;
        }
    }

    private final boolean W(String p4, String p5, boolean p6)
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

    private final boolean X(com.yunke.rpa.uni.UiObject p3)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.m(p3, com.yunke.helper.script.MassTextingScript.x);
    }

    private final boolean Y()
    {
        int v0_3 = d3.c.h(com.yunke.helper.UiApp.mContext);
        if ((v0_3 != 0) && (kotlin.text.StringsKt.contains$default(v0_3, "com.tencent.mm", 0, 2, 0))) {
            int v0_2 = d3.c.d(com.yunke.helper.UiApp.mContext);
            String v2_1 = com.yunke.helper.script.Script.a.n();
            String v5_1 = new StringBuilder();
            v5_1.append("getTopComp==");
            v5_1.append(v0_2);
            com.yunke.util.j.a(v2_1, v5_1.toString());
            if (v0_2 != 0) {
                int v0_4 = v0_2.getClassName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "topComp.className");
                if (kotlin.text.StringsKt.contains$default(v0_4, "com.tencent.mm.ui.LauncherUI", 0, 2, 0)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    private final boolean Z()
    {
        String v1_0 = 0;
        if (this.x()) {
            String v0_1 = com.yunke.rpa.api.By.a;
            v0_1.P0(1000);
            this.o0();
            v0_1.P0(1000);
            com.yunke.rpa.uni.UiObject v5_3 = v0_1.q("android.widget.TextView").n0("辅助功能").w0(1).P(1000);
            if (v5_3 == null) {
                this.o0();
                v0_1.P0(1000);
                v5_3 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("android.widget.TextView").n0("其他功能").w0(int v6_1), 0, 1, 0);
            }
            com.yunke.helper.script.Script v10_1 = com.yunke.helper.script.Script.a;
            String v11 = v10_1.n();
            if (v5_3 == null) {
                v1_0 = 1;
            }
            StringBuilder v12_1 = new StringBuilder();
            v12_1.append("通用按钮点击之后findView==");
            v12_1.append(v1_0);
            com.yunke.util.j.a(v11, v12_1.toString());
            if ((v5_3 == null) && (com.yunke.rpa.uni.BySelector.Q(v0_1.q("android.widget.TextView").n0("通知显示内容").w0(v6_1), 0, 1, 0) != null)) {
                v0_1.f();
                v0_1.P0(2000);
                com.yunke.helper.script.MassTextingScript.a.o0();
                v0_1.P0(1000);
                com.yunke.util.j.a(v10_1.n(), "通用按钮点击之后进入了通知内容，下滑下");
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final void a(String p7)
    {
        if ((com.yunke.helper.script.MassTextingScript.d.containsKey(p7)) || (!this.Q(p7))) {
            String v0_11 = com.yunke.helper.script.Script.a.n();
            long v1_1 = new StringBuilder();
            v1_1.append("addAllFriendMap 好友已存在或被屏蔽：");
            v1_1.append(p7);
            com.yunke.util.j.a(v0_11, v1_1.toString());
            return;
        } else {
            com.yunke.helper.script.MassTextingScript.d.put(p7, p7);
            if (!com.yunke.helper.script.MassTextingScript.C.contains(p7)) {
                com.yunke.helper.script.MassTextingScript.C.add(p7);
            }
            String v0_6 = com.yunke.helper.script.Script.a;
            long v1_2 = v0_6.n();
            int v2_2 = com.yunke.helper.script.MassTextingScript.C.size();
            int v3_1 = new StringBuilder();
            v3_1.append("addAllFriendMap 添加好友成功：");
            v3_1.append(p7);
            v3_1.append("，当前总数：");
            v3_1.append(v2_2);
            com.yunke.util.j.a(v1_2, v3_1.toString());
            if (com.yunke.helper.script.MassTextingScript.C.size() > 500) {
                com.yunke.util.j.a(v0_6.n(), "addAllFriendMap 好友数量超过500，处理警告弹窗");
                com.yunke.rpa.uni.UiObject v7_7 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.api.By.Q0(v7_7, 0, 1, 0);
                if (com.yunke.rpa.uni.BySelector.Q(v7_7.V0("群发人数不能超过"), 0, 1, 0) != null) {
                    com.yunke.util.j.a(v0_6.n(), "addAllFriendMap 找到警告弹窗，点击我知道了");
                    com.yunke.rpa.uni.UiObject v7_9 = com.yunke.rpa.uni.BySelector.Q(v7_7.R0("我知道了"), 0, 1, 0);
                    if (v7_9 != null) {
                        v7_9.p0();
                    }
                }
            }
            return;
        }
    }

    private final String a0(com.yunke.rpa.uni.UiObject p5)
    {
        int v0_1 = (p5.p() - 1);
        while (-1 < v0_1) {
            com.yunke.rpa.uni.UiObject v1_1 = p5.o(v0_1);
            if (v1_1 != null) {
                com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
                boolean v3_2 = v1_1.N(v2.q("android.widget.CheckBox"));
                if ((v3_2) && (v3_2.R0())) {
                    String v5_4 = this.k0(v1_1.I(v2.q("android.widget.TextView")));
                    if (v5_4 == null) {
                        v5_4 = "";
                    }
                    return v5_4;
                }
            }
            v0_1--;
        }
        return 0;
    }

    private final boolean b(int p21, int p22, boolean p23)
    {
        void v0_0 = this;
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入addChooseItem");
        do {
            String v1_14 = com.yunke.rpa.api.By.a;
            v1_14.P0(800);
            String v2_3 = 1;
            String v1_5 = v1_14.q("android.widget.ListView").w0(1).P(2000);
            int v3_9 = 0;
            if (v1_5 != null) {
                StringBuilder v4_5 = v1_5.p();
                String v5_1 = 0;
                while (v5_1 < v4_5) {
                    if (!v0_0.h()) {
                        String v7_0;
                        String v6_2 = v1_5.o(v5_1);
                        if (v6_2 == null) {
                            v7_0 = 0;
                        } else {
                            v7_0 = v6_2.N(com.yunke.rpa.api.By.a.q("CheckBox"));
                        }
                        int v16_0;
                        int v18;
                        int v17;
                        if (v7_0 == null) {
                            int v9 = p22;
                            v16_0 = v2_3;
                            v17 = v3_9;
                            v18 = v4_5;
                        } else {
                            String v7_5 = v6_2.I(com.yunke.rpa.api.By.a.q("TextView"));
                            if (v7_5 != null) {
                                String v7_7;
                                if (v7_5.size() <= v2_3) {
                                    v7_7 = ((com.yunke.rpa.uni.UiObject) v7_5.get(v3_9));
                                } else {
                                    v7_7 = ((com.yunke.rpa.uni.UiObject) v7_5.get(v2_3));
                                }
                                String v7_10 = String.valueOf(v7_7.getText());
                                com.yunke.helper.script.Script v8_3 = com.yunke.helper.script.Script.a;
                                int v9_0 = v8_3.n();
                                boolean v11_1 = new StringBuilder();
                                v11_1.append("标签内容列表name===");
                                v11_1.append(v7_10);
                                v11_1.append("---");
                                v11_1.append(com.yunke.helper.script.MassTextingScript.b);
                                v11_1.append("--");
                                v11_1.append(p21);
                                com.yunke.util.j.a(v9_0, v11_1.toString());
                                if (!v0_0.O(p22)) {
                                    boolean v11_4 = v0_0.U(v7_10);
                                    boolean v14 = v0_0.V(v7_10);
                                    v0_0 = v0_0.d(v7_10);
                                    String v15 = v8_3.n();
                                    v16_0 = v2_3;
                                    String v2_22 = this.N(p21);
                                    v17 = v3_9;
                                    int v3_12 = v0_0.Q(v7_10);
                                    v18 = v4_5;
                                    StringBuilder v4_7 = new StringBuilder();
                                    com.yunke.rpa.uni.UiObject v19 = v6_2;
                                    v4_7.append("标签内容列表条件===---");
                                    v4_7.append(v2_22);
                                    v4_7.append("---");
                                    v4_7.append(v11_4);
                                    v4_7.append("---");
                                    v4_7.append(v14);
                                    v4_7.append("---");
                                    v4_7.append(v3_12);
                                    com.yunke.util.j.a(v15, v4_7.toString());
                                    if ((this.N(p21)) && ((v11_4) && ((v14) && (v0_0.Q(v7_10))))) {
                                        v0_0.c0(v5_1);
                                        String v2_4 = v8_3.n();
                                        int v3_1 = new StringBuilder();
                                        v3_1.append("选择name");
                                        v3_1.append(v7_10);
                                        com.yunke.util.j.a(v2_4, v3_1.toString());
                                        v19.p0();
                                        void v0_1 = v0_0.G0();
                                        com.yunke.helper.script.MassTextingScript.b = (com.yunke.helper.script.MassTextingScript.b - 1);
                                        v0_0 = v0_1.a(v7_10);
                                    }
                                    if ((!p23) || (com.yunke.helper.script.MassTextingScript.C.size() <= com.yunke.helper.script.MassTextingScript.k)) {
                                        String v2_9 = com.yunke.helper.script.MassTextingScript.b;
                                        if ((v2_9 > null) || (v2_9 <= -10)) {
                                            if (v5_1 == (v18 - 1)) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.MassTextingScript.A, v7_10)) {
                                                    com.yunke.helper.script.MassTextingScript.j = v17;
                                                    com.yunke.helper.script.MassTextingScript.A = v7_10;
                                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.MassTextingScript.x);
                                                    v0_0 = v0_0.p0(v1_5);
                                                } else {
                                                    com.yunke.helper.script.MassTextingScript.j = v16_0;
                                                    if (com.yunke.helper.script.MassTextingScript.w >= 5) {
                                                    } else {
                                                        v1_5.C0();
                                                        if (!v0_0.X(v1_5)) {
                                                            com.yunke.helper.script.MassTextingScript.w = v17;
                                                            com.yunke.helper.script.MassTextingScript.j = v17;
                                                        } else {
                                                            com.yunke.helper.script.MassTextingScript.w = (com.yunke.helper.script.MassTextingScript.w + 1);
                                                        }
                                                        String v1_8 = v8_3.n();
                                                        StringBuilder v4_3 = new StringBuilder();
                                                        v4_3.append("标签内容点击底部text一样===");
                                                        v4_3.append(v7_10);
                                                        v4_3.append("--");
                                                        v4_3.append(com.yunke.helper.script.MassTextingScript.b);
                                                        v4_3.append("---");
                                                        v4_3.append(com.yunke.helper.script.MassTextingScript.w);
                                                        com.yunke.util.j.a(v1_8, v4_3.toString());
                                                    }
                                                }
                                            }
                                        } else {
                                            return v0_0.n();
                                        }
                                    } else {
                                        com.yunke.helper.script.MassTextingScript.i = v16_0;
                                        String v1_10 = v8_3.n();
                                        int v3_11 = new StringBuilder();
                                        v3_11.append("标签内容列表条件2===isMax");
                                        v3_11.append(com.yunke.helper.script.MassTextingScript.C);
                                        v3_11.append(".size");
                                        com.yunke.util.j.a(v1_10, v3_11.toString());
                                        return v0_0.n();
                                    }
                                } else {
                                    return v0_0.n();
                                }
                            }
                        }
                        v5_1++;
                        v2_3 = v16_0;
                        v3_9 = v17;
                        v4_5 = v18;
                    } else {
                        return v3_9;
                    }
                }
                return v2_3;
            } else {
                return 0;
            }
        } while(!v0_0.e0());
        return v17;
    }

    private final com.yunke.rpa.uni.UiObject b0()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = v0_0.R0("新建群发").P(5000);
        if (v2_0 == null) {
            v2_0 = v0_0.z("新建群发").P(5000);
        }
        String v1_1;
        String v0_2 = com.yunke.helper.script.Script.a.n();
        if (v2_0 != null) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("新建群发获取");
        v3_1.append(v1_1);
        com.yunke.util.j.a(v0_2, v3_1.toString());
        return v2_0;
    }

    private final boolean c(String p3, boolean p4)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入发送页");
        if (!p4) {
            return this.e(p3);
        } else {
            return this.g();
        }
    }

    private final boolean c0(int p5)
    {
        if ((p5 < 4) && (com.yunke.helper.script.MassTextingScript.E)) {
            com.yunke.helper.script.MassTextingScript.E = 0;
            com.yunke.rpa.api.By.a.P0(8000);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "来消息了，等会再点击");
        }
        if ((p5 < 4) && (com.yunke.helper.script.MassTextingScript.E)) {
            this.c0(p5);
        }
        return 1;
    }

    private final void d(String p2)
    {
        if (!com.yunke.helper.script.MassTextingScript.c.containsKey(p2)) {
            com.yunke.helper.script.MassTextingScript.c.put(p2, p2);
        }
        return;
    }

    private final void d0(String p19)
    {
        if (com.yunke.helper.script.MassTextingScript.o) {
            android.app.Application v0_3 = kotlin.collections.CollectionsKt.toMutableList(com.yunke.helper.script.MassTextingScript.C);
            if ((v0_3 != null) && (!v0_3.isEmpty())) {
                com.yunke.helper.script.MassTextingScript.q.size();
                android.content.Intent v1_1 = new android.content.Intent();
                v1_1.putExtra("type", 66);
                Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                v3_2.setType("task_send_friend");
                v3_2.setAssId(p19);
                kotlin.Unit v4_4 = k3.d.A(System.currentTimeMillis());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "timestampToLocalizedDate…stem.currentTimeMillis())");
                v3_2.setStartTime(v4_4);
                kotlin.Unit v4_5 = k3.d.A(System.currentTimeMillis());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "timestampToLocalizedDate…stem.currentTimeMillis())");
                v3_2.setEndTime(v4_5);
                v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v3_2));
                v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
                com.yunke.helper.UiApp.mContext.startService(v1_1);
            }
            return;
        } else {
            return;
        }
    }

    private final boolean e(String p18)
    {
        if (!this.h()) {
            int v1_1 = 1;
            if ((p18 == null) || ((p18.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(p18, "null")))) {
                String v2_2 = com.yunke.helper.script.Script.a.n();
                com.yunke.rpa.api.By v3_3 = new StringBuilder();
                v3_3.append("输入框内容为空");
                v3_3.append(p18);
                v3_3.append("----可能为图片或者视频");
                com.yunke.util.j.a(v2_2, v3_3.toString());
            } else {
                com.yunke.rpa.api.By v3_4 = com.yunke.rpa.api.By.a;
                String v4_8 = com.yunke.rpa.uni.BySelector.Q(v3_4.q("ImageButton").w("更多功能按钮").w0(v1_1), 0, v1_1, 0);
                if (v4_8 != null) {
                    v4_8.p0();
                    v3_4.P0(1500);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击 更多功能按钮");
                }
                com.yunke.helper.script.Script v7_3 = v3_4.q("android.widget.EditText").P(2000);
                if (v7_3 != null) {
                    v7_3.s();
                    v3_4.P0(2000);
                    com.yunke.helper.script.Script v7_5 = v3_4.q("android.widget.EditText").P(2000);
                    if (v7_5 != null) {
                        v7_5.H0(p18);
                        com.yunke.helper.script.Script v7_6 = com.yunke.helper.script.Script.a;
                        com.yunke.helper.ui.windows.Windows v10_0 = v7_6.n();
                        String v11_1 = new StringBuilder();
                        v11_1.append("输入框内容");
                        v11_1.append(p18);
                        com.yunke.util.j.a(v10_0, v11_1.toString());
                        com.yunke.helper.ui.windows.Windows v10_1 = com.yunke.helper.ui.windows.Windows.a;
                        v10_1.d0(0);
                        v3_4.P0(3500);
                        com.yunke.rpa.uni.UiObject v15_0 = v3_4.q("Button").r0("发送").w0(1).P(1500);
                        if (v15_0 == null) {
                            v3_4.P0(3000);
                            v15_0 = v3_4.q("Button").r0("发送").w0(1).P(1500);
                        }
                        if (v15_0 == null) {
                            com.yunke.rpa.uni.UiObject v15_2 = v3_4.q("android.widget.EditText").P(2000);
                            if (v15_2 != null) {
                                v15_2.s();
                                v3_4.P0(2500);
                                String v4_1 = v3_4.q("android.widget.EditText").P(2000);
                                if (v4_1 != null) {
                                    v4_1.H0(p18);
                                    String v4_2 = v7_6.n();
                                    StringBuilder v13_2 = new StringBuilder();
                                    v13_2.append("输入框内容");
                                    v13_2.append(p18);
                                    com.yunke.util.j.a(v4_2, v13_2.toString());
                                    v3_4.P0(3500);
                                    v15_0 = v3_4.q("Button").r0("发送").w0(1).P(1500);
                                    if (v15_0 == null) {
                                        v3_4.P0(3000);
                                        v15_0 = v3_4.q("Button").r0("发送").w0(1).P(1500);
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        }
                        if (v15_0 != null) {
                            com.yunke.util.j.a(v7_6.n(), "发送按钮点击成功");
                            v15_0.p0();
                            v3_4.P0(2000);
                            v10_1.d0(1);
                        } else {
                            v10_1.d0(1);
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean e0()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        int v1_1 = v0_0.n();
        com.yunke.rpa.uni.UiObject v3_10 = new StringBuilder();
        v3_10.append("endName一样");
        v3_10.append(com.yunke.helper.script.MassTextingScript.A);
        com.yunke.util.j.a(v1_1, v3_10.toString());
        com.yunke.helper.script.MassTextingScript.j = 1;
        com.yunke.helper.script.MassTextingScript.A = "";
        com.yunke.rpa.api.By v2_2 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v3_4 = v2_2.q("Button").r0("确定").w0(1).P(100);
        if (v3_4 != null) {
            v3_4.s();
            if (!v3_4.H()) {
                com.yunke.rpa.uni.UiObject v3_8 = v2_2.z("返回").P(100);
                if (v3_8 == null) {
                    v2_2.f();
                } else {
                    v3_8.q0();
                }
            }
            v2_2.P0(1000);
            com.yunke.util.j.a(v0_0.n(), "endName一样");
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean f()
    {
        if (!this.h()) {
            java.util.List v0_1 = com.yunke.rpa.api.By.a;
            String v3_0 = 1;
            int v2_2 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("ImageButton").w("更多功能按钮").w0(1), 0, 1, 0);
            if (v2_2 != 0) {
                v2_2.p0();
                v0_1.P0(1500);
                int v2_3 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "相册", 0, 0, 0, 2000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097134, 0);
                if ((v2_3 != 0) && (v2_3.length() != 0)) {
                    int v4_2 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("TextView").n0("相册").w0(v3_0), 0, v3_0, 0);
                    if (v4_2 != 0) {
                        v4_2.p0();
                    } else {
                        java.util.List v0_4 = com.yunke.rpa.uni.BySelector.G(v0_1.q("TextView").w0(1), 0, 1, 0);
                        if ((v0_4 != null) && (!v0_4.isEmpty())) {
                            int v2_9 = v0_4.size();
                            String v3_1 = "";
                            int v4_0 = 0;
                            while (v4_0 < v2_9) {
                                String v5_2 = ((com.yunke.rpa.uni.UiObject) v0_4.get(v4_0)).getText();
                                String v6_3 = new StringBuilder();
                                v6_3.append(v3_1);
                                v6_3.append(v5_2);
                                v3_1 = v6_3.toString();
                                String v5_4 = com.yunke.helper.script.Script.a.n();
                                String v6_5 = new StringBuilder();
                                v6_5.append("str");
                                v6_5.append(v3_1);
                                com.yunke.util.j.a(v5_4, v6_5.toString());
                                v4_0++;
                            }
                        }
                        return 0;
                    }
                }
                v0_1.P0(1000);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void f0(String p2, boolean p3)
    {
        if (p3) {
            this.g0(p2, p3, 0);
            return;
        } else {
            return;
        }
    }

    private final boolean g()
    {
        boolean v0_0 = this.f();
        if (!this.h()) {
            if (!v0_0) {
                this.f();
            }
            return this.m(1);
        } else {
            return 0;
        }
    }

    private final void g0(String p5, boolean p6, boolean p7)
    {
        this.d0(p5);
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送完成准备进行下一步");
        String v6_8 = com.yunke.helper.script.Script.a.n();
        String v0_0 = com.yunke.helper.script.MassTextingScript.C.size();
        String v1_3 = new StringBuilder();
        v1_3.append("完成发送好友数量postName");
        v1_3.append(v0_0);
        com.yunke.util.j.a(v6_8, v1_3.toString());
        String v6_2 = kotlin.collections.CollectionsKt.toMutableList(com.yunke.helper.script.MassTextingScript.C);
        com.yunke.helper.script.MassTextingScript.C.clear();
        if ((!v6_2.isEmpty()) && (v6_2.size() != 0)) {
            com.yunke.helper.script.MassTextingScript.f.addAll(v6_2);
            if (p7 == null) {
                String v7_2 = new StringBuilder();
                String v0_6 = v6_2.iterator();
                while (v0_6.hasNext()) {
                    v7_2.append(((String) v0_6.next()));
                    v7_2.append("|&|");
                }
                String v7_3 = v7_2.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "sb.toString()");
                if (kotlin.text.StringsKt.endsWith$default(v7_3, "|&|", 0, 2, 0)) {
                    v7_3 = v7_3.substring(0, (v7_3.length() - 3));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                String v6_5 = v6_2.size();
                String v0_15 = new com.yunke.common.net.request.TaskCompleteBody();
                v0_15.setUserId(com.yunke.common.i.d().getUserId());
                v0_15.setTaskKey(p5);
                v0_15.setDoStatus(2);
                v0_15.setRemark(v7_3);
                v0_15.setNum(v6_5);
                com.yunke.common.net.d.with().O0(v0_15).execute();
                String v6_7 = new StringBuilder();
                v6_7.append("上传数据---");
                v6_7.append(v7_3);
                com.yunke.util.LogUtils.a.c(v6_7.toString());
                long v5_5 = com.yunke.helper.script.Script.a.n();
                String v6_11 = new StringBuilder();
                v6_11.append("上传数据===");
                v6_11.append(v7_3);
                com.yunke.util.j.a(v5_5, v6_11.toString());
                this.i0();
                Thread.sleep(1500);
            }
        }
        return;
    }

    private final boolean h()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        String v2_5 = v0_0.n();
        int v3_3 = new StringBuilder();
        v3_3.append("isCheck===");
        v3_3.append(v1);
        com.yunke.util.j.a(v2_5, v3_3.toString());
        if ((v1) && (com.yunke.helper.script.MassTextingScript.G == 0)) {
            this.T0();
            com.yunke.helper.script.MassTextingScript.G = (com.yunke.helper.script.MassTextingScript.G + 1);
            this.h0(com.yunke.helper.script.MassTextingScript.l, 0, com.yunke.helper.script.MassTextingScript.r);
            com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            com.yunke.helper.task.m4.O1();
        }
        return v1;
    }

    private final void h0(String p9, boolean p10, boolean p11)
    {
        if (p10 != 0) {
            com.yunke.rpa.api.By.a.P0(2000);
        }
        int v0_1 = this.B();
        StringBuilder v3_5 = 3;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p9, "4")) {
            if ((!this.h()) && (p10 != 0)) {
                StringBuilder v2_5 = 3;
            } else {
                v2_5 = -1;
            }
            String v4_2 = new com.yunke.common.net.request.TaskCompleteBody();
            v4_2.setUserId(com.yunke.common.i.d().getUserId());
            v4_2.setTaskKey(p9);
            v4_2.setDoStatus(v2_5);
            StringBuilder v2_10 = com.yunke.common.net.d.with().O0(v4_2).execute();
            String v4_4 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_12 = com.yunke.util.GsonUtils.a.d(v2_10.body());
            StringBuilder v5_11 = new StringBuilder();
            v5_11.append("上传数据---");
            v5_11.append(v2_12);
            v5_11.append(p9);
            com.yunke.util.j.a(v4_4, v5_11.toString());
        }
        if (p10 == 0) {
            this.n0(p9, p11);
        } else {
            this.q(p9);
        }
        String v9_3 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v9_3.setType("4");
        v9_3.setCount(1);
        StringBuilder v2_15 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v2_15.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getWechatPlatform());
        v2_15.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.MassTextingScript.a.h()) {
            if (p10 != 0) {
                v3_5 = 1;
            }
        } else {
            v3_5 = 2;
        }
        v2_15.setStatus(v3_5);
        v2_15.setContents(com.yunke.helper.script.MassTextingScript.q);
        v9_3.setInfo(v2_15);
        com.yunke.helper.task.TaskId.putStatsCountModel(v9_3);
        String v9_4 = com.yunke.helper.script.Script.a;
        String v1_12 = v9_4.n();
        StringBuilder v2_18 = com.yunke.helper.script.MassTextingScript.g.size();
        StringBuilder v3_7 = com.yunke.helper.script.MassTextingScript.d.size();
        String v4_10 = new StringBuilder();
        v4_10.append("findTagList===");
        v4_10.append(v2_18);
        v4_10.append("---success===");
        v4_10.append(p10);
        v4_10.append("---isBatch===");
        v4_10.append(p11);
        v4_10.append("---getAllFriendMap===");
        v4_10.append(v3_7);
        com.yunke.util.j.a(v1_12, v4_10.toString());
        String v1_1 = kotlin.collections.CollectionsKt.distinct(com.yunke.helper.script.MassTextingScript.z);
        if (p10 != 0) {
            String v11_4;
            if (p11 == null) {
                String v11_1;
                if (v0_1 <= 0) {
                    v11_1 = "";
                } else {
                    String v11_3 = new StringBuilder();
                    v11_3.append("共发送");
                    v11_3.append(v0_1);
                    v11_3.append("人，");
                    v11_1 = v11_3.toString();
                }
                String v1_2;
                if (v1_1.isEmpty()) {
                    v1_2 = "";
                } else {
                    String v1_3 = v1_1.size();
                    StringBuilder v5_3 = new StringBuilder();
                    v5_3.append("涉及到");
                    v5_3.append(v1_3);
                    v5_3.append("个标签");
                    v1_2 = v5_3.toString();
                }
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("分组发消息完毕。");
                v3_2.append(v11_1);
                v3_2.append(v1_2);
                v11_4 = v3_2.toString();
                String v1_4 = v9_4.n();
                StringBuilder v2_4 = new StringBuilder();
                v2_4.append("分组发消息完毕===");
                v2_4.append(v0_1);
                com.yunke.util.j.a(v1_4, v2_4.toString());
            } else {
                String v11_5;
                if (v0_1 <= 0) {
                    v11_5 = "";
                } else {
                    String v11_7 = new StringBuilder();
                    v11_7.append("共发送");
                    v11_7.append(v0_1);
                    v11_7.append("人，");
                    v11_5 = v11_7.toString();
                }
                String v1_5;
                if (v1_1.isEmpty()) {
                    v1_5 = "";
                } else {
                    String v1_6 = v1_1.size();
                    StringBuilder v5_6 = new StringBuilder();
                    v5_6.append("涉及到");
                    v5_6.append(v1_6);
                    v5_6.append("个标签");
                    v1_5 = v5_6.toString();
                }
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append("分组发消息完毕。");
                v3_4.append(v11_5);
                v3_4.append(v1_5);
                v11_4 = v3_4.toString();
                String v1_7 = v9_4.n();
                StringBuilder v2_7 = new StringBuilder();
                v2_7.append("分组发消息完毕===");
                v2_7.append(v0_1);
                com.yunke.util.j.a(v1_7, v2_7.toString());
            }
            com.yunke.helper.task.data.z0.j(v9_4.n(), v11_4, 0, "", v0_1);
        }
        return;
    }

    private final boolean i(int p19, int p20, boolean p21)
    {
        void v1_0 = this;
        String v0_0 = p20;
        int v5_30 = com.yunke.helper.script.Script.a.n();
        int v6_17 = new StringBuilder();
        v6_17.append("chooseAllItem 开始执行，参数：firstIndex=");
        v6_17.append(p19);
        v6_17.append(", endIndex=");
        v6_17.append(p20);
        v6_17.append(", isNet=");
        v6_17.append(p21);
        com.yunke.util.j.a(v5_30, v6_17.toString());
        com.yunke.rpa.api.By.a.P0(3000);
        do {
            int v5_15 = 1;
            int v6_5 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v6_5.n(), "chooseAllItem 开始查找RecyclerView");
            StringBuilder v8_13 = com.yunke.rpa.api.By.a;
            v8_13.P0(2000);
            String v9_2 = v1_0.C();
            StringBuilder v11_6 = 0;
            if (v9_2 != null) {
                int v12_0 = v9_2.p();
                if (v12_0 <= 3) {
                    v8_13.P0(6000);
                    v9_2 = v1_0.C();
                    if (v9_2 != null) {
                        v12_0 = v9_2.p();
                    } else {
                        com.yunke.util.j.a(v6_5.n(), "chooseAllItem RecyclerView为空，返回false");
                        return 0;
                    }
                }
                int v6_15 = v6_5.n();
                StringBuilder v8_18 = new StringBuilder();
                v8_18.append("chooseAllItem 列表子项数量：");
                v8_18.append(v12_0);
                com.yunke.util.j.a(v6_15, v8_18.toString());
                int v6_14 = 0;
            } else {
                com.yunke.util.j.a(v6_5.n(), "chooseAllItem RecyclerView为空，返回false");
                return 0;
            }
        } while(v6_14 >= v12_0);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "chooseAllItem 执行完成，返回true");
        return 1;
    }

    private final void i0()
    {
        if (com.yunke.helper.script.MassTextingScript.h) {
            com.yunke.helper.utils.WindowConsoleLogUtils v0_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v1_4 = com.yunke.helper.script.Script.a.n();
            int v2_1 = (com.yunke.helper.script.MassTextingScript.d.size() + com.yunke.helper.script.MassTextingScript.e.size());
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("正在执行");
            v3_3.append(v1_4);
            v3_3.append("(已发送");
            v3_3.append(v2_1);
            v3_3.append("人)");
            v0_2.j(v3_3.toString());
        }
        return;
    }

    private final boolean j(boolean p8, String p9, boolean p10)
    {
        return this.k(p8, p9, p10, 0, -1, 1);
    }

    private final boolean k(boolean p17, String p18, boolean p19, int p20, int p21, boolean p22)
    {
        com.yunke.helper.script.Script v7 = com.yunke.helper.script.Script.a;
        String v1_20 = v7.n();
        String v2_13 = new StringBuilder();
        v2_13.append("chooseItem 开始执行，type=");
        v2_13.append(p17);
        v2_13.append(", queryMsg=");
        v2_13.append(p18);
        v2_13.append(", isVague=");
        v2_13.append(p19);
        v2_13.append(", firstIndex=");
        v2_13.append(p20);
        v2_13.append(", endIndex=");
        v2_13.append(p21);
        v2_13.append(", isNet=");
        v2_13.append(p22);
        com.yunke.util.j.a(v1_20, v2_13.toString());
        com.yunke.rpa.api.By v9_3 = com.yunke.rpa.api.By.a;
        v9_3.P0(3000);
        void v16_1 = this.r();
        if (!v16_1.h()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入选择页面");
            String v1_18 = v16_1;
            if ((!p17) || (v1_18.i(p20, p21, p22))) {
                if ((p17) || (v1_18.H0(p18, p19, p20, p21, p22))) {
                    String v1_19 = v7.n();
                    String v2_9 = new StringBuilder();
                    v2_9.append("chooseItem 选择好友条件筛选成功，type=");
                    v2_9.append(p17);
                    com.yunke.util.j.a(v1_19, v2_9.toString());
                } else {
                    com.yunke.helper.script.MassTextingScript.u = 1;
                    String v0_12 = v7.n();
                    String v1_22 = com.yunke.helper.script.MassTextingScript.C.size();
                    String v2_12 = new StringBuilder();
                    v2_12.append("chooseItem 选择标签好友失败，mutableStringList.size=");
                    v2_12.append(v1_22);
                    com.yunke.util.j.a(v0_12, v2_12.toString());
                    if (com.yunke.helper.script.MassTextingScript.C.size() == 0) {
                        com.yunke.util.j.a(v7.n(), "chooseItem mutableStringList为空，返回false");
                        return 0;
                    }
                }
                if (!v16_1.h()) {
                    v9_3.P0(2000);
                    if (com.yunke.rpa.uni.BySelector.Q(v9_3.V0("群发人数不能超过"), 0, 1, 0) != null) {
                        int v3_1 = com.yunke.rpa.uni.BySelector.Q(v9_3.R0("我知道了"), 0, 1, 0);
                        if (v3_1 != 0) {
                            v3_1.p0();
                        }
                    }
                    v9_3.P0(1000);
                    int v3_2 = v7.n();
                    int v14_2 = com.yunke.helper.script.MassTextingScript.C.size();
                    StringBuilder v15_1 = new StringBuilder();
                    v15_1.append("选中");
                    v15_1.append(v14_2);
                    com.yunke.util.j.a(v3_2, v15_1.toString());
                    if (com.yunke.helper.script.MassTextingScript.d.size() > 500) {
                        com.yunke.rpa.api.By.Q0(v9_3, 0, 1, 0);
                        if (com.yunke.rpa.uni.BySelector.Q(v9_3.V0("群发人数不能超过"), 0, 1, 0) != null) {
                            String v1_6 = com.yunke.rpa.uni.BySelector.Q(v9_3.R0("我知道了"), 0, 1, 0);
                            if (v1_6 != null) {
                                v1_6.p0();
                            }
                        }
                    }
                    String v0_4 = v9_3.q("Button").r0("选中").w0(1).P(3000);
                    if (v0_4 != null) {
                        if (!v0_4.isEnabled()) {
                            com.yunke.helper.script.MassTextingScript.u = 0;
                            com.yunke.util.j.a(v7.n(), "chooseItem 选好友按钮不可用，不能点击");
                            return 0;
                        } else {
                            String v1_11 = com.yunke.helper.ui.windows.Windows.a;
                            v1_11.d0(0);
                            com.yunke.helper.script.MassTextingScript.u = 1;
                            v9_3.P0(2000);
                            v0_4.p0();
                            com.yunke.util.j.a(v7.n(), "chooseItem 选好友按钮可用，点击成功");
                            v9_3.P0(3000);
                            v1_11.d0(1);
                            com.yunke.util.j.a(v7.n(), "chooseItem 执行成功");
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.helper.script.MassTextingScript.u = 1;
                com.yunke.util.j.a(v7.n(), "chooseItem 选择全部好友失败");
                return 0;
            }
        } else {
            com.yunke.util.j.a(v7.n(), "chooseItem 检测到中断");
            return 0;
        }
    }

    private final String k0(java.util.List p9)
    {
        com.yunke.rpa.uni.UiObject v0_0 = p9.iterator();
        while (v0_0.hasNext()) {
            com.yunke.rpa.uni.UiObject v1_2 = v0_0.next();
            if (kotlin.text.StringsKt.startsWith$default(((com.yunke.rpa.uni.UiObject) v1_2).Q0(), "标签:", 0, 2, 0)) {
            }
            com.yunke.rpa.uni.UiObject v1_0 = ((com.yunke.rpa.uni.UiObject) v1_2);
            if (v1_0 != null) {
                com.yunke.rpa.uni.UiObject v0_2 = v1_0.l().top;
                int v3_4 = new java.util.ArrayList();
                int v4_1 = p9.iterator();
                while (v4_1.hasNext()) {
                    boolean v5_4 = v4_1.next();
                    int v6_7 = ((com.yunke.rpa.uni.UiObject) v5_4);
                    if ((v6_7 != v1_0) && ((v6_7.Q0().length() > 0) && (v6_7.l().top < v0_2))) {
                        v3_4.add(v5_4);
                    }
                }
                int v3_6;
                com.yunke.rpa.uni.UiObject v0_3 = v3_4.iterator();
                if (v0_3.hasNext()) {
                    v3_6 = v0_3.next();
                    if (v0_3.hasNext()) {
                        int v4_6 = ((com.yunke.rpa.uni.UiObject) v3_6).l().top;
                        do {
                            boolean v5_2 = v0_3.next();
                            int v6_5 = ((com.yunke.rpa.uni.UiObject) v5_2).l().top;
                            if (v4_6 < v6_5) {
                                v3_6 = v5_2;
                                v4_6 = v6_5;
                            }
                        } while(v0_3.hasNext());
                    }
                } else {
                    v3_6 = 0;
                }
                int v3_7 = ((com.yunke.rpa.uni.UiObject) v3_6);
                if (v3_7 != 0) {
                    com.yunke.rpa.uni.UiObject v0_4 = v3_7.Q0();
                    if (v0_4 != null) {
                        return v0_4;
                    }
                }
                String v9_1 = p9.iterator();
                while (v9_1.hasNext()) {
                    com.yunke.rpa.uni.UiObject v0_6 = v9_1.next();
                    int v3_9 = ((com.yunke.rpa.uni.UiObject) v0_6);
                    if ((v3_9 != v1_0) && (v3_9.Q0().length() > 0)) {
                    }
                    com.yunke.rpa.uni.UiObject v0_7 = ((com.yunke.rpa.uni.UiObject) v0_6);
                    if (v0_7 == null) {
                        return 0;
                    } else {
                        return v0_7.Q0();
                    }
                }
                v0_6 = 0;
            } else {
                return 0;
            }
        }
        v1_2 = 0;
    }

    private final boolean l(String p23, boolean p24, int p25, int p26, boolean p27)
    {
        void v0_0 = this;
        boolean v6_16 = 0;
        if (com.yunke.helper.script.MassTextingScript.z.size() != 0) {
            com.yunke.rpa.uni.UiObject v5_0 = com.yunke.rpa.api.By.a;
            String v7_0 = "TextView";
            String v9_2 = 1;
            String v8_7 = v5_0.q("TextView").n0(p23).w0(1).P(2000);
            if (v8_7 == null) {
                v0_0 = this.z();
                v8_7 = v5_0.q("TextView").n0(p23).w0(1).P(2000);
            }
            if (v8_7 != null) {
                v8_7.p0();
                String v8_18 = com.yunke.helper.script.Script.a.n();
                StringBuilder v11_5 = new StringBuilder();
                v11_5.append("标签内容点击text===");
                v11_5.append(p23);
                v11_5.append("---");
                v11_5.append(p25);
                String v12_1 = "----";
                v11_5.append("----");
                v11_5.append(p26);
                v11_5.append("---");
                v11_5.append(com.yunke.helper.script.MassTextingScript.b);
                com.yunke.util.j.a(v8_18, v11_5.toString());
                v5_0.P0(1000);
                com.yunke.rpa.uni.UiObject v5_4 = v5_0.q("android.widget.ListView").w0(1).P(3000);
                if (v5_4 != null) {
                    String v8_16 = v5_4.p();
                    int v10_1 = 0;
                    while (v10_1 < v8_16) {
                        if (!v0_0.h()) {
                            boolean v13_1;
                            StringBuilder v11_7 = v5_4.o(v10_1);
                            if (v11_7 == null) {
                                v13_1 = 0;
                            } else {
                                v13_1 = v11_7.N(com.yunke.rpa.api.By.a.q("CheckBox"));
                            }
                            int v16_0;
                            String v9_4;
                            String v8_12;
                            String v17;
                            if (!v13_1) {
                                p24 = v6_16;
                                v17 = v7_0;
                                v16_0 = v9_2;
                                v9_4 = v8_16;
                                v8_12 = v12_1;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "checkBox为null");
                            } else {
                                String v14_8 = v11_7.I(com.yunke.rpa.api.By.a.q(v7_0));
                                if (v14_8 != null) {
                                    String v14_1;
                                    if (v14_8.size() <= v9_2) {
                                        v14_1 = ((com.yunke.rpa.uni.UiObject) v14_8.get(v6_16));
                                    } else {
                                        v14_1 = ((com.yunke.rpa.uni.UiObject) v14_8.get(v9_2));
                                    }
                                    String v14_4 = String.valueOf(v14_1.getText());
                                    boolean v15_1 = com.yunke.helper.script.Script.a;
                                    p24 = v6_16;
                                    boolean v6_0 = v15_1.n();
                                    v16_0 = v9_2;
                                    v17 = v7_0;
                                    String v7_2 = new StringBuilder();
                                    boolean v23_1 = v11_7;
                                    v7_2.append("标签内容列表name===");
                                    v7_2.append(v14_4);
                                    v7_2.append("---");
                                    v7_2.append(com.yunke.helper.script.MassTextingScript.b);
                                    com.yunke.util.j.a(v6_0, v7_2.toString());
                                    if (!v0_0.O(p26)) {
                                        boolean v6_2 = v0_0.U(v14_4);
                                        String v7_4 = v0_0.V(v14_4);
                                        v0_0 = v0_0.d(v14_4);
                                        String v9_1 = v15_1.n();
                                        StringBuilder v11_1 = v23_1.p();
                                        boolean v23_2 = v7_4;
                                        String v7_5 = v13_1.R0();
                                        int v18 = v13_1;
                                        boolean v13_0 = v0_0.N(p25);
                                        com.yunke.helper.script.Script v19 = v15_1;
                                        boolean v15_2 = v0_0.Q(v14_4);
                                        String v20 = v8_16;
                                        String v8_3 = new StringBuilder();
                                        String v21 = v12_1;
                                        v8_3.append("标签内容列表条件===是否显示===");
                                        v8_3.append(v11_1);
                                        v8_3.append(v7_5);
                                        v8_3.append("-------");
                                        v8_3.append(v13_0);
                                        v8_3.append("---");
                                        v8_3.append(v6_2);
                                        v8_3.append("---");
                                        v8_3.append(v15_2);
                                        com.yunke.util.j.a(v9_1, v8_3.toString());
                                        if ((v0_0.N(p25)) && ((v23_2) && ((v6_2) && (v0_0.Q(v14_4))))) {
                                            v0_0.c0(v10_1);
                                            v18.p0();
                                            boolean v6_4 = v19.n();
                                            String v7_10 = new StringBuilder();
                                            v7_10.append("标签列表选择name===");
                                            v7_10.append(v14_4);
                                            com.yunke.util.j.a(v6_4, v7_10.toString());
                                            void v0_1 = v0_0.G0();
                                            com.yunke.helper.script.MassTextingScript.b = (com.yunke.helper.script.MassTextingScript.b - 1);
                                            v0_0 = v0_1.a(v14_4);
                                            boolean v6_7 = v19.n();
                                            String v7_13 = new StringBuilder();
                                            v7_13.append("标签内容列表选择name===");
                                            v7_13.append(v14_4);
                                            com.yunke.util.j.a(v6_7, v7_13.toString());
                                        }
                                        if ((!p27) || (com.yunke.helper.script.MassTextingScript.C.size() <= com.yunke.helper.script.MassTextingScript.k)) {
                                            boolean v6_10 = com.yunke.helper.script.MassTextingScript.b;
                                            if ((v6_10) || (v6_10 <= -10)) {
                                                if (v10_1 == (v20 - 1)) {
                                                    boolean v6_11 = v19.n();
                                                    StringBuilder v11_3 = new StringBuilder();
                                                    v11_3.append("标签内容列表条件count===");
                                                    v11_3.append(com.yunke.helper.script.MassTextingScript.b);
                                                    v11_3.append("---");
                                                    v11_3.append(com.yunke.helper.script.MassTextingScript.A);
                                                    v11_3.append("---");
                                                    v11_3.append(v14_4);
                                                    com.yunke.util.j.a(v6_11, v11_3.toString());
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.MassTextingScript.A, v14_4)) {
                                                        com.yunke.helper.script.MassTextingScript.j = p24;
                                                        com.yunke.helper.script.MassTextingScript.A = v14_4;
                                                        v0_0 = v0_0.p0(v5_4);
                                                        v0_0.b(p25, p26, p27);
                                                    } else {
                                                        com.yunke.helper.script.MassTextingScript.j = v16_0;
                                                        if (!v0_0.e0()) {
                                                            return p24;
                                                        } else {
                                                            v9_4 = v20;
                                                            v8_12 = v21;
                                                            v10_1++;
                                                            v6_16 = p24;
                                                            v12_1 = v8_12;
                                                            v8_16 = v9_4;
                                                            v9_2 = v16_0;
                                                            v7_0 = v17;
                                                        }
                                                    }
                                                }
                                                boolean v6_14 = v19.n();
                                                String v7_19 = new StringBuilder();
                                                v7_19.append("checkBox不为null");
                                                v7_19.append(v10_1);
                                                v8_12 = v21;
                                                v7_19.append(v8_12);
                                                v9_4 = v20;
                                                v7_19.append(v9_4);
                                                com.yunke.util.j.a(v6_14, v7_19.toString());
                                            } else {
                                                boolean v1_1 = v19.n();
                                                StringBuilder v3_1 = new StringBuilder();
                                                v3_1.append("标签内容列表条件count===");
                                                v3_1.append(com.yunke.helper.script.MassTextingScript.b);
                                                com.yunke.util.j.a(v1_1, v3_1.toString());
                                                return v0_0.n();
                                            }
                                        } else {
                                            com.yunke.helper.script.MassTextingScript.i = v16_0;
                                            boolean v1_3 = v19.n();
                                            StringBuilder v3_3 = new StringBuilder();
                                            v3_3.append("标签内容列表条件1===isMax");
                                            v3_3.append(com.yunke.helper.script.MassTextingScript.C);
                                            v3_3.append(".size");
                                            com.yunke.util.j.a(v1_3, v3_3.toString());
                                            return v0_0.n();
                                        }
                                    } else {
                                        com.yunke.util.j.a(v15_1.n(), "标签内容列表name===结束");
                                        return v0_0.n();
                                    }
                                } else {
                                    p24 = v6_16;
                                    v17 = v7_0;
                                    v16_0 = v9_2;
                                    v9_4 = v8_16;
                                    v8_12 = v12_1;
                                }
                            }
                        } else {
                            return v6_16;
                        }
                    }
                    return v9_2;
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

    private final boolean l0(boolean p14, String p15)
    {
        String v0_1 = com.blankj.utilcode.util.n0.w(p15, "taskKey");
        if (v0_1 == null) {
            v0_1 = "";
        }
        this.m0();
        com.yunke.helper.script.MassTextingScript.i = 0;
        int v2_1 = 0;
        while (!this.h()) {
            v2_1++;
            com.yunke.rpa.api.By.a.P0(3000);
            if (!this.x0()) {
                if (v2_1 > 30) {
                }
            } else {
                this.w0();
            }
            int v2_0 = 0;
            int v4_0 = 1;
            while (v2_0 < 100) {
                if (!this.h()) {
                    com.yunke.helper.script.MassTextingScript.j = 0;
                    String v8_6 = com.yunke.helper.script.Script.a;
                    String v9_0 = v8_6.n();
                    String v10_4 = new StringBuilder();
                    v10_4.append("循环开始----");
                    v10_4.append(v2_0);
                    com.yunke.util.j.c(v9_0, v10_4.toString());
                    if (p14 != null) {
                        if (!this.S0(p15, p14, 1)) {
                            v4_0 = com.yunke.helper.script.MassTextingScript.j;
                            com.yunke.util.j.c(v8_6.n(), "循环开始----02失败");
                        } else {
                            com.yunke.util.j.c(v8_6.n(), "循环开始02");
                            String v8_9 = 0;
                            while (!this.h()) {
                                v8_9++;
                                com.yunke.rpa.api.By.a.P0(5000);
                                if (!this.x0()) {
                                    if (v8_9 <= 30) {
                                        String v10_12 = com.yunke.helper.script.Script.a.n();
                                        String v11_3 = new StringBuilder();
                                        v11_3.append("循环开始----number");
                                        v11_3.append(v8_9);
                                        com.yunke.util.j.c(v10_12, v11_3.toString());
                                    }
                                } else {
                                    this.w0();
                                }
                            }
                            return 0;
                        }
                    } else {
                        if (!this.M0(p15, -10, p14, 1)) {
                            com.yunke.util.j.c(v8_6.n(), "循环开始----01失败");
                            v4_0 = com.yunke.helper.script.MassTextingScript.j;
                        } else {
                            com.yunke.util.j.c(v8_6.n(), "循环开始01");
                            int v4_7 = 0;
                            while (!this.h()) {
                                v4_7++;
                                com.yunke.rpa.api.By.a.P0(3000);
                                if (!this.x0()) {
                                    if (v4_7 <= 30) {
                                        String v8_2 = com.yunke.helper.script.Script.a.n();
                                        String v10_1 = new StringBuilder();
                                        v10_1.append("循环开始----number");
                                        v10_1.append(v4_7);
                                        com.yunke.util.j.c(v8_2, v10_1.toString());
                                    }
                                } else {
                                    this.w0();
                                }
                                v4_0 = 1;
                            }
                            return 0;
                        }
                    }
                    this.m0();
                    this.f0(v0_1, 1);
                    if (com.yunke.helper.script.MassTextingScript.i) {
                        com.yunke.helper.script.MassTextingScript.i = 0;
                        v2_0++;
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "循环开始----跳出");
                        v4_0 = com.yunke.helper.script.MassTextingScript.j;
                        break;
                    }
                } else {
                    return 0;
                }
            }
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "循环开始03");
            this.h0(v0_1, v4_0, 0);
            if (!this.h()) {
                return v4_0;
            } else {
                return 0;
            }
        }
        return 0;
    }

    private final boolean m(int p39)
    {
        int v1_9 = new StringBuilder();
        v1_9.append("----choosePhoto------ Initial count: ");
        com.yunke.rpa.uni.UiObject v2_0 = p39;
        v1_9.append(p39);
        v1_9.append("----");
        com.yunke.util.LogUtils.a.c(v1_9.toString());
        com.yunke.rpa.api.By v0_4 = com.yunke.rpa.api.By.a;
        v0_4.P0(1500);
        int v1_8 = com.yunke.helper.script.util.WechatChattingManager.a.B();
        if (v1_8 == 0) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "choosePhoto------ 没有找到顶部的字体去选择相册----");
            String v13_3 = com.yunke.helper.script.aiimg.ByAi.INSTANCE;
            int v1_12 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v13_3, "图片和视频", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 2088862, 0);
            if ((v1_12 == 0) || (v1_12.length() == 0)) {
                com.yunke.rpa.api.By.Q0(v0_4, 0, 1, 0);
                StringBuilder v14_3 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_3, "getSaveDownFile()");
                com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v13_3, v14_3, 0, 0, 0, 2000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097038, 0);
                com.yunke.rpa.api.By.Q0(v0_4, 0, 1, 0);
            }
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "choosePhoto------ 顶部的字体获取正常，去选择目录----");
            v1_8.p0();
            com.yunke.rpa.api.By.Q0(v0_4, 0, 1, 0);
            int v1_14 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "getSaveDownFile()");
            int v1_4 = v0_4.R0(v1_14).m("TextView").w0(1).P(2000);
            if (v1_4 != 0) {
                v1_4.p0();
            }
            v0_4.P0(1000);
        }
        com.yunke.rpa.api.By v0_3 = v0_4.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(3000);
        if (v0_3 != null) {
            this.s();
            String v7_2 = v0_3.p();
            int v8_0 = 0;
            while (v8_0 < v7_2) {
                com.yunke.rpa.api.By v9_1;
                com.yunke.rpa.api.By v9_0 = v0_3.o(v8_0);
                if (v9_0 == null) {
                    v9_1 = 0;
                } else {
                    v9_1 = v9_0.N(com.yunke.rpa.api.By.a.q("CheckBox"));
                }
                if (v9_1 != null) {
                    boolean v12_3 = com.yunke.helper.script.Script.a.n();
                    String v13_1 = v9_1.n();
                    StringBuilder v14_1 = new StringBuilder();
                    v14_1.append("checkBox.checked() ");
                    v14_1.append(v13_1);
                    com.yunke.util.j.a(v12_3, v14_1.toString());
                    if (!v9_1.n()) {
                        v9_1.p0();
                        com.yunke.rpa.api.By.a.P0(1500);
                        v2_0--;
                    }
                    if (v2_0 <= null) {
                        com.yunke.rpa.api.By v0_5 = com.yunke.rpa.api.By.a;
                        com.yunke.rpa.uni.UiObject v2_5 = v0_5.q("Button").r0("发送").w0(1).P(1500);
                        if (v2_5 != null) {
                            v2_5.p0();
                            v0_5.P0(2000);
                            return 1;
                        } else {
                            return 0;
                        }
                    }
                }
                v8_0++;
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final void m0()
    {
        return;
    }

    private final boolean n()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        String v1_1 = v0_0.n();
        boolean v3_7 = new StringBuilder();
        v3_7.append("标签内容确定===");
        v3_7.append(com.yunke.helper.script.MassTextingScript.b);
        com.yunke.util.j.a(v1_1, v3_7.toString());
        String v1_0 = com.yunke.rpa.api.By.a;
        v1_0.P0(2500);
        boolean v3_3 = v1_0.q("Button").r0("确定").w0(1).P(100);
        if (v3_3) {
            if (!v3_3.isEnabled()) {
                boolean v3_5;
                StringBuilder v2_7 = v1_0.q("Button").r0("确定").w0(1).P(100);
                if (v2_7 == null) {
                    v3_5 = 0;
                } else {
                    v3_5 = v2_7.u0();
                }
                if ((!v3_5) || (!v3_5.isEnabled())) {
                    com.yunke.util.j.a(v0_0.n(), "标签内容确定===isEnabled=false");
                    return 0;
                } else {
                    v2_7.p0();
                    v1_0.P0(1000);
                    String v0_2 = v0_0.n();
                    StringBuilder v2_9 = new StringBuilder();
                    v2_9.append("标签内容确定1111===");
                    v2_9.append(com.yunke.helper.script.MassTextingScript.b);
                    com.yunke.util.j.a(v0_2, v2_9.toString());
                    return 1;
                }
            } else {
                v3_3.p0();
                v1_0.P0(1000);
                String v0_3 = v0_0.n();
                StringBuilder v2_11 = new StringBuilder();
                v2_11.append("标签内容确定1111===");
                v2_11.append(com.yunke.helper.script.MassTextingScript.b);
                com.yunke.util.j.a(v0_3, v2_11.toString());
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final void n0(String p6, boolean p7)
    {
        String v0_3 = com.yunke.helper.script.Script.a.n();
        String v1_7 = new StringBuilder();
        v1_7.append("中断保存完成好友===11111---");
        v1_7.append(p7);
        com.yunke.util.j.a(v0_3, v1_7.toString());
        String v0_2 = new StringBuilder();
        v0_2.append(com.yunke.helper.script.MassTextingScript.n);
        v0_2.append(p6);
        String v6_1 = v0_2.toString();
        java.util.List v7_2 = this.H(v6_1);
        if (v7_2 != null) {
            String v0_4 = v7_2.iterator();
            while (v0_4.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v6_1, ((com.yunke.common.net.entity.TaskMassTextingFriendSuspendSaveEntity) v0_4.next()).getTaskId())) {
                    v0_4.remove();
                    break;
                }
            }
            if ((!com.yunke.helper.script.MassTextingScript.f.isEmpty()) || (!com.yunke.helper.script.MassTextingScript.e.isEmpty())) {
                com.yunke.helper.script.MassTextingScript.f.addAll(com.yunke.helper.script.MassTextingScript.e);
                com.yunke.helper.script.MassTextingScript.f = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.distinct(com.yunke.helper.script.MassTextingScript.f));
                String v0_14 = new com.yunke.common.net.entity.TaskMassTextingFriendSuspendSaveEntity();
                v0_14.setTaskId(v6_1);
                v0_14.setLastFriendMap(com.yunke.helper.script.MassTextingScript.f);
                String v6_4 = com.yunke.helper.script.Script.a.n();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("中断保存完成好友===");
                v3_1.append(com.yunke.helper.script.MassTextingScript.f);
                com.yunke.util.j.a(v6_4, v3_1.toString());
                v7_2.add(v0_14);
                com.yunke.common.utils.b0.s("key_mass_texting_friend_name", new com.google.gson.Gson().toJson(v7_2));
                return;
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "中断保存完成好友===无可保存数据，仅清空旧记录");
                com.yunke.common.utils.b0.s("key_mass_texting_friend_name", new com.google.gson.Gson().toJson(v7_2));
                return;
            }
        } else {
            return;
        }
    }

    private final void o()
    {
        com.yunke.helper.script.MassTextingScript.d.clear();
        return;
    }

    private final void o0()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.M0(v0, 0, 0, 3, 0);
        v0.P0(1000);
        return;
    }

    private final void p()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), "clearAllMap 开始清理所有映射");
        String v1_7 = com.yunke.helper.script.MassTextingScript.D;
        if (v1_7 != null) {
            v1_7.clear();
        }
        this.o();
        com.yunke.helper.script.MassTextingScript.e.clear();
        com.yunke.helper.script.MassTextingScript.f.clear();
        com.yunke.helper.script.MassTextingScript.z.clear();
        com.yunke.helper.script.MassTextingScript.g.clear();
        com.yunke.helper.script.MassTextingScript.C.clear();
        com.yunke.helper.script.MassTextingScript.w = 0;
        com.yunke.util.j.a(v0_0.n(), "clearAllMap 清理完成");
        return;
    }

    private final void p0(com.yunke.rpa.uni.UiObject p3)
    {
        p3.C0();
        com.yunke.rpa.api.By.a.P0(2000);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
        return;
    }

    private final void q0()
    {
        if (!this.h()) {
            int v4 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
            com.yunke.rpa.api.By.a.G0(((int) (((double) (com.blankj.utilcode.util.g1.d() / 10)) * 4620974692658839552)), v4, 100, v4, 500);
            return;
        } else {
            return;
        }
    }

    private final void r()
    {
        com.yunke.helper.script.MassTextingScript.c.clear();
        return;
    }

    private final boolean r0(String p29, boolean p30, int p31, int p32, boolean p33)
    {
        void v0_0 = this;
        int v3_2 = "";
        StringBuilder v6 = "";
        int v4_1 = 0;
        String v5_5 = 0;
        int v7 = 0;
        while (!v0_0.h()) {
            String v8_0 = v0_0.A();
            if (v8_0 != null) {
                int v10_0 = com.yunke.rpa.api.By.a;
                int v12_4 = v8_0.N(v10_0.q("android.widget.TextView").n0("更多联系人").w0(1));
                if (v12_4 == 0) {
                    String v5_1 = v8_0.p();
                    int v10_1 = 0;
                    while (v10_1 < v5_1) {
                        int v19_2;
                        if (!v0_0.h()) {
                            int v21;
                            boolean v20_0;
                            int v12_7 = v8_0.o(v10_1);
                            if (v12_7 != 0) {
                                int v14_3 = com.yunke.rpa.api.By.a;
                                StringBuilder v15_4 = v12_7.N(v14_3.q("android.widget.CheckBox"));
                                if ((v15_4 != null) && (v15_4.R0())) {
                                    int v14_5 = v12_7.I(v14_3.q("android.widget.TextView"));
                                    java.util.Iterator v17_1 = v14_5.iterator();
                                    while(true) {
                                        int v13_0 = 0;
                                        if (!v17_1.hasNext()) {
                                            v20_0 = v3_2;
                                            v19_2 = v4_1;
                                            v21 = v5_1;
                                        } else {
                                            Object v18_0 = v17_1.next();
                                            v20_0 = v3_2;
                                            v19_2 = v4_1;
                                            v21 = v5_1;
                                            if (kotlin.text.StringsKt.startsWith$default(((com.yunke.rpa.uni.UiObject) v18_0).Q0(), "标签:", 0, 2, 0)) {
                                                break;
                                            }
                                            v4_1 = v19_2;
                                            v3_2 = v20_0;
                                            v5_1 = v21;
                                        }
                                        int v13_1 = ((com.yunke.rpa.uni.UiObject) v13_0);
                                        if (v13_1 != 0) {
                                            int v3_3 = v0_0.k0(v14_5);
                                            if (v3_3 != 0) {
                                                String v2_1 = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.removePrefix(v13_1.Q0(), "标签:"), new String[] {","}), 0, 0, 6, 0);
                                                int v4_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_1, 10));
                                                String v2_2 = v2_1.iterator();
                                                while (v2_2.hasNext()) {
                                                    v4_4.add(kotlin.text.StringsKt.trim(((String) v2_2.next())).toString());
                                                }
                                                if (!v4_4.isEmpty()) {
                                                    String v2_4 = v4_4.iterator();
                                                    while (v2_4.hasNext()) {
                                                        if (!com.yunke.helper.script.MassTextingScript.a.W(((String) v2_4.next()), p29, p30)) {
                                                            int v13 = p32;
                                                        } else {
                                                            v0_0 = v0_0.d(v3_3);
                                                            if (!v0_0.O(p32)) {
                                                                if (!v15_4.n()) {
                                                                    if ((!v0_0.N(p31)) || ((!v0_0.U(v3_3)) || ((!v0_0.V(v3_3)) || (!v0_0.Q(v3_3))))) {
                                                                        v4_1 = v19_2;
                                                                    } else {
                                                                        v12_7.p0();
                                                                        void v0_1 = v0_0.G0();
                                                                        com.yunke.helper.script.MassTextingScript.b = (com.yunke.helper.script.MassTextingScript.b - 1);
                                                                        v0_0 = v0_1.a(v3_3);
                                                                        String v2_14 = com.yunke.helper.script.Script.a.n();
                                                                        StringBuilder v15_1 = new StringBuilder();
                                                                        v15_1.append("搜索标签链勾选 name=");
                                                                        v15_1.append(v3_3);
                                                                        v15_1.append(" tags=");
                                                                        v15_1.append(v4_4);
                                                                        v15_1.append(" keyword=");
                                                                        v15_1.append(p29);
                                                                        v15_1.append(" count=");
                                                                        v15_1.append(com.yunke.helper.script.MassTextingScript.b);
                                                                        com.yunke.util.j.a(v2_14, v15_1.toString());
                                                                        v4_1 = 1;
                                                                    }
                                                                    if ((!p33) || (com.yunke.helper.script.MassTextingScript.C.size() <= com.yunke.helper.script.MassTextingScript.k)) {
                                                                        String v2_17 = com.yunke.helper.script.MassTextingScript.b;
                                                                        if ((v2_17 > null) || (v2_17 <= -10)) {
                                                                            v10_1++;
                                                                            v3_2 = v20_0;
                                                                            v5_1 = v21;
                                                                            int v14 = 2500;
                                                                        } else {
                                                                            return v4_1;
                                                                        }
                                                                    } else {
                                                                        com.yunke.helper.script.MassTextingScript.i = 1;
                                                                        String v1_2 = com.yunke.helper.script.Script.a.n();
                                                                        String v2_19 = com.yunke.helper.script.MassTextingScript.C.size();
                                                                        int v3_11 = new StringBuilder();
                                                                        v3_11.append("搜索标签链达到人数上限 isMax mutableStringList=");
                                                                        v3_11.append(v2_19);
                                                                        com.yunke.util.j.a(v1_2, v3_11.toString());
                                                                        return v4_1;
                                                                    }
                                                                } else {
                                                                    String v2_22 = com.yunke.helper.script.Script.a.n();
                                                                    int v4_6 = new StringBuilder();
                                                                    v4_6.append("已勾选 name=");
                                                                    v4_6.append(v3_3);
                                                                    com.yunke.util.j.a(v2_22, v4_6.toString());
                                                                    v4_1 = v19_2;
                                                                }
                                                            } else {
                                                                return v19_2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        v13 = p32;
                                    }
                                    v13_0 = v18_0;
                                } else {
                                    v13 = p32;
                                    v20_0 = v3_2;
                                    v19_2 = v4_1;
                                    v21 = v5_1;
                                }
                            }
                        } else {
                            v19_2 = v4_1;
                        }
                        return v19_2;
                    }
                    v13 = p32;
                    boolean v20_1 = v3_2;
                    int v19_3 = v4_1;
                    String v2_27 = v0_0.a0(v8_0);
                    if (v2_27 == null) {
                        v2_27 = v20_1;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_27, v6)) {
                        v6 = v2_27;
                        v7 = 0;
                    } else {
                        v7++;
                    }
                    if (v7 < 3) {
                        v8_0.C0();
                        com.yunke.rpa.api.By.a.P0(2500);
                        v4_1 = v19_3;
                        v3_2 = v20_1;
                        v5_5 = 0;
                    } else {
                        int v3_21 = com.yunke.helper.script.Script.a.n();
                        int v4_8 = new StringBuilder();
                        v4_8.append("搜索标签链 keyword=");
                        v4_8.append(p29);
                        v4_8.append(" 已滚动到底 bottomName=");
                        v4_8.append(v2_27);
                        com.yunke.util.j.a(v3_21, v4_8.toString());
                        return v19_3;
                    }
                } else {
                    v5_5++;
                    if (v5_5 < 3) {
                        String v8_2 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v11_2 = new StringBuilder();
                        v11_2.append("搜索标签链 keyword=");
                        v11_2.append(p29);
                        v11_2.append(" 发现更多联系人，点击展开");
                        com.yunke.util.j.a(v8_2, v11_2.toString());
                        v12_4.p0();
                        v10_0.P0(2500);
                    } else {
                        String v2_24 = com.yunke.helper.script.Script.a.n();
                        int v3_14 = new StringBuilder();
                        v3_14.append("搜索标签链 keyword=");
                        v3_14.append(p29);
                        v3_14.append(" 更多联系人连续点击无效，退出防死循环");
                        com.yunke.util.j.c(v2_24, v3_14.toString());
                        return v4_1;
                    }
                }
            } else {
                String v2_26 = com.yunke.helper.script.Script.a.n();
                int v3_16 = new StringBuilder();
                v3_16.append("搜索标签链 keyword=");
                v3_16.append(p29);
                v3_16.append(" 当屏无结果列表");
                com.yunke.util.j.a(v2_26, v3_16.toString());
                return v4_1;
            }
        }
        return v4_1;
    }

    private final void s()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_4 = v0.z("未选中,原图,复选框").w0(1).P(-1);
        if (v1_4 != 0) {
            v1_4.s();
            v0.P0(500);
        }
        return;
    }

    private final boolean s0(java.util.List p12, boolean p13, int p14, int p15, boolean p16)
    {
        java.util.Iterator v0 = p12.iterator();
        int v2_0 = 0;
        while (v0.hasNext()) {
            String v6_1 = ((String) v0.next());
            if (!kotlin.text.StringsKt.isBlank(v6_1)) {
                if (!this.h()) {
                    com.yunke.helper.script.MassTextingScript.A = "";
                    this.r();
                    int v3_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    com.yunke.helper.script.MassTextingScript v5_1 = new StringBuilder();
                    v5_1.append("搜索标签链：进入关键词[");
                    v5_1.append(v6_1);
                    v5_1.append("]");
                    v3_5.f(v5_1.toString());
                    int v3_6 = com.yunke.rpa.api.By.a;
                    com.yunke.helper.script.MassTextingScript v5_6 = v3_6.q("EditText").w0(1).P(5000);
                    if (v5_6 != null) {
                        if (v5_6.H0(v6_1)) {
                            v3_6.P0(3000);
                            this.z();
                            v3_6.P0(1000);
                            if (this.r0(v6_1, p13, p14, p15, p16)) {
                                com.yunke.helper.script.MassTextingScript.z.add(v6_1);
                                v2_0 = 1;
                            }
                            if ((!p16) || (!com.yunke.helper.script.MassTextingScript.i)) {
                                int v3_10 = com.yunke.helper.script.MassTextingScript.b;
                                if ((v3_10 <= 0) && (v3_10 > -10)) {
                                    return v2_0;
                                }
                            } else {
                                return 1;
                            }
                        } else {
                            String v12_4 = com.yunke.helper.script.Script.a.n();
                            String v13_7 = new StringBuilder();
                            v13_7.append("搜索标签链：关键词注入失败 keyword=");
                            v13_7.append(v6_1);
                            com.yunke.util.j.c(v12_4, v13_7.toString());
                            return 0;
                        }
                    } else {
                        String v12_1 = com.yunke.helper.script.Script.a.n();
                        String v13_3 = new StringBuilder();
                        v13_3.append("搜索标签链：未找到搜索框 keyword=");
                        v13_3.append(v6_1);
                        com.yunke.util.j.c(v12_1, v13_3.toString());
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
        }
        if (v2_0 == 0) {
            com.yunke.helper.script.MassTextingScript.v = 1;
            String v13_5 = com.yunke.helper.script.Script.a.n();
            String v14_3 = new StringBuilder();
            v14_3.append("搜索标签链全部关键词无符合好友，按正常结束 queryMsg=");
            v14_3.append(p12);
            com.yunke.util.j.a(v13_5, v14_3.toString());
        }
        return 1;
    }

    private final boolean t()
    {
        com.yunke.helper.script.MassTextingScript v0_3;
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入群发助手页面");
        if (!com.yunke.helper.script.MassTextingScript.E) {
            v0_3 = this;
        } else {
            v0_3 = this;
            this.c0(1);
        }
        String v2_0 = com.yunke.rpa.api.By.a;
        StringBuilder v4_20 = v2_0.q("TextView").n0("群发助手").w0(1).P(1000);
        if (v4_20 == null) {
            v2_0.P0(1000);
            v4_20 = v2_0.q("TextView").n0("群发助手").P(1000);
        }
        if (v4_20 == null) {
            String v3_26;
            String v3_25 = v2_0.q("TextView").n0("微信支付").w0(1).P(1000);
            if (v3_25 == null) {
                v3_26 = 0;
            } else {
                String v8_8 = ((v3_25.l().bottom - v3_25.l().top) * 2);
                v2_0.r0(((com.blankj.utilcode.util.g1.i() / 10) * 8), (v3_25.l().top - v8_8));
                StringBuilder v4_34 = com.yunke.helper.script.Script.a.n();
                String v3_29 = (v3_25.l().top - v8_8);
                String v8_10 = new StringBuilder();
                v8_10.append("微信支付---");
                v8_10.append(v3_29);
                com.yunke.util.j.a(v4_34, v8_10.toString());
                v3_26 = kotlin.Unit.INSTANCE;
            }
            if (v3_26 == null) {
                return 0;
            }
        } else {
            v4_20.q0();
            v2_0.P0(1000);
        }
        StringBuilder v4_37 = v2_0.R0("功能介绍").w0(1).P(2000);
        if (v4_37 != null) {
            StringBuilder v13_1 = ((v4_37.l().bottom - v4_37.l().top) * 3);
            v2_0.r0(((com.blankj.utilcode.util.g1.i() / 10) * 8), (v4_37.l().bottom + v13_1));
            long v12_2 = com.yunke.helper.script.Script.a.n();
            StringBuilder v4_2 = (v4_37.l().bottom + v13_1);
            StringBuilder v13_3 = new StringBuilder();
            v13_3.append("功能介绍---");
            v13_3.append(v4_2);
            com.yunke.util.j.a(v12_2, v13_3.toString());
        }
        String v16;
        long v17;
        v2_0.P0(1500);
        StringBuilder v4_6 = v2_0.R0("功能介绍").w0(1).P(2000);
        if (v4_6 == null) {
            v16 = 0;
            v17 = 4615063718147915776;
        } else {
            v16 = 0;
            v17 = 4615063718147915776;
            String v6_1 = (((double) (v4_6.l().bottom - v4_6.l().top)) * 4615063718147915776);
            v2_0.r0(((com.blankj.utilcode.util.g1.i() / 10) * 8), ((int) (((double) v4_6.l().bottom) + v6_1)));
            int v5_7 = com.yunke.helper.script.Script.a.n();
            String v8_3 = (((double) v4_6.l().bottom) + v6_1);
            StringBuilder v4_11 = new StringBuilder();
            v4_11.append("功能介绍---");
            v4_11.append(v8_3);
            com.yunke.util.j.a(v5_7, v4_11.toString());
        }
        v2_0.P0(1500);
        if (v2_0.R0("功能介绍").w0(1).P(1000) != null) {
            String v3_7 = v2_0.q("android.widget.ListView").w0(1).P(1000);
            if (v3_7 != null) {
                StringBuilder v4_15 = v3_7.p();
                int v5_8 = com.yunke.helper.script.Script.a;
                String v6_2 = v5_8.n();
                String v7_1 = new StringBuilder();
                v7_1.append("列表");
                v7_1.append(v4_15);
                com.yunke.util.j.a(v6_2, v7_1.toString());
                if (v4_15 < 3) {
                    String v9_0 = ((double) (v3_7.l().bottom - v3_7.l().top));
                    v2_0.r0(((com.blankj.utilcode.util.g1.i() / 10) * 8), ((int) (((double) v3_7.l().bottom) + (v9_0 * v17))));
                    String v2_1 = v5_8.n();
                    String v3_11 = (((double) v3_7.l().bottom) + (v9_0 * 4614613358185178726));
                    int v5_11 = new StringBuilder();
                    v5_11.append("功能介绍2---");
                    v5_11.append(v3_11);
                    com.yunke.util.j.a(v2_1, v5_11.toString());
                } else {
                    String v2_2 = -1;
                    int v5_12 = v16;
                    while (v5_12 < v4_15) {
                        String v6_9 = v3_7.o(v5_12);
                        if ((v6_9 != null) && (v6_9.N(com.yunke.rpa.api.By.a.R0("停用").w0(1)) != null)) {
                            String v2_4 = com.yunke.helper.script.Script.a.n();
                            String v6_12 = new StringBuilder();
                            v6_12.append("列表---停用---");
                            v6_12.append(v5_12);
                            com.yunke.util.j.a(v2_4, v6_12.toString());
                            v2_2 = v5_12;
                        }
                        if (v2_2 <= null) {
                            v5_12++;
                        } else {
                            String v2_5 = (v2_2 - 2);
                            String v3_13 = v3_7.o(v2_5);
                            if (v3_13 != null) {
                                v3_13.q0();
                            }
                            String v3_15 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v4_23 = new StringBuilder();
                            v4_23.append("列表");
                            v4_23.append(v2_5);
                            com.yunke.util.j.a(v3_15, v4_23.toString());
                            break;
                        }
                    }
                }
            }
        }
        String v2_7 = com.yunke.rpa.api.By.a;
        v2_7.P0(1500);
        String v3_16 = v0_3.b0();
        com.yunke.helper.ui.windows.Windows.a.d0(1);
        if (v3_16 == null) {
            return v16;
        } else {
            StringBuilder v4_26 = v3_16.u0();
            if ((v4_26 == null) || ((v4_26.isClickable() != 1) || (!v4_26.isFocusable()))) {
                v3_16.p0();
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击新建群发模拟点击");
            } else {
                v4_26.p0();
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击新建群发base");
            }
            v2_7.P0(3000);
            return 1;
        }
    }

    private final int t0()
    {
        int v0_1 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("选中").w0(1).P(500);
        if (v0_1 != 0) {
            int v0_2 = v0_1.l();
            if (v0_2 != 0) {
                return v0_2.bottom;
            }
        }
        return com.blankj.utilcode.util.g1.g();
    }

    private final boolean u()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), "clickMy 开始执行");
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面");
        String v2_0 = com.yunke.rpa.api.By.a;
        String v1_2 = v2_0.y(com.yunke.helper.accessibility.n.n0(3));
        if (v1_2 != null) {
            v1_2.p0();
        }
        v2_0.P0(500);
        com.yunke.util.j.a(v0_0.n(), "clickMy 点击底部按钮完成");
        long v4_0 = com.yunke.helper.script.aiimg.ByAi.INSTANCE;
        String v1_5 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v4_0, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2096126, 0);
        if ((v1_5 != null) && (v1_5.length() != 0)) {
            com.yunke.util.j.a(v0_0.n(), "clickMy 未找到“我”按钮");
            if (!this.Y()) {
                com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v4_0, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2095098, 0);
            } else {
                com.yunke.util.j.a(v0_0.n(), "clickMy 检测到已在主页面，返回true");
                return 1;
            }
        } else {
            com.yunke.util.j.a(v0_0.n(), "clickMy 找到“我”按钮，开始点击");
            v2_0.P0(1000);
        }
        com.yunke.util.j.a(v0_0.n(), "clickMy 执行成功");
        return 1;
    }

    private final boolean u0()
    {
        if (!this.h()) {
            String v0_1 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v0_1.n(), "两条信息，等待中");
            com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a;
            v2_1.P0(1500);
            com.yunke.rpa.uni.UiObject v3_4 = v2_1.q("android.widget.ListView").w0(1).P(2000);
            if (v3_4 != null) {
                com.yunke.rpa.uni.UiObject v3_5 = v3_4.o((v3_4.p() - 1));
                if (v3_5 != null) {
                    com.yunke.rpa.uni.UiObject v3_6 = v3_5.N(v2_1.q("android.widget.Button").n0("再发一条"));
                    if (v3_6 != null) {
                        v3_6.p0();
                        v2_1.P0(2000);
                        com.yunke.util.j.a(v0_1.n(), "发送完成部分，等待中");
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

    private final boolean v()
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clickSetting 开始执行");
        com.yunke.helper.ui.windows.Windows.a.d0(0);
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入设置页面");
        int v0_3 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "设置", 0, com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097146, 0);
        com.yunke.rpa.api.By.a.P0(1000);
        if ((v0_3 != 0) && (v0_3.length() != 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean v0(String p7, boolean p8)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        String v1_2 = v0_0.n();
        int v2_3 = new StringBuilder();
        v2_3.append("sendBtn 开始执行，title=");
        v2_3.append(p7);
        v2_3.append(", isVideo=");
        v2_3.append(p8);
        com.yunke.util.j.a(v1_2, v2_3.toString());
        if (!this.h()) {
            com.yunke.util.j.a(v0_0.n(), "sendBtn 开始添加内容");
            if (this.c(p7, p8)) {
                com.yunke.util.j.a(v0_0.n(), "sendBtn 内容添加成功，开始查找发送按钮");
                String v7_8 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(1).P(2000);
                if (v7_8 != null) {
                    v7_8.p0();
                    com.yunke.util.j.a(v0_0.n(), "sendBtn 点击发送按钮完成");
                    com.yunke.helper.script.MassTextingScript.p = (com.yunke.helper.script.MassTextingScript.p + com.yunke.helper.script.MassTextingScript.C.size());
                    String v7_12 = v0_0.n();
                    int v3_4 = com.yunke.helper.script.MassTextingScript.C.size();
                    StringBuilder v4_1 = new StringBuilder();
                    v4_1.append("sendBtn 发送数量统计");
                    v4_1.append(com.yunke.helper.script.MassTextingScript.p);
                    v4_1.append("，本次发送");
                    v4_1.append(v3_4);
                    v4_1.append("人");
                    com.yunke.util.j.a(v7_12, v4_1.toString());
                    if (!this.h()) {
                        com.yunke.util.j.a(v0_0.n(), "sendBtn 执行成功");
                        return 1;
                    } else {
                        com.yunke.util.j.a(v0_0.n(), "sendBtn 发送后检测到中断");
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.helper.script.MassTextingScript.j = 0;
                String v7_16 = v0_0.n();
                String v0_3 = new StringBuilder();
                v0_3.append("sendBtn 添加内容失败，需要移除的===");
                v0_3.append(com.yunke.helper.script.MassTextingScript.C);
                com.yunke.util.j.a(v7_16, v0_3.toString());
                return 0;
            }
        } else {
            com.yunke.util.j.a(v0_0.n(), "sendBtn 检测到中断");
            return 0;
        }
    }

    private final boolean w()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入辅助功能页面");
        void v28_1 = this.o0();
        int v0_4 = com.yunke.rpa.api.By.a;
        v0_4.P0(1000);
        int v3_0 = com.yunke.helper.script.aiimg.ByAi.INSTANCE;
        String v4_1 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v3_0, "辅助功能", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2096126, 0);
        if ((v4_1 != null) && (v4_1.length() != 0)) {
            v28_1.o0();
            v0_4.P0(1000);
            String v4_4 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v3_0, "其他功能", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2096126, 0);
            if ((v4_4 == null) || (v4_4.length() == 0)) {
                v0_4.P0(1000);
            }
            int v3_1 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v3_0, "辅助功能", 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2096126, 0);
            if ((v3_1 != 0) && (v3_1.length() != 0)) {
                return 0;
            } else {
                v0_4.P0(1000);
            }
        } else {
            v0_4.P0(1000);
        }
        return 1;
    }

    private final boolean w0()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), "sendItem 开始执行");
        if (!this.h()) {
            String v1_0 = this.b0();
            if (v1_0 == null) {
                com.yunke.util.j.a(v0_0.n(), "sendItem 未找到新建群发按钮");
                return 0;
            } else {
                com.yunke.util.j.a(v0_0.n(), "sendItem 找到新建群发按钮");
                String v2_1 = v1_0.u0();
                if ((v2_1 == null) || ((v2_1.isClickable() != 1) || (!v2_1.isFocusable()))) {
                    v1_0.p0();
                    com.yunke.util.j.a(v0_0.n(), "点击新建群发模拟点击");
                } else {
                    v2_1.s();
                    com.yunke.util.j.a(v0_0.n(), "点击新建群发base");
                }
                com.yunke.rpa.api.By.a.P0(2500);
                com.yunke.util.j.a(v0_0.n(), "sendItem 执行成功");
                return 1;
            }
        } else {
            com.yunke.util.j.a(v0_0.n(), "sendItem 检测到中断");
            return 0;
        }
    }

    private final boolean x()
    {
        int v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), "clickSettingUse 开始执行");
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入通用页面");
        com.yunke.rpa.api.By v1_0 = com.yunke.rpa.api.By.a;
        v1_0.P0(1000);
        String v4_1 = com.yunke.helper.script.aiimg.ByAi.INSTANCE;
        String v5_1 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v4_1, "通用", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2096126, 0);
        if ((v5_1 != null) && (v5_1.length() != 0)) {
            com.yunke.util.j.a(v0_0.n(), "clickSettingUse 未找到通用按钮，尝试滚动");
            this.o0();
            v1_0.P0(1000);
            int v0_7 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v4_1, "其他功能", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2096126, 0);
            if ((v0_7 != 0) && (v0_7.length() != 0)) {
                int v0_1 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v4_1, "通用", 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2096126, 0);
                if ((v0_1 != 0) && (v0_1.length() != 0)) {
                    return 0;
                } else {
                    v1_0.P0(1000);
                }
            } else {
                v1_0.P0(1000);
            }
        } else {
            com.yunke.util.j.a(v0_0.n(), "clickSettingUse 找到通用按钮，开始点击");
            v1_0.P0(1000);
        }
        return 1;
    }

    private final boolean x0()
    {
        if (!this.h()) {
            String v0_2 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v0_2.n(), "两条信息，等待中");
            com.yunke.rpa.uni.UiObject v2_4 = com.yunke.rpa.api.By.a;
            v2_4.P0(1500);
            com.yunke.rpa.uni.UiObject v3_4 = v2_4.q("android.widget.ListView").w0(1).P(100);
            if (v3_4 != null) {
                com.yunke.rpa.uni.UiObject v3_5 = v3_4.o((v3_4.p() - 1));
                if ((v3_5 != null) && (v3_5.N(v2_4.q("android.widget.Button").n0("再发一条")) != null)) {
                    com.yunke.util.j.a(v0_2.n(), "两条信息，等待中,有再发一条按钮");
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
    }

    private final boolean y()
    {
        com.yunke.rpa.uni.UiObject v0_7 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1).P(1000);
        if ((v0_7 == null) || (v0_7.p() != 5)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到button按钮");
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject v0_4 = v0_7.o(1);
            if (v0_4 != null) {
                v0_4.q0();
            }
            return 1;
        }
    }

    private final boolean y0()
    {
        if (!this.h()) {
            String v0_2 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v0_2.n(), "分批发送完成部分，准备进入新建群发");
            com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a;
            v2_1.P0(6000);
            String v3_1 = this.b0();
            if (v3_1 != null) {
                String v1_0 = v3_1.u0();
                if ((v1_0 == null) || ((v1_0.isClickable() != 1) || (!v1_0.isFocusable()))) {
                    v3_1.p0();
                    com.yunke.util.j.a(v0_2.n(), "点击新建群发模拟点击");
                } else {
                    v1_0.s();
                    com.yunke.util.j.a(v0_2.n(), "点击新建群发base");
                }
                v2_1.P0(2500);
                com.yunke.util.j.a(v0_2.n(), "分批发送完成部分，等待中");
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void z()
    {
        if (this.t0() < ((com.blankj.utilcode.util.g1.g() * 80) / 100)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测到键盘弹出，执行返回收起");
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            v0_1.f();
            v0_1.P0(1000);
            return;
        } else {
            return;
        }
    }

    public final void A0(int p1)
    {
        com.yunke.helper.script.MassTextingScript.s = p1;
        return;
    }

    public final void C0(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.MassTextingScript.q = p2;
        return;
    }

    public final void D0(boolean p1)
    {
        com.yunke.helper.script.MassTextingScript.F = p1;
        return;
    }

    public final int E()
    {
        return com.yunke.helper.script.MassTextingScript.s;
    }

    public final void F0(int p1)
    {
        com.yunke.helper.script.MassTextingScript.t = p1;
        return;
    }

    public final java.util.List I()
    {
        return com.yunke.helper.script.MassTextingScript.q;
    }

    public final int J()
    {
        return com.yunke.helper.script.MassTextingScript.t;
    }

    public final boolean L()
    {
        return com.yunke.helper.script.MassTextingScript.r;
    }

    public final boolean N0(String p9, boolean p10, com.yunke.repository.db.table.AppInstanceModel p11)
    {
        boolean v0_0 = "";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskConfig");
        com.yunke.helper.script.Script v1_1 = com.yunke.helper.script.Script.a;
        int v2_1 = v1_1.n();
        StringBuilder v3_11 = new StringBuilder();
        v3_11.append("startMassTexting 开始执行，showApp=");
        v3_11.append(p10);
        com.yunke.util.j.a(v2_1, v3_11.toString());
        if (com.yunke.helper.util.g.P()) {
            com.yunke.helper.script.MassTextingScript.q.clear();
            com.yunke.helper.script.MassTextingScript.y = "";
            com.yunke.helper.script.MassTextingScript.o = 0;
            com.yunke.helper.script.MassTextingScript.j = 0;
            com.yunke.helper.script.MassTextingScript.i = 0;
            com.yunke.helper.script.MassTextingScript.r = 0;
            com.yunke.helper.script.MassTextingScript.p = 0;
            com.yunke.helper.script.MassTextingScript.G = 0;
            com.yunke.helper.script.MassTextingScript.v = 0;
            com.yunke.helper.script.MassTextingScript.w = 0;
            com.yunke.util.j.a(v1_1.n(), "startMassTexting 初始化完成");
            if (p9.length() != 0) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_MASS_SEND_FRIENDS");
                StringBuilder v3_9 = com.blankj.utilcode.util.n0.w(p9, "taskKey");
                if (v3_9 == null) {
                    v3_9 = "";
                }
                String v4_7 = com.blankj.utilcode.util.n0.w(p9, "content");
                int v5 = 1;
                if ((v4_7 != null) && (!android.text.TextUtils.isEmpty(v4_7))) {
                    String v7_1 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
                    v7_1.setType(1);
                    v7_1.setContent(v4_7);
                    com.yunke.helper.script.MassTextingScript.q.add(v7_1);
                }
                com.yunke.helper.script.MassTextingScript.m = p10;
                if ((p11 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p11.getResult(), "1"))) {
                    com.yunke.helper.script.MassTextingScript.n = p11.getAccount();
                }
                com.yunke.helper.script.MassTextingScript.l = v3_9;
                com.yunke.helper.script.MassTextingScript.h = 1;
                String v11_11 = v1_1.n();
                String v6_6 = new StringBuilder();
                v6_6.append("网络json===taskConfig");
                v6_6.append(p9);
                com.yunke.util.j.a(v11_11, v6_6.toString());
                String v11_13 = com.blankj.utilcode.util.n0.w(p9, "type");
                if (v11_13 != null) {
                    v0_0 = v11_13;
                } else {
                }
                String v11_15 = (kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "1") ^ 1);
                this.p();
                this.G(v3_9);
                this.j0();
                this.i0();
                com.yunke.helper.script.MassTextingScript.o = com.yunke.util.TaskAutoManager.a.k();
                boolean v0_10 = v1_1.n();
                String v4_0 = new StringBuilder();
                v4_0.append("startMassTexting 开始执行核心逻辑，isVideo=");
                v4_0.append(v11_15);
                com.yunke.util.j.a(v0_10, v4_0.toString());
                String v9_1 = this.P0(v11_15, p9);
                String v11_1 = v1_1.n();
                boolean v0_2 = new StringBuilder();
                v0_2.append("startMassTexting 核心逻辑执行完成，isClose=");
                v0_2.append(v9_1);
                com.yunke.util.j.a(v11_1, v0_2.toString());
                this.T0();
                if (v9_1 == null) {
                    if (!com.yunke.helper.script.MassTextingScript.j) {
                        v5 = 0;
                    } else {
                        com.yunke.util.j.a(v1_1.n(), "startMassTexting isSclEnd=true，设置backType=true");
                    }
                } else {
                    com.yunke.util.j.a(v1_1.n(), "startMassTexting isClose=true，设置backType=true");
                }
                if (v9_1 != null) {
                    this.q(v3_9);
                } else {
                    String v9_3 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
                    String v11_5 = v1_1.n();
                    StringBuilder v3_2 = new StringBuilder();
                    v3_2.append("无障碍权限");
                    v3_2.append(v9_3);
                    v3_2.append("---");
                    v3_2.append(com.yunke.helper.script.MassTextingScript.j);
                    com.yunke.util.j.a(v11_5, v3_2.toString());
                }
                if (!this.h()) {
                    if (p10 == null) {
                        com.yunke.util.j.a(v1_1.n(), "startMassTexting showApp=false，执行返回主界面操作");
                        String v9_8 = com.yunke.rpa.api.By.a;
                        v9_8.P0(1000);
                        com.yunke.helper.script.util.WechatScriptUtil.a.h0();
                        v9_8.f();
                    }
                    String v9_9 = v1_1.n();
                    String v10_5 = new StringBuilder();
                    v10_5.append("startMassTexting 执行完成，返回结果=");
                    v10_5.append(v5);
                    com.yunke.util.j.a(v9_9, v10_5.toString());
                    return v5;
                } else {
                    return 0;
                }
            } else {
                com.yunke.util.j.a(v1_1.n(), "startMassTexting taskConfig为空，返回false");
                return 0;
            }
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return 0;
        }
    }

    public final boolean Q0(String p22, boolean p23, java.util.List p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "taskConfig");
        com.yunke.helper.script.Script v5_1 = com.yunke.helper.script.Script.a;
        int v6_1 = v5_1.n();
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("startMassTextingLocality 开始执行，isRefresh=");
        v7_1.append(p23);
        com.yunke.util.j.a(v6_1, v7_1.toString());
        if (com.yunke.helper.util.g.P()) {
            com.yunke.helper.script.MassTextingScript.s = 0;
            com.yunke.helper.script.MassTextingScript.q.clear();
            com.yunke.helper.script.MassTextingScript.y = "";
            com.yunke.helper.script.MassTextingScript.G = 0;
            com.yunke.helper.script.MassTextingScript.p = 0;
            com.yunke.helper.script.MassTextingScript.j = 0;
            com.yunke.helper.script.MassTextingScript.h = p23;
            com.yunke.helper.script.MassTextingScript.u = 1;
            com.yunke.helper.script.MassTextingScript.v = 0;
            com.yunke.helper.script.MassTextingScript.w = 0;
            com.yunke.helper.script.MassTextingScript.m = 1;
            void v1_1 = this.p().i0();
            if (p24 != null) {
                if (!p24.isEmpty()) {
                    com.yunke.helper.script.MassTextingScript.e.addAll(p24);
                    StringBuilder v7_22 = v5_1.n();
                    String v3_7 = com.yunke.util.GsonUtils.a.d(p24);
                    String v8_3 = new StringBuilder();
                    v8_3.append("本地任务，上次中断好友");
                    v8_3.append(v3_7);
                    com.yunke.util.j.a(v7_22, v8_3.toString());
                } else {
                }
            }
            com.yunke.helper.script.MassTextingScript.i = 0;
            com.yunke.util.j.a(v5_1.n(), "startMassTextingLocality 初始化完成");
            if (p22.length() != 0) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_MASS_SEND_FRIENDS");
                String v3_12 = v5_1.n();
                StringBuilder v7_26 = new StringBuilder();
                v7_26.append("本地json===taskConfig");
                v7_26.append(p22);
                com.yunke.util.j.a(v3_12, v7_26.toString());
                v1_1.j0();
                String v3_14 = com.blankj.utilcode.util.n0.c(p22, "isBatch");
                com.yunke.helper.script.MassTextingScript.r = v3_14;
                StringBuilder v7_29 = com.blankj.utilcode.util.n0.c(p22, "isShield");
                String v8_6 = com.blankj.utilcode.util.n0.w(p22, "taskKey");
                if (v8_6 == null) {
                    v8_6 = "";
                }
                String v9_10 = v5_1.n();
                String v10_5 = new StringBuilder();
                v10_5.append("startMassTextingLocality 参数解析：isBatch=");
                v10_5.append(v3_14);
                v10_5.append(", isShield=");
                v10_5.append(v7_29);
                v10_5.append(", taskKey=");
                v10_5.append(v8_6);
                com.yunke.util.j.a(v9_10, v10_5.toString());
                String v9_1 = com.blankj.utilcode.util.n0.w(p22, "content");
                if ((v9_1 != null) && (!android.text.TextUtils.isEmpty(v9_1))) {
                    String v11_2 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
                    v11_2.setType(1);
                    v11_2.setContent(v9_1);
                    com.yunke.helper.script.MassTextingScript.q.add(v11_2);
                }
                com.yunke.helper.script.MassTextingScript.l = v8_6;
                com.yunke.helper.script.MassTextingScript.h = com.blankj.utilcode.util.n0.c(p22, "isRefreshTitle");
                if (v7_29 != null) {
                    String v9_4;
                    StringBuilder v7_3 = com.blankj.utilcode.util.n0.w(p22, "condition");
                    if (v7_3 != null) {
                        v9_4 = v7_3;
                    } else {
                        v9_4 = "";
                    }
                    String v4_1 = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.replace$default(v9_4, "，", ",", 0, 4, 0), new String[] {","}), 0, 0, 6, 0);
                    com.yunke.helper.script.MassTextingScript.g.addAll(v4_1);
                    v1_1 = v1_1.B0(v4_1);
                }
                if (!v1_1.h()) {
                    com.yunke.rpa.api.By v0_1;
                    String v4_3 = v5_1.n();
                    StringBuilder v7_6 = new StringBuilder();
                    v7_6.append("startMassTextingLocality 开始执行发送逻辑，isBatch=");
                    v7_6.append(v3_14);
                    com.yunke.util.j.a(v4_3, v7_6.toString());
                    if (v3_14 == null) {
                        com.yunke.util.j.a(v5_1.n(), "startMassTextingLocality 执行不分批发送");
                        v0_1 = v1_1.J0(p22, 0);
                    } else {
                        com.yunke.util.j.a(v5_1.n(), "startMassTextingLocality 执行分批发送");
                        v0_1 = this.I0(p22);
                    }
                    if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().mTaskKey)) || (kotlin.jvm.internal.Intrinsics.areEqual("4", com.yunke.helper.script.MassTextingScript.l))) {
                        v1_1 = v1_1.E0();
                    }
                    if ((v0_1 != null) && (v3_14 == null)) {
                        v1_1 = v1_1.g0(v8_6, 1, 1);
                    }
                    String v2_0 = v5_1.n();
                    String v4_12 = com.yunke.helper.script.MassTextingScript.d.size();
                    StringBuilder v7_13 = new StringBuilder();
                    v7_13.append("完成发送好友数量start");
                    v7_13.append(v4_12);
                    com.yunke.util.j.a(v2_0, v7_13.toString());
                    if (!v1_1.h()) {
                        void v1_2 = v1_1.h0(v8_6, v0_1, v3_14);
                        String v2_3 = v5_1.n();
                        String v4_15 = com.yunke.helper.script.MassTextingScript.d.size();
                        StringBuilder v7_16 = new StringBuilder();
                        v7_16.append("完成发送好友数量");
                        v7_16.append(v4_15);
                        com.yunke.util.j.a(v2_3, v7_16.toString());
                        v1_2.T0();
                        if (v0_1 != null) {
                            v1_2.q(v8_6);
                        } else {
                            String v2_5 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
                            String v4_17 = v5_1.n();
                            StringBuilder v7_19 = new StringBuilder();
                            v7_19.append("无障碍权限");
                            v7_19.append(v2_5);
                            com.yunke.util.j.a(v4_17, v7_19.toString());
                            if (!com.yunke.helper.script.MassTextingScript.j) {
                                v1_2.n0(v8_6, v3_14);
                            }
                        }
                        com.yunke.helper.task.m4.O1();
                        String v2_8 = v5_1.n();
                        String v3_1 = new StringBuilder();
                        v3_1.append("startMassTextingLocality 执行完成，返回结果=");
                        v3_1.append(v0_1);
                        com.yunke.util.j.a(v2_8, v3_1.toString());
                        return v0_1;
                    } else {
                        com.yunke.rpa.api.By.a.P0(1000);
                        v1_1.T0();
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.util.j.a(v5_1.n(), "startMassTextingLocality taskConfig为空，返回false");
                return 0;
            }
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return 0;
        }
    }

    public final boolean R()
    {
        return com.yunke.helper.script.MassTextingScript.F;
    }

    public final void T0()
    {
        com.yunke.helper.UiApp.isNotification = 0;
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public final void j0()
    {
        com.yunke.helper.UiApp.isNotification = 1;
        if (!org.greenrobot.eventbus.EventBus.getDefault().isRegistered(this)) {
            org.greenrobot.eventbus.EventBus.getDefault().register(this);
        }
        return;
    }

    public final void onEvent(com.yunke.common.event.AccServiceNotificationEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        com.yunke.helper.script.MassTextingScript.E = 1;
        com.yunke.util.j.a("群发助手消息通知", "通知来了");
        return;
    }

    public final void q(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskId");
        android.app.Application v1_2 = new StringBuilder();
        v1_2.append(com.yunke.helper.script.MassTextingScript.n);
        v1_2.append(p6);
        String v0_7 = v1_2.toString();
        android.app.Application v1_0 = this.H(v0_7);
        if (v1_0 != null) {
            String v2_0 = v1_0.iterator();
            while (v2_0.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_7, ((com.yunke.common.net.entity.TaskMassTextingFriendSuspendSaveEntity) v2_0.next()).getTaskId())) {
                    v2_0.remove();
                    String v2_2 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v3_6 = new StringBuilder();
                    v3_6.append("完成清空中断好友===");
                    v3_6.append(v0_7);
                    com.yunke.util.j.a(v2_2, v3_6.toString());
                    break;
                }
            }
            com.yunke.common.utils.b0.s("key_mass_texting_friend_name", new com.google.gson.Gson().toJson(v1_0));
            android.app.Application v1_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "mContext");
            String v2_5 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "getNotNullAPPUser().userId");
            com.yunke.helper.autoTask.TaskWindowsManager.a.m(v1_4, v2_5, p6);
            return;
        } else {
            return;
        }
    }

    public final void z0(boolean p1)
    {
        com.yunke.helper.script.MassTextingScript.r = p1;
        return;
    }
}
