package com.yunke.helper.script.wechat;
public final class WechatWindowSearchSendMessageScript {
    public static final com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript a;
    private static int b;
    private static boolean c;
    private static com.yunke.common.net.entity.AutoReplyCountEntity d;
    private static int e;
    private static int f;
    private static final int g;
    public static final int h;

    static WechatWindowSearchSendMessageScript()
    {
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.a = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript();
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.b = -1;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.f = 5;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.g = 3600000;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.h = 8;
        return;
    }

    private WechatWindowSearchSendMessageScript()
    {
        return;
    }

    public static final synthetic int a()
    {
        return com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.f;
    }

    public static final synthetic int b()
    {
        return com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.b;
    }

    public static final synthetic Object c(com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript p0, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.k(p1, p2);
    }

    public static final synthetic boolean d()
    {
        return com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.c;
    }

    public static final synthetic void e(boolean p0)
    {
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.c = p0;
        return;
    }

    public static final synthetic void f(int p0)
    {
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.b = p0;
        return;
    }

    private final Object k(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.common.net.request.AutoReplyMatchingContentBody v13_1 = new com.yunke.common.net.request.AutoReplyMatchingContentBody();
        v13_1.setNickName(p12.getSenderName());
        v13_1.setSource(4);
        v13_1.setAppLocalityId(String.valueOf(System.currentTimeMillis()));
        v13_1.setMsgCount(p12.getMsgCount());
        boolean v1 = "";
        if (!p12.getFuzzyKeywords().isEmpty()) {
            boolean v0_5 = kotlin.collections.CollectionsKt.joinToString$default(p12.getFuzzyKeywords(), ",", 0, 0, 0, 0, 0, 62, 0);
            if (!v0_5) {
                v0_5 = "";
            }
            v13_1.setFuzzyKeywords(v0_5);
        }
        if (!p12.getExactKeywords().isEmpty()) {
            boolean v0_9 = kotlin.collections.CollectionsKt.joinToString$default(p12.getExactKeywords(), ",", 0, 0, 0, 0, 0, 62, 0);
            if (v0_9) {
                v1 = v0_9;
            }
            v13_1.setExactKeywords(v1);
        }
        String v12_1;
        if (!p12.isMatchKeyword()) {
            v12_1 = p12.getDefReplyId();
        } else {
            v12_1 = p12.getReplyId();
        }
        v13_1.setReplyId(v12_1);
        return v13_1;
    }

    public static synthetic Object o(com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript p6, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p7, String p8, com.yunke.common.net.request.AutoReplyMatchingContentBody p9, Boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = Boolean.FALSE;
        }
        return p6.n(p7, p8, p9, p10, p11);
    }

    private final void q()
    {
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.b = -1;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.c = 0;
        return;
    }

    public static synthetic Object t(com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        return p0.s(p1, p2);
    }

    public final Object g(int p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$a(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object h(int p4, String p5, kotlin.coroutines.Continuation p6)
    {
        kotlinx.coroutines.CoroutineDispatcher v0_1 = com.yunke.login.l0.C().companyCode;
        if ((v0_1 != null) && (v0_1.length() != 0)) {
            return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$getFriendInfo$2(p5, p4, 0), p6);
        } else {
            return "";
        }
    }

    public final Object i(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p26, com.yunke.common.net.request.AutoReplyMatchingContentBody p27, kotlin.coroutines.Continuation p28)
    {
        String v2_1;
        if (!(p28 instanceof com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b(this, p28);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b) p28);
            Object v3_24 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b) p28).i;
            if ((v3_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b) p28).i = (v3_24 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v6_0 = v2_1;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_15;
        String v7_5;
        String v12_3;
        Object v3_3;
        String v1_3;
        String v1_1;
        java.util.List v4_10;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_4;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_2;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_17;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_14;
        String v7_8;
        String v12_9;
        java.util.List v4_5;
        java.util.List v4_13;
        int v14_0;
        com.yunke.helper.utils.WindowConsoleLogUtils v18;
        int v15_0;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_5;
        Object v3_11;
        String v1_8;
        Object v3_15;
        java.util.List v4_2;
        int v9_5;
        java.util.List v11_2;
        String v7_13;
        Object v3_7;
        java.util.List v4_31;
        int v10_3;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_9;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_12;
        Object v3_9;
        java.util.List v4_32;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v13_0;
        Object v3_12;
        String v7_1;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_1;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_21;
        Object v3_0;
        String v1_2 = v6_0.g;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v17 = "";
        switch (v6_0.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_3 = p26.isCloneApp();
                String v1_4 = p26.getSenderName();
                if (v1_4 != null) {
                    v5_4 = v1_4;
                } else {
                    v5_4 = "";
                }
                if (com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.b == -1) {
                    v1_3 = p26;
                    v7_5 = p27;
                } else {
                    com.yunke.rpa.api.By.a.U();
                    v6_0.a = this;
                    v1_3 = p26;
                    v6_0.b = p26;
                    v7_5 = p27;
                    v6_0.c = p27;
                    v6_0.d = v5_4;
                    v6_0.f = v3_3;
                    v6_0.i = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) == v2_2) {
                    }
                }
                v12_3 = this;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在查找好友信息");
                v6_0.a = v12_3;
                v6_0.b = v1_3;
                v6_0.c = v7_5;
                v6_0.d = v5_4;
                v6_0.f = v3_3;
                v6_0.i = 2;
                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_12 = v12_3.h(v3_3, v5_4, v6_0);
                if (v8_12 != v2_2) {
                    v8_5 = v1_3;
                    v1_2 = v8_12;
                    v1_1 = ((String) v1_2);
                    java.util.List v4_7 = com.yunke.common.utils.b0.b("key_wxid_search", 1);
                    com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v13_4 = com.yunke.helper.script.Script.a.n();
                    int v14_2 = new StringBuilder();
                    v14_2.append("----wxid---");
                    v14_2.append(v1_1);
                    v14_2.append("----boolean--");
                    v14_2.append(v4_7);
                    com.yunke.util.j.c(v13_4, v14_2.toString());
                    com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v13_5 = kotlinx.coroutines.Dispatchers.getMain();
                    int v14_5 = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$c(v4_7, v1_1, v3_3, 0);
                    v6_0.a = v12_3;
                    v6_0.b = v8_5;
                    v6_0.c = v7_5;
                    v6_0.d = v5_4;
                    v6_0.e = v1_1;
                    v6_0.f = v3_3;
                    v6_0.i = 3;
                    if (kotlinx.coroutines.BuildersKt.withContext(v13_5, v14_5, v6_0) != v2_2) {
                        v4_5 = v3_3;
                        v13_0 = v7_5;
                        v14_0 = v8_5;
                        v15_0 = v12_3;
                        String v12_5 = v5_4;
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("成功进入微信，准备查找好友");
                        if (v1_1.length() != 0) {
                            v1_8 = 0;
                            v3_7 = v4_5;
                            v4_10 = v12_5;
                            v7_8 = v14_0;
                            v6_0.a = v15_0;
                            v6_0.b = v7_8;
                            v6_0.c = v13_0;
                            v6_0.d = v4_10;
                            v6_0.e = v1_8;
                            v6_0.f = v3_7;
                            v6_0.i = 6;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                v5_12 = v13_0;
                                v8_17 = v15_0;
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查找是否已回复");
                                v6_0.a = v8_17;
                                v6_0.b = v7_8;
                                v6_0.c = v5_12;
                                v6_0.d = v4_10;
                                v6_0.f = v3_7;
                                v6_0.i = 7;
                                v9_5 = com.yunke.helper.script.util.WechatScriptUtil.a.c0(v6_0);
                                if (v9_5 != v2_2) {
                                    v10_3 = v3_7;
                                    v11_2 = v4_10;
                                    v12_9 = v7_8;
                                    v3_15 = v8_17;
                                    String v7_11 = v5_12;
                                    if (!((Boolean) v9_5).booleanValue()) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备回复消息");
                                        if (!v12_9.isMatchKeyword()) {
                                            java.util.List v4_19 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.e;
                                            if (v4_19 <= null) {
                                                v4_19 = 0;
                                            }
                                            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_18;
                                            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_16 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                            if (v5_16 == null) {
                                                v5_18 = v1_8;
                                            } else {
                                                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_17 = v5_16.getDefaultReply();
                                                if (v5_17 == null) {
                                                } else {
                                                    v5_18 = v5_17.getMsgs();
                                                }
                                            }
                                            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_20;
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_18);
                                            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_18 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                            if (v8_18 == null) {
                                                v8_20 = v1_8;
                                            } else {
                                                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_19 = v8_18.getDefaultReply();
                                                if (v8_19 == null) {
                                                } else {
                                                    v8_20 = v8_19.getSuffix();
                                                }
                                            }
                                            if (v8_20 != null) {
                                                v17 = v8_20;
                                            }
                                            v6_0.a = v12_9;
                                            v6_0.b = v7_11;
                                            v6_0.c = v11_2;
                                            v6_0.d = v1_8;
                                            v6_0.f = v10_3;
                                            v6_0.i = 9;
                                            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_23 = v6_0;
                                            v6_0 = v8_23;
                                            if (v3_15.r(v4_19, v5_18, v17, v7_11, v8_23) == v2_2) {
                                            }
                                        } else {
                                            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_19;
                                            java.util.List v4_20 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                            if (v4_20 == null) {
                                                v5_19 = v1_8;
                                            } else {
                                                java.util.List v4_21 = v4_20.getCustomReply();
                                                if (v4_21 == null) {
                                                } else {
                                                    v5_19 = v4_21.getMsgs();
                                                }
                                            }
                                            java.util.List v4_25;
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_19);
                                            java.util.List v4_23 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                            if (v4_23 == null) {
                                                v4_25 = v1_8;
                                            } else {
                                                java.util.List v4_24 = v4_23.getCustomReply();
                                                if (v4_24 == null) {
                                                } else {
                                                    v4_25 = v4_24.getSuffix();
                                                }
                                            }
                                            if (v4_25 != null) {
                                                v17 = v4_25;
                                            }
                                            v6_0.a = v12_9;
                                            v6_0.b = v7_11;
                                            v6_0.c = v11_2;
                                            v6_0.d = v1_8;
                                            v6_0.f = v10_3;
                                            v6_0.i = 8;
                                            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_24 = v6_0;
                                            v6_0 = v8_24;
                                            if (v3_15.r(0, v5_19, v17, v7_11, v8_24) == v2_2) {
                                            }
                                        }
                                        v5_14 = v7_11;
                                        v3_12 = v10_3;
                                        v4_13 = v11_2;
                                        v7_13 = v12_9;
                                        if (!com.yunke.helper.script.util.WechatChattingManager.a.y(v4_13)) {
                                            java.util.List v11_3;
                                            int v9_9;
                                            v7_13.setSenderName(v4_13);
                                            v5_14.setNickName(v4_13);
                                            if (!v7_13.isMatchKeyword()) {
                                                int v9_8 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                                if (v9_8 == 0) {
                                                    v11_3 = v1_8;
                                                } else {
                                                    v9_9 = v9_8.getDefaultReply();
                                                    if (v9_9 == 0) {
                                                    } else {
                                                        v11_3 = v9_9.getMsgs();
                                                    }
                                                }
                                            } else {
                                                int v9_10 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                                if (v9_10 == 0) {
                                                } else {
                                                    v9_9 = v9_10.getCustomReply();
                                                    if (v9_9 == 0) {
                                                    }
                                                }
                                            }
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v11_3);
                                            v6_0.a = v7_13;
                                            v6_0.b = v5_14;
                                            v6_0.c = v4_13;
                                            v6_0.f = v3_12;
                                            v6_0.i = 11;
                                            v8_21 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getXcxSendListFromAuto(v11_3, v6_0);
                                            if (v8_21 != v2_2) {
                                                java.util.List v11_4 = v3_12;
                                                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_29 = ((java.util.List) v8_21);
                                                if ((v8_29.isEmpty()) || (android.text.TextUtils.isEmpty(v4_13))) {
                                                    v4_32 = v11_4;
                                                    v6_0.a = v1_8;
                                                    v6_0.b = v1_8;
                                                    v6_0.c = v1_8;
                                                    v6_0.i = 13;
                                                    if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v4_32, 0, v6_0, 2, 0) != v2_2) {
                                                        return v1_8;
                                                    } else {
                                                    }
                                                } else {
                                                    v6_0.a = v4_13;
                                                    v6_0.b = v1_8;
                                                    v6_0.c = v1_8;
                                                    v6_0.f = v11_4;
                                                    v6_0.i = 12;
                                                    com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v13_8 = v6_0;
                                                    v6_0 = v13_8;
                                                    if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.saveXcxSendTask$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, v4_13, v8_29, 0, v7_13, v5_14, 0, 0, v11_4, "OTHER_AUTO_MESSAGE", v13_8, 100, 0) != v2_2) {
                                                        v3_9 = v11_4;
                                                        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_24 = com.yunke.helper.script.Script.a.n();
                                                        String v7_15 = new StringBuilder();
                                                        v7_15.append("发送名称");
                                                        v7_15.append(v4_13);
                                                        com.yunke.util.j.a(v5_24, v7_15.toString());
                                                        v4_32 = v3_9;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                            v6_0.a = v7_13;
                                            v6_0.b = v5_14;
                                            v6_0.c = v1_8;
                                            v6_0.f = v3_12;
                                            v6_0.i = 10;
                                            v4_31 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.getName(v6_0);
                                            if (v4_31 != v2_2) {
                                                v4_13 = ((String) v4_31);
                                            } else {
                                            }
                                        }
                                    } else {
                                        return "当前内容已回复";
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            v6_0.a = v15_0;
                            v6_0.b = v14_0;
                            v6_0.c = v13_0;
                            v6_0.d = v12_5;
                            v6_0.e = 0;
                            v6_0.f = v4_5;
                            v6_0.i = 4;
                            v1_2 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v4_5, 0, v6_0, 2, 0);
                            if (v1_2 != v2_2) {
                                v3_0 = v4_5;
                                v5_2 = v12_5;
                                v4_2 = v13_0;
                                v7_1 = v14_0;
                                v8_1 = v15_0;
                                if (((Boolean) v1_2).booleanValue()) {
                                    v6_0.a = v8_1;
                                    v6_0.b = v7_1;
                                    v6_0.c = v4_2;
                                    v6_0.d = v5_2;
                                    v6_0.f = v3_0;
                                    v6_0.i = 5;
                                    boolean v20 = v4_2;
                                    void v21 = v8_1;
                                    int v23 = v7_1;
                                    int v14_7 = v6_0;
                                    v18 = v3_0;
                                    v1_8 = 0;
                                    v3_11 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, "", v5_2, v5_2, "", "", 0, 1, 0, 0, 0, v14_7, 896, 0);
                                    v6_0 = v14_7;
                                    if (v3_11 != v2_2) {
                                        v4_10 = v5_2;
                                        v5_9 = v20;
                                        v8_15 = v21;
                                        v7_8 = v23;
                                        if (((Boolean) v3_11).booleanValue()) {
                                            v13_0 = v5_9;
                                            v15_0 = v8_15;
                                            v3_7 = v18;
                                        } else {
                                            return "搜索好友失败";
                                        }
                                    } else {
                                    }
                                } else {
                                    v8_1.q();
                                    return "进入微信失败";
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v3_3 = v6_0.f;
                v5_4 = ((String) v6_0.d);
                v7_5 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.c);
                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_7 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.b);
                v12_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_3 = v8_7;
                break;
            case 2:
                v3_3 = v6_0.f;
                v5_4 = ((String) v6_0.d);
                v7_5 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.c);
                v8_5 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.b);
                v12_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                Object v3_1 = v6_0.f;
                java.util.List v4_4 = ((String) v6_0.e);
                v5_4 = ((String) v6_0.d);
                String v7_3 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.c);
                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_3 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.b);
                String v12_1 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v4_4;
                v13_0 = v7_3;
                v14_0 = v8_3;
                v15_0 = v12_1;
                v4_5 = v3_1;
                break;
            case 4:
                v3_0 = v6_0.f;
                java.util.List v4_1 = ((String) v6_0.d);
                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_1 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.c);
                v7_1 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v5_2 = v4_1;
                v4_2 = v5_1;
                break;
            case 5:
                Object v3_26 = v6_0.f;
                v4_10 = ((String) v6_0.d);
                v5_9 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.c);
                v7_8 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.b);
                v8_15 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v18 = v3_26;
                v3_11 = v1_2;
                v1_8 = 0;
                break;
            case 6:
                v3_7 = v6_0.f;
                v4_10 = ((String) v6_0.d);
                v5_12 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.c);
                v7_8 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.b);
                v8_17 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_8 = 0;
                break;
            case 7:
                Object v3_25 = v6_0.f;
                java.util.List v4_36 = ((String) v6_0.d);
                v5_12 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.c);
                String v7_19 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.b);
                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v8_34 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_5 = v1_2;
                v1_8 = 0;
                v10_3 = v3_25;
                v12_9 = v7_19;
                v3_15 = v8_34;
                v11_2 = v4_36;
                break;
            case 8:
            case 9:
                v3_12 = v6_0.f;
                v4_13 = ((String) v6_0.c);
                v5_14 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.b);
                v7_13 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_8 = 0;
                break;
            case 10:
                v3_12 = v6_0.f;
                java.util.List v4_29 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.b);
                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$b v5_21 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_13 = v5_21;
                v5_14 = v4_29;
                v4_31 = v1_2;
                v1_8 = 0;
                break;
            case 11:
                v3_12 = v6_0.f;
                v4_13 = ((String) v6_0.c);
                v5_14 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6_0.b);
                v7_13 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v8_21 = v1_2;
                v1_8 = 0;
                break;
            case 12:
                v3_9 = v6_0.f;
                v4_13 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_8 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_8 = 0;
                return v1_8;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object j(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$d(0), p4);
    }

    public final Object l(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$e)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$e(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$e) p11);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$e) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$e) p11).e = (v1_2 - -2147483648);
            }
        }
        java.util.List v2_5;
        Object v11_20;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript v7_3;
        Object v11_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_4 = v0_3.e;
        if (v2_4 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v2_5 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getWindowsReplyEntity();
            if (v2_5 != null) {
                Object v11_9;
                Object v11_10;
                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d = v2_5;
                if (v2_5.getCustomReply() == null) {
                    if (v2_5.getDefaultReply() == null) {
                        v11_9 = 5;
                    } else {
                        v11_10 = v2_5.getDefaultReply();
                        v11_9 = v11_10.getIntervalTime();
                    }
                } else {
                    v11_10 = v2_5.getCustomReply();
                }
                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.f = v11_9;
                if (v2_5.getDefaultReply() != null) {
                    Object v11_13 = v2_5.getDefaultReply().getMsgs();
                    if ((v11_13 != null) && (!v11_13.isEmpty())) {
                        Object v11_16 = v2_5.getDefaultReply().getMsgs();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_16, "entity.defaultReply.msgs");
                        Object v11_19 = ((java.util.List) this.m(v11_16).getSecond());
                        v0_3.a = this;
                        v0_3.b = v2_5;
                        v0_3.e = 1;
                        v11_1 = com.yunke.helper.script.util.WechatScriptUtil.a.x(v11_19, 1, v0_3);
                        if (v11_1 != v1_1) {
                            v7_3 = this;
                            if (((Boolean) v11_1).booleanValue()) {
                                v11_20 = 0;
                                if (v2_5.getCustomReply() != null) {
                                    com.yunke.helper.script.util.WechatScriptUtil v8_6 = v2_5.getCustomReply().getMsgs();
                                    if ((v8_6 != null) && (!v8_6.isEmpty())) {
                                        java.util.List v2_0 = v2_5.getCustomReply().getMsgs();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "entity.customReply.msgs");
                                        java.util.List v2_1 = v7_3.m(v2_0);
                                        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.e = ((Number) v2_1.getFirst()).intValue();
                                        com.yunke.helper.script.util.WechatScriptUtil v8_1 = new StringBuilder();
                                        v8_1.append("---defMaterialIndex--");
                                        v8_1.append(com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.e);
                                        com.yunke.util.LogUtils.a.c(v8_1.toString());
                                        java.util.List v2_3 = ((java.util.List) v2_1.getSecond());
                                        v0_3.a = 0;
                                        v0_3.b = 0;
                                        v0_3.e = 2;
                                        v11_1 = com.yunke.helper.script.util.WechatScriptUtil.a.x(v2_3, v11_20, v0_3);
                                        if (v11_1 != v1_1) {
                                            if (!((Boolean) v11_1).booleanValue()) {
                                                return "素材下载失败";
                                            }
                                            return 0;
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                }
                                com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.e = 0;
                            } else {
                                return "素材下载失败";
                            }
                            return 0;
                        }
                    }
                }
                v11_20 = 1;
                v7_3 = this;
            } else {
                return "执行对象为空";
            }
        } else {
            if (v2_4 == 1) {
                v2_5 = ((com.yunke.common.net.entity.AutoReplyCountEntity) v0_3.b);
                v7_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_4 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        return 0;
    }

    public final kotlin.Pair m(java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "src");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        kotlin.Pair v11_3 = p11.iterator();
        int v1_1 = 0;
        while (v11_3.hasNext()) {
            com.yunke.common.net.entity.AutoReplyMsgsEntity v2_1 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v11_3.next());
            if ((v2_1.getType() == 2) || (v2_1.getType() == 3)) {
                v1_1++;
            }
            String v4_3 = String.valueOf(v2_1.getType());
            String v5 = v2_1.getTitle();
            if (v5 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "it.title ?: \"\"");
            } else {
                v5 = "";
            }
            String v7_1 = v2_1.getCover();
            if (v7_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "it.cover ?: \"\"");
            } else {
                v7_1 = "";
            }
            String v8_1 = v2_1.getContent();
            if (v8_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "it.content ?: \"\"");
            } else {
                v8_1 = "";
            }
            v0_2.add(new com.yunke.repository.model.BtyxPhraseryMsgs(v4_3, v5, v7_1, "", v8_1, v2_1.getDesc()));
        }
        return new kotlin.Pair(Integer.valueOf(v1_1), v0_2);
    }

    public final Object n(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p3, String p4, com.yunke.common.net.request.AutoReplyMatchingContentBody p5, Boolean p6, kotlin.coroutines.Continuation p7)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$pushLog$2(p5, p4, p6, 0), p7);
    }

    public final Object p(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p8, String p9, com.yunke.common.net.request.AutoReplyMatchingContentBody p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$f)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$f(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$f) p11);
            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript v1_5 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$f) p11).g;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$f) p11).g = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript v1_6;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$f v6 = v0_3;
        Object v11_1 = v6.e;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript v1_1 = v6.g;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Object v11_3 = com.yunke.helper.script.Script.a.n();
            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript v1_3 = new StringBuilder();
            v1_3.append("---pushReplyResult---");
            v1_3.append(p9);
            com.yunke.util.j.c(v11_3, v1_3.toString());
            if (kotlin.jvm.internal.Intrinsics.areEqual(p9, "进入微信失败")) {
                this.q();
            }
            Object v11_6 = p8.getId();
            v6.a = this;
            v6.b = p8;
            v6.c = p9;
            v6.d = p10;
            v6.g = 1;
            if (this.g(v11_6, v6) != v0_1) {
                v1_6 = this;
                Boolean v5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                v6.a = 0;
                v6.b = 0;
                v6.c = 0;
                v6.d = 0;
                v6.g = 2;
                if (v1_6.n(p8, p9, p10, v5, v6) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v6.d);
                p9 = ((String) v6.c);
                p8 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v6.b);
                v1_6 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object r(int p31, java.util.List p32, String p33, com.yunke.common.net.request.AutoReplyMatchingContentBody p34, kotlin.coroutines.Continuation p35)
    {
        int v2_1;
        if (!(p35 instanceof com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$g)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$g(this, p35);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$g) p35);
            com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript v3_2 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$g) p35).n;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$g) p35).n = (v3_2 - -2147483648);
            }
        }
        String v0_16;
        String v10_1;
        int v5_12;
        int v7_8;
        int v13_27;
        Object v1_3;
        int v14_15;
        String v9_1;
        int v13_28;
        String v10_21;
        int v2_3;
        Object v1_2;
        int v5_14;
        int v14_16;
        int v2_4;
        String v10_3;
        String v0_13;
        String v10_22;
        String v9_2;
        String v8_6;
        int v13_11;
        int v13_12;
        int v6_11;
        int v2_6;
        int v11_14;
        String v8_9;
        String v15_0;
        int v7_13;
        int v14_1;
        String v10_7;
        int v2_8;
        int v5_0;
        int v7_14;
        String v9_6;
        int v11_35;
        Object v1_21;
        int v5_19;
        int v7_15;
        int v14_3;
        int v5_20;
        int v7_16;
        String v8_13;
        String v0_1;
        int v14_5;
        int v11_1;
        String v0_8;
        String v0_7;
        int v7_0;
        int v13_1;
        Object v1_8;
        int v5_5;
        String v9_11;
        int v11_3;
        int v6_1;
        String v8_16;
        String v9_12;
        int v18_0;
        String v0_5;
        String v10_14;
        int v13_3;
        int v5_7;
        String v10_15;
        String v8_18;
        int v5_8;
        int v29_0;
        String v0_3;
        String v9_15;
        int v11_25;
        String v8_1;
        int v29_1;
        int v7_5;
        String v0_2;
        String v8_2;
        int v11_8;
        int v5_11;
        Object v1_1 = v2_1.l;
        Object v4_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_0 = 10;
        String v15_1 = 1;
        switch (v2_1.n) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                if ((p32 != null) && (!p32.isEmpty())) {
                    Object v1_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p32, 10));
                    int v5_10 = p32.iterator();
                    while (v5_10.hasNext()) {
                        int v7_18 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v5_10.next());
                        String v8_20 = new com.yunke.common.net.request.AutoReplySendMsgsBody();
                        v8_20.setType(v7_18.getType());
                        v8_20.setId(v7_18.getId());
                        String v9_19 = v7_18.getType();
                        if (v9_19 == 1) {
                            int v7_19 = v7_18.getContent();
                            if (v7_19 == 0) {
                                v7_19 = "";
                            }
                            v8_20.setContent(v7_19);
                        } else {
                            if ((v9_19 == 2) || (v9_19 == 3)) {
                                String v9_20 = v7_18.getTitle();
                                if (v9_20 == null) {
                                    v9_20 = v7_18.getCover();
                                    if (v9_20 == null) {
                                        v9_20 = "";
                                    }
                                }
                                v8_20.setContent(v9_20);
                            } else {
                                if (v9_19 == 5) {
                                    String v9_21 = v7_18.getDesc();
                                    if (v9_21 == null) {
                                        v9_21 = v7_18.getTitle();
                                        if (v9_21 == null) {
                                            v9_21 = "";
                                        }
                                    }
                                    v8_20.setContent(v9_21);
                                } else {
                                    int v7_20 = v7_18.getContent();
                                    if (v7_20 == 0) {
                                        v7_20 = "";
                                    }
                                    v8_20.setContent(v7_20);
                                }
                            }
                        }
                        v8_20.setStatus(0);
                        v1_6.add(v8_20);
                    }
                    v5_11 = p34;
                    v7_5 = kotlin.collections.CollectionsKt.toMutableList(v1_6);
                    v9_12 = v2_1;
                    v8_9 = 0;
                    v10_14 = 0;
                    v2_4 = p33;
                    v1_8 = p32;
                    v0_8 = p31;
                    while (v10_14 < v1_8.size()) {
                        if (com.yunke.helper.script.Script.a.v()) {
                            int v11_20 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v1_8.get(v10_14));
                            int v13_13 = v11_20.getType();
                            if (v13_13 == v15_1) {
                                int v29_2 = v15_1;
                                int v18 = 0;
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                int v6_4 = v11_20.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "current.content");
                                v9_12.a = v1_8;
                                v9_12.b = v2_4;
                                v9_12.c = v5_11;
                                v9_12.d = v7_5;
                                v9_12.e = 0;
                                v9_12.f = v10_14;
                                v9_12.g = v0_8;
                                v9_12.h = v8_9;
                                v9_12.n = v29_2;
                                int v6_5 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v6_4, 0, 0, 0, 0, v9_12, 30, 0);
                                if (v6_5 != v4_0) {
                                    v11_14 = v1_8;
                                    v1_1 = v6_5;
                                    v6_1 = v9_12;
                                    v9_11 = v5_11;
                                    v5_8 = v0_8;
                                    v0_5 = v8_9;
                                    ((com.yunke.common.net.request.AutoReplySendMsgsBody) v7_5.get(v0_5)).setStatus(((Boolean) v1_1).booleanValue());
                                    v10_14++;
                                    v8_9 = (v0_5 + 1);
                                    v0_8 = v5_8;
                                    v5_11 = v9_11;
                                    v1_8 = v11_14;
                                    v15_1 = 1;
                                    v9_12 = v6_1;
                                    v6_0 = 10;
                                } else {
                                    return v4_0;
                                }
                            } else {
                                if ((v13_13 == 2) || (v13_13 == 3)) {
                                    v29_1 = v15_1;
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                    int v6_8 = v29_1;
                                    while(true) {
                                        int v11_27 = (v10_14 + v6_8);
                                        if ((v11_27 >= v1_8.size()) || (v6_8 >= 5)) {
                                            break;
                                        }
                                        int v11_29 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v1_8.get(v11_27));
                                        if ((v11_29.getType() != 2) && (v11_29.getType() != 3)) {
                                            break;
                                        }
                                        v6_8++;
                                    }
                                    v9_12.a = v1_8;
                                    v9_12.b = v2_4;
                                    v9_12.c = v5_11;
                                    v9_12.d = v7_5;
                                    v9_12.e = 0;
                                    v9_12.f = v10_14;
                                    v9_12.g = v0_8;
                                    v9_12.h = v8_9;
                                    v9_12.i = v6_8;
                                    v9_12.n = 2;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v9_12) != v4_0) {
                                        v15_0 = v2_4;
                                        v14_3 = v5_11;
                                        v13_11 = v7_5;
                                        v11_8 = v10_14;
                                        v2_3 = v0_8;
                                        v5_7 = v1_8;
                                        v0_3 = v6_8;
                                        v1_3 = v8_9;
                                        v8_6 = v9_12;
                                        v8_6.a = v5_7;
                                        v8_6.b = v15_0;
                                        v8_6.c = v14_3;
                                        v8_6.d = v13_11;
                                        v8_6.f = v11_8;
                                        v8_6.g = v2_3;
                                        v8_6.h = v1_3;
                                        v8_6.i = v0_3;
                                        v8_6.j = 0;
                                        v8_6.n = 3;
                                        v18_0 = 0;
                                        com.yunke.helper.script.util.WechatChattingManager v20_2 = v5_7;
                                        v5_5 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v8_6, 2, 0);
                                        if (v5_5 != v4_0) {
                                            v8_2 = v2_3;
                                            v2_1 = v8_6;
                                            v7_0 = v1_3;
                                            v9_6 = v13_11;
                                            v10_7 = v14_3;
                                            v13_3 = v15_0;
                                            v1_2 = 0;
                                            v14_1 = v20_2;
                                            if (!((Boolean) v5_5).booleanValue()) {
                                                v6_11 = v7_0;
                                                v7_5 = v9_6;
                                                v5_11 = v10_7;
                                                v9_12 = v2_1;
                                                v2_4 = v13_3;
                                                String v10_20 = v18_0;
                                                while (v10_20 < v0_3) {
                                                    String v15_4;
                                                    Object vtmp38 = v7_5.get((v6_11 + v10_20));
                                                    if (v1_2 == null) {
                                                        v15_4 = v18_0;
                                                    } else {
                                                        v15_4 = v29_1;
                                                    }
                                                    ((com.yunke.common.net.request.AutoReplySendMsgsBody) vtmp38).setStatus(v15_4);
                                                    v10_20++;
                                                }
                                                v10_14 = (v11_8 + v0_3);
                                                v0_8 = (v0_3 + v8_2);
                                                v8_9 = (v6_11 + v0_3);
                                                v1_8 = v14_1;
                                                v15_1 = v29_1;
                                            } else {
                                                v2_1.a = v14_1;
                                                v2_1.b = v13_3;
                                                v2_1.c = v10_7;
                                                v2_1.d = v9_6;
                                                v2_1.f = v11_8;
                                                v2_1.g = v8_2;
                                                v2_1.h = v7_0;
                                                v2_1.i = v0_3;
                                                v2_1.n = 4;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v4_0) {
                                                    v2_1.a = v14_1;
                                                    v2_1.b = v13_3;
                                                    v2_1.c = v10_7;
                                                    v2_1.d = v9_6;
                                                    v2_1.f = v11_8;
                                                    v2_1.g = v8_2;
                                                    v2_1.h = v7_0;
                                                    v2_1.i = v0_3;
                                                    v2_1.n = 5;
                                                    int v22_2 = v0_3;
                                                    int v25_2 = v2_1;
                                                    String v21_2 = v8_2;
                                                    v1_1 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v21_2, v22_2, 0, 0, v25_2, 12, 0);
                                                    if (v1_1 != v4_0) {
                                                        v10_3 = v9_6;
                                                        v9_2 = v11_8;
                                                        v11_3 = v10_7;
                                                        v8_2 = v21_2;
                                                        v0_2 = v22_2;
                                                        v2_1 = v25_2;
                                                        Object v1_14 = ((String) v1_1);
                                                        int v5_18 = android.text.TextUtils.isEmpty(v1_14);
                                                        if (v5_18 == 0) {
                                                            int v6_13 = new StringBuilder();
                                                            v6_13.append("----发图片异常----");
                                                            v6_13.append(v1_14);
                                                            com.yunke.util.j.d(v6_13.toString());
                                                        }
                                                        v2_1.a = v14_1;
                                                        v2_1.b = v13_3;
                                                        v2_1.c = v11_3;
                                                        v2_1.d = v10_3;
                                                        v2_1.f = v9_2;
                                                        v2_1.g = v8_2;
                                                        v2_1.h = v7_0;
                                                        v2_1.i = v0_2;
                                                        v2_1.k = v5_18;
                                                        v2_1.n = 6;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v4_0) {
                                                            v0_1 = v5_18;
                                                            v5_0 = v0_2;
                                                            v1_2 = v0_1;
                                                            v0_3 = v5_0;
                                                            v6_11 = v7_0;
                                                            v7_5 = v10_3;
                                                            v5_11 = v11_3;
                                                            v11_8 = v9_2;
                                                        } else {
                                                            return v4_0;
                                                        }
                                                    } else {
                                                        return v4_0;
                                                    }
                                                } else {
                                                    return v4_0;
                                                }
                                            }
                                        } else {
                                            return v4_0;
                                        }
                                    } else {
                                        return v4_0;
                                    }
                                } else {
                                    if (v13_13 == 5) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                        v9_12.a = v1_8;
                                        v9_12.b = v2_4;
                                        v9_12.c = v5_11;
                                        v9_12.d = v7_5;
                                        v9_12.e = v11_20;
                                        v9_12.f = v10_14;
                                        v9_12.g = v0_8;
                                        v9_12.h = v8_9;
                                        v9_12.n = 7;
                                        v29_0 = v15_1;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v9_12) != v4_0) {
                                            v5_19 = v0_8;
                                            v0_16 = v8_9;
                                            v8_1 = v11_20;
                                            v11_1 = v2_4;
                                            v2_1 = v9_12;
                                            v9_1 = v7_5;
                                            v7_14 = v10_14;
                                            v10_1 = v5_11;
                                            v13_1 = v1_8;
                                            v2_1.a = v13_1;
                                            v2_1.b = v11_1;
                                            v2_1.c = v10_1;
                                            v2_1.d = v9_1;
                                            v2_1.e = v8_1;
                                            v2_1.f = v7_14;
                                            v2_1.g = v5_19;
                                            v2_1.h = v0_16;
                                            v2_1.i = 0;
                                            v2_1.n = 8;
                                            int v23_3 = v2_1;
                                            Object v1_20 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v23_3, 2, 0);
                                            if (v1_20 != v4_0) {
                                                v2_8 = v1_20;
                                                v14_15 = v11_1;
                                                v1_21 = 0;
                                                v11_25 = v9_1;
                                                v9_15 = v13_1;
                                                v13_27 = v10_1;
                                                v10_21 = v8_1;
                                                v8_16 = v7_14;
                                                v7_15 = v5_19;
                                                v5_20 = v23_3;
                                                if (!((Boolean) v2_8).booleanValue()) {
                                                    v10_15 = v8_16;
                                                    v8_13 = v9_15;
                                                    v2_4 = v14_15;
                                                    v9_12 = v5_20;
                                                    v5_11 = v13_27;
                                                    v13_12 = v7_15;
                                                } else {
                                                    v5_20.a = v9_15;
                                                    v5_20.b = v14_15;
                                                    v5_20.c = v13_27;
                                                    v5_20.d = v11_25;
                                                    v5_20.e = v10_21;
                                                    v5_20.f = v8_16;
                                                    v5_20.g = v7_15;
                                                    v5_20.h = v0_16;
                                                    v5_20.n = 9;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v5_20) != v4_0) {
                                                        v2_1 = v5_20;
                                                        v5_14 = v7_15;
                                                        v7_16 = v8_16;
                                                        v8_18 = v10_21;
                                                        v10_22 = v11_25;
                                                        v11_35 = v13_27;
                                                        v13_28 = v14_15;
                                                        v14_16 = v9_15;
                                                        String v21_4;
                                                        Object v1_24 = v8_18.getDesc();
                                                        if (v1_24 != null) {
                                                            v21_4 = v1_24;
                                                        } else {
                                                            v21_4 = "";
                                                        }
                                                        v2_1.a = v14_16;
                                                        v2_1.b = v13_28;
                                                        v2_1.c = v11_35;
                                                        v2_1.d = v10_22;
                                                        v2_1.e = 0;
                                                        v2_1.f = v7_16;
                                                        v2_1.g = v5_14;
                                                        v2_1.h = v0_16;
                                                        v2_1.n = v6_0;
                                                        String v26_3 = v2_1;
                                                        v1_1 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v21_4, 0, 0, 0, 0, v26_3, 30, 0);
                                                        if (v1_1 != v4_0) {
                                                            v8_13 = v14_16;
                                                            v2_1 = v26_3;
                                                            v14_5 = v11_35;
                                                            v11_25 = v10_22;
                                                            v10_15 = v7_16;
                                                            v7_13 = v13_28;
                                                            v13_12 = v5_14;
                                                            v5_12 = v0_16;
                                                            v0_13 = ((Boolean) v1_1).booleanValue();
                                                            v2_1.a = v8_13;
                                                            v2_1.b = v7_13;
                                                            v2_1.c = v14_5;
                                                            v2_1.d = v11_25;
                                                            v2_1.f = v10_15;
                                                            v2_1.g = v13_12;
                                                            v2_1.h = v5_12;
                                                            v2_1.k = v0_13;
                                                            v2_1.n = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v4_0) {
                                                                v7_8 = v7_13;
                                                                v1_21 = v0_13;
                                                                v9_12 = v2_1;
                                                                v0_16 = v5_12;
                                                                v2_4 = v7_8;
                                                                v5_11 = v14_5;
                                                            } else {
                                                                return v4_0;
                                                            }
                                                        } else {
                                                            return v4_0;
                                                        }
                                                    } else {
                                                        return v4_0;
                                                    }
                                                }
                                            } else {
                                                return v4_0;
                                            }
                                        } else {
                                            return v4_0;
                                        }
                                    } else {
                                        v10_14++;
                                        v8_9++;
                                    }
                                }
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                    if (v2_4.length() <= 0) {
                        v5_11.setMsgStatus(v7_5);
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送自定义后缀...");
                        v9_12.a = v5_11;
                        v9_12.b = v7_5;
                        v9_12.c = 0;
                        v9_12.d = 0;
                        v9_12.e = 0;
                        v9_12.n = 12;
                        if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v2_4, 0, 0, 0, 0, v9_12, 30, 0) != v4_0) {
                            v2_6 = v5_11;
                            v0_7 = v7_5;
                            v7_5 = v0_7;
                            v5_11 = v2_6;
                            v5_11.setMsgStatus(v7_5);
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v4_0;
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            case 1:
                v0_5 = v2_1.h;
                v5_8 = v2_1.g;
                int v7_4 = v2_1.f;
                String v8_8 = ((java.util.List) v2_1.d);
                v9_11 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                String v10_13 = ((String) v2_1.b);
                v11_14 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_1 = v2_1;
                v2_4 = v10_13;
                v18 = 0;
                v10_14 = v7_4;
                v7_5 = v8_8;
                break;
            case 2:
                v0_3 = v2_1.i;
                int v5_6 = v2_1.h;
                int v7_3 = v2_1.g;
                String v8_5 = v2_1.f;
                String v9_9 = ((java.util.List) v2_1.d);
                String v10_11 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                int v11_12 = ((String) v2_1.b);
                int v13_10 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_3 = v5_6;
                v14_3 = v10_11;
                v5_7 = v13_10;
                v29_1 = 1;
                v13_11 = v9_9;
                v15_0 = v11_12;
                v11_8 = v8_5;
                v8_6 = v2_1;
                v2_3 = v7_3;
                break;
            case 3:
                String v0_4 = v2_1.j;
                int v5_3 = v2_1.i;
                v7_0 = v2_1.h;
                v8_2 = v2_1.g;
                String v9_7 = v2_1.f;
                String v10_9 = ((java.util.List) v2_1.d);
                int v11_10 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                v13_3 = ((String) v2_1.b);
                v14_1 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v0_4;
                v0_3 = v5_3;
                v5_5 = v1_1;
                v11_8 = v9_7;
                v9_6 = v10_9;
                v10_7 = v11_10;
                v29_1 = 1;
                v18_0 = 0;
                break;
            case 4:
                v0_3 = v2_1.i;
                int v5_2 = v2_1.h;
                int v7_2 = v2_1.g;
                String v8_4 = v2_1.f;
                v9_6 = ((java.util.List) v2_1.d);
                v10_7 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                int v11_7 = ((String) v2_1.b);
                int v13_7 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_1 = v13_7;
                v29_1 = 1;
                v18_0 = 0;
                v13_3 = v11_7;
                v11_8 = v8_4;
                v8_2 = v7_2;
                v7_0 = v5_2;
                break;
            case 5:
                v0_2 = v2_1.i;
                int v5_1 = v2_1.h;
                int v7_1 = v2_1.g;
                String v8_3 = v2_1.f;
                String v9_4 = ((java.util.List) v2_1.d);
                String v10_5 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                int v11_5 = ((String) v2_1.b);
                int v13_5 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_1 = v13_5;
                v29_1 = 1;
                v18_0 = 0;
                v13_3 = v11_5;
                v11_3 = v10_5;
                v10_3 = v9_4;
                v9_2 = v8_3;
                v8_2 = v7_1;
                v7_0 = v5_1;
                break;
            case 6:
                v0_1 = v2_1.k;
                v5_0 = v2_1.i;
                v7_0 = v2_1.h;
                v8_2 = v2_1.g;
                v9_2 = v2_1.f;
                v10_3 = ((java.util.List) v2_1.d);
                v11_3 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                v13_3 = ((String) v2_1.b);
                v14_1 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_1 = 1;
                v18_0 = 0;
                break;
            case 7:
                v0_16 = v2_1.h;
                v5_19 = v2_1.g;
                v7_14 = v2_1.f;
                v8_1 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v2_1.e);
                v9_1 = ((java.util.List) v2_1.d);
                v10_1 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                v11_1 = ((String) v2_1.b);
                v13_1 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_0 = 1;
                break;
            case 8:
                String v0_22 = v2_1.i;
                int v5_21 = v2_1.h;
                v7_15 = v2_1.g;
                v8_16 = v2_1.f;
                v10_21 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v2_1.e);
                v11_25 = ((java.util.List) v2_1.d);
                v13_27 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                v14_15 = ((String) v2_1.b);
                v9_15 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_21 = v0_22;
                v0_16 = v5_21;
                v5_20 = v2_1;
                v2_8 = v1_1;
                v29_0 = 1;
                break;
            case 9:
                v0_16 = v2_1.h;
                v5_14 = v2_1.g;
                v7_16 = v2_1.f;
                v8_18 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v2_1.e);
                v10_22 = ((java.util.List) v2_1.d);
                v11_35 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                v13_28 = ((String) v2_1.b);
                v14_16 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_0 = 1;
                break;
            case 10:
                v0_16 = v2_1.h;
                v5_14 = v2_1.g;
                int v7_12 = v2_1.f;
                String v8_15 = ((java.util.List) v2_1.d);
                String v10_19 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                int v11_34 = ((String) v2_1.b);
                int v13_18 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_5 = v10_19;
                v29_0 = 1;
                v10_15 = v7_12;
                v7_13 = v11_34;
                v11_25 = v8_15;
                v8_13 = v13_18;
                break;
            case 11:
                v0_13 = v2_1.k;
                v5_12 = v2_1.h;
                v13_12 = v2_1.g;
                v10_15 = v2_1.f;
                v11_25 = ((java.util.List) v2_1.d);
                v14_5 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                v7_8 = ((String) v2_1.b);
                v8_13 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_0 = 1;
                break;
            case 12:
                v0_7 = ((java.util.List) v2_1.b);
                v2_6 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        Object v1_29;
        v7_5 = v11_25;
        int v6_16 = v7_5.get(v0_16);
        if (v1_21 == null) {
            v1_29 = 0;
        } else {
            v1_29 = v29_0;
        }
        ((com.yunke.common.net.request.AutoReplySendMsgsBody) v6_16).setStatus(v1_29);
        v10_14 = (v10_15 + 1);
        v1_8 = v8_13;
        v15_1 = v29_0;
        v6_0 = 10;
        v8_9 = (v0_16 + 1);
        v0_8 = v13_12;
    }

    public final Object s(boolean p9, kotlin.coroutines.Continuation p10)
    {
        Object v0_3;
        if (!(p10 instanceof com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$h)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$h(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$h) p10);
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_6 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$h) p10).e;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$h) p10).e = (v1_6 - -2147483648);
            }
        }
        String v10_2;
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$h v7 = v0_3;
        String v10_1 = v7.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_1 = v7.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v10_2 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.b;
            if (v10_2 == -1) {
                v10_2 = 0;
            }
            v7.a = p9;
            v7.b = v10_2;
            v7.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v0_1) {
                Integer v5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v10_2);
                v7.e = 2;
                if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(p9, 9, 9, v5, "OTHER_AUTO_MESSAGE", v7) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.Unit v9_1 = v7.b;
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v1_4 = v7.a;
                kotlin.ResultKt.throwOnFailure(v10_1);
                v10_2 = v9_1;
                p9 = v1_4;
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object u(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$i)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$i(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$i) p7);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$i) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$i) p7).d = (v1_2 - -2147483648);
            }
        }
        void v2_1;
        String v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        void v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (com.yunke.helper.util.g.P()) {
                v0_2.a = this;
                v0_2.d = 1;
                v7_1 = this.l(v0_2);
                if (v7_1 != v1_1) {
                    v2_1 = this;
                    String v7_4 = ((String) v7_1);
                    if (v7_4 == null) {
                        v0_2.a = v2_1;
                        v0_2.d = 2;
                        if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.cleanExpiredTasks(v0_2) != v1_1) {
                            void v2_5 = v2_1.q();
                            v0_2.a = 0;
                            v0_2.d = 3;
                            if (v2_5.v(v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        return v7_4;
                    }
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        return "";
    }

    public final Object v(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$j)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$j(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$j) p18);
            Object v3_2 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$j) p18).g;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$j) p18).g = (v3_2 - -2147483648);
            }
        }
        kotlin.Unit v4_5;
        Object v10_11;
        kotlin.Unit v4_1;
        Object v11_11;
        kotlin.Unit v4_11;
        Object v10_17;
        boolean v9_2;
        Object v10_8;
        kotlin.Unit v4_7;
        kotlin.Unit v4_3;
        Object v10_9;
        boolean v9_3;
        boolean v9_4;
        Object v10_10;
        kotlin.Unit v4_9;
        Object v1_10 = v2_1.e;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_10);
                v2_1.a = this;
                v2_1.g = 1;
                v1_10 = this.j(v2_1);
                if (v1_10 != v3_1) {
                    v4_3 = this;
                    Object v1_1 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v1_10);
                    boolean v9_1 = com.yunke.helper.script.Script.a.n();
                    Object v10_1 = com.yunke.util.GsonUtils.a.d(v1_1);
                    Object v11_1 = new StringBuilder();
                    v11_1.append("---第一次nextModel--");
                    v11_1.append(v10_1);
                    com.yunke.util.j.c(v9_1, v11_1.toString());
                    v9_2 = v1_1;
                    if (!v9_2) {
                        v2_1.a = 0;
                        v2_1.g = 17;
                        if (v4_3.s(1, v2_1) != v3_1) {
                            com.yunke.rpa.api.By.a.U();
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v3_1;
                        }
                    } else {
                        if (!v9_2.isMatchKeyword()) {
                            if (!v9_2.isMatchKeyword()) {
                                Object v1_15;
                                Object v1_13 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                if (v1_13 == null) {
                                    v1_15 = 0;
                                } else {
                                    Object v1_14 = v1_13.getDefaultReply();
                                    if (v1_14 == null) {
                                    } else {
                                        v1_15 = v1_14.getMsgs();
                                    }
                                }
                                if ((v1_15 == null) || (v1_15.isEmpty())) {
                                    Object v1_46 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    Object v10_12 = v9_2.getSenderName();
                                    Object v11_13 = new StringBuilder();
                                    v11_13.append("当前好友：");
                                    v11_13.append(v10_12);
                                    v11_13.append("，匹配条件不满足，准备执行下一个好友");
                                    v1_46.f(v11_13.toString());
                                    v2_1.a = v4_3;
                                    v2_1.b = v4_3;
                                    v2_1.c = v9_2;
                                    v2_1.d = "没有回复内容";
                                    v2_1.g = 2;
                                    Object v10_16 = v4_3.k(v9_2, v2_1);
                                    if (v10_16 != v3_1) {
                                        v11_11 = v4_3;
                                        v4_11 = "没有回复内容";
                                        v1_10 = v10_16;
                                        v10_17 = v11_11;
                                        Object v1_48 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v1_10);
                                        v2_1.a = v11_11;
                                        v2_1.b = 0;
                                        v2_1.c = 0;
                                        v2_1.d = 0;
                                        v2_1.g = 3;
                                        if (v10_17.p(v9_2, v4_11, v1_48, v2_1) != v3_1) {
                                            v4_3 = v11_11;
                                            v2_1.a = v4_3;
                                            v2_1.g = 13;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                v2_1.a = v4_3;
                                                v2_1.g = 14;
                                                if (v4_3.s(0, v2_1) != v3_1) {
                                                    v2_1.a = v4_3;
                                                    v2_1.g = 15;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                        v2_1.a = v4_3;
                                                        v2_1.g = 16;
                                                        v1_10 = v4_3.j(v2_1);
                                                        if (v1_10 != v3_1) {
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        return v3_1;
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    }
                                }
                            }
                            if ((System.currentTimeMillis() - v9_2.getCreateTime()) < ((long) com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.g)) {
                                if (v9_2.isMatchKeyword()) {
                                    Object v1_22;
                                    Object v1_20 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                    if (v1_20 == null) {
                                        v1_22 = 0;
                                    } else {
                                        Object v1_21 = v1_20.getCustomReply();
                                        if (v1_21 == null) {
                                        } else {
                                            v1_22 = v1_21.getStartTime();
                                        }
                                    }
                                    Object v11_4;
                                    Object v11_2 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                    if (v11_2 == null) {
                                        v11_4 = 0;
                                    } else {
                                        Object v11_3 = v11_2.getCustomReply();
                                        if (v11_3 == null) {
                                        } else {
                                            v11_4 = v11_3.getEndTime();
                                        }
                                    }
                                    if (!com.yunke.common.utils.e.t(v1_22, v11_4)) {
                                        com.yunke.util.j.d("----自定义配置，不在回复时间范围内---");
                                        v2_1.a = v4_3;
                                        v2_1.b = v4_3;
                                        v2_1.c = v9_2;
                                        v2_1.d = "超出设置的回复时间，仅作为记录展示，并未实际回复客户。";
                                        v2_1.g = 6;
                                        v1_10 = v4_3.k(v9_2, v2_1);
                                        if (v1_10 != v3_1) {
                                            v11_11 = v4_3;
                                            v4_7 = "超出设置的回复时间，仅作为记录展示，并未实际回复客户。";
                                            v10_10 = v11_11;
                                            Object v1_39 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v1_10);
                                            v2_1.a = v11_11;
                                            v2_1.b = 0;
                                            v2_1.c = 0;
                                            v2_1.d = 0;
                                            v2_1.g = 7;
                                            if (v10_10.p(v9_2, v4_7, v1_39, v2_1) != v3_1) {
                                            }
                                        }
                                    }
                                }
                                if (!v9_2.isMatchKeyword()) {
                                    Object v1_27;
                                    Object v1_25 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                    if (v1_25 == null) {
                                        v1_27 = 0;
                                    } else {
                                        Object v1_26 = v1_25.getDefaultReply();
                                        if (v1_26 == null) {
                                        } else {
                                            v1_27 = v1_26.getStartTime();
                                        }
                                    }
                                    Object v11_7;
                                    Object v11_5 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                                    if (v11_5 == null) {
                                        v11_7 = 0;
                                    } else {
                                        Object v11_6 = v11_5.getDefaultReply();
                                        if (v11_6 == null) {
                                        } else {
                                            v11_7 = v11_6.getEndTime();
                                        }
                                    }
                                    if (!com.yunke.common.utils.e.t(v1_27, v11_7)) {
                                        com.yunke.util.j.d("----默认配置，不在回复时间范围内---");
                                        v2_1.a = v4_3;
                                        v2_1.b = v4_3;
                                        v2_1.c = v9_2;
                                        v2_1.d = "超出设置的回复时间，仅作为记录展示，并未实际回复客户。";
                                        v2_1.g = 8;
                                        v1_10 = v4_3.k(v9_2, v2_1);
                                        if (v1_10 != v3_1) {
                                            v11_11 = v4_3;
                                            v4_5 = "超出设置的回复时间，仅作为记录展示，并未实际回复客户。";
                                            v10_9 = v11_11;
                                            Object v1_35 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v1_10);
                                            v2_1.a = v11_11;
                                            v2_1.b = 0;
                                            v2_1.c = 0;
                                            v2_1.d = 0;
                                            v2_1.g = 9;
                                            if (v10_9.p(v9_2, v4_5, v1_35, v2_1) != v3_1) {
                                            }
                                        }
                                    }
                                }
                                v2_1.a = v4_3;
                                v2_1.b = v9_2;
                                v2_1.g = 10;
                                v1_10 = v4_3.k(v9_2, v2_1);
                                if (v1_10 != v3_1) {
                                    v9_3 = v4_3;
                                    v4_1 = v9_2;
                                    Object v1_30 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v1_10);
                                    v2_1.a = v9_3;
                                    v2_1.b = v4_1;
                                    v2_1.c = v1_30;
                                    v2_1.g = 11;
                                    Object v10_7 = v9_3.i(v4_1, v1_30, v2_1);
                                    if (v10_7 != v3_1) {
                                        v9_4 = v1_30;
                                        v1_10 = v10_7;
                                        v10_8 = v4_1;
                                        v4_3 = v9_3;
                                        String v13_0;
                                        Object v1_31 = ((String) v1_10);
                                        Object v11_9 = com.yunke.helper.script.Script.a.n();
                                        if (v1_31 != null) {
                                            v13_0 = v1_31;
                                        } else {
                                            v13_0 = "";
                                        }
                                        StringBuilder v14_1 = new StringBuilder();
                                        v14_1.append("---执行结果error---");
                                        v14_1.append(v13_0);
                                        com.yunke.util.j.c(v11_9, v14_1.toString());
                                        if (v1_31 == null) {
                                            v1_31 = "";
                                        }
                                        v2_1.a = v4_3;
                                        v2_1.b = 0;
                                        v2_1.c = 0;
                                        v2_1.g = 12;
                                        if (v4_3.p(v10_8, v1_31, v9_4, v2_1) != v3_1) {
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            } else {
                                com.yunke.util.j.d("----大于一小时---");
                                v2_1.a = v4_3;
                                v2_1.b = v4_3;
                                v2_1.c = v9_2;
                                v2_1.d = "超出设置的回复时间，仅作为记录展示，并未实际回复客户。";
                                v2_1.g = 4;
                                v1_10 = v4_3.k(v9_2, v2_1);
                                if (v1_10 != v3_1) {
                                    v11_11 = v4_3;
                                    v4_9 = "超出设置的回复时间，仅作为记录展示，并未实际回复客户。";
                                    v10_11 = v11_11;
                                    Object v1_43 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v1_10);
                                    v2_1.a = v11_11;
                                    v2_1.b = 0;
                                    v2_1.c = 0;
                                    v2_1.d = 0;
                                    v2_1.g = 5;
                                    if (v10_11.p(v9_2, v4_9, v1_43, v2_1) != v3_1) {
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            Object v1_9;
                            Object v1_7 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.d;
                            if (v1_7 == null) {
                                v1_9 = 0;
                            } else {
                                Object v1_8 = v1_7.getCustomReply();
                                if (v1_8 == null) {
                                } else {
                                    v1_9 = v1_8.getMsgs();
                                }
                            }
                            if ((v1_9 != null) && (!v1_9.isEmpty())) {
                            }
                        }
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v4_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 2:
                v4_11 = ((String) v2_1.d);
                v9_2 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v2_1.c);
                v10_17 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.b);
                v11_11 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            case 12:
                v4_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 4:
                v4_9 = ((String) v2_1.d);
                v9_2 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v2_1.c);
                v10_11 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.b);
                v11_11 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 6:
                v4_7 = ((String) v2_1.d);
                v9_2 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v2_1.c);
                v10_10 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.b);
                v11_11 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 8:
                v4_5 = ((String) v2_1.d);
                v9_2 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v2_1.c);
                v10_9 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.b);
                v11_11 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 10:
                v4_1 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v2_1.b);
                v9_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 11:
                kotlin.Unit v4_12 = ((com.yunke.common.net.request.AutoReplyMatchingContentBody) v2_1.c);
                boolean v9_6 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v2_1.b);
                Object v10_19 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                v9_4 = v4_12;
                v4_3 = v10_19;
                v10_8 = v9_6;
                break;
            case 13:
                v4_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 14:
                v4_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 15:
                v4_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 16:
                v4_3 = ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_10);
                com.yunke.rpa.api.By.a.U();
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v9_2 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v1_10);
    }
}
