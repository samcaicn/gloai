package com.yunke.helper.ui.mine.view;
public final class WalletView extends androidx.constraintlayout.widget.ConstraintLayout {
    private final android.widget.TextView a;
    private final android.widget.TextView b;
    private final android.widget.TextView c;

    public WalletView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        android.view.LayoutInflater.from(super.getContext()).inflate(2131560466, super);
        android.widget.TextView v2_1 = super.findViewById(2131365281);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "findViewById(R.id.tv_describe)");
        super.a = ((android.widget.TextView) v2_1);
        android.widget.TextView v2_4 = super.findViewById(2131365549);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "findViewById(R.id.tv_money)");
        super.b = ((android.widget.TextView) v2_4);
        android.widget.TextView v2_7 = super.findViewById(2131365984);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "findViewById(R.id.tv_task_start)");
        super.c = ((android.widget.TextView) v2_7);
        return;
    }

    private final String b(double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.##");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        String v3_1 = v0_1.format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(number)");
        return v3_1;
    }

    public final void c(int p5, int p6)
    {
        if (p6 != 1) {
            this.a.setText("邀请好友的奖励满30元可提现");
        }
        this.b.setText(this.b((((double) p5) / 4636737291354636288)));
        return;
    }
}
