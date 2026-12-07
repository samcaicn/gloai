package com.yunke.helper.script.aggregateChat;
public final class AjkAggregateChat {
    public static final com.yunke.helper.script.aggregateChat.AjkAggregateChat a;
    public static final int b;

    static AjkAggregateChat()
    {
        com.yunke.helper.script.aggregateChat.AjkAggregateChat.a = new com.yunke.helper.script.aggregateChat.AjkAggregateChat();
        return;
    }

    private AjkAggregateChat()
    {
        return;
    }

    private final boolean b(com.yunke.repository.db.table.AggregateChatModel p3, com.yunke.repository.db.table.AggregateChatModel p4)
    {
        if (p4 != 0) {
            int v0_0 = p4.getWechatType();
            if ((v0_0 != 0) && ((v0_0.intValue() == 5) && (p3.getIndex() == p4.getIndex()))) {
                return 0;
            }
        }
        return 1;
    }

    public final void a(com.yunke.repository.db.table.AggregateChatModel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "model");
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p20.getLogId()))) {
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("message_reply_ajkm");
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

    public final Object c(com.yunke.repository.db.table.AggregateChatModel p25, com.yunke.repository.db.table.AggregateChatModel p26, kotlin.coroutines.Continuation p27)
    {
        String v2_1;
        if (!(p27 instanceof com.yunke.helper.script.aggregateChat.AjkAggregateChat$a)) {
            v2_1 = new com.yunke.helper.script.aggregateChat.AjkAggregateChat$a(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat$a) p27);
            java.util.Iterator v3_32 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat$a) p27).g;
            if ((v3_32 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.AjkAggregateChat$a) p27).g = (v3_32 - -2147483648);
            }
        }
        Integer v9_0 = v2_1;
        java.util.List v11_0;
        java.util.Iterator v3_8;
        Integer v9_1;
        java.util.Iterator v10_3;
        java.util.Iterator v10_1;
        java.util.Iterator v1_1;
        int v15_4;
        java.util.Iterator v10_2;
        Integer v8_0;
        int v15_0;
        java.util.Iterator v3_16;
        String v7_2;
        java.util.Iterator v1_26;
        java.util.Iterator v3_29;
        String v6_0;
        java.util.Iterator v1_6 = v9_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v6_1 = 0;
        switch (v9_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                if (!this.b(p25, p26)) {
                    v1_1 = p25;
                    v15_0 = this;
                    v9_0.a = v15_0;
                    v9_0.b = v1_1;
                    v9_0.g = 3;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v9_0) != v2_2) {
                        v3_8 = v1_1;
                        if ((!com.yunke.common.utils.b0.b("key_ydjjr_flag", 0)) || (android.text.TextUtils.isEmpty(v3_8.getCusWxId()))) {
                            v9_0.a = v15_0;
                            v9_0.b = v3_8;
                            v9_0.g = 7;
                            v1_6 = com.yunke.helper.script.util.AjkScriptUtil.a.d(v9_0);
                            if (v1_6 != v2_2) {
                                v6_0 = v15_0;
                                if (((Boolean) v1_6).booleanValue()) {
                                    v9_0.a = v6_0;
                                    v9_0.b = v3_8;
                                    v9_0.g = 8;
                                    if (kotlinx.coroutines.DelayKt.delay(800, v9_0) != v2_2) {
                                        v9_0.a = v6_0;
                                        v9_0.b = v3_8;
                                        v9_0.g = 9;
                                        v1_6 = com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.a.d("微聊", v9_0);
                                        if (v1_6 != v2_2) {
                                            if (((Boolean) v1_6).booleanValue()) {
                                                java.util.Iterator v4_7 = v3_8.getCusWxAlias();
                                                if (v4_7 == null) {
                                                    v4_7 = "";
                                                }
                                                v9_0.a = v6_0;
                                                v9_0.b = v3_8;
                                                v9_0.g = 10;
                                                v1_6 = com.yunke.helper.script.util.AjkScriptUtil.a.a(v4_7, v9_0);
                                                if (v1_6 != v2_2) {
                                                    v8_0 = v3_8;
                                                    java.util.Iterator v1_19 = ((String) v1_6);
                                                    if (v1_19 == null) {
                                                        java.util.Iterator v1_20 = v8_0.getMsgContentList();
                                                        if ((v1_20 != null) && (!v1_20.isEmpty())) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---准备发送消息了，看下聊天内容---");
                                                            com.yunke.helper.script.util.AjkScriptUtil.a.b();
                                                            java.util.Iterator v1_25 = v8_0.getMsgContentList();
                                                            if (v1_25 == null) {
                                                                v6_0.a(v8_0);
                                                                long v16_0 = String.valueOf(v8_0.getId());
                                                                int v18_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(5);
                                                                v9_0.a = 0;
                                                                v9_0.b = 0;
                                                                v9_0.c = 0;
                                                                v9_0.g = 15;
                                                                int v19_0 = v9_0;
                                                                if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.l(1, v16_0, 1, v18_0, v19_0) != v2_2) {
                                                                    v9_0 = v19_0;
                                                                    v9_0.a = 0;
                                                                    v9_0.b = 0;
                                                                    v9_0.g = 16;
                                                                    if (com.yunke.helper.script.util.AjkScriptUtil.a.d(v9_0) != v2_2) {
                                                                        return "";
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                v1_26 = v1_25.iterator();
                                                                if (!v1_26.hasNext()) {
                                                                } else {
                                                                    java.util.Iterator v3_14 = ((com.yunke.repository.db.model.MsgContent) v1_26.next()).getAnswer();
                                                                    if (v3_14 == null) {
                                                                        v3_14 = "";
                                                                    }
                                                                    v9_0.a = v6_0;
                                                                    v9_0.b = v8_0;
                                                                    v9_0.c = v1_26;
                                                                    v9_0.g = 12;
                                                                    java.util.Iterator v3_15 = com.yunke.helper.script.util.AjkScriptUtil.a.g(v3_14, v9_0);
                                                                    if (v3_15 != v2_2) {
                                                                        v3_16 = v1_26;
                                                                        v1_6 = v3_15;
                                                                        v7_2 = v6_0;
                                                                        v10_1 = v9_0;
                                                                        v9_1 = v8_0;
                                                                        java.util.Iterator v1_31 = ((String) v1_6);
                                                                        if (v1_31 == null) {
                                                                            v10_1.a = v7_2;
                                                                            v10_1.b = v9_1;
                                                                            v10_1.c = v3_16;
                                                                            v10_1.g = 14;
                                                                            if (kotlinx.coroutines.DelayKt.delay(500, v10_1) != v2_2) {
                                                                                v8_0 = v9_1;
                                                                                v9_0 = v10_1;
                                                                                v1_26 = v3_16;
                                                                                v6_0 = v7_2;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            String v6_2 = String.valueOf(v9_1.getId());
                                                                            Integer v8_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(5);
                                                                            v10_1.a = v1_31;
                                                                            v10_1.b = 0;
                                                                            v10_1.c = 0;
                                                                            v10_1.g = 13;
                                                                            if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v6_2, 2, v8_2, v9_1, v10_1) != v2_2) {
                                                                                return v1_31;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        java.util.Iterator v3_25 = com.yunke.helper.script.Script.a.n();
                                                        java.util.Iterator v4_12 = new StringBuilder();
                                                        v4_12.append("---搜索失败---");
                                                        v4_12.append(v1_19);
                                                        com.yunke.util.j.c(v3_25, v4_12.toString());
                                                        int v5_4 = String.valueOf(v8_0.getId());
                                                        String v7_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(5);
                                                        v9_0.a = v1_19;
                                                        v9_0.b = 0;
                                                        v9_0.g = 11;
                                                        if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.k(0, v5_4, 3, v7_5, v8_0, v9_0) != v2_2) {
                                                            return v1_19;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return "到达消息界面失败";
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "返回首页失败";
                                }
                            } else {
                            }
                        } else {
                            v9_0.a = v15_0;
                            v9_0.b = v3_8;
                            v9_0.g = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v9_0) != v2_2) {
                                v10_2 = v15_0;
                                int v18_1;
                                java.util.Iterator v1_40 = v3_8.getCusWxId();
                                if (v1_40 != null) {
                                    v18_1 = v1_40;
                                } else {
                                    v18_1 = "";
                                }
                                java.util.Iterator v1_42 = kotlin.text.StringsKt.split$default(v18_1, new String[] {"&&"}), 0, 0, 6, 0);
                                if (v1_42.size() >= 2) {
                                    java.util.Iterator v4_19 = v3_8.getMsgContentList();
                                    if ((v4_19 != null) && (!v4_19.isEmpty())) {
                                        java.util.Iterator v4_21 = v3_8.getMsgContentList();
                                        if (v4_21 == null) {
                                            com.yunke.common.utils.b0.q("key_ydjjr_message_head", 2);
                                            com.yunke.util.TaskGlobalTimesManager.n(com.yunke.util.TaskGlobalTimesManager.a, "key_ydjjr_message", 0, 2, 0);
                                            v10_2.a(v3_8);
                                            String v6_10 = String.valueOf(v3_8.getId());
                                            Integer v8_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(5);
                                            v9_0.a = 0;
                                            v9_0.b = 0;
                                            v9_0.c = 0;
                                            v9_0.d = 0;
                                            v9_0.g = 6;
                                            if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.l(1, v6_10, 1, v8_3, v9_0) != v2_2) {
                                                return "";
                                            } else {
                                            }
                                        } else {
                                            v11_0 = v3_8;
                                            v3_29 = v4_21.iterator();
                                            v15_4 = v10_2;
                                            v10_3 = v1_42;
                                            if (!v3_29.hasNext()) {
                                                v3_8 = v11_0;
                                                v10_2 = v15_4;
                                            } else {
                                                java.util.Iterator v1_46 = ((com.yunke.repository.db.model.MsgContent) v3_29.next());
                                                int v5_5 = com.yunke.helper.UiApp.mContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "mContext");
                                                com.yunke.util.TaskGlobalTimesManager v14_5 = ((String) v10_3.get(v6_1));
                                                java.util.Iterator v1_47 = v1_46.getAnswer();
                                                if (v1_47 == null) {
                                                    v1_47 = "";
                                                }
                                                com.yunke.helper.script.util.AjkScriptUtil.a.i(v5_5, v14_5, v1_47, ((String) v10_3.get(1)));
                                                v9_0.a = v15_4;
                                                v9_0.b = v11_0;
                                                v9_0.c = v10_3;
                                                v9_0.d = v3_29;
                                                v9_0.g = 5;
                                                if (kotlinx.coroutines.DelayKt.delay(500, v9_0) != v2_2) {
                                                    v6_1 = 0;
                                                } else {
                                                }
                                            }
                                        }
                                    }
                                }
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前解析失败，不满足");
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                    java.util.Iterator v1_4 = com.yunke.helper.script.Script.a.n();
                    java.util.Iterator v3_0 = p25.getIndex();
                    int v15_2 = new StringBuilder();
                    v15_2.append("---startAjkAggregateChat---首次使用，去启动---index");
                    v15_2.append(v3_0);
                    com.yunke.util.j.c(v1_4, v15_2.toString());
                    v9_0.a = this;
                    v1_1 = p25;
                    v9_0.b = p25;
                    v9_0.g = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v9_0) != v2_2) {
                        v15_0 = this;
                        java.util.Iterator v3_4 = kotlinx.coroutines.Dispatchers.getMain();
                        java.util.Iterator v4_2 = new com.yunke.helper.script.aggregateChat.AjkAggregateChat$b(0);
                        v9_0.a = v15_0;
                        v9_0.b = v1_1;
                        v9_0.g = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v3_4, v4_2, v9_0) != v2_2) {
                        } else {
                        }
                    } else {
                    }
                }
            case 1:
                java.util.Iterator v3_41 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v15_0 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = v3_41;
                break;
            case 2:
                java.util.Iterator v3_39 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v15_0 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_1 = v3_39;
                break;
            case 3:
                v3_8 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v15_0 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 4:
                v3_8 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v10_2 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 5:
                v3_29 = ((java.util.Iterator) v9_0.d);
                v10_3 = ((java.util.List) v9_0.c);
                v11_0 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v15_4 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_6);
                return "";
            case 7:
                v3_8 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v6_0 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 8:
                v3_8 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v6_0 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 9:
                v3_8 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v6_0 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 10:
                v3_8 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v6_0 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 11:
            case 13:
                String v2_7 = ((String) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                return v2_7;
            case 12:
                v3_16 = ((java.util.Iterator) v9_0.c);
                String v6_7 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v7_2 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v10_1 = v9_0;
                v9_1 = v6_7;
                break;
            case 14:
                v3_16 = ((java.util.Iterator) v9_0.c);
                String v6_4 = ((com.yunke.repository.db.table.AggregateChatModel) v9_0.b);
                v7_2 = ((com.yunke.helper.script.aggregateChat.AjkAggregateChat) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v8_0 = v6_4;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_6);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }
}
