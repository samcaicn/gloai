package com.yunke.helper.ui.databinding;
public final class CardAccurateGuestItemBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView circleImageView;
    public final android.widget.CheckBox image;
    public final android.widget.TextView message;
    public final android.widget.TextView name;
    private final android.widget.LinearLayout rootView;

    private CardAccurateGuestItemBinding(android.widget.LinearLayout p1, com.yunke.common.widget.CircleImageView p2, android.widget.CheckBox p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.circleImageView = p2;
        this.image = p3;
        this.message = p4;
        this.name = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.CardAccurateGuestItemBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362175;
        com.yunke.common.widget.CircleImageView v4_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362175));
        if (v4_1 != null) {
            v0_0 = 2131363351;
            android.widget.CheckBox v5_0 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363351));
            if (v5_0 != null) {
                v0_0 = 2131364097;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364097));
                if (v6_1 != null) {
                    v0_0 = 2131364149;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364149));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.CardAccurateGuestItemBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.CardAccurateGuestItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.CardAccurateGuestItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.CardAccurateGuestItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.CardAccurateGuestItemBinding v2_1 = p2.inflate(2131558934, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.CardAccurateGuestItemBinding.bind(v2_1);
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
