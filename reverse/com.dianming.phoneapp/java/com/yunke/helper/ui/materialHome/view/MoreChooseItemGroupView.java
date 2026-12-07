package com.yunke.helper.ui.materialHome.view;
public final class MoreChooseItemGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView$Companion e = None;
    public static final int f = 0;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    private final java.util.List a;
    private final java.util.List b;
    private com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding c;
    private int d;

    static MoreChooseItemGroupView()
    {
        com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView.e = new com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView$Companion(0);
        com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView.f = 8;
        return;
    }

    public MoreChooseItemGroupView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "男", "女"}));
        super.b = kotlin.collections.CollectionsKt.listOf(new String[] {"高", "中", "低"}));
        super.d = -1;
        super.initView();
        return;
    }

    public synthetic MoreChooseItemGroupView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView.h(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView.i(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView.g(p0, p1);
        return;
    }

    private final int f(int p2, int p3)
    {
        if (p2 != 0) {
            if (p3 == 1) {
                return 2;
            } else {
                if (p3 == 3) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            return p3;
        }
    }

    private static final void g(com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.c;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.j(v1_1.cl01.getId());
        return;
    }

    private static final void h(com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.c;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.j(v1_1.cl02.getId());
        return;
    }

    private static final void i(com.yunke.helper.ui.materialHome.view.MoreChooseItemGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.c;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.j(v1_1.cl03.getId());
        return;
    }

    private final void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.c = v0_1;
        com.yunke.helper.ui.materialHome.view.g v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl01.setOnClickListener(new com.yunke.helper.ui.materialHome.view.e(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl02.setOnClickListener(new com.yunke.helper.ui.materialHome.view.f(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.c;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.cl03.setOnClickListener(new com.yunke.helper.ui.materialHome.view.g(this));
        return;
    }

    private final int j(int p9)
    {
        java.util.List v0_0 = this.c;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        java.util.List v0_3 = v0_0.cl01;
        java.util.List v3_0 = this.c;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v3_1 = v3_0.cl02;
        int v4_0 = this.c;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_1, v4_0.cl03}));
        java.util.List v3_2 = this.c;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.tv01;
        int v4_2 = this.c;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.tv02;
        int v5_0 = this.c;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v3_3, v4_3, v5_0.tv03}));
        int v4_4 = this.c;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.iv01;
        int v5_2 = this.c;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        int v5_3 = v5_2.iv02;
        int v6_0 = this.c;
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
                this.d = v5_4;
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
        return this.d;
    }

    private final void m(int p5, String p6)
    {
        int v0_0 = this.c;
        com.yunke.helper.ui.databinding.ViewMoreChooseItemBinding v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTitle.setText(p6);
        android.widget.TextView v6_1 = this.c;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_1 = 0;
        }
        java.util.List v3_0;
        if (p5 != null) {
            v3_0 = this.b;
        } else {
            v3_0 = this.a;
        }
        v6_1.tv01.setText(((CharSequence) v3_0.get(0)));
        android.widget.TextView v6_3 = this.c;
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        java.util.List v3_1;
        if (p5 != null) {
            v3_1 = this.b;
        } else {
            v3_1 = this.a;
        }
        v6_3.tv02.setText(((CharSequence) v3_1.get(1)));
        android.widget.TextView v6_5 = this.c;
        if (v6_5 != null) {
            v1 = v6_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        CharSequence v5_1;
        if (p5 != null) {
            v5_1 = this.b;
        } else {
            v5_1 = this.a;
        }
        v1.tv03.setText(((CharSequence) v5_1.get(2)));
        return;
    }

    public final int e(int p2)
    {
        if (p2 != 0) {
            int v2_1 = this.d;
            if (v2_1 != 0) {
                if (v2_1 != 1) {
                    return 1;
                } else {
                    return 2;
                }
            } else {
                return 3;
            }
        } else {
            return this.d;
        }
    }

    public final void k(int p3, int p4)
    {
        this.l(p3, p4, 0, "");
        return;
    }

    public final void l(int p2, int p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "title");
        if (p4 != null) {
            this.m(p2, p5);
        }
        int v2_9 = this.f(p2, p3);
        int v3_1 = 0;
        if (v2_9 == 0) {
            int v2_10 = this.c;
            if (v2_10 != 0) {
                v3_1 = v2_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.j(v3_1.cl01.getId());
            return;
        } else {
            if (v2_9 == 1) {
                int v2_3 = this.c;
                if (v2_3 != 0) {
                    v3_1 = v2_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.j(v3_1.cl02.getId());
                return;
            } else {
                if (v2_9 == 2) {
                    int v2_6 = this.c;
                    if (v2_6 != 0) {
                        v3_1 = v2_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.j(v3_1.cl03.getId());
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
