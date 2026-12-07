package com.yunke.helper.ui.function;
public final class FunctionUiHelper {
    public static final com.yunke.helper.ui.function.FunctionUiHelper a;
    public static final int b;

    static FunctionUiHelper()
    {
        com.yunke.helper.ui.function.FunctionUiHelper.a = new com.yunke.helper.ui.function.FunctionUiHelper();
        return;
    }

    private FunctionUiHelper()
    {
        return;
    }

    public static synthetic boolean a(android.view.View p0, android.view.MotionEvent p1)
    {
        return com.yunke.helper.ui.function.FunctionUiHelper.s(p0, p1);
    }

    public static synthetic void b(android.widget.EditText p0, android.app.Activity p1)
    {
        com.yunke.helper.ui.function.FunctionUiHelper.u(p0, p1);
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.function.FunctionUiHelper p7, android.app.Activity p8, androidx.fragment.app.Fragment p9, java.util.List p10, boolean p11, int p12, Boolean p13, int p14, Object p15)
    {
        if ((p14 & 32) != 0) {
            p13 = Boolean.FALSE;
        }
        p7.e(p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.function.FunctionUiHelper p1, java.util.Map p2, String p3, android.widget.TextView p4, java.util.Map p5, int p6, Object p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        p1.n(p2, p3, p4, p5);
        return;
    }

    private static final boolean s(android.view.View p4, android.view.MotionEvent p5)
    {
        if ((!p4.canScrollVertically(-1)) && (!p4.canScrollVertically(1))) {
            int v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        int v5_2 = (p5.getAction() & 255);
        if (v5_2 == 0) {
            if (v0_1 != 0) {
                p4.getParent().requestDisallowInterceptTouchEvent(1);
            }
        } else {
            if (v5_2 != 1) {
                if (v5_2 == 2) {
                    if (v0_1 == 0) {
                        return 0;
                    } else {
                        p4.getParent().requestDisallowInterceptTouchEvent(1);
                        return 0;
                    }
                } else {
                    if (v5_2 != 3) {
                        return 0;
                    }
                }
            }
            p4.getParent().requestDisallowInterceptTouchEvent(0);
        }
        return 0;
    }

    private static final void u(android.widget.EditText p1, android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$activity");
        p1.requestFocus();
        p1.setSelection(p1.getText().length());
        android.view.inputmethod.InputMethodManager v2_1 = p2.getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v2_1).showSoftInput(p1, 1);
        return;
    }

    public final void c(android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, androidx.constraintlayout.widget.ConstraintLayout p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.constraintlayout.widget.ConstraintLayout p10, android.widget.TextView p11, java.util.List p12)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "tvLeft");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "tvCenter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "tvRight");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "clTab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "clCenter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "clRight");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tabItem");
        int v0_3 = 0;
        int v1_1 = ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.getOrNull(p12, 0));
        String v2 = 0;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.getTabText();
        }
        String v3 = "";
        if (v1_2 == 0) {
            v1_2 = "";
        }
        int v1_5;
        p5.setText(v1_2);
        int v1_4 = ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.getOrNull(p12, 1));
        if (v1_4 == 0) {
            v1_5 = 0;
        } else {
            v1_5 = v1_4.getTabText();
        }
        if (v1_5 == 0) {
            v1_5 = "";
        }
        p6.setText(v1_5);
        int v1_7 = ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.getOrNull(p12, 2));
        if (v1_7 != 0) {
            v2 = v1_7.getTabText();
        }
        if (v2 != null) {
            v3 = v2;
        }
        int v7_2;
        p7.setText(v3);
        if (p12.size() <= 1) {
            v7_2 = 8;
        } else {
            v7_2 = 0;
        }
        int v6_2;
        p8.setVisibility(v7_2);
        if (p12.size() < 2) {
            v6_2 = 8;
        } else {
            v6_2 = 0;
        }
        p9.setVisibility(v6_2);
        if (p12.size() < 3) {
            v0_3 = 8;
        }
        p10.setVisibility(v0_3);
        if ((p12.size() == 1) && (p11 != null)) {
            p11.setText("可用数量");
        }
        return;
    }

    public final boolean d(String p4, java.util.Map p5, android.app.Activity p6)
    {
        com.yunke.helper.s0 v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "activity");
        if (p5 == null) {
            v5_1 = 0;
        } else {
            com.yunke.helper.s0 v5_5 = ((Integer) p5.get(p4));
            if (v5_5 == null) {
            } else {
                v5_1 = v5_5.intValue();
            }
        }
        if (v5_1 == null) {
            new com.yunke.helper.r0(p6).show();
            return 1;
        } else {
            if (v5_1 == 2) {
                new com.yunke.helper.s0(p6, 0, Integer.parseInt(p4)).show();
                return 1;
            } else {
                return 0;
            }
        }
    }

    public final void e(android.app.Activity p9, androidx.fragment.app.Fragment p10, java.util.List p11, boolean p12, int p13, Boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "list");
        com.hjq.permissions.g0.a0(p9).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.function.FunctionUiHelper$choosePhoto$1(p10, p12, p14, p11, p13, p9));
        return;
    }

    public final com.yunke.common.net.entity.OperationCacheEntity g(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        try {
            com.google.gson.Gson v0_3 = com.yunke.common.utils.b0.h(p5, "");
        } catch (Exception) {
            return 0;
        }
        if (android.text.TextUtils.isEmpty(v0_3)) {
            return 0;
        } else {
            reflect.Type v2_0 = new StringBuilder();
            v2_0.append("---cacheString---");
            v2_0.append(v0_3);
            com.yunke.util.LogUtils.a.c(v2_0.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "key_group_send_massage_cache")) {
                return ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.entity.OperationCacheEntity));
            } else {
                com.yunke.common.net.entity.OperationCacheEntity v5_9 = ((java.util.Map) new com.google.gson.Gson().fromJson(v0_3, new com.yunke.helper.ui.function.FunctionUiHelper$getCacheEntity$map$1().getType()));
                if (v5_9 == null) {
                    return 0;
                } else {
                    com.yunke.common.net.entity.OperationCacheEntity v5_11 = ((String) v5_9.get("wxz"));
                    if (android.text.TextUtils.isEmpty(v5_11)) {
                        return 0;
                    } else {
                        return ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v5_11, com.yunke.common.net.entity.OperationCacheEntity));
                    }
                }
            }
        }
    }

    public final String h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "string");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "0")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "1")) {
                return "right";
            } else {
                return "center";
            }
        } else {
            return "left";
        }
    }

    public final String i(androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view2");
        if (!p2.isSelected()) {
            if (!p3.isSelected()) {
                return "0";
            } else {
                return "2";
            }
        } else {
            return "1";
        }
    }

    public final String j(androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view2");
        if (!p2.isSelected()) {
            if (!p3.isSelected()) {
                return "left";
            } else {
                return "right";
            }
        } else {
            return "center";
        }
    }

    public final int k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        switch (p2.hashCode()) {
            case 48:
                if (p2.equals("0")) {
                    return 4;
                } else {
                }
            case 49:
                if (p2.equals("1")) {
                    return 5;
                } else {
                }
            case 50:
                if (p2.equals("2")) {
                    return 6;
                } else {
                }
            default:
        }
        return 0;
    }

    public final int l(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        switch (p2.hashCode()) {
            case 48:
                if (p2.equals("0")) {
                    return 2;
                } else {
                }
            case 49:
                if (p2.equals("1")) {
                    return 1;
                } else {
                }
            case 50:
                if (p2.equals("2")) {
                    return 3;
                } else {
                }
            default:
        }
        return 0;
    }

    public final void m(java.util.List p2, android.widget.ImageView p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imageView");
        int v2_2 = p2.iterator();
        while (v2_2.hasNext()) {
            ((android.view.View) v2_2.next()).setSelected(p4);
        }
        int v2_1;
        if (!p4) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        p3.setVisibility(v2_1);
        return;
    }

    public final void n(java.util.Map p5, String p6, android.widget.TextView p7, java.util.Map p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "labelMap");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "selectedType");
        int v5_7 = p5.entrySet().iterator();
        while (v5_7.hasNext()) {
            android.widget.ImageView v0_3 = ((java.util.Map$Entry) v5_7.next());
            android.widget.ImageView v0_5 = ((kotlin.Pair) v0_3.getValue());
            com.yunke.helper.ui.function.FunctionUiHelper.a.m(((java.util.List) v0_5.component1()), ((android.widget.ImageView) v0_5.component2()), kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_3.getKey()), p6));
        }
        if (p7 != null) {
            int v5_1;
            if (p8 == null) {
                v5_1 = 0;
            } else {
                v5_1 = ((String) p8.get(p6));
            }
            if (v5_1 == 0) {
                v5_1 = "";
            }
            int v5_5;
            p7.setText(v5_1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p6, "left")) {
                v5_5 = 0;
            } else {
                v5_5 = 8;
            }
            p7.setVisibility(v5_5);
        }
        return;
    }

    public final void p(androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.ImageView p5, boolean p6)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tvTop");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tvBottom");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        p2.setSelected(p6);
        p3.setSelected(p6);
        p4.setSelected(p6);
        if (!p6) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        p5.setVisibility(v2_1);
        return;
    }

    public final void q(android.widget.EditText p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "note");
        if (!android.text.TextUtils.isEmpty(p7)) {
            android.text.Editable v0_3 = p6.getText();
            if (v0_3 != null) {
                if (p6.hasFocus()) {
                    String v1_1 = p6.getSelectionStart();
                    if ((v1_1 < null) || (v1_1 > v0_3.length())) {
                        v1_1 = v0_3.length();
                    }
                    try {
                        v0_3.insert(v1_1, p7);
                        p6.setSelection((v1_1 + p7.length()));
                        return;
                    } catch (String v1_3) {
                        String v1_4 = v1_3.getMessage();
                        StringBuilder v3_1 = new StringBuilder();
                        v3_1.append("setNoteText insert failed, appending to end: ");
                        v3_1.append(v1_4);
                        com.yunke.util.LogUtils.a.c(v3_1.toString());
                        v0_3.append(p7);
                        p6.setSelection(v0_3.length());
                    }
                } else {
                    p6.requestFocus();
                    v0_3.append(p7);
                    p6.setSelection(v0_3.length());
                    return;
                }
            }
        }
        return;
    }

    public final void r(android.widget.EditText p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "editText");
        p2.setVerticalScrollBarEnabled(1);
        p2.setHorizontalScrollBarEnabled(0);
        p2.setOnTouchListener(new com.yunke.helper.ui.function.a());
        return;
    }

    public final void t(android.app.Activity p3, android.widget.EditText p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        p4.requestFocus();
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.ui.function.b(p4, p3), 200);
        return;
    }

    public final void v(android.content.Context p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "atView");
        com.yunke.helper.dialog.BubbleAttachDialog v1_2 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(p4).S(v1_2).F(p5).e0(1).Z(1).S(v1_2).Y(0).r(new com.yunke.helper.dialog.BubbleAttachDialog(p4, "", 0)).P();
        return;
    }

    public final void w(android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, boolean p12)
    {
        String v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "leftTop");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "leftBottom");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "centerTop");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "centerBottom");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "rightTop");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "rightBottom");
        String v0_2 = "好友";
        String v1 = "群组";
        if (!p12) {
            v2_0 = "群组";
        } else {
            v2_0 = "好友";
        }
        String v6_1;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("所有");
        v3_1.append(v2_0);
        p6.setText(v3_1.toString());
        if (!p12) {
            v6_1 = "选择所有群组";
        } else {
            v6_1 = "通讯录好友";
        }
        String v6_2;
        p7.setText(v6_1);
        if (!p12) {
            v6_2 = "群组";
        } else {
            v6_2 = "好友";
        }
        String v7_3;
        String v7_2 = new StringBuilder();
        v7_2.append("部分");
        v7_2.append(v6_2);
        p8.setText(v7_2.toString());
        if (!p12) {
            v7_3 = "群组";
        } else {
            v7_3 = "标签";
        }
        String v8_2 = new StringBuilder();
        v8_2.append("选择选中");
        v8_2.append(v7_3);
        p9.setText(v8_2.toString());
        if (!p12) {
            v0_2 = "群组";
        }
        String v7_6 = new StringBuilder();
        v7_6.append("屏蔽部分");
        v7_6.append(v0_2);
        p10.setText(v7_6.toString());
        if (p12) {
            v1 = "标签";
        }
        String v6_6 = new StringBuilder();
        v6_6.append("屏蔽选中");
        v6_6.append(v1);
        p11.setText(v6_6.toString());
        return;
    }

    public final String x(android.content.Context p7, android.view.View p8, String p9, String p10, kotlin.jvm.functions.Function1 p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "targetView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "currentTab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "newTab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onTabChanged");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, p9)) {
            if (p9.length() != 0) {
                boolean v3_3;
                kotlin.Pair v0_3 = kotlin.TuplesKt.to(p9, p10);
                boolean v5 = 1;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, kotlin.TuplesKt.to("left", "center"))) {
                    v3_3 = kotlin.jvm.internal.Intrinsics.areEqual(v0_3, kotlin.TuplesKt.to("left", "right"));
                } else {
                    v3_3 = 1;
                }
                boolean v3_5;
                if (!v3_3) {
                    v3_5 = kotlin.jvm.internal.Intrinsics.areEqual(v0_3, kotlin.TuplesKt.to("center", "right"));
                } else {
                    v3_5 = 1;
                }
                kotlin.Pair v0_7;
                if (!v3_5) {
                    boolean v3_9;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, kotlin.TuplesKt.to("right", "center"))) {
                        v3_9 = kotlin.jvm.internal.Intrinsics.areEqual(v0_3, kotlin.TuplesKt.to("right", "left"));
                    } else {
                        v3_9 = 1;
                    }
                    if (!v3_9) {
                        v5 = kotlin.jvm.internal.Intrinsics.areEqual(v0_3, kotlin.TuplesKt.to("center", "left"));
                    }
                    if (!v5) {
                        v0_7 = kotlin.TuplesKt.to(0, 0);
                    } else {
                        v0_7 = kotlin.TuplesKt.to(Integer.valueOf(2130772051), Integer.valueOf(2130772048));
                    }
                } else {
                    v0_7 = kotlin.TuplesKt.to(Integer.valueOf(2130772050), Integer.valueOf(2130772049));
                }
                Integer v1_7 = ((Integer) v0_7.component1());
                kotlin.Pair v0_14 = ((Integer) v0_7.component2());
                if (v1_7 != null) {
                    Integer v1_9 = android.view.animation.AnimationUtils.loadAnimation(p7, v1_7.intValue());
                    if (v0_14 != null) {
                        android.view.animation.Animation v7_1 = android.view.animation.AnimationUtils.loadAnimation(p7, v0_14.intValue());
                        p8.startAnimation(v1_9);
                        v1_9.setAnimationListener(new com.yunke.helper.ui.function.FunctionUiHelper$switchTab$1(p11, p10, p8, v7_1));
                        return p10;
                    }
                }
            } else {
                p11.invoke(p10);
                return p10;
            }
        }
        return p9;
    }
}
