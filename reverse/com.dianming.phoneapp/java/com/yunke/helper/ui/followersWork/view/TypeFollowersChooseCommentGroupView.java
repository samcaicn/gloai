package com.yunke.helper.ui.followersWork.view;
public final class TypeFollowersChooseCommentGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int e = 8;
    private final java.util.List a;
    private com.yunke.helper.ui.databinding.ViewFollowersChooseCommentGrowBinding b;
    private int c;
    private boolean d;

    static TypeFollowersChooseCommentGroupView()
    {
        return;
    }

    public TypeFollowersChooseCommentGroupView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"固定话术", "AI生成", "AI生成相似话术"}));
        super.c = -1;
        super.initView();
        super.d = 1;
        return;
    }

    public synthetic TypeFollowersChooseCommentGroupView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView.g(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView.i(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView.f(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView.h(p0, p1);
        return;
    }

    private static final void f(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl01.getId());
        return;
    }

    private static final void g(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl02.getId());
        return;
    }

    private static final void h(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl03.getId());
        return;
    }

    private static final void i(com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.widget.EditText v0_1 = p0.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.etCommentContent.setText("");
        return;
    }

    private final void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.databinding.ViewFollowersChooseCommentGrowBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.b = v0_1;
        com.yunke.helper.ui.followersWork.view.k v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl01.setOnClickListener(new com.yunke.helper.ui.followersWork.view.h(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl02.setOnClickListener(new com.yunke.helper.ui.followersWork.view.i(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.cl03.setOnClickListener(new com.yunke.helper.ui.followersWork.view.j(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        this.l(v0_8.cl01.getId());
        androidx.constraintlayout.widget.ConstraintLayout v0_11 = this.b;
        if (v0_11 != null) {
            v1_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clCommentClear.setOnClickListener(new com.yunke.helper.ui.followersWork.view.k(this));
        return;
    }

    private final int l(int p12)
    {
        int v0_0 = this.b;
        com.yunke.helper.ui.databinding.ViewFollowersChooseCommentGrowBinding v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v0_3 = v0_0.cl01;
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
        int v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_1, v4_0.cl03}));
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
        int v6_2 = 0;
        int v7 = 0;
        while(true) {
            int v8 = 8;
            int v9 = 1;
            if (v7 >= v5_4) {
                break;
            }
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v7)).getId() != p12) {
                v9 = 0;
            } else {
                this.c = v7;
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v7)).setSelected(v9);
            ((android.widget.TextView) v3_5.get(v7)).setSelected(v9);
            android.widget.ImageView v10_7 = v4_7.get(v7);
            if (v9 != 0) {
                v8 = 0;
            }
            ((android.widget.ImageView) v10_7).setVisibility(v8);
            v7++;
        }
        int v12_1 = this.b;
        if (v12_1 != 0) {
            v1 = v12_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (this.c == 1) {
            v6_2 = 8;
        }
        v1.clEditBase.setVisibility(v6_2);
        return this.c;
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
        int v0_0 = this.c;
        if (v0_0 == 0) {
            return 2;
        } else {
            if (v0_0 == 1) {
                return 3;
            } else {
                return 1;
            }
        }
    }

    public final String getContent()
    {
        if (this.getChooseId() != 3) {
            String v0_4 = this.b;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            return v0_4.etCommentContent.getText().toString();
        } else {
            return "";
        }
    }

    public final boolean j()
    {
        return this.d;
    }

    public final void k(boolean p2)
    {
        this.d = p2;
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = this.b;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v0_0;
        if (!this.d) {
            v0_0 = 8;
        } else {
            v0_0 = 0;
        }
        v2_1.cl02.setVisibility(v0_0);
        return;
    }

    public final void m(int p3, boolean p4)
    {
        if (p4 != 0) {
            this.settingFirstView("私信内容");
        }
        int v0 = 0;
        if (p3 == 1) {
            int v3_9 = this.b;
            if (v3_9 != 0) {
                v0 = v3_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.l(v0.cl03.getId());
            return;
        } else {
            if (p3 == 2) {
                int v3_3 = this.b;
                if (v3_3 != 0) {
                    v0 = v3_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.l(v0.cl01.getId());
                return;
            } else {
                if (p3 == 3) {
                    int v3_6 = this.b;
                    if (v3_6 != 0) {
                        v0 = v3_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.l(v0.cl02.getId());
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "str");
        android.widget.EditText v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.etCommentContent.setText(p2);
        return;
    }

    public final void setShow(boolean p1)
    {
        this.d = p1;
        return;
    }
}
