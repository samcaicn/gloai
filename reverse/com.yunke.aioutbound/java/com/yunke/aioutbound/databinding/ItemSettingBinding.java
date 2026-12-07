package com.yunke.aioutbound.databinding;
public final class ItemSettingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibNext;
    public final android.widget.Switch mSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.view.View topView;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvValue;

    private ItemSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.Switch p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.view.View p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView_ = p1;
        this.ibNext = p2;
        this.mSwitch = p3;
        this.rootView = p4;
        this.topView = p5;
        this.tvDesc = p6;
        this.tvTitle = p7;
        this.tvValue = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSettingBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.ibNext;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.mSwitch;
            android.widget.Switch v5_0 = ((android.widget.Switch) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.topView;
                android.view.View v7 = ww4.a(v0_0, p11);
                if (v7 != null) {
                    v0_0 = jo3.tvDesc;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvTitle;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvValue;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v10_1 != null) {
                                return new com.yunke.aioutbound.databinding.ItemSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p11), v7, v8_1, v9_1, v10_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSettingBinding v2_1 = p2.inflate(ap3.item_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSettingBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
