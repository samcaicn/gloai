package com.yunke.home.ui.digitalperson;
public final class DigitalOperationDialog extends com.lxj.xpopup.core.CenterPopupView {
    public final j4.a A;
    public com.yunke.home.databinding.DialogOperationBinding B;
    public com.yunke.home.model.response.HBScriptInfo y;
    public final j4.l z;

    public DigitalOperationDialog(android.content.Context p2, com.yunke.home.model.response.HBScriptInfo p3, j4.l p4, j4.a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scriptInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onStepAction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onDismissed");
        super(p2);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        return;
    }

    public static final synthetic j4.l O(com.yunke.home.ui.digitalperson.DigitalOperationDialog p0)
    {
        return p0.z;
    }

    private final void Q()
    {
        com.yunke.home.databinding.DialogOperationBinding v0 = this.B;
        if (v0 != null) {
            android.widget.ImageView v1 = v0.ivClose;
            if (v1 != null) {
                x.c.n(v1, 0, new com.yunke.home.ui.digitalperson.DigitalOperationDialog$initViews$1(this), 1, 0);
            }
        }
        this.S();
        return;
    }

    public void D()
    {
        super.D();
        this.B = com.yunke.home.databinding.DialogOperationBinding.bind(this.getPopupImplView());
        this.Q();
        return;
    }

    public void E()
    {
        super.E();
        this.B = 0;
        this.A.invoke();
        return;
    }

    public final CharSequence P(String p8, kotlin.Pair p9)
    {
        int v1_0;
        if (p9 != null) {
            int v7_1 = p9.getFirst();
            android.text.style.ForegroundColorSpan v9_5 = p9.getSecond();
            int v0_8 = new StringBuilder();
            v0_8.append(v7_1);
            v0_8.append("/");
            v0_8.append(v9_5);
            String v2 = v0_8.toString();
            v1_0 = p8;
            int v7_0 = kotlin.text.StringsKt__StringsKt.U(p8, v2, 0, 0, 6, 0);
            if (v7_0 >= 0) {
                android.text.SpannableString v8_2 = new android.text.SpannableString(p8);
                v8_2.setSpan(new android.text.style.StyleSpan(1), v7_0, (v2.length() + v7_0), 33);
                v8_2.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#0269FF")), v7_0, (v2.length() + v7_0), 33);
                return v8_2;
            }
        } else {
            v1_0 = p8;
        }
        return v1_0;
    }

    public final void R(com.yunke.home.model.response.HBScriptInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scriptInfo");
        if (this.y.getId() == p3.getId()) {
            this.y = p3;
            this.S();
            return;
        } else {
            return;
        }
    }

    public final void S()
    {
        String v0_0 = this.B;
        if (v0_0 != null) {
            String v3_8;
            com.yunke.home.model.response.DigitalPersonDialogDisplay v1_0 = com.yunke.home.model.response.DigitalPersonDialogPolicy.INSTANCE.resolve(this.y.getExternal_room_info(), this.y.getCarousel());
            com.bumptech.glide.Glide.with(v0_0.ivStatus).load(Integer.valueOf(v1_0.getIconRes())).into(v0_0.ivStatus);
            v0_0.tvTitle.setText(v1_0.getTitle());
            v0_0.tvStatus.setText(this.P(v1_0.getDetail(), v1_0.getProgress()));
            android.widget.TextView v2_6 = v0_0.segmentProgress;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "segmentProgress");
            android.widget.TextView v4_1 = 0;
            if (v1_0.getProgress() == null) {
                v3_8 = 0;
            } else {
                v3_8 = 1;
            }
            x.c.s(v2_6, v3_8);
            android.widget.TextView v2_7 = v1_0.getProgress();
            if (v2_7 != null) {
                v0_0.segmentProgress.c(((Number) v2_7.component1()).intValue(), ((Number) v2_7.component2()).intValue());
            }
            android.widget.TextView v2_12 = v1_0.getStepIndex();
            String v3_13 = v1_0.getRightText();
            if (v1_0.getLeftText() != null) {
                v4_1 = 1;
            }
            this.T(v2_12, v3_13, v4_1);
            long v5_1 = v0_0.tvRight;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "tvRight");
            x.c.n(v5_1, 0, new com.yunke.home.ui.digitalperson.DigitalOperationDialog$updateStatusDisplay$2(this, v1_0), 1, 0);
            android.widget.TextView v2_14 = v0_0.tvLeft;
            String v3_15 = v1_0.getLeftText();
            if (v3_15 == null) {
                v3_15 = "";
            }
            v2_14.setText(v3_15);
            android.widget.TextView v4_2 = v0_0.tvLeft;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "tvLeft");
            x.c.n(v4_2, 0, new com.yunke.home.ui.digitalperson.DigitalOperationDialog$updateStatusDisplay$3(v1_0, this), 1, 0);
            return;
        } else {
            return;
        }
    }

    public final void T(int p2, String p3, boolean p4)
    {
        android.widget.TextView v1_1 = this.B;
        if (v1_1 != null) {
            v1_1.tvRight.setText(p3);
            String v3_7 = v1_1.tvLeft;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "tvLeft");
            x.c.s(v3_7, p4);
            if (p2 != 0) {
                v1_1.tvStepStartLabel.setEnabled(0);
                v1_1.tvStepEndLabel.setEnabled(1);
                v1_1.viewStepConnect.setBackgroundColor(android.graphics.Color.parseColor("#0375FF"));
                v1_1.tvStepEnd.setText("");
                v1_1.tvStepEnd.setBackgroundResource(com.yunke.home.R$drawable.icon_step_start);
                return;
            } else {
                v1_1.tvStepStartLabel.setEnabled(1);
                v1_1.tvStepEndLabel.setEnabled(0);
                v1_1.viewStepConnect.setBackgroundColor(android.graphics.Color.parseColor("#F7F7F7"));
                v1_1.tvStepEnd.setText("2");
                v1_1.tvStepEnd.setBackgroundResource(com.yunke.home.R$drawable.shape_fff7f7f7);
                return;
            }
        } else {
            return;
        }
    }

    public final com.yunke.home.model.response.HBScriptInfo getCurrentInfo()
    {
        return this.y;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_operation;
    }

    public final int getScriptId()
    {
        return this.y.getId();
    }
}
