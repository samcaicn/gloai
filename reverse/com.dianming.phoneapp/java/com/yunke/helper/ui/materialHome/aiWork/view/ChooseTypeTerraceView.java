package com.yunke.helper.ui.materialHome.aiWork.view;
public final class ChooseTypeTerraceView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView$Companion d = None;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    private final java.util.List a;
    private com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding b;
    private final java.util.Set c;

    static ChooseTypeTerraceView()
    {
        com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView.d = new com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView$Companion(0);
        com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView.e = 8;
        return;
    }

    public ChooseTypeTerraceView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"微信", "小红书", "抖音"}));
        super.c = new java.util.LinkedHashSet();
        super.initView();
        return;
    }

    public synthetic ChooseTypeTerraceView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView.f(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView.g(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView.h(p0, p1);
        return;
    }

    private static final void f(com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.j(0, 0);
        return;
    }

    private static final void g(com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.j(1, 0);
        return;
    }

    private static final void h(com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.j(2, 0);
        return;
    }

    private final void initView()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.b = v0_1;
        com.yunke.helper.ui.materialHome.aiWork.view.c v1_0 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl01.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.view.a(this));
        int v0_3 = this.b;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl02.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.view.b(this));
        int v0_5 = this.b;
        if (v0_5 != 0) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.cl03.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.view.c(this));
        this.j(0, 0);
        return;
    }

    private final void j(int p8, boolean p9)
    {
        java.util.List v0_0 = this.b;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        java.util.List v0_3 = v0_0.cl01;
        java.util.List v3_0 = this.b;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v3_1 = v3_0.cl02;
        int v4_0 = this.b;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_1, v4_0.cl03}));
        java.util.List v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.tv01;
        int v4_2 = this.b;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.tv02;
        android.widget.ImageView v5_0 = this.b;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v3_3, v4_3, v5_0.tv03}));
        int v4_4 = this.b;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.iv01;
        android.widget.ImageView v5_2 = this.b;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        android.widget.ImageView v5_3 = v5_2.iv02;
        com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding v6 = this.b;
        if (v6 != null) {
            v1_0 = v6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v4_5, v5_3, v1_0.iv03}));
        if (!this.c.contains(Integer.valueOf(p8))) {
            this.c.add(Integer.valueOf(p8));
        } else {
            if (p9 == 0) {
                this.c.remove(Integer.valueOf(p8));
            }
        }
        int v8_3 = v0_2.size();
        int v2_0 = 0;
        while (v2_0 < v8_3) {
            int v4_9;
            int v4_8 = this.c.contains(Integer.valueOf(v2_0));
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v2_0)).setSelected(v4_8);
            ((android.widget.TextView) v3_5.get(v2_0)).setSelected(v4_8);
            android.widget.ImageView v5_9 = v1_3.get(v2_0);
            if (v4_8 == 0) {
                v4_9 = 8;
            } else {
                v4_9 = 0;
            }
            ((android.widget.ImageView) v5_9).setVisibility(v4_9);
            v2_0++;
        }
        return;
    }

    private final void settingFirstView(String p5)
    {
        CharSequence v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTitle.setText(p5);
        android.widget.TextView v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.tv01.setText(((CharSequence) this.a.get(0)));
        android.widget.TextView v5_3 = this.b;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        v5_3.tv02.setText(((CharSequence) this.a.get(1)));
        android.widget.TextView v5_5 = this.b;
        if (v5_5 != null) {
            v1_0 = v5_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tv03.setText(((CharSequence) this.a.get(2)));
        return;
    }

    public final String e(boolean p10)
    {
        if (p10 == null) {
            return kotlin.collections.CollectionsKt.joinToString$default(this.c, ",", 0, 0, 0, 0, com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView$getChooseId$1.a, 30, 0);
        } else {
            return "1,2,3";
        }
    }

    public final String getWindowType()
    {
        return "4";
    }

    public final void i(String p9, boolean p10)
    {
        try {
            if (p10 == 0) {
                this.c.remove(Integer.valueOf(0));
                if (p9 != null) {
                    if (p9.length() != 0) {
                        java.util.Iterator v9_2 = kotlin.text.StringsKt.split$default(p9, new String[] {","}), 0, 0, 6, 0).iterator();
                        while (v9_2.hasNext()) {
                            int v1_7 = Integer.parseInt(kotlin.text.StringsKt.trim(((String) v9_2.next())).toString());
                            if (v1_7 == 1) {
                                this.j(0, 1);
                            } else {
                                if (v1_7 == 2) {
                                    this.j(1, 1);
                                } else {
                                    if (v1_7 == 3) {
                                        this.j(2, 1);
                                    } else {
                                    }
                                }
                            }
                        }
                    } else {
                    }
                }
                this.j(0, 1);
            } else {
                this.settingFirstView("选择平台");
            }
        } catch (Exception) {
        }
        return;
    }
}
