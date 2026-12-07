package com.yunke.helper.script.followers;
public final class TiktokSearchVideoFollowersScript {
    public static final com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript a;
    private static com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel b;
    private static final java.util.List c;
    private static java.util.List d;
    private static String e;
    private static int f;
    private static String g;
    private static boolean h;
    private static java.util.List i;
    private static int j;
    private static int k;
    private static String l;
    private static int m;
    public static final int n;

    static TiktokSearchVideoFollowersScript()
    {
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.a = new com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript();
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.c = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.d = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.e = "";
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.g = "";
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.i = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.l = "";
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.n = 8;
        return;
    }

    private TiktokSearchVideoFollowersScript()
    {
        return;
    }

    private final boolean a(com.yunke.repository.model.TokerExecuteVideoModel p35, com.yunke.repository.model.TiktokFollowersTaskModel p36)
    {
        void v0 = this;
        com.yunke.rpa.uni.UiObject v1_0 = 0;
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.m = 0;
        long v2_1 = new java.util.ArrayList();
        java.util.ListIterator v3_5 = 0;
        while(true) {
            com.yunke.helper.script.followers.TiktokFollowersScript v4_19 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
            if (!v4_19.k()) {
                if (!v4_19.O()) {
                    int v11_0;
                    com.yunke.helper.script.followers.TiktokFollowersScript v4_0 = com.yunke.rpa.api.By.a;
                    int v5_3 = v4_0.q("androidx.recyclerview.widget.RecyclerView").P(1000);
                    boolean v8_4 = com.yunke.helper.script.Script.a;
                    int v9_0 = v8_4.n();
                    int v10_2 = 1;
                    if (v5_3 == 0) {
                        v11_0 = v1_0;
                    } else {
                        v11_0 = 1;
                    }
                    String v12_5 = new StringBuilder();
                    v12_5.append("commentRvNode!=null ");
                    v12_5.append(v11_0);
                    v12_5.append(" ");
                    com.yunke.util.j.a(v9_0, v12_5.toString());
                    if (v5_3 != 0) {
                        com.yunke.helper.script.followers.TiktokFollowersScript v4_18 = v5_3.I(v4_0.q("FrameLayout").j(v5_3.l()).w0(1));
                        boolean v8_23 = v8_4.n();
                        int v9_9 = v4_18.size();
                        String v12_8 = new StringBuilder();
                        v12_8.append("commentFrameArrayNode ");
                        v12_8.append(v9_9);
                        v12_8.append(" ");
                        com.yunke.util.j.a(v8_23, v12_8.toString());
                        if (!v4_18.isEmpty()) {
                            boolean v8_9 = com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.m;
                            com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.m = (v4_18.size() + v8_9);
                            int v9_1 = v4_18.size();
                            int v11_1 = v1_0;
                            String v12_4 = v11_1;
                            while(true) {
                                String v17_1;
                                com.yunke.rpa.uni.UiObject v1_15;
                                String v16_2 = v1_0;
                                if (v11_1 >= v9_1) {
                                    break;
                                }
                                if (!com.yunke.helper.script.followers.TiktokFollowersScript.a.k()) {
                                    boolean v8_25 = (v8_9 + v10_2);
                                    String v12_13 = ((com.yunke.rpa.uni.UiObject) v4_18.get(v11_1)).F();
                                    String v17_0 = "";
                                    if (v12_13 == null) {
                                        v12_13 = "";
                                    }
                                    v0 = v0.n(v12_13);
                                    boolean v18_2 = com.yunke.helper.script.Script.a;
                                    String v15_9 = v18_2.n();
                                    com.yunke.rpa.uni.UiObject v1_1 = ((com.yunke.rpa.uni.UiObject) v4_18.get(v11_1)).R0();
                                    boolean v7_1 = new StringBuilder();
                                    v7_1.append("commentFrameArrayNode visibleToUser=");
                                    v7_1.append(v1_1);
                                    v7_1.append(" desc=");
                                    v7_1.append(v12_13);
                                    v7_1.append("--number");
                                    v7_1.append(v8_25);
                                    v7_1.append("----commentMatcheCount");
                                    v7_1.append(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.m);
                                    com.yunke.util.j.a(v15_9, v7_1.toString());
                                    int v10_1 = v8_25;
                                    if (com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("TextView").n0("暂时没有更多了"), 0, 1, 0) == null) {
                                        if ((v12_13.length() <= 0) || (!kotlin.text.StringsKt.contains$default(v12_13, ",", v16_2, 2, 0))) {
                                            com.yunke.rpa.uni.UiObject v1_12 = "";
                                            String v12_0 = "";
                                        } else {
                                            boolean v18_0 = v12_13;
                                            com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_3 = kotlin.text.StringsKt.split$default(v18_0, new String[] {","}), 0, 0, 6, 0);
                                            boolean v7_4 = v6_3.size();
                                            if (v7_4 == 4) {
                                                v12_0 = v6_3.get(0);
                                                v6_3.get(2);
                                            } else {
                                                if (v7_4 == 5) {
                                                    v12_0 = v6_3.get(0);
                                                    v6_3.get(2);
                                                    v6_3.get(3);
                                                } else {
                                                    if (v7_4 == 6) {
                                                        v12_0 = v6_3.get(0);
                                                        v6_3.get(3);
                                                        v6_3.get(4);
                                                    } else {
                                                        v12_0 = "";
                                                    }
                                                }
                                            }
                                            int v25_0 = kotlin.text.StringsKt.replace$default(v18_0, ",回复 按钮,", "", 0, 4, 0);
                                            if (!android.text.TextUtils.isEmpty(v25_0)) {
                                                com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_10 = new StringBuilder();
                                                v6_10.append(v12_0);
                                                v6_10.append(",");
                                                v17_0 = kotlin.text.StringsKt.replace$default(v25_0, v6_10.toString(), "", 0, 4, 0);
                                            }
                                            v1_12 = v17_0;
                                        }
                                        com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_11 = p36.getKeywords();
                                        boolean v7_9 = new java.util.ArrayList();
                                        com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_12 = v6_11.iterator();
                                        while (v6_12.hasNext()) {
                                            boolean v8_22 = v6_12.next();
                                            String v17_2 = v3_5;
                                            boolean v18_1 = v6_12;
                                            int v19_4 = v9_1;
                                            if (kotlin.text.StringsKt.contains$default(v1_12, ((String) v8_22), 0, 2, 0)) {
                                                v7_9.add(v8_22);
                                            }
                                            v3_5 = v17_2;
                                            v6_12 = v18_1;
                                            v9_1 = v19_4;
                                        }
                                        v17_1 = v3_5;
                                        int v19_3 = v9_1;
                                        if (!v7_9.isEmpty()) {
                                            java.util.ListIterator v3_1 = kotlin.collections.CollectionsKt.joinToString$default(v7_9, ",", 0, 0, 0, 0, 0, 62, 0);
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1, com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.l)) {
                                                com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.l = v1_12;
                                                boolean v7_11 = new StringBuilder();
                                                v7_11.append(" 匹配到筛选词 ");
                                                v7_11.append(v3_1);
                                                com.yunke.helper.script.followers.TiktokFollowersScript.a.Q(v7_11.toString());
                                            }
                                            java.util.ListIterator v3_4 = v2_1.listIterator(v2_1.size());
                                            while (v3_4.hasPrevious()) {
                                                com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_17 = v3_4.previous();
                                                boolean v7_13 = ((com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel) v6_17);
                                                if ((kotlin.jvm.internal.Intrinsics.areEqual(v7_13.getNickName(), v12_0)) && (kotlin.jvm.internal.Intrinsics.areEqual(v7_13.getComment(), v1_12))) {
                                                }
                                                if (((com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel) v6_17) == null) {
                                                    v1_15 = ((com.yunke.rpa.uni.UiObject) v4_18.get(v11_1));
                                                    if (v1_15 == null) {
                                                        com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6 = p36;
                                                        com.yunke.rpa.uni.UiObject v1_16 = com.yunke.helper.script.Script.a;
                                                        java.util.ListIterator v3_6 = v1_16.n();
                                                        boolean v8_10 = v4_18.size();
                                                        int v9_3 = new StringBuilder();
                                                        v9_3.append("checkComment forIndex=");
                                                        v9_3.append(v11_1);
                                                        v9_3.append(" size=");
                                                        v9_3.append(v8_10);
                                                        com.yunke.util.j.a(v3_6, v9_3.toString());
                                                        if (v11_1 != (v4_18.size() - 1)) {
                                                            v3_5 = v17_1;
                                                        } else {
                                                            com.yunke.rpa.uni.UiObject v1_17 = v1_16.n();
                                                            com.yunke.helper.script.followers.TiktokFollowersScript v4_1 = com.yunke.rpa.uni.UiObject.E0(v5_3, 0, 0, 2, 0);
                                                            java.util.ListIterator v3_11 = new StringBuilder();
                                                            v3_11.append("checkComment scrollForward=");
                                                            v3_11.append(v4_1);
                                                            com.yunke.util.j.a(v1_17, v3_11.toString());
                                                            v3_5 = 1;
                                                        }
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject v1_18 = v0.b(v1_15, p35.getTitle(), p36);
                                                        java.util.ListIterator v3_14 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                                                        if (!v3_14.k()) {
                                                            boolean v8_13;
                                                            com.yunke.helper.script.followers.TiktokFollowersScript v4_3 = com.yunke.helper.script.Script.a;
                                                            boolean v7_16 = v4_3.n();
                                                            if (v1_18 != null) {
                                                                v8_13 = 0;
                                                            } else {
                                                                v8_13 = 1;
                                                            }
                                                            int v9_5 = new StringBuilder();
                                                            v9_5.append("tiktokContactsModel ");
                                                            v9_5.append(v8_13);
                                                            com.yunke.util.j.a(v7_16, v9_5.toString());
                                                            if (v1_18 != null) {
                                                                if (v1_18.getCustomerType() == 0) {
                                                                    v1_18.setVideo(p35);
                                                                    v3_14.g(v1_18);
                                                                }
                                                                com.yunke.rpa.uni.UiObject v1_19 = v1_18.getFollower();
                                                                if (v1_19 == null) {
                                                                } else {
                                                                    v2_1.add(v1_19);
                                                                }
                                                            } else {
                                                                com.yunke.rpa.uni.UiObject v1_20 = v4_3.n();
                                                                com.yunke.helper.script.followers.TiktokFollowersScript v4_5 = com.yunke.rpa.uni.UiObject.E0(v5_3, 0, 0, 2, 0);
                                                                java.util.ListIterator v3_17 = new StringBuilder();
                                                                v3_17.append("checkComment11 scrollForward=");
                                                                v3_17.append(v4_5);
                                                                com.yunke.util.j.a(v1_20, v3_17.toString());
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    }
                                                    com.yunke.rpa.uni.UiObject v1_21 = com.yunke.rpa.api.By.a;
                                                    com.yunke.helper.script.followers.TiktokFollowersScript v4_8 = com.yunke.rpa.uni.BySelector.Q(v1_21.q("TextView").n0("已折叠部分评论"), 0, 1, 0);
                                                    int v10_8 = com.yunke.rpa.uni.BySelector.Q(v1_21.q("TextView").n0("展开"), 0, 1, 0);
                                                    if ((v10_8 == 0) || (v4_8 == null)) {
                                                        com.yunke.helper.script.followers.TiktokFollowersScript v4_13 = com.yunke.rpa.uni.BySelector.Q(v1_21.q("android.widget.Button").n0("去评论"), 0, 1, 0);
                                                        if ((com.yunke.rpa.uni.BySelector.Q(v1_21.q("TextView").n0("暂时没有更多了"), 0, 1, 0) == null) && (v4_13 == null)) {
                                                            com.yunke.helper.script.followers.TiktokFollowersScript v4_14 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                                                            if (!v4_14.F()) {
                                                                v4_14.Q("匹配下一个联系人");
                                                                v1_21.P0(1500);
                                                                if (v3_5 != null) {
                                                                    v1_0 = 0;
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                com.yunke.rpa.api.By.h(v1_21, 0, 0, 2, 0);
                                                                v1_21.P0(1000);
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject.s0(v10_8, 0, 0, 2, 0);
                                                        v1_21.P0(1000);
                                                        return 1;
                                                    }
                                                }
                                            }
                                            v6_17 = 0;
                                        }
                                        v8_9 = v10_1;
                                        v12_4 = v11_1;
                                        v3_5 = v17_1;
                                        v9_1 = v19_3;
                                        v10_2 = 1;
                                        v11_1++;
                                        v1_0 = 0;
                                    } else {
                                        com.yunke.util.j.a(v18_2.n(), "没有更多评论了");
                                        return v16_2;
                                    }
                                } else {
                                    return v16_2;
                                }
                            }
                            v17_1 = v3_5;
                            v11_1 = v12_4;
                            v1_15 = 0;
                        } else {
                            return v1_0;
                        }
                    } else {
                        return v1_0;
                    }
                } else {
                    v4_19.Q("时间够了，进入下一个视频");
                    return v1_0;
                }
            } else {
                return v1_0;
            }
        }
        return 0;
    }

    private final com.yunke.repository.model.TiktokFollowersPushTaskModel b(com.yunke.rpa.uni.UiObject p23, String p24, com.yunke.repository.model.TiktokFollowersTaskModel p25)
    {
        com.yunke.repository.model.TiktokFollowersPushTaskModel v1_1 = new com.yunke.repository.model.TiktokFollowersPushTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        v1_1.setPlatform("tiktok");
        v1_1.setFollowSource(3);
        String v3_2 = new com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        android.view.accessibility.AccessibilityNodeInfo v4_16 = p23.F();
        if (v4_16 == null) {
            v4_16 = "";
        }
        android.view.accessibility.AccessibilityNodeInfo v4_18 = kotlin.text.StringsKt.split$default(v4_16, new String[] {","}), 0, 0, 6, 0);
        String v7_0 = 1;
        if (v4_18.size() != 6) {
            if (v4_18.size() != 5) {
                if (v4_18.size() != 4) {
                    return 0;
                } else {
                    v3_2.setNickName(((String) v4_18.get(0)));
                    v1_1.setComment(((String) v4_18.get(1)));
                    v3_2.setComment(((String) v4_18.get(1)));
                    v1_1.setCommentTime(((String) v4_18.get(2)));
                }
            } else {
                v3_2.setNickName(((String) v4_18.get(0)));
                v1_1.setComment(((String) v4_18.get(1)));
                v3_2.setComment(((String) v4_18.get(1)));
                v1_1.setCommentTime(((String) v4_18.get(2)));
            }
        } else {
            v3_2.setNickName(((String) v4_18.get(0)));
            v1_1.setComment(((String) v4_18.get(2)));
            v3_2.setComment(((String) v4_18.get(2)));
            v1_1.setCommentTime(((String) v4_18.get(3)));
        }
        if (!com.yunke.helper.script.followers.TiktokFollowersScript.a.k()) {
            String v2_4 = com.yunke.rpa.api.By.a;
            android.view.accessibility.AccessibilityNodeInfo v4_3 = com.yunke.rpa.uni.BySelector.Q(v2_4.R0("私密账号").m("TextView"), 0, 1, 0);
            String v5_4 = com.yunke.rpa.uni.BySelector.Q(v2_4.R0("账号已经注销").m("TextView"), 0, 1, 0);
            if (v4_3 == null) {
                if (v5_4 == null) {
                    String v2_5 = p25.getKeywords();
                    com.yunke.rpa.api.By v13_1 = new java.util.ArrayList();
                    String v2_6 = v2_5.iterator();
                    while (v2_6.hasNext()) {
                        android.view.accessibility.AccessibilityNodeInfo v4_14 = v2_6.next();
                        if (kotlin.text.StringsKt.contains$default(v1_1.getComment(), ((String) v4_14), 0, 2, 0)) {
                            v13_1.add(v4_14);
                        }
                    }
                    v1_1.setKeywords(kotlin.collections.CollectionsKt.joinToString$default(v13_1, ",", 0, 0, 0, 0, 0, 62, 0));
                    String v2_8 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                    android.view.accessibility.AccessibilityNodeInfo v4_5 = v3_2.getNickName();
                    String v5_6 = new StringBuilder();
                    v5_6.append("匹配到联系人");
                    v5_6.append(v4_5);
                    v2_8.Q(v5_6.toString());
                    if (!v2_8.k()) {
                        com.yunke.rpa.api.By v13_3 = com.yunke.rpa.api.By.a;
                        android.view.accessibility.AccessibilityNodeInfo v4_10 = p23.N(v13_3.B("的头像"));
                        if (v4_10 == null) {
                            v4_10 = p23.N(v13_3.B("用户头像"));
                        }
                        String v0_1 = com.yunke.helper.script.Script.a;
                        String v5_7 = v0_1.n();
                        if (v4_10 == null) {
                            v7_0 = 0;
                        }
                        String v6_3;
                        if (v4_10 == null) {
                            v6_3 = 0;
                        } else {
                            v6_3 = v4_10.r();
                        }
                        int v14_2;
                        if (v4_10 == null) {
                            v14_2 = 0;
                        } else {
                            v14_2 = Boolean.valueOf(v4_10.R0());
                        }
                        int v14_4;
                        int v15_3 = new StringBuilder();
                        v15_3.append("个人信息内容获取commentFrameArrayNode avaterNode=");
                        v15_3.append(v7_0);
                        v15_3.append(" class=");
                        v15_3.append(v6_3);
                        v15_3.append(" visibleToUser=");
                        v15_3.append(v14_2);
                        com.yunke.util.j.a(v5_7, v15_3.toString());
                        if (v4_10 == null) {
                            v14_4 = 0;
                        } else {
                            v14_4 = v4_10.unwrap();
                        }
                        com.yunke.rpa.api.By.x(v13_3, v14_4, 0, 0, 4, 0);
                        v13_3.P0(1000);
                        v1_1.setFollower(v3_2);
                        v2_8.j(v1_1, p24);
                        if (v2_8.N()) {
                            com.yunke.rpa.api.By.h(v13_3, 0, 0, 2, 0);
                            v13_3.P0(1000);
                            com.yunke.util.j.a(v0_1.n(), "不是个人信息内容---返回");
                        }
                        return v1_1;
                    } else {
                        return 0;
                    }
                } else {
                    v1_1.setCustomerType(2);
                    com.yunke.rpa.api.By.h(v2_4, 0, 0, 2, 0);
                    v2_4.P0(1000);
                    return v1_1;
                }
            } else {
                v1_1.setCustomerType(1);
                com.yunke.rpa.api.By.h(v2_4, 0, 0, 2, 0);
                v2_4.P0(1000);
                return v1_1;
            }
        } else {
            return 0;
        }
    }

    private final boolean c(com.yunke.repository.model.TiktokFollowersTaskModel p27, com.yunke.repository.db.table.AppInstanceModel p28)
    {
        while(true) {
            int v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
            void v2_1 = 0;
            if (!v0_0.k()) {
                if (!v0_0.E()) {
                    if (!v0_0.F()) {
                        com.yunke.rpa.uni.UiObject v11_17;
                        this.k();
                        v0_0.S();
                        String v4_5 = new com.yunke.repository.model.TokerExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                        String v1_8 = com.yunke.rpa.api.By.a;
                        com.yunke.repository.model.TiktokFollowersTaskModel v5_25 = v1_8.q("android.widget.Button").v("礼物").w0(1).P(1500);
                        boolean v8_2 = com.yunke.helper.script.Script.a;
                        int v9_9 = v8_2.n();
                        if (v5_25 == null) {
                            v11_17 = 0;
                        } else {
                            v11_17 = v5_25.Q0();
                        }
                        String v12_5 = new StringBuilder();
                        v12_5.append("advNode！=null  liveNode !=null  liveNode text=");
                        v12_5.append(v11_17);
                        com.yunke.util.j.a(v9_9, v12_5.toString());
                        if (v5_25 == null) {
                            if (v0_0.L()) {
                                if (!v0_0.k()) {
                                    int v7_9;
                                    com.yunke.repository.model.TiktokFollowersTaskModel v5_37 = v1_8.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1).P(1500);
                                    int v6_10 = v8_2.n();
                                    if (v5_37 == null) {
                                        v7_9 = 0;
                                    } else {
                                        v7_9 = 1;
                                    }
                                    String v12_6;
                                    if (v5_37 == null) {
                                        v12_6 = 0;
                                    } else {
                                        v12_6 = v5_37.Q0();
                                    }
                                    long v13_12 = new StringBuilder();
                                    v13_12.append("titleNode ");
                                    v13_12.append(v7_9);
                                    v13_12.append("  text=");
                                    v13_12.append(v12_6);
                                    com.yunke.util.j.a(v6_10, v13_12.toString());
                                    if (v5_37 != null) {
                                        com.yunke.repository.model.TiktokFollowersTaskModel v5_0 = v5_37.Q0();
                                        if (kotlin.text.StringsKt.contains$default(v5_0, "@", 0, 2, 0)) {
                                            v5_0 = v5_0.substring(1);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "this as java.lang.String).substring(startIndex)");
                                        }
                                        int v15_0;
                                        com.yunke.rpa.api.By.Q0(v1_8, 0, 1, 0);
                                        v4_5.setAuthor(v5_0);
                                        com.yunke.rpa.uni.UiObject v11_5 = v1_8.X("com.ss.android.ugc.aweme:id/desc").m("TextView").w0(1).P(1000);
                                        if (v11_5 == null) {
                                            v15_0 = "";
                                        } else {
                                            String v18_0 = v11_5.Q0();
                                            if (v18_0 != null) {
                                                v15_0 = v18_0;
                                            }
                                        }
                                        com.yunke.rpa.uni.UiObject v11_6;
                                        long v13_2 = v8_2.n();
                                        if (v11_5 == null) {
                                            v11_6 = 0;
                                        } else {
                                            v11_6 = 1;
                                        }
                                        void v14_1 = new StringBuilder();
                                        v14_1.append("descNode ");
                                        v14_1.append(v11_6);
                                        v14_1.append("  text=");
                                        v14_1.append(v15_0);
                                        com.yunke.util.j.a(v13_2, v14_1.toString());
                                        if (!kotlin.text.StringsKt.contains$default(v15_0, "广告", 0, 2, 0)) {
                                            if (v15_0.length() == 0) {
                                                v15_0 = "暂无标题内容";
                                            }
                                            v4_5.setTitle(v15_0);
                                            long v3_6 = new StringBuilder();
                                            v3_6.append(v5_0);
                                            v3_6.append(v15_0);
                                            long v3_7 = v3_6.toString();
                                            com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.g = v5_0;
                                            if (com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.d.contains(v3_7)) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_7, com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.e)) {
                                                    com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.f = 0;
                                                } else {
                                                    String v1_3 = com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.f;
                                                    if (v1_3 <= 10) {
                                                        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.f = (v1_3 + 1);
                                                    } else {
                                                        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.h = 1;
                                                        return 1;
                                                    }
                                                }
                                                String v1_5 = v8_2.n();
                                                int v7_1 = new StringBuilder();
                                                v7_1.append(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.e);
                                                v7_1.append("---");
                                                v7_1.append(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.f);
                                                com.yunke.util.j.a(v1_5, v7_1.toString());
                                                this.o();
                                                com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.e = v3_7;
                                                v0_0.Q("视频浏览过，准备匹配下一条视频");
                                            } else {
                                                int v7_3;
                                                com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.d.add(v3_7);
                                                long v3_11 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").z("发布时间：").w0(1), 0, 1, 0);
                                                com.yunke.repository.model.TiktokFollowersTaskModel v5_7 = v8_2.n();
                                                if (v3_11 == 0) {
                                                    v7_3 = 0;
                                                } else {
                                                    v7_3 = 1;
                                                }
                                                int v9_1;
                                                if (v3_11 == 0) {
                                                    v9_1 = 0;
                                                } else {
                                                    v9_1 = v3_11.F();
                                                }
                                                com.yunke.rpa.uni.UiObject v11_7;
                                                if (v3_11 == 0) {
                                                    v11_7 = 0;
                                                } else {
                                                    v11_7 = v3_11.Q0();
                                                }
                                                long v3_12;
                                                long v13_5 = new StringBuilder();
                                                v13_5.append("releaseTime ");
                                                v13_5.append(v7_3);
                                                v13_5.append("  desc=");
                                                v13_5.append(v9_1);
                                                v13_5.append(" text=");
                                                v13_5.append(v11_7);
                                                com.yunke.util.j.a(v5_7, v13_5.toString());
                                                if (v3_11 == 0) {
                                                    v3_12 = "";
                                                } else {
                                                    v3_12 = v3_11.Q0();
                                                    if (v3_12 == 0) {
                                                    }
                                                }
                                                com.yunke.repository.model.TiktokFollowersTaskModel v5_10;
                                                if (!kotlin.text.StringsKt.contains$default(v3_12, " · ", 0, 2, 0)) {
                                                    v5_10 = "";
                                                } else {
                                                    com.yunke.rpa.uni.UiObject v11_9 = v3_12.substring(3);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_9, "this as java.lang.String).substring(startIndex)");
                                                    v5_10 = com.yunke.common.util.DateUtils.a.b(v11_9);
                                                    com.yunke.rpa.uni.UiObject v11_10 = v8_2.n();
                                                    long v3_13 = v3_12.substring(3);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_13, "this as java.lang.String).substring(startIndex)");
                                                    int v9_6 = new StringBuilder();
                                                    v9_6.append("videoReleaseTimeStr ");
                                                    v9_6.append(v3_13);
                                                    v9_6.append(" videoReleaseTime=");
                                                    v9_6.append(v5_10);
                                                    com.yunke.util.j.a(v11_10, v9_6.toString());
                                                }
                                                v4_5.setPublicationTime(v5_10);
                                                if (!v0_0.k()) {
                                                    long v13_8;
                                                    int v9_7 = 1;
                                                    com.yunke.repository.model.TiktokFollowersTaskModel v5_16 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("LinearLayout").r(1).w("点赞").w0(v9_7), 0, v9_7, 0);
                                                    com.yunke.rpa.uni.UiObject v11_16 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("LinearLayout").r(1).w("评论").w0(1), 0, 1, 0);
                                                    long v3_22 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("LinearLayout").r(1).w("收藏").w0(v9_7), 0, v9_7, 0);
                                                    int v9_8 = v8_2.n();
                                                    if (v5_16 == null) {
                                                        v13_8 = 0;
                                                    } else {
                                                        v13_8 = 1;
                                                    }
                                                    com.yunke.repository.model.TiktokFollowersTaskModel v5_18;
                                                    if (v5_16 == null) {
                                                        v5_18 = 0;
                                                    } else {
                                                        v5_18 = v5_16.F();
                                                    }
                                                    void v14_4;
                                                    if (v11_16 == null) {
                                                        v14_4 = 0;
                                                    } else {
                                                        v14_4 = 1;
                                                    }
                                                    int v15_3;
                                                    if (v11_16 == null) {
                                                        v15_3 = 0;
                                                    } else {
                                                        v15_3 = v11_16.F();
                                                    }
                                                    if (v3_22 != 0) {
                                                        v2_1 = 1;
                                                    }
                                                    long v3_23;
                                                    if (v3_22 == 0) {
                                                        v3_23 = 0;
                                                    } else {
                                                        v3_23 = v3_22.F();
                                                    }
                                                    void v2_3;
                                                    StringBuilder v10_2 = new StringBuilder();
                                                    v10_2.append("videoLiveNode ");
                                                    v10_2.append(v13_8);
                                                    v10_2.append("  desc=");
                                                    v10_2.append(v5_18);
                                                    v10_2.append(" videoCommentNode=");
                                                    v10_2.append(v14_4);
                                                    v10_2.append(" desc=");
                                                    v10_2.append(v15_3);
                                                    v10_2.append("  videoCollectionNode=");
                                                    v10_2.append(v2_1);
                                                    v10_2.append(" desc=");
                                                    v10_2.append(v3_23);
                                                    com.yunke.util.j.a(v9_8, v10_2.toString());
                                                    if (v11_16 == null) {
                                                        v2_3 = "";
                                                    } else {
                                                        v2_3 = v11_16.F();
                                                        if (v2_3 == 0) {
                                                        }
                                                    }
                                                    if ((v2_3.length() <= 0) || ((v2_3.length() <= 2) || (!kotlin.text.StringsKt.endsWith$default(v2_3, "，按钮", 0, 2, 0)))) {
                                                        void v2_5 = "";
                                                    } else {
                                                        String v20 = v2_3;
                                                        v2_5 = v20.substring(2, kotlin.text.StringsKt.indexOf$default(v20, "，按钮", 0, 0, 6, 0));
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "this as java.lang.String…ing(startIndex, endIndex)");
                                                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_5, "写评论")) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_5, "评论"))) {
                                                        }
                                                    }
                                                    if (v2_5.length() <= 0) {
                                                        v0_0.Q("视频时没有评论 准备匹配下一条视频");
                                                        this.o();
                                                    } else {
                                                        int v7_6;
                                                        long v3_34 = v8_2.n();
                                                        if (v11_16 == null) {
                                                            v7_6 = 0;
                                                        } else {
                                                            v7_6 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v11_16, 0, 0, 2, 0));
                                                        }
                                                        com.yunke.repository.model.TiktokFollowersTaskModel v5_28 = new StringBuilder();
                                                        v5_28.append("videoCommentNode commentCount=");
                                                        v5_28.append(v2_5);
                                                        v5_28.append("click= ");
                                                        v5_28.append(v7_6);
                                                        v5_28.append(" ");
                                                        com.yunke.util.j.a(v3_34, v5_28.toString());
                                                        v1_8.P0(1000);
                                                        v0_0.Q("准备筛选评论");
                                                        long v3_35 = this.a(v4_5, p27);
                                                        if (!v0_0.k()) {
                                                            if (v0_0.F()) {
                                                                break;
                                                            }
                                                            if (v3_35 == 0) {
                                                                long v3_38 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("android.widget.ImageView").v("关闭"), 0, 1, 0);
                                                                int v0_5 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("android.widget.ImageView").v("放大评论区"), 0, 1, 0);
                                                                if ((v3_38 != 0) && (v0_5 != 0)) {
                                                                    com.yunke.rpa.uni.UiObject.s0(v3_38, 0, 0, 2, 0);
                                                                    v1_8.P0(1000);
                                                                }
                                                                this.o();
                                                            } else {
                                                                this.o();
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            }
                                        } else {
                                            v0_0.Q("出现广告准备匹配下一条视频");
                                            this = this.o();
                                        }
                                    } else {
                                        this = this.o();
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                this = this.o();
                            }
                        } else {
                            if (v0_0.I()) {
                                this.l(p27, p28);
                                this = this.o();
                            } else {
                                this = this.o();
                            }
                        }
                        com.yunke.repository.model.TiktokFollowersTaskModel v5 = p27;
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
        return 1;
    }

    static synthetic boolean d(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.c(p1, p2);
    }

    private final boolean f()
    {
        String v0_0 = 0;
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k = 0;
        while(true) {
            int v2_5 = 1000;
            com.yunke.rpa.api.By.a.P0(1000);
            String v1_11 = this.h();
            if (v1_11 != null) {
                android.view.accessibility.AccessibilityNodeInfo v4_7 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v4_7.n(), "进视频列表--有rvView");
                int v5_5 = v1_11.p();
                long v7_2 = 0;
                int v8_1 = 2;
                int v9_0 = 1;
                if (com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k >= 2) {
                    android.view.accessibility.AccessibilityNodeInfo v4_4 = v4_7.n();
                    int v10_4 = new StringBuilder();
                    v10_4.append("连续");
                    v10_4.append(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k);
                    v10_4.append("次未找到合适item，直接点击第一个可见item");
                    com.yunke.util.j.a(v4_4, v10_4.toString());
                    android.view.accessibility.AccessibilityNodeInfo v4_5 = v0_0;
                    while (v4_5 < v5_5) {
                        if (!com.yunke.helper.script.followers.TiktokFollowersScript.a.k()) {
                            int v6_6 = v1_11.o(v4_5);
                            if ((v6_6 == 0) || (!v6_6.isVisibleToUser())) {
                                v4_5++;
                            } else {
                                String v1_9 = com.yunke.helper.script.Script.a.n();
                                int v5_8 = new StringBuilder();
                                v5_8.append("直接点击第一个可见item，索引：");
                                v5_8.append(v4_5);
                                com.yunke.util.j.a(v1_9, v5_8.toString());
                                com.yunke.rpa.uni.UiObject.s0(v6_6, v0_0, v0_0, 2, 0);
                                com.yunke.rpa.api.By.a.P0(1000);
                                com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k = v0_0;
                                return 1;
                            }
                        } else {
                            return v0_0;
                        }
                    }
                    com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k = v0_0;
                }
                android.view.accessibility.AccessibilityNodeInfo v4_2 = v0_0;
                while (v4_2 < v5_5) {
                    int v6_9 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                    if (!v6_9.k()) {
                        StringBuilder v18;
                        long v7_0;
                        int v3_1;
                        int v2_0;
                        int v17_0;
                        int v16;
                        int v10_7 = v1_11.o(v4_2);
                        if (v10_7 != 0) {
                            if (v10_7.isVisibleToUser()) {
                                int v3_7;
                                com.yunke.rpa.api.By v11_2 = com.yunke.rpa.api.By.a;
                                com.yunke.rpa.uni.UiObject v13_2 = v10_7.N(v11_2.q("android.widget.LinearLayout").z("赞"));
                                com.yunke.rpa.uni.UiObject v14_3 = v10_7.N(v11_2.q("android.widget.LinearLayout").z("评论"));
                                String v12_3 = v10_7.N(v11_2.q("android.widget.LinearLayout").z("分享"));
                                v16 = v9_0;
                                int v9_3 = v10_7.N(v11_2.q("android.view.View").v("视频封面"));
                                com.yunke.helper.script.Script v15_4 = com.yunke.helper.script.Script.a;
                                int v2_10 = v15_4.n();
                                if (v13_2 != null) {
                                    v3_7 = v0_0;
                                } else {
                                    v3_7 = v16;
                                }
                                if (v14_3 == null) {
                                    v0_0 = v16;
                                }
                                long v7_4;
                                if (v12_3 != null) {
                                    v7_4 = 0;
                                } else {
                                    v7_4 = v16;
                                }
                                int v8_2;
                                if (v9_3 != 0) {
                                    v8_2 = 0;
                                } else {
                                    v8_2 = v16;
                                }
                                v18 = v5_5;
                                int v5_10 = new StringBuilder();
                                com.yunke.rpa.uni.UiObject v19 = v12_3;
                                v5_10.append("otherView==");
                                v5_10.append(v3_7);
                                v5_10.append("--");
                                v5_10.append(v0_0);
                                v5_10.append("--");
                                v5_10.append(v7_4);
                                v5_10.append("--");
                                v5_10.append(v8_2);
                                com.yunke.util.j.a(v2_10, v5_10.toString());
                                if ((v19 == null) || ((v14_3 == null) || ((v13_2 == null) || (v9_3 == 0)))) {
                                    v2_0 = 0;
                                    v3_1 = 2;
                                    v7_0 = 1000;
                                    String v0_4 = v10_7.N(v11_2.z("用户头像"));
                                    com.yunke.rpa.uni.UiObject vtmp54 = v10_7.N(v11_2.D("粉丝："));
                                    if ((v0_4 == null) || (vtmp54 == null)) {
                                        if (v4_2 != (v18 - 1)) {
                                            v17_0 = 0;
                                        } else {
                                            com.yunke.util.j.a(v15_4.n(), "closed22222222");
                                            if (v6_9.R(v1_11)) {
                                                int v17_1 = 0;
                                                com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k = (com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k + 1);
                                                String v0_12 = com.yunke.helper.script.Script.a.n();
                                                int v2_8 = new StringBuilder();
                                                v2_8.append("本轮未找到合适item，失败计数：");
                                                v2_8.append(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k);
                                                com.yunke.util.j.a(v0_12, v2_8.toString());
                                                v0_0 = v17_1;
                                            } else {
                                                com.yunke.util.j.a(v15_4.n(), "closed2222");
                                                return 0;
                                            }
                                        }
                                    } else {
                                        com.yunke.rpa.api.By.x(v11_2, v10_7.unwrap(), 0, 0, 4, 0);
                                        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k = 0;
                                        return v16;
                                    }
                                } else {
                                    com.yunke.rpa.uni.UiObject.s0(v9_3, 0, 0, 2, 0);
                                    v11_2.P0(1000);
                                    com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.k = 0;
                                    return v16;
                                }
                            } else {
                                if (v4_2 != (v5_5 - 1)) {
                                    v17_0 = v0_0;
                                    v18 = v5_5;
                                    v16 = v9_0;
                                    v2_0 = v7_2;
                                    v3_1 = v8_1;
                                    v7_0 = v2_5;
                                } else {
                                    int v2_3 = com.yunke.helper.script.Script.a;
                                    com.yunke.util.j.a(v2_3.n(), "closed11111111");
                                    if (v6_9.R(v1_11)) {
                                        break;
                                    }
                                    com.yunke.util.j.a(v2_3.n(), "closed1111");
                                    return v0_0;
                                }
                            }
                        } else {
                            if (v4_2 != (v5_5 - 1)) {
                            } else {
                                int v2_6 = com.yunke.helper.script.Script.a;
                                com.yunke.util.j.a(v2_6.n(), "closed0000000");
                                if (v6_9.R(v1_11)) {
                                    break;
                                }
                                com.yunke.util.j.a(v2_6.n(), "closed000");
                                return v0_0;
                            }
                        }
                        v4_2++;
                        v9_0 = v16;
                        v0_0 = v17_0;
                        v5_5 = v18;
                        v7_2 = v2_0;
                        v8_1 = v3_1;
                        v2_5 = v7_0;
                    } else {
                        return v0_0;
                    }
                }
                v17_1 = v0_0;
            } else {
                return v0_0;
            }
        }
        com.yunke.util.j.a(v15_4.n(), "closed2222");
        return 0;
    }

    private final com.yunke.rpa.uni.UiObject g()
    {
        com.yunke.rpa.uni.UiObject v0_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(0, (com.blankj.utilcode.util.g1.d() / 2), com.blankj.utilcode.util.g1.d(), com.blankj.utilcode.util.g1.c()).m("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
        if (v0_4 == null) {
            return 0;
        } else {
            return ((com.yunke.rpa.uni.UiObject) v0_4.get(0));
        }
    }

    private final com.yunke.rpa.uni.UiObject h()
    {
        String v6_0;
        Object v0_0 = com.yunke.rpa.api.By.a;
        String v1_6 = v0_0.q("androidx.viewpager.widget.ViewPager").P(3000);
        String v2_1 = com.yunke.helper.script.Script.a;
        com.yunke.rpa.uni.UiObject v3_4 = v2_1.n();
        if (v1_6 == null) {
            v6_0 = 0;
        } else {
            v6_0 = 1;
        }
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("findVideo vpNode ");
        v7_1.append(v6_0);
        com.yunke.util.j.a(v3_4, v7_1.toString());
        com.yunke.rpa.uni.UiObject v3_0 = 0;
        if (v1_6 != null) {
            Object v0_3 = v1_6.I(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
            String v1_2 = v2_1.n();
            String v6_3 = v0_3.size();
            StringBuilder v7_3 = new StringBuilder();
            v7_3.append("findVideo rvArray ");
            v7_3.append(v6_3);
            com.yunke.util.j.a(v1_2, v7_3.toString());
            if (!com.yunke.helper.script.followers.TiktokFollowersScript.a.k()) {
                String v1_5 = v0_3.size();
                if (v1_5 == 1) {
                    v3_0 = ((com.yunke.rpa.uni.UiObject) v0_3.get(0));
                } else {
                    if (v1_5 == 2) {
                        v3_0 = ((com.yunke.rpa.uni.UiObject) v0_3.get(1));
                    } else {
                        if (!v0_3.isEmpty()) {
                            v3_0 = ((com.yunke.rpa.uni.UiObject) v0_3.get(1));
                        }
                    }
                }
                Object v0_7 = v2_1.n();
                String v1_9 = new StringBuilder();
                v1_9.append("videoRvNode=====");
                v1_9.append(v3_0);
                com.yunke.util.j.a(v0_7, v1_9.toString());
                return v3_0;
            } else {
                return 0;
            }
        } else {
            com.yunke.util.j.a(v2_1.n(), "第一个视频没找到，直接退出");
            return 0;
        }
    }

    private final boolean i(String p3)
    {
        java.util.List v0_0 = com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.c;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_2.next()), p3)) {
                }
            }
            com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.c.add(p3);
        }
        return 0;
    }

    private final boolean j()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        if (v0.S0("不支持查看他人资料").w0(1).P(1000) == null) {
            if (v0.S0("暂不支持查看个人信息").w0(1).P(1000) == null) {
                return 0;
            } else {
                com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v0, 0, 1, 0);
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean l(com.yunke.repository.model.TiktokFollowersTaskModel p17, com.yunke.repository.db.table.AppInstanceModel p18)
    {
        com.yunke.helper.script.followers.TiktokFollowersScript.a.Q("进入直播间");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入直播间");
        while(true) {
            String v0_18 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
            if (!v0_18.k()) {
                if (!v0_18.F()) {
                    if (!v0_18.O()) {
                        if (!v0_18.G()) {
                            String v0_14 = this.g();
                            if (v0_14 != null) {
                                kotlin.Unit v1_19 = (v0_14.p() - 1);
                                while (-1 < v1_19) {
                                    com.yunke.helper.script.followers.TiktokFollowersScript v4_1 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                                    if (!v4_1.k()) {
                                        if (!v4_1.F()) {
                                            if (!v4_1.O()) {
                                                if (!v4_1.G()) {
                                                    String v5_5 = v0_14.o(v1_19);
                                                    if (v5_5 != null) {
                                                        if (v5_5.isVisibleToUser()) {
                                                            String v11_2;
                                                            com.yunke.rpa.api.By v8_1 = com.yunke.rpa.api.By.a;
                                                            long v9_5 = v5_5.N(v8_1.X("com.ss.android.ugc.aweme:id/text").w0(1));
                                                            com.yunke.helper.script.Script v14 = com.yunke.helper.script.Script.a;
                                                            int v10_1 = v14.n();
                                                            if (v9_5 == 0) {
                                                                v11_2 = 0;
                                                            } else {
                                                                v11_2 = v9_5.Q0();
                                                            }
                                                            StringBuilder v12_5 = new StringBuilder();
                                                            v12_5.append("index---");
                                                            v12_5.append(v11_2);
                                                            com.yunke.util.j.a(v10_1, v12_5.toString());
                                                            if (v9_5 != 0) {
                                                                long v9_6 = v9_5.Q0();
                                                                if (!this.i(v9_6)) {
                                                                    String v11_5 = com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.b;
                                                                    if (v11_5 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                        v11_5 = 0;
                                                                    }
                                                                    if (!kotlin.text.StringsKt.contains$default(v9_6, v11_5.getNickName(), 0, 2, 0)) {
                                                                        if ((kotlin.text.StringsKt.contains$default(v9_6, "：", 0, 2, 0)) || (kotlin.text.StringsKt.endsWith$default(v9_6, "来了", 0, 2, 0))) {
                                                                            kotlin.Unit v1_4;
                                                                            com.yunke.rpa.api.By.x(v8_1, v5_5.unwrap(), 0, 0, 4, 0);
                                                                            v8_1.P0(1000);
                                                                            kotlin.Unit v1_1 = this.v();
                                                                            if (v1_1 == null) {
                                                                                v1_4 = 0;
                                                                            } else {
                                                                                com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
                                                                                kotlin.Unit v1_3 = com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.a.u();
                                                                                if (v1_3 == null) {
                                                                                } else {
                                                                                    v4_1.g(v1_3);
                                                                                    v8_1.P0(2000);
                                                                                    String v11_1 = v14.n();
                                                                                    kotlin.Unit v1_5 = com.yunke.util.GsonUtils.a.d(v1_3);
                                                                                    StringBuilder v12_3 = new StringBuilder();
                                                                                    v12_3.append("个人信息内容---");
                                                                                    v12_3.append(v1_5);
                                                                                    com.yunke.util.j.a(v11_1, v12_3.toString());
                                                                                    v1_4 = kotlin.Unit.INSTANCE;
                                                                                }
                                                                            }
                                                                            if (v1_4 == null) {
                                                                                if (!this.j()) {
                                                                                    if (com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.a.d()) {
                                                                                        kotlin.Unit v1_13;
                                                                                        kotlin.Unit v1_11 = this.v();
                                                                                        if (v1_11 == null) {
                                                                                            v1_13 = 0;
                                                                                        } else {
                                                                                            com.yunke.rpa.uni.UiObject.s0(v1_11, 0, 0, 2, 0);
                                                                                            kotlin.Unit v1_12 = this.u();
                                                                                            if (v1_12 == null) {
                                                                                            } else {
                                                                                                v4_1.g(v1_12);
                                                                                                v8_1.P0(2000);
                                                                                                String v6_0 = v14.n();
                                                                                                kotlin.Unit v1_14 = com.yunke.util.GsonUtils.a.d(v1_12);
                                                                                                StringBuilder v7_2 = new StringBuilder();
                                                                                                v7_2.append("个人信息内容---");
                                                                                                v7_2.append(v1_14);
                                                                                                com.yunke.util.j.a(v6_0, v7_2.toString());
                                                                                                v1_13 = kotlin.Unit.INSTANCE;
                                                                                            }
                                                                                        }
                                                                                        if (v1_13 == null) {
                                                                                            return 1;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return 1;
                                                                                }
                                                                            }
                                                                            if (!v4_1.N()) {
                                                                                break;
                                                                            }
                                                                            com.yunke.rpa.api.By.h(v8_1, 0, 0, 2, 0);
                                                                            v8_1.P0(1000);
                                                                            com.yunke.util.j.a(v14.n(), "不是个人信息内容---返回");
                                                                            break;
                                                                        } else {
                                                                        }
                                                                    }
                                                                    if (v1_19 == null) {
                                                                        if (v4_1.R(v0_14)) {
                                                                            break;
                                                                        }
                                                                        v8_1.P0(2000);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    if (v1_19 == null) {
                                                                        if (v4_1.R(v0_14)) {
                                                                            break;
                                                                        }
                                                                        v8_1.P0(2000);
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                if (v1_19 == null) {
                                                                    if (v4_1.R(v0_14)) {
                                                                        break;
                                                                    }
                                                                    v8_1.P0(2000);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            if (v1_19 == null) {
                                                                if (v4_1.R(v0_14)) {
                                                                    break;
                                                                }
                                                                com.yunke.rpa.api.By.a.P0(2000);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        if (v1_19 == null) {
                                                            if (v4_1.R(v0_14)) {
                                                                break;
                                                            }
                                                            com.yunke.rpa.api.By.a.P0(2000);
                                                            break;
                                                        }
                                                    }
                                                    v1_19--;
                                                } else {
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
                            } else {
                                return 0;
                            }
                        } else {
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
            kotlin.Unit v1_21 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("报错-----");
            v2_2.append(String v0_13);
            com.yunke.util.j.a(v1_21, v2_2.toString());
        }
        if (!com.yunke.helper.script.followers.TiktokFollowersScript.a.G()) {
        } else {
            return 1;
        }
    }

    static synthetic boolean m(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.l(p1, p2);
    }

    private final void n(String p2)
    {
        if (!com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.i.contains(p2)) {
            com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.i.add(p2);
        }
        return;
    }

    private final void o()
    {
        String v0_3 = com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.j = (com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.j + 1);
        String v1_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("checkVideo scroll=");
        v3_1.append(v0_3);
        v3_1.append(" videoMatcheCount=");
        v3_1.append(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.j);
        com.yunke.util.j.a(v1_1, v3_1.toString());
        return;
    }

    private final boolean q(com.yunke.repository.model.TiktokFollowersTaskModel p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(2000);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进视频列表--有作品");
        if (!this.f()) {
            return 0;
        } else {
            if (com.yunke.helper.script.followers.TiktokFollowersScript.a.G()) {
                this.o();
                v0.P0(1000);
            }
            return this.c(p4, p5);
        }
    }

    static synthetic boolean r(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.q(p1, p2);
    }

    public static synthetic boolean t(com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.s(p1, p2, p3);
    }

    private final com.yunke.repository.model.TiktokFollowersPushTaskModel u()
    {
        com.yunke.repository.model.TiktokFollowersPushTaskModel v1_1 = new com.yunke.repository.model.TiktokFollowersPushTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        v1_1.setPlatform("tiktok");
        v1_1.setFollowSource(1);
        return com.yunke.helper.script.followers.TiktokFollowersScript.a.j(v1_1, "");
    }

    private final com.yunke.rpa.uni.UiObject v()
    {
        int v0_1 = com.yunke.rpa.api.By.a.q("android.widget.Button").x("的头像").w0(1).P(1000);
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1;
        }
    }

    public final String e()
    {
        return com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.l;
    }

    public final void k()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        if (v0.q("android.widget.ImageView").v("放大评论区").w0(1).P(1000) != null) {
            com.yunke.rpa.uni.UiObject v1_4 = v0.q("android.widget.ImageView").v("关闭").w0(1).P(1000);
            if (v1_4 != null) {
                com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
                v0.P0(1000);
            }
        }
        return;
    }

    public final void p(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.l = p2;
        return;
    }

    public final boolean s(com.yunke.repository.model.TiktokFollowersTaskModel p3, com.yunke.repository.db.table.AppInstanceModel p4, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mine");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进抖音公域吸粉");
        if (p3) {
            if ((!com.yunke.helper.script.followers.TiktokFollowersScript.a.L()) || (!p3.getKeywords().isEmpty())) {
                com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.b = p5;
                com.yunke.rpa.api.By.a.P0(1000);
                return this.q(p3, p4);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
