package com.yunke.aioutbound.databinding;
public final class DialogPhoneTotalBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvError;
    public final android.widget.TextView tvRepeat;
    public final android.widget.TextView tvSuccess;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvTotal;

    private DialogPhoneTotalBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.tvConfirm = p2;
        this.tvError = p3;
        this.tvRepeat = p4;
        this.tvSuccess = p5;
        this.tvTitle = p6;
        this.tvTotal = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogPhoneTotalBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.tvConfirm;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.tvError;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.tvRepeat;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvSuccess;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTitle;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvTotal;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.DialogPhoneTotalBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogPhoneTotalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogPhoneTotalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogPhoneTotalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogPhoneTotalBinding v2_1 = p2.inflate(ap3.dialog_phone_total, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogPhoneTotalBinding.bind(v2_1);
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
