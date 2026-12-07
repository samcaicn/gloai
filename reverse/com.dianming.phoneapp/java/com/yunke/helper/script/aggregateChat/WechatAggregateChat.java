package com.yunke.helper.script.aggregateChat;
public final class WechatAggregateChat {
    public static final com.yunke.helper.script.aggregateChat.WechatAggregateChat a;
    public static final int b;

    static WechatAggregateChat()
    {
        com.yunke.helper.script.aggregateChat.WechatAggregateChat.a = new com.yunke.helper.script.aggregateChat.WechatAggregateChat();
        return;
    }

    private WechatAggregateChat()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.aggregateChat.WechatAggregateChat p0, String p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.j(p1, p2, p3, p4);
    }

    private final boolean e(com.yunke.repository.db.table.AggregateChatModel p5)
    {
        CharSequence v0_3 = com.yunke.rpa.api.By.a.q("TextView");
        int v1_2 = com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "ID_CHATTING_UI_TITLE");
        CharSequence v0_1 = v0_3.V(v1_2).P(2000);
        if (v0_1 == null) {
            return 0;
        } else {
            if ((!android.text.TextUtils.equals(v0_1.getText(), p5.getCusRemark())) && (!android.text.TextUtils.equals(v0_1.getText(), p5.getCusNickName()))) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private final boolean f(com.yunke.repository.db.table.AggregateChatModel p7)
    {
        String v0_0 = p7.getCusWxAlias();
        if ((v0_0 == null) || ((v0_0.length() == 0) || (!kotlin.text.StringsKt.startsWith$default(v0_0, "wxid_", 0, 2, 0)))) {
            String v7_1 = p7.getCusNickName();
            if (((v7_1 == null) || (v7_1.length() == 0)) && ((v0_0 != null) && (v0_0.length() != 0))) {
                if (!com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.u(v0_0)) {
                    String v7_7 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append("不是缓存里面的");
                    v1_2.append(v0_0);
                    com.yunke.util.j.c(v7_7, v1_2.toString());
                } else {
                    String v7_9 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v2_2 = new StringBuilder();
                    v2_2.append("---WechatAggregateChat--cusNickName为空且cusWxAlias在缓存中存在，视为wxid: ");
                    v2_2.append(v0_0);
                    com.yunke.util.j.c(v7_9, v2_2.toString());
                    return 1;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    private final void h(com.yunke.repository.db.table.AggregateChatModel p5, boolean p6)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        StringBuilder v1_1 = v0_0.n();
        String v2_2 = new StringBuilder();
        v2_2.append("发送11");
        v2_2.append(p6);
        com.yunke.util.j.a(v1_1, v2_2.toString());
        if (p6 != null) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.g(p5);
            String v6_2 = v0_0.n();
            String v0_2 = com.yunke.util.GsonUtils.a.d(p5);
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("发送");
            v1_2.append(v0_2);
            com.yunke.util.j.a(v6_2, v1_2.toString());
            this.g(p5, "message_reply_wechat");
            return;
        } else {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.D(p5);
            return;
        }
    }

    private final Object j(String p10, String p11, String p12, kotlin.coroutines.Continuation p13)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p10)) {
                if (!android.text.TextUtils.isEmpty(p11)) {
                    String v12_8;
                    String v12_1;
                    StringBuilder v13_3 = "com.android.link.mm.sendText";
                    android.app.Application v2_0 = 0;
                    String v5 = "";
                    switch (p12.hashCode()) {
                        case 49:
                            if (p12.equals("1")) {
                                v5 = "content";
                                kotlin.jvm.internal.Intrinsics.checkNotNull(p10);
                                v12_1 = p10;
                            } else {
                                v12_1 = "";
                            }
                            break;
                        case 50:
                            if (p12.equals("2")) {
                                v13_3 = "com.android.link.mm.sendPic";
                                v12_8 = "imageUri";
                                android.app.Application v6_2 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "mContext");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(p10);
                                String v0_13 = com.yunke.helper.script.wechat.WechatShareScript.a.g(v6_2, new java.io.File(p10), com.yunke.helper.script.wechat.WechatShareScript$ShareType.c.b());
                                if (v0_13 != null) {
                                    v2_0 = v0_13.toString();
                                }
                                if (v2_0 != null) {
                                    v5 = v2_0;
                                } else {
                                }
                                com.yunke.helper.UiApp.mContext.grantUriPermission("com.tencent.mm", v0_13, 1);
                                String v8 = v5;
                                v5 = v12_8;
                                v12_1 = v8;
                            } else {
                            }
                            break;
                        case 51:
                            if (p12.equals("3")) {
                                v13_3 = "com.android.link.mm.sendVideo";
                                v12_8 = "videoUri";
                                android.app.Application v6_1 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "mContext");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(p10);
                                String v0_9 = com.yunke.helper.script.wechat.WechatShareScript.a.g(v6_1, new java.io.File(p10), com.yunke.helper.script.wechat.WechatShareScript$ShareType.e.b());
                                if (v0_9 != null) {
                                    v2_0 = v0_9.toString();
                                }
                                if (v2_0 != null) {
                                    v5 = v2_0;
                                } else {
                                }
                                com.yunke.helper.UiApp.mContext.grantUriPermission("com.tencent.mm", v0_9, 1);
                            } else {
                            }
                            break;
                        case 52:
                            if (p12.equals("4")) {
                                v13_3 = "com.android.link.mm.sendFile";
                                v12_8 = "fileUri";
                                android.app.Application v6_0 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "mContext");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(p10);
                                String v0_6 = com.yunke.helper.script.wechat.WechatShareScript.a.g(v6_0, new java.io.File(p10), com.yunke.helper.script.wechat.WechatShareScript$ShareType.f.b());
                                if (v0_6 != null) {
                                    v2_0 = v0_6.toString();
                                }
                                if (v2_0 != null) {
                                    v5 = v2_0;
                                } else {
                                }
                                com.yunke.helper.UiApp.mContext.grantUriPermission("com.tencent.mm", v0_6, 1);
                            } else {
                            }
                            break;
                        case 53:
                            if (p12.equals("5")) {
                            } else {
                            }
                            break;
                        default:
                    }
                    String v0_1 = new android.content.Intent(v13_3);
                    v0_1.putExtra(v5, v12_1);
                    v0_1.putExtra("username", p11);
                    v0_1.setPackage("com.tencent.mm");
                    com.yunke.helper.UiApp.mContext.sendBroadcast(v0_1);
                    String v12_5 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v13_2 = new StringBuilder();
                    v13_2.append("快速发送");
                    v13_2.append(p10);
                    v13_2.append("--");
                    v13_2.append(p11);
                    com.yunke.util.j.a(v12_5, v13_2.toString());
                    return kotlin.Unit.INSTANCE;
                } else {
                }
            }
        } catch (Exception) {
            return kotlin.Unit.INSTANCE;
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object b(com.yunke.repository.db.table.AggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.aggregateChat.WechatAggregateChat$a)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WechatAggregateChat$a(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$a) p11);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_3 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$a) p11).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$a) p11).d = (v1_3 - -2147483648);
            }
        }
        int v4_0 = v0_3;
        String v11_1 = v4_0.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_1 = v4_0.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            int v2_0 = p10.getIndex();
            v4_0.a = p10;
            v4_0.d = 1;
            v11_1 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v2_0, 0, v4_0, 2, 0);
            if (v11_1 != v0_1) {
                if (((Boolean) v11_1).booleanValue()) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat--返回首页失败");
                    String v3_1 = String.valueOf(p10.getId());
                    Integer v5_1 = p10.getFriendType();
                    v4_0.a = 0;
                    v4_0.d = 2;
                    if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v3_1, 6, v5_1, p10, v4_0) == v0_1) {
                        return v0_1;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.repository.db.table.AggregateChatModel) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object c(com.yunke.repository.db.table.AggregateChatModel p13, kotlin.coroutines.Continuation p14)
    {
        StringBuilder v0_3;
        if (!(p14 instanceof com.yunke.helper.script.aggregateChat.WechatAggregateChat$b)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WechatAggregateChat$b(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$b) p14);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_5 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$b) p14).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$b) p14).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WechatAggregateChat$b v7 = v0_3;
        String v14_6 = v7.b;
        StringBuilder v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_3 = v7.d;
        try {
            if (v1_3 == null) {
                kotlin.ResultKt.throwOnFailure(v14_6);
                if (android.text.TextUtils.isEmpty(p13.getUserWxAlias())) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat---启动成功，当前没有微信号，直接当做校验成功");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                } else {
                    String v14_11 = com.yunke.helper.script.Script.a;
                    com.yunke.util.j.c(v14_11.n(), "---WechatAggregateChat---启动成功，去校验微信号是否一致");
                    com.yunke.helper.script.aggregateChat.AggregateChatScript v1_6 = p13.getUserWxAlias();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
                    if ((!kotlin.text.StringsKt.startsWith$default(v1_6, "wxid_", 0, 2, 0)) || (p13.getIndex() != 0)) {
                        v7.a = p13;
                        v7.d = 1;
                        v14_6 = com.yunke.helper.script.util.WechatScriptUtil.a.N(v7);
                        if (v14_6 != v0_1) {
                            String v14_14 = ((String) v14_6);
                            String v13_21 = com.yunke.helper.script.Script.a;
                            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_10 = v13_21.n();
                            Integer v5_3 = p13.getUserWxAlias();
                            StringBuilder v10_1 = new StringBuilder();
                            v10_1.append("---WechatAggregateChat---当前执行微信号");
                            v10_1.append(v5_3);
                            v10_1.append("--获取到的微信号");
                            v10_1.append(v14_14);
                            com.yunke.util.j.c(v1_10, v10_1.toString());
                            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_1;
                            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_11 = p13.getUserWxAlias();
                            if (v1_11 == null) {
                                v1_1 = 0;
                            } else {
                                v1_1 = kotlin.text.StringsKt.trim(v1_11).toString();
                            }
                            if (android.text.TextUtils.equals(v1_1, kotlin.text.StringsKt.trim(v14_14).toString())) {
                                com.yunke.util.j.c(v13_21.n(), "---WechatAggregateChat---当前微信号一致，校验成功");
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            } else {
                                com.yunke.util.j.c(v13_21.n(), "---WechatAggregateChat---当前微信号不一致，放弃本次");
                                String v13_5 = String.valueOf(p13.getId());
                                Integer v5_0 = p13.getFriendType();
                                v7.a = 0;
                                v7.d = 2;
                                if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v13_5, 7, v5_0, p13, v7) != v0_1) {
                                    com.yunke.rpa.api.By.a.f();
                                    v7.d = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) == v0_1) {
                                        return v0_1;
                                    }
                                } else {
                                    return v0_1;
                                }
                            }
                        }
                    } else {
                        String v14_13 = v14_11.n();
                        String v13_16 = p13.getUserWxAlias();
                        StringBuilder v0_5 = new StringBuilder();
                        v0_5.append("---WechatAggregateChat---");
                        v0_5.append(v13_16);
                        v0_5.append("---忽略校验");
                        com.yunke.util.j.c(v14_13, v0_5.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            } else {
                if (v1_3 == 1) {
                    p13 = ((com.yunke.repository.db.table.AggregateChatModel) v7.a);
                    kotlin.ResultKt.throwOnFailure(v14_6);
                } else {
                    if (v1_3 == 2) {
                        kotlin.ResultKt.throwOnFailure(v14_6);
                    } else {
                        if (v1_3 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v14_6);
                        }
                    }
                }
            }
        } catch (Exception) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object d(com.yunke.repository.db.table.AggregateChatModel p22, com.yunke.repository.db.table.AggregateChatModel p23, kotlin.coroutines.Continuation p24)
    {
        Object v3_1;
        Boolean v1_0 = p22;
        if (!(p24 instanceof com.yunke.helper.script.aggregateChat.WechatAggregateChat$c)) {
            v3_1 = new com.yunke.helper.script.aggregateChat.WechatAggregateChat$c(this, p24);
        } else {
            v3_1 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$c) p24);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v4_8 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$c) p24).d;
            if ((v4_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$c) p24).d = (v4_8 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.AggregateChatScript v4_0;
        int v20_0;
        String v2_0;
        com.yunke.helper.script.aggregateChat.WechatAggregateChat$c v15 = v3_1;
        String v2_2 = v15.b;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aggregateChat.AggregateChatScript v4_4 = v15.d;
        if (v4_4 == null) {
            kotlin.ResultKt.throwOnFailure(v2_2);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat--goToChatting--准备返回首页");
            v15.a = p22;
            v15.d = 1;
            v2_2 = this.b(p22, v15);
            if (v2_2 != v3_2) {
                if (((Boolean) v2_2).booleanValue()) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat--goToChatting--返回首页成功，准备搜索");
                    String v2_11 = String.valueOf(v1_0.getCusWxAlias());
                    Boolean v9_2 = String.valueOf(v1_0.getCusRemark());
                    com.yunke.helper.script.aggregateChat.WechatAggregateChat$c v10_2 = String.valueOf(v1_0.getCusNickName());
                    int v11_1 = String.valueOf(v1_0.getCusWxId());
                    v15.a = v1_0;
                    v15.d = 2;
                    v2_0 = 3;
                    v20_0 = 1;
                    v4_0 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v2_11, v9_2, v10_2, v11_1, 0, 0, 0, 0, 0, 1, v15, 496, 0);
                    if (v4_0 != v3_2) {
                        Boolean v9_0 = v1_0;
                        if (((Boolean) v4_0).booleanValue()) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_0);
                        } else {
                            String v6_0 = String.valueOf(v9_0.getId());
                            Integer v8_0 = v9_0.getFriendType();
                            v15.a = 0;
                            v15.d = v2_0;
                            if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v6_0, 3, v8_0, v9_0, v15) != v3_2) {
                                com.yunke.rpa.api.By.a.f();
                                v15.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v15) == v3_2) {
                                    return v3_2;
                                }
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v4_4 == 1) {
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
            } else {
                if (v4_4 == 2) {
                    v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v15.a);
                    kotlin.ResultKt.throwOnFailure(v2_2);
                    v4_0 = v2_2;
                    v2_0 = 3;
                    v20_0 = 1;
                } else {
                    if (v4_4 == 3) {
                        kotlin.ResultKt.throwOnFailure(v2_2);
                    } else {
                        if (v4_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v2_2);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final void g(com.yunke.repository.db.table.AggregateChatModel p21, String p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "typeStr");
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p21.getLogId()))) {
            android.content.Intent v3_1 = new android.content.Intent();
            v3_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v5_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v5_2.setType(p22);
            v5_2.setId(p21.getLogId());
            v5_2.setAssId(p21.getLogId());
            Class v1_3 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v5_2.setStartTime(v1_3);
            Class v1_4 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v5_2.setEndTime(v1_4);
            android.app.Application v0_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.q(p21);
            if (v0_1 != null) {
                v5_2.setCustomers(kotlin.collections.CollectionsKt.listOf(v0_1));
            }
            v3_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v5_2));
            v3_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v3_1);
        }
        return;
    }

    public final Object i(com.yunke.repository.db.table.AggregateChatModel p41, kotlin.coroutines.Continuation p42)
    {
        com.yunke.helper.script.aggregateChat.WechatAggregateChat v2_0;
        String v1_1;
        if (!(p42 instanceof com.yunke.helper.script.aggregateChat.WechatAggregateChat$d)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.aggregateChat.WechatAggregateChat$d(this, p42);
        } else {
            v1_1 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$d) p42);
            com.yunke.helper.script.aggregateChat.WechatAggregateChat v2_2 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$d) p42).k;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$d) p42).k = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v15_8;
        int v9_9;
        com.yunke.helper.utils.WindowConsoleLogUtils v13_1;
        long v14_1;
        com.yunke.helper.utils.WindowConsoleLogUtils v13_2;
        int v6_0;
        long v14_3;
        long v14_22;
        Object v0_1;
        int v6_3;
        com.yunke.helper.utils.WindowConsoleLogUtils v13_6;
        long v14_24;
        Object v0_3;
        com.yunke.helper.utils.WindowConsoleLogUtils v13_7;
        long v5_2;
        long v14_7;
        long v5_0;
        long v5_4;
        long v14_9;
        int v9_0;
        com.yunke.helper.utils.WindowConsoleLogUtils v13_10;
        int v9_1;
        long v27;
        long v5_5;
        String v15_1;
        long v5_6;
        int v8_0;
        int v6_28;
        int v9_3;
        String v4_1;
        int v8_1;
        String v4_0;
        com.yunke.helper.utils.WindowConsoleLogUtils v13_13;
        String v15_3;
        String v4_2;
        int v9_4;
        long v5_8;
        String v15_5;
        int v9_7;
        int v16;
        long v14_17;
        Object v0_2 = v1_1.i;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_1 = 2;
        boolean v7_0 = 1000;
        switch (v1_1.k) {
            case 0:
                v16 = 1;
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_3 = p41;
                v9_7 = v2_0;
                v4_0 = 1;
                v5_0 = 0;
                v13_7 = 0;
                long v14_11 = v0_3.getMsgContentList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v14_11);
                if (v13_7 >= v14_11.size()) {
                    int v6_2 = v0_3;
                    Object v0_4 = v6_2.getMsgId();
                    v1_1.a = v9_7;
                    v1_1.b = v6_2;
                    v1_1.c = 0;
                    v1_1.d = v4_0;
                    v1_1.k = 14;
                    if (v9_7.m(v0_4, v1_1) != v3_0) {
                        v5_8 = v6_2;
                        v6_3 = v9_7;
                        int v9_8;
                        if (v4_0 == null) {
                            v9_8 = 0;
                        } else {
                            v9_8 = v16;
                        }
                        v6_3.h(v5_8, v9_8);
                        long v19_0 = String.valueOf(v5_8.getId());
                        int v21_0 = v5_8.getFriendType();
                        v1_1.a = 0;
                        v1_1.b = 0;
                        v1_1.k = 15;
                        if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(1, v19_0, 1, v21_0, v5_8, v1_1) != v3_0) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v3_0;
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    if (com.yunke.helper.script.Script.a.v()) {
                        long v14_15 = v0_3.getMsgContentList();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v14_15);
                        v14_17 = ((com.yunke.repository.db.model.MsgContent) v14_15.get(v13_7));
                        String v15_7 = v14_17.getAnswerType();
                        switch (v15_7.hashCode()) {
                            case 49:
                                v27 = v7_0;
                                v8_1 = v6_1;
                                if (v15_7.equals("1")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                    long v19_6 = String.valueOf(v14_17.getAnswer());
                                    v1_1.a = v9_7;
                                    v1_1.b = v0_3;
                                    v1_1.c = 0;
                                    v1_1.d = v13_7;
                                    v1_1.e = v5_0;
                                    v1_1.k = v16;
                                    String v23_4 = v0_3;
                                    v0_2 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v19_6, 0, 0, 0, v23_4, v1_1, 14, 0);
                                    v6_0 = v23_4;
                                    if (v0_2 != v3_0) {
                                        v4_2 = v5_0;
                                        v5_6 = v13_7;
                                        v16 = 1;
                                        v13_7 = (v5_6 + 1);
                                        v5_0 = v4_2;
                                        v4_0 = ((Boolean) v0_2).booleanValue();
                                        v0_3 = v6_0;
                                        v6_1 = v8_1;
                                        v7_0 = v27;
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                }
                            case 50:
                                if (v15_7.equals("2")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                    int v6_27 = v16;
                                    while(true) {
                                        boolean v7_6 = (v13_7 + v6_27);
                                        int v8_10 = v0_3.getMsgContentList();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_10);
                                        if ((v7_6 >= v8_10.size()) || (v6_27 >= 5)) {
                                            break;
                                        }
                                        int v8_13 = v0_3.getMsgContentList();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_13);
                                        boolean v7_8 = ((com.yunke.repository.db.model.MsgContent) v8_13.get(v7_6));
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_8.getAnswerType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v7_8.getAnswerType(), "3"))) {
                                            break;
                                        }
                                        v6_27++;
                                    }
                                    v1_1.a = v9_7;
                                    v1_1.b = v0_3;
                                    v1_1.c = 0;
                                    v1_1.d = v13_7;
                                    v1_1.e = v5_0;
                                    v1_1.f = v4_0;
                                    v1_1.g = v6_27;
                                    v8_0 = 2;
                                    v1_1.k = 2;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                        v14_9 = v0_3;
                                        v15_5 = v9_7;
                                        v9_4 = v5_0;
                                        v5_5 = v4_0;
                                        v4_1 = v6_27;
                                        v1_1.a = v15_5;
                                        v1_1.b = v14_9;
                                        v1_1.d = v13_7;
                                        v1_1.e = v9_4;
                                        v1_1.f = v5_5;
                                        v1_1.g = v4_1;
                                        v1_1.k = 3;
                                        int v21_2 = v1_1;
                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v21_2, 2, 0);
                                        if (v0_2 != v3_0) {
                                            v1_1 = v21_2;
                                            v6_28 = v5_5;
                                            v5_4 = v9_4;
                                            v9_3 = v13_7;
                                            v13_6 = v14_9;
                                            v14_7 = v15_5;
                                            if (!((Boolean) v0_2).booleanValue()) {
                                                v27 = 1000;
                                                v0_3 = v13_6;
                                                v13_7 = (v9_3 + v4_1);
                                                v5_0 = (v5_4 + v4_1);
                                                v4_0 = v6_28;
                                                v6_1 = v8_0;
                                                v9_7 = v14_7;
                                            } else {
                                                v1_1.a = v14_7;
                                                v1_1.b = v13_6;
                                                v1_1.d = v9_3;
                                                v1_1.e = v5_4;
                                                v1_1.f = v4_1;
                                                v1_1.k = 4;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                    v1_1.a = v14_7;
                                                    v1_1.b = v13_6;
                                                    v1_1.d = v9_3;
                                                    v1_1.e = v5_4;
                                                    v1_1.f = v4_1;
                                                    v1_1.k = 5;
                                                    String v23_3 = v1_1;
                                                    int v20_3 = v4_1;
                                                    long v19_5 = v5_4;
                                                    v0_2 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v19_5, v20_3, 0, 0, v23_3, 12, 0);
                                                    if (v0_2 != v3_0) {
                                                        v15_3 = v14_7;
                                                        v4_1 = v20_3;
                                                        v1_1 = v23_3;
                                                        v14_3 = v13_6;
                                                        v13_2 = v9_3;
                                                        v9_1 = v19_5;
                                                        if (v0_2 != null) {
                                                            v0_1 = 0;
                                                        } else {
                                                            v0_1 = v16;
                                                        }
                                                        v1_1.a = v15_3;
                                                        v1_1.b = v14_3;
                                                        v1_1.d = v13_2;
                                                        v1_1.e = v9_1;
                                                        v1_1.f = v0_1;
                                                        v1_1.g = v4_1;
                                                        v1_1.k = 6;
                                                        v5_2 = 1000;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                            v27 = v5_2;
                                                            v5_4 = v9_1;
                                                            v9_3 = v13_2;
                                                            v6_28 = v0_1;
                                                            v0_3 = v14_3;
                                                            v14_7 = v15_3;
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
                                    v8_1 = 2;
                                    v27 = 1000;
                                }
                            case 51:
                                if (v15_7.equals("3")) {
                                } else {
                                }
                                break;
                            case 52:
                                if (v15_7.equals("4")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                    v1_1.a = v9_7;
                                    v1_1.b = v0_3;
                                    v1_1.c = v14_17;
                                    v1_1.d = v13_7;
                                    v1_1.e = v5_0;
                                    v1_1.f = v4_0;
                                    v1_1.k = 7;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                        v15_1 = v9_7;
                                        v9_0 = v13_7;
                                        v13_1 = v14_17;
                                        v14_1 = v0_3;
                                        v1_1.a = v15_1;
                                        v1_1.b = v14_1;
                                        v1_1.c = v13_1;
                                        v1_1.d = v9_0;
                                        v1_1.e = v5_0;
                                        v1_1.f = v4_0;
                                        v1_1.k = 8;
                                        int v22_1 = v1_1;
                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v22_1, 2, 0);
                                        if (v0_2 != v3_0) {
                                            v1_1 = v22_1;
                                            if (!((Boolean) v0_2).booleanValue()) {
                                                v0_3 = v14_1;
                                                v13_7 = (v9_0 + 1);
                                                v9_7 = v15_1;
                                                v6_1 = 2;
                                                v7_0 = 1000;
                                            } else {
                                                v1_1.a = v15_1;
                                                v1_1.b = v14_1;
                                                v1_1.c = v13_1;
                                                v1_1.d = v9_0;
                                                v1_1.e = v5_0;
                                                v1_1.f = v4_0;
                                                v1_1.k = 9;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                    Object v0_33;
                                                    if (!android.text.TextUtils.isEmpty(v13_1.getAnswer())) {
                                                        v0_33 = v13_1.getAnswer();
                                                    } else {
                                                        v0_33 = v13_1.getFile_url();
                                                    }
                                                    Object v0_34;
                                                    if (!android.text.TextUtils.isEmpty(v13_1.getRemark())) {
                                                        v0_34 = v13_1.getRemark();
                                                    } else {
                                                        v0_34 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.e(v0_33);
                                                    }
                                                    Object v30 = v0_34;
                                                    if (v30 == null) {
                                                    } else {
                                                        v1_1.a = v15_1;
                                                        v1_1.b = v14_1;
                                                        v1_1.c = 0;
                                                        v1_1.d = v9_0;
                                                        v1_1.e = v5_0;
                                                        v1_1.k = 10;
                                                        String v35 = v1_1;
                                                        v0_2 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v30, 0, 0, 0, 0, v35, 30, 0);
                                                        if (v0_2 != v3_0) {
                                                            v13_13 = v14_1;
                                                            v14_24 = v15_1;
                                                            v1_1 = v35;
                                                            v4_0 = ((Boolean) v0_2).booleanValue();
                                                            v1_1.a = v14_24;
                                                            v1_1.b = v13_13;
                                                            v1_1.d = v9_0;
                                                            v1_1.e = v5_0;
                                                            v1_1.h = v4_0;
                                                            v1_1.k = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                                v0_3 = v13_13;
                                                                v15_1 = v14_24;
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
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                }
                            case 53:
                                if (v15_7.equals("5")) {
                                } else {
                                }
                                break;
                            case 54:
                                if (v15_7.equals("6")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送语音内容...");
                                    v1_1.a = v9_7;
                                    v1_1.b = v0_3;
                                    v1_1.c = v14_17;
                                    v1_1.d = v13_7;
                                    v1_1.e = v5_0;
                                    v1_1.f = v4_0;
                                    v1_1.k = 12;
                                    if (kotlinx.coroutines.DelayKt.delay(v7_0, v1_1) != v3_0) {
                                        v15_8 = v13_7;
                                        v13_10 = v9_7;
                                        v9_9 = v0_3;
                                        Object v0_12;
                                        if (!android.text.TextUtils.isEmpty(v14_17.getFile_url())) {
                                            v0_12 = v14_17.getFile_url();
                                        } else {
                                            v0_12 = v14_17.getAnswer();
                                        }
                                        long v10_7 = com.yunke.helper.script.Script.a;
                                        String v11_2 = v10_7.n();
                                        long v14_19 = new StringBuilder();
                                        v14_19.append("发送语音内容");
                                        v14_19.append(v0_12);
                                        com.yunke.util.j.c(v11_2, v14_19.toString());
                                        boolean v7_3 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a;
                                        if (v0_12 == null) {
                                            v0_12 = "";
                                        }
                                        Object v0_13 = com.yunke.helper.script.wechat.WechatSendMoneyScript.h(v7_3, v0_12, 0, v6_1, 0);
                                        if ((!android.text.TextUtils.isEmpty(v0_13)) && (v0_13 != null)) {
                                            int v41_1 = v7_3;
                                            int v6_5 = com.yunke.common.utils.m.s(v0_13);
                                            String v11_3 = v10_7.n();
                                            long v14_21 = new StringBuilder();
                                            v14_21.append("---当前语音时长--");
                                            v14_21.append(v6_5);
                                            com.yunke.util.j.c(v11_3, v14_21.toString());
                                            if (v6_5 <= 0) {
                                                com.yunke.util.j.c(v10_7.n(), "语音时长太短");
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音时长太短");
                                                v0_3 = v9_9;
                                                v9_7 = v13_10;
                                                v13_7 = (v15_8 + 1);
                                            } else {
                                                if (v6_5 <= 60000) {
                                                    v1_1.a = v13_10;
                                                    v1_1.b = v9_9;
                                                    v1_1.c = 0;
                                                    v1_1.d = v15_8;
                                                    v1_1.e = v5_0;
                                                    v1_1.f = v4_0;
                                                    v1_1.k = 13;
                                                    if (v41_1.q(v0_13, v6_5, v1_1) != v3_0) {
                                                        v14_22 = v5_0;
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "语音发送完成");
                                                        v5_0 = v14_22;
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    com.yunke.util.j.c(v10_7.n(), "语音时长太长");
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音时长太长，需要60秒内");
                                                }
                                            }
                                        } else {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音内容获取失败");
                                            com.yunke.util.j.c(v10_7.n(), "语音内容获取失败");
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    v27 = v7_0;
                                    v8_1 = v6_1;
                                }
                            default:
                        }
                        v13_7++;
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            case 1:
                v4_2 = v1_1.e;
                v5_6 = v1_1.d;
                int v9_6 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                com.yunke.helper.utils.WindowConsoleLogUtils v13_9 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v27 = 1000;
                v8_1 = 2;
                v6_0 = v9_6;
                v9_7 = v13_9;
                break;
            case 2:
                v16 = 1;
                v4_1 = v1_1.g;
                v5_5 = v1_1.f;
                v9_4 = v1_1.e;
                v13_7 = v1_1.d;
                v14_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_5 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v8_0 = 2;
                break;
            case 3:
                v16 = 1;
                v4_1 = v1_1.g;
                v5_5 = v1_1.f;
                v9_4 = v1_1.e;
                v13_7 = v1_1.d;
                v14_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_5 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v8_0 = 2;
                break;
            case 4:
                v16 = 1;
                v4_1 = v1_1.f;
                v5_4 = v1_1.e;
                v9_3 = v1_1.d;
                v13_6 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_7 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v8_0 = 2;
                break;
            case 5:
                v16 = 1;
                v4_1 = v1_1.f;
                long v5_3 = v1_1.e;
                int v9_2 = v1_1.d;
                com.yunke.helper.utils.WindowConsoleLogUtils v13_4 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                long v14_5 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v8_0 = 2;
                v15_3 = v14_5;
                long v10 = 1500;
                v14_3 = v13_4;
                v13_2 = v9_2;
                v9_1 = v5_3;
                break;
            case 6:
                v16 = 1;
                v4_1 = v1_1.g;
                long v5_1 = v1_1.f;
                v9_1 = v1_1.e;
                v13_2 = v1_1.d;
                v14_3 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_3 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_1 = v5_1;
                v8_0 = 2;
                v5_2 = 1000;
                break;
            case 7:
                v16 = 1;
                v4_0 = v1_1.f;
                v5_0 = v1_1.e;
                v9_0 = v1_1.d;
                v13_1 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v14_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 8:
                v16 = 1;
                v4_0 = v1_1.f;
                v5_0 = v1_1.e;
                v9_0 = v1_1.d;
                v13_1 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v14_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 9:
                v16 = 1;
                v4_0 = v1_1.f;
                v5_0 = v1_1.e;
                v9_0 = v1_1.d;
                v13_1 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v14_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 10:
                v16 = 1;
                String v4_6 = v1_1.e;
                long v5_14 = v1_1.d;
                int v9_13 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                com.yunke.helper.utils.WindowConsoleLogUtils v13_16 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_24 = v13_16;
                v13_13 = v9_13;
                v9_0 = v5_14;
                v5_0 = v4_6;
                break;
            case 11:
                v16 = 1;
                v4_0 = v1_1.h;
                v5_0 = v1_1.e;
                v9_0 = v1_1.d;
                v13_13 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_24 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 12:
                v16 = 1;
                v4_0 = v1_1.f;
                int v9_11 = v1_1.e;
                com.yunke.helper.utils.WindowConsoleLogUtils v13_12 = v1_1.d;
                v14_17 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                String v15_10 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                long v5_12 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_10 = v5_12;
                v5_0 = v9_11;
                v9_9 = v15_10;
                v15_8 = v13_12;
                break;
            case 13:
                v4_0 = v1_1.f;
                v14_22 = v1_1.e;
                v15_8 = v1_1.d;
                v9_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v16 = 1;
                v13_10 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 14:
                v4_0 = v1_1.d;
                v5_8 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v6_3 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v16 = 1;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v0_2);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final Object k(com.yunke.repository.db.table.AggregateChatModel p18, java.util.ArrayList p19, long p20, kotlin.coroutines.Continuation p22)
    {
        String v1_1;
        com.yunke.helper.script.aggregateChat.WechatAggregateChat v2_0;
        if (!(p22 instanceof com.yunke.helper.script.aggregateChat.WechatAggregateChat$e)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.aggregateChat.WechatAggregateChat$e(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$e) p22);
            com.yunke.helper.script.aggregateChat.WechatAggregateChat v2_2 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$e) p22).k;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$e) p22).k = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.aggregateChat.WechatAggregateChat v12_2;
        String v10_6;
        int v7_3;
        com.yunke.repository.db.table.AggregateChatModel v13_14;
        String v10_9;
        com.yunke.repository.db.table.AggregateChatModel v11_18;
        long v8_1;
        int v4_2;
        String v10_13;
        com.yunke.repository.db.table.AggregateChatModel v13_22;
        com.yunke.repository.db.table.AggregateChatModel v11_7;
        com.yunke.repository.db.table.AggregateChatModel v13_7;
        com.yunke.repository.db.table.AggregateChatModel v11_9;
        com.yunke.repository.db.table.AggregateChatModel v13_26;
        String v10_19;
        com.yunke.repository.db.table.AggregateChatModel v0_1;
        com.yunke.helper.script.aggregateChat.WechatAggregateChat v12_0;
        com.yunke.repository.db.table.AggregateChatModel v11_12;
        com.yunke.helper.script.aggregateChat.WechatAggregateChat v14_0;
        com.yunke.helper.script.aggregateChat.WechatAggregateChat v12_1;
        com.yunke.repository.db.table.AggregateChatModel v0_6 = v1_1.i;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.k) {
            case 0:
                com.yunke.repository.db.table.AggregateChatModel v0_27;
                kotlin.ResultKt.throwOnFailure(v0_6);
                if (p18 == null) {
                    v0_27 = 0;
                } else {
                    v0_27 = p18.getMsgContentList();
                }
                if (v0_27 != null) {
                    com.yunke.repository.db.table.AggregateChatModel v0_28;
                    if (p19 == null) {
                        v0_28 = 0;
                    } else {
                        v0_28 = kotlin.collections.CollectionsKt.toMutableList(p19);
                    }
                    int v4_0 = com.yunke.helper.script.Script.a.n();
                    int v7_1 = new StringBuilder();
                    v7_1.append("当前时间间隔: ");
                    v8_1 = p20;
                    v7_1.append(p20);
                    com.yunke.util.j.a(v4_0, v7_1.toString());
                    int v4_1 = p18.getMsgContentList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                    v4_2 = v4_1.size();
                    v7_3 = 0;
                    v12_0 = v0_28;
                    v14_0 = v2_0;
                    v0_1 = p18;
                    if (v7_3 >= v4_2) {
                        int v4_3 = v0_1.getMsgId();
                        v1_1.a = v0_1;
                        v1_1.b = 0;
                        v1_1.c = 0;
                        v1_1.k = 9;
                        if (v14_0.m(v4_3, v1_1) != v3_0) {
                            v12_1 = v0_1;
                            com.yunke.repository.db.table.AggregateChatModel v13_0 = v1_1;
                            String v9 = String.valueOf(v12_1.getId());
                            com.yunke.repository.db.table.AggregateChatModel v11_0 = v12_1.getFriendType();
                            v13_0.a = 0;
                            v13_0.k = 10;
                            if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(1, v9, 1, v11_0, v12_1, v13_0) != v3_0) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                            }
                        } else {
                        }
                    } else {
                        String v10_1 = v0_1.getMsgContentList();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_1);
                        String v10_3 = ((com.yunke.repository.db.model.MsgContent) v10_1.get(v7_3));
                        com.yunke.repository.db.table.AggregateChatModel v11_1 = v10_3.getAnswerType();
                        switch (v11_1.hashCode()) {
                            case 49:
                                if (v11_1.equals("1")) {
                                    String v5_33 = v10_3.getAnswer();
                                    com.yunke.repository.db.table.AggregateChatModel v11_24 = v0_1.getCusWxId();
                                    String v10_22 = v10_3.getAnswerType();
                                    v1_1.a = v14_0;
                                    v1_1.b = v0_1;
                                    v1_1.c = v12_0;
                                    v1_1.f = v8_1;
                                    v1_1.g = v7_3;
                                    v1_1.h = v4_2;
                                    v1_1.k = 1;
                                    if (v14_0.j(v5_33, v11_24, v10_22, v1_1) != v3_0) {
                                        v11_9 = v0_1;
                                        v10_9 = v12_0;
                                        v12_2 = v14_0;
                                        v1_1.a = v12_2;
                                        v1_1.b = v11_9;
                                        v1_1.c = v10_9;
                                        v1_1.f = v8_1;
                                        v1_1.g = v7_3;
                                        v1_1.h = v4_2;
                                        v1_1.k = 2;
                                        if (kotlinx.coroutines.DelayKt.delay(v8_1, v1_1) != v3_0) {
                                            v0_1 = v11_9;
                                            v14_0 = v12_2;
                                            v13_26 = 1;
                                            v12_0 = v10_9;
                                            v7_3 += v13_26;
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                }
                            case 50:
                                if (v11_1.equals("2")) {
                                    String v5_24;
                                    if (!android.text.TextUtils.isEmpty(v10_3.getAnswer())) {
                                        v5_24 = v10_3.getAnswer();
                                    } else {
                                        v5_24 = v10_3.getFile_url();
                                    }
                                    if (v12_0 == null) {
                                        v11_18 = 0;
                                    } else {
                                        com.yunke.repository.db.table.AggregateChatModel v11_19 = v12_0.iterator();
                                        while (v11_19.hasNext()) {
                                            com.yunke.repository.db.table.AggregateChatModel v13_18 = v11_19.next();
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.DownloadModel) v13_18).getUrl(), v5_24)) {
                                            }
                                            v11_18 = ((com.yunke.common.net.entity.DownloadModel) v13_18);
                                        }
                                        v13_18 = 0;
                                    }
                                    String v5_25;
                                    if (v11_18 == null) {
                                        v5_25 = 0;
                                    } else {
                                        v5_25 = v11_18.getCopyFilePath();
                                    }
                                    if ((v5_25 != null) && (v5_25.length() != 0)) {
                                        com.yunke.repository.db.table.AggregateChatModel v13_21 = v0_1.getCusWxId();
                                        String v10_16 = v10_3.getAnswerType();
                                        v1_1.a = v14_0;
                                        v1_1.b = v0_1;
                                        v1_1.c = v12_0;
                                        v1_1.d = v11_18;
                                        v1_1.e = v5_25;
                                        v1_1.f = v8_1;
                                        v1_1.g = v7_3;
                                        v1_1.h = v4_2;
                                        v1_1.k = 3;
                                        if (v14_0.j(v5_25, v13_21, v10_16, v1_1) != v3_0) {
                                            v13_22 = v0_1;
                                            v10_19 = v5_25;
                                            if ((v11_18 != null) && (v12_0 != null)) {
                                                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12_0.remove(v11_18));
                                            }
                                            com.yunke.repository.db.table.AggregateChatModel v0_19 = com.yunke.helper.script.Script.a.n();
                                            String v5_27 = new StringBuilder();
                                            v5_27.append("图片发送完成，已从列表中删除: ");
                                            v5_27.append(v10_19);
                                            com.yunke.util.j.a(v0_19, v5_27.toString());
                                            v11_9 = v13_22;
                                            v10_9 = v12_0;
                                            v12_2 = v14_0;
                                            v1_1.a = v12_2;
                                            v1_1.b = v11_9;
                                            v1_1.c = v10_9;
                                            v1_1.d = 0;
                                            v1_1.e = 0;
                                            v1_1.f = v8_1;
                                            v1_1.g = v7_3;
                                            v1_1.h = v4_2;
                                            v1_1.k = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(v8_1, v1_1) != v3_0) {
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        String v5_30 = com.yunke.helper.script.Script.a.n();
                                        String v10_20 = v10_3.getAnswer();
                                        com.yunke.repository.db.table.AggregateChatModel v11_23 = new StringBuilder();
                                        v11_23.append("未找到对应的图片文件: ");
                                        v11_23.append(v10_20);
                                        com.yunke.util.j.c(v5_30, v11_23.toString());
                                        v11_9 = v0_1;
                                    }
                                } else {
                                }
                            case 51:
                                if (v11_1.equals("3")) {
                                    String v5_13;
                                    if (!android.text.TextUtils.isEmpty(v10_3.getAnswer())) {
                                        v5_13 = v10_3.getAnswer();
                                    } else {
                                        v5_13 = v10_3.getFile_url();
                                    }
                                    if (v12_0 == null) {
                                        v11_12 = 0;
                                    } else {
                                        com.yunke.repository.db.table.AggregateChatModel v11_13 = v12_0.iterator();
                                        while (v11_13.hasNext()) {
                                            com.yunke.repository.db.table.AggregateChatModel v13_10 = v11_13.next();
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.DownloadModel) v13_10).getUrl(), v5_13)) {
                                            }
                                            v11_12 = ((com.yunke.common.net.entity.DownloadModel) v13_10);
                                        }
                                        v13_10 = 0;
                                    }
                                    String v5_14;
                                    if (v11_12 == null) {
                                        v5_14 = 0;
                                    } else {
                                        v5_14 = v11_12.getCopyFilePath();
                                    }
                                    if ((v5_14 != null) && (v5_14.length() != 0)) {
                                        com.yunke.repository.db.table.AggregateChatModel v13_13 = v0_1.getCusWxId();
                                        String v10_11 = v10_3.getAnswerType();
                                        v1_1.a = v14_0;
                                        v1_1.b = v0_1;
                                        v1_1.c = v12_0;
                                        v1_1.d = v11_12;
                                        v1_1.e = v5_14;
                                        v1_1.f = v8_1;
                                        v1_1.g = v7_3;
                                        v1_1.h = v4_2;
                                        v1_1.k = 5;
                                        if (v14_0.j(v5_14, v13_13, v10_11, v1_1) != v3_0) {
                                            v13_14 = v0_1;
                                            v10_13 = v5_14;
                                            if ((v11_12 != null) && (v12_0 != null)) {
                                                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12_0.remove(v11_12));
                                            }
                                            com.yunke.repository.db.table.AggregateChatModel v0_14 = com.yunke.helper.script.Script.a.n();
                                            String v5_16 = new StringBuilder();
                                            v5_16.append("视频发送完成，已从列表中删除: ");
                                            v5_16.append(v10_13);
                                            com.yunke.util.j.a(v0_14, v5_16.toString());
                                            v11_9 = v13_14;
                                            v10_9 = v12_0;
                                            v12_2 = v14_0;
                                            v1_1.a = v12_2;
                                            v1_1.b = v11_9;
                                            v1_1.c = v10_9;
                                            v1_1.d = 0;
                                            v1_1.e = 0;
                                            v1_1.f = v8_1;
                                            v1_1.g = v7_3;
                                            v1_1.h = v4_2;
                                            v1_1.k = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(v8_1, v1_1) != v3_0) {
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        String v5_19 = com.yunke.helper.script.Script.a.n();
                                        String v10_14 = v10_3.getAnswer();
                                        com.yunke.repository.db.table.AggregateChatModel v11_17 = new StringBuilder();
                                        v11_17.append("未找到对应的视频文件: ");
                                        v11_17.append(v10_14);
                                        com.yunke.util.j.c(v5_19, v11_17.toString());
                                        v11_9 = v0_1;
                                    }
                                } else {
                                }
                            case 52:
                                if (v11_1.equals("4")) {
                                    com.yunke.repository.db.table.AggregateChatModel v11_6;
                                    if (!android.text.TextUtils.isEmpty(v10_3.getAnswer())) {
                                        v11_6 = v10_3.getAnswer();
                                    } else {
                                        v11_6 = v10_3.getFile_url();
                                    }
                                    if (v12_0 == null) {
                                        v11_7 = 0;
                                    } else {
                                        com.yunke.repository.db.table.AggregateChatModel v13_4 = v12_0.iterator();
                                        while (v13_4.hasNext()) {
                                            int v15_1 = v13_4.next();
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.DownloadModel) v15_1).getUrl(), v11_6)) {
                                            }
                                            v11_7 = ((com.yunke.common.net.entity.DownloadModel) v15_1);
                                        }
                                        v15_1 = 0;
                                    }
                                    String v5_3;
                                    if (v11_7 == null) {
                                        v5_3 = 0;
                                    } else {
                                        v5_3 = v11_7.getCopyFilePath();
                                    }
                                    if ((v5_3 != null) && (v5_3.length() != 0)) {
                                        com.yunke.repository.db.table.AggregateChatModel v13_6 = v0_1.getCusWxId();
                                        String v10_4 = v10_3.getAnswerType();
                                        v1_1.a = v14_0;
                                        v1_1.b = v0_1;
                                        v1_1.c = v12_0;
                                        v1_1.d = v11_7;
                                        v1_1.e = v5_3;
                                        v1_1.f = v8_1;
                                        v1_1.g = v7_3;
                                        v1_1.h = v4_2;
                                        v1_1.k = 7;
                                        if (v14_0.j(v5_3, v13_6, v10_4, v1_1) != v3_0) {
                                            v13_7 = v0_1;
                                            v10_6 = v5_3;
                                            if ((v11_7 != null) && (v12_0 != null)) {
                                                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12_0.remove(v11_7));
                                            }
                                            com.yunke.repository.db.table.AggregateChatModel v0_9 = com.yunke.helper.script.Script.a.n();
                                            String v5_5 = new StringBuilder();
                                            v5_5.append("文件发送完成，已从列表中删除: ");
                                            v5_5.append(v10_6);
                                            com.yunke.util.j.a(v0_9, v5_5.toString());
                                            v11_9 = v13_7;
                                            v10_9 = v12_0;
                                            v12_2 = v14_0;
                                            v1_1.a = v12_2;
                                            v1_1.b = v11_9;
                                            v1_1.c = v10_9;
                                            v1_1.d = 0;
                                            v1_1.e = 0;
                                            v1_1.f = v8_1;
                                            v1_1.g = v7_3;
                                            v1_1.h = v4_2;
                                            v1_1.k = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(v8_1, v1_1) != v3_0) {
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        String v5_8 = com.yunke.helper.script.Script.a.n();
                                        String v10_7 = v10_3.getAnswer();
                                        com.yunke.repository.db.table.AggregateChatModel v11_11 = new StringBuilder();
                                        v11_11.append("未找到对应的文件: ");
                                        v11_11.append(v10_7);
                                        com.yunke.util.j.c(v5_8, v11_11.toString());
                                        v11_9 = v0_1;
                                    }
                                } else {
                                }
                            case 53:
                                if (v11_1.equals("5")) {
                                } else {
                                }
                                break;
                            default:
                        }
                        String v5_36 = com.yunke.helper.script.Script.a.n();
                        String v10_23 = v10_3.getAnswerType();
                        com.yunke.repository.db.table.AggregateChatModel v11_26 = new StringBuilder();
                        v11_26.append("未知的消息类型: ");
                        v11_26.append(v10_23);
                        com.yunke.util.j.c(v5_36, v11_26.toString());
                        v13_26 = 1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            case 1:
                v4_2 = v1_1.h;
                v7_3 = v1_1.g;
                v8_1 = v1_1.f;
                v10_9 = ((java.util.List) v1_1.c);
                v11_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v12_2 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 2:
            case 4:
            case 6:
            case 8:
                v4_2 = v1_1.h;
                v7_3 = v1_1.g;
                v8_1 = v1_1.f;
                v10_9 = ((java.util.List) v1_1.c);
                v11_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v12_2 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 3:
                v4_2 = v1_1.h;
                v7_3 = v1_1.g;
                v8_1 = v1_1.f;
                v10_19 = ((String) v1_1.e);
                v11_18 = ((com.yunke.common.net.entity.DownloadModel) v1_1.d);
                v12_0 = ((java.util.List) v1_1.c);
                v13_22 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_0 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 5:
                v4_2 = v1_1.h;
                v7_3 = v1_1.g;
                v8_1 = v1_1.f;
                v10_13 = ((String) v1_1.e);
                v11_12 = ((com.yunke.common.net.entity.DownloadModel) v1_1.d);
                v12_0 = ((java.util.List) v1_1.c);
                v13_14 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_0 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 7:
                v4_2 = v1_1.h;
                v7_3 = v1_1.g;
                v8_1 = v1_1.f;
                v10_6 = ((String) v1_1.e);
                v11_7 = ((com.yunke.common.net.entity.DownloadModel) v1_1.d);
                v12_0 = ((java.util.List) v1_1.c);
                v13_7 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_0 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 9:
                int v4_7 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                v12_1 = v4_7;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_6);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object l(com.yunke.repository.db.table.AggregateChatModel p8, com.yunke.repository.db.table.AggregateChatModel p9, java.util.ArrayList p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.aggregateChat.WechatAggregateChat$f v10_2;
        if (!(p11 instanceof com.yunke.helper.script.aggregateChat.WechatAggregateChat$f)) {
            v10_2 = new com.yunke.helper.script.aggregateChat.WechatAggregateChat$f(this, p11);
        } else {
            v10_2 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$f) p11);
            Object v0_2 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$f) p11).f;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatAggregateChat$f) p11).f = (v0_2 - -2147483648);
            }
        }
        Object v11_4;
        com.yunke.helper.script.aggregateChat.WechatAggregateChat$h v1_8;
        com.yunke.helper.script.aggregateChat.WechatAggregateChat v9_1;
        Object v11_1 = v10_2.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v10_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_1);
                if (p9 != null) {
                    Object v11_15 = p9.getWechatType();
                    if (((v11_15 == null) || (v11_15.intValue() != 2)) && (p8.getIndex() == p9.getIndex())) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat---当前不用启动---");
                        v11_4 = p9;
                        v9_1 = this;
                        if (v9_1.f(p8)) {
                            Object v11_5 = kotlinx.coroutines.Dispatchers.getMain();
                            com.yunke.helper.script.aggregateChat.WechatAggregateChat$h v1_2 = new com.yunke.helper.script.aggregateChat.WechatAggregateChat$h(p8, 0);
                            v10_2.a = v9_1;
                            v10_2.b = p8;
                            v10_2.c = 0;
                            v10_2.f = 5;
                            if (kotlinx.coroutines.BuildersKt.withContext(v11_5, v1_2, v10_2) != v0_1) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat--wxid==准备发消息");
                                v10_2.a = 0;
                                v10_2.b = 0;
                                v10_2.f = 6;
                                if (v9_1.i(p8, v10_2) != v0_1) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            v10_2.a = v9_1;
                            v10_2.b = p8;
                            v10_2.c = 0;
                            v10_2.f = 3;
                            v11_1 = v9_1.d(p8, v11_4, v10_2);
                            if (v11_1 != v0_1) {
                                if (!((Boolean) v11_1).booleanValue()) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat--准备发消息。");
                                    v10_2.a = 0;
                                    v10_2.b = 0;
                                    v10_2.f = 4;
                                    if (v9_1.i(p8, v10_2) != v0_1) {
                                    } else {
                                        return v0_1;
                                    }
                                }
                            } else {
                                return v0_1;
                            }
                        }
                    }
                }
                Object v11_21 = com.yunke.helper.script.Script.a.n();
                com.yunke.helper.script.aggregateChat.WechatAggregateChat$h v1_13 = p8.getIndex();
                int v4_1 = new StringBuilder();
                v4_1.append("---WechatAggregateChat---首次使用，去启动---index");
                v4_1.append(v1_13);
                com.yunke.util.j.c(v11_21, v4_1.toString());
                Object v11_22 = kotlinx.coroutines.Dispatchers.getMain();
                com.yunke.helper.script.aggregateChat.WechatAggregateChat$h v1_16 = new com.yunke.helper.script.aggregateChat.WechatAggregateChat$g(p8, 0);
                v10_2.a = this;
                v10_2.b = p8;
                v10_2.c = p9;
                v10_2.f = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v11_22, v1_16, v10_2) != v0_1) {
                    v1_8 = this;
                    if (v1_8.f(p8)) {
                        v11_4 = p9;
                        v9_1 = v1_8;
                    } else {
                        v10_2.a = v1_8;
                        v10_2.b = p8;
                        v10_2.c = p9;
                        v10_2.f = 2;
                        v11_1 = v1_8.c(p8, v10_2);
                        if (v11_1 != v0_1) {
                            if (((Boolean) v11_1).booleanValue()) {
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            return v0_1;
                        }
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p9 = ((com.yunke.repository.db.table.AggregateChatModel) v10_2.c);
                p8 = ((com.yunke.repository.db.table.AggregateChatModel) v10_2.b);
                v1_8 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v10_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 2:
                kotlin.Unit v8_12 = ((com.yunke.repository.db.table.AggregateChatModel) v10_2.c);
                com.yunke.helper.script.aggregateChat.WechatAggregateChat v9_6 = ((com.yunke.repository.db.table.AggregateChatModel) v10_2.b);
                v1_8 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v10_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                p9 = v8_12;
                p8 = v9_6;
                break;
            case 3:
                p8 = ((com.yunke.repository.db.table.AggregateChatModel) v10_2.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v10_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 5:
                p8 = ((com.yunke.repository.db.table.AggregateChatModel) v10_2.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatAggregateChat) v10_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v11_1);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object m(String p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.script.aggregateChat.WechatAggregateChat$updateMsgId$2 v3_1 = new StringBuilder();
        v3_1.append("---updateMsgId---");
        v3_1.append(p2);
        com.yunke.util.j.d(v3_1.toString());
        com.yunke.common.net.d.A().e(new com.yunke.repository.model.MsgIdModel(p2)).enqueue(new com.yunke.helper.script.aggregateChat.WechatAggregateChat$updateMsgId$2());
        return kotlin.Unit.INSTANCE;
    }
}
