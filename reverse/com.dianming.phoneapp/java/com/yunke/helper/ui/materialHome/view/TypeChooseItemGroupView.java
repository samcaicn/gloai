package com.yunke.helper.ui.materialHome.view;
public final class TypeChooseItemGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int d = 8;
    private final java.util.List a;
    private com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding b;
    private int c;

    static TypeChooseItemGroupView()
    {
        return;
    }

    public TypeChooseItemGroupView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"全部", "视频", "图文"}));
        super.c = -1;
        super.initView();
        return;
    }

    public synthetic TypeChooseItemGroupView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView.f(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView.g(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView.e(p0, p1);
        return;
    }

    private static final void e(com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.h(v1_1.cl01.getId());
        return;
    }

    private static final void f(com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.h(v1_1.cl02.getId());
        return;
    }

    private static final void g(com.yunke.helper.ui.materialHome.view.TypeChooseItemGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.h(v1_1.cl03.getId());
        return;
    }

    private final int h(int p9)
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
        int v5_0 = this.b;
        if (v5_0 == 0) {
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
        int v5_2 = this.b;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        int v5_3 = v5_2.iv02;
        int v6_0 = this.b;
        if (v6_0 != 0) {
            v1_0 = v6_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v4_5, v5_3, v1_0.iv03}));
        int v2_1 = v0_2.size();
        int v5_4 = 0;
        while (v5_4 < v2_1) {
            int v6_4;
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v5_4)).getId() != p9) {
                v6_4 = 0;
            } else {
                this.c = v5_4;
                v6_4 = 1;
            }
            int v6_5;
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v5_4)).setSelected(v6_4);
            ((android.widget.TextView) v3_5.get(v5_4)).setSelected(v6_4);
            android.widget.ImageView v7_4 = v1_3.get(v5_4);
            if (v6_4 == 0) {
                v6_5 = 8;
            } else {
                v6_5 = 0;
            }
            ((android.widget.ImageView) v7_4).setVisibility(v6_5);
            v5_4++;
        }
        return this.c;
    }

    private final void initView()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.b = v0_1;
        com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding v1_0 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl01.setOnClickListener(new com.yunke.helper.ui.materialHome.view.p(this));
        int v0_3 = this.b;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl02.setOnClickListener(new com.yunke.helper.ui.materialHome.view.q(this));
        int v0_5 = this.b;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.cl03.setOnClickListener(new com.yunke.helper.ui.materialHome.view.r(this));
        int v0_8 = this.b;
        if (v0_8 != 0) {
            v1_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        this.h(v1_0.cl01.getId());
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

    public final int getChooseId()
    {
        return this.c;
    }

    public final void i(int p3, boolean p4)
    {
        if (p4 != 0) {
            this.settingFirstView("搜索笔记类型");
        }
        int v4_2 = 0;
        if (p3 == 0) {
            int v3_9 = this.b;
            if (v3_9 != 0) {
                v4_2 = v3_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.h(v4_2.cl01.getId());
            return;
        } else {
            if (p3 == 1) {
                int v3_3 = this.b;
                if (v3_3 != 0) {
                    v4_2 = v3_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.h(v4_2.cl02.getId());
                return;
            } else {
                if (p3 == 2) {
                    int v3_6 = this.b;
                    if (v3_6 != 0) {
                        v4_2 = v3_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.h(v4_2.cl03.getId());
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
