package com.yunke.helper.script;
public final class WechatWakeUpSendMessageScript {
    public static final com.yunke.helper.script.WechatWakeUpSendMessageScript a;
    private static String b;
    private static final String c;
    private static String d;
    private static String e;
    private static final int f;
    private static boolean g;
    public static final int h;

    static WechatWakeUpSendMessageScript()
    {
        com.yunke.helper.script.WechatWakeUpSendMessageScript.a = new com.yunke.helper.script.WechatWakeUpSendMessageScript();
        com.yunke.helper.script.WechatWakeUpSendMessageScript.b = "";
        String v1_1 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNotNullAPPUser().userId");
        com.yunke.helper.script.WechatWakeUpSendMessageScript.c = v1_1;
        com.yunke.helper.script.WechatWakeUpSendMessageScript.d = "";
        com.yunke.helper.script.WechatWakeUpSendMessageScript.e = "";
        com.yunke.helper.script.WechatWakeUpSendMessageScript.f = 3000;
        com.yunke.helper.script.WechatWakeUpSendMessageScript.h = 8;
        return;
    }

    private WechatWakeUpSendMessageScript()
    {
        return;
    }

    public static final synthetic String a()
    {
        return com.yunke.helper.script.WechatWakeUpSendMessageScript.b;
    }

    public static final synthetic Object b(com.yunke.helper.script.WechatWakeUpSendMessageScript p0, com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i(p1, p2);
    }

    public static final synthetic void c(String p0)
    {
        com.yunke.helper.script.WechatWakeUpSendMessageScript.e = p0;
        return;
    }

    private final Object i(com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity p19, kotlin.coroutines.Continuation p20)
    {
        Object v0_4 = com.yunke.helper.script.Script.a.n();
        Object v1_3 = p19.getFriendName();
        kotlin.coroutines.Continuation v2_2 = com.yunke.util.TaskAutoManager.a;
        Class v3_3 = v2_2.k();
        kotlin.Unit v4_13 = new StringBuilder();
        v4_13.append("postAutoLog===");
        v4_13.append(v1_3);
        v4_13.append(v3_3);
        com.yunke.util.j.a(v0_4, v4_13.toString());
        if (v2_2.k()) {
            if (!android.text.TextUtils.isEmpty(p19.getFriendName())) {
                Object v1_2 = new android.content.Intent();
                v1_2.putExtra("type", 66);
                kotlin.coroutines.Continuation v2_1 = com.yunke.util.GsonUtils.a;
                Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                v3_2.setType("customer_wakeup");
                v3_2.setDuration(0);
                kotlin.Unit v4_4 = k3.d.A(System.currentTimeMillis());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "timestampToLocalizedDate…stem.currentTimeMillis())");
                v3_2.setStartTime(v4_4);
                kotlin.Unit v4_5 = k3.d.A(System.currentTimeMillis());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "timestampToLocalizedDate…stem.currentTimeMillis())");
                v3_2.setEndTime(v4_5);
                v3_2.setTarget("");
                v3_2.setContent(v2_1.d(p19));
                v3_2.setAssId("");
                kotlin.Unit v4_8 = com.yunke.helper.task.TaskId.get().autoTerraceId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "get().autoTerraceId");
                v3_2.setThirdUserId(v4_8);
                kotlin.Unit v4_10 = com.yunke.helper.task.TaskId.get().autoTerraceName;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "get().autoTerraceName");
                v3_2.setThirdUserName(v4_10);
                v1_2.putExtra("body", v2_1.d(v3_2));
                v1_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
                com.yunke.helper.UiApp.mContext.startService(v1_2);
                Object v0_9 = kotlinx.coroutines.DelayKt.delay(2000, p20);
                if (v0_9 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v0_9;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public static synthetic Object m(com.yunke.helper.script.WechatWakeUpSendMessageScript p0, com.yunke.common.net.entity.TaskEntity p1, java.util.List p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.l(p1, p2, p3, p4);
    }

    public final Object d(kotlin.coroutines.Continuation p14)
    {
        Boolean v0_2;
        if (!(p14 instanceof com.yunke.helper.script.WechatWakeUpSendMessageScript$a)) {
            v0_2 = new com.yunke.helper.script.WechatWakeUpSendMessageScript$a(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$a) p14);
            Object v1_2 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$a) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatWakeUpSendMessageScript$a) p14).e = (v1_2 - -2147483648);
            }
        }
        Boolean v14_7;
        long v7_1;
        Boolean v0_4;
        Boolean v14_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.utils.WindowConsoleLogUtils v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v0_2.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(4000, v0_2) != v1_1) {
                if (!com.yunke.helper.script.util.WechatScriptUtil.a.d0()) {
                    v7_1 = System.currentTimeMillis();
                    v0_2.a = v7_1;
                    v0_2.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) == v1_1) {
                        return v1_1;
                    } else {
                        v14_7 = com.yunke.helper.script.util.WechatScriptUtil.a.d0();
                        com.yunke.helper.utils.WindowConsoleLogUtils v2_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                        v2_1.a().f("请选择执行的微信，并返回微信首页");
                        if ((com.yunke.helper.script.Script.a.v()) && (((System.currentTimeMillis() - v7_1) < 20000) && (v14_7 == null))) {
                        } else {
                            if (v14_7 == null) {
                                v2_1.a().f("未能进入微信首页");
                                v0_2.b = v14_7;
                                v0_2.e = 3;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) != v1_1) {
                                    v0_4 = v14_7;
                                    v14_7 = v0_4;
                                }
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_0 == 2) {
                    v7_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_4 = v0_2.b;
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_7);
    }

    public final Object e(String p23, com.yunke.common.net.entity.TaskEntity p24, kotlin.coroutines.Continuation p25)
    {
        com.yunke.common.net.entity.TaskEntity v1_1;
        com.yunke.helper.script.WechatWakeUpSendMessageScript v2_0;
        if (!(p25 instanceof com.yunke.helper.script.WechatWakeUpSendMessageScript$b)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.WechatWakeUpSendMessageScript$b(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$b) p25);
            com.yunke.helper.script.WechatWakeUpSendMessageScript v2_9 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$b) p25).k;
            if ((v2_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatWakeUpSendMessageScript$b) p25).k = (v2_9 - -2147483648);
                v2_0 = this;
            }
        }
        String v0_2;
        String v14_1;
        com.yunke.common.net.entity.TaskEntity v12_0;
        int v5_4;
        String v14_2;
        int v6_1;
        com.yunke.common.net.entity.TaskEntity v12_4;
        int v6_2;
        com.yunke.common.net.entity.TaskEntity v12_5;
        java.util.List v15_1;
        int v11_0;
        java.util.List v15_2;
        int v4_0;
        int v4_1;
        String v13_0;
        java.util.ArrayList v16_0;
        String v13_1;
        int v11_4;
        int v4_3;
        String v13_2;
        int v11_5;
        com.yunke.common.net.entity.TaskEntity v1_2;
        int v17_0;
        int v6_13;
        int v5_1;
        int v5_2;
        String v14_0;
        java.util.ArrayList v7_0;
        String v0_3 = v1_1.i;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_2 = v1_1.k;
        java.util.ArrayList v7_1 = 0;
        int v10_2 = 1;
        if (v4_2 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "getAiDataAndSearch---");
            v4_0 = 5;
            v5_2 = v1_1;
            v11_0 = v2_0;
            v12_4 = 1;
            v6_2 = 0;
            v13_0 = 0;
            v0_2 = p23;
            v1_2 = p24;
            v5_2.a = v11_0;
            v5_2.b = v0_2;
            v5_2.c = v1_2;
            v5_2.d = v7_1;
            v5_2.e = v12_4;
            v5_2.f = v4_0;
            v5_2.g = v6_2;
            v5_2.h = v13_0;
            v5_2.k = v10_2;
            int v17_1 = v0_2;
            com.yunke.common.net.entity.TaskEntity v18 = v1_2;
            int v20 = v4_0;
            String v21 = v5_2;
            java.util.ArrayList v16_1 = v11_0;
            boolean v19_0 = v12_4;
            v0_3 = v16_1.h(v17_1, v18, v19_0, v20, v21);
            if (v0_3 != v3_0) {
                v4_1 = v13_0;
                v14_1 = v16_1;
                v5_1 = v17_1;
                v15_1 = v18;
                v13_1 = v19_0;
                v12_5 = v20;
                v1_1 = v21;
                String v0_4 = ((java.util.List) v0_3);
                int v11_2 = com.yunke.helper.script.Script.a.n();
                v16_0 = v7_1;
                java.util.ArrayList v7_3 = com.yunke.util.GsonUtils.a.d(v0_4);
                v17_0 = v10_2;
                int v10_4 = new StringBuilder();
                v10_4.append("dataList---");
                v10_4.append(v7_3);
                com.yunke.util.j.c(v11_2, v10_4.toString());
                if (v0_4.isEmpty()) {
                    if (!com.yunke.helper.script.WechatWakeUpSendMessageScript.g) {
                        return "暂无回复内容";
                    } else {
                        return v16_0;
                    }
                } else {
                    java.util.ArrayList v7_7 = new java.util.ArrayList();
                    int v9_1 = v0_4.iterator();
                    while (v9_1.hasNext()) {
                        int v10_7 = v9_1.next();
                        int v11_7 = ((com.yunke.common.net.entity.WakeupCusEntity) v10_7);
                        if (v11_7.isAiGenerated()) {
                            int v11_8 = v11_7.getAiReplyContent();
                            if ((v11_8 != 0) && (v11_8.length() != 0)) {
                                v7_7.add(v10_7);
                            }
                        }
                    }
                    int v9_2 = com.yunke.helper.script.Script.a;
                    int v10_6 = v9_2.n();
                    int v11_3 = v7_7.size();
                    int v8_1 = new StringBuilder();
                    v8_1.append("currentEntity---当前生成完毕的内容有--");
                    v8_1.append(v11_3);
                    com.yunke.util.j.c(v10_6, v8_1.toString());
                    if (v7_7.isEmpty()) {
                        int v8 = 0;
                        v11_4 = (v6_2 + 1);
                        com.yunke.util.j.c(v9_2.n(), "当前都在生成中，等待加载");
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送内容AI正在加速生成中”，预计等待10-15秒");
                        int v6_9 = ((long) (com.yunke.helper.script.WechatWakeUpSendMessageScript.f * v12_5));
                        v1_1.a = v14_1;
                        v1_1.b = v5_1;
                        v1_1.c = v15_1;
                        v1_1.d = v0_4;
                        v1_1.e = v13_1;
                        v1_1.f = v12_5;
                        v1_1.g = v11_4;
                        v1_1.h = v4_1;
                        v1_1.k = 4;
                        if (kotlinx.coroutines.DelayKt.delay(v6_9, v1_1) != v3_0) {
                            v6_1 = v14_1;
                            v14_0 = v0_4;
                            v11_0 = v6_1;
                            v6_2 = v11_4;
                            v7_0 = v4_1;
                            v0_2 = v5_1;
                            v4_0 = v12_5;
                            v12_0 = v14_0;
                            v5_2 = v1_1;
                            v1_2 = v15_1;
                            int v10_1;
                            if (v12_0.isEmpty()) {
                                v10_1 = 2;
                            } else {
                                v10_1 = 2;
                                if ((v6_2 <= 2) && ((com.yunke.helper.script.Script.a.v()) && (v7_0 <= 100))) {
                                    int v9 = 2;
                                    v12_4 = v13_1;
                                    v10_2 = v17_0;
                                    v13_0 = v7_0;
                                    v7_1 = v16_0;
                                }
                            }
                        } else {
                            return v3_0;
                        }
                    } else {
                        v4_3 = (v4_1 + 1);
                        com.yunke.helper.script.WechatWakeUpSendMessageScript.g = v17_0;
                        com.yunke.helper.script.WechatWakeUpSendMessageScript v2_6 = new java.util.ArrayList();
                        v1_1.a = v14_1;
                        v1_1.b = v5_1;
                        v1_1.c = v15_1;
                        v1_1.d = v0_4;
                        v1_1.e = v13_1;
                        v1_1.f = v12_5;
                        v1_1.g = 0;
                        v1_1.h = v4_3;
                        v1_1.k = 2;
                        if (v14_1.k(v2_6, v7_7, v17_0, v1_1) != v3_0) {
                            v6_13 = v12_5;
                            v11_5 = v13_1;
                            v13_2 = v15_1;
                            v12_0 = v0_4;
                            v15_2 = v14_1;
                            v14_2 = v5_1;
                            v5_4 = 0;
                            v1_1.a = v15_2;
                            v1_1.b = v14_2;
                            v1_1.c = v13_2;
                            v1_1.d = v12_0;
                            v1_1.e = v11_5;
                            v1_1.f = v6_13;
                            v1_1.g = v5_4;
                            v1_1.h = v4_3;
                            v1_1.k = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                v7_0 = v4_3;
                                v4_0 = v6_13;
                                v0_2 = v14_2;
                                v17_0 = 1;
                                v6_2 = v5_4;
                                v5_2 = v1_1;
                                v1_2 = v13_2;
                                v13_1 = v11_5;
                                v11_0 = v15_2;
                            }
                        }
                    }
                }
            }
            if (v6_2 < v10_1) {
                return v16_0;
            } else {
                return "AI生成时间过长";
            }
        } else {
            if (v4_2 == 1) {
                v4_1 = v1_1.h;
                int v5_5 = v1_1.g;
                int v6_14 = v1_1.f;
                int v11_10 = v1_1.e;
                com.yunke.common.net.entity.TaskEntity v12_7 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                String v13_4 = ((String) v1_1.b);
                v14_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v15_1 = v12_7;
                v12_5 = v6_14;
                v6_2 = v5_5;
                v5_1 = v13_4;
                v13_1 = v11_10;
            } else {
                if (v4_2 == 2) {
                    v4_3 = v1_1.h;
                    v5_4 = v1_1.g;
                    v6_13 = v1_1.f;
                    v11_5 = v1_1.e;
                    v12_0 = ((java.util.List) v1_1.d);
                    v13_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                    v14_2 = ((String) v1_1.b);
                    v15_2 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v16_0 = 0;
                } else {
                    if (v4_2 == 3) {
                        v4_3 = v1_1.h;
                        v5_4 = v1_1.g;
                        v6_13 = v1_1.f;
                        v11_5 = v1_1.e;
                        v12_0 = ((java.util.List) v1_1.d);
                        v13_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                        v14_2 = ((String) v1_1.b);
                        v15_2 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_3);
                        v16_0 = 0;
                        v8 = 0;
                    } else {
                        if (v4_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_1 = v1_1.h;
                            v11_4 = v1_1.g;
                            v12_5 = v1_1.f;
                            v13_1 = v1_1.e;
                            v14_0 = ((java.util.List) v1_1.d);
                            v15_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                            v5_1 = ((String) v1_1.b);
                            v6_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_3);
                            v16_0 = 0;
                            v17_0 = 1;
                            v8 = 0;
                        }
                    }
                }
            }
        }
    }

    public final Object f(String p36, com.yunke.common.net.entity.TaskEntity p37, kotlin.coroutines.Continuation p38)
    {
        boolean v1_1;
        com.yunke.helper.script.WechatWakeUpSendMessageScript v2_0;
        if (!(p38 instanceof com.yunke.helper.script.WechatWakeUpSendMessageScript$c)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.WechatWakeUpSendMessageScript$c(this, p38);
        } else {
            v1_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$c) p38);
            com.yunke.helper.script.WechatWakeUpSendMessageScript v2_2 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$c) p38).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatWakeUpSendMessageScript$c) p38).i = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v15_1;
        Object v13_0;
        java.util.List v11_1;
        com.yunke.helper.script.WechatWakeUpSendMessageScript v14_0;
        com.yunke.common.net.entity.TaskEntity v12_0;
        Object v13_1;
        java.util.List v11_2;
        com.yunke.helper.script.WechatWakeUpSendMessageScript v14_1;
        int v10_0;
        com.yunke.helper.script.WechatWakeUpSendMessageScript v4_3;
        int v10_1;
        int v38_1;
        Object v0_7 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.WechatWakeUpSendMessageScript v4_0 = v1_1.i;
        int v8_2 = 1;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_7);
            Object v0_13 = com.yunke.helper.script.Script.a;
            if (v0_13.v()) {
                com.yunke.util.j.c(v0_13.n(), "getDataAndSearch---");
                v11_2 = p36;
                v12_0 = p37;
                v14_1 = 50;
                v15_1 = v1_1;
                v10_1 = v2_0;
                v13_1 = 1;
                v15_1.a = v10_1;
                v15_1.b = v11_2;
                v15_1.c = v12_0;
                v15_1.d = 0;
                v15_1.e = v13_1;
                v15_1.f = v14_1;
                v15_1.i = v8_2;
                v0_7 = v10_1.h(v11_2, v12_0, v13_1, v14_1, v15_1);
                if (v0_7 != v3_0) {
                    v4_3 = v14_1;
                    v1_1 = v15_1;
                    v14_0 = v10_1;
                    v10_0 = v13_1;
                    v13_0 = v11_2;
                    v11_1 = ((java.util.List) v0_7);
                    Object v0_2 = com.yunke.helper.script.Script.a.n();
                    String v15_0 = v11_1.size();
                    v38_1 = v8_2;
                    int v8_1 = new StringBuilder();
                    v8_1.append("---列表数量---");
                    v8_1.append(v15_0);
                    com.yunke.util.j.c(v0_2, v8_1.toString());
                    if (!v11_1.isEmpty()) {
                        Object v0_5 = v12_0.getMaterial().getMsgs();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "taskEntity.material.msgs");
                        v1_1.a = v14_0;
                        v1_1.b = v13_0;
                        v1_1.c = v12_0;
                        v1_1.d = v11_1;
                        v1_1.e = v10_0;
                        v1_1.f = v4_3;
                        v1_1.i = 2;
                        if (v14_0.k(v0_5, v11_1, 0, v1_1) == v3_0) {
                            return v3_0;
                        } else {
                            v15_1 = v1_1;
                            if ((v11_1 != null) && ((!v11_1.isEmpty()) && ((v11_1.size() == v4_3) && (com.yunke.helper.script.Script.a.v())))) {
                                v8_2 = v38_1;
                                v11_2 = v13_0;
                                v10_1 = v14_0;
                                v13_1 = (v10_0 + 1);
                                v14_1 = v4_3;
                            } else {
                                Object v0_8 = new com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
                                boolean v1_3 = v12_0.getMaterial().getMsgs();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "taskEntity.material.msgs");
                                v0_8.setMsgList(v1_3);
                                v0_8.setRemarks("");
                                v0_8.setFriendName(com.yunke.helper.script.WechatWakeUpSendMessageScript.e);
                                v0_8.setLabel(com.yunke.helper.script.WechatWakeUpSendMessageScript.d);
                                v15_1.a = 0;
                                v15_1.b = 0;
                                v15_1.c = 0;
                                v15_1.d = 0;
                                v15_1.i = 3;
                                if (v14_0.i(v0_8, v15_1) == v3_0) {
                                    return v3_0;
                                }
                            }
                        }
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_0 == 1) {
                v4_3 = v1_1.f;
                v10_0 = v1_1.e;
                java.util.List v11_4 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                com.yunke.common.net.entity.TaskEntity v12_2 = ((String) v1_1.b);
                Object v13_3 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v14_0 = v13_3;
                v13_0 = v12_2;
                v12_0 = v11_4;
            } else {
                if (v4_0 == 2) {
                    v4_3 = v1_1.f;
                    v10_0 = v1_1.e;
                    v11_1 = ((java.util.List) v1_1.d);
                    v12_0 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                    v13_0 = ((String) v1_1.b);
                    v14_0 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_7);
                    v38_1 = 1;
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v0_7);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object g(String p5, boolean p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.WechatWakeUpSendMessageScript$d v0_2;
        if (!(p7 instanceof com.yunke.helper.script.WechatWakeUpSendMessageScript$d)) {
            v0_2 = new com.yunke.helper.script.WechatWakeUpSendMessageScript$d(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$d) p7);
            Object v1_2 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$d) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatWakeUpSendMessageScript$d) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatWakeUpSendMessageScript$e v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (p6 != null) {
                Object v6_1 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.helper.script.WechatWakeUpSendMessageScript$e v7_3 = new com.yunke.helper.script.WechatWakeUpSendMessageScript$e(0);
                v0_2.a = p5;
                v0_2.d = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v6_1, v7_3, v0_2) == v1_1) {
                    return v1_1;
                }
            }
            return p5;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                IllegalStateException v5_4 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
                return v5_4;
            }
        }
    }

    public final Object h(String p4, com.yunke.common.net.entity.TaskEntity p5, int p6, int p7, kotlin.coroutines.Continuation p8)
    {
        kotlin.coroutines.SafeContinuation v0_1 = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p8));
        com.yunke.common.net.d.with().q(new com.yunke.common.net.request.WakeupCusBody().taskKey(p5.getTaskKey()).status(0).userWxId(p4).pageNum(p6).pageSize(p7)).enqueue(new com.yunke.helper.script.WechatWakeUpSendMessageScript$getWakeUpData$2$1(v0_1));
        Object v4_5 = v0_1.getOrThrow();
        if (v4_5 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p8);
        }
        return v4_5;
    }

    public final Object j(String p25, java.util.List p26, String p27, kotlin.coroutines.Continuation p28)
    {
        String v2_1;
        if (!(p28 instanceof com.yunke.helper.script.WechatWakeUpSendMessageScript$f)) {
            v2_1 = new com.yunke.helper.script.WechatWakeUpSendMessageScript$f(this, p28);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$f) p28);
            String v3_21 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$f) p28).j;
            if ((v3_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatWakeUpSendMessageScript$f) p28).j = (v3_21 - -2147483648);
            }
        }
        int v9_0 = v2_1;
        String v13_1;
        String v3_0;
        int v9_1;
        int v1_1;
        Object v15_6;
        Object v8_3;
        int v1_2;
        String v11_0;
        int v14_13;
        int v10_5;
        Object v4_10;
        String v3_11;
        boolean v7_0;
        Object v15_1;
        String v28_1;
        int v14_1;
        String v19_0;
        Object v4_1;
        int v10_2;
        String v11_8;
        String v13_10;
        boolean v7_1;
        int v10_4;
        int v10_0;
        Object v4_11;
        String v3_3;
        int v14_15;
        String v13_8;
        String v11_1;
        int v1_5;
        String v11_4;
        String v13_6;
        int v1_3 = v9_0.h;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v6_0 = 1500;
        Object v8_2 = 1;
        switch (v9_0.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                int v1_4 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.c(v1_4.n(), "processMaterialMsgs------ ");
                if (v1_4.v()) {
                    if (p27.length() <= 0) {
                        v1_2 = p25;
                        v13_6 = this;
                        v11_1 = 0;
                        v10_4 = v9_0;
                        v3_3 = p26;
                        v9_1 = 0;
                        if (v11_1 >= v3_3.size()) {
                            v4_1 = v13_6;
                            v9_0 = v10_4;
                            v4_1.n(com.yunke.helper.script.WechatWakeUpSendMessageScript.b, v1_2);
                            v9_0.a = 0;
                            v9_0.b = 0;
                            v9_0.c = 0;
                            v9_0.d = 0;
                            v9_0.j = 12;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v9_0) != v2_2) {
                                com.yunke.rpa.api.By.a.f();
                                v9_0.j = 13;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v9_0) != v2_2) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                }
                            } else {
                            }
                        } else {
                            if (com.yunke.helper.script.Script.a.v()) {
                                Object v4_2;
                                int v14_10 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_3.get(v11_1));
                                Object v15_4 = v14_10.getType();
                                if (v15_4 == null) {
                                    v28_1 = v8_2;
                                    v19_0 = v10_4;
                                    v4_2 = v13_6;
                                    v7_1 = v6_0;
                                } else {
                                    v28_1 = v8_2;
                                    switch (v15_4.hashCode()) {
                                        case 49:
                                            v7_1 = v6_0;
                                            if (v15_4.equals("1")) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                                int v14_23 = v14_10.getContent();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_23, "current.content");
                                                v10_4.a = v13_6;
                                                v10_4.b = v1_2;
                                                v10_4.c = v3_3;
                                                v10_4.d = 0;
                                                v10_4.e = v11_1;
                                                v10_4.f = v9_1;
                                                v10_4.j = 2;
                                                v19_0 = v10_4;
                                                if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v14_23, 0, 0, 0, 0, v19_0, 30, 0) != v2_2) {
                                                    v10_2 = v11_1;
                                                    v11_1 = (v10_2 + 1);
                                                    v6_0 = v7_1;
                                                    v10_4 = v19_0;
                                                    v8_2 = v28_1;
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                v19_0 = v10_4;
                                                v4_2 = v13_6;
                                            }
                                        case 50:
                                            if (v15_4.equals("2")) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                                int v14_21 = v28_1;
                                                while(true) {
                                                    Object v15_9 = (v11_1 + v14_21);
                                                    if ((v15_9 >= v3_3.size()) || (v14_21 >= 5)) {
                                                        break;
                                                    }
                                                    long v6_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_3.get(v15_9));
                                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_4.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_4.getType(), "3"))) {
                                                        break;
                                                    }
                                                    v14_21++;
                                                }
                                                v10_4.a = v13_6;
                                                v10_4.b = v1_2;
                                                v10_4.c = v3_3;
                                                v10_4.d = 0;
                                                v10_4.e = v11_1;
                                                v10_4.f = v9_1;
                                                v10_4.g = v14_21;
                                                v10_4.j = 3;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v10_4) != v2_2) {
                                                    v15_1 = v13_6;
                                                    v13_1 = v3_3;
                                                    v3_0 = v14_21;
                                                    v14_1 = v1_2;
                                                    v1_1 = v9_1;
                                                    v9_0 = v10_4;
                                                    Object v4_15 = v11_1;
                                                    v9_0.a = v15_1;
                                                    v9_0.b = v14_1;
                                                    v9_0.c = v13_1;
                                                    v9_0.e = v4_15;
                                                    v9_0.f = v1_1;
                                                    v9_0.g = v3_0;
                                                    v9_0.j = 4;
                                                    long v6_9 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v9_0, 2, 0);
                                                    if (v6_9 != v2_2) {
                                                        v10_0 = v1_1;
                                                        v11_0 = v4_15;
                                                        v1_3 = v6_9;
                                                        if (!((Boolean) v1_3).booleanValue()) {
                                                            v7_0 = 1500;
                                                            v1_2 = v14_1;
                                                            v11_1 = (v11_0 + v3_0);
                                                            v6_0 = v7_0;
                                                            v10_4 = v9_0;
                                                            v8_2 = v28_1;
                                                            v9_1 = (v3_0 + v10_0);
                                                            v3_3 = v13_1;
                                                            v13_6 = v15_1;
                                                        } else {
                                                            v9_0.a = v15_1;
                                                            v9_0.b = v14_1;
                                                            v9_0.c = v13_1;
                                                            v9_0.e = v11_0;
                                                            v9_0.f = v10_0;
                                                            v9_0.g = v3_0;
                                                            v9_0.j = 5;
                                                            v7_0 = 1500;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v9_0) != v2_2) {
                                                                v9_0.a = v15_1;
                                                                v9_0.b = v14_1;
                                                                v9_0.c = v13_1;
                                                                v9_0.e = v11_0;
                                                                v9_0.f = v10_0;
                                                                v9_0.g = v3_0;
                                                                v9_0.j = 6;
                                                                int v18_2 = v3_0;
                                                                int v21_1 = v9_0;
                                                                int v17_2 = v10_0;
                                                                if (com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v17_2, v18_2, 0, 0, v21_1, 12, 0) != v2_2) {
                                                                    v10_0 = v17_2;
                                                                    v3_0 = v18_2;
                                                                    v9_0 = v21_1;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                            }
                                            break;
                                        case 51:
                                            if (v15_4.equals("3")) {
                                            } else {
                                            }
                                            break;
                                        case 52:
                                        default:
                                            break;
                                        case 53:
                                            if (v15_4.equals("5")) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                                v10_4.a = v13_6;
                                                v10_4.b = v1_2;
                                                v10_4.c = v3_3;
                                                v10_4.d = v14_10;
                                                v10_4.e = v11_1;
                                                v10_4.f = v9_1;
                                                v10_4.j = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(v6_0, v10_4) != v2_2) {
                                                    v4_10 = v1_2;
                                                    v1_5 = v3_3;
                                                    v3_11 = v9_1;
                                                    v9_0 = v10_4;
                                                    v10_5 = v11_1;
                                                    v8_3 = v13_6;
                                                    v11_4 = v14_10;
                                                    v9_0.a = v8_3;
                                                    v9_0.b = v4_10;
                                                    v9_0.c = v1_5;
                                                    v9_0.d = v11_4;
                                                    v9_0.e = v10_5;
                                                    v9_0.f = v3_11;
                                                    v9_0.j = 8;
                                                    int v16_1 = v9_0;
                                                    int v9_2 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v16_1, 2, 0);
                                                    if (v9_2 != v2_2) {
                                                        v13_8 = v1_5;
                                                        v14_13 = v4_10;
                                                        v15_6 = v8_3;
                                                        v1_3 = v9_2;
                                                        v9_0 = v16_1;
                                                        if (!((Boolean) v1_3).booleanValue()) {
                                                            v4_11 = v9_0;
                                                            v1_2 = v14_13;
                                                            v9_1 = v3_11;
                                                            v3_3 = v13_8;
                                                            v13_6 = v15_6;
                                                            v11_1 = (v10_5 + 1);
                                                            v8_2 = v28_1;
                                                            v10_4 = v4_11;
                                                        } else {
                                                            v9_0.a = v15_6;
                                                            v9_0.b = v14_13;
                                                            v9_0.c = v13_8;
                                                            v9_0.d = v11_4;
                                                            v9_0.e = v10_5;
                                                            v9_0.f = v3_11;
                                                            v9_0.j = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(v6_0, v9_0) != v2_2) {
                                                                int v1_10 = v13_8;
                                                                Object v4_12 = v14_13;
                                                                Object v8_4 = v15_6;
                                                                String v11_5 = v11_4.getDesc();
                                                                if (v11_5 == null) {
                                                                    v11_5 = "";
                                                                }
                                                                int v14_14 = v11_5;
                                                                v9_0.a = v8_4;
                                                                v9_0.b = v4_12;
                                                                v9_0.c = v1_10;
                                                                v9_0.d = 0;
                                                                v9_0.e = v10_5;
                                                                v9_0.f = v3_11;
                                                                v9_0.j = 10;
                                                                String v19_2 = v9_0;
                                                                if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v14_14, 0, 0, 0, 0, v19_2, 30, 0) != v2_2) {
                                                                    v11_8 = v1_10;
                                                                    v13_10 = v4_12;
                                                                    v14_15 = v8_4;
                                                                    v9_0 = v19_2;
                                                                    v9_0.a = v14_15;
                                                                    v9_0.b = v13_10;
                                                                    v9_0.c = v11_8;
                                                                    v9_0.e = v10_5;
                                                                    v9_0.f = v3_11;
                                                                    v9_0.j = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(v6_0, v9_0) != v2_2) {
                                                                        v4_11 = v9_0;
                                                                        v1_2 = v13_10;
                                                                        v13_6 = v14_15;
                                                                        v9_1 = v3_11;
                                                                        v3_3 = v11_8;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                            }
                                            break;
                                    }
                                    v7_1 = v6_0;
                                    v19_0 = v10_4;
                                    v4_2 = v13_6;
                                }
                                v11_1++;
                                v13_6 = v4_2;
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        int v1_19 = v1_4.n();
                        String v3_14 = new StringBuilder();
                        v3_14.append("ai生成内容------");
                        v3_14.append(p27);
                        v3_14.append(" ");
                        com.yunke.util.j.c(v1_19, v3_14.toString());
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                        v9_0.a = this;
                        v1_2 = p25;
                        v9_0.b = p25;
                        v9_0.j = 1;
                        if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, p27, 0, 0, 0, 0, v9_0, 30, 0) != v2_2) {
                            v4_1 = this;
                        } else {
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            case 1:
                String v3_5 = ((String) v9_0.b);
                v4_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_2 = v3_5;
                break;
            case 2:
                String v3_2 = v9_0.f;
                v10_2 = v9_0.e;
                String v11_3 = ((java.util.List) v9_0.c);
                String v13_5 = ((String) v9_0.b);
                int v14_5 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                v19_0 = v9_0;
                v1_2 = v13_5;
                v13_6 = v14_5;
                v9_1 = v3_2;
                v7_1 = 1500;
                v3_3 = v11_3;
                break;
            case 3:
                v3_0 = v9_0.g;
                int v10_1 = v9_0.f;
                v11_1 = v9_0.e;
                v13_1 = ((java.util.List) v9_0.c);
                v14_1 = ((String) v9_0.b);
                v15_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                v1_1 = v10_1;
                break;
            case 4:
                v3_0 = v9_0.g;
                v10_0 = v9_0.f;
                v11_0 = v9_0.e;
                v13_1 = ((java.util.List) v9_0.c);
                v14_1 = ((String) v9_0.b);
                v15_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                break;
            case 5:
                v3_0 = v9_0.g;
                v10_0 = v9_0.f;
                v11_0 = v9_0.e;
                v13_1 = ((java.util.List) v9_0.c);
                v14_1 = ((String) v9_0.b);
                v15_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                v7_0 = 1500;
                break;
            case 6:
                v3_0 = v9_0.g;
                v10_0 = v9_0.f;
                v11_0 = v9_0.e;
                v13_1 = ((java.util.List) v9_0.c);
                v14_1 = ((String) v9_0.b);
                v15_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                v7_0 = 1500;
                break;
            case 7:
                v3_11 = v9_0.f;
                v10_5 = v9_0.e;
                v11_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v9_0.d);
                String v13_17 = ((java.util.List) v9_0.c);
                int v14_27 = ((String) v9_0.b);
                Object v15_16 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                v1_5 = v13_17;
                v4_10 = v14_27;
                v8_3 = v15_16;
                break;
            case 8:
                v3_11 = v9_0.f;
                v10_5 = v9_0.e;
                v11_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v9_0.d);
                v13_8 = ((java.util.List) v9_0.c);
                v14_13 = ((String) v9_0.b);
                v15_6 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                break;
            case 9:
                v3_11 = v9_0.f;
                v10_5 = v9_0.e;
                v11_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v9_0.d);
                v13_8 = ((java.util.List) v9_0.c);
                v14_13 = ((String) v9_0.b);
                v15_6 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                break;
            case 10:
                v3_11 = v9_0.f;
                v10_5 = v9_0.e;
                v11_8 = ((java.util.List) v9_0.c);
                v13_10 = ((String) v9_0.b);
                v14_15 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                break;
            case 11:
                v3_11 = v9_0.f;
                v10_5 = v9_0.e;
                v11_8 = ((java.util.List) v9_0.c);
                v13_10 = ((String) v9_0.b);
                v14_15 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v9_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v28_1 = 1;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object k(java.util.List p26, java.util.List p27, boolean p28, kotlin.coroutines.Continuation p29)
    {
        com.yunke.helper.script.WechatWakeUpSendMessageScript v2_0;
        String v1_1;
        if (!(p29 instanceof com.yunke.helper.script.WechatWakeUpSendMessageScript$g)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.WechatWakeUpSendMessageScript$g(this, p29);
        } else {
            v1_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$g) p29);
            com.yunke.helper.script.WechatWakeUpSendMessageScript v2_2 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript$g) p29).j;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatWakeUpSendMessageScript$g) p29).j = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v13_6;
        java.util.List v10_5;
        Object v9_0;
        Object v12_1;
        Object v9_1;
        Object v12_2;
        java.util.List v10_9;
        java.util.List v5_5;
        java.util.List v5_6;
        String v1_2;
        int v0_3;
        Object v6_0;
        String v11_2;
        String v13_1;
        boolean v4_0;
        String v14_10;
        String v11_5;
        boolean v4_2;
        java.util.List v10_2;
        int v0_5 = v1_1.h;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v4_1 = v1_1.j;
        int v8_1 = 1;
        if (!v4_1) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            if (com.yunke.helper.script.Script.a.v()) {
                v9_0 = p27.iterator();
                v10_2 = v1_1;
                v12_2 = v2_0;
                v11_2 = 0;
                v0_3 = p26;
                v1_2 = p27;
                v4_0 = p28;
                if (!v9_0.hasNext()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    String v11_3 = (v11_2 + v8_1);
                    String v13_4 = ((com.yunke.common.net.entity.WakeupCusEntity) v9_0.next());
                    String v14_0 = com.yunke.helper.script.Script.a;
                    if (v14_0.v()) {
                        String v14_1 = v14_0.n();
                        int v15_2 = v1_2.size();
                        java.util.List v5_0 = v13_4.getCusWxNickName();
                        Object v6_2 = new StringBuilder();
                        v6_2.append("正在处理第 ");
                        v6_2.append(v11_3);
                        v6_2.append(" / ");
                        v6_2.append(v15_2);
                        v6_2.append(" 个用户: ");
                        v6_2.append(v5_0);
                        com.yunke.util.j.c(v14_1, v6_2.toString());
                        Object v6_3 = v13_4.getCusWxAlias();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "entity.cusWxAlias");
                        String v7_4 = v13_4.getCusWxRemark();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "entity.cusWxRemark");
                        String v14_3 = v13_4.getCusWxNickName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_3, "entity.cusWxNickName");
                        int v15_4 = v14_3;
                        String v14_4 = v13_4.getCusWxId();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_4, "entity.cusWxId");
                        v10_2.a = v12_2;
                        v10_2.b = v0_3;
                        v10_2.c = v1_2;
                        v10_2.d = v9_0;
                        v10_2.e = v13_4;
                        v10_2.f = v4_0;
                        v10_2.g = v11_3;
                        v8_1 = 1;
                        v10_2.j = 1;
                        java.util.List v5_4 = v12_2;
                        String v7_5 = v13_4;
                        java.util.List v21_1 = v10_2;
                        Object v6_5 = v11_3;
                        java.util.List v10_4 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v6_3, v7_4, v15_4, v14_4, 0, 0, 0, 0, 0, 0, v21_1, 1008, 0);
                        if (v10_4 != v3_0) {
                            v13_6 = v0_3;
                            v12_2 = v5_4;
                            v11_2 = v6_5;
                            v0_5 = v10_4;
                            v5_5 = v21_1;
                            v10_5 = v7_5;
                            if (!((Boolean) v0_5).booleanValue()) {
                                v12_2.n(com.yunke.helper.script.WechatWakeUpSendMessageScript.b, String.valueOf(v10_5.getId()));
                                String v7_9 = com.yunke.helper.script.Script.a.n();
                                java.util.List v10_6 = v10_5.getCusWxNickName();
                                String v14_8 = new StringBuilder();
                                v14_8.append("搜索好友失败: ");
                                v14_8.append(v10_6);
                                v14_8.append("，跳过");
                                com.yunke.util.j.c(v7_9, v14_8.toString());
                                v10_2 = v5_5;
                                v0_3 = v13_6;
                                Object v6 = 3;
                            } else {
                                v5_5.a = v12_2;
                                v5_5.b = v13_6;
                                v5_5.c = v1_2;
                                v5_5.d = v9_0;
                                v5_5.e = v10_5;
                                v5_5.f = v4_0;
                                v5_5.g = v11_2;
                                v5_5.j = 2;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v5_5) != v3_0) {
                                    v11_5 = v1_2;
                                    v1_1 = v5_5;
                                    v5_6 = v9_0;
                                    v9_1 = v4_0;
                                    v4_2 = v11_2;
                                    v14_10 = v12_2;
                                    v12_1 = v13_6;
                                    if (com.yunke.helper.script.Script.a.v()) {
                                        String v7_10;
                                        Object v6_12 = String.valueOf(v10_5.getId());
                                        if (v9_1 == null) {
                                            v7_10 = "";
                                        } else {
                                            v7_10 = v10_5.getAiReplyContent();
                                        }
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_10, "if (isAiMaterial) entity.aiReplyContent else \"\"");
                                        v1_1.a = v14_10;
                                        v1_1.b = v12_1;
                                        v1_1.c = v11_5;
                                        v1_1.d = v5_6;
                                        v1_1.e = 0;
                                        v1_1.f = v9_1;
                                        v1_1.g = v4_2;
                                        v1_1.j = 3;
                                        if (v14_10.j(v6_12, v12_1, v7_10, v1_1) != v3_0) {
                                            v10_9 = v5_6;
                                            v13_1 = v14_10;
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "发送完毕，准备上传执行日志log ");
                                            v1_1.a = v13_1;
                                            v1_1.b = v12_1;
                                            v1_1.c = v11_5;
                                            v1_1.d = v10_9;
                                            v1_1.f = v9_1;
                                            v1_1.g = v4_2;
                                            v6_0 = 4;
                                            v1_1.j = 4;
                                            int v19_2 = v1_1;
                                            if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v19_2, 2, 0) != v3_0) {
                                                v1_2 = v11_5;
                                                v11_2 = v4_2;
                                                v4_0 = v9_1;
                                                v9_0 = v10_9;
                                                v10_2 = v19_2;
                                                java.util.List v5 = v6_0;
                                                v0_3 = v12_1;
                                                v12_2 = v13_1;
                                            }
                                        }
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_1 == 1) {
                boolean v4_4 = v1_1.g;
                Object v9_2 = v1_1.f;
                v10_5 = ((com.yunke.common.net.entity.WakeupCusEntity) v1_1.e);
                String v11_7 = ((java.util.Iterator) v1_1.d);
                Object v12_5 = ((java.util.List) v1_1.c);
                v13_6 = ((java.util.List) v1_1.b);
                String v14_12 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v11_2 = v4_4;
                v4_0 = v9_2;
                v9_0 = v11_7;
                v5_5 = v1_1;
                v1_2 = v12_5;
                v12_2 = v14_12;
            } else {
                if (v4_1 == 2) {
                    v4_2 = v1_1.g;
                    v9_1 = v1_1.f;
                    v10_5 = ((com.yunke.common.net.entity.WakeupCusEntity) v1_1.e);
                    String v11_9 = ((java.util.Iterator) v1_1.d);
                    Object v12_7 = ((java.util.List) v1_1.c);
                    v13_6 = ((java.util.List) v1_1.b);
                    v14_10 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v5_6 = v11_9;
                    v11_5 = v12_7;
                } else {
                    if (v4_1 == 3) {
                        v4_2 = v1_1.g;
                        v9_1 = v1_1.f;
                        v10_9 = ((java.util.Iterator) v1_1.d);
                        v11_5 = ((java.util.List) v1_1.c);
                        v12_1 = ((java.util.List) v1_1.b);
                        v13_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_5);
                    } else {
                        if (v4_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            boolean v4_6 = v1_1.g;
                            Object v9_3 = v1_1.f;
                            java.util.List v10_1 = ((java.util.Iterator) v1_1.d);
                            String v11_1 = ((java.util.List) v1_1.c);
                            v12_1 = ((java.util.List) v1_1.b);
                            v13_1 = ((com.yunke.helper.script.WechatWakeUpSendMessageScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_5);
                            v10_2 = v1_1;
                            v1_2 = v11_1;
                            v11_2 = v4_6;
                            v4_0 = v9_3;
                            v9_0 = v10_1;
                            v6_0 = 4;
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object l(com.yunke.common.net.entity.TaskEntity p6, java.util.List p7, boolean p8, kotlin.coroutines.Continuation p9)
    {
        if (com.yunke.helper.util.g.P()) {
            kotlinx.coroutines.CoroutineDispatcher v0_1 = com.yunke.helper.script.Script.a;
            com.yunke.helper.script.WechatWakeUpSendMessageScript$h v1_10 = v0_1.n();
            int v2_7 = com.yunke.util.GsonUtils.a.d(p7);
            StringBuilder v3_0 = new StringBuilder();
            v3_0.append("--WechatWakeUpSendMessageScript--111--wakeupInfo--");
            v3_0.append(v2_7);
            com.yunke.util.j.c(v1_10, v3_0.toString());
            com.yunke.helper.script.WechatWakeUpSendMessageScript$h v1_0 = p6.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "taskEntity.taskKey");
            com.yunke.helper.script.WechatWakeUpSendMessageScript.b = v1_0;
            com.yunke.helper.task.TaskId.get().mTaskKey = p6.getTaskKey();
            com.yunke.helper.script.WechatWakeUpSendMessageScript$h v1_2 = p6.getCondition();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "taskEntity.condition");
            com.yunke.helper.script.WechatWakeUpSendMessageScript.d = v1_2;
            com.yunke.helper.script.WechatWakeUpSendMessageScript.g = 0;
            if (com.yunke.helper.script.WechatWakeUpSendMessageScript.b.length() != 0) {
                com.yunke.helper.script.WechatWakeUpSendMessageScript$h v1_6 = com.yunke.helper.script.WechatWakeUpSendMessageScript.c;
                if ((v1_6 != null) && (v1_6.length() != 0)) {
                    com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT_WAKE_UP_MSG");
                    com.yunke.util.j.c(v0_1.n(), "--WechatWakeUpSendMessageScript--222");
                    return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.WechatWakeUpSendMessageScript$h(p8, p7, p6, 0), p9);
                } else {
                    return this.g("登录信息异常", p8, p9);
                }
            } else {
                return this.g("任务异常", p8, p9);
            }
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return "当前系统不适配，请联系管理员";
        }
    }

    public final void n(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        com.yunke.common.net.g v0_4 = com.yunke.helper.script.Script.a.n();
        int v1_7 = new StringBuilder();
        v1_7.append("updateTaskStatus---key:");
        v1_7.append(p4);
        v1_7.append("--id:");
        v1_7.append(p5);
        com.yunke.util.j.c(v0_4, v1_7.toString());
        com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.helper.script.WechatWakeUpSendMessageScript.c).taskKey(p4).num(1).doStatus(2).setCusId(p5)).enqueue(new com.yunke.helper.script.WechatWakeUpSendMessageScript$updateTaskStatus$1());
        return;
    }
}
