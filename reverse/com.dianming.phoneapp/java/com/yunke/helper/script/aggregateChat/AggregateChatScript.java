package com.yunke.helper.script.aggregateChat;
public final class AggregateChatScript {
    public static final com.yunke.helper.script.aggregateChat.AggregateChatScript a;
    private static String b;
    private static com.yunke.repository.db.table.AggregateChatModel c;
    private static String d;
    public static final int e;

    static AggregateChatScript()
    {
        com.yunke.helper.script.aggregateChat.AggregateChatScript.a = new com.yunke.helper.script.aggregateChat.AggregateChatScript();
        int v0_4 = com.yunke.login.l0.C().userId;
        if (v0_4 == 0) {
            v0_4 = "";
        }
        com.yunke.helper.script.aggregateChat.AggregateChatScript.b = v0_4;
        com.yunke.helper.script.aggregateChat.AggregateChatScript.d = "";
        com.yunke.helper.script.aggregateChat.AggregateChatScript.e = 8;
        return;
    }

    private AggregateChatScript()
    {
        return;
    }

    public static final synthetic String a()
    {
        return com.yunke.helper.script.aggregateChat.AggregateChatScript.b;
    }

    private final String g(String p2)
    {
        switch (p2.hashCode()) {
            case 50:
                if (p2.equals("2")) {
                    return com.yunke.helper.ui.task.DownSuffixTypesEnum.b.b();
                } else {
                }
            case 51:
                if (p2.equals("3")) {
                    return com.yunke.helper.ui.task.DownSuffixTypesEnum.c.b();
                } else {
                }
            case 52:
                if (p2.equals("4")) {
                    return com.yunke.helper.ui.task.DownSuffixTypesEnum.d.b();
                } else {
                }
            case 53:
                if (p2.equals("5")) {
                    return com.yunke.helper.ui.task.DownSuffixTypesEnum.d.b();
                } else {
                }
            case 54:
                if (p2.equals("6")) {
                    return "voice";
                } else {
                }
            default:
        }
        return "";
    }

    public static synthetic Object m(com.yunke.helper.script.aggregateChat.AggregateChatScript p7, int p8, String p9, int p10, Integer p11, com.yunke.repository.db.table.AggregateChatModel p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 8) != 0) {
            p11 = Integer.valueOf(1);
        }
        return p7.k(p8, p9, p10, p11, p12, p13);
    }

    public static synthetic Object n(com.yunke.helper.script.aggregateChat.AggregateChatScript p6, int p7, String p8, int p9, Integer p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = Integer.valueOf(1);
        }
        return p6.l(p7, p8, p9, p10, p11);
    }

    public final Object b(com.yunke.repository.db.table.AggregateChatModel p7, kotlin.coroutines.Continuation p8)
    {
        if (p7 != null) {
            com.yunke.helper.script.util.WeworkScriptUtil v0_1 = p7.getPushType();
            int v1_4 = new StringBuilder();
            v1_4.append("--backToPageHome--");
            v1_4.append(v0_1);
            com.yunke.util.j.d(v1_4.toString());
            kotlin.Unit v7_1 = p7.getPushType();
            com.yunke.helper.script.util.WeworkScriptUtil v0_0 = v7_1.hashCode();
            if (v0_0 == -1331157165) {
                if (!v7_1.equals("message_reply_wechat")) {
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                } else {
                    com.yunke.helper.script.util.WechatScriptUtil.a.h0();
                }
            } else {
                if (v0_0 == -332761416) {
                    if (v7_1.equals("message_reply_ajkm")) {
                        kotlin.Unit v7_6 = com.yunke.helper.script.util.AjkScriptUtil.a.d(p8);
                        if (v7_6 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v7_6;
                        }
                    }
                } else {
                    if ((v0_0 == 960547027) && (v7_1.equals("message_reply_qw"))) {
                        kotlin.Unit v7_9 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, p8, 3, 0);
                        if (v7_9 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v7_9;
                        }
                    }
                }
            }
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.util.j.d("--backToPageHome--By.back()");
            com.yunke.rpa.api.By.a.f();
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object c(java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        Boolean v2_1 = this.f(p2);
        if (v2_1.isEmpty()) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return com.yunke.helper.ui.task.TaskDataUtils.a.l(v2_1, p3);
        }
    }

    public final Object d(java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        kotlin.Pair v2_1 = this.f(p2);
        if (v2_1.isEmpty()) {
            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1), new java.util.ArrayList());
        } else {
            return com.yunke.helper.ui.task.TaskDataUtils.a.m(v2_1, p3);
        }
    }

    public final String e(String p9)
    {
        if ((p9 != null) && (p9.length() != 0)) {
            String v9_4 = kotlin.text.StringsKt.substringAfterLast$default(((String) kotlin.text.StringsKt.split$default(p9, new String[] {"?"}), 0, 0, 6, 0).get(0)), "/", 0, 2, 0);
            if ((v9_4.length() <= 0) || (!kotlin.text.StringsKt.contains$default(v9_4, ".", 0, 2, 0))) {
                long v2_4 = System.currentTimeMillis();
                String v9_6 = new StringBuilder();
                v9_6.append("文件_");
                v9_6.append(v2_4);
                return v9_6.toString();
            } else {
                return v9_4;
            }
        } else {
            return "未知文件";
        }
    }

    public final java.util.ArrayList f(java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "msgContentList");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v10_1 = p10.iterator();
        while (v10_1.hasNext()) {
            String v1_2 = ((com.yunke.repository.db.model.MsgContent) v10_1.next());
            String v2_1 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a;
            String v3_4 = v2_1.g(v1_2.getAnswerType().toString());
            if (v3_4.length() > 0) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getAnswerType(), "4")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getAnswerType(), "5"))) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getAnswerType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getAnswerType(), "3"))) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getAnswerType(), "6")) {
                            String v2_11;
                            if (!android.text.TextUtils.isEmpty(v1_2.getAnswer())) {
                                v2_11 = v1_2.getAnswer();
                            } else {
                                v2_11 = v1_2.getFile_url();
                            }
                            v0_2.add(new com.yunke.common.net.entity.DownloadModel(v2_11, v3_4, "", "money_material"));
                            String v3_6 = com.yunke.helper.script.Script.a.n();
                            String v1_6 = v1_2.getAnswerType();
                            StringBuilder v6_14 = new StringBuilder();
                            v6_14.append("下载实体图片视频，fileUrl=");
                            v6_14.append(v2_11);
                            v6_14.append("，answerType=");
                            v6_14.append(v1_6);
                            com.yunke.util.j.a(v3_6, v6_14.toString());
                        }
                    } else {
                        String v2_14;
                        if (!android.text.TextUtils.isEmpty(v1_2.getAnswer())) {
                            v2_14 = v1_2.getAnswer();
                        } else {
                            v2_14 = v1_2.getFile_url();
                        }
                        v0_2.add(new com.yunke.common.net.entity.DownloadModel(v2_14, v3_4));
                        String v3_8 = com.yunke.helper.script.Script.a.n();
                        String v1_8 = v1_2.getAnswerType();
                        StringBuilder v6_1 = new StringBuilder();
                        v6_1.append("下载实体图片视频，fileUrl=");
                        v6_1.append(v2_14);
                        v6_1.append("，answerType=");
                        v6_1.append(v1_8);
                        com.yunke.util.j.a(v3_8, v6_1.toString());
                    }
                } else {
                    String v4_2;
                    if (!android.text.TextUtils.isEmpty(v1_2.getAnswer())) {
                        v4_2 = v1_2.getAnswer();
                    } else {
                        v4_2 = v1_2.getFile_url();
                    }
                    String v2_0;
                    if (!android.text.TextUtils.isEmpty(v1_2.getRemark())) {
                        v2_0 = v1_2.getRemark();
                    } else {
                        v2_0 = v2_1.e(v4_2);
                    }
                    v0_2.add(new com.yunke.common.net.entity.DownloadModel(v4_2, v3_4, v2_0));
                    String v3_1 = com.yunke.helper.script.Script.a.n();
                    String v1_3 = v1_2.getAnswerType();
                    StringBuilder v6_7 = new StringBuilder();
                    v6_7.append("下载实体fileName");
                    v6_7.append(v2_0);
                    v6_7.append("，fileUrl=");
                    v6_7.append(v4_2);
                    v6_7.append("，answerType=");
                    v6_7.append(v1_3);
                    com.yunke.util.j.a(v3_1, v6_7.toString());
                }
            }
        }
        return v0_2;
    }

    public final Object h(com.yunke.repository.db.table.AggregateChatModel p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.aggregateChat.AggregateChatScript$a(p4, 0), p5);
    }

    public final Object i(com.yunke.repository.db.table.AggregateChatModel p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.script.aggregateChat.AggregateChatScript$b v0_2;
        if (!(p10 instanceof com.yunke.helper.script.aggregateChat.AggregateChatScript$b)) {
            v0_2 = new com.yunke.helper.script.aggregateChat.AggregateChatScript$b(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript$b) p10);
            Object v1_2 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript$b) p10).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.AggregateChatScript$b) p10).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.AggregateChatScript v2_6;
        String v10_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aggregateChat.AggregateChatScript v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            String v10_3 = com.yunke.helper.script.Script.a.n();
            com.yunke.helper.script.aggregateChat.AggregateChatScript v2_2 = com.yunke.util.GsonUtils.a.d(p9);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("---startAggregateChat---");
            v6_1.append(v2_2);
            com.yunke.util.j.c(v10_3, v6_1.toString());
            String v10_4 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.script.aggregateChat.AggregateChatScript v2_5 = new com.yunke.helper.script.aggregateChat.AggregateChatScript$c(p9, 0);
            v0_2.a = this;
            v0_2.b = p9;
            v0_2.e = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v10_4, v2_5, v0_2) != v1_1) {
                v2_6 = this;
                if (!android.text.TextUtils.isEmpty(p9.getUserWxId())) {
                    String v10_8 = p9.getUserWxId();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_8);
                    com.yunke.helper.script.aggregateChat.AggregateChatScript.d = v10_8;
                    String v10_10 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v6_3 = new StringBuilder();
                    v6_3.append("message_reply_qw查询3---");
                    v6_3.append(com.yunke.helper.script.aggregateChat.AggregateChatScript.d);
                    com.yunke.util.j.a(v10_10, v6_3.toString());
                }
                v0_2.a = v2_6;
                v0_2.b = 0;
                v0_2.e = 2;
                if (v2_6.j(p9, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((com.yunke.repository.db.table.AggregateChatModel) v0_2.b);
                v2_6 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        com.yunke.helper.script.aggregateChat.AggregateChatScript.c = 0;
        return "";
    }

    public final Object j(com.yunke.repository.db.table.AggregateChatModel p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.aggregateChat.AggregateChatScript$d)) {
            v0_3 = new com.yunke.helper.script.aggregateChat.AggregateChatScript$d(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript$d) p15);
            com.yunke.helper.script.aggregateChat.AggregateChatScript v1_8 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript$d) p15).e;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aggregateChat.AggregateChatScript$d) p15).e = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.script.aggregateChat.AggregateChatScript$d v7 = v0_3;
        int v2_18;
        Object v14_29;
        com.yunke.repository.db.table.AggregateChatModel v15_12;
        com.yunke.helper.script.aggregateChat.AggregateChatScript v1_1;
        com.yunke.repository.db.table.AggregateChatModel v15_16;
        com.yunke.repository.db.table.AggregateChatModel v15_5 = v7.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_5);
                com.yunke.repository.db.table.AggregateChatModel v15_21 = com.yunke.helper.script.Script.a;
                com.yunke.helper.script.aggregateChat.AggregateChatScript v1_11 = v15_21.n();
                int v3_8 = com.yunke.util.GsonUtils.a.d(p14);
                int v4_6 = new StringBuilder();
                v4_6.append("当前执行的对象：");
                v4_6.append(v3_8);
                com.yunke.util.j.c(v1_11, v4_6.toString());
                if (com.yunke.helper.script.aggregateChat.AggregateChatScript.c == null) {
                    com.yunke.helper.script.aggregateChat.AggregateChatScript.c = p14;
                    com.yunke.util.j.c(v15_21.n(), "---previousModel == null--赋值");
                }
                if (p14 == null) {
                    com.yunke.util.j.a("AutoTaskQueueService", "scrollUnlockDevice----111121213213121222");
                    com.yunke.common.utils.b0.q("key_old_task", -1);
                    v7.e = 12;
                    if (this.b(0, v7) != v0_1) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        return v0_1;
                    }
                } else {
                    com.yunke.repository.db.table.AggregateChatModel v15_23 = p14.getMsgContentList();
                    if ((v15_23 != null) && (!v15_23.isEmpty())) {
                        com.yunke.repository.db.table.AggregateChatModel v15_25 = p14.getMsgContentList();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v15_25);
                        v7.a = this;
                        v7.b = p14;
                        v7.e = 1;
                        v15_5 = this.d(v15_25, v7);
                        if (v15_5 != v0_1) {
                            v1_1 = this;
                            com.yunke.repository.db.table.AggregateChatModel v15_1 = ((kotlin.Pair) v15_5);
                            com.yunke.repository.db.table.AggregateChatModel v15_3 = ((java.util.ArrayList) v15_1.component2());
                            if (!((Boolean) v15_1.component1()).booleanValue()) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---素材下载失败---");
                                int v3_0 = String.valueOf(p14.getId());
                                Integer v5_0 = p14.getFriendType();
                                v7.a = v1_1;
                                v7.b = p14;
                                v7.e = 7;
                                if (v1_1.k(0, v3_0, 5, v5_0, p14, v7) == v0_1) {
                                    return v0_1;
                                }
                            } else {
                                Object v14_10 = com.yunke.helper.script.Script.a.n();
                                int v3_2 = com.yunke.util.GsonUtils.a.d(v15_3);
                                int v4_2 = new StringBuilder();
                                v4_2.append("---素材下载成功，去执行---");
                                v4_2.append(v3_2);
                                com.yunke.util.j.c(v14_10, v4_2.toString());
                                Object v14_11 = p14.getWechatType();
                                if ((v14_11 == null) || (v14_11.intValue() != 1)) {
                                    Object v14_15 = p14.getWechatType();
                                    if ((v14_15 == null) || (v14_15.intValue() != 3)) {
                                        Object v14_19 = p14.getWechatType();
                                        if ((v14_19 == null) || (v14_19.intValue() != 4)) {
                                            Object v14_23 = p14.getWechatType();
                                            if ((v14_23 == null) || (v14_23.intValue() != 5)) {
                                                com.yunke.repository.db.table.AggregateChatModel v15_11;
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.aggregateChat.AggregateChatScript.c, p14)) {
                                                    v15_11 = com.yunke.helper.script.aggregateChat.AggregateChatScript.c;
                                                } else {
                                                    v15_11 = 0;
                                                }
                                                v7.a = v1_1;
                                                v7.b = p14;
                                                v7.e = 6;
                                                if (com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.p(p14, v15_11, v7) == v0_1) {
                                                    return v0_1;
                                                }
                                            } else {
                                                int v2_13;
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.aggregateChat.AggregateChatScript.c, p14)) {
                                                    v2_13 = com.yunke.helper.script.aggregateChat.AggregateChatScript.c;
                                                } else {
                                                    v2_13 = 0;
                                                }
                                                v7.a = v1_1;
                                                v7.b = p14;
                                                v7.e = 5;
                                                if (com.yunke.helper.script.aggregateChat.AjkAggregateChat.a.c(p14, v2_13, v7) == v0_1) {
                                                    return v0_1;
                                                }
                                            }
                                        } else {
                                            int v2_9;
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.aggregateChat.AggregateChatScript.c, p14)) {
                                                v2_9 = com.yunke.helper.script.aggregateChat.AggregateChatScript.c;
                                            } else {
                                                v2_9 = 0;
                                            }
                                            v7.a = v1_1;
                                            v7.b = p14;
                                            v7.e = 4;
                                            if (com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat.a.D(p14, v2_9, v7) == v0_1) {
                                                return v0_1;
                                            }
                                        }
                                    } else {
                                        int v2_6;
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.aggregateChat.AggregateChatScript.c, p14)) {
                                            v2_6 = com.yunke.helper.script.aggregateChat.AggregateChatScript.c;
                                        } else {
                                            v2_6 = 0;
                                        }
                                        v7.a = v1_1;
                                        v7.b = p14;
                                        v7.e = 3;
                                        if (com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat.a.f(p14, v2_6, v7) == v0_1) {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    int v2_3;
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.aggregateChat.AggregateChatScript.c, p14)) {
                                        v2_3 = com.yunke.helper.script.aggregateChat.AggregateChatScript.c;
                                    } else {
                                        v2_3 = 0;
                                    }
                                    v7.a = v1_1;
                                    v7.b = p14;
                                    v7.e = 2;
                                    if (com.yunke.helper.script.aggregateChat.WechatAggregateChat.a.l(p14, v2_3, v15_3, v7) == v0_1) {
                                        return v0_1;
                                    }
                                }
                            }
                            v14_29 = p14;
                            v15_12 = v1_1;
                            v7.a = v15_12;
                            v7.b = v14_29;
                            v7.e = 9;
                            int v2_17 = v15_12.h(v14_29, v7);
                            if (v2_17 != v0_1) {
                                v2_18 = v15_12;
                                v15_5 = v2_17;
                                com.yunke.repository.db.table.AggregateChatModel v15_15 = ((com.yunke.repository.db.table.AggregateChatModel) v15_5);
                                if (v15_15 == null) {
                                    v15_16 = 0;
                                    if (v15_16 != null) {
                                    } else {
                                        com.yunke.util.j.a("AutoTaskQueueService", "scrollUnlockDevice---111121213213121");
                                        com.yunke.common.utils.b0.q("key_old_task", -1);
                                        v7.a = 0;
                                        v7.b = 0;
                                        v7.e = 11;
                                        if (v2_18.b(v14_29, v7) != v0_1) {
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    com.yunke.helper.script.aggregateChat.AggregateChatScript.c = v14_29;
                                    v7.a = v2_18;
                                    v7.b = v14_29;
                                    v7.e = 10;
                                    if (com.yunke.helper.script.aggregateChat.AggregateChatScript.a.j(v15_15, v7) != v0_1) {
                                        v15_16 = kotlin.Unit.INSTANCE;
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
                        int v3_5 = String.valueOf(p14.getId());
                        Integer v5_2 = p14.getFriendType();
                        v7.a = this;
                        v7.b = p14;
                        v7.e = 8;
                        if (this.k(0, v3_5, 4, v5_2, p14, v7) != v0_1) {
                            v15_12 = this;
                            v14_29 = p14;
                        } else {
                            return v0_1;
                        }
                    }
                }
            case 1:
                p14 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v1_1 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                v14_29 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                v1_1 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 9:
                v14_29 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                com.yunke.helper.script.aggregateChat.AggregateChatScript v1_7 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                v2_18 = v1_7;
                break;
            case 10:
                v14_29 = ((com.yunke.repository.db.table.AggregateChatModel) v7.b);
                com.yunke.helper.script.aggregateChat.AggregateChatScript v1_5 = ((com.yunke.helper.script.aggregateChat.AggregateChatScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                v2_18 = v1_5;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v15_5);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object k(int p7, String p8, int p9, Integer p10, com.yunke.repository.db.table.AggregateChatModel p11, kotlin.coroutines.Continuation p12)
    {
        kotlin.Unit v7_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.aggregateChat.AggregateChatScript$f(p11, p9, p8, p7, 0), p12);
        if (v7_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v7_1;
        }
    }

    public final Object l(int p8, String p9, int p10, Integer p11, kotlin.coroutines.Continuation p12)
    {
        kotlin.Unit v8_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.aggregateChat.AggregateChatScript$e(p11, p9, p8, p10, 0), p12);
        if (v8_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v8_1;
        }
    }
}
