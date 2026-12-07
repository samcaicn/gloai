package com.yunke.helper.script.aggregateChat;
public final class WechatVideoAggregateChat {
    public static final com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat a;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b;
    public static final int c;

    static WechatVideoAggregateChat()
    {
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat.a = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat();
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat.c = 8;
        return;
    }

    private WechatVideoAggregateChat()
    {
        return;
    }

    private final Object B(com.yunke.repository.db.table.AggregateChatModel p11, kotlin.coroutines.Continuation p12)
    {
        android.app.Application v0_4;
        if (!(p12 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$m)) {
            v0_4 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$m(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$m) p12);
            Class v1_6 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$m) p12).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$m) p12).d = (v1_6 - -2147483648);
            }
        }
        android.content.Intent v12_1 = v0_4.b;
        Class v1_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_1 = v0_4.d;
        if (v2_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v0_4.a = p11;
            v0_4.d = 1;
            v12_1 = this.o(v0_4);
            if (v12_1 == v1_5) {
                return v1_5;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p11 = ((com.yunke.repository.db.table.AggregateChatModel) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            }
        }
        if (((Boolean) v12_1).booleanValue()) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "需要发送接口");
            if (!android.text.TextUtils.isEmpty(p11.getMsgId())) {
                android.app.Application v0_7 = new com.yunke.repository.model.WechatVideoMessageAnalysisModel(0, 0, 0, 0, 0, 31, 0);
                v0_7.setType(kotlin.coroutines.jvm.internal.Boxing.boxInt(13));
                v0_7.setSubType("message_reply_wechat_video");
                v0_7.setMsgId(p11.getMsgId());
                Class v1_9 = new com.yunke.repository.model.ChatMessageModel(0, 0, 0, 0, 0, 0, 63, 0);
                v1_9.setThirdUserId(p11.getUserWxId());
                v1_9.setThirdUserNickName(p11.getUserWxName());
                v1_9.setThirdFriendId(p11.getCusWxId());
                v1_9.setThirdFriendNickName(p11.getCusNickName());
                int v2_5 = new com.yunke.repository.model.ChatMessageItemModel(0, 0, 0, 7, 0);
                v2_5.setContent("你今天发送私信过于频繁，可能过度打扰其他用户，请明天再试。");
                v1_9.setMsgs(kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.listOf(v2_5)));
                v0_7.setChats(kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.listOf(v1_9)));
                android.content.Intent v12_17 = new android.content.Intent();
                v12_17.putExtra("type", 79);
                v12_17.putExtra("body", com.yunke.util.GsonUtils.a.d(v0_7));
                v12_17.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
                com.yunke.helper.UiApp.mContext.startService(v12_17);
            } else {
                return kotlin.Unit.INSTANCE;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object C(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$n v0_2;
        if (!(p7 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$n)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$n(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$n) p7);
            Object v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$n) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$n) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object E(com.yunke.repository.db.table.AggregateChatModel p20, kotlin.coroutines.Continuation p21)
    {
        int v2_0;
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$q)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$q(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$q) p21);
            int v2_37 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$q) p21).e;
            if ((v2_37 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$q) p21).e = (v2_37 - -2147483648);
                v2_0 = this;
            }
        }
        int v2_12;
        String v12_0;
        StringBuilder v4_8;
        Object v0_25;
        int v16_0;
        int v16_1;
        StringBuilder v4_2;
        int v9_1;
        Object v0_1 = v1_1.c;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7_6 = 0;
        String v8_2 = 1;
        switch (v1_1.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查询中");
                v0_25 = p20;
                v4_8 = v2_0;
                v1_1.a = v4_8;
                v1_1.b = v0_25;
                v1_1.e = v8_2;
                int v9_9 = v4_8.p(v1_1);
                if (v9_9 != v3_0) {
                    v4_2 = v0_25;
                    v0_1 = v9_9;
                    v9_1 = v4_8;
                    v12_0 = v1_1;
                    Object v0_32 = ((com.yunke.rpa.uni.UiObject) v0_1);
                    if (v0_32 != null) {
                        String v1_9 = v0_32.p();
                        int v10_1 = v7_6;
                        while (v10_1 < v1_9) {
                            int v2_11;
                            int v11_5 = v0_32.o(v10_1);
                            if (v11_5 != 0) {
                                if (v11_5.isVisibleToUser()) {
                                    int v14_4 = com.yunke.rpa.api.By.a;
                                    StringBuilder v15_2 = v11_5.I(v14_4.q("android.widget.TextView").w0(v8_2));
                                    if ((v15_2 != null) && (!v15_2.isEmpty())) {
                                        String v6_2 = new kotlin.jvm.internal.Ref$IntRef();
                                        int v13_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        v13_1.element = "";
                                        int v5_3 = v11_5.N(v14_4.X("com.tencent.mm:id/civ").w0(v8_2));
                                        if (v5_3 != 0) {
                                            v13_1.element = v5_3.Q0();
                                        }
                                        int v5_8 = v11_5.N(v14_4.X("com.tencent.mm:id/o_4").w0(v8_2));
                                        if (v5_8 != 0) {
                                            int v5_11;
                                            int v5_10 = kotlin.text.StringsKt.toIntOrNull(v5_8.Q0());
                                            if (v5_10 == 0) {
                                                v5_11 = 0;
                                            } else {
                                                v5_11 = v5_10.intValue();
                                            }
                                            v6_2.element = v5_11;
                                        }
                                        int v20_1;
                                        int v5_12 = com.yunke.helper.script.Script.a;
                                        int v14_0 = v5_12.n();
                                        String v8_0 = v13_1.element;
                                        int v2_2 = v6_2.element;
                                        com.yunke.helper.script.Script v17 = v5_12;
                                        int v5_14 = new StringBuilder();
                                        v5_14.append("id===-----");
                                        v5_14.append(v8_0);
                                        v5_14.append("=====");
                                        v5_14.append(v2_2);
                                        com.yunke.util.j.a(v14_0, v5_14.toString());
                                        if (!android.text.TextUtils.isEmpty(((CharSequence) v13_1.element))) {
                                            v20_1 = v11_5;
                                        } else {
                                            int v7_9;
                                            if (v15_2.size() < 4) {
                                                if (v15_2.size() < 2) {
                                                    if (v15_2.size() != 1) {
                                                        if (v10_1 != (v1_9 - 1)) {
                                                            v2_11 = 0;
                                                            v16_0 = 1;
                                                            v10_1++;
                                                            v7_6 = v2_11;
                                                            v8_2 = v16_0;
                                                        } else {
                                                            v12_0.a = v9_1;
                                                            v12_0.b = v4_2;
                                                            v12_0.e = 5;
                                                            v0_1 = v9_1.x(v0_32, v12_0);
                                                            if (v0_1 != v3_0) {
                                                                v1_1 = v12_0;
                                                                if (((Boolean) v0_1).booleanValue()) {
                                                                    v12_0 = v1_1;
                                                                    v2_12 = 0;
                                                                    v16_0 = 1;
                                                                    v12_0.a = v9_1;
                                                                    v12_0.b = v4_2;
                                                                    v12_0.e = 9;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v12_0) != v3_0) {
                                                                        v7_6 = v2_12;
                                                                        v0_25 = v4_2;
                                                                        v4_8 = v9_1;
                                                                        v1_1 = v12_0;
                                                                        v8_2 = v16_0;
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        v13_1.element = ((com.yunke.rpa.uni.UiObject) v15_2.get(0)).Q0();
                                                        v7_9 = "";
                                                    }
                                                } else {
                                                    v13_1.element = ((com.yunke.rpa.uni.UiObject) v15_2.get(0)).Q0();
                                                    v7_9 = ((com.yunke.rpa.uni.UiObject) v15_2.get(1)).Q0();
                                                }
                                            } else {
                                                int v2_19;
                                                int v2_18 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v15_2.get(0)).Q0());
                                                if (v2_18 == 0) {
                                                    v2_19 = 0;
                                                } else {
                                                    v2_19 = v2_18.intValue();
                                                }
                                                v6_2.element = v2_19;
                                                v13_1.element = ((com.yunke.rpa.uni.UiObject) v15_2.get(1)).Q0();
                                                v7_9 = ((com.yunke.rpa.uni.UiObject) v15_2.get(2)).Q0();
                                            }
                                            int v2_25 = v17.n();
                                            String v8_6 = v6_2.element;
                                            int v14_1 = v13_1.element;
                                            StringBuilder v15_4 = new StringBuilder();
                                            v20_1 = v11_5;
                                            v15_4.append("进入消息列表---index---");
                                            v15_4.append(v10_1);
                                            v15_4.append("---");
                                            v15_4.append(v1_9);
                                            v15_4.append("--");
                                            v15_4.append(v8_6);
                                            v15_4.append("-");
                                            v15_4.append(v14_1);
                                            v15_4.append("---");
                                            v15_4.append(v7_9);
                                            v15_4.append("--");
                                            com.yunke.util.j.a(v2_25, v15_4.toString());
                                        }
                                        if ((!android.text.TextUtils.isEmpty(((CharSequence) v13_1.element))) && (android.text.TextUtils.equals(((CharSequence) v13_1.element), v4_2.getCusNickName()))) {
                                            Object v0_5 = v17.n();
                                            String v1_3 = v6_2.element;
                                            int v2_32 = v13_1.element;
                                            StringBuilder v4_4 = new StringBuilder();
                                            v4_4.append("进入消息列表---==--");
                                            v4_4.append(v10_1);
                                            v4_4.append("--");
                                            v4_4.append(v1_3);
                                            v4_4.append("--");
                                            v4_4.append(v2_32);
                                            com.yunke.util.j.a(v0_5, v4_4.toString());
                                            v12_0.a = 0;
                                            v12_0.b = 0;
                                            v12_0.e = 7;
                                            if (com.yunke.rpa.uni.UiObject.w(v20_1, 0, 0, v12_0, 3, 0) != v3_0) {
                                                v1_1 = v12_0;
                                                v1_1.e = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                    v16_1 = 1;
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            v16_0 = 1;
                                            int v2_33 = (v1_9 - 1);
                                            if ((v10_1 == v2_33) || (v10_1 >= v2_33)) {
                                                v12_0.a = v9_1;
                                                v12_0.b = v4_2;
                                                v12_0.e = 6;
                                                v0_1 = v9_1.x(v0_32, v12_0);
                                                if (v0_1 != v3_0) {
                                                    v1_1 = v12_0;
                                                    if (((Boolean) v0_1).booleanValue()) {
                                                        v12_0 = v1_1;
                                                        v2_12 = 0;
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                    } else {
                                        v16_0 = v8_2;
                                        if (v10_1 == (v1_9 - 1)) {
                                            v12_0.a = v9_1;
                                            v12_0.b = v4_2;
                                            v12_0.e = 4;
                                            v0_1 = v9_1.x(v0_32, v12_0);
                                            if (v0_1 != v3_0) {
                                                v1_1 = v12_0;
                                                if (((Boolean) v0_1).booleanValue()) {
                                                    v2_12 = 0;
                                                    v12_0 = v1_1;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        }
                                    }
                                    v2_11 = 0;
                                } else {
                                    if (v10_1 != (v1_9 - 1)) {
                                        v2_11 = v7_6;
                                        v16_0 = v8_2;
                                    } else {
                                        v12_0.a = v9_1;
                                        v12_0.b = v4_2;
                                        v12_0.e = 3;
                                        v0_1 = v9_1.x(v0_32, v12_0);
                                        if (v0_1 != v3_0) {
                                            v1_1 = v12_0;
                                            if (((Boolean) v0_1).booleanValue()) {
                                                v12_0 = v1_1;
                                                break;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_6);
                                            }
                                        } else {
                                        }
                                    }
                                }
                            } else {
                                if (v10_1 != (v1_9 - 1)) {
                                } else {
                                    v12_0.a = v9_1;
                                    v12_0.b = v4_2;
                                    v12_0.e = 2;
                                    v0_1 = v9_1.x(v0_32, v12_0);
                                    if (v0_1 != v3_0) {
                                        v1_1 = v12_0;
                                        if (((Boolean) v0_1).booleanValue()) {
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_6);
                                        }
                                    } else {
                                    }
                                }
                            }
                        }
                        v2_12 = v7_6;
                        v16_0 = v8_2;
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_6);
                    }
                } else {
                }
            case 1:
                v4_2 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_2 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_2 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_2 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16_0 = 1;
                break;
            case 5:
                v4_2 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v4_2 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16_0 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
            case 9:
                v4_2 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v9_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v12_0 = v1_1;
                v2_12 = 0;
                v16_0 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    private final Object F(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$r)) {
            v0_4 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$r(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$r) p15);
            com.yunke.rpa.uni.UiObject v1_9 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$r) p15).c;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$r) p15).c = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$r v4 = v0_4;
        Object v15_20;
        Object v15_29;
        Object v15_5 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v10 = 0;
        switch (v4.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_5);
                Object v15_19 = com.yunke.rpa.api.By.a.q("TextView").n0("发现").w0(1);
                v4.c = 1;
                v15_5 = v15_19.l0(1000, v4);
                if (v15_5 != v0_2) {
                    com.yunke.rpa.uni.UiObject v1_11 = ((com.yunke.rpa.uni.UiObject) v15_5);
                    if (v1_11 == null) {
                        v15_20 = 0;
                        if (v15_20 != null) {
                            v4.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                Object v15_28 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("视频号").w0(1);
                                v4.c = 4;
                                v15_5 = v15_28.l0(1000, v4);
                                if (v15_5 != v0_2) {
                                    com.yunke.rpa.uni.UiObject v1_16 = ((com.yunke.rpa.uni.UiObject) v15_5);
                                    if (v1_16 == null) {
                                        v15_29 = 0;
                                        if (v15_29 != null) {
                                            v4.c = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                                Object v15_4 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("个人中心").w0(1);
                                                v4.c = 7;
                                                v15_5 = v15_4.l0(1000, v4);
                                                if (v15_5 != v0_2) {
                                                    com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.rpa.uni.UiObject) v15_5);
                                                    if (v1_5 == null) {
                                                        if (v10 != null) {
                                                            v4.c = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            } else {
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        v4.c = 8;
                                                        if (com.yunke.rpa.uni.UiObject.w(v1_5, 0, 0, v4, 3, 0) != v0_2) {
                                                            v10 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        v4.c = 5;
                                        if (com.yunke.rpa.uni.UiObject.w(v1_16, 0, 0, v4, 3, 0) != v0_2) {
                                            v15_29 = kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 3, 0) != v0_2) {
                            v15_20 = kotlin.Unit.INSTANCE;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_5);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public static final synthetic Object a(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, com.yunke.repository.db.table.AggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.r(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t(p1);
    }

    public static final synthetic Object e(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u(p1, p2);
    }

    public static final synthetic Object f(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, com.yunke.repository.db.table.AggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.w(p1, p2);
    }

    public static final synthetic Object g(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x(p1, p2);
    }

    public static final synthetic Object h(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y(p1);
    }

    public static final synthetic Object i(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, com.yunke.repository.db.table.AggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.B(p1, p2);
    }

    public static final synthetic Object j(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.C(p1, p3);
    }

    public static final synthetic Object k(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, com.yunke.repository.db.table.AggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.E(p1, p2);
    }

    public static final synthetic Object l(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat p0, kotlin.coroutines.Continuation p1)
    {
        return p0.F(p1);
    }

    private final Object p(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$d)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$d(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$d) p7);
            int v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$d) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$d) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(3000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            com.yunke.rpa.uni.UiObject v7_10;
            int v1_4 = v7_8.size();
            if (v1_4 == 1) {
                v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
            } else {
                if (v1_4 == 2) {
                    v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(1));
                } else {
                    v7_10 = 0;
                }
            }
            if (v7_10 != null) {
                return v7_10;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object r(com.yunke.repository.db.table.AggregateChatModel p8, kotlin.coroutines.Continuation p9)
    {
        String v0_5;
        if (!(p9 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$f)) {
            v0_5 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$f(this, p9);
        } else {
            v0_5 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$f) p9);
            int v1_5 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$f) p9).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$f) p9).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew v9_3 = v0_5.b;
        int v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_5.d;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v9_3);
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew v9_6 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/bp0").w0(1);
            v0_5.a = p8;
            v0_5.d = 1;
            v9_3 = v9_6.l0(1000, v0_5);
            if (v9_3 == v1_4) {
                return v1_4;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p8 = ((com.yunke.repository.db.table.AggregateChatModel) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v9_3);
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew v9_8 = ((com.yunke.rpa.uni.UiObject) v9_3);
        if (v9_8 == null) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew v9_12 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(int v3_0), 0, 1, 0);
            if ((v9_12 != null) && (!v9_12.isEmpty())) {
                int v1_12 = ((com.yunke.rpa.uni.UiObject) v9_12.get((v9_12.size() - 1)));
                String v2_5 = com.yunke.helper.script.Script.a.n();
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew v9_13 = v9_12.size();
                com.yunke.rpa.uni.UiObject v4_2 = new StringBuilder();
                v4_2.append("详情页聊天列表=");
                v4_2.append(v9_13);
                v4_2.append("==");
                com.yunke.util.j.a(v2_5, v4_2.toString());
                v9_8 = v1_12;
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        }
        if (v9_8 != null) {
            int v1_13 = v9_8.p();
            String v2_7 = Math.max((v1_13 - 2), 0);
            int v1_3 = (v1_13 - 1);
            if (v2_7 <= v1_3) {
                while(true) {
                    com.yunke.rpa.uni.UiObject v4_3 = v9_8.o(v1_3);
                    if ((v4_3 != null) && (v4_3.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("对方未回复前，不能再发送消息给对方")) != null)) {
                        break;
                    }
                    if (v1_3 != v2_7) {
                        v1_3--;
                    }
                }
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew v9_1 = com.yunke.helper.script.Script.a.n();
                String v0_2 = com.yunke.util.GsonUtils.a.d(p8);
                int v1_2 = new StringBuilder();
                v1_2.append("对方回复前，仅可发1条消息,忽略当前私信内容==");
                v1_2.append(v0_2);
                com.yunke.util.j.a(v9_1, v1_2.toString());
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.g(p8);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object s(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$g)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$g(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$g) p11);
            Object v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$g) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$g) p11).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        Boolean v11_2;
        int v2_2;
        Boolean v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v11_2 = 0;
            v0_2.a = v11_2;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                v2_1 = v11_2;
                Boolean v11_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("打招呼消息").w0(1);
                v0_2.a = v2_1;
                v0_2.d = 2;
                v11_1 = v11_8.l0(1000, v0_2);
                if (v11_1 != v1_1) {
                    if (((com.yunke.rpa.uni.UiObject) v11_1) == null) {
                        v2_2 = (v2_1 + 1);
                        com.yunke.rpa.api.By.a.f();
                        v0_2.a = v2_2;
                        v0_2.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_2 = v0_2.a;
                        kotlin.ResultKt.throwOnFailure(v11_1);
                        v11_2 = v2_2;
                        if (v11_2 < 10) {
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object t(kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$i)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$i(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$i) p12);
            Object v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$i) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$i) p12).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        Boolean v12_2;
        int v2_2;
        Boolean v12_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v12_2 = 0;
            v0_2.a = v12_2;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                v2_1 = v12_2;
                Boolean v12_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("视频号私信").w0(1);
                v0_2.a = v2_1;
                v0_2.d = 2;
                v12_1 = v12_8.l0(1000, v0_2);
                if (v12_1 != v1_1) {
                    if (((com.yunke.rpa.uni.UiObject) v12_1) == null) {
                        v2_2 = (v2_1 + 1);
                        com.yunke.rpa.api.By.a.f();
                        v0_2.a = v2_2;
                        v0_2.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_2 = v0_2.a;
                        kotlin.ResultKt.throwOnFailure(v12_1);
                        v12_2 = v2_2;
                        int v2_4 = com.yunke.helper.script.Script.a.n();
                        String v9_1 = new StringBuilder();
                        v9_1.append("返回次数");
                        v9_1.append(v12_2);
                        com.yunke.util.j.a(v2_4, v9_1.toString());
                        if (v12_2 < 10) {
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object u(boolean p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$h v0_2;
        if (!(p13 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$h)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$h(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$h) p13);
            Object v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$h) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$h) p13).e = (v1_2 - -2147483648);
            }
        }
        Boolean v12_4;
        int v2_1;
        Boolean v12_1;
        Object v13_2;
        Object v13_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v13_2 = 0;
            v0_2.a = p12;
            v0_2.b = v13_2;
            v0_2.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                v2_1 = p12;
                v12_1 = v13_2;
                String v9_4;
                com.yunke.rpa.uni.BySelector vtmp3 = com.yunke.rpa.api.By.a.q("android.widget.TextView");
                if (v2_1 == 0) {
                    v9_4 = "视频号私信";
                } else {
                    v9_4 = "私信";
                }
                Object v13_7 = vtmp3.n0(v9_4).w0(1);
                v0_2.a = v2_1;
                v0_2.b = v12_1;
                v0_2.e = 2;
                v13_1 = v13_7.l0(1000, v0_2);
                if (v13_1 != v1_1) {
                    if (((com.yunke.rpa.uni.UiObject) v13_1) == null) {
                        v12_4 = (v12_1 + 1);
                        com.yunke.rpa.api.By.a.f();
                        v0_2.a = v2_1;
                        v0_2.b = v12_4;
                        v0_2.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v12_1 = v0_2.b;
                v2_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 == 2) {
                    v12_1 = v0_2.b;
                    v2_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v12_4 = v0_2.b;
                        v2_1 = v0_2.a;
                        kotlin.ResultKt.throwOnFailure(v13_1);
                        v13_2 = v12_4;
                        p12 = v2_1;
                        int v2_3 = com.yunke.helper.script.Script.a.n();
                        String v9_1 = new StringBuilder();
                        v9_1.append("返回次数");
                        v9_1.append(v13_2);
                        com.yunke.util.j.a(v2_3, v9_1.toString());
                        if (v13_2 < 10) {
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object w(com.yunke.repository.db.table.AggregateChatModel p23, kotlin.coroutines.Continuation p24)
    {
        int v2_0;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v1_1;
        if (!(p24 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$j)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$j(this, p24);
        } else {
            v1_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$j) p24);
            int v2_38 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$j) p24).h;
            if ((v2_38 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$j) p24).h = (v2_38 - -2147483648);
                v2_0 = this;
            }
        }
        StringBuilder v4_1;
        StringBuilder v4_10;
        Object v0_5;
        int v11_1;
        int v18_0;
        int v11_6;
        int v12_5;
        int v18_1;
        int v2_20;
        int v16_4;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v10_1;
        int v16_0;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v1_2;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v13_0;
        Object v0_3;
        int v11_4;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v10_2;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v13_1;
        Object v0_4 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v7_2 = 0;
        Object v8_1 = 0;
        String v9_2 = 1;
        switch (v1_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查询中");
                v0_3 = p23;
                v10_1 = v2_0;
                v1_1.a = v10_1;
                v1_1.b = v0_3;
                v1_1.h = v9_2;
                StringBuilder v4_3 = v10_1.p(v1_1);
                if (v4_3 != v3_0) {
                    v4_1 = v0_3;
                    v0_4 = v4_3;
                    v0_5 = ((com.yunke.rpa.uni.UiObject) v0_4);
                    if (v0_5 != null) {
                        v13_0 = v1_1;
                        v1_2 = v10_1;
                        v10_2 = v0_5.p();
                        v11_1 = v8_1;
                        if (v11_1 >= v10_2) {
                            v16_0 = v8_1;
                            v18_0 = v9_2;
                            v10_1 = v1_2;
                            v13_0.a = v10_1;
                            v13_0.b = v4_1;
                            v2_20 = 0;
                            v13_0.c = 0;
                            v13_0.h = 14;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v13_0) != v3_0) {
                                v1_1 = v13_0;
                                v0_3 = v4_1;
                                v7_2 = v2_20;
                                v8_1 = v16_0;
                                v9_2 = v18_0;
                            } else {
                            }
                        } else {
                            Object v8_2;
                            int v2_13;
                            int v12_0 = v0_5.o(v11_1);
                            if (v12_0 != 0) {
                                if (v12_0.isVisibleToUser()) {
                                    int v15_1 = com.yunke.rpa.api.By.a;
                                    String v5_3 = v12_0.I(v15_1.q("android.widget.TextView").w0(v9_2));
                                    if ((v5_3 != null) && (!v5_3.isEmpty())) {
                                        String v7_1 = new kotlin.jvm.internal.Ref$IntRef();
                                        int v14_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        Object v8_0 = "";
                                        v14_2.element = "";
                                        int v6_3 = v12_0.N(v15_1.X("com.tencent.mm:id/civ").w0(v9_2));
                                        if (v6_3 != 0) {
                                            v14_2.element = v6_3.Q0();
                                        }
                                        int v6_8 = v12_0.N(v15_1.X("com.tencent.mm:id/o_4").w0(v9_2));
                                        if (v6_8 != 0) {
                                            int v6_11;
                                            int v6_10 = kotlin.text.StringsKt.toIntOrNull(v6_8.Q0());
                                            if (v6_10 == 0) {
                                                v6_11 = 0;
                                            } else {
                                                v6_11 = v6_10.intValue();
                                            }
                                            v7_1.element = v6_11;
                                        }
                                        int v17;
                                        int v2_8;
                                        int v6_12 = com.yunke.helper.script.Script.a;
                                        int v15_2 = v6_12.n();
                                        String v9_0 = v14_2.element;
                                        int v2_2 = v7_1.element;
                                        com.yunke.helper.script.Script v19 = v6_12;
                                        int v6_14 = new StringBuilder();
                                        int v20 = v12_0;
                                        v6_14.append("id===-----");
                                        v6_14.append(v9_0);
                                        v6_14.append("=====");
                                        v6_14.append(v2_2);
                                        com.yunke.util.j.a(v15_2, v6_14.toString());
                                        if (!android.text.TextUtils.isEmpty(((CharSequence) v14_2.element))) {
                                            v17 = v7_1;
                                            int v2_7 = v14_2.element;
                                            String v5_5 = new StringBuilder();
                                            v5_5.append(v2_7);
                                            v5_5.append("");
                                            v2_8 = v5_5.toString();
                                        } else {
                                            if (v5_3.size() < 4) {
                                                if (v5_3.size() < 2) {
                                                    if (v5_3.size() != 1) {
                                                        if (v11_1 != (v10_2 - 1)) {
                                                            v2_13 = v10_2;
                                                            v8_2 = v11_1;
                                                            v16_4 = 0;
                                                            v10_2 = v2_13;
                                                            v11_6 = v8_2;
                                                            v11_1 = (v11_6 + 1);
                                                            v8_1 = v16_4;
                                                            v9_2 = 1;
                                                            v7_2 = 0;
                                                        } else {
                                                            v13_0.a = v1_2;
                                                            v13_0.b = v4_1;
                                                            v13_0.c = 0;
                                                            v13_0.h = 5;
                                                            v0_4 = v1_2.x(v0_5, v13_0);
                                                            if (v0_4 != v3_0) {
                                                                v10_1 = v1_2;
                                                                v1_1 = v13_0;
                                                                if (((Boolean) v0_4).booleanValue()) {
                                                                    v13_0 = v1_1;
                                                                    v16_0 = 0;
                                                                    v18_0 = 1;
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        v2_8 = ((com.yunke.rpa.uni.UiObject) v5_3.get(0)).Q0();
                                                        v14_2.element = v2_8;
                                                    }
                                                } else {
                                                    v14_2.element = ((com.yunke.rpa.uni.UiObject) v5_3.get(0)).Q0();
                                                    v8_0 = ((com.yunke.rpa.uni.UiObject) v5_3.get(1)).Q0();
                                                    String v5_10 = v14_2.element;
                                                    String v9_7 = new StringBuilder();
                                                    v9_7.append(v5_10);
                                                    v9_7.append(v8_0);
                                                    v2_8 = v9_7.toString();
                                                }
                                            } else {
                                                int v2_24;
                                                int v2_23 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v5_3.get(0)).Q0());
                                                if (v2_23 == 0) {
                                                    v2_24 = 0;
                                                } else {
                                                    v2_24 = v2_23.intValue();
                                                }
                                                v7_1.element = v2_24;
                                                v14_2.element = ((com.yunke.rpa.uni.UiObject) v5_3.get(1)).Q0();
                                                v8_0 = ((com.yunke.rpa.uni.UiObject) v5_3.get(2)).Q0();
                                                int v2_29 = ((com.yunke.rpa.uni.UiObject) v5_3.get(0)).Q0();
                                                String v5_14 = v14_2.element;
                                                String v9_9 = new StringBuilder();
                                                v9_9.append(v2_29);
                                                v9_9.append(v5_14);
                                                v9_9.append(v8_0);
                                                v2_8 = v9_9.toString();
                                            }
                                            String v5_15 = v19.n();
                                            String v9_10 = v7_1.element;
                                            int v12_2 = v14_2.element;
                                            int v15_4 = new StringBuilder();
                                            v17 = v7_1;
                                            v15_4.append("进入消息列表---index---");
                                            v15_4.append(v11_1);
                                            v15_4.append("---");
                                            v15_4.append(v10_2);
                                            v15_4.append("--");
                                            v15_4.append(v9_10);
                                            v15_4.append("-");
                                            v15_4.append(v12_2);
                                            v15_4.append("---");
                                            v15_4.append(v8_0);
                                            v15_4.append("--");
                                            v15_4.append(v2_8);
                                            com.yunke.util.j.a(v5_15, v15_4.toString());
                                        }
                                        if (!kotlin.text.StringsKt.contains$default(v2_8, "打招呼消息", 0, 2, 0)) {
                                            v2_13 = v10_2;
                                            v8_2 = v11_1;
                                            com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v10_4 = v20;
                                            if ((!android.text.TextUtils.isEmpty(((CharSequence) v14_2.element))) && (android.text.TextUtils.equals(((CharSequence) v14_2.element), v4_1.getCusNickName()))) {
                                                Object v0_9 = v19.n();
                                                com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v1_5 = v17.element;
                                                int v2_31 = v14_2.element;
                                                StringBuilder v4_8 = new StringBuilder();
                                                v4_8.append("进入消息列表---==--");
                                                v4_8.append(v8_2);
                                                v4_8.append("--");
                                                v4_8.append(v1_5);
                                                v4_8.append("--");
                                                v4_8.append(v2_31);
                                                com.yunke.util.j.a(v0_9, v4_8.toString());
                                                v13_0.a = 0;
                                                v13_0.b = 0;
                                                v13_0.c = 0;
                                                v13_0.h = 12;
                                                if (com.yunke.rpa.uni.UiObject.w(v10_4, 0, 0, v13_0, 3, 0) != v3_0) {
                                                    v1_1 = v13_0;
                                                    v1_1.h = 13;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                        v18_1 = 1;
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v10_6 = (v2_13 - 1);
                                                if ((v8_2 == v10_6) || (v8_2 >= v10_6)) {
                                                    v13_0.a = v1_2;
                                                    v13_0.b = v4_1;
                                                    v13_0.c = 0;
                                                    v13_0.h = 11;
                                                    v0_4 = v1_2.x(v0_5, v13_0);
                                                    if (v0_4 != v3_0) {
                                                        v10_1 = v1_2;
                                                        v1_1 = v13_0;
                                                        if (((Boolean) v0_4).booleanValue()) {
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                    }
                                                }
                                            }
                                        } else {
                                            v13_0.a = v1_2;
                                            v13_0.b = v4_1;
                                            v13_0.c = v0_5;
                                            v13_0.d = v10_2;
                                            v13_0.e = v11_1;
                                            v13_0.h = 6;
                                            if (com.yunke.rpa.uni.UiObject.w(v20, 0, 0, v13_0, 3, 0) != v3_0) {
                                                v13_1 = v1_2;
                                                v1_1 = v13_0;
                                                v11_4 = v0_5;
                                                v12_5 = v4_1;
                                                v4_10 = v11_1;
                                                v1_1.a = v13_1;
                                                v1_1.b = v12_5;
                                                v1_1.c = v11_4;
                                                v1_1.d = v10_2;
                                                v1_1.e = v4_10;
                                                v1_1.h = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                    v1_1.a = v13_1;
                                                    v1_1.b = v12_5;
                                                    v1_1.c = v11_4;
                                                    v1_1.d = v10_2;
                                                    v1_1.e = v4_10;
                                                    v1_1.h = 8;
                                                    v0_4 = v13_1.E(v12_5, v1_1);
                                                    if (v0_4 != v3_0) {
                                                        if (!((Boolean) v0_4).booleanValue()) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "从打招呼列表返回");
                                                            v1_1.a = v13_1;
                                                            v1_1.b = v12_5;
                                                            v1_1.c = v11_4;
                                                            v1_1.d = v10_2;
                                                            v1_1.e = v4_10;
                                                            v1_1.h = 9;
                                                            if (v13_1.t(v1_1) != v3_0) {
                                                                if (v4_10 != (v10_2 - 1)) {
                                                                    v13_0 = v1_1;
                                                                    v1_2 = v13_1;
                                                                    v0_5 = v11_4;
                                                                    v16_4 = 0;
                                                                    v11_6 = v4_10;
                                                                    v4_1 = v12_5;
                                                                } else {
                                                                    v1_1.a = v13_1;
                                                                    v1_1.b = v12_5;
                                                                    v1_1.c = 0;
                                                                    v1_1.h = 10;
                                                                    v0_4 = v13_1.x(v11_4, v1_1);
                                                                    if (v0_4 != v3_0) {
                                                                        v4_1 = v12_5;
                                                                        v10_1 = v13_1;
                                                                        if (((Boolean) v0_4).booleanValue()) {
                                                                        } else {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "从打招呼列表返回-----11111");
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        v2_13 = v10_2;
                                        v8_2 = v11_1;
                                        if (v8_2 == (v2_13 - 1)) {
                                            v13_0.a = v1_2;
                                            v13_0.b = v4_1;
                                            v13_0.c = 0;
                                            v13_0.h = 4;
                                            v0_4 = v1_2.x(v0_5, v13_0);
                                            if (v0_4 != v3_0) {
                                                v10_1 = v1_2;
                                                v1_1 = v13_0;
                                                if (((Boolean) v0_4).booleanValue()) {
                                                    v16_0 = 0;
                                                    v13_0 = v1_1;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        }
                                    }
                                } else {
                                    if (v11_1 != (v10_2 - 1)) {
                                        v16_4 = v8_1;
                                        v2_13 = v10_2;
                                        v8_2 = v11_1;
                                    } else {
                                        v13_0.a = v1_2;
                                        v13_0.b = v4_1;
                                        v13_0.c = v7_2;
                                        v13_0.h = 3;
                                        v0_4 = v1_2.x(v0_5, v13_0);
                                        if (v0_4 != v3_0) {
                                            v10_1 = v1_2;
                                            v1_1 = v13_0;
                                            if (((Boolean) v0_4).booleanValue()) {
                                                v13_0 = v1_1;
                                                v16_0 = v8_1;
                                                v18_0 = v9_2;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_1);
                                            }
                                        } else {
                                        }
                                    }
                                }
                            } else {
                                if (v11_1 != (v10_2 - 1)) {
                                } else {
                                    v13_0.a = v1_2;
                                    v13_0.b = v4_1;
                                    v13_0.c = v7_2;
                                    v13_0.h = 2;
                                    v0_4 = v1_2.x(v0_5, v13_0);
                                    if (v0_4 != v3_0) {
                                        v10_1 = v1_2;
                                        v1_1 = v13_0;
                                        if (((Boolean) v0_4).booleanValue()) {
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_1);
                                        }
                                    } else {
                                    }
                                }
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_1);
                    }
                } else {
                }
            case 1:
                v4_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                v4_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                v4_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                v4_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v4_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 6:
                v4_10 = v1_1.e;
                v10_2 = v1_1.d;
                v11_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 7:
                v4_10 = v1_1.e;
                v10_2 = v1_1.d;
                v11_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 8:
                v4_10 = v1_1.e;
                v10_2 = v1_1.d;
                v11_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 9:
                v4_10 = v1_1.e;
                v10_2 = v1_1.d;
                v11_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 10:
                v4_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 11:
                v4_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v18_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
            case 14:
                v4_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v10_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v2_20 = 0;
                v16_0 = 0;
                v18_0 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    private final Object x(com.yunke.rpa.uni.UiObject p5, kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$k)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$k(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$k) p6);
            StringBuilder v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$k) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$k) p6).c = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            v0_2.c = 1;
            v6_1 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(p5, com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat.b, v0_2);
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
        String v0_3;
        Boolean v5_3 = ((Boolean) v6_1).booleanValue();
        String v6_6 = com.yunke.helper.script.Script.a.n();
        if (v5_3 == null) {
            v0_3 = "已到底部";
        } else {
            v0_3 = "可继续滑动";
        }
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("列表滚动：");
        v1_4.append(v0_3);
        com.yunke.util.j.a(v6_6, v1_4.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_3);
    }

    private final Object y(kotlin.coroutines.Continuation p8)
    {
        com.yunke.rpa.api.By.a.G0((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() / 2), (com.blankj.utilcode.util.g1.d() / 2), 150, 1500);
        return kotlin.Unit.INSTANCE;
    }

    private final void z(com.yunke.repository.db.table.AggregateChatModel p5, boolean p6)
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
            this.v(p5);
            return;
        } else {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.D(p5);
            return;
        }
    }

    public final Object A(com.yunke.repository.db.table.AggregateChatModel p32, kotlin.coroutines.Continuation p33)
    {
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v2_0;
        void v1_1;
        if (!(p33 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$l)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$l(this, p33);
        } else {
            v1_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$l) p33);
            com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v2_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$l) p33).k;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$l) p33).k = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v11_2;
        int v14_1;
        int v13_0;
        long v6_11;
        int v11_4;
        String v4_0;
        int v11_5;
        String v4_1;
        int v13_2;
        int v11_6;
        int v13_3;
        int v11_7;
        int v13_4;
        String v4_4;
        int v13_5;
        int v20_0;
        Object v15_0;
        String v4_5;
        com.yunke.repository.db.model.MsgContent v12_0;
        int v14_9;
        int v13_8;
        com.yunke.repository.db.model.MsgContent v12_2;
        Object v15_3;
        int v14_10;
        String v0_1;
        com.yunke.repository.db.model.MsgContent v12_3;
        com.yunke.repository.db.model.MsgContent v12_4;
        com.yunke.repository.db.model.MsgContent v12_5;
        com.yunke.repository.db.model.MsgContent v12_6;
        int v11_0;
        int v11_1;
        com.yunke.repository.db.model.MsgContent v12_9;
        int v14_17;
        String v0_4 = v1_1.i;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v7_0 = 1500;
        switch (v1_1.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_1 = p32;
                v12_3 = v2_0;
                v4_1 = 0;
                v11_2 = 0;
                v13_3 = 1;
                while(true) {
                    int v14_2 = v0_1.getMsgContentList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v14_2);
                    if (v11_2 >= v14_2.size()) {
                        long v6_0;
                        int v11_3 = v1_1;
                        if (v13_3 == 0) {
                            v6_0 = 0;
                        } else {
                            v6_0 = 1;
                        }
                        void v1_3 = v12_3.z(v0_1, v6_0);
                        if (v13_3 == 0) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            v11_3.a = 0;
                            v11_3.b = 0;
                            v11_3.c = 0;
                            v11_3.k = 11;
                            if (v1_3.B(v0_1, v11_3) != v3_0) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v3_0;
                            }
                        }
                    } else {
                        if (com.yunke.helper.script.Script.a.v()) {
                            int v14_6 = v0_1.getMsgContentList();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v14_6);
                            int v14_8 = ((com.yunke.repository.db.model.MsgContent) v14_6.get(v11_2));
                            Object v15_2 = v14_8.getAnswerType();
                            v20_0 = 1;
                            switch (v15_2.hashCode()) {
                                case 49:
                                    if (v15_2.equals("1")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                        String v10_5 = String.valueOf(v14_8.getAnswer());
                                        v1_1.a = v12_3;
                                        v1_1.b = v0_1;
                                        v1_1.c = 0;
                                        v1_1.d = v11_2;
                                        v1_1.e = v4_1;
                                        v1_1.k = 1;
                                        long v6_17 = v11_2;
                                        void v17_1 = v1_1;
                                        void v1_5 = v12_3;
                                        String v10_6 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v10_5, 0, 0, 0, 0, v17_1, 30, 0);
                                        if (v10_6 != v3_0) {
                                            v12_2 = v0_1;
                                            v13_2 = v1_5;
                                            v0_4 = v10_6;
                                            v1_1 = v17_1;
                                            v11_1 = v6_17;
                                            v11_2 = (v11_1 + 1);
                                            v13_3 = ((Boolean) v0_4).booleanValue();
                                            v0_1 = v12_2;
                                            v12_3 = v13_2;
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                    }
                                case 50:
                                    if (v15_2.equals("2")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                        int v14_16 = 1;
                                        while(true) {
                                            Object v15_5 = (v11_2 + v14_16);
                                            java.util.List v16_1 = v0_1.getMsgContentList();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v16_1);
                                            if ((v15_5 >= v16_1.size()) || (v14_16 >= 5)) {
                                                break;
                                            }
                                            long v7_2 = v0_1.getMsgContentList();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2);
                                            long v7_4 = ((com.yunke.repository.db.model.MsgContent) v7_2.get(v15_5));
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_4.getAnswerType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v7_4.getAnswerType(), "3"))) {
                                                break;
                                            }
                                            v14_16++;
                                        }
                                        v1_1.a = v12_3;
                                        v1_1.b = v0_1;
                                        v1_1.c = 0;
                                        v1_1.d = v11_2;
                                        v1_1.e = v4_1;
                                        v1_1.f = v13_3;
                                        v1_1.g = v14_16;
                                        v1_1.k = 2;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                            v13_0 = v11_2;
                                            v11_0 = v13_3;
                                            v15_0 = v12_3;
                                            v12_0 = v4_1;
                                            v4_0 = v14_16;
                                            v14_1 = v0_1;
                                            v1_1.a = v15_0;
                                            v1_1.b = v14_1;
                                            v1_1.d = v13_0;
                                            v1_1.e = v12_0;
                                            v1_1.f = v11_0;
                                            v1_1.g = v4_0;
                                            v1_1.k = 3;
                                            int v26_2 = v1_1;
                                            v0_4 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v26_2, 2, 0);
                                            if (v0_4 != v3_0) {
                                                v1_1 = v26_2;
                                                v6_11 = v11_0;
                                                v11_7 = v12_0;
                                                if (!((Boolean) v0_4).booleanValue()) {
                                                    v7_0 = 1500;
                                                    v0_1 = v14_1;
                                                    v12_3 = v15_0;
                                                    v4_1 = (v4_0 + v11_7);
                                                    v13_3 = v6_11;
                                                    v11_2 = (v13_0 + v4_0);
                                                } else {
                                                    v1_1.a = v15_0;
                                                    v1_1.b = v14_1;
                                                    v1_1.d = v13_0;
                                                    v1_1.e = v11_7;
                                                    v1_1.f = v4_0;
                                                    v1_1.k = 4;
                                                    v7_0 = 1500;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                        v12_9 = v13_0;
                                                        v13_8 = v14_1;
                                                        v14_17 = v15_0;
                                                        v1_1.a = v14_17;
                                                        v1_1.b = v13_8;
                                                        v1_1.d = v12_9;
                                                        v1_1.e = v11_7;
                                                        v1_1.f = v4_0;
                                                        v1_1.k = 5;
                                                        int v26_3 = v1_1;
                                                        int v23_3 = v4_0;
                                                        String v22_2 = v11_7;
                                                        v0_4 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v22_2, v23_3, 0, 0, v26_3, 12, 0);
                                                        if (v0_4 != v3_0) {
                                                            v11_7 = v22_2;
                                                            v4_0 = v23_3;
                                                            v1_1 = v26_3;
                                                            String v0_21;
                                                            if (v0_4 != null) {
                                                                v0_21 = 0;
                                                            } else {
                                                                v0_21 = v20_0;
                                                            }
                                                            v6_11 = v0_21;
                                                            v0_1 = v13_8;
                                                            v13_0 = v12_9;
                                                            v12_3 = v14_17;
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
                                    if (v15_2.equals("3")) {
                                    } else {
                                    }
                                    break;
                                case 52:
                                default:
                                    break;
                                case 53:
                                    if (v15_2.equals("5")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                        v1_1.a = v12_3;
                                        v1_1.b = v0_1;
                                        v1_1.c = v14_8;
                                        v1_1.d = v11_2;
                                        v1_1.e = v4_1;
                                        v1_1.f = v13_3;
                                        v1_1.k = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(v7_0, v1_1) != v3_0) {
                                            v15_3 = v12_3;
                                            v12_4 = v11_2;
                                            v11_4 = v4_1;
                                            v4_4 = v13_3;
                                            v13_4 = v14_8;
                                            v14_9 = v0_1;
                                            v1_1.a = v15_3;
                                            v1_1.b = v14_9;
                                            v1_1.c = v13_4;
                                            v1_1.d = v12_4;
                                            v1_1.e = v11_4;
                                            v1_1.f = v4_4;
                                            v1_1.k = 7;
                                            int v24_0 = v1_1;
                                            v0_4 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v24_0, 2, 0);
                                            if (v0_4 != v3_0) {
                                                v1_1 = v24_0;
                                                v4_1 = v11_4;
                                                v11_5 = v12_4;
                                                v12_5 = v13_4;
                                                v13_5 = v14_9;
                                                v14_10 = v15_3;
                                                if (!((Boolean) v0_4).booleanValue()) {
                                                    v0_1 = v13_5;
                                                    v13_3 = v4_4;
                                                    v12_3 = v14_10;
                                                    v11_2 = (v11_5 + 1);
                                                } else {
                                                    v1_1.a = v14_10;
                                                    v1_1.b = v13_5;
                                                    v1_1.c = v12_5;
                                                    v1_1.d = v11_5;
                                                    v1_1.e = v4_1;
                                                    v1_1.k = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(v7_0, v1_1) != v3_0) {
                                                        String v0_11 = v12_5.getRemark();
                                                        if (v0_11 == null) {
                                                            v0_11 = "";
                                                        }
                                                        String v22_1 = v0_11;
                                                        v1_1.a = v14_10;
                                                        v1_1.b = v13_5;
                                                        v1_1.c = 0;
                                                        v1_1.d = v11_5;
                                                        v1_1.e = v4_1;
                                                        v1_1.k = 9;
                                                        String v27_0 = v1_1;
                                                        v0_4 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v22_1, 0, 0, 0, 0, v27_0, 30, 0);
                                                        if (v0_4 != v3_0) {
                                                            v1_1 = v27_0;
                                                            v12_6 = v11_5;
                                                            v11_6 = v4_1;
                                                            v4_5 = ((Boolean) v0_4).booleanValue();
                                                            v1_1.a = v14_10;
                                                            v1_1.b = v13_5;
                                                            v1_1.d = v12_6;
                                                            v1_1.e = v11_6;
                                                            v1_1.h = v4_5;
                                                            v1_1.k = 10;
                                                            if (kotlinx.coroutines.DelayKt.delay(v7_0, v1_1) != v3_0) {
                                                                v0_1 = v13_5;
                                                                v13_3 = v4_5;
                                                                v4_1 = v11_6;
                                                                v11_5 = v12_6;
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
                            }
                            v11_2++;
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            case 1:
                v4_1 = v1_1.e;
                v11_1 = v1_1.d;
                v12_2 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v13_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                v4_0 = v1_1.g;
                v11_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_0 = v1_1.d;
                v14_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_0 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v20_0 = 1;
                break;
            case 3:
                v4_0 = v1_1.g;
                v11_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_0 = v1_1.d;
                v14_1 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_0 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v20_0 = 1;
                break;
            case 4:
                v4_0 = v1_1.f;
                v11_7 = v1_1.e;
                v12_9 = v1_1.d;
                v13_8 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_17 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v20_0 = 1;
                break;
            case 5:
                v4_0 = v1_1.f;
                v11_7 = v1_1.e;
                v12_9 = v1_1.d;
                v13_8 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_17 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v20_0 = 1;
                break;
            case 6:
                v4_4 = v1_1.f;
                v11_4 = v1_1.e;
                v12_4 = v1_1.d;
                v13_4 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v14_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_3 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 7:
                v4_4 = v1_1.f;
                v11_4 = v1_1.e;
                v12_4 = v1_1.d;
                v13_4 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v14_9 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v15_3 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 8:
                v4_1 = v1_1.e;
                v11_5 = v1_1.d;
                v12_5 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v13_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_10 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 9:
                v4_1 = v1_1.e;
                v11_5 = v1_1.d;
                com.yunke.repository.db.model.MsgContent v12_8 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                int v13_9 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v14_10 = v13_9;
                v13_5 = v12_8;
                break;
            case 10:
                v4_5 = v1_1.h;
                v11_6 = v1_1.e;
                v12_6 = v1_1.d;
                v13_5 = ((com.yunke.repository.db.table.AggregateChatModel) v1_1.b);
                v14_10 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_4);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final Object D(com.yunke.repository.db.table.AggregateChatModel p11, com.yunke.repository.db.table.AggregateChatModel p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$o)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$o(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$o) p13);
            Object v1_11 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$o) p13).g;
            if ((v1_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$o) p13).g = (v1_11 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$o v7 = v0_3;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v12_3;
        Object v1_2;
        int v13_18;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v12_1;
        Object v11_3;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v5_0;
        Object v1_5;
        int v13_4 = v7.e;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_4);
                if (p12 != null) {
                    int v13_21 = p12.getWechatType();
                    if ((v13_21 != 0) && ((v13_21.intValue() == 4) && ((p11.getIndex() == p12.getIndex()) && ((kotlin.jvm.internal.Intrinsics.areEqual(p11.getUserWxId(), p12.getUserWxId())) && (kotlin.jvm.internal.Intrinsics.areEqual(p11.getUserWxAlias(), p12.getUserWxAlias())))))) {
                        v13_18 = p12;
                        v12_3 = this;
                        v7.a = v12_3;
                        v7.b = p11;
                        v7.c = 0;
                        v7.g = 5;
                        v13_4 = v12_3.q(p11, v13_18, v7);
                        if (v13_4 != v0_1) {
                            if (!((Boolean) v13_4).booleanValue()) {
                                String v3_1 = String.valueOf(p11.getId());
                                com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v5_3 = p11.getFriendType();
                                v7.a = 0;
                                v7.b = 0;
                                v7.g = 7;
                                if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v3_1, 3, v5_3, p11, v7) != v0_1) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    return v0_1;
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat--准备发消息。");
                                v7.a = 0;
                                v7.b = 0;
                                v7.g = 6;
                                if (v12_3.A(p11, v7) != v0_1) {
                                } else {
                                    return v0_1;
                                }
                            }
                        } else {
                            return v0_1;
                        }
                    }
                }
                if (((p12 == null) || ((kotlin.jvm.internal.Intrinsics.areEqual(p11.getUserWxAlias(), p12.getUserWxAlias())) && (kotlin.jvm.internal.Intrinsics.areEqual(p11.getUserWxId(), p12.getUserWxId())))) || (p11.getIndex() != p12.getIndex())) {
                    v1_2 = this;
                    int v13_10 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v5_1 = p11.getIndex();
                    StringBuilder v6_3 = new StringBuilder();
                    v6_3.append("---WechatAggregateChat---首次使用，去启动---index");
                    v6_3.append(v5_1);
                    v6_3.append("---");
                    com.yunke.util.j.c(v13_10, v6_3.toString());
                    int v13_11 = kotlinx.coroutines.Dispatchers.getMain();
                    int v2_2 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$p(p11, 0);
                    v7.a = v1_2;
                    v7.b = p11;
                    v7.c = p12;
                    v7.d = 0;
                    v7.g = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v13_11, v2_2, v7) != v0_1) {
                        v12_1 = p11;
                        v11_3 = p12;
                        v7.a = v1_2;
                        v7.b = v12_1;
                        v7.c = v11_3;
                        v7.g = 3;
                        v13_4 = v1_2.m(v12_1, v7);
                        if (v13_4 != v0_1) {
                            if (((Boolean) v13_4).booleanValue()) {
                                v7.a = v1_2;
                                v7.b = v12_1;
                                v7.c = v11_3;
                                v7.g = 4;
                                v13_4 = v1_2.n(v12_1, v7);
                                if (v13_4 != v0_1) {
                                    p11 = v12_1;
                                    if (((Boolean) v13_4).booleanValue()) {
                                        v13_18 = v11_3;
                                        v12_3 = v1_2;
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return v0_1;
                    }
                } else {
                    v7.a = this;
                    v7.b = p11;
                    v7.c = p12;
                    v7.d = p11;
                    v7.g = 1;
                    v13_4 = com.yunke.helper.autoTask.AiSendMsgUtil.a.a(p11, "微信", v7);
                    if (v13_4 != v0_1) {
                        v5_0 = this;
                        v1_5 = p11;
                        p11.setIndex(((Number) v13_4).intValue());
                        Object v11_2 = com.yunke.helper.script.Script.a.n();
                        int v13_7 = v1_5.getIndex();
                        StringBuilder v6_1 = new StringBuilder();
                        v6_1.append("---WechatAggregateChat---重新获取id---index");
                        v6_1.append(v13_7);
                        v6_1.append("---");
                        com.yunke.util.j.c(v11_2, v6_1.toString());
                        p11 = v1_5;
                        v1_2 = v5_0;
                    } else {
                        return v0_1;
                    }
                }
            case 1:
                p11 = ((com.yunke.repository.db.table.AggregateChatModel) v7.d);
                p12 = ((com.yunke.repository.db.table.AggregateChatModel) v7.c);
                v1_5 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v5_0 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 2:
                v11_3 = ((com.yunke.repository.db.table.AggregateChatModel) v7.c);
                v12_1 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 3:
                v11_3 = ((com.yunke.repository.db.table.AggregateChatModel) v7.c);
                v12_1 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 4:
                v11_3 = ((com.yunke.repository.db.table.AggregateChatModel) v7.c);
                v12_1 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v1_2 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 5:
                p11 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v12_3 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_4);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object m(com.yunke.repository.db.table.AggregateChatModel p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$a)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$a(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$a) p11);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_5 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$a) p11).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$a) p11).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$a v7 = v0_3;
        String v11_1 = v7.a;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_1 = v7.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (com.yunke.helper.script.util.WechatScriptUtil.j0(com.yunke.helper.script.util.WechatScriptUtil.a, p10.getIndex(), 0, 2, 0)) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            } else {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat--返回首页失败");
                String v3_1 = String.valueOf(p10.getId());
                Integer v5 = p10.getFriendType();
                v7.c = 1;
                if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v3_1, 6, v5, p10, v7) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v11_1);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object n(com.yunke.repository.db.table.AggregateChatModel p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$b)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$b(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$b) p13);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_3 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$b) p13).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$b) p13).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$b v7 = v0_3;
        String v13_2 = v7.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_1 = v7.d;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(v13_2);
                if (android.text.TextUtils.isEmpty(p12.getUserWxAlias())) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat---启动成功，当前没有微信号，直接当做校验成功");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat---启动成功，去校验微信号是否一致");
                    v7.a = p12;
                    v7.d = 1;
                    v13_2 = com.yunke.helper.script.util.WechatScriptUtil.a.N(v7);
                    if (v13_2 != v0_1) {
                        String v13_9 = ((String) v13_2);
                        String v12_12 = com.yunke.helper.script.Script.a;
                        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_4 = v12_12.n();
                        int v4_1 = p12.getUserWxAlias();
                        Integer v5_1 = new StringBuilder();
                        v5_1.append("---WechatAggregateChat---当前执行微信号");
                        v5_1.append(v4_1);
                        v5_1.append("--获取到的微信号");
                        v5_1.append(v13_9);
                        com.yunke.util.j.c(v1_4, v5_1.toString());
                        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_6;
                        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_5 = p12.getUserWxAlias();
                        if (v1_5 == null) {
                            v1_6 = 0;
                        } else {
                            v1_6 = kotlin.text.StringsKt.trim(v1_5).toString();
                        }
                        if (android.text.TextUtils.equals(v1_6, kotlin.text.StringsKt.trim(v13_9).toString())) {
                            com.yunke.util.j.c(v12_12.n(), "---WechatAggregateChat---当前微信号一致，校验成功");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        } else {
                            com.yunke.util.j.c(v12_12.n(), "---WechatAggregateChat---当前微信号不一致，放弃本次");
                            String v3_2 = String.valueOf(p12.getId());
                            Integer v5_2 = p12.getFriendType();
                            v7.a = 0;
                            v7.d = 2;
                            if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v3_2, 7, v5_2, p12, v7) != v0_1) {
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
                }
            } else {
                if (v1_1 == 1) {
                    p12 = ((com.yunke.repository.db.table.AggregateChatModel) v7.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v1_1 == 2) {
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v1_1 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_2);
                        }
                    }
                }
            }
        } catch (Exception) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object o(kotlin.coroutines.Continuation p17)
    {
        String v2_1;
        if (!(p17 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$c)) {
            v2_1 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$c(this, p17);
        } else {
            v2_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$c) p17);
            String v3_8 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$c) p17).e;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$c) p17).e = (v3_8 - -2147483648);
            }
        }
        String v3_0;
        long v4_6;
        Boolean v1_4 = v2_1.c;
        String v3_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v4_1 = v2_1.e;
        int v8_5 = 0;
        String v9_1 = 2;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_4);
            v2_1.a = this;
            v2_1.e = 1;
            if (this.C(3000, v2_1) != v3_3) {
                v4_6 = this;
                v2_1.a = v4_6;
                v2_1.e = 2;
                if (v4_6.y(v2_1) != v3_3) {
                    v2_1.a = v4_6;
                    v2_1.e = 3;
                    if (v4_6.C(1000, v2_1) != v3_3) {
                        Boolean v1_33;
                        Boolean v1_32 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/bkl").w0(1).F(-1);
                        if (v1_32 == null) {
                            v1_33 = 0;
                        } else {
                            if (v1_32.isEmpty()) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到bkl控件");
                            } else {
                                StringBuilder v12_6 = com.yunke.helper.script.Script.a.n();
                                String v13_2 = v1_32.size();
                                String v14_7 = new StringBuilder();
                                v14_7.append("找到bkl控件size===");
                                v14_7.append(v13_2);
                                com.yunke.util.j.a(v12_6, v14_7.toString());
                                StringBuilder v12_8 = Math.min(v1_32.size(), 2);
                                String v13_0 = 0;
                                while (v13_0 < v12_8) {
                                    String v14_5 = ((com.yunke.rpa.uni.UiObject) v1_32.get(((v1_32.size() - 1) - v13_0))).Q0();
                                    if ((android.text.TextUtils.isEmpty(v14_5)) || ((!kotlin.text.StringsKt.contains$default(v14_5, "你今天发送私信过于频繁", 0, v9_1, v8_5)) || ((!kotlin.text.StringsKt.contains$default(v14_5, "可能过度打扰其他用户", 0, v9_1, v8_5)) || (!kotlin.text.StringsKt.contains$default(v14_5, "请明天再试", 0, v9_1, v8_5))))) {
                                        boolean v15_7 = com.yunke.helper.script.Script.a.n();
                                        int v8_3 = new StringBuilder();
                                        v8_3.append("没找到找到===");
                                        v8_3.append(v14_5);
                                        com.yunke.util.j.a(v15_7, v8_3.toString());
                                        v13_0++;
                                        v8_5 = 0;
                                        v9_1 = 2;
                                    } else {
                                        Boolean v1_6 = com.yunke.helper.script.Script.a.n();
                                        String v2_3 = new StringBuilder();
                                        v2_3.append("通过bkl控件发现私信频繁限制提示: ");
                                        v2_3.append(v14_5);
                                        com.yunke.util.j.a(v1_6, v2_3.toString());
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                }
                            }
                            v1_33 = kotlin.Unit.INSTANCE;
                        }
                        if (v1_33 == null) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到bkl控件---------------111111111");
                        }
                        Boolean v1_3 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/bp0").w0(1);
                        v2_1.a = v4_6;
                        v2_1.b = "你今天发送私信过于频繁";
                        v2_1.e = 4;
                        v1_4 = v1_3.l0(1500, v2_1);
                        if (v1_4 != v3_3) {
                            v3_0 = "你今天发送私信过于频繁";
                        } else {
                            return v3_3;
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_6 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
            } else {
                if (v4_1 == 2) {
                    v4_6 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_4);
                } else {
                    if (v4_1 == 3) {
                        v4_6 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_4);
                    } else {
                        if (v4_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v3_0 = ((String) v2_1.b);
                            kotlin.ResultKt.throwOnFailure(v1_4);
                        }
                    }
                }
            }
        }
        Boolean v1_10 = ((com.yunke.rpa.uni.UiObject) v1_4);
        if (v1_10 == null) {
            Boolean v1_14 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(-1);
            if ((v1_14 != null) && (!v1_14.isEmpty())) {
                v1_10 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(v1_14));
                if (v1_10 == null) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        }
        String v2_9 = v1_10.p();
        if (v2_9 <= null) {
            Boolean v1_17 = com.yunke.helper.script.Script.a.n();
            String v3_6 = new StringBuilder();
            v3_6.append("没找到找到count===");
            v3_6.append(v2_9);
            com.yunke.util.j.a(v1_17, v3_6.toString());
        } else {
            String v2_12 = kotlin.ranges.RangesKt.until(Math.max(0, (v2_9 - 2)), v2_9);
            long v4_5 = v2_12.getFirst();
            String v2_13 = v2_12.getLast();
            if (v4_5 > v2_13) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未检测到私信频繁限制提示");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
            while(true) {
                java.util.Iterator v5_1 = v1_10.o(v2_13);
                if ((v5_1 != null) && (v5_1.isVisibleToUser() == 1)) {
                    java.util.Iterator v5_2 = v5_1.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
                    if (v5_2 != null) {
                        java.util.Iterator v5_3 = v5_2.iterator();
                        while (v5_3.hasNext()) {
                            String v6_8 = ((com.yunke.rpa.uni.UiObject) v5_3.next()).Q0();
                            if (android.text.TextUtils.isEmpty(v6_8)) {
                                int v8 = 2;
                            } else {
                                if (kotlin.text.StringsKt.contains$default(v6_8, v3_0, 0, 2, 0)) {
                                    Boolean v1_22 = com.yunke.helper.script.Script.a.n();
                                    String v2_16 = new StringBuilder();
                                    v2_16.append("在RecyclerView中发现私信频繁限制提示: ");
                                    v2_16.append(v6_8);
                                    com.yunke.util.j.a(v1_22, v2_16.toString());
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            }
                            String v9_4 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v12_1 = new StringBuilder();
                            v12_1.append("没找到找到recyclView---text===");
                            v12_1.append(v6_8);
                            com.yunke.util.j.a(v9_4, v12_1.toString());
                        }
                    }
                }
                v8 = 2;
                if (v2_13 != v4_5) {
                    v2_13--;
                }
            }
            v1_22 = com.yunke.helper.script.Script.a.n();
            v2_16 = new StringBuilder();
            v2_16.append("在RecyclerView中发现私信频繁限制提示: ");
            v2_16.append(v6_8);
            com.yunke.util.j.a(v1_22, v2_16.toString());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未检测到私信频繁限制提示");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object q(com.yunke.repository.db.table.AggregateChatModel p19, com.yunke.repository.db.table.AggregateChatModel p20, kotlin.coroutines.Continuation p21)
    {
        Object v3_1;
        Boolean v1_0 = p19;
        if (!(p21 instanceof com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$e)) {
            v3_1 = new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$e(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$e) p21);
            com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v4_21 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$e) p21).f;
            if ((v4_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$e) p21).f = (v4_21 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$e v7 = v3_1;
        int v5_6;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v4_4;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v4_0;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v4_5;
        int v6_6;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v4_10;
        int v6_7;
        int v5_0;
        com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v4_2;
        Object v2_0 = v7.d;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat.b);
                v7.a = this;
                v7.b = p19;
                v7.f = 1;
                v2_0 = this.m(p19, v7);
                if (v2_0 != v3_2) {
                    v4_0 = this;
                    if (((Boolean) v2_0).booleanValue()) {
                        v7.a = v4_0;
                        v7.b = v1_0;
                        v7.f = 2;
                        v2_0 = v4_0.F(v7);
                        if (v2_0 != v3_2) {
                            if (((Boolean) v2_0).booleanValue()) {
                                Object v2_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("视频号私信").w0(1);
                                v7.a = v4_0;
                                v7.b = v1_0;
                                v7.f = 3;
                                v2_0 = v2_9.l0(1000, v7);
                                if (v2_0 != v3_2) {
                                    Object v2_10 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                    int v6_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("私信").w0(1);
                                    v7.a = v4_0;
                                    v7.b = v1_0;
                                    v7.c = v2_10;
                                    v7.f = 4;
                                    int v6_5 = v6_4.l0(1000, v7);
                                    if (v6_5 != v3_2) {
                                        v4_2 = v2_10;
                                        v2_0 = v6_5;
                                        v6_6 = v4_0;
                                        Object v2_11 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                        if (v2_11 == null) {
                                            Object v2_12 = v6_6;
                                            if (v4_2 == null) {
                                                v6_7 = v2_12;
                                                v5_0 = 0;
                                                if (v5_0 != 0) {
                                                    v4_5 = v6_7;
                                                    v7.a = 0;
                                                    v7.b = 0;
                                                    v7.c = 0;
                                                    v7.f = 13;
                                                    Boolean v1_2 = v4_5.w(v1_0, v7);
                                                    if (v1_2 != v3_2) {
                                                        return v1_2;
                                                    } else {
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                v7.a = v2_12;
                                                v7.b = v1_0;
                                                v7.c = 0;
                                                v7.f = 12;
                                                if (com.yunke.rpa.uni.UiObject.w(v4_2, 0, 0, v7, 3, 0) != v3_2) {
                                                    v4_4 = v2_12;
                                                    v5_0 = kotlin.Unit.INSTANCE;
                                                    v6_7 = v4_4;
                                                } else {
                                                }
                                            }
                                        } else {
                                            v7.a = v6_6;
                                            v7.b = v1_0;
                                            v7.c = 0;
                                            v7.f = 5;
                                            if (com.yunke.rpa.uni.UiObject.w(v2_11, 0, 0, v7, 3, 0) != v3_2) {
                                                v4_10 = v6_6;
                                                v7.a = v4_10;
                                                v7.b = v1_0;
                                                v7.f = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                                    v7.a = v4_10;
                                                    v7.b = v1_0;
                                                    v7.f = 7;
                                                    v2_0 = v4_10.w(v1_0, v7);
                                                    if (v2_0 != v3_2) {
                                                        if (!((Boolean) v2_0).booleanValue()) {
                                                            v7.a = v4_10;
                                                            v7.b = v1_0;
                                                            v7.f = 8;
                                                            if (v4_10.u(0, v7) != v3_2) {
                                                                Object v2_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("视频号私信").w0(1);
                                                                v7.a = v4_10;
                                                                v7.b = v1_0;
                                                                v7.f = 9;
                                                                v2_0 = v2_25.l0(1000, v7);
                                                                if (v2_0 != v3_2) {
                                                                    com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v10_1 = v4_10;
                                                                    com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v4_12 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                                    if (v4_12 == null) {
                                                                        v4_5 = v10_1;
                                                                        v5_6 = 0;
                                                                        if (v5_6 != 0) {
                                                                            v7.a = v4_5;
                                                                            v7.b = v1_0;
                                                                            v7.f = 11;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                        v7.a = v10_1;
                                                                        v7.b = v1_0;
                                                                        v7.f = 10;
                                                                        if (com.yunke.rpa.uni.UiObject.w(v4_12, 0, 0, v7, 3, 0) != v3_2) {
                                                                            v4_5 = v10_1;
                                                                            v5_6 = kotlin.Unit.INSTANCE;
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_0 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 2:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_0 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_0 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                Boolean v1_18 = ((com.yunke.rpa.uni.UiObject) v7.c);
                com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat v4_23 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v6_6 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v4_2 = v1_18;
                v1_0 = v4_23;
                break;
            case 5:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_10 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 6:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_10 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 7:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_10 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 8:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_10 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 9:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_10 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 10:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_5 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 11:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_5 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 12:
                v1_0 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v4_4 = ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v2_0);
                return v2_0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final void v(com.yunke.repository.db.table.AggregateChatModel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "model");
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p20.getLogId()))) {
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("message_reply_wechat_video");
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
}
