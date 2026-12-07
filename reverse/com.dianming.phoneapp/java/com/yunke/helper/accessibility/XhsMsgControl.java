package com.yunke.helper.accessibility;
public final class XhsMsgControl extends com.yunke.helper.accessibility.BaseMsgControl {
    public static final int o = 8;
    private final String k;
    private final int l;
    private final boolean m;
    private final java.util.Set n;

    static XhsMsgControl()
    {
        return;
    }

    public XhsMsgControl(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "mContext");
        super(p7);
        super.k = "com.xingin.xhs";
        super.l = 2;
        String v2 = "更多";
        super.n = kotlin.collections.SetsKt.setOf(new String[] {"关注", "聊天信息"}));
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

    private final com.yunke.rpa.uni.UiObject t(com.yunke.rpa.uni.UiObject p5)
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = p5.N(v0_0.q("android.widget.ImageView").x("头像").w0(1));
        if (v2_0 != null) {
            return v2_0;
        } else {
            return p5.N(v0_0.q("android.widget.ImageView").w0(1));
        }
    }

    private final com.yunke.rpa.uni.UiObject u()
    {
        com.yunke.rpa.uni.UiObject v0_7 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(500);
        if ((v0_7 != null) && (!v0_7.isEmpty())) {
            return ((com.yunke.rpa.uni.UiObject) v0_7.get(0));
        } else {
            int v1_3 = this.k();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v1_3);
            v2_1.append("-------- 小红书会话--RecyclerView 未找到");
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            return 0;
        }
    }

    private final String v(com.yunke.rpa.uni.UiObject p8)
    {
        String v8_2 = p8.l().top;
        CharSequence v0_0 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).F(300);
        String v1_1 = 0;
        if (v0_0 != null) {
            int v2_1 = new java.util.ArrayList();
            CharSequence v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                int v5_5;
                int v3_8 = v0_1.next();
                boolean v4_5 = ((com.yunke.rpa.uni.UiObject) v3_8);
                int v5_4 = v4_5.Q0();
                if (v5_4 == 0) {
                    v5_5 = 0;
                } else {
                    v5_5 = v5_4.toString();
                }
                if (v5_5 == 0) {
                    v5_5 = "";
                }
                if ((v5_5.length() > 0) && ((v4_5.l().bottom <= v8_2) && (!this.n.contains(v5_5)))) {
                    v2_1.add(v3_8);
                }
            }
            int v2_3;
            CharSequence v0_2 = v2_1.iterator();
            if (v0_2.hasNext()) {
                v2_3 = v0_2.next();
                if (v0_2.hasNext()) {
                    int v3_5 = ((com.yunke.rpa.uni.UiObject) v2_3).l().top;
                    do {
                        boolean v4_2 = v0_2.next();
                        int v5_3 = ((com.yunke.rpa.uni.UiObject) v4_2).l().top;
                        if (v3_5 > v5_3) {
                            v2_3 = v4_2;
                            v3_5 = v5_3;
                        }
                    } while(v0_2.hasNext());
                }
            } else {
                v2_3 = 0;
            }
            int v2_4 = ((com.yunke.rpa.uni.UiObject) v2_3);
            if (v2_4 != 0) {
                CharSequence v0_4 = v2_4.Q0();
                if (v0_4 != null) {
                    CharSequence v0_5 = v0_4.toString();
                    if (v0_5 != null) {
                        v1_1 = kotlin.text.StringsKt.trim(v0_5).toString();
                    }
                }
            }
            if ((v1_1 != null) && (v1_1.length() != 0)) {
                return v1_1;
            } else {
                int v2_5 = this.k();
                int v3_7 = new StringBuilder();
                v3_7.append(v2_5);
                v3_7.append("-------- 小红书会话--顶部标题未找到--rvTop=");
                v3_7.append(v8_2);
                com.yunke.util.LogUtils.a.c(v3_7.toString());
                return v1_1;
            }
        } else {
            return 0;
        }
    }

    private final boolean w(com.yunke.rpa.uni.UiObject p3)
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

    private final boolean x(String p6)
    {
        if ((p6) && ((p6.length() != 0) && ((!kotlin.text.StringsKt.contains$default(p6, "撤回了一条消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p6, "只能发送1条文字消息", 0, 2, 0))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean y(String p5)
    {
        if ((!com.yunke.helper.utils.DateTimeFormatterUtil.a.p(p5)) && ((!kotlin.text.StringsKt.startsWith$default(p5, "刚刚", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p5, "昨天", 0, 2, 0)) || (p5.length() >= 10)))) {
            return 0;
        } else {
            return 1;
        }
    }

    protected Object f(boolean p21, kotlin.coroutines.Continuation p22)
    {
        com.yunke.repository.db.table.MsgKeywordModel v0_0 = this;
        if (com.yunke.helper.task.TaskId.get().mCurrentId < 0) {
            com.yunke.util.LogUtils v1_6 = this.u();
            if (v1_6 != null) {
                String v9 = this.v(v1_6);
                if (v9 != null) {
                    com.yunke.repository.db.table.MsgKeywordModel v2_2 = new java.util.ArrayList();
                    java.util.Date v5 = java.util.Calendar.getInstance().getTime();
                    int v3_1 = v1_6.p();
                    int v6_2 = this.k();
                    String v7_2 = new StringBuilder();
                    v7_2.append(v6_2);
                    v7_2.append("-------- 小红书会话--title=");
                    v7_2.append(v9);
                    v7_2.append(" childCount=");
                    v7_2.append(v3_1);
                    com.yunke.util.LogUtils.a.c(v7_2.toString());
                    String v4_0 = "";
                    int v6_1 = 0;
                    while (v6_1 < v3_1) {
                        int v18;
                        int v17;
                        com.yunke.repository.db.table.MsgKeywordModel v0_1;
                        String v7_3 = v1_6.o(v6_1);
                        if ((v7_3 == null) || (!v7_3.isVisibleToUser())) {
                            v0_1 = v2_2;
                            v18 = v3_1;
                            v17 = v6_1;
                        } else {
                            String v10_2;
                            int v8_4 = v0_0.w(v0_0.t(v7_3));
                            if (v8_4 == 0) {
                                v10_2 = "我";
                            } else {
                                v10_2 = v9;
                            }
                            String v7_5 = v0_0.s(v7_3.I(com.yunke.rpa.api.By.a.q("android.widget.TextView")));
                            if ((v7_5.length() == 0) || ((v0_0.x(v7_5)) || (v0_0.y(v7_5)))) {
                            } else {
                                String v10_0;
                                int v11_8 = new StringBuilder();
                                v11_8.append(v4_0);
                                v11_8.append(";");
                                v11_8.append(v7_5);
                                v11_8.append(";");
                                v11_8.append(v10_2);
                                String v4_5 = v11_8.toString();
                                if (v8_4 == 0) {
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
                    v4_3.append("-------- 小红书采集结果--title=");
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
        return com.yunke.helper.ui.wxWindows.FloatWindowManager.a.q();
    }

    public boolean m()
    {
        return com.yunke.helper.ui.wxWindows.FloatWindowManager.a.p();
    }
}
