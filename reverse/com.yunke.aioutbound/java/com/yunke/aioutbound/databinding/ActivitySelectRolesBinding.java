package com.yunke.aioutbound.databinding;
public final class ActivitySelectRolesBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnRegEnt;
    public final android.widget.Button btnRegPersonal;
    public final android.widget.CheckBox checkbox;
    public final androidx.constraintlayout.widget.ConstraintLayout clAgreement;
    public final android.widget.ImageButton ibBack;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvSubTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvText;
    public final android.widget.TextView tvTitle;

    private ActivitySelectRolesBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.Button p3, android.widget.CheckBox p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageButton p6, android.widget.TextView p7, androidx.appcompat.widget.AppCompatTextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.btnRegEnt = p2;
        this.btnRegPersonal = p3;
        this.checkbox = p4;
        this.clAgreement = p5;
        this.ibBack = p6;
        this.tvSubTitle = p7;
        this.tvText = p8;
        this.tvTitle = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectRolesBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.btn_reg_ent;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.btn_reg_personal;
            android.widget.Button v5_0 = ((android.widget.Button) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.checkbox;
                android.widget.CheckBox v6_1 = ((android.widget.CheckBox) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.cl_agreement;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.ibBack;
                        android.widget.ImageButton v8_1 = ((android.widget.ImageButton) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.tv_sub_title;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.tv_text;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tv_title;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ActivitySelectRolesBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectRolesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySelectRolesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectRolesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySelectRolesBinding v2_1 = p2.inflate(ap3.activity_select_roles, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySelectRolesBinding.bind(v2_1);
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
