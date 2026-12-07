package com.yunke.aioutbound.view.pay;
public final class PayTypeDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public final kotlin.jvm.functions.Function1 a;
    public int b;

    public PayTypeDialog(android.content.Context p2, kotlin.jvm.functions.Function1 p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = p3;
        super.b = com.yunke.aioutbound.bean.PayTypeEnum.WX.getType();
        return;
    }

    public final void c(com.yunke.aioutbound.bean.PayTypeEnum p4)
    {
        android.widget.CheckBox v4_6 = v93.$EnumSwitchMapping$0[p4.ordinal()];
        if (v4_6 == 1) {
            android.widget.CheckBox v4_20 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
            if (v4_20 != null) {
                android.widget.CheckBox v4_1 = v4_20.cbWx;
                if (v4_1 != null) {
                    v4_1.setChecked(1);
                }
            }
            android.widget.CheckBox v4_3 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
            if (v4_3 != null) {
                android.widget.CheckBox v4_4 = v4_3.cbAli;
                if (v4_4 != null) {
                    v4_4.setChecked(0);
                }
            }
            android.widget.CheckBox v3_2 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
            if (v3_2 != null) {
                android.widget.CheckBox v3_3 = v3_2.cbScan;
                if (v3_3 != null) {
                    v3_3.setChecked(0);
                }
            }
        } else {
            if (v4_6 == 2) {
                android.widget.CheckBox v4_8 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
                if (v4_8 != null) {
                    android.widget.CheckBox v4_9 = v4_8.cbWx;
                    if (v4_9 != null) {
                        v4_9.setChecked(0);
                    }
                }
                android.widget.CheckBox v4_11 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
                if (v4_11 != null) {
                    android.widget.CheckBox v4_12 = v4_11.cbAli;
                    if (v4_12 != null) {
                        v4_12.setChecked(1);
                    }
                }
                android.widget.CheckBox v3_5 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
                if (v3_5 != null) {
                    android.widget.CheckBox v3_6 = v3_5.cbScan;
                    if (v3_6 != null) {
                        v3_6.setChecked(0);
                        return;
                    }
                }
            } else {
                if (v4_6 != 3) {
                    wq1.q();
                    return;
                } else {
                    android.widget.CheckBox v4_14 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
                    if (v4_14 != null) {
                        android.widget.CheckBox v4_15 = v4_14.cbWx;
                        if (v4_15 != null) {
                            v4_15.setChecked(0);
                        }
                    }
                    android.widget.CheckBox v4_17 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
                    if (v4_17 != null) {
                        android.widget.CheckBox v4_18 = v4_17.cbAli;
                        if (v4_18 != null) {
                            v4_18.setChecked(0);
                        }
                    }
                    android.widget.CheckBox v3_8 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
                    if (v3_8 != null) {
                        android.widget.CheckBox v3_9 = v3_8.cbScan;
                        if (v3_9 != null) {
                            v3_9.setChecked(1);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public final void d()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new w93(this));
        return;
    }

    public final void e(String p2, boolean p3)
    {
        int v0_3 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_3 != 0) {
            int v0_4 = v0_3.tvAmount;
            if (v0_4 != 0) {
                v0_4.setText(p2);
            }
        }
        int v2_1;
        if (p3 == null) {
            v2_1 = com.yunke.lib_common.R$color.colorTitle;
        } else {
            v2_1 = un3.color_price_red;
        }
        android.widget.TextView v3_2 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v3_2 != null) {
            android.widget.TextView v3_3 = v3_2.tvAmount;
            if (v3_3 != null) {
                v3_3.setTextColor(this.getContext().getColor(v2_1));
            }
        }
        android.widget.TextView v3_5 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v3_5 != null) {
            android.widget.TextView v3_6 = v3_5.tvSymbol;
            if (v3_6 != null) {
                v3_6.setTextColor(this.getContext().getColor(v2_1));
            }
        }
        return;
    }

    public final void f(CharSequence p2)
    {
        android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v1_2 != null) {
            android.widget.TextView v1_3 = v1_2.tvPackageTag;
            if (v1_3 != null) {
                if ((p2 != null) && (p2.length() != 0)) {
                    int v0_0 = 0;
                } else {
                    v0_0 = 8;
                }
                v1_3.setVisibility(v0_0);
                v1_3.setText(p2);
            }
        }
        return;
    }

    public final void initData()
    {
        t93 v2_0;
        android.widget.CheckBox v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        u93 v1_7 = this.getContext();
        v1_7.getClass();
        t93 v2_6 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v2_6 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_6.contentLayout;
        }
        v0_1.startAnimation(v1_7, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.CheckBox v0_6 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.CheckBox v0_7 = v0_6.contentLayout;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new u2(22));
            }
        }
        android.widget.CheckBox v0_9 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.CheckBox v0_10 = v0_9.getRoot();
            if (v0_10 != null) {
                v0_10.setOnClickListener(new t93(this, 0));
            }
        }
        android.widget.CheckBox v0_12 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_12 != null) {
            android.widget.CheckBox v0_13 = v0_12.ibClose;
            if (v0_13 != null) {
                v0_13.setOnClickListener(new t93(this, 1));
            }
        }
        android.widget.CheckBox v0_15 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.CheckBox v0_16 = v0_15.tvPay;
            if (v0_16 != null) {
                v0_16.setOnClickListener(new t93(this, 2));
            }
        }
        android.widget.CheckBox v0_18 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_18 != null) {
            android.widget.CheckBox v0_19 = v0_18.wxLayout;
            if (v0_19 != null) {
                v0_19.setOnClickListener(new t93(this, 3));
            }
        }
        android.widget.CheckBox v0_21 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_21 != null) {
            android.widget.CheckBox v0_22 = v0_21.aliLayout;
            if (v0_22 != null) {
                v0_22.setOnClickListener(new t93(this, 4));
            }
        }
        android.widget.CheckBox v0_24 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_24 != null) {
            android.widget.CheckBox v0_25 = v0_24.scanLayout;
            if (v0_25 != null) {
                v0_25.setOnClickListener(new t93(this, 5));
            }
        }
        android.widget.CheckBox v0_27 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_27 != null) {
            android.widget.CheckBox v0_28 = v0_27.cbWx;
            if (v0_28 != null) {
                v0_28.setOnCheckedChangeListener(new u93(this, 0));
            }
        }
        android.widget.CheckBox v0_30 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_30 != null) {
            android.widget.CheckBox v0_31 = v0_30.cbAli;
            if (v0_31 != null) {
                v0_31.setOnCheckedChangeListener(new u93(this, 1));
            }
        }
        android.widget.CheckBox v0_3 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.CheckBox v0_4 = v0_3.cbScan;
            if (v0_4 != null) {
                v0_4.setOnCheckedChangeListener(new u93(this, 2));
            }
        }
        return;
    }
}
