package com.yunke.helper.ui.followersWork.view;
public final class TiktokFollowChooseTaskTypeView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding a;
    private com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView$OnTaskTypeSelectedListener b;
    private int c;

    static TiktokFollowChooseTaskTypeView()
    {
        return;
    }

    public TiktokFollowChooseTaskTypeView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.c = -1;
        super.initView();
        return;
    }

    public synthetic TiktokFollowChooseTaskTypeView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView.d(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView.e(p0, p1);
        return;
    }

    private static final void d(com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.f(v1_1.cl01.getId());
        return;
    }

    private static final void e(com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.f(v1_1.cl02.getId());
        return;
    }

    private final int f(int p10)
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
        java.util.List v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_0.cl02}));
        int v3_2 = this.a;
        if (v3_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        int v3_3 = v3_2.iv01;
        int v4_0 = this.a;
        if (v4_0 != 0) {
            v1_0 = v4_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v3_3, v1_0.iv02}));
        int v2_1 = v0_2.size();
        int v4_1 = 0;
        while (v4_1 < v2_1) {
            com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView$OnTaskTypeSelectedListener v5_3;
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v4_1)).getId() != p10) {
                v5_3 = 0;
            } else {
                this.c = v4_1;
                v5_3 = 1;
            }
            android.widget.ImageView v8_0;
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v4_1)).setSelected(v5_3);
            int v7_2 = com.bumptech.glide.b.G(this);
            if (v5_3 == null) {
                v8_0 = 2131232155;
            } else {
                v8_0 = 2131232154;
            }
            v7_2.M(Integer.valueOf(v8_0)).p1(((android.widget.ImageView) v1_3.get(v4_1)));
            if (v5_3 != null) {
                com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView$OnTaskTypeSelectedListener v5_4 = this.b;
                if (v5_4 != null) {
                    v5_4.a((this.c + 1));
                }
            }
            v4_1++;
        }
        return this.c;
    }

    private final void initView()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_1;
        com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding v1_0 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.cl01.setOnClickListener(new com.yunke.helper.ui.followersWork.view.b(this));
        int v0_3 = this.a;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl02.setOnClickListener(new com.yunke.helper.ui.followersWork.view.c(this));
        int v0_5 = this.a;
        if (v0_5 != 0) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        this.f(v1_0.cl01.getId());
        return;
    }

    public final int getChooseId()
    {
        int v0 = this.c;
        if (v0 != 0) {
            if (v0 == 1) {
                v0 = 2;
            }
            return v0;
        } else {
            return 1;
        }
    }

    public final void setOnTaskTypeSelectedListener(com.yunke.helper.ui.followersWork.view.TiktokFollowChooseTaskTypeView$OnTaskTypeSelectedListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return;
    }

    public final void settingBean(int p4)
    {
        com.yunke.helper.ui.databinding.ViewTiktokFollowChooseTaskItemBinding v1 = 0;
        if (p4 == 1) {
            int v4_5 = this.a;
            if (v4_5 != 0) {
                v1 = v4_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.f(v1.cl01.getId());
            return;
        } else {
            if (p4 == 2) {
                int v4_2 = this.a;
                if (v4_2 != 0) {
                    v1 = v4_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.f(v1.cl02.getId());
                return;
            } else {
                return;
            }
        }
    }
}
