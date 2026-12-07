package com.yunke.helper.ui.function.fragment;
public final class FunctionSendFileFragment$onItemClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendFileFragment a;

    FunctionSendFileFragment$onItemClickListener$1(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = com.yunke.helper.ui.function.fragment.FunctionSendFileFragment.t(this.a);
        String v0_1 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_1 = 0;
        }
        v2_1.removeAt(p4);
        androidx.constraintlayout.widget.ConstraintLayout v2_3 = com.yunke.helper.ui.function.fragment.FunctionSendFileFragment.t(this.a);
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_3 = 0;
        }
        if (v2_3.getData().isEmpty()) {
            androidx.constraintlayout.widget.ConstraintLayout v2_8 = com.yunke.helper.ui.function.fragment.FunctionSendFileFragment.p(this.a);
            if (v2_8 != null) {
                v0_1 = v2_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.clAddFile.setVisibility(0);
        }
        return;
    }
}
