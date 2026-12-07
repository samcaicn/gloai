package com.yunke.helper.ui.databinding;
public final class ActivityGroupSettingNoteBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText edit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView titleBar;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvPush;

    private ActivityGroupSettingNoteBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.TextView p3, com.yunke.view.TitlebarUI p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.edit = p2;
        this.titleBar = p3;
        this.titlebar = p4;
        this.tvPush = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityGroupSettingNoteBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362946;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362946));
        if (v4_1 != null) {
            v0_0 = 2131364887;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
            if (v5_0 != null) {
                v0_0 = 2131364893;
                com.yunke.view.TitlebarUI v6_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364893));
                if (v6_1 != null) {
                    v0_0 = 2131365728;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365728));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityGroupSettingNoteBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityGroupSettingNoteBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityGroupSettingNoteBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityGroupSettingNoteBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityGroupSettingNoteBinding v2_1 = p2.inflate(2131558569, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityGroupSettingNoteBinding.bind(v2_1);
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
