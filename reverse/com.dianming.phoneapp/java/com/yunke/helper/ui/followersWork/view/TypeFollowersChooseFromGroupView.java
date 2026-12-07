package com.yunke.helper.ui.followersWork.view;
public final class TypeFollowersChooseFromGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int f = 8;
    private final java.util.List a;
    private com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding b;
    private java.util.List c;
    private com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView$OnTaskTypeSelectedListener d;
    private int e;

    static TypeFollowersChooseFromGroupView()
    {
        return;
    }

    public TypeFollowersChooseFromGroupView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"直播间", "粉丝列表", "视频评论区"}));
        super.c = new java.util.ArrayList();
        super.e = 1;
        super.initView();
        return;
    }

    public synthetic TypeFollowersChooseFromGroupView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView.j(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView.i(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView.h(p0, p1);
        return;
    }

    private final void e(int p3)
    {
        if (!this.c.contains(Integer.valueOf(p3))) {
            this.c.add(Integer.valueOf(p3));
            return;
        } else {
            return;
        }
    }

    private static final void h(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.b;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        p1.m(v2_1.cl01.getId(), 0);
        return;
    }

    private static final void i(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.b;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        p1.m(v2_1.cl02.getId(), 0);
        return;
    }

    private final void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.b = v0_1;
        com.yunke.helper.ui.followersWork.view.n v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl02.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl01.setOnClickListener(new com.yunke.helper.ui.followersWork.view.l(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.cl02.setOnClickListener(new com.yunke.helper.ui.followersWork.view.m(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = this.b;
        if (v0_8 != null) {
            v1_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.cl03.setOnClickListener(new com.yunke.helper.ui.followersWork.view.n(this));
        return;
    }

    private static final void j(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.b;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        p1.m(v2_1.cl03.getId(), 0);
        return;
    }

    private final boolean k(int p2)
    {
        if (!this.c.contains(Integer.valueOf(p2))) {
            return 1;
        } else {
            return 0;
        }
    }

    private final void m(int p12, boolean p13)
    {
        java.util.List v0_0 = this.b;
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
        java.util.List v4_0 = this.b;
        if (v4_0 == null) {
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
        java.util.List v4_2 = this.b;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        java.util.List v4_3 = v4_2.tv02;
        int v5_0 = this.b;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v3_3, v4_3, v5_0.tv03}));
        java.util.List v4_4 = this.b;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        java.util.List v4_5 = v4_4.iv01;
        int v5_2 = this.b;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        int v5_3 = v5_2.iv02;
        int v6_0 = this.b;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        java.util.List v4_7 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v4_5, v5_3, v6_0.iv03}));
        int v5_4 = v0_2.size();
        int v7 = 0;
        while (v7 < v5_4) {
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v7)).getId() == p12) {
                int v8_4;
                if (!p13) {
                    v8_4 = this.k(v7);
                    if (v8_4 == 0) {
                        this.c.remove(Integer.valueOf(v7));
                    } else {
                        this.e(v7);
                    }
                } else {
                    this.e(v7);
                    v8_4 = 1;
                }
                android.widget.ImageView v9_3 = this.b;
                if (v9_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_3 = 0;
                }
                if (p12 == v9_3.cl03.getId()) {
                    android.widget.ImageView v9_6 = this.d;
                    if (v9_6 != null) {
                        v9_6.a(v7, v8_4);
                    }
                }
                int v8_0;
                ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v7)).setSelected(v8_4);
                ((android.widget.TextView) v3_5.get(v7)).setSelected(v8_4);
                android.widget.ImageView v9_0 = v4_7.get(v7);
                if (v8_4 == 0) {
                    v8_0 = 8;
                } else {
                    v8_0 = 0;
                }
                ((android.widget.ImageView) v9_0).setVisibility(v8_0);
            }
            v7++;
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

    public final java.util.List f(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "input");
        if (p8.length() != 0) {
            java.util.Iterator v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
            java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_1, 10));
            java.util.Iterator v8_2 = v8_1.iterator();
            while (v8_2.hasNext()) {
                v0_2.add(kotlin.text.StringsKt.trim(((String) v8_2.next())).toString());
            }
            return v0_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final String g(int p12)
    {
        java.util.ArrayList v2_2 = Integer.valueOf(1);
        if ((p12 == 2) && (this.c.contains(v2_2))) {
            this.c.remove(v2_2);
        }
        if (this.c.isEmpty()) {
            return "";
        } else {
            String v12_4 = this.c;
            java.util.ArrayList v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_4, 10));
            String v12_5 = v12_4.iterator();
            while (v12_5.hasNext()) {
                v2_1.add(Integer.valueOf((((Number) v12_5.next()).intValue() + 1)));
            }
            return kotlin.collections.CollectionsKt.joinToString$default(v2_1, ",", 0, 0, 0, 0, 0, 62, 0);
        }
    }

    public final void l(int p1)
    {
        this.e = p1;
        return;
    }

    public final void n(int p2, boolean p3)
    {
        this.o(p2, p3, 1);
        return;
    }

    public final void o(int p3, boolean p4, boolean p5)
    {
        if (p4 != 0) {
            this.settingFirstView("关注来源");
        }
        int v0 = 0;
        if (p3 == 1) {
            int v3_9 = this.b;
            if (v3_9 != 0) {
                v0 = v3_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.m(v0.cl01.getId(), p5);
            return;
        } else {
            if (p3 == 2) {
                int v3_3 = this.b;
                if (v3_3 != 0) {
                    v0 = v3_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.m(v0.cl02.getId(), p5);
                return;
            } else {
                if (p3 == 3) {
                    int v3_6 = this.b;
                    if (v3_6 != 0) {
                        v0 = v3_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.m(v0.cl03.getId(), p5);
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public final void setChooseIdStr(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "typeId");
        java.util.List v5_1 = this.f(p5);
        if (!v5_1.isEmpty()) {
            if (!this.c.isEmpty()) {
                int v0_2 = this.c.size();
                int v2_0 = 0;
                while (v2_0 < v0_2) {
                    this.o((((Number) this.c.get(v2_0)).intValue() + 1), 0, 0);
                    v2_0++;
                }
            }
            int v0_3 = v5_1.size();
            int v2_1 = 0;
            while (v2_1 < v0_3) {
                this.n(Integer.parseInt(((String) v5_1.get(v2_1))), 0);
                v2_1++;
            }
        }
        return;
    }

    public final void setOnTaskTypeSelectedListener(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView$OnTaskTypeSelectedListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.d = p2;
        return;
    }
}
