package com.yunke.helper.ui.databinding;
public final class ViewAiOcclusionSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clOcclusionOff;
    public final androidx.constraintlayout.widget.ConstraintLayout clOcclusionOn;
    public final android.widget.ImageView ivOcclusionOff;
    public final android.widget.ImageView ivOcclusionOn;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvOcclusionOff;
    public final android.widget.TextView tvOcclusionOn;

    private ViewAiOcclusionSettingBinding(android.widget.LinearLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clOcclusionOff = p2;
        this.clOcclusionOn = p3;
        this.ivOcclusionOff = p4;
        this.ivOcclusionOn = p5;
        this.tvOcclusionOff = p6;
        this.tvOcclusionOn = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362525;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362525));
        if (v4_1 != null) {
            v0_0 = 2131362526;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362526));
            if (v5_0 != null) {
                v0_0 = 2131363661;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363661));
                if (v6_1 != null) {
                    v0_0 = 2131363662;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363662));
                    if (v7_1 != null) {
                        v0_0 = 2131365646;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365646));
                        if (v8_1 != null) {
                            v0_0 = 2131365647;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365647));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding v2_1 = p2.inflate(2131560458, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewAiOcclusionSettingBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
