package com.yunke.helper.script;
public final class WechatGetChattingContentScript {
    public static final com.yunke.helper.script.WechatGetChattingContentScript a;
    private static java.util.ArrayList b;
    private static java.util.ArrayList c;
    private static com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity d;
    private static com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody e;
    private static boolean f;
    private static String g;
    private static boolean h;
    public static final int i;

    static WechatGetChattingContentScript()
    {
        com.yunke.helper.script.WechatGetChattingContentScript.a = new com.yunke.helper.script.WechatGetChattingContentScript();
        com.yunke.helper.script.WechatGetChattingContentScript.g = "";
        com.yunke.helper.script.WechatGetChattingContentScript.i = 8;
        return;
    }

    private WechatGetChattingContentScript()
    {
        return;
    }

    public static final synthetic com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody a()
    {
        return com.yunke.helper.script.WechatGetChattingContentScript.e;
    }

    public static final synthetic String b()
    {
        return com.yunke.helper.script.WechatGetChattingContentScript.g;
    }

    public static final synthetic void c(java.util.ArrayList p0)
    {
        com.yunke.helper.script.WechatGetChattingContentScript.c = p0;
        return;
    }

    public final Object d(kotlin.coroutines.Continuation p6)
    {
        Object v0_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_2 = com.yunke.helper.script.WechatGetChattingContentScript.e;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
            v2_2 = 0;
        }
        com.yunke.helper.script.WechatGetChattingContentScript$chattingAnalysis$2 v1_0 = com.yunke.util.GsonUtils.a.d(v2_2);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("----分析---chattingAnalysis--HttpService.WXZ_HOST--https://crm.yunkecn.com/wxz/-----body--");
        v2_1.append(v1_0);
        com.yunke.util.j.c(v0_1, v2_1.toString());
        kotlin.Unit v6_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.WechatGetChattingContentScript$chattingAnalysis$2(0), p6);
        if (v6_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v6_1;
        }
    }

    public final boolean e(java.util.List p8, java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "lastNews");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "newsList");
        String v0_11 = com.yunke.helper.script.WechatGetChattingContentScript.d;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("entity");
            v0_11 = 0;
        }
        if (!v0_11.h()) {
            if ((!p8.isEmpty()) && (!p9.isEmpty())) {
                if (p9.size() >= p8.size()) {
                    String v0_10 = com.yunke.helper.script.Script.a;
                    int v2_1 = v0_10.n();
                    int v3_3 = com.yunke.util.GsonUtils.a;
                    boolean v4_8 = v3_3.d(kotlin.collections.CollectionsKt.takeLast(p9, p8.size()));
                    int v5_3 = new StringBuilder();
                    v5_3.append("---最新的10条:");
                    v5_3.append(v4_8);
                    com.yunke.util.j.c(v2_1, v5_3.toString());
                    if ((!com.yunke.helper.script.WechatGetChattingContentScript.f) && (p9.size() > p8.size())) {
                        String v0_12 = v0_10.n();
                        int v2_5 = v3_3.d(p9.subList(0, 10));
                        int v3_5 = new StringBuilder();
                        v3_5.append("---排重前10条:");
                        v3_5.append(v2_5);
                        com.yunke.util.j.c(v0_12, v3_5.toString());
                    }
                    if ((com.yunke.helper.script.WechatGetChattingContentScript.f) || (p9.size() <= p8.size())) {
                        String v0_17 = kotlin.collections.CollectionsKt.takeLast(p9, p8.size());
                    } else {
                        v0_17 = p9.subList(0, 10);
                    }
                    String v0_2;
                    String v0_18 = kotlin.collections.CollectionsKt.zip(v0_17, p8);
                    if ((v0_18 == null) || (!v0_18.isEmpty())) {
                        String v0_19 = v0_18.iterator();
                        while (v0_19.hasNext()) {
                            int v3_9 = ((kotlin.Pair) v0_19.next());
                            boolean v4_12 = ((com.yunke.common.net.request.gptChatting.GptChatRecords) v3_9.component1());
                            int v3_11 = ((com.yunke.common.net.request.gptChatting.GptChatRecords) v3_9.component2());
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v4_12.getRole(), v3_11.getRole())) || (!kotlin.jvm.internal.Intrinsics.areEqual(v4_12.getContent(), v3_11.getContent()))) {
                                v0_2 = 0;
                            }
                        }
                        v0_2 = 1;
                    }
                    com.yunke.helper.script.WechatGetChattingContentScript.f = 1;
                    if (v0_2 != null) {
                        String v0_3 = p9.iterator();
                        int v3_2 = 0;
                        while (v0_3.hasNext()) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.request.gptChatting.GptChatRecords) v0_3.next()).getContent(), ((com.yunke.common.net.request.gptChatting.GptChatRecords) kotlin.collections.CollectionsKt.first(p8)).getContent())) {
                                v3_2++;
                            }
                            if ((v3_2 != -1) && ((p8.size() + v3_2) <= p9.size())) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---重复了，直接return");
                                com.yunke.helper.script.WechatGetChattingContentScript.b = new java.util.ArrayList(p9.subList(0, v3_2));
                                return 1;
                            }
                        }
                        v3_2 = -1;
                    }
                } else {
                    return 0;
                }
            }
            return 0;
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前设置的可重复分析---");
            return 0;
        }
    }

    public final Object f(String p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getChatHistory--");
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.WechatGetChattingContentScript$getChatHistory$2(p4, 0), p5);
    }

    public final com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity g()
    {
        com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity v0_3 = com.yunke.common.utils.b0.h("key_chatting_analysis", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "json");
        if (v0_3.length() != 0) {
            com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity v0_2 = ((com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity) com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity));
            if (v0_2 != null) {
                return v0_2;
            } else {
                return new com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity(0, 0, 0, 7, 0);
            }
        } else {
            return new com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity(0, 0, 0, 7, 0);
        }
    }

    public final Object h(com.yunke.util.h p33, kotlin.coroutines.Continuation p34)
    {
        kotlin.Unit v1_2;
        int v2_0;
        if (!(p34 instanceof com.yunke.helper.script.WechatGetChattingContentScript$a)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.WechatGetChattingContentScript$a(this, p34);
        } else {
            v1_2 = ((com.yunke.helper.script.WechatGetChattingContentScript$a) p34);
            int v2_19 = ((com.yunke.helper.script.WechatGetChattingContentScript$a) p34).j;
            if ((v2_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatGetChattingContentScript$a) p34).j = (v2_19 - -2147483648);
                v2_0 = this;
            }
        }
        int v13_11;
        String v3_14;
        String v8_25;
        int v13_27;
        String v6_1;
        String v21_0;
        String v6_13;
        int v0_11;
        int v20_1;
        int v13_9;
        String v8_4;
        String v22;
        String v6_17;
        int v0_8;
        kotlin.Unit v1_3;
        int v13_3;
        kotlin.Unit v9_1;
        kotlin.Unit v1_7;
        int v0_5;
        String v8_24;
        int v2_2;
        String v8_6;
        long v14_1;
        int v23_0;
        int v4_1;
        int v13_23;
        int v4_19;
        int v2_3;
        int v0_4;
        String v3_12;
        int v4_24;
        String v10_3;
        String v5_0;
        int v4_21;
        String v25_4;
        String v8_8;
        StringBuilder v24_0;
        String v6_3;
        kotlin.Unit v9_13;
        String v3_11;
        int v28_0;
        String v6_16;
        String v3_7;
        String v6_11;
        int v11_7;
        int v4_22;
        int v0_35;
        kotlin.Unit v9_5;
        String v6_8;
        int v0_32;
        String v21_1;
        kotlin.Unit v9_3;
        int v0_12 = v1_2.h;
        String v3_10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v11_1 = "entity";
        long v14_3 = "ID_SEND_KEYS_NEWS";
        int v15_2 = "TextView";
        int v34_1 = 10;
        String v12_0 = "头像";
        String v5_1 = "ImageView";
        String v10_5 = "";
        int v16 = 1;
        switch (v1_2.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_12);
                int v0_22 = new kotlin.jvm.internal.Ref$ObjectRef();
                int v4_9 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                String v6_10 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_10, "ID_CHAT_LIST");
                int v4_11 = v4_9.V(v6_10).P(100);
                v0_22.element = v4_11;
                if (v4_11 == 0) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    v6_11 = p33;
                    p33.b = "";
                    if (v4_11.getChildCount() <= 0) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---没数据--");
                        return kotlin.Unit.INSTANCE;
                    } else {
                        int v4_14 = com.yunke.helper.script.Script.a.n();
                        String v8_17 = ((com.yunke.rpa.uni.UiObject) v0_22.element).getChildCount();
                        kotlin.Unit v9_11 = new StringBuilder();
                        v9_11.append("--rv.childCount--");
                        v9_11.append(v8_17);
                        com.yunke.util.j.c(v4_14, v9_11.toString());
                        v9_5 = v0_22;
                        v0_5 = (((com.yunke.rpa.uni.UiObject) v0_22.element).getChildCount() - 1);
                        v8_4 = -1;
                        v4_19 = v2_0;
                        while (v8_4 < v0_5) {
                            String v8_19 = com.yunke.helper.script.Script.a;
                            int v13_17 = v8_19.n();
                            int v2_9 = new StringBuilder();
                            com.yunke.helper.script.Script v33_6 = v8_19;
                            v2_9.append("---index--");
                            v2_9.append(v0_5);
                            com.yunke.util.j.c(v13_17, v2_9.toString());
                            v8_8 = ((com.yunke.rpa.uni.UiObject) v9_5.element).o(v0_5);
                            if (v8_8 == null) {
                                v22 = v5_1;
                                v21_0 = v10_5;
                                v20_1 = v11_1;
                                v2_2 = v14_3;
                                v14_1 = v15_2;
                                int v15 = 0;
                                v5_0 = v3_10;
                                v3_7 = 0;
                                if (v3_7 == null) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--fff---ffff");
                                }
                                v0_5--;
                                v3_10 = v5_0;
                                v15_2 = v14_1;
                                v8_4 = -1;
                                v11_1 = v20_1;
                                v10_5 = v21_0;
                                v5_1 = v22;
                                v34_1 = 10;
                                v16 = 1;
                                v14_3 = v2_2;
                            } else {
                                int v2_13 = com.yunke.rpa.api.By.a;
                                int v13_20 = v8_8.N(v2_13.q(v5_1).x(v12_0));
                                if (v13_20 == 0) {
                                    v22 = v5_1;
                                    v21_0 = v10_5;
                                    v20_1 = v11_1;
                                    v24_0 = v14_3;
                                    v23_0 = v15_2;
                                    v5_0 = v3_10;
                                    v10_3 = 0;
                                    if (v10_3 != null) {
                                        v14_1 = v23_0;
                                        v2_2 = v24_0;
                                        v15 = 0;
                                    } else {
                                        String v10_4 = com.yunke.helper.script.Script.a;
                                        com.yunke.util.j.c(v10_4.n(), "---当前头像为空，不处理---");
                                        v14_1 = v23_0;
                                        int v13_6 = com.yunke.rpa.api.By.a.q(v14_1);
                                        int v15_0 = com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS;
                                        v2_2 = v24_0;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_0, v2_2);
                                        String v3_2 = v8_8.N(v13_6.V(v15_0));
                                        if ((v3_2 == null) || (v3_2.getText() == null)) {
                                        } else {
                                            if (kotlin.text.StringsKt.contains$default(String.valueOf(v3_2.getText()), "撤回了一条", 0, 2, 0)) {
                                                com.yunke.util.j.c(v10_4.n(), "--当前撤回消息，不做异常处理--");
                                            }
                                        }
                                    }
                                    v3_7 = kotlin.Unit.INSTANCE;
                                } else {
                                    int v11_4;
                                    v20_1 = v11_1;
                                    v21_1 = v12_0;
                                    v22 = v5_1;
                                    if (v13_20.l().left > 200) {
                                        v11_4 = "user";
                                    } else {
                                        v11_4 = "friend";
                                    }
                                    int v23_1;
                                    String v12_2 = v13_20.getContentDescription();
                                    if (v12_2 != null) {
                                        v23_1 = v12_2;
                                    } else {
                                        v23_1 = v10_5;
                                    }
                                    int v2_14 = v2_13.q(v15_2);
                                    String v12_3 = com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, v14_3);
                                    int v2_16 = v8_8.N(v2_14.V(v12_3));
                                    if (v2_16 == 0) {
                                        v5_0 = v3_10;
                                        v24_0 = v14_3;
                                        v23_0 = v15_2;
                                        v12_0 = v21_1;
                                        v21_0 = v10_5;
                                        com.yunke.util.j.c(v33_6.n(), "----当前没有文字---");
                                        v10_3 = kotlin.Unit.INSTANCE;
                                    } else {
                                        int v2_18 = String.valueOf(v2_16.getText());
                                        if (com.yunke.helper.script.WechatGetChattingContentScript.h) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_4, "friend")) {
                                                v24_0 = v14_3;
                                                v23_0 = v15_2;
                                                String v12_7 = new StringBuilder();
                                                v12_7.append("我：");
                                                v12_7.append(v2_18);
                                                v2_18 = v12_7.toString();
                                            } else {
                                                v23_0 = v15_2;
                                                v24_0 = v14_3;
                                                String v12_10 = v23_1.subSequence(0, kotlin.text.StringsKt.lastIndexOf$default(v23_1, "头像", 0, 0, 6, 0)).toString();
                                                long v14_7 = new StringBuilder();
                                                v14_7.append(v12_10);
                                                v14_7.append("：");
                                                v14_7.append(v2_18);
                                                v2_18 = v14_7.toString();
                                            }
                                        } else {
                                            v24_0 = v14_3;
                                            v23_0 = v15_2;
                                        }
                                        if (android.text.TextUtils.isEmpty(v2_18)) {
                                            v5_0 = v3_10;
                                            v12_0 = v21_1;
                                            v21_0 = v10_5;
                                            com.yunke.util.j.c(v33_6.n(), "---当前文字为空，不加入---");
                                        } else {
                                            v6_11.b = v2_18;
                                            String v25_1 = v3_10;
                                            if ((!kotlin.text.StringsKt.endsWith$default(v2_18, "\"", 0, 2, 0)) || (v2_18.length() > 3)) {
                                                String v3_17 = v33_6.n();
                                                String v12_17 = new StringBuilder();
                                                v12_17.append("-----当前对比的内容：");
                                                v12_17.append(v2_18);
                                                com.yunke.util.j.c(v3_17, v12_17.toString());
                                                String v3_18 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                if (v3_18 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                    v3_18 = 0;
                                                }
                                                if ((v3_18 == null) || (!v3_18.isEmpty())) {
                                                    String v3_19 = v3_18.iterator();
                                                    while (v3_19.hasNext()) {
                                                        String v12_22 = ((com.yunke.common.net.request.gptChatting.GptChatRecords) v3_19.next());
                                                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v12_22.getContent(), v2_18)) && (kotlin.jvm.internal.Intrinsics.areEqual(v12_22.getRole(), v11_4))) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前包含，舍弃掉---");
                                                        }
                                                    }
                                                    String v3_22 = com.yunke.helper.script.Script.a.n();
                                                    String v12_26 = new StringBuilder();
                                                    v12_26.append("---当前不包含，加入--");
                                                    v12_26.append(v11_4);
                                                    v12_26.append("---content:");
                                                    v12_26.append(v2_18);
                                                    com.yunke.util.j.c(v3_22, v12_26.toString());
                                                    String v3_23 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                    if (v3_23 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                        v3_23 = 0;
                                                    }
                                                    v3_23.add(new com.yunke.common.net.request.gptChatting.GptChatRecords(v11_4, v2_18));
                                                    int v2_22 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                    if (v2_22 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                        v2_22 = 0;
                                                    }
                                                    if (v2_22.size() > 0) {
                                                        int v2_24 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                        if (v2_24 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                            v2_24 = 0;
                                                        }
                                                        if ((v2_24.size() % 10) == 0) {
                                                            int v2_27 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                            if (v2_27 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                                v2_27 = 0;
                                                            }
                                                            int v2_29 = (v2_27.size() * 100);
                                                            String v3_24 = com.yunke.helper.script.WechatGetChattingContentScript.d;
                                                            if (v3_24 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v20_1);
                                                                v3_24 = 0;
                                                            }
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().e(v10_5, kotlin.ranges.RangesKt.coerceAtMost((v2_29 / v3_24.f()), 99));
                                                        }
                                                    }
                                                }
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_4, "friend")) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v11_4, "user")) {
                                                        int v2_37 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                        if (v2_37 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                            v2_37 = 0;
                                                        }
                                                        if (android.text.TextUtils.isEmpty(v2_37.getThirdUserId())) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----去获取信息---");
                                                            v1_2.a = v4_19;
                                                            v1_2.b = v6_11;
                                                            v1_2.c = v9_5;
                                                            v1_2.d = v8_8;
                                                            v1_2.e = v13_20;
                                                            v1_2.f = v11_4;
                                                            v1_2.g = v0_5;
                                                            v1_2.j = v16;
                                                            v5_0 = v25_1;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_2) != v5_0) {
                                                                v13_11 = v6_11;
                                                                v6_8 = v13_20;
                                                                v3_12 = v1_2;
                                                                v1_3 = v0_5;
                                                                v0_11 = v4_19;
                                                                v4_1 = v11_4;
                                                                v3_12.a = v0_11;
                                                                v3_12.b = v13_11;
                                                                v3_12.c = v9_5;
                                                                v3_12.d = v8_8;
                                                                v3_12.e = v6_8;
                                                                v3_12.f = v4_1;
                                                                v3_12.g = v1_3;
                                                                v3_12.j = 2;
                                                                int v28_2 = v3_12;
                                                                String v25_2 = v6_8;
                                                                if (com.yunke.rpa.uni.UiObject.B(v25_2, 0, 0, v28_2, 3, 0) != v5_0) {
                                                                    v6_3 = v25_2;
                                                                    v3_11 = v28_2;
                                                                    v3_11.a = v0_11;
                                                                    v3_11.b = v13_11;
                                                                    v3_11.c = v9_5;
                                                                    v3_11.d = v8_8;
                                                                    v3_11.e = v6_3;
                                                                    v3_11.f = v4_1;
                                                                    v3_11.g = v1_3;
                                                                    v3_11.j = 3;
                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v3_11) != v5_0) {
                                                                        v11_7 = com.yunke.helper.script.WechatGetChattingContentScript.a.j();
                                                                        if ((((CharSequence) v11_7.getFirst()).length() != 0) || (((CharSequence) v11_7.getSecond()).length() != 0)) {
                                                                            v12_0 = v21_1;
                                                                            v2_3 = v22;
                                                                            v6_16 = v8_8;
                                                                            v8_24 = v9_5;
                                                                            v9_13 = v13_11;
                                                                            v13_27 = v0_11;
                                                                            v0_35 = v1_3;
                                                                            v1_2 = v3_11;
                                                                            String v3_40 = com.yunke.helper.script.Script.a;
                                                                            long v14_26 = v3_40.n();
                                                                            int v15_5 = v11_7.getFirst();
                                                                            v22 = v2_3;
                                                                            int v2_44 = v11_7.getSecond();
                                                                            com.yunke.helper.script.Script v33_7 = v3_40;
                                                                            String v3_42 = new StringBuilder();
                                                                            v21_0 = v10_5;
                                                                            v3_42.append("-----headFriendInfo---");
                                                                            v3_42.append(v15_5);
                                                                            v3_42.append("--");
                                                                            v3_42.append(v2_44);
                                                                            com.yunke.util.j.c(v14_26, v3_42.toString());
                                                                            if ((!android.text.TextUtils.isEmpty(((CharSequence) v11_7.getFirst()))) && (!android.text.TextUtils.isEmpty(((CharSequence) v11_7.getSecond())))) {
                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "friend")) {
                                                                                    int v2_53 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                                    if (v2_53 == 0) {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                                        v2_53 = 0;
                                                                                    }
                                                                                    v2_53.setThirdUserNickName(((String) v11_7.getFirst()));
                                                                                    int v2_54 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                                    if (v2_54 == 0) {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                                        v2_54 = 0;
                                                                                    }
                                                                                    v2_54.setThirdUserId(((String) v11_7.getSecond()));
                                                                                } else {
                                                                                    int v2_55 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                                    if (v2_55 == 0) {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                                        v2_55 = 0;
                                                                                    }
                                                                                    v2_55.setThirdFriendNickName(((String) v11_7.getFirst()));
                                                                                    int v2_56 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                                    if (v2_56 == 0) {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                                        v2_56 = 0;
                                                                                    }
                                                                                    v2_56.setThirdFriendId(((String) v11_7.getSecond()));
                                                                                }
                                                                            }
                                                                            com.yunke.util.j.c(v33_7.n(), "-----返回---");
                                                                            v1_2.a = v13_27;
                                                                            v1_2.b = v9_13;
                                                                            v1_2.c = v8_24;
                                                                            v1_2.d = v6_16;
                                                                            v1_2.e = 0;
                                                                            v1_2.f = 0;
                                                                            v1_2.g = v0_35;
                                                                            v1_2.j = 8;
                                                                            if (kotlinx.coroutines.DelayKt.delay(500, v1_2) != v5_0) {
                                                                                v4_22 = v0_35;
                                                                                com.yunke.rpa.api.By.a.f();
                                                                                v1_2.a = v13_27;
                                                                                v1_2.b = v9_13;
                                                                                v1_2.c = v8_24;
                                                                                v1_2.d = v6_16;
                                                                                v1_2.g = v4_22;
                                                                                v1_2.j = 9;
                                                                                if (kotlinx.coroutines.DelayKt.delay(500, v1_2) != v5_0) {
                                                                                    v8_8 = v6_16;
                                                                                    v6_13 = v13_27;
                                                                                    v13_23 = v8_24;
                                                                                    ((com.yunke.rpa.uni.UiObject) v13_23.element).refresh();
                                                                                    int v0_41 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                                    if (v0_41 == 0) {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                                        v0_41 = 0;
                                                                                    }
                                                                                    if (android.text.TextUtils.isEmpty(v0_41.getThirdUserId())) {
                                                                                        v0_5 = v4_22;
                                                                                        v4_19 = v6_13;
                                                                                        v6_11 = v9_13;
                                                                                        v9_5 = v13_23;
                                                                                        int v13_29 = com.yunke.helper.script.WechatGetChattingContentScript.c;
                                                                                        if (v13_29 == 0) {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("lastChatList");
                                                                                            v13_29 = 0;
                                                                                        }
                                                                                        long v14_0 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                                                        if (v14_0 == 0) {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                                                            v14_0 = 0;
                                                                                        }
                                                                                        if (!com.yunke.helper.script.WechatGetChattingContentScript.a.e(v13_29, v14_0)) {
                                                                                            String v10_1 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                                                            if (v10_1 == null) {
                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                                                                v10_1 = 0;
                                                                                            }
                                                                                            String v10_2 = v10_1.size();
                                                                                            int v13_0 = com.yunke.helper.script.WechatGetChattingContentScript.d;
                                                                                            if (v13_0 == 0) {
                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v20_1);
                                                                                                v13_0 = 0;
                                                                                            }
                                                                                            if (v10_2 < v13_0.f()) {
                                                                                            } else {
                                                                                                return kotlin.Unit.INSTANCE;
                                                                                            }
                                                                                        } else {
                                                                                            return kotlin.Unit.INSTANCE;
                                                                                        }
                                                                                    } else {
                                                                                        int v0_44 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                                        if (v0_44 == 0) {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                                            v0_44 = 0;
                                                                                        }
                                                                                        if (android.text.TextUtils.isEmpty(v0_44.getThirdFriendId())) {
                                                                                        } else {
                                                                                            String v10_10 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                                            if (v10_10 == null) {
                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                                                v10_10 = 0;
                                                                                            }
                                                                                            String v10_11 = v10_10.getThirdFriendId();
                                                                                            int v11_16 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                                            if (v11_16 == 0) {
                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                                                v11_16 = 0;
                                                                                            }
                                                                                            int v11_17 = v11_16.getThirdUserId();
                                                                                            long v14_28 = new StringBuilder();
                                                                                            v14_28.append(v10_11);
                                                                                            v14_28.append(v11_17);
                                                                                            String v10_12 = v14_28.toString();
                                                                                            v1_2.a = v6_13;
                                                                                            v1_2.b = v9_13;
                                                                                            v1_2.c = v13_23;
                                                                                            v1_2.d = v8_8;
                                                                                            v1_2.g = v4_22;
                                                                                            v1_2.j = v34_1;
                                                                                            if (com.yunke.helper.script.WechatGetChattingContentScript.a.f(v10_12, v1_2) != v5_0) {
                                                                                            } else {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----headFriendInfo---重新获取数据");
                                                                            v3_11.a = v0_11;
                                                                            v3_11.b = v13_11;
                                                                            v3_11.c = v9_5;
                                                                            v3_11.d = v8_8;
                                                                            v3_11.e = v6_3;
                                                                            v3_11.f = v4_1;
                                                                            v3_11.g = v1_3;
                                                                            v3_11.j = 4;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v3_11) != v5_0) {
                                                                                v2_3 = v22;
                                                                                v12_0 = v21_1;
                                                                                String v25_3 = v8_8.N(com.yunke.rpa.api.By.a.q(v2_3).x(v12_0));
                                                                                if (v25_3 == null) {
                                                                                    v25_4 = v6_3;
                                                                                    v6_1 = v8_8;
                                                                                    v8_6 = v9_5;
                                                                                    v9_3 = v13_11;
                                                                                    v13_9 = v0_11;
                                                                                    v0_8 = v1_3;
                                                                                    v1_7 = 0;
                                                                                    if (v1_7 != null) {
                                                                                        v4_24 = v0_8;
                                                                                        v0_4 = v13_9;
                                                                                        v13_3 = v9_3;
                                                                                        v9_1 = v8_6;
                                                                                        v8_25 = v6_1;
                                                                                        v6_17 = v4_1;
                                                                                        v1_2 = v3_11;
                                                                                        v1_2.a = v0_4;
                                                                                        v1_2.b = v13_3;
                                                                                        v1_2.c = v9_1;
                                                                                        v1_2.d = v8_25;
                                                                                        v1_2.e = v6_17;
                                                                                        v1_2.f = 0;
                                                                                        v1_2.g = v4_24;
                                                                                        v1_2.j = 7;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v1_2) != v5_0) {
                                                                                            v11_7 = com.yunke.helper.script.WechatGetChattingContentScript.a.j();
                                                                                            v13_27 = v0_4;
                                                                                            v0_35 = v4_24;
                                                                                            v4_1 = v6_17;
                                                                                            v6_16 = v8_25;
                                                                                            v8_24 = v9_1;
                                                                                            v9_13 = v13_3;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        v3_11.a = v13_9;
                                                                                        v3_11.b = v9_3;
                                                                                        v3_11.c = v8_6;
                                                                                        v3_11.d = v6_1;
                                                                                        v3_11.e = v4_1;
                                                                                        v3_11.f = 0;
                                                                                        v3_11.g = v0_8;
                                                                                        v3_11.j = 6;
                                                                                        int v28_4 = v3_11;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v25_4, 0, 0, v28_4, 3, 0) != v5_0) {
                                                                                            v1_2 = v28_4;
                                                                                            v4_24 = v0_8;
                                                                                            v0_4 = v13_9;
                                                                                            v13_3 = v9_3;
                                                                                            v9_1 = v8_6;
                                                                                            v8_25 = v6_1;
                                                                                            v6_17 = v4_1;
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    v3_11.a = v0_11;
                                                                                    v3_11.b = v13_11;
                                                                                    v3_11.c = v9_5;
                                                                                    v3_11.d = v8_8;
                                                                                    v3_11.e = v6_3;
                                                                                    v3_11.f = v4_1;
                                                                                    v3_11.g = v1_3;
                                                                                    v3_11.j = 5;
                                                                                    v28_0 = v3_11;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v25_3, 0, 0, v28_0, 3, 0) != v5_0) {
                                                                                        v25_4 = v6_3;
                                                                                        v6_1 = v8_8;
                                                                                        v8_6 = v9_5;
                                                                                        v9_3 = v13_11;
                                                                                        v13_9 = v0_11;
                                                                                        v0_8 = v1_3;
                                                                                        v1_7 = kotlin.Unit.INSTANCE;
                                                                                        v3_11 = v28_0;
                                                                                    } else {
                                                                                    }
                                                                                }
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
                                                    v12_0 = v21_1;
                                                    v5_0 = v25_1;
                                                    v21_0 = v10_5;
                                                } else {
                                                    int v2_33 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                    if (v2_33 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                        v2_33 = 0;
                                                    }
                                                    if (!android.text.TextUtils.isEmpty(v2_33.getThirdFriendId())) {
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.c(v33_6.n(), "当前是语音类型，过滤掉");
                                                v12_0 = v21_1;
                                                v5_0 = v25_1;
                                                v21_0 = v10_5;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        v5_0 = v3_10;
                        int v0_25 = com.yunke.helper.script.Script.a;
                        com.yunke.util.j.c(v0_25.n(), "----准备滑动---");
                        if (!v6_11.c()) {
                            com.yunke.util.j.c(v0_25.n(), "---到达聊天界面底部--");
                            return kotlin.Unit.INSTANCE;
                        } else {
                            ((com.yunke.rpa.uni.UiObject) v9_5.element).z0();
                            v1_2.a = v4_19;
                            v1_2.b = v6_11;
                            v3_14 = 0;
                            v1_2.c = 0;
                            v1_2.d = 0;
                            v1_2.j = 11;
                            if (kotlinx.coroutines.DelayKt.delay(1800, v1_2) != v5_0) {
                                v0_32 = v4_19;
                                v4_21 = v6_11;
                                v1_2.a = v3_14;
                                v1_2.b = v3_14;
                                v1_2.j = 12;
                                if (v0_32.h(v4_21, v1_2) != v5_0) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                }
                            } else {
                            }
                        }
                    }
                }
            case 1:
                v4_1 = ((String) v1_2.f);
                v6_8 = ((com.yunke.rpa.uni.UiObject) v1_2.e);
                v8_8 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v9_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v13_11 = ((com.yunke.util.h) v1_2.b);
                com.yunke.helper.script.Script v33_5 = v1_2.g;
                v0_11 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v22 = "ImageView";
                v20_1 = "entity";
                v21_1 = "头像";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v5_0 = v3_10;
                v3_12 = v1_2;
                v1_3 = v33_5;
                break;
            case 2:
                v4_1 = ((String) v1_2.f);
                v6_3 = ((com.yunke.rpa.uni.UiObject) v1_2.e);
                v8_8 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v9_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v13_11 = ((com.yunke.util.h) v1_2.b);
                com.yunke.helper.script.Script v33_4 = v1_2.g;
                v0_11 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v22 = "ImageView";
                v20_1 = "entity";
                v21_1 = "头像";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v5_0 = v3_10;
                v3_11 = v1_2;
                v1_3 = v33_4;
                break;
            case 3:
                v4_1 = ((String) v1_2.f);
                v6_3 = ((com.yunke.rpa.uni.UiObject) v1_2.e);
                v8_8 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v9_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v13_11 = ((com.yunke.util.h) v1_2.b);
                com.yunke.helper.script.Script v33_3 = v1_2.g;
                v0_11 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v22 = "ImageView";
                v20_1 = "entity";
                v21_1 = "头像";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                String v12 = 3;
                v5_0 = v3_10;
                v3_11 = v1_2;
                v1_3 = v33_3;
                break;
            case 4:
                v4_1 = ((String) v1_2.f);
                v6_3 = ((com.yunke.rpa.uni.UiObject) v1_2.e);
                v8_8 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v9_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v13_11 = ((com.yunke.util.h) v1_2.b);
                com.yunke.helper.script.Script v33_2 = v1_2.g;
                v0_11 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v22 = "ImageView";
                v20_1 = "entity";
                v21_1 = "头像";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v12 = 3;
                v5_0 = v3_10;
                v3_11 = v1_2;
                v1_3 = v33_2;
                break;
            case 5:
                v4_1 = ((String) v1_2.f);
                v6_3 = ((com.yunke.rpa.uni.UiObject) v1_2.e);
                v8_8 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v9_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v13_11 = ((com.yunke.util.h) v1_2.b);
                com.yunke.helper.script.Script v33_1 = v1_2.g;
                v0_11 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v28_0 = v1_2;
                v2_3 = "ImageView";
                v20_1 = "entity";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v1_3 = v33_1;
                v5_0 = v3_10;
                break;
            case 6:
                v0_8 = v1_2.g;
                v4_1 = ((String) v1_2.e);
                v6_1 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v8_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v9_3 = ((com.yunke.util.h) v1_2.b);
                v13_9 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v2_3 = "ImageView";
                v20_1 = "entity";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v5_0 = v3_10;
                break;
            case 7:
                v4_24 = v1_2.g;
                v6_17 = ((String) v1_2.e);
                v8_25 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v13_3 = ((com.yunke.util.h) v1_2.b);
                v0_4 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v2_3 = "ImageView";
                v20_1 = "entity";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v5_0 = v3_10;
                break;
            case 8:
                v4_22 = v1_2.g;
                v6_16 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v8_24 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v9_13 = ((com.yunke.util.h) v1_2.b);
                v13_27 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v22 = "ImageView";
                v21_0 = "";
                v20_1 = "entity";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v5_0 = v3_10;
                break;
            case 9:
                v4_22 = v1_2.g;
                String v6_15 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                String v8_23 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v9_13 = ((com.yunke.util.h) v1_2.b);
                int v13_26 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v8_8 = v6_15;
                v6_13 = v13_26;
                v13_23 = v8_23;
                v22 = "ImageView";
                v21_0 = "";
                v20_1 = "entity";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v5_0 = v3_10;
                break;
            case 10:
                v4_22 = v1_2.g;
                v8_8 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v13_23 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v9_13 = ((com.yunke.util.h) v1_2.b);
                v6_13 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v22 = "ImageView";
                v21_0 = "";
                v20_1 = "entity";
                v24_0 = "ID_SEND_KEYS_NEWS";
                v23_0 = "TextView";
                v5_0 = v3_10;
                break;
            case 11:
                v4_21 = ((com.yunke.util.h) v1_2.b);
                String v5_3 = ((com.yunke.helper.script.WechatGetChattingContentScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_12);
                v0_32 = v5_3;
                v5_0 = v3_10;
                v3_14 = 0;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_12);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_0;
    }

    public final Object i(kotlin.coroutines.Continuation p19)
    {
        kotlin.Pair v2_1;
        if (!(p19 instanceof com.yunke.helper.script.WechatGetChattingContentScript$b)) {
            v2_1 = new com.yunke.helper.script.WechatGetChattingContentScript$b(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatGetChattingContentScript$b) p19);
            Object v3_31 = ((com.yunke.helper.script.WechatGetChattingContentScript$b) p19).e;
            if ((v3_31 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatGetChattingContentScript$b) p19).e = (v3_31 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatGetChattingContentScript$b v6 = v2_1;
        com.yunke.rpa.uni.UiObject v15;
        kotlin.Pair v1_3;
        com.yunke.rpa.uni.UiObject v4_0;
        kotlin.Pair v5_1;
        Object v3_15;
        int v8_6;
        int v7_5;
        Object v3_3;
        kotlin.Pair v5_8;
        long v14_0;
        kotlin.Pair v1_4 = v6.c;
        kotlin.Pair v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_3 = new kotlin.jvm.internal.Ref$BooleanRef();
                Object v3_34 = com.yunke.rpa.api.By.a;
                int v7_0 = v3_34.z("聊天信息").m("ImageView").P(-1);
                if (v7_0 == 0) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000");
                    int v7_19 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_19, "ID_CHATTING_MORE");
                    v7_0 = v3_34.X(v7_19).m("ImageView").P(-1);
                }
                Object v3_0 = v7_0;
                if (v3_0 == null) {
                    v4_0 = this;
                    v5_1 = 0;
                    if (v5_1 == null) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----查找更多失败");
                    }
                    if (!v1_3.element) {
                        v8_6 = 0;
                        v5_8 = 0;
                        com.yunke.rpa.api.By.a.f();
                        v6.a = v5_8;
                        v6.b = v8_6;
                        v6.e = 9;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                            return v5_8;
                        } else {
                        }
                    } else {
                        kotlin.Pair v1_13 = v4_0.j();
                        com.yunke.rpa.api.By.a.f();
                        v6.a = v1_13;
                        v8_6 = 0;
                        v6.b = 0;
                        v6.e = 8;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                            v5_8 = v1_13;
                        } else {
                        }
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----111");
                    v6.a = this;
                    v6.b = v1_3;
                    v6.e = 1;
                    v14_0 = "ImageView";
                    if (com.yunke.rpa.uni.UiObject.B(v3_0, 0, 0, v6, 3, 0) != v2_2) {
                        v7_5 = this;
                        v3_3 = v1_3;
                        v6.a = v7_5;
                        v6.b = v3_3;
                        v6.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                            v1_3 = v3_3;
                            v15 = v7_5;
                            Object v3_5 = com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_GROUP_ITEM_IMAGE, 0);
                            if (v3_5 == null) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----查找添加成员失败");
                                v6.a = v15;
                                v6.b = v1_3;
                                v6.e = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                    Object v3_12 = com.yunke.rpa.api.By.a.q(v14_0).P(-1);
                                    if (v3_12 == null) {
                                        v4_0 = v15;
                                    } else {
                                        com.yunke.rpa.uni.UiObject v4_6 = com.yunke.helper.script.Script.a.n();
                                        kotlin.Pair v5_2 = v3_12.R();
                                        int v7_7 = new StringBuilder();
                                        v7_7.append("准备点击更多----22222---");
                                        v7_7.append(v5_2);
                                        com.yunke.util.j.c(v4_6, v7_7.toString());
                                        v6.a = v15;
                                        v6.b = v1_3;
                                        v6.e = 6;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_12, 0, 0, v6, 3, 0) != v2_2) {
                                            v3_15 = v1_3;
                                            v4_0 = v15;
                                            v6.a = v4_0;
                                            v6.b = v3_15;
                                            v6.e = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                v3_15.element = 1;
                                                v5_1 = kotlin.Unit.INSTANCE;
                                                v1_3 = v3_15;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                Object v3_16 = com.yunke.rpa.api.By.a.y(v3_5);
                                if (v3_16 != null) {
                                    v6.a = v15;
                                    v6.b = v1_3;
                                    v6.e = 3;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_16, 0, 0, v6, 3, 0) == v2_2) {
                                    }
                                }
                                v3_15 = v1_3;
                                v4_0 = v15;
                                v6.a = v4_0;
                                v6.b = v3_15;
                                v6.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----222");
                                    v3_15.element = 1;
                                    v5_1 = kotlin.Unit.INSTANCE;
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                    }
                }
            case 1:
                v3_3 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v7_5 = ((com.yunke.helper.script.WechatGetChattingContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v14_0 = "ImageView";
                break;
            case 2:
                v3_3 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v7_5 = ((com.yunke.helper.script.WechatGetChattingContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v14_0 = "ImageView";
                break;
            case 3:
                v3_15 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v4_0 = ((com.yunke.helper.script.WechatGetChattingContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v3_15 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v4_0 = ((com.yunke.helper.script.WechatGetChattingContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 5:
                Object v3_28 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                int v7_11 = ((com.yunke.helper.script.WechatGetChattingContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_3 = v3_28;
                v14_0 = "ImageView";
                v15 = v7_11;
                break;
            case 6:
                v3_15 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v4_0 = ((com.yunke.helper.script.WechatGetChattingContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 7:
                v3_15 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                v4_0 = ((com.yunke.helper.script.WechatGetChattingContentScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 8:
                Object v3_24 = ((kotlin.Pair) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v8_6 = 0;
                v5_8 = v3_24;
                break;
            case 9:
                kotlin.Pair v2_6 = ((kotlin.Pair) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                return v2_6;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final kotlin.Pair j()
    {
        return new kotlin.Pair(b3.e.e(), b3.e.h());
    }

    public final void k()
    {
        com.yunke.helper.script.WechatGetChattingContentScript.b = new java.util.ArrayList();
        com.yunke.helper.script.WechatGetChattingContentScript.c = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.entity.ChattingAnalysisEntity v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == null) {
            v0_2 = "";
        }
        com.yunke.helper.script.WechatGetChattingContentScript.g = v0_2;
        com.yunke.helper.script.WechatGetChattingContentScript.e = new com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody();
        com.yunke.helper.script.WechatGetChattingContentScript.f = 0;
        com.yunke.helper.script.WechatGetChattingContentScript.d = this.g();
        return;
    }

    public final Object l(String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.WechatGetChattingContentScript$c(p4, p5, 0), p6);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object m(String p24, boolean p25, kotlin.coroutines.Continuation p26)
    {
        int v2_1;
        if (!(p26 instanceof com.yunke.helper.script.WechatGetChattingContentScript$d)) {
            v2_1 = new com.yunke.helper.script.WechatGetChattingContentScript$d(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatGetChattingContentScript$d) p26);
            int v3_27 = ((com.yunke.helper.script.WechatGetChattingContentScript$d) p26).d;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatGetChattingContentScript$d) p26).d = (v3_27 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatGetChattingContentScript$d v14 = v2_1;
        int v1_24;
        Object v19_1;
        int v20;
        int v3_24;
        int v0_1;
        int v3_16;
        int v3_12;
        int v3_9;
        int v1_12 = v14.b;
        int v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v14.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_12);
                if (com.yunke.helper.util.g.P()) {
                    this.k();
                    int v1_43 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                    if (v1_43 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                        v1_43 = 0;
                    }
                    v1_43.setAnalysisType(p24);
                    com.yunke.helper.script.WechatGetChattingContentScript.h = p25;
                    int v1_44 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                    if (v1_44 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                        v1_44 = 0;
                    }
                    int v3_30;
                    if (!p25) {
                        v3_30 = "1";
                    } else {
                        v3_30 = "2";
                    }
                    v1_44.setAnalysisSubType(v3_30);
                    v14.a = this;
                    v14.d = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v14) != v2_2) {
                        v3_24 = this;
                        int v1_48 = com.yunke.rpa.api.By.a.q("TextView");
                        int v4_38 = com.yunke.helper.util.WechatUI.ID_CHATTING_TITLE_COMPANY;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_38, "ID_CHATTING_TITLE_COMPANY");
                        if (v1_48.V(v4_38).P(10) == null) {
                            int v1_2 = com.yunke.helper.script.util.WechatChattingManager.a;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.Q(), "文件传输助手")) {
                                v14.a = v3_24;
                                v14.d = 2;
                                if (v1_2.c0(v14) != v2_2) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().e(com.yunke.helper.script.util.WechatChattingManager.a.Q(), 0);
                                    if (com.yunke.helper.script.WechatGetChattingContentScript.h) {
                                        int v1_8 = com.yunke.helper.script.util.WechatScriptUtil.a.G();
                                        if (v1_8.length() != 0) {
                                            int v4_7 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                            if (v4_7 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                v4_7 = 0;
                                            }
                                            v4_7.setThirdFriendId(v1_8);
                                            int v4_8 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                            if (v4_8 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                v4_8 = 0;
                                            }
                                            v4_8.setThirdFriendNickName(v1_8);
                                        } else {
                                            return "获取群聊名称失败";
                                        }
                                    }
                                    int v1_10 = new com.yunke.util.h();
                                    v14.a = v3_24;
                                    v14.d = 3;
                                    if (v3_24.h(v1_10, v14) != v2_2) {
                                        int v1_13 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                        if (v1_13 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                            v1_13 = 0;
                                        }
                                        if (!android.text.TextUtils.isEmpty(v1_13.getThirdFriendId())) {
                                            int v1_23 = v3_24;
                                            int v3_3 = com.yunke.helper.script.Script.a.n();
                                            int v4_13 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                            if (v4_13 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                v4_13 = 0;
                                            }
                                            int v4_14 = v4_13.size();
                                            int v5_3 = com.yunke.helper.script.WechatGetChattingContentScript.d;
                                            if (v5_3 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("entity");
                                                v5_3 = 0;
                                            }
                                            int v5_4 = v5_3.g();
                                            String v7_1 = new StringBuilder();
                                            v7_1.append("--contentList.size--");
                                            v7_1.append(v4_14);
                                            v7_1.append("-----entity.minCount--");
                                            v7_1.append(v5_4);
                                            com.yunke.util.j.c(v3_3, v7_1.toString());
                                            int v3_4 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                            if (v3_4 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                v3_4 = 0;
                                            }
                                            int v3_5 = v3_4.size();
                                            int v4_17 = com.yunke.helper.script.WechatGetChattingContentScript.d;
                                            if (v4_17 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("entity");
                                                v4_17 = 0;
                                            }
                                            if (v3_5 >= v4_17.g()) {
                                                int v3_6 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                if (v3_6 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                    v3_6 = 0;
                                                }
                                                int v3_7 = v3_6.getThirdUserId();
                                                if ((v3_7 != 0) && (v3_7.length() != 0)) {
                                                    v3_9 = v1_23;
                                                    v1_24 = 10;
                                                    v0_1 = 0;
                                                    v20 = "";
                                                    int v4_28 = com.yunke.helper.script.Script.a;
                                                    int v5_10 = v4_28.n();
                                                    String v6_4 = com.yunke.util.GsonUtils.a;
                                                    boolean v13_2 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                    if (!v13_2) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                        v13_2 = 0;
                                                    }
                                                    String v7_5 = v6_4.d(v13_2);
                                                    int v8_6 = new StringBuilder();
                                                    v8_6.append("--body--");
                                                    v8_6.append(v7_5);
                                                    com.yunke.util.j.c(v5_10, v8_6.toString());
                                                    com.yunke.util.j.c(v4_28.n(), "--111---");
                                                    boolean v13_3 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                    if (!v13_3) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                        v13_3 = 0;
                                                    }
                                                    int v5_12 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                    if (v5_12 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                        v5_12 = 0;
                                                    }
                                                    v13_3.setChatRecords(v5_12);
                                                    com.yunke.util.j.c(v4_28.n(), "--222---");
                                                    boolean v13_4 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                    if (!v13_4) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                        v13_4 = 0;
                                                    }
                                                    int v4_30 = v13_4.getThirdFriendId();
                                                    boolean v13_5 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                    if (!v13_5) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                        v13_5 = 0;
                                                    }
                                                    int v5_14 = v13_5.getThirdUserId();
                                                    String v7_9 = new StringBuilder();
                                                    v7_9.append(v4_30);
                                                    v7_9.append(v5_14);
                                                    int v4_31 = v7_9.toString();
                                                    boolean v13_6 = com.yunke.helper.script.WechatGetChattingContentScript.b;
                                                    if (!v13_6) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("contentList");
                                                        v13_6 = 0;
                                                    }
                                                    int v0_3 = v6_4.d(v13_6.subList(v0_1, v1_24));
                                                    v14.a = v3_9;
                                                    v14.d = 9;
                                                    if (v3_9.l(v4_31, v0_3, v14) != v2_2) {
                                                        int v0_5 = com.yunke.helper.script.Script.a;
                                                        com.yunke.util.j.c(v0_5.n(), "--333---");
                                                        int v4_34 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                        boolean v13_7 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                        if (!v13_7) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                            v13_7 = 0;
                                                        }
                                                        int v12_2 = v13_7.getThirdFriendId();
                                                        if (v12_2 == 0) {
                                                            v12_2 = v20;
                                                        }
                                                        v4_34.e(v12_2, 100);
                                                        com.yunke.util.j.c(v0_5.n(), "--444---");
                                                        v14.a = 0;
                                                        v14.d = v1_24;
                                                        if (v3_9.d(v14) != v2_2) {
                                                            return v20;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v14.a = v1_23;
                                                    v14.d = 5;
                                                    if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v14, 2, 0) != v2_2) {
                                                        v3_12 = v1_23;
                                                        v14.a = v3_12;
                                                        v14.d = 6;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v14) != v2_2) {
                                                            v14.a = v3_12;
                                                            v14.d = 7;
                                                            v1_12 = com.yunke.helper.script.util.WechatScriptUtil.a.L(v14);
                                                            if (v1_12 != v2_2) {
                                                                int v1_28 = ((kotlin.Pair) v1_12);
                                                                int v4_24 = ((String) v1_28.component1());
                                                                int v1_30 = ((String) v1_28.component2());
                                                                if (v4_24.length() != 0) {
                                                                    int v5_7 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                    if (v5_7 == 0) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                        v5_7 = 0;
                                                                    }
                                                                    v5_7.setThirdUserId(v4_24);
                                                                    int v4_25 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                    if (v4_25 == 0) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                        v4_25 = 0;
                                                                    }
                                                                    v4_25.setThirdUserNickName(v1_30);
                                                                    int v4_26 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                    if (v4_26 == 0) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                        v4_26 = 0;
                                                                    }
                                                                    int v4_27 = v4_26.getThirdFriendId();
                                                                    if (v4_27 == 0) {
                                                                        v4_27 = "";
                                                                    }
                                                                    int v5_8 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                    if (v5_8 == 0) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                        v5_8 = 0;
                                                                    }
                                                                    int v5_9 = v5_8.getThirdFriendNickName();
                                                                    if (v5_9 == 0) {
                                                                        v5_9 = "";
                                                                    }
                                                                    String v6_2 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                                    if (v6_2 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                                        v6_2 = 0;
                                                                    }
                                                                    String v6_3 = v6_2.getThirdFriendNickName();
                                                                    if (v6_3 == null) {
                                                                        v6_3 = "";
                                                                    }
                                                                    v14.a = v3_12;
                                                                    v14.d = 8;
                                                                    v20 = "";
                                                                    v0_1 = 0;
                                                                    v19_1 = v3_12;
                                                                    v1_24 = 10;
                                                                    v3_16 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v4_27, v5_9, v6_3, "", 0, 0, 0, 0, 0, com.yunke.helper.script.WechatGetChattingContentScript.h, v14, 496, 0);
                                                                    if (v3_16 != v2_2) {
                                                                        if (((Boolean) v3_16).booleanValue()) {
                                                                            v3_9 = v19_1;
                                                                        } else {
                                                                            return "搜索好友失败";
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    return "获取客户信息失败";
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().e("", -1);
                                                return "";
                                            }
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----没有获取到，去聊天信息获取--");
                                            v14.a = v3_24;
                                            v14.d = 4;
                                            v1_12 = v3_24.i(v14);
                                            if (v1_12 != v2_2) {
                                                int v1_20;
                                                int v1_19 = ((kotlin.Pair) v1_12);
                                                if (v1_19 == 0) {
                                                    v1_20 = 0;
                                                } else {
                                                    int v4_11 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                    if (v4_11 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                        v4_11 = 0;
                                                    }
                                                    v4_11.setThirdFriendNickName(((String) v1_19.getFirst()));
                                                    int v4_12 = com.yunke.helper.script.WechatGetChattingContentScript.e;
                                                    if (v4_12 == 0) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("body");
                                                        v4_12 = 0;
                                                    }
                                                    v4_12.setThirdFriendId(((String) v1_19.getSecond()));
                                                    v1_20 = kotlin.Unit.INSTANCE;
                                                }
                                                if (v1_20 != 0) {
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---获取客户信息失败---");
                                                    return "获取客户信息失败";
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                return "分析失败，文件传输助手不属于私聊，请选择私聊记录";
                            }
                        } else {
                            return "分析失败，暂不支持企业微信好友";
                        }
                    } else {
                    }
                } else {
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                v3_24 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 2:
                v3_24 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 3:
                v3_24 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 4:
                v3_24 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 5:
                v3_12 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 6:
                v3_12 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 7:
                v3_12 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 8:
                int v3_19 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                v19_1 = v3_19;
                v0_1 = 0;
                v20 = "";
                v3_16 = v1_12;
                v1_24 = 10;
                break;
            case 9:
                v3_9 = ((com.yunke.helper.script.WechatGetChattingContentScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                v1_24 = 10;
                v20 = "";
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_12);
                v20 = "";
                return v20;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }
}
