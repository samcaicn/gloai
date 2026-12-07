package com.yunke.helper.action;
public final class WechatScriptLableUtil {
    public static final com.yunke.helper.action.WechatScriptLableUtil a;
    private static final String b;
    private static final com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState c;

    static WechatScriptLableUtil()
    {
        com.yunke.helper.action.WechatScriptLableUtil.a = new com.yunke.helper.action.WechatScriptLableUtil();
        com.yunke.helper.action.WechatScriptLableUtil.b = "标签测试";
        com.yunke.helper.action.WechatScriptLableUtil.c = new com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState(0, 0, 3, 0);
        return;
    }

    private WechatScriptLableUtil()
    {
        return;
    }

    private final void b()
    {
        int v0 = 0;
        while (v0 < 2) {
            com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
            if (v1_1.R0("选择标签").m("TextView").P(1000) == null) {
                v1_1.f();
            }
            v0++;
        }
        return;
    }

    private final boolean c()
    {
        int v0_1 = com.yunke.rpa.api.By.a.q("Button").n0("确定").C(1).P(3000);
        if (v0_1 == 0) {
            com.yunke.util.j.c(com.yunke.helper.action.WechatScriptLableUtil.b, "====== 确定按钮不可点击----");
            return 0;
        } else {
            com.yunke.util.j.c(com.yunke.helper.action.WechatScriptLableUtil.b, "====== 点击确定按钮----");
            v0_1.q0();
            return 1;
        }
    }

    private final boolean h(com.yunke.rpa.uni.UiObject p13, com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState p14)
    {
        Object v0_0 = p13.p();
        if (v0_0 > null) {
            if (p13.o((v0_0 - 1)) != null) {
                String v13_2;
                String v13_1 = com.yunke.helper.accessibility.n.E("android.widget.TextView");
                if (v13_1 == null) {
                    v13_2 = 0;
                } else {
                    Object v0_2 = new java.util.ArrayList();
                    String v13_3 = v13_1.iterator();
                    while (v13_3.hasNext()) {
                        boolean v2_12 = ((android.view.accessibility.AccessibilityNodeInfo) v13_3.next()).getText();
                        if (v2_12) {
                            v0_2.add(v2_12);
                        }
                    }
                    String v13_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10));
                    Object v0_3 = v0_2.iterator();
                    while (v0_3.hasNext()) {
                        v13_5.add(((CharSequence) v0_3.next()).toString());
                    }
                    java.util.ArrayList v3_1 = new java.util.ArrayList();
                    String v13_6 = v13_5.iterator();
                    while (v13_6.hasNext()) {
                        Object v0_8 = v13_6.next();
                        if (!kotlin.text.StringsKt.isBlank(((String) v0_8))) {
                            v3_1.add(v0_8);
                        }
                    }
                    v13_2 = kotlin.collections.CollectionsKt.joinToString$default(v3_1, "|", 0, 0, 0, 0, 0, 62, 0);
                }
                if (v13_2 == null) {
                    v13_2 = "";
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_2, p14.e())) {
                    p14.g(v13_2);
                    p14.h(1);
                } else {
                    p14.h((p14.f() + 1));
                }
                if (p14.f() <= 3) {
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

    private final void i(com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState p2)
    {
        p2.g("");
        p2.h(0);
        return;
    }

    private final boolean j(com.yunke.rpa.uni.UiObject p4, com.yunke.helper.action.WechatScriptLableUtil$ListEdgeState p5)
    {
        com.yunke.helper.action.H.getInstance().updateOpreateTimeForward(3000);
        boolean v5_1 = this.h(p4, p5);
        if (!v5_1) {
            p4.C0();
        }
        String v1_1;
        com.yunke.rpa.api.By.a.P0(1800);
        String v0_2 = new StringBuilder();
        v0_2.append("列表滚动：");
        if (v5_1) {
            v1_1 = "已到底部";
        } else {
            v1_1 = "可继续滑动";
        }
        v0_2.append(v1_1);
        com.yunke.util.j.a(com.yunke.helper.action.WechatScriptLableUtil.b, v0_2.toString());
        return (v5_1 ^ 1);
    }

    public static synthetic java.util.List m(com.yunke.helper.action.WechatScriptLableUtil p0, java.util.List p1, boolean p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        return p0.l(p1, p2, p3);
    }

    public final String a(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "labels");
        if (kotlin.collections.CollectionsKt.toMutableList(this.l(p6, 1, 1)).isEmpty()) {
            boolean v2_3;
            String v1_0 = com.yunke.util.LogUtils.a;
            v1_0.c("---标签全部选择完毕---");
            boolean v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
            if ((!v2_2) || (v2_2.getText() == null)) {
                v2_3 = 1;
            } else {
                v2_3 = (android.text.TextUtils.equals("选择标签", v2_2.getText()) ^ 1);
            }
            if (!v2_3) {
                com.yunke.rpa.uni.UiObject v0_3 = com.yunke.rpa.api.By.a.q("Button").n0("完成").w0(1).P(500);
                if (v0_3 != null) {
                    String v6_7 = new StringBuilder();
                    v6_7.append("---item---");
                    v6_7.append(v0_3.isEnabled());
                    v1_0.c(v6_7.toString());
                    if (!v0_3.isEnabled()) {
                        com.yunke.helper.accessibility.n.L0();
                    } else {
                        v0_3.q0();
                    }
                    com.yunke.helper.w0.j();
                    return "";
                }
            }
        }
        String v6_1 = kotlin.collections.CollectionsKt.toMutableList(p6);
        while (!v6_1.isEmpty()) {
            com.yunke.rpa.uni.UiObject v0_7 = ((String) v6_1.get(0));
            String v1_2 = com.yunke.helper.action.WechatScriptLableUtil.b;
            boolean v2_11 = new StringBuilder();
            v2_11.append("====== 添加新标签: ");
            v2_11.append(v0_7);
            v2_11.append(" =====");
            com.yunke.util.j.c(v1_2, v2_11.toString());
            if (!this.k(v0_7)) {
                return "创建标签失败";
            } else {
                com.yunke.helper.w0.h(1000);
                if (!this.c()) {
                    com.yunke.util.j.c(v1_2, "====== 添加新标签: 点击确定失败====");
                    return "点击确定失败";
                } else {
                    v6_1.remove(v0_7);
                    com.yunke.helper.w0.h(1000);
                }
            }
        }
        return 0;
    }

    public final com.yunke.rpa.uni.UiObject d()
    {
        this.i(com.yunke.helper.action.WechatScriptLableUtil.c);
        int v1 = 0;
        while (v1 < 5) {
            int v3_2 = com.yunke.helper.action.WechatScriptLableUtil.a;
            String v4_0 = v3_2.f();
            if (v4_0 != null) {
                String v4_1 = v4_0.N(com.yunke.rpa.api.By.a.q("LinearLayout").w0(1));
                if (v4_1 != null) {
                    return v4_1;
                }
            }
            int v3_0;
            String v4_2 = v3_2.e();
            if (v4_2 == null) {
                v3_0 = 0;
            } else {
                v3_0 = v3_2.j(v4_2, com.yunke.helper.action.WechatScriptLableUtil.c);
            }
            String v5_5 = new StringBuilder();
            v5_5.append("----findAddLabelView---滑动状态---");
            v5_5.append(v3_0);
            com.yunke.util.j.c(com.yunke.helper.action.WechatScriptLableUtil.b, v5_5.toString());
            if (v3_0 != 0) {
                com.yunke.helper.w0.i();
                v1++;
            } else {
                return 0;
            }
        }
        return 0;
    }

    public final com.yunke.rpa.uni.UiObject e()
    {
        com.yunke.rpa.uni.UiObject v0_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("ScrollView"), 0, 1, 0);
        if (v0_4 == null) {
            return 0;
        } else {
            return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(v0_4));
        }
    }

    public final com.yunke.rpa.uni.UiObject f()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_4 = com.yunke.rpa.uni.BySelector.G(v0_0.q("android.view.ViewGroup"), 0, 1, 0);
        if (v2_4 != null) {
            com.yunke.rpa.uni.UiObject v2_1 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(v2_4));
            if (v2_1 != null) {
                return v2_1;
            }
        }
        com.yunke.rpa.uni.UiObject v2_2 = this.e();
        if (v2_2 == null) {
            return 0;
        } else {
            return v2_2.N(v0_0.q("android.view.ViewGroup"));
        }
    }

    public final String g()
    {
        return com.yunke.helper.action.WechatScriptLableUtil.b;
    }

    public final boolean k(String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "labelName");
        long v0_1 = com.yunke.helper.action.WechatScriptLableUtil.b;
        com.yunke.rpa.api.By v1_2 = new StringBuilder();
        v1_2.append("---searchAddLabel----");
        v1_2.append(p10);
        com.yunke.util.j.c(v0_1, v1_2.toString());
        com.yunke.rpa.api.By v1_0 = com.yunke.rpa.api.By.a;
        String v3_3 = v1_0.q("EditText").n0("搜索").w0(1).P(-1);
        if (v3_3 == null) {
            v3_3 = v1_0.q("EditText").P(-1);
        }
        if (v3_3 != null) {
            com.yunke.util.j.c(v0_1, "---搜索控件正常----");
            v3_3.p0();
            com.yunke.helper.w0.h(1800);
            v3_3.J0(p10);
            com.yunke.helper.w0.h(2700);
            com.yunke.rpa.uni.UiObject v2_7 = v1_0.q("android.widget.TextView").n0("新建标签").w0(1).P(1000);
            if (v2_7 == null) {
                com.yunke.helper.w0.h(2000);
                com.yunke.util.j.c(v0_1, "---newView == null----1111");
                v2_7 = v1_0.q("android.widget.TextView").n0("新建标签").w0(1).P(1000);
            }
            if (v2_7 == null) {
                com.yunke.util.j.c(v0_1, "---newView == null----2222");
                v2_7 = v1_0.X("com.tencent.mm:id/k6y").w0(1).P(1000);
            }
            if (v2_7 != null) {
                com.yunke.util.j.c(v0_1, "---当前存在新建标签----");
                v2_7.p0();
                com.yunke.helper.w0.h(1500);
                return 1;
            }
        }
        return 0;
    }

    public final java.util.List l(java.util.List p10, boolean p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "labels");
        com.yunke.helper.w0.i();
        java.util.List v10_1 = kotlin.collections.CollectionsKt.toMutableList(p10);
        if (p12 != null) {
            this.i(com.yunke.helper.action.WechatScriptLableUtil.c);
        }
        String v12_5 = this.f();
        if (v12_5 != null) {
            String v12_1 = v12_5.I(com.yunke.rpa.api.By.a.q("TextView").w0(1));
            if (!v12_1.isEmpty()) {
                String v12_2 = v12_1.iterator();
                while (v12_2.hasNext()) {
                    String v0_15 = ((com.yunke.rpa.uni.UiObject) v12_2.next());
                    String v3_0 = v0_15.getText();
                    if (v3_0 != null) {
                        String v3_1 = v3_0.toString();
                        if (v3_1 != null) {
                            String v4 = com.yunke.helper.action.WechatScriptLableUtil.b;
                            String v5_1 = new StringBuilder();
                            v5_1.append("当前获取标签是: ");
                            v5_1.append(v3_1);
                            com.yunke.util.j.a(v4, v5_1.toString());
                            if (v10_1.contains(v3_1)) {
                                String v5_6;
                                String v5_4 = v0_15.F();
                                if ((v5_4 == null) || (kotlin.text.StringsKt.contains$default(v5_4, "已选中", 0, 2, 0) != 1)) {
                                    v5_6 = 0;
                                } else {
                                    v5_6 = 1;
                                }
                                if (v5_6 != p11) {
                                    v0_15.q0();
                                    com.yunke.util.j.a(v4, "点击该标签");
                                    com.yunke.helper.w0.i();
                                }
                                v10_1.remove(v3_1);
                            }
                        }
                    }
                }
            }
            com.yunke.helper.w0.i();
            String v12_3 = com.yunke.helper.action.WechatScriptLableUtil.b;
            String v0_7 = new StringBuilder();
            v0_7.append("remaining====222222222---");
            v0_7.append(v10_1);
            com.yunke.util.j.a(v12_3, v0_7.toString());
            String v0_9 = this.e();
            if ((!v10_1.isEmpty()) && ((v0_9 != null) && (this.j(v0_9, com.yunke.helper.action.WechatScriptLableUtil.c)))) {
                com.yunke.util.j.c("", "----selectOrDeselectLabels---滑动状态---true");
                com.yunke.helper.w0.i();
                String v0_13 = new java.util.ArrayList(v10_1);
                v10_1.clear();
                v10_1.addAll(this.l(v0_13, p11, 0));
            }
            com.yunke.util.j.c(v12_3, "----selectOrDeselectLabels---滑动状态---false");
            return v10_1;
        } else {
            return v10_1;
        }
    }
}
