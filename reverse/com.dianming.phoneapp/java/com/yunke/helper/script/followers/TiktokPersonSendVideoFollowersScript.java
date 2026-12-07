package com.yunke.helper.script.followers;
public final class TiktokPersonSendVideoFollowersScript {
    public static final com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript a;
    private static com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel b;
    private static java.util.List c;
    private static String d;
    private static int e;
    private static String f;
    private static boolean g;
    private static java.util.List h;
    private static int i;
    private static String j;
    private static int k;
    public static final int l;

    static TiktokPersonSendVideoFollowersScript()
    {
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.a = new com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript();
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.c = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.d = "";
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.f = "";
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.h = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.j = "";
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.l = 8;
        return;
    }

    private TiktokPersonSendVideoFollowersScript()
    {
        return;
    }

    private final boolean a(com.yunke.repository.model.TokerExecuteVideoModel p35, com.yunke.repository.model.TiktokFollowersTaskModel p36)
    {
        void v0 = this;
        com.yunke.rpa.uni.UiObject v1_0 = 0;
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.k = 0;
        long v2_1 = new java.util.ArrayList();
        java.util.ListIterator v3_5 = 0;
        while(true) {
            com.yunke.helper.script.followers.TiktokFollowersScript v4_14 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
            if (!v4_14.k()) {
                if (!v4_14.O()) {
                    int v11_0;
                    com.yunke.helper.script.followers.TiktokFollowersScript v4_0 = com.yunke.rpa.api.By.a;
                    int v5_3 = v4_0.q("androidx.recyclerview.widget.RecyclerView").P(1000);
                    StringBuilder v8_0 = com.yunke.helper.script.Script.a;
                    String v9_0 = v8_0.n();
                    boolean v10_6 = 1;
                    if (v5_3 == 0) {
                        v11_0 = v1_0;
                    } else {
                        v11_0 = 1;
                    }
                    int v12_7 = new StringBuilder();
                    v12_7.append("commentRvNode!=null ");
                    v12_7.append(v11_0);
                    v12_7.append(" ");
                    com.yunke.util.j.a(v9_0, v12_7.toString());
                    if (v5_3 != 0) {
                        com.yunke.helper.script.followers.TiktokFollowersScript v4_13 = v5_3.I(v4_0.q("FrameLayout").j(v5_3.l()).w0(1));
                        StringBuilder v8_5 = v8_0.n();
                        String v9_9 = v4_13.size();
                        int v12_15 = new StringBuilder();
                        v12_15.append("commentFrameArrayNode ");
                        v12_15.append(v9_9);
                        v12_15.append(" ");
                        com.yunke.util.j.a(v8_5, v12_15.toString());
                        if (!v4_13.isEmpty()) {
                            StringBuilder v8_7 = com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.k;
                            com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.k = (v4_13.size() + v8_7);
                            String v9_13 = v4_13.size();
                            int v11_1 = v1_0;
                            int v12_6 = v11_1;
                            while (v11_1 < v9_13) {
                                if (!com.yunke.helper.script.followers.TiktokFollowersScript.a.k()) {
                                    v8_7 += v10_6;
                                    int v12_20 = ((com.yunke.rpa.uni.UiObject) v4_13.get(v11_1)).F();
                                    Object v15 = "";
                                    if (v12_20 == 0) {
                                        v12_20 = "";
                                    }
                                    com.yunke.rpa.uni.UiObject v1_6;
                                    v0 = v0.h(v12_20);
                                    com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_21 = com.yunke.helper.script.Script.a.n();
                                    boolean v7_0 = ((com.yunke.rpa.uni.UiObject) v4_13.get(v11_1)).R0();
                                    com.yunke.rpa.uni.UiObject v1_2 = new StringBuilder();
                                    v1_2.append("commentFrameArrayNode visibleToUser=");
                                    v1_2.append(v7_0);
                                    v1_2.append(" desc=");
                                    v1_2.append(v12_20);
                                    v1_2.append("--number");
                                    v1_2.append(v8_7);
                                    v1_2.append("----commentMatcheCount");
                                    v1_2.append(com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.k);
                                    com.yunke.util.j.a(v6_21, v1_2.toString());
                                    if ((v12_20.length() <= 0) || (!kotlin.text.StringsKt.contains$default(v12_20, ",", 0, 2, 0))) {
                                        v1_6 = "";
                                    } else {
                                        boolean v7_7;
                                        int v16_0 = v12_20;
                                        com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_1 = kotlin.text.StringsKt.split$default(v16_0, new String[] {","}), 0, 0, 6, 0);
                                        boolean v7_5 = v6_1.size();
                                        if (v7_5 == 4) {
                                            v15 = v6_1.get(0);
                                            v7_7 = v6_1.get(1);
                                            v6_1.get(2);
                                        } else {
                                            Object v17_1;
                                            if (v7_5 == 5) {
                                                v15 = v6_1.get(0);
                                                v17_1 = v6_1.get(1);
                                                v6_1.get(2);
                                                v6_1.get(3);
                                            } else {
                                                if (v7_5 == 6) {
                                                    v15 = v6_1.get(0);
                                                    v17_1 = v6_1.get(2);
                                                    v6_1.get(3);
                                                    v6_1.get(4);
                                                } else {
                                                    v7_7 = "";
                                                    Object v24_0 = kotlin.text.StringsKt.replace$default(v16_0, ",回复 按钮,", "", 0, 4, 0);
                                                    if (android.text.TextUtils.isEmpty(v24_0)) {
                                                        v1_6 = v15;
                                                        v15 = v7_7;
                                                    } else {
                                                        com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_8 = new StringBuilder();
                                                        v6_8.append(v15);
                                                        v6_8.append(",");
                                                        Object v33 = v15;
                                                        v15 = kotlin.text.StringsKt.replace$default(v24_0, v6_8.toString(), "", 0, 4, 0);
                                                        v1_6 = v33;
                                                    }
                                                    com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_9 = p36.getKeywords();
                                                    boolean v7_11 = new java.util.ArrayList();
                                                    com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_10 = v6_9.iterator();
                                                    while (v6_10.hasNext()) {
                                                        boolean v10_11 = v6_10.next();
                                                        int v16_2 = v3_5;
                                                        Object v17_3 = v6_10;
                                                        if (kotlin.text.StringsKt.contains$default(((CharSequence) v15), ((String) v10_11), 0, 2, 0)) {
                                                            v7_11.add(v10_11);
                                                        }
                                                        v3_5 = v16_2;
                                                        v6_10 = v17_3;
                                                    }
                                                    int v16_1 = v3_5;
                                                    if (!v7_11.isEmpty()) {
                                                        java.util.ListIterator v3_1 = kotlin.collections.CollectionsKt.joinToString$default(v7_11, ",", 0, 0, 0, 0, 0, 62, 0);
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1, com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.j)) {
                                                            com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.j = ((String) v15);
                                                            boolean v7_13 = new StringBuilder();
                                                            v7_13.append(v15);
                                                            v7_13.append(" 匹配到筛选词 ");
                                                            v7_13.append(v3_1);
                                                            com.yunke.helper.script.followers.TiktokFollowersScript.a.Q(v7_13.toString());
                                                        }
                                                        java.util.ListIterator v3_4 = v2_1.listIterator(v2_1.size());
                                                        while (v3_4.hasPrevious()) {
                                                            com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v6_17 = v3_4.previous();
                                                            boolean v7_15 = ((com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel) v6_17);
                                                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v7_15.getNickName(), v1_6)) && (kotlin.jvm.internal.Intrinsics.areEqual(v7_15.getComment(), v15))) {
                                                            }
                                                            if (((com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel) v6_17) == null) {
                                                                com.yunke.rpa.uni.UiObject v1_10 = ((com.yunke.rpa.uni.UiObject) v4_13.get(v11_1));
                                                                if (v1_10 == null) {
                                                                    com.yunke.rpa.uni.UiObject v1_12 = com.yunke.helper.script.Script.a.n();
                                                                    java.util.ListIterator v3_6 = v4_13.size();
                                                                    boolean v7_19 = new StringBuilder();
                                                                    v7_19.append("checkComment forIndex=");
                                                                    v7_19.append(v11_1);
                                                                    v7_19.append(" size=");
                                                                    v7_19.append(v3_6);
                                                                    com.yunke.util.j.a(v1_12, v7_19.toString());
                                                                    if (v11_1 != (v4_13.size() - 1)) {
                                                                        v3_5 = v16_1;
                                                                    } else {
                                                                        if (com.yunke.helper.script.followers.TiktokFollowersScript.a.R(v5_3)) {
                                                                            v3_5 = 1;
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.uni.UiObject v1_17 = v0.b(v1_10, p35.getTitle(), p36);
                                                                    java.util.ListIterator v3_9 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                                                                    if (!v3_9.k()) {
                                                                        boolean v7_20;
                                                                        com.yunke.helper.script.followers.TiktokFollowersScript v4_3 = com.yunke.helper.script.Script.a.n();
                                                                        if (v1_17 != null) {
                                                                            v7_20 = 0;
                                                                        } else {
                                                                            v7_20 = 1;
                                                                        }
                                                                        StringBuilder v8_4 = new StringBuilder();
                                                                        v8_4.append("tiktokContactsModel ");
                                                                        v8_4.append(v7_20);
                                                                        com.yunke.util.j.a(v4_3, v8_4.toString());
                                                                        if (v1_17 != null) {
                                                                            if (v1_17.getCustomerType() == 0) {
                                                                                v3_9.g(v1_17);
                                                                            }
                                                                            com.yunke.rpa.uni.UiObject v1_18 = v1_17.getFollower();
                                                                            if (v1_18 == null) {
                                                                            } else {
                                                                                v2_1.add(v1_18);
                                                                            }
                                                                        } else {
                                                                            if (v3_9.R(v5_3)) {
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                }
                                                                com.yunke.rpa.uni.UiObject v1_20 = com.yunke.rpa.api.By.a;
                                                                int v5_6 = com.yunke.rpa.uni.BySelector.Q(v1_20.q("TextView").n0("已折叠部分评论"), 0, 1, 0);
                                                                String v9_4 = com.yunke.rpa.uni.BySelector.Q(v1_20.q("TextView").n0("展开"), 0, 1, 0);
                                                                if ((v9_4 == null) || (v5_6 == 0)) {
                                                                    int v5_10 = com.yunke.rpa.uni.BySelector.Q(v1_20.q("android.widget.Button").n0("去评论"), 0, 1, 0);
                                                                    if ((com.yunke.rpa.uni.BySelector.Q(v1_20.q("TextView").n0("暂时没有更多了"), 0, 1, 0) == null) && (v5_10 == 0)) {
                                                                        com.yunke.helper.script.followers.TiktokFollowersScript v4_9 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                                                                        if (!v4_9.F()) {
                                                                            v4_9.Q("匹配下一个联系人");
                                                                            v1_20.P0(1500);
                                                                            if (v3_5 != null) {
                                                                                v1_0 = 0;
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            com.yunke.rpa.api.By.h(v1_20, 0, 0, 2, 0);
                                                                            v1_20.P0(1000);
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.uni.UiObject.s0(v9_4, 0, 0, 2, 0);
                                                                    v1_20.P0(1000);
                                                                    return 1;
                                                                }
                                                            }
                                                        }
                                                        v6_17 = 0;
                                                    }
                                                    v12_6 = v11_1;
                                                    v3_5 = v16_1;
                                                    v10_6 = 1;
                                                    v11_1++;
                                                    v1_0 = 0;
                                                }
                                            }
                                            v7_7 = v17_1;
                                        }
                                    }
                                } else {
                                    return v1_0;
                                }
                            }
                            v16_1 = v3_5;
                            v11_1 = v12_6;
                            v1_10 = 0;
                        } else {
                            return v1_0;
                        }
                    } else {
                        return v1_0;
                    }
                } else {
                    v4_14.Q("时间够了，进入下一个视频");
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

    private final boolean c(com.yunke.repository.model.TiktokFollowersTaskModel p31, com.yunke.repository.db.table.AppInstanceModel p32, com.yunke.repository.model.CompetitorsModel p33)
    {
        String v1_9 = p33.getName();
        void v2_10 = new StringBuilder();
        v2_10.append("进入");
        v2_10.append(v1_9);
        v2_10.append("的个人作品");
        com.yunke.helper.script.followers.TiktokFollowersScript.a.Q(v2_10.toString());
        while(true) {
            int v0_1 = com.yunke.rpa.api.By.a;
            v0_1.P0(1000);
            com.yunke.rpa.uni.UiObject v3_0 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
            if (!v3_0.k()) {
                if (!v3_0.E()) {
                    if (!v3_0.F()) {
                        long v13_8;
                        v3_0.S();
                        StringBuilder v7_3 = new com.yunke.repository.model.TokerExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                        com.yunke.repository.model.TiktokFollowersTaskModel v4_37 = v0_1.S0("直播间").w0(1).P(1500);
                        String v10_3 = com.yunke.helper.script.Script.a;
                        com.yunke.rpa.uni.UiObject v11_6 = v10_3.n();
                        if (v4_37 == null) {
                            v13_8 = 0;
                        } else {
                            v13_8 = v4_37.Q0();
                        }
                        String v14_4 = new StringBuilder();
                        v14_4.append("advNode！=null  liveNode !=null  liveNode text=");
                        v14_4.append(v13_8);
                        com.yunke.util.j.a(v11_6, v14_4.toString());
                        if (v4_37 == null) {
                            if (!v3_0.k()) {
                                long v9_6;
                                com.yunke.repository.model.TiktokFollowersTaskModel v4_44 = v0_1.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1).P(1500);
                                int v8_21 = v10_3.n();
                                if (v4_44 == null) {
                                    v9_6 = 0;
                                } else {
                                    v9_6 = 1;
                                }
                                String v14_5;
                                if (v4_44 == null) {
                                    v14_5 = 0;
                                } else {
                                    v14_5 = v4_44.Q0();
                                }
                                String v15_6 = new StringBuilder();
                                v15_6.append("titleNode ");
                                v15_6.append(v9_6);
                                v15_6.append("  text=");
                                v15_6.append(v14_5);
                                com.yunke.util.j.a(v8_21, v15_6.toString());
                                if (v4_44 != null) {
                                    void v2_1 = v4_44.Q0();
                                    if (kotlin.text.StringsKt.contains$default(v2_1, "@", 0, 2, 0)) {
                                        v2_1 = v2_1.substring(1);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "this as java.lang.String).substring(startIndex)");
                                    }
                                    String v14_0;
                                    com.yunke.rpa.api.By.Q0(v0_1, 0, 1, 0);
                                    v7_3.setAuthor(v2_1);
                                    int v8_5 = v0_1.X("com.ss.android.ugc.aweme:id/desc").m("TextView").w0(1).P(1000);
                                    if (v8_5 == 0) {
                                        v14_0 = "";
                                    } else {
                                        v14_0 = v8_5.Q0();
                                        if (v14_0 == null) {
                                        }
                                    }
                                    int v8_6;
                                    String v15_0 = v10_3.n();
                                    if (v8_5 == 0) {
                                        v8_6 = 0;
                                    } else {
                                        v8_6 = 1;
                                    }
                                    int v6_1 = new StringBuilder();
                                    v6_1.append("descNode ");
                                    v6_1.append(v8_6);
                                    v6_1.append("  text=");
                                    v6_1.append(v14_0);
                                    com.yunke.util.j.a(v15_0, v6_1.toString());
                                    if (!kotlin.text.StringsKt.contains$default(v14_0, "广告", 0, 2, 0)) {
                                        if (v14_0.length() == 0) {
                                            v14_0 = "暂无标题内容";
                                        }
                                        v7_3.setTitle(v14_0);
                                        String v1_7 = new StringBuilder();
                                        v1_7.append(v2_1);
                                        v1_7.append(v14_0);
                                        String v1_8 = v1_7.toString();
                                        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.f = v2_1;
                                        if (com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.c.contains(v1_8)) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_8, com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.d)) {
                                                com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.e = 0;
                                            } else {
                                                int v0_4 = com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.e;
                                                if (v0_4 <= 10) {
                                                    com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.e = (v0_4 + 1);
                                                } else {
                                                    com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.g = 1;
                                                    return 1;
                                                }
                                            }
                                            int v0_6 = v10_3.n();
                                            StringBuilder v7_1 = new StringBuilder();
                                            v7_1.append(com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.d);
                                            v7_1.append("---");
                                            v7_1.append(com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.e);
                                            com.yunke.util.j.a(v0_6, v7_1.toString());
                                            this.i();
                                            com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.d = v1_8;
                                            v3_0.Q("视频浏览过，准备匹配下一条视频");
                                        } else {
                                            com.yunke.rpa.uni.UiObject v3_2;
                                            com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.c.add(v1_8);
                                            int v0_11 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("TextView").z("发布时间：").w0(1), 0, 1, 0);
                                            void v2_7 = v10_3.n();
                                            if (v0_11 == 0) {
                                                v3_2 = 0;
                                            } else {
                                                v3_2 = 1;
                                            }
                                            com.yunke.repository.model.TiktokFollowersTaskModel v4_5;
                                            if (v0_11 == 0) {
                                                v4_5 = 0;
                                            } else {
                                                v4_5 = v0_11.F();
                                            }
                                            int v6_3;
                                            if (v0_11 == 0) {
                                                v6_3 = 0;
                                            } else {
                                                v6_3 = v0_11.Q0();
                                            }
                                            String v21;
                                            int v8_8 = new StringBuilder();
                                            v8_8.append("releaseTime ");
                                            v8_8.append(v3_2);
                                            v8_8.append("  desc=");
                                            v8_8.append(v4_5);
                                            v8_8.append(" text=");
                                            v8_8.append(v6_3);
                                            com.yunke.util.j.a(v2_7, v8_8.toString());
                                            if (v0_11 == 0) {
                                                v21 = "";
                                            } else {
                                                int v0_12 = v0_11.Q0();
                                                if (v0_12 != 0) {
                                                    v21 = v0_12;
                                                }
                                            }
                                            if (!android.text.TextUtils.isEmpty(v21)) {
                                                int v0_15 = kotlin.text.StringsKt.split$default(v21, new String[] {" "}), 0, 0, 6, 0).iterator();
                                                while (v0_15.hasNext()) {
                                                    com.yunke.repository.model.TiktokFollowersTaskModel v4_11 = ((String) v0_15.next());
                                                    if (kotlin.text.StringsKt.startsWith$default(v4_11, "发布时间：", 0, 2, 0)) {
                                                        String v1_12 = v4_11.substring(5);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "this as java.lang.String).substring(startIndex)");
                                                        int v0_17 = com.yunke.common.util.DateUtils.a.b(v1_12);
                                                        String v1_14 = com.yunke.helper.script.Script.a.n();
                                                        com.yunke.repository.model.TiktokFollowersTaskModel v4_13 = new StringBuilder();
                                                        v4_13.append(" videoReleaseTime=");
                                                        v4_13.append(v0_17);
                                                        com.yunke.util.j.a(v1_14, v4_13.toString());
                                                        break;
                                                    }
                                                }
                                            }
                                            int v0_19 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                                            if (!v0_19.k()) {
                                                String v10_1;
                                                String v1_16 = com.yunke.rpa.api.By.a;
                                                int v6_11 = com.yunke.rpa.uni.BySelector.Q(v1_16.q("LinearLayout").r(1).w("点赞").w0(int v8_10), 0, 1, 0);
                                                com.yunke.rpa.uni.UiObject v11_4 = com.yunke.rpa.uni.BySelector.Q(v1_16.q("LinearLayout").r(1).w("评论").w0(1), 0, 1, 0);
                                                com.yunke.repository.model.TiktokFollowersTaskModel v4_19 = com.yunke.rpa.uni.BySelector.Q(v1_16.q("LinearLayout").r(1).w("收藏").w0(v8_10), 0, 1, 0);
                                                int v8_12 = com.yunke.helper.script.Script.a;
                                                long v9_4 = v8_12.n();
                                                if (v6_11 == 0) {
                                                    v10_1 = 0;
                                                } else {
                                                    v10_1 = 1;
                                                }
                                                int v6_12;
                                                if (v6_11 == 0) {
                                                    v6_12 = 0;
                                                } else {
                                                    v6_12 = v6_11.F();
                                                }
                                                String v15_2;
                                                if (v11_4 == null) {
                                                    v15_2 = 0;
                                                } else {
                                                    v15_2 = 1;
                                                }
                                                int v5_5;
                                                if (v11_4 == null) {
                                                    v5_5 = 0;
                                                } else {
                                                    v5_5 = v11_4.F();
                                                }
                                                int v12_0;
                                                if (v4_19 == null) {
                                                    v12_0 = 0;
                                                } else {
                                                    v12_0 = 1;
                                                }
                                                com.yunke.repository.model.TiktokFollowersTaskModel v4_20;
                                                if (v4_19 == null) {
                                                    v4_20 = 0;
                                                } else {
                                                    v4_20 = v4_19.F();
                                                }
                                                com.yunke.rpa.uni.UiObject v3_7;
                                                boolean v22_1 = v8_12;
                                                int v8_14 = new StringBuilder();
                                                v8_14.append("videoLiveNode ");
                                                v8_14.append(v10_1);
                                                v8_14.append("  desc=");
                                                v8_14.append(v6_12);
                                                v8_14.append(" videoCommentNode=");
                                                v8_14.append(v15_2);
                                                v8_14.append(" desc=");
                                                v8_14.append(v5_5);
                                                v8_14.append("  videoCollectionNode=");
                                                v8_14.append(v12_0);
                                                v8_14.append(" desc=");
                                                v8_14.append(v4_20);
                                                com.yunke.util.j.a(v9_4, v8_14.toString());
                                                if (v11_4 == null) {
                                                    v3_7 = "";
                                                } else {
                                                    v3_7 = v11_4.F();
                                                    if (v3_7 == null) {
                                                    }
                                                }
                                                if ((v3_7.length() <= 0) || ((v3_7.length() <= 2) || (!kotlin.text.StringsKt.endsWith$default(v3_7, "，按钮", 0, 2, 0)))) {
                                                    long v13_5 = "";
                                                } else {
                                                    int v24_1 = v3_7;
                                                    com.yunke.rpa.uni.UiObject v3_9 = v24_1.substring(2, kotlin.text.StringsKt.indexOf$default(v24_1, "，按钮", 0, 0, 6, 0));
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "this as java.lang.String…ing(startIndex, endIndex)");
                                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_9, "写评论")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_9, "评论"))) {
                                                    } else {
                                                        v13_5 = v3_9;
                                                    }
                                                }
                                                if (v13_5.length() <= 0) {
                                                    v0_19.Q("视频时没有评论 准备匹配下一条视频");
                                                    this.i();
                                                } else {
                                                    int v8_16;
                                                    com.yunke.rpa.uni.UiObject v3_11 = v22_1.n();
                                                    if (v11_4 == null) {
                                                        v8_16 = 0;
                                                    } else {
                                                        v8_16 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v11_4, 0, 0, 2, 0));
                                                    }
                                                    com.yunke.repository.model.TiktokFollowersTaskModel v4_33 = new StringBuilder();
                                                    v4_33.append("videoCommentNode commentCount=");
                                                    v4_33.append(v13_5);
                                                    v4_33.append("click= ");
                                                    v4_33.append(v8_16);
                                                    v4_33.append(" ");
                                                    com.yunke.util.j.a(v3_11, v4_33.toString());
                                                    v1_16.P0(1000);
                                                    v0_19.Q("准备筛选评论");
                                                    com.yunke.rpa.uni.UiObject v3_12 = this.a(v7_3, p31);
                                                    if (!v0_19.k()) {
                                                        if (!v0_19.F()) {
                                                            if (v3_12 != null) {
                                                                break;
                                                            }
                                                            com.yunke.rpa.uni.UiObject v3_15 = com.yunke.rpa.uni.BySelector.Q(v1_16.q("android.widget.ImageView").v("关闭"), 0, 1, 0);
                                                            int v0_24 = com.yunke.rpa.uni.BySelector.Q(v1_16.q("android.widget.ImageView").v("放大评论区"), 0, 1, 0);
                                                            if ((v3_15 != null) && (v0_24 != 0)) {
                                                                com.yunke.rpa.uni.UiObject.s0(v3_15, 0, 0, 2, 0);
                                                                v1_16.P0(1000);
                                                            }
                                                            this.i();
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
                                        }
                                    } else {
                                        v3_0.Q("出现广告准备匹配下一条视频");
                                        this = this.i();
                                    }
                                } else {
                                    this = this.i();
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            v3_0.Q("出现直播间准备匹配下一条视频");
                            this = this.i();
                        }
                        com.yunke.repository.model.TiktokFollowersTaskModel v4 = p31;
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
        this.i();
    }

    static synthetic boolean d(com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.c(p1, p2, p3);
    }

    private final boolean f()
    {
        String v0_0 = this.g();
        if (v0_0 != null) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进个人短视频列表--有rvView");
            String v2_0 = v0_0.p();
            if (v2_0 > null) {
                int v3_0 = 0;
                while (v3_0 < v2_0) {
                    android.view.accessibility.AccessibilityNodeInfo v4_0 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                    if (!v4_0.k()) {
                        android.view.accessibility.AccessibilityNodeInfo v4_1;
                        int v5_1 = v0_0.o(v3_0);
                        if (v5_1 != 0) {
                            v4_1 = v3_0;
                            int v3_1 = com.yunke.rpa.api.By.a;
                            if (v5_1.N(v3_1.R0("置顶")) == null) {
                                if (v4_1 > null) {
                                    com.yunke.rpa.api.By.x(v3_1, v5_1.unwrap(), 0, 0, 4, 0);
                                    return 1;
                                }
                            } else {
                                com.yunke.rpa.api.By.x(v3_1, v5_1.unwrap(), 0, 0, 4, 0);
                                return 1;
                            }
                        } else {
                            if (v3_0 != (v2_0 - 1)) {
                                v4_1 = v3_0;
                            } else {
                                String v2_2 = com.yunke.helper.script.Script.a;
                                com.yunke.util.j.a(v2_2.n(), "closed0000000");
                                if (v4_0.R(v0_0)) {
                                    break;
                                }
                                com.yunke.util.j.a(v2_2.n(), "closed000");
                                return 0;
                            }
                        }
                        v3_0 = (v4_1 + 1);
                    } else {
                        return 0;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject g()
    {
        com.yunke.rpa.uni.UiObject v0_1 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
        if (v0_1 == null) {
            return 0;
        } else {
            return ((com.yunke.rpa.uni.UiObject) v0_1.get((v0_1.size() - 1)));
        }
    }

    private final void h(String p2)
    {
        if (!com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.h.contains(p2)) {
            com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.h.add(p2);
        }
        return;
    }

    private final void i()
    {
        String v0_3 = com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.i = (com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.i + 1);
        String v1_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("checkVideo scroll=");
        v3_1.append(v0_3);
        v3_1.append(" videoMatcheCount=");
        v3_1.append(com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.i);
        com.yunke.util.j.a(v1_1, v3_1.toString());
        return;
    }

    private final boolean k(com.yunke.repository.model.TiktokFollowersTaskModel p6, com.yunke.repository.db.table.AppInstanceModel p7, com.yunke.repository.model.CompetitorsModel p8)
    {
        boolean v0_0 = com.yunke.rpa.api.By.a;
        if (v0_0.q("android.widget.TextView").n0("还没有作品").w0(1).P(2000) == null) {
            v0_0.P0(2000);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进个人短视频列表--有作品");
            if (!this.f()) {
                return 0;
            } else {
                return this.c(p6, p7, p8);
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean l(com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.k(p1, p2, p3);
    }

    public static synthetic boolean n(com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.m(p1, p2, p3, p4);
    }

    public final String e()
    {
        return com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.j;
    }

    public final void j(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.j = p2;
        return;
    }

    public final boolean m(com.yunke.repository.model.TiktokFollowersTaskModel p3, com.yunke.repository.db.table.AppInstanceModel p4, com.yunke.repository.model.CompetitorsModel p5, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mine");
        if (p3) {
            if (!p3.getKeywords().isEmpty()) {
                com.yunke.helper.script.followers.TiktokPersonSendVideoFollowersScript.b = p6;
                return this.k(p3, p4, p5);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
