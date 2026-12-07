package com.yunke.helper.ui;
public final class LikeCommentsActivity$onClick$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.LikeCommentsActivity a;

    LikeCommentsActivity$onClick$1(com.yunke.helper.ui.LikeCommentsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        android.widget.TextView v0_6 = com.yunke.helper.ui.LikeCommentsActivity.L(this.a);
        com.yunke.helper.ui.databinding.ActivityLikeCommentsBinding v1 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvLikeCount.setSelected(1);
        android.widget.TextView v0_3 = com.yunke.helper.ui.LikeCommentsActivity.L(this.a);
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvLikeCount.setText(p5);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.TextView v0_4 = com.yunke.helper.ui.LikeCommentsActivity.L(this.a);
        String v1_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvLikeCount.setSelected(0);
        android.widget.TextView v0_2 = com.yunke.helper.ui.LikeCommentsActivity.L(this.a);
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvLikeCount.setText("不限制");
        return;
    }
}
