package com.yunke.helper.ui.databinding;
public final class DialogAddressBookSetColorBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBlue;
    public final androidx.constraintlayout.widget.ConstraintLayout clGreen;
    public final androidx.constraintlayout.widget.ConstraintLayout clRed;
    public final androidx.constraintlayout.widget.ConstraintLayout clYellow;
    public final android.widget.RadioButton rbBlue;
    public final android.widget.RadioButton rbGreen;
    public final android.widget.RadioButton rbRed;
    public final android.widget.RadioButton rbYellow;
    public final android.widget.RadioGroup rg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvEnsure;
    public final android.widget.TextView tvTitle;

    private DialogAddressBookSetColorBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.RadioButton p6, android.widget.RadioButton p7, android.widget.RadioButton p8, android.widget.RadioButton p9, android.widget.RadioGroup p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.clBlue = p2;
        this.clGreen = p3;
        this.clRed = p4;
        this.clYellow = p5;
        this.rbBlue = p6;
        this.rbGreen = p7;
        this.rbRed = p8;
        this.rbYellow = p9;
        this.rg = p10;
        this.tvCancel = p11;
        this.tvEnsure = p12;
        this.tvTitle = p13;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding bind(android.view.View p17)
    {
        int v1_0 = 2131362266;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362266));
        if (v5_1 != null) {
            v1_0 = 2131362400;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362400));
            if (v6_1 != null) {
                v1_0 = 2131362572;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362572));
                if (v7_1 != null) {
                    v1_0 = 2131362790;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131362790));
                    if (v8_1 != null) {
                        v1_0 = 2131364304;
                        android.widget.RadioButton v9_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364304));
                        if (v9_1 != null) {
                            v1_0 = 2131364306;
                            android.widget.RadioButton v10_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364306));
                            if (v10_1 != null) {
                                v1_0 = 2131364311;
                                android.widget.RadioButton v11_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364311));
                                if (v11_1 != null) {
                                    v1_0 = 2131364319;
                                    android.widget.RadioButton v12_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364319));
                                    if (v12_1 != null) {
                                        v1_0 = 2131364333;
                                        android.widget.RadioGroup v13_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131364333));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365114;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365114));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365312;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131365312));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366050;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, 2131366050));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v2_1 = p2.inflate(2131559076, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
