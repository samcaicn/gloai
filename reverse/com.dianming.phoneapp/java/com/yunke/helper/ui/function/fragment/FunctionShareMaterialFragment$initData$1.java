package com.yunke.helper.ui.function.fragment;
public final class FunctionShareMaterialFragment$initData$1 implements com.yunke.view.switchButton.SwitchChangeListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment a;

    FunctionShareMaterialFragment$initData$1(com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(boolean p4, com.yunke.view.switchButton.SwitchButton p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "button");
        android.widget.TextView v5_7 = com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment.p(this.a);
        com.yunke.helper.ui.databinding.FragmentShareMaterialBinding v0_1 = 0;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        int v2;
        if (p4 == null) {
            v2 = 8;
        } else {
            v2 = 0;
        }
        v5_7.clComment.setVisibility(v2);
        android.widget.TextView v5_3 = com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment.p(this.a);
        if (v5_3 != null) {
            v0_1 = v5_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v4_1;
        if (p4 == null) {
            v4_1 = "开启智能发送可以自定义文字内容";
        } else {
            v4_1 = "关闭智能发送可以自定义文字内容";
        }
        v0_1.layoutFirst.tvFirstHint.setText(v4_1);
        return;
    }
}
