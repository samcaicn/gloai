package com.yunke.aioutbound.view.pay;
public final class PayQrCodeDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int e;
    public final com.yunke.aioutbound.bean.QrPayBean a;
    public final kotlin.jvm.functions.Function1 b;
    public final kotlin.jvm.functions.Function0 c;
    public final kotlin.jvm.functions.Function0 d;

    public PayQrCodeDialog(android.content.Context p2, com.yunke.aioutbound.bean.QrPayBean p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        super.d = p6;
        return;
    }

    public synthetic PayQrCodeDialog(android.content.Context p7, com.yunke.aioutbound.bean.QrPayBean p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function0 p10, kotlin.jvm.functions.Function0 p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 8) != 0) {
            p10 = new yo1(11);
        }
        if ((p12 & 16) != 0) {
            p11 = new yo1(12);
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public final void c()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new q93(this));
        return;
    }

    public final void initData()
    {
        int v2_0;
        android.widget.TextView v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        p93 v1_7 = this.getContext();
        v1_7.getClass();
        int v2_8 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        int v3_0 = 0;
        if (v2_8 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_8.contentLayout;
        }
        v0_1.startAnimation(v1_7, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.TextView v0_9 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        p93 v1_6 = this.a;
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.tvAmount;
            if (v0_10 != null) {
                v0_10.setText(this.getContext().getString(com.yunke.lib_common.R$string.pay_scan_pending_amount, new Object[] {v1_6.getAmountText()})));
            }
        }
        android.widget.TextView v0_12 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        if (v0_12 != null) {
            android.widget.TextView v0_13 = v0_12.tvEffectiveTip;
            if (v0_13 != null) {
                String v4_4;
                String v4_2 = v1_6.getEffectiveTip();
                if ((v4_2 != null) && (v4_2.length() != 0)) {
                    v4_4 = 0;
                } else {
                    v4_4 = 8;
                }
                v0_13.setVisibility(v4_4);
                v0_13.setText(v1_6.getEffectiveTip());
            }
        }
        android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.TextView v0_16 = v0_15.ivQrCode;
            if (v0_16 != null) {
                p93 v1_8 = v1_6.getPaymentUrl();
                if (v1_8.length() != 0) {
                    try {
                        v3_0 = af2.x(com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1127481344), com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1127481344), v1_8);
                    } catch (p93 v1_9) {
                        ec4.w("生成二维码失败: ", v1_9.getMessage(), "PayQrCodeDialog");
                    }
                }
                v0_16.setImageBitmap(v3_0);
            }
        }
        android.widget.TextView v0_18 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        if (v0_18 != null) {
            android.widget.TextView v0_19 = v0_18.contentLayout;
            if (v0_19 != null) {
                v0_19.setOnClickListener(new u2(20));
            }
        }
        android.widget.TextView v0_21 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        if (v0_21 != null) {
            android.widget.TextView v0_22 = v0_21.getRoot();
            if (v0_22 != null) {
                v0_22.setOnClickListener(new p93(this, 0));
            }
        }
        android.widget.TextView v0_24 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        if (v0_24 != null) {
            android.widget.TextView v0_25 = v0_24.ibClose;
            if (v0_25 != null) {
                v0_25.setOnClickListener(new p93(this, 1));
            }
        }
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.tvPaid;
            if (v0_4 != null) {
                v0_4.setOnClickListener(new p93(this, 2));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.DialogPayQrcodeBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.tvProblem;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new p93(this, 3));
            }
        }
        return;
    }
}
