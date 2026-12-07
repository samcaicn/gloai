package com.yunke.helper.ui.materialHome.view;
public final class TiktokChooseFansNumberView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ViewTiktokFansChooseItemBinding a;
    private int b;

    static TiktokChooseFansNumberView()
    {
        return;
    }

    public TiktokChooseFansNumberView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.b = -1;
        super.initView();
        return;
    }

    public synthetic TiktokChooseFansNumberView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView.g(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView.k(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView.h(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView.j(p0, p1);
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView.i(p0, p1);
        return;
    }

    private static final void g(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl01.getId());
        return;
    }

    private static final void h(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl02.getId());
        return;
    }

    private static final void i(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl03.getId());
        return;
    }

    private final void initView()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ViewTiktokFansChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_1;
        com.yunke.helper.ui.databinding.ViewTiktokFansChooseItemBinding v1_0 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl01.setOnClickListener(new com.yunke.helper.ui.materialHome.view.i(this));
        int v0_3 = this.a;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl02.setOnClickListener(new com.yunke.helper.ui.materialHome.view.j(this));
        int v0_5 = this.a;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.cl03.setOnClickListener(new com.yunke.helper.ui.materialHome.view.k(this));
        int v0_8 = this.a;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.cl04.setOnClickListener(new com.yunke.helper.ui.materialHome.view.l(this));
        int v0_10 = this.a;
        if (v0_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.cl05.setOnClickListener(new com.yunke.helper.ui.materialHome.view.m(this));
        int v0_12 = this.a;
        if (v0_12 != 0) {
            v1_0 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        this.l(v1_0.cl01.getId());
        return;
    }

    private static final void j(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl04.getId());
        return;
    }

    private static final void k(com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl05.getId());
        return;
    }

    private final int l(int p9)
    {
        java.util.List v0_0 = this.a;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        java.util.List v0_3 = v0_0.cl01;
        int v3_0 = this.a;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        int v3_1 = v3_0.cl02;
        int v4_0 = this.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v4_1 = v4_0.cl03;
        com.bumptech.glide.l v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        com.bumptech.glide.l v5_1 = v5_0.cl04;
        android.widget.ImageView v6_0 = this.a;
        if (v6_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_1, v4_1, v5_1, v6_0.cl05}));
        int v3_2 = this.a;
        if (v3_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        int v3_3 = v3_2.iv01;
        int v4_2 = this.a;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.iv02;
        com.bumptech.glide.l v5_2 = this.a;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        com.bumptech.glide.l v5_3 = v5_2.iv03;
        android.widget.ImageView v6_2 = this.a;
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        android.widget.ImageView v6_3 = v6_2.iv04;
        com.yunke.helper.ui.databinding.ViewTiktokFansChooseItemBinding v7 = this.a;
        if (v7 != null) {
            v1_0 = v7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v3_3, v4_3, v5_3, v6_3, v1_0.iv05}));
        int v2_1 = v0_2.size();
        int v4_4 = 0;
        while (v4_4 < v2_1) {
            com.bumptech.glide.l v5_7;
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v4_4)).getId() != p9) {
                v5_7 = 0;
            } else {
                this.b = v4_4;
                v5_7 = 1;
            }
            com.bumptech.glide.l v5_8;
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v4_4)).setSelected(v5_7);
            android.widget.ImageView v6_6 = com.bumptech.glide.b.G(this);
            if (v5_7 == null) {
                v5_8 = 2131232155;
            } else {
                v5_8 = 2131232154;
            }
            v6_6.M(Integer.valueOf(v5_8)).p1(((android.widget.ImageView) v1_3.get(v4_4)));
            v4_4++;
        }
        return this.b;
    }

    public final int getChooseId()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            if (v0_0 != 1) {
                if (v0_0 != 2) {
                    if (v0_0 != 3) {
                        if (v0_0 == 4) {
                            v0_0 = 100000;
                        }
                        return v0_0;
                    } else {
                        return 10000;
                    }
                } else {
                    return 1000;
                }
            } else {
                return 500;
            }
        } else {
            return 100;
        }
    }

    public final void settingBean(int p4)
    {
        int v1 = 0;
        if (p4 == 100) {
            int v4_9 = this.a;
            if (v4_9 != 0) {
                v1 = v4_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.l(v1.cl01.getId());
            return;
        } else {
            if (p4 == 500) {
                int v4_2 = this.a;
                if (v4_2 != 0) {
                    v1 = v4_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.l(v1.cl02.getId());
                return;
            } else {
                if (p4 == 1000) {
                    int v4_5 = this.a;
                    if (v4_5 != 0) {
                        v1 = v4_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.l(v1.cl03.getId());
                    return;
                } else {
                    if (p4 == 10000) {
                        int v4_8 = this.a;
                        if (v4_8 != 0) {
                            v1 = v4_8;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        this.l(v1.cl04.getId());
                        return;
                    } else {
                        if (p4 == 100000) {
                            int v4_12 = this.a;
                            if (v4_12 != 0) {
                                v1 = v4_12;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            this.l(v1.cl05.getId());
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }
}
