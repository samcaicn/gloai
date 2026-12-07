package com.yunke.helper.script.aggregateChat;
public final class WeworkAggregateChat {
    public static final com.yunke.helper.script.aggregateChat.WeworkAggregateChat a = None;
    public static final String b = "com.tuoming.wework.SEND_MESSAGE";
    public static final int c;

    static WeworkAggregateChat()
    {
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat();
        return;
    }

    private WeworkAggregateChat()
    {
        return;
    }

    private final boolean f(com.yunke.repository.db.table.AggregateChatModel p10)
    {
        CharSequence v0_2 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("TextView").h(100, 0, com.blankj.utilcode.util.g1.i(), 250), 0, 1, 0);
        if (v0_2 == null) {
            return 0;
        } else {
            String v2_1 = v0_2.getText();
            String v3_0 = p10.getCusNickName();
            String v6 = p10.getCusRemark();
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("当前聊天界面的title--");
            v7_1.append(v2_1);
            v7_1.append("-----data.cusNickName");
            v7_1.append(v3_0);
            v7_1.append("---data.cusRemark");
            v7_1.append(v6);
            com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.o(v7_1.toString());
            if ((!android.text.TextUtils.equals(v0_2.getText(), p10.getCusNickName())) && (!android.text.TextUtils.equals(v0_2.getText(), p10.getCusRemark()))) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private final boolean g(com.yunke.repository.db.table.AggregateChatModel p4, com.yunke.repository.db.table.AggregateChatModel p5)
    {
        if (((p5 == 0) || ((!android.text.TextUtils.equals(p5.getCusWxId(), p4.getCusWxId())) && (!android.text.TextUtils.equals(p5.getCusWxAlias(), p4.getCusWxAlias())))) || (((!android.text.TextUtils.equals(p5.getCusRemark(), p4.getCusRemark())) && (!android.text.TextUtils.equals(p5.getCusNickName(), p4.getCusNickName()))) || (p4.getIndex() != p5.getIndex()))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void j(com.yunke.repository.db.table.AggregateChatModel p5, boolean p6)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        StringBuilder v1_1 = v0_0.n();
        String v2_2 = new StringBuilder();
        v2_2.append("发送11");
        v2_2.append(p6);
        com.yunke.util.j.a(v1_1, v2_2.toString());
        if (p6 != null) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.g(p5);
            com.yunke.helper.script.aggregateChat.WechatAggregateChat v6_2 = v0_0.n();
            String v0_2 = com.yunke.util.GsonUtils.a.d(p5);
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("发送");
            v1_2.append(v0_2);
            com.yunke.util.j.a(v6_2, v1_2.toString());
            com.yunke.helper.script.aggregateChat.WechatAggregateChat.a.g(p5, "message_reply_qw");
            return;
        } else {
            return;
        }
    }

    public final Object a(com.yunke.repository.db.table.AggregateChatModel p9, kotlin.coroutines.Continuation p10)
    {
        Object v0_3;
        if (!(p10 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$a)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$a(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$a) p10);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_6 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$a) p10).e;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$a) p10).e = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_4;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$a v7 = v0_3;
        String v10_1 = v7.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_1 = v7.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(p9.getIndex());
            v7.a = this;
            v7.b = p9;
            v7.e = 1;
            v10_1 = com.yunke.helper.script.util.WeworkScriptUtil.a.V(v1_3, v7);
            if (v10_1 != v0_1) {
                v1_4 = this;
                if (((Boolean) v10_1).booleanValue()) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("返回首页成功，准备搜索好友");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                } else {
                    v1_4.o("返回首页失败");
                    String v3_1 = String.valueOf(p9.getId());
                    Integer v5 = p9.getFriendType();
                    v7.a = 0;
                    v7.b = 0;
                    v7.e = 2;
                    if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v3_1, 6, v5, p9, v7) == v0_1) {
                        return v0_1;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p9 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v1_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object b(int p26, int p27, kotlin.coroutines.Continuation p28)
    {
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$b v4_1;
        if (!(p28 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$b)) {
            v4_1 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$b(this, p28);
        } else {
            v4_1 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$b) p28);
            com.yunke.helper.script.aggregateChat.WeworkAggregateChat v5_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$b) p28).g;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$b) p28).g = (v5_2 - -2147483648);
            }
        }
        Boolean v13_15;
        int v7_2;
        int v2_2;
        int v11_0;
        int v7_7;
        String v16;
        int v11_1;
        Boolean v13_8;
        int v14_7;
        Boolean v0_2;
        int v7_1;
        Boolean v0_1 = v4_1.e;
        Object v6_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                Boolean v0_20 = new kotlin.jvm.internal.Ref$IntRef();
                v0_20.element = p27;
                int v7_11 = com.yunke.rpa.api.By.a.q("android.widget.GridView").w0(1);
                v4_1.c = v0_20;
                v13_15 = p26;
                v4_1.a = p26;
                v4_1.g = 1;
                int v7_12 = v7_11.l0(1000, v4_1);
                if (v7_12 != v6_0) {
                    v7_7 = v0_20;
                    v0_1 = v7_12;
                    Boolean v0_21 = ((com.yunke.rpa.uni.UiObject) v0_1);
                    if (v0_21 == null) {
                        v16 = 1;
                    } else {
                        int v14_11 = com.yunke.helper.script.Script.a.n();
                        Boolean v0_22 = v0_21.p();
                        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$d v15_3 = new StringBuilder();
                        v16 = 1;
                        v15_3.append("====chooseImgOrVideoBase====0000---");
                        v15_3.append(v0_22);
                        com.yunke.util.j.c(v14_11, v15_3.toString());
                    }
                    Boolean v0_25 = com.yunke.rpa.api.By.a.q("android.widget.GridView");
                    v4_1.c = v7_7;
                    v4_1.a = v13_15;
                    v4_1.g = 2;
                    v0_1 = v0_25.l0(3000, v4_1);
                    if (v0_1 != v6_0) {
                        v11_0 = v7_7;
                        v7_1 = v13_15;
                        v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v0_2 == null) {
                        } else {
                            if (com.yunke.helper.script.Script.a.v()) {
                                v2_2 = v0_2.p();
                                while (v7_1 < v2_2) {
                                    Boolean v13_0 = v0_2.o(v7_1);
                                    if (v13_0 == null) {
                                        v7_1++;
                                    } else {
                                        if (com.yunke.helper.script.Script.a.v()) {
                                            com.yunke.rpa.uni.UiObject v17;
                                            Boolean v13_1 = v13_0.I(com.yunke.rpa.api.By.a.q("TextView"));
                                            if (v13_1 == null) {
                                                v17 = 0;
                                            } else {
                                                int v14_5 = new kotlin.jvm.functions.Function1[2];
                                                v14_5[0] = com.yunke.helper.script.aggregateChat.WeworkAggregateChat$c.a;
                                                v14_5[v16] = com.yunke.helper.script.aggregateChat.WeworkAggregateChat$d.a;
                                                Boolean v13_2 = kotlin.collections.CollectionsKt.sortedWith(v13_1, kotlin.comparisons.ComparisonsKt.compareBy(v14_5));
                                                if (v13_2 == null) {
                                                } else {
                                                    v17 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v13_2));
                                                }
                                            }
                                            if (v17 != null) {
                                                Boolean v13_5 = v17.getText();
                                                if ((v13_5 == null) || (v13_5.length() == 0)) {
                                                    v4_1.c = v11_0;
                                                    v4_1.d = v0_2;
                                                    v4_1.a = v7_1;
                                                    v4_1.b = v2_2;
                                                    v4_1.g = 3;
                                                    com.yunke.helper.script.aggregateChat.WeworkAggregateChat$b v21_1 = v4_1;
                                                    if (com.yunke.rpa.uni.UiObject.C(v17, 0, 1, 0, v21_1, 4, 0) != v6_0) {
                                                        v13_8 = v0_2;
                                                        v14_7 = v11_0;
                                                        v4_1 = v21_1;
                                                        v11_1 = v7_1;
                                                        v7_2 = v2_2;
                                                        v4_1.c = v14_7;
                                                        v4_1.d = v13_8;
                                                        v4_1.a = v11_1;
                                                        v4_1.b = v7_2;
                                                        v4_1.g = 4;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_1) != v6_0) {
                                                            v14_7.element = (v14_7.element - 1);
                                                            v2_2 = v7_2;
                                                            v7_1 = v11_1;
                                                            v0_2 = v13_8;
                                                            v11_0 = v14_7;
                                                            if (v11_0.element > 0) {
                                                            } else {
                                                                Boolean v0_10 = com.yunke.rpa.api.By.a.q("TextView").r0("发送");
                                                                v4_1.c = 0;
                                                                v4_1.d = 0;
                                                                v4_1.g = 5;
                                                                v0_1 = v0_10.l0(2000, v4_1);
                                                                if (v0_1 != v6_0) {
                                                                    int v11_2 = v4_1;
                                                                    int v7_5 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                    if (v7_5 == 0) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                    } else {
                                                                        v11_2.g = 6;
                                                                        if (com.yunke.rpa.uni.UiObject.C(v7_5, 0, 1, 0, v11_2, 4, 0) != v6_0) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
                                                                        } else {
                                                                            return v6_0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v6_0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    } else {
                        return v6_0;
                    }
                } else {
                    return v6_0;
                }
            case 1:
                int v7_6 = v4_1.a;
                Boolean v13_14 = ((kotlin.jvm.internal.Ref$IntRef) v4_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_15 = v7_6;
                v7_7 = v13_14;
                break;
            case 2:
                v7_1 = v4_1.a;
                v11_0 = ((kotlin.jvm.internal.Ref$IntRef) v4_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = 1;
                break;
            case 3:
                v7_2 = v4_1.b;
                v11_1 = v4_1.a;
                v13_8 = ((com.yunke.rpa.uni.UiObject) v4_1.d);
                v14_7 = ((kotlin.jvm.internal.Ref$IntRef) v4_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = 1;
                break;
            case 4:
                v7_2 = v4_1.b;
                v11_1 = v4_1.a;
                v13_8 = ((com.yunke.rpa.uni.UiObject) v4_1.d);
                v14_7 = ((kotlin.jvm.internal.Ref$IntRef) v4_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = 1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final boolean c()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        boolean v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
        if (v1_1) {
            com.yunke.util.LogUtils v7 = com.yunke.util.LogUtils.a;
            v7.c("---222---");
            int v8_1 = com.blankj.utilcode.util.g1.i();
            String v0_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").h((v8_1 - (v8_1 / 3)), 0, v8_1, v1_1.l().top), 0, 1, 0);
            if (v0_3 == null) {
                v7.c("---333---");
            } else {
                if (com.yunke.helper.script.Script.a.v()) {
                    v0_3.r0(0, 1);
                    return 1;
                } else {
                    return 0;
                }
            }
        }
        return 0;
    }

    public final Object d(com.yunke.repository.db.table.AggregateChatModel p10, com.yunke.repository.db.table.AggregateChatModel p11, kotlin.coroutines.Continuation p12)
    {
        Object v0_3;
        if (!(p12 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$e)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$e(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$e) p12);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$e) p12).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$e) p12).e = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$e v6 = v0_3;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v11_6;
        Object v12_4 = v6.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_4);
                this.o("查看是否和上一个好友一致");
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WeworkAggregateChat--");
                if (this.g(p10, p11)) {
                    this.o("和上一个人一致，查看是否在聊天界面。");
                    if (!this.f(p10)) {
                        this.o("不在聊天界面，去返回首页");
                        v6.a = this;
                        v6.b = p10;
                        v6.e = 2;
                        v12_4 = this.a(p10, v6);
                        if (v12_4 != v0_1) {
                            v11_6 = this;
                            if (((Boolean) v12_4).booleanValue()) {
                                v6.a = v11_6;
                                v6.b = p10;
                                v6.e = 3;
                                v12_4 = com.yunke.helper.script.util.WeworkScriptUtil.a.p(v6);
                                if (v12_4 != v0_1) {
                                    if (((Boolean) v12_4).booleanValue()) {
                                        v6.a = p10;
                                        v6.b = 0;
                                        v6.e = 5;
                                        v12_4 = v11_6.h(p10, v6);
                                        if (v12_4 != v0_1) {
                                            if (((Boolean) v12_4).booleanValue()) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            } else {
                                                String v3_0 = String.valueOf(p10.getId());
                                                Integer v5_0 = p10.getFriendType();
                                                v6.a = 0;
                                                v6.e = 6;
                                                if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.l(0, v3_0, 3, v5_0, v6) != v0_1) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                } else {
                                                    return v0_1;
                                                }
                                            }
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        String v3_1 = String.valueOf(p10.getId());
                                        Integer v5_1 = p10.getFriendType();
                                        v6.a = 0;
                                        v6.b = 0;
                                        v6.e = 4;
                                        if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.l(0, v3_1, 3, v5_1, v6) != v0_1) {
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        this.o("和上一个人一致，查在聊天界面。");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    this.o("信息不一致，去返回首页");
                    v6.a = this;
                    v6.b = p10;
                    v6.e = 1;
                    v12_4 = this.a(p10, v6);
                    if (v12_4 != v0_1) {
                        v11_6 = this;
                        if (((Boolean) v12_4).booleanValue()) {
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v0_1;
                    }
                }
            case 1:
                p10 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v11_6 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 2:
                p10 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v11_6 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 3:
                p10 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v11_6 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 5:
                p10 = ((com.yunke.repository.db.table.AggregateChatModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.rpa.api.By.a.g(0, 1);
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object e(String p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$f)) {
            v2_1 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$f(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$f) p22);
            com.yunke.helper.script.aggregateChat.WeworkAggregateChat v3_19 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$f) p22).h;
            if ((v3_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$f) p22).h = (v3_19 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$f v7 = v2_1;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v3_12;
        int v5_1;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v3_17;
        int v11_0;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v1_12;
        int v8_8;
        int v5_25;
        Object v6_9;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v3_14;
        int v4_4;
        int v12;
        long v13_1;
        int v8_10;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v3_1;
        int v5_27;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v1_1;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v1_4 = v7.f;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v15_0 = 2;
        switch (v7.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v3_1 = com.yunke.rpa.api.By.a.q("android.widget.EditText").P(3000);
                if (v3_1 == null) {
                    v11_0 = 0;
                    v4_4 = this;
                    v4_4.o("---WeworkAggregateChat--找不到输入框");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                } else {
                    v7.a = this;
                    v1_1 = p21;
                    v7.b = p21;
                    v7.c = v3_1;
                    v7.h = 1;
                    v11_0 = 0;
                    v12 = 1;
                    if (com.yunke.rpa.uni.UiObject.C(v3_1, 0, 1, 0, v7, 4, 0) != v2_2) {
                        v5_1 = this;
                        v7.a = v5_1;
                        v7.b = v1_1;
                        v7.c = v3_1;
                        v7.h = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v2_2) {
                            v4_4 = v5_1;
                            v3_1.L0("", v11_0, v12);
                            v3_1.refresh();
                            if (com.yunke.helper.script.Script.a.v()) {
                                int v5_7 = com.blankj.utilcode.util.g1.i();
                                com.yunke.helper.script.aggregateChat.WeworkAggregateChat v3_5 = v3_1.l();
                                com.yunke.helper.script.aggregateChat.WeworkAggregateChat v3_10 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("ImageView").h((v3_5.right + 100), (v3_5.top - 100), v5_7, (v3_5.bottom + 100)), 0, v12, 0);
                                if (v3_10 == null) {
                                    com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.o("---WeworkAggregateChat--11111");
                                    v4_4.o("---WeworkAggregateChat--找不到输入框");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                                } else {
                                    v7.a = v4_4;
                                    v7.b = v1_1;
                                    v7.c = 0;
                                    v7.h = 3;
                                    if (com.yunke.rpa.uni.UiObject.C(v3_10, 0, 1, 0, v7, 4, 0) != v2_2) {
                                        v3_12 = v1_1;
                                        v7.a = v4_4;
                                        v7.b = v3_12;
                                        v7.h = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v2_2) {
                                            if (com.yunke.helper.script.Script.a.v()) {
                                                com.yunke.helper.script.aggregateChat.WeworkAggregateChat v1_11 = com.yunke.rpa.api.By.a.q("GridView").w0(v12);
                                                v7.a = v4_4;
                                                v7.b = v3_12;
                                                v7.h = 5;
                                                v1_4 = v1_11.l0(50, v7);
                                                if (v1_4 != v2_2) {
                                                    v1_12 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                    if ((kotlin.jvm.internal.Intrinsics.areEqual("相册", v3_12)) || ((kotlin.jvm.internal.Intrinsics.areEqual("红包", v3_12)) || (kotlin.jvm.internal.Intrinsics.areEqual("图片", v3_12)))) {
                                                        v13_1 = 1300;
                                                        com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.o("---WeworkAggregateChat--滑动2");
                                                        v8_8 = v11_0;
                                                        if (v8_8 >= v15_0) {
                                                            v7.a = v4_4;
                                                            v7.b = v3_12;
                                                            v7.c = 0;
                                                            v7.h = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(v13_1, v7) != v2_2) {
                                                                int v5_29 = new StringBuilder();
                                                                v5_29.append("---WeworkAggregateChat--滑动完成text=");
                                                                v5_29.append(v3_12);
                                                                com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.o(v5_29.toString());
                                                                v7.a = v4_4;
                                                                v7.b = v3_12;
                                                                v7.h = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v2_2) {
                                                                    com.yunke.helper.script.aggregateChat.WeworkAggregateChat v1_22 = com.yunke.rpa.api.By.a.q("GridView").w0(v12);
                                                                    v7.a = v4_4;
                                                                    v7.b = v3_12;
                                                                    v7.h = 11;
                                                                    v1_4 = v1_22.l0(1000, v7);
                                                                    if (v1_4 != v2_2) {
                                                                        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v1_23 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                                        if (v1_23 != null) {
                                                                            long v13_3 = v1_23.N(com.yunke.rpa.api.By.a.q("TextView").n0(v3_12));
                                                                            if (v13_3 != 0) {
                                                                                v7.a = 0;
                                                                                v7.b = 0;
                                                                                v7.h = 12;
                                                                                if (com.yunke.rpa.uni.UiObject.C(v13_3, 0, 1, 0, v7, 4, 0) != v2_2) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12);
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        }
                                                                        com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.o("---WeworkAggregateChat--查找失败");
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
                                                            com.yunke.helper.accessibility.n.v1(v1_12, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0));
                                                            v7.a = v4_4;
                                                            v7.b = v3_12;
                                                            v7.c = v1_12;
                                                            v7.d = v15_0;
                                                            v7.e = v8_8;
                                                            v7.h = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(v13_1, v7) != v2_2) {
                                                                v5_25 = v3_12;
                                                                v3_14 = v8_8;
                                                                v8_8 = (v3_14 + 1);
                                                                v3_12 = v5_25;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.o("---WeworkAggregateChat--滑动1");
                                                        v5_27 = v1_12;
                                                        v8_10 = v11_0;
                                                        if (v8_10 >= v15_0) {
                                                            v7.a = v4_4;
                                                            v7.b = v3_12;
                                                            v7.c = 0;
                                                            v7.h = 7;
                                                            if (kotlinx.coroutines.DelayKt.delay(1300, v7) != v2_2) {
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            com.yunke.helper.accessibility.n.p1(v5_27, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0));
                                                            v7.a = v4_4;
                                                            v7.b = v3_12;
                                                            v7.c = v5_27;
                                                            v7.d = v15_0;
                                                            v7.e = v8_10;
                                                            v7.h = 6;
                                                            if (kotlinx.coroutines.DelayKt.delay(1300, v7) != v2_2) {
                                                                v6_9 = v3_12;
                                                                v3_17 = v8_10;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        return v2_2;
                    }
                }
            case 1:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v7.c);
                int v4_3 = ((String) v7.b);
                v5_1 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = v4_3;
                v11_0 = 0;
                v12 = 1;
                break;
            case 2:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v7.c);
                int v4_1 = ((String) v7.b);
                v5_1 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_1 = v4_1;
                v11_0 = 0;
                v12 = 1;
                break;
            case 3:
                v3_12 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = 0;
                v12 = 1;
                break;
            case 4:
                v3_12 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = 0;
                v12 = 1;
                break;
            case 5:
                v3_12 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = 0;
                v12 = 1;
                break;
            case 6:
                v3_17 = v7.e;
                int v4_14 = v7.d;
                v5_27 = ((com.yunke.rpa.uni.UiObject) v7.c);
                v6_9 = ((String) v7.b);
                int v15_3 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15_0 = v4_14;
                v4_4 = v15_3;
                v11_0 = 0;
                v12 = 1;
                break;
            case 7:
            case 9:
                v3_12 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = 0;
                v12 = 1;
                break;
            case 8:
                v3_14 = v7.e;
                v15_0 = v7.d;
                int v4_12 = ((com.yunke.rpa.uni.UiObject) v7.c);
                v5_25 = ((String) v7.b);
                Object v6_11 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_12 = v4_12;
                v4_4 = v6_11;
                v11_0 = 0;
                v12 = 1;
                v13_1 = 1300;
                break;
            case 10:
                v3_12 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = 0;
                v12 = 1;
                break;
            case 11:
                v3_12 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v11_0 = 0;
                v12 = 1;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v12 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v8_10 = (v3_17 + 1);
        v3_12 = v6_9;
    }

    public final Object h(com.yunke.repository.db.table.AggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$g v0_2;
        if (!(p11 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$g)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$g(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$g) p11);
            Object v1_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$g) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$g) p11).f = (v1_2 - -2147483648);
            }
        }
        Object v11_4;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v7_0;
        Object v2_2;
        Object v11_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_2.f;
        Boolean v3_0 = "";
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Object v11_2 = p10.getFriendType();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v11_2);
            if (v11_2.intValue() <= 2) {
                v11_4 = 0;
            } else {
                v11_4 = 1;
            }
            Object v2_1 = p10.getCusRemark();
            if (v2_1 == null) {
                v2_1 = "";
            }
            v0_2.a = this;
            v0_2.b = p10;
            v0_2.c = v11_4;
            v0_2.f = 1;
            v2_2 = this.i(v2_1, v11_4, v0_2);
            if (v2_2 != v1_1) {
                v7_0 = this;
                if (!((Boolean) v2_2).booleanValue()) {
                    int v10_2 = p10.getCusNickName();
                    if (v10_2 != 0) {
                        v3_0 = v10_2;
                    }
                    int v10_3;
                    if (v11_4 == null) {
                        v10_3 = 0;
                    } else {
                        v10_3 = 1;
                    }
                    v0_2.a = 0;
                    v0_2.b = 0;
                    v0_2.f = 2;
                    v11_1 = v7_0.i(v3_0, v10_3, v0_2);
                    if (v11_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                int v10_1 = v0_2.c;
                Object v2_4 = ((com.yunke.repository.db.table.AggregateChatModel) v0_2.b);
                v7_0 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                v11_4 = v10_1;
                p10 = v2_4;
                v2_2 = v11_1;
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        if (!((Boolean) v11_1).booleanValue()) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object i(String p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$h)) {
            v1_1 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$h(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$h) p20);
            com.yunke.helper.script.aggregateChat.WeworkAggregateChat v2_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$h) p20).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$h) p20).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$h v7 = v1_1;
        com.yunke.rpa.uni.UiObject v3_7;
        com.yunke.rpa.uni.UiObject v3_0;
        Object v0_22;
        int v5_10;
        boolean v11_1;
        Object v0_7 = v7.c;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_7);
                if (!android.text.TextUtils.isEmpty(p18)) {
                    v0_22 = p18;
                    v7.a = p18;
                    v7.e = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_3) {
                        v3_7 = com.yunke.rpa.api.By.a.q("android.widget.EditText").P(3000);
                        if (v3_7 == null) {
                        } else {
                            v7.a = v0_22;
                            v7.b = v3_7;
                            v7.e = 2;
                            v11_1 = 1;
                            if (com.yunke.rpa.uni.UiObject.C(v3_7, 0, 1, 0, v7, 4, 0) != v1_3) {
                                v5_10 = v0_22;
                                v7.a = v5_10;
                                v7.b = v3_7;
                                v7.e = 3;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_3) {
                                    v3_7.L0(v5_10, 0, v11_1);
                                    v7.a = v5_10;
                                    v7.b = 0;
                                    v7.e = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_3) {
                                        v3_0 = v5_10;
                                        Object v0_1 = com.yunke.helper.script.Script.a;
                                        if (v0_1.v()) {
                                            int v4_1 = com.yunke.rpa.api.By.a;
                                            int v5_3 = v4_1.q("androidx.recyclerview.widget.RecyclerView").w0(v11_1).P(3000);
                                            if (v5_3 == 0) {
                                                v5_3 = v4_1.q("android.widget.ListView").w0(v11_1).P(3000);
                                            }
                                            if (v5_3 == 0) {
                                                com.yunke.util.j.a(v0_1.n(), "没找到");
                                            } else {
                                                if (v5_3.p() <= v11_1) {
                                                } else {
                                                    int v6_3 = v5_3.I(v4_1.R0(v3_0).m("android.widget.TextView"));
                                                    String v12_0 = v6_3.size();
                                                    StringBuilder v13_1 = new StringBuilder();
                                                    v13_1.append("---list----");
                                                    v13_1.append(v12_0);
                                                    com.yunke.util.LogUtils.a.c(v13_1.toString());
                                                    if (v6_3.isEmpty()) {
                                                        com.yunke.rpa.uni.UiObject v3_1 = v5_3.N(v4_1.V0("微信昵称").p0(v3_0).m("android.widget.TextView"));
                                                        if (v3_1 == null) {
                                                        } else {
                                                            v7.a = 0;
                                                            v7.e = 6;
                                                            if (com.yunke.rpa.uni.UiObject.C(v3_1, 0, 1, 0, v7, 4, 0) != v1_3) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_1);
                                                            } else {
                                                                return v1_3;
                                                            }
                                                        }
                                                    } else {
                                                        if (v0_1.v()) {
                                                            com.yunke.rpa.uni.UiObject v3_3 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v6_3));
                                                            v7.a = 0;
                                                            v7.e = 5;
                                                            if (com.yunke.rpa.uni.UiObject.C(v3_3, 0, 1, 0, v7, 4, 0) != v1_3) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_1);
                                                            } else {
                                                                return v1_3;
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v1_3;
                                    }
                                } else {
                                    return v1_3;
                                }
                            } else {
                                return v1_3;
                            }
                        }
                    } else {
                        return v1_3;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                com.yunke.rpa.uni.UiObject v3_10 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v0_22 = v3_10;
                break;
            case 2:
                v3_7 = ((com.yunke.rpa.uni.UiObject) v7.b);
                v5_10 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v11_1 = 1;
                break;
            case 3:
                v3_7 = ((com.yunke.rpa.uni.UiObject) v7.b);
                v5_10 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v11_1 = 1;
                break;
            case 4:
                v3_0 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v11_1 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_7);
                v11_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_1);
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_7);
                v11_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object k(com.yunke.repository.db.table.AggregateChatModel p24, kotlin.coroutines.Continuation p25)
    {
        int v1_1;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat v2_0;
        if (!(p25 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$i)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$i(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$i) p25);
            com.yunke.helper.script.aggregateChat.WeworkAggregateChat v2_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$i) p25).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$i) p25).i = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v8_11;
        String v5_0;
        boolean v10_0;
        boolean v10_1;
        boolean v10_2;
        boolean v10_3;
        void v6_0;
        boolean v10_4;
        int v11_0;
        Object v0_18;
        int v11_1;
        int v4_3;
        int v4_4;
        int v11_3;
        boolean v14_8;
        int v13_11;
        int v12_1;
        int v13_12;
        int v12_2;
        Object v8_7;
        int v4_11;
        Object v0_8 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_8);
                v0_18 = p24;
                v11_3 = v2_0;
                v4_4 = 1;
                v10_3 = 0;
                v12_2 = 0;
                while(true) {
                    int v13_19 = v0_18.getMsgContentList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_19);
                    if (v12_2 >= v13_19.size()) {
                        Object v8_12 = v0_18;
                        String v5_3 = v8_12.getMsgId();
                        v1_1.a = v11_3;
                        v1_1.b = v8_12;
                        v1_1.c = v4_4;
                        v1_1.i = 7;
                        if (com.yunke.helper.script.aggregateChat.WechatAggregateChat.a.m(v5_3, v1_1) != v3_0) {
                            v5_0 = v8_12;
                            v6_0 = v11_3;
                            int v4_0;
                            if (v4_4 == 0) {
                                v4_0 = 0;
                            } else {
                                v4_0 = 1;
                            }
                            v6_0.j(v5_0, v4_0);
                            boolean v14_0 = String.valueOf(v5_0.getId());
                            int v16_0 = v5_0.getFriendType();
                            v1_1.a = 0;
                            v1_1.b = 0;
                            v1_1.i = 8;
                            if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v14_0, 1, v16_0, v5_0, v1_1) != v3_0) {
                                com.yunke.rpa.api.By.a.g(0, 1);
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v3_0;
                            }
                        } else {
                            return v3_0;
                        }
                    } else {
                        if (com.yunke.helper.script.Script.a.v()) {
                            int v13_3 = v0_18.getMsgContentList();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v13_3);
                            int v13_5 = ((com.yunke.repository.db.model.MsgContent) v13_3.get(v12_2));
                            boolean v14_1 = v13_5.getAnswerType();
                            switch (v14_1.hashCode()) {
                                case 49:
                                    if (v14_1.equals("1")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                        boolean v14_10 = String.valueOf(v13_5.getAnswer());
                                        v1_1.a = v11_3;
                                        v1_1.b = v0_18;
                                        v1_1.c = v12_2;
                                        v1_1.d = v10_3;
                                        v1_1.i = 1;
                                        Object v18_2 = v0_18;
                                        v0_8 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v14_10, 0, 0, 1, v18_2, v1_1, 2, 0);
                                        v8_11 = v18_2;
                                        if (v0_8 != v3_0) {
                                            v4_11 = v10_3;
                                            v10_4 = v12_2;
                                            v12_2 = (v10_4 + 1);
                                            v10_3 = v4_11;
                                            v4_4 = ((Boolean) v0_8).booleanValue();
                                            v0_18 = v8_11;
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                    }
                                case 50:
                                    if (v14_1.equals("2")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                        int v13_10 = 1;
                                        while(true) {
                                            boolean v14_3 = (v12_2 + v13_10);
                                            boolean v15_2 = v0_18.getMsgContentList();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v15_2);
                                            if ((v14_3 >= v15_2.size()) || (v13_10 >= 5)) {
                                                break;
                                            }
                                            boolean v15_4 = v0_18.getMsgContentList();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v15_4);
                                            boolean v14_5 = ((com.yunke.repository.db.model.MsgContent) v15_4.get(v14_3));
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v14_5.getAnswerType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v14_5.getAnswerType(), "3"))) {
                                                break;
                                            }
                                            v13_10++;
                                        }
                                        v1_1.a = v11_3;
                                        v1_1.b = v0_18;
                                        v1_1.c = v12_2;
                                        v1_1.d = v10_3;
                                        v1_1.e = v4_4;
                                        v1_1.f = v13_10;
                                        v1_1.i = 2;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                            v14_8 = v11_3;
                                            v11_0 = v10_3;
                                            v10_0 = v4_4;
                                            v4_3 = v13_10;
                                            v13_11 = v0_18;
                                            v1_1.a = v14_8;
                                            v1_1.b = v13_11;
                                            v1_1.c = v12_2;
                                            v1_1.d = v11_0;
                                            v1_1.e = v10_0;
                                            v1_1.f = v4_3;
                                            v1_1.i = 3;
                                            v0_8 = v14_8.e("图片", v1_1);
                                            if (v0_8 != v3_0) {
                                                v8_7 = v11_0;
                                                v11_1 = v12_2;
                                                v12_1 = v13_11;
                                                v13_12 = v14_8;
                                                if (!((Boolean) v0_8).booleanValue()) {
                                                    v0_18 = v12_1;
                                                    v12_2 = (v11_1 + v4_3);
                                                    v10_3 = (v4_3 + v8_7);
                                                    v4_4 = v10_0;
                                                    v11_3 = v13_12;
                                                } else {
                                                    v1_1.a = v13_12;
                                                    v1_1.b = v12_1;
                                                    v1_1.c = v11_1;
                                                    v1_1.d = v8_7;
                                                    v1_1.e = v4_3;
                                                    v1_1.i = 4;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                        v10_1 = v8_7;
                                                        v1_1.a = v13_12;
                                                        v1_1.b = v12_1;
                                                        v1_1.c = v11_1;
                                                        v1_1.d = v10_1;
                                                        v1_1.e = v4_3;
                                                        v1_1.i = 5;
                                                        if (v13_12.b(v10_1, v4_3, v1_1) != v3_0) {
                                                            boolean v15_7 = v10_1;
                                                            v1_1.a = v13_12;
                                                            v1_1.b = v12_1;
                                                            v1_1.c = v11_1;
                                                            v1_1.d = v15_7;
                                                            v1_1.e = v4_3;
                                                            v1_1.i = 6;
                                                            int v19_0 = v1_1;
                                                            int v16_1 = v4_3;
                                                            v0_8 = com.yunke.helper.script.util.WechatChattingManager.a.o(v15_7, v16_1, 0, 1, v19_0);
                                                            if (v0_8 != v3_0) {
                                                                v10_2 = v15_7;
                                                                v4_3 = v16_1;
                                                                v1_1 = v19_0;
                                                                Object v0_17;
                                                                if (v0_8 != null) {
                                                                    v0_17 = 0;
                                                                } else {
                                                                    v0_17 = 1;
                                                                }
                                                                v8_7 = v10_2;
                                                                v10_0 = v0_17;
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                    }
                                case 51:
                                    if (v14_1.equals("3")) {
                                    } else {
                                    }
                                    break;
                                case 52:
                                default:
                                    break;
                                case 53:
                                    if (v14_1.equals("5")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                    } else {
                                    }
                                    break;
                            }
                            v12_2++;
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            case 1:
                v4_11 = v1_1.d;
                v10_4 = v1_1.c;
                int v11_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                int v12_7 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v8_11 = v11_5;
                v11_3 = v12_7;
                break;
            case 2:
                v4_3 = v1_1.f;
                v10_0 = v1_1.e;
                v11_0 = v1_1.d;
                v12_2 = v1_1.c;
                v13_11 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_8 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 3:
                v4_3 = v1_1.f;
                v10_0 = v1_1.e;
                v11_0 = v1_1.d;
                v12_2 = v1_1.c;
                v13_11 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_8 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 4:
                v4_3 = v1_1.e;
                v10_1 = v1_1.d;
                v11_1 = v1_1.c;
                v12_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_12 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 5:
                v4_3 = v1_1.e;
                v10_1 = v1_1.d;
                v11_1 = v1_1.c;
                v12_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_12 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 6:
                v4_3 = v1_1.e;
                v10_2 = v1_1.d;
                v11_1 = v1_1.c;
                v12_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_12 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 7:
                v4_4 = v1_1.c;
                v5_0 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v6_0 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_8);
                com.yunke.rpa.api.By.a.g(0, 1);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final Object l(com.yunke.repository.db.table.AggregateChatModel p9, long p10, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$j v0_2;
        if (!(p12 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$j)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$j(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$j) p12);
            Object v1_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$j) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$j) p12).f = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v12_4;
        java.util.Iterator v12_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            java.util.Iterator v12_2 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.c(v12_2.n(), "----sendNow----");
            if (p9 != null) {
                Object v2_2 = p9.getMsgContentList();
                if (v2_2 != null) {
                    com.yunke.util.j.c(v12_2.n(), "----sendNow----111");
                    v12_4 = v2_2.iterator();
                    while (v12_4.hasNext()) {
                        Object v2_8 = ((com.yunke.repository.db.model.MsgContent) v12_4.next());
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_8.getAnswerType(), "1")) {
                            String v5_5 = com.yunke.helper.script.Script.a.n();
                            Object v2_9 = v2_8.getAnswerType();
                            String v6_2 = new StringBuilder();
                            v6_2.append("----sendNow--当前类型不支持--");
                            v6_2.append(v2_9);
                            com.yunke.util.j.c(v5_5, v6_2.toString());
                        } else {
                            String v6_3 = p9.getCusWxId();
                            String v7_1 = "";
                            if (v6_3 == null) {
                                v6_3 = "";
                            }
                            Object v2_11 = v2_8.getAnswer();
                            if (v2_11 != null) {
                                v7_1 = v2_11;
                            }
                            com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.n(v6_3, v7_1);
                            v0_2.a = p9;
                            v0_2.b = v12_4;
                            v0_2.c = p10;
                            v0_2.f = 1;
                            if (kotlinx.coroutines.DelayKt.delay(p10, v0_2) == v1_1) {
                            }
                        }
                        return v1_1;
                    }
                    Object v9_5 = p9.getMsgId();
                    v0_2.a = 0;
                    v0_2.b = 0;
                    v0_2.f = 2;
                    if (com.yunke.helper.script.aggregateChat.WechatAggregateChat.a.m(v9_5, v0_2) != v1_1) {
                        return kotlin.Unit.INSTANCE;
                    }
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                Object v9_4 = v0_2.c;
                int v11_1 = ((java.util.Iterator) v0_2.b);
                Object v2_4 = ((com.yunke.repository.db.table.AggregateChatModel) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v12_4 = v11_1;
                p10 = v9_4;
                p9 = v2_4;
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object m(String p19, kotlin.coroutines.Continuation p20)
    {
        Object v2_1;
        Object v0_0 = p19;
        if (!(p20 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$k)) {
            v2_1 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$k(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$k) p20);
            com.yunke.helper.script.aggregateChat.WeworkAggregateChat v3_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$k) p20).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$k) p20).e = (v3_2 - -2147483648);
            }
        }
        String v1_1;
        int v11_0;
        com.yunke.rpa.uni.UiObject v4_13;
        com.yunke.rpa.uni.UiObject v4_9;
        Object v0_17;
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$k v8 = v2_1;
        String v1_3 = v8.c;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_4 = v8.e;
        if (v4_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_3);
            String v1_5 = com.yunke.helper.script.Script.a.n();
            com.yunke.rpa.uni.UiObject v4_6 = new StringBuilder();
            v4_6.append("----sendText--");
            v4_6.append(p19);
            com.yunke.util.j.c(v1_5, v4_6.toString());
            v4_9 = com.yunke.rpa.api.By.a.q("android.widget.EditText").P(1000);
            if (v4_9 == null) {
                v1_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
            } else {
                v8.a = p19;
                v8.b = v4_9;
                v8.e = 1;
                v1_1 = 0;
                v11_0 = 1;
                if (com.yunke.rpa.uni.UiObject.C(v4_9, 0, 1, 0, v8, 4, 0) != v2_2) {
                    v8.a = v0_0;
                    v8.b = v4_9;
                    v8.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v2_2) {
                        v4_13 = v0_0;
                        v0_17 = v4_9;
                        v0_17.L0(v4_13, v1_1, v11_0);
                        if (com.yunke.helper.script.Script.a.v()) {
                            v8.a = 0;
                            v8.b = 0;
                            v8.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v2_2) {
                                if (com.yunke.helper.script.Script.a.v()) {
                                    com.yunke.rpa.uni.UiObject v4_3 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").P(2000);
                                    if (v4_3 == null) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
                                    } else {
                                        v8.e = 4;
                                        if (com.yunke.rpa.uni.UiObject.C(v4_3, 0, 1, 0, v8, 4, 0) == v2_2) {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
                        }
                    }
                }
            }
        } else {
            if (v4_4 == 1) {
                Object v0_16 = ((com.yunke.rpa.uni.UiObject) v8.b);
                com.yunke.rpa.uni.UiObject v4_11 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_9 = v0_16;
                v0_0 = v4_11;
                v1_1 = 0;
                v11_0 = 1;
            } else {
                if (v4_4 == 2) {
                    v0_17 = ((com.yunke.rpa.uni.UiObject) v8.b);
                    v4_13 = ((String) v8.a);
                    kotlin.ResultKt.throwOnFailure(v1_3);
                    v1_1 = 0;
                    v11_0 = 1;
                } else {
                    if (v4_4 == 3) {
                        kotlin.ResultKt.throwOnFailure(v1_3);
                        v1_1 = 0;
                        v11_0 = 1;
                    } else {
                        if (v4_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_3);
                            v11_0 = 1;
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
    }

    public final void n(String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "conversationId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "content");
        try {
            String v1_2 = com.yunke.helper.script.Script.a;
            android.content.Intent v2_2 = v1_2.n();
            String v3_3 = new StringBuilder();
            v3_3.append("----sendWeworkMessageToId--");
            v3_3.append(p6);
            v3_3.append("--");
            v3_3.append(p7);
            com.yunke.util.j.c(v2_2, v3_3.toString());
            android.content.Intent v2_1 = new android.content.Intent("com.tuoming.wework.SEND_MESSAGE");
            v2_1.putExtra("conversationId", p6);
            v2_1.putExtra("messageContent", p7);
            com.yunke.helper.UiApp.mContext.sendBroadcast(v2_1);
            com.yunke.util.j.c(v1_2.n(), "----发送完成---");
            return;
        } catch (String v6_4) {
            String v7_3 = com.yunke.helper.script.Script.a.n();
            String v6_5 = v6_4.getMessage();
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("----发送失败---");
            v0_2.append(v6_5);
            com.yunke.util.j.c(v7_3, v0_2.toString());
            return;
        }
    }

    public final void o(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "log");
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("---WeworkAggregateChat--");
        v1_1.append(p4);
        com.yunke.util.j.c(v0_2, v1_1.toString());
        return;
    }

    public final Object p(com.yunke.repository.db.table.AggregateChatModel p9, com.yunke.repository.db.table.AggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.aggregateChat.WeworkAggregateChat$l v0_2;
        if (!(p11 instanceof com.yunke.helper.script.aggregateChat.WeworkAggregateChat$l)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$l(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$l) p11);
            Object v1_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$l) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$l) p11).f = (v1_2 - -2147483648);
            }
        }
        String v10_2;
        int v2_4;
        Object v11_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.f;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (p10 == null) {
                Object v11_5 = kotlinx.coroutines.Dispatchers.getMain();
                int v2_3 = new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$m(p9, 0);
                v0_2.a = this;
                v0_2.b = p9;
                v0_2.c = p10;
                v0_2.f = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v11_5, v2_3, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                Object v11_2 = p10.getWechatType();
                if (((v11_2 != null) && (v11_2.intValue() == 1)) || (p9.getIndex() != p10.getIndex())) {
                }
            }
            v2_4 = this;
            v0_2.a = v2_4;
            v0_2.b = p9;
            v0_2.c = 0;
            v0_2.f = 2;
            v11_1 = v2_4.d(p9, p10, v0_2);
            if (v11_1 != v1_1) {
                v10_2 = v2_4;
                if (!((Boolean) v11_1).booleanValue()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    v0_2.a = v10_2;
                    v0_2.b = p9;
                    v0_2.f = 3;
                    if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) != v1_1) {
                        v0_2.a = 0;
                        v0_2.b = 0;
                        v0_2.f = 4;
                        if (v10_2.k(p9, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p10 = ((com.yunke.repository.db.table.AggregateChatModel) v0_2.c);
                p9 = ((com.yunke.repository.db.table.AggregateChatModel) v0_2.b);
                v2_4 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    p9 = ((com.yunke.repository.db.table.AggregateChatModel) v0_2.b);
                    v10_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 == 3) {
                        p9 = ((com.yunke.repository.db.table.AggregateChatModel) v0_2.b);
                        v10_2 = ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v11_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
