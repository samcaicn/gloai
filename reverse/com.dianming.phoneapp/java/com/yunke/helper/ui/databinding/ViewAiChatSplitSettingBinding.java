package com.yunke.helper.ui.databinding;
public final class ViewAiChatSplitSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clSplitPerson;
    public final androidx.constraintlayout.widget.ConstraintLayout clSplitSession;
    public final android.widget.ImageView ivSplitPerson;
    public final android.widget.ImageView ivSplitSession;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvSplitPerson;
    public final android.widget.TextView tvSplitSession;

    private ViewAiChatSplitSettingBinding(android.widget.LinearLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clSplitPerson = p2;
        this.clSplitSession = p3;
        this.ivSplitPerson = p4;
        this.ivSplitSession = p5;
        this.tvSplitPerson = p6;
        this.tvSplitSession = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362640;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362640));
        if (v4_1 != null) {
            v0_0 = 2131362641;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362641));
            if (v5_0 != null) {
                v0_0 = 2131363764;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363764));
                if (v6_1 != null) {
                    v0_0 = 2131363765;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363765));
                    if (v7_1 != null) {
                        v0_0 = 2131365924;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365924));
                        if (v8_1 != null) {
                            v0_0 = 2131365925;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365925));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding v2_1 = p2.inflate(2131560457, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewAiChatSplitSettingBinding.bind(v2_1);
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
