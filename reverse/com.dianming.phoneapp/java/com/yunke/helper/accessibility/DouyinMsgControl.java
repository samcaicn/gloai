package com.yunke.helper.accessibility;
public final class DouyinMsgControl extends com.yunke.helper.accessibility.BaseMsgControl {
    public static final int o = 8;
    private final String k;
    private final int l;
    private final boolean m;
    private final java.util.Set n;

    static DouyinMsgControl()
    {
        return;
    }

    public DouyinMsgControl(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "mContext");
        super(p7);
        super.k = "com.ss.android.ugc.aweme";
        super.l = 1;
        String v2 = "更多";
        super.n = kotlin.collections.SetsKt.setOf(new String[] {"关注", "可点亮"}));
        return;
    }

    private final String s(java.util.List p6)
    {
        if ((p6 != null) && (!p6.isEmpty())) {
            int v1_2 = p6.size();
            String v3 = 0;
            if (v1_2 == 1) {
                String v6_3 = ((com.yunke.rpa.uni.UiObject) p6.get(0)).Q0();
                if (v6_3 != null) {
                    v3 = v6_3.toString();
                }
                if (v3 != null) {
                    return v3;
                } else {
                    return "";
                }
            } else {
                if (v1_2 == 2) {
                    String v6_6 = ((com.yunke.rpa.uni.UiObject) p6.get(1)).Q0();
                    if (v6_6 != null) {
                        v3 = v6_6.toString();
                    }
                    if (v3 != null) {
                        return v3;
                    } else {
                        return "";
                    }
                } else {
                    String v6_8 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(p6));
                    if (v6_8 != null) {
                        String v6_9 = v6_8.Q0();
                        if (v6_9 != null) {
                            v3 = v6_9.toString();
                        }
                    }
                    if (v3 != null) {
                        return v3;
                    } else {
                        return "";
                    }
                }
            }
        } else {
            return "";
        }
    }

    private final com.yunke.rpa.uni.UiObject t()
    {
        com.yunke.rpa.uni.UiObject v0_7 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(500);
        if ((v0_7 != null) && (!v0_7.isEmpty())) {
            return ((com.yunke.rpa.uni.UiObject) v0_7.get(0));
        } else {
            int v1_3 = this.k();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v1_3);
            v2_1.append("-------- 抖音会话--RecyclerView 未找到");
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            return 0;
        }
    }

    private final String u(com.yunke.rpa.uni.UiObject p9)
    {
        String v9_3 = p9.l().top;
        String v0_8 = com.blankj.utilcode.util.g1.i();
        String v1_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).F(1000);
        if (v1_5 == null) {
            v1_5 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v3_2 = new java.util.ArrayList();
        String v1_6 = v1_5.iterator();
        while (v1_6.hasNext()) {
            Object v4_2 = v1_6.next();
            if (((com.yunke.rpa.uni.UiObject) v4_2).l().bottom <= (v9_3 + 80)) {
                v3_2.add(v4_2);
            }
        }
        String v1_8 = new java.util.ArrayList();
        String v3_3 = v3_2.iterator();
        while(true) {
            boolean v5_0 = 0;
            if (!v3_3.hasNext()) {
                break;
            }
            Object v4_1 = v3_3.next();
            int v6_6 = ((com.yunke.rpa.uni.UiObject) v4_1).Q0();
            if (v6_6 != 0) {
                v5_0 = v6_6.toString();
            }
            if (!v5_0) {
                v5_0 = "";
            }
            if ((v5_0.length() > 0) && (!this.n.contains(v5_0))) {
                v1_8.add(v4_1);
            }
        }
        String v3_5;
        String v1_9 = v1_8.iterator();
        if (v1_9.hasNext()) {
            v3_5 = v1_9.next();
            if (v1_9.hasNext()) {
                Object v4_9 = ((com.yunke.rpa.uni.UiObject) v3_5).l().top;
                do {
                    int v6_10 = v1_9.next();
                    int v7_5 = ((com.yunke.rpa.uni.UiObject) v6_10).l().top;
                    if (v4_9 > v7_5) {
                        v3_5 = v6_10;
                        v4_9 = v7_5;
                    }
                } while(v1_9.hasNext());
            }
        } else {
            v3_5 = 0;
        }
        String v1_13;
        String v3_6 = ((com.yunke.rpa.uni.UiObject) v3_5);
        if (v3_6 == null) {
            v1_13 = 0;
        } else {
            String v1_11 = v3_6.Q0();
            if (v1_11 == null) {
            } else {
                String v1_12 = v1_11.toString();
                if (v1_12 == null) {
                } else {
                    v1_13 = kotlin.text.StringsKt.trim(v1_12).toString();
                }
            }
        }
        if ((v1_13 != null) && (v1_13.length() != 0)) {
            return v1_13;
        } else {
            String v0_5;
            String v1_20 = com.yunke.rpa.api.By.a.q("android.widget.Button").w("的头像").w0(1).F(500);
            if (v1_20 == null) {
                v0_5 = 0;
            } else {
                String v2_10 = new java.util.ArrayList();
                String v1_21 = v1_20.iterator();
                while (v1_21.hasNext()) {
                    Object v4_0 = v1_21.next();
                    int v6_2 = ((com.yunke.rpa.uni.UiObject) v4_0).l();
                    if ((v6_2.top >= v9_3) && (v6_2.left < (v0_8 / 2))) {
                        v2_10.add(v4_0);
                    }
                }
                String v0_1 = new java.util.ArrayList();
                String v1_0 = v2_10.iterator();
                while (v1_0.hasNext()) {
                    String v2_5 = ((com.yunke.rpa.uni.UiObject) v1_0.next()).F();
                    if (v2_5 != null) {
                        v0_1.add(v2_5);
                    }
                }
                String v0_3 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v0_1));
                if (v0_3 == null) {
                } else {
                    String v0_4 = kotlin.text.StringsKt.removeSuffix(v0_3, "的头像");
                    if (v0_4 == null) {
                    } else {
                        v0_5 = kotlin.text.StringsKt.trim(v0_4).toString();
                    }
                }
            }
            if ((v0_5 != null) && (v0_5.length() != 0)) {
                return v0_5;
            } else {
                String v1_3 = this.k();
                String v2_2 = new StringBuilder();
                v2_2.append(v1_3);
                v2_2.append("-------- 抖音会话--顶部标题未找到--rvTop=");
                v2_2.append(v9_3);
                com.yunke.util.LogUtils.a.c(v2_2.toString());
                return 0;
            }
        }
    }

    private final boolean v(com.yunke.rpa.uni.UiObject p3)
    {
        if (p3 != 0) {
            if (p3.l().left >= (com.blankj.utilcode.util.g1.i() / 2)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean w(String p6)
    {
        if ((p6) && ((p6.length() != 0) && ((!kotlin.text.StringsKt.contains$default(p6, "你们已互相关注对方", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "撤回了一条消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "对方关注或回复你之前", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "可以开始聊天了", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "「温馨提示」", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "可发送一条文字消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "可点亮火花", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p6, "您已进入咨询会话", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p6, "你已进入咨询会话", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p6, "您已进入咨询服务模式", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "你已进入企业号咨询会话", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p6, "已连续聊天", 0, 2, 0))))))))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    protected Object f(boolean p21, kotlin.coroutines.Continuation p22)
    {
        com.yunke.repository.db.table.MsgKeywordModel v0_0 = this;
        if (com.yunke.helper.task.TaskId.get().mCurrentId < 0) {
            com.yunke.util.LogUtils v1_6 = this.t();
            if (v1_6 != null) {
                String v9 = this.u(v1_6);
                if (v9 != null) {
                    com.yunke.repository.db.table.MsgKeywordModel v2_2 = new java.util.ArrayList();
                    java.util.Date v5 = java.util.Calendar.getInstance().getTime();
                    int v3_1 = v1_6.p();
                    int v6_2 = this.k();
                    String v7_2 = new StringBuilder();
                    v7_2.append(v6_2);
                    v7_2.append("-------- 抖音会话--title=");
                    v7_2.append(v9);
                    v7_2.append(" childCount=");
                    v7_2.append(v3_1);
                    com.yunke.util.LogUtils.a.c(v7_2.toString());
                    String v4_0 = "";
                    int v6_1 = 0;
                    while (v6_1 < v3_1) {
                        com.yunke.repository.db.table.MsgKeywordModel v0_1;
                        int v17;
                        int v18;
                        String v7_3 = v1_6.o(v6_1);
                        if ((v7_3 == null) || (!v7_3.isVisibleToUser())) {
                            v0_1 = v2_2;
                            v18 = v3_1;
                            v17 = v6_1;
                        } else {
                            int v11_3;
                            int v8_3 = com.yunke.rpa.api.By.a;
                            String v10_6 = v0_0.v(v7_3.N(v8_3.q("android.widget.Button").w0(1)));
                            if (v10_6 == null) {
                                v11_3 = "我";
                            } else {
                                v11_3 = v9;
                            }
                            String v7_5 = v0_0.s(v7_3.I(v8_3.q("android.widget.TextView")));
                            if ((v7_5.length() != 0) && (!v0_0.w(v7_5))) {
                                String v10_0;
                                int v8_8 = new StringBuilder();
                                v8_8.append(v4_0);
                                v8_8.append(";");
                                v8_8.append(v7_5);
                                v8_8.append(";");
                                v8_8.append(v11_3);
                                String v4_5 = v8_8.toString();
                                if (v10_6 == null) {
                                    v0_1 = v2_2;
                                    v18 = v3_1;
                                    v17 = v6_1;
                                    v10_0 = v7_5;
                                } else {
                                    v10_0 = v7_5;
                                    v17 = v6_1;
                                    v18 = v3_1;
                                    v0_1 = v2_2;
                                    v0_1.add(new com.yunke.repository.db.table.MsgKeywordModel(0, v4_5, v5, 0, "我", 0, v9, v10_0, 2, v0_0.getPackageName(), 0, 0, 3113, 0));
                                }
                                v4_0 = v10_0;
                            }
                        }
                        v6_1 = (v17 + 1);
                        v2_2 = v0_1;
                        v3_1 = v18;
                        v0_0 = this;
                    }
                    com.yunke.repository.db.table.MsgKeywordModel v0_2 = v2_2;
                    com.yunke.repository.db.table.MsgKeywordModel v2_4 = this.k();
                    int v3_3 = v0_2.size();
                    String v4_3 = new StringBuilder();
                    v4_3.append(v2_4);
                    v4_3.append("-------- 抖音采集结果--title=");
                    v4_3.append(v9);
                    v4_3.append(" size=");
                    v4_3.append(v3_3);
                    com.yunke.util.LogUtils.a.c(v4_3.toString());
                    return v0_2;
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public String getPackageName()
    {
        return this.k;
    }

    public int i()
    {
        return this.l;
    }

    public boolean j()
    {
        return this.m;
    }

    public boolean l()
    {
        return com.yunke.helper.ui.wxWindows.FloatWindowManager.a.l();
    }

    public boolean m()
    {
        return com.yunke.helper.ui.wxWindows.FloatWindowManager.a.k();
    }
}
