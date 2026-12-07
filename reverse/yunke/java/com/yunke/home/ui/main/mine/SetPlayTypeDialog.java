package com.yunke.home.ui.main.mine;
public final class SetPlayTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final boolean w;
    public com.yunke.home.ui.main.mine.SetPlayTypeDialog$a x;
    public com.yunke.home.databinding.DialogSetPlayTypeBinding y;

    public SetPlayTypeDialog(android.content.Context p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.w = p3;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.main.mine.SetPlayTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.main.mine.SetPlayTypeDialog.T(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.main.mine.SetPlayTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.main.mine.SetPlayTypeDialog.R(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.main.mine.SetPlayTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.main.mine.SetPlayTypeDialog.S(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.main.mine.SetPlayTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.main.mine.SetPlayTypeDialog.U(p0, p1);
        return;
    }

    public static final void R(com.yunke.home.ui.main.mine.SetPlayTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void S(com.yunke.home.ui.main.mine.SetPlayTypeDialog p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_3 = p4.y;
        com.yunke.home.databinding.DialogSetPlayTypeBinding v1 = 0;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.llPlayOnline.setSelected(p5.isSelected());
        p5.setSelected((p5.isSelected() ^ 1));
        if (!p5.isSelected()) {
            androidx.appcompat.widget.AppCompatImageView v4_1 = p4.y;
            if (v4_1 != null) {
                v1 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.ivType.setImageResource(com.yunke.home.R$drawable.img_play_online);
            return;
        } else {
            androidx.appcompat.widget.AppCompatImageView v4_3 = p4.y;
            if (v4_3 != null) {
                v1 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.ivType.setImageResource(com.yunke.home.R$drawable.img_play_local);
            return;
        }
    }

    public static final void T(com.yunke.home.ui.main.mine.SetPlayTypeDialog p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_3 = p4.y;
        com.yunke.home.databinding.DialogSetPlayTypeBinding v1 = 0;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.llPlayLocal.setSelected(p5.isSelected());
        p5.setSelected((p5.isSelected() ^ 1));
        if (p5.isSelected()) {
            androidx.appcompat.widget.AppCompatImageView v4_1 = p4.y;
            if (v4_1 != null) {
                v1 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.ivType.setImageResource(com.yunke.home.R$drawable.img_play_online);
            return;
        } else {
            androidx.appcompat.widget.AppCompatImageView v4_3 = p4.y;
            if (v4_3 != null) {
                v1 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.ivType.setImageResource(com.yunke.home.R$drawable.img_play_local);
            return;
        }
    }

    public static final void U(com.yunke.home.ui.main.mine.SetPlayTypeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.main.mine.SetPlayTypeDialog$a v2_1 = p1.x;
        if (v2_1 != null) {
            boolean v0_1 = p1.y;
            if (!v0_1) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v2_1.a(v0_1.llPlayLocal.isSelected());
        }
        p1.p();
        return;
    }

    public void D()
    {
        super.D();
        android.widget.LinearLayout v0_1 = com.yunke.home.databinding.DialogSetPlayTypeBinding.bind(this.findViewById(com.yunke.home.R$id.bottomSheet));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.y = v0_1;
        com.yunke.home.databinding.DialogSetPlayTypeBinding v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivClose.setOnClickListener(new com.yunke.home.ui.main.mine.g(this));
        android.widget.LinearLayout v0_3 = this.y;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.llPlayLocal.setOnClickListener(new com.yunke.home.ui.main.mine.h(this));
        android.widget.LinearLayout v0_5 = this.y;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.llPlayOnline.setOnClickListener(new com.yunke.home.ui.main.mine.i(this));
        android.widget.LinearLayout v0_8 = this.y;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.slBtn.setOnClickListener(new com.yunke.home.ui.main.mine.j(this));
        android.widget.LinearLayout v0_10 = this.y;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.llPlayLocal.setSelected((this.w ^ 1));
        android.widget.LinearLayout v0_12 = this.y;
        if (v0_12 != null) {
            v1_0 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.llPlayOnline.setSelected(this.w);
        return;
    }

    public final com.yunke.home.ui.main.mine.SetPlayTypeDialog V(com.yunke.home.ui.main.mine.SetPlayTypeDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.x = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_set_play_type;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
