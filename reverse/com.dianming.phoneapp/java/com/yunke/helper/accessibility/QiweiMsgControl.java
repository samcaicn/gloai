package com.yunke.helper.accessibility;
public final class QiweiMsgControl extends com.yunke.helper.accessibility.BaseMsgControl {
    public static final int n;
    private final String k;
    private final int l;
    private final boolean m;

    static QiweiMsgControl()
    {
        return;
    }

    public QiweiMsgControl(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mContext");
        super(p2);
        super.k = "com.tencent.wework";
        super.l = 3;
        super.m = 1;
        return;
    }

    private final boolean A(java.util.List p3)
    {
        if ((p3 != 0) && (!p3.isEmpty())) {
            if (((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(p3)).l().left >= 200) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean B(String p6)
    {
        if ((p6) && ((p6.length() != 0) && ((!kotlin.text.StringsKt.contains$default(p6, "现在可以开始聊天了", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "你们已成为朋友", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "和朋友打个招呼吧", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "回车键发送消息上线啦", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "并向你发起聊天", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "撤回了一条消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "你修改群名为", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "你邀请微信的", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "填写群名称", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "此群为外部群", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "移出了外部群", 0, 2, 0)) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p6, "个人名片")) && ((!kotlin.text.StringsKt.contains$default(p6, "你关注或回复对方之前", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "消息发出2分钟后无法撤回", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(p6, "加入了外部群", 0, 2, 0)) && (!kotlin.text.StringsKt.endsWith$default(p6, "加入了群聊", 0, 2, 0))))))))))))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic Object s(com.yunke.helper.accessibility.QiweiMsgControl p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.v(p1, p2);
    }

    public static final synthetic Object t(com.yunke.helper.accessibility.QiweiMsgControl p0, com.yunke.rpa.uni.UiObject p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.y(p1, p2, p3);
    }

    private final String u(String p3)
    {
        return kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\(\\d+\\)\\s*$").replace(p3, "")).toString();
    }

    private final Object v(com.yunke.rpa.uni.UiObject p5, kotlin.coroutines.Continuation p6)
    {
        int v0_2;
        if (!(p6 instanceof com.yunke.helper.accessibility.QiweiMsgControl$b)) {
            v0_2 = new com.yunke.helper.accessibility.QiweiMsgControl$b(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.accessibility.QiweiMsgControl$b) p6);
            com.yunke.helper.accessibility.QiweiMsgControl$extractGroupSender$lambda$8$$inlined$thenByDescending$1 v1_3 = ((com.yunke.helper.accessibility.QiweiMsgControl$b) p6).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.accessibility.QiweiMsgControl$b) p6).c = (v1_3 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        com.yunke.helper.accessibility.QiweiMsgControl$extractGroupSender$lambda$8$$inlined$thenByDescending$1 v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            String v6_3 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.b();
            v0_2.c = 1;
            v6_1 = this.y(p5, v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        String v6_5 = ((com.yunke.rpa.uni.UiObject) v6_1);
        if (v6_5 != null) {
            String v6_11;
            String v6_9 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.getOrNull(kotlin.collections.CollectionsKt.sortedWith(v6_5.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1)), new com.yunke.helper.accessibility.QiweiMsgControl$extractGroupSender$lambda$8$$inlined$thenByDescending$2(new com.yunke.helper.accessibility.QiweiMsgControl$extractGroupSender$lambda$8$$inlined$thenByDescending$1(new com.yunke.helper.accessibility.QiweiMsgControl$extractGroupSender$lambda$8$$inlined$compareBy$1()))), 2));
            if (v6_9 == null) {
                v6_11 = 0;
            } else {
                String v6_10 = v6_9.Q0();
                if (v6_10 == null) {
                } else {
                    v6_11 = v6_10.toString();
                }
            }
            if (v6_11 == null) {
                v6_11 = "";
            }
            if (v6_11.length() > 0) {
                return v6_11;
            }
        }
        return "";
    }

    private final com.yunke.rpa.uni.UiObject w(java.util.List p6)
    {
        if ((p6 != 0) && (!p6.isEmpty())) {
            com.yunke.rpa.uni.UiObject v1_0 = ((com.yunke.rpa.uni.UiObject) p6.get(0));
            int v0_2 = ((com.yunke.rpa.uni.UiObject) p6.get(0)).l().bottom;
            int v2 = p6.size();
            int v3 = 1;
            while (v3 < v2) {
                int v4_3 = ((com.yunke.rpa.uni.UiObject) p6.get(v3)).l().bottom;
                if (v4_3 > v0_2) {
                    v1_0 = ((com.yunke.rpa.uni.UiObject) p6.get(v3));
                    v0_2 = v4_3;
                }
                v3++;
            }
            return v1_0;
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject x()
    {
        com.yunke.rpa.uni.UiObject v0_3 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1).P(500);
        if (v0_3 == null) {
            String v2_0 = this.k();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v2_0);
            v3_1.append("-------- 企微会话--ListView 未找到");
            com.yunke.util.LogUtils.a.c(v3_1.toString());
        }
        return v0_3;
    }

    private final Object y(com.yunke.rpa.uni.UiObject p2, java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            com.yunke.rpa.uni.UiObject v4_2 = p2.N(com.yunke.rpa.api.By.a.X(((String) v3_1.next())).w0(1));
            if (v4_2 != null) {
                return v4_2;
            }
        }
        return 0;
    }

    private final String z(com.yunke.rpa.uni.UiObject p7)
    {
        String v7_2 = p7.l().top;
        CharSequence v0_0 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).F(300);
        String v1_1 = 0;
        if (v0_0 != null) {
            int v2_1 = new java.util.ArrayList();
            CharSequence v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                int v5_5;
                int v3_8 = v0_1.next();
                boolean v4_3 = ((com.yunke.rpa.uni.UiObject) v3_8);
                int v5_4 = v4_3.Q0();
                if (v5_4 == 0) {
                    v5_5 = 0;
                } else {
                    v5_5 = v5_4.toString();
                }
                if (v5_5 == 0) {
                    v5_5 = "";
                }
                if ((v5_5.length() > 0) && (v4_3.l().bottom <= (v7_2 + 10))) {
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
                        boolean v4_0 = v0_2.next();
                        int v5_3 = ((com.yunke.rpa.uni.UiObject) v4_0).l().top;
                        if (v3_5 > v5_3) {
                            v2_3 = v4_0;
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
                v3_7.append("-------- 企微会话--顶部标题未找到--listTop=");
                v3_7.append(v7_2);
                com.yunke.util.LogUtils.a.c(v3_7.toString());
                return v1_1;
            }
        } else {
            return 0;
        }
    }

    protected Object f(boolean p37, kotlin.coroutines.Continuation p38)
    {
        int v2_1;
        if (!(p38 instanceof com.yunke.helper.accessibility.QiweiMsgControl$a)) {
            v2_1 = new com.yunke.helper.accessibility.QiweiMsgControl$a(this, p38);
        } else {
            v2_1 = ((com.yunke.helper.accessibility.QiweiMsgControl$a) p38);
            StringBuilder v3_4 = ((com.yunke.helper.accessibility.QiweiMsgControl$a) p38).n;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.accessibility.QiweiMsgControl$a) p38).n = (v3_4 - -2147483648);
            }
        }
        boolean v37_1;
        boolean v37_2;
        Object v9_1;
        String v13_2;
        java.util.ArrayList v4_1;
        String v17_0;
        String v1_15;
        String v13_3;
        java.util.ArrayList v4_2;
        Object v9_4;
        Object v9_5;
        java.util.ArrayList v4_4;
        String v1_18;
        com.yunke.rpa.uni.UiObject v11_2;
        String v1_20;
        com.yunke.rpa.uni.UiObject v11_3;
        com.yunke.repository.db.table.MsgKeywordModel v14_0;
        String v1_3;
        com.yunke.rpa.uni.UiObject v5_0;
        com.yunke.rpa.uni.UiObject v23_1;
        String v12_0;
        com.yunke.rpa.uni.UiObject v5_1;
        int v2_2;
        com.yunke.repository.db.table.MsgKeywordModel v14_3;
        String v0_1;
        int v8_1;
        com.yunke.rpa.uni.UiObject v5_3;
        String v10_1;
        String v1_8;
        String v12_3;
        String v10_3;
        int v8_4;
        java.util.List v15_1;
        int v19;
        String v1_7 = v2_1.l;
        StringBuilder v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v4_3 = v2_1.n;
        com.yunke.rpa.uni.UiObject v5_2 = "我";
        int v7_2 = "";
        if (v4_3 == null) {
            kotlin.ResultKt.throwOnFailure(v1_7);
            if (com.yunke.helper.task.TaskId.get().mCurrentId < 0) {
                String v1_27 = this.x();
                if (v1_27 != null) {
                    java.util.ArrayList v4_5 = this.z(v1_27);
                    if (v4_5 != null) {
                        int v8_5 = this.u(v4_5);
                        Object v9_7 = new java.util.ArrayList();
                        String v10_9 = java.util.Calendar.getInstance().getTime();
                        com.yunke.rpa.uni.UiObject v11_4 = v1_27.p();
                        String v13_4 = this.k();
                        com.yunke.repository.db.table.MsgKeywordModel v14_5 = new StringBuilder();
                        v14_5.append(v13_4);
                        v14_5.append("-------- 企微会话--title=");
                        v14_5.append(v4_5);
                        v14_5.append(" cleanTitle=");
                        v14_5.append(v8_5);
                        v14_5.append(" isGroup=");
                        v4_4 = p37;
                        v14_5.append(p37);
                        v14_5.append(" childCount=");
                        v14_5.append(v11_4);
                        com.yunke.util.LogUtils.a.c(v14_5.toString());
                        v12_0 = 0;
                        v15_1 = v1_27;
                        v14_0 = v8_5;
                        v13_3 = v9_7;
                        v8_4 = v11_4;
                        v1_20 = this;
                        v9_4 = "";
                        v11_3 = v10_9;
                        if (v12_0 >= v8_4) {
                            String v1_21 = v1_20.k();
                            int v2_7 = v13_3.size();
                            StringBuilder v3_3 = new StringBuilder();
                            v3_3.append(v1_21);
                            v3_3.append("-------- 企微采集结果--title=");
                            v3_3.append(v14_0);
                            v3_3.append(" isGroup=");
                            v3_3.append(v4_4);
                            v3_3.append(" size=");
                            v3_3.append(v2_7);
                            com.yunke.util.LogUtils.a.c(v3_3.toString());
                            return v13_3;
                        } else {
                            v10_1 = v15_1.o(v12_0);
                            if ((v10_1 == null) || (!v10_1.isVisibleToUser())) {
                                v17_0 = v5_2;
                                v19 = v7_2;
                                v12_0++;
                                v5_2 = v17_0;
                                v7_2 = v19;
                            } else {
                                v17_0 = v5_2;
                                String v0_10 = v1_20.A(v10_1.I(com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(1)));
                                com.yunke.rpa.uni.UiObject v5_7 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.c();
                                v2_1.a = v1_20;
                                v2_1.b = v15_1;
                                v2_1.c = v14_0;
                                v2_1.d = v13_3;
                                v2_1.e = v9_4;
                                v2_1.f = v11_3;
                                v2_1.g = v10_1;
                                v2_1.h = v4_4;
                                v2_1.j = v8_4;
                                v2_1.k = v12_0;
                                v2_1.i = v0_10;
                                v37_1 = v0_10;
                                v2_1.n = 1;
                                String v0_12 = v1_20.y(v10_1, v5_7, v2_1);
                                if (v0_12 != v3_1) {
                                    v1_3 = v0_12;
                                    v0_1 = v1_20;
                                    v5_0 = v9_4;
                                    v9_5 = v4_4;
                                    v4_1 = v2_1;
                                    int v2_8 = v37_1;
                                    if (((com.yunke.rpa.uni.UiObject) v1_3) == null) {
                                        String v1_30 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.d();
                                        v4_1.a = v0_1;
                                        v4_1.b = v15_1;
                                        v4_1.c = v14_0;
                                        v4_1.d = v13_3;
                                        v4_1.e = v5_0;
                                        v4_1.f = v11_3;
                                        v4_1.g = v10_1;
                                        v4_1.h = v9_5;
                                        v4_1.j = v8_4;
                                        v4_1.k = v12_0;
                                        v4_1.i = v2_8;
                                        v37_2 = v2_8;
                                        v4_1.n = 2;
                                        v1_8 = v0_1.y(v10_1, v1_30, v4_1);
                                        if (v1_8 != v3_1) {
                                            v13_2 = v9_5;
                                            v9_1 = v13_3;
                                            v2_2 = v11_3;
                                            v11_2 = v12_0;
                                            v12_3 = v8_4;
                                            v8_1 = v5_0;
                                            v5_3 = v37_2;
                                            String v1_31 = ((com.yunke.rpa.uni.UiObject) v1_8);
                                            String v18_1 = 0;
                                            if (v1_31 != null) {
                                                v19 = v7_2;
                                            } else {
                                                v19 = v7_2;
                                                String v1_35 = v10_1.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
                                                if (v1_35 == null) {
                                                    v1_31 = 0;
                                                } else {
                                                    v1_31 = v0_1.w(v1_35);
                                                }
                                            }
                                            if (v1_31 != null) {
                                                String v1_36 = v1_31.Q0();
                                                if (v1_36 != null) {
                                                    v18_1 = v1_36.toString();
                                                }
                                            }
                                            if (v18_1 != null) {
                                                v1_18 = v18_1;
                                            } else {
                                                v1_18 = v19;
                                            }
                                            if ((!android.text.TextUtils.isEmpty(v1_18)) && (!v0_1.B(v1_18))) {
                                                if (v5_3 != null) {
                                                    if (v13_2 == null) {
                                                        v23_1 = v2_2;
                                                        v10_3 = v14_0;
                                                        int v2_6;
                                                        if (v13_2 == null) {
                                                            int v7_1 = new StringBuilder();
                                                            v7_1.append(v8_1);
                                                            v7_1.append(";");
                                                            v7_1.append(v1_18);
                                                            v7_1.append(";");
                                                            v7_1.append(v14_0);
                                                            v2_6 = v7_1.toString();
                                                        } else {
                                                            int v7_4 = new StringBuilder();
                                                            v7_4.append(v8_1);
                                                            v7_4.append(";");
                                                            v7_4.append(v1_18);
                                                            v7_4.append(";");
                                                            v7_4.append(v10_3);
                                                            v7_4.append(";");
                                                            v7_4.append(v14_0);
                                                            v2_6 = v7_4.toString();
                                                        }
                                                        String v22 = v2_6;
                                                        String v28;
                                                        if (v5_3 == null) {
                                                            v28 = v1_18;
                                                        } else {
                                                            String v25;
                                                            String v30 = v0_1.getPackageName();
                                                            if (v13_2 == null) {
                                                                v25 = v17_0;
                                                            } else {
                                                                v25 = v10_3;
                                                            }
                                                            v28 = v1_18;
                                                            String v1_19 = new com.yunke.repository.db.table.MsgKeywordModel(0, v22, v23_1, 0, v25, 0, 0, v28, 2, v30, 0, 0, 3177, 0);
                                                            if (v13_2 == null) {
                                                                v1_19.setCustomerWxNickName(v10_3);
                                                            } else {
                                                                v1_19.setRoomid(v10_3);
                                                                v1_19.setCustomerWxNickName(v14_0);
                                                            }
                                                            v9_1.add(v1_19);
                                                        }
                                                        v1_20 = v0_1;
                                                        v2_1 = v4_1;
                                                        v14_0 = v10_3;
                                                        v8_4 = v12_3;
                                                        v4_4 = v13_2;
                                                        v13_3 = v9_1;
                                                        v12_0 = v11_2;
                                                        v11_3 = v23_1;
                                                        v9_4 = v28;
                                                    } else {
                                                        v4_1.a = v0_1;
                                                        v4_1.b = v15_1;
                                                        v4_1.c = v14_0;
                                                        v4_1.d = v9_1;
                                                        v4_1.e = v8_1;
                                                        v4_1.f = v2_2;
                                                        v4_1.g = v1_18;
                                                        v4_1.h = v13_2;
                                                        v4_1.j = v12_3;
                                                        v4_1.k = v11_2;
                                                        v4_1.i = v5_3;
                                                        v4_1.n = 3;
                                                        String v10_5 = v0_1.v(v10_1, v4_1);
                                                        if (v10_5 != v3_1) {
                                                            v14_3 = v1_18;
                                                            v1_15 = v10_5;
                                                            v10_3 = v14_0;
                                                            v5_1 = v2_2;
                                                            v2_1 = v4_1;
                                                            v4_2 = v5_3;
                                                            String v1_16 = ((CharSequence) v1_15);
                                                            if (v1_16.length() == 0) {
                                                                v1_16 = v10_3;
                                                            }
                                                            v14_0 = ((String) v1_16);
                                                            v1_18 = v14_3;
                                                            v23_1 = v5_1;
                                                            v5_3 = v4_2;
                                                            v4_1 = v2_1;
                                                        }
                                                    }
                                                } else {
                                                    v23_1 = v2_2;
                                                    v10_3 = v14_0;
                                                    v14_0 = v17_0;
                                                }
                                            } else {
                                                v11_3 = v2_2;
                                                v2_1 = v4_1;
                                                v4_4 = v13_2;
                                                v13_3 = v9_1;
                                                v9_4 = v8_1;
                                                v8_4 = v12_3;
                                                v12_0 = v11_2;
                                                v1_20 = v0_1;
                                            }
                                        }
                                    } else {
                                        int v2_12 = v0_1.k();
                                        String v10_8 = new StringBuilder();
                                        v10_8.append(v2_12);
                                        v10_8.append("-------- 企微跳过图片/视频项--index=");
                                        v10_8.append(v12_0);
                                        com.yunke.util.LogUtils.a.c(v10_8.toString());
                                        v1_20 = v0_1;
                                        v2_1 = v4_1;
                                        v19 = v7_2;
                                        v4_4 = v9_5;
                                        v9_4 = v5_0;
                                    }
                                }
                            }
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
        } else {
            if (v4_3 == 1) {
                String v17_5 = v1_7;
                java.util.ArrayList v4_8 = v2_1.k;
                v8_4 = v2_1.j;
                v9_5 = v2_1.h;
                v10_1 = ((com.yunke.rpa.uni.UiObject) v2_1.g);
                v11_3 = ((java.util.Date) v2_1.f);
                String v12_6 = ((String) v2_1.e);
                v13_3 = ((java.util.List) v2_1.d);
                v14_0 = ((String) v2_1.c);
                v15_1 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v37_1 = v2_1.i;
                String v1_2 = ((com.yunke.helper.accessibility.QiweiMsgControl) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v17_5);
                v0_1 = v1_2;
                v1_3 = v17_5;
                v17_0 = "我";
                v5_0 = v12_6;
                v12_0 = v4_8;
            } else {
                if (v4_3 == 2) {
                    String v17_1 = v1_7;
                    java.util.ArrayList v4_0 = v2_1.k;
                    int v8_0 = v2_1.j;
                    Object v9_0 = v2_1.h;
                    v10_1 = ((com.yunke.rpa.uni.UiObject) v2_1.g);
                    com.yunke.rpa.uni.UiObject v11_1 = ((java.util.Date) v2_1.f);
                    String v12_2 = ((String) v2_1.e);
                    String v13_1 = ((java.util.List) v2_1.d);
                    v14_0 = ((String) v2_1.c);
                    v15_1 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                    v37_2 = v2_1.i;
                    String v1_6 = ((com.yunke.helper.accessibility.QiweiMsgControl) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v17_1);
                    v4_1 = v2_1;
                    v2_2 = v11_1;
                    v11_2 = v4_0;
                    v12_3 = v8_0;
                    v8_1 = v12_2;
                    v13_2 = v9_0;
                    v9_1 = v13_1;
                    v0_1 = v1_6;
                    v1_8 = v17_1;
                    v17_0 = "我";
                } else {
                    if (v4_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_2 = v2_1.i;
                        v11_2 = v2_1.k;
                        v12_3 = v2_1.j;
                        v13_2 = v2_1.h;
                        v14_3 = ((String) v2_1.g);
                        java.util.List v15_4 = ((java.util.Date) v2_1.f);
                        v8_1 = ((String) v2_1.e);
                        v9_1 = ((java.util.List) v2_1.d);
                        v10_3 = ((String) v2_1.c);
                        String v17_2 = v1_7;
                        boolean v37_3 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                        String v1_14 = ((com.yunke.helper.accessibility.QiweiMsgControl) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v17_2);
                        v0_1 = v1_14;
                        v19 = "";
                        v1_15 = v17_2;
                        v17_0 = "我";
                        v5_1 = v15_4;
                        v15_1 = v37_3;
                    }
                }
            }
        }
        return v3_1;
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
        return com.yunke.helper.ui.wxWindows.FloatWindowManager.a.n();
    }

    public boolean m()
    {
        return com.yunke.helper.ui.wxWindows.FloatWindowManager.a.m();
    }
}
