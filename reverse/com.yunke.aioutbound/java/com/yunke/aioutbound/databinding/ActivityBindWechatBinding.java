package com.yunke.aioutbound.databinding;
public final class ActivityBindWechatBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatEditText editCode;
    public final android.widget.EditText editCodePhone;
    public final android.widget.ImageView ivLink;
    public final android.widget.ImageView ivPhone;
    public final android.widget.ImageView ivWw;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout slCode;
    public final androidx.appcompat.widget.AppCompatTextView tvConfirm;
    public final androidx.appcompat.widget.AppCompatTextView tvGetCode;
    public final android.widget.TextView tvHint;
    public final androidx.appcompat.widget.AppCompatTextView tvLoginFirstTimeTips;
    public final android.widget.TextView tvTitle;

    private ActivityBindWechatBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatEditText p2, android.widget.EditText p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, androidx.constraintlayout.widget.ConstraintLayout p7, androidx.appcompat.widget.AppCompatTextView p8, androidx.appcompat.widget.AppCompatTextView p9, android.widget.TextView p10, androidx.appcompat.widget.AppCompatTextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.editCode = p2;
        this.editCodePhone = p3;
        this.ivLink = p4;
        this.ivPhone = p5;
        this.ivWw = p6;
        this.slCode = p7;
        this.tvConfirm = p8;
        this.tvGetCode = p9;
        this.tvHint = p10;
        this.tvLoginFirstTimeTips = p11;
        this.tvTitle = p12;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityBindWechatBinding bind(android.view.View p15)
    {
        int v0_0 = jo3.edit_code;
        androidx.appcompat.widget.AppCompatEditText v4_1 = ((androidx.appcompat.widget.AppCompatEditText) ww4.a(v0_0, p15));
        if (v4_1 != null) {
            v0_0 = jo3.edit_code_phone;
            android.widget.EditText v5_0 = ((android.widget.EditText) ww4.a(v0_0, p15));
            if (v5_0 != null) {
                v0_0 = jo3.iv_link;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p15));
                if (v6_1 != null) {
                    v0_0 = jo3.iv_phone;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v0_0, p15));
                    if (v7_1 != null) {
                        v0_0 = jo3.iv_ww;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) ww4.a(v0_0, p15));
                        if (v8_1 != null) {
                            v0_0 = jo3.sl_code;
                            androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p15));
                            if (v9_1 != null) {
                                v0_0 = jo3.tv_confirm;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p15));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tv_get_code;
                                    androidx.appcompat.widget.AppCompatTextView v11_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p15));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tv_hint;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tv_login_first_time_tips;
                                            androidx.appcompat.widget.AppCompatTextView v13_1 = ((androidx.appcompat.widget.AppCompatTextView) ww4.a(v0_0, p15));
                                            if (v13_1 != null) {
                                                v0_0 = jo3.tv_title;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                                if (v14_1 != null) {
                                                    return new com.yunke.aioutbound.databinding.ActivityBindWechatBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        mv4.b("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityBindWechatBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityBindWechatBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityBindWechatBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityBindWechatBinding v2_1 = p2.inflate(ap3.activity_bind_wechat, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityBindWechatBinding.bind(v2_1);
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
