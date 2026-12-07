package com.yunke.helper.ui.databinding;
public final class ActivityHostingReminderWindowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTime;
    public final android.widget.TextView tvTitle;

    private ActivityHostingReminderWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.btn = p2;
        this.tvTime = p3;
        this.tvTitle = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding v0_0 = 2131361952;
        String v1_2 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131361952));
        if (v1_2 != null) {
            v0_0 = 2131366034;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366034));
            if (v2_1 != null) {
                v0_0 = 2131366050;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131366050));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding v2_1 = p2.inflate(2131558576, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityHostingReminderWindowBinding.bind(v2_1);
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
