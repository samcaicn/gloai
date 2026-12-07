package com.yunke.helper.accessibility;
public class WechatMsgControl extends com.yunke.helper.accessibility.BaseMsgControl {
    public static final int p = 8;
    private final String k;
    private final int l;
    private final boolean m;
    private final java.util.List n;
    private String o;

    static WechatMsgControl()
    {
        return;
    }

    public WechatMsgControl(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        super(p2);
        super.k = "com.tencent.mm";
        super.m = 1;
        super.n = kotlin.collections.CollectionsKt.listOf("我通过了你的朋友验证请求，现在我们可以开始聊天了");
        super.o = "";
        return;
    }

    static synthetic Object s(com.yunke.helper.accessibility.WechatMsgControl p32, boolean p33, kotlin.coroutines.Continuation p34)
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId < 0) {
            if (p32.t() != null) {
                String v1_54 = p32.u();
                if (v1_54 != null) {
                    String v2_0 = p32.v();
                    if (v2_0 != null) {
                        String v3_0 = p32.w(v2_0);
                        String v5_2 = new StringBuilder();
                        v5_2.append("微信会话-------- title=");
                        v5_2.append(v2_0);
                        v5_2.append(" isGroup=");
                        v5_2.append(v3_0);
                        com.yunke.util.LogUtils.a.c(v5_2.toString());
                        String v4_4 = new java.util.ArrayList();
                        int v9_0 = java.util.Calendar.getInstance().getTime();
                        String v1_15 = v1_54.q().iterator();
                        String v5_3 = "";
                        String v21 = "";
                        String v22 = "";
                        while (v1_15.hasNext()) {
                            String v8_3;
                            String v23_2 = ((com.yunke.rpa.uni.UiObject) v1_15.next());
                            com.yunke.repository.db.table.MsgKeywordModel v6_5 = com.yunke.util.LogUtils.a;
                            if (v23_2 == null) {
                                v8_3 = 0;
                            } else {
                                v8_3 = v23_2.getClassName();
                            }
                            String v10_3 = new StringBuilder();
                            v10_3.append("微信会话-------- item--");
                            v10_3.append(v8_3);
                            v6_5.c(v10_3.toString());
                            p33 = v1_15;
                            String v1_0 = v6_5;
                            com.yunke.repository.db.table.MsgKeywordModel v6_0 = new com.yunke.repository.db.table.MsgKeywordModel(0, 0, v9_0, 0, 0, 0, 0, 0, 0, p32.getPackageName(), 0, 0, 3579, 0);
                            if (v3_0 != null) {
                                v6_0.setRoomid(v2_0);
                            }
                            String v7_0;
                            if (v23_2 == null) {
                                v7_0 = 0;
                            } else {
                                v7_0 = v23_2.r();
                            }
                            String v8_0;
                            if (v23_2 == null) {
                                v8_0 = 0;
                            } else {
                                v8_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v23_2.p());
                            }
                            String v10_0;
                            if (v23_2 == null) {
                                v10_0 = 0;
                            } else {
                                v10_0 = v23_2.Q0();
                            }
                            java.util.Iterator v11_0;
                            if (v23_2 == null) {
                                v11_0 = 0;
                            } else {
                                v11_0 = v23_2.F();
                            }
                            Integer v16_0;
                            String v18_1;
                            String v17_0;
                            String v20_0;
                            String v12_1 = new StringBuilder();
                            v12_1.append("微信会话-------item className=");
                            v12_1.append(v7_0);
                            v12_1.append("  childCount=");
                            v12_1.append(v8_0);
                            v12_1.append(" text=");
                            v12_1.append(v10_0);
                            v12_1.append(" desc=");
                            v12_1.append(v11_0);
                            v1_0.c(v12_1.toString());
                            if ((v23_2 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v23_2.r(), "android.widget.RelativeLayout")) || (v23_2.p() <= 0))) {
                                v16_0 = v3_0;
                                v20_0 = v4_4;
                                v17_0 = v5_3;
                                v18_1 = v9_0;
                            } else {
                                java.util.Iterator v11_6 = v23_2.q().iterator();
                                String v12_3 = v21;
                                String v13_1 = v22;
                                while (v11_6.hasNext()) {
                                    String v1_16;
                                    com.yunke.rpa.uni.UiObject v14_2 = ((com.yunke.rpa.uni.UiObject) v11_6.next());
                                    com.yunke.util.LogUtils v15_0 = com.yunke.util.LogUtils.a;
                                    if (v14_2 == null) {
                                        v1_16 = 0;
                                    } else {
                                        v1_16 = v14_2.r();
                                    }
                                    Integer v16_2;
                                    String v3_8;
                                    if (v14_2 == null) {
                                        v16_2 = v3_0;
                                        v3_8 = 0;
                                    } else {
                                        v16_2 = v3_0;
                                        v3_8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v14_2.p());
                                    }
                                    String v5_4;
                                    String v17_1;
                                    if (v14_2 == null) {
                                        v17_1 = v5_3;
                                        v5_4 = 0;
                                    } else {
                                        v17_1 = v5_3;
                                        v5_4 = v14_2.Q0();
                                    }
                                    String v18_2;
                                    int v9_1;
                                    if (v14_2 == null) {
                                        v18_2 = v9_0;
                                        v9_1 = 0;
                                    } else {
                                        v18_2 = v9_0;
                                        v9_1 = v14_2.F();
                                    }
                                    String v1_18;
                                    java.util.Iterator v19_1 = v11_6;
                                    java.util.Iterator v11_8 = new StringBuilder();
                                    String v20_1 = v4_4;
                                    v11_8.append("微信会话-------childItem className=");
                                    v11_8.append(v1_16);
                                    v11_8.append("  childCount=");
                                    v11_8.append(v3_8);
                                    v11_8.append(" text=");
                                    v11_8.append(v5_4);
                                    v11_8.append(" desc=");
                                    v11_8.append(v9_1);
                                    v15_0.c(v11_8.toString());
                                    if (v14_2 == null) {
                                        v1_18 = 0;
                                    } else {
                                        v1_18 = v14_2.getClassName();
                                    }
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_18, "android.widget.ImageView")) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_18, "android.widget.TextView")) {
                                            String v1_21 = v14_2.Q0();
                                            if (v14_2.U()) {
                                                String v3_15;
                                                v6_0.setMessage(v1_21);
                                                if (v16_2 == null) {
                                                    String v3_14 = new StringBuilder();
                                                    v3_14.append(v12_3);
                                                    v3_14.append(";");
                                                    v3_14.append(v1_21);
                                                    v3_14.append(";");
                                                    v3_14.append(v13_1);
                                                    v3_15 = v3_14.toString();
                                                } else {
                                                    String v3_17 = new StringBuilder();
                                                    v3_17.append(v12_3);
                                                    v3_17.append(";");
                                                    v3_17.append(v1_21);
                                                    v3_17.append(";");
                                                    v3_17.append(v2_0);
                                                    v3_17.append(";");
                                                    v3_17.append(v13_1);
                                                    v3_15 = v3_17.toString();
                                                }
                                                v6_0.setCombinationMsg(v3_15);
                                                v12_3 = v1_21;
                                            }
                                        }
                                    } else {
                                        String v1_22 = v14_2.F();
                                        if ((v1_22 == null) || (kotlin.text.StringsKt.contains$default(v1_22, "头像", 0, 2, 0) != 1)) {
                                            v13_1 = v17_1;
                                        } else {
                                            String v1_24 = v14_2.F();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_24);
                                            String v23_0 = v14_2.F();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v23_0);
                                            String v1_26 = v1_24.substring(0, kotlin.text.StringsKt.indexOf$default(v23_0, "头像", 0, 0, 6, 0));
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_26, "this as java.lang.String…ing(startIndex, endIndex)");
                                            if (v14_2.l().left <= 100) {
                                                v6_0.setCustomerWxNickName(v1_26);
                                                v6_0.setType(2);
                                                if (v16_2 == null) {
                                                    v6_0.setToNickName(p32.o);
                                                }
                                            } else {
                                                v6_0.setUserWxNickName(v1_26);
                                                p32.o = v1_26;
                                                v6_0.setType(1);
                                                if (v16_2 == null) {
                                                    v6_0.setToNickName(v2_0);
                                                }
                                            }
                                            v13_1 = v1_26;
                                        }
                                    }
                                    if (v6_0.getMessage().length() == 0) {
                                        String v1_29 = v6_0.getCustomerWxNickName();
                                        if ((v1_29 == null) || (v1_29.length() == 0)) {
                                            String v1_31 = v6_0.getUserWxNickName();
                                            if ((v1_31 == null) || (v1_31.length() == 0)) {
                                                v15_0.c("当前肯定没有获取到，尝试获取第二种方案");
                                                if (v14_2 != null) {
                                                    String v1_37 = v14_2.N(com.yunke.rpa.api.By.a.q("ImageView").w("头像"));
                                                    if (v1_37 != null) {
                                                        String v3_22 = v1_37.F();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_22);
                                                        String v25_1 = v1_37.F();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v25_1);
                                                        v13_1 = v3_22.substring(0, kotlin.text.StringsKt.indexOf$default(v25_1, "头像", 0, 0, 6, 0));
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_1, "this as java.lang.String…ing(startIndex, endIndex)");
                                                        if (v1_37.l().left <= 100) {
                                                            v6_0.setCustomerWxNickName(v13_1);
                                                            v6_0.setType(2);
                                                            if (v16_2 == null) {
                                                                v6_0.setToNickName(p32.o);
                                                            }
                                                        } else {
                                                            v6_0.setUserWxNickName(v13_1);
                                                            p32.o = v13_1;
                                                            v6_0.setType(1);
                                                            if (v16_2 == null) {
                                                                v6_0.setToNickName(v2_0);
                                                            }
                                                        }
                                                        String v1_44 = new StringBuilder();
                                                        v1_44.append("nickName----");
                                                        v1_44.append(v13_1);
                                                        v15_0.c(v1_44.toString());
                                                    }
                                                }
                                                if (v14_2 != null) {
                                                    String v1_51 = v14_2.N(com.yunke.rpa.api.By.a.q("TextView").b0(1).w0(1));
                                                    if (v1_51 != null) {
                                                        String v3_29;
                                                        String v1_52 = v1_51.Q0();
                                                        v6_0.setMessage(v1_52);
                                                        if (v16_2 == null) {
                                                            String v3_28 = new StringBuilder();
                                                            v3_28.append(v12_3);
                                                            v3_28.append(";");
                                                            v3_28.append(v1_52);
                                                            v3_28.append(";");
                                                            v3_28.append(v13_1);
                                                            v3_29 = v3_28.toString();
                                                        } else {
                                                            String v3_31 = new StringBuilder();
                                                            v3_31.append(v12_3);
                                                            v3_31.append(";");
                                                            v3_31.append(v1_52);
                                                            v3_31.append(";");
                                                            v3_31.append(v2_0);
                                                            v3_31.append(";");
                                                            v3_31.append(v13_1);
                                                            v3_29 = v3_31.toString();
                                                        }
                                                        v6_0.setCombinationMsg(v3_29);
                                                        String v3_34 = new StringBuilder();
                                                        v3_34.append("message----");
                                                        v3_34.append(v1_52);
                                                        v15_0.c(v3_34.toString());
                                                        v12_3 = v1_52;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    v3_0 = v16_2;
                                    v5_3 = v17_1;
                                    v9_0 = v18_2;
                                    v11_6 = v19_1;
                                    v4_4 = v20_1;
                                }
                                v16_0 = v3_0;
                                v20_0 = v4_4;
                                v17_0 = v5_3;
                                v18_1 = v9_0;
                                v21 = v12_3;
                                v22 = v13_1;
                            }
                            String v1_14;
                            String v3_1 = v6_0.getCombinationMsg();
                            String v4_2 = new StringBuilder();
                            v4_2.append("微信会话-------当前上下文信息---");
                            v4_2.append(v3_1);
                            com.yunke.util.LogUtils.a.c(v4_2.toString());
                            if ((android.text.TextUtils.isEmpty(v6_0.getMessage())) || (android.text.TextUtils.isEmpty(v6_0.getCombinationMsg()))) {
                                v1_14 = v20_0;
                            } else {
                                String v1_6 = p32.h();
                                if ((v1_6 == null) || (!v1_6.isEmpty())) {
                                    String v1_7 = v1_6.iterator();
                                    while (v1_7.hasNext()) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v1_7.next()), v6_0.getMessage())) {
                                        }
                                        v4_4 = v1_14;
                                        v3_0 = v16_0;
                                        v5_3 = v17_0;
                                        v9_0 = v18_1;
                                        v1_15 = p33;
                                    }
                                }
                                if ((android.text.TextUtils.isEmpty(v6_0.getCustomerWxNickName())) && ((android.text.TextUtils.isEmpty(v6_0.getUserWxNickName())) || (v6_0.getType() != 2))) {
                                } else {
                                    v1_14 = v20_0;
                                    v1_14.add(v6_0);
                                }
                            }
                        }
                        String v1_45 = v4_4;
                        String v2_1 = com.blankj.utilcode.util.k0.v(v1_45);
                        String v3_36 = new StringBuilder();
                        v3_36.append("微信会话-------聊天界面 所有消息");
                        v3_36.append(v2_1);
                        com.yunke.util.LogUtils.a.c(v3_36.toString());
                        return v1_45;
                    } else {
                        return kotlin.collections.CollectionsKt.emptyList();
                    }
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

    private final com.yunke.rpa.uni.UiObject t()
    {
        com.yunke.util.LogUtils v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = v0_0.q("android.widget.ImageButton").v("切换到按住说话").P(300);
        if (v2_0 == null) {
            v2_0 = v0_0.q("android.widget.ImageButton").v("切换到键盘").P(300);
        }
        String v1_2;
        if (v2_0 == null) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("微信会话-------- chatMessagesNode=");
        v3_1.append(v1_2);
        v3_1.append(" ");
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        return v2_0;
    }

    private final com.yunke.rpa.uni.UiObject u()
    {
        com.yunke.util.LogUtils v0_0 = com.yunke.rpa.api.By.a;
        String v2_0 = 1;
        com.yunke.rpa.uni.UiObject v1_2 = v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(500);
        if (v1_2 == null) {
            v1_2 = v0_0.q("android.widget.ListView").w0(1).P(500);
        }
        if (v1_2 == null) {
            v2_0 = 0;
        }
        int v4_0;
        android.graphics.Rect v3_0 = 0;
        if (v1_2 == null) {
            v4_0 = 0;
        } else {
            v4_0 = Integer.valueOf(v1_2.p());
        }
        if (v1_2 != null) {
            v3_0 = v1_2.l();
        }
        int v5 = com.blankj.utilcode.util.g1.i();
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("微信会话-------- messageNode=");
        v6_1.append(v2_0);
        v6_1.append("  childCount=");
        v6_1.append(v4_0);
        v6_1.append(" bounds=");
        v6_1.append(v3_0);
        v6_1.append(" getScreenWidth=");
        v6_1.append(v5);
        com.yunke.util.LogUtils.a.c(v6_1.toString());
        return v1_2;
    }

    private final String v()
    {
        String v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        if (v0_4 != null) {
            int v1_0 = v0_4.getText();
            if ((v1_0 != 0) && (v1_0.length() != 0)) {
                return v0_4.getText().toString();
            }
        }
        return 0;
    }

    private final boolean w(String p3)
    {
        int v3_5 = kotlin.text.StringsKt.trim(p3).toString();
        if ((!new kotlin.text.Regex("\\(\\d+\\)$").containsMatchIn(v3_5)) && (!kotlin.jvm.internal.Intrinsics.areEqual("折叠的群聊", v3_5))) {
            return 0;
        } else {
            return 1;
        }
    }

    protected Object f(boolean p1, kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.accessibility.WechatMsgControl.s(this, p1, p2);
    }

    public String getPackageName()
    {
        return this.k;
    }

    protected java.util.List h()
    {
        return this.n;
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
        return com.yunke.helper.ui.FloatWindowUtil.Q().c0();
    }

    public boolean m()
    {
        if (this.t() == null) {
            return 0;
        } else {
            return 1;
        }
    }
}
