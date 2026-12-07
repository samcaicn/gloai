package com.yunke.helper.script.aggregateChat;
public final class WhatsAppAggregateChat {
    public static final com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat a;
    private static String b;
    public static final int c;

    static WhatsAppAggregateChat()
    {
        com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat.a = new com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat();
        int v0_3 = com.yunke.login.l0.C().userId;
        if (v0_3 == 0) {
            v0_3 = "";
        }
        com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat.b = v0_3;
        com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat.c = 8;
        return;
    }

    private WhatsAppAggregateChat()
    {
        return;
    }

    public static final synthetic String a()
    {
        return com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat.b;
    }

    private final boolean e(com.yunke.repository.db.table.AggregateChatModel p3, com.yunke.repository.db.table.AggregateChatModel p4)
    {
        if (p4 != 0) {
            int v0_0 = p4.getWechatType();
            if ((v0_0 != 0) && ((v0_0.intValue() == 3) && (p3.getIndex() == p4.getIndex()))) {
                return 0;
            }
        }
        return 1;
    }

    public final Object b(com.yunke.repository.db.table.AggregateChatModel p12, kotlin.coroutines.Continuation p13)
    {
        boolean v0_2;
        if (!(p13 instanceof com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$a)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$a(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$a) p13);
            String v1_3 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$a) p13).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$a) p13).d = (v1_3 - -2147483648);
            }
        }
        String v13_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.d;
        int v3_0 = 1;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v0_2.a = p12;
            v0_2.d = 1;
            v13_1 = com.yunke.helper.script.util.WhatsAppUtil.a.s(v0_2);
            if (v13_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p12 = ((com.yunke.repository.db.table.AggregateChatModel) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            }
        }
        String v13_4 = ((String) v13_1);
        boolean v0_4 = com.yunke.helper.script.Script.a.n();
        String v1_2 = p12.getUserWxAlias();
        boolean v2_2 = kotlin.jvm.internal.Intrinsics.areEqual(v13_4, p12.getUserWxAlias());
        boolean v4_0 = p12.getUserWxAlias();
        Boolean v5 = "";
        if (!v4_0) {
            v4_0 = "";
        }
        boolean v4_1 = kotlin.text.StringsKt.contains$default(v13_4, v4_0, 0, 2, 0);
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("--当前获取的登录ID--");
        v9_1.append(v13_4);
        v9_1.append("---要发送的登录ID--");
        v9_1.append(v1_2);
        v9_1.append("---");
        v9_1.append(v2_2);
        v9_1.append("---");
        v9_1.append(v4_1);
        com.yunke.util.j.c(v0_4, v9_1.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_4, p12.getUserWxAlias())) {
            boolean v12_4 = p12.getUserWxAlias();
            if (v12_4) {
                v5 = v12_4;
            }
            if (!kotlin.text.StringsKt.contains$default(v13_4, v5, 0, 2, 0)) {
                v3_0 = 0;
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public final void c(com.yunke.repository.db.table.AggregateChatModel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "model");
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p20.getLogId()))) {
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("message_reply_whatsapp");
            v4_2.setId(p20.getLogId());
            v4_2.setAssId(p20.getLogId());
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_5 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v4_2.setStartTime(v5_5);
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_6 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v4_2.setEndTime(v5_6);
            android.app.Application v0_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.q(p20);
            if (v0_1 != null) {
                v4_2.setCustomers(kotlin.collections.CollectionsKt.listOf(v0_1));
            }
            v2_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v4_2));
            v2_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v2_1);
        }
        return;
    }

    public final Object d(com.yunke.repository.db.table.AggregateChatModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$b)) {
            v2_1 = new com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$b(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$b) p20);
            String v3_20 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$b) p20).g;
            if ((v3_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$b) p20).g = (v3_20 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$b v8 = v2_1;
        Object v9_2;
        String v3_6;
        boolean v10_0;
        Object v9_4;
        Object v9_0;
        Object v1_12;
        Object v9_1;
        Object v1_22;
        String v3_4;
        String v11_11;
        Object v7_7;
        String v3_0;
        Object v1_1 = v8.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                String v3_24 = p19.getCusPhone();
                if (v3_24 == null) {
                    v3_24 = "";
                }
                Object v9_13 = p19.getCusNickName();
                if (v9_13 == null) {
                    v9_13 = "";
                }
                v8.a = this;
                v8.b = p19;
                v8.g = 1;
                v1_1 = com.yunke.helper.script.util.WhatsAppUtil.a.W(v3_24, v9_13, "", v8);
                if (v1_1 != v2_2) {
                    v9_0 = this;
                    v3_0 = p19;
                    if (((String) v1_1) == null) {
                        v10_0 = "";
                        v8.a = v9_0;
                        v8.b = v3_0;
                        v8.g = 4;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v8) != v2_2) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----搜索正常，准备去发消息---");
                            Object v1_11 = v3_0.getMsgContentList();
                            if (v1_11 == null) {
                                String v13_0;
                                String v15_0 = v3_0;
                                String v11_1 = v9_0;
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----发送完成，去更新数据---");
                                v11_1.c(v15_0);
                                Object v1_15 = v15_0.getId();
                                if (v1_15 != null) {
                                    v13_0 = v1_15;
                                } else {
                                    v13_0 = v10_0;
                                }
                                v8.a = 0;
                                v8.b = 0;
                                v8.c = 0;
                                v8.g = 10;
                                if (v11_1.g(1, v13_0, 1, v15_0, v8) != v2_2) {
                                    return 0;
                                } else {
                                }
                            } else {
                                v1_12 = v1_11.iterator();
                                while (v1_12.hasNext()) {
                                    Object v7_3 = ((com.yunke.repository.db.model.MsgContent) v1_12.next());
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_3.getAnswerType(), "1")) || (android.text.TextUtils.isEmpty(String.valueOf(v7_3.getAnswer())))) {
                                        String v11_8 = com.yunke.helper.script.Script.a.n();
                                        Object v7_4 = v7_3.getAnswerType();
                                        int v12_4 = new StringBuilder();
                                        v12_4.append("----当前消息异常，不去发送消息---");
                                        v12_4.append(v7_4);
                                        com.yunke.util.j.c(v11_8, v12_4.toString());
                                    } else {
                                        v8.a = v9_0;
                                        v8.b = v3_0;
                                        v8.c = v1_12;
                                        v8.d = v7_3;
                                        v8.g = 5;
                                        String v11_10 = com.yunke.helper.script.util.WhatsAppUtil.a.m(v8);
                                        if (v11_10 != v2_2) {
                                            v9_1 = v1_12;
                                            v1_1 = v11_10;
                                            v11_11 = v9_0;
                                            v7_7 = v3_0;
                                            v3_4 = v7_3;
                                            Object v1_18 = ((String) v1_1);
                                            int v12_7 = com.yunke.helper.script.Script.a.n();
                                            String v13_3 = new StringBuilder();
                                            v13_3.append("----当前获取到的friendName--");
                                            v13_3.append(v1_18);
                                            com.yunke.util.j.c(v12_7, v13_3.toString());
                                            v8.a = v11_11;
                                            v8.b = v7_7;
                                            v8.c = v9_1;
                                            v8.d = v3_4;
                                            v8.g = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v2_2) {
                                                v1_22 = v9_1;
                                                v9_2 = v7_7;
                                                String v3_8 = String.valueOf(v3_4.getAnswer());
                                                v8.a = v11_11;
                                                v8.b = v9_2;
                                                v8.c = v1_22;
                                                v8.d = 0;
                                                v8.g = 7;
                                                String v3_9 = com.yunke.helper.script.util.WhatsAppUtil.a.X(v3_8, v8);
                                                if (v3_9 != v2_2) {
                                                    v3_6 = v1_22;
                                                    v1_1 = v3_9;
                                                    String v15_2 = v9_2;
                                                    Object v1_23 = ((String) v1_1);
                                                    if (v1_23 == null) {
                                                        v8.a = v11_11;
                                                        v8.b = v15_2;
                                                        v8.c = v3_6;
                                                        v8.g = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v8) != v2_2) {
                                                            v9_4 = v15_2;
                                                            v1_12 = v3_6;
                                                            v3_0 = v9_4;
                                                            v9_0 = v11_11;
                                                        } else {
                                                        }
                                                    } else {
                                                        String v13_4;
                                                        String v3_11 = com.yunke.helper.script.Script.a.n();
                                                        int v4_2 = new StringBuilder();
                                                        v4_2.append("---内容发送失败---");
                                                        v4_2.append(v1_23);
                                                        com.yunke.util.j.c(v3_11, v4_2.toString());
                                                        String v3_12 = v15_2.getId();
                                                        if (v3_12 != null) {
                                                            v13_4 = v3_12;
                                                        } else {
                                                            v13_4 = v10_0;
                                                        }
                                                        v8.a = v1_23;
                                                        v8.b = 0;
                                                        v8.c = 0;
                                                        v8.g = 8;
                                                        if (com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat.a.g(0, v13_4, 2, v15_2, v8) != v2_2) {
                                                            return v1_23;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                }
                            }
                        } else {
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----准备搜第二次，有可能第一次搜索失败，数据获取有问题----");
                        boolean v10_2 = v3_0.getCusNickName();
                        if (!v10_2) {
                            v10_2 = "";
                        }
                        String v11_0 = v3_0.getCusNickName();
                        if (v11_0 == null) {
                            v11_0 = "";
                        }
                        v8.a = v9_0;
                        v8.b = v3_0;
                        v8.g = 2;
                        v1_1 = com.yunke.helper.script.util.WhatsAppUtil.a.W(v10_2, v11_0, "", v8);
                        if (v1_1 != v2_2) {
                            Object v1_6 = ((String) v1_1);
                            if (v1_6 == null) {
                                v10_0 = "";
                            } else {
                                String v5_4;
                                int v4_5 = com.yunke.helper.script.Script.a.n();
                                String v5_2 = new StringBuilder();
                                v5_2.append("搜索好友失败: ");
                                v5_2.append(v1_6);
                                com.yunke.util.j.c(v4_5, v5_2.toString());
                                Object v7_9 = v3_0;
                                int v4_6 = v7_9.getId();
                                if (v4_6 != 0) {
                                    v5_4 = v4_6;
                                } else {
                                    v5_4 = "";
                                }
                                v8.a = v1_6;
                                v8.b = 0;
                                v8.g = 3;
                                if (com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat.a.g(0, v5_4, 3, v7_9, v8) != v2_2) {
                                    return v1_6;
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_0 = ((com.yunke.repository.db.table.AggregateChatModel) v8.b);
                v9_0 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v3_0 = ((com.yunke.repository.db.table.AggregateChatModel) v8.b);
                v9_0 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
            case 8:
                String v2_7 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v2_7;
            case 4:
                v3_0 = ((com.yunke.repository.db.table.AggregateChatModel) v8.b);
                v9_0 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = "";
                break;
            case 5:
                v3_4 = ((com.yunke.repository.db.model.MsgContent) v8.d);
                v9_1 = ((java.util.Iterator) v8.c);
                boolean v10_11 = ((com.yunke.repository.db.table.AggregateChatModel) v8.b);
                v11_11 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = "";
                v7_7 = v10_11;
                break;
            case 6:
                v3_4 = ((com.yunke.repository.db.model.MsgContent) v8.d);
                Object v9_8 = ((java.util.Iterator) v8.c);
                boolean v10_9 = ((com.yunke.repository.db.table.AggregateChatModel) v8.b);
                v11_11 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_22 = v9_8;
                v9_2 = v10_9;
                v10_0 = "";
                break;
            case 7:
                v3_6 = ((java.util.Iterator) v8.c);
                v9_2 = ((com.yunke.repository.db.table.AggregateChatModel) v8.b);
                boolean v10_7 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_11 = v10_7;
                v10_0 = "";
                break;
            case 9:
                v3_6 = ((java.util.Iterator) v8.c);
                v9_4 = ((com.yunke.repository.db.table.AggregateChatModel) v8.b);
                boolean v10_4 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_11 = v10_4;
                v10_0 = "";
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object f(com.yunke.repository.db.table.AggregateChatModel p11, com.yunke.repository.db.table.AggregateChatModel p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$c)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$c(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$c) p13);
            String v1_9 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$c) p13).e;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$c) p13).e = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$c v6 = v0_3;
        Object v11_11;
        String v1_3;
        kotlin.Unit v5_0;
        String v12_2;
        String v12_17;
        Object v13_3 = v6.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_3);
                if (this.e(p11, p12)) {
                    String v12_22 = com.yunke.helper.script.Script.a.n();
                    Object v13_13 = p11.getIndex();
                    String v1_11 = new StringBuilder();
                    v1_11.append("---WhatsAppAggregateChat---首次使用，去启动---index");
                    v1_11.append(v13_13);
                    com.yunke.util.j.c(v12_22, v1_11.toString());
                    String v12_23 = kotlinx.coroutines.Dispatchers.getMain();
                    Object v13_16 = new com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$d(0);
                    v6.a = this;
                    v6.b = p11;
                    v6.e = 1;
                    if (kotlinx.coroutines.BuildersKt.withContext(v12_23, v13_16, v6) == v0_1) {
                        return v0_1;
                    }
                }
                v12_17 = this;
                v6.a = v12_17;
                v6.b = p11;
                v6.e = 2;
                if (com.yunke.helper.script.util.WhatsAppUtil.a.R(v6) != v0_1) {
                    v6.a = v12_17;
                    v6.b = p11;
                    v6.e = 3;
                    v13_3 = com.yunke.helper.script.util.WhatsAppUtil.a.T(1, v6);
                    if (v13_3 != v0_1) {
                        v5_0 = p11;
                        v1_3 = v12_17;
                        if (!((Boolean) v13_3).booleanValue()) {
                            Object v3_0;
                            Object v11_2 = p11.getId();
                            if (v11_2 != null) {
                                v3_0 = v11_2;
                            } else {
                                v3_0 = "";
                            }
                            v6.a = 0;
                            v6.b = 0;
                            v6.e = 14;
                            if (v1_3.g(0, v3_0, 3, p11, v6) != v0_1) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---返回WhatsApp首页失败");
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v0_1;
                            }
                        } else {
                            v6.a = v1_3;
                            v6.b = p11;
                            v6.e = 4;
                            v13_3 = v1_3.b(p11, v6);
                            if (v13_3 != v0_1) {
                                if (((Boolean) v13_3).booleanValue()) {
                                    v6.a = v1_3;
                                    v6.b = v5_0;
                                    v6.e = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v0_1) {
                                        v12_2 = v1_3;
                                        v11_11 = v5_0;
                                        v6.a = v12_2;
                                        v6.b = v11_11;
                                        v6.e = 7;
                                        if (com.yunke.helper.script.util.WhatsAppUtil.a.T(0, v6) != v0_1) {
                                            v6.a = v12_2;
                                            v6.b = v11_11;
                                            v6.e = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v0_1) {
                                                v6.a = v12_2;
                                                v6.b = v11_11;
                                                v6.e = 9;
                                                v13_3 = com.yunke.helper.script.util.WhatsAppUtil.a.a(v6);
                                                if (v13_3 != v0_1) {
                                                    kotlin.Unit v5_1 = v11_11;
                                                    String v1_7 = v12_2;
                                                    if (!((Boolean) v13_3).booleanValue()) {
                                                        Object v3_2;
                                                        Object v11_13 = v5_1.getId();
                                                        if (v11_13 != null) {
                                                            v3_2 = v11_13;
                                                        } else {
                                                            v3_2 = "";
                                                        }
                                                        v6.a = 0;
                                                        v6.b = 0;
                                                        v6.e = 13;
                                                        if (v1_7.g(0, v3_2, 3, v5_1, v6) != v0_1) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---点击首页搜索按钮失败");
                                                            return kotlin.Unit.INSTANCE;
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    } else {
                                                        v6.a = 0;
                                                        v6.b = 0;
                                                        v6.e = 10;
                                                        v13_3 = v1_7.d(v5_1, v6);
                                                        if (v13_3 != v0_1) {
                                                            Object v13_12 = ((String) v13_3);
                                                            if (v13_12 != null) {
                                                                Object v11_21 = com.yunke.helper.script.Script.a.n();
                                                                String v12_5 = new StringBuilder();
                                                                v12_5.append("---当前发送状态是--");
                                                                v12_5.append(v13_12);
                                                                com.yunke.util.j.c(v11_21, v12_5.toString());
                                                            }
                                                            v6.e = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(500, v6) != v0_1) {
                                                                v6.e = 12;
                                                                if (com.yunke.helper.script.util.WhatsAppUtil.a.T(0, v6) != v0_1) {
                                                                    return kotlin.Unit.INSTANCE;
                                                                } else {
                                                                    return v0_1;
                                                                }
                                                            } else {
                                                                return v0_1;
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
                                        return v0_1;
                                    }
                                } else {
                                    Object v3_3;
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "当前WhatsApp账号不一致，放弃");
                                    Object v11_30 = v5_0.getId();
                                    if (v11_30 != null) {
                                        v3_3 = v11_30;
                                    } else {
                                        v3_3 = "";
                                    }
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.e = 5;
                                    if (v1_3.g(0, v3_3, 7, v5_0, v6) != v0_1) {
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
            case 1:
                p11 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v12_17 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 2:
                p11 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v12_17 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 3:
                p11 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v12_17 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 4:
                Object v11_41 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                String v12_15 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                v5_0 = v11_41;
                v1_3 = v12_15;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 6:
                v11_11 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v12_2 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 7:
                v11_11 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v12_2 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 8:
                v11_11 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v12_2 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 9:
                v11_11 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v12_2 = ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v13_3);
                return kotlin.Unit.INSTANCE;
            case 13:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v13_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object g(int p8, String p9, int p10, com.yunke.repository.db.table.AggregateChatModel p11, kotlin.coroutines.Continuation p12)
    {
        kotlin.Unit v8_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$e(p10, p9, p8, p11, 0), p12);
        if (v8_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v8_1;
        }
    }
}
