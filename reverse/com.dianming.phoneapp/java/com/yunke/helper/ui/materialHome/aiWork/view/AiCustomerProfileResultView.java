package com.yunke.helper.ui.materialHome.aiWork.view;
public final class AiCustomerProfileResultView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ItemAiCustomerResultBinding a;

    static AiCustomerProfileResultView()
    {
        return;
    }

    public AiCustomerProfileResultView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    public final void b(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "content");
        android.widget.TextView v0_3 = this.a;
        com.yunke.helper.ui.databinding.ItemAiCustomerResultBinding v1 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvTitle.setText(p4);
        android.widget.TextView v4_1 = this.a;
        if (v4_1 != null) {
            v1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvContent.setText(p5);
        return;
    }

    public final void initView()
    {
        com.yunke.helper.ui.databinding.ItemAiCustomerResultBinding v0_2 = com.yunke.helper.ui.databinding.ItemAiCustomerResultBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }
}
