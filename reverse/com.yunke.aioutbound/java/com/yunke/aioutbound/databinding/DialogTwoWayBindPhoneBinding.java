package com.yunke.aioutbound.databinding;
public final class DialogTwoWayBindPhoneBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View dividerInput;
    public final android.widget.EditText etPhone;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvTip;
    public final android.widget.TextView tvTitle;

    private DialogTwoWayBindPhoneBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, android.widget.EditText p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.dividerInput = p2;
        this.etPhone = p3;
        this.tvCancel = p4;
        this.tvConfirm = p5;
        this.tvTip = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.dividerInput;
        android.view.View v3 = ww4.a(v0_0, p9);
        if (v3 != null) {
            v0_0 = jo3.etPhone;
            android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p9));
            if (v4_1 != null) {
                v0_0 = jo3.tvCancel;
                android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v5_1 != null) {
                    v0_0 = jo3.tvConfirm;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v6_1 != null) {
                        v0_0 = jo3.tvTip;
                        android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v7_1 != null) {
                            v0_0 = jo3.tvTitle;
                            android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                            if (v8_1 != null) {
                                return new com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v3, v4_1, v5_1, v6_1, v7_1, v8_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding v2_1 = p2.inflate(ap3.dialog_two_way_bind_phone, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding.bind(v2_1);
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
