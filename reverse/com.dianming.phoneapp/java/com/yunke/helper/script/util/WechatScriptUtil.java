package com.yunke.helper.script.util;
public final class WechatScriptUtil {
    public static final com.yunke.helper.script.util.WechatScriptUtil a;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState c;
    private static final java.util.List d;
    public static final int e;

    static WechatScriptUtil()
    {
        com.yunke.helper.script.util.WechatScriptUtil.a = new com.yunke.helper.script.util.WechatScriptUtil();
        com.yunke.helper.script.util.WechatScriptUtil.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.util.WechatScriptUtil.c = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        String v5 = "切换验证方式";
        String v7 = "登录其他账号";
        String v9 = "手机号登录";
        com.yunke.helper.script.util.WechatScriptUtil.d = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"登录", "找回密码"}));
        com.yunke.helper.script.util.WechatScriptUtil.e = 8;
        return;
    }

    private WechatScriptUtil()
    {
        return;
    }

    private final java.util.List A(String p5)
    {
        if (p5.length() != 0) {
            try {
                java.util.ArrayList v0_6 = new kotlin.text.Regex("\\[[^\\[\\]]*\\]").split(p5, 0);
                java.util.Iterator v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_6, 10));
                java.util.ArrayList v0_1 = v0_6.iterator();
            } catch (Exception) {
                return kotlin.collections.CollectionsKt.listOf(p5);
            }
            while (v0_1.hasNext()) {
                v1_0.add(kotlin.text.StringsKt.trim(((String) v0_1.next())).toString());
            }
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            java.util.Iterator v1_1 = v1_0.iterator();
            while (v1_1.hasNext()) {
                Object v2_4 = v1_1.next();
                if (((String) v2_4).length() > 0) {
                    v0_3.add(v2_4);
                }
            }
            return v0_3;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private final String B(String p4)
    {
        if (p4.length() != 0) {
            try {
            } catch (Exception) {
            }
            return new kotlin.text.Regex("\\s+").replace(kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\[[^\\[\\]]*\\]").replace(p4, "")).toString(), " ");
        } else {
            return p4;
        }
    }

    private final void B0(android.graphics.Rect p4)
    {
        int v0 = p4.centerX();
        int v1_2 = kotlin.ranges.RangesKt.coerceAtLeast((p4.bottom - 20), (p4.top + 1));
        int v4_1 = kotlin.ranges.RangesKt.coerceAtLeast((p4.top - 80), 0);
        if (v1_2 > v4_1) {
            com.yunke.helper.accessibility.n.y0(v0, v1_2, v0, v4_1);
            return;
        } else {
            return;
        }
    }

    private final android.graphics.Rect E(android.view.accessibility.AccessibilityNodeInfo p8)
    {
        android.graphics.Rect v0 = 0;
        if (p8 != 0) {
            StringBuilder v1_0 = com.blankj.utilcode.util.g1.g();
            String v2_2 = new kotlin.collections.ArrayDeque();
            v2_2.addLast(p8);
            int v8_1 = 2147483647;
            while (!v2_2.isEmpty()) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = ((android.view.accessibility.AccessibilityNodeInfo) v2_2.removeLast());
                if ((v3_1.isVisibleToUser()) && (v3_1.isClickable())) {
                    android.graphics.Rect v4_3 = new android.graphics.Rect();
                    v3_1.getBoundsInScreen(v4_3);
                    if (v4_3.height() < (v1_0 / 2)) {
                        int v5_1 = v4_3.top;
                        if (v5_1 < v8_1) {
                            v0 = v4_3;
                            v8_1 = v5_1;
                        }
                    }
                }
                android.graphics.Rect v4_4 = v3_1.getChildCount();
                int v5_2 = 0;
                while (v5_2 < v4_4) {
                    android.view.accessibility.AccessibilityNodeInfo v6_1 = v3_1.getChild(v5_2);
                    if (v6_1 != null) {
                        v2_2.addLast(v6_1);
                    }
                    v5_2++;
                }
            }
            return v0;
        } else {
            return 0;
        }
    }

    private final boolean E0(String p13, String p14, String p15)
    {
        if ((!kotlin.text.StringsKt.startsWith$default(p13, "包含:", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(p13, "包含：", 0, 2, 0))) {
            if (p15.length() != 0) {
                String v0_6 = com.yunke.helper.script.Script.a;
                String v5_1 = v0_6.n();
                java.util.ArrayList v6_1 = new StringBuilder();
                v6_1.append("验证通知匹配: 找到文本=\"");
                v6_1.append(p13);
                v6_1.append("\", 搜索名=\"");
                v6_1.append(p14);
                v6_1.append("\", 原始名=\"");
                v6_1.append(p15);
                v6_1.append("\"");
                com.yunke.util.j.a(v5_1, v6_1.toString());
                String v5_2 = this.B(p13);
                String v15_7 = this.A(p15);
                if (!v15_7.isEmpty()) {
                    String v0_9 = new java.util.ArrayList();
                    java.util.ArrayList v6_5 = new java.util.ArrayList();
                    String v7_3 = v15_7.iterator();
                    while (v7_3.hasNext()) {
                        String v8_1 = ((String) v7_3.next());
                        if (!kotlin.text.StringsKt.contains$default(p13, v8_1, 0, 2, 0)) {
                            if (!kotlin.text.StringsKt.contains$default(v5_2, v8_1, 0, 2, 0)) {
                                v6_5.add(v8_1);
                                String v9_3 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v10_1 = new StringBuilder();
                                v10_1.append("片段匹配失败: \"");
                                v10_1.append(v8_1);
                                v10_1.append("\"");
                                com.yunke.util.j.a(v9_3, v10_1.toString());
                            } else {
                            }
                        }
                        v0_9.add(v8_1);
                        String v9_5 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v10_3 = new StringBuilder();
                        v10_3.append("片段匹配成功: \"");
                        v10_3.append(v8_1);
                        v10_3.append("\"");
                        com.yunke.util.j.a(v9_5, v10_3.toString());
                    }
                    String v4_2 = v6_5.isEmpty();
                    String v5_3 = com.yunke.helper.script.Script.a;
                    String v7_4 = v5_3.n();
                    String v15_8 = v15_7.size();
                    String v8_5 = v0_9.size();
                    String v9_6 = v6_5.size();
                    StringBuilder v10_5 = new StringBuilder();
                    v10_5.append("匹配结果: 总片段=");
                    v10_5.append(v15_8);
                    v10_5.append(", 匹配片段=");
                    v10_5.append(v8_5);
                    v10_5.append(", 未匹配片段=");
                    v10_5.append(v9_6);
                    v10_5.append(", 全部匹配=");
                    v10_5.append(v4_2);
                    com.yunke.util.j.a(v7_4, v10_5.toString());
                    if (v4_2 == null) {
                        String v15_13 = v5_3.n();
                        String v0_13 = new StringBuilder();
                        v0_13.append("存在未匹配的片段: ");
                        v0_13.append(v6_5);
                        com.yunke.util.j.a(v15_13, v0_13.toString());
                        return 0;
                    } else {
                        String v15_14 = v5_3.n();
                        String v4_6 = new StringBuilder();
                        v4_6.append("所有片段都匹配成功: ");
                        v4_6.append(v0_9);
                        com.yunke.util.j.a(v15_14, v4_6.toString());
                        p13 = 1;
                        return 1;
                    }
                } else {
                    com.yunke.util.j.a(v0_6.n(), "没有有效片段，使用简单匹配");
                    p13 = kotlin.jvm.internal.Intrinsics.areEqual(p13, p14);
                    return p13;
                }
            } else {
                return kotlin.jvm.internal.Intrinsics.areEqual(p13, p14);
            }
        } else {
            String v14_2 = com.yunke.helper.script.Script.a.n();
            String v15_6 = new StringBuilder();
            v15_6.append("发现\'包含:\'前缀，直接返回false: \"");
            v15_6.append(p13);
            v15_6.append("\"");
            com.yunke.util.j.a(v14_2, v15_6.toString());
            return 0;
        }
    }

    private final boolean V(String p3, String p4, boolean p5)
    {
        if (p5 == null) {
            return kotlin.jvm.internal.Intrinsics.areEqual(p3, p4);
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, p4)) {
                String v4_1 = kotlin.text.Regex.Companion.escape(p4);
                StringBuilder v0_1 = new StringBuilder();
                v0_1.append("^");
                v0_1.append(v4_1);
                v0_1.append("\\(\\d+\\)$");
                if (!new kotlin.text.Regex(v0_1.toString()).matches(p3)) {
                    return 0;
                }
            }
            return 1;
        }
    }

    public static synthetic void X(com.yunke.helper.script.util.WechatScriptUtil p0, Integer p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = Integer.valueOf(10);
        }
        p0.W(p1);
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.util.WechatScriptUtil p0, kotlin.coroutines.Continuation p1)
    {
        return p0.n(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.util.WechatScriptUtil p0, kotlin.coroutines.Continuation p1)
    {
        return p0.q(p1);
    }

    public static final synthetic void c(com.yunke.helper.script.util.WechatScriptUtil p0, android.graphics.Rect p1)
    {
        p0.B0(p1);
        return;
    }

    public static synthetic Object h(com.yunke.helper.script.util.WechatScriptUtil p0, String p1, String p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        return p0.f(p1, p2, p3);
    }

    public static synthetic Object i(com.yunke.helper.script.util.WechatScriptUtil p7, String p8, String p9, boolean p10, boolean p11, com.yunke.common.net.entity.FriendVerificationTemplateModel p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 2) != 0) {
            p9 = "";
        }
        if ((p14 & 4) != 0) {
            p10 = 1;
        }
        if ((p14 & 8) != 0) {
            p11 = 0;
        }
        if ((p14 & 16) != 0) {
            p12 = 0;
        }
        return p7.g(p8, p9, p10, p11, p12, p13);
    }

    public static synthetic boolean j0(com.yunke.helper.script.util.WechatScriptUtil p0, int p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.i0(p1, p2);
    }

    public static synthetic Object l0(com.yunke.helper.script.util.WechatScriptUtil p0, int p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.k0(p1, p2, p3);
    }

    private final boolean m()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("微信"), 0, 1, 0);
        if (v1_1 != null) {
            com.yunke.rpa.uni.UiObject v3_2 = v0_0.q("android.widget.TextView").o0("选择要使用的应用").P(1000);
            String v2_3 = v0_0.q("android.widget.TextView").o0("使用主应用打开").P(1000);
            com.yunke.rpa.uni.UiObject vtmp11 = v0_0.R0("使用主应用打开，不再询问").P(1000);
            if ((v3_2 != null) || ((v2_3 != null) || (vtmp11 != null))) {
                com.yunke.util.j.a("WechatScriptUtil", "chooseWechatTwo 找到选择应用弹窗，点击微信");
                v1_1.q0();
                return 1;
            }
        }
        return 0;
    }

    private final Object n(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.util.WechatScriptUtil$g)) {
            v1_1 = new com.yunke.helper.script.util.WechatScriptUtil$g(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatScriptUtil$g) p18);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$g) p18).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$g) p18).f = (v2_2 - -2147483648);
            }
        }
        Object v3_10;
        Boolean v0_1;
        int v4_0;
        int v4_7;
        Object v3_13;
        int v5_9;
        int v5_0;
        Object v3_9;
        Object v3_0;
        int v7_1;
        com.yunke.helper.script.util.WechatScriptUtil$g v6 = v1_1;
        Boolean v0_7 = v6.d;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v3_5 = v6.f;
        if (v3_5 == null) {
            kotlin.ResultKt.throwOnFailure(v0_7);
            Object v3_8 = com.yunke.rpa.api.By.a.q("TextView").n0("微信");
            v6.f = 1;
            v0_1 = 1;
            v3_9 = com.yunke.rpa.uni.BySelector.m0(v3_8, 0, v6, 1, 0);
            if (v3_9 != v1_3) {
                v3_10 = ((com.yunke.rpa.uni.UiObject) v3_9);
                if (v3_10 == null) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    int v4_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("选择要使用的应用");
                    v6.a = v3_10;
                    v6.f = 2;
                    v4_7 = v4_6.l0(1000, v6);
                    if (v4_7 != v1_3) {
                        int v4_8 = ((com.yunke.rpa.uni.UiObject) v4_7);
                        int v5_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("使用主应用打开");
                        v6.a = v3_10;
                        v6.b = v4_8;
                        v6.f = 3;
                        v5_9 = v5_8.l0(1000, v6);
                        if (v5_9 != v1_3) {
                            v7_1 = v3_10;
                            v3_13 = v4_8;
                            int v4_11 = ((com.yunke.rpa.uni.UiObject) v5_9);
                            int v5_13 = com.yunke.rpa.api.By.a.R0("使用主应用打开，不再询问");
                            v6.a = v7_1;
                            v6.b = v3_13;
                            v6.c = v4_11;
                            v6.f = 4;
                            v5_0 = v5_13.l0(1000, v6);
                            if (v5_0 != v1_3) {
                                v4_0 = v3_13;
                                v3_0 = v4_11;
                                if ((v4_0 == 0) && ((v3_0 == null) && (((com.yunke.rpa.uni.UiObject) v5_0) == null))) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.c = 0;
                                    v6.f = 5;
                                    if (com.yunke.rpa.uni.UiObject.B(v7_1, 0, 0, v6, 3, 0) == v1_3) {
                                        return v1_3;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v3_5 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_7);
                v3_9 = v0_7;
                v0_1 = 1;
            } else {
                if (v3_5 == 2) {
                    v3_10 = ((com.yunke.rpa.uni.UiObject) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_7);
                    v4_7 = v0_7;
                    v0_1 = 1;
                } else {
                    if (v3_5 == 3) {
                        v3_13 = ((com.yunke.rpa.uni.UiObject) v6.b);
                        int v5_11 = ((com.yunke.rpa.uni.UiObject) v6.a);
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        v7_1 = v5_11;
                        v5_9 = v0_7;
                        v0_1 = 1;
                    } else {
                        if (v3_5 == 4) {
                            v3_0 = ((com.yunke.rpa.uni.UiObject) v6.c);
                            int v5_2 = ((com.yunke.rpa.uni.UiObject) v6.b);
                            v7_1 = ((com.yunke.rpa.uni.UiObject) v6.a);
                            kotlin.ResultKt.throwOnFailure(v0_7);
                            v5_0 = v0_7;
                            v0_1 = 1;
                            v4_0 = v5_2;
                        } else {
                            if (v3_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_7);
                                v0_1 = 1;
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_1);
    }

    private final Object q(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.script.util.WechatScriptUtil$j)) {
            v0_4 = new com.yunke.helper.script.util.WechatScriptUtil$j(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.util.WechatScriptUtil$j) p12);
            com.yunke.rpa.api.By v1_4 = ((com.yunke.helper.script.util.WechatScriptUtil$j) p12).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$j) p12).c = (v1_4 - -2147483648);
            }
        }
        Object v12_8;
        com.yunke.helper.script.util.WechatScriptUtil$j v4 = v0_4;
        Object v12_4 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.api.By v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_4);
            Object v12_5 = com.yunke.rpa.api.By.a;
            v12_5.F0();
            com.yunke.util.j.c("AutoTaskQueueService", "---clickMyAppName---111");
            com.yunke.rpa.api.By v1_3 = com.blankj.utilcode.util.h.l();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getAppName()");
            Object v12_7 = v12_5.R0(v1_3).w0(1);
            v4.c = 1;
            v12_4 = v12_7.l0(1000, v4);
            if (v12_4 != v0_2) {
                v12_8 = ((com.yunke.rpa.uni.UiObject) v12_4);
                if (v12_8 != null) {
                    com.yunke.rpa.api.By v1_6 = v12_8;
                    if (v1_6 == null) {
                        com.yunke.util.j.c("AutoTaskQueueService", "---clickMyAppName---666");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        com.yunke.util.j.c("AutoTaskQueueService", "---clickMyAppName---333");
                        if (!v1_6.isClickable()) {
                            com.yunke.util.j.c("AutoTaskQueueService", "---clickMyAppName---555");
                            Object v12_19 = v1_6.l();
                            int v2_2 = v12_19.centerX();
                            int v3_2 = (v12_19.bottom + v12_19.height());
                            v4.c = 4;
                            if (com.yunke.rpa.api.By.a.P(v2_2, v3_2, v4) == v0_2) {
                                return v0_2;
                            }
                        } else {
                            com.yunke.util.j.c("AutoTaskQueueService", "---clickMyAppName---444");
                            v4.c = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 3, 0) == v0_2) {
                                return v0_2;
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "---clickMyAppName---222");
                    com.yunke.rpa.api.By v1_5 = com.blankj.utilcode.util.h.l();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "getAppName()");
                    Object v12_12 = com.yunke.rpa.api.By.a.z(v1_5).w0(1);
                    v4.c = 2;
                    v12_4 = v12_12.l0(1000, v4);
                    if (v12_4 != v0_2) {
                        v12_8 = ((com.yunke.rpa.uni.UiObject) v12_4);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_4);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_4);
                } else {
                    if ((v1_1 != 3) && (v1_1 != 4)) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_4);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static synthetic Object q0(com.yunke.helper.script.util.WechatScriptUtil p2, String p3, boolean p4, String p5, String p6, boolean p7, kotlin.coroutines.Continuation p8, int p9, Object p10)
    {
        if ((p9 & 2) != 0) {
            p4 = 0;
        }
        if ((p9 & 4) != 0) {
            p5 = "";
        }
        if ((p9 & 8) != 0) {
            p6 = "";
        }
        if ((p9 & 16) != 0) {
            p7 = 0;
        }
        return p2.p0(p3, p4, p5, p6, p7, p8);
    }

    public static synthetic Object t0(com.yunke.helper.script.util.WechatScriptUtil p7, String p8, String p9, boolean p10, String p11, String p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 4) != 0) {
            p10 = 0;
        }
        String v4;
        if ((p14 & 8) == 0) {
            v4 = p11;
        } else {
            v4 = "";
        }
        String v5;
        if ((p14 & 16) == 0) {
            v5 = p12;
        } else {
            v5 = "";
        }
        return p7.s0(p8, p9, p10, v4, v5, p13);
    }

    public static synthetic Object v0(com.yunke.helper.script.util.WechatScriptUtil p0, com.yunke.rpa.uni.UiObject p1, String p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        return p0.u0(p1, p2, p3);
    }

    public static synthetic Object w(com.yunke.helper.script.util.WechatScriptUtil p0, int p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 100;
        }
        return p0.v(p1, p2);
    }

    public static synthetic com.yunke.rpa.uni.UiObject x0(com.yunke.helper.script.util.WechatScriptUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        return p0.w0(p1, p2);
    }

    private final void y(android.view.accessibility.AccessibilityNodeInfo p18, int p19, int[] p20)
    {
        if ((p18 != null) && (p19 <= 30)) {
            android.view.accessibility.AccessibilityNodeInfo v4_5 = p20[0];
            if (v4_5 <= 500) {
                p20[0] = (v4_5 + 1);
                android.view.accessibility.AccessibilityNodeInfo v4_3 = new StringBuilder();
                int v5_1 = 0;
                while (v5_1 < p19) {
                    v4_3.append("  ");
                    v5_1++;
                }
                int v5_4;
                android.view.accessibility.AccessibilityNodeInfo v4_4 = v4_3.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "StringBuilder().apply(builderAction).toString()");
                int v5_3 = p18.getClassName();
                void v6_2 = "";
                if (v5_3 == 0) {
                    v5_4 = "";
                } else {
                    v5_4 = v5_3.toString();
                    if (v5_4 == 0) {
                    }
                }
                int[] v7_1 = p18.getViewIdResourceName();
                if (v7_1 == null) {
                    v7_1 = "";
                }
                String v8_1;
                String v8_0 = p18.getText();
                if (v8_0 == null) {
                    v8_1 = "";
                } else {
                    v8_1 = v8_0.toString();
                    if (v8_1 == null) {
                    }
                }
                int v9_0 = p18.getContentDescription();
                if (v9_0 != 0) {
                    int v9_1 = v9_0.toString();
                    if (v9_1 != 0) {
                        v6_2 = v9_1;
                    }
                }
                int v9_3 = new android.graphics.Rect();
                p18.getBoundsInScreen(v9_3);
                int v11 = v9_3.left;
                int v12 = v9_3.top;
                int v13 = v9_3.right;
                int v14 = v9_3.bottom;
                int v15 = v9_3.width();
                int v9_4 = v9_3.height();
                int v3_4 = p18.isClickable();
                android.view.accessibility.AccessibilityNodeInfo v2_2 = p18.isVisibleToUser();
                int v0_4 = new StringBuilder();
                v0_4.append("[PopupDump] ");
                v0_4.append(v4_4);
                v0_4.append("[");
                v0_4.append(p19);
                v0_4.append("] cls=");
                v0_4.append(v5_4);
                v0_4.append(" id=");
                v0_4.append(v7_1);
                v0_4.append(" text=\"");
                v0_4.append(v8_1);
                v0_4.append("\" desc=\"");
                v0_4.append(v6_2);
                v0_4.append("\" bounds=[l=");
                v0_4.append(v11);
                v0_4.append(",t=");
                v0_4.append(v12);
                v0_4.append(",r=");
                v0_4.append(v13);
                v0_4.append(",b=");
                v0_4.append(v14);
                v0_4.append(" w=");
                v0_4.append(v15);
                v0_4.append(",h=");
                v0_4.append(v9_4);
                v0_4.append("] click=");
                v0_4.append(v3_4);
                v0_4.append(" visible=");
                v0_4.append(v2_2);
                com.yunke.util.LogUtils.a.c(v0_4.toString());
                int v0_2 = p18.getChildCount();
                int v3_1 = 0;
                while (v3_1 < v0_2) {
                    this.y(p18.getChild(v3_1), (p19 + 1), p20);
                    v3_1++;
                }
            }
        }
        return;
    }

    public static synthetic Object z0(com.yunke.helper.script.util.WechatScriptUtil p0, java.util.List p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 1;
        }
        return p0.y0(p1, p2, p3, p4);
    }

    public final Object A0(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.util.WechatScriptUtil$m0)) {
            v0_3 = new com.yunke.helper.script.util.WechatScriptUtil$m0(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatScriptUtil$m0) p13);
            Object v1_4 = ((com.yunke.helper.script.util.WechatScriptUtil$m0) p13).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$m0) p13).d = (v1_4 - -2147483648);
            }
        }
        kotlin.Unit v13_7;
        Object v1_3;
        com.yunke.helper.script.util.WechatScriptUtil$m0 v4 = v0_3;
        kotlin.Unit v13_2 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            kotlin.Unit v13_6 = com.yunke.rpa.api.By.a.q("Button").n0("保存").C(1);
            v4.a = this;
            v4.d = 1;
            v13_2 = v13_6.l0(2000, v4);
            if (v13_2 != v0_1) {
                v1_3 = this;
                v13_7 = ((com.yunke.rpa.uni.UiObject) v13_2);
                if (v13_7 != null) {
                    Object v1_7 = v13_7;
                    kotlin.Unit v13_12 = v1_3;
                    if (v1_7 != null) {
                        v4.a = 0;
                        v4.d = 4;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_1) {
                            v4.d = 5;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) == v0_1) {
                                return v0_1;
                            }
                        }
                    } else {
                        v4.a = 0;
                        v4.d = 3;
                        if (v13_12.z(v4) != v0_1) {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                } else {
                    kotlin.Unit v13_11 = com.yunke.rpa.api.By.a.q("Button").n0("完成").C(1);
                    v4.a = v1_3;
                    v4.d = 2;
                    v13_2 = v13_11.l0(2000, v4);
                    if (v13_2 != v0_1) {
                        v13_7 = ((com.yunke.rpa.uni.UiObject) v13_2);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v1_1 == 2) {
                    v1_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v13_2);
                        return kotlin.Unit.INSTANCE;
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v13_2);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_2);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object C(kotlin.coroutines.Continuation p14)
    {
        String v0_2;
        if (!(p14 instanceof com.yunke.helper.script.util.WechatScriptUtil$p)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$p(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$p) p14);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$p) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$p) p14).e = (v1_2 - -2147483648);
            }
        }
        Object v14_12;
        int v9;
        int v2_2;
        Object v14_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_2);
            com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.util.WechatScriptUtil.b);
            v9 = 5;
            v2_2 = 0;
            if (v2_2 >= v9) {
                return 0;
            } else {
                v0_2.a = v9;
                v0_2.b = v2_2;
                v0_2.e = 1;
                v14_2 = com.yunke.helper.script.util.WechatScriptUtil.a.I(v0_2);
                if (v14_2 != v1_1) {
                    Object v14_8 = ((com.yunke.rpa.uni.UiObject) v14_2);
                    if (v14_8 != null) {
                        Object v14_9 = v14_8.N(com.yunke.rpa.api.By.a.q("LinearLayout").w0(1));
                        if (v14_9 != null) {
                            return v14_9;
                        }
                    }
                    v0_2.a = v9;
                    v0_2.b = v2_2;
                    v0_2.e = 2;
                    v14_2 = com.yunke.helper.script.util.WechatScriptUtil.a.H(v0_2);
                    if (v14_2 != v1_1) {
                        Object v14_11 = ((com.yunke.rpa.uni.UiObject) v14_2);
                        if (v14_11 == null) {
                            v14_12 = 0;
                            long v10_6 = com.yunke.helper.script.Script.a.n();
                            String v11_4 = new StringBuilder();
                            v11_4.append("----findAddLabelView---滑动状态---");
                            v11_4.append(v14_12);
                            com.yunke.util.j.c(v10_6, v11_4.toString());
                            if (v14_12 != null) {
                                v0_2.a = v9;
                                v0_2.b = v2_2;
                                v0_2.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            v0_2.a = v9;
                            v0_2.b = v2_2;
                            v0_2.e = 3;
                            v14_2 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(v14_11, com.yunke.helper.script.util.WechatScriptUtil.b, v0_2);
                            if (v14_2 != v1_1) {
                                v14_12 = ((Boolean) v14_2).booleanValue();
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = v0_2.b;
                v9 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v14_2);
            } else {
                if (v2_0 == 2) {
                    v2_2 = v0_2.b;
                    v9 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v14_2);
                } else {
                    if (v2_0 == 3) {
                        v2_2 = v0_2.b;
                        v9 = v0_2.a;
                        kotlin.ResultKt.throwOnFailure(v14_2);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_2 = v0_2.b;
                            v9 = v0_2.a;
                            kotlin.ResultKt.throwOnFailure(v14_2);
                            v2_2++;
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object C0(kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.script.util.WechatScriptUtil$n0)) {
            v0_4 = new com.yunke.helper.script.util.WechatScriptUtil$n0(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.script.util.WechatScriptUtil$n0) p14);
            com.yunke.rpa.api.By v1_10 = ((com.yunke.helper.script.util.WechatScriptUtil$n0) p14).d;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$n0) p14).d = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$n0 v4 = v0_4;
        com.yunke.rpa.api.By v1_2;
        Object v14_28;
        Object v14_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_1);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---toLabPage----");
                v4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                    Object v14_27 = com.yunke.rpa.api.By.a.R0("设置备注和标签").m("TextView");
                    v4.d = 2;
                    v14_1 = v14_27.l0(2000, v4);
                    if (v14_1 != v0_1) {
                        v14_28 = ((com.yunke.rpa.uni.UiObject) v14_1);
                        if (v14_28 != null) {
                            com.yunke.rpa.api.By v1_14 = v14_28;
                            v4.d = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v4, 3, 0) != v0_1) {
                                v4.d = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备点击标签按钮");
                                    Object v14_40 = com.yunke.rpa.api.By.a.R0("标签").m("android.widget.TextView");
                                    v4.d = 6;
                                    v14_1 = v14_40.l0(1000, v4);
                                    if (v14_1 != v0_1) {
                                        v1_2 = ((com.yunke.rpa.uni.UiObject) v14_1);
                                        if (v1_2 == null) {
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了标签");
                                            Object v14_6 = com.yunke.rpa.api.By.a.R0("电话").m("android.widget.TextView");
                                            v4.a = v1_2;
                                            v4.d = 7;
                                            v14_1 = v14_6.l0(1000, v4);
                                            if (v14_1 != v0_1) {
                                                Object v14_7 = ((com.yunke.rpa.uni.UiObject) v14_1);
                                                if (v14_7 == null) {
                                                } else {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了电话");
                                                    com.yunke.rpa.api.By v1_3 = v1_2.l();
                                                    Object v14_10 = v14_7.l().top;
                                                    int v2_5 = v1_3.top;
                                                    if (v2_5 >= v14_10) {
                                                        Object v14_11 = v1_3.bottom;
                                                        Object v14_12 = (v14_11 + (v14_11 - v2_5));
                                                        int v2_7 = (com.blankj.utilcode.util.g1.i() / 2);
                                                        v4.a = 0;
                                                        v4.d = 9;
                                                        if (com.yunke.rpa.api.By.a.P(v2_7, v14_12, v4) != v0_1) {
                                                            return 0;
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    } else {
                                                        com.yunke.rpa.api.By v1_6 = v1_3.bottom;
                                                        com.yunke.rpa.api.By v1_7 = (v1_6 + ((v14_10 - v1_6) / 3));
                                                        int v2_9 = (com.blankj.utilcode.util.g1.i() / 2);
                                                        v4.a = 0;
                                                        v4.d = 8;
                                                        if (com.yunke.rpa.api.By.a.P(v2_9, v1_7, v4) != v0_1) {
                                                            return 0;
                                                        } else {
                                                            return v0_1;
                                                        }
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
                            } else {
                                return v0_1;
                            }
                        } else {
                            Object v14_31 = com.yunke.rpa.api.By.a.R0("设置备注").m("TextView");
                            v4.d = 3;
                            v14_1 = v14_31.l0(2000, v4);
                            if (v14_1 != v0_1) {
                                v14_28 = ((com.yunke.rpa.uni.UiObject) v14_1);
                                if (v14_28 != null) {
                                } else {
                                    return "设置备注和标签查找失败";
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
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 7:
                v1_2 = ((com.yunke.rpa.uni.UiObject) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v14_1);
                return 0;
            case 9:
                kotlin.ResultKt.throwOnFailure(v14_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没找到";
    }

    public final Object D(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.util.WechatScriptUtil$q)) {
            v0_3 = new com.yunke.helper.script.util.WechatScriptUtil$q(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatScriptUtil$q) p13);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$q) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$q) p13).f = (v1_2 - -2147483648);
            }
        }
        int v2_3;
        int v2_0;
        Boolean v13_1 = v0_3.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4 = 3;
        switch (v0_3.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                com.yunke.util.j.c("AutoTaskQueueService", "---findAppToClick---");
                com.yunke.helper.accessibility.n.p0();
                v0_3.a = this;
                v0_3.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                    v2_3 = this;
                    com.yunke.util.j.c("AutoTaskQueueService", "---findAppToClick---111");
                    v0_3.a = 0;
                    v0_3.f = 2;
                    v13_1 = v2_3.q(v0_3);
                    if (v13_1 != v1_1) {
                        if (!((Boolean) v13_1).booleanValue()) {
                            com.yunke.rpa.api.By.a.F0();
                            v0_3.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                                com.yunke.util.j.c("AutoTaskQueueService", "---findAppToClick---222");
                                v2_0 = 0;
                                if (v2_0 >= v4) {
                                    com.yunke.util.j.c("AutoTaskQueueService", "---findAppToClick---333--back一下");
                                    com.yunke.rpa.api.By.a.f();
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                    com.yunke.helper.accessibility.n.h1(1128792064, ((float) (com.blankj.utilcode.util.g1.g() / 2)), ((float) (com.blankj.utilcode.util.g1.i() + -200)), ((float) (com.blankj.utilcode.util.g1.g() / 2)));
                                    v0_3.b = v4;
                                    v0_3.c = v2_0;
                                    v0_3.f = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v0_3) != v1_1) {
                                        v0_3.b = v4;
                                        v0_3.c = v2_0;
                                        v0_3.f = 5;
                                        v13_1 = com.yunke.helper.script.util.WechatScriptUtil.a.q(v0_3);
                                        if (v13_1 != v1_1) {
                                            if (!((Boolean) v13_1).booleanValue()) {
                                                com.yunke.rpa.api.By.a.F0();
                                                v0_3.b = v4;
                                                v0_3.c = v2_0;
                                                v0_3.f = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                                                    v2_0++;
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            }
                                        } else {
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
            case 1:
                v2_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v2_0 = v0_3.c;
                v4 = v0_3.b;
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                v2_0 = v0_3.c;
                v4 = v0_3.b;
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                v2_0 = v0_3.c;
                v4 = v0_3.b;
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final Object D0(kotlin.coroutines.Continuation p19)
    {
        com.yunke.rpa.uni.BySelector v2_1;
        if (!(p19 instanceof com.yunke.helper.script.util.WechatScriptUtil$o0)) {
            v2_1 = new com.yunke.helper.script.util.WechatScriptUtil$o0(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatScriptUtil$o0) p19);
            Object v3_27 = ((com.yunke.helper.script.util.WechatScriptUtil$o0) p19).d;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$o0) p19).d = (v3_27 - -2147483648);
            }
        }
        String v6_0 = v2_1;
        int v4_5;
        Object v3_6;
        Object v3_18;
        int v19_1;
        Object v3_5;
        Integer v1_15;
        Integer v1_1 = v6_0.b;
        com.yunke.rpa.uni.BySelector v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_0.d = 1;
                v1_1 = this.Q(v6_0);
                if (v1_1 != v2_2) {
                    if (!((Boolean) v1_1).booleanValue()) {
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备点击朋友圈");
                        Integer v1_23 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").w("朋友圈个人相册").w0(1);
                        v6_0.d = 2;
                        v1_1 = v1_23.l0(2000, v6_0);
                        if (v1_1 != v2_2) {
                            Object v3_32 = ((com.yunke.rpa.uni.UiObject) v1_1);
                            if (v3_32 == null) {
                            } else {
                                v6_0.d = 3;
                                v1_15 = 1;
                                if (com.yunke.rpa.uni.UiObject.B(v3_32, 0, 0, v6_0, 3, 0) != v2_2) {
                                    v6_0.d = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(4000, v6_0) != v2_2) {
                                        int v4_0 = com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "ID_USER_SNS_ITEM_PIC_OR_VIDEO");
                                        Object v3_4 = com.yunke.rpa.api.By.a.X(v4_0).w0(v1_15);
                                        v6_0.d = 5;
                                        v3_5 = v3_4.l0(500, v6_0);
                                        if (v3_5 != v2_2) {
                                            v3_6 = ((com.yunke.rpa.uni.UiObject) v3_5);
                                            int v5_1 = com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "ID_USER_SNS_ITEM_TEXT_OR_LINK");
                                            int v4_4 = com.yunke.rpa.api.By.a.X(v5_1).w0(v1_15);
                                            v6_0.a = v3_6;
                                            v6_0.d = 6;
                                            v4_5 = v4_4.l0(500, v6_0);
                                            if (v4_5 != v2_2) {
                                                int v8_0;
                                                int v4_6 = ((com.yunke.rpa.uni.UiObject) v4_5);
                                                int v5_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_SPECIAL_LINE_BLACK);
                                                int v7_2 = com.yunke.helper.script.Script.a.n();
                                                if (v3_6 != null) {
                                                    v8_0 = 0;
                                                } else {
                                                    v8_0 = v1_15;
                                                }
                                                int v12_0;
                                                if (v4_6 != 0) {
                                                    v12_0 = 0;
                                                } else {
                                                    v12_0 = v1_15;
                                                }
                                                int v13;
                                                if (v5_4 != 0) {
                                                    v13 = 0;
                                                } else {
                                                    v13 = v1_15;
                                                }
                                                v19_1 = 3;
                                                StringBuilder v14_1 = new StringBuilder();
                                                v14_1.append(v8_0);
                                                v14_1.append("---");
                                                v14_1.append(v12_0);
                                                v14_1.append("---");
                                                v14_1.append(v13);
                                                com.yunke.util.j.a(v7_2, v14_1.toString());
                                                if ((v5_4 == 0) || ((v3_6 != null) || (v4_6 != 0))) {
                                                    if ((v3_6 != null) || (v4_6 != 0)) {
                                                        if (v3_6 == null) {
                                                            if (v4_6 == 0) {
                                                                v6_0.a = 0;
                                                                v6_0.d = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                                                                    int v4_10 = com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO_DETAIL_BOTTOM_MENU;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "ID_USER_SNS_ITEM_PIC_OR_VIDEO_DETAIL_BOTTOM_MENU");
                                                                    Object v3_17 = com.yunke.rpa.api.By.a.X(v4_10).w0(v1_15);
                                                                    v6_0.d = 10;
                                                                    v3_18 = v3_17.l0(1500, v6_0);
                                                                    if (v3_18 != v2_2) {
                                                                        if (((com.yunke.rpa.uni.UiObject) v3_18) == null) {
                                                                            com.yunke.rpa.uni.BySelector v2_4 = com.yunke.rpa.api.By.a;
                                                                            if (v2_4.q("android.widget.LinearLayout").v("赞").w0(v1_15).P(1000) == null) {
                                                                                if (v2_4.q("android.widget.LinearLayout").v("评论").w0(v1_15).P(1000) == null) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(v19_1);
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                                                                }
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                                                            }
                                                                        } else {
                                                                            com.yunke.rpa.api.By.a.f();
                                                                            v6_0.d = 11;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                v6_0.a = 0;
                                                                v6_0.d = 8;
                                                                if (com.yunke.rpa.uni.UiObject.B(v4_6, 0, 0, v6_0, 3, 0) != v2_2) {
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            v6_0.a = v4_6;
                                                            v6_0.d = 7;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_6, 0, 0, v6_0, 3, 0) != v2_2) {
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                                                }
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
                                    return v2_2;
                                }
                            }
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_15 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_15 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_5 = v1_1;
                v1_15 = 1;
                break;
            case 6:
                v3_6 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_5 = v1_1;
                v1_15 = 1;
                break;
            case 7:
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_15 = 1;
                v19_1 = 3;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_15 = 1;
                v19_1 = 3;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_18 = v1_1;
                v1_15 = 1;
                v19_1 = 3;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
    }

    public final Object F(kotlin.coroutines.Continuation p14)
    {
        String v0_2;
        if (!(p14 instanceof com.yunke.helper.script.util.WechatScriptUtil$r)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$r(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$r) p14);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$r) p14).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$r) p14).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v14_1;
        com.yunke.rpa.uni.UiObject v14_2 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_2);
            com.yunke.rpa.uni.UiObject v14_5 = com.yunke.rpa.api.By.a.V0("完成").C(1);
            v0_2.c = 1;
            v14_2 = v14_5.l0(2000, v0_2);
            if (v14_2 != v1_1) {
                v14_1 = ((com.yunke.rpa.uni.UiObject) v14_2);
                if (v14_1 != null) {
                    if (v14_1 != null) {
                        if (v14_1 != null) {
                            if (v14_1 == null) {
                                com.yunke.rpa.uni.UiObject v14_18 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(1);
                                v0_2.c = 5;
                                v14_2 = v14_18.l0(2000, v0_2);
                                if (v14_2 != v1_1) {
                                    v14_1 = ((com.yunke.rpa.uni.UiObject) v14_2);
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject v14_14 = com.yunke.rpa.api.By.a.V0("下一步").C(1);
                            v0_2.c = 4;
                            v14_2 = v14_14.l0(2000, v0_2);
                            if (v14_2 != v1_1) {
                                v14_1 = ((com.yunke.rpa.uni.UiObject) v14_2);
                            }
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject v14_11 = com.yunke.rpa.api.By.a.V0("确定").C(1);
                        v0_2.c = 3;
                        v14_2 = v14_11.l0(1500, v0_2);
                        if (v14_2 != v1_1) {
                            v14_1 = ((com.yunke.rpa.uni.UiObject) v14_2);
                        }
                    }
                } else {
                    com.yunke.rpa.uni.UiObject v14_8 = com.yunke.rpa.api.By.a.V0("发送").C(1);
                    v0_2.c = 2;
                    v14_2 = v14_8.l0(1500, v0_2);
                    if (v14_2 != v1_1) {
                        v14_1 = ((com.yunke.rpa.uni.UiObject) v14_2);
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_2);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_2);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v14_2);
                    } else {
                        if (v2_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v14_2);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_2);
                            }
                        }
                    }
                }
            }
        }
        return v14_1;
    }

    public final String G()
    {
        try {
            String v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        } catch (String v0_8) {
            v0_8.getMessage();
            return "";
        }
        if ((v0_3 == null) || (android.text.TextUtils.isEmpty(v0_3.getText()))) {
            return "";
        } else {
            String v1_0 = v0_3.getText().toString();
            String v2_1 = new StringBuilder();
            v2_1.append("---it.text.toString()--");
            v2_1.append(v1_0);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            if ((!kotlin.text.StringsKt.contains$default(v1_0, "(", 0, 2, 0)) || (!kotlin.text.StringsKt.contains$default(v1_0, ")", 0, 2, 0))) {
                return "";
            } else {
                String v0_11 = v1_0.substring(0, kotlin.text.StringsKt.lastIndexOf$default(v1_0, "(", 0, 0, 6, 0));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "this as java.lang.String…ing(startIndex, endIndex)");
                return v0_11;
            }
        }
    }

    public final Object H(kotlin.coroutines.Continuation p4)
    {
        com.yunke.rpa.uni.UiObject v4_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("ScrollView"), 0, 1, 0);
        if (v4_4 == null) {
            return 0;
        } else {
            return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v4_4));
        }
    }

    public final Object I(kotlin.coroutines.Continuation p7)
    {
        com.yunke.rpa.uni.BySelector v0_2;
        if (!(p7 instanceof com.yunke.helper.script.util.WechatScriptUtil$s)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$s(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$s) p7);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$s) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$s) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.rpa.uni.UiObject v7_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.view.ViewGroup"), 0, 1, 0);
            if (v7_4 != null) {
                com.yunke.rpa.uni.UiObject v7_6 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v7_4));
                if (v7_6 != null) {
                    return v7_6;
                }
            }
            v0_2.c = 1;
            v7_1 = this.H(v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_9 = ((com.yunke.rpa.uni.UiObject) v7_1);
        if (v7_9 == null) {
            return 0;
        } else {
            return v7_9.N(com.yunke.rpa.api.By.a.q("android.view.ViewGroup"));
        }
    }

    public final java.util.List J()
    {
        return com.yunke.helper.script.util.WechatScriptUtil.d;
    }

    public final Object K(kotlin.coroutines.Continuation p35)
    {
        String v1_2;
        if (!(p35 instanceof com.yunke.helper.script.util.WechatScriptUtil$t)) {
            v1_2 = new com.yunke.helper.script.util.WechatScriptUtil$t(this, p35);
        } else {
            v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$t) p35);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$t) p35).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$t) p35).e = (v2_2 - -2147483648);
            }
        }
        String v6_0;
        long v13_0;
        String v1_1;
        String v4_1;
        String v1_3;
        Object v0_1;
        String v3_0;
        Object v0_2 = v1_2.c;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_2 = v1_2.e;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_2);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
            String v4_6 = v3_1;
            Object v0_14 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
            v1_2.a = v0_14;
            v1_2.e = 1;
            long v32 = 1000;
            v0_1 = 2;
            com.yunke.helper.script.util.WechatScriptUtil$t v26_1 = v1_2;
            v1_1 = v4_6;
            v4_1 = v26_1;
            if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 200, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 2097134, 0) != v1_1) {
                v3_0 = v0_14;
                long v5_0 = com.yunke.rpa.api.By.a;
                v13_0 = 1000;
                v5_0.P0(1000);
                v6_0 = com.blankj.utilcode.util.g1.i();
                long v5_2 = v5_0.q("TextView").r0("微信号");
                v4_1.a = v3_0;
                v4_1.b = v6_0;
                v4_1.e = v0_1;
                v0_2 = v5_2.l0(1000, v4_1);
                if (v0_2 != v1_1) {
                    Object v0_3 = ((com.yunke.rpa.uni.UiObject) v0_2);
                    if ((v0_3 != null) && (!android.text.TextUtils.isEmpty(v0_3.getText()))) {
                        long v5_5 = com.yunke.helper.script.Script.a;
                        int v7_2 = v5_5.n();
                        String v8_0 = v0_3.Q0();
                        String v9_1 = new StringBuilder();
                        v9_1.append("----微信号：");
                        v9_1.append(v8_0);
                        com.yunke.util.j.a(v7_2, v9_1.toString());
                        int v7_5 = String.valueOf(v0_3.getText()).substring(4);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "this as java.lang.String).substring(startIndex)");
                        long v5_6 = v5_5.n();
                        String v8_5 = new StringBuilder();
                        v8_5.append("substring---");
                        v8_5.append(v7_5);
                        com.yunke.util.j.a(v5_6, v8_5.toString());
                        v3_0.setId(v7_5);
                        Object v0_6 = com.yunke.rpa.api.By.a.q("android.view.View").h(0, 0, v6_0, v0_3.l().top);
                        v4_1.a = v3_0;
                        v4_1.e = 3;
                        v0_2 = v0_6.l0(100, v4_1);
                        if (v0_2 != v1_1) {
                            v1_3 = v3_0;
                            Object v0_9 = ((com.yunke.rpa.uni.UiObject) v0_2);
                            if (v0_9 != null) {
                                String v3_3 = com.yunke.helper.script.Script.a.n();
                                String v4_3 = v0_9.getText();
                                long v5_12 = new StringBuilder();
                                v5_12.append("---text---");
                                v5_12.append(v4_3);
                                com.yunke.util.j.a(v3_3, v5_12.toString());
                                v1_3.setName(v0_9.Q0());
                            }
                            v3_0 = v1_3;
                        } else {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v4_2 == 1) {
                String v4_10 = ((com.yunke.repository.model.TiktokSendActionModel) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v4_1 = v1_2;
                v1_1 = v3_1;
                v3_0 = v4_10;
                v0_1 = 2;
            } else {
                if (v4_2 == 2) {
                    String v4_0 = v1_2.b;
                    String v6_2 = ((com.yunke.repository.model.TiktokSendActionModel) v1_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v4_1 = v1_2;
                    v1_1 = v3_1;
                    v3_0 = v6_2;
                    v6_0 = v4_0;
                    v13_0 = 1000;
                } else {
                    if (v4_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_3 = ((com.yunke.repository.model.TiktokSendActionModel) v1_2.a);
                        kotlin.ResultKt.throwOnFailure(v0_2);
                        v13_0 = 1000;
                    }
                }
            }
        }
        com.yunke.rpa.api.By.a.P0(v13_0);
        return v3_0;
    }

    public final Object L(kotlin.coroutines.Continuation p17)
    {
        Object v1_1;
        if (!(p17 instanceof com.yunke.helper.script.util.WechatScriptUtil$u)) {
            v1_1 = new com.yunke.helper.script.util.WechatScriptUtil$u(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatScriptUtil$u) p17);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$u) p17).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$u) p17).e = (v2_2 - -2147483648);
            }
        }
        Object v3_1;
        String v0_3;
        Object v1_2;
        String v5_1;
        String v4_2;
        long v6_1 = v1_1;
        String v0_7 = v6_1.c;
        Object v1_6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v3_2 = v6_1.e;
        if (v3_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_7);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--getMyWxid--111");
            v6_1.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v6_1) != v1_6) {
                String v8_1;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取当前登录微信号");
                Object v3_8 = com.yunke.rpa.api.By.a.y(com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK, 3));
                String v0_37 = com.yunke.helper.script.Script.a.n();
                if (v3_8 == null) {
                    v8_1 = 0;
                } else {
                    v8_1 = 1;
                }
                String v5_3 = new StringBuilder();
                v5_3.append("--getMyWxid--hhh---");
                v5_3.append(v8_1);
                com.yunke.util.j.c(v0_37, v5_3.toString());
                if (v3_8 == null) {
                    v0_3 = 1;
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--getMyWxid--222");
                    v6_1.e = 3;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v6_1) != v1_6) {
                        v3_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                        v3_1.element = "";
                        v5_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                        v5_1.element = "";
                        int v7_8 = com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "ID_MY_WECHAT_ID");
                        v4_2 = com.yunke.rpa.api.By.a.X(v7_8).w0(v0_3).P(3000);
                        if (v4_2 == null) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--getMyWxid--uiObject----获取失败重新获取");
                            v6_1.a = v3_1;
                            v6_1.b = v5_1;
                            v6_1.e = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6_1) != v1_6) {
                                v1_2 = v5_1;
                                String v5_0 = com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "ID_MY_WECHAT_ID");
                                v4_2 = com.yunke.rpa.api.By.a.X(v5_0).P(3000);
                                v5_1 = v1_2;
                            } else {
                                return v1_6;
                            }
                        }
                    }
                } else {
                    v6_1.e = 2;
                    v0_3 = 1;
                    if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6_1, 3, 0) != v1_6) {
                    }
                }
            }
        } else {
            if (v3_2 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_7);
            } else {
                if (v3_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(v0_7);
                    v0_3 = 1;
                } else {
                    if (v3_2 == 3) {
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        v0_3 = 1;
                    } else {
                        if (v3_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.b);
                            v3_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_7);
                            v0_3 = 1;
                        }
                    }
                }
            }
        }
        Object v1_5 = com.yunke.helper.script.Script.a;
        long v6_0 = v1_5.n();
        if (v4_2 == null) {
            v0_3 = 0;
        }
        int v7_2 = new StringBuilder();
        v7_2.append("--getMyWxid--uiObject----");
        v7_2.append(v0_3);
        com.yunke.util.j.c(v6_0, v7_2.toString());
        if (v4_2 != null) {
            com.yunke.util.j.c(v1_5.n(), "--getMyWxid--333");
            if (!android.text.TextUtils.isEmpty(v4_2.getText())) {
                String v0_11 = String.valueOf(v4_2.getText()).substring(4);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "this as java.lang.String).substring(startIndex)");
                v3_1.element = kotlin.text.StringsKt.trim(v0_11).toString();
            }
            com.yunke.util.j.c(v1_5.n(), "--getMyWxid--444");
            String v0_18 = com.yunke.rpa.api.By.a.q("android.view.View").h(0, 0, com.blankj.utilcode.util.g1.i(), v4_2.l().top).P(100);
            if (v0_18 != null) {
                v5_1.element = v0_18.Q0();
            }
            if (((CharSequence) v5_1.element).length() == 0) {
                com.yunke.util.j.c(v1_5.n(), "--getMyWxid--555");
                String v0_26 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_PAGE_REMARK_8056));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_26, "getNodeInfoText(Accessib….ID_MY_PAGE_REMARK_8056))");
                v5_1.element = v0_26;
            }
        }
        String v0_27 = v1_5.n();
        Object v1_7 = v3_1.element;
        String v4_12 = v5_1.element;
        long v6_9 = new StringBuilder();
        v6_9.append("--getMyWxid--555--wxid");
        v6_9.append(v1_7);
        v6_9.append("====name");
        v6_9.append(v4_12);
        com.yunke.util.j.c(v0_27, v6_9.toString());
        return new kotlin.Pair(v3_1.element, v5_1.element);
    }

    public final Object M(int p17, String p18, String p19, kotlin.coroutines.Continuation p20)
    {
        int v1_2;
        if (!(p20 instanceof com.yunke.helper.script.util.WechatScriptUtil$v)) {
            v1_2 = new com.yunke.helper.script.util.WechatScriptUtil$v(this, p20);
        } else {
            v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$v) p20);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$v) p20).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$v) p20).g = (v2_2 - -2147483648);
            }
        }
        int v10_0;
        int v1_3;
        int v11_1;
        String v9_0;
        com.yunke.rpa.uni.UiObject v4_1;
        int v10_2;
        String v9_1;
        com.yunke.rpa.uni.UiObject v4_2;
        IllegalStateException v0_5;
        IllegalStateException v0_4 = v1_2.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_0 = v1_2.g;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_4);
            v0_5 = p17;
            v4_1 = p19;
            v9_0 = v1_2;
            v10_0 = 0;
            v1_3 = p18;
            if (v10_0 >= v0_5) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                v9_0.c = v1_3;
                v9_0.d = v4_1;
                v9_0.a = v0_5;
                v9_0.b = v10_0;
                v9_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v9_0) != v3_0) {
                    v10_2 = v4_1;
                    v4_2 = v10_0;
                    v11_1 = v1_3;
                    v1_2 = v9_0;
                    v9_1 = v0_5;
                    IllegalStateException v0_11 = com.yunke.rpa.api.By.a.q(v11_1).n0(v10_2);
                    v1_2.c = v11_1;
                    v1_2.d = v10_2;
                    v1_2.a = v9_1;
                    v1_2.b = v4_2;
                    v1_2.g = 2;
                    v0_4 = v0_11.l0(1000, v1_2);
                    if (v0_4 == v3_0) {
                        return v3_0;
                    } else {
                        String v13 = v1_2;
                        v1_3 = v11_1;
                        IllegalStateException v0_6 = ((com.yunke.rpa.uni.UiObject) v0_4);
                        if (v0_6 == null) {
                            v4_1 = v10_2;
                            v10_0 = (v4_2 + 1);
                            v0_5 = v9_1;
                            v9_0 = v13;
                        } else {
                            v13.c = 0;
                            v13.d = 0;
                            v13.g = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v0_6, 0, 0, v13, 3, 0) == v3_0) {
                                return v3_0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v1_2.b;
                v9_1 = v1_2.a;
                v10_2 = ((String) v1_2.d);
                v11_1 = ((String) v1_2.c);
                kotlin.ResultKt.throwOnFailure(v0_4);
            } else {
                if (v4_0 == 2) {
                    v4_2 = v1_2.b;
                    v9_1 = v1_2.a;
                    v10_2 = ((String) v1_2.d);
                    v11_1 = ((String) v1_2.c);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v0_4);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object N(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.util.WechatScriptUtil$w)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$w(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$w) p11);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$w) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$w) p11).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        CharSequence v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            com.yunke.helper.accessibility.n.E1(3);
            v2_1 = "";
            v0_2.a = "";
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                CharSequence v11_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID);
                if ((v11_5 != null) && (v11_5.getText() != null)) {
                    CharSequence v11_8 = v11_5.getText().toString().substring(4);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_8, "this as java.lang.String).substring(startIndex)");
                    int v2_7 = (v11_8.length() - 1);
                    int v6_1 = 0;
                    int v7 = 0;
                    while (v6_1 <= v2_7) {
                        int v8_0;
                        if (v7 != 0) {
                            v8_0 = v2_7;
                        } else {
                            v8_0 = v6_1;
                        }
                        int v8_3;
                        if (kotlin.jvm.internal.Intrinsics.compare(v11_8.charAt(v8_0), 32) > 0) {
                            v8_3 = 0;
                        } else {
                            v8_3 = 1;
                        }
                        if (v7 != 0) {
                            if (v8_3 == 0) {
                                break;
                            }
                            v2_7--;
                        } else {
                            if (v8_3 != 0) {
                                v6_1++;
                            } else {
                                v7 = 1;
                            }
                        }
                    }
                    v2_1 = v11_8.subSequence(v6_1, (v2_7 + 1)).toString();
                }
                com.yunke.helper.accessibility.n.E1(0);
                v0_2.a = v2_1;
                v0_2.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                    return v2_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    String v0_6 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    return v0_6;
                }
            }
        }
        return v1_1;
    }

    public final Object O(kotlin.coroutines.Continuation p7)
    {
        IllegalStateException v0_3;
        if (!(p7 instanceof com.yunke.helper.script.util.WechatScriptUtil$x)) {
            v0_3 = new com.yunke.helper.script.util.WechatScriptUtil$x(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatScriptUtil$x) p7);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$x) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$x) p7).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Integer v7_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.MainCoroutineDispatcher v2_0 = v0_3.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Integer v7_3 = new kotlin.jvm.internal.Ref$IntRef();
            kotlinx.coroutines.MainCoroutineDispatcher v2_1 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.script.util.WechatScriptUtil$y v4_1 = new com.yunke.helper.script.util.WechatScriptUtil$y(v7_3, 0);
            v0_3.a = v7_3;
            v0_3.d = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v2_1, v4_1, v0_3) != v1_1) {
                v0_4 = v7_3;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_4 = ((kotlin.jvm.internal.Ref$IntRef) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_4.element);
    }

    public final Object P(String p3, java.util.List p4, kotlin.coroutines.Continuation p5)
    {
        if ((!android.text.TextUtils.isEmpty(p3)) && ((p4 != null) && (!p4.isEmpty()))) {
            java.util.ArrayList v5_3 = new java.util.ArrayList();
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                Object v0_1 = v4_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_1).getUserThirdId(), p3)) {
                    v5_3.add(v0_1);
                }
            }
            java.util.ArrayList v3_1 = kotlin.collections.CollectionsKt.toMutableList(v5_3);
            if (v3_1 == null) {
                v3_1 = new java.util.ArrayList();
            }
            return v3_1;
        } else {
            return new java.util.ArrayList();
        }
    }

    public final Object Q(kotlin.coroutines.Continuation p15)
    {
        Object v0_8;
        if (!(p15 instanceof com.yunke.helper.script.util.WechatScriptUtil$z)) {
            v0_8 = new com.yunke.helper.script.util.WechatScriptUtil$z(this, p15);
        } else {
            v0_8 = ((com.yunke.helper.script.util.WechatScriptUtil$z) p15);
            Object v1_20 = ((com.yunke.helper.script.util.WechatScriptUtil$z) p15).d;
            if ((v1_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$z) p15).d = (v1_20 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$z v4 = v0_8;
        Object v0_4;
        Object v15_5;
        Object v1_22;
        Object v1_13;
        Object v15_16;
        Object v15_4 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                v4.a = this;
                v4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                    v1_22 = this;
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--goToCustomerInfo--");
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("前往客户信息界面");
                    Object v15_39 = com.yunke.rpa.api.By.a.z("更多信息").m("ImageView");
                    v4.a = v1_22;
                    v4.d = 2;
                    v15_4 = v15_39.l0(-1, v4);
                    if (v15_4 != v0_1) {
                        v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                        if (v15_5 != null) {
                            if (v15_5 != null) {
                                Object v1_4 = v15_5;
                                if (v1_4 == null) {
                                } else {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----111");
                                    v4.a = 0;
                                    v4.d = 6;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 3, 0) != v0_1) {
                                        v4.d = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                            v15_16 = com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_GROUP_ITEM_IMAGE, 0);
                                            if (v15_16 == null) {
                                                Object v15_17 = com.yunke.helper.script.Script.a;
                                                com.yunke.util.j.c(v15_17.n(), "点击更多----查找添加成员失败");
                                                Object v1_9 = com.yunke.rpa.api.By.a.q("ImageView").P(-1);
                                                if (v1_9 == null) {
                                                } else {
                                                    Object v15_21 = v15_17.n();
                                                    int v2_3 = v1_9.R();
                                                    int v3_2 = new StringBuilder();
                                                    v3_2.append("准备点击更多----22222---");
                                                    v3_2.append(v2_3);
                                                    com.yunke.util.j.c(v15_21, v3_2.toString());
                                                    v4.d = 10;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 3, 0) != v0_1) {
                                                        v4.d = 11;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    } else {
                                                        return v0_1;
                                                    }
                                                }
                                            } else {
                                                Object v1_11 = com.yunke.rpa.api.By.a.y(v15_16);
                                                if (v1_11 == null) {
                                                    v4.a = v15_16;
                                                    v4.d = 9;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                        v0_4 = v15_16;
                                                        Object v15_28 = com.yunke.helper.script.Script.a.n();
                                                        Object v1_17 = new StringBuilder();
                                                        v1_17.append("点击更多----222----");
                                                        v1_17.append(v0_4);
                                                        com.yunke.util.j.c(v15_28, v1_17.toString());
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    } else {
                                                        return v0_1;
                                                    }
                                                } else {
                                                    v4.a = v15_16;
                                                    v4.d = 8;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 3, 0) != v0_1) {
                                                        v1_13 = v15_16;
                                                        v15_16 = v1_13;
                                                    } else {
                                                        return v0_1;
                                                    }
                                                }
                                            }
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        return v0_1;
                                    }
                                }
                            } else {
                                Object v15_8 = com.yunke.rpa.api.By.a.z("聊天信息").m("ImageView");
                                v4.a = 0;
                                v4.d = 5;
                                v15_4 = v15_8.l0(-1, v4);
                                if (v15_4 != v0_1) {
                                    v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                } else {
                                    return v0_1;
                                }
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000");
                            Object v15_44 = com.yunke.rpa.api.By.a.z("聊天信息").m("ImageView");
                            v4.a = v1_22;
                            v4.d = 3;
                            v15_4 = v15_44.l0(-1, v4);
                            if (v15_4 != v0_1) {
                                v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                if (v15_5 != null) {
                                } else {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000---111");
                                    Object v1_1 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "ID_CHATTING_MORE");
                                    Object v15_3 = com.yunke.rpa.api.By.a.X(v1_1).m("ImageView");
                                    v4.a = 0;
                                    v4.d = 4;
                                    v15_4 = v15_3.l0(-1, v4);
                                    if (v15_4 != v0_1) {
                                        v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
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
                v1_22 = ((com.yunke.helper.script.util.WechatScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                v1_22 = ((com.yunke.helper.script.util.WechatScriptUtil) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                v1_13 = ((android.view.accessibility.AccessibilityNodeInfo) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 9:
                v0_4 = ((android.view.accessibility.AccessibilityNodeInfo) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                v15_28 = com.yunke.helper.script.Script.a.n();
                v1_17 = new StringBuilder();
                v1_17.append("点击更多----222----");
                v1_17.append(v0_4);
                com.yunke.util.j.c(v15_28, v1_17.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 10:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v15_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----查找更多失败");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final void R(android.content.Context p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        android.content.Intent v0_2 = new android.content.Intent();
        v0_2.setAction("android.intent.action.MAIN");
        v0_2.addFlags(268468224);
        v0_2.putExtra("nofification_type", "new_msg_nofification");
        v0_2.putExtra("Contact_User", p5);
        v0_2.putExtra("Main_User", p6);
        v0_2.putExtra("biz_chat_from_scene", 4);
        com.yunke.util.ActivityUtil v5_4 = new android.os.Bundle();
        v5_4.putInt("Chat_Mode", 1);
        v5_4.putInt("chat_from_scene", 1);
        v0_2.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI"));
        com.yunke.util.ActivityUtil.a.a(p4, v0_2);
        return;
    }

    public final Object S(kotlin.coroutines.Continuation p4)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI")) {
            String v4_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FRIEND_ERROR_TEXT);
            if ((v4_6 != null) && (v4_6.getText() != null)) {
                String v4_3 = v4_6.getText().toString();
                String v0_1 = com.yunke.helper.script.Script.a.n();
                String v1_1 = new StringBuilder();
                v1_1.append("有Text:");
                v1_1.append(v4_3);
                com.yunke.util.j.c(v0_1, v1_1.toString());
                return v4_3;
            }
        }
        return 0;
    }

    public final Object T(com.yunke.common.net.entity.TaskEntity p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.util.WechatScriptUtil$a0)) {
            v0_3 = new com.yunke.helper.script.util.WechatScriptUtil$a0(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatScriptUtil$a0) p15);
            String v1_3 = ((com.yunke.helper.script.util.WechatScriptUtil$a0) p15).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$a0) p15).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$a0 v4 = v0_3;
        Object v15_3 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_3);
                if (p14.getSearchType() != 2) {
                    if (p14.getType() == 1) {
                        if (!android.text.TextUtils.isEmpty(p14.getContent())) {
                            Object v15_19 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                            v4.a = p14;
                            v4.d = 1;
                            v15_3 = v15_19.l0(1500, v4);
                            if (v15_3 != v0_1) {
                                Object v15_20 = ((com.yunke.rpa.uni.UiObject) v15_3);
                                if (v15_20 == null) {
                                } else {
                                    Integer v14_24 = p14.getContent();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_24, "msg.content");
                                    v4.a = 0;
                                    v4.d = 2;
                                    if (v15_20.N0(v14_24, v4) != v0_1) {
                                        v4.d = 3;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                            Integer v14_30 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1);
                                            v4.d = 4;
                                            v15_3 = v14_30.l0(2000, v4);
                                            if (v15_3 != v0_1) {
                                                String v1_8 = ((com.yunke.rpa.uni.UiObject) v15_3);
                                                if (v1_8 == null) {
                                                    v4.d = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                                        Object v15_1 = com.yunke.helper.util.WechatUI.ID_RESEND_PUSH;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "ID_RESEND_PUSH");
                                                        Integer v14_5 = com.yunke.rpa.api.By.a.X(v15_1).w0(1);
                                                        v4.d = 7;
                                                        v15_3 = v14_5.l0(1000, v4);
                                                        if (v15_3 != v0_1) {
                                                            if (((com.yunke.rpa.uni.UiObject) v15_3) == null) {
                                                            } else {
                                                                Integer v14_8 = com.yunke.rpa.api.By.a.S0("开启了朋友验证，你还不是他（她）朋友。请先发送朋友验证请求，对方验证通过后，才能聊天。发送朋友验证").w0(1);
                                                                v4.d = 8;
                                                                v15_3 = v14_8.l0(1000, v4);
                                                                if (v15_3 != v0_1) {
                                                                    if (((com.yunke.rpa.uni.UiObject) v15_3) == null) {
                                                                        Integer v14_11 = com.yunke.rpa.api.By.a.S0("消息已发出，但被对方拒收了").w0(1);
                                                                        v4.d = 9;
                                                                        v15_3 = v14_11.l0(1000, v4);
                                                                        if (v15_3 != v0_1) {
                                                                            if (((com.yunke.rpa.uni.UiObject) v15_3) == null) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                                                            }
                                                                        } else {
                                                                            return v0_1;
                                                                        }
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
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
                                                    v4.d = 5;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 3, 0) != v0_1) {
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
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                }
            case 1:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "消息检查正常");
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
    }

    public final boolean U(com.yunke.rpa.uni.UiObject p1, com.yunke.rpa.uni.UiObject p2)
    {
        if ((p1 == 0) || ((p2 == 0) || (p1.l().bottom >= p2.l().top))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void W(Integer p7)
    {
        if (!com.yunke.util.TaskAutoManager.a.k()) {
            String v7_1;
            com.yunke.util.j.a("WechatScriptUtil", "isHasChooseViewApp 开始检查选择应用弹窗");
            if (p7 == null) {
                v7_1 = 10;
            } else {
                v7_1 = p7.intValue();
            }
            int v2_0 = 0;
            while ((v2_0 < v7_1) && (this.Y())) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    v2_0++;
                    com.yunke.rpa.api.By.a.P0(2000);
                    if (this.d0()) {
                        return;
                    }
                } else {
                    com.yunke.util.j.a("WechatScriptUtil", "isHasChooseViewApp 检测到中断，退出");
                    return;
                }
            }
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("微信", 0);
            com.yunke.rpa.api.By.a.P0(1000);
            com.yunke.util.j.a("WechatScriptUtil", "isHasChooseViewApp 选择应用完成");
            return;
        } else {
            com.yunke.util.j.a("WechatScriptUtil", "isHasChooseViewApp 自动任务运行中，跳过");
            return;
        }
    }

    public final boolean Y()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        if (v0_0.q("android.widget.TextView").o0("选择要使用的应用").P(1000) == null) {
            if (v0_0.q("android.widget.TextView").o0("使用主应用打开").P(500) == null) {
                if (v0_0.R0("使用主应用打开，不再询问").P(500) == null) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final boolean Z()
    {
        com.yunke.util.j.c("AutoTaskQueueService", "----isWechatLogin----");
        int v0_6 = com.yunke.helper.script.util.WechatScriptUtil.d.iterator();
        while (v0_6.hasNext()) {
            String v2_1 = ((String) v0_6.next());
            if (com.yunke.rpa.api.By.a.R0(v2_1).P(50) != null) {
                int v0_2 = new StringBuilder();
                v0_2.append("----isWechatLogin----找到了---");
                v0_2.append(v2_1);
                com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
                return 0;
            }
        }
        return 1;
    }

    public final Object a0(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.util.WechatScriptUtil$b0)) {
            v0_3 = new com.yunke.helper.script.util.WechatScriptUtil$b0(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatScriptUtil$b0) p9);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$b0) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$b0) p9).e = (v1_2 - -2147483648);
            }
        }
        String v2_2;
        java.util.Iterator v5_0;
        Boolean v9_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_3.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            com.yunke.util.j.c("AutoTaskQueueService", "----isWechatLogin----");
            v5_0 = com.yunke.helper.script.util.WechatScriptUtil.d.iterator();
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_2 = ((String) v0_3.b);
                v5_0 = ((java.util.Iterator) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
                if (((com.yunke.rpa.uni.UiObject) v9_1) != null) {
                    Boolean v9_14 = new StringBuilder();
                    v9_14.append("----isWechatLogin----找到了---");
                    v9_14.append(v2_2);
                    com.yunke.util.j.c("AutoTaskQueueService", v9_14.toString());
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        }
        if (!v5_0.hasNext()) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            v2_2 = ((String) v5_0.next());
            Boolean v9_12 = com.yunke.rpa.api.By.a.R0(v2_2);
            v0_3.a = v5_0;
            v0_3.b = v2_2;
            v0_3.e = 1;
            v9_1 = v9_12.l0(50, v0_3);
            if (v9_1 != v1_1) {
            } else {
                return v1_1;
            }
        }
    }

    public final Object b0(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.script.util.WechatScriptUtil$c0)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$c0(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$c0) p13);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$c0) p13).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$c0) p13).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.api.By v13_5;
        com.yunke.rpa.api.By v13_2 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回1次");
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                com.yunke.rpa.api.By v13_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置备注和标签").w0(1);
                v0_2.c = 2;
                v13_2 = v13_13.l0(1000, v0_2);
                if (v13_2 != v1_1) {
                    v13_5 = ((com.yunke.rpa.uni.UiObject) v13_2);
                    if (v13_5 != null) {
                        if (v13_5 == null) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回1次---朋友设置");
                            com.yunke.rpa.api.By v13_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("朋友设置").w0(1);
                            v0_2.c = 4;
                            v13_2 = v13_25.l0(1000, v0_2);
                            if (v13_2 == v1_1) {
                            }
                        } else {
                            if (v13_5 == null) {
                                com.yunke.rpa.api.By.a.f();
                            } else {
                                return "";
                            }
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回1次---设置备注");
                        com.yunke.rpa.api.By v13_19 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置备注").w0(1);
                        v0_2.c = 3;
                        v13_2 = v13_19.l0(1000, v0_2);
                        if (v13_2 != v1_1) {
                            v13_5 = ((com.yunke.rpa.uni.UiObject) v13_2);
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_2);
                            v13_5 = ((com.yunke.rpa.uni.UiObject) v13_2);
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object c0(kotlin.coroutines.Continuation p7)
    {
        int v0_2;
        if (!(p7 instanceof com.yunke.helper.script.util.WechatScriptUtil$d0)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$d0(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$d0) p7);
            int v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$d0) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$d0) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
            com.yunke.rpa.uni.UiObject v2_2 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "ID_CHAT_LIST");
            Boolean v7_4 = v7_3.V(v2_2);
            v0_2.c = 1;
            v7_1 = v7_4.l0(2000, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        Boolean v7_7 = ((com.yunke.rpa.uni.UiObject) v7_1);
        if ((v7_7 != null) && (v7_7.getChildCount() > 0)) {
            int v1_5 = (v7_7.getChildCount() - 1);
            while (-1 < v1_5) {
                com.yunke.rpa.uni.UiObject v2_5 = v7_7.o(v1_5);
                if (v2_5 != null) {
                    Boolean v7_10 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v4_3 = new StringBuilder();
                    v4_3.append("---index--");
                    v4_3.append(v1_5);
                    com.yunke.util.j.c(v7_10, v4_3.toString());
                    Boolean v7_14 = v2_5.N(com.yunke.rpa.api.By.a.q("ImageView").x("头像"));
                    if (v7_14 != null) {
                        v2_5 = v7_14;
                    }
                    if (v2_5.l().left <= 200) {
                        v3_0 = 0;
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
                } else {
                    v1_5--;
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---RecyclerView为空或无数据---");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object d(java.util.List p23, kotlin.coroutines.Continuation p24)
    {
        Object v3_1;
        com.yunke.rpa.uni.BySelector v1_0 = p23;
        if (!(p24 instanceof com.yunke.helper.script.util.WechatScriptUtil$a)) {
            v3_1 = new com.yunke.helper.script.util.WechatScriptUtil$a(this, p24);
        } else {
            v3_1 = ((com.yunke.helper.script.util.WechatScriptUtil$a) p24);
            long v4_21 = ((com.yunke.helper.script.util.WechatScriptUtil$a) p24).g;
            if ((v4_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$a) p24).g = (v4_21 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$a v7 = v3_1;
        int v6_1;
        long v4_3;
        com.yunke.rpa.uni.BySelector v1_1;
        Object v5_1;
        long v4_14;
        Object v2_25;
        Object v2_13;
        long v4_1;
        Object v5_3;
        Object v2_0 = v7.e;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v7.a = this;
                v7.b = p23;
                v7.g = 1;
                v2_0 = this.y0(p23, 1, 1, v7);
                if (v2_0 != v3_2) {
                    v5_3 = this;
                    v4_3 = kotlin.collections.CollectionsKt.toMutableList(((java.util.Collection) v2_0));
                    Object v2_3 = com.yunke.helper.script.Script.a.n();
                    int v6_4 = new StringBuilder();
                    v6_4.append("====== remainingLabels===: ");
                    v6_4.append(v4_3);
                    v6_4.append(" =====");
                    v6_4.append(v1_0);
                    com.yunke.util.j.c(v2_3, v6_4.toString());
                    com.yunke.rpa.uni.BySelector v1_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
                    if ((v1_5 == null) || (v1_5.getText() == null)) {
                        v1_1 = 1;
                    } else {
                        v1_1 = (android.text.TextUtils.equals("选择标签", v1_5.getText()) ^ 1);
                    }
                    if ((!v4_3.isEmpty()) || (v1_1 != null)) {
                        v2_13 = v4_3.iterator();
                        if (!v2_13.hasNext()) {
                            if (v1_1 != null) {
                            } else {
                                com.yunke.rpa.uni.BySelector v1_12 = com.yunke.rpa.api.By.a.q("Button").n0("完成").C(1).w0(1);
                                v7.a = 0;
                                v7.b = 0;
                                v7.g = 16;
                                v2_0 = v1_12.l0(500, v7);
                                if (v2_0 != v3_2) {
                                    long v4_11 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                    if (v4_11 == 0) {
                                    } else {
                                        v7.g = 17;
                                        if (com.yunke.rpa.uni.UiObject.B(v4_11, 0, 0, v7, 3, 0) != v3_2) {
                                            v7.g = 18;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了完成按钮");
                                                return 0;
                                            } else {
                                                return v3_2;
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    }
                                } else {
                                    return v3_2;
                                }
                            }
                        } else {
                            v4_1 = ((String) v2_13.next());
                            int v6_11 = com.yunke.helper.script.Script.a.n();
                            String v10_2 = new StringBuilder();
                            v10_2.append("====== 添加新标签: ");
                            v10_2.append(v4_1);
                            v10_2.append(" =====");
                            com.yunke.util.j.c(v6_11, v10_2.toString());
                            v7.a = v5_3;
                            v7.b = v2_13;
                            v7.c = v4_1;
                            v7.d = v1_1;
                            v7.g = 5;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                v6_1 = v5_3;
                                v5_1 = v2_13;
                                v7.a = v6_1;
                                v7.b = v5_1;
                                v7.c = v4_1;
                                v7.d = v1_1;
                                v7.g = 6;
                                v2_0 = v6_1.C(v7);
                                if (v2_0 != v3_2) {
                                    com.yunke.rpa.uni.UiObject v16_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                    if (v16_1 != null) {
                                        v7.a = v6_1;
                                        v7.b = v5_1;
                                        v7.c = v4_1;
                                        v7.d = v1_1;
                                        v7.g = 7;
                                        com.yunke.helper.script.util.WechatScriptUtil$a v19_0 = v7;
                                        if (com.yunke.rpa.uni.UiObject.B(v16_1, 0, 0, v19_0, 3, 0) != v3_2) {
                                            v7 = v19_0;
                                            v7.a = v6_1;
                                            v7.b = v5_1;
                                            v7.c = v4_1;
                                            v7.d = v1_1;
                                            v7.g = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                                Object v2_24 = com.yunke.rpa.api.By.a.q("EditText").n0("标签名称");
                                                v7.a = v6_1;
                                                v7.b = v5_1;
                                                v7.c = v4_1;
                                                v7.d = v1_1;
                                                v7.g = 9;
                                                v2_0 = v2_24.l0(4000, v7);
                                                if (v2_0 != v3_2) {
                                                    v2_25 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                    if (v2_25 != null) {
                                                        v7.a = v6_1;
                                                        v7.b = v5_1;
                                                        v7.c = 0;
                                                        v7.d = v1_1;
                                                        v7.g = 11;
                                                        if (v2_25.N0(v4_1, v7) != v3_2) {
                                                            v4_14 = v5_1;
                                                            v5_3 = v6_1;
                                                            v7.a = v5_3;
                                                            v7.b = v4_14;
                                                            v7.d = v1_1;
                                                            v7.g = 12;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                                Object v2_35 = com.yunke.rpa.api.By.a.q("Button").n0("确定").C(1);
                                                                v7.a = v5_3;
                                                                v7.b = v4_14;
                                                                v7.d = v1_1;
                                                                v7.g = 13;
                                                                v2_0 = v2_35.l0(3000, v7);
                                                                if (v2_0 != v3_2) {
                                                                    com.yunke.rpa.uni.UiObject v16_3 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                                    if (v16_3 == null) {
                                                                        v2_13 = v4_14;
                                                                    } else {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了确定按钮");
                                                                        v7.a = v5_3;
                                                                        v7.b = v4_14;
                                                                        v7.d = v1_1;
                                                                        v7.g = 14;
                                                                        com.yunke.helper.script.util.WechatScriptUtil$a v19_1 = v7;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v16_3, 0, 0, v19_1, 3, 0) != v3_2) {
                                                                            v7 = v19_1;
                                                                            v7.a = v5_3;
                                                                            v7.b = v4_14;
                                                                            v7.d = v1_1;
                                                                            v7.g = 15;
                                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                                            } else {
                                                                                return v3_2;
                                                                            }
                                                                        } else {
                                                                            return v3_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v3_2;
                                                                }
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    } else {
                                                        Object v2_28 = com.yunke.rpa.api.By.a.q("EditText").n0("填写标签名称");
                                                        v7.a = v6_1;
                                                        v7.b = v5_1;
                                                        v7.c = v4_1;
                                                        v7.d = v1_1;
                                                        v7.g = 10;
                                                        v2_0 = v2_28.l0(4000, v7);
                                                        if (v2_0 != v3_2) {
                                                            v2_25 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                            if (v2_25 != null) {
                                                            } else {
                                                                return "查找标签输入框失败";
                                                            }
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    } else {
                                        return "查找添加标签失败";
                                    }
                                } else {
                                    return v3_2;
                                }
                            } else {
                                return v3_2;
                            }
                        }
                    } else {
                        Object v2_11 = com.yunke.rpa.api.By.a.q("Button").n0("完成").C(1).w0(1);
                        v7.a = v5_3;
                        v7.b = v4_3;
                        v7.d = v1_1;
                        v7.g = 2;
                        v2_0 = v2_11.l0(500, v7);
                        if (v2_0 != v3_2) {
                            Object v2_12 = ((com.yunke.rpa.uni.UiObject) v2_0);
                            if (v2_12 == null) {
                            } else {
                                v7.a = 0;
                                v7.b = 0;
                                v7.g = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v2_12, 0, 0, v7, 3, 0) != v3_2) {
                                    v7.g = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                        return 0;
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                    return v3_2;
                                }
                            }
                        } else {
                            return v3_2;
                        }
                    }
                } else {
                    return v3_2;
                }
            case 1:
                v1_0 = ((java.util.List) v7.b);
                long v4_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v5_3 = v4_5;
                break;
            case 2:
                v1_1 = v7.d;
                v4_3 = ((java.util.List) v7.b);
                v5_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v2_0);
                return 0;
            case 5:
                v1_1 = v7.d;
                v4_1 = ((String) v7.c);
                v5_1 = ((java.util.Iterator) v7.b);
                v6_1 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 6:
                v1_1 = v7.d;
                v4_1 = ((String) v7.c);
                v5_1 = ((java.util.Iterator) v7.b);
                v6_1 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 7:
                v1_1 = v7.d;
                v4_1 = ((String) v7.c);
                v5_1 = ((java.util.Iterator) v7.b);
                v6_1 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 8:
                v1_1 = v7.d;
                v4_1 = ((String) v7.c);
                v5_1 = ((java.util.Iterator) v7.b);
                v6_1 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 9:
                v1_1 = v7.d;
                v4_1 = ((String) v7.c);
                v5_1 = ((java.util.Iterator) v7.b);
                v6_1 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 10:
                v1_1 = v7.d;
                v4_1 = ((String) v7.c);
                v5_1 = ((java.util.Iterator) v7.b);
                v6_1 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 11:
                v1_1 = v7.d;
                v4_14 = ((java.util.Iterator) v7.b);
                v5_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 12:
                v1_1 = v7.d;
                v4_14 = ((java.util.Iterator) v7.b);
                v5_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 13:
                v1_1 = v7.d;
                v4_14 = ((java.util.Iterator) v7.b);
                v5_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 14:
                v1_1 = v7.d;
                v4_14 = ((java.util.Iterator) v7.b);
                v5_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 15:
                v1_1 = v7.d;
                v4_14 = ((java.util.Iterator) v7.b);
                v5_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v2_0);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了完成按钮");
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    public final boolean d0()
    {
        int v13;
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        String v2_9 = v0_0.q("android.widget.TextView").n0("微信").P(500);
        StringBuilder v6_5 = v0_0.q("android.widget.TextView").n0("WeChat").P(10);
        com.yunke.rpa.uni.UiObject v9_2 = v0_0.q("android.widget.TextView").n0("通讯录").P(10);
        if (v2_9 == null) {
            v13 = 0;
        } else {
            v13 = 1;
        }
        int v14;
        if (v6_5 == null) {
            v14 = 0;
        } else {
            v14 = 1;
        }
        int v15;
        if (v9_2 == null) {
            v15 = 0;
        } else {
            v15 = 1;
        }
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("----main1");
        v11_1.append(v13);
        v11_1.append("-----main2");
        v11_1.append(v14);
        v11_1.append("---main11");
        v11_1.append(v15);
        com.yunke.util.j.c("AutoTaskQueueService", v11_1.toString());
        if ((v2_9 == null) && ((v6_5 == null) && (v9_2 == null))) {
            if ((v0_0.q("android.widget.TextView").o0("微信").w0(1).P(500) != null) && (v0_0.z("更多功能").m("android.widget.Button").w0(1).P(10) != null)) {
                String v1_17 = v0_0.q("android.widget.ListView").P(50);
                if (v1_17 != null) {
                    com.yunke.helper.accessibility.n.o1(v1_17);
                    v0_0.P0(1000);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "首页横向滚动");
                }
            }
            String v1_21 = com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK;
            if (v1_21 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "ID_MAIN_ADDRESSBOOK");
                if (v0_0.X(v1_21).w0(1).P(100) == null) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            String v1_2;
            String v2_2 = v0_0.q("android.widget.TextView").n0("通讯录").P(10);
            com.yunke.rpa.uni.UiObject v5_2 = v0_0.q("android.widget.TextView").n0("发现").P(10);
            com.yunke.rpa.uni.UiObject v0_4 = v0_0.q("android.widget.TextView").n0("我").P(10);
            if (v2_2 == null) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
            int v3_1;
            if (v5_2 == null) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            int v4_0;
            if (v0_4 == null) {
                v4_0 = 0;
            } else {
                v4_0 = 1;
            }
            StringBuilder v6_3 = new StringBuilder();
            v6_3.append("----main3");
            v6_3.append(v1_2);
            v6_3.append("-----main4");
            v6_3.append(v3_1);
            v6_3.append("---main5");
            v6_3.append(v4_0);
            com.yunke.util.j.c("AutoTaskQueueService", v6_3.toString());
            if ((v2_2 == null) || ((v5_2 == null) || (v0_4 == null))) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public final Object e(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.util.WechatScriptUtil$b)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$b(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$b) p7);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$b) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$b) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil v2_4;
        kotlin.Unit v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatScriptUtil v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            kotlin.Unit v7_3 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = com.yunke.helper.accessibility.n.T("正在查找");
            android.view.accessibility.AccessibilityNodeInfo vtmp4 = com.yunke.helper.accessibility.n.T("正在查找联系人...");
            if ((v7_3 == null) && ((v2_2 == null) && (vtmp4 == null))) {
                com.yunke.util.LogUtils.a.c("无需等待，网络嘎嘎快");
                return kotlin.Unit.INSTANCE;
            } else {
                com.yunke.util.LogUtils.a.c("正在查找-----");
                v0_2.a = this;
                v0_2.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                    v2_4 = this;
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_4.e(v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_4 = ((com.yunke.helper.script.util.WechatScriptUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object e0(kotlin.coroutines.Continuation p18)
    {
        int v1_1;
        if (!(p18 instanceof com.yunke.helper.script.util.WechatScriptUtil$e0)) {
            v1_1 = new com.yunke.helper.script.util.WechatScriptUtil$e0(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatScriptUtil$e0) p18);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$e0) p18).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$e0) p18).g = (v2_2 - -2147483648);
            }
        }
        long v4_29;
        long v4_10;
        long v4_22;
        int v14_3;
        long v6_0;
        int v1_3;
        int v5_0;
        int v3_1;
        Object v0_5 = v1_1.e;
        int v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                Object v0_34 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("微信");
                v1_1.g = 1;
                v0_5 = v0_34.l0(500, v1_1);
                if (v0_5 != v3_0) {
                    Object v0_35 = ((com.yunke.rpa.uni.UiObject) v0_5);
                    long v4_35 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("WeChat");
                    v1_1.a = v0_35;
                    v1_1.g = 2;
                    long v4_36 = v4_35.l0(10, v1_1);
                    if (v4_36 != v3_0) {
                        v14_3 = v0_35;
                        v0_5 = v4_36;
                        v4_29 = ((com.yunke.rpa.uni.UiObject) v0_5);
                        Object v0_38 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("通讯录");
                        v1_1.a = v14_3;
                        v1_1.b = v4_29;
                        v1_1.g = 3;
                        v0_5 = v0_38.l0(10, v1_1);
                        if (v0_5 != v3_0) {
                            String v7_11;
                            Object v0_39 = ((com.yunke.rpa.uni.UiObject) v0_5);
                            if (v14_3 == 0) {
                                v7_11 = 0;
                            } else {
                                v7_11 = 1;
                            }
                            StringBuilder v8_0;
                            if (v4_29 == 0) {
                                v8_0 = 0;
                            } else {
                                v8_0 = 1;
                            }
                            int v11_0;
                            if (v0_39 == null) {
                                v11_0 = 0;
                            } else {
                                v11_0 = 1;
                            }
                            StringBuilder v12_1 = new StringBuilder();
                            v12_1.append("----main1");
                            v12_1.append(v7_11);
                            v12_1.append("-----main2");
                            v12_1.append(v8_0);
                            v12_1.append("---main11");
                            v12_1.append(v11_0);
                            com.yunke.util.j.c("AutoTaskQueueService", v12_1.toString());
                            if ((v14_3 == 0) && ((v4_29 == 0) && (v0_39 == null))) {
                                Object v0_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("微信").w0(1);
                                v1_1.a = 0;
                                v1_1.b = 0;
                                v1_1.g = 7;
                                v0_5 = v0_4.l0(500, v1_1);
                                if (v0_5 != v3_0) {
                                    if (((com.yunke.rpa.uni.UiObject) v0_5) == null) {
                                        long v4_11 = com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "ID_MAIN_ADDRESSBOOK");
                                        Object v0_17 = com.yunke.rpa.api.By.a.X(v4_11).w0(1);
                                        v1_1.a = 0;
                                        v1_1.g = 11;
                                        v0_5 = v0_17.l0(100, v1_1);
                                        if (v0_5 != v3_0) {
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        Object v0_10 = com.yunke.rpa.api.By.a.z("更多功能").m("android.widget.Button").w0(1);
                                        v1_1.g = 8;
                                        v0_5 = v0_10.l0(10, v1_1);
                                        if (v0_5 != v3_0) {
                                            if (((com.yunke.rpa.uni.UiObject) v0_5) == null) {
                                            } else {
                                                Object v0_13 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
                                                v1_1.g = 9;
                                                v0_5 = v0_13.l0(50, v1_1);
                                                if (v0_5 != v3_0) {
                                                    Object v0_14 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                    if (v0_14 == null) {
                                                    } else {
                                                        v6_0 = v0_14;
                                                        v5_0 = 1;
                                                        v4_10 = 0;
                                                        if (v4_10 >= v5_0) {
                                                        } else {
                                                            com.yunke.helper.accessibility.n.o1(v6_0);
                                                            v1_1.a = v6_0;
                                                            v1_1.c = v5_0;
                                                            v1_1.d = v4_10;
                                                            v1_1.g = 10;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "首页横向滚动");
                                                                v4_10++;
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        }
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
                                Object v0_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("通讯录");
                                v1_1.a = 0;
                                v1_1.b = 0;
                                v1_1.g = 4;
                                v0_5 = v0_25.l0(10, v1_1);
                                if (v0_5 != v3_0) {
                                    Object v0_26 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                    long v4_20 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发现");
                                    v1_1.a = v0_26;
                                    v1_1.g = 5;
                                    long v4_21 = v4_20.l0(10, v1_1);
                                    if (v4_21 != v3_0) {
                                        v4_22 = v0_26;
                                        v0_5 = v4_21;
                                        Object v0_27 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                        long v6_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("我");
                                        v1_1.a = v4_22;
                                        v1_1.b = v0_27;
                                        v1_1.g = 6;
                                        int v1_2 = v6_8.l0(10, v1_1);
                                        if (v1_2 != v3_0) {
                                            v3_1 = v0_27;
                                            v0_5 = v1_2;
                                            v1_3 = v4_22;
                                            long v4_23;
                                            Object v0_28 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                            if (v1_3 == 0) {
                                                v4_23 = 0;
                                            } else {
                                                v4_23 = 1;
                                            }
                                            long v6_9;
                                            if (v3_1 == 0) {
                                                v6_9 = 0;
                                            } else {
                                                v6_9 = 1;
                                            }
                                            String v7_9;
                                            if (v0_28 == null) {
                                                v7_9 = 0;
                                            } else {
                                                v7_9 = 1;
                                            }
                                            int v14_1;
                                            StringBuilder v8_2 = new StringBuilder();
                                            v8_2.append("----main3");
                                            v8_2.append(v4_23);
                                            v8_2.append("-----main4");
                                            v8_2.append(v6_9);
                                            v8_2.append("---main5");
                                            v8_2.append(v7_9);
                                            com.yunke.util.j.c("AutoTaskQueueService", v8_2.toString());
                                            if ((v1_3 == 0) || ((v3_1 == 0) || (v0_28 == null))) {
                                                v14_1 = 0;
                                            } else {
                                                v14_1 = 1;
                                            }
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_1);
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
                    return v3_0;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 2:
                long v4_31 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v14_3 = v4_31;
                break;
            case 3:
                v4_29 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v14_3 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 5:
                v4_22 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 6:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v1_3 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 10:
                v4_10 = v1_1.d;
                v5_0 = v1_1.c;
                v6_0 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        int v14_0;
        if (v0_5 == null) {
            v14_0 = 0;
        } else {
            v14_0 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
    }

    public final Object f(String p21, String p22, kotlin.coroutines.Continuation p23)
    {
        String v1_1;
        if (!(p23 instanceof com.yunke.helper.script.util.WechatScriptUtil$c)) {
            v1_1 = new com.yunke.helper.script.util.WechatScriptUtil$c(this, p23);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatScriptUtil$c) p23);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$c) p23).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$c) p23).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$c v6 = v1_1;
        Object v0_35;
        String v3_2;
        String v3_7;
        String v7_1;
        int v4_5;
        String v3_12;
        String v3_21;
        StringBuilder v5_1;
        int v4_1;
        long v11_0;
        String v3_0;
        String v23_1;
        Object v0_3;
        Object v0_1 = v6.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                if (!android.text.TextUtils.isEmpty(p21)) {
                    v0_35 = p21;
                    v6.a = p21;
                    v3_21 = p22;
                    v6.b = p22;
                    v6.e = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                        StringBuilder v5_26 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置备注和标签").w0(1);
                        v6.a = v0_35;
                        v6.b = v3_21;
                        v6.e = 2;
                        StringBuilder v5_0 = v5_26.l0(2000, v6);
                        if (v5_0 != v1_2) {
                            v5_1 = v0_35;
                            v0_1 = v5_0;
                            Object v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            if (v0_2 != null) {
                                v7_1 = 2000;
                                v3_0 = v0_2;
                                v0_3 = v3_21;
                                v4_1 = v5_1;
                                v6.a = v4_1;
                                v6.b = v0_3;
                                v6.e = 4;
                                v23_1 = "没有找到输入框";
                                v11_0 = v7_1;
                                if (com.yunke.rpa.uni.UiObject.B(v3_0, 0, 0, v6, 3, 0) != v1_2) {
                                    v3_2 = v0_3;
                                    v4_5 = v4_1;
                                    v6.a = v4_5;
                                    v6.b = v3_2;
                                    v6.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(v11_0, v6) != v1_2) {
                                        Object v0_12 = com.yunke.helper.script.Script.a.n();
                                        StringBuilder v5_6 = new StringBuilder();
                                        v5_6.append("---addRemarks---");
                                        v5_6.append(v4_5);
                                        v5_6.append("---");
                                        v5_6.append(v3_2);
                                        com.yunke.util.j.a(v0_12, v5_6.toString());
                                        Object v0_14 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        if (android.text.TextUtils.isEmpty(v3_2)) {
                                            v3_2 = "";
                                        }
                                        v0_14.element = v3_2;
                                        if ((v3_2 != null) && (!android.text.TextUtils.isEmpty(((CharSequence) v3_2)))) {
                                            String v3_5 = v0_14.element;
                                            StringBuilder v5_10 = new StringBuilder();
                                            v5_10.append(v4_5);
                                            v5_10.append("_");
                                            v5_10.append(v3_5);
                                            v3_7 = v5_10.toString();
                                            int v4_7 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                                            Object v0_15 = v0_14.element;
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_15);
                                            Object v0_18 = v4_7.n0(((String) v0_15)).w0(1);
                                            v6.a = v3_7;
                                            v6.b = 0;
                                            v6.e = 9;
                                            v0_1 = v0_18.l0(1000, v6);
                                            if (v0_1 != v1_2) {
                                                Object v0_19 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                if (v0_19 == null) {
                                                    return v23_1;
                                                } else {
                                                    v6.a = 0;
                                                    v6.e = 10;
                                                    v0_1 = v0_19.N0(v3_7, v6);
                                                    if (v0_1 != v1_2) {
                                                        ((Boolean) v0_1).getClass();
                                                        v6.e = 11;
                                                        if (kotlinx.coroutines.DelayKt.delay(v11_0, v6) != v1_2) {
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        return v1_2;
                                                    }
                                                }
                                            } else {
                                                return v1_2;
                                            }
                                        } else {
                                            String v3_10 = com.yunke.rpa.api.By.a.R0("备注").w0(1);
                                            v6.a = v4_5;
                                            v6.b = v0_14;
                                            v6.e = 6;
                                            String v3_11 = v3_10.l0(v11_0, v6);
                                            if (v3_11 != v1_2) {
                                                v3_12 = v0_14;
                                                v0_1 = v3_11;
                                                Object v0_23 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                if (v0_23 != null) {
                                                    Object v0_24 = v0_23.u0();
                                                    if (v0_24 != null) {
                                                        Object v0_25 = v0_24.I(com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1));
                                                        if (v0_25 != null) {
                                                            String v7_7 = ((com.yunke.rpa.uni.UiObject) v0_25.get(0)).Q0();
                                                            v3_12.element = v7_7;
                                                            if (!android.text.TextUtils.isEmpty(((CharSequence) v7_7))) {
                                                                String v7_10 = v3_12.element;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_10);
                                                                if (kotlin.text.StringsKt.contains$default(((CharSequence) v7_10), v4_5, 0, 2, 0)) {
                                                                    return "";
                                                                }
                                                            }
                                                            String v7_14 = com.yunke.helper.script.Script.a.n();
                                                            String v8_2 = v3_12.element;
                                                            StringBuilder v9_2 = new StringBuilder();
                                                            v9_2.append("---addRemarks---没有name----");
                                                            v9_2.append(v8_2);
                                                            com.yunke.util.j.a(v7_14, v9_2.toString());
                                                            Object v0_27 = ((com.yunke.rpa.uni.UiObject) v0_25.get(0));
                                                            String v3_13 = v3_12.element;
                                                            StringBuilder v5_18 = new StringBuilder();
                                                            v5_18.append(v4_5);
                                                            v5_18.append("_");
                                                            v5_18.append(v3_13);
                                                            String v3_14 = v5_18.toString();
                                                            v6.a = 0;
                                                            v6.b = 0;
                                                            v6.e = 7;
                                                            if (v0_27.N0(v3_14, v6) != v1_2) {
                                                                v6.e = 8;
                                                                if (kotlinx.coroutines.DelayKt.delay(v11_0, v6) != v1_2) {
                                                                    return "";
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                return v23_1;
                                            } else {
                                                return v1_2;
                                            }
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                Object v0_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置朋友资料").w0(1);
                                v6.a = v5_1;
                                v6.b = v3_21;
                                v6.e = 3;
                                v7_1 = 2000;
                                v0_1 = v0_7.l0(2000, v6);
                                if (v0_1 != v1_2) {
                                    v4_1 = v5_1;
                                    Object v0_8 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                    if (v0_8 != null) {
                                        v3_0 = v0_8;
                                        v0_3 = v3_21;
                                    } else {
                                        return "没有进入到设置备注和标签页";
                                    }
                                } else {
                                    return v1_2;
                                }
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        return v1_2;
                    }
                } else {
                    return "没有备注";
                }
            case 1:
                v3_21 = ((String) v6.b);
                StringBuilder v5_21 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_35 = v5_21;
                break;
            case 2:
                v3_21 = ((String) v6.b);
                v5_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v3_21 = ((String) v6.b);
                v4_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v7_1 = 2000;
                break;
            case 4:
                v3_2 = ((String) v6.b);
                v4_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v23_1 = "没有找到输入框";
                v11_0 = 2000;
                break;
            case 5:
                v3_2 = ((String) v6.b);
                v4_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v23_1 = "没有找到输入框";
                v11_0 = 2000;
                break;
            case 6:
                v3_12 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.b);
                v4_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v23_1 = "没有找到输入框";
                v11_0 = 2000;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v11_0 = 2000;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return "";
            case 9:
                v3_7 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v23_1 = "没有找到输入框";
                v11_0 = 2000;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v11_0 = 2000;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    public final boolean f0()
    {
        return this.i0(0, 1);
    }

    public final Object g(String p20, String p21, boolean p22, boolean p23, com.yunke.common.net.entity.FriendVerificationTemplateModel p24, kotlin.coroutines.Continuation p25)
    {
        String v1_1;
        if (!(p25 instanceof com.yunke.helper.script.util.WechatScriptUtil$d)) {
            v1_1 = new com.yunke.helper.script.util.WechatScriptUtil$d(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatScriptUtil$d) p25);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$d) p25).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$d) p25).i = (v2_2 - -2147483648);
            }
        }
        int v6_1;
        int v4_4;
        String v7_0;
        String v13_1;
        int v6_3;
        StringBuilder v15_1;
        Object v0_8;
        String v13_4;
        String v7_4;
        Object v0_27;
        String v13_6;
        String v7_6;
        StringBuilder v15_4;
        int v6_8;
        StringBuilder v12_1;
        StringBuilder v15_6;
        StringBuilder v12_3;
        int v4_15;
        String v5_10;
        String v16;
        Object v0_15;
        String v17;
        StringBuilder v12_6;
        int v4_0;
        String v13_16;
        StringBuilder v15_14;
        int v4_3;
        Object v0_3 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                if (!android.text.TextUtils.isEmpty(p20)) {
                    v1_1.a = p20;
                    v1_1.b = p21;
                    v6_3 = p24;
                    v1_1.c = p24;
                    v12_3 = p22;
                    v1_1.e = p22;
                    v1_1.f = p23;
                    v1_1.i = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                        v13_6 = p21;
                        v4_0 = p23;
                        v15_6 = p20;
                        Object v0_7 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置备注和标签").w0(1);
                        v1_1.a = v15_6;
                        v1_1.b = v13_6;
                        v1_1.c = v6_3;
                        v1_1.e = v12_3;
                        v1_1.f = v4_0;
                        v1_1.i = 2;
                        v16 = "没有找到输入框";
                        v17 = "";
                        v0_3 = v0_7.l0(2000, v1_1);
                        if (v0_3 != v3_0) {
                            v13_4 = v6_3;
                            v6_1 = v15_6;
                            v15_4 = v13_6;
                            v0_8 = ((com.yunke.rpa.uni.UiObject) v0_3);
                            if (v0_8 != null) {
                                v7_0 = v12_3;
                                v12_1 = v13_4;
                                v13_1 = v15_4;
                                v15_1 = v6_1;
                                v1_1.a = v15_1;
                                v1_1.b = v13_1;
                                v1_1.c = v12_1;
                                v1_1.e = v7_0;
                                v1_1.f = v4_0;
                                v1_1.i = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v0_8, 0, 0, v1_1, 3, 0) != v3_0) {
                                    Object v0_14 = v12_1;
                                    v12_6 = v13_1;
                                    v1_1.a = v15_1;
                                    v1_1.b = v12_6;
                                    v1_1.c = v0_14;
                                    v1_1.e = v7_0;
                                    v1_1.f = v4_0;
                                    v1_1.i = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                        v6_8 = v0_14;
                                        v0_15 = v4_0;
                                        v4_3 = v7_0;
                                        v7_4 = v15_1;
                                        String v13_12;
                                        int v9_5 = com.yunke.helper.script.Script.a;
                                        String v10_2 = v9_5.n();
                                        String v13_9 = new StringBuilder();
                                        v13_9.append("---addRemarks---");
                                        v13_9.append(v7_4);
                                        v13_9.append("---");
                                        v13_9.append(v12_6);
                                        v13_9.append("---start=");
                                        v13_9.append(v4_3);
                                        com.yunke.util.j.a(v10_2, v13_9.toString());
                                        String v10_4 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        if (!android.text.TextUtils.isEmpty(v12_6)) {
                                            v13_12 = v12_6;
                                        } else {
                                            v13_12 = v17;
                                        }
                                        v10_4.element = v13_12;
                                        if ((v13_12 != null) && (!android.text.TextUtils.isEmpty(((CharSequence) v13_12)))) {
                                            long v14_12;
                                            v13_16 = new kotlin.jvm.internal.Ref$ObjectRef();
                                            if (v4_3 == 0) {
                                                long v14_11 = v10_4.element;
                                                StringBuilder v15_9 = new StringBuilder();
                                                v15_9.append(v14_11);
                                                v15_9.append("_");
                                                v15_9.append(v7_4);
                                                v14_12 = v15_9.toString();
                                            } else {
                                                long v14_13 = v10_4.element;
                                                StringBuilder v15_11 = new StringBuilder();
                                                v15_11.append(v7_4);
                                                v15_11.append("_");
                                                v15_11.append(v14_13);
                                                v14_12 = v15_11.toString();
                                            }
                                            v13_16.element = v14_12;
                                            int v9_6 = v9_5.n();
                                            long v14_14 = v13_16.element;
                                            StringBuilder v15_13 = new StringBuilder();
                                            v15_13.append("---addRemarks---最终备注: ");
                                            v15_13.append(v14_14);
                                            com.yunke.util.j.a(v9_6, v15_13.toString());
                                            if (v0_15 == null) {
                                                Object v0_17 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                                                int v4_6 = v10_4.element;
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_6);
                                                Object v0_19 = v0_17.n0(((String) v4_6)).w0(1);
                                                v1_1.a = v13_16;
                                                v4_4 = 0;
                                                v1_1.b = 0;
                                                v1_1.c = 0;
                                                v1_1.i = 12;
                                                v0_3 = v0_19.l0(1000, v1_1);
                                                if (v0_3 != v3_0) {
                                                    Object v0_20 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                                    if (v0_20 == null) {
                                                        return v16;
                                                    } else {
                                                        String v5_5 = ((String) v13_16.element);
                                                        v1_1.a = v4_4;
                                                        v1_1.i = 13;
                                                        v0_3 = v0_20.N0(v5_5, v1_1);
                                                        if (v0_3 != v3_0) {
                                                            ((Boolean) v0_3).getClass();
                                                            v1_1.a = v4_4;
                                                            v1_1.b = v4_4;
                                                            v1_1.c = v4_4;
                                                            v1_1.d = v4_4;
                                                            v1_1.i = 14;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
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
                                                Object v0_23 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_6);
                                                Object v0_25 = v0_23.o0(com.yunke.helper.script.util.WechatChattingManager.a.z(v12_6)).w0(1);
                                                v1_1.a = v7_4;
                                                v1_1.b = v6_8;
                                                v1_1.c = v13_16;
                                                v1_1.e = v4_3;
                                                v1_1.i = 9;
                                                v0_3 = v0_25.l0(1000, v1_1);
                                                if (v0_3 != v3_0) {
                                                    v5_10 = v13_16;
                                                    Object v0_26 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                                    if (v0_26 == null) {
                                                        v0_27 = 0;
                                                        if (v0_27 != null) {
                                                            v4_4 = 0;
                                                        } else {
                                                            return v16;
                                                        }
                                                    } else {
                                                        int v4_12;
                                                        StringBuilder v8_1 = v0_26.Q0();
                                                        if (v4_3 == 0) {
                                                            int v4_10 = new StringBuilder();
                                                            v4_10.append(v8_1);
                                                            v4_10.append("_");
                                                            v4_10.append(v7_4);
                                                            v4_12 = v4_10.toString();
                                                        } else {
                                                            int v4_14 = new StringBuilder();
                                                            v4_14.append(v7_4);
                                                            v4_14.append("_");
                                                            v4_14.append(v8_1);
                                                            v4_12 = v4_14.toString();
                                                        }
                                                        v5_10.element = v4_12;
                                                        v1_1.a = v7_4;
                                                        v1_1.b = v6_8;
                                                        v1_1.c = v5_10;
                                                        v1_1.d = v8_1;
                                                        v1_1.i = 10;
                                                        if (v0_26.N0(v4_12, v1_1) != v3_0) {
                                                            v4_15 = v8_1;
                                                            v1_1.a = v7_4;
                                                            v1_1.b = v6_8;
                                                            v1_1.c = v5_10;
                                                            v1_1.d = v4_15;
                                                            v1_1.i = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                                Object v0_32 = com.yunke.helper.script.Script.a.n();
                                                                StringBuilder v8_2 = v5_10.element;
                                                                int v9_10 = new StringBuilder();
                                                                v9_10.append("isFromNotification===saveName===");
                                                                v9_10.append(v8_2);
                                                                com.yunke.util.j.a(v0_32, v9_10.toString());
                                                                if (v6_8 != 0) {
                                                                    v6_8.setThirdFriendNameOrigin(v4_15);
                                                                    v6_8.setThirdFriendName(((String) v5_10.element));
                                                                    v6_8.setRemark(v7_4);
                                                                }
                                                                v0_27 = kotlin.Unit.INSTANCE;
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
                                            Object v0_39 = com.yunke.rpa.api.By.a.R0("备注").w0(1);
                                            v1_1.a = v7_4;
                                            v1_1.b = v10_4;
                                            v1_1.c = 0;
                                            v1_1.e = v4_3;
                                            v1_1.i = 6;
                                            v0_3 = v0_39.l0(2000, v1_1);
                                            if (v0_3 != v3_0) {
                                                v15_14 = v7_4;
                                                v7_6 = v10_4;
                                                Object v0_40 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                                if (v0_40 != null) {
                                                    Object v0_41 = v0_40.u0();
                                                    if (v0_41 != null) {
                                                        Object v0_42 = v0_41.I(com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1));
                                                        if (v0_42 != null) {
                                                            StringBuilder v8_6 = ((com.yunke.rpa.uni.UiObject) v0_42.get(0)).Q0();
                                                            v7_6.element = v8_6;
                                                            if (!android.text.TextUtils.isEmpty(((CharSequence) v8_6))) {
                                                                StringBuilder v8_9 = v7_6.element;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v8_9);
                                                                if (kotlin.text.StringsKt.contains$default(((CharSequence) v8_9), v15_14, 0, 2, 0)) {
                                                                    return v17;
                                                                }
                                                            }
                                                            int v4_18;
                                                            StringBuilder v8_12 = com.yunke.helper.script.Script.a;
                                                            int v9_13 = v8_12.n();
                                                            String v10_6 = v7_6.element;
                                                            StringBuilder v12_9 = new StringBuilder();
                                                            v12_9.append("---addRemarks---没有name----");
                                                            v12_9.append(v10_6);
                                                            com.yunke.util.j.a(v9_13, v12_9.toString());
                                                            if (v4_3 == 0) {
                                                                int v4_17 = v7_6.element;
                                                                String v7_8 = new StringBuilder();
                                                                v7_8.append(v4_17);
                                                                v7_8.append("_");
                                                                v7_8.append(v15_14);
                                                                v4_18 = v7_8.toString();
                                                            } else {
                                                                int v4_19 = v7_6.element;
                                                                String v7_10 = new StringBuilder();
                                                                v7_10.append(v15_14);
                                                                v7_10.append("_");
                                                                v7_10.append(v4_19);
                                                                v4_18 = v7_10.toString();
                                                            }
                                                            String v7_11 = v8_12.n();
                                                            StringBuilder v8_14 = new StringBuilder();
                                                            v8_14.append("---addRemarks---最终备注: ");
                                                            v8_14.append(v4_18);
                                                            com.yunke.util.j.a(v7_11, v8_14.toString());
                                                            Object v0_44 = ((com.yunke.rpa.uni.UiObject) v0_42.get(0));
                                                            v1_1.a = 0;
                                                            v1_1.b = 0;
                                                            v1_1.i = 7;
                                                            if (v0_44.N0(v4_18, v1_1) != v3_0) {
                                                                v1_1.i = 8;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                                    return v17;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                return v16;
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
                                Object v0_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置朋友资料").w0(1);
                                v1_1.a = v6_1;
                                v1_1.b = v15_4;
                                v1_1.c = v13_4;
                                v1_1.e = v12_3;
                                v1_1.f = v4_0;
                                v1_1.i = 3;
                                v0_3 = v0_12.l0(2000, v1_1);
                                if (v0_3 != v3_0) {
                                    v7_0 = v12_3;
                                    v12_1 = v13_4;
                                    v13_1 = v15_4;
                                    v15_1 = v6_1;
                                    v0_8 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                    if (v0_8 != null) {
                                    } else {
                                        return "没有进入到设置备注和标签页";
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
                    return "没有备注";
                }
            case 1:
                v4_0 = v1_1.f;
                int v6_2 = v1_1.e;
                StringBuilder v12_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.c);
                v13_6 = ((String) v1_1.b);
                v15_6 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v12_3 = v6_2;
                v6_3 = v12_5;
                break;
            case 2:
                v4_0 = v1_1.f;
                v12_3 = v1_1.e;
                v13_4 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.c);
                v15_4 = ((String) v1_1.b);
                v6_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "没有找到输入框";
                v17 = "";
                break;
            case 3:
                v4_0 = v1_1.f;
                v7_0 = v1_1.e;
                v12_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.c);
                v13_1 = ((String) v1_1.b);
                v15_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "没有找到输入框";
                v17 = "";
                break;
            case 4:
                v4_0 = v1_1.f;
                v7_0 = v1_1.e;
                v12_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.c);
                v13_1 = ((String) v1_1.b);
                v15_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "没有找到输入框";
                v17 = "";
                break;
            case 5:
                int v4_21 = v1_1.f;
                String v7_15 = v1_1.e;
                StringBuilder v15_17 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.c);
                v12_6 = ((String) v1_1.b);
                String v13_19 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_15 = v4_21;
                v4_3 = v7_15;
                v16 = "没有找到输入框";
                v17 = "";
                v7_4 = v13_19;
                v6_8 = v15_17;
                break;
            case 6:
                v4_3 = v1_1.e;
                v7_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.b);
                v15_14 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "没有找到输入框";
                v17 = "";
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v17 = "";
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v17 = "";
                return v17;
            case 9:
                v4_3 = v1_1.e;
                v5_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v6_8 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.b);
                v7_4 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "没有找到输入框";
                v17 = "";
                break;
            case 10:
                v4_15 = ((String) v1_1.d);
                v5_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v6_8 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.b);
                v7_4 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "没有找到输入框";
                v17 = "";
                break;
            case 11:
                v4_15 = ((String) v1_1.d);
                v5_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v6_8 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.b);
                v7_4 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "没有找到输入框";
                v17 = "";
                break;
            case 12:
                int v4_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_16 = v4_8;
                v16 = "没有找到输入框";
                v17 = "";
                v4_4 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v17 = "";
                v4_4 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v17 = "";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v17;
    }

    public final Object g0(kotlin.coroutines.Continuation p3)
    {
        return this.k0(0, 1, p3);
    }

    public final boolean h0()
    {
        return com.yunke.helper.script.util.WechatScriptUtil.j0(this, 0, 0, 2, 0);
    }

    public final boolean i0(int p9, boolean p10)
    {
        com.yunke.util.j.c("AutoTaskQueueService", "--navigateToMainUi---");
        if (!this.d0()) {
            com.yunke.util.j.c("AutoTaskQueueService", "----正在返回微信首页-----");
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回微信首页，请勿操作");
            int v3_1 = 0;
            while (v3_1 <= 15) {
                com.yunke.rpa.api.By v4_2;
                com.yunke.rpa.api.By v4_1 = com.yunke.helper.script.Script.a;
                if (!p10) {
                    v4_2 = v4_1.v();
                } else {
                    if (v4_1.h()) {
                        v4_2 = 0;
                    } else {
                        v4_2 = 1;
                    }
                }
                if (v4_2 == null) {
                    break;
                }
                com.yunke.util.j.c("AutoTaskQueueService", "----正在返回微信首页-----111");
                com.yunke.rpa.api.By v4_5 = com.yunke.helper.script.Script.a;
                if (!v4_5.h()) {
                    com.yunke.util.j.c("AutoTaskQueueService", "----正在返回微信首页-----222");
                    if (!this.d0()) {
                        if ((v3_1 == 8) || (v3_1 == 13)) {
                            com.yunke.util.j.c(v4_5.n(), "---Retry opening WeChat---");
                            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                            if (p9 != null) {
                                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("微信", p9);
                            }
                            com.yunke.rpa.api.By v4_9 = com.yunke.rpa.api.By.a;
                            v4_9.P0(2000);
                            if (this.k()) {
                                v4_9.P0(2000);
                            }
                        } else {
                            com.yunke.util.j.c("AutoTaskQueueService", "---开始返回首页---333");
                            com.yunke.helper.script.WechatPublishVideoAccount.a.a();
                            com.yunke.rpa.api.By.a.P0(2000);
                        }
                        v3_1++;
                    } else {
                        com.yunke.util.j.c("AutoTaskQueueService", "----当前已经到达首页-----222");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "----当前已经到达首页-----111");
            return 1;
        }
    }

    public final Object j(String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.Script v0_2;
        if (!(p8 instanceof com.yunke.helper.script.util.WechatScriptUtil$e)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$e(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$e) p8);
            String v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$e) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$e) p8).d = (v1_2 - -2147483648);
            }
        }
        String v8_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (!android.text.TextUtils.isEmpty(p7)) {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat---启动成功，去校验微信号是否一致");
                v0_2.a = p7;
                v0_2.d = 1;
                v8_1 = this.N(v0_2);
                if (v8_1 != v1_1) {
                    String v8_6 = ((String) v8_1);
                    com.yunke.helper.script.Script v0_3 = com.yunke.helper.script.Script.a;
                    String v1_3 = v0_3.n();
                    String v2_3 = new StringBuilder();
                    v2_3.append("---WechatAggregateChat---当前执行微信号");
                    v2_3.append(p7);
                    v2_3.append("--获取到的微信号");
                    v2_3.append(v8_6);
                    com.yunke.util.j.c(v1_3, v2_3.toString());
                    try {
                        if (!android.text.TextUtils.equals(kotlin.text.StringsKt.trim(p7).toString(), kotlin.text.StringsKt.trim(v8_6).toString())) {
                            com.yunke.util.j.c(v0_3.n(), "---WechatAggregateChat---当前微信号不一致，放弃本次");
                        } else {
                            com.yunke.util.j.c(v0_3.n(), "---WechatAggregateChat---当前微信号一致，校验成功");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } catch (Exception) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final boolean k()
    {
        com.yunke.util.j.a("WechatScriptUtil", "chooseWechat 开始选择微信");
        int v0_3 = com.yunke.rpa.api.By.a;
        String v2_0 = com.yunke.rpa.uni.BySelector.Q(v0_3.q("android.widget.ImageView").v("微信"), 0, 1, 0);
        if (v2_0 == null) {
            com.yunke.util.j.a("WechatScriptUtil", "chooseWechat 尝试其他方式选择微信");
            int v0_2 = this.m();
            if (v0_2 != 0) {
                com.yunke.util.j.a("WechatScriptUtil", "chooseWechat 通过其他方式选择成功");
            }
            return v0_2;
        } else {
            com.yunke.rpa.uni.UiObject v4_3 = v0_3.q("android.widget.TextView").o0("选择要使用的应用").P(1000);
            int v0_6 = v0_3.q("android.widget.TextView").o0("使用主应用打开").P(1000);
            if ((v4_3 == null) && (v0_6 == 0)) {
                com.yunke.util.j.a("WechatScriptUtil", "chooseWechat 未找到选择应用弹窗");
                com.yunke.util.j.a("WechatScriptUtil", "chooseWechat 无需选择微信");
                return 0;
            } else {
                com.yunke.util.j.a("WechatScriptUtil", "chooseWechat 找到选择应用弹窗，点击微信");
                v2_0.q0();
                return 1;
            }
        }
    }

    public final Object k0(int p21, boolean p22, kotlin.coroutines.Continuation p23)
    {
        com.yunke.helper.script.util.WechatScriptUtil v2_1;
        if (!(p23 instanceof com.yunke.helper.script.util.WechatScriptUtil$f0)) {
            v2_1 = new com.yunke.helper.script.util.WechatScriptUtil$f0(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatScriptUtil$f0) p23);
            Object v3_2 = ((com.yunke.helper.script.util.WechatScriptUtil$f0) p23).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$f0) p23).f = (v3_2 - -2147483648);
            }
        }
        int v4_1;
        Object v13_0;
        Object v14_5;
        Object v1_31;
        int v4_4;
        Object v13_3;
        Object v1_2 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                com.yunke.util.j.c("AutoTaskQueueService", "--navigateToMainUi---");
                v2_1.a = this;
                v1_31 = p21;
                v2_1.b = p21;
                v2_1.f = 1;
                v4_4 = this.e0(v2_1);
                if (v4_4 != v3_1) {
                    v13_3 = this;
                    if (!((Boolean) v4_4).booleanValue()) {
                        com.yunke.util.j.c("AutoTaskQueueService", "----正在返回微信首页-----");
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回微信首页，请勿操作");
                        v4_1 = 0;
                        if (v4_1 > 15) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            com.yunke.util.j.c("AutoTaskQueueService", "----正在返回微信首页-----111");
                            com.yunke.util.j.c("AutoTaskQueueService", "----正在返回微信首页-----222");
                            v2_1.a = v13_3;
                            v2_1.b = v1_31;
                            v2_1.c = v4_1;
                            v2_1.f = 2;
                            Object v14_4 = v13_3.e0(v2_1);
                            if (v14_4 != v3_1) {
                                v13_0 = v1_31;
                                v1_2 = v14_4;
                                v14_5 = v13_3;
                                if (!((Boolean) v1_2).booleanValue()) {
                                    if ((v4_1 == 8) || (v4_1 == 13)) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---Retry opening WeChat---");
                                        com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                                        v2_1.a = v14_5;
                                        v2_1.b = v13_0;
                                        v2_1.c = v4_1;
                                        v2_1.f = 3;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("微信", v13_0, v2_1) != v3_1) {
                                            v2_1.a = v14_5;
                                            v2_1.b = v13_0;
                                            v2_1.c = v4_1;
                                            v2_1.f = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                v2_1.a = v14_5;
                                                v2_1.b = v13_0;
                                                v2_1.c = v4_1;
                                                v2_1.f = 5;
                                                v1_2 = v14_5.l(v2_1);
                                                if (v1_2 != v3_1) {
                                                    if (!((Boolean) v1_2).booleanValue()) {
                                                    } else {
                                                        v2_1.a = v14_5;
                                                        v2_1.b = v13_0;
                                                        v2_1.c = v4_1;
                                                        v2_1.f = 6;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                        } else {
                                                            return v3_1;
                                                        }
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
                                    } else {
                                        com.yunke.util.j.c("AutoTaskQueueService", "---开始返回首页---333");
                                        Object v1_20 = com.yunke.rpa.api.By.a.V0("支付密码错误");
                                        v2_1.a = v14_5;
                                        v2_1.b = v13_0;
                                        v2_1.c = v4_1;
                                        v2_1.f = 7;
                                        v1_2 = v1_20.l0(100, v2_1);
                                        if (v1_2 != v3_1) {
                                            if (((com.yunke.rpa.uni.UiObject) v1_2) == null) {
                                                v2_1.a = v14_5;
                                                v2_1.b = v13_0;
                                                v2_1.c = v4_1;
                                                v2_1.f = 10;
                                                if (com.yunke.helper.script.WechatPublishVideoAccount.a.b(v2_1) != v3_1) {
                                                    v2_1.a = v14_5;
                                                    v2_1.b = v13_0;
                                                    v2_1.c = v4_1;
                                                    v2_1.f = 11;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                    } else {
                                                        return v3_1;
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                com.yunke.util.j.c("AutoTaskQueueService", "---开始返回首页---重试");
                                                Object v1_24 = com.yunke.rpa.api.By.a.R0("重试");
                                                v2_1.a = v14_5;
                                                v2_1.b = v13_0;
                                                v2_1.c = v4_1;
                                                v2_1.f = 8;
                                                v1_2 = v1_24.l0(100, v2_1);
                                                if (v1_2 != v3_1) {
                                                    com.yunke.helper.script.util.WechatScriptUtil v16_0;
                                                    Object v1_25 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                    if (v1_25 == null) {
                                                        v16_0 = v2_1;
                                                        Object v1 = v14_5;
                                                    } else {
                                                        v2_1.a = v14_5;
                                                        v2_1.b = v13_0;
                                                        v2_1.c = v4_1;
                                                        v2_1.f = 9;
                                                        v16_0 = v2_1;
                                                        if (com.yunke.rpa.uni.UiObject.B(v1_25, 0, 0, v16_0, 3, 0) != v3_1) {
                                                        }
                                                    }
                                                    v2_1 = v16_0;
                                                } else {
                                                    return v3_1;
                                                }
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.c("AutoTaskQueueService", "----当前已经到达首页-----222");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            } else {
                                return v3_1;
                            }
                        }
                    } else {
                        com.yunke.util.j.c("AutoTaskQueueService", "----当前已经到达首页-----111");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return v3_1;
                }
            case 1:
                int v4_3 = v2_1.b;
                v13_3 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_4 = v1_2;
                v1_31 = v4_3;
                break;
            case 2:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 5:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
            case 11:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 10:
                v4_1 = v2_1.c;
                v13_0 = v2_1.b;
                v14_5 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v1_31 = v13_0;
        v13_3 = v14_5;
        v4_1++;
    }

    public final Object l(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.util.WechatScriptUtil$f)) {
            v2_1 = new com.yunke.helper.script.util.WechatScriptUtil$f(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatScriptUtil$f) p18);
            com.yunke.rpa.uni.UiObject v3_12 = ((com.yunke.helper.script.util.WechatScriptUtil$f) p18).e;
            if ((v3_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$f) p18).e = (v3_12 - -2147483648);
            }
        }
        Object v1_1;
        int v7_1;
        com.yunke.rpa.uni.UiObject v3_1;
        int v4_0;
        com.yunke.rpa.uni.UiObject v3_8;
        com.yunke.rpa.uni.UiObject v3_11;
        String v16_1;
        int v4_5;
        int v4_10;
        com.yunke.helper.script.util.WechatScriptUtil$f v6 = v2_1;
        Object v1_8 = v6.c;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v3_4 = v6.e;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_8);
            com.yunke.rpa.uni.UiObject v3_7 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("微信");
            v6.a = this;
            v6.e = 1;
            v1_1 = 0;
            v16_1 = 1;
            v3_8 = com.yunke.rpa.uni.BySelector.m0(v3_7, 0, v6, 1, 0);
            if (v3_8 != v2_3) {
                v4_5 = this;
                v3_11 = ((com.yunke.rpa.uni.UiObject) v3_8);
                if (v3_11 == null) {
                    v6.a = v1_1;
                    v6.e = 5;
                    if (v4_5.n(v6) == v2_3) {
                        return v2_3;
                    }
                } else {
                    int v4_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("选择要使用的应用");
                    v6.a = v3_11;
                    v6.e = 2;
                    v4_10 = v4_9.l0(1000, v6);
                    if (v4_10 != v2_3) {
                        v7_1 = v3_11;
                        v3_1 = ((com.yunke.rpa.uni.UiObject) v4_10);
                        int v4_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("使用主应用打开");
                        v6.a = v7_1;
                        v6.b = v3_1;
                        v6.e = 3;
                        v4_0 = v4_13.l0(1000, v6);
                        if (v4_0 != v2_3) {
                            if ((v3_1 != null) || (((com.yunke.rpa.uni.UiObject) v4_0) != null)) {
                                v6.a = v1_1;
                                v6.b = v1_1;
                                v6.e = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v7_1, 0, 0, v6, 3, 0) != v2_3) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v3_4 == 1) {
                com.yunke.rpa.uni.UiObject v3_10 = ((com.yunke.helper.script.util.WechatScriptUtil) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v3_8 = v1_8;
                v1_1 = 0;
                v4_5 = v3_10;
                v16_1 = 1;
            } else {
                if (v3_4 == 2) {
                    v3_11 = ((com.yunke.rpa.uni.UiObject) v6.a);
                    kotlin.ResultKt.throwOnFailure(v1_8);
                    v4_10 = v1_8;
                    v1_1 = 0;
                    v16_1 = 1;
                } else {
                    if (v3_4 == 3) {
                        v3_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                        v7_1 = ((com.yunke.rpa.uni.UiObject) v6.a);
                        kotlin.ResultKt.throwOnFailure(v1_8);
                        v4_0 = v1_8;
                        v1_1 = 0;
                        v16_1 = 1;
                    } else {
                        if (v3_4 == 4) {
                            kotlin.ResultKt.throwOnFailure(v1_8);
                            v16_1 = 1;
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
                        } else {
                            if (v3_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v1_8);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object m0(com.yunke.common.net.request.TaskCompleteBody p2, kotlin.coroutines.Continuation p3)
    {
        if (p2 != null) {
            if (p2.getDoStatus() == 3) {
                com.yunke.helper.task.TaskId.clearNewTask(p2.getTaskKey());
            }
            p2.setUserId(com.yunke.common.i.d().getUserId());
            com.yunke.common.net.d.with().O0(p2).execute();
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "上传数据---");
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object n0(kotlin.coroutines.Continuation p14)
    {
        String v0_2;
        if (!(p14 instanceof com.yunke.helper.script.util.WechatScriptUtil$g0)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$g0(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$g0) p14);
            Object v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$g0) p14).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$g0) p14).d = (v1_2 - -2147483648);
            }
        }
        Object v14_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                Object v14_18 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成").w0(1).r(1);
                v0_2.a = 0;
                v0_2.d = 3;
                v14_1 = v14_18.l0(1000, v0_2);
                if (v14_1 == v1_1) {
                    return v1_1;
                }
            } else {
                Object v14_7 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成").w0(1);
                v0_2.a = this;
                v0_2.d = 1;
                v14_1 = v14_7.l0(1000, v0_2);
                if (v14_1 != v1_1) {
                    Object v14_9;
                    if (((com.yunke.rpa.uni.UiObject) v14_1) == null) {
                        v14_9 = 0;
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "显示了");
                        v14_9 = kotlin.Unit.INSTANCE;
                    }
                    if (v14_9 != null) {
                    } else {
                        com.yunke.rpa.api.By.a.f();
                        v0_2.a = 0;
                        v0_2.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    }
                }
            }
        }
        Object v14_21 = ((com.yunke.rpa.uni.UiObject) v14_1);
        if (v14_21 == null) {
            return "没有找到";
        } else {
            v14_21.s();
            return "";
        }
    }

    public final Object o(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.util.WechatScriptUtil$h)) {
            v0_3 = new com.yunke.helper.script.util.WechatScriptUtil$h(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.util.WechatScriptUtil$h) p9);
            com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.helper.script.util.WechatScriptUtil$h) p9).c;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$h) p9).c = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$h v4 = v0_3;
        Object v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_3 = com.yunke.helper.accessibility.n.T("个人");
            com.yunke.rpa.uni.UiObject v1_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_ITEM);
            if (v1_3 == null) {
                if (v9_3 == null) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    com.yunke.util.j.c("wxz", "----DDDDDDDD----");
                    com.yunke.rpa.uni.UiObject v1_6 = com.yunke.rpa.api.By.a.y(v9_3);
                    if (v1_6 != null) {
                        v4.c = 1;
                        if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 3, 0) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            } else {
                com.yunke.util.j.c("wxz", "----特殊数据啊啊啊----");
                Object v9_9 = com.yunke.rpa.api.By.a.y(v1_3);
                if (v9_9 != null) {
                    v9_9.q0();
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v9_1);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final void o0(android.view.accessibility.AccessibilityNodeInfo p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.script.util.WechatScriptUtil$h0(this.E(p7), 0), 3, 0);
        return;
    }

    public final Object p(kotlin.coroutines.Continuation p5)
    {
        float v0_2;
        if (!(p5 instanceof com.yunke.helper.script.util.WechatScriptUtil$i)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$i(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$i) p5);
            int v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$i) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$i) p5).c = (v1_2 - -2147483648);
            }
        }
        String v5_1 = v0_2.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----md---ffff---1111");
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        String v5_8 = com.yunke.helper.accessibility.n.T("从通讯录选择");
        com.yunke.util.j.a("选择页面111111", "5555");
        if (v5_8 == null) {
            com.yunke.util.j.a("选择页面111111", "6666");
            v5_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_CHOOSE_ADDRESS_BOOK_TEXT);
        }
        if (v5_8 == null) {
            return "从通讯录选择查找失败";
        } else {
            com.yunke.util.j.a("选择页面111111", "7777");
            String v5_12 = com.yunke.helper.accessibility.n.j0(v5_8);
            com.yunke.helper.accessibility.n.S0(((float) v5_12.centerX()), ((float) (v5_12.bottom - (v5_12.height() / 3))));
            return 0;
        }
    }

    public final Object p0(String p25, boolean p26, String p27, String p28, boolean p29, kotlin.coroutines.Continuation p30)
    {
        StringBuilder v6_1;
        com.yunke.rpa.uni.UiObject v1_0 = p25;
        int v2_0 = p26;
        StringBuilder v3_8 = p27;
        android.view.accessibility.AccessibilityNodeInfo v4_1 = p28;
        if (!(p30 instanceof com.yunke.helper.script.util.WechatScriptUtil$i0)) {
            v6_1 = new com.yunke.helper.script.util.WechatScriptUtil$i0(this, p30);
        } else {
            v6_1 = ((com.yunke.helper.script.util.WechatScriptUtil$i0) p30);
            boolean v7_0 = ((com.yunke.helper.script.util.WechatScriptUtil$i0) p30).p;
            if ((v7_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$i0) p30).p = (v7_0 - -2147483648);
            }
        }
        android.view.accessibility.AccessibilityNodeInfo v15_6;
        StringBuilder v0_6;
        int v25_3;
        StringBuilder v5_7;
        com.yunke.rpa.uni.UiObject v1_12;
        android.view.accessibility.AccessibilityNodeInfo v4_13;
        int v13_2;
        StringBuilder v3_9;
        StringBuilder v6_2;
        int v2_1;
        android.view.accessibility.AccessibilityNodeInfo v15_9;
        StringBuilder v3_0;
        int v2_3;
        int v14_1;
        int v13_7;
        int v14_3;
        com.yunke.rpa.uni.UiObject v12_0;
        com.yunke.helper.script.Script v9_1;
        com.yunke.rpa.uni.UiObject v19;
        com.yunke.rpa.uni.UiObject v12_1;
        Object v10_12;
        com.yunke.rpa.uni.UiObject v1_1;
        com.yunke.helper.script.Script v9_3;
        com.yunke.rpa.uni.UiObject v1_2;
        CharSequence v21_0;
        com.yunke.rpa.api.By v20_0;
        boolean v7_19;
        com.yunke.helper.script.Script v9_5;
        boolean v7_2;
        CharSequence v21_1;
        StringBuilder v3_2;
        com.yunke.rpa.uni.BySelector v11_0;
        StringBuilder v18_0;
        boolean v7_4;
        com.yunke.rpa.uni.UiObject v1_25;
        StringBuilder v5_2;
        Object v10_0;
        boolean v7_5;
        com.yunke.rpa.uni.UiObject v1_26;
        StringBuilder v0_3;
        StringBuilder v5_3;
        Object v10_1;
        android.view.accessibility.AccessibilityNodeInfo v15_4;
        int v8_18;
        int v8_1;
        StringBuilder v0_5;
        StringBuilder v5_0 = v6_1.n;
        boolean v7_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_7 = v6_1.p;
        com.yunke.helper.script.Script v9_2 = "--";
        Object v10_2 = "------click---parent";
        com.yunke.rpa.uni.BySelector v11_1 = "------click---child.isClickable";
        com.yunke.rpa.uni.UiObject v12_2 = "searchNikeName--当前是网络数据--直接返回";
        if (v8_7 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_0);
            StringBuilder v5_8 = com.yunke.helper.script.Script.a.n();
            int v8_15 = new StringBuilder();
            v8_15.append("searchNikeName--开始搜索--name:");
            v8_15.append(p25);
            v8_15.append(", isFromNotification:");
            v8_15.append(p26);
            v8_15.append(", baseName:");
            v8_15.append(p27);
            v8_15.append(", workName:");
            v8_15.append(p28);
            com.yunke.util.j.c(v5_8, v8_15.toString());
            StringBuilder v5_11 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
            v6_1.a = this;
            v6_1.b = p25;
            v6_1.c = p27;
            v6_1.d = p28;
            v6_1.j = p26;
            v8_18 = p29;
            v6_1.k = p29;
            v6_1.p = 1;
            v5_0 = v5_11.l0(2000, v6_1);
            if (v5_0 != v7_3) {
                v14_1 = this;
                StringBuilder v5_22 = ((com.yunke.rpa.uni.UiObject) v5_0);
                if (v5_22 == null) {
                    v0_3 = v7_3;
                    v1_26 = v8_18;
                    v7_5 = v1_0;
                    if (android.text.TextUtils.isEmpty(v4_1)) {
                        android.view.accessibility.AccessibilityNodeInfo v4_8 = com.yunke.helper.script.Script.a;
                        com.yunke.util.j.c(v4_8.n(), "searchNikeName--第二种查找方式---");
                        v5_7 = new kotlin.jvm.internal.Ref$ObjectRef();
                        int v8_10 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                        v5_7.element = v8_10;
                        int v8_11 = ((java.util.Collection) v8_10);
                        if ((v8_11 == 0) || (v8_11.isEmpty())) {
                            com.yunke.util.j.c(v4_8.n(), "searchNikeName--第二种查找方式--等待加载");
                            v6_1.a = v14_1;
                            v6_1.b = v7_5;
                            v6_1.c = v3_8;
                            v6_1.d = v5_7;
                            v6_1.e = 0;
                            v6_1.f = 0;
                            v6_1.g = 0;
                            v6_1.h = 0;
                            v6_1.i = 0;
                            v6_1.j = v2_0;
                            v6_1.k = v1_26;
                            v6_1.p = 5;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6_1) != v0_3) {
                                v4_13 = v3_8;
                                v3_9 = v5_7;
                                v5_7 = v3_9;
                                v3_8 = v4_13;
                            } else {
                                return v0_3;
                            }
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "searchNikeName--有企业名称，不使用第二种方式---");
                        return 0;
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "searchNikeName--ListView方式搜索---");
                    int v13_1 = com.yunke.rpa.api.By.a.R0("搜索网络结果").w0(1);
                    v6_1.a = v14_1;
                    v6_1.b = v1_0;
                    v6_1.c = v3_8;
                    v6_1.d = v4_1;
                    v6_1.e = v5_22;
                    v6_1.j = v2_0;
                    v6_1.k = v8_18;
                    v6_1.p = 2;
                    android.view.accessibility.AccessibilityNodeInfo v15_2 = v1_0;
                    StringBuilder v0_2 = v13_1.l0(1000, v6_1);
                    if (v0_2 != v7_3) {
                        v1_1 = v8_18;
                        v13_2 = v15_2;
                        v8_1 = v3_8;
                        v3_0 = v5_22;
                        v5_0 = v0_2;
                        v1_2 = v3_0.p();
                        v0_5 = v1_1;
                        v15_4 = ((com.yunke.rpa.uni.UiObject) v5_0);
                        v5_2 = v2_0;
                        v2_1 = 0;
                        while (v2_1 < v1_2) {
                            StringBuilder v18_4;
                            v18_0 = v9_2;
                            v9_1 = v3_0.o(v2_1);
                            v19 = v10_2;
                            if (v9_1 == null) {
                                v20_0 = v11_1;
                                v21_1 = v12_2;
                                v12_1 = v18_0;
                                v18_4 = v0_5;
                                v0_3 = v7_3;
                                v7_4 = v6_1;
                            } else {
                                com.yunke.rpa.uni.BySelector v11_3;
                                if (v5_2 == null) {
                                    int v25_4;
                                    StringBuilder v22_0;
                                    com.yunke.rpa.uni.UiObject v12_3 = v7_3;
                                    v20_0 = v11_1;
                                    com.yunke.rpa.uni.BySelector v11_2 = com.yunke.rpa.api.By.a;
                                    v21_1 = v12_2;
                                    boolean v7_9 = v9_1.N(v11_2.q("android.widget.TextView").n0(v13_2));
                                    if (v7_9) {
                                        v25_4 = v1_2;
                                        v22_0 = v12_3;
                                    } else {
                                        boolean v7_10 = v11_2.q("android.widget.TextView");
                                        v22_0 = v12_3;
                                        com.yunke.rpa.uni.UiObject v12_5 = new StringBuilder();
                                        v12_5.append(v13_2);
                                        v25_4 = v1_2;
                                        v12_5.append(" ");
                                        v7_9 = v9_1.N(v7_10.n0(v12_5.toString()));
                                    }
                                    if ((v7_9) || (v0_5 == null)) {
                                        com.yunke.rpa.uni.UiObject v1_31 = v7_9;
                                    } else {
                                        v1_31 = v9_1.N(v11_2.q("android.widget.TextView").r0(v13_2));
                                    }
                                    if (v1_31 == null) {
                                        v11_3 = v25_4;
                                        v12_1 = v18_0;
                                        v18_4 = v0_5;
                                        v0_3 = v22_0;
                                    } else {
                                        boolean v7_14;
                                        boolean v7_11 = v1_31.getText();
                                        if (!v7_11) {
                                            v7_14 = "";
                                        } else {
                                            boolean v7_12 = v7_11.toString();
                                            if (!v7_12) {
                                            } else {
                                                v7_14 = kotlin.text.StringsKt.trim(v7_12).toString();
                                                if (!v7_14) {
                                                }
                                            }
                                        }
                                        Object v10_7 = com.yunke.helper.script.Script.a.n();
                                        com.yunke.rpa.uni.BySelector v11_5 = new StringBuilder();
                                        v11_5.append("searchNikeName--精确匹配成功--");
                                        v11_5.append(v2_1);
                                        v12_1 = v18_0;
                                        v11_5.append(v12_1);
                                        v11_5.append(v7_14);
                                        com.yunke.util.j.c(v10_7, v11_5.toString());
                                        if (android.text.TextUtils.isEmpty(v7_14)) {
                                            v11_0 = v25_4;
                                            v0_3 = v22_0;
                                            v7_4 = v6_1;
                                            v6_2 = v5_2;
                                            v5_3 = v0_5;
                                            v1_2 = v11_0;
                                            v2_1++;
                                            v7_3 = v0_3;
                                            v0_5 = v5_3;
                                            v5_2 = v6_2;
                                            v6_1 = v7_4;
                                            v9_2 = v12_1;
                                            v10_2 = v19;
                                            v11_1 = v20_0;
                                            v12_2 = v21_1;
                                        } else {
                                            v6_1.a = v14_1;
                                            v6_1.b = v13_2;
                                            v6_1.c = v8_1;
                                            v6_1.d = v4_1;
                                            v6_1.e = v3_0;
                                            v6_1.f = v15_4;
                                            v6_1.g = v9_1;
                                            v6_1.h = v1_31;
                                            v6_1.i = v7_14;
                                            v6_1.j = v5_2;
                                            v6_1.k = v0_5;
                                            v6_1.l = v2_1;
                                            v11_0 = v25_4;
                                            v6_1.m = v11_0;
                                            StringBuilder v18_6 = v0_5;
                                            v6_1.p = 4;
                                            v10_1 = com.yunke.helper.script.util.WechatScriptUtil.a.u0(v9_1, v4_1, v6_1);
                                            v0_3 = v22_0;
                                            if (v10_1 != v0_3) {
                                                v25_3 = v2_1;
                                                v2_3 = v15_4;
                                                v15_9 = v1_31;
                                                v1_25 = v13_2;
                                                v13_7 = v9_1;
                                                v9_3 = v7_14;
                                                v7_4 = v6_1;
                                                v6_2 = v5_2;
                                                v5_3 = v18_6;
                                                Object v10_4 = ((Boolean) v10_1).booleanValue();
                                                kotlin.jvm.internal.Ref$ObjectRef v26_3 = v3_0;
                                                StringBuilder v3_4 = com.yunke.helper.script.util.WechatScriptUtil.a;
                                                String v27_3 = v4_1;
                                                if ((!v3_4.V(kotlin.text.StringsKt.trim(v9_3).toString(), v1_25, v5_3)) || (v10_4 == null)) {
                                                    int v13_8 = v19;
                                                    android.view.accessibility.AccessibilityNodeInfo v4_6 = v20_0;
                                                    StringBuilder v3_5 = v21_1;
                                                    android.view.accessibility.AccessibilityNodeInfo v15_11 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v18_2 = v2_3;
                                                    int v2_5 = new StringBuilder();
                                                    v21_1 = v3_5;
                                                    v2_5.append("searchNikeName--精确匹配失败--");
                                                    v2_5.append(v1_25);
                                                    v2_5.append(v12_1);
                                                    v2_5.append(v9_3);
                                                    v2_5.append("---");
                                                    v2_5.append(v10_4);
                                                    com.yunke.util.j.c(v15_11, v2_5.toString());
                                                    v2_1 = v25_3;
                                                    v3_0 = v26_3;
                                                    v20_0 = v4_6;
                                                    v19 = v13_8;
                                                    v15_4 = v18_2;
                                                    v4_1 = v27_3;
                                                    v13_2 = v1_25;
                                                } else {
                                                    StringBuilder v0_15 = com.yunke.helper.script.Script.a;
                                                    com.yunke.util.j.c(v0_15.n(), "searchNikeName--ListView方式精确匹配---");
                                                    if (!v3_4.U(v2_3, v15_9)) {
                                                        if (!v13_7.isClickable()) {
                                                            com.yunke.util.j.c(v0_15.n(), v19);
                                                            return v15_9.u0();
                                                        } else {
                                                            com.yunke.util.j.c(v0_15.n(), v20_0);
                                                            return v13_7;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.c(v0_15.n(), v21_1);
                                                        return 0;
                                                    }
                                                }
                                                com.yunke.rpa.uni.UiObject v1_55;
                                                StringBuilder v0_21 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                                                v5_7.element = v0_21;
                                                StringBuilder v0_22 = ((java.util.List) v0_21);
                                                if (v0_22 == null) {
                                                    v1_55 = 0;
                                                } else {
                                                    android.view.accessibility.AccessibilityNodeInfo v4_18 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v5_14 = ((java.util.List) v5_7.element).size();
                                                    StringBuilder v6_6 = new StringBuilder();
                                                    v6_6.append("searchNikeName--第二种查找方式--找到");
                                                    v6_6.append(v5_14);
                                                    v6_6.append("个候选项");
                                                    com.yunke.util.j.c(v4_18, v6_6.toString());
                                                    StringBuilder v0_23 = v0_22.iterator();
                                                    while (v0_23.hasNext()) {
                                                        android.view.accessibility.AccessibilityNodeInfo v4_21 = ((android.view.accessibility.AccessibilityNodeInfo) v0_23.next());
                                                        StringBuilder v5_17 = com.yunke.helper.accessibility.n.g0(v4_21);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_17, "getNodeInfoText(node)");
                                                        StringBuilder v5_19 = kotlin.text.StringsKt.trim(v5_17).toString();
                                                        StringBuilder v6_8 = com.yunke.helper.script.Script.a;
                                                        int v8_20 = v6_8.n();
                                                        com.yunke.helper.script.Script v9_8 = new StringBuilder();
                                                        v9_8.append("searchNikeName--检查候选项: ");
                                                        v9_8.append(v5_19);
                                                        com.yunke.util.j.c(v8_20, v9_8.toString());
                                                        if ((v2_0 == 0) || (v3_8.length() <= 0)) {
                                                            if ((com.yunke.helper.script.util.WechatScriptUtil.a.V(v5_19, v7_5, v1_26)) || ((v2_0 != 0) && (kotlin.text.StringsKt.contains$default(v5_19, v7_5, 0, 2, 0)))) {
                                                                com.yunke.util.j.c(v6_8.n(), "searchNikeName--第二种方式普通匹配成功");
                                                                return new com.yunke.rpa.uni.UiObject(v4_21.getParent(), 0, 2, 0);
                                                            }
                                                        } else {
                                                            if (com.yunke.helper.script.util.WechatScriptUtil.a.E0(v5_19, v7_5, v3_8)) {
                                                                com.yunke.util.j.c(v6_8.n(), "searchNikeName--第二种方式通知匹配成功");
                                                                return new com.yunke.rpa.uni.UiObject(v4_21.getParent(), 0, 2, 0);
                                                            }
                                                        }
                                                    }
                                                    v1_55 = kotlin.Unit.INSTANCE;
                                                }
                                                if (v1_55 == null) {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "searchNikeName--第二种方式没有找到候选项");
                                                }
                                                return 0;
                                            }
                                        }
                                    }
                                } else {
                                    v20_0 = v11_1;
                                    v10_0 = v9_1.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").o0(v13_2));
                                    if (v10_0 == null) {
                                        v18_4 = v0_5;
                                        v0_3 = v7_3;
                                        v12_1 = v18_0;
                                        v11_3 = v1_2;
                                        v21_1 = v12_2;
                                    } else {
                                        com.yunke.rpa.uni.BySelector v11_10 = com.yunke.helper.script.Script.a.n();
                                        v21_0 = v12_2;
                                        com.yunke.rpa.uni.UiObject v12_8 = v10_0.getText();
                                        StringBuilder v22_1 = v7_3;
                                        boolean v7_17 = new StringBuilder();
                                        int v25_5 = v1_2;
                                        v7_17.append("searchNikeName--找到候选项--");
                                        v7_17.append(v12_8);
                                        com.yunke.util.j.c(v11_10, v7_17.toString());
                                        if (!android.text.TextUtils.isEmpty(v10_0.getText())) {
                                            com.yunke.rpa.uni.UiObject v1_38 = v10_0.getText();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_38);
                                            boolean v7_18 = com.yunke.helper.script.util.WechatScriptUtil.a;
                                            if (v7_18.E0(kotlin.text.StringsKt.trim(v1_38.toString()).toString(), v13_2, v8_1)) {
                                                v6_1.a = v14_1;
                                                v6_1.b = v13_2;
                                                v6_1.c = v8_1;
                                                v6_1.d = v4_1;
                                                v6_1.e = v3_0;
                                                v6_1.f = v15_4;
                                                v6_1.g = v9_1;
                                                v6_1.h = v10_0;
                                                v6_1.i = 0;
                                                v6_1.j = v5_2;
                                                v6_1.k = v0_5;
                                                v6_1.l = v2_1;
                                                com.yunke.rpa.uni.UiObject v1_44 = v25_5;
                                                v6_1.m = v1_44;
                                                v6_1.p = 3;
                                                v7_2 = v7_18.u0(v3_0, v4_1, v6_1);
                                                v12_0 = v22_1;
                                                if (v7_2 != v12_0) {
                                                    v3_2 = v0_5;
                                                    v0_6 = v1_44;
                                                    v1_12 = v14_1;
                                                    v14_3 = v15_4;
                                                    v15_6 = v3_0;
                                                    if (!((Boolean) v7_2).booleanValue()) {
                                                        v9_5 = v19;
                                                        v10_12 = v20_0;
                                                        v7_19 = v21_0;
                                                        v1_2 = v0_6;
                                                        v0_5 = v3_2;
                                                        v3_0 = v15_6;
                                                        v15_4 = v14_3;
                                                        v14_1 = v1_12;
                                                        v21_1 = v7_19;
                                                        v19 = v9_5;
                                                        v20_0 = v10_12;
                                                        v7_4 = v6_1;
                                                        v6_2 = v5_2;
                                                        v5_3 = v0_5;
                                                        v0_3 = v12_0;
                                                        v12_1 = v18_0;
                                                    } else {
                                                        StringBuilder v0_10 = com.yunke.helper.script.Script.a;
                                                        com.yunke.util.j.c(v0_10.n(), "searchNikeName--ListView方式匹配成功---");
                                                        if (!com.yunke.helper.script.util.WechatScriptUtil.a.U(v14_3, v10_0)) {
                                                            if (!v9_1.isClickable()) {
                                                                com.yunke.util.j.c(v0_10.n(), v19);
                                                                return v10_0.u0();
                                                            } else {
                                                                com.yunke.util.j.c(v0_10.n(), v20_0);
                                                                return v9_1;
                                                            }
                                                        } else {
                                                            com.yunke.util.j.c(v0_10.n(), v21_0);
                                                            return 0;
                                                        }
                                                    }
                                                } else {
                                                    v0_3 = v12_0;
                                                    return v0_3;
                                                }
                                            }
                                        }
                                        v1_2 = v25_5;
                                        v9_5 = v19;
                                        v10_12 = v20_0;
                                        v7_19 = v21_0;
                                        v12_0 = v22_1;
                                    }
                                }
                                v7_4 = v6_1;
                                v1_2 = v11_3;
                            }
                            v6_2 = v5_2;
                            v5_3 = v18_4;
                        }
                        v0_3 = v7_3;
                        v2_0 = v5_2;
                        v3_8 = v8_1;
                        v7_5 = v13_2;
                        v1_26 = v0_5;
                    } else {
                        v0_3 = v7_3;
                        return v0_3;
                    }
                }
            }
        } else {
            if (v8_7 == 1) {
                com.yunke.rpa.uni.UiObject v1_56 = v6_1.k;
                v2_0 = v6_1.j;
                StringBuilder v3_13 = ((String) v6_1.d);
                android.view.accessibility.AccessibilityNodeInfo v4_23 = ((String) v6_1.c);
                int v8_26 = ((String) v6_1.b);
                int v13_19 = ((com.yunke.helper.script.util.WechatScriptUtil) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v5_0);
                v8_18 = v1_56;
                v1_0 = v8_26;
                v4_1 = v3_13;
                v3_8 = v4_23;
                v14_1 = v13_19;
            } else {
                if (v8_7 == 2) {
                    v1_1 = v6_1.k;
                    v2_0 = v6_1.j;
                    v3_0 = ((com.yunke.rpa.uni.UiObject) v6_1.e);
                    v4_1 = ((String) v6_1.d);
                    v8_1 = ((String) v6_1.c);
                    v13_2 = ((String) v6_1.b);
                    v14_1 = ((com.yunke.helper.script.util.WechatScriptUtil) v6_1.a);
                    kotlin.ResultKt.throwOnFailure(v5_0);
                } else {
                    if (v8_7 == 3) {
                        v2_1 = v6_1.l;
                        v3_2 = v6_1.k;
                        android.view.accessibility.AccessibilityNodeInfo v4_2 = v6_1.j;
                        int v8_4 = ((com.yunke.rpa.uni.UiObject) v6_1.h);
                        int v13_5 = ((com.yunke.rpa.uni.UiObject) v6_1.g);
                        v14_3 = ((com.yunke.rpa.uni.UiObject) v6_1.f);
                        v15_6 = ((com.yunke.rpa.uni.UiObject) v6_1.e);
                        int v25_1 = v6_1.m;
                        kotlin.jvm.internal.Ref$ObjectRef v26_1 = ((String) v6_1.d);
                        String v27_1 = ((String) v6_1.c);
                        String v28_1 = ((String) v6_1.b);
                        v1_12 = ((com.yunke.helper.script.util.WechatScriptUtil) v6_1.a);
                        kotlin.ResultKt.throwOnFailure(v5_0);
                        v0_6 = v25_1;
                        v18_0 = "--";
                        v19 = "------click---parent";
                        v20_0 = "------click---child.isClickable";
                        v21_0 = "searchNikeName--当前是网络数据--直接返回";
                        v9_1 = v13_5;
                        v13_2 = v28_1;
                        v12_0 = v7_3;
                        v10_0 = v8_4;
                        v8_1 = v27_1;
                        v7_2 = v5_0;
                        v5_2 = v4_2;
                        v4_1 = v26_1;
                    } else {
                        if (v8_7 == 4) {
                            int v2_2 = v6_1.l;
                            StringBuilder v3_3 = v6_1.k;
                            android.view.accessibility.AccessibilityNodeInfo v4_3 = v6_1.j;
                            int v8_6 = ((String) v6_1.i);
                            int v14_5 = ((com.yunke.rpa.uni.UiObject) v6_1.h);
                            v13_7 = ((com.yunke.rpa.uni.UiObject) v6_1.g);
                            android.view.accessibility.AccessibilityNodeInfo v15_8 = ((com.yunke.rpa.uni.UiObject) v6_1.f);
                            int v25_2 = v6_1.m;
                            kotlin.jvm.internal.Ref$ObjectRef v26_2 = ((com.yunke.rpa.uni.UiObject) v6_1.e);
                            String v27_2 = ((String) v6_1.d);
                            String v28_2 = ((String) v6_1.c);
                            String v29_1 = ((String) v6_1.b);
                            com.yunke.rpa.uni.UiObject v1_24 = ((com.yunke.helper.script.util.WechatScriptUtil) v6_1.a);
                            kotlin.ResultKt.throwOnFailure(v5_0);
                            v0_3 = v7_3;
                            v19 = "------click---parent";
                            v20_0 = "------click---child.isClickable";
                            v21_1 = "searchNikeName--当前是网络数据--直接返回";
                            v11_0 = v25_2;
                            v25_3 = v2_2;
                            v10_1 = v5_0;
                            v7_4 = v6_1;
                            v12_1 = "--";
                            v2_3 = v15_8;
                            v5_3 = v3_3;
                            v6_2 = v4_3;
                            v9_3 = v8_6;
                            v15_9 = v14_5;
                            v3_0 = v26_2;
                            v4_1 = v27_2;
                            v8_1 = v28_2;
                            v14_1 = v1_24;
                            v1_25 = v29_1;
                        } else {
                            if (v8_7 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v1_26 = v6_1.k;
                                v2_0 = v6_1.j;
                                v3_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_1.d);
                                v4_13 = ((String) v6_1.c);
                                v7_5 = ((String) v6_1.b);
                                kotlin.ResultKt.throwOnFailure(v5_0);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void r()
    {
        com.yunke.rpa.api.By.a.r0((com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2));
        return;
    }

    public final Object r0(String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p8 instanceof com.yunke.helper.script.util.WechatScriptUtil$j0)) {
            v0_2 = new com.yunke.helper.script.util.WechatScriptUtil$j0(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.util.WechatScriptUtil$j0) p8);
            boolean v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$j0) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$j0) p8).d = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v8_1 = v0_2.b;
        boolean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.d;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            java.util.Iterator v8_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
            v0_2.a = p7;
            v0_2.d = 1;
            v8_1 = v8_3.l0(2000, v0_2);
            if (v8_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        java.util.Iterator v8_5 = ((com.yunke.rpa.uni.UiObject) v8_1);
        if (v8_5 != null) {
            java.util.Iterator v8_6 = v8_5.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p7));
            if ((v8_6 != null) && ((!android.text.TextUtils.isEmpty(v8_6.getText())) && (kotlin.jvm.internal.Intrinsics.areEqual(v8_6.getText(), p7)))) {
                return v8_6.u0();
            }
        }
        java.util.Iterator v8_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView");
        com.yunke.rpa.uni.UiObject v0_4 = com.yunke.helper.util.WechatUI.ID_CONVERSATION_TITLE;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "ID_CONVERSATION_TITLE");
        java.util.Iterator v8_10 = com.yunke.rpa.uni.BySelector.G(v8_8.V(v0_4), 0, 1, 0);
        if (v8_10 != null) {
            java.util.Iterator v8_11 = v8_10.iterator();
            while (v8_11.hasNext()) {
                com.yunke.rpa.uni.UiObject v0_9 = ((com.yunke.rpa.uni.UiObject) v8_11.next());
                boolean v2_4 = com.yunke.helper.script.Script.a.n();
                String v3_2 = v0_9.getText();
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("node.text.toString()--");
                v4_2.append(v3_2);
                com.yunke.util.j.c(v2_4, v4_2.toString());
                if (kotlin.jvm.internal.Intrinsics.areEqual(String.valueOf(v0_9.getText()), p7)) {
                    return v0_9.u0();
                }
            }
        }
        return 0;
    }

    public final Object s(kotlin.coroutines.Continuation p22)
    {
        String v1_2;
        if (!(p22 instanceof com.yunke.helper.script.util.WechatScriptUtil$k)) {
            v1_2 = new com.yunke.helper.script.util.WechatScriptUtil$k(this, p22);
        } else {
            v1_2 = ((com.yunke.helper.script.util.WechatScriptUtil$k) p22);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$k) p22).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$k) p22).e = (v2_2 - -2147483648);
            }
        }
        Object v0_4;
        int v4_1;
        Object v13_0;
        Object v0_3 = v1_2.c;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_2.e;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v0_4 = 5;
            v4_1 = 0;
            if (v4_1 >= v0_4) {
                return "点击查找字体失败";
            } else {
                Object v13_3 = com.yunke.rpa.api.By.a.q("TextView").r0("网络查找手机");
                v1_2.a = v0_4;
                v1_2.b = v4_1;
                v1_2.e = 1;
                Object v13_4 = v13_3.l0(800, v1_2);
                if (v13_4 != v3_0) {
                    v13_0 = v0_4;
                    v0_3 = v13_4;
                    Object v0_6 = ((com.yunke.rpa.uni.UiObject) v0_3);
                    if (v0_6 == null) {
                        Object v0_9 = com.yunke.rpa.api.By.a.q("TextView").r0("查找手机");
                        v1_2.a = v13_0;
                        v1_2.b = v4_1;
                        v1_2.e = 3;
                        v0_3 = v0_9.l0(800, v1_2);
                        if (v0_3 == v3_0) {
                            return v3_0;
                        } else {
                            com.yunke.rpa.uni.UiObject v14_1 = ((com.yunke.rpa.uni.UiObject) v0_3);
                            if (v14_1 == null) {
                                v4_1++;
                                v0_4 = v13_0;
                            } else {
                                v1_2.e = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v14_1, 0, 0, v1_2, 3, 0) == v3_0) {
                                    return v3_0;
                                }
                            }
                        }
                    } else {
                        v1_2.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v0_6, 0, 0, v1_2, 3, 0) != v3_0) {
                            return 0;
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_2.b;
                v13_0 = v1_2.a;
                kotlin.ResultKt.throwOnFailure(v0_3);
            } else {
                if (v4_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    return 0;
                } else {
                    if (v4_0 == 3) {
                        v4_1 = v1_2.b;
                        v13_0 = v1_2.a;
                        kotlin.ResultKt.throwOnFailure(v0_3);
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v0_3);
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object s0(String p19, String p20, boolean p21, String p22, String p23, kotlin.coroutines.Continuation p24)
    {
        String v1_1;
        if (!(p24 instanceof com.yunke.helper.script.util.WechatScriptUtil$k0)) {
            v1_1 = new com.yunke.helper.script.util.WechatScriptUtil$k0(this, p24);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatScriptUtil$k0) p24);
            com.yunke.helper.script.util.WechatScriptUtil v2_11 = ((com.yunke.helper.script.util.WechatScriptUtil$k0) p24).g;
            if ((v2_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$k0) p24).g = (v2_11 - -2147483648);
            }
        }
        int v9_1;
        com.yunke.rpa.uni.UiObject v3_2;
        boolean v4_4;
        int v10_7;
        int v8_3;
        String v1_7;
        boolean v4_3;
        int v8_1;
        com.yunke.rpa.uni.UiObject v0_5 = v1_1.e;
        com.yunke.rpa.uni.UiObject v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v4_0 = v1_1.g;
        String v7_3 = 1;
        if (!v4_0) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            com.yunke.rpa.uni.UiObject v0_23 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
            v1_1.a = p19;
            v1_1.b = p20;
            v1_1.c = p23;
            v1_1.d = p21;
            v1_1.g = 1;
            v0_5 = v0_23.l0(2000, v1_1);
            if (v0_5 != v3_0) {
                v10_7 = p19;
                v4_3 = p21;
                v9_1 = p20;
                v8_1 = p23;
                com.yunke.rpa.uni.UiObject v0_25 = ((com.yunke.rpa.uni.UiObject) v0_5);
                if (v0_25 != null) {
                    v1_1.a = v10_7;
                    v1_1.b = v9_1;
                    v1_1.c = v0_25;
                    v1_1.d = v4_3;
                    v1_1.g = 2;
                    String v1_6 = com.yunke.helper.script.util.WechatScriptUtil.a.u0(v0_25, v8_1, v1_1);
                    if (v1_6 != v3_0) {
                        v3_2 = v4_3;
                        v8_3 = v9_1;
                        v4_4 = v0_25;
                        v0_5 = v1_6;
                        v1_7 = v10_7;
                        com.yunke.rpa.uni.UiObject v0_17 = ((Boolean) v0_5).booleanValue();
                        int v9_3 = v4_4.getChildCount();
                        int v11_0 = 0;
                        while (v11_0 < v9_3) {
                            com.yunke.rpa.uni.UiObject v21_1;
                            com.yunke.rpa.uni.UiObject v12 = v4_4.o(v11_0);
                            if (v12 == null) {
                                v21_1 = v0_17;
                                p22 = v7_3;
                            } else {
                                p22 = v7_3;
                                if (v3_2 != null) {
                                    v21_1 = v0_17;
                                    com.yunke.rpa.uni.UiObject v0_4 = v12.N(com.yunke.rpa.api.By.a.V0(v1_7).o0(v8_3));
                                    if ((v0_4 != null) && (!android.text.TextUtils.isEmpty(v0_4.getText()))) {
                                        com.yunke.helper.script.util.WechatScriptUtil v2_5 = String.valueOf(v0_4.getText());
                                        int v6_1 = new StringBuilder();
                                        v6_1.append(v1_7);
                                        v6_1.append(": ");
                                        com.yunke.helper.script.util.WechatScriptUtil v2_6 = v2_5.substring(v6_1.toString().length());
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "this as java.lang.String).substring(startIndex)");
                                        int v5_4 = (v2_6.length() - 1);
                                        int v6_2 = 0;
                                        String v7_1 = 0;
                                        while (v6_2 <= v5_4) {
                                            int v10_0;
                                            if (v7_1 != null) {
                                                v10_0 = v5_4;
                                            } else {
                                                v10_0 = v6_2;
                                            }
                                            int v10_3;
                                            if (kotlin.jvm.internal.Intrinsics.compare(v2_6.charAt(v10_0), 32) > 0) {
                                                v10_3 = 0;
                                            } else {
                                                v10_3 = p22;
                                            }
                                            if (v7_1 != null) {
                                                if (v10_3 == 0) {
                                                    break;
                                                }
                                                v5_4--;
                                            } else {
                                                if (v10_3 != 0) {
                                                    v6_2++;
                                                } else {
                                                    v7_1 = p22;
                                                }
                                                v11_0++;
                                                v0_17 = v21_1;
                                                v7_3 = p22;
                                            }
                                        }
                                        if ((kotlin.text.StringsKt.contains$default(v2_6.subSequence(v6_2, (v5_4 + 1)).toString(), v8_3, 0, 2, 0)) && (v21_1 != null)) {
                                            if (!v12.isClickable()) {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "------click---parent");
                                                return v0_4.u0();
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "------click---child.isClickable");
                                                return v12;
                                            }
                                        }
                                    }
                                } else {
                                    int v6_8 = v12.N(com.yunke.rpa.api.By.a.V0(v1_7).p0(v8_3));
                                    if ((v6_8 == 0) || (android.text.TextUtils.isEmpty(v6_8.getText()))) {
                                        v21_1 = v0_17;
                                    } else {
                                        int v10_4 = String.valueOf(v6_8.getText());
                                        String v15_2 = new StringBuilder();
                                        v15_2.append(v1_7);
                                        v15_2.append(": ");
                                        int v5_9 = v10_4.substring(v15_2.toString().length());
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "this as java.lang.String).substring(startIndex)");
                                        String v7_5 = (v5_9.length() - 1);
                                        int v10_5 = 0;
                                        String v15_3 = 0;
                                        while(true) {
                                            v21_1 = v0_17;
                                            if (v10_5 > v7_5) {
                                                break;
                                            }
                                            com.yunke.rpa.uni.UiObject v0_9;
                                            if (v15_3 != null) {
                                                v0_9 = v7_5;
                                            } else {
                                                v0_9 = v10_5;
                                            }
                                            com.yunke.rpa.uni.UiObject v0_12;
                                            if (kotlin.jvm.internal.Intrinsics.compare(v5_9.charAt(v0_9), 32) > 0) {
                                                v0_12 = 0;
                                            } else {
                                                v0_12 = p22;
                                            }
                                            if (v15_3 != null) {
                                                if (v0_12 == null) {
                                                    break;
                                                }
                                                v7_5--;
                                            } else {
                                                if (v0_12 != null) {
                                                    v10_5++;
                                                } else {
                                                    v0_17 = v21_1;
                                                    v15_3 = p22;
                                                }
                                            }
                                            v0_17 = v21_1;
                                        }
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_9.subSequence(v10_5, (v7_5 + 1)).toString(), v8_3)) || (v21_1 == null)) {
                                        } else {
                                            if (!v12.isClickable()) {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "------click---parent");
                                                return v6_8.u0();
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "------click---child.isClickable");
                                                return v12;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        return v3_0;
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_3 = v1_1.d;
                v8_1 = ((String) v1_1.c);
                v9_1 = ((String) v1_1.b);
                v10_7 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v3_2 = v1_1.d;
                    v4_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                    v8_3 = ((String) v1_1.b);
                    v1_7 = ((String) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                }
            }
        }
        return 0;
    }

    public final Object t(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.script.util.WechatScriptUtil$l)) {
            v0_4 = new com.yunke.helper.script.util.WechatScriptUtil$l(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.script.util.WechatScriptUtil$l) p13);
            Object v1_3 = ((com.yunke.helper.script.util.WechatScriptUtil$l) p13).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$l) p13).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$l v4 = v0_4;
        String v13_25;
        String v13_10 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_10);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---customerInfoGoToLabelSetting----");
                v4.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                    Object v1_6 = com.yunke.rpa.api.By.a.z("更多信息").m("Button");
                    v4.c = 2;
                    v13_10 = com.yunke.rpa.uni.BySelector.m0(v1_6, 0, v4, 1, 0);
                    if (v13_10 != v0_2) {
                        Object v1_8 = ((com.yunke.rpa.uni.UiObject) v13_10);
                        if (v1_8 != null) {
                            v4.c = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 3, 0) != v0_2) {
                                v4.c = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                    String v13_24 = com.yunke.rpa.api.By.a.R0("设置备注和标签").m("TextView");
                                    v4.c = 5;
                                    v13_10 = v13_24.l0(2000, v4);
                                    if (v13_10 != v0_2) {
                                        v13_25 = ((com.yunke.rpa.uni.UiObject) v13_10);
                                        if (v13_25 != null) {
                                            Object v1_14 = v13_25;
                                            v4.c = 7;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v4, 3, 0) != v0_2) {
                                                v4.c = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                                                    return 0;
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            String v13_28 = com.yunke.rpa.api.By.a.R0("设置朋友资料").m("TextView");
                                            v4.c = 6;
                                            v13_10 = v13_28.l0(1000, v4);
                                            if (v13_10 != v0_2) {
                                                v13_25 = ((com.yunke.rpa.uni.UiObject) v13_10);
                                                if (v13_25 != null) {
                                                } else {
                                                    return "设置备注和标签查找失败";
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
                        } else {
                            return "更多信息查找失败";
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v13_10);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_10);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_10);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_10);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_10);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_10);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_10);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v13_10);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public final Object u(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.util.WechatScriptUtil$m)) {
            v1_1 = new com.yunke.helper.script.util.WechatScriptUtil$m(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.util.WechatScriptUtil$m) p18);
            com.yunke.helper.script.util.WechatScriptUtil v2_2 = ((com.yunke.helper.script.util.WechatScriptUtil$m) p18).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$m) p18).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$m v6 = v1_1;
        Object v0_20;
        int v9_0;
        int v4_4;
        int v3_0;
        int v3_1;
        Object v0_4 = v6.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                Object v0_24 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("删除").w0(1);
                v6.d = 1;
                v0_4 = v0_24.l0(1000, v6);
                if (v0_4 != v1_2) {
                    int v3_15 = ((com.yunke.rpa.uni.UiObject) v0_4);
                    if (v3_15 == 0) {
                    } else {
                        v6.d = 2;
                        v0_20 = "android.widget.TextView";
                        v9_0 = 1;
                        if (com.yunke.rpa.uni.UiObject.B(v3_15, 0, 0, v6, 3, 0) != v1_2) {
                            v6.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                int v3_22 = com.yunke.rpa.api.By.a.q(v0_20).n0("删除联系人").w0(v9_0);
                                v6.d = 4;
                                v3_0 = v3_22.l0(1000, v6);
                                if (v3_0 != v1_2) {
                                    v3_1 = ((com.yunke.rpa.uni.UiObject) v3_0);
                                    if (v3_1 == 0) {
                                        Object v0_3 = com.yunke.rpa.api.By.a.q(v0_20).o0("删除联系人").w0(v9_0);
                                        v6.a = 0;
                                        v6.d = 8;
                                        v0_4 = v0_3.l0(1000, v6);
                                        if (v0_4 != v1_2) {
                                            if (((com.yunke.rpa.uni.UiObject) v0_4) == null) {
                                            } else {
                                                Object v0_9 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("删除").w0(v9_0);
                                                v6.d = 9;
                                                v0_4 = v0_9.l0(1000, v6);
                                                if (v0_4 != v1_2) {
                                                    int v3_10 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                    if (v3_10 == 0) {
                                                    } else {
                                                        v6.d = 10;
                                                        if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6, 3, 0) != v1_2) {
                                                            v6.d = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了删除按钮");
                                                                return "";
                                                            } else {
                                                                return v1_2;
                                                            }
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    } else {
                                        int v4_3 = com.yunke.rpa.api.By.a.q(v0_20).n0("删除联系人并投诉").w0(v9_0);
                                        v6.a = v3_1;
                                        v6.d = 5;
                                        v4_4 = v4_3.l0(-1, v6);
                                        if (v4_4 != v1_2) {
                                            if (((com.yunke.rpa.uni.UiObject) v4_4) == null) {
                                            } else {
                                                v6.a = 0;
                                                v6.d = 6;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6, 3, 0) != v1_2) {
                                                    v6.d = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            }
                                        } else {
                                            return v1_2;
                                        }
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                return v1_2;
                            }
                        } else {
                            return v1_2;
                        }
                    }
                } else {
                    return v1_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_20 = "android.widget.TextView";
                v9_0 = 1;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_20 = "android.widget.TextView";
                v9_0 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v3_0 = v0_4;
                v0_20 = "android.widget.TextView";
                v9_0 = 1;
                break;
            case 5:
                v3_1 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v4_4 = v0_4;
                v0_20 = "android.widget.TextView";
                v9_0 = 1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_20 = "android.widget.TextView";
                v9_0 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_20 = "android.widget.TextView";
                v9_0 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v9_0 = 1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_4);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了删除按钮");
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "删除失败";
    }

    public final Object u0(com.yunke.rpa.uni.UiObject p5, String p6, kotlin.coroutines.Continuation p7)
    {
        int v0 = 1;
        if ((!android.text.TextUtils.isEmpty(p6)) && ((p5 != null) && (p6 != null))) {
            String v2_0;
            Boolean v5_1 = p5.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").o0(p6));
            String v7_3 = com.yunke.helper.script.Script.a.n();
            if (v5_1 != null) {
                v2_0 = 0;
            } else {
                v2_0 = 1;
            }
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v2_0);
            v3_1.append("===");
            v3_1.append(p6);
            com.yunke.util.j.a(v7_3, v3_1.toString());
            if (v5_1 == null) {
                v0 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object v(int p13, kotlin.coroutines.Continuation p14)
    {
        int v0_4;
        if (!(p14 instanceof com.yunke.helper.script.util.WechatScriptUtil$n)) {
            v0_4 = new com.yunke.helper.script.util.WechatScriptUtil$n(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.script.util.WechatScriptUtil$n) p14);
            String v1_3 = ((com.yunke.helper.script.util.WechatScriptUtil$n) p14).e;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$n) p14).e = (v1_3 - -2147483648);
            }
        }
        int v13_3;
        int v13_6;
        Object v14_4;
        int v2_1;
        Object v14_3 = v0_4.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_4.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_3);
            v14_4 = 0;
            if (v14_4 < p13) {
                int v2_4 = com.yunke.rpa.api.By.a.B("已选中").m("TextView");
                v0_4.a = p13;
                v0_4.b = v14_4;
                v0_4.e = 1;
                int v2_6 = v2_4.l0(1000, v0_4);
                if (v2_6 != v1_2) {
                    v2_1 = p13;
                    v13_3 = v14_4;
                    v14_3 = v2_6;
                    int v9_1 = v0_4;
                    com.yunke.rpa.uni.UiObject v6_4 = ((com.yunke.rpa.uni.UiObject) v14_3);
                    if (v6_4 != null) {
                        Object v14_7 = com.yunke.helper.script.Script.a.n();
                        int v0_5 = v6_4.F();
                        if (v0_5 == 0) {
                            v0_5 = "";
                        }
                        int v7_1 = new StringBuilder();
                        v7_1.append("---当前标签---");
                        v7_1.append(v0_5);
                        com.yunke.util.j.c(v14_7, v7_1.toString());
                        v9_1.a = v2_1;
                        v9_1.b = v13_3;
                        v9_1.e = 2;
                        if (com.yunke.rpa.uni.UiObject.w(v6_4, 0, 0, v9_1, 3, 0) != v1_2) {
                            v0_4 = v9_1;
                            v13_6 = (v13_3 + 1);
                            v0_4.a = v2_1;
                            v0_4.b = v13_6;
                            v0_4.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1300, v0_4) == v1_2) {
                                return v1_2;
                            } else {
                                v14_4 = v13_6;
                                p13 = v2_1;
                            }
                        }
                    } else {
                        v14_4 = v13_3;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v13_3 = v0_4.b;
                v2_1 = v0_4.a;
                kotlin.ResultKt.throwOnFailure(v14_3);
            } else {
                if (v2_0 == 2) {
                    v13_3 = v0_4.b;
                    v2_1 = v0_4.a;
                    kotlin.ResultKt.throwOnFailure(v14_3);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v13_6 = v0_4.b;
                        v2_1 = v0_4.a;
                        kotlin.ResultKt.throwOnFailure(v14_3);
                    }
                }
            }
        }
        int v13_1 = com.yunke.helper.script.Script.a.n();
        int v0_2 = new StringBuilder();
        v0_2.append("---deleteAllLabels结束，共取消 ");
        v0_2.append(v14_4);
        v0_2.append(" 个标签---");
        com.yunke.util.j.c(v13_1, v0_2.toString());
        return kotlin.Unit.INSTANCE;
    }

    public final com.yunke.rpa.uni.UiObject w0(String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "workName");
        String v14_1 = com.yunke.rpa.api.By.a.q("android.widget.ListView").P(2000);
        if (v14_1 != null) {
            int v0_1 = v14_1.getChildCount();
            int v2 = 0;
            while (v2 < v0_1) {
                com.yunke.rpa.uni.UiObject v3 = v14_1.o(v2);
                if (v3 != null) {
                    com.yunke.rpa.uni.UiObject v4_3 = v3.N(com.yunke.rpa.api.By.a.V0("微信号").p0(p13));
                    if ((v4_3 != null) && (!android.text.TextUtils.isEmpty(v4_3.getText()))) {
                        boolean v5_5 = String.valueOf(v4_3.getText()).substring(5);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "this as java.lang.String).substring(startIndex)");
                        int v6_3 = (v5_5.length() - 1);
                        int v8 = 0;
                        int v9 = 0;
                        while (v8 <= v6_3) {
                            int v10_0;
                            if (v9 != 0) {
                                v10_0 = v6_3;
                            } else {
                                v10_0 = v8;
                            }
                            int v10_3;
                            if (kotlin.jvm.internal.Intrinsics.compare(v5_5.charAt(v10_0), 32) > 0) {
                                v10_3 = 0;
                            } else {
                                v10_3 = 1;
                            }
                            if (v9 != 0) {
                                if (v10_3 == 0) {
                                    break;
                                }
                                v6_3--;
                            } else {
                                if (v10_3 != 0) {
                                    v8++;
                                } else {
                                    v9 = 1;
                                }
                                v2++;
                            }
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_5.subSequence(v8, (v6_3 + 1)).toString(), p13)) {
                            if (!v3.isClickable()) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "------click---parent");
                                return v4_3.u0();
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "------click---child.isClickable");
                                return v3;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object x(java.util.List p4, boolean p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.util.WechatScriptUtil$downMoneyMaterial$2(p4, p5, 0), p6);
    }

    public final Object y0(java.util.List p18, boolean p19, boolean p20, kotlin.coroutines.Continuation p21)
    {
        com.yunke.helper.script.util.WechatScriptUtil v2_1;
        if (!(p21 instanceof com.yunke.helper.script.util.WechatScriptUtil$l0)) {
            v2_1 = new com.yunke.helper.script.util.WechatScriptUtil$l0(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.util.WechatScriptUtil$l0) p21);
            com.yunke.helper.script.util.WechatScriptUtil v3_4 = ((com.yunke.helper.script.util.WechatScriptUtil$l0) p21).i;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$l0) p21).i = (v3_4 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil v13_5;
        com.yunke.helper.script.util.WechatScriptUtil v4_0;
        com.yunke.helper.script.util.WechatScriptUtil v13_7;
        Object v12_7;
        int v7_3;
        int v11_0;
        com.yunke.helper.script.util.WechatScriptUtil v4_5;
        int v11_1;
        int v11_2;
        com.yunke.helper.script.util.WechatScriptUtil v2_2;
        Object v12_12;
        int v11_4;
        com.yunke.helper.script.util.WechatScriptUtil v2_5;
        Object v1_5;
        String v5_1;
        String v14_6;
        String v14_7;
        int v6_7;
        com.yunke.helper.script.util.WechatScriptUtil v13_0;
        Object v12_1;
        com.yunke.helper.script.util.WechatScriptUtil v3_3;
        Object v1_2 = v2_1.g;
        com.yunke.helper.script.util.WechatScriptUtil v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_2 = 2;
        Object v10_3 = 1;
        switch (v2_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v2_1.a = this;
                v2_1.b = p18;
                v2_1.e = p19;
                v2_1.f = p20;
                v2_1.i = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                    v11_0 = p19;
                    v4_0 = p20;
                    v13_0 = this;
                    v12_1 = p18;
                    Object v1_1 = kotlin.collections.CollectionsKt.toMutableList(v12_1);
                    if (v4_0 != null) {
                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.util.WechatScriptUtil.b);
                    }
                    com.yunke.helper.script.util.WechatScriptUtil v4_3 = com.yunke.helper.script.Script.a.n();
                    Object v12_4 = new StringBuilder();
                    v12_4.append("remaining====");
                    v12_4.append(v1_1);
                    com.yunke.util.j.a(v4_3, v12_4.toString());
                    v2_1.a = v13_0;
                    v2_1.b = v1_1;
                    v2_1.e = v11_0;
                    v2_1.i = 2;
                    com.yunke.helper.script.util.WechatScriptUtil v4_4 = v13_0.I(v2_1);
                    if (v4_4 != v3_1) {
                        v11_1 = v1_1;
                        v1_2 = v4_4;
                        v4_5 = v11_0;
                        v12_7 = v13_0;
                        Object v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        if (v1_3 != null) {
                            com.yunke.helper.script.util.WechatScriptUtil v13_1 = com.yunke.helper.script.Script.a;
                            com.yunke.util.j.a(v13_1.n(), "remaining====000000");
                            Object v1_4 = v1_3.I(com.yunke.rpa.api.By.a.q("TextView").w0(1));
                            com.yunke.util.j.a(v13_1.n(), "remaining====1111111");
                            if ((v1_4 != null) && (!v1_4.isEmpty())) {
                                v1_5 = v1_4.iterator();
                                v14_6 = v2_1;
                                v2_2 = v11_1;
                                v11_2 = v12_7;
                                while (v1_5.hasNext()) {
                                    Object v12_10 = ((com.yunke.rpa.uni.UiObject) v1_5.next());
                                    com.yunke.helper.script.util.WechatScriptUtil v13_4 = v12_10.getText();
                                    if (v13_4 != null) {
                                        v13_5 = v13_4.toString();
                                        if ((v13_5 != null) && (v2_2.contains(v13_5))) {
                                            int v6_4;
                                            int v15_3 = com.yunke.helper.script.Script.a;
                                            int v6_0 = v15_3.n();
                                            int v7_1 = new StringBuilder();
                                            v7_1.append("---- 正在处理标签: ");
                                            v7_1.append(v13_5);
                                            v7_1.append(" ----");
                                            com.yunke.util.j.c(v6_0, v7_1.toString());
                                            int v6_2 = v12_10.F();
                                            if (v6_2 == 0) {
                                                v7_3 = 1;
                                                v6_4 = 0;
                                            } else {
                                                v7_3 = 1;
                                                if (kotlin.text.StringsKt.contains$default(v6_2, "已选中", 0, v5_2, 0) != 1) {
                                                } else {
                                                    v6_4 = 1;
                                                }
                                            }
                                            Object v10_2 = v15_3.n();
                                            int v15_5 = new StringBuilder();
                                            v15_5.append("点击了--");
                                            v15_5.append(v6_4);
                                            v15_5.append("----");
                                            v15_5.append(v12_10);
                                            com.yunke.util.j.a(v10_2, v15_5.toString());
                                            if (v6_4 == v4_5) {
                                                int v6 = v13_5;
                                                v2_2.remove(v13_5);
                                                v10_3 = v7_3;
                                                v5_2 = 2;
                                            } else {
                                                v14_6.a = v11_2;
                                                v14_6.b = v2_2;
                                                v14_6.c = v1_5;
                                                v14_6.d = v13_5;
                                                v14_6.e = v4_5;
                                                v14_6.i = 3;
                                                if (com.yunke.rpa.uni.UiObject.B(v12_10, 0, 0, v14_6, 3, 0) != v3_1) {
                                                    v12_12 = v1_5;
                                                    v13_7 = v2_2;
                                                    v11_4 = v13_5;
                                                    v2_1 = v14_6;
                                                    v14_7 = v11_2;
                                                    v2_1.a = v14_7;
                                                    v2_1.b = v13_7;
                                                    v2_1.c = v12_12;
                                                    v2_1.d = v11_4;
                                                    v2_1.e = v4_5;
                                                    v2_1.i = 4;
                                                    if (kotlinx.coroutines.DelayKt.delay(800, v2_1) != v3_1) {
                                                        v14_6 = v2_1;
                                                        v2_2 = v13_7;
                                                        v13_5 = v11_4;
                                                        v11_2 = v14_7;
                                                        v1_5 = v12_12;
                                                    } else {
                                                        return v3_1;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    v7_3 = v10_3;
                                }
                                v12_7 = v11_2;
                                v5_1 = v2_2;
                                v2_1 = v14_6;
                                v2_1.a = v12_7;
                                v2_1.b = v5_1;
                                v2_1.c = 0;
                                v2_1.d = 0;
                                v2_1.e = v4_5;
                                v2_1.i = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                    v6_7 = v12_7;
                                    Object v1_12 = com.yunke.helper.script.Script.a.n();
                                    int v7_6 = new StringBuilder();
                                    v7_6.append("remaining====222222222111---");
                                    v7_6.append(v5_1);
                                    com.yunke.util.j.a(v1_12, v7_6.toString());
                                    v2_1.a = v6_7;
                                    v2_1.b = v5_1;
                                    v2_1.e = v4_5;
                                    v2_1.i = 6;
                                    v1_2 = v6_7.H(v2_1);
                                    if (v1_2 != v3_1) {
                                        Object v1_14 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        if ((v5_1.isEmpty()) || (v1_14 == null)) {
                                        } else {
                                            v2_1.a = v6_7;
                                            v2_1.b = v5_1;
                                            v2_1.e = v4_5;
                                            v2_1.i = 7;
                                            v1_2 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(v1_14, com.yunke.helper.script.util.WechatScriptUtil.b, v2_1);
                                            if (v1_2 != v3_1) {
                                                if (!((Boolean) v1_2).booleanValue()) {
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----selectOrDeselectLabels---滑动状态---true");
                                                    v2_1.a = v6_7;
                                                    v2_1.b = v5_1;
                                                    v2_1.e = v4_5;
                                                    v2_1.i = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                        Object v1_22 = new java.util.ArrayList(v5_1);
                                                        v5_1.clear();
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "remaining====clear");
                                                        v2_1.a = v5_1;
                                                        v2_1.b = v5_1;
                                                        v2_1.i = 9;
                                                        v1_2 = v6_7.y0(v1_22, v4_5, 0, v2_1);
                                                        if (v1_2 != v3_1) {
                                                            v2_5 = v5_1;
                                                            v3_3 = v2_5;
                                                            v3_3.addAll(((java.util.Collection) v1_2));
                                                            v5_1 = v2_5;
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        return v3_1;
                                                    }
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            } else {
                                v5_1 = v11_1;
                            }
                        } else {
                            return v11_1;
                        }
                    } else {
                        return v3_1;
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v4_0 = v2_1.f;
                v11_0 = v2_1.e;
                v12_1 = ((java.util.List) v2_1.b);
                v13_0 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 2:
                v4_5 = v2_1.e;
                v11_1 = ((java.util.List) v2_1.b);
                v12_7 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v4_5 = v2_1.e;
                v11_4 = ((String) v2_1.d);
                v12_12 = ((java.util.Iterator) v2_1.c);
                v13_7 = ((java.util.List) v2_1.b);
                v14_7 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_3 = 1;
                break;
            case 4:
                v4_5 = v2_1.e;
                v11_4 = ((String) v2_1.d);
                v12_12 = ((java.util.Iterator) v2_1.c);
                v13_7 = ((java.util.List) v2_1.b);
                v14_7 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_3 = 1;
                break;
            case 5:
                v4_5 = v2_1.e;
                v5_1 = ((java.util.List) v2_1.b);
                v6_7 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                v4_5 = v2_1.e;
                v5_1 = ((java.util.List) v2_1.b);
                v6_7 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v4_5 = v2_1.e;
                v5_1 = ((java.util.List) v2_1.b);
                v6_7 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                v4_5 = v2_1.e;
                v5_1 = ((java.util.List) v2_1.b);
                v6_7 = ((com.yunke.helper.script.util.WechatScriptUtil) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                v3_3 = ((java.util.List) v2_1.b);
                v2_5 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----selectOrDeselectLabels---滑动状态---false");
        return v5_1;
    }

    public final Object z(kotlin.coroutines.Continuation p11)
    {
        String v0_4;
        if (!(p11 instanceof com.yunke.helper.script.util.WechatScriptUtil$o)) {
            v0_4 = new com.yunke.helper.script.util.WechatScriptUtil$o(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.util.WechatScriptUtil$o) p11);
            int v1_5 = ((com.yunke.helper.script.util.WechatScriptUtil$o) p11).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.WechatScriptUtil$o) p11).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil$o v4 = v0_4;
        kotlin.Unit v11_5 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_5);
                kotlin.Unit v11_7 = com.yunke.rpa.api.By.a.z("关闭");
                v4.c = 1;
                v11_5 = v11_7.l0(2000, v4);
                if (v11_5 != v0_2) {
                    int v1_4 = ((com.yunke.rpa.uni.UiObject) v11_5);
                    if (v1_4 == 0) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                            int v1_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置备注和标签").w0(1);
                            v4.c = 4;
                            v11_5 = com.yunke.rpa.uni.BySelector.m0(v1_9, 0, v4, 1, 0);
                            if (v11_5 != v0_2) {
                                if (((com.yunke.rpa.uni.UiObject) v11_5) == null) {
                                    com.yunke.rpa.api.By.a.f();
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "设置备注和标签---进行了一次返回");
                                }
                                kotlin.Unit v11_22 = com.yunke.rpa.api.By.a.q("Button").n0("不保存");
                                v4.c = 5;
                                v11_5 = v11_22.l0(2000, v4);
                                if (v11_5 != v0_2) {
                                    int v1_15 = ((com.yunke.rpa.uni.UiObject) v11_5);
                                    if (v1_15 == 0) {
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                        v4.c = 6;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_15, 0, 0, v4, 3, 0) != v0_2) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 3, 0) != v0_2) {
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v11_5);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }
}
