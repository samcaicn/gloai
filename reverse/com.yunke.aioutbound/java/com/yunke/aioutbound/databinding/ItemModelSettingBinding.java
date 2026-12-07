package com.yunke.aioutbound.databinding;
public final class ItemModelSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Barrier barrierEndControls;
    public final android.widget.ImageButton ibNext;
    public final android.widget.Switch mSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.view.View topLine;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvTitleFlag;
    public final android.widget.TextView tvValue;

    private ItemModelSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Barrier p2, android.widget.ImageButton p3, android.widget.Switch p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.view.View p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView_ = p1;
        this.barrierEndControls = p2;
        this.ibNext = p3;
        this.mSwitch = p4;
        this.rootView = p5;
        this.topLine = p6;
        this.tvDesc = p7;
        this.tvTitle = p8;
        this.tvTitleFlag = p9;
        this.tvValue = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemModelSettingBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.barrierEndControls;
        androidx.constraintlayout.widget.Barrier v4_1 = ((androidx.constraintlayout.widget.Barrier) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = jo3.ibNext;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = jo3.mSwitch;
                android.widget.Switch v6_1 = ((android.widget.Switch) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = jo3.topLine;
                    android.view.View v8 = ww4.a(v0_0, p13);
                    if (v8 != null) {
                        v0_0 = jo3.tvDesc;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvTitle;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v10_1 != null) {
                                v0_0 = jo3.tvTitleFlag;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v11_1 != null) {
                                    v0_0 = jo3.tvValue;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v12_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ItemModelSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p13), v8, v9_1, v10_1, v11_1, v12_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemModelSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemModelSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemModelSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemModelSettingBinding v2_1 = p2.inflate(ap3.item_model_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemModelSettingBinding.bind(v2_1);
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
