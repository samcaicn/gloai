package com.yunke.helper.ui.databinding;
public final class ActivityEarnMoneyRuleBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;

    private ActivityEarnMoneyRuleBinding(android.widget.LinearLayout p1, com.yunke.view.TitlebarUI p2)
    {
        this.rootView = p1;
        this.titlebar = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityEarnMoneyRuleBinding bind(android.view.View p2)
    {
        String v1_2 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131364893));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131364893)));
        } else {
            return new com.yunke.helper.ui.databinding.ActivityEarnMoneyRuleBinding(((android.widget.LinearLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ActivityEarnMoneyRuleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityEarnMoneyRuleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityEarnMoneyRuleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityEarnMoneyRuleBinding v2_1 = p2.inflate(2131558547, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityEarnMoneyRuleBinding.bind(v2_1);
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
