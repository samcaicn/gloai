package com.yunke.helper.ui;
public final class WindowWeworkFloatChattingMenu extends androidx.constraintlayout.widget.ConstraintLayout implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.WindowFloatChattingMenuBinding a;

    static WindowWeworkFloatChattingMenu()
    {
        return;
    }

    public WindowWeworkFloatChattingMenu(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.c(p2);
        super.d();
        return;
    }

    private final void b()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_chatting_menu");
        return;
    }

    private final void setOnCLick(String p2)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(p2, "客户标签")) {
            this.b();
            com.yunke.helper.task.m4.m3(0);
        }
        return;
    }

    public final void c(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.helper.ui.databinding.WindowFloatChattingMenuBinding v2_2 = com.yunke.helper.ui.databinding.WindowFloatChattingMenuBinding.inflate(android.view.LayoutInflater.from(p2), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v2_2;
        return;
    }

    public final void d()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        com.yunke.helper.ui.databinding.WindowFloatChattingMenuBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clItem1.setVisibility(0);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.name.setText("客户标签");
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.icon.setImageResource(2131231974);
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clItem1.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clItem2.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.clItem3.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v0_11 = this.a;
        if (v0_11 != null) {
            v1 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.clItem4.setVisibility(8);
        return;
    }

    public void onClick(android.view.View p4)
    {
        String v4_3;
        com.yunke.helper.ui.databinding.WindowFloatChattingMenuBinding v0 = 0;
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = Integer.valueOf(p4.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.clItem1.getId();
        if ((v4_3 != null) && (v4_3.intValue() == v1_2)) {
            String v4_2 = this.a;
            if (v4_2 != null) {
                v0 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.setOnCLick(v0.name.getText().toString());
        }
        return;
    }

    public void setVisibility(int p1)
    {
        super.setVisibility(p1);
        if (p1 == 0) {
            this.d();
        }
        return;
    }
}
